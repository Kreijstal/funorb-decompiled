/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RenderbufferIdScratch {
    static int[] field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -7978) {
          RenderbufferIdScratch.clearStaticReferences(37);
        }
    }

    static {
        field_z = "at.A(";
        field_a = new int[1];
    }
}
