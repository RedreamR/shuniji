package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;

@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.Game_Render_Province")
public class MixinGame_Render_Province {

    @Overwrite
    protected static final void drawProvinces(SpriteBatch oSB) {
        CFG.game.updateProvincesInView();

        for (int i = 0; i < CFG.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; ++i) {
            CFG.game.getProvince(CFG.game.getWastelandProvinceInViewID(i)).drawWastelandProvince(oSB);
        }

        /* 判断是否处于初始人口和初始经济编辑模式 */
        boolean inInitPop = CFG.menuManager.getInCreateScenario_InitPopulation();
        boolean inInitEcon = CFG.menuManager.getInCreateScenario_InitEconomy();

        for (int i = 0; i < CFG.NUM_OF_PROVINCES_IN_VIEW; ++i) {
            int provinceID = CFG.game.getProvinceInViewID(i);
            if (CFG.game.getProvince(provinceID).getCivID() != 0) {
                if (inInitPop) {
                    /* 热力着色：根据文明倍率决定颜色深度 */
                    int civID = CFG.game.getProvince(provinceID).getCivID();
                    float mul = age.of.civilizations2.jakowski.lukasz.ShunijiScenarioData_InitPop.getMultiplier(civID);
                    if (mul < 1.0f) {
                        oSB.setColor(
                                CFG.getColorStep(CFG.COLOR_STARTINGMONEY_0, CFG.COLOR_STARTINGMONEY_MIN,
                                        (int) ((1.0f - mul) * 100.0f), 100, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL));
                    } else {
                        oSB.setColor(
                                CFG.getColorStep(CFG.COLOR_STARTINGMONEY_0, CFG.COLOR_STARTINGMONEY_MAX,
                                        (int) ((mul - 1.0f) * 100.0f), 400, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL));
                    }
                } else if (inInitEcon) {
                    /* 热力着色（初始经济）：跟初始人口类似，基础色为接近白色的底色，高倍率渐变为深橙色 */
                    int civID = CFG.game.getProvince(provinceID).getCivID();
                    float mul = age.of.civilizations2.jakowski.lukasz.ShunijiScenarioData_InitEcon.getMultiplier(civID);
                    if (mul < 1.0f) {
                        oSB.setColor(
                                CFG.getColorStep(
                                        new Color(1.0f, 0.95f, 0.9f, 1.0f), // 100% 偏橙的白色
                                        CFG.COLOR_STARTINGMONEY_MIN, // 低倍率时表现为警示的偏红色调
                                        (int) ((1.0f - mul) * 100.0f), 100, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL));
                    } else {
                        oSB.setColor(
                                CFG.getColorStep(
                                        new Color(1.0f, 0.95f, 0.9f, 1.0f), // 100% 偏橙的白色
                                        new Color(0.8f, 0.35f, 0.0f, 1.0f), // 高倍率时显示为深橙色以做区分
                                        (int) ((mul - 1.0f) * 100.0f), 400, CFG.PROVINCE_ALPHA_TECHNOLOGY_LEVEL));
                    }
                } else {
                    CFG.game.getProvince(provinceID).setProvinceColor(oSB);
                }
                CFG.game.getProvince(provinceID).drawLandProvince(oSB);
            }
        }

        // Draw occupied provinces in specific menus where it was missing in Shuniji
        if (CFG.menuManager.getInCreateNewGame() || CFG.menuManager.getInCreateScenario_Assign()) {
            Game_Render_Province.drawOccupiedProvinces(oSB);
        }
    }
}
