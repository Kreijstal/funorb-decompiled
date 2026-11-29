/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxRenderer implements WidgetRenderer {
    private int field_r;
    private int field_j;
    private int field_p;
    static String[] field_k;
    private int field_o;
    private int field_e;
    private int field_a;
    static int field_d;
    static String field_h;
    private int field_q;
    private int field_b;
    private BitmapFont field_g;
    static QuickChatParameterType field_m;
    private int field_n;
    private int field_i;
    static String field_l;
    static String field_f;
    private int field_c;

    public static void clearStaticReferences(boolean param0) {
        field_h = null;
        field_f = null;
        field_l = null;
        field_k = null;
        if (param0) {
          CheckboxRenderer.clearStaticReferences(true);
          field_m = null;
          return;
        }
        field_m = null;
    }

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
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
        CheckboxWidget var11 = null;
        try {
          if (!(param3 instanceof CheckboxWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param3);
          }
          var11 = (CheckboxWidget) (stackIn_3_0);
          if (var11 != null) {
            param0 = param0 & var11.field_E;
          }
          var7 = 5592405;
          if (param0) {
            var7 = 16777215;
          }
          SoftwareRasterizer.fillRectangle(param3.field_w + param1, param3.field_k + param2, param3.field_p, param3.field_t, this.field_i);
          var8 = param1 + (param3.field_w + this.field_e);
          if (param4 != 4549) {
            field_h = (String) null;
          }
          var9 = param2 + (param3.field_k + this.field_j);
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_b, this.field_r, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_b, this.field_r, var7);
          if (var11.field_z) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_b, var9 + this.field_r, 1);
            SoftwareRasterizer.drawLine(var8 + this.field_b, var9, var8, this.field_r + var9, 1);
          }
          if (this.field_g != null) {
            var10 = this.field_q + (this.field_e + this.field_b);
            this.field_g.drawParagraph(param3.field_m, param1 - (-param3.field_w - var10), param2 + param3.field_k + this.field_c, param3.field_p - (var10 + this.field_q), -(this.field_q << 1) + param3.field_t, this.field_o, this.field_a, this.field_n, this.field_p, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_17_0 = var6;
          stackIn_17_1 = new StringBuilder().append("bb.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param4).append(')').toString());
        }
    }

    final static PendingHighscoreSubmission queueAndSendHighscoreSubmission(int param0, int param1, int param2, int param3, int param4, int[] param5, int param6, int param7, int param8) {
        PendingHighscoreSubmission var9 = null;
        RuntimeException var9_ref = null;
        PendingHighscoreSubmission stackIn_2_0 = null;
        PendingHighscoreSubmission stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = new PendingHighscoreSubmission(param0, param6, param3, param1, param8, param2, param5);
          AccountValidationStatus.field_f.addLast(-113, var9);
          if (param7 != 0) {
            stackIn_2_0 = (PendingHighscoreSubmission) null;
            return stackIn_2_0;
          }
          MatchingFieldValidator.writeHighscoreSubmissionPacket(param4, var9, (byte) 80);
          stackIn_4_0 = var9;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_7_0 = var9_ref;
          stackIn_7_1 = new StringBuilder().append("bb.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    CheckboxRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_p = 1;
        this.field_n = 1;
        try {
          this.field_e = param5;
          this.field_r = param7;
          this.field_a = param4;
          this.field_g = param0;
          this.field_i = param9;
          this.field_j = param6;
          this.field_q = param1;
          this.field_c = param2;
          this.field_b = param8;
          this.field_o = param3;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "bb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_h = "Orb points: <%0>";
        field_l = "Cancel";
        field_m = new QuickChatParameterType(8, 0, 4, 1);
        field_f = "Press escape for menu";
    }
}
