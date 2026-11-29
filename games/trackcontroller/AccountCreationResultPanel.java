/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements ButtonListener {
    static int field_pb;
    static FullscreenFocusCanvas field_rb;
    static String field_qb;
    private AccountRegistrationPanel field_mb;
    private boolean field_lb;
    static String field_nb;
    private boolean field_ob;

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, ProgressDialogRefresh.field_a, LabeledWidgetContainer.field_J, false, false);
        try {
          this.field_mb = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "og.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean advanceDialogAnimation(int param0) {
        if (param0 >= -18) {
          return false;
        }
        if (!this.field_E) {
          return super.advanceDialogAnimation(-56);
        }
        if (this.field_ob) {
          return super.advanceDialogAnimation(-56);
        }
        AccountServiceResult var2 = HighlightedTextWidgetRenderer.pollAccountCreationResult((byte) 91);
        if (var2 != null) {
          this.showAccountCreationResult(false, var2, 7);
          return super.advanceDialogAnimation(-56);
        }
        return super.advanceDialogAnimation(-56);
    }

    final static void clearLoginNotificationFlag(byte param0) {
        TextHotspotBounds.field_o = false;
        if (param0 != -83) {
          return;
        }
        HyperlinkRenderer.field_a.readUnsignedByte(16383);
    }

    final void showAccountCreationConnectionFailure(int param0) {
        this.showAccountCreationResult(true, ArchiveSourceManager.createAccountErrorResult((byte) -123, 248, DirectByteStorage.field_h), 7);
        int var2 = 58 % ((param0 + 61) / 57);
    }

    private final void showAccountCreationResult(boolean param0, AccountServiceResult param1, int param2) {
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = TrackController.field_F ? 1 : 0;
        try {
          this.field_ob = true;
          if (param1.success) {
            var4 = AsyncRequest.field_s;
          } else {
            if (null == param1.suggestions) {
              var4 = param1.message;
              if (248 == param1.statusCode) {
                if (!param0) {
                  ContentTransitionDialog.setAppletStartupMarker(true);
                }
                var4 = DirectByteStorage.field_h;
                this.field_lb = true;
              }
            } else {
              var4 = IterableNodeHashTable.field_f;
              if (this.field_mb != null) {
                this.field_mb.onNameSuggestionsRefreshRequested((byte) 121);
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), ProgressDialogRefresh.field_a, var4);
          if (param1.success) {
            if (param1.field_f) {
              this.replaceContent(new RegistrationAgreementPane(this), param2 ^ -118);
              return;
            }
            var5.addListenerButton(param2 - 21, (WidgetEventListener) (this), ConfirmedEmailAvailabilityValidator.field_m);
          } else {
            if (this.field_lb) {
              var5.addListenerButton(-14, (WidgetEventListener) (this), ConfirmedEmailAvailabilityValidator.field_m);
            } else {
              if (param1.statusCode == 5) {
                var5.addActionButton(-17040, PendingProgressSubmission.field_r, 11);
                var5.addActionButton(-17040, MeshMaterial.field_b, 17);
              } else {
                var5.addActionButton(param2 ^ -17033, LevelData.field_p, -1);
              }
            }
            if (param1.statusCode != 3) {
              if (param1.statusCode == 6) {
                var5.addActionButton(-17040, LoginAndAchievementPackets.field_c, 9);
              }
            } else {
              var5.addActionButton(-17040, LevelData.field_y, 7);
            }
          }
          if (param2 != 7) {
            return;
          }
          this.replaceContent(var5, param2 - 109);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_34_0 = var4_ref;
          stackIn_34_1 = new StringBuilder().append("og.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param2).append(')').toString());
        }
    }

    public final void onWidgetActivated(ButtonWidget param0, int param1, int param2, int param3, int param4) {
        if (this.field_lb) {
          PendingProgressQuery.openAccountLoginPanel(true, -126, false);
          return;
        }
        try {
          LoginCredentialKind.showLoginForAccountCreation((byte) 122);
          this.closeDialog(20252);
          if (param4 != -27322) {
            this.field_ob = true;
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "og.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void discardDeclaredStaticReferences(int param0) {
        int var1 = -66 / ((21 - param0) / 62);
        field_rb = null;
        field_nb = null;
        field_qb = null;
    }

    static {
        field_qb = "Mine";
        field_nb = "Your email address is used to identify this account";
    }
}
