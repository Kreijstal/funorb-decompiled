/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameFormatter extends IntrusiveNode {
    static String field_g;
    static int field_h;
    static int field_j;
    static long field_i;

    private AccountNameFormatter() throws Throwable {
        throw new Error();
    }

    public static void clearCancelLabel(int param0) {
        field_g = null;
        if (param0 != 19108) {
          CharSequence var2 = (CharSequence) null;
          AccountNameFormatter.formatAccountDisplayName((CharSequence) null, true);
        }
    }

    final static String formatAccountDisplayName(CharSequence param0, boolean param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = WhirlpoolHasher.decodeBase37DisplayName(SpriteGeometry.encodeBase37AccountName((byte) 120, param0), 7);
          if (!param1) {
            field_g = (String) null;
          }
          if (var2 == null) {
            var2 = "";
          }
          stackIn_5_0 = var2;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("qa.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_g = "Cancel";
        field_h = 0;
        field_j = 0;
    }
}
