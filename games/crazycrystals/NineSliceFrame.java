/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    static RgbSprite[] field_b;
    private RgbSprite[] field_a;

    public static void clearSharedFrameSprites(int param0) {
        if (param0 != 0) {
          NineSliceFrame.getLoginRequiredPromptLine(false, 74, true, true);
          field_b = null;
          return;
        }
        field_b = null;
    }

    NineSliceFrame(RgbSprite[] param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawFrame(int param0, int param1, int param2, int param3, int param4) {
        if (param1 == 2) {
          NineSliceRenderer.drawNineSlice(this.field_a, param3, param2, param0, param4, param1 ^ -73);
          return;
        }
        field_b = (RgbSprite[]) null;
        NineSliceRenderer.drawNineSlice(this.field_a, param3, param2, param0, param4, param1 ^ -73);
    }

    final static String getLoginRequiredPromptLine(boolean param0, int param1, boolean param2, boolean param3) {
        int var4;
        var4 = param1;
        if (param0) {
          var4 += 4;
        }
        if (param3) {
          var4 += 2;
        }
        if (!param2) {
          return PuzzleTile.field_h[var4];
        }
        var4++;
        return PuzzleTile.field_h[var4];
    }

    static {
    }
}
