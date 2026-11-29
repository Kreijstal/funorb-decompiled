/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialWidgetPainter implements WidgetRenderer {
    static IndexedSprite[] field_a;
    static String field_i;
    private int field_k;
    private int field_j;
    private int field_f;
    private int field_h;
    private int field_l;
    private BitmapFont field_c;
    static String field_b;
    private int field_e;
    static int[] field_g;
    private int field_d;

    public final void paintWidget(int param0, int param1, boolean param2, UiWidget param3, int param4) {
        int var7 = 0;
        int var8 = 0;
        int var13 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        RadialSelectorWidget var14 = !(param3 instanceof RadialSelectorWidget) ? null : (RadialSelectorWidget) (param3);
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        if (var14 == null) {
        }
        if (param4 != -3284) {
          return;
        }
        try {
          SoftwareRasterizer.fillRectangle(param1 + param3.field_t, param3.field_o + param0, param3.field_j, param3.field_v, this.field_j);
          var7 = var14.field_L + (param1 + param3.field_t);
          var8 = var14.field_F + (param3.field_o + param0);
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_I, this.field_k);
          if (var14.field_H != -1) {
            var9 = 3.141592653589793 * (double)var14.field_H * 2.0 / (double)var14.field_K;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_I);
            var12 = (int)(Math.cos(var9) * (double)var14.field_I);
            SoftwareRasterizer.fillCircle(var11 + var7, var8 + var12, 1, this.field_h);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = (double)var14.field_G * 3.141592653589793 * 2.0 / (double)var14.field_K;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_I);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_I);
          SoftwareRasterizer.drawLine(var7, var8, var11Lifetime1 + var7, var8 + var12Lifetime1, 1);
          if (null != this.field_c) {
            var13 = var14.field_L - (-var14.field_I - this.field_d);
            this.field_c.drawParagraph(param3.field_u, var13 + (param1 + param3.field_t), param3.field_o + param0 + this.field_f, param3.field_j - this.field_d - var13, param3.field_v - (this.field_d << 1), this.field_e, this.field_l, 1, 1, 0);
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ib.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_a = null;
        field_i = null;
        field_g = null;
        if (!param0) {
          return;
        }
        DialWidgetPainter.clearStaticReferences(true);
    }

    final static void blendFlatHalfOpacitySpan(int param0, int[] param1, int param2, int param3, int param4) {
        int var8 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int[] var9 = null;
        var8 = Lexicominos.field_L ? 1 : 0;
        if (param4 >= -36) {
          return;
        }
        param2--;
        while (param2 >= 0) {
          try {
            var9 = param1;
            var5 = var9;
            var6 = param0;
            var7 = param3;
            var9[var6] = (BrowserNavigationSupport.bitwiseAnd(var9[var6], 16711422) >> 1) + var7;
            param0++;
          } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5_ref = decompiledCaughtException;
            stackIn_10_0 = var5_ref;
            stackIn_10_1 = new StringBuilder().append("ib.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_11_2 = "null";
            } else {
              stackIn_11_2 = "{...}";
            }
            throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
          }
          param2--;
        }
    }

    DialWidgetPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_h = param6;
          this.field_k = param5;
          this.field_c = param0;
          this.field_d = param1;
          this.field_j = param7;
          this.field_e = param3;
          this.field_f = param2;
          this.field_l = param4;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ib.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_b = "Data server full or too many connections from your address. Please try again in a few minutes.";
        field_i = "The account name you use to access RuneScape and other Jagex.com games";
        field_g = new int[]{0, 0, 0, 10, 40, 125, 250, 500, 1000};
    }
}
