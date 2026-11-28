/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static RgbSprite[] field_p;
    static int field_q;
    private String field_j;
    static int[] field_n;
    static volatile boolean field_o;
    private MatchingFieldValidator field_l;
    static int field_m;
    private boolean field_k;

    final LoginPacketWriter getValidationStatus(String param0, byte param1) {
        NameCheckRequest var3 = null;
        RuntimeException var3_ref = null;
        LoginPacketWriter stackIn_3_0 = null;
        LoginPacketWriter stackIn_7_0 = null;
        LoginPacketWriter stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_l.getValidationStatus(param0, param1) == MeshMaterial.field_e) {
            stackIn_3_0 = MeshMaterial.field_e;
            return stackIn_3_0;
          }
          if (!param0.equals(this.field_j)) {
            var3 = AccountNameRequests.getOrRequestNameCheck(param0, param1 - 150);
            if (!var3.isComplete(param1 ^ 990)) {
              stackIn_7_0 = MenuSelectionInput.field_c;
              return stackIn_7_0;
            }
            this.field_j = param0;
            this.field_k = var3.getResult(123);
          }
          if (this.field_k) {
            stackIn_12_0 = LoginScreenData.field_a;
          } else {
            stackIn_12_0 = MeshMaterial.field_e;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("cl.B(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void showLoginFailure(String param0, boolean param1, int param2) {
        int var3_int = 0;
        try {
          ClientReadinessChecks.field_c = false;
          if (!param1) {
            String var4 = (String) null;
            ConfirmedEmailAvailabilityValidator.showLoginFailure((String) null, false, -26);
          }
          LoginCredentials.field_b = false;
          if (null != BouncedownMenuEntry.field_a &&
            BouncedownMenuEntry.field_a.field_D) {
            var3_int = 1;
            if (8 == param2) {
              if (WidgetTheme.field_g) {
                param0 = DisplayNameSelectionPanel.field_J;
              } else {
                param0 = LoginScreenData.field_c;
              }
              param2 = 2;
              LoginFormResources.field_c.setAccountAndClearPassword(190, ArchiveLoadProgress.field_b);
            }
            if (param2 == 10) {
              DisplayNameSelectionFlow.showDisplayNameSelectionPanel(0);
              var3_int = 0;
            }
            if (var3_int != 0) {
              if (ClientReadinessChecks.field_c) {
                param0 = BufferedRandomAccessFile.replaceIndexedTextPlaceholders(StartupLogoRenderer.field_b, new String[]{param0}, (byte) -126);
              }
              if (LobbyReconnectController.field_f) {
                param0 = ModalDialogHost.field_B;
              }
              BouncedownMenuEntry.field_a.showResult(param0, 4210752, param2);
            }
            if (param2 != 256 &&
              10 != param2) {
              if (WidgetTheme.field_g) {
                return;
              }
              LoginFormResources.field_c.clearCredentials((byte) -100);
            }
          }
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "cl.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_n = null;
        field_p = null;
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_j = "";
        this.field_k = false;
        try {
          this.field_l = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "cl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getValidationMessage(String param0, byte param1) {
        RuntimeException var3 = null;
        String var4 = null;
        String stackIn_4_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -114) {
            var4 = (String) null;
            this.getValidationMessage((String) null, (byte) -81);
          }
          if (this.field_l.getValidationStatus(param0, (byte) 54) == MeshMaterial.field_e) {
            stackIn_4_0 = this.field_l.getValidationMessage(param0, (byte) -114);
            return stackIn_4_0;
          }
          if (this.getValidationStatus(param0, (byte) 54) != MeshMaterial.field_e) {
            return AsyncAssetDownload.field_g;
          }
          stackIn_8_0 = LabeledWidgetContainer.field_C;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("cl.C(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void handleQueuedServerDataPacket(boolean param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        PackedServerDataRequest var4 = null;
        int var4_int = 0;
        int var5 = 0;
        TaggedServerDataRequest var5_ref_jc = null;
        int[] var6 = null;
        int var8 = 0;
        CipherPacketBuffer var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var8 = Bounce.field_N;
        try {
          boolean decompiledFrameRemainder0 = true;
          var9 = TaggedServerDataRequest.field_g;
          var2 = var9.readUnsignedByte((byte) -118);
          var3 = var9.readUnsignedByte((byte) -113);
          if (0 == var2) {
            var4 = (PackedServerDataRequest) (AccountRequestState.field_d.beginForward((byte) -105));
            if (var4 == null) {
              ClientConnectionSupport.closeGameConnection((byte) 18);
              return;
            }
            var5 = -var9.position + LeaderboardQueries.field_d;
            var11 = var4.field_h;
            var10 = var11;
            var6 = var10;
            if (var5 > var11.length << 2) {
              var5 = var11.length << 2;
            }
            for (var7 = 0; var5 > var7; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var9.readUnsignedByte((byte) -125) << IntHashTable.bitwiseAnd(768, var7 << 8));
            }
            var4.unlink(2);
          } else {
            if (var2 == 1) {
              var4_int = var9.readSignedSmart(128);
              var5_ref_jc = (TaggedServerDataRequest) (IterableNodeHashTable.field_e.beginForward((byte) -53));
              while (var5_ref_jc != null) {
                if (var3 != var5_ref_jc.field_l ||
                  var5_ref_jc.field_j != var4_int) {
                  var5_ref_jc = (TaggedServerDataRequest) (IterableNodeHashTable.field_e.nextForward((byte) 90));
                  continue;
                }
                break;
              }
              if (var5_ref_jc == null) {
                ClientConnectionSupport.closeGameConnection((byte) 18);
                return;
              }
              var5_ref_jc.unlink(2);
              decompiledFrameRemainder0 = false;
            }
            else {
              ValidatedTextField.reportClientError((Throwable) null, (byte) 100, "LR1: " + ValidationStatusIcon.formatPacketDiagnostics(-114));
              ClientConnectionSupport.closeGameConnection((byte) 18);
            }
          }
          if (!param0) {
            return;
          }
          field_n = (int[]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "cl.A(" + param0 + ')');
        }
    }

    static {
        field_o = false;
    }
}
