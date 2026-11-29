/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    private RgbSprite field_G;
    private int field_A;
    static String field_C;
    private int field_y;
    static int[] field_B;
    private int field_K;
    private RgbSprite[] field_E;
    private int field_H;
    int field_J;
    private RgbSprite field_F;
    boolean field_z;
    private RgbSprite field_L;
    private int field_x;
    private int field_D;

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, param5 >> 1 & 8355711, (16711422 & param6) >> 1);
    }

    private final void drawStripeTexture(int param0, int param1, int param2, RgbSprite param3) {
        RgbSprite discarded$0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = OrbDefence.field_D ? 1 : 0;
        try {
          var5_int = this.field_m + param2;
          ConnectionDialogSupport.pushRasterClipAndIntersect(-this.field_L.field_o + var5_int, param2 + this.field_L.field_o, this.field_r + param1, param1, 734);
          var6 = param2 - this.field_A;
          if (param0 <= 100) {
            discarded$0 = this.createCapMask(114);
          }
          while (var6 < var5_int) {
            param3.draw(var6, param1);
            var6 = var6 + param3.field_o;
          }
          ValidatedTextField.popRasterState((byte) -105);
          if (this.field_L.field_o + param2 >= SoftwareRasterizer.field_i) {
            CanvasRenderingSupport.bindSpriteRasterBuffer(-128, this.field_G);
            param3.draw(-this.field_A, 0);
            param3.draw(-this.field_A + 2 * this.field_D, 0);
            this.field_F.drawMultiply(0, 0);
            ValidatedTextField.popRasterState((byte) -105);
            this.field_G.draw(param2, param1);
          }
          if (SoftwareRasterizer.field_e >= -this.field_L.field_o + var5_int) {
            CanvasRenderingSupport.bindSpriteRasterBuffer(-127, this.field_G);
            for (var7 = this.field_A + this.field_m - this.field_L.field_o; this.field_D * 2 < var7; var7 = var7 - 2 * this.field_D) {
            }
            param3.draw(-var7, 0);
            param3.draw(-var7 + 2 * this.field_D, 0);
            this.field_L.drawMultiply(0, 0);
            ValidatedTextField.popRasterState((byte) -105);
            this.field_G.draw(var5_int - this.field_L.field_o, param1);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("dg.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 113) {
          StripedProgressWidget.clearStaticReferences((byte) -26);
        }
        field_C = null;
        field_B = null;
    }

    private final RgbSprite createCapMask(int param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = OrbDefence.field_D ? 1 : 0;
        int var2 = this.field_r >> 1;
        RgbSprite var3 = new RgbSprite(var2, this.field_r);
        if (param0 < 33) {
          return (RgbSprite) null;
        }
        CanvasRenderingSupport.bindSpriteRasterBuffer(-125, var3);
        for (var4 = 0; var4 < this.field_r; var4++) {
          for (var5 = 0; var5 < var2; var5++) {
            var6 = (double)var5 * (double)var5 / (double)(var4 * (-var4 + this.field_r));
            var8 = 1;
            if (1.0 > var6) {
              var6 = Math.sqrt(-var6 + 1.0);
              var8 = !(var6 >= 1.0) ? (int)(255.0 * var6) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 8 | var8 | var8 << 16);
          }
        }
        ValidatedTextField.popRasterState((byte) -105);
        return var3;
    }

    private final RgbSprite createStripeTexture(int param0, byte param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = OrbDefence.field_D ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        if (param1 != -45) {
          this.field_J = 82;
        }
        RgbSprite var14 = new RgbSprite(2 * this.field_D, this.field_r);
        CanvasRenderingSupport.bindSpriteRasterBuffer(-127, var14);
        int var5 = this.field_r >> 1;
        for (var6 = 0; var6 < this.field_r; var6++) {
          var7 = (var6 >> 1) * (2 * this.field_D - 1) % (this.field_D * 2);
          var8 = 16711935 & param0;
          var9 = param0 & 65280;
          var10 = var6 - var5;
          var11 = (int)(128.0 * (Math.sqrt((double)(-(var10 * var10) + var5 * var5)) / (double)var5)) + 128;
          var12 = var11 >= 256 ? var9 | var8 : (16711680 & var9 * var11 | -16711936 & var8 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_D, var12);
          SoftwareRasterizer.drawHorizontalLine(-(this.field_D * 2) + var7, var6, this.field_D, var12);
          var8Lifetime1 = 16711935 & param2;
          var9Lifetime1 = 65280 & param2;
          var12Lifetime1 = 256 > var11 ? (16711680 & var9Lifetime1 * var11 | -16711936 & var11 * var8Lifetime1) >>> 8 : var9Lifetime1 | var8Lifetime1;
          SoftwareRasterizer.drawHorizontalLine(this.field_D + var7, var6, this.field_D, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_D, var6, this.field_D, var12Lifetime1);
        }
        ValidatedTextField.popRasterState((byte) -105);
        return var14;
    }

    final void setBounds(int param0, int param1, int param2, byte param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshTextures(false);
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_y = param1;
        this.field_H = param2 >> 1 & 8355711;
        this.field_x = param2;
        this.field_K = (param1 & param0) >> 1;
        this.refreshTextures(false);
    }

    private final void refreshTextures(boolean param0) {
        this.field_E = new RgbSprite[]{this.createStripeTexture(this.field_y, (byte) -45, this.field_x), this.createStripeTexture(this.field_K, (byte) -45, this.field_H)};
        this.field_L = this.createCapMask(90);
        if (param0) {
          this.field_y = -26;
        }
        this.field_F = this.field_L.copyMirroredHorizontally();
        this.field_G = new RgbSprite(this.field_r >> 1, this.field_r);
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (0 != param1) {
          return;
        }
        int var5 = this.field_s + param3;
        int var6 = param0 + this.field_n;
        this.drawStripeTexture(121, var6, var5, this.field_E[0]);
        if (param2 != 1048575) {
          return;
        }
        if (this.field_J < 65536) {
          ConnectionDialogSupport.pushRasterClipAndIntersect(var5 + this.field_m, (this.field_m * this.field_J >> 16) + var5, var6 + this.field_r, var6, 734);
          this.drawStripeTexture(111, var6, var5, this.field_E[1]);
          ValidatedTextField.popRasterState((byte) -105);
        }
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_z) {
            this.field_A = this.field_A + 1;
            if (this.field_A > this.field_D * 2) {
              this.field_A = this.field_A - 2 * this.field_D;
            }
          }
          if (param0 != -77) {
            this.field_z = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("dg.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_H = param8;
        this.field_K = param7;
        this.field_x = param6;
        this.field_y = param5;
        this.field_D = param4;
        this.setBounds(param0, param1, param3, (byte) -90, param2);
    }

    static {
        field_C = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_B = new int[8192];
    }
}
