//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class Event_Outcome_BuildConstruction extends Event_Outcome {
    protected int iCivID = -1;
    protected List<Integer> lProvinces = new ArrayList();
    protected ConstructionType type;
    protected int type2;
    protected int iValue = 0;

    Event_Outcome_BuildConstruction() {
    }

    protected int getCivID() {
        return this.iCivID;
    }

    protected void setCivID(int nCivID) {
        this.iCivID = nCivID;
    }

    protected int getValue() {
        return this.iValue;
    }

    protected void setValue(int nValue) {
        this.iValue = nValue;
    }

    protected List<Integer> getProvinces() {
        return this.lProvinces;
    }

    protected void setProvinces(List<Integer> nProvinces) {
        this.lProvinces.clear();

        for(int i = 0; i < nProvinces.size(); ++i) {
            this.lProvinces.add(nProvinces.get(i));
        }

    }

    protected boolean updateCivIDAfterRemove(int nRemovedCivID) {
        if (this.iCivID == nRemovedCivID) {
            this.iCivID = -1;
            return true;
        } else {
            if (nRemovedCivID < this.iCivID) {
                --this.iCivID;
            }

            return false;
        }
    }

    protected void outcomeAction() {
            for(int i = 0; i < this.getProvinces().size(); i++) {
                //Gdx.app.log("AoC","Province "+CFG.game.getProvince(this.getProvinces().get(i)).getName());
                if (this.canMakeAction(i)) {
                    //Gdx.app.log("AoC","MAKE ACTION");
                    setBuildingLevel(type,this.getProvinces().get(i),iValue);
                }
            }

    }

    protected boolean canMakeAction(int i) {
        try {
            return !CFG.game.getProvince((Integer)this.getProvinces().get(i)).getSeaProvince() && CFG.game.getProvince((Integer)this.getProvinces().get(i)).getWasteland() < 0;
        } catch (IndexOutOfBoundsException var3) {
            return false;
        }
    }

    protected String getConditionText() {
        try {
            return CFG.langManager.get("SetConstructionLevel")+":"+type+"("+iValue+")";
        } catch (IndexOutOfBoundsException var2) {
            return CFG.langManager.get("SetConstructionLevel");
        }
    }

    protected List<MenuElement_Hover_v2_Element2> getHoverText() {
        try {
            List<MenuElement_Hover_v2_Element2> tElements = new ArrayList();
            List<MenuElement_Hover_v2_Element_Type> tData = new ArrayList();

            for(int i = 0; i < this.getProvinces().size(); ++i) {
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.langManager.get("SetConstructionLevel") + ":", CFG.COLOR_BUTTON_GAME_TEXT_ACTIVE));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(type.toString()+"("+iValue+")"+","));
                tData.add(new MenuElement_Hover_v2_Element_Type_Text(CFG.game.getProvince(this.getProvinces().get(i)).getName()));
                tElements.add(new MenuElement_Hover_v2_Element2(tData));
                tData.clear();
            }

            return tElements;
        } catch (IndexOutOfBoundsException var4) {
        } catch (NullPointerException var5) {
        }

        return new ArrayList();
    }

    protected final void editViewID() {
        rfSystem.setMyView(Menu_CreateScenario_Events_Out_BuildConstruction.class);
    }

    public void setBuildingLevel(ConstructionType type,int nProvinceID,int level){
        if(type != null){
            int nCivID = CFG.game.getProvince(nProvinceID).getCivID();
            switch (type){
                case FARM:
                    if(level > BuildingsManager.getFarm_MaxLevel()){
                        level = BuildingsManager.getFarm_MaxLevel();
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince()) {
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfFarm();
                        CFG.game.getProvince(nProvinceID).setLevelOfFarm(level);
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    break;
                case FORT:
                    if(level > BuildingsManager.getFort_MaxLevel()){
                        level = BuildingsManager.getFort_MaxLevel();
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince()) {
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfFort();
                        CFG.game.getProvince(nProvinceID).setLevelOfFort(level);
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    break;
                case PORT:
                    if(level > BuildingsManager.getPort_MaxLevel()){
                        level = BuildingsManager.getPort_MaxLevel();
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince()  && CFG.game.getProvince(nProvinceID).getNeighboringSeaProvincesSize() > 0 ) {
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfPort();
                        CFG.game.getProvince(nProvinceID).setLevelOfPort(level);
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    break;
                case TOWER:
                    if(level > BuildingsManager.getTower_MaxLevel()){
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfWatchTower();
                        level = BuildingsManager.getTower_MaxLevel();
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince() && CFG.game.getProvince(nProvinceID).getLevelOfWatchTower() < BuildingsManager.getTower_MaxLevel()) {
                        CFG.game.getProvince(nProvinceID).setLevelOfWatchTower(level);

                        for(int i = 0; i < CFG.game.getPlayersSize(); ++i) {
                            if (CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID()).getNumOfProvinces() > 0) {
                                for(int j = 0; j < CFG.game.getProvince(nProvinceID).getNeighboringProvincesSize(); ++j) {
                                    CFG.game.getProvince(CFG.game.getProvince(nProvinceID).getNeighboringProvinces(j)).updateFogOfWar(i);
                                }
                            }
                        }
                    }
                    break;
                case SUPPLY:
                    if(level > BuildingsManager.getSupply_MaxLevel()){
                        level = BuildingsManager.getSupply_MaxLevel();
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince()) {
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfSupply();
                        CFG.game.getProvince(nProvinceID).setLevelOfSupply(level);
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    break;
                case ARMOURY:
                    if(level > BuildingsManager.getArmoury_MaxLevel()){
                        level = BuildingsManager.getArmoury_MaxLevel();
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince()) {
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfArmoury();
                        CFG.game.getProvince(nProvinceID).setLevelOfArmoury(level);
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    break;
                case LIBRARY:
                    if(level > BuildingsManager.getLibrary_MaxLevel()){
                        level = BuildingsManager.getLibrary_MaxLevel();
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince()) {
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfLibrary();
                        CFG.game.getProvince(nProvinceID).setLevelOfLibrary(level);
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    break;
                case WORKSHOP:
                    if(level > BuildingsManager.getWorkshop_MaxLevel()){
                        level = BuildingsManager.getWorkshop_MaxLevel();
                    }
                    if (!CFG.game.getProvince(nProvinceID).getSeaProvince()) {
                        int currentLevel = CFG.game.getProvince(nProvinceID).getLevelOfWorkshop();
                        CFG.game.getProvince(nProvinceID).setLevelOfWorkshop(level);
                        CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed = CFG.game.getCiv(nCivID).civGameData.iNumOfBuildingsConstructed + (level - currentLevel);
                    }
                    break;
            }
        }
    }
}
