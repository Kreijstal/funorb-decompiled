/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    boolean field_E;
    private int field_z;
    private RgbSprite[] field_C;
    private int field_A;
    private RgbSprite field_F;
    private int field_y;
    private RgbSprite field_I;
    private int field_K;
    int field_G;
    private int field_B;
    private RgbSprite field_D;
    private int field_L;

    final static int getRankPressureLimit(byte param0) {
        if (param0 <= 53) {
          return -71;
        }
        return 4 + AccountNameAvailabilityValidator.field_s << 4;
    }

    final void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param2 != 0) {
            this.field_C = (RgbSprite[]) null;
          }
          if (this.field_E) {
            this.field_z = this.field_z + 1;
            if (this.field_z > 2 * this.field_y) {
              this.field_z = this.field_z - this.field_y * 2;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ba.W(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void refreshTextures(int param0) {
        if (param0 != 4008) {
          this.field_A = -88;
        }
        this.field_C = new RgbSprite[]{this.createStripeTexture((byte) -38, this.field_K, this.field_L), this.createStripeTexture((byte) -38, this.field_A, this.field_B)};
        this.field_D = this.createCapMask(-1);
        this.field_F = this.field_D.copyMirroredHorizontally();
        this.field_I = new RgbSprite(this.field_x >> 1, this.field_x);
    }

    private final RgbSprite createStripeTexture(byte param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = HostileSpawn.field_I ? 1 : 0;
        RgbSprite var14 = new RgbSprite(2 * this.field_y, this.field_x);
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        RasterAndKeyboardOperations.pushSpriteRaster(var14, param0 ^ 95);
        if (param0 != -38) {
          return (RgbSprite) null;
        }
        int var5 = this.field_x >> 1;
        for (var6 = 0; var6 < this.field_x; var6++) {
          var7 = (-1 + this.field_y * 2) * (var6 >> 1) % (this.field_y * 2);
          var8 = param1 & 16711935;
          var9 = 65280 & param1;
          var10 = var6 - var5;
          var11 = 128 + (int)(128.0 * (Math.sqrt((double)(var5 * var5 - var10 * var10)) / (double)var5));
          var12 = var11 >= 256 ? var8 | var9 : (-16711936 & var8 * var11 | var9 * var11 & 16711680) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_y, var12);
          var9Lifetime1 = param2 & 65280;
          var8Lifetime1 = param2 & 16711935;
          SoftwareRasterizer.drawHorizontalLine(var7 - 2 * this.field_y, var6, this.field_y, var12);
          var12Lifetime1 = 256 > var11 ? (-16711936 & var8Lifetime1 * var11 | var11 * var9Lifetime1 & 16711680) >>> 8 : var8Lifetime1 | var9Lifetime1;
          SoftwareRasterizer.drawHorizontalLine(var7 + this.field_y, var6, this.field_y, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_y, var6, this.field_y, var12Lifetime1);
        }
        RasterAndMixerState.popRasterState(false);
        return var14;
    }

    final static void showAccountConnectionResult(byte param0) {
        int var1 = 0;
        int var2 = HostileSpawn.field_I ? 1 : 0;
        GameAppletShell.field_g = null;
        RasterAndMixerState.field_e = false;
        if (param0 >= -49) {
          StripedProgressWidget.getRankPressureLimit((byte) 13);
        }
        if (MatchingFieldValidator.field_o) {
          AccountServiceResult.field_d.showConnectionFailure(-108);
        } else {
          var1 = LoginCredentials.field_a;
          if (0 < var1) {
            if (1 != var1) {
              GameAppletShell.field_g = AccountTextAndPasswordRules.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, 52, AccountRegistrationPanel.field_Q);
            } else {
              GameAppletShell.field_g = InvasionMissionScript.field_u;
            }
            GameAppletShell.field_g = AccountCreationResultPanel.joinTextFragments((byte) -21, new CharSequence[]{(CharSequence) ((Object) GameAppletShell.field_g), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) ShadedMeshRenderer.field_a)});
          }
          AccountServiceResult.field_d.closeDialog((byte) 64);
          StartupLogoAndProgressDisplay.showProgressOverlay((byte) -116);
        }
    }

    private final void drawStripeTexture(int param0, RgbSprite param1, int param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var7 = 0;
        int var8 = 0;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5_int = this.field_s + param2;
          TextInputField.pushAndIntersectClip(-this.field_D.field_z + var5_int, param0, this.field_x + param0, this.field_D.field_z + param2, true);
          for (var6 = -this.field_z + param2; var6 < var5_int; var6 = var6 + param1.field_z) {
            param1.draw(var6, param0);
          }
          if (param3 >= -117) {
            return;
          }
          RasterAndMixerState.popRasterState(false);
          if (this.field_D.field_z + param2 >= SoftwareRasterizer.field_b) {
            RasterAndKeyboardOperations.pushSpriteRaster(this.field_I, -110);
            param1.draw(-this.field_z, 0);
            param1.draw(-this.field_z + this.field_y * 2, 0);
            this.field_F.drawMultiply(0, 0);
            RasterAndMixerState.popRasterState(false);
            this.field_I.draw(param2, param0);
          }
          if (SoftwareRasterizer.field_l >= -this.field_D.field_z + var5_int) {
            RasterAndKeyboardOperations.pushSpriteRaster(this.field_I, -124);
            for (var7 = this.field_z - this.field_D.field_z + this.field_s; 2 * this.field_y < var7; var7 = var7 - this.field_y * 2) {
            }
            param1.draw(-var7, 0);
            param1.draw(this.field_y * 2 - var7, 0);
            this.field_D.drawMultiply(0, 0);
            RasterAndMixerState.popRasterState(false);
            this.field_I.draw(-this.field_D.field_z + var5_int, param0);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("ba.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, (param5 & 16711422) >> 1, (param6 & 16711422) >> 1);
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        RgbSprite discarded$0 = null;
        if (param3 != 0) {
          return;
        }
        int var5 = this.field_v + param1;
        int var6 = param0 + this.field_m;
        if (param2 < 42) {
          discarded$0 = this.createStripeTexture((byte) -98, -91, -62);
        }
        this.drawStripeTexture(var6, this.field_C[0], var5, -119);
        if (this.field_G < 65536) {
          TextInputField.pushAndIntersectClip(this.field_s + var5, var6, this.field_x + var6, var5 + (this.field_G * this.field_s >> 16), true);
          this.drawStripeTexture(var6, this.field_C[1], var5, -122);
          RasterAndMixerState.popRasterState(false);
        }
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_K = param0;
        this.field_L = param1;
        this.field_B = (param1 & 16711422) >> 1;
        if (param2 != -1) {
          return;
        }
        this.field_A = 8355711 & param0 >> 1;
        this.refreshTextures(4008);
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2 ^ param2, param3, param4);
        this.refreshTextures(param2 ^ 4008);
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_B = param8;
        this.field_y = param4;
        this.field_A = param7;
        this.field_L = param6;
        this.field_K = param5;
        this.setBounds(param2, param1, 0, param0, param3);
    }

    private final RgbSprite createCapMask(int param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = HostileSpawn.field_I ? 1 : 0;
        int var2 = this.field_x >> 1;
        if (param0 != -1) {
          this.field_A = -87;
        }
        RgbSprite var3 = new RgbSprite(var2, this.field_x);
        RasterAndKeyboardOperations.pushSpriteRaster(var3, -110);
        for (var4 = 0; var4 < this.field_x; var4++) {
          for (var5 = 0; var2 > var5; var5++) {
            var6 = (double)var5 * (double)var5 / (double)(var4 * (-var4 + this.field_x));
            var8 = 1;
            if (var6 < 1.0) {
              var6 = Math.sqrt(1.0 - var6);
              var8 = !(var6 >= 1.0) ? (int)(255.0 * var6) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 8 | var8 | var8 << 16);
          }
        }
        RasterAndMixerState.popRasterState(false);
        return var3;
    }

    static {
    }
}
