/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ParagraphTextPainter implements WidgetRenderer {
    private BitmapFont field_d;
    private int field_e;
    private int field_a;
    static Calendar field_c;
    static RgbSprite[] field_f;
    static BitmapFont field_b;
    static AccountRequestState field_g;

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        int stackIn_6_0 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = OrbDefence.field_D ? 1 : 0;
        try {
          if (!param2.field_t &&
            !param2.isFocused(-81)) {
            stackIn_6_0 = 2188450;
          } else {
            stackIn_6_0 = 3249872;
          }
          var6_int = stackIn_6_0;
          this.field_d.drawParagraph("<u=" + Integer.toString(var6_int, 16) + ">" + param2.field_l + "</u>", param2.field_s + param1, param2.field_n + param0, param2.field_m, param2.field_r, var6_int, -1, this.field_a, this.field_e, this.field_d.field_H + this.field_d.field_B);
          if (param2.isFocused(-81)) {
            var7 = this.field_d.stringWidth(param2.field_l);
            var8 = this.field_d.field_H + this.field_d.field_B;
            var9 = param2.field_s + param1;
            if (2 == this.field_a) {
              var9 = var9 + (param2.field_m - var7);
            } else {
              if (this.field_a == 1) {
                var9 = var9 + (-var7 + param2.field_m >> 1);
              }
            }
            var10 = param2.field_n + param0;
            if (this.field_e != 2) {
              if (this.field_e == 1) {
                var10 = var10 + (-var8 + param2.field_r >> 1);
              }
            } else {
              var10 = var10 + (-var8 + param2.field_r);
            }
            SpriteFrameWidths.drawClippedDottedRectangle(4 + var7, false, var9 - 2, var8, var10 + 2);
          }
          if (param3 == -4394) {
            return;
          }
          ParagraphTextPainter.clearClientDialogReferences(-104);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_21_0 = var6;
          stackIn_21_1 = new StringBuilder().append("qc.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static String reverseString(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        String stackIn_3_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          var2_int = param0.length();
          var3 = new char[var2_int];
          var4 = 0;
          if (param1 != 1) {
            stackIn_3_0 = (String) null;
            return stackIn_3_0;
          }
          while (var2_int > var4) {
            var3[-var4 + var2_int - 1] = param0.charAt(var4);
            var4++;
          }
          stackIn_7_0 = new String(var3);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("qc.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public ParagraphTextPainter() {
        this.field_e = 1;
        this.field_d = SharedInterfaceResources.field_f;
        this.field_a = 1;
    }

    public static void clearClientDialogReferences(int param0) {
        field_b = null;
        field_c = null;
        field_g = null;
        if (param0 == 4784) {
          field_f = null;
          return;
        }
        String var2 = (String) null;
        ParagraphTextPainter.reverseString((String) null, 64);
        field_f = null;
    }

    ParagraphTextPainter(BitmapFont param0, int param1, int param2) {
        try {
          this.field_d = param0;
          this.field_a = param1;
          this.field_e = param2;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "qc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_c = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
