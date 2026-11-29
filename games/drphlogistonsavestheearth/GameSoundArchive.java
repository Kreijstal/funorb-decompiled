/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameSoundArchive {
    static String[] field_a;
    static IntrusiveDeque field_e;
    static ResourceArchive field_b;
    static double[] field_c;
    static long field_d;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_e = null;
        if (param0 == 1) {
          field_c = null;
          field_a = null;
          return;
        }
        field_b = (ResourceArchive) null;
        field_c = null;
        field_a = null;
    }

    static {
        field_z = "aa.A(";
        field_a = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
        field_e = new IntrusiveDeque();
        field_c = new double[]{50.0, 150.0, 50.0, 5.0, 5.0, 50.0, 1.0, 50.0, 1.0, 1.0, 1.0, 50.0, 1.0, 1.0, 1.0, 50.0, 50.0, 50.0, 50.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 100.0, 100.0, 100.0, 100.0, 50.0, 1.0, 25.0, 150.0, 50.0, 5.0, 1.0, 50.0, 1.0, 1.0, 1.0, 1.0, 50.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0};
    }
}
