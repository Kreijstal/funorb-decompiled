/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RichTextLayout extends TextLayout {
    private int field_i;
    private int field_j;
    private String field_n;
    private int field_o;
    private boolean field_m;
    private int field_l;
    private BitmapFont field_p;
    private int field_k;

    final void layoutWrappedText(byte param0, String param1, BitmapFont param2, int param3, int param4, int param5, int param6, int param7) {
        TextLineMetrics stackIn_36_0;
        TextLineMetrics stackIn_36_1;
        int stackIn_36_2;
        int stackIn_36_3;
        TextLineMetrics stackIn_37_0 = null;
        TextLineMetrics stackIn_37_1 = null;
        int stackIn_37_4 = 0;
        TextLineMetrics stackIn_41_0 = null;
        int stackIn_42_1 = 0;
        RuntimeException stackIn_47_0 = null;
        StringBuilder stackIn_47_1 = null;
        String stackIn_48_2 = null;
        StringBuilder stackIn_50_1 = null;
        String stackIn_51_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var13 = null;
        TextLineMetrics var14 = null;
        int var15 = 0;
        String[] var16 = null;
        String[] var17 = null;
        int var12Lifetime1;
        var15 = CrazyCrystals.field_B;
        try {
          if (0 == param7) {
            param7 = param2.field_y;
          }
          if (param1 == null) {
            this.field_h = null;
            return;
          }
          if (param2 == this.field_p &&
            !this.field_m &&
            param6 == this.field_k &&
            this.field_j == param3 &&
            param7 == this.field_l &&
            this.field_i == param4 &&
            param5 == this.field_o &&
            this.field_n != null &&
            this.field_n.equals(param1)) {
            return;
          }
          this.field_p = param2;
          this.field_i = param4;
          this.field_n = param1;
          this.field_j = param3;
          this.field_o = param5;
          this.field_k = param6;
          if (param0 != 28) {
            this.field_i = 24;
          }
          this.field_m = false;
          this.field_l = param7;
          var16 = new String[param2.lineCount(param1, param5) + 1];
          var17 = var16;
          var10 = Math.max(1, param2.wrapText(param1, new int[]{param5}, var17));
          if (this.field_j == 3 &&
            var10 == 1) {
            this.field_j = 1;
          }
          if (0 == this.field_j) {
            var11 = param2.field_o;
          } else {
            if (this.field_j == 1) {
              var11 = param2.field_o + (this.field_i - var10 * this.field_l >> 1);
            } else {
              if (2 == this.field_j) {
                var11 = this.field_i + (-param2.field_u - var10 * this.field_l);
              } else {
                var12 = (-(this.field_l * var10) + this.field_i) / (1 + var10);
                if (0 > var12) {
                  var12 = 0;
                }
                var11 = var12 + param2.field_o;
                this.field_l = this.field_l + var12;
              }
            }
          }
          this.field_h = new TextLineMetrics[var10];
          for (var12Lifetime1 = 0; var12Lifetime1 < var10; var12Lifetime1++) {
            var13 = var16[var12Lifetime1];
            stackIn_36_0 = null;
            stackIn_36_1 = null;
            stackIn_36_2 = -param2.field_o + var11;
            stackIn_36_3 = var11 + param2.field_u;
            if (var13 != null) {
              stackIn_37_0 = null;
              stackIn_37_1 = null;
              stackIn_37_4 = var13.length();
            } else {
              stackIn_37_0 = null;
              stackIn_37_1 = null;
              stackIn_37_4 = 0;
            }
            var14 = new TextLineMetrics(stackIn_36_2, stackIn_36_3, stackIn_37_4);
            var14.field_e[0] = 0;
            if (var13 != null) {
              var14.field_e[var13.length()] = param2.stringWidth(var13);
              stackIn_41_0 = var14;
              if (param6 == 3) {
                stackIn_42_1 = this.computeJustificationStep((byte) 79, param5, var13, param2.stringWidth(var13));
              } else {
                stackIn_42_1 = 0;
              }
              ResultScene.layoutJustifiedTextOffsets(stackIn_41_0, stackIn_42_1, var13, (byte) -95, param2);
            }
            this.field_h[var12Lifetime1] = var14;
            var11 = var11 + param7;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_47_0 = var9;
          stackIn_47_1 = new StringBuilder().append("po.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_48_2 = "null";
          } else {
            stackIn_48_2 = "{...}";
          }
          stackIn_50_1 = ((StringBuilder) (Object) stackIn_47_1).append(stackIn_48_2).append(',');
          if (param2 == null) {
            stackIn_51_2 = "null";
          } else {
            stackIn_51_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_47_0), ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final void layoutSingleLineCentered(String param0, BitmapFont param1, int param2, int param3, boolean param4) {
        TextLineMetrics var8 = null;
        int var7 = 0;
        if (param0 == null) {
          this.field_h = null;
          return;
        }
        if (this.field_p == param1 && this.field_m && this.field_k == 1 && this.field_n != null &&
          this.field_n.equals(param0)) {
          return;
        }
        try {
          this.field_k = 1;
          this.field_m = true;
          this.field_p = param1;
          var8 = this.initializeSingleLineMetrics(param1, param0, param3, (byte) 13);
          var7 = param1.stringWidth(param0);
          if (param4) {
            this.field_m = true;
          }
          var8.field_e[0] = param2 - (var7 >> 1);
          var8.field_e[param0.length()] = param2 + (var7 >> 1);
          ResultScene.layoutJustifiedTextOffsets(var8, 0, param0, (byte) -95, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "po.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void layoutSingleLineRightAligned(byte param0, String param1, int param2, int param3, BitmapFont param4) {
        TextLineMetrics var9 = null;
        TextLineMetrics var10 = null;
        if (param1 == null) {
          this.field_h = null;
          return;
        }
        if (param4 == this.field_p && this.field_m && this.field_k == 2 && this.field_n != null &&
          this.field_n.equals(param1)) {
          return;
        }
        try {
          this.field_n = param1;
          this.field_k = 2;
          if (param0 < 95) {
            BitmapFont var7 = (BitmapFont) null;
            this.layoutSingleLineLeftAligned(-121, (String) null, 97, 102, (BitmapFont) null);
          }
          this.field_m = true;
          this.field_p = param4;
          var9 = this.initializeSingleLineMetrics(param4, param1, param3, (byte) 13);
          var10 = var9;
          var10.field_e[0] = -param4.stringWidth(param1) + param2;
          var10.field_e[param1.length()] = param2;
          ResultScene.layoutJustifiedTextOffsets(var10, 0, param1, (byte) -95, param4);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "po.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    private final TextLineMetrics initializeSingleLineMetrics(BitmapFont param0, String param1, int param2, byte param3) {
        TextLineMetrics var5 = null;
        RuntimeException var5_ref = null;
        BitmapFont var6 = null;
        TextLineMetrics var7 = null;
        TextLineMetrics stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7 = new TextLineMetrics(-param0.field_o + param2, param2 + param0.field_u, param1.length());
          var5 = var7;
          this.field_h = new TextLineMetrics[]{var7};
          if (param3 != 13) {
            var6 = (BitmapFont) null;
            this.layoutSingleLineRightAligned((byte) 12, (String) null, -102, 101, (BitmapFont) null);
          }
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_6_0 = var5_ref;
          stackIn_6_1 = new StringBuilder().append("po.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void layoutSingleLineLeftAligned(int param0, String param1, int param2, int param3, BitmapFont param4) {
        TextLineMetrics var7 = null;
        TextLineMetrics var8 = null;
        if (param1 == null) {
          this.field_h = null;
          return;
        }
        if (param4 == this.field_p &&
          this.field_m &&
          this.field_k == 0 &&
          this.field_n != null &&
          this.field_n.equals(param1)) {
          return;
        }
        try {
          this.field_m = true;
          this.field_n = param1;
          this.field_k = param2;
          this.field_p = param4;
          var7 = this.initializeSingleLineMetrics(param4, param1, param0, (byte) 13);
          var8 = var7;
          var7.field_e[0] = param3;
          var8.field_e[param1.length()] = param4.stringWidth(param1) + param3;
          ResultScene.layoutJustifiedTextOffsets(var8, 0, param1, (byte) -95, param4);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "po.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    public RichTextLayout() {
    }

    static {
    }
}
