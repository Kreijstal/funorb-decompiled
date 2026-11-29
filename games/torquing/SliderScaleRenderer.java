/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SliderScaleRenderer implements WidgetRenderer {
    private BitmapFont field_c;
    static byte field_e;
    private int field_k;
    private int field_h;
    static String field_a;
    static int field_j;
    private int field_i;
    private int field_g;
    static volatile int field_b;
    private int field_l;
    private int field_d;
    static volatile int field_f;

    public static void clearStaticReferences(byte param0) {
        if (param0 < 104) {
          SliderScaleRenderer.resetGameFeatureFlags(43);
          field_a = null;
          return;
        }
        field_a = null;
    }

    public final void paintWidget(int param0, int param1, int param2, boolean param3, UiWidget param4) {
        int var10 = 0;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        MarkerSliderWidget var12 = null;
        var11 = Torquing.field_u;
        try {
          if (!(param4 instanceof MarkerSliderWidget)) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = (UiWidget) (param4);
          }
          var12 = (MarkerSliderWidget) (stackIn_4_0);
          SoftwareRasterizer.fillRectangle(param2 + param4.x, param1 + param4.y, param4.width, param4.height, this.field_i);
          if (var12 != null) {
          }
          if (param0 < 89) {
            return;
          }
          var7 = -(2 * var12.field_F) + param4.width;
          var8 = param4.x + param2 + var12.field_F;
          var9 = var12.field_C + (param1 + param4.y);
          SoftwareRasterizer.drawLine(var8, var9, var7 + var8, var9, this.field_g);
          for (var10 = var12.getMarkerCount(0) - 1; 0 <= var10; var10--) {
            SoftwareRasterizer.fillCircle(var8 + var7 * var12.getMarkerValue(var10, 0) / var12.getMaximumValue((byte) -108), var9, this.field_k, this.field_h);
          }
          if (this.field_c == null) {
            return;
          }
          this.field_c.drawCentred(var12.text, var7 / 2 + var8, var12.field_C + var9 + this.field_c.field_q, this.field_l, this.field_d);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("rn.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static int multiplyFixed16(int param0, byte param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3 = param0 >> 16;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (param1 == -18) {
          var4 = param0 & 65535;
          var5 = param2 >> 16;
          var6 = param2 & 65535;
          return var4 * var5 + (var3 * param2 + (var4 * var6 >> 16));
        }
        field_b = 126;
        var4Lifetime1 = param0 & 65535;
        var5Lifetime1 = param2 >> 16;
        var6Lifetime1 = param2 & 65535;
        return var4Lifetime1 * var5Lifetime1 + (var3 * param2 + (var4Lifetime1 * var6Lifetime1 >> 16));
    }

    SliderScaleRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_g = param3;
          this.field_l = param1;
          this.field_d = param2;
          this.field_h = param6;
          this.field_c = param0;
          this.field_k = param5;
          this.field_i = param4;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "rn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final static void resetGameFeatureFlags(int param0) {
        ShapeLineRasterizer.field_c = 0;
        if (param0 > -3) {
          field_j = 64;
        }
    }

    static {
        field_j = 0;
        field_e = (byte) 1;
        field_a = "EXCLUSIVE";
        field_f = 0;
        field_b = -1;
    }
}
