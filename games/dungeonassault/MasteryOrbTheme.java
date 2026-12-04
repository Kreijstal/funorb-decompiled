/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MasteryOrbTheme {
    static int field_a;
    static String field_b;
    static int[] field_c;

    final static void setTargetFrameRate(int param0, int param1) {
        int var2 = -12 % ((param1 + 24) / 61);
        MeshRenderTables.field_e = 1000000000L / (long)param0;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 16760896) {
          return;
        }
        field_c = null;
    }

    static {
        field_b = "Orbs of Mastery";
        field_c = CheckboxWidget.buildColorRamp(16760896, 12615712, 64);
    }
}
