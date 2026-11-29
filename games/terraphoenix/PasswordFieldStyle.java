/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordFieldStyle extends BeveledTextFieldStyle {
    static int field_A;
    static long field_z;
    static String field_D;
    static char[] field_E;
    static String field_C;

    private PasswordFieldStyle(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    PasswordFieldStyle(int param0) {
        this(WeightedObjectCache.field_e, param0);
    }

    final static void drawTextFieldBevel(int param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = Terraphoenix.field_V;
        try {
          SoftwareRasterizer.drawHorizontalLine(param3, param4, 1 + param2, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param3, param4 + param0, 1 + param2, 12105912);
          var5_int = 1;
          if (var5_int + param4 < SoftwareRasterizer.field_d) {
            var5_int = -param4 + SoftwareRasterizer.field_d;
          }
          var6 = param0;
          if (var6 + param4 > SoftwareRasterizer.field_c) {
            var6 = SoftwareRasterizer.field_c - param4;
          }
          if (param1 != 128) {
            return;
          }
          for (var7 = var5_int; var7 < var6; var7++) {
            var8 = 48 * var7 / param0 + 152;
            var9 = var8 | (var8 << 8 | var8 << 16);
            SoftwareRasterizer.field_i[param3 + (param4 + var7) * SoftwareRasterizer.field_k] = var9;
            SoftwareRasterizer.field_i[param3 + (SoftwareRasterizer.field_k * (param4 + var7) + param2)] = var9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var5), "ah.BA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void resendPendingLeaderboardRequests(int param0, int param1) {
        int var3 = 0;
        ServiceLookupRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Terraphoenix.field_V;
        try {
          if (param0 != 48) {
            field_E = (char[]) null;
          }
          var4 = (ServiceLookupRequest) (FrameTimer.field_d.beginBackward(9272));
          while (var4 != null) {
            ServiceLookupAndEmailCharacters.writeServiceLookupRequest(var4, 75, param1);
            var4 = (ServiceLookupRequest) (FrameTimer.field_d.nextBackward((byte) -119));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "ah.A(" + param0 + ',' + param1 + ')');
        }
    }

    final String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 32032) {
            field_D = (String) null;
          }
          stackIn_3_0 = LoginPanel.buildCharacterFilledString(0, param0.text.length(), '*');
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ah.T(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static SocketConnector createProxySocketConnector(String param0, int param1, int param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        ProxySocketConnector stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -23891) {
            field_D = (String) null;
          }
          var3 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var3)).host = param0;
          ((SocketConnector) ((Object) var3)).port = param1;
          stackIn_3_0 = var3;
          return (SocketConnector) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("ah.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearTextFieldStyleStatics(boolean param0) {
        if (param0) {
          String var2 = (String) null;
          PasswordFieldStyle.createProxySocketConnector((String) null, -18, -98);
          field_D = null;
          field_E = null;
          field_C = null;
          return;
        }
        field_D = null;
        field_E = null;
        field_C = null;
    }

    static {
        field_E = new char[128];
        field_C = "Soldier-A";
        field_D = "ACT II, Invasion";
    }
}
