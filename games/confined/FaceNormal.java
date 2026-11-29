/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FaceNormal {
    int field_c;
    static int field_a;
    int field_d;
    static String field_e;
    int field_b;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 != 75) {
          FaceNormal.clearStaticReferences((byte) 30);
        }
    }

    final static void drawBeveledBarFrame(boolean param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = Confined.field_J ? 1 : 0;
        try {
          SoftwareRasterizer.drawHorizontalLine(param2, param1, param4 + 1, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param2, param3 + param1, param4 + 1, 12105912);
          var5_int = 1;
          if (SoftwareRasterizer.field_b > var5_int + param1) {
            var5_int = SoftwareRasterizer.field_b - param1;
          }
          var6 = param3;
          if (SoftwareRasterizer.field_j < param1 + var6) {
            var6 = SoftwareRasterizer.field_j - param1;
          }
          if (!param0) {
            field_a = 105;
          }
          for (var7 = var5_int; var6 > var7; var7++) {
            var8 = var7 * 48 / param3 + 152;
            var9 = var8 << 8 | var8 << 16 | var8;
            SoftwareRasterizer.field_h[(var7 + param1) * SoftwareRasterizer.field_g + param2] = var9;
            SoftwareRasterizer.field_h[param4 + param2 + (var7 + param1) * SoftwareRasterizer.field_g] = var9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var5), "ea.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_e = "Watch Introduction";
    }
}
