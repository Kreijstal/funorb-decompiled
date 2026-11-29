/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterStateStack {
    static int field_c;
    static IntrusiveDeque field_a;
    static int field_d;
    static double[] field_b;

    final static IndexedSprite loadIndexedSpriteById(int param0, int param1, ResourceArchive param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 92 / ((param3 - 64) / 38);
          if (SpriteSheetLoader.loadSpriteSheet(param0, param2, -1, param1)) {
            return IndexedSpriteFactory.buildFirstDecodedIndexedSprite((byte) -97);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("bf.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 3) {
          RasterStateStack.clearStaticReferences(-44);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_a = new IntrusiveDeque();
        field_b = new double[3];
    }
}
