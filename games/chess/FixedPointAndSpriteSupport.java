/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FixedPointAndSpriteSupport {
    static String field_b;
    static String field_a;

    final static int[] toFixedPointArray(int param0, int param1, double[] param2) {
        int var4 = 0;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int var5 = 0;
        int[] var6 = null;
        int[] stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Chess.field_G;
        try {
          var6 = new int[param2.length];
          var3 = var6;
          for (var4 = param1 + param2.length; var4 >= 0; var4--) {
            var6[var4] = (int)(0.5 + (double)(1 << param0) * param2[var4]);
          }
          stackIn_5_0 = var3;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("rd.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static RgbSprite createSolidSquareSprite(int param0, int param1, int param2) {
        int var5 = Chess.field_G;
        RgbSprite var6 = new RgbSprite(param0, param0);
        RgbSprite var3 = var6;
        int var4 = 0;
        if (param2 != 14727) {
          return (RgbSprite) null;
        }
        while (var4 < var3.field_x.length) {
          var6.field_x[var4] = param1;
          var4++;
        }
        return var3;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 32286) {
          field_a = (String) null;
        }
    }

    static {
        field_a = "Please try again in a few minutes.";
        field_b = "to keep fullscreen or";
    }
}
