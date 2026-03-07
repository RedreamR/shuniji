/*
 * Shuniji 扩展：初始人口乘算比例数据管理
 * 管理各文明的初始人口乘算比例，提供获取、设置、JSON 持久化接口。
 * 数据以 Map<Integer, Float> 形式存储（CivID -> Multiplier）。
 *
 * JSON 文件路径：map/<地图>/scenarios/<剧本TAG>/Shuniji_InitPop.json
 * JSON 格式示例：{"1": 1.5, "3": 0.8, "7": 2.0}
 */
package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import java.util.HashMap;
import java.util.Map;

/**
 * 初始人口乘算比例的数据管理器（静态单例模式）。
 * <p>
 * 使用方式：
 * <ul>
 * <li>{@link #setMultiplier(int, float)} - 设定指定文明的乘算比例</li>
 * <li>{@link #getMultiplier(int)} - 获取指定文明的乘算比例（默认1.0f）</li>
 * <li>{@link #save(String)} - 保存到 JSON 文件</li>
 * <li>{@link #load(String)} - 从 JSON 文件加载</li>
 * <li>{@link #clear()} - 清空所有数据</li>
 * </ul>
 */
public class ShunijiScenarioData_InitPop {

    /** JSON 文件名常量 */
    private static final String FILE_NAME = "Shuniji_InitPop.json";

    /** 存储文明ID到人口乘算比例的映射 */
    private static final Map<Integer, Float> civInitPopMap = new HashMap<>();

    /**
     * 设定指定文明的初始人口乘算比例。
     *
     * @param civID      文明 ID
     * @param multiplier 乘算比例（1.0f 表示原始值，2.0f 表示翻倍）
     */
    public static void setMultiplier(int civID, float multiplier) {
        civInitPopMap.put(civID, multiplier);
    }

    /**
     * 获取指定文明的初始人口乘算比例。
     * 如果未设置过，默认返回 1.0f（即原始人口不变）。
     *
     * @param civID 文明 ID
     * @return 乘算比例
     */
    public static float getMultiplier(int civID) {
        Float val = civInitPopMap.get(civID);
        return val != null ? val : 1.0f;
    }

    /**
     * 获取当前所有文明的初始人口乘算设置。
     *
     * @return 映射快照
     */
    public static Map<Integer, Float> getAllMultipliers() {
        return new HashMap<>(civInitPopMap);
    }

    /**
     * 从外部数据来源加载所有设置。
     */
    public static void loadFrom(Map<Integer, Float> data) {
        civInitPopMap.clear();
        if (data != null) {
            civInitPopMap.putAll(data);
        }
    }

    /**
     * 清空所有数据。在切换剧本或创建新剧本时应调用。
     */
    public static void clear() {
        civInitPopMap.clear();
    }

    /**
     * 检查是否有任何文明设置了初始人口乘算比例。
     */
    public static boolean hasAnySettings() {
        return !civInitPopMap.isEmpty();
    }

    /**
     * 保存初始人口数据到 JSON 文件。
     * 路径格式：map/<地图>/scenarios/<TAG>/Shuniji_InitPop.json
     *
     * @param scenarioBasePath 剧本基路径，例如 "map/Earth/scenarios/1234567/"
     */
    public static void save(String scenarioBasePath) {
        try {
            if (civInitPopMap.isEmpty()) {
                /* 没有数据时删除文件（如果存在） */
                FileHandle file = Gdx.files.local(scenarioBasePath + FILE_NAME);
                if (file.exists()) {
                    file.delete();
                }
                return;
            }

            /* 手动构建 JSON 字符串（避免引入额外依赖） */
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            boolean first = true;
            for (Map.Entry<Integer, Float> entry : civInitPopMap.entrySet()) {
                if (!first)
                    sb.append(",");
                sb.append("\"").append(entry.getKey()).append("\":");
                sb.append(entry.getValue());
                first = false;
            }
            sb.append("}");

            FileHandle file = Gdx.files.local(scenarioBasePath + FILE_NAME);
            file.writeString(sb.toString(), false);
            Gdx.app.log("Shuniji", "InitPop 数据已保存: " + file.path());
        } catch (Exception e) {
            Gdx.app.log("Shuniji", "InitPop 保存失败: " + e.getMessage());
        }
    }

    /**
     * 从 JSON 文件加载初始人口数据。
     *
     * @param scenarioBasePath 剧本基路径
     */
    public static void load(String scenarioBasePath) {
        civInitPopMap.clear();
        try {
            FileHandle file = Gdx.files.local(scenarioBasePath + FILE_NAME);
            if (!file.exists()) {
                /* 尝试从内部存储读取（用于内置剧本） */
                file = Gdx.files.internal(scenarioBasePath + FILE_NAME);
            }
            if (!file.exists()) {
                return;
            }

            String json = file.readString().trim();
            if (json.length() < 3)
                return; /* 空 JSON 或无效 */

            /* 手动解析简单 JSON（格式: {"1":1.5,"3":0.8}） */
            json = json.substring(1, json.length() - 1); /* 去掉 { } */
            if (json.isEmpty())
                return;

            String[] pairs = json.split(",");
            for (String pair : pairs) {
                String[] kv = pair.split(":");
                if (kv.length == 2) {
                    String key = kv[0].trim().replace("\"", "");
                    String value = kv[1].trim();
                    try {
                        int civID = Integer.parseInt(key);
                        float multiplier = Float.parseFloat(value);
                        civInitPopMap.put(civID, multiplier);
                    } catch (NumberFormatException e) {
                        /* 跳过无效条目 */
                    }
                }
            }

            Gdx.app.log("Shuniji", "InitPop 数据已加载: " + civInitPopMap.size() + " 条记录");
        } catch (Exception e) {
            Gdx.app.log("Shuniji", "InitPop 加载失败: " + e.getMessage());
        }
    }

    /**
     * 构建当前编辑中剧本的基路径。
     * 使用 CFG.CREATE_SCENARIO_GAME_DATA_TAG（编辑器模式）。
     *
     * @return 基路径字符串，如 "map/Earth/scenarios/1234567/"
     */
    public static String getEditorScenarioBasePath() {
        return "map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/";
    }

    /**
     * 构建指定剧本 TAG 的基路径。
     * 用于游戏加载时。
     *
     * @param scenarioTag 剧本标签
     * @return 基路径字符串
     */
    public static String getScenarioBasePath(String scenarioTag) {
        return "map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                + scenarioTag + "/";
    }

    /**
     * 将乘算比例应用到游戏中所有省份的人口。
     * 遍历所有省份，根据省份所属文明的乘算比例调整人口。
     */
    public static void applyMultipliers() {
        if (civInitPopMap.isEmpty())
            return;

        try {
            for (int i = 0; i < CFG.game.getProvincesSize(); i++) {
                if (CFG.game.getProvince(i).getSeaProvince())
                    continue;
                if (CFG.game.getProvince(i).getWasteland() >= 0)
                    continue;

                int civID = CFG.game.getProvince(i).getCivID();
                if (civID <= 0)
                    continue;

                float multiplier = getMultiplier(civID);
                if (multiplier == 1.0f)
                    continue;

                /* 获取当前总人口 */
                int currentPop = CFG.game.getProvince(i).getPopulationData().getPopulation();
                int newPop = Math.max(1, (int) (currentPop * multiplier));

                /* 清除现有人口数据并重新设置 */
                CFG.game.getProvince(i).getPopulationData().clearData();
                CFG.game.getProvince(i).getPopulationData().setPopulationOfCivID(civID, newPop);
            }
            Gdx.app.log("Shuniji", "InitPop 乘算比例已应用");
        } catch (Exception e) {
            Gdx.app.log("Shuniji", "InitPop 应用失败: " + e.getMessage());
        }
    }
}
