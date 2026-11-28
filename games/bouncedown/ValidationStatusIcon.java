/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ValidationStatusIcon extends InteractiveWidget {
    private FieldValidator field_B;
    static ResourceArchive field_D;
    private int field_F;
    static Random field_C;
    static RgbSprite[] field_E;

    public static void clearStaticReferences(byte param0) {
        field_D = null;
        if (param0 != -59) {
          return;
        }
        field_E = null;
        field_C = null;
    }

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        try {
          this.field_F = this.field_F + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "la.P(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final String getTooltipText(int param0) {
        if (this.field_g) {
          return this.field_B.getValidationMessage((byte) 66);
        }
        if (param0 == 0) {
          return null;
        }
        return (String) null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var5;
        int var6;
        LoginPacketWriter var8;
        int var9;
        int var10;
        int var11;
        RgbSprite var15;
        RgbSprite var14;
        RgbSprite var16;
        RgbSprite var17;
        RgbSprite var18;
        RgbSprite var20;
        RgbSprite var21;
        RgbSprite var22;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10Lifetime1;
        int var10Lifetime2;
        var11 = Bounce.field_N;
        super.drawWidget(param0, param1, 119, param3);
        if (param0 != 0) {
          return;
        }
        var5 = (this.field_k >> 1) + (this.field_r + param3);
        var6 = (this.field_m >> 1) + param1 + this.field_i;
        var8 = this.field_B.getValidationStatus((byte) 125);
        if (param2 >= 33) {
          if (TextHotspotBounds.field_o != var8 &&
            var8 != MenuSelectionInput.field_c) {
            if (MeshMaterial.field_e == var8) {
              var20 = field_E[2];
              var20.drawAdditive(var5 - (var20.field_s >> 1), -(var20.field_q >> 1) + var6, 256);
              return;
            }
            if (LoginScreenData.field_a != var8) {
              return;
            }
            var21 = field_E[1];
            var21.drawAdditive(-(var21.field_s >> 1) + var5, -(var21.field_q >> 1) + var6, 256);
            return;
          }
          var22 = field_E[0];
          var9 = var22.field_t << 1;
          var10 = var22.field_o << 1;
          if (DialWidgetRenderer.field_c == null) {
            DialWidgetRenderer.field_c = new RgbSprite(var9, var10);
            QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
          } else {
            if (var9 > DialWidgetRenderer.field_c.field_s) {
              DialWidgetRenderer.field_c = new RgbSprite(var9, var10);
              QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
            } else {
              if (var10 > DialWidgetRenderer.field_c.field_q) {
                DialWidgetRenderer.field_c = new RgbSprite(var9, var10);
                QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
              } else {
                QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
                SoftwareRasterizer.clearRaster();
              }
            }
          }
          var22.drawRotatedAboutBilinear(112, 144, var22.field_t << 4, var22.field_o << 4, -this.field_F << 10, 4096);
          LoginNameValue.restoreRasterTarget(-121);
          DialWidgetRenderer.field_c.drawAdditive(var5 - var22.field_t, var6 - var22.field_o, 256);
          return;
        }
        this.drawWidget(54, -73, 123, 16);
        if (TextHotspotBounds.field_o == var8) {
          var15 = field_E[0];
          var9Lifetime1 = var15.field_t << 1;
          var10Lifetime1 = var15.field_o << 1;
          if (DialWidgetRenderer.field_c != null &&
            var9Lifetime1 <= DialWidgetRenderer.field_c.field_s &&
            var10Lifetime1 <= DialWidgetRenderer.field_c.field_q) {
            QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
            SoftwareRasterizer.clearRaster();
          } else {
            DialWidgetRenderer.field_c = new RgbSprite(var9Lifetime1, var10Lifetime1);
            QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
          }
          var15.drawRotatedAboutBilinear(112, 144, var15.field_t << 4, var15.field_o << 4, -this.field_F << 10, 4096);
          LoginNameValue.restoreRasterTarget(-121);
          DialWidgetRenderer.field_c.drawAdditive(var5 - var15.field_t, var6 - var15.field_o, 256);
          return;
        }
        if (var8 != MenuSelectionInput.field_c) {
          if (MeshMaterial.field_e == var8) {
            var17 = field_E[2];
            var17.drawAdditive(var5 - (var17.field_s >> 1), -(var17.field_q >> 1) + var6, 256);
            return;
          }
          if (LoginScreenData.field_a != var8) {
            return;
          }
          var18 = field_E[1];
          var18.drawAdditive(-(var18.field_s >> 1) + var5, -(var18.field_q >> 1) + var6, 256);
          return;
        }
        var16 = field_E[0];
        var14 = var16;
        var9Lifetime2 = var16.field_t << 1;
        var10Lifetime2 = var16.field_o << 1;
        if (DialWidgetRenderer.field_c != null &&
          var9Lifetime2 <= DialWidgetRenderer.field_c.field_s &&
          var10Lifetime2 <= DialWidgetRenderer.field_c.field_q) {
          QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
          SoftwareRasterizer.clearRaster();
        } else {
          DialWidgetRenderer.field_c = new RgbSprite(var9Lifetime2, var10Lifetime2);
          QuickChatPhraseCache.setSpriteRasterTarget(DialWidgetRenderer.field_c, 1);
        }
        var16.drawRotatedAboutBilinear(112, 144, var16.field_t << 4, var16.field_o << 4, -this.field_F << 10, 4096);
        LoginNameValue.restoreRasterTarget(-121);
        DialWidgetRenderer.field_c.drawAdditive(var5 - var16.field_t, var6 - var16.field_o, 256);
    }

    final static String formatPacketDiagnostics(int param0) {
        String var1;
        int var2;
        int var3;
        int var4;
        int var5;
        ResourceArchive var6;
        String var7;
        String var16;
        String var17;
        String var18;
        String var19;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        String var1Lifetime1;
        var5 = Bounce.field_N;
        var7 = "(" + SingleChildWidgetContainer.field_z + " " + SoundCache.field_f + " " + DebouncedFieldValidator.field_b + ") " + RasterStateStack.field_d;
        var1 = var7;
        if (param0 <= -104) {
          if (LeaderboardQueries.field_d <= 0) {
            return var1;
          }
          var1 = var7 + ":";
          for (var2 = 0; LeaderboardQueries.field_d > var2; var2++) {
            var18 = var1 + ' ';
            var3 = TaggedServerDataRequest.field_g.payload[var2] & 255;
            var4 = var3 >> 4;
            var3 = var3 & 15;
            if (10 > var4) {
              var4 += 48;
            } else {
              var4 += 55;
            }
            var19 = var18 + (char)var4;
            if (10 <= var3) {
              var3 += 55;
            } else {
              var3 += 48;
            }
            var1 = var19 + (char)var3;
          }
          return var1;
        }
        var6 = (ResourceArchive) null;
        ValidationStatusIcon.loadIndexedSpriteFrames(-118, -34, (ResourceArchive) null, (byte) -39);
        if (LeaderboardQueries.field_d <= 0) {
          return var1;
        }
        var1Lifetime1 = var7 + ":";
        for (var2Lifetime1 = 0; LeaderboardQueries.field_d > var2Lifetime1; var2Lifetime1++) {
          var16 = var1Lifetime1 + ' ';
          var3Lifetime1 = TaggedServerDataRequest.field_g.payload[var2Lifetime1] & 255;
          var4Lifetime1 = var3Lifetime1 >> 4;
          var3Lifetime1 = var3Lifetime1 & 15;
          if (10 > var4Lifetime1) {
            var4Lifetime1 += 48;
          } else {
            var4Lifetime1 += 55;
          }
          var17 = var16 + (char)var4Lifetime1;
          if (10 <= var3Lifetime1) {
            var3Lifetime1 += 55;
          } else {
            var3Lifetime1 += 48;
          }
          var1Lifetime1 = var17 + (char)var3Lifetime1;
        }
        return var1Lifetime1;
    }

    final boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            return false;
          }
          this.field_F = 61;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("la.PA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void blendHalfOpacitySpan(int param0, int param1, int param2, int param3, int[] param4) {
        int var8 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int[] var9 = null;
        var8 = Bounce.field_N;
        try {
          if (param1 != 2) {
            field_E = (RgbSprite[]) null;
          }
          param2--;
          while (param2 >= 0) {
            var9 = param4;
            var5 = var9;
            var6 = param3;
            var7 = param0;
            var9[var6] = var7 + (IntHashTable.bitwiseAnd(var9[var6], 16711422) >> 1);
            param3++;
            param2--;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_10_0 = var5_ref;
          stackIn_10_1 = new StringBuilder().append("la.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void attemptFullscreen(int param0, boolean param1) {
        int var2;
        int var3;
        var3 = Bounce.field_N;
        if (param0 != 640) {
          return;
        }
        if (TextHotspotBounds.field_m <= 0) {
          if (SpriteButtonStyle.isOfflineMode(param0 ^ 767564705)) {
            var2 = 0;
            if (ViewportControllerSupport.field_b != null) {
              return;
            }
            if (!LayeredWidgetStyle.field_i) {
              return;
            }
            EmailFormatValidator.rebuildLeaderboardMenu(param1, -25698, var2);
            return;
          }
          var2 = 1;
        } else {
          if (null == ViewportControllerSupport.field_b) {
            DialWidgetRenderer.field_f = FullscreenCanvasFactory.createFullscreenCanvas(0, 640, DebouncedFieldValidator.field_e, 127, 0, 480);
          } else {
            DialWidgetRenderer.field_f = ViewportControllerSupport.field_b.enterFullscreen((byte) 105);
            LoginMenuResources.notifyBrowserResize(0, 2);
          }
          if (null == DialWidgetRenderer.field_f) {
            var2 = 3;
          } else {
            ClientMenuSupport.attachCanvasInputListeners(param0 - 640, DialWidgetRenderer.field_f);
            var2 = 2;
          }
        }
        if (ViewportControllerSupport.field_b != null) {
          return;
        }
        if (!LayeredWidgetStyle.field_i) {
          return;
        }
        EmailFormatValidator.rebuildLeaderboardMenu(param1, -25698, var2);
    }

    final static IndexedSprite[] loadIndexedSpriteFrames(int param0, int param1, ResourceArchive param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        IndexedSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!ClientResourceDecoders.loadIndexedSpriteSheet(param2, false, param1, param0)) {
            return null;
          }
          var4_int = 112 % ((param3 - 31) / 34);
          stackIn_4_0 = LeaderboardQueries.createIndexedSpritesFromDecodedSheet(0);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("la.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(')').toString());
        }
    }

    ValidationStatusIcon(FieldValidator param0) {
        try {
          this.field_B = param0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "la.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_C = new Random();
    }
}
