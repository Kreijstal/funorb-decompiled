/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TallyAnimationData {
    static PcmSample field_a;
    static int[] field_c;
    static Vector field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 > 75) {
          field_a = null;
          field_c = null;
          field_b = null;
          return;
        }
        field_a = (PcmSample) null;
        field_a = null;
        field_c = null;
        field_b = null;
    }

    final static int getAccountCreationAge(int param0) {
        if (param0 != 6) {
          return -98;
        }
        return MirrorTile.field_n;
    }

    static {
        field_c = new int[]{12, 12, 12, 12, 12, 12, 12, 12, 18, 6, 6, 18, 22, 24, 24, 24, 24, 24, 24, 24, 27, 26, 21};
    }
}
