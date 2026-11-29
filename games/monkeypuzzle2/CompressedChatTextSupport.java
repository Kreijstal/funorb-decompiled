/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CompressedChatTextSupport {
    static GameConnectionPhase field_a;
    static int[] field_d;
    static int field_b;
    static int field_c;

    final static String readHuffmanCompressedText(byte param0, PacketBuffer param1, int param2) {
        int var3_int = 0;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        String var5 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var3_int = param1.readUnsignedSmart(-1);
            if (var3_int > param2) {
              var3_int = param2;
            }
            var4 = new byte[var3_int];
            if (param0 != 90) {
              CompressedChatTextSupport.resetStaticState(-85);
            }
            param1.position = param1.position + EmailQueryAndPieceConnectionSupport.field_d.decodeHuffmanBytes(-1, 0, param1.position, var3_int, var4, param1.payload);
            var5 = ArchiveShutdownAndResponseSupport.decodeCp1252String(var4, var3_int, param0 ^ -106, 0);
            stackIn_6_0 = var5;
            return stackIn_6_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            stackIn_8_0 = "Cabbage";
            return stackIn_8_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("ea.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        if (param0 != 0) {
          field_c = 117;
          field_d = null;
          field_a = null;
          return;
        }
        field_d = null;
        field_a = null;
    }

    static {
        field_a = new GameConnectionPhase();
        field_d = new int[8192];
    }
}
