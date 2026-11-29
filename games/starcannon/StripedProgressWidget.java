/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    private Sprite field_H;
    static boolean field_E;
    private Sprite field_J;
    static String field_z;
    static ProgressMessageDialog field_G;
    private int field_w;
    private int field_C;
    private int field_I;
    boolean field_D;
    private Sprite[] field_y;
    private int field_B;
    static String[] field_A;
    private Sprite field_v;
    private int field_u;
    static String field_t;
    int field_x;
    private int field_F;

    final static void appendRankingWorkspaceRow(int param0, int param1, int param2, int param3, int param4, int param5) {
        RankedRowsAndReconnectState.field_c[DelayedPcmStream.field_p] = param1;
        DisplayMode.field_c[DelayedPcmStream.field_p] = DelayedPcmStream.field_p;
        AwtRasterBuffer.field_f[DelayedPcmStream.field_p] = param2;
        if (param2 > MusicTrackData.field_s) {
          EmailFormatValidator.field_j = param2;
        }
        if (param2 < FullscreenAndMenuSpriteState.field_b) {
          CachedArchiveSource.field_u = param2;
        }
        WhirlpoolHasher.field_b[DelayedPcmStream.field_p] = param4;
        MouseWheelSource.field_f[DelayedPcmStream.field_p] = param0;
        RichTextWidget.field_G[DelayedPcmStream.field_p] = param3;
        int var6 = 27 % ((-39 - param5) / 50);
        int var7 = param3 + (param4 + param0);
        int var8 = var7 != 0 ? param4 * 1000 / var7 : 0;
        IndexedSpriteLoadingAndMenuGraphics.field_b[DelayedPcmStream.field_p] = var8;
        if (!(var8 >= CachedArchiveSource.field_u)) {
          CachedArchiveSource.field_u = var8;
        }
        if (EmailFormatValidator.field_j < var8) {
          EmailFormatValidator.field_j = var8;
        }
        DelayedPcmStream.field_p = DelayedPcmStream.field_p + 1;
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        if (param0 != 0) {
          return;
        }
        if (param2 != 49) {
          return;
        }
        int var5 = this.field_s + param1;
        int var6 = param3 + this.field_j;
        this.drawStripeTexture(this.field_y[0], var5, var6, -22917);
        if (this.field_x < 65536) {
          AlternateUsernameLoginCredentials.pushRasterClip(true, this.field_f + var6, (this.field_x * this.field_i >> 16) + var5, var6, var5 + this.field_i);
          this.drawStripeTexture(this.field_y[1], var5, var6, -22917);
          AchievementUnlockNotice.popRasterTarget(-127);
        }
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_B = param0;
        this.field_F = param2;
        this.field_w = (param2 & 16711422) >> 1;
        this.field_u = 8355711 & param0 >> 1;
        this.refreshTextures((byte) 34);
        if (param1 != 2) {
          this.field_y = (Sprite[]) null;
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1851621384) {
          return;
        }
        field_A = null;
        field_G = null;
        field_z = null;
        field_t = null;
    }

    private final Sprite createStripeTexture(int param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        Sprite var13 = new Sprite(2 * this.field_C, this.field_f);
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(var13, 26095);
        int var5 = this.field_f >> 1;
        for (var6 = param0; var6 < this.field_f; var6++) {
          var7 = (var6 >> 1) * (this.field_C * 2 - 1) % (2 * this.field_C);
          var8 = param2 & 16711935;
          var9 = 65280 & param2;
          var10 = var6 - var5;
          var11 = 128 + (int)(Math.sqrt((double)(var5 * var5 - var10 * var10)) / (double)var5 * 128.0);
          var12 = var11 >= 256 ? var9 | var8 : (var11 * var8 & -16711936 | 16711680 & var9 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_C, var12);
          SoftwareRasterizer.drawHorizontalLine(var7 - 2 * this.field_C, var6, this.field_C, var12);
          var8Lifetime1 = 16711935 & param1;
          var9Lifetime1 = 65280 & param1;
          var12Lifetime1 = var11 >= 256 ? var8Lifetime1 | var9Lifetime1 : (var8Lifetime1 * var11 & -16711936 | 16711680 & var11 * var9Lifetime1) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7 + this.field_C, var6, this.field_C, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(-this.field_C + var7, var6, this.field_C, var12Lifetime1);
        }
        AchievementUnlockNotice.popRasterTarget(-68);
        return var13;
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, (16711422 & param5) >> 1, 8355711 & param6 >> 1);
    }

    private final void refreshTextures(byte param0) {
        this.field_y = new Sprite[]{this.createStripeTexture(0, this.field_F, this.field_B), this.createStripeTexture(param0 ^ 34, this.field_w, this.field_u)};
        this.field_v = this.createCapMask(true);
        if (param0 != 34) {
          this.field_x = -4;
        }
        this.field_J = this.field_v.copyMirroredHorizontally();
        this.field_H = new Sprite(this.field_f >> 1, this.field_f);
    }

    private final Sprite createCapMask(boolean param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var2 = this.field_f >> 1;
        Sprite var3 = new Sprite(var2, this.field_f);
        ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(var3, 26095);
        if (!param0) {
          return (Sprite) null;
        }
        for (var4 = 0; var4 < this.field_f; var4++) {
          for (var5 = 0; var2 > var5; var5++) {
            var6 = (double)var5 * (double)var5 / (double)((this.field_f - var4) * var4);
            var8 = 1;
            if (var6 < 1.0) {
              var6 = Math.sqrt(-var6 + 1.0);
              var8 = !(var6 >= 1.0) ? (int)(255.0 * var6) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 8 | var8 | var8 << 16);
          }
        }
        AchievementUnlockNotice.popRasterTarget(-117);
        return var3;
    }

    final void setBounds(int param0, int param1, byte param2, int param3, int param4) {
        super.setBounds(param0, param1, (byte) 124, param3, param4);
        this.refreshTextures((byte) 34);
        if (param2 <= 115) {
          this.field_w = 40;
        }
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_F = param6;
        this.field_w = param8;
        this.field_u = param7;
        this.field_B = param5;
        this.field_C = param4;
        this.setBounds(param0, param2, (byte) 118, param3, param1);
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_D) {
            this.field_I = this.field_I + 1;
            if (2 * this.field_C < this.field_I) {
              this.field_I = this.field_I - this.field_C * 2;
            }
          }
          if (param0 <= 27) {
            StripedProgressWidget.appendRankingWorkspaceRow(-88, -96, -61, 15, 61, 62);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("fa.U(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawStripeTexture(Sprite param0, int param1, int param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var7 = 0;
        int var8 = 0;
        var8 = StarCannon.field_A;
        try {
          var5_int = this.field_i + param1;
          AlternateUsernameLoginCredentials.pushRasterClip(true, this.field_f + param2, this.field_v.field_u + param1, param2, var5_int - this.field_v.field_u);
          for (var6 = -this.field_I + param1; var6 < var5_int; var6 = var6 + param0.field_u) {
            param0.draw(var6, param2);
          }
          if (param3 != -22917) {
            this.field_x = 78;
          }
          AchievementUnlockNotice.popRasterTarget(param3 + 22830);
          if (param1 + this.field_v.field_u >= SoftwareRasterizer.field_l) {
            ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(this.field_H, 26095);
            param0.draw(-this.field_I, 0);
            param0.draw(-this.field_I + this.field_C * 2, 0);
            this.field_J.drawMultiply(0, 0);
            AchievementUnlockNotice.popRasterTarget(-103);
            this.field_H.draw(param1, param2);
          }
          if (var5_int - this.field_v.field_u <= SoftwareRasterizer.field_g) {
            ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(this.field_H, 26095);
            for (var7 = this.field_i + (-this.field_v.field_u + this.field_I); 2 * this.field_C < var7; var7 = var7 - 2 * this.field_C) {
            }
            param0.draw(-var7, 0);
            param0.draw(this.field_C * 2 - var7, 0);
            this.field_v.drawMultiply(0, 0);
            AchievementUnlockNotice.popRasterTarget(-72);
            this.field_H.draw(var5_int - this.field_v.field_u, param2);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("fa.D(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static int pollLoginUiAction(int param0, boolean param1, int param2, byte param3) {
        if (param3 < 106) {
          field_G = (ProgressMessageDialog) null;
        }
        return ImageProducerRasterBuffer.pollAccountDialogInputResult((byte) -78);
    }

    static {
        field_z = "Unpacking sound effects";
        field_A = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_t = "This password contains your Player Name, and would be easy to guess";
    }
}
