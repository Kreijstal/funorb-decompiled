/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelSelectionArtwork {
    static IntrusiveDeque field_e;
    static RgbSprite field_f;
    static ResourceArchive field_a;
    static RgbSprite[] field_b;
    static String field_d;
    static int[] field_g;
    static String field_h;
    static String field_c;

    final static int multiplyFixedPoint16(int param0, int param1, byte param2) {
        int var5 = 27 / ((param2 - 22) / 37);
        int var3 = param1 >> 16;
        int var4 = 65535 & param1;
        int var6 = param0 >> 16;
        int var7 = 65535 & param0;
        return var3 * param0 + var6 * var4 + (var4 * var7 >> 16);
    }

    public static void clearAppletDrawingReferences(byte param0) {
        if (param0 >= 118) {
          field_d = null;
          field_e = null;
          field_b = null;
          field_c = null;
          field_f = null;
          field_h = null;
          field_a = null;
          field_g = null;
          return;
        }
        LevelSelectionArtwork.multiplyFixedPoint16(1, -121, (byte) -67);
        field_d = null;
        field_e = null;
        field_b = null;
        field_c = null;
        field_f = null;
        field_h = null;
        field_a = null;
        field_g = null;
    }

    static {
        field_e = new IntrusiveDeque();
        field_h = "Type your password again to make sure it's correct";
        field_c = "End Game";
    }
}
