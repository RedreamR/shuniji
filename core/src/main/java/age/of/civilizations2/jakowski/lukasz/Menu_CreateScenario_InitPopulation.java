/*
 * Shuniji 扩展：设定初始人口菜单
 * 还原自 Menu_CreateScenario_InitPopulation.smali，
 * 并根据用户要求将 Slider 改为输入框模式。
 *
 * 功能：
 *   1. 使用输入框让用户输入当前选择文明的"初始人口乘算比例"
 *   2. 比例值 = 输入值 / 100（例如输入100 => 1.0f 即原始人口）
 *   3. 点击输入框弹出原版数字键盘
 *   4. 输入验证：仅允许非负整数，不允许空值或非法字符
 */
package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

/**
 * 设定初始人口的输入框菜单。
 * 继承自 SliderMenu（保持与 MenuManager 的兼容性）。
 */
class Menu_CreateScenario_InitPopulation extends SliderMenu {

    /** 当前输入框中的值（人口百分比，100 = 原始人口） */
    private int currentValue = 100;

    /** 顶部标题文字 */
    private String sTopText;

    /** 顶部标题文字宽度（用于居中绘制） */
    private int iStepWidth;

    protected Menu_CreateScenario_InitPopulation() {
        ArrayList<MenuElement> menuElements = new ArrayList<>();

        /* ===== 元素 0: 返回按钮（左上角，隐藏） ===== */
        menuElements.add(new Button_Game(null, -1, 0, CFG.PADDING, true));

        /* ===== 元素 1: 保存按钮（右上角） ===== */
        menuElements.add(new Button_Game(null, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH - CFG.PADDING,
                CFG.PADDING, true));

        /* ===== 元素 2: 小地图（右下角，不被遮挡） ===== */
        menuElements.add(new Minimap(
                CFG.GAME_WIDTH - CFG.map.getMapBG().getMinimapWidth(),
                CFG.GAME_HEIGHT - CFG.map.getMapBG().getMinimapHeight()));

        /* ===== 元素 3: 人口乘算输入框按钮（左下区域，宽度贴合小地图左侧） ===== */
        int minimapX = CFG.GAME_WIDTH - CFG.map.getMapBG().getMinimapWidth();
        int inputBtnWidth = minimapX - CFG.PADDING * 2;
        int inputBtnX = CFG.PADDING;
        int inputBtnY = CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT - CFG.PADDING;
        menuElements.add(new Button_Menu(null, -1, inputBtnX, inputBtnY,
                inputBtnWidth, CFG.BUTTON_HEIGHT, true));

        /* 初始化菜单布局：全屏显示 */
        this.initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements);

        /* 加载已有的乘算比例值 */
        if (CFG.iCreateScenario_AssignProvinces_Civ > 0) {
            float existingMultiplier = ShunijiScenarioData_InitPop.getMultiplier(
                    CFG.iCreateScenario_AssignProvinces_Civ);
            currentValue = Math.round(existingMultiplier * 100.0f);
        }

        this.updateLanguage();
    }

    /**
     * 处理各 UI 元素的点击事件。
     */
    @Override
    protected final void actionElement(int iID) {
        switch (iID) {
            case 0: {
                /* 返回按钮 -> 返回上一级 */
                this.onBackPressed();
                return;
            }
            case 1: {
                /* 保存按钮 -> 返回上一级 */
                this.onBackPressed();
                return;
            }
            case 3: {
                /* 点击输入框 -> 弹出数字键盘 */
                openNumberKeyboard();
                return;
            }

            default: {
                super.actionElement(iID);
            }
        }
    }

    /**
     * 弹出原版数字键盘，让用户输入人口乘算比例值。
     * 输入完成后会通过 keyboardSave 回调进行验证和存储。
     */
    private void openNumberKeyboard() {
        /* 从数据源重新读取当前文明的乘算值（确保切换文明后同步） */
        if (CFG.iCreateScenario_AssignProvinces_Civ > 0) {
            float multiplier = ShunijiScenarioData_InitPop.getMultiplier(
                    CFG.iCreateScenario_AssignProvinces_Civ);
            currentValue = Math.round(multiplier * 100.0f);
        }

        /* 设置键盘为数字模式 */
        Keyboard.numbers = true;
        Keyboard.colorPickerMode = false;
        Keyboard.commandsMode = false;

        /* 设置初始显示值为当前值 */
        CFG.keyboardMessage = "" + currentValue;

        /* 自定义键盘回调 */
        final Menu_CreateScenario_InitPopulation self = this;

        /* 保存（确认）回调：验证输入并保存 */
        CFG.keyboardSave = new CFG.Keyboard_Action() {
            @Override
            public void action() {
                self.applyKeyboardInput();
            }
        };

        /* 删除（退格）回调 */
        CFG.keyboardDelete = new CFG.Keyboard_Action() {
            @Override
            public void action() {
                if (CFG.keyboardMessage.length() > 0) {
                    CFG.keyboardMessage = CFG.keyboardMessage.substring(0, CFG.keyboardMessage.length() - 1);
                }
            }
        };

        /* 输入字符回调：只允许数字 */
        CFG.keyboardWrite = new CFG.Keyboard_Action_Write() {
            @Override
            public void action(String nChar) {
                try {
                    if (nChar.length() > 0 && nChar.charAt(0) >= '0' && nChar.charAt(0) <= '9') {
                        CFG.keyboardMessage = CFG.keyboardMessage + nChar;
                        /* 限制最大长度为 6 位数字（最大 999999%） */
                        if (CFG.keyboardMessage.length() > 6) {
                            CFG.keyboardMessage = CFG.keyboardMessage.substring(0, 6);
                        }
                    }
                    /* 非数字字符直接忽略，不追加 */
                } catch (IndexOutOfBoundsException e) {
                    /* 安全忽略 */
                }
            }
        };

        /* 显示键盘 */
        CFG.menuManager.getKeyboard().setVisible(true);
    }

    /**
     * 验证并应用键盘输入的值。
     * 验证规则：
     * - 必须为有效的非负整数
     * - 空输入默认为 100（原始人口）
     * - 超出 int 范围时截断
     */
    private void applyKeyboardInput() {
        int newValue = 100; /* 默认值 */

        try {
            String input = CFG.keyboardMessage.trim();
            if (input.length() > 0) {
                newValue = Integer.parseInt(input);
                /* 不允许负数 */
                if (newValue < 0) {
                    newValue = 0;
                }
            }
        } catch (NumberFormatException e) {
            /* 非法输入回退为默认值 */
            newValue = 100;
            CFG.toast.setInView("Invalid input, reset to 100");
        }

        currentValue = newValue;

        /* 保存到数据管理器 */
        if (CFG.iCreateScenario_AssignProvinces_Civ > 0) {
            float multiplier = (float) currentValue / 100.0f;
            ShunijiScenarioData_InitPop.setMultiplier(
                    CFG.iCreateScenario_AssignProvinces_Civ, multiplier);
        }

        /* 更新输入框显示文本 */
        this.getMenuElement(3).setText(sTopText + ": " + currentValue + "%");

        /* 显示 toast 确认 */
        CFG.toast.setInView("" + currentValue + "% (" + (float) currentValue / 100.0f + "x)");
    }

    /**
     * 绘制顶部标题文字和装饰边框。
     */
    @Override
    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        int menuPosY = this.getMenuPosY();
        int posY = menuPosY + iTranslateY;

        /* 绘制顶部装饰条 */
        CFG.drawEditorTitle_Edge_R_Reflected(oSB, iTranslateX, posY,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2);

        /* 绘制标题文字（居中） */
        int textX = CFG.GAME_WIDTH / 2 - iStepWidth / 2 + iTranslateX;
        int textY = CFG.BUTTON_HEIGHT / 2 - CFG.TEXT_HEIGHT / 2 + CFG.PADDING
                + menuPosY + iTranslateY;
        CFG.drawTextWithShadow(oSB, sTopText, textX, textY, Color.WHITE);

        /* 绘制底部输入框区域的装饰条 */
        MenuElement inputBtn = this.getMenuElement(3);
        int inputBgY = inputBtn.getPosY() - CFG.PADDING;
        int inputBgH = inputBtn.getHeight() + CFG.PADDING * 2;
        CFG.drawEditorTitle_Bot_Edge_LR(oSB, iTranslateX, inputBgY,
                CFG.GAME_WIDTH, inputBgH);

        /* 绘制子元素 */
        super.draw(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }

    /**
     * 按返回键时返回到 eCREATE_SCENARIO_SETTINGS。
     */
    @Override
    protected void onBackPressed() {
        /* 保存初始人口数据到 JSON */
        try {
            String basePath = ShunijiScenarioData_InitPop.getEditorScenarioBasePath();
            ShunijiScenarioData_InitPop.save(basePath);
        } catch (Exception e) {
            /* 安全忽略 */
        }

        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_SETTINGS);

        if (CFG.iCreateScenario_AssignProvinces_Civ > 0) {
            CFG.game.disableDrawCivilizationRegions(CFG.iCreateScenario_AssignProvinces_Civ);
        }

        CFG.game.setActiveProvinceID(-1);
        Game_Render_Province.updateDrawProvinces();

        /* 刷新首都省份的军队宽度 */
        for (int i = 0; i < CFG.game.getProvincesSize(); i++) {
            if (!CFG.game.getProvince(i).getIsCapital())
                continue;
            CFG.game.getProvince(i).getArmy_Obj(0).updateArmyWidth_Just(i);
        }
    }

    /**
     * 更新语言本地化文本。
     */
    @Override
    protected void updateLanguage() {
        /* 顶部标题 */
        sTopText = CFG.langManager.get("StartingCivPopulation");
        try {
            CFG.glyphLayout.setText(CFG.fontMain, sTopText);
            iStepWidth = (int) CFG.glyphLayout.width;
        } catch (Exception e) {
            iStepWidth = 0;
        }

        /* 调用父类 updateLanguage */
        super.updateLanguage();

        /* 返回按钮 */
        this.getMenuElement(0).setText(CFG.langManager.get("Back"));

        /* Save 按钮 */
        this.getMenuElement(1).setText(CFG.langManager.get("Save"));

        /* 输入框按钮文本：标题 + 当前值 */
        this.getMenuElement(3).setText(sTopText + ": " + currentValue + "%");

    }
}
