package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import team.rainfall.finality.luminosity2.annotations.Mixin;
import team.rainfall.finality.luminosity2.annotations.Overwrite;
import team.rainfall.finality.luminosity2.annotations.Shadow;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
@Mixin(mixinClass = "age.of.civilizations2.jakowski.lukasz.Game_Action")
public abstract class MixinGA {
        @Shadow
        private MoveUnits_TurnData currentMoveUnits;
        @Shadow
        private int iPlayerAttack_ShowArmyInProvinceID;
        @Shadow
        protected boolean SHOW_REPORT;

        protected final void spawnRevolution_UpdateCivData(int nCivID, int nRebelsCivID, String nRevTag) {
                try {
                        CFG.game.getCiv(nRebelsCivID).setCivTag(nRevTag);
                        Color nColor = CFG.getRandomColor();
                        CFG.game.getCiv(nRebelsCivID).setR((int) (nColor.r * 255.0F));
                        CFG.game.getCiv(nRebelsCivID).setG((int) (nColor.g * 255.0F));
                        CFG.game.getCiv(nRebelsCivID).setB((int) (nColor.b * 255.0F));
                        if (CFG.game.getCiv(nRebelsCivID).getMoney() < 100L) {
                                CFG.game.getCiv(nRebelsCivID).setMoney(100L);
                        }
                        try {
                                CFG.game.getCiv(nRebelsCivID).setCivName(CFG.langManager.get("Rebels"));
                        } catch (Exception ignored) {

                        }
                        CFG.game.getCiv(nRebelsCivID).setTechnologyLevel(
                                        CFG.game.getCiv(nCivID).getTechnologyLevel()
                                                        * (0.575F + (float) CFG.oR.nextInt(25) / 100.0F));
                        CFG.game.declareWar(nRebelsCivID, nCivID, true);
                } catch (Exception ignored) {

                }
        }

        private void turnMoves_MoveCurrentArmy() {
                Game_Action self = (Game_Action) (Object) this;
                CFG.menuManager.setVisible_InGame_Dices(false);
                if (this.currentMoveUnits.getCivID(0) != CFG.game
                                .getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID()).getCivID()
                                && this.currentMoveUnits.getCivID(0) != CFG.game.getCiv(
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getCivID())
                                                .getPuppetOfCivID()
                                && CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .getCivID() != CFG.game
                                                                .getCiv(this.currentMoveUnits.getCivID(0))
                                                                .getPuppetOfCivID()
                                && !CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .getSeaProvince()) {
                        if (CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID()).getCivID() > 0
                                        && (CFG.game.getCivsInAlliance(this.currentMoveUnits.getCivID(0),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID())
                                                        || CFG.game.getMilitaryAccess(this.currentMoveUnits.getCivID(0),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID()) > 0)) {
                                for (int i = CFG.game
                                                .getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .getCivsSize()
                                                - 1; i > 0; --i) {
                                        if (CFG.game.getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getCivID(i))) {
                                                int losses = Math.min(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getArmy(i),
                                                                this.currentMoveUnits.getMoveUnits_TotalNumOfUnits());
                                                if (losses > 0) {
                                                        int tWarID = CFG.game.getWarID(
                                                                        this.currentMoveUnits.getCivID(0), CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getCivID(i));
                                                        int tempArmy = Math.min(losses, CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(i));
                                                        if (tWarID >= 0) {
                                                                CFG.game.getWar(tWarID)
                                                                                .addCasualties(CFG.game
                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i), tempArmy);
                                                        }

                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).updateArmy(
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID(i),
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getArmy(i)
                                                                                                        - losses);

                                                        for (int j = 0; j < this.currentMoveUnits
                                                                        .getMoveUnitsSize(); ++j) {
                                                                if (this.currentMoveUnits.getMoveUnits(j)
                                                                                .getNumOfUnits() > 0) {
                                                                        tempArmy = Math.min(this.currentMoveUnits
                                                                                        .getMoveUnits(j)
                                                                                        .getNumOfUnits(), losses);
                                                                        if (tWarID >= 0) {
                                                                                CFG.game.getWar(tWarID).addCasualties(
                                                                                                this.currentMoveUnits
                                                                                                                .getCivID(j),
                                                                                                tempArmy);
                                                                        }

                                                                        this.currentMoveUnits.getMoveUnits(j)
                                                                                        .setNumOfUnits(Math
                                                                                                        .max(this.currentMoveUnits
                                                                                                                        .getMoveUnits(j)
                                                                                                                        .getNumOfUnits()
                                                                                                                        - losses,
                                                                                                                        0));
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(j)
                                                                                        .getFromProvinceID())
                                                                                        .updateArmy(this.currentMoveUnits
                                                                                                        .getCivID(j),
                                                                                                        CFG.game.getProvince(
                                                                                                                        this.currentMoveUnits
                                                                                                                                        .getMoveUnits(j)
                                                                                                                                        .getFromProvinceID())
                                                                                                                        .getArmyCivID(this.currentMoveUnits
                                                                                                                                        .getCivID(j))
                                                                                                                        - losses);
                                                                        losses -= tempArmy;
                                                                        if (losses <= 0) {
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }

                                this.turnMoves_MoveCurrentArmy_JustMove();
                        } else {
                                landAttack();
                        }
                } else if (CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                .getSeaProvince()
                                && this.seaProvinceAttackActual(this.currentMoveUnits.getCivID(0),
                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())) {
                        seaAttack();
                } else {
                        this.turnMoves_MoveCurrentArmy_JustMove();
                }

                this.currentMoveUnits = null;
        }

        private boolean turnMoves_MoveCurrentArmy_AttackResult(int toProvinceID, int numOfAttackers) {
                Game_Action self = (Game_Action) (Object) this;

                int numOfDefenders = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(toProvinceID);

                // 限制到战宽
                int wfw = rfStrategy.getWarFieldWidth(currentMoveUnits);
                if (numOfDefenders > wfw * rfStrategy.configInstance.forceDefendMul)
                        return false;
                numOfDefenders = rfStrategy.limitToTheMaxWFW(currentMoveUnits, numOfDefenders);
                numOfAttackers = rfStrategy.limitToTheMaxWFW(currentMoveUnits, numOfAttackers);

                float fDefensiveArmyModifiers = 1.0F;
                float fOffensiveArmyModifiers = 1.0F;
                fDefensiveArmyModifiers += self.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(toProvinceID);
                fOffensiveArmyModifiers += self.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(toProvinceID);
                if (fDefensiveArmyModifiers < 0.01F) {
                        fDefensiveArmyModifiers = 0.01F;
                }

                if (fOffensiveArmyModifiers < 0.01F) {
                        fOffensiveArmyModifiers = 0.01F;
                }

                return (float) numOfAttackers * fOffensiveArmyModifiers > (float) numOfDefenders
                                * fDefensiveArmyModifiers;
        }

        private void seaAttack() {
                Gdx.app.log("AoC", "SEA ATTACK");

                try {
                        Gdx.app.log("AoC", "ATTACK: 111");
                        if (this.SHOW_REPORT) {
                                CFG.reportData = new Report_Data();
                                CFG.reportData.iBattleOfProvinceID = this.currentMoveUnits.getMoveUnits(0)
                                                .getToProvinceID();
                        }

                        Gdx.app.log("AoC", "ATTACK: 222");
                        int tempNumOfUnits = 0;

                        for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                tempNumOfUnits += this.currentMoveUnits.getMoveUnits(i).getNumOfUnits();
                        }

                        Gdx.app.log("AoC", "ATTACK: 333");
                        if (this.SHOW_REPORT) {
                                CFG.reportData.iPopulationLosses = 0;
                                CFG.reportData.iEconomyLosses = 0;
                        }

                        int tempWarID;
                        Gdx.app.log("AoC", "ATTACK: 444");
                        if (this.turnMoves_MoveCurrentArmy_AttackResult_SEA(
                                        this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                        tempNumOfUnits, this.currentMoveUnits.getCivID(0))) {
                                int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_SEA(
                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                this.currentMoveUnits.getCivID(0));
                                int attackersArmy = this.currentMoveUnits.getMoveUnits(0).getNumOfUnits();
                                if (this.SHOW_REPORT) {
                                        CFG.reportData.attackersWon = true;
                                        CFG.soundsManager.playSound(CFG.soundsManager.playMoveArmy());
                                }

                                for (int i = CFG.game
                                                .getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .getCivsSize()
                                                - 1; i >= 1; --i) {
                                        if (CFG.game.getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getCivID(i))) {
                                                if (this.SHOW_REPORT) {
                                                        tempWarID = CFG.game.getWarID(this.currentMoveUnits.getCivID(0),
                                                                        CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getCivID(i));
                                                        if (tempWarID >= 0) {
                                                                CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                                this.currentMoveUnits.getCivID(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i));
                                                                CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i),
                                                                                this.currentMoveUnits.getCivID(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i));
                                                        }

                                                        CFG.reportData.lDefenders_IDs.add(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID(i));
                                                        CFG.reportData.lDefenders_Armies.add(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(i));
                                                        CFG.reportData.lDefenders_ArmiesLost.add(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(i));
                                                }

                                                CFG.game.getCiv(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getCivID(i))
                                                                .setNumOfUnits(CFG.game
                                                                                .getCiv(CFG.game
                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i))
                                                                                .getNumOfUnits()
                                                                                - CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i));
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .removeArmy_ID(i);
                                        }
                                }

                                if (this.SHOW_REPORT) {
                                        int var37 = defendersArmy;

                                        for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                                CFG.reportData.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                                                CFG.reportData.lAttackers_Armies.add(
                                                                this.currentMoveUnits.getMoveUnits(i).getNumOfUnits());
                                                CFG.reportData.lAttackers_Armies_Lost
                                                                .add(Math.min(this.currentMoveUnits.getMoveUnits(i)
                                                                                .getNumOfUnits(), var37));
                                                var37 -= this.currentMoveUnits.getMoveUnits(i).getNumOfUnits();
                                                if (var37 < 0) {
                                                        var37 = 0;
                                                }
                                        }
                                }

                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getFromProvinceID())
                                                .updateArmy(
                                                                this.currentMoveUnits.getCivID(0),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getFromProvinceID())
                                                                                .getArmyCivID(this.currentMoveUnits
                                                                                                .getCivID(0))
                                                                                - this.currentMoveUnits.getMoveUnits(0)
                                                                                                .getNumOfUnits());
                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .updateArmy(this.currentMoveUnits.getCivID(0),
                                                                attackersArmy - defendersArmy);
                                CFG.game.getCiv(this.currentMoveUnits.getCivID(0)).setNumOfUnits(
                                                CFG.game.getCiv(this.currentMoveUnits.getCivID(0)).getNumOfUnits()
                                                                - defendersArmy);
                        } else {
                                int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_SEA(
                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                this.currentMoveUnits.getCivID(0));
                                int attackersArmy = this.currentMoveUnits.getMoveUnits(0).getNumOfUnits();
                                if (this.SHOW_REPORT) {
                                        CFG.reportData.attackersWon = false;
                                        CFG.soundsManager.playSound(CFG.soundsManager.playMoveArmy());
                                }

                                int tempDefendersArmyLeft = attackersArmy;
                                boolean firstCeil = true;

                                for (int i = CFG.game
                                                .getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .getCivsSize()
                                                - 1; i >= 1; --i) {
                                        if (CFG.game.getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getCivID(i))) {
                                                float tempCurrentLosses = (float) attackersArmy
                                                                * ((float) CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getArmy(i) / (float) defendersArmy);
                                                int currentLosses = (int) (firstCeil ? Math.ceil(tempCurrentLosses)
                                                                : Math.floor(tempCurrentLosses));
                                                firstCeil = false;
                                                if (this.SHOW_REPORT) {
                                                        tempWarID = CFG.game.getWarID(this.currentMoveUnits.getCivID(0),
                                                                        CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getCivID(i));
                                                        if (tempWarID >= 0) {
                                                                CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                                this.currentMoveUnits.getCivID(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i),
                                                                                currentLosses);
                                                                CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i),
                                                                                this.currentMoveUnits.getCivID(0),
                                                                                currentLosses);
                                                        }

                                                        CFG.reportData.lDefenders_IDs.add(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID(i));
                                                        CFG.reportData.lDefenders_Armies.add(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(i));
                                                        CFG.reportData.lDefenders_ArmiesLost.add(currentLosses);
                                                }

                                                CFG.game.getCiv(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getCivID(i))
                                                                .setNumOfUnits(CFG.game.getCiv(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i))
                                                                                .getNumOfUnits() - currentLosses);
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .updateArmy(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i)
                                                                                                - currentLosses);
                                                tempDefendersArmyLeft -= currentLosses;
                                                if (tempDefendersArmyLeft < 0) {
                                                        tempDefendersArmyLeft = 0;
                                                }
                                        }
                                }

                                if (this.SHOW_REPORT) {
                                        tempDefendersArmyLeft = defendersArmy;

                                        for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                                CFG.reportData.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                                                CFG.reportData.lAttackers_Armies.add(
                                                                this.currentMoveUnits.getMoveUnits(i).getNumOfUnits());
                                                CFG.reportData.lAttackers_Armies_Lost
                                                                .add(this.currentMoveUnits.getMoveUnits(i)
                                                                                .getNumOfUnits());
                                                tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(i)
                                                                .getNumOfUnits();
                                                if (tempDefendersArmyLeft < 0) {
                                                        tempDefendersArmyLeft = 0;
                                                }
                                        }
                                }

                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getFromProvinceID())
                                                .updateArmy(
                                                                this.currentMoveUnits.getCivID(0),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getFromProvinceID())
                                                                                .getArmyCivID(this.currentMoveUnits
                                                                                                .getCivID(0))
                                                                                - this.currentMoveUnits.getMoveUnits(0)
                                                                                                .getNumOfUnits());
                                CFG.game.getCiv(this.currentMoveUnits.getCivID(0)).setNumOfUnits(
                                                CFG.game.getCiv(this.currentMoveUnits.getCivID(0)).getNumOfUnits()
                                                                - attackersArmy);
                        }

                        if (this.SHOW_REPORT) {
                                CFG.menuManager.rebuildInGame_Report();
                                this.SHOW_REPORT = false;
                        }

                        if (this.iPlayerAttack_ShowArmyInProvinceID >= 0
                                        && this.iPlayerAttack_ShowArmyInProvinceID < CFG.game.getProvincesSize()) {
                                CFG.game.getProvince(this.iPlayerAttack_ShowArmyInProvinceID)
                                                .updateFogOfWar(CFG.PLAYER_TURNID);
                        }
                } catch (IndexOutOfBoundsException | NullPointerException ex) {
                        CFG.exceptionStack(ex);
                }
        }

        protected final float getAttackersBonusFromTechnology(int nCivID) {
                return Math.min(CFG.game.getCiv(nCivID).getTechnologyLevel() * 18.0F,
                                rfStrategy.configInstance.techBonusLimit)
                                * rfStrategy.configInstance.techBonusMulBase;
        }

        protected final float getDefenseBonusFromTechnology(int nCivID) {
                return nCivID > 0
                                ? Math.min(CFG.game.getCiv(nCivID).getTechnologyLevel() * 18.0F * 1.75F,
                                                rfStrategy.configInstance.techBonusLimit * 1.75f)
                                                * rfStrategy.configInstance.techBonusMulBase
                                : 0.0F;
        }

        private void landAttack() {
                Game_Action self = (Game_Action) (Object) this;
                try {
                        Gdx.app.log("AoC", "ATTACK: 111");
                        if (CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                        .getCivID() != 0
                                        && !CFG.game.getCivsAtWar(this.currentMoveUnits.getCivID(0),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID())) {
                                int tNumOfCivs = 1;

                                for (int c = 1; c < this.currentMoveUnits.getMoveUnitsSize(); ++c) {
                                        if (this.currentMoveUnits.getCivID(0) != this.currentMoveUnits.getCivID(c)) {
                                                ++tNumOfCivs;
                                                break;
                                        }
                                }

                                if (tNumOfCivs == 1) {
                                        this.turnMoves_MoveCurrentArmy_JustMove();
                                        this.currentMoveUnits = null;
                                        return;
                                }

                                if (!CFG.game.isAlly(this.currentMoveUnits.getCivID(0),
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getCivID())) {
                                        CFG.game.declareWar(this.currentMoveUnits.getCivID(0),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(),
                                                        false);
                                }
                        }

                        if (this.SHOW_REPORT) {
                                CFG.reportData = new Report_Data();
                                CFG.reportData.iBattleOfProvinceID = this.currentMoveUnits.getMoveUnits(0)
                                                .getToProvinceID();
                        }

                        Gdx.app.log("AoC", "ATTACK: 222");
                        int tempNumOfUnits = 0;

                        for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                tempNumOfUnits += this.currentMoveUnits.getMoveUnits(i).getNumOfUnits();
                        }

                        int tempPopulationBefore = CFG.game
                                        .getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                        .getPopulationData().getPopulation();
                        int tempEconomyBefore = CFG.game
                                        .getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                        .getEconomy();
                        if (CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                        .getCivID() == 0) {
                                self.updatePopulationLosses(this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                (int) Math.min((float) tempNumOfUnits * 0.0375F,
                                                                (float) CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getPopulationData().getPopulation()
                                                                                * 0.0025F));
                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .updateProvinceEconomyLosses(tempNumOfUnits, 0.0575F);
                        } else {
                                self.updatePopulationLosses(this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                (int) Math.min(
                                                                (float) tempNumOfUnits * (0.0305F
                                                                                + 0.0065F * CFG.game.getCiv(
                                                                                                this.currentMoveUnits
                                                                                                                .getCivID(0))
                                                                                                .getTechnologyLevel()),
                                                                (float) CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getPopulationData().getPopulation()
                                                                                * 0.0025F));
                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .updateProvinceEconomyLosses(tempNumOfUnits, 0.0575F);
                        }

                        Gdx.app.log("AoC", "ATTACK: 333");
                        if (this.SHOW_REPORT) {
                                CFG.reportData.iPopulationLosses = tempPopulationBefore
                                                - CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getPopulationData().getPopulation();
                                CFG.reportData.iEconomyLosses = tempEconomyBefore
                                                - CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getEconomy();
                        }

                        int tempWarID = CFG.game.getWarID(this.currentMoveUnits.getCivID(0),
                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .getCivID());
                        CFG.game.updateWarStatistics(tempWarID, this.currentMoveUnits.getCivID(0),
                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .getCivID(),
                                        tempPopulationBefore - CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getPopulationData().getPopulation(),
                                        tempEconomyBefore - CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getEconomy());
                        Gdx.app.log("AoC", "ATTACK: 444");
                        if (this.turnMoves_MoveCurrentArmy_AttackResult(
                                        this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                        tempNumOfUnits)) {
                                Gdx.app.log("AoC", "WON: 111");
                                int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(
                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID());
                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .setWasAttacked(2);
                                Gdx.app.log("AoC", "WONBEFORE: attackersArmy: " + tempNumOfUnits);
                                Gdx.app.log("AoC", "WONBEFORE: defendersArmy: " + defendersArmy);
                                int startDefendersArmy = defendersArmy;
                                // 还活着的守方总军队
                                float f = (1.0F
                                                + this.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                -
                                                self.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID()));
                                int aliveDefendersArmy = (int) (Math
                                                .max(defendersArmy - rfStrategy.getWarFieldWidth(this.currentMoveUnits),
                                                                0)
                                                + startDefendersArmy * (1 - rfStrategy.configInstance.lossRate) * f);

                                // int defendersArmy0 = (int) Math.ceil((float) defendersArmy * f *
                                // rfStrategy.configInstance.lossRate);
                                // 攻方军队损失
                                float f_atk = (1.0F
                                                + this.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                - self.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID()));
                                defendersArmy = (int) Math.ceil(
                                                (float) rfStrategy.limitToTheMaxWFW(currentMoveUnits, defendersArmy) *
                                                                f_atk);
                                int atk_armyAlive = (int) ((tempNumOfUnits - defendersArmy)
                                                * rfStrategy.configInstance.lossRate);

                                Gdx.app.log("AoC", "WON: attackersArmy: " + tempNumOfUnits);
                                Gdx.app.log("AoC", "WON: defendersArmy: " + defendersArmy);
                                CFG.game.updateWarStatistics_Casualties(tempWarID, this.currentMoveUnits.getCivID(0),
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getCivID(0),
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getArmy(0));
                                Gdx.app.log("AoC", "WON: 222");
                                if (this.SHOW_REPORT) {
                                        CFG.reportData.attackersWon = true;
                                        CFG.reportData.lDefenders_IDs.add(
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(0));
                                        CFG.reportData.lDefenders_Armies.add(
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getArmy(0));
                                        CFG.reportData.lDefenders_ArmiesLost.add((int) (aliveDefendersArmy
                                                        * (float) CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(0)
                                                        / startDefendersArmy));
                                        CFG.soundsManager.playSound(CFG.soundsManager.playMoveArmy());
                                }

                                CFG.game.getCiv(
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getCivID(0))
                                                .setNumOfUnits(CFG.game
                                                                .getCiv(CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID(0))
                                                                .getNumOfUnits()
                                                                - CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getArmy(0));
                                rfStrategy.retreat(
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getCivID(0),
                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                (int) (aliveDefendersArmy * (float) CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getArmy(0)
                                                                / startDefendersArmy));
                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .updateArmy(0);
                                Gdx.app.log("AoC", "WON: 333");
                                int i = 1;

                                for (int iBreak = 0; i < CFG.game
                                                .getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .getCivsSize() && iBreak < 50; ++iBreak) {
                                        if ((int) CFG.game.getCivRelation_OfCivB(this.currentMoveUnits.getCivID(0),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .getCivID(i)) != -100
                                                        && !CFG.game.isAlly(this.currentMoveUnits.getCivID(0),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(i))) {
                                                CFG.game.declareWar(this.currentMoveUnits.getCivID(0), CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getCivID(i),
                                                                false);
                                        }

                                        CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                        this.currentMoveUnits.getCivID(0),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(i),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getArmy(i));
                                        if (this.SHOW_REPORT && (CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getArmy(i) > 0
                                                        || CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .getCivsSize() == 1)) {
                                                int alive = (int) (aliveDefendersArmy * (float) CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getArmy(i)
                                                                / startDefendersArmy);
                                                alive = Math.max(alive, 0);
                                                CFG.reportData.lDefenders_IDs.add(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getCivID(i));
                                                CFG.reportData.lDefenders_Armies.add(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getArmy(i));
                                                CFG.reportData.lDefenders_ArmiesLost.add(alive);

                                        }

                                        CFG.game.getCiv(
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(i))
                                                        .setNumOfUnits(CFG.game.getCiv(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID(i))
                                                                        .getNumOfUnits()
                                                                        - CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getArmy(i));
                                        rfStrategy.retreat(
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(i),
                                                        this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                        (int) (aliveDefendersArmy * (float) CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(i)
                                                                        / startDefendersArmy));

                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .updateArmy(
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID()).getCivID(i),
                                                                        0);
                                }

                                Gdx.app.log("AoC", "WON: 444");
                                List<Integer> tempAttackersCivID = new ArrayList<>();
                                List<Integer> tempAttackersArmy = new ArrayList<>();

                                for (i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                        boolean tempAdd = true;

                                        for (int j = 0; j < tempAttackersCivID.size(); ++j) {
                                                if (tempAttackersCivID.get(j) == this.currentMoveUnits.getCivID(i)) {
                                                        tempAdd = false;
                                                        tempAttackersArmy.set(j,
                                                                        tempAttackersArmy.get(j) + this.currentMoveUnits
                                                                                        .getMoveUnits(i)
                                                                                        .getNumOfUnits());
                                                        break;
                                                }
                                        }

                                        if (tempAdd) {
                                                tempAttackersCivID.add(this.currentMoveUnits.getCivID(i));
                                                tempAttackersArmy.add(
                                                                this.currentMoveUnits.getMoveUnits(i).getNumOfUnits());
                                        }

                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(i).getFromProvinceID())
                                                        .updateArmy(
                                                                        this.currentMoveUnits.getCivID(i),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(i)
                                                                                        .getFromProvinceID())
                                                                                        .getArmyCivID(this.currentMoveUnits
                                                                                                        .getCivID(i))
                                                                                        - this.currentMoveUnits
                                                                                                        .getMoveUnits(i)
                                                                                                        .getNumOfUnits());
                                }

                                Gdx.app.log("AoC", "WON: 555");
                                if (tempAttackersCivID.size() > 1) {
                                        Gdx.app.log("AoC", "WON: 666A");
                                        i = 0;

                                        for (int iSize = tempAttackersCivID.size(); i < iSize - 1; ++i) {
                                                int tempBiggestArmyID = i;

                                                for (int j = i + 1; j < iSize; ++j) {
                                                        if (tempAttackersArmy.get(tempBiggestArmyID) < tempAttackersArmy
                                                                        .get(j)) {
                                                                tempBiggestArmyID = j;
                                                        }
                                                }

                                                if (tempBiggestArmyID != i) {
                                                        int tempC = tempAttackersCivID.get(i);
                                                        int tempA = tempAttackersArmy.get(i);
                                                        tempAttackersCivID.set(i,
                                                                        tempAttackersCivID.get(tempBiggestArmyID));
                                                        tempAttackersArmy.set(i,
                                                                        tempAttackersArmy.get(tempBiggestArmyID));
                                                        tempAttackersCivID.set(tempBiggestArmyID, tempC);
                                                        tempAttackersArmy.set(tempBiggestArmyID, tempA);
                                                }
                                        }

                                        CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(0),
                                                        tempAttackersCivID.get(0),
                                                        tempAttackersArmy.get(0) - (int) Math.ceil(
                                                                        (float) tempAttackersArmy.get(0)
                                                                                        / (float) tempNumOfUnits
                                                                                        * (float) atk_armyAlive));
                                        if (this.SHOW_REPORT) {
                                                CFG.reportData.lAttackers_IDs.add(tempAttackersCivID.get(0));
                                                CFG.reportData.lAttackers_Armies.add(tempAttackersArmy.get(0));
                                                CFG.reportData.lAttackers_Armies_Lost
                                                                .add(tempAttackersArmy.get(0) - (int) Math.ceil(
                                                                                (float) tempAttackersArmy.get(0)
                                                                                                / (float) tempNumOfUnits
                                                                                                * (float) atk_armyAlive));
                                        }

                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .updateArmy(
                                                                        (int) Math.ceil((double) tempAttackersArmy
                                                                                        .get(0) / tempNumOfUnits
                                                                                        * atk_armyAlive));
                                        CFG.game.getCiv(tempAttackersCivID.get(0))
                                                        .setNumOfUnits(CFG.game.getCiv(tempAttackersCivID.get(0))
                                                                        .getNumOfUnits()
                                                                        - Math.min(tempAttackersArmy.get(0),
                                                                                        tempAttackersArmy.get(0)
                                                                                                        - (int) Math.ceil(
                                                                                                                        (float) tempAttackersArmy
                                                                                                                                        .get(0)
                                                                                                                                        / (float) tempNumOfUnits
                                                                                                                                        * (float) atk_armyAlive)));

                                        for (i = 1; i < tempAttackersCivID.size(); ++i) {
                                                if ((int) CFG.game.getCivRelation_OfCivB(tempAttackersCivID.get(i),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID(0)) != -100
                                                                && !CFG.game.isAlly(tempAttackersCivID.get(i),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(0))) {
                                                        CFG.game.declareWar(tempAttackersCivID.get(i), CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID(0),
                                                                        false);
                                                }

                                                CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID(0),
                                                                tempAttackersCivID.get(i),
                                                                tempAttackersArmy.get(i) - (int) Math
                                                                                .floor((float) tempAttackersArmy.get(i)
                                                                                                / (float) tempNumOfUnits
                                                                                                * (float) atk_armyAlive));
                                                if (this.SHOW_REPORT) {
                                                        CFG.reportData.lAttackers_IDs.add(tempAttackersCivID.get(i));
                                                        CFG.reportData.lAttackers_Armies.add(tempAttackersArmy.get(i));
                                                        CFG.reportData.lAttackers_Armies_Lost
                                                                        .add(tempAttackersArmy.get(i) - (int) Math
                                                                                        .floor(tempAttackersArmy.get(i)
                                                                                                        / (float) tempNumOfUnits
                                                                                                        * atk_armyAlive));
                                                }

                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .updateArmy(tempAttackersCivID.get(i), (int) Math
                                                                                .floor((float) tempAttackersArmy.get(i)
                                                                                                / (float) tempNumOfUnits
                                                                                                * (float) atk_armyAlive));
                                                CFG.game.getCiv(tempAttackersCivID.get(i))
                                                                .setNumOfUnits(CFG.game
                                                                                .getCiv(tempAttackersCivID.get(i))
                                                                                .getNumOfUnits()
                                                                                - Math.min(tempAttackersArmy.get(i),
                                                                                                tempAttackersArmy.get(i)
                                                                                                                - (int) Math.floor(
                                                                                                                                (float) tempAttackersArmy
                                                                                                                                                .get(i)
                                                                                                                                                / (float) tempNumOfUnits
                                                                                                                                                * (float) atk_armyAlive)));
                                        }

                                        if (CFG.game.getProvince(
                                                        this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .getTrueOwnerOfProvince() > 0
                                                        && CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID())
                                                                        .getIdeologyID()).REVOLUTIONARY) {
                                                if (CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getTrueOwnerOfProvince() != this.currentMoveUnits
                                                                                .getCivID(0)
                                                                && !CFG.game.getCivsAtWar(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getTrueOwnerOfProvince(),
                                                                                this.currentMoveUnits.getCivID(0))) {
                                                        i = CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .getArmy(0);
                                                        int tArmyTrueOwner = CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmyCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince());
                                                        int tTrueOwner = CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getTrueOwnerOfProvince();
                                                        CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(0));
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .setCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                                        true);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).updateArmy(0);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(tTrueOwner, tArmyTrueOwner);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(this.currentMoveUnits.getCivID(0),
                                                                                        i);
                                                } else {
                                                        CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(0));
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .setCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                                        true);
                                                }
                                                if (this.currentMoveUnits.getMoveUnits(0).getToProvinceID() == CFG.game
                                                                .getActiveProvinceID()) {
                                                        self.updateInGame_ProvinceInfo();
                                                }
                                        } else if (CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getTrueOwnerOfProvince() >= 1
                                                        && CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .getTrueOwnerOfProvince() != tempAttackersCivID
                                                                                        .get(0)) {
                                                if (!CFG.game.getCivsAtWar(
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getTrueOwnerOfProvince(),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID())
                                                                || !CFG.game.getCivsAreAllied(tempAttackersCivID.get(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getTrueOwnerOfProvince())
                                                                                && CFG.game
                                                                                                .getCiv(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince())
                                                                                                .getPuppetOfCivID() != tempAttackersCivID
                                                                                                                .get(0)
                                                                                && !CFG.game.getCivsAreAllied(
                                                                                                CFG.game.getCiv(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince())
                                                                                                                .getPuppetOfCivID(),
                                                                                                tempAttackersCivID
                                                                                                                .get(0))
                                                                                && CFG.game.getCiv(tempAttackersCivID
                                                                                                .get(0))
                                                                                                .getPuppetOfCivID() != CFG.game
                                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                                .getMoveUnits(0)
                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince()
                                                                                && !CFG.game.getCivsAreAllied(
                                                                                                CFG.game.getCiv(tempAttackersCivID
                                                                                                                .get(0))
                                                                                                                .getPuppetOfCivID(),
                                                                                                CFG.game.getProvince(
                                                                                                                this.currentMoveUnits
                                                                                                                                .getMoveUnits(0)
                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince())) {
                                                        // TODO:CHECK REDEFINED PROBLEM
                                                        for (i = 0; i < CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCore()
                                                                        .getCivsSize(); ++i) {
                                                                if (CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCore()
                                                                                .getCivID(i) == tempAttackersCivID
                                                                                                .get(0)) {
                                                                        CFG.game.updateWarStatistics_ConqueredProvinces(
                                                                                        tempWarID,
                                                                                        tempAttackersCivID.get(0),
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID(0));
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .setCivID(tempAttackersCivID
                                                                                                        .get(0), true);
                                                                        i = 1;
                                                                        if (this.currentMoveUnits.getMoveUnits(0)
                                                                                        .getToProvinceID() == CFG.game
                                                                                                        .getActiveProvinceID()) {
                                                                                self.updateInGame_ProvinceInfo();
                                                                        }
                                                                        break;
                                                                }
                                                        }

                                                        if (i != 1) {
                                                                // TODO:CHECK REDEFINED PROBLEM
                                                                for (i = 0; i < CFG.game
                                                                                .getProvince(this.currentMoveUnits
                                                                                                .getMoveUnits(0)
                                                                                                .getToProvinceID())
                                                                                .getCore()
                                                                                .getCivsSize(); ++i) {
                                                                        if (CFG.game.getCivsAtWar(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getCore().getCivID(i),
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID())
                                                                                        && (CFG.game.getCivsAreAllied(
                                                                                                        tempAttackersCivID
                                                                                                                        .get(0),
                                                                                                        CFG.game.getProvince(
                                                                                                                        this.currentMoveUnits
                                                                                                                                        .getMoveUnits(0)
                                                                                                                                        .getToProvinceID())
                                                                                                                        .getCore()
                                                                                                                        .getCivID(i))
                                                                                                        || CFG.game
                                                                                                                        .getCiv(CFG.game.getProvince(
                                                                                                                                        this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                                        .getCore()
                                                                                                                                        .getCivID(i))
                                                                                                                        .getPuppetOfCivID() == tempAttackersCivID
                                                                                                                                        .get(0)
                                                                                                        || CFG.game
                                                                                                                        .getCivsAreAllied(
                                                                                                                                        CFG.game.getCiv(CFG.game
                                                                                                                                                        .getProvince(this.currentMoveUnits
                                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                                        .getToProvinceID())
                                                                                                                                                        .getCore()
                                                                                                                                                        .getCivID(i))
                                                                                                                                                        .getPuppetOfCivID(),
                                                                                                                                        tempAttackersCivID
                                                                                                                                                        .get(0))
                                                                                                        || CFG.game.getCiv(
                                                                                                                        tempAttackersCivID
                                                                                                                                        .get(0))
                                                                                                                        .getPuppetOfCivID() == CFG.game
                                                                                                                                        .getProvince(this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                                        .getCore()
                                                                                                                                        .getCivID(i)
                                                                                                        || CFG.game.getCivsAreAllied(
                                                                                                                        CFG.game.getCiv(tempAttackersCivID
                                                                                                                                        .get(0))
                                                                                                                                        .getPuppetOfCivID(),
                                                                                                                        CFG.game.getProvince(
                                                                                                                                        this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                                        .getCore()
                                                                                                                                        .getCivID(i)))) {
                                                                                int tArmy = CFG.game
                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(0);
                                                                                int tArmyTrue = CFG.game
                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmyCivID(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince());
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .updateArmy(0);
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .updateArmy(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince(),
                                                                                                                0);
                                                                                CFG.game.updateWarStatistics_ConqueredProvinces(
                                                                                                tempWarID, CFG.game
                                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                                .getMoveUnits(0)
                                                                                                                                .getToProvinceID())
                                                                                                                .getCore()
                                                                                                                .getCivID(i),
                                                                                                CFG.game.getProvince(
                                                                                                                this.currentMoveUnits
                                                                                                                                .getMoveUnits(0)
                                                                                                                                .getToProvinceID())
                                                                                                                .getCivID(0));
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .setCivID(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getCore()
                                                                                                                .getCivID(i),
                                                                                                                true);
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .updateArmy(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince(),
                                                                                                                tArmyTrue);
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .updateArmy(this.currentMoveUnits
                                                                                                                .getCivID(0),
                                                                                                                tArmy);
                                                                                i = 1;
                                                                                if (this.currentMoveUnits
                                                                                                .getMoveUnits(0)
                                                                                                .getToProvinceID() == CFG.game
                                                                                                                .getActiveProvinceID()) {
                                                                                        self.updateInGame_ProvinceInfo();
                                                                                }
                                                                                break;
                                                                        }
                                                                }
                                                        }

                                                        if (i != 1) {
                                                                CFG.game.updateWarStatistics_ConqueredProvinces(
                                                                                tempWarID, tempAttackersCivID.get(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(0));
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .setCivID(tempAttackersCivID.get(0),
                                                                                                true);
                                                                if (this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID() == CFG.game
                                                                                                .getActiveProvinceID()) {
                                                                        self.updateInGame_ProvinceInfo();
                                                                }
                                                        }
                                                } else {
                                                        i = CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .getArmy(0);
                                                        int tArmyTrue = CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmyCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince());
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).updateArmy(0);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(), 0);
                                                        CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(0));
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .setCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                                        true);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                                        tArmyTrue);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(this.currentMoveUnits.getCivID(0),
                                                                                        i);
                                                        if (this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID() == CFG.game
                                                                                        .getActiveProvinceID()) {
                                                                self.updateInGame_ProvinceInfo();
                                                        }
                                                }
                                        } else {
                                                CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                tempAttackersCivID.get(0), CFG.game
                                                                                .getProvince(this.currentMoveUnits
                                                                                                .getMoveUnits(0)
                                                                                                .getToProvinceID())
                                                                                .getCivID(0));
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .setCivID(tempAttackersCivID.get(0), true);
                                                if (this.currentMoveUnits.getMoveUnits(0).getToProvinceID() == CFG.game
                                                                .getActiveProvinceID()) {
                                                        self.updateInGame_ProvinceInfo();
                                                }
                                        }

                                        Gdx.app.log("AoC", "WON: 777A END");
                                } else {
                                        Gdx.app.log("AoC", "WON: 666B");
                                        int tempDefendersArmyLeft = defendersArmy;

                                        for (i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                                CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID(0),
                                                                this.currentMoveUnits.getCivID(i),
                                                                Math.min(this.currentMoveUnits.getMoveUnits(i)
                                                                                .getNumOfUnits(),
                                                                                tempDefendersArmyLeft));
                                                tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(i)
                                                                .getNumOfUnits();
                                                if (tempDefendersArmyLeft < 0) {
                                                        tempDefendersArmyLeft = 0;
                                                }
                                        }

                                        if (this.SHOW_REPORT) {
                                                tempDefendersArmyLeft = defendersArmy;

                                                for (i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                                        CFG.reportData.lAttackers_IDs
                                                                        .add(this.currentMoveUnits.getCivID(i));
                                                        CFG.reportData.lAttackers_Armies.add(this.currentMoveUnits
                                                                        .getMoveUnits(i).getNumOfUnits());
                                                        CFG.reportData.lAttackers_Armies_Lost.add(Math
                                                                        .min(this.currentMoveUnits.getMoveUnits(i)
                                                                                        .getNumOfUnits(),
                                                                                        tempDefendersArmyLeft));
                                                        tempDefendersArmyLeft -= this.currentMoveUnits.getMoveUnits(i)
                                                                        .getNumOfUnits();
                                                        if (tempDefendersArmyLeft < 0) {
                                                                tempDefendersArmyLeft = 0;
                                                        }
                                                }
                                        }

                                        Gdx.app.log("AoC", "WON: 777B");
                                        Gdx.app.log("AoC", "WON: 777B: attackersArmy: " + tempNumOfUnits);
                                        Gdx.app.log("AoC", "WON: 777B: defendersArmy: " + defendersArmy);
                                        Gdx.app.log("AoC", "WON: 777B: FROM ARMY: " + CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getFromProvinceID())
                                                        .getArmy(0));
                                        Gdx.app.log("AoC", "WON: 777B: TO ARMY: "
                                                        + CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getArmy(0));
                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .updateArmy(atk_armyAlive);
                                        CFG.game.getCiv(this.currentMoveUnits.getCivID(0)).setNumOfUnits(
                                                        CFG.game.getCiv(this.currentMoveUnits.getCivID(0))
                                                                        .getNumOfUnits() - defendersArmy);
                                        Gdx.app.log("AoC", "WON: 777C");
                                        Gdx.app.log("AoC", "WON: 777B: FROM ARMY: " + CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getFromProvinceID())
                                                        .getArmy(0));
                                        Gdx.app.log("AoC", "WON: 777B: TO ARMY: "
                                                        + CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getArmy(0));
                                        if (CFG.game.getProvince(
                                                        this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .getTrueOwnerOfProvince() > 0
                                                        && CFG.ideologiesManager.getIdeology(CFG.game.getCiv(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID())
                                                                        .getIdeologyID()).REVOLUTIONARY) {
                                                if (CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .getTrueOwnerOfProvince() != this.currentMoveUnits
                                                                                .getCivID(0)
                                                                && !CFG.game.getCivsAtWar(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getTrueOwnerOfProvince(),
                                                                                this.currentMoveUnits.getCivID(0))) {
                                                        int tArmy = CFG.game.getProvince(this.currentMoveUnits
                                                                        .getMoveUnits(0).getToProvinceID())
                                                                        .getArmy(0);
                                                        int tArmyTrueOwner = CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmyCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince());
                                                        CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(0));
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .setCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                                        true);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(tArmyTrueOwner);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(this.currentMoveUnits.getCivID(0),
                                                                                        tArmy);
                                                } else {
                                                        CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(0));
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .setCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                                        true);
                                                }
                                                if (this.currentMoveUnits.getMoveUnits(0).getToProvinceID() == CFG.game
                                                                .getActiveProvinceID()) {
                                                        self.updateInGame_ProvinceInfo();
                                                }
                                        } else if (CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getTrueOwnerOfProvince() >= 1
                                                        && CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .getTrueOwnerOfProvince() != this.currentMoveUnits
                                                                                        .getCivID(0)) {
                                                if (!CFG.game.getCivsAtWar(
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getTrueOwnerOfProvince(),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID())
                                                                || !CFG.game.getCivsAreAllied(
                                                                                this.currentMoveUnits.getCivID(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getTrueOwnerOfProvince())
                                                                                && CFG.game
                                                                                                .getCiv(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince())
                                                                                                .getPuppetOfCivID() != this.currentMoveUnits
                                                                                                                .getCivID(0)
                                                                                && !CFG.game.getCivsAreAllied(
                                                                                                CFG.game.getCiv(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince())
                                                                                                                .getPuppetOfCivID(),
                                                                                                this.currentMoveUnits
                                                                                                                .getCivID(0))
                                                                                && CFG.game.getCiv(this.currentMoveUnits
                                                                                                .getCivID(0))
                                                                                                .getPuppetOfCivID() != CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince()
                                                                                && !CFG.game.getCivsAreAllied(
                                                                                                CFG.game.getCiv(this.currentMoveUnits
                                                                                                                .getCivID(0))
                                                                                                                .getPuppetOfCivID(),
                                                                                                CFG.game.getProvince(
                                                                                                                this.currentMoveUnits
                                                                                                                                .getMoveUnits(0)
                                                                                                                                .getToProvinceID())
                                                                                                                .getTrueOwnerOfProvince())) {
                                                        boolean ownerChanged = false;
                                                        // TODO:CHECK REDEFINED PROBLEM
                                                        for (i = 0; i < CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCore()
                                                                        .getCivsSize(); ++i) {
                                                                if (CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCore()
                                                                                .getCivID(i) == this.currentMoveUnits
                                                                                                .getCivID(0)) {
                                                                        CFG.game.updateWarStatistics_ConqueredProvinces(
                                                                                        tempWarID,
                                                                                        this.currentMoveUnits
                                                                                                        .getCivID(0),
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID(0));
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .setCivID(this.currentMoveUnits
                                                                                                        .getCivID(0),
                                                                                                        true);
                                                                        ownerChanged = true;
                                                                        if (this.currentMoveUnits.getMoveUnits(0)
                                                                                        .getToProvinceID() == CFG.game
                                                                                                        .getActiveProvinceID()) {
                                                                                self.updateInGame_ProvinceInfo();
                                                                        }
                                                                        break;
                                                                }
                                                        }

                                                        if (!ownerChanged) {
                                                                // TODO:CHECK REDEFINED PROBLEM
                                                                for (i = 0; i < CFG.game
                                                                                .getProvince(this.currentMoveUnits
                                                                                                .getMoveUnits(0)
                                                                                                .getToProvinceID())
                                                                                .getCore()
                                                                                .getCivsSize(); ++i) {
                                                                        if (CFG.game.getCivsAtWar(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getCore().getCivID(i),
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID())
                                                                                        && (CFG.game.getCivsAreAllied(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getCivID(0),
                                                                                                        CFG.game.getProvince(
                                                                                                                        this.currentMoveUnits
                                                                                                                                        .getMoveUnits(0)
                                                                                                                                        .getToProvinceID())
                                                                                                                        .getCore()
                                                                                                                        .getCivID(i))
                                                                                                        || CFG.game
                                                                                                                        .getCiv(CFG.game.getProvince(
                                                                                                                                        this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                                        .getCore()
                                                                                                                                        .getCivID(i))
                                                                                                                        .getPuppetOfCivID() == this.currentMoveUnits
                                                                                                                                        .getCivID(0)
                                                                                                        || CFG.game
                                                                                                                        .getCivsAreAllied(
                                                                                                                                        CFG.game.getCiv(CFG.game
                                                                                                                                                        .getProvince(this.currentMoveUnits
                                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                                        .getToProvinceID())
                                                                                                                                                        .getCore()
                                                                                                                                                        .getCivID(i))
                                                                                                                                                        .getPuppetOfCivID(),
                                                                                                                                        this.currentMoveUnits
                                                                                                                                                        .getCivID(0))
                                                                                                        || CFG.game.getCiv(
                                                                                                                        this.currentMoveUnits
                                                                                                                                        .getCivID(0))
                                                                                                                        .getPuppetOfCivID() == CFG.game
                                                                                                                                        .getProvince(this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                                        .getCore()
                                                                                                                                        .getCivID(i)
                                                                                                        || CFG.game.getCivsAreAllied(
                                                                                                                        CFG.game.getCiv(this.currentMoveUnits
                                                                                                                                        .getCivID(0))
                                                                                                                                        .getPuppetOfCivID(),
                                                                                                                        CFG.game.getProvince(
                                                                                                                                        this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                                        .getCore()
                                                                                                                                        .getCivID(i)))) {
                                                                                int tArmy = CFG.game
                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(0);
                                                                                CFG.game.updateWarStatistics_ConqueredProvinces(
                                                                                                tempWarID, CFG.game
                                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                                .getMoveUnits(0)
                                                                                                                                .getToProvinceID())
                                                                                                                .getCore()
                                                                                                                .getCivID(i),
                                                                                                CFG.game.getProvince(
                                                                                                                this.currentMoveUnits
                                                                                                                                .getMoveUnits(0)
                                                                                                                                .getToProvinceID())
                                                                                                                .getCivID(0));
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .setCivID(CFG.game
                                                                                                                .getProvince(
                                                                                                                                this.currentMoveUnits
                                                                                                                                                .getMoveUnits(0)
                                                                                                                                                .getToProvinceID())
                                                                                                                .getCore()
                                                                                                                .getCivID(i),
                                                                                                                true);
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .updateArmy(0);
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .updateArmy(this.currentMoveUnits
                                                                                                                .getCivID(0),
                                                                                                                tArmy);
                                                                                ownerChanged = true;
                                                                                if (this.currentMoveUnits
                                                                                                .getMoveUnits(0)
                                                                                                .getToProvinceID() == CFG.game
                                                                                                                .getActiveProvinceID()) {
                                                                                        self.updateInGame_ProvinceInfo();
                                                                                }
                                                                                break;
                                                                        }
                                                                }
                                                        }

                                                        if (!ownerChanged) {
                                                                CFG.game.updateWarStatistics_ConqueredProvinces(
                                                                                tempWarID,
                                                                                this.currentMoveUnits.getCivID(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(0));
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .setCivID(this.currentMoveUnits
                                                                                                .getCivID(0), true);
                                                                if (this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID() == CFG.game
                                                                                                .getActiveProvinceID()) {
                                                                        self.updateInGame_ProvinceInfo();
                                                                }
                                                        }
                                                } else {
                                                        int tArmy = CFG.game.getProvince(this.currentMoveUnits
                                                                        .getMoveUnits(0).getToProvinceID())
                                                                        .getArmy(0);
                                                        CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(0));
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .setCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getTrueOwnerOfProvince(),
                                                                                        true);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).updateArmy(0);
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .updateArmy(this.currentMoveUnits.getCivID(0),
                                                                                        tArmy);
                                                        if (this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID() == CFG.game
                                                                                        .getActiveProvinceID()) {
                                                                self.updateInGame_ProvinceInfo();
                                                        }
                                                }
                                        } else {
                                                CFG.game.updateWarStatistics_ConqueredProvinces(tempWarID,
                                                                this.currentMoveUnits.getCivID(0),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID(0));
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .setCivID(this.currentMoveUnits.getCivID(0), true);
                                                if (this.currentMoveUnits.getMoveUnits(0).getToProvinceID() == CFG.game
                                                                .getActiveProvinceID()) {
                                                        self.updateInGame_ProvinceInfo();
                                                }
                                        }

                                        Gdx.app.log("AoC", "WON: 777B END");
                                }
                        } else {
                                Gdx.app.log("AoC", "LOSS: 111");

                                if (this.SHOW_REPORT) {
                                        CFG.reportData.attackersWon = false;
                                }

                                CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                .setWasAttacked(2);
                                int defendersArmy = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(
                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID());
                                int numOfDefenders = this.turnMoves_MoveCurrentArmy_Attack_NumOfDefenders(
                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID());
                                float f = 1.0F
                                                + this.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                - this.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID());
                                int armyLost = (int) Math.ceil(rfStrategy.configInstance.lossRate
                                                * rfStrategy.limitToTheMaxWFW(this.currentMoveUnits, tempNumOfUnits)
                                                * f);
                                // 攻方部队损失
                                float f_atk = 1.0F
                                                - this.turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                + this.turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(
                                                                this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID());
                                int atk_armyAlive = (int) (Math.max(0,
                                                tempNumOfUnits - rfStrategy.getWarFieldWidth(currentMoveUnits)) // 超出战宽部分不计入损失
                                                + rfStrategy.limitToTheMaxWFW(currentMoveUnits, tempNumOfUnits)
                                                                * (1 - rfStrategy.configInstance.lossRate) * f_atk);
                                Gdx.app.log("AoC", "LOSS: 727 " + tempNumOfUnits + ";" + atk_armyAlive + ";" + armyLost
                                                + ";" + f);

                                for (int i = 0; i < this.currentMoveUnits.getMoveUnitsSize(); ++i) {
                                        int atk2_armyLost = (int) (this.currentMoveUnits.getMoveUnits(i).getNumOfUnits()
                                                        - (atk_armyAlive
                                                                        * ((float) this.currentMoveUnits.getMoveUnits(i)
                                                                                        .getNumOfUnits()
                                                                                        / tempNumOfUnits)));
                                        CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(0),
                                                        this.currentMoveUnits.getCivID(i),
                                                        this.currentMoveUnits.getMoveUnits(i).getNumOfUnits());
                                        if (this.SHOW_REPORT) {
                                                CFG.reportData.lAttackers_IDs.add(this.currentMoveUnits.getCivID(i));
                                                CFG.reportData.lAttackers_Armies.add(
                                                                this.currentMoveUnits.getMoveUnits(i).getNumOfUnits());
                                                CFG.reportData.lAttackers_Armies_Lost.add(atk2_armyLost);
                                        }

                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(i).getFromProvinceID())
                                                        .updateArmy(
                                                                        this.currentMoveUnits.getCivID(i),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(i)
                                                                                        .getFromProvinceID())
                                                                                        .getArmyCivID(this.currentMoveUnits
                                                                                                        .getCivID(i))
                                                                                        - atk2_armyLost);
                                        CFG.game.getCiv(this.currentMoveUnits.getCivID(i)).setNumOfUnits(
                                                        CFG.game.getCiv(this.currentMoveUnits.getCivID(i))
                                                                        .getNumOfUnits() - atk2_armyLost);
                                }

                                Gdx.app.log("AoC", "LOSS: 222");
                                if (numOfDefenders <= 1) {
                                        Gdx.app.log("AoC", "LOSS: 333B");
                                        CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                        this.currentMoveUnits.getCivID(0),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(),
                                                        armyLost);
                                        if (this.SHOW_REPORT) {
                                                CFG.reportData.lDefenders_IDs.add(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getCivID());
                                                CFG.reportData.lDefenders_Armies.add(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getArmy(0));
                                                CFG.reportData.lDefenders_ArmiesLost.add(armyLost);
                                        }

                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .updateArmy(
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID()).getArmy(0)
                                                                                        - armyLost);
                                        CFG.game.getCiv(
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID())
                                                        .setNumOfUnits(CFG.game.getCiv(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID())
                                                                        .getNumOfUnits() - armyLost);
                                        Gdx.app.log("AoC", "LOSS: 333B END");
                                } else {
                                        Gdx.app.log("AoC", "LOSS: 333A");
                                        Gdx.app.log("AoC", "defendersArmy: " + defendersArmy);
                                        Gdx.app.log("AoC", "attackersArmy: " + armyLost);
                                        CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                        this.currentMoveUnits.getCivID(0),
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(0),
                                                        (int) Math.ceil((float) CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(0)
                                                                        / (float) defendersArmy * (float) armyLost));
                                        if (this.SHOW_REPORT) {
                                                CFG.reportData.lDefenders_IDs.add(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getCivID(0));
                                                CFG.reportData.lDefenders_Armies.add(CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getArmy(0));
                                                CFG.reportData.lDefenders_ArmiesLost.add((int) Math.ceil(
                                                                (float) CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getArmy(0) / (float) defendersArmy
                                                                                * (float) armyLost));
                                        }

                                        Gdx.app.log("AoC", "LOSS: 333A - 111");
                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                        .updateArmy((int) ((double) CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(0)
                                                                        - Math.ceil((float) CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getArmy(0)
                                                                                        / (float) defendersArmy
                                                                                        * (float) armyLost)));
                                        CFG.game.getCiv(
                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).getCivID(0))
                                                        .setNumOfUnits(CFG.game
                                                                        .getCiv(CFG.game.getProvince(
                                                                                        this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getCivID(0))
                                                                        .getNumOfUnits()
                                                                        - (int) Math.ceil((float) CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getArmy(0)
                                                                                        / (float) defendersArmy
                                                                                        * (float) armyLost));
                                        Gdx.app.log("AoC", "LOSS: 333A - 222");
                                        List<Integer> tempIDs = new ArrayList<>();
                                        List<Integer> tempArmies = new ArrayList<>();
                                        List<Integer> tempArmies_Lost = new ArrayList<>();

                                        for (int i = 1; i < CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getCivsSize(); ++i) {
                                                if (this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_IsDefender(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID(i))) {
                                                        if ((int) CFG.game.getCivRelation_OfCivB(
                                                                        this.currentMoveUnits.getCivID(0),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(i)) != -100
                                                                        && !CFG.game.isAlly(
                                                                                        this.currentMoveUnits
                                                                                                        .getCivID(0),
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID(i))) {
                                                                CFG.game.declareWar(this.currentMoveUnits.getCivID(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i),
                                                                                false);
                                                        }

                                                        CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                        this.currentMoveUnits.getCivID(0),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(i),
                                                                        (int) Math.floor((float) CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getArmy(i)
                                                                                        / (float) defendersArmy
                                                                                        * (float) armyLost));
                                                        if (this.SHOW_REPORT) {
                                                                CFG.reportData.lDefenders_IDs.add(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i));
                                                                CFG.reportData.lDefenders_Armies.add(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i));
                                                                CFG.reportData.lDefenders_ArmiesLost
                                                                                .add((int) Math.floor((float) CFG.game
                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i)
                                                                                                / (float) defendersArmy
                                                                                                * (float) armyLost));
                                                        }

                                                        tempIDs.add(CFG.game.getProvince(this.currentMoveUnits
                                                                        .getMoveUnits(0).getToProvinceID())
                                                                        .getCivID(i));
                                                        tempArmies.add((int) ((double) CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(i)
                                                                        - Math.floor((float) CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getArmy(i)
                                                                                        / (float) defendersArmy
                                                                                        * (float) armyLost)));
                                                        tempArmies_Lost.add((int) Math.floor((float) CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getArmy(i)
                                                                        / (float) defendersArmy * (float) armyLost));
                                                }
                                        }

                                        for (int i = 0; i < tempIDs.size(); ++i) {
                                                CFG.game.getProvince(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                                                .updateArmy(tempIDs.get(i), tempArmies.get(i));
                                                CFG.game.getCiv(tempIDs.get(i)).setNumOfUnits(
                                                                CFG.game.getCiv(tempIDs.get(i)).getNumOfUnits()
                                                                                - tempArmies_Lost.get(i));
                                        }

                                        for (int i = 1; i < CFG.game
                                                        .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                        .getCivsSize(); ++i) {
                                                if (this.turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_IsDefender(
                                                                this.currentMoveUnits.getMoveUnits(0).getToProvinceID(),
                                                                CFG.game.getProvince(this.currentMoveUnits
                                                                                .getMoveUnits(0).getToProvinceID())
                                                                                .getCivID(i))) {
                                                        if ((int) CFG.game.getCivRelation_OfCivB(
                                                                        this.currentMoveUnits.getCivID(0),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(i)) != -100
                                                                        && !CFG.game.isAlly(
                                                                                        this.currentMoveUnits
                                                                                                        .getCivID(0),
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID(i))) {
                                                                CFG.game.declareWar(this.currentMoveUnits.getCivID(0),
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i),
                                                                                false);
                                                        }

                                                        CFG.game.updateWarStatistics_Casualties(tempWarID,
                                                                        this.currentMoveUnits.getCivID(0),
                                                                        CFG.game.getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                                        .getCivID(i),
                                                                        (int) Math.floor((float) CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getArmy(i)
                                                                                        / (float) defendersArmy
                                                                                        * (float) armyLost));
                                                        if (this.SHOW_REPORT) {
                                                                CFG.reportData.lDefenders_IDs.add(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getCivID(i));
                                                                CFG.reportData.lDefenders_Armies.add(
                                                                                CFG.game.getProvince(
                                                                                                this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i));
                                                                CFG.reportData.lDefenders_ArmiesLost
                                                                                .add((int) Math.floor((float) CFG.game
                                                                                                .getProvince(this.currentMoveUnits
                                                                                                                .getMoveUnits(0)
                                                                                                                .getToProvinceID())
                                                                                                .getArmy(i)
                                                                                                / (float) defendersArmy
                                                                                                * (float) armyLost));
                                                        }

                                                        CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID()).updateArmy(
                                                                                        CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID(i),
                                                                                        (int) ((double) CFG.game
                                                                                                        .getProvince(this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getArmy(i)
                                                                                                        - Math.floor((float) CFG.game
                                                                                                                        .getProvince(
                                                                                                                                        this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                        .getArmy(i)
                                                                                                                        / (float) defendersArmy
                                                                                                                        * (float) armyLost)));
                                                        CFG.game.getCiv(CFG.game
                                                                        .getProvince(this.currentMoveUnits
                                                                                        .getMoveUnits(0)
                                                                                        .getToProvinceID())
                                                                        .getCivID(i))
                                                                        .setNumOfUnits(CFG.game
                                                                                        .getCiv(CFG.game.getProvince(
                                                                                                        this.currentMoveUnits
                                                                                                                        .getMoveUnits(0)
                                                                                                                        .getToProvinceID())
                                                                                                        .getCivID(i))
                                                                                        .getNumOfUnits()
                                                                                        - (int) Math.floor(
                                                                                                        (float) CFG.game
                                                                                                                        .getProvince(
                                                                                                                                        this.currentMoveUnits
                                                                                                                                                        .getMoveUnits(0)
                                                                                                                                                        .getToProvinceID())
                                                                                                                        .getArmy(i)
                                                                                                                        / (float) defendersArmy
                                                                                                                        * (float) armyLost));
                                                        if (CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                        .getToProvinceID())
                                                                        .getArmyCivID(CFG.game
                                                                                        .getProvince(this.currentMoveUnits
                                                                                                        .getMoveUnits(0)
                                                                                                        .getToProvinceID())
                                                                                        .getCivID(i)) == 0) {
                                                                --i;
                                                                Gdx.app.log("AoC", "LOSS: 333A - 222-----");
                                                        }
                                                }
                                        }

                                        Gdx.app.log("AoC", "LOSS: 333A END");
                                }
                        }

                        if (this.SHOW_REPORT) {
                                CFG.menuManager.rebuildInGame_Report();
                                this.SHOW_REPORT = false;
                        }

                        if (this.iPlayerAttack_ShowArmyInProvinceID >= 0
                                        && this.iPlayerAttack_ShowArmyInProvinceID < CFG.game.getProvincesSize()) {
                                CFG.game.getProvince(this.iPlayerAttack_ShowArmyInProvinceID)
                                                .updateFogOfWar(CFG.PLAYER_TURNID);
                        }
                } catch (IndexOutOfBoundsException | NullPointerException ex) {
                        CFG.exceptionStack(ex);
                }
        }

        @team.rainfall.finality.luminosity2.annotations.Overwrite
        private boolean turnMoves_IsACombatMove(int nCivID, int toProvinceID) {
                if (!ShunijiConfig.getInstance().getShowBattleResults()) {
                        return false;
                }
                if (nCivID == CFG.game.getProvince(toProvinceID).getCivID()
                                || nCivID == CFG.game.getCiv(CFG.game.getProvince(toProvinceID).getCivID())
                                                .getPuppetOfCivID()
                                || CFG.game.getProvince(toProvinceID).getCivID() == CFG.game.getCiv(nCivID)
                                                .getPuppetOfCivID()
                                || CFG.game.getMilitaryAccess(nCivID,
                                                CFG.game.getProvince(toProvinceID).getCivID()) != 0
                                || CFG.game.getCiv(nCivID).getAllianceID() > 0
                                                && CFG.game.getCiv(nCivID).getAllianceID() == CFG.game
                                                                .getCiv(CFG.game.getProvince(toProvinceID).getCivID())
                                                                .getAllianceID()) {
                        for (int i = CFG.game.getProvince(this.currentMoveUnits.getMoveUnits(0).getToProvinceID())
                                        .getCivsSize()
                                        - 1; i > 0; --i) {
                                if (CFG.game
                                                .getCivsAtWar(this.currentMoveUnits.getCivID(0), CFG.game
                                                                .getProvince(this.currentMoveUnits.getMoveUnits(0)
                                                                                .getToProvinceID())
                                                                .getCivID(i))) {
                                        return true;
                                }
                        }
                        return false;
                } else {
                        return true;
                }
        }

        private boolean seaProvinceAttackActual(int iCivA, int nProvinceID) {
                try {
                        for (int i = 0; i < CFG.game.getProvince(nProvinceID).getCivsSize(); ++i) {
                                if (CFG.game.getProvince(nProvinceID).getCivID(i) != iCivA
                                                && CFG.game.getCivsAtWar(iCivA,
                                                                CFG.game.getProvince(nProvinceID).getCivID(i))) {
                                        return true;
                                }
                        }
                } catch (IndexOutOfBoundsException ex) {
                }
                return false;
        }

        @Shadow
        private void turnMoves_MoveCurrentArmy_JustMove() {
        }

        @Shadow
        private boolean turnMoves_MoveCurrentArmy_AttackResult_SEA(int toProvinceID, int numOfAttackers,
                        int attackersCivID) {
                return true;
        }

        @Shadow
        private int turnMoves_MoveCurrentArmy_Attack_NumOfDefenders(int toProvinceID) {
                return 0;
        }

        @Shadow
        protected final float turnMoves_MoveCurrentArmy_Attack_DefensiveModifiers(int toProvinceID) {
                return 0f;
        }

        @Shadow
        public abstract boolean turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_IsDefender(int toProvinceID,
                        int nCivID);

        @Shadow
        protected final float turnMoves_MoveCurrentArmy_Attack_OffensiveModifiers(int toProvinceID) {
                return 0;
        }

        @Shadow
        private int turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits_SEA(int toProvinceID, int attackersCivID) {
                return 0;
        }

        @Shadow
        private int turnMoves_MoveCurrentArmy_Attack_NumOfDefeningUnits(int toProvinceID) {
                return 0;
        }

        @Shadow
        public abstract void updateInGame_ProvinceInfo();

        // ===================================
        // 招募逻辑修改
        // ===================================

        @Shadow
        protected final int getRecruitableArmy(int nProvinceID) {
                return 0;
        }

        /**
         * 重写：重新计算占领区可招募兵力上限。
         */
        @Overwrite
        protected final int getRecruitableArmy(int nProvinceID, int nCivID) {
                if (ShunijiConfig.getInstance().getOccupationRecruitEnabled()
                                && CFG.game.getProvince(nProvinceID).isOccupied()) {
                        return (int) (CFG.game.getProvince(nProvinceID).getPopulationData().getPopulation()
                                        * ShunijiConfig.getInstance().getOccupationRecruitRatio());
                }

                int nOut = 0;

                for (int i = 0; i < CFG.game.getProvince(nProvinceID).getPopulationData().getNationalitiesSize(); ++i) {
                        if (CFG.game.getProvince(nProvinceID).getPopulationData().getCivID(i) == 0) {
                                nOut = (int) ((float) nOut + (float) CFG.game.getProvince(nProvinceID)
                                                .getPopulationData().getPopulationID(i) * 0.0675f);
                        } else if (nCivID == CFG.game.getProvince(nProvinceID).getPopulationData().getCivID(i)) {
                                nOut = (int) ((float) nOut + (float) CFG.game.getProvince(nProvinceID)
                                                .getPopulationData().getPopulationID(i) * 0.175f);
                        } else if ((int) CFG.game.getCivRelation_OfCivB(nCivID,
                                        CFG.game.getProvince(nProvinceID).getPopulationData().getCivID(i)) == -100) {
                                nOut = (int) ((float) nOut + (float) CFG.game.getProvince(nProvinceID)
                                                .getPopulationData().getPopulationID(i) * 0.0025f);
                        } else if (CFG.game.getCiv(nCivID).getAllianceID() > 0
                                        && CFG.game.getCiv(nCivID).getAllianceID() == CFG.game.getCiv(CFG.game
                                                        .getProvince(nProvinceID).getPopulationData().getCivID(i))
                                                        .getAllianceID()) {
                                nOut = (int) ((float) nOut + (float) CFG.game.getProvince(nProvinceID)
                                                .getPopulationData().getPopulationID(i) * 0.125f);
                        } else {
                                nOut = (int) ((float) nOut + (float) CFG.game.getProvince(nProvinceID)
                                                .getPopulationData().getPopulationID(i) * 0.00725f);
                        }
                }

                return nOut;
        }

        /**
         * 重写：招募滑条默认值修改
         */
        @Overwrite
        protected final void updateRecruitSlider() {
                try {
                        int tMaxRecruit = 0;
                        tMaxRecruit = (int) CFG.game
                                        .getCiv(CFG.game.getProvince(CFG.game.getActiveProvinceID()).getCivID())
                                        .getMoney()
                                        / CFG.getCostOfRecruitArmyMoney(CFG.game.getActiveProvinceID());
                        if (tMaxRecruit < 0) {
                                tMaxRecruit = 0;
                        } else if (tMaxRecruit > this.getRecruitableArmy(CFG.game.getActiveProvinceID())) {
                                tMaxRecruit = this.getRecruitableArmy(CFG.game.getActiveProvinceID());
                        }

                        int isRecruiting = CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())
                                        .isRecruitingArmyInProvinceID(CFG.game.getActiveProvinceID());
                        if (isRecruiting >= 0) {
                                tMaxRecruit += CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())
                                                .getRecruitArmy(isRecruiting).getArmy();
                                if (tMaxRecruit > this.getRecruitableArmy(CFG.game.getActiveProvinceID())) {
                                        tMaxRecruit = this.getRecruitableArmy(CFG.game.getActiveProvinceID());
                                }

                                CFG.menuManager.getInGame_ProvinceRecruit_Slider().setMax(tMaxRecruit);
                                CFG.menuManager.getInGame_ProvinceRecruit_Slider().setCurrent(
                                                CFG.game.getCiv(CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID())
                                                                .getRecruitArmy(isRecruiting).getArmy());
                        } else {
                                CFG.menuManager.getInGame_ProvinceRecruit_Slider().setMax(tMaxRecruit);
                                // 修改默认比例
                                CFG.menuManager.getInGame_ProvinceRecruit_Slider().setCurrent((int) (tMaxRecruit
                                                * ShunijiConfig.getInstance().getRecruitSliderDefaultRatio()));
                        }
                } catch (IndexOutOfBoundsException var3) {
                        if (CFG.LOGS) {
                                CFG.exceptionStack(var3);
                        }

                        CFG.menuManager.getInGame_ProvinceRecruit_Slider().setMax(0);
                        CFG.menuManager.getInGame_ProvinceRecruit_Slider().setCurrent(0);
                }
        }

        @team.rainfall.finality.luminosity2.annotations.Inject(methodName = "loadActivePlayerData")
        public void onLoadActivePlayerData_AutoActions(team.rainfall.finality.luminosity2.CallbackInfo ci) {
                try {
                        if (CFG.game != null && CFG.PLAYER_TURNID >= 0 && Game_Calendar.TURN_ID > 1) {
                                int currentCivID = CFG.game.getPlayer(CFG.PLAYER_TURNID).getCivID();
                                if (currentCivID > 0) {
                                        AutoActions.executeAutoActions(currentCivID);
                                }
                                updateSurrenderLogic();
                        }
                } catch (Exception e) {
                        CFG.exceptionStack(e);
                }
        }

        private void updateSurrenderLogic() {
                try {
                        if (ShunijiScenarioData_Surrender.threshold <= 0) {
                                return;
                        }

                        for (int i = 0; i < CFG.game.getWarsSize(); i++) {
                                War_GameData war = CFG.game.getWar(i);
                                if (war == null)
                                        continue;

                                int warScore = war.getWarScore();
                                if (Math.abs(warScore) >= ShunijiScenarioData_Surrender.threshold) {
                                        Gdx.app.log("Shuniji", "投降触发！战争: " + war.WAR_TAG + " 分数: " + warScore);

                                        // warScore < 0 表示进攻方（Side A）占优
                                        // warScore > 0 表示防守方（Side B）占优
                                        boolean aggressorsWin = warScore < 0;
                                        int winningLeaderID = aggressorsWin ? war.getAggressorID(0).getCivID()
                                                        : war.getDefenderID(0).getCivID();

                                        boolean changed = false;
                                        // 静默全境占领：将被败者文明的所有领土设为被占领状态
                                        for (int p = 0; p < CFG.game.getProvincesSize(); p++) {
                                                Province province = CFG.game.getProvince(p);
                                                int trueOwner = province.getTrueOwnerOfProvince();

                                                // 检查省份的原始所有者是否在败者一侧
                                                boolean ownerOnAggressors = war.getIsAggressor(trueOwner);
                                                boolean ownerOnDefenders = war.getIsDefender(trueOwner);

                                                boolean isLoserProvince = aggressorsWin ? ownerOnDefenders
                                                                : ownerOnAggressors;

                                                if (isLoserProvince) {
                                                        // 确定占领者：优先给当前占领者（如果是胜方的），否则给胜方领袖
                                                        int currentOccupier = province.getCivID();
                                                        int nNewOccupier = winningLeaderID;

                                                        if (province.isOccupied()) {
                                                                boolean occupierOnWinnerSide = aggressorsWin
                                                                                ? war.getIsAggressor(currentOccupier)
                                                                                : war.getIsDefender(currentOccupier);
                                                                if (occupierOnWinnerSide) {
                                                                        nNewOccupier = currentOccupier;
                                                                }
                                                        }

                                                        // 执行占领转移（仅 CivID）
                                                        if (province.getCivID() != nNewOccupier) {
                                                                province.setCivID(nNewOccupier, true, true);
                                                                changed = true;
                                                        }
                                                }
                                        }

                                        if (changed) {
                                                // 仅刷新 UI 指令，不发送 Toast
                                                CFG.setRender_3(true);
                                        }
                                }
                        }
                } catch (Exception e) {
                        CFG.exceptionStack(e);
                }
        }
}
