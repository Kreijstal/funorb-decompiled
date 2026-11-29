/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RankingRatioNumeratorColumn {
    static String field_c;
    static int[] field_a;
    static int[] field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 4) {
          field_a = (int[]) null;
          field_b = null;
          field_c = null;
          return;
        }
        field_b = null;
        field_c = null;
    }

    static {
        field_z = "kk.A(";
        field_c = "Loading patches";
        field_a = new int[4];
    }
}
