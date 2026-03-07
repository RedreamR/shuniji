package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import team.rainfall.finality.luminosity2.CallbackInfo;
import team.rainfall.finality.luminosity2.annotations.Inject;
import team.rainfall.finality.luminosity2.annotations.Mixin;

@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.AoCGame")
public class MixinAoCGame {
    @Inject(methodName = "create")
    public void create2(CallbackInfo ci) {
        FreeTypeFontGenerator.setMaxTextureSize(8192);
        // 加载 Shuniji 引擎配置
        System.out.println("[Shuniji] 引擎初始化...");
        ShunijiConfig.getInstance().load();
        // 应用界面配置
        MixinCFG.menuLeftAlign = ShunijiConfig.getInstance().getMenuLeftAlign();
    }
}
