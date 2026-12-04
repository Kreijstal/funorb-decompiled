/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PointerAndTextureVariantState {
    static volatile int field_a;
    static boolean field_b;
    private static String field_z;

    final static boolean usesAlternateTexturePixelProcessing(int param0, byte param1) {
        if (param1 > -71) {
          PointerAndTextureVariantState.usesAlternateTexturePixelProcessing(-17, (byte) 116);
          if (param0 == 1) {
            return false;
          }
          if (param0 != 7) {
            return true;
          }
          return false;
        }
        if (param0 == 1) {
          return false;
        }
        if (param0 != 7) {
          return true;
        }
        return false;
    }

    static {
        field_z = "sj.A(";
        field_a = -1;
    }
}
