package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.OrderedMap;

/**
 * Shuniji 引擎配置管理类。
 * 
 * <p>
 * 单例模式，游戏启动时通过 {@link #load()} 一次性加载配置。
 * 配置文件为 JSON 格式，位于 {@code game/ShunijiCFG.json}。
 * </p>
 * 
 * <p>
 * <b>扩展方式</b>：新增配置项只需：
 * </p>
 * <ol>
 * <li>在 {@link #registerDefaults()} 中添加
 * {@code defaults.put("key", defaultValue)}</li>
 * <li>添加对应的 getter 方法</li>
 * </ol>
 */
public class ShunijiConfig {

    // ==================== 常量 ====================

    /** 配置文件路径（相对于游戏根目录） */
    private static final String CONFIG_PATH = "game/ShunijiCFG.json";

    // ==================== 单例 ====================

    private static ShunijiConfig instance;

    /**
     * 获取全局唯一实例。
     *
     * @return ShunijiConfig 实例
     */
    public static ShunijiConfig getInstance() {
        if (instance == null) {
            instance = new ShunijiConfig();
        }
        return instance;
    }

    // ==================== 内部状态 ====================

    /** 存储所有配置值 */
    private OrderedMap<String, Object> config;

    /** 存储默认值 */
    private OrderedMap<String, Object> defaults;

    /** 是否已加载 */
    private boolean loaded = false;

    // ==================== 构造 ====================

    private ShunijiConfig() {
        this.config = new OrderedMap<String, Object>();
        this.defaults = new OrderedMap<String, Object>();
        registerDefaults();
    }

    // ==================== 默认值注册 ====================

    /**
     * 注册所有配置项的默认值。
     * 新增配置项时在此方法中添加即可。
     */
    private void registerDefaults() {
        // === 数值缩略显示 ===
        defaults.put("abbreviation_min_digits", 7); // 使用缩略显示的最小数字长度
        defaults.put("abbreviation_decimal_places", 1); // 缩略后的小数位数

        // === 界面 ===
        defaults.put("menu_left_align", false); // 主菜单是否靠左显示
        defaults.put("show_battle_results", true); // 是否显示战报 (ToggleBattles)

        // === 战争机制 ===
        defaults.put("split_wars_on_leave_alliance", true); // 退出联盟时是否拆分战争

        // === rfStrategy 战斗系统 ===
        defaults.put("rf_force_defend_mul", 2.0f);
        defaults.put("rf_is_tactics_add_war_field_width", false); // Rainfall Research的Tactics点数是否增加战宽
        defaults.put("rf_is_patch_phantom_army", true);
        defaults.put("rf_add_war_field_width_each_tactics", 0); // Tactics点数增加多少战宽
        defaults.put("rf_loss_rate", 0.7f); // 损失率
        defaults.put("rf_loss_rate_loser", 0.7f); // 败方的损失率
        defaults.put("rf_is_tech_add_bonus", true); // 是否启用科技对战斗的加成
        defaults.put("rf_allows_vassal_retreat_to_suzerain", true); // 是否允许附庸国军队撤离到宗主国领土
        defaults.put("rf_base_war_field_width", 1000); // 基础战宽
        defaults.put("rf_add_war_field_width_each_province", 100); // 每多一路进攻增加的战宽
        defaults.put("rf_tech_bonus_limit", 999.0f); // 限制科技对战斗的加成
        defaults.put("rf_tech_bonus_mul_base", 1.0f); // 科技对战斗加成的倍率
        defaults.put("rf_is_uf_style_retreat", false); // Ultraforge 风格的撤退方案

        // === 剧本与地图 ===
        defaults.put("occupation_population_occupier_percentage", 0.1f); // 占领状态下，占领国人口所占百分比比例（0.0 ~ 1.0）
        defaults.put("occupation_occupier_gets_core", false); // 占领状态下，占领国是否有核心

        // 占领区招募相关配置
        defaults.put("occupation_recruit_enabled", false);
        defaults.put("occupation_recruit_ratio", 0.05f); // 默认占领区招募上限为总人口 5%
        defaults.put("recruit_slider_default_ratio", 0.5f); // 默认招募/掠夺/动员等滑条初始比例 50%

        // === 自动化功能 ===
        defaults.put("auto_invest_money_ratio", 0.5f); // 自动投资时使用当前资金的比例 (0.0 ~ 1.0)

        // === 顶部信息栏 ===
        defaults.put("show_manpower", true); // 是否在顶部信息栏显示人力

        // === 性能与渲染 ===
        defaults.put("incremental_font_on_pc", false); // 是否在 PC 端强制开启字体增量加载（手机端默认开启）
    }

    // ==================== 加载与保存 ====================

    /**
     * 从 JSON 配置文件加载配置。
     * 如果是PC设备则读取local，如果是移动端设备则直接读取安装包assets内。
     * 本配置类仅用于读取，不包含回写逻辑。
     */
    public void load() {
        if (loaded) {
            return;
        }

        try {
            FileHandle file;
            if (CFG.isDesktop()) {
                file = Gdx.files.local(CONFIG_PATH);
            } else {
                file = Gdx.files.internal(CONFIG_PATH);
            }

            String jsonText = null;

            if (file.exists()) {
                jsonText = file.readString("UTF-8");
            }

            if (jsonText != null) {
                Json json = new Json();
                // 宽松模式，允许不标准的 JSON
                json.setIgnoreUnknownFields(true);
                OrderedMap<String, Object> fileConfig = json.fromJson(OrderedMap.class, jsonText);

                if (fileConfig != null) {
                    config = fileConfig;
                }
            }
        } catch (Exception e) {
            // 读取失败，使用全部默认值
            System.out.println("[ShunijiConfig] 配置加载失败，使用默认值: " + e.getMessage());
            e.printStackTrace();
        }

        // 无论读取成功与否，补全因缺少字段而未初始化的配置项为默认值
        for (OrderedMap.Entry<String, Object> entry : defaults) {
            if (!config.containsKey(entry.key)) {
                config.put(entry.key, entry.value);
            }
        }

        loaded = true;
        System.out.println("[ShunijiConfig] 配置加载完成: " + CONFIG_PATH);
    }

    // 删除 save() 回写功能

    /**
     * 重新加载配置文件（强制刷新）。
     */
    public void reload() {
        loaded = false;
        config.clear();
        load();
    }

    // ==================== 通用 getter ====================

    /**
     * 获取 int 类型配置值。
     *
     * @param key 配置键
     * @return 配置值，不存在时返回默认值
     */
    public int getInt(String key) {
        Object value = config.get(key);
        if (value == null) {
            Object def = defaults.get(key);
            return def instanceof Number ? ((Number) def).intValue() : 0;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        // 尝试解析字符串
        try {
            return Integer.parseInt(value.toString());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * 获取 float 类型配置值。
     *
     * @param key 配置键
     * @return 配置值，不存在时返回默认值
     */
    public float getFloat(String key) {
        Object value = config.get(key);
        if (value == null) {
            Object def = defaults.get(key);
            return def instanceof Number ? ((Number) def).floatValue() : 0f;
        }
        if (value instanceof Number) {
            return ((Number) value).floatValue();
        }
        // 尝试解析字符串
        try {
            return Float.parseFloat(value.toString());
        } catch (NumberFormatException e) {
            return 0f;
        }
    }

    /**
     * 获取 boolean 类型配置值。
     *
     * @param key 配置键
     * @return 配置值，不存在时返回默认值
     */
    public boolean getBoolean(String key) {
        Object value = config.get(key);
        if (value == null) {
            Object def = defaults.get(key);
            return def instanceof Boolean && (Boolean) def;
        }
        if (value instanceof Boolean) {
            return (Boolean) value;
        }
        return Boolean.parseBoolean(value.toString());
    }

    /**
     * 获取 String 类型配置值。
     *
     * @param key 配置键
     * @return 配置值，不存在时返回默认值
     */
    public String getString(String key) {
        Object value = config.get(key);
        if (value == null) {
            Object def = defaults.get(key);
            return def != null ? def.toString() : "";
        }
        return value.toString();
    }

    /**
     * 设置配置值（运行时修改）。
     *
     * @param key   配置键
     * @param value 配置值
     */
    public void set(String key, Object value) {
        config.put(key, value);
    }

    // ==================== 便捷 getter ====================

    /**
     * 获取使用缩略显示的最小数字长度。
     *
     * @return 最小位数（默认 7）
     */
    public int getAbbreviationMinDigits() {
        return getInt("abbreviation_min_digits");
    }

    /**
     * 获取缩略后的小数位数。
     *
     * @return 小数位数（默认 1）
     */
    public int getAbbreviationDecimalPlaces() {
        return getInt("abbreviation_decimal_places");
    }

    /**
     * 获取退出联盟时是否拆分战争。
     *
     * @return true=启用拆分，false=禁用拆分（默认 true）
     */
    public boolean getSplitWarsOnLeaveAlliance() {
        return getBoolean("split_wars_on_leave_alliance");
    }

    /**
     * 获取主菜单是否靠左显示。
     *
     * @return true=靠左显示，false=居中显示（默认 false）
     */
    public boolean getMenuLeftAlign() {
        return getBoolean("menu_left_align");
    }

    /**
     * 获取是否显示战报 (ToggleBattles)。
     *
     * @return true=显示战报，false=跳过战报（默认 true）
     */
    public boolean getShowBattleResults() {
        return getBoolean("show_battle_results");
    }

    /**
     * 设置是否显示战报（仅修改内存配置）。
     *
     * @param show 是否显示
     */
    public void setShowBattleResults(boolean show) {
        config.put("show_battle_results", show);
    }

    /**
     * 切换是否显示战报状态并显示提示 (ToggleBattles)。
     */
    public void updateShowBattles() {
        boolean show = !getShowBattleResults();
        setShowBattleResults(show);
        CFG.toast.setInView(CFG.langManager.get("ShowBattles") + ": " + (show ? "On" : "Off"));
    }

    // ==================== rfStrategy 便捷 getter ====================

    public float getRfForceDefendMul() {
        return getFloat("rf_force_defend_mul");
    }

    public boolean getRfIsTacticsAddWarFieldWidth() {
        return getBoolean("rf_is_tactics_add_war_field_width");
    }

    public boolean getRfIsPatchPhantomArmy() {
        return getBoolean("rf_is_patch_phantom_army");
    }

    public int getRfAddWarFieldWidthEachTactics() {
        return getInt("rf_add_war_field_width_each_tactics");
    }

    public float getRfLossRate() {
        return getFloat("rf_loss_rate");
    }

    public float getRfLossRateLoser() {
        return getFloat("rf_loss_rate_loser");
    }

    public boolean getRfIsTechAddBonus() {
        return getBoolean("rf_is_tech_add_bonus");
    }

    public boolean getRfAllowsVassalRetreatToSuzerain() {
        return getBoolean("rf_allows_vassal_retreat_to_suzerain");
    }

    public int getRfBaseWarFieldWidth() {
        return getInt("rf_base_war_field_width");
    }

    public int getRfAddWarFieldWidthEachProvince() {
        return getInt("rf_add_war_field_width_each_province");
    }

    public float getRfTechBonusLimit() {
        return getFloat("rf_tech_bonus_limit");
    }

    public float getRfTechBonusMulBase() {
        return getFloat("rf_tech_bonus_mul_base");
    }

    public boolean getRfIsUfStyleRetreat() {
        return getBoolean("rf_is_uf_style_retreat");
    }

    // ==================== 剧本与地图 便捷 getter ====================

    /**
     * 获取占领状态下，占领国人口所占百分比比例。
     *
     * @return 占领国人口比例（0.0 ~ 1.0，默认 0.1f）
     */
    public float getOccupationPopulationOccupierPercentage() {
        return getFloat("occupation_population_occupier_percentage");
    }

    public boolean getOccupationRecruitEnabled() {
        return getBoolean("occupation_recruit_enabled");
    }

    public float getOccupationRecruitRatio() {
        return getFloat("occupation_recruit_ratio");
    }

    public float getRecruitSliderDefaultRatio() {
        return getFloat("recruit_slider_default_ratio");
    }

    /**
     * 获取占领状态下，占领国是否有核心。
     *
     * @return true=占领国拥有核心，false=占领国没有核心（默认 false）
     */
    public boolean getOccupationOccupierGetsCore() {
        return getBoolean("occupation_occupier_gets_core");
    }

    // ==================== 自动化功能 便捷 getter ====================

    /**
     * 获取自动投资时使用当前资金的比例。
     *
     * <p>
     * 例如：0.5 表示每次自动投资最多使用当前资金的 50%，
     * 从而保留一定的流动资金。
     * </p>
     *
     * @return 资金使用比例（0.0 ~ 1.0，默认 0.5）
     */
    public float getAutoInvestMoneyRatio() {
        float v = getFloat("auto_invest_money_ratio");
        // 钳制到合法范围
        return Math.max(0.01f, Math.min(1.0f, v));
    }

    /**
     * 获取是否在顶部信息栏显示人力。
     *
     * @return true=显示，false=隐藏（默认 true）
     */
    public boolean getShowManpower() {
        return getBoolean("show_manpower");
    }

    /**
     * 获取是否开启文字增量显示（打字机效果）。
     * 移动端默认开启，PC端根据配置项决定。
     *
     * @return true=开启，false=关闭
     */
    public boolean isIncrementalFontEnabled() {
        if (!CFG.isDesktop()) {
            return true; // 手机端始终开启
        }
        return getBoolean("incremental_font_on_pc");
    }
}
