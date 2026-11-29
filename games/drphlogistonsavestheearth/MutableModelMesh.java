/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MutableModelMesh {
    short[] field_A;
    short[] field_J;
    byte field_G;
    int[] field_r;
    static RgbSprite[] field_n;
    short[] field_D;
    short[] field_E;
    int[] field_p;
    int[] field_c;
    int field_j;
    short field_q;
    short[] field_B;
    static TooltipAndWidgetTheme field_Q;
    short[] field_v;
    short[] field_L;
    byte[] field_O;
    int[] field_x;
    int[] field_y;
    short[] field_M;
    short[] field_l;
    static String field_g;
    int field_I;
    short[] field_a;
    short[] field_w;
    static int[] field_t;
    short[] field_h;
    int[] field_u;
    short[] field_P;
    short[] field_R;
    short[] field_k;
    short[] field_e;
    short[] field_K;
    int field_C;
    short field_m;
    private boolean field_F;
    short field_H;
    int field_d;
    int field_N;
    int field_s;
    int[] field_o;
    short[] field_z;
    int[] field_b;
    int[] field_i;
    static String field_f;

    final void translateVertices(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        for (var5 = param2; this.field_q > var5; var5++) {
          this.field_J[var5] = (short)(this.field_J[var5] + param0);
          this.field_w[var5] = (short)(this.field_w[var5] + param3);
          this.field_P[var5] = (short)(this.field_P[var5] + param1);
        }
        this.invalidateMeshBounds(param2 ^ 17503);
    }

    final static void appendBoundedChatHistory(ChatMessage param0, byte param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var4 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        int var6 = 0;
        int var2_intLifetime1;
        int var3Lifetime1;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            TickMarkSliderPainter.field_e[var2_int] = 0;
          }
          var2_intLifetime1 = 96 / ((80 - param1) / 36);
          for (var3 = 0; var3 < TooltipAndWidgetTheme.field_e; var3++) {
            if (param0.field_a == TextLineMetrics.field_c[var3].field_a) {
              dupTemp$3 = TextLineMetrics.field_c[var3].getChatMessagePriority((byte) -93);
              TickMarkSliderPainter.field_e[dupTemp$3] = TickMarkSliderPainter.field_e[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatMessagePriority((byte) -99);
          TickMarkSliderPainter.field_e[dupTemp$0] = TickMarkSliderPainter.field_e[dupTemp$0] + 1;
          var3Lifetime1 = 0;
          for (var4 = 0; var4 < TooltipAndWidgetTheme.field_e; var4++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_a == TextLineMetrics.field_c[var4].field_a) {
              var5 = TextLineMetrics.field_c[var4].getChatMessagePriority((byte) -79);
              if (TickMarkSliderPainter.field_e[var5] > RasterHighlightSupport.field_a) {
                TickMarkSliderPainter.field_e[var5] = TickMarkSliderPainter.field_e[var5] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var3Lifetime1;
              var3Lifetime1++;
              TextLineMetrics.field_c[incrementValue$2] = TextLineMetrics.field_c[var4];
            }
          }
          TooltipAndWidgetTheme.field_e = var3Lifetime1;
          fieldTemp$1 = TooltipAndWidgetTheme.field_e;
          TooltipAndWidgetTheme.field_e = TooltipAndWidgetTheme.field_e + 1;
          TextLineMetrics.field_c[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("ja.F(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_Q = null;
        field_t = null;
        int var1 = 76 / ((-13 - param0) / 46);
        field_f = null;
        field_n = null;
    }

    final static int[] buildFixedPointRotationBasis(int param0, int param1, int param2) {
        int var3 = SecondaryNodeDeque.sampleFixedPointSine(-20870, param0);
        int var4 = LoginCredentials.sampleFixedPointSine(param0, (byte) 74);
        if (param2 != 32767) {
          ChatMessage var11 = (ChatMessage) null;
          MutableModelMesh.appendBoundedChatHistory((ChatMessage) null, (byte) -56);
        }
        int var5 = SecondaryNodeDeque.sampleFixedPointSine(-20870, param1);
        int var6 = LoginCredentials.sampleFixedPointSine(param1, (byte) 74);
        int var7 = (int)((long)var3 * (long)var5 >> 16);
        int var8 = (int)((long)var3 * (long)var6 >> 16);
        int var9 = (int)((long)var5 * (long)var4 >> 16);
        int var10 = (int)((long)var6 * (long)var4 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    final void computeMeshBoundsIfNeeded(int param0) {
        int var8 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var9;
        int var10;
        int var11;
        int var12;
        var12 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.field_F) {
          return;
        }
        this.field_F = true;
        var2 = param0;
        var3 = 32767;
        var4 = 32767;
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; var8 < this.field_q; var8++) {
          var9 = this.field_J[var8];
          var10 = this.field_w[var8];
          var11 = this.field_P[var8];
          if (var3 > var10) {
            var3 = var10;
          }
          if (var5 < var9) {
            var5 = var9;
          }
          if (var10 > var6) {
            var6 = var10;
          }
          if (var2 > var9) {
            var2 = var9;
          }
          if (var7 < var11) {
            var7 = var11;
          }
          if (var11 < var4) {
            var4 = var11;
          }
        }
        this.field_d = var3;
        this.field_C = var7;
        this.field_s = var2;
        this.field_j = var4;
        this.field_I = var5;
        this.field_N = var6;
    }

    final void scaleVertices(int param0, int param1, int param2, byte param3, int param4) {
        int var6 = 0;
        int var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        for (var6 = 0; var6 < this.field_q; var6++) {
          this.field_J[var6] = (short)(param2 * this.field_J[var6] / param4);
          this.field_w[var6] = (short)(this.field_w[var6] * param0 / param4);
          this.field_P[var6] = (short)(this.field_P[var6] * param1 / param4);
        }
        if (param3 > -32) {
          this.field_d = 30;
        }
        this.invalidateMeshBounds(17503);
    }

    private final void invalidateMeshBounds(int param0) {
        if (param0 != 17503) {
          this.field_C = 87;
        }
        this.field_F = false;
    }

    MutableModelMesh() {
        this.field_F = false;
        this.field_G = (byte) 0;
    }

    static {
        field_g = "FULL ACCESS";
        field_f = "Continue";
    }
}
