package age.of.civilizations2.jakowski.lukasz;

import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;
import team.rainfall.finality.luminosity2.annotations.Shadow;

import java.util.List;

@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.Game_Calendar")
public class MixinGame_Calendar {

    @Shadow
    protected static int currentDay;
    @Shadow
    protected static int currentMonth;
    @Shadow
    protected static int currentYear;
    @Shadow
    protected static int CURRENT_AGEID;
    @Shadow
    protected static int TURN_ID;

    @Shadow
    private static List<Integer> forwardDays(List<Integer> tempDate, int nTurns) {
        return null;
    }

    @Shadow
    private static List<Integer> backwardsDays(List<Integer> tempDate, int nTurns) {
        return null;
    }

    /**
     * 覆盖获取月份名称的方法，修复原版游戏中 8 月和 9 月名称反转的 bug。
     *
     * @param nMonth 获取名称的月份（1-12）
     * @return 月份的本地化字符串
     */
    /**
     * 覆盖获取月份名称的方法，直接返回数字格式的月份（如 "1月"），确保中文日期显示的简洁性。
     *
     * @param nMonth 获取名称的月份（1-12）
     * @return 月份的中文名称
     */
    @Overwrite
    protected static final String getMonthName(int nMonth) {
        if (nMonth > 12)
            return "1" + CFG.langManager.get("Month");
        return nMonth + CFG.langManager.get("Month");
    }

    /**
     * 将日期格式修改为 年/月/日 (中文)
     */
    @Overwrite
    public static final String getCurrentDate() {
        return CFG.gameAges.getYear(currentYear) + getMonthName(currentMonth)
                + currentDay + CFG.langManager.get("Day");
    }

    /**
     * 修改特定回合的日期显示格式
     */
    @Overwrite
    public static final String getDate_ByTurnID(int nTurnID) {
        if (nTurnID == TURN_ID) {
            return getCurrentDate();
        } else if (nTurnID > TURN_ID) {
            java.util.List<Integer> tempDate = new java.util.ArrayList<>();
            tempDate.add(currentDay);
            tempDate.add(currentMonth);
            tempDate.add(currentYear);
            tempDate.add(CURRENT_AGEID);
            // 假设 forwardDays 是受保护的，Mixin 内部由于没有继承关系可能需要通过特殊方式调用，
            // 但在 Luminosity 框架中，通常可以直接调用 mixinClass 中的方法（如果可见性允许或通过反射）
            // 这里为了安全，我们直接使用原逻辑但修改返回格式
            tempDate = forwardDays(tempDate, nTurnID - TURN_ID);
            return CFG.gameAges.getYear(tempDate.get(2)) + getMonthName(tempDate.get(1)) + tempDate.get(0)
                    + CFG.langManager.get("Day");
        } else {
            java.util.List<Integer> tempDate = new java.util.ArrayList<>();
            tempDate.add(currentDay);
            tempDate.add(currentMonth);
            tempDate.add(currentYear);
            tempDate.add(CURRENT_AGEID);
            tempDate = backwardsDays(tempDate, TURN_ID - nTurnID);
            return CFG.gameAges.getYear(tempDate.get(2)) + getMonthName(tempDate.get(1)) + tempDate.get(0)
                    + CFG.langManager.get("Day");
        }
    }

    /**
     * 同步修改事件创建时的日期显示
     */
    @Overwrite
    protected static final String getCurrentDate_CreateEvent() {
        return CFG.gameAges.getYear(CFG.eventsManager.iCreateEvent_Year) +
                getMonthName(CFG.eventsManager.iCreateEvent_Month) +
                CFG.eventsManager.iCreateEvent_Day + CFG.langManager.get("Day");
    }

    /**
     * 同步修改简化版日期
     */
    @Overwrite
    protected static final String getCurrentDate_Simple() {
        return currentYear + "/" + currentMonth + "/" + currentDay;
    }

}
