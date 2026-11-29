/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardModeAndSpriteResources {
    static ResourceArchive field_a;
    static int[] field_c;
    static byte[] field_e;
    static byte[] field_d;
    static IndexedSprite[] field_b;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 == 8) {
          field_e = null;
          field_c = null;
          field_d = null;
          return;
        }
        LeaderboardModeAndSpriteResources.clearStaticReferences(-114);
        field_e = null;
        field_c = null;
        field_d = null;
    }

    final static RgbSprite[] createBeveledFrameSprites(int param0, int param1, int param2, int param3) {
        if (param0 != 18457) {
          return (RgbSprite[]) null;
        }
        return MarkerSliderWidget.buildNineSliceFrameSprites(1, param2, param0 - 2695, param1, param3);
    }

    static {
        field_c = new int[]{8, 7};
        field_e = new byte[520];
    }
}
