//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

class Event_Outcome_ChangePolitic extends Event_Outcome {
    protected int iCivID = -1;
    protected String categoryStr;
    protected String politicStr;
    Event_Outcome_ChangePolitic() {
    }

    protected int getCivID() {
        return this.iCivID;
    }

    protected void setCivID(int nCivID) {
        this.iCivID = nCivID;
    }

    protected boolean updateCivIDAfterRemove(int nRemovedCivID) {
        if (this.iCivID == nRemovedCivID) {
            this.iCivID = -1;
            return true;
        } else {
            if (nRemovedCivID < this.iCivID) {
                --this.iCivID;
            }

            return false;
        }
    }

    protected void outcomeAction() {
        if (this.canMakeAction()) {
            rfPolitics.INSTANCE.applyPolitics(categoryStr+"#"+politicStr,CFG.game.getCiv(iCivID).civGameData);
        }

    }

    protected boolean canMakeAction() {
        try {
            return this.getCivID() >= 0 && this.getCivID() < CFG.game.getCivsSize();
        } catch (IndexOutOfBoundsException var2) {
            return false;
        }
    }

    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        try {
            List<MenuElement_Hover_v2_Element2> tElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList();
            if (this.canMakeAction()) {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("ChangePolitic") + ":", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                tData.add(new MenuElement_Hover_v2_Element_Type_Flag(this.getCivID(), CFG.PADDING, CFG.PADDING));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getCiv(this.getCivID()).getCivName()));
                tElements.add(new MenuElement_Hover_v2_Element2(tData));
                tData.clear();
            }

            return tElements;
        } catch (IndexOutOfBoundsException var3) {
        } catch (NullPointerException var4) {
        }

        return new ArrayList();
    }

    protected String getConditionText() {
        try {
            return CFG.langManager.get("ChangePolitic") + ": " + CFG.game.getCiv(this.getCivID()).getCivName();
        } catch (IndexOutOfBoundsException var2) {
            return CFG.langManager.get("ChangePolitic");
        }
    }

    protected final void editViewID() {
        rfSystem.setMyView(Menu_CreateScenario_Events_Out_ChangePolitic.class);
    }
}
