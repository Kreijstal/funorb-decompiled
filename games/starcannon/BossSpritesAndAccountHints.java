/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BossSpritesAndAccountHints {
    static Sprite[] field_d;
    static String field_a;
    static String field_c;
    static volatile boolean field_b;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_d = null;
        field_c = null;
        int var1 = -15 % ((7 - param0) / 62);
    }

    final static boolean insertPlayfieldEffect(PlayfieldEffect param0, int param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = StarCannon.field_A;
        try {
          while (true) {
            if (FrameTimer.field_d >= 4000) {
              if (param1 != -4001) {
                field_c = (String) null;
              }
              return false;
            }
            if (null != FullscreenFocusCanvas.field_c[FrameTimer.field_d]) {
              FrameTimer.field_d = FrameTimer.field_d + 1;
              continue;
            }
            break;
          }
          FullscreenFocusCanvas.field_c[FrameTimer.field_d] = param0;
          FrameTimer.field_d = FrameTimer.field_d + 1;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("v.A(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = "Email: ";
        field_c = "Names cannot start or end with space or underscore";
        field_b = true;
    }
}
