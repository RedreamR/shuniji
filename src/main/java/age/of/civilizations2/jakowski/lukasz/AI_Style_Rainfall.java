package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;

public class AI_Style_Rainfall extends AI_Style  {
    @Override
    protected boolean canRecruit(int nCivID, int nProvinceID){
        return false;
    }
    @Override
    protected boolean canMoveAndRecruit(int nCivID) {
        return false;
    }

    @Override
    protected void moveAtWar_Recruit(int nCivID, List<AI_ProvinceInfo_War> sortedFrontProvinces, List<Integer> lFrontIDsWithArmies, boolean forSeaInvasion){
        return;
    }

    protected void quickRecruit(int nCivID){
        Civilization civilization = CFG.game.getCiv(nCivID);
        ArrayList<Province> provinces = new ArrayList<>();
        for(Integer integer : civilization.lProvinces){
            Gdx.app.log("AoC","Found province "+integer);
            Province province1 = CFG.game.getProvince(integer);
            if(province1.getCivID() == nCivID) {
                Gdx.app.log("AoC","Found2 province "+integer);
                provinces.add(province1);
            }
        }
        provinces.sort(new Comparator<Province>() {
            @Override
            public int compare(Province o1, Province o2) {
                if (CFG.gameAction.getRecruitableArmy(o1.getProvinceID()) > (CFG.gameAction.getRecruitableArmy(o2.getProvinceID()))) {
                    return -1;
                } else if (CFG.gameAction.getRecruitableArmy(o1.getProvinceID()) > (CFG.gameAction.getRecruitableArmy(o2.getProvinceID()))) {
                    return 1;
                }else {
                    return 0;
                }
            }
            });
        int recruitCounter = 0;
        for(Province province:provinces){
            if(recruitCounter > 4){
                break;
            }
            recruitCounter++;
            Gdx.app.log("AoC","recruit at "+province.getProvinceID()+" recruitable"+getRecruitableArmy(province.getProvinceID(),province.getCivID()));
            boolean status = CFG.game.getCiv(province.getCivID()).recruitArmy(province.getProvinceID(),getRecruitableArmy(province.getProvinceID(),province.getCivID()));
            Gdx.app.log("AoC","RECRUIT STATUS "+status);
        }
    }
}
