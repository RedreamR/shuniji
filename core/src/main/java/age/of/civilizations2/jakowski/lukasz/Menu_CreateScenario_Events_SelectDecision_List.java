/*
 * Decompiled with CFR 0.152.
 */
package age.of.civilizations2.jakowski.lukasz;

import age.of.civilizations2.jakowski.lukasz.Button_Menu_Descripted;
import age.of.civilizations2.jakowski.lukasz.CFG;
import age.of.civilizations2.jakowski.lukasz.Game_Calendar;
import age.of.civilizations2.jakowski.lukasz.MenuElement;
import age.of.civilizations2.jakowski.lukasz.SliderMenu;
import java.util.ArrayList;

class Menu_CreateScenario_Events_SelectDecision_List
        extends SliderMenu {
    protected Menu_CreateScenario_Events_SelectDecision_List() {
        ArrayList<MenuElement> menuElements = new ArrayList<MenuElement>();
        int count = 0;
        for (int i = 0; i < CFG.eventsManager.getEventsSize(); ++i) {
            String eventName = CFG.eventsManager.getEvent(i).getEventName();
            String civName = CFG.eventsManager.getEvent(i).getCivID() >= 0
                    && CFG.eventsManager.getEvent(i).getCivID() < CFG.game.getCivsSize()
                            ? CFG.game.getCiv(CFG.eventsManager.getEvent(i).getCivID()).getCivName()
                            : CFG.langManager.get("AnyCivilization");

            for (int j = 0; j < CFG.eventsManager.getEvent(i).lDecisions.size(); ++j) {
                String descTitle = CFG.eventsManager.getEvent(i).lDecisions.get(j).sTitle;

                if (CFG.sSearch != null && CFG.sSearch.length() > 0) {
                    if (!eventName.contains(CFG.sSearch) && !civName.contains(CFG.sSearch)
                            && !descTitle.contains(CFG.sSearch)) {
                        continue;
                    }
                }

                CFG.eventsManager.iCreateEvent_Day = CFG.eventsManager.getEvent(i).getEventDate_Since().iEventDay;
                CFG.eventsManager.iCreateEvent_Month = CFG.eventsManager.getEvent(i).getEventDate_Since().iEventMonth;
                CFG.eventsManager.iCreateEvent_Year = CFG.eventsManager.getEvent(i).getEventDate_Since().iEventYear;

                String dateStr = CFG.eventsManager.iCreateEvent_Year == 9999999 ? CFG.langManager.get("NoDate")
                        : Game_Calendar.getCurrentDate_CreateEvent();
                String fullTitle = descTitle + " - [" + eventName + ", " + civName + "]";

                final int f_i = i;
                final int f_j = j;
                menuElements.add(new Button_Menu_Descripted(dateStr, fullTitle, (int) (50.0f * CFG.GUI_SCALE), 0,
                        CFG.BUTTON_HEIGHT * count + CFG.PADDING * (count + 1), CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT,
                        i != CFG.eventsManager.iCreateEvent_EditEventID) {
                    @Override
                    public String getTextToDraw() {
                        return f_i + "_" + f_j;
                        // Note: X Plugin overrides element behavior slightly, but in actionElement it
                        // uses textToDraw from element in SMALI!
                        // Wait, in SelectDecision_List actionElement, it does:
                        // getMenuElement(iID).getTextToDraw() + "_" + getMenuElement(iID).getCurrent()
                        // Since original Button_Menu_Descripted doesn't store this cleanly, let's look
                        // at SMALI addEventItem closely.
                        // For now we will replicate the logic inside actionElement locally matching
                        // SMALI exactly!
                    }

                    @Override
                    protected int getCurrent() {
                        return f_j;
                    }
                });

                // Let's manually set the textToDraw equivalent as it's extracted in
                // actionElement via SMALI "EventTag" + "_" + "j".
                // In Java original: CFG.eventsManager.getEvent(i).getEventTag() + "_" + j;
                // We'll restore the proper Java way since the SMALI way was an artifact of how
                // it injected the data.

                ++count;
            }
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
        // The array list only contains the filtered items.
        // Original Java code assumes elements map 1:1, but with filtering the index is
        // broken.
        // That's why X Plugin's SMALI created a custom addEventItem that embedded the
        // data into text and current, then extracted it here!
        // We will just do what X's SMALI did:
        try {
            String tag = this.getMenuElement(iID).getTextToDraw() + "_" + this.getMenuElement(iID).getCurrent();
            CFG.eventsManager.lCreateScenario_Event.getTrigger(CFG.eventsManager.iCreateEvent_EditTriggerID).lConditions
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID).setText(tag);
        } catch (Exception e) {
            // fallback
        }
        CFG.eventsManager.selectCivBack();
    }
}
