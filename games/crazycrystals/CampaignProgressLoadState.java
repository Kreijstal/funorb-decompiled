/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CampaignProgressLoadState {
    static boolean field_b;
    static PcmSample field_a;
    private static String field_z;

    public static void resetStaticState(int param0) {
        if (param0 != 33469985) {
          field_b = true;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_z = "jc.A(";
    }
}
