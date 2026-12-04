/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshProjectionScratch extends IntrusiveNode {
    static int[] field_f;
    static int[] field_g;

    private MeshProjectionScratch() throws Throwable {
        throw new Error();
    }

    public static void releaseStatics(int param0) {
        field_f = null;
        field_g = null;
        if (param0 < 78) {
          field_g = (int[]) null;
        }
    }

    static {
        field_g = new int[]{2, 20, 21, 6, 5, 13};
        field_f = new int[8192];
    }
}
