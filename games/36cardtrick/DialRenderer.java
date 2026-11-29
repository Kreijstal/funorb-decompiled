/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialRenderer implements WidgetRenderer {
    private BitmapFont field_c;
    static int field_h;
    private int field_b;
    private int field_e;
    private int field_g;
    private int field_i;
    private int field_a;
    private int field_f;
    private int field_d;

    final static void setLoadingProgress(float param0, int param1, String param2) {
        try {
          if (param1 <= 51) {
            String var4 = (String) null;
            DialRenderer.setLoadingProgress(-0.46710100769996643f, 7, (String) null);
          }
          DualLinkNode.field_g = param0;
          LabeledWidgetContainer.field_G = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ug.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static DelayedPcmStream createDelayedPcmStream(PcmStream param0, int param1, int param2) {
        RuntimeException var3 = null;
        String var4 = null;
        DelayedPcmStream stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 1) {
            var4 = (String) null;
            DialRenderer.setLoadingProgress(-0.6929006576538086f, 125, (String) null);
          }
          stackIn_3_0 = new DelayedPcmStream(param0, AudioOutput.field_m * param2 / 1000);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ug.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    DialRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_f = param4;
          this.field_g = param7;
          this.field_a = param1;
          this.field_c = param0;
          this.field_e = param6;
          this.field_d = param2;
          this.field_b = param3;
          this.field_i = param5;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ug.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    public final void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        RadialSelectorWidget var14 = null;
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          if (!(param1 instanceof RadialSelectorWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param1);
          }
          var14 = (RadialSelectorWidget) (stackIn_3_0);
          if (var14 != null) {
          }
          SoftwareRasterizer.fillRectangle(param1.field_o + param0, param3 + param1.field_i, param1.field_h, param1.field_q, this.field_g);
          var7 = param0 + param1.field_o + var14.field_E;
          var8 = param1.field_i + param3 + var14.field_M;
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_H, this.field_i);
          if (-1 != var14.field_I) {
            var9 = (double)var14.field_I * 3.141592653589793 * 2.0 / (double)var14.field_N;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_H);
            var12 = (int)(Math.cos(var9) * (double)var14.field_H);
            SoftwareRasterizer.fillCircle(var11 + var7, var8 + var12, 1, this.field_e);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = (double)var14.field_L * 3.141592653589793 * 2.0 / (double)var14.field_N;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_H);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_H);
          if (param2 != 11447) {
            this.field_f = -46;
          }
          SoftwareRasterizer.drawLine(var7, var8, var11Lifetime1 + var7, var12Lifetime1 + var8, 1);
          if (this.field_c == null) {
            return;
          }
          var13 = this.field_a + (var14.field_H + var14.field_E);
          this.field_c.drawParagraph(param1.field_r, param1.field_o + param0 + var13, this.field_d + param3 + param1.field_i, param1.field_h - var13 - this.field_a, -(this.field_a << 1) + param1.field_q, this.field_b, this.field_f, 1, 1, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("ug.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_h = -1;
    }
}
