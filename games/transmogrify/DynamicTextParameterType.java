/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DynamicTextParameterType {
    int field_b;
    static int field_a;
    int field_c;

    final static void resendQueuedScoreRequests(int param0, boolean param1) {
        int var3 = 0;
        PendingScoreSubmission var4 = null;
        LeaderboardRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          var4 = (PendingScoreSubmission) (SocketConnector.field_b.beginForward((byte) -95));
          while (var4 != null) {
            ScoreSubmissionPacketWriter.writeScoreSubmissionPacket(true, param0, var4);
            var4 = (PendingScoreSubmission) (SocketConnector.field_b.nextForward(true));
          }
          if (param1) {
            DynamicTextParameterType.resendQueuedScoreRequests(-55, false);
          }
          var5 = (LeaderboardRequest) (ArchiveAndClientRequestSupport.field_a.beginForward((byte) -95));
          while (var5 != null) {
            LoginCredentialType.writeLeaderboardRequest(param0, var5, -31995);
            var5 = (LeaderboardRequest) (ArchiveAndClientRequestSupport.field_a.nextForward(true));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "tf.B(" + param0 + ',' + param1 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void showGameOverlay(byte param0, boolean param1, int param2) {
        int stackIn_65_0 = 0;
        int stackIn_68_0 = 0;
        String[] stackIn_75_0 = null;
        int stackIn_75_1 = 0;
        String stackIn_76_2 = null;
        String[] stackIn_80_0 = null;
        int stackIn_80_1 = 0;
        int stackIn_80_2 = 0;
        int stackIn_80_3 = 0;
        String stackIn_83_2 = null;
        String stackIn_89_0 = null;
        boolean stackIn_89_1 = false;
        boolean stackIn_90_2 = false;
        int stackIn_113_0 = 0;
        int stackIn_114_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = Transmogrify.field_A ? 1 : 0;
        try {
          MusicPatchPcmStream.field_n = true;
          EmailValidationError.field_a = param2;
          if (EmailValidationError.field_a == 0) {
            var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, MouseInputHandler.field_b, GameKeyHandler.field_b, (byte) 110);
            var4 = 3 + var3_int;
            GameKeyHandler.field_a = new int[var4];
            AsyncUrlDownload.field_f = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              GameKeyHandler.field_a[var5] = -1;
            }
            AccountServiceResult.field_d = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              AsyncUrlDownload.field_f[var5] = PasswordFieldPainter.field_r[var5];
            }
            AsyncUrlDownload.field_f[-3 + var4] = "";
            AsyncUrlDownload.field_f[var4 - 2] = GameMenuScreen.field_g;
            GameKeyHandler.field_a[var4 - 2] = 0;
            AccountServiceResult.field_d[0] = 4;
            AsyncUrlDownload.field_f[var4 - 1] = MeshMaterial.field_a;
            GameKeyHandler.field_a[-1 + var4] = 1;
            AccountServiceResult.field_d[1] = 5;
          } else if (1 == EmailValidationError.field_a) {
            var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, MouseInputHandler.field_b, GameKeyHandler.field_b, (byte) -103);
            var4 = var3_int + 2;
            AsyncUrlDownload.field_f = new String[var4];
            GameKeyHandler.field_a = new int[var4];
            for (var5 = 0; var4 > var5; var5++) {
              GameKeyHandler.field_a[var5] = -1;
            }
            AccountServiceResult.field_d = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              AsyncUrlDownload.field_f[var5] = PasswordFieldPainter.field_r[var5];
            }
            AsyncUrlDownload.field_f[-2 + var4] = "";
            AsyncUrlDownload.field_f[var4 - 1] = MeshMaterial.field_a;
            GameKeyHandler.field_a[-1 + var4] = 0;
            AccountServiceResult.field_d[0] = 5;
          } else if (EmailValidationError.field_a != 2) {
            if (EmailValidationError.field_a == 3) {
              if (!ClientClockAndArchiveSupport.field_b.privilegedTasksEnabled) {
                var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, MusicPatchEnvelope.field_m, GameKeyHandler.field_b, (byte) -103);
              } else {
                var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, SoftwareMesh.field_x, GameKeyHandler.field_b, (byte) -118);
              }
              var4 = 2 + var3_int;
              GameKeyHandler.field_a = new int[var4];
              AsyncUrlDownload.field_f = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                GameKeyHandler.field_a[var5] = -1;
              }
              AccountServiceResult.field_d = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                AsyncUrlDownload.field_f[var5] = PasswordFieldPainter.field_r[var5];
              }
              AsyncUrlDownload.field_f[-2 + var4] = "";
              AsyncUrlDownload.field_f[-1 + var4] = MeshMaterial.field_a;
              GameKeyHandler.field_a[-1 + var4] = 0;
              AccountServiceResult.field_d[0] = 5;
            } else if (4 == EmailValidationError.field_a) {
              var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, WhirlpoolAndFullscreenPrompt.field_b, GameKeyHandler.field_b, (byte) -111);
              var4 = 2 + var3_int;
              AsyncUrlDownload.field_f = new String[var4];
              GameKeyHandler.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                GameKeyHandler.field_a[var5] = -1;
              }
              AccountServiceResult.field_d = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                AsyncUrlDownload.field_f[var5] = PasswordFieldPainter.field_r[var5];
              }
              AsyncUrlDownload.field_f[-2 + var4] = "";
              AsyncUrlDownload.field_f[-1 + var4] = MeshMaterial.field_a;
              GameKeyHandler.field_a[-1 + var4] = 0;
              AccountServiceResult.field_d[0] = 5;
            } else {
              if (5 != EmailValidationError.field_a) {
                throw new IllegalArgumentException();
              }
              var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, FullscreenFocusCanvas.field_e, GameKeyHandler.field_b, (byte) 71);
              var4 = 3 + var3_int;
              AsyncUrlDownload.field_f = new String[var4];
              GameKeyHandler.field_a = new int[var4];
              for (var5 = 0; var4 > var5; var5++) {
                GameKeyHandler.field_a[var5] = -1;
              }
              AccountServiceResult.field_d = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                AsyncUrlDownload.field_f[var5] = PasswordFieldPainter.field_r[var5];
              }
              AsyncUrlDownload.field_f[-3 + var4] = "";
              AsyncUrlDownload.field_f[var4 - 2] = HuffmanDecoder.field_a;
              GameKeyHandler.field_a[var4 - 2] = 0;
              AccountServiceResult.field_d[0] = 3;
              AsyncUrlDownload.field_f[-1 + var4] = MeshMaterial.field_a;
              GameKeyHandler.field_a[var4 - 1] = 1;
              AccountServiceResult.field_d[1] = 5;
            }
          } else {
            var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, SliderRenderer.substituteIndexedPlaceholders(PcmOutputWorker.field_c, new String[]{"<br><%0><br>"}, (byte) -53), GameKeyHandler.field_b, (byte) -80);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(PasswordFieldPainter.field_r[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            AlternateUsernameLoginCredentials.field_p = new String[var4];
            ArrayBlockSupport.copyObjectRange(PasswordFieldPainter.field_r, 0, AlternateUsernameLoginCredentials.field_p, 0, var4);
            LanguageLoadingAndAchievementSupport.field_a = new String[-1 + var3_int - var4];
            ArrayBlockSupport.copyObjectRange(PasswordFieldPainter.field_r, 1 + var4, LanguageLoadingAndAchievementSupport.field_a, 0, -1 + (var3_int - var4));
            var4 = -1;
            var3_int = MenuTheme.wrapTextToWidth(PasswordFieldPainter.field_r, AchievementNotice.field_m, SliderRenderer.substituteIndexedPlaceholders(ModalDialog.field_C, new String[]{"<br><%0><br>"}, (byte) -46), GameKeyHandler.field_b, (byte) 112);
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(PasswordFieldPainter.field_r[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            LoadingCanvasPresenter.field_i = new String[var4];
            ArrayBlockSupport.copyObjectRange(PasswordFieldPainter.field_r, 0, LoadingCanvasPresenter.field_i, 0, var4);
            LeaderboardAndShuffleText.field_d = new String[-1 + var3_int - var4];
            ArrayBlockSupport.copyObjectRange(PasswordFieldPainter.field_r, var4 + 1, LeaderboardAndShuffleText.field_d, 0, -1 - var4 + var3_int);
            if (LoadingCanvasPresenter.field_i.length <= AlternateUsernameLoginCredentials.field_p.length) {
              stackIn_65_0 = AlternateUsernameLoginCredentials.field_p.length;
            } else {
              stackIn_65_0 = LoadingCanvasPresenter.field_i.length;
            }
            var5 = stackIn_65_0;
            if (LanguageLoadingAndAchievementSupport.field_a.length >= LeaderboardAndShuffleText.field_d.length) {
              stackIn_68_0 = LanguageLoadingAndAchievementSupport.field_a.length;
            } else {
              stackIn_68_0 = LeaderboardAndShuffleText.field_d.length;
            }
            var6 = stackIn_68_0;
            var7 = var5 + 7 + var6;
            GameKeyHandler.field_a = new int[var7];
            AsyncUrlDownload.field_f = new String[var7];
            for (var8 = 0; var7 > var8; var8++) {
              GameKeyHandler.field_a[var8] = -1;
            }
            AccountServiceResult.field_d = new int[2];
            AsyncUrlDownload.field_f[0] = WidgetStateStyle.field_a;
            AsyncUrlDownload.field_f[1] = MidiNoteMask.field_i;
            GameKeyHandler.field_a[1] = 0;
            GameKeyHandler.field_a[3] = 1;
            AsyncUrlDownload.field_f[3] = EmailLoginCredentials.field_h;
            AccountServiceResult.field_d[0] = 5;
            AsyncUrlDownload.field_f[5] = "";
            AccountServiceResult.field_d[1] = 2;
            AsyncUrlDownload.field_f[4] = PendingAchievementProgressRequest.field_j;
            AsyncUrlDownload.field_f[2] = TextHotspotBounds.field_l;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_75_0 = AsyncUrlDownload.field_f;
              stackIn_75_1 = 6 + var8Lifetime2;
              if (-var5 + LoadingCanvasPresenter.field_i.length + var8Lifetime2 >= 0) {
                stackIn_76_2 = LoadingCanvasPresenter.field_i[-var5 + (var8Lifetime2 + LoadingCanvasPresenter.field_i.length)];
              } else {
                stackIn_76_2 = "";
              }
              stackIn_75_0[stackIn_75_1] = stackIn_76_2;
            }
            AsyncUrlDownload.field_f[6 + var5] = null;
            GameKeyHandler.field_a[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_80_0 = AsyncUrlDownload.field_f;
              stackIn_80_1 = 7 - (-var5 - var8Lifetime3);
              stackIn_80_2 = ~LeaderboardAndShuffleText.field_d.length;
              stackIn_80_3 = ~var8Lifetime3;
              if (stackIn_80_2 >= stackIn_80_3) {
                stackIn_83_2 = "";
              } else {
                stackIn_83_2 = LeaderboardAndShuffleText.field_d[var8Lifetime3];
              }
              stackIn_80_0[stackIn_80_1] = stackIn_83_2;
            }
            RasterClipAndTutorialResources.field_c = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          }
          SecondaryLinkDeque.field_c.field_a = AccountServiceResult.field_d.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < AsyncUrlDownload.field_f.length; var4Lifetime1++) {
            stackIn_89_0 = AsyncUrlDownload.field_f[var4Lifetime1];
            stackIn_89_1 = false;
            stackIn_90_2 = !(0 > GameKeyHandler.field_a[var4Lifetime1]);
            var5Lifetime1 = OverlayTextAndClientControls.measureOverlayText(stackIn_89_0, stackIn_89_1, stackIn_90_2);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (EmailValidationError.field_a == 2) {
            var10 = AlternateUsernameLoginCredentials.field_p;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var10.length > var5Lifetime2; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = OverlayTextAndClientControls.measureOverlayText(var11, false, false);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = LanguageLoadingAndAchievementSupport.field_a;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = OverlayTextAndClientControls.measureOverlayText(var12, false, false);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          SoundPlaybackAndDrawingState.field_b = MidiNoteMask.field_j - (var3_intLifetime1 >> 1);
          ProxyAuthenticationRequiredException.field_a = MidiNoteMask.field_j - (-var3_intLifetime1 + (var3_intLifetime1 >> 1));
          DisplayNameAndSessionState.field_d = (DialogMessagePane.field_D + PendingAchievementSubmission.field_o << 1) * SecondaryLinkDeque.field_c.field_a;
          for (var4Lifetime2 = 0; var4Lifetime2 < AsyncUrlDownload.field_f.length; var4Lifetime2++) {
            stackIn_113_0 = DisplayNameAndSessionState.field_d;
            if (GameKeyHandler.field_a[var4Lifetime2] >= 0) {
              stackIn_114_1 = ClientConnectionState.field_c;
            } else {
              stackIn_114_1 = SingleChildWidgetContainer.field_x;
            }
            DisplayNameAndSessionState.field_d = stackIn_113_0 + stackIn_114_1;
          }
          ActionButtonRenderer.field_u = -(DisplayNameAndSessionState.field_d >> 1) + AccountInputAndLoginState.field_j;
          if (param0 <= 33) {
            return;
          }
          SoundEffectsAndDateLabels.field_c = new int[AsyncUrlDownload.field_f.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = ActionButtonRenderer.field_u;
          while (AsyncUrlDownload.field_f.length > var4Lifetime3) {
            var6Lifetime1 = GameKeyHandler.field_a[var4Lifetime3];
            if (var6Lifetime1 >= 0) {
              var7Lifetime2 = OverlayTextAndClientControls.measureOverlayText(AsyncUrlDownload.field_f[var4Lifetime3], false, true);
              var5Lifetime3 = var5Lifetime3 + DialogMessagePane.field_D;
              var8Lifetime1 = -(var7Lifetime2 >> 1) + MidiNoteMask.field_j;
              SoundEffectsAndDateLabels.field_c[var4Lifetime3] = new int[4];
              SoundEffectsAndDateLabels.field_c[var4Lifetime3][0] = var8Lifetime1 - EmailFormatValidator.field_m;
              SoundEffectsAndDateLabels.field_c[var4Lifetime3][1] = var5Lifetime3;
              SoundEffectsAndDateLabels.field_c[var4Lifetime3][2] = (EmailFormatValidator.field_m << 1) + var7Lifetime2;
              var5Lifetime3 = var5Lifetime3 + (DialogMessagePane.field_D + (PendingAchievementSubmission.field_o << 1) + ClientConnectionState.field_c);
              SoundEffectsAndDateLabels.field_c[var4Lifetime3][3] = ClientConnectionState.field_c + (PendingAchievementSubmission.field_o << 1);
            } else {
              var5Lifetime3 = var5Lifetime3 + SingleChildWidgetContainer.field_x;
            }
            var4Lifetime3++;
          }
          if (EmailValidationError.field_a != 2) {
            SecondaryLinkDeque.field_c.resetSelection(IntrusiveDequeIterator.findOverlayItemAtPoint(196077633, PacketBuffer.field_j, SecondaryLinkDeque.field_a), 0, (byte) -104, param1);
          } else {
            SecondaryLinkDeque.field_c.resetSelection(-1, -1, (byte) 124, param1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var3), "tf.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    DynamicTextParameterType(int param0, int param1, int param2, int param3) {
        this.field_c = param0;
        this.field_b = param3;
    }

    static {
    }
}
