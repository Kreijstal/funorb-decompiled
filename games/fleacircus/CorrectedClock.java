/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CorrectedClock {
    static int field_b;
    static int[] field_j;
    static String field_g;
    static String field_i;
    static BitmapFont field_a;
    static boolean field_e;
    static int field_h;
    static int[] field_d;
    static IndexedSprite field_f;
    static int[] field_c;

    final synchronized static long correctedCurrentTimeMillis(byte param0) {
        long var1 = 0L;
        long var1Lifetime1;
        if (param0 >= -17) {
          CorrectedClock.correctedCurrentTimeMillis((byte) 69);
          var1 = System.currentTimeMillis();
          if (var1 < TrigonometricLookupTables.field_k) {
            LabeledWidgetContainer.field_P = LabeledWidgetContainer.field_P + (TrigonometricLookupTables.field_k - var1);
            TrigonometricLookupTables.field_k = var1;
            return var1 + LabeledWidgetContainer.field_P;
          }
          TrigonometricLookupTables.field_k = var1;
          return var1 + LabeledWidgetContainer.field_P;
        }
        var1Lifetime1 = System.currentTimeMillis();
        if (var1Lifetime1 >= TrigonometricLookupTables.field_k) {
          TrigonometricLookupTables.field_k = var1Lifetime1;
          return var1Lifetime1 + LabeledWidgetContainer.field_P;
        }
        LabeledWidgetContainer.field_P = LabeledWidgetContainer.field_P + (TrigonometricLookupTables.field_k - var1Lifetime1);
        TrigonometricLookupTables.field_k = var1Lifetime1;
        return var1Lifetime1 + LabeledWidgetContainer.field_P;
    }

    public static void clearStaticReferences(int param0) {
        field_i = null;
        if (param0 != 0) {
          return;
        }
        field_j = null;
        field_f = null;
        field_d = null;
        field_c = null;
        field_a = null;
        field_g = null;
    }

    static {
        field_j = new int[8192];
        field_h = 0;
        field_i = "achievements to collect";
        field_d = new int[8192];
        field_b = 0;
    }
}
