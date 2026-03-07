package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;

import java.util.ArrayList;

public class rfStrategy {
    public static rfStrategyConfigData configInstance = new rfStrategyConfigData();

    public static final int getMoveUnitsFromProvinceSize(MoveUnits_TurnData turndata) {
        int i;
        boolean isExists;
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (i = 0; i < turndata.getMoveUnitsSize(); i++) {
            isExists = false;
            for (Integer integer : arrayList) {
                if (integer.equals(i)) {
                    isExists = true;
                    break;
                }
            }
            if (!isExists)
                arrayList.add(i);
        }
        Gdx.app.log("AoC", "rfStrategy MUFPS " + arrayList.size());
        return arrayList.size();
    }

    public static int limitToTheMaxWFW(MoveUnits_TurnData turndata, int armyNum) {
        int i = getWarFieldWidth(turndata);

        int i2 = Math.min(i, armyNum);
        Gdx.app.log("AoC", "rfStrategy limitToTheMaxWFW " + i + ":" + i2);
        return i2;

    }

    protected static int getWarFieldWidth(MoveUnits_TurnData turndata) {
        int result = 0;
        Gdx.app.log("AoC", "rfSeele try to add WFW2;WFW2 " + result);
        int moveUnitsFromProvinceSize = getMoveUnitsFromProvinceSize(turndata);
        int tempWFW = (int) ((configInstance.baseWarFieldWidth + (moveUnitsFromProvinceSize > 1
                ? configInstance.addWarFieldWidthEachProvince * (moveUnitsFromProvinceSize - 1)
                : 0))
                / (1.0f + CFG.terrainTypesManager.getMovementCost(
                        CFG.game.getProvince(turndata.getMoveUnits(0).getToProvinceID()).getTerrainTypeID())));
        return tempWFW + result;
    }

    public static void retreat(int civID, int provinceID, int armyNum) {
        if (!configInstance.isUFStyleRetreat) {
            retreatOld(civID, provinceID, armyNum);
            return;
        }
        Civilization civ = CFG.game.getCiv(civID);
        Province province = CFG.game.getProvince(provinceID);
        ArrayList<Province> provinces = new ArrayList<>();
        ArrayList<Province> ownProvinces = new ArrayList<>();
        Gdx.app.log("AoC", "rfStrategy retreat1 name " + province.getName() + " id " + province.getProvinceID()
                + " size " + province.getNeighboringProvincesSize());
        for (int i = 1; i < province.getNeighboringProvincesSize(); i++) {
            int i2 = i - 1;
            Province province_n = CFG.game.getProvince(province.getNeighboringProvinces(i2));
            Gdx.app.log("AoC", "rfStrategy retreat name " + province_n.getName() + " id " + province_n.getProvinceID());
            if (province_n.getSeaProvince()) {
                continue;
            }
            if (province_n.getCivID() == civ.getCivID()) {
                ownProvinces.add(province_n);
                Gdx.app.log("AoC", "rfStrategy found OWN retreat province name" + province_n.getName() + " id "
                        + province_n.getProvinceID());
            }
            if (province_n.getCivID() == civ.getCivID() || CFG.game.getCivsAreAllied(civID, province_n.getCivID())
                    || (configInstance.allowsVassalRetreatToSuzerain
                            && CFG.game.getCiv(civID).getPuppetOfCivID() == province_n.getCivID())
                    || CFG.game.getCiv(province_n.getCivID()).getPuppetOfCivID() == civID
                    || CFG.game.getMilitaryAccess(province_n.getCivID(), civ.getCivID()) > 0) {
                // province_n.updateArmy(civ.getCivID(),province_n.getArmyCivID(civ.getCivID())+armyNum);
                provinces.add(province_n);
                Gdx.app.log("AoC", "rfStrategy found retreat province name " + province_n.getName() + " id "
                        + province_n.getProvinceID());
            }

        }
        if (!ownProvinces.isEmpty()) {
            Gdx.app.log("AoC", "rfStrategy try to retreat LIST_SIZE " + provinces.size());
            for (Province province1 : ownProvinces) {
                Gdx.app.log("AoC", "rfStrategy retreat target is " + province1.getName() + ":"
                        + province1.getProvinceID() + " armyNum " + armyNum / provinces.size());
                province1.updateArmy(civ.getCivID(),
                        province1.getArmyCivID(civ.getCivID()) + (armyNum / provinces.size()));
            }
            return;
        }
        if (!provinces.isEmpty()) {
            Gdx.app.log("AoC", "rfStrategy try to retreat LIST_SIZE " + provinces.size());
            for (Province province1 : provinces) {
                Gdx.app.log("AoC", "rfStrategy retreat target is " + province1.getName() + ":"
                        + province1.getProvinceID() + " armyNum " + armyNum / provinces.size());
                province1.updateArmy(civ.getCivID(),
                        province1.getArmyCivID(civ.getCivID()) + (armyNum / provinces.size()));
            }
            return;
        }
        Gdx.app.log("AoC", "rfStrategy NOWHERE to retreat,all soldiers dead!");
    }

    public static void retreatOld(int civID, int provinceID, int armyNum) {
        Civilization civ = CFG.game.getCiv(civID);
        Province province = CFG.game.getProvince(provinceID);
        Gdx.app.log("AoC", "rfStrategy retreat1 name " + province.getName() + " id " + province.getProvinceID()
                + " size " + province.getNeighboringProvincesSize());
        for (int i = 1; i < province.getNeighboringProvincesSize(); i++) {
            int i2 = i - 1;
            Province province_n = CFG.game.getProvince(province.getNeighboringProvinces(i2));
            Gdx.app.log("AoC", "rfStrategy retreat name " + province_n.getName() + " id " + province_n.getProvinceID());
            if (province_n.getSeaProvince()) {
                continue;
            }
            if (province_n.getCivID() == civ.getCivID() || CFG.game.getCivsAreAllied(civID, province_n.getCivID())
                    || (configInstance.allowsVassalRetreatToSuzerain
                            && CFG.game.getCiv(civID).getPuppetOfCivID() == province_n.getCivID())
                    || CFG.game.getCiv(province_n.getCivID()).getPuppetOfCivID() == civID
                    || CFG.game.getMilitaryAccess(province_n.getCivID(), civ.getCivID()) > 0) {
                province_n.updateArmy(civ.getCivID(), province_n.getArmyCivID(civ.getCivID()) + armyNum);
                Gdx.app.log("AoC",
                        "rfStrategy suc retreat name " + province_n.getName() + " id " + province_n.getProvinceID());
                return;
            }
        }
    }
}

@SuppressWarnings("unused")
// 配置文件化数据载体，通过 reload() 从 ShunijiConfig 读取热更新数值
class rfStrategyConfigData {
    public float forceDefendMul;
    public boolean isTacticsAddWarFieldWidth;
    public boolean isPatchPhantomArmy;
    public int addWarFieldWidthEachTactics;
    public float lossRate;
    public float lossRate_loser;
    public boolean isTechAddBonus;
    public boolean allowsVassalRetreatToSuzerain;
    public int baseWarFieldWidth;
    public int addWarFieldWidthEachProvince;
    public float techBonusLimit;
    public float techBonusMulBase;
    public boolean isUFStyleRetreat;

    public rfStrategyConfigData() {
        reload();
    }

    /**
     * 从控制中心同步配置值，允许游戏运行时热重载战斗策略
     */
    public void reload() {
        ShunijiConfig cfg = ShunijiConfig.getInstance();

        forceDefendMul = cfg.getRfForceDefendMul();
        isTacticsAddWarFieldWidth = cfg.getRfIsTacticsAddWarFieldWidth();
        isPatchPhantomArmy = cfg.getRfIsPatchPhantomArmy();
        addWarFieldWidthEachTactics = cfg.getRfAddWarFieldWidthEachTactics();
        lossRate = cfg.getRfLossRate();
        lossRate_loser = cfg.getRfLossRateLoser();
        isTechAddBonus = cfg.getRfIsTechAddBonus();
        allowsVassalRetreatToSuzerain = cfg.getRfAllowsVassalRetreatToSuzerain();
        baseWarFieldWidth = cfg.getRfBaseWarFieldWidth();
        addWarFieldWidthEachProvince = cfg.getRfAddWarFieldWidthEachProvince();
        techBonusLimit = cfg.getRfTechBonusLimit();
        techBonusMulBase = cfg.getRfTechBonusMulBase();
        isUFStyleRetreat = cfg.getRfIsUfStyleRetreat();
    }
}
