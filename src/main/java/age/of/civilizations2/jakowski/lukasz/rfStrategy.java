package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Json;

import java.util.ArrayList;
import java.util.List;


//Rainfall Strategy
//最终版
@SuppressWarnings("unused")
public class rfStrategy {
    public static final rfStrategy INSTANCE = new rfStrategy();
    public static final boolean isPreviewVersion = false;
    public final String WATERMARK = "RAINFALL STRATEGY FINALITY KIANA";
    public final String CODENAME = "seele";
    public boolean isReportImageInit;
    public ArrayList<reportImage> failureImage = new ArrayList<>();
    public ArrayList<reportImage> victoryImage = new ArrayList<>();
    public rfStrategyConfigData configInstance;

    public rfStrategy() {
        configInstance = loadConfig();
    }

    public static void main(String[] args) {
        System.out.println(printConfig());
    }

    public static String printConfig() {
        rfStrategyConfigData config = new rfStrategyConfigData();
        config.isTacticsAddWarFieldWidth = true;
        config.isTechAddBonus = true;
        config.allowsVassalRetreatToSuzerain = true;
        config.lossRate = 0.3f;
        config.techBonusMulBase = 18.0f;
        config.techBonusLimit = 18.0f;
        config.addWarFieldWidthEachProvince = 1000;
        config.baseWarFieldWidth = 5000;
        config.isUFStyleRetreat = true;
        Json json = new Json();
        return json.prettyPrint(json.toJson(config));
    }

    public static boolean isUsWon(int nCivID) {
        if (CFG.reportData.attackersWon) {
            return CFG.reportData.lAttackers_IDs.contains(nCivID);
        } else {
            return !CFG.reportData.lAttackers_IDs.contains(nCivID);
        }
    }

    public void loadReportImage(){
        try {
            Gdx.app.log("AoC", "rfStrategy load report image");
            FileHandle folder = Gdx.files.internal("UI");
            if(folder.isDirectory()){
                for (FileHandle fileHandle:folder.list()){
                    if(fileHandle.name().toLowerCase().startsWith("victory") && fileHandle.name().toLowerCase().endsWith(".png")){
                        try {
                            String[] content = fileHandle.name().split("_");
                            reportImage rImage = new reportImage();
                            rImage.Year = Integer.parseInt(content[1]);
                            rImage.image = new Image(new Texture(fileHandle));
                            rImage.isVictory = true;
                            victoryImage.add(rImage);
                        }catch (Exception e){
                            reportImage rImage = new reportImage();
                            rImage.Year = -9999;
                            rImage.image = new Image(new Texture(fileHandle));
                            rImage.isVictory = true;
                            victoryImage.add(rImage);
                        }
                    }
                    if(fileHandle.name().toLowerCase().startsWith("failure") && fileHandle.name().toLowerCase().endsWith(".png")){
                        try {
                            String[] content = fileHandle.name().split("_");
                            reportImage rImage = new reportImage();
                            rImage.Year = Integer.parseInt(content[1]);
                            rImage.image = new Image(new Texture(fileHandle));
                            rImage.isVictory = false;
                            failureImage.add(rImage);
                        }catch (Exception e){
                            reportImage rImage = new reportImage();
                            rImage.Year = -9999;
                            rImage.image = new Image(new Texture(fileHandle));
                            rImage.isVictory = false;
                            failureImage.add(rImage);
                        }
                    }
                }
            }
            /*FileHandle vImage = Gdx.files.internal("UI/Victory.png");
            if (vImage.exists()) {
                victoryImage.add(new Image(new Texture(vImage)));
            } else {
                victoryImage.add(new Image(new Texture(Gdx.files.internal("UI/pix"))));
            }
            FileHandle fImage = Gdx.files.internal("UI/Failure.png");
            if (fImage.exists()) {
                failureImage.add(new Image(new Texture(fImage)));
            } else {
                failureImage.add(new Image(new Texture(Gdx.files.internal("UI/pix"))));
            }*/
        } catch (Exception e) {

        }
        if(failureImage.isEmpty()){
            reportImage rImage = new reportImage();
            rImage.Year = -9999;
            rImage.image = new Image(new Texture(Gdx.files.internal("UI/PIX")));
            rImage.isVictory = false;
            failureImage.add(rImage);
        }
        if(victoryImage.isEmpty()){
            reportImage rImage = new reportImage();
            rImage.Year = -9999;
            rImage.image = new Image(new Texture(Gdx.files.internal("UI/PIX")));
            rImage.isVictory = true;
            victoryImage.add(rImage);
        }
        this.isReportImageInit = true;
    }

    //加载配置
    public rfStrategyConfigData loadConfig() {
        try {
            Gdx.app.log("AoC", "rfStrategy tryToLoadConfig");
            Json json = new Json();
            FileHandle fileHandle = Gdx.files.internal("Rainfall/rfStrategy.json");
            return json.fromJson(rfStrategyConfigData.class, fileHandle);

        } catch (Exception e) {
            Gdx.app.log("AoC", "rfStrategy LOAD CONFIG FAIL!", e);
            rfStrategyConfigData config = new rfStrategyConfigData();
            config.isPatchPhantomArmy = true;
            config.recruitTurns = 3;
            config.isTacticsAddWarFieldWidth = true;
            config.addWarFieldWidthEachTactics = 1000;
            config.isTechAddBonus = true;
            config.allowsVassalRetreatToSuzerain = true;
            config.lossRate = 0.3f;
            config.techBonusMulBase = 18.0f;
            config.techBonusLimit = 18.0f;
            config.addWarFieldWidthEachProvince = 1000;
            config.baseWarFieldWidth = 5000;
            config.isUFStyleRetreat = true;
            Gdx.app.log("AoC", "rfStrategy loadDefaultConfig");
            return config;
        }


    }

    protected final void drawProvinceArmyWithFlag_Recruit(SpriteBatch oSB, int tCenterX, int tCenterY, int nCivID, String nArmy, int nArmyWidth) {
        int tFlagWidth = (int) ((float) CFG.ARMY_HEIGHT * 100.0F / (float) CFG.CIV_FLAG_HEIGHT * (float) CFG.CIV_FLAG_WIDTH / 100.0F);
        float fFlagScale = (float) CFG.ARMY_HEIGHT * 100.0F / (float) CFG.CIV_FLAG_HEIGHT / 100.0F;
        float tPlunderScale = (float) CFG.ARMY_HEIGHT * 100.0F / (float) ImageManager.getImage(Images.diplo_army).getHeight() / 100.0F;
        int tPlunderWidth = (int) ((float) CFG.ARMY_HEIGHT * 100.0F / (float) ImageManager.getImage(Images.diplo_army).getHeight() * (float) ImageManager.getImage(Images.diplo_army).getWidth() / 100.0F);
        oSB.setColor(CFG.COLOR_ARMY_BG);
        CFG.game.drawProvinceArmyBackground(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - CFG.ARMY_BG_EXTRA_WIDTH - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.ARMY_BG_EXTRA_HEIGHT, nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH * 2 + tFlagWidth + CFG.ARMY_BG_EXTRA_WIDTH + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH, CFG.ARMY_HEIGHT + CFG.ARMY_BG_EXTRA_HEIGHT * 2, Images.army_bg);
        CFG.drawArmyText(oSB, nArmy, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2, tCenterY - CFG.ARMY_HEIGHT / 2, CFG.COLOR_TEXT_MODIFIER_POSITIVE);
        oSB.setColor(Color.WHITE);
        CFG.game.getCiv(nCivID).getFlag().draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - CFG.game.getCiv(nCivID).getFlag().getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.flag_rect).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 - tFlagWidth - CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.flag_rect).getHeight(), tFlagWidth, CFG.ARMY_HEIGHT);
        ImageManager.getImage(Images.diplo_army).draw(oSB, tCenterX - (nArmyWidth + tPlunderWidth + CFG.ARMY_BG_EXTRA_WIDTH) / 2 + nArmyWidth + CFG.ARMY_BG_EXTRA_WIDTH, tCenterY - CFG.ARMY_HEIGHT / 2 - ImageManager.getImage(Images.diplo_army).getHeight(), (int) ((float) ImageManager.getImage(Images.diplo_army).getWidth() * tPlunderScale), CFG.ARMY_HEIGHT);
    }


    public final int getMoveUnitsFromProvinceSize(MoveUnits_TurnData turndata) {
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
            if (!isExists) arrayList.add(i);
        }
        Gdx.app.log("AoC", "rfStrategy MUFPS " + arrayList.size());
        return arrayList.size();
    }

    protected int getWarFieldWidth(MoveUnits_TurnData turndata) {
        int result = 0;

        if (configInstance.isTacticsAddWarFieldWidth) {
            try {
                Gdx.app.log("AoC", "rfSeele try to add WFW");
                Class<?> clz = Class.forName("age.of.civilizations2.jakowski.lukasz.rfResearch");
                result = (int) clz.getMethod("getTacticsPoints", int.class).invoke(null, turndata.getCivID(0));
                result = result * configInstance.addWarFieldWidthEachTactics;
                Gdx.app.log("AoC", "rfSeele try to add WFW;WFW " + result);
            } catch (ClassNotFoundException e) {
                configInstance.isTacticsAddWarFieldWidth = false;
            } catch (Exception e) {
                configInstance.isTacticsAddWarFieldWidth = false;
                Gdx.app.log("AoC", "rfSeele failed to add WFW", e);
            }
        }
        Gdx.app.log("AoC", "rfSeele try to add WFW2;WFW2 " + result);
        int moveUnitsFromProvinceSize = getMoveUnitsFromProvinceSize(turndata);
        int tempWFW = (int) ((configInstance.baseWarFieldWidth + (moveUnitsFromProvinceSize > 1 ? configInstance.addWarFieldWidthEachProvince * (moveUnitsFromProvinceSize - 1) : 0)) / (1.0f + CFG.terrainTypesManager.getMovementCost(CFG.game.getProvince(turndata.getMoveUnits(0).getToProvinceID()).getTerrainTypeID())));
        return tempWFW + result;
    }

    public void retreat(int civID, int provinceID, int armyNum) {
        if (!configInstance.isUFStyleRetreat) {
            retreatOld(civID, provinceID, armyNum);
            return;
        }
        Civilization civ = CFG.game.getCiv(civID);
        Province province = CFG.game.getProvince(provinceID);
        ArrayList<Province> provinces = new ArrayList<>();
        ArrayList<Province> ownProvinces = new ArrayList<>();
        Gdx.app.log("AoC", "rfStrategy retreat1 name " + province.getName() + " id " + province.getProvinceID() + " size " + province.getNeighboringProvincesSize());
        for (int i = 1; i < province.getNeighboringProvincesSize(); i++) {
            int i2 = i - 1;
            Province province_n = CFG.game.getProvince(province.getNeighboringProvinces(i2));
            Gdx.app.log("AoC", "rfStrategy retreat name " + province_n.getName() + " id " + province_n.getProvinceID());
            if (province_n.getSeaProvince()) {
                continue;
            }
            if (province_n.getCivID() == civ.getCivID()) {
                ownProvinces.add(province_n);
                Gdx.app.log("AoC", "rfStrategy found OWN retreat province name" + province_n.getName() + " id " + province_n.getProvinceID());
            }
            if (province_n.getCivID() == civ.getCivID() || CFG.game.getCivsAreAllied(civID, province_n.getCivID()) || (configInstance.allowsVassalRetreatToSuzerain && CFG.game.getCiv(civID).getPuppetOfCivID() == province_n.getCivID()) || CFG.game.getCiv(province_n.getCivID()).getPuppetOfCivID() == civID || CFG.game.getMilitaryAccess(province_n.getCivID(), civ.getCivID()) > 0) {
                //province_n.updateArmy(civ.getCivID(),province_n.getArmyCivID(civ.getCivID())+armyNum);
                provinces.add(province_n);
                Gdx.app.log("AoC", "rfStrategy found retreat province name " + province_n.getName() + " id " + province_n.getProvinceID());
            }

        }
        if (!ownProvinces.isEmpty()) {
            Gdx.app.log("AoC", "rfStrategy try to retreat LIST_SIZE " + provinces.size());
            for (Province province1 : ownProvinces) {
                Gdx.app.log("AoC", "rfStrategy retreat target is " + province1.getName() + ":" + province1.getProvinceID() + " armyNum " + armyNum / provinces.size());
                province1.updateArmy(civ.getCivID(), province1.getArmyCivID(civ.getCivID()) + (armyNum / provinces.size()));
            }
            return;
        }
        if (!provinces.isEmpty()) {
            Gdx.app.log("AoC", "rfStrategy try to retreat LIST_SIZE " + provinces.size());
            for (Province province1 : provinces) {
                Gdx.app.log("AoC", "rfStrategy retreat target is " + province1.getName() + ":" + province1.getProvinceID() + " armyNum " + armyNum / provinces.size());
                province1.updateArmy(civ.getCivID(), province1.getArmyCivID(civ.getCivID()) + (armyNum / provinces.size()));
            }
            return;
        }
        Gdx.app.log("AoC", "rfStrategy NOWHERE to retreat,all soldiers dead!");

    }

    protected final boolean isEnabledTechBonus() {
        return configInstance.isTechAddBonus;
    }

    protected final float getAttackersBonusFromTechnology2(int nCivID) {
        if (isEnabledTechBonus()) {
            return Math.min(CFG.game.getCiv(nCivID).getTechnologyLevel() * configInstance.techBonusMulBase, configInstance.techBonusLimit);
        }
        return 0f;
    }

    protected final float getDefenseBonusFromTechnology2(int nCivID) {
        if (nCivID > 0 && isEnabledTechBonus()) {
            return Math.min(CFG.game.getCiv(nCivID).getTechnologyLevel() * configInstance.techBonusMulBase * 1.75f, configInstance.techBonusLimit * 1.75f);
        }
        return 0.0f;
    }

    public void retreatOld(int civID, int provinceID, int armyNum) {
        Civilization civ = CFG.game.getCiv(civID);
        Province province = CFG.game.getProvince(provinceID);
        Gdx.app.log("AoC", "rfStrategy retreat1 name " + province.getName() + " id " + province.getProvinceID() + " size " + province.getNeighboringProvincesSize());
        for (int i = 1; i < province.getNeighboringProvincesSize(); i++) {
            int i2 = i - 1;
            Province province_n = CFG.game.getProvince(province.getNeighboringProvinces(i2));
            Gdx.app.log("AoC", "rfStrategy retreat name " + province_n.getName() + " id " + province_n.getProvinceID());
            if (province_n.getSeaProvince()) {
                continue;
            }
            if (province_n.getCivID() == civ.getCivID() || CFG.game.getCivsAreAllied(civID, province_n.getCivID()) || (configInstance.allowsVassalRetreatToSuzerain && CFG.game.getCiv(civID).getPuppetOfCivID() == province_n.getCivID()) || CFG.game.getCiv(province_n.getCivID()).getPuppetOfCivID() == civID || CFG.game.getMilitaryAccess(province_n.getCivID(), civ.getCivID()) > 0) {
                province_n.updateArmy(civ.getCivID(), province_n.getArmyCivID(civ.getCivID()) + armyNum);
                Gdx.app.log("AoC", "rfStrategy suc retreat name " + province_n.getName() + " id " + province_n.getProvinceID());
                return;
            }
        }
    }

    //幽灵军队修复
    public void checkPhantomArmy(int ProvinceID) {
        if (!configInstance.isPatchPhantomArmy) return;
        Gdx.app.log("AoC", "rfStrategy try to kill phantom army");
        Province province = CFG.game.getProvince(ProvinceID);
        List<Province_Army> ProvinceArmies = CFG.game.getProvince(ProvinceID).saveProvinceData.lArmies;
        ArrayList<Integer> civs = new ArrayList<>();
        ArrayList<Province_Army> armies = new ArrayList<>();
        boolean phantomExists = false;
        for (Province_Army army : ProvinceArmies) {
            if (!civs.contains(army.getCivID())) {
                armies.add(army);
                civs.add(army.getCivID());
            } else {
                phantomExists = true;
            }
        }
        if (!phantomExists) return;
        for (Integer civID : civs) {
            province.removeArmy(civID);
        }
        for (Province_Army army2 : armies) {
            province.updateArmy(army2.getCivID(), army2.getArmy());
        }
    }

    public Image getReportImage(boolean isVictory,int year){
        if(!isReportImageInit){
            loadReportImage();
        }
        if(isVictory){
            for(int i = 0;i < victoryImage.size();i++){
                reportImage image = victoryImage.get(i);
                if(image.Year == year){
                    return image.image;
                }
            }
            for(int i = 0;i < victoryImage.size();i++){
                reportImage image = victoryImage.get(i);
                if(image.Year == -9999){
                    return image.image;
                }
            }
        }else{
            for(int i = 0;i < failureImage.size();i++){
                reportImage image = failureImage.get(i);
                if(image.Year == year){
                    return image.image;
                }
            }
            for(int i = 0;i < failureImage.size();i++){
                reportImage image = failureImage.get(i);
                if(image.Year == -9999){
                    return image.image;
                }
            }
        }
        return new Image(new Texture(Gdx.files.internal("UI/PIX")));
    }
}

class rfStrategyConfigData {
    public int recruitTurns;
    public boolean isTacticsAddWarFieldWidth; //Rainfall Research的Tactics点数是否增加战宽
    public boolean isPatchPhantomArmy;
    public int addWarFieldWidthEachTactics; //Rainfall Research每一Tactics点数增加多少战宽（当"isTacticsAddWarFieldWidth"为false时，此值无效。）
    public float lossRate; //损失率
    public boolean isTechAddBonus; //是否启用科技对战斗的加成
    public boolean allowsVassalRetreatToSuzerain; //是否允许附庸国军队撤离到宗主国领土
    public int baseWarFieldWidth;//基础战宽
    public int addWarFieldWidthEachProvince; //每多一路进攻增加的战宽
    public float techBonusLimit; //限制科技对战斗的加成。（守方在该数值上×1.75。）
    public float techBonusMulBase; //科技对战斗加成的倍率。
    public boolean isUFStyleRetreat; //Ultraforge 风格的撤退方案
}

class reportImage{
    int Year;
    boolean isVictory;
    Image image;
}