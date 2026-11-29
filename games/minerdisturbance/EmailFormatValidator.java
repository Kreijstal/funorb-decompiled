/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static boolean field_i;

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(param1, 5) == CsvAndClientPacketSupport.field_d) {
            stackIn_3_0 = LoginCredentials.field_d;
            return stackIn_3_0;
          }
          var3_int = 9 % ((49 - param0) / 56);
          stackIn_5_0 = MineResultsProcessor.field_b;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("k.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final static void snapshotPointerInput(int param0) {
        Object var1 = null;
        Throwable decompiledCaughtException = null;
        Object var1_ref = null;
        var1_ref = TextHotspotBounds.field_y;
        synchronized (var1_ref) {
          CipherPacketBuffer.field_B = GuestPlayConfirmationForm.field_J;
          DirectByteStorage.field_c = DirectByteStorage.field_c + 1;
          RasterTargetSnapshot.field_w = SoundEffectPlayback.field_o;
          NodeHashTableIterator.field_e = DiskCacheWorker.field_a;
          field_i = DecodedSpriteFrames.field_d;
          DecodedSpriteFrames.field_d = false;
          ContentTransitionDialog.field_ab = ProxySocketConnector.field_n;
          TintedButtonRenderer.field_w = DualLinkNode.field_n;
          GameAppletShell.field_e = DiskArchiveRequest.field_G;
          if (param0 != 10525) {
            return;
          }
          ProxySocketConnector.field_n = 0;
        }
    }

    final static String getLoadingStatusMessage(int param0) {
        if (SavedDataReadRequest.field_u < 2) {
          return GrowableIntArray.field_f;
        }
        if (null != PacketBuffer.field_r) {
          if (!PacketBuffer.field_r.ensureIndexLoaded((byte) 107)) {
            return MineAudioAndAssetSupport.field_d;
          }
          return ProxySocketConnector.field_g;
        }
        if (!ArchiveLoadRequirement.field_i.ensureIndexLoaded((byte) 111)) {
          return HuffmanDecoder.field_d;
        }
        if (!ArchiveLoadRequirement.field_i.tryLoadGroupByName(false, "commonui")) {
          return ShowMinerAndLightAction.field_c + " - " + ArchiveLoadRequirement.field_i.getGroupLoadPercentByName("commonui", param0 + 22834) + "%";
        }
        if (!SoftwareMesh.field_r.ensureIndexLoaded((byte) 99)) {
          return GameCanvas.field_a;
        }
        if (!SoftwareMesh.field_r.tryLoadGroupByName(false, "commonui")) {
          return AccountDialogHostState.field_a + " - " + SoftwareMesh.field_r.getGroupLoadPercentByName("commonui", -121) + "%";
        }
        if (!StrongCacheValueEntry.field_C.ensureIndexLoaded((byte) 85)) {
          return FullscreenFocusCanvas.field_e;
        }
        if (!StrongCacheValueEntry.field_C.tryLoadAllGroups(-1)) {
          return LoginCredentialKind.field_f + " - " + StrongCacheValueEntry.field_C.getArchiveLoadPercent(-14858) + "%";
        }
        if (param0 == -22962) {
          return MineMenuBackdrop.field_d;
        }
        EmailFormatValidator.getLoadingStatusMessage(-76);
        return MineMenuBackdrop.field_d;
    }

    final MineHintAndSpriteState getValidationStatus(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_3_0 = 0;
        MineHintAndSpriteState stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_3_0 = (InteractiveLoginLauncher.validateEmailAddress(param0, -115) != null) ? 0 : 1;
          var3_int = stackIn_3_0;
          if (param1 != 5) {
            var4 = (String) null;
            this.getValidationStatus((String) null, -75);
          }
          if (var3_int != 0) {
            return BeveledFrameFactory.field_a;
          }
          stackIn_8_0 = CsvAndClientPacketSupport.field_d;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("k.D(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_i = false;
    }
}
