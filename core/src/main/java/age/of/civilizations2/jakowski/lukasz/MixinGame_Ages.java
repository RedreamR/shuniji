package age.of.civilizations2.jakowski.lukasz;

import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;
import team.rainfall.finality.luminosity2.annotations.Shadow;

@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.Game_Ages")
public class MixinGame_Ages {

    @Shadow
    protected final String getBC() {
        return null;
    }

    /**
     * 将年份修改为中文显示格式
     * 
     * @param nYear 年份
     * @return 格式化后的字符串
     */
    @Overwrite
    protected final String getYear(int nYear) {
        return nYear < 0 ? CFG.langManager.get("BeforeChrist") + (-nYear) + CFG.langManager.get("Year")
                : nYear + CFG.langManager.get("Year");
    }

}
