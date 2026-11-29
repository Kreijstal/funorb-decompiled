/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndLoginResources {
    static LoginMethodPreference field_c;
    static int field_a;
    static String field_b;
    static String[] field_d;

    public static void clearStaticReferences(byte param0) {
        int var1 = -106 % ((-34 - param0) / 60);
        field_b = null;
        field_c = null;
        field_d = null;
    }

    final static void drawAccountOverlayForFrame(boolean param0, byte param1) {
        StandardContentDialog.drawAccountDialogBackdrop(true, (byte) 55, param0);
        if (param1 != -8) {
          byte[] var3 = (byte[]) null;
          FullscreenAndLoginResources.copyBytes(116, (byte[]) null);
        }
    }

    final static byte[] copyBytes(int param0, byte[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        byte[] stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.length;
          var3 = new byte[var2_int];
          ArrayBlockSupport.copyByteRange(param1, 0, var3, param0, var2_int);
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("bf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    static {
        field_b = "If you do nothing the game will revert to normal view in <%0> seconds.";
        field_c = new LoginMethodPreference("");
        field_d = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
