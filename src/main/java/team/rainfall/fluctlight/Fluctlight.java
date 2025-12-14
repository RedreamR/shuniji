package team.rainfall.fluctlight;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Fluctlight {
    private static Fluctlight Instance;
    public ExecutorService executor = Executors.newFixedThreadPool(4);
    public static Fluctlight getInstance() {
        if(Instance == null) Instance = new Fluctlight();
        return Instance;
    }
}
