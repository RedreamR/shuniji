package age.of.civilizations2.jakowski.lukasz;

import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;

import java.util.ArrayList;
import java.util.List;

/**
 * 对 DiplomacyManager 的 Mixin。
 * 覆写 leaveAlliance 方法，在文明退出联盟时自动拆分战争。
 *
 * <p>
 * 拆分逻辑：当一个文明退出联盟且该文明参与了包含其他盟友的战争时，
 * 将该文明从原始战争中移除，并为其创建一场新的、独立的战争（对抗相同的敌人）。
 * </p>
 */
@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.DiplomacyManager")
public class MixinDiplomacyManager {

    /**
     * 覆写 leaveAlliance 方法。
     * 在原始逻辑基础上，增加了战争拆分功能。
     *
     * @param nCivID 退出联盟的文明ID
     */
    @Overwrite
    protected static final void leaveAlliance(int nCivID) {
        if (CFG.game.getCiv(nCivID).getAllianceID() > 0
                && CFG.game.getCiv(nCivID).getAllianceID() < CFG.game.getAlliancesSize()) {
            int allianceID = CFG.game.getCiv(nCivID).getAllianceID();

            // ========== 战争拆分逻辑 ==========
            // 在移除联盟成员之前处理战争拆分
            // 此时 nCivID 仍然属于联盟，可以正确判断其盟友
            if (ShunijiConfig.getInstance().getSplitWarsOnLeaveAlliance()) {
                splitWarsForLeavingCiv(nCivID, allianceID);
            }
            // ===================================

            // ===== 以下为原始 leaveAlliance 逻辑 =====
            CFG.game.getAlliance(allianceID).removeCivilization(nCivID);
            CFG.game.getCiv(nCivID).setAllianceID(0);

            // 战争迷雾更新
            if (CFG.game.getCiv(nCivID).getControlledByPlayer()) {
                int tPlayerID = CFG.game.getPlayerID_ByCivID(nCivID);

                for (int i = 0; i < CFG.game.getAlliance(allianceID).getCivilizationsSize(); ++i) {
                    if (CFG.game.getCiv(CFG.game.getAlliance(allianceID).getCivilization(i)).getControlledByPlayer()) {
                        int tPlayerID2 = CFG.game
                                .getPlayerID_ByCivID(CFG.game.getAlliance(allianceID).getCivilization(i));
                        if (tPlayerID2 >= 0) {
                            for (int j = 0; j < CFG.game.getCiv(nCivID).getNumOfProvinces(); ++j) {
                                CFG.game.getProvince(CFG.game.getCiv(nCivID).getProvinceID(j))
                                        .updateFogOfWar(tPlayerID2);
                            }

                            for (int j = 0; j < CFG.game.getCiv(nCivID).civGameData.lVassals.size(); ++j) {
                                for (int k = 0; k < CFG.game
                                        .getCiv(CFG.game.getCiv(nCivID).civGameData.lVassals.get(j).iCivID)
                                        .getNumOfProvinces(); ++k) {
                                    CFG.game
                                            .getProvince(CFG.game
                                                    .getCiv(CFG.game.getCiv(nCivID).civGameData.lVassals.get(j).iCivID)
                                                    .getProvinceID(j))
                                            .updateFogOfWar(tPlayerID2);
                                }
                            }
                        }
                    }

                    if (tPlayerID >= 0) {
                        for (int j = 0; j < CFG.game.getCiv(CFG.game.getAlliance(allianceID).getCivilization(i))
                                .getNumOfProvinces(); ++j) {
                            CFG.game.getProvince(CFG.game.getCiv(CFG.game.getAlliance(allianceID).getCivilization(i))
                                    .getProvinceID(j)).updateFogOfWar(tPlayerID);
                        }

                        for (int j = 0; j < CFG.game
                                .getCiv(CFG.game.getAlliance(allianceID).getCivilization(i)).civGameData.lVassals
                                .size(); ++j) {
                            for (int k = 0; k < CFG.game
                                    .getCiv(CFG.game.getCiv(
                                            CFG.game.getAlliance(allianceID).getCivilization(i)).civGameData.lVassals
                                            .get(j).iCivID)
                                    .getNumOfProvinces(); ++k) {
                                CFG.game
                                        .getProvince(
                                                CFG.game
                                                        .getCiv(CFG.game
                                                                .getCiv(CFG.game.getAlliance(allianceID)
                                                                        .getCivilization(i)).civGameData.lVassals
                                                                .get(j).iCivID)
                                                        .getProvinceID(j))
                                        .updateFogOfWar(tPlayerID);
                            }
                        }
                    }
                }
            }

            // 更新与前盟友的外交关系
            for (int i = 0; i < CFG.game.getAlliance(allianceID).getCivilizationsSize(); ++i) {
                int out = -10;
                CFG.game.setCivRelation_OfCivB(
                        nCivID,
                        CFG.game.getAlliance(allianceID).getCivilization(i),
                        CFG.game.getCivRelation_OfCivB(nCivID,
                                CFG.game.getAlliance(allianceID).getCivilization(i)) > -100.0F
                                && CFG.game.getCivRelation_OfCivB(nCivID,
                                        CFG.game.getAlliance(allianceID).getCivilization(i)) + (float) out <= -100.0F
                                                ? -99.0F
                                                : CFG.game.getCivRelation_OfCivB(nCivID,
                                                        CFG.game.getAlliance(allianceID).getCivilization(i))
                                                        + (float) out);
                CFG.game.setCivRelation_OfCivB(
                        CFG.game.getAlliance(allianceID).getCivilization(i),
                        nCivID,
                        CFG.game.getCivRelation_OfCivB(CFG.game.getAlliance(allianceID).getCivilization(i),
                                nCivID) > -100.0F
                                && CFG.game.getCivRelation_OfCivB(CFG.game.getAlliance(allianceID).getCivilization(i),
                                        nCivID) + (float) out <= -100.0F
                                                ? -99.0F
                                                : CFG.game.getCivRelation_OfCivB(
                                                        CFG.game.getAlliance(allianceID).getCivilization(i), nCivID)
                                                        + (float) out);
                CFG.game
                        .getCiv(CFG.game.getAlliance(allianceID).getCivilization(i))
                        .getCivilization_Diplomacy_GameData().messageBox
                        .addMessage(new Message_LeftAlliance(nCivID, allianceID));
            }

            CFG.historyManager.addHistoryLog(new HistoryLog_LeavesAlliance(nCivID, allianceID));
        }
    }

    /**
     * 战争拆分核心逻辑。
     *
     * <p>
     * 遍历所有活跃战争中涉及 nCivID 的战争。
     * 如果 nCivID 在某场战争中与其他盟友并肩作战（即同一方有多个参与者），
     * 则将 nCivID 从该战争中移除，并为 nCivID 创建一场新的独立战争。
     * </p>
     *
     * @param nCivID     退出联盟的文明ID
     * @param allianceID 联盟ID
     */
    private static void splitWarsForLeavingCiv(int nCivID, int allianceID) {
        // 收集需要为退出文明创建的新战争信息
        // 使用临时列表避免在遍历 lWars 时修改它导致并发修改问题
        List<int[]> newWarsToCreate = new ArrayList<>();
        // newWarsToCreate 每个元素: [aggressorCivID, defenderCivID]
        // 以及需要添加到新战争的额外参与者列表
        List<List<Integer>> extraAggressors = new ArrayList<>();
        List<List<Integer>> extraDefenders = new ArrayList<>();

        for (int i = CFG.game.getWarsSize() - 1; i >= 0; --i) {
            War_GameData w = CFG.game.getWar(i);

            if (w.getIsAggressor(nCivID)) {
                // nCivID 是进攻方
                if (w.getAggressorsSize() > 1) {
                    // 与其他文明同为进攻方 → 需要拆分

                    // 收集当前战争中所有防守方ID
                    List<Integer> defenders = new ArrayList<>();
                    for (int d = 0; d < w.getDefendersSize(); ++d) {
                        defenders.add(w.getDefenderID(d).getCivID());
                    }

                    // 从原始战争中移除退出的文明
                    w.removeAggressor(nCivID);

                    // 记录需要创建的新战争：nCivID 为进攻方，第一个防守方为初始防守方
                    if (!defenders.isEmpty()) {
                        newWarsToCreate.add(new int[] { nCivID, defenders.get(0) });

                        // 额外的防守方（除第一个外）
                        List<Integer> extraDef = new ArrayList<>();
                        for (int d = 1; d < defenders.size(); ++d) {
                            extraDef.add(defenders.get(d));
                        }
                        extraDefenders.add(extraDef);
                        extraAggressors.add(new ArrayList<>()); // 无额外进攻方
                    }
                }
                // 如果 aggressorsSize == 1，说明只有 nCivID 自己，不需要拆分
            } else if (w.getIsDefender(nCivID)) {
                // nCivID 是防守方
                if (w.getDefendersSize() > 1) {
                    // 与其他文明同为防守方 → 需要拆分

                    // 收集当前战争中所有进攻方ID
                    List<Integer> aggressors = new ArrayList<>();
                    for (int a = 0; a < w.getAggressorsSize(); ++a) {
                        aggressors.add(w.getAggressorID(a).getCivID());
                    }

                    // 从原始战争中移除退出的文明
                    w.removeDefender(nCivID);

                    // 记录需要创建的新战争：第一个进攻方为初始进攻方，nCivID 为防守方
                    if (!aggressors.isEmpty()) {
                        newWarsToCreate.add(new int[] { aggressors.get(0), nCivID });

                        // 额外的进攻方（除第一个外）
                        List<Integer> extraAgg = new ArrayList<>();
                        for (int a = 1; a < aggressors.size(); ++a) {
                            extraAgg.add(aggressors.get(a));
                        }
                        extraAggressors.add(extraAgg);
                        extraDefenders.add(new ArrayList<>()); // 无额外防守方
                    }
                }
                // 如果 defendersSize == 1，说明只有 nCivID 自己，不需要拆分
            }
        }

        // 创建所有收集到的新战争
        for (int i = 0; i < newWarsToCreate.size(); ++i) {
            int aggressor = newWarsToCreate.get(i)[0];
            int defender = newWarsToCreate.get(i)[1];

            // 使用 addWarData 创建新战争
            // 此时 nCivID 仍然在联盟中，但 addWarData 会检查联盟成员
            // 为了确保不会被联盟逻辑再次合并，我们直接操作底层数据
            // 但由于 addWarData 的联盟检查会查找现有战争中的盟友，
            // 而我们已经从旧战争中移除了 nCivID，这应该不会导致问题。
            // 不过为了安全起见，我们先临时将 nCivID 的联盟ID清零。
            int originalAllianceID = CFG.game.getCiv(nCivID).getAllianceID();
            CFG.game.getCiv(nCivID).setAllianceID(0);

            CFG.game.addWarData(aggressor, defender);

            // 恢复联盟ID（后续逻辑会正式移除）
            CFG.game.getCiv(nCivID).setAllianceID(originalAllianceID);

            // 找到刚创建的新战争并添加额外参与者
            // 新战争应该是最后一个包含 aggressor 和 defender 的战争
            for (int j = CFG.game.getWarsSize() - 1; j >= 0; --j) {
                War_GameData newWar = CFG.game.getWar(j);
                if (newWar.getIsAggressor(aggressor) && newWar.getIsDefender(defender)) {
                    // 添加额外进攻方
                    for (int a = 0; a < extraAggressors.get(i).size(); ++a) {
                        newWar.addAggressor(extraAggressors.get(i).get(a));
                    }
                    // 添加额外防守方
                    for (int d = 0; d < extraDefenders.get(i).size(); ++d) {
                        newWar.addDefender(extraDefenders.get(i).get(d));
                    }
                    break;
                }
            }
        }
    }
}
