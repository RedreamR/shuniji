package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 更新游玩文明（更换玩家控制的国家）效果的编辑界面。
 */
public final class Menu_CreateScenario_Events_Out_ChangePlayerCiv extends SliderMenu {
    /** 菜单注册ID，必须为 public static int 以适配 X 系统的反射机制 */
    public static int xMenu = -1;

    public Menu_CreateScenario_Events_Out_ChangePlayerCiv() {
        List<MenuElement> menuElements = new ArrayList<>();

        // element[0]: 保存按钮
        menuElements.add(new Button_Menu(null, -1, 0, CFG.PADDING,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[1]: 选择文明按钮
        menuElements.add(new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0,
                CFG.PADDING * 2 + CFG.BUTTON_HEIGHT, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[2]: 是否继承科技等级（Checkbox）
        boolean initialTechState = true;
        try {
            Event_Outcome_ChangePlayerCiv outcome = (Event_Outcome_ChangePlayerCiv) CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID);
            initialTechState = outcome.getInheritTech();
        } catch (Exception e) {
        }

        menuElements.add(new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0,
                CFG.PADDING * 3 + CFG.BUTTON_HEIGHT * 2,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true, initialTechState));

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
        switch (iID) {
            case 0: {
                this.onBackPressed();
                break;
            }
            case 1: {
                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_CHANGEPLAYER;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
                break;
            }
            case 2: {
                Event_Outcome_ChangePlayerCiv outcome = (Event_Outcome_ChangePlayerCiv) CFG.eventsManager.lCreateScenario_Event.lDecisions
                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                        .get(CFG.eventsManager.iCreateEvent_EditConditionID);
                outcome.setInheritTech(!outcome.getInheritTech());
                this.getMenuElement(2).setCheckboxState(outcome.getInheritTech());
                break;
            }
        }
    }

    @Override
    protected void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_DECISION);
        CFG.menuManager.setBackAnimation(true);
    }

    @Override
    protected void updateLanguage() {
        // element[0]: 保存按钮
        this.getMenuElement(0).setText(CFG.langManager.get("Save"));

        // element[1]: 选择文明按钮
        Event_Outcome_ChangePlayerCiv outcome = (Event_Outcome_ChangePlayerCiv) CFG.eventsManager.lCreateScenario_Event.lDecisions
                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                .get(CFG.eventsManager.iCreateEvent_EditConditionID);

        int civID = outcome.getCivID();
        if (civID > 0 && civID < CFG.game.getCivsSize()) {
            this.getMenuElement(1).setText(
                    CFG.langManager.get("SelectCivilization") + ": "
                            + CFG.game.getCiv(civID).getCivName());
        } else {
            this.getMenuElement(1).setText(CFG.langManager.get("SelectCivilization"));
        }

        // element[2]: 继承科技复选框
        this.getMenuElement(2).setText(CFG.langManager.get("InheritTech"));

        // 标题
        this.getTitle().setText(CFG.langManager.get("ChangePlayerCiv"));
    }
}
