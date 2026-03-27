package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import team.rainfall.finality.luminosity2.CallbackInfo;
import team.rainfall.finality.luminosity2.annotations.Inject;
import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Shadow;

import java.util.List;

@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.Game_Scenarios")
public class MixinGame_Scenarios {

    @Shadow
    protected List<Boolean> isInternal;

    @Shadow
    protected List<String> lScenarios_TagsList;

    /**
     * loadProvincesData is called right after loadCivilizations.
     * We inject at HEAD to load the lProvinceOccupiers data since Luminosity only
     * supports HEAD.
     */
    @Inject(methodName = "loadProvincesData")
    public void injected_loadProvincesData(boolean nEditor, CallbackInfo ci) {
        try {
            FileHandle fileProvince;
            if (this.isInternal.get(CFG.game.getScenarioID())) {
                fileProvince = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_PD");
            } else {
                fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_PD");
            }

            Scenario_GameData_Province2 scenario_GameData_Province = (Scenario_GameData_Province2) CFG
                    .deserialize(fileProvince.readBytes());
            if (scenario_GameData_Province.getProvinceOccupiers() != null) {
                int iSize = scenario_GameData_Province.getProvinceOccupiers().size();
                for (int i = 0; i < iSize; ++i) {
                    CFG.game.getProvince(i)
                            .setTrueOwnerOfProvince(scenario_GameData_Province.getProvinceOccupiers().get(i));
                }
            }
        } catch (Exception e) {
            // Ignored, could be old save or missing file
        }
    }

    /**
     * enableFillTheMap is also used to load province owners/occupiers.
     */
    @Inject(methodName = "enableFillTheMap")
    public void injected_enableFillTheMap(CallbackInfo ci) {
        try {
            FileHandle fileProvince;
            if (this.isInternal.get(CFG.game.getScenarioID())) {
                fileProvince = Gdx.files.internal("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_PD");
            } else {
                fileProvince = Gdx.files.local("map/" + CFG.map.getFile_ActiveMap_Path() + "scenarios/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "/"
                        + this.lScenarios_TagsList.get(CFG.game.getScenarioID()) + "_PD");
            }

            Scenario_GameData_Province2 scenario_GameData_Province = (Scenario_GameData_Province2) CFG
                    .deserialize(fileProvince.readBytes());
            if (scenario_GameData_Province.getProvinceOccupiers() != null) {
                int iSize = scenario_GameData_Province.getProvinceOccupiers().size();
                for (int i = 0; i < iSize; ++i) {
                    CFG.game.getProvince(i)
                            .setTrueOwnerOfProvince(scenario_GameData_Province.getProvinceOccupiers().get(i));
                }
            }
        } catch (Exception e) {
            // Ignored
        }
    }

    @Inject(methodName = "loadEventsData")
    public void injected_loadEventsData(CallbackInfo ci) {
        try {
            float occupierPercentage = ShunijiConfig.getInstance().getOccupationPopulationOccupierPercentage();
            for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
                int iCivID = CFG.game.getProvince(i).getCivID();
                int iTrueOwnerID = CFG.game.getProvince(i).getTrueOwnerOfProvince();

                if (iCivID != iTrueOwnerID && iCivID > 0 && iTrueOwnerID > 0) {
                    int totalPop = CFG.game.getProvince(i).getPopulationData().getPopulation();
                    CFG.game.getProvince(i).getPopulationData().clearData();

                    int popOccupier = (int) (totalPop * occupierPercentage);
                    int popTrueOwner = totalPop - popOccupier;

                    CFG.game.getProvince(i).getPopulationData().setPopulationOfCivID(iCivID, popOccupier);
                    CFG.game.getProvince(i).getPopulationData().setPopulationOfCivID(iTrueOwnerID, popTrueOwner);

                    // 恢复真实主人的核心
                    CFG.game.getProvince(i).getCore().addNewCore(iTrueOwnerID, 1);

                    // 根据配置决定占领国是否有核心
                    if (!ShunijiConfig.getInstance().getOccupationOccupierGetsCore()) {
                        CFG.game.getProvince(i).getCore().removeCore(iCivID);
                    } else {
                        CFG.game.getProvince(i).getCore().addNewCore(iCivID, 1);
                    }
                }
            }
        } catch (Exception e) {
            // Ignored
        }

        /* === Shuniji 扩展：加载并应用初始人口乘算比例 === */
        try {
            String scenarioTag = this.lScenarios_TagsList.get(CFG.game.getScenarioID());
            String basePath = ShunijiScenarioData_InitPop.getScenarioBasePath(scenarioTag);
            ShunijiScenarioData_InitPop.load(basePath);
            ShunijiScenarioData_InitPop.applyMultipliers();
        } catch (Exception e) {
            // 安全忽略：文件不存在或数据为空时不影响游戏
        }

        /* === Shuniji 扩展：加载并应用初始经济乘算比例 === */
        try {
            String scenarioTag = this.lScenarios_TagsList.get(CFG.game.getScenarioID());
            String basePath = ShunijiScenarioData_InitEcon.getScenarioBasePath(scenarioTag);
            ShunijiScenarioData_InitEcon.load(basePath);
            ShunijiScenarioData_InitEcon.applyMultipliers();
        } catch (Exception e) {
            // 安全忽略：文件不存在或数据为空时不影响游戏
        }

        /* === Shuniji 扩展：加载投降阈值设置 === */
        try {
            String scenarioTag = this.lScenarios_TagsList.get(CFG.game.getScenarioID());
            String basePath = ShunijiScenarioData_Surrender.getScenarioBasePath(scenarioTag);
            ShunijiScenarioData_Surrender.load(basePath);
        } catch (Exception e) {
            // 安全忽略
        }
    }
}
