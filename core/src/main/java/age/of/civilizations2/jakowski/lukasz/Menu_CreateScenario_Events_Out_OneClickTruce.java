package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;

public class Menu_CreateScenario_Events_Out_OneClickTruce extends SliderMenu {
    // Luminosity xMenu reflective registration hook
    public static int xMenu = -1;

    protected Menu_CreateScenario_Events_Out_OneClickTruce() {
        ArrayList<MenuElement> menuElements = new ArrayList<MenuElement>();
        int tY = CFG.PADDING;

        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true)); // 0: 保存
        menuElements.add(
                new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true)); // 1:
                                                                                                                       // 选国A

        tY += ((MenuElement) menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
        menuElements.add(
                new Button_Menu(null, (int) (50.0f * CFG.GUI_SCALE), 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true)); // 2:
                                                                                                                       // 选国B

        this.initMenuWithBackButton(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false), 0,
                CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4, menuElements);
        this.updateLanguage();
    }

    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Save"));

        // Element 1: CivID
        try {
            int civID = CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get((int) CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID).getCivID();
            this.getMenuElement(1)
                    .setText(civID >= 0
                            ? CFG.langManager.get("Civilization") + ": " + CFG.game.getCiv(civID).getCivName()
                            : CFG.langManager.get("SelectCivilization"));
        } catch (IndexOutOfBoundsException ex) {
            this.getMenuElement(1).setText(CFG.langManager.get("SelectCivilization"));
        }

        // Element 2: CivID2
        try {
            int civID2 = CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get((int) CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID).getCivID2();
            this.getMenuElement(2)
                    .setText(civID2 >= 0
                            ? CFG.langManager.get("Civilization") + ": " + CFG.game.getCiv(civID2).getCivName()
                            : CFG.langManager.get("SelectCivilization"));
        } catch (IndexOutOfBoundsException ex) {
            this.getMenuElement(2).setText(CFG.langManager.get("SelectCivilization"));
        }

        this.getTitle().setText(CFG.langManager.get("OneClickTruce"));
    }

    @Override
    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);

        // Draw Flag for Element 1
        int tempButtonID = 1;
        try {
            int civID = CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get((int) CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID).getCivID();
            CFG.game.getCiv(civID).getFlag().draw(oSB,
                    this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2
                            - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                    -CFG.game.getCiv(civID).getFlag().getHeight() + this.getMenuElement(tempButtonID).getPosY()
                            + this.getMenuPosY() + this.getMenuElement(tempButtonID).getHeight() / 2
                            - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY,
                    CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        } catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB,
                    this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2
                            - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                    this.getMenuElement(tempButtonID).getPosY() + this.getMenuPosY()
                            - ImageManager.getImage(Images.randomCivilizationFlag).getHeight()
                            + this.getMenuElement(tempButtonID).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY,
                    CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        }
        ImageManager.getImage(Images.flag_rect).draw(oSB,
                this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2
                        - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                this.getMenuElement(tempButtonID).getPosY() + this.getMenuPosY()
                        + this.getMenuElement(tempButtonID).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);

        // Draw Flag for Element 2
        tempButtonID = 2;
        try {
            int civID2 = CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get((int) CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID).getCivID2();
            CFG.game.getCiv(civID2).getFlag().draw(oSB,
                    this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2
                            - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                    -CFG.game.getCiv(civID2).getFlag().getHeight() + this.getMenuElement(tempButtonID).getPosY()
                            + this.getMenuPosY() + this.getMenuElement(tempButtonID).getHeight() / 2
                            - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY,
                    CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        } catch (IndexOutOfBoundsException ex) {
            ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB,
                    this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2
                            - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                    this.getMenuElement(tempButtonID).getPosY() + this.getMenuPosY()
                            - ImageManager.getImage(Images.randomCivilizationFlag).getHeight()
                            + this.getMenuElement(tempButtonID).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY,
                    CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
        }
        ImageManager.getImage(Images.flag_rect).draw(oSB,
                this.getMenuElement(tempButtonID).getPosX() + this.getMenuElement(tempButtonID).getTextPos() / 2
                        - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX,
                this.getMenuElement(tempButtonID).getPosY() + this.getMenuPosY()
                        + this.getMenuElement(tempButtonID).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);

        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }

    @Override
    protected final void actionElement(int iID) {
        switch (iID) {
            case 0: {
                this.onBackPressed();
                break;
            }
            case 1: {
                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_ONECLICKTRUCE_A;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
                break;
            }
            case 2: {
                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTCIV_ONECLICKTRUCE_B;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_CIV);
                break;
            }
        }
    }

    @Override
    protected final void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_DECISION);
        CFG.menuManager.setBackAnimation(true);
    }
}
