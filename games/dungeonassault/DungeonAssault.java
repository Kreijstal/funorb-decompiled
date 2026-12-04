/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

public final class DungeonAssault extends NetworkGameClient {
    static String field_H;
    static RgbSprite field_I;
    static String field_G;
    static String field_J;
    public static int field_K;

    public static void clearDungeonAssaultGlobals(byte param0) {
        field_G = null;
        field_J = null;
        if (param0 != 114) {
          return;
        }
        try {
          field_I = null;
          field_H = null;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "DungeonAssault.E(" + param0 + ')');
        }
    }

    private final void updateScreensAndTransitions(boolean param0, byte param1) {
        int fieldTemp$0 = 0;
        boolean stackIn_16_0 = false;
        boolean stackIn_17_1 = false;
        int stackIn_106_0 = 0;
        int stackIn_110_0 = 0;
        int stackIn_112_0 = 0;
        int stackIn_112_1 = 0;
        int stackIn_127_0 = 0;
        int stackIn_131_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        Random var4_ref_Random = null;
        int var5 = 0;
        int var6 = 0;
        CombatState var9 = null;
        CombatState var10 = null;
        int stackIn_112_0Lifetime1;
        int stackIn_112_1Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        var6 = field_K;
        try {
          if (~TextTemplateVariables.field_e == ~TextTemplateVariables.field_a) {
            if (!param0) {
              if (DiskArchiveRequest.field_G == null) {
                if (ClientScreenTransitionState.field_b == -1) {
                  if (CurrentRaidView.field_e != null) {
                    CurrentRaidView.field_e.updateScreen(true);
                    while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
                      CurrentRaidView.field_e.handleScreenKeyPress();
                    }
                  }
                } else {
                  if (RaiderDetailsTooltip.hasSelectedMenuScreen(ClientScreenTransitionState.field_b, (byte) -120)) {
                    GlowingOrbAnimation.field_f[ClientScreenTransitionState.field_b].updateScreen(true);
                  }
                }
              } else {
                RoomDetailsTooltip.field_f = RoomDetailsTooltip.field_f + 1;
                if (RoomDetailsTooltip.field_f == 64) {
                  AccountRequestState.clearScreenWipeTransition((byte) 40);
                }
              }
            }
            if (null != ProxyAuthenticationRequiredException.field_a.beginBackward(-24172)) {
              fieldTemp$0 = SocialListConnectionState.field_e + 1;
              SocialListConnectionState.field_e = SocialListConnectionState.field_e + 1;
              if (fieldTemp$0 == 335) {
                ProxyAuthenticationRequiredException.field_a.removeLast((byte) -124);
                MembershipStartupResources.field_b = null;
                AppletSessionContext.field_a = null;
                AccountNameResponses.field_g = null;
              }
            }
          } else {
            if (TextTemplateVariables.field_a == LabeledWidgetContainer.field_H) {
              DungeonConfirmationDialog.field_t = DungeonConfirmationDialog.field_t + 1;
              if (DungeonConfirmationDialog.field_t == 16) {
                if (AsyncUrlDownload.field_d) {
                  LoginPanel.showLoginAndResetClientStage(false);
                } else {
                  DropTargetWidgetContainer.restartOfflineLoginPanel(81);
                }
                DungeonProfileState.field_d = null;
                TextTemplateVariables.field_a = ViewportSizingController.field_n;
              }
            } else {
              if (~ViewportSizingController.field_n != ~TextTemplateVariables.field_a) {
                DungeonConfirmationDialog.field_t = DungeonConfirmationDialog.field_t - 1;
                if (DungeonConfirmationDialog.field_t == 0) {
                  TextTemplateVariables.field_a = TextTemplateVariables.field_e;
                }
              } else {
                if (!ScrollableWidgetContainer.isOfflineMode(true)) {
                  AccountServiceResult.closeClientMessageDialog((byte) -31);
                  DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, AnimatedTooltipDisplay.field_f, false);
                  stackIn_16_0 = DualLinkNode.field_k;
                  stackIn_17_1 = !(ResourceArchive.field_k < 2);
                  DualLinkNode.field_k = stackIn_16_0 | stackIn_17_1;
                  if (AsyncUrlDownload.field_d) {
                    AsyncUrlDownload.field_d = false;
                    IntegerListNode.configureStartupInterface(320, IntrusiveNode.field_c.field_N, IntrusiveNode.field_c, true, false, 8, 240, 2, 8, IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_N, (RgbSprite[]) null, (RgbSprite[]) null);
                    if (RegistrationAgreementPane.field_R != null) {
                      SavedRasterState.field_A.requestCursorVisibility((java.awt.Component) ((Object) RegistrationAgreementPane.field_R), (byte) 51, false);
                    }
                  }
                  if (RaiderDetailsTooltip.hasSelectedMenuScreen(Bzip2State.field_z, (byte) -120)) {
                    AccountRequestState.clearScreenWipeTransition((byte) 114);
                  }
                }
                TextTemplateVariables.field_a = DequeWidgetContainer.field_F;
              }
            }
          }
          if (CurrentRaidView.field_e != null &&
            ClientScreenTransitionState.field_b != -1) {
            CurrentRaidView.field_e.updateRaidAmbientAudio(false, 251569954);
          }
          if (param1 != -69) {
            this.updateScreensAndTransitions(true, (byte) -64);
          }
          if (Bzip2State.field_z == -2) {
            var9 = new CombatState();
            var9.field_v = GzipDecompressor.generateRandomDungeonLayout(0, new Random());
            for (var4 = 0; 49 > var4; var4++) {
              stackIn_112_0 = 0;
              stackIn_112_1 = DraggableWidgetContainer.nextDungeonRandomInt(0, 5);
              if (stackIn_112_0 == stackIn_112_1 &&
                var9.field_h[var4].field_a == 0) {
                var9.field_h[var4] = new DungeonTileState(ModalDialogHost.nextDungeonRandomIntInRange(37, false, 4));
              }
            }
            if (null == DungeonProfileState.field_d) {
              stackIn_106_0 = 10000;
            } else {
              stackIn_106_0 = DungeonProfileState.field_d.field_N;
            }
            var4Lifetime2 = stackIn_106_0;
            var9.field_y = var4Lifetime2;
            var9.field_o = var4Lifetime2 / 10;
            var9.field_A[0] = new Raider(0, 25);
            var9.field_A[1] = new Raider(1, 27);
            var9.field_A[2] = new Raider(2, 18);
            var9.field_A[3] = new Raider(3, 19);
            var9.setCombatMode(false, 4);
            CurrentRaidView.field_e = new DungeonRaidScreen(false, var9);
            var5 = RegistrationAgreementPane.field_Q ? 1 : 0;
            stackIn_110_0 = (!FixedPointVector3.usesStandardClientDisplay(false)) ? 0 : 12;
            DungeonImageButton.switchDungeonScreen(stackIn_110_0, 0, -1, var5 != 0);
          }
          stackIn_112_0Lifetime1 = 2;
          stackIn_112_1Lifetime1 = ~Bzip2State.field_z;
          if (stackIn_112_0Lifetime1 == stackIn_112_1Lifetime1) {
            var10 = new CombatState();
            if (!ScrollableWidgetContainer.isOfflineMode(true) &&
              DungeonProfileState.field_d.field_q == -1) {
              var10.field_v = new PackedBitSet(DungeonProfileState.field_d.field_k);
              var10.field_h = DungeonProfileState.field_d.field_L;
            } else {
              var4_ref_Random = new Random();
              var10.field_v = GzipDecompressor.generateRandomDungeonLayout(0, var4_ref_Random);
              var10.field_h = SingleChildWidgetContainer.generateLocalDungeonRooms(var10.field_v, (byte) 71, var4_ref_Random);
              if (ScrollableWidgetContainer.isOfflineMode(true)) {
                DungeonProfileState.field_d = new PlayerDungeonProfile();
                DungeonProfileState.field_d.field_L = var10.field_h;
                DungeonProfileState.field_d.field_k = var10.field_v;
              }
            }
            var10.field_o = 1000;
            var10.field_A[0] = new Raider(0, 1);
            var10.field_A[1] = new Raider(1, 3);
            var10.field_A[2] = new Raider(2, 4);
            var10.field_A[3] = new Raider(3, 2);
            var10.setCombatMode(false, 4);
            ProxySocketConnector.resetTutorialPanel(1);
            CurrentRaidView.field_e = new DungeonRaidScreen(false, var10);
            stackIn_127_0 = (!RegistrationAgreementPane.field_Q) ? 0 : 1;
            var4Lifetime1 = stackIn_127_0;
            stackIn_131_0 = (!FixedPointVector3.usesStandardClientDisplay(false)) ? 0 : 12;
            DungeonImageButton.switchDungeonScreen(stackIn_131_0, 0, -1, var4Lifetime1 != 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "DungeonAssault.H(" + param0 + ',' + param1 + ')');
        }
    }

    final void updateGameTick(int param0) {
        int fieldTemp$0 = 0;
        boolean stackIn_44_1 = false;
        int stackIn_101_1 = 0;
        boolean stackIn_102_2 = false;
        boolean stackIn_139_0 = false;
        int stackIn_208_0 = 0;
        int stackIn_208_1 = 0;
        int stackIn_208_2 = 0;
        boolean stackIn_209_3;
        int stackIn_220_0 = 0;
        int stackIn_254_0 = 0;
        int stackIn_254_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        CipherPacketBuffer var4_ref_wj = null;
        int[] var4_ref_int__ = null;
        int var4 = 0;
        int var5 = 0;
        RenownRankingEntry[] var5_ref_di__ = null;
        int var6 = 0;
        int var7 = 0;
        int[] var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        int[] var16 = null;
        Object var17 = null;
        AchievementSubmission var17_ref = null;
        int[] var18 = null;
        PlayerDungeonProfile var19 = null;
        String var20 = null;
        CombatState var21 = null;
        int[] var22 = null;
        int[] var4_ref_int__Lifetime1;
        int[] var4_ref_int__Lifetime2;
        int stackIn_254_0Lifetime1;
        int stackIn_254_1Lifetime1;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var4Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        var17 = null;
        var7 = field_K;
        try {
          DungeonGridDimensions.getKeyboardIdleTicks((byte) 31);
          ClientScreenTransitionState.getMouseIdleTicks((byte) -42);
          if (ConnectionStage.field_h) {
            if (ProgressLookupRequest.field_n != 0 && (!(5 * AccountNameAvailabilityValidator.field_m.length / 2 <= ProgressLookupRequest.field_n) ||
              0 == ChatMessage.field_g)) {
              fieldTemp$0 = ProgressLookupRequest.field_n + 1;
              ProgressLookupRequest.field_n = ProgressLookupRequest.field_n + 1;
              if (fieldTemp$0 >= 5 * AccountNameAvailabilityValidator.field_m.length) {
                ProgressLookupRequest.field_n = 0;
              }
            }
            if (0 != ClientTooltipState.field_d) {
              ProgressLookupRequest.field_n = 1;
            }
            if (DeferredGamePacket.shouldDrawStartupScreen((byte) 79)) {
              if (!RenownRankingEntry.field_e) {
                SavedRasterState.field_A.requestCursorVisibility((java.awt.Component) ((Object) AwtRasterBuffer.field_h), (byte) 61, true);
                RenownRankingEntry.field_e = true;
              }
            } else {
              if (AwtRasterBuffer.field_h != NameSuggestionsPanel.field_R ||
                RenownRankingEntry.field_e) {
                SavedRasterState.field_A.requestCursorVisibility((java.awt.Component) ((Object) AwtRasterBuffer.field_h), (byte) 116, false);
                RenownRankingEntry.field_e = false;
                NameSuggestionsPanel.field_R = AwtRasterBuffer.field_h;
              }
            }
          }
          DungeonRaidScreen.serviceAudioAndPruneFinishedSounds((byte) 14);
          if (RegistrationAgreementPane.field_R != null &&
            RegistrationAgreementPane.field_R.focusLost) {
            DungeonGridDimensions.exitFullscreen(930);
            DefaultTextWidgetRenderer.openInitialClientNotice((byte) -128);
          }
          stackIn_44_1 = (RegistrationAgreementPane.field_R != null);
          this.serviceFramework(stackIn_44_1, (byte) -74);
          if (DungeonPreviewSelection.field_i) {
            SocialContactNode.initializeStartupResourceArchives(78);
            DungeonPreviewSelection.field_i = false;
          }
          RaidActionResult.field_a = RaidActionResult.field_a + 1;
          if (DeferredGamePacket.shouldDrawStartupScreen((byte) -123)) {
            this.updateLoginFlow((byte) 2);
            if (DeferredGamePacket.shouldDrawStartupScreen((byte) 121)) {
              return;
            }
          }
          if (param0 >= -89) {
            this.updateScreensAndTransitions(false, (byte) -112);
          }
          if (ConnectionStage.field_h) {
            if (IncomingGamePacketState.isDungeonProfileReady(1)) {
              if (!DungeonGridDimensions.isClientNoticeVisible((byte) 84)) {
                if (!MembershipStartupResources.scheduleLoginRetry(15000)) {
                  if (!QueuedBinaryServiceSubmission.isClientMessageDialogOpen((byte) -93)) {
                    this.updateScreensAndTransitions(false, (byte) -69);
                  } else {
                    if (~TextTemplateVariables.field_a == ~TextTemplateVariables.field_e) {
                      var2_int = TextLayout.pollNoticeMenuSelection(4570);
                      if (var2_int == 1) {
                        CurrentRaidView.setLoadingPhase(RichTextWidget.field_Q, 53, 0);
                      }
                      this.updateScreensAndTransitions(true, (byte) -69);
                    } else {
                      this.updateScreensAndTransitions(false, (byte) -69);
                    }
                  }
                } else {
                  stackIn_101_1 = 82;
                  stackIn_102_2 = (null != RegistrationAgreementPane.field_R);
                  var2_int = this.pollAccountUiActions((byte) stackIn_101_1, stackIn_102_2);
                  if (1 == var2_int ||
                    2 == var2_int) {
                    if (null != RegistrationAgreementPane.field_R) {
                      DungeonGridDimensions.exitFullscreen(930);
                    }
                    if (var2_int == 2) {
                      WeightedLruCache.openQuitPage((byte) 120, DebouncedFieldValidator.getActiveApplet(true));
                    }
                  }
                  this.updateScreensAndTransitions(true, (byte) -69);
                }
              } else {
                DualLinkDeque.updatePointerFollowerMotion((byte) 126);
                if (~TextTemplateVariables.field_e == ~TextTemplateVariables.field_a) {
                  var2_int = DungeonMaskArtwork.pollOverlayChoiceAction(12210);
                  if (var2_int == 2) {
                    DungeonGridDimensions.exitFullscreen(930);
                  } else {
                    if (var2_int == 3) {
                      AsyncUrlDownload.field_d = false;
                      IntegerListNode.configureStartupInterface(320, IntrusiveNode.field_c.field_N, IntrusiveNode.field_c, true, true, 8, 240, 2, 8, IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_N, (RgbSprite[]) null, (RgbSprite[]) null);
                      if (RegistrationAgreementPane.field_R != null) {
                        SavedRasterState.field_A.requestCursorVisibility((java.awt.Component) ((Object) RegistrationAgreementPane.field_R), (byte) 86, false);
                      }
                    } else {
                      if (4 == var2_int) {
                        AsyncUrlDownload.field_d = true;
                        CurrentRaidView.setLoadingPhase(FixedPointVector3.field_c, 86, 0);
                      }
                    }
                  }
                  this.updateScreensAndTransitions(true, (byte) -69);
                } else {
                  this.updateScreensAndTransitions(false, (byte) -69);
                }
              }
            } else {
              ChatMessageBuffer.initializeAccountMenuOnce(22);
            }
          } else {
            AccountCreationFlow.processAccountDialogInput(CombatState.field_r, 121);
            if (this.finishLoadingAndInitializeScreens(0)) {
              ConnectionStage.field_h = true;
            }
          }
          if (!ScrollableWidgetContainer.isOfflineMode(true)) {
            while (true) {
              var17_ref = (AchievementSubmission) (DualLinkNode.field_i.removeLast((byte) -124));
              if (var17_ref == null) {
                break;
              }
              AchievementSubmissionSupport.enqueueAndSendAchievementSubmission(4, (byte) 84, var17_ref);
            }
          }
          scanLoop1: while (true) {
            stackIn_139_0 = RenownRankingEntry.pollIncomingGamePacket(CachedResourceArchiveFactory.field_c, -1);
            if (stackIn_139_0) {
              stackIn_254_0 = -55;
              stackIn_254_1 = ~IncomingGamePacketState.field_c;
              if (stackIn_254_0 == stackIn_254_1) {
                var22 = IntrusiveNodeHashTable.createEightSlotWorkArray(-1);
                var18 = var22;
                var2 = var18;
                var10 = var2;
                var4_ref_wj = IntHashTable.field_c;
                var5 = ((PacketBuffer) ((Object) var4_ref_wj)).readUnsignedByte(true);
                for (var6 = 0; var6 < var5; var6++) {
                  var10[var6] = ((PacketBuffer) ((Object) var4_ref_wj)).readInt(-48);
                }
                if (VolumeAdjustedMusicTrack.field_d) {
                  var11 = var2;
                  var12 = FrameTimer.field_c;
                  var4_ref_int__ = FrameTimer.field_c;
                  for (var5Lifetime2 = 0; 8 > var5Lifetime2; var5Lifetime2++) {
                    var11[var5Lifetime2] = ChatMessageBuffer.bitwiseAnd(var11[var5Lifetime2], ~var12[var5Lifetime2]);
                  }
                  for (var3 = 0; var3 < FindDragonDialog.field_o.length; var3++) {
                    stackIn_139_0 = EmailLoginCredentials.isPackedBitSet(var3, -67, var22);
                    if (stackIn_139_0) {
                      ProxyAuthenticationRequiredException.field_a.addFirst(new IntegerListNode(var3), false);
                    }
                  }
                }
                var13 = FrameTimer.field_c;
                var14 = var2;
                var4_ref_int__Lifetime1 = var2;
                for (var5Lifetime3 = 0; 8 > var5Lifetime3; var5Lifetime3++) {
                  var13[var5Lifetime3] = ClientSoundAndTextSupport.bitwiseOr(var13[var5Lifetime3], var14[var5Lifetime3]);
                }
                var15 = GrowableIntArray.field_e;
                var16 = var2;
                var4_ref_int__Lifetime2 = var2;
                for (var5Lifetime4 = 0; var5Lifetime4 < 8; var5Lifetime4++) {
                  var15[var5Lifetime4] = ClientSoundAndTextSupport.bitwiseOr(var15[var5Lifetime4], var16[var5Lifetime4]);
                }
                ModalDialog.field_S = true;
                continue scanLoop1;
              }
              if (IncomingGamePacketState.field_c == 55) {
                var19 = DungeonProfileState.field_d;
                DungeonProfileState.field_d = new PlayerDungeonProfile(IntHashTable.field_c, 19);
                if (ClientScreenTransitionState.field_b == 4 ||
                  Bzip2State.field_z == 4) {
                  StandardContentDialog.initializeDungeonRoomAnimations((byte) 59);
                }
                if (5 == ClientScreenTransitionState.field_b ||
                  Bzip2State.field_z == 5) {
                  RaiderTypeImageButton.updateRaiderRosterAnimations(1, var19);
                }
                if (ClientScreenTransitionState.field_b == 2 ||
                  Bzip2State.field_z == 2) {
                  DungeonTraversalAndSoundSupport.refreshRaidPartySelectionProfile(27886, var19);
                }
                if (ClientScreenTransitionState.field_b != 3 &&
                  Bzip2State.field_z != 3) {
                  continue scanLoop1;
                }
                DungeonSelectionWidgets.refreshMasteryOrbWidgets(1);
                continue scanLoop1;
              }
              if (56 != IncomingGamePacketState.field_c &&
                57 != IncomingGamePacketState.field_c) {
                if (IncomingGamePacketState.field_c == 58) {
                  AchievementIconEntry.clearRenownRankingRows(0);
                  continue scanLoop1;
                }
                if (61 == IncomingGamePacketState.field_c) {
                  var20 = IntHashTable.field_c.readPrefixedString(-21030);
                  var3Lifetime2 = IntHashTable.field_c.readUnsignedShort(0);
                  var4 = IntHashTable.field_c.readUnsignedByte(true);
                  var5Lifetime1 = IntHashTable.field_c.readInt(-111);
                  stackIn_220_0 = (IntHashTable.field_c.readUnsignedByte(true) != 1) ? 0 : 1;
                  var6Lifetime1 = stackIn_220_0;
                  if (2 != Bzip2State.field_z) {
                    continue scanLoop1;
                  }
                  ((RenownRankingsScreen) (GlowingOrbAnimation.field_f[2])).handleRaidTargetSelectionReply(var6Lifetime1 != 0, var4, 0, var5Lifetime1, var3Lifetime2, var20);
                  continue scanLoop1;
                }
                if (IncomingGamePacketState.field_c == 62) {
                  AccountRequestState.clearScreenWipeTransition((byte) 9);
                  var21 = new CombatState(IntHashTable.field_c, true);
                  if (null != CurrentRaidView.field_e &&
                    CurrentRaidView.field_e.field_Y.field_f == var21.field_f) {
                    CurrentRaidView.field_e = new DungeonRaidScreen(true, var21, CurrentRaidView.field_e);
                  } else {
                    CurrentRaidView.field_e = new DungeonRaidScreen(true, var21);
                  }
                  DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, -1, false);
                  AccountNameAvailabilityValidator.field_s = false;
                  QuickChatPhraseDefinition.field_A = true;
                  continue scanLoop1;
                }
                if (IncomingGamePacketState.field_c != 72) {
                  if (QuickChatPhraseDefinition.field_A &&
                    null != CurrentRaidView.field_e &&
                    CurrentRaidView.field_e.handleRaidPacket(0)) {
                    continue scanLoop1;
                  }
                  this.dispatchCommonPacket(true);
                  continue scanLoop1;
                }
                if (QuickChatPhraseDefinition.field_A) {
                  AccountRequestState.clearScreenWipeTransition((byte) 14);
                  if (QuickChatPhraseDefinition.field_A) {
                    QuickChatPhraseDefinition.field_A = false;
                    CurrentRaidView.field_e.leaveRaidScreen(17158, false);
                    DungeonRoomDefinitions.field_f = true;
                  }
                }
                AccountNameAvailabilityValidator.field_s = false;
                continue scanLoop1;
              }
              var2_intLifetime1 = IntHashTable.field_c.readUnsignedMedium(-123);
              var3Lifetime3 = IntHashTable.field_c.readUnsignedMedium(-124);
              var4Lifetime1 = IntHashTable.field_c.readUnsignedByte(true);
              var5_ref_di__ = new RenownRankingEntry[var4Lifetime1];
              for (var6Lifetime2 = 0; var4Lifetime1 > var6Lifetime2; var6Lifetime2++) {
                var5_ref_di__[var6Lifetime2] = ProgressUpdateRequest.decodeRenownRankingRecord(IntHashTable.field_c, false);
              }
              stackIn_208_0 = var2_intLifetime1;
              stackIn_208_1 = var3Lifetime3;
              stackIn_208_2 = 22;
              stackIn_209_3 = (IncomingGamePacketState.field_c == 57);
              HuffmanDecoder.mergeLeaderboardPageWithIntGuard(stackIn_208_0, stackIn_208_1, stackIn_208_2, stackIn_209_3, var5_ref_di__);
              continue scanLoop1;
            }
            break;
          }
          stackIn_254_0Lifetime1 = 0;
          stackIn_254_1Lifetime1 = 0;
          AccountCreationService.flushOutgoingGamePackets(stackIn_254_0Lifetime1, stackIn_254_1Lifetime1);
          if (ClientSceneResources.canAttemptAutomaticReconnect(81)) {
            var2_intLifetime2 = this.reconnectAndResendRequests((byte) 101);
            if (var2_intLifetime2 == 0 ||
              var2_intLifetime2 == 1) {
              if (!ScrollableWidgetContainer.isOfflineMode(true)) {
                DungeonProfileState.field_d = null;
              }
              if (var2_intLifetime2 == 1) {
                AccountNameAvailabilityValidator.field_s = true;
              } else {
                if (QuickChatPhraseDefinition.field_A) {
                  DungeonRoomDefinitions.field_f = true;
                  DungeonImageButton.switchDungeonScreen(0, 0, 0, false);
                }
                AccountNameAvailabilityValidator.field_s = false;
              }
            }
            var3Lifetime1 = 0;
            if (var2_intLifetime2 == 2) {
              var3Lifetime1 = 1;
            }
            if (AccountNameAvailabilityValidator.field_s) {
              var3Lifetime1 = 1;
            }
            if (!ClientSceneResources.canAttemptAutomaticReconnect(71)) {
              var3Lifetime1 = 0;
            }
            if (var3Lifetime1 != 0) {
              TextLayout.showLoginAfterConnectionReset(-1);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2_ref), "DungeonAssault.C(" + param0 + ')');
        }
    }

    final void initializeGame(byte param0) {
        CrossfadingMidiPcmStream var3 = null;
        boolean stackIn_6_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.initializeFramework(false, 32, 8, 2, 17, 0, 5000, 1);
          var3 = new CrossfadingMidiPcmStream();
          var3.field_A.setChannelProgram((byte) 7, 128, 9);
          var3.field_B.setChannelProgram((byte) -120, 128, 9);
          AccountRequestState.initializeGameAudioOutputs(true, var3, 22050, 22050, (java.awt.Component) ((Object) AwtRasterBuffer.field_h), -126, 2048, SavedRasterState.field_A);
          RegistrationAgreementPane.configureClientAudioReverb(1.600000023841858f, 0.9200000166893005f, -7788, 0.10000000149011612f, 25.0f);
          AgeValidator.field_p = 16711680;
          Bzip2State.field_l = 128;
          HighscoreServiceReplies.field_b = 4473924;
          CachedSpriteReference.field_a = 255;
          MembershipBenefitsResources.field_a = 16777215;
          LogoMeshMaterial.field_c = 16776960;
          RadialSelectorWidget.registerDefaultRaiderTypes((byte) -4);
          DungeonAssetInitialization.registerDungeonRoomTypes(0);
          this.enableDefaultPacketHandlers(true, (byte) -67);
          CachedResourceArchiveFactory.field_c[70] = 0;
          CachedResourceArchiveFactory.field_c[55] = 704;
          CachedResourceArchiveFactory.field_c[57] = -2;
          CachedResourceArchiveFactory.field_c[66] = 2;
          CachedResourceArchiveFactory.field_c[54] = -1;
          CachedResourceArchiveFactory.field_c[67] = 9;
          CachedResourceArchiveFactory.field_c[62] = -2;
          CachedResourceArchiveFactory.field_c[59] = 8;
          CachedResourceArchiveFactory.field_c[56] = -2;
          CachedResourceArchiveFactory.field_c[72] = 0;
          CachedResourceArchiveFactory.field_c[65] = -1;
          ProgressLookupRequest.field_n = 0;
          CachedResourceArchiveFactory.field_c[58] = 0;
          CachedResourceArchiveFactory.field_c[61] = -1;
          CachedResourceArchiveFactory.field_c[68] = 3;
          CachedResourceArchiveFactory.field_c[63] = 10;
          if (param0 > -15) {
            return;
          }
          stackIn_6_0 = !(2 > ResourceArchive.field_k);
          DualLinkNode.field_k = stackIn_6_0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "DungeonAssault.A(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(32, "dungeonassault", 0);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "DungeonAssault.init()");
        }
    }

    final void releaseGameResources(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          DungeonAssault.clearDungeonAssaultGlobals((byte) 114);
          IntegerListNode.clearDeclaredStaticReferences(23779);
          IntrusiveDeque.clearStaticReferences(-4);
          CrossfadingMidiPcmStream.clearStaticReferences((byte) -86);
          StableScreenAssets.clearStaticReferences((byte) 75);
          ScreenWipeTransition.clearStaticReferences(24243);
          ChatMessageBuffer.clearStaticReferences((byte) 109);
          AccountCreationFlow.clearStaticReferences(23);
          DungeonAssaultScreen.clearStaticReferences();
          ProceduralTextureGenerator.clearStaticReferences();
          DungeonRoomDefinitions.clearStaticReferences(7);
          KeyboardInput.resetStaticState(-129);
          SpriteDecodeBufferCleanup.clearStaticReferences((byte) -88);
          DungeonGridAndButtonResources.clearStaticReferences((byte) -73);
          RaidMusicPlayback.clearStaticReferences(-11353);
          NormalMappedRenderTargetStack.clearStaticReferences();
          NetworkGameClient.clearStaticReferences(-1);
          ClientException.clearStaticReferences(-30719);
          GameAppletShell.clearGameShellStatics(false);
          AsyncUrlDownload.clearStaticReferences((byte) 50);
          MouseInput.clearStaticReferences(16);
          MouseWheelInput.clearStaticReferences((byte) -109);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences(param0);
          BitmapFont.clearStaticReferences();
          ColoredTextLineSupport.clearStaticReferences(-2898);
          ClientSceneResources.clearStaticReferences(0);
          PacketBuffer.clearStaticReferences(25);
          DungeonAssetInitialization.clearStaticReferences((byte) -101);
          GameSocketState.clearStaticReferences(true);
          RotatedInterfaceArtwork.clearStaticReferences((byte) 63);
          AccountNameResponses.clearStaticReferences(105);
          DungeonFrameDrawing.clearStaticReferences(5);
          DungeonGridDimensions.clearStaticReferences(507);
          GameRequestBuffers.clearStaticReferences(-84);
          ClientOverlayActionSupport.clearStaticReferences(0);
          ClientShutdownSupport.clearStaticReferences(0);
          AchievementTitleArtwork.clearStaticReferences((byte) -117);
          ChatMessage.clearStaticReferences((byte) -97);
          AccountCreationService.clearStaticReferences((byte) -120);
          ClientSoundAndTextSupport.clearStaticReferences((byte) 112);
          MembershipStartupResources.clearStaticReferences(105);
          FrameTimer.clearStaticReferences((byte) 80);
          AwtRasterBuffer.clearStaticReferences(-9431);
          ArchiveLoadQueue.clearStaticReferences(false);
          FullscreenFocusCanvas.clearStaticReferences((byte) -115);
          ViewportSizingController.clearViewportStaticReferences((byte) -122);
          DungeonRaidScreen.clearRaidScreenGlobals(10);
          PlayerDungeonProfile.clearStaticReferences((byte) 119);
          DungeonSelectionWidgets.clearStaticReferences(-113);
          DefaultWidgetThemeAccess.clearStaticReferences(0);
          SocialListConnectionState.clearStaticReferences(-123);
          OverlayActionState.clearStaticReferences(3554);
          Raider.clearStaticReferences((byte) 3);
          DungeonTileState.clearStaticReferences((byte) 106);
          DecodedSpriteMetrics.clearStaticReferences(0);
          DisplayNameValidationSupport.clearStaticReferences((byte) 103);
          IntrusiveNode.clearStaticReferences(-18880);
          DungeonRoomPreviewState.clearStaticReferences(-2418);
          ClientFrameRateCounter.clearStaticReferences(24740);
          SoundCache.clearStaticReferences(true);
          HuffmanDecoder.clearStaticReferences(param0);
          IndexedParticleEmitter.clearStaticReferences(true);
          SpriteAnimation.clearStaticReferences(73);
          GouraudTriangleDrawing.clearStaticReferences((byte) -88);
          DungeonBuilderInterfaceSupport.clearStaticReferences(!param0);
          MainMenuTitleArtwork.clearStaticReferences(-4126);
          MultiStateSpriteButton.clearDeclaredStaticReferences(73);
          DungeonImageButton.clearImageButtonStatics(0);
          ButtonSelectionGroup.clearStaticReferences((byte) -80);
          DungeonModalDialog.clearModalDialogReferences(117);
          DungeonWidget.clearStaticReferences(false);
          AnimatedTooltipDisplay.clearStaticReferences(false);
          MidiPcmStream.clearMidiStreamStatics(0);
          IntrusiveNodeHashTable.clearStaticReferences(23413);
          MusicPatchNode.clearStaticReferences((byte) 16);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.resetStaticState(26609);
          AudioOutput.clearStaticReferences();
          HighscoreSubmissionQueue.clearStaticReferences(27525);
          MenuSelectionInput.clearStaticReferences((byte) -4);
          ProgressRequestSupport.clearDeclaredStaticReferences(-125);
          SpriteFrameSkin.clearStaticReferences((byte) 127);
          MeshPriorityBucketSupport.clearStaticReferences(0);
          DungeonProfileState.clearStaticReferences(-94);
          CombatState.clearCombatStateGlobals(126);
          RaidActionResult.clearStaticReferences(2);
          ChatHistory.clearStaticReferences(true);
          FixedPointCosineLookup.clearStaticReferences((byte) -126);
          BufferedRandomAccessFile.clearStaticReferences((byte) 117);
          BoundedRandomSupport.clearStaticReferences(37);
          LoginIdentifier.clearStaticReferences(-1);
          RaiderStatChangeText.clearStaticReferences(-6058);
          DungeonMusicAndMenuResources.clearStaticReferences(-128);
          LoginRequestType.clearLoginRequestTypeStatics((byte) 65);
          LoginCredentials.clearLoginSupportReferences(50);
          BufferedSocket.clearStaticReferences(true);
          CipherPacketBuffer.resetStaticState(7);
          MenuScreen.resetStaticState(0);
          HorizontalScrollbar.clearStaticReferences((byte) -40);
          DungeonTooltip.clearStaticReferences(0);
          DungeonLocalizationResources.clearStaticReferences(0);
          DungeonBuilderScreen.clearStaticReferences(!param0);
          ScrollableWidgetContainer.clearDeclaredStaticReferences((byte) -89);
          RaiderRecruitmentScreen.clearStaticReferences(-2431);
          RenownRankingsScreen.clearStaticReferences(41);
          VerticalScrollbar.clearStaticReferences((byte) 71);
          DungeonTutorialPages.clearStaticReferences(103);
          RenownRankingEntry.clearStaticReferences((byte) -78);
          DungeonOverviewScreen.clearStaticReferences((byte) 127);
          LoginDialogState.clearStaticReferences((byte) 100);
          ClientSocialListSupport.clearStaticReferences((byte) -123);
          IntroSequenceScreen.clearStaticReferences((byte) -124);
          IntroSlideshow.clearStaticReferences((byte) 10);
          LayeredWidgetTreeNode.discardDeclaredStaticReferences(16);
          InstructionsScreen.clearStaticReferences((byte) -106);
          BoundedRandomAccessFile.clearStaticReferences((byte) 56);
          RaidPartySelectionState.clearStaticReferences(true);
          ModalDialogHost.clearDeclaredStaticReferences((byte) -98);
          AccountCreationResultPanel.discardDeclaredStaticReferences(-71);
          ProgressDialog.discardDeclaredStaticReferences((byte) -97);
          StandardContentDialog.releaseDeclaredStaticReferences(-18554);
          ProgressMessageDialog.releaseDeclaredStaticReferences(2121792);
          AccountRegistrationPanel.releaseDeclaredStaticReferences((byte) -53);
          GuestPlayConfirmationForm.resetStaticState(!param0);
          LoginPanel.releaseDeclaredStaticReferences((byte) -108);
          DisplayNameSelectionPanel.clearStaticReferences(param0);
          ClientWidgetTheme.clearStaticReferences(-107);
          IntrusiveListLinking.clearStaticReferences((byte) 95);
          LogoMeshDecoder.clearStaticReferences(255);
          AchievementScreenEffects.clearStaticReferences((byte) -75);
          IsaacRandom.clearStaticReferences(-103);
          RaiderSelectionWidget.clearDeclaredStaticReferences(16744448);
          IndexedSpriteState.clearStaticReferences(114);
          DualLinkNode.clearDualLinkNodeStatics((byte) 92);
          SpriteGeometry.clearStaticReferences(true);
          StartupArchiveIndex.clearStaticReferences(-55);
          AppletSessionContext.clearStaticReferences(2601);
          KeyboardEventState.resetStaticState((byte) -67);
          PcmOutputWorker.clearStaticReferences(param0);
          CachedSpriteReference.clearStaticReferences((byte) 111);
          ArchiveNetworkClient.clearStaticReferences((byte) 127);
          DiskCacheWorker.clearStaticReferences(-86);
          ArchiveSourceManager.clearStaticReferences(true);
          ArchiveIndex.clearStaticReferences(-107);
          GzipDecompressor.clearStaticReferences(0);
          ArchiveProvider.clearStaticReferences(-2544);
          DungeonPreviewSelection.clearStaticReferences(false);
          IncomingGamePacketState.resetStaticState(32);
          FullscreenStatusDialog.clearDeclaredStaticReferences(38);
          RaidTargetSelectionState.clearStaticReferences((byte) -96);
          DefaultTextWidgetRenderer.clearStaticReferences(1);
          RasterProjectionViewport.clearStaticReferences();
          VorbisSample.clearStaticReferences();
          LogoMeshMaterial.clearStaticReferences((byte) -118);
          TriangleMesh.clearStaticReferences((byte) 75);
          DungeonConstructionBudget.clearStaticReferences((byte) 80);
          TutorialScrollResources.clearStaticReferences(64);
          MembershipBenefitsResources.clearStaticReferences(63);
          ClientScreenTransitionState.clearStaticReferences((byte) 94);
          ArchiveChecksumSupport.clearStaticReferences((byte) -113);
          RaidRankingsQueue.resetStaticState(false);
          WidgetTreeNode.releaseDeclaredStaticReferences(-16218);
          DualLinkHashTable.clearStaticReferences((byte) -47);
          DelegatingCanvas.clearStaticReferences((byte) 20);
          CurrentRaidView.clearStaticReferences(0);
          IntHashTable.clearStaticReferences((byte) -114);
          ByteStorage.clearStaticReferences((byte) 23);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences((byte) 108);
          ReflectionCheckRequest.clearDeclaredStaticReferences(0);
          ByteArrayPoolSupport.clearStaticReferences(0);
          AchievementDisplayState.resetStaticState((byte) 84);
          InsetIconLabelRenderer.clearStaticReferences(37);
          StateStyledWidget.clearDeclaredStaticReferences(-13023);
          DialControlRenderer.resetStaticState(1);
          LinearSliderRenderer.clearStaticReferences(-1);
          TextLayout.clearTextLayoutStatics((byte) -24);
          UiWidget.clearStaticReferences((byte) -123);
          InteractiveWidget.clearInteractiveWidgetStatics(!param0);
          SingleChildWidgetContainer.clearDeclaredStaticReferences(6);
          ResizableModalDialog.releaseDeclaredStaticReferences((byte) -10);
          ModalDialog.clearStaticReferences(param0);
          DequeWidgetContainer.clearDeclaredStaticReferences((byte) -21);
          IntrusiveDequeCursor.clearSharedDefenceLabel((byte) 113);
          MenuFrameState.clearStaticReferences(30111);
          VorbisFloor.clearStaticReferences();
          AchievementSubmissionSupport.clearStaticReferences((byte) -69);
          QuickChatPhraseDefinition.clearQuickChatPhraseStatics((byte) 93);
          MeshRenderTables.clearStaticReferences(-73);
          QuickChatPhraseRepository.resetStaticState(32767);
          WeightedLruCache.clearStaticReferences(-23658);
          RaiderTypeDefinitions.clearStaticReferences(35);
          ClientTooltipState.resetStaticState((byte) -126);
          SocketConnector.clearStaticReferences(false);
          ProxyAuthenticationRequiredException.clearStaticReferences(98);
          NanoFrameTimer.clearStaticReferences(-102);
          ImageProducerRasterBuffer.clearStaticReferences(false);
          MasteryOrbTheme.clearStaticReferences(16760896);
          DisplayMode.clearStaticReferences((byte) -35);
          OverheadDungeonViewport.clearDungeonMapRendererStatics((byte) 114);
          IsometricDungeonViewport.clearViewportStaticReferences(77);
          RaidSetupAndResultsDialog.clearStaticReferences((byte) -88);
          MenuTextAndBackdropSupport.clearStaticReferences((byte) -29);
          CachedResourceArchiveFactory.clearStaticReferences(-90);
          DungeonViewSettings.clearStaticReferences((byte) -105);
          RaidEncounterDialog.clearStaticReferences(4296);
          KeyboardQueueState.clearStaticReferences(51);
          SocketArchiveNetworkClient.clearStaticReferences(35);
          DualLinkDeque.clearStaticReferences(false);
          NetworkArchiveRequest.resetStaticState(true);
          SectorCacheStore.clearStaticReferences(1148357992);
          DiskArchiveRequest.clearDeclaredStaticReferences(96);
          CachedArchiveSource.clearStaticReferences(true);
          DungeonTraversalAndSoundSupport.clearStaticReferences(false);
          ArchiveRequest.clearArchiveRequestStatics(21);
          LabeledWidgetContainer.clearStaticReferences(false);
          ValidatedTextField.clearDeclaredStaticReferences((byte) -41);
          EditableTextField.resetStaticState(4);
          ContentTransitionDialog.clearDeclaredStaticReferences(0);
          StripedProgressWidget.clearStaticReferences(false);
          NameSuggestionsPanel.releaseDeclaredStaticReferences((byte) -32);
          RichTextWidget.clearDeclaredStaticReferences((byte) -106);
          ValidationStatusIcon.clearLocalizationLoaderStatics((byte) 124);
          ValidationStatusWidget.clearValidationStatusStatics((byte) -89);
          CheckboxWidget.clearDeclaredStaticReferences(4935);
          TextFieldValidator.clearTextFieldValidatorStatics((byte) 19);
          DungeonMaskArtwork.clearStaticReferences(5);
          RegistrationAgreementPane.clearDeclaredStaticReferences(-119);
          MidiNoteMask.clearStaticReferences(false);
          SynthesizerVoice.clearStaticReferences();
          MusicPatch.clearDeclaredStaticReferences(0);
          MusicPatchEnvelope.clearStaticReferences((byte) 65);
          StartupRenderingSupport.clearStaticReferences(-37);
          DungeonWidgetContainer.clearStaticReferences((byte) -74);
          RaidPartySelectionDialog.clearStaticReferences(67);
          RadialSelectorWidget.clearDeclaredStaticReferences((byte) -7);
          MarkerSliderWidget.clearDeclaredStaticReferences((byte) 86);
          WhirlpoolHasher.clearStaticReferences((byte) -96);
          RichTextLayout.clearStaticReferences((byte) -34);
          DirectByteStorage.clearStaticReferences(124);
          GrowableIntArray.clearStaticReferences(-1);
          DraggableWidgetContainer.releaseDeclaredStaticReferences(119);
          DropTargetWidgetContainer.clearDropTargetStatics(31029);
          QuickChatParameterType.clearStaticReferences(1);
          IterableNodeHashTable.clearStaticReferences(true);
          SecondaryNodeDeque.clearStaticReferences(20);
          WeightedCacheEntry.clearStaticReferences((byte) -28);
          StrongCacheEntry.clearStrongCacheEntryStatics((byte) -78);
          ProxySocketConnector.clearStaticReferences(64);
          HostedAppletResources.clearStaticReferences((byte) -127);
          ClientSecureRandomState.clearStaticReferences((byte) -68);
          RaidPresentationResources.clearRaiderArtworkStatics(-101);
          SoundEffectVolumeSettings.clearStaticReferences(13054);
          SoundFilter.clearStaticReferences();
          NodeHashTableIterator.clearStaticReferences(0);
          SecondaryNodeDequeIterator.clearStaticReferences((byte) -90);
          SoundEffectHandle.clearSoundEffectHandleStatics(-28822);
          PackedBitSet.clearStaticReferences((byte) 112);
          ScreenPoint.clearStaticReferences(0);
          AchievementIconEntry.clearAchievementIconStatics(269);
          TexturedTitleSprite.clearStaticReferences(-1);
          TextTemplateBinding.clearStaticReferences(true);
          TextTemplateVariables.clearStaticReferences(param0);
          SoundEffect.clearStaticReferences(30);
          DungeonSoundEffectPlayback.clearDeclaredStaticReferences(0);
          VolumeAdjustedMusicTrack.clearStaticReferences(96);
          SkinnedButtonRenderer.clearDeclaredStaticReferences(-91);
          TextLinkRenderer.clearStaticReferences((byte) 126);
          TextFieldRenderer.clearDeclaredStaticReferences(24);
          PasswordFieldRenderer.releaseDeclaredStaticReferences(4741);
          CheckboxRenderer.clearStaticReferences((byte) -107);
          AlphaWidgetContainer.clearStaticReferences(false);
          HighscoreLookupRequest.clearStaticReferences((byte) 17);
          HighscoreSubmission.clearDeclaredStaticReferences(1);
          HighscorePlayerNameRecord.clearStaticReferences(127);
          SocialContactNode.clearStaticReferences((byte) -36);
          RaidRankingsRequest.clearDeclaredStaticReferences(112);
          ArchiveLoadStep.clearStaticReferences((byte) -128);
          QueuedGameServiceRequest.clearDeclaredStaticReferences(1);
          RaiderDefinition.clearRaiderDefinitionGlobals((byte) 16);
          DungeonRoomType.clearStaticReferences(19757);
          AccountRequestState.clearStaticReferences(0);
          AccountServiceResult.clearStaticReferences((byte) 75);
          SpriteAnimationPlayer.clearAnimationPlayerGlobals(115);
          ScaledAnimationFrameCache.resetStaticState((byte) 63);
          TutorialMessagePage.clearStaticReferences(194);
          ButtonGroupLink.clearButtonGroupLinkStatics(-102);
          SaveChangesDialog.clearSocialListStatics(-121);
          DungeonConfirmationDialog.clearConfirmationDialogReferences(88);
          FindDragonDialog.resetStaticState((byte) 58);
          GlowingOrbAnimation.clearStaticReferences((byte) 85);
          DisplayNameAvailabilityCheck.clearStaticReferences(36);
          ConnectionStage.clearStaticReferences((byte) 111);
          DeferredGamePacket.clearDeclaredStaticReferences(10625);
          RememberedLoginMethod.clearStaticReferences((byte) 117);
          UsernameLoginCredentials.clearStaticReferences(0);
          AlternateUsernameLoginCredentials.clearStaticReferences((byte) -94);
          EmailLoginCredentials.clearStaticReferences((byte) -115);
          PlainTextTooltip.clearStaticReferences((byte) 29);
          TextTooltip.clearTextTooltipStatics(-21);
          IconLabelTooltip.clearSpriteLoadingStatics(!param0);
          RaiderDetailsTooltip.clearDeclaredStaticReferences(18677);
          RoomDetailsTooltip.clearDeclaredStaticReferences(76);
          RoomConstructionOptionWidget.resetStaticState((byte) -66);
          RaiderTypeImageButton.clearStaticReferences((byte) 96);
          MasteryOrbWidget.clearMasteryOrbStatics(25161);
          DialogMessagePane.clearDeclaredStaticReferences(0);
          QueuedAchievementQuery.clearDeclaredStaticReferences(9);
          AchievementSubmission.clearDeclaredStaticReferences(-120);
          FixedPointVector3.clearStaticReferences(-125);
          FullscreenNoticeType.resetStaticState(-113);
          SavedRasterState.clearStaticReferences((byte) 122);
          ProgressLookupRequest.resetStaticState(-109);
          ProgressUpdateRequest.clearDungeonContentText(127);
          DecodedSpritePixelBuffers.clearStaticReferences((byte) 123);
          QueuedBinaryServiceSubmission.clearStaticReferences((byte) 36);
          WidgetStyle.clearStaticReferences(11877);
          TextLineMetrics.clearStaticReferences(400);
          AccountNameAvailabilityValidator.clearStaticReferences((byte) 102);
          PasswordValidator.clearDeclaredStaticReferences(1);
          EmailFormatValidator.clearStaticReferences(false);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences((byte) 75);
          AgeValidator.clearAgeValidatorStatics((byte) 117);
          MatchingFieldValidator.clearDeclaredStaticReferences(-15818);
          WidgetTransitionPhase.clearStaticReferences(25);
          TextHotspotBounds.resetStaticState(116);
          FieldValidationState.clearStaticReferences((byte) 106);
          DebouncedFieldValidator.clearStaticReferences(-1);
          EmailValidationError.resetStaticState(1781937827);
          this.field_p = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "DungeonAssault.B(" + param0 + ')');
        }
    }

    public DungeonAssault() {
    }

    private final boolean finishLoadingAndInitializeScreens(int param0) {
        int stackIn_46_0 = 0;
        int stackIn_46_1 = 0;
        boolean stackIn_50_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_46_0Lifetime1;
        int stackIn_46_1Lifetime1;
        var3 = field_K;
        try {
          AgeValidator.initializeMenuChoiceLabels(param0 - 23487);
          if (!TexturedTitleSprite.pollStartupAssetInitialization((java.applet.Applet) (this), 1041792321)) {
            return false;
          }
          DungeonTileState.measureRaidTutorialPanelWidth(param0 - 78);
          var2_int = param0;
          while (var2_int < 14) {
            stackIn_46_0 = ~var2_int;
            stackIn_46_1 = -5;
            if (stackIn_46_0 == stackIn_46_1) {
              GlowingOrbAnimation.field_f[var2_int] = (DungeonAssaultScreen) ((Object) new DungeonBuilderScreen());
            } else {
              if (var2_int == 5) {
                GlowingOrbAnimation.field_f[var2_int] = (DungeonAssaultScreen) ((Object) new RaiderRecruitmentScreen());
              } else {
                if (var2_int == 2) {
                  GlowingOrbAnimation.field_f[var2_int] = (DungeonAssaultScreen) ((Object) new RenownRankingsScreen());
                } else {
                  if (var2_int != 3) {
                    if (var2_int == 13) {
                      GlowingOrbAnimation.field_f[var2_int] = (DungeonAssaultScreen) ((Object) new IntroSequenceScreen());
                    } else {
                      if (var2_int == 7) {
                        GlowingOrbAnimation.field_f[var2_int] = (DungeonAssaultScreen) ((Object) new InstructionsScreen());
                      } else {
                        GlowingOrbAnimation.field_f[var2_int] = (DungeonAssaultScreen) ((Object) new MenuScreen(var2_int));
                      }
                    }
                  } else {
                    GlowingOrbAnimation.field_f[var2_int] = (DungeonAssaultScreen) ((Object) new DungeonOverviewScreen());
                  }
                }
              }
            }
            var2_int++;
          }
          ClientScreenTransitionState.field_b = 13;
          Bzip2State.field_z = 13;
          GlowingOrbAnimation.field_f[13].initializeScreen(false);
          if (ScrollableWidgetContainer.isOfflineMode(true)) {
            DungeonProfileState.field_d = null;
          }
          MasteryOrbTheme.setTargetFrameRate(50, 55);
          QuickChatPhraseDefinition.resetFrameTimingHistory(param0 + 0);
          SavedRasterState.field_A.requestCursorVisibility((java.awt.Component) ((Object) AwtRasterBuffer.field_h), (byte) 25, false);
          NameSuggestionsPanel.field_R = AwtRasterBuffer.field_h;
          DualLinkNode.initializeTutorialMessagePages(-26);
          stackIn_46_0Lifetime1 = ResourceArchive.field_k;
          stackIn_46_1Lifetime1 = 2;
          stackIn_50_0 = !(stackIn_46_0Lifetime1 < stackIn_46_1Lifetime1);
          DualLinkNode.field_k = stackIn_50_0;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "DungeonAssault.G(" + param0 + ')');
        }
    }

    final void prepareGameShutdown(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          VolumeAdjustedMusicTrack.closeGameAudioOutputs(96);
          if (null != RegistrationAgreementPane.field_R) {
            DungeonGridDimensions.exitFullscreen(930);
          }
          ClientShutdownSupport.shutdownClientServices(1);
          if (!param0) {
            field_G = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "DungeonAssault.F(" + param0 + ')');
        }
    }

    final void renderFrame(byte param0) {
        boolean stackIn_37_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        Object var3 = null;
        int var3_int = 0;
        IntegerListNode var3_ref = null;
        int var4_int = 0;
        long var4_long = 0L;
        RgbSprite var4 = null;
        int var5_int = 0;
        RgbSprite var5 = null;
        long var6_long = 0L;
        int var6 = 0;
        long var8 = 0L;
        int var10 = 0;
        java.awt.Canvas var11 = null;
        int var3_intLifetime1;
        int var4_intLifetime1;
        int var5_intLifetime1;
        var3 = null;
        var10 = field_K;
        try {
          var11 = InstructionsScreen.getActiveCanvas(false);
          if (DeferredGamePacket.shouldDrawStartupScreen((byte) 72)) {
            DungeonMaskArtwork.drawStartupScreenToCanvas((byte) -101, IntrusiveDeque.hasCanvasFocus(20), var11);
            return;
          }
          if (!ConnectionStage.field_h) {
            RaidPresentationResources.drawStartupLoadingScreen(var11, 18131);
            return;
          }
          if (param0 != 38) {
            this.updateScreensAndTransitions(true, (byte) -98);
          }
          if (!IncomingGamePacketState.isDungeonProfileReady(1)) {
            SocketArchiveNetworkClient.setLoadingStatus(10, 100.0f, ProgressLookupRequest.field_m);
            RaidPresentationResources.drawStartupLoadingScreen(var11, param0 + 18093);
            return;
          }
          RaidRankingsQueue.field_k = RaidRankingsQueue.field_k + 1;
          if (~TextTemplateVariables.field_a != ~ViewportSizingController.field_n) {
            BoundedRandomAccessFile.updateSelectedMenuScreen((byte) -24, ClientScreenTransitionState.field_b, true);
            if (DiskArchiveRequest.field_G != null) {
              DiskArchiveRequest.field_G.drawScreenWipe(true, RoomDetailsTooltip.field_f);
              RoomDetailsTooltip.field_f = RoomDetailsTooltip.field_f + 1;
              if (RoomDetailsTooltip.field_f == 64) {
                AccountRequestState.clearScreenWipeTransition((byte) 127);
              }
            }
          }
          if (DungeonGridDimensions.isClientNoticeVisible((byte) 35)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c);
            var3_int = 15 + ChatMessage.getMenuOverlayTextWidth((byte) -105);
            var4_int = 30 + KeyboardInput.getMenuOverlayTextHeight(4);
            TextTemplateVariables.drawClientMenuOverlay(DefaultWidgetThemeAccess.getMenuOverlayRowLayout((byte) 13), var3_int, var4_int, (byte) -127);
            TextHotspotBounds.drawGameOverlayChoices((byte) -119);
          }
          if (!MembershipStartupResources.scheduleLoginRetry(15000)) {
            if (QueuedBinaryServiceSubmission.isClientMessageDialogOpen((byte) -112) &&
              !DungeonGridDimensions.isClientNoticeVisible((byte) 109)) {
              SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c);
              HostedAppletResources.drawClientMessageDialogChoices(-126);
            }
          } else {
            if (RegistrationAgreementPane.field_R == null) {
              stackIn_37_0 = DungeonWidget.field_o;
            } else {
              stackIn_37_0 = true;
            }
            ScaledAnimationFrameCache.drawStartupOverlay(stackIn_37_0, (byte) 120);
          }
          if (~TextTemplateVariables.field_a != ~TextTemplateVariables.field_e) {
            var3_intLifetime1 = DungeonConfirmationDialog.field_t * 256 / 16;
            if (var3_intLifetime1 > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, 0, var3_intLifetime1);
            }
          }
          var3_ref = (IntegerListNode) (ProxyAuthenticationRequiredException.field_a.beginBackward(-24172));
          if (var3_ref != null) {
            if (null == MembershipStartupResources.field_b) {
              StartupRenderingSupport.buildAchievementNotificationSprite(true, var3_ref.field_j);
            }
            var4_intLifetime1 = 0;
            if (40 <= SocialListConnectionState.field_e) {
              if (80 > SocialListConnectionState.field_e) {
                var5_int = (SocialListConnectionState.field_e - 40 << 8) / 40;
                AccountNameResponses.field_g.drawScaledAlpha(8, 0, 32, 32, var5_int);
              } else {
                if (230 <= SocialListConnectionState.field_e) {
                  if (SocialListConnectionState.field_e >= 270) {
                    var4_intLifetime1 = 1;
                  } else {
                    var5_int = (-SocialListConnectionState.field_e + 270 << 8) / 40;
                    var4_intLifetime1 = 1;
                    AccountNameResponses.field_g.drawScaledAlpha(8, 0, 32, 32, var5_int);
                  }
                } else {
                  PacketBuffer.field_j[var3_ref.field_j].drawScaled(8, 0, 32, 32);
                }
              }
            }
            if ((1 & RaidRankingsQueue.field_k) != 0) {
              MembershipStartupResources.field_b.drawFlames();
            } else {
              if (var4_intLifetime1 == 0) {
                MembershipStartupResources.field_b.igniteSpriteSilhouette(AppletSessionContext.field_a, 0, 0);
              } else {
                MembershipStartupResources.field_b.advanceWithoutFuel();
              }
            }
            if (40 <= SocialListConnectionState.field_e) {
              if (80 <= SocialListConnectionState.field_e) {
                if (SocialListConnectionState.field_e < 230) {
                  IntrusiveNode.field_c.drawStringAlpha(FindDragonDialog.field_o[var3_ref.field_j], 48, 32 + IntrusiveNode.field_c.field_H >> 1, 0, -1, 128);
                } else {
                  if (270 > SocialListConnectionState.field_e) {
                    var5_intLifetime1 = (-SocialListConnectionState.field_e + 270 << 8) / 40;
                    IntrusiveNode.field_c.drawStringAlpha(FindDragonDialog.field_o[var3_ref.field_j], 48, 32 + IntrusiveNode.field_c.field_H >> 1, 0, -1, var5_intLifetime1 >> 1);
                  }
                }
              } else {
                var5_intLifetime1 = (-40 + SocialListConnectionState.field_e << 8) / 40;
                IntrusiveNode.field_c.drawStringAlpha(FindDragonDialog.field_o[var3_ref.field_j], 48, 32 + IntrusiveNode.field_c.field_H >> 1, 0, -1, var5_intLifetime1 >> 1);
              }
            }
          }
          if (ResourceArchive.field_k >= 2 &&
            DungeonPreviewSelection.field_b) {
            IntrusiveNode.field_c.drawString(Integer.toString(ClientFrameRateCounter.field_a), 20, 20, 16777215, 1);
            var4_long = Runtime.getRuntime().totalMemory();
            var6_long = Runtime.getRuntime().freeMemory();
            var8 = var4_long - var6_long;
            IntrusiveNode.field_c.drawString((int)(var8 >> 10) + "kb", 4, IntrusiveNode.field_c.field_H * 2 + 8, 16777215, -1);
            IntrusiveNode.field_c.drawString(CrossfadingMidiPcmStream.field_u, 20, 80, 16777215, 1);
          }
          var4 = AccountNameAvailabilityValidator.field_m[ProgressLookupRequest.field_n / 5];
          var5 = FixedPointCosineLookup.field_c[ProgressLookupRequest.field_n / 5];
          if (RaiderSelectionWidget.field_S != -1) {
            var6 = (int)((3.0 + Math.cos((double)((float)RaidActionResult.field_a / 20.0f))) * 64.0);
            var5.drawAdditive(RaiderSelectionWidget.field_S, SpriteAnimation.field_h, var6);
            var4.draw(RaiderSelectionWidget.field_S, SpriteAnimation.field_h);
          }
          LayeredWidgetTreeNode.drawRasterToCanvas(0, param0 - 161, var11, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "DungeonAssault.D(" + param0 + ')');
        }
    }

    static {
        field_J = "Beastman";
        field_G = "<col=E5A634>Your title, </col><%0><col=E5A634>, will appear in the Dragons of Renown table.";
        field_H = "Trap";
    }
}
