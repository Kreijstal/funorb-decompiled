/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GameAssetState {
    static int[] field_g;
    static InputValidationStatus field_d;
    static int field_i;
    static String field_j;
    static ViewportSizingController field_b;
    static String field_e;
    static String field_c;
    static String field_f;
    static String field_h;
    static int field_k;
    static Calendar field_l;
    static String field_m;
    static Archive field_a;

    final static int getAccountRequestParameter(int param0) {
        if (param0 != -27737) {
          return -43;
        }
        return ReflectionCheckRequest.field_q;
    }

    final static String readGamePacketString(int param0) {
        if (param0 != -14700) {
          GameAssetState.readGamePacketString(23);
          return LevelEditor.field_j.readString(-1);
        }
        return LevelEditor.field_j.readString(-1);
    }

    final static void clearMouseListenerReference(byte param0) {
        int var1 = 0;
        Object var2 = null;
        Throwable var3 = null;
        Throwable decompiledCaughtException = null;
        var1 = 23 / ((-57 - param0) / 59);
        if (null == BattleMessage.field_g) {
          return;
        }
        var2 = BattleMessage.field_g;
        synchronized (var2) {
          BattleMessage.field_g = null;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_h = null;
        field_m = null;
        field_g = null;
        field_a = null;
        field_j = null;
        if (param0 == 0) {
          field_e = null;
          field_d = null;
          field_c = null;
          field_l = null;
          field_f = null;
          return;
        }
    }

    static {
        field_g = new int[4];
        field_e = "Damage: ";
        field_b = null;
        field_j = "Squiddy";
        field_c = "    4th level";
        field_d = new InputValidationStatus();
        field_h = "Vigilante";
        field_f = "Centre on unit";
        field_k = 0;
        field_m = "HLC-101";
        field_l = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
