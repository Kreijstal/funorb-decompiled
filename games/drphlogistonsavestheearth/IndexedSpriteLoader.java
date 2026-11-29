/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedSpriteLoader {
    static IndexedSprite[] field_b;
    static volatile boolean field_a;

    public static void clearStaticReferences(byte param0) {
        int var1 = 77 % ((param0 + 13) / 44);
        field_b = null;
    }

    final static boolean refreshLoginScreenState(int param0) {
        if (param0 != -875) {
          field_a = true;
          return ClientConnectionPhase.isLoginScreenActive((byte) -103);
        }
        return ClientConnectionPhase.isLoginScreenActive((byte) -103);
    }

    final static IndexedSprite loadIndexedSpriteByName(String param0, byte param1, ResourceArchive param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        String var6 = null;
        IndexedSprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -21) {
            var6 = (String) null;
            IndexedSpriteLoader.loadIndexedSpriteByName((String) null, (byte) 119, (ResourceArchive) null, (String) null);
          }
          var4_int = param2.getGroupIdByName(param0, (byte) -104);
          var5 = param2.getFileIdByName((byte) -109, param3, var4_int);
          stackIn_3_0 = MusicPatchNode.loadFirstIndexedSpriteById(var4_int, -9671, param2, var5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("eh.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_a = true;
    }
}
