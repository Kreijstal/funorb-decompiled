/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ButtonSpritesAndOverlayState {
    static int field_f;
    static String field_e;
    static RgbSprite[] field_c;
    static String field_a;
    static int field_b;
    static int field_d;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_a = null;
        if (param0 != 38) {
          return;
        }
        field_c = null;
    }

    final static int[] createAchievementProgressBuffer(int param0) {
        int var1 = -96 / ((21 - param0) / 38);
        return new int[8];
    }

    static {
        field_e = "Waiting for sound effects";
        field_a = "Orb points: <%0>";
        field_b = 0;
    }
}
