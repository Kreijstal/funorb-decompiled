/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private boolean field_ob;
    private boolean field_nb;
    static int field_lb;
    static MusicTrack field_mb;
    static ResourceArchive field_pb;
    private AccountRegistrationPanel field_kb;

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        AccountServiceResult var7 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (this.field_nb) {
            ClientMenuSupport.openLoginDialogWithOptions(false, true, -100);
            return;
          }
          DebouncedFieldValidator.startLoginAfterRegistration((byte) 125);
          if (param0 < 6) {
            var7 = (AccountServiceResult) null;
            this.showAccountCreationResult(-84, true, (AccountServiceResult) null);
            this.closeDialog(true);
          } else {
            this.closeDialog(true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("sd.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final void showAccountCreationConnectionFailure(byte param0) {
        this.showAccountCreationResult(-1, true, AccountErrorFactory.createAccountErrorResult(248, param0 ^ -51, InheritableRenderProperties.field_P));
        if (param0 != -52) {
          AccountServiceResult var3 = (AccountServiceResult) null;
          this.showAccountCreationResult(28, false, (AccountServiceResult) null);
        }
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, QuickChatPhraseDefinition.field_v, CachedArchiveSource.field_t, false, false);
        try {
          this.field_kb = param1;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "sd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_pb = null;
        if (param0) {
          AccountCreationResultPanel.clearStaticReferences(false);
          field_mb = null;
          return;
        }
        field_mb = null;
    }

    private final void showAccountCreationResult(int param0, boolean param1, AccountServiceResult param2) {
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = Bounce.field_N;
        try {
          this.field_ob = true;
          if (param0 != -1) {
            field_lb = 6;
          }
          if (param2.success) {
            var4 = AsyncAssetDownload.field_k;
          } else {
            if (param2.suggestions == null) {
              var4 = param2.message;
              if (param2.statusCode == 248) {
                if (!param1) {
                  AccountServiceResult.markCurrentAppletStartup((byte) -128);
                }
                var4 = InheritableRenderProperties.field_P;
                this.field_nb = true;
              }
            } else {
              var4 = SpriteGeometry.field_n;
              if (this.field_kb != null) {
                this.field_kb.onNameSuggestionsRefreshRequested(-3814);
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), QuickChatPhraseDefinition.field_v, var4);
          if (param2.success) {
            if (param2.field_a) {
              this.replaceContent(10768, new RegistrationAgreementPane(this));
              return;
            }
            var5.addListenerButton(BufferedSocket.field_i, (WidgetEventListener) (this), -4);
          } else {
            if (this.field_nb) {
              var5.addListenerButton(BufferedSocket.field_i, (WidgetEventListener) (this), -4);
            } else {
              if (param2.statusCode == 5) {
                var5.addActionButton(StartupLogoRenderer.field_e, 11, (byte) 114);
                var5.addActionButton(SoundCache.field_g, 17, (byte) 85);
              } else {
                var5.addActionButton(LeaderboardQueries.field_h, -1, (byte) 124);
              }
            }
            if (param2.statusCode == 3) {
              var5.addActionButton(MeshFaceBucketState.field_c, 7, (byte) 80);
            } else {
              if (param2.statusCode == 6) {
                var5.addActionButton(IntHashTable.field_c, 9, (byte) 93);
              }
            }
          }
          this.replaceContent(10768, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_32_0 = var4_ref;
          stackIn_32_1 = new StringBuilder().append("sd.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final boolean advanceDialogAnimation(byte param0) {
        AccountServiceResult var2 = null;
        AccountServiceResult var2Lifetime1;
        if (param0 != 21) {
          this.advanceDialogAnimation((byte) -34);
          if (!this.field_D) {
            return super.advanceDialogAnimation((byte) 21);
          }
          if (this.field_ob) {
            return super.advanceDialogAnimation((byte) 21);
          }
          var2 = BufferedRandomAccessFile.pollAccountCreationResult(true);
          if (var2 != null) {
            this.showAccountCreationResult(-1, false, var2);
            return super.advanceDialogAnimation((byte) 21);
          }
          return super.advanceDialogAnimation((byte) 21);
        }
        if (!this.field_D) {
          return super.advanceDialogAnimation((byte) 21);
        }
        if (this.field_ob) {
          return super.advanceDialogAnimation((byte) 21);
        }
        var2Lifetime1 = BufferedRandomAccessFile.pollAccountCreationResult(true);
        if (var2Lifetime1 != null) {
          this.showAccountCreationResult(-1, false, var2Lifetime1);
          return super.advanceDialogAnimation((byte) 21);
        }
        return super.advanceDialogAnimation((byte) 21);
    }

    static {
        field_lb = 250;
    }
}
