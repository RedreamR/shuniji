package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import team.rainfall.finality.luminosity2.CallbackInfo;
import team.rainfall.finality.luminosity2.annotations.Inject;
import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;
import team.rainfall.finality.luminosity2.annotations.Shadow;

import java.util.ArrayList;
import java.util.List;

/**
 * 修复"决议接受"(DecisionTaken)条件在存档加载后丢失的问题。
 *
 * 原因分析：
 * Civilization 类的构造函数 Civilization(Save_Civ_GameData, int) 在加载存档时，
 * 先将 civGameData 赋值为存档数据，但随后又调用了：
 * this.civGameData.lEvents_DecisionsTaken.clear();
 * this.civGameData.lEvents_DecisionsTaken = new ArrayList<>();
 * 导致已接受的决议记录全部丢失。
 *
 * 修复策略：
 * 1. 使用 @Overwrite 覆盖无参版本 updateCivilizationIdeology()，
 * 在执行原始逻辑之前备份 lEvents_DecisionsTaken。
 * （不能使用 @Inject，因为存在 updateCivilizationIdeology(String,int,int,int) 重载，
 * Luminosity 按方法名匹配会命中有参版本导致 VerifyError。）
 * 2. 使用 @Inject 在 loadFlag() 方法头部注入恢复逻辑。
 */
@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.Civilization")
public class MixinCivilization {

    /**
     * 临时备份：存储当前文明的已接受决议列表
     */
    private static List<String> backupDecisionsTaken = null;

    /**
     * 引用目标类的 civGameData 字段
     */
    @Shadow
    protected Save_Civ_GameData civGameData;

    /**
     * 覆盖无参版本的 updateCivilizationIdeology()。
     * 此方法在构造函数中 lEvents_DecisionsTaken 被清空之前调用，
     * 因此我们在执行原始逻辑之前先备份数据。
     *
     * 注意：不能使用 @Inject，因为 Luminosity 按方法名匹配会命中
     * updateCivilizationIdeology(String,int,int,int) 有参重载，导致 VerifyError。
     */
    @Overwrite
    protected final void updateCivilizationIdeology() {
        // 备份逻辑
        try {
            if (this.civGameData != null
                    && this.civGameData.lEvents_DecisionsTaken != null
                    && !this.civGameData.lEvents_DecisionsTaken.isEmpty()) {
                backupDecisionsTaken = new ArrayList<>(this.civGameData.lEvents_DecisionsTaken);
                Gdx.app.log("AoC-Fix", "备份决议记录，数量: " + backupDecisionsTaken.size());
            } else {
                backupDecisionsTaken = null;
            }
        } catch (Exception e) {
            backupDecisionsTaken = null;
        }

        // 原始逻辑
        this.setIdeologyID(CFG.ideologiesManager.getIdeologyID(this.getCivTag()));
    }

    /**
     * 引用目标类的 setIdeologyID 方法
     */
    @Shadow
    protected final void setIdeologyID(int iIdeologyID) {
    }

    /**
     * 引用目标类的 getCivTag 方法
     */
    @Shadow
    protected final String getCivTag() {
        return "";
    }

    /**
     * 在 loadFlag() 方法头部注入。
     * 此方法在构造函数中 lEvents_DecisionsTaken 被清空之后调用，
     * 因此我们在此处恢复数据。
     */
    @Inject(methodName = "loadFlag")
    protected final void onLoadFlag(CallbackInfo ci) {
        try {
            if (backupDecisionsTaken != null && !backupDecisionsTaken.isEmpty()) {
                this.civGameData.lEvents_DecisionsTaken.addAll(backupDecisionsTaken);
                Gdx.app.log("AoC-Fix", "恢复决议记录，数量: " + backupDecisionsTaken.size());
                backupDecisionsTaken = null;
            }
        } catch (Exception e) {
            Gdx.app.log("AoC-Fix", "恢复决议记录时发生异常: " + e.getMessage());
            backupDecisionsTaken = null;
        }
    }

    // ========== 数据类型扩展: int → long ==========

    /**
     * 引用目标类的省份数量字段
     */
    @Shadow
    private int iNumOfProvinces;

    /**
     * 引用目标类的 getProvinceID 方法
     */
    @Shadow
    protected final int getProvinceID(int i) {
        return 0;
    }

    /**
     * 覆盖 countPopulation()：使用 long 累加器防止国家总人口溢出。
     * 原方法使用 int 累加，超过 21.4 亿后会溢出为负数。
     */
    @Overwrite
    protected final long countPopulation() {
        long nPopulation = 0L;

        for (int i = 0; i < this.iNumOfProvinces; ++i) {
            nPopulation += (long) CFG.game.getProvince(this.getProvinceID(i)).getPopulationData().getPopulation();
        }

        return nPopulation;
    }

    /**
     * 覆盖 countPopulation_WithoutOccupied()：使用 long 累加器防止溢出。
     * 仅统计未被占领省份的人口。
     */
    @Overwrite
    protected final long countPopulation_WithoutOccupied() {
        long nPopulation = 0L;

        for (int i = 0; i < this.iNumOfProvinces; ++i) {
            if (!CFG.game.getProvince(this.getProvinceID(i)).isOccupied()) {
                nPopulation += (long) CFG.game.getProvince(this.getProvinceID(i)).getPopulationData().getPopulation();
            }
        }

        return nPopulation;
    }

    /**
     * 覆盖 countEconomy()：使用 long 累加器防止国家总经济溢出。
     * 原方法使用 int 累加，超过 21.4 亿后会溢出为负数。
     */
    @Overwrite
    protected final long countEconomy() {
        long nEconomy = 0L;

        for (int i = 0; i < this.iNumOfProvinces; ++i) {
            nEconomy += (long) CFG.game.getProvince(this.getProvinceID(i)).getEconomy();
        }

        return nEconomy;
    }

    /**
     * 覆盖 countEconomy_WithoutOccupied()：使用 long 累加器防止溢出。
     * 仅统计未被占领省份的经济。
     */
    @Overwrite
    protected final long countEconomy_WithoutOccupied() {
        long nEconomy = 0L;

        for (int i = 0; i < this.iNumOfProvinces; ++i) {
            if (!CFG.game.getProvince(this.getProvinceID(i)).isOccupied()) {
                nEconomy += (long) CFG.game.getProvince(this.getProvinceID(i)).getEconomy();
            }
        }

        return nEconomy;
    }

    // ===================================
    // 占领区招募：绕过原版"必须是真实主人"的检查
    // ===================================

    /**
     * Shadow：引用原版需要调用的辅助方法
     */
    @Shadow
    protected final int getCivID() {
        return 0;
    }

    @Shadow
    protected final int getMovePoints() {
        return 0;
    }

    @Shadow
    protected final void setMovePoints(int v) {
    }

    @Shadow
    protected final long getMoney() {
        return 0L;
    }

    @Shadow
    protected final void setMoney(long v) {
    }

    @Shadow
    protected final int isRecruitingArmyInProvinceID(int nProvinceID) {
        return -1;
    }

    @Shadow
    protected final RecruitArmy_Request getRecruitArmy(int i) {
        return null;
    }

    @Shadow
    protected final void removeRecruitArmy(int i) {
    }

    /**
     * 覆写 recruitArmy(int, int)：
     * 原版在省份被占领时（getCivID != getTrueOwnerOfProvince）直接 return false。
     * 当 occupation_recruit_enabled 为 true 时，跳过该检查，允许占领区招募。
     * 其余逻辑与原版完全一致。
     */
    @Overwrite
    protected final boolean recruitArmy(int nProvinceID, int nArmy) {
        // 占领区检查：仅在功能关闭时才拦截
        if (CFG.game.getProvince(nProvinceID).getCivID() != CFG.game.getProvince(nProvinceID)
                .getTrueOwnerOfProvince()) {
            if (!ShunijiConfig.getInstance().getOccupationRecruitEnabled()) {
                Gdx.app.log("AoC", "recruitArmy: NOT TRUE OWNER, OCCUPIED PROVINCE (占领区招募功能已关闭) -> "
                        + CFG.game.getCiv(CFG.game.getProvince(nProvinceID).getCivID()).getCivName());
                return false;
            }
            // 额外验证：招募方必须是当前控制者（即占领国）
            if (CFG.game.getProvince(nProvinceID).getCivID() != this.getCivID()) {
                return false;
            }
        }

        // 以下为原版逻辑
        if (nArmy >= CFG.gameAction.getRecruitableArmy(nProvinceID)) {
            nArmy = CFG.gameAction.getRecruitableArmy(nProvinceID);
        }

        int existingIdx = this.isRecruitingArmyInProvinceID(nProvinceID);
        if (existingIdx >= 0) {
            RecruitArmy_Request existing = this.getRecruitArmy(existingIdx);
            if (nArmy == 0 && existing.getArmy() > 0) {
                this.setMovePoints(this.getMovePoints()
                        + CFG.ideologiesManager
                                .getIdeology(CFG.game.getCiv(this.getCivID()).getIdeologyID()).COST_OF_RECRUIT);
                this.setMoney(
                        this.getMoney() + (long) (existing.getArmy() * CFG.getCostOfRecruitArmyMoney(nProvinceID)));
                this.removeRecruitArmy(existingIdx);
                return true;
            }
            int tDiff = existing.getArmy() - nArmy;
            existing.setArmy(nArmy);
            this.setMoney(this.getMoney() + (long) (tDiff * CFG.getCostOfRecruitArmyMoney(nProvinceID)));
            return true;
        }

        if (this.getMovePoints() < CFG.ideologiesManager
                .getIdeology(CFG.game.getCiv(this.getCivID()).getIdeologyID()).COST_OF_RECRUIT) {
            Gdx.app.log("AoC", "RECRUIT NO MOVEMNETS POINTS 1111");
            return false;
        }

        if ((long) nArmy >= this.getMoney() / (long) CFG.getCostOfRecruitArmyMoney(nProvinceID)) {
            nArmy = (int) this.getMoney() / CFG.getCostOfRecruitArmyMoney(nProvinceID);
        }

        if (nArmy <= 0) {
            return false;
        }

        this.setMovePoints(this.getMovePoints()
                - CFG.ideologiesManager.getIdeology(CFG.game.getCiv(this.getCivID()).getIdeologyID()).COST_OF_RECRUIT);
        this.setMoney(this.getMoney() - (long) (nArmy * CFG.getCostOfRecruitArmyMoney(nProvinceID)));
        this.lRecruitArmy.add(new RecruitArmy_Request(nProvinceID, nArmy));
        this.iRecruitArmySize = this.lRecruitArmy.size();
        return true;
    }

    @Shadow
    private List<RecruitArmy_Request> lRecruitArmy;

    @Shadow
    private int iRecruitArmySize;
}
