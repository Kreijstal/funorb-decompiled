/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class StartupFlagsAndSoundState {
    static boolean field_a;
    static String field_b;
    static int[] field_d;
    static boolean field_e;
    static RawPcmStream field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        field_c = null;
        if (param0 != 8192) {
          StartupFlagsAndSoundState.clearStaticReferences(-70);
        }
    }

    static {
        field_z = "ve.A(";
        field_b = "This game has been updated! Please reload this page.";
        field_d = new int[8192];
    }
}
