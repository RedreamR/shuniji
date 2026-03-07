package age.of.civilizations2.jakowski.lukasz;

import java.util.ArrayList;
import java.util.List;

/**
 * 事件效果：建造/拆除建筑。
 * 支持指定省份以及变化等级。
 */
public final class Event_Outcome_BuildBuilding extends Event_Outcome {
    private static final long serialVersionUID = 0L;

    /** 目标省份ID列表。 */
    private List<Integer> lProvinces = new ArrayList<>();

    /** 建筑类型，对应 0-堡垒, 1-瞭望塔, 2-港口, 3-农场, 4-车间, 5-图书馆, 6-军械库, 7-补给营地 (参照UI顺序) */
    private int iBuildingType = 0;

    /** 变动等级：正数为增加，负数为减少，0为直接升至满级 */
    private int iLevel = 1;

    public int getBuildingType() {
        return iBuildingType;
    }

    public void setBuildingType(int iBuildingType) {
        this.iBuildingType = iBuildingType;
    }

    public int getLevel() {
        return iLevel;
    }

    public void setLevel(int iLevel) {
        this.iLevel = iLevel;
    }

    @Override
    protected List<Integer> getProvinces() {
        return this.lProvinces;
    }

    @Override
    protected void setProvinces(List<Integer> nProvinces) {
        this.lProvinces.clear();
        for (int i = 0; i < nProvinces.size(); ++i) {
            this.lProvinces.add(nProvinces.get(i));
        }
    }

    /**
     * 点击事件面板上的该效果条目时，告诉UI要渲染哪个菜单类
     */
    @Override
    protected void editViewID() {
        // UI层面上指定下一步的选区枚举
        CFG.eventsManager.eSelectCivAction = Event_SelectCivAction.OUT_SELECTPROVINCES_BUILDBUILDING;
        X.setMyView(Menu_CreateScenario_Events_Out_BuildBuilding.class);
    }

    @Override
    protected String getConditionText() {
        // 提取翻译文本，展示目前设定的建筑类型
        String typeName = getBuildingTypeName(iBuildingType);
        String levelStr = (iLevel > 0) ? "+" + iLevel : (iLevel < 0 ? String.valueOf(iLevel) : "Max");
        try {
            return CFG.langManager.get("BuildBuilding") + ": " + typeName + " (" + levelStr + ")";
        } catch (Exception e) {
            return "BuildBuilding: " + typeName + " (" + levelStr + ")";
        }
    }

    @Override
    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        List<MenuElement_Hover_v2_Element2> tElements = new ArrayList<>();
        List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList<>();

        try {
            String typeName = getBuildingTypeName(iBuildingType);
            String levelStr = (iLevel > 0) ? "+" + iLevel : (iLevel < 0 ? String.valueOf(iLevel) : "Max");

            tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                    CFG.langManager.get("BuildBuilding") + ": ", CFG.COLOR_TEXT_NUM_OF_PROVINCES));
            tData.add(new MenuElement_Hover_v2_Element_Type_Text(
                    typeName + " (" + levelStr + ")", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));

            tElements.add(new MenuElement_Hover_v2_Element2(tData));
        } catch (Exception e) {
        }
        return tElements;
    }

    /**
     * 事件最终发作时的真实代码逻辑
     */
    @Override
    protected void outcomeAction() {
        for (int i = 0; i < lProvinces.size(); i++) {
            int currentProvinceID = lProvinces.get(i);
            if (currentProvinceID >= 0 && currentProvinceID < CFG.game.getProvincesSize()) {
                Province p = CFG.game.getProvince(currentProvinceID);
                // 海洋省份通常不能造建筑，例外处理
                if (p.getSeaProvince())
                    continue;

                int civID = p.getCivID();
                if (civID < 0)
                    continue;

                // 根据类型调整等级
                // 0-堡垒, 1-瞭望塔, 2-港口, 3-农场, 4-车间, 5-图书馆, 6-军械库, 7-补给营地
                switch (iBuildingType) {
                    case 0:
                        modifyBuildingLevel(p, 0);
                        break;
                    case 1:
                        modifyBuildingLevel(p, 1);
                        break;
                    case 2:
                        modifyBuildingLevel(p, 2);
                        break;
                    case 3:
                        modifyBuildingLevel(p, 3);
                        break;
                    case 4:
                        modifyBuildingLevel(p, 4);
                        break;
                    case 5:
                        modifyBuildingLevel(p, 5);
                        break;
                    case 6:
                        modifyBuildingLevel(p, 6);
                        break;
                    case 7:
                        modifyBuildingLevel(p, 7);
                        break;
                }
            }
        }
    }

    /**
     * 通用的建筑升级抽象方法，依赖 BuildingsManager 或 province setLevelOf
     * 
     * @param p    目标省份
     * @param type 类型标识
     */
    private void modifyBuildingLevel(Province p, int type) {
        int currentLevel = 0;
        int maxLevel = 0;

        switch (type) {
            case 0:
                currentLevel = p.getLevelOfFort();
                maxLevel = BuildingsManager.getFort_MaxLevel();
                break;
            case 1:
                currentLevel = p.getLevelOfWatchTower();
                maxLevel = BuildingsManager.getTower_MaxLevel();
                break;
            case 2:
                currentLevel = p.getLevelOfPort();
                maxLevel = BuildingsManager.getPort_MaxLevel();
                break;
            case 3:
                currentLevel = p.getLevelOfFarm();
                maxLevel = BuildingsManager.getFarm_MaxLevel();
                break;
            case 4:
                currentLevel = p.getLevelOfWorkshop();
                maxLevel = BuildingsManager.getWorkshop_MaxLevel();
                break;
            case 5:
                currentLevel = p.getLevelOfLibrary();
                maxLevel = BuildingsManager.getLibrary_MaxLevel();
                break;
            case 6:
                currentLevel = p.getLevelOfArmoury();
                maxLevel = BuildingsManager.getArmoury_MaxLevel();
                break;
            case 7:
                currentLevel = p.getLevelOfSupply();
                maxLevel = BuildingsManager.getSupply_MaxLevel();
                break;
        }

        int targetLevel = currentLevel;
        if (iLevel == 0) {
            targetLevel = maxLevel;
        } else {
            targetLevel += iLevel;
        }

        // 边界约束
        if (targetLevel < 0)
            targetLevel = 0;
        if (targetLevel > maxLevel)
            targetLevel = maxLevel;

        // 如果没变化就跳过
        if (targetLevel == currentLevel)
            return;

        switch (type) {
            case 0:
                p.setLevelOfFort(targetLevel);
                break;
            case 1:
                p.setLevelOfWatchTower(targetLevel);
                break;
            case 2:
                p.setLevelOfPort(targetLevel);
                break;
            case 3:
                p.setLevelOfFarm(targetLevel);
                break;
            case 4:
                p.setLevelOfWorkshop(targetLevel);
                break;
            case 5:
                p.setLevelOfLibrary(targetLevel);
                break;
            case 6:
                p.setLevelOfArmoury(targetLevel);
                break;
            case 7:
                p.setLevelOfSupply(targetLevel);
                break;
        }
    }

    private String getBuildingTypeName(int type) {
        try {
            switch (type) {
                case 0:
                    return CFG.langManager.get("Fort");
                case 1:
                    return CFG.langManager.get("WatchTower");
                case 2:
                    return CFG.langManager.get("Port");
                case 3:
                    return CFG.langManager.get("Farm");
                case 4:
                    return CFG.langManager.get("Workshop");
                case 5:
                    return CFG.langManager.get("Library");
                case 6:
                    return CFG.langManager.get("Armoury");
                case 7:
                    return CFG.langManager.get("SupplyCamp");
                default:
                    return "Unknown";
            }
        } catch (Exception e) {
            return "Building";
        }
    }
}
