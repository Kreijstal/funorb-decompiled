/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    private Sprite field_N;
    private Sprite field_H;
    static int field_E;
    static Sprite[] field_A;
    int field_M;
    private int field_y;
    private int field_L;
    static String field_K;
    static IndexedSprite field_F;
    private int field_J;
    private int field_O;
    private int field_C;
    boolean field_P;
    private int field_G;
    private Sprite field_z;
    static int field_I;
    private Sprite[] field_D;

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, (16711422 & param5) >> 1, (16711422 & param6) >> 1);
    }

    private final void drawStripeTexture(int param0, int param1, int param2, Sprite param3) {
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = BachelorFridge.field_y;
        try {
          var5_int = param1 + this.width;
          DirectionalCreatureParticleTrail.pushAndIntersectRasterClip(-this.field_N.field_q + var5_int, (byte) -99, param0, param1 + this.field_N.field_q, this.height + param0);
          var6 = param1 - this.field_C;
          if (param2 != 2) {
            StripedProgressWidget.selectProgressTier(12, 87, 19);
          }
          while (var6 < var5_int) {
            param3.draw(var6, param0);
            var6 = var6 + param3.field_q;
          }
          StartupArchiveState.restoreRasterState(74);
          if (param1 + this.field_N.field_q >= SoftwareRasterizer.field_f) {
            ScoringTileFlash.pushSpriteRasterTarget(0, this.field_H);
            param3.draw(-this.field_C, 0);
            param3.draw(-this.field_C + this.field_J * 2, 0);
            this.field_z.drawMultiply(0, 0);
            StartupArchiveState.restoreRasterState(121);
            this.field_H.draw(param1, param0);
          }
          if (SoftwareRasterizer.field_h >= var5_int - this.field_N.field_q) {
            ScoringTileFlash.pushSpriteRasterTarget(0, this.field_H);
            for (var7 = -this.field_N.field_q + this.width + this.field_C; var7 > this.field_J * 2; var7 = var7 - this.field_J * 2) {
            }
            param3.draw(-var7, 0);
            param3.draw(this.field_J * 2 - var7, 0);
            this.field_N.drawMultiply(0, 0);
            StartupArchiveState.restoreRasterState(param2 + 107);
            this.field_H.draw(-this.field_N.field_q + var5_int, param0);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("de.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_G = 8355711 & param1 >> 1;
        this.field_L = 8355711 & param2 >> 1;
        this.field_O = param1;
        this.field_y = param2;
        this.refreshTextures(param0 ^ 1705304811);
        if (param0 != 1705304705) {
          StripedProgressWidget.selectProgressTier(49, -4, 45);
        }
    }

    public static void resetStaticState(int param0) {
        if (param0 != 1) {
          field_I = -48;
        }
        field_K = null;
        field_F = null;
        field_A = null;
    }

    final void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_P) {
            this.field_C = this.field_C + 1;
            if (2 * this.field_J < this.field_C) {
              this.field_C = this.field_C - 2 * this.field_J;
            }
          }
          if (param3 != 20) {
            StripedProgressWidget.selectProgressTier(13, 12, 21);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("de.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    private final Sprite createCapMask(int param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = BachelorFridge.field_y;
        if (param0 != 5) {
          return (Sprite) null;
        }
        int var2 = this.height >> 1;
        Sprite var3 = new Sprite(var2, this.height);
        ScoringTileFlash.pushSpriteRasterTarget(param0 - 5, var3);
        for (var4 = 0; this.height > var4; var4++) {
          for (var5 = 0; var2 > var5; var5++) {
            var6 = (double)var5 * (double)var5 / (double)(var4 * (this.height - var4));
            var8 = 1;
            if (1.0 > var6) {
              var6 = Math.sqrt(1.0 - var6);
              var8 = !(1.0 <= var6) ? (int)(var6 * 255.0) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 8 | var8 | var8 << 16);
          }
        }
        StartupArchiveState.restoreRasterState(param0 ^ 124);
        return var3;
    }

    private final Sprite createStripeTexture(int param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = BachelorFridge.field_y;
        Sprite var14 = new Sprite(2 * this.field_J, this.height);
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        ScoringTileFlash.pushSpriteRasterTarget(0, var14);
        int var5 = this.height >> 1;
        if (param2 > -13) {
          StripedProgressWidget.selectProgressTier(117, -107, -102);
        }
        for (var6 = 0; var6 < this.height; var6++) {
          var7 = (var6 >> 1) * (-1 + this.field_J * 2) % (2 * this.field_J);
          var8 = 16711935 & param1;
          var9 = param1 & 65280;
          var10 = -var5 + var6;
          var11 = (int)(128.0 * (Math.sqrt((double)(-(var10 * var10) + var5 * var5)) / (double)var5)) + 128;
          var12 = var11 < 256 ? (var8 * var11 & -16711936 | var9 * var11 & 16711680) >>> 8 : var9 | var8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_J, var12);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_J * 2, var6, this.field_J, var12);
          var8Lifetime1 = 16711935 & param0;
          var9Lifetime1 = 65280 & param0;
          var12Lifetime1 = var11 < 256 ? (-16711936 & var11 * var8Lifetime1 | 16711680 & var9Lifetime1 * var11) >>> 8 : var8Lifetime1 | var9Lifetime1;
          SoftwareRasterizer.drawHorizontalLine(this.field_J + var7, var6, this.field_J, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(-this.field_J + var7, var6, this.field_J, var12Lifetime1);
        }
        StartupArchiveState.restoreRasterState(108);
        return var14;
    }

    final void setBounds(int param0, int param1, byte param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshTextures(117);
    }

    private final void refreshTextures(int param0) {
        this.field_D = new Sprite[]{this.createStripeTexture(this.field_y, this.field_O, -47), this.createStripeTexture(this.field_L, this.field_G, -126)};
        this.field_N = this.createCapMask(5);
        if (param0 <= 92) {
          StripedProgressWidget.selectProgressTier(84, 78, 72);
        }
        this.field_z = this.field_N.copyFlippedHorizontal();
        this.field_H = new Sprite(this.height >> 1, this.height);
    }

    final void draw(byte param0, int param1, int param2, int param3) {
        if (param2 != 0) {
          return;
        }
        int var5 = param3 + this.x;
        int var6 = this.y + param1;
        int var7 = 102 % ((-20 - param0) / 54);
        this.drawStripeTexture(var6, var5, 2, this.field_D[0]);
        if (this.field_M < 65536) {
          DirectionalCreatureParticleTrail.pushAndIntersectRasterClip(var5 + this.width, (byte) 97, var6, var5 + (this.width * this.field_M >> 16), this.height + var6);
          this.drawStripeTexture(var6, var5, 2, this.field_D[1]);
          StartupArchiveState.restoreRasterState(70);
        }
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_L = param8;
        this.field_O = param5;
        this.field_J = param4;
        this.field_G = param7;
        this.field_y = param6;
        this.setBounds(param0, param3, (byte) 59, param2, param1);
    }

    final static int selectProgressTier(int param0, int param1, int param2) {
        if (param1 != -257) {
          field_A = (Sprite[]) null;
        }
        if (param2 < 2) {
          if (param0 >= 5) {
            return 1;
          }
          return 0;
        }
        return 2;
    }

    static {
        field_I = 555;
        field_K = "Friends";
    }
}
