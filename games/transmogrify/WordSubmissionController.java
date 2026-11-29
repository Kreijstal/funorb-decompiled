/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WordSubmissionController {
    static int field_a;

    final static void submitWord(int param0, boolean param1) {
        int var3_int = 0;
        StringBuilder discarded$0 = null;
        boolean stackIn_8_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        LetterTile var11 = null;
        int var12 = 0;
        byte[] var13 = null;
        LetterTile var14 = null;
        LetterTile var15 = null;
        byte[] var16 = null;
        int var6Lifetime1;
        int var10Lifetime1;
        var12 = Transmogrify.field_A ? 1 : 0;
        try {
          if (null != GameSessionSummary.field_d) {
            MouseInputHandler.dropDraggedTileOnRack((byte) 117);
          }
          var2_int = BorderedTextFieldPainter.scoreSubmittedWord((byte) -113);
          if (var2_int == 0) {
            stackIn_8_0 = !(WordDictionary.field_e);
            WordDictionary.field_e = stackIn_8_0;
            if (WordDictionary.field_e) {
              ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 115, FullscreenFocusCanvas.field_d[7]);
              ContentTransitionDialog.field_S.resetSelection(LoginCredentials.hitTestMenuButtonIndex(param0 + 23327, PacketBuffer.field_j, SecondaryLinkDeque.field_a), 1, (byte) -112, param1);
              return;
            }
          }
          if (var2_int >= 0) {
            if (AccountRegistrationPanel.isStartupFeatureEnabled(false, 0)) {
              for (var3_int = 0; var3_int < TileLayoutAndRequestSupport.bonusWords.length; var3_int++) {
                if (TileLayoutAndRequestSupport.bonusWords[var3_int].equalsIgnoreCase(DisplayNameAndTextResources.wordBuffer.toString())) {
                  SingleChildWidgetContainer.unlockAchievement(0, 240, 15);
                }
              }
            }
            discarded$0 = IterableNodeHashTable.usedWords[WhirlpoolAndFullscreenPrompt.submittedWordCount].append((CharSequence) ((Object) DisplayNameAndTextResources.wordBuffer));
            IterableNodeHashTable.wordScores[WhirlpoolAndFullscreenPrompt.submittedWordCount] = var2_int;
            DirectByteStorage.field_j = DirectByteStorage.field_j + (var2_int << 6);
            TextLayoutAndTileSupport.totalScore = TextLayoutAndTileSupport.totalScore + var2_int;
            var16 = FullscreenFocusCanvas.field_d[10].field_l;
            var13 = var16;
            var3 = var13;
            var4 = var3[(2147483647 & DecodedSpritePixels.field_b) % var16.length];
            PasswordFieldPainter.field_t = PasswordFieldPainter.field_t + var4 * GuestPlayConfirmationForm.field_B;
            QueuedPayloadRequest.field_l = QueuedPayloadRequest.field_l + var4;
            ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 123, FullscreenFocusCanvas.field_d[1]);
            var5 = var2_int;
            if (var2_int > 0) {
              var6 = 0;
              for (var7 = 0; AchievementNotice.field_n.length > var7; var7++) {
                if (AchievementNotice.field_n[var7] > field_a) {
                  var6++;
                  continue;
                }
                break;
              }
              DialogTransitionState.field_d = DialogTransitionState.field_d + var6;
              var7 = BufferedSocket.scoreNovelTextSubstrings((byte) -39, IterableNodeHashTable.usedWords[WhirlpoolAndFullscreenPrompt.submittedWordCount].toString(), true);
              if (!(0 >= WhirlpoolAndFullscreenPrompt.submittedWordCount)) {
                TextLayoutAndTileSupport.totalScore = TextLayoutAndTileSupport.totalScore + var7;
                var5 = var5 + var7;
                GameKeyHandler.field_c = GameKeyHandler.field_c + var7;
                DirectByteStorage.field_j = DirectByteStorage.field_j + (var7 << 6);
              }
            }
            regionExit1: {
              boolean decompiledFrameCompleted0 = true;
              boolean decompiledFrameRemainder0 = true;
              WhirlpoolAndFullscreenPrompt.submittedWordCount = WhirlpoolAndFullscreenPrompt.submittedWordCount + 1;
              GamePacketSupport.field_a = GamePacketSupport.field_a + field_a;
              Bzip2State.field_A = 0;
              GameSubmissionSupport.field_b = 0;
              field_a = 0;
              var6Lifetime1 = 0;
              if (WhirlpoolAndFullscreenPrompt.submittedWordCount == 10) {
                GamePacketSupport.field_a = GamePacketSupport.field_a / 10;
                var7 = 0;
                for (var8 = 0; var8 < AchievementNotice.field_n.length; var8++) {
                  if (AchievementNotice.field_n[var8] > GamePacketSupport.field_a) {
                    var7 += 5;
                    continue;
                  }
                  break;
                }
                var8 = 0;
                for (var9 = 0; 10 > var9; var9++) {
                  if (IterableNodeHashTable.wordScores[var9] > 0) {
                    var8++;
                  }
                }
                var7 = var8 * var7 / 10;
                DialogTransitionState.field_d = DialogTransitionState.field_d + var7;
                EmailFormatValidator.field_n = EmailFormatValidator.field_n - (DialogTransitionState.field_d << 5);
                TextLayoutAndTileSupport.totalScore = TextLayoutAndTileSupport.totalScore + DialogTransitionState.field_d;
                DirectByteStorage.field_j = DirectByteStorage.field_j + (DialogTransitionState.field_d << 5);
                IsaacRandom.submitEligibleScore(true);
                if (100 <= DialogTransitionState.field_d) {
                  if (SingleChildWidgetContainer.unlockAchievement(0, 243, 12)) {
                    var6Lifetime1++;
                  }
                  if (DialogTransitionState.field_d >= 150 &&
                    SingleChildWidgetContainer.unlockAchievement(0, 242, 13)) {
                    var6Lifetime1++;
                  }
                  if (TextLayoutAndTileSupport.totalScore >= 600 &&
                    SingleChildWidgetContainer.unlockAchievement(0, 241, 14)) {
                    var6Lifetime1++;
                  }
                }
                var9 = 0;
                for (var10 = 0; var10 < 12; var10++) {
                  var11 = SoundPlaybackNode.submissionRack.tiles[var10];
                  if (var11 != null) {
                    if (var11.field_l == 9 &&
                      MouseInputHandler.field_c.field_d.indexOf((int) var11.letter) == -1) {
                      var9++;
                    }
                    continue;
                  }
                  break;
                }
                if (var9 >= 1) {
                  if (SingleChildWidgetContainer.unlockAchievement(0, 249, 6)) {
                    var6Lifetime1++;
                  }
                  if (var9 >= 2 &&
                    SingleChildWidgetContainer.unlockAchievement(0, 248, 7)) {
                    var6Lifetime1++;
                  }
                  if (TextLayoutAndTileSupport.totalScore >= 300) {
                    var6Lifetime1 = var6Lifetime1 + (-200 + TextLayoutAndTileSupport.totalScore) / 100;
                  }
                  if (800 > TextLayoutAndTileSupport.totalScore) {
                    if (400 > TextLayoutAndTileSupport.totalScore) {
                      MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, false, AlternateUsernameLoginCredentials.field_u[9]);
                    } else {
                      MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, false, AlternateUsernameLoginCredentials.field_u[8]);
                    }
                  } else {
                    MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, false, AlternateUsernameLoginCredentials.field_u[7]);
                  }
                  if ((var6Lifetime1 == 0)) {
                    var6Lifetime1++;
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (TextLayoutAndTileSupport.totalScore >= 300) {
                    var6Lifetime1 = var6Lifetime1 + (-200 + TextLayoutAndTileSupport.totalScore) / 100;
                  }
                  if (800 > TextLayoutAndTileSupport.totalScore) {
                    if (400 > TextLayoutAndTileSupport.totalScore) {
                      MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, false, AlternateUsernameLoginCredentials.field_u[9]);
                    } else {
                      MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, false, AlternateUsernameLoginCredentials.field_u[8]);
                    }
                  } else {
                    MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, false, AlternateUsernameLoginCredentials.field_u[7]);
                  }
                  if (var6Lifetime1 == 0) {
                    var6Lifetime1++;
                  }
                  if (TextLayoutAndTileSupport.totalScore >= 600) {
                    if (SingleChildWidgetContainer.unlockAchievement(0, 255, 0)) {
                      var6Lifetime1++;
                    }
                    if (1000 <= TextLayoutAndTileSupport.totalScore &&
                      SingleChildWidgetContainer.unlockAchievement(param0 + 22991, 254, 1)) {
                      var6Lifetime1++;
                    }
                  }
                  if (100 <= var2_int &&
                    SingleChildWidgetContainer.unlockAchievement(0, 244, 11)) {
                    var6Lifetime1++;
                  }
                  var8 = 2147483647;
                  var9 = 0;
                  for (var7 = 0; var7 < 12; var7++) {
                    var14 = SoundPlaybackNode.submissionRack.tiles[var7];
                    if (var14 == null) {
                      decompiledFrameCompleted0 = false;
                      break;
                    }
                    if (var14.field_l > 0) {
                      var9++;
                    }
                    if (var14.carryoverFlag < var8) {
                      var8 = var14.carryoverFlag;
                    }
                  }
                  if (decompiledFrameCompleted0) {
                    break regionExit1;
                  }
                }
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameCompleted0)) {
                if (var5 > 100) {
                  var6Lifetime1 += 4;
                } else {
                  if (75 >= var5) {
                    if (var5 > 50) {
                      var6Lifetime1 += 2;
                    } else {
                      if (var5 > 20) {
                        var6Lifetime1++;
                      }
                    }
                  } else {
                    var6Lifetime1 += 3;
                  }
                }
              }
              if (decompiledFrameCompleted0) {
                if (TextLayoutAndTileSupport.totalScore >= 600) {
                  if (SingleChildWidgetContainer.unlockAchievement(0, 255, 0)) {
                    var6Lifetime1++;
                  }
                  if (1000 <= TextLayoutAndTileSupport.totalScore &&
                    SingleChildWidgetContainer.unlockAchievement(param0 + 22991, 254, 1)) {
                    var6Lifetime1++;
                  }
                }
                if (100 <= var2_int &&
                  SingleChildWidgetContainer.unlockAchievement(0, 244, 11)) {
                  var6Lifetime1++;
                }
                var8 = 2147483647;
                var9 = 0;
                for (var7 = 0; var7 < 12; var7++) {
                  var15 = SoundPlaybackNode.submissionRack.tiles[var7];
                  if (var15 == null) {
                    break;
                  }
                  if (var15.field_l > 0) {
                    var9++;
                  }
                  if (var15.carryoverFlag < var8) {
                    var8 = var15.carryoverFlag;
                  }
                }
              }
            }
            if (var7 >= 10) {
              if (SingleChildWidgetContainer.unlockAchievement(0, 247, 8)) {
                var6Lifetime1++;
              }
              if (var7 == 12 &&
                SingleChildWidgetContainer.unlockAchievement(0, 246, 9)) {
                var6Lifetime1++;
              }
            }
            if (0 < var7 &&
              var8 >= 2) {
              if (SingleChildWidgetContainer.unlockAchievement(0, 251, 4)) {
                var6Lifetime1++;
              }
              if (var8 >= 3 &&
                SingleChildWidgetContainer.unlockAchievement(0, 250, 5)) {
                var6Lifetime1++;
              }
            }
            if (1 < WhirlpoolAndFullscreenPrompt.submittedWordCount) {
              var10Lifetime1 = IterableNodeHashTable.usedWords[-2 + WhirlpoolAndFullscreenPrompt.submittedWordCount].length();
              if (var10Lifetime1 == var9) {
                if (var7 != var10Lifetime1) {
                  if (var7 >= 3 + var10Lifetime1 &&
                    var10Lifetime1 >= 4 &&
                    SingleChildWidgetContainer.unlockAchievement(0, 245, 10)) {
                    var6Lifetime1++;
                  }
                } else {
                  if (var7 >= 6) {
                    if (SingleChildWidgetContainer.unlockAchievement(0, 253, 2)) {
                      var6Lifetime1++;
                    }
                    if (var7 >= 9 &&
                      SingleChildWidgetContainer.unlockAchievement(param0 ^ -22991, 252, 3)) {
                      var6Lifetime1++;
                    }
                  }
                }
              }
            }
            if (var6Lifetime1 != 1) {
              if (var6Lifetime1 == 2) {
                SoundEffectsAndDateLabels.playSoundEffect((byte) 105, 0, FullscreenFocusCanvas.field_d[11]);
                SoundEffectsAndDateLabels.playSoundEffect((byte) 95, 256, FullscreenFocusCanvas.field_d[8]);
                GameApplet.playSoundEffect(256, FullscreenFocusCanvas.field_d[11], (byte) 125, 40);
                GameApplet.playSoundEffect(0, FullscreenFocusCanvas.field_d[8], (byte) 127, 40);
              } else {
                if (3 == var6Lifetime1) {
                  SoundEffectsAndDateLabels.playSoundEffect((byte) 90, 0, FullscreenFocusCanvas.field_d[9]);
                  GameApplet.playSoundEffect(256, FullscreenFocusCanvas.field_d[9], (byte) 125, 40);
                } else {
                  if (var6Lifetime1 == 4) {
                    SoundEffectsAndDateLabels.playSoundEffect((byte) 85, 0, FullscreenFocusCanvas.field_d[12]);
                    GameApplet.playSoundEffect(256, FullscreenFocusCanvas.field_d[12], (byte) 125, 40);
                  } else {
                    if (var6Lifetime1 == 5) {
                      SoundEffectsAndDateLabels.playSoundEffect((byte) 105, 0, FullscreenFocusCanvas.field_d[10]);
                      GameApplet.playSoundEffect(256, FullscreenFocusCanvas.field_d[10], (byte) 127, 40);
                    } else {
                      if (var6Lifetime1 > 0) {
                        SoundEffectsAndDateLabels.playSoundEffect((byte) 115, 0, FullscreenFocusCanvas.field_d[12]);
                        SoundEffectsAndDateLabels.playSoundEffect((byte) 119, 256, FullscreenFocusCanvas.field_d[10]);
                        GameApplet.playSoundEffect(256, FullscreenFocusCanvas.field_d[12], (byte) 127, 40);
                        GameApplet.playSoundEffect(0, FullscreenFocusCanvas.field_d[10], (byte) 126, 40);
                      }
                    }
                  }
                }
              }
            } else {
              SoundEffectsAndDateLabels.playSoundEffect((byte) 78, 0, FullscreenFocusCanvas.field_d[11]);
              GameApplet.playSoundEffect(256, FullscreenFocusCanvas.field_d[11], (byte) 127, 40);
            }
            if (WhirlpoolAndFullscreenPrompt.submittedWordCount > 1 &&
              0 == var6Lifetime1) {
              ClientConnectionState.field_a = 4;
            }
            if (4 > var6Lifetime1) {
              if (var6Lifetime1 >= 2) {
                ClientConnectionState.field_a = 1;
              }
            } else {
              ClientConnectionState.field_a = 17;
            }
            PasswordValidator.field_m = 1500;
            if (10 == WhirlpoolAndFullscreenPrompt.submittedWordCount) {
              ClientConnectionState.field_a = 28;
            }
          } else {
            ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 98, FullscreenFocusCanvas.field_d[2]);
          }
          if (param0 != -22991) {
            field_a = -122;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "dc.B(" + param0 + ',' + param1 + ')');
        }
    }

    final static void setOverlayFontMetrics(int param0, int param1, int param2, int param3, int param4) {
        ClientConnectionState.field_c = param4;
        SingleChildWidgetContainer.field_x = param3;
        if (param2 > -35) {
          field_a = -68;
        }
        AchievementUnlockEvent.field_k = param1;
        OverlayTextAndLoginSupport.field_d = param0;
    }

    static {
    }
}
