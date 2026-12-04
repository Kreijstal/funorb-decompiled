/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteDecodeWidthAndCanvasPaintState {
    static IntrusiveDeque field_b;
    static int field_a;

    final static void drawClientStartupFrame(byte param0, java.awt.Canvas param1, boolean param2) {
        String stackIn_17_2 = null;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param0 != 21) {
            field_a = -115;
          }
          if (!(SectorCacheStore.field_c >= 10)) {
            boolean var3_int = false;
            if (AceOfSkies.field_J) {
              AceOfSkies.field_J = false;
              var3_int = true;
            }
            HardwareNormalCubeMapEffect.drawStartupProgressBar(GameAudioAndLoadingImageState.getClientResourceLoadingMessage(-115), OpenGlWaterFogVertexEffect.field_h, param0 ^ 153, MenuScreen.getInterfaceLoadingPercent((byte) 68), (var3_int));
          } else if (!LogoIntroAndResourceState.hasFinishedLogoIntro((byte) -5)) {
            SoftwareRasterizer.clearFramebuffer();
            KeyboardIconAndPasswordTextState.drawStartupLogoAnimation(240, (byte) -4, 320);
            ArchiveIndex.drawRasterToCanvas(0, false, param1, 0);
          } else if (SoundCache.field_d != 0) {
            FullscreenFocusCanvas.drawStartupLoadingScreen(param1, -12);
          } else {
            MaskedPasswordFieldPainter.drawAccountOverlayBackdrop(param2, false, -7395);
            ArchiveIndex.drawRasterToCanvas(0, false, param1, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_16_0 = var3;
          StringBuilder stackIn_16_1 = new StringBuilder().append("pu.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != 240) {
          field_a = -93;
        }
    }

    final static void uploadByteTextureMipmaps(byte param0, int param1, int param2, byte[] param3, int param4, int param5, int param6) {
        String stackIn_31_2 = null;
        int var23 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param6 > 0 &&
            !SoftwareViewportPanel.isPowerOfTwoOrZero(param6, (byte) 32)) {
            throw new IllegalArgumentException("");
          }
          if (param5 > 0 &&
            !SoftwareViewportPanel.isPowerOfTwoOrZero(param5, (byte) 6)) {
            throw new IllegalArgumentException("");
          }
          int var7_int = VertexAttributeFormat.getOpenGlPixelFormatSize(param0 + 59, param1);
          if (param0 != -55) {
            field_a = -4;
          }
          int var8 = 0;
          int stackIn_14_0 = (param5 <= param6) ? param5 : param6;
          int var9 = stackIn_14_0;
          int var10 = param6 >> 1;
          int var11 = param5 >> 1;
          byte[] var12 = param3;
          byte[] var13 = new byte[var10 * (var11 * var7_int)];
          while (true) {
            jaggl.OpenGL.glTexImage2Dub(param4, var8, param2, param6, param5, 0, param1, 5121, var12, 0);
            if (var9 <= 1) {
              return;
            }
            int var16 = var7_int * param6;
            for (int var17 = 0; var17 < var7_int; var17++) {
              int var18 = var17;
              int var19 = var17;
              int var20 = var16 + var19;
              for (int var21 = 0; var21 < var11; var21++) {
                for (int var22 = 0; var22 < var10; var22++) {
                  int var15 = var12[var19];
                  var19 = var19 + var7_int;
                  var15 = var15 + var12[var19];
                  var15 = var15 + var12[var20];
                  var19 = var19 + var7_int;
                  var20 = var20 + var7_int;
                  var15 = var15 + var12[var20];
                  var13[var18] = (byte)(var15 >> 2);
                  var20 = var20 + var7_int;
                  var18 = var18 + var7_int;
                }
                var20 = var20 + var16;
                var19 = var19 + var16;
              }
            }
            byte[] var14 = var13;
            var13 = var12;
            var12 = var14;
            param5 = var11;
            param6 = var10;
            var8++;
            var9 = var9 >> 1;
            var11 = var11 >> 1;
            var10 = var10 >> 1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_30_0 = var7;
          StringBuilder stackIn_30_1 = new StringBuilder().append("pu.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    static {
        field_b = new IntrusiveDeque();
    }
}
