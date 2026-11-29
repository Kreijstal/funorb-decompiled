/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterType {
    int field_b;
    static LoginCredentialKind field_a;
    int field_c;

    final static byte[] readLocalizedClientTextBytes(String param0, int param1) {
        RuntimeException var2 = null;
        byte[] stackIn_2_0 = null;
        byte[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < -10) {
            stackIn_4_0 = PasswordFieldPainter.field_z.getFileByName(param0, "", 97);
            return stackIn_4_0;
          }
          stackIn_2_0 = (byte[]) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("te.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -40) {
          QuickChatParameterType.clearStaticReferences((byte) -57);
          field_a = null;
          return;
        }
        field_a = null;
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_b = param3;
        this.field_c = param0;
    }

    static {
        field_a = new LoginCredentialKind(3);
    }
}
