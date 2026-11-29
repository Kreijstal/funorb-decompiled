/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LabeledCheckboxPainter implements WidgetRenderer {
    private int field_o;
    private int field_k;
    static java.security.SecureRandom field_b;
    private int field_m;
    private int field_f;
    private int field_c;
    private int field_e;
    static String field_i;
    private BitmapFont field_l;
    private int field_h;
    static Random field_n;
    private int field_g;
    private int field_a;
    private int field_j;
    private int field_d;

    final static void releaseStartupProgressGraphics(boolean param0) {
        PointerAndAppletSupport.field_b = null;
        if (param0) {
          field_b = (java.security.SecureRandom) null;
          HighscoreTableRequest.field_o = null;
          return;
        }
        HighscoreTableRequest.field_o = null;
    }

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        field_i = null;
        if (param0 <= 43) {
          return;
        }
        field_b = null;
    }

    public final void paintWidget(boolean param0, UiWidget param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        CheckboxWidget var11 = null;
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!(param1 instanceof CheckboxWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param1);
          }
          var11 = (CheckboxWidget) (stackIn_3_0);
          if (var11 != null) {
            param0 = param0 & var11.field_w;
          }
          var7 = 5592405;
          SoftwareRasterizer.fillRectangle(param3 + param1.field_r, param1.field_e + param2, param1.field_l, param1.field_p, this.field_g);
          if (param0) {
            var7 = 16777215;
          }
          var8 = this.field_k + (param1.field_r + param3);
          var9 = param2 + (param1.field_e + this.field_m);
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_o, this.field_d, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_o, this.field_d, var7);
          if (var11.field_u) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_o, var9 + this.field_d, 1);
            SoftwareRasterizer.drawLine(var8 + this.field_o, var9, var8, var9 + this.field_d, 1);
          }
          if (param4 < 19) {
            return;
          }
          if (this.field_l == null) {
            return;
          }
          var10 = this.field_k + (this.field_o + this.field_a);
          this.field_l.drawParagraph(param1.field_s, var10 + param1.field_r + param3, param1.field_e + (param2 + this.field_h), param1.field_l - this.field_a - var10, param1.field_p - (this.field_a << 1), this.field_j, this.field_f, this.field_c, this.field_e, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_18_0 = var6;
          stackIn_18_1 = new StringBuilder().append("pb.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    LabeledCheckboxPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_c = 1;
        this.field_e = 1;
        try {
          this.field_d = param7;
          this.field_f = param4;
          this.field_h = param2;
          this.field_k = param5;
          this.field_j = param3;
          this.field_a = param1;
          this.field_l = param0;
          this.field_g = param9;
          this.field_m = param6;
          this.field_o = param8;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "pb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_i = "Password is valid";
        field_n = new Random();
    }
}
