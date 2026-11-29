/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private AccountRegistrationPanel field_pb;
    static BufferedSocket field_sb;
    static String field_qb;
    static LeaderboardFilterAndInputState[] field_rb;
    static DelayedPcmStream field_tb;
    private boolean field_ob;
    private boolean field_ub;

    final static int pollAccountDetailsValidation(byte param0, LoginIdentifier param1, LoginIdentifier param2) {
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -49) {
            field_tb = (DelayedPcmStream) null;
          }
          var4 = (String) null;
          stackIn_3_0 = PlayfieldEntity.pollAccountCreationOrLookupRequest(0, false, (String) null, (byte) 6, param1, param2, 0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ok.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_sb = null;
        if (param0 != -90) {
          return;
        }
        field_qb = null;
        field_rb = null;
        field_tb = null;
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, boolean param2, int param3, int param4) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (this.field_ub) {
            IntrusiveDequeIterator.openAccountLoginPanel(true, false, 2);
            return;
          }
          StrongCacheEntry.startLoginFromSavedCredentials((byte) -80);
          if (param2) {
            this.showAccountCreationConnectionFailure(108);
            this.closeDialog(-115);
          } else {
            this.closeDialog(-115);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("ok.E(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void showAccountCreationResult(boolean param0, AccountServiceResult param1, int param2) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        AccountServiceResult var6 = null;
        try {
          if (param2 != 10476) {
            var6 = (AccountServiceResult) null;
            this.showAccountCreationResult(false, (AccountServiceResult) null, 102);
          }
          this.field_ob = true;
          if (param1.success) {
            var4 = ModalDialog.field_C;
          } else {
            if (null != param1.suggestions) {
              var4 = ConfirmedEmailAvailabilityValidator.field_s;
              if (this.field_pb != null) {
                this.field_pb.onNameSuggestionsRefreshRequested(-12920);
              }
            } else {
              var4 = param1.message;
              if (param1.statusCode == 248) {
                if (!param0) {
                  AccountMenuAndOfferState.markActiveAppletStarted(true);
                }
                this.field_ub = true;
                var4 = KeyboardInput.field_d;
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), AwtRasterBuffer.field_a, var4);
          if (param1.success) {
            if (param1.field_g) {
              this.replaceContent(20317, new RegistrationAgreementPane(this));
              return;
            }
            var5.addListenerButton((byte) 110, (WidgetEventListener) (this), SpriteState.field_s);
          } else {
            if (!this.field_ub) {
              if (param1.statusCode == 5) {
                var5.addActionButton(DefaultTextWidgetRenderer.field_i, 13759, 11);
                var5.addActionButton(KeyboardInput.field_b, 13759, 17);
              } else {
                var5.addActionButton(InteractiveWidget.field_t, 13759, -1);
              }
            } else {
              var5.addListenerButton((byte) 110, (WidgetEventListener) (this), SpriteState.field_s);
            }
            if (param1.statusCode == 3) {
              var5.addActionButton(SingleChildWidgetContainer.field_u, param2 ^ 7507, 7);
            } else {
              if (6 == param1.statusCode) {
                var5.addActionButton(InteractiveWidget.field_w, 13759, 9);
              }
            }
          }
          this.replaceContent(param2 + 9841, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_31_0 = var4_ref;
          stackIn_31_1 = new StringBuilder().append("ok.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(')').toString());
        }
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, AwtRasterBuffer.field_a, AccountCreationPhaseAndText.field_a, false, false);
        try {
          this.field_pb = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ok.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void showAccountCreationConnectionFailure(int param0) {
        if (param0 != 10341) {
          field_tb = (DelayedPcmStream) null;
        }
        this.showAccountCreationResult(true, ChatRecordAndNameSuggestionText.createAccountErrorResult(KeyboardInput.field_d, 248, 0), 10476);
    }

    final boolean advanceDialogAnimation(byte param0) {
        AccountServiceResult var2 = null;
        if (this.field_G &&
          !this.field_ob) {
          var2 = ClientException.pollAccountCreationResult((byte) -92);
          if (var2 != null) {
            this.showAccountCreationResult(false, var2, 10476);
          }
        }
        if (param0 != -124) {
          field_rb = (LeaderboardFilterAndInputState[]) null;
        }
        return super.advanceDialogAnimation((byte) -124);
    }

    static {
        int var0 = 0;
        field_rb = new LeaderboardFilterAndInputState[255];
        field_qb = "Names can only contain letters, numbers, spaces and underscores";
        for (var0 = 0; var0 < field_rb.length; var0++) {
          field_rb[var0] = new LeaderboardFilterAndInputState();
        }
    }
}
