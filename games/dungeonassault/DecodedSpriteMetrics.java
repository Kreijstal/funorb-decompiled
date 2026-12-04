/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DecodedSpriteMetrics {
    static java.awt.Color field_d;
    static String field_b;
    static int[] field_f;
    static RgbSprite field_c;
    static int field_e;
    static String field_a;

    final static void drawVerticalFrameTrim(int param0, int param1, int param2, int param3, int param4, int param5) {
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var7Lifetime1;
        int var7Lifetime2;
        var8 = DungeonAssault.field_K;
        try {
          var6_int = VolumeAdjustedMusicTrack.field_g.field_d;
          if (param3 == param4) {
            param2 = param2 + var6_int;
            param0 = param0 - var6_int;
          }
          NormalMappedRenderTargetStack.saveRenderTarget();
          if (2 == param5) {
            param0 = param0 - var6_int;
          }
          SoftwareRasterizer.setClip(param1, param2, 8 + param1, param0 + param2);
          for (var7 = 0; var7 < param0; var7 = var7 + MatchingFieldValidator.field_o.field_b) {
            MatchingFieldValidator.field_o.drawOpaque(param1, param2 + var7);
          }
          NormalMappedRenderTargetStack.restoreRenderTarget();
          if (2 == param3) {
            DungeonRoomType.field_w.drawFlippedHorizontal(param1, -var6_int + param2);
          }
          if (param5 == 2) {
            DungeonRoomType.field_w.draw(param1, param0 + param2);
          }
          if (1 == param3) {
            for (var7Lifetime1 = 0; 8 > var7Lifetime1; var7Lifetime1++) {
              SoftwareRasterizer.drawHorizontalLineAlpha(param1, var7Lifetime1 + param2, 8, 0, -(var7Lifetime1 * 24) + 192);
            }
          }
          if (1 != param5) {
            return;
          }
          for (var7Lifetime2 = 0; var7Lifetime2 < 8; var7Lifetime2++) {
            SoftwareRasterizer.drawHorizontalLineAlpha(param1, param2 + (param0 - 1) - var7Lifetime2, 8, 0, 192 - var7Lifetime2 * 24);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var6), "jc.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static boolean isAccountNameSeparator(char param0, int param1) {
        int var2 = 82 % ((-4 - param1) / 40);
        if (param0 == 160) {
          return true;
        }
        if (32 == param0) {
          return true;
        }
        if (param0 == 95) {
          return true;
        }
        if (param0 != 45) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_a = null;
        field_c = null;
        field_b = null;
        field_d = null;
        if (param0 != 0) {
          field_c = (RgbSprite) null;
        }
    }

    static {
        field_b = "<col=8B8B2E>Flee</col> - Attempt to avoid combat";
        field_d = new java.awt.Color(10040319);
        field_e = 0;
        field_a = "Renown lost: ";
    }
}
