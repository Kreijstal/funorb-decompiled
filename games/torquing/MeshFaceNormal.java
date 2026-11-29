/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshFaceNormal {
    static int field_d;
    int field_c;
    int field_f;
    int field_a;
    static FullscreenNoticeType field_b;
    static String field_g;
    static String field_e;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_e = null;
        field_g = null;
        if (param0 > -87) {
          field_g = (String) null;
        }
    }

    static {
        field_z = "bl.A(";
        field_b = new FullscreenNoticeType();
        field_g = "You are unable to access this world yet.";
        field_e = "Leap of Faith";
    }
}
