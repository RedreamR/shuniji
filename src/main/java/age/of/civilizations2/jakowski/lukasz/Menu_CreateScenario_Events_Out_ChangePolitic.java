//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Menu_CreateScenario_Events_Out_ChangePolitic extends SliderMenu {
    public static int CustomMenuID = -1;
    protected Menu_CreateScenario_Events_Out_ChangePolitic() {
        List<MenuElement> menuElements = new ArrayList();
        int tY = CFG.PADDING;
        menuElements.add(new Button_Menu_LR_Line((String)null, -1, 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu((String)null, (int)(50.0F * CFG.GUI_SCALE), 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        int var10000 = tY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu((String)null, (int)(50.0F * CFG.GUI_SCALE), 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        var10000 = tY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu((String)null, (int)(50.0F * CFG.GUI_SCALE), 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        var10000 = tY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
        this.initMenuWithBackButton(new SliderMenuTitle((String)null, CFG.BUTTON_HEIGHT * 3 / 4, false, false), 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4, menuElements);
        this.updateLanguage();
    }

    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Save"));
        try {
            this.getMenuElement(1).setText(((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getCivID() >= 0 ? CFG.langManager.get("Civilization") + ": " + CFG.game.getCiv(((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getCivID()).getCivName() : CFG.langManager.get("SelectCivilization"));
        } catch (IndexOutOfBoundsException var2) {
            this.getMenuElement(1).setText(CFG.langManager.get("SelectCivilization"));
        }
        //this.getMenuElement(2).setText(CFG.langManager.get("Category")+":"+CFG.langManager.get());
        this.getTitle().setText(CFG.langManager.get("ChangePolitic"));
    }

    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        int tempButtonID = 1;

        try {
            CFG.game.getCiv(((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getCivID()).getFlag().draw(oSB, this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, -CFG.game.getCiv(((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getCivID()).getFlag().getHeight() + this.getMenuElement(tempButtonID).getPosY() + this.getMenuPosY() + this.getMenuElement(tempButtonID).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        } catch (IndexOutOfBoundsException var7) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, this.getMenuElement(tempButtonID).getPosY() + this.getMenuPosY() - ImageManager.getImage(Images.randomCivilizationFlag).getHeight() + this.getMenuElement(tempButtonID).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        }

        ImageManager.getImage(Images.flag_rect).draw(oSB, this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, this.getMenuElement(tempButtonID).getPosY() + this.getMenuPosY() + this.getMenuElement(tempButtonID).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }

    protected final void actionElement(int iID) {
        switch (iID) {
            case 0:
                this.onBackPressed();
                break;
            case 1:
                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_CHANGEPOLITIC;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
        }

    }

    protected final void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_DECISION);
        CFG.menuManager.setBackAnimation(true);
    }
}
