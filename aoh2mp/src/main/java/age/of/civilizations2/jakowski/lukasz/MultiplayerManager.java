//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Game_Action.TurnStates;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import org.java_websocket.handshake.ServerHandshake;
import org.msgpack.core.MessageBufferPacker;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;
import org.msgpack.value.ArrayValue;
import org.msgpack.value.MapValue;
import org.msgpack.value.Value;

public class MultiplayerManager extends WebSocketClient {
    private volatile String nickname = null;
    private volatile String roomname = null;
    private volatile String password = null;
    private volatile boolean isHost = false;
    protected final Set<Integer> selectedCountries = Collections.newSetFromMap(new ConcurrentHashMap());
    protected volatile Map<String, PlayerInfo> players = new ConcurrentHashMap();
    protected final ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue();
    protected int readyCount = 0;

    private volatile boolean isReady = false;
    private final AtomicInteger playerCountry = new AtomicInteger(-1);
    public volatile boolean nextStep = false;
    private volatile boolean joined = false;
    protected volatile boolean loadSaved = false;
    protected volatile boolean loadedIn = false;
    public volatile boolean nativeKeyboard = false;
    public int connectionRetries = 0;
    protected volatile Map<String, byte[]> turnDataChunks = new ConcurrentHashMap();
    private static final ThreadLocal<ByteArrayOutputStream> BAOS_TL = ThreadLocal.withInitial(() -> new ByteArrayOutputStream(4096));
    private static final Set<String> EXPECTED_CHUNKS = Collections.unmodifiableSet(new HashSet<>(Arrays.asList("p", "1", "2X", "3", "4", "6", "7", "8", "9", "10", "11")));
    private static final Set<String> EXPECTED_TURN_CHUNKS = Collections.unmodifiableSet(new HashSet<>(Arrays.asList("1", "2X", "3", "4", "6", "7", "8", "9", "10", "11")));
    private static final byte HDR_CONTROL = 1;
    private static final byte HDR_TURNCHUNK_PART = 2;
    private static final int CHUNK_SIZE = 131072;
    private static final long PART_TIMEOUT_MS = 20000L;
    private static final ThreadLocal<Deflater> DEFLATER_TL = ThreadLocal.withInitial(() -> new Deflater(1, true));
    private static final int IO_BUF_SIZE = 8192;
    private static final ThreadLocal<byte[]> IO_BUFFER_TL = ThreadLocal.withInitial(() -> new byte[8192]);
    private static final ThreadLocal<Inflater> INFLATER_TL = ThreadLocal.withInitial(() -> new Inflater(true));
    private final AtomicLong turnIdCounter = new AtomicLong(System.currentTimeMillis() & 2147483647L);
    private final ConcurrentMap<Long, TurnAssembler> assemblers = new ConcurrentHashMap();
    private final ScheduledExecutorService assemblerCleanup = Executors.newSingleThreadScheduledExecutor();
    private final ConcurrentLinkedQueue<ArrayValue> cmdQueue;
    private final AtomicBoolean processing;
    protected final AtomicReference<Array<JsonValue>> rooms;
    protected final AtomicReference<JsonValue> selectedRoom;
    protected int turnTime;
    protected volatile boolean onlineGame;
    private final Map<String, ActionHandler> actionHandlers;
    private final Map<String, ActionHandler> immediateActionHandlers;
    private final Map<String, ActionHandler> messageHandlers;

    public MultiplayerManager(URI serverUri) {
        super(serverUri);
        this.setTcpNoDelay(true);
        this.assemblerCleanup.scheduleAtFixedRate(() -> {
            long now = System.currentTimeMillis();
            Iterator<Map.Entry<Long, TurnAssembler>> it = MultiplayerManager.this.assemblers.entrySet().iterator();

            while(it.hasNext()) {
                Map.Entry<Long, TurnAssembler> e = it.next();
                TurnAssembler ta = e.getValue();
                if (now - ta.createdAtMs > 40000L) {
                    it.remove();
                }
            }

        }, 20000L, 20000L, TimeUnit.MILLISECONDS);
        this.cmdQueue = new ConcurrentLinkedQueue();
        this.processing = new AtomicBoolean(false);
        this.rooms = new AtomicReference(new Array());
        this.selectedRoom = new AtomicReference(null);
        this.turnTime = 3;
        this.onlineGame = true;
        this.actionHandlers = new HashMap();
        this.actionHandlers.put("ma", (received) -> {
            if (received.size() == 9) {
                if (!s(received.get(8)).equals(this.getNickname())) {
                    CFG.gameAction.moveArmy(i(received.get(2)), i(received.get(3)), i(received.get(4)), this.players.get(s(received.get(8))).countryId, b(received.get(6)), b(received.get(7)));
                }
            }
        });
        this.actionHandlers.put("mc", (received) -> CFG.gameAction.moveCapital(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("sap", (received) -> DiplomacyManager.sendAllianceProposal(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dap", (received) -> DiplomacyManager.declineAllianceProposal(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("jaw", (received) -> DiplomacyManager.joinAWar(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("scta", (received) -> DiplomacyManager.sendCallToArms(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("acta", (received) -> DiplomacyManager.acceptCallToArms(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("dcta", (received) -> DiplomacyManager.declineCallToArms(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("str", (received) -> {
            try {
                DiplomacyManager.sendTradeRequest(i(received.get(2)), i(received.get(3)), (TradeRequest_GameData)CFG.deserialize(bin(received.get(4))));
            } catch (ClassNotFoundException | IOException var2) {
            }

        });
        this.actionHandlers.put("dtr", (received) -> {
            try {
                DiplomacyManager.declineTradeRequest(i(received.get(2)), i(received.get(3)), (TradeRequest_GameData)CFG.deserialize(bin(received.get(4))));
            } catch (ClassNotFoundException | IOException var2) {
            }

        });
        this.actionHandlers.put("cwp", (received) -> DiplomacyManager.colonizeWastelandProvince(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("af", (received) -> DiplomacyManager.addFestival(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("air", (received) -> {
            int iCivID = i(received.get(2));
            CFG.game.getCiv(iCivID).getCivilization_Diplomacy_GameData().addImproveRelations(iCivID, i(received.get(3)), i(received.get(4)));
        });
        this.actionHandlers.put("stc", (received) -> DiplomacyManager.sendTransferControl(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("dtc", (received) -> DiplomacyManager.declineTransferControl(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("id", (received) -> DiplomacyManager.investDevelopment(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("i", (received) -> DiplomacyManager.invest(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("aa", (received) -> DiplomacyManager.addAssimilate(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("cc", (received) -> DiplomacyManager.civilizeCiv(i(received.get(2))));
        this.actionHandlers.put("sr", (received) -> DiplomacyManager.supportRebels(i(received.get(2)), i(received.get(3)), i(received.get(4)), i(received.get(5))));
        this.actionHandlers.put("spt", (received) -> {
            try {
                DiplomacyManager.sendPeaceTreaty(b(received.get(2)), i(received.get(3)), (PeaceTreaty_GameData)CFG.deserialize(bin(received.get(4))));
            } catch (ClassNotFoundException | IOException var2) {
            }

        });
        this.actionHandlers.put("apt", (received) -> DiplomacyManager.acceptPeaceTreaty(i(received.get(2)), s(received.get(3))));
        this.actionHandlers.put("dpt", (received) -> DiplomacyManager.declinePeaceTreaty(i(received.get(2)), s(received.get(3))));
        this.actionHandlers.put("su", (received) -> {
            try {
                DiplomacyManager.sendUltimatum(i(received.get(2)), i(received.get(3)), (Ultimatum_GameData)CFG.deserialize(bin(received.get(4))), i(received.get(5)));
            } catch (ClassNotFoundException | IOException var2) {
            }

        });
        this.actionHandlers.put("ru", (received) -> {
            try {
                DiplomacyManager.refuseUltimatum(i(received.get(2)), i(received.get(3)), (Ultimatum_GameData)CFG.deserialize(bin(received.get(4))));
            } catch (ClassNotFoundException | IOException var2) {
            }

        });
        this.actionHandlers.put("vdif", (received) -> DiplomacyManager.vassalDeclareIndependence_Fine(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("spfw", (received) -> DiplomacyManager.sendPrepareForWar(i(received.get(2)), i(received.get(3)), i(received.get(4)), i(received.get(5)), i(received.get(6))));
        this.actionHandlers.put("apfw", (received) -> DiplomacyManager.acceptPrepareForWar(i(received.get(2)), i(received.get(3)), i(received.get(4)), i(received.get(5)), i(received.get(6))));
        this.actionHandlers.put("dpfw", (received) -> DiplomacyManager.declinePrepareForWar(i(received.get(2)), i(received.get(3)), i(received.get(4)), i(received.get(5)), i(received.get(6))));
        this.actionHandlers.put("sup", (received) -> DiplomacyManager.sendUnionProposal(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("aup", (received) -> DiplomacyManager.acceptUnionProposal(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dup", (received) -> DiplomacyManager.declineUnionProposal(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("snap", (received) -> DiplomacyManager.sendNonAggressionProposal(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("anap", (received) -> DiplomacyManager.acceptNonAggressionPact(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("dnap", (received) -> DiplomacyManager.declineNonAggressionPact(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("sovp", (received) -> DiplomacyManager.sendOfferVasalizationProposal(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("aovp", (received) -> DiplomacyManager.acceptOfferVasalization(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("dovp", (received) -> DiplomacyManager.declineOfferVasalization(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("smasp", (received) -> DiplomacyManager.sendMilitaryAccess_AskProposal(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("amasp", (received) -> DiplomacyManager.acceptMilitaryAccess_Ask(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("dmasp", (received) -> DiplomacyManager.declineMilitaryAccess_Ask(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("smagp", (received) -> DiplomacyManager.sendMilitaryAccess_GiveProposal(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("amagp", (received) -> DiplomacyManager.acceptMilitaryAccess_Give(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("sgiap", (received) -> DiplomacyManager.sendGuaranteeIndependence_AskProposal(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("agiap", (received) -> DiplomacyManager.acceptGuaranteeIndependence_Ask(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("dgiap", (received) -> DiplomacyManager.declineGuaranteeIndependence_Ask(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("sdpp", (received) -> DiplomacyManager.sendDefensivePactProposal(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("adpp", (received) -> DiplomacyManager.acceptDefensivePact(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("ddpp", (received) -> DiplomacyManager.declineDefensivePact(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("sg", (received) -> DiplomacyManager.sendGift(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("ag", (received) -> DiplomacyManager.acceptGift(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("dg", (received) -> DiplomacyManager.declineGift(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("lav", (received) -> DiplomacyManager.liberateAVassal(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("tl", (received) -> DiplomacyManager.takeLoan(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("rl", (received) -> DiplomacyManager.repayLoan(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("pp", (received) -> DiplomacyManager.plunderProvince(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("wp", (received) -> CFG.game.whitePeace(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("ccn", (received) -> {
            int changeCivilizationNameMode = i(received.get(2));
            CFG.game.getCiv(changeCivilizationNameMode).setCivName(s(received.get(3)));

            for(int i = 0; i < CFG.game.getCiv(changeCivilizationNameMode).getCivRegionsSize(); ++i) {
                CFG.game.getCiv(changeCivilizationNameMode).getCivRegion(i).buildScaleOfText();
            }

        });
        this.actionHandlers.put("cf", (received) -> BuildingsManager.constructFort(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("df", (received) -> BuildingsManager.destroyFort(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dt", (received) -> BuildingsManager.destroyTower(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dp", (received) -> BuildingsManager.destroyPort(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dfa", (received) -> BuildingsManager.destroyFarm(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dwo", (received) -> BuildingsManager.destroyWorkshop(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dl", (received) -> BuildingsManager.destroyLibrary(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("dar", (received) -> BuildingsManager.destroyArmoury(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("ds", (received) -> BuildingsManager.destroySupply(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("ct", (received) -> BuildingsManager.constructTower(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("cpo", (received) -> BuildingsManager.constructPort(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("cfa", (received) -> BuildingsManager.constructFarm(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("cl", (received) -> BuildingsManager.constructLibrary(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("ca", (received) -> BuildingsManager.constructArmoury(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("cw", (received) -> BuildingsManager.constructWorkshop(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("csu", (received) -> BuildingsManager.constructSupply(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("ap", (received) -> CFG.gameAction.abadonProvince(i(received.get(2)), i(received.get(3))));
        this.actionHandlers.put("darm", (received) -> CFG.gameAction.disbandArmy(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("ra", (received) -> {
            if (!s(received.get(5)).equals(this.getNickname())) {
                CFG.game.getCiv(i(received.get(4))).recruitArmy(i(received.get(2)), i(received.get(3)));
            }
        });
        this.actionHandlers.put("rai", (received) -> CFG.gameAction.recruitArmyInstantly(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.actionHandlers.put("mtp", (received) -> CFG.gameAction.migrateToProvince(i(received.get(2)), i(received.get(3)), i(received.get(4)), b(received.get(5))));
        this.actionHandlers.put("dr", (received) -> DiplomacyManager.decreaseRelation(i(received.get(2)), i(received.get(3)), i(received.get(4))));
        this.immediateActionHandlers = new HashMap();
        this.immediateActionHandlers.put("aap", (received) -> {
            int iCivID = i(received.get(2));
            if (iCivID != this.getCountry()) {
                DiplomacyManager.acceptAllianceProposal(iCivID, i(received.get(3)));
            }

            CFG.menuManager.rebuildInGame_Messages();
            Game_Render.updateRenderer();
        });
        this.immediateActionHandlers.put("msg", (received) -> {
            DiplomacyManager.receivedMessage(i(received.get(2)), i(received.get(3)), s(received.get(4)));
            CFG.menuManager.rebuildInGame_Messages();
        });
        this.immediateActionHandlers.put("doibv", (received) -> {
            int iVassal = i(received.get(3));
            if (iVassal != this.getCountry()) {
                DiplomacyManager.declarationOfIndependeceByVassal(i(received.get(2)), iVassal);
            }

            CFG.menuManager.rebuildInGame_Messages();
            Game_Render.updateRenderer();
        });
        this.immediateActionHandlers.put("dw", (received) -> {
            if (i(received.get(5)) != this.getCountry()) {
                CFG.game.declareWar(i(received.get(2)), i(received.get(3)), b(received.get(4)));
                CFG.menuManager.rebuildInGame_Messages();
            }
        });
        this.immediateActionHandlers.put("la", (received) -> {
            int nCivID = i(received.get(2));
            if (nCivID != this.getCountry()) {
                DiplomacyManager.leaveAlliance(nCivID);
            }

            CFG.menuManager.rebuildInGame_Messages();
        });
        this.immediateActionHandlers.put("atr", (received) -> {
            try {
                int iCivID = i(received.get(2));
                if (iCivID != this.getCountry()) {
                    DiplomacyManager.acceptTradeRequest(iCivID, i(received.get(3)), (TradeRequest_GameData)CFG.deserialize(bin(received.get(4))));
                }

                CFG.menuManager.rebuildInGame_Messages();
                Game_Render.updateRenderer();
            } catch (ClassNotFoundException | IOException var3) {
            }

        });
        this.immediateActionHandlers.put("au", (received) -> {
            try {
                int iToCivID = i(received.get(2));
                if (iToCivID != this.getCountry()) {
                    DiplomacyManager.acceptUltimatum(iToCivID, i(received.get(3)), (Ultimatum_GameData)CFG.deserialize(bin(received.get(4))));
                }

                CFG.menuManager.rebuildInGame_Messages();
                Game_Render.updateRenderer();
            } catch (ClassNotFoundException | IOException var3) {
            }

        });
        this.immediateActionHandlers.put("rm", (received) -> {
            if (this.isPlayerHost()) {
                CFG.game.getCiv(i(received.get(2))).getCivilization_Diplomacy_GameData().messageBox.removeMessageM(i(received.get(3)));
            }
        });
        this.immediateActionHandlers.put("rav", (received) -> {
            int nVassalOfCivID = i(received.get(5));
            if (nVassalOfCivID != this.getCountry()) {
                List<Integer> nVassalProvinces = new ArrayList();

                for(String s : s(received.get(3)).split(",")) {
                    nVassalProvinces.add(Integer.valueOf(s));
                }

                CFG.game.releaseAVasssal(s(received.get(2)), nVassalProvinces, i(received.get(4)), nVassalOfCivID, b(received.get(6)));
                Game_Render.updateRenderer();
            }
        });
        this.immediateActionHandlers.put("cgt", (received) -> {
            int nCivID = i(received.get(2));
            if (nCivID != this.getCountry()) {
                DiplomacyManager.changeGovernmentType(nCivID, i(received.get(3)));
            }

        });
        this.immediateActionHandlers.put("kfa", (received) -> {
            int byCivID = i(received.get(3));
            if (byCivID != this.getCountry()) {
                DiplomacyManager.kickFromAlliance(i(received.get(2)), byCivID);
            }

        });
        this.immediateActionHandlers.put("cwp", (received) -> {
            int nCivID = i(received.get(3));
            if (nCivID != this.getCountry()) {
                DiplomacyManager.colonizeWastelandProvince(i(received.get(2)), nCivID);
            }

        });
        this.immediateActionHandlers.put("atc", (received) -> {
            int iCivID = i(received.get(2));
            if (iCivID != this.getCountry()) {
                DiplomacyManager.acceptTransferControl(iCivID, i(received.get(3)), i(received.get(4)));
            }

        });
        this.messageHandlers = new HashMap();
        this.messageHandlers.put("j", (received) -> {
            String joinedPlayer = s(received.get(2));
            this.queue.add(joinedPlayer);
            if (!joinedPlayer.equals(this.nickname)) {
                CFG.toast.setInView(joinedPlayer + " " + CFG.langManager.get("JoinedTheGame"), CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                CFG.toast.setTimeInView(6000);
                if (this.loadedIn && CFG.menuManager.getVisibleInGame_Players()) {
                    CFG.menuManager.rebuildInGame_Players();
                }
            } else {
                CFG.sLoading = CFG.langManager.get("WaitingInQueue");
                CFG.menuManager.setViewID(Menu.eINIT_ROOM);
            }

        });
        this.messageHandlers.put("jg", (received) -> {
            String player = s(received.get(1));
            this.players.putIfAbsent(player, new PlayerInfo(player));
            this.queue.remove(player);
            if (this.loadedIn && !player.equals(this.getNickname())) {
                if (CFG.menuManager.getVisibleInGame_Players()) {
                    CFG.menuManager.rebuildInGame_Players();
                }

                CFG.menuManager.getInGame().updateLanguage();
            }

        });
        this.messageHandlers.put("cmd", (received) -> {
            if (this.isHost) {
                this.cmdQueue.add(received);
            }
        });
        this.messageHandlers.put("cmdi", (received) -> {
            ActionHandler handler = this.immediateActionHandlers.get(s(received.get(1)));

            try {
                handler.handle(received);
            } catch (Throwable t) {
                CFG.exceptionStack(t);
            }

        });
        this.messageHandlers.put("cs", (received) -> {
            if (this.isHost) {
                int countryID = i(received.get(1));
                if (!this.selectedCountries.contains(countryID) && !CFG.game.getCiv(countryID).getCivTag().equals("neu")) {
                    this.sendMessage("countryselected", countryID, s(received.get(2)));
                } else {
                    this.sendMessage("countryselected", -1, s(received.get(2)));
                }
            }
        });
        this.messageHandlers.put("countryselected", (received) -> {
            int countryID = i(received.get(1));
            String nickname2 = s(received.get(2));
            if (countryID == -1) {
                if (!nickname2.equals(this.nickname)) {
                    return;
                }

                CFG.toast.setInView(CFG.langManager.get("CountryAlreadySelected"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                CFG.toast.setTimeInView(6000);
            } else {
                this.selectedCountries.add(countryID);
                PlayerInfo pi = this.players.get(nickname2);
                pi.countryId = countryID;

                try {
                    CFG.game.getCiv(countryID).civGameData.leaderData.setName(nickname2);
                } catch (NullPointerException var8) {
                    LeaderOfCiv_GameData tempLeaderData = new LeaderOfCiv_GameData();
                    tempLeaderData.setName(nickname2);
                    tempLeaderData.setDay(25);
                    tempLeaderData.setMonth(2);
                    tempLeaderData.setYear(1970);
                    tempLeaderData.setTag(nickname2);
                    Leader_GameData tempLeader = new Leader_GameData();
                    tempLeader.addCiv(CFG.game.getCiv(countryID).getCivTag());
                    tempLeader.setLeaderOfCiv(tempLeaderData);
                    CFG.game.getCiv(countryID).civGameData.setLeader(tempLeaderData);
                    CFG.game.build_Leaders();
                }

                if (!nickname2.equals(this.nickname)) {
                    if (this.loadedIn && CFG.menuManager.getVisibleInGame_Players()) {
                        CFG.menuManager.rebuildInGame_Players();
                    }

                    return;
                }

                this.setCountry(countryID);
                if (!this.isPlayerHost()) {
                    CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getCiv(countryID).getCapitalProvinceID());
                    CFG.game.setActiveProvinceID(CFG.game.getCiv(countryID).getCapitalProvinceID());
                    CFG.setActiveCivInfo(countryID);
                    CFG.updateActiveCivInfo_CreateNewGame();
                    if (CFG.FOG_OF_WAR > 0) {
                        if (CFG.FOG_OF_WAR != 2) {
                            CFG.gameAction.buildFogOfWar(0);
                        } else {
                            CFG.gameAction.buildFogOfWar(0);

                            for(int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                                CFG.game.getProvince(i).updateProvinceBorder();
                            }

                            Game_Render.updateDrawCivRegionNames_FogOfWar();
                        }
                    }

                    CFG.menuManager.setViewIDWithoutAnimation(Menu.eSTART_THE_GAME);

                    for(int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                        CFG.game.getProvince(i).updateDrawArmy();
                    }
                }
            }

        });
        this.messageHandlers.put("e", (received) -> {
            CFG.toast.setInView(CFG.langManager.get(s(received.get(1))), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
            CFG.toast.setTimeInView(6000);
        });
        this.messageHandlers.put("roomhosted", (received) -> {
            this.players.put(this.getNickname(), new PlayerInfo(this.getNickname()));
            CFG.manager.setHost(true);
            CFG.menuManager.updateCreateNewGame_Top();
            CFG.menuManager.rebuildCreate_NewGame_Civ_Info_Diplomacy();
            CFG.menuManager.getCreateNewGame_CivInfo_updateLanguage();
            CFG.menuManager.setViewID(Menu.eCREATE_NEW_GAME);
            CFG.menuManager.setVisible_CreateNewGame_Options(true);
            CFG.menuManager.setVisible_CreateNewGame_CivInfo(true);
            this.joined = true;
        });
        this.messageHandlers.put("l", (received) -> {
            if (this.loadedIn) {
                String leftNick = s(received.get(1));
                PlayerInfo pi = this.players.get(leftNick);
                CFG.toast.setInView(leftNick + " " + CFG.langManager.get("LeftTheGame"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE);
                CFG.toast.setTimeInView(6000);
                if (this.queue.contains(leftNick)) {
                    this.queue.remove(leftNick);
                } else {
                    if (pi.countryId != -1) {
                        CFG.game.getCiv(pi.countryId).civGameData.setLeader(null);
                        this.selectedCountries.remove(pi.countryId);
                    }

                    if (pi.ready) {
                        --this.readyCount;
                    }

                    this.players.remove(leftNick);
                }

                CFG.menuManager.getInGame().updateLanguage();
                if (CFG.menuManager.getVisibleInGame_Players()) {
                    CFG.menuManager.rebuildInGame_Players();
                }

                if (this.readyCount == this.players.size() && this.isPlayerHost()) {
                    CFG.gameAction.endOfInputOrdersMultiplayer();
                }

            }
        });
        this.messageHandlers.put("r", (received) -> {
            if (this.loadedIn) {
                ++this.readyCount;
                PlayerInfo player = this.players.get(s(received.get(1)));
                player.ready = true;
                CFG.soundsManager.playSound(SoundsManager.SOUND_CLICK3, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
                int pCid = player.countryId;
                Civilization civ = CFG.game.getCiv(pCid);
                if (this.isHost) {
                    civ.setSpendings_Goods(f(received.get(2)));
                    civ.setSpendings_Investments(f(received.get(3)));
                    civ.setSpendings_Research(f(received.get(4)));
                    civ.setTaxationLevel(f(received.get(5)));
                    int administration = i(received.get(6)) - civ.civGameData.skills.POINTS_ADMINISTRATION;
                    int colonization = i(received.get(7)) - civ.civGameData.skills.POINTS_COLONIZATION;
                    int economy = i(received.get(8)) - civ.civGameData.skills.POINTS_ECONOMY_GROWTH;
                    int production = i(received.get(9)) - civ.civGameData.skills.POINTS_INCOME_PRODUCTION;
                    int taxation = i(received.get(10)) - civ.civGameData.skills.POINTS_INCOME_TAXATION;
                    int military = i(received.get(11)) - civ.civGameData.skills.POINTS_MILITARY_UPKEEP;
                    int growth = i(received.get(12)) - civ.civGameData.skills.POINTS_POP_GROWTH;
                    int research = i(received.get(13)) - civ.civGameData.skills.POINTS_RESEARCH;

                    while(research-- > 0) {
                        SkillsManager.add_Research(pCid);
                    }

                    while(growth-- > 0) {
                        SkillsManager.add_PopGrowth(pCid);
                    }

                    while(military-- > 0) {
                        SkillsManager.add_MilitaryUpkeep(pCid);
                    }

                    while(taxation-- > 0) {
                        SkillsManager.add_IncomeTaxation(pCid);
                    }

                    while(production-- > 0) {
                        SkillsManager.add_IncomeProduction(pCid);
                    }

                    while(economy-- > 0) {
                        SkillsManager.add_EcoGrowth(pCid);
                    }

                    while(colonization-- > 0) {
                        SkillsManager.add_Colonization(pCid);
                    }

                    while(administration-- > 0) {
                        SkillsManager.add_Administration(pCid);
                    }
                }

                CFG.menuManager.getInGame().updateLanguage();
                if (this.loadedIn && CFG.menuManager.getVisibleInGame_Players()) {
                    CFG.menuManager.rebuildInGame_Players();
                }

                if (this.readyCount == this.players.size() && this.isHost) {
                    CFG.gameAction.endOfInputOrdersMultiplayer();
                }

            }
        });
        this.messageHandlers.put("host", (received) -> {
            this.setHost(true);
            this.sendMessage("nh");
            this.sendUpdate();
        });
        this.messageHandlers.put("nh", (received) -> {
            if (!this.isHost) {
                CFG.toast.setInView(CFG.langManager.get("NewHost"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
                CFG.toast.setTimeInView(6000);
            }

            this.setReady(true);
        });
        this.messageHandlers.put("say", (received) -> {
            CFG.toast.setInView(s(received.get(1)), CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
            CFG.toast.setTimeInView(6000);
        });
        this.messageHandlers.put("k", (received) -> {
            if (this.loadedIn) {
                String leftNick = s(received.get(1));
                PlayerInfo pi = this.players.remove(leftNick);
                CFG.toast.setInView(leftNick + " " + CFG.langManager.get("WasKicked"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE);
                CFG.toast.setTimeInView(3000);
                if (pi.countryId != -1) {
                    CFG.game.getCiv(pi.countryId).civGameData.setLeader(null);
                    this.selectedCountries.remove(pi.countryId);
                }

                if (pi.ready) {
                    --this.readyCount;
                }
                if(getNickname().equals(leftNick)){
                    kicked();
                }
                this.players.remove(leftNick);
                CFG.menuManager.getInGame().updateLanguage();
                if (CFG.menuManager.getVisibleInGame_Players()) {
                    CFG.menuManager.rebuildInGame_Players();
                }

                if (this.readyCount == this.players.size() && this.isPlayerHost()) {
                    CFG.gameAction.endOfInputOrdersMultiplayer();
                }

            }
        });
        this.messageHandlers.put("RO", (received) -> {
            Value roomArrayValue = received.get(1);
            Array<JsonValue> parsed = new Array<>();
            JsonReader reader = new JsonReader();

            for(Value roomValue : roomArrayValue.asArrayValue()) {
                parsed.add(reader.parse(roomValue.toString()));
            }

            if ((this.rooms.get()).size > 0) {
                this.rooms.set(new Array<>());
            } else {
                this.rooms.set(parsed);
            }
            this.selectedRoom.set(null);
            CFG.menuManager.setViewID(Menu.eMULTIPLAYER_ROOMS);

        });
        this.messageHandlers.put("v", (received) -> {
            if (!CFG.VERSION.equals(s(received.get(1)))) {
                CFG.GO_TO_LINK = "https://aohmod.top";
                CFG.setDialogType(Dialog.GO_TO_LINK);
                CFG.toast.setInView(CFG.langManager.get("UpdateAvailable"), CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                CFG.toast.setTimeInView(1000000000);
            } else {
                CFG.toast.setInView(CFG.langManager.get("UpToDate"), CFG.COLOR_TEXT_MODIFIER_POSITIVE);
                CFG.toast.setTimeInView(6000);
            }

        });
        CFG.settingsManager.CONTINUOUS_RENDERING = true;
        //marksShuniji();
        try {
            FileHandle handle = Gdx.files.local("mp/nickname");
            if(handle.exists()) {
                setNickname(Gdx.files.local("mp/nickname").readString());
            }
        }catch (Exception ignored){

        }
    }
    protected void marksShuniji() {
        this.sendMessage("Shuniji_Engine");
    }

    protected void showRooms() {
        this.sendMessage("getrooms");
    }

    protected void setCountry(int countryID) {
        this.playerCountry.set(countryID);
        CFG.game.getPlayer(0).setCivID(countryID);
        CFG.game.getPlayer(0).loadPlayersFlag();
    }

    protected void setReady(boolean ready) {
        this.isReady = ready;
        if (ready) {
            Civilization civ = CFG.game.getCiv(this.getCountry());
            this.sendMessage("r", this.getNickname(), civ.getSpendings_Goods(), civ.getSpendings_Investments(), civ.getSpendings_Research(), civ.getTaxationLevel(), civ.civGameData.skills.POINTS_ADMINISTRATION, civ.civGameData.skills.POINTS_COLONIZATION, civ.civGameData.skills.POINTS_ECONOMY_GROWTH, civ.civGameData.skills.POINTS_INCOME_PRODUCTION, civ.civGameData.skills.POINTS_INCOME_TAXATION, civ.civGameData.skills.POINTS_MILITARY_UPKEEP, civ.civGameData.skills.POINTS_POP_GROWTH, civ.civGameData.skills.POINTS_RESEARCH);
            RTS.pauseUnpauseM();
        }

    }

    public void sendMessage(Object... args) {
        try {
            this.send(ByteBuffer.wrap(packMessage(args)));
        } catch (WebsocketNotConnectedException var3) {
            this.onlineGame = false;
            Gdx.app.postRunnable(() -> {
                CFG.menuManager.setViewID(Menu.eMAINMENU);
                CFG.menuManager.setBackAnimation(true);
                CFG.menuManager.tryToReconnect();
            });
        }

    }

    protected void prepareNewTurn() {
        this.readyCount = 0;

        for(PlayerInfo p : this.players.values()) {
            p.ready = false;
        }

        this.setReady(false);
        CFG.menuManager.getInGame().updateLanguage();
        if (this.loadedIn && CFG.menuManager.getVisibleInGame_Players()) {
            CFG.menuManager.rebuildInGame_Players();
        }

        RTS.resetTimeM();
        RTS.pauseUnpauseM();
        CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
        CFG.menuManager.showReport();
        CFG.menuManager.rebuildInGame_Messages();
        this.sendUpdate();
    }

    public void selectCountry(int countryID) {
        if (this.isPlayerHost()) {
            CFG.game.getPlayer(0).setCivID(countryID);
            Menu_CreateNewGame.newGame();
            if (this.loadSaved) {
                for(Civilization civ : CFG.game.lCivs) {
                    civ.civGameData.reportData = new ArrayList();
                }
            }

            String name = this.getNickname();
            PlayerInfo pi = this.players.get(name);
            pi.countryId = countryID;
            this.selectedCountries.add(countryID);
            this.sendMessage("setscenario", CFG.game.getGameScenarios().getScenarioName(CFG.game.getScenarioID()));

            try {
                CFG.game.getCiv(countryID).civGameData.leaderData.setName(name);
            } catch (NullPointerException var7) {
                LeaderOfCiv_GameData tempLeaderData = new LeaderOfCiv_GameData();
                tempLeaderData.setName(name);
                tempLeaderData.setDay(25);
                tempLeaderData.setMonth(2);
                tempLeaderData.setYear(1970);
                tempLeaderData.setTag(name);
                Leader_GameData tempLeader = new Leader_GameData();
                tempLeader.addCiv(CFG.game.getCiv(countryID).getCivTag());
                tempLeader.setLeaderOfCiv(tempLeaderData);
                CFG.game.getCiv(countryID).civGameData.setLeader(tempLeaderData);
                CFG.game.build_Leaders();
            }

            this.setCountry(countryID);
            this.sendUpdate();
        } else {
            this.sendMessage("cs", countryID, this.nickname);
        }

    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() {
        return this.nickname;
    }

    public boolean isPlayerHost() {
        return this.isHost;
    }

    public void setRoomName(String name) {
        this.roomname = name;
    }

    public String getRoomName() {
        return this.roomname;
    }

    public void setPassword(String pass) {
        this.password = pass;
    }

    public String getPassword() {
        return this.password;
    }

    public void setHost(boolean host) {
        this.isHost = host;
    }

    public int getCountry() {
        return this.playerCountry.get();
    }

    protected boolean isReady() {
        return this.isReady;
    }

    protected void joinRoom() {
        try {
            Gdx.files.local("mp/nickname").writeString(getNickname(), false);
        }catch (Exception ignored){

        }
        this.sendMessage("j", this.sanitizeString(this.getNickname()), this.sanitizeString(this.getRoomName()), this.sanitizeString(this.getPassword()));
        CFG.menuManager.updateCreateNewGame_Top();
        CFG.menuManager.rebuildCreate_NewGame_Civ_Info_Diplomacy();
        CFG.menuManager.getCreateNewGame_CivInfo_updateLanguage();
        CFG.settingsManager.CONFIRM_NO_ORDERS = true;
    }

    private String sanitizeString(String s) {
        if (s == null) {
            return "";
        } else {
            s = s.trim();
            if (s.length() > 64) {
                s = s.substring(0, 64);
            }

            return s.replaceAll("[\\p{Cntrl}]", "");
        }
    }

    protected void hostRoom() {
        try {
            Gdx.files.local("mp/nickname").writeString(getNickname(), false);
        }catch (Exception ignored){

        }
        this.sendMessage("hr", this.sanitizeString(this.getNickname()), this.sanitizeString(this.getRoomName()), this.sanitizeString(this.getPassword()));
    }

    protected void leaveRoom() {
        if (!this.players.get(this.getNickname()).ready) {
            RTS.pauseUnpauseM();
        }

        this.sendMessage("l", this.getNickname());
        if (!CFG.menuManager.getVisible_CreateNewGame_Options_Pallets() && !CFG.menuManager.getVisible_CreateNewGame_Options_Scenarios()) {
            CFG.menuManager.getColorPicker().setVisible(false, null);
            CFG.game.disableDrawCivlizationsRegions_Players();
            CFG.game.setActiveProvinceID(-1);
            CFG.menuManager.setViewID(Menu.eMAINMENU);
            CFG.menuManager.setBackAnimation(true);
        } else {
            CFG.menuManager.setVisible_CreateNewGame_Options(true);
        }

        this.selectedCountries.clear();
        this.players.clear();
        this.isReady = false;
        this.readyCount = 0;
        this.playerCountry.set(-1);
        CFG.manager.setHost(false);
        this.joined = false;
        this.queue.clear();
        this.loadedIn = false;
        CFG.menuManager.getInGame_ProvinceInfo().getMenuElement(0).setClickable(true);
        CFG.game.loadScenario(false);
        CFG.menuManager.updateCreateNewGame_Top();
        CFG.menuManager.rebuildCreate_NewGame_Civ_Info_Diplomacy();
        CFG.menuManager.getCreateNewGame_CivInfo_updateLanguage();
        this.roomname = null;
        this.password = null;
        this.turnDataChunks.clear();
    }

    protected void kicked() {
        RTS.pauseUnpauseM();
        if (!CFG.menuManager.getVisible_CreateNewGame_Options_Pallets() && !CFG.menuManager.getVisible_CreateNewGame_Options_Scenarios()) {
            CFG.menuManager.getColorPicker().setVisible(false, null);
            CFG.game.disableDrawCivlizationsRegions_Players();
            CFG.game.setActiveProvinceID(-1);
            CFG.menuManager.setViewID(Menu.eMAINMENU);
            CFG.menuManager.setBackAnimation(true);
        } else {
            CFG.menuManager.setVisible_CreateNewGame_Options(true);
        }

        this.selectedCountries.clear();
        this.players.clear();
        this.isReady = false;
        this.readyCount = 0;
        this.playerCountry.set(-1);
        CFG.manager.setHost(false);
        this.joined = false;
        this.queue.clear();
        this.loadedIn = false;
        CFG.menuManager.getInGame_ProvinceInfo().getMenuElement(0).setClickable(true);
        CFG.game.loadScenario(false);
        CFG.menuManager.updateCreateNewGame_Top();
        CFG.menuManager.rebuildCreate_NewGame_Civ_Info_Diplomacy();
        CFG.menuManager.getCreateNewGame_CivInfo_updateLanguage();
        this.roomname = null;
        this.password = null;
        this.turnDataChunks.clear();
    }

    protected void leaveQueue() {
        this.sendMessage("l", this.getNickname());
        this.roomname = null;
        this.password = null;
        this.turnDataChunks.clear();
        CFG.menuManager.setViewID(Menu.eMAINMENU);
        CFG.menuManager.setBackAnimation(true);
    }

    public void onOpen(ServerHandshake sh) {
        if (!CFG.menuManager.getInInitMenu()) {
            CFG.toast.setInView(CFG.langManager.get("ConnectedToServer"));
            if (CFG.manager.getRoomName() != null) {
                CFG.manager.joinRoom();
            }
        }

        this.connectionRetries = 0;
    }

    public void onMessage(String buf) {
    }

    public void onMessage(ByteBuffer buf) {
        buf.order(ByteOrder.BIG_ENDIAN);
        byte hdr = buf.get();
        int payloadLen = buf.remaining();
        byte[] payload = new byte[payloadLen];
        buf.get(payload);

        try {
            if (hdr == 1) {
                try (MessageUnpacker unpacker = MessagePack.newDefaultUnpacker(payload)) {
                    Value v = unpacker.unpackValue();
                    ArrayValue arr = v.asArrayValue();
                    String type = s(arr.get(0));
                    ActionHandler handler = this.messageHandlers.get(type);

                    try {
                        handler.handle(arr);
                    } catch (Throwable t) {
                        CFG.exceptionStack(t);
                    }
                }
            } else if (hdr == 2) {
                if (this.isHost) {
                    return;
                }

                try (MessageUnpacker unpacker = MessagePack.newDefaultUnpacker(payload)) {
                    Value v = unpacker.unpackValue();
                    ArrayValue arr = v.asArrayValue();
                    String tag = arr.get(0).asStringValue().asString();
                    if ("turnChunksPart".equals(tag)) {
                        long turnId = arr.get(1).asIntegerValue().toLong();
                        int totalParts = (int)arr.get(2).asIntegerValue().toLong();
                        int partIndex = (int)arr.get(3).asIntegerValue().toLong();
                        byte[] partData = arr.get(4).asBinaryValue().asByteArray();
                        TurnAssembler ta = this.assemblers.computeIfAbsent(turnId, (idx) -> new TurnAssembler(totalParts));
                        if (ta.totalParts != totalParts) {
                            Gdx.app.error("Multiplayer", "Part metadata mismatch for turnId " + turnId);
                            this.assemblers.remove(turnId);
                            return;
                        }

                        ta.addPart(partIndex, partData);
                        if (ta.isComplete()) {
                            try {
                                byte[] compressed = ta.assemble();
                                byte[] envelopeBytes = inflateRaw(compressed);

                                try (MessageUnpacker envUnpacker = MessagePack.newDefaultUnpacker(envelopeBytes)) {
                                    label286: {
                                        Value envVal = envUnpacker.unpackValue();
                                        if (envVal.isArrayValue()) {
                                            ArrayValue envArr = envVal.asArrayValue();
                                            if (envArr.size() >= 2 && envArr.get(0).isStringValue() && "turnChunks".equals(envArr.get(0).asStringValue().asString())) {
                                                if (!envArr.get(1).isMapValue()) {
                                                    Gdx.app.error("Multiplayer", "turnChunks map missing");
                                                    this.assemblers.remove(turnId);
                                                    return;
                                                }

                                                MapValue m = envArr.get(1).asMapValue();
                                                Iterator var21 = m.entrySet().iterator();

                                                while(true) {
                                                    if (!var21.hasNext()) {
                                                        break label286;
                                                    }

                                                    Map.Entry<Value, Value> entry = (Map.Entry)var21.next();
                                                    String id = entry.getKey().asStringValue().asString();
                                                    Value val = entry.getValue();
                                                    if (val.isBinaryValue()) {
                                                        byte[] chunkPayload = val.asBinaryValue().asByteArray();
                                                        this.turnDataChunks.put(id, chunkPayload);
                                                    }
                                                }
                                            }

                                            Gdx.app.error("Multiplayer", "Malformed turnChunks header");
                                            this.assemblers.remove(turnId);
                                            return;
                                        }

                                        Gdx.app.error("Multiplayer", "Malformed turnChunks envelope");
                                        this.assemblers.remove(turnId);
                                        return;
                                    }
                                }

                                this.assemblers.remove(turnId);
                                if (!this.joined) {
                                    StringBuilder content = new StringBuilder(!this.turnDataChunks.isEmpty() ? "" : "No Packets Incoming");
                                    for (String s : this.turnDataChunks.keySet()) {
                                        content.append(s).append(";");
                                    }
                                    Gdx.app.log("AoC","NPI "+content);
                                    CFG.sLoading = CFG.langManager.get("WaitingInQueue") + " - " + content ;
                                    if (this.turnDataChunks.keySet().containsAll(EXPECTED_CHUNKS)) {
                                        this.checkMap();
                                        return;
                                    }
                                } else if (this.turnDataChunks.keySet().containsAll(EXPECTED_TURN_CHUNKS)) {
                                    Gdx.app.postRunnable(() -> MultiplayerManager.this.updateGame());
                                    return;
                                }

                                return;
                            } catch (IOException var32) {
                                this.assemblers.remove(turnId);
                                return;
                            }
                        }

                        return;
                    }

                    Gdx.app.error("Multiplayer", "Unexpected tag: " + tag);
                }

                return;
            }
        } catch (IOException var34) {
        }

    }

    protected final int processActions(int maxToProcess) {
        if (!this.processing.compareAndSet(false, true)) {
            return 0;
        } else {
            int processed = 0;

            ArrayValue cmd;
            try {
                while(processed < maxToProcess && (cmd = this.cmdQueue.poll()) != null) {
                    try {
                        String rawKey = s(cmd.get(1));
                        String key = rawKey == null ? "" : rawKey.trim();
                        ActionHandler handler = this.actionHandlers.get(key);
                        if (handler != null) {
                            try {
                                handler.handle(cmd);
                            } catch (Throwable var25) {
                                Throwable t = var25;

                                try {
                                    CFG.exceptionStack(t);
                                } catch (Throwable var24) {
                                }
                            }
                        }
                    } catch (Throwable var26) {
                        Throwable outer = var26;

                        try {
                            CFG.exceptionStack(outer);
                        } catch (Throwable var23) {
                        }
                    } finally {
                        ++processed;
                    }
                }
            } finally {
                this.processing.set(false);
            }

            return processed;
        }
    }

    protected final void processActions() {
        this.processActions(Integer.MAX_VALUE);
    }

    protected final void declareWar(int iAgressorCivID, int iCivB, boolean forceWar) {
        if (iAgressorCivID != 0 && iCivB != 0 && iAgressorCivID != iCivB && !CFG.game.getCivsAtWar(iAgressorCivID, iCivB)) {
            if (CFG.game.getCivTruce(iAgressorCivID, iCivB) <= 0) {
                if (forceWar || CFG.game.canDeclareWar_TribalColonize_NeedsToBorder(iAgressorCivID, iCivB)) {
                    this.sendMessage("cmdi", "dw", iAgressorCivID, iCivB, forceWar, this.getCountry());
                    Save_Civ_GameData var10000 = CFG.game.getCiv(iAgressorCivID).civGameData;
                    var10000.civAggresionLevel += 0.025F + 0.575F * ((float)CFG.game.getCiv(iAgressorCivID).getNumOfProvinces() / (float)CFG.oAI.PLAYABLE_PROVINCES / 5.0F);
                    Game_Calendar.TURNS_SINCE_LAST_WAR = 0;
                    if (iAgressorCivID == CFG.game.getCiv(iCivB).getPuppetOfCivID()) {
                        for(int i = 1; i < CFG.game.getCivsSize(); ++i) {
                            if (i != iAgressorCivID && i != iCivB && CFG.game.getCiv(i).getPuppetOfCivID() == iAgressorCivID) {
                                CFG.game.setCivRelation_OfCivB(i, iAgressorCivID, CFG.game.getCivRelation_OfCivB(i, iAgressorCivID) - 45.0F - (float)CFG.oR.nextInt(22));
                            }
                        }
                    }

                    CFG.game.war_CheckDiplomacy(iAgressorCivID, iCivB);
                    if (CFG.game.getCiv(iCivB).getPuppetOfCivID() != iCivB && CFG.game.getWarID(iAgressorCivID, CFG.game.getCiv(iCivB).getPuppetOfCivID()) >= 0) {
                        CFG.game.joinWar(iCivB, iAgressorCivID, CFG.game.getWarID(iAgressorCivID, CFG.game.getCiv(iCivB).getPuppetOfCivID()));
                    } else {
                        for(int i = 0; i < CFG.game.getCiv(iCivB).civGameData.iVassalsSize; ++i) {
                            if (CFG.game.getWarID(iAgressorCivID, CFG.game.getCiv(iCivB).civGameData.lVassals.get(i).iCivID) >= 0) {
                                CFG.game.joinWar(iCivB, iAgressorCivID, CFG.game.getWarID(iAgressorCivID, CFG.game.getCiv(iCivB).civGameData.lVassals.get(i).iCivID));
                                return;
                            }
                        }

                        if (CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() != iAgressorCivID && CFG.game.getWarID(iCivB, CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID()) >= 0) {
                            CFG.game.joinWar(iAgressorCivID, iCivB, CFG.game.getWarID(iCivB, CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID()));
                        } else {
                            for(int var9 = 0; var9 < CFG.game.getCiv(iAgressorCivID).civGameData.iVassalsSize; ++var9) {
                                if (CFG.game.getWarID(iCivB, CFG.game.getCiv(iAgressorCivID).civGameData.lVassals.get(var9).iCivID) >= 0) {
                                    CFG.game.joinWar(iAgressorCivID, iCivB, CFG.game.getWarID(iCivB, CFG.game.getCiv(iAgressorCivID).civGameData.lVassals.get(var9).iCivID));
                                    return;
                                }
                            }

                            CFG.game.setCivRelation_OfCivB(iAgressorCivID, iCivB, -100.0F);
                            CFG.game.setCivRelation_OfCivB(iCivB, iAgressorCivID, -100.0F);
                            CFG.game.addWarData(iAgressorCivID, iCivB);

                            for(int var10 = CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.iWarPreparationsSize - 1; var10 >= 0; --var10) {
                                if (CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.warPreparations.get(var10).onCivID == iCivB) {
                                    CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.warPreparations.remove(var10);
                                    CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.iWarPreparationsSize = CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.warPreparations.size();
                                }
                            }

                            for(int var11 = CFG.game.getCiv(iCivB).civGameData.civPlans.iWarPreparationsSize - 1; var11 >= 0; --var11) {
                                if (CFG.game.getCiv(iCivB).civGameData.civPlans.warPreparations.get(var11).onCivID == iAgressorCivID) {
                                    CFG.game.getCiv(iCivB).civGameData.civPlans.warPreparations.remove(var11);
                                    CFG.game.getCiv(iCivB).civGameData.civPlans.iWarPreparationsSize = CFG.game.getCiv(iCivB).civGameData.civPlans.warPreparations.size();
                                }
                            }

                            for(int var12 = 1; var12 < CFG.game.getCivsSize(); ++var12) {
                                if (var12 != iCivB && var12 != iAgressorCivID && CFG.game.getCiv(var12).getNumOfProvinces() > 0) {
                                    if (CFG.game.getDefensivePact(var12, iCivB) > 0) {
                                        CFG.game.joinWar(var12, iAgressorCivID, CFG.game.getWarID(iAgressorCivID, iCivB));
                                    } else if (CFG.game.getGuarantee(var12, iCivB) > 0) {
                                        CFG.game.joinWar(var12, iAgressorCivID, CFG.game.getWarID(iAgressorCivID, iCivB));
                                    }
                                }
                            }

                            CFG.game.getCiv(iCivB).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_War(iAgressorCivID, iCivB));
                            if (iAgressorCivID != CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() && CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() != iCivB) {
                                CFG.game.getCiv(CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_War_CivIsAtWar(iAgressorCivID, iCivB));
                            }

                            if (iCivB != CFG.game.getCiv(iCivB).getPuppetOfCivID() && CFG.game.getCiv(iCivB).getPuppetOfCivID() != iAgressorCivID) {
                                CFG.game.getCiv(CFG.game.getCiv(iCivB).getPuppetOfCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_War_CivIsAtWar(iCivB, iAgressorCivID));
                            }

                            DiplomacyManager.worldRecations(35, iAgressorCivID, iCivB);
                            CFG.historyManager.addHistoryLog(new HistoryLog_WarDeclaration(iAgressorCivID, iCivB));
                            if (!CFG.SPECTATOR_MODE) {
                                try {
                                    if (CFG.game.getCiv(iAgressorCivID).getAllianceID() <= 0) {
                                        if (CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() != CFG.game.getCiv(iAgressorCivID).getCivID()) {
                                            for(int j = 0; j < CFG.game.getPlayersSize(); ++j) {
                                                if (CFG.game.getCivsAtWar(CFG.game.getPlayer(j).getCivID(), iCivB) && CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() == CFG.game.getPlayer(j).getCivID()) {
                                                    CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iAgressorCivID, iCivB));
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        for(int var13 = 0; var13 < CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilizationsSize(); ++var13) {
                                            if (CFG.game.getCiv(CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilization(var13)).getNumOfProvinces() > 0 && CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilization(var13) != iAgressorCivID) {
                                                for(int j2 = 0; j2 < CFG.game.getPlayersSize(); ++j2) {
                                                    if (CFG.game.getCiv(CFG.game.getPlayer(j2).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iAgressorCivID).getAllianceID() == CFG.game.getCiv(CFG.game.getPlayer(j2).getCivID()).getAllianceID() && iAgressorCivID != CFG.game.getPlayer(j2).getCivID() && CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilization(var13) != CFG.game.getPlayer(j2).getCivID()) {
                                                        CFG.game.getCiv(CFG.game.getPlayer(j2).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iAgressorCivID, iCivB));
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    if (CFG.game.getCiv(iCivB).getAllianceID() > 0) {
                                        for(int var14 = 0; var14 < CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilizationsSize(); ++var14) {
                                            if (CFG.game.getCiv(CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilization(var14)).getNumOfProvinces() > 0 && CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilization(var14) != iCivB) {
                                                for(int j2 = 0; j2 < CFG.game.getPlayersSize(); ++j2) {
                                                    if (CFG.game.getCiv(CFG.game.getPlayer(j2).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iCivB).getAllianceID() == CFG.game.getCiv(CFG.game.getPlayer(j2).getCivID()).getAllianceID() && iCivB != CFG.game.getPlayer(j2).getCivID() && CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilization(var14) != CFG.game.getPlayer(j2).getCivID()) {
                                                        CFG.game.getCiv(CFG.game.getPlayer(j2).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iCivB, iAgressorCivID));
                                                    }
                                                }
                                            }
                                        }
                                    } else if (CFG.game.getCiv(iCivB).getPuppetOfCivID() != CFG.game.getCiv(iCivB).getCivID()) {
                                        for(int j = 0; j < CFG.game.getPlayersSize(); ++j) {
                                            if (CFG.game.getCivsAtWar(CFG.game.getPlayer(j).getCivID(), iAgressorCivID) && CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iCivB).getPuppetOfCivID() == CFG.game.getPlayer(j).getCivID()) {
                                                CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iCivB, iAgressorCivID));
                                                break;
                                            }
                                        }
                                    }
                                } catch (IndexOutOfBoundsException var7) {
                                }
                            }

                            DiplomacyManager.updateFriendlyCiv(iAgressorCivID, iCivB);
                        }
                    }
                }
            }
        }
    }

    protected final int releaseAVasssal(String nTag, List<Integer> nVassalProvinces, int nCapitalProvinceID, int nVassalOfCivID, boolean canChangeTypeOfGoverment_AI) {
        if (nVassalOfCivID == this.getCountry()) {
            String p = "";

            for(int id : nVassalProvinces) {
                p = p + id + ",";
            }

            this.sendMessage("cmdi", "rav", nTag, p, nCapitalProvinceID, nVassalOfCivID, canChangeTypeOfGoverment_AI);
        }

        try {
            for(int i3 = nVassalProvinces.size() - 1; i3 >= 0; --i3) {
                if (CFG.game.getProvince(nVassalProvinces.get(i3)).getIsCapital()) {
                    nVassalProvinces.remove(i3);
                }
            }

            for(int var30 = nVassalProvinces.size() - 1; var30 >= 0; --var30) {
                if (CFG.game.getProvince(nVassalProvinces.get(var30)).getCivID() != nVassalOfCivID || CFG.game.getProvince(nVassalProvinces.get(var30)).isOccupied()) {
                    nVassalProvinces.remove(var30);
                }
            }

            if (nVassalProvinces.isEmpty()) {
                return -1;
            } else {
                int tempArmy0 = 0;
                int nCivID = -1;
                int nCivID_TRUE_Ideology_CivID = -1;

                for(int i2 = 1; i2 < CFG.game.getCivsSize(); ++i2) {
                    if (CFG.game.getCiv(i2).getCivTag().equals(nTag)) {
                        nCivID_TRUE_Ideology_CivID = i2;
                        break;
                    }
                }

                if (canChangeTypeOfGoverment_AI) {
                    Game var10000 = CFG.game;
                    String var10001 = CFG.ideologiesManager.getRealTag(nTag);
                    String newTagOfCiv;
                    if (var10000.isCivTagAvailable(newTagOfCiv = var10001 + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nVassalOfCivID).getIdeologyID()).getExtraTag())) {
                        nTag = newTagOfCiv;
                    }
                }

                if (!CFG.game.getCiv(nVassalOfCivID).getControlledByPlayer() && CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nVassalOfCivID).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) {
                    int newTagIdeology = CFG.ideologiesManager.getIdeologyID(nTag);
                    if (CFG.ideologiesManager.getIdeology(newTagIdeology).CAN_BECOME_CIVILIZED < 0) {
                        return -1;
                    }
                }

                if (nCapitalProvinceID >= 0) {
                    tempArmy0 = CFG.game.getProvince(nCapitalProvinceID).getArmy(0);
                } else {
                    for(int var24 = 1; var24 < CFG.game.getCivsSize(); ++var24) {
                        if (CFG.game.getCiv(var24).getCivTag().equals(nTag)) {
                            nCivID = var24;
                            break;
                        }
                    }

                    if (nCivID >= 0 && CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0) {
                        for(int var25 = nVassalProvinces.size() - 1; var25 >= 0; --var25) {
                            if (nVassalProvinces.get(var25) == CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                                nCapitalProvinceID = CFG.game.getCiv(nCivID).getCapitalProvinceID();
                                break;
                            }
                        }
                    }

                    if (nCapitalProvinceID < 0) {
                        if (nCivID_TRUE_Ideology_CivID >= 0 && CFG.game.getCiv(nCivID_TRUE_Ideology_CivID).getCapitalProvinceID() >= 0) {
                            for(int var26 = nVassalProvinces.size() - 1; var26 >= 0; --var26) {
                                if (nVassalProvinces.get(var26) == CFG.game.getCiv(nCivID_TRUE_Ideology_CivID).getCapitalProvinceID()) {
                                    nCapitalProvinceID = CFG.game.getCiv(nCivID_TRUE_Ideology_CivID).getCapitalProvinceID();
                                    break;
                                }
                            }
                        }

                        if (nCapitalProvinceID < 0) {
                            for(int var27 = nVassalProvinces.size() - 1; var27 >= 0; --var27) {
                                if (CFG.game.getProvince(nVassalProvinces.get(var27)).getCore().getHaveACore(nCivID_TRUE_Ideology_CivID)) {
                                    if (nCapitalProvinceID < 0) {
                                        nCapitalProvinceID = nVassalProvinces.get(var27);
                                    } else if (CFG.oR.nextInt(100) < 33) {
                                        nCapitalProvinceID = nVassalProvinces.get(var27);
                                    }
                                }
                            }
                        }

                        if (nCapitalProvinceID < 0) {
                            int tBest = 0;

                            for(int i = nVassalProvinces.size() - 1; i >= 0; --i) {
                                if (CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getPopulation() > CFG.game.getProvince(nVassalProvinces.get(tBest)).getPopulationData().getPopulation()) {
                                    tBest = i;
                                }
                            }

                            nCapitalProvinceID = nVassalProvinces.get(tBest);
                        }
                    }
                }

                if (CFG.game.createScenarioAddCivilization(nTag, nCapitalProvinceID, false, true, true)) {
                    for(int var28 = 0; var28 < CFG.game.getPlayersSize(); ++var28) {
                        CFG.game.getPlayer(var28).addMetCivilization(true);
                    }
                }

                if (nCivID < 0) {
                    nCivID = CFG.game.getCivsSize() - 1;

                    for(int var29 = 1; var29 < CFG.game.getCivsSize(); ++var29) {
                        if (CFG.game.getCiv(var29).getCivTag().equals(nTag)) {
                            nCivID = var29;
                            break;
                        }
                    }
                }

                CFG.game.getCiv(nCivID).setPuppetOfCivID(nVassalOfCivID);
                CFG.game.getCiv(nCivID).setVassalLiberityDesire(0.0F);
                CFG.game.getCiv(nCivID).setMoney(92L);
                String tempRealTag = CFG.ideologiesManager.getRealTag(nTag);

                for(int i = 0; i < nVassalProvinces.size(); ++i) {
                    int tArmyCivID = CFG.game.getProvince(nVassalProvinces.get(i)).getCivID();
                    int tArmy = CFG.game.getProvince(nVassalProvinces.get(i)).getArmy(0);
                    int tArmyOwner = CFG.game.getProvince(nVassalProvinces.get(i)).getArmyCivID(nVassalOfCivID);
                    CFG.game.getProvince(nVassalProvinces.get(i)).updateArmy(0);
                    CFG.game.getProvince(nVassalProvinces.get(i)).setTrueOwnerOfProvince(nCivID);
                    CFG.game.getProvince(nVassalProvinces.get(i)).setCivID(nCivID, false);
                    CFG.game.getProvince(nVassalProvinces.get(i)).updateArmy(tArmyCivID, tArmy);
                    CFG.game.getProvince(nVassalProvinces.get(i)).updateArmy(nVassalOfCivID, tArmyOwner);
                    CFG.game.getProvince(nVassalProvinces.get(i)).setRevolutionaryRisk(CFG.game.getProvince(nVassalProvinces.get(i)).getRevolutionaryRisk() * 0.185F);
                    CFG.game.getProvince(nVassalProvinces.get(i)).iIncome_Taxation = 1.0F;
                    CFG.game.getProvince(nVassalProvinces.get(i)).iIncome_Production = 1.0F;
                    CFG.game.getProvince(nVassalProvinces.get(i)).iAdministrationCost = 0.0F;
                    CFG.game.getProvince(nVassalProvinces.get(i)).saveProvinceData.iNumOfTurnsWithBalanceOnMinus = 0;

                    for(int j = CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getNationalitiesSize() - 1; j >= 0; --j) {
                        if (CFG.ideologiesManager.getRealTag(CFG.game.getCiv(CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getCivID(j)).getCivTag()).equals(tempRealTag)) {
                            CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(nCivID, CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getPopulationID(j));
                            CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getCivID(j), 0);
                        } else {
                            int randPop = (int)((float)CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getPopulationOfCivID(CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getCivID(j)) * (0.05F + (float)CFG.oR.nextInt(20) / 100.0F));
                            if (randPop > 0) {
                                CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getCivID(j), CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getPopulationOfCivID(CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getCivID(j)) - randPop);
                                CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(nCivID, CFG.game.getProvince(nVassalProvinces.get(i)).getPopulationData().getPopulationOfCivID(nCivID) + randPop);
                            }
                        }
                    }
                }

                for(int j = CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getNationalitiesSize() - 1; j >= 0; --j) {
                    int randPop;
                    if (CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getCivID(j) != nCivID && (randPop = (int)((float)CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getPopulationOfCivID(CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getCivID(j)) * (0.225F + (float)CFG.oR.nextInt(32) / 100.0F))) > 0) {
                        CFG.game.getProvince(nCapitalProvinceID).getPopulationData().setPopulationOfCivID(CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getCivID(j), CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getPopulationOfCivID(CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getCivID(j)) - randPop);
                        CFG.game.getProvince(nCapitalProvinceID).getPopulationData().setPopulationOfCivID(nCivID, CFG.game.getProvince(nCapitalProvinceID).getPopulationData().getPopulationOfCivID(nCivID) + randPop);
                    }
                }

                CFG.game.getProvince(nCapitalProvinceID).updateArmy(25);
                CFG.game.getProvince(nCapitalProvinceID).updateArmy(nVassalOfCivID, tempArmy0);
                CFG.game.getCiv(nCivID).setTechnologyLevel(CFG.game.getCiv(nVassalOfCivID).getTechnologyLevel() * (0.72F + (float)CFG.oR.nextInt(22) / 100.0F));
                CFG.game.getProvince(nCapitalProvinceID).getCore().addNewCore(nCivID, Game_Calendar.TURN_ID);
                CFG.game.getCiv(nCivID).buildNumOfUnits();
                CFG.gameAction.updateCivsHappiness(nCivID);
                CFG.gameAction.updateCivsMovementPoints(nCivID);
                CFG.gameAction.updateCivsDiplomacyPoints(nCivID);
                CFG.gameAction.buildRank_Score(nCivID);
                CFG.gameAction.buildRank_Score(nVassalOfCivID);
                CFG.gameAction.buildRank_Positions();
                int tActiveProvince = CFG.game.getActiveProvinceID();
                CFG.game.setActiveProvinceID(-1);
                CFG.game.setActiveProvinceID(tActiveProvince);
                CFG.game.buildCivilizationRegions(nCivID);
                CFG.game.buildCivilizationRegions(nVassalOfCivID);
                CFG.game.setCivRelation_OfCivB(nVassalOfCivID, nCivID, Math.min(CFG.game.getCivRelation_OfCivB(nVassalOfCivID, nCivID) + 65.0F, 65.0F));
                CFG.game.setCivRelation_OfCivB(nCivID, nVassalOfCivID, Math.min(CFG.game.getCivRelation_OfCivB(nCivID, nVassalOfCivID) + 65.0F, 65.0F));
                CFG.historyManager.addHistoryLog(new HistoryLog_IsVassal(nVassalOfCivID, nCivID));
                return nCivID;
            }
        } catch (NullPointerException | IndexOutOfBoundsException ex) {
            CFG.exceptionStack(ex);
            return -1;
        }
    }

    protected final void sendUpdate() {
        try {
            //只有房主一个玩家的时候直接本地回环
            if (this.players.size() == 1 && this.queue.isEmpty()) {
                return;
            }

            Map<String, byte[]> rawChunks = new LinkedHashMap();
            //给队列内玩家用的PlyaerList
            if (!this.queue.isEmpty()) {
                rawChunks.put("p", CFG.serialize(this.players));
            }

            Save_GameData_1 sd1 = new Save_GameData_1();
            sd1.buildData();
            rawChunks.put("1", CFG.serialize(sd1));
            Save_GameData_2 sd2 = new Save_GameData_2();
            sd2.buildData();
            rawChunks.put("2X", CFG.serialize(sd2));
            Save_GameData_3 sd3 = new Save_GameData_3();
            sd3.buildData();
            rawChunks.put("3", CFG.serialize(sd3));
            Save_GameData_4 sd4 = new Save_GameData_4();
            sd4.buildData();
            rawChunks.put("4", CFG.serialize(sd4));
            Save_GameData_6 sd6 = new Save_GameData_6();
            sd6.buildData();
            rawChunks.put("6", CFG.serialize(sd6));
            Save_GameData_7 sd7 = new Save_GameData_7();
            sd7.buildData();
            rawChunks.put("7", CFG.serialize(sd7));
            Save_GameData_8 sd8 = new Save_GameData_8();
            sd8.buildData();
            rawChunks.put("8", CFG.serialize(sd8));
            Save_GameData_9 sd9 = new Save_GameData_9();
            sd9.buildData();
            rawChunks.put("9", CFG.serialize(sd9));
            Save_GameData_10 sd10 = new Save_GameData_10();
            sd10.buildData();
            rawChunks.put("10", CFG.serialize(sd10));
            Save_GameData_11 sd11 = new Save_GameData_11();
            sd11.buildData();
            rawChunks.put("11", CFG.serialize(sd11));

            byte[] envelopeBytes;
            try (MessageBufferPacker packer = MessagePack.newDefaultBufferPacker()) {
                packer.packArrayHeader(2);
                packer.packString("turnChunks");
                packer.packMapHeader(rawChunks.size());

                for(Map.Entry<String, byte[]> e : rawChunks.entrySet()) {
                    packer.packString(e.getKey());
                    byte[] payload = e.getValue();
                    packer.packBinaryHeader(payload.length);
                    packer.addPayload(payload);
                }

                packer.close();
                envelopeBytes = packer.toByteArray();
            }

            byte[] compressed = deflateRaw(envelopeBytes);
            int totalParts = (compressed.length + 131072 - 1) / 131072;
            long turnId = this.turnIdCounter.incrementAndGet();
            if (totalParts <= 0) {
                return;
            }

            for(int partIndex = 0; partIndex < totalParts; ++partIndex) {
                int start = partIndex * 131072;
                int len = Math.min(131072, compressed.length - start);
                byte[] part = Arrays.copyOfRange(compressed, start, start + len);

                byte[] partPayload;
                try (MessageBufferPacker partPacker = MessagePack.newDefaultBufferPacker()) {
                    partPacker.packArrayHeader(5);
                    partPacker.packString("turnChunksPart");
                    partPacker.packLong(turnId);
                    partPacker.packInt(totalParts);
                    partPacker.packInt(partIndex);
                    partPacker.packBinaryHeader(part.length);
                    partPacker.addPayload(part);
                    partPacker.close();
                    partPayload = partPacker.toByteArray();
                }

                byte[] framed = new byte[1 + partPayload.length];
                framed[0] = 2;
                System.arraycopy(partPayload, 0, framed, 1, partPayload.length);
                this.send(ByteBuffer.wrap(framed));
            }
        } catch (IOException e) {
            CFG.exceptionStack(e);
        }

    }

    protected void loadGame() {
        if (!this.loadedIn) {
            CFG.sLoading = CFG.langManager.get("InitializingGame");
        }

        CFG.game.setActiveProvinceID(-1);
        CFG.game.clearMoveUnits_JustDraw_AnotherArmies();
        CFG.gameAction.setActiveTurnState(TurnStates.INPUT_ORDERS);
        Game_Calendar.TURN_ID = 1;
        CFG.PLAYER_TURNID = 0;
        Game_Action.gameEnded = false;
        CFG.menuManager.setVisibleInGame_Event(false);
        CFG.viewsManager.disableAllViews();
        CFG.viewsManager.clearData();
        CFG.viewsManager = new ViewsManager();
        this.updateGameData();
        CFG.game.sortCivilizationsAZ();
        CFG.gameNewGame.buildFormableCivilizations();
        if (CFG.SPECTATOR_MODE) {
            CFG.gameNewGame.newGame_InitPlayers_SpectatorMode();
        }

        CFG.oAI.updateExpand();

        for(int i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getCiv(i).buildNumOfUnits();
        }

        CFG.map.getMapCoordinates().setDisableMovingMap(false);
        CFG.gameAction.updateCivsMovementPoints();
        CFG.gameNewGame.build_ArmyInAnotherProvince();
        CFG.gameAction.moveRegroupArmy();
        CFG.gameAction.updateCivsHappiness();
        CFG.game_NextTurnUpdate.updateProvinceStability();
        CFG.gameNewGame.updateBudgetSpendings();
        CFG.game_NextTurnUpdate.updateInflationPeakValue();
        CFG.game_NextTurnUpdate.updatePlayableProvinces();
        TechnologyManager.updateAverageTechLevel();
        if (CFG.SANDBOX_MODE && !CFG.SPECTATOR_MODE) {
            CFG.gameNewGame.sandboxMode();
        }

        CFG.setActiveCivInfo(0);
        CFG.map.getMapBG().disposeMinimapOfCivilizations();
        SaveManager.gameCanBeContinued = true;
        this.joined = true;
        CFG.game.disableDrawCivlizationsRegions_Players();
        CFG.viewsManager.disableAllViews();
        if (CFG.map.getMapScale().getCurrentScale() < Map_Scale.STANDARD_SCALE) {
            CFG.map.getMapScale().setCurrentScale(Map_Scale.STANDARD_SCALE);
        }

        CFG.EDITOR_ACTIVE_GAMEDATA_TAG = this.getRoomName();
        CFG.startTheGameData = new Start_The_Game_Data(false);
        CFG.menuManager.setViewIDWithoutAnimation(Menu.eCREATE_NEW_GAME);
        CFG.menuManager.setVisible_CreateNewGame_Options(false);
        CFG.menuManager.setVisible_CreateNewGame_CivInfo(true);
        CFG.gameAction.buildRank_Score();
        this.readyCount = 0;
        this.setReady(false);
    }

    protected void updateGame() {
        CFG.game.clearMoveUnits_JustDraw_AnotherArmies();
        CFG.gameAction.setActiveTurnState(TurnStates.INPUT_ORDERS);
        CFG.viewsManager = new ViewsManager();
        this.updateGameData();
        this.refresh();
        CFG.oAI.updateExpand();

        for(int i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getCiv(i).buildNumOfUnits();
        }

        CFG.map.getMapCoordinates().setDisableMovingMap(false);
        int nCivID = this.getCountry();
        CFG.game.getCiv(nCivID).setMovePoints(CFG.gameAction.getMovementPoints_BaseValue(nCivID) + CFG.gameAction.getMovementPoints_FromCivSize(nCivID) + CFG.gameAction.getMovementPoints_FromTechnology(nCivID));
        CFG.gameNewGame.build_ArmyInAnotherProvince();
        if (CFG.FOG_OF_WAR > 0) {
            if (CFG.FOG_OF_WAR == 2) {
                CFG.gameAction.buildFogOfWar(0);

                for(int var5 = 0; var5 < CFG.game.getProvincesSize(); ++var5) {
                    CFG.game.getProvince(var5).updateProvinceBorder();
                }

                Game_Render.updateDrawCivRegionNames_FogOfWar();
            } else {
                CFG.gameAction.buildFogOfWar(0);
            }
        }

        for(int var6 = 0; var6 < CFG.game.getProvincesSize(); ++var6) {
            CFG.game.getProvince(var6).updateDrawArmy();
        }

        CFG.gameAction.moveRegroupArmy();
        CFG.gameAction.updateCivsHappiness();
        CFG.game_NextTurnUpdate.updateProvinceStability();
        CFG.gameNewGame.updateBudgetSpendings();
        CFG.game_NextTurnUpdate.updateInflationPeakValue();
        CFG.game_NextTurnUpdate.updatePlayableProvinces();
        TechnologyManager.updateAverageTechLevel();
        SaveManager.gameCanBeContinued = true;
        CFG.game.disableDrawCivlizationsRegions_Players();
        CFG.viewsManager.disableAllViews();
        CFG.gameAction.loadActivePlayerData();
        Menu_InGame_Messages.START_ANIMATION = true;
        CFG.game.getPlayer(0).loadPlayersFlag();
        CFG.game.checkProvinceActionMenu();
        CFG.gameAction.buildRank_Score();
        CFG.menuManager.rebuildInGame_Messages();
        this.readyCount = 0;
        this.setReady(false);

        for(PlayerInfo p : this.players.values()) {
            p.ready = false;
        }

        CFG.menuManager.getInGame_ProvinceInfo().getMenuElement(0).setClickable(true);
        CFG.menuManager.getInGame_ProvinceInfo().getMenuElement(0).setText(CFG.langManager.get("Next"));
        RTS.resetTimeM();
        RTS.pauseUnpauseM();
        if (this.loadedIn && CFG.menuManager.getVisibleInGame_Players()) {
            CFG.menuManager.rebuildInGame_Players();
        }

        CFG.menuManager.showReport();
        CFG.menuManager.getInGame().updateLanguage();
        CFG.menuManager.updateInGame_TOP_All(this.getCountry());
    }

    protected void autoTurn() {
        Gdx.app.postRunnable(() -> {
            try {
                while(CFG.gameAction.getActiveTurnState() != TurnStates.INPUT_ORDERS) {
                    CFG.gameAction.nextTurn();
                }
            } catch (Exception var1) {
            }

        });
    }

    protected void refresh() {
        Game_Render_Province.updateDrawProvinces();
        CFG.map.getMapBG().updateWorldMap_Shaders();
        Game_Render.updateRenderer();
        Game_Render.updateDrawMoveUnits();
        CFG.game.updateDrawMoveUnitsArmy();
    }

    protected void fixCrash() {
        CFG.map.setActiveMapID(0);
        CFG.map.setMapScale(0, 5);
        CFG.goToMenu = Menu.eMAINMENU;
        CFG.menuManager.setViewIDWithoutAnimation(Menu.eLOAD_MAP);
    }

    protected void checkMap() {
        if (!this.loadedIn) {
            CFG.sLoading = CFG.langManager.get("InitializingGame");
        }

        try {
            Save_GameData_1 g = (Save_GameData_1)CFG.deserialize(this.turnDataChunks.get("1"));
            if (g.mapID != CFG.map.getActiveMapID()) {
                this.turnDataChunks.clear();
                CFG.map.setActiveMapID(g.mapID);
                CFG.goToMenu = Menu.eINIT_ROOM;
                CFG.menuManager.setViewIDWithoutAnimation(Menu.eLOAD_MAP);
            } else {
                (new Thread(() -> Gdx.app.postRunnable(() -> MultiplayerManager.this.loadGame()))).start();
            }
        } catch (IOException | ClassNotFoundException var2) {
        }

    }

    protected void updateGameData() {
        try {
            Save_GameData_1 g = (Save_GameData_1)CFG.deserialize(this.turnDataChunks.get("1"));
            if (!this.joined) {
                if (g.provinceSize != CFG.game.getProvincesSize()) {
                    this.leaveQueue();
                    CFG.toast.setInView(CFG.langManager.get("E34"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE);
                    CFG.toast.setTimeInView(6000);
                    return;
                }

                Map<String, PlayerInfo> m = (Map)CFG.deserialize(this.turnDataChunks.get("p"));
                this.players.putAll(m);

                for(PlayerInfo p : this.players.values()) {
                    if (p.ready) {
                        ++this.readyCount;
                    }

                    this.selectedCountries.add(p.countryId);
                }
            }

            CFG.FOG_OF_WAR = g.FOG_OF_WAR;
            CFG.SPECTATOR_MODE = g.SPECTATOR_MODE;
            CFG.DIFFICULTY = g.DIFFICULTY;
            CFG.SANDBOX_MODE = g.SANDBOX_MODE;
            Game_Calendar.TURN_ID = g.iTurnID;
            Game_Calendar.TURNS_SINCE_LAST_WAR = g.TURNS_SINCE_LAST_WAR;
            Game_Calendar.currentDay = g.iDay;
            Game_Calendar.currentMonth = g.iMonth;
            Game_Calendar.currentYear = g.iYear;
            Game_Calendar.CURRENT_AGEID = CFG.gameAges.getAgeOfYear(Game_Calendar.currentYear);
            Game_Calendar.ENABLE_COLONIZATION = g.ENABLE_COLONIZATION;
            Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = g.ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
            Game_Calendar.COLONIZATION_TECH_LEVEL = g.COLONIZATION_TECH_LEVEL;
            Game_Calendar.GAME_SPEED = g.GAME_SPEED;
            CFG.game.getGameScenarios().setScenario_StartingPopulation(g.STARTING_POPULATION);
            CFG.game.getGameScenarios().setScenario_StartingEconomy(g.STARTING_ECONOMY);
            CFG.game.getGameScenarios().setScenario_PopulationGrowthRate_Modifier(g.POPULATION_GROWTH_RATE_MODIFIER);
            CFG.game.getGameScenarios().setScenario_EconomyGrowthRate_Modifier(g.ECONOMY_GROWTH_RATE_MODIFIER);
            CFG.game.getGameScenarios().setScenario_DiseasesDeathRate_Modifier(g.DISEASES_DEATH_REATE_MODIFIER);
            VicotryManager.VICTORY_CONTROL_PROVINCES_PERC = g.VICTORY_CONTROL_PROVINCES_PERC;
            VicotryManager.VICTORY_LIMIT_OF_TURNS = g.VICTORY_LIMIT_OF_TURNS;
            VicotryManager.VICTORY_TECHNOLOGY = g.VICTORY_TECHNOLOGY;
            this.turnTime = g.turnTime;
            Save_GameData_2 g2 = (Save_GameData_2)CFG.deserialize(this.turnDataChunks.get("2X"));
            CFG.game.lCivs = CFG.game.gameScenarios.loadCivilizationsLoadGame(g2.lCivsData);
            CFG.game.iCivsSize = CFG.game.lCivs.size();

            for(int i = 0; i < CFG.game.getCivsSize(); ++i) {
                CFG.game.getCiv(i).buildRegroupLines_AfterLoading();
            }

            for(int var13 = 1; var13 < CFG.game.getCivsSize(); ++var13) {
                CFG.game.getCiv(var13).buildDiplomacy(false);
            }

            Save_GameData_3 g3 = (Save_GameData_3)CFG.deserialize(this.turnDataChunks.get("3"));

            for(int var14 = 0; var14 < g3.lCivsDiploData.size(); ++var14) {
                for(int j = 0; j < g3.lCivsDiploData.get(var14).lNonAggressionPacts.size(); ++j) {
                    CFG.game.getCiv(var14 + 1).setNonAggressionPact(g3.lCivsDiploData.get(var14).lNonAggressionPacts.get(j).id, g3.lCivsDiploData.get(var14).lNonAggressionPacts.get(j).iValue);
                }

                for(int var23 = 0; var23 < g3.lCivsDiploData.get(var14).lDefensivePact.size(); ++var23) {
                    CFG.game.getCiv(var14 + 1).setDefensivePact(g3.lCivsDiploData.get(var14).lDefensivePact.get(var23).id, g3.lCivsDiploData.get(var14).lDefensivePact.get(var23).iValue);
                }

                for(int var24 = 0; var24 < g3.lCivsDiploData.get(var14).lGuarantee.size(); ++var24) {
                    CFG.game.getCiv(var14 + 1).setGuarantee(g3.lCivsDiploData.get(var14).lGuarantee.get(var24).id, g3.lCivsDiploData.get(var14).lGuarantee.get(var24).iValue);
                }

                for(int var25 = 0; var25 < g3.lCivsDiploData.get(var14).lMilitirayAccess.size(); ++var25) {
                    CFG.game.getCiv(var14 + 1).setMilitaryAccess(g3.lCivsDiploData.get(var14).lMilitirayAccess.get(var25).id, g3.lCivsDiploData.get(var14).lMilitirayAccess.get(var25).iValue);
                }

                for(int var26 = 0; var26 < g3.lCivsDiploData.get(var14).lTruce.size(); ++var26) {
                    CFG.game.getCiv(var14 + 1).setTruce(g3.lCivsDiploData.get(var14).lTruce.get(var26).id, g3.lCivsDiploData.get(var14).lTruce.get(var26).iValue);
                }
            }

            Save_GameData_4 g4 = (Save_GameData_4)CFG.deserialize(this.turnDataChunks.get("4"));

            for(int var15 = 0; var15 < g4.lProvincesData.size(); ++var15) {
                CFG.game.getProvince(var15).saveProvinceData = g4.lProvincesData.get(var15);
            }

            for(int var16 = 0; var16 < CFG.game.getProvincesSize(); ++var16) {
                if (CFG.game.getProvince(var16).getCivID() > 0) {
                    if (CFG.game.getProvince(var16).getSeaProvince()) {
                        CFG.game.getProvince(var16).setCivID(0, false);
                    } else {
                        CFG.game.getCiv(CFG.game.getProvince(var16).getCivID()).addProvince_Just(var16);
                    }
                }
            }

            Save_GameData_11 g11 = (Save_GameData_11)CFG.deserialize(this.turnDataChunks.get("11"));
            CFG.eventsManager.eventsGD = g11.eventsGameData;
            Save_GameData_10 g10 = (Save_GameData_10)CFG.deserialize(this.turnDataChunks.get("10"));
            CFG.holyRomanEmpire_Manager.holyRomanEmpire = g10.holyRomanEmpire_GameData;
            Save_GameData_6 g6 = (Save_GameData_6)CFG.deserialize(this.turnDataChunks.get("6"));
            CFG.game.buildAlliances(g6.lAlliances);
            Save_GameData_7 g7 = (Save_GameData_7)CFG.deserialize(this.turnDataChunks.get("7"));
            CFG.game.lWars = new ArrayList();

            for(int var17 = 0; var17 < g7.lWars.size(); ++var17) {
                CFG.game.lWars.add(g7.lWars.get(var17));
            }

            CFG.game.iWarsSize = CFG.game.lWars.size();
            Save_GameData_8 g8 = (Save_GameData_8)CFG.deserialize(this.turnDataChunks.get("8"));
            CFG.game.lPeaceTreaties = new ArrayList();

            for(int var18 = 0; var18 < g8.lPeaceTreaties.size(); ++var18) {
                CFG.game.lPeaceTreaties.add(g8.lPeaceTreaties.get(var18));
            }

            Save_GameData_9 g9 = (Save_GameData_9)CFG.deserialize(this.turnDataChunks.get("9"));
            CFG.plagueManager.lPlagues_INGAME.clear();
            CFG.plagueManager.lPlagues_INGAME = new ArrayList();

            for(int var19 = 0; var19 < g9.lPlagues_INGAME.size(); ++var19) {
                CFG.plagueManager.lPlagues_INGAME.add(g9.lPlagues_INGAME.get(var19));
            }

            this.turnDataChunks.clear();
        } catch (ClassNotFoundException | IOException e) {
            CFG.exceptionStack(e);
        }

    }

    public static byte[] deflateRaw(byte[] data) {
        Deflater deflater = DEFLATER_TL.get();
        deflater.reset();
        deflater.setInput(data);
        deflater.finish();
        ByteArrayOutputStream bos = new ByteArrayOutputStream(Math.max(256, data.length / 2));
        byte[] buffer = IO_BUFFER_TL.get();

        while(!deflater.finished()) {
            int count = deflater.deflate(buffer);
            bos.write(buffer, 0, count);
        }

        return bos.toByteArray();
    }

    public static byte[] inflateRaw(byte[] data) {
        Inflater inflater = INFLATER_TL.get();
        inflater.reset();
        inflater.setInput(data);
        ByteArrayOutputStream bos = new ByteArrayOutputStream(Math.max(256, data.length * 2));
        byte[] buffer = IO_BUFFER_TL.get();

        try {
            while(!inflater.finished()) {
                int count = inflater.inflate(buffer);
                if (count == 0 && inflater.needsInput()) {
                    break;
                }

                bos.write(buffer, 0, count);
            }
        } catch (DataFormatException e) {
            throw new RuntimeException("Raw DEFLATE inflate failed", e);
        }

        return bos.toByteArray();
    }

    private static String s(Value v) {
        return v.asStringValue().asString();
    }

    private static int i(Value v) {
        return v.asIntegerValue().toInt();
    }

    private static boolean b(Value v) {
        return v.asBooleanValue().getBoolean();
    }

    private static byte[] bin(Value v) {
        return v.asBinaryValue().asByteArray();
    }

    private static float f(Value v) {
        if (v.isFloatValue()) {
            return v.asFloatValue().toFloat();
        } else {
            return v.isIntegerValue() ? (float)v.asIntegerValue().toLong() : 0.0F;
        }
    }

    public static byte[] packMessage(Object... args) {
        ByteArrayOutputStream bos = BAOS_TL.get();
        bos.reset();
        bos.write(1);

        try (MessagePacker packer = MessagePack.newDefaultPacker(bos)) {
            packer.packArrayHeader(args.length);

            for(Object o : args) {
                if (o == null) {
                    packer.packNil();
                } else if (o instanceof String) {
                    packer.packString((String)o);
                } else if (o instanceof Integer) {
                    packer.packInt((Integer)o);
                } else if (o instanceof Long) {
                    packer.packLong((Long)o);
                } else if (o instanceof Boolean) {
                    packer.packBoolean((Boolean)o);
                } else if (o instanceof byte[]) {
                    byte[] b = (byte[])o;
                    packer.packBinaryHeader(b.length);
                    packer.addPayload(b);
                } else if (o instanceof Double) {
                    packer.packDouble((Double)o);
                } else if (o instanceof Float) {
                    packer.packFloat((Float)o);
                }
            }

            packer.flush();
        } catch (IOException var10) {
        }

        return bos.toByteArray();
    }

    public void onClose(int i, String string, boolean bln) {
    }

    public void onError(Exception ex) {
        Gdx.app.error("Multiplayer", ex.getMessage());
        if (ex instanceof UnknownHostException) {
            CFG.toast.setInView(CFG.langManager.get("FailedToConnect"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE);
            CFG.toast.setTimeInView(6000);
        }

    }

    private static final class TurnAssembler {
        final long createdAtMs = System.currentTimeMillis();
        final int totalParts;
        final byte[][] parts;
        final AtomicInteger receivedCount = new AtomicInteger(0);

        TurnAssembler(int totalParts) {
            this.totalParts = totalParts;
            this.parts = new byte[totalParts][];
        }

        boolean addPart(int idx, byte[] data) {
            if (idx >= 0 && idx < this.totalParts) {
                if (this.parts[idx] == null) {
                    this.parts[idx] = data;
                    this.receivedCount.incrementAndGet();
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        boolean isComplete() {
            return this.receivedCount.get() == this.totalParts;
        }

        byte[] assemble() throws IOException {
            int total = 0;

            for(int i = 0; i < this.totalParts; ++i) {
                if (this.parts[i] == null) {
                    throw new IOException("Missing part " + i);
                }

                total += this.parts[i].length;
            }

            byte[] out = new byte[total];
            int pos = 0;

            for(int i = 0; i < this.totalParts; ++i) {
                System.arraycopy(this.parts[i], 0, out, pos, this.parts[i].length);
                pos += this.parts[i].length;
                this.parts[i] = null;
            }

            return out;
        }
    }

    @FunctionalInterface
    private interface ActionHandler {
        void handle(ArrayValue var1);
    }
}
