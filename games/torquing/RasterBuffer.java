/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class RasterBuffer {
    java.awt.Image field_c;
    int field_g;
    static String field_b;
    static int field_h;
    static Sprite field_f;
    int field_a;
    int[] field_d;
    static int field_e;

    public static void clearRasterBufferStatics(byte param0) {
        field_b = null;
        if (param0 >= 49) {
          field_f = null;
          return;
        }
        RasterBuffer.drawClippedCubicCurve(-77, 104, 51, -92, -88, -93, -3, -81, -109, 127);
        field_f = null;
    }

    final void setAsRasterTarget(int param0) {
        SoftwareRasterizer.setRasterBuffer(this.field_d, this.field_g, this.field_a);
        if (param0 > -82) {
          this.field_d = (int[]) null;
        }
    }

    abstract void drawImage(int param0, int param1, int param2, java.awt.Graphics param3);

    abstract void initialize(java.awt.Component param0, byte param1, int param2, int param3);

    final static void drawClippedCubicCurve(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var24 = 0;
        int var10_int = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        var35 = Torquing.field_u;
        try {
          if (param9 > -65) {
            return;
          }
          if (param5 == param4 &&
            param7 == param1 &&
            param6 == param8 &&
            param0 == param2) {
            MatchingFieldValidator.drawClippedShapeLine(param4, param3, param7, param8, param2, false);
            return;
          }
          var10_int = param4;
          var11 = param7;
          var12 = param4 * 3;
          var13 = 3 * param7;
          var14 = param5 * 3;
          var15 = 3 * param1;
          var16 = 3 * param6;
          var17 = 3 * param0;
          var18 = var14 - var16 + (param8 - param4);
          var19 = -param7 + var15 + param2 - var17;
          var20 = -var14 + var16 + (-var14 + var12);
          var21 = var13 + (-var15 + (var17 - var15));
          var22 = var14 - var12;
          var23 = var15 - var13;
          for (var24 = 128; 4096 >= var24; var24 += 128) {
            var25 = var24 * var24 >> 12;
            var26 = var25 * var24 >> 12;
            var27 = var18 * var26;
            var28 = var19 * var26;
            var29 = var25 * var20;
            var30 = var25 * var21;
            var31 = var22 * var24;
            var32 = var24 * var23;
            var33 = (var29 + (var27 + var31) >> 12) + param4;
            var34 = param7 + (var32 + (var30 + var28) >> 12);
            MatchingFieldValidator.drawClippedShapeLine(var10_int, param3, var11, var33, var34, false);
            var10_int = var33;
            var11 = var34;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var10), "kn.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_b = "Menu";
        field_h = 480;
        field_e = 0;
    }
}
