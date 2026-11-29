/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientAudioAndRenderSupport {
    static int field_b;
    static SpriteStateButton field_d;
    static String field_a;
    static String field_c;

    final static String readAppletSessionToken(byte param0) {
        if (param0 != -54) {
          ClientAudioAndRenderSupport.sampleFixedPointCosine(-112, 99);
        }
        return GameConnectionStage.field_h.readString(param0 ^ -54);
    }

    final static void setMasterVolumeFromLevel(int param0, int param1) {
        AudioVolumeAndLobbyText.field_b = param1;
        SpriteGeometry.field_q.setMasterVolume(64 * param1 / param0, (byte) -100);
    }

    final static RgbSprite[] buildDecodedRgbOrArgbSprites(byte param0) {
        int var2 = 0;
        int var6 = 0;
        int var7 = 0;
        RgbSprite[] var1;
        int var3;
        byte[] var5;
        int[] var6_ref_int__;
        int var8;
        byte[] var9;
        int[] var10;
        byte[] var11;
        int[] var13;
        byte[] var15;
        int[] var17;
        byte[] var21;
        int[] var22;
        var8 = Chess.field_G;
        var1 = new RgbSprite[SavedRasterState.field_n];
        for (var2 = 0; var2 < SavedRasterState.field_n; var2++) {
          var3 = SpriteDecodeAndDisplaySupport.field_c[var2] * ArchiveNetworkClient.field_b[var2];
          var21 = ChatAndSpriteState.field_d[var2];
          if (!FullscreenAndMenuSupport.field_c[var2]) {
            var10 = new int[var3];
            var22 = var10;
            for (var6 = 0; var3 > var6; var6++) {
              var10[var6] = AccountNameAvailabilityValidator.field_r[ChatContextAndLeaderboardSupport.bitwiseAnd((int) var21[var6], 255)];
            }
            var1[var2] = new RgbSprite(ChessReplayButton.field_p, MouseWheelInput.field_a, FrameAndChatAssets.field_a[var2], FullscreenFocusCanvas.field_c[var2], ArchiveNetworkClient.field_b[var2], SpriteDecodeAndDisplaySupport.field_c[var2], var22);
          } else {
            var15 = ViewportSizingController.field_y[var2];
            var11 = var15;
            var9 = var11;
            var5 = var9;
            var17 = new int[var3];
            var13 = var17;
            var6_ref_int__ = var13;
            for (var7 = 0; var3 > var7; var7++) {
              var6_ref_int__[var7] = DisplayNameSelectionPanel.bitwiseOr(ChatContextAndLeaderboardSupport.bitwiseAnd((int) var15[var7], 255) << 24, AccountNameAvailabilityValidator.field_r[ChatContextAndLeaderboardSupport.bitwiseAnd((int) var21[var7], 255)]);
            }
            var1[var2] = (RgbSprite) ((Object) new ArgbSprite(ChessReplayButton.field_p, MouseWheelInput.field_a, FrameAndChatAssets.field_a[var2], FullscreenFocusCanvas.field_c[var2], ArchiveNetworkClient.field_b[var2], SpriteDecodeAndDisplaySupport.field_c[var2], var17));
          }
        }
        if (param0 != 8) {
          ClientAudioAndRenderSupport.setMasterVolumeFromLevel(-16, 25);
        }
        ProgressDialog.clearDecodedSpriteWorkspace(4210752);
        return var1;
    }

    final static void applyMatchButtonStyle(int param0) {
        int var2 = Chess.field_G;
        PasswordLoginCredentials.field_d.field_C = true;
        if ((1 << MatchingFieldValidator.field_p.field_a & MatchingFieldValidator.field_p.field_B.field_m) != 0) {
          ModalDialogHost.field_R[9] = TextFieldFrameRenderer.field_A;
        } else {
          if (MatchingFieldValidator.field_p.field_B.field_m == 0) {
            PasswordLoginCredentials.field_d.field_C = false;
            ModalDialogHost.field_R[9] = PasswordValidationSupport.field_a;
          } else {
            ModalDialogHost.field_R[9] = UiWidget.field_x;
          }
        }
        if (param0 > -74) {
          return;
        }
        PasswordLoginCredentials.field_d.field_q = ModalDialogHost.field_R[9];
        WhirlpoolHasher.applyMatchButtonStyle(PasswordLoginCredentials.field_d, 0);
    }

    final static int sampleFixedPointCosine(int param0, int param1) {
        if (param1 != 255) {
          ClientAudioAndRenderSupport.applyMatchButtonStyle(-79);
        }
        param0 = param0 & 8191;
        if (4096 > param0) {
          return param0 >= 2048 ? -ArchiveSourceManager.field_b[-2048 + param0] : ArchiveSourceManager.field_b[-param0 + 2048];
        }
        return param0 < 6144 ? -ArchiveSourceManager.field_b[-param0 + 6144] : ArchiveSourceManager.field_b[param0 - 6144];
    }

    final static void dismissQuickChatHelpIfRequested(byte param0, boolean param1) {
        if (param0 >= -56) {
          return;
        }
        if (null != ChessReplayButton.field_x &&
          ChessReplayButton.field_x.shouldCloseQuickChatHelp(-23647, param1)) {
          ChessReplayButton.field_x = null;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != 9) {
          field_a = (String) null;
        }
        field_c = null;
        field_a = null;
    }

    static {
        field_a = "Accept";
        field_c = "To report a player, right-click on their name and select the option to report abuse.";
        field_b = 0;
    }
}
