/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VineAndMenuLayoutSupport {
    static ViewportSizingController field_a;
    static int[] field_c;
    static int field_b;
    static Sprite field_d;

    final static void drawVine(int param0) {
        int var1_int = 0;
        float var2 = 0.0f;
        float var3 = 0.0f;
        int var4 = 0;
        int var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0 != -2865) {
            VineAndMenuLayoutSupport.clearStaticReferences((byte) -111);
          }
          SoftwareRasterizer.setClip(80, 0, 560, 480);
          for (var1_int = 0; var1_int < 16; var1_int++) {
            var2 = -HuffmanDecoder.field_d[1 + var1_int].field_e[0] + HuffmanDecoder.field_d[var1_int].field_e[0];
            var3 = -HuffmanDecoder.field_d[1 + var1_int].field_e[1] + HuffmanDecoder.field_d[var1_int].field_e[1];
            var4 = (int)(65535.0 * (TextLineMetrics.field_b - Math.atan2((double)var3, (double)var2) - 1.5707963267948966) / 6.283185307179586);
            StartupStatusAndSpriteResources.field_a[0].drawRotatedAboutNearest(StartupStatusAndSpriteResources.field_a[0].field_m << 3, 0, (int)HuffmanDecoder.field_d[var1_int].field_e[0] << 4, (int)HuffmanDecoder.field_d[var1_int].field_e[1] << 4, var4, 4096);
          }
          SoftwareRasterizer.setClip(0, 0, 640, 480);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ci.C(" + param0 + ')');
        }
    }

    final static void defineMenuPageLayout(int param0, int param1, int param2, int param3, int param4, int[] param5, int param6) {
        if (param0 != 30380) {
          return;
        }
        try {
          CacheValueEntry.field_j[param4] = param5;
          VineAndMusicSupport.field_a[param4] = param1;
          RasterRestoreAndSpriteSupport.field_c[param4] = param2;
          ReflectionCheckRequest.field_r[param4] = param6;
          SliderPainter.field_b[param4] = param3;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ci.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        int var1 = -69 % ((-87 - param0) / 32);
        field_a = null;
        field_c = null;
    }

    final static boolean getAccountRegistrationOption(byte param0) {
        if (param0 != 78) {
          VineAndMenuLayoutSupport.clearStaticReferences((byte) -103);
        }
        return LevelArchiveAndAudioSupport.field_c;
    }

    static {
        field_c = new int[8192];
        field_a = null;
    }
}
