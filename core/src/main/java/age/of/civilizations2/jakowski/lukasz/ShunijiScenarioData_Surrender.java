package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

/**
 * Shuniji 扩展：投降阈值数据管理
 * 管理剧本级别的自动投降阈值（War Score Threshold）。
 * 
 * JSON 文件路径：map/<地图>/scenarios/<剧本TAG>/Shuniji_Surrender.json
 * JSON 格式示例：{"threshold": 80}
 */
public class ShunijiScenarioData_Surrender {

    private static final String FILE_NAME = "Shuniji_Surrender.json";

    /** 自动投降的战争分数阈值 (0-100, 0表示禁用) */
    public static int threshold = 0;

    public static void clear() {
        threshold = 0;
    }

    /**
     * 保存投降设置到 JSON 文件。
     */
    public static void save(String scenarioBasePath) {
        try {
            if (threshold <= 0) {
                FileHandle file = Gdx.files.local(scenarioBasePath + FILE_NAME);
                if (file.exists()) {
                    file.delete();
                }
                return;
            }

            String json = "{\"threshold\":" + threshold + "}";
            FileHandle file = Gdx.files.local(scenarioBasePath + FILE_NAME);
            file.writeString(json, false);
            Gdx.app.log("Shuniji", "Surrender 数据已保存: " + file.path());
        } catch (Exception e) {
            Gdx.app.log("Shuniji", "Surrender 保存失败: " + e.getMessage());
        }
    }

    /**
     * 从 JSON 文件加载投降设置。
     */
    public static void load(String scenarioBasePath) {
        threshold = 0;
        try {
            FileHandle file = Gdx.files.local(scenarioBasePath + FILE_NAME);
            if (!file.exists()) {
                file = Gdx.files.internal(scenarioBasePath + FILE_NAME);
            }
            if (!file.exists()) {
                return;
            }

            String json = file.readString().trim();
            if (json.contains("\"threshold\"")) {
                String valStr = json.split(":")[1].replace("}", "").trim();
                threshold = Integer.parseInt(valStr);
            }

            Gdx.app.log("Shuniji", "Surrender 数据已加载: 阈值 " + threshold);
        } catch (Exception e) {
            Gdx.app.log("Shuniji", "Surrender 加载失败: " + e.getMessage());
        }
    }

    public static String getEditorScenarioBasePath() {
        return "map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                + CFG.CREATE_SCENARIO_GAME_DATA_TAG + "/";
    }

    public static String getScenarioBasePath(String scenarioTag) {
        return "map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                + scenarioTag + "/";
    }
}
