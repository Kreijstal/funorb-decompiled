/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static int[] field_b;
    static char[] field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -78) {
          field_b = (int[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void buildPanelFrameSprite(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, Sprite[] param8, int param9, int param10, int param11, int param12, int param13) {
        int var14_int = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        try {
          var14_int = AccountServiceResult.field_j[0];
          var15 = AccountServiceResult.field_j[1];
          var16 = var14_int - param0 >> 1;
          if (null == SpriteDecodeAndPreviewSupport.field_a) {
            SpriteDecodeAndPreviewSupport.field_a = new Sprite(var14_int, var15);
          }
          var17 = -param4 + var15 >> 1;
          SpriteDecodeAndPreviewSupport.field_a.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          GzipDecoder.drawNineSlice(param8, param4, param0, (byte) -96, var17, var16);
          SoftwareRasterizer.fillRoundedRectangleAlpha(param7 + var16, param6 + var17, param5, param12, param1, 9186335, 240);
          if (MatchingFieldValidator.field_n == null) {
            MatchingFieldValidator.field_n = new Sprite(var14_int, var15);
          }
          MatchingFieldValidator.field_n.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          SoftwareRasterizer.fillRoundedRectangle(param3 + var16, param2 + var17, param9, param10, param11, 16777215);
          SpriteDecodeAndPreviewSupport.field_a.bindAsRenderTarget();
          SpriteRasterEffects.drawAdditiveWithVerticalIntensityGradient(MatchingFieldValidator.field_n, 0, 0, 0, param13);
          SectorCacheStore.field_f.bindAsTarget(-97);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ne.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ',' + param13 + ')');
        }
    }

    static {
        field_a = new char[]{(char)91, (char)93, (char)35};
        field_b = new int[16];
    }
}
