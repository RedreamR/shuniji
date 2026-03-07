package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class Scenario_GameData_Province2 implements Serializable {
   private static final long serialVersionUID = 0L;
   private List<Integer> lProvinceOwners = null;
   private List<Integer> lProvinceOccupiers = null;

   protected final void buildProvinceOwners() {
      this.lProvinceOwners = new ArrayList<>();
      this.lProvinceOccupiers = new ArrayList<>();

      for (int i = 0; i < CFG.game.getProvincesSize(); ++i) {
         this.lProvinceOwners.add(CFG.game.getProvince(i).getCivID());
         this.lProvinceOccupiers.add(CFG.game.getProvince(i).getTrueOwnerOfProvince());
      }
   }

   protected final List<Integer> getProvinceOwners() {
      return this.lProvinceOwners;
   }

   protected final List<Integer> getProvinceOccupiers() {
      return this.lProvinceOccupiers;
   }
}
