package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 省名效果编辑菜单。
 * 1:1 翻译自 Menu_CreateScenario_Events_Out_ProvinceName.smali。
 * 包含3个按钮：保存(0)、选择省份(1)、输入名称(2)。
 */
public final class Menu_CreateScenario_Events_Out_ProvinceName extends SliderMenu {
    /** 菜单注册ID，初始-1表示尚未注册 */
    public static int xMenu = -1;

    public Menu_CreateScenario_Events_Out_ProvinceName() {
        List<MenuElement> menuElements = new ArrayList<>();

        // element[0]: 保存按钮 (Button_Menu，注意非LR_Line)
        menuElements.add(new Button_Menu(null, -1, 0, CFG.PADDING,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[1]: 选择省份按钮
        menuElements.add(new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0,
                CFG.PADDING, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[2]: 名称输入按钮（匿名内部类，重写getTextToDraw）
        menuElements.add(new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0,
                CFG.PADDING * 2 + CFG.BUTTON_HEIGHT,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected String getTextToDraw() {
                return CFG.langManager.get("ProvinceName") + ": " + getText();
            }
        });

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
                // 保存：获取输入框文本并设为省份新名称
                Event_Outcome_ProvinceName outcome = (Event_Outcome_ProvinceName) CFG.eventsManager.lCreateScenario_Event.lDecisions
                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                        .get(CFG.eventsManager.iCreateEvent_EditConditionID);
                outcome.setText(this.getMenuElement(2).getText());
                this.onBackPressed();
                break;
            }
            case 1: {
                // 选择省份
                CFG.game.getSelectedProvinces().clearSelectedProvinces();

                int provinceID = ((Event_Outcome) CFG.eventsManager.lCreateScenario_Event.lDecisions
                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                        .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                        .getValue();

                if (provinceID >= 0) {
                    CFG.game.getSelectedProvinces().addProvince(provinceID);
                }

                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.SELECT_PROVINCE_NAME;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_PROVINCES);
                break;
            }
            case 2: {
                // 打开键盘输入
                CFG.showKeyboard();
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

        // element[1]: 选择省份按钮
        int provinceID = ((Event_Outcome) CFG.eventsManager.lCreateScenario_Event.lDecisions
                .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                .getValue();

        if (provinceID >= 0) {
            this.getMenuElement(1).setText(
                    CFG.langManager.get("SelectProvince") + ": "
                            + CFG.game.getProvince(provinceID).getName());
        } else {
            this.getMenuElement(1).setText(CFG.langManager.get("SelectProvince"));
        }

        // element[2]: 名称输入（当前省名）
        this.getMenuElement(2).setText(
                ((Event_Outcome) CFG.eventsManager.lCreateScenario_Event.lDecisions
                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                        .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                        .getText());

        // 标题
        this.getTitle().setText(CFG.langManager.get("UpdateProvinceName"));
    }
}
