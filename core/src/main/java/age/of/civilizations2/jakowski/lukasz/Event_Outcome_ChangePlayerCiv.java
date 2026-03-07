package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 自定义事件效果：更换当前游玩文明
 * 支持可选的“继承原文明科技等级”开关。
 */
public final class Event_Outcome_ChangePlayerCiv extends Event_Outcome {
    private static final long serialVersionUID = 0L;

    /** 目标文明ID */
    private int iCivID = -1;
    /** 是否继承科技 */
    private boolean inheritTech = true;

    @Override
    protected int getCivID() {
        return this.iCivID;
    }

    @Override
    protected void setCivID(int iCivID) {
        this.iCivID = iCivID;
    }

    public boolean getInheritTech() {
        return this.inheritTech;
    }

    public void setInheritTech(boolean inheritTech) {
        this.inheritTech = inheritTech;
    }

    @Override
    protected void editViewID() {
        CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_CHANGEPLAYER;
        X.setMyView(Menu_CreateScenario_Events_Out_ChangePlayerCiv.class);
    }

    @Override
    protected String getConditionText() {
        String key = "ChangePlayerCiv";
        try {
            String name = (this.iCivID > 0 && this.iCivID < CFG.game.getCivsSize())
                    ? CFG.game.getCiv(this.iCivID).getCivName()
                    : CFG.langManager.get("None");
            return CFG.langManager.get(key) + ": " + name
                    + (this.inheritTech ? " (" + CFG.langManager.get("InheritTech") + ")" : "");
        } catch (IndexOutOfBoundsException ex) {
            return CFG.langManager.get(key);
        }
    }

    @Override
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<>();
        List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList<>();
        try {
            tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                    CFG.langManager.get("ChangePlayerCiv") + ": ",
                    CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));

            if (this.iCivID > 0 && this.iCivID < CFG.game.getCivsSize()) {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                        CFG.game.getCiv(this.iCivID).getCivName(), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                tData.add(new MenuElement_Hover_v2_Element_Type_Flag(
                        this.iCivID, CFG.PADDING, 0));
            } else {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                        CFG.langManager.get("None"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
            }
            tElements.add(new MenuElement_Hover_v2_Element2(tData));
            tData.clear();

            if (this.inheritTech) {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                        " [" + CFG.langManager.get("InheritTech") + "]",
                        CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                tElements.add(new MenuElement_Hover_v2_Element2(tData));
            }
            return tElements;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    protected void outcomeAction() {
        try {
            // 只允许玩家通过触发面板手动点击时生效，AI在后台运算时不应抢夺控制权
            if (!CFG.menuManager.getVisibleInGame_Event()) {
                return;
            }

            if (this.iCivID > 0 && this.iCivID < CFG.game.getCivsSize()) {
                int oldPlayerCiv = CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
                float oldTech = 0.1f;
                if (oldPlayerCiv > 0 && oldPlayerCiv < CFG.game.getCivsSize()) {
                    oldTech = CFG.game.getCiv(oldPlayerCiv).getTechnologyLevel();
                }

                // 执行切换
                X.changePlayerCiv(this.iCivID);

                // 处理科技继承
                if (this.inheritTech && oldPlayerCiv > 0) {
                    CFG.game.getCiv(this.iCivID).setTechnologyLevel(oldTech);
                }
            }
        } catch (Exception e) {
            CFG.exceptionStack(e);
        }
    }
}
