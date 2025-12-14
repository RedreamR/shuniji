//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import team.rainfall.fluctlight.Fluctlight;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

class AI {
    protected boolean doneLoadingOrders = false;
    protected int iLoadingTurnActionsOfCivID = 0;
    public List<AI_Style> lAI_Styles = new ArrayList();
    protected int NUM_OF_CIVS_IN_THE_GAME = 0;
    protected int PLAYABLE_PROVINCES = 1;
    protected int MIN_NUM_OF_RIVALS = 1;
    protected List<List<AI_Frontline>> lFrontLines = new ArrayList();
    protected List<Integer> lNeutralProvincesWithSeaAccess = new ArrayList();
    protected int iNeutralProvincesWithSeaAccessSize = 0;
    protected List<Integer> lWastelandProvincesWithSeaAccess = new ArrayList();
    protected static int REBUILD_PERSONALITY = 87;
    protected static final int STATUS_QUO_TURNS = 39;
    protected static final int STATUS_QUO_TURNS_NO_ONE_ATTACKED = 19;
    protected static final int STATUS_QUO_NO_PROGRESS = 49;
    protected static final int STATUS_QUO_TOO_LONG = 299;
    protected int iNumOfColonizedProvinces = 0;
    protected final int DANGER_EXTRA_AT_WAR = 450;
    protected Expand expandNeutral;

    protected AI() {
        this.updateExpand();
        rfSystem.loadFontMain();
        this.lAI_Styles.add(new AI_Style());
        this.lAI_Styles.add(new AI_Style_Communism());
        this.lAI_Styles.add(new AI_Style_Horde());
        this.lAI_Styles.add(new AI_Style_Fascism());
        this.lAI_Styles.add(new AI_Style_CityState());
        this.lAI_Styles.add(new AI_Style_Tribal());
        this.lAI_Styles.add(new AI_Style_Rebels());
        this.lAI_Styles.add(new AI_Style_Rainfall());
        this.build_RebuildPersonality();
    }

    protected final int getAIStyle_ByTag(String nTag) {
        for (int i = 0; i < this.lAI_Styles.size(); ++i) {
            if (((AI_Style) this.lAI_Styles.get(i)).TAG.equals(nTag)) {
                return i;
            }
        }

        return 0;
    }

    protected final AI_Style getAI_Style(int i) {
        try {
            return (AI_Style) this.lAI_Styles.get(i);
        } catch (IndexOutOfBoundsException var3) {
            IndexOutOfBoundsException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }

            return (AI_Style) this.lAI_Styles.get(0);
        }
    }

    protected final void resetNeutralProvincesWithSeaAccess() {
        this.lNeutralProvincesWithSeaAccess.clear();
        this.iNeutralProvincesWithSeaAccessSize = 0;
    }

    protected final void addNeutralProvincesWithSeaAccess(int nProvinceID) {
        this.lNeutralProvincesWithSeaAccess.add(nProvinceID);
    }

    protected final void resetWastelandProvincesWithSeaAccess() {
        this.lWastelandProvincesWithSeaAccess.clear();
    }

    protected final void addWastelandProvincesWithSeaAccess(int nProvinceID) {
        this.lWastelandProvincesWithSeaAccess.add(nProvinceID);
    }

    protected final void build_RebuildPersonality() {
        REBUILD_PERSONALITY = 79 + CFG.oR.nextInt(20);
    }

    protected final void checkCurrentWars_LookingForPeace() {
        try {
            for (int i = 0; i < CFG.game.getWarsSize(); ++i) {
                int j;
                int k;
                for (j = 0; j < CFG.game.getWar(i).getDefendersSize(); ++j) {
                    if (CFG.game.getCiv(CFG.game.getWar(i).getDefenderID(j).getCivID()).getNumOfProvinces() == 0 && !CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getWar(i).getDefenderID(j).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                        for (k = 0; k < CFG.game.getWar(i).getAggressorsSize(); ++k) {
                            if (!CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getWar(i).getAggressorID(k).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                                CFG.game.getCiv(CFG.game.getWar(i).getAggressorID(k).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_WeCanSignPeace(CFG.game.getWar(i).getDefenderID(j).getCivID()));
                            }
                        }
                    }
                }

                for (j = 0; j < CFG.game.getWar(i).getAggressorsSize(); ++j) {
                    if (CFG.game.getCiv(CFG.game.getWar(i).getAggressorID(j).getCivID()).getNumOfProvinces() == 0 && !CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getWar(i).getAggressorID(j).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                        for (k = 0; k < CFG.game.getWar(i).getDefendersSize(); ++k) {
                            if (!CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getWar(i).getDefenderID(k).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                                CFG.game.getCiv(CFG.game.getWar(i).getDefenderID(k).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_WeCanSignPeace(CFG.game.getWar(i).getAggressorID(j).getCivID()));
                            }
                        }
                    }
                }

                if (CFG.game.getWar(i).iLastFight_InTunrs > (CFG.game.getWar(i).wasAnyAttack ? 39 : 19) || CFG.game.getWar(i).iLastTurn_ConqueredProvince < Game_Calendar.TURN_ID - 49 || CFG.game.getWar(i).getWarTurnID() < Game_Calendar.TURN_ID - (299 + CFG.game.getCivsSize())) {
                    for (j = 0; j < CFG.game.getWar(i).getAggressorsSize(); ++j) {
                        if (!CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getWar(i).getAggressorID(j).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                            for (k = 0; k < CFG.game.getWar(i).getDefendersSize(); ++k) {
                                if (!CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game.getWar(i).getDefenderID(k).getCivID()).getIdeologyID()).REVOLUTIONARY) {
                                    CFG.game.getCiv(CFG.game.getWar(i).getDefenderID(k).getCivID()).getCivilization_Diplomacy_GameData().messageBox.addMessage(new Message_WeCanSignPeace(CFG.game.getWar(i).getAggressorID(j).getCivID()));
                                }
                            }
                        }
                    }
                }
            }
        } catch (IndexOutOfBoundsException var4) {
            CFG.exceptionStack(var4);
        } catch (NullPointerException var5) {
            NullPointerException ex = var5;
            CFG.exceptionStack(ex);
        }

    }

    protected final void turnOrders() {
        this.doneLoadingOrders = false;
        try {
            int i;
            for (i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (!CFG.game.getCiv(i).getControlledByPlayer()) {
                    if (Game_Calendar.TURN_ID % REBUILD_PERSONALITY == i % REBUILD_PERSONALITY && CFG.oR.nextInt(100) > 54) {
                        CFG.game.getCiv(i).buildCivPersonality();
                    } else if (Game_Calendar.TURN_ID % CFG.game.getCiv(i).civGameData.civPersonality.REBUILD_PERSONALITY_MORE_OFTEN == i % CFG.game.getCiv(i).civGameData.civPersonality.REBUILD_PERSONALITY_MORE_OFTEN && CFG.oR.nextInt(100) > 28) {
                        CFG.game.getCiv(i).buildCivPersonality_MoreOften();
                    }
                } else {
                    if (CFG.game.getCiv(i).autoMode) {
                        for (AI_Style style : lAI_Styles) {
                            if (style instanceof AI_Style_Rainfall) {
                                style.moveAtWar(i);
                            }
                        }
                    }
                    if (CFG.game.getCiv(i).autoAssimilates) {
                        for (AI_Style style : lAI_Styles) {
                            if (style instanceof AI_Style_Rainfall) {
                                style.assimilateProvinces(i);
                            }
                        }
                    }
                }
            }

            this.checkCurrentWars_LookingForPeace();
            ArrayList<Future<?>> futureList = new ArrayList<>();
            final int[] workingNum = {0};
            long startTime = System.currentTimeMillis();
            for (i = 1; i < CFG.game.getCivsSize(); ++i) {
                if (rfSystem.INSTANCE.enableFluctlight) {
                    workingNum[0]++;
                    int finalI = i;
                     futureList.add(Fluctlight.getInstance().executor.submit(new Callable<Object>() {
                        @Override
                        public Object call() throws Exception {
                            try {
                                //Gdx.app.log("Fluctlight"," ADD THREAD");
                                if (!CFG.game.getCiv(finalI).getControlledByPlayer()) {
                                    if (CFG.game.getCiv(finalI).getNumOfProvinces() > 0) {
                                        AI.this.iLoadingTurnActionsOfCivID = finalI;
                                        CFG.setRender_3(true);
                                        ((AI_Style) AI.this.lAI_Styles.get(CFG.game.getCiv(finalI).getAI_Style())).turnOrdersEssential(finalI);
                                        ((AI_Style) AI.this.lAI_Styles.get(CFG.game.getCiv(finalI).getAI_Style())).turnOrders(finalI);
                                    } else {
                                        ((AI_Style) AI.this.lAI_Styles.get(CFG.game.getCiv(finalI).getAI_Style())).respondToMessages(finalI);
                                    }
                                }
                            } catch (IndexOutOfBoundsException var8) {
                                CFG.exceptionStack(var8);
                            } catch (ArithmeticException var9) {
                                CFG.exceptionStack(var9);
                            } catch (NullPointerException var10) {
                                NullPointerException ex = var10;
                                CFG.exceptionStack(ex);
                            }
                            //Gdx.app.log("TE","REMOVE TASK");
                            workingNum[0]--;
                            return null;
                        }
                    }));
                     if(workingNum[0] >= 4){
                         int sleepCounter = 0;
                         while ( workingNum[0] >= 4){
                             try {
                                 Thread.sleep(1L);
                                 sleepCounter++;
                                 if(sleepCounter > 100){
                                     Gdx.app.log("AoC","Fluctlight Task timeout!!!!");
                                     for(int j=0;j < futureList.size();j++){
                                         futureList.get(j).cancel(true);
                                         workingNum[0]--;
                                     }
                                 }
                             } catch (InterruptedException e) {
                                 throw new RuntimeException(e);
                             }
                         }
                     }
                } else {
                    try {
                        if (!CFG.game.getCiv(i).getControlledByPlayer()) {
                            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                                this.iLoadingTurnActionsOfCivID = i;
                                CFG.setRender_3(true);
                                ((AI_Style) this.lAI_Styles.get(CFG.game.getCiv(i).getAI_Style())).turnOrdersEssential(i);
                                ((AI_Style) this.lAI_Styles.get(CFG.game.getCiv(i).getAI_Style())).turnOrders(i);
                            } else {
                                ((AI_Style) this.lAI_Styles.get(CFG.game.getCiv(i).getAI_Style())).respondToMessages(i);
                            }
                        }
                    } catch (IndexOutOfBoundsException var8) {
                        CFG.exceptionStack(var8);
                    } catch (ArithmeticException var9) {
                        CFG.exceptionStack(var9);
                    } catch (NullPointerException var10) {
                        NullPointerException ex = var10;
                        CFG.exceptionStack(ex);
                    }
                }
            }
            for(Future future:futureList){
                try {
                    if(future.isCancelled()){
                        continue;
                    }
                    future.get();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }
            }
            for (i = Game_Calendar.TURN_ID % 6; i < CFG.game.getCivsSize(); i += 6) {
                if (!CFG.game.getCiv(i).getControlledByPlayer()) {
                    ((AI_Style) this.lAI_Styles.get(CFG.game.getCiv(i).getAI_Style())).manageVassalsTribute(i);
                }
            }
            //Gdx.app.log("TE","End AI turn "+System.currentTimeMillis()+" Start "+startTime);
        } finally {
            this.doneLoadingOrders = true;
        }
    }

    protected final void updateMinRivals() {
        this.MIN_NUM_OF_RIVALS = (int) Math.min(3.0, Math.ceil((double) ((float) (CFG.oAI.NUM_OF_CIVS_IN_THE_GAME - 1) / 2.0F)));
    }

    protected final void buildAIData() {
        int j;
        int i;
        this.resetNeutralProvincesWithSeaAccess();
        this.resetWastelandProvincesWithSeaAccess();
        this.iNumOfColonizedProvinces = 0;
        this.NUM_OF_CIVS_IN_THE_GAME = 0;
        for (i = 1; i < CFG.game.getCivsSize(); ++i) {
            CFG.game.getCiv(i).setSeaAccess(0);
            CFG.game.getCiv(i).clearSeaAccess_Provinces();
            CFG.game.getCiv(i).clearSeaAccess_PortProvinces();
            CFG.game.getCiv(i).setBordersWithEnemy(0);
            CFG.game.getCiv(i).setIsAtWar(false);
            CFG.game.getCiv(i).setCanExpandOnContinent(false);
            CFG.game.getCiv(i).setNumOfNeighboringNeutralProvinces(0);
            CFG.game.getCiv((int) i).lArmiesPosition.clear();
            CFG.game.getCiv((int) i).iArmiesPositionSize = 0;
            CFG.game.getCiv((int) i).lBorderWithCivs.clear();
            CFG.game.getCiv((int) i).iBorderWithCivsSize = 0;
            CFG.game.getCiv((int) i).iAveragePopulation = 1;
            CFG.game.getCiv((int) i).lBordersWithNeutralProvincesID.clear();
            CFG.game.getCiv((int) i).lBordersWithWastelandProvincesID.clear();
            CFG.game.getCiv((int) i).civGameData.civPlans.updateObsolateMissions();
            CFG.game.countAvarageDevelopmentLevel_Float(i);
            CFG.game.getCiv((int) i).lProvincesWithHighRevRisk.clear();
            CFG.game.getCiv((int) i).isAtWarWithCivs.clear();
            CFG.game.getCiv((int) i).iNumOf_Forts = 0;
            CFG.game.getCiv((int) i).iNumOf_Towers = 0;
            CFG.game.getCiv((int) i).iNumOf_Ports = 0;
            CFG.game.getCiv((int) i).iNumOf_Farms = 0;
            CFG.game.getCiv((int) i).iNumOf_Farms_ProvincesPossibleToBuild = 0;
            CFG.game.getCiv((int) i).iNumOf_Workshops = 0;
            CFG.game.getCiv((int) i).iNumOf_Libraries = 0;
            CFG.game.getCiv((int) i).iNumOf_Armories = 0;
            CFG.game.getCiv((int) i).iNumOf_SuppliesCamp = 0;
            this.iNumOfColonizedProvinces += CFG.game.getCiv((int) i).civGameData.lColonies_Founded.size();
        }
        CFG.viewsManager.updateMaxPopulation();
        CFG.viewsManager.updateMaxEconomy();
        for (i = 1; i < CFG.game.getCivsSize() - 1; ++i) {
            for (j = i + 1; j < CFG.game.getCivsSize(); ++j) {
                if (!CFG.game.getCivsAtWar(i, j)) continue;
                CFG.game.getCiv(i).setIsAtWar(true);
                CFG.game.getCiv(j).setIsAtWar(true);
                CFG.game.getCiv((int) i).isAtWarWithCivs.add(j);
                CFG.game.getCiv((int) j).isAtWarWithCivs.add(i);
            }
            for (j = 0; j < CFG.game.getCiv(i).getCivRegionsSize(); ++j) {
                CFG.game.getCiv((int) i).getCivRegion((int) j).iAveragePotential = 0;
            }
        }
        for (i = 0; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() <= 0) continue;
            ++this.NUM_OF_CIVS_IN_THE_GAME;
            if (CFG.game.getCiv(i).isAtWar()) {
                ++CFG.game.getCiv((int) i).civGameData.iNumOfTurnsAtWar;
                continue;
            }
            CFG.game.getCiv((int) i).civGameData.iNumOfTurnsAtWar -= 2;
            if (CFG.game.getCiv((int) i).civGameData.iNumOfTurnsAtWar >= 0) continue;
            CFG.game.getCiv((int) i).civGameData.iNumOfTurnsAtWar = 0;
        }
        this.updateMinRivals();
        this.PLAYABLE_PROVINCES = 0;
        block5:
        for (i = 0; i < CFG.game.getProvincesSize(); ++i) {
            if (CFG.game.getProvince(i).getSeaProvince()) continue;
            if (CFG.game.getProvince(i).getWasteland() >= 0) {
                if (!Game_Calendar.getColonizationOfWastelandIsEnabled()) continue;
                for (j = 0; j < CFG.game.getProvince(i).getNeighboringSeaProvincesSize(); ++j) {
                    if (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getLevelOfPort() != -2)
                        continue;
                    this.addWastelandProvincesWithSeaAccess(i);
                    continue block5;
                }
                continue;
            }
            this.buildProvinceData(i);
            ++this.PLAYABLE_PROVINCES;
        }
        for (i = 1; i < CFG.game.getCivsSize(); ++i) {
            for (j = 0; j < CFG.game.getCiv(i).getCivRegionsSize(); ++j) {
                if (CFG.game.getCiv(i).getCivRegion(j).getProvincesSize() <= 0) continue;
                CFG.game.getCiv((int) i).getCivRegion((int) j).iAveragePotential /= CFG.game.getCiv(i).getCivRegion(j).getProvincesSize();
            }
            CFG.game.getCiv((int) i).iArmiesPositionSize = CFG.game.getCiv((int) i).lArmiesPosition.size();
            CFG.game.getCiv((int) i).iAveragePopulation = CFG.game.getCiv(i).getNumOfProvinces() > 0 ? (CFG.game.getCiv((int) i).iAveragePopulation /= CFG.game.getCiv(i).getNumOfProvinces()) : 1;
            for (j = 0; j < CFG.game.getCiv(i).getConstructionsSize(); ++j) {
                if (CFG.game.getCiv((int) i).getConstruction((int) j).constructionType == ConstructionType.FARM) {
                    ++CFG.game.getCiv((int) i).iNumOf_Farms;
                    continue;
                }
                if (CFG.game.getCiv((int) i).getConstruction((int) j).constructionType == ConstructionType.ARMOURY) {
                    ++CFG.game.getCiv((int) i).iNumOf_Armories;
                    continue;
                }
                if (CFG.game.getCiv((int) i).getConstruction((int) j).constructionType == ConstructionType.TOWER) {
                    ++CFG.game.getCiv((int) i).iNumOf_Towers;
                    continue;
                }
                if (CFG.game.getCiv((int) i).getConstruction((int) j).constructionType == ConstructionType.LIBRARY) {
                    ++CFG.game.getCiv((int) i).iNumOf_Libraries;
                    continue;
                }
                if (CFG.game.getCiv((int) i).getConstruction((int) j).constructionType == ConstructionType.PORT) {
                    ++CFG.game.getCiv((int) i).iNumOf_Ports;
                    continue;
                }
                if (CFG.game.getCiv((int) i).getConstruction((int) j).constructionType == ConstructionType.FORT) {
                    ++CFG.game.getCiv((int) i).iNumOf_Forts;
                    continue;
                }
                if (CFG.game.getCiv((int) i).getConstruction((int) j).constructionType != ConstructionType.SUPPLY)
                    continue;
                ++CFG.game.getCiv((int) i).iNumOf_SuppliesCamp;
            }
        }
        this.lFrontLines.clear();
        for (i = 1; i < CFG.game.getCivsSize(); ++i) {
            ArrayList<AI_Frontline> nFrontline = new ArrayList<AI_Frontline>();
            if (CFG.game.getCiv(i).getNumOfProvinces() > 0) {
                for (int j2 = 0; j2 < CFG.game.getCiv(i).getCivRegionsSize(); ++j2) {
                    for (int k = 0; k < CFG.game.getCiv(i).getCivRegion(j2).getProvincesSize(); ++k) {
                        if (CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getDangerLevel() <= 0)
                            continue;
                        for (int u = 0; u < CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvincesSize(); ++u) {
                            if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID() <= 0 || CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID() == i || CFG.game.getCivsAreAllied(i, CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID()) || CFG.game.getCiv(i).getPuppetOfCivID() == CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID() || CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID()).getPuppetOfCivID() == i || CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID()).getPuppetOfCivID() == CFG.game.getCiv(i).getPuppetOfCivID())
                                continue;
                            boolean addNew = true;
                            for (int o = 0; o < nFrontline.size(); ++o) {
                                if (((AI_Frontline) nFrontline.get((int) o)).iRegionID != j2 || ((AI_Frontline) nFrontline.get((int) o)).iWithCivID != CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID())
                                    continue;
                                addNew = false;
                                ((AI_Frontline) nFrontline.get((int) o)).lProvinces.add(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k));
                                if (!CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getBordersWithEnemy())
                                    break;
                                ((AI_Frontline) nFrontline.get((int) o)).bordersWithEnemy = true;
                                break;
                            }
                            if (!addNew) continue;
                            nFrontline.add(new AI_Frontline(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k), j2, CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getNeighboringProvinces(u)).getCivID(), CFG.game.getProvince(CFG.game.getCiv(i).getCivRegion(j2).getProvince(k)).getBordersWithEnemy()));
                        }
                    }
                }
            }
            this.lFrontLines.add(nFrontline);
        }
        for (i = 1; i < CFG.game.getCivsSize(); ++i) {
            if (CFG.game.getCiv(i).getNumOfProvinces() <= 0) continue;
            for (int j3 = 0; j3 < CFG.game.getCiv((int) i).civGameData.civPlans.iWarPreparationsSize; ++j3) {
                for (int f = 0; f < this.lFrontLines.get(i - 1).size(); ++f) {
                    if (this.lFrontLines.get((int) (i - 1)).get((int) f).iWithCivID != CFG.game.getCiv((int) i).civGameData.civPlans.warPreparations.get((int) j3).onCivID)
                        continue;
                    for (int e = 0; e < this.lFrontLines.get((int) (i - 1)).get((int) f).lProvinces.size(); ++e) {
                        CFG.game.getProvince(this.lFrontLines.get((int) (i - 1)).get((int) f).lProvinces.get(e)).addDangerLevel((int) (450.0f * (0.675f + 0.325f / (float) CFG.game.getCiv((int) i).civGameData.civPlans.warPreparations.get((int) j3).iNumOfTurnsLeft)));
                    }
                }
            }
        }
        this.iNeutralProvincesWithSeaAccessSize = this.lNeutralProvincesWithSeaAccess.size();
        Gdx.app.log("AI", "--------- TURN: " + Game_Calendar.TURN_ID + " ---------");
        CFG.setRender_3(true);
    }

    protected final void buildProvinceData(int i) {
        block54:
        {
            block53:
            {
                block52:
                {
                    int j;
                    int k;
                    CFG.game.getProvince(i).setBordersWithEnemy(false);
                    CFG.game.getProvince(i).setDangerLevel(0);
                    CFG.game.getProvince(i).setPotential(245);
                    CFG.game.getProvince(i).setNumOfNeighboringNeutralProvinces(0);
                    CFG.game.getProvince((int) i).was = false;
                    CFG.game.getProvince(i).buildRecruitableArmyPoints();
                    if (CFG.game.getProvince(i).getRevolutionaryRisk() > 0.56f) {
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).lProvincesWithHighRevRisk.add(i);
                    }
                    if (CFG.game.getProvince(i).getCivID() > 0) {
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Forts += CFG.game.getProvince(i).getLevelOfFort();
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Towers += CFG.game.getProvince(i).getLevelOfWatchTower();
                        if (CFG.terrainTypesManager.getPopulationGrowth(CFG.game.getProvince(i).getTerrainTypeID()) >= 0.0f) {
                            CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Farms += CFG.game.getProvince(i).getLevelOfFarm();
                            ++CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Farms_ProvincesPossibleToBuild;
                        }
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Workshops += CFG.game.getProvince(i).getLevelOfWorkshop();
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Libraries += CFG.game.getProvince(i).getLevelOfLibrary();
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Armories += CFG.game.getProvince(i).getLevelOfArmoury();
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_SuppliesCamp += CFG.game.getProvince(i).getLevelOfSupply();
                        if (CFG.game.getProvince(i).getLevelOfPort() > 0) {
                            CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iNumOf_Ports += CFG.game.getProvince(i).getLevelOfPort();
                            CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).addSeaAccess_PortProvinces(i);
                        }
                        if (CFG.game.getProvince(i).getNeighboringSeaProvincesSize() > 0) {
                            CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).addSeaAccess_Provinces(i);
                        }
                        for (k = 0; k < CFG.game.getProvince(i).getCivsSize(); ++k) {
                            if (CFG.game.getProvince(i).getArmy(k) <= 0) continue;
                            CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID((int) k)).lArmiesPosition.add(i);
                        }
                        for (j = 0; j < CFG.game.getProvince(i).getNeighboringProvincesSize(); ++j) {
                            if (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j)).getCivID() > 0) {
                                CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).addBordersWithCivID(CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j)).getCivID());
                                continue;
                            }
                            if (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j)).getWasteland() >= 0) {
                                CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).lBordersWithWastelandProvincesID.add(CFG.game.getProvince(i).getNeighboringProvinces(j));
                                continue;
                            }
                            if (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j)).getCivID() != 0)
                                continue;
                            CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).lBordersWithNeutralProvincesID.add(CFG.game.getProvince(i).getNeighboringProvinces(j));
                        }
                    } else if (CFG.game.getProvince(i).getSeaProvince()) {
                        for (k = 1; k < CFG.game.getProvince(i).getCivsSize(); ++k) {
                            if (CFG.game.getProvince(i).getArmy(k) <= 0) continue;
                            CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID((int) k)).lArmiesPosition.add(i);
                        }
                    }
                    if (CFG.game.getProvince(i).getWasAttacked() > 0) {
                        CFG.game.getProvince(i).addDangerLevel((int) (CFG.game.getProvince(i).getIsCapital() ? 45.0f : 10.0f * ((100.0f - (float) (35 * CFG.game.getProvince(i).getArmy(0)) / (float) CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getNumOfUnits()) / 100.0f)));
                        CFG.game.getProvince(i).setArmyWasRecruited(0);
                        CFG.game.getProvince(i).setWasAttacked(CFG.game.getProvince(i).getWasAttacked() - 1);
                    }
                    CFG.game.getProvince(i).addPotential(CFG.game.getProvince(i).getNeighboringProvincesSize());
                    CFG.game.getProvince(i).addPotential(CFG.game.getProvince(i).getNeighboringSeaProvincesSize());
                    CFG.game.getProvince(i).addPotential((int) ((float) (235 * CFG.game.getProvince(i).getPopulationData().getPopulation()) / (float) ViewsManager.POPULATION_MAX));
                    CFG.game.getProvince(i).addPotential((int) (185.0f * CFG.game.getProvince(i).getGrowthRate_Population_WithFarm()));
                    CFG.game.getProvince(i).addPotential((int) ((float) (175 * CFG.game.getProvince(i).getEconomy()) / (float) ViewsManager.ECONOMY_MAX));
                    CFG.game.getProvince(i).addPotential((int) (115.0f * CFG.game.getProvince(i).getDevelopmentLevel()));
                    CFG.game.getProvince(i).addDangerLevel((int) CFG.game.getProvince(i).getRevolutionaryRisk());
                    if (CFG.game.getProvince(i).getCivID() == 0) {
                        CFG.game.getProvince(i).addPotential(225 + (int) ((375.0f + 275.0f * (0.5f + 0.1f * (float) CFG.game.getProvince(i).getNeighboringProvincesSize())) * CFG.game.getProvince(i).getGrowthRate_Population_WithFarm()));
                        for (j = 0; j < CFG.game.getProvince(i).getNeighboringSeaProvincesSize(); ++j) {
                            if (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getLevelOfPort() != -2)
                                continue;
                            this.addNeutralProvincesWithSeaAccess(i);
                            break;
                        }
                    } else {
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).iAveragePopulation += CFG.game.getProvince(i).getPopulationData().getPopulation();
                        if (CFG.game.getProvince(i).getLevelOfWatchTower() > 0) {
                            CFG.game.getProvince(i).addPotential(4 * CFG.game.getProvince(i).getLevelOfWatchTower() * CFG.game.getProvince(i).getNeighboringProvincesSize());
                        }
                        CFG.game.getProvince(i).addPotential(6 * CFG.game.getProvince(i).getLevelOfPort() * CFG.game.getProvince(i).getNeighboringProvincesSize());
                        CFG.game.getProvince(i).addPotential(5 * CFG.game.getProvince(i).getLevelOfFort());
                        CFG.game.getProvince(i).addPotential(3 * CFG.game.getProvince(i).getLevelOfFarm());
                        CFG.game.getProvince(i).addPotential(4 * CFG.game.getProvince(i).getLevelOfWorkshop());
                        if (CFG.game.getProvince(i).getNeighboringSeaProvincesSize() > 0) {
                            CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).setSeaAccess(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getSeaAccess() + 1);
                        }
                        int nNeighbooringOwnProvinces = 0;
                        for (int j2 = 0; j2 < CFG.game.getProvince(i).getNeighboringProvincesSize(); ++j2) {
                            if (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID() > 0) {
                                if (CFG.game.getProvince(i).getCivID() != CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID() && CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getPuppetOfCivID() != CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()).getPuppetOfCivID()) {
                                    if (CFG.game.getCivsAtWar(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID())) {
                                        CFG.game.getProvince(i).setBordersWithEnemy(true);
                                        CFG.game.getProvince(i).addDangerLevel((int) ((float) (CFG.game.getProvince(i).getIsCapital() ? 64 : 24) * (CFG.game.getProvince(i).getWasAttacked() > 0 ? 1.775f : 1.0f) * (float) (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getWasConquered() + 1)));
                                    }
                                    if (!CFG.game.getCivsAreAllied(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()) && CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getPuppetOfCivID() != CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()).getPuppetOfCivID() && CFG.game.getDefensivePact(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()) == 0 && CFG.game.getGuarantee(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()) == 0 && CFG.game.getCivNonAggressionPact(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()) == 0 && CFG.game.getCivTruce(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()) < 4) {
                                        CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).setCanExpandOnContinent(true);
                                        CFG.game.getProvince(i).addDangerLevel(CFG.game.getProvince(i).getIsCapital() ? 14 : 6);
                                        CFG.game.getProvince(i).addDangerLevel((int) ((CFG.game.getProvince(i).getIsCapital() ? 48.75f : 33.45f) * (CFG.game.getCivsAtWar(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()) ? 4.875f * (float) (CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getWasConquered() + 1) : Math.max(0.75f, 1.55f - CFG.game.getCivRelation_OfCivB(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()) / 25.0f)) * (0.625f + Math.min(1.42f, (float) CFG.game.getCiv(CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getCivID()).getNumOfProvinces() / (float) CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getNumOfProvinces() / (float) CFG.game.getProvince(i).getNeighboringProvincesSize()))));
                                    }
                                    CFG.game.getProvince(i).addPotential(-((int) (CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).civGameData.civPersonality.POTENTIAL_POPULATION * 0.85f * (float) CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getPopulationData().getPopulation() / (float) ViewsManager.POPULATION_MAX)));
                                    CFG.game.getProvince(i).addPotential(-((int) (CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).civGameData.civPersonality.POTENTIAL_ECONOMY * 0.85f * (float) CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getEconomy() / (float) ViewsManager.ECONOMY_MAX)));
                                    CFG.game.getProvince(i).addPotential(-24);
                                } else {
                                    CFG.game.getProvince(i).addPotential(24);
                                    ++nNeighbooringOwnProvinces;
                                }
                            } else {
                                CFG.game.getProvince(i).setNumOfNeighboringNeutralProvinces(CFG.game.getProvince(i).getNumOfNeighboringNeutralProvinces() + 1);
                                CFG.game.getProvince(i).addPotential(5 + (int) (4.0f + 46.0f * CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getGrowthRate_Population()));
                            }
                            CFG.game.getProvince(i).addPotential((int) (CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).civGameData.civPersonality.POTENTIAL_POPULATION * (float) CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getPopulationData().getPopulation() / (float) ViewsManager.POPULATION_MAX));
                            CFG.game.getProvince(i).addPotential((int) (CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).civGameData.civPersonality.POTENTIAL_ECONOMY * (float) CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringProvinces(j2)).getEconomy() / (float) ViewsManager.ECONOMY_MAX));
                        }
                        if (nNeighbooringOwnProvinces > 0) {
                            CFG.game.getProvince(i).setDangerLevel((int) ((float) CFG.game.getProvince(i).getDangerLevel() + CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).civGameData.civPersonality.DANGER_EXTRA_PER_OWN_PROVINCE * (float) nNeighbooringOwnProvinces * (float) CFG.game.getProvince(i).getDangerLevel()));
                        }
                        if (CFG.game.getProvince(i).getBordersWithEnemy()) {
                            CFG.game.getProvince(i).addDangerLevel(450);
                        }
                        if (CFG.game.getProvince(i).getIsCapital()) {
                            CFG.game.getProvince(i).addPotential(25);
                            if (CFG.game.getProvince(i).getNeighboringSeaProvincesSize() > 0) {
                                CFG.game.getProvince(i).addDangerLevel(125 + 25 * CFG.game.getProvince(i).getNeighboringSeaProvincesSize());
                            }
                        }
                    }
                    for (j = 0; j < CFG.game.getProvince(i).getNeighboringSeaProvincesSize(); ++j) {
                        for (int k2 = 1; k2 < CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getCivsSize(); ++k2) {
                            if (CFG.game.getCivsAtWar(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getCivID(k2))) {
                                CFG.game.getProvince(i).addDangerLevel((int) ((CFG.game.getProvince(i).getIsCapital() ? 28.75f : 14.87f) * Math.min(1.0f * (float) CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getArmy(k2) / Math.max((float) CFG.game.getProvince(i).getArmy(0), 1.0f), 2.0f)));
                                continue;
                            }
                            if (!(CFG.game.getCivRelation_OfCivB(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getCivID(k2)) < 0.0f))
                                continue;
                            CFG.game.getProvince(i).addDangerLevel((int) ((CFG.game.getProvince(i).getIsCapital() ? 8.75f : 4.87f) * Math.min(1.0f * (float) CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getArmy(k2) / Math.max((float) CFG.game.getProvince(i).getArmy(0), 1.0f), 2.0f) * (-CFG.game.getCivRelation_OfCivB(CFG.game.getProvince(i).getCivID(), CFG.game.getProvince(CFG.game.getProvince(i).getNeighboringSeaProvinces(j)).getCivID(k2)) / 100.0f)));
                        }
                    }
                    try {
                        if (CFG.game.getProvince(i).getArmy(0) > 0) {
                            CFG.game.getProvince(i).setDangerLevel_WithArmy((int) Math.ceil((float) CFG.game.getProvince(i).getDangerLevel() * (1.0f - CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).civGameData.civPersonality.DANGER_PERC_OF_UNITS * (float) CFG.game.getProvince(i).getArmy(0) / (float) CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getNumOfUnits())));
                        } else {
                            CFG.game.getProvince(i).setDangerLevel_WithArmy(CFG.game.getProvince(i).getDangerLevel());
                        }
                    } catch (IllegalArgumentException ex) {
                        CFG.game.getProvince(i).setDangerLevel_WithArmy(CFG.game.getProvince(i).getDangerLevel());
                        if (!CFG.LOGS) break block52;
                        CFG.exceptionStack(ex);
                    }
                }
                if (CFG.game.getProvince(i).getLevelOfFort() > 0) {
                    CFG.game.getProvince(i).setPotential((int) Math.ceil((float) CFG.game.getProvince(i).getPotential() * 0.9566f));
                }
                if (CFG.game.getProvince(i).getCivID() > 0) {
                    try {
                        CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).getCivRegion((int) CFG.game.getProvince((int) i).getCivRegionID()).iAveragePotential += CFG.game.getProvince(i).getPotential();
                    } catch (IndexOutOfBoundsException ex) {
                        if (CFG.LOGS) {
                            CFG.exceptionStack(ex);
                        }
                    } catch (NullPointerException ex) {
                        if (!CFG.LOGS) break block53;
                        CFG.exceptionStack(ex);
                    }
                }
            }
            try {
                if (CFG.game.getProvince(i).getCivID() > 0 && CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).getCivRegion((int) CFG.game.getProvince((int) i).getCivRegionID()).isKeyRegion) {
                    CFG.game.getProvince(i).setDangerLevel((int) ((float) CFG.game.getProvince(i).getDangerLevel() * CFG.game.getCiv((int) CFG.game.getProvince((int) i).getCivID()).civGameData.civPersonality.DANGER_EXTRA_KEY_REGION));
                }
            } catch (IndexOutOfBoundsException ex) {
                if (CFG.LOGS) {
                    CFG.exceptionStack(ex);
                }
            } catch (NullPointerException ex) {
                if (!CFG.LOGS) break block54;
                CFG.exceptionStack(ex);
            }
        }
        if (CFG.game.getProvince(i).getNeighbooringProvinceOfCivWasLost() > 0) {
            CFG.game.getProvince(i).addDangerLevel((int) ((float) CFG.game.getProvince(i).getDangerLevel() * 0.15f * (float) CFG.game.getProvince(i).getNeighbooringProvinceOfCivWasLost()));
        }
        if (CFG.game.getProvince(i).getArmyWasRecruited() > 0) {
            CFG.game.getProvince(i).setArmyWasRecruited(CFG.game.getProvince(i).getArmyWasRecruited() - 1);
        }
        if (CFG.game.getProvince(i).getBordersWithEnemy()) {
            CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).setBordersWithEnemy(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getBordersWithEnemy() + 1);
        }
        if (CFG.game.getProvince(i).getNumOfNeighboringNeutralProvinces() > 0) {
            CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).setNumOfNeighboringNeutralProvinces(CFG.game.getCiv(CFG.game.getProvince(i).getCivID()).getNumOfNeighboringNeutralProvinces() + CFG.game.getProvince(i).getNumOfNeighboringNeutralProvinces());
        }
        CFG.game.getProvince(i).setWasConquered((byte) (CFG.game.getProvince(i).getWasConquered() - 1));
        CFG.game.getProvince(i).setNeighbooringProvinceOfCivWasLost((byte) (CFG.game.getProvince(i).getNeighbooringProvinceOfCivWasLost() - 1));
    }

    protected final List<AI_NeighProvinces_Army> getAllNeighboringProvincesInRange_WithArmyToRegroup(int nProvinceID, int nCivID, int iRange, boolean onlyTrueOwner, boolean dontBreakIfNotFoundRecentlyProvince, List<AI_NeighProvinces_Army> out, List<Integer> was, int nRequiredArmy) {
        List<Integer> recentlyAdded = new ArrayList();
        recentlyAdded.add(nProvinceID);
        was.add(nProvinceID);
        CFG.game.getProvince(nProvinceID).was = true;
        List<Integer> currProvinces = new ArrayList();
        int nIteration_Distance = 0;
        int nArmyCollected = 0;

        int a;
        while (iRange-- > 0 && (dontBreakIfNotFoundRecentlyProvince || recentlyAdded.size() > 0)) {
            currProvinces.clear();
            ++nIteration_Distance;

            int tArmy;
            for (a = recentlyAdded.size() - 1; a >= 0; --a) {
                boolean wasntAdded = true;

                for (tArmy = currProvinces.size() - 1; tArmy >= 0; --tArmy) {
                    if (currProvinces.get(tArmy) == recentlyAdded.get(a)) {
                        wasntAdded = false;
                        break;
                    }
                }

                if (wasntAdded) {
                    currProvinces.add(recentlyAdded.get(a));
                }
            }

            recentlyAdded.clear();

            for (a = currProvinces.size() - 1; a >= 0; --a) {
                for (int i = 0; i < CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was) {
                        was.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was = true;
                        if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() == nCivID && (!onlyTrueOwner || CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() == CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getTrueOwnerOfProvince())) {
                            if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getArmyCivID(nCivID) - CFG.game.getCiv(nCivID).civGameData.civPlans.haveMission_Army(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)) > 0) {
                                tArmy = CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getArmyCivID(nCivID) - CFG.game.getCiv(nCivID).civGameData.civPlans.haveMission_Army(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                                nArmyCollected += tArmy;
                                out.add(new AI_NeighProvinces_Army(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i), nIteration_Distance, tArmy));
                            }

                            recentlyAdded.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        }
                    }
                }
            }

            if (nArmyCollected >= nRequiredArmy) {
                break;
            }
        }

        for (a = was.size() - 1; a >= 0; --a) {
            CFG.game.getProvince((Integer) was.get(a)).was = false;
        }

        recentlyAdded.clear();
        recentlyAdded = null;
        was.clear();
        was = null;
        return out;
    }

    protected final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_RecruitAtWAr(int nProvinceID, int nCivID, int iRange, boolean onlyTrueOwner, boolean dontBreakIfNotFoundRecentlyProvince, List<AI_NeighProvinces> out, List<Integer> was) {
        List<Integer> recentlyAdded = new ArrayList();
        recentlyAdded.add(nProvinceID);
        was.add(nProvinceID);
        CFG.game.getProvince(nProvinceID).was = true;
        List<Integer> currProvinces = new ArrayList();
        int nIteration_Distance = 0;
        int iFirstFoundRange = -1;

        int a;
        while ((nIteration_Distance < iRange || out.size() == 0) && recentlyAdded.size() > 0) {
            currProvinces.clear();
            ++nIteration_Distance;

            for (a = recentlyAdded.size() - 1; a >= 0; --a) {
                boolean wasntAdded = true;

                for (int j = currProvinces.size() - 1; j >= 0; --j) {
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

            for (a = currProvinces.size() - 1; a >= 0; --a) {
                for (int i = 0; i < CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was) {
                        was.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was = true;
                        if (CFG.game.isAlly(nCivID, CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID()) || CFG.game.getMilitaryAccess(nCivID, CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID()) > 0) {
                            if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).isOccupied() && nCivID == CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() && CFG.game.getCiv(nCivID).isRecruitingArmyInProvinceID(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)) < 0) {
                                out.add(new AI_NeighProvinces(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i), nIteration_Distance));
                                if (iFirstFoundRange < 0) {
                                    iFirstFoundRange = nIteration_Distance;
                                    iRange += 4;
                                }
                            }

                            recentlyAdded.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        }
                    }
                }
            }

            if (iFirstFoundRange > 0 && iFirstFoundRange + 8 < nIteration_Distance) {
                break;
            }
        }

        for (a = was.size() - 1; a >= 0; --a) {
            CFG.game.getProvince((Integer) was.get(a)).was = false;
        }

        recentlyAdded.clear();
        recentlyAdded = null;
        was.clear();
        was = null;
        return out;
    }

    protected final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_Recruit(int nProvinceID, int nCivID, int iRange, boolean onlyTrueOwner, boolean dontBreakIfNotFoundRecentlyProvince, List<AI_NeighProvinces> out, List<Integer> was) {
        List<Integer> recentlyAdded = new ArrayList();
        recentlyAdded.add(nProvinceID);
        was.add(nProvinceID);
        CFG.game.getProvince(nProvinceID).was = true;
        List<Integer> currProvinces = new ArrayList();
        int nIteration_Distance = 0;

        int a;
        while (iRange-- > 0 && (dontBreakIfNotFoundRecentlyProvince || recentlyAdded.size() > 0)) {
            currProvinces.clear();
            ++nIteration_Distance;

            for (a = recentlyAdded.size() - 1; a >= 0; --a) {
                boolean wasntAdded = true;

                for (int j = currProvinces.size() - 1; j >= 0; --j) {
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

            for (a = currProvinces.size() - 1; a >= 0; --a) {
                for (int i = 0; i < CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was) {
                        was.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was = true;
                        if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() == nCivID) {
                            if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).isOccupied() && CFG.game.getCiv(nCivID).isRecruitingArmyInProvinceID(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)) < 0) {
                                out.add(new AI_NeighProvinces(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i), nIteration_Distance));
                            }

                            recentlyAdded.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        }
                    }
                }
            }
        }

        for (a = was.size() - 1; a >= 0; --a) {
            CFG.game.getProvince((Integer) was.get(a)).was = false;
        }

        recentlyAdded.clear();
        recentlyAdded = null;
        was.clear();
        was = null;
        return out;
    }

    protected final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_Clear(int nProvinceID, int nCivID, int iRange, boolean onlyTrueOwner, boolean dontBreakIfNotFoundRecentlyProvince, List<AI_NeighProvinces> out, List<Integer> was) {
        List<Integer> recentlyAdded = new ArrayList();
        recentlyAdded.add(nProvinceID);
        was.add(nProvinceID);
        CFG.game.getProvince(nProvinceID).was = true;
        List<Integer> currProvinces = new ArrayList();
        int nIteration_Distance = 0;

        int a;
        while (iRange-- > 0 && (dontBreakIfNotFoundRecentlyProvince || recentlyAdded.size() > 0)) {
            currProvinces.clear();
            ++nIteration_Distance;

            for (a = recentlyAdded.size() - 1; a >= 0; --a) {
                boolean wasntAdded = true;

                for (int j = currProvinces.size() - 1; j >= 0; --j) {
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

            for (a = currProvinces.size() - 1; a >= 0; --a) {
                for (int i = 0; i < CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was) {
                        was.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was = true;
                        if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() == nCivID && (!onlyTrueOwner || CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() == CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getTrueOwnerOfProvince())) {
                            out.add(new AI_NeighProvinces(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i), nIteration_Distance));
                            recentlyAdded.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        }
                    }
                }
            }
        }

        for (a = was.size() - 1; a >= 0; --a) {
            CFG.game.getProvince((Integer) was.get(a)).was = false;
        }

        recentlyAdded.clear();
        recentlyAdded = null;
        was.clear();
        was = null;
        return out;
    }

    protected final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_OnlyOwn_Clear(int nProvinceID, int nCivID, int iRange, boolean onlyTrueOwner, boolean dontBreakIfNotFoundRecentlyProvince, List<AI_NeighProvinces> out, List<Integer> was) {
        List<Integer> recentlyAdded = new ArrayList();
        recentlyAdded.add(nProvinceID);
        was.add(nProvinceID);
        CFG.game.getProvince(nProvinceID).was = true;
        List<Integer> currProvinces = new ArrayList();
        int nIteration_Distance = 0;
        int iFirstFoundRange = -1;

        int a;
        while (iRange-- > 0) {
            currProvinces.clear();
            ++nIteration_Distance;

            for (a = recentlyAdded.size() - 1; a >= 0; --a) {
                boolean wasntAdded = true;

                for (int j = currProvinces.size() - 1; j >= 0; --j) {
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

            for (a = currProvinces.size() - 1; a >= 0; --a) {
                for (int i = 0; i < CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was) {
                        was.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was = true;
                        if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() == nCivID) {
                            out.add(new AI_NeighProvinces(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i), nIteration_Distance));
                            iFirstFoundRange = nIteration_Distance;
                        }

                        recentlyAdded.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                    }
                }
            }

            if (iFirstFoundRange > 0 && iFirstFoundRange + 4 < nIteration_Distance) {
                break;
            }
        }

        for (a = was.size() - 1; a >= 0; --a) {
            CFG.game.getProvince((Integer) was.get(a)).was = false;
        }

        recentlyAdded.clear();
        recentlyAdded = null;
        was.clear();
        was = null;
        return out;
    }

    protected final int getLoadingTurnActionsOfCivID() {
        return this.iLoadingTurnActionsOfCivID;
    }

    protected final void setLoadingTurnActionsOfCivID(int iLoadingTurnActionsOfCivID) {
        this.iLoadingTurnActionsOfCivID = iLoadingTurnActionsOfCivID;
    }

    protected final void updateExpand() {
        if (!Game_Calendar.ENABLE_COLONIZATION_NEUTRAL_PROVINCES) {
            this.expandNeutral = new Expand() {
                public boolean expandToNeutralProvinces(int nCivID) {
                    return AI.this.expandToNeutralProvinces_Out(nCivID, true);
                }
            };
        } else {
            this.expandNeutral = new Expand() {
                public boolean expandToNeutralProvinces(int nCivID) {
                    return false;
                }
            };
        }

    }

    protected final void expandToNeutralProvinces_Run(int nCivID) {
        for (int k = CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.size() - 1; k >= 0; --k) {
            if (((CivArmyMission) CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.get(k)).MISSION_TYPE == CivArmyMission_Type.EXPAND_NETURAL_PROVINCE && ((CivArmyMission) CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.get(k)).action(nCivID)) {
                ((CivArmyMission) CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.get(k)).onRemove();
                CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.remove(k);
            }
        }

    }

    protected final boolean expandToNeutralProvinces_Out(int nCivID, boolean maybeGoToTheSea) {
        try {
            if (CFG.game.getCiv(nCivID).getBordersWithEnemy() == 0) {
                Gdx.app.log("AoC", "expandToNeutralProvinces_Out -> " + CFG.game.getCiv(nCivID).getCivName());
                this.expandToNeutralProvinces_Run(nCivID);
                Gdx.app.log("AoC", "expandToNeutralProvinces_Out -> movepoints" + (float) CFG.game.getCiv(nCivID).getMovePoints() / 10.0F);
                if (CFG.game.getCiv(nCivID).getMovePoints() < CFG.ideologiesManager.getIdeology(CFG.game.getCiv(nCivID).getIdeologyID()).COST_OF_MOVE) {
                    return false;
                }

                ArrayList possibleTo_MoveFrom;
                int z;
                int j;
                int i;
                int tempArmy;
                int nIteration_Distance;
                int a;
                ArrayList currProvinces;
                if (CFG.game.getCiv(nCivID).lBordersWithNeutralProvincesID.size() > 0 && (this.iNeutralProvincesWithSeaAccessSize <= 0 || !maybeGoToTheSea || CFG.oR.nextInt(100) >= 5 || CFG.game.getCiv(nCivID).getMoney() <= (long) BuildingsManager.getPort_BuildCost(1, CFG.game.getCiv(nCivID).getProvinceID(0)))) {
                    int recruitableArmyMax = (int) (CFG.game.getCiv(nCivID).getMoney() / 5L);
                    possibleTo_MoveFrom = new ArrayList();

                    for (z = CFG.game.getCiv(nCivID).lBordersWithNeutralProvincesID.size() - 1; z >= 0; --z) {
                        if (CFG.game.getProvince((Integer) CFG.game.getCiv(nCivID).lBordersWithNeutralProvincesID.get(z)).getArmy(0) + 2 < recruitableArmyMax + CFG.game.getCiv(nCivID).getNumOfUnits()) {
                            possibleTo_MoveFrom.add(new NeutralProvinces((Integer) CFG.game.getCiv(nCivID).lBordersWithNeutralProvincesID.get(z), nCivID));
                        }
                    }

                    Gdx.app.log("AoC", "EXPAND -> 000 possibleProvinces.size: " + possibleTo_MoveFrom.size());
                    if (possibleTo_MoveFrom.size() > 0) {
                        List<Integer> sorted = new ArrayList();
                        List<Integer> tempIDs = new ArrayList();
                        i = 0;

                        for (tempArmy = possibleTo_MoveFrom.size(); i < tempArmy; ++i) {
                            tempIDs.add(i);
                        }

                        while (tempIDs.size() > 0) {
                            i = 0;

                            for (tempArmy = tempIDs.size() - 1; tempArmy > 0; --tempArmy) {
                                if (((NeutralProvinces) possibleTo_MoveFrom.get((Integer) tempIDs.get(i))).iScore < ((NeutralProvinces) possibleTo_MoveFrom.get((Integer) tempIDs.get(tempArmy))).iScore) {
                                    i = tempArmy;
                                }
                            }

                            sorted.add(tempIDs.get(i));
                            tempIDs.remove(i);
                        }

                        i = 0;

                        for (tempArmy = sorted.size(); i < tempArmy; ++i) {
                            currProvinces = new ArrayList();

                            for (nIteration_Distance = 0; nIteration_Distance < CFG.game.getProvince(((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID).getNeighboringProvincesSize(); ++nIteration_Distance) {
                                if (CFG.game.getProvince(CFG.game.getProvince(((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID).getNeighboringProvinces(nIteration_Distance)).getCivID() == nCivID) {
                                    currProvinces.add(CFG.game.getProvince(((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID).getNeighboringProvinces(nIteration_Distance));
                                }
                            }

                            List<Integer> canMoveImmediately = new ArrayList();

                            int randID;
                            for (randID = currProvinces.size() - 1; randID >= 0; --randID) {
                                if (CFG.game.getProvince((Integer) currProvinces.get(randID)).getArmyCivID(nCivID) - CFG.game.getCiv(nCivID).civGameData.civPlans.haveMission_Army((Integer) currProvinces.get(randID)) > CFG.game.getProvince(((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID).getArmy(0)) {
                                    canMoveImmediately.add((Integer) currProvinces.get(randID));
                                }
                            }

                            Gdx.app.log("AoC", "EXPAND -> 000 canMoveImmediately.size: " + canMoveImmediately.size());
                            if (canMoveImmediately.size() <= 0) {
                                Gdx.app.log("AoC", "EXPAND -> 000 ADDMISION: TOPROVINCEID: " + ((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID);
                                if (CFG.game.getCiv(nCivID).civGameData.civPlans.addNewArmyMission(((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID, new CivArmyMission_ExpandNeutralProvince(nCivID, ((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID))) {
                                }
                            } else {
                                randID = CFG.oR.nextInt(canMoveImmediately.size());
                                a = 0;

                                for (i = 0; i < CFG.game.getProvince((Integer) canMoveImmediately.get(randID)).getNeighboringProvincesSize(); ++i) {
                                    if (CFG.game.getProvince(CFG.game.getProvince((Integer) canMoveImmediately.get(randID)).getNeighboringProvinces(i)).getCivID() == 0 && !CFG.game.getCiv(nCivID).isMovingUnitsToProvinceID(CFG.game.getProvince((Integer) canMoveImmediately.get(randID)).getNeighboringProvinces(i))) {
                                        ++a;
                                    }
                                }

                                i = CFG.game.getProvince((Integer) canMoveImmediately.get(randID)).getArmyCivID(nCivID);
                                if (a > 1) {
                                    i = CFG.game.getProvince(((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID).getArmy(0) + 5 + CFG.oR.nextInt(5);
                                }

                                Gdx.app.log("AoC", "EXPAND -> 000 movearmy: TOPROVINCEID: " + ((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID);
                                if (!CFG.gameAction.moveArmy((Integer) canMoveImmediately.get(randID), ((NeutralProvinces) possibleTo_MoveFrom.get((Integer) sorted.get(i))).iProvinceID, i, nCivID, true, false)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        for (z = CFG.game.getCiv(nCivID).lBordersWithNeutralProvincesID.size() - 1; z >= 0; --z) {
                            possibleTo_MoveFrom.add(new NeutralProvinces((Integer) CFG.game.getCiv(nCivID).lBordersWithNeutralProvincesID.get(z), nCivID));
                        }

                        z = 0;

                        for (j = possibleTo_MoveFrom.size() - 1; j > 0; --j) {
                            if (((NeutralProvinces) possibleTo_MoveFrom.get(z)).iScore < ((NeutralProvinces) possibleTo_MoveFrom.get(j)).iScore) {
                                z = j;
                            }
                        }

                        CFG.game.getCiv(nCivID).civGameData.civPlans.addNewArmyMission(((NeutralProvinces) possibleTo_MoveFrom.get(z)).iProvinceID, new CivArmyMission_ExpandNeutralProvince(nCivID, ((NeutralProvinces) possibleTo_MoveFrom.get(z)).iProvinceID));
                    }
                } else if (maybeGoToTheSea) {
                    Gdx.app.log("AoC", "iNeutralProvincesWithSeaAccessSize: " + this.iNeutralProvincesWithSeaAccessSize);
                    maybeGoToTheSea = false;
                    if (this.iNeutralProvincesWithSeaAccessSize > 0) {
                        List<NeutralProvinces> possibleTo = new ArrayList();
                        possibleTo_MoveFrom = new ArrayList();
                        Gdx.app.log("AoC", "EXPAND EXTRA -> begin");

                        for (z = 0; z < CFG.game.getCiv(nCivID).getCivRegionsSize(); ++z) {
                            if (CFG.game.getCiv(nCivID).getCivRegion(z).getSeaAccess()) {
                                for (j = 0; j < CFG.game.getCiv(nCivID).getCivRegion(z).getProvincesSize(); ++j) {
                                    if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getLevelOfPort() > 0) {
                                        for (i = 0; i < CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvincesSize(); ++i) {
                                            for (tempArmy = 0; tempArmy < CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvincesSize(); ++tempArmy) {
                                                if (!CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getSeaProvince() && CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getWasteland() < 0 && CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getCivID() == 0) {
                                                    possibleTo.add(new NeutralProvinces(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy), nCivID));
                                                    possibleTo_MoveFrom.add(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        for (z = 0; z < CFG.game.getCiv(nCivID).getCivRegionsSize(); ++z) {
                            if (CFG.game.getCiv(nCivID).getCivRegion(z).getSeaAccess()) {
                                for (j = 0; j < CFG.game.getCiv(nCivID).getCivRegion(z).getProvincesSize(); ++j) {
                                    if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getLevelOfPort() > 0) {
                                        for (i = 0; i < CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvincesSize(); ++i) {
                                            for (tempArmy = 0; tempArmy < CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvincesSize(); ++tempArmy) {
                                                if (CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getSeaProvince()) {
                                                    for (z = 0; z < CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getNeighboringProvincesSize(); ++z) {
                                                        if (!CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getNeighboringProvinces(z)).getSeaProvince() && CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getNeighboringProvinces(z)).getWasteland() < 0 && CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getNeighboringProvinces(z)).getCivID() == 0) {
                                                            possibleTo.add(new NeutralProvinces(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(i)).getNeighboringProvinces(tempArmy)).getNeighboringProvinces(z), nCivID));
                                                            possibleTo_MoveFrom.add(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Gdx.app.log("AoC", "EXPAND EXTRA -> 11 -> possibleTo.size: " + possibleTo.size());
                        RegroupArmy_Data recentlyAdded;
                        if (possibleTo.size() > 0) {
                            z = 0;

                            for (j = possibleTo.size() - 1; j > 0; --j) {
                                if (((NeutralProvinces) possibleTo.get(z)).iScore < ((NeutralProvinces) possibleTo.get(j)).iScore) {
                                    z = j;
                                }
                            }

                            j = CFG.game.getProvince(((NeutralProvinces) possibleTo.get(z)).iProvinceID).getArmy(0) + 6 - CFG.game.getCiv(nCivID).isMovingUnitsToProvinceID_Num(((NeutralProvinces) possibleTo.get(z)).iProvinceID) - CFG.game.getCiv(nCivID).civGameData.civPlans.haveMission_Army(((NeutralProvinces) possibleTo.get(z)).iProvinceID);
                            if (j >= 0) {
                                if (CFG.game.getProvince((Integer) possibleTo_MoveFrom.get(z)).getArmyCivID(nCivID) > j) {
                                    recentlyAdded = new RegroupArmy_Data(nCivID, (Integer) possibleTo_MoveFrom.get(z), ((NeutralProvinces) possibleTo.get(z)).iProvinceID);
                                    if (recentlyAdded.getRouteSize() > 0 && CFG.gameAction.moveArmy((Integer) possibleTo_MoveFrom.get(z), recentlyAdded.getRoute(0), j, nCivID, true, false)) {
                                        if (recentlyAdded.getRouteSize() > 1) {
                                            CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.add(new CivArmyMission_ExpandNeutral_Check(nCivID, recentlyAdded.getRoute(0), ((NeutralProvinces) possibleTo.get(z)).iProvinceID, j));
                                        }

                                        return false;
                                    }
                                } else {
                                    i = j - CFG.game.getProvince((Integer) possibleTo_MoveFrom.get(z)).getArmyCivID(nCivID);
                                    CFG.game.getCiv(nCivID).recruitArmy_AI((Integer) possibleTo_MoveFrom.get(z), i);
                                    tempArmy = CFG.game.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID((Integer) possibleTo_MoveFrom.get(z)) + CFG.game.getProvince((Integer) possibleTo_MoveFrom.get(z)).getArmyCivID(nCivID);
                                    if (tempArmy > 0) {
                                        CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.add(new CivArmyMission_ExpandNeutral_Check(nCivID, (Integer) possibleTo_MoveFrom.get(z), ((NeutralProvinces) possibleTo.get(z)).iProvinceID, tempArmy));
                                    }
                                }
                            }
                        } else {
                            possibleTo_MoveFrom.clear();
                            possibleTo.clear();

                            for (z = 0; z < CFG.game.getCiv(nCivID).getCivRegionsSize(); ++z) {
                                if (CFG.game.getCiv(nCivID).getCivRegion(z).getSeaAccess()) {
                                    for (j = 0; j < CFG.game.getCiv(nCivID).getCivRegion(z).getProvincesSize(); ++j) {
                                        if (CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getLevelOfPort() >= 0) {
                                            List<Integer> recentlyAdded2 = new ArrayList();
                                            List<Integer> was = new ArrayList();

                                            for (z = 0; z < CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvincesSize(); ++z) {
                                                recentlyAdded2.add(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(z));
                                                was.add(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(z));
                                                CFG.game.getProvince(CFG.game.getProvince(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j)).getNeighboringSeaProvinces(z)).was = true;
                                            }

                                            currProvinces = new ArrayList();
                                            nIteration_Distance = 0;
                                            boolean foundProvince = false;

                                            while (nIteration_Distance < CFG.game.getCiv(nCivID).civGameData.iExpandNeutralProvinces_RangeCheck && recentlyAdded2.size() > 0) {
                                                currProvinces.clear();
                                                ++nIteration_Distance;

                                                for (a = recentlyAdded2.size() - 1; a >= 0; --a) {
                                                    boolean wasntAdded = true;

                                                    for (int p = currProvinces.size() - 1; p >= 0; --p) {
                                                        if (currProvinces.get(p) == recentlyAdded2.get(a)) {
                                                            wasntAdded = false;
                                                            break;
                                                        }
                                                    }

                                                    if (wasntAdded) {
                                                        currProvinces.add(recentlyAdded2.get(a));
                                                    }
                                                }

                                                recentlyAdded2.clear();

                                                for (a = currProvinces.size() - 1; a >= 0; --a) {
                                                    for (i = 0; i < CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                                                        if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was) {
                                                            was.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                                                            CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was = true;
                                                            if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getSeaProvince()) {
                                                                recentlyAdded2.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                                                            } else if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID() == 0 && CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getWasteland() < 0) {
                                                                possibleTo.add(new NeutralProvinces(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i), nCivID));
                                                                possibleTo_MoveFrom.add(CFG.game.getCiv(nCivID).getCivRegion(z).getProvince(j));
                                                                foundProvince = true;
                                                                recentlyAdded2.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                                                            }
                                                        }
                                                    }
                                                }

                                                if (foundProvince) {
                                                    break;
                                                }
                                            }

                                            for (a = was.size() - 1; a >= 0; --a) {
                                                CFG.game.getProvince((Integer) was.get(a)).was = false;
                                            }

                                            recentlyAdded2.clear();
                                            recentlyAdded = null;
                                            was.clear();
                                            was = null;
                                        }
                                    }
                                }
                            }

                            Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> possibleTo.size: " + possibleTo.size());
                            if (possibleTo.size() == 0) {
                                CFG.game.getCiv(nCivID).civGameData.iExpandNeutralProvinces_RangeCheck = Math.max(CFG.game.getCiv(nCivID).civGameData.iExpandNeutralProvinces_RangeCheck + 1, CFG.game.getProvincesSize() / 15);
                                this.expandToNeutralProvinces_Out(nCivID, false);
                            } else {
                                z = 0;

                                for (j = possibleTo.size() - 1; j > 0; --j) {
                                    if (((NeutralProvinces) possibleTo.get(z)).iScore < ((NeutralProvinces) possibleTo.get(j)).iScore) {
                                        z = j;
                                    }
                                }

                                Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION 0000 -> ProvinceID_TO: " + ((NeutralProvinces) possibleTo.get(z)).iProvinceID);
                                Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION 0000 -> ProvinceID_FROM: " + possibleTo_MoveFrom.get(z));
                                j = CFG.game.getProvince(((NeutralProvinces) possibleTo.get(z)).iProvinceID).getArmy(0) + 10 - CFG.game.getCiv(nCivID).isMovingUnitsToProvinceID_Num(((NeutralProvinces) possibleTo.get(z)).iProvinceID) - CFG.game.getCiv(nCivID).civGameData.civPlans.haveMission_Army(((NeutralProvinces) possibleTo.get(z)).iProvinceID);
                                if (j >= 0) {
                                    Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION 1111");
                                    if (CFG.game.getProvince((Integer) possibleTo_MoveFrom.get(z)).getArmyCivID(nCivID) > j) {
                                        Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION 2222");
                                        RegroupArmy_Data_PortToBuild tryRegroupArmy = new RegroupArmy_Data_PortToBuild(nCivID, (Integer) possibleTo_MoveFrom.get(z), ((NeutralProvinces) possibleTo.get(z)).iProvinceID);
                                        if (tryRegroupArmy.getRouteSize() > 0 && CFG.gameAction.moveArmy((Integer) possibleTo_MoveFrom.get(z), tryRegroupArmy.getRoute(0), j, nCivID, true, false)) {
                                            if (tryRegroupArmy.getRouteSize() > 1) {
                                                CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.add(new CivArmyMission_Expand_BuildPort(nCivID, tryRegroupArmy.getRoute(0), ((NeutralProvinces) possibleTo.get(z)).iProvinceID, j));
                                            }

                                            return false;
                                        }
                                    } else {
                                        Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION 3333");
                                        i = j - CFG.game.getProvince((Integer) possibleTo_MoveFrom.get(z)).getArmyCivID(nCivID);
                                        Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION tArmyToRecruit: " + i);
                                        CFG.game.getCiv(nCivID).recruitArmy_AI((Integer) possibleTo_MoveFrom.get(z), i);
                                        tempArmy = CFG.game.getCiv(nCivID).getRecruitArmy_BasedOnProvinceID((Integer) possibleTo_MoveFrom.get(z)) + CFG.game.getProvince((Integer) possibleTo_MoveFrom.get(z)).getArmyCivID(nCivID);
                                        Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION tempArmy: " + tempArmy);
                                        if (tempArmy > 0) {
                                            Gdx.app.log("AoC", "EXPAND EXTRA -> 22 -> ACTION ADDMISION");
                                            CFG.game.getCiv(nCivID).civGameData.civPlans.lArmiesMissions.add(new CivArmyMission_Expand_BuildPort(nCivID, (Integer) possibleTo_MoveFrom.get(z), ((NeutralProvinces) possibleTo.get(z)).iProvinceID, tempArmy));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (IndexOutOfBoundsException var15) {
            CFG.exceptionStack(var15);
        } catch (NullPointerException var16) {
            NullPointerException ex = var16;
            CFG.exceptionStack(ex);
        }

        return false;
    }

    protected final List<AI_NeighProvinces> getAllNeighboringProvincesInRange_Regroup_ForNavalInvasion(int nProvinceID, int nCivID, int iRange, List<AI_NeighProvinces> out, List<Integer> was) {
        List<Integer> recentlyAdded = new ArrayList();
        recentlyAdded.add(nProvinceID);
        was.add(nProvinceID);
        CFG.game.getProvince(nProvinceID).was = true;
        List<Integer> currProvinces = new ArrayList();
        int nIteration_Distance = 0;
        int iFirstFoundRange = -1;

        int a;
        while ((nIteration_Distance < iRange || out.size() == 0) && recentlyAdded.size() > 0) {
            currProvinces.clear();
            ++nIteration_Distance;

            for (a = recentlyAdded.size() - 1; a >= 0; --a) {
                boolean wasntAdded = true;

                for (int j = currProvinces.size() - 1; j >= 0; --j) {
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

            for (a = currProvinces.size() - 1; a >= 0; --a) {
                for (int i = 0; i < CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvincesSize(); ++i) {
                    if (!CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was) {
                        was.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).was = true;
                        if (CFG.game.isAlly(nCivID, CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getCivID())) {
                            if (CFG.game.getProvince(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i)).getArmyCivID(nCivID) > 0) {
                                out.add(new AI_NeighProvinces(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i), nIteration_Distance));
                                if (iFirstFoundRange < 0) {
                                    iFirstFoundRange = nIteration_Distance;
                                }
                            }

                            recentlyAdded.add(CFG.game.getProvince((Integer) currProvinces.get(a)).getNeighboringProvinces(i));
                        }
                    }
                }
            }

            if (iFirstFoundRange > 0 && iFirstFoundRange + 2 < nIteration_Distance) {
                break;
            }
        }

        for (a = was.size() - 1; a >= 0; --a) {
            CFG.game.getProvince((Integer) was.get(a)).was = false;
        }

        recentlyAdded.clear();
        recentlyAdded = null;
        was.clear();
        was = null;
        return out;
    }

    protected final boolean prepareForWar_BordersWithEnemy(int nCivID, int nProvinceID) {
        if (CFG.game.getProvince(nProvinceID).getBordersWithEnemy()) {
            for (int z = 0; z < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++z) {
                if (CFG.game.getCivsAtWar(nCivID, CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(z)).getCivID())) {
                    return true;
                }
            }
        }

        return this.prepareForWar_BordersWithEnemy_Just(nCivID, nProvinceID);
    }

    protected final boolean prepareForWar_BordersWithEnemy_Just(int nCivID, int nProvinceID) {
        for (int u = 0; u < CFG.game.getCiv(nCivID).civGameData.civPlans.iWarPreparationsSize; ++u) {
            for (int k = 0; k < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++k) {
                if (CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(k)).getCivID() == ((AI_WarPreparations) CFG.game.getCiv(nCivID).civGameData.civPlans.warPreparations.get(u)).onCivID) {
                    return true;
                }
            }
        }

        return false;
    }

    class NeutralProvinces {
        protected int iProvinceID;
        protected float iScore;

        protected NeutralProvinces(int nProvinceID, int nCivID) {
            this.iProvinceID = nProvinceID;
            this.buildScore(nCivID);
        }

        protected final void buildScore(int nCivID) {
            int neighboring_NeutralProvinces = 0;
            int neighboring_CivProvinces = 0;
            int neighboring_OtherCivProvinces = 0;

            for (int i = 0; i < CFG.game.getProvince(this.iProvinceID).getNeighboringProvincesSize(); ++i) {
                if (CFG.game.getProvince(CFG.game.getProvince(this.iProvinceID).getNeighboringProvinces(i)).getWasteland() < 0) {
                    if (CFG.game.getProvince(CFG.game.getProvince(this.iProvinceID).getNeighboringProvinces(i)).getCivID() == nCivID) {
                        if (CFG.game.getProvince(this.iProvinceID).getNeighboringProvinces(i) == CFG.game.getCiv(nCivID).getCapitalProvinceID()) {
                            this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_CAPITAL;
                        } else {
                            this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_OWN_PROVINCE;
                        }

                        ++neighboring_CivProvinces;
                    } else if (CFG.game.getProvince(CFG.game.getProvince(this.iProvinceID).getNeighboringProvinces(i)).getCivID() == 0) {
                        ++neighboring_NeutralProvinces;
                        this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_MORE_NEUTRAL;
                    } else {
                        ++neighboring_OtherCivProvinces;
                        this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_OTHER_CIV;
                    }
                }
            }

            this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_GROWTH_RATE * CFG.game.getProvince(this.iProvinceID).getGrowthRate_Population();
            if (CFG.game.getProvince(this.iProvinceID).getNeighboringSeaProvincesSize() > 0) {
                this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_SEA_ACCESS + CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_SEA_ACCESS_EXTRA * (float) CFG.game.getProvince(this.iProvinceID).getNeighboringSeaProvincesSize();
            }

            this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_NEIGHBORING_PROVINCES * (float) (neighboring_CivProvinces + neighboring_NeutralProvinces + neighboring_OtherCivProvinces);
            this.iScore += (float) ((int) (CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_NEIGHBORING_PROVINCES_POTENITAL * (float) (neighboring_NeutralProvinces + neighboring_CivProvinces) / (float) (neighboring_CivProvinces + neighboring_NeutralProvinces + neighboring_OtherCivProvinces)));
            if (neighboring_NeutralProvinces == 0 && CFG.game.getProvince(this.iProvinceID).getNeighboringProvincesSize() > 0) {
                this.iScore += CFG.game.getCiv(nCivID).civGameData.civPersonality.NEUTRAL_EXPAND_LAST_PROVINCE;
            } else if (neighboring_CivProvinces <= 1) {
                this.iScore *= 0.725F;
            }

        }
    }

    interface Expand {
        boolean expandToNeutralProvinces(int var1);
    }
}
