//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class Menu_CreateScenario_Events_Out_BuildConstruction extends SliderMenu {
    public static int CustomMenuID = -1;
    int type = 0;
    protected Menu_CreateScenario_Events_Out_BuildConstruction() {
        List<MenuElement> menuElements = new ArrayList();
        int tY = CFG.PADDING;
        menuElements.add(new Button_Menu_LR_Line((String)null, -1, 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        menuElements.add(new Button_Menu((String)null, (int)(50.0F * CFG.GUI_SCALE), 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        tY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
        menuElements.add(new Button_Menu((String)null, (int)(50.0F * CFG.GUI_SCALE), 0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));
        tY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
        menuElements.add(new Slider_BG(0, tY, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, 0, 10, ((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getValue()) {
            protected String getDrawText() {
                return this.getText() + (this.getCurrent() > 0 ? "+" : "") + this.getCurrent();
            }
        });
        int var10000 = tY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
        this.initMenuWithBackButton(new SliderMenuTitle((String)null, CFG.BUTTON_HEIGHT * 3 / 4, false, false), 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4, menuElements);
        this.updateLanguage();
    }

    protected void updateLanguage() {
        type = ((Event_Outcome_BuildConstruction)(CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).type2;
        this.getMenuElement(0).setText(CFG.langManager.get("Save"));
        this.getMenuElement(1).setText(CFG.langManager.get("ConstructionType")+":"+ConstructionType.values()[type]);
        this.getMenuElement(2).setText(CFG.langManager.get("SelectProvinces") + ": " + ((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getProvinces().size());
        this.getMenuElement(3).setText(CFG.langManager.get("ConstructionLevel") + ": ");
        this.getTitle().setText(CFG.langManager.get("SetConstructionLevel"));
    }

    protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean sliderMenuIsActive) {
        super.beginClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        super.drawMenu(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
        int tempButtonID = 1;
        super.endClip(oSB, iTranslateX, iTranslateY, sliderMenuIsActive);
    }

    protected final void actionElement(int iID) {
        switch (iID) {
            case 0:
                this.onBackPressed();
                break;
            case 1:
                type++;
                if(type >= ConstructionType.values().length){
                    type = 0;
                }
                this.getMenuElement(1).setText(CFG.langManager.get("ConstructionType")+":"+ConstructionType.values()[type]);
                ((Event_Outcome_BuildConstruction)(CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).type = ConstructionType.values()[type];
                ((Event_Outcome_BuildConstruction)(CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).type2 = type;
                break;
            case 2:
                CFG.game.getSelectedProvinces().clearSelectedProvinces();
                for(int i = 0; i < ((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getProvinces().size(); ++i) {
                    CFG.game.getSelectedProvinces().addProvince((Integer)((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).getProvinces().get(i));
                }
                CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTPROVINCES_BUILDCONSTRUCTION;
                CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_SELECT_PROVINCES);
                break;
            case 3:
                ((Event_Outcome)((Event_Decision)CFG.eventsManager.lCreateScenario_Event.lDecisions.get(CFG.eventsManager.iCreateEvent_EditTriggerID)).lOutcomes.get(CFG.eventsManager.iCreateEvent_EditConditionID)).setValue(this.getMenuElement(iID).getCurrent());
        }

    }

    protected final void onBackPressed() {
        CFG.menuManager.setViewID(Menu.eCREATE_SCENARIO_EVENTS_DECISION);
        CFG.menuManager.setBackAnimation(true);
    }
}