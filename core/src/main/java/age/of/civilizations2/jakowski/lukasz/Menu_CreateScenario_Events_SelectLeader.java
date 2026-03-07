package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.graphics.Color;

/**
 * 选择领袖菜单（带搜索功能）的顶部部分，包含返回和搜索按钮。
 * 1:1 翻译自 Menu_CreateScenario_Events_SelectLeader.smali。
 */
public class Menu_CreateScenario_Events_SelectLeader extends SliderMenu {
    public static int xMenu = -1;

    protected Menu_CreateScenario_Events_SelectLeader() {
        List<MenuElement> menuElements = new ArrayList<>();

        // 0: 返回
        menuElements.add(new Button_Menu_LR_Line(null, -1, 0, 0,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true));

        // 1: 搜索文本框 ($1 内部类)
        menuElements.add(new Button_Menu_Classic_Search("", CFG.PADDING * 2, 0, CFG.PADDING,
                CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT, true) {

            @Override
            protected void buildElementHover() {
                List<MenuElement_Hover_v2_Element2> hoverElements = new ArrayList<>();
                List<MenuElement_Hover_v2_Element_Type> textElements = new ArrayList<>();

                textElements.add(new MenuElement_Hover_v2_Element_Type_Text(
                        CFG.langManager.get("Search"), CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));

                hoverElements.add(new MenuElement_Hover_v2_Element2(textElements));

                this.menuElementHover = new MenuElement_Hover_v2(hoverElements);
            }

            @Override
            protected String getTextToDraw() {
                return CFG.langManager.get("Search") + ": " + super.getTextToDraw();
            }
        });

        this.initMenuWithBackButton(new SliderMenuTitle(null, CFG.BUTTON_HEIGHT * 3 / 4, false, false),
                0, CFG.BUTTON_HEIGHT * 3 / 4,
                CFG.GAME_WIDTH, CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 3 / 4,
                menuElements, true, true);

        this.updateLanguage();
    }

    @Override
    protected void actionClose() {
        this.onBackPressed();
    }

    @Override
    protected void actionElement(int iID) {
        if (iID == 0) {
            this.onBackPressed();
        } else {
            CFG.showKeyboard();
        }
    }

    @Override
    protected void onBackPressed() {
        X.setMyView(Menu_CreateScenario_Events_Out_Leader.class);
    }

    @Override
    protected void updateLanguage() {
        this.getMenuElement(0).setText(CFG.langManager.get("Back"));
        this.getTitle().setText(CFG.langManager.get("Leaders"));
    }
}
