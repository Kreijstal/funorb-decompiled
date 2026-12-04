/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    static AccountRequestState field_fb;
    private AccountRegistrationPanel field_db;
    private boolean field_eb;
    private boolean field_gb;

    public static void clearStaticReferences(int param0) {
        if (param0 < 61) {
          AccountCreationResultPanel.clearStaticReferences(-87);
          field_fb = null;
          return;
        }
        field_fb = null;
    }

    final void showAccountCreationConnectionFailure(int param0) {
        int var2 = -27 / ((71 - param0) / 52);
        this.showAccountCreationResult(true, AccountRequestState.createAccountErrorResult(248, 32, VertexAttributeFormat.field_i), 11);
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, AccountDialogInputState.field_c, CanvasListenerRegistration.field_b, false, false);
        try {
          this.field_db = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jq.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, int param3, byte param4) {
        if (this.field_eb) {
          DraggableWidgetContainer.showLoginDialogWithoutPreset(false, true, true);
          return;
        }
        try {
          CachedArchiveProvider.restoreAccountLoginForm(true);
          this.closeDialog((byte) -15);
          int var6_int = -106 % ((-27 - param4) / 61);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jq.DA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void showAccountCreationResult(boolean param0, AccountServiceResult param1, int param2) {
        String stackIn_33_2 = null;
        String var4 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          this.field_gb = true;
          if (param2 != 11) {
            this.field_eb = false;
          }
          if (param1.success) {
            var4 = GlyphMask.field_d;
          } else if (null != param1.suggestions) {
            var4 = HudMessage.field_e;
            if (this.field_db != null) {
              this.field_db.onNameSuggestionsRefreshRequested((byte) -77);
            }
          } else {
            var4 = param1.message;
            if (param1.statusCode == 248) {
              if (!param0) {
                OpenGlBuffer.markAppletStartupComplete(0);
              }
              var4 = VertexAttributeFormat.field_i;
              this.field_eb = true;
            }
          }
          DialogMessagePane var5 = new DialogMessagePane((ProgressMessageDialog) (this), AccountDialogInputState.field_c, var4);
          if (param1.success) {
            if (param1.field_d) {
              this.replaceContent(new RegistrationAgreementPane(this), -30244);
              return;
            }
            var5.addListenerButton((WidgetEventListener) (this), param2 + 17536, RendererAuxiliaryCacheEntry.field_i);
          } else {
            if (this.field_eb) {
              var5.addListenerButton((WidgetEventListener) (this), param2 ^ 17536, RendererAuxiliaryCacheEntry.field_i);
            } else if (param1.statusCode == 5) {
              var5.addActionButton(11, (byte) 105, PasswordInstructionsAndReloadLabels.field_a);
              var5.addActionButton(17, (byte) -126, SoftCacheReference.field_s);
            } else {
              var5.addActionButton(-1, (byte) -51, Bullet.field_j);
            }
            if (param1.statusCode == 3) {
              var5.addActionButton(7, (byte) -103, OpenGlFramebufferEffectManager.field_a);
            } else if (param1.statusCode == 6) {
              var5.addActionButton(9, (byte) -41, RendererTransform.field_d);
            }
          }
          this.replaceContent(var5, -30244);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = decompiledCaughtException;
          RuntimeException stackIn_32_0 = var4_ref;
          StringBuilder stackIn_32_1 = new StringBuilder().append("jq.KA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param2).append(')').toString());
        }
    }

    final boolean advanceDialogAnimation(int param0) {
        if (param0 != 11) {
          InteractiveWidget var3 = (InteractiveWidget) null;
          this.onWidgetActivated(95, (InteractiveWidget) null, -21, 40, (byte) -17);
          if (!this.field_z) {
            return super.advanceDialogAnimation(11);
          }
          if (this.field_gb) {
            return super.advanceDialogAnimation(11);
          }
          AccountServiceResult var2 = CanvasImageBuffer.pollAccountCreationResult(86);
          if (var2 == null) {
            return super.advanceDialogAnimation(11);
          }
          this.showAccountCreationResult(false, var2, 11);
          return super.advanceDialogAnimation(11);
        }
        if (!this.field_z) {
          return super.advanceDialogAnimation(11);
        }
        if (this.field_gb) {
          return super.advanceDialogAnimation(11);
        }
        AccountServiceResult var2Lifetime1 = CanvasImageBuffer.pollAccountCreationResult(86);
        if (var2Lifetime1 == null) {
          return super.advanceDialogAnimation(11);
        }
        this.showAccountCreationResult(false, var2Lifetime1, 11);
        return super.advanceDialogAnimation(11);
    }

    static {
        field_fb = new AccountRequestState();
    }
}
