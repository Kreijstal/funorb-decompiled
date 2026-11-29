/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClearFluidEditorTool implements MineEditorAction {
    static boolean field_b;
    static Sprite[][] field_c;
    static int[] field_a;
    static String field_d;

    final static boolean isLoginCheckPending(byte param0) {
        int var1 = -108 / ((-67 - param0) / 51);
        return !PcmResampler.field_f.isComplete(0) ? true : false;
    }

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          field_b = true;
        }
        PlaceGoldOreEditorTool.field_a = 3;
        AccountTextSupport.field_e = 0;
    }

    final static Sprite[] buildDecodedRgbSpriteFrames(int param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = MinerDisturbance.field_ab;
        Sprite[] var1 = new Sprite[BeveledFrameFactory.field_d];
        for (var2 = 0; BeveledFrameFactory.field_d > var2; var2++) {
          var3 = MusicPatchEnvelope.field_e[var2] * SpriteDecodeWidths.field_b[var2];
          var4 = ClientException.field_b[var2];
          var5 = new int[var3];
          for (var6 = 0; var3 > var6; var6++) {
            var5[var6] = SavedDataReadRequest.field_p[MineResultsProcessor.bitwiseAnd((int) var4[var6], 255)];
          }
          var1[var2] = new Sprite(AccountTextInput.field_c, SpriteAndAccountValidationState.field_a, QuickChatParameterType.field_d[var2], EmailLoginCredentials.field_e[var2], SpriteDecodeWidths.field_b[var2], MusicPatchEnvelope.field_e[var2], var5);
        }
        if (param0 > -27) {
          ClearFluidEditorTool.buildDecodedRgbSpriteFrames(-122);
        }
        LoginCredentialKind.clearSpriteDecodeBuffers((byte) 96);
        return var1;
    }

    final static void drawStartupScreenToCanvas(int param0, java.awt.Canvas param1, boolean param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = MinerDisturbance.field_ab;
        try {
          if (SavedDataReadRequest.field_u >= 10) {
            if (UiWidget.hasStartupIntroFinished(-63)) {
              if (ClientStartupState.field_b != 0) {
                IsaacRandom.drawLoadingOverlayToCanvas(-752960408, param1);
              } else {
                ArchiveIndex.drawDialogBackdrop(false, -47, param2);
                LoginPanel.drawRasterToCanvas(param1, 0, 0, 310);
              }
            } else {
              SoftwareRasterizer.clearRaster();
              GzipDecompressor.drawStartupLogoAnimation(10853, 320, 240);
              LoginPanel.drawRasterToCanvas(param1, 0, 0, 310);
            }
          } else {
            var3_int = 0;
            if (FullscreenStatusDialog.field_cb) {
              FullscreenStatusDialog.field_cb = false;
              var3_int = 1;
            }
            MinerDisturbance.drawStartupProgressBar(WhirlpoolHasher.field_j, (byte) 36, EmailFormatValidator.getLoadingStatusMessage(-22962), var3_int != 0, PlaceWalrusEditorTool.getClientLoadingPercent(-105));
          }
          if (param0 != 240) {
            field_d = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("wc.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = 98 % ((param0 + 33) / 62);
        return "Clear All Fluid";
    }

    final static void compactFaceDepthBuckets(byte param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = MinerDisturbance.field_ab;
        try {
          var1_int = TextLineMetrics.field_e[0];
          for (var2 = 1; var2 < TextLineMetrics.field_e.length; var2++) {
            var3 = TextLineMetrics.field_e[var2];
            ArrayBlockSupport.copyIntRange(IntrusiveDeque.field_d, var2 << 4, IntrusiveDeque.field_d, var1_int, var3);
            var1_int = var1_int + var3;
          }
          if (param0 != -29) {
            field_a = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "wc.H(" + param0 + ')');
        }
    }

    public static void clearMineBackgroundAssets(int param0) {
        field_d = null;
        field_c = (Sprite[][]) null;
        if (param0 != 0) {
          ClearFluidEditorTool.isStartupReadinessCheckEnabled(false);
        }
        field_a = null;
    }

    final static boolean isStartupReadinessCheckEnabled(boolean param0) {
        if (param0) {
          return false;
        }
        return true;
    }

    static {
        field_a = new int[8192];
        field_c = new Sprite[2][];
        field_b = false;
        field_d = "This pre-dug shaft is a must-have for the lazy miner. Simply take the shortest route to the bottom of the volcano and beat your friends to the loot.";
    }
}
