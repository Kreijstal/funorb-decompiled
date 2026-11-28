/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialWidgetRenderer implements WidgetRenderer {
    static FullscreenFocusCanvas field_f;
    private int field_e;
    static int[] field_j;
    private BitmapFont field_i;
    static int field_d;
    private int field_k;
    private int field_b;
    static RgbSprite field_c;
    private int field_g;
    private int field_a;
    private int field_h;
    private int field_l;

    public final void paintWidget(int param0, UiWidget param1, byte param2, boolean param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        DialWidget var15 = null;
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          if (param1 instanceof DialWidget) {
            stackIn_3_0 = (UiWidget) (param1);
          } else {
            stackIn_3_0 = null;
          }
          var15 = (DialWidget) (stackIn_3_0);
          if (var15 == null) {
          }
          SoftwareRasterizer.fillRectangle(param4 + param1.field_r, param0 + param1.field_i, param1.field_k, param1.field_m, this.field_l);
          var7 = param4 + param1.field_r + var15.field_H;
          var8 = var15.field_D + param0 + param1.field_i;
          SoftwareRasterizer.fillCircle(var7, var8, var15.field_I, this.field_k);
          if (var15.field_F != -1) {
            var9 = 3.141592653589793 * (double)var15.field_F * 2.0 / (double)var15.field_K;
            var11 = (int)(-Math.sin(var9) * (double)var15.field_I);
            var12 = (int)(Math.cos(var9) * (double)var15.field_I);
            SoftwareRasterizer.fillCircle(var7 + var11, var8 + var12, 1, this.field_a);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = 3.141592653589793 * (double)var15.field_J * 2.0 / (double)var15.field_K;
          var13 = 77 % ((param2 + 60) / 56);
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var15.field_I);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var15.field_I);
          SoftwareRasterizer.drawLine(var7, var8, var11Lifetime1 + var7, var12Lifetime1 + var8, 1);
          if (null == this.field_i) {
            return;
          }
          var14 = var15.field_I + (var15.field_H + this.field_h);
          this.field_i.drawParagraph(param1.field_h, param1.field_r + param4 + var14, param0 + param1.field_i + this.field_e, -this.field_h + (-var14 + param1.field_k), -(this.field_h << 1) + param1.field_m, this.field_b, this.field_g, 1, 1, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_12_0 = var6;
          stackIn_12_1 = new StringBuilder().append("sj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        if (param0 < 15) {
          return;
        }
        field_f = null;
        field_c = null;
    }

    DialWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_i = param0;
          this.field_k = param5;
          this.field_l = param7;
          this.field_b = param3;
          this.field_e = param2;
          this.field_h = param1;
          this.field_a = param6;
          this.field_g = param4;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "sj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_d = -1;
    }
}
