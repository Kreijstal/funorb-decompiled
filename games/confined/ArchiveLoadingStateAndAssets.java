/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadingStateAndAssets {
    static double[] field_c;
    static PcmSample field_g;
    static String field_e;
    static PcmSample field_b;
    static boolean field_d;
    static int field_a;
    static String field_f;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_f = null;
        field_c = null;
        field_b = null;
        if (param0 > 44) {
          field_g = null;
          return;
        }
        field_b = (PcmSample) null;
        field_g = null;
    }

    static {
        field_z = "d.A(";
        field_e = "Unable to connect to the data server. Please check any firewall you are using.";
        field_c = new double[]{0.4, 2.6, 0.8, 6.1, 1.2, 5.3, 2.8};
        field_f = "Waiting for animations";
    }
}
