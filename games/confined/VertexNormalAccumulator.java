/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VertexNormalAccumulator {
    int field_f;
    static String field_e;
    int field_b;
    static int[] field_a;
    int field_g;
    int field_c;
    static String field_d;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_d = null;
        if (param0 != -32313) {
          VertexNormalAccumulator.clearStaticReferences(115);
          field_e = null;
          return;
        }
        field_e = null;
    }

    static {
        field_z = "oh.A(";
        field_e = "This weapon upgrade enables#you to pelt your target with a#relentless stream of blasts.";
        field_a = new int[8192];
        field_d = "Email (Login):";
    }
}
