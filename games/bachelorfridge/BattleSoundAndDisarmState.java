/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class BattleSoundAndDisarmState {
    static String field_c;
    static Random field_a;
    static PcmSampleStream field_b;

    final static int lookupCatalogCategoryOrAny(int param0, byte param1, int param2) {
        String var3 = TextInputWidget.field_E[param0][param2];
        var3 = var3.trim();
        int var4 = -84 % ((-28 - param1) / 46);
        var3 = var3.toLowerCase();
        if (var3.equals("anything")) {
          return -1;
        }
        return ((IntegerValueNode) (VerticalScrollbar.field_zb.get(true, (long)var3.hashCode()))).field_h;
    }

    public static void clearClientRandomAndAssets(byte param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 < 67) {
          BattleSoundAndDisarmState.lookupCatalogCategoryOrAny(65, (byte) -106, 41);
        }
    }

    static {
        field_c = "***Disarmed!***";
        field_a = new Random();
    }
}
