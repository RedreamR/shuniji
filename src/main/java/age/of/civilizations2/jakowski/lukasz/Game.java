//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Game_Action.TurnStates;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter.OutputType;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

class Game {
    private int scenarioID = -1;
    private List<Province> lProvinces;
    private int iProvincesSize = 0;
    private List<Region> lRegions = new ArrayList();
    private int iRegionsSize = 0;
    private boolean updateProvincesInView = true;
    private List<Integer> lProvincesInView = new ArrayList();
    private List<Integer> lSeaProvincesInView = new ArrayList();
    private List<Integer> lWastelandProvincesInView = new ArrayList();
    private List<Civilization> lCivs = null;
    private int iCivsSize = 0;
    private List<Integer> lCivsSortedAZ = new ArrayList();
    private int iAvailableCivilizations;
    private List<Player> lPlayers;
    private int iPlayersSize = 0;
    private List<City> lCities = null;
    private List<Mountain> lMountains = null;
    private List<Alliance> lAlliances = null;
    private int iAlliancesSize = 0;
    private List<War_GameData> lWars = null;
    private int iWarsSize = 0;
    protected List<PeaceTreaty_GameData_MessageData> lPeaceTreaties = null;
    protected String sRespondToPeaceTreatyID = "";
    private RandomTurnOrder oRTO;
    protected Wonders_Manager wondersManager = new Wonders_Manager();
    private int iActiveProvince = -1;
    private Province_Animation2 activeProvince_Animation_Data = new Province_Animation2();
    protected static int MAX_BELOW_ZERO_POINT_X = 0;
    private List<Civilization_Region_Active> lActive_CivRegion = new ArrayList();
    private List<Integer> lHighlightedProvinces = new ArrayList();
    private int iHighlightedProvincesSize = 0;
    private Province_Animation_MoveUnits2 highlightedProvince_AnimationData = new Province_Animation_MoveUnits2();
    private List<MoveUnits_Line> lHighlightedProvinces_MoveUnits_Lines = new ArrayList();
    private MoveUnits_Line currentMoveUnitsLine = null;
    private Selected_Provinces selectedProvinces = new Selected_Provinces();
    private DrawMoveUnitsArmy drawMoveUnitsArmy = null;
    private static final float HIGHLIGHTED_PROVINCES_ANIMATION_TIME = 750.0F;
    private static final float HIGHLIGHTED_PROVINCES_ANIMATION_TIME_BACK = 350.0F;
    private static final int ACTIVE_CITIES_ANIMATION_TIME = 525;
    private long lTIME_ACTIVE_CITIES = 0L;
    private long lTIME_HIGHLIGHTED_CITIES = 0L;
    private boolean HIGHLIGHTED_CITIES_DISABLE_ANIMATION = false;
    protected RegroupArmy_Data currentRegroupArmy = null;
    private List<MoveUnits_Line> lCurrentRegroupArmyLine = new ArrayList();
    private List<Civilization_Region_Style> lCivRegion_Styles;
    protected static final int REGION_STYLE_CLASSIC = 0;
    private boolean activeProvinceBorder_LastUpdateInCreateScenario = true;
    private ActiveProvinceBorderStyle activeProvinceBorder_LandByLand_Style;
    private ActiveProvinceBorderStyle activeProvinceBorder_LandBySea_Style;
    private ActiveProvinceBorderStyle activeProvinceBorder_SeaBySea_Style;
    private HighlightedProvince_Animation_UpdateOffset highlightedProvince_Animation_UpdateOffset;
    private List<DrawProvinceBorder_LandBySeaIDs> drawProvinceBorder_LandBySeaIDs = new ArrayList();
    private Game_Scenarios gameScenarios;
    private Game_Cities gameCities;
    private Game_Mountains gameMountains;
    private Game_Wonders gameWonders;
    protected static final int CAN_MIGRATE_EVERY_X_TURNS = 10;
    private SetActiveProvince_ExtraAction setActiveProvince_ExtraAction;
    protected static final float LEADER_MAX_VALUE = 0.25F;
    protected static final float LEADER_MIN_VALUE = -0.25F;
    protected static final float RELEASE_VASSAL_PERC_OF_TECH = 0.72F;
    protected static final int RELEASE_VASSAL_PERC_OF_TECH_RAND = 22;
    protected static final int CREATE_VASSAL_STARTING_RELATION = 65;
    protected float fDashedLine_Percentage_HighlitedProvinceBorder = 0.0F;
    private long lDashedLineTime_Percentage_HighlitedProvinceBorder;
    private boolean highlightedProvinceBorder_BackAnimation = false;
    private boolean highlightedProvinceBorder_Update = false;
    protected static List<Integer> lBuildingsImages = new ArrayList();
    protected static int iBuildingsWidth = 0;
    private long lMoveUnitsLineTime = 0L;
    private boolean drawMoveUnitsArmy_UpdateAnimation = false;
    private List<Move_Units_JustDraw> lMoveUnits_JustDraw_AnotherArmies = new ArrayList();
    private int iMoveUnits_JustDraw_AnotherArmiesSize;
    private boolean breakWasteland = false;
    protected static final int BASE_PROVINCE_VALUE = 1;
    protected static final int BASE_PROVINCE_VALUE_CAPITAL = 2;
    protected static final int WAR_CANT_BE_DECLARED_IN_FIRST_XTURNS = 4;
    protected static final int DECLARE_WAR_VASSALS_REACTIONS = 45;
    protected static final int DECLARE_WAR_REACTIONS = 35;
    protected List<Integer> loadArmiesWidth_ErrorIDs = new ArrayList();

    protected final void updateActiveProvinceBorderStyle() {
        if ((!CFG.menuManager.getInGameView() || CFG.viewsManager.getActiveViewID() != ViewsManager.VIEW_DIPLOMACY_MODE) && !CFG.menuManager.getInCreateScenario_Assign() && !CFG.menuManager.getInCreateScenario_Assign_Select() && !CFG.menuManager.getInCreateScenario_Available_Provinces() && !CFG.menuManager.getInCreateScenario_Civilizations() && !CFG.menuManager.getInCreateScenario_Civilizations_Select() && !CFG.menuManager.getInCreateScenario_SetUpArmy() && !CFG.menuManager.getInCreateScenario_WastelandMap() && !CFG.menuManager.getInCreateScenario_TechnologyLevels() && !CFG.menuManager.getInCreateScenario_StartingMoney() && !CFG.menuManager.getInMapEditor_FormableCivs_Edit() && !CFG.menuManager.getInCreateScenario_HolyRomanEmpire() && !CFG.menuManager.getInGame_CreateAVassal() && !CFG.menuManager.getInGame_SelectProvinces() && !CFG.menuManager.getInGame_ShowProvinces() && !CFG.menuManager.getInGame_TradeSelectCiv() && !CFG.menuManager.getInMapEditor_FormableCivs_SelectFormable() && !CFG.menuManager.getInManageDiplomacy() && !CFG.menuManager.getInSelectAvailableCivilizations() && !CFG.menuManager.getInCreateCivilization() && !CFG.menuManager.getInCreateCity() && !CFG.menuManager.getInMapEditor_Terrain() && !CFG.menuManager.getInPalletOfCivsColorsEdit() && !CFG.menuManager.getInMapEditor_TradeZones_Edit() && !CFG.menuManager.getInMapEditor_Continents() && !CFG.menuManager.getInMapEditor_WastelandMaps_Edit() && !CFG.menuManager.getInCreateNewGame()) {
            if (!this.activeProvinceBorder_LastUpdateInCreateScenario) {
                return;
            }

            this.activeProvinceBorder_LandByLand_Style = new ActiveProvinceBorderStyle() {
                public void update(int nProvinceID, int withProvinceID) {
                    Game.this.getProvince(nProvinceID).getProvinceBordersLandByLand(withProvinceID).updateDrawProvinceBorder_Active();
                }
            };
            this.activeProvinceBorder_LandBySea_Style = new ActiveProvinceBorderStyle() {
                public void update(int nProvinceID, int withProvinceID) {
                    Game.this.getProvince(nProvinceID).getProvinceBordersLandBySea(withProvinceID).updateDrawProvinceBorder_ActiveSea();
                }
            };
            this.activeProvinceBorder_SeaBySea_Style = new ActiveProvinceBorderStyle() {
                public void update(int nProvinceID, int withProvinceID) {
                    Game.this.getProvince(nProvinceID).getProvinceBordersSeaBySea(withProvinceID).updateDrawProvinceBorder_ActiveSea();
                }
            };
            this.highlightedProvince_Animation_UpdateOffset = new HighlightedProvince_Animation_UpdateOffset() {
                public void updateOffset() {
                    if (Game.this.iHighlightedProvincesSize > 0 || Game.this.getActiveProvinceID() >= 0 && Game.this.getProvince(Game.this.getActiveProvinceID()).getSeaProvince() || Game.this.lCurrentRegroupArmyLine.size() > 0) {
                        Game.this.highlightedProvince_AnimationData.update();
                    }

                }
            };
            this.highlightedProvince_AnimationData.setLineOffsetInterval(75);
            this.activeProvinceBorder_LastUpdateInCreateScenario = false;
        } else {
            if (this.activeProvinceBorder_LastUpdateInCreateScenario) {
                return;
            }

            this.activeProvinceBorder_LandByLand_Style = new ActiveProvinceBorderStyle() {
                public void update(int nProvinceID, int withProvinceID) {
                    Game.this.getProvince(nProvinceID).getProvinceBordersLandByLand(withProvinceID).updateDrawProvinceBorder_ActiveDashed();
                }
            };
            this.activeProvinceBorder_LandBySea_Style = new ActiveProvinceBorderStyle() {
                public void update(int nProvinceID, int withProvinceID) {
                    Game.this.getProvince(nProvinceID).getProvinceBordersLandBySea(withProvinceID).updateDrawProvinceBorder_ActiveSea_Dashed();
                }
            };
            this.activeProvinceBorder_SeaBySea_Style = new ActiveProvinceBorderStyle() {
                public void update(int nProvinceID, int withProvinceID) {
                    Game.this.getProvince(nProvinceID).getProvinceBordersSeaBySea(withProvinceID).updateDrawProvinceBorder_ActiveSea_Dashed();
                }
            };
            this.highlightedProvince_Animation_UpdateOffset = new HighlightedProvince_Animation_UpdateOffset() {
                public void updateOffset() {
                    Game.this.highlightedProvince_AnimationData.update();
                }
            };
            this.highlightedProvince_AnimationData.setLineOffsetInterval(90);
            this.activeProvinceBorder_LastUpdateInCreateScenario = true;
        }

        if (this.getActiveProvinceID() >= 0) {
            this.setActiveProvinceID(this.getActiveProvinceID());
        }

    }

    private final void addDrawProvinceBorder_LandBySea(int nProvinceID, int nWithProvinceID) {
        for(int i = this.drawProvinceBorder_LandBySeaIDs.size() - 1; i >= 0; --i) {
            if (((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).iProvinceID == nProvinceID && ((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).withProvinceID == nWithProvinceID) {
                return;
            }
        }

        this.drawProvinceBorder_LandBySeaIDs.add(new DrawProvinceBorder_LandBySeaIDs(nProvinceID, nWithProvinceID));
    }

    private final void removeDrawProvinceBorder_LandBySea(int nProvinceID, int nWithProvinceID) {
        for(int i = this.drawProvinceBorder_LandBySeaIDs.size() - 1; i >= 0; --i) {
            if (((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).iProvinceID == nProvinceID && ((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).withProvinceID == nWithProvinceID) {
                this.drawProvinceBorder_LandBySeaIDs.remove(i);
                return;
            }
        }

    }

    protected Game() {
        this.lProvinces = new ArrayList();
        this.lCivRegion_Styles = new ArrayList();
        this.lCivRegion_Styles.add(new Civilization_Region_Style());
        this.lCivRegion_Styles.add(new Civilization_Region_Style() {
            protected void updatePB(int nProvinceID, int withProvinceID) {
                CFG.game.getProvince(nProvinceID).getProvinceBordersLandByLand(withProvinceID).updateDrawProvinceBorder_CivilizationRegion2();
            }
        });
        this.oRTO = new RandomTurnOrder();
    }

    protected static boolean checkUncivilizedMenu(int nProvinceID) {
        return CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0 && CFG.game.getProvince(nProvinceID).getCivID() == 0 && uncivilizedProvinceBordersWithCiv(nProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID());
    }

    protected static boolean uncivilizedProvinceBordersWithCiv(int nProvinceID, int nCivID) {
        if (nProvinceID >= 0) {
            for(int i = 0; i < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() == nCivID) {
                    return true;
                }
            }
        }

        return false;
    }

    protected int uncivilizedCanMigrate_FromProvince_NumOfTurns(int nProvinceID, int nCivID) {
        try {
            return Math.max(1, 10 - CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCore().getNumOfOwnership(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
        } catch (IndexOutOfBoundsException var4) {
            return 1;
        }
    }

    protected static boolean uncivilizedCanMigrate_FromProvince(int nProvinceID, int nCivID) {
        if (nProvinceID >= 0 && !CFG.game.getProvince(nProvinceID).isOccupied() && CFG.game.getProvince(nProvinceID).getCivID() == nCivID) {
            boolean bordersWithNeutralProvince = false;

            for(int i = 0; i < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() == 0 && CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i)).getWasteland() < 0) {
                    bordersWithNeutralProvince = true;
                    break;
                }
            }

            if (!bordersWithNeutralProvince) {
                return false;
            } else {
                return CFG.game.getProvince(nProvinceID).getCore().getNumOfOwnership(nCivID) >= 10;
            }
        } else {
            return false;
        }
    }

    protected static boolean uncivilizedCanMigrate(int nProvinceID, int nCivID) {
        if (nProvinceID >= 0) {
            if (CFG.game.getProvince(nProvinceID).getSeaProvince() || CFG.game.getProvince(nProvinceID).getWasteland() >= 0 || CFG.game.getProvince(nProvinceID).getCivID() > 0) {
                return false;
            }

            for(int i = 0; i < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() == nCivID) {
                    return true;
                }
            }
        }

        return false;
    }

    protected static boolean uncivilizedCanFishing(int nProvinceID) {
        return nProvinceID >= 0 ? CFG.game.getProvince(nProvinceID).getSeaProvince() : false;
    }

    protected static boolean provinceBordersWithProvince_LandByLand(int iA, int iB_bordersWithA) {
        for(int i = 0; i < CFG.game.getProvince(iA).getNeighboringProvincesSize(); ++i) {
            if (CFG.game.getProvince(iA).getNeighboringProvinces(i) == iB_bordersWithA) {
                return true;
            }
        }

        return false;
    }

    protected final void updateSetActiveProvinceID_ExtraAction() {
        try {
            if (CFG.menuManager.getInGameView()) {
                this.setActiveProvince_ExtraAction = new SetActiveProvince_ExtraAction() {
                    public void extraAction(int newActiveProvinceID) {
                        CFG.chooseProvinceMode_BEFORE = CFG.chooseProvinceMode;
                        CFG.activeProvince_BEFORE = Game.this.getActiveProvinceID();
                        if (newActiveProvinceID >= 0) {
                            if (!CFG.chooseProvinceMode) {
                                if (CFG.game.getProvince(newActiveProvinceID).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                                    if (CFG.menuManager.getInGame_ProvinceRecruit_Visible()) {
                                        if (newActiveProvinceID != Game.this.iActiveProvince) {
                                            CFG.menuManager.setVisible_InGame_ProvinceRecruit(false);
                                            Game.this.checkProvinceActionMenu();
                                        }
                                    } else if (CFG.menuManager.getInGame_ProvinceRecruitInstantly_Visible()) {
                                        if (newActiveProvinceID != Game.this.iActiveProvince) {
                                            CFG.menuManager.setVisible_InGame_ProvinceRecruitInstantly(false);
                                            Game.this.checkProvinceActionMenu();
                                        }
                                    } else if (CFG.menuManager.getInGame_ProvinceDisband_Visible()) {
                                        if (newActiveProvinceID != Game.this.iActiveProvince) {
                                            CFG.menuManager.setVisible_InGame_ProvinceDisband(false);
                                            Game.this.checkProvinceActionMenu();
                                        }
                                    } else if (CFG.menuManager.getInGame_ProvinceRegroupArmy_Visible()) {
                                        if (newActiveProvinceID != Game.this.iActiveProvince) {
                                            CFG.menuManager.setVisible_InGame_ProvinceRegroupArmy(false);
                                            Game.this.checkProvinceActionMenu();
                                        }
                                    } else {
                                        Game.this.checkProvinceActionMenu();
                                    }
                                } else if (Game_Calendar.getColonizationOfWastelandIsEnabled()) {
                                    if (CFG.gameAction.canColonizieWasteland_Tech(newActiveProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                        CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                        if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(newActiveProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(newActiveProvinceID));
                                        } else {
                                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(newActiveProvinceID));
                                        }
                                    } else {
                                        CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                                        if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(newActiveProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(newActiveProvinceID));
                                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(newActiveProvinceID));
                                        } else {
                                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(newActiveProvinceID));
                                        }
                                    }

                                    CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceRecruit(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceRecruitInstantly(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceRegroupArmy(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceDisband(false);
                                } else {
                                    CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceRecruit(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceRecruitInstantly(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceRegroupArmy(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceDisband(false);
                                }
                            } else {
                                Game.this.resetChooseProvinceData();
                            }
                        }

                        Game.this.updateProvinceNameWidth(newActiveProvinceID);
                    }
                };
                this.updateProvinceNameWidth(this.getActiveProvinceID());
            } else if (CFG.menuManager.getInCreateScenario_Civilizations()) {
                this.setActiveProvince_ExtraAction = new SetActiveProvince_ExtraAction() {
                    public void extraAction(int newActiveProvinceID) {
                        if (Game.this.getActiveProvinceID() != newActiveProvinceID) {
                            if (Game.this.getActiveProvinceID() >= 0 && Game.this.getProvince(Game.this.getActiveProvinceID()).getCivID() > 0) {
                                Game.this.disableDrawCivilizationRegions(Game.this.getProvince(Game.this.getActiveProvinceID()).getCivID());
                            }

                            if (newActiveProvinceID >= 0 && Game.this.getProvince(newActiveProvinceID).getCivID() > 0) {
                                Game.this.enableDrawCivilizationRegions(Game.this.getProvince(newActiveProvinceID).getCivID(), 0);
                            }
                        }

                    }
                };
            } else if (CFG.menuManager.getInSelectAvailableCivilizations()) {
                this.setActiveProvince_ExtraAction = new SetActiveProvince_ExtraAction() {
                    public void extraAction(int newActiveProvinceID) {
                        if (Game.this.getActiveProvinceID() != newActiveProvinceID) {
                            if (Game.this.getActiveProvinceID() >= 0 && Game.this.getProvince(Game.this.getActiveProvinceID()).getCivID() > 0) {
                                Game.this.disableDrawCivilizationRegions(Game.this.getProvince(Game.this.getActiveProvinceID()).getCivID());
                            }

                            if (newActiveProvinceID >= 0 && Game.this.getProvince(newActiveProvinceID).getCivID() > 0 && Game.this.getCiv(Game.this.getProvince(newActiveProvinceID).getCivID()).getIsAvailable()) {
                                Game.this.enableDrawCivilizationRegions(Game.this.getProvince(newActiveProvinceID).getCivID(), 0);
                            }
                        }

                    }
                };
            } else if (CFG.menuManager.getInManageDiplomacy()) {
                this.setActiveProvince_ExtraAction = new SetActiveProvince_ExtraAction() {
                    public void extraAction(int newActiveProvinceID) {
                        if (Game.this.getActiveProvinceID() != newActiveProvinceID) {
                            if (Game.this.getActiveProvinceID() >= 0 && Game.this.getProvince(Game.this.getActiveProvinceID()).getCivID() > 0) {
                                Game.this.disableDrawCivilizationRegions(Game.this.getProvince(Game.this.getActiveProvinceID()).getCivID());
                            }

                            if (newActiveProvinceID >= 0 && Game.this.getProvince(newActiveProvinceID).getCivID() > 0 && Game.this.getCiv(Game.this.getProvince(newActiveProvinceID).getCivID()).getIsAvailable()) {
                                Game.this.enableDrawCivilizationRegions(Game.this.getProvince(newActiveProvinceID).getCivID(), 0);
                            }
                        }

                    }
                };
            } else {
                this.setActiveProvince_ExtraAction = new SetActiveProvince_ExtraAction() {
                    public void extraAction(int newActiveProvinceID) {
                    }
                };
            }
        } catch (IndexOutOfBoundsException var2) {
            IndexOutOfBoundsException ex = var2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } catch (NullPointerException var3) {
            NullPointerException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void randomPlayerCivilizations(int nPlayerID) {
        Random oR = new Random();

        int nPlayerCivID;
        do {
            while(true) {
                nPlayerCivID = oR.nextInt(this.gameScenarios.getNumOfCivs(this.scenarioID)) + 1;
                if (this.getCiv(nPlayerCivID).getNumOfProvinces() == 0) {
                    continue;
                }
                break;
            }
        } while(this.getCiv(nPlayerCivID).getControlledByPlayer());

        this.getPlayer(nPlayerID).setCivID(nPlayerCivID);
        this.getCiv(this.getPlayer(nPlayerID).getCivID()).setControlledByPlayer(true);
    }

    protected final void loadProvinces() {
        for(int i = 0; i < CFG.map.getMapNumOfProvinces(CFG.map.getActiveMapID()); ++i) {
            this.loadProvince(i);
        }

        this.updateProvincesSize();
    }

    protected final void loadProvince(int i) {
        FileHandle fileProvinceData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + i);

        try {
            this.lProvinces.add(new Province(i, (Province_GameData2)CFG.deserialize(fileProvinceData.readBytes())));
        } catch (ClassNotFoundException var4) {
            ClassNotFoundException e = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
        } catch (IOException var5) {
            IOException e = var5;
            this.build_LoadProvince(i);
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
        } catch (GdxRuntimeException var6) {
            GdxRuntimeException e = var6;
            this.build_LoadProvince(i);
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
        }

    }

    private final void build_LoadProvince(int i) {
        FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "update/" + i);
        String[] tempSplit = file.readString().split(";");
        String[] tempX = tempSplit[0].split(",");
        String[] tempY = tempSplit[1].split(",");
        List<Short> tempPointsX = new ArrayList();
        List<Short> tempPointsY = new ArrayList();

        for(int j = 0; j < tempX.length; ++j) {
            tempPointsX.add((short)Integer.parseInt(tempX[j]));
            tempPointsY.add((short)Integer.parseInt(tempY[j]));
        }

        this.lProvinces.add(new Province(i, new Province_GameData2(-1, tempPointsX, tempPointsY, (List)null, new ArrayList(), new ArrayList())));
        this.saveProvince_Info_GameData(i);
        this.buildGameProvinceData(i);
    }

    protected final void saveProvince_Info_GameData(int nProvinceID) {
        Province_GameData2 tempGameData;
        block21: {
            tempGameData = new Province_GameData2();
            try {
                FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + nProvinceID);
                tempGameData = (Province_GameData2)CFG.deserialize(file.readBytes());
            }
            catch (ClassNotFoundException e) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }
            catch (IOException e) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }
            catch (GdxRuntimeException ex) {
                if (!CFG.LOGS) break block21;
                CFG.exceptionStack(ex);
            }
        }
        Province_Info_GameData3 province_Info_GameData = new Province_Info_GameData3();
        province_Info_GameData.fGrowthRate = this.getProvince(nProvinceID).getGrowthRate_Population();
        province_Info_GameData.sTerrainTAG = CFG.terrainTypesManager.getTag(this.getProvince(nProvinceID).getTerrainTypeID());
        province_Info_GameData.iContinentID = this.getProvince(nProvinceID).getContinent();
        province_Info_GameData.iRegionID = this.getProvince(nProvinceID).getRegion();
        if (tempGameData != null) {
            province_Info_GameData.iShiftX = tempGameData.provinceInfo.iShiftX;
            province_Info_GameData.iShiftY = tempGameData.provinceInfo.iShiftY;
        } else {
            province_Info_GameData.iShiftX = this.getProvince(nProvinceID).getShiftX();
            province_Info_GameData.iShiftY = this.getProvince(nProvinceID).getShiftY();
        }
        tempGameData.provinceInfo = province_Info_GameData;
        OutputStream osProvince = null;
        try {
            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + nProvinceID);
            fileProvince.writeBytes(CFG.serialize(tempGameData), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block23: {
                if (osProvince != null) {
                    try {
                        osProvince.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block23;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        province_Info_GameData = null;
    }

    protected final void saveProvince_Info_GameData_SHIFTXY(int nProvinceID) {
        Province_GameData2 tempGameData;
        block19: {
            tempGameData = new Province_GameData2();
            try {
                FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + nProvinceID);
                tempGameData = (Province_GameData2)CFG.deserialize(file.readBytes());
            }
            catch (ClassNotFoundException e) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }
            catch (IOException e) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }
            catch (GdxRuntimeException ex) {
                if (!CFG.LOGS) break block19;
                CFG.exceptionStack(ex);
            }
        }
        Province_Info_GameData3 province_Info_GameData = new Province_Info_GameData3();
        province_Info_GameData.fGrowthRate = this.getProvince(nProvinceID).getGrowthRate_Population();
        province_Info_GameData.sTerrainTAG = CFG.terrainTypesManager.getTag(this.getProvince(nProvinceID).getTerrainTypeID());
        province_Info_GameData.iContinentID = this.getProvince(nProvinceID).getContinent();
        province_Info_GameData.iRegionID = this.getProvince(nProvinceID).getRegion();
        province_Info_GameData.iShiftX = this.getProvince(nProvinceID).getShiftX() * CFG.map.getMapDefaultScale(CFG.map.getActiveMapID()) / CFG.map.getMapScale(CFG.map.getActiveMapID());
        province_Info_GameData.iShiftY = this.getProvince(nProvinceID).getShiftY() * CFG.map.getMapDefaultScale(CFG.map.getActiveMapID()) / CFG.map.getMapScale(CFG.map.getActiveMapID());
        tempGameData.provinceInfo = province_Info_GameData;
        OutputStream osProvince = null;
        try {
            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + nProvinceID);
            fileProvince.writeBytes(CFG.serialize(tempGameData), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block21: {
                if (osProvince != null) {
                    try {
                        osProvince.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block21;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        province_Info_GameData = null;
    }

    protected final void checkLandBySeaProvincesBorders() {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            if (!this.getProvince(i).getSeaProvince()) {
                this.getProvince(i).checkLandBySeaProvinceBorders();
            }
        }

    }

    protected final void checkSeaBySeaProvincesBorders() {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            this.getProvince(i).checkSeaBySeaProvinceBorders();
        }

    }

    protected final void buildProvinceBorder() {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            int j;
            if (this.getProvince(i).getSeaProvince()) {
                for(j = 0; j < this.getProvince(i).getProvinceBordersSeaBySeaSize(); ++j) {
                    ((Province_Border)this.getProvince(i).getProvinceBordersSeaBySea().get(j)).updateDrawProvinceBorderSeaBySea();
                }
            } else {
                for(j = 0; j < this.getProvince(i).getProvinceBordersLandByLandSize(); ++j) {
                    ((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).updateDrawProvinceBorder_Inner(i);
                }
            }
        }

    }

    protected final void buildDrawArmy() {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            this.getProvince(i).updateDrawArmy();
        }

    }

    protected final void buildDrawArmy_ShowIDs() {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            this.getProvince(i).updateDrawArmy_ShowsIDs();
            this.getProvince(i).getArmy_Obj(0).updateArmyWidth("" + i);
        }

    }

    protected final void updateProvincesSize() {
        this.iProvincesSize = this.lProvinces.size();
    }

    protected final void disposeMapData() {
        this.setActiveProvinceID(-1);
        this.clearProvincesInView();

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            this.getProvince(i).disposeProvinceBG();

            for(int j = 0; j < this.getProvince(i).getWonderSize(); ++j) {
                this.getProvince(i).getWonder(j).dispose();
            }
        }

        this.lRegions.clear();
        this.iRegionsSize = 0;
        this.lProvinces = null;
        this.lProvinces = new ArrayList();
        this.iProvincesSize = 0;
        this.scenarioID = -1;
        this.gameScenarios.disposeScenarios();
        this.disposeCivilizations();
    }

    protected final void loadProvinceTextures() {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            this.getProvince(i).loadProvinceBG();
        }

    }

    protected final void loadProvinceTexture(int i) {
        try {
            this.getProvince(i).loadProvinceBG();
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void loadProvinceNames_ALL() {
        try {
            FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "province_names/" + "names");
            String text = file.readString();
            String[] sNames = text.split("\n");
            int i = 0;

            for(int iSize = sNames.length; i < iSize; ++i) {
                if (sNames[i].length() < 2) {
                    this.getProvince(i).setName("");
                } else {
                    this.getProvince(i).setName(sNames[i]);
                }
            }

            for(i = sNames.length; i < this.iProvincesSize; ++i) {
                this.getProvince(i).setName("");
            }
        } catch (GdxRuntimeException var6) {
            GdxRuntimeException ex = var6;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void generateProvincesNames() {
        FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "province_names/" + "prov_names");
        String text = file.readString();
        String[] sNames = text.split("\n");
        int i = 0;

        for(int iSize = sNames.length; i < iSize; ++i) {
            if (sNames[i].length() > 1) {
                FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "province_names/" + i);
                fileSave.writeString(sNames[i], false);
            }
        }

    }

    protected final void buildBasinsOfSeaProvinces() {
        int currBasin;
        for(currBasin = 0; currBasin < this.getProvincesSize(); ++currBasin) {
            this.getProvince(currBasin).setBasin(-1);
        }

        CFG.map.iNumOfBasins = 0;
        currBasin = 0;
        List<Integer> recentlyAdded = new ArrayList();
        List<Integer> currProvinces = new ArrayList();

        for(int p = 0; p < this.getProvincesSize(); ++p) {
            if (this.getProvince(p).getSeaProvince() && this.getProvince(p).getBasinID() < 0) {
                this.getProvince(p).setBasin(currBasin);
                recentlyAdded.add(p);

                while(recentlyAdded.size() > 0) {
                    currProvinces.clear();

                    int a;
                    for(a = recentlyAdded.size() - 1; a >= 0; --a) {
                        boolean wasntAdded = true;

                        for(int j = currProvinces.size() - 1; j >= 0; --j) {
                            if (currProvinces.get(j) == recentlyAdded.get(a)) {
                                wasntAdded = false;
                                break;
                            }
                        }

                        if (wasntAdded) {
                            currProvinces.add(recentlyAdded.get(a));
                        }
                    }

                    recentlyAdded.clear();

                    for(a = currProvinces.size() - 1; a >= 0; --a) {
                        for(int i = 0; i < CFG.game.getProvince((Integer)currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                            if (CFG.game.getProvince(CFG.game.getProvince((Integer)currProvinces.get(a)).getNeighboringProvinces(i)).getSeaProvince() && CFG.game.getProvince(CFG.game.getProvince((Integer)currProvinces.get(a)).getNeighboringProvinces(i)).getBasinID() < 0) {
                                CFG.game.getProvince(CFG.game.getProvince((Integer)currProvinces.get(a)).getNeighboringProvinces(i)).setBasin(currBasin);
                                recentlyAdded.add(CFG.game.getProvince((Integer)currProvinces.get(a)).getNeighboringProvinces(i));
                            }
                        }
                    }
                }

                ++currBasin;
                recentlyAdded.clear();
                currProvinces.clear();
            }
        }

        CFG.map.iNumOfBasins = currBasin;
    }

    protected final void loadRegions() {
        this.lRegions.clear();
        this.iRegionsSize = 0;
        FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "regions");
        String text = file.readString();
        String[] sAllRegions = text.split("\n");
        List<Boolean> tempAdded = new ArrayList();

        int i;
        for(i = 0; i < CFG.game.getProvincesSize(); ++i) {
            tempAdded.add(false);
        }

        for(i = 0; i < sAllRegions.length; ++i) {
            String[] sRegion = sAllRegions[i].split(";");
            Region newRegion = new Region();

            int j;
            for(j = 0; j < sRegion.length; ++j) {
                newRegion.addProvince(Integer.parseInt(sRegion[j]));
            }

            for(j = 0; j < sRegion.length; ++j) {
                tempAdded.set(newRegion.getProvince(j), true);
            }

            this.lRegions.add(newRegion);
            ((Region)this.lRegions.get(i)).buildRegionBounds();
        }

        Region tempRegionOfProvincesWithoutIDs = new Region();

        for(i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (!(Boolean)tempAdded.get(i)) {
                tempRegionOfProvincesWithoutIDs.addProvince(i);
            }
        }

        if (tempRegionOfProvincesWithoutIDs.getProvincesSize2() > 0) {
            this.lRegions.add(tempRegionOfProvincesWithoutIDs);
            ((Region)this.lRegions.get(this.lRegions.size() - 1)).buildRegionBounds();
        }

        this.iRegionsSize = this.lRegions.size();
    }

    protected final void initGameScenarios() {
        this.gameScenarios = new Game_Scenarios();
        this.gameScenarios.loadGame_Scenarios(true);
    }

    protected final void initGameCities() {
        this.gameCities = new Game_Cities();
    }

    protected final void initGameMountains() {
        this.gameMountains = new Game_Mountains();
        this.gameWonders = new Game_Wonders();
    }

    protected final void initPlayers() {
        if (this.lPlayers != null) {
            this.lPlayers.clear();
            this.iPlayersSize = 0;
        }

        this.lPlayers = new ArrayList();
        this.addPlayer();
        CFG.menuManager.rebuildCivilizations_Info_Players();
    }

    protected final void initPlayers(List<Save_Player_GameData> savedPlayers) {
        if (this.lPlayers != null) {
            this.lPlayers.clear();
            this.iPlayersSize = 0;
        }

        this.lPlayers = new ArrayList();

        for(int i = 0; i < savedPlayers.size(); ++i) {
            this.lPlayers.add(new Player((Save_Player_GameData)savedPlayers.get(i)));
        }

        this.iPlayersSize = this.lPlayers.size();
    }

    protected final void build_PreDefinedCivsBorders(int nCivID) {
        block37: {
            if ("ran".equals(CFG.game.getCiv(nCivID).getCivTag()) || this.getCiv(nCivID).getNumOfProvinces() < 2) {
                return;
            }
            try {
                FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "predefined_borders/" + this.getCiv(nCivID).getCivTag());
                PreDefined_Borders_GameData tempData = (PreDefined_Borders_GameData)CFG.deserialize(file.readBytes());
                for (int i = 0; i < tempData.getDataSize(); ++i) {
                    if (tempData.getData(i).getProvincesSize() != this.getCiv(nCivID).getNumOfProvinces()) continue;
                    boolean tReturn = true;
                    for (int k = 0; k < this.getCiv(nCivID).getNumOfUnits(); ++k) {
                        if (tempData.getData(i).hasProvinceID(this.getCiv(nCivID).getProvinceID(k))) continue;
                        tReturn = false;
                        break;
                    }
                    if (!tReturn) continue;
                    return;
                }
                tempData.addData(this.build_PreDefinedCivsBorders_CivData(nCivID));
                OutputStream osProvince = null;
                try {
                    FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "predefined_borders/" + this.getCiv(nCivID).getCivTag());
                    fileProvince.writeBytes(CFG.serialize(tempData), false);
                }
                catch (IOException ex) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
                finally {
                    block36: {
                        if (osProvince != null) {
                            try {
                                osProvince.close();
                            }
                            catch (Exception ex) {
                                if (!CFG.LOGS) break block36;
                                CFG.exceptionStack(ex);
                            }
                        }
                    }
                }
                return;
            }
            catch (ClassNotFoundException e) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }
            catch (IOException e) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }
            catch (GdxRuntimeException ex) {
                if (!CFG.LOGS) break block37;
                CFG.exceptionStack(ex);
            }
        }
        PreDefined_Borders_GameData tempData = new PreDefined_Borders_GameData();
        tempData.addData(this.build_PreDefinedCivsBorders_CivData(nCivID));
        OutputStream osProvince = null;
        try {
            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "predefined_borders/" + this.getCiv(nCivID).getCivTag());
            fileProvince.writeBytes(CFG.serialize(tempData), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block39: {
                if (osProvince != null) {
                    try {
                        osProvince.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block39;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
    }

    private final PreDefined_Borders_Data_GameData build_PreDefinedCivsBorders_CivData(int nCivID) {
        PreDefined_Borders_Data_GameData tempBorders = new PreDefined_Borders_Data_GameData();
        tempBorders.setCapitalProvinceID(this.getCiv(nCivID).getCapitalProvinceID());

        for(int i = 0; i < this.getCiv(nCivID).getNumOfProvinces(); ++i) {
            tempBorders.addProvinceID(this.getCiv(nCivID).getProvinceID(i));
        }

        return tempBorders;
    }

    protected final void deleteSuggestedOwners() {
        List<String> tempL = CFG.getFileNames("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/");

        for(int i = 0; i < tempL.size(); ++i) {
            Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/" + (String)tempL.get(i)).delete();
        }

    }

    protected final void build_SuggestedOwners() {
        for(int u = 0; u < Game_Scenarios.SCENARIOS_SIZE; ++u) {
            this.build_SuggestedOwners(u);
        }

        CFG.toast.setInView(CFG.langManager.get("Done") + " [" + Game_Scenarios.SCENARIOS_SIZE + "/" + Game_Scenarios.SCENARIOS_SIZE + "]");
    }

    protected final void build_SuggestedOwners(int nScenarioID) {
        CFG.game.setScenarioID(nScenarioID);
        CFG.game.loadScenario(true);

        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && !this.getCiv(i).getCivTag().equals("ran") && CFG.ideologiesManager.REBELS_ID != CFG.ideologiesManager.getIdeologyID(this.getCiv(i).getCivTag())) {
                try {
                    FileHandle file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/" + this.getCiv(i).getCapitalProvinceID());
                    String sOwners = file.readString();
                    String[] sRes = sOwners.split(";");
                    boolean bAdd = true;
                    boolean updateDate = false;

                    for(int j = 0; j < sRes.length; j += 2) {
                        if (sRes[j].equals(this.getCiv(i).getCivTag())) {
                            bAdd = false;
                            if (Game_Calendar.currentYear < Integer.parseInt(sRes[j + 1])) {
                                updateDate = true;
                                sRes[j + 1] = "" + Game_Calendar.currentYear;
                            }
                            break;
                        }
                    }

                    int k;
                    FileHandle fileSaveSuggestedOwners;
                    if (!bAdd) {
                        if (updateDate) {
                            fileSaveSuggestedOwners = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/" + this.getCiv(i).getCapitalProvinceID());
                            fileSaveSuggestedOwners.writeString(sRes[0] + ";", false);

                            for(k = 1; k < sRes.length; ++k) {
                                fileSaveSuggestedOwners.writeString(sRes[k] + ";", true);
                            }
                        }
                    } else {
                        fileSaveSuggestedOwners = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/" + this.getCiv(i).getCapitalProvinceID());
                        fileSaveSuggestedOwners.writeString(sRes[0] + ";", false);

                        for(k = 1; k < sRes.length; ++k) {
                            fileSaveSuggestedOwners.writeString(sRes[k] + ";", true);
                        }

                        fileSaveSuggestedOwners.writeString(this.getCiv(i).getCivTag() + ";" + Game_Calendar.currentYear + ";", true);
                    }
                } catch (GdxRuntimeException var10) {
                    FileHandle fileSaveSuggestedOwners = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "suggested_owners/" + this.getCiv(i).getCapitalProvinceID());
                    fileSaveSuggestedOwners.writeString(this.getCiv(i).getCivTag() + ";" + Game_Calendar.currentYear + ";", false);
                }
            }
        }

        CFG.toast.setInView(CFG.langManager.get("Done") + " #" + CFG.langManager.get(CFG.game.getGameScenarios().getScenarioName(nScenarioID)), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE);
    }

    protected final void loadScenario_RandomGame() {
        this.disposeCivilizations_WithoutWasteland();
        this.lCivs = this.gameScenarios.loadCivilizations_RandomGame();
        this.iCivsSize = this.lCivs.size();
        this.iAvailableCivilizations = this.iCivsSize - 1;
        CFG.holyRomanEmpire_Manager.initHolyRomanEmpire();
        Random oR = new Random();

        int i;
        for(i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() < 0) {
                CFG.gameNewGame.findRandomCapital(i, oR);
            }
        }

        for(i = 0; i < this.getProvincesSize(); ++i) {
            if (!this.getProvince(i).getSeaProvince()) {
                for(int j = 0; j < this.getProvince(i).getProvinceBordersLandByLandSize(); ++j) {
                    ((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).setIsCivilizationBorder(this.getProvince(i).getCivID() != this.getProvince(((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).getWithProvinceID()).getCivID(), i);
                }

                if (this.getProvince(i).getCivID() > 0) {
                    this.getCiv(this.getProvince(i).getCivID()).addProvince_Just(i);
                }
            }
        }

        this.initPlayers();
        this.getPlayer(0).setCivID(1);

        for(i = 1; i < CFG.randomGameManager.getPlayersSize(); ++i) {
            this.addPlayer(i + 1);
        }

        CFG.province_Cores_GameData = new Province_Cores_GameData();
        this.getGameScenarios().buildProvincePopulationAndEconomy(false, false);
        this.getGameScenarios().buildDiplomacy();
        this.build_Leaders();
        this.buildCivilizationsRegions();
        this.buildCivilizationsRegions_TextOver();
        CFG.gameAction.buildRank_Score();
        CFG.menuManager.updateCreateNewGame_Top();
        CFG.disposeActiveCivFlag();
    }

    protected final void loadSavedGame(int iLoadID) {
        try {
            FileHandle file2;
            if (CFG.readLocalFiles()) {
                file2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
            } else {
                file2 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
            }

            String tempTags = file2.readString();
            String[] tSplted = tempTags.split(";");
            if (!Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_1").exists() && !Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_1").exists()) {
                FileHandle fileReadData;
                if (CFG.readLocalFiles()) {
                    fileReadData = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID]);
                } else {
                    fileReadData = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID]);
                }

                Save_GameData tempSavedGame = (Save_GameData)CFG.deserialize(fileReadData.readBytes());
                this.disposeCivilizations();
                CFG.FOG_OF_WAR = tempSavedGame.FOG_OF_WAR;
                CFG.SPECTATOR_MODE = tempSavedGame.SPECTATOR_MODE;
                CFG.DIFFICULTY = tempSavedGame.DIFFICULTY;
                CFG.SANDBOX_MODE = tempSavedGame.SANDBOX_MODE;
                Game_Calendar.TURN_ID = tempSavedGame.iTurnID;
                Game_Calendar.TURNS_SINCE_LAST_WAR = tempSavedGame.TURNS_SINCE_LAST_WAR;
                Game_Calendar.currentDay = tempSavedGame.iDay;
                Game_Calendar.currentMonth = tempSavedGame.iMonth;
                Game_Calendar.currentYear = tempSavedGame.iYear;
                Game_Calendar.CURRENT_AGEID = CFG.gameAges.getAgeOfYear(Game_Calendar.currentYear);
                Game_Calendar.ENABLE_COLONIZATION = tempSavedGame.ENABLE_COLONIZATION;
                Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = tempSavedGame.ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
                Game_Calendar.COLONIZATION_TECH_LEVEL = tempSavedGame.COLONIZATION_TECH_LEVEL;
                Game_Calendar.GAME_SPEED = tempSavedGame.GAME_SPEED;
                CFG.game.getGameScenarios().setScenario_StartingPopulation(tempSavedGame.STARTING_POPULATION);
                CFG.game.getGameScenarios().setScenario_StartingEconomy(tempSavedGame.STARTING_ECONOMY);
                CFG.game.getGameScenarios().setScenario_PopulationGrowthRate_Modifier(tempSavedGame.POPULATION_GROWTH_RATE_MODIFIER);
                CFG.game.getGameScenarios().setScenario_EconomyGrowthRate_Modifier(tempSavedGame.ECONOMY_GROWTH_RATE_MODIFIER);
                CFG.game.getGameScenarios().setScenario_DiseasesDeathRate_Modifier(tempSavedGame.DISEASES_DEATH_REATE_MODIFIER);
                VicotryManager.VICTORY_CONTROL_PROVINCES_PERC = tempSavedGame.VICTORY_CONTROL_PROVINCES_PERC;
                VicotryManager.VICTORY_LIMIT_OF_TURNS = tempSavedGame.VICTORY_LIMIT_OF_TURNS;
                VicotryManager.VICTORY_TECHNOLOGY = tempSavedGame.VICTORY_TECHNOLOGY;
                CFG.game.getGameScenarios().sActiveScenarioTag = tempSavedGame.sActiveScenarioTag;
                this.lCivs = this.gameScenarios.loadCivilizationsLoadGame(tempSavedGame.lCivsData);
                this.iCivsSize = this.lCivs.size();

                int i;
                for(i = 0; i < this.getCivsSize(); ++i) {
                    this.getCiv(i).buildRegroupLines_AfterLoading();
                }

                for(i = 1; i < CFG.game.getCivsSize(); ++i) {
                    CFG.game.getCiv(i).buildDiplomacy(false);
                }

                for(i = 0; i < tempSavedGame.lCivsDiploData.size(); ++i) {
                    int j;
                    for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lNonAggressionPacts.size(); ++j) {
                        CFG.game.getCiv(i + 1).setNonAggressionPact(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lNonAggressionPacts.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lNonAggressionPacts.get(j)).iValue);
                    }

                    for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lDefensivePact.size(); ++j) {
                        CFG.game.getCiv(i + 1).setDefensivePact(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lDefensivePact.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lDefensivePact.get(j)).iValue);
                    }

                    for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lGuarantee.size(); ++j) {
                        CFG.game.getCiv(i + 1).setGuarantee(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lGuarantee.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lGuarantee.get(j)).iValue);
                    }

                    for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lMilitirayAccess.size(); ++j) {
                        CFG.game.getCiv(i + 1).setMilitaryAccess(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lMilitirayAccess.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lMilitirayAccess.get(j)).iValue);
                    }

                    for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lTruce.size(); ++j) {
                        CFG.game.getCiv(i + 1).setTruce(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lTruce.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame.lCivsDiploData.get(i)).lTruce.get(j)).iValue);
                    }
                }

                for(i = 0; i < tempSavedGame.lProvincesData.size(); ++i) {
                    CFG.game.getProvince(i).saveProvinceData = (Save_Provinces_GameData)tempSavedGame.lProvincesData.get(i);
                }

                for(i = 0; i < CFG.game.getProvincesSize(); ++i) {
                    if (CFG.game.getProvince(i).getCivID() > 0) {
                        if (CFG.game.getProvince(i).getSeaProvince()) {
                            CFG.game.getProvince(i).setCivID(0, false);
                        } else {
                            CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).addProvince_Just(i);
                        }
                    }
                }

                CFG.eventsManager.eventsGD = tempSavedGame.eventsGameData;
                CFG.holyRomanEmpire_Manager.holyRomanEmpire = tempSavedGame.holyRomanEmpire_GameData;
                CFG.game.buildAlliances(tempSavedGame.lAlliances);
                CFG.game.initPlayers(tempSavedGame.lPlayers);
                CFG.game.buildCivilizationsRegions();
                CFG.game.buildWastelandLevels();

                for(i = 0; i < CFG.game.getProvincesSize(); ++i) {
                    CFG.game.getProvince(i).updateProvinceBorder();
                }

                for(i = 0; i < CFG.game.getPlayersSize(); ++i) {
                    CFG.game.getPlayer(i).loadPlayersFlag();
                }

                this.lWars = new ArrayList();

                for(i = 0; i < tempSavedGame.lWars.size(); ++i) {
                    this.lWars.add(tempSavedGame.lWars.get(i));
                }

                this.iWarsSize = this.lWars.size();
                this.lPeaceTreaties = new ArrayList();

                for(i = 0; i < tempSavedGame.lPeaceTreaties.size(); ++i) {
                    this.lPeaceTreaties.add(tempSavedGame.lPeaceTreaties.get(i));
                }

                CFG.plagueManager.lPlagues_INGAME.clear();
                CFG.plagueManager.lPlagues_INGAME = new ArrayList();

                for(i = 0; i < tempSavedGame.lPlagues_INGAME.size(); ++i) {
                    CFG.plagueManager.lPlagues_INGAME.add(tempSavedGame.lPlagues_INGAME.get(i));
                }

                CFG.game_NextTurnUpdate.buildLevelsOfCities();
                CFG.gameAction.buildRank_Score();
                SaveManager.saveTag = tSplted[iLoadID];
                FileHandle fileReadData4;
                if (CFG.readLocalFiles()) {
                    fileReadData4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_O");
                } else {
                    fileReadData4 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_O");
                }

                CFG.timelapseManager.timelapseOwnersGameData = (Timelapse_Owners_GameData)CFG.deserialize(fileReadData4.readBytes());
                FileHandle fileReadData2;
                if (CFG.readLocalFiles()) {
                    fileReadData2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_T");
                } else {
                    fileReadData2 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_T");
                }

                CFG.timelapseManager.timelapseGameData = (Timelapse_GameData)CFG.deserialize(fileReadData2.readBytes());
                FileHandle fileReadData3;
                if (CFG.readLocalFiles()) {
                    fileReadData3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_S");
                } else {
                    fileReadData3 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_S");
                }

                CFG.timelapseManager.timelapseStatsGD = (Timelapse_Stats_GameData)CFG.deserialize(fileReadData3.readBytes());
                CFG.timelapseManager.timelapseTurnChanges = new Timelapse_TurnChanges_GameData();
                CFG.timelapseManager.timelapseTurnChanges.lTurnChanges.add(new ArrayList());

                try {
                    FileHandle fileReadData8;
                    if (CFG.readLocalFiles()) {
                        fileReadData8 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_2");
                    } else {
                        fileReadData8 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_2");
                    }

                    Save_GameData2 tempDataSav = (Save_GameData2)CFG.deserialize(fileReadData8.readBytes());
                    Game_Calendar.AI_AGGRESSIVNESS = tempDataSav.AI_AGGRESSIVNESS;
                } catch (IndexOutOfBoundsException var12) {
                } catch (GdxRuntimeException var13) {
                } catch (ClassNotFoundException var14) {
                } catch (IOException var15) {
                }
            } else {
                this.loadSavedGame_NEW(iLoadID);
            }

        } catch (GdxRuntimeException var16) {
            CFG.exceptionStack(var16);
        } catch (ClassNotFoundException var17) {
            CFG.exceptionStack(var17);
        } catch (IOException var18) {
            CFG.exceptionStack(var18);
        } catch (IndexOutOfBoundsException var19) {
            IndexOutOfBoundsException e = var19;
            CFG.exceptionStack(e);
        }
    }

    protected final void loadSavedGame_NEW(int iLoadID) {
        try {
            FileHandle file2;
            if (CFG.readLocalFiles()) {
                file2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
            } else {
                file2 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + "Age_of_Civilizations");
            }

            String tempTags = file2.readString();
            String[] tSplted = tempTags.split(";");
            FileHandle fileReadData_1;
            if (CFG.readLocalFiles()) {
                fileReadData_1 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_1");
            } else {
                fileReadData_1 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_1");
            }

            Save_GameData_1 tempSavedGame = (Save_GameData_1)CFG.deserialize(fileReadData_1.readBytes());
            this.disposeCivilizations();
            CFG.FOG_OF_WAR = tempSavedGame.FOG_OF_WAR;
            CFG.SPECTATOR_MODE = tempSavedGame.SPECTATOR_MODE;
            CFG.DIFFICULTY = tempSavedGame.DIFFICULTY;
            CFG.SANDBOX_MODE = tempSavedGame.SANDBOX_MODE;
            Game_Calendar.TURN_ID = tempSavedGame.iTurnID;
            Game_Calendar.TURNS_SINCE_LAST_WAR = tempSavedGame.TURNS_SINCE_LAST_WAR;
            Game_Calendar.currentDay = tempSavedGame.iDay;
            Game_Calendar.currentMonth = tempSavedGame.iMonth;
            Game_Calendar.currentYear = tempSavedGame.iYear;
            Game_Calendar.CURRENT_AGEID = CFG.gameAges.getAgeOfYear(Game_Calendar.currentYear);
            Game_Calendar.ENABLE_COLONIZATION = tempSavedGame.ENABLE_COLONIZATION;
            Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES = tempSavedGame.ENABLE_COLONIZATION_NEUTRAL_PROVINCES;
            Game_Calendar.COLONIZATION_TECH_LEVEL = tempSavedGame.COLONIZATION_TECH_LEVEL;
            Game_Calendar.GAME_SPEED = tempSavedGame.GAME_SPEED;
            CFG.game.getGameScenarios().setScenario_StartingPopulation(tempSavedGame.STARTING_POPULATION);
            CFG.game.getGameScenarios().setScenario_StartingEconomy(tempSavedGame.STARTING_ECONOMY);
            CFG.game.getGameScenarios().setScenario_PopulationGrowthRate_Modifier(tempSavedGame.POPULATION_GROWTH_RATE_MODIFIER);
            CFG.game.getGameScenarios().setScenario_EconomyGrowthRate_Modifier(tempSavedGame.ECONOMY_GROWTH_RATE_MODIFIER);
            CFG.game.getGameScenarios().setScenario_DiseasesDeathRate_Modifier(tempSavedGame.DISEASES_DEATH_REATE_MODIFIER);
            VicotryManager.VICTORY_CONTROL_PROVINCES_PERC = tempSavedGame.VICTORY_CONTROL_PROVINCES_PERC;
            VicotryManager.VICTORY_LIMIT_OF_TURNS = tempSavedGame.VICTORY_LIMIT_OF_TURNS;
            VicotryManager.VICTORY_TECHNOLOGY = tempSavedGame.VICTORY_TECHNOLOGY;
            CFG.game.getGameScenarios().sActiveScenarioTag = tempSavedGame.sActiveScenarioTag;
            tempSavedGame = null;
            FileHandle fileReadData_2;
            if (CFG.readLocalFiles()) {
                fileReadData_2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_2X");
            } else {
                fileReadData_2 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_2X");
            }

            Save_GameData_2 tempSavedGame_2 = (Save_GameData_2)CFG.deserialize(fileReadData_2.readBytes());
            this.lCivs = this.gameScenarios.loadCivilizationsLoadGame(tempSavedGame_2.lCivsData);
            this.iCivsSize = this.lCivs.size();
            tempSavedGame_2 = null;

            int i;
            for(i = 0; i < this.getCivsSize(); ++i) {
                this.getCiv(i).buildRegroupLines_AfterLoading();
            }

            for(i = 1; i < CFG.game.getCivsSize(); ++i) {
                CFG.game.getCiv(i).buildDiplomacy(false);
            }

            FileHandle fileReadData_3;
            if (CFG.readLocalFiles()) {
                fileReadData_3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_3");
            } else {
                fileReadData_3 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_3");
            }

            Save_GameData_3 tempSavedGame_3 = (Save_GameData_3)CFG.deserialize(fileReadData_3.readBytes());

            for(i = 0; i < tempSavedGame_3.lCivsDiploData.size(); ++i) {
                int j;
                for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lNonAggressionPacts.size(); ++j) {
                    CFG.game.getCiv(i + 1).setNonAggressionPact(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lNonAggressionPacts.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lNonAggressionPacts.get(j)).iValue);
                }

                for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lDefensivePact.size(); ++j) {
                    CFG.game.getCiv(i + 1).setDefensivePact(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lDefensivePact.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lDefensivePact.get(j)).iValue);
                }

                for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lGuarantee.size(); ++j) {
                    CFG.game.getCiv(i + 1).setGuarantee(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lGuarantee.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lGuarantee.get(j)).iValue);
                }

                for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lMilitirayAccess.size(); ++j) {
                    CFG.game.getCiv(i + 1).setMilitaryAccess(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lMilitirayAccess.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lMilitirayAccess.get(j)).iValue);
                }

                for(j = 0; j < ((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lTruce.size(); ++j) {
                    CFG.game.getCiv(i + 1).setTruce(((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lTruce.get(j)).id, ((Save_CivDiploInfo_GameData)((Save_CivDiplo_GameData)tempSavedGame_3.lCivsDiploData.get(i)).lTruce.get(j)).iValue);
                }
            }

            tempSavedGame_3 = null;
            FileHandle fileReadData_4;
            if (CFG.readLocalFiles()) {
                fileReadData_4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_4");
            } else {
                fileReadData_4 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_4");
            }

            Save_GameData_4 tempSavedGame_4 = (Save_GameData_4)CFG.deserialize(fileReadData_4.readBytes());


            for(i = 0; i < tempSavedGame_4.lProvincesData.size(); ++i) {
                CFG.game.getProvince(i).saveProvinceData = (Save_Provinces_GameData)tempSavedGame_4.lProvincesData.get(i);
            }

            for(i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (CFG.game.getProvince(i).getCivID() > 0) {
                    if (CFG.game.getProvince(i).getSeaProvince()) {
                        CFG.game.getProvince(i).setCivID(0, false);
                    } else {
                        CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).addProvince_Just(i);
                    }
                }
            }

            tempSavedGame_4 = null;
            FileHandle fileReadData_11;
            if (CFG.readLocalFiles()) {
                fileReadData_11 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_11");
            } else {
                fileReadData_11 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_11");
            }

            Save_GameData_11 tempSavedGame_11 = (Save_GameData_11)CFG.deserialize(fileReadData_11.readBytes());
            CFG.eventsManager.eventsGD = tempSavedGame_11.eventsGameData;
            FileHandle fileReadData_10;
            if (CFG.readLocalFiles()) {
                fileReadData_10 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_10");
            } else {
                fileReadData_10 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_10");
            }

            Save_GameData_10 tempSavedGame_10 = (Save_GameData_10)CFG.deserialize(fileReadData_10.readBytes());
            CFG.holyRomanEmpire_Manager.holyRomanEmpire = tempSavedGame_10.holyRomanEmpire_GameData;
            tempSavedGame_10 = null;
            FileHandle fileReadData_6;
            if (CFG.readLocalFiles()) {
                fileReadData_6 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_6");
            } else {
                fileReadData_6 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_6");
            }

            Save_GameData_6 tempSavedGame_6 = (Save_GameData_6)CFG.deserialize(fileReadData_6.readBytes());
            CFG.game.buildAlliances(tempSavedGame_6.lAlliances);
            tempSavedGame_6 = null;
            FileHandle fileReadData_5;
            if (CFG.readLocalFiles()) {
                fileReadData_5 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_5");
            } else {
                fileReadData_5 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_5");
            }

            Save_GameData_5 tempSavedGame_5 = (Save_GameData_5)CFG.deserialize(fileReadData_5.readBytes());
            CFG.game.initPlayers(tempSavedGame_5.lPlayers);
            tempSavedGame_5 = null;
            CFG.game.buildCivilizationsRegions();
            CFG.game.buildWastelandLevels();

            for(i = 0; i < CFG.game.getProvincesSize(); ++i) {
                CFG.game.getProvince(i).updateProvinceBorder();
            }

            for(i = 0; i < CFG.game.getPlayersSize(); ++i) {
                CFG.game.getPlayer(i).loadPlayersFlag();
            }

            FileHandle fileReadData_7;
            if (CFG.readLocalFiles()) {
                fileReadData_7 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_7");
            } else {
                fileReadData_7 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_7");
            }

            Save_GameData_7 tempSavedGame_7 = (Save_GameData_7)CFG.deserialize(fileReadData_7.readBytes());
            this.lWars = new ArrayList();

            for(i = 0; i < tempSavedGame_7.lWars.size(); ++i) {
                this.lWars.add(tempSavedGame_7.lWars.get(i));
            }

            this.iWarsSize = this.lWars.size();
            fileReadData_7 = null;
            FileHandle fileReadData_8;
            if (CFG.readLocalFiles()) {
                fileReadData_8 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_8");
            } else {
                fileReadData_8 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_8");
            }

            Save_GameData_8 tempSavedGame_8 = (Save_GameData_8)CFG.deserialize(fileReadData_8.readBytes());
            this.lPeaceTreaties = new ArrayList();

            for(i = 0; i < tempSavedGame_8.lPeaceTreaties.size(); ++i) {
                this.lPeaceTreaties.add(tempSavedGame_8.lPeaceTreaties.get(i));
            }

            tempSavedGame_8 = null;
            FileHandle fileReadData_9;
            if (CFG.readLocalFiles()) {
                fileReadData_9 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_9");
            } else {
                fileReadData_9 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_9");
            }

            Save_GameData_9 tempSavedGame_9 = (Save_GameData_9)CFG.deserialize(fileReadData_9.readBytes());
            CFG.plagueManager.lPlagues_INGAME.clear();
            CFG.plagueManager.lPlagues_INGAME = new ArrayList();

            for(i = 0; i < tempSavedGame_9.lPlagues_INGAME.size(); ++i) {
                CFG.plagueManager.lPlagues_INGAME.add(tempSavedGame_9.lPlagues_INGAME.get(i));
            }

            tempSavedGame_9 = null;
            CFG.game_NextTurnUpdate.buildLevelsOfCities();
            CFG.gameAction.buildRank_Score();
            SaveManager.saveTag = tSplted[iLoadID];
            FileHandle fileReadData4;
            if (CFG.readLocalFiles()) {
                fileReadData4 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_O");
            } else {
                fileReadData4 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_O");
            }

            CFG.timelapseManager.timelapseOwnersGameData = (Timelapse_Owners_GameData)CFG.deserialize(fileReadData4.readBytes());
            FileHandle fileReadData2;
            if (CFG.readLocalFiles()) {
                fileReadData2 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_T");
            } else {
                fileReadData2 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_T");
            }

            CFG.timelapseManager.timelapseGameData = (Timelapse_GameData)CFG.deserialize(fileReadData2.readBytes());
            FileHandle fileReadData3;
            if (CFG.readLocalFiles()) {
                fileReadData3 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_S");
            } else {
                fileReadData3 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + "TS/" + tSplted[iLoadID] + "_S");
            }

            CFG.timelapseManager.timelapseStatsGD = (Timelapse_Stats_GameData)CFG.deserialize(fileReadData3.readBytes());
            CFG.timelapseManager.timelapseTurnChanges = new Timelapse_TurnChanges_GameData();
            CFG.timelapseManager.timelapseTurnChanges.lTurnChanges.add(new ArrayList());

            try {
                FileHandle fileReadData8;
                if (CFG.readLocalFiles()) {
                    fileReadData8 = Gdx.files.local("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_2");
                } else {
                    fileReadData8 = Gdx.files.internal("saves/games/" + CFG.map.getFile_ActiveMap_Path() + tSplted[iLoadID] + "/" + tSplted[iLoadID] + "_2");
                }

                Save_GameData2 tempDataSav = (Save_GameData2)CFG.deserialize(fileReadData8.readBytes());
                Game_Calendar.AI_AGGRESSIVNESS = tempDataSav.AI_AGGRESSIVNESS;
            } catch (IndexOutOfBoundsException var32) {
            } catch (GdxRuntimeException var33) {
            } catch (ClassNotFoundException var34) {
            } catch (IOException var35) {
            }

        } catch (GdxRuntimeException var36) {
            CFG.exceptionStack(var36);
        } catch (ClassNotFoundException var37) {
            CFG.exceptionStack(var37);
        } catch (IOException var38) {
            CFG.exceptionStack(var38);
        } catch (IndexOutOfBoundsException var39) {
            IndexOutOfBoundsException e = var39;
            CFG.exceptionStack(e);
        }
    }

    protected final void build_Leaders() {
        List<String> tempTags = new ArrayList();

        String[] tagsSPLITED;
        List tempFiles;
        int i;
        int k;
        try {
            FileHandle tempFileT;
            String tempT;
            if (CFG.readLocalFiles()) {
                try {
                    tagsSPLITED = null;
                    if (!CFG.isDesktop()) {
                        tempFileT = Gdx.files.internal("game/leaders/Age_of_Civilizations");
                        tempT = tempFileT.readString();
                        tagsSPLITED = tempT.split(";");
                    } else {
                        tempFiles = CFG.getFileNames("game/leaders/");
                        i = 0;

                        for(i = tempFiles.size(); i < i; ++i) {
                            if (((String)tempFiles.get(i)).equals("Age_of_Civilizations")) {
                                tempFiles.remove(i);
                                break;
                            }
                        }

                        tagsSPLITED = new String[tempFiles.size()];
                        i = 0;

                        for(i = tempFiles.size(); i < i; ++i) {
                            tagsSPLITED[i] = (String)tempFiles.get(i);
                        }
                    }

                    i = 0;

                    for(i = tagsSPLITED.length; i < i; ++i) {
                        tempTags.add(tagsSPLITED[i]);
                    }
                } catch (GdxRuntimeException var14) {
                }

                try {
                    tempFileT = Gdx.files.local("game/leaders/Age_of_Civilizations");
                    tempT = tempFileT.readString();
                    tagsSPLITED = tempT.split(";");
                    i = 0;

                    for(int iSize = tagsSPLITED.length; i < iSize; ++i) {
                        boolean add = true;

                        for(k = 0; k < tempTags.size(); ++k) {
                            if (tagsSPLITED[i].equals(tempTags.get(k))) {
                                add = false;
                            }
                        }

                        if (add) {
                            tempTags.add(tagsSPLITED[i]);
                        }
                    }
                } catch (GdxRuntimeException var13) {
                }
            } else {
                tagsSPLITED = null;
                if (!CFG.isDesktop()) {
                    tempFileT = Gdx.files.internal("game/leaders/Age_of_Civilizations");
                    tempT = tempFileT.readString();
                    tagsSPLITED = tempT.split(";");
                } else {
                    tempFiles = CFG.getFileNames("game/leaders/");
                    i = 0;

                    for(i = tempFiles.size(); i < i; ++i) {
                        if (((String)tempFiles.get(i)).equals("Age_of_Civilizations")) {
                            tempFiles.remove(i);
                            break;
                        }
                    }

                    tagsSPLITED = new String[tempFiles.size()];
                    i = 0;

                    for(i = tempFiles.size(); i < i; ++i) {
                        tagsSPLITED[i] = (String)tempFiles.get(i);
                    }
                }

                i = 0;

                for(i = tagsSPLITED.length; i < i; ++i) {
                    tempTags.add(tagsSPLITED[i]);
                }
            }
        } catch (GdxRuntimeException var15) {
        }

        List<String> tRealTags = new ArrayList();
        List<Integer> tRandLeaders = new ArrayList();

        for(i = 1; i < CFG.game.getCivsSize(); ++i) {
            tRealTags.add(CFG.ideologiesManager.getRealTag(CFG.game.getCiv(i).getCivTag()));
            tRandLeaders.add(1);
        }

        i = 0;

        for(i = tempTags.size(); i < i; ++i) {
            try {
                FileHandle file;
                try {
                    file = Gdx.files.local("game/leaders/" + (String)tempTags.get(i));
                    CFG.leader_GameData = (Leader_GameData)CFG.deserialize(file.readBytes());
                } catch (GdxRuntimeException var9) {
                    file = Gdx.files.internal("game/leaders/" + (String)tempTags.get(i));
                    CFG.leader_GameData = (Leader_GameData)CFG.deserialize(file.readBytes());
                }

                if (CFG.leader_GameData != null) {
                    for(int j = CFG.leader_GameData.getCivsSize() - 1; j >= 0; --j) {
                        for(k = 1; k < CFG.game.getCivsSize(); ++k) {
                            if (CFG.game.getCiv(k).getCivTag().equals(CFG.leader_GameData.getCiv(j)) || ((String)tRealTags.get(k - 1)).equals(CFG.leader_GameData.getCiv(j))) {
                                if (CFG.game.getCiv(k).civGameData.leaderData == null) {
                                    CFG.game.getCiv(k).civGameData.setLeader(CFG.leader_GameData.getLeaderOfCiv());
                                    j = -1;
                                    break;
                                }

                                if (Game_Calendar.currentYear <= 1699 && CFG.settingsManager.randomLeaders) {
                                    if (CFG.leader_GameData.getLeaderOfCiv().getYear() > 1699) {
                                        break;
                                    }

                                    tRandLeaders.set(k - 1, (Integer)tRandLeaders.get(k - 1) + 1);
                                    if ((float)CFG.oR.nextInt(100) < 100.0F / (float)(Integer)tRandLeaders.get(k - 1) || Game_Calendar.currentYear < 1700 && CFG.game.getCiv(k).civGameData.leaderData.getYear() > 1699) {
                                        CFG.game.getCiv(k).civGameData.setLeader(CFG.leader_GameData.getLeaderOfCiv());
                                        j = -1;
                                        break;
                                    }
                                } else if (Math.abs(CFG.leader_GameData.getLeaderOfCiv().getYear() + 30 - Game_Calendar.currentYear) < Math.abs(CFG.game.getCiv(k).civGameData.leaderData.getYear() + 40 - Game_Calendar.currentYear)) {
                                    CFG.game.getCiv(k).civGameData.setLeader(CFG.leader_GameData.getLeaderOfCiv());
                                    j = -1;
                                    break;
                                }
                            }
                        }
                    }
                }
            } catch (ClassNotFoundException var10) {
            } catch (IOException var11) {
            } catch (GdxRuntimeException var12) {
            }

            CFG.leader_GameData = null;
        }

        tRealTags.clear();
        tagsSPLITED = null;
        tRandLeaders.clear();
        tempFiles = null;
    }

    protected final void loadScenario(boolean nEditor) {
        this.disposeCivilizations();
        this.lCivs = this.gameScenarios.loadCivilizations(nEditor);
        this.iCivsSize = this.lCivs.size();
        this.iAvailableCivilizations = this.iCivsSize - 1;
        Game_Calendar.TURN_ID = 1;
        CFG.PLAYER_TURNID = 0;
        Game_Calendar.currentDay = this.getGameScenarios().getScenarioDay(this.getScenarioID());
        Game_Calendar.currentMonth = this.getGameScenarios().getScenarioMonth(this.getScenarioID());
        Game_Calendar.currentYear = this.getGameScenarios().getScenarioYear(this.getScenarioID());
        Game_Calendar.CURRENT_AGEID = CFG.gameAges.getAgeOfYear(Game_Calendar.currentYear);
        VicotryManager.VICTORY_CONTROL_PROVINCES_PERC = 100;
        VicotryManager.VICTORY_LIMIT_OF_TURNS = 0;
        VicotryManager.VICTORY_TECHNOLOGY = VicotryManager.getDefault_VcitoryTechnology();

        int i;
        int numOfRandomCivs;
        for(i = 0; i < this.getProvincesSize(); ++i) {
            for(numOfRandomCivs = 0; numOfRandomCivs < this.getProvince(i).getProvinceBordersLandByLandSize(); ++numOfRandomCivs) {
                ((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(numOfRandomCivs)).setIsCivilizationBorder(this.getProvince(i).getCivID() != this.getProvince(((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(numOfRandomCivs)).getWithProvinceID()).getCivID(), i);
            }

            if (this.getProvince(i).getCivID() > 0) {
                this.getCiv(this.getProvince(i).getCivID()).addProvince_Just(i);
            }
        }

        if (nEditor) {
            i = 1;

            for(numOfRandomCivs = 1; i < this.getCivsSize(); ++i) {
                if (this.getCiv(i).getCivTag().equals("ran")) {
                    this.randomCivilizationColor(i);
                    this.getCiv(i).setCivName(this.getCiv(i).getCivName() + " " + numOfRandomCivs++);
                }
            }
        }

        this.getGameScenarios().loadProvincesData(nEditor);
        this.getGameScenarios().loadEventsData();
        this.buildWastelandLevels();
        this.getGameScenarios().loadDiplomacyData(nEditor);
        CFG.holyRomanEmpire_Manager.loadHolyRomanEmpire_ScenarioData();
        this.build_Leaders();
        this.buildCivilizationsRegions();
        this.buildCivilizationsRegions_TextOver();
        if (this.getGameScenarios().getScenario_ActivePallet_TAG() != null) {
            for(i = 0; i < CFG.palletManager.getNumOfPallets(); ++i) {
                if (CFG.palletManager.getPalletTag(i).equals(this.getGameScenarios().getScenario_ActivePallet_TAG())) {
                    CFG.palletManager.setActivePalletID(i + 1);
                    CFG.palletManager.loadCivilizationsPaletteOfColors(CFG.palletManager.getActivePalletID());
                    break;
                }
            }
        }

        CFG.game_NextTurnUpdate.buildLevelsOfCities();
        CFG.gameAction.buildRank_Score();
        CFG.menuManager.updateCreateNewGame_Top();
        CFG.disposeActiveCivFlag();
    }

    private final void disposeCivilizations() {
        if (this.lCivs != null) {
            int i;
            try {
                for(i = 0; i < this.iCivsSize; ++i) {
                    try {
                        this.getCiv(i).getFlag().getTexture().dispose();
                    } catch (GdxRuntimeException var3) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(var3);
                        }
                    } catch (NullPointerException var4) {
                        NullPointerException ex = var4;
                        if (CFG.LOGS) {
                            CFG.exceptionStack(ex);
                        }
                    }
                }
            } catch (IndexOutOfBoundsException var5) {
                IndexOutOfBoundsException ex = var5;
                if (CFG.LOGS) {
                    CFG.exceptionStack(ex);
                }
            }

            for(i = 0; i < this.getProvincesSize(); ++i) {
                this.getProvince(i).setCivID_LoadScenario(0);
                this.getProvince(i).setWasteland(-1);
                this.getProvince(i).setIsCapital(false);
                this.getProvince(i).setRevolutionaryRisk(0.0F);
                this.getProvince(i).setLevelOfFarm(0);
                this.getProvince(i).setLevelOfFort(0);
                this.getProvince(i).setLevelOfWatchTower(0);
                this.getProvince(i).setLevelOfSupply(0);
                this.getProvince(i).setLevelOfWorkshop(0);
                this.getProvince(i).setLevelOfLibrary(0);
                this.getProvince(i).setLevelOfArmoury(0);
                if (this.getProvince(i).getLevelOfPort() > 0) {
                    this.getProvince(i).setLevelOfPort(0);
                }
            }

            this.lAlliances.clear();
            this.iAlliancesSize = 0;
            this.lWars.clear();
            this.iWarsSize = 0;
            this.lPeaceTreaties.clear();
            CFG.plagueManager.lPlagues_INGAME.clear();
            this.lActive_CivRegion.clear();
            this.setActiveProvinceID(-1);
        }

    }

    private final void disposeCivilizations_WithoutWasteland() {
        if (this.lCivs != null) {
            int i;
            for(i = 0; i < this.iCivsSize; ++i) {
                this.getCiv(i).getFlag().getTexture().dispose();
            }

            for(i = 0; i < this.getProvincesSize(); ++i) {
                this.getProvince(i).setCivID_LoadScenario(0);
                this.getProvince(i).resetArmies(0);
                this.getProvince(i).setIsCapital(false);
                this.getProvince(i).setLevelOfFarm(0);
                this.getProvince(i).setLevelOfFort(0);
                this.getProvince(i).setLevelOfWatchTower(0);
                this.getProvince(i).setLevelOfSupply(0);
                this.getProvince(i).setLevelOfWorkshop(0);
                this.getProvince(i).setLevelOfLibrary(0);
                this.getProvince(i).setLevelOfArmoury(0);
                if (this.getProvince(i).getLevelOfPort() > 0) {
                    this.getProvince(i).setLevelOfPort(0);
                }
            }

            this.lAlliances.clear();
            this.iAlliancesSize = 0;
            this.lWars.clear();
            this.iWarsSize = 0;
            this.lPeaceTreaties.clear();
            CFG.plagueManager.lPlagues_INGAME.clear();
            this.lActive_CivRegion.clear();
            this.setActiveProvinceID(-1);
        }

    }

    protected final void buildWastelandLevels() {
        List<Integer> tWasteland = new ArrayList();

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (this.getProvince(i).getWasteland() >= 0 && !this.getProvince(i).getSeaProvince()) {
                tWasteland.add(i);
                this.getProvince(i).setWasteland(0);
            }
        }

        this.buildWastelandLevels(tWasteland, 0, tWasteland.size());
    }

    private final void buildWastelandLevels(List<Integer> tWasteland, int nLevel, int nWastelandSize) {
        try {
            boolean rec = false;

            for(int i = 0; i < nWastelandSize; ++i) {
                if (this.getProvince((Integer)tWasteland.get(i)).getWasteland() == nLevel && this.getProvince((Integer)tWasteland.get(i)).getNeighboringSeaProvincesSize() <= 0) {
                    boolean incLevel = true;

                    for(int j = 0; j < this.getProvince((Integer)tWasteland.get(i)).getNeighboringProvincesSize(); ++j) {
                        if (this.getProvince(this.getProvince((Integer)tWasteland.get(i)).getNeighboringProvinces(j)).getWasteland() < nLevel) {
                            incLevel = false;
                            break;
                        }
                    }

                    if (incLevel) {
                        this.getProvince((Integer)tWasteland.get(i)).setWasteland(nLevel + 1);
                        rec = true;
                    } else {
                        tWasteland.remove(i);
                        --i;
                        nWastelandSize = tWasteland.size();
                    }
                } else {
                    tWasteland.remove(i);
                    --i;
                    nWastelandSize = tWasteland.size();
                }
            }

            if (rec) {
                this.buildWastelandLevels(tWasteland, nLevel + 1, nWastelandSize);
            }
        } catch (StackOverflowError var8) {
            StackOverflowError ex = var8;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void buildCivilizationsRegions() {
        int i;
        for(i = 1; i < this.getCivsSize(); ++i) {
            this.getCiv(i).clearCivRegions();
        }

        for(i = 0; i < this.iProvincesSize; ++i) {
            if (this.getProvince(i).getCivID() != 0 && !this.getCiv(this.getProvince(i).getCivID()).civRegionsContainsProvince(i)) {
                this.getCiv(this.getProvince(i).getCivID()).createCivilizationRegion(i);
            }
        }

        this.buildCivilizationsRegions_TextOver();
    }

    protected final void buildCivilizationRegions(int nCivID) {
        this.getCiv(nCivID).clearCivRegions();

        int j;
        for(j = 0; j < this.getCiv(nCivID).getNumOfProvinces(); ++j) {
            if (CFG.game.getProvince(this.getCiv(nCivID).getProvinceID(j)).getCivRegionID() < 0) {
                this.getCiv(nCivID).createCivilizationRegion(this.getCiv(nCivID).getProvinceID(j));
            }
        }

        for(j = 0; j < this.getCiv(nCivID).getCivRegionsSize(); ++j) {
            this.getCiv(nCivID).getCivRegion(j).buildRegionPath();
        }

    }

    protected final void buildCivilizationsRegions_TextOver() {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            this.buildCivilizationsRegions_TextOver(i);
        }

    }

    protected final void buildCivilizationsRegions_TextOver(int i) {
        for(int j = 0; j < this.getCiv(i).getCivRegionsSize(); ++j) {
            this.getCiv(i).getCivRegion(j).buildRegionPath();
        }

    }

    protected final void disableNonPlayableCivilizations() {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (!this.getCiv(i).getIsAvailable()) {
                this.getProvince(this.getCiv(i).getCapitalProvinceID()).setIsCapital(false);
                this.getProvince(this.getCiv(i).getCapitalProvinceID()).updateDrawArmy();
                int j = 0;

                while(j < this.getCiv(i).getNumOfProvinces()) {
                    for(int k = 1; k < this.getProvince(this.getCiv(i).getProvinceID(j)).getCivsSize(); ++k) {
                        this.getProvince(this.getCiv(i).getProvinceID(j)).removeArmy(k);
                    }

                    this.getProvince(this.getCiv(i).getProvinceID(j)).setCivID(0, false);
                }
            }
        }

    }

    protected final void updateNumOfAvailableCivilizations() {
        this.iAvailableCivilizations = 0;

        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getIsAvailable()) {
                ++this.iAvailableCivilizations;
            }
        }

    }

    protected final void shuffleCivilizations() {
        CFG.game.disableDrawCivlizationsRegions_Players();
        List<Boolean> lTaken = new ArrayList();
        List<Integer> lTakeProvinceOfCivID = new ArrayList();

        for(int i = 1; i < this.getCivsSize(); ++i) {
            lTaken.add(false);
        }

        Random oR = new Random();

        while(lTakeProvinceOfCivID.size() != this.getCivsSize() - 1) {
            int nID;
            do {
                nID = oR.nextInt(this.getCivsSize() - 1) + 1;
            } while((Boolean)lTaken.get(nID - 1));

            lTaken.set(nID - 1, true);
            lTakeProvinceOfCivID.add(nID);
        }

        Gdx.app.log("AoC", "lTakeProvinceOfCivID().size(): " + lTakeProvinceOfCivID.size());
        Gdx.app.log("AoC", "getCivsSize(): " + this.getCivsSize());
        List<List<Integer>> tempOwners = new ArrayList();
        List<Integer> tempCapitals = new ArrayList();

        int i;
        int j;
        for(i = 1; i < this.getCivsSize(); ++i) {
            tempOwners.add(new ArrayList());

            for(j = 0; j < this.getCiv(i).getNumOfProvinces(); ++j) {
                ((List)tempOwners.get(i - 1)).add(this.getCiv(i).getProvinceID(j));
            }

            tempCapitals.add(this.getCiv(i).getCapitalProvinceID());
        }

        for(i = 1; i < this.getCivsSize(); ++i) {
            for(j = 0; j < ((List)tempOwners.get((Integer)lTakeProvinceOfCivID.get(i - 1) - 1)).size(); ++j) {
                this.getProvince((Integer)((List)tempOwners.get((Integer)lTakeProvinceOfCivID.get(i - 1) - 1)).get(j)).setCivID(i, false);
            }
        }

        for(i = 1; i < this.getCivsSize(); ++i) {
            this.getCiv(i).setCapitalProvinceID((Integer)tempCapitals.get((Integer)lTakeProvinceOfCivID.get(i - 1) - 1));
        }

        tempOwners.clear();
        tempOwners = null;
        i = 1;

        while(i < this.getPlayersSize()) {
            this.removePlayer(i);
        }

        if (this.getPlayer(0).getCivID() < 0) {
            this.setActiveProvinceID(this.getActiveProvinceID());
        } else {
            this.setActiveProvinceID(this.getCiv(this.getPlayer(0).getCivID()).getCapitalProvinceID());
        }

        CFG.game.buildCivilizationsRegions();
        CFG.game.enableDrawCivlizationsRegions_Players();
        CFG.map.getMapCoordinates().centerToProvinceID(this.getActiveProvinceID());
        CFG.setActiveCivInfo(this.getProvince(this.getActiveProvinceID()).getCivID());
        CFG.updateActiveCivInfo_CreateNewGame();
    }

    protected final void randomCivilizationColor(int nCivID) {
        Random oR = new Random();
        CFG.game.getCiv(nCivID).setR(oR.nextInt(256));
        CFG.game.getCiv(nCivID).setG(oR.nextInt(256));
        CFG.game.getCiv(nCivID).setB(oR.nextInt(256));
    }

    protected final void disableDrawCivlizationsRegions_Players() {
        for(int i = 0; i < CFG.game.getPlayersSize(); ++i) {
            CFG.game.disableDrawCivilizationRegions(CFG.game.getPlayer(i).getCivID());
        }

        CFG.game.disableDrawCivilizationRegions(CFG.getActiveCivInfo());
    }

    protected final void enableDrawCivlizationsRegions_Players() {
        for(int i = 0; i < CFG.game.getPlayersSize(); ++i) {
            CFG.game.enableDrawCivilizationRegions(CFG.game.getPlayer(i).getCivID(), 0);
        }

    }

    protected final void enableDrawCivlizationsRegions_Player(int nID) {
        CFG.game.enableDrawCivilizationRegions(CFG.game.getPlayer(nID).getCivID(), 0);
    }

    protected final void enableDrawCivilizationRegions_ActiveProvince() {
        if (this.getActiveProvinceID() >= 0) {
            this.enableDrawCivilizationRegions(this.getProvince(this.getActiveProvinceID()).getCivID(), 0);
        }

    }

    protected final void enableDrawCivilizationRegions(int nCivID, int nRegionStyleID) {
        if (nCivID > 0) {
            this.addActiveCivRegion_CivID(nCivID, nRegionStyleID);

            for(int i = 0; i < this.getCiv(nCivID).getCivRegionsSize(); ++i) {
                for(int j = 0; j < this.getCiv(nCivID).getCivRegion(i).getProvincesSize(); ++j) {
                    for(int k = 0; k < this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvincesSize(); ++k) {
                        if (this.getCiv(nCivID).getCivRegion(i).getProvince(j) < this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)) {
                            if (this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getProvinceBordersLandByLand(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getIsCivilizationBorder()) {
                                ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(nCivID))).getRegionStyleID(i))).updatePB(this.getCiv(nCivID).getCivRegion(i).getProvince(j), this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k));
                            }
                        } else if (this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getProvinceBordersLandByLand(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getIsCivilizationBorder()) {
                            ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(nCivID))).getRegionStyleID(i))).updatePB(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k), this.getCiv(nCivID).getCivRegion(i).getProvince(j));
                        }
                    }
                }
            }

        }
    }

    protected final void enableDrawCivilizationRegions_FogOfWar(int nCivID, int nRegionStyleID) {
        if (nCivID > 0) {
            this.addActiveCivRegion_CivID(nCivID, nRegionStyleID);

            for(int i = 0; i < this.getCiv(nCivID).getCivRegionsSize(); ++i) {
                for(int j = 0; j < this.getCiv(nCivID).getCivRegion(i).getProvincesSize(); ++j) {
                    for(int k = 0; k < this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvincesSize(); ++k) {
                        if (CFG.getMetProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)) && CFG.getMetProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k))) {
                            if (this.getCiv(nCivID).getCivRegion(i).getProvince(j) < this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)) {
                                if (this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getProvinceBordersLandByLand(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getIsCivilizationBorder()) {
                                    ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(nCivID))).getRegionStyleID(i))).updatePB(this.getCiv(nCivID).getCivRegion(i).getProvince(j), this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k));
                                }
                            } else if (this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getProvinceBordersLandByLand(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getIsCivilizationBorder()) {
                                ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(nCivID))).getRegionStyleID(i))).updatePB(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k), this.getCiv(nCivID).getCivRegion(i).getProvince(j));
                            }
                        } else if (CFG.getMetProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)) && this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getCivID() == nCivID || CFG.getMetProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)) && this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivID() == nCivID) {
                            if (this.getCiv(nCivID).getCivRegion(i).getProvince(j) < this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)) {
                                if (this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getProvinceBordersLandByLand(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getIsCivilizationBorder()) {
                                    ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(nCivID))).getRegionStyleID(i))).updatePB(this.getCiv(nCivID).getCivRegion(i).getProvince(j), this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k));
                                }
                            } else if (this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getProvinceBordersLandByLand(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getIsCivilizationBorder()) {
                                ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(nCivID))).getRegionStyleID(i))).updatePB(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k), this.getCiv(nCivID).getCivRegion(i).getProvince(j));
                            }
                        }
                    }
                }
            }

        }
    }

    protected final void disableDrawCivilizationRegions_ActiveProvince() {
        if (this.getActiveProvinceID() >= 0) {
            this.disableDrawCivilizationRegions(this.getProvince(this.getActiveProvinceID()).getCivID());
        }

    }

    protected final void disableDrawCivilizationRegions_Active() {
        while(true) {
            try {
                if (this.lActive_CivRegion.size() > 0) {
                    this.disableDrawCivilizationRegions(((Civilization_Region_Active)this.lActive_CivRegion.get(0)).getCivID());
                    continue;
                }
            } catch (StackOverflowError var2) {
                StackOverflowError e = var2;
                this.lActive_CivRegion.clear();
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            }

            return;
        }
    }

    protected final void disableDrawCivilizationRegions(int nCivID) {
        if (nCivID > 0) {
            try {
                this.removeActiveCivRegion_CivID(nCivID);

                for(int i = 0; i < this.getCiv(nCivID).getCivRegionsSize(); ++i) {
                    for(int j = 0; j < this.getCiv(nCivID).getCivRegion(i).getProvincesSize(); ++j) {
                        for(int k = 0; k < this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvincesSize(); ++k) {
                            if (this.getCiv(nCivID).getCivRegion(i).getProvince(j) < this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)) {
                                if (this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getProvinceBordersLandByLand(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getIsCivilizationBorder()) {
                                    if (!this.isActiveCivRegion_CivID(this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivID(), this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivRegionID())) {
                                        this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getProvinceBordersLandByLand(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).updateDrawProvinceBorder(this.getCiv(nCivID).getCivRegion(i).getProvince(j));
                                    } else {
                                        ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivID()))).getRegionStyleID(this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivRegionID()))).updatePB(this.getCiv(nCivID).getCivRegion(i).getProvince(j), this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k));
                                    }
                                }
                            } else if (this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getProvinceBordersLandByLand(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getIsCivilizationBorder()) {
                                if (!this.isActiveCivRegion_CivID(this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivID(), this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivRegionID())) {
                                    this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getProvinceBordersLandByLand(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).updateDrawProvinceBorder(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k));
                                } else {
                                    ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivID()))).getRegionStyleID(this.getProvince(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k)).getCivRegionID()))).updatePB(this.getProvince(this.getCiv(nCivID).getCivRegion(i).getProvince(j)).getNeighboringProvinces(k), this.getCiv(nCivID).getCivRegion(i).getProvince(j));
                                }
                            }
                        }
                    }
                }
            } catch (IndexOutOfBoundsException var5) {
                IndexOutOfBoundsException ex = var5;
                if (CFG.LOGS) {
                    CFG.exceptionStack(ex);
                }
            }

        }
    }

    private final void addActiveCivRegion_CivID(int nCivID, int nCivRegionStyle) {
        int i;
        for(i = this.lActive_CivRegion.size() - 1; i >= 0; --i) {
            if (nCivID == ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getCivID()) {
                if (((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getActiveRegionsSize() == this.getCiv(nCivID).getCivRegionsSize()) {
                    return;
                }

                this.lActive_CivRegion.remove(i);
                break;
            }
        }

        for(i = 0; i < this.getCiv(nCivID).getCivRegionsSize(); ++i) {
            this.addActiveCivRegion_RegionID(nCivID, i, nCivRegionStyle);
        }

    }

    private final void addActiveCivRegion_RegionID(int nCivID, int nRegionID, int nCivRegionStyle) {
        for(int i = this.lActive_CivRegion.size() - 1; i >= 0; --i) {
            if (nCivID == ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getCivID()) {
                if (((Civilization_Region_Active)this.lActive_CivRegion.get(i)).isActive_RegionID(nRegionID)) {
                    return;
                }

                ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).addRegion(nRegionID, nCivRegionStyle);
                return;
            }
        }

        this.lActive_CivRegion.add(new Civilization_Region_Active(nCivID, nRegionID, nCivRegionStyle));
    }

    private final void removeActiveCivRegion_CivID(int nCivID) {
        for(int i = this.lActive_CivRegion.size() - 1; i >= 0; --i) {
            if (nCivID == ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getCivID()) {
                this.lActive_CivRegion.remove(i);
                return;
            }
        }

    }

    private final void removeActiveCivRegion_RegionID(int nCivID, int nRegionID) {
        for(int i = this.lActive_CivRegion.size() - 1; i >= 0; --i) {
            if (nCivID == ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getCivID()) {
                if (((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getActiveRegionsSize() == 1) {
                    this.lActive_CivRegion.remove(i);
                }

                ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).removeRegion(nRegionID);
                return;
            }
        }

    }

    private final boolean isActiveCivRegion_CivID(int nCivID, int nRegionID) {
        for(int i = this.lActive_CivRegion.size() - 1; i >= 0; --i) {
            if (nCivID == ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getCivID()) {
                return ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).isActive_RegionID(nRegionID);
            }
        }

        return false;
    }

    protected final int getCivRegionID(int nCivID) {
        for(int i = this.lActive_CivRegion.size() - 1; i >= 0; --i) {
            if (nCivID == ((Civilization_Region_Active)this.lActive_CivRegion.get(i)).getCivID()) {
                return i;
            }
        }

        return -1;
    }

    protected final void createScenarioClearCivilizations() {
        this.disposeCivilizations();
        this.lCivs.clear();
        this.lCivs.add(this.getNeutralCivilization());
        this.getCiv(0).setCivID(0);

        for(int i = 0; i < this.iProvincesSize; ++i) {
            this.getProvince(i).setCivID_LoadScenario(0);
            this.getProvince(i).setFromCivID(-1);
            this.getProvince(i).setIsCapital(false);
            this.getProvince(i).setWasteland(-1);

            int j;
            for(j = this.getProvince(i).getCivsSize() - 1; j > 0; --j) {
                this.getProvince(i).removeCiv(j);
            }

            CFG.holyRomanEmpire_Manager.initHolyRomanEmpire();
            this.getProvince(i).updateArmy(0);
            this.getProvince(i).setLevelOfFort(0);
            this.getProvince(i).setLevelOfWatchTower(0);
            this.getProvince(i).setLevelOfFarm(0);
            this.getProvince(i).setLevelOfWorkshop(0);
            this.getProvince(i).setLevelOfSupply(0);
            this.getProvince(i).setLevelOfLibrary(0);
            this.getProvince(i).setLevelOfArmoury(0);
            if (this.getProvince(i).getLevelOfPort() > 0) {
                this.getProvince(i).setLevelOfPort(0);
            }

            for(j = 0; j < this.getProvince(i).getProvinceBordersLandByLandSize(); ++j) {
                if (((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).getIsCivilizationBorder()) {
                    ((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).setIsCivilizationBorder(false, i);
                    ((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).updateDrawProvinceBorder(i);
                }
            }
        }

        this.iCivsSize = this.lCivs.size();
    }

    protected final boolean isCivTagAvailable(String nCivTag) {
        for(int i = 0; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCivTag().equals(nCivTag)) {
                return false;
            }
        }

        return true;
    }

    protected final void updateCivilizationIdeology(int nCivID, String nCivTag) {
        if (!nCivTag.equals("ran")) {
            for(int i = 0; i < this.getCivsSize(); ++i) {
                if (this.getCiv(i).getCivTag().equals(nCivTag)) {
                    return;
                }
            }

            try {
                Gdx.app.log("AoC", "updateCivilizationIdeology: " + nCivTag);
                FileHandle file;
                Civilization_GameData3 tempCiv;

                try {
                    file = Gdx.files.internal("game/civilizations/" + nCivTag);
                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                } catch (GdxRuntimeException var11) {
                    try {
                        file = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(nCivTag));
                        tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                        int tempIdeologyID = CFG.ideologiesManager.getIdeologyID(nCivTag);
                        Color tempColor = CFG.getColorMixed(new Color((float)tempCiv.getR() / 255.0F, (float)tempCiv.getG() / 255.0F, (float)tempCiv.getB() / 255.0F, 0.775F), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().b, 0.225F));
                        tempCiv.setR((int)(tempColor.r * 255.0F));
                        tempCiv.setG((int)(tempColor.g * 255.0F));
                        tempCiv.setB((int)(tempColor.b * 255.0F));
                    } catch (GdxRuntimeException var10) {
                        try {
                            if (CFG.isAndroid()) {
                                try {
                                    file = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nCivTag) + "/" + CFG.ideologiesManager.getRealTag(nCivTag));
                                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                                } catch (GdxRuntimeException var8) {
                                    file = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nCivTag) + "/" + CFG.ideologiesManager.getRealTag(nCivTag));
                                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                                }
                            } else {
                                file = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nCivTag) + "/" + CFG.ideologiesManager.getRealTag(nCivTag));
                                tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                            }
                        } catch (GdxRuntimeException var9) {
                            file = Gdx.files.internal("game/civilizations/ran");
                            tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                        }
                    }
                }

                this.getCiv(nCivID).updateCivilizationIdeology(nCivTag, tempCiv.getR(), tempCiv.getG(), tempCiv.getB());
                if (CFG.palletManager.getActivePalletID() > 0) {
                    CFG.palletManager.loadCivilizationPalletColor(CFG.palletManager.getActivePalletID(), this.getCivsSize() - 1);
                }
            } catch (ClassNotFoundException var12) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(var12);
                }
            } catch (IOException var13) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(var13);
                }
            }

        }
    }

    protected final int releaseAVasssal(String nTag, List<Integer> nVassalProvinces, int nCapitalProvinceID, int nVassalOfCivID, boolean canChangeTypeOfGoverment_AI) {
        try {
            int tempArmy0;
            for(tempArmy0 = nVassalProvinces.size() - 1; tempArmy0 >= 0; --tempArmy0) {
                if (CFG.game.getProvince((Integer)nVassalProvinces.get(tempArmy0)).getIsCapital()) {
                    nVassalProvinces.remove(tempArmy0);
                }
            }

            for(tempArmy0 = nVassalProvinces.size() - 1; tempArmy0 >= 0; --tempArmy0) {
                if (CFG.game.getProvince((Integer)nVassalProvinces.get(tempArmy0)).getCivID() != nVassalOfCivID || CFG.game.getProvince((Integer)nVassalProvinces.get(tempArmy0)).isOccupied()) {
                    nVassalProvinces.remove(tempArmy0);
                }
            }

            if (nVassalProvinces.size() == 0) {
                return -1;
            }

            tempArmy0 = 0;
            int nCivID = -1;
            int nCivID_TRUE_Ideology_CivID = -1;

            int i;
            for(i = 1; i < this.getCivsSize(); ++i) {
                if (this.getCiv(i).getCivTag().equals(nTag)) {
                    nCivID_TRUE_Ideology_CivID = i;
                    break;
                }
            }

            String tempRealTag;
            if (canChangeTypeOfGoverment_AI) {
                tempRealTag = CFG.ideologiesManager.getRealTag(nTag) + CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nVassalOfCivID).getIdeologyID()).getExtraTag();
                if (CFG.game.isCivTagAvailable(tempRealTag)) {
                    nTag = tempRealTag;
                }
            }

            if (!CFG.game.getCiv(nVassalOfCivID).getControlledByPlayer() && CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nVassalOfCivID).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) {
                i = CFG.ideologiesManager.getIdeologyID(nTag);
                if (CFG.ideologiesManager.getIdeology(i).CAN_BECOME_CIVILIZED < 0) {
                    return -1;
                }
            }

            if (nCapitalProvinceID >= 0) {
                tempArmy0 = CFG.game.getProvince(nCapitalProvinceID).getArmy(0);
            } else {
                for(i = 1; i < this.getCivsSize(); ++i) {
                    if (this.getCiv(i).getCivTag().equals(nTag)) {
                        nCivID = i;
                        break;
                    }
                }

                if (nCivID >= 0 && CFG.game.getCiv(nCivID).getCapitalProvinceID() >= 0) {
                    for(i = nVassalProvinces.size() - 1; i >= 0; --i) {
                        if ((Integer)nVassalProvinces.get(i) == CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                            nCapitalProvinceID = CFG.game.getCiv(nCivID).getCapitalProvinceID();
                            break;
                        }
                    }
                }

                if (nCapitalProvinceID < 0) {
                    if (nCivID_TRUE_Ideology_CivID >= 0 && CFG.game.getCiv(nCivID_TRUE_Ideology_CivID).getCapitalProvinceID() >= 0) {
                        for(i = nVassalProvinces.size() - 1; i >= 0; --i) {
                            if ((Integer)nVassalProvinces.get(i) == CFG.game.getCiv(nCivID_TRUE_Ideology_CivID).getCapitalProvinceID()) {
                                nCapitalProvinceID = CFG.game.getCiv(nCivID_TRUE_Ideology_CivID).getCapitalProvinceID();
                                break;
                            }
                        }
                    }

                    if (nCapitalProvinceID < 0) {
                        for(i = nVassalProvinces.size() - 1; i >= 0; --i) {
                            if (CFG.game.getProvince((Integer)nVassalProvinces.get(i)).getCore().getHaveACore(nCivID_TRUE_Ideology_CivID)) {
                                if (nCapitalProvinceID < 0) {
                                    nCapitalProvinceID = (Integer)nVassalProvinces.get(i);
                                } else if (CFG.oR.nextInt(100) < 33) {
                                    nCapitalProvinceID = (Integer)nVassalProvinces.get(i);
                                }
                            }
                        }
                    }

                    if (nCapitalProvinceID < 0) {
                        i = 0;

                        for(i = nVassalProvinces.size() - 1; i >= 0; --i) {
                            if (CFG.game.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getPopulation() > CFG.game.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getPopulation()) {
                                i = i;
                            }
                        }

                        nCapitalProvinceID = (Integer)nVassalProvinces.get(i);
                    }
                }
            }

            if (this.createScenarioAddCivilization(nTag, nCapitalProvinceID, false, true, true)) {
                for(i = 0; i < CFG.game.getPlayersSize(); ++i) {
                    CFG.game.getPlayer(i).addMetCivilization(true);
                }
            }

            if (nCivID < 0) {
                nCivID = this.getCivsSize() - 1;

                for(i = 1; i < this.getCivsSize(); ++i) {
                    if (this.getCiv(i).getCivTag().equals(nTag)) {
                        nCivID = i;
                        break;
                    }
                }
            }

            CFG.game.getCiv(nCivID).setPuppetOfCivID(nVassalOfCivID);
            CFG.game.getCiv(nCivID).setVassalLiberityDesire(0.0F);
            CFG.game.getCiv(nCivID).setMoney(92L);
            tempRealTag = CFG.ideologiesManager.getRealTag(nTag);

            int randPop;
            for(i = 0; i < nVassalProvinces.size(); ++i) {
                int tArmyCivID = this.getProvince((Integer)nVassalProvinces.get(i)).getCivID();
                randPop = this.getProvince((Integer)nVassalProvinces.get(i)).getArmy(0);
                int tArmyOwner = this.getProvince((Integer)nVassalProvinces.get(i)).getArmyCivID(nVassalOfCivID);
                this.getProvince((Integer)nVassalProvinces.get(i)).updateArmy(0);
                this.getProvince((Integer)nVassalProvinces.get(i)).setTrueOwnerOfProvince(nCivID);
                this.getProvince((Integer)nVassalProvinces.get(i)).setCivID(nCivID, false);
                this.getProvince((Integer)nVassalProvinces.get(i)).updateArmy(tArmyCivID, randPop);
                this.getProvince((Integer)nVassalProvinces.get(i)).updateArmy(nVassalOfCivID, tArmyOwner);
                this.getProvince((Integer)nVassalProvinces.get(i)).setRevolutionaryRisk(this.getProvince((Integer)nVassalProvinces.get(i)).getRevolutionaryRisk() * 0.185F);
                this.getProvince((Integer)nVassalProvinces.get(i)).iIncome_Taxation = 1.0F;
                this.getProvince((Integer)nVassalProvinces.get(i)).iIncome_Production = 1.0F;
                this.getProvince((Integer)nVassalProvinces.get(i)).iAdministrationCost = 0.0F;
                this.getProvince((Integer)nVassalProvinces.get(i)).saveProvinceData.iNumOfTurnsWithBalanceOnMinus = 0;

                for(int j = this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getNationalitiesSize() - 1; j >= 0; --j) {
                    if (CFG.ideologiesManager.getRealTag(CFG.game.getCiv(this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getCivID(j)).getCivTag()).equals(tempRealTag)) {
                        this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(nCivID, this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getPopulationID(j));
                        this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getCivID(j), 0);
                    } else {
                        randPop = (int) ((float) this.getProvince((Integer) nVassalProvinces.get(i)).getPopulationData().getPopulationOfCivID(this.getProvince((Integer) nVassalProvinces.get(i)).getPopulationData().getCivID(j)) * (0.05F + (float) CFG.oR.nextInt(20) / 100.0F));
                        if (randPop > 0) {
                            this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getCivID(j), this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getPopulationOfCivID(this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getCivID(j)) - randPop);
                            this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().setPopulationOfCivID(nCivID, this.getProvince((Integer)nVassalProvinces.get(i)).getPopulationData().getPopulationOfCivID(nCivID) + randPop);
                        }
                    }
                }
            }

            for(i = this.getProvince(nCapitalProvinceID).getPopulationData().getNationalitiesSize() - 1; i >= 0; --i) {
                if (this.getProvince(nCapitalProvinceID).getPopulationData().getCivID(i) != nCivID) {
                    randPop = (int)((float)this.getProvince(nCapitalProvinceID).getPopulationData().getPopulationOfCivID(this.getProvince(nCapitalProvinceID).getPopulationData().getCivID(i)) * (0.225F + (float)CFG.oR.nextInt(32) / 100.0F));
                    if (randPop > 0) {
                        this.getProvince(nCapitalProvinceID).getPopulationData().setPopulationOfCivID(this.getProvince(nCapitalProvinceID).getPopulationData().getCivID(i), this.getProvince(nCapitalProvinceID).getPopulationData().getPopulationOfCivID(this.getProvince(nCapitalProvinceID).getPopulationData().getCivID(i)) - randPop);
                        this.getProvince(nCapitalProvinceID).getPopulationData().setPopulationOfCivID(nCivID, this.getProvince(nCapitalProvinceID).getPopulationData().getPopulationOfCivID(nCivID) + randPop);
                    }
                }
            }

            CFG.game.getProvince(nCapitalProvinceID).updateArmy(25);
            CFG.game.getProvince(nCapitalProvinceID).updateArmy(nVassalOfCivID, tempArmy0);
            CFG.game.getCiv(nCivID).setTechnologyLevel(CFG.game.getCiv(nVassalOfCivID).getTechnologyLevel() * (0.72F + (float)CFG.oR.nextInt(22) / 100.0F));
            CFG.game.getProvince(nCapitalProvinceID).getCore().addNewCore(nCivID, Game_Calendar.TURN_ID);
            this.getCiv(nCivID).buildNumOfUnits();
            CFG.gameAction.updateCivsHappiness(nCivID);
            CFG.gameAction.updateCivsMovementPoints(nCivID);
            CFG.gameAction.updateCivsDiplomacyPoints(nCivID);
            CFG.gameAction.buildRank_Score(nCivID);
            CFG.gameAction.buildRank_Score(nVassalOfCivID);
            CFG.gameAction.buildRank_Positions();
            i = CFG.game.getActiveProvinceID();
            CFG.game.setActiveProvinceID(-1);
            CFG.game.setActiveProvinceID(i);
            CFG.game.buildCivilizationRegions(nCivID);
            CFG.game.buildCivilizationRegions(nVassalOfCivID);
            CFG.game.setCivRelation_OfCivB(nVassalOfCivID, nCivID, Math.min(CFG.game.getCivRelation_OfCivB(nVassalOfCivID, nCivID) + 65.0F, 65.0F));
            CFG.game.setCivRelation_OfCivB(nCivID, nVassalOfCivID, Math.min(CFG.game.getCivRelation_OfCivB(nCivID, nVassalOfCivID) + 65.0F, 65.0F));
            CFG.historyManager.addHistoryLog(new HistoryLog_IsVassal(nVassalOfCivID, nCivID));
            return nCivID;
        } catch (IndexOutOfBoundsException var16) {
            CFG.exceptionStack(var16);
        } catch (NullPointerException var17) {
            NullPointerException ex = var17;
            CFG.exceptionStack(ex);
        }

        return -1;
    }

    protected final boolean createScenarioAddCivilization(String nCivTag, int nProvinceID, boolean rebuildCores) {
        return this.createScenarioAddCivilization(nCivTag, nProvinceID, rebuildCores, true, false);
    }

    protected final boolean createScenarioAddCivilization(String nCivTag, int nProvinceID, boolean rebuildCores, boolean addCore, boolean isInGame) {
        if (!nCivTag.equals("ran")) {
            for(int i = 0; i < this.getCivsSize(); ++i) {
                if (this.getCiv(i).getCivTag().equals(nCivTag)) {
                    if (this.getCiv(i).getCapitalProvinceID() >= 0) {
                        this.getProvince(this.getCiv(i).getCapitalProvinceID()).setIsCapital(false);
                    }

                    this.getCiv(i).setCapitalProvinceID(nProvinceID);
                    if (this.getCiv(i).getCapitalProvinceID() >= 0) {
                        this.getProvince(this.getCiv(i).getCapitalProvinceID()).setIsCapital(true);
                    }

                    return false;
                }
            }
        }

        try {
            FileHandle file;
            Civilization_GameData3 tempCiv;

            try {
                file = Gdx.files.internal("game/civilizations/" + nCivTag);
                tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
            } catch (GdxRuntimeException var18) {
                try {
                    file = Gdx.files.internal("game/civilizations/" + CFG.ideologiesManager.getRealTag(nCivTag));
                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                } catch (GdxRuntimeException var17) {
                    try {
                        if (CFG.isAndroid()) {
                            try {
                                try {
                                    file = Gdx.files.local("game/civilizations_editor/" + nCivTag + "/" + nCivTag);
                                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                                } catch (GdxRuntimeException var14) {
                                    file = Gdx.files.internal("game/civilizations_editor/" + nCivTag + "/" + nCivTag);
                                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                                }
                            } catch (GdxRuntimeException var15) {
                                try {
                                    file = Gdx.files.local("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nCivTag) + "/" + CFG.ideologiesManager.getRealTag(nCivTag));
                                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                                } catch (GdxRuntimeException var13) {
                                    file = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nCivTag) + "/" + CFG.ideologiesManager.getRealTag(nCivTag));
                                    tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                                }
                            }
                        } else {
                            try {
                                file = Gdx.files.internal("game/civilizations_editor/" + nCivTag + "/" + nCivTag);
                                tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                            } catch (GdxRuntimeException var12) {
                                file = Gdx.files.internal("game/civilizations_editor/" + CFG.ideologiesManager.getRealTag(nCivTag) + "/" + CFG.ideologiesManager.getRealTag(nCivTag));
                                tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                            }
                        }
                    } catch (GdxRuntimeException var16) {
                        file = Gdx.files.internal("game/civilizations/ran");
                        tempCiv = (Civilization_GameData3)CFG.deserialize(file.readBytes());
                    }
                }
            }

            int tempIdeologyID = CFG.ideologiesManager.getIdeologyID(nCivTag);
            Color tempColor = CFG.getColorMixed(new Color((float)tempCiv.getR() / 255.0F, (float)tempCiv.getG() / 255.0F, (float)tempCiv.getB() / 255.0F, 0.775F), new Color(CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().r, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().g, CFG.ideologiesManager.getIdeology(tempIdeologyID).getColor().b, 0.225F));
            tempCiv.setR((int)(tempColor.r * 255.0F));
            tempCiv.setG((int)(tempColor.g * 255.0F));
            tempCiv.setB((int)(tempColor.b * 255.0F));
            this.lCivs.add(new Civilization(nCivTag, tempCiv.getR(), tempCiv.getG(), tempCiv.getB(), nProvinceID, this.iCivsSize));
            this.iCivsSize = this.lCivs.size();
            this.getCiv(this.iCivsSize - 1).setCivID(this.iCivsSize - 1);
            if (this.getCiv(this.iCivsSize - 1).getCapitalProvinceID() >= 0) {
                this.getProvince(this.getCiv(this.iCivsSize - 1).getCapitalProvinceID()).setTrueOwnerOfProvince(this.iCivsSize - 1);
                this.getProvince(this.getCiv(this.iCivsSize - 1).getCapitalProvinceID()).setCivID(this.iCivsSize - 1, false, isInGame);
                this.getProvince(this.getCiv(this.iCivsSize - 1).getCapitalProvinceID()).updateArmy(this.getGameScenarios().getScenario_StartingArmyInCapitals());
            }

            this.getCiv(this.iCivsSize - 1).setMoney(-999999L);
            CFG.addCreateScenario_TechnologyLevelsByContinents_Civ();
            CFG.game.getCiv(this.getCivsSize() - 1).buildDiplomacy(true);

            int i;
            for(i = 0; i < this.getCivsSize(); ++i) {
                CFG.game.getCiv(i).updateDiplomacy_AfterAddingCivilization();
            }

            if (CFG.palletManager.getActivePalletID() > 0) {
                CFG.palletManager.loadCivilizationPalletColor(CFG.palletManager.getActivePalletID(), this.getCivsSize() - 1);
            }

            for(i = 0; i < CFG.game.getPlayersSize(); ++i) {
                CFG.game.getPlayer(i).addMetCivilization(false);
            }
        } catch (ClassNotFoundException var19) {
            CFG.exceptionStack(var19);
        } catch (IOException var20) {
            CFG.exceptionStack(var20);
        } catch (GdxRuntimeException var21) {
            CFG.exceptionStack(var21);
        } catch (NullPointerException var22) {
            CFG.exceptionStack(var22);
        }

        if (nProvinceID >= 0) {
            if (rebuildCores) {
                this.getProvince(nProvinceID).buildProvinceCore();
                CFG.province_Cores_GameData.clearCoresData(nProvinceID);
            } else if (addCore) {
                this.getProvince(nProvinceID).getCore().addNewCore(this.iCivsSize - 1, Game_Calendar.TURN_ID);
            }
        }

        return true;
    }

    protected final void createScenarioRemoveCivilization(int nRemoveCivID) {
        if (nRemoveCivID != 0) {
            this.getCiv(nRemoveCivID).getFlag().getTexture().dispose();
            if (this.getCiv(nRemoveCivID).getCapitalProvinceID() >= 0) {
                this.getProvince(this.getCiv(nRemoveCivID).getCapitalProvinceID()).setIsCapital(false);
            }

            CFG.removeCreateScenario_TechnologyLevelsByContinents_Civ(nRemoveCivID - 1);
            if (((Civilization)this.lCivs.get(nRemoveCivID)).getAllianceID() > 0) {
                this.getAlliance(((Civilization)this.lCivs.get(nRemoveCivID)).getAllianceID()).removeCivilization(nRemoveCivID);
                ((Civilization)this.lCivs.get(nRemoveCivID)).setAllianceID(0);
                this.checkAlliances();
            }

            int i;
            for(i = 1; i < this.getAlliancesSize(); ++i) {
                this.getAlliance(i).updateCivsIDs_AfterRemoveCiv(nRemoveCivID);
            }

            for(i = 1; i < this.getCivsSize(); ++i) {
                CFG.game.getCiv(i).updateDiplomacy_AfterRemoveCivilization_Relations(nRemoveCivID - 1);
            }

            for(i = 1; i < nRemoveCivID; ++i) {
                CFG.game.getCiv(i).updateDiplomacy_AfterRemoveCivilization(nRemoveCivID - 1 - i);
            }

            int j;
            label167:
            for(i = 0; i < CFG.game.getProvincesSize(); ++i) {
                for(j = 1; j < CFG.game.getProvince(i).getCivsSize(); ++j) {
                    if (CFG.game.getProvince(i).getCivID(j) == nRemoveCivID) {
                        CFG.game.getProvince(i).updateArmy(CFG.game.getProvince(i).getCivID(j), 0);
                    } else if (CFG.game.getProvince(i).getCivID(j) > nRemoveCivID) {
                        List<Integer> tempCivs = new ArrayList();
                        List<Integer> tempArmies = new ArrayList();

                        int k;
                        for(k = 1; k < CFG.game.getProvince(i).getCivsSize(); ++k) {
                            if (CFG.game.getProvince(i).getCivID(k) != nRemoveCivID) {
                                tempCivs.add(CFG.game.getProvince(i).getCivID(k));
                                tempArmies.add(CFG.game.getProvince(i).getArmy(k));
                            }
                        }

                        for(k = 0; k < tempCivs.size(); ++k) {
                            CFG.game.getProvince(i).updateArmy((Integer)tempCivs.get(k), 0);
                            if ((Integer)tempCivs.get(k) > nRemoveCivID) {
                                tempCivs.set(k, (Integer)tempCivs.get(k) - 1);
                            }
                        }

                        k = 0;

                        while(true) {
                            if (k >= tempCivs.size()) {
                                continue label167;
                            }

                            CFG.game.getProvince(i).updateArmy((Integer)tempCivs.get(k), (Integer)tempArmies.get(k));
                            ++k;
                        }
                    }
                }
            }

            CFG.holyRomanEmpire_Manager.getHRE().updateHRE_AfterRemoveCivilization(nRemoveCivID);
            this.lCivs.remove(nRemoveCivID);
            this.iCivsSize = this.lCivs.size();

            for(i = 1; i < this.iCivsSize; ++i) {
                if (this.getCiv(i).getCivID() != this.getCiv(i).getPuppetOfCivID()) {
                    if (this.getCiv(i).getPuppetOfCivID() > nRemoveCivID) {
                        this.getCiv(i).setPuppetOfCivID(this.getCiv(i).getPuppetOfCivID() - 1);
                    } else if (this.getCiv(i).getPuppetOfCivID() == nRemoveCivID) {
                        this.getCiv(i).setPuppetOfCivID(this.getCiv(i).getCivID());
                    }
                }

                if (this.getCiv(i).getCivID() == this.getCiv(i).getPuppetOfCivID()) {
                    this.getCiv(i).setPuppetOfCivID(i);
                }

                this.getCiv(i).setCivID_Just(i);
            }

            CFG.eventsManager.updateEventsAferRemoveCiv(nRemoveCivID);

            for(i = 0; i < this.iProvincesSize; ++i) {
                if (this.getProvince(i).getCivID() > nRemoveCivID) {
                    this.getProvince(i).setCivID_Just(this.getProvince(i).getCivID() - 1);
                    if (this.getProvince(i).getCore() != null) {
                        for(j = 0; j < this.getProvince(i).getCore().getCivsSize(); ++j) {
                            if (this.getProvince(i).getCore().getCivID(j) > nRemoveCivID) {
                                this.getProvince(i).getCore().setCivID_Editor(j, this.getProvince(i).getCore().getCivID(j) - 1);
                            } else if (this.getProvince(i).getCore().getCivID(j) == nRemoveCivID) {
                                this.getProvince(i).getCore().removeCore(nRemoveCivID);
                                --j;
                            }
                        }
                    }
                } else if (this.getProvince(i).getCivID() == nRemoveCivID) {
                    this.getProvince(i).setCivID_Just(0);
                    this.getProvince(i).resetCore();
                    this.getProvince(i).updateProvinceBorder();
                } else if (this.getProvince(i).getCore() != null) {
                    for(j = 0; j < this.getProvince(i).getCore().getCivsSize(); ++j) {
                        if (this.getProvince(i).getCore().getCivID(j) > nRemoveCivID) {
                            this.getProvince(i).getCore().setCivID_Editor(j, this.getProvince(i).getCore().getCivID(j) - 1);
                        } else if (this.getProvince(i).getCore().getCivID(j) == nRemoveCivID) {
                            this.getProvince(i).getCore().removeCore(nRemoveCivID);
                            --j;
                        }
                    }
                }
            }

            CFG.province_Cores_GameData.updateAfterRemove(nRemoveCivID);

            for(i = CFG.lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS.size() - 1; i >= 0; --i) {
                if ((Integer)CFG.lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS.get(i) == nRemoveCivID) {
                    CFG.lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS.remove(i);
                } else if ((Integer)CFG.lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS.get(i) > nRemoveCivID) {
                    CFG.lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS.set(i, (Integer)CFG.lCREATE_SCENARIO_IS_PART_OF_CAMPAIGN_CIVSIDS.get(i) - 1);
                }
            }

        }
    }

    protected final Civilization getNeutralCivilization() {
        return new Civilization("neu", 251, 251, 221, -1, 0);
    }

    protected final void sortCivilizationsAZ() {
        this.lCivsSortedAZ.clear();
        List<Integer> lTempNames = new ArrayList();

        int toAddID;
        for(toAddID = 1; toAddID < this.getCivsSize(); ++toAddID) {
            lTempNames.add(toAddID);
        }

        while(lTempNames.size() > 0) {
            toAddID = 0;

            for(int i = lTempNames.size() - 1; i > 0; --i) {
                if (CFG.compareAlphabetic_TwoString(this.getCiv((Integer)lTempNames.get(toAddID)).getCivName(), this.getCiv((Integer)lTempNames.get(i)).getCivName())) {
                    toAddID = i;
                }
            }

            this.lCivsSortedAZ.add(lTempNames.get(toAddID));
            lTempNames.remove(toAddID);
        }

    }

    protected final int getSortedCivsSize() {
        return this.lCivsSortedAZ.size();
    }

    protected final int getSortedCivsAZ(int i) {
        return (Integer)this.lCivsSortedAZ.get(i);
    }

    protected final void checkArmies() {
        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (this.getProvince(i).getWasteland() < 0 && !this.getProvince(i).getSeaProvince()) {
                if (this.getProvince(i).getCivID() == 0) {
                    if (this.getProvince(i).getCivsSize() > 1) {
                        try {
                            while(this.getProvince(i).getCivsSize() > 1) {
                                this.getProvince(i).updateArmy(this.getProvince(i).getCivID(1), 0);
                            }
                        } catch (StackOverflowError var3) {
                            if (CFG.LOGS) {
                                CFG.exceptionStack(var3);
                            }
                        } catch (IndexOutOfBoundsException var4) {
                            if (CFG.LOGS) {
                                CFG.exceptionStack(var4);
                            }
                        }
                    }
                } else {
                    for(int j = 1; j < this.getProvince(i).getCivsSize(); ++j) {
                        if (!this.getSelectedProvinces().canAddArmy(this.getProvince(i).getCivID(j), i)) {
                            this.getProvince(i).updateArmy(this.getProvince(i).getCivID(j), 0);
                            --j;
                        } else if (this.getProvince(i).getCivID(j) == this.getProvince(i).getCivID()) {
                            this.getProvince(i).updateArmy(this.getProvince(i).getArmy(j));
                            this.getProvince(i).removeArmy_ID(j);
                            --j;
                        }
                    }
                }
            }
        }

    }

    protected final void loadCities() {
        for(int i = 0; i < CFG.game.getProvincesSize(); ++i) {
            CFG.game.getProvince(i).clearCities();
        }

        this.lCities = this.gameCities.loadCities();

        try {
            FileHandle tempFileT = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations");
            String tempT = tempFileT.readString();
            String[] tagsSPLITED = tempT.split(";");

            for(int i = 0; i < tagsSPLITED.length; ++i) {
                FileHandle fileData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + tagsSPLITED[i]);

                try {
                    City tempC = (City)CFG.deserialize(fileData.readBytes());
                    tempC.setCityLevel(CFG.getEditorCityLevel(tempC.getCityLevel()));
                    this.lCities.add(tempC);
                } catch (ClassNotFoundException var7) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(var7);
                    }
                } catch (IOException var8) {
                    IOException e = var8;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(e);
                    }
                }
            }
        } catch (GdxRuntimeException var9) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var9);
            }
        }

        this.buildCitiesProvinceID();
    }

    protected final void buildCitiesProvinceID() {
        for(int i = this.lCities.size() - 1; i >= 0; --i) {
            for(int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (this.getProvince(j).getMinX() <= ((City)this.lCities.get(i)).getPosX() * CFG.map.getMapBG().getMapScale() && this.getProvince(j).getMaxX() >= ((City)this.lCities.get(i)).getPosX() * CFG.map.getMapBG().getMapScale() && this.getProvince(j).getMinY() <= ((City)this.lCities.get(i)).getPosY() * CFG.map.getMapBG().getMapScale() && this.getProvince(j).getMaxY() >= ((City)this.lCities.get(i)).getPosY() * CFG.map.getMapBG().getMapScale() && this.pathContains(j, ((City)this.lCities.get(i)).getPosX() * CFG.map.getMapBG().getMapScale(), ((City)this.lCities.get(i)).getPosY() * CFG.map.getMapBG().getMapScale())) {
                    this.getProvince(j).addCity((City)this.lCities.get(i));
                    break;
                }
            }
        }

        this.lCities.clear();
        this.lCities = null;
    }

    protected final void loadMountains() {
        this.lMountains = this.gameMountains.loadMountains();
        this.buildMountainsProvinceID();
        this.loadWonders();
    }

    protected final void buildMountainsProvinceID() {
        int i = 0;

        for(int iSize = this.lMountains.size(); i < iSize; ++i) {
            for(int j = 0; j < CFG.game.getProvincesSize(); ++j) {
                if (this.getProvince(j).getMinX() <= ((Mountain)this.lMountains.get(i)).getPosX() * CFG.map.getMapBG().getMapScale() && this.getProvince(j).getMaxX() >= ((Mountain)this.lMountains.get(i)).getPosX() * CFG.map.getMapBG().getMapScale() && this.getProvince(j).getMinY() <= ((Mountain)this.lMountains.get(i)).getPosY() * CFG.map.getMapBG().getMapScale() && this.getProvince(j).getMaxY() >= ((Mountain)this.lMountains.get(i)).getPosY() * CFG.map.getMapBG().getMapScale() && this.pathContains(j, ((Mountain)this.lMountains.get(i)).getPosX() * CFG.map.getMapBG().getMapScale(), ((Mountain)this.lMountains.get(i)).getPosY() * CFG.map.getMapBG().getMapScale())) {
                    this.getProvince(j).addMountain((Mountain)this.lMountains.get(i));
                    break;
                }
            }
        }

        this.lMountains.clear();
        this.lMountains = null;
    }

    protected final void loadWonders() {
        this.wondersManager.lWonders = this.gameWonders.loadWonders();
        this.wondersManager.buildWondersProvinceID();
    }

    protected final void addPlayer(int nCivID) {
        this.lPlayers.add(new Player(nCivID));
        this.iPlayersSize = this.lPlayers.size();
    }

    protected final void addPlayer() {
        if (this.getPlayersSize() < this.getGameScenarios().getNumOfCivs(this.getScenarioID())) {
            Random oR = new Random();
            int tempResult = oR.nextInt(this.gameScenarios.getNumOfCivs(this.scenarioID)) + 1;

            try {
                if (this.getCiv(tempResult).getNumOfProvinces() == 0) {
                    this.addPlayer();
                    return;
                }
            } catch (IndexOutOfBoundsException var4) {
                IndexOutOfBoundsException ex = var4;
                if (CFG.LOGS) {
                    CFG.exceptionStack(ex);
                }
            }

            for(int i = 0; i < this.iPlayersSize; ++i) {
                if (this.getPlayer(i).getCivID() == tempResult) {
                    this.addPlayer();
                    return;
                }
            }

            this.lPlayers.add(new Player(tempResult));
            this.iPlayersSize = this.lPlayers.size();
            CFG.menuManager.rebuildCivilizations_Info_Players();
        }
    }

    protected final void removePlayer(int i) {
        try {
            if (i == 0 && this.getPlayersSize() == 1) {
                return;
            }

            this.getPlayer(i).disposePlayersFlag();
            if (((Player)this.lPlayers.get(i)).getCivID() > 0) {
                CFG.game.getCiv(((Player)this.lPlayers.get(i)).getCivID()).setControlledByPlayer(false);
            }

            this.lPlayers.remove(i);
            this.iPlayersSize = this.lPlayers.size();
            if (CFG.menuManager.getInCreateNewGame()) {
                CFG.menuManager.rebuildCivilizations_Info_Players();
            }
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } catch (NullPointerException var4) {
        }

    }

    protected final void checkPlayersCivilizations() {
        for(int i = 0; i < this.getPlayersSize(); ++i) {
            if (this.getPlayer(i).getCivID() > 0 && this.getCiv(this.getPlayer(i).getCivID()).getNumOfProvinces() == 0) {
                this.randomPlayerCivilizations(i);
            }
        }

    }

    protected final void update() {
        if (CFG.menuManager.getInGameView() && RTS.isEnabled() && !RTS.PAUSE) {
            RTS.updateTime();
            CFG.setRender_3(true);
        }

        if (this.getActiveProvinceID() >= 0 && (this.getProvince(this.getActiveProvinceID()).getDrawProvince() || this.checkHighlightedProvince() || this.lCurrentRegroupArmyLine.size() > 0)) {
            this.activeProvince_Animation_Data.update();
            this.highlightedProvince_Animation_UpdateOffset.updateOffset();
        }

        try {
            if (this.currentMoveUnitsLine != null && (this.getProvince(this.currentMoveUnitsLine.getFromProvinceID()).getDrawProvince() || this.getProvince(this.currentMoveUnitsLine.getToProvinceID()).getDrawProvince()) || this.iHighlightedProvincesSize > 0 || this.lCurrentRegroupArmyLine.size() > 0 || this.drawMoveUnitsArmy_UpdateAnimation || this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsSize() > 0 || this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 || this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrateSize() > 0 || CFG.gameAction.getCurrentMoveunits() != null || this.iMoveUnits_JustDraw_AnotherArmiesSize > 0) {
                this.updatePath();
            }
        } catch (IndexOutOfBoundsException var2) {
            IndexOutOfBoundsException e = var2;
            if (CFG.LOGS) {
                CFG.exceptionStack(e);
            }
        }

    }

    private final boolean checkHighlightedProvince() {
        for(int i = 0; i < this.iHighlightedProvincesSize; ++i) {
            if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawProvince()) {
                return true;
            }
        }

        return false;
    }

    protected final void updateProvincesInView() {
        if (this.updateProvincesInView) {
            this.updateProvincesInView = false;

            int i;
            for(i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                this.getProvince(this.getProvinceInViewID(i)).setDrawProvince(false);
            }

            for(i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; ++i) {
                this.getProvince(this.getSeaProvinceInViewID(i)).setDrawProvince(false);
            }

            for(i = 0; i < CFG.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; ++i) {
                this.getProvince(this.getWastelandProvinceInViewID(i)).setDrawProvince(false);
            }

            CFG.NUM_OF_PROVINCES_IN_VIEW = 0;
            CFG.NUM_OF_SEA_PROVINCES_IN_VIEW = 0;
            CFG.NUM_OF_WASTELAND_PROVINCES_IN_VIEW = 0;
            this.lProvincesInView.clear();
            this.lSeaProvincesInView.clear();
            this.lWastelandProvincesInView.clear();

            for(i = 0; i < this.iRegionsSize; ++i) {
                if (this.inViewY(((Region)this.lRegions.get(i)).getMinY(), ((Region)this.lRegions.get(i)).getMaxY())) {
                    if (!this.inViewX(((Region)this.lRegions.get(i)).getMinX(), ((Region)this.lRegions.get(i)).getMaxX()) && !this.inViewX2(((Region)this.lRegions.get(i)).getMinX(), ((Region)this.lRegions.get(i)).getMaxX())) {
                        if (((Region)this.lRegions.get(i)).getBelowZero() && this.inViewXBelowZero(((Region)this.lRegions.get(i)).getMinX(), ((Region)this.lRegions.get(i)).getMaxX())) {
                            this.updateDrawRegionProvinces(i);
                        }
                    } else {
                        this.updateDrawRegionProvinces(i);
                    }
                }
            }

            CFG.NUM_OF_PROVINCES_IN_VIEW = this.lProvincesInView.size();
            CFG.NUM_OF_SEA_PROVINCES_IN_VIEW = this.lSeaProvincesInView.size();
            CFG.NUM_OF_WASTELAND_PROVINCES_IN_VIEW = this.lWastelandProvincesInView.size();
        }
    }

    protected final void clearProvincesInView() {
        for(int i = 0; i < this.getProvincesSize(); ++i) {
            this.getProvince(i).setDrawProvince(false);
        }

        CFG.NUM_OF_PROVINCES_IN_VIEW = 0;
        CFG.NUM_OF_SEA_PROVINCES_IN_VIEW = 0;
        CFG.NUM_OF_WASTELAND_PROVINCES_IN_VIEW = 0;
        this.lProvincesInView.clear();
        this.lSeaProvincesInView.clear();
        this.lWastelandProvincesInView.clear();
    }

    private final void updateDrawRegionProvinces(int iID) {
        int i;
        if (this.inViewY_WholeRegion(((Region)this.lRegions.get(iID)).getMinY(), ((Region)this.lRegions.get(iID)).getMaxY())) {
            if (this.inViewX_WholeRegion(((Region)this.lRegions.get(iID)).getMinX(), ((Region)this.lRegions.get(iID)).getMaxX())) {
                for(i = 0; i < ((Region)this.lRegions.get(iID)).getProvincesSize(); ++i) {
                    this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).setTranslateProvincePosX(CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX() + CFG.map.getMapCoordinates().getPosX());
                    this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).setDrawProvince(true);
                    if (this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).getWasteland() >= 0) {
                        this.lWastelandProvincesInView.add(((Region)this.lRegions.get(iID)).getProvince(i));
                    } else if (this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).getSeaProvince()) {
                        this.lSeaProvincesInView.add(((Region)this.lRegions.get(iID)).getProvince(i));
                    } else {
                        this.lProvincesInView.add(((Region)this.lRegions.get(iID)).getProvince(i));
                    }
                }

                return;
            }

            if (this.inViewX_WholeRegion2(((Region)this.lRegions.get(iID)).getMinX(), ((Region)this.lRegions.get(iID)).getMaxX())) {
                for(i = 0; i < ((Region)this.lRegions.get(iID)).getProvincesSize(); ++i) {
                    this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).setTranslateProvincePosX(CFG.map.getMapCoordinates().getPosX());
                    this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).setDrawProvince(true);
                    if (this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).getWasteland() >= 0) {
                        this.lWastelandProvincesInView.add(((Region)this.lRegions.get(iID)).getProvince(i));
                    } else if (this.getProvince(((Region)this.lRegions.get(iID)).getProvince(i)).getSeaProvince()) {
                        this.lSeaProvincesInView.add(((Region)this.lRegions.get(iID)).getProvince(i));
                    } else {
                        this.lProvincesInView.add(((Region)this.lRegions.get(iID)).getProvince(i));
                    }
                }

                return;
            }
        }

        for(i = 0; i < ((Region)this.lRegions.get(iID)).getProvincesSize(); ++i) {
            this.updateDrawProvince(((Region)this.lRegions.get(iID)).getProvince(i));
        }

    }

    protected final void updateDrawProvince(int nProvinceID) {
        if (this.inViewY(nProvinceID)) {
            if (this.inViewX(nProvinceID)) {
                this.getProvince(nProvinceID).setTranslateProvincePosX(CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX() + CFG.map.getMapCoordinates().getPosX());
                this.getProvince(nProvinceID).setDrawProvince(true);
                if (this.getProvince(nProvinceID).getWasteland() >= 0) {
                    this.lWastelandProvincesInView.add(nProvinceID);
                } else if (this.getProvince(nProvinceID).getSeaProvince()) {
                    this.lSeaProvincesInView.add(nProvinceID);
                } else {
                    this.lProvincesInView.add(nProvinceID);
                }
            } else if (this.inViewX2(nProvinceID)) {
                this.getProvince(nProvinceID).setTranslateProvincePosX(CFG.map.getMapCoordinates().getPosX());
                this.getProvince(nProvinceID).setDrawProvince(true);
                if (this.getProvince(nProvinceID).getWasteland() >= 0) {
                    this.lWastelandProvincesInView.add(nProvinceID);
                } else if (this.getProvince(nProvinceID).getSeaProvince()) {
                    this.lSeaProvincesInView.add(nProvinceID);
                } else {
                    this.lProvincesInView.add(nProvinceID);
                }
            } else if (this.getProvince(nProvinceID).getBelowZero()) {
                if (this.inViewXBelowZero(nProvinceID)) {
                    this.getProvince(nProvinceID).setTranslateProvincePosX(CFG.map.getMapBG().getWidth() + CFG.map.getMapCoordinates().getPosX());
                    this.getProvince(nProvinceID).setDrawProvince(true);
                    if (this.getProvince(nProvinceID).getWasteland() >= 0) {
                        this.lWastelandProvincesInView.add(nProvinceID);
                    } else if (this.getProvince(nProvinceID).getSeaProvince()) {
                        this.lSeaProvincesInView.add(nProvinceID);
                    } else {
                        this.lProvincesInView.add(nProvinceID);
                    }
                } else {
                    this.getProvince(nProvinceID).setTranslateProvincePosX(CFG.map.getMapCoordinates().getPosX());
                    this.getProvince(nProvinceID).setDrawProvince(false);
                }
            } else {
                this.getProvince(nProvinceID).setTranslateProvincePosX(CFG.map.getMapCoordinates().getPosX());
                this.getProvince(nProvinceID).setDrawProvince(false);
            }
        } else {
            this.getProvince(nProvinceID).setTranslateProvincePosX(CFG.map.getMapCoordinates().getPosX());
            this.getProvince(nProvinceID).setDrawProvince(false);
        }

    }

    protected final void drawActiveProvince(SpriteBatch oSB) {
        if (this.iActiveProvince >= 0 && this.getProvince(this.iActiveProvince).getDrawProvince()) {
            if (CFG.chooseProvinceMode) {
                oSB.setColor(new Color(CFG.getColorStep(255, 55, this.activeProvince_Animation_Data.getColorStepID(), 30), CFG.getColorStep(255, 55, this.activeProvince_Animation_Data.getColorStepID(), 30), CFG.getColorStep(255, 55, this.activeProvince_Animation_Data.getColorStepID(), 30), this.getProvince(this.iActiveProvince).getSeaProvince() ? (float)(this.activeProvince_Animation_Data.getAlpha() + 35) / 255.0F / 3.0F : (float)(this.activeProvince_Animation_Data.getAlpha() + 35) / 255.0F * (this.fDashedLine_Percentage_HighlitedProvinceBorder / 100.0F)));
                this.getProvince(this.iActiveProvince).drawProvince_ActiveProvince(oSB);
            } else {
                if (this.getProvince(this.iActiveProvince).getSeaProvince()) {
                    oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (float)this.activeProvince_Animation_Data.getAlpha() / 2.0F / 255.0F));
                } else {
                    oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (float)this.activeProvince_Animation_Data.getAlpha() / 255.0F));
                }

                this.getProvince(this.iActiveProvince).drawProvince_ActiveProvince(oSB);
            }
        }

        try {
            if (MenuManager.iHoveredProvinceID >= 0 && this.iActiveProvince != MenuManager.iHoveredProvinceID && this.getProvince(MenuManager.iHoveredProvinceID).getDrawProvince()) {
                oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.getProvince(MenuManager.iHoveredProvinceID).getSeaProvince() ? 0.02F : 0.05F));
                this.getProvince(MenuManager.iHoveredProvinceID).drawProvince_ActiveProvince(oSB);
            }
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void drawActiveProvince_HoverJust_WithoutDrawingActiveProvince(SpriteBatch oSB) {
        try {
            if (MenuManager.iHoveredProvinceID >= 0) {
                oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.getProvince(MenuManager.iHoveredProvinceID).getSeaProvince() ? 0.02F : 0.05F));
                this.getProvince(MenuManager.iHoveredProvinceID).drawProvince_ActiveProvince(oSB);
            }
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void drawActiveProvinceFlag(SpriteBatch oSB) {
        if (this.iActiveProvince >= 0 && this.getProvince(this.iActiveProvince).getDrawProvince()) {
            if (this.getProvince(this.iActiveProvince).getCivID() > 0) {
                oSB.setColor(Color.WHITE);
                this.getProvince(this.iActiveProvince).drawProvinceFlag(oSB);
            } else {
                this.drawActiveProvince(oSB);
            }
        }

    }

    protected final void drawHighlightProvince(SpriteBatch oSB) {
        int i = 0;

        for(int iSize = this.iHighlightedProvincesSize; i < iSize; ++i) {
            if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawProvince()) {
                this.highlightedProvince_AnimationData.updateColor(oSB, (Integer)this.lHighlightedProvinces.get(i));
                this.getProvince((Integer)this.lHighlightedProvinces.get(i)).drawProvince_ActiveProvince(oSB);
            }
        }

    }

    protected final void drawActiveProvinceBorder(SpriteBatch oSB) {
        try {
            for(int i = this.drawProvinceBorder_LandBySeaIDs.size() - 1; i >= 0; --i) {
                if (this.getProvince(((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).iProvinceID).getDrawProvince()) {
                    ((Province_Border)this.getProvince(((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).iProvinceID).getProvinceBordersLandBySea().get(((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).withProvinceID)).drawProvince_Border.draw(oSB, this.getProvince(((DrawProvinceBorder_LandBySeaIDs)this.drawProvinceBorder_LandBySeaIDs.get(i)).iProvinceID).getTranslateProvincePosX());
                }
            }
        } catch (IndexOutOfBoundsException var3) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var3);
            }
        } catch (NullPointerException var4) {
            NullPointerException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void updateHighlitghtProvinceBorder(SpriteBatch oSB) {
        if (this.highlightedProvinceBorder_Update) {
            if (this.highlightedProvinceBorder_BackAnimation) {
                this.fDashedLine_Percentage_HighlitedProvinceBorder -= (float)(System.currentTimeMillis() - this.lDashedLineTime_Percentage_HighlitedProvinceBorder) / 350.0F * 100.0F;
                if (this.fDashedLine_Percentage_HighlitedProvinceBorder <= 0.0F) {
                    this.disableHighlightedProvinces();
                    this.lHighlightedProvinces.clear();
                    this.iHighlightedProvincesSize = 0;
                    this.highlightedProvinceBorder_Update = false;
                    CFG.gameAction.updateInGame_ProvinceInfo();
                    return;
                }

                this.lDashedLineTime_Percentage_HighlitedProvinceBorder = System.currentTimeMillis();
                CFG.setRender_3(true);
            } else {
                this.fDashedLine_Percentage_HighlitedProvinceBorder += (float)(System.currentTimeMillis() - this.lDashedLineTime_Percentage_HighlitedProvinceBorder) / 750.0F * 95.0F;
                if (this.fDashedLine_Percentage_HighlitedProvinceBorder > 100.0F) {
                    this.fDashedLine_Percentage_HighlitedProvinceBorder = 100.0F;
                    this.enableHighlightedProvinces_Classic();
                    this.highlightedProvinceBorder_Update = false;
                    return;
                }

                this.lDashedLineTime_Percentage_HighlitedProvinceBorder = System.currentTimeMillis();
                CFG.setRender_3(true);
            }

        }
    }

    protected final void drawCivNameBG(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.civ_name_bg).getHeight(), nWidth - ImageManager.getImage(Images.civ_name_bg).getWidth(), nHeight - ImageManager.getImage(Images.civ_name_bg).getHeight());
        ImageManager.getImage(Images.civ_name_bg).draw(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(Images.civ_name_bg).getHeight(), nWidth - ImageManager.getImage(Images.civ_name_bg).getWidth(), false, true);
        ImageManager.getImage(Images.civ_name_bg).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.civ_name_bg).getWidth(), nPosY - ImageManager.getImage(Images.civ_name_bg).getHeight(), ImageManager.getImage(Images.civ_name_bg).getWidth(), nHeight - ImageManager.getImage(Images.civ_name_bg).getHeight(), true);
        ImageManager.getImage(Images.civ_name_bg).draw(oSB, nPosX + nWidth - ImageManager.getImage(Images.civ_name_bg).getWidth(), nPosY + nHeight - ImageManager.getImage(Images.civ_name_bg).getHeight(), true, true);
    }

    private final void drawCivFlagBG(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
        ImageManager.getImage(Images.civ_flag_bg).draw2(oSB, nPosX, nPosY - ImageManager.getImage(Images.civ_flag_bg).getHeight(), nWidth - ImageManager.getImage(Images.civ_flag_bg).getWidth(), nHeight - ImageManager.getImage(Images.civ_flag_bg).getHeight());
        ImageManager.getImage(Images.civ_flag_bg).draw(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(Images.civ_flag_bg).getHeight(), nWidth - ImageManager.getImage(Images.civ_flag_bg).getWidth(), false, true);
        ImageManager.getImage(Images.civ_flag_bg).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.civ_flag_bg).getWidth(), nPosY - ImageManager.getImage(Images.civ_flag_bg).getHeight(), ImageManager.getImage(Images.civ_flag_bg).getWidth(), nHeight - ImageManager.getImage(Images.civ_flag_bg).getHeight(), true);
        ImageManager.getImage(Images.civ_flag_bg).draw(oSB, nPosX + nWidth - ImageManager.getImage(Images.civ_flag_bg).getWidth(), nPosY + nHeight - ImageManager.getImage(Images.civ_flag_bg).getHeight(), true, true);
    }

    protected final void drawProvinceArmyBackground(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int ImageID) {
        ImageManager.getImage(ImageID).draw2(oSB, nPosX, nPosY - ImageManager.getImage(ImageID).getHeight(), nWidth - ImageManager.getImage(ImageID).getWidth(), nHeight);
        ImageManager.getImage(ImageID).draw2(oSB, nPosX + nWidth - ImageManager.getImage(ImageID).getWidth(), nPosY - ImageManager.getImage(ImageID).getHeight(), ImageManager.getImage(ImageID).getWidth(), nHeight, true, false);
    }

    protected final void drawProvinceArmyBackground_Capital(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int ImageID) {
        ImageManager.getImage(ImageID).draw2(oSB, nPosX, nPosY - ImageManager.getImage(ImageID).getHeight(), nWidth, nHeight - ImageManager.getImage(ImageID).getHeight(), true);
        ImageManager.getImage(ImageID).draw2(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(ImageID).getHeight() * 2, nWidth, ImageManager.getImage(ImageID).getHeight(), true, true);
    }

    protected final void drawProvincesInfo(SpriteBatch oSB, float nScale) {
        oSB.setColor(Color.WHITE);

        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawProvinceInfo(oSB, nScale);
        }

    }

    protected final void drawProvincesInfo_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        oSB.setColor(Color.WHITE);

        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (CFG.getMetProvince(this.getProvinceInViewID(i))) {
                this.getProvince(this.getProvinceInViewID(i)).drawProvinceInfo(oSB, nScale);
            }
        }

    }

    protected final void drawProvinces_Ports_Build(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getLevelOfPort() > 0) {
                this.getProvince(this.getProvinceInViewID(i)).drawProvincePort(oSB, nScale);
            }
        }

    }

    protected final void drawProvinces_Ports_Build_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceInViewID(i)) && this.getProvince(this.getProvinceInViewID(i)).getLevelOfPort() > 0) {
                this.getProvince(this.getProvinceInViewID(i)).drawProvincePort(oSB, nScale);
            }
        }

    }

    protected final void drawProvinces_Ports(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawProvincePort(oSB, nScale);
        }

    }

    protected final void drawProvincesArmy(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawArmy(oSB, nScale);
        }

        this.drawSeaProvinceArmy(oSB, nScale);
        this.drawMoveUnitsArmy(oSB, nScale);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvincesBuildings(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawBuildings(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvincesBuildings_FogOfWar(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceInViewID(i))) {
                this.getProvince(this.getProvinceInViewID(i)).drawBuildings(oSB, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawFlagAndCrown_Emperor(SpriteBatch oSB, float nScale) {
        try {
            if (this.getProvince(this.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getEmperor()).getCapitalProvinceID()).getDrawProvince()) {
                this.drawProvinceFlag_Capital(oSB, this.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getEmperor()).getCapitalProvinceID(), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
                oSB.setColor(Color.WHITE);
            }
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void drawFlagAndCrown_Emperor_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            if (CFG.getMetProvince(this.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getEmperor()).getCapitalProvinceID()) && this.getProvince(this.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getEmperor()).getCapitalProvinceID()).getDrawProvince()) {
                this.drawProvinceFlag_Capital(oSB, this.getCiv(CFG.holyRomanEmpire_Manager.getHRE().getEmperor()).getCapitalProvinceID(), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
                oSB.setColor(Color.WHITE);
            }
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void drawCapitalsArmy_FlagAndCrown(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                this.drawProvinceFlag_Capital(oSB, this.getProvinceInViewID(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawCapitalsArmy_FlagAndCrown_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && CFG.getMetProvince(this.getProvinceInViewID(i))) {
                    this.drawProvinceFlag_Capital(oSB, this.getProvinceInViewID(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
                }
            }
        } catch (NullPointerException var4) {
            NullPointerException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawAllianceMode_FlagAndCrown(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getAllianceID() > 0) {
                this.drawProvinceFlag_Capital(oSB, this.getProvinceInViewID(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawAllianceMode_FlagAndCrown_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getAllianceID() > 0 && CFG.getMetProvince(this.getProvinceInViewID(i))) {
                this.drawProvinceFlag_Capital(oSB, this.getProvinceInViewID(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawIcnomeMapMode_FlagAndCrown(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && (this.getProvince(this.getProvinceInViewID(i)).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                this.drawProvinceFlag_Capital(oSB, this.getProvinceInViewID(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvincesArmy_SetUpArmy(SpriteBatch oSB, float nScale) {
        int i;
        for(i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getSeaProvinceInViewID(i)).drawArmy_SetUpArmy_Sea(oSB, nScale);
        }

        for(i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawArmy_SetUpArmy(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawSeaProvinceArmy(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getSeaProvinceInViewID(i)).drawArmy(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_TechnologyLevels(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                this.getProvince(this.getProvinceInViewID(i)).drawTechnologyLevels(oSB, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_TechnologyLevels_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceInViewID(i))) {
                this.getProvince(this.getProvinceInViewID(i)).drawTechnologyLevels(oSB, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_Potential(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawPotential(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_Danger(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getDangerLevel() != 0) {
                this.getProvince(this.getProvinceInViewID(i)).drawDanger(oSB, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_Happiness(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                this.getProvince(this.getProvinceInViewID(i)).drawHappiness(oSB, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_StartingMoney(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                this.getProvince(this.getProvinceInViewID(i)).drawStartingMoney(oSB, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_GrowthRate(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawGrowthRate(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_ArmyPosition(SpriteBatch oSB, float nScale) {
        int i;
        for(i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawArmyPosition(oSB, nScale);
        }

        for(i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getSeaProvinceInViewID(i)).drawArmyPositionSea(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_Army_PeaceTreaty(SpriteBatch oSB, float nScale) {
        try {
            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (((PeaceTreaty_DrawData)CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceInViewID(i))).isToTake) {
                    this.drawProvinceArmyWithFlag_ProvinceValue(oSB, (int)((float)(this.getProvince(this.getProvinceInViewID(i)).getCenterX() + this.getProvince(this.getProvinceInViewID(i)).getShiftX() + this.getProvince(this.getProvinceInViewID(i)).getTranslateProvincePosX()) * nScale), (int)((float)(this.getProvince(this.getProvinceInViewID(i)).getCenterY() + this.getProvince(this.getProvinceInViewID(i)).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale), ((PeaceTreaty_DrawData)CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceInViewID(i))).iCivID, ((PeaceTreaty_DrawData)CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceInViewID(i))).iProvinceValue, this.getProvince(this.getProvinceInViewID(i)).getArmyWidth(0), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                } else if (CFG.game.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                    this.drawProvinceFlag_Capital(oSB, this.getProvinceInViewID(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
                }
            }
        } catch (IndexOutOfBoundsException var4) {
        } catch (NullPointerException var5) {
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_Army_PeaceTreaty_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (CFG.getMetProvince(CFG.game.getProvinceInViewID(i))) {
                    if (((PeaceTreaty_DrawData)CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceInViewID(i))).isToTake) {
                        this.drawProvinceArmyWithFlag_ProvinceValue(oSB, (int)((float)(this.getProvince(this.getProvinceInViewID(i)).getCenterX() + this.getProvince(this.getProvinceInViewID(i)).getShiftX() + this.getProvince(this.getProvinceInViewID(i)).getTranslateProvincePosX()) * nScale), (int)((float)(this.getProvince(this.getProvinceInViewID(i)).getCenterY() + this.getProvince(this.getProvinceInViewID(i)).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale), ((PeaceTreaty_DrawData)CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceInViewID(i))).iCivID, ((PeaceTreaty_DrawData)CFG.peaceTreatyData.drawProvinceOwners.get(this.getProvinceInViewID(i))).iProvinceValue, this.getProvince(this.getProvinceInViewID(i)).getArmyWidth(0), CFG.COLOR_TEXT_NUM_OF_PROVINCES);
                    } else if (CFG.game.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                        this.drawProvinceFlag_Capital(oSB, this.getProvinceInViewID(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
                    }
                }
            }
        } catch (IndexOutOfBoundsException var4) {
        } catch (NullPointerException var5) {
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_ArmyPosition_Capitals(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                this.getProvince(this.getProvinceInViewID(i)).drawArmyPosition(oSB, nScale);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_SeaArmyBoxes(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getSeaProvinceInViewID(i)).drawArmy(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_SeaArmyBoxes_Edit(SpriteBatch oSB, float nScale) {
        this.getProvince(CFG.MANAGE_DIPLOMACY_ADD_NEW_PACT_CIV1).drawArmy(oSB, nScale);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_SeaProvincesLevels(SpriteBatch oSB, float nScale) {
        int i;
        for(i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawArmySeaProvincesLevels(oSB, nScale);
        }

        for(i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getSeaProvinceInViewID(i)).drawArmySeaProvincesLevels(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_OptimizationRegions(SpriteBatch oSB, float nScale) {
        int i;
        for(i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getProvinceInViewID(i)).drawArmyOptimizationRegions(oSB, nScale);
        }

        for(i = 0; i < CFG.NUM_OF_SEA_PROVINCES_IN_VIEW; ++i) {
            this.getProvince(this.getSeaProvinceInViewID(i)).drawArmyOptimizationRegions(oSB, nScale);
        }

        oSB.setColor(Color.WHITE);
    }

    protected final Point_XY updateSeaProvince_CenterArmyPostion(int i, float nScale) {
        Point_XY tempBegin;
        Point_XY tempEnd;

        for(int j = this.getProvince(i).getProvinceArmyBoxes().size() - 1; j >= 0; --j) {
            if (-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight() <= ((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosY() && (float)(-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight()) + (float)(CFG.GAME_HEIGHT - ImageManager.getImage(Images.top_left).getHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) / CFG.map.getMapScale().getCurrentScale() >= (float)((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosY()) {
                if ((float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosX() && -CFG.map.getMapCoordinates().getPosX() <= ((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosX()) {
                    tempBegin = new Point_XY(((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosX(), ((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosY());
                    tempEnd = new Point_XY(((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosX(), ((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosY());
                    if (((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosX() < -CFG.map.getMapCoordinates().getPosX()) {
                        tempBegin.setPosX(-CFG.map.getMapCoordinates().getPosX());
                    }

                    if (((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosY() < -CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight()) {
                        tempBegin.setPosY(-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight());
                    }

                    if ((float)((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosX() > (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale()) {
                        tempEnd.setPosX((int)((float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale()));
                    }

                    if ((float)((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosY() > (float)(-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight()) + (float)(CFG.GAME_HEIGHT - ImageManager.getImage(Images.top_left).getHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) / CFG.map.getMapScale().getCurrentScale()) {
                        tempEnd.setPosY((int)((float)(-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight()) + (float)(CFG.GAME_HEIGHT - ImageManager.getImage(Images.top_left).getHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) / CFG.map.getMapScale().getCurrentScale()));
                    }

                    return new Point_XY((int)(((float)(tempBegin.getPosX() + tempEnd.getPosX()) / 2.0F + (float)this.getProvince(i).getTranslateProvincePosX()) * nScale), (int)(((float)(tempBegin.getPosY() + tempEnd.getPosY()) / 2.0F + (float)CFG.map.getMapCoordinates().getPosY()) * nScale));
                }

                if ((float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)(((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosX() + CFG.map.getMapBG().getWidth()) && -CFG.map.getMapCoordinates().getPosX() <= ((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosX() + CFG.map.getMapBG().getWidth()) {
                    tempBegin = new Point_XY(((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosX() + CFG.map.getMapBG().getWidth(), ((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosY());
                    tempEnd = new Point_XY(((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosX() + CFG.map.getMapBG().getWidth(), ((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosY());
                    if (((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosX() + CFG.map.getMapBG().getWidth() < -CFG.map.getMapCoordinates().getPosX()) {
                        tempBegin.setPosX(-CFG.map.getMapCoordinates().getPosX());
                    }

                    if (((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getStartPosY() < -CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight()) {
                        tempBegin.setPosY(-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight());
                    }

                    if ((float)(((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosX() + CFG.map.getMapBG().getWidth()) > (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale()) {
                        tempEnd.setPosX((int)((float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale()));
                    }

                    if ((float)((Province_ArmyBox)this.getProvince(i).getProvinceArmyBoxes().get(j)).getEndPosY() > (float)(-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight()) + (float)(CFG.GAME_HEIGHT - ImageManager.getImage(Images.top_left).getHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) / CFG.map.getMapScale().getCurrentScale()) {
                        tempEnd.setPosY((int)((float)(-CFG.map.getMapCoordinates().getPosY() + ImageManager.getImage(Images.top_left).getHeight()) + (float)(CFG.GAME_HEIGHT - ImageManager.getImage(Images.top_left).getHeight() - CFG.BUTTON_HEIGHT - CFG.PADDING * 2) / CFG.map.getMapScale().getCurrentScale()));
                    }

                    return new Point_XY((int)(((float)(tempBegin.getPosX() + tempEnd.getPosX()) / 2.0F + (float)CFG.map.getMapCoordinates().getPosX()) * nScale), (int)(((float)(tempBegin.getPosY() + tempEnd.getPosY()) / 2.0F + (float)CFG.map.getMapCoordinates().getPosY()) * nScale));
                }
            }
        }

        return new Point_XY((int)((float)(this.getProvince(i).getCenterX() + this.getProvince(i).getShiftX() + this.getProvince(i).getTranslateProvincePosX()) * nScale), (int)((float)(this.getProvince(i).getCenterY() + this.getProvince(i).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale));
    }

    protected final void drawProvince_TechnologyLevels(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F * 27.0F / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F / 100.0F;
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
        CFG.drawArmyText(oSB, "" + (float)((int)(this.getCiv(this.getProvince(nProvinceID).getCivID()).getTechnologyLevel() * 100.0F)) / 100.0F, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
        oSB.setColor(Color.WHITE);
        tCenterX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
        tCenterY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT;
        this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().draw(oSB, tCenterX, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvince_Happiness(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F * 27.0F / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F / 100.0F;
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
        CFG.drawArmyText(oSB, "" + this.getCiv(this.getProvince(nProvinceID).getCivID()).getHappiness() + "%", tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
        oSB.setColor(Color.WHITE);
        tCenterX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
        tCenterY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT;
        this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().draw(oSB, tCenterX, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvince_StartingMoney(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F * 27.0F / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F / 100.0F;
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
        CFG.drawArmyText(oSB, "" + (this.getCiv(this.getProvince(nProvinceID).getCivID()).getMoney() == -999999L ? (long)CFG.game.getGameScenarios().getScenario_StartingMoney() : this.getCiv(this.getProvince(nProvinceID).getCivID()).getMoney()), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
        oSB.setColor(Color.WHITE);
        tCenterX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
        tCenterY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT;
        this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().draw(oSB, tCenterX, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvince_GrowthRate(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + (int)(this.getProvince(nProvinceID).getGrowthRate_Population() * 100.0F) + "%", tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvince_ArmyPosition(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nProvinceID, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvince_OptimizationRegions(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + CFG.game.getRegionID(nProvinceID), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvince_SeaProvincesLevels(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getLevelOfPort(), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvince_Potential(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F * 27.0F / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F / 100.0F;
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);

        try {
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getPotential() + "-" + this.getProvince(nProvinceID).getPotentialRegion(), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
        } catch (IndexOutOfBoundsException var12) {
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getPotential(), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
        }

        oSB.setColor(Color.WHITE);
        tCenterX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
        tCenterY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT;
        this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().draw(oSB, tCenterX, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvince_Danger(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F * 27.0F / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / 18.0F / 100.0F;
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getDangerLevel() + " - " + this.getProvince(nProvinceID).getDangerLevel_WithArmy(), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
        oSB.setColor(Color.WHITE);
        tCenterX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
        tCenterY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT;
        this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().draw(oSB, tCenterX, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX, tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)tFlagWidth) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinceID(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nProvinceID, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_Fort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        this.drawProvince_Fort(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_Fort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        this.drawProvince_Armoury(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Fort(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_Fort_NoArmy(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        this.drawProvince_Fort(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
    }

    protected final void drawProvinceArmy_Fort_NoArmy_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.fort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvince_Fort_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.fort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
    }

    protected final void drawProvinceArmy_Tower(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        this.drawProvince_Tower(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        this.drawProvince_Armoury(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_Tower_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        this.drawProvince_Armoury(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Tower(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_Tower_NoArmy(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        this.drawProvince_Tower(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
    }

    protected final void drawProvinceArmy_NoArmy_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        this.drawProvince_Armoury_Just(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
    }

    protected final void drawProvinceArmy_Tower_NoArmy_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.tower_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvince_Tower_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.tower_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
    }

    protected final void drawProvinceArmy_TowerFort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        this.drawProvince_TowerFort(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_TowerFort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tWidth = this.getProvince(nProvinceID).getArmyWidth(0) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
        this.drawProvince_Armoury(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_TowerFort(oSB, tCenterX - tWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        oSB.setColor(bgColor);
        this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(0), tCenterX - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, armyColor);
    }

    protected final void drawProvinceArmy_TowerFort_NoArmy(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        this.drawProvince_TowerFort_Just(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
    }

    protected final void drawProvinceArmy_TowerFort_NoArmy_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.towerfort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvince_TowerFort_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.towerfort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
    }

    protected final void drawProvinceFlag(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)Math.ceil((double)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F));
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (int)((float)CFG.CIV_FLAG_HEIGHT * fFlagScale) - CFG.CIV_FLAG_HEIGHT + 1 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), fFlagScale);
        }

    }

    protected final void drawProvinceArmyWithFlag(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        int nArmy0 = this.getProvince(nProvinceID).getArmy(0) > 0 ? 0 : 1;

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Fort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Fort(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Fort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
                this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.fort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
                this.drawProvince_Fort_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.fort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Tower(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Tower(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            } else {
                this.drawProvince_Armoury(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Tower_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
                this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.tower_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
                this.drawProvince_Tower_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.tower_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_TowerFort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_TowerFort(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_TowerFort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
                this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.towerfort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
                this.drawProvince_TowerFort_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.towerfort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        int nArmy0 = this.getProvince(nProvinceID).getArmy(0) > 0 ? 0 : 1;

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active_TowerFort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_TowerFort(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active_TowerFort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
                this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.towerfort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
                this.drawProvince_TowerFort_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.towerfort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active_Fort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Fort(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active_Fort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
                this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.fort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
                this.drawProvince_Fort_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.fort_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            } else {
                this.drawProvince_Armoury(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active_Tower(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Tower(oSB, tCenterX, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Active_Tower_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        byte nArmy0;
        if (this.getProvince(nProvinceID).getArmy(0) > 0) {
            nArmy0 = 0;
            this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
        } else {
            nArmy0 = 1;
            if (CFG.game.getProvince(nProvinceID).getCivsSize() > 1) {
                this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
                this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(1) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0));
            } else {
                this.drawProvince_Armoury_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.tower_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
                this.drawProvince_Tower_Just(oSB, tCenterX - (ImageManager.getImage(Images.armoury_ico).getWidth() + ImageManager.getImage(Images.tower_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT) / 2 + ImageManager.getImage(Images.armoury_ico).getWidth() + CFG.ARMY_BG_EXTRA_HEIGHT, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
            }
        }

        for(int j = nArmy0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tWidth + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - ImageManager.getImage(Images.flag_rect).getHeight() - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (j - nArmy0) - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1 - nArmy0) / 2 : 0), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceFlag_Capital(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_FlagCivID(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale, int nCivID) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvinceFlag_Capital_End_FlagCivID(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale, nCivID);
    }

    protected final void drawProvinceFlag_Capital_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_Fort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvince_Fort(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_Fort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Fort(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_Tower(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvince_Tower(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_Tower_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Tower(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_TowerFort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_TowerFort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvinceFlag_Capital_Begin(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT);
        this.drawProvinceFlag_Capital_End(oSB, nProvinceID, bgColor, armyColor, nScale, tCenterX, tCenterY, tFlagWidth, fFlagScale);
    }

    protected final void drawProvinceFlag_Capital_Begin(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale, int tCenterX, int tCenterY, int tFlagWidth, float fFlagScale) {
        tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + tFlagWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

    }

    protected final void drawProvinceFlag_Capital_End(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale, int tCenterX, int tCenterY, int tFlagWidth, float fFlagScale) {
        tCenterY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT;
        this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().draw(oSB, tCenterX - tFlagWidth / 2, tCenterY - this.getCiv(this.getProvince(nProvinceID).getCivID(0)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX - (int)Math.floor((double)((float)tFlagWidth / 2.0F)), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)((float)tFlagWidth / 2.0F)) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX - (int)Math.floor((double)((float)tFlagWidth / 2.0F)), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)((float)tFlagWidth / 2.0F)) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinceFlag_Capital_End_FlagCivID(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale, int tCenterX, int tCenterY, int tFlagWidth, float fFlagScale, int nCivID) {
        tCenterY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT;
        this.getCiv(nCivID).getFlag().draw(oSB, tCenterX - tFlagWidth / 2, tCenterY - this.getCiv(nCivID).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(bgColor);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX - (int)Math.floor((double)((float)tFlagWidth / 2.0F)), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)((float)tFlagWidth / 2.0F)) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX - (int)Math.floor((double)((float)tFlagWidth / 2.0F)), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
        ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCenterX + (int)Math.ceil((double)((float)tFlagWidth / 2.0F)) - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCenterY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
        oSB.setColor(Color.WHITE);
    }

    protected final int getDrawProvinceArmy_EndPosY(int nProvinceID, float nScale) {
        int nArmies = 0;

        for(int i = 0; i < this.getProvince(nProvinceID).getCivsSize(); ++i) {
            if (this.getProvince(nProvinceID).getArmy(i) > 0 || this.getProvince(nProvinceID).getIsCapital()) {
                ++nArmies;
            }
        }

        return (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale) - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * nArmies - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
    }

    protected final void drawProvinceArmyWithFlag_Capital(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_TowerFort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_TowerFort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_TowerFortArmoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Fort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Fort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Tower(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Tower_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (this.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(bgColor);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(bgColor);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active_TowerFort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active_TowerFort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_TowerFort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active_Fort(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active_Fort_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Fort(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active_Tower(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    protected final void drawProvinceArmyWithFlag_Capital_Active_Tower_Armoury(SpriteBatch oSB, int nProvinceID, Color bgColor, Color armyColor, Color bgColor2, Color armyColor2, float nScale) {
        int tCenterX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tCenterY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagWidth = (int)((float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)(CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        this.drawProvince_Armoury(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
        this.drawProvince_Tower(oSB, tCenterX - tFlagWidth - this.getProvince(nProvinceID).getArmyWidth(0) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
        if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
                this.drawProvince_Capital_Crown_HRE(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (this.getProvince(nProvinceID).getCivID() == this.getCiv(this.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            this.drawProvince_Capital_Crown(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown_Vassal(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(0) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        for(int j = 0; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2;
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            this.drawProvinceArmyBackground_Capital(oSB, -1 + tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), tWidth + 1, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_capital);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), j == CFG.activeCivilizationArmyID ? armyColor : armyColor2);
            oSB.setColor(Color.WHITE);
            int tCX = tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH;
            int tCY = tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0);
            this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().draw(oSB, tCX, tCY - this.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            oSB.setColor(j == CFG.activeCivilizationArmyID ? bgColor : bgColor2);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight());
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY - ImageManager.getImage(Images.army_capital_frame).getHeight(), ImageManager.getImage(Images.army_capital_frame).getWidth(), CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight(), true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX, tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), false, true);
            ImageManager.getImage(Images.army_capital_frame).draw2(oSB, tCX + tFlagWidth - ImageManager.getImage(Images.army_capital_frame).getWidth(), tCY + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - ImageManager.getImage(Images.army_capital_frame).getHeight() * 2, ImageManager.getImage(Images.army_capital_frame).getWidth(), ImageManager.getImage(Images.army_capital_frame).getHeight(), true, true);
            oSB.setColor(Color.WHITE);
        }

    }

    private final void drawProvince_Fort(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.fort_ico).draw(oSB, nPosX - ImageManager.getImage(Images.fort_ico).getWidth() / 2, nPosY - ImageManager.getImage(Images.fort_ico).getHeight() * 4 / 5);
    }

    private final void drawProvince_Fort_Just(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.fort_ico).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.fort_ico).getHeight() / 2);
    }

    private final void drawProvince_Tower(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.tower_ico).draw(oSB, nPosX - ImageManager.getImage(Images.tower_ico).getWidth() * 4 / 5, nPosY - ImageManager.getImage(Images.tower_ico).getHeight() * 4 / 5);
    }

    private final void drawProvince_Tower_Just(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.tower_ico).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.tower_ico).getHeight() / 2);
    }

    private final void drawProvince_TowerFort(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.towerfort_ico).draw(oSB, nPosX - ImageManager.getImage(Images.towerfort_ico).getWidth() / 2, nPosY - ImageManager.getImage(Images.towerfort_ico).getHeight() * 4 / 5);
    }

    private final void drawProvince_TowerFort_Just(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.towerfort_ico).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.towerfort_ico).getHeight() / 2);
    }

    private final void drawProvince_Armoury(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.armoury_ico).draw(oSB, nPosX - ImageManager.getImage(Images.armoury_ico).getWidth() * 3 / 4, nPosY - ImageManager.getImage(Images.armoury_ico).getHeight() / 2);
    }

    private final void drawProvince_Armoury_Just(SpriteBatch oSB, int nPosX, int nPosY) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.armoury_ico).draw(oSB, nPosX, nPosY - ImageManager.getImage(Images.armoury_ico).getHeight() / 2);
    }

    private final void drawProvince_Capital_Crown_HRE(SpriteBatch oSB, int nPosX, int nPosY, int nIdelogyID) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.hre_crown).draw(oSB, nPosX - ImageManager.getImage(Images.hre_crown).getWidth() / 2, nPosY - ImageManager.getImage(Images.hre_crown).getHeight() * 4 / 5);
    }

    private final void drawProvince_Capital_Crown_HRE_Vassal(SpriteBatch oSB, int nPosX, int nPosY, int nIdelogyID) {
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.hre_crown_x).draw(oSB, nPosX - ImageManager.getImage(Images.hre_crown_x).getWidth() / 2, nPosY - CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownImage().getHeight() * 4 / 5 - (ImageManager.getImage(Images.hre_crown_x).getHeight() - ImageManager.getImage(Images.hre_crown).getHeight()));
    }

    private final void drawProvince_Capital_Crown(SpriteBatch oSB, int nPosX, int nPosY, int nIdelogyID) {
        oSB.setColor(Color.WHITE);
        CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownImage().draw(oSB, nPosX - CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownImage().getWidth() / 2, nPosY - CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownImage().getHeight() * 4 / 5);
    }

    private final void drawProvince_Capital_Crown_Vassal(SpriteBatch oSB, int nPosX, int nPosY, int nIdelogyID) {
        oSB.setColor(Color.WHITE);
        CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownVassalImage().draw(oSB, nPosX - CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownVassalImage().getWidth() / 2, nPosY - CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownImage().getHeight() * 4 / 5 - (CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownVassalImage().getHeight() - CFG.ideologiesManager.getIdeology(nIdelogyID).getiCrownImage().getHeight()));
    }

    protected final void drawProvinceArmy_Sea(SpriteBatch oSB, int nProvinceID, Color armyColor, float nScale, int tCenterX, int tCenterY) {
        for(int j = 1; j < this.getProvince(nProvinceID).getCivsSize(); ++j) {
            int tWidth = this.getProvince(nProvinceID).getArmyWidth(j) + CFG.ARMY_BG_EXTRA_WIDTH * 2 + ImageManager.getImage(Images.army_sea).getWidth();
            oSB.setColor(Color.WHITE);
            ImageManager.getImage(Images.army_16_seabg).draw2(oSB, tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0) - ImageManager.getImage(Images.army_16_seabg).getHeight(), tWidth, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2);
            CFG.drawArmyText(oSB, "" + this.getProvince(nProvinceID).getArmy(j), tCenterX - this.getProvince(nProvinceID).getArmyWidth(j) / 2, tCenterY - CFG.ARMY_HEIGHT / 2 + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0), armyColor);
            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F));
            oSB.setShader(AoCGame.shaderAlpha);
            ImageManager.getImage(Images.army_sea).getTexture().bind(2);
            CFG.game.getCiv(this.getProvince(nProvinceID).getCivID(j)).getFlag().getTexture().bind(1);
            Gdx.gl.glActiveTexture(33984);
            ImageManager.getImage(Images.army_sea).draw(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(j) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, 1 + tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
            oSB.flush();
            ImageManager.getImage(Images.army_sea).getTexture().bind(2);
            ImageManager.getImage(Images.flag_rect).getTexture().bind(1);
            Gdx.gl.glActiveTexture(33984);
            ImageManager.getImage(Images.army_sea).draw(oSB, tCenterX + this.getProvince(nProvinceID).getArmyWidth(j) / 2 + CFG.ARMY_BG_EXTRA_WIDTH, 1 + tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT + (CFG.ARMY_BG_EXTRA_HEIGHT + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * j - (this.getProvince(nProvinceID).getCivsSize() > 1 ? (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) * (this.getProvince(nProvinceID).getCivsSize() - 1) / 2 : 0));
            oSB.setShader(AoCGame.defaultShader);
        }

    }

    protected final void drawCivilization_Flag(SpriteBatch oSB, int nProvinceID, int nImageID, float nScale) {
        int tPosX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tPosY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagW = (int)Math.ceil((double)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F));
        if (this.iActiveProvince == nProvinceID) {
            oSB.setColor(new Color(0.9843137F, 0.9843137F, 0.9843137F, 1.0F));
        } else {
            oSB.setColor(new Color(0.039215688F, 0.039215688F, 0.039215688F, 1.0F));
        }

        this.drawProvinceArmyBackground(oSB, tPosX - CFG.ARMY_BG_EXTRA_WIDTH - tFlagW / 2, tPosY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagW, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, nImageID);
        oSB.setColor(Color.WHITE);
        this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, tPosX - tFlagW / 2, tPosY - CFG.ARMY_HEIGHT / 2 + (int)((float)CFG.CIV_FLAG_HEIGHT * ((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F)) - CFG.CIV_FLAG_HEIGHT + 1, (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F);
    }

    protected final void drawProvinceArmyWithFlag(SpriteBatch oSB, int tCenterX, int tCenterY, int nCivID, int nArmy, int nArmyWidth) {
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        oSB.setColor(CFG.COLOR_ARMY_BG);
        this.drawProvinceArmyBackground(oSB, tCenterX - nArmyWidth / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nArmy, tCenterX - nArmyWidth / 2, tCenterY - CFG.ARMY_HEIGHT / 2, CFG.COLOR_TEXT_MODIFIER_NEUTRAL);
        oSB.setColor(Color.WHITE);
        this.getCiv(nCivID).getFlag().draw(oSB, tCenterX - nArmyWidth / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - this.getCiv(nCivID).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - nArmyWidth / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
    }

    protected final void drawProvinceArmyWithFlag_Plunder(SpriteBatch oSB, int tCenterX, int tCenterY, int nCivID, int nArmy, int nArmyWidth) {
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        float tPlunderScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.diplo_plunder).getHeight() / 100.0F;
        int tPlunderWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.diplo_plunder).getHeight() * (float)ImageManager.getImage(Images.diplo_plunder).getWidth() / 100.0F);
        oSB.setColor(CFG.COLOR_ARMY_BG);
        this.drawProvinceArmyBackground(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nArmy, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
        oSB.setColor(Color.WHITE);
        this.getCiv(nCivID).getFlag().draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - this.getCiv(nCivID).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.diplo_plunder).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 + nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.diplo_plunder).getHeight(), (int)((float)ImageManager.getImage(Images.diplo_plunder).getWidth() * tPlunderScale), CFG.ARMY_HEIGHT);
    }

    protected final void drawProvinceBuildings(SpriteBatch oSB, int tCenterX, int tCenterY, int nProvinceID) {
        lBuildingsImages.clear();
        if (CFG.game.getProvince(nProvinceID).getLevelOfFort() > 0) {
            lBuildingsImages.add(Images.b_fort);
        }

        if (CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() > 0) {
            lBuildingsImages.add(Images.b_tower);
        }

        if (CFG.game.getProvince(nProvinceID).getLevelOfPort() > 0) {
            lBuildingsImages.add(Images.b_port);
        }

        if (CFG.game.getProvince(nProvinceID).getLevelOfLibrary() > 0) {
            lBuildingsImages.add(Images.b_library);
        }

        if (CFG.game.getProvince(nProvinceID).getLevelOfFarm() > 0) {
            lBuildingsImages.add(Images.b_farm);
        }

        if (CFG.game.getProvince(nProvinceID).getLevelOfWorkshop() > 0) {
            lBuildingsImages.add(Images.b_workshop);
        }

        if (CFG.game.getProvince(nProvinceID).getLevelOfArmoury() > 0) {
            lBuildingsImages.add(Images.b_armoury);
        }

        if (CFG.game.getProvince(nProvinceID).getLevelOfSupply() > 0) {
            lBuildingsImages.add(Images.b_supply);
        }

        if (lBuildingsImages.size() > 0) {
            int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
            iBuildingsWidth = 0;

            int i;
            for(i = lBuildingsImages.size() - 1; i >= 0; --i) {
                iBuildingsWidth += (int)((float)(ImageManager.getImage((Integer)lBuildingsImages.get(i)).getWidth() * CFG.ARMY_HEIGHT) * 100.0F / (float)ImageManager.getImage((Integer)lBuildingsImages.get(i)).getHeight() / 100.0F) + CFG.PADDING;
            }

            iBuildingsWidth -= CFG.PADDING;
            oSB.setColor(new Color(CFG.COLOR_GRADIENT_DARK_BLUE.r, CFG.COLOR_GRADIENT_DARK_BLUE.g, CFG.COLOR_GRADIENT_DARK_BLUE.b, 0.8F));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, tCenterX - (iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH - CFG.PADDING * 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - ImageManager.getImage(Images.line_32_off1).getHeight() - 1, iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + CFG.PADDING * 4, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 + 2);
            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F));
            ImageManager.getImage(Images.line_32_off1).draw(oSB, tCenterX - (iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH - CFG.PADDING * 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - ImageManager.getImage(Images.line_32_off1).getHeight(), iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + CFG.PADDING * 4, 1);
            ImageManager.getImage(Images.line_32_off1).draw(oSB, tCenterX - (iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH - CFG.PADDING * 2, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT - ImageManager.getImage(Images.line_32_off1).getHeight() + CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2 - 1, iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + CFG.PADDING * 4, 1);
            oSB.setColor(Color.WHITE);
            i = lBuildingsImages.size() - 1;

            for(int tX = CFG.ARMY_BG_EXTRA_WIDTH; i >= 0; --i) {
                ImageManager.getImage((Integer)lBuildingsImages.get(i)).draw(oSB, tCenterX - (iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2) / 2 + tX, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage((Integer)lBuildingsImages.get(i)).getHeight(), (int)((float)(ImageManager.getImage((Integer)lBuildingsImages.get(i)).getWidth() * CFG.ARMY_HEIGHT) * 100.0F / (float)ImageManager.getImage((Integer)lBuildingsImages.get(i)).getHeight() / 100.0F), CFG.ARMY_HEIGHT);
                tX += (int)((float)(ImageManager.getImage((Integer)lBuildingsImages.get(i)).getWidth() * CFG.ARMY_HEIGHT) * 100.0F / (float)ImageManager.getImage((Integer)lBuildingsImages.get(i)).getHeight() / 100.0F) + CFG.PADDING;
            }

            this.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, tCenterX - (iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2) / 2 - tFlagWidth, tCenterY - CFG.ARMY_HEIGHT / 2 - this.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
            ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - (iBuildingsWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2) / 2 - tFlagWidth, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        }

    }

    protected final void drawProvinceArmyWithFlag_Attack(SpriteBatch oSB, int tCenterX, int tCenterY, int nCivID, int nArmy, int nArmyWidth) {
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        float tPlunderScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.diplo_rivals).getHeight() / 100.0F;
        int tPlunderWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.diplo_rivals).getHeight() * (float)ImageManager.getImage(Images.diplo_rivals).getWidth() / 100.0F);
        oSB.setColor(CFG.COLOR_ARMY_BG);
        this.drawProvinceArmyBackground(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nArmy, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
        oSB.setColor(Color.WHITE);
        this.getCiv(nCivID).getFlag().draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - this.getCiv(nCivID).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.diplo_rivals).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 + nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.diplo_rivals).getHeight(), (int)((float)ImageManager.getImage(Images.diplo_rivals).getWidth() * tPlunderScale), CFG.ARMY_HEIGHT);
    }

    protected final void drawProvinceArmyWithFlag_Migrate(SpriteBatch oSB, int tCenterX, int tCenterY, int nCivID, int nArmy, int nArmyWidth) {
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        float tPlunderScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.population).getHeight() / 100.0F;
        int tPlunderWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.population).getHeight() * (float)ImageManager.getImage(Images.population).getWidth() / 100.0F);
        oSB.setColor(CFG.COLOR_ARMY_BG);
        this.drawProvinceArmyBackground(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nArmy, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, CFG.COLOR_TEXT_POPULATION);
        oSB.setColor(Color.WHITE);
        this.getCiv(nCivID).getFlag().draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - this.getCiv(nCivID).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.population).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 + nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.population).getHeight(), (int)((float)ImageManager.getImage(Images.population).getWidth() * tPlunderScale), CFG.ARMY_HEIGHT);
    }

    protected final void drawProvinceArmyWithFlag_Recruit(SpriteBatch oSB, int tCenterX, int tCenterY, int nCivID, int nArmy, int nArmyWidth) {
        int tFlagWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F;
        float tPlunderScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.diplo_army).getHeight() / 100.0F;
        int tPlunderWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.diplo_army).getHeight() * (float)ImageManager.getImage(Images.diplo_army).getWidth() / 100.0F);
        oSB.setColor(CFG.COLOR_ARMY_BG);
        this.drawProvinceArmyBackground(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nArmy, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, CFG.COLOR_TEXT_MODIFIER_POSITIVE);
        oSB.setColor(Color.WHITE);
        this.getCiv(nCivID).getFlag().draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - this.getCiv(nCivID).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.diplo_army).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 + nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.diplo_army).getHeight(), (int)((float)ImageManager.getImage(Images.diplo_army).getWidth() * tPlunderScale), CFG.ARMY_HEIGHT);
    }
    protected final void drawProvinceArmyWithFlag_ProvinceValue(SpriteBatch oSB, int tCenterX, int tCenterY, int nCivID, int nArmy, int nArmyWidth, Color nColor) {
        float tPlunderScale = (float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.victoryPoints).getHeight() / 100.0F;
        int tPlunderWidth = (int)((float)CFG.ARMY_HEIGHT * 100.0F / (float)ImageManager.getImage(Images.victoryPoints).getHeight() * (float)ImageManager.getImage(Images.victoryPoints).getWidth() / 100.0F);
        oSB.setColor(CFG.COLOR_ARMY_BG);
        this.drawProvinceArmyBackground(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, "" + nArmy, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, nColor);
        oSB.setColor(Color.WHITE);
        ImageManager.getImage(Images.victoryPoints).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 + nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.victoryPoints).getHeight(), (int)((float)ImageManager.getImage(Images.victoryPoints).getWidth() * tPlunderScale), CFG.ARMY_HEIGHT);
    }

    protected final void drawAllProvinces_Name_Flag(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getCivID() != 0 && !this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                this.drawCivilization_Flag(oSB, this.getProvinceInViewID(i), nScale);
            }
        }

        this.drawAllCivilizations_Name_Flag_InCapitals(oSB, nScale);
    }

    protected final void drawCores_Flags(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getCivID() != 0) {
                try {
                    if (CFG.game.getProvince(this.getProvinceInViewID(i)).getCore().getCivsSize() > 1) {
                        this.drawCivilization_Flag_Cores(oSB, this.getProvinceInViewID(i), nScale);
                    }
                } catch (NullPointerException var5) {
                    NullPointerException ex = var5;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }

    }

    protected final void drawAllCivilizations_Name_Flag_InCapitals(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawCivilization_Name_Flag(oSB, this.getCiv(i).getCapitalProvinceID(), nScale);
            }
        }

    }

    protected final void drawAllCivilizations_Name_Flag_InCapitals_Crowns(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawCivilization_Name_Flag_Crowns(oSB, this.getCiv(i).getCapitalProvinceID(), nScale);
            }
        }

    }

    protected final void drawAllCivilizations_Name_Flag_InCapitals_Vassals(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawCivilization_Name_Flag_Vassals(oSB, this.getCiv(i).getCapitalProvinceID(), nScale);
            }
        }

    }

    protected final void drawAllCivilizations_Flag_InCapitals(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawCivilization_Flag(oSB, this.getCiv(i).getCapitalProvinceID(), nScale);
            }
        }

    }

    protected final void drawAllCivilizations_Flag_InCapitals_WithCrown(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawProvinceFlag_Capital(oSB, this.getCiv(i).getCapitalProvinceID(), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

    }

    protected final void drawAllCivilizations_Flag_InCapitals_WithCrown_Sea(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawProvinceFlag_Capital(oSB, this.getCiv(i).getCapitalProvinceID(), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

        this.drawSeaProvinceArmy(oSB, nScale);
        this.drawMoveUnitsArmy(oSB, nScale);
    }

    protected final void drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline(SpriteBatch oSB, float nScale) {
        for(int i = CFG.timelapseManager.timelineOwners_Capitals.size() - 1; i >= 0; --i) {
            if ((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i) >= 0 && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getDrawProvince()) {
                this.drawProvinceFlag_Capital_FlagCivID(oSB, (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale, i + 1);
            }
        }

    }

    protected final void drawAllCivilizations_Flag_InCapitals_WithCrown_Timeline_FogOfWar(SpriteBatch oSB, float nScale) {
        for(int i = CFG.timelapseManager.timelineOwners_Capitals.size() - 1; i >= 0; --i) {
            if ((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i) >= 0 && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getDrawProvince() && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i))) {
                this.drawProvinceFlag_Capital_FlagCivID(oSB, (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale, i + 1);
            }
        }

    }

    protected final void drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getCiv(i).getCapitalProvinceID()) && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawProvinceFlag_Capital(oSB, this.getCiv(i).getCapitalProvinceID(), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

    }

    protected final void drawAllCivilizations_Flag_InCapitals_WithCrown_FogOfWarDiscovery_Sea(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getCiv(i).getCapitalProvinceID()) && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getCivID() == i && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                this.drawProvinceFlag_Capital(oSB, this.getCiv(i).getCapitalProvinceID(), CFG.COLOR_ARMY_BG, CFG.COLOR_ARMY_TEXT, nScale);
            }
        }

        this.drawSeaProvinceArmy(oSB, nScale);
        this.drawMoveUnitsArmy(oSB, nScale);
    }

    protected final void drawAllCivilizations_Name_Flag_InCapitals_AvailableCivs(SpriteBatch oSB, float nScale) {
        for(int i = 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getCapitalProvinceID() >= 0 && this.getProvince(this.getCiv(i).getCapitalProvinceID()).getDrawProvince()) {
                if (this.getCiv(i).getIsAvailable()) {
                    this.drawCivilization_Name_Flag(oSB, this.getCiv(i).getCapitalProvinceID(), nScale);
                } else {
                    this.drawCivilization_Name_Flag(oSB, this.getCiv(i).getCapitalProvinceID(), nScale, 0.65F);
                }
            }
        }

    }

    protected final void drawCivilization_Flag(SpriteBatch oSB, int nProvinceID, float nScale) {
        int tPosX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tPosY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagW = (int)Math.ceil((double)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F));
        if (this.iActiveProvince == nProvinceID) {
            oSB.setColor(new Color(0.9843137F, 0.9843137F, 0.9843137F, 1.0F));
        } else {
            oSB.setColor(new Color(0.039215688F, 0.039215688F, 0.039215688F, 1.0F));
        }

        this.drawCivFlagBG(oSB, tPosX - CFG.CIV_NAME_BG_EXTRA_WIDTH_ARMY - tFlagW / 2, tPosY - CFG.ARMY_HEIGHT / 2 - CFG.CIV_NAME_BG_EXTRA_HEIGHT_ARMY, CFG.CIV_NAME_BG_EXTRA_WIDTH_ARMY * 2 + tFlagW, CFG.ARMY_HEIGHT + CFG.CIV_NAME_BG_EXTRA_HEIGHT_ARMY * 2);
        oSB.setColor(Color.WHITE);
        this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, tPosX - tFlagW / 2, tPosY - CFG.ARMY_HEIGHT / 2 - this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().getHeight(), tFlagW, CFG.ARMY_HEIGHT);
    }

    protected final void drawCivilization_Flag_Cores(SpriteBatch oSB, int nProvinceID, float nScale) {
        try {
            int tPosX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
            int tPosY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
            int tFlagW = (int)Math.ceil((double)((float)CFG.ARMY_HEIGHT * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F));
            if (this.iActiveProvince == nProvinceID) {
                oSB.setColor(new Color(0.9843137F, 0.9843137F, 0.9843137F, 1.0F));
            } else {
                oSB.setColor(new Color(0.039215688F, 0.039215688F, 0.039215688F, 1.0F));
            }

            this.drawCivFlagBG(oSB, tPosX - CFG.CIV_NAME_BG_EXTRA_WIDTH_ARMY - (tFlagW * CFG.game.getProvince(nProvinceID).getCore().getCivsSize() + CFG.PADDING * (CFG.game.getProvince(nProvinceID).getCore().getCivsSize() - 1)) / 2, tPosY - CFG.ARMY_HEIGHT / 2 - CFG.CIV_NAME_BG_EXTRA_HEIGHT_ARMY, CFG.CIV_NAME_BG_EXTRA_WIDTH_ARMY * 2 + tFlagW * CFG.game.getProvince(nProvinceID).getCore().getCivsSize() + CFG.PADDING * (CFG.game.getProvince(nProvinceID).getCore().getCivsSize() - 1), CFG.ARMY_HEIGHT + CFG.CIV_NAME_BG_EXTRA_HEIGHT_ARMY * 2);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.game.getProvince(nProvinceID).getCore().getCivsSize(); ++i) {
                this.getCiv(CFG.game.getProvince(nProvinceID).getCore().getCivID(i)).getFlag().draw(oSB, tPosX - (tFlagW * CFG.game.getProvince(nProvinceID).getCore().getCivsSize() + CFG.PADDING * (CFG.game.getProvince(nProvinceID).getCore().getCivsSize() - 1)) / 2 + tFlagW * i + CFG.PADDING * i, tPosY - CFG.ARMY_HEIGHT / 2 - this.getCiv(CFG.game.getProvince(nProvinceID).getCore().getCivID(i)).getFlag().getHeight(), tFlagW, CFG.ARMY_HEIGHT);
            }
        } catch (NullPointerException var8) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var8);
            }
        } catch (IndexOutOfBoundsException var9) {
            IndexOutOfBoundsException ex = var9;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawCivilization_Name_Flag(SpriteBatch oSB, int nProvinceID, float nScale) {
        this.drawCivilization_Name_Flag(oSB, nProvinceID, nScale, 1.0F);
    }

    protected final void drawCivilization_Name_Flag_Crowns(SpriteBatch oSB, int nProvinceID, float nScale) {
        this.drawCivilization_Name_Flag_Crowns(oSB, nProvinceID, nScale, 1.0F);
    }

    protected final void drawCivilization_Name_Flag_Vassals(SpriteBatch oSB, int nProvinceID, float nScale) {
        this.drawCivilization_Name_Flag_Vassals(oSB, nProvinceID, nScale, 1.0F);
    }

    protected final void drawCivilization_Name_Flag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
        int tPosX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tPosY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagW = (int)((float)this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        int tFlagH = (int)((float)(CFG.CIV_FLAG_HEIGHT * this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight()) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F);
        if (this.iActiveProvince == nProvinceID) {
            oSB.setColor(new Color(0.99215686F, 0.9882353F, 0.9843137F, fAlpha));
        } else {
            oSB.setColor(new Color(0.015686275F, 0.015686275F, 0.015686275F, fAlpha));
        }

        this.drawCivNameBG(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - CFG.CIV_COLOR_WIDTH - tFlagW / 2 - CFG.CIV_NAME_BG_EXTRA_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - CFG.CIV_NAME_BG_EXTRA_HEIGHT, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() + CFG.CIV_NAME_BG_EXTRA_WIDTH * 2 + tFlagW + CFG.CIV_COLOR_WIDTH, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() + CFG.CIV_NAME_BG_EXTRA_HEIGHT * 2);
        CFG.drawText(oSB, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivName(), tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.iActiveProvince == nProvinceID ? new Color(0.12156863F, 0.12156863F, 0.12156863F, 1.0F) : new Color(0.9843137F, 0.9843137F, 0.9843137F, 1.0F));
        oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
        this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().getHeight(), tFlagW, tFlagH);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagW, tFlagH);
    }

    protected final void drawCivilization_Name_Flag_Crowns(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
        int tPosX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tPosY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagW = (int)((float)this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        int tFlagH = (int)((float)(CFG.CIV_FLAG_HEIGHT * this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight()) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F);
        if (this.iActiveProvince == nProvinceID) {
            oSB.setColor(new Color(0.99215686F, 0.9882353F, 0.9843137F, fAlpha));
        } else {
            oSB.setColor(new Color(0.015686275F, 0.015686275F, 0.015686275F, fAlpha));
        }

        this.drawCivNameBG(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - CFG.CIV_COLOR_WIDTH - tFlagW / 2 - CFG.CIV_NAME_BG_EXTRA_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - CFG.CIV_NAME_BG_EXTRA_HEIGHT, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() + CFG.CIV_NAME_BG_EXTRA_WIDTH * 2 + tFlagW + CFG.CIV_COLOR_WIDTH, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() + CFG.CIV_NAME_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
        if (CFG.game.getProvince(nProvinceID).getCivID() != CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tPosX + this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_Vassal(oSB, tPosX + this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        } else if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
            this.drawProvince_Capital_Crown_HRE(oSB, tPosX + this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        } else {
            this.drawProvince_Capital_Crown(oSB, tPosX + this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
        }

        CFG.drawText(oSB, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivName(), tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.iActiveProvince == nProvinceID ? new Color(0.12156863F, 0.12156863F, 0.12156863F, 1.0F) : new Color(0.9843137F, 0.9843137F, 0.9843137F, 1.0F));
        this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().getHeight(), tFlagW, tFlagH);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagW, tFlagH);
    }

    protected final void drawCivilization_Name_Flag_Vassals(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
        int tPosX = (int)((float)(this.getProvince(nProvinceID).getCenterX() + this.getProvince(nProvinceID).getShiftX() + this.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
        int tPosY = (int)((float)(this.getProvince(nProvinceID).getCenterY() + this.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY()) * nScale);
        int tFlagW = (int)((float)this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() * 100.0F / (float)CFG.CIV_FLAG_HEIGHT * (float)CFG.CIV_FLAG_WIDTH / 100.0F);
        int tFlagH = (int)((float)(CFG.CIV_FLAG_HEIGHT * this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight()) * 100.0F / (float)CFG.CIV_FLAG_HEIGHT / 100.0F);
        if (this.iActiveProvince == nProvinceID) {
            oSB.setColor(new Color(0.99215686F, 0.9882353F, 0.9843137F, fAlpha));
        } else {
            oSB.setColor(new Color(0.015686275F, 0.015686275F, 0.015686275F, fAlpha));
        }

        this.drawCivNameBG(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - CFG.CIV_COLOR_WIDTH - tFlagW / 2 - CFG.CIV_NAME_BG_EXTRA_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - CFG.CIV_NAME_BG_EXTRA_HEIGHT, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() + CFG.CIV_NAME_BG_EXTRA_WIDTH * 2 + tFlagW + CFG.CIV_COLOR_WIDTH, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() + CFG.CIV_NAME_BG_EXTRA_HEIGHT * 2);
        oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
        if (CFG.game.getProvince(nProvinceID).getCivID() != CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getPuppetOfCivID()) {
            if (CFG.game.getCiv(this.getProvince(nProvinceID).getCivID()).getIsPartOfHolyRomanEmpire()) {
                this.drawProvince_Capital_Crown_HRE_Vassal(oSB, tPosX + this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            } else {
                this.drawProvince_Capital_Crown_Vassal(oSB, tPosX + this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.getCiv(this.getProvince(nProvinceID).getCivID()).getIdeologyID());
            }
        }

        CFG.drawText(oSB, this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivName(), tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 + tFlagW / 2, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2, this.iActiveProvince == nProvinceID ? new Color(0.12156863F, 0.12156863F, 0.12156863F, 1.0F) : new Color(0.9843137F, 0.9843137F, 0.9843137F, 1.0F));
        this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - this.getCiv(this.getProvince(nProvinceID).getCivID()).getFlag().getHeight(), tFlagW, tFlagH);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tPosX - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameWidth() / 2 - tFlagW / 2 - CFG.CIV_COLOR_WIDTH, tPosY - this.getCiv(this.getProvince(nProvinceID).getCivID()).getCivNameHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagW, tFlagH);
    }

    protected final void drawWonders(SpriteBatch oSB, float nScale) {
        oSB.setColor(Color.WHITE);

        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getWonderSize(); ++j) {
                this.getProvince(this.getProvinceInViewID(i)).getWonder(j).draw(oSB, this.getProvinceInViewID(i), nScale);
            }
        }

    }

    protected final void drawWonders_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (CFG.getMetProvince(this.getProvinceInViewID(i))) {
                for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getWonderSize(); ++j) {
                    this.getProvince(this.getProvinceInViewID(i)).getWonder(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                }
            }
        }

    }

    protected final void drawMountains(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                int j = 0;

                for(int jSize = this.getProvince(this.getProvinceInViewID(i)).getMountainsSize(); j < jSize; ++j) {
                    this.getProvince(this.getProvinceInViewID(i)).getMountain(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                }
            }
        } catch (IllegalArgumentException var6) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawMountains_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (CFG.getMetProvince(this.getProvinceInViewID(i))) {
                    int j = 0;

                    for(int jSize = this.getProvince(this.getProvinceInViewID(i)).getMountainsSize(); j < jSize; ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getMountain(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                    }
                }
            }
        } catch (IllegalArgumentException var6) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_All(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                    this.getProvince(this.getProvinceInViewID(i)).getCity(j).drawInLine(oSB, this.getProvinceInViewID(i), nScale);
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_All_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceInViewID(i))) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).drawInLine(oSB, this.getProvinceInViewID(i), nScale);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities(SpriteBatch oSB, float nScale) {
        try {
            oSB.setColor(Color.WHITE);
            CFG.game.drawWonders_FogOfWarDiscovery(oSB, nScale);
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getDrawCities()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_Images(SpriteBatch oSB, float nScale) {
        oSB.setColor(Color.WHITE);

        try {
            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getDrawCities()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).drawCityImage_Level(oSB, this.getProvinceInViewID(i), nScale);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

    }

    protected final void drawCities_ActiveProvince_Just(SpriteBatch oSB, float nScale) {
        CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
        oSB.setColor(Color.WHITE);

        try {
            long tempTime = System.currentTimeMillis();
            int j;
            if (this.lTIME_ACTIVE_CITIES > tempTime - 525L) {
                oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getActiveProvinceID()).getDrawCities()) {
                    for(j = 0; j < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++j) {
                        this.getProvince(CFG.game.getActiveProvinceID()).getCity(j).draw(oSB, CFG.game.getActiveProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                    }
                }

                CFG.setRender_3(true);
            } else if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getActiveProvinceID()).getDrawCities()) {
                for(j = 0; j < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++j) {
                    this.getProvince(CFG.game.getActiveProvinceID()).getCity(j).draw(oSB, CFG.game.getActiveProvinceID(), nScale);
                }
            }
        } catch (IndexOutOfBoundsException var6) {
            IndexOutOfBoundsException ex = var6;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } catch (IllegalArgumentException var7) {
        }

        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_ActiveProvince_Just_OnlyCapitalMode(SpriteBatch oSB, float nScale) {
        CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
        oSB.setColor(Color.WHITE);

        try {
            long tempTime = System.currentTimeMillis();
            int j;
            if (this.lTIME_ACTIVE_CITIES > tempTime - 525L) {
                oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getActiveProvinceID()).getIsCapital()) {
                    for(j = 0; j < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++j) {
                        this.getProvince(CFG.game.getActiveProvinceID()).getCity(j).draw(oSB, CFG.game.getActiveProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                    }
                }

                CFG.setRender_3(true);
            } else if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getActiveProvinceID()).getIsCapital()) {
                for(j = 0; j < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++j) {
                    this.getProvince(CFG.game.getActiveProvinceID()).getCity(j).draw(oSB, CFG.game.getActiveProvinceID(), nScale);
                }
            }
        } catch (IndexOutOfBoundsException var6) {
            IndexOutOfBoundsException ex = var6;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } catch (IllegalArgumentException var7) {
        }

        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_ActiveProvince(SpriteBatch oSB, float nScale) {
        CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
        oSB.setColor(Color.WHITE);

        try {
            long tempTime = System.currentTimeMillis();
            int o;
            int i;
            if (CFG.gameAction.getActiveTurnState() == TurnStates.TURN_ACTIONS && CFG.gameAction.getCurrentMoveunits() != null) {
                try {
                    for(o = 0; o < CFG.gameAction.getCurrentMoveunits().getMoveUnitsSize(); ++o) {
                        if (this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(o).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(o).getToProvinceID()).getDrawCities()) {
                            for(i = 0; i < this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(o).getToProvinceID()).getCitiesSize(); ++i) {
                                this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(o).getToProvinceID()).getCity(i).draw(oSB, CFG.gameAction.getCurrentMoveunits().getMoveUnits(o).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                            }
                        }
                    }
                } catch (IndexOutOfBoundsException var10) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(var10);
                    }
                } catch (NullPointerException var11) {
                    NullPointerException ex = var11;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                } catch (IllegalArgumentException var12) {
                }
            }

            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                if (this.lTIME_ACTIVE_CITIES <= tempTime - 525L) {
                    if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && this.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && (!this.getProvince(CFG.game.getActiveProvinceID()).getDrawCities() || CFG.viewsManager.getActiveViewID() == ViewsManager.VIEW_DIPLOMACY_MODE && !this.getProvince(CFG.game.getActiveProvinceID()).getIsCapital())) {
                        for(o = 0; o < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++o) {
                            this.getProvince(CFG.game.getActiveProvinceID()).getCity(o).draw(oSB, CFG.game.getActiveProvinceID(), nScale);
                        }
                    }
                } else {
                    oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                    if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && this.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && (!this.getProvince(CFG.game.getActiveProvinceID()).getDrawCities() || CFG.viewsManager.getActiveViewID() == ViewsManager.VIEW_DIPLOMACY_MODE && !this.getProvince(CFG.game.getActiveProvinceID()).getIsCapital())) {
                        for(o = 0; o < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++o) {
                            this.getProvince(CFG.game.getActiveProvinceID()).getCity(o).draw(oSB, CFG.game.getActiveProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                        }
                    }

                    CFG.setRender_3(true);
                }
            }

            if (this.HIGHLIGHTED_CITIES_DISABLE_ANIMATION) {
                if (this.lTIME_HIGHLIGHTED_CITIES > tempTime - 350L) {
                    oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F - 1.0F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                    o = 0;

                    while(true) {
                        if (o >= this.iHighlightedProvincesSize) {
                            CFG.setRender_3(true);
                            break;
                        }

                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawCities()) {
                            for(i = 0; i < this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCitiesSize(); ++i) {
                                this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCity(i).draw(oSB, (Integer)this.lHighlightedProvinces.get(o), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a - CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                            }
                        }

                        ++o;
                    }
                }
            } else if (this.lTIME_HIGHLIGHTED_CITIES > tempTime - 750L) {
                oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 750.0F)));
                o = 0;

                while(true) {
                    if (o >= this.iHighlightedProvincesSize) {
                        CFG.setRender_3(true);
                        break;
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawCities()) {
                        for(i = 0; i < this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCitiesSize(); ++i) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCity(i).draw(oSB, (Integer)this.lHighlightedProvinces.get(o), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 750.0F)));
                        }
                    }

                    ++o;
                }
            } else if (CFG.chosenProvinceID >= 0) {
                for(o = 0; o < this.iHighlightedProvincesSize; ++o) {
                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawCities()) {
                        for(i = 0; i < this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCitiesSize(); ++i) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCity(i).draw(oSB, (Integer)this.lHighlightedProvinces.get(o), nScale, (Integer)this.lHighlightedProvinces.get(o) == CFG.chosenProvinceID ? CFG.COLOR_CITY_NAME : new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                        }
                    }
                }
            } else {
                for(o = 0; o < this.iHighlightedProvincesSize; ++o) {
                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getDrawCities()) {
                        for(i = 0; i < this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCitiesSize(); ++i) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(o)).getCity(i).draw(oSB, (Integer)this.lHighlightedProvinces.get(o), nScale);
                        }
                    }
                }
            }

            try {
                if (this.lTIME_HIGHLIGHTED_CITIES > tempTime - 350L) {
                    oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                    o = 0;

                    while(true) {
                        if (o >= this.currentRegroupArmy.getRouteSize()) {
                            CFG.setRender_3(true);
                            break;
                        }

                        if (this.getProvince(this.currentRegroupArmy.getRoute(o)).getDrawProvince() && !this.getProvince(this.currentRegroupArmy.getRoute(o)).getDrawCities()) {
                            for(i = 0; i < this.getProvince(this.currentRegroupArmy.getRoute(o)).getCitiesSize(); ++i) {
                                this.getProvince(this.currentRegroupArmy.getRoute(o)).getCity(i).draw(oSB, this.currentRegroupArmy.getRoute(o), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                            }
                        }

                        ++o;
                    }
                } else {
                    for(o = 0; o < this.currentRegroupArmy.getRouteSize(); ++o) {
                        if (this.getProvince(this.currentRegroupArmy.getRoute(o)).getDrawProvince() && !this.getProvince(this.currentRegroupArmy.getRoute(o)).getDrawCities()) {
                            for(i = 0; i < this.getProvince(this.currentRegroupArmy.getRoute(o)).getCitiesSize(); ++i) {
                                this.getProvince(this.currentRegroupArmy.getRoute(o)).getCity(i).draw(oSB, this.currentRegroupArmy.getRoute(o), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                            }
                        }
                    }
                }
            } catch (NullPointerException var8) {
            } catch (IllegalArgumentException var9) {
            }

            oSB.setColor(Color.WHITE);
            if (CFG.SPECTATOR_MODE) {
                for(o = 1; o < CFG.game.getCivsSize(); ++o) {
                    if (CFG.game.getCiv(o).getNumOfProvinces() > 0) {
                        int j;
                        for(i = 0; i < CFG.game.getCiv(o).getMoveUnitsSize(); ++i) {
                            if (this.getProvince(CFG.game.getCiv(o).getMoveUnits(i).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getCiv(o).getMoveUnits(i).getToProvinceID()).getDrawCities()) {
                                for(j = 0; j < this.getProvince(CFG.game.getCiv(o).getMoveUnits(i).getToProvinceID()).getCitiesSize(); ++j) {
                                    this.getProvince(CFG.game.getCiv(o).getMoveUnits(i).getToProvinceID()).getCity(j).draw(oSB, CFG.game.getCiv(o).getMoveUnits(i).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                                }
                            }
                        }

                        for(i = 0; i < CFG.game.getCiv(o).getRegroupArmySize(); ++i) {
                            if (this.getProvince(CFG.game.getCiv(o).getRegroupArmy(i).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getCiv(o).getRegroupArmy(i).getToProvinceID()).getDrawCities()) {
                                for(j = 0; j < this.getProvince(CFG.game.getCiv(o).getRegroupArmy(i).getToProvinceID()).getCitiesSize(); ++j) {
                                    this.getProvince(CFG.game.getCiv(o).getRegroupArmy(i).getToProvinceID()).getCity(j).draw(oSB, CFG.game.getCiv(o).getRegroupArmy(i).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                                }
                            }
                        }
                    }
                }
            } else {
                for(o = 0; o < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsSize(); ++o) {
                    if (this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(o).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(o).getToProvinceID()).getDrawCities()) {
                        for(i = 0; i < this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(o).getToProvinceID()).getCitiesSize(); ++i) {
                            this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(o).getToProvinceID()).getCity(i).draw(oSB, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(o).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                        }
                    }
                }

                for(o = 0; o < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrateSize(); ++o) {
                    if (this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(o).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(o).getToProvinceID()).getDrawCities()) {
                        for(i = 0; i < this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(o).getToProvinceID()).getCitiesSize(); ++i) {
                            this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(o).getToProvinceID()).getCity(i).draw(oSB, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(o).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                        }
                    }
                }

                for(o = 0; o < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmySize(); ++o) {
                    if (this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(o).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(o).getToProvinceID()).getDrawCities()) {
                        for(i = 0; i < this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(o).getToProvinceID()).getCitiesSize(); ++i) {
                            this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(o).getToProvinceID()).getCity(i).draw(oSB, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(o).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                        }
                    }
                }
            }
        } catch (IndexOutOfBoundsException var13) {
            IndexOutOfBoundsException ex = var13;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } catch (IllegalArgumentException var14) {
        }

        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_ActiveProvince_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
        oSB.setColor(Color.WHITE);

        try {
            long tempTime = System.currentTimeMillis();
            int i;
            NullPointerException e;
            int j;
            if (CFG.gameAction.getActiveTurnState() == TurnStates.TURN_ACTIONS && CFG.gameAction.getCurrentMoveunits() != null) {
                try {
                    for(i = 0; i < CFG.gameAction.getCurrentMoveunits().getMoveUnitsSize(); ++i) {
                        if (this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getDrawCities()) {
                            for(j = 0; j < this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getCitiesSize(); ++j) {
                                this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getCity(j).draw(oSB, CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                            }
                        }
                    }
                } catch (IndexOutOfBoundsException var9) {
                    if (CFG.LOGS) {
                        CFG.exceptionStack(var9);
                    }
                } catch (NullPointerException var10) {
                    e = var10;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(e);
                    }
                } catch (IllegalArgumentException var11) {
                }
            }

            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID())) {
                if (this.lTIME_ACTIVE_CITIES <= tempTime - 525L) {
                    if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && this.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && (!this.getProvince(CFG.game.getActiveProvinceID()).getDrawCities() || CFG.viewsManager.getActiveViewID() == ViewsManager.VIEW_DIPLOMACY_MODE && !this.getProvince(CFG.game.getActiveProvinceID()).getIsCapital())) {
                        for(i = 0; i < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++i) {
                            this.getProvince(CFG.game.getActiveProvinceID()).getCity(i).draw(oSB, CFG.game.getActiveProvinceID(), nScale);
                        }
                    }
                } else {
                    oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                    if (this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && this.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0 && (!this.getProvince(CFG.game.getActiveProvinceID()).getDrawCities() || CFG.viewsManager.getActiveViewID() == ViewsManager.VIEW_DIPLOMACY_MODE && !this.getProvince(CFG.game.getActiveProvinceID()).getIsCapital())) {
                        for(i = 0; i < this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize(); ++i) {
                            this.getProvince(CFG.game.getActiveProvinceID()).getCity(i).draw(oSB, CFG.game.getActiveProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_ACTIVE_CITIES) / 525.0F)));
                        }
                    }

                    CFG.setRender_3(true);
                }
            }

            if (this.HIGHLIGHTED_CITIES_DISABLE_ANIMATION) {
                if (this.lTIME_HIGHLIGHTED_CITIES > tempTime - 350L) {
                    oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F - 1.0F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                    i = 0;

                    while(true) {
                        if (i >= this.iHighlightedProvincesSize) {
                            CFG.setRender_3(true);
                            break;
                        }

                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawCities()) {
                            for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCitiesSize(); ++j) {
                                this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCity(j).draw(oSB, (Integer)this.lHighlightedProvinces.get(i), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a - CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                            }
                        }

                        ++i;
                    }
                }
            } else if (this.lTIME_HIGHLIGHTED_CITIES > tempTime - 750L) {
                oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 750.0F)));
                i = 0;

                while(true) {
                    if (i >= this.iHighlightedProvincesSize) {
                        CFG.setRender_3(true);
                        break;
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawCities()) {
                        for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCitiesSize(); ++j) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCity(j).draw(oSB, (Integer)this.lHighlightedProvinces.get(i), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 750.0F)));
                        }
                    }

                    ++i;
                }
            } else if (CFG.chosenProvinceID >= 0) {
                for(i = 0; i < this.iHighlightedProvincesSize; ++i) {
                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawCities()) {
                        for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCitiesSize(); ++j) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCity(j).draw(oSB, (Integer)this.lHighlightedProvinces.get(i), nScale, (Integer)this.lHighlightedProvinces.get(i) == CFG.chosenProvinceID ? CFG.COLOR_CITY_NAME : new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                        }
                    }
                }
            } else {
                for(i = 0; i < this.iHighlightedProvincesSize; ++i) {
                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawProvince() && !this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getDrawCities()) {
                        for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCitiesSize(); ++j) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getCity(j).draw(oSB, (Integer)this.lHighlightedProvinces.get(i), nScale);
                        }
                    }
                }
            }

            try {
                if (this.currentRegroupArmy != null) {
                    if (this.lTIME_HIGHLIGHTED_CITIES > tempTime - 350L) {
                        oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                        i = 0;

                        while(true) {
                            if (i >= this.currentRegroupArmy.getRouteSize()) {
                                CFG.setRender_3(true);
                                break;
                            }

                            if (this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.currentRegroupArmy.getRoute(i)) && this.getProvince(this.currentRegroupArmy.getRoute(i)).getDrawProvince() && !this.getProvince(this.currentRegroupArmy.getRoute(i)).getDrawCities()) {
                                for(j = 0; j < this.getProvince(this.currentRegroupArmy.getRoute(i)).getCitiesSize(); ++j) {
                                    this.getProvince(this.currentRegroupArmy.getRoute(i)).getCity(j).draw(oSB, this.currentRegroupArmy.getRoute(i), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F * ((float)(tempTime - this.lTIME_HIGHLIGHTED_CITIES) / 350.0F)));
                                }
                            }

                            ++i;
                        }
                    } else {
                        for(i = 0; i < this.currentRegroupArmy.getRouteSize(); ++i) {
                            if (this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.currentRegroupArmy.getRoute(i)) && this.getProvince(this.currentRegroupArmy.getRoute(i)).getDrawProvince() && !this.getProvince(this.currentRegroupArmy.getRoute(i)).getDrawCities()) {
                                for(j = 0; j < this.getProvince(this.currentRegroupArmy.getRoute(i)).getCitiesSize(); ++j) {
                                    this.getProvince(this.currentRegroupArmy.getRoute(i)).getCity(j).draw(oSB, this.currentRegroupArmy.getRoute(i), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException var7) {
                e = var7;
                if (CFG.LOGS) {
                    CFG.exceptionStack(e);
                }
            } catch (IllegalArgumentException var8) {
            }

            oSB.setColor(Color.WHITE);

            for(i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsSize(); ++i) {
                if (this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()) && this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getDrawCities()) {
                    for(j = 0; j < this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getCitiesSize(); ++j) {
                        this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getCity(j).draw(oSB, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                    }
                }
            }

            for(i = 0; i < CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmySize(); ++i) {
                if (this.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(i).getToProvinceID()) && this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(i).getToProvinceID()).getDrawProvince() && !this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(i).getToProvinceID()).getDrawCities()) {
                    for(j = 0; j < this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(i).getToProvinceID()).getCitiesSize(); ++j) {
                        this.getProvince(CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(i).getToProvinceID()).getCity(j).draw(oSB, CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmy(i).getToProvinceID(), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * 0.4F));
                    }
                }
            }
        } catch (IndexOutOfBoundsException var12) {
            IndexOutOfBoundsException ex = var12;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } catch (IllegalArgumentException var13) {
        }

        oSB.setColor(Color.WHITE);
        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            oSB.setColor(Color.WHITE);
            CFG.game.drawWonders_FogOfWarDiscovery(oSB, nScale);
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getDrawCities()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (CFG.getMetProvince(this.getProvinceInViewID(i))) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_AlliancesMode(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getAllianceID() > 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_AlliancesMode_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getAllianceID() > 0 && CFG.getMetProvince(this.getProvinceInViewID(i))) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals_Imperial(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getIsPartOfHolyRomanEmpire()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals_StartTheGame(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F + 0.75F * ((float)CFG.startTheGameData.getCapitalsAlpha() / (float)CFG.settingsManager.PROVINCE_ALPHA)));

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)CFG.startTheGameData.getProvincesAlpha() / (float)CFG.settingsManager.PROVINCE_ALPHA)));
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && CFG.getMetProvince(this.getProvinceInViewID(i))) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals_Imperial_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getIsPartOfHolyRomanEmpire() && CFG.getMetProvince(this.getProvinceInViewID(i))) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals_StartTheGame_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.25F + 0.75F * ((float)CFG.startTheGameData.getCapitalsAlpha() / (float)CFG.settingsManager.PROVINCE_ALPHA)));

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && CFG.getMetProvince(this.getProvinceInViewID(i))) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, new Color(CFG.COLOR_CITY_NAME.r, CFG.COLOR_CITY_NAME.g, CFG.COLOR_CITY_NAME.b, CFG.COLOR_CITY_NAME.a * ((float)CFG.startTheGameData.getProvincesAlpha() / (float)CFG.settingsManager.PROVINCE_ALPHA)));
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_IncomeMapMode(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || this.getCiv(this.getProvince(this.getProvinceInViewID(i)).getCivID()).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals_Player(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getCivID() == this.getPlayer(CFG.PLAYER_TURNID).getCivID() && this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyFormableCivCapital(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);
            if (CFG.formableCivs_GameData.getCapitalProvinceID() >= 0 && CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getWasteland() < 0 && !CFG.game.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getSeaProvince() && this.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getCitiesSize() > 0) {
                this.getProvince(CFG.formableCivs_GameData.getCapitalProvinceID()).getCity(0).draw(oSB, CFG.formableCivs_GameData.getCapitalProvinceID(), nScale, Images.city);
            }
        } catch (IllegalArgumentException var4) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_Timeline(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);
            boolean isActiveProvinceCapital = false;
            if (CFG.game.getActiveProvinceID() < 0 || !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() || CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                isActiveProvinceCapital = true;
            }

            for(int i = CFG.timelapseManager.timelineOwners_Capitals.size() - 1; i >= 0; --i) {
                if (CFG.game.getActiveProvinceID() == (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)) {
                    isActiveProvinceCapital = true;
                }

                if ((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i) >= 0 && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getDrawProvince() && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCitiesSize() > 0) {
                    this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCity(0).draw(oSB, (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i), nScale, Images.city);
                }
            }

            if (!isActiveProvinceCapital && CFG.game.getActiveProvinceID() >= 0 && this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize() > 0) {
                this.getProvince(CFG.game.getActiveProvinceID()).getCity(0).draw(oSB, CFG.game.getActiveProvinceID(), nScale, Images.city3);
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_Timeline_FogOfWar(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);
            boolean isActiveProvinceCapital = false;
            if (CFG.game.getActiveProvinceID() < 0 || !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() || CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince()) {
                isActiveProvinceCapital = true;
            }

            for(int i = CFG.timelapseManager.timelineOwners_Capitals.size() - 1; i >= 0; --i) {
                if (CFG.game.getActiveProvinceID() == (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)) {
                    isActiveProvinceCapital = true;
                }

                if ((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i) >= 0 && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)) && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getDrawProvince() && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCitiesSize() > 0) {
                    this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCity(0).draw(oSB, (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i), nScale, Images.city);
                }
            }

            if (!isActiveProvinceCapital && CFG.game.getActiveProvinceID() >= 0 && this.getProvince(CFG.game.getActiveProvinceID()).getDrawProvince() && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()) && this.getProvince(CFG.game.getActiveProvinceID()).getCitiesSize() > 0) {
                this.getProvince(CFG.game.getActiveProvinceID()).getCity(0).draw(oSB, CFG.game.getActiveProvinceID(), nScale, Images.city3);
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_Timeline_FogOfWar_OnlyCapitalsImages(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = CFG.timelapseManager.timelineOwners_Capitals.size() - 1; i >= 0; --i) {
                if ((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i) >= 0 && CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)) && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getDrawProvince() && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCitiesSize() > 0) {
                    this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCity(0).drawCityImage_Level(oSB, (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i), nScale);
                }
            }
        } catch (IllegalArgumentException var4) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_Timeline_OnlyCapitalsImages(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = CFG.timelapseManager.timelineOwners_Capitals.size() - 1; i >= 0; --i) {
                if ((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i) >= 0 && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getDrawProvince() && this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCitiesSize() > 0) {
                    this.getProvince((Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i)).getCity(0).drawCityImage_Level(oSB, (Integer)CFG.timelapseManager.timelineOwners_Capitals.get(i), nScale);
                }
            }
        } catch (IllegalArgumentException var4) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_OnlyCapitals_Images(SpriteBatch oSB, float nScale) {
        try {
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital()) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).drawCityImage_Level(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

    }

    protected final void drawCities_OnlyCapitals_Images_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getIsCapital() && CFG.getMetProvince(this.getProvinceInViewID(i))) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        if (this.getProvince(this.getProvinceInViewID(i)).getCity(j).getCityLevel() == Images.city) {
                            this.getProvince(this.getProvinceInViewID(i)).getCity(j).drawCityImage_Level(oSB, this.getProvinceInViewID(i), nScale);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

    }

    protected final void drawCities_PortCities(SpriteBatch oSB, float nScale) {
        CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
        oSB.setColor(Color.WHITE);

        for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            if (this.getProvince(this.getProvinceInViewID(i)).getLevelOfPort() >= 0) {
                for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                    this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                }
            }
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_PortCities_L0(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getLevelOfPort() == 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_PortCities_L1(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getLevelOfPort() > 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, Color.WHITE);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_PortCities_L1_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceInViewID(i)) && this.getProvince(this.getProvinceInViewID(i)).getLevelOfPort() > 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, Color.WHITE);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_Fort(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getLevelOfFort() > 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, Color.WHITE);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_Fort_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceInViewID(i)) && this.getProvince(this.getProvinceInViewID(i)).getLevelOfFort() > 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, Color.WHITE);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_WatchTower(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (this.getProvince(this.getProvinceInViewID(i)).getLevelOfWatchTower() > 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, Color.WHITE);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawCities_WatchTower_FogOfWarDiscovery(SpriteBatch oSB, float nScale) {
        try {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);

            for(int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
                if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(this.getProvinceInViewID(i)) && this.getProvince(this.getProvinceInViewID(i)).getLevelOfWatchTower() > 0) {
                    for(int j = 0; j < this.getProvince(this.getProvinceInViewID(i)).getCitiesSize(); ++j) {
                        this.getProvince(this.getProvinceInViewID(i)).getCity(j).draw(oSB, this.getProvinceInViewID(i), nScale, Color.WHITE);
                    }
                }
            }
        } catch (IllegalArgumentException var5) {
        }

        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final void drawEditorCity(SpriteBatch oSB, float nScale) {
        if (CFG.editorCity.getPosX() > 0) {
            CFG.fontMain.getData().setScale(CFG.settingsManager.CITIES_FONT_SCALE);
            oSB.setColor(Color.WHITE);
            CFG.editorCity.draw(oSB, CFG.game.getActiveProvinceID(), nScale);
            CFG.fontMain.getData().setScale(1.0F);
        }

    }

    protected final void drawProvinces(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            if (this.getProvince(i).getCivID() != 0) {
                this.getProvince(i).draw(oSB, nPosX, nPosY, scale, nAlpha);
            } else if (this.getProvince(i).getWasteland() >= 0) {
                this.getProvince(i).drawWasteland(oSB, nPosX, nPosY, scale, nAlpha);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void drawProvinces_FogOfWarDiscovery(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) {
        for(int i = 0; i < this.iProvincesSize; ++i) {
            if (this.getProvince(i).getCivID() != 0) {
                this.getProvince(i).draw_FogOfWarDiscovery(oSB, nPosX, nPosY, scale, nAlpha);
            } else if (this.getProvince(i).getWasteland() >= 0 && CFG.getMetProvince(i)) {
                this.getProvince(i).drawWasteland(oSB, nPosX, nPosY, scale, nAlpha);
            }
        }

        oSB.setColor(Color.WHITE);
    }

    protected final void updatePath() {
        if (this.lMoveUnitsLineTime < System.currentTimeMillis() - 90L) {
            this.lMoveUnitsLineTime = System.currentTimeMillis();
            if (MoveUnits_Line_Highlighted.MOVE_SRC_X2 <= 1) {
                MoveUnits_Line_Highlighted.MOVE_SRC_X2 = MoveUnits_Line_Highlighted.MOVE_WIDTH2;
            } else {
                --MoveUnits_Line_Highlighted.MOVE_SRC_X2;
            }

            if (MoveUnits_Line.MOVE_SRC_X <= 1) {
                MoveUnits_Line.MOVE_SRC_X = MoveUnits_Line.MOVE_WIDTH;
            } else {
                --MoveUnits_Line.MOVE_SRC_X;
            }

            if (MoveUnits_Line_Migrate.MOVE_SRC_X2 <= 1) {
                MoveUnits_Line_Migrate.MOVE_SRC_X2 = MoveUnits_Line_Migrate.MOVE_WIDTH2;
            } else {
                --MoveUnits_Line_Migrate.MOVE_SRC_X2;
            }

            CFG.setRender_3(true);
        }

    }

    protected final void buildMoveUnits_JustDraw_AnotherArmies() {
        this.clearMoveUnits_JustDraw_AnotherArmies();

        try {
            int tPlayerCivID = CFG.SPECTATOR_MODE ? 0 : CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
            int tPlayerAllianceID = !CFG.SPECTATOR_MODE && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() != 0 ? CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() : -1;

            for(int i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0 && i != tPlayerCivID && CFG.game.getCiv(i).getAllianceID() != tPlayerAllianceID && CFG.game.getCiv(i).getPuppetOfCivID() != tPlayerCivID && CFG.game.getCiv(tPlayerCivID).getPuppetOfCivID() != i) {
                    for(int j = 0; j < CFG.game.getCiv(i).getMoveUnitsSize(); ++j) {
                        if (CFG.game.getProvince(CFG.game.getCiv(i).getMoveUnits(j).getFromProvinceID()).getSeaProvince()) {
                            if (CFG.game.getPlayer(CFG.PLAYER_TURNID).getFogOfWar(CFG.game.getCiv(i).getMoveUnits(j).getFromProvinceID()) || CFG.game.getPlayer(CFG.PLAYER_TURNID).getFogOfWar(CFG.game.getCiv(i).getMoveUnits(j).getToProvinceID())) {
                                this.lMoveUnits_JustDraw_AnotherArmies.add(new Move_Units_JustDraw(i, CFG.game.getCiv(i).getMoveUnits(j)));
                            }
                        } else if (!CFG.game.getCivsAtWar(tPlayerCivID, i) && (CFG.game.isAlly(tPlayerCivID, CFG.game.getProvince(CFG.game.getCiv(i).getMoveUnits(j).getFromProvinceID()).getCivID()) || CFG.game.isAlly(tPlayerCivID, CFG.game.getProvince(CFG.game.getCiv(i).getMoveUnits(j).getToProvinceID()).getCivID()))) {
                            this.lMoveUnits_JustDraw_AnotherArmies.add(new Move_Units_JustDraw(i, CFG.game.getCiv(i).getMoveUnits(j)));
                        }
                    }
                }
            }
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

        this.iMoveUnits_JustDraw_AnotherArmiesSize = this.lMoveUnits_JustDraw_AnotherArmies.size();
    }

    protected final void clearMoveUnits_JustDraw_AnotherArmies() {
        this.lMoveUnits_JustDraw_AnotherArmies.clear();
        this.iMoveUnits_JustDraw_AnotherArmiesSize = 0;
    }

    protected final void drawMoveUnits(SpriteBatch oSB, float nScale) {
        oSB.setColor(Color.WHITE);

        IndexOutOfBoundsException ex;
        int j;
        try {
            for(j = 0; j < this.iMoveUnits_JustDraw_AnotherArmiesSize; ++j) {
                oSB.setColor(this.getCiv(((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).iCivID).getRGB());
                if (this.getProvince(((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getDrawProvince()) {
                    ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.draw2(oSB, nScale);
                    this.drawMoveUnitsFlag(oSB, ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).iCivID, ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID(), nScale, ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getMoveUnitsLine().getMovingPercentage());
                } else if (this.getProvince(((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getDrawProvince()) {
                    this.updateDrawProvince(((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID());
                    ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.draw2(oSB, nScale);
                    this.drawMoveUnitsFlag(oSB, ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).iCivID, ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID(), nScale, ((Move_Units_JustDraw)this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getMoveUnitsLine().getMovingPercentage());
                }

                this.drawMoveUnitsArmy_UpdateAnimation = true;
            }
        } catch (IndexOutOfBoundsException var8) {
            ex = var8;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

        try {
            this.drawMoveUnitsArmy_UpdateAnimation = false;
            int k;
            if (this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0) {
                for(j = 0; j < CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilizationsSize(); ++j) {
                    if (CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j) != this.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                        oSB.setColor(this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRGB());

                        for(k = 0; k < this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRegroupArmySize(); ++k) {
                            for(k = this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getCurrentRegroupArmyLine(k).size() - 1; k >= 0; --k) {
                                if (this.getProvince(((MoveUnits_Line)this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getCurrentRegroupArmyLine(k).get(k)).getFromProvinceID()).getDrawProvince()) {
                                    ((MoveUnits_Line)this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getCurrentRegroupArmyLine(k).get(k)).drawLine(oSB, nScale);
                                } else if (this.getProvince(((MoveUnits_Line)this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getCurrentRegroupArmyLine(k).get(k)).getFromProvinceID()).getDrawProvince()) {
                                    this.updateDrawProvince(this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getFromProvinceID());
                                    ((MoveUnits_Line)this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getCurrentRegroupArmyLine(k).get(k)).drawLine(oSB, nScale);
                                }
                            }
                        }

                        for(k = 0; k < this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnitsSize(); ++k) {
                            oSB.setColor(this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRGB());
                            if (this.getProvince(this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getFromProvinceID()).getDrawProvince()) {
                                this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).draw2(oSB, nScale);
                                this.drawMoveUnitsFlag(oSB, CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j), this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getToProvinceID(), nScale, this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getMoveUnitsLine().getMovingPercentage());
                            } else if (this.getProvince(this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getToProvinceID()).getDrawProvince()) {
                                this.updateDrawProvince(this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getFromProvinceID());
                                this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).draw2(oSB, nScale);
                                this.drawMoveUnitsFlag(oSB, CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j), this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getToProvinceID(), nScale, this.getCiv(CFG.game.getAlliance(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(k).getMoveUnitsLine().getMovingPercentage());
                            }

                            this.drawMoveUnitsArmy_UpdateAnimation = true;
                        }
                    }
                }
            }

            for(j = CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.size() - 1; j >= 0; --j) {
                oSB.setColor(this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getRGB());

                for(k = 0; k < this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getRegroupArmySize(); ++k) {
                    for(k = this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getCurrentRegroupArmyLine(k).size() - 1; k >= 0; --k) {
                        if (this.getProvince(((MoveUnits_Line)this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getCurrentRegroupArmyLine(k).get(k)).getFromProvinceID()).getDrawProvince()) {
                            ((MoveUnits_Line)this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getCurrentRegroupArmyLine(k).get(k)).drawLine(oSB, nScale);
                        } else if (this.getProvince(((MoveUnits_Line)this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getCurrentRegroupArmyLine(k).get(k)).getFromProvinceID()).getDrawProvince()) {
                            this.updateDrawProvince(this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).getFromProvinceID());
                            ((MoveUnits_Line)this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getCurrentRegroupArmyLine(k).get(k)).drawLine(oSB, nScale);
                        }
                    }
                }

                for(k = 0; k < this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnitsSize(); ++k) {
                    oSB.setColor(this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getRGB());
                    if (this.getProvince(this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).getFromProvinceID()).getDrawProvince()) {
                        this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).draw2(oSB, nScale);
                        this.drawMoveUnitsFlag(oSB, ((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID, this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).getToProvinceID(), nScale, this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).getMoveUnitsLine().getMovingPercentage());
                    } else if (this.getProvince(this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).getToProvinceID()).getDrawProvince()) {
                        this.updateDrawProvince(this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).getFromProvinceID());
                        this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).draw2(oSB, nScale);
                        this.drawMoveUnitsFlag(oSB, ((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID, this.getCiv(((Vassal_GameData)CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(k).getToProvinceID(), nScale, this.getCiv(j).getMoveUnits(k).getMoveUnitsLine().getMovingPercentage());
                    }

                    this.drawMoveUnitsArmy_UpdateAnimation = true;
                }
            }

            if (CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID() != this.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                oSB.setColor(this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getRGB());
                j = 0;

                label159:
                while(true) {
                    if (j >= this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getRegroupArmySize()) {
                        j = 0;

                        while(true) {
                            if (j >= this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnitsSize()) {
                                break label159;
                            }

                            oSB.setColor(this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getRGB());
                            if (this.getProvince(this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getDrawProvince()) {
                                this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).draw2(oSB, nScale);
                                this.drawMoveUnitsFlag(oSB, CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID(), this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID(), nScale, this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage());
                            } else if (this.getProvince(this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getDrawProvince()) {
                                this.updateDrawProvince(this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID());
                                this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).draw2(oSB, nScale);
                                this.drawMoveUnitsFlag(oSB, CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID(), this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID(), nScale, this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage());
                            }

                            this.drawMoveUnitsArmy_UpdateAnimation = true;
                            ++j;
                        }
                    }

                    for(k = this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getCurrentRegroupArmyLine(j).size() - 1; k >= 0; --k) {
                        if (this.getProvince(((MoveUnits_Line)this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getCurrentRegroupArmyLine(j).get(k)).getFromProvinceID()).getDrawProvince()) {
                            ((MoveUnits_Line)this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getCurrentRegroupArmyLine(j).get(k)).drawLine(oSB, nScale);
                        } else if (this.getProvince(((MoveUnits_Line)this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getCurrentRegroupArmyLine(j).get(k)).getFromProvinceID()).getDrawProvince()) {
                            this.updateDrawProvince(this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID());
                            ((MoveUnits_Line)this.getCiv(CFG.game.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getCurrentRegroupArmyLine(j).get(k)).drawLine(oSB, nScale);
                        }
                    }

                    ++j;
                }
            }

            for(j = 0; j < this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrateSize(); ++j) {
                if (this.getProvince(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getDrawProvince()) {
                    this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).draw(oSB, nScale);
                } else if (this.getProvince(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getToProvinceID()).getDrawProvince()) {
                    this.updateDrawProvince(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID());
                    this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).draw(oSB, nScale);
                }
            }

            for(j = 0; j < this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsSize(); ++j) {
                if (this.getProvince(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getDrawProvince()) {
                    this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).draw(oSB, nScale);
                    this.drawMoveUnitsFlag(oSB, this.getPlayer(CFG.PLAYER_TURNID).getCivID(), this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID(), nScale, this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage());
                } else if (this.getProvince(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getDrawProvince()) {
                    this.updateDrawProvince(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID());
                    this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).draw(oSB, nScale);
                    this.drawMoveUnitsFlag(oSB, this.getPlayer(CFG.PLAYER_TURNID).getCivID(), this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID(), nScale, this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage());
                }
            }
        } catch (NullPointerException var6) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var6);
            }
        } catch (IndexOutOfBoundsException var7) {
            ex = var7;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void drawMoveUnits_Spectactor(SpriteBatch oSB, float nScale) {
        oSB.setColor(Color.WHITE);

        try {
            this.drawMoveUnitsArmy_UpdateAnimation = false;

            for(int i = 1; i < this.getCivsSize(); ++i) {
                if (this.getCiv(i).getNumOfProvinces() > 0) {
                    oSB.setColor(this.getCiv(i).getRGB());

                    int j;
                    for(j = 0; j < this.getCiv(i).getRegroupArmySize(); ++j) {
                        for(int k = this.getCiv(i).getCurrentRegroupArmyLine(j).size() - 1; k >= 0; --k) {
                            if (this.getProvince(((MoveUnits_Line)this.getCiv(i).getCurrentRegroupArmyLine(j).get(k)).getFromProvinceID()).getDrawProvince()) {
                                ((MoveUnits_Line)this.getCiv(i).getCurrentRegroupArmyLine(j).get(k)).drawLine(oSB, nScale);
                            } else if (this.getProvince(((MoveUnits_Line)this.getCiv(i).getCurrentRegroupArmyLine(j).get(k)).getFromProvinceID()).getDrawProvince()) {
                                this.updateDrawProvince(this.getCiv(i).getMoveUnits(j).getFromProvinceID());
                                ((MoveUnits_Line)this.getCiv(i).getCurrentRegroupArmyLine(j).get(k)).drawLine(oSB, nScale);
                            }
                        }
                    }

                    for(j = 0; j < this.getCiv(i).getMoveUnitsSize(); ++j) {
                        oSB.setColor(this.getCiv(i).getRGB());
                        if (this.getProvince(this.getCiv(i).getMoveUnits(j).getFromProvinceID()).getDrawProvince()) {
                            this.getCiv(i).getMoveUnits(j).draw2(oSB, nScale);
                            this.drawMoveUnitsFlag(oSB, i, this.getCiv(i).getMoveUnits(j).getToProvinceID(), nScale, this.getCiv(i).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage());
                        } else if (this.getProvince(this.getCiv(i).getMoveUnits(j).getToProvinceID()).getDrawProvince()) {
                            this.updateDrawProvince(this.getCiv(i).getMoveUnits(j).getFromProvinceID());
                            this.getCiv(i).getMoveUnits(j).draw2(oSB, nScale);
                            this.drawMoveUnitsFlag(oSB, i, this.getCiv(i).getMoveUnits(j).getToProvinceID(), nScale, this.getCiv(i).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage());
                        }

                        this.drawMoveUnitsArmy_UpdateAnimation = true;
                    }
                }
            }
        } catch (NullPointerException var6) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var6);
            }
        } catch (IndexOutOfBoundsException var7) {
            IndexOutOfBoundsException ex = var7;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void drawMoveUnits_CurrentMove(SpriteBatch oSB, float nScale) {
        try {
            int i;
            for(i = 0; i < this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRegroupArmySize(); ++i) {
                for(int j = this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCurrentRegroupArmyLine(i).size() - 1; j >= 0; --j) {
                    if (this.getProvince(((MoveUnits_Line)this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCurrentRegroupArmyLine(i).get(j)).getFromProvinceID()).getDrawProvince()) {
                        ((MoveUnits_Line)this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCurrentRegroupArmyLine(i).get(j)).drawLine(oSB, nScale);
                    } else if (this.getProvince(((MoveUnits_Line)this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCurrentRegroupArmyLine(i).get(j)).getFromProvinceID()).getDrawProvince()) {
                        this.updateDrawProvince(this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID());
                        ((MoveUnits_Line)this.getCiv(this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getCurrentRegroupArmyLine(i).get(j)).drawLine(oSB, nScale);
                    }
                }
            }

            for(i = this.lHighlightedProvinces_MoveUnits_Lines.size() - 1; i >= 0; --i) {
                if (this.getProvince(((MoveUnits_Line)this.lHighlightedProvinces_MoveUnits_Lines.get(i)).getFromProvinceID()).getDrawProvince()) {
                    if (CFG.chosenProvinceID != ((MoveUnits_Line)this.lHighlightedProvinces_MoveUnits_Lines.get(i)).getToProvinceID()) {
                        ((MoveUnits_Line)this.lHighlightedProvinces_MoveUnits_Lines.get(i)).drawLine(oSB, nScale);
                    }
                } else if (this.getProvince(((MoveUnits_Line)this.lHighlightedProvinces_MoveUnits_Lines.get(i)).getToProvinceID()).getDrawProvince() && CFG.chosenProvinceID != ((MoveUnits_Line)this.lHighlightedProvinces_MoveUnits_Lines.get(i)).getToProvinceID()) {
                    this.updateDrawProvince(((MoveUnits_Line)this.lHighlightedProvinces_MoveUnits_Lines.get(i)).getFromProvinceID());
                    ((MoveUnits_Line)this.lHighlightedProvinces_MoveUnits_Lines.get(i)).drawLine(oSB, nScale);
                }
            }

            for(i = this.lCurrentRegroupArmyLine.size() - 1; i >= 0; --i) {
                if (this.getProvince(((MoveUnits_Line)this.lCurrentRegroupArmyLine.get(i)).getFromProvinceID()).getDrawProvince()) {
                    ((MoveUnits_Line)this.lCurrentRegroupArmyLine.get(i)).drawLine(oSB, nScale);
                } else if (this.getProvince(((MoveUnits_Line)this.lCurrentRegroupArmyLine.get(i)).getToProvinceID()).getDrawProvince()) {
                    this.updateDrawProvince(((MoveUnits_Line)this.lCurrentRegroupArmyLine.get(i)).getFromProvinceID());
                    ((MoveUnits_Line)this.lCurrentRegroupArmyLine.get(i)).drawLine(oSB, nScale);
                }
            }

            if (this.currentMoveUnitsLine != null) {
                if (this.getProvince(this.currentMoveUnitsLine.getFromProvinceID()).getDrawProvince()) {
                    this.currentMoveUnitsLine.drawLine(oSB, nScale);
                } else if (this.getProvince(this.currentMoveUnitsLine.getToProvinceID()).getDrawProvince()) {
                    this.updateDrawProvince(this.currentMoveUnitsLine.getFromProvinceID());
                    this.currentMoveUnitsLine.drawLine(oSB, nScale);
                }
            }
        } catch (NullPointerException var5) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var5);
            }
        } catch (IndexOutOfBoundsException var6) {
            IndexOutOfBoundsException ex = var6;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void drawMoveUnitsFlag(SpriteBatch oSB, int nCivID, int nProvinceID, float nScale, float nAlpha) {
        oSB.setColor(1.0F, 1.0F, 1.0F, nAlpha);
        if (CFG.game.getProvince(nProvinceID).getSeaProvince()) {
            ImageManager.getImage(Images.icon_move_sea).draw(oSB, (int)((float)(CFG.game.getProvince(nProvinceID).getCenterX() + CFG.game.getProvince(nProvinceID).getShiftX() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale), (int)((float)(CFG.game.getProvince(nProvinceID).getCenterY() + CFG.game.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY() - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT) * nScale) - ImageManager.getImage(Images.icon_move_sea).getHeight() - CFG.ARMY_BG_EXTRA_HEIGHT);
        } else if (CFG.game.isAlly(nCivID, CFG.game.getProvince(nProvinceID).getCivID())) {
            ImageManager.getImage(Images.icon_move_ally).draw(oSB, (int)((float)(CFG.game.getProvince(nProvinceID).getCenterX() + CFG.game.getProvince(nProvinceID).getShiftX() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale), (int)((float)(CFG.game.getProvince(nProvinceID).getCenterY() + CFG.game.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY() - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT) * nScale) - ImageManager.getImage(Images.icon_move_ally).getHeight() - CFG.ARMY_BG_EXTRA_HEIGHT);
        } else {
            ImageManager.getImage(Images.icon_move_attack).draw(oSB, (int)((float)(CFG.game.getProvince(nProvinceID).getCenterX() + CFG.game.getProvince(nProvinceID).getShiftX() + CFG.game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale), (int)((float)(CFG.game.getProvince(nProvinceID).getCenterY() + CFG.game.getProvince(nProvinceID).getShiftY() + CFG.map.getMapCoordinates().getPosY() - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT) * nScale) - ImageManager.getImage(Images.icon_move_attack).getHeight() - CFG.ARMY_BG_EXTRA_HEIGHT);
        }

    }

    protected final void updateDrawMoveUnitsArmy() {
        if (CFG.gameAction.getActiveTurnState() == TurnStates.TURN_ACTIONS) {
            this.drawMoveUnitsArmy = new DrawMoveUnitsArmy() {
                public void drawMoveUnitsArmy(SpriteBatch oSB, float nScale) {
                    if (CFG.gameAction.getCurrentMoveunits() != null) {
                        for(int i = 0; i < CFG.gameAction.getCurrentMoveunits().getMoveUnitsSize(); ++i) {
                            if (Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getDrawProvince()) {
                                if (CFG.game.getCivsAtWar(CFG.gameAction.getCurrentMoveunits().getCivID(i), Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getCivID())) {
                                    Game.this.drawProvinceArmyWithFlag_Attack(oSB, (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getShiftY())) * CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), CFG.gameAction.getCurrentMoveunits().getCivID(i), CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getNumOfUnits(), CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getUnitsWidth());
                                } else {
                                    Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getToProvinceID()).getShiftY())) * CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), CFG.gameAction.getCurrentMoveunits().getCivID(i), CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getNumOfUnits(), CFG.gameAction.getCurrentMoveunits().getMoveUnits(i).getUnitsWidth());
                                }
                            }
                        }
                    }

                }
            };
        } else if (CFG.settingsManager.DRAW_MOVE_UNITS_ARMY_IN_EVERYSINGLE_PROVINCE) {
            if (CFG.SPECTATOR_MODE) {
                this.drawMoveUnitsArmy = new DrawMoveUnitsArmy() {
                    public void drawMoveUnitsArmy(SpriteBatch oSB, float nScale) {
                        for(int j = 1; j < Game.this.getCivsSize(); ++j) {
                            if (Game.this.getCiv(j).getNumOfProvinces() > 0) {
                                for(int i = 0; i < Game.this.getCiv(j).getMoveUnitsSize(); ++i) {
                                    if (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getDrawProvince()) {
                                        if (CFG.game.getCivsAtWar(j, Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getCivID())) {
                                            Game.this.drawProvinceArmyWithFlag_Attack(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(j).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(j).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), j, Game.this.getCiv(j).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(j).getMoveUnits(i).getUnitsWidth());
                                        } else {
                                            Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(j).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(j).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), j, Game.this.getCiv(j).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(j).getMoveUnits(i).getUnitsWidth());
                                        }
                                    }
                                }
                            }
                        }

                    }
                };
            } else {
                this.drawMoveUnitsArmy = new DrawMoveUnitsArmy() {
                    public void drawMoveUnitsArmy(SpriteBatch oSB, float nScale) {
                        int j;
                        try {
                            for(j = 0; j < Game.this.iMoveUnits_JustDraw_AnotherArmiesSize; ++j) {
                                if (Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getDrawProvince() || Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getDrawProvince()) {
                                    if (CFG.game.getCivsAtWar(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).iCivID, Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getCivID())) {
                                        Game.this.drawProvinceArmyWithFlag_Attack(oSB, (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getCenterX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getShiftX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getTranslateProvincePosX())) * ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterY() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterY() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftY() - (Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getCenterY() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getShiftY())) * ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).iCivID, ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getNumOfUnits(), ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getUnitsWidth());
                                    } else {
                                        Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getCenterX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getShiftX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftX() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getTranslateProvincePosX())) * ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterY() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getCenterY() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getFromProvinceID()).getShiftY() - (Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getCenterY() + Game.this.getProvince(((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getToProvinceID()).getShiftY())) * ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).iCivID, ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getNumOfUnits(), ((Move_Units_JustDraw)Game.this.lMoveUnits_JustDraw_AnotherArmies.get(j)).moveUnitsData.getUnitsWidth());
                                    }
                                }
                            }
                        } catch (IndexOutOfBoundsException var7) {
                            IndexOutOfBoundsException ex = var7;
                            if (CFG.LOGS) {
                                CFG.exceptionStack(ex);
                            }
                        }

                        int i;
                        if (Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0) {
                            for(j = 0; j < Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilizationsSize(); ++j) {
                                if (Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j) != Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                                    for(i = 0; i < Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnitsSize(); ++i) {
                                        if (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getDrawProvince()) {
                                            if (CFG.game.getCivsAtWar(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j), Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getCivID())) {
                                                Game.this.drawProvinceArmyWithFlag_Attack(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getUnitsWidth());
                                            } else {
                                                Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits(i).getUnitsWidth());
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        for(j = CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.size() - 1; j >= 0; --j) {
                            for(i = 0; i < Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnitsSize(); ++i) {
                                if (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getDrawProvince()) {
                                    if (CFG.game.getCivsAtWar(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID, Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getCivID())) {
                                        Game.this.drawProvinceArmyWithFlag_Attack(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), ((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID, Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getUnitsWidth());
                                    } else {
                                        Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), ((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID, Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(j)).iCivID).getMoveUnits(i).getUnitsWidth());
                                    }
                                }
                            }
                        }

                        if (CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID() != Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                            for(j = 0; j < Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnitsSize(); ++j) {
                                if (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getDrawProvince()) {
                                    if (CFG.game.getCivsAtWar(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID(), Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getCivID())) {
                                        Game.this.drawProvinceArmyWithFlag_Attack(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getShiftY())) * Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID(), Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getNumOfUnits(), Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getUnitsWidth());
                                    } else {
                                        Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getToProvinceID()).getShiftY())) * Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID(), Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getNumOfUnits(), Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(j).getUnitsWidth());
                                    }
                                }
                            }
                        }

                        for(j = 0; j < Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrateSize(); ++j) {
                            if (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getToProvinceID()).getDrawProvince()) {
                                Game.this.drawProvinceArmyWithFlag_Migrate(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getToProvinceID()).getShiftY())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getNumOfUnits(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMigrate(j).getUnitsWidth());
                            }
                        }

                        for(j = 0; j < Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsSize(); ++j) {
                            if (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getDrawProvince()) {
                                if (CFG.game.getCivsAtWar(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getCivID())) {
                                    Game.this.drawProvinceArmyWithFlag_Attack(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getShiftY())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getNumOfUnits(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getUnitsWidth());
                                } else {
                                    Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getToProvinceID()).getShiftY())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getNumOfUnits(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(j).getUnitsWidth());
                                }
                            }
                        }

                        try {
                            if (!CFG.menuManager.getInGame_Plunder().getVisible()) {
                                for(j = 0; j < Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsPlunderSize(); ++j) {
                                    if (Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getDrawProvince()) {
                                        Game.this.drawProvinceArmyWithFlag_Plunder(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getNumOfUnits(), Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getUnitsWidth());
                                    }
                                }
                            } else {
                                for(j = 0; j < Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsPlunderSize(); ++j) {
                                    if (Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID() != Menu_InGame_Plunder.iProvinceID && Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getDrawProvince()) {
                                        Game.this.drawProvinceArmyWithFlag_Plunder(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getFromProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getNumOfUnits(), Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits_Plunder(j).getUnitsWidth());
                                    }
                                }

                                if (Menu_InGame_Plunder.iProvinceID >= 0) {
                                    j = CFG.menuManager.getInGame_Plunder().getMenuElement(1).getCurrent();
                                    CFG.glyphLayout.setText(CFG.fontArmy, "" + j);
                                    i = (int)CFG.glyphLayout.width;
                                    Game.this.drawProvinceArmyWithFlag_Plunder(oSB, (int)((float)(Game.this.getProvince(Menu_InGame_Plunder.iProvinceID).getCenterX() + Game.this.getProvince(Menu_InGame_Plunder.iProvinceID).getShiftX() + Game.this.getProvince(Menu_InGame_Plunder.iProvinceID).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Menu_InGame_Plunder.iProvinceID, nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), j, i);
                                }
                            }

                            if (Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0) {
                                for(j = 0; j < Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilizationsSize(); ++j) {
                                    if (Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID() != Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)) {
                                        for(i = 0; i < Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnitsPlunderSize(); ++i) {
                                            if (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits_Plunder(i).getFromProvinceID()).getDrawProvince()) {
                                                Game.this.drawProvinceArmyWithFlag_Plunder(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits_Plunder(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits_Plunder(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits_Plunder(i).getFromProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits_Plunder(i).getFromProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits_Plunder(i).getNumOfUnits(), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getMoveUnits_Plunder(i).getUnitsWidth());
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (IndexOutOfBoundsException var6) {
                        }

                        try {
                            //征兵的渲染
                            if (!CFG.menuManager.getInGame_ProvinceRecruit().getVisible() && !CFG.menuManager.getInGame_ProvinceRecruit_Instantly().getVisible()) {
                                for(j = 0; j < Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmySize(); ++j) {
                                    if (Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getDrawProvince()) {
                                        RecruitArmy_Request request = Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j);
                                        rfStrategy.INSTANCE.drawProvinceArmyWithFlag_Recruit(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getArmy()+"-"+request.iRemainTurns, Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getArmyWidth());
                                    }
                                }
                            } else {
                                for(j = 0; j < Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmySize(); ++j) {
                                    if (Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID() != Game.this.getActiveProvinceID() && Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getDrawProvince()) {
                                        RecruitArmy_Request request = Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j);
                                        rfStrategy.INSTANCE.drawProvinceArmyWithFlag_Recruit(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getArmy()+"-"+request.iRemainTurns, Game.this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getRecruitArmy(j).getArmyWidth());
                                    }
                                }

                                if (Game.this.getProvince(Game.this.getActiveProvinceID()).getDrawProvince()) {
                                    if (CFG.menuManager.getInGame_ProvinceRecruit().getVisible()) {
                                        for(RecruitArmy_Request request :  CFG.game.getCiv(Game.this.getProvince(Game.this.getActiveProvinceID()).getCivID()).lRecruitArmy){
                                            if (request.getProvinceID() == Game.this.getActiveProvinceID()){
                                                int nArmy = Math.min((int) (request.iFirstArmy*1.25f),CFG.gameAction.getRecruitableArmy(Game.this.getActiveProvinceID()));
                                                CFG.menuManager.getInGame_ProvinceRecruit().getMenuElement(2).setMax(nArmy);
                                                break;
                                            }
                                        }
                                        j = CFG.menuManager.getInGame_ProvinceRecruit().getMenuElement(2).getCurrent();
                                        CFG.glyphLayout.setText(CFG.fontArmy, "" + j);
                                        i = (int)CFG.glyphLayout.width;
                                        Game.this.drawProvinceArmyWithFlag_Recruit(oSB, (int)((float)(Game.this.getProvince(Game.this.getActiveProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getActiveProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getActiveProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getActiveProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), j, i);
                                    } else if (CFG.menuManager.getInGame_ProvinceRecruit_Instantly().getVisible()) {
                                        j = CFG.menuManager.getInGame_ProvinceRecruit_Instantly().getMenuElement(2).getCurrent();
                                        CFG.glyphLayout.setText(CFG.fontArmy, "" + j);
                                        i = (int)CFG.glyphLayout.width;
                                        Game.this.drawProvinceArmyWithFlag_Recruit(oSB, (int)((float)(Game.this.getProvince(Game.this.getActiveProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getActiveProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getActiveProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getActiveProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), j, i);
                                    }
                                }
                            }

                            if (Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0) {
                                for(j = 0; j < Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilizationsSize(); ++j) {
                                    if (Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID() != Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)) {
                                        for(i = 0; i < Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmySize(); ++i) {
                                            if (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmy(i).getProvinceID()).getDrawProvince()) {
                                                Game.this.drawProvinceArmyWithFlag_Recruit(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmy(i).getProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmy(i).getProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmy(i).getProvinceID()).getTranslateProvincePosX()) * nScale), Game.this.getDrawProvinceArmy_EndPosY(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmy(i).getProvinceID(), nScale) + (CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2) / 2 + CFG.ARMY_BG_EXTRA_HEIGHT, Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmy(i).getArmy(), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(j)).getRecruitArmy(i).getArmyWidth());
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (IndexOutOfBoundsException var5) {
                        }

                    }
                };
            }
        } else if (CFG.SPECTATOR_MODE) {
            this.drawMoveUnitsArmy = new DrawMoveUnitsArmy() {
                public void drawMoveUnitsArmy(SpriteBatch oSB, float nScale) {
                    for(int j = 1; j < Game.this.getCivsSize(); ++j) {
                        if (Game.this.getCiv(j).getNumOfProvinces() > 0) {
                            for(int i = 0; i < Game.this.getCiv(j).getMoveUnitsSize(); ++i) {
                                if (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getDrawProvince()) {
                                    Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(j).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(j).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(j).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), j, Game.this.getCiv(j).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(j).getMoveUnits(i).getUnitsWidth());
                                }
                            }
                        }
                    }

                }
            };
        } else {
            this.drawMoveUnitsArmy = new DrawMoveUnitsArmy() {
                public void drawMoveUnitsArmy(SpriteBatch oSB, float nScale) {
                    int i;
                    int ix;
                    if (Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0) {
                        for(i = 0; i < Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilizationsSize(); ++i) {
                            if (Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i) != Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                                for(ix = 0; ix < Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnitsSize(); ++ix) {
                                    if ((Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID() == Game.this.getActiveProvinceID() || Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID() == Game.this.getActiveProvinceID() || Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID() == CFG.chosenProvinceID || Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID() == CFG.chosenProvinceID) && (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID()).getDrawProvince())) {
                                        Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getToProvinceID()).getShiftY())) * Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getNumOfUnits(), Game.this.getCiv(Game.this.getAlliance(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID()).getCivilization(i)).getMoveUnits(ix).getUnitsWidth());
                                    }
                                }
                            }
                        }
                    }

                    for(i = CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.size() - 1; i >= 0; --i) {
                        for(ix = 0; ix < Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnitsSize(); ++ix) {
                            if (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getToProvinceID()).getDrawProvince()) {
                                Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getToProvinceID()).getShiftY())) * Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), ((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID, Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getNumOfUnits(), Game.this.getCiv(((Vassal_GameData)CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).civGameData.lVassals.get(i)).iCivID).getMoveUnits(ix).getUnitsWidth());
                            }
                        }
                    }

                    if (CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID() != Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                        for(i = 0; i < Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnitsSize(); ++i) {
                            if (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getToProvinceID()).getDrawProvince()) {
                                Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID(), Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(CFG.game.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID()).getMoveUnits(i).getUnitsWidth());
                            }
                        }
                    }

                    for(i = 0; i < Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsSize(); ++i) {
                        if ((Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID() == Game.this.getActiveProvinceID() || Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID() == Game.this.getActiveProvinceID() || Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID() == CFG.chosenProvinceID || Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID() == CFG.chosenProvinceID) && (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getDrawProvince() || Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getDrawProvince())) {
                            Game.this.drawProvinceArmyWithFlag(oSB, (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX() + (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getTranslateProvincePosX() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getCenterX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getShiftX() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getTranslateProvincePosX())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F)) * nScale), (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getShiftY() - (int)((float)(Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID()).getShiftY() - (Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getCenterY() + Game.this.getProvince(Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID()).getShiftY())) * Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getMoveUnitsLine().getMovingPercentage() / 2.0F) + CFG.map.getMapCoordinates().getPosY()) * nScale), Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getNumOfUnits(), Game.this.getCiv(Game.this.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getUnitsWidth());
                        }
                    }

                }
            };
        }

    }

    protected final void drawMoveUnitsArmy(SpriteBatch oSB, float nScale) {
        try {
            this.drawMoveUnitsArmy.drawMoveUnitsArmy(oSB, nScale);
        } catch (NullPointerException var4) {
            NullPointerException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            this.updateDrawMoveUnitsArmy();
        }

    }

    protected final void addHighlightedProvince_MoveUnits_Line(int fromProvinceID, int toProvinceID) {
        this.lHighlightedProvinces_MoveUnits_Lines.add(new MoveUnits_Line_Highlighted(fromProvinceID, toProvinceID));
    }

    protected final void addHighlightedProvince_MoveUnits_Line_Migrate(int fromProvinceID, int toProvinceID) {
        this.lHighlightedProvinces_MoveUnits_Lines.add(new MoveUnits_Line_MigrateHighlighted(fromProvinceID, toProvinceID));
    }

    protected final boolean inViewY(int nProvinceID) {
        return (float)(-CFG.map.getMapCoordinates().getPosY()) + (float)CFG.GAME_HEIGHT / CFG.map.getMapScale().getCurrentScale() >= (float)this.getProvince(nProvinceID).getMinY() && -CFG.map.getMapCoordinates().getPosY() <= this.getProvince(nProvinceID).getMaxY();
    }

    protected final boolean inViewX(int nProvinceID) {
        return (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)(this.getProvince(nProvinceID).getMinX() + CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX()) && -CFG.map.getMapCoordinates().getPosX() <= this.getProvince(nProvinceID).getMaxX() + CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX();
    }

    protected final boolean inViewX2(int nProvinceID) {
        return (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)this.getProvince(nProvinceID).getMinX() && -CFG.map.getMapCoordinates().getPosX() <= this.getProvince(nProvinceID).getMaxX();
    }

    protected final boolean inViewXBelowZero(int nProvinceID) {
        return (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)(this.getProvince(nProvinceID).getMinX() + CFG.map.getMapBG().getWidth()) && -CFG.map.getMapCoordinates().getPosX() <= this.getProvince(nProvinceID).getMaxX() + CFG.map.getMapBG().getWidth();
    }

    protected final boolean inViewY(int nMinY, int nMaxY) {
        return (float)(-CFG.map.getMapCoordinates().getPosY()) + (float)CFG.GAME_HEIGHT / CFG.map.getMapScale().getCurrentScale() >= (float)nMinY && -CFG.map.getMapCoordinates().getPosY() <= nMaxY;
    }

    protected final boolean inViewX(int nMinX, int nMaxX) {
        return (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)(nMinX + CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX()) && -CFG.map.getMapCoordinates().getPosX() <= nMaxX + CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX();
    }

    protected final boolean inViewX2(int nMinX, int nMaxX) {
        return (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)nMinX && -CFG.map.getMapCoordinates().getPosX() <= nMaxX;
    }

    protected final boolean inViewXBelowZero(int nMinX, int nMaxX) {
        return (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale() >= (float)(nMinX + CFG.map.getMapBG().getWidth()) && -CFG.map.getMapCoordinates().getPosX() <= nMaxX + CFG.map.getMapBG().getWidth();
    }

    protected final boolean inViewY_WholeRegion(int nMinY, int nMaxY) {
        return nMinY >= -CFG.map.getMapCoordinates().getPosY() && (float)nMaxY <= (float)(-CFG.map.getMapCoordinates().getPosY()) + (float)CFG.GAME_HEIGHT / CFG.map.getMapScale().getCurrentScale();
    }

    protected final boolean inViewX_WholeRegion(int nMinX, int nMaxX) {
        return nMinX + CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX() >= -CFG.map.getMapCoordinates().getPosX() && (float)(nMaxX + CFG.map.getMapCoordinates().getSecondSideOfMap_MoveX()) <= (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale();
    }

    protected final boolean inViewX_WholeRegion2(int nMinX, int nMaxX) {
        return nMinX >= -CFG.map.getMapCoordinates().getPosX() && (float)nMaxX <= (float)(-CFG.map.getMapCoordinates().getPosX()) + (float)CFG.GAME_WIDTH / CFG.map.getMapScale().getCurrentScale();
    }

    protected final void actionMoveUnits() {
    }

    protected final int getActiveCivID() {
        return this.getActiveProvinceID() >= 0 ? this.getPlayer(CFG.PLAYER_TURNID).getCivID() : 0;
    }

    protected final void setProvinceID_PPM(int nPosX, int nPosY) {
        int nNewChosenProvinceID = this.setProvinceID_HoverAProvince((int)((float)nPosX / CFG.map.getMapScale().getCurrentScale()), (int)((float)nPosY / CFG.map.getMapScale().getCurrentScale()));
        if (!DiplomacyManager.canMoveToNaighbooringProvince(nNewChosenProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
            this.resetRegroupArmyData();
            if (!CFG.menuManager.getVisible_InGame_ProvinceAction()) {
                CFG.game.checkProvinceActionMenu();
            }

        } else {
            if (nNewChosenProvinceID >= 0 && CFG.game.getActiveProvinceID() != nNewChosenProvinceID) {
                if (CFG.chosenProvinceID == nNewChosenProvinceID) {
                    CFG.menuManager.getInGame_ProvinceRegroupArmy_ConfirmMove();
                    CFG.soundsManager.playSound(SoundsManager.SOUND_MOVE_REGROUP);
                    return;
                }

                if (CFG.chooseProvinceMode || !CFG.regroupArmyMode) {
                    this.resetChooseProvinceData();
                }

                CFG.regroupArmyMode = true;
                this.setCurrentRegroupArmyID(nNewChosenProvinceID);
                this.lTIME_HIGHLIGHTED_CITIES = System.currentTimeMillis();
                CFG.soundsManager.playSound(SoundsManager.SOUND_CLICK, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
            }

            try {
                if (this.currentRegroupArmy.getRouteSize() == 0) {
                    this.resetRegroupArmyData();
                    if (!CFG.menuManager.getVisible_InGame_ProvinceAction()) {
                        CFG.game.checkProvinceActionMenu();
                    }
                } else if (!CFG.menuManager.getVisible_InGame_ProvinceRegroupArmy()) {
                    CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                    CFG.menuManager.setVisible_InGame_ProvinceRegroupArmy(true);
                }
            } catch (NullPointerException var5) {
                NullPointerException ex = var5;
                if (CFG.LOGS) {
                    CFG.exceptionStack(ex);
                }
            }

        }
    }

    protected final void setProvinceID(int nPosX, int nPosY) {
        int i;
        if (CFG.chooseProvinceMode) {
            for(i = 0; i < this.iHighlightedProvincesSize; ++i) {
                if (this.pathContains((Integer)this.lHighlightedProvinces.get(i), (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))), -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                    this.setChosenProvinceID((Integer)this.lHighlightedProvinces.get(i));
                    return;
                }
            }

            if (Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))) + (float)(500 * CFG.map.getMapBG().getMapScale()) / CFG.map.getMapScale().getCurrentScale() > (float)CFG.map.getMapBG().getWidth()) {
                for(i = 0; i < this.iHighlightedProvincesSize; ++i) {
                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getBelowZero() && this.pathContains((Integer)this.lHighlightedProvinces.get(i), (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))) - CFG.map.getMapBG().getWidth(), -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                        this.setChosenProvinceID((Integer)this.lHighlightedProvinces.get(i));
                        return;
                    }
                }
            }

            if (this.getProvince(this.getActiveProvinceID()).getLevelOfPort() > 0) {
                for(i = 0; i < this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvincesSize(); ++i) {
                    if (this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i)).getBelowZero() && this.pathContains(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i), (int)(Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))) - (float)CFG.map.getMapBG().getWidth()), -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                        this.setChosenProvinceID(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i));
                        return;
                    }
                }
            }

            if (this.pathContains(this.getActiveProvinceID(), (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))), -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                if (CFG.chosenProvinceID < 0) {
                    this.setActiveProvinceID(this.getActiveProvinceID());
                    this.resetChooseProvinceData();
                    if (!CFG.chooseProvinceMode) {
                        this.setProvinceID(nPosX, nPosY);
                    }

                    this.checkProvinceActionMenu();
                }

                return;
            }

            if (CFG.chosenProvinceID < 0) {
                this.setActiveProvinceID(this.getActiveProvinceID());
                this.resetChooseProvinceData();
                if (!CFG.chooseProvinceMode) {
                    this.setProvinceID(nPosX, nPosY);
                }

                this.checkProvinceActionMenu();
            }
        } else if (CFG.regroupArmyMode) {
            i = this.setProvinceID_HoverAProvince(nPosX, nPosY);
            if (i >= 0) {
                this.setCurrentRegroupArmyID(i);
                this.lTIME_HIGHLIGHTED_CITIES = System.currentTimeMillis();
            }
        } else {
            i = 0;
            int tPosX;
            for(tPosX = 0; i < this.iProvincesSize; ++i) {
                tPosX = (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX)));
                if (this.getProvince(i).getMinX() <= tPosX && this.getProvince(i).getMaxX() >= tPosX && this.getProvince(i).getMinY() <= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.getProvince(i).getMaxY() >= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.pathContains(i, tPosX, -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                    if (i != this.iActiveProvince) {
                        this.resetLastActiveProvince();
                        this.setActiveProvinceID(i);
                    }

                    return;
                }
            }

            if (Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))) + (float)(-MAX_BELOW_ZERO_POINT_X * CFG.map.getMapBG().getMapScale()) / CFG.map.getMapScale().getCurrentScale() > (float)CFG.map.getMapBG().getWidth()) {
                i = 0;

                for(tPosX = 0; i < this.iProvincesSize; ++i) {
                    if (this.getProvince(i).getBelowZero()) {
                        tPosX = (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX)));
                        if (this.getProvince(i).getMinX() <= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(i).getMaxX() >= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(i).getMinY() <= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.getProvince(i).getMaxY() >= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.pathContains(i, tPosX - CFG.map.getMapBG().getWidth(), -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                            if (i != this.iActiveProvince) {
                                this.resetLastActiveProvince();
                                this.setActiveProvinceID(i);
                            }

                            return;
                        }
                    }
                }
            }

            this.resetActiveProvincesINFO();
        }

    }

    protected final int setProvinceID_HoverAProvince(int nPosX, int nPosY) {
        int i = 0;

        for(int tPosX; i < this.iProvincesSize; ++i) {
            tPosX = (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX)));
            if (this.getProvince(i).getMinX() <= tPosX && this.getProvince(i).getMaxX() >= tPosX && this.getProvince(i).getMinY() <= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.getProvince(i).getMaxY() >= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.pathContains(i, tPosX, -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                return i;
            }
        }

        if (Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))) + (float)(-MAX_BELOW_ZERO_POINT_X * CFG.map.getMapBG().getMapScale()) / CFG.map.getMapScale().getCurrentScale() > (float)CFG.map.getMapBG().getWidth()) {
            i = 0;

            for(int tPosX; i < this.iProvincesSize; ++i) {
                if (this.getProvince(i).getBelowZero()) {
                    tPosX = (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX)));
                    if (this.getProvince(i).getMinX() <= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(i).getMaxX() >= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(i).getMinY() <= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.getProvince(i).getMaxY() >= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.pathContains(i, tPosX - CFG.map.getMapBG().getWidth(), -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                        return i;
                    }
                }
            }
        }

        return -1;
    }

    protected final boolean setProvinceID_IsMouseOverAProvinceID(int nPosX, int nPosY, int nProvinceID) {
        int tPosX = (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX)));
        if (this.getProvince(nProvinceID).getMinX() <= tPosX && this.getProvince(nProvinceID).getMaxX() >= tPosX && this.getProvince(nProvinceID).getMinY() <= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.getProvince(nProvinceID).getMaxY() >= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.pathContains(nProvinceID, tPosX, -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
            return true;
        } else {
            if (Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX))) + (float)(-MAX_BELOW_ZERO_POINT_X * CFG.map.getMapBG().getMapScale()) / CFG.map.getMapScale().getCurrentScale() > (float)CFG.map.getMapBG().getWidth() && this.getProvince(nProvinceID).getBelowZero()) {
                tPosX = (int)Math.abs(this.checkPosOfClickX((float)(CFG.map.getMapCoordinates().getPosX() - nPosX)));
                if (this.getProvince(nProvinceID).getMinX() <= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(nProvinceID).getMaxX() >= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(nProvinceID).getMinY() <= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.getProvince(nProvinceID).getMaxY() >= -CFG.map.getMapCoordinates().getPosY() + nPosY && this.pathContains(nProvinceID, tPosX - CFG.map.getMapBG().getWidth(), -CFG.map.getMapCoordinates().getPosY() + nPosY)) {
                    return true;
                }
            }

            return false;
        }
    }

    protected final int setProvinceID_Point(int nPosX, int nPosY) {
        int i;
        for(i = 0; i < this.iProvincesSize; ++i) {
            if (this.getProvince(i).getMinX() <= nPosX && this.getProvince(i).getMaxX() >= nPosX && this.getProvince(i).getMinY() <= nPosY && this.getProvince(i).getMaxY() >= nPosY && this.pathContains(i, nPosX, nPosY)) {
                return i;
            }
        }

        if (Math.abs(this.checkPosOfClickX((float)nPosX)) + (float)(-MAX_BELOW_ZERO_POINT_X * CFG.map.getMapBG().getMapScale()) / CFG.map.getMapScale().getCurrentScale() > (float)CFG.map.getMapBG().getWidth()) {
            i = 0;

            for(int tPosX; i < this.iProvincesSize; ++i) {
                if (this.getProvince(i).getBelowZero()) {
                    tPosX = (int)Math.abs(this.checkPosOfClickX((float)nPosX));
                    if (this.getProvince(i).getMinX() <= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(i).getMaxX() >= tPosX - CFG.map.getMapBG().getWidth() && this.getProvince(i).getMinY() <= nPosY && this.getProvince(i).getMaxY() >= nPosY && this.pathContains(i, tPosX - CFG.map.getMapBG().getWidth(), nPosY)) {
                        return i;
                    }
                }
            }
        }

        return -1;
    }

    protected final boolean pathContains(int nProvinceID, int nPosX, int nPosY) {
        boolean output = false;
        int i = 0;
        int iSize = this.getProvince(nProvinceID).getPointsSize();

        for(int j = iSize - 1; i < iSize; j = i++) {
            if (this.getProvince(nProvinceID).getPointsY(i) > nPosY != this.getProvince(nProvinceID).getPointsY(j) > nPosY && nPosX < (this.getProvince(nProvinceID).getPointsX(j) - this.getProvince(nProvinceID).getPointsX(i)) * (nPosY - this.getProvince(nProvinceID).getPointsY(i)) / (this.getProvince(nProvinceID).getPointsY(j) - this.getProvince(nProvinceID).getPointsY(i)) + this.getProvince(nProvinceID).getPointsX(i)) {
                output = !output;
            }
        }

        return output;
    }

    private final float checkPosOfClickX(float nPosX) {
        if (-nPosX > (float)CFG.map.getMapBG().getWidth()) {
            while(-nPosX > (float)CFG.map.getMapBG().getWidth()) {
                nPosX += (float)CFG.map.getMapBG().getWidth();
            }
        } else if (nPosX > 0.0F) {
            while(nPosX > 0.0F) {
                nPosX -= (float)CFG.map.getMapBG().getWidth();
            }
        }

        return nPosX;
    }

    protected final void resetRegroupArmyData() {
        this.resetActiveProvincesINFO();
        CFG.menuManager.setVisible_InGame_ActionInfo(false);
        CFG.menuManager.setVisible_InGame_ProvinceRegroupArmy(false);
        this.currentRegroupArmy = null;
    }

    protected final void checkProvinceActionMenu() {
        if (CFG.SPECTATOR_MODE) {
            CFG.menuManager.setVisible_InGame_ProvinceAction(false);
            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
        } else if (this.getActiveProvinceID() >= 0) {
            if (CFG.gameAction.getActiveTurnState() == TurnStates.INPUT_ORDERS && !CFG.menuManager.getVisible_InGame_FlagAction()) {
                if (!CFG.menuManager.getInGame_ProvinceRecruit_Visible() && !CFG.menuManager.getInGame_ProvinceDisband_Visible()) {
                    if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0) {
                        if (CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() && !CFG.gameAction.controlsArmyInProvince(CFG.game.getActiveProvinceID()) && !CFG.gameAction.isMovingArmyFromProvince(CFG.game.getActiveProvinceID())) {
                            if (!CFG.game.getProvince(CFG.game.getActiveProvinceID()).getSeaProvince() && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID() == 0 && Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES) {
                                if (CFG.gameAction.canColonizieNeutral_Tech(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                    CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                    if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                    } else {
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                    }
                                } else {
                                    CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                    CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                                    if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                    } else {
                                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                    }
                                }
                            } else {
                                CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                            }
                        } else {
                            CFG.menuManager.setVisible_InGame_ProvinceAction(true);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                        }
                    } else if (Game_Calendar.getColonizationOfWastelandIsEnabled()) {
                        if (CFG.gameAction.canColonizieWasteland_Tech(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                            CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                            if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                            } else {
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                            }
                        } else {
                            CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                            if (CFG.gameAction.canColonizieWasteland_BorderOrArmy(CFG.game.getActiveProvinceID(), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                            } else {
                                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_BorderOrArmy(CFG.FOG_OF_WAR < 2 || CFG.game.getPlayer(CFG.PLAYER_TURNID).getMetProvince(CFG.game.getActiveProvinceID()));
                            }
                        }
                    } else {
                        CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
                        CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                    }
                }
            } else {
                CFG.menuManager.setVisible_InGame_ProvinceAction(false);
                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
                CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
            }
        } else {
            CFG.menuManager.setVisible_InGame_ProvinceAction(false);
            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize(false);
            CFG.menuManager.setVisible_InGame_ProvinceAction_Colonize_TechRequired(false);
        }

    }

    protected final void resetChooseProvinceData() {
        this.resetActiveProvincesINFO();
        CFG.menuManager.setVisible_InGame_ActionInfo(false);
        CFG.menuManager.setVisible_InGame_ProvinceMoveUnits(false);
        this.enableHighlightedProvinces_Percentage();
        this.highlightedProvinceBorder_BackAnimation = true;
        this.lDashedLineTime_Percentage_HighlitedProvinceBorder = System.currentTimeMillis();
        this.highlightedProvinceBorder_Update = true;
        this.HIGHLIGHTED_CITIES_DISABLE_ANIMATION = true;
        this.lTIME_HIGHLIGHTED_CITIES = System.currentTimeMillis();
    }

    protected final void resetChooseProvinceData_Immediately() {
        this.disableHighlightedProvinces();
        this.lHighlightedProvinces.clear();
        this.iHighlightedProvincesSize = 0;
        CFG.menuManager.setVisible_InGame_ActionInfo(false);
        CFG.menuManager.setVisible_InGame_ProvinceMoveUnits(false);
        this.highlightedProvinceBorder_Update = false;
        CFG.gameAction.updateInGame_ProvinceInfo();
    }

    protected final void setChosenProvinceID(int nProvinceID) {
        if (CFG.migrateMode) {
            CFG.gameAction.hideAllViews();
            CFG.menuManager.rebuildInGame_Migrate(CFG.game.getActiveProvinceID(), nProvinceID);
            this.resetChooseProvinceData_Immediately();
            CFG.game.setActiveProvinceID(nProvinceID);
        } else {
            if (CFG.chosenProvinceID < 0) {
                CFG.gameAction.hideAllViews();
                CFG.menuManager.getInGame_ProvinceMoveUnits_Slider().setMax(this.getProvince(this.getActiveProvinceID()).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
                CFG.menuManager.getInGame_ProvinceMoveUnits_Slider().setCurrent(this.getProvince(this.getActiveProvinceID()).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
                CFG.menuManager.setVisible_InGame_ProvinceMoveUnits(true);
            } else if (CFG.chosenProvinceID == nProvinceID && CFG.menuManager.getInGame_ProvinceMoveUnits_Visible()) {
                CFG.menuManager.getInGame_ProvinceMoveUnits_Confrim();
                CFG.soundsManager.playSound(SoundsManager.SOUND_MOVE_ARMY);
                CFG.map.getMapTouchManager().setActionDownTime(0L);
                return;
            }

            CFG.chosenProvinceID = nProvinceID;
            this.updateProvinceNameWidth(CFG.chosenProvinceID);
            boolean tFound = false;

            for(int i = 0; i < this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnitsSize(); ++i) {
                if (this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getFromProvinceID() == this.getActiveProvinceID() && this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getToProvinceID() == CFG.chosenProvinceID) {
                    CFG.menuManager.getInGame_ProvinceMoveUnits_Slider().setMax(this.getProvince(this.getActiveProvinceID()).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) + this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getNumOfUnits());
                    CFG.menuManager.getInGame_ProvinceMoveUnits_Slider().setCurrent(this.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMoveUnits(i).getNumOfUnits());
                    tFound = true;
                    break;
                }
            }

            if (!tFound) {
                CFG.menuManager.getInGame_ProvinceMoveUnits_Slider().setMax(this.getProvince(this.getActiveProvinceID()).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
                CFG.menuManager.getInGame_ProvinceMoveUnits_Slider().setCurrent(this.getProvince(this.getActiveProvinceID()).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
            }

            this.currentMoveUnitsLine = new MoveUnits_Line_Current(this.getActiveProvinceID(), nProvinceID);
            CFG.gameAction.updateInGame_ProvinceInfo();
            CFG.menuManager.setVisible_InGame_ActionInfo_Move();
        }

    }

    protected final void setCurrentRegroupArmyID(int nToProvinceID) {
        if (CFG.chosenProvinceID < 0) {
            CFG.gameAction.hideAllViews();
            CFG.menuManager.getInGame_RegroupArmy_Slider().setMax(this.getProvince(this.getActiveProvinceID()).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
            CFG.menuManager.getInGame_RegroupArmy_Slider().setCurrent(this.getProvince(this.getActiveProvinceID()).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()));
            CFG.menuManager.setVisible_InGame_ProvinceRegroupArmy(true);
        }

        this.currentRegroupArmy = null;
        if (!DiplomacyManager.canMoveToNaighbooringProvince(nToProvinceID, CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
            CFG.gameAction.hideAllViews();
            this.lCurrentRegroupArmyLine.clear();
            CFG.chosenProvinceID = -1;
            CFG.menuManager.setVisible_InGame_ActionInfo_RegroupArmy();
        } else {
            this.currentRegroupArmy = new RegroupArmy_Data(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), this.getActiveProvinceID(), nToProvinceID);
            if (this.currentRegroupArmy.getRouteSize() > 0) {
                CFG.chosenProvinceID = nToProvinceID;
                this.lCurrentRegroupArmyLine.clear();
                this.lCurrentRegroupArmyLine = new ArrayList();
                this.lCurrentRegroupArmyLine.add(new MoveUnits_Line_Current(this.currentRegroupArmy.getFromProvinceID(), this.currentRegroupArmy.getRoute(0)));

                for(int i = 0; i < this.currentRegroupArmy.getRouteSize() - 1; ++i) {
                    this.lCurrentRegroupArmyLine.add(new MoveUnits_Line_Highlighted(this.currentRegroupArmy.getRoute(i), this.currentRegroupArmy.getRoute(i + 1)));
                }

                this.updateProvinceNameWidth(CFG.chosenProvinceID);
                CFG.gameAction.updateInGame_ProvinceInfo();
                CFG.menuManager.setVisible_InGame_ActionInfo_RegroupArmy_Move();
            } else {
                CFG.gameAction.hideAllViews();
                this.lCurrentRegroupArmyLine.clear();
                CFG.chosenProvinceID = -1;
                CFG.menuManager.setVisible_InGame_ActionInfo_RegroupArmy();
            }

        }
    }

    protected final void autoBuildChooseProvinceMode(boolean force) {
        if (CFG.gameAction.getActiveTurnState() == TurnStates.INPUT_ORDERS && !CFG.chooseProvinceMode && CFG.map.getMapScale().getCurrentScale() >= 1.0F && (CFG.activeProvince_BEFORE != this.getActiveProvinceID() && !CFG.menuManager.getInGame_ProvinceBuild_Visible() || force) && (CFG.viewsManager.getActiveViewID() < 0 || CFG.viewsManager.getActiveView().canMoveArmy) && !this.getProvince(this.getActiveProvinceID()).getSeaProvince() && this.getProvince(this.getActiveProvinceID()).getWasteland() < 0 && CFG.gameAction.controlsArmyInProvince(this.getActiveProvinceID())) {
            this.autoChooseProvinceMode(this.getActiveProvinceID());
        }

    }

    private final void autoChooseProvinceMode(int nProvinceID) {
        if (!CFG.regroupArmyMode && !CFG.menuManager.getVisible_InGame_FlagAction()) {
            this.currentMoveUnitsLine = null;
            if (this.getActiveProvinceID() >= 0) {
                CFG.activeCivilizationArmyID = 0;
                if (!CFG.SPECTATOR_MODE && CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() != CFG.game.getProvince(this.getActiveProvinceID()).getCivID()) {
                    for(int i = 1; i < CFG.game.getProvince(this.getActiveProvinceID()).getCivsSize(); ++i) {
                        if (CFG.game.getProvince(this.getActiveProvinceID()).getCivID(i) == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                            CFG.activeCivilizationArmyID = i;
                            break;
                        }
                    }
                }

                this.highlightedProvinceBorder_BackAnimation = false;
                CFG.chooseProvinceMode = true;
                CFG.chosenProvinceID = -1;
                this.updateHighlight_MoveUnitsProvinces(nProvinceID);
            }
        }
    }

    protected final void chooseProvinceMode() {
        if (CFG.regroupArmyMode) {
            this.resetRegroupArmyData();
        }

        this.autoChooseProvinceMode(this.getActiveProvinceID());
        if (this.getActiveProvinceID() >= 0) {
            CFG.menuManager.setVisible_InGame_ActionInfo_ChooseProvince();
            this.HIGHLIGHTED_CITIES_DISABLE_ANIMATION = false;
            this.lTIME_HIGHLIGHTED_CITIES = System.currentTimeMillis();
        }
    }

    protected final void regroupArmyMode() {
        CFG.regroupArmyMode = true;
        CFG.chosenProvinceID = -1;
        CFG.menuManager.setVisible_InGame_ActionInfo_RegroupArmy();
    }

    private final void resetActiveProvincesINFO() {
        this.lHighlightedProvinces_MoveUnits_Lines.clear();
        this.lCurrentRegroupArmyLine.clear();
        this.currentMoveUnitsLine = null;
        if (CFG.chooseProvinceMode) {
            CFG.chooseProvinceMode = false;
        }

        if (CFG.regroupArmyMode) {
            CFG.regroupArmyMode = false;
        }

        CFG.migrateMode = false;
        CFG.chosenProvinceID = -1;
    }

    protected final void resetLastActiveProvince() {
        if (this.iHighlightedProvincesSize > 0) {
            this.disableHighlightedProvinces();
            this.lHighlightedProvinces.clear();
            this.iHighlightedProvincesSize = 0;
        }

        this.lHighlightedProvinces_MoveUnits_Lines.clear();
        this.lCurrentRegroupArmyLine.clear();
        this.currentMoveUnitsLine = null;
    }

    protected final void addHighlightProvince_SelectProvinceMode(int nProvinceID) {
        this.lHighlightedProvinces.add(nProvinceID);
        this.iHighlightedProvincesSize = this.lHighlightedProvinces.size();
        Gdx.app.log("AoC", "" + this.lHighlightedProvinces.size());
        this.fDashedLine_Percentage_HighlitedProvinceBorder = 5.0F;
        this.lDashedLineTime_Percentage_HighlitedProvinceBorder = System.currentTimeMillis();
        this.highlightedProvinceBorder_Update = true;
        this.highlightedProvince_AnimationData.resetData();
        this.enableHighlightedProvinces_Percentage();
    }

    protected final void updateHighlight_MoveUnitsProvinces(int nProvinceID) {
        if (this.iHighlightedProvincesSize > 0) {
            this.disableHighlightedProvinces();
            this.lHighlightedProvinces.clear();
            this.iHighlightedProvincesSize = 0;
        }

        this.lHighlightedProvinces_MoveUnits_Lines.clear();
        int i;
        if (CFG.game.getProvince(nProvinceID).getSeaProvince()) {
            for(i = 0; i < this.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if ((CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getSeaProvince() || CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getWasteland() < 0 && (CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() == 0 || CFG.game.getCiv(CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() || CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()).getAllianceID() || CFG.game.getMilitaryAccess(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()) > 0 || (int)CFG.game.getCivRelation_OfCivB(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()) == -100) && (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= CFG.gameAction.costOfMoveArmy(nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) || CFG.gameAction.getIsFreeMove(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i)))) && (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= CFG.gameAction.costOfMoveArmy(nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) || CFG.gameAction.getIsFreeMove(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i))) && DiplomacyManager.canMoveToNaighbooringProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                    this.lHighlightedProvinces.add(this.getProvince(nProvinceID).getNeighboringProvinces(i));
                    this.addHighlightedProvince_MoveUnits_Line(nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i));
                }
            }
        } else if (CFG.migrateMode) {
            for(i = 0; i < this.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (uncivilizedCanMigrate(this.getProvince(nProvinceID).getNeighboringProvinces(i), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                    this.lHighlightedProvinces.add(this.getProvince(nProvinceID).getNeighboringProvinces(i));
                    this.addHighlightedProvince_MoveUnits_Line_Migrate(nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i));
                }
            }
        } else if (CFG.game.getProvince(nProvinceID).getArmyCivID(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) > 0) {
            for(i = 0; i < this.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getWasteland() < 0 && (CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() == 0 || CFG.game.getCiv(CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()).getPuppetOfCivID() == CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID() || CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getPuppetOfCivID() == CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID() || CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() > 0 && CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getAllianceID() == CFG.game.getCiv(CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()).getAllianceID() || CFG.game.getMilitaryAccess(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()) > 0 || (int)CFG.game.getCivRelation_OfCivB(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), CFG.game.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getCivID()) == -100) && (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= CFG.gameAction.costOfMoveArmy(nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) || CFG.gameAction.getIsFreeMove(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i))) && DiplomacyManager.canMoveToNaighbooringProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())) {
                    this.lHighlightedProvinces.add(this.getProvince(nProvinceID).getNeighboringProvinces(i));
                    this.addHighlightedProvince_MoveUnits_Line(nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i));
                }
            }

            if (this.getProvince(nProvinceID).getLevelOfPort() > 0) {
                for(i = 0; i < this.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); ++i) {
                    if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getMovePoints() >= CFG.gameAction.costOfMoveArmy(nProvinceID, this.getProvince(nProvinceID).getNeighboringSeaProvinces(i), CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) || CFG.gameAction.getIsFreeMove(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), nProvinceID, this.getProvince(nProvinceID).getNeighboringSeaProvinces(i))) {
                        this.lHighlightedProvinces.add(this.getProvince(nProvinceID).getNeighboringSeaProvinces(i));
                        this.addHighlightedProvince_MoveUnits_Line(nProvinceID, this.getProvince(nProvinceID).getNeighboringSeaProvinces(i));
                    }
                }
            }
        } else {
            for(i = 0; i < this.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (CFG.gameAction.getIsFreeMove(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i))) {
                    this.lHighlightedProvinces.add(this.getProvince(nProvinceID).getNeighboringProvinces(i));
                    this.addHighlightedProvince_MoveUnits_Line(nProvinceID, this.getProvince(nProvinceID).getNeighboringProvinces(i));
                }
            }

            if (this.getProvince(nProvinceID).getLevelOfPort() > 0) {
                for(i = 0; i < this.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); ++i) {
                    if (CFG.gameAction.getIsFreeMove(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), nProvinceID, this.getProvince(nProvinceID).getNeighboringSeaProvinces(i))) {
                        this.lHighlightedProvinces.add(this.getProvince(nProvinceID).getNeighboringSeaProvinces(i));
                        this.addHighlightedProvince_MoveUnits_Line(nProvinceID, this.getProvince(nProvinceID).getNeighboringSeaProvinces(i));
                    }
                }
            }
        }

        this.iHighlightedProvincesSize = this.lHighlightedProvinces.size();
        this.fDashedLine_Percentage_HighlitedProvinceBorder = 5.0F;
        this.lDashedLineTime_Percentage_HighlitedProvinceBorder = System.currentTimeMillis();
        this.highlightedProvinceBorder_Update = true;
        this.highlightedProvince_AnimationData.resetData();
        this.enableHighlightedProvinces_Percentage();
        this.lTIME_HIGHLIGHTED_CITIES = System.currentTimeMillis();
        this.HIGHLIGHTED_CITIES_DISABLE_ANIMATION = false;
    }

    private final void disableHighlightedProvinces() {
        int i;
        for(i = 0; i < this.iHighlightedProvincesSize; ++i) {
            int j;
            boolean updatePB;
            int k;
            if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getSeaProvince()) {
                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvincesSize(); ++j) {
                    updatePB = true;

                    for(k = 0; k < this.iHighlightedProvincesSize; ++k) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) == (Integer)this.lHighlightedProvinces.get(k)) {
                            updatePB = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) != this.getActiveProvinceID() && updatePB) {
                        if (this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getSeaProvince()) {
                            if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                                this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersSeaBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorderSeaBySea();
                            } else {
                                this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersSeaBySea((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorderSeaBySea();
                            }
                        } else if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                            this.removeDrawProvinceBorder_LandBySea((Integer)this.lHighlightedProvinces.get(i), this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea_ID(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)));
                        } else {
                            this.removeDrawProvinceBorder_LandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j), this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersLandBySea_ID((Integer)this.lHighlightedProvinces.get(i)));
                        }
                    }
                }
            } else {
                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvincesSize(); ++j) {
                    updatePB = true;

                    for(k = 0; k < this.iHighlightedProvincesSize; ++k) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) == (Integer)this.lHighlightedProvinces.get(k)) {
                            updatePB = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) != this.getActiveProvinceID() && updatePB) {
                        if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandByLand(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorder((Integer)this.lHighlightedProvinces.get(i));
                        } else {
                            this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersLandByLand((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j));
                        }
                    }
                }

                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvincesSize(); ++j) {
                    updatePB = true;

                    for(k = 0; k < this.iHighlightedProvincesSize; ++k) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j) == (Integer)this.lHighlightedProvinces.get(k)) {
                            updatePB = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j) != this.getActiveProvinceID() && updatePB) {
                        if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)) {
                            this.removeDrawProvinceBorder_LandBySea((Integer)this.lHighlightedProvinces.get(i), this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea_ID(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)));
                        } else {
                            this.removeDrawProvinceBorder_LandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j), this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)).getProvinceBordersLandBySea_ID((Integer)this.lHighlightedProvinces.get(i)));
                        }
                    }
                }
            }
        }

        this.lTIME_HIGHLIGHTED_CITIES = System.currentTimeMillis();
        this.HIGHLIGHTED_CITIES_DISABLE_ANIMATION = true;
        if (this.iActiveProvince >= 0) {
            if (this.getProvince(this.iActiveProvince).getLevelOfPort() == 0) {
                for(i = 0; i < this.getProvince(this.iActiveProvince).getNeighboringSeaProvincesSize(); ++i) {
                    if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringSeaProvinces(i)) {
                        this.removeDrawProvinceBorder_LandBySea(this.iActiveProvince, this.getProvince(this.iActiveProvince).getProvinceBordersLandBySea_ID(this.getProvince(this.iActiveProvince).getNeighboringSeaProvinces(i)));
                    } else {
                        this.removeDrawProvinceBorder_LandBySea(this.getProvince(this.iActiveProvince).getNeighboringSeaProvinces(i), this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringSeaProvinces(i)).getProvinceBordersLandBySea_ID(this.iActiveProvince));
                    }
                }
            }

            if (this.getProvince(this.iActiveProvince).getSeaProvince()) {
                for(i = 0; i < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++i) {
                    if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)) {
                        if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getSeaProvince()) {
                            this.getProvince(this.iActiveProvince).getProvinceBordersSeaBySea(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveSea();
                        }
                    } else if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getSeaProvince()) {
                        this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getProvinceBordersSeaBySea(this.iActiveProvince).updateDrawProvinceBorder_ActiveSea();
                    }
                }
            } else {
                for(i = 0; i < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++i) {
                    boolean found = false;

                    for(int j = 0; j < this.iHighlightedProvincesSize; ++j) {
                        if (this.getProvince(this.iActiveProvince).getNeighboringProvinces(i) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)) {
                            this.getProvince(this.iActiveProvince).getProvinceBordersLandByLand(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).updateDrawProvinceBorder_Active();
                        } else {
                            this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.iActiveProvince).updateDrawProvinceBorder_Active();
                        }
                    }
                }
            }

        }
    }

    private final void enableHighlightedProvinces_Percentage() {
        int i;
        int j;
        boolean found;
        for(i = 0; i < this.iHighlightedProvincesSize; ++i) {
            if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getSeaProvince()) {
                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvincesSize(); ++j) {
                    found = true;

                    for(j = 0; j < this.iHighlightedProvincesSize; ++j) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) != this.getActiveProvinceID() && found) {
                        if (this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getSeaProvince()) {
                            if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                                this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersSeaBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorder_MoveUnits_Percentage_Sea();
                            } else {
                                this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersSeaBySea((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits_Percentage_Sea();
                            }
                        } else if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                            this.addDrawProvinceBorder_LandBySea((Integer)this.lHighlightedProvinces.get(i), this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea_ID(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)));
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorder_MoveUnits_Percentage_LandBySea();
                        } else {
                            this.addDrawProvinceBorder_LandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j), this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersLandBySea_ID((Integer)this.lHighlightedProvinces.get(i)));
                            this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersLandBySea((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits_Percentage_LandBySea();
                        }
                    }
                }
            } else {
                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvincesSize(); ++j) {
                    found = true;

                    for(j = 0; j < this.iHighlightedProvincesSize; ++j) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) != this.getActiveProvinceID() && found) {
                        if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandByLand(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorder_MoveUnits_Percentage();
                        } else {
                            this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersLandByLand((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits_Percentage();
                        }
                    }
                }

                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvincesSize(); ++j) {
                    found = true;

                    for(j = 0; j < this.iHighlightedProvincesSize; ++j) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j) != this.getActiveProvinceID() && found) {
                        if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)) {
                            this.addDrawProvinceBorder_LandBySea((Integer)this.lHighlightedProvinces.get(i), this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea_ID(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)));
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)).updateDrawProvinceBorder_MoveUnits_Percentage_LandBySea();
                        } else {
                            this.addDrawProvinceBorder_LandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j), this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)).getProvinceBordersLandBySea_ID((Integer)this.lHighlightedProvinces.get(i)));
                            this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)).getProvinceBordersLandBySea((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits_Percentage_LandBySea();
                        }
                    }
                }
            }
        }

        try {
            if (this.getProvince(this.getActiveProvinceID()).getLevelOfPort() == 0) {
                for(i = 0; i < this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvincesSize(); ++i) {
                    if (this.getActiveProvinceID() < this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i)) {
                        this.addDrawProvinceBorder_LandBySea(this.getActiveProvinceID(), this.getProvince(this.getActiveProvinceID()).getProvinceBordersLandBySea_ID(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i)));
                        this.getProvince(this.getActiveProvinceID()).getProvinceBordersLandBySea(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i)).updateDrawProvinceBorder_MoveUnits_Percentage_LandBySea();
                    } else {
                        this.addDrawProvinceBorder_LandBySea(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i), this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i)).getProvinceBordersLandBySea_ID(this.getActiveProvinceID()));
                        this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringSeaProvinces(i)).getProvinceBordersLandBySea(this.getActiveProvinceID()).updateDrawProvinceBorder_MoveUnits_Percentage_LandBySea();
                    }
                }
            }

            if (this.getProvince(this.getActiveProvinceID()).getSeaProvince()) {
                for(i = 0; i < this.getProvince(this.getActiveProvinceID()).getNeighboringProvincesSize(); ++i) {
                    boolean canMoveTo;
                    int o;
                    if (this.getActiveProvinceID() < this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)) {
                        if (this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).getSeaProvince()) {
                            this.getProvince(this.getActiveProvinceID()).getProvinceBordersSeaBySea(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveSeaBySea_Percentage();
                        } else {
                            canMoveTo = false;

                            for(o = this.lHighlightedProvinces.size() - 1; o >= 0; --o) {
                                if (((Integer)this.lHighlightedProvinces.get(o)).equals(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i))) {
                                    canMoveTo = true;
                                    break;
                                }
                            }

                            if (canMoveTo) {
                                this.getProvince(this.getActiveProvinceID()).getProvinceBordersLandBySea(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).updateDrawProvinceBorder_ActiveLandBySea_Percentage();
                            }
                        }
                    } else if (this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).getSeaProvince()) {
                        this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).getProvinceBordersSeaBySea(this.getActiveProvinceID()).updateDrawProvinceBorder_ActiveSeaBySea_Percentage();
                    } else {
                        canMoveTo = false;

                        for(o = this.lHighlightedProvinces.size() - 1; o >= 0; --o) {
                            if (((Integer)this.lHighlightedProvinces.get(o)).equals(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i))) {
                                canMoveTo = true;
                                break;
                            }
                        }

                        if (canMoveTo) {
                            this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).getProvinceBordersLandBySea(this.getActiveProvinceID()).updateDrawProvinceBorder_ActiveLandBySea_Percentage();
                        }
                    }
                }
            } else {
                i = 0;

                for(j = this.iHighlightedProvincesSize; i < this.getProvince(this.getActiveProvinceID()).getNeighboringProvincesSize(); ++i) {
                    found = false;

                    for(j = 0; j < j; ++j) {
                        if (this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        if (this.getActiveProvinceID() < this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)) {
                            this.getProvince(this.getActiveProvinceID()).getProvinceBordersLandByLand(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).updateDrawProvinceBorder_Active_Percentage();
                        } else {
                            this.getProvince(this.getProvince(this.getActiveProvinceID()).getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.getActiveProvinceID()).updateDrawProvinceBorder_Active_Percentage();
                        }
                    }
                }
            }
        } catch (IndexOutOfBoundsException var5) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var5);
            }
        }

    }

    private final void enableHighlightedProvinces_Classic() {
        int i;
        int j;
        boolean found;
        for(i = 0; i < this.iHighlightedProvincesSize; ++i) {
            if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getSeaProvince()) {
                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvincesSize(); ++j) {
                    found = true;

                    for(j = 0; j < this.iHighlightedProvincesSize; ++j) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) != this.getActiveProvinceID() && found) {
                        if (this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getSeaProvince()) {
                            if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                                this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersSeaBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorder_MoveUnits_Sea();
                            } else {
                                this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersSeaBySea((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits_Sea();
                            }
                        } else if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorder_MoveUnits_Sea();
                        } else {
                            this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersLandBySea((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits_Sea();
                        }
                    }
                }
            } else {
                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvincesSize(); ++j) {
                    found = true;

                    for(j = 0; j < this.iHighlightedProvincesSize; ++j) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j) != this.getActiveProvinceID() && found) {
                        if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandByLand(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).updateDrawProvinceBorder_MoveUnits();
                        } else {
                            this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringProvinces(j)).getProvinceBordersLandByLand((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits();
                        }
                    }
                }

                for(j = 0; j < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvincesSize(); ++j) {
                    found = true;

                    for(j = 0; j < this.iHighlightedProvincesSize; ++j) {
                        if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j) == (Integer)this.lHighlightedProvinces.get(j)) {
                            found = false;
                            break;
                        }
                    }

                    if (this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j) != this.getActiveProvinceID() && found) {
                        if ((Integer)this.lHighlightedProvinces.get(i) < this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)) {
                            this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getProvinceBordersLandBySea(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)).updateDrawProvinceBorder_MoveUnits_Sea();
                        } else {
                            this.getProvince(this.getProvince((Integer)this.lHighlightedProvinces.get(i)).getNeighboringSeaProvinces(j)).getProvinceBordersLandBySea((Integer)this.lHighlightedProvinces.get(i)).updateDrawProvinceBorder_MoveUnits_Sea();
                        }
                    }
                }
            }
        }

        if (this.getProvince(this.iActiveProvince).getLevelOfPort() == 0) {
            for(i = 0; i < this.getProvince(this.iActiveProvince).getNeighboringSeaProvincesSize(); ++i) {
                if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringSeaProvinces(i)) {
                    this.getProvince(this.iActiveProvince).getProvinceBordersLandBySea(this.getProvince(this.iActiveProvince).getNeighboringSeaProvinces(i)).updateDrawProvinceBorder_MoveUnits_Sea();
                } else {
                    this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringSeaProvinces(i)).getProvinceBordersLandBySea(this.iActiveProvince).updateDrawProvinceBorder_MoveUnits_Sea();
                }
            }
        }

        if (this.getProvince(this.iActiveProvince).getSeaProvince()) {
            for(i = 0; i < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++i) {
                if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)) {
                    if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getSeaProvince()) {
                        this.getProvince(this.iActiveProvince).getProvinceBordersSeaBySea(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).updateDrawProvinceBorderSeaBySea();
                    }
                } else if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getSeaProvince()) {
                    this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getProvinceBordersSeaBySea(this.iActiveProvince).updateDrawProvinceBorderSeaBySea();
                }
            }
        } else {
            i = 0;

            for(j = this.iHighlightedProvincesSize; i < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++i) {
                found = false;

                for(j = 0; j < j; ++j) {
                    if (this.getProvince(this.iActiveProvince).getNeighboringProvinces(i) == (Integer)this.lHighlightedProvinces.get(j)) {
                        found = true;
                        break;
                    }
                }

                if (found) {
                    if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)) {
                        this.getProvince(this.iActiveProvince).getProvinceBordersLandByLand(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).updateDrawProvinceBorder(this.iActiveProvince);
                    } else {
                        this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.iActiveProvince).updateDrawProvinceBorder(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i));
                    }
                }
            }
        }

    }

    protected final void buildWars() {
        this.lWars = new ArrayList();
        this.iWarsSize = 0;
        this.lPeaceTreaties = new ArrayList();
    }

    protected War_GameData getWar(int i) {
        return (War_GameData)this.lWars.get(i);
    }

    protected final void removeWarData(int nWarID) {
        this.lWars.remove(nWarID);
        this.iWarsSize = this.lWars.size();
    }

    protected final void addWarData(int nAggressor, int nDefender) {
        if (nAggressor != 0 && nDefender != 0) {
            int i;
            int j;
            for(i = 0; i < this.getWarsSize(); ++i) {
                int k;
                for(j = 0; j < ((War_GameData)this.lWars.get(i)).getAggressorsSize(); ++j) {
                    if (((War_GameData)this.lWars.get(i)).getAggressorID(j).getCivID() == nAggressor) {
                        for(k = 0; k < ((War_GameData)this.lWars.get(i)).getDefendersSize(); ++k) {
                            if (((War_GameData)this.lWars.get(i)).getDefenderID(k).getCivID() == nDefender) {
                                return;
                            }
                        }
                    } else if (((War_GameData)this.lWars.get(i)).getAggressorID(j).getCivID() == nDefender) {
                        for(k = 0; k < ((War_GameData)this.lWars.get(i)).getDefendersSize(); ++k) {
                            if (((War_GameData)this.lWars.get(i)).getDefenderID(k).getCivID() == nAggressor) {
                                return;
                            }
                        }
                    }
                }

                for(j = 0; j < ((War_GameData)this.lWars.get(i)).getDefendersSize(); ++j) {
                    if (((War_GameData)this.lWars.get(i)).getDefenderID(j).getCivID() == nAggressor) {
                        for(k = 0; k < ((War_GameData)this.lWars.get(i)).getAggressorsSize(); ++k) {
                            if (((War_GameData)this.lWars.get(i)).getAggressorID(k).getCivID() == nDefender) {
                                return;
                            }
                        }
                    } else if (((War_GameData)this.lWars.get(i)).getDefenderID(j).getCivID() == nDefender) {
                        for(k = 0; k < ((War_GameData)this.lWars.get(i)).getAggressorsSize(); ++k) {
                            if (((War_GameData)this.lWars.get(i)).getAggressorID(k).getCivID() == nAggressor) {
                                return;
                            }
                        }
                    }
                }
            }

            if (this.getCiv(nAggressor).getAllianceID() > 0) {
                for(i = 0; i < this.getAlliance(this.getCiv(nAggressor).getAllianceID()).getCivilizationsSize(); ++i) {
                    if (this.getAlliance(this.getCiv(nAggressor).getAllianceID()).getCivilization(i) != nAggressor) {
                        for(j = 0; j < this.getWarsSize(); ++j) {
                            if (((War_GameData)this.lWars.get(j)).getIsAggressor(this.getAlliance(this.getCiv(nAggressor).getAllianceID()).getCivilization(i))) {
                                if (((War_GameData)this.lWars.get(j)).getIsDefender(nDefender)) {
                                    ((War_GameData)this.lWars.get(j)).addAggressor(nAggressor);
                                    return;
                                }
                            } else if (((War_GameData)this.lWars.get(j)).getIsDefender(this.getAlliance(this.getCiv(nAggressor).getAllianceID()).getCivilization(i)) && ((War_GameData)this.lWars.get(j)).getIsAggressor(nDefender)) {
                                ((War_GameData)this.lWars.get(j)).addDefender(nAggressor);
                                return;
                            }
                        }
                    }
                }
            }

            if (this.getCiv(nDefender).getAllianceID() > 0) {
                for(i = 0; i < this.getAlliance(this.getCiv(nDefender).getAllianceID()).getCivilizationsSize(); ++i) {
                    if (this.getAlliance(this.getCiv(nDefender).getAllianceID()).getCivilization(i) != nDefender) {
                        for(j = 0; j < this.getWarsSize(); ++j) {
                            if (((War_GameData)this.lWars.get(j)).getIsAggressor(this.getAlliance(this.getCiv(nDefender).getAllianceID()).getCivilization(i))) {
                                if (((War_GameData)this.lWars.get(j)).getIsDefender(nAggressor)) {
                                    ((War_GameData)this.lWars.get(j)).addAggressor(nDefender);
                                    return;
                                }
                            } else if (((War_GameData)this.lWars.get(j)).getIsDefender(this.getAlliance(this.getCiv(nDefender).getAllianceID()).getCivilization(i)) && ((War_GameData)this.lWars.get(j)).getIsAggressor(nAggressor)) {
                                ((War_GameData)this.lWars.get(j)).addDefender(nDefender);
                                return;
                            }
                        }
                    }
                }
            }

            this.lWars.add(new War_GameData(nAggressor, nDefender));
            this.iWarsSize = this.lWars.size();
        }
    }

    protected final int getWarsSize() {
        return this.iWarsSize;
    }

    protected final void updateWarStatistics(int iWarID, int iCivA, int iCivB, int iCivilianDeaths, int iEconomicLosses) {
        if (iCivA != 0 && iCivB != 0) {
            if (iWarID < 0) {
                this.addWarData(iCivA, iCivB);
                iWarID = this.getWarID(iCivA, iCivB);
            }

            this.getWar(iWarID).addCivilianEconomicLosses(iCivB, iCivilianDeaths, iEconomicLosses);
        }
    }

    protected final void updateWarStatistics_Casualties(int iWarID, int iCivA, int iCivB, int iCasualties) {
        if (iCivA != 0 && iCivB != 0) {
            if (iWarID < 0) {
                this.addWarData(iCivA, iCivB);
                iWarID = this.getWarID(iCivA, iCivB);
            }

            this.getWar(iWarID).addCasualties(iCivB, iCasualties);
        }
    }

    protected final void updateWarStatistics_ConqueredProvinces(int iWarID, int iCivA, int iCivB) {
        if (iCivA != 0 && iCivB != 0) {
            if (iWarID < 0) {
                this.addWarData(iCivA, iCivB);
                iWarID = this.getWarID(iCivA, iCivB);
            }

            this.getWar(iWarID).addConqueredProvinces(iCivA);
        }
    }

    protected final int getWarID(int iCivA, int iCivB) {
        if (iCivA != 0 && iCivB != 0) {
            for(int i = 0; i < this.getWarsSize(); ++i) {
                for(int j = 0; j < this.getWar(i).getAggressorsSize(); ++j) {
                    int k;
                    if (this.getWar(i).getAggressorID(j).getCivID() == iCivA) {
                        for(k = 0; k < this.getWar(i).getDefendersSize(); ++k) {
                            if (this.getWar(i).getDefenderID(k).getCivID() == iCivB) {
                                return i;
                            }
                        }
                    } else if (this.getWar(i).getAggressorID(j).getCivID() == iCivB) {
                        for(k = 0; k < this.getWar(i).getDefendersSize(); ++k) {
                            if (this.getWar(i).getDefenderID(k).getCivID() == iCivA) {
                                return i;
                            }
                        }
                    }
                }
            }

            return -1;
        } else {
            return -1;
        }
    }

    protected final void buildAlliances() {
        this.lAlliances = new ArrayList();
        this.lAlliances.add(new Alliance(""));
        this.iAlliancesSize = this.lAlliances.size();
    }

    protected final void buildAlliances(List<Alliance> nAlliances) {
        this.lAlliances = new ArrayList();

        for(int i = 0; i < nAlliances.size(); ++i) {
            this.lAlliances.add(nAlliances.get(i));
        }

        this.iAlliancesSize = this.lAlliances.size();
    }

    protected final Alliance getAlliance(int iID) {
        return (Alliance)this.lAlliances.get(iID);
    }

    protected final int countAlliance_Provinces(int iID) {
        int out = 0;

        for(int i = 0; i < this.getAlliance(iID).getCivilizationsSize(); ++i) {
            out += this.getCiv(this.getAlliance(iID).getCivilization(i)).getNumOfProvinces();
        }

        return out;
    }

    protected final int countAlliance_Population(int iID) {
        int out = 0;

        for(int i = 0; i < this.getAlliance(iID).getCivilizationsSize(); ++i) {
            out += this.getCiv(this.getAlliance(iID).getCivilization(i)).countPopulation();
        }

        return out;
    }

    protected final int countAlliance_Economy(int iID) {
        int out = 0;

        for(int i = 0; i < this.getAlliance(iID).getCivilizationsSize(); ++i) {
            out += this.getCiv(this.getAlliance(iID).getCivilization(i)).countEconomy();
        }

        return out;
    }

    protected final void addAlliance(String sAllianceName) {
        this.lAlliances.add(new Alliance(sAllianceName.equals("") ? CFG.getRandomAllianceName(0) : sAllianceName));
        this.iAlliancesSize = this.lAlliances.size();
    }

    protected final void checkAlliances() {
        for(int i = this.lAlliances.size() - 1; i > 0; --i) {
            if (((Alliance)this.lAlliances.get(i)).getCivilizationsSize() == 0) {
                this.lAlliances.remove(i);

                for(int j = 1; j < this.iCivsSize; ++j) {
                    if (this.getCiv(j).getAllianceID() >= i) {
                        this.getCiv(j).setAllianceID(this.getCiv(j).getAllianceID() - 1);
                    }
                }
            }
        }

        this.iAlliancesSize = this.lAlliances.size();
    }

    protected final int getAlliancesSize() {
        return this.iAlliancesSize;
    }

    protected final int countWorld_Population() {
        int out = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (this.getProvince(i).getWasteland() < 0 && !this.getProvince(i).getSeaProvince()) {
                out += this.getProvince(i).getPopulationData().getPopulation();
            }
        }

        return out;
    }

    private final boolean checkClosedSea(int nProvinceID) {
        for(int i = 0; i < this.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); ++i) {
            if (this.getProvince(this.getProvince(nProvinceID).getNeighboringSeaProvinces(i)).getLevelOfPort() == -2) {
                return true;
            }
        }

        return false;
    }

    protected final void setWasteland(int nProvinceID, boolean wasteland) {
        int i;
        if (wasteland) {
            if (this.getProvince(nProvinceID).getWasteland() >= 0 != wasteland) {
                CFG.addUndoWastelandProvince(nProvinceID);
            }

            this.getProvince(nProvinceID).setWasteland(0);

            for(i = 0; i < this.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (this.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getWasteland() < 0 && (this.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getNeighboringSeaProvincesSize() <= 0 || !this.checkClosedSea(nProvinceID))) {
                    List<Integer> nWastelandProvinces = new ArrayList();
                    nWastelandProvinces.add(this.getProvince(nProvinceID).getNeighboringProvinces(i));
                    this.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).setWasteland(0);
                    this.breakWasteland = false;
                    this.checkWastelandProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i), nWastelandProvinces);
                }
            }
        } else if (this.getProvince(nProvinceID).getNeighboringSeaProvincesSize() > 0 && this.checkClosedSea(nProvinceID)) {
            if (this.getProvince(nProvinceID).getWasteland() >= 0 != wasteland) {
                CFG.addUndoWastelandProvince(nProvinceID);
            }

            this.getProvince(nProvinceID).setWasteland(-1);
        } else {
            for(i = 0; i < this.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (this.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getWasteland() < 0) {
                    if (this.getProvince(nProvinceID).getWasteland() >= 0 != wasteland) {
                        CFG.addUndoWastelandProvince(nProvinceID);
                    }

                    this.getProvince(nProvinceID).setWasteland(-1);
                    return;
                }
            }
        }

    }

    private final void checkWastelandProvince(int nProvinceID, List<Integer> nWastelandProvinces) {
        int i;
        if (this.breakWasteland) {
            for(i = nWastelandProvinces.size() - 1; i >= 0; --i) {
                this.getProvince((Integer)nWastelandProvinces.get(i)).setWasteland(-1);
            }

        } else {
            for(i = 0; i < this.getProvince(nProvinceID).getNeighboringProvincesSize(); ++i) {
                if (this.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getWasteland() < 0) {
                    if (this.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).getNeighboringSeaProvincesSize() > 0 && this.checkClosedSea(nProvinceID)) {
                        for(int a = nWastelandProvinces.size() - 1; a >= 0; --a) {
                            this.getProvince((Integer)nWastelandProvinces.get(a)).setWasteland(-1);
                        }

                        this.breakWasteland = true;
                    } else {
                        this.getProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i)).setWasteland(0);
                        nWastelandProvinces.add(this.getProvince(nProvinceID).getNeighboringProvinces(i));
                        this.checkWastelandProvince(this.getProvince(nProvinceID).getNeighboringProvinces(i), nWastelandProvinces);
                    }
                }
            }

        }
    }

    protected final void checkProvinceConnections() {
        for(int i = 0; i < this.getProvincesSize(); ++i) {
            for(int j = 0; j < this.getProvince(i).getNeighboringProvincesSize(); ++j) {
                boolean found = false;

                int k;
                for(k = 0; k < this.getProvince(this.getProvince(i).getNeighboringProvinces(j)).getNeighboringProvincesSize(); ++k) {
                    if (i == this.getProvince(this.getProvince(i).getNeighboringProvinces(j)).getNeighboringProvinces(k)) {
                        found = true;
                        break;
                    }
                }

                for(k = 0; k < this.getProvince(this.getProvince(i).getNeighboringProvinces(j)).getNeighboringSeaProvincesSize(); ++k) {
                    if (i == this.getProvince(this.getProvince(i).getNeighboringProvinces(j)).getNeighboringSeaProvinces(k)) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    Gdx.app.log("AoC", "checkProvinceConnections: " + i + " - " + this.getProvince(i).getNeighboringProvinces(j));
                }
            }
        }

    }

    protected final void checkProvince_UselessPoints() {
        int uselessPoints = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            for(int j = 1; j < this.getProvince(i).getPointsSize() - 1; ++j) {
                ArrayList tempPointsX;
                ArrayList tempPointsY;
                int a;
                if (this.getProvince(i).getPointsY(j - 1) == this.getProvince(i).getPointsY(j + 1) && this.getProvince(i).getPointsY(j - 1) == this.getProvince(i).getPointsY(j)) {
                    ++uselessPoints;
                    tempPointsX = new ArrayList();
                    tempPointsY = new ArrayList();

                    for(a = 0; a < this.getProvince(i).getPointsSize(); ++a) {
                        if (a != j) {
                            tempPointsX.add((short)((short)this.getProvince(i).getPointsX(a) / CFG.map.getMapBG().getMapScale()));
                            tempPointsY.add((short)((short)this.getProvince(i).getPointsY(a) / CFG.map.getMapBG().getMapScale()));
                        }
                    }

                    this.getProvince(i).setPoints(tempPointsX, tempPointsY);
                    --j;
                    this.buildGameProvinceData(i);
                } else if (this.getProvince(i).getPointsX(j - 1) == this.getProvince(i).getPointsX(j + 1) && this.getProvince(i).getPointsX(j - 1) == this.getProvince(i).getPointsX(j)) {
                    ++uselessPoints;
                    tempPointsX = new ArrayList();
                    tempPointsY = new ArrayList();

                    for(a = 0; a < this.getProvince(i).getPointsSize(); ++a) {
                        if (a != j) {
                            tempPointsX.add((short)((short)this.getProvince(i).getPointsX(a) / CFG.map.getMapBG().getMapScale()));
                            tempPointsY.add((short)((short)this.getProvince(i).getPointsY(a) / CFG.map.getMapBG().getMapScale()));
                        }
                    }

                    this.getProvince(i).setPoints(tempPointsX, tempPointsY);
                    --j;
                    this.buildGameProvinceData(i);
                } else if (Math.max(this.getProvince(i).getPointsX(j - 1), this.getProvince(i).getPointsX(j + 1)) - Math.min(this.getProvince(i).getPointsX(j - 1), this.getProvince(i).getPointsX(j + 1)) == Math.max(this.getProvince(i).getPointsY(j - 1), this.getProvince(i).getPointsY(j + 1)) - Math.min(this.getProvince(i).getPointsY(j - 1), this.getProvince(i).getPointsY(j + 1)) && Math.max(this.getProvince(i).getPointsX(j - 1), this.getProvince(i).getPointsX(j)) - Math.min(this.getProvince(i).getPointsX(j - 1), this.getProvince(i).getPointsX(j)) == Math.max(this.getProvince(i).getPointsY(j - 1), this.getProvince(i).getPointsY(j)) - Math.min(this.getProvince(i).getPointsY(j - 1), this.getProvince(i).getPointsY(j))) {
                    ++uselessPoints;
                    tempPointsX = new ArrayList();
                    tempPointsY = new ArrayList();

                    for(a = 0; a < this.getProvince(i).getPointsSize(); ++a) {
                        if (a != j) {
                            tempPointsX.add((short)((short)this.getProvince(i).getPointsX(a) / CFG.map.getMapBG().getMapScale()));
                            tempPointsY.add((short)((short)this.getProvince(i).getPointsY(a) / CFG.map.getMapBG().getMapScale()));
                        }
                    }

                    this.getProvince(i).setPoints(tempPointsX, tempPointsY);
                    --j;
                    this.buildGameProvinceData(i);
                }
            }
        }

        Gdx.app.log("AoC", "uselessPoints2: " + uselessPoints);
    }

    protected final void deleteSeaPaths() {
        List<String> tempL = CFG.getFileNames("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "sea_routes/");

        for(int i = 0; i < tempL.size(); ++i) {
            Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "sea_routes/" + (String)tempL.get(i)).delete();
        }

    }

    protected final void buildSeaPaths() {
        List<Boolean> was = new ArrayList();

        int i;
        for(i = 0; i < this.iProvincesSize; ++i) {
            was.add(false);
        }

        for(i = 0; i < this.iProvincesSize; ++i) {
            if (this.getProvince(i).getSeaProvince()) {
                boolean seaFounds = false;
                boolean landFound = false;

                int j;
                for(j = 0; j < this.getProvince(i).getNeighboringProvincesSize(); ++j) {
                    if (this.getProvince(this.getProvince(i).getNeighboringProvinces(j)).getNeighboringSeaProvincesSize() > 0) {
                        landFound = true;
                    } else {
                        seaFounds = true;
                    }

                    if (landFound && seaFounds) {
                        break;
                    }
                }

                if (landFound && seaFounds) {
                    for(j = i + 1; j < this.iProvincesSize; ++j) {
                        seaFounds = false;
                        landFound = false;

                        int k;
                        for(k = 0; k < this.getProvince(j).getNeighboringProvincesSize(); ++k) {
                            if (this.getProvince(this.getProvince(j).getNeighboringProvinces(k)).getSeaProvince()) {
                                seaFounds = true;
                            }

                            if (this.getProvince(this.getProvince(j).getNeighboringProvinces(k)).getNeighboringSeaProvincesSize() > 0) {
                                landFound = true;
                            }

                            if (landFound && seaFounds) {
                                break;
                            }
                        }

                        if (seaFounds && landFound) {
                            for(k = 0; k < this.iProvincesSize; ++k) {
                                was.set(k, false);
                            }

                            was.set(i, true);
                            List<Integer> in = new ArrayList();
                            List<List<Integer>> inPath = new ArrayList();

                            for(k = 0; k < this.getProvince(i).getNeighboringProvincesSize(); ++k) {
                                if (this.getProvince(this.getProvince(i).getNeighboringProvinces(k)).getSeaProvince()) {
                                    in.add(this.getProvince(this.getProvince(i).getNeighboringProvinces(k)).getProvinceID());
                                    List<Integer> tP = new ArrayList();
                                    tP.add(this.getProvince(this.getProvince(i).getNeighboringProvinces(k)).getProvinceID());
                                    inPath.add(tP);
                                    was.set(this.getProvince(this.getProvince(i).getNeighboringProvinces(k)).getProvinceID(), true);
                                }
                            }

                            this.buildSeaPath(was, in, inPath, i, j);
                        }
                    }
                }
            }
        }

    }

    private final boolean buildSeaPath(List<Boolean> was, List<Integer> in, List<List<Integer>> inPath, int from, int lookingFor) {
        List<Integer> nIN = new ArrayList();
        List<List<Integer>> nINPath = new ArrayList();

        int i;
        for(i = 0; i < in.size(); ++i) {
            if (this.getProvince((Integer)in.get(i)).getProvinceID() == lookingFor) {
                return true;
            }
        }

        for(i = 0; i < in.size(); ++i) {
            for(int j = 0; j < this.getProvince((Integer)in.get(i)).getNeighboringProvincesSize(); ++j) {
                if (!(Boolean)was.get(this.getProvince(this.getProvince((Integer)in.get(i)).getNeighboringProvinces(j)).getProvinceID()) && this.getProvince(this.getProvince(this.getProvince((Integer)in.get(i)).getNeighboringProvinces(j)).getProvinceID()).getSeaProvince()) {
                    if (this.getProvince(this.getProvince((Integer)in.get(i)).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
                        this.showPath(from, lookingFor, (List)inPath.get(i));
                        return true;
                    }

                    nIN.add(this.getProvince(this.getProvince((Integer)in.get(i)).getNeighboringProvinces(j)).getProvinceID());
                    List<Integer> tPL = new ArrayList();

                    for(int u = 0; u < ((List)inPath.get(i)).size(); ++u) {
                        tPL.add((Integer) ((List)inPath.get(i)).get(u));
                    }

                    tPL.add(this.getProvince(this.getProvince((Integer)in.get(i)).getNeighboringProvinces(j)).getProvinceID());
                    nINPath.add(tPL);
                    was.set(this.getProvince(this.getProvince((Integer)in.get(i)).getNeighboringProvinces(j)).getProvinceID(), true);
                }
            }
        }

        try {
            return this.buildSeaPath(was, nIN, nINPath, from, lookingFor);
        } catch (StackOverflowError var12) {
            if (CFG.LOGS) {
                CFG.exceptionStack(var12);
            }

            return false;
        }
    }

    private final void showPath(int p1, int p2, List<Integer> lPath) {
        String pr = "";

        for(int i = 0; i < lPath.size(); ++i) {
            pr = pr + "" + lPath.get(i) + (lPath.size() - 1 == i ? "" : ",");
        }

        Gdx.app.log("AoC", "*" + p1 + "|" + p2 + "~" + pr + "@");
        FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "sea_routes/" + p1 + "_" + p2);
        fileSave.writeString(pr, false);
    }

    protected final void buildGameProvinceData(int i) {
        List<Short> tempPointsX = new ArrayList();
        List<Short> tempPointsY = new ArrayList();

        for(int j = 0; j < this.getProvince(i).getPointsSize(); ++j) {
            tempPointsX.add((short)(this.getProvince(i).getPointsX(j) / CFG.map.getMapBG().getMapScale()));
            tempPointsY.add((short)(this.getProvince(i).getPointsY(j) / CFG.map.getMapBG().getMapScale()));
        }

        List<Province_Border_GameData> tempProvinceBorder = new ArrayList();

        int j;
        ArrayList tempNeighboringSeaProvinces;
        ArrayList tempY;
        int k;
        for(j = 0; j < this.getProvince(i).getProvinceBordersLandByLandSize(); ++j) {
            tempNeighboringSeaProvinces = new ArrayList();
            tempY = new ArrayList();

            for(k = 0; k < ((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).lPointsX.size(); ++k) {
                tempNeighboringSeaProvinces.add((short)((Short)((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).lPointsX.get(k) * 1));
                tempY.add((short)((Short)((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).lPointsY.get(k) * 1));
            }

            tempProvinceBorder.add(new Province_Border_GameData(((Province_Border)this.getProvince(i).getProvinceBordersLandByLand().get(j)).getWithProvinceID(), tempNeighboringSeaProvinces, tempY));
        }

        for(j = 0; j < this.getProvince(i).getProvinceBordersLandBySeaSize(); ++j) {
            tempNeighboringSeaProvinces = new ArrayList();
            tempY = new ArrayList();

            for(k = 0; k < ((Province_Border)this.getProvince(i).getProvinceBordersLandBySea().get(j)).lPointsX.size(); ++k) {
                tempNeighboringSeaProvinces.add((short)((Short)((Province_Border)this.getProvince(i).getProvinceBordersLandBySea().get(j)).lPointsX.get(k) * 1));
                tempY.add((short)((Short)((Province_Border)this.getProvince(i).getProvinceBordersLandBySea().get(j)).lPointsY.get(k) * 1));
            }

            tempProvinceBorder.add(new Province_Border_GameData(((Province_Border)this.getProvince(i).getProvinceBordersLandBySea().get(j)).getWithProvinceID(), tempNeighboringSeaProvinces, tempY));
        }

        for(j = 0; j < this.getProvince(i).getProvinceBordersSeaBySeaSize(); ++j) {
            tempNeighboringSeaProvinces = new ArrayList();
            tempY = new ArrayList();

            for(k = 0; k < ((Province_Border)this.getProvince(i).getProvinceBordersSeaBySea().get(j)).lPointsX.size(); ++k) {
                tempNeighboringSeaProvinces.add((short)((Short)((Province_Border)this.getProvince(i).getProvinceBordersSeaBySea().get(j)).lPointsX.get(k) * 1));
                tempY.add((short)((Short)((Province_Border)this.getProvince(i).getProvinceBordersSeaBySea().get(j)).lPointsY.get(k) * 1));
            }

            tempProvinceBorder.add(new Province_Border_GameData(((Province_Border)this.getProvince(i).getProvinceBordersSeaBySea().get(j)).getWithProvinceID(), tempNeighboringSeaProvinces, tempY));
        }

        if (tempProvinceBorder.size() == 0) {
            tempProvinceBorder = null;
        }

        List<Short> tempNeighboringProvinces = new ArrayList();
        tempNeighboringSeaProvinces = new ArrayList();
        for(j = 0; j < this.getProvince(i).getNeighboringProvincesSize(); ++j) {
            tempNeighboringProvinces.add((short)this.getProvince(i).getNeighboringProvinces(j));
        }

        for(j = 0; j < this.getProvince(i).getNeighboringSeaProvincesSize(); ++j) {
            tempNeighboringSeaProvinces.add((short)this.getProvince(i).getNeighboringSeaProvinces(j));
        }

        Province_GameData2 provinceData = new Province_GameData2(this.getProvince(i).getLevelOfPort() > 0 ? 0 : (this.getProvince(i).getNeighboringSeaProvincesSize() > 0 ? 0 : this.getProvince(i).getLevelOfPort()), tempPointsX, tempPointsY, tempProvinceBorder, tempNeighboringProvinces, tempNeighboringSeaProvinces);
        provinceData.provinceInfo.iContinentID = 1;
        provinceData.provinceInfo.fGrowthRate = 1.0F;
        OutputStream osProvince = null;

        try {
            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + i);
            fileProvince.writeBytes(CFG.serialize(provinceData), false);
        } catch (IOException var18) {
            IOException ex = var18;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (osProvince != null) {
                try {
                    ((OutputStream)osProvince).close();
                } catch (Exception var17) {
                    Exception ex = var17;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

    }

    protected final void convertProvincesArmyPositionToAnotherScale(int nScale) {
        if (nScale != CFG.map.getMapScale(CFG.map.getActiveMapID()) && nScale > 0) {
            for(int i = 0; i < this.getProvincesSize(); ++i) {
                if (this.getProvince(i).getShiftX() != 0 || this.getProvince(i).getShiftY() != 0) {
                    int nX = this.getProvince(i).getShiftX() * nScale / CFG.map.getMapScale(CFG.map.getActiveMapID());
                    int nY = this.getProvince(i).getShiftY() * nScale / CFG.map.getMapScale(CFG.map.getActiveMapID());
                    FileHandle fileProvinceData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + i);

                    try {
                        Province_GameData2 tData = (Province_GameData2)CFG.deserialize(fileProvinceData.readBytes());
                        tData.provinceInfo.iShiftX = nX;
                        tData.provinceInfo.iShiftY = nY;
                        OutputStream osProvince = null;

                        try {
                            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + i);
                            fileProvince.writeBytes(CFG.serialize(tData), false);
                        } catch (IOException var19) {
                            IOException ex = var19;
                            if (CFG.LOGS) {
                                CFG.exceptionStack(ex);
                            }
                        } finally {
                            if (osProvince != null) {
                                try {
                                    ((OutputStream)osProvince).close();
                                } catch (Exception var20) {
                                    Exception ex = var20;
                                    if (CFG.LOGS) {
                                        CFG.exceptionStack(ex);
                                    }
                                }
                            }

                        }
                    } catch (ClassNotFoundException var22) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(var22);
                        }
                    } catch (IOException var23) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(var23);
                        }
                    } catch (GdxRuntimeException var24) {
                        GdxRuntimeException e = var24;
                        if (CFG.LOGS) {
                            CFG.exceptionStack(e);
                        }
                    }
                }
            }

            CFG.toast.setInView(CFG.langManager.get("Done"));
        }
    }

    protected final void convertProvincesPortPositionToAnotherScale(int nScale) {
        if (nScale != CFG.map.getMapScale(CFG.map.getActiveMapID()) && nScale > 0) {
            for(int i = 0; i < this.getProvincesSize(); ++i) {
                if (this.getProvince(i).getPortShiftX() != 0 || this.getProvince(i).getPortShiftY() != 0) {
                    int nX = this.getProvince(i).getPortShiftX() * nScale / CFG.map.getMapScale(CFG.map.getActiveMapID());
                    int nY = this.getProvince(i).getPortShiftY() * nScale / CFG.map.getMapScale(CFG.map.getActiveMapID());
                    FileHandle fileProvinceData = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + i);

                    try {
                        Province_GameData2 tData = (Province_GameData2)CFG.deserialize(fileProvinceData.readBytes());
                        tData.iPort_ShiftX = nX;
                        tData.iPort_ShiftY = nY;
                        OutputStream osProvince = null;

                        try {
                            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "provinces/" + i);
                            fileProvince.writeBytes(CFG.serialize(tData), false);
                        } catch (IOException var19) {
                            IOException ex = var19;
                            if (CFG.LOGS) {
                                CFG.exceptionStack(ex);
                            }
                        } finally {
                            if (osProvince != null) {
                                try {
                                    ((OutputStream)osProvince).close();
                                } catch (Exception var20) {
                                    Exception ex = var20;
                                    if (CFG.LOGS) {
                                        CFG.exceptionStack(ex);
                                    }
                                }
                            }

                        }
                    } catch (ClassNotFoundException var22) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(var22);
                        }
                    } catch (IOException var23) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(var23);
                        }
                    } catch (GdxRuntimeException var24) {
                        GdxRuntimeException e = var24;
                        if (CFG.LOGS) {
                            CFG.exceptionStack(e);
                        }
                    }
                }
            }

            CFG.toast.setInView(CFG.langManager.get("Done"));
        }
    }

    protected final void updateLevelOfPort() {
        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (!this.getProvince(i).getSeaProvince()) {
                if (this.getProvince(i).getNeighboringSeaProvincesSize() > 0) {
                    this.getProvince(i).setLevelOfPort(1);
                } else {
                    this.getProvince(i).setLevelOfPort(-1);
                }

                this.buildGameProvinceData(i);
            }
        }

    }

    protected final void saveScenario() {
        if (CFG.CREATE_SCENARIO_NAME == null || CFG.CREATE_SCENARIO_NAME.length() == 0) {
            CFG.CREATE_SCENARIO_NAME = "NO NAME";
        }
        if (CFG.CREATE_SCENARIO_AUTHOR == null || CFG.CREATE_SCENARIO_AUTHOR.length() == 0) {
            CFG.CREATE_SCENARIO_AUTHOR = "Anonymous";
        }
        for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
            try {
                int k;
                int j;
                if (CFG.game.getCiv(i).getCapitalProvinceID() >= 0) continue;
                if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                    CFG.game.getCiv(i).setCapitalProvinceID(CFG.game.getCiv(i).getProvinceID(0));
                    continue;
                }
                boolean tRemove = true;
                block93: for (j = 0; j < CFG.province_Cores_GameData.lProvinces.size(); ++j) {
                    for (k = 0; k < CFG.province_Cores_GameData.lProvinces.get((int)j).lCores.size(); ++k) {
                        if (CFG.province_Cores_GameData.lProvinces.get((int)j).lCores.get((int)k).iCivID != i) continue;
                        tRemove = false;
                        j = CFG.province_Cores_GameData.lProvinces.size();
                        continue block93;
                    }
                }
                for (j = 0; j < CFG.eventsManager.getEventsSize(); ++j) {
                    int o;
                    if (CFG.eventsManager.getEvent(j).getCivID() == i) {
                        tRemove = false;
                        break;
                    }
                    block96: for (k = 0; k < CFG.eventsManager.getEvent((int)j).lDecisions.size(); ++k) {
                        for (o = 0; o < CFG.eventsManager.getEvent((int)j).lDecisions.get((int)k).lOutcomes.size(); ++o) {
                            if (CFG.eventsManager.getEvent((int)j).lDecisions.get((int)k).lOutcomes.get(o).getCivID() != i && CFG.eventsManager.getEvent((int)j).lDecisions.get((int)k).lOutcomes.get(o).getCivID2() != i) continue;
                            tRemove = false;
                            k = CFG.eventsManager.getEvent((int)j).lDecisions.size();
                            j = CFG.eventsManager.getEventsSize();
                            continue block96;
                        }
                    }
                    block98: for (k = 0; k < CFG.eventsManager.getEvent((int)j).lTriggers.size(); ++k) {
                        for (o = 0; o < CFG.eventsManager.getEvent((int)j).lTriggers.get((int)k).lConditions.size(); ++o) {
                            if (CFG.eventsManager.getEvent((int)j).lTriggers.get((int)k).lConditions.get(o).getCivID() != i && CFG.eventsManager.getEvent((int)j).lTriggers.get((int)k).lConditions.get(o).getCivID2() != i) continue;
                            tRemove = false;
                            k = CFG.eventsManager.getEvent((int)j).lTriggers.size();
                            j = CFG.eventsManager.getEventsSize();
                            continue block98;
                        }
                    }
                }
                if (!tRemove) continue;
                CFG.game.createScenarioRemoveCivilization(i--);
                continue;
            }
            catch (IndexOutOfBoundsException ex) {
                if (!CFG.LOGS) continue;
                CFG.exceptionStack(ex);
            }
        }
        OutputStream os = null;
        try {
            Scenario_GameData tempScenarioGameData = new Scenario_GameData();
            tempScenarioGameData.buildData();
            FileHandle file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG);
            file.writeBytes(CFG.serialize(tempScenarioGameData), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block123: {
                if (os != null) {
                    try {
                        os.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block123;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        OutputStream osProvince = null;
        try {
            Scenario_GameData_Province2 createScenario_GameData_Province = new Scenario_GameData_Province2();
            createScenario_GameData_Province.buildProvinceOwners();
            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_PD");
            fileProvince.writeBytes(CFG.serialize(createScenario_GameData_Province), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block125: {
                if (osProvince != null) {
                    try {
                        osProvince.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block125;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        OutputStream osDiplomacy = null;
        try {
            Scenario_GameData_Diplomacy2 tempScenarioGameData = new Scenario_GameData_Diplomacy2();
            tempScenarioGameData.buildData();
            FileHandle file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_D");
            file.writeBytes(CFG.serialize(tempScenarioGameData), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block127: {
                if (osDiplomacy != null) {
                    try {
                        osDiplomacy.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block127;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        OutputStream osHRE = null;
        try {
            FileHandle fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_HRE");
            fileProvince.writeBytes(CFG.serialize(CFG.holyRomanEmpire_Manager.getHRE()), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block129: {
                if (osProvince != null) {
                    try {
                        osHRE.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block129;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        OutputStream osWasteland = null;
        try {
            ArrayList<Integer> tempProvinces = new ArrayList<Integer>();
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                if (CFG.game.getProvince(i).getWasteland() < 0) continue;
                tempProvinces.add(i);
            }
            Scenario_WastelandProvinces_GameData scenario_WastelandProvinces_GameData = new Scenario_WastelandProvinces_GameData(tempProvinces);
            FileHandle fileWasteland = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_W");
            fileWasteland.writeBytes(CFG.serialize(scenario_WastelandProvinces_GameData), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block131: {
                if (osWasteland != null) {
                    try {
                        osWasteland.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block131;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        OutputStream osCores = null;
        try {
            FileHandle fileCores = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_C");
            fileCores.writeBytes(CFG.serialize(CFG.province_Cores_GameData), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block133: {
                if (osCores != null) {
                    try {
                        osCores.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block133;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        OutputStream osEvents = null;
        try {
            FileHandle fileEvents = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + "events/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_E");
            fileEvents.writeBytes(CFG.serialize(CFG.eventsManager.eventsGD), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block135: {
                if (osEvents != null) {
                    try {
                        osEvents.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block135;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        try {
            FileHandle file = CFG.readLocalFiles() ? Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + "Age_of_Civilizations") : Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + "Age_of_Civilizations");
            String tempTags = file.readString();
            if (tempTags.indexOf(CFG.CREATE_SCENARIO_GAME_DATA_TAG) < 0) {
                FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + "Age_of_Civilizations");
                fileSave.writeString(tempTags + CFG.CREATE_SCENARIO_GAME_DATA_TAG + ";", false);
            }
        }
        catch (GdxRuntimeException ex) {
            FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + "Age_of_Civilizations");
            fileSave.writeString(CFG.CREATE_SCENARIO_GAME_DATA_TAG + ";", false);
        }
        try {
            this.checkArmies();
            Scenario_GameData_Armies tempScenarioGameData_Armies = new Scenario_GameData_Armies();
            tempScenarioGameData_Armies.buildData();
            FileHandle file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_A");
            file.writeBytes(CFG.serialize(tempScenarioGameData_Armies), false);
        }
        catch (IOException ex) {
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        finally {
            block137: {
                if (os != null) {
                    try {
                        os.close();
                    }
                    catch (Exception ex) {
                        if (!CFG.LOGS) break block137;
                        CFG.exceptionStack(ex);
                    }
                }
            }
        }
        this.saveScenario_Info();
        this.getGameScenarios().loadGame_Scenarios(false);
    }

    private final void saveScenario_Info() {
        CFG.ConfigScenarioInfo configData = new CFG.ConfigScenarioInfo();
        configData.Age_of_Civilizations = "Data";
        new ArrayList();
        ArrayList dataList = new ArrayList();
        int tNumOfCivs = 0;

        for(int i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                ++tNumOfCivs;
            }
        }

        CFG.Data_Scenario_Info nDataTag = new CFG.Data_Scenario_Info();
        nDataTag.Name = CFG.CREATE_SCENARIO_NAME;
        nDataTag.Civs = tNumOfCivs;
        nDataTag.Author = CFG.CREATE_SCENARIO_AUTHOR;
        nDataTag.Wiki = CFG.CREATE_SCENARIO_WIKI;
        nDataTag.Age = CFG.gameAges.getAgeOfYear(Game_Calendar.currentYear);
        nDataTag.Year = Game_Calendar.currentYear;
        nDataTag.Month = Game_Calendar.currentMonth;
        nDataTag.Day = Game_Calendar.currentDay;
        dataList.add(nDataTag);
        configData.Data_Scenario_Info = dataList;
        Json jsonSave = new Json();
        jsonSave.setOutputType(OutputType.json);
        jsonSave.setElementType(CFG.ConfigScenarioInfo.class, "Data_Scenario_Info", CFG.Data_Scenario_Info.class);
        FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/" + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "_INFO" + ".json");
        fileSave.writeString(jsonSave.prettyPrint(configData), false);
    }

    protected final void saveAlliancesNamesPackage() {
        OutputStream os = null;

        FileHandle file;
        try {
            file = Gdx.files.local("game/alliance_names/" + CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG);
            file.writeBytes(CFG.serialize(CFG.editorAlliancesNames_GameData), false);
        } catch (IOException var19) {
            IOException ex = var19;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var17) {
                    Exception ex = var17;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

        try {
            file = Gdx.files.internal("game/alliance_names/Age_of_Civilizations.json");
            String fileContent = file.readString();
            Json json = new Json();
            json.setElementType(CFG.ConfigAlliancesData.class, "Data_Random_Alliance_Names", CFG.Data_Random_Alliance_Names.class);
            new CFG.ConfigAlliancesData();
            CFG.ConfigAlliancesData data = (CFG.ConfigAlliancesData)json.fromJson(CFG.ConfigAlliancesData.class, fileContent);
            Iterator var26 = data.Data_Random_Alliance_Names.iterator();

            CFG.Data_Random_Alliance_Names tempData;
            while(var26.hasNext()) {
                Object e = var26.next();
                tempData = (CFG.Data_Random_Alliance_Names)e;
                if (tempData.Tag.equals(CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG)) {
                    return;
                }
            }

            CFG.ConfigAlliancesData configData = new CFG.ConfigAlliancesData();
            configData.Age_of_Civilizations = "Data";
            new ArrayList();
            ArrayList dataList = data.Data_Random_Alliance_Names;
            tempData = new CFG.Data_Random_Alliance_Names();
            tempData.Tag = CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG;
            tempData.Enabled = true;
            dataList.add(tempData);
            configData.Data_Random_Alliance_Names = dataList;
            Json jsonSave = new Json();
            jsonSave.setOutputType(OutputType.json);
            jsonSave.setElementType(CFG.ConfigAlliancesData.class, "Data_Random_Alliance_Names", CFG.Data_Random_Alliance_Names.class);
            FileHandle fileSave = Gdx.files.local("game/alliance_names/Age_of_Civilizations.json");
            fileSave.writeString(jsonSave.prettyPrint(configData), false);
        } catch (GdxRuntimeException var18) {
            CFG.ConfigAlliancesData configData = new CFG.ConfigAlliancesData();
            configData.Age_of_Civilizations = "Data";
            new ArrayList();
            ArrayList dataList = new ArrayList();
            CFG.Data_Random_Alliance_Names nDataTag = new CFG.Data_Random_Alliance_Names();
            nDataTag.Tag = CFG.CREATE_PACKAGE_ALLIANCE_NAMES_GAME_DATA_TAG;
            nDataTag.Enabled = true;
            dataList.add(nDataTag);
            configData.Data_Random_Alliance_Names = dataList;
            Json jsonSave = new Json();
            jsonSave.setOutputType(OutputType.json);
            jsonSave.setElementType(CFG.ConfigAlliancesData.class, "Data_Random_Alliance_Names", CFG.Data_Random_Alliance_Names.class);
            FileHandle fileSave = Gdx.files.local("game/alliance_names/Age_of_Civilizations.json");
            fileSave.writeString(jsonSave.prettyPrint(configData), false);
        }

    }

    protected final void saveContinentPackage() {
        OutputStream os = null;

        try {
            FileHandle fileData = Gdx.files.local("map/data/continents/packges/" + CFG.CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG);
            fileData.writeBytes(CFG.serialize(CFG.editor_Package_ContinentsData), false);
        } catch (IOException var11) {
            IOException ex = var11;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var10) {
                    Exception ex = var10;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

    }

    protected final void saveContinentPackagesData() {
        OutputStream os = null;

        try {
            FileHandle fileData = Gdx.files.local("map/data/continents/packges_data/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            fileData.writeBytes(CFG.serialize(CFG.editor_Continent_GameData), false);

            try {
                FileHandle file = Gdx.files.internal("map/data/continents/packges_data/Age_of_Civilizations");
                String tempTags = file.readString();
                if (tempTags.indexOf(CFG.EDITOR_ACTIVE_GAMEDATA_TAG) < 0) {
                    FileHandle fileSave = Gdx.files.local("map/data/continents/packges_data/Age_of_Civilizations");
                    fileSave.writeString(tempTags + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
                }
            } catch (GdxRuntimeException var14) {
                FileHandle fileSave = Gdx.files.local("map/data/continents/packges_data/Age_of_Civilizations");
                fileSave.writeString(CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
            }
        } catch (IOException var16) {
            IOException ex = var16;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var15) {
                    Exception ex = var15;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

    }

    protected final void saveRegionPackage() {
        OutputStream os = null;

        try {
            FileHandle fileData = Gdx.files.local("map/data/regions/packges/" + CFG.CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG);
            fileData.writeBytes(CFG.serialize(CFG.editor_Package_RegionsData), false);
        } catch (IOException var11) {
            IOException ex = var11;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var10) {
                    Exception ex = var10;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

    }

    protected final void saveRegionPackagesData() {
        OutputStream os = null;

        try {
            FileHandle fileData = Gdx.files.local("map/data/regions/packges_data/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            fileData.writeBytes(CFG.serialize(CFG.editor_Region_GameData), false);

            try {
                FileHandle file = Gdx.files.internal("map/data/regions/packges_data/Age_of_Civilizations");
                String tempTags = file.readString();
                if (tempTags.indexOf(CFG.EDITOR_ACTIVE_GAMEDATA_TAG) < 0) {
                    FileHandle fileSave = Gdx.files.local("map/data/regions/packges_data/Age_of_Civilizations");
                    fileSave.writeString(tempTags + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
                }
            } catch (GdxRuntimeException var14) {
                FileHandle fileSave = Gdx.files.local("map/data/regions/packges_data/Age_of_Civilizations");
                fileSave.writeString(CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
            }
        } catch (IOException var16) {
            IOException ex = var16;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var15) {
                    Exception ex = var15;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

    }

    protected final void saveLinesData() {
        OutputStream os = null;

        try {
            FileHandle fileData = Gdx.files.local("game/lines/" + CFG.editorLine_GameData.getImageName());
            fileData.writeBytes(CFG.serialize(CFG.editorLine_GameData), false);

            try {
                FileHandle file = Gdx.files.internal("game/lines/Age_of_Civilizations");
                String tempTags = file.readString();
                if (tempTags.indexOf(CFG.editorLine_GameData.getImageName()) < 0) {
                    FileHandle fileSave = Gdx.files.local("game/lines/Age_of_Civilizations");
                    fileSave.writeString(tempTags + CFG.editorLine_GameData.getImageName() + ";", false);
                }
            } catch (GdxRuntimeException var14) {
                FileHandle fileSave = Gdx.files.local("game/lines/Age_of_Civilizations");
                fileSave.writeString(CFG.editorLine_GameData.getImageName() + ";", false);
            }
        } catch (IOException var16) {
            IOException ex = var16;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var15) {
                    Exception ex = var15;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

    }

    protected final void saveDiplomacyColors() {
        OutputStream os = null;

        try {
            FileHandle fileData = Gdx.files.local("game/diplomacy_colors/packages/" + CFG.CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG);
            fileData.writeBytes(CFG.serialize(CFG.diplomacyColors_GameData), false);

            try {
                FileHandle file = Gdx.files.internal("game/diplomacy_colors/packages/Age_of_Civilizations");
                String tempTags = file.readString();
                if (tempTags.indexOf(CFG.CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG) < 0) {
                    FileHandle fileSave = Gdx.files.local("game/diplomacy_colors/packages/Age_of_Civilizations");
                    fileSave.writeString(tempTags + CFG.CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG + ";", false);
                }
            } catch (GdxRuntimeException var14) {
                FileHandle fileSave = Gdx.files.local("game/diplomacy_colors/packages/Age_of_Civilizations");
                fileSave.writeString(CFG.CREATE_PACKAGE_CONTINENT_GAME_DATA_TAG + ";", false);
            }
        } catch (IOException var16) {
            IOException ex = var16;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var15) {
                    Exception ex = var15;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

        CFG.toast.setInView(CFG.langManager.get("Saved"));
    }

    protected final void saveCity() {
        OutputStream os = null;

        try {
            FileHandle fileData = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + CFG.EDITOR_ACTIVE_GAMEDATA_TAG);
            CFG.editorCity.setCityLevel(CFG.getEditorCityLevel_Ref(CFG.editorCity.getCityLevel()));
            fileData.writeBytes(CFG.serialize(CFG.editorCity), false);

            try {
                FileHandle file;
                if (CFG.readLocalFiles()) {
                    file = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations");
                } else {
                    file = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations");
                }

                String tempTags = file.readString();
                if (tempTags.indexOf(CFG.EDITOR_ACTIVE_GAMEDATA_TAG) < 0) {
                    FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations");
                    fileSave.writeString(tempTags + CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
                }
            } catch (GdxRuntimeException var14) {
                FileHandle fileSave = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "data/" + "cities/" + "Age_of_Civilizations");
                fileSave.writeString(CFG.EDITOR_ACTIVE_GAMEDATA_TAG + ";", false);
            }
        } catch (IOException var16) {
            IOException ex = var16;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        } finally {
            if (os != null) {
                try {
                    ((OutputStream)os).close();
                } catch (Exception var15) {
                    Exception ex = var15;
                    if (CFG.LOGS) {
                        CFG.exceptionStack(ex);
                    }
                }
            }

        }

    }

    protected final int getProvinceArmy(int nProvinceID) {
        int out = 0;

        for(int i = 0; i < this.getProvince(nProvinceID).getCivsSize(); ++i) {
            out += this.getProvince(nProvinceID).getArmy(i);
        }

        return out;
    }

    protected final int getProvinceValue(int nProvinceID) {
        int out = 1;
        out += this.getProvinceValue_Terrain(nProvinceID);
        out += this.getProvinceValue_Capital(nProvinceID);
        out += this.getProvinceValue_PopulationGrowthRate(nProvinceID);
        out += this.getProvinceValue_DevelopmentLevel(nProvinceID);
        return out;
    }

    protected final int getProvinceValue_Terrain(int nProvinceID) {
        return CFG.terrainTypesManager.getBaseProvinceValue(this.getProvince(nProvinceID).getTerrainTypeID());
    }

    protected final int getProvinceValue_Capital(int nProvinceID) {
        return this.getProvince(nProvinceID).getIsCapital() ? 2 : 0;
    }

    protected final int getProvinceValue_PopulationGrowthRate(int nProvinceID) {
        return (int)(this.getProvince(nProvinceID).getGrowthRate_Population_WithFarm() * 6.0F);
    }

    protected final int getProvinceValue_DevelopmentLevel(int nProvinceID) {
        return (int)(this.getProvince(nProvinceID).getDevelopmentLevel() * 4.0F);
    }

    protected final Province getProvince(int ID) {
        return (Province)this.lProvinces.get(ID);
    }

    protected final int getProvincesSize() {
        return this.iProvincesSize;
    }

    protected final int countLandProvinces_NotWasteland() {
        int out = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (!this.getProvince(i).getSeaProvince() && this.getProvince(i).getWasteland() < 0) {
                ++out;
            }
        }

        return out;
    }

    protected final int countLandProvinces() {
        int out = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (!this.getProvince(i).getSeaProvince()) {
                ++out;
            }
        }

        return out;
    }

    protected final int countSeaProvinces() {
        int out = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (this.getProvince(i).getSeaProvince()) {
                ++out;
            }
        }

        return out;
    }

    protected final String countAvarageGrowthRate() {
        float out = 0.0F;
        int outSize = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (!this.getProvince(i).getSeaProvince()) {
                out += this.getProvince(i).getGrowthRate_Population_WithFarm();
                ++outSize;
            }
        }

        return "" + (int)(out * 100.0F / (float)outSize);
    }

    protected final String countAvarageGrowthRate(int nCivID) {
        float out = 0.0F;
        int outSize = 0;

        for(int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
            out += CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getGrowthRate_Population_WithFarm();
            ++outSize;
        }

        return "" + (int)(out * 100.0F / (float)outSize);
    }

    protected final int countContinentProvinces(int nContinentID) {
        int out = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (this.getProvince(i).getContinent() == nContinentID) {
                ++out;
            }
        }

        return out;
    }

    protected final int countRegionProvinces(int nRegionID) {
        int out = 0;

        for(int i = 0; i < this.getProvincesSize(); ++i) {
            if (!this.getProvince(i).getSeaProvince() && this.getProvince(i).getRegion() == nRegionID) {
                ++out;
            }
        }

        return out;
    }

    protected final String countAvarageDevelopmentLevel(int nCivID) {
        float out = 0.0F;
        int outSize = 0;

        for(int i = 0; i < this.getCiv(nCivID).getNumOfProvinces(); ++i) {
            out += this.getProvince(this.getCiv(nCivID).getProvinceID(i)).getDevelopmentLevel();
            ++outSize;
        }

        return CFG.getPercentage(out, (float)outSize, 4);
    }

    protected final float countAvarageDevelopmentLevel_Float(int nCivID) {
        float out = 0.0F;
        int outSize = 0;

        for(int i = 0; i < this.getCiv(nCivID).getNumOfProvinces(); ++i) {
            out += this.getProvince(this.getCiv(nCivID).getProvinceID(i)).getDevelopmentLevel();
            ++outSize;
        }

        CFG.game.getCiv(nCivID).fAverageDevelopment = out / (float)outSize;
        return CFG.game.getCiv(nCivID).fAverageDevelopment;
    }

    protected final MenuElement_Hover_v2 getHover_CapitalCity(int nCivID) {
        List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
        List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
        if ((CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCitiesSize() > 0 ? CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCity(0).getCityName() : CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getName()).length() > 0) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCitiesSize() > 0 ? CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCity(0).getCityName() : CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCivID(), CFG.PADDING, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Capital"), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
        } else {
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCivID()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getCivID(), CFG.PADDING, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Capital"), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
        }

        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ProvincePopulation") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.game.getProvince(CFG.game.getCiv(nCivID).getCapitalProvinceID()).getPopulationData().getPopulation()), CFG.COLOR_TEXT_POPULATION));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        return new MenuElement_Hover_v2(nElements);
    }

    protected final MenuElement_Hover_v2 getHover_CapitalCity_ByProvinceID(int nProvinceID) {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            if ((CFG.game.getProvince(nProvinceID).getCitiesSize() > 0 ? CFG.game.getProvince(nProvinceID).getCity(0).getCityName() : CFG.game.getProvince(nProvinceID).getName()).length() > 0) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(nProvinceID).getCitiesSize() > 0 ? CFG.game.getProvince(nProvinceID).getCity(0).getCityName() : CFG.game.getProvince(nProvinceID).getName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(nProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Capital"), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            } else {
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(nProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Capital"), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }

            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ProvincePopulation") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation()), CFG.COLOR_TEXT_POPULATION));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var4) {
            return null;
        }
    }

    protected final MenuElement_Hover_v2 getHover_LargestCity(int nProvinceID) {
        List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
        List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
        if ((CFG.game.getProvince(nProvinceID).getCitiesSize() > 0 ? CFG.game.getProvince(nProvinceID).getCity(0).getCityName() : CFG.game.getProvince(nProvinceID).getName()).length() > 0) {
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(nProvinceID).getCitiesSize() > 0 ? CFG.game.getProvince(nProvinceID).getCity(0).getCityName() : CFG.game.getProvince(nProvinceID).getName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(nProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("LargestCity"), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
        } else {
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.game.getProvince(nProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("LargestCity"), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
        }

        nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ProvincePopulation") + ": "));
        nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation()), CFG.COLOR_TEXT_POPULATION));
        nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
        nElements.add(new MenuElement_Hover_v2_Element2(nData));
        nData.clear();
        return new MenuElement_Hover_v2(nElements);
    }

    protected final boolean showTurnChangesInformation(int nCivID) {
        if (!CFG.isDesktop()) {
            return false;
        } else {
            return !CFG.SPECTATOR_MODE && CFG.FOG_OF_WAR != 0 ? CFG.game.isAlly(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID(), nCivID) : true;
        }
    }

    protected final MenuElement_Hover_v2 getHover_PopulationOfCiv(int nCivID) {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(nCivID));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(nCivID).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            int tempTotalPop = CFG.game.getCiv(nCivID).countPopulation();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempTotalPop), CFG.COLOR_TEXT_POPULATION));
            if (CFG.game.showTurnChangesInformation(nCivID)) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
                int turnPopChange = 0;

                for(int i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                    turnPopChange += CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).saveProvinceData.turnChange_Population;
                }

                if (turnPopChange > 0) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("+" + CFG.getNumberWithSpaces("" + turnPopChange), CFG.COLOR_TEXT_MODIFIER_POSITIVE));
                } else if (turnPopChange < 0) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.getNumberWithSpaces("" + turnPopChange), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                } else {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("+" + turnPopChange, CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                }

                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.time, CFG.PADDING, 0));
            } else {
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
            }

            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            List<Integer> tempNat = new ArrayList();
            List<Integer> tempNum = new ArrayList();

            int i;
            for(i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                for(int j = 0; j < CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getPopulationData().getNationalitiesSize(); ++j) {
                    boolean addNew = true;

                    for(i = 0; i < tempNat.size(); ++i) {
                        if ((Integer)tempNat.get(i) == CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getPopulationData().getCivID(j)) {
                            tempNum.set(i, (Integer)tempNum.get(i) + CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getPopulationData().getPopulationID(j));
                            addNew = false;
                            break;
                        }
                    }

                    if (addNew) {
                        tempNat.add(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getPopulationData().getCivID(j));
                        tempNum.add(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getPopulationData().getPopulationID(j));
                    }
                }
            }

            List<Integer> tempSortedNat = new ArrayList();
            List<Integer> tempSortedNum = new ArrayList();

            int nMax;
            while(tempNat.size() > 0) {
                nMax = 0;

                for(i = 1; i < tempNat.size(); ++i) {
                    if ((Integer)tempNum.get(nMax) < (Integer)tempNum.get(i)) {
                        nMax = i;
                    }
                }

                tempSortedNat.add(tempNat.get(nMax));
                tempSortedNum.add(tempNum.get(nMax));
                tempNat.remove(nMax);
                tempNum.remove(nMax);
            }

            if (CFG.menuManager.getInGameView() && CFG.FOG_OF_WAR == 2) {
                for(nMax = 0; nMax < tempSortedNat.size(); ++nMax) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.getMetCiv((Integer)tempSortedNat.get(nMax)) ? (Integer)tempSortedNat.get(nMax) : -1));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempSortedNum.get(nMax)), CFG.COLOR_TEXT_POPULATION));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("[" + CFG.getPercentage((Integer)tempSortedNum.get(nMax), tempTotalPop, 5) + "%]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(" " + (CFG.getMetCiv((Integer)tempSortedNat.get(nMax)) ? CFG.game.getCiv((Integer)tempSortedNat.get(nMax)).getCivName() : CFG.langManager.get("Undiscovered")), CFG.COLOR_TEXT_RANK_HOVER));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }
            } else {
                for(nMax = 0; nMax < tempSortedNat.size(); ++nMax) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag((Integer)tempSortedNat.get(nMax)));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempSortedNum.get(nMax)), CFG.COLOR_TEXT_POPULATION));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("[" + CFG.getPercentage((Integer)tempSortedNum.get(nMax), tempTotalPop, 5) + "%]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(" " + CFG.game.getCiv((Integer)tempSortedNat.get(nMax)).getCivName(), CFG.COLOR_TEXT_RANK_HOVER));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }
            }

            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var11) {
            return null;
        }
    }

    protected final MenuElement_Hover_v2 getHover_PopulationOfCiv_CreateAVassal() {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            int tempTotalPop = 0;

            for(int i = 0; i < this.getSelectedProvinces().getProvincesSize(); ++i) {
                tempTotalPop += this.getProvince(this.getSelectedProvinces().getProvince(i)).getPopulationData().getPopulation();
            }

            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Population") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempTotalPop), CFG.COLOR_TEXT_POPULATION));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            List<Integer> tempNat = new ArrayList();
            List<Integer> tempNum = new ArrayList();

            int i;
            for(i = 0; i < this.getSelectedProvinces().getProvincesSize(); ++i) {
                for(int j = 0; j < CFG.game.getProvince(this.getSelectedProvinces().getProvince(i)).getPopulationData().getNationalitiesSize(); ++j) {
                    boolean addNew = true;

                    for(i = 0; i < tempNat.size(); ++i) {
                        if ((Integer)tempNat.get(i) == CFG.game.getProvince(this.getSelectedProvinces().getProvince(i)).getPopulationData().getCivID(j)) {
                            tempNum.set(i, (Integer)tempNum.get(i) + CFG.game.getProvince(this.getSelectedProvinces().getProvince(i)).getPopulationData().getPopulationID(j));
                            addNew = false;
                            break;
                        }
                    }

                    if (addNew) {
                        tempNat.add(CFG.game.getProvince(this.getSelectedProvinces().getProvince(i)).getPopulationData().getCivID(j));
                        tempNum.add(CFG.game.getProvince(this.getSelectedProvinces().getProvince(i)).getPopulationData().getPopulationID(j));
                    }
                }
            }

            List<Integer> tempSortedNat = new ArrayList();
            List<Integer> tempSortedNum = new ArrayList();

            int nMax;
            while(tempNat.size() > 0) {
                nMax = 0;

                for(i = 1; i < tempNat.size(); ++i) {
                    if ((Integer)tempNum.get(nMax) < (Integer)tempNum.get(i)) {
                        nMax = i;
                    }
                }

                tempSortedNat.add(tempNat.get(nMax));
                tempSortedNum.add(tempNum.get(nMax));
                tempNat.remove(nMax);
                tempNum.remove(nMax);
            }

            if (CFG.menuManager.getInGameView() && CFG.FOG_OF_WAR == 2) {
                for(nMax = 0; nMax < tempSortedNat.size(); ++nMax) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag(CFG.getMetCiv((Integer)tempSortedNat.get(nMax)) ? (Integer)tempSortedNat.get(nMax) : -1));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempSortedNum.get(nMax)), CFG.COLOR_TEXT_POPULATION));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("[" + CFG.getPercentage((Integer)tempSortedNum.get(nMax), tempTotalPop, 5) + "%]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(" " + (CFG.getMetCiv((Integer)tempSortedNat.get(nMax)) ? CFG.game.getCiv((Integer)tempSortedNat.get(nMax)).getCivName() : CFG.langManager.get("Undiscovered")), CFG.COLOR_TEXT_RANK_HOVER));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }
            } else {
                for(nMax = 0; nMax < tempSortedNat.size(); ++nMax) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag((Integer)tempSortedNat.get(nMax)));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempSortedNum.get(nMax)), CFG.COLOR_TEXT_POPULATION));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("[" + CFG.getPercentage((Integer)tempSortedNum.get(nMax), tempTotalPop, 5) + "%]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(" " + CFG.game.getCiv((Integer)tempSortedNat.get(nMax)).getCivName(), CFG.COLOR_TEXT_RANK_HOVER));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }
            }

            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var10) {
            return null;
        }
    }

    protected final MenuElement_Hover_v2 getHover_TerrainTypeInfo(int nTerrainID, int nProvinceID) {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            nData.add(new MenuElement_Hover_v2_Element_Type_Color(CFG.terrainTypesManager.getColor(nTerrainID), 0, 0));
            nData.add(new MenuElement_Hover_v2_Element_Type_Terrain(nTerrainID, 0, CFG.PADDING));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.terrainTypesManager.getName(nTerrainID), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            if (!CFG.game.getProvince(CFG.ACTIVE_PROVINCE_INFO).getSeaProvince()) {
                if (CFG.terrainTypesManager.getDefense(nTerrainID) == 0.0F && CFG.terrainTypesManager.getMilitaryUpkeep(nTerrainID) == 0.0F && CFG.terrainTypesManager.getMovementCost(nTerrainID) == 0.0F && CFG.terrainTypesManager.getPopulationGrowth(nTerrainID) == 0.0F && CFG.terrainTypesManager.getEconomyGrowth(nTerrainID) == 0.0F && CFG.terrainTypesManager.getBuildCost(nTerrainID) != 0.0F) {
                }

                if (CFG.terrainTypesManager.getDefense(nTerrainID) != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("DefenseModifier") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (CFG.terrainTypesManager.getDefense(nTerrainID) > 0.0F ? "+" : "") + (int)(CFG.terrainTypesManager.getDefense(nTerrainID) * 100.0F) + "%", CFG.terrainTypesManager.getDefense(nTerrainID) == 0.0F ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (CFG.terrainTypesManager.getDefense(nTerrainID) > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.terrainTypesManager.getMilitaryUpkeep(nTerrainID) != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MilitaryUpkeep") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (CFG.terrainTypesManager.getMilitaryUpkeep(nTerrainID) > 0.0F ? "+" : "") + (int)(CFG.terrainTypesManager.getMilitaryUpkeep(nTerrainID) * 100.0F) + "%", CFG.terrainTypesManager.getMilitaryUpkeep(nTerrainID) == 0.0F ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (CFG.terrainTypesManager.getMilitaryUpkeep(nTerrainID) < 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.terrainTypesManager.getMovementCost(nTerrainID) != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MovementCostModifier") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (CFG.terrainTypesManager.getMovementCost(nTerrainID) > 0.0F ? "+" : "") + (int)(CFG.terrainTypesManager.getMovementCost(nTerrainID) * 100.0F) + "%", CFG.terrainTypesManager.getMovementCost(nTerrainID) == 0.0F ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (CFG.terrainTypesManager.getMovementCost(nTerrainID) < 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.terrainTypesManager.getPopulationGrowth(nTerrainID) != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("PopulationGrowthModifier") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (CFG.terrainTypesManager.getPopulationGrowth(nTerrainID) > 0.0F ? "+" : "") + (int)(CFG.terrainTypesManager.getPopulationGrowth(nTerrainID) * 100.0F) + "%", CFG.terrainTypesManager.getPopulationGrowth(nTerrainID) == 0.0F ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (CFG.terrainTypesManager.getPopulationGrowth(nTerrainID) > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.terrainTypesManager.getEconomyGrowth(nTerrainID) != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("EconomyGrowthModifier") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (CFG.terrainTypesManager.getEconomyGrowth(nTerrainID) > 0.0F ? "+" : "") + (int)(CFG.terrainTypesManager.getEconomyGrowth(nTerrainID) * 100.0F) + "%", CFG.terrainTypesManager.getEconomyGrowth(nTerrainID) == 0.0F ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (CFG.terrainTypesManager.getEconomyGrowth(nTerrainID) > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.terrainTypesManager.getBuildCost(nTerrainID) != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("BuildCostModifier") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + (CFG.terrainTypesManager.getBuildCost(nTerrainID) > 0.0F ? "+" : "") + (int)(CFG.terrainTypesManager.getBuildCost(nTerrainID) * 100.0F) + "%", CFG.terrainTypesManager.getBuildCost(nTerrainID) == 0.0F ? CFG.COLOR_TEXT_MODIFIER_NEUTRAL : (CFG.terrainTypesManager.getBuildCost(nTerrainID) < 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2)));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }
            }

            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var5) {
            return null;
        }
    }

    protected final MenuElement_Hover_v2 getHover_ProvincesOfCiv(int nCivID) {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(nCivID));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(nCivID).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            int nTotalProvinces = CFG.game.countLandProvinces_NotWasteland();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("NumberOfProvinces") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.getCiv(nCivID).getNumOfProvinces(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("/" + nTotalProvinces, CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(" [" + CFG.getPercentage(CFG.game.getCiv(nCivID).getNumOfProvinces(), nTotalProvinces, 4) + "%]", CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            List<Integer> tempCont = new ArrayList();
            List<Integer> tempNum = new ArrayList();

            int i;
            for(i = 0; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                boolean addNew = true;

                for(int j = 0; j < tempCont.size(); ++j) {
                    if ((Integer)tempCont.get(j) == CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getContinent()) {
                        tempNum.set(j, (Integer)tempNum.get(j) + 1);
                        addNew = false;
                        break;
                    }
                }

                if (addNew) {
                    tempCont.add(CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getContinent());
                    tempNum.add(1);
                }
            }

            for(i = 0; i < tempCont.size() && i < 10; ++i) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.map.getMapContinents().getName((Integer)tempCont.get(i)), CFG.map.getMapContinents().getColor((Integer)tempCont.get(i))));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.getNumberWithSpaces("" + tempNum.get(i)), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.provinces, CFG.PADDING, 0));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }

            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var10) {
            return null;
        }
    }

    protected final MenuElement_Hover_v2 getHover_LeaderOfCiv(int nCivID) {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            if (CFG.game.getCiv(nCivID).civGameData.leaderData != null) {
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(nCivID).civGameData.leaderData.getName(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(nCivID, CFG.PADDING, 0));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Born") + ": "));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.getCiv(nCivID).civGameData.leaderData.getDay() + " " + Game_Calendar.getMonthName(CFG.game.getCiv(nCivID).civGameData.leaderData.getMonth()) + " " + CFG.gameAges.getYear(CFG.game.getCiv(nCivID).civGameData.leaderData.getYear()), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(" - " + CFG.gameAges.getAge(CFG.gameAges.getAgeOfYear(CFG.game.getCiv(nCivID).civGameData.leaderData.getYear())).getName(), CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
                nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.time, CFG.PADDING, 0));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_AttackBonus != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AttackBonus") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_AttackBonus > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_AttackBonus * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_AttackBonus > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_rivals, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_DefenseBonus != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("DefenseBonus") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_DefenseBonus > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_DefenseBonus * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_DefenseBonus > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_rivals, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_PopGrowth != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("PopulationGrowthModifier") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_PopGrowth > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_PopGrowth * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_PopGrowth > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population_growth, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_EconomyGrowth != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("EconomyGrowthModifier") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_EconomyGrowth > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_EconomyGrowth * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_EconomyGrowth > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.economy, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeTaxation != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("IncomeTaxation") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeTaxation > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeTaxation * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeTaxation > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeProduction != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("IncomeProduction") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeProduction > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeProduction * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_IncomeProduction > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.development, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Administration != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Administration") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Administration > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Administration * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Administration < 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold2, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MilitaryUpkeep != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MilitaryUpkeep") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MilitaryUpkeep > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MilitaryUpkeep * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MilitaryUpkeep < 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_army, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Research != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Research") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Research > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Research * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_Research > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.research, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MovementPoints != 0.0F) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MovementPoints") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text((CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MovementPoints > 0.0F ? "+" : "") + (int)(CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MovementPoints * 100.0F) + "%", CFG.game.getCiv(nCivID).civGameData.leaderData.fModifier_MovementPoints > 0.0F ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEGATIVE2));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_movement_points, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }

                if (CFG.game.getCiv(nCivID).civGameData.leaderData.getWiki().length() > 0) {
                    nData.add(new MenuElement_Hover_v2_Element_Type_Space());
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                    nData.add(new MenuElement_Hover_v2_Element_Type_Flag(nCivID));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Wiki") + ": "));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.getCiv(nCivID).civGameData.leaderData.getWiki(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                    nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.wikipedia, CFG.PADDING, 0));
                    nElements.add(new MenuElement_Hover_v2_Element2(nData));
                    nData.clear();
                }
            } else {
                nData.add(new MenuElement_Hover_v2_Element_Type_Flag(nCivID));
                nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(nCivID).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                nElements.add(new MenuElement_Hover_v2_Element2(nData));
                nData.clear();
            }

            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var4) {
            return null;
        } catch (NullPointerException var5) {
            return null;
        }
    }

    protected final MenuElement_Hover_v2 getHover_RankOfCiv(int nCivID) {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("CivRank") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.getCiv(nCivID).getRankPosition() + "/" + CFG.game.getCivsSize(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.rank, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var4) {
            return null;
        }
    }

    protected final MenuElement_Hover_v2 getHover_TechnologyLevel(int nCivID) {
        try {
            List<MenuElement_Hover_v2_Element2> nElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> nData = new ArrayList();
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(nCivID));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Technology") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.getCiv(nCivID).getTechnologyLevel(), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("/2.0", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.technology, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("AverageDevelopment") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("" + CFG.game.countAvarageDevelopmentLevel(nCivID), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.development, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Space());
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Flag(nCivID));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("TechnologyPoints"), CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.technology, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("PopulationGrowthModifier") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("+" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH * 0.75F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_POP_GROWTH > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.population_growth, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("EconomyGrowthModifier") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("+" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ECONOMY_GROWTH * 0.75F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ECONOMY_GROWTH > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.economy, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("IncomeTaxation") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("+" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION * 0.2F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_TAXATION > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("IncomeProduction") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("+" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_PRODUCTION * 0.25F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_INCOME_PRODUCTION > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.development, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Administration") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("-" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION * 0.3F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_ADMINISTRATION > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.top_gold2, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("MilitaryUpkeep") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("-" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_MILITARY_UPKEEP * 0.35F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_MILITARY_UPKEEP > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.diplo_army, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("Research") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("+" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_RESEARCH * 0.75F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_RESEARCH > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.research, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            nData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ColonizationCost") + ": "));
            nData.add(new MenuElement_Hover_v2_Element_Type_Text("-" + String.format("%.1f", (float)CFG.game.getCiv(nCivID).civGameData.skills.POINTS_COLONIZATION * 1.0F).replace(',', '.') + "%", CFG.game.getCiv(nCivID).civGameData.skills.POINTS_COLONIZATION > 0 ? CFG.COLOR_TEXT_MODIFIER_POSITIVE : CFG.COLOR_TEXT_MODIFIER_NEUTRAL));
            nData.add(new MenuElement_Hover_v2_Element_Type_Image(Images.provinces, CFG.PADDING, 0));
            nElements.add(new MenuElement_Hover_v2_Element2(nData));
            nData.clear();
            return new MenuElement_Hover_v2(nElements);
        } catch (IndexOutOfBoundsException var4) {
            return null;
        }
    }

    protected final int getScenarioID() {
        return this.scenarioID;
    }

    protected final void setScenarioID(int scenarioID) {
        this.scenarioID = scenarioID;

        try {
            this.gameScenarios.sActiveScenarioTag = this.gameScenarios.getScenarioTag(this.getScenarioID());
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            this.gameScenarios.sActiveScenarioTag = "";
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void updateDaultScenarioID_ForMap() {
        int i = 0;

        while(true) {
            Game_Scenarios var10001 = this.gameScenarios;
            if (i >= Game_Scenarios.SCENARIOS_SIZE) {
                break;
            }

            if (this.gameScenarios.getScenarioTag(i).equals(CFG.map.getMapDefaultScenario(CFG.map.getActiveMapID()))) {
                this.scenarioID = i;
                this.gameScenarios.sActiveScenarioTag = this.gameScenarios.getScenarioTag(this.getScenarioID());
                break;
            }

            ++i;
        }

    }

    protected final void whitePeace(int iCivA, int iCivB) {
        this.setCivRelation_OfCivB(iCivA, iCivB, 0.0F);
        this.setCivRelation_OfCivB(iCivB, iCivA, 0.0F);
    }

    protected final void whitePeace_ReturnProvincesToRightfulOwners(int nCivA, int nCivB) {
        int i;
        int nProvinceID;
        int nArmy0;
        for(i = CFG.game.getCiv(nCivA).getNumOfProvinces() - 1; i >= 0; --i) {
            if (CFG.game.getProvince(CFG.game.getCiv(nCivA).getProvinceID(i)).getTrueOwnerOfProvince() == nCivB) {
                nProvinceID = CFG.game.getCiv(nCivA).getProvinceID(i);
                nArmy0 = CFG.game.getProvince(nProvinceID).getArmyCivID(nCivA);
                CFG.game.getProvince(nProvinceID).updateArmy(nCivA, 0);
                CFG.game.getProvince(nProvinceID).setCivID(nCivB, false, true);
                CFG.game.getProvince(nProvinceID).updateArmy(nCivA, nArmy0);
                CFG.gameAction.accessLost_MoveArmyToClosetsProvince(nCivA, nProvinceID);
            }
        }

        for(i = CFG.game.getCiv(nCivB).getNumOfProvinces() - 1; i >= 0; --i) {
            if (CFG.game.getProvince(CFG.game.getCiv(nCivB).getProvinceID(i)).getTrueOwnerOfProvince() == nCivA) {
                nProvinceID = CFG.game.getCiv(nCivB).getProvinceID(i);
                nArmy0 = CFG.game.getProvince(nProvinceID).getArmyCivID(nCivB);
                CFG.game.getProvince(nProvinceID).updateArmy(nCivB, 0);
                CFG.game.getProvince(nProvinceID).setCivID(nCivA, false, true);
                CFG.game.getProvince(nProvinceID).updateArmy(nCivB, nArmy0);
                CFG.gameAction.accessLost_MoveArmyToClosetsProvince(nCivB, nProvinceID);
            }
        }

    }

    protected final void acceptPeaceOffer(int iCivA, int iCivB, int nTruceNumOfTurns) {
        this.setCivRelation_OfCivB(iCivA, iCivB, Math.max(this.getCivRelation_OfCivB(iCivA, iCivB), 0.0F));
        this.setCivRelation_OfCivB(iCivB, iCivA, Math.max(this.getCivRelation_OfCivB(iCivB, iCivA), 0.0F));
        CFG.game.getCiv(iCivA).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Truce(iCivB));
        CFG.game.getCiv(iCivB).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_Truce(iCivA));
        CFG.game.getCiv(iCivA).getCivilization_Diplomacy_GameData().messageBox.removeMessage_TypeFrom(iCivB, Message_Type.WE_CAN_SIGN_PEACE);
        CFG.game.getCiv(iCivA).getCivilization_Diplomacy_GameData().messageBox.removeMessage_TypeFrom(iCivB, Message_Type.WE_CAN_SIGN_PEACE_STATUS_QUO);
        CFG.game.getCiv(iCivB).getCivilization_Diplomacy_GameData().messageBox.removeMessage_TypeFrom(iCivB, Message_Type.WE_CAN_SIGN_PEACE);
        CFG.game.getCiv(iCivB).getCivilization_Diplomacy_GameData().messageBox.removeMessage_TypeFrom(iCivA, Message_Type.WE_CAN_SIGN_PEACE_STATUS_QUO);
        CFG.historyManager.addHistoryLog(new HistoryLog_Peace(iCivA, iCivB));
        this.setCivTruce(iCivA, iCivB, nTruceNumOfTurns);
    }

    protected final boolean canDeclareWar_TribalColonize_NeedsToBorder(int iAgressorCivID, int iCivB) {
        if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(iCivB).getIdeologyID()).CAN_BECOME_CIVILIZED < 0) {
            return true;
        } else if (CFG.ideologiesManager.getIdeology(CFG.game.getCiv(iAgressorCivID).getIdeologyID()).CAN_BECOME_CIVILIZED >= 0) {
            return true;
        } else {
            for(int i = 0; i < this.getCiv(iCivB).getNumOfProvinces(); ++i) {
                for(int j = 0; j < this.getProvince(this.getCiv(iCivB).getProvinceID(i)).getNeighboringProvincesSize(); ++j) {
                    if (this.getProvince(this.getProvince(this.getCiv(iCivB).getProvinceID(i)).getNeighboringProvinces(j)).getCivID() == iAgressorCivID) {
                        return true;
                    }
                }
            }

            return false;
        }
    }

    protected final void declareWar(int iAgressorCivID, int iCivB, boolean forceWar) {
        if (iAgressorCivID != 0 && iCivB != 0 && iAgressorCivID != iCivB && !CFG.game.getCivsAtWar(iAgressorCivID, iCivB)) {
            if (CFG.game.getCivTruce(iAgressorCivID, iCivB) <= 0) {
                if (forceWar || this.canDeclareWar_TribalColonize_NeedsToBorder(iAgressorCivID, iCivB)) {
                    Save_Civ_GameData var10000 = CFG.game.getCiv(iAgressorCivID).civGameData;
                    var10000.civAggresionLevel += 0.025F + 0.575F * ((float)CFG.game.getCiv(iAgressorCivID).getNumOfProvinces() / (float)CFG.oAI.PLAYABLE_PROVINCES / 5.0F);
                    Game_Calendar.TURNS_SINCE_LAST_WAR = 0;
                    int i;
                    if (iAgressorCivID == CFG.game.getCiv(iCivB).getPuppetOfCivID()) {
                        for(i = 1; i < CFG.game.getCivsSize(); ++i) {
                            if (i != iAgressorCivID && i != iCivB && CFG.game.getCiv(i).getPuppetOfCivID() == iAgressorCivID) {
                                CFG.game.setCivRelation_OfCivB(i, iAgressorCivID, CFG.game.getCivRelation_OfCivB(i, iAgressorCivID) - 45.0F - (float)CFG.oR.nextInt(22));
                            }
                        }
                    }

                    this.war_CheckDiplomacy(iAgressorCivID, iCivB);
                    if (CFG.game.getCiv(iCivB).getPuppetOfCivID() != iCivB && this.getWarID(iAgressorCivID, CFG.game.getCiv(iCivB).getPuppetOfCivID()) >= 0) {
                        this.joinWar(iCivB, iAgressorCivID, this.getWarID(iAgressorCivID, CFG.game.getCiv(iCivB).getPuppetOfCivID()));
                    } else {
                        for(i = 0; i < CFG.game.getCiv(iCivB).civGameData.iVassalsSize; ++i) {
                            if (this.getWarID(iAgressorCivID, ((Vassal_GameData)CFG.game.getCiv(iCivB).civGameData.lVassals.get(i)).iCivID) >= 0) {
                                this.joinWar(iCivB, iAgressorCivID, this.getWarID(iAgressorCivID, ((Vassal_GameData)CFG.game.getCiv(iCivB).civGameData.lVassals.get(i)).iCivID));
                                return;
                            }
                        }

                        if (CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() != iAgressorCivID && this.getWarID(iCivB, CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID()) >= 0) {
                            this.joinWar(iAgressorCivID, iCivB, this.getWarID(iCivB, CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID()));
                        } else {
                            for(i = 0; i < CFG.game.getCiv(iAgressorCivID).civGameData.iVassalsSize; ++i) {
                                if (this.getWarID(iCivB, ((Vassal_GameData)CFG.game.getCiv(iAgressorCivID).civGameData.lVassals.get(i)).iCivID) >= 0) {
                                    this.joinWar(iAgressorCivID, iCivB, this.getWarID(iCivB, ((Vassal_GameData)CFG.game.getCiv(iAgressorCivID).civGameData.lVassals.get(i)).iCivID));
                                    return;
                                }
                            }

                            this.setCivRelation_OfCivB(iAgressorCivID, iCivB, -100.0F);
                            this.setCivRelation_OfCivB(iCivB, iAgressorCivID, -100.0F);
                            this.addWarData(iAgressorCivID, iCivB);

                            for(i = CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.iWarPreparationsSize - 1; i >= 0; --i) {
                                if (((AI_WarPreparations)CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.warPreparations.get(i)).onCivID == iCivB) {
                                    CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.warPreparations.remove(i);
                                    CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.iWarPreparationsSize = CFG.game.getCiv(iAgressorCivID).civGameData.civPlans.warPreparations.size();
                                }
                            }

                            for(i = CFG.game.getCiv(iCivB).civGameData.civPlans.iWarPreparationsSize - 1; i >= 0; --i) {
                                if (((AI_WarPreparations)CFG.game.getCiv(iCivB).civGameData.civPlans.warPreparations.get(i)).onCivID == iAgressorCivID) {
                                    CFG.game.getCiv(iCivB).civGameData.civPlans.warPreparations.remove(i);
                                    CFG.game.getCiv(iCivB).civGameData.civPlans.iWarPreparationsSize = CFG.game.getCiv(iCivB).civGameData.civPlans.warPreparations.size();
                                }
                            }

                            for(i = 1; i < CFG.game.getCivsSize(); ++i) {
                                if (i != iCivB && i != iAgressorCivID && CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                                    if (this.getDefensivePact(i, iCivB) > 0) {
                                        this.joinWar(i, iAgressorCivID, this.getWarID(iAgressorCivID, iCivB));
                                    } else if (this.getGuarantee(i, iCivB) > 0) {
                                        this.joinWar(i, iAgressorCivID, this.getWarID(iAgressorCivID, iCivB));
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
                                    int j;
                                    if (CFG.game.getCiv(iAgressorCivID).getAllianceID() <= 0) {
                                        if (CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() != CFG.game.getCiv(iAgressorCivID).getCivID()) {
                                            for(i = 0; i < CFG.game.getPlayersSize(); ++i) {
                                                if (CFG.game.getCivsAtWar(CFG.game.getPlayer(i).getCivID(), iCivB) && CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() == CFG.game.getPlayer(i).getCivID()) {
                                                    CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iAgressorCivID, iCivB));
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        for(i = 0; i < CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilizationsSize(); ++i) {
                                            if (CFG.game.getCiv(CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilization(i)).getNumOfProvinces() > 0 && CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilization(i) != iAgressorCivID) {
                                                for(j = 0; j < CFG.game.getPlayersSize(); ++j) {
                                                    if (CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iAgressorCivID).getAllianceID() == CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getAllianceID() && iAgressorCivID != CFG.game.getPlayer(j).getCivID() && CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).getCivilization(i) != CFG.game.getPlayer(j).getCivID()) {
                                                        CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iAgressorCivID, iCivB));
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    if (CFG.game.getCiv(iCivB).getAllianceID() > 0) {
                                        for(i = 0; i < CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilizationsSize(); ++i) {
                                            if (CFG.game.getCiv(CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilization(i)).getNumOfProvinces() > 0 && CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilization(i) != iCivB) {
                                                for(j = 0; j < CFG.game.getPlayersSize(); ++j) {
                                                    if (CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iCivB).getAllianceID() == CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getAllianceID() && iCivB != CFG.game.getPlayer(j).getCivID() && CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).getCivilization(i) != CFG.game.getPlayer(j).getCivID()) {
                                                        CFG.game.getCiv(CFG.game.getPlayer(j).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iCivB, iAgressorCivID));
                                                    }
                                                }
                                            }
                                        }
                                    } else if (CFG.game.getCiv(iCivB).getPuppetOfCivID() != CFG.game.getCiv(iCivB).getCivID()) {
                                        for(i = 0; i < CFG.game.getPlayersSize(); ++i) {
                                            if (CFG.game.getCivsAtWar(CFG.game.getPlayer(i).getCivID(), iAgressorCivID) && CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getNumOfProvinces() > 0 && CFG.game.getCiv(iCivB).getPuppetOfCivID() == CFG.game.getPlayer(i).getCivID()) {
                                                CFG.game.getCiv(CFG.game.getPlayer(i).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_JoinedAWar(iCivB, iAgressorCivID));
                                                break;
                                            }
                                        }
                                    }
                                } catch (IndexOutOfBoundsException var6) {
                                }
                            }

                            DiplomacyManager.updateFriendlyCiv(iAgressorCivID, iCivB);
                        }
                    }
                }
            }
        }
    }

    protected final void joinWar(int iCivA, int iWarAgainstCivID, int nWarID) {
        if (iCivA != 0 && iWarAgainstCivID != 0 && iCivA != iWarAgainstCivID && !CFG.game.getCivsAtWar(iCivA, iWarAgainstCivID)) {
            this.war_CheckDiplomacy(iCivA, iWarAgainstCivID);
            if (nWarID >= 0 && nWarID < this.getWarsSize()) {
                this.setCivRelation_OfCivB(iCivA, iWarAgainstCivID, -100.0F);
                this.setCivRelation_OfCivB(iWarAgainstCivID, iCivA, -100.0F);

                int i;
                for(i = CFG.game.getCiv(iWarAgainstCivID).civGameData.civPlans.iWarPreparationsSize - 1; i >= 0; --i) {
                    if (((AI_WarPreparations)CFG.game.getCiv(iWarAgainstCivID).civGameData.civPlans.warPreparations.get(i)).onCivID == iCivA) {
                        CFG.game.getCiv(iWarAgainstCivID).civGameData.civPlans.warPreparations.remove(i);
                        CFG.game.getCiv(iWarAgainstCivID).civGameData.civPlans.iWarPreparationsSize = CFG.game.getCiv(iWarAgainstCivID).civGameData.civPlans.warPreparations.size();
                    }
                }

                for(i = CFG.game.getCiv(iCivA).civGameData.civPlans.iWarPreparationsSize - 1; i >= 0; --i) {
                    if (((AI_WarPreparations)CFG.game.getCiv(iCivA).civGameData.civPlans.warPreparations.get(i)).onCivID == iWarAgainstCivID) {
                        CFG.game.getCiv(iCivA).civGameData.civPlans.warPreparations.remove(i);
                        CFG.game.getCiv(iCivA).civGameData.civPlans.iWarPreparationsSize = CFG.game.getCiv(iCivA).civGameData.civPlans.warPreparations.size();
                    }
                }

                CFG.historyManager.addHistoryLog(new HistoryLog_WarDeclaration(iCivA, iWarAgainstCivID));
                if (CFG.game.getCiv(iCivA).getAllianceID() > 0) {
                    for(i = 0; i < CFG.game.getAlliance(CFG.game.getCiv(iCivA).getAllianceID()).getCivilizationsSize(); ++i) {
                        if (CFG.game.getAlliance(CFG.game.getCiv(iCivA).getAllianceID()).getCivilization(i) != iCivA && CFG.game.getCiv(CFG.game.getAlliance(CFG.game.getCiv(iCivA).getAllianceID()).getCivilization(i)).getNumOfProvinces() > 0 && CFG.game.getCivsAtWar(iWarAgainstCivID, CFG.game.getAlliance(CFG.game.getCiv(iCivA).getAllianceID()).getCivilization(i))) {
                            int tempWar = CFG.game.getWarID(CFG.game.getAlliance(CFG.game.getCiv(iCivA).getAllianceID()).getCivilization(i), iWarAgainstCivID);
                            if (tempWar >= 0) {
                                nWarID = tempWar;
                                break;
                            }
                        }
                    }
                }

                if (this.getWar(nWarID).getIsAggressor(iWarAgainstCivID)) {
                    this.getWar(nWarID).addDefender(iCivA);
                } else {
                    this.getWar(nWarID).addAggressor(iCivA);
                }

                CFG.game.getCiv(iCivA).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_War(iWarAgainstCivID, iCivA));
                CFG.game.getCiv(iWarAgainstCivID).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_War(iCivA, iWarAgainstCivID));
                if (iWarAgainstCivID != CFG.game.getCiv(iWarAgainstCivID).getPuppetOfCivID() && CFG.game.getCiv(iWarAgainstCivID).getPuppetOfCivID() != iCivA) {
                    CFG.game.getCiv(CFG.game.getCiv(iWarAgainstCivID).getPuppetOfCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_War_CivIsAtWar(iWarAgainstCivID, iCivA));
                }

                if (iCivA != CFG.game.getCiv(iCivA).getPuppetOfCivID() && CFG.game.getCiv(iCivA).getPuppetOfCivID() != iWarAgainstCivID) {
                    CFG.game.getCiv(CFG.game.getCiv(iCivA).getPuppetOfCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_War_CivIsAtWar(iCivA, iWarAgainstCivID));
                }
            }

            DiplomacyManager.updateFriendlyCiv(iCivA, iWarAgainstCivID);
        }
    }

    protected final void war_CheckDiplomacy(int iAgressorCivID, int iCivB) {
        if (this.getCivNonAggressionPact(iAgressorCivID, iCivB) > 0) {
            this.setCivNonAggressionPact(iAgressorCivID, iCivB, 0);
        }

        if (this.getMilitaryAccess(iAgressorCivID, iCivB) > 0) {
            this.setMilitaryAccess(iAgressorCivID, iCivB, 0);
            CFG.gameAction.accessLost_UpdateArmies(iCivB, iAgressorCivID);
        }

        if (this.getMilitaryAccess(iCivB, iAgressorCivID) > 0) {
            this.setMilitaryAccess(iCivB, iAgressorCivID, 0);
            CFG.gameAction.accessLost_UpdateArmies(iAgressorCivID, iCivB);
        }

        if (this.getDefensivePact(iAgressorCivID, iCivB) > 0) {
            this.setDefensivePact(iAgressorCivID, iCivB, 0);
        }

        if (this.getGuarantee(iAgressorCivID, iCivB) > 0) {
            this.setGuarantee(iAgressorCivID, iCivB, 0);
        }

        if (this.getGuarantee(iCivB, iAgressorCivID) > 0) {
            this.setGuarantee(iCivB, iAgressorCivID, 0);
        }

        if (CFG.game.getCiv(iAgressorCivID).getPuppetOfCivID() == iCivB) {
            CFG.game.getCiv(iAgressorCivID).setPuppetOfCivID(iAgressorCivID);
            CFG.gameAction.accessLost_UpdateArmies(iCivB, iAgressorCivID);
            CFG.gameAction.accessLost_UpdateArmies(iAgressorCivID, iCivB);
            if (CFG.game.getCiv(iCivB).getControlledByPlayer()) {
                this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iCivB, iAgressorCivID);
            }

            if (CFG.game.getCiv(iAgressorCivID).getControlledByPlayer()) {
                this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iAgressorCivID, iCivB);
            }
        }

        if (CFG.game.getCiv(iCivB).getPuppetOfCivID() == iAgressorCivID) {
            CFG.game.getCiv(iCivB).setPuppetOfCivID(iCivB);
            CFG.gameAction.accessLost_UpdateArmies(iCivB, iAgressorCivID);
            CFG.gameAction.accessLost_UpdateArmies(iAgressorCivID, iCivB);
            if (CFG.game.getCiv(iCivB).getControlledByPlayer()) {
                this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iCivB, iAgressorCivID);
            }

            if (CFG.game.getCiv(iAgressorCivID).getControlledByPlayer()) {
                this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iAgressorCivID, iCivB);
            }
        }

        if (CFG.game.getCiv(iAgressorCivID).getAllianceID() > 0 && CFG.game.getCiv(iAgressorCivID).getAllianceID() == CFG.game.getCiv(iCivB).getAllianceID()) {
            int tAllianceID = CFG.game.getCiv(iAgressorCivID).getAllianceID();
            CFG.game.getAlliance(CFG.game.getCiv(iCivB).getAllianceID()).removeCivilization(iCivB);
            CFG.game.getCiv(iCivB).setAllianceID(0);
            CFG.game.getAlliance(CFG.game.getCiv(iAgressorCivID).getAllianceID()).removeCivilization(iAgressorCivID);
            CFG.game.getCiv(iAgressorCivID).setAllianceID(0);
            CFG.gameAction.accessLost_UpdateArmies(iCivB, iAgressorCivID);
            CFG.gameAction.accessLost_UpdateArmies(iAgressorCivID, iCivB);
            if (CFG.game.getCiv(iCivB).getControlledByPlayer()) {
                this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iCivB, iAgressorCivID);
            }

            if (CFG.game.getCiv(iAgressorCivID).getControlledByPlayer()) {
                this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iAgressorCivID, iCivB);
            }

            for(int i = 0; i < CFG.game.getAlliance(tAllianceID).getCivilizationsSize(); ++i) {
                CFG.gameAction.accessLost_UpdateArmies(iCivB, CFG.game.getAlliance(tAllianceID).getCivilization(i));
                CFG.gameAction.accessLost_UpdateArmies(CFG.game.getAlliance(tAllianceID).getCivilization(i), iCivB);
                CFG.gameAction.accessLost_UpdateArmies(iAgressorCivID, CFG.game.getAlliance(tAllianceID).getCivilization(i));
                CFG.gameAction.accessLost_UpdateArmies(CFG.game.getAlliance(tAllianceID).getCivilization(i), iAgressorCivID);
                if (CFG.game.getCiv(iCivB).getControlledByPlayer()) {
                    this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iCivB, CFG.game.getAlliance(tAllianceID).getCivilization(i));
                }

                if (CFG.game.getCiv(iAgressorCivID).getControlledByPlayer()) {
                    this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(iAgressorCivID, CFG.game.getAlliance(tAllianceID).getCivilization(i));
                }

                if (CFG.game.getCiv(CFG.game.getAlliance(tAllianceID).getCivilization(i)).getControlledByPlayer()) {
                    this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(CFG.game.getAlliance(tAllianceID).getCivilization(i), iAgressorCivID);
                    this.war_CheckDiplomacy_AccessLost_UpdateFogOfWar(CFG.game.getAlliance(tAllianceID).getCivilization(i), iCivB);
                }
            }

            this.checkAlliances();
        }

    }

    protected final void war_CheckDiplomacy_AccessLost_UpdateFogOfWar(int nPlayerCivID, int inCivID) {
        try {
            if (CFG.FOG_OF_WAR > 0) {
                int nPlayerID = CFG.game.getPlayerID_ByCivID(nPlayerCivID);
                if (nPlayerID >= 0) {
                    int i;
                    for(i = 0; i < CFG.game.getCiv(inCivID).getNumOfProvinces(); ++i) {
                        CFG.game.getProvince(CFG.game.getCiv(inCivID).getProvinceID(i)).updateFogOfWar(nPlayerID);
                        CFG.game.getProvince(CFG.game.getCiv(inCivID).getProvinceID(i)).updateDrawArmy();
                    }

                    for(i = 0; i < CFG.game.getCiv(inCivID).getArmyInAnotherProvinceSize(); ++i) {
                        CFG.game.getProvince(CFG.game.getCiv(inCivID).getArmyInAnotherProvince(i)).updateFogOfWar(nPlayerID);
                        CFG.game.getProvince(CFG.game.getCiv(inCivID).getArmyInAnotherProvince(i)).updateDrawArmy();
                    }
                }
            }
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            CFG.exceptionStack(ex);
        }

    }

    protected final void ressetVassal_CivID(int iCivID) {
        this.getCiv(iCivID).setPuppetOfCivID(iCivID);
    }

    protected final void setVassal_OfCiv(int iCivID_Lord, int iCivID_Vassal) {
        if (this.getCiv(iCivID_Lord).getPuppetOfCivID() == iCivID_Vassal) {
            this.getCiv(iCivID_Lord).setPuppetOfCivID(iCivID_Lord);
        }

        this.getCiv(iCivID_Vassal).setPuppetOfCivID(iCivID_Lord);
    }

    protected final float getCivRelation_OfCivB(int iCivA, int iCivB) {
        try {
            return this.getCiv(iCivA).getRelation(iCivB - 1);
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0.0F;
        }
    }

    protected final void setCivRelation_OfCivB(int iCivA, int iCivB, float nOpinion) {
        try {
            this.getCiv(iCivA).setRelation(iCivB - 1, nOpinion);
            if ((int)nOpinion == -100) {
                this.getCiv(iCivB).setRelation(iCivA - 1, nOpinion);
            }
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final int getGuarantee(int iCivA, int iCivB) {
        try {
            return this.getCiv(iCivA).getGuarantee(iCivB - 1);
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final boolean setGuarantee(int iCivA, int iCivB, int nTurns) {
        try {
            return this.getCiv(iCivA).setGuarantee(iCivB - 1, nTurns);
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected final int getMilitaryAccess(int iCivA, int iCivB) {
        try {
            return this.getCiv(iCivA).getMilitaryAccess(iCivB - 1);
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final boolean setMilitaryAccess(int iCivA, int iCivB, int nTurns) {
        try {
            return this.getCiv(iCivA).setMilitaryAccess(iCivB - 1, nTurns);
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected final int getCivNonAggressionPact(int iCivA, int iCivB) {
        try {
            return iCivA < iCivB ? this.getCiv(iCivA).getNonAggressionPact(iCivB - iCivA - 1) : this.getCiv(iCivB).getNonAggressionPact(iCivA - iCivB - 1);
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final int getCivTruce(int iCivA, int iCivB) {
        try {
            return iCivA < iCivB ? this.getCiv(iCivA).getTruce(iCivB - iCivA - 1) : this.getCiv(iCivB).getTruce(iCivA - iCivB - 1);
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final boolean setCivTruce(int iCivA, int iCivB, int iNumOfTurns) {
        try {
            return iCivA < iCivB ? this.getCiv(iCivA).setTruce(iCivB - iCivA - 1, iNumOfTurns) : this.getCiv(iCivB).setTruce(iCivA - iCivB - 1, iNumOfTurns);
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected final boolean setCivNonAggressionPact(int iCivA, int iCivB, int iNumOfTurns) {
        try {
            return iCivA < iCivB ? this.getCiv(iCivA).setNonAggressionPact(iCivB - iCivA - 1, iNumOfTurns) : this.getCiv(iCivB).setNonAggressionPact(iCivA - iCivB - 1, iNumOfTurns);
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected final int getDefensivePact(int iCivA, int iCivB) {
        try {
            return iCivA < iCivB ? this.getCiv(iCivA).getDefensivePact(iCivB - iCivA - 1) : this.getCiv(iCivB).getDefensivePact(iCivA - iCivB - 1);
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final boolean setDefensivePact(int iCivA, int iCivB, int iNumOfTurns) {
        try {
            return iCivA < iCivB ? this.getCiv(iCivA).setDefensivePact(iCivB - iCivA - 1, iNumOfTurns) : this.getCiv(iCivB).setDefensivePact(iCivA - iCivB - 1, iNumOfTurns);
        } catch (IndexOutOfBoundsException var5) {
            IndexOutOfBoundsException ex = var5;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected final boolean getCivsAtWar(int iCivA, int iCivB) {
        try {
            return (int)this.getCivRelation_OfCivB(iCivA, iCivB) <= -100;
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected final boolean getCivsAreAllied(int iCivA, int iCivB) {
        try {
            return this.getCiv(iCivA).getAllianceID() > 0 && this.getCiv(iCivA).getAllianceID() == this.getCiv(iCivB).getAllianceID();
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected boolean isAlly(int iCivA, int nCivID) {
        return iCivA == nCivID || CFG.game.getCivsAreAllied(nCivID, iCivA) || CFG.game.getCiv(iCivA).getPuppetOfCivID() == nCivID || CFG.game.getCiv(nCivID).getPuppetOfCivID() == iCivA;
    }

    protected final boolean getSeaProvinceAttack(int iCivA, int nProvinceID) {
        for(int i = 1; i < this.getProvince(nProvinceID).getCivsSize(); ++i) {
            if (this.getCivsAtWar(iCivA, this.getProvince(nProvinceID).getCivID(i))) {
                return true;
            }
        }

        return false;
    }

    protected final boolean getCivsInAlliance(int iCivA, int iCivB) {
        try {
            return this.getCiv(iCivA).getAllianceID() > 0 && this.getCiv(iCivA).getAllianceID() == this.getCiv(iCivB).getAllianceID();
        } catch (IndexOutOfBoundsException var4) {
            IndexOutOfBoundsException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return false;
        }
    }

    protected final boolean isAtPeace(int nCivID) {
        int i;
        for(i = nCivID + 1; i < this.getCivsSize(); ++i) {
            if (this.getCiv(i).getNumOfProvinces() > 0 && (int)this.getCivRelation_OfCivB(nCivID, i) == -100) {
                return false;
            }
        }

        for(i = nCivID - 1; i > 0; --i) {
            if (this.getCiv(i).getNumOfProvinces() > 0 && (int)this.getCivRelation_OfCivB(nCivID, i) == -100) {
                return false;
            }
        }

        return true;
    }

    protected final void moveCapitalToTheLargestCity(int nCivID) {
        if (CFG.game.getCiv(nCivID).getNumOfProvinces() > 0) {
            int nLargestCity = CFG.game.getCiv(nCivID).getProvinceID(0);

            for(int i = 1; i < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++i) {
                if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(i)).getPopulationData().getPopulation() > CFG.game.getProvince(nLargestCity).getPopulationData().getPopulation()) {
                    nLargestCity = CFG.game.getCiv(nCivID).getProvinceID(i);
                }
            }

            CFG.game.getCiv(nCivID).setCapitalProvinceID(nLargestCity);
        }

    }

    protected final boolean haveArmy_FogOfWarCheck(int nProvinceID, int nCivID) {
        for(int i = 0; i < this.getProvince(nProvinceID).getCivsSize(); ++i) {
            if (this.getProvince(nProvinceID).getCivID(i) == nCivID || this.getCiv(this.getProvince(nProvinceID).getCivID(i)).getPuppetOfCivID() == nCivID || this.getCiv(nCivID).getPuppetOfCivID() == this.getProvince(nProvinceID).getCivID(i) || this.getCiv(nCivID).getAllianceID() > 0 && this.getCiv(nCivID).getAllianceID() == this.getCiv(this.getProvince(nProvinceID).getCivID(i)).getAllianceID()) {
                return true;
            }
        }

        return false;
    }

    protected final boolean isPlayerAlly_FogOfWarCheck(int nPlayerCivID, int nCivID) {
        return nPlayerCivID == nCivID || this.getCiv(nCivID).getPuppetOfCivID() == nPlayerCivID || this.getCiv(nPlayerCivID).getPuppetOfCivID() == nCivID || this.getCivsAreAllied(nPlayerCivID, nCivID);
    }

    protected final Civilization getCiv(int i) {
        try {
            return (Civilization)this.lCivs.get(i);
        } catch (IndexOutOfBoundsException var3) {
            return (Civilization)this.lCivs.get(0);
        }
    }

    protected final int getCivsSize() {
        return this.iCivsSize;
    }

    protected final Player getPlayer(int i) {
        return (Player)this.lPlayers.get(i);
    }

    protected final int getPlayerID_ByCivID(int nCivID) {
        for(int i = 0; i < this.getPlayersSize(); ++i) {
            if (this.getPlayer(i).getCivID() == nCivID) {
                return i;
            }
        }

        return -1;
    }

    protected final void setActiveProvinceID(int nActiveProvinceID) {
        try {
            this.setActiveProvince_ExtraAction.extraAction(nActiveProvinceID);
            int oldActiveProvinceID;
            if (this.iActiveProvince >= 0) {
                if (this.getProvince(this.iActiveProvince).getSeaProvince()) {
                    for(oldActiveProvinceID = 0; oldActiveProvinceID < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++oldActiveProvinceID) {
                        if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)) {
                            if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getSeaProvince()) {
                                this.getProvince(this.iActiveProvince).getProvinceBordersSeaBySea(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).updateDrawProvinceBorderSeaBySea();
                            } else {
                                this.removeDrawProvinceBorder_LandBySea(this.iActiveProvince, this.getProvince(this.iActiveProvince).getProvinceBordersLandBySea_ID(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)));
                                this.getProvince(this.iActiveProvince).getProvinceBordersLandBySea(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).updateDrawProvinceBorder(this.iActiveProvince);
                            }
                        } else if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getSeaProvince()) {
                            this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getProvinceBordersSeaBySea(this.iActiveProvince).updateDrawProvinceBorderSeaBySea();
                        } else {
                            this.removeDrawProvinceBorder_LandBySea(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID), this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getProvinceBordersLandBySea_ID(this.iActiveProvince));
                            this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getProvinceBordersLandBySea(this.iActiveProvince).updateDrawProvinceBorder(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID));
                        }
                    }
                } else {
                    for(oldActiveProvinceID = 0; oldActiveProvinceID < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++oldActiveProvinceID) {
                        if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)) {
                            if (this.getProvince(this.iActiveProvince).getProvinceBordersLandByLand(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getIsCivilizationBorder()) {
                                if (this.isActiveCivRegion_CivID(this.getProvince(this.iActiveProvince).getCivID(), this.getProvince(this.iActiveProvince).getCivRegionID())) {
                                    ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.iActiveProvince).getCivID()))).getRegionStyleID(this.getProvince(this.iActiveProvince).getCivRegionID()))).updatePB(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID));
                                } else if (this.isActiveCivRegion_CivID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivID(), this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivRegionID())) {
                                    ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivID()))).getRegionStyleID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivRegionID()))).updatePB(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID));
                                } else {
                                    this.getProvince(this.iActiveProvince).getProvinceBordersLandByLand(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).updateDrawProvinceBorder(this.iActiveProvince);
                                }
                            } else {
                                this.getProvince(this.iActiveProvince).getProvinceBordersLandByLand(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).updateDrawProvinceBorder(this.iActiveProvince);
                            }
                        } else if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getProvinceBordersLandByLand(this.iActiveProvince).getIsCivilizationBorder()) {
                            if (this.isActiveCivRegion_CivID(this.getProvince(this.iActiveProvince).getCivID(), this.getProvince(this.iActiveProvince).getCivRegionID())) {
                                ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.iActiveProvince).getCivID()))).getRegionStyleID(this.getProvince(this.iActiveProvince).getCivRegionID()))).updatePB(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID), this.iActiveProvince);
                            } else if (this.isActiveCivRegion_CivID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivID(), this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivRegionID())) {
                                ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivID()))).getRegionStyleID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getCivRegionID()))).updatePB(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID), this.iActiveProvince);
                            } else {
                                this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getProvinceBordersLandByLand(this.iActiveProvince).updateDrawProvinceBorder(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID));
                            }
                        } else {
                            this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID)).getProvinceBordersLandByLand(this.iActiveProvince).updateDrawProvinceBorder(this.getProvince(this.iActiveProvince).getNeighboringProvinces(oldActiveProvinceID));
                        }
                    }
                }
            }

            oldActiveProvinceID = this.iActiveProvince;
            this.iActiveProvince = nActiveProvinceID;
            this.activeProvince_Animation_Data.resetAnimationData();
            if (oldActiveProvinceID >= 0) {
                this.getProvince(oldActiveProvinceID).updateDrawArmy();
            }

            if (this.iActiveProvince >= 0) {
                this.getProvince(this.iActiveProvince).updateDrawArmy();
                CFG.menuManager.getColorPicker().getColorPickerAction().setActiveProvince_Action();
            }

            if (CFG.menuManager.getInGameView()) {
                if (!CFG.chooseProvinceMode && !CFG.regroupArmyMode) {
                    this.checkProvinceActionMenu();
                }

                if (CFG.menuManager.getInGame_ProvinceBuild_Visible()) {
                    if (this.getActiveProvinceID() < 0) {
                        CFG.menuManager.setVisible_InGame_ProvinceBuild(false, false);
                    } else if (this.getActiveProvinceID() != oldActiveProvinceID) {
                        if (CFG.game.getProvince(this.getActiveProvinceID()).getCivID() != CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()) {
                            CFG.menuManager.setVisible_InGame_ProvinceBuild(false, false);
                        } else {
                            BuildingsManager.iBuildInProvinceID = this.getActiveProvinceID();
                            CFG.menuManager.setVisible_InGame_ProvinceBuild(true, true);
                        }
                    }
                }

                if (CFG.viewsManager.getActiveViewID() >= 0) {
                    CFG.viewsManager.getActiveView().updateActiveProvinceID_ExtraAction(oldActiveProvinceID, this.getActiveProvinceID());
                }

                CFG.gameAction.updateInGame_ProvinceInfo();
            }

            if (CFG.isAndroid()) {
                CFG.menuManager.resetHoverActive();
            }

            this.lTIME_ACTIVE_CITIES = System.currentTimeMillis();
            if (this.iActiveProvince >= 0) {
                int i;
                if (this.getProvince(this.iActiveProvince).getSeaProvince()) {
                    for(i = 0; i < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++i) {
                        if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)) {
                            if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getSeaProvince()) {
                                this.activeProvinceBorder_SeaBySea_Style.update(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(i));
                            } else {
                                this.addDrawProvinceBorder_LandBySea(this.iActiveProvince, this.getProvince(this.iActiveProvince).getProvinceBordersLandBySea_ID(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)));
                                this.activeProvinceBorder_LandBySea_Style.update(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(i));
                            }
                        } else if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getSeaProvince()) {
                            this.activeProvinceBorder_SeaBySea_Style.update(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i), this.iActiveProvince);
                        } else {
                            this.addDrawProvinceBorder_LandBySea(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i), this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getProvinceBordersLandBySea_ID(this.iActiveProvince));
                            this.activeProvinceBorder_LandBySea_Style.update(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i), this.iActiveProvince);
                        }
                    }
                } else {
                    for(i = 0; i < this.getProvince(this.iActiveProvince).getNeighboringProvincesSize(); ++i) {
                        if (this.iActiveProvince < this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)) {
                            if (this.getProvince(this.iActiveProvince).getProvinceBordersLandByLand(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getIsCivilizationBorder()) {
                                if (this.isActiveCivRegion_CivID(this.getProvince(this.iActiveProvince).getCivID(), this.getProvince(this.iActiveProvince).getCivRegionID())) {
                                    ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.iActiveProvince).getCivID()))).getRegionStyleID(this.getProvince(this.iActiveProvince).getCivRegionID()))).updatePB(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(i));
                                } else if (this.isActiveCivRegion_CivID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivID(), this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivRegionID())) {
                                    ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivID()))).getRegionStyleID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivRegionID()))).updatePB(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(i));
                                } else {
                                    this.activeProvinceBorder_LandByLand_Style.update(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(i));
                                }
                            } else {
                                this.activeProvinceBorder_LandByLand_Style.update(this.iActiveProvince, this.getProvince(this.iActiveProvince).getNeighboringProvinces(i));
                            }
                        } else if (this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getProvinceBordersLandByLand(this.iActiveProvince).getIsCivilizationBorder()) {
                            if (this.isActiveCivRegion_CivID(this.getProvince(this.iActiveProvince).getCivID(), this.getProvince(this.iActiveProvince).getCivRegionID())) {
                                ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.iActiveProvince).getCivID()))).getRegionStyleID(this.getProvince(this.iActiveProvince).getCivRegionID()))).updatePB(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i), this.iActiveProvince);
                            } else if (this.isActiveCivRegion_CivID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivID(), this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivRegionID())) {
                                ((Civilization_Region_Style)this.lCivRegion_Styles.get(((Civilization_Region_Active)this.lActive_CivRegion.get(this.getCivRegionID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivID()))).getRegionStyleID(this.getProvince(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i)).getCivRegionID()))).updatePB(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i), this.iActiveProvince);
                            } else {
                                this.activeProvinceBorder_LandByLand_Style.update(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i), this.iActiveProvince);
                            }
                        } else {
                            this.activeProvinceBorder_LandByLand_Style.update(this.getProvince(this.iActiveProvince).getNeighboringProvinces(i), this.iActiveProvince);
                        }
                    }
                }
            }

            CFG.setRender_3(true);
        } catch (NullPointerException var4) {
            NullPointerException ex = var4;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final void updateProvinceNameWidth(int nProvinceID) {
        try {
            if (nProvinceID >= 0) {
                CFG.fontMain.getData().setScale(0.8F);
                CFG.glyphLayout.setText(CFG.fontMain, this.getProvince(nProvinceID).getName());
                CFG.iProvinceNameWidth = (int)CFG.glyphLayout.width;
                CFG.fontMain.getData().setScale(1.0F);
            } else {
                CFG.iProvinceNameWidth = 0;
            }
        } catch (NullPointerException var3) {
            CFG.iProvinceNameWidth = 0;
        } catch (IllegalArgumentException var4) {
            CFG.iProvinceNameWidth = 0;
        } catch (IndexOutOfBoundsException var5) {
            CFG.iProvinceNameWidth = 0;
        } catch (IllegalStateException var6) {
            CFG.iProvinceNameWidth = 0;
        }

    }

    protected final void updateProvinceNameWidth(String sText) {
        CFG.fontMain.getData().setScale(0.8F);
        CFG.glyphLayout.setText(CFG.fontMain, sText);
        CFG.iProvinceNameWidth = (int)CFG.glyphLayout.width;
        CFG.fontMain.getData().setScale(1.0F);
    }

    protected final int getActiveProvinceID() {
        return this.iActiveProvince;
    }

    protected final Game_Scenarios getGameScenarios() {
        return this.gameScenarios;
    }

    protected final int getPlayersSize() {
        return this.iPlayersSize;
    }

    protected final List<Region> getRegions() {
        return this.lRegions;
    }

    protected final void updateRegionsSize() {
        this.iRegionsSize = this.lRegions.size();
    }

    protected final int getRegionID(int nProvinceID) {
        for(int i = 0; i < this.iRegionsSize; ++i) {
            for(int j = 0; j < ((Region)this.lRegions.get(i)).getProvincesSize(); ++j) {
                if (((Region)this.lRegions.get(i)).getProvince(j) == nProvinceID) {
                    return i;
                }
            }
        }

        Gdx.app.log("AoC", "REGION ERROR: " + nProvinceID);
        return 0;
    }

    protected final int getProvinceInViewID(int iID) {
        try {
            return (Integer)this.lProvincesInView.get(iID);
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final int getSeaProvinceInViewID(int iID) {
        try {
            return (Integer)this.lSeaProvincesInView.get(iID);
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final int getWastelandProvinceInViewID(int iID) {
        try {
            return (Integer)this.lWastelandProvincesInView.get(iID);
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return 0;
        }
    }

    protected final Province_Animation2 getProvinceAnimation_Active_Data() {
        return this.activeProvince_Animation_Data;
    }

    protected final Province_Animation_MoveUnits2 getProvinceAnimation_Highlighted_Data() {
        return this.highlightedProvince_AnimationData;
    }

    protected final int getAvailableCivilizations() {
        return this.iAvailableCivilizations;
    }

    protected final void setAvailableCivilizations(int iAvailableCivilizations) {
        this.iAvailableCivilizations = iAvailableCivilizations;
    }

    protected final void setUpdateProvincesInView(boolean updateProvincesInView) {
        this.updateProvincesInView = updateProvincesInView;
    }

    protected final RandomTurnOrder getRTO() {
        return this.oRTO;
    }

    protected final Selected_Provinces getSelectedProvinces() {
        return this.selectedProvinces;
    }

    protected int getPeaceTreaty_GameDataID(String sTag) {
        for(int i = this.lPeaceTreaties.size() - 1; i >= 0; --i) {
            if (((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).PEACE_TREATY_TAG.equals(sTag)) {
                return i;
            }
        }

        return -1;
    }

    protected boolean getPeaceTreaty_GameData_AlreadySent(int nCivA, int nCivB) {
        for(int i = this.lPeaceTreaties.size() - 1; i >= 0; --i) {
            for(int j = 0; j < ((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).peaceTreaty_GameData.lCivsData_Defenders.size(); ++j) {
                int k;
                if (((PeaceTreaty_Civs)((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).peaceTreaty_GameData.lCivsData_Defenders.get(j)).iCivID == nCivA) {
                    for(k = 0; k < ((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).peaceTreaty_GameData.lCivsData_Aggressors.size(); ++k) {
                        if (((PeaceTreaty_Civs)((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).peaceTreaty_GameData.lCivsData_Aggressors.get(k)).iCivID == nCivB) {
                            return true;
                        }
                    }
                } else if (((PeaceTreaty_Civs)((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).peaceTreaty_GameData.lCivsData_Defenders.get(j)).iCivID == nCivB) {
                    for(k = 0; k < ((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).peaceTreaty_GameData.lCivsData_Aggressors.size(); ++k) {
                        if (((PeaceTreaty_Civs)((PeaceTreaty_GameData_MessageData)this.lPeaceTreaties.get(i)).peaceTreaty_GameData.lCivsData_Aggressors.get(k)).iCivID == nCivA) {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }

    protected final void addLoadArmiesWidth_ErrorIDs(int nProvinceID) {
        for(int i = this.loadArmiesWidth_ErrorIDs.size() - 1; i >= 0; --i) {
            if ((Integer)this.loadArmiesWidth_ErrorIDs.get(i) == nProvinceID) {
                return;
            }
        }

        this.loadArmiesWidth_ErrorIDs.add(nProvinceID);
    }

    protected final void updateLoadArmiesWidth_ErrorIDs(SpriteBatch oSB) {
        for(int i = this.loadArmiesWidth_ErrorIDs.size() - 1; i >= 0; --i) {
            try {
                for(int j = 0; j < CFG.game.getProvince((Integer)this.loadArmiesWidth_ErrorIDs.get(i)).getCivsSize(); ++j) {
                    CFG.game.getProvince((Integer)this.loadArmiesWidth_ErrorIDs.get(i)).updateArmyWidth(j);
                }
            } catch (IndexOutOfBoundsException var4) {
            }

            this.loadArmiesWidth_ErrorIDs.remove(i);
        }

    }

    protected interface SetActiveProvince_ExtraAction {
        void extraAction(int var1);
    }

    private class DrawProvinceBorder_LandBySeaIDs {
        int iProvinceID;
        int withProvinceID;

        DrawProvinceBorder_LandBySeaIDs(int iProvinceID, int withProvinceID) {
            this.iProvinceID = iProvinceID;
            this.withProvinceID = withProvinceID;
        }
    }

    interface HighlightedProvince_Animation_UpdateOffset {
        void updateOffset();
    }

    interface ActiveProvinceBorderStyle {
        void update(int var1, int var2);
    }

    protected interface DrawMoveUnitsArmy {
        void drawMoveUnitsArmy(SpriteBatch var1, float var2);
    }
}
