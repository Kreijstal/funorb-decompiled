/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameAudioAndFullscreenSupport {
    static RendererBitmapFont titleFont;
    static PcmSample[] field_c;
    static BitmapFontMetrics bigFontMetrics;

    final static java.awt.Frame openFullscreenFrame(SystemTaskService param0, int param1, int param2, int param3, int param4, int param5) {
        String stackIn_46_2 = null;
        int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (!param0.isFullscreenAvailable((byte) 84)) {
            return null;
          }
          if (param3 == 0) {
            DisplayMode[] var10 = RenderEffect.enumerateDisplayModes(param0, 1175069442);
            DisplayMode[] var6 = var10;
            if (var6 == null) {
              Object stackIn_8_0 = null;
              return (java.awt.Frame) (stackIn_8_0);
            }
            boolean var7_int = false;
            for (int var8 = 0; var8 < var10.length; var8++) {
              if (param1 == var10[var8].field_f &&
                var10[var8].field_b == param2 && ((param4 == 0 ||
                var10[var8].field_a == param4) &&
                (!var7_int ||
                !(param3 >= var10[var8].field_d)))) {
                param3 = var10[var8].field_d;
                var7_int = true;
              }
            }
            if (!var7_int) {
              Object stackIn_29_0 = null;
              return (java.awt.Frame) (stackIn_29_0);
            }
          }
          SystemTask var11 = param0.requestFullscreenEnter(param1, -83, param4, param2, param3);
          while (var11.status == 0) {
            IntrusiveNode.sleepMillis(10L, false);
          }
          java.awt.Frame var7 = (java.awt.Frame) (var11.result);
          if (var7 == null) {
            Object stackIn_35_0 = null;
            return (java.awt.Frame) (stackIn_35_0);
          }
          if (param5 != 29742) {
            java.awt.Frame stackIn_38_0 = (java.awt.Frame) null;
            return stackIn_38_0;
          }
          if (var11.status != 2) {
            return var7;
          }
          TextureFilter.exitFullscreenAndDisposeFrame(param5 ^ 30691, param0, var7);
          Object stackIn_42_0 = null;
          return (java.awt.Frame) (stackIn_42_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6_ref = decompiledCaughtException;
          RuntimeException stackIn_45_0 = var6_ref;
          StringBuilder stackIn_45_1 = new StringBuilder().append("kn.A(");
          if (param0 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_45_0), ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          bigFontMetrics = (BitmapFontMetrics) null;
        }
        titleFont = null;
        field_c = null;
        bigFontMetrics = null;
    }

    final static IndexedSprite[] buildDecodedIndexedSpriteFrames(int param0) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var1 = -37 / ((19 - param0) / 57);
        IndexedSprite[] var2 = new IndexedSprite[SingleChildWidgetContainer.field_t];
        for (int var3 = 0; var3 < SingleChildWidgetContainer.field_t; var3++) {
          var2[var3] = new IndexedSprite(SpriteDecodeWidthAndCanvasPaintState.field_a, JaggrabDownloader.field_i, FullscreenNoticeType.field_a[var3], RidgedNoiseVolume.field_j[var3], SpriteWidthAndTextureCoordinateState.field_b[var3], LegacyOpenGlCubeTextureProvider.field_e[var3], IndexedSpritePixelScratch.field_a[var3], ProceduralTextureNode.field_e);
        }
        OpenGlUnderwaterEffect.clearSpriteDecodeBuffers(1);
        return var2;
    }

    static {
    }
}
