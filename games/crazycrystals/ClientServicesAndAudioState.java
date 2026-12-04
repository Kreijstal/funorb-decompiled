/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientServicesAndAudioState {
    static PlatformTaskDispatcher field_b;
    static AudioOutput field_c;
    static String field_d;
    static int field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 < 5) {
          return;
        }
        field_d = null;
        field_c = null;
    }

    static {
        field_z = "gf.A(";
        field_d = "Waiting for extra data";
    }
}
