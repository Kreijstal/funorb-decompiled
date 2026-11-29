/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class RasterStateSnapshot extends IntrusiveNode {
    int field_p;
    int field_k;
    int field_m;
    static String field_l;
    int field_h;
    static String field_i;
    static int field_j;
    int field_g;
    int[] field_o;
    int field_n;

    final static void openAppletRelativePage(java.applet.Applet param0, int param1, String param2) {
        try {
          java.net.URL var3 = null;
          String var4 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            try {
              if (param1 != 6) {
                var4 = (String) null;
                RasterStateSnapshot.openAppletRelativePage((java.applet.Applet) null, 40, (String) null);
              }
              var3 = new java.net.URL(param0.getCodeBase(), param2);
              var3 = NameSuggestionsPanel.applyAppletSessionSettingsToUrl(param0, (byte) -118, var3);
              ViewportSizingController.openExternalUrl((byte) 68, param0, true, var3.toString());
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = (Exception) (Object) decompiledCaughtException;
              var3_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var3_ref2;
            stackIn_8_1 = new StringBuilder().append("ia.D(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void captureRasterState(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int[] param7) {
        try {
          this.field_m = param2;
          this.field_o = param7;
          this.field_p = param1;
          if (param6 != 6) {
            RasterStateSnapshot.tickGameAndProcessTileInput(81);
          }
          this.field_g = param5;
          this.field_k = param3;
          this.field_n = param0;
          this.field_h = param4;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ia.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ')');
        }
    }

    final static void tickGameAndProcessTileInput(int param0) {
        int fieldTemp$0 = 0;
        LetterTile dupTemp$1 = null;
        LetterTile dupTemp$2 = null;
        int stackIn_23_0 = 0;
        int stackIn_32_0 = 0;
        int stackIn_112_0 = 0;
        LetterTile stackIn_151_0 = null;
        boolean stackIn_152_1 = false;
        LetterTile stackIn_157_0 = null;
        boolean stackIn_158_1 = false;
        boolean stackIn_205_0 = false;
        int stackIn_216_0 = 0;
        Object stackIn_334_0 = null;
        LetterTile stackIn_334_1 = null;
        LetterTile stackIn_375_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        MusicTrack var2 = null;
        MusicTrack var3 = null;
        int var4 = 0;
        LetterTile var4_ref_sj = null;
        TileRack var4_ref_j = null;
        int var5 = 0;
        Object var5_ref = null;
        int var6 = 0;
        TileRack var6_ref_j = null;
        Object var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        TileRack var13 = null;
        LetterTile[] var14 = null;
        LetterTile var15 = null;
        LetterTile[] var16 = null;
        LetterTile var17 = null;
        LetterTile[] var18 = null;
        LetterTile var19 = null;
        LetterTile[] var21 = null;
        LetterTile var22 = null;
        LetterTile[] var23 = null;
        LetterTile var24 = null;
        LetterTile var25 = null;
        LetterTile var26 = null;
        String var27 = null;
        LetterTile var28 = null;
        char[] var31 = null;
        Object var5_refLifetime1;
        Object var7Lifetime1;
        LetterTile var26Lifetime1;
        LetterTile var28Lifetime1;
        LetterTile var28Lifetime2;
        LetterTile var26Lifetime2;
        LetterTile var28Lifetime2Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var8Lifetime1;
        int var10Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var5Lifetime2;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var8Lifetime2;
        int var4Lifetime1Lifetime1;
        int var4Lifetime1Lifetime2;
        int var5Lifetime1Lifetime1;
        var11 = Transmogrify.field_A ? 1 : 0;
        try {
          DirectByteStorage.field_j = DirectByteStorage.field_j + 1;
          QueuedPayloadRequest.field_l = QueuedPayloadRequest.field_l + 1;
          SecondaryNodeDeque.field_g = TextLayoutAndTileSupport.totalScore;
          PasswordFieldPainter.field_t = PasswordFieldPainter.field_t + GuestPlayConfirmationForm.field_B;
          EmailFormatValidator.field_n = EmailFormatValidator.field_n + 1;
          LoginFieldValue.advanceTileAnimations(95);
          if (CrossfadingMidiPcmStream.field_u.beginForward((byte) -95) != null) {
            fieldTemp$0 = ModalDialogHost.field_C + 1;
            ModalDialogHost.field_C = ModalDialogHost.field_C + 1;
            if (fieldTemp$0 == 335) {
              ModalDialogHost.field_C = 0;
              CrossfadingMidiPcmStream.field_u.removeFirst(-94);
            }
          }
          if (!TintedButtonSprites.field_d) {
            LanguageLoadingAndAchievementSupport.advanceBackgroundAnimation(39);
          }
          if (param0 < 22) {
            field_l = (String) null;
          }
          if ((WhirlpoolAndFullscreenPrompt.submittedWordCount != 0 ||
            !(6 > Bzip2State.field_A)) &&
            (!(WhirlpoolAndFullscreenPrompt.submittedWordCount >= 2) ||
            !TintedButtonSprites.field_d &&
            !(WhirlpoolAndFullscreenPrompt.submittedWordCount >= 10))) {
            DialogTransitionState.field_c = DialogTransitionState.field_c + 1;
          }
          GameSubmissionSupport.field_b = GameSubmissionSupport.field_b + 1;
          if (!TintedButtonSprites.field_d ||
            WhirlpoolAndFullscreenPrompt.submittedWordCount != 2) {
            WordSubmissionController.field_a = WordSubmissionController.field_a + 1;
          }
          DropTargetWidgetContainer.field_z = DropTargetWidgetContainer.field_z - 1;
          stackIn_23_0 = (!MouseWheelInput.field_b) ? 0 : 1;
          var1_int = stackIn_23_0;
          if (StartupLogoCompositor.field_c != null &&
            !StartupLogoCompositor.field_c.field_c) {
            var1_int = 1;
          }
          if (var1_int == 0) {
            stackIn_32_0 = (!TintedButtonSprites.field_d) ? 1 : 7;
            QuickChatAndAccountPrompts.field_d = stackIn_32_0;
            return;
          }
          var2 = ClientErrorReporter.field_e;
          if (WhirlpoolAndFullscreenPrompt.submittedWordCount < 3) {
            var3 = AlternateUsernameLoginCredentials.field_u[1];
          } else {
            if (WhirlpoolAndFullscreenPrompt.submittedWordCount >= 6) {
              if (WhirlpoolAndFullscreenPrompt.submittedWordCount >= 9) {
                if (WhirlpoolAndFullscreenPrompt.submittedWordCount >= 10) {
                  var3 = AlternateUsernameLoginCredentials.field_u[6];
                } else {
                  var3 = AlternateUsernameLoginCredentials.field_u[4];
                }
              } else {
                var3 = AlternateUsernameLoginCredentials.field_u[3];
              }
            } else {
              var3 = AlternateUsernameLoginCredentials.field_u[2];
            }
          }
          if (var2 == null) {
            MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, true, var3);
          } else {
            if (var2 != var3 &&
              var3 != AlternateUsernameLoginCredentials.field_u[6] &&
              var2 != AlternateUsernameLoginCredentials.field_u[5]) {
              MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, false, AlternateUsernameLoginCredentials.field_u[5]);
            }
          }
          if (Bzip2State.field_A < 6) {
            boolean decompiledFrameRemainder1 = true;
            if (0 <= PendingAchievementSubmission.field_j) {
              if (-1 + WhirlpoolAndFullscreenPrompt.submittedWordCount != PendingAchievementSubmission.field_j &&
                !OverlayTextAndLoginSupport.field_a) {
                if (!(LeaderboardRequest.field_i <= 0)) {
                  LeaderboardRequest.field_i = LeaderboardRequest.field_i - 10;
                }
                decompiledFrameRemainder1 = false;
              }
              else {
                LeaderboardRequest.field_i = LeaderboardRequest.field_i + 10;
                if (237 + LeaderboardRequest.field_i >= 480) {
                  OverlayTextAndLoginSupport.field_a = false;
                  PendingAchievementSubmission.field_j = PendingAchievementSubmission.field_j + 1;
                }
              }
            }
            if (Bzip2State.field_A == 0) {
              var4 = 1;
              var23 = MusicPatch.newRack.tiles;
              var6 = 0;
              scanLoop1: while (true) {
                if (var23.length > var6) {
                  var24 = var23[var6];
                  if (var24 != null) {
                    if (var24.y != var24.destinationY) {
                      var4 = 0;
                      break scanLoop1;
                    }
                    if (var24.destinationY == 247) {
                      var4 = 0;
                      var24.destinationY = var24.destinationY + AccountRegistrationPanel.field_K.field_m;
                      break scanLoop1;
                    }
                  }
                  var6++;
                  continue;
                }
                break;
              }
              if (var4 == 0) {
                return;
              }
              Bzip2State.field_A = 1;
              return;
            }
            if (Bzip2State.field_A == 1) {
              var4Lifetime2 = 1;
              var14 = DialogTransitionState.carryoverRack.tiles;
              var6Lifetime2 = 0;
              scanLoop2: while (true) {
                if (var6Lifetime2 < var14.length) {
                  var15 = var14[var6Lifetime2];
                  if (var15 != null) {
                    if (var15.destinationY != var15.y) {
                      var4Lifetime2 = 0;
                      break scanLoop2;
                    }
                    if (var15.destinationY == 190) {
                      var15.destinationY = var15.destinationY + AccountRegistrationPanel.field_K.field_m;
                      var4Lifetime2 = 0;
                      break scanLoop2;
                    }
                  }
                  var6Lifetime2++;
                  continue;
                }
                break;
              }
              if (0 == WhirlpoolAndFullscreenPrompt.submittedWordCount) {
                if (WordSubmissionController.field_a < 50) {
                  var4Lifetime2 = 0;
                } else {
                  if (var4Lifetime2 != 0) {
                    WordSubmissionController.field_a = 0;
                  }
                }
              }
              if (var4Lifetime2 == 0) {
                return;
              }
              Bzip2State.field_A = 2;
              return;
            }
            if (2 == Bzip2State.field_A) {
              if (WhirlpoolAndFullscreenPrompt.submittedWordCount != 10 && (!TintedButtonSprites.field_d ||
                2 != WhirlpoolAndFullscreenPrompt.submittedWordCount)) {
                var4Lifetime3 = 1;
                var16 = SoundPlaybackNode.submissionRack.tiles;
                var6Lifetime3 = 0;
                scanLoop3: while (true) {
                  if (var6Lifetime3 < var16.length) {
                    var17 = var16[var6Lifetime3];
                    if (var17 != null) {
                      if (var17.y != var17.destinationY) {
                        var4Lifetime3 = 0;
                        break scanLoop3;
                      }
                      if (var17.destinationY == 114) {
                        var4Lifetime3 = 0;
                        var17.destinationY = 190;
                        break scanLoop3;
                      }
                    }
                    var6Lifetime3++;
                    continue;
                  }
                  break;
                }
                if (WhirlpoolAndFullscreenPrompt.submittedWordCount == 0) {
                  if (WordSubmissionController.field_a < 50) {
                    var4Lifetime3 = 0;
                  } else {
                    if (var4Lifetime3 != 0) {
                      WordSubmissionController.field_a = 0;
                    }
                  }
                }
                if (var4Lifetime3 == 0) {
                  return;
                }
                Bzip2State.field_A = 3;
                return;
              }
              var4Lifetime3 = 0;
              while (NamedSpriteLoader.pollKeyEvent(-128)) {
                if (ClientExceptionFactory.field_d == 13 ||
                  84 == ClientExceptionFactory.field_d) {
                  var4Lifetime3 = 1;
                }
                if (13 != ClientExceptionFactory.field_d) {
                  continue;
                }
                if (!TintedButtonSprites.field_d) {
                  continue;
                }
                QuickChatAndAccountPrompts.field_d = 0;
                return;
              }
              if (1 == DisplayNameAndMenuLayout.field_d &&
                TextLineMetrics.field_b >= 264 &&
                TextLineMetrics.field_b < 428 &&
                LoginCredentialType.field_c >= 376 &&
                LoginCredentialType.field_c < 407) {
                var4Lifetime3 = 1;
              }
              if (1000 <= WordSubmissionController.field_a) {
                var4Lifetime3 = 1;
              }
              if (var4Lifetime3 != 0) {
                if (!TintedButtonSprites.field_d) {
                  if (!IntrusiveDeque.isInteractiveLoginEnabled((byte) 97)) {
                    stackIn_112_0 = (0 != StrongCacheEntry.field_u) ? 6 : 2;
                    QuickChatAndAccountPrompts.field_d = stackIn_112_0;
                  } else {
                    QuickChatAndAccountPrompts.field_d = 5;
                  }
                } else {
                  TintedButtonSprites.field_d = false;
                  OverlayTextAndLoginSupport.field_a = true;
                }
              }
              return;
            }
            if (3 != Bzip2State.field_A) {
              if (4 == Bzip2State.field_A) {
                var4Lifetime4 = 1;
                var21 = MusicPatch.newRack.tiles;
                var6Lifetime4 = 0;
                scanLoop4: while (true) {
                  if (var21.length > var6Lifetime4) {
                    var22 = var21[var6Lifetime4];
                    if (var22 != null) {
                      if (var22.destinationY != var22.y) {
                        var4Lifetime4 = 0;
                        break scanLoop4;
                      }
                      if (var22.destinationY != 247) {
                        var22.destinationY = 247;
                        var4Lifetime4 = 0;
                        break scanLoop4;
                      }
                    }
                    var6Lifetime4++;
                    continue;
                  }
                  break;
                }
                if (WhirlpoolAndFullscreenPrompt.submittedWordCount == 0) {
                  if (WordSubmissionController.field_a < 50) {
                    var4Lifetime4 = 0;
                  } else {
                    if (var4Lifetime4 != 0) {
                      WordSubmissionController.field_a = 0;
                    }
                  }
                }
                if (var4Lifetime4 == 0) {
                  return;
                }
                Bzip2State.field_A = 5;
                return;
              }
              if (Bzip2State.field_A == 5) {
                var13 = DialogTransitionState.carryoverRack;
                var4_ref_j = var13;
                DialogTransitionState.carryoverRack = SoundPlaybackNode.submissionRack;
                DialogTransitionState.carryoverRack.originX = 34;
                SoundPlaybackNode.submissionRack = var13;
                DialogTransitionState.carryoverRack.originY = 190;
                Bzip2State.field_A = 6;
                SoundPlaybackNode.submissionRack.originY = 114;
                if (PendingAchievementSubmission.field_j == 3) {
                  PendingAchievementSubmission.field_j = PendingAchievementSubmission.field_j + 1;
                }
                SoundPlaybackNode.submissionRack.originX = 34;
              }
            } else {
              DialogTransitionState.carryoverRack.clear(true);
              MusicPatch.newRack.clear(true);
              if (WhirlpoolAndFullscreenPrompt.submittedWordCount != 10 && (!TintedButtonSprites.field_d ||
                2 != WhirlpoolAndFullscreenPrompt.submittedWordCount)) {
                var18 = SoundPlaybackNode.submissionRack.tiles;
                for (var5 = 0; var5 < var18.length; var5++) {
                  var19 = var18[var5];
                  if (var19 != null) {
                    var19.doublesWordScore = false;
                    var19.field_l = var19.field_l + 1;
                    if (var19.carryoverFlag < 3) {
                      var19.carryoverFlag = var19.carryoverFlag + 1;
                    }
                  }
                }
                var31 = new char[8];
                if (TintedButtonSprites.field_d &&
                  WhirlpoolAndFullscreenPrompt.submittedWordCount == 1 &&
                  null != MouseInputHandler.field_c.field_n) {
                  for (var5Lifetime2 = 0; var5Lifetime2 < MouseInputHandler.field_c.field_n.length(); var5Lifetime2++) {
                    MusicPatch.newRack.tiles[var5Lifetime2] = NodeHashTableIterator.createLetterTile(MusicPatch.newRack, var5Lifetime2, MouseInputHandler.field_c, (byte) 105, MouseInputHandler.field_c.field_n.charAt(var5Lifetime2));
                    stackIn_157_0 = MusicPatch.newRack.tiles[var5Lifetime2];
                    stackIn_158_1 = (var5Lifetime2 == 1);
                    stackIn_157_0.doublesWordScore = stackIn_158_1;
                    dupTemp$1 = MusicPatch.newRack.tiles[var5Lifetime2];
                    dupTemp$1.destinationY = 247 - AccountRegistrationPanel.field_K.field_m;
                    MusicPatch.newRack.tiles[var5Lifetime2].y = 247 - AccountRegistrationPanel.field_K.field_m;
                  }
                } else {
                  MouseInputHandler.field_c.generatePlayableLetters((byte) 92, var31);
                  var5Lifetime2 = AccountNameAvailabilityValidator.nextIntBelowBound(8, LeaderboardRequest.field_o, false);
                  for (var6Lifetime4 = 0; var31.length > var6Lifetime4; var6Lifetime4++) {
                    MusicPatch.newRack.tiles[var6Lifetime4] = NodeHashTableIterator.createLetterTile(MusicPatch.newRack, var6Lifetime4, MouseInputHandler.field_c, (byte) 30, var31[var6Lifetime4]);
                    stackIn_151_0 = MusicPatch.newRack.tiles[var6Lifetime4];
                    stackIn_152_1 = (var5Lifetime2 == var6Lifetime4);
                    stackIn_151_0.doublesWordScore = stackIn_152_1;
                    dupTemp$2 = MusicPatch.newRack.tiles[var6Lifetime4];
                    dupTemp$2.destinationY = 247 - AccountRegistrationPanel.field_K.field_m;
                    MusicPatch.newRack.tiles[var6Lifetime4].y = 247 - AccountRegistrationPanel.field_K.field_m;
                  }
                }
                DialogTransitionState.carryoverRack.originY = 114;
                DialogTransitionState.carryoverRack.originX = 34;
                Bzip2State.field_A = 4;
                return;
              }
              Bzip2State.field_A = 6;
            }
            return;
          }
          if (ValidationStatusIcon.field_B[11] &&
            0 == SessionGameApplet.field_l) {
            SessionGameApplet.field_l = -1;
          }
          if (ValidationStatusIcon.field_B[1] &&
            ConfirmedEmailAvailabilityValidator.field_j >= 2) {
            stackIn_205_0 = !(FullscreenStatusDialog.field_S);
            FullscreenStatusDialog.field_S = stackIn_205_0;
          }
          if (ValidationStatusIcon.field_B[12]) {
            SessionGameApplet.field_l = 0;
          }
          scanLoop5: while (true) {
            if (!NamedSpriteLoader.pollKeyEvent(-122)) {
              if (WordDictionary.field_e) {
                ContentTransitionDialog.field_S.updatePointerSelection(-127, LoginCredentials.hitTestMenuButtonIndex(336, TextLineMetrics.field_b, LoginCredentialType.field_c), LoginCredentials.hitTestMenuButtonIndex(336, PacketBuffer.field_j, SecondaryLinkDeque.field_a));
                if (ContentTransitionDialog.field_S.isActivationRequested(-9112)) {
                  if (0 == ContentTransitionDialog.field_S.field_d) {
                    WordSubmissionController.submitWord(-22991, true);
                  }
                  if (ContentTransitionDialog.field_S.field_d == 1) {
                    WordDictionary.field_e = false;
                  }
                }
              }
              if (DisplayNameAndMenuLayout.field_d == 1 &&
                !WordDictionary.field_e) {
                QuickChatAndAccountPrompts.field_e = QuickChatAndAccountPrompts.field_e ^ 5 << DecodedSpritePixels.field_b;
                DirectByteStorage.field_j = DirectByteStorage.field_j + TextLineMetrics.field_b;
                EmailFormatValidator.field_n = EmailFormatValidator.field_n + TextLineMetrics.field_b;
                PasswordFieldPainter.field_t = PasswordFieldPainter.field_t + LoginCredentialType.field_c;
                DecodedSpritePixels.field_b = DecodedSpritePixels.field_b ^ 5 << DecodedSpritePixels.field_b;
                StartupUiAssetGate.field_b = StartupUiAssetGate.field_b - LoginCredentialType.field_c;
                if (PacketBuffer.field_j >= 264 &&
                  PacketBuffer.field_j < 428 &&
                  SecondaryLinkDeque.field_a >= 376 &&
                  SecondaryLinkDeque.field_a < 407) {
                  WordSubmissionController.submitWord(-22991, true);
                  return;
                }
                if (134 <= PacketBuffer.field_j &&
                  PacketBuffer.field_j < 242 &&
                  SecondaryLinkDeque.field_a >= 376 &&
                  407 > SecondaryLinkDeque.field_a) {
                  ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 85, FullscreenFocusCanvas.field_d[0]);
                  DialogTransitionState.carryoverRack.shuffle(-10874);
                  MusicPatch.newRack.shuffle(-10874);
                  return;
                }
                if (SecondaryLinkDeque.field_a >= 114 &&
                  SecondaryLinkDeque.field_a < 114 + AccountRegistrationPanel.field_K.field_m &&
                  PacketBuffer.field_j >= 34) {
                  var4Lifetime1 = (-34 + PacketBuffer.field_j) / AccountRegistrationPanel.field_K.field_n;
                  if (!(var4Lifetime1 >= SoundPlaybackNode.submissionRack.tiles.length)) {
                    GameScenarioDefinition.field_p = -(-(var4Lifetime1 * AccountRegistrationPanel.field_K.field_n) - 34 + PacketBuffer.field_j);
                    GameSessionSummary.field_d = SoundPlaybackNode.submissionRack.tiles[var4Lifetime1];
                    TextLinkRenderer.field_e = 114 - SecondaryLinkDeque.field_a;
                  }
                } else if (SecondaryLinkDeque.field_a >= 190 &&
                  SecondaryLinkDeque.field_a < 190 + AccountRegistrationPanel.field_K.field_m &&
                  PacketBuffer.field_j >= 34) {
                  var4Lifetime1 = (-34 + PacketBuffer.field_j) / AccountRegistrationPanel.field_K.field_n;
                  if (!(var4Lifetime1 >= DialogTransitionState.carryoverRack.tiles.length)) {
                    GameScenarioDefinition.field_p = -(PacketBuffer.field_j - (34 + AccountRegistrationPanel.field_K.field_n * var4Lifetime1));
                    GameSessionSummary.field_d = DialogTransitionState.carryoverRack.tiles[var4Lifetime1];
                    TextLinkRenderer.field_e = -SecondaryLinkDeque.field_a + 190;
                  }
                } else {
                  if (SecondaryLinkDeque.field_a >= 247 &&
                    247 + AccountRegistrationPanel.field_K.field_m > SecondaryLinkDeque.field_a &&
                    161 <= PacketBuffer.field_j) {
                    var4Lifetime1 = (-161 + PacketBuffer.field_j) / AccountRegistrationPanel.field_K.field_n;
                    if (var4Lifetime1 < MusicPatch.newRack.tiles.length) {
                      GameScenarioDefinition.field_p = -(-(var4Lifetime1 * AccountRegistrationPanel.field_K.field_n) + (PacketBuffer.field_j - 161));
                      GameSessionSummary.field_d = MusicPatch.newRack.tiles[var4Lifetime1];
                      TextLinkRenderer.field_e = 247 - SecondaryLinkDeque.field_a;
                    }
                  }
                }
                if (ConfirmedEmailAvailabilityValidator.field_j >= 2 &&
                  0 < SessionGameApplet.field_l &&
                  GameSessionSummary.field_d != null) {
                  GameSessionSummary.field_d.letter = (char)SessionGameApplet.field_l;
                  if (!ArchiveSourceManager.field_b) {
                    DirectByteStorage.field_j = DirectByteStorage.field_j + 1;
                    PasswordFieldPainter.field_t = PasswordFieldPainter.field_t + 1;
                    ArchiveSourceManager.field_b = true;
                  }
                  GameSessionSummary.field_d.baseValue = MouseInputHandler.field_c.field_p[255 & GameSessionSummary.field_d.letter];
                  var4_ref_sj = GameSessionSummary.field_d;
                  GameSessionSummary.field_d.field_l = 0;
                  SessionGameApplet.field_l = -1;
                  var4_ref_sj.carryoverFlag = 0;
                }
                if (null == GameSessionSummary.field_d) {
                  return;
                }
                stackIn_375_0 = PasswordFieldPainter.field_s;
                if (stackIn_375_0 == GameSessionSummary.field_d &&
                  DropTargetWidgetContainer.field_z > 0) {
                  boolean decompiledFrameRemainder0 = true;
                  boolean decompiledFrameCompleted0 = true;
                  GameSessionSummary.field_d = null;
                  if (SoundPlaybackNode.submissionRack != PasswordFieldPainter.field_s.rack) {
                    for (var4Lifetime1 = 0; 12 > var4Lifetime1; var4Lifetime1++) {
                      if (SoundPlaybackNode.submissionRack.tiles[var4Lifetime1] == null) {
                        PasswordFieldPainter.field_s.moveToRack(var4Lifetime1, 28, SoundPlaybackNode.submissionRack);
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                    }
                    decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
                  }
                  if ((decompiledFrameRemainder0) &&
                    (decompiledFrameCompleted0)) {
                    TextLayoutAndTileSupport.returnTileToRack(PasswordFieldPainter.field_s, 55);
                  }
                  PasswordFieldPainter.field_s = null;
                  return;
                }
                DropTargetWidgetContainer.field_z = 10;
                PasswordFieldPainter.field_s = GameSessionSummary.field_d;
                return;
              }
              stackIn_334_0 = null;
              stackIn_334_1 = GameSessionSummary.field_d;
              if (stackIn_334_0 != stackIn_334_1) {
                if (DelayedGamePacket.field_k != 0) {
                  TileLayoutAndRequestSupport.updateDraggedTileLayout((byte) 69);
                  return;
                }
                MouseInputHandler.dropDraggedTileOnRack((byte) 125);
                return;
              }
              return;
            }
            QuickChatAndAccountPrompts.field_e = QuickChatAndAccountPrompts.field_e ^ 1 << TextLayoutAndTileSupport.totalScore;
            DecodedSpritePixels.field_b = DecodedSpritePixels.field_b ^ 1 << TextLayoutAndTileSupport.totalScore;
            StartupUiAssetGate.field_b = StartupUiAssetGate.field_b - QueuedPayloadRequest.field_l;
            GuestPlayConfirmationForm.field_B = GuestPlayConfirmationForm.field_B - 1;
            if (ClientExceptionFactory.field_d == 13) {
              if (WordDictionary.field_e) {
                WordDictionary.field_e = false;
                continue;
              }
              stackIn_216_0 = (TintedButtonSprites.field_d) ? 7 : 1;
              QuickChatAndAccountPrompts.field_d = stackIn_216_0;
              return;
            }
            if (WhirlpoolAndFullscreenPrompt.submittedWordCount == 10) {
              continue;
            }
            if (TintedButtonSprites.field_d &&
              WhirlpoolAndFullscreenPrompt.submittedWordCount == 2) {
              continue;
            }
            if (WordDictionary.field_e) {
              ContentTransitionDialog.field_S.handleHorizontalNavigation(false);
              if (!ContentTransitionDialog.field_S.isActivationRequested(-9112)) {
                continue;
              }
              if (0 == ContentTransitionDialog.field_S.field_d) {
                WordSubmissionController.submitWord(-22991, false);
              }
              if (1 != ContentTransitionDialog.field_S.field_d) {
                continue;
              }
              WordDictionary.field_e = false;
              continue;
            }
            if (84 == ClientExceptionFactory.field_d) {
              WordSubmissionController.submitWord(-22991, false);
              continue;
            }
            if (ConfirmedEmailAvailabilityValidator.field_j >= 2 &&
              ClientExceptionFactory.field_d == 35 &&
              ValidationStatusIcon.field_B[82]) {
              TextLayout.dumpRackState(31370);
              continue;
            }
            if (ClientExceptionFactory.field_d == 83) {
              ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 78, FullscreenFocusCanvas.field_d[0]);
              DialogTransitionState.carryoverRack.shuffle(-10874);
              MusicPatch.newRack.shuffle(-10874);
              continue;
            }
            if (85 == ClientExceptionFactory.field_d &&
              SoundPlaybackNode.submissionRack.tiles[0] != null) {
              DialWidget.returnLastTileToRack((byte) 104);
              continue;
            }
            if (ClientAppletAndStartupResources.isAcceptedTextInputCharacter(GameSessionSummary.field_n, 160) &&
              GameSessionSummary.field_n != 32 &&
              SoundPlaybackNode.submissionRack.tiles[11] == null) {
              GameSessionSummary.field_n = MouseInputHandler.field_c.toUpperCase(0, GameSessionSummary.field_n);
              if (0 != SessionGameApplet.field_l) {
                SessionGameApplet.field_l = GameSessionSummary.field_n & 255;
              }
              var28 = NodeHashTableIterator.findRackTileByLetter((byte)GameSessionSummary.field_n, false);
              if (var28 == null) {
                ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 91, FullscreenFocusCanvas.field_d[6]);
                continue;
              }
              var5Lifetime1 = 0;
              while (var5Lifetime1 < 12) {
                if (null == SoundPlaybackNode.submissionRack.tiles[var5Lifetime1]) {
                  var28.moveToRack(var5Lifetime1, 28, SoundPlaybackNode.submissionRack);
                  continue scanLoop5;
                }
                var5Lifetime1++;
              }
              continue;
            }
            if ((98 != ClientExceptionFactory.field_d ||
              !(WhirlpoolAndFullscreenPrompt.submittedWordCount > 0)) &&
              99 != ClientExceptionFactory.field_d) {
              continue;
            }
            for (var4Lifetime1Lifetime1 = 0; var4Lifetime1Lifetime1 < 12; var4Lifetime1Lifetime1++) {
              var25 = SoundPlaybackNode.submissionRack.tiles[var4Lifetime1Lifetime1];
              var26 = var25;
              var28Lifetime1 = var26;
              var26Lifetime2 = var25;
              var5_ref = var26Lifetime2;
              if (var25 != null) {
                if (var25.previousRack != null &&
                  SoundPlaybackNode.submissionRack != var25.previousRack &&
                  null == var25.previousRack.tiles[var25.previousSlot]) {
                  var25.moveToRack(var25.previousSlot, 28, var25.previousRack);
                }
                continue;
              }
              break;
            }
            for (var4Lifetime1Lifetime2 = 0; 12 > var4Lifetime1Lifetime2; var4Lifetime1Lifetime2++) {
              var26Lifetime1 = SoundPlaybackNode.submissionRack.tiles[var4Lifetime1Lifetime2];
              var28Lifetime2 = var26Lifetime1;
              var28Lifetime2Lifetime1 = var26Lifetime1;
              var5_refLifetime1 = var26Lifetime1;
              if (var26Lifetime1 != null) {
                if (var26Lifetime1.carryoverFlag != 0) {
                  var7 = MusicPatch.newRack;
                  var6_ref_j = DialogTransitionState.carryoverRack;
                } else {
                  var6_ref_j = MusicPatch.newRack;
                  var7 = DialogTransitionState.carryoverRack;
                }
                for (var8 = 0; var6_ref_j.tiles.length > var8; var8++) {
                  if (var6_ref_j.tiles[var8] != null) {
                    continue;
                  }
                  var26Lifetime1.moveToRack(var8, 28, var6_ref_j);
                  var5_refLifetime1 = null;
                  break;
                }
                if (var5_refLifetime1 != null) {
                  for (var8Lifetime2 = 0; var8Lifetime2 < ((TileRack) (var7)).tiles.length; var8Lifetime2++) {
                    if (((TileRack) (var7)).tiles[var8Lifetime2] == null) {
                      ((LetterTile) (var5_refLifetime1)).moveToRack(var8Lifetime2, 28, (TileRack) (var7));
                      break;
                    }
                  }
                }
              }
            }
            if (ClientExceptionFactory.field_d != 98) {
              continue;
            }
            var27 = IterableNodeHashTable.usedWords[WhirlpoolAndFullscreenPrompt.submittedWordCount - 1].toString();
            for (var5Lifetime1Lifetime1 = 0; var27.length() > var5Lifetime1Lifetime1; var5Lifetime1Lifetime1++) {
              var6Lifetime1 = var27.charAt(var5Lifetime1Lifetime1);
              var7Lifetime1 = null;
              var8Lifetime1 = -1;
              var9 = -1;
              for (var10 = 0; 12 > var10; var10++) {
                if (DialogTransitionState.carryoverRack.tiles[var10] != null &&
                  var6Lifetime1 == DialogTransitionState.carryoverRack.tiles[var10].letter &&
                  DialogTransitionState.carryoverRack.tiles[var10].field_l > var9) {
                  var8Lifetime1 = var10;
                  var7Lifetime1 = DialogTransitionState.carryoverRack;
                  var9 = DialogTransitionState.carryoverRack.tiles[var10].field_l;
                }
              }
              var12 = 0;
              var10Lifetime1 = var12;
              while (var12 < 8) {
                if (MusicPatch.newRack.tiles[var12] != null &&
                  var6Lifetime1 == MusicPatch.newRack.tiles[var12].letter &&
                  var9 < MusicPatch.newRack.tiles[var12].field_l) {
                  var7Lifetime1 = MusicPatch.newRack;
                  var9 = MusicPatch.newRack.tiles[var12].field_l;
                  var8Lifetime1 = var12;
                }
                var12++;
              }
              ((TileRack) (var7Lifetime1)).tiles[var8Lifetime1].moveToRack(var5Lifetime1Lifetime1, 28, SoundPlaybackNode.submissionRack);
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "ia.C(" + param0 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_l = null;
        if (param0 != -4) {
          field_j = -4;
        }
        field_i = null;
    }

    RasterStateSnapshot() {
    }

    static {
        field_i = "Menu";
        field_l = "Updates will sent to the email address you've given";
    }
}
