/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameValidationAndMenuSelection {
    static String field_a;
    static int field_b;
    static String field_c;

    final static void releaseKeyboardInputLock(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (null == LeaderboardFilterAndInputState.field_c) {
          if (param0 == 98) {
            return;
          }
          field_c = (String) null;
          return;
        }
        var1 = LeaderboardFilterAndInputState.field_c;
        synchronized (var1) {
          LeaderboardFilterAndInputState.field_c = null;
        }
        if (param0 != 98) {
          field_c = (String) null;
        }
    }

    public static void clearNameValidationReferences(int param0) {
        field_c = null;
        field_a = null;
        if (param0 != -1) {
          Sprite[] var2 = (Sprite[]) null;
          NameValidationAndMenuSelection.setSlideshowSprites(-118, (Sprite[]) null);
        }
    }

    final static void setSlideshowSprites(int param0, Sprite[] param1) {
        RuntimeException var2 = null;
        Sprite[] var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          FullscreenAndMenuSpriteState.field_d = param1;
          if (null != FullscreenAndMenuSpriteState.field_d &&
            param1.length < 3) {
            throw new IllegalArgumentException("");
          }
          if (param0 >= 123) {
            return;
          }
          var3 = (Sprite[]) null;
          NameValidationAndMenuSelection.setSlideshowSprites(117, (Sprite[]) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("te.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static int integerPower(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_11_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = StarCannon.field_A;
        try {
          var3_int = param2;
          while (param0 > 1) {
            if ((param0 & 1) != 0) {
              var3_int = var3_int * param1;
            }
            param1 = param1 * param1;
            param0 = param0 >> 1;
          }
          if (param0 == 1) {
            stackIn_11_0 = var3_int * param1;
            return stackIn_11_0;
          }
          stackIn_13_0 = var3_int;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "te.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_b = 0;
        field_c = "Names cannot contain consecutive spaces";
    }
}
