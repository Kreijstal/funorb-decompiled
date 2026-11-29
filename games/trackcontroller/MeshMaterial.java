/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshMaterial {
    static String field_d;
    static int field_c;
    static String field_e;
    static IntrusiveDeque field_f;
    int field_a;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_f = null;
        field_e = null;
        if (param0 < 55) {
          field_e = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "cg.A(";
        field_d = "Unpacking graphics";
        field_e = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
        field_b = "Quit to website";
    }
}
