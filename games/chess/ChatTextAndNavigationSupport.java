/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatTextAndNavigationSupport {
    static String field_a;
    static StringBuilder field_c;
    static int[] field_g;
    static String field_b;
    static int field_d;
    static String field_e;
    static StartupProgressSupport field_f;

    final static int countCharacterOccurrences(CharSequence param0, byte param1, char param2) {
        int var5 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Chess.field_G;
        try {
          var3_int = 0;
          var4 = param0.length();
          var6 = -83 / ((75 - param1) / 49);
          for (var5 = 0; var5 < var4; var5++) {
            if (param2 == param0.charAt(var5)) {
              var3_int++;
            }
          }
          stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("sg.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static int fitPopupVerticalPosition(int param0, int param1, int param2, int param3) {
        if (!(SoftwareRasterizer.field_c < param2 + param0 + param1)) {
          return param2 + param0;
        }
        if (-param1 + param0 >= param3) {
          return param0 - param1;
        }
        return -param1 + SoftwareRasterizer.field_c;
    }

    final static void openAppletRelativePage(java.applet.Applet param0, byte param1, String param2) {
        try {
          java.net.URL var3 = null;
          if (param1 <= 118) {
            field_a = (String) null;
          }
          try {
            var3 = new java.net.URL(param0.getCodeBase(), param2);
            var3 = ArchiveLoadingProgress.applyAppletContextToNavigationUrl(var3, param0, (byte) -87);
            SoundCache.openExternalUrl(var3.toString(), true, (byte) 112, param0);
          } catch (Exception exception) {
            exception.printStackTrace();
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        field_e = null;
        field_f = null;
        field_g = null;
        int var1 = 98 / ((25 - param0) / 38);
    }

    static {
        field_b = "Game";
        field_a = "<u=000001>General information</u>";
        field_e = "Continue";
        field_c = new StringBuilder(80);
        field_f = new StartupProgressSupport();
    }
}
