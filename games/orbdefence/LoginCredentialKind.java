/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCredentialKind {
    static String field_d;
    static RgbSprite field_b;
    static String field_a;
    int field_c;

    final static AccountServiceResult createAccountSuccessResult(boolean param0, byte param1) {
        AccountServiceResult var2 = new AccountServiceResult(true);
        if (param1 == -68) {
          var2.field_d = param0 ? true : false;
          return var2;
        }
        LoginCredentialKind.isAppletStartupMarkerSet(-117);
        var2.field_d = param0 ? true : false;
        return var2;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_b = null;
        field_d = null;
        if (param0 != -102) {
          LoginCredentialKind.clearStaticReferences((byte) 29);
        }
    }

    final static boolean isAppletStartupMarkerSet(int param0) {
        if (param0 != 1113) {
          field_a = (String) null;
          return GameConnectionPhase.isAppletStartupMarkerSet(AsyncUrlDownload.getActiveApplet((byte) -120), 61);
        }
        return GameConnectionPhase.isAppletStartupMarkerSet(AsyncUrlDownload.getActiveApplet((byte) -120), 61);
    }

    final static RgbSprite loadFirstBitmapSpriteByName(ResourceArchive param0, String param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        RgbSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 122 % ((param2 + 6) / 44);
          var5 = param0.getGroupIdByName(param3, 0);
          var6 = param0.getFileIdByName(param1, 5187, var5);
          stackIn_1_0 = AccountRequestState.loadFirstBitmapSpriteById(var5, var6, param0, (byte) -127);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("fk.B(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    LoginCredentialKind(int param0) {
        this.field_c = param0;
    }

    static {
        field_d = "Change display name";
        field_a = "Type your password again to make sure it's correct";
    }
}
