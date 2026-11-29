/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelCatalog {
    static int field_c;
    static LevelData[] levels;
    static String[] field_b;
    static String field_a;
    static String field_d;
    static String field_e;

    final static int getPendingRegistrationAge(byte param0) {
        if (param0 >= -108) {
          return -112;
        }
        return SocketArchiveRequestConnection.field_o;
    }

    final static void writeProgressQueryPacket(int param0, PendingProgressQuery param1, int param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = LevelView.field_C;
          var3.writeCipheredByte(param2, 7);
          var3.writeByte(param0, (byte) -93);
          var3.writeByte(0, (byte) -69);
          var3.writeByte(param1.field_i, (byte) -120);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "gj.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static LoginMethod readRememberedLoginMethod(int param0, java.applet.Applet param1) {
        int var4 = 0;
        String var2 = null;
        RuntimeException var2_ref = null;
        LoginMethod[] var3 = null;
        LoginMethod var5 = null;
        int var6 = 0;
        LoginMethod stackIn_4_0 = null;
        LoginMethod stackIn_10_0 = null;
        LoginMethod stackIn_14_0 = null;
        LoginMethod stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = TrackController.field_F ? 1 : 0;
        try {
          var2 = LoginIdentifier.getCookieValue("jagex-last-login-method", 66, param1);
          if (var2 == null) {
            stackIn_4_0 = EmailValidationResult.field_a;
            return stackIn_4_0;
          }
          var3 = SpriteBackedWidgetStyle.getKnownLoginMethods(19664);
          for (var4 = 0; var4 < var3.length; var4++) {
            var5 = var3[var4];
            if (var5.matchesLoginMethod(var2, false)) {
              stackIn_10_0 = var5;
              return stackIn_10_0;
            }
          }
          if (param0 >= 96) {
            stackIn_16_0 = EmailValidationResult.field_a;
            return stackIn_16_0;
          }
          stackIn_14_0 = (LoginMethod) null;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_19_0 = var2_ref;
          stackIn_19_1 = new StringBuilder().append("gj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 67 / ((param0 - 10) / 44);
        levels = null;
        field_a = null;
        field_e = null;
        field_d = null;
        field_b = null;
    }

    final static int positiveModulo(int param0, int param1, int param2) {
        int var3 = param2 >> 31 & -1 + param1;
        if (param0 != 2) {
          java.applet.Applet var4 = (java.applet.Applet) null;
          LevelCatalog.readRememberedLoginMethod(107, (java.applet.Applet) null);
        }
        return var3 + (param2 + (param2 >>> 31)) % param1;
    }

    static {
        field_b = new String[]{"Complete level 5", "Complete level 10", "Complete level 20", "Complete level 30", "Get 5 levels in a row right first time", "Get 10 levels in a row right first time", "Get 20 levels in a row right first time", "Get 30 levels in a row right first time", "Score 10000 points", "Score 25000 points", "Score 50000 points", "Score 100000 points", "Complete 20 levels in a row with the Zombie Controller during Hallowe'en"};
        field_a = "Loading...";
        field_d = "Names can only contain letters, numbers, spaces and underscores";
        field_e = "Loading graphics";
    }
}
