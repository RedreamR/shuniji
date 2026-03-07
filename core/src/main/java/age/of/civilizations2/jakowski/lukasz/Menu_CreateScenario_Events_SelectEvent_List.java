/*
 * Decompiled with CFR 0.152.
 */
package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Button_Menu;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.MenuElement;
import age.of.civilizations2.jakowski.lukasz.SliderMenu;
import java.util.ArrayList;

class Menu_CreateScenario_Events_SelectEvent_List
        extends SliderMenu {
    protected Menu_CreateScenario_Events_SelectEvent_List() {
        ArrayList<MenuElement> menuElements = new ArrayList<MenuElement>();
        int count = 0;
        for (int i = 0; i < CFG.eventsManager.getEventsSize(); ++i) {
            String eventName = CFG.eventsManager.getEvent(i).getEventName();
            String civName = CFG.eventsManager.getEvent(i).getCivID() >= 0
                    && CFG.eventsManager.getEvent(i).getCivID() < CFG.game.getCivsSize()
                            ? CFG.game.getCiv(CFG.eventsManager.getEvent(i).getCivID()).getCivName()
                            : "";

            if (CFG.sSearch != null && CFG.sSearch.length() > 0) {
                if (!eventName.contains(CFG.sSearch) && !civName.contains(CFG.sSearch)) {
                    continue;
                }
            }

            String text = eventName + (civName.length() > 0 ? ", " + civName : "") + " ["
                    + CFG.eventsManager.getEvent(i).getEventTag() + "]";

            final int f_i = i;
            menuElements.add(new Button_Menu(text, (int) (50.0f * CFG.GUI_SCALE), 0,
                    CFG.BUTTON_HEIGHT * count + CFG.PADDING * (count + 1), CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT,
                    i != CFG.eventsManager.iCreateEvent_EditEventID) {
                @Override
                protected int getCurrent() {
                    return f_i;
                }
            });
            ++count;
        }
        this.initMenu(null, 0, CFG.BUTTON_HEIGHT * 3 / 4, CFG.GAME_WIDTH,
                CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4 - CFG.BUTTON_HEIGHT - CFG.PADDING, menuElements, true,
                false);
        this.updateLanguage();
    }

    @Override
    protected void updateLanguage() {
    }

    @Override
    protected final void actionElement(int iID) {
        try {
            int eventIndex = this.getMenuElement(iID).getCurrent();
            CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get((int) CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID)
                    .setText(CFG.eventsManager.getEvent(eventIndex).getEventTag());
        } catch (Exception e) {
            // Index mismatch guard
        }
        CFG.eventsManager.selectCivBack();
    }
}
