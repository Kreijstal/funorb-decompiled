/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class CrazyCrystals extends NetworkGameClient {
    static String field_C;
    static int field_D;
    public static int field_B;

    public final void init() {
        try {
          this.startWithDefaultSize(-1, "crazycrystals", 14);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "CrazyCrystals.init()");
        }
    }

    private final void advanceGameBoardTick(byte param0) {
        MenuOverlay stackIn_16_0 = null;
        int stackIn_16_1 = 0;
        boolean stackIn_81_0 = false;
        int stackIn_91_0 = 0;
        int stackIn_91_1 = 0;
        int stackIn_191_0 = 0;
        boolean stackIn_348_0 = false;
        int stackIn_355_0 = 0;
        boolean stackIn_358_0 = false;
        int stackIn_376_0 = 0;
        PuzzleTile[] stackIn_411_0 = null;
        int stackIn_412_1 = 0;
        boolean stackIn_443_0 = false;
        int stackIn_456_0 = 0;
        int stackIn_456_1 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_347_0;
        boolean stackOut_357_0;
        int var2_int = 0;
        double var2_double = 0.0;
        RuntimeException var2 = null;
        int var3 = 0;
        LevelProgressUpdate var3_ref_we = null;
        double var4_double = 0.0;
        int var4 = 0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12_double = 0.0;
        int var12 = 0;
        int var13 = 0;
        double var14_double = 0.0;
        TileInspectionEntry var14 = null;
        double var16 = 0.0;
        double var18 = 0.0;
        int var20 = 0;
        var20 = field_B;
        try {
          if (null != AlternateUsernameLoginCredentials.field_p) {
            while (true) {
              if (QueuedKeyboardEvents.pollKeyboardEvent(-92)) {
                stackIn_16_0 = AlternateUsernameLoginCredentials.field_p;
                stackIn_16_1 = 75;
                if (var20 == 0) {
                  if (!((MenuOverlay) (Object) stackIn_16_0).handleOverlayKeyEvent((byte) stackIn_16_1)) {
                    continue;
                  }
                  this.updateClient(true);
                  return;
                }
                break;
              }
              stackIn_16_0 = AlternateUsernameLoginCredentials.field_p;
              stackIn_16_1 = 1;
              break;
            }
            ((MenuOverlay) (Object) stackIn_16_0).updateOverlayPointer(stackIn_16_1 != 0);
            return;
          }
          LevelLostExitPhase.initializeBoardSoundPlayers(42806);
          if (!AlternateUsernameLoginCredentials.field_n) {
            if (null != ModalDialog.field_D) {
              ModalDialog.field_D = ModalDialog.field_D.updateResultScene((byte) -39);
              if (!LevelLostScene.field_m) {
                BouncyBall.releaseBoardSoundPlayers(127);
                this.updateClient(true);
                return;
              }
            }
            while (true) {
              if (!QueuedKeyboardEvents.pollKeyboardEvent(-45)) {
                if (MusicPatchEnvelope.field_k[KeyboardInputHandler.field_c] &&
                  !DefaultTextWidgetRenderer.field_k &&
                  ScoreModifierCountStep.field_o.isEmpty() &&
                  ResizableModalDialog.field_O == 0 &&
                  ReflectionCheckAndCameraState.field_d == null) {
                  DefaultTextWidgetRenderer.field_k = true;
                  stackIn_81_0 = !(ServiceAcknowledgment.field_f);
                  ServiceAcknowledgment.field_f = stackIn_81_0;
                }
                if (ServiceAcknowledgment.field_f) {
                  if (DelayedIncomingPacket.field_f >= 12) {
                    break;
                  }
                  DelayedIncomingPacket.field_f = DelayedIncomingPacket.field_f + 1;
                  if (var20 == 0) {
                    break;
                  }
                }
                stackIn_91_0 = ~DelayedIncomingPacket.field_f;
                stackIn_91_1 = -1;
              } else {
                var2_int = WallTile.field_q;
                stackIn_91_0 = ~var2_int;
                stackIn_91_1 = -86;
                if (var20 == 0) {
                  regionExit1: {
                    if (stackIn_91_0 != stackIn_91_1) {
                      switch (var2_int) {
                        case 80:
                          continue;
                        case 13:
                          break regionExit1;
                        default:
                          continue;
                        case 84:
                          break;
                      }
                    } else {
                      if (ModalDialog.field_D instanceof LevelCompleteScene) {
                        continue;
                      }
                      LevelRestartAndClientServices.restartCurrentLevel(false, false);
                      continue;
                    }
                    if (DebouncedFieldValidator.field_a == null) {
                      continue;
                    }
                    DebouncedFieldValidator.field_a = DebouncedFieldValidator.field_a.skipInspectionTextOrClose((byte) -108);
                    continue;
                  }
                  BouncyBall.releaseBoardSoundPlayers(127);
                  if (!(ModalDialog.field_D instanceof LevelCompleteScene)) {
                    AlternateUsernameLoginCredentials.field_p = (MenuOverlay) ((Object) new PauseMenu(false));
                  } else {
                    ((LevelCompleteScene) (ModalDialog.field_D)).fastForwardResultPhases((byte) -41);
                    ModalDialog.field_D = null;
                  }
                  this.updateClient(true);
                  return;
                }
              }
              if (stackIn_91_0 >= stackIn_91_1) {
                break;
              }
              DelayedIncomingPacket.field_f = DelayedIncomingPacket.field_f - 1;
              break;
            }
          }
          boolean decompiledFrameRemainder2 = true;
          SecondaryIntrusiveDeque.field_d = SecondaryIntrusiveDeque.field_d + 1;
          RadialSelectorWidget.refreshInteriorTileBoardState(IntrusiveDequeIterator.field_d, ServicePayloadRequest.field_f, MostCrystalsBonus.field_i, (byte) -26);
          if (!AlternateUsernameLoginCredentials.field_n) {
            boolean decompiledFrameRemainder1 = true;
            if (ScoreModifierCountStep.field_o.isEmpty() ||
              ResizableModalDialog.field_O != 0) {
              if ((1 == ResizableModalDialog.field_O) &&
                (ScoreModifierCountStep.field_o.isEmpty())) {
                if (null != ReflectionCheckAndCameraState.field_d) {
                  ResizableModalDialog.field_O = 0;
                  decompiledFrameRemainder1 = (var20 != 0);
                }
                if (decompiledFrameRemainder1) {
                  StartupProgressState.field_c = ContactListEntry.computePlayerCameraTarget((byte) -125);
                  if (null != StartupProgressState.field_c) {
                    AchievementSubmission.field_j = 0;
                    ReflectionCheckAndCameraState.field_d = EmailLoginCredentials.field_i;
                    Spider.updateBoardCameraTransitionDuration(22075);
                    ResizableModalDialog.field_O = 0;
                    if (var20 != 0) {
                      DelayedIncomingPacket.field_f = 0;
                      ResizableModalDialog.field_O = 1;
                      ServiceAcknowledgment.field_f = false;
                      EmailLoginCredentials.field_i = ContactListEntry.computePlayerCameraTarget((byte) -124);
                    }
                  }
                }
              }
            } else {
              DelayedIncomingPacket.field_f = 0;
              ResizableModalDialog.field_O = 1;
              ServiceAcknowledgment.field_f = false;
              EmailLoginCredentials.field_i = ContactListEntry.computePlayerCameraTarget((byte) -124);
            }
            if (ResizableModalDialog.field_O == 0 &&
              ReflectionCheckAndCameraState.field_d != null) {
              AchievementSubmission.field_j = AchievementSubmission.field_j + 1;
              if (AchievementSubmission.field_j < MostCrystalsBonus.field_g) {
                if (AchievementSubmission.field_j > 0) {
                  var2_double = (double)AchievementSubmission.field_j / (double)MostCrystalsBonus.field_g;
                  var4_double = ReflectionCheckAndCameraState.field_d[0] / ReflectionCheckAndCameraState.field_d[2];
                  var6 = ReflectionCheckAndCameraState.field_d[1] / ReflectionCheckAndCameraState.field_d[2];
                  var8 = StartupProgressState.field_c[0] / StartupProgressState.field_c[2];
                  var10 = StartupProgressState.field_c[1] / StartupProgressState.field_c[2];
                  var12_double = ReflectionCheckAndCameraState.field_d[2];
                  var14_double = StartupProgressState.field_c[2];
                  var16 = var12_double * Math.pow(var14_double / var12_double, var2_double);
                  var18 = (-(1.0 / var12_double) + 1.0 / var16) / (-(1.0 / var12_double) + 1.0 / var14_double);
                  if (Double.isNaN(var18) ||
                    0.0 > var18 ||
                    var18 > 1.0) {
                    var18 = var2_double;
                  }
                  EmailLoginCredentials.field_i = new double[]{var16 * (var18 * (-var4_double + var8) + var4_double), var16 * (var6 + (-var6 + var10) * var18), var16};
                  decompiledFrameRemainder2 = (var20 != 0);
                }
                if (decompiledFrameRemainder2) {
                  EmailLoginCredentials.field_i = ReflectionCheckAndCameraState.field_d;
                  decompiledFrameRemainder2 = (var20 != 0);
                }
              }
              if (decompiledFrameRemainder2) {
                EmailLoginCredentials.field_i = StartupProgressState.field_c;
                ReflectionCheckAndCameraState.field_d = null;
                decompiledFrameRemainder2 = (var20 != 0);
              }
            }
            if ((decompiledFrameRemainder2) &&
              (ScoreModifierCountStep.field_o.isEmpty())) {
              IntrusiveDequeIterator.field_e = IntrusiveDequeIterator.field_e + 1;
              DualLinkNode.initializeTileBoardInteractions(ServicePayloadRequest.field_f, -2, MostCrystalsBonus.field_i, IntrusiveDequeIterator.field_d);
              if (0 == ResizableModalDialog.field_O) {
                EmailLoginCredentials.field_i = ContactListEntry.computePlayerCameraTarget((byte) -125);
                if (EmailLoginCredentials.field_i == null) {
                  EmailLoginCredentials.field_i = ConfirmedEmailAvailabilityValidator.field_l;
                }
                if (DelayedIncomingPacket.field_f > 0) {
                  var2_double = (double)DelayedIncomingPacket.field_f / 12.0;
                  var4_double = EmailLoginCredentials.field_i[0] / EmailLoginCredentials.field_i[2];
                  var6 = EmailLoginCredentials.field_i[1] / EmailLoginCredentials.field_i[2];
                  var8 = ConfirmedEmailAvailabilityValidator.field_l[0] / ConfirmedEmailAvailabilityValidator.field_l[2];
                  var10 = ConfirmedEmailAvailabilityValidator.field_l[1] / ConfirmedEmailAvailabilityValidator.field_l[2];
                  var12_double = EmailLoginCredentials.field_i[2];
                  var14_double = ConfirmedEmailAvailabilityValidator.field_l[2];
                  var16 = Math.pow(var14_double / var12_double, var2_double) * var12_double;
                  var18 = (-(1.0 / var12_double) + 1.0 / var16) / (1.0 / var14_double - 1.0 / var12_double);
                  if (Double.isNaN(var18) ||
                    0.0 > var18 ||
                    var18 > 1.0) {
                    var18 = var2_double;
                  }
                  EmailLoginCredentials.field_i = new double[]{var16 * (var18 * (var8 - var4_double) + var4_double), var16 * ((-var6 + var10) * var18 + var6), var16};
                }
              }
            }
          }
          BouncyBall.releaseBoardSoundPlayers(127);
          if (param0 >= -126) {
            this.loadGameStartupAssets(false, (byte) -6);
          }
          boolean decompiledFrameRemainder3 = true;
          if (!AlternateUsernameLoginCredentials.field_n &&
            ModalDialog.field_D == null) {
            var2_int = 3;
            var3 = 1 + MostCrystalsBonus.field_i;
            scanLoop2: while (true) {
              if (-1 + (-MostCrystalsBonus.field_i + IntrusiveDequeIterator.field_d.length) > var3) {
                stackIn_191_0 = 1 + ServicePayloadRequest.field_f;
                if (var20 != 0) {
                  break scanLoop2;
                }
                var4 = stackIn_191_0;
                while ((-ServicePayloadRequest.field_f + IntrusiveDequeIterator.field_d[0].length - 1) > var4) {
                  var2_int = var2_int & IntrusiveDequeIterator.field_d[var3][var4].getBoardCompletionMask(-92);
                  var4++;
                }
                var3++;
                continue;
              }
              stackIn_191_0 = 1 & var2_int;
              break;
            }
            if (stackIn_191_0 == 0) {
              if (((var2_int & 2) != 0)) {
                ModalDialog.field_D = (ResultScene) ((Object) new LevelLostScene());
              }
              decompiledFrameRemainder3 = false;
            }
            else {
              if (PlayerExplosionAnimation.field_o == FrameTimer.field_b[CrystalTile.field_o]) {
                LabeledWidgetContainer.field_F = LabeledWidgetContainer.field_F + 8;
                AdvanceLevelAfterTallyPhase.field_f = AdvanceLevelAfterTallyPhase.field_f + 8;
                MusicPatchPcmStream.field_n = MusicPatchPcmStream.field_n + 4;
                SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 5;
                LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 8;
                SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 8;
                WeightedLruCache.field_a = WeightedLruCache.field_a + 4;
                DisplayNameSelectionPanel.field_F = DisplayNameSelectionPanel.field_F + 5;
                var3_ref_we = new LevelProgressUpdate(CrystalTile.field_o, PlayerExplosionAnimation.field_o, LevelProgressUpdate.field_h, WeightedLruCache.field_a, SessionMenuAndScoreState.field_j, SaveResultsAndMembershipSupport.field_a);
                if (CampaignAndOfflineSupport.isOfflinePlayActive(-89)) {
                  SurvivalBonus.field_l.addLast(0, var3_ref_we);
                  if (var20 != 0) {
                    FontAndLevelProgressSupport.queueLevelProgressUpdate(5, var3_ref_we, -93);
                  }
                } else {
                  FontAndLevelProgressSupport.queueLevelProgressUpdate(5, var3_ref_we, -93);
                }
                FrameTimer.field_b[CrystalTile.field_o] = PlayerExplosionAnimation.field_o + 1;
              }
              if (PlayerExplosionAnimation.field_o <= FrameTimer.field_b[CrystalTile.field_o]) {
                if (CrystalTile.field_o == 1) {
                  if (9 == PlayerExplosionAnimation.field_o) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 255, SessionMenuAndScoreState.field_j, 0, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (19 == PlayerExplosionAnimation.field_o) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 254, SessionMenuAndScoreState.field_j, 1, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (PlayerExplosionAnimation.field_o == 39) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 253, SessionMenuAndScoreState.field_j, 2, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (59 == PlayerExplosionAnimation.field_o) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 252, SessionMenuAndScoreState.field_j, 3, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (PlayerExplosionAnimation.field_o == 69) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 251, SessionMenuAndScoreState.field_j, 4, SaveResultsAndMembershipSupport.field_a);
                  }
                }
                if (CrystalTile.field_o == 4) {
                  if (PlayerExplosionAnimation.field_o == 4) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 250, SessionMenuAndScoreState.field_j, 5, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (14 == PlayerExplosionAnimation.field_o) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 249, SessionMenuAndScoreState.field_j, 6, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (PlayerExplosionAnimation.field_o == 24) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 248, SessionMenuAndScoreState.field_j, 7, SaveResultsAndMembershipSupport.field_a);
                  }
                  NetworkArchiveRequest.field_y = NetworkArchiveRequest.field_y + PlayerResultState.field_a[2].field_d;
                  if (NetworkArchiveRequest.field_y >= 30) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 243, SessionMenuAndScoreState.field_j, 12, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (PlayerExplosionAnimation.field_o == 11 &&
                    ProxyAuthenticationRequiredException.field_d != 0) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 242, SessionMenuAndScoreState.field_j, 13, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (PlayerExplosionAnimation.field_o == 15 &&
                    3000 > IntrusiveDequeIterator.field_e) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 241, SessionMenuAndScoreState.field_j, 14, SaveResultsAndMembershipSupport.field_a);
                  }
                  if (PlayerExplosionAnimation.field_o == 9 &&
                    ProxyAuthenticationRequiredException.field_d != 0 &&
                    ModalDialogHost.field_B != 0) {
                    CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 240, SessionMenuAndScoreState.field_j, 15, SaveResultsAndMembershipSupport.field_a);
                  }
                }
                if (AsyncUrlDownload.isClientFeatureEnabled(100, 0) &&
                  PlayerExplosionAnimation.field_o - MusicPatch.field_h == 12) {
                  CampaignAndOfflineSupport.recordAchievementUnlock(1, LevelProgressUpdate.field_h, WeightedLruCache.field_a, 239, SessionMenuAndScoreState.field_j, 16, SaveResultsAndMembershipSupport.field_a);
                }
                BouncyBall.queueAchievementNotices(-10935);
              }
              ModalDialog.field_D = (ResultScene) ((Object) new LevelCompleteScene());
            }
          }
          boolean decompiledSharedTail0 = (null == DebouncedFieldValidator.field_a);
          if (!decompiledSharedTail0) {
            DebouncedFieldValidator.field_a = DebouncedFieldValidator.field_a.updateInspectionPanel(-28530);
            decompiledSharedTail0 = (var20 != 0);
          }
          if ((decompiledSharedTail0) && (PlayerLevelStatistics.field_a &&
            ScoreModifierCountStep.field_o.isEmpty() &&
            0 == ResizableModalDialog.field_O &&
            null == ReflectionCheckAndCameraState.field_d &&
            !(ModalDialog.field_D instanceof LevelCompleteScene) &&
            !FriendlyFirePenalty.field_i)) {
            ProxyAuthenticationRequiredException.updateTutorialHintOpacity(127);
          }
          if (!AlternateUsernameLoginCredentials.field_n &&
            WallTile.field_v != 0) {
            if (LoadingScreenState.field_a < 480) {
              if (null != ModalDialog.field_D) {
                return;
              }
              var2_double = EmailLoginCredentials.field_i[0];
              var4_double = EmailLoginCredentials.field_i[1];
              var6 = EmailLoginCredentials.field_i[2];
              var8 = 240.0 - var2_double;
              var10 = -var4_double + (240.0 + var6 / 2.0);
              var12 = (int)Math.floor(((double)LoadingScreenState.field_a - var8) / (var6 * 2.0));
              var13 = (int)Math.floor(((double)ProfileDataRequest.field_h - var10) / (var6 * 2.0));
              if (var12 >= 0 &&
                var12 < IntrusiveDequeIterator.field_d[0].length &&
                var13 >= 0 &&
                var13 < IntrusiveDequeIterator.field_d.length) {
                var14 = IntrusiveDequeIterator.field_d[var13][var12].showTileTooltip(23525, DebouncedFieldValidator.field_a);
                if (null != var14) {
                  DebouncedFieldValidator.field_a = var14;
                }
              }
              if (var20 == 0) {
                return;
              }
            }
            boolean decompiledFrameCompleted1 = true;
            if (null == ModalDialog.field_D &&
              !PlayerLevelStatistics.field_a &&
              ProfileDataRequest.field_h >= 48 &&
              158 > ProfileDataRequest.field_h) {
              var2_int = 0;
              var3 = 0;
              boolean decompiledNaturalLoopExit0 = false;
              while (!(decompiledNaturalLoopExit0 = (var3 >= 3))) {
                stackOut_347_0 = PlayerResultState.field_a[var3].field_b;
                stackIn_355_0 = stackOut_347_0 ? 1 : 0;
                stackIn_348_0 = stackOut_347_0;
                if (var20 == 0) {
                  if (stackIn_348_0) {
                    var2_int++;
                  }
                  var3++;
                  continue;
                }
                break;
              }
              if (decompiledNaturalLoopExit0) {
                var3 = -(var2_int * 26) + 562;
                stackIn_355_0 = 0;
              }
              var4 = stackIn_355_0;
              while (var4 < 3) {
                stackOut_357_0 = PlayerResultState.field_a[var4].field_b;
                stackIn_376_0 = stackOut_357_0 ? 1 : 0;
                stackIn_358_0 = stackOut_357_0;
                if (var20 != 0) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
                if (stackIn_358_0) {
                  if (PlayerAndAccountResultSupport.field_a[var4] != null &&
                    var3 <= LoadingScreenState.field_a &&
                    LoadingScreenState.field_a < (var3 + 48)) {
                    DebouncedFieldValidator.field_a = PlayerAndAccountResultSupport.field_a[var4].showTileTooltip(23525, DebouncedFieldValidator.field_a);
                    break;
                  }
                  var3 += 52;
                }
                var4++;
              }
            }
            if (decompiledFrameCompleted1) {
              stackIn_376_0 = ~ProfileDataRequest.field_h;
            }
            if (stackIn_376_0 > -159 ||
              null == DebouncedFieldValidator.field_a) {
              boolean decompiledFrameRemainder0 = true;
              boolean decompiledFrameCompleted0 = true;
              if (!PlayerLevelStatistics.field_a &&
                null == ModalDialog.field_D) {
                if (LoadingScreenState.field_a >= 506 &&
                  614 > LoadingScreenState.field_a) {
                  var2_int = 158;
                  var3 = 0;
                  while (2 > var3) {
                    stackIn_456_0 = ~ArchivedSpriteDecoder.field_c[var3];
                    stackIn_456_1 = -1;
                    if (var20 != 0) {
                      decompiledFrameCompleted0 = false;
                      break;
                    }
                    if (stackIn_456_0 < stackIn_456_1 &&
                      ProfileDataRequest.field_h >= 12 + var2_int &&
                      ProfileDataRequest.field_h < var2_int + 60) {
                      stackIn_411_0 = ArchiveLoadTask.field_d;
                      if (var3 == 0) {
                        stackIn_412_1 = 15;
                      } else {
                        stackIn_412_1 = 25;
                      }
                      DebouncedFieldValidator.field_a = ((PuzzleTile) (Object) stackIn_411_0[stackIn_412_1]).showTileTooltip(23525, DebouncedFieldValidator.field_a);
                      break;
                    }
                    var2_int += 48;
                    var3++;
                  }
                }
                if ((decompiledFrameCompleted0) && (ScoreModifierCountStep.field_o.isEmpty() &&
                  ResizableModalDialog.field_O == 0 &&
                  ReflectionCheckAndCameraState.field_d == null)) {
                  var2_int = FriendlyFirePenalty.field_l.lineCount(PuzzleTile.field_e, 152);
                  var3 = -(10 * var2_int) + 100;
                  if (3 <= var2_int) {
                    var3 += 10;
                  }
                  var4 = var3 + var2_int * 20;
                  if (480 <= LoadingScreenState.field_a &&
                    640 > LoadingScreenState.field_a &&
                    (var3 + 282) <= ProfileDataRequest.field_h &&
                    ProfileDataRequest.field_h < var4 + 282) {
                    stackIn_443_0 = !(ServiceAcknowledgment.field_f);
                    ServiceAcknowledgment.field_f = stackIn_443_0;
                  }
                }
              }
              if (decompiledFrameCompleted0) {
                var2_int = 460;
                if ((ModalDialog.field_D instanceof LevelCompleteScene) &&
                  (decompiledFrameRemainder0 = !(ProfileDataRequest.field_h < var2_int)) &&
                  (decompiledFrameRemainder0 = !(ProfileDataRequest.field_h >= 20 + var2_int))) {
                  ((LevelCompleteScene) (ModalDialog.field_D)).fastForwardResultPhases((byte) -41);
                  ModalDialog.field_D = null;
                  decompiledFrameRemainder0 = (var20 != 0);
                }
                if (decompiledFrameRemainder0) {
                  stackIn_456_0 = ~ProfileDataRequest.field_h;
                  stackIn_456_1 = ~var2_int;
                }
              }
              if (decompiledFrameRemainder0) {
                if (stackIn_456_0 <= stackIn_456_1 &&
                  ProfileDataRequest.field_h < (var2_int + 20)) {
                  AlternateUsernameLoginCredentials.field_p = (MenuOverlay) ((Object) new PauseMenu(true));
                }
                var2_int -= 20;
                if (ProfileDataRequest.field_h >= var2_int &&
                  20 + var2_int > ProfileDataRequest.field_h) {
                  LevelRestartAndClientServices.restartCurrentLevel(true, false);
                }
              }
              if (var20 == 0) {
                return;
              }
            }
            DebouncedFieldValidator.field_a = DebouncedFieldValidator.field_a.skipInspectionTextOrClose((byte) -125);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "CrazyCrystals.P(" + param0 + ')');
        }
    }

    final void clearClientResources(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          CrazyCrystals.clearNoHighscoresMessage(param0 + 30555);
          NameCheckAndPixelEffects.clearStaticReferences(-1);
          SharedExplosionResources.clearBombSharedResources(7279);
          KeyboardInputHandler.clearKeyboardSupportReferences((byte) -117);
          RasterClipManager.resetStaticState(0);
          ReflectionCheckAndCameraState.clearStaticReferences(127);
          NetworkGameClient.clearNetworkClientSharedReferences((byte) 78);
          ClientContextException.clearStaticReferences(true);
          GameAppletShell.clearAppletShellSharedReferences(5);
          AsyncUrlDownload.clearStaticReferences(8076);
          MouseInputHandler.clearMouseInputSharedReferences(true);
          MouseWheelInput.clearStaticReferences(-122);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences((byte) 127);
          Cp1252AndClientTiming.clearStaticReferences((byte) 64);
          LevelMusicCatalog.clearStaticReferences(4);
          PacketBuffer.clearBufferSharedReferences((byte) -125);
          ClientClockSupport.clearStaticReferences(param0 - 183);
          LevelBoardSetup.clearStaticReferences((byte) -85);
          PlayerAndAccountResultSupport.clearStaticReferences(-106);
          ArchiveProgressDisplay.clearStaticReferences((byte) -85);
          TextCountingAndTutorialAssets.clearStaticReferences(0);
          StickyBallUpIndicator.clearStaticReferences(true);
          DecodedSpritePixels.clearSpriteDecoderSharedReferences((byte) 110);
          PlayerResultState.clearStaticReferences(param0 - 3680);
          GameChatMessage.clearStaticReferences(0);
          ClientTextEncoding.clearStaticReferences((byte) -123);
          ClientServicesAndAudioState.clearStaticReferences(20);
          ArchivedSpriteDecoder.clearStaticReferences(true);
          FrameTimer.clearStaticReferences((byte) 127);
          AwtRasterBuffer.clearStaticReferences(-26389);
          ArchiveLoadingProgress.clearArchiveProgressSharedReferences((byte) 119);
          FullscreenFocusCanvas.clearStaticReferences(param0 ^ -45);
          ViewportSizingController.clearStaticReferences(-98);
          PuzzleTile.clearPuzzleTileGlobals(100);
          AudioOutput.clearStaticReferences();
          MidiPcmStream.clearStickyBallDescription(64);
          SpatialSoundEffect.clearStaticReferences(117);
          AccountErrorAndReportState.resetStaticState((byte) 127);
          IntrusiveDeque.clearStaticReferences(118);
          AccountNameCheckStatus.clearStaticReferences(true);
          PlayerTileEntity.clearPlayerSharedReferences(true);
          PlayerLevelStatistics.clearSharedSecretAchievementText((byte) -114);
          TileInspectionEntry.clearStaticReferences(12);
          ResultScene.clearPlatformServicesReference((byte) -77);
          MenuOverlay.clearStaticReferences(0);
          ArchiveNetworkClient.resetStaticState(12554);
          ArchiveSourceManager.clearStaticReferences(120);
          BufferedRandomAccessFile.clearStaticReferences(param0 - 6231);
          BufferedSocket.clearStaticReferences((byte) 45);
          SoundCache.clearStaticReferences((byte) -3);
          FloorTile.resetStaticState(false);
          LaserTraceCursor.clearLaserCursorGlobals((byte) -64);
          PositionedTileEntity.clearStaticReferences(-1);
          IntrusiveNode.clearStaticReferences(-24894);
          MusicPatchNode.clearDeclaredStaticReferences(-124);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearStaticReferences((byte) 120);
          LoadingScreenState.clearStaticReferences((byte) -109);
          PcmOutputWorker.clearStaticReferences(2);
          ClientExceptionSupport.clearStaticReferences(param0 - 210);
          CampaignLevel.clearStaticReferences(-96);
          BitmapFont.clearStaticReferences();
          DualLinkNode.clearDeclaredStaticReferences(1);
          IndexedSpriteState.clearStaticReferences(0);
          MenuSelectionInput.clearStaticReferences(18744);
          MainMenu.clearMainMenuSharedResources((byte) -97);
          QueuedKeyboardEvents.clearStaticReferences(-113);
          NineSliceFrame.clearSharedFrameSprites(0);
          NineSliceRenderer.clearStaticReferences((byte) -121);
          AccountCreationAndBoardSupport.clearStaticReferences(-102);
          ThreadSleepSupport.clearStaticReferences((byte) 122);
          LevelRestartAndClientServices.clearStaticReferences(-21017);
          PlayerAnimationSprites.clearStaticReferences(26988);
          ArchiveIndex.clearStaticReferences((byte) 51);
          GzipDecompressor.clearStaticReferences(param0 + 13);
          ArchiveProvider.clearStaticReferences((byte) -29);
          TileOverlay.clearStaticReferences((byte) 119);
          if (param0 != 89) {
            CrazyCrystals.drawSplitBoardTransition(107, 81, 58, -104, (int[]) null, (int[]) null, -4, -89);
          }
          OffsetEntityTile.clearOffsetTileSharedReferences(true);
          Spider.clearDeclaredStaticReferences(-20188);
          PlayerTileAnimation.clearStaticReferences((byte) -50);
          AccountFlowAndDeathAnimationSupport.clearStaticReferences(-123);
          StartupProgressState.clearStaticReferences(0);
          SpiderSpritesAndMenuText.resetStaticState(19266);
          TallyAnimationData.clearStaticReferences((byte) 76);
          ModalDialogHost.resetStaticState(param0 ^ 89);
          AccountCreationResultPanel.clearStaticReferences(false);
          ProgressDialog.resetStaticState((byte) -1);
          StandardContentDialog.discardDeclaredStaticReferences(param0 ^ 29);
          ProgressMessageDialog.discardDeclaredStaticReferences(-18883);
          AccountRegistrationPanel.releaseDeclaredStaticReferences(81);
          GuestPlayConfirmationForm.releaseDeclaredStaticReferences(20);
          LoginPanel.releaseDeclaredStaticReferences(-23);
          DisplayNameSelectionPanel.releaseDeclaredStaticReferences(-26005);
          AccountFormValue.clearStaticReferences(15157);
          TooltipRenderer.clearStaticReferences(32);
          KeyboardFrameStateSupport.clearStaticReferences((byte) -72);
          FontAndLevelProgressSupport.clearStaticReferences(30447);
          MembershipBenefitsMenu.clearStaticReferences((byte) 100);
          LoginResultAndFriendLookup.clearStaticReferences(-1);
          HoleTile.clearStaticReferences(3);
          WallTile.resetStaticState(param0 ^ -39);
          CloneableTileOverlay.clearDeclaredStaticReferences(0);
          GuestAccountMenu.clearStaticReferences(-100);
          HighscoreCategoryMenu.clearStaticReferences((byte) -124);
          CrystalTile.clearStaticReferences(6);
          PlayerElectrocutionAnimation.clearStaticReferences(param0 ^ -66);
          SpriteGeometry.clearStaticReferences((byte) 126);
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          SynthesizerVoice.clearStaticReferences();
          LevelLostScene.clearStaticReferences(27);
          AnimatedResultScene.clearDeclaredStaticReferences(param0 ^ -18779);
          LevelCompleteScene.clearStaticReferences(27348);
          EarthTile.clearStaticReferences(-104);
          LaserHubTile.clearStaticReferences(-1);
          RockTile.clearStaticReferences(true);
          FallingTileEntity.clearDeclaredStaticReferences((byte) -72);
          MirrorTile.clearStaticReferences(4);
          BouncyBall.clearDeclaredStaticReferences(0);
          StickyBall.clearStaticReferences(false);
          KeyTile.clearStaticReferences(true);
          Bomb.releaseDeclaredStaticReferences((byte) -21);
          TeleportTile.clearStaticReferences(996201186);
          QuickChatAndSoundState.clearStaticReferences(param0 + 20204);
          ClientSessionPacketSupport.clearStaticReferences((byte) -105);
          RasterStateSupport.clearStaticReferences(-1246);
          LoginRequestType.clearStaticReferences((byte) 19);
          LoginCredentials.resetStaticState(-111);
          CipherPacketBuffer.clearDeclaredStaticReferences(0);
          AccountLoginText.clearStaticReferences(8877);
          RememberedLoginMethod.clearStaticReferences(0);
          AppletCookieAndAchievementAssets.clearStaticReferences(-8130);
          ResumeLoginMenu.clearStaticReferences(false);
          PauseMenu.clearPauseMenuAssets(-1);
          AccountNameCheckResultState.clearStaticReferences(-127);
          RasterClipSnapshot.clearStaticReferences(-1);
          IsaacRandom.clearStaticReferences((byte) -66);
          SecondaryIntrusiveDeque.clearStaticReferences(0);
          NetworkArchiveRequest.releaseDeclaredStaticReferences(100);
          SectorCacheStore.clearStaticReferences((byte) 113);
          DiskArchiveRequest.releaseDeclaredStaticReferences(param0 - 20);
          CachedArchiveSource.clearStaticReferences(0);
          BoundedRandomAccessFile.resetStaticState((byte) -117);
          AccountDialogActions.clearStaticReferences((byte) 54);
          ArchiveRequest.clearSharedSpriteReferences((byte) -89);
          MembershipAndSessionMenuSupport.clearStaticReferences(-121);
          FullscreenStatusDialog.clearStaticReferences(false);
          CampaignAndOfflineSupport.clearStaticReferences(false);
          DefaultTextWidgetRenderer.clearDeclaredStaticReferences((byte) -114);
          RasterViewport.clearStaticReferences();
          StickyBallSpriteState.clearStaticReferences(param0 ^ 84);
          MeshMaterial.clearStaticReferences(-2);
          ModelMesh.clearStaticReferences(32767);
          MembershipOfferSupport.clearStaticReferences(-18277);
          WhirlpoolLookupTables.clearStaticReferences(-11774);
          StartupLogoAndAccountSupport.clearStaticReferences((byte) -128);
          AppletNavigation.clearStaticReferences(true);
          SessionMenuAndScoreState.clearStaticReferences(0);
          InheritableUiStyle.clearStaticReferences((byte) 46);
          SecondaryIntrusiveHashTable.clearStaticReferences((byte) -14);
          GameCanvas.clearCanvasSharedReferences((byte) -126);
          LoginPacketSupport.clearStaticReferences(param0 - 215);
          IntHashTable.clearStaticReferences(114);
          ByteStorage.clearStaticReferences((byte) 100);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(param0 + 169);
          ReflectionCheckRequest.resetStaticState(102);
          ByteArrayPoolSupport.clearStaticReferences(0);
          StartupUiState.resetStaticState(param0 ^ -90);
          CheckboxRenderer.clearStaticReferences((byte) -121);
          StyledWidgetRenderer.clearStaticReferences(param0 - 5171);
          RadialSelectorRenderer.clearStaticReferences(-125);
          MarkedValueWidgetRenderer.clearStaticReferences((byte) -103);
          TextLayout.clearStaticReferences(param0 ^ -2180);
          UiWidget.clearSharedIntegerTable(1);
          InteractiveWidget.clearDeclaredStaticReferences((byte) -58);
          SingleChildWidgetContainer.clearDeclaredStaticReferences((byte) 122);
          ResizableModalDialog.releaseDeclaredStaticReferences(0);
          ModalDialog.clearDialogSharedReferences(false);
          DequeWidgetContainer.clearDeclaredStaticReferences(param0 ^ 736);
          IntrusiveDequeIterator.clearStaticReferences(-11909);
          HighScoreAndQuickChatSupport.clearStaticReferences(0);
          CampaignProgressLoadState.resetStaticState(param0 + 33469896);
          StartupRasterAndLoginSupport.clearStaticReferences((byte) -100);
          QuickChatPhraseRepository.clearStaticReferences(31039);
          WeightedLruCache.clearStaticReferences(param0 ^ 89);
          HuffmanDecoder.clearStaticReferences(true);
          GameLoginHandshake.clearStaticReferences((byte) 65);
          ClientErrorReporter.clearStaticReferences((byte) -98);
          SocketConnector.clearSocketConnectorSharedReferences(2);
          ProxyAuthenticationRequiredException.clearStaticReferences(true);
          NanoFrameTimer.clearTimerSharedReferences((byte) 118);
          ImageProducerRasterBuffer.clearStaticReferences((byte) -125);
          ContactSortAndLevelState.clearStaticReferences(-20012);
          DisplayMode.clearDisplayModeSharedReferences(param0 + 31664);
          LaserBeamTile.clearStaticReferences(125);
          MidiNoteMask.clearDeclaredStaticReferences(param0 + 14137);
          MusicPatch.clearStaticReferences((byte) 55);
          MusicPatchEnvelope.clearStaticReferences(112);
          SpiderWebTile.clearDeclaredStaticReferences((byte) 33);
          ExplosionTileOverlay.clearStaticReferences(24);
          WhirlpoolHasher.clearStaticReferences((byte) 40);
          TeleportParticleOverlay.clearStaticReferences(-108);
          SparkBurstTileOverlay.clearDeclaredStaticReferences((byte) -8);
          OffsetSparkBurstOverlay.clearStaticReferences(param0 + 10);
          SingleSequencePlayerAnimation.clearStaticReferences(2);
          PlayerFallIntoHoleAnimation.clearStaticReferences(0);
          SpiderAttackPlayerAnimation.clearDeclaredStaticReferences((byte) -64);
          PlayerExplosionAnimation.clearDeclaredStaticReferences(-59);
          PlayerSparkBurstAnimation.resetStaticState(true);
          LabeledWidgetContainer.clearStaticReferences((byte) -46);
          ValidatedTextField.clearStaticReferences((byte) 54);
          EditableTextField.clearDeclaredStaticReferences(0);
          ContentTransitionDialog.clearStaticReferences((byte) -124);
          StripedProgressWidget.clearDeclaredStaticReferences(2);
          NameSuggestionsPanel.releaseDeclaredStaticReferences(-7397);
          RichTextWidget.clearStaticReferences((byte) -98);
          ValidationStatusIcon.clearStaticReferences((byte) 2);
          ValidationStatusWidget.clearValidationWidgetSharedReferences(param0 - 211);
          CheckboxWidget.clearDeclaredStaticReferences(3);
          TextFieldValidator.clearStaticReferences((byte) -96);
          ByteStorageAndMenuSupport.clearStaticReferences(param0 ^ 45);
          RegistrationAgreementPane.clearStaticReferences(true);
          RadialSelectorWidget.resetStaticState((byte) -104);
          MarkedValueWidget.clearStaticReferences((byte) -69);
          SoundFilter.clearStaticReferences();
          ChatHistoryAndTallySupport.clearStaticReferences(-99);
          DirectByteStorage.clearStaticReferences(0);
          GrowableIntArray.clearStaticReferences(855);
          DraggableWidgetContainer.clearStaticReferences((byte) 0);
          DropTargetWidgetContainer.clearStaticReferences((byte) 87);
          QuickChatParameterType.clearSharedSoundAndChecksumReferences(21732);
          IntrusiveNodeHashTable.clearStaticReferences(32);
          SecondaryNodeDeque.clearStaticReferences((byte) -48);
          WeightedCacheEntry.releaseDeclaredStaticReferences(31438);
          StrongCacheEntry.resetStaticState(400);
          ProxySocketConnector.clearStaticReferences(0);
          MembershipBenefitsScreen.clearStaticReferences(16777215);
          NodeHashTableIterator.clearStaticReferences(param0 - 179);
          SecondaryNodeDequeIterator.clearStaticReferences(false);
          HighScoreTableRequest.clearDeclaredStaticReferences(77);
          HighScoreSubmission.clearDeclaredStaticReferences(20974);
          HighScoreNameEntry.clearStaticReferences(7566);
          CampaignKeyRequest.clearCrystalSoundPlayers((byte) -34);
          TextLinkRenderer.clearStaticReferences(false);
          BorderedTextFieldRenderer.clearStaticReferences((byte) -107);
          PasswordFieldRenderer.clearStaticReferences(param0 - 201);
          CheckboxIconRenderer.clearStaticReferences(108);
          AlphaWidgetContainer.resetStaticState(param0 ^ -13158);
          ContactListEntry.clearStaticReferences(false);
          RankingTableRequest.clearStaticReferences(true);
          ArchiveLoadTask.clearArchiveTaskSharedReferences(-26377);
          CampaignProgressRequest.clearStaticReferences((byte) 2);
          LevelProgressUpdate.resetStaticState(-22523);
          ProfileDataRequest.clearDeclaredStaticReferences(-127);
          AchievementSubmission.resetStaticState(param0 ^ 89);
          MenuControl.resetStaticState((byte) 105);
          TextMenuLabel.clearStaticReferences(-2);
          TextMenuButton.resetStaticState(-70);
          AccountServiceResult.clearStaticReferences(param0 ^ 14362);
          NameAvailabilityCheck.clearStaticReferences(false);
          GameConnectionStage.clearStaticReferences(-27838);
          DelayedIncomingPacket.clearDeclaredStaticReferences(-60);
          DialogMessagePane.clearStaticReferences((byte) 54);
          LevelLostEntrancePhase.clearHoleTutorialText(param0 + 25559);
          LevelLostExitPhase.clearDeclaredStaticReferences((byte) -118);
          ResultScenePhase.clearStaticReferences((byte) -101);
          DelayedGamePhase.clearStaticReferences(58);
          SurvivalBonus.clearStaticReferences(param0 - 85);
          MostCrystalsBonus.clearStaticReferences(true);
          LastCrystalBonus.clearStaticReferences(17659);
          BombClearingBonus.clearStaticReferences(48);
          BallClearingBonus.clearStaticReferences(true);
          SpiderClearingBonus.clearStaticReferences(124);
          FirstTryBonus.clearStaticReferences(-1);
          FriendlyFirePenalty.clearDeclaredStaticReferences((byte) 54);
          ScoreModifier.clearStaticReferences((byte) -128);
          FloatingScoreLabel.clearStaticReferences(param0 - 192);
          ScoreTallyStep.clearStaticReferences(param0 ^ -31326);
          ScoreModifierTallyStep.clearDeclaredStaticReferences(6388);
          TileScoreTallyStep.clearDeclaredStaticReferences(32);
          FirstCrystalTallyStep.releaseDeclaredStaticReferences(120);
          BombTallyStep.clearStaticReferences((byte) 124);
          BallTallyStep.resetStaticState((byte) 39);
          KeyTallyStep.clearStaticReferences(true);
          SpiderTallyStep.resetStaticState(true);
          AnimatedScoreTallyPhase.clearStaticReferences(true);
          ScoreTallyRevealPhase.clearStaticReferences(19);
          LevelCompleteEntrancePhase.clearStaticReferences(16);
          SecondCrystalRevealStep.clearStaticReferences(true);
          SecondCrystalCountStep.releaseDeclaredStaticReferences(0);
          FirstCrystalCountStep.clearSharedSpriteAndLookup(1);
          BombRevealStep.releaseDeclaredStaticReferences(126);
          TallyExplosionOverlay.clearSharedTileReference(35);
          BallRevealStep.clearStaticReferences((byte) 23);
          BallCountStep.releaseDeclaredStaticReferences(89);
          KeyRevealStep.releaseDeclaredStaticReferences(121);
          KeyCountStep.clearStaticReferences((byte) 19);
          SpiderRevealStep.clearClientSharedResources(-128);
          SpiderCountStep.releaseDeclaredStaticReferences(92);
          ScoreModifierRevealStep.releaseDeclaredStaticReferences(param0 - 45);
          ScoreModifierCountStep.clearStaticReferences((byte) 88);
          ScoreTransferStep.clearStaticReferences(false);
          AdvanceLevelAfterTallyPhase.resetStaticState(10);
          LoginMethodToken.clearLoginTokenSharedReferences(11458);
          EncodedNameLoginCredentials.clearStaticReferences(true);
          AlternateUsernameLoginCredentials.clearStaticReferences(param0 ^ 217);
          EmailLoginCredentials.clearStaticReferences(true);
          LevelMenuRow.clearStaticReferences((byte) 118);
          ScrollArrowButton.resetStaticState(param0 ^ 31368);
          FullscreenNoticeType.clearStaticReferences((byte) -125);
          RasterStateSnapshot.clearDeclaredStaticReferences(1);
          ServiceAcknowledgment.clearDeclaredStaticReferences(param0 + 1095153591);
          WidgetStateStyle.clearStaticReferences((byte) 35);
          TextLineMetrics.resetStaticState(param0 ^ -90);
          AccountNameAvailabilityValidator.clearStaticReferences(true);
          PasswordValidator.clearDeclaredStaticReferences(-31737);
          ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences((byte) -33);
          AgeValidator.clearDeclaredStaticReferences(70);
          SaveResultsAndMembershipSupport.clearStaticReferences((byte) 125);
          TextHotspotBounds.clearStaticReferences((byte) -56);
          FieldValidationState.clearStaticReferences((byte) 118);
          DebouncedFieldValidator.clearStaticReferences(param0 + 261);
          EmailValidationError.clearStaticReferences((byte) 120);
          this.field_u = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "CrazyCrystals.A(" + param0 + ')');
        }
    }

    private final static void drawSplitBoardTransition(int param0, int param1, int param2, int param3, int[] param4, int[] param5, int param6, int param7) {
        int var8 = 0;
        int incrementValue$0 = 0;
        int var9;
        for (var8 = 0; var8 < 480; var8++) {
          var9 = Spider.field_A[var8];
          param2 = param7;
          param6 = param7 + var9 - param3;
          while (param2 < param6) {
            param4[param2] = param5[param2 + param3];
            param2++;
          }
          param6 = param6 + (param3 + param3);
          param7 += 640;
          if (param6 > param7) {
            param6 = param7;
          }
          while (param2 < param6) {
            param0 = param4[param2];
            param0 = ((param0 & 16711935) * param1 & -16711936) + ((param0 & 65280) * param1 & 16711680);
            incrementValue$0 = param2;
            param2++;
            param4[incrementValue$0] = param0 >>> 8;
          }
          while (param2 < param7) {
            param4[param2] = param5[param2 - param3];
            param2++;
          }
        }
    }

    final void renderClientFrame(int param0) {
        boolean stackIn_43_0 = false;
        boolean stackIn_60_0 = false;
        RuntimeException decompiledCaughtException = null;
        java.awt.Canvas var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int[] var4_ref_int__ = null;
        int var4 = 0;
        int[] var5_ref_int__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var3Lifetime2;
        int var4Lifetime2;
        var10 = field_B;
        try {
          if (param0 > -119) {
            this.disposeClient(101);
          }
          var2 = BombCountStep.getActiveGameCanvas(128);
          if (TallyExplosionOverlay.shouldDrawStartupScreen((byte) 114)) {
            MusicPatchNode.drawStartupScreen(DisplayMode.useFullscreenStartupLayout((byte) 2), var2, (byte) -59);
            return;
          }
          if (!DualLinkNode.field_i) {
            LoadingScreenState.drawLoadingFrameToCanvas(0, var2);
            return;
          }
          TextHotspotBounds.updateMusicTrackLoading(0);
          if (!SecondCrystalRevealStep.isCampaignReadyToPlay(true)) {
            StartupProgressState.setStartupLoadingStatus(96.0f, AccountFormValue.field_e, false);
            LoadingScreenState.drawLoadingFrameToCanvas(0, var2);
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          if (null == MouseInputHandler.field_b) {
            if (LevelLostScene.field_m) {
              MarkedValueWidget.drawGameBoardWithOverlay(-26477);
              ByteStorage.drawGameHudAndSidebar(480);
            }
            if (!ByteStorageAndMenuSupport.isSessionMenuActive(136)) {
              if (null != AlternateUsernameLoginCredentials.field_p) {
                AlternateUsernameLoginCredentials.field_p.drawOverlay((byte) 127);
              }
              if (LevelLostScene.field_m) {
                var3 = Bzip2State.field_n;
                if (640 > var3) {
                  var4_ref_int__ = QueuedKeyboardEvents.field_d.field_w;
                  var5_ref_int__ = SoftwareRasterizer.field_i;
                  var6 = (var3 << 7) / 640 + 128;
                  var7 = 0;
                  CrazyCrystals.drawSplitBoardTransition(0, var6, 0, var3, var5_ref_int__, var4_ref_int__, 0, var7);
                }
              }
              decompiledFrameRemainder0 = !(!FullscreenStatusDialog.pollLoginRetryReadiness(false));
              if (decompiledFrameRemainder0) {
                if (RegistrationAgreementPane.field_E == null) {
                  stackIn_43_0 = LoginMethodToken.field_d;
                } else {
                  stackIn_43_0 = true;
                }
                LevelLostExitPhase.drawAccountOverlayForGame(stackIn_43_0, 7923);
                decompiledFrameRemainder0 = (var10 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              var3 = ClientContextException.getNoticeContentWidth(255);
              var4 = FirstCrystalTallyStep.getOverlayContentHeight((byte) 76);
              FriendlyFirePenalty.drawFramedBoardBackdrop((var4 + 41) / 24, (var3 + 35) / 24, false);
              ClientErrorReporter.drawNoticeRows((byte) -99);
              decompiledFrameRemainder0 = (var10 != 0);
            }
          }
          if (decompiledFrameRemainder0) {
            MouseInputHandler.field_b.drawMenu(8);
            if ((!ByteStorageAndMenuSupport.isSessionMenuActive(136) &&
              TeleportTile.field_w <= 0) &&
              (decompiledFrameRemainder0 = !(!BufferedSocket.scheduleLoginRetry((byte) -23)))) {
              if (RegistrationAgreementPane.field_E == null) {
                stackIn_60_0 = LoginMethodToken.field_d;
              } else {
                stackIn_60_0 = true;
              }
              LevelLostExitPhase.drawAccountOverlayForGame(stackIn_60_0, 7923);
              decompiledFrameRemainder0 = (var10 != 0);
            }
            if (decompiledFrameRemainder0) {
              var3Lifetime2 = ClientContextException.getNoticeContentWidth(255);
              var4Lifetime2 = FirstCrystalTallyStep.getOverlayContentHeight((byte) 95);
              var5 = 320 + (-(var3Lifetime2 / 2) - 30);
              var6Lifetime1 = 30 + (var3Lifetime2 / 2 + 320);
              var7Lifetime1 = var5 + TeleportTile.field_w * ((var6Lifetime1 - var5) * TeleportTile.field_w) / 400;
              var8 = -20 - var4Lifetime2 / 2 + 240;
              var9 = var4Lifetime2 / 2 + 240 + 20;
              IndexedSpriteState.drawTranslucentMenuBackdrop(var5, PasswordValidator.field_o, var8, var9 - var8, (byte) -71, -var5 + var7Lifetime1);
              SoftwareRasterizer.fillRectangleAlpha(var5 + 8, var8 + 8, -16 + (var7Lifetime1 - var5), -16 - var8 + var9, 0, 192);
              if (ByteStorageAndMenuSupport.isSessionMenuActive(136) &&
                20 == TeleportTile.field_w) {
                ClientErrorReporter.drawNoticeRows((byte) -110);
              }
            }
          }
          if (MembershipBenefitsMenu.field_h >= 2 &&
            AccountNameCheckStatus.field_a) {
            var3Lifetime1 = (int)(Runtime.getRuntime().freeMemory() / 1024L);
            var4Lifetime1 = (int)(Runtime.getRuntime().totalMemory() / 1024L);
            LevelMenuRow.field_q.drawRightAligned(-var3Lifetime1 + var4Lifetime1 + " kB / " + var4Lifetime1 + " kB", 636, 16, 16777215, -1);
            LevelMenuRow.field_q.drawRightAligned(PauseMenu.field_j + " fps", 636, 30, 16777215, -1);
          }
          EmailLoginCredentials.drawRasterToCanvas(var2, 0, 0, 4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2_ref), "CrazyCrystals.I(" + param0 + ')');
        }
    }

    private final void initializeGameArchives(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (HighScoreTableRequest.field_f != null) {
            SocketConnector.loadLocalizedGameText(121, HighScoreTableRequest.field_f);
            HighScoreTableRequest.field_f = null;
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(103);
          }
          ResultScenePhase.field_d = Spider.openDiscardingResourceArchive(1, -115);
          GameChatMessage.field_e = Spider.openDiscardingResourceArchive(7, -123);
          CipherPacketBuffer.field_p = Spider.openDiscardingResourceArchive(9, -97);
          ArchiveLoadingProgress.field_k = LevelProgressUpdate.openAssetArchive(true, (byte) -127, true, true, 2);
          LaserBeamTile.field_p = LevelProgressUpdate.openAssetArchive(true, (byte) -111, true, true, 4);
          FirstCrystalTallyStep.field_i = LevelProgressUpdate.openAssetArchive(true, (byte) -51, true, param0, 8);
          LoginCredentials.field_c = LevelProgressUpdate.openAssetArchive(true, (byte) -70, true, true, 3);
          LoginCredentials.field_g = LevelProgressUpdate.openAssetArchive(true, (byte) -124, true, true, 5);
          BombClearingBonus.field_k = LevelProgressUpdate.openAssetArchive(true, (byte) -46, true, true, 0);
          ValidationStatusWidget.setMembershipAssetArchives(4096, ClientClockSupport.field_a, InheritableUiStyle.field_ab);
          StrongCacheEntry.setScaledAnimationTiming(-91, 60);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "CrazyCrystals.Q(" + param0 + ')');
        }
    }

    public CrazyCrystals() {
    }

    final void disposeClient(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != RegistrationAgreementPane.field_E) {
            PlayerResultState.exitFullscreenMode(false);
          }
          if (RankingTableRequest.field_h != null) {
            RankingTableRequest.field_h.dispose();
          }
          if (null != ClientServicesAndAudioState.field_c) {
            ClientServicesAndAudioState.field_c.dispose();
          }
          FrontendMenu.shutdownClientServices((byte) -106);
          if (param0 != 241) {
            field_D = 122;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "CrazyCrystals.J(" + param0 + ')');
        }
    }

    private final void loadGameStartupAssets(boolean param0, byte param1) {
        int[] array$0 = null;
        int[] array$1 = null;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int stackIn_123_0 = 0;
        int stackIn_123_1 = 0;
        RuntimeException decompiledCaughtException = null;
        byte[] var3 = null;
        RgbSprite[] var3_array = null;
        RgbSprite var3_ref = null;
        int var3_int = 0;
        RuntimeException var3_ref2 = null;
        IndexedSprite[] var4_ref_wj__ = null;
        int var4 = 0;
        int var5 = 0;
        RgbSprite[] var6_ref_dl__ = null;
        int var6 = 0;
        Object var7 = null;
        RgbSprite[] var8_ref_dl__ = null;
        int var8 = 0;
        RgbSprite[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int stackIn_123_0Lifetime1;
        int stackIn_123_1Lifetime1;
        var13 = field_B;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (null == PlayerTileEntity.field_x) {
            if (InheritableUiStyle.field_ab.ensureIndexLoaded((byte) 102) &&
              InheritableUiStyle.field_ab.tryLoadGroupByName(-20402, "basic")) {
              if (ResultScenePhase.field_d.ensureIndexLoaded((byte) 102) &&
                ResultScenePhase.field_d.tryLoadGroupByName(-20402, "")) {
                if (GameChatMessage.field_e.ensureIndexLoaded((byte) 102) &&
                  GameChatMessage.field_e.tryLoadAllGroups(false)) {
                  if (CipherPacketBuffer.field_p.ensureIndexLoaded((byte) 102) &&
                    CipherPacketBuffer.field_p.tryLoadAllGroups(false)) {
                    if (ArchiveLoadingProgress.field_k.ensureIndexLoaded((byte) 102) &&
                      ArchiveLoadingProgress.field_k.tryLoadGroupByName(-20402, "initialset")) {
                      if (LaserBeamTile.field_p.ensureIndexLoaded((byte) 102) &&
                        LaserBeamTile.field_p.tryLoadGroup(0, 81) &&
                        LaserBeamTile.field_p.tryLoadGroupByName(-20402, "initialset")) {
                        if (!FirstCrystalTallyStep.field_i.ensureIndexLoaded((byte) 102)) {
                          StartupProgressState.setStartupLoadingStatus(20.0f, ClientSessionPacketSupport.field_f, false);
                          return;
                        }
                        if (!LoginCredentials.field_c.ensureIndexLoaded((byte) 102)) {
                          StartupProgressState.setStartupLoadingStatus(20.0f, ClientSessionPacketSupport.field_f, false);
                          return;
                        }
                        if (LoginCredentials.field_g.ensureIndexLoaded((byte) 102) &&
                          LoginCredentials.field_g.tryLoadAllGroups(false)) {
                          if (BombClearingBonus.field_k.ensureIndexLoaded((byte) 102) &&
                            BombClearingBonus.field_k.tryLoadAllGroups(false)) {
                            if (!param0) {
                              return;
                            }
                            IsaacRandom.field_e = new int[][]{new int[]{MouseWheelInput.field_g, SecondaryIntrusiveHashTable.field_b, FloorTile.field_j, StartupRasterAndLoginSupport.field_b}, new int[]{AccountDialogActions.field_d, RadialSelectorWidget.field_E, MatchingFieldValidator.field_i, SparkBurstTileOverlay.field_t}, new int[]{96, 97, 98, 99}};
                            PlayerTileEntity.field_x = new MidiPcmStream();
                            PlayerTileEntity.field_x.setChannelProgram(128, 9, (byte) -103);
                            ClientServicesAndAudioState.field_c.setRootStream(PlayerTileEntity.field_x);
                            QuickChatAndSoundState.field_b = new SoundCache(ArchiveLoadingProgress.field_k, LaserBeamTile.field_p);
                            decompiledFrameRemainder0 = false;
                          }
                          else {
                            StartupProgressState.setStartupLoadingStatus(24.0f, FloorTile.formatArchiveLoadProgress(PlayerAnimationSprites.field_c, AccountFormValue.field_e, "", 3, BombClearingBonus.field_k), false);
                            return;
                          }
                        }
                        if (decompiledFrameRemainder0) {
                          StartupProgressState.setStartupLoadingStatus(24.0f, FloorTile.formatArchiveLoadProgress(PlayerAnimationSprites.field_c, AccountFormValue.field_e, "", 3, LoginCredentials.field_g), false);
                          return;
                        }
                      }
                      if (decompiledFrameRemainder0) {
                        StartupProgressState.setStartupLoadingStatus(16.0f, FloorTile.formatArchiveLoadProgress(AccountDialogActions.field_e, MenuOverlay.field_a, "initialset", 3, LaserBeamTile.field_p), false);
                        return;
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      StartupProgressState.setStartupLoadingStatus(16.0f, FloorTile.formatArchiveLoadProgress(AccountDialogActions.field_e, MenuOverlay.field_a, "initialset", 3, ArchiveLoadingProgress.field_k), false);
                      return;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    StartupProgressState.setStartupLoadingStatus(12.0f, FloorTile.formatArchiveLoadProgress(NetworkArchiveRequest.field_w, PasswordValidator.field_k, "", 3, CipherPacketBuffer.field_p), false);
                    return;
                  }
                }
                if (decompiledFrameRemainder0) {
                  StartupProgressState.setStartupLoadingStatus(8.0f, ArchiveProgressDisplay.formatArchiveGroupProgressById(MainMenu.field_n, 0, 4164, ProfileDataRequest.field_j, GameChatMessage.field_e), false);
                  return;
                }
              }
              if (decompiledFrameRemainder0) {
                StartupProgressState.setStartupLoadingStatus(8.0f, FloorTile.formatArchiveLoadProgress(MainMenu.field_n, ProfileDataRequest.field_j, "", 3, ResultScenePhase.field_d), false);
                return;
              }
            }
            if (decompiledFrameRemainder0) {
              StartupProgressState.setStartupLoadingStatus(8.0f, FloorTile.formatArchiveLoadProgress(MainMenu.field_n, ProfileDataRequest.field_j, "basic", 3, InheritableUiStyle.field_ab), false);
              return;
            }
          }
          AccountRegistrationPanel.getOrLoadNamedMusicTrack(true, "menu", (byte) -106);
          if (null == ByteArrayPoolSupport.field_d) {
            BombClearingBonus.refreshAccountOverlay((byte) 126);
            StartupProgressState.setStartupLoadingStatus(28.0f, FieldValidationState.field_b, false);
            this.renderClientFrame(-124);
            ByteArrayPoolSupport.field_d = FullscreenNoticeType.loadNamedRgbSprites(-1, "buttonframe", "", ResultScenePhase.field_d);
            DirectByteStorage.field_c = FullscreenNoticeType.loadNamedRgbSprites(-1, "hoverbuttonframe", "", ResultScenePhase.field_d);
            TextHotspotBounds.field_g = FullscreenNoticeType.loadNamedRgbSprites(-1, "smallbuttonframe", "", ResultScenePhase.field_d);
            Spider.field_x = FullscreenNoticeType.loadNamedRgbSprites(-1, "hoversmallbuttonframe", "", ResultScenePhase.field_d);
            PasswordValidator.field_o = FullscreenNoticeType.loadNamedRgbSprites(-1, "hollowframe", "", ResultScenePhase.field_d);
            LoginCredentials.field_b = FullscreenNoticeType.loadNamedRgbSprites(-1, "tinyhollowframe", "", ResultScenePhase.field_d);
            LevelMenuRow.field_q = HighScoreSubmission.loadNamedAlphaBitmapFont(CipherPacketBuffer.field_p, 0, "fonts_smallfont", ResultScenePhase.field_d, "");
            var3 = CipherPacketBuffer.field_p.getFileByName(7693, "fonts_largefont", "");
            var4_ref_wj__ = SafeTile.loadNamedIndexedSprites(ResultScenePhase.field_d, "fonts_largefont", "", false);
            SharedExplosionResources.initializeMembershipOfferAssets(ResultScenePhase.field_d, var3, var4_ref_wj__, 8);
            FriendlyFirePenalty.field_l = IndexedSpriteState.createBitmapFontFromGlyphSprites(0, var4_ref_wj__, var3);
            ScoreTallyRevealPhase.field_m = CampaignProgressRequest.buildOutlinedBitmapFont(new int[]{}, (byte) 80, 1, var3, var4_ref_wj__);
            var5 = ScoreTallyRevealPhase.field_m.field_K[0].length;
            array$0 = new int[var5];
            ScoreTallyRevealPhase.field_m.field_K[1] = array$0;
            ArrayBlockSupport.copyIntRange(ScoreTallyRevealPhase.field_m.field_K[0], 0, ScoreTallyRevealPhase.field_m.field_K[1], 0, var5);
            array$1 = new int[var5];
            ScoreTallyRevealPhase.field_m.field_K[2] = array$1;
            ArrayBlockSupport.copyIntRange(ScoreTallyRevealPhase.field_m.field_K[0], 0, ScoreTallyRevealPhase.field_m.field_K[2], 0, var5);
            ScoreTallyRevealPhase.field_m.field_K[0][1] = 12640511;
            ScoreTallyRevealPhase.field_m.field_K[1][1] = 16777215;
            CipherPacketBuffer.field_p = null;
            ClientClockSupport.field_a = null;
            ScoreTallyRevealPhase.field_m.field_K[2][1] = 16760896;
            var6_ref_dl__ = FullscreenNoticeType.loadNamedRgbSprites(-1, "bgtiles_rocky", "", ResultScenePhase.field_d);
            var7 = FullscreenNoticeType.loadNamedRgbSprites(-1, "bgtiles_grass", "", ResultScenePhase.field_d);
            var8_ref_dl__ = FullscreenNoticeType.loadNamedRgbSprites(-1, "bgtiles_metal", "", ResultScenePhase.field_d);
            var9 = FullscreenNoticeType.loadNamedRgbSprites(-1, "bgtiles_tiles", "", ResultScenePhase.field_d);
            var10 = var9.length + (var8_ref_dl__.length + var6_ref_dl__.length + java.lang.reflect.Array.getLength(var7)) - 12;
            TextLayout.field_e = new RgbSprite[4 + var10];
            TextLayout.field_e[0] = var6_ref_dl__[0];
            TextLayout.field_e[3] = var9[0];
            TextLayout.field_e[1] = (RgbSprite) (((Object[]) (var7))[0]);
            TextLayout.field_e[2] = var8_ref_dl__[0];
            ChatHistoryAndTallySupport.field_a[0] = var6_ref_dl__[1];
            ChatHistoryAndTallySupport.field_a[1] = (RgbSprite) (((Object[]) (var7))[1]);
            ChatHistoryAndTallySupport.field_a[3] = var9[1];
            ChatHistoryAndTallySupport.field_a[2] = var8_ref_dl__[1];
            BombTallyStep.field_f[1] = (RgbSprite) (((Object[]) (var7))[2]);
            BombTallyStep.field_f[0] = var6_ref_dl__[2];
            BombTallyStep.field_f[2] = var8_ref_dl__[2];
            BombTallyStep.field_f[3] = var9[2];
            var11 = 4;
            SecondaryIntrusiveHashTable.field_a[0] = var11;
            var12 = 3;
            do {
              if (var12 >= var6_ref_dl__.length) {
                SecondaryIntrusiveHashTable.field_a[1] = var11;
                break;
              }
              incrementValue$2 = var11;
              var11++;
              TextLayout.field_e[incrementValue$2] = var6_ref_dl__[var12];
              var12++;
            } while (var13 == 0);
            var12 = 3;
            do {
              if (!(var12 < java.lang.reflect.Array.getLength(var7))) {
                SecondaryIntrusiveHashTable.field_a[2] = var11;
                break;
              }
              incrementValue$3 = var11;
              var11++;
              TextLayout.field_e[incrementValue$3] = (RgbSprite) (((Object[]) (var7))[var12]);
              var12++;
            } while (var13 == 0);
            var12 = 3;
            do {
              if (var8_ref_dl__.length <= var12) {
                SecondaryIntrusiveHashTable.field_a[3] = var11;
                break;
              }
              incrementValue$4 = var11;
              var11++;
              TextLayout.field_e[incrementValue$4] = var8_ref_dl__[var12];
              var12++;
            } while (var13 == 0);
            var12 = 3;
            do {
              if (var9.length <= var12) {
                SecondaryIntrusiveHashTable.field_a[4] = var11;
                SurvivalBonus.field_j = FullscreenNoticeType.loadNamedRgbSprites(-1, "bgtiles_teleport", "", ResultScenePhase.field_d);
                LoginCredentials.loadForegroundTileSprites(-104, ResultScenePhase.field_d);
                break;
              }
              incrementValue$5 = var11;
              var11++;
              TextLayout.field_e[incrementValue$5] = var9[var12];
              var12++;
            } while (var13 == 0);
            var6 = 0;
            scanLoop1: while (true) {
              if (var6 < 17) {
                var7 = AgeValidator.substituteIndexedPlaceholders(new String[]{LevelMenuRow.field_o[var6]}, CheckboxIconRenderer.field_a, 3);
                var8 = 3;
                stackIn_123_0 = var6;
                stackIn_123_1 = 8;
                if (var13 != 0) {
                  if (stackIn_123_0 > stackIn_123_1) {
                    return;
                  }
                  break scanLoop1;
                }
                if (stackIn_123_0 >= stackIn_123_1 &&
                  var6 <= 11) {
                  var8 = 2;
                }
                if (var6 >= 13) {
                  var8 = 4;
                }
                if (var8 >= BouncyBall.measureSmallFontTextWidth((String) (var7), -113)) {
                }
                var6++;
                continue;
              }
              var6 = 0;
              while (true) {
                stackIn_123_0Lifetime1 = ~var6;
                stackIn_123_1Lifetime1 = -5;
                if (stackIn_123_0Lifetime1 <= stackIn_123_1Lifetime1) {
                  break;
                }
                if (var13 != 0) {
                  return;
                }
                var7 = null;
                if (var6 == 0) {
                  var7 = AgeValidator.substituteIndexedPlaceholders(new String[]{"80C0FF", CipherPacketBuffer.field_t[0], CipherPacketBuffer.field_t[1]}, PlayerTileAnimation.field_e, 3);
                }
                if (var6 == 1) {
                  var7 = AgeValidator.substituteIndexedPlaceholders(new String[]{"80C0FF", CipherPacketBuffer.field_t[1], CipherPacketBuffer.field_t[2]}, PlayerTileAnimation.field_e, 3);
                }
                if (var6 == 2) {
                  var7 = AgeValidator.substituteIndexedPlaceholders(new String[]{"80C0FF", CipherPacketBuffer.field_t[2]}, CheckboxWidget.field_G, 3);
                }
                if (var6 == 3) {
                  var7 = PasswordValidator.field_n;
                }
                if (FriendlyFirePenalty.field_l.lineCount((String) (var7), 148) <= 5) {
                }
                var6++;
              }
              break;
            }
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(111);
            return;
          }
          if (NanoFrameTimer.field_o == null) {
            StartupProgressState.setStartupLoadingStatus(32.0f, FieldValidationState.field_b, false);
            this.renderClientFrame(-124);
            NanoFrameTimer.field_o = FullscreenNoticeType.loadNamedRgbSprites(-1, "fgtiles_earth", "", ResultScenePhase.field_d);
            ByteStorage.field_b = ArchiveRequest.loadNamedRgbSprite("fgtiles_laserhub", ResultScenePhase.field_d, 10, "");
            MouseWheelInput.field_i = ArchiveRequest.loadNamedRgbSprite("sprites_rock", ResultScenePhase.field_d, 10, "");
            SecondaryIntrusiveHashTable.field_i = new RgbSprite[2][];
            SecondaryIntrusiveHashTable.field_i[0] = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_crystal1", "", ResultScenePhase.field_d);
            SecondaryIntrusiveHashTable.field_i[1] = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_crystal2", "", ResultScenePhase.field_d);
            var3_array = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_mirrors", "", ResultScenePhase.field_d);
            ResizableModalDialog.field_K = new RgbSprite[6];
            ImageProducerRasterBuffer.field_h = new RgbSprite[6];
            ResourceArchive.field_j = new RgbSprite[6];
            ExplosionTileOverlay.field_q = var3_array[6];
            BallTallyStep.field_g = var3_array[19];
            LevelCompleteScene.field_h = new RgbSprite[6];
            var4 = 0;
            while (6 > var4) {
              ResizableModalDialog.field_K[var4] = var3_array[-var4 + 12];
              ImageProducerRasterBuffer.field_h[var4] = var3_array[-var4 + 25];
              LevelCompleteScene.field_h[var4] = var3_array[var4 + 13];
              ResourceArchive.field_j[var4] = var3_array[var4];
              var4++;
              if (var13 != 0) {
                return;
              }
            }
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(108);
            return;
          }
          if (null == BallRevealStep.field_j) {
            StartupProgressState.setStartupLoadingStatus(36.0f, FieldValidationState.field_b, false);
            this.renderClientFrame(-125);
            var3_array = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_lasers", "", ResultScenePhase.field_d);
            ClientSessionPacketSupport.field_b = var3_array[3];
            AsyncUrlDownload.field_b = var3_array[5];
            Bzip2State.field_e = var3_array[1];
            ResizableModalDialog.field_M = var3_array[2];
            ContactListEntry.field_eb = var3_array[4];
            BallRevealStep.field_j = var3_array[0];
            HoleTile.field_k = ArchiveRequest.loadNamedRgbSprite("sprites_ledge", ResultScenePhase.field_d, 10, "");
            StickyBallSpriteState.field_b = ArchiveRequest.loadNamedRgbSprite("sprites_stickyball", ResultScenePhase.field_d, 10, "");
            ScoreTransferStep.field_e = ArchiveRequest.loadNamedRgbSprite("sprites_pingpongball", ResultScenePhase.field_d, 10, "");
            var3_array = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_ball_indicators", "", ResultScenePhase.field_d);
            ProgressMessageDialog.field_eb = var3_array[1];
            StickyBallUpIndicator.field_a = var3_array[5];
            GameConnectionStage.field_a = var3_array[2];
            ScoreModifier.field_d = var3_array[7];
            SecondaryIntrusiveHashTable.field_d = var3_array[0];
            SocketConnector.field_b = var3_array[3];
            RichTextWidget.field_C = var3_array[4];
            BombClearingBonus.field_j = var3_array[6];
            SpiderSpritesAndMenuText.field_c = new RgbSprite[12];
            DisplayMode.field_h = new RgbSprite[12];
            MusicPatchEnvelope.field_d = new RgbSprite[12];
            AccountCreationResultPanel.field_qb = new RgbSprite[12];
            var3_array = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_spider", "", ResultScenePhase.field_d);
            var4 = 0;
            do {
              if (var4 >= 12) {
                var4 = 0;
                break;
              }
              AccountCreationResultPanel.field_qb[var4] = var3_array[var4];
              var4++;
            } while (var13 == 0);
            do {
              if (12 <= var4) {
                var4 = 0;
                break;
              }
              SpiderSpritesAndMenuText.field_c[var4] = var3_array[12 + var4];
              var4++;
            } while (var13 == 0);
            do {
              if (var4 >= 12) {
                var4 = 0;
                break;
              }
              MusicPatchEnvelope.field_d[var4] = var3_array[var4 + 24];
              var4++;
            } while (var13 == 0);
            while (var4 < 12) {
              DisplayMode.field_h[var4] = var3_array[var4 + 36];
              var4++;
              if (var13 != 0) {
                return;
              }
            }
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(118);
            return;
          }
          if (null == RadialSelectorWidget.field_H) {
            StartupProgressState.setStartupLoadingStatus(40.0f, FieldValidationState.field_b, false);
            this.renderClientFrame(-127);
            RadialSelectorWidget.field_H = ArchiveRequest.loadNamedRgbSprite("sprites_spider_bright", ResultScenePhase.field_d, 10, "");
            ArchiveRequest.field_p = new RgbSprite[4][4];
            var3_array = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_spider_web", "", ResultScenePhase.field_d);
            var4 = 0;
            do {
              if (16 <= var4) {
                DialogMessagePane.field_A = ArchiveRequest.loadNamedRgbSprite("sprites_grave", ResultScenePhase.field_d, 10, "");
                CheckboxRenderer.field_i = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_key", "", ResultScenePhase.field_d);
                IntHashTable.field_b = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_safe", "", ResultScenePhase.field_d);
                RockTile.field_y = new RgbSprite[12];
                var3_array = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_safe_base", "", ResultScenePhase.field_d);
                break;
              }
              ArchiveRequest.field_p[var4 >> 2][SpiderWebTile.bitwiseAnd(3, var4)] = var3_array[var4];
              var4++;
            } while (var13 == 0);
            var4 = 1;
            while (12 > var4) {
              RockTile.field_y[var4] = var3_array[var4 - 1];
              var4++;
              if (var13 != 0) {
                return;
              }
            }
            DisplayMode.field_a = ArchiveRequest.loadNamedRgbSprite("sprites_bomb", ResultScenePhase.field_d, 10, "");
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(104);
            return;
          }
          if (null == BombClearingBonus.field_g) {
            StartupProgressState.setStartupLoadingStatus(44.0f, FieldValidationState.field_b, false);
            this.renderClientFrame(-122);
            MusicPatchNode.field_B = new RgbSprite[8];
            BombClearingBonus.field_g = new RgbSprite[8];
            PlayerResultState.field_b = new RgbSprite[8];
            NineSliceFrame.field_b = new RgbSprite[8];
            SharedExplosionResources.field_n = new RgbSprite[8];
            ScoreModifierRevealStep.field_n = new RgbSprite[8];
            ModelMesh.field_i = new RgbSprite[8];
            var3_array = FullscreenNoticeType.loadNamedRgbSprites(-1, "sprites_explosion", "", ResultScenePhase.field_d);
            var4 = 0;
            while (var4 < 8) {
              BombClearingBonus.field_g[var4] = var3_array[7 * var4 + 0];
              ModelMesh.field_i[var4] = var3_array[7 * var4 + 1];
              NineSliceFrame.field_b[var4] = var3_array[var4 * 7 + 2];
              PlayerResultState.field_b[var4] = var3_array[7 * var4 + 3];
              MusicPatchNode.field_B[var4] = var3_array[4 + var4 * 7];
              ScoreModifierRevealStep.field_n[var4] = var3_array[7 * var4 + 5];
              SharedExplosionResources.field_n[var4] = var3_array[6 + var4 * 7];
              var4++;
              if (var13 != 0) {
                return;
              }
            }
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(118);
            return;
          }
          if (null == RasterClipManager.field_b) {
            StartupProgressState.setStartupLoadingStatus(48.0f, FieldValidationState.field_b, false);
            this.renderClientFrame(-124);
            RasterClipManager.field_b = FullscreenNoticeType.loadNamedRgbSprites(-1, "control_keys", "", ResultScenePhase.field_d);
            ScoreModifierCountStep.loadPlayerAnimationSpriteBatch(9260, 52, 0, ResultScenePhase.field_d);
            ScoreModifierCountStep.loadPlayerAnimationSpriteBatch(9260, 56, 1, ResultScenePhase.field_d);
            ScoreModifierCountStep.loadPlayerAnimationSpriteBatch(9260, 60, 2, ResultScenePhase.field_d);
            ScoreModifierCountStep.loadPlayerAnimationSpriteBatch(9260, 64, 3, ResultScenePhase.field_d);
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(118);
            return;
          }
          if (null == AppletCookieAndAchievementAssets.field_c) {
            StartupProgressState.setStartupLoadingStatus(68.0f, FieldValidationState.field_b, false);
            this.renderClientFrame(-126);
            ScoreModifier.loadElectrocutionSprites(0, ResultScenePhase.field_d);
            SpatialSoundEffect.loadMenuBackdropAndLogo(ResultScenePhase.field_d, GameChatMessage.field_e, -88);
            AppletCookieAndAchievementAssets.field_c = FullscreenNoticeType.loadNamedRgbSprites(-1, "achievements", "", ResultScenePhase.field_d);
            MirrorTile.field_q = ArchiveRequest.loadNamedRgbSprite("unachieved", InheritableUiStyle.field_ab, 10, "basic");
            WhirlpoolHasher.field_b = ArchiveRequest.loadNamedRgbSprite("locked", InheritableUiStyle.field_ab, 10, "basic");
            var3_ref = ArchiveRequest.loadNamedRgbSprite("orbcoin", InheritableUiStyle.field_ab, 10, "basic");
            KeyboardInputHandler.field_b = new RgbSprite[AppletCookieAndAchievementAssets.field_c.length];
            ReflectionCheckAndCameraState.field_c = new RgbSprite[AppletCookieAndAchievementAssets.field_c.length];
            var4 = 0;
            while (AppletCookieAndAchievementAssets.field_c.length > var4) {
              KeyboardInputHandler.field_b[var4] = new RgbSprite(48, 48);
              KeyboardInputHandler.field_b[var4].bindAsRenderTarget();
              AppletCookieAndAchievementAssets.field_c[var4].drawDownscaledAreaAveraged(0, 0, 48, 48);
              ReflectionCheckAndCameraState.field_c[var4] = new RgbSprite(32, 32);
              ReflectionCheckAndCameraState.field_c[var4].bindAsRenderTarget();
              AppletCookieAndAchievementAssets.field_c[var4].drawDownscaledAreaAveraged(0, 0, 32, 32);
              var4++;
              if (var13 != 0) {
                return;
              }
            }
            DraggableWidgetContainer.field_B = new RgbSprite(32, 32);
            DraggableWidgetContainer.field_B.bindAsRenderTarget();
            MirrorTile.field_q.drawDownscaledAreaAveraged(0, 0, 32, 32);
            PauseMenu.field_k = new RgbSprite(32, 32);
            PauseMenu.field_k.bindAsRenderTarget();
            WhirlpoolHasher.field_b.drawDownscaledAreaAveraged(0, 0, 32, 32);
            NameCheckAndPixelEffects.field_i = new RgbSprite(20, 20);
            NameCheckAndPixelEffects.field_i.bindAsRenderTarget();
            var3_ref.drawDownscaledAreaAveraged(0, 0, 20, 20);
            MusicPatch.field_o.setAsRasterTarget(6945);
            ResultScenePhase.field_d = null;
            InheritableUiStyle.field_ab = null;
            GameChatMessage.field_e = null;
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(102);
            return;
          }
          if (StyledWidgetRenderer.field_x == null) {
            StartupProgressState.setStartupLoadingStatus(72.0f, BoundedRandomAccessFile.field_l, false);
            this.renderClientFrame(-128);
            StyledWidgetRenderer.field_x = new PcmSample[2];
            StyledWidgetRenderer.field_x[0] = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "crystal1").decodeAllToPcm();
            StyledWidgetRenderer.field_x[1] = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "crystal2").decodeAllToPcm();
            TextMenuLabel.field_j = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "ball-bounce").toPcmSample();
            RasterClipSnapshot.field_a = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "ball-rolling").toPcmSample();
            BallCountStep.field_i = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "ball-into-hole").decodeAllToPcm();
            PasswordFieldRenderer.field_t = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "ball-punch").decodeAllToPcm();
            FallingTileEntity.field_w = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "dig-through-earth").toPcmSample();
            PlayerTileAnimation.field_c = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "laser-humming").decodeAllToPcm();
            SpiderCountStep.field_l = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "rock-push").decodeAllToPcm();
            RasterStateSnapshot.field_h = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "rock-falling").decodeAllToPcm();
            LoginCredentials.field_d = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "rock_land").toPcmSample();
            ValidationStatusWidget.field_H = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "bomb-push").toPcmSample();
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(103);
            return;
          }
          if (null == TextHotspotBounds.field_i) {
            StartupProgressState.setStartupLoadingStatus(76.0f, BoundedRandomAccessFile.field_l, false);
            this.renderClientFrame(-124);
            TextHotspotBounds.field_i = new PcmSample[4];
            TextHotspotBounds.field_i[0] = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "footstep-rocky").toPcmSample();
            TextHotspotBounds.field_i[1] = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "footstep-grass").toPcmSample();
            TextHotspotBounds.field_i[2] = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "footstep-metal").toPcmSample();
            TextHotspotBounds.field_i[3] = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "footstep-tiles").toPcmSample();
            SpiderRevealStep.field_p = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "footstep-ball").toPcmSample();
            TileInspectionEntry.field_c = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "spider-advancing").decodeAllToPcm();
            HighScoreAndQuickChatSupport.field_f = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "spider-crushed").decodeAllToPcm();
            ArchiveLoadTask.field_a = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "spider-explode-into-sparks").decodeAllToPcm();
            CampaignProgressLoadState.field_a = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "safes-open").decodeAllToPcm();
            ViewportSizingController.field_e = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "key").decodeAllToPcm();
            RadialSelectorRenderer.field_j = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "break-ledge").decodeAllToPcm();
            MouseWheelInput.field_k = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "bomb-explode").toPcmSample();
            DefaultTextWidgetRenderer.field_d = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "tile-explode").toPcmSample();
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(119);
            return;
          }
          if (LevelMenuRow.field_s == null) {
            StartupProgressState.setStartupLoadingStatus(80.0f, BoundedRandomAccessFile.field_l, false);
            this.renderClientFrame(-120);
            LevelMenuRow.field_s = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "mirror-start-bending").decodeAllToPcm();
            ScoreModifierRevealStep.field_m = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "mirror-ping").decodeAllToPcm();
            ModalDialog.field_z = SynthesizedSoundEffect.loadByName(ArchiveLoadingProgress.field_k, "initialset", "teleport").toPcmSample();
            AccountCreationResultPanel.field_nb = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "player-push-upwards").decodeAllToPcm();
            StartupRasterAndLoginSupport.field_c = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "player-sticky-feet").decodeAllToPcm();
            ProxyAuthenticationRequiredException.field_b = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "player-prod-spider").decodeAllToPcm();
            EditableTextField.field_H = VorbisSample.loadByName(LaserBeamTile.field_p, "initialset", "player-taunt-spider").decodeAllToPcm();
            NameAvailabilityCheck.loadPlayerDeathSounds(0, ArchiveLoadingProgress.field_k, LaserBeamTile.field_p);
            ValidationStatusIcon.loadLevelLostSound(LaserBeamTile.field_p, 18180);
            CheckboxWidget.loadScoreTallySounds(ArchiveLoadingProgress.field_k, 23, LaserBeamTile.field_p);
            LaserBeamTile.field_p = null;
            ArchiveLoadingProgress.field_k = null;
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(118);
            return;
          }
          if (null == AccountRegistrationPanel.getOrLoadNamedMusicTrack(true, "menu", (byte) 121)) {
            StartupProgressState.setStartupLoadingStatus(84.0f, SecondaryNodeDeque.field_b, false);
            this.renderClientFrame(-121);
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(124);
            return;
          }
          StartupProgressState.setStartupLoadingStatus(88.0f, GuestPlayConfirmationForm.field_D, false);
          this.renderClientFrame(-126);
          StartupUiState.field_d = new int[30];
          ArchiveLoadTask.field_d = new PuzzleTile[30];
          StartupUiState.field_d[0] = 0;
          ArchiveLoadTask.field_d[0] = (PuzzleTile) ((Object) new FloorTile());
          StartupUiState.field_d[1] = 8;
          ArchiveLoadTask.field_d[1] = (PuzzleTile) ((Object) new WallTile(0));
          StartupUiState.field_d[2] = 16;
          ArchiveLoadTask.field_d[2] = (PuzzleTile) ((Object) new WallTile(1));
          StartupUiState.field_d[3] = 24;
          ArchiveLoadTask.field_d[3] = (PuzzleTile) ((Object) new WallTile(2));
          StartupUiState.field_d[4] = 32;
          ArchiveLoadTask.field_d[4] = (PuzzleTile) ((Object) new WallTile(3));
          StartupUiState.field_d[5] = 40;
          ArchiveLoadTask.field_d[5] = (PuzzleTile) ((Object) new WallTile(4));
          StartupUiState.field_d[6] = 48;
          ArchiveLoadTask.field_d[6] = (PuzzleTile) ((Object) new WallTile(5));
          StartupUiState.field_d[7] = 56;
          ArchiveLoadTask.field_d[7] = (PuzzleTile) ((Object) new WallTile(6));
          StartupUiState.field_d[8] = 64;
          ArchiveLoadTask.field_d[8] = (PuzzleTile) ((Object) new WallTile(7));
          StartupUiState.field_d[9] = 72;
          ArchiveLoadTask.field_d[9] = (PuzzleTile) ((Object) new WallTile(8));
          StartupUiState.field_d[10] = 80;
          ArchiveLoadTask.field_d[10] = (PuzzleTile) ((Object) new WallTile(9));
          StartupUiState.field_d[11] = 88;
          ArchiveLoadTask.field_d[11] = (PuzzleTile) ((Object) new HoleTile());
          StartupUiState.field_d[12] = 112;
          ArchiveLoadTask.field_d[12] = (PuzzleTile) ((Object) new EarthTile(new FloorTile()));
          StartupUiState.field_d[13] = 120;
          ArchiveLoadTask.field_d[13] = (PuzzleTile) ((Object) new LaserHubTile(new FloorTile()));
          StartupUiState.field_d[14] = 96;
          ArchiveLoadTask.field_d[14] = (PuzzleTile) ((Object) new RockTile(new FloorTile()));
          StartupUiState.field_d[15] = 104;
          ArchiveLoadTask.field_d[15] = (PuzzleTile) ((Object) new CrystalTile(new FloorTile(), 0));
          StartupUiState.field_d[16] = 128;
          ArchiveLoadTask.field_d[16] = (PuzzleTile) ((Object) new MirrorTile(0, new FloorTile()));
          StartupUiState.field_d[17] = 129;
          ArchiveLoadTask.field_d[17] = (PuzzleTile) ((Object) new MirrorTile(1, new FloorTile()));
          StartupUiState.field_d[18] = 136;
          ArchiveLoadTask.field_d[18] = (PuzzleTile) ((Object) new LogTile(new FloorTile()));
          StartupUiState.field_d[19] = 144;
          ArchiveLoadTask.field_d[19] = (PuzzleTile) ((Object) new StickyBall(new FloorTile(), 1, 0, 0, 1));
          StartupUiState.field_d[20] = 145;
          ArchiveLoadTask.field_d[20] = (PuzzleTile) ((Object) new BouncyBall(new FloorTile(), 1, 0));
          var3_int = 116 / ((param1 - 34) / 63);
          StartupUiState.field_d[21] = 146;
          ArchiveLoadTask.field_d[21] = (PuzzleTile) ((Object) new Spider(new FloorTile()));
          StartupUiState.field_d[22] = 152;
          ArchiveLoadTask.field_d[22] = (PuzzleTile) ((Object) new KeyTile(0, new FloorTile()));
          StartupUiState.field_d[23] = 160;
          ArchiveLoadTask.field_d[23] = (PuzzleTile) ((Object) new SafeTile(new CrystalTile(new FloorTile(), 0), 0));
          StartupUiState.field_d[24] = 168;
          ArchiveLoadTask.field_d[24] = (PuzzleTile) ((Object) new Bomb(new FloorTile(), 2, 0, 0));
          StartupUiState.field_d[25] = 105;
          ArchiveLoadTask.field_d[25] = (PuzzleTile) ((Object) new CrystalTile(new FloorTile(), 1));
          StartupUiState.field_d[26] = 200;
          ArchiveLoadTask.field_d[26] = (PuzzleTile) ((Object) new TeleportTile(new FloorTile(), 0, 0));
          StartupUiState.field_d[27] = 248;
          ArchiveLoadTask.field_d[27] = (PuzzleTile) ((Object) new PlayerTileEntity(new FloorTile(), 0, 0, 0));
          StartupUiState.field_d[28] = 249;
          ArchiveLoadTask.field_d[28] = (PuzzleTile) ((Object) new PlayerTileEntity(new FloorTile(), 1, 0, 0));
          StartupUiState.field_d[29] = 250;
          ArchiveLoadTask.field_d[29] = (PuzzleTile) ((Object) new PlayerTileEntity(new FloorTile(), 2, 0, 0));
          MouseInputHandler.field_b = (FrontendMenu) ((Object) new MainMenu());
          SecondaryIntrusiveHashTable.resetFrameTimingHistory(103);
          DualLinkNode.field_i = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3_ref2), "CrazyCrystals.R(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearNoHighscoresMessage(int param0) {
        try {
          field_C = null;
          if (param0 != 30644) {
            CrazyCrystals.clearNoHighscoresMessage(-45);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "CrazyCrystals.O(" + param0 + ')');
        }
    }

    final void initializeClient(byte param0) {
        this.initializeFramework(13, 10, (byte) 111, false, 12, 6, 11, 15);
        LevelLostExitPhase.field_g = this;
        if (param0 != -82) {
          return;
        }
        try {
          AudioOutput.configureAudio(22050, true, 10);
          RankingTableRequest.field_h = AudioOutput.createOutput(ResultScene.field_a, (java.awt.Component) ((Object) DialogMessagePane.field_D), 0, 0);
          ClientServicesAndAudioState.field_c = AudioOutput.createOutput(ResultScene.field_a, (java.awt.Component) ((Object) DialogMessagePane.field_D), 1, 22050);
          TextLayout.field_d = new PcmStreamMixer();
          RankingTableRequest.field_h.setRootStream(TextLayout.field_d);
          this.configureOptionalPacketHandlers(true, false, true, true, -1);
          KeyboardFrameStateSupport.field_e = 16760896;
          SpriteGeometry.field_s = 0;
          PasswordValidator.field_i = 1;
          SpiderAttackPlayerAnimation.clearClientFeatureFlags((byte) 107);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "CrazyCrystals.H(" + param0 + ')');
        }
    }

    final void updateClient(boolean param0) {
        boolean stackIn_19_1 = false;
        boolean stackIn_69_1 = false;
        BinaryBitmapFont stackIn_198_0 = null;
        int stackIn_199_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        MainMenu var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        var5 = field_B;
        try {
          if (MusicPatchEnvelope.field_k[8]) {
            AccountNameCheckStatus.field_a = false;
          }
          if (MusicPatchEnvelope.field_k[9]) {
            AccountNameCheckStatus.field_a = true;
          }
          if (RegistrationAgreementPane.field_E != null &&
            RegistrationAgreementPane.field_E.focusLost) {
            PlayerResultState.exitFullscreenMode(false);
            MembershipAndSessionMenuSupport.resetActiveSessionMenu(-15544);
          }
          RankingTableRequest.field_h.serviceOutput();
          ClientServicesAndAudioState.field_c.serviceOutput();
          stackIn_19_1 = (RegistrationAgreementPane.field_E != null);
          this.serviceFramework(stackIn_19_1, 15000);
          if (RankingTableRequest.field_g) {
            this.initializeGameArchives(true);
            RankingTableRequest.field_g = false;
          }
          if (!MusicPatchEnvelope.field_k[KeyboardInputHandler.field_c]) {
            DefaultTextWidgetRenderer.field_k = false;
          }
          if (!param0) {
            this.disposeClient(70);
          }
          if (!TallyExplosionOverlay.shouldDrawStartupScreen((byte) -9)) {
            if (!DualLinkNode.field_i) {
              ReflectionCheckRequest.pollPendingAccountDialogInput(CheckboxWidget.field_H, -118);
              this.loadGameStartupAssets(true, (byte) -81);
            }
            boolean decompiledFrameRemainder1 = true;
            if (DualLinkNode.field_i) {
              if (SecondCrystalRevealStep.isCampaignReadyToPlay(true)) {
                if (!ByteStorageAndMenuSupport.isSessionMenuActive(136)) {
                  if (FullscreenStatusDialog.pollLoginRetryReadiness(false)) {
                    if (TeleportTile.field_w <= 0) {
                      if (SpiderCountStep.field_o) {
                        Cp1252AndClientTiming.setTargetFrameRate(false, 50);
                        SpiderCountStep.field_o = false;
                      }
                      if (LevelLostScene.field_m &&
                        Bzip2State.field_n < 640) {
                        if (Bzip2State.field_n < 136) {
                          BouncyBall.field_C = BouncyBall.field_C + 1;
                        }
                        Bzip2State.field_n = Bzip2State.field_n + BouncyBall.field_C;
                      }
                      stackIn_69_1 = (RegistrationAgreementPane.field_E != null);
                      var2_int = ProgressMessageDialog.pollAccountMenuActions((NetworkGameClient) (this), stackIn_69_1, 10);
                      if (var2_int == 2364824) {
                        ServicePayloadRequest.checkClientInitializationGuard(33423575);
                      }
                      if (var2_int == 1) {
                        PlayerResultState.exitFullscreenMode(false);
                      }
                      if (var2_int == 2) {
                        PlayerResultState.exitFullscreenMode(false);
                        AnimatedScoreTallyPhase.openQuitPage(FirstTryBonus.getActiveApplet((byte) -20), 19);
                      }
                      decompiledFrameRemainder1 = (var5 != 0);
                    }
                    if (decompiledFrameRemainder1) {
                      TeleportTile.field_w = TeleportTile.field_w - 1;
                      decompiledFrameRemainder1 = (var5 != 0);
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    if (!SpiderCountStep.field_o) {
                      Cp1252AndClientTiming.setTargetFrameRate(false, 60);
                      SpiderCountStep.field_o = true;
                    }
                    if (TeleportTile.field_w > 0) {
                      TeleportTile.field_w = TeleportTile.field_w - 1;
                    }
                    if (MouseInputHandler.field_b != null) {
                      MouseInputHandler.field_b.updateMenu(false);
                      decompiledFrameRemainder1 = (var5 != 0);
                    }
                    if ((decompiledFrameRemainder1) &&
                      (decompiledFrameRemainder1 = !(!LevelLostScene.field_m))) {
                      if (!AlternateUsernameLoginCredentials.field_n &&
                        Bzip2State.field_n < 640) {
                        if (Bzip2State.field_n < 136) {
                          BouncyBall.field_C = BouncyBall.field_C + 1;
                        }
                        Bzip2State.field_n = Bzip2State.field_n + BouncyBall.field_C;
                        if (Bzip2State.field_n < 320 &&
                          AchievementSubmission.field_j < 0) {
                          AchievementSubmission.field_j = AchievementSubmission.field_j - 1;
                        }
                      }
                      this.advanceGameBoardTick((byte) -128);
                      decompiledFrameRemainder1 = !(!AlternateUsernameLoginCredentials.field_n);
                      if (decompiledFrameRemainder1) {
                        Bzip2State.field_n = Bzip2State.field_n - BouncyBall.field_C;
                        if (136 > Bzip2State.field_n) {
                          BouncyBall.field_C = BouncyBall.field_C - 1;
                        }
                        decompiledFrameRemainder1 = (0 == Bzip2State.field_n);
                        if (decompiledFrameRemainder1) {
                          LoginPanel.finishCampaignSession(17);
                          decompiledFrameRemainder1 = (var5 != 0);
                        }
                      }
                    }
                  }
                }
                if (decompiledFrameRemainder1) {
                  var2 = (MainMenu) (MouseInputHandler.field_b);
                  var3 = 0;
                  if (NanoFrameTimer.field_l) {
                    var3 = 40;
                  }
                  if (null != var2) {
                    var2.advanceMenuIntro(-88);
                    var2.advanceMenuExit(-115, var3, 2);
                    if (NanoFrameTimer.field_l) {
                      if (!(0 >= TeleportTile.field_w)) {
                        TeleportTile.field_w = TeleportTile.field_w - 1;
                        if ((var5 != 0) &&
                          (TeleportTile.field_w < 20)) {
                          TeleportTile.field_w = TeleportTile.field_w + 1;
                        }
                      }
                    } else {
                      if (TeleportTile.field_w < 20) {
                        TeleportTile.field_w = TeleportTile.field_w + 1;
                      }
                    }
                  }
                  boolean decompiledFrameRemainder0 = true;
                  if (!NanoFrameTimer.field_l) {
                    if (var2 != null) {
                      var2.decreaseBackgroundFade(-1);
                    }
                    var4 = TextLayout.pollSessionMenuAction(true);
                    if (3 == var4) {
                      MarkedValueWidget.requestFullscreenMode(-32056, true);
                    }
                    if (var4 == 2) {
                      PlayerResultState.exitFullscreenMode(false);
                    }
                    if (var4 == 4) {
                      NanoFrameTimer.field_l = true;
                    }
                    decompiledFrameRemainder0 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder0) &&
                    (40 <= var2.field_f)) {
                    if (HighScoreNameEntry.field_e) {
                      HighScoreNameEntry.field_e = false;
                      NanoFrameTimer.field_l = false;
                      MarkedValueWidget.requestFullscreenMode(-32056, true);
                      if (var5 != 0) {
                        CheckboxWidget.returnFromOfflinePlayToLogin((byte) -76);
                        HighScoreNameEntry.field_e = true;
                      }
                    } else {
                      CheckboxWidget.returnFromOfflinePlayToLogin((byte) -76);
                      HighScoreNameEntry.field_e = true;
                    }
                  }
                  if (var5 != 0) {
                    ReflectionCheckRequest.pollPendingAccountDialogInput(CheckboxWidget.field_H, -94);
                    BallCountStep.loadCampaignsAndPlayerProgress(-9762);
                  }
                }
              } else {
                ReflectionCheckRequest.pollPendingAccountDialogInput(CheckboxWidget.field_H, -94);
                BallCountStep.loadCampaignsAndPlayerProgress(-9762);
              }
            }
            while (true) {
              if (CachedArchiveSource.pollIncomingGamePacket(AsyncUrlDownload.field_c, 64)) {
                this.dispatchCommonPacket(-124);
                if (var5 == 0) {
                  continue;
                }
              } else {
                HighScoreTableRequest.flushGameConnectionOutput(0, (byte) -48);
              }
              break;
            }
            if (!BoundedRandomAccessFile.canAttemptAutomaticReconnect(-11)) {
              return;
            }
            var2_intLifetime1 = this.attemptReconnect(-1);
            if (var2_intLifetime1 == 0 ||
              var2_intLifetime1 == 1) {
              FrontendMenu.resendCampaignKeyRequests(2, -109);
              TextHotspotBounds.resendPendingScoreAndProgressPackets(3, (byte) -98);
              AccountServiceResult.resendPendingAchievementRequests(4, false);
              ScoreModifierTallyStep.resendPendingProgressRequests((byte) 5, 5);
            }
            if (var2_intLifetime1 == 2) {
              stackIn_198_0 = FriendlyFirePenalty.field_l;
              if (LevelLostScene.field_m) {
                stackIn_199_1 = 240;
              } else {
                stackIn_199_1 = 320;
              }
              LevelCompleteScene.requestReconnect(stackIn_198_0, stackIn_199_1, 240, 23, 25, -17213);
            }
            if (var5 == 0) {
              return;
            }
          }
          if (SpiderCountStep.field_o) {
            Cp1252AndClientTiming.setTargetFrameRate(false, 50);
            SpiderCountStep.field_o = false;
          }
          this.updateLoginFlow(6579);
          if (StartupUiState.isStartupUiReady(45)) {
            this.loadGameStartupAssets(false, (byte) 103);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2_ref), "CrazyCrystals.F(" + param0 + ')');
        }
    }

    static {
        field_C = "No highscores";
    }
}
