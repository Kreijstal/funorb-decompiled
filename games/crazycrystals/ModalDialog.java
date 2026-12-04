/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    private int field_B;
    static PcmSample field_z;
    static ResultScene field_D;
    private ModalDialogHost field_E;
    boolean field_C;
    static FullscreenNoticeType field_A;

    final UiWidget getFocusedChild(boolean param0) {
        UiWidget var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    final static void writeBrowserCookie(java.applet.Applet param0, long param1, String param2, int param3, String param4) {
        try {
          RuntimeException stackIn_9_0 = null;
          StringBuilder stackIn_9_1 = null;
          String stackIn_10_2 = null;
          StringBuilder stackIn_12_1 = null;
          String stackIn_13_2 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          String var8Lifetime1;
          String var8Lifetime2;
          String var8Lifetime3;
          String var8Lifetime4;
          try {
            try {
              var7 = -75 / ((param3 - 32) / 56);
              var9 = param0.getParameter("cookiehost");
              var8 = var9;
              var8Lifetime1 = var9;
              var10 = param2 + "=" + param4 + "; version=1; path=/; domain=" + var9;
              var8Lifetime2 = var10;
              var8Lifetime3 = var10;
              if (0L > param1) {
                var8Lifetime4 = var10 + "; Discard;";
              } else {
                var8Lifetime4 = var10 + "; Expires=" + AdvanceLevelAfterTallyPhase.formatCookieExpiryDate(ClientClockSupport.correctedCurrentTimeMillis((byte) -25) + param1 * 1000L, (byte) 121) + "; Max-Age=" + param1;
              }
              JavaScriptBridge.evaluate("document.cookie=\"" + var8Lifetime4 + "\"", param0, (byte) -79);
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = decompiledCaughtException;
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_9_0 = var6_ref;
            stackIn_9_1 = new StringBuilder().append("ab.B(");
            if (param0 == null) {
              stackIn_10_2 = "null";
            } else {
              stackIn_10_2 = "{...}";
            }
            stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_13_2 = "null";
            } else {
              stackIn_13_2 = "{...}";
            }
            stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',');
            if (param4 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearDialogSharedReferences(boolean param0) {
        field_D = null;
        if (!param0) {
          field_z = null;
          field_A = null;
          return;
        }
        String var2 = (String) null;
        ModalDialog.writeBrowserCookie((java.applet.Applet) null, 11L, (String) null, 125, (String) null);
        field_z = null;
        field_A = null;
    }

    final static EmailValidationError validateEmailAddress(String param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        String var4 = null;
        EmailValidationError var5 = null;
        String var6 = null;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_13_0 = null;
        EmailValidationError stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null &&
            0 != param0.length()) {
            var2_int = param0.indexOf('@');
            if (var2_int == -1) {
              stackIn_8_0 = LaserBeamTile.field_m;
              return stackIn_8_0;
            }
            var3 = param0.substring(0, var2_int);
            if (param1 > -67) {
              var6 = (String) null;
              ModalDialog.writeBrowserCookie((java.applet.Applet) null, -12L, (String) null, -98, (String) null);
            }
            var4 = param0.substring(var2_int + 1);
            var5 = MouseWheelInput.validateEmailLocalPart(var3, true);
            if (var5 == null) {
              stackIn_15_0 = SpiderTallyStep.validateEmailDomain(true, var4);
              return stackIn_15_0;
            }
            stackIn_13_0 = var5;
            return stackIn_13_0;
          }
          stackIn_4_0 = PuzzleTile.field_d;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("ab.A(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final void setCenteredSize(int param0, byte param1, int param2) {
        this.setBounds(param0, DraggableWidgetContainer.field_y - param2 >> 1, -param0 + ArchiveSourceManager.field_c >> 1, param2, (byte) -52);
        int var4 = -89 % ((76 - param1) / 37);
    }

    abstract void drawDialogBackground(int param0, int param1, int param2);

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + DraggableWidgetContainer.field_y >> 1, ArchiveSourceManager.field_c - param2 >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_C = false;
          this.field_E = param0;
          this.field_B = 0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ab.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    boolean advanceDialogAnimation(byte param0) {
        if (param0 != 8) {
          this.drawDialogBackground(39, -23, 119);
        }
        int var2 = this.getTargetAlpha(-124);
        int var3 = var2 - this.field_B;
        if (var3 > 0) {
          this.field_B = this.field_B + (var3 + 7) / 8;
        }
        if (var3 >= 0) {
          if (this.field_B != 0) {
            return false;
          }
          if (var2 == 0) {
            return !this.field_C ? true : false;
          }
          return false;
        }
        this.field_B = this.field_B + (1 + (var3 - 16)) / 16;
        if (this.field_B != 0) {
          return false;
        }
        if (var2 == 0) {
          return !this.field_C ? true : false;
        }
        return false;
    }

    boolean snapDialogAnimation(byte param0) {
        this.field_B = this.getTargetAlpha(-109);
        if (param0 != 79) {
          this.advanceDialogAnimation((byte) 76);
          if (this.field_B != 0) {
            return false;
          }
          if (!this.field_C) {
            return true;
          }
          return false;
        }
        if (this.field_B != 0) {
          return false;
        }
        if (!this.field_C) {
          return true;
        }
        return false;
    }

    private final int getTargetAlpha(int param0) {
        if (param0 < -100) {
          return this.field_C ? this.field_E.getTopOpenDialog(0) != this ? 0 : 256 : 0;
        }
        ModalDialog.clearDialogSharedReferences(false);
        return this.field_C ? this.field_E.getTopOpenDialog(0) != this ? 0 : 256 : 0;
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        if (this.field_B == 0) {
          return;
        }
        if (this.field_B >= 256) {
          if (param3 != 0) {
            return;
          }
          this.drawDialogBackground(30, this.field_r + param2, this.field_j + param0);
          super.drawWidget(param0, (byte) -87, param2, param3);
          return;
        }
        if (HighScoreSubmission.field_g == null) {
          HighScoreSubmission.field_g = new RgbSprite(this.field_g, this.field_f);
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, HighScoreSubmission.field_g);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(30, 0, 0);
          super.drawWidget(-this.field_j - param0, (byte) -89, -this.field_r - param2, param3);
          QuickChatPhraseRepository.popRasterState(1);
          if (param1 < -12) {
            HighScoreSubmission.field_g.drawWithOpacity(this.field_r + param2, param0 + this.field_j, this.field_B);
            return;
          }
          return;
        }
        if (this.field_g > HighScoreSubmission.field_g.field_l) {
          HighScoreSubmission.field_g = new RgbSprite(this.field_g, this.field_f);
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, HighScoreSubmission.field_g);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(30, 0, 0);
          super.drawWidget(-this.field_j - param0, (byte) -89, -this.field_r - param2, param3);
          QuickChatPhraseRepository.popRasterState(1);
          if (param1 < -12) {
            HighScoreSubmission.field_g.drawWithOpacity(this.field_r + param2, param0 + this.field_j, this.field_B);
            return;
          }
          return;
        }
        if (HighScoreSubmission.field_g.field_u < this.field_f) {
          HighScoreSubmission.field_g = new RgbSprite(this.field_g, this.field_f);
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, HighScoreSubmission.field_g);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(30, 0, 0);
          super.drawWidget(-this.field_j - param0, (byte) -89, -this.field_r - param2, param3);
          QuickChatPhraseRepository.popRasterState(1);
          if (param1 < -12) {
            HighScoreSubmission.field_g.drawWithOpacity(this.field_r + param2, param0 + this.field_j, this.field_B);
            return;
          }
          return;
        }
        PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, HighScoreSubmission.field_g);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(30, 0, 0);
        super.drawWidget(-this.field_j - param0, (byte) -89, -this.field_r - param2, param3);
        QuickChatPhraseRepository.popRasterState(1);
        if (param1 < -12) {
          HighScoreSubmission.field_g.drawWithOpacity(this.field_r + param2, param0 + this.field_j, this.field_B);
          return;
        }
    }

    final static void refreshAccountDialogsAndResetHover(byte param0) {
        if (param0 != -49) {
          field_D = (ResultScene) null;
          if (null == LastCrystalBonus.field_g) {
            if (StartupProgressState.field_b == null) {
              StandardContentDialog.resetOverlayHoverState(0);
              return;
            }
            StartupProgressState.field_b.freezeNormalProgressAnimation((byte) 32);
            StandardContentDialog.resetOverlayHoverState(0);
            return;
          }
          LastCrystalBonus.field_g.snapAndPruneDialogs(0);
          if (StartupProgressState.field_b != null) {
            StartupProgressState.field_b.freezeNormalProgressAnimation((byte) 32);
            StandardContentDialog.resetOverlayHoverState(0);
            return;
          }
          StandardContentDialog.resetOverlayHoverState(0);
          return;
        }
        if (null != LastCrystalBonus.field_g) {
          LastCrystalBonus.field_g.snapAndPruneDialogs(0);
          if (StartupProgressState.field_b == null) {
            StandardContentDialog.resetOverlayHoverState(0);
            return;
          }
          StartupProgressState.field_b.freezeNormalProgressAnimation((byte) 32);
          StandardContentDialog.resetOverlayHoverState(0);
          return;
        }
        if (StartupProgressState.field_b == null) {
          StandardContentDialog.resetOverlayHoverState(0);
          return;
        }
        StartupProgressState.field_b.freezeNormalProgressAnimation((byte) 32);
        StandardContentDialog.resetOverlayHoverState(0);
    }

    static {
        field_D = null;
        field_A = new FullscreenNoticeType();
    }
}
