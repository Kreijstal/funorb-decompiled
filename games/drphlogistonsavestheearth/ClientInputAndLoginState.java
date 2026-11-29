/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientInputAndLoginState {
    static int[] field_a;
    static volatile int field_c;
    static boolean field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 != 24) {
          field_a = (int[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_z = "dk.A(";
        field_c = 0;
        field_a = new int[]{0, 48, 48, 48, 48, 48, 48, 96, 24, 48, 96, 24, 48, 0};
    }
}
