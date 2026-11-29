/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialRenderer implements WidgetRenderer {
    private int field_b;
    private int field_g;
    private int field_e;
    private int field_f;
    private BitmapFont field_c;
    private int field_i;
    private int field_h;
    private int field_a;
    static String field_d;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != 25434) {
          field_d = (String) null;
        }
    }

    DialRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_g = param4;
          this.field_f = param3;
          this.field_a = param6;
          this.field_c = param0;
          this.field_e = param2;
          this.field_h = param7;
          this.field_b = param1;
          this.field_i = param5;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        RadialSelectorWidget var14 = null;
        int var7 = 0;
        int var8 = 0;
        int var13 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        if (param4 != 4549) {
          return;
        }
        try {
          var14 = !(param3 instanceof RadialSelectorWidget) ? null : (RadialSelectorWidget) (param3);
          if (var14 == null) {
          }
          SoftwareRasterizer.fillRectangle(param1 + param3.field_w, param2 + param3.field_k, param3.field_p, param3.field_t, this.field_h);
          var7 = var14.field_L + (param3.field_w + param1);
          var8 = var14.field_F + (param2 + param3.field_k);
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_I, this.field_i);
          if (var14.field_H != -1) {
            var9 = 2.0 * ((double)var14.field_H * 3.141592653589793) / (double)var14.field_N;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_I);
            var12 = (int)(Math.cos(var9) * (double)var14.field_I);
            SoftwareRasterizer.fillCircle(var7 + var11, var8 + var12, 1, this.field_a);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = 3.141592653589793 * (double)var14.field_J * 2.0 / (double)var14.field_N;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_I);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_I);
          SoftwareRasterizer.drawLine(var7, var8, var11Lifetime1 + var7, var8 + var12Lifetime1, 1);
          if (this.field_c != null) {
            var13 = this.field_b + var14.field_I + var14.field_L;
            this.field_c.drawParagraph(param3.field_m, var13 + (param1 + param3.field_w), this.field_e + (param3.field_k + param2), -var13 + (-this.field_b + param3.field_p), param3.field_t - (this.field_b << 1), this.field_f, this.field_g, 1, 1, 0);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hh.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    static {
        field_d = "Level: <%0>";
    }
}
