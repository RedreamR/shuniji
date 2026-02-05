package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import team.rainfall.finality.luminosity2.annotations.Mixin;

import static age.of.civilizations2.jakowski.lukasz.CFG.*;

@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.CFG")
public class MixinCFG {
    protected static final void drawVersion_LEFT_BOT(SpriteBatch oSB, int iTranslateX) {
        CFG.fontMain.getData().setScale(0.7f);
        CFG.drawText(oSB, CFG.sVERSION + ": " + CFG.VERSION, PADDING + iTranslateX, (CFG.GAME_HEIGHT - PADDING) - ((int) (TEXT_HEIGHT * 0.7f)), new Color(1.0f, 1.0f, 1.0f, 0.25f));
        CFG.drawText(oSB, "Shuniji Engine by Team Rainfall", PADDING + iTranslateX, (CFG.GAME_HEIGHT - PADDING - PADDING) - ((int) (TEXT_HEIGHT * 1.4f)), new Color(1.0f, 1.0f, 1.0f, 0.25f));

        fontMain.getData().setScale(1.0f);
    }
    protected static final void showKeyboard(int nActiveSliderMenuID, int nMenuElemenID) {
        if (Keyboard.colorPickerMode || Keyboard.commandsMode) {
            Keyboard.colorPickerMode = false;
            Keyboard.commandsMode = false;
        }

        updateKeyboard_Actions();
        if (Keyboard.numbers) {
            Keyboard.numbers = false;
            menuManager.getKeyboard().actionClose();
        }

        menuManager.setKeyboardActiveSliderMenuID(nActiveSliderMenuID);
        menuManager.setKeyboardActiveMenuElementID(nMenuElemenID);
        keyboardMessage = menuManager.getActiveMenu().get(menuManager.getKeyboardActiveSliderMenuID()).getMenuElement(menuManager.getKeyboardActiveMenuElementID()).getText();
        menuManager.getKeyboard().setVisible(true);
        Gdx.input.setOnscreenKeyboardVisible(true);
    }

}
