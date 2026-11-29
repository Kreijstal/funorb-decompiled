/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedSpriteFrameLoader {
    static IndexedSprite[] field_e;
    static String field_c;
    static String field_a;
    static IndexedSprite[] field_d;
    static String field_b;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_c = null;
        field_e = null;
        field_b = null;
        if (param0 != 15596) {
          String var2 = (String) null;
          IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName((String) null, (byte) -61, (ResourceArchive) null, (String) null);
        }
    }

    final static IndexedSprite[] loadIndexedSpriteFramesByName(String param0, byte param1, ResourceArchive param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param2.getGroupIdByName(param3, (byte) -126);
          if (param1 < 52) {
            IndexedSpriteFrameLoader.clearStaticReferences(-72);
          }
          var5 = param2.getFileIdByName((byte) -86, param0, var4_int);
          stackIn_3_0 = StrongCacheEntry.loadIndexedSpriteFramesById(var5, true, var4_int, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("ij.A(");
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
        field_a = "Loading fonts";
        field_c = "Toggle fullscreen mode";
        field_b = "Login: ";
    }
}
