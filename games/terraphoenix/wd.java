/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class wd {
    static boolean field_b;
    static int field_a;
    private static String field_z;

    final static void initializePunctuationKeyMappings(boolean param0) {
        lf.field_a[61] = 27;
        lf.field_a[47] = 73;
        lf.field_a[45] = 26;
        lf.field_a[93] = 43;
        lf.field_a[520] = 59;
        if (!param0) {
          lf.field_a[222] = 58;
          lf.field_a[192] = 28;
          lf.field_a[44] = 71;
          lf.field_a[46] = 72;
          lf.field_a[59] = 57;
          lf.field_a[91] = 42;
          lf.field_a[92] = 74;
          return;
        }
        wd.initializePunctuationKeyMappings(true);
        lf.field_a[222] = 58;
        lf.field_a[192] = 28;
        lf.field_a[44] = 71;
        lf.field_a[46] = 72;
        lf.field_a[59] = 57;
        lf.field_a[91] = 42;
        lf.field_a[92] = 74;
    }

    static {
        field_z = "wd.A(";
    }
}
