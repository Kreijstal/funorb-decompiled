/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    static int[] field_E;
    static int[] field_H;
    boolean field_G;
    static String field_y;
    static PowerupType field_D;
    static String field_C;
    private int field_A;
    private ModalDialogHost field_F;
    static double field_z;
    static String field_B;

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + SpriteState.field_o >> 1, ArchiveIndex.field_h - param2 >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_A = 0;
          this.field_G = false;
          this.field_F = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        if (0 == this.field_A) {
          return;
        }
        if (256 <= this.field_A) {
          if (param0 == 0) {
            this.drawDialogBackground(this.field_s + param1, (byte) -122, param3 + this.field_j);
            super.drawWidget(param0, param1, (byte) 49, param3);
            return;
          }
          return;
        }
        if (ProxyAuthenticationRequiredException.field_c == null) {
          ProxyAuthenticationRequiredException.field_c = new Sprite(this.field_i, this.field_f);
          ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(ProxyAuthenticationRequiredException.field_c, 26095);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, (byte) 73, 0);
          super.drawWidget(param0, -param1 - this.field_s, param2, -this.field_j - param3);
          AchievementUnlockNotice.popRasterTarget(param2 ^ -15);
          ProxyAuthenticationRequiredException.field_c.drawWithOpacity(param1 + this.field_s, param3 + this.field_j, this.field_A);
          return;
        }
        if (ProxyAuthenticationRequiredException.field_c.field_u < this.field_i) {
          ProxyAuthenticationRequiredException.field_c = new Sprite(this.field_i, this.field_f);
          ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(ProxyAuthenticationRequiredException.field_c, 26095);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, (byte) 73, 0);
          super.drawWidget(param0, -param1 - this.field_s, param2, -this.field_j - param3);
          AchievementUnlockNotice.popRasterTarget(param2 ^ -15);
          ProxyAuthenticationRequiredException.field_c.drawWithOpacity(param1 + this.field_s, param3 + this.field_j, this.field_A);
          return;
        }
        if (ProxyAuthenticationRequiredException.field_c.field_v >= this.field_f) {
          ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(ProxyAuthenticationRequiredException.field_c, 26095);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, (byte) 73, 0);
          super.drawWidget(param0, -param1 - this.field_s, param2, -this.field_j - param3);
          AchievementUnlockNotice.popRasterTarget(param2 ^ -15);
          ProxyAuthenticationRequiredException.field_c.drawWithOpacity(param1 + this.field_s, param3 + this.field_j, this.field_A);
          return;
        }
        ProxyAuthenticationRequiredException.field_c = new Sprite(this.field_i, this.field_f);
        ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(ProxyAuthenticationRequiredException.field_c, 26095);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, (byte) 73, 0);
        super.drawWidget(param0, -param1 - this.field_s, param2, -this.field_j - param3);
        AchievementUnlockNotice.popRasterTarget(param2 ^ -15);
        ProxyAuthenticationRequiredException.field_c.drawWithOpacity(param1 + this.field_s, param3 + this.field_j, this.field_A);
    }

    final static void setTargetFrameRate(int param0, int param1) {
        GraphicsAndResumeMenuLabels.field_c = 1000000000L / (long)param1;
        if (param0 != 1) {
          ModalDialog.setTargetFrameRate(-81, -48);
        }
    }

    abstract void drawDialogBackground(int param0, byte param1, int param2);

    boolean snapDialogAnimation(int param0) {
        if (param0 >= -121) {
          byte[] var3 = (byte[]) null;
          ModalDialog.createBitmapFontFromDecodedGlyphs((byte[]) null, (byte) -3);
          this.field_A = this.getTargetAlpha(0);
          if (this.field_A != 0) {
            return false;
          }
          if (!this.field_G) {
            return true;
          }
          return false;
        }
        this.field_A = this.getTargetAlpha(0);
        if (this.field_A != 0) {
          return false;
        }
        if (!this.field_G) {
          return true;
        }
        return false;
    }

    final UiWidget getFocusedChild(int param0) {
        UiWidget var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_H = null;
        field_E = null;
        field_B = null;
        field_D = null;
        field_y = null;
        field_C = null;
        if (param0 != -37) {
          ModalDialog.clearDeclaredStaticReferences((byte) -24);
        }
    }

    final static void drawHalfBlendedFlatSpan(int param0, int param1, int param2, int param3, int[] param4) {
        int[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[] var9 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = StarCannon.field_A;
        try {
          while (true) {
            param0--;
            if (0 > param0) {
              if (param1 > 3) {
                return;
              }
              field_y = (String) null;
              return;
            }
            var9 = param4;
            var5 = var9;
            var6 = param2;
            var7 = param3;
            var9[var6] = StatefulWidgetTheme.bitwiseAnd(var9[var6] >> 1, 8355711) + var7;
            param2++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_8_0 = var5_ref;
          stackIn_8_1 = new StringBuilder().append("qd.TA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final int getTargetAlpha(int param0) {
        if (param0 == 0) {
          return !this.field_G ? 0 : this.field_F.getTopOpenDialog(0) == this ? 256 : 0;
        }
        return 107;
    }

    final void setCenteredSize(int param0, byte param1, int param2) {
        if (param1 == 57) {
          this.setBounds(SpriteState.field_o - param0 >> 1, param0, (byte) 120, param2, -param2 + ArchiveIndex.field_h >> 1);
          return;
        }
        this.field_A = -103;
        this.setBounds(SpriteState.field_o - param0 >> 1, param0, (byte) 120, param2, -param2 + ArchiveIndex.field_h >> 1);
    }

    boolean advanceDialogAnimation(byte param0) {
        boolean stackIn_8_0 = false;
        boolean stackIn_15_0 = false;
        boolean stackIn_24_0 = false;
        boolean stackIn_30_0 = false;
        boolean stackIn_39_0 = false;
        boolean stackIn_45_0 = false;
        boolean stackIn_53_0 = false;
        boolean stackIn_59_0 = false;
        int var2;
        int var3;
        var2 = this.getTargetAlpha(0);
        var3 = var2 - this.field_A;
        if (param0 != -124) {
          field_E = (int[]) null;
          if (var3 <= 0) {
            if (0 > var3) {
              this.field_A = this.field_A + (var3 - 15) / 16;
              if (0 != this.field_A) {
                return false;
              }
              if (var2 != 0) {
                return false;
              }
              stackIn_15_0 = !(this.field_G);
              return stackIn_15_0;
            }
            stackIn_8_0 = (0 == this.field_A) && (var2 == 0) && (!this.field_G);
            return stackIn_8_0;
          }
          this.field_A = this.field_A + (-1 + (var3 + 8)) / 8;
          if (0 <= var3) {
            stackIn_30_0 = (0 == this.field_A) && (var2 == 0) && (!this.field_G);
            return stackIn_30_0;
          }
          this.field_A = this.field_A + (var3 - 15) / 16;
          stackIn_24_0 = (0 == this.field_A) && (var2 == 0) && (!this.field_G);
          return stackIn_24_0;
        }
        if (var3 <= 0) {
          if (0 <= var3) {
            stackIn_53_0 = (0 == this.field_A) && (var2 == 0) && (!this.field_G);
            return stackIn_53_0;
          }
          this.field_A = this.field_A + (var3 - 15) / 16;
          stackIn_59_0 = (0 == this.field_A) && (var2 == 0) && (!this.field_G);
          return stackIn_59_0;
        }
        this.field_A = this.field_A + (-1 + (var3 + 8)) / 8;
        if (0 <= var3) {
          stackIn_39_0 = (0 == this.field_A) && (var2 == 0) && (!this.field_G);
          return stackIn_39_0;
        }
        this.field_A = this.field_A + (var3 - 15) / 16;
        stackIn_45_0 = (0 == this.field_A) && (var2 == 0) && (!this.field_G);
        return stackIn_45_0;
    }

    final static MusicTrackData loadMusicTrackById(int param0, int param1, SoundCache param2, byte param3, ResourceArchive param4) {
        byte[] var5 = null;
        RuntimeException var5_ref = null;
        byte[] var6 = null;
        MusicTrackData stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        MusicTrackData stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 <= 71) {
            stackIn_2_0 = (MusicTrackData) null;
            return stackIn_2_0;
          }
          var6 = param4.getFile(param0, true, param1);
          var5 = var6;
          if (var6 != null) {
            stackIn_7_0 = new MusicTrackData(new PacketBuffer(var6), param2);
            return stackIn_7_0;
          }
          stackIn_5_0 = null;
          return (MusicTrackData) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_10_0 = var5_ref;
          stackIn_10_1 = new StringBuilder().append("qd.KA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static BinaryBitmapFont createBitmapFontFromDecodedGlyphs(byte[] param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        BinaryBitmapFont var3 = null;
        BinaryBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            return null;
          }
          var2_int = -11 % ((29 - param1) / 41);
          var3 = new BinaryBitmapFont(param0, DialogFrameAndLogoTiming.field_d, field_H, AsyncUrlDownload.field_d, CheckBoxWidget.field_C, FullscreenAndMenuSpriteState.field_c);
          UsernameAndConfirmationResources.clearSpriteDecodeBuffers((byte) -49);
          stackIn_4_0 = var3;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("qd.VA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_E = new int[6];
        field_y = "Your shield will automatically deflect any single contact with an enemy or bullet, after which, it needs time to recharge.";
        field_C = "Account created successfully!";
        field_D = new PowerupType(2, 4, 4, 0);
        field_z = Math.atan2(1.0, 0.0);
        field_B = "Warning: if you quit, you will lose any game you are in the middle of!";
    }
}
