/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreNameEntry {
    String primaryName;
    static int field_b;
    static String field_c;
    boolean usedInUniqueView;
    static boolean field_a;
    static Sprite field_d;
    String alternateName;

    final static boolean hasEitherVertexFlagGroup(int param0, int param1, int param2) {
        if (param1 != 544) {
          field_c = (String) null;
        }
        return (((param0 & 24) != 0 ? 1 : 0) | ((param0 & 544) == 544 ? 1 : 0)) != 0;
    }

    public static void clearHighscoreNameEntryAssets(int param0) {
        field_c = null;
        field_d = null;
        if (param0 != -11760) {
          HighscoreNameEntry.buildDecodedRgbSprites(20);
        }
    }

    final static MonochromeBitmapFont loadNamedMonochromeFont(ResourceArchive param0, String param1, String param2, ResourceArchive param3, int param4) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        String stackIn_16_2 = null;
        try {
          if (param4 != 24) {
            HighscoreNameEntry.buildDecodedRgbSprites(-112);
          }
          int var5_int = param0.getGroupIdByName(param2, 0);
          int var6 = param0.getFileIdByName(-79, var5_int, param1);
          MonochromeBitmapFont stackIn_3_0 = TaggedUiOptionAndLogoState.loadMonochromeFont(param0, var6, -112, var5_int, param3);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var5;
          StringBuilder stackIn_6_1 = new StringBuilder().append("gl.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          StringBuilder stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    final static MonochromeBitmapFont buildDecodedMonochromeFont(byte[] param0, int param1) {
        String stackIn_10_2 = null;
        try {
          if (param0 == null) {
            Object stackIn_2_0 = null;
            return (MonochromeBitmapFont) (stackIn_2_0);
          }
          MonochromeBitmapFont var2 = new MonochromeBitmapFont(param0, FullscreenNoticeType.field_a, RidgedNoiseVolume.field_j, SpriteWidthAndTextureCoordinateState.field_b, LegacyOpenGlCubeTextureProvider.field_e, IndexedSpritePixelScratch.field_a);
          OpenGlUnderwaterEffect.clearSpriteDecodeBuffers(1);
          if (param1 != 544) {
            field_a = false;
          }
          MonochromeBitmapFont stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var2_ref;
          StringBuilder stackIn_9_1 = new StringBuilder().append("gl.E(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final static Sprite[] buildDecodedRgbSprites(int param0) {
        int var7 = AceOfSkies.obfuscationControl ? 1 : 0;
        Sprite[] var1 = new Sprite[SingleChildWidgetContainer.field_t];
        for (int var2 = param0; var2 < SingleChildWidgetContainer.field_t; var2++) {
          int var3 = LegacyOpenGlCubeTextureProvider.field_e[var2] * SpriteWidthAndTextureCoordinateState.field_b[var2];
          byte[] var4 = IndexedSpritePixelScratch.field_a[var2];
          int[] var5 = new int[var3];
          for (int var6 = 0; var3 > var6; var6++) {
            var5[var6] = ProceduralTextureNode.field_e[CanvasListenerRegistration.bitwiseAnd(255, (int) var4[var6])];
          }
          var1[var2] = new Sprite(SpriteDecodeWidthAndCanvasPaintState.field_a, JaggrabDownloader.field_i, FullscreenNoticeType.field_a[var2], RidgedNoiseVolume.field_j[var2], SpriteWidthAndTextureCoordinateState.field_b[var2], LegacyOpenGlCubeTextureProvider.field_e[var2], var5);
        }
        OpenGlUnderwaterEffect.clearSpriteDecodeBuffers(1);
        return var1;
    }

    static {
        field_c = "start game";
    }
}
