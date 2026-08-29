package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Commands {
   protected static final int CONSOLE_LIMIT = 650;
   protected static List<String> sConsole = new ArrayList<>();
   protected static List<Point_XY> lShit = new ArrayList<>();
   protected static long lShitTime = 0L;

   /** 作弊指令的固定增量，对齐 docs/Commands.smali 中的 0x7ef4 */
   private static final int CHEAT_AMOUNT = 32500;
   /** technology 指令允许的上限（百分比），对齐 smali 中的 0x190 */
   private static final int TECHNOLOGY_MAX = 400;
   /** ev s 单次最多打印的条数，避免刷爆控制台缓冲区 */
   private static final int EVENT_SEARCH_PRINT_LIMIT = 60;
   /** 最近一次 ev s 的搜索结果（事件ID），供 ev c 序号 使用 */
   private static List<Integer> lEventSearchResult = new ArrayList<>();
   /** 最近一次 ev s 使用的关键词 */
   private static String sEventSearchKeyword = "";

   protected static final void addMessage(String nMess) {
      sConsole.add(nMess);
      if (sConsole.size() > CONSOLE_LIMIT) {
         sConsole.remove(0);
      }
   }

   protected static final void execute(String nCommand) {
      if (nCommand.length() == 0) {
         return;
      }

      addMessage("");
      addMessage("#" + nCommand);
      String[] tempCommand = nCommand.toLowerCase().split(" ");
      if (tempCommand.length == 0) {
         return;
      }

      String tCMD = tempCommand[0];

      try {
         /* ---------- 无需打开控制台即可使用的指令 ---------- */
         if (tCMD.equals("console")) {
            CFG.menuManager.setVisible_InGame_FlagAction_Console(!CFG.menuManager.getVisible_InGame_FlagAction_Console());
            if (CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
               CFG.toast.setInView("Hello");
            }

            return;
         }

         if (tCMD.equals("info")) {
            addMessage("FramesPerSecond: " + Gdx.graphics.getFramesPerSecond());
            addMessage("Width: " + Gdx.graphics.getWidth());
            addMessage("Height: " + Gdx.graphics.getHeight());
            addMessage("PpiX: " + Gdx.graphics.getPpiX());
            addMessage("PpiY: " + Gdx.graphics.getPpiY());
            addMessage("Density: " + Gdx.graphics.getDensity());
            addMessage("XHDPI: " + CFG.XHDPI);
            addMessage("XXHDPI: " + CFG.XXHDPI);
            addMessage("XXXHDPI: " + CFG.XXXHDPI);
            addMessage("XXXXHDPI: " + CFG.XXXXHDPI);
            return;
         }

         if (tCMD.equals("debug")) {
            CFG.DEBUG_MODE = !CFG.DEBUG_MODE;
            String tState = CFG.langManager.get("DEBUG") + ": "
               + (CFG.DEBUG_MODE ? CFG.langManager.get("Enabled") : CFG.langManager.get("Disabled"));
            addMessage(tState);
            CFG.toast.setInView(tState);
            return;
         }

         if (tCMD.equals("neutral")) {
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
               if (CFG.game.getProvince(i).getWasteland() < 0 && CFG.game.getProvince(i).getCivID() == 0
                  && !CFG.game.getProvince(i).getSeaProvince()) {
                  CFG.game.setActiveProvinceID(i);
                  CFG.map.getMapCoordinates().centerToProvinceID(CFG.game.getActiveProvinceID());
                  break;
               }
            }

            return;
         }

         if (tCMD.equals("center")) {
            if (tempCommand.length > 1) {
               try {
                  int tempID = Integer.parseInt(tempCommand[1]);
                  if (tempID < CFG.game.getProvincesSize()) {
                     CFG.map.getMapCoordinates().centerToProvinceID(tempID);
                     CFG.game.setActiveProvinceID(tempID);
                     CFG.toast.setInView(CFG.game.getProvince(tempID).getName());
                  } else {
                     IllegalCommand();
                  }
               } catch (IllegalArgumentException var8) {
                  IllegalCommand();
               } catch (IndexOutOfBoundsException var9) {
                  IllegalCommand();
               }
            } else {
               CFG.map.getMapScroll().stopScrollingTheMap();
               CFG.map.getMapScale().setCurrentScale(Map_Scale.MINSCALE);
               CFG.map
                  .getMapCoordinates()
                  .setNewPosX(-((int)((float)(CFG.map.getMapBG().getWidth() / 2) - (float)CFG.GAME_WIDTH / Map_Scale.MINSCALE / 2.0F)));
               CFG.map
                  .getMapCoordinates()
                  .setNewPosY(-((int)((float)(CFG.map.getMapBG().getHeight() / 2) - (float)CFG.GAME_HEIGHT / Map_Scale.MINSCALE / 2.0F)));
            }

            return;
         }

         if (tCMD.equals("centerciv")) {
            if (tempCommand.length > 1) {
               try {
                  int tempID = Integer.parseInt(tempCommand[1]);
                  if (tempID < CFG.game.getCivsSize() && tempID > 0) {
                     CFG.map.getMapCoordinates().centerToCivilizationBox(tempID, true);
                     CFG.toast.setInView(CFG.game.getCiv(tempID).getCivName());
                  }
               } catch (IllegalArgumentException var11) {
                  for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                     if (tempCommand[1].equals(CFG.game.getCiv(i).getCivName()) || tempCommand[1].equals(CFG.game.getCiv(i).getCivTag())) {
                        CFG.map.getMapCoordinates().centerToCivilizationBox(i, true);
                        CFG.toast.setInView(CFG.game.getCiv(i).getCivName());
                        return;
                     }
                  }

                  IllegalCommand();
               } catch (IndexOutOfBoundsException var12) {
                  IllegalCommand();
               }
            } else {
               IllegalCommand();
            }

            return;
         }

         if (tCMD.equals("scale")) {
            if (tempCommand.length > 1) {
               try {
                  CFG.map.getMapScale().setCurrentScale(Float.parseFloat(tempCommand[1].replace(',', '.')));
               } catch (IllegalArgumentException var10) {
                  IllegalCommand();
               }
            } else {
               CFG.map.getMapScale().setCurrentScale(1.0F);
            }

            return;
         }

         if (tCMD.equals("close") || tCMD.equals("bye")) {
            if (CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
               CFG.menuManager.setVisible_InGame_FlagAction_Console(false);
            }

            hideKeyboard();
            return;
         }

         if (tCMD.equals("fps")) {
            AoCGame.drawFPS = !AoCGame.drawFPS;
            return;
         }

         if (tCMD.equals("hi") || tCMD.equals("hello")) {
            if (!CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
               CFG.menuManager.setVisible_InGame_FlagAction_Console(true);
            }

            CFG.toast.setInView(CFG.langManager.get("Hello") + "!");
            addMessage(CFG.langManager.get("Hello") + "!");
            return;
         }

         if (tCMD.equals("spin") || tCMD.equals("iss") || tCMD.equals("wheee") || tCMD.equals("whee")) {
            CFG.map.getMapScroll().setScrollPos(125000, 10);
            CFG.map.getMapScroll().setScrollPos(10, 10);
            hideKeyboard();
            CFG.menuManager.setVisible_InGame_FlagAction(false);
            CFG.map.getMapScroll().startScrollingTheMap();
            CFG.toast.setInView(CFG.langManager.get("Wheee") + "!");
            addMessage(CFG.langManager.get("Wheee") + "!");
            return;
         }

         // 短指令 a / s 在控制台未开启时也可用（与 docs/Commands.smali 的提前分派一致）
         if (tCMD.equals("a") || tCMD.equals("addplayer")) {
            addPlayerFromActiveProvince();
            return;
         }

         if (tCMD.equals("s") || tCMD.equals("spectator") || tCMD.equals("observe") || tCMD.equals("noob")
            || tCMD.equals("drew") || tCMD.equals("durnil") || tCMD.equals("drewdurnil")) {
            enableSpectatorMode();
            return;
         }

         if (tCMD.equals("help") || tCMD.equals("commands") || tCMD.equals("c")) {
            printHelp();
            return;
         }

         if (tCMD.equals("party") || tCMD.equals("fuck") || tCMD.equals("fuk") || tCMD.equals("flags")) {
            if (!CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
               CFG.menuManager.setVisible_InGame_FlagAction_Console(true);
            }

            Random oR = new Random();
            lShit.clear();

            for (int i = 0; i < CFG.GAME_WIDTH + CFG.GAME_HEIGHT; ++i) {
               lShit.add(new Point_XY(oR.nextInt(CFG.GAME_WIDTH), oR.nextInt(CFG.GAME_HEIGHT)));
            }

            lShitTime = System.currentTimeMillis();
            CFG.toast.setInView(CFG.langManager.get("clear"));
            hideKeyboard();
            return;
         }

         // ev / ev=事件id / ev+s+关键词 / ev+c+序号：无需先打开控制台
         if (tCMD.equals("ev") || tCMD.startsWith("ev=") || tCMD.startsWith("ev+")) {
            executeEventCommand(nCommand);
            return;
         }

         /* ---------- 以下指令要求控制台处于开启状态 ---------- */
         if (!CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
            IllegalCommand();
            return;
         }

         if (tCMD.equals("clear")) {
            sConsole.clear();
            lShit.clear();
            return;
         }

         if (tCMD.equals("civs") || tCMD.equals("tags")) {
            for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
               addMessage("CIV ID: " + i + ", TAG: " + CFG.game.getCiv(i).getCivTag() + ", " + CFG.game.getCiv(i).getCivName());
            }

            return;
         }

         if (tCMD.equals("civ")) {
            if (hasActiveLandProvince()) {
               addMessage(
                  "CIV ID: " + activeCivID() + ", TAG: " + CFG.game.getCiv(activeCivID()).getCivTag() + ", " + CFG.game.getCiv(activeCivID()).getCivName()
               );
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("province")) {
            if (hasActiveLandProvince()) {
               addMessage("PROVINCE ID: " + CFG.game.getActiveProvinceID() + ", CIV TAG: " + CFG.game.getCiv(activeCivID()).getCivTag());
               addMessage(
                  "POPULATION: " + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getPopulation()
                     + ", ECONOMY: " + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy()
               );
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("showids")) {
            CFG.game.buildDrawArmy_ShowIDs();
            CFG.toast.setInView("showarmy");
            CFG.toast.setTimeInView(4500);
            addMessage(CFG.langManager.get("Disable") + ": showarmy");
            return;
         }

         if (tCMD.equals("showarmy")) {
            CFG.game.buildDrawArmy();
            return;
         }

         if (tCMD.equals("addciv")) {
            if (tempCommand.length <= 1) {
               IllegalCommand();
            } else if (hasActiveLandProvince() && !CFG.game.getProvince(CFG.game.getActiveProvinceID()).getIsCapital()) {
               for (int i = 1; i < CFG.game.getCivsSize(); ++i) {
                  if (CFG.game.getCiv(i).getCivTag().equals(tempCommand[1])) {
                     IllegalCommand();
                     addMessage(CFG.game.getCiv(i).getCivName() + ": IS IN THE GAME");
                     addMessage("");
                     return;
                  }
               }

               CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateArmy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(0), 0);
               CFG.game.createScenarioAddCivilization(tempCommand[1], CFG.game.getActiveProvinceID(), false, true, true);
               if (CFG.FOG_OF_WAR == 2) {
                  for (int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                     CFG.game.getPlayer(i).addMetCivilization(true);
                  }
               }

               int tempPop = CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getPopulation();
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().clearData();
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().setPopulationOfCivID(activeCivID(), tempPop);
               CFG.game.getCiv(activeCivID()).setMoney(100L);
               CFG.gameAction.updateCivsMovementPoints(activeCivID());
               CFG.gameAction.updateCivsDiplomacyPoints(activeCivID());
               CFG.gameAction.buildRank_Score(activeCivID());
               refreshActiveProvince();
               addMessage(CFG.langManager.get("Added") + ": " + CFG.game.getCiv(activeCivID()).getCivName());
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("t") || tCMD.equals("technology")) {
            if (!hasActiveLandProvince()) {
               chooseAProvince();
            } else if (tempCommand.length > 1) {
               try {
                  int tempTech = Integer.parseInt(tempCommand[1]);
                  if (tempTech > TECHNOLOGY_MAX) {
                     tempTech = TECHNOLOGY_MAX;
                  } else if (tempTech < 1) {
                     tempTech = 1;
                  }

                  CFG.game.getCiv(activeCivID()).setTechnologyLevel((float)tempTech / 100.0F);
                  addMessage(
                     cheatMess() + CFG.langManager.get("Technology") + ": " + CFG.game.getCiv(activeCivID()).getTechnologyLevel()
                        + ", " + CFG.game.getCiv(activeCivID()).getCivName()
                  );
                  addMessage("");
                  refreshActiveProvince();
                  CFG.toast.setInView(cheatMess() + CFG.langManager.get("Technology"));
               } catch (IllegalArgumentException var7) {
                  IllegalCommand();
               }
            } else {
               IllegalCommand();
            }

            return;
         }

         if (tCMD.equals("p") || tCMD.equals("population")) {
            if (hasActiveLandProvince()) {
               CFG.game
                  .getProvince(CFG.game.getActiveProvinceID())
                  .getPopulationData()
                  .setPopulationOfCivID(
                     activeCivID(),
                     CHEAT_AMOUNT + CFG.game.getProvince(CFG.game.getActiveProvinceID()).getPopulationData().getPopulationOfCivID(activeCivID())
                  );
               addMessage(cheatMess() + CFG.langManager.get("Population") + ": +" + CHEAT_AMOUNT);
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Population"));
               if (CFG.menuManager.getVisibleInGame_CensusOfProvince()) {
                  CFG.menuManager.rebuildInGame_CensusOfProvince(CFG.game.getActiveProvinceID());
               }
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("q") || tCMD.equals("setarmy") || tCMD.equals("armyset")) {
            int tArmy = Integer.parseInt(tempCommand[1]);
            if (tArmy >= 0 && hasActiveLandProvince()) {
               CFG.game
                  .getCiv(activeCivID())
                  .setNumOfUnits(CFG.game.getCiv(activeCivID()).getNumOfUnits() - CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy(0));
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateArmy(tArmy);
               CFG.game.getCiv(activeCivID()).setNumOfUnits(CFG.game.getCiv(activeCivID()).getNumOfUnits() + tArmy);
               addMessage(cheatMess() + CFG.langManager.get("Army") + ": " + tArmy);
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Army"));
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("noliberity")) {
            CFG.NO_LIBERITY = !CFG.NO_LIBERITY;
            String tState = cheatMess() + CFG.langManager.get("Liberation") + ": "
               + (CFG.NO_LIBERITY ? CFG.langManager.get("Disabled") : CFG.langManager.get("Enabled"));
            addMessage(tState);
            addMessage("");
            CFG.toast.setInView(tState);
            return;
         }

         if (tCMD.equals("id")) {
            if (CFG.game.getActiveProvinceID() >= 0) {
               addMessage(cheatMess() + CFG.langManager.get("Province") + ": " + CFG.game.getActiveProvinceID());
               addMessage(
                  cheatMess() + CFG.langManager.get("Civilization") + ": " + CFG.game.getCiv(activeCivID()).getCivName()
                     + ": " + CFG.game.getCiv(activeCivID()).getCivID()
               );
               addMessage("");
               refreshActiveProvince();
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("x") || tCMD.equals("war")) {
            int civA = Integer.parseInt(tempCommand[1]);
            int civB = Integer.parseInt(tempCommand[2]);
            if (civA >= 0 && civB >= 0 && CFG.game.getCiv(civA).getNumOfProvinces() > 0 && CFG.game.getCiv(civB).getNumOfProvinces() > 0) {
               CFG.game.declareWar(civA, civB, true);
               addMessage(cheatMess() + CFG.langManager.get("War") + ": " + CFG.game.getCiv(civA).getCivName() + " -> " + CFG.game.getCiv(civB).getCivName());
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("War"));
            } else {
               commandError();
            }

            return;
         }

         if (tCMD.equals("h") || tCMD.equals("peace")) {
            int civA = Integer.parseInt(tempCommand[1]);
            int civB = Integer.parseInt(tempCommand[2]);
            if (civA >= 0 && civB >= 0 && CFG.game.getCivsAtWar(civA, civB)) {
               CFG.game.getCiv(civB).civGameData.civilization_Diplomacy_GameData.messageBox.addMessage(new Message_WeCanSignPeace(civA));
               addMessage(
                  cheatMess() + CFG.langManager.get("Added") + ": " + CFG.game.getCiv(civA).getCivName() + " -> " + CFG.game.getCiv(civB).getCivName()
               );
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Added"));
            } else {
               commandError();
            }

            return;
         }

         if (tCMD.equals("buildport")) {
            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0
               && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getLevelOfPort() >= 0) {
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfPort(1);
               addMessage(cheatMess() + "Port built");
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Port built"));
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("f") || tCMD.equals("buildfort")) {
            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0) {
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfFort(1);
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateDrawArmy();
               addMessage(cheatMess() + "Fort built");
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Fort built"));
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("buildtower")) {
            if (CFG.game.getActiveProvinceID() >= 0 && CFG.game.getProvince(CFG.game.getActiveProvinceID()).getWasteland() < 0) {
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).setLevelOfWatchTower(1);
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).updateDrawArmy();
               addMessage(cheatMess() + "Tower built");
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Tower built"));
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("e") || tCMD.equals("economy")) {
            if (hasActiveLandProvince()) {
               CFG.game.getProvince(CFG.game.getActiveProvinceID()).setEconomy(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getEconomy() + CHEAT_AMOUNT);
               addMessage(cheatMess() + CFG.langManager.get("Economy") + ": +" + CHEAT_AMOUNT);
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Economy"));
               if (CFG.menuManager.getVisibleInGame_CensusOfProvince()) {
                  CFG.menuManager.rebuildInGame_CensusOfProvince(CFG.game.getActiveProvinceID());
               }
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("w") || tCMD.equals("army")) {
            if (CFG.game.getActiveProvinceID() >= 0) {
               CFG.game
                  .getProvince(CFG.game.getActiveProvinceID())
                  .updateArmy(
                     CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID(CFG.activeCivilizationArmyID),
                     CFG.game.getProvince(CFG.game.getActiveProvinceID()).getArmy(CFG.activeCivilizationArmyID) + CHEAT_AMOUNT
                  );
               addMessage(cheatMess() + CFG.langManager.get("Army") + ": +" + CHEAT_AMOUNT);
               addMessage("");
               refreshActiveProvince();
               CFG.toast.setInView(cheatMess() + CFG.langManager.get("Army"));
               if (CFG.menuManager.getVisibleInGame_CensusOfProvince()) {
                  CFG.menuManager.rebuildInGame_CensusOfProvince(CFG.game.getActiveProvinceID());
               }
            } else {
               chooseAProvince();
            }

            return;
         }

         if (tCMD.equals("m") || tCMD.equals("money")) {
            CFG.game.getCiv(playerCivID()).setMoney(CFG.game.getCiv(playerCivID()).getMoney() + (long)CHEAT_AMOUNT);
            addMessage(cheatMess() + CFG.langManager.get("Money") + ": +" + CHEAT_AMOUNT);
            addMessage("");
            CFG.toast.setInView(cheatMess() + CFG.langManager.get("Money"));
            CFG.menuManager.updateInGame_TOP_All(playerCivID());
            return;
         }

         if (tCMD.equals("movement")) {
            int tAdd = CFG.ideologiesManager.getIdeology(CFG.game.getCiv(playerCivID()).getIdeologyID()).COST_OF_MOVE / 2;
            CFG.game.getCiv(playerCivID()).setMovePoints(CFG.game.getCiv(playerCivID()).getMovePoints() + tAdd);
            addMessage(cheatMess() + CFG.langManager.get("MovementPoints") + ": +" + tAdd);
            addMessage("");
            CFG.toast.setInView(cheatMess() + CFG.langManager.get("MovementPoints"));
            CFG.menuManager.updateInGame_TOP_All(playerCivID());
            return;
         }

         if (tCMD.equals("j") || tCMD.equals("diplomacy")) {
            int tAdd = CFG.ideologiesManager.getIdeology(CFG.game.getCiv(playerCivID()).getIdeologyID()).COST_OF_MOVE * 100 / 4;
            CFG.game.getCiv(playerCivID()).setDiplomacyPoints(CFG.game.getCiv(playerCivID()).getDiplomacyPoints() + tAdd);
            addMessage(cheatMess() + CFG.langManager.get("DiplomacyPoints") + ": +" + (float)tAdd / 10.0F);
            addMessage("");
            CFG.toast.setInView(cheatMess() + CFG.langManager.get("DiplomacyPoints"));
            CFG.menuManager.updateInGame_TOP_All(playerCivID());
            return;
         }

         if (tCMD.equals("reloadprovince")) {
            try {
               int tempID = Integer.parseInt(tempCommand[1]);
               if (tempID < CFG.game.getProvincesSize()) {
                  Editor_NeighboringProvinces.updateProvince(tempID);
                  CFG.game.setActiveProvinceID(tempID);
                  CFG.toast.setInView(CFG.game.getProvince(tempID).getName());
               } else {
                  IllegalCommand();
               }
            } catch (IllegalArgumentException var5) {
               IllegalCommand();
            } catch (IndexOutOfBoundsException var6) {
               IllegalCommand();
            }

            return;
         }
      } catch (IndexOutOfBoundsException var13) {
         CFG.exceptionStack(var13);
      } catch (NumberFormatException var14) {
         CFG.exceptionStack(var14);
      } catch (IllegalArgumentException var15) {
         CFG.exceptionStack(var15);
      }

      IllegalCommand();
   }
   /* =============== 通用小工具 =============== */

   private static final String cheatMess() {
      return "[" + CFG.langManager.get("Cheat") + "] ";
   }

   private static final void IllegalCommand() {
      addMessage("# -- " + CFG.langManager.get("UnknownCommand"));
      CFG.toast.setInView("# -- " + CFG.langManager.get("UnknownCommand"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
      addMessage("");
   }

   private static final void commandError() {
      IllegalCommand();
      CFG.toast.setInView(CFG.langManager.get("Error"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
      addMessage(CFG.langManager.get("Error"));
      addMessage("");
   }

   private static final void chooseAProvince() {
      IllegalCommand();
      CFG.toast.setInView(CFG.langManager.get("ChooseAProvince"), CFG.COLOR_TEXT_MODIFIER_NEGATIVE2);
      addMessage(CFG.langManager.get("ChooseAProvince"));
      addMessage("");
   }

   /** 当前选中省份是否为可操作的陆地省份（非海洋、非荒地） */
   private static final boolean hasActiveLandProvince() {
      int tID = CFG.game.getActiveProvinceID();
      return tID >= 0 && CFG.game.getProvince(tID).getWasteland() < 0 && !CFG.game.getProvince(tID).getSeaProvince();
   }

   private static final int activeCivID() {
      return CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID();
   }

   private static final int playerCivID() {
      return CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
   }

   /** 重选当前省份以刷新界面上的省份数据 */
   private static final void refreshActiveProvince() {
      int tActiveProvince = CFG.game.getActiveProvinceID();
      CFG.game.setActiveProvinceID(-1);
      CFG.game.setActiveProvinceID(tActiveProvince);
   }
   /* =============== 指令实现 =============== */

   /** addplayer / a：把当前选中省份的国家变成玩家操作的国家 */
   private static final void addPlayerFromActiveProvince() {
      if (!hasActiveLandProvince() || activeCivID() <= 0 || CFG.game.getCiv(activeCivID()).getControlledByPlayer()) {
         chooseAProvince();
         return;
      }

      if (CFG.SPECTATOR_MODE) {
         CFG.SPECTATOR_MODE = false;
         if (CFG.game.getPlayersSize() == 1) {
            CFG.game.removePlayer(0);
         }
      }

      CFG.game.addPlayer(activeCivID());
      CFG.gameAction.buildFogOfWar(CFG.game.getPlayersSize() - 1);
      if (CFG.FOG_OF_WAR == 2) {
         CFG.game.getPlayer(CFG.game.getPlayersSize() - 1).buildMetProvincesAndCivs();
      }

      CFG.game.getPlayer(CFG.game.getPlayersSize() - 1).loadPlayersFlag();
      addMessage(CFG.langManager.get("Added") + ": " + CFG.game.getCiv(activeCivID()).getCivName());
      addMessage("");
   }

   /** spectator / s：切换到观察者模式 */
   private static final void enableSpectatorMode() {
      CFG.SPECTATOR_MODE = true;
      CFG.toast.setInView("Games -> New Game -> Options -> Spectactor Mode");
      CFG.toast.setTimeInView(4500);
      addMessage("Games -> New Game -> Options -> Spectator Mode");
   }

   /* =============== 系统键盘 =============== */

   /**
    * 收起系统输入法。
    * 只用了 libGDX 的接口（等价于 docs/x系统插件包/手动修改内容.smali 里的
    * CFG.showAndroidKeyboard()，参数取反），桌面端会被忽略。
    * 输入法是否自动弹出由 CFG.showKeyboard_Commands() 决定，
    * 见 docs/控制台系统键盘补丁.smali；这里只负责在收起游戏键盘时把它一起收掉。
    */
   private static final void setSystemKeyboardVisible(boolean nVisible) {
      try {
         Gdx.input.setOnscreenKeyboardVisible(nVisible);
      } catch (Exception var2) {
         CFG.exceptionStack(var2);
      }
   }

   /** 收起游戏键盘，顺带收起系统输入法 */
   private static final void hideKeyboard() {
      CFG.menuManager.getKeyboard().setVisible(false);
      setSystemKeyboardVisible(false);
   }

   private static final void printHelp() {
      if (!CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
         CFG.menuManager.setVisible_InGame_FlagAction_Console(true);
      }

      CFG.toast.setInView(CFG.langManager.get("Help"));
      // 控制台自下往上渲染，倒序输出让帮助在屏幕上正序显示
      addMessage("ev / ev=ID / ev s KEY / ev c NUM");
      addMessage("reloadprovince X, showids, showarmy");
      addMessage("buildport, f (buildfort), buildtower");
      addMessage("x A B (war), h A B (peace), noliberity");
      addMessage("m (money), movement, j (diplomacy)");
      addMessage("p (population), e (economy), w (army), q X (setarmy)");
      addMessage("a (addplayer), addciv TAG, t X (technology)");
      addMessage("civ, civs, province, id, s (spectator)");
      addMessage("console, close, clear, debug, fps, info");
      addMessage("center X, centerciv X, scale X, neutral");
      addMessage("");
      addMessage("#" + CFG.sVERSION + ": " + "1.01415_ELA");
   }
   /* =============== 事件指令 ev =============== */

   /**
    * 事件指令入口，{@code =} 与 {@code +} 都等价于空格：
    * <ul>
    * <li>{@code ev=事件ID} —— 直接触发该事件</li>
    * <li>{@code ev+s+关键词} —— 按事件名 / 国家名搜索，打印带序号的事件列表</li>
    * <li>{@code ev+c+序号} —— 触发上一次搜索结果中该序号对应的事件</li>
    * </ul>
    */
   private static final void executeEventCommand(String nCommand) {
      String tArgs = nCommand.trim().substring(2).replace('=', ' ').replace('+', ' ').trim();
      String[] tParts = tArgs.length() == 0 ? new String[0] : tArgs.split(" +");
      if (tParts.length == 0) {
         printEventHelp();
         return;
      }

      String tSub = tParts[0].toLowerCase();
      if (tSub.equals("s")) {
         if (tParts.length < 2) {
            printEventHelp();
         } else {
            searchEvents(joinFrom(tParts, 1));
         }

         return;
      }

      if (tSub.equals("c")) {
         if (tParts.length < 2) {
            printEventHelp();
            return;
         }

         try {
            int tNum = Integer.parseInt(tParts[1]);
            if (tNum < 1 || tNum > lEventSearchResult.size()) {
               addMessage("# -- ev c: 1 - " + lEventSearchResult.size());
               IllegalCommand();
            } else {
               triggerEvent(lEventSearchResult.get(tNum - 1).intValue());
            }
         } catch (NumberFormatException var4) {
            IllegalCommand();
         }

         return;
      }

      try {
         triggerEvent(Integer.parseInt(tSub));
      } catch (NumberFormatException var5) {
         printEventHelp();
      }
   }

   /** 按关键词搜索事件并打印带序号的结果，结果同时缓存供 {@code ev c 序号} 使用 */
   private static final void searchEvents(String nKeyword) {
      lEventSearchResult = new ArrayList<>();
      sEventSearchKeyword = nKeyword;
      String tKeyword = nKeyword.toLowerCase();

      for (int i = 0; i < CFG.eventsManager.getEventsSize(); ++i) {
         if (getEventSearchText(i).toLowerCase().contains(tKeyword)) {
            lEventSearchResult.add(Integer.valueOf(i));
         }
      }

      int tPrint = Math.min(lEventSearchResult.size(), EVENT_SEARCH_PRINT_LIMIT);
      // 控制台自下往上渲染，倒序输出让列表在屏幕上按序号正序显示
      if (lEventSearchResult.size() > tPrint) {
         addMessage("... +" + (lEventSearchResult.size() - tPrint));
      }

      for (int i = tPrint - 1; i >= 0; --i) {
         int tEventID = lEventSearchResult.get(i).intValue();
         addMessage("[" + (i + 1) + "] " + getEventDisplayName(tEventID) + " (ID: " + tEventID + ")");
      }

      addMessage("# EV SEARCH: " + nKeyword + " -> " + lEventSearchResult.size());
      CFG.toast.setInView("EV: " + nKeyword + " -> " + lEventSearchResult.size());
   }

   /** 触发指定ID的事件：直接弹出原版事件窗口，由玩家在窗口里选择决议 */
   private static final void triggerEvent(int nEventID) {
      if (nEventID < 0 || nEventID >= CFG.eventsManager.getEventsSize()) {
         addMessage("# -- ev: 0 - " + (CFG.eventsManager.getEventsSize() - 1));
         IllegalCommand();
         return;
      }

      String tName = getEventDisplayName(nEventID);
      addMessage(cheatMess() + "Event " + nEventID + ": " + tName);
      addMessage("");
      CFG.toast.setInView(cheatMess() + tName);
      // 收起控制台与键盘，否则事件弹窗会被控制台遮住
      hideKeyboard();
      if (CFG.menuManager.getVisible_InGame_FlagAction_Console()) {
         CFG.menuManager.setVisible_InGame_FlagAction_Console(false);
      }

      // 这两行就是原版 Civilization.runNextEvent() 给玩家弹事件框的路径，
      // 全部使用 APK 内已存在的方法，便于本类单独以 smali 形式插入游戏
      try {
         Menu_InGame_Event.EVENT_ID = nEventID;
         CFG.menuManager.rebuildInGame_Event();
      } catch (Exception var4) {
         // 事件窗口构建失败（例如该事件没有任何决议）时，退回原版的入队逻辑
         CFG.exceptionStack(var4);
         CFG.eventsManager.tryRunEvent(nEventID);
      }
   }

   private static final void printEventHelp() {
      if (lEventSearchResult.size() > 0) {
         addMessage("# LAST: " + sEventSearchKeyword + " -> " + lEventSearchResult.size());
      }

      addMessage("ev+c+NUM  : run event NUM of the last search");
      addMessage("ev+s+KEY  : search events by name / civ name");
      addMessage("ev=ID     : run event by ID");
      addMessage("# EV: '=' and '+' work as separators");
   }

   /** 搜索用文本：原始事件名 + 本地化事件名 + 所属国家名（与事件列表的搜索框一致） */
   private static final String getEventSearchText(int nEventID) {
      Event_GameData tEvent = CFG.eventsManager.getEvent(nEventID);
      return tEvent.getEventName() + " " + CFG.langManager.get(tEvent.getEventName()) + " " + getEventCivName(nEventID);
   }

   private static final String getEventDisplayName(int nEventID) {
      Event_GameData tEvent = CFG.eventsManager.getEvent(nEventID);
      String tCivName = getEventCivName(nEventID);
      return CFG.langManager.get(tEvent.getEventName()) + (tCivName.length() > 0 ? ", " + tCivName : "");
   }

   private static final String getEventCivName(int nEventID) {
      int tCivID = CFG.eventsManager.getEvent(nEventID).getCivID();
      return tCivID > 0 && tCivID < CFG.game.getCivsSize() ? CFG.game.getCiv(tCivID).getCivName() : "";
   }

   private static final String joinFrom(String[] nParts, int nFrom) {
      StringBuilder tBuilder = new StringBuilder();

      for (int i = nFrom; i < nParts.length; ++i) {
         if (i > nFrom) {
            tBuilder.append(" ");
         }

         tBuilder.append(nParts[i]);
      }

      return tBuilder.toString();
   }
}
