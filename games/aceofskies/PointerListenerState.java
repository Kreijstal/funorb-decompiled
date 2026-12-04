/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PointerListenerState {
    static Object field_a;
    static int[] field_d;
    static MouseInputHandler field_b;
    static int[] field_c;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 < -25) {
          field_c = null;
          field_d = null;
          field_a = null;
          return;
        }
        PointerListenerState.clearStaticReferences((byte) -66);
        field_c = null;
        field_d = null;
        field_a = null;
    }

    static {
        field_z = "ho.A(";
        field_d = new int[256];
        field_b = new MouseInputHandler();
        field_c = new int[16];
    }
}
