package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;
import java.util.List;

/**
 * 国名效果编辑菜单。
 * 1:1 翻译自 Menu_CreateScenario_Events_Out_CivName.smali。
 * 包含3个按钮：保存(0)、选择文明(1)、输入名称(2)。
 */
public final class Menu_CreateScenario_Events_Out_CivName extends SliderMenu {
    /** 菜单注册ID，初始-1表示尚未注册 */
    public static int xMenu = -1;

    public Menu_CreateScenario_Events_Out_CivName() {
        List<MenuElement> menuElements = new ArrayList<>();

        // element[0]: 返回/保存按钮 (Button_Menu_LR_Line)
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, CFG.PADDING,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[1]: 选择文明按钮 (Button_Menu)
        menuElements.add(new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0,
                CFG.PADDING, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // element[2]: 名称输入按钮（匿名内部类，重写getTextToDraw）
        final Menu_CreateScenario_Events_Out_CivName parentMenu = this;
        menuElements.add(new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0,
                CFG.PADDING * 2 + CFG.BUTTON_HEIGHT,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected String getTextToDraw() {
                return CFG.langManager.get("CivilizationName") + ": " + getText();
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
                // 保存：获取输入框文本并设为新国名
                Event_Outcome_CivName outcome = (Event_Outcome_CivName) CFG.eventsManager.lCreateScenario_Event.lDecisions
                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                        .get(CFG.eventsManager.iCreateEvent_EditConditionID);
                outcome.nCivName = this.getMenuElement(2).getText();
                this.onBackPressed();
                break;
            }
            case 1: {
                // 选择文明
                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_NAME;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
                break;
            }
            case 2: {
                // 打开键盘输入
                CFG.showKeyboard();
                break;
            }
        }
    }

    /**
     * 绘制菜单内容：在选择文明按钮上绘制国旗。
     */
    @Override
    protected void draw(SpriteBatch batch, int dX, int dY, boolean bActive) {
        super.beginClip(batch, dX, dY, bActive);
        super.drawMenu(batch, dX, dY, bActive);

        try {
            // 获取当前选中文明的国旗
            int civID = ((Event_Outcome) CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                    .getCivID();
            Image flag = CFG.game.getCiv(civID).getFlag();

            // 计算国旗绘制位置
            int flagX = this.getMenuElement(1).getPosX()
                    + this.getMenuElement(1).getTextPos() / 2
                    - CFG.CIV_FLAG_WIDTH / 2
                    + dX;

            int flagImgH = CFG.game.getCiv(
                    ((Event_Outcome) CFG.eventsManager.lCreateScenario_Event.lDecisions
                            .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                            .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                            .getCivID())
                    .getFlag().getHeight();

            int flagY = -flagImgH
                    + this.getMenuElement(1).getPosY()
                    + this.getMenuPosY()
                    + this.getMenuElement(1).getHeight() / 2
                    - CFG.CIV_FLAG_HEIGHT / 2
                    + dY;

            flag.draw(batch, flagX, flagY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        } catch (Exception e) {
            // 异常时使用随机旗帜
            Image randomFlag = ImageManager.getImage(Images.randomCivilizationFlag);

            int flagX = this.getMenuElement(1).getPosX()
                    + this.getMenuElement(1).getTextPos() / 2
                    - CFG.CIV_FLAG_WIDTH / 2
                    + dX;

            int flagY = this.getMenuElement(1).getPosY()
                    + this.getMenuPosY()
                    - ImageManager.getImage(Images.randomCivilizationFlag).getHeight()
                    + this.getMenuElement(1).getHeight() / 2
                    - CFG.CIV_FLAG_HEIGHT / 2
                    + dY;

            randomFlag.draw(batch, flagX, flagY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        }

        // 绘制旗帜边框
        Image flagRect = ImageManager.getImage(Images.flag_rect);
        int rectX = this.getMenuElement(1).getPosX()
                + this.getMenuElement(1).getTextPos() / 2
                - CFG.CIV_FLAG_WIDTH / 2
                + dX;
        int rectY = this.getMenuElement(1).getPosY()
                + this.getMenuPosY()
                + this.getMenuElement(1).getHeight() / 2
                - CFG.CIV_FLAG_HEIGHT / 2
                + dY;
        flagRect.draw(batch, rectX, rectY);

        super.endClip(batch, dX, dY, bActive);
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

        // element[1]: 选择文明按钮（显示文明名或"SelectCivilization"）
        try {
            int civID = ((Event_Outcome) CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID))
                    .getCivID();
            if (civID >= 0) {
                String civName = CFG.game.getCiv(civID).getCivName();
                this.getMenuElement(1).setText(
                        CFG.langManager.get("Civilization") + ": " + civName);
            } else {
                this.getMenuElement(1).setText(CFG.langManager.get("SelectCivilization"));
            }
        } catch (Exception e) {
            this.getMenuElement(1).setText(CFG.langManager.get("SelectCivilization"));
        }

        // element[2]: 名称输入（当前国名）
        this.getMenuElement(2).setText(
                ((Event_Outcome_CivName) CFG.eventsManager.lCreateScenario_Event.lDecisions
                        .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                        .get(CFG.eventsManager.iCreateEvent_EditConditionID)).nCivName);

        // 标题
        this.getTitle().setText(CFG.langManager.get("UpdateCivName"));
    }
}
