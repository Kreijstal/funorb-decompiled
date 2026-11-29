/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private boolean field_qb;
    private boolean field_ub;
    static boolean field_tb;
    private AccountRegistrationPanel field_rb;
    static DiskCacheWorker field_pb;
    static int field_sb;

    final static void updateStartupLogoMeshTransform(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = Lexicominos.field_L ? 1 : 0;
        var2 = 0;
        var3 = PendingIntArrayQuery.field_k;
        if (var3 < 5) {
          var2 = 8192 * var3 * var3 / 1100;
        } else {
          if (105 > var3) {
            var2 = (-40960 + var3 * 16384) / 220;
            var4 = 1;
            var5 = 0;
            if (param0 == 1) {
              var5 = 1;
            }
            if (param0 == 3) {
              var4 = -1;
            }
            if (param0 == 4) {
              var5 = 1;
              var4 = 1;
            }
            if (param0 == 5) {
              var4 = -1;
              var5 = 1;
            }
            if (param0 == 6) {
              var4 = 1;
              var5 = -1;
            }
            if (param0 == 7) {
              var4 = -1;
              var5 = -1;
            } else {
              if (param0 == 8) {
                var4 = -1;
                var5 = -1;
              }
            }
            if (param0 == 11) {
              var4 = -1;
            }
            if (param0 == 12) {
              var5 = -1;
              var4 = -1;
            }
            if (param1 > -110) {
              return;
            }
            if (param0 == 13) {
              var5 = -1;
              var4 = 1;
            }
            if (14 == param0) {
              var4 = -1;
              var5 = 1;
            }
            if (param0 == 15) {
              var5 = 1;
              var4 = 1;
            }
            WordBoardDictionary.field_l = LogoRotationTransform.buildFixedPointRotationMatrix(false, var4 * var2, var2 * var5);
            return;
          }
          if (120 > var3) {
            var3 = 120 - var3;
            var2 = -(8192 * (var3 * var3) / 3300) + 8192;
          }
        }
        var4Lifetime1 = 1;
        var5Lifetime1 = 0;
        if (param0 == 1) {
          var5Lifetime1 = 1;
        }
        if (param0 == 3) {
          var4Lifetime1 = -1;
        }
        if (param0 == 4) {
          var5Lifetime1 = 1;
          var4Lifetime1 = 1;
        }
        if (param0 == 5) {
          var4Lifetime1 = -1;
          var5Lifetime1 = 1;
        }
        if (param0 == 6) {
          var4Lifetime1 = 1;
          var5Lifetime1 = -1;
        }
        if (param0 == 7) {
          var4Lifetime1 = -1;
          var5Lifetime1 = -1;
        } else {
          if (param0 == 8) {
            var4Lifetime1 = -1;
            var5Lifetime1 = -1;
          }
        }
        if (param0 == 11) {
          var4Lifetime1 = -1;
        }
        if (param0 == 12) {
          var5Lifetime1 = -1;
          var4Lifetime1 = -1;
        }
        if (param1 > -110) {
          return;
        }
        if (param0 == 13) {
          var5Lifetime1 = -1;
          var4Lifetime1 = 1;
        }
        if (14 == param0) {
          var4Lifetime1 = -1;
          var5Lifetime1 = 1;
        }
        if (param0 == 15) {
          var5Lifetime1 = 1;
          var4Lifetime1 = 1;
        }
        WordBoardDictionary.field_l = LogoRotationTransform.buildFixedPointRotationMatrix(false, var4Lifetime1 * var2, var2 * var5Lifetime1);
    }

    final boolean advanceDialogAnimation(byte param0) {
        if (!this.field_D) {
          if (param0 <= -21) {
            return super.advanceDialogAnimation((byte) -45);
          }
          AccountCreationResultPanel.handleGameRequestResponse((byte) -108);
          return super.advanceDialogAnimation((byte) -45);
        }
        if (this.field_ub) {
          if (param0 > -21) {
            AccountCreationResultPanel.handleGameRequestResponse((byte) -108);
            return super.advanceDialogAnimation((byte) -45);
          }
          return super.advanceDialogAnimation((byte) -45);
        }
        AccountServiceResult var2 = ConfirmedEmailAvailabilityValidator.pollAccountCreationResult(false);
        if (var2 != null) {
          this.showAccountCreationResult(false, (byte) 33, var2);
          if (param0 <= -21) {
            return super.advanceDialogAnimation((byte) -45);
          }
          AccountCreationResultPanel.handleGameRequestResponse((byte) -108);
          return super.advanceDialogAnimation((byte) -45);
        }
        if (param0 <= -21) {
          return super.advanceDialogAnimation((byte) -45);
        }
        AccountCreationResultPanel.handleGameRequestResponse((byte) -108);
        return super.advanceDialogAnimation((byte) -45);
    }

    public static void clearArchiveServiceReference(byte param0) {
        if (param0 > -36) {
          AccountCreationResultPanel.pollKeyboardInputState(88);
          field_pb = null;
          return;
        }
        field_pb = null;
    }

    private final void showAccountCreationResult(boolean param0, byte param1, AccountServiceResult param2) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = Lexicominos.field_L ? 1 : 0;
        try {
          this.field_ub = true;
          if (param2.success) {
            var4 = DialogMessagePane.field_G;
          } else {
            if (null == param2.suggestions) {
              var4 = param2.message;
              if (param2.statusCode == 248) {
                if (param0) {
                  this.field_qb = true;
                  var4 = DualLinkHashTable.field_b;
                } else {
                  QuickChatPhrase.setCurrentAppletStartupMarker((byte) -58);
                  this.field_qb = true;
                  var4 = DualLinkHashTable.field_b;
                }
              }
            } else {
              var4 = GameMusicSelector.field_b;
              if (null != this.field_rb) {
                this.field_rb.onNameSuggestionsRefreshRequested((byte) -12);
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), FullscreenFocusCanvas.field_c, var4);
          var6 = -123 % ((-72 - param1) / 44);
          if (param2.success) {
            if (param2.field_b) {
              this.replaceContent(127, new RegistrationAgreementPane(this));
              return;
            }
            var5.addListenerButton(-1, WidgetStateStyle.field_h, (WidgetEventListener) (this));
          } else {
            if (this.field_qb) {
              var5.addListenerButton(-1, WidgetStateStyle.field_h, (WidgetEventListener) (this));
            } else {
              if (param2.statusCode == 5) {
                var5.addActionButton(StripedProgressWidget.field_B, 11, 120);
                var5.addActionButton(AppletCanvasSupport.field_d, 17, 125);
              } else {
                var5.addActionButton(EmailLoginCredentials.field_e, -1, 114);
              }
            }
            if (param2.statusCode == 3) {
              var5.addActionButton(SocialUpdateHandler.field_b, 7, -35);
            } else {
              if (6 != param2.statusCode) {
                this.replaceContent(127, var5);
                return;
              }
              var5.addActionButton(OverlayMenuInput.field_b, 9, 118);
            }
          }
          this.replaceContent(127, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_31_0 = var4_ref;
          stackIn_31_1 = new StringBuilder().append("u.T(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    final static void switchToLoginPanel(boolean param0) {
        if (!DualLinkNode.field_k) {
          throw new IllegalStateException();
        }
        if (AccountDialogState.field_a != null) {
          AccountDialogState.field_a.closeDialog(!param0 ? true : false);
        }
        String var1 = AccountTextSupport.getDefaultLoginIdentifier(param0);
        PackedWordDictionary.field_b = new LoginPanel(var1, (String) null, true, false, false);
        CachedArchiveSource.field_A.showDialog(-14579, PasswordFieldPainter.field_x);
        PasswordFieldPainter.field_x.replaceContent(126, PackedWordDictionary.field_b);
        PasswordFieldPainter.field_x.finishResize(!param0 ? true : false);
    }

    final static void handleGameRequestResponse(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        PendingIntArrayQuery var4 = null;
        int var4_int = 0;
        int var5 = 0;
        PendingGameSubmission var5_ref_wa = null;
        int[] var6 = null;
        int var8 = 0;
        BitPacketBuffer var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        var8 = Lexicominos.field_L ? 1 : 0;
        try {
          var10 = IntroAnimationDecoder.field_a;
          var2 = var10.readUnsignedByte(true);
          if (param0 >= -79) {
            return;
          }
          var3 = var10.readUnsignedByte(true);
          if (var2 == 0) {
            var4 = (PendingIntArrayQuery) (PendingGameQueryQueue.field_a.beginForward(true));
            if (var4 == null) {
              ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-72);
              return;
            }
            var5 = -var10.position + EmailLoginCredentials.field_c;
            var12 = var4.field_h;
            var11 = var12;
            var6 = var11;
            if (var12.length << 2 < var5) {
              var5 = var12.length << 2;
            }
            for (var7 = 0; var5 > var7; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var10.readUnsignedByte(true) << (BrowserNavigationSupport.bitwiseAnd(var7, 3) << 8));
            }
            var4.unlink((byte) -122);
            return;
          }
          if (1 == var2) {
            var4_int = var10.readSignedSmart((byte) -10);
            var5_ref_wa = (PendingGameSubmission) (AccountRequestState.field_b.beginForward(true));
            while (var5_ref_wa != null) {
              if (var3 != var5_ref_wa.field_o ||
                var5_ref_wa.field_h != var4_int) {
                var5_ref_wa = (PendingGameSubmission) (AccountRequestState.field_b.nextForward(2));
                continue;
              }
              break;
            }
            if (var5_ref_wa != null) {
              var5_ref_wa.unlink((byte) -127);
              return;
            }
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-95);
            return;
          }
          HyperlinkWidgetPainter.reportClientError("LR1: " + StandardContentDialog.formatGamePacketDiagnostics(-93), (Throwable) null, 1);
          ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-42);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "u.Q(" + param0 + ')');
        }
    }

    final void showAccountCreationConnectionFailure(byte param0) {
        int var2 = 88 % ((param0 + 27) / 57);
        this.showAccountCreationResult(true, (byte) -120, SliderWidget.createAccountErrorResult(248, (byte) -113, DualLinkHashTable.field_b));
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, FullscreenFocusCanvas.field_c, LoginMethod.field_b, false, false);
        try {
          this.field_rb = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "u.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void pollKeyboardInputState(int param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        int var5 = 0;
        var4 = Lexicominos.field_L ? 1 : 0;
        try {
          var1 = AccountNameAvailabilityValidator.field_l;
          synchronized (var1) {
            FrameTimer.field_b = FrameTimer.field_b + 1;
            TextFieldValidator.field_h = ResourceArchive.field_f;
            if (BrowserNavigationSupport.field_b < 0) {
              var5 = 0;
              var2 = var5;
              while (var5 < 112) {
                PendingGameSubmission.field_j[var5] = false;
                var5++;
              }
              BrowserNavigationSupport.field_b = HighScoreTableRequests.field_a;
            } else {
              while (BrowserNavigationSupport.field_b != HighScoreTableRequests.field_a) {
                var2 = IterableNodeHashTable.field_e[HighScoreTableRequests.field_a];
                HighScoreTableRequests.field_a = 1 + HighScoreTableRequests.field_a & 127;
                if (var2 >= 0) {
                  PendingGameSubmission.field_j[var2] = true;
                  continue;
                }
                PendingGameSubmission.field_j[~var2] = false;
              }
            }
            if (param0 != -7) {
              field_tb = true;
            }
            ResourceArchive.field_f = Lexicominos.field_G;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1_ref), "u.S(" + param0 + ')');
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, InteractiveWidget param4) {
        if (this.field_qb) {
          AppletCanvasSupport.showLoginPanel(false, true, 37);
          return;
        }
        try {
          DelegatingCanvas.loginAfterAccountCreation((byte) 108);
          this.closeDialog(true);
          if (param2 != 215535458) {
            InteractiveWidget var7 = (InteractiveWidget) null;
            this.onWidgetActivated(123, -100, -20, 115, (InteractiveWidget) null);
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "u.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
