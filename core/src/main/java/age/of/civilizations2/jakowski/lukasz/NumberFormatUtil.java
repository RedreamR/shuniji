package age.of.civilizations2.jakowski.lukasz;

/**
 * 独立的数值格式化工具类。
 * 由于 Menu 类不支持 Luminosity2 Mixin，无法调用 MixinCFG 中注入的方法。
 * 此类提供 long 类型格式化功能，供 Menu 类和 MixinCFG 直接编译调用。
 * 小数位数从 ShunijiConfig 配置读取。
 */
public class NumberFormatUtil {

    /**
     * 将 long 类型数值缩略显示。
     * 支持：直接显示 / K(千) / M(百万) / B(十亿) / T(万亿)
     * 小数位数由 ShunijiConfig.abbreviation_decimal_places 配置控制。
     *
     * @param nValue 需要缩略的数值
     * @return 缩略后的字符串，例如 "1.2K", "3.5M", "2.1B"
     */
    public static String getNumber_SHORT_LONG(long nValue) {
        if (nValue < 0) {
            return "-" + getNumber_SHORT_LONG(-nValue);
        }

        // 从配置读取小数位数（默认 1）
        int decimalPlaces = 1;
        try {
            decimalPlaces = ShunijiConfig.getInstance().getAbbreviationDecimalPlaces();
            if (decimalPlaces < 0)
                decimalPlaces = 0;
            if (decimalPlaces > 5)
                decimalPlaces = 5;
        } catch (Exception e) {
            // 配置未加载时使用默认值
        }

        if (nValue < 1000L) {
            return "" + nValue;
        } else if (nValue < 1_000_000L) {
            // 千 (K)
            return formatAbbreviated(nValue, 1000L, CFG.langManager.get("Value_Thousand"), decimalPlaces);
        } else if (nValue < 1_000_000_000L) {
            // 百万 (M)
            return formatAbbreviated(nValue, 1_000_000L, CFG.langManager.get("Value_Million"), decimalPlaces);
        } else if (nValue < 1_000_000_000_000L) {
            // 十亿 (B)
            return formatAbbreviated(nValue, 1_000_000_000L, "B", decimalPlaces);
        } else {
            // 万亿 (T)
            return formatAbbreviated(nValue, 1_000_000_000_000L, "T", decimalPlaces);
        }
    }

    /**
     * 通用缩略格式化方法。
     *
     * @param nValue        原始数值
     * @param divisor       除数（如 1000, 1000000）
     * @param suffix        后缀（如 "K", "M"）
     * @param decimalPlaces 小数位数
     * @return 格式化后的字符串
     */
    private static String formatAbbreviated(long nValue, long divisor, String suffix, int decimalPlaces) {
        if (decimalPlaces <= 0) {
            // 不要小数
            return "" + nValue / divisor + suffix;
        }

        double dValue = (double) nValue / (double) divisor;
        // 计算乘数：decimalPlaces=1 -> 10, decimalPlaces=2 -> 100, ...
        long multiplier = 1;
        for (int i = 0; i < decimalPlaces; i++) {
            multiplier *= 10;
        }

        long rounded = (long) (dValue * multiplier);
        long intPart = rounded / multiplier;
        long fracPart = rounded % multiplier;

        if (fracPart == 0) {
            // 小数部分全为0，不显示小数
            return "" + intPart + suffix;
        }

        // 补足前导零并去除尾部零
        String fracStr = String.valueOf(fracPart);
        while (fracStr.length() < decimalPlaces) {
            fracStr = "0" + fracStr;
        }
        // 去除尾部零
        while (fracStr.endsWith("0")) {
            fracStr = fracStr.substring(0, fracStr.length() - 1);
        }

        return "" + intPart + "." + fracStr + suffix;
    }

    /**
     * 将 long 类型数值以空格分隔千位显示。
     * 例如：1234567890 -> "1 234 567 890"
     *
     * @param nValue 需要格式化的数值
     * @return 千位分隔后的字符串
     */
    public static String getNumberWithSpaces_LONG(long nValue) {
        String sValue = "" + Math.abs(nValue);
        String nOut = "";

        for (int i = sValue.length(); i > 0; i -= 3) {
            nOut = " " + sValue.substring(i - 3 > 0 ? i - 3 : 0, i) + nOut;
        }

        nOut = nOut.charAt(0) == ' ' ? nOut.substring(1, nOut.length()) : nOut;
        return nValue < 0 ? "-" + nOut : nOut;
    }
}
