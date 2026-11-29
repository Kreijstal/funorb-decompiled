/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class MarkerSliderWidget extends InteractiveWidget {
    int field_J;
    private GrowableIntArray field_H;
    private int field_G;
    int field_K;
    static LoginCredentialType field_I;
    static int field_F;
    static boolean[] field_E;

    final static void writeAppletSessionCookie(java.applet.Applet param0, byte param1, String param2) {
        try {
          String var3 = null;
          String var5 = null;
          String var4 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          try {
            ImageProducerRasterBuffer.field_l = param2;
            try {
              if (param1 <= 34) {
                MarkerSliderWidget.setTargetFrameRate(81, 58);
              }
              var3 = param0.getParameter("cookieprefix");
              var5 = var3;
              var5Lifetime1 = var3;
              var4 = param0.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              var5Lifetime4 = var3 + "session=" + param2 + "; version=1; path=/; domain=" + var4;
              if (param2.length() == 0) {
                var5Lifetime4 = var5Lifetime4 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate(param0, "document.cookie=\"" + var5Lifetime4 + "\"", -12300);
            } catch (Throwable throwable) {
            }
            GuestPlayConfirmationForm.updateBrowserNavigationLinks(true, param0);
          } catch (RuntimeException runtimeException) {
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "h.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static String formatCookieExpiryDate(int param0, long param1) {
        KeyboardAndLeaderboardState.field_b.setTime(new Date(param1));
        int var3 = KeyboardAndLeaderboardState.field_b.get(7);
        int var4 = KeyboardAndLeaderboardState.field_b.get(5);
        int var5 = KeyboardAndLeaderboardState.field_b.get(2);
        if (param0 > -8) {
          return (String) null;
        }
        int var6 = KeyboardAndLeaderboardState.field_b.get(1);
        int var7 = KeyboardAndLeaderboardState.field_b.get(11);
        int var8 = KeyboardAndLeaderboardState.field_b.get(12);
        int var9 = KeyboardAndLeaderboardState.field_b.get(13);
        return ModalDialog.field_I[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + AccountScreenAndDateResources.field_b[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
    }

    final static void serviceAudioOutputs(byte param0) {
        SoundPlaybackNode var1 = null;
        int var2 = Main.field_T;
        try {
          RankingAndAccountDialogSupport.field_e.serviceOutput();
          if (param0 != -84) {
            field_F = -57;
          }
          GameConnectionState.field_g.serviceOutput();
          AppletSettings.field_d = AppletSettings.field_d - 1;
          if (AppletSettings.field_d == 0) {
            AppletSettings.field_d = 200;
            var1 = (SoundPlaybackNode) (TooltipStyle.field_s.beginForward((byte) 74));
            while (var1 != null) {
              if (!var1.field_i.isLinked(125)) {
                var1.unlink(84);
              }
              var1 = (SoundPlaybackNode) (TooltipStyle.field_s.nextForward((byte) -92));
            }
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "h.HA(" + param0 + ')');
        }
    }

    final int getMarkerValue(byte param0, int param1) {
        if (param1 < 0 ||
          this.field_H.size((byte) 109) <= param1) {
          return -1;
        }
        if (param0 != -63) {
          field_F = 122;
        }
        return this.field_H.get(param1, 102);
    }

    final int getMarkerCount(boolean param0) {
        if (!param0) {
          field_F = -122;
        }
        return this.field_H.size((byte) 123);
    }

    final static RgbSprite[] buildNineSliceFrameSprites(int param0, int param1, int param2, int param3, int param4) {
        RgbSprite[] var6 = new RgbSprite[9];
        RgbSprite[] var5 = var6;
        RgbSprite dupTemp$0 = MouseWheelInput.createSolidColorSquare(param0, -127, param1);
        var6[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        RgbSprite dupTemp$1 = MouseWheelInput.createSolidColorSquare(param0, -126, param4);
        var6[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        if (param3 != 0) {
          var6[4] = MouseWheelInput.createSolidColorSquare(64, -126, param3);
        }
        if (param2 != 15762) {
          return (RgbSprite[]) null;
        }
        return var5;
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, UiWidget param4, int param5, int param6) {
        int var12 = 0;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        var14 = Main.field_T;
        try {
          if (!super.pointerPressed(param0, param1, param2, -96, param4, param5, param6)) {
            if (param3 <= -14) {
              return false;
            }
            return true;
          }
          var8_int = -this.field_K - param0 + param2;
          var9 = this.field_h - 2 * this.field_K;
          if (var8_int > var9) {
            var8_int = var9;
          }
          if (var8_int < 0) {
            var8_int = 0;
          }
          var8_int = this.field_G * var8_int / var9;
          if (param5 != 1) {
            if (param5 != 2) {
              return true;
            }
            var10 = 2147483647;
            var11 = -1;
            for (var12 = 0; var12 < this.field_H.size((byte) 99); var12++) {
              var13 = this.field_H.get(var12, -94) - var8_int;
              var13 = var13 * var13;
              if (var10 > var13) {
                var10 = var13;
                var11 = var12;
              }
            }
            if (var11 >= 0) {
              this.field_H.removeAt(0, var11);
            }
          } else {
            this.field_H.append(var8_int, 1);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_28_0 = var8;
          stackIn_28_1 = new StringBuilder().append("h.K(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_E = null;
        if (param0 != -26526) {
          field_I = (LoginCredentialType) null;
        }
        field_I = null;
    }

    private MarkerSliderWidget() throws Throwable {
        throw new Error();
    }

    final int getMaximumMarkerValue(byte param0) {
        if (param0 >= -31) {
          MarkerSliderWidget.setTargetFrameRate(53, -35);
        }
        return this.field_G;
    }

    final static void setTargetFrameRate(int param0, int param1) {
        IntrusiveNode.field_f = 1000000000L / (long)param1;
        if (param0 != -17685) {
          MarkerSliderWidget.setTargetFrameRate(-3, 103);
        }
    }

    static {
        field_I = new LoginCredentialType(0);
        field_E = new boolean[]{false, false, false, false, false, true, true, true, true, true, true};
    }
}
