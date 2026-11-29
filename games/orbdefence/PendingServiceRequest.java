/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingServiceRequest extends IntrusiveNode {
    static byte[][][] field_g;
    static int[] field_j;
    static String field_h;
    static PlatformTaskDispatcher field_i;
    byte[] field_l;
    static int field_k;
    int field_f;

    public static void clearStaticReferences(boolean param0) {
        field_g = (byte[][][]) null;
        field_i = null;
        if (param0) {
          field_j = null;
          field_h = null;
          return;
        }
        PendingServiceRequest.clearStaticReferences(false);
        field_j = null;
        field_h = null;
    }

    private PendingServiceRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_k = 256;
        field_h = "Email (Login):";
    }
}
