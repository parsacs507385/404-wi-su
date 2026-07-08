package packages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javafx.scene.text.Font;
import java.io.FileInputStream;

class CONSTS
{
    public static int LONGEST_PARTNERSHIP_REWARD = 2;
    
    public static String SAVE_NAME = "autosave.dat";

    public static Font CUSTOM_FONT;

    public static final double PRANS[] = {0, 0.0104, 0.0392, 0.083, 0.1387, 0.2033, 0.2741, 0.3487, 0.4251, 0.5015, 0.5763, 0.6482, 0.7162, 0.7796, 0.8378, 0.8903, 0.937, 0.9779, 1.013, 1.0424, 1.0665, 1.0856, 1.1, 1.1102, 1.1166, 1.1197, 1.1199, 1.1176, 1.1133, 1.1074, 1.1002, 1.0921, 1.0833, 1.0742, 1.065, 1.0559, 1.0471, 1.0386, 1.0307, 1.0233, 1.0166, 1.0106, 1.0053, 1.0007, 0.9968, 0.9936, 0.9909, 0.9889, 0.9874, 0.9864, 0.9858, 0.9856, 0.9857, 0.9861, 0.9867, 0.9875, 0.9884, 0.9894, 0.9905, 0.9916, 0.9927, 0.9938, 0.9948, 0.9958, 0.9967, 0.9976, 0.9983, 0.999, 0.9996, 1.0001, 1.0006, 1.0009, 1.0012, 1.0014, 1.0016, 1.0017, 1.0017, 1.0017, 1.0017, 1.0016, 1.0016, 1.0015, 1.0013, 1.0012, 1.0011, 1.001, 1.0008, 1.0007, 1.0006, 1.0005, 1.0003, 1.0003, 1.0002, 1.0001, 1, 1, 0.9999, 0.9999, 0.9998, 0.9998, 1};

    public static int MAX_PLAYER_COUNT = 4;

    public static final int MAX_WIDTH  = 5;
    public static final int MAX_HEIGHT = 5;
    //winner window
    public static final int WINNING_SCORE = 10;

    public static final int WINDOW_WIDTH  = 1000; // pixels
    public static final int WINDOW_HEIGHT = 800;  // pixels
    public static final int CELL_SIZE     = 80;   // pixels
    public static final int VERTEX_RADIUS = 12;   // pixels
    public static final int SECTOR_SIZE   = 80;   // pixels

    public static final int MAP_WIDTH  = (MAX_WIDTH + 1) * CELL_SIZE;
    public static final int MAP_HEIGHT = (MAX_HEIGHT + 1) * CELL_SIZE;
    public static final int OFFSET_X   = (WINDOW_WIDTH - MAP_WIDTH) / 2;
    public static final int OFFSET_Y   = (WINDOW_HEIGHT - MAP_HEIGHT) / 2;

    public static final String SECTOR_TYPE_AI      = "AI HUB";
    public static final String SECTOR_TYPE_FINTECH = "FINTECH";
    public static final String SECTOR_TYPE_CLOUD   = "CLOUD";
    public static final String SECTOR_TYPE_IP      = "IP QUART";
    public static final String SECTOR_TYPE_DATA    = "DATA";
    public static final String SECTOR_TYPE_REGU    = "REGULAT";

    public static final String REWARD_TYPE_AI      = "TALENT";
    public static final String REWARD_TYPE_FINTECH = "CAPITAL";
    public static final String REWARD_TYPE_CLOUD   = "CLOUD";
    public static final String REWARD_TYPE_IP      = "PATENT";
    public static final String REWARD_TYPE_DATA    = "DATA";
    public static final String REWARD_TYPE_REGU    = "NONE";

    public static final Map<String, String> SECTOR_REWARDS_HM = new HashMap<String, String>();
    public static final Map<String, String> SECTOR_COLORS_HM  = new HashMap<String, String>();


    public static final String VERTEX_TYPE_NONE    = "NONE";
    public static final String VERTEX_TYPE_MVP     = "MVP";
    public static final String VERTEX_TYPE_UNICORN = "UNICORN";

    public static final String COLOR_GREEN = "#00ffc8";
    public static final String COLOR_RED   = "#ff0055";
    public static final String COLOR_GOLD  = "#EFBF04";

    public static final ArrayList<Map<String, Integer>> MVP_COST     = new ArrayList<Map<String, Integer>>();
    public static final ArrayList<Map<String, Integer>> UNICORN_COST = new ArrayList<Map<String, Integer>>();

    public static final String PLAYER_ROLE_NONE      = "NONE";
    public static final String PLAYER_ROLE_CEO       = "CEO";
    public static final String PLAYER_ROLE_NERD_AHH  = "NERD";
    public static final String PLAYER_ROLE_RICH_AHH  = "RICH";

    public static final String PLAYER_1_COLOR  = "#112E81";
    public static final String PLAYER_2_COLOR  = "#4647AE";
    public static final String PLAYER_3_COLOR  = "#4382DF";
    public static final String PLAYER_4_COLOR  = "#AACCD6";

    static
    {
        try { CUSTOM_FONT = Font.loadFont(new FileInputStream("assets/font.ttf"), 12); } catch (Exception e) {}

        SECTOR_REWARDS_HM.put(SECTOR_TYPE_AI, REWARD_TYPE_AI);
        SECTOR_REWARDS_HM.put(SECTOR_TYPE_FINTECH, REWARD_TYPE_FINTECH);
        SECTOR_REWARDS_HM.put(SECTOR_TYPE_CLOUD, REWARD_TYPE_CLOUD);
        SECTOR_REWARDS_HM.put(SECTOR_TYPE_IP, REWARD_TYPE_IP);
        SECTOR_REWARDS_HM.put(SECTOR_TYPE_DATA, REWARD_TYPE_DATA);
        SECTOR_REWARDS_HM.put(SECTOR_TYPE_REGU, REWARD_TYPE_REGU);

        SECTOR_COLORS_HM.put(SECTOR_TYPE_AI, "#121358");
        SECTOR_COLORS_HM.put(SECTOR_TYPE_FINTECH, "#36ADA3");
        SECTOR_COLORS_HM.put(SECTOR_TYPE_CLOUD, "#2F578A");
        SECTOR_COLORS_HM.put(SECTOR_TYPE_IP, "#232F72");
        SECTOR_COLORS_HM.put(SECTOR_TYPE_DATA, "#640D5F");
        SECTOR_COLORS_HM.put(SECTOR_TYPE_REGU, "#111111");

        Map<String, Integer> __mvpCost = new HashMap<String, Integer>();
        __mvpCost.put(REWARD_TYPE_AI, 1);
        __mvpCost.put(REWARD_TYPE_FINTECH, 1);
        __mvpCost.put(REWARD_TYPE_CLOUD, 1);
        __mvpCost.put(REWARD_TYPE_IP, 0);
        __mvpCost.put(REWARD_TYPE_DATA, 1);
        MVP_COST.add(__mvpCost);

        Map<String, Integer> __unicornCost = new HashMap<String, Integer>();
        __unicornCost.put(REWARD_TYPE_AI, 0);
        __unicornCost.put(REWARD_TYPE_FINTECH, 0);
        __unicornCost.put(REWARD_TYPE_CLOUD, 2);
        __unicornCost.put(REWARD_TYPE_IP, 0);
        __unicornCost.put(REWARD_TYPE_DATA, 3);
        UNICORN_COST.add(__unicornCost);
    }
}