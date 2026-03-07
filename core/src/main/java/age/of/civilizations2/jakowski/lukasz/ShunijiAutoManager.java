package age.of.civilizations2.jakowski.lukasz;

/**
 * 自动化功能全局状态管理器。
 * 存储四大自动化开关及建筑类型子开关，所有状态均为静态变量。
 */
public class ShunijiAutoManager {

    // ===== 四大自动化开关（默认全关）=====

    /** 自动同化：每回合为稳定度最低的省份排队同化 */
    public static boolean autoAssimilate = false;

    /** 自动节日：每回合为幸福度最低的省份举办节日 */
    public static boolean autoFestival = false;

    /** 自动建筑：每回合按 AI 评分逻辑自动建造勾选类型的建筑 */
    public static boolean autoBuilding = false;

    /** 自动投资：每回合按 AI 评分逻辑对最优省份进行经济投资 */
    public static boolean autoInvest = false;

    // ===== 建筑类型子开关（默认全开）=====

    /** 是否自动建造农场 */
    public static boolean buildFarm = true;

    /** 是否自动建造工坊 */
    public static boolean buildWorkshop = true;

    /** 是否自动建造军械库 */
    public static boolean buildArmoury = true;

    /** 是否自动建造图书馆 */
    public static boolean buildLibrary = true;

    /** 是否自动建造供给站 */
    public static boolean buildSupply = true;

    /** 是否自动建造瞭望塔 */
    public static boolean buildTower = true;

    /** 是否自动建造堡垒 */
    public static boolean buildFort = true;

    /** 是否自动建造港口 */
    public static boolean buildPort = true;
}
