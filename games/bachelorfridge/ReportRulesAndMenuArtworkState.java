/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ReportRulesAndMenuArtworkState extends LobbySpectateAndArchiveState {
    static Sprite field_p;
    static String field_q;
    static Random field_o;
    static String[] field_r;
    static int field_n;
    static String field_l;
    static Sprite field_m;

    final static int getCalendarMonthLength(int param0, int param1, byte param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (param0 != 1) {
          var3 = -80 / ((param2 - 82) / 44);
          return ShapeRasterState.field_e[param0];
        }
        if (CreatureActor.isLeapYear(30, param1)) {
          return 29;
        }
        var3Lifetime1 = -80 / ((param2 - 82) / 44);
        return ShapeRasterState.field_e[param0];
    }

    public static void releaseStatics(int param0) {
        field_p = null;
        field_m = null;
        int var1 = -87 % ((param0 - 37) / 34);
        field_o = null;
        field_q = null;
        field_l = null;
        field_r = null;
    }

    static {
        field_r = new String[]{"Tomato Sauce", "Cheese", "Ice Cream", "Wafer", "Curry Sauce", "Naan", "Stamina up", "Stamina down", "Speed up", "Speed down", "Fisticuffs up", "Fisticuffs down", "Flingstuff up", "Flingstuff down", "Regen", "Damage over time", "Random status", "Explosion", "Invincible", "Limited Exits", "Objective", "Pit", "Impossible", "Player 1 flag", "Player 2 flag", "Player 3 flag", "Player 4 flag", "Snow", "Ice block", "Milk", "Jam", "Sauce", "Radiation", "Radiation", "Nuke", "Time bomb", "Vending machine", "Clam", "Fun-size Pizza", "Combat Dummy"};
        field_q = "A detailed explanation of each rule can be found through the link on our website.<br>(in the Help Section)";
        field_l = "Yes";
    }
}
