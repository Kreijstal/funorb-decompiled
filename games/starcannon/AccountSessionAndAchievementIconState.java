/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountSessionAndAchievementIconState {
    static String field_e;
    static Sprite field_a;
    static int[] field_d;
    static String field_c;
    static int field_b;

    final static void drawClippedAdditiveSpriteGlow(Sprite param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var9_intLifetime1;
        int var10Lifetime1;
        try {
          var9_int = -param6 + param3 + (param0.field_w + param5);
          var10 = param4 + (param0.field_w + param3 + param5);
          if (param1 != 14432) {
            AccountSessionAndAchievementIconState.drawClippedAdditiveSpriteGlow((Sprite) null, -46, 99, -84, -72, -58, -75, 1, -19);
          }
          var11 = (param0.field_v >> 1) + param0.field_y + param7;
          SoftwareRasterizer.intersectClip(var9_int, 0, var10, var11 + param8);
          param0.drawAdditive(param3 - 1, param7 - 1, param2);
          param0.drawAdditive(param3 - 1, 1 + param7, param2);
          SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
          SoftwareRasterizer.intersectClip(1 + var9_int, 0, 1 + var10, var11 + param8);
          param0.drawAdditive(param3 + 1, -1 + param7, param2);
          param0.drawAdditive(param3 + 1, 1 + param7, param2);
          SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
          var10Lifetime1 = -param6 + param0.field_u + (param0.field_w + param3) - param5;
          var9_intLifetime1 = param0.field_w + (param0.field_u + param3 - (param5 + param4));
          SoftwareRasterizer.intersectClip(var9_intLifetime1, -param8 + var11, var10Lifetime1, 480);
          param0.drawAdditive(-1 + param3, -1 + param7, param2);
          param0.drawAdditive(-1 + param3, param7 + 1, param2);
          SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
          SoftwareRasterizer.intersectClip(var9_intLifetime1 + 1, -param8 + var11, var10Lifetime1 + 1, 480);
          param0.drawAdditive(param3 + 1, -1 + param7, param2);
          param0.drawAdditive(param3 + 1, param7 + 1, param2);
          SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sc.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static void showLoginProgressDialog(boolean param0, byte param1, String param2) {
        try {
          if (param1 <= 91) {
            field_c = (String) null;
          }
          LoginCredentialType.field_c = true;
          FullscreenStatusDialog.field_V = param0 ? true : false;
          StripedProgressWidget.field_G = new ProgressMessageDialog(ArchiveProvider.field_b, AwtRasterBuffer.field_a, param2, ModalDialogHost.field_x, FullscreenStatusDialog.field_V);
          ArchiveProvider.field_b.showDialog((byte) 85, (UiWidget) (StripedProgressWidget.field_G));
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sc.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_d = null;
        if (param0 != 0) {
          field_c = (String) null;
        }
        field_a = null;
        field_c = null;
    }

    final static void writeSavedDataStatusQuery(int param0, int param1) {
        BitPacketBuffer var2 = PlayfieldEffect.field_b;
        var2.writeCipheredByte((byte) 28, param1);
        var2.writeByte(1, -63);
        if (param0 != 32395) {
          return;
        }
        var2.writeByte(0, param0 ^ -32447);
    }

    final static void applyPlayfieldGlowBlur(int param0, int[] param1, int param2, int param3) {
        try {
          AccountRegistrationPanel.blurRasterHorizontally(param1, 120, 0, SoftwareRasterizer.field_a, 0, 0, 0, param0, 160, 1920, -93, 0);
          LogoMeshAndSoftwareDrawing.blurRasterVertically(0, 0, 0, SoftwareRasterizer.field_a, 0, 16384, 0, param2, 120, 160);
          if (param3 != 30603) {
            String var5 = (String) null;
            AccountSessionAndAchievementIconState.showLoginProgressDialog(true, (byte) -89, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sc.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static boolean isAppletStartupMarkerSet(java.applet.Applet param0, boolean param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          boolean stackIn_16_0 = false;
          RuntimeException stackIn_19_0 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            if (GrowableIntArray.field_d) {
              return true;
            }
            try {
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments(param0, "getcookies", param1));
              var4 = UiWidget.splitOnCharacter(-57, ';', var3);
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (var6 >= 0 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_16_0 = (null != param0.getParameter("tuhstatbut"));
            return stackIn_16_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_19_0 = var2_ref2;
            stackIn_19_1 = new StringBuilder().append("sc.A(");
            if (param0 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_e = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
        field_d = new int[8192];
        field_c = null;
    }
}
