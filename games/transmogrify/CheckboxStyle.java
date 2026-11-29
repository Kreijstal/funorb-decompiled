/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxStyle implements WidgetRenderer {
    static String field_d;
    static PacketBuffer field_c;
    static int field_a;
    static long[] field_b;

    public final void paintWidget(int param0, int param1, boolean param2, byte param3, UiWidget param4) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        Sprite var8 = null;
        int var9 = 0;
        try {
          var6_int = param0 + param4.field_p;
          var7 = param1 + param4.field_n;
          PendingAchievementSubmission.drawBeveledWidgetBorder(var6_int, var7, 13612, param4.field_l, param4.field_h);
          var8 = UpdateServerConnector.field_b[1];
          if (param4 instanceof InteractiveWidget &&
            ((InteractiveWidget) (param4)).field_y) {
            var8.drawAdditive((param4.field_l - var8.field_r >> 1) + 1 + var6_int, 1 + (var7 + (param4.field_h - var8.field_s >> 1)), 256);
          }
          var9 = -113 / ((param3 - 51) / 47);
          if (param4.isFocused((byte) -109)) {
            DualLinkNode.drawClippedDottedRectangle(param4.field_l - 4, var6_int + 2, var7 + 2, (byte) -86, param4.field_h - 4);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("kd.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void drawGameScene(int param0, int param1) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        StringBuilder discarded$5 = null;
        int stackIn_55_0 = 0;
        String stackIn_55_1 = null;
        int stackIn_55_2 = 0;
        int stackIn_56_3 = 0;
        int stackIn_58_4;
        int stackIn_59_5 = 0;
        int stackIn_103_0;
        int stackIn_103_1;
        int stackIn_103_2;
        int stackIn_103_3;
        int stackIn_103_4;
        boolean stackIn_104_5 = false;
        int stackIn_106_0;
        int stackIn_106_1;
        int stackIn_106_2;
        int stackIn_106_3;
        int stackIn_106_4;
        boolean stackIn_107_5;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4_int = 0;
        Sprite var4 = null;
        Object var5_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        Object var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        AchievementUnlockEvent var15 = null;
        Sprite var16 = null;
        StringBuilder var17 = null;
        Object var8Lifetime1;
        Object var8Lifetime2;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8_intLifetime1;
        int var8_intLifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var10Lifetime1;
        int var10Lifetime2;
        var14 = Transmogrify.field_A ? 1 : 0;
        try {
          NameSuggestionsPanel.field_B.drawOpaque(0, param1);
          if (StartupResourceLoadStep.field_e == null ||
            !(StartupResourceLoadStep.field_e.length >= MusicPatchPcmStream.field_p.length())) {
            StartupResourceLoadStep.field_e = new int[MusicPatchPcmStream.field_p.length()];
          }
          var2_int = WordSubmissionController.field_a % 750;
          for (var3 = 0; var3 < StartupResourceLoadStep.field_e.length; var3++) {
            if (150 <= var2_int &&
              var2_int < 250) {
              StartupResourceLoadStep.field_e[var3] = (int)(5.0 * Math.sin((double)(var2_int - 250) / 5.0));
            } else {
              StartupResourceLoadStep.field_e[var3] = 0;
            }
            var2_int--;
            if (0 > var2_int) {
              var2_int += 750;
            }
          }
          var3Lifetime1 = OverlayFontSetup.field_a.stringWidth(MusicPatchPcmStream.field_p);
          OverlayFontSetup.field_a.setColours(10325023, -1);
          OverlayFontSetup.field_a.drawTextRunWithOffsets(MusicPatchPcmStream.field_p, 34 + (12 * AccountRegistrationPanel.field_K.field_n - var3Lifetime1 >> 1), param1 + ((-OverlayFontSetup.field_a.field_y + AccountRegistrationPanel.field_K.field_m - OverlayFontSetup.field_a.field_t >> 1) + 114 + OverlayFontSetup.field_a.field_y), (int[]) null, StartupResourceLoadStep.field_e);
          if (0 <= PendingAchievementSubmission.field_j &&
            3 > PendingAchievementSubmission.field_j) {
            var4_int = 10;
            var5_ref = null;
            if (PendingAchievementSubmission.field_j == 0) {
              var5_ref = FullscreenNoticeType.field_a + MouseInputHandler.field_c.field_h;
            }
            if (PendingAchievementSubmission.field_j == 1) {
              ValidationStatusWidget.captureIndexedTileSprite(1, 0, GameSessionSummary.field_p, WordSubmissionController.field_a);
              var4_int = var4_int + (SocketArchiveNetworkClient.field_s.field_m - OverlayFontSetup.field_a.field_y);
              var5_ref = FullscreenStatusDialog.field_W;
            }
            if (PendingAchievementSubmission.field_j == 2) {
              var5_ref = ProxySocketConnector.field_g;
            }
            if (var5_ref != null) {
              var6 = 4 + (OverlayFontSetup.field_a.field_t + OverlayFontSetup.field_a.field_y);
              var7 = OverlayFontSetup.field_a.lineCount((String) (var5_ref), 160) * var6;
              ArchiveSourceManager.drawNineSliceFrame(var4_int + 10 + var7, ModalDialog.field_B, -28018, 451, LeaderboardRequest.field_i + 237 + param1, 180);
              OverlayFontSetup.field_a.drawParagraph((String) (var5_ref), 461, LeaderboardRequest.field_i + 247 + param1, 160, var7, 0, -1, 1, 0, var6);
            }
          } else {
            if (StripedProgressWidget.field_F != null) {
              var16 = StripedProgressWidget.field_F[StartupMenuSupport.field_c[UpdateHandshakeAndSpriteResources.field_e]];
              var4 = var16;
              if (PendingAchievementSubmission.field_j == 3) {
                var5 = LeaderboardRequest.field_i + 413;
                var6 = 30 - (LeaderboardRequest.field_i * 30 - 3420) * (LeaderboardRequest.field_i - 114) / 12996;
                var4.draw(var5, var6 + (-var16.field_l + 480 - (var16.field_m - param1)));
              } else {
                var4.draw(413, param1 + (-var16.field_l + 480) - var16.field_m);
              }
            }
          }
          var17 = new StringBuilder(4);
          var5Lifetime1 = DialogTransitionState.field_c / 50;
          if (param0 <= 84) {
            CheckboxStyle.clearStaticReferences(1);
          }
          var6Lifetime1 = var5Lifetime1 / 60;
          var5Lifetime1 = var5Lifetime1 % 60;
          if (var6Lifetime1 <= 99) {
            discarded$0 = var17.append((char)(48 + var6Lifetime1 / 10));
            discarded$1 = var17.append((char)(var6Lifetime1 % 10 + 48));
            discarded$2 = var17.append(':');
            discarded$3 = var17.append((char)(var5Lifetime1 / 10 + 48));
            discarded$4 = var17.append((char)(var5Lifetime1 % 10 + 48));
          } else {
            discarded$5 = var17.append("****");
          }
          boolean decompiledFrameRemainder0 = true;
          IntrusiveNode.field_d.drawRightAligned(var17.toString(), 250, 333 + param1, 255, -1);
          var7Lifetime1 = BorderedTextFieldPainter.scoreSubmittedWord((byte) -111);
          if (WhirlpoolAndFullscreenPrompt.submittedWordCount != 10 && (!TintedButtonSprites.field_d ||
            2 != WhirlpoolAndFullscreenPrompt.submittedWordCount)) {
            if (var7Lifetime1 >= 0 &&
              Bzip2State.field_A >= 6) {
              if (TintedButtonSprites.field_d &&
                WhirlpoolAndFullscreenPrompt.submittedWordCount == 0 &&
                var7Lifetime1 > 0) {
                var8_int = 128 + (int)(Math.sin(3.141592653589793 * (double)WordSubmissionController.field_a / 50.0) * 64.0);
                ImageProducerRasterBuffer.drawAdditiveOuterGlow(param1 + 376, 264, (byte) 98, 164, 13, GuestPlayConfirmationForm.field_x.getBaseSpriteHeight(true) - 10, NetworkArchiveRequest.field_x, var8_int);
              }
              DialRenderer.drawTextButtonWithPointerHover(param1 + 376, SocketArchiveNetworkClient.field_z + var7Lifetime1, 39935, 16776867, 164, 16710412, 264, -10, 39935);
            } else {
              DialRenderer.drawTextButtonWithPointerHover(param1 + 376, ModalDialogHost.field_z, 39935, 8421504, 164, 8421504, 264, -10, 39935);
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (2 <= Bzip2State.field_A) {
              DialRenderer.drawTextButtonWithPointerHover(376 + param1, AccountRequestState.field_c, 39935, 16776867, 164, 16710412, 264, -10, 39935);
            } else {
              DialRenderer.drawTextButtonWithPointerHover(376 + param1, AccountRequestState.field_c, 39935, 8421504, 164, 8421504, 264, -10, 39935);
            }
          }
          stackIn_55_0 = param1 + 376;
          stackIn_55_1 = LeaderboardAndShuffleText.shuffleLabel;
          stackIn_55_2 = 16711680;
          if (Bzip2State.field_A != 6) {
            stackIn_56_3 = 8421504;
          } else {
            stackIn_56_3 = 16776867;
          }
          stackIn_58_4 = 108;
          if (Bzip2State.field_A != 6) {
            stackIn_59_5 = 8421504;
          } else {
            stackIn_59_5 = 16710412;
          }
          DialRenderer.drawTextButtonWithPointerHover(stackIn_55_0, stackIn_55_1, stackIn_55_2, stackIn_56_3, stackIn_58_4, stackIn_59_5, 134, -10, 16711680);
          if (3 != Bzip2State.field_A &&
            Bzip2State.field_A != 4) {
            if (Bzip2State.field_A == 0) {
              var8 = DirectByteStorage.field_f;
            } else {
              if (Bzip2State.field_A < 6) {
                var8 = OverlayTextAndLoginSupport.field_c;
              } else {
                var8 = AccountInputAndLoginState.field_g;
              }
            }
            SoundPlaybackNode.submissionRack.drawTilesInClipRegions(false, WordSubmissionController.field_a, 3, (int[][]) (var8), param1);
            DialogTransitionState.carryoverRack.drawTilesInClipRegions(false, WordSubmissionController.field_a, 3, (int[][]) (var8), param1);
            MusicPatch.newRack.drawTilesInClipRegions(false, WordSubmissionController.field_a, 3, (int[][]) (var8), param1);
            SoundPlaybackNode.submissionRack.drawTilesInClipRegions(true, WordSubmissionController.field_a, 3, (int[][]) (var8), param1);
            DialogTransitionState.carryoverRack.drawTilesInClipRegions(true, WordSubmissionController.field_a, 3, (int[][]) (var8), param1);
            MusicPatch.newRack.drawTilesInClipRegions(true, WordSubmissionController.field_a, 3, (int[][]) (var8), param1);
          } else {
            SoundPlaybackNode.submissionRack.drawTilesInClipRegions(false, WordSubmissionController.field_a, 3, ConnectionErrorAndDialogLayout.field_c, param1);
            MusicPatch.newRack.drawTilesInClipRegions(false, WordSubmissionController.field_a, 3, GameScenarioRepository.field_a, param1);
            SoundPlaybackNode.submissionRack.drawTilesInClipRegions(true, WordSubmissionController.field_a, 3, ConnectionErrorAndDialogLayout.field_c, param1);
            MusicPatch.newRack.drawTilesInClipRegions(true, WordSubmissionController.field_a, 3, GameScenarioRepository.field_a, param1);
          }
          if (0 == WhirlpoolAndFullscreenPrompt.submittedWordCount) {
            var8Lifetime1 = null;
            if (Bzip2State.field_A == 1) {
              var8Lifetime1 = LoginPacketAndOverlayResources.field_b[0];
            }
            if (2 == Bzip2State.field_A) {
              var8Lifetime1 = LoginPacketAndOverlayResources.field_b[1];
            }
            if (Bzip2State.field_A == 4) {
              var8Lifetime1 = LoginPacketAndOverlayResources.field_b[2];
            }
            if (var8Lifetime1 != null &&
              WordSubmissionController.field_a < 50) {
              var9 = ((Sprite) (var8Lifetime1)).field_n * (100 - 2 * WordSubmissionController.field_a) / 50;
              var10 = ((Sprite) (var8Lifetime1)).field_m * (-(2 * WordSubmissionController.field_a) + 100) / 50;
              ((Sprite) (var8Lifetime1)).drawScaled(-var9 + 640 >> 1, 480 - var10 >> 1, var9, var10);
            }
          }
          if (null != GameSessionSummary.field_d) {
            GameSessionSummary.field_d.draw(WordSubmissionController.field_a, param1, 1, 0);
          }
          if (WhirlpoolAndFullscreenPrompt.submittedWordCount > 0) {
            var8_intLifetime1 = GameSubmissionSupport.field_b % 58;
            for (var9Lifetime1 = 0; ImageProducerRasterBuffer.field_i.length > var9Lifetime1; var9Lifetime1++) {
              var10Lifetime1 = -var9Lifetime1 + var8_intLifetime1 >> 3;
              var11 = (ImageProducerRasterBuffer.field_i[var9Lifetime1] + 10 * (GameSubmissionSupport.field_b / 58)) % 187;
              var12 = var11 + 442;
              var13 = (WhirlpoolAndFullscreenPrompt.submittedWordCount - 1) * 12 + DraggableWidgetContainer.field_G[var9Lifetime1];
              if (var10Lifetime1 >= 0 &&
                var10Lifetime1 < 5) {
                DirectByteStorage.field_d[SpriteDecodeAndTextResources.field_f[var9Lifetime1] * 5 + var10Lifetime1].draw(var12, var13 + param1);
              }
            }
          }
          for (var8_intLifetime2 = 0; WhirlpoolAndFullscreenPrompt.submittedWordCount > var8_intLifetime2; var8_intLifetime2++) {
            OverlayFontSetup.field_a.drawRightAligned(var8_intLifetime2 + 1 + ". ", 464, 53 + (12 * var8_intLifetime2 + param1), 16711680, -1);
            OverlayFontSetup.field_a.drawString(IterableNodeHashTable.usedWords[var8_intLifetime2].toString(), 464, param1 + (12 * var8_intLifetime2 + 53), 16711680, -1);
            OverlayFontSetup.field_a.drawRightAligned(Integer.toString(IterableNodeHashTable.wordScores[var8_intLifetime2]), 627, param1 + 12 * var8_intLifetime2 + 53, 16711680, -1);
          }
          OverlayFontSetup.field_a.drawString(GameSessionSummary.varietyBonusLabel, 464, param1 + 173, 16711680, -1);
          OverlayFontSetup.field_a.drawRightAligned(Integer.toString(GameKeyHandler.field_c), 627, 173 + param1, 16711680, -1);
          if (WhirlpoolAndFullscreenPrompt.submittedWordCount == 10) {
            OverlayFontSetup.field_a.drawString(StartupLogoCompositor.timeBonusLabel, 464, 185 + param1, 16711680, -1);
            OverlayFontSetup.field_a.drawRightAligned(Integer.toString(DialogTransitionState.field_d), 627, 185 + param1, 16711680, -1);
          }
          OverlayFontSetup.field_a.drawString(ValidationStatusIcon.field_D, 464, 197 + param1, 16711680, -1);
          OverlayFontSetup.field_a.drawRightAligned(Integer.toString(TextLayoutAndTileSupport.totalScore), 627, 197 + param1, 16711680, -1);
          if (WordDictionary.field_e) {
            ArchiveSourceManager.drawNineSliceFrame(136, ModalDialog.field_B, -28018, 180, param1 + 88, 280);
            IntrusiveNode.field_d.drawParagraph(PendingServiceAcknowledgement.skipRoundPrompt, 190, param1 + 93, 260, 80, 0, -1, 1, 0, IntrusiveNode.field_d.field_y + 3);
            stackIn_103_0 = 65280;
            stackIn_103_1 = 80;
            stackIn_103_2 = 16776867;
            stackIn_103_3 = 16710412;
            stackIn_103_4 = param1 + 183;
            stackIn_104_5 = (0 == ContentTransitionDialog.field_S.field_d);
            GuestPlayConfirmationForm.drawTintedButtonWithLabel(stackIn_103_0, stackIn_103_1, stackIn_103_2, stackIn_103_3, stackIn_103_4, stackIn_104_5, ConnectionErrorAndDialogLayout.field_a, 224, 65280, (byte) -50);
            stackIn_106_0 = 16711680;
            stackIn_106_1 = 80;
            stackIn_106_2 = 16776867;
            stackIn_106_3 = 16710412;
            stackIn_106_4 = param1 + 183;
            stackIn_107_5 = (1 == ContentTransitionDialog.field_S.field_d);
            GuestPlayConfirmationForm.drawTintedButtonWithLabel(stackIn_106_0, stackIn_106_1, stackIn_106_2, stackIn_106_3, stackIn_106_4, stackIn_107_5, MusicPatchEnvelope.field_h, 336, 16711680, (byte) 111);
          }
          if (FullscreenStatusDialog.field_S) {
            IntrusiveNode.field_d.drawRightAligned("FPS: " + StartupLogoCompositor.field_a, 630, 30, 65535, -1);
            IntrusiveNode.field_d.drawRightAligned("LPS: " + LabeledWidgetContainer.field_y, 630, 60, 65535, -1);
          }
          var15 = (AchievementUnlockEvent) (CrossfadingMidiPcmStream.field_u.beginForward((byte) -95));
          var8Lifetime2 = var15;
          if (var8Lifetime2 != null) {
            var10Lifetime2 = ModalDialogHost.field_C;
            if (var10Lifetime2 < 80) {
              var9Lifetime2 = -32 + var10Lifetime2 / 2;
            } else {
              if (var10Lifetime2 >= 230) {
                var9Lifetime2 = -(var10Lifetime2 / 2) + 123;
              } else {
                var9Lifetime2 = 8;
              }
            }
            GuestPlayConfirmationForm.field_x.drawTintedButton(16776867, var9Lifetime2 - 5, 3, 56 + IntrusiveNode.field_d.stringWidth(IntrusiveDeque.field_a[var15.field_i]), 0, 16776867);
            AccountNameValidationResult.field_h[var15.field_i].drawQuarterSizeAveraged(8, var9Lifetime2);
            IntrusiveNode.field_d.drawString(IntrusiveDeque.field_a[var15.field_i], 48, var9Lifetime2 + IntrusiveNode.field_d.field_y, 0, -1);
          }
          var9Lifetime3 = SoftwareRasterizer.field_h[(2147483647 & PasswordFieldPainter.field_t) % SoftwareRasterizer.field_h.length];
          EmailFormatValidator.field_n = EmailFormatValidator.field_n - var9Lifetime3;
          DirectByteStorage.field_j = DirectByteStorage.field_j - var9Lifetime3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "kd.E(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        field_b = null;
        if (param0 > -58) {
          CheckboxStyle.clearStaticReferences(20);
        }
    }

    static {
        field_d = "Names cannot start or end with space or underscore";
        field_b = new long[32];
    }
}
