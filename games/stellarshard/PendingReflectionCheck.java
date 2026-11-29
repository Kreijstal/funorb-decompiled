/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingReflectionCheck extends IntrusiveNode {
    int field_s;
    static LoginHandshakeStage field_o;
    PlatformTask[] field_r;
    int[] field_n;
    int field_l;
    int[] field_k;
    PlatformTask[] field_q;
    byte[][][] field_m;
    int[] field_p;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_o = null;
        if (param0 < 81) {
          field_o = (LoginHandshakeStage) null;
        }
    }

    PendingReflectionCheck() {
    }

    static {
        field_z = "lb.A(";
        field_o = new LoginHandshakeStage();
    }
}
