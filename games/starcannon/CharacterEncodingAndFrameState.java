/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CharacterEncodingAndFrameState {
    static IntrusiveDeque field_a;
    static int field_b;
    static char[] field_c;
    static String field_d;

    public static void clearStaticReferences(byte param0) {
        int var1 = 95 % ((param0 + 65) / 53);
        field_c = null;
        field_d = null;
        field_a = null;
    }

    final static void drawStartupOrMenuFrame(int param0, java.awt.Canvas param1, boolean param2) {
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        var4 = StarCannon.field_A;
        try {
          if (IntrusiveDeque.field_d < 10) {
            var3_int = 0;
            if (BossSpritesAndAccountHints.field_b) {
              BossSpritesAndAccountHints.field_b = false;
              var3_int = 1;
            }
            SliderTrackRenderer.drawStartupProgressBar(SignupAndLowGraphicsResources.getCommonUiLoadProgress((byte) -128), LogoMeshAndSoftwareDrawing.field_d, LoadingTextAndAchievementArtwork.formatAssetLoadingStatus(-127), var3_int != 0, param0 - 28066);
          } else {
            if (StartupAndTriangleRenderingSupport.isStartupLogoAnimationFinished(param0 - 436)) {
              if (LoginScreenState.field_a != 0) {
                TextHotspotBounds.drawLoadingDialogToCanvas(param1, (byte) 67);
              } else {
                NodeHashTableWithCursor.drawLoadingOverlay(param2, false, (byte) 114);
                ClientClockAndFramePresentation.drawRasterToCanvas(param1, 0, 0, -23466);
              }
            } else {
              SoftwareRasterizer.clearRaster();
              MusicTrackData.drawStartupLogoFrame(240, (byte) -95, 320);
              ClientClockAndFramePresentation.drawRasterToCanvas(param1, 0, 0, param0 - 23786);
            }
          }
          if (param0 == 320) {
            return;
          }
          CharacterEncodingAndFrameState.clearStaticReferences((byte) 1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("ee.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_a = new IntrusiveDeque();
        field_c = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
    }
}
