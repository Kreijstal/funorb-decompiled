/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    String message;
    static IndexedSprite[] field_e;
    int statusCode;
    String[] suggestions;
    static IndexedSprite[] field_c;
    boolean success;
    boolean field_d;
    static IntrusiveDeque field_f;

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_e = null;
        if (param0 < 20) {
          return;
        }
        field_c = null;
    }

    final static boolean openHttpUrlOnWindows(String param0, int param1) {
        String var2 = null;
        Exception var2_ref = null;
        RuntimeException var2_ref2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        Throwable decompiledCaughtException = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          try {
            if (!PlatformTaskDispatcher.field_r.startsWith("win")) {
              return false;
            }
            if (!param0.startsWith("http://") &&
              !param0.startsWith("https://")) {
              return false;
            }
            var2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            var3 = param1;
            while (true) {
              if (param0.length() <= var3) {
                Runtime.getRuntime().exec("cmd /c start \"j\" \"" + param0 + "\"");
                return true;
              }
              if (var2.indexOf((int) param0.charAt(var3)) != -1) {
                var3++;
                continue;
              }
              break;
            }
            return false;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
            return false;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_20_0 = var2_ref2;
          stackIn_20_1 = new StringBuilder().append("og.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void openGuestAccountScreen(byte param0) {
        if (!LevelProjectile.field_G) {
          throw new IllegalStateException();
        }
        ValidationStatusIcon.field_M = true;
        AccountRequestState.openLoginDialog(-127, false);
        if (param0 >= 55) {
          ClientDisplaySupport.field_b = 0;
          return;
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
    }
}
