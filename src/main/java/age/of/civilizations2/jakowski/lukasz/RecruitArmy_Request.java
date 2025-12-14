//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;

class RecruitArmy_Request {
    private int iArmy;
    private int iProvinceID;
    private int iArmyWidth = 0;
    public int iRemainTurns;
    public int iFirstArmy;
    protected RecruitArmy_Request(int iProvinceID, int iArmy) {
        //Gdx.app.log("AoC","Recruited at "+CFG.game.getProvince(iProvinceID).getProvinceID()+" C"+CFG.game.getCiv(CFG.game.getProvince(iProvinceID).getCivID()));
        this.iProvinceID = iProvinceID;
        this.iRemainTurns = rfStrategy.INSTANCE.configInstance.recruitTurns;
        this.setArmy(iArmy);
        this.iFirstArmy = iArmy;
    }

    protected final int getArmy() {
        return this.iArmy;
    }

    protected final void setArmy(int iArmy) {
        this.iArmy = iArmy;

        try {
            CFG.glyphLayout.setText(CFG.fontArmy, iArmy+"-"+iRemainTurns);
            this.iArmyWidth = (int)CFG.glyphLayout.width;
        } catch (NullPointerException var3) {
            NullPointerException ex = var3;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }

    }

    protected final int getProvinceID() {
        return this.iProvinceID;
    }

    protected final void setProvinceID(int iProvinceID) {
        this.iProvinceID = iProvinceID;
    }

    protected final int getArmyWidth() {
        return this.iArmyWidth;
    }
}
