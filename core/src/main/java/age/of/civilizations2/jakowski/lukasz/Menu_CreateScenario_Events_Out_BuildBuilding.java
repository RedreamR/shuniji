package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 建造建筑效果编辑菜单。
 */
public final class Menu_CreateScenario_Events_Out_BuildBuilding extends SliderMenu {
    /** 菜单注册ID，必须提供，否则反射加载器崩溃 */
    public static int xMenu = -1;

    public Menu_CreateScenario_Events_Out_BuildBuilding() {
        List<MenuElement> menuElements = new ArrayList<>();

        // element[0]: 保存返回
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, CFG.PADDING,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[1]: 选择目标省份
        menuElements.add(new Button_Menu(null, -1, 0, CFG.PADDING * 2 + CFG.BUTTON_HEIGHT,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[2]: 选择建筑类型
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, CFG.PADDING * 3 + CFG.BUTTON_HEIGHT * 2,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[3]: - 级数
        menuElements.add(new Button_Menu_LR_Line("-", -1, 0, CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3,
                CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[4]: 当前设定的级数指示
        menuElements.add(new Button_Menu(null, -1, CFG.BUTTON_WIDTH, CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3,
                CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2, CFG.BUTTON_HEIGHT, true));

        // element[5]: + 级数
        menuElements.add(new Button_Menu_LR_Line("+", -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH,
                CFG.PADDING * 4 + CFG.BUTTON_HEIGHT * 3,
                CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT, true));

        this.initMenuWithBackButton(
                new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false),
                0, CFG.BUTTON_HEIGHT * 3 / 4,
                CFG.GAME_WIDTH,
                CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4,
                menuElements);

        this.updateLanguage();
    }

    @Override
    protected final void actionElement(int iID) {
        // 提取当前操作的建筑结果对象
        Event_Outcome_BuildBuilding outcome = (Event_Outcome_BuildBuilding) CFG.eventsManager.lCreateScenario_Event.lDecisions
                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                .get(CFG.eventsManager.iCreateEvent_EditConditionID);

        switch (iID) {
            case 0:
                // 返回并保存
                this.onBackPressed();
                break;
            case 1:
                // 进入世界地图选省份
                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTPROVINCES_BUILDBUILDING;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_PROVINCES);
                break;
            case 2:
                // 切换建筑类型 (0~7 循环)
                int currentType = outcome.getBuildingType();
                currentType = (currentType + 1) % 8;
                outcome.setBuildingType(currentType);
                // 每次切换时重置 level 为 1，避免不同 maxLevel 之间的逻辑错乱
                outcome.setLevel(1);
                updateLanguage();
                break;
            case 3:
                // 减少级数 (-1 ~ - maxLevel，0 为拉满，不能超越上下限，假设负的最大量为 -5 以覆盖所有场景)
                int lMinus = outcome.getLevel();
                if (lMinus > -5 && lMinus != 0) {
                    outcome.setLevel(lMinus - 1);
                } else if (lMinus == 0) {
                    // 如果拉满（0），往下调视为 -1
                    outcome.setLevel(-1);
                }
                updateLanguage();
                break;
            case 4:
                // 点击数字本身，视为置为 0 (拉满建筑至最高级)
                outcome.setLevel(0);
                updateLanguage();
                break;
            case 5:
                // 增加级数 (最大 +5，0 为拉满)
                int lPlus = outcome.getLevel();
                if (lPlus < 5 && lPlus != 0) {
                    outcome.setLevel(lPlus + 1);
                } else if (lPlus == 0) {
                    // 如果原来是拉满，则重新从 +1 算起
                    outcome.setLevel(1);
                }
                updateLanguage();
                break;
        }
    }

    @Override
    protected void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_DECISION);
        CFG.menuManager.setBackAnimation(true);
    }

    @Override
    protected void updateLanguage() {
        Event_Outcome_BuildBuilding outcome = (Event_Outcome_BuildBuilding) CFG.eventsManager.lCreateScenario_Event.lDecisions
                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                .get(CFG.eventsManager.iCreateEvent_EditConditionID);

        this.getMenuElement(0).setText(CFG.langManager.get("Save"));

        // element[1]: 省份选择状态指示
        List<Integer> lProvinces = outcome.getProvinces();
        if (lProvinces != null && lProvinces.size() > 0) {
            try {
                if (lProvinces.size() == 1) {
                    this.getMenuElement(1).setText(CFG.langManager.get("Province") + ": "
                            + CFG.game.getProvince(lProvinces.get(0)).getName());
                } else {
                    this.getMenuElement(1).setText(CFG.langManager.get("Provinces") + ": "
                            + lProvinces.size());
                }
            } catch (Exception e) {
                this.getMenuElement(1).setText(CFG.langManager.get("SelectProvince"));
            }
        } else {
            this.getMenuElement(1).setText(CFG.langManager.get("SelectProvince"));
        }

        // element[2]: 建筑类型
        String typeName = getBuildingTypeName(outcome.getBuildingType());
        try {
            this.getMenuElement(2).setText(CFG.langManager.get("Building") + ": " + typeName);
        } catch (Exception e) {
            this.getMenuElement(2).setText("Building: " + typeName);
        }

        // element[4]: 级数指示
        int lv = outcome.getLevel();
        if (lv == 0) {
            this.getMenuElement(4).setText(CFG.langManager.get("BuildBuilding") + ": Max");
        } else if (lv > 0) {
            this.getMenuElement(4).setText(CFG.langManager.get("BuildBuilding") + ": +" + lv);
        } else {
            this.getMenuElement(4).setText(
                    CFG.langManager.get("BuildBuilding") + ": " + lv + " (" + CFG.langManager.get("Destroy") + ")");
        }

        try {
            this.getTitle().setText(CFG.langManager.get("BuildBuilding"));
        } catch (Exception e) {
            this.getTitle().setText("Build Building");
        }
    }

    private String getBuildingTypeName(int type) {
        try {
            switch (type) {
                case 0:
                    return CFG.langManager.get("Fort");
                case 1:
                    return CFG.langManager.get("WatchTower");
                case 2:
                    return CFG.langManager.get("Port");
                case 3:
                    return CFG.langManager.get("Farm");
                case 4:
                    return CFG.langManager.get("Workshop");
                case 5:
                    return CFG.langManager.get("Library");
                case 6:
                    return CFG.langManager.get("Armoury");
                case 7:
                    return CFG.langManager.get("SupplyCamp");
                default:
                    return "Unknown";
            }
        } catch (Exception e) {
            return "Building";
        }
    }
}
