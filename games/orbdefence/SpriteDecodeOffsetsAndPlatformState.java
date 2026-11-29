/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteDecodeOffsetsAndPlatformState {
    static int[] field_a;
    static String field_b;
    static PlatformTaskDispatcher field_c;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        if (param0 > -68) {
          SpriteDecodeOffsetsAndPlatformState.clearStaticReferences((byte) 74);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "wc.A(";
        field_b = "ACHIEVEMENTS";
    }
}
