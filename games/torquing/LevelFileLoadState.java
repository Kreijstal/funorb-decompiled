/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelFileLoadState {
    static String field_b;
    static QuickChatParameterKind field_a;
    static int field_c;
    static ArchiveFileKeyRequest field_d;

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        int var1 = 20 / ((param0 + 5) / 58);
        field_b = null;
        field_a = null;
    }

    final static byte[] copyBytePrefix(int param0, byte param1, byte[] param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 1) {
            field_d = (ArchiveFileKeyRequest) null;
          }
          var4 = new byte[param0];
          var3 = var4;
          ArrayBlockSupport.copyByteRange(param2, 0, var4, 0, param0);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("cc.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_b = "Names cannot start or end with space or underscore";
        field_a = new QuickChatParameterKind(2, 4, 4, 0);
    }
}
