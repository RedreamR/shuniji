package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;
import java.util.List;

/**
 * 领袖效果编辑菜单。
 * 1:1 翻译自 Menu_CreateScenario_Events_Out_Leader.smali。
 * 包含35个元素，以及34个内部类。
 */
public class Menu_CreateScenario_Events_Out_Leader extends SliderMenu {
        /** 菜单注册ID，初始-1表示尚未注册 */
        public static int xMenu = -1;

        protected Menu_CreateScenario_Events_Out_Leader() {
                List<MenuElement> menuElements = new ArrayList<>();

                // 0: 返回/保存
                menuElements.add(new Button_Menu_LR_Line(null, -1, 0, CFG.PADDING,
                                CFG.GAME_WIDTH / 2, CFG.BUTTON_HEIGHT, true));

                // 1: 选择领袖
                menuElements.add(new Button_Menu_LR_Line(null, -1, CFG.GAME_WIDTH / 2, CFG.PADDING,
                                CFG.GAME_WIDTH / 2, CFG.BUTTON_HEIGHT, true));

                int btnWidth50 = (int) (50.0f * CFG.GUI_SCALE);

                // 2: 选择文明
                menuElements.add(new Button_Menu(null, btnWidth50, 0,
                                CFG.BUTTON_HEIGHT + CFG.PADDING * 2,
                                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

                Event_Outcome_Leader outcome = (Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                .get(CFG.eventsManager.iCreateEvent_EditConditionID);

                // 3: 领袖名称 ($1)
                menuElements.add(new Button_Menu(outcome.getLeader().getName(), btnWidth50, 0,
                                CFG.BUTTON_HEIGHT * 2 + CFG.PADDING * 3,
                                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
                        @Override
                        protected String getTextToDraw() {
                                return CFG.langManager.get("Name") + ":" + getText();
                        }

                        @Override
                        public void setText(String sText) {
                                super.setText(sText);
                                ((Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                                .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                                                .getLeader().setName(sText);
                        }
                });

                // 4: 领袖图片名 ($2)
                menuElements.add(new Button_Menu(outcome.getLeader().getImage(), btnWidth50, 0,
                                CFG.BUTTON_HEIGHT * 3 + CFG.PADDING * 4,
                                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
                        @Override
                        protected String getTextToDraw() {
                                return CFG.langManager.get("ImageName") + ":" + getText();
                        }

                        @Override
                        public void setText(String sText) {
                                super.setText(sText);
                                ((Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                                .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                                                .getLeader().setImage(sText);
                        }
                });

                // 5: 出生年月 ($3)
                menuElements.add(new Button_Menu(null, btnWidth50, 0,
                                CFG.BUTTON_HEIGHT * 4 + CFG.PADDING * 5,
                                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
                        @Override
                        protected String getTextToDraw() {
                                return CFG.langManager.get("Born") + ":" + getText();
                        }

                        @Override
                        public void setText(String sText) {
                                super.setText(sText);
                                try {
                                        String cleanArgs = sText.replaceAll(" ", "");
                                        String[] splitArgs = cleanArgs.split(",");
                                        int year = Integer.parseInt(splitArgs[0]);
                                        int month = Integer.parseInt(splitArgs[1]);
                                        int day = Integer.parseInt(splitArgs[2]);
                                        Event_Outcome_Leader out = (Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                                        .get(CFG.eventsManager.iCreateEvent_EditConditionID);
                                        out.getLeader().setYear(year);
                                        out.getLeader().setMonth(month);
                                        out.getLeader().setDay(day);
                                } catch (Exception e) {
                                        CFG.exceptionStack(e);
                                }
                        }
                });

                // 6: Wiki链接 ($4)
                menuElements.add(new Button_Menu(outcome.getLeader().getWiki(), btnWidth50, 0,
                                CFG.BUTTON_HEIGHT * 5 + CFG.PADDING * 6,
                                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
                        @Override
                        protected String getTextToDraw() {
                                return "Wiki:" + getText();
                        }

                        @Override
                        public void setText(String sText) {
                                super.setText(sText);
                                ((Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                                .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                                                .getLeader().setWiki(sText);
                        }
                });

                // ======= 修饰符 UI 组 =======
                // +1, text, -1 三个一组排列

                // (Removed Button_Menu_Modifier internally, using direct dynamic setText
                // generation instead)

                // PopGrowth (7,8,9)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 6 + CFG.PADDING * 7,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 7
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 6 + CFG.PADDING * 7,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 8
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 6 + CFG.PADDING * 7, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 9

                // EconomyGrowth (10,11,12)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 7 + CFG.PADDING * 8,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 10
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 7 + CFG.PADDING * 8,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 11
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 7 + CFG.PADDING * 8, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 12

                // IncomeTaxation (13,14,15)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 8 + CFG.PADDING * 9,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 13
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 8 + CFG.PADDING * 9,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 14
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 8 + CFG.PADDING * 9, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 15

                // IncomeProduction (16,17,18)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 9 + CFG.PADDING * 10,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 16
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 9 + CFG.PADDING * 10,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 17
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 9 + CFG.PADDING * 10, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 18

                // Administration (19,20,21)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 10 + CFG.PADDING * 11,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 19
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 10 + CFG.PADDING * 11,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 20
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 10 + CFG.PADDING * 11, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 21

                // Research (22,23,24)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 11 + CFG.PADDING * 12,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 22
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 11 + CFG.PADDING * 12,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 23
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 11 + CFG.PADDING * 12, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 24

                // MilitaryUpkeep (25,26,27)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 12 + CFG.PADDING * 13,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 25
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 12 + CFG.PADDING * 13,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 26
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 12 + CFG.PADDING * 13, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 27

                // AttackBonus (28,29,30)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 13 + CFG.PADDING * 14,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 28
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 13 + CFG.PADDING * 14,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 29
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 13 + CFG.PADDING * 14, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 30

                // DefenseBonus (31,32,33)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 14 + CFG.PADDING * 15,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 31
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 14 + CFG.PADDING * 15,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 32
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 14 + CFG.PADDING * 15, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 33

                // MovementPoints (34,35,36)
                menuElements.add(new Button_Menu("-", -1, 0, CFG.BUTTON_HEIGHT * 15 + CFG.PADDING * 16,
                                CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT, true)); // 34
                menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 15 + CFG.PADDING * 16,
                                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4, CFG.BUTTON_HEIGHT, true)); // 35
                menuElements.add(new Button_Menu("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2,
                                CFG.BUTTON_HEIGHT * 15 + CFG.PADDING * 16, CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT,
                                true)); // 36

                this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false),
                                0, CFG.BUTTON_HEIGHT * 3 / 4,
                                CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4,
                                menuElements);

                this.updateLanguage();
        }

        @Override
        protected final void actionElement(int iID) {
                Event_Outcome_Leader outcome = (Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                .get(CFG.eventsManager.iCreateEvent_EditConditionID);

                float modifierAmount = 0.01f;

                switch (iID) {
                        case 0:
                                this.onBackPressed();
                                break;
                        case 1:
                                X.setMyView(Menu_CreateScenario_Events_SelectLeader.class,
                                                Menu_CreateScenario_Events_SelectLeader_List.class);
                                break;
                        case 2:
                                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_LEADER;
                                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
                                break;
                        case 3:
                        case 4:
                        case 6: // text inputs
                                CFG.showKeyboard();
                                break;
                        case 5: // Born
                                CFG.backToMenu = null;
                                CFG.menuManager.setViewID(Menu.eSCENARIO_AGE);
                                CFG.menuManager.updateSelecetScenarioAge_Slider();
                                break;

                        // PopGrowth
                        case 7:
                                outcome.getLeader().fModifier_PopGrowth -= modifierAmount;
                                this.getMenuElement(8).setCurrent(this.getMenuElement(8).getCurrent() - 1);
                                break;
                        case 9:
                                outcome.getLeader().fModifier_PopGrowth += modifierAmount;
                                this.getMenuElement(8).setCurrent(this.getMenuElement(8).getCurrent() + 1);
                                break;

                        // EconomyGrowth
                        case 10:
                                outcome.getLeader().fModifier_EconomyGrowth -= modifierAmount;
                                this.getMenuElement(11).setCurrent(this.getMenuElement(11).getCurrent() - 1);
                                break;
                        case 12:
                                outcome.getLeader().fModifier_EconomyGrowth += modifierAmount;
                                this.getMenuElement(11).setCurrent(this.getMenuElement(11).getCurrent() + 1);
                                break;

                        // IncomeTaxation
                        case 13:
                                outcome.getLeader().fModifier_IncomeTaxation -= modifierAmount;
                                this.getMenuElement(14).setCurrent(this.getMenuElement(14).getCurrent() - 1);
                                break;
                        case 15:
                                outcome.getLeader().fModifier_IncomeTaxation += modifierAmount;
                                this.getMenuElement(14).setCurrent(this.getMenuElement(14).getCurrent() + 1);
                                break;

                        // IncomeProduction
                        case 16:
                                outcome.getLeader().fModifier_IncomeProduction -= modifierAmount;
                                this.getMenuElement(17).setCurrent(this.getMenuElement(17).getCurrent() - 1);
                                break;
                        case 18:
                                outcome.getLeader().fModifier_IncomeProduction += modifierAmount;
                                this.getMenuElement(17).setCurrent(this.getMenuElement(17).getCurrent() + 1);
                                break;

                        // Administration
                        case 19:
                                outcome.getLeader().fModifier_Administration -= modifierAmount;
                                this.getMenuElement(20).setCurrent(this.getMenuElement(20).getCurrent() - 1);
                                break;
                        case 21:
                                outcome.getLeader().fModifier_Administration += modifierAmount;
                                this.getMenuElement(20).setCurrent(this.getMenuElement(20).getCurrent() + 1);
                                break;

                        // Research
                        case 22:
                                outcome.getLeader().fModifier_Research -= modifierAmount;
                                this.getMenuElement(23).setCurrent(this.getMenuElement(23).getCurrent() - 1);
                                break;
                        case 24:
                                outcome.getLeader().fModifier_Research += modifierAmount;
                                this.getMenuElement(23).setCurrent(this.getMenuElement(23).getCurrent() + 1);
                                break;

                        // MilitaryUpkeep
                        case 25:
                                outcome.getLeader().fModifier_MilitaryUpkeep -= modifierAmount;
                                this.getMenuElement(26).setCurrent(this.getMenuElement(26).getCurrent() - 1);
                                break;
                        case 27:
                                outcome.getLeader().fModifier_MilitaryUpkeep += modifierAmount;
                                this.getMenuElement(26).setCurrent(this.getMenuElement(26).getCurrent() + 1);
                                break;

                        // AttackBonus
                        case 28:
                                outcome.getLeader().fModifier_AttackBonus -= modifierAmount;
                                this.getMenuElement(29).setCurrent(this.getMenuElement(29).getCurrent() - 1);
                                break;
                        case 30:
                                outcome.getLeader().fModifier_AttackBonus += modifierAmount;
                                this.getMenuElement(29).setCurrent(this.getMenuElement(29).getCurrent() + 1);
                                break;

                        // DefenseBonus
                        case 31:
                                outcome.getLeader().fModifier_DefenseBonus -= modifierAmount;
                                this.getMenuElement(32).setCurrent(this.getMenuElement(32).getCurrent() - 1);
                                break;
                        case 33:
                                outcome.getLeader().fModifier_DefenseBonus += modifierAmount;
                                this.getMenuElement(32).setCurrent(this.getMenuElement(32).getCurrent() + 1);
                                break;

                        // MovementPoints
                        case 34:
                                outcome.getLeader().fModifier_MovementPoints -= modifierAmount;
                                this.getMenuElement(35).setCurrent(this.getMenuElement(35).getCurrent() - 1);
                                break;
                        case 36:
                                outcome.getLeader().fModifier_MovementPoints += modifierAmount;
                                this.getMenuElement(35).setCurrent(this.getMenuElement(35).getCurrent() + 1);
                                break;

                        // 中间的显示文本框点击
                        case 8:
                        case 11:
                        case 14:
                        case 17:
                        case 20:
                        case 23:
                        case 26:
                        case 29:
                        case 32:
                        case 35:
                                String valPrefix = this.getMenuElement(iID).getCurrent() > 0 ? "+" : "";
                                CFG.toast.setInView(
                                                this.getMenuElement(iID).getText());
                                break;
                }
                if (iID >= 7 && iID <= 36 && (iID - 7) % 3 != 1) {
                        this.updateLanguage();
                }
        }

        @Override
        protected void draw(SpriteBatch batch, int dX, int dY, boolean bActive) {
                super.beginClip(batch, dX, dY, bActive);
                super.drawMenu(batch, dX, dY, bActive);

                int flagX = this.getMenuElement(2).getPosX() + this.getMenuElement(2).getTextPos() / 2
                                - CFG.CIV_FLAG_WIDTH / 2
                                + dX;

                try {
                        int civID = ((Event_Outcome) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                        .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                                        .getCivID();
                        Image flag = CFG.game.getCiv(civID).getFlag();

                        int flagImgH = flag.getHeight();
                        int flagY = -flagImgH + this.getMenuElement(2).getPosY() + this.getMenuPosY()
                                        + this.getMenuElement(2).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + dY;

                        flag.draw(batch, flagX, flagY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                } catch (Exception e) {
                        Image randomFlag = ImageManager.getImage(Images.randomCivilizationFlag);
                        int flagY = this.getMenuElement(2).getPosY() + this.getMenuPosY()
                                        - randomFlag.getHeight() + this.getMenuElement(2).getHeight() / 2
                                        - CFG.CIV_FLAG_HEIGHT / 2 + dY;
                        randomFlag.draw(batch, flagX, flagY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
                }

                Image flagRect = ImageManager.getImage(Images.flag_rect);
                int rectY = this.getMenuElement(2).getPosY() + this.getMenuPosY()
                                + this.getMenuElement(2).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + dY;
                flagRect.draw(batch, flagX, rectY); // flagRect 使用与国旗相同的 x 坐标

                super.endClip(batch, dX, dY, bActive);
        }

        @Override
        protected final void onBackPressed() {
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_DECISION);
                CFG.menuManager.setBackAnimation(true);
        }

        @Override
        protected void updateLanguage() {
                this.getMenuElement(0).setText(CFG.langManager.get("Save"));
                this.getMenuElement(1).setText(CFG.langManager.get("SelectLeaders"));

                Event_Outcome_Leader outcome = (Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                                .get(CFG.eventsManager.iCreateEvent_EditConditionID);

                int civID = outcome.getCivID();
                if (civID < 0) {
                        this.getMenuElement(2).setText(CFG.langManager.get("SelectCivilization"));
                } else {
                        this.getMenuElement(2).setText(CFG.game.getCiv(civID).getCivName());
                }

                // 5: Born
                this.getMenuElement(5).setText(outcome.getLeader().getDay() + " "
                                + Game_Calendar.getMonthName(outcome.getLeader().getMonth()) + " "
                                + outcome.getLeader().getYear());

                // 循环重建动态文本避免僵尸缓存
                String[] keys = { "PopulationGrowthModifier", "EconomyGrowthModifier", "IncomeTaxation",
                                "IncomeProduction", "AdministrationCost", "Research", "MilitaryUpkeep", "AttackBonus",
                                "DefenseBonus", "MovementPoints" };
                float[] values = { outcome.getLeader().fModifier_PopGrowth, outcome.getLeader().fModifier_EconomyGrowth,
                                outcome.getLeader().fModifier_IncomeTaxation,
                                outcome.getLeader().fModifier_IncomeProduction,
                                outcome.getLeader().fModifier_Administration, outcome.getLeader().fModifier_Research,
                                outcome.getLeader().fModifier_MilitaryUpkeep, outcome.getLeader().fModifier_AttackBonus,
                                outcome.getLeader().fModifier_DefenseBonus,
                                outcome.getLeader().fModifier_MovementPoints };
                for (int i = 0; i < 10; i++) {
                        int elID = 8 + i * 3;
                        String prefix = values[i] > 0 ? "+" : "";
                        this.getMenuElement(elID).setText(CFG.langManager.get(keys[i]) + ": " + prefix
                                        + (int) (values[i] * 100.0f) + "%");
                        this.getMenuElement(elID).setCurrent((int) (values[i] * 100.0f));
                }

                this.getTitle().setText(CFG.langManager.get("UpdateLeader"));
        }
}
