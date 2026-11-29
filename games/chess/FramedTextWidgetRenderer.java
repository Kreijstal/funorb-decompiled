/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FramedTextWidgetRenderer implements WidgetRenderer {
    private int field_d;
    static String field_b;
    private int field_m;
    private int field_n;
    static QuickChatParameterType field_j;
    private BitmapFont field_p;
    private int field_k;
    private int field_i;
    private int field_f;
    static int field_h;
    private int field_l;
    static String[] field_g;
    static int field_c;
    static MidiPcmStream field_a;
    static String field_e;
    static float field_o;

    public final void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        WhirlpoolAndBrowserSupport var14 = null;
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          if (param4 instanceof WhirlpoolAndBrowserSupport) {
            stackIn_3_0 = (UiWidget) (param4);
          } else {
            stackIn_3_0 = null;
          }
          var14 = (WhirlpoolAndBrowserSupport) (stackIn_3_0);
          SoftwareRasterizer.fillRectangle(param1 + param4.field_u, param2 + param4.field_r, param4.field_y, param4.field_C, this.field_l);
          if (param0 < 58) {
            this.field_p = (BitmapFont) null;
          }
          if (var14 != null) {
          }
          var7 = param1 + param4.field_u + var14.field_Q;
          var8 = param4.field_r + (param2 + var14.field_M);
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_T, this.field_k);
          if (var14.field_S != -1) {
            var9 = 2.0 * (3.141592653589793 * (double)var14.field_S) / (double)var14.field_P;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_T);
            var12 = (int)(Math.cos(var9) * (double)var14.field_T);
            SoftwareRasterizer.fillCircle(var7 + var11, var8 + var12, 1, this.field_n);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = 2.0 * ((double)var14.field_R * 3.141592653589793) / (double)var14.field_P;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_T);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_T);
          SoftwareRasterizer.drawLine(var7, var8, var11Lifetime1 + var7, var12Lifetime1 + var8, 1);
          if (this.field_p == null) {
            return;
          }
          var13 = this.field_f + (var14.field_T + var14.field_Q);
          this.field_p.drawParagraph(param4.field_v, param4.field_u + (param1 + var13), this.field_m + param2 + param4.field_r, param4.field_y + (-this.field_f - var13), -(this.field_f << 1) + param4.field_C, this.field_d, this.field_i, 1, 1, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("ka.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static void resendPendingHighscoreRequests(byte param0, int param1) {
        int var3 = 0;
        HighscoreQuery var4 = null;
        ChessMatchStatsSubmission var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Chess.field_G;
        try {
          var5 = (ChessMatchStatsSubmission) (MultiMarkerSliderWidget.field_O.beginBackward(-18110));
          if (param0 > -31) {
            return;
          }
          while (var5 != null) {
            MarkerSliderRenderer.writeHighscoreSubmissionPacket(0, param1, var5);
            var5 = (ChessMatchStatsSubmission) (MultiMarkerSliderWidget.field_O.nextBackward((byte) -112));
          }
          var4 = (HighscoreQuery) (InteractiveWidget.field_L.beginBackward(-18110));
          while (var4 != null) {
            MatchPointerControl.writeHighscoreTableRequestPacket(param1, -90, var4);
            var4 = (HighscoreQuery) (InteractiveWidget.field_L.nextBackward((byte) -121));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "ka.B(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 == -122) {
          field_g = null;
          field_j = null;
          field_b = null;
          field_a = null;
          field_e = null;
          return;
        }
        field_j = (QuickChatParameterType) null;
        field_g = null;
        field_j = null;
        field_b = null;
        field_a = null;
        field_e = null;
    }

    FramedTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_i = param4;
          this.field_d = param3;
          this.field_m = param2;
          this.field_p = param0;
          this.field_k = param5;
          this.field_f = param1;
          this.field_n = param6;
          this.field_l = param7;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ka.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_b = "Report abuse";
        field_h = 1;
        field_j = new QuickChatParameterType(4, 1, 1, 1);
        field_c = 0;
        field_e = "Creating your account";
    }
}
