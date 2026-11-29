/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndMenuSupport {
    static int[] field_j;
    static FieldValidationResult field_g;
    static String field_e;
    static String field_h;
    static String[][] field_f;
    static boolean field_a;
    static boolean[] field_c;
    static int field_i;
    static LobbyWidget field_b;
    static NineSlicePanelSprites field_d;

    final static java.awt.Frame openFullscreenFrame(int param0, int param1, PlatformTaskDispatcher param2, int param3, int param4, int param5) {
        int var8 = 0;
        Object stackIn_7_0 = null;
        Object stackIn_26_0 = null;
        java.awt.Frame stackIn_29_0 = null;
        PlatformTask stackIn_32_0 = null;
        Object stackIn_40_0 = null;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        DisplayMode[] var6 = null;
        RuntimeException var6_ref = null;
        int var7_int = 0;
        java.awt.Frame var7 = null;
        int var9 = 0;
        DisplayMode[] var10 = null;
        PlatformTask var11 = null;
        var9 = Chess.field_G;
        try {
          if (!param2.isFullscreenAvailable(true)) {
            return null;
          }
          if (param0 == 0) {
            var10 = ClientClockAndDisplaySupport.enumerateDisplayModes(624968802, param2);
            var6 = var10;
            if (var6 == null) {
              stackIn_7_0 = null;
              return (java.awt.Frame) (stackIn_7_0);
            }
            var7_int = 0;
            for (var8 = 0; var8 < var10.length; var8++) {
              if (param1 == var10[var8].field_g &&
                var10[var8].field_e == param5 && ((param3 == 0 ||
                param3 == var10[var8].field_f) &&
                (var7_int == 0 ||
                !(var10[var8].field_i <= param0)))) {
                var7_int = 1;
                param0 = var10[var8].field_i;
              }
            }
            if (var7_int == 0) {
              stackIn_26_0 = null;
              return (java.awt.Frame) (stackIn_26_0);
            }
          }
          var11 = param2.requestFullscreenEnter(param1, param5, param4 - 3053, param0, param3);
          if (param4 != 3160) {
            stackIn_29_0 = (java.awt.Frame) null;
            return stackIn_29_0;
          }
          stackIn_32_0 = var11;
          while (stackIn_32_0.status == 0) {
            AudioVolumeAndLobbyText.sleepMillis(10L, (byte) -106);
            stackIn_32_0 = var11;
          }
          var7 = (java.awt.Frame) (var11.result);
          if (var7 == null) {
            return null;
          }
          if (var11.status != 2) {
            return var7;
          }
          LoginPanel.exitFullscreenFrame(var7, param2, param4 - 3057);
          stackIn_40_0 = null;
          return (java.awt.Frame) (stackIn_40_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_43_0 = var6_ref;
          stackIn_43_1 = new StringBuilder().append("in.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static int[] allocateAccountFlagReplyValues(byte param0) {
        if (param0 != 20) {
          field_j = (int[]) null;
        }
        return new int[8];
    }

    final static void openConfiguredLoginDialog(byte param0, boolean param1, boolean param2) {
        String var4 = (String) null;
        StatefulWidgetRenderer.showLoginDialog(param1, 2, (String) null, param2);
        if (param0 < 78) {
          field_j = (int[]) null;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_g = null;
        field_f = (String[][]) null;
        field_h = null;
        field_d = null;
        field_e = null;
        field_c = null;
        int var1 = 43 % ((-16 - param0) / 38);
        field_j = null;
    }

    final static int measureMenuTextWidth(String param0, int param1, boolean param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -96 % ((-37 - param1) / 60);
          if (!param2) {
            stackIn_4_0 = MarkerSliderRenderer.field_d.stringWidth(param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = MidiPcmStream.field_M.stringWidth(param0);
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("in.E(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_g = new FieldValidationResult();
        field_h = "Private";
        field_a = false;
        field_e = "Hide private chat and appear offline to friends";
    }
}
