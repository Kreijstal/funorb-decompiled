/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private boolean field_lb;
    private AccountRegistrationPanel field_nb;
    static String field_ob;
    static int field_pb;
    private boolean field_mb;

    final void showAccountCreationConnectionFailure(int param0) {
        this.showAccountCreationResult(ArchiveNetworkClient.createAccountErrorResult(248, true, ArchiveRequest.field_r), -8895, true);
        if (param0 < 77) {
          this.field_nb = (AccountRegistrationPanel) null;
        }
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, DualLinkDequeIterator.field_c, IntHashTable.field_b, false, false);
        try {
          this.field_nb = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "jg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setMembershipResourceArchives(ResourceArchive param0, ResourceArchive param1, byte param2) {
        try {
          DialogMessagePane.field_E = param0;
          if (param2 != 118) {
            field_ob = (String) null;
          }
          Base37LoginCredentials.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "jg.WB(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public final void onWidgetActivated(int param0, int param1, InteractiveWidget param2, boolean param3, int param4) {
        if (this.field_lb) {
          LoginHandshakeStage.showLoginPanel(false, true, 4);
          return;
        }
        if (param3) {
          return;
        }
        try {
          IterableNodeHashTable.showLoginWithRememberedCredentials((byte) 98);
          this.closeDialog(3);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "jg.M(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void showAccountCreationResult(AccountServiceResult param0, int param1, boolean param2) {
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = stellarshard.field_B;
        try {
          if (param1 != -8895) {
            return;
          }
          this.field_mb = true;
          if (!param0.success) {
            if (null == param0.suggestions) {
              var4 = param0.message;
              if (248 == param0.statusCode) {
                if (!param2) {
                  FullscreenNoticeType.setActiveAppletStartupMarker(1);
                }
                this.field_lb = true;
                var4 = ArchiveRequest.field_r;
              }
            } else {
              var4 = ViewportSizingController.field_p;
              if (this.field_nb != null) {
                this.field_nb.onNameSuggestionsRefreshRequested(param1 ^ 8915);
              }
            }
          } else {
            var4 = IndexedSpriteSheetDecoder.field_a;
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), DualLinkDequeIterator.field_c, var4);
          if (!param0.success) {
            if (!this.field_lb) {
              if (5 == param0.statusCode) {
                var5.addActionButton(param1 - 22910, 11, ObjectCacheEntry.field_s);
                var5.addActionButton(-31805, 17, CachedArchiveSource.field_z);
              } else {
                var5.addActionButton(-31805, -1, AccountNameValidationResult.field_e);
              }
            } else {
              var5.addListenerButton((WidgetEventListener) (this), StatefulSpriteWidgetRenderer.field_q, (byte) 118);
            }
            if (param0.statusCode == 3) {
              var5.addActionButton(-31805, 7, ClientInputTiming.field_a);
            } else {
              if (6 == param0.statusCode) {
                var5.addActionButton(-31805, 9, DisplayMode.field_d);
              }
            }
          } else {
            if (param0.field_a) {
              this.replaceContent(new RegistrationAgreementPane(this), param1 ^ -30938);
              return;
            }
            var5.addListenerButton((WidgetEventListener) (this), StatefulSpriteWidgetRenderer.field_q, (byte) -125);
          }
          this.replaceContent(var5, 23143);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_33_0 = var4_ref;
          stackIn_33_1 = new StringBuilder().append("jg.VB(");
          if (param0 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final boolean advanceDialogAnimation(boolean param0) {
        AccountServiceResult var2;
        if (!this.field_G) {
          if (param0) {
            return super.advanceDialogAnimation(true);
          }
          AccountCreationResultPanel.getPendingAccountAge((byte) -113);
          return super.advanceDialogAnimation(true);
        }
        if (this.field_mb) {
          if (param0) {
            return super.advanceDialogAnimation(true);
          }
          AccountCreationResultPanel.getPendingAccountAge((byte) -113);
          return super.advanceDialogAnimation(true);
        }
        var2 = AccountRegistrationPanel.pollAccountCreationResult(0);
        if (var2 != null) {
          this.showAccountCreationResult(var2, -8895, false);
        }
        if (param0) {
          return super.advanceDialogAnimation(true);
        }
        AccountCreationResultPanel.getPendingAccountAge((byte) -113);
        return super.advanceDialogAnimation(true);
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_ob = null;
    }

    final static int getPendingAccountAge(byte param0) {
        if (param0 != 113) {
          AccountCreationResultPanel.clearStaticReferences(true);
          return PendingRankingRequest.field_k;
        }
        return PendingRankingRequest.field_k;
    }

    static {
        field_ob = "Achieved";
    }
}
