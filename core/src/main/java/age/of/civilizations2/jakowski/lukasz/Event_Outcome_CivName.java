package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 事件效果：更改文明名称。
 * 1:1 翻译自 Event_Outcome_CivName.smali。
 * 实现 Runnable 接口，outcomeAction 中通过 Gdx.app.postRunnable 执行。
 */
class Event_Outcome_CivName extends Event_Outcome implements Runnable {
    private static final long serialVersionUID = 114514L; // 0x1bf52L

    /** 目标文明ID */
    protected int iCivID = -1;
    /** 新文明名称 */
    protected String nCivName = "";

    @Override
    protected int getCivID() {
        return this.iCivID;
    }

    @Override
    protected void setCivID(int nCivID) {
        this.iCivID = nCivID;
    }

    @Override
    protected String getText() {
        return this.nCivName;
    }

    @Override
    protected void setText(String nText) {
        this.nCivName = nText;
    }

    /**
     * 编辑视图ID：通过 X.setMyView 注册 Menu_CreateScenario_Events_Out_CivName 菜单。
     */
    @Override
    protected void editViewID() {
        X.setMyView(new Class[] { Menu_CreateScenario_Events_Out_CivName.class });
    }

    /**
     * 获取效果条件文本，用于列表显示。
     * 格式："{UpdateCivName}: {CivName} -> {nCivName}" 或 "???"
     */
    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("UpdateCivName") + ": "
                    + CFG.game.getCiv(this.iCivID).getCivName()
                    + " -> " + this.nCivName;
        } catch (Exception e) {
            return "???";
        }
    }

    /**
     * 获取悬停文本，用于详细信息显示。
     */
    @Override
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<>();
        try {
            List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList<>();
            tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                    CFG.langManager.get("UpdateCivName") + ": "
                            + CFG.game.getCiv(this.iCivID).getCivName()
                            + " -> " + this.nCivName,
                    CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            tElements.add(new MenuElement_Hover_v2_Element2(tData));
        } catch (Exception e) {
            // 忽略异常
        }
        return tElements;
    }

    /**
     * 更新文明ID在移除后的偏移。
     */
    @Override
    protected boolean updateCivIDAfterRemove(int nRemovedCivID) {
        if (this.iCivID >= 0) {
            if (this.iCivID == nRemovedCivID) {
                return true;
            }
            if (this.iCivID > nRemovedCivID) {
                this.iCivID--;
            }
        }
        return false;
    }

    /**
     * 执行效果：更新文明名称和其所有城市名称。
     * 通过 Gdx.app.postRunnable(this) 调用 run()。
     */
    @Override
    protected void outcomeAction() {
        com.badlogic.gdx.Gdx.app.postRunnable(this);
    }

    /**
     * Runnable.run() 实现：
     * 1. 设置文明名称
     * 2. 更新该文明每个区域的城市名称
     * 3. 重建文字缩放比例
     */
    @Override
    public void run() {
        try {
            Civilization civ = CFG.game.getCiv(this.iCivID);
            civ.setCivName(CFG.langManager.get(this.nCivName));

            // 遍历文明的每个区域，重计算绘制比例
            for (int r = 0; r < civ.getCivRegionsSize(); r++) {
                Civilization_Region region = civ.getCivRegion(r);
                region.buildScaleOfText();
            }
        } catch (Exception e) {
            // 忽略异常，与SMALI行为一致
        }
    }
}
