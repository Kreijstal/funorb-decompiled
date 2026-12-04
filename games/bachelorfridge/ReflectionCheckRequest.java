/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    PlatformTask[] field_j;
    static String field_h;
    int[] field_g;
    PlatformTask[] field_i;
    byte[][][] field_f;
    int[] field_m;
    int field_k;
    int[] field_l;
    int field_n;
    private static String field_z;

    public static void releaseStatics(int param0) {
        if (param0 != -2779) {
          return;
        }
        field_h = null;
    }

    ReflectionCheckRequest() {
    }

    static {
        field_z = "fka.A(";
        field_h = "Find opponent";
    }
}
