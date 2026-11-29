/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KerrusDebriefAndSceneryResources {
    static String field_d;
    static byte[][][] field_c;
    static String field_b;
    static String field_e;
    static RgbSprite[] field_f;
    static EmailAvailabilityRequest field_a;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_d = null;
          field_f = null;
          field_b = null;
          field_c = (byte[][][]) null;
          field_a = null;
          field_e = null;
          return;
        }
        KerrusDebriefAndSceneryResources.clearStaticReferences(true);
        field_d = null;
        field_f = null;
        field_b = null;
        field_c = (byte[][][]) null;
        field_a = null;
        field_e = null;
    }

    static {
        field_z = "c.A(";
        field_d = "Level time: <col=ffffff>";
        field_b = "Kerrus";
        field_e = "Time: <col=ffffff>";
    }
}
