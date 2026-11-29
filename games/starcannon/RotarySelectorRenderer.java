/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RotarySelectorRenderer implements WidgetRenderer {
    private int field_e;
    static int field_l;
    private int field_d;
    private BitmapFont field_k;
    private int field_m;
    static String field_i;
    static int[] field_a;
    private int field_c;
    static boolean field_h;
    private int field_j;
    static TrackerMusicPlayer field_f;
    private int field_g;
    private int field_b;

    final static void exitFullscreenFrame(java.awt.Frame param0, byte param1, PlatformTaskDispatcher param2) {
        PlatformTask var3 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          while (true) {
            var3 = param2.requestFullscreenExit(param0, param1 + 12297);
            while (var3.status == 0) {
              DebouncedFieldValidator.sleepMillis(-121, 10L);
            }
            if (var3.status != 1) {
              DebouncedFieldValidator.sleepMillis(param1 - 51, 100L);
              continue;
            }
            break;
          }
          param0.setVisible(false);
          param0.dispose();
          if (param1 == -47) {
            return;
          }
          RotarySelectorRenderer.clearStaticReferences((byte) -82);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("eg.D(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static DelayedPcmStream createDelayedPcmStream(int param0, int param1, PcmStream param2) {
        RuntimeException var3 = null;
        DelayedPcmStream stackIn_2_0 = null;
        DelayedPcmStream stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 29723) {
            stackIn_4_0 = new DelayedPcmStream(param2, param1 * AudioOutput.field_n / 1000);
            return stackIn_4_0;
          }
          stackIn_2_0 = (DelayedPcmStream) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("eg.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final void paintWidget(int param0, boolean param1, int param2, int param3, UiWidget param4) {
        RadialSelectorWidget var15 = null;
        int var7 = 0;
        int var8 = 0;
        int var14 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          var15 = param4 instanceof RadialSelectorWidget ? (RadialSelectorWidget) (param4) : null;
          SoftwareRasterizer.fillRectangle(param0 + param4.field_s, param4.field_j + param3, param4.field_i, param4.field_f, this.field_b);
          if (var15 != null) {
          }
          var7 = var15.field_K + (param4.field_s + param0);
          var8 = var15.field_G + param4.field_j + param3;
          SoftwareRasterizer.fillCircle(var7, var8, var15.field_I, this.field_g);
          if (var15.field_E != -1) {
            var9 = (double)var15.field_E * 3.141592653589793 * 2.0 / (double)var15.field_B;
            var11 = (int)(-Math.sin(var9) * (double)var15.field_I);
            var12 = (int)(Math.cos(var9) * (double)var15.field_I);
            SoftwareRasterizer.fillCircle(var7 + var11, var8 + var12, 1, this.field_j);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = (double)var15.field_F * 3.141592653589793 * 2.0 / (double)var15.field_B;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var15.field_I);
          int var13 = -54 / ((param2 - 2) / 54);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var15.field_I);
          SoftwareRasterizer.drawLine(var7, var8, var11Lifetime1 + var7, var12Lifetime1 + var8, 1);
          if (this.field_k != null) {
            var14 = var15.field_I + var15.field_K + this.field_d;
            this.field_k.drawParagraph(param4.field_k, var14 + param4.field_s + param0, this.field_e + param4.field_j + param3, -this.field_d + (-var14 + param4.field_i), param4.field_f - (this.field_d << 1), this.field_c, this.field_m, 1, 1, 0);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "eg.L(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setMenuTextLayoutMetrics(int param0, int param1, byte param2, int param3) {
        if (param2 < -47) {
          AccountServiceResult.field_b = param1;
          BufferedSocket.field_m = param3;
          ClientExceptionSupport.field_a = param0;
          return;
        }
        RotarySelectorRenderer.releaseSpriteDecoderMetadata((byte) 99);
        AccountServiceResult.field_b = param1;
        BufferedSocket.field_m = param3;
        ClientExceptionSupport.field_a = param0;
    }

    final static void releaseSpriteDecoderMetadata(byte param0) {
        if (param0 >= -20) {
          return;
        }
        IsaacRandom.field_c = null;
        TextLineMetrics.field_h = null;
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        if (param0 > -11) {
          return;
        }
        field_i = null;
        field_a = null;
    }

    RotarySelectorRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_k = param0;
          this.field_m = param4;
          this.field_j = param6;
          this.field_d = param1;
          this.field_e = param2;
          this.field_g = param5;
          this.field_c = param3;
          this.field_b = param7;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "eg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_h = false;
        field_i = "Level 1<br>Defeat the Paragulan fleet<br>attacking our solar system";
    }
}
