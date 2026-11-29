/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupAudioTiming {
    static LoginProtocolState field_b;
    static int field_a;
    private static String field_z;

    public static void resetStaticState(int param0) {
        if (param0 != -2355) {
          field_a = 71;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "u.A(";
        field_b = new LoginProtocolState();
    }
}
