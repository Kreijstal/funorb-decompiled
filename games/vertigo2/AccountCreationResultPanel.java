/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private boolean field_ub;
    static String field_rb;
    private boolean field_nb;
    static AccountRequestState field_qb;
    static String field_sb;
    static GameplayScreen field_pb;
    private AccountRegistrationPanel field_tb;
    static int[][] field_ob;
    static String field_vb;

    final static byte[] readPackedByteArray(int param0, byte[] param1, int param2, BitPacketBuffer param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        byte[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          var4_int = param3.readBits((byte) -96, param2);
          if (var4_int == 0) {
            return null;
          }
          if (param1 == null ||
            param1.length != var4_int) {
            param1 = new byte[var4_int];
          }
          var5 = param3.readBits((byte) -118, 3);
          if (param0 != 12635) {
            field_qb = (AccountRequestState) null;
          }
          var6 = (byte)param3.readBits((byte) -101, 8);
          if (var5 <= 0) {
            for (var7 = 0; var7 < var4_int; var7++) {
              param1[var7] = (byte)var6;
            }
          } else {
            for (var7 = 0; var7 < var4_int; var7++) {
              param1[var7] = (byte)(param3.readBits((byte) -125, var5) + var6);
            }
          }
          stackIn_18_0 = (byte[]) (param1);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("oe.SB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_qb = null;
        field_sb = null;
        field_vb = null;
        field_pb = null;
        field_ob = (int[][]) null;
        if (param0 != 12705) {
          AccountCreationResultPanel.releaseDeclaredStaticReferences(83);
        }
        field_rb = null;
    }

    final static boolean isGameConnectionInActiveState(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 <= 59) {
          field_rb = (String) null;
        }
        stackIn_6_0 = (null != WeightedObjectCache.field_k) && (LinearRemapTextureFilter.field_I == ProxyAuthenticationRequiredException.field_d);
        return stackIn_6_0;
    }

    final void showAccountCreationConnectionFailure(int param0) {
        this.showAccountCreationResult(HashNoiseTextureFilter.createAccountErrorResult(248, true, DateInputWidget.field_J), true, -120);
        if (param0 != 16614) {
          AccountCreationResultPanel.isGameConnectionInActiveState(56);
        }
    }

    final boolean advanceDialogAnimation(int param0) {
        AccountServiceResult var2 = null;
        if (param0 != 17) {
          this.field_ub = false;
        }
        if (this.field_I &&
          !this.field_nb) {
          var2 = ViewportSizingController.pollAccountCreationResult(param0 ^ 17);
          if (var2 != null) {
            this.showAccountCreationResult(var2, false, param0 ^ -64);
          }
        }
        return super.advanceDialogAnimation(17);
    }

    private final void showAccountCreationResult(AccountServiceResult param0, boolean param1, int param2) {
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          this.field_nb = true;
          if (param2 >= -45) {
            field_pb = (GameplayScreen) null;
          }
          if (!param0.success) {
            if (param0.suggestions == null) {
              var4 = param0.message;
              if (param0.statusCode == 248) {
                if (!param1) {
                  MouseSnapshotSupport.markAccountAppletRestart(false);
                }
                this.field_ub = true;
                var4 = DateInputWidget.field_J;
              }
            } else {
              var4 = IsaacCipher.field_g;
              if (this.field_tb != null) {
                this.field_tb.onNameSuggestionsRefreshRequested(-4384);
              }
            }
          } else {
            var4 = ByteStorage.field_c;
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), VertexNormalAccumulator.field_a, var4);
          if (!param0.success) {
            if (!this.field_ub) {
              if (param0.statusCode != 5) {
                var5.addActionButton(CanvasInputAndMusicPatchSupport.field_f, -1, -61);
              } else {
                var5.addActionButton(HslAdjustmentTextureFilter.field_A, 11, -123);
                var5.addActionButton(RegistrationAndRespawnUi.field_b, 17, -50);
              }
            } else {
              var5.addListenerButton(CampaignScoreSubmission.field_x, (WidgetEventListener) (this), -116);
            }
            if (param0.statusCode == 3) {
              var5.addActionButton(PlayerAvatarRenderer.field_o, 7, -33);
            } else {
              if (param0.statusCode != 6) {
                this.replaceContent(false, var5);
                return;
              }
              var5.addActionButton(BumpLightingTextureFilter.field_H, 9, -26);
            }
          } else {
            if (param0.field_i) {
              this.replaceContent(false, new RegistrationAgreementPane(this));
              return;
            }
            var5.addListenerButton(CampaignScoreSubmission.field_x, (WidgetEventListener) (this), -110);
          }
          this.replaceContent(false, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_33_0 = var4_ref;
          stackIn_33_1 = new StringBuilder().append("oe.UA(");
          if (param0 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, VertexNormalAccumulator.field_a, DropTargetWidgetContainer.field_L, false, false);
        try {
          this.field_tb = param1;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "oe.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, byte param2, int param3, int param4) {
        if (this.field_ub) {
          DualLinkNodeDeque.showLoginPanel(true, false, 3);
          return;
        }
        try {
          ProgressMessageDialog.openInitialLoginProgress((byte) -127);
          this.closeDialog((byte) 57);
          int var6_int = 112 % ((-63 - param2) / 51);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "oe.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_rb = "TAB - hide chat temporarily";
        field_ob = (int[][]) null;
        field_sb = "Unpacking sound effects";
        field_qb = new AccountRequestState();
        field_vb = "Instructions";
    }
}
