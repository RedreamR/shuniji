package age.of.civilizations2.jakowski.lukasz;

/**
 * 自动化功能执行器。
 * 每回合结算时根据 ShunijiAutoManager 的开关状态执行对应操作。
 */
public class AutoActions {

    /**
     * 按照 ShunijiAutoManager 的开关状态，为指定文明执行所有启用的自动操作。
     *
     * @param civID 玩家文明 ID
     */
    public static void executeAutoActions(int civID) {
        if (ShunijiAutoManager.autoAssimilate)
            doAutoAssimilate(civID);
        if (ShunijiAutoManager.autoFestival)
            doAutoFestival(civID);
        if (ShunijiAutoManager.autoBuilding)
            doAutoBuilding(civID);
        if (ShunijiAutoManager.autoInvest)
            doAutoInvest(civID);
    }

    /**
     * 自动同化：对稳定度最低的省份排队同化任务。
     *
     * @param civID 玩家文明 ID
     */
    public static void doAutoAssimilate(int civID) {
        try {
            int numOfProvinces = CFG.game.getCiv(civID).getNumOfProvinces();
            int bestProvinceID = -1;
            float lowestStability = Float.MAX_VALUE;

            // 遍历所有省份，找稳定度最低且未在同化中的省份
            for (int i = 0; i < numOfProvinces; i++) {
                int provID = CFG.game.getCiv(civID).getProvinceID(i);

                // 跳过：被占领的省份
                if (CFG.game.getProvince(provID).isOccupied())
                    continue;
                // 跳过：已满人口（主体民族占比>=95%，无需同化）
                float ownPop = (float) CFG.game.getProvince(provID).getPopulationData().getPopulationOfCivID(civID);
                float totalPop = (float) CFG.game.getProvince(provID).getPopulationData().getPopulation();
                if (totalPop <= 0 || ownPop / totalPop >= 0.95f)
                    continue;
                // 跳过：已在同化中的省份
                if (CFG.game.getCiv(civID).isAssimilateOrganized(provID))
                    continue;

                float stability = CFG.game.getProvince(provID).getProvinceStability();
                if (stability < lowestStability) {
                    lowestStability = stability;
                    bestProvinceID = provID;
                }
            }

            // 对最优省份发起同化（10 回合）
            if (bestProvinceID >= 0) {
                DiplomacyManager.addAssimilate(civID, bestProvinceID, 10);
            }
        } catch (Exception e) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 自动节日：对幸福度最低的省份举办节日。
     *
     * @param civID 玩家文明 ID
     */
    public static void doAutoFestival(int civID) {
        try {
            int numOfProvinces = CFG.game.getCiv(civID).getNumOfProvinces();
            int bestProvinceID = -1;
            float lowestHappiness = Float.MAX_VALUE;

            // 遍历省份，找幸福度最低且未举办节日的省份
            for (int i = 0; i < numOfProvinces; i++) {
                int provID = CFG.game.getCiv(civID).getProvinceID(i);

                // 跳过：被占领的省份
                if (CFG.game.getProvince(provID).isOccupied())
                    continue;
                // 跳过：已在举办节日的省份
                if (CFG.game.getCiv(civID).isFestivalOrganized(provID))
                    continue;

                float happiness = CFG.game.getProvince(provID).getHappiness();
                if (happiness < lowestHappiness) {
                    lowestHappiness = happiness;
                    bestProvinceID = provID;
                }
            }

            // 对最优省份举办节日
            if (bestProvinceID >= 0) {
                DiplomacyManager.addFestival(civID, bestProvinceID);
            }
        } catch (Exception e) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 自动建筑：按 ShunijiAutoManager 的建筑类型开关，
     * 复用原生 AI_Build 评分体系自动建造建筑。
     *
     * @param civID 玩家文明 ID
     */
    public static void doAutoBuilding(int civID) {
        try {
            long money = CFG.game.getCiv(civID).getMoney();

            // 按开关依次尝试建造，复用 AI 评分逻辑
            if (ShunijiAutoManager.buildFarm) {
                new AI_Build_Farm(civID, money).build(civID, 0, false);
            }
            if (ShunijiAutoManager.buildWorkshop) {
                new AI_Build_Workshop(civID, money).build(civID, 0, false);
            }
            if (ShunijiAutoManager.buildArmoury) {
                new AI_Build_Armoury(civID, money).build(civID, 0, false);
            }
            if (ShunijiAutoManager.buildLibrary) {
                new AI_Build_Library(civID, money).build(civID, 0, false);
            }
            if (ShunijiAutoManager.buildSupply) {
                new AI_Build_Supplies(civID, money).build(civID, 0, false);
            }
            if (ShunijiAutoManager.buildTower) {
                new AI_Build_Tower(civID, money).build(civID, 0, false);
            }
            if (ShunijiAutoManager.buildFort) {
                new AI_Build_Fort(civID, money).build(civID, 0, false);
            }
            if (ShunijiAutoManager.buildPort) {
                new AI_Build_Port(civID, money).build(civID, 0, false);
            }
        } catch (Exception e) {
            CFG.exceptionStack(e);
        }
    }

    /**
     * 自动投资：自动对最优省份进行经济投资。不再受制于 AI 保留金。
     *
     * @param civID 玩家文明 ID
     */
    public static void doAutoInvest(int civID) {
        try {
            int numOfProvinces = CFG.game.getCiv(civID).getNumOfProvinces();
            int bestProvinceID = -1;
            float bestScore = -1.0f;
            int maxPop = 1;

            for (int i = 0; i < numOfProvinces; i++) {
                int provID = CFG.game.getCiv(civID).getProvinceID(i);
                if (!CFG.game.getProvince(provID).isOccupied() && !CFG.game.getCiv(civID).isInvestOrganized(provID)) {
                    maxPop = Math.max(maxPop, CFG.game.getProvince(provID).getPopulationData().getPopulation());
                }
            }

            for (int i = 0; i < numOfProvinces; i++) {
                int provID = CFG.game.getCiv(civID).getProvinceID(i);

                if (CFG.game.getProvince(provID).isOccupied() || CFG.game.getCiv(civID).isInvestOrganized(provID))
                    continue;

                float score = (float) CFG.game.getProvince(provID).getPopulationData().getPopulation() / maxPop;
                score += CFG.game.getProvince(provID).getDevelopmentLevel();

                if (score > bestScore) {
                    bestScore = score;
                    bestProvinceID = provID;
                }
            }

            if (bestProvinceID >= 0) {
                long money = CFG.game.getCiv(civID).getMoney();
                // 按配置比例限制本次可用资金（auto_invest_money_ratio，默认 0.5）
                float ratio = ShunijiConfig.getInstance().getAutoInvestMoneyRatio();
                long budgetByRatio = (long) (money * ratio);
                // 同时不超过该省份经济投资上限，且至少保留 50 金
                int maxInvestmentGold = (int) Math.min(
                        Math.min(budgetByRatio, money - 50),
                        (long) DiplomacyManager.invest_MaxEconomy_Gold(bestProvinceID, civID));
                if (maxInvestmentGold > 0) {
                    DiplomacyManager.invest(bestProvinceID, civID, maxInvestmentGold);
                }
            }
        } catch (Exception e) {
            CFG.exceptionStack(e);
        }
    }
}
