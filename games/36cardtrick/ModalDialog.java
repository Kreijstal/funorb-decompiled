/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    private ModalDialogHost field_D;
    private int field_H;
    static int field_F;
    boolean field_E;
    static HuffmanDecoder field_J;
    static String[] field_I;
    static int field_G;

    final static int getPopupMenuWidth(int param0) {
        if (param0 != -32749) {
          return -57;
        }
        return ClientProtocolPhase.field_d - GameConnectionState.field_i;
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + AccountNameValidationResult.field_g >> 1, DialogLayoutAndSpriteOffsets.field_d - param2 >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_D = param0;
          this.field_E = false;
          this.field_H = 0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "qf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        this.setBounds(param0, -param0 + DialogLayoutAndSpriteOffsets.field_d >> 1, param1, -param1 + AccountNameValidationResult.field_g >> 1, true);
        if (param2 != -1) {
          field_J = (HuffmanDecoder) null;
        }
    }

    abstract void drawDialogBackground(int param0, byte param1, int param2);

    public static void clearModalDialogStaticReferences(int param0) {
        field_J = null;
        field_I = null;
        if (param0 != 8736) {
          ModalDialog.getPopupMenuWidth(111);
        }
    }

    private final int getTargetAlpha(int param0) {
        if (param0 >= 66) {
          return !this.field_E ? 0 : this != this.field_D.getTopOpenDialog((byte) 10) ? 0 : 256;
        }
        this.field_D = (ModalDialogHost) null;
        return !this.field_E ? 0 : this != this.field_D.getTopOpenDialog((byte) 10) ? 0 : 256;
    }

    final UiWidget getFocusedChild(int param0) {
        UiWidget var2 = super.getFocusedChild(param0 + 0);
        if (var2 != null) {
          return var2;
        }
        if (param0 == -1) {
          return (UiWidget) (this);
        }
        field_F = -107;
        return (UiWidget) (this);
    }

    boolean advanceDialogAnimation(boolean param0) {
        boolean stackIn_11_0 = false;
        boolean stackIn_20_0 = false;
        boolean stackIn_32_0 = false;
        boolean stackIn_38_0 = false;
        int var2;
        int var3;
        int var2Lifetime1;
        int var3Lifetime1;
        if (!param0) {
          this.snapDialogAnimation(-76);
          var2 = this.getTargetAlpha(70);
          var3 = var2 - this.field_H;
          if (var3 > 0) {
            this.field_H = this.field_H + (var3 + 7) / 8;
          }
          if (var3 >= 0) {
            if (0 != this.field_H) {
              return false;
            }
            if (var2 != 0) {
              return false;
            }
            stackIn_11_0 = !(this.field_E);
            return stackIn_11_0;
          }
          this.field_H = this.field_H + (var3 - 16 + 1) / 16;
          if (0 != this.field_H) {
            return false;
          }
          if (var2 != 0) {
            return false;
          }
          stackIn_20_0 = !(this.field_E);
          return stackIn_20_0;
        }
        var2Lifetime1 = this.getTargetAlpha(70);
        var3Lifetime1 = var2Lifetime1 - this.field_H;
        if (var3Lifetime1 > 0) {
          this.field_H = this.field_H + (var3Lifetime1 + 7) / 8;
        }
        if (var3Lifetime1 >= 0) {
          stackIn_32_0 = (0 == this.field_H) && (var2Lifetime1 == 0) && (!this.field_E);
          return stackIn_32_0;
        }
        this.field_H = this.field_H + (var3Lifetime1 - 16 + 1) / 16;
        stackIn_38_0 = (0 == this.field_H) && (var2Lifetime1 == 0) && (!this.field_E);
        return stackIn_38_0;
    }

    boolean snapDialogAnimation(int param0) {
        if (param0 != 928516712) {
          this.drawDialogBackground(-79, (byte) -32, 90);
          this.field_H = this.getTargetAlpha(param0 ^ 928516616);
          if (this.field_H != 0) {
            return false;
          }
          if (!this.field_E) {
            return true;
          }
          return false;
        }
        this.field_H = this.getTargetAlpha(param0 ^ 928516616);
        if (this.field_H != 0) {
          return false;
        }
        if (!this.field_E) {
          return true;
        }
        return false;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (~this.field_H == param2) {
          return;
        }
        if (256 <= this.field_H) {
          if (param3 != 0) {
            return;
          }
          this.drawDialogBackground(param0 + this.field_o, (byte) -77, this.field_i + param1);
          super.drawWidget(param0, param1, -1, param3);
          return;
        }
        if (null == PendingScoreSubmission.field_j) {
          PendingScoreSubmission.field_j = new RgbSprite(this.field_h, this.field_q);
          LeaderboardDataRequest.pushSpriteRasterTarget(param2 ^ -128, PendingScoreSubmission.field_j);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, (byte) -77, 0);
          super.drawWidget(-this.field_o - param0, -this.field_i - param1, -1, param3);
          RasterRestoreAndMusicSupport.popRasterState(14756);
          PendingScoreSubmission.field_j.drawWithOpacity(param0 + this.field_o, param1 + this.field_i, this.field_H);
          return;
        }
        if (this.field_h > PendingScoreSubmission.field_j.field_p) {
          PendingScoreSubmission.field_j = new RgbSprite(this.field_h, this.field_q);
          LeaderboardDataRequest.pushSpriteRasterTarget(param2 ^ -128, PendingScoreSubmission.field_j);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, (byte) -77, 0);
          super.drawWidget(-this.field_o - param0, -this.field_i - param1, -1, param3);
          RasterRestoreAndMusicSupport.popRasterState(14756);
          PendingScoreSubmission.field_j.drawWithOpacity(param0 + this.field_o, param1 + this.field_i, this.field_H);
          return;
        }
        if (PendingScoreSubmission.field_j.field_o < this.field_q) {
          PendingScoreSubmission.field_j = new RgbSprite(this.field_h, this.field_q);
          LeaderboardDataRequest.pushSpriteRasterTarget(param2 ^ -128, PendingScoreSubmission.field_j);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, (byte) -77, 0);
          super.drawWidget(-this.field_o - param0, -this.field_i - param1, -1, param3);
          RasterRestoreAndMusicSupport.popRasterState(14756);
          PendingScoreSubmission.field_j.drawWithOpacity(param0 + this.field_o, param1 + this.field_i, this.field_H);
          return;
        }
        LeaderboardDataRequest.pushSpriteRasterTarget(param2 ^ -128, PendingScoreSubmission.field_j);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, (byte) -77, 0);
        super.drawWidget(-this.field_o - param0, -this.field_i - param1, -1, param3);
        RasterRestoreAndMusicSupport.popRasterState(14756);
        PendingScoreSubmission.field_j.drawWithOpacity(param0 + this.field_o, param1 + this.field_i, this.field_H);
    }

    static {
        field_G = 0;
        field_I = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    }
}
