/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidgetRenderer implements WidgetRenderer {
    private int field_f;
    private int field_e;
    private BitmapFont field_m;
    private int field_a;
    private int field_d;
    static IntrusiveDeque field_h;
    private int field_n;
    private int field_g;
    private int field_j;
    private int field_i;
    private int field_k;
    private int field_c;
    static String field_b;
    static volatile int field_l;
    private int field_o;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        int var1 = 44 % ((param0 + 28) / 59);
        field_h = null;
    }

    public final void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        ToggleCheckboxWidget var11 = null;
        try {
          if (!(param4 instanceof ToggleCheckboxWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param4);
          }
          var11 = (ToggleCheckboxWidget) (stackIn_3_0);
          if (var11 != null) {
            param3 = param3 & var11.field_H;
          }
          var7 = 5592405;
          if (param3) {
            var7 = 16777215;
          }
          if (param0 < 58) {
            return;
          }
          SoftwareRasterizer.fillRectangle(param4.field_u + param1, param4.field_r + param2, param4.field_y, param4.field_C, this.field_k);
          var8 = this.field_c + param4.field_u + param1;
          var9 = param2 + (param4.field_r + this.field_d);
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_f, this.field_a, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_f, this.field_a, var7);
          if (var11.field_I) {
            SoftwareRasterizer.drawLine(var8, var9, this.field_f + var8, var9 + this.field_a, 1);
            SoftwareRasterizer.drawLine(this.field_f + var8, var9, var8, this.field_a + var9, 1);
          }
          if (this.field_m == null) {
            return;
          }
          var10 = this.field_o + (this.field_c + this.field_f);
          this.field_m.drawParagraph(param4.field_v, var10 + (param4.field_u + param1), this.field_e + param4.field_r + param2, param4.field_y + (-var10 - this.field_o), -(this.field_o << 1) + param4.field_C, this.field_g, this.field_i, this.field_j, this.field_n, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_20_0 = var6;
          stackIn_20_1 = new StringBuilder().append("nd.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    CheckboxWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_j = 1;
        this.field_n = 1;
        try {
          this.field_f = param8;
          this.field_o = param1;
          this.field_m = param0;
          this.field_g = param3;
          this.field_e = param2;
          this.field_a = param7;
          this.field_c = param5;
          this.field_i = param4;
          this.field_d = param6;
          this.field_k = param9;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "nd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_h = new IntrusiveDeque();
        field_b = "Send private Quick Chat to <%0>";
        field_l = 0;
    }
}
