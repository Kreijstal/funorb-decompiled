/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountTextValidationRequest {
    static String field_d;
    private boolean field_e;
    static String field_b;
    private boolean field_c;
    static int field_f;
    private String field_a;

    final String getValidationText(byte param0) {
        if (param0 < 104) {
          this.field_e = false;
          return this.field_a;
        }
        return this.field_a;
    }

    final static void drawNoticeMenuRows(byte param0) {
        int var3 = 0;
        int stackIn_12_0 = 0;
        String stackIn_12_1 = null;
        boolean stackIn_13_2 = false;
        NineSliceFrame stackIn_18_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceFrame var9 = null;
        int var10 = 0;
        var10 = Vertigo2.field_L ? 1 : 0;
        try {
          var1_int = AccountPacketAndNumericSupport.field_d - TextHotspotBounds.field_o;
          TextHotspotBounds.field_o = QuickChatAndAccountResources.field_a - (var1_int >> 1);
          AccountPacketAndNumericSupport.field_d = var1_int + TextHotspotBounds.field_o;
          if (param0 >= -90) {
            return;
          }
          TextureMaterialProperties.field_d = -(MedalTimeAndNameStatus.field_d >> 1) + MouseClickAndLobbyFrameState.field_b;
          var2 = TextureMaterialProperties.field_d;
          for (var3 = 0; MusicPatch.field_y.length > var3; var3++) {
            var4 = ClientException.field_f[var3];
            if (var4 < 0) {
              var5 = DiskCacheWorker.field_c;
            } else {
              if (var4 == FractalNoiseTextureFilter.field_G.selectedIndex) {
                var5 = CanvasInputAndViewportState.field_b;
              } else {
                var5 = BitmapFontAndDateSupport.field_d;
              }
            }
            var6 = MusicPatch.field_y[var3];
            stackIn_12_0 = 127;
            stackIn_12_1 = var6;
            stackIn_13_2 = !(0 > var4);
            var7 = RadialSelectorWidget.measureSelectedFontTextWidth(stackIn_12_0, stackIn_12_1, stackIn_13_2);
            var8 = -(var7 >> 1) + QuickChatAndAccountResources.field_a;
            if (0 <= var4) {
              var2 = var2 + ThreeSliceButtonStyle.field_y;
              if (FractalNoiseTextureFilter.field_G.selectedIndex != var4) {
                stackIn_18_0 = ScrollableWidgetPane.field_Jb;
              } else {
                stackIn_18_0 = DialWidgetStyle.field_a;
              }
              var9 = stackIn_18_0;
              if (var9 != null) {
                var9.drawFrame(TextFieldStyle.field_v + (LoginDialogState.field_h << 1), -AppletNavigationSupport.field_a + var8, var2, (AppletNavigationSupport.field_a << 1) + var7, -59);
              }
              var2 = var2 + LoginDialogState.field_h;
            }
            if (var4 >= 0) {
              OutgoingPlayerInputQueue.field_f.drawString(var6, var8, SpriteSheetLoader.field_r + var2, var5, -1);
              var2 = var2 + (TextFieldStyle.field_v + ThreeSliceButtonStyle.field_y + LoginDialogState.field_h);
            } else {
              ReflectionCheckRequest.field_s.drawString(var6, var8, ColorGradientTextureFilter.field_G + var2, var5, -1);
              var2 = var2 + ResignationAndConnectionState.field_a;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "bk.G(" + param0 + ')');
        }
    }

    final void setValidationResult(int param0, boolean param1) {
        this.field_e = param1 ? true : false;
        this.field_c = true;
        if (param0 != 0) {
          AccountTextValidationRequest.drawNoticeMenuRows((byte) 100);
        }
    }

    final static Sprite[] loadSpriteFramesById(int param0, int param1, Archive param2, int param3) {
        RuntimeException var4 = null;
        Archive var5 = null;
        Object stackIn_4_0 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -2724) {
            var5 = (Archive) null;
            AccountTextValidationRequest.loadSpriteFramesById(-14, -96, (Archive) null, 39);
          }
          if (SpriteSheetLoader.decodeSpriteSheetFromArchive(124, param0, param1, param2)) {
            stackIn_6_0 = IsaacCipher.createSpritesFromDecodedPixels(param3 + 2846);
            return stackIn_6_0;
          }
          stackIn_4_0 = null;
          return (Sprite[]) (stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("bk.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != 0) {
          return;
        }
        field_b = null;
    }

    final boolean isValidationComplete(byte param0) {
        if (param0 >= -61) {
          return true;
        }
        return this.field_c;
    }

    final boolean isValidationAccepted(byte param0) {
        if (param0 > -109) {
          AccountTextValidationRequest.drawNoticeMenuRows((byte) -90);
          return this.field_e;
        }
        return this.field_e;
    }

    AccountTextValidationRequest(String param0) {
        this.field_e = false;
        this.field_c = false;
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = "Retry";
        field_b = "All players have left <%0>'s game.";
        field_f = 0;
    }
}
