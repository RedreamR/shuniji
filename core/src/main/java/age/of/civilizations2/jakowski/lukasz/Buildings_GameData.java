package age.of.civilizations2.jakowski.lukasz;

/**
 * 建筑自定义配置数据的映射类。
 * 用于从 game/Buildings.json 解析出各个建筑等级的属性。
 */
public class Buildings_GameData {
    public Fort[] forts;
    public Tower[] towers;
    public Port[] ports;
    public Farm[] farms;
    public Library[] libraries;
    public Armoury[] armouries;
    public Workshop[] workshops;
    public Supply[] supplies;

    public static class Fort {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public int Defense_Bonus = 0;
        public int Maintenance_Cost = 0;
        public int Construction_Turn = 0;
    }

    public static class Tower {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public int Defense_Bonus = 0;
        public int Maintenance_Cost = 0;
        public int Construction_Turn = 0;
    }

    public static class Port {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public int Maintenance_Cost = 0;
        public float Income_Production = 0.0f;
        public int Construction_Turn = 0;
    }

    public static class Farm {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public float Growth_Rate_Bonus = 0.0f;
        public int Maintenance_Cost = 0;
        public int Construction_Turn = 0;
    }

    public static class Library {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public int Research_Per_Population = 0;
        public int Construction_Turn = 0;
    }

    public static class Armoury {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public int Construction_Turn = 0;
    }

    public static class Workshop {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public float Income_Production = 0.0f;
        public int Maintenance_Cost = 0;
        public int Construction_Turn = 0;
    }

    public static class Supply {
        public String Name = "";
        public float Build_Cost = 0.0f;
        public float Technology_Level = 0.0f;
        public int Movement_Cost = 0;
        public float Supply_Bonus = 0.0f;
        public int Construction_Turn = 0;
    }
}
