package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Json;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class rfPolitics {
    public static rfPolitics INSTANCE = new rfPolitics();
    public static rfPoliticsConfigData configData = loadConfig();


    public static rfPoliticsConfigData loadConfig(){
        Json json2 = new Json();
        json2.setElementType(rfPoliticsConfigData.class,"categories", PoliticCategoryConfigData.class);
        json2.setElementType(PoliticCategoryConfigData.class,"politics", PoliticConfigData.class);
        json2.setElementType(PoliticConfigData.class,"bonuses", PoliticBonusConfigData.class);
        Gdx.app.log("AoC",json2.prettyPrint(json2.toJson(buildDefaultConfig())));
        try{
            Gdx.app.log("AoC","rfPolitics tryToLoadConfig");
            Json json = new Json();
            json.setElementType(rfPoliticsConfigData.class,"categories", PoliticCategoryConfigData.class);
            json.setElementType(PoliticCategoryConfigData.class,"politics", PoliticConfigData.class);
            json.setElementType(PoliticConfigData.class,"bonuses", PoliticBonusConfigData.class);
            FileHandle fileHandle = Gdx.files.internal("Rainfall/rfPolitics.json");
            return json.fromJson(rfPoliticsConfigData.class,fileHandle);
        }catch(Exception e){
            Gdx.app.log("AoC","rfPolitics LOAD CONFIG FAIL!",e);
            rfPoliticsConfigData config = buildDefaultConfig();
            Gdx.app.log("AoC","rfPolitics loadDefaultConfig");
            return config;
        }
    }
    public static rfPoliticsConfigData buildDefaultConfig(){
        rfPoliticsConfigData data1 = new rfPoliticsConfigData();
        PoliticCategoryConfigData data2 = new PoliticCategoryConfigData();
        data2.name = "test";
        //1
        PoliticConfigData data3 = new PoliticConfigData();
        data3.name = "1";
        PoliticBonusConfigData data4 = new PoliticBonusConfigData();
        data4.type = "AttackBonus";
        data4.value = 1f;
        data3.bonuses.add(data4);
        data2.politics.add(data3);
        //2
        data3 = new PoliticConfigData();
        data3.name = "2";
        data4 = new PoliticBonusConfigData();
        data4.type = "AttackBonus";
        data4.value = 2f;
        data3.bonuses.add(data4);
        data2.politics.add(data3);
        //3
        data3 = new PoliticConfigData();
        data3.name = "3";
        data4 = new PoliticBonusConfigData();
        data4.type = "AttackBonus";
        data4.value = 3f;
        data3.bonuses.add(data4);
        data2.politics.add(data3);
        //4
        data3 = new PoliticConfigData();
        data3.name = "4";
        data4 = new PoliticBonusConfigData();
        data4.type = "AttackBonus";
        data4.value = 4f;
        data3.bonuses.add(data4);
        data2.politics.add(data3);
        data1.categories.add(data2);
        return data1;
    }

    public synchronized void applyPolitics(String politicStr,Save_Civ_GameData gameData){
        String category = politicStr.split("#")[0];
        String politic = politicStr.split("#")[1];
        Gdx.app.log("AoC","1:"+politicStr+" 2:"+category+" 3:"+politic);
        PoliticConfigData politicInstance = null;
        PoliticCategoryConfigData categoryInstance = null;
        for(PoliticCategoryConfigData category2 : configData.categories){
            if(category2.name.equals(category)){
                categoryInstance = category2;
            }
        }
        if(categoryInstance == null){
            return;
        }
        for(PoliticConfigData politicConfigData : categoryInstance.politics){
            if(politicConfigData.name.equals(politic)){
                politicInstance = politicConfigData;
            }
        }
        if(politicInstance == null){
            return;
        }
        Iterator<String> iterator = gameData.politicsList.iterator();
        while (iterator.hasNext()){
            String targetPoliticStr = iterator.next();
            boolean shouldRemove = false;
            if(targetPoliticStr.startsWith(category+"#")){
                shouldRemove = true;
                String targetPolitic = targetPoliticStr.split("#")[1];
                for(PoliticConfigData data:categoryInstance.politics){
                    if(data.name.equals(targetPolitic)){
                        Gdx.app.log("AoC","Politic Name:"+data.name);
                        for(PoliticBonusConfigData bonus:data.bonuses){
                            switch (bonus.type){
                                case "AttackBonus":
                                    gameData.fModifier_AttackBonus -= bonus.value;
                                    break;
                                case "DefenseBonus":
                                    gameData.fModifier_DefenseBonus -= bonus.value;
                                    break;
                                case "PopGrowth":
                                    gameData.fModifier_PopGrowth -= bonus.value;
                                    break;
                                case "EconomyGrowth":
                                    gameData.fModifier_EconomyGrowth -= bonus.value;
                                    break;
                                case "MilitaryUpKeep":
                                    gameData.fModifier_MilitaryUpkeep -= bonus.value;
                                    break;
                                case "IncomeTaxation":
                                    gameData.fModifier_IncomeTaxation -= bonus.value;
                                    break;
                                case "Research":
                                    gameData.fModifier_Research -= bonus.value;
                                    break;
                            }
                        }
                    }
                }
            }
            if(shouldRemove){
                iterator.remove();
            }
        }
        for(PoliticBonusConfigData bonus:politicInstance.bonuses){
            switch (bonus.type){
                case "AttackBonus":
                    gameData.fModifier_AttackBonus += bonus.value;
                    break;
                case "DefenseBonus":
                    gameData.fModifier_DefenseBonus += bonus.value;
                    break;
                case "PopGrowth":
                    gameData.fModifier_PopGrowth += bonus.value;
                    break;
                case "EconomyGrowth":
                    gameData.fModifier_EconomyGrowth += bonus.value;
                    break;
                case "MilitaryUpkeep":
                    gameData.fModifier_MilitaryUpkeep += bonus.value;
                    break;
                case "IncomeTaxation":
                    gameData.fModifier_IncomeTaxation += bonus.value;
                    break;
                case "Research":
                    gameData.fModifier_Research += bonus.value;
                    break;
            }
        }
        gameData.politicsList.add(politicStr);
    }
}
class rfPoliticsConfigData{
    Array<PoliticCategoryConfigData> categories = new Array<>();
}
class PoliticConfigData{
    String name;
    Array<PoliticBonusConfigData> bonuses = new Array<>();
}

class PoliticCategoryConfigData{
    String name;
    Array<PoliticConfigData> politics = new Array<>();
}

class PoliticBonusConfigData{
    String type;
    float value;
}