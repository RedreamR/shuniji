package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 创建情景事件 - 选择领袖列表。
 * 解析游戏内所有的领袖数据，供事件结果(Event_Outcome_Leader)选择。
 * 1:1 翻译自 Menu_CreateScenario_Events_SelectLeader_List.smali
 */
public class Menu_CreateScenario_Events_SelectLeader_List extends SliderMenu {
    private final String[] tags;

    protected Menu_CreateScenario_Events_SelectLeader_List() {
        super();
        List<MenuElement> menuElements = new ArrayList<>();

        // 读取游戏领袖列表文件
        String rawTags = Gdx.files.internal("game/leaders/Age_of_Civilizations").readString();
        this.tags = rawTags.split(";");

        int count = 0;
        String leaderPathPrefix = "game/leaders/";

        if (CFG.sSearch != null && CFG.sSearch.length() > 0) {
            for (int i = 0; i < this.tags.length; i++) {
                try {
                    byte[] data = Gdx.files.internal(leaderPathPrefix + this.tags[i]).readBytes();
                    Leader_GameData leaderData = (Leader_GameData) CFG.deserialize(data);
                    LeaderOfCiv_GameData civLeader = leaderData.getLeaderOfCiv();

                    if (civLeader.getName().contains(CFG.sSearch)) {
                        this.addEventItem(menuElements, count, i, civLeader.getName());
                        count++;
                    }
                } catch (Exception ex) {
                    // Ignore missing or malformed files
                }
            }
        } else {
            for (int i = 0; i < this.tags.length; i++) {
                try {
                    byte[] data = Gdx.files.internal(leaderPathPrefix + this.tags[i]).readBytes();
                    Leader_GameData leaderData = (Leader_GameData) CFG.deserialize(data);

                    this.addEventItem(menuElements, count, i, leaderData.getLeaderOfCiv().getName());
                    count++;
                } catch (Exception ex) {
                    // Ignore missing or malformed files
                }
            }
        }

        int tY = CFG.BUTTON_HEIGHT * 7 / 4;
        this.initMenu(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 7 / 4, false, false),
                0, tY + CFG.PADDING,
                CFG.GAME_WIDTH, CFG.GAME_HEIGHT - tY - CFG.BUTTON_HEIGHT - CFG.PADDING * 2,
                menuElements, true, false);
    }

    @Override
    protected void actionElement(int iID) {
        try {
            int tagIndex = this.getMenuElement(iID).getCurrent();
            String path = "game/leaders/" + this.tags[tagIndex];
            byte[] data = Gdx.files.internal(path).readBytes();
            Leader_GameData leaderData = (Leader_GameData) CFG.deserialize(data);

            Event_Outcome_Leader outcome = (Event_Outcome_Leader) CFG.eventsManager.lCreateScenario_Event.lDecisions
                    .get(CFG.eventsManager.iCreateEvent_EditTriggerID).lOutcomes
                    .get(CFG.eventsManager.iCreateEvent_EditConditionID);

            outcome.setLeader(leaderData.getLeaderOfCiv());
        } catch (Exception e) {
            // Ignore if deserialize or file IO fails
        }

        X.setMyView(Menu_CreateScenario_Events_Out_Leader.class);
    }

    public void addEventItem(List<MenuElement> menuElements, int listIndex, final int tagIndex, String name) {
        int btnWidth = (int) (50.0f * CFG.GUI_SCALE);
        int posY = CFG.BUTTON_HEIGHT * listIndex + CFG.PADDING * (listIndex + 1);

        menuElements.add(new Button_Menu(name, btnWidth, 0, posY,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {
            @Override
            protected int getCurrent() {
                return tagIndex;
            }
        });
    }
}
