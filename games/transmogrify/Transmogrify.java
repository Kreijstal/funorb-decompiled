/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class Transmogrify extends SessionGameApplet {
    static String field_B;
    static String field_E;
    static int field_D;
    public static boolean field_A;

    final void releaseGameResources(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != 0) {
            field_E = (String) null;
          }
          AlphaWidgetContainer.disposeAudioOutputs(param0 + 31107);
          if (StartupLogoCompositor.field_c != null) {
            GzipDecompressor.restoreWindowedDisplay(5);
          }
          WeightedLruCache.shutdownGameClient(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "Transmogrify.K(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        try {
          field_B = null;
          field_E = null;
          if (param0 != 0) {
            Transmogrify.canLeaveGameForLogin(false);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "Transmogrify.L(" + param0 + ')');
        }
    }

    final void updateGame(byte param0) {
        boolean discarded$0 = false;
        int stackIn_7_1 = 0;
        boolean stackIn_8_2 = false;
        boolean stackIn_47_0 = false;
        int stackIn_95_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        AchievementNotice var5 = null;
        var4 = field_A ? 1 : 0;
        try {
          AccountCreationResultPanel.serviceAudioAndPruneFinishedEffects(107);
          if (null != StartupLogoCompositor.field_c &&
            StartupLogoCompositor.field_c.field_c) {
            GzipDecompressor.restoreWindowedDisplay(5);
            DialogTransitionState.showFullscreenFocusFailure((byte) -120);
          }
          stackIn_7_1 = 10017;
          stackIn_8_2 = (StartupLogoCompositor.field_c != null);
          this.serviceFramework(stackIn_7_1, stackIn_8_2);
          if (IntrusiveNode.field_a) {
            this.initializeGameArchives(-7632);
            IntrusiveNode.field_a = false;
          }
          if (param0 > -12) {
            return;
          }
          if (StartupMenuSupport.shouldKeepAccountMenuOpen(63)) {
            this.updateLoginFlow(false);
            if (StartupMenuSupport.shouldKeepAccountMenuOpen(72)) {
              if (DialRenderer.isGameViewReady(-120)) {
                discarded$0 = this.loadGameAssets((byte) -96, false);
              }
              return;
            }
            if (!IntrusiveDeque.isInteractiveLoginEnabled((byte) 99)) {
              FullscreenNoticeType.field_c = NetworkArchiveRequest.queueLeaderboardRequestIfAbsent(29, (byte) -76, 3, 10, 1);
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (!IterableNodeHashTable.field_h) {
            BufferedSocket.pollAccountDialogInput(true, StartupLogoRenderer.field_a);
            if (this.loadGameAssets((byte) -96, true)) {
              this.startMenuAudio(32198);
              IterableNodeHashTable.field_h = true;
            }
          } else {
            if (!IntrusiveDeque.isInteractiveLoginEnabled((byte) 95) &&
              !StartupUiAssetGate.field_a &&
              AccountInputAndLoginState.field_i != 2) {
              if (WidgetStyleNodeBase.field_n != null &&
                WidgetStyleNodeBase.field_n.field_i) {
                StrongCacheEntry.field_u = StrongCacheEntry.field_u & ~WidgetStyleNodeBase.field_n.field_k;
                ArchiveRequest.unlockedAchievementMask = ArchiveRequest.unlockedAchievementMask | WidgetStyleNodeBase.field_n.field_k;
                WidgetStyleNodeBase.field_n = null;
                MatchingFieldValidator.resetOverlayDialogs((byte) -27);
                GzipDecompressor.initializeGameMenuPages(-117);
                StartupUiAssetGate.field_a = true;
                if (((CachedArchiveSource.field_q == 6)) &&
                  ((0 == StrongCacheEntry.field_u))) {
                  QuickChatAndAccountPrompts.field_d = 2;
                  CachedArchiveSource.field_q = 2;
                }
              } else {
                LoadingProgressState.setLoadingProgress((byte) -123, 100.0f, UpdateHandshakeAndSpriteResources.field_a);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (!FullscreenStatusDialog.isFullscreenStatusOverlayActive(true)) {
                if (!ByteStorage.refreshLoginRetryDeadlineAndCheckMode(-1)) {
                  if (IntrusiveDequeIterator.field_d < 169) {
                    IntrusiveDequeIterator.field_d = IntrusiveDequeIterator.field_d + GameApplet.field_f;
                    if (169 <= IntrusiveDequeIterator.field_d) {
                      MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, true, AlternateUsernameLoginCredentials.field_u[6]);
                    }
                  } else {
                    this.updateMenuTransition(11179);
                  }
                } else {
                  stackIn_47_0 = (StartupLogoCompositor.field_c != null);
                  var2_int = NamedSpriteLoader.pollAccountMenuActions(stackIn_47_0, (SessionGameApplet) (this), (byte) 120);
                  switch (var2_int) {
                    case 1:
                      GzipDecompressor.restoreWindowedDisplay(5);
                      break;
                    case 2:
                      if (null != StartupLogoCompositor.field_c) {
                        GzipDecompressor.restoreWindowedDisplay(5);
                      }
                      DraggableWidgetContainer.openAppletQuitPage((byte) 120, AppletHostLookup.getActiveApplet(85));
                      break;
                    case 2364824:
                      ProxyAuthenticationRequiredException.checkShutdownGuard((byte) -77);
                      break;
                    default:
                      break;
                  }
                }
              } else {
                if (AccountInputAndLoginState.field_i != 0) {
                  this.updateMenuTransition(11179);
                } else {
                  var2_int = FullscreenStatusDialog.pollFullscreenStatusOverlayAction(120);
                  if (var2_int != 3) {
                    if (var2_int != 2) {
                      if (var2_int == 4) {
                        MenuPageTransitions.scheduleMenuPageTransition(-2, -2, (byte) 117);
                      }
                    } else {
                      GzipDecompressor.restoreWindowedDisplay(5);
                    }
                  } else {
                    ByteStorage.configureClientDisplay(true, true);
                  }
                  if (!FullscreenStatusDialog.isFullscreenStatusOverlayActive(true)) {
                    MusicPatchPcmStream.field_l[CachedArchiveSource.field_q].resetSelection(true, 256);
                  }
                }
              }
            }
          }
          if (!IntrusiveDeque.isInteractiveLoginEnabled((byte) 122)) {
            while (true) {
              var5 = (AchievementNotice) (CountdownAndDialogAssets.field_c.removeFirst(-128));
              if (var5 == null) {
                break;
              }
              GrowableIntArray.queueAndSubmitAchievementNotice(var5, (byte) -10, 4);
            }
          }
          while (BufferedSocket.pollIncomingGamePacket(TextLinkRenderer.field_c, (byte) 114)) {
            this.dispatchCommonPacket(-89);
          }
          GamePacketSupport.flushGamePacketBuffer(0, -377);
          stackIn_95_0 = (!ValidatedTextField.canAttemptAutomaticReconnect(false)) ? 0 : 1;
          var2_int = stackIn_95_0;
          if (var2_int != 0) {
            var3 = this.reconnectAndResendRequests((byte) 102);
            if (var3 == 2) {
              ProxyAuthenticationRequiredException.requestLoginScreenRefresh(240, 10, TextLayoutAndTileSupport.field_c, 3, IntrusiveNode.field_d.field_y, 320, IntrusiveNode.field_d, IntrusiveNode.field_d.field_y * 3 / 2, 3, SecondaryNodeDeque.field_h, false);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "Transmogrify.D(" + param0 + ')');
        }
    }

    final static String readIncomingString(int param0) {
        RuntimeException var1 = null;
        String stackIn_3_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 72) {
            field_D = -63;
          }
          stackIn_3_0 = WordLanguage.field_l.readString(12248);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "Transmogrify.M(" + param0 + ')');
        }
    }

    final static void queueReflectionCheckReplies(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = field_A ? 1 : 0;
        try {
          if (param0 <= 85) {
            field_B = (String) null;
          }
          var1 = LoginPanel.field_D;
          while (MatchingFieldValidator.isPendingReflectionCheckReady(-5591)) {
            var1.writeCipheredByte(false, 8);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            MidiPcmStream.writeReadyReflectionCheckResults((byte) 65, var1);
            LoginPanel.field_D.backpatchByteLength((byte) -42, var1.position - var2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1_ref), "Transmogrify.I(" + param0 + ')');
        }
    }

    private final void updateMenuTransition(int param0) {
        int fieldTemp$0 = 0;
        int stackIn_39_0;
        int stackIn_39_1;
        BinaryBitmapFont stackIn_39_2;
        int stackIn_39_3;
        int stackIn_40_4 = 0;
        int stackIn_43_0;
        int stackIn_43_1;
        BinaryBitmapFont stackIn_43_2;
        int stackIn_43_3;
        int stackIn_43_4;
        boolean stackIn_43_5;
        int stackIn_44_0 = 0;
        int stackIn_44_1 = 0;
        BinaryBitmapFont stackIn_44_2 = null;
        int stackIn_44_3 = 0;
        int stackIn_44_4 = 0;
        boolean stackIn_44_6 = false;
        int[] stackIn_47_0;
        int stackIn_47_1;
        int stackIn_47_2;
        int stackIn_47_3;
        BinaryBitmapFont stackIn_47_4;
        int stackIn_47_5;
        int stackIn_47_6;
        int stackIn_48_7 = 0;
        int[] stackIn_51_0;
        int stackIn_51_1;
        int stackIn_51_2;
        int stackIn_51_3;
        BinaryBitmapFont stackIn_51_4;
        int stackIn_51_5;
        int stackIn_51_6;
        int stackIn_51_7;
        int[] stackIn_52_0;
        int stackIn_52_1;
        int stackIn_52_2;
        int stackIn_52_3;
        BinaryBitmapFont stackIn_52_4;
        int stackIn_52_5;
        int stackIn_52_6;
        int stackIn_52_7;
        boolean stackIn_52_8;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var2_intLifetime1;
        var4 = field_A ? 1 : 0;
        try {
          if (AccountInputAndLoginState.field_i != 0) {
            if (1 != AccountInputAndLoginState.field_i) {
              if (2 == AccountInputAndLoginState.field_i) {
                if (IntrusiveDeque.isInteractiveLoginEnabled((byte) 104)) {
                  CachedArchiveSource.field_q = DirectByteStorage.field_i;
                } else {
                  WidgetStyleNodeBase.field_n = LogoPoseCalculator.queueGameLoadRequest((byte) 12, 4);
                  IsaacRandom.submitEligibleScore(true);
                  FullscreenNoticeType.field_c = NetworkArchiveRequest.queueLeaderboardRequestIfAbsent(29, (byte) 114, 3, 10, 1);
                  CachedArchiveSource.field_q = DraggableWidgetContainer.field_y;
                }
                if (CachedArchiveSource.field_q == -2) {
                  CachedArchiveSource.field_q = 0;
                  ByteStorage.configureClientDisplay(true, true);
                }
                AccountInputAndLoginState.field_i = 3;
                QuickChatAndAccountPrompts.field_d = CachedArchiveSource.field_q;
              } else {
                MidiPcmStream.field_q = MidiPcmStream.field_q - 1;
                if (MidiPcmStream.field_q == 0) {
                  AccountInputAndLoginState.field_i = 0;
                }
              }
            } else {
              MidiPcmStream.field_q = MidiPcmStream.field_q + 1;
              if (MidiPcmStream.field_q == 16) {
                if (FullscreenStatusDialog.isFullscreenStatusOverlayActive(true)) {
                  ImageProducerRasterBuffer.restartAccountLoginPanel((byte) 91);
                } else {
                  UiWidget.restartFlaggedLoginPanel(false);
                }
                AccountInputAndLoginState.field_i = 2;
              }
            }
          } else {
            if (~CachedArchiveSource.field_q == ~QuickChatAndAccountPrompts.field_d) {
              if (CachedArchiveSource.field_q == -1) {
                RasterStateSnapshot.tickGameAndProcessTileInput(80);
                if (QuickChatAndAccountPrompts.field_d == 1) {
                  GameLoadRequest.field_j = GameLoadRequest.field_j + 1;
                  DropTargetWidgetContainer.field_z = 0;
                }
              } else {
                MusicPatchPcmStream.field_l[CachedArchiveSource.field_q].updateMenuInput((byte) 122);
                if (GameLoadRequest.field_j > 2 &&
                  WhirlpoolAndFullscreenPrompt.submittedWordCount < 10) {
                  DialogTransitionState.field_c = DialogTransitionState.field_c + 1;
                  WordSubmissionController.field_a = WordSubmissionController.field_a + 1;
                }
              }
            } else {
              fieldTemp$0 = MidiPcmStream.field_q + 1;
              MidiPcmStream.field_q = MidiPcmStream.field_q + 1;
              if (16 != fieldTemp$0) {
                if (MidiPcmStream.field_q == 1 &&
                  QuickChatAndAccountPrompts.field_d >= 0) {
                  if (-1 != CachedArchiveSource.field_q) {
                    MusicPatchPcmStream.field_l[QuickChatAndAccountPrompts.field_d].resetSelection(MusicPatchPcmStream.field_l[CachedArchiveSource.field_q].field_j.field_f, param0 ^ 10923);
                  } else {
                    MusicPatchPcmStream.field_l[QuickChatAndAccountPrompts.field_d].resetSelection(false, 256);
                  }
                  if (QuickChatAndAccountPrompts.field_d == 5) {
                    var2_int = 130;
                    var3 = IntrusiveNode.field_d.field_t + (IntrusiveNode.field_d.field_D + 4);
                    var2_int = var2_int + var3 * IntrusiveNode.field_d.lineCount(ProgressDialog.field_Q, 341);
                    stackIn_39_0 = var2_int;
                    stackIn_39_1 = var3;
                    stackIn_39_2 = IntrusiveNode.field_d;
                    stackIn_39_3 = 1;
                    if (StrongCacheEntry.field_u == 0) {
                      stackIn_40_4 = 0;
                    } else {
                      stackIn_40_4 = 1;
                    }
                    stackIn_43_0 = stackIn_39_0;
                    stackIn_43_1 = stackIn_39_1;
                    stackIn_43_2 = stackIn_39_2;
                    stackIn_43_3 = stackIn_39_3;
                    stackIn_43_4 = stackIn_40_4;
                    stackIn_43_5 = false;
                    if (0 == SecondaryNodeDeque.field_g) {
                      stackIn_44_0 = stackIn_43_0;
                      stackIn_44_1 = stackIn_43_1;
                      stackIn_44_2 = stackIn_43_2;
                      stackIn_44_3 = stackIn_43_3;
                      stackIn_44_4 = stackIn_43_4;
                      stackIn_44_6 = false;
                    } else {
                      stackIn_44_0 = stackIn_39_0;
                      stackIn_44_1 = stackIn_39_1;
                      stackIn_44_2 = stackIn_39_2;
                      stackIn_44_3 = stackIn_39_3;
                      stackIn_44_4 = stackIn_40_4;
                      stackIn_44_6 = true;
                    }
                    var2_intLifetime1 = stackIn_44_0 + stackIn_44_1 * ((BinaryBitmapFont) (Object) stackIn_44_2).lineCount(DequeWidgetContainer.getSaveResultsLoginPrompt(stackIn_44_3 != 0, stackIn_44_4 != 0, stackIn_43_5, stackIn_44_6), 341);
                    MenuPageLayouts.field_a[5] = var2_intLifetime1 + 10;
                    stackIn_47_0 = MenuPageLayouts.field_b;
                    stackIn_47_1 = 5;
                    stackIn_47_2 = var3 + GuestPlayConfirmationForm.field_x.getBaseSpriteHeight(true);
                    stackIn_47_3 = var3;
                    stackIn_47_4 = IntrusiveNode.field_d;
                    stackIn_47_5 = -127;
                    stackIn_47_6 = 0;
                    if (0 == SecondaryNodeDeque.field_g) {
                      stackIn_48_7 = 0;
                    } else {
                      stackIn_48_7 = 1;
                    }
                    stackIn_51_0 = stackIn_47_0;
                    stackIn_51_1 = stackIn_47_1;
                    stackIn_51_2 = stackIn_47_2;
                    stackIn_51_3 = stackIn_47_3;
                    stackIn_51_4 = stackIn_47_4;
                    stackIn_51_5 = stackIn_47_5;
                    stackIn_51_6 = stackIn_47_6;
                    stackIn_51_7 = stackIn_48_7;
                    if (StrongCacheEntry.field_u == 0) {
                      stackIn_52_0 = stackIn_51_0;
                      stackIn_52_1 = stackIn_51_1;
                      stackIn_52_2 = stackIn_51_2;
                      stackIn_52_3 = stackIn_51_3;
                      stackIn_52_4 = stackIn_51_4;
                      stackIn_52_5 = stackIn_51_5;
                      stackIn_52_6 = stackIn_51_6;
                      stackIn_52_7 = stackIn_51_7;
                      stackIn_52_8 = false;
                    } else {
                      stackIn_52_0 = stackIn_47_0;
                      stackIn_52_1 = stackIn_47_1;
                      stackIn_52_2 = stackIn_47_2;
                      stackIn_52_3 = stackIn_47_3;
                      stackIn_52_4 = stackIn_47_4;
                      stackIn_52_5 = stackIn_47_5;
                      stackIn_52_6 = stackIn_47_6;
                      stackIn_52_7 = stackIn_48_7;
                      stackIn_52_8 = true;
                    }
                    stackIn_52_0[stackIn_52_1] = stackIn_52_2 + stackIn_52_3 * ((BinaryBitmapFont) (Object) stackIn_52_4).lineCount(AchievementNotice.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_52_5, stackIn_52_6 != 0, stackIn_52_7 != 0, stackIn_52_8), 341);
                  }
                }
              } else {
                if (2 == CachedArchiveSource.field_q) {
                  FullscreenNoticeType.field_c = null;
                }
                if (CachedArchiveSource.field_q == 5 &&
                  IntrusiveDeque.isInteractiveLoginEnabled((byte) 99)) {
                  ArchiveRequest.unlockedAchievementMask = 0;
                  StrongCacheEntry.field_u = 0;
                  CountdownAndDialogAssets.field_c.clear(-1);
                  SecondaryNodeDeque.field_g = 0;
                }
                MidiPcmStream.field_q = 0;
                CachedArchiveSource.field_q = QuickChatAndAccountPrompts.field_d;
                if (CachedArchiveSource.field_q == 0) {
                  MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, true, AlternateUsernameLoginCredentials.field_u[6]);
                }
              }
              GameSubmissionSupport.field_b = GameSubmissionSupport.field_b + 1;
              if (GameLoadRequest.field_j > 2 &&
                10 > WhirlpoolAndFullscreenPrompt.submittedWordCount) {
                DialogTransitionState.field_c = DialogTransitionState.field_c + 1;
                WordSubmissionController.field_a = WordSubmissionController.field_a + 1;
              }
            }
          }
          if (param0 != 11179) {
            this.initializeGame(60);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "Transmogrify.H(" + param0 + ')');
        }
    }

    final void renderFrame(int param0) {
        Object stackIn_5_0 = null;
        boolean stackIn_12_0 = false;
        boolean stackIn_88_0 = false;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        Sprite[] var3_ref_ti__ = null;
        int var3 = 0;
        int var4 = 0;
        Sprite var5_ref_ti = null;
        int var5 = 0;
        int var6 = 0;
        Sprite[] var7_ref_ti__ = null;
        int var7 = 0;
        int var8 = 0;
        Sprite var9 = null;
        int var10 = 0;
        Object var11 = null;
        int var3Lifetime1;
        int var8Lifetime1;
        var10 = field_A ? 1 : 0;
        try {
          if (StartupLogoCompositor.field_c == null) {
            stackIn_5_0 = AchievementNotice.field_k;
          } else {
            stackIn_5_0 = StartupLogoCompositor.field_c;
          }
          var11 = stackIn_5_0;
          var2 = var11;
          if (StartupMenuSupport.shouldKeepAccountMenuOpen(65)) {
            if (null != StartupLogoCompositor.field_c) {
              stackIn_12_0 = true;
            } else {
              stackIn_12_0 = MouseWheelInput.field_b;
            }
            ModalDialogHost.renderStartupScreen(stackIn_12_0, (byte) 119, (java.awt.Canvas) (var11));
            return;
          }
          if (!IterableNodeHashTable.field_h) {
            LoadingCanvasPresenter.paintLoadingScreen(false, (java.awt.Canvas) (var11));
            return;
          }
          if (!IntrusiveDeque.isInteractiveLoginEnabled((byte) 119) &&
            !StartupUiAssetGate.field_a) {
            LoadingCanvasPresenter.paintLoadingScreen(false, (java.awt.Canvas) (var11));
            return;
          }
          if (CachedArchiveSource.field_q != QuickChatAndAccountPrompts.field_d) {
            if (QuickChatAndAccountPrompts.field_d == -1) {
              CheckboxStyle.drawGameScene(param0 ^ 15706, 0);
            } else {
              MusicPatchPcmStream.field_l[QuickChatAndAccountPrompts.field_d].drawMenu(param0 ^ 29608, 0);
            }
            if (CachedArchiveSource.field_q != -1) {
              MusicPatchPcmStream.field_l[CachedArchiveSource.field_q].drawMenu(param0 ^ 29608, (MidiPcmStream.field_q << 1) - (MidiPcmStream.field_q << 5));
            } else {
              CheckboxStyle.drawGameScene(98, (MidiPcmStream.field_q << 1) - (MidiPcmStream.field_q << 5));
            }
          } else {
            if (CachedArchiveSource.field_q != -1) {
              MusicPatchPcmStream.field_l[CachedArchiveSource.field_q].drawMenu(param0 + 4456, 0);
              if (IntrusiveDequeIterator.field_d < 169) {
                if (IntrusiveDequeIterator.field_d < 151) {
                  RichTextLayout.field_h.drawOpaque(0, 0);
                  if (25 <= IntrusiveDequeIterator.field_d) {
                    var3_ref_ti__ = UpdateHandshakeAndSpriteResources.field_c;
                    for (var4 = 0; var3_ref_ti__.length > var4; var4++) {
                      var5_ref_ti = var3_ref_ti__[var4];
                      var5_ref_ti.draw(0, 0);
                    }
                    if (!(IntrusiveDequeIterator.field_d >= 134)) {
                      var3 = 3 * PendingAchievementSubmission.field_l.field_r / 20;
                      var4 = PendingAchievementSubmission.field_l.field_s * 3 / 20;
                      PendingAchievementSubmission.field_l.drawScaled(320 - (var3 >> 1), -(var4 >> 1) + 240, var3, var4);
                    }
                  } else {
                    var3 = IntrusiveDequeIterator.field_d * 640 / 25;
                    var4 = IntrusiveDequeIterator.field_d * 480 / 25;
                    var5 = -var3 + 640 >> 1;
                    var6 = -var4 + 480 >> 1;
                    var7_ref_ti__ = UpdateHandshakeAndSpriteResources.field_c;
                    for (var8 = 0; var8 < var7_ref_ti__.length; var8++) {
                      var9 = var7_ref_ti__[var8];
                      var9.drawScaled(var5, var6, var3, var4);
                    }
                    var7 = IntrusiveDequeIterator.field_d * 3 * PendingAchievementSubmission.field_l.field_r / 500;
                    var8Lifetime1 = PendingAchievementSubmission.field_l.field_s * 3 * IntrusiveDequeIterator.field_d / 500;
                    PendingAchievementSubmission.field_l.drawScaled(-(var7 >> 1) + 320, -(var8Lifetime1 >> 1) + 240, var7, var8Lifetime1);
                  }
                  var3 = -10 + IntrusiveDequeIterator.field_d;
                  if (var3 >= 0) {
                    ArchiveRequest.field_s.draw(0, (int)(Math.exp((double)(-var3) * 0.06) * -160.0 * Math.cos((double)var3 * 0.12)));
                  }
                  var3 = IntrusiveDequeIterator.field_d - 50;
                  if (var3 >= 0) {
                    var4 = (var3 << 4) - SliderRenderer.field_h.field_n;
                    if (var4 > 16) {
                      var4 = 16;
                    }
                    SliderRenderer.field_h.draw(var4, 159);
                  }
                  var3 = -84 + IntrusiveDequeIterator.field_d;
                  if (var3 >= 0) {
                    var4 = 640 - 8 * var3;
                    if (var4 < 406) {
                      var4 = 406;
                    }
                    StrongCacheEntry.field_r.draw(var4, 112);
                  }
                  var3 = -134 + IntrusiveDequeIterator.field_d;
                  if (var3 >= 0) {
                    var4 = PendingAchievementSubmission.field_l.field_r * (3 + var3 + var3 * var3 / 2) / 20;
                    var5 = PendingAchievementSubmission.field_l.field_s * (3 - (-var3 - var3 * var3 / 2)) / 20;
                    PendingAchievementSubmission.field_l.drawScaled(320 - (var4 >> 1), 240 - (var5 >> 1), var4, var5);
                  }
                } else {
                  var3 = 166 - IntrusiveDequeIterator.field_d;
                  if (var3 >= 0) {
                    var4 = (var3 + (3 + var3 * var3 / 2)) * PendingAchievementSubmission.field_l.field_r / 20;
                    var5 = PendingAchievementSubmission.field_l.field_s * (var3 * var3 / 2 + var3 + 3) / 20;
                  } else {
                    if (var3 >= -3) {
                      var4 = PendingAchievementSubmission.field_l.field_r * (3 + var3) / 20;
                      var5 = PendingAchievementSubmission.field_l.field_s * (3 + var3) / 20;
                    } else {
                      var4 = 0;
                      var5 = 0;
                    }
                  }
                  PendingAchievementSubmission.field_l.drawScaled(320 - (var4 >> 1), 240 - (var5 >> 1), var4, var5);
                }
              }
            } else {
              CheckboxStyle.drawGameScene(param0 ^ 15706, 0);
            }
          }
          if (param0 != 15648) {
            return;
          }
          if (FullscreenStatusDialog.isFullscreenStatusOverlayActive(true)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, 640, 480);
            DialogAndOverlayRendering.drawOverlayPanel(false);
          }
          if (0 != AccountInputAndLoginState.field_i) {
            var3Lifetime1 = 256 * MidiPcmStream.field_q / 16;
            if (var3Lifetime1 > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_c, SoftwareRasterizer.field_g, 0, var3Lifetime1);
            }
          }
          if (ByteStorage.refreshLoginRetryDeadlineAndCheckMode(-1) &&
            !FullscreenStatusDialog.isFullscreenStatusOverlayActive(true)) {
            if (null != StartupLogoCompositor.field_c) {
              stackIn_88_0 = true;
            } else {
              stackIn_88_0 = MouseWheelInput.field_b;
            }
            RasterBuffer.drawStartupModalBackdrop(stackIn_88_0, 793);
          }
          DelegatingCanvas.drawRasterToCanvas(0, 0, (byte) 119, (java.awt.Canvas) (var11));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2_ref), "Transmogrify.B(" + param0 + ')');
        }
    }

    public Transmogrify() {
    }

    private final boolean loadGameAssets(byte param0, boolean param1) {
        int var8_int = 0;
        int var9_int = 0;
        int incrementValue$0 = 0;
        int incrementValue$2 = 0;
        LetterTile dupTemp$1 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5_int = 0;
        WordDictionary[] var5 = null;
        int var6_int = 0;
        WordLanguage var6 = null;
        LetterTile var7 = null;
        int var7_int = 0;
        LetterTile var8 = null;
        LetterTile var9 = null;
        int var10 = 0;
        Sprite var12 = null;
        Sprite[] var13 = null;
        Sprite var14 = null;
        WordDictionary[] var15 = null;
        WordDictionary[] var16 = null;
        LetterTile var17 = null;
        LetterTile var18 = null;
        byte[] var21 = null;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var5_intLifetime1;
        int var6_intLifetime1;
        int var6_intLifetime2;
        int var6_intLifetime3;
        var10 = field_A ? 1 : 0;
        try {
          if (null != NamedSpriteLoader.field_a) {
            if (AccountNameAvailabilityValidator.field_k.ensureIndexLoaded((byte) -116) &&
              AccountNameAvailabilityValidator.field_k.tryLoadGroupByName((byte) -98, "basic")) {
              if (NamedSpriteLoader.field_a.ensureIndexLoaded((byte) -120) &&
                NamedSpriteLoader.field_a.tryLoadAllGroups(param0 ^ -32065)) {
                if (BoundedRandomAccessFile.field_h.ensureIndexLoaded((byte) -116) &&
                  BoundedRandomAccessFile.field_h.tryLoadAllGroups(32031)) {
                  if (CachedArchiveSource.field_n.ensureIndexLoaded((byte) -117) &&
                    CachedArchiveSource.field_n.tryLoadAllGroups(32031)) {
                    if (LeaderboardPlayerEntry.field_d.ensureIndexLoaded((byte) -115) &&
                      LeaderboardPlayerEntry.field_d.tryLoadAllGroups(32031)) {
                      if (PendingAchievementProgressRequest.field_g.ensureIndexLoaded((byte) -128) &&
                        PendingAchievementProgressRequest.field_g.tryLoadGroupByName((byte) 123, "")) {
                        if (AccountRegistrationPanel.isStartupFeatureEnabled(false, 0) && (!PendingAchievementProgressRequest.field_g.ensureIndexLoaded((byte) -113) ||
                          !PendingAchievementProgressRequest.field_g.tryLoadGroupByName((byte) 121, "halloween"))) {
                          LoadingProgressState.setLoadingProgress((byte) 36, 50.0f, DialogMessagePane.formatArchiveLoadingStatus(EmailValidationError.field_e, (byte) 114, ArchiveProvider.field_c, PendingAchievementProgressRequest.field_g, "halloween"));
                          return false;
                        }
                        if (LoginCredentials.field_a.ensureIndexLoaded((byte) -118) &&
                          LoginCredentials.field_a.tryLoadAllGroups(32031)) {
                          if (!AccountNameAvailabilityValidator.field_k.tryLoadGroupByName((byte) 126, "arialish12")) {
                            LoadingProgressState.setLoadingProgress((byte) -128, 52.0f, DialogMessagePane.formatArchiveLoadingStatus(ByteStorage.field_a, (byte) 102, ClientAppletAndStartupResources.field_c, AccountNameAvailabilityValidator.field_k, "arialish12"));
                            return false;
                          }
                          if (!SessionGameApplet.field_y.tryLoadGroupByName((byte) 118, "arialish12")) {
                            LoadingProgressState.setLoadingProgress((byte) -125, 52.0f, DialogMessagePane.formatArchiveLoadingStatus(ByteStorage.field_a, (byte) 106, ClientAppletAndStartupResources.field_c, AccountNameAvailabilityValidator.field_k, "arialish12"));
                            return false;
                          }
                          if (!AccountNameAvailabilityValidator.field_k.tryLoadGroupByName((byte) -13, "arialish20")) {
                            LoadingProgressState.setLoadingProgress((byte) 83, 53.0f, DialogMessagePane.formatArchiveLoadingStatus(ByteStorage.field_a, (byte) 106, ClientAppletAndStartupResources.field_c, AccountNameAvailabilityValidator.field_k, "arialish20"));
                            return false;
                          }
                          if (!SessionGameApplet.field_y.tryLoadGroupByName((byte) 117, "arialish20")) {
                            LoadingProgressState.setLoadingProgress((byte) -123, 53.0f, DialogMessagePane.formatArchiveLoadingStatus(ByteStorage.field_a, (byte) 123, ClientAppletAndStartupResources.field_c, AccountNameAvailabilityValidator.field_k, "arialish20"));
                            return false;
                          }
                          if (LogoPoseCalculator.field_a.ensureIndexLoaded((byte) -124) &&
                            LogoPoseCalculator.field_a.tryLoadAllGroups(32031)) {
                            LoadingProgressState.setLoadingProgress((byte) 17, 73.0f, EmailValidationError.field_c);
                            if (!param1) {
                              return false;
                            }
                            MatchingFieldValidator.resetOverlayDialogs((byte) -121);
                            this.renderFrame(15648);
                            InputValidationIssue.field_a = new SoundCache(NamedSpriteLoader.field_a, BoundedRandomAccessFile.field_h);
                            FullscreenFocusCanvas.field_d[0] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans16_button_click").toPcmSample();
                            FullscreenFocusCanvas.field_d[1] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans01_submit_accept").toPcmSample();
                            FullscreenFocusCanvas.field_d[2] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans02_submit_decline").toPcmSample();
                            FullscreenFocusCanvas.field_d[3] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans03_place_tile_1").toPcmSample();
                            FullscreenFocusCanvas.field_d[4] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans04_place_tile_2").toPcmSample();
                            FullscreenFocusCanvas.field_d[5] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans05_place_tile_3").toPcmSample();
                            FullscreenFocusCanvas.field_d[6] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans06_incorrect_letter").toPcmSample();
                            FullscreenFocusCanvas.field_d[7] = SynthesizedSoundEffect.loadByName(NamedSpriteLoader.field_a, "", "trans07_popup_warning").toPcmSample();
                            InteractiveWidget.field_u = PcmSampleStream.createForPlaybackRate(FullscreenFocusCanvas.field_d[1], 100, 255);
                            NamedSpriteLoader.field_a = null;
                            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
                            return false;
                          }
                          LoadingProgressState.setLoadingProgress((byte) -4, 54.0f, MouseWheelInput.formatArchiveGroupLoadingProgress(LogoPoseCalculator.field_a, (byte) -38));
                          return false;
                        }
                        LoadingProgressState.setLoadingProgress((byte) 11, 51.0f, DialogMessagePane.formatArchiveLoadingStatus(ByteStorage.field_a, (byte) 75, ClientAppletAndStartupResources.field_c, LoginCredentials.field_a, ""));
                        return false;
                      }
                      LoadingProgressState.setLoadingProgress((byte) -128, 50.0f, DialogMessagePane.formatArchiveLoadingStatus(GameMenuScreen.field_a, (byte) 73, AccountAndGraphicsLoadingResources.field_f, PendingAchievementProgressRequest.field_g, ""));
                      return false;
                    }
                    LoadingProgressState.setLoadingProgress((byte) -128, 49.0f, DialogMessagePane.formatArchiveLoadingStatus(ClientAppletAndStartupResources.field_d, (byte) 97, LoginMethod.field_e, LeaderboardPlayerEntry.field_d, ""));
                    return false;
                  }
                  LoadingProgressState.setLoadingProgress((byte) 25, 48.0f, ImageProducerRasterBuffer.formatArchiveLoadingProgress(LoginMethod.field_e, CachedArchiveSource.field_n, 0, ClientAppletAndStartupResources.field_d, 32389));
                  return false;
                }
                LoadingProgressState.setLoadingProgress((byte) -10, 2.0f, DialogMessagePane.formatArchiveLoadingStatus(ClientAppletAndStartupResources.field_d, (byte) 74, LoginMethod.field_e, BoundedRandomAccessFile.field_h, ""));
                return false;
              }
              LoadingProgressState.setLoadingProgress((byte) 90, 1.0f, DialogMessagePane.formatArchiveLoadingStatus(LabeledWidgetContainer.field_H, (byte) 71, IndexedSpriteState.field_e, NamedSpriteLoader.field_a, ""));
              return false;
            }
            LoadingProgressState.setLoadingProgress((byte) -121, 0.0f, DialogMessagePane.formatArchiveLoadingStatus(GameMenuScreen.field_a, (byte) 100, AccountAndGraphicsLoadingResources.field_f, AccountNameAvailabilityValidator.field_k, "basic"));
            return false;
          }
          if (null != BoundedRandomAccessFile.field_h) {
            LoadingProgressState.setLoadingProgress((byte) -121, 74.0f, EmailValidationError.field_c);
            this.renderFrame(15648);
            FullscreenFocusCanvas.field_d[10] = VorbisSample.loadByName(BoundedRandomAccessFile.field_h, "", "trans14_crowd_cheer_long").decodeAllToPcm();
            FullscreenFocusCanvas.field_d[11] = VorbisSample.loadByName(BoundedRandomAccessFile.field_h, "", "trans15_crowd_cheer_short").decodeAllToPcm();
            var3_int = 95190;
            var4 = 275371;
            FullscreenFocusCanvas.field_d[9] = SocketConnector.copyAudioSampleRange(var4, 0, var3_int, FullscreenFocusCanvas.field_d[10]);
            FullscreenFocusCanvas.field_d[8] = SocketConnector.copyAudioSampleRange(FullscreenFocusCanvas.field_d[10].field_l.length, 0, var4, FullscreenFocusCanvas.field_d[10]);
            FullscreenFocusCanvas.field_d[12] = SocketConnector.copyAudioSampleRange(FullscreenFocusCanvas.field_d[10].field_l.length, 0, var3_int, FullscreenFocusCanvas.field_d[10]);
            BoundedRandomAccessFile.field_h = null;
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
            return false;
          }
          if (null != LeaderboardPlayerEntry.field_d) {
            LoadingProgressState.setLoadingProgress((byte) -125, 75.0f, IntHashTable.field_f);
            this.renderFrame(15648);
            AlternateUsernameLoginCredentials.field_u = new MusicTrack[10];
            AlternateUsernameLoginCredentials.field_u[0] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify intro jingle");
            AlternateUsernameLoginCredentials.field_u[1] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify 1-3");
            AlternateUsernameLoginCredentials.field_u[2] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify 4-6");
            AlternateUsernameLoginCredentials.field_u[3] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify 7-9");
            AlternateUsernameLoginCredentials.field_u[4] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify 10");
            AlternateUsernameLoginCredentials.field_u[5] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify linking jingle");
            AlternateUsernameLoginCredentials.field_u[6] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify title");
            AlternateUsernameLoginCredentials.field_u[7] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify complete well jingle");
            AlternateUsernameLoginCredentials.field_u[8] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify complete ok jingle");
            AlternateUsernameLoginCredentials.field_u[9] = MusicTrack.load(LeaderboardPlayerEntry.field_d, "", "transmogrify complete poor jingle");
            LeaderboardPlayerEntry.field_d = null;
            ArchiveIndex.resetFrameTimingAndInputHistory(param0 - 6395);
            return false;
          }
          if (CachedArchiveSource.field_n != null) {
            for (var3_intLifetime1 = 0; 10 > var3_intLifetime1; var3_intLifetime1++) {
              if (AlternateUsernameLoginCredentials.field_u[var3_intLifetime1] != null &&
                !GuestPlayConfirmationForm.field_D.prepareTrackSamples(176400, false, InputValidationIssue.field_a, AlternateUsernameLoginCredentials.field_u[var3_intLifetime1], CachedArchiveSource.field_n)) {
                return false;
              }
            }
            GuestPlayConfirmationForm.field_D.releasePatchSampleIds(true);
            InputValidationIssue.field_a = null;
            CachedArchiveSource.field_n = null;
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
            return false;
          }
          if (null == AppletSessionCookieWriter.field_a &&
            null == IntrusiveNode.field_d) {
            LoadingProgressState.setLoadingProgress((byte) -125, 92.0f, AppletHostLookup.field_b);
            this.renderFrame(param0 ^ -15744);
            AppletSessionCookieWriter.field_a = MusicPatchPcmStream.loadIndexedSpritesByName((byte) -43, AccountNameAvailabilityValidator.field_k, "", "arialish20");
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
            return false;
          }
          if (RichTextWidget.field_A == null) {
            var21 = SessionGameApplet.field_y.getFileByName("", (byte) 92, "arialish20");
            IntrusiveNode.field_d = ProxyAuthenticationRequiredException.createBitmapFontFromGlyphSprites(var21, 98, AppletSessionCookieWriter.field_a);
            DialogAndOverlayRendering.field_a = TileLayoutAndRequestSupport.loadBitmapFontByName(PendingAchievementProgressRequest.field_g, "", 32, LoginCredentials.field_a, "arialish20narrow");
            RichTextWidget.field_A = TextLayoutAndTileSupport.buildBitmapFontFromGlyphSprites(AppletSessionCookieWriter.field_a, param0 ^ -96, var21, 255, 119);
            RichTextWidget.field_A.field_K[1] = new int[]{0, 16777215, 7829367};
            OverlayFontSetup.field_a = PendingScoreSubmission.loadSpriteFontByName("", AccountNameAvailabilityValidator.field_k, (byte) 72, SessionGameApplet.field_y, "arialish12");
            AppletSessionCookieWriter.field_a = null;
            IntrusiveNode.field_d.setInlineSprites(TextLayout.field_c, (int[]) null);
            OverlayFontSetup.field_a.setInlineSprites(TextLayout.field_c, (int[]) null);
            LoginPanel.field_z = NamedSpriteLoader.loadSpriteByName("basic", "unachieved", AccountNameAvailabilityValidator.field_k, param0 ^ 33);
            MusicPatchEnvelope.padSpriteDimensionsToMultipleOfFour(LoginPanel.field_z, (byte) 59);
            var4Lifetime1 = IntrusiveNode.field_d.field_t + IntrusiveNode.field_d.field_y;
            RasterClipAndTutorialResources.field_a = NamedSpriteLoader.loadSpriteByName("basic", "orbcoin", AccountNameAvailabilityValidator.field_k, param0 ^ 33);
            AccountNameAvailabilityValidator.field_k = null;
            SessionGameApplet.field_y = null;
            DialogAndOverlayRendering.field_b = new Sprite(var4Lifetime1, var4Lifetime1);
            DialogAndOverlayRendering.field_b.bindAsRenderTarget();
            RasterClipAndTutorialResources.field_a.drawDownscaledAreaAveraged(0, 0, var4Lifetime1, var4Lifetime1);
            RasterClipAndTutorialResources.field_a = null;
            DualLinkNode.field_k.setAsRasterTarget(115);
            NameSuggestionsPanel.field_B = NamedSpriteLoader.loadSpriteByName("", "background", PendingAchievementProgressRequest.field_g, param0 - 28);
            StripedProgressWidget.field_F = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 127, "", "hostanims_uniq");
            ModalDialog.field_B = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 125, "", "dialog_frame");
            SecondaryNodeDeque.field_h = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 125, "", "button_frame");
            TextLayoutAndTileSupport.field_c = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 121, "", "button_frame_hi");
            GuestPlayConfirmationForm.field_x = new TintedButtonSprites(MusicPatchPcmStream.loadIndexedSpritesByName((byte) -43, PendingAchievementProgressRequest.field_g, "var_button", ""));
            var5_int = IntrusiveNode.field_d.stringWidth(CountdownAndDialogAssets.countdownLabels[0]);
            var6_int = IntrusiveNode.field_d.stringWidth(CountdownAndDialogAssets.countdownLabels[1]);
            if (var5_int < var6_int) {
              var5_int = var6_int;
            }
            var6_intLifetime3 = IntrusiveNode.field_d.stringWidth(CountdownAndDialogAssets.countdownLabels[2]);
            LoginPacketAndOverlayResources.field_b = new Sprite[3];
            if (var6_intLifetime3 > var5_int) {
              var5_int = var6_intLifetime3;
            }
            var5_int += 16;
            var7_int = 4 + IntrusiveNode.field_d.field_y + IntrusiveNode.field_d.field_t;
            for (var8_int = 0; var8_int < 3; var8_int++) {
              LoginPacketAndOverlayResources.field_b[var8_int] = new Sprite(var5_int, var7_int);
              LoginPacketAndOverlayResources.field_b[var8_int].bindAsRenderTarget();
              ArchiveSourceManager.drawNineSliceFrame(var7_int, ModalDialog.field_B, -28018, 0, 0, var5_int);
              for (var9_int = 0; SoftwareRasterizer.field_h.length > var9_int; var9_int++) {
                if (SoftwareRasterizer.field_h[var9_int] != 0 &&
                  7500402 > SoftwareRasterizer.field_h[var9_int]) {
                  SoftwareRasterizer.field_h[var9_int] = 7500402;
                }
              }
              IntrusiveNode.field_d.drawCentred(CountdownAndDialogAssets.countdownLabels[var8_int], var5_int >> 1, IntrusiveNode.field_d.field_y + 2, 1, -1);
            }
            DualLinkNode.field_k.setAsRasterTarget(param0 + 199);
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
            return false;
          }
          if (param0 != -96) {
            field_B = (String) null;
          }
          if (null == GameScenarioDefinition.field_r[4]) {
            ContentTransitionDialog.field_R = NamedSpriteLoader.loadSpriteByName("", "logo_highscores", PendingAchievementProgressRequest.field_g, param0 ^ 118);
            ModalDialog.field_y = NamedSpriteLoader.loadSpriteByName("", "logo_achievements", PendingAchievementProgressRequest.field_g, 58);
            SpriteState.field_t = NamedSpriteLoader.loadSpriteByName("", "logo_instructions", PendingAchievementProgressRequest.field_g, -33);
            AccountServiceResult.field_e = QueuedServiceRequest.createRadialBackgroundSprite((byte) -122);
            LoginCredentials.field_d = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 121, "", "frame_trans");
            DisplayNameSelectionPanel.field_C = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 123, "", "frame_trans_inner");
            SecondaryNodeDeque.field_d = NamedSpriteLoader.loadSpriteByName("", "banner", PendingAchievementProgressRequest.field_g, 71);
            GameScenarioDefinition.field_r[4] = new Sprite(640, 480);
            var12 = new Sprite(640, 480);
            var12.bindAsRenderTarget();
            ArchiveSourceManager.drawNineSliceFrame(377, DisplayNameSelectionPanel.field_C, -28018, 258, 72, 361);
            ModalDialog.field_y.drawSilhouette(337, 14, 0);
            for (var4Lifetime2 = 0; var4Lifetime2 < SoftwareRasterizer.field_h.length; var4Lifetime2++) {
              if (SoftwareRasterizer.field_h[var4Lifetime2] != 0) {
                SoftwareRasterizer.field_h[var4Lifetime2] = 16777215;
              }
            }
            GameScenarioDefinition.field_r[4].bindAsRenderTarget();
            AccountServiceResult.field_e.drawOpaque(0, 0);
            if (!AccountRegistrationPanel.isStartupFeatureEnabled(false, 0)) {
              NamedSpriteLoader.loadSpriteByName("", "achievementsbg_nobox", PendingAchievementProgressRequest.field_g, -126).draw(0, 0);
            } else {
              NamedSpriteLoader.loadSpriteByName("halloween", "achievementsbg_nobox", PendingAchievementProgressRequest.field_g, 18).draw(0, 0);
            }
            var12.drawWithOpacity(0, 0, 166);
            IntrusiveNode.drawTintedNineSliceFrame(LoginCredentials.field_d, 377, 7, 258, 2363394, 361, 72);
            ModalDialog.field_y.draw(337, 14);
            GameScenarioDefinition.field_r[6] = GameScenarioDefinition.field_r[4];
            GameScenarioDefinition.field_r[1] = new Sprite(640, 480);
            GameScenarioDefinition.field_r[1].bindAsRenderTarget();
            AccountServiceResult.field_e.drawOpaque(0, 0);
            if (!AccountRegistrationPanel.isStartupFeatureEnabled(false, 0)) {
              NamedSpriteLoader.loadSpriteByName("", "pausemenu_nobox", PendingAchievementProgressRequest.field_g, ~param0).draw(0, 0);
            } else {
              NamedSpriteLoader.loadSpriteByName("halloween", "pausemenu_nobox", PendingAchievementProgressRequest.field_g, -127).draw(0, 0);
            }
            IntrusiveNode.drawTintedNineSliceFrame(LoginCredentials.field_d, 347, param0 + 103, 140, 2363394, 361, 72);
            IntrusiveNode.drawTintedNineSliceFrame(DisplayNameSelectionPanel.field_C, 347, 7, 140, 16777215, 361, 72);
            SecondaryNodeDeque.field_d.draw(219, 14);
            DualLinkNode.field_k.setAsRasterTarget(param0 ^ -47);
            GameScenarioDefinition.field_r[7] = GameScenarioDefinition.field_r[1];
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
            return false;
          }
          if (GameScenarioDefinition.field_r[0] == null) {
            if (AccountRegistrationPanel.isStartupFeatureEnabled(false, 0)) {
              GameScenarioDefinition.field_r[0] = NanoFrameTimer.decodeSpriteFromPixelData(NamedSpriteLoader.loadSpriteByName("halloween", "mainmenu_packed", PendingAchievementProgressRequest.field_g, -125), false, (byte) 101);
            } else {
              GameScenarioDefinition.field_r[0] = NanoFrameTimer.decodeSpriteFromPixelData(NamedSpriteLoader.loadSpriteByName("", "mainmenu_packed", PendingAchievementProgressRequest.field_g, -5), false, (byte) -93);
            }
            GameScenarioDefinition.field_r[0].bindAsRenderTarget();
            SecondaryNodeDeque.field_d.draw(219, 21);
            GameScenarioDefinition.field_r[3] = NamedSpriteLoader.loadSpriteByName("", "instructions_bg", PendingAchievementProgressRequest.field_g, -128);
            GameScenarioDefinition.field_r[5] = GameScenarioDefinition.field_r[1];
            AccountRegistrationPanel.field_K = NamedSpriteLoader.loadSpriteByName("", "tile", PendingAchievementProgressRequest.field_g, param0 + 149);
            MouseWheelInput.field_a = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 122, "", "sparkles");
            DirectByteStorage.field_d = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 122, "", "sparkle_array");
            RichTextLayout.field_h = new Sprite(640, 480);
            RichTextLayout.field_h.bindAsRenderTarget();
            AccountServiceResult.field_e.drawOpaque(0, 0);
            NamedSpriteLoader.loadSpriteByName("", "spikes", PendingAchievementProgressRequest.field_g, 45).draw(0, 0);
            GameScenarioDefinition.field_r[2] = new Sprite(640, 480);
            GameScenarioDefinition.field_r[2].bindAsRenderTarget();
            RichTextLayout.field_h.drawOpaque(0, 0);
            if (AccountRegistrationPanel.isStartupFeatureEnabled(false, 0)) {
              NamedSpriteLoader.loadSpriteByName("halloween", "highscorebg_nobox", PendingAchievementProgressRequest.field_g, -127).draw(0, 0);
            } else {
              NamedSpriteLoader.loadSpriteByName("", "highscorebg_nobox", PendingAchievementProgressRequest.field_g, -126).draw(0, 0);
            }
            ContentTransitionDialog.field_R.draw(10, 10);
            IntrusiveNode.drawTintedNineSliceFrame(LoginCredentials.field_d, 377, 7, 217, 2363394, 361, 20);
            IntrusiveNode.drawTintedNineSliceFrame(DisplayNameSelectionPanel.field_C, 377, param0 + 103, 217, 16777215, 361, 20);
            DualLinkNode.field_k.setAsRasterTarget(117);
            PendingAchievementSubmission.field_l = NamedSpriteLoader.loadSpriteByName("", "intro_bigstar", PendingAchievementProgressRequest.field_g, param0 ^ -58);
            UpdateHandshakeAndSpriteResources.field_c = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 124, "", "intro_stars");
            SliderRenderer.field_h = NamedSpriteLoader.loadSpriteByName("", "intro_host", PendingAchievementProgressRequest.field_g, -124);
            StrongCacheEntry.field_r = NamedSpriteLoader.loadSpriteByName("", "intro_hostess", PendingAchievementProgressRequest.field_g, 95);
            ArchiveRequest.field_s = NanoFrameTimer.decodeSpriteFromPixelData(NamedSpriteLoader.loadSpriteByName("", "intro_logo_packed", PendingAchievementProgressRequest.field_g, param0 - 31), false, (byte) 126);
            ArchiveRequest.field_s.trimTransparentBorders();
            LoginCredentials.field_d = null;
            DisplayNameSelectionPanel.field_C = null;
            SecondaryNodeDeque.field_d = null;
            AccountServiceResult.field_e = null;
            AccountNameValidationResult.field_h = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 126, "", "achievements");
            var13 = AccountNameValidationResult.field_h;
            for (var4Lifetime3 = 0; var13.length > var4Lifetime3; var4Lifetime3++) {
              var14 = var13[var4Lifetime3];
              MusicPatchEnvelope.padSpriteDimensionsToMultipleOfFour(var14, (byte) 110);
            }
            if (AccountRegistrationPanel.isStartupFeatureEnabled(false, 0)) {
              SliderRenderer.field_h = NamedSpriteLoader.loadSpriteByName("halloween", "intro_host", PendingAchievementProgressRequest.field_g, -128);
              StrongCacheEntry.field_r = NamedSpriteLoader.loadSpriteByName("halloween", "intro_hostess", PendingAchievementProgressRequest.field_g, 59);
              StripedProgressWidget.field_F = ContextualRuntimeException.loadSpriteFramesByName(PendingAchievementProgressRequest.field_g, (byte) 127, "halloween", "hostanims_uniq");
              GameScenarioDefinition.field_r[3] = NamedSpriteLoader.loadSpriteByName("halloween", "instructions_bg", PendingAchievementProgressRequest.field_g, -12);
              NameSuggestionsPanel.field_B = NamedSpriteLoader.loadSpriteByName("halloween", "background", PendingAchievementProgressRequest.field_g, 19);
            }
            OverlayFontSetup.configureOverlayFonts(IntrusiveNode.field_d, param0 + 98, 400, IntrusiveNode.field_d);
            MusicPatchPcmStream.configureOverlayLayout(16, (byte) 108, 8, 2, new NineSliceSpriteRenderer(SecondaryNodeDeque.field_h), new NineSliceSpriteRenderer(TextLayoutAndTileSupport.field_c));
            LoadingProgressState.setProgressDialogBorder(new NineSliceSpriteRenderer(ModalDialog.field_B), 10, 10, param0 + 211);
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
            return false;
          }
          if (LogoPoseCalculator.field_a == null) {
            for (var3_intLifetime2 = 0; var3_intLifetime2 < 8; var3_intLifetime2++) {
              MusicPatchPcmStream.field_l[var3_intLifetime2] = new GameMenuScreen(var3_intLifetime2);
            }
            CachedArchiveSource.field_q = 0;
            TextLinkRenderer.measureAccountLabelAndMenuMetrics(118);
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
            return true;
          }
          LoadingProgressState.setLoadingProgress((byte) -11, 93.0f, EmailFormatValidator.field_k);
          this.renderFrame(param0 + 15744);
          var15 = ContextualRuntimeException.loadWordDictionaries(param0 + 12, LogoPoseCalculator.field_a);
          var4Lifetime4 = 0;
          for (var5_intLifetime1 = 0; var5_intLifetime1 < var15.length; var5_intLifetime1++) {
            if (var15[var5_intLifetime1] != null) {
              var4Lifetime4++;
            }
          }
          incrementValue$0 = var4Lifetime4;
          var4Lifetime4--;
          var16 = new WordDictionary[incrementValue$0];
          var5 = var16;
          for (var6_intLifetime1 = var15.length - 1; var6_intLifetime1 >= 0; var6_intLifetime1--) {
            if (var15[var6_intLifetime1] != null) {
              incrementValue$2 = var4Lifetime4;
              var4Lifetime4--;
              var5[incrementValue$2] = var15[var6_intLifetime1];
            }
          }
          BufferedRandomAccessFile.field_l = new WordLanguage[var16.length];
          for (var6_intLifetime2 = 0; var6_intLifetime2 < BufferedRandomAccessFile.field_l.length; var6_intLifetime2++) {
            BufferedRandomAccessFile.field_l[var6_intLifetime2] = new WordLanguage(PendingAchievementProgressRequest.field_g, LoginCredentials.field_a, var16[var6_intLifetime2]);
            if (BufferedRandomAccessFile.field_l[var6_intLifetime2].field_j.equals(ClientConnectionState.field_d)) {
              PendingScoreSubmission.field_n = var6_intLifetime2;
            }
          }
          var6 = BufferedRandomAccessFile.field_l[PendingScoreSubmission.field_n];
          var17 = NodeHashTableIterator.createLetterTile(SharedTextAndAccountResults.field_d, 1, var6, (byte) 60, var6.field_d.charAt(0));
          var17.destinationX = 1000;
          var8 = var17;
          var8.x = 1000;
          ValidationStatusWidget.captureIndexedTileSprite(1, 1, var17, 0);
          TextLayout.field_c[1].field_h = var6.field_c.field_D + 8;
          var17.recycleTile(1);
          dupTemp$1 = NodeHashTableIterator.createLetterTile(SharedTextAndAccountResults.field_d, 1, var6, (byte) 88, var6.field_n.charAt(1));
          GameSessionSummary.field_p = dupTemp$1;
          var18 = dupTemp$1;
          var7 = var18;
          var7.destinationX = 1000;
          var9 = var7;
          var9.x = 1000;
          var7.doublesWordScore = true;
          ValidationStatusWidget.captureIndexedTileSprite(1, 2, var18, 0);
          PendingAchievementProgressRequest.field_g = null;
          LogoPoseCalculator.field_a = null;
          TextLayout.field_c[2].field_h = 8 + var6.field_c.field_D;
          LoginCredentials.field_a = null;
          ArchiveIndex.resetFrameTimingAndInputHistory(param0 ^ 6405);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var3), "Transmogrify.E(" + param0 + ',' + param1 + ')');
        }
    }

    final void initializeGame(int param0) {
        this.initializeFramework(8, param0 ^ -10, 13, 9, 11, 0, false, 10);
        MidiPcmStream var2 = new MidiPcmStream();
        if (param0 != -9) {
          return;
        }
        try {
          var2.setChannelProgram(128, 9, -23780);
          ArchiveNetworkClient.initializeGameAudio((java.awt.Component) ((Object) AchievementNotice.field_k), 22050, -21, ClientClockAndArchiveSupport.field_b, var2, true);
          OverlayTextAndClientControls.setMusicVolume(128, (byte) -119);
          StartupLogoAndArchiveText.field_b = 4473924;
          field_D = 128;
          SecondaryNodeDeque.field_b = 255;
          this.configureOptionalPacketHandlers(true, false, false, false, (byte) 9);
          TextLayout.field_c = new IndexedSprite[3];
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "Transmogrify.F(" + param0 + ')');
        }
    }

    private final void startMenuAudio(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (!IntrusiveDeque.isInteractiveLoginEnabled((byte) 126) &&
            WidgetStyleNodeBase.field_n == null) {
            WidgetStyleNodeBase.field_n = LogoPoseCalculator.queueGameLoadRequest((byte) 12, 4);
          }
          MidiNoteMask.switchMusicTrackAtDefaultVolume(param0 - 15099, false, AlternateUsernameLoginCredentials.field_u[0]);
          if (param0 != 32198) {
            this.clearAppletStatics(9);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "Transmogrify.A(" + param0 + ')');
        }
    }

    final static boolean canLeaveGameForLogin(boolean param0) {
        RuntimeException var1 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            return true;
          }
          field_E = (String) null;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "Transmogrify.C(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize("transmogrify", false, 12);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "Transmogrify.init()");
        }
    }

    private final void initializeGameArchives(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != LoginCredentialType.field_d) {
            CacheEntry.loadLocalizedGameText(LoginCredentialType.field_d, (byte) 119);
            LoginCredentialType.field_d = null;
            ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
          }
          PendingAchievementProgressRequest.field_g = MatchingFieldValidator.openGameArchive((byte) -82, 1);
          NamedSpriteLoader.field_a = MatchingFieldValidator.openGameArchive((byte) -82, 2);
          BoundedRandomAccessFile.field_h = MatchingFieldValidator.openGameArchive((byte) -82, 3);
          CachedArchiveSource.field_n = MatchingFieldValidator.openGameArchive((byte) -82, 4);
          LeaderboardPlayerEntry.field_d = MatchingFieldValidator.openGameArchive((byte) -82, 5);
          LogoPoseCalculator.field_a = MatchingFieldValidator.openGameArchive((byte) -82, 6);
          LoginCredentials.field_a = MatchingFieldValidator.openGameArchive((byte) -82, 7);
          DisplayNameAndTextResources.populateLocalizedMenuLabels(22);
          if (param0 != -7632) {
            Transmogrify.readIncomingString(115);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "Transmogrify.G(" + param0 + ')');
        }
    }

    final void clearAppletStatics(int param0) {
        try {
          Transmogrify.clearStaticReferences(0);
          IntrusiveDeque.clearStaticReferences((byte) -115);
          UpdateServerConnector.clearStaticReferences((byte) 67);
          WidgetStyleNodeBase.clearStaticReferences(false);
          StartupLogoCompositor.clearStaticReferences(-31455);
          ClientAppletAndStartupResources.clearStaticReferences(true);
          ArchiveNetworkClient.clearStaticReferences(-21);
          DiskCacheWorker.clearStaticReferences(107);
          ArchiveSourceManager.clearStaticReferences((byte) 127);
          BufferedRandomAccessFile.clearStaticReferences(-11509);
          BufferedSocket.clearStaticReferences(-102);
          ResourceArchive.clearStaticReferences(-120);
          SessionGameApplet.clearStaticReferences((byte) -49);
          ContextualRuntimeException.clearSharedClientReferences(6);
          GameApplet.clearAppletStyleAndPasswordPrompt(-121);
          AsyncUrlDownload.resetStaticState((byte) -62);
          GameKeyHandler.clearStaticReferences((byte) -127);
          MouseInputHandler.clearStaticReferences(74);
          MouseWheelInput.resetStaticState(false);
          SoftwareRasterizer.clearStaticReferences();
          ArchiveAndClientRequestSupport.clearStaticReferences(0);
          AppletSessionCookieWriter.clearStaticReferences(param0 - 5);
          PacketBuffer.clearStaticReferences((byte) -99);
          ClientClockAndArchiveSupport.resetStaticState((byte) -124);
          DecodedSpritePixels.clearStaticReferences(122);
          WhirlpoolAndFullscreenPrompt.clearStaticReferences(false);
          LoadingProgressState.clearLoadingProgressResources(true);
          FullscreenAndSoundFactories.clearStaticReferences(100);
          LanguageLoadingAndAchievementSupport.clearStaticReferences((byte) 68);
          AccountAndGraphicsLoadingResources.clearStaticReferences(param0 ^ 3);
          GameSessionSummary.clearStaticReferences((byte) -121);
          AppletLinksAndLoginPanel.clearStaticReferences(42);
          Cp1252ExtensionTable.clearStaticReferences((byte) 22);
          DisplayNameAndTextResources.clearStaticReferences(-21068);
          FrameTimer.clearStaticReferences(0);
          RasterBuffer.clearStaticReferences((byte) 119);
          StartupResourceLoader.clearStaticReferences(127);
          FullscreenFocusCanvas.clearFullscreenCanvasStaticReferences(-1);
          ViewportSizingController.clearStaticReferences((byte) 100);
          TintedButtonSprites.clearStaticReferences((byte) -28);
          SoundCache.clearStaticReferences(116);
          GameMenuScreen.clearStaticReferences((byte) -60);
          WordLanguage.clearStaticReferences((byte) -41);
          UpdateHandshakeAndSpriteResources.clearStaticReferences(9);
          IntrusiveNode.resetStaticState(false);
          MidiPcmStream.resetStaticState(-122);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearStaticReferences(false);
          AudioOutput.clearStaticReferences();
          CrossfadingMidiPcmStream.clearStaticReferences(param0 ^ 111);
          StartupLogoAndLoginPreferences.resetStaticState(true);
          MenuSelectionInput.clearStaticReferences(-84);
          NineSliceSpriteRenderer.clearStaticReferences((byte) -119);
          LogoPoseCalculator.clearStaticReferences((byte) 108);
          BitmapFont.clearStaticReferences();
          LoginPacketAndOverlayResources.clearStaticReferences(true);
          LoadingLabelAndScreenOptionIcons.clearStaticReferences((byte) -101);
          ArchiveIndex.clearStaticReferences((byte) 99);
          GzipDecompressor.clearStaticReferences(69);
          ArchiveProvider.clearStaticReferences((byte) -46);
          WordDictionary.resetStaticState(1);
          AccountInputAndLoginState.clearStaticReferences((byte) 103);
          ConnectionErrorAndDialogLayout.clearStaticReferences((byte) -24);
          ModalDialogHost.clearStaticReferences(param0 ^ param0);
          AccountCreationResultPanel.clearStaticReferences(true);
          ProgressDialog.clearStaticReferences((byte) 4);
          StandardContentDialog.releaseDeclaredStaticReferences(param0 - 2394);
          ProgressMessageDialog.releaseDeclaredStaticReferences(param0 ^ 107);
          AccountRegistrationPanel.clearStaticReferences((byte) 66);
          GuestPlayConfirmationForm.clearStaticReferences(486302657);
          LoginPanel.clearStaticReferences(param0 + 124);
          DisplayNameSelectionPanel.clearStaticReferences(-123);
          LoginFieldValue.clearStaticReferences((byte) -15);
          MenuTheme.clearStaticReferences((byte) -126);
          SoundEffectsAndDateLabels.clearStaticReferences(96);
          SynthesizerVoice.clearStaticReferences();
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          OverlayFontSetup.clearStaticReferences((byte) 35);
          DualLinkNode.clearDeclaredStaticReferences((byte) 18);
          IndexedSpriteState.clearStaticReferences(false);
          SpriteState.clearStaticReferences((byte) 99);
          GameSessionPacketDecoder.clearUpdateConnectionMessages((byte) 92);
          ScoreSubmissionPacketWriter.clearLoadingTextMessages((byte) -110);
          TileRack.clearStaticReferences((byte) -119);
          LongKeyObjectTable.clearStaticReferences(102);
          LetterTile.clearSharedTileResources((byte) -15);
          TileLayoutAndRequestSupport.clearStaticReferences(-124);
          BitPacketBuffer.clearStaticReferences(param0 ^ 252);
          ClientErrorReporter.clearStaticReferences(1);
          OverlayTextAndClientControls.resetStaticState(0);
          TextLayoutAndTileSupport.clearStaticReferences((byte) 26);
          SoundPlaybackAndDrawingState.clearStaticReferences(param0 ^ 2);
          WeekdayNamesAndMenuAssets.resetStaticState(126);
          LoginCredentialType.clearStaticReferences((byte) -119);
          LoginCredentials.clearStaticReferences(false);
          IsaacRandom.clearStaticReferences((byte) 118);
          CountdownAndDialogAssets.clearStaticReferences(true);
          PcmOutputWorker.clearStaticReferences(-106);
          DelayedPcmStream.clearStaticReferences(0);
          SocketArchiveNetworkClient.clearStaticReferences((byte) 107);
          SecondaryLinkDeque.clearStaticReferences(-123);
          NetworkArchiveRequest.clearStaticReferences(124);
          SectorCacheStore.clearStaticReferences((byte) 116);
          CachedArchiveSource.clearArchiveAndStatusResources((byte) 113);
          BoundedRandomAccessFile.clearStaticReferences(54);
          GameSubmissionSupport.clearSharedSoundArray((byte) 66);
          ArchiveRequest.clearStaticReferences(true);
          SocketConnector.clearStaticReferences(0);
          WhirlpoolHasher.clearStaticReferences(7);
          IntHashTable.clearStaticReferences(8192);
          ByteStorage.clearStaticReferences(48);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences((byte) -37);
          ClientExceptionFactory.resetStaticState(807);
          FullscreenStatusDialog.releaseDeclaredStaticReferences(5);
          StartupLogoAndArchiveText.clearStaticReferences((byte) 125);
          DefaultTextWidgetRenderer.clearNameCharacterTable(95);
          RasterViewport.clearStaticReferences();
          OverlayTextAndLoginSupport.clearStaticReferences((byte) -104);
          MeshMaterial.clearStaticReferences(-27273);
          SoftwareMesh.clearStaticReferences(62);
          StartupLogoRenderer.clearStaticReferences(false);
          QuickChatAndAccountPrompts.clearStaticReferences(param0 ^ 3);
          AccountNameAndEmailValidation.resetStaticState(103);
          DisplayNameAndMenuLayout.resetStaticState(false);
          SharedTextAndAccountResults.clearStaticReferences((byte) -79);
          LeaderboardAndShuffleText.clearStaticReferences((byte) -42);
          AccountNameSuggestionText.clearStaticReferences(-116);
          WidgetStyleDefinition.clearStaticReferences((byte) -79);
          SecondaryLinkHashTable.clearStaticReferences((byte) 83);
          DelegatingCanvas.clearSeedFileReference(param0 ^ -23430);
          RasterClipAndTutorialResources.clearStaticReferences(param0 + 18123);
          ReflectionCheckRequest.clearStaticReferences(param0 - 1);
          MenuPageLayouts.clearStaticReferences(127);
          CheckboxRenderer.clearStaticReferences(66);
          DialRenderer.clearStaticReferences(122);
          SliderRenderer.clearStaticReferences(2);
          TextLayout.resetStaticState((byte) 18);
          InteractiveWidget.resetDeclaredStaticState(true);
          SingleChildWidgetContainer.clearDeclaredStaticReferences(param0 ^ 30382);
          ResizableModalDialog.clearDeclaredStaticReferences(-31);
          ModalDialog.clearStaticReferences(param0 - 116);
          DequeWidgetContainer.clearWidgetContainerStaticReferences(32);
          StartupMenuSupport.clearStaticReferences(param0 ^ 31);
          SpriteDecodeAndTextResources.clearStaticReferences(true);
          GameScenarioDefinition.clearStaticReferences(false);
          NamedSpriteLoader.resetStaticState(1);
          GameScenarioRepository.clearStaticReferences(7);
          WeightedLruCache.clearStaticReferences(66);
          PasswordLengthAndByteBuckets.clearStaticReferences((byte) 40);
          HuffmanDecoder.clearStaticReferences((byte) -102);
          GamePacketSupport.clearStaticReferences(-53);
          AppletHostLookup.clearStaticReferences(-19424);
          NanoFrameTimer.clearDeclaredStaticReferences(123);
          ImageProducerRasterBuffer.resetStaticState((byte) 107);
          DialogAndOverlayRendering.clearStaticReferences(false);
          DisplayMode.clearStaticReferences(param0 + 17);
          MidiNoteMask.resetStaticState((byte) 126);
          MusicPatch.clearStaticReferences((byte) 106);
          MusicPatchEnvelope.clearStaticReferences(-33);
          LabeledWidgetContainer.clearStaticReferences(124);
          ValidatedTextField.clearStaticReferences(93);
          EditableTextField.clearStaticReferences((byte) -43);
          ContentTransitionDialog.clearStaticReferences((byte) -13);
          StripedProgressWidget.clearStaticReferences(-156630320);
          NameSuggestionsPanel.clearStaticReferences(-1);
          RichTextWidget.clearStaticReferences(param0 - 4);
          ValidationStatusIcon.clearStaticReferences((byte) -108);
          ValidationStatusWidget.clearDeclaredStaticReferences(-128);
          CheckboxWidget.clearStaticReferences((byte) 16);
          TextFieldValidator.clearStaticReferences((byte) 122);
          AppletNavigationAndCookies.clearCookieDateCalendar(17320);
          RegistrationAgreementPane.resetStaticState(1843);
          DialWidget.clearStaticReferences(43);
          SliderWidget.clearStaticReferences((byte) 114);
          SoundFilter.clearStaticReferences();
          AchievementUnlockEvent.resetStaticState((byte) -110);
          DisplayNameAndSessionState.clearStaticReferences(true);
          ProxySocketConnector.clearProxyConnectorStaticState(-114);
          DirectByteStorage.clearStaticReferences((byte) 118);
          RichTextLayout.clearStaticReferences(-1);
          GrowableIntArray.clearStaticReferences((byte) 41);
          DraggableWidgetContainer.resetStaticState(2147483647);
          DropTargetWidgetContainer.resetStaticState(19224);
          IterableNodeHashTable.clearStaticReferences(param0 + 62);
          SecondaryNodeDeque.clearStaticReferences(17205);
          CacheEntry.clearCacheEntryStaticReferences(false);
          StrongCacheEntry.clearStaticReferences((byte) 105);
          AccountAndLoadingPrompts.clearStaticReferences((byte) -128);
          NodeHashTableIterator.clearStaticReferences((byte) -117);
          SecondaryNodeDequeIterator.clearStaticReferences(20738);
          LeaderboardRequest.clearStaticReferences(0);
          PendingScoreSubmission.clearStaticReferences((byte) 5);
          LeaderboardPlayerEntry.clearStaticReferences(param0 + 4);
          SoundPlaybackNode.clearStaticReferences(true);
          TextLinkRenderer.clearStaticReferences((byte) -38);
          BorderedTextFieldPainter.clearStaticReferences(param0 + 252);
          PasswordFieldPainter.clearDeclaredStaticReferences(94);
          CheckboxStyle.clearStaticReferences(-73);
          AlphaWidgetContainer.clearAlphaContainerStaticReferences(param0 ^ 2480);
          LoadingCanvasPresenter.clearStaticReferences((byte) 122);
          StartupResourceLoadStep.clearStaticReferences((byte) -86);
          GameLoadRequest.clearStaticReferences((byte) 104);
          AchievementNotice.clearStaticReferences(111);
          AccountRequestState.clearStaticReferences((byte) -74);
          AccountServiceResult.clearStaticReferences(-1);
          AccountNameValidationResult.resetStaticState(false);
          ClientConnectionState.resetStaticState(false);
          DelayedGamePacket.clearStaticReferences(-22826);
          DialogMessagePane.clearStaticReferences(-31263);
          LoginMethod.clearStaticReferences(0);
          UsernameLoginCredentials.clearStaticReferences(param0 ^ 483);
          AlternateUsernameLoginCredentials.clearDeclaredStaticReferences(true);
          EmailLoginCredentials.clearStaticReferences((byte) -114);
          FullscreenNoticeType.clearStaticReferences(false);
          RasterStateSnapshot.resetStaticState((byte) -4);
          PendingAchievementProgressRequest.clearStaticReferences(-97);
          PendingAchievementSubmission.clearStaticReferences((byte) 27);
          PendingServiceAcknowledgement.clearStaticReferences((byte) 58);
          QueuedPayloadRequest.resetStaticState(58);
          WidgetStateStyle.clearStaticReferences(-2147483648);
          TextLineMetrics.clearStaticReferences(false);
          AccountNameAvailabilityValidator.clearDeclaredStaticReferences(param0 ^ 122);
          PasswordValidator.clearDeclaredStaticReferences((byte) 54);
          EmailFormatValidator.clearDeclaredStaticReferences((byte) 118);
          AgeValidator.clearStaticReferences(true);
          DialogTransitionState.clearStaticReferences(-30254);
          TextHotspotBounds.clearStaticReferences(param0 ^ -115);
          InputValidationIssue.clearStaticReferences(true);
          DebouncedFieldValidator.clearStaticReferences(param0 ^ -577295245);
          EmailValidationError.clearStaticReferences(4);
          this.field_q = null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "Transmogrify.J(" + param0 + ')');
        }
    }

    static {
        field_E = "OK";
    }
}
