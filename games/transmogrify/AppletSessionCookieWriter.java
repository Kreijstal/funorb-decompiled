/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AppletSessionCookieWriter {
    static String field_e;
    static String field_b;
    static IndexedSprite[] field_a;
    static String field_c;
    static String field_d;

    final static void writeAppletSessionCookie(java.applet.Applet param0, byte param1, String param2) {
        try {
          String var3 = null;
          String var4 = null;
          String var5 = null;
          try {
            TintedButtonSprites.field_e = param2;
            try {
              var3 = param0.getParameter("cookieprefix");
              var4 = param0.getParameter("cookiehost");
              var5 = var3 + "session=" + param2 + "; version=1; path=/; domain=" + var4;
              if (param2.length() == 0) {
                var5 = var5 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              int var6 = 110 % ((param1 + 58) / 60);
              JavaScriptBridge.evaluate(-108, "document.cookie=\"" + var5 + "\"", param0);
            } catch (Throwable throwable) {
            }
            AppletLinksAndLoginPanel.updateAppletWebsiteLinks(9507, param0);
          } catch (RuntimeException runtimeException) {
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "gb.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int hashCp1252Text(int param0, CharSequence param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Transmogrify.field_A ? 1 : 0;
        try {
          var2_int = param1.length();
          var3 = 0;
          var4 = 0;
          if (param0 != -14741) {
            var6 = (String) null;
            AppletSessionCookieWriter.showLoginFailure(-113, 32, (String) null);
          }
          while (var2_int > var4) {
            var3 = SharedTextAndAccountResults.encodeCp1252Character(33, param1.charAt(var4)) + (-var3 + (var3 << 5));
            var4++;
          }
          stackIn_6_0 = var3;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("gb.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static DisplayMode[] listFullscreenDisplayModes(PlatformTaskDispatcher param0, byte param1) {
        int var5 = 0;
        DisplayMode[] stackIn_3_0 = null;
        DisplayMode[] stackIn_10_0 = null;
        DisplayMode[] stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        String var8 = null;
        PlatformTask var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var7 = Transmogrify.field_A ? 1 : 0;
        try {
          if (!param0.isFullscreenAvailable(5)) {
            stackIn_3_0 = new DisplayMode[]{};
            return stackIn_3_0;
          }
          var9 = param0.requestDisplayModes(-1);
          while (var9.status == 0) {
            NineSliceSpriteRenderer.sleepMillis(10L, -126);
          }
          if (var9.status == 2) {
            stackIn_10_0 = new DisplayMode[]{};
            return stackIn_10_0;
          }
          var11 = (int[]) (var9.result);
          var10 = var11;
          var3 = var10;
          var4 = new DisplayMode[var11.length >> 2];
          for (var5 = 0; var4.length > var5; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_a = var3[var5 << 2];
            var6.field_d = var3[(var5 << 2) + 1];
            var6.field_b = var3[(var5 << 2) + 2];
            var6.field_e = var3[3 + (var5 << 2)];
          }
          if (param1 > -30) {
            var8 = (String) null;
            AppletSessionCookieWriter.showLoginFailure(-23, -90, (String) null);
          }
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("gb.F(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_b = null;
        field_d = null;
        field_c = null;
        if (param0 != -2) {
          field_b = (String) null;
        }
        field_a = null;
    }

    final static void showLoginFailure(int param0, int param1, String param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          AccountRegistrationPanel.field_I = false;
          AccountAndGraphicsLoadingResources.field_g = false;
          var3_int = -66 % ((-23 - param1) / 41);
          if (null != SecondaryNodeDequeIterator.field_d &&
            SecondaryNodeDequeIterator.field_d.field_A) {
            var4 = 1;
            if (param0 == 8) {
              param0 = 2;
              if (AccountInputAndLoginState.field_d) {
                param2 = ArchiveProvider.field_a;
              } else {
                param2 = UsernameLoginCredentials.field_k;
              }
              AppletLinksAndLoginPanel.field_a.setAccountAndClearPassword(ValidationStatusWidget.field_F, 30);
            }
            if (10 == param0) {
              var4 = 0;
              WidgetStyleDefinition.showDisplayNameSelection(-2147483648);
            }
            if (var4 != 0) {
              if (AccountRegistrationPanel.field_I) {
                param2 = SliderRenderer.substituteIndexedPlaceholders(TextLineMetrics.field_e, new String[]{param2}, (byte) -113);
              }
              if (OverlayTextAndLoginSupport.field_b) {
                param2 = GzipDecompressor.field_c;
              }
              SecondaryNodeDequeIterator.field_d.showResult(param2, param0, -4);
            }
            if (param0 != 256 &&
              param0 != 10 &&
              !AccountInputAndLoginState.field_d) {
              AppletLinksAndLoginPanel.field_a.clearCredentials(-31891);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("gb.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static void queueBrowserPacketAction(byte param0) {
        if (param0 != 81) {
          String var2 = (String) null;
          AppletSessionCookieWriter.showLoginFailure(92, 22, (String) null);
        }
        ReflectionCheckRequest.setPendingDialogAction(param0 ^ 60, 17);
    }

    final static void appendCachedClientSeed(PacketBuffer param0, boolean param1) {
        try {
          int var4 = 0;
          byte[] var2 = null;
          int var3_int = 0;
          Exception var3 = null;
          int var5 = 0;
          byte[] var6 = null;
          RuntimeException stackIn_21_0 = null;
          StringBuilder stackIn_21_1 = null;
          String stackIn_22_2 = null;
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          RuntimeException var2_ref = null;
          var5 = Transmogrify.field_A ? 1 : 0;
          try {
            if (!param1) {
              return;
            }
            var6 = new byte[24];
            var2 = var6;
            if (DelegatingCanvas.field_b != null) {
              try {
                DelegatingCanvas.field_b.seek(0L, (byte) -128);
                DelegatingCanvas.field_b.readFully(var6, 16711708);
                for (var3_int = 0; var3_int < 24; var3_int++) {
                  if (var6[var3_int] == 0) {
                    continue;
                  }
                  break;
                }
                if (24 <= var3_int) {
                  throw new IOException();
                }
                param0.writeBytes((byte) -89, var2, 24, 0);
                decompiledRegionSelector0 = 0;
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var3 = (Exception) (Object) decompiledCaughtException;
                for (var4 = 0; var4 < 24; var4++) {
                  var2[var4] = (byte)-1;
                }
                decompiledRegionSelector0 = 1;
              }
              if (decompiledRegionSelector0 == 0) {
                return;
              }
            }
            param0.writeBytes((byte) -89, var2, 24, 0);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_21_0 = var2_ref;
            stackIn_21_1 = new StringBuilder().append("gb.G(");
            if (param0 == null) {
              stackIn_22_2 = "null";
            } else {
              stackIn_22_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_b = "Type your password again to make sure it's correct";
        field_e = "That name is not available";
        field_d = "This password contains your email address, and would be easy to guess";
        field_c = "Logging in...";
    }
}
