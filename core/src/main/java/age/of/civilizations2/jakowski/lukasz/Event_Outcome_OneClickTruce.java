package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 自定义事件效果：一键停战
 * 选取的两个文明所在的阵营（所有包含成员）全部无条件和平
 */
public final class Event_Outcome_OneClickTruce extends Event_Outcome {
    private static final long serialVersionUID = 0L;

    protected int iCivID = -1;
    protected int iCivID2 = -1;

    @Override
    protected int getCivID() {
        return this.iCivID;
    }

    @Override
    protected void setCivID(int nCivID) {
        this.iCivID = nCivID;
    }

    @Override
    protected int getCivID2() {
        return this.iCivID2;
    }

    @Override
    protected void setCivID2(int nCivID) {
        this.iCivID2 = nCivID;
    }

    @Override
    protected boolean updateCivIDAfterRemove(int nRemovedCivID) {
        boolean out = false;
        if (this.iCivID == nRemovedCivID) {
            this.iCivID = -1;
            out = true;
        } else if (nRemovedCivID < this.iCivID) {
            --this.iCivID;
        }

        if (this.iCivID2 == nRemovedCivID) {
            this.iCivID2 = -1;
            out = true;
        } else if (nRemovedCivID < this.iCivID2) {
            --this.iCivID2;
        }

        return out;
    }

    @Override
    protected void outcomeAction() {
        if (this.iCivID < 0 || this.iCivID >= CFG.game.getCivsSize() ||
                this.iCivID2 < 0 || this.iCivID2 >= CFG.game.getCivsSize()) {
            return;
        }

        List<Integer> civGroupA = new ArrayList<>();
        List<Integer> civGroupB = new ArrayList<>();

        // 获取A方阵营所有成员 (如果没有阵营则只包含自己)
        int allianceID_A = CFG.game.getCiv(this.iCivID).getAllianceID();
        if (allianceID_A > 0) {
            for (int i = 1; i < CFG.game.getCivsSize(); i++) {
                if (CFG.game.getCiv(i).getAllianceID() == allianceID_A) {
                    civGroupA.add(i);
                }
            }
        } else {
            civGroupA.add(this.iCivID);
        }

        // 获取B方阵营所有成员 (如果没有阵营则只包含自己)
        int allianceID_B = CFG.game.getCiv(this.iCivID2).getAllianceID();
        if (allianceID_B > 0) {
            for (int i = 1; i < CFG.game.getCivsSize(); i++) {
                if (CFG.game.getCiv(i).getAllianceID() == allianceID_B) {
                    civGroupB.add(i);
                }
            }
        } else {
            civGroupB.add(this.iCivID2);
        }

        // 遍历双边阵营成员，对处于战争状态的双方强制执行和平
        for (int a : civGroupA) {
            for (int b : civGroupB) {
                if (a != b && (int) CFG.game.getCivRelation_OfCivB(a, b) == -100) {
                    CFG.game.whitePeace(a, b);
                    CFG.historyManager.addHistoryLog(new HistoryLog_Peace(a, b));
                }
            }
        }
    }

    @Override
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<>();
        List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList<>();
        try {
            if (this.iCivID >= 0 && this.iCivID < CFG.game.getCivsSize() &&
                    this.iCivID2 >= 0 && this.iCivID2 < CFG.game.getCivsSize()) {

                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("OneClickTruce") + ": ",
                        CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                tData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iCivID, 0, CFG.PADDING));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.iCivID).getCivName()));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(" - "));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.iCivID2).getCivName()));
                tData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.iCivID2, CFG.PADDING, 0));
                tElements.add(new MenuElement_Hover_v2_Element2(tData));
            }
        } catch (Exception ex) {
            // Ignored
        }
        return tElements;
    }

    @Override
    protected String getConditionText() {
        try {
            return CFG.langManager.get("OneClickTruce")
                    + ": "
                    + CFG.game.getCiv(this.getCivID()).getCivName()
                    + ", "
                    + CFG.game.getCiv(this.getCivID2()).getCivName();
        } catch (IndexOutOfBoundsException var2) {
            return CFG.langManager.get("OneClickTruce");
        }
    }

    @Override
    protected final void editViewID() {
        CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_ONECLICKTRUCE_A;
        X.setMyView(Menu_CreateScenario_Events_Out_OneClickTruce.class);
    }
}
