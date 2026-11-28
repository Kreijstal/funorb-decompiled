/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxRenderer implements WidgetRenderer {
    private int field_a;
    private int field_l;
    private int field_c;
    static int[] field_d;
    private BitmapFont field_i;
    private int field_o;
    static ResourceArchive field_e;
    static boolean field_p;
    private int field_b;
    private int field_g;
    private int field_n;
    static GameApplet field_f;
    private int field_j;
    private int field_m;
    static long field_q;
    private int field_k;
    private int field_h;

    final static int getTargetFramesPerSecond(int param0) {
        if (param0 >= -5) {
          CheckboxRenderer.getTargetFramesPerSecond(35);
          return (int)(1000000000L / ImageProducerRasterBuffer.field_j);
        }
        return (int)(1000000000L / ImageProducerRasterBuffer.field_j);
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_e = null;
        int var1 = -57 % ((param0 - 3) / 47);
    }

    public final void paintWidget(int param0, int param1, boolean param2, byte param3, UiWidget param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        CheckboxWidget var12 = null;
        try {
          if (!(param4 instanceof CheckboxWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param4);
          }
          var12 = (CheckboxWidget) (stackIn_3_0);
          if (var12 != null) {
            param2 = param2 & var12.field_t;
          }
          var7 = 5592405;
          if (param2) {
            var7 = 16777215;
          }
          SoftwareRasterizer.fillRectangle(param4.field_p + param0, param4.field_n + param1, param4.field_l, param4.field_h, this.field_k);
          var8 = param0 - (-param4.field_p - this.field_b);
          var9 = param4.field_n + param1 + this.field_g;
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_n, this.field_c, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_n, this.field_c, var7);
          if (var12.field_y) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_n, this.field_c + var9, 1);
            SoftwareRasterizer.drawLine(var8 + this.field_n, var9, var8, var9 + this.field_c, 1);
          }
          var10 = -41 % ((51 - param3) / 47);
          if (null == this.field_i) {
            return;
          }
          var11 = this.field_a + (this.field_n + this.field_b);
          this.field_i.drawParagraph(param4.field_k, param4.field_p + (param0 + var11), this.field_h + param1 + param4.field_n, param4.field_l - this.field_a - var11, param4.field_h - (this.field_a << 1), this.field_j, this.field_l, this.field_o, this.field_m, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_17_0 = var6;
          stackIn_17_1 = new StringBuilder().append("wi.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    CheckboxRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_o = 1;
        this.field_m = 1;
        try {
          this.field_l = param4;
          this.field_c = param7;
          this.field_n = param8;
          this.field_g = param6;
          this.field_k = param9;
          this.field_j = param3;
          this.field_h = param2;
          this.field_i = param0;
          this.field_a = param1;
          this.field_b = param5;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "wi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_d = new int[8192];
        field_f = null;
    }
}
