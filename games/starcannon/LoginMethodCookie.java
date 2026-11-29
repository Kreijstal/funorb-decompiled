/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginMethodCookie {
    static GzipDecompressor field_b;
    private String field_a;
    static String[] field_c;

    final static String validateAccountName(int param0, boolean param1, CharSequence param2) {
        int var4 = 0;
        String var3 = null;
        int var5 = 0;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_13_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = StarCannon.field_A;
        try {
          var3 = AccountNameNormalization.getDisplayNameStructureError(param1, param2, (byte) -81);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          if (param0 < 31) {
            stackIn_6_0 = (String) null;
            return stackIn_6_0;
          }
          for (var4 = 0; var4 < param2.length(); var4++) {
            if (!HighscoreAndAccountCharacterSupport.isAccountNameCharacter((byte) -121, param2.charAt(var4))) {
              stackIn_13_0 = AccountCreationResultPanel.field_qb;
              return stackIn_13_0;
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("mj.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final void rememberLoginMethod(java.applet.Applet param0, boolean param1) {
        try {
          if (!param1) {
            field_b = (GzipDecompressor) null;
          }
          BrowserCookieAndGameResources.writeBrowserCookie((byte) 100, this.field_a, param0, "jagex-last-login-method", 31536000L);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mj.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_b = null;
        if (!param0) {
          field_c = (String[]) null;
        }
    }

    final static boolean rankingEntryPrecedes(int param0, boolean param1, int param2, int param3) {
        int var4;
        int var5;
        if (param1) {
          if (AwtRasterBuffer.field_f[param3] > AwtRasterBuffer.field_f[param0]) {
            return true;
          }
          if (AwtRasterBuffer.field_f[param3] < AwtRasterBuffer.field_f[param0]) {
            return false;
          }
          if (IndexedSpriteLoadingAndMenuGraphics.field_b[param0] < IndexedSpriteLoadingAndMenuGraphics.field_b[param3]) {
            return true;
          }
          if (IndexedSpriteLoadingAndMenuGraphics.field_b[param3] < IndexedSpriteLoadingAndMenuGraphics.field_b[param0]) {
            return false;
          }
        } else {
          if (IndexedSpriteLoadingAndMenuGraphics.field_b[param3] > IndexedSpriteLoadingAndMenuGraphics.field_b[param0]) {
            return true;
          }
          if (IndexedSpriteLoadingAndMenuGraphics.field_b[param0] > IndexedSpriteLoadingAndMenuGraphics.field_b[param3]) {
            return false;
          }
          if (AwtRasterBuffer.field_f[param3] > AwtRasterBuffer.field_f[param0]) {
            return true;
          }
          if (AwtRasterBuffer.field_f[param0] > AwtRasterBuffer.field_f[param3]) {
            return false;
          }
        }
        var4 = RichTextWidget.field_G[param0] + MouseWheelSource.field_f[param0] + WhirlpoolHasher.field_b[param0];
        var5 = RichTextWidget.field_G[param3] + (MouseWheelSource.field_f[param3] + WhirlpoolHasher.field_b[param3]);
        if (param2 != -24153) {
          LoginMethodCookie.rankingEntryPrecedes(93, false, 103, -10);
        }
        if (var5 > var4) {
          return true;
        }
        if (var4 > var5) {
          return false;
        }
        return !(param3 <= param0);
    }

    final boolean matchesLoginMethod(String param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < -64) {
            stackIn_4_0 = this.field_a.equals(param0);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("mj.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    LoginMethodCookie(String param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void playSoundEffect(int param0, int param1, int param2, int param3, int param4) {
        if (param1 == param3) {
          param0 = param0 >> 1;
        }
        if (param3 == 4) {
          param0 = param0 >> 2;
        }
        if (param3 == 6) {
          param0 = param0 >> 2;
        }
        if (param3 == 7) {
          param3 = 8;
          param0 = param0 >> 2;
        }
        int var5 = LogoMeshAndSoftwareDrawing.field_g * param0 / 100;
        if (var5 > 0) {
          if (param2 == 0) {
            DisplayMode.field_k.playSample(PulseLaserAndInputState.field_c[param3], param4, var5);
          } else {
            DisplayMode.field_k.playSampleWithDelay(PulseLaserAndInputState.field_c[param3], param4, var5, param2);
          }
        }
    }

    static {
        field_b = new GzipDecompressor();
    }
}
