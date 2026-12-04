/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TickScalePainter implements WidgetRenderer {
    private int field_d;
    private BitmapFont field_g;
    private int field_b;
    private int field_f;
    private int field_a;
    private int field_e;
    private int field_c;

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        UiWidget stackIn_4_0 = null;
        String stackIn_16_2 = null;
        int var11 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (!(param3 instanceof TickScaleInputWidget)) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = (UiWidget) (param3);
          }
          TickScaleInputWidget var12 = (TickScaleInputWidget) (stackIn_4_0);
          SoftwareRasterizer.fillRectangle(param2 + param3.field_p, param3.field_h + param4, param3.field_q, param3.field_n, this.field_f);
          if (var12 == null) {
          }
          int var7 = -(var12.field_B * 2) + param3.field_q;
          if (param1 != -7592) {
            return;
          }
          int var8 = var12.field_B + param2 + param3.field_p;
          int var9 = var12.field_x + param3.field_h + param4;
          SoftwareRasterizer.drawLine(var8, var9, var8 + var7, var9, this.field_b);
          for (int var10 = -1 + var12.getTickCount(true); var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var7 * var12.getTickValue(false, var10) / var12.getScaleMaximum(param1 ^ 7589) + var8, var9, this.field_c, this.field_d);
          }
          if (null != this.field_g) {
            this.field_g.drawCenteredText(var12.field_f, var7 / 2 + var8, var12.field_x + var9 + this.field_g.lineAdvance, this.field_e, this.field_a);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_15_0 = var6;
          StringBuilder stackIn_15_1 = new StringBuilder().append("us.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void initializeSoftwareHslPalette(int param0) {
        int var23 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (null != ClientWidgetTheme.field_h) {
            return;
          }
          ClientWidgetTheme.field_h = new int[65536];
          double var1_double = -0.015 + 0.03 * Math.random() + 0.7;
          if (param0 != 2069944240) {
            TickScalePainter.initializeSoftwareHslPalette(-104);
          }
          int var3 = 0;
          for (int var4 = 0; var4 < 512; var4++) {
            float var5 = 360.0f * ((float)(var4 >> 3) / 64.0f + 0.0078125f);
            float var6 = (float)(7 & var4) / 8.0f + 0.0625f;
            for (int var7 = 0; var7 < 128; var7++) {
              float var8 = (float)var7 / 128.0f;
              float var9 = 0.0f;
              float var10 = 0.0f;
              float var11 = 0.0f;
              float var12 = var5 / 60.0f;
              int var13 = (int)var12;
              int var14 = var13 % 6;
              float var15 = var12 - (float)var13;
              float var16 = (1.0f - var6) * var8;
              float var17 = (-(var6 * var15) + 1.0f) * var8;
              float var18 = (-(var6 * (1.0f - var15)) + 1.0f) * var8;
              if (0 == var14) {
                var10 = var18;
                var11 = var16;
                var9 = var8;
              } else if (var14 == 1) {
                var9 = var17;
                var10 = var8;
                var11 = var16;
              } else if (var14 == 2) {
                var11 = var18;
                var10 = var8;
                var9 = var16;
              } else if (var14 == 3) {
                var10 = var17;
                var11 = var8;
                var9 = var16;
              } else if (4 == var14) {
                var10 = var16;
                var11 = var8;
                var9 = var18;
              } else if (5 == var14) {
                var11 = var17;
                var9 = var8;
                var10 = var16;
              }
              var9 = (float)Math.pow((double)var9, var1_double);
              var10 = (float)Math.pow((double)var10, var1_double);
              var11 = (float)Math.pow((double)var11, var1_double);
              int var19 = (int)(var9 * 256.0f);
              int var20 = (int)(var10 * 256.0f);
              int var21 = (int)(var11 * 256.0f);
              int var22 = var21 + (var19 << 16) + (-16777216 + (var20 << 8));
              int incrementValue$0 = var3;
              var3++;
              ClientWidgetTheme.field_h[incrementValue$0] = var22;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "us.A(" + param0 + ')');
        }
    }

    TickScalePainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_d = param6;
          this.field_c = param5;
          this.field_a = param2;
          this.field_f = param4;
          this.field_b = param3;
          this.field_e = param1;
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "us.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
    }
}
