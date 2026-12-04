/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    static RgbSprite[] field_qb;
    static DefaultTextWidgetRenderer field_lb;
    private boolean field_ob;
    static SpatialSoundEffect field_mb;
    private AccountRegistrationPanel field_pb;
    static String field_rb;
    static PcmSample field_nb;
    private boolean field_sb;

    final boolean advanceDialogAnimation(byte param0) {
        AccountServiceResult var2 = null;
        if (this.field_C &&
          !this.field_sb) {
          var2 = DialogMessagePane.pollAccountCreationResult((byte) 93);
          if (var2 != null) {
            this.showAccountCreationResult(-1, false, var2);
          }
        }
        if (param0 != 8) {
          AccountServiceResult var3 = (AccountServiceResult) null;
          this.showAccountCreationResult(-88, true, (AccountServiceResult) null);
        }
        return super.advanceDialogAnimation((byte) 8);
    }

    final void showAccountCreationConnectionFailure(int param0) {
        if (param0 < 85) {
          InteractiveWidget var3 = (InteractiveWidget) null;
          this.onWidgetActivated((byte) -11, -96, 75, -54, (InteractiveWidget) null);
        }
        this.showAccountCreationResult(-1, true, AccountErrorAndReportState.createAccountErrorResult(StartupLogoAndAccountSupport.field_c, 20, 248));
    }

    public static void clearStaticReferences(boolean param0) {
        field_nb = null;
        field_qb = null;
        field_rb = null;
        field_lb = null;
        if (param0) {
          field_mb = (SpatialSoundEffect) null;
        }
        field_mb = null;
    }

    final static void startCampaignPlaySession(int param0) {
        int var1_int = 0;
        RawPcmStream var4 = null;
        RawPcmStream var5 = null;
        RawPcmStream var6 = null;
        RawPcmStream var7 = null;
        int var3 = CrazyCrystals.field_B;
        try {
          AlternateUsernameLoginCredentials.field_n = false;
          LevelLostScene.field_m = true;
          FriendlyFirePenalty.field_i = false;
          PlayerResultState.field_a = new PlayerLevelStatistics[3];
          for (var1_int = 0; var1_int < 3; var1_int++) {
            PlayerResultState.field_a[var1_int] = new PlayerLevelStatistics();
          }
          var4 = RawPcmStream.createForPlaybackRate(RasterClipSnapshot.field_a, 100, 0);
          var4.setLoopCount(-1);
          StandardContentDialog.field_db = new SpatialSoundEffect(var4);
          var5 = RawPcmStream.createForPlaybackRate(PlayerTileAnimation.field_c, 100, 0);
          var5.setLoopCount(-1);
          LoginPanel.field_N = new SpatialSoundEffect(var5);
          var6 = RawPcmStream.createForPlaybackRate(RasterStateSnapshot.field_h, 100, 0);
          var6.setLoopCount(-1);
          SaveResultsAndMembershipSupport.field_c = new SpatialSoundEffect(var6);
          var7 = RawPcmStream.createForPlaybackRate(TileInspectionEntry.field_c, 100, 0);
          var7.setLoopCount(-1);
          QuickChatAndSoundState.field_a = new SpatialSoundEffect(var7);
          NameSuggestionsPanel.field_F = SessionMenuAndScoreState.field_j;
          ValidationStatusIcon.field_F = WeightedLruCache.field_a;
          CheckboxRenderer.field_g = SaveResultsAndMembershipSupport.field_a;
          int var2 = 110 % ((param0 - 27) / 50);
          AdvanceLevelAfterTallyPhase.field_e = LevelProgressUpdate.field_h;
          LevelBoardSetup.resetAndStartCurrentLevel(-84, true, true);
          NetworkArchiveRequest.field_y = 0;
          FrontendMenu.field_c = true;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sa.T(" + param0 + ')');
        }
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, DelayedIncomingPacket.field_m, GuestAccountMenu.field_i, false, false);
        try {
          this.field_pb = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void showAccountCreationResult(int param0, boolean param1, AccountServiceResult param2) {
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = CrazyCrystals.field_B;
        try {
          this.field_sb = true;
          if (param2.success) {
            var4 = StartupProgressState.field_a;
          } else {
            if (null == param2.suggestions) {
              var4 = param2.message;
              if (param2.statusCode == 248) {
                if (!param1) {
                  QueuedKeyboardEvents.markAppletStartupCookie((byte) -62);
                }
                this.field_ob = true;
                var4 = StartupLogoAndAccountSupport.field_c;
              }
            } else {
              var4 = ResourceArchive.field_f;
              if (this.field_pb != null) {
                this.field_pb.onNameSuggestionsRefreshRequested(param0 ^ -21);
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), DelayedIncomingPacket.field_m, var4);
          if (param0 != -1) {
            return;
          }
          if (param2.success) {
            if (param2.field_f) {
              this.replaceContent((UiWidget) (new RegistrationAgreementPane(this)), (byte) -50);
              return;
            }
            var5.addListenerButton(FriendlyFirePenalty.field_j, (WidgetEventListener) (this), 39);
          } else {
            if (this.field_ob) {
              var5.addListenerButton(FriendlyFirePenalty.field_j, (WidgetEventListener) (this), 117);
            } else {
              if (param2.statusCode != 5) {
                var5.addActionButton(HighScoreAndQuickChatSupport.field_h, (byte) -124, -1);
              } else {
                var5.addActionButton(PacketBuffer.field_i, (byte) -124, 11);
                var5.addActionButton(ClientExceptionSupport.field_c, (byte) -124, 17);
              }
            }
            if (param2.statusCode != 3) {
              if (6 != param2.statusCode) {
                this.replaceContent((UiWidget) (var5), (byte) -50);
                return;
              }
              var5.addActionButton(ValidationStatusIcon.field_C, (byte) -124, 9);
            } else {
              var5.addActionButton(MenuControl.field_f, (byte) -124, 7);
            }
          }
          this.replaceContent((UiWidget) (var5), (byte) -50);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_33_0 = var4_ref;
          stackIn_33_1 = new StringBuilder().append("sa.U(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        if (this.field_ob) {
          LoginPanel.openLoginForm(-40, true, false);
          return;
        }
        try {
          MirrorTile.showReconnectDialogWithRetainedCredentials(108);
          this.closeDialog((byte) -121);
          int var6_int = 62 / ((param0 - 83) / 36);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sa.BA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_rb = "Click";
    }
}
