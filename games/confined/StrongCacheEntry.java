/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    static int field_A;
    static String[] field_w;
    static String field_z;
    static String field_y;
    static int[] field_D;
    static int field_B;
    private Object field_v;
    static ResourceArchive field_C;
    static int field_x;

    public static void resetStaticState(int param0) {
        if (param0 == 20) {
          field_w = null;
          field_y = null;
          field_C = null;
          field_z = null;
          field_D = null;
          return;
        }
        field_B = -32;
        field_w = null;
        field_y = null;
        field_C = null;
        field_z = null;
        field_D = null;
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_v = param0;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "oj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean isSoftReference(byte param0) {
        if (param0 > -100) {
          return true;
        }
        return false;
    }

    final Object getValue(int param0) {
        if (param0 != -4) {
          StrongCacheEntry.resetStaticState(-107);
          return this.field_v;
        }
        return this.field_v;
    }

    static {
        field_y = "Unfortunately we are unable to create an account for you at this time.";
        field_z = "<col=FFFFFF>Boss:</col> appears when you fight a boss, and indicates how much of its shield remains.";
        field_w = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
        field_x = 20;
    }
}
