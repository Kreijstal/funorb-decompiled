/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private boolean field_wb;
    private boolean field_vb;
    private AccountRegistrationPanel field_xb;
    static RgbSprite field_zb;
    static boolean field_ub;
    static long field_yb;

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, byte param4) {
        if (this.field_wb) {
          RoutefindingAndMeshBuckets.openAccountLoginForm(false, true, false);
          return;
        }
        try {
          ModalDialog.requestLoginAfterRegistration((byte) -25);
          this.closeDialog((byte) -5);
          int var6_int = 22 % ((param4 + 63) / 52);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "wg.E(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static void updateLogoMeshTransform(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = HostileSpawn.field_I ? 1 : 0;
        var2 = 0;
        var3 = StartupAudioAndSamplePlayback.field_e;
        if (var3 >= 5) {
          if (var3 >= 105) {
            if (var3 < 120) {
              var3 = 120 - var3;
              var2 = 8192 - var3 * (var3 * 8192) / 3300;
            }
          } else {
            var2 = (var3 * 16384 - 40960) / 220;
          }
        } else {
          var2 = 8192 * var3 * var3 / 1100;
        }
        if (param1 != -5878) {
          field_zb = (RgbSprite) null;
        }
        var4 = 1;
        var5 = 0;
        if (param0 == 3) {
          var4 = -1;
        }
        if (1 == param0) {
          var5 = 1;
        }
        if (param0 == 4) {
          var5 = 1;
          var4 = 1;
        }
        if (5 == param0) {
          var4 = -1;
          var5 = 1;
        }
        if (6 == param0) {
          var5 = -1;
          var4 = 1;
        }
        if (param0 == 7 ||
          param0 == 8) {
          var5 = -1;
          var4 = -1;
        }
        if (param0 == 11) {
          var4 = -1;
        }
        if (12 == param0) {
          var5 = -1;
          var4 = -1;
        }
        if (param0 == 13) {
          var5 = -1;
          var4 = 1;
        }
        if (14 == param0) {
          var5 = 1;
          var4 = -1;
        }
        if (param0 == 15) {
          var4 = 1;
          var5 = 1;
        }
        AccountTextAndPasswordRules.field_a = PendingScoreSubmission.buildFixedPointRotationMatrix(var5 * var2, var2 * var4, (byte) -79);
    }

    final static ClientContextException wrapClientException(Throwable param0, String param1) {
        ClientContextException var2 = null;
        if (param0 instanceof ClientContextException) {
          var2 = (ClientContextException) ((Object) param0);
          var2.field_a = var2.field_a + ' ' + param1;
        } else {
          var2 = new ClientContextException(param0, param1);
        }
        return var2;
    }

    public static void resetStaticState(boolean param0) {
        if (!param0) {
          field_ub = false;
        }
        field_zb = null;
    }

    final static String joinTextFragments(byte param0, CharSequence[] param1) {
        RuntimeException var2 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -21) {
            stackIn_4_0 = EditableTextField.joinTextRange((byte) 28, param1, 0, param1.length);
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("wg.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void showAccountCreationConnectionFailure(int param0) {
        this.showAccountCreationResult(BreachMissionScript.createAccountErrorResult(248, -10, ProgressMessageDialog.field_sb), true, true);
        if (param0 >= -60) {
          CharSequence[] var3 = (CharSequence[]) null;
          AccountCreationResultPanel.joinTextFragments((byte) -124, (CharSequence[]) null);
        }
    }

    final static int[] buildColorRamp(boolean param0, int param1, int param2) {
        int var10 = 0;
        int var11 = 0;
        int var12 = HostileSpawn.field_I ? 1 : 0;
        int[] var14 = new int[256];
        int[] var3 = var14;
        int var4 = (16713328 & param1) >> 16;
        int var5 = (65487 & param1) >> 8;
        if (!param0) {
          CharSequence[] var13 = (CharSequence[]) null;
          AccountCreationResultPanel.joinTextFragments((byte) -45, (CharSequence[]) null);
        }
        int var6 = param1 & 255;
        int var7 = (param2 & 16754703) >> 16;
        int var8 = (65393 & param2) >> 8;
        int var9 = 255 & param2;
        for (var10 = 0; var10 < 256; var10++) {
          var11 = -var10 + 256;
          var14[var10] = (var9 * var11 >> 8) + (var6 * var10 >> 8) + (((var4 * var10 >> 8) + (var7 * var11 >> 8) << 16) + ((var8 * var11 >> 8) + (var10 * var5 >> 8) << 8));
        }
        return var3;
    }

    final boolean advanceDialogAnimation(int param0) {
        AccountServiceResult var2 = null;
        if (param0 != 65393) {
          field_zb = (RgbSprite) null;
        }
        if (this.field_F &&
          !this.field_vb) {
          var2 = MeshFaceBucketsAndSoundEffects.pollAccountCreationResult(false);
          if (var2 != null) {
            this.showAccountCreationResult(var2, true, false);
          }
        }
        return super.advanceDialogAnimation(65393);
    }

    final static void writeIntegerArrayRequest(int param0, int param1) {
        if (param0 != -9420) {
          field_yb = -95L;
        }
        CipherPacketBuffer var2 = AccountRequestIdentifier.field_b;
        var2.writeCipheredByte(param0 + 28739, param1);
        var2.writeByte(90, 1);
        var2.writeByte(param0 ^ -9403, 2);
    }

    private final void showAccountCreationResult(AccountServiceResult param0, boolean param1, boolean param2) {
        boolean stackIn_4_1 = false;
        AccountRegistrationPanel stackIn_10_0 = null;
        boolean stackIn_11_1 = false;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          stackIn_4_1 = (param1);
          this.field_vb = stackIn_4_1;
          if (param0.success) {
            var4 = CheckboxWidget.field_J;
          } else {
            if (null == param0.suggestions) {
              var4 = param0.message;
              if (248 == param0.statusCode) {
                if (!param2) {
                  DirectByteStorage.setAppletStartupMarker(-125);
                }
                this.field_wb = true;
                var4 = ProgressMessageDialog.field_sb;
              }
            } else {
              var4 = AccountNameNormalizationSupport.field_f;
              if (null != this.field_xb) {
                stackIn_10_0 = this.field_xb;
                stackIn_11_1 = !(param1);
                ((AccountRegistrationPanel) (Object) stackIn_10_0).onNameSuggestionsRefreshRequested(stackIn_11_1);
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), ProgressDialog.field_eb, var4);
          if (!param0.success) {
            if (this.field_wb) {
              var5.addListenerButton((WidgetEventListener) (this), FullscreenNoticeType.field_e, 30);
            } else {
              if (param0.statusCode == 5) {
                var5.addActionButton(22770, 11, ModalDialogUiState.field_b);
                var5.addActionButton(22770, 17, AsyncUrlDownload.field_k);
              } else {
                var5.addActionButton(22770, -1, CredentialPayloadWriter.field_d);
              }
            }
            if (param0.statusCode != 3) {
              if (6 == param0.statusCode) {
                var5.addActionButton(22770, 9, ArchiveIndex.field_k);
              }
            } else {
              var5.addActionButton(22770, 7, LogoMesh.field_N);
            }
          } else {
            if (param0.field_c) {
              this.replaceContent(new RegistrationAgreementPane(this), (byte) 110);
              return;
            }
            var5.addListenerButton((WidgetEventListener) (this), FullscreenNoticeType.field_e, 30);
          }
          this.replaceContent(var5, (byte) 110);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_39_0 = var4_ref;
          stackIn_39_1 = new StringBuilder().append("wg.B(");
          if (param0 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, ProgressDialog.field_eb, AccountCreationProgress.field_a, false, false);
        try {
          this.field_xb = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "wg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
