/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialControlPainter implements ComponentLayout {
    static String field_k;
    private int field_c;
    private int field_e;
    private int field_b;
    static int field_h;
    private int field_a;
    private BitmapFont field_d;
    static boolean field_i;
    private int field_f;
    private int field_j;
    private int field_g;

    public final void paintWidget(int param0, int param1, boolean param2, UiComponent param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        RadialSelectorWidget var14 = null;
        UiComponent stackIn_5_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          if (param0 > -36) {
            return;
          }
          if (!(param3 instanceof RadialSelectorWidget)) {
            stackIn_5_0 = null;
          } else {
            stackIn_5_0 = (UiComponent) (param3);
          }
          var14 = (RadialSelectorWidget) (stackIn_5_0);
          SoftwareRasterizer.fillRectangle(param1 + param3.field_y, param3.field_z + param4, param3.field_u, param3.field_j, this.field_j);
          if (var14 != null) {
          }
          var7 = param3.field_y + (param1 + var14.field_U);
          var8 = param4 + param3.field_z + var14.field_R;
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_O, this.field_c);
          if (-1 != var14.field_K) {
            var9 = 3.141592653589793 * (double)var14.field_K * 2.0 / (double)var14.field_N;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_O);
            var12 = (int)(Math.cos(var9) * (double)var14.field_O);
            SoftwareRasterizer.fillCircle(var7 + var11, var12 + var8, 1, this.field_g);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = (double)var14.field_Q * 3.141592653589793 * 2.0 / (double)var14.field_N;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_O);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_O);
          SoftwareRasterizer.drawLine(var7, var8, var11Lifetime1 + var7, var8 + var12Lifetime1, 1);
          if (null == this.field_d) {
            return;
          }
          var13 = this.field_a + var14.field_U + var14.field_O;
          this.field_d.drawParagraph(param3.field_i, var13 + param3.field_y + param1, this.field_f + param4 + param3.field_z, param3.field_u - var13 - this.field_a, param3.field_j - (this.field_a << 1), this.field_b, this.field_e, 1, 1, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("ee.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1) {
          DialControlPainter.clearStaticReferences(55);
          field_k = null;
          return;
        }
        field_k = null;
    }

    DialControlPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_b = param3;
          this.field_d = param0;
          this.field_f = param2;
          this.field_g = param6;
          this.field_j = param7;
          this.field_e = param4;
          this.field_c = param5;
          this.field_a = param1;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ee.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_k = "Continue";
        field_i = true;
    }
}
