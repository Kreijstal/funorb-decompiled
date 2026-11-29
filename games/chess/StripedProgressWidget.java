/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    static SoftwareModelMesh field_H;
    static GameConnectionStage field_J;
    static int field_S;
    static PcmStreamMixer field_M;
    boolean field_W;
    private int field_G;
    private RgbSprite field_P;
    private int field_K;
    private int field_T;
    static int field_U;
    private RgbSprite field_N;
    private RgbSprite field_I;
    static String field_D;
    private int field_F;
    private int field_X;
    static int field_Q;
    int field_L;
    private RgbSprite[] field_O;
    private int field_V;
    static FullscreenFocusCanvas field_R;

    final static void setOptionalLoginText(byte param0, String param1) {
        try {
          AlphaWidgetContainer.field_N = param1;
          if (param0 >= -41) {
            field_U = 107;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "rm.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void refreshTextures(byte param0) {
        this.field_O = new RgbSprite[]{this.createStripeTexture(-72, this.field_K, this.field_F), this.createStripeTexture(-43, this.field_X, this.field_V)};
        int var2 = -46 / ((-5 - param0) / 54);
        this.field_P = this.createCapMask((byte) 8);
        this.field_N = this.field_P.copyMirroredHorizontally();
        this.field_I = new RgbSprite(this.field_C >> 1, this.field_C);
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, (16711422 & param5) >> 1, 8355711 & param6 >> 1);
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, (int) (char)param1, param2, param3, param4);
        this.refreshTextures((byte) 53);
    }

    private final void drawStripeTexture(int param0, RgbSprite param1, int param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var7 = 0;
        int var8 = 0;
        var8 = Chess.field_G;
        try {
          var5_int = param3 + this.field_y;
          LobbyContextMenu.pushAndIntersectClip(param0 + this.field_C, -this.field_P.field_w + var5_int, param0, 80, param3 + this.field_P.field_w);
          for (var6 = param3 - this.field_G; var5_int > var6; var6 = var6 + param1.field_w) {
            param1.draw(var6, param0);
          }
          HighscoreQuery.restoreRasterTargetFromStack(param2 + 28773);
          if (SoftwareRasterizer.field_i <= param3 + this.field_P.field_w) {
            LobbyTextIconWidget.pushSpriteRasterTarget((byte) -67, this.field_I);
            param1.draw(-this.field_G, 0);
            param1.draw(this.field_T * 2 - this.field_G, 0);
            this.field_N.drawMultiply(0, 0);
            HighscoreQuery.restoreRasterTargetFromStack(28773);
            this.field_I.draw(param3, param0);
          }
          if (-this.field_P.field_w + var5_int <= SoftwareRasterizer.field_j) {
            LobbyTextIconWidget.pushSpriteRasterTarget((byte) -67, this.field_I);
            for (var7 = this.field_G - this.field_P.field_w + this.field_y; var7 > this.field_T * 2; var7 = var7 - this.field_T * 2) {
            }
            param1.draw(-var7, 0);
            param1.draw(2 * this.field_T - var7, 0);
            this.field_P.drawMultiply(0, 0);
            HighscoreQuery.restoreRasterTargetFromStack(28773);
            this.field_I.draw(var5_int - this.field_P.field_w, param0);
          }
          if (param2 != 0) {
            field_D = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("rm.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (param1 != 0) {
          return;
        }
        if (param2 > -80) {
          return;
        }
        int var5 = this.field_u + param3;
        int var6 = this.field_r + param0;
        this.drawStripeTexture(var6, this.field_O[0], 0, var5);
        if (this.field_L < 65536) {
          LobbyContextMenu.pushAndIntersectClip(this.field_C + var6, this.field_y + var5, var6, 80, var5 + (this.field_y * this.field_L >> 16));
          this.drawStripeTexture(var6, this.field_O[1], 0, var5);
          HighscoreQuery.restoreRasterTargetFromStack(28773);
        }
    }

    public static void clearProgressAndDisplayResources(int param0) {
        field_D = null;
        field_J = null;
        field_H = null;
        field_M = null;
        field_R = null;
        if (param0 != 850101921) {
          String var2 = (String) null;
          StripedProgressWidget.setOptionalLoginText((byte) 93, (String) null);
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param1 >= -6) {
            return;
          }
          if (this.field_W) {
            this.field_G = this.field_G + 1;
            if (this.field_G > 2 * this.field_T) {
              this.field_G = this.field_G - 2 * this.field_T;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("rm.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    private final RgbSprite createCapMask(byte param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = Chess.field_G;
        if (param0 != 8) {
          StripedProgressWidget.clearProgressAndDisplayResources(-18);
        }
        int var2 = this.field_C >> 1;
        RgbSprite var3 = new RgbSprite(var2, this.field_C);
        LobbyTextIconWidget.pushSpriteRasterTarget((byte) -67, var3);
        for (var4 = 0; var4 < this.field_C; var4++) {
          for (var5 = 0; var5 < var2; var5++) {
            var6 = (double)var5 * (double)var5 / (double)((this.field_C - var4) * var4);
            var8 = 1;
            if (1.0 > var6) {
              var6 = Math.sqrt(1.0 - var6);
              var8 = 1.0 <= var6 ? 255 : (int)(var6 * 255.0);
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 16 | (var8 | var8 << 8));
          }
        }
        HighscoreQuery.restoreRasterTargetFromStack(param0 + 28765);
        return var3;
    }

    final static int writeCompressedChatText(PacketBuffer param0, String param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        byte[] var4 = null;
        CharSequence var5 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = param0.position;
          var5 = (CharSequence) ((Object) param1);
          var4 = QuickChatPhraseDefinition.encodeCp1252Bytes(var5, 0);
          param0.writeUnsignedSmart((byte) -127, var4.length);
          param0.position = param0.position + AccountAndMenuSupport.field_c.compress(true, var4.length, 0, var4, param0.data, param0.position);
          if (param2 != 16711422) {
            StripedProgressWidget.clearProgressAndDisplayResources(-114);
          }
          stackIn_3_0 = -var3_int + param0.position;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("rm.K(");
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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    private final RgbSprite createStripeTexture(int param0, int param1, int param2) {
        int var6 = 0;
        int var5;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        RgbSprite var14;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        var13 = Chess.field_G;
        var14 = new RgbSprite(this.field_T * 2, this.field_C);
        LobbyTextIconWidget.pushSpriteRasterTarget((byte) -67, var14);
        var5 = this.field_C >> 1;
        for (var6 = 0; this.field_C > var6; var6++) {
          var7 = (this.field_T * 2 - 1) * (var6 >> 1) % (this.field_T * 2);
          var8 = param2 & 16711935;
          var9 = param2 & 65280;
          var10 = var6 - var5;
          var11 = (int)(128.0 * (Math.sqrt((double)(-(var10 * var10) + var5 * var5)) / (double)var5)) + 128;
          if (var11 >= 256) {
            stackIn_7_0 = var9 | var8;
          } else {
            stackIn_7_0 = (16711680 & var9 * var11 | -16711936 & var11 * var8) >>> 8;
          }
          var12 = stackIn_7_0;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_T, var12);
          SoftwareRasterizer.drawHorizontalLine(-(this.field_T * 2) + var7, var6, this.field_T, var12);
          var8Lifetime1 = param1 & 16711935;
          var9Lifetime1 = param1 & 65280;
          if (var11 < 256) {
            stackIn_10_0 = (16711680 & var11 * var9Lifetime1 | -16711936 & var11 * var8Lifetime1) >>> 8;
          } else {
            stackIn_10_0 = var9Lifetime1 | var8Lifetime1;
          }
          var12Lifetime1 = stackIn_10_0;
          SoftwareRasterizer.drawHorizontalLine(var7 + this.field_T, var6, this.field_T, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_T, var6, this.field_T, var12Lifetime1);
        }
        if (param0 > -14) {
          field_Q = -78;
        }
        HighscoreQuery.restoreRasterTargetFromStack(28773);
        return var14;
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_K = param2;
        this.field_X = (16711422 & param2) >> 1;
        this.field_F = param0;
        this.field_V = (16711422 & param0) >> 1;
        if (param1 != 15016) {
          this.setColours(-91, -5, 76);
        }
        this.refreshTextures((byte) -73);
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_F = param5;
        this.field_V = param7;
        this.field_X = param8;
        this.field_K = param6;
        this.field_T = param4;
        this.setBounds(param1, 34, param3, param2, param0);
    }

    static {
        field_D = "Please enter your age in years";
        field_J = new GameConnectionStage();
    }
}
