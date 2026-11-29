/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class MenuLevelViews {
    static Random field_e;
    static int field_d;
    static int field_b;
    static long field_a;
    static AsyncUrlDownload field_c;
    static LevelView[] field_f;

    final static void setPopupMenuGeometry(int param0, int param1, int param2, int param3) {
        AccountNameValidationResult.field_a = param3;
        if (param1 != 0) {
          field_d = -71;
          LevelGrid.field_n = param0;
          ContentTransitionDialog.field_db = param2;
          return;
        }
        LevelGrid.field_n = param0;
        ContentTransitionDialog.field_db = param2;
    }

    public static void resetStaticState(byte param0) {
        field_e = null;
        field_f = null;
        field_c = null;
        if (param0 >= -12) {
          field_b = -26;
        }
    }

    static {
        field_e = new Random();
        field_b = 0;
        field_f = new LevelView[17];
    }
}
