/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

public final class Chess extends NetworkGameClient {
    private int[] field_H;
    static String field_D;
    static int field_E;
    static ResourceArchive field_B;
    static String field_C;
    private int field_F;
    public static int field_G;

    final static void configureSharedInterfaceResources(String[] args, String[] param1, byte[] param2, IndexedSprite[] param3, ResourceArchive param4, int param5, int[] param6, byte[] param7, RgbSprite[][] param8, boolean param9, String[][] param10, ResourceArchive param11, int param12, ResourceArchive param13, int[] param14, RgbSprite[][] param15, String[][] param16, int param17, int param18) {
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var19 = null;
        String[] var20 = null;
        try {
          var20 = (String[]) null;
          IterableNodeHashTable.initializeLobbyInterface(args, param12, (byte) 31, param5, param6, param13, param2, param15, param14, param9, param3, param18, param16, param8, param10, (String[]) null, param4, param1, param11, param7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var19 = decompiledCaughtException;
          stackIn_4_0 = var19;
          stackIn_4_1 = new StringBuilder().append("Chess.P(");
          if (args == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param7 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param8 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',');
          if (param11 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          stackIn_37_1 = ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',');
          if (param14 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          stackIn_40_1 = ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',');
          if (param15 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          stackIn_43_1 = ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(',');
          if (param16 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param17).append(',').append(param18).append(')').toString());
        }
    }

    private final void buildBoardOverlayGeometry(int param0) {
        SpriteDecodeAndDisplaySupport.field_e = new MeshData(4, 2, 1);
        SpriteDecodeAndDisplaySupport.field_e.findOrAddVertex(-66, 0, -66);
        SpriteDecodeAndDisplaySupport.field_e.findOrAddVertex(66, 0, -66);
        SpriteDecodeAndDisplaySupport.field_e.findOrAddVertex(-66, 0, 66);
        SpriteDecodeAndDisplaySupport.field_e.findOrAddVertex(66, 0, 66);
        SpriteDecodeAndDisplaySupport.field_e.addFace(0, 1, 2, (byte) 1, (byte) -1, (short) 127, (short) -1);
        SpriteDecodeAndDisplaySupport.field_e.addFace(3, 2, 1, (byte) 1, (byte) -1, (short) 127, (short) -1);
        StripedProgressWidget.field_H = (SoftwareModelMesh) (SpriteDecodeAndDisplaySupport.field_e.createModel(100, 131072, 0, -10, 0));
        LobbyMenuAndPiecePreviewResources.field_b = (SoftwareModelMesh) (SpriteDecodeAndDisplaySupport.field_e.createModel(8, 131072, 0, -10, 0));
        ValidationStatusWidget.field_cb = new MeshData(4, 2, 1);
        ValidationStatusWidget.field_cb.findOrAddVertex(-344, 0, -344);
        ValidationStatusWidget.field_cb.findOrAddVertex(344, 0, -344);
        ValidationStatusWidget.field_cb.findOrAddVertex(-344, 0, 344);
        ValidationStatusWidget.field_cb.findOrAddVertex(344, 0, 344);
        ValidationStatusWidget.field_cb.addFace(param0, 1, 2, (byte) 1, (byte) -1, NodeHashTableIterator.field_g[ChessScreenAndThemeSupport.field_g], (short) -1);
        ValidationStatusWidget.field_cb.addFace(3, 2, 1, (byte) 1, (byte) -1, NodeHashTableIterator.field_g[ChessScreenAndThemeSupport.field_g], (short) -1);
        ValidationStatusWidget.field_cb.field_j[0] = NodeHashTableIterator.field_g[ChessScreenAndThemeSupport.field_g];
        ValidationStatusWidget.field_cb.field_j[1] = NodeHashTableIterator.field_g[ChessScreenAndThemeSupport.field_g];
        LobbyWidgetNode.field_q = (SoftwareModelMesh) (ValidationStatusWidget.field_cb.createModel(100, 131072, 0, -10, 0));
        ArchiveIndex.field_i = new MeshData(4, 2, 1);
        ArchiveIndex.field_i.findOrAddVertex(-66, 0, -66);
        ArchiveIndex.field_i.findOrAddVertex(66, 0, -66);
        ArchiveIndex.field_i.findOrAddVertex(-66, 0, 66);
        ArchiveIndex.field_i.findOrAddVertex(66, 0, 66);
        ArchiveIndex.field_i.addFace(0, 1, 2, (byte) 1, (byte) -1, (short) 960, (short) -1);
        ArchiveIndex.field_i.addFace(3, 2, 1, (byte) 1, (byte) -1, (short) 960, (short) -1);
        ArchiveIndex.field_i.field_j[0] = (short)960;
        ArchiveIndex.field_i.field_j[1] = (short)960;
        ChessBoardAndInterfaceAssets.field_a = (SoftwareModelMesh) (ArchiveIndex.field_i.createModel(100, 131072, 0, -10, 0));
        GameConnectionStage.field_i = new MeshData(4, 2, 1);
        GameConnectionStage.field_i.findOrAddVertex(-66, 0, -66);
        GameConnectionStage.field_i.findOrAddVertex(66, 0, -66);
        GameConnectionStage.field_i.findOrAddVertex(-66, 0, 66);
        GameConnectionStage.field_i.findOrAddVertex(66, 0, 66);
        GameConnectionStage.field_i.addFace(0, 1, 2, (byte) 1, (byte) -1, (short) 960, (short) -1);
        GameConnectionStage.field_i.addFace(3, 2, 1, (byte) 1, (byte) -1, (short) 960, (short) -1);
        GameConnectionStage.field_i.field_j[1] = (short)960;
        GameConnectionStage.field_i.field_j[0] = (short)960;
        AccountNameCheck.field_f = (SoftwareModelMesh) (GameConnectionStage.field_i.createModel(16, 131072, 0, -10, 0));
    }

    final static int getRegistrationAge(int param0) {
        if (param0 != 0) {
          field_D = (String) null;
        }
        return SecondaryNodeDeque.field_f;
    }

    final void updateGameTick(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        boolean discarded$2 = false;
        boolean stackIn_19_1 = false;
        int stackIn_54_1 = 0;
        boolean stackIn_55_2 = false;
        int stackIn_100_0 = 0;
        int stackIn_109_0 = 0;
        int var2;
        Object var2_ref;
        int var3;
        int var4;
        String[] var4_ref_String__;
        int var5;
        int var6;
        int var7;
        ChessMatchSession var8;
        int var9;
        int var10;
        int var11;
        ChessAchievementSubmission var12;
        int var2Lifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var2Lifetime1Lifetime1;
        int var2Lifetime1Lifetime2;
        int var5Lifetime2;
        int var3Lifetime2Lifetime1;
        int var3Lifetime2Lifetime2;
        var11 = field_G;
        if (param0 <= 50) {
          this.loadReplayControls(61);
        }
        ValidationStatusWidget.getKeyboardIdleTicks((byte) -16);
        ReflectionCheckRequest.field_n = LobbySelectionState.getClientTickCount(true);
        AccountAndClientServiceSupport.serviceAudioOutputs(-49);
        if (!SpriteGeometry.field_q.hasMidiData((byte) -125)) {
          LoginCredentialType.selectRandomBackgroundTrack(123);
        }
        if (!FramedTextWidgetRenderer.field_a.hasMidiData((byte) -126) &&
          AudioVolumeAndLobbyText.field_b != LobbySelectionState.field_a) {
          if (LobbySelectionState.field_a > AudioVolumeAndLobbyText.field_b) {
            fieldTemp$0 = AudioVolumeAndLobbyText.field_b + 2;
            AudioVolumeAndLobbyText.field_b = AudioVolumeAndLobbyText.field_b + 2;
            ClientAudioAndRenderSupport.setMasterVolumeFromLevel(80, fieldTemp$0);
          }
          if (AudioVolumeAndLobbyText.field_b > LobbySelectionState.field_a) {
            fieldTemp$1 = AudioVolumeAndLobbyText.field_b - 2;
            AudioVolumeAndLobbyText.field_b = AudioVolumeAndLobbyText.field_b - 2;
            ClientAudioAndRenderSupport.setMasterVolumeFromLevel(80, fieldTemp$1);
          }
        }
        if (StripedProgressWidget.field_R != null &&
          StripedProgressWidget.field_R.focusLost) {
          SpriteDecodeAndDisplaySupport.exitFullscreen(true);
          HighscoreAndSpriteSupport.requestDisplayResetIfNeeded(119);
        }
        stackIn_19_1 = (null != StripedProgressWidget.field_R);
        this.serviceFramework(stackIn_19_1, (byte) 31);
        if (LobbyFrameAndArchiveSupport.field_b) {
          this.initializeAssetArchives(111);
          LobbyFrameAndArchiveSupport.field_b = false;
        }
        LobbyPlayerRow.field_Eb = LobbyPlayerRow.field_Eb + 1;
        LobbyTextIconWidget.expireQueuedAchievementNotice(31553);
        if (IntHashTable.field_b != null &&
          IntHashTable.field_b.field_J == null) {
          WhirlpoolHasher.applyMatchButtonStyle(IntHashTable.field_b, 0);
        }
        TriangleRasterizer.useRasterClip();
        TriangleRasterizer.setProjectionCenter(370, PasswordLoginCredentials.getBoardVerticalOffset((byte) -63) + 240);
        if (PasswordValidator.shouldRunAccountStartupTick(30065)) {
          this.updateLoginFlow(-122);
          if (PasswordValidator.shouldRunAccountStartupTick(30065)) {
            if (AccountCreationResultPanel.isAccountMenuAvailable(-77)) {
              discarded$2 = this.advanceChessAssetLoading(19763, false);
            }
            return;
          }
        }
        if (AgeValidator.field_l) {
          if (ArrayWidgetContainer.isClientScreenReady((byte) 55)) {
            if (!ClientDisplaySupport.isNoticeDisplayActive(true)) {
              if (!LobbyTabbedPanel.resetLoginRetryDeadline(true)) {
                if (!LoginCredentialType.isNoticeMenuConfigured(true)) {
                  this.updateScreensAndMatchInput(false, 83);
                } else {
                  if (LoginBootstrapSupport.field_e == LoginBootstrapSupport.field_f) {
                    var2 = LabeledWidgetContainer.pollNoticeMenuSelection(true);
                    if (var2 == 1) {
                      Bzip2State.field_l = true;
                      ArchiveSourceManager.setMenuTextOffsets(0, -2, false);
                    }
                    this.updateScreensAndMatchInput(true, 12);
                  } else {
                    this.updateScreensAndMatchInput(false, 22);
                  }
                }
              } else {
                stackIn_54_1 = 68;
                stackIn_55_2 = (null != StripedProgressWidget.field_R);
                var2 = this.pollAccountUiActions((byte) stackIn_54_1, stackIn_55_2);
                if (var2 == 1 ||
                  var2 == 2) {
                  if (StripedProgressWidget.field_R != null) {
                    SpriteDecodeAndDisplaySupport.exitFullscreen(true);
                  }
                  if (var2 == 2) {
                    LobbyContextMenuController.openQuitPage(ArrayWidgetContainer.getActiveApplet(81), true);
                  }
                }
                this.updateScreensAndMatchInput(true, -114);
              }
            } else {
              if (0 == LoginBootstrapSupport.field_e) {
                var2 = LoginPanel.pollFullscreenMenuAction(true);
                if (var2 == 2) {
                  SpriteDecodeAndDisplaySupport.exitFullscreen(true);
                } else {
                  if (var2 != 3) {
                    if (var2 == 4) {
                      FullscreenFocusCanvas.field_d = true;
                      ArchiveSourceManager.setMenuTextOffsets(0, -6, false);
                    }
                  } else {
                    SpriteGeometry.configureDefaultAccountOverlayTheme(true, 15);
                  }
                }
              } else {
                this.updateScreensAndMatchInput(true, 101);
              }
              if (!ClientDisplaySupport.isNoticeDisplayActive(true)) {
                ClientContextException.field_e[IntrusiveDeque.field_f].initializeScreenSelection((byte) 114, true, -1);
              }
            }
          } else {
            ChessScreenAndThemeSupport.pollAccountFlagsAndEnterScreen(87);
          }
        } else {
          LobbyContextMenu.processAccountDialogInput(ReflectionCheckRequest.field_p, (byte) -120);
          if (this.advanceChessAssetLoading(19763, true)) {
            AgeValidator.field_l = true;
          }
        }
        if (!PcmOutputWorker.isSignedOutLobbyMode(-3)) {
          while (true) {
            var12 = (ChessAchievementSubmission) (WidgetThemeAndTooltipStyle.field_e.removeLast(1184188328));
            if (var12 == null) {
              break;
            }
            LobbyTextIconWidget.queueChessAchievementSubmission(var12, 4, (byte) 117);
          }
        }
        while (true) {
          if (!EmailFormatValidator.pollIncomingGamePacket((byte) 103, TypeZeroEncodedNameCredentials.field_r)) {
            LobbyOutputAndQuickChatSupport.flushLobbyPackets(0, (byte) 93);
            if (SocketConnector.field_f) {
              DisplayNameSelectionPanel.field_O = 0;
            }
            if (MultiMarkerSliderWidget.canAttemptLogin(124)) {
              var2Lifetime1 = this.attemptReconnect(0);
              if (var2Lifetime1 == 0 ||
                var2Lifetime1 == 1) {
                LobbyAssetsAndRequests.resendPendingLobbyRequests(-116, 2);
                FramedTextWidgetRenderer.resendPendingHighscoreRequests((byte) -76, 3);
                ChessTextAndInterfaceSupport.resendPendingAchievementPackets(4, 97);
                ChessBoardAndScoreSupport.resendPendingProgressRequests(5, 0);
                SavedRasterState.resendPendingLeaderboardRequests(7, 0);
                QuickChatPhraseDefinition.resetReflectionCheckQueue(true);
                if (var2Lifetime1 != 1) {
                  if (MatchPointerControl.field_j) {
                    BufferedRandomAccessFile.field_q = true;
                    DequeWidgetContainer.field_D = false;
                    DropTargetWidgetContainer.field_P = true;
                    if (ArchiveSourceManager.field_i) {
                      DualLinkDeque.field_d = LobbyTabLayout.field_b;
                      ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, false, 28333, 8);
                    } else {
                      ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, false, 28333, 0);
                    }
                    ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
                    ClientContextException.field_e[IntrusiveDeque.field_f].initializeScreenSelection((byte) 122, false, 0);
                    MatchPointerControl.field_j = false;
                    DefaultTextWidgetRenderer.field_h = false;
                    ArchiveSourceManager.field_i = false;
                  }
                  ContextMenuOverlayState.field_a = false;
                  LobbyPlayerRow.field_bc = false;
                } else {
                  LobbyPlayerRow.field_bc = true;
                  ContextMenuOverlayState.field_a = true;
                }
              }
              var3 = 0;
              if (2 == var2Lifetime1) {
                var3 = 1;
              }
              if (MatchPointerControl.field_j ||
                LobbyPlayerRow.field_bc ||
                ContextMenuOverlayState.field_a) {
                var3 = 1;
              }
              if (var3 != 0) {
                LobbyContextMenuController.enterAccountProgressStage(12);
              }
            }
            return;
          }
          if (9 == HorizontalSpriteSlider.field_B) {
            ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
            LobbyPlayerRow.field_bc = false;
            AsyncUrlDownload.field_h = 8;
            DualLinkDeque.field_d = GameConnectionStage.field_h.readString(0);
            continue;
          }
          if (HorizontalSpriteSlider.field_B == 14) {
            ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
            QuickChatParameterType.initializeLobbyCollections(MouseInputHandler.field_a.length, 1024, AccountServiceResult.getLobbyContactListContent(false), ChessMatchStatsSubmission.roundUpPowerOfTwo(8, 1045), IntrusiveNode.getLobbyTableListRowsWidget((byte) 19), ChessMatchStatsSubmission.roundUpPowerOfTwo(2000, 1045), true, 150, SecondaryNodeDeque.getLobbyTableRows(11520), WidgetAppearance.field_h);
            ClientLoadingAndRosterSupport.initializeSocialListContainers(ArchiveSourceManager.getFriendRosterContent(63910), MarkerSliderRenderer.getIgnoreRosterContent((byte) -57), (byte) 15);
            SocketConnector.field_f = true;
            AsyncUrlDownload.field_h = -2;
            DisplayNameSelectionPanel.field_O = 0;
            DequeWidgetContainer.field_D = false;
            MatchPointerControl.field_j = true;
            LobbyPlayerRow.field_bc = false;
            continue;
          }
          if (HorizontalSpriteSlider.field_B == 15) {
            if (MatchPointerControl.field_j) {
              ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
              TextLineMetrics.closeLobbyInputOverlays(0);
              LogoMeshData.clearChatHistory(false);
              MatchPointerControl.field_j = false;
              DequeWidgetContainer.field_D = false;
              BufferedRandomAccessFile.field_q = true;
              DropTargetWidgetContainer.field_P = true;
              DefaultTextWidgetRenderer.field_h = false;
              ArchiveSourceManager.field_i = false;
              AsyncUrlDownload.field_h = 0;
            }
            ContextMenuOverlayState.field_a = false;
            LobbyPlayerRow.field_bc = false;
            continue;
          }
          if (HorizontalSpriteSlider.field_B == 10 &&
            MatchPointerControl.field_j) {
            NanoFrameTimer.handleLobbyRosterPacket(17);
            continue;
          }
          if (HorizontalSpriteSlider.field_B == 67) {
            var2Lifetime1Lifetime1 = GameConnectionStage.field_h.readUnsignedByte(-105);
            var3Lifetime1 = 1 << var2Lifetime1Lifetime1;
            TextFieldFrameRenderer.field_w = TextFieldFrameRenderer.field_w | var3Lifetime1;
            ChatAndSpriteState.field_b = ChatAndSpriteState.field_b | var3Lifetime1;
            IndexedSpriteState.field_l.addFirst((IntrusiveNode) (new AchievementNotification(var2Lifetime1Lifetime1)), (byte) -108);
            continue;
          }
          if (HorizontalSpriteSlider.field_B != 57 &&
            HorizontalSpriteSlider.field_B != 58) {
            if (59 == HorizontalSpriteSlider.field_B) {
              if (ArchiveSourceManager.field_i ||
                DefaultTextWidgetRenderer.field_h) {
                ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
                if (ArchiveSourceManager.field_i) {
                  MatchingFieldValidator.field_p.leaveLocalMatchScreen(71, false);
                }
                DequeWidgetContainer.field_D = false;
                BufferedRandomAccessFile.field_q = true;
                DisplayNameSelectionPanel.field_O = 0;
                AsyncUrlDownload.field_h = -2;
                DefaultTextWidgetRenderer.field_h = false;
                SocketConnector.field_f = true;
                ArchiveSourceManager.field_i = false;
              }
              ContextMenuOverlayState.field_a = false;
              continue;
            }
            var2_ref = null;
            if (ArchiveSourceManager.field_i) {
              var2_ref = MatchingFieldValidator.field_p;
            } else {
              if (DefaultTextWidgetRenderer.field_h) {
                var2_ref = LobbyScrollbar.field_Lb;
              }
            }
            if (var2_ref != null) {
              if (HorizontalSpriteSlider.field_B == 60) {
                var3Lifetime2 = GameConnectionStage.field_h.readUnsignedShort(674914976);
                var4 = GameConnectionStage.field_h.readUnsignedByte(-101);
                var5 = GameConnectionStage.field_h.readInt((byte) -120);
                ((ChessMatchSession) (var2_ref)).field_B.setActiveTurn(var4, 255, var3Lifetime2);
                if (((ChessMatchSession) (var2_ref)).field_B.field_k == var3Lifetime2) {
                  ((ChessMatchSession) (var2_ref)).field_e = var5;
                } else {
                  ((ChessMatchSession) (var2_ref)).field_v = var5;
                }
                if (((ChessMatchSession) (var2_ref)).field_e == -1000) {
                  ((ChessMatchSession) (var2_ref)).field_e = var5;
                }
                if (((ChessMatchSession) (var2_ref)).field_v == -1000) {
                  ((ChessMatchSession) (var2_ref)).field_v = var5;
                }
                if (!((ChessMatchSession) (var2_ref)).field_c) {
                  ((ChessMatchSession) (var2_ref)).field_e = ((ChessMatchSession) (var2_ref)).field_e - 400;
                  ((ChessMatchSession) (var2_ref)).field_c = true;
                }
                if (((ChessMatchSession) (var2_ref)).field_k) {
                  continue;
                }
                ((ChessMatchSession) (var2_ref)).field_v = ((ChessMatchSession) (var2_ref)).field_v - 400;
                ((ChessMatchSession) (var2_ref)).field_k = true;
                continue;
              }
              if (HorizontalSpriteSlider.field_B == 61) {
                var3Lifetime2Lifetime1 = GameConnectionStage.field_h.readShort(true);
                var4Lifetime1 = GameConnectionStage.field_h.readShort(true);
                var5Lifetime2 = GameConnectionStage.field_h.readByte(0);
                ((ChessMatchSession) (var2_ref)).field_B.applyMatchMove(var3Lifetime2Lifetime1, var5Lifetime2, ((ChessMatchSession) (var2_ref)).field_t, -65, var4Lifetime1);
                RoundedTextButton.playChessMoveAudio(var5Lifetime2, ((ChessMatchSession) (var2_ref)).field_t.field_f[var4Lifetime1] & -16773121, ((ChessMatchSession) (var2_ref)).field_t.field_f[var3Lifetime2Lifetime1] & -16773121, 3);
                ((ChessMatchSession) (var2_ref)).recordCheckDisplayTime((byte) 26);
                continue;
              }
              if (HorizontalSpriteSlider.field_B == 62) {
                var3Lifetime2Lifetime2 = GameConnectionStage.field_h.readByte(0);
                ((ChessMatchSession) (var2_ref)).field_B.markMatchFinished((byte) 93, var3Lifetime2Lifetime2);
                if (null != MatchingFieldValidator.field_p) {
                  MatchingFieldValidator.field_p.field_B.field_f = var3Lifetime2Lifetime2;
                }
                ((ChessMatchSession) (var2_ref)).handleOnlineMatchResult(-100);
                continue;
              }
              if (HorizontalSpriteSlider.field_B == 63) {
                ((ChessMatchSession) (var2_ref)).field_B.field_m = GameConnectionStage.field_h.readUnsignedByte(-118);
                if (MatchingFieldValidator.field_p == null) {
                  continue;
                }
                ClientAudioAndRenderSupport.applyMatchButtonStyle(-116);
                continue;
              }
              if (HorizontalSpriteSlider.field_B == 64) {
                ((ChessMatchSession) (var2_ref)).field_B.field_e = GameConnectionStage.field_h.readUnsignedByte(-82);
                continue;
              }
              if (HorizontalSpriteSlider.field_B == 65) {
                ((ChessMatchSession) (var2_ref)).field_B.field_c = GameConnectionStage.field_h.readUnsignedByte(-100);
                if (null == MatchingFieldValidator.field_p) {
                  continue;
                }
                ConfirmedEmailAvailabilityValidator.updateRematchMenuLabel(-37);
                continue;
              }
              if (66 == HorizontalSpriteSlider.field_B) {
                ((ChessMatchSession) (var2_ref)).field_A = GameConnectionStage.field_h.readUnsignedByte(-88);
                continue;
              }
            }
            this.dispatchCommonPacket(true);
            continue;
          }
          ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
          var2Lifetime1Lifetime2 = GameConnectionStage.field_h.readUnsignedByte(-81);
          stackIn_100_0 = (GameConnectionStage.field_h.readUnsignedByte(-111) != 1) ? 0 : 1;
          var3Lifetime3 = stackIn_100_0;
          var4_ref_String__ = new String[GameConnectionStage.field_h.readUnsignedByte(-106)];
          var5Lifetime1 = GameConnectionStage.field_h.readByte(0);
          if (var5Lifetime1 < 0) {
            var5Lifetime1 = -2;
          }
          for (var6 = 0; var6 < var4_ref_String__.length; var6++) {
            var4_ref_String__[var6] = GameConnectionStage.field_h.readPrefixedString(false);
          }
          var6Lifetime1 = GameConnectionStage.field_h.readUnsignedByte(-123);
          var7 = -1;
          if (var5Lifetime1 >= 0) {
            stackIn_109_0 = (var5Lifetime1 != var6Lifetime1) ? 4096 : 0;
            var7 = stackIn_109_0;
          }
          VertexNormalAccumulator.field_e = null;
          var8 = new ChessMatchSession(true, var2Lifetime1Lifetime2, var4_ref_String__, var5Lifetime1, var7, var3Lifetime3 != 0);
          var8.field_B.field_k = var6Lifetime1;
          var9 = GameConnectionStage.field_h.readUnsignedByte(-109);
          if (1 == var9) {
            var8.field_B.readInitialBoardState(0, GameConnectionStage.field_h, var8.field_t, var8);
          }
          if (HorizontalSpriteSlider.field_B == 57) {
            MatchingFieldValidator.field_p = var8;
            ArchiveSourceManager.field_i = true;
            LobbyScrollbar.field_Lb = null;
            ClientAudioAndRenderSupport.applyMatchButtonStyle(-111);
            ConfirmedEmailAvailabilityValidator.updateRematchMenuLabel(-39);
            EncodedNameLoginCredentials.updateMainScreenViewFlag(-7125);
            AsyncUrlDownload.field_h = -1;
            DequeWidgetContainer.field_D = true;
          } else {
            LobbyScrollbar.field_Lb = var8;
            MatchingFieldValidator.field_p = null;
            DefaultTextWidgetRenderer.field_h = true;
            TriangleRasterizer.useRasterClip();
            TriangleRasterizer.setProjectionCenter(370, 240 + PasswordLoginCredentials.getBoardVerticalOffset((byte) -63));
            var10 = BoundedRandomAccessFile.getPlayerRelativeSide(var8.field_B.field_f, 0, var8.field_B.field_k);
            if (var10 != -2) {
              AsyncUrlDownload.field_h = 3;
              var8.field_d = 75;
            } else {
              AsyncUrlDownload.field_h = -1;
            }
          }
          ContextMenuOverlayState.field_a = false;
          DequeWidgetContainer.field_D = true;
        }
    }

    final void prepareGameShutdown(byte param0) {
        GameConnectionStage.disposeClientAudioOutputs(-2919);
        int var2 = -63 / ((-31 - param0) / 42);
        if (StripedProgressWidget.field_R != null) {
          SpriteDecodeAndDisplaySupport.exitFullscreen(true);
        }
        HighscorePlayerEntry.shutdownAppletClient(-25220);
    }

    private final void loadMenuArtwork(byte param0) {
        StatefulWidgetRenderer.setStartupLoadingStatus(-20, ChessBoardAndInterfaceAssets.field_e, 92.0f);
        this.renderFrame(true);
        CacheEntry.field_s = ValidationStatusIcon.loadNamedIndexedSprite("logo", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        IntrusiveNode.field_g = ValidationStatusIcon.loadNamedIndexedSprite("achievements", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        GrowableIntArray.field_g = ValidationStatusIcon.loadNamedIndexedSprite("instructions", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        DelegatingCanvas.field_g = ValidationStatusIcon.loadNamedIndexedSprite("rankings", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        CacheEntry.field_s.field_a = -(CacheEntry.field_s.field_k / 2) + 320;
        CacheEntry.field_s.field_m = CacheEntry.field_s.field_h / 4;
        IntrusiveNode.field_g.field_m = CacheEntry.field_s.field_m;
        GrowableIntArray.field_g.field_m = CacheEntry.field_s.field_m;
        DelegatingCanvas.field_g.field_m = CacheEntry.field_s.field_m;
        IntrusiveNode.field_g.field_a = 320 - IntrusiveNode.field_g.field_k / 2;
        GrowableIntArray.field_g.field_a = -(GrowableIntArray.field_g.field_k / 2) + 320;
        DelegatingCanvas.field_g.field_a = 320 - DelegatingCanvas.field_g.field_k / 2;
        PendingProgressSubmission.field_n = new IndexedSprite[12];
        if (param0 != 16) {
          return;
        }
        PendingProgressSubmission.field_n[7] = null;
        PendingProgressSubmission.field_n[8] = CacheEntry.field_s;
        PendingProgressSubmission.field_n[4] = DelegatingCanvas.field_g;
        PendingProgressSubmission.field_n[5] = GrowableIntArray.field_g;
        PendingProgressSubmission.field_n[1] = CacheEntry.field_s;
        PendingProgressSubmission.field_n[9] = null;
        PendingProgressSubmission.field_n[2] = CacheEntry.field_s;
        PendingProgressSubmission.field_n[3] = null;
        PendingProgressSubmission.field_n[6] = IntrusiveNode.field_g;
        PendingProgressSubmission.field_n[11] = CacheEntry.field_s;
        PendingProgressSubmission.field_n[10] = null;
        PendingProgressSubmission.field_n[0] = CacheEntry.field_s;
        this.buildInstructionsPanelBackground((byte) 117);
        BrowserLoginMethod.field_c = ChessScreenAndThemeSupport.loadIndexedSpriteFramesByName(1, "", "help", ChessBoardAndInterfaceAssets.field_d);
        EncodedNameLoginCredentials.field_l = ValidationStatusIcon.loadNamedIndexedSprite("clock", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        DirectByteStorage.field_g = ValidationStatusIcon.loadNamedIndexedSprite("clock_button", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        LeaderboardQuery.field_v = ChessScreenAndThemeSupport.loadIndexedSpriteFramesByName(param0 ^ 17, "", "clock_numbers", ChessBoardAndInterfaceAssets.field_d);
        CachedArchiveSource.field_y = ValidationStatusIcon.loadNamedIndexedSprite("clock_display_separator", 8221, "", ChessBoardAndInterfaceAssets.field_d);
    }

    final void renderFrame(boolean param0) {
        Object stackIn_3_0 = null;
        boolean stackIn_26_0 = false;
        Object var2;
        int var3_int;
        Runtime var3;
        int var4;
        int var5;
        Object var6;
        var5 = field_G;
        if (StripedProgressWidget.field_R == null) {
          stackIn_3_0 = DirectByteStorage.field_h;
        } else {
          stackIn_3_0 = StripedProgressWidget.field_R;
        }
        var6 = stackIn_3_0;
        var2 = var6;
        if (PasswordValidator.shouldRunAccountStartupTick(30065)) {
          EncodedNameLoginCredentials.drawClientLoadingOrMenu((java.awt.Canvas) (var6), param0, EmailFormatValidator.canDrawClientSurface(103));
          return;
        }
        if (!AgeValidator.field_l) {
          AccountAndMenuSupport.drawStartupProgressToCanvas(-12, (java.awt.Canvas) (var6));
          return;
        }
        if (!ArrayWidgetContainer.isClientScreenReady((byte) 55)) {
          StatefulWidgetRenderer.setStartupLoadingStatus(-20, SocketConnector.field_g, 100.0f);
          AccountAndMenuSupport.drawStartupProgressToCanvas(-12, (java.awt.Canvas) (var6));
          return;
        }
        if (AsyncUrlDownload.field_h == IntrusiveDeque.field_f) {
          DualLinkNode.drawCurrentChessScreen(SocketConnector.field_e, IntrusiveDeque.field_f, (byte) -86, true);
        } else {
          MusicPatchNode.field_w.setCameraOrbit(-0.1, (double)LobbyPlayerRow.field_Eb / 300.0, true);
          if (MultiMarkerSliderWidget.field_T < 16) {
            DualLinkNode.drawCurrentChessScreen(SocketConnector.field_e, IntrusiveDeque.field_f, (byte) -86, false);
          } else {
            DualLinkNode.drawCurrentChessScreen(DequeWidgetContainer.field_D, AsyncUrlDownload.field_h, (byte) -86, false);
          }
        }
        if (!SocketConnector.field_e ||
          !DequeWidgetContainer.field_D) {
          DebouncedFieldValidator.drawLobbyLayers(-7093, ChessMatchStatsSubmission.shouldDrawClientFrame(true));
        }
        if (ClientDisplaySupport.isNoticeDisplayActive(param0)) {
          SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c);
          StatefulWidgetRenderer.configurePopupFrame(LogoMeshData.field_r, (byte) -17, LogoMeshData.field_r[0].field_t, LogoMeshData.field_r[0].field_w);
        }
        if (LobbyTabbedPanel.resetLoginRetryDeadline(param0) &&
          !ClientDisplaySupport.isNoticeDisplayActive(param0)) {
          if (StripedProgressWidget.field_R != null) {
            stackIn_26_0 = true;
          } else {
            stackIn_26_0 = TextFieldFrameRenderer.field_x;
          }
          MenuSelectionInput.drawMenuOverlay(stackIn_26_0, -122);
        } else {
          if (LoginCredentialType.isNoticeMenuConfigured(param0) &&
            !ClientDisplaySupport.isNoticeDisplayActive(true)) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c);
            ChessScreenAndThemeSupport.configureLobbyMenuFrame(LogoMeshData.field_r, -105, LogoMeshData.field_r[0].field_t, LogoMeshData.field_r[0].field_w);
          }
        }
        if (LoginBootstrapSupport.field_f != LoginBootstrapSupport.field_e) {
          var3_int = DropTargetWidgetContainer.field_S * 256 / 16;
          if (var3_int > 0) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c, 0, var3_int);
          }
        }
        if (TypeZeroEncodedNameCredentials.field_t >= 2) {
          var3 = Runtime.getRuntime();
          var4 = (int)(var3.totalMemory() - var3.freeMemory()) >> 20;
          WeightedLruCache.field_j.drawString(LobbyAndLogoSupport.field_a + " fps; " + var4 + "MiB", 30, 70, 267386880, -1);
        }
        AccountActionButtonRenderer.drawAchievementToast(16777215);
        MusicPatch.drawRasterToCanvas(0, (byte) 98, (java.awt.Canvas) (var6), 0);
    }

    private final void loadChessBoardAndPieceModels(int param0) {
        short[] dupTemp$0 = null;
        int stackIn_7_0 = 0;
        int var2;
        int var3;
        short[] var4_ref_short__;
        int var4;
        int var5;
        int[] var5_ref_int__;
        short[] var6;
        int var7_int;
        int[] var7;
        int var8;
        short[] var9;
        short[] var10;
        int var11;
        short[] var12;
        short[] var13;
        int var7_intLifetime1;
        short[] var4_ref_short__Lifetime1;
        int var2Lifetime1;
        var8 = field_G;
        ChessBoardAndScoreSupport.field_a = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "chess_board2");
        LobbyActionAndBoardResources.field_g = (SoftwareModelMesh) (ChessBoardAndScoreSupport.field_a.createModel(96, 1365, 5, -10, 5));
        QuickChatCategoryDefinition.field_v = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "coin");
        DebouncedFieldValidator.field_e = (SoftwareModelMesh) (QuickChatCategoryDefinition.field_v.createModel(96, 1365, 5, -10, 5));
        var2 = ChessScreenAndThemeSupport.field_g;
        if (var2 != 1 &&
          var2 != 0) {
        }
        stackIn_7_0 = (1 != ChessScreenAndThemeSupport.field_g) ? 14 : 28;
        var2Lifetime1 = stackIn_7_0;
        LobbyContactSupport.field_c = new SoftwareModelMesh[var2Lifetime1];
        CachedArchiveSource.field_w = new MeshData[var2Lifetime1];
        DelayedGamePacket.field_l = new MeshData[var2Lifetime1];
        ChessBoardRenderer.field_u = new SoftwareModelMesh[var2Lifetime1];
        var3 = ChessScreenAndThemeSupport.field_g;
        if (var3 == 1) {
          for (var3 = 1; var3 < var2Lifetime1; var3++) {
            if (null != AccountNameAvailabilityValidator.field_u[var3]) {
              this.loadPieceModelVariant(2, "halloween_backgrounds", AccountNameAvailabilityValidator.field_u[var3], true, var3, AccountNameAvailabilityValidator.field_w[var3]);
            }
            if (null != DelayedGamePacket.field_l[var3]) {
              ChessBoardRenderer.field_u[var3] = (SoftwareModelMesh) (DelayedGamePacket.field_l[var3].createModel(96, 1365, 5, -10, 5));
              LobbyContactSupport.field_c[var3] = (SoftwareModelMesh) (CachedArchiveSource.field_w[var3].createModel(96, 1365, 5, -10, 5));
            }
          }
        } else {
          if (0 == var3) {
          }
          for (var3 = 1; var3 < var2Lifetime1; var3++) {
            if (var3 == 13) {
              DelayedGamePacket.field_l[var3] = new MeshData(new MeshData[]{DelayedGamePacket.field_l[11]}, 1);
              DelayedGamePacket.field_l[var3].rotateY180();
              CachedArchiveSource.field_w[var3] = new MeshData(new MeshData[]{CachedArchiveSource.field_w[11]}, 1);
              CachedArchiveSource.field_w[var3].rotateY180();
            }
            if (ChessSceneryCatalog.field_e[var3] != null) {
              this.loadPieceModelVariant(2, "", ChessSceneryCatalog.field_e[var3], true, var3, ChessSceneryCatalog.field_d[var3]);
            }
            if (DelayedGamePacket.field_l[var3] != null) {
              if (3 == var3 ||
                var3 == 4 ||
                var3 == 5 ||
                6 == var3) {
                var13 = DelayedGamePacket.field_l[var3].field_j;
                var12 = var13;
                var9 = var12;
                var4_ref_short__ = var9;
                for (var5 = var13.length - 1; var5 >= 0; var5--) {
                  var4_ref_short__[var5] = (short)(16296 - ModalDialog.nextIntBelowBound(28207, TypeZeroEncodedNameCredentials.field_n, 16));
                }
              }
              ChessBoardRenderer.field_u[var3] = (SoftwareModelMesh) (DelayedGamePacket.field_l[var3].createModel(96, 1365, 5, -10, 5));
              LobbyContactSupport.field_c[var3] = (SoftwareModelMesh) (CachedArchiveSource.field_w[var3].createModel(96, 1365, 5, -10, 5));
            }
          }
        }
        this.buildBoardOverlayGeometry(0);
        IntrusiveNodeHashTable.field_k[0] = null;
        var3 = ChessScreenAndThemeSupport.field_g;
        if (1 == var3) {
          IntrusiveNodeHashTable.field_k[1] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/white_pawn_halloween");
          IntrusiveNodeHashTable.field_k[4] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/white_rook_halloween");
          IntrusiveNodeHashTable.field_k[2] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/white_knight_halloween");
          IntrusiveNodeHashTable.field_k[3] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/white_bishop_halloween");
          IntrusiveNodeHashTable.field_k[5] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/white_queen_halloween");
          IntrusiveNodeHashTable.field_k[6] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/white_king_halloween");
        } else {
          if (var3 != 0) {
          }
          IntrusiveNodeHashTable.field_k[1] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "white_pawn");
          IntrusiveNodeHashTable.field_k[4] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "white_rook");
          IntrusiveNodeHashTable.field_k[2] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "white_knight");
          IntrusiveNodeHashTable.field_k[3] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "white_bishop");
          IntrusiveNodeHashTable.field_k[5] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "white_queen");
          IntrusiveNodeHashTable.field_k[6] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "white_king_gold_crown");
        }
        RichTextWidget.field_N[0] = null;
        for (var3 = 1; var3 <= 6; var3++) {
          RichTextWidget.field_N[var3] = (SoftwareModelMesh) (IntrusiveNodeHashTable.field_k[var3].createModel(NameSuggestionsPanel.field_P[ChessScreenAndThemeSupport.field_g], ProgressMessageDialog.field_sb[ChessScreenAndThemeSupport.field_g], 5, -10, 5));
          LoginBootstrapSupport.field_b[var3] = new MeshData(new MeshData[]{IntrusiveNodeHashTable.field_k[var3]}, 1);
          dupTemp$0 = LoginBootstrapSupport.field_b[var3].field_j;
          var10 = dupTemp$0;
          var4_ref_short__Lifetime1 = dupTemp$0;
          for (var5 = LoginBootstrapSupport.field_b[var3].field_j.length - 1; 0 <= var5; var5--) {
            var10[var5] = (short)0;
          }
          LoginBootstrapSupport.field_b[var3].transformVertices(this.field_H);
          ClientOverlayAndReplySupport.field_c[var3] = (SoftwareModelMesh) (LoginBootstrapSupport.field_b[var3].createModel(NameSuggestionsPanel.field_P[ChessScreenAndThemeSupport.field_g], ProgressMessageDialog.field_sb[ChessScreenAndThemeSupport.field_g], 5, -10, 5));
          MusicPatchEnvelope.field_c[var3] = new MeshData(new MeshData[]{IntrusiveNodeHashTable.field_k[var3]}, 1);
          for (var5 = MusicPatchEnvelope.field_c[var3].field_h - 1; var5 >= 0; var5--) {
            MusicPatchEnvelope.field_c[var3].field_C[var5] = -MusicPatchEnvelope.field_c[var3].field_C[var5];
          }
          var5_ref_int__ = MusicPatchEnvelope.field_c[var3].field_O;
          MusicPatchEnvelope.field_c[var3].field_O = MusicPatchEnvelope.field_c[var3].field_P;
          MusicPatchEnvelope.field_c[var3].field_P = var5_ref_int__;
          ChessTextAndInterfaceSupport.field_b[var3] = (SoftwareModelMesh) (MusicPatchEnvelope.field_c[var3].createModel(NameSuggestionsPanel.field_P[ChessScreenAndThemeSupport.field_g], ProgressMessageDialog.field_sb[ChessScreenAndThemeSupport.field_g], 5, 10, 5));
        }
        var3 = ChessScreenAndThemeSupport.field_g;
        if (var3 != 1) {
          if (var3 == 0) {
          }
          IntrusiveNodeHashTable.field_k[1] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "black_pawn2_lighter");
          IntrusiveNodeHashTable.field_k[4] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "black_rook2_lighter");
          IntrusiveNodeHashTable.field_k[2] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "black_knight2_lighter");
          IntrusiveNodeHashTable.field_k[3] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "black_bishop2_lighter");
          IntrusiveNodeHashTable.field_k[5] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "black_queen_lighter");
          IntrusiveNodeHashTable.field_k[6] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "", "black_king_red_crown2_lighter");
        } else {
          IntrusiveNodeHashTable.field_k[1] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/black_pawn_halloween");
          IntrusiveNodeHashTable.field_k[4] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/black_rook_halloween");
          IntrusiveNodeHashTable.field_k[2] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/black_knight_halloween");
          IntrusiveNodeHashTable.field_k[3] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/black_bishop_halloween");
          IntrusiveNodeHashTable.field_k[5] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/black_queen_halloween");
          IntrusiveNodeHashTable.field_k[6] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, "halloween_chess_foreground", "halloween_chess_pieces/black_king_halloween");
        }
        var3 = -19 % ((26 - param0) / 45);
        DualLinkDeque.field_f[0] = null;
        var3 = NameSuggestionsPanel.field_P[ChessScreenAndThemeSupport.field_g];
        var4 = ProgressMessageDialog.field_sb[ChessScreenAndThemeSupport.field_g];
        for (var5 = 1; var5 <= 6; var5++) {
          DualLinkDeque.field_f[var5] = (SoftwareModelMesh) (IntrusiveNodeHashTable.field_k[var5].createModel(var3, var4, 5, -10, 5));
          LoginBootstrapSupport.field_b[var5] = new MeshData(new MeshData[]{IntrusiveNodeHashTable.field_k[var5]}, 1);
          var6 = LoginBootstrapSupport.field_b[var5].field_j;
          for (var7_int = LoginBootstrapSupport.field_b[var5].field_j.length - 1; var7_int >= 0; var7_int--) {
            var6[var7_int] = (short)0;
          }
          LoginBootstrapSupport.field_b[var5].transformVertices(this.field_H);
          ChessPieceAndFontSupport.field_f[var5] = (SoftwareModelMesh) (LoginBootstrapSupport.field_b[var5].createModel(var3, var4, 5, -10, 5));
          MusicPatchEnvelope.field_c[var5] = new MeshData(new MeshData[]{IntrusiveNodeHashTable.field_k[var5]}, 1);
          var11 = -1 + MusicPatchEnvelope.field_c[var5].field_h;
          var7_intLifetime1 = var11;
          while (var11 >= 0) {
            MusicPatchEnvelope.field_c[var5].field_C[var11] = -MusicPatchEnvelope.field_c[var5].field_C[var11];
            var11--;
          }
          var7 = MusicPatchEnvelope.field_c[var5].field_O;
          MusicPatchEnvelope.field_c[var5].field_O = MusicPatchEnvelope.field_c[var5].field_P;
          MusicPatchEnvelope.field_c[var5].field_P = var7;
          GzipInflater.field_c[var5] = (SoftwareModelMesh) (MusicPatchEnvelope.field_c[var5].createModel(var3 * 4, var4 / 4, 5, 10, 5));
        }
        for (var5 = -1 + IntrusiveNodeHashTable.field_k.length; 0 <= var5; var5--) {
          IntrusiveNodeHashTable.field_k[var5] = null;
        }
        for (var5 = LoginBootstrapSupport.field_b.length - 1; var5 >= 0; var5--) {
          LoginBootstrapSupport.field_b[var5] = null;
        }
        ClientOverlayAndReplySupport.field_c[0] = null;
        ChessPieceAndFontSupport.field_f[0] = null;
        TriangleRasterizer.rebuildPaletteWithGamma(0.6000000238418579f);
        TriangleRasterizer.useRasterClip();
        TriangleRasterizer.setProjectionCenter(370, PasswordLoginCredentials.getBoardVerticalOffset((byte) -63) + 240);
        this.generatePieceSprites(true);
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        if (param0 != 2137) {
          field_C = (String) null;
        }
        field_D = null;
        field_B = null;
    }

    private final void setSpriteBlueChannelLowBit(boolean param0, RgbSprite param1) {
        int[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int[] var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = field_G;
        try {
          var6 = param1.field_x;
          var3 = var6;
          var4 = -1 + var6.length;
          if (param0) {
            this.renderFrame(true);
          }
          while (var4 >= 0) {
            var3[var4] = DisplayNameSelectionPanel.bitwiseOr(var3[var4], 1);
            var4--;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("Chess.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void loadReplayControls(int param0) {
        StatefulWidgetRenderer.setStartupLoadingStatus(-20, ChessBoardAndInterfaceAssets.field_e, 88.0f);
        this.renderFrame(true);
        RgbSprite var6 = new RgbSprite(25, 25);
        RgbSprite var3 = new RgbSprite(25, 25);
        int[] var4 = new int[]{12, 3, 19, 10, 15, 10, 15, 18, 10, 18, 10, 10, 6, 10, 12, 4};
        var6.bindAsRenderTarget();
        SoftwareRasterizer.fillRoundedRectangle(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c, 4, 1647364);
        PolygonScanlineRasterizer.fillPolygon(var4, 16777215);
        var3.bindAsRenderTarget();
        SoftwareRasterizer.fillRoundedRectangle(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c, 4, 1647364);
        PolygonScanlineRasterizer.fillPolygon(var4, 255);
        FrameAndChatAssets.field_d = var6.copy();
        WhirlpoolHasher.field_e = var3.copy();
        var6.rotateClockwise();
        var3.rotateClockwise();
        ConnectionStageAndAccountUiSupport.field_c = var6.copy();
        ProgressMessageDialog.field_rb = var3.copy();
        PlayerReportPacketSupport.field_b = var6.copyMirroredHorizontally();
        ContactRosterAndTextSupport.field_d = var3.copyMirroredHorizontally();
        var6.rotateClockwise();
        var3.rotateClockwise();
        SingleChildWidgetContainer.field_G = var6.copy();
        int var5 = -41 / ((19 - param0) / 56);
        ProgressMessageDialog.field_xb = var3.copy();
        ValidatedTextField.field_Z = new RgbSprite(77, 20);
        ValidatedTextField.field_Z.bindAsRenderTarget();
        SoftwareRasterizer.fillRoundedRectangle(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c, -1 + SoftwareRasterizer.field_c / 2, 1449732);
        EncodedNameLoginCredentials.field_j.setAsRasterTarget(48);
        MouseWheelInput.field_c = ChessScreenAndThemeSupport.loadIndexedSpriteFramesByName(1, "", "history_replay_controls", ChessBoardAndInterfaceAssets.field_d);
        IsaacCipher.field_g = HighscorePlayerEntry.loadSpriteFramesByName(ChessBoardAndInterfaceAssets.field_d, "turntime_icons", 2993, "");
    }

    private final void initializeAssetArchives(int param0) {
        if (MidiNoteMask.field_o != null) {
          ChessTextAndInterfaceSupport.loadLocalizedChessText(5, MidiNoteMask.field_o);
          MidiNoteMask.field_o = null;
          SocketArchiveNetworkClient.resetFrameTiming(0);
        }
        if (param0 < 43) {
          this.field_F = 37;
        }
        ChessBoardAndInterfaceAssets.field_d = BirthDateValidator.openGameResourceArchive(1, (byte) 127);
        BufferedRandomAccessFile.field_m = BirthDateValidator.openGameResourceArchive(2, (byte) 127);
        GameConnectionStage.field_g = BirthDateValidator.openGameResourceArchive(3, (byte) 127);
        LeaderboardQuery.field_o = BirthDateValidator.openGameResourceArchive(4, (byte) 127);
        QuickChatParameterAndSpriteSupport.field_g = BirthDateValidator.openGameResourceArchive(5, (byte) 127);
        HorizontalSpriteSlider.field_q = BirthDateValidator.openGameResourceArchive(6, (byte) 127);
        ChatVisibilityAndAccountResultState.field_b = BirthDateValidator.openGameResourceArchive(7, (byte) 127);
        AccountSessionState.field_d = BirthDateValidator.openGameResourceArchive(9, (byte) 127);
        LobbyRosterAndInterfaceSupport.field_b = BirthDateValidator.openGameResourceArchive(13, (byte) 127);
    }

    private final void loadFontsAndAchievementArtwork(int param0) {
        int var2 = 0;
        int var3 = field_G;
        StatefulWidgetRenderer.setStartupLoadingStatus(-20, ChessBoardAndInterfaceAssets.field_e, 85.0f);
        this.renderFrame(true);
        WeightedLruCache.field_j = LoginCredentials.loadBitmapFontByName(param0 - 16231, ChessBoardAndInterfaceAssets.field_d, "font", AccountSessionState.field_d, "");
        ClientOverlayAndReplySupport.field_b = LoginCredentials.loadBitmapFontByName(param0 - 16231, DefaultWidgetThemeSupport.field_e, "", ByteStorage.field_b, "kartika13");
        ClientOverlayAndReplySupport.field_d = LoginCredentials.loadBitmapFontByName(0, DefaultWidgetThemeSupport.field_e, "", ByteStorage.field_b, "roman12");
        LoginCredentials.loadBitmapFontByName(0, ChessBoardAndInterfaceAssets.field_d, "font_prose_bold", AccountSessionState.field_d, "");
        ArchiveIndex.field_n = ValidationStatusIcon.loadNamedIndexedSprite("unachieved", 8221, "basic", DefaultWidgetThemeSupport.field_e);
        ArchiveIndex.field_n.normalizeCanvas();
        HighscorePlayerEntry.field_e = ValidationStatusIcon.loadNamedIndexedSprite("orbcoin", 8221, "basic", DefaultWidgetThemeSupport.field_e);
        HighscorePlayerEntry.field_e.normalizeCanvas();
        ContactRosterAndTextSupport.field_c = ChessScreenAndThemeSupport.loadIndexedSpriteFramesByName(1, "", "achievements_large", ChessBoardAndInterfaceAssets.field_d);
        for (var2 = ContactRosterAndTextSupport.field_c.length - 1; 0 <= var2; var2--) {
          ContactRosterAndTextSupport.field_c[var2].normalizeCanvas();
        }
        LogoMeshData.field_r = WidgetAppearance.loadTrimmedNineSliceFramesByName(27176, "frame", "", ChessBoardAndInterfaceAssets.field_d);
        if (param0 != 16231) {
          field_C = (String) null;
        }
        TextDecodingAndLobbyAssets.field_b = WidgetAppearance.loadTrimmedNineSliceFramesByName(27176, "button_frame", "", ChessBoardAndInterfaceAssets.field_d);
    }

    private final void generatePieceSprites(boolean param0) {
        int var12 = 0;
        int var13 = 0;
        SoftwareModelMesh[] stackIn_5_0 = null;
        int[] var2;
        int[] var3;
        int[] var4;
        int var5;
        int var6;
        int[] var7;
        int var8_int;
        RgbSprite var8;
        int var9;
        SoftwareModelMesh[] var9_ref_dd__;
        int var10;
        int var11;
        int[] var11_ref_int__;
        int var14;
        int[] var15;
        int var8_intLifetime1;
        int var8_intLifetime2;
        int var9Lifetime1;
        int var10Lifetime1;
        int var10Lifetime2;
        int var11Lifetime1;
        int var11Lifetime2;
        var14 = field_G;
        var15 = new int[]{0, -95, -600, 65536, 0, 0, 0, 65536, 0, 0, 0, 65536};
        var2 = var15;
        var3 = new int[]{0, 0, 0, 65536, 0, 0, 0, 65536, 0, 0, 0, 65536};
        var4 = new int[]{0, 0, 0, 0, 0, -65536, 0, 65536, 0, 65536, 0, 0};
        var5 = (int)(Math.sin(0.39269908169872414) * 65536.0);
        var6 = (int)(Math.cos(0.39269908169872414) * 65536.0);
        var7 = new int[]{0, 0, 0, var6, 0, var5, 0, 65536, 0, -var5, 0, var6};
        MouseInputHandler.field_d[0][0] = new RgbSprite(0, 0);
        MouseInputHandler.field_d[1][0] = new RgbSprite(0, 0);
        LoginMethodsAndMeshSupport.field_b[0][0] = new RgbSprite(0, 0);
        LoginMethodsAndMeshSupport.field_b[1][0] = new RgbSprite(0, 0);
        TextLayout.field_d[0][0] = new RgbSprite(0, 0);
        TextLayout.field_d[1][0] = new RgbSprite(0, 0);
        QuickChatPhraseCache.field_d[0][0] = new RgbSprite(0, 0);
        QuickChatPhraseCache.field_d[1][0] = new RgbSprite(0, 0);
        for (var8_int = 0; var8_int <= 1; var8_int++) {
          if (var8_int != 0) {
            stackIn_5_0 = RichTextWidget.field_N;
          } else {
            stackIn_5_0 = DualLinkDeque.field_f;
          }
          var9_ref_dd__ = stackIn_5_0;
          for (var10 = 1; 7 > var10; var10++) {
            TextLayout.field_d[var8_int][var10] = new RgbSprite(180, 180);
            TextLayout.field_d[var8_int][var10].bindAsRenderTarget();
            TriangleRasterizer.useRasterClip();
            if (var10 == 2) {
              var11_ref_int__ = var4;
            } else {
              if (var10 != 4) {
                var11_ref_int__ = var3;
              } else {
                var11_ref_int__ = var7;
              }
            }
            var9_ref_dd__[var10].projectAndDrawWithTransforms(var15, var11_ref_int__);
            MouseInputHandler.field_d[var8_int][var10] = WidgetThemeAndTooltipStyle.field_r[-var10 + 6 + 6 * var8_int];
          }
        }
        QuickChatPhraseDefinition.field_t = TextLayout.field_d[1][1].copy();
        EncodedNameLoginCredentials.field_j.setAsRasterTarget(48);
        TriangleRasterizer.useRasterClip();
        TriangleRasterizer.setProjectionCenter(370, PasswordLoginCredentials.getBoardVerticalOffset((byte) -63) + 240);
        for (var8_intLifetime1 = 0; 2 > var8_intLifetime1; var8_intLifetime1++) {
          QuickChatPhraseDefinition.field_t.addOutline(1);
        }
        for (var8_intLifetime2 = 0; var8_intLifetime2 <= 1; var8_intLifetime2++) {
          var9 = (var8_intLifetime2 != 0) ? 1 : 16777215;
          for (var10Lifetime1 = 1; var10Lifetime1 < 7; var10Lifetime1++) {
            for (var11 = 0; var11 < 2; var11++) {
              MouseInputHandler.field_d[var8_intLifetime2][var10Lifetime1].addOutline(var9);
            }
            LoginMethodsAndMeshSupport.field_b[var8_intLifetime2][var10Lifetime1] = new RgbSprite(45, 45);
            LoginMethodsAndMeshSupport.field_b[var8_intLifetime2][var10Lifetime1].bindAsRenderTarget();
            MouseInputHandler.field_d[var8_intLifetime2][var10Lifetime1].drawTransformedSpriteAt(23, 1024, 23, 0, (byte) 94);
            LoginMethodsAndMeshSupport.field_b[var8_intLifetime2][var10Lifetime1].addOutline(var9);
            for (var11Lifetime2 = 0; var11Lifetime2 < 2; var11Lifetime2++) {
              TextLayout.field_d[var8_intLifetime2][var10Lifetime1].addOutline(var9);
            }
            QuickChatPhraseCache.field_d[var8_intLifetime2][var10Lifetime1] = new RgbSprite(45, 45);
            QuickChatPhraseCache.field_d[var8_intLifetime2][var10Lifetime1].bindAsRenderTarget();
            TextLayout.field_d[var8_intLifetime2][var10Lifetime1].drawTransformedSpriteAt(23, 1024, 23, 0, (byte) 101);
            QuickChatPhraseCache.field_d[var8_intLifetime2][var10Lifetime1].addOutline(var9);
          }
        }
        var10Lifetime2 = 0;
        if (!param0) {
          return;
        }
        while (var10Lifetime2 < 2) {
          for (var11Lifetime1 = 0; var11Lifetime1 < 2; var11Lifetime1++) {
            if (0 == var10Lifetime2 &&
              var11Lifetime1 == 0) {
              var9Lifetime1 = 3100495;
            } else if (var10Lifetime2 == 0 &&
              var11Lifetime1 == 1) {
              var9Lifetime1 = 16444375;
            } else if (var10Lifetime2 == 1 &&
              var11Lifetime1 == 0) {
              var9Lifetime1 = 4525064;
            } else {
              var9Lifetime1 = 14101529;
            }
            for (var12 = 0; var12 < 2; var12++) {
              for (var13 = 0; 7 > var13; var13++) {
                var8 = new RgbSprite(45, 45);
                var8.bindAsRenderTarget();
                SoftwareRasterizer.fillRectangle(0, 0, 45, 45, var9Lifetime1);
                MouseInputHandler.field_d[var12][var13].drawQuarterSizeAveraged(0, 0);
                AudioAndLogoMaterialSupport.field_c[var10Lifetime2][var11Lifetime1][var12][var13] = var8;
              }
            }
          }
          var10Lifetime2++;
        }
        QuickChatPhraseDefinition.field_t.trimTransparentBorders();
        QuickChatPhraseDefinition.field_t.field_r = 0;
        QuickChatPhraseDefinition.field_t.field_s = 0;
        EncodedNameLoginCredentials.field_j.setAsRasterTarget(48);
        WidgetThemeAndTooltipStyle.field_r = null;
    }

    private final void dispatchMatchAndMenuKeys(byte param0) {
        int var2;
        int var3;
        int var4;
        int stackIn_10_0 = 0;
        int stackIn_14_0;
        int stackIn_14_1;
        int stackIn_14_2;
        int stackIn_14_3;
        int stackIn_14_4;
        int stackIn_14_5;
        int stackIn_14_6;
        int stackIn_14_7;
        boolean stackIn_15_8 = false;
        int stackIn_18_9;
        boolean stackIn_18_10;
        boolean stackIn_20_11;
        var4 = field_G;
        if (param0 != 106) {
          return;
        }
        if (IntrusiveDeque.field_f != 2 &&
          11 != IntrusiveDeque.field_f) {
          var2 = 1;
          if (null != LobbyScrollbar.field_Rb) {
            stackIn_10_0 = (DelegatingCanvas.hasAtLeastTwoTablePlayers(-1, LobbyScrollbar.field_Rb.field_Xb)) ? 1 : 0;
          } else {
            stackIn_10_0 = 0;
          }
          var3 = stackIn_10_0;
          if (AccountAndLobbyOverlaySupport.isLobbyOverlayActive((byte) 104)) {
            stackIn_14_0 = -105;
            stackIn_14_1 = 15;
            stackIn_14_2 = 14;
            stackIn_14_3 = 11;
            stackIn_14_4 = var2;
            stackIn_14_5 = ReflectionCheckRequest.field_p;
            stackIn_14_6 = 13;
            stackIn_14_7 = 0;
            stackIn_15_8 = !(ReflectionCheckRequest.field_n <= 50);
            stackIn_18_9 = var3;
            stackIn_18_10 = true;
            stackIn_20_11 = (ArchiveSourceManager.field_i) || (DefaultTextWidgetRenderer.field_h);
            ArrayWidgetContainer.updateLobbyFrame(stackIn_14_0, stackIn_14_1, stackIn_14_2, stackIn_14_3, stackIn_14_4 != 0, stackIn_14_5, stackIn_14_6, stackIn_14_7, stackIn_15_8, stackIn_18_9 != 0, stackIn_18_10, stackIn_20_11);
          }
          while (MusicPatch.pollInputKeyEvent(18954)) {
            if (SocketConnector.field_f) {
              LobbyTextIconWidget.handleActiveLobbyInput(12, 13, param0 + 17, 15);
            }
            if (DefaultTextWidgetRenderer.field_h &&
              LobbyScrollbar.field_Lb.processMatchShortcutKey(89)) {
              continue;
            }
            if (ArchiveSourceManager.field_i &&
              MatchingFieldValidator.field_p.processMatchShortcutKey(-110)) {
              continue;
            }
            ClientContextException.field_e[IntrusiveDeque.field_f].processMenuKeyboardInput((byte) 113);
          }
        }
        ClientContextException.field_e[IntrusiveDeque.field_f].updateScreenMenuInput((byte) -115);
    }

    private final void loadPieceModelVariant(int param0, String param1, String param2, boolean param3, int param4, int param5) {
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        short[] var7 = null;
        RuntimeException var7_ref = null;
        byte[] var8 = null;
        int var10 = 0;
        short[] var11 = null;
        short[] var12 = null;
        short[] var13 = null;
        var10 = field_G;
        try {
          DelayedGamePacket.field_l[param4] = MeshData.load(ChatVisibilityAndAccountResultState.field_b, param1, param2);
          DelayedGamePacket.field_l[param4].scaleVertices(param5, param5, param5, param0);
          CachedArchiveSource.field_w[param4] = new MeshData(new MeshData[]{DelayedGamePacket.field_l[param4]}, 1);
          if (!param3) {
            return;
          }
          var13 = CachedArchiveSource.field_w[param4].field_j;
          var12 = var13;
          var11 = var12;
          var7 = var11;
          var8 = new byte[var13.length];
          for (var9 = CachedArchiveSource.field_w[param4].field_j.length - 1; var9 >= 0; var9--) {
            var11[var9] = (short)0;
            var8[var9] = (byte)-36;
          }
          CachedArchiveSource.field_w[param4].field_D = var8;
          CachedArchiveSource.field_w[param4].transformVertices(this.field_H);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_10_0 = var7_ref;
          stackIn_10_1 = new StringBuilder().append("Chess.U(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void initializeGame(int param0) {
        this.initializeFramework(14, 12, 0, 11, 14, false, -4, 10);
        ChessScreenController.field_f = LoginCredentialType.field_b;
        TriangleRasterizer.field_m = false;
        MidiPcmStream var4 = new MidiPcmStream();
        var4.setChannelProgram(128, 16383, 9);
        MidiPcmStream var3 = new MidiPcmStream();
        var3.setChannelProgram(128, 16383, 9);
        LobbyTabbedPanel.initializeClientAudioOutputs(var3, 22050, var4, MatchingFieldValidator.field_l, (java.awt.Component) ((Object) DirectByteStorage.field_h), true, (byte) -71);
        QuickChatCategoryCache.field_h = 255;
        AccountPayloadAndStartupSupport.field_d = 1;
        NineSlicePanelSprites.field_f = 16777215;
        CacheEntry.field_w = 255;
        LabeledWidgetContainer.field_V = 1;
        SettingsTextAndOverlayState.field_b = 16777215;
        if (param0 != 2) {
          field_E = -100;
        }
        this.configureOptionalPacketHandlers(true, param0 + 10229, false, true, false, false, true);
        TypeZeroEncodedNameCredentials.field_r[62] = 1;
        TypeZeroEncodedNameCredentials.field_r[64] = 1;
        TypeZeroEncodedNameCredentials.field_r[61] = 5;
        TypeZeroEncodedNameCredentials.field_r[10] = -1;
        TypeZeroEncodedNameCredentials.field_r[66] = 1;
        TypeZeroEncodedNameCredentials.field_r[67] = 1;
        TypeZeroEncodedNameCredentials.field_r[65] = 1;
        TypeZeroEncodedNameCredentials.field_r[57] = -2;
        TypeZeroEncodedNameCredentials.field_r[63] = 1;
        TypeZeroEncodedNameCredentials.field_r[9] = -1;
        TypeZeroEncodedNameCredentials.field_r[60] = 7;
        TypeZeroEncodedNameCredentials.field_r[58] = -2;
    }

    private final void updateScreensAndMatchInput(boolean param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        String[] var9;
        int var3Lifetime1;
        var8 = field_G;
        if (LoginBootstrapSupport.field_e != LoginBootstrapSupport.field_f) {
          if (LoginBootstrapSupport.field_e != FramedTextWidgetRenderer.field_h) {
            if (LoginBootstrapSupport.field_e == DiskCacheWorker.field_d) {
              if (PcmOutputWorker.isSignedOutLobbyMode(-3)) {
                IntrusiveDeque.field_f = NetworkArchiveRequest.field_z;
              } else {
                ModelResourceBase.field_d = KeyboardInputHandler.requestAccountFlags(-127, 4);
                if (VertexNormalAccumulator.field_e != null) {
                  RegistrationAgreementPane.queueHighscoreSubmission(VertexNormalAccumulator.field_e, -102, 3);
                }
                ResourceArchive.dismissMessageDialog(5);
                AsyncUrlDownload.field_h = FullscreenStatusDialog.field_bb;
                if (FullscreenFocusCanvas.field_d) {
                  SpriteGeometry.configureDefaultAccountOverlayTheme(false, 15);
                }
                if (Bzip2State.field_l) {
                  ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, false, 28333, -4);
                }
                if (CachedArchiveSource.isLobbyScreenIndex(AsyncUrlDownload.field_h, true)) {
                  ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
                }
              }
              var3 = IntrusiveDeque.field_f;
              ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, false, 28333, var3);
              LoginBootstrapSupport.field_e = GzipInflater.field_d;
              MultiMarkerSliderWidget.field_T = 31;
            } else {
              DropTargetWidgetContainer.field_S = DropTargetWidgetContainer.field_S - 1;
              if (DropTargetWidgetContainer.field_S == 0) {
                LoginBootstrapSupport.field_e = LoginBootstrapSupport.field_f;
              }
            }
          } else {
            DropTargetWidgetContainer.field_S = DropTargetWidgetContainer.field_S + 1;
            if (DropTargetWidgetContainer.field_S == 16) {
              if (ClientDisplaySupport.isNoticeDisplayActive(true)) {
                AccountNameAvailabilityValidator.returnToDefaultLoginScreen(-3750);
              } else {
                ConfirmedEmailAvailabilityValidator.returnToLoginScreen(12082);
              }
              LoginBootstrapSupport.field_e = DiskCacheWorker.field_d;
            }
          }
        } else {
          var3 = 0;
          var4 = 0;
          if (!param0) {
            if (IntrusiveDeque.field_f != AsyncUrlDownload.field_h) {
              MultiMarkerSliderWidget.field_T = MultiMarkerSliderWidget.field_T + 1;
              if (MultiMarkerSliderWidget.field_T == 32) {
                ChessScreenTransitionSupport.applyPendingScreenTransition(-31645);
              }
            } else {
              if (IntrusiveDeque.field_f == -1) {
                if (!MatchPointerControl.field_j) {
                  MatchingFieldValidator.field_p.advanceMatchTick((byte) -39, true);
                  while (MusicPatch.pollInputKeyEvent(18954)) {
                    if (MatchingFieldValidator.field_p.processMatchShortcutKey(-111)) {
                      continue;
                    }
                  }
                } else {
                  var4 = 1;
                  var3 = 1;
                }
                if (-1 != IntrusiveDeque.field_f &&
                  CachedArchiveSource.isLobbyScreenIndex(IntrusiveDeque.field_f, true)) {
                  ClientContextException.field_e[IntrusiveDeque.field_f].updateScreenMenuInput((byte) -110);
                }
              } else {
                if (IntrusiveDeque.field_f != -2) {
                  if (CachedArchiveSource.isLobbyScreenIndex(IntrusiveDeque.field_f, true)) {
                    if (!MatchPointerControl.field_j) {
                      ClientContextException.field_e[IntrusiveDeque.field_f].updateScreenMenuInput((byte) -125);
                    } else {
                      this.dispatchMatchAndMenuKeys((byte) 106);
                    }
                  }
                } else {
                  var3 = 1;
                }
              }
              if (IntrusiveDeque.field_f == 3) {
                var3 = 1;
                var4 = 1;
              }
            }
          }
          if (MatchPointerControl.field_j &&
            !LobbyPlayerRow.field_bc &&
            !ContextMenuOverlayState.field_a) {
            MusicPatchPcmStream.updatePendingLobbyActions((byte) -78, var3 != 0);
            if (DefaultTextWidgetRenderer.field_h) {
              LobbyScrollbar.field_Lb.advanceMatchTick((byte) -37, var4 != 0);
            }
            if (ArchiveSourceManager.field_i) {
              MatchingFieldValidator.field_p.advanceMatchTick((byte) -65, var4 != 0);
            }
            while (MusicPatch.pollInputKeyEvent(18954)) {
              if (SocketConnector.field_f) {
                LobbyTextIconWidget.handleActiveLobbyInput(12, 13, 94, 15);
              }
              if (DefaultTextWidgetRenderer.field_h) {
                LobbyScrollbar.field_Lb.processMatchShortcutKey(26);
              }
              if (!ArchiveSourceManager.field_i) {
                continue;
              }
              MatchingFieldValidator.field_p.processMatchShortcutKey(57);
            }
          }
          if (!MatchPointerControl.field_j) {
            LobbyTabLayout.advanceLobbyTabAnimations((byte) 29);
          }
          if (SocketConnector.field_f) {
            if (ChessScreenController.field_f >= LoginCredentialType.field_b) {
              var5 = LoginCredentialType.field_b * LoginCredentialType.field_b;
              var6 = var5 - ChessScreenController.field_f * ChessScreenController.field_f;
              var7 = var6 * 120 / var5 + StandardContentDialog.field_tb;
              NumericDateInputWidget.setChatPanelAnchor(var7, 65);
            } else {
              ChessScreenController.field_f = ChessScreenController.field_f + 1;
              TriangleRasterizer.setProjectionCenter(370, 240 + PasswordLoginCredentials.getBoardVerticalOffset((byte) -63));
              ChatAndSpriteState.field_e = true;
              NameSuggestionsPanel.field_Q = true;
              var5 = LoginCredentialType.field_b * LoginCredentialType.field_b;
              var6 = var5 - ChessScreenController.field_f * ChessScreenController.field_f;
              var7 = var6 * 120 / var5 + StandardContentDialog.field_tb;
              NumericDateInputWidget.setChatPanelAnchor(var7, 65);
            }
          } else {
            if (ChessScreenController.field_f > 0) {
              ChessScreenController.field_f = ChessScreenController.field_f - 1;
              TriangleRasterizer.setProjectionCenter(370, PasswordLoginCredentials.getBoardVerticalOffset((byte) -63) + 240);
              NameSuggestionsPanel.field_Q = true;
              ChatAndSpriteState.field_e = true;
            }
            var5 = LoginCredentialType.field_b * LoginCredentialType.field_b;
            var6 = var5 - ChessScreenController.field_f * ChessScreenController.field_f;
            var7 = var6 * 120 / var5 + StandardContentDialog.field_tb;
            NumericDateInputWidget.setChatPanelAnchor(var7, 65);
          }
        }
        if (-3 == AsyncUrlDownload.field_h) {
          VertexNormalAccumulator.field_e = null;
          var9 = new String[]{AccountRequestText.field_b, ChessBoardAndInterfaceAssets.field_c};
          MatchingFieldValidator.field_p = new ChessMatchSession(false, 0, var9, 0, 0, false);
          AsyncUrlDownload.field_h = -1;
          DequeWidgetContainer.field_D = true;
        }
        if (-4 == AsyncUrlDownload.field_h) {
          EditableTextField.field_U.writeCipheredByte(9, -87);
          LobbyPlayerRow.field_bc = true;
          AsyncUrlDownload.field_h = IntrusiveDeque.field_f;
        }
        var3Lifetime1 = 107 / ((param1 + 51) / 45);
        if (AsyncUrlDownload.field_h == -5) {
          if (null != LobbyScrollbar.field_Rb) {
            ConfirmedEmailAvailabilityValidator.writeCancelTableAction(11, LobbyScrollbar.field_Rb.getLobbyTableId((byte) -121), 28113);
          }
          ContextMenuOverlayState.field_a = true;
          AsyncUrlDownload.field_h = IntrusiveDeque.field_f;
        }
    }

    public final void init() {
        this.startWithDefaultSize(16742, 15, "Chess");
    }

    private final void loadMatchArtwork(int param0) {
        RgbSprite var2;
        int var3;
        int var4;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        var4 = field_G;
        StatefulWidgetRenderer.setStartupLoadingStatus(-20, ChessBoardAndInterfaceAssets.field_e, 95.0f);
        this.renderFrame(true);
        ProgressMessageDialog.field_Bb = this.doubleSpriteSize(2, NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(ChessBoardAndInterfaceAssets.field_d, 1, "win_black", ""));
        LobbyOverlayState.field_b = this.doubleSpriteSize(2, NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(ChessBoardAndInterfaceAssets.field_d, 1, "win_white", ""));
        GameAppletShell.field_e = this.doubleSpriteSize(2, NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(ChessBoardAndInterfaceAssets.field_d, 1, "win_none", ""));
        this.setSpriteBlueChannelLowBit(false, ProgressMessageDialog.field_Bb);
        this.setSpriteBlueChannelLowBit(false, LobbyOverlayState.field_b);
        this.setSpriteBlueChannelLowBit(false, GameAppletShell.field_e);
        var3 = ChessScreenAndThemeSupport.field_g;
        if (var3 != 1) {
          var2 = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(ChessBoardAndInterfaceAssets.field_d, 1, "background_3d", "");
        } else {
          var2 = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(ChessBoardAndInterfaceAssets.field_d, 1, "background_3d_halloween", "");
        }
        EncodedNameLoginCredentials.field_f = new RgbSprite(var2.field_w * 2, var2.field_t * 2);
        EncodedNameLoginCredentials.field_f.bindAsRenderTarget();
        var2.drawScaled(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c);
        SoftwareRasterizer.blurRectangle(2, 2, 0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c);
        EncodedNameLoginCredentials.field_j.setAsRasterTarget(48);
        var3Lifetime1 = ChessScreenAndThemeSupport.field_g;
        if (var3Lifetime1 != 1) {
          SocketArchiveNetworkClient.field_B = ValidationStatusIcon.loadNamedIndexedSprite("scenery_2d_grass", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        } else {
          SocketArchiveNetworkClient.field_B = ValidationStatusIcon.loadNamedIndexedSprite("scenery_2d_mud", 8221, "halloween_chess_background", ChessBoardAndInterfaceAssets.field_d);
        }
        if (param0 > -120) {
          return;
        }
        ContentTransitionDialog.field_bb = ChessScreenAndThemeSupport.loadIndexedSpriteFramesByName(1, "", "slider_ends", ChessBoardAndInterfaceAssets.field_d);
        ChatColorAndFrameSupport.field_c = ValidationStatusIcon.loadNamedIndexedSprite("slider_body", 8221, "", ChessBoardAndInterfaceAssets.field_d);
        var3Lifetime2 = ChessScreenAndThemeSupport.field_g;
        if (var3Lifetime2 != 1) {
          WidgetThemeAndTooltipStyle.field_r = HighscorePlayerEntry.loadSpriteFramesByName(ChessBoardAndInterfaceAssets.field_d, "2d_icons", 2993, "");
        } else {
          WidgetThemeAndTooltipStyle.field_r = HighscorePlayerEntry.loadSpriteFramesByName(ChessBoardAndInterfaceAssets.field_d, "2d_icons_halloween", 2993, "halloween_chess_background");
        }
        for (var3Lifetime3 = 0; WidgetThemeAndTooltipStyle.field_r.length > var3Lifetime3; var3Lifetime3++) {
          WidgetThemeAndTooltipStyle.field_r[var3Lifetime3].normalizeCanvas();
        }
        LoginPanel.field_Q = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(ChessBoardAndInterfaceAssets.field_d, 1, "logo_for_lobby", "");
    }

    final void releaseGameResources(byte param0) {
        int var3 = field_G;
        Chess.clearStaticReferences(2137);
        AchievementNotification.clearAchievementNotificationGlobals(27706);
        IntrusiveDeque.clearStaticReferences(-31);
        LobbyFrameAndArchiveSupport.clearStaticReferences(false);
        QuickChatMenuSupport.clearStaticReferences(82);
        ContactRosterAndTextSupport.clearContactRosterResources(18854);
        SoftwareModelMesh.clearStaticReferences();
        TriangleRasterizer.clearStaticReferences();
        KeyboardInputHandler.clearKeyboardInputSupportReferences(0);
        ContextMenuOverlayState.clearStaticReferences(124);
        ChessTextAndInterfaceSupport.clearChessTextAndInterfaceReferences(5);
        LoginProgressAndTextSupport.clearLoginSupportText(0);
        AccountReplyFraming.clearAccountReplySupportText(-1699);
        NetworkGameClient.clearNetworkClientReferences(-113);
        ClientContextException.clearStaticReferences(122);
        GameAppletShell.clearAppletShellResources((byte) -53);
        AsyncUrlDownload.clearStaticReferences(true);
        MouseInputHandler.clearMouseInputSupportReferences(1);
        MouseWheelInput.clearStaticReferences((byte) 30);
        SoftwareRasterizer.clearStaticReferences();
        ResourceArchive.clearStaticReferences((byte) 73);
        BitmapFont.clearStaticReferences();
        ChessMenuAndNotationSupport.clearStaticReferences((byte) -8);
        PacketBuffer.clearStaticReferences((byte) -128);
        ClientClockAndDisplaySupport.clearStaticReferences((byte) -109);
        NoticeStyleAndSpriteSupport.clearNoticeAndSpriteReferences(true);
        ClientLoadingAndRosterSupport.clearStaticReferences(91);
        LobbyInterfaceSupport.clearLobbyInterfaceReferences(-16987);
        AccountOverlayLayout.resetStaticState(-2);
        ArchiveErrorAndLobbyText.clearStaticReferences(3411);
        PlayerReportPacketSupport.clearStaticReferences((byte) -85);
        QuickChatParameterAndSpriteSupport.clearStaticReferences(-69);
        ChatColorAndFrameSupport.clearStaticReferences((byte) -46);
        LobbyChatMessage.clearStaticReferences(0);
        ChatAndSpriteState.clearStaticReferences((byte) -14);
        NamedSpriteAndAccountUiSupport.clearSpriteAndAccountUiResources(-26815);
        LobbyRosterAndInterfaceSupport.clearLobbyRosterAndInterfaceReferences((byte) -102);
        FrameTimer.clearFrameTimerSupportReferences(6);
        AwtRasterBuffer.clearStaticReferences(-97);
        ArchiveLoadingProgress.clearArchiveLoadingSupportReferences(104);
        FullscreenFocusCanvas.clearFullscreenCanvasResources(-9);
        ViewportSizingController.clearViewportStaticReferences(0);
        SoundCache.clearStaticReferences((byte) 106);
        ChessScreenController.clearStaticReferences(0);
        ChessMatchSession.clearMatchStaticReferences((byte) 123);
        LobbyActionAndArchiveSupport.clearStaticReferences(-16534);
        RoundedTextButton.clearStaticReferences(-29115);
        ArchiveNetworkClient.clearStaticReferences((byte) -108);
        ArchiveSourceManager.clearStaticReferences(64655);
        BufferedRandomAccessFile.resetStaticState((byte) -9);
        BufferedSocket.clearStaticReferences(false);
        IntrusiveNode.clearIntrusiveNodeSupportReferences((byte) -91);
        ActiveMusicStream.clearActiveMusicStreamSupportReferences(-2);
        AudioOutput.clearStaticReferences();
        MidiPcmStream.clearStaticReferences(-1);
        QuickChatAndLobbyAssets.clearStaticReferences((byte) 47);
        LobbyMenuAndLeaderboardState.clearStaticReferences(-107);
        SettingsTextAndOverlayState.clearStaticReferences((byte) -113);
        LobbyActionPackets.clearStaticReferences(6);
        LobbyCheckbox.clearStaticReferences(false);
        LobbyScrollbar.clearDeclaredStaticReferences(0);
        LobbyWidgetNode.releaseDeclaredStaticReferences((byte) -55);
        LobbyWidget.clearStaticReferences(-128);
        LobbyContextMenu.clearDeclaredStaticReferences(5);
        ScrollableLobbyPane.clearStaticReferences((byte) 3);
        LobbyContextMenuController.clearStaticReferences((byte) -75);
        ScrollableLobbyPanel.clearSharedLobbyPanelReferences((byte) -33);
        ReportPlayerPanel.clearDeclaredStaticReferences(0);
        LobbyPlayerRow.clearDeclaredStaticReferences(92);
        IntrusiveNodeHashTable.clearStaticReferences((byte) -66);
        MusicPatchNode.clearMusicNodeAndMenuReferences(27265);
        MidiFileReader.clearStaticReferences();
        MusicPatchPcmStream.clearMusicStreamSupportReferences((byte) 124);
        AccountAndArchiveBootstrapSupport.clearAccountBootstrapResources(-119);
        MenuSelectionInput.clearStaticReferences(false);
        NineSlicePanelSprites.clearPanelSpriteAndTextReferences(-485);
        AccountSessionState.clearStaticReferences(-39);
        ConnectionStageAndAccountUiSupport.clearStaticReferences((byte) -99);
        FullscreenAndMenuSupport.clearStaticReferences((byte) 23);
        MusicVolumeAndChatState.clearStaticReferences((byte) -109);
        LobbyTableRow.clearDeclaredStaticReferences(0);
        SecondaryNodeHashTable.clearStaticReferences(12000);
        ChatContextAndLeaderboardSupport.clearStaticReferences(true);
        ArchiveIndex.clearArchiveIndexSupportReferences(87);
        GzipInflater.clearStaticReferences(-6145);
        ArchiveProvider.clearStaticReferences(1007);
        FixedPointAndSpriteSupport.clearStaticReferences(32286);
        LobbyAndLogoSupport.resetStaticState(-1962602524);
        ModalDialogHost.clearDeclaredStaticReferences(-9);
        AccountCreationResultPanel.discardDeclaredStaticReferences((byte) -106);
        ProgressDialog.releaseDeclaredStaticReferences(30);
        ProgressMessageDialog.releaseDeclaredStaticReferences((byte) 5);
        AccountRegistrationPanel.clearDeclaredStaticReferences(106);
        GuestPlayConfirmationForm.clearDeclaredStaticReferences(82);
        LoginPanel.clearDeclaredStaticReferences(35);
        DisplayNameSelectionPanel.resetStaticState((byte) -93);
        AccountRequestText.clearAccountRequestSupportText(125);
        WidgetThemeAndTooltipStyle.clearStaticReferences((byte) 93);
        LoginBootstrapSupport.clearStaticReferences(-123);
        ChatAndFontSupport.clearChatAndFontResources(1);
        TextDecodingAndLobbyAssets.clearTextAndLobbyResources(-1);
        LobbyTextIconWidget.clearStaticReferences((byte) -105);
        LobbyTabLayout.clearStaticReferences(23111);
        ChessBoardAndInterfaceAssets.clearStaticReferences(120);
        LoginMethodsAndMeshSupport.clearLoginContainerAndMenuSprites(false);
        HuffmanCodec.clearStaticReferences((byte) -65);
        HorizontalSpriteSlider.resetStaticState(69);
        ChessReplayButton.resetStaticState(1570);
        ChessBoardRenderer.clearStaticReferences(2);
        BitPacketBuffer.clearStaticReferences(8);
        LobbyAssetsAndRequests.clearLobbyAssetReferences(-26862);
        IndexedSpriteState.clearStaticReferences((byte) -2);
        SpriteGeometry.clearStaticReferences((byte) 1);
        DualLinkNode.clearDeclaredStaticReferences((byte) -26);
        PolygonScanlineRasterizer.clearStaticReferences();
        SpriteDecodeAndDisplaySupport.clearStaticReferences(-17436);
        ModelResourceBase.clearStaticReferences(540);
        VertexNormalAccumulator.clearStaticReferences(-1);
        ClientDisplaySupport.clearStaticReferences(-124);
        ChessMatchState.clearStaticReferences(-123);
        MatchPointerControl.clearStaticReferences((byte) -100);
        ChatVisibilityAndAccountResultState.clearStaticReferences(85);
        ClientOverlayAndReplySupport.clearStaticReferences(7);
        AccountResultAndMouseInputState.clearStaticReferences(-112);
        FrameAndChatAssets.clearStaticReferences((byte) 122);
        LoginCredentials.clearDeclaredStaticReferences((byte) 123);
        IsaacCipher.clearStaticReferences((byte) -105);
        PasswordValidationSupport.clearStaticReferences((byte) 67);
        LobbyNoticeAndLoadingText.clearStaticReferences((byte) -30);
        BirthDateChatEnableForm.clearDeclaredStaticReferences(10000536);
        ChessBoardState.clearBoardStaticReferences(-1);
        AudioVolumeAndLobbyText.clearLobbyAudioSupportText(10);
        StartupArchiveAndPanelStyle.clearStaticReferences((byte) 60);
        DefaultWidgetThemeSupport.clearStaticReferences((byte) 76);
        int var2 = 98 % ((-27 - param0) / 55);
        QuickChatHelpOverlay.clearDeclaredStaticReferences(-13077);
        ReflectionCheckRequest.clearStaticReferences(true);
        BoundedRandomAccessFile.clearStaticReferences(-1);
        ClientErrorAndIgnoreListSupport.clearStaticReferences(true);
        AccountAndContactSupport.clearStaticReferences((byte) 121);
        LobbyAndAccountResources.clearStaticReferences((byte) 71);
        ChessPieceAndFontSupport.clearStaticReferences(-49);
        SocketArchiveNetworkClient.clearStaticReferences(false);
        DualLinkDeque.clearStaticReferences(-82);
        NetworkArchiveRequest.resetStaticState((byte) 109);
        SectorCacheStore.clearStaticReferences((byte) 84);
        DiskArchiveRequest.clearDeclaredStaticReferences(-7588);
        CachedArchiveSource.clearArchiveAndMenuSupportReferences(16);
        LobbyOverlayState.clearStaticReferences((byte) -93);
        ArchiveRequest.clearStaticReferences(-115);
        LobbyActionAndBoardResources.clearStaticReferences((byte) 59);
        FullscreenStatusDialog.clearFullscreenAndArchiveReferences(0);
        DefaultTextWidgetRenderer.clearStaticReferences(true);
        VorbisSample.clearStaticReferences();
        LobbyContactSupport.clearContactSupportResources((byte) 119);
        LogoMaterialRecord.resetStaticState(-86);
        LogoMeshData.resetStaticState(3);
        AccountUiAndPackedDataSupport.clearStaticReferences(-18067);
        AccountAndLobbyOverlaySupport.clearAccountAndLobbyOverlayResources(0);
        ChatTextAndNavigationSupport.clearStaticReferences((byte) 124);
        AccountAndClientServiceSupport.clearStaticReferences(69);
        DelegatingCanvas.clearStaticReferences(-20905);
        ChessScreenAndThemeSupport.clearStaticReferences((byte) -6);
        IntHashTable.clearStaticReferences(-99);
        ByteStorage.clearStaticReferences(-24420);
        Bzip2Decompressor.clearStaticReferences();
        Bzip2State.clearStaticReferences(256);
        ByteArrayPoolSupport.clearStaticReferences((byte) 109);
        LobbyOutputAndQuickChatSupport.clearLobbyOutputAndChatResources(102);
        CheckboxWidgetRenderer.clearStaticReferences(84);
        StatefulWidgetRenderer.clearStaticReferences(-10406);
        FramedTextWidgetRenderer.clearStaticReferences((byte) -122);
        MarkerSliderRenderer.clearStaticReferences(true);
        TextLayout.clearDeclaredStaticReferences((byte) 80);
        UiWidget.clearStaticReferences(0);
        InteractiveWidget.clearDeclaredStaticReferences(-1);
        SingleChildWidgetContainer.clearWidgetContainerSupportReferences((byte) 127);
        ResizableModalDialog.clearDeclaredStaticReferences((byte) -24);
        ModalDialog.clearDeclaredStaticReferences(888706465);
        DequeWidgetContainer.clearStaticReferences((byte) -96);
        IntrusiveDequeIterator.clearStaticReferences(124);
        ChessBoardAndScoreSupport.clearStaticReferences(false);
        VorbisFloor.clearStaticReferences();
        LobbySelectionState.clearStaticReferences(-12374);
        LobbyChatMenuState.clearLobbyMenuAndChatReferences((byte) -46);
        QuickChatCacheSupport.clearQuickChatSupportReferences(0);
        ClientAudioAndRenderSupport.clearStaticReferences(9);
        QuickChatMenu.clearStaticReferences((byte) -54);
        QuickChatCategoryCache.clearStaticReferences((byte) 115);
        QuickChatPhraseCache.clearStaticReferences(7);
        QuickChatCategoryDefinition.clearStaticReferences((byte) -84);
        QuickChatPhraseDefinition.clearPhraseSupportReferences((byte) -114);
        WeightedLruCache.clearStaticReferences((byte) -117);
        SocketConnector.clearStaticReferences(false);
        ProxyAuthenticationRequiredException.clearValidationAndQuickChatReferences(17);
        NanoFrameTimer.clearStaticReferences(64);
        ImageProducerRasterBuffer.clearDeclaredStaticReferences(23);
        ChessScreenTransitionSupport.clearStaticReferences((byte) -120);
        DisplayMode.resetStaticState((byte) 76);
        SynthesizerVoice.clearStaticReferences();
        MidiNoteMask.resetStaticState(5239);
        AudioAndLogoMaterialSupport.clearStaticReferences(12);
        WhirlpoolHasher.clearStaticReferences(-6);
        PcmOutputWorker.clearStaticReferences((byte) 116);
        MusicPatch.clearMusicPatchSupportReferences((byte) -101);
        MusicPatchEnvelope.clearStaticReferences(7);
        LobbyTabbedPanel.clearDeclaredStaticReferences(-110);
        ContactNamePrompt.clearDeclaredStaticReferences(-4403);
        LobbySessionSupport.clearStaticReferences(-1);
        LabeledWidgetContainer.clearWidgetAndNoticeResources(false);
        ValidatedTextField.discardDeclaredStaticReferences(2491);
        EditableTextField.releaseDeclaredStaticReferences(-14);
        ContentTransitionDialog.releaseDeclaredStaticReferences(45);
        StripedProgressWidget.clearProgressAndDisplayResources(850101921);
        NameSuggestionsPanel.clearDeclaredStaticReferences(8);
        RichTextWidget.resetStaticState((byte) 67);
        ValidationStatusIcon.clearStaticReferences((byte) -61);
        ValidationStatusWidget.clearStaticReferences((byte) -44);
        ToggleCheckboxWidget.clearCheckboxAndClientReferences(true);
        TextFieldValidator.clearFieldValidatorSupportReferences(true);
        AccountPayloadAndStartupSupport.clearStaticReferences(0);
        RegistrationAgreementPane.clearDialogFrameStatics(false);
        WhirlpoolAndBrowserSupport.clearStaticReferences(false);
        MultiMarkerSliderWidget.clearStaticReferences((byte) -116);
        AccountAndMenuSupport.clearMenuAndChatCodecReferences(1);
        ChessSceneryCatalog.clearStaticReferences(-29306);
        BirthDateValidator.clearBirthDateSupportText(1);
        NumericDateInputWidget.clearDeclaredStaticReferences((byte) 48);
        ArrayWidgetContainer.clearLobbyContainerReferences(0);
        DateInputWidget.clearStaticReferences(false);
        RichTextLayout.clearStaticReferences((byte) 83);
        DirectByteStorage.clearLobbyAssetAndCanvasReferences((byte) -115);
        GrowableIntArray.clearStaticReferences((byte) -122);
        DraggableWidgetContainer.clearDeclaredStaticReferences(-15237);
        DropTargetWidgetContainer.clearLoginAndDialogReferences(5849);
        IterableNodeHashTable.clearStaticReferences(0);
        SecondaryNodeDeque.clearStaticReferences(7043);
        CacheEntry.clearStaticReferences(false);
        QuickChatParameterType.clearStaticReferences((byte) -76);
        StrongCacheEntry.clearStaticReferences((byte) 125);
        ProxySocketConnector.clearProxySocketSupportReferences(32768);
        SoundFilter.clearStaticReferences();
        LobbyMenuAndPiecePreviewResources.clearStaticReferences(-40);
        NodeHashTableIterator.clearStaticReferences((byte) -120);
        SecondaryNodeDequeIterator.clearStaticReferences(false);
        HighscoreQuery.clearStaticReferences((byte) 101);
        ChessMatchStatsSubmission.clearStaticReferences(21296);
        HighscorePlayerEntry.clearStaticReferences(1);
        LeaderboardQuery.clearStaticReferences((byte) 11);
        PendingLobbyRequest.clearStaticReferences((byte) 109);
        AccountActionButtonRenderer.clearStaticReferences(103);
        WidgetTextLinkRenderer.clearStaticReferences(-3);
        TextFieldFrameRenderer.clearTextFieldAndHighscoreResources(true);
        PasswordFieldRenderer.clearStaticReferences((byte) -42);
        AccountCheckboxRenderer.clearStaticReferences(false);
        AlphaWidgetContainer.clearAlphaContainerSupportText(1839839976);
        ContactListRow.clearDeclaredStaticReferences(103);
        PendingAccountFlagQuery.resetStaticState(true);
        ChessAchievementSubmission.clearStaticReferences((byte) -119);
        AccountNameCheck.clearStaticReferences(3);
        GameConnectionStage.clearGameConnectionStageReferences((byte) 77);
        DelayedGamePacket.clearStaticReferences(false);
        AccountRequestState.releaseStatics((byte) -31);
        AccountServiceResult.clearAccountResultText(0);
        DialogMessagePane.clearDialogMessageResources(99);
        SavedRasterState.clearRasterSupportReferences(1187598372);
        BrowserLoginMethod.clearStaticReferences(false);
        EncodedNameLoginCredentials.clearStaticReferences(0);
        TypeZeroEncodedNameCredentials.clearDeclaredStaticReferences(10);
        PasswordLoginCredentials.clearStaticReferences((byte) 98);
        ChessMoveRecord.clearStaticReferences((byte) 52);
        PendingProgressQuery.clearStaticReferences((byte) -117);
        PendingProgressSubmission.clearStaticReferences(5);
        FullscreenNoticeType.clearFullscreenNoticeReferences(255);
        ProgressReplyAndPointerSupport.clearStaticReferences((byte) -118);
        HighscoreAndSpriteSupport.clearStaticReferences((byte) -126);
        WidgetAppearance.clearStaticReferences(-125);
        TextLineMetrics.clearStaticReferences((byte) 126);
        AccountNameAvailabilityValidator.clearDeclaredStaticReferences(16);
        EmailFormatValidator.clearEmailValidatorSupportReferences(-19374);
        ConfirmedEmailAvailabilityValidator.clearStaticReferences(true);
        AgeValidator.clearStaticReferences((byte) 79);
        MatchingFieldValidator.clearAccountValidatorSupportReferences(0);
        StartupProgressSupport.clearStaticReferences(9604);
        TextHotspotBounds.clearStaticReferences(-7101);
        FieldValidationResult.clearStaticReferences((byte) -95);
        DebouncedFieldValidator.clearStaticReferences(350);
        EmailSyntaxResult.clearStaticReferences(-20127);
        this.field_H = null;
        this.field_w = null;
    }

    private final boolean advanceChessAssetLoading(int param0, boolean param1) {
        RgbSprite discarded$0 = null;
        int var3;
        int var4;
        RgbSprite var5;
        RgbSprite[][] var6;
        int var3Lifetime1;
        var4 = field_G;
        ArchiveRequest.initializeChessMenuLabels(param0 - 19759);
        if (null == BufferedRandomAccessFile.field_m) {
          if (null != GameConnectionStage.field_g) {
            StatefulWidgetRenderer.setStartupLoadingStatus(param0 ^ -19745, ClientContextException.field_a, 70.0f);
            this.renderFrame(true);
            this.loadInterfaceAndPieceSoundEffects(33);
            GameConnectionStage.field_g = null;
            SocketArchiveNetworkClient.resetFrameTiming(0);
            return false;
          }
          if (param0 != 19763) {
            var5 = (RgbSprite) null;
            discarded$0 = this.doubleSpriteSize(16, (RgbSprite) null);
          }
          if (null != QuickChatParameterAndSpriteSupport.field_g) {
            StatefulWidgetRenderer.setStartupLoadingStatus(param0 ^ -19745, ChessBoardRenderer.field_O, 75.0f);
            this.renderFrame(true);
            for (var3 = 0; 7 > var3; var3++) {
              StrongCacheEntry.field_y[var3] = MusicTrack.load(QuickChatParameterAndSpriteSupport.field_g, "", "chess" + (1 + var3));
              if (null != StrongCacheEntry.field_y[var3]) {
                SpriteGeometry.field_q.prepareTrackSamples(LeaderboardQuery.field_o, param0 ^ -19794, 0, StrongCacheEntry.field_y[var3], DisplayNameSelectionPanel.field_S);
              }
            }
            PasswordValidationSupport.field_b = MusicTrack.load(QuickChatParameterAndSpriteSupport.field_g, "", "fanfare");
            if (null != PasswordValidationSupport.field_b) {
              FramedTextWidgetRenderer.field_a.prepareTrackSamples(LeaderboardQuery.field_o, param0 - 19887, 0, PasswordValidationSupport.field_b, DisplayNameSelectionPanel.field_S);
            }
            SpriteGeometry.field_q.releasePatchSampleIds((byte) -61);
            FramedTextWidgetRenderer.field_a.releasePatchSampleIds((byte) -61);
            LoginCredentialType.selectRandomBackgroundTrack(86);
            DisplayNameSelectionPanel.field_S = null;
            QuickChatParameterAndSpriteSupport.field_g = null;
            LeaderboardQuery.field_o = null;
            SocketArchiveNetworkClient.resetFrameTiming(0);
            return false;
          }
          if (null == ChessBoardAndInterfaceAssets.field_d) {
            if (HorizontalSpriteSlider.field_q != null) {
              ContactNamePrompt.setChatHuffmanCodec((byte) -90, new HuffmanCodec(HorizontalSpriteSlider.field_q.getFileByName("", 30045, "huffman")));
              HorizontalSpriteSlider.field_q = null;
              SocketArchiveNetworkClient.resetFrameTiming(param0 ^ 19763);
              return false;
            }
            if (null != ChatVisibilityAndAccountResultState.field_b) {
              StatefulWidgetRenderer.setStartupLoadingStatus(-20, ChessTextAndInterfaceSupport.field_c, 97.0f);
              this.renderFrame(true);
              this.loadChessBoardAndPieceModels(-21);
              ChatVisibilityAndAccountResultState.field_b = null;
              SocketArchiveNetworkClient.resetFrameTiming(0);
              return false;
            }
            ResourceArchive.initializeChessWidgets(param0 - 19123);
            for (var3Lifetime1 = 0; var3Lifetime1 < 12; var3Lifetime1++) {
              ClientContextException.field_e[var3Lifetime1] = new ChessScreenController(var3Lifetime1);
            }
            AsyncUrlDownload.field_h = 0;
            IntrusiveDeque.field_f = 0;
            DateInputWidget.setTargetFrameRate(true, 50);
            if (PcmOutputWorker.isSignedOutLobbyMode(-3)) {
              return true;
            }
            ModelResourceBase.field_d = KeyboardInputHandler.requestAccountFlags(param0 - 19841, 4);
            return true;
          }
          if (this.field_F == 0) {
            this.loadFontsAndAchievementArtwork(16231);
            this.field_F = 1;
            return false;
          }
          if (this.field_F == 1) {
            this.loadReplayControls(param0 - 19818);
            this.field_F = 2;
            return false;
          }
          if (this.field_F == 2) {
            this.loadMenuArtwork((byte) 16);
            this.field_F = 3;
            return false;
          }
          if (this.field_F == 3) {
            this.loadMatchArtwork(-128);
            this.field_F = 4;
            return false;
          }
          if (this.field_F == 4) {
            ChessBoardAndInterfaceAssets.field_d = null;
          }
          var6 = (RgbSprite[][]) null;
          BoundedRandomAccessFile.configureLobbyResourceTables(MouseInputHandler.field_a, MouseWheelInput.field_f, -109, true, ByteStorage.field_b, new RgbSprite[][]{IsaacCipher.field_g}, ChatColorAndFrameSupport.field_g, DefaultWidgetThemeSupport.field_e, WidgetAppearance.field_h, 2, LobbyRosterAndInterfaceSupport.field_b, ChatColorAndFrameSupport.field_g, NumericDateInputWidget.field_S, 1, (RgbSprite[][]) null);
          ChessPieceAndFontSupport.field_h = LoginPanel.field_Q;
          GameConnectionStage.initializeChatHistory(200, 93);
          DefaultWidgetThemeSupport.field_e = null;
          SocketArchiveNetworkClient.resetFrameTiming(0);
          return false;
        }
        if (BufferedRandomAccessFile.field_m.ensureIndexLoaded((byte) 118) &&
          BufferedRandomAccessFile.field_m.tryLoadAllGroups((byte) -40)) {
          if (GameConnectionStage.field_g.ensureIndexLoaded((byte) 127) &&
            GameConnectionStage.field_g.tryLoadAllGroups((byte) -40)) {
            if (LeaderboardQuery.field_o.ensureIndexLoaded((byte) 126) &&
              LeaderboardQuery.field_o.tryLoadAllGroups((byte) -40)) {
              if (QuickChatParameterAndSpriteSupport.field_g.ensureIndexLoaded((byte) 121) &&
                QuickChatParameterAndSpriteSupport.field_g.tryLoadAllGroups((byte) -40)) {
                if (ChessBoardAndInterfaceAssets.field_d.ensureIndexLoaded((byte) 121) &&
                  ChessBoardAndInterfaceAssets.field_d.tryLoadAllGroups((byte) -40)) {
                  if (HorizontalSpriteSlider.field_q.ensureIndexLoaded((byte) 121) &&
                    HorizontalSpriteSlider.field_q.tryLoadAllGroups((byte) -40)) {
                    if (!ChatVisibilityAndAccountResultState.field_b.ensureIndexLoaded((byte) 122) ||
                      !ChatVisibilityAndAccountResultState.field_b.tryLoadAllGroups((byte) -40)) {
                      StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(ContactListRow.field_Qb, "", PendingLobbyRequest.field_j, ChatVisibilityAndAccountResultState.field_b, (byte) 36), 56.0f);
                    }
                    if (AccountSessionState.field_d.ensureIndexLoaded((byte) 127) &&
                      AccountSessionState.field_d.tryLoadAllGroups((byte) -40)) {
                      if (DefaultWidgetThemeSupport.field_e.ensureIndexLoaded((byte) 118) &&
                        DefaultWidgetThemeSupport.field_e.tryLoadGroupByName("basic", 100)) {
                        if (DefaultWidgetThemeSupport.field_e.ensureIndexLoaded((byte) 122) &&
                          DefaultWidgetThemeSupport.field_e.tryLoadGroupByName("roman12", param0 - 19663)) {
                          if (ByteStorage.field_b.ensureIndexLoaded((byte) 123) &&
                            ByteStorage.field_b.tryLoadGroupByName("roman12", param0 - 19663)) {
                            if (DefaultWidgetThemeSupport.field_e.ensureIndexLoaded((byte) 123) &&
                              DefaultWidgetThemeSupport.field_e.tryLoadGroupByName("kartika13", 100)) {
                              if (ByteStorage.field_b.ensureIndexLoaded((byte) 127) &&
                                ByteStorage.field_b.tryLoadGroupByName("kartika13", 100)) {
                                if (DefaultWidgetThemeSupport.field_e.ensureIndexLoaded((byte) 118) &&
                                  DefaultWidgetThemeSupport.field_e.tryLoadGroupByName("lobby", 100)) {
                                  if (ByteStorage.field_b.ensureIndexLoaded((byte) 118) &&
                                    ByteStorage.field_b.tryLoadGroupByName("lobby", 100)) {
                                    if (LobbyRosterAndInterfaceSupport.field_b.ensureIndexLoaded((byte) 123) &&
                                      LobbyRosterAndInterfaceSupport.field_b.tryLoadAllGroups((byte) -40)) {
                                      if (!param1) {
                                        return false;
                                      }
                                      QuickChatMenuSupport.finishClientDialogTransitions(true);
                                      StatefulWidgetRenderer.setStartupLoadingStatus(-20, ClientContextException.field_a, 70.0f);
                                      this.renderFrame(true);
                                      DisplayNameSelectionPanel.field_S = new SoundCache(BufferedRandomAccessFile.field_m, GameConnectionStage.field_g);
                                      BufferedRandomAccessFile.field_m = null;
                                      SocketArchiveNetworkClient.resetFrameTiming(0);
                                      return false;
                                    }
                                    StatefulWidgetRenderer.setStartupLoadingStatus(-20, CachedArchiveSource.formatArchiveLoadingProgress(LobbyChatMessage.field_a, SocketConnector.field_g, LobbyRosterAndInterfaceSupport.field_b, -62), 80.0f);
                                    return false;
                                  }
                                  StatefulWidgetRenderer.setStartupLoadingStatus(param0 ^ -19745, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(HuffmanCodec.field_d, "lobby", MultiMarkerSliderWidget.field_P, ByteStorage.field_b, (byte) 126), 17.0f);
                                  return false;
                                }
                                StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(NetworkGameClient.field_o, "lobby", ResizableModalDialog.field_V, DefaultWidgetThemeSupport.field_e, (byte) 30), 13.0f);
                                return false;
                              }
                              StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(HuffmanCodec.field_d, "kartika13", MultiMarkerSliderWidget.field_P, ByteStorage.field_b, (byte) 95), 17.0f);
                              return false;
                            }
                            StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(NetworkGameClient.field_o, "kartika13", ResizableModalDialog.field_V, DefaultWidgetThemeSupport.field_e, (byte) 78), 11.0f);
                            return false;
                          }
                          StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(HuffmanCodec.field_d, "roman12", MultiMarkerSliderWidget.field_P, ByteStorage.field_b, (byte) 86), 17.0f);
                          return false;
                        }
                        StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(NetworkGameClient.field_o, "roman12", ResizableModalDialog.field_V, DefaultWidgetThemeSupport.field_e, (byte) 118), 11.0f);
                        return false;
                      }
                      StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(NetworkGameClient.field_o, "basic", ResizableModalDialog.field_V, DefaultWidgetThemeSupport.field_e, (byte) 120), 65.0f);
                      return false;
                    }
                    StatefulWidgetRenderer.setStartupLoadingStatus(param0 - 19783, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(HuffmanCodec.field_d, "", MultiMarkerSliderWidget.field_P, AccountSessionState.field_d, (byte) 49), 63.0f);
                    return false;
                  }
                  StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(LobbyChatMessage.field_a, "", SocketConnector.field_g, HorizontalSpriteSlider.field_q, (byte) 31), 55.0f);
                  return false;
                }
                StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(NetworkGameClient.field_o, "", ResizableModalDialog.field_V, ChessBoardAndInterfaceAssets.field_d, (byte) 113), 35.0f);
                return false;
              }
              StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(ChatAndSpriteState.field_c, "", PendingLobbyRequest.field_k, QuickChatParameterAndSpriteSupport.field_g, (byte) 68), 30.0f);
              return false;
            }
            StatefulWidgetRenderer.setStartupLoadingStatus(-20, LobbyAssetsAndRequests.formatArchiveGroupLoadingProgress(LobbyNoticeAndLoadingText.field_d, LeaderboardQuery.field_o, 0, TypeZeroEncodedNameCredentials.field_u, (byte) -47), 20.0f);
            return false;
          }
          StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(LobbyAssetsAndRequests.field_g, "", AccountRegistrationPanel.field_X, GameConnectionStage.field_g, (byte) 90), 10.0f);
          return false;
        }
        StatefulWidgetRenderer.setStartupLoadingStatus(-20, DropTargetWidgetContainer.formatNamedArchiveGroupProgress(LobbyAssetsAndRequests.field_g, "", AccountRegistrationPanel.field_X, BufferedRandomAccessFile.field_m, (byte) 116), 5.0f);
        return false;
    }

    private final RgbSprite doubleSpriteSize(int param0, RgbSprite param1) {
        RgbSprite var3 = null;
        RuntimeException var3_ref = null;
        RgbSprite stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new RgbSprite(2 * param1.field_w, param1.field_t * 2);
          var3.bindAsRenderTarget();
          param1.drawScaled(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c);
          SoftwareRasterizer.blurRectangle(param0, 2, 0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_c);
          EncodedNameLoginCredentials.field_j.setAsRasterTarget(48);
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("Chess.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    private final void buildInstructionsPanelBackground(byte param0) {
        if (param0 != 117) {
          return;
        }
        ConnectionStageAndAccountUiSupport.field_a = new RgbSprite(270, 325);
        ConnectionStageAndAccountUiSupport.field_a.field_r = 145;
        ConnectionStageAndAccountUiSupport.field_a.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 270, 325, 13875857, 15987691);
        SoftwareRasterizer.drawRectangleOutline(0, 0, 270, 325, 1);
        SoftwareRasterizer.fillRectangle(0, 0, 4, SoftwareRasterizer.field_c, 0);
        SoftwareRasterizer.drawVerticalLine(4, 0, SoftwareRasterizer.field_c, 1);
        EncodedNameLoginCredentials.field_j.setAsRasterTarget(48);
        ConnectionStageAndAccountUiSupport.field_a.trimTransparentBorders();
    }

    private final void loadInterfaceAndPieceSoundEffects(int param0) {
        int var2 = 0;
        int var3;
        var3 = field_G;
        ResourceArchive.field_l[0] = DelegatingCanvas.createSineWaveSample((byte) -34, param0);
        for (var2 = 1; var2 < 13; var2++) {
          if (LobbyFrameAndArchiveSupport.field_a[var2]) {
            ResourceArchive.field_l[var2] = DisplayNameSelectionPanel.field_S.getSoundEffectByName(AccountAndContactSupport.field_c[var2], "", -12983);
          } else {
            ResourceArchive.field_l[var2] = DisplayNameSelectionPanel.field_S.getMusicSampleByName(AccountAndContactSupport.field_c[var2], false, "");
          }
        }
    }

    public Chess() {
        this.field_H = new int[]{0, 0, 0, 65536, 0, 0, 32768, 0, 16384, 0, 0, 65536};
        this.field_F = 0;
    }

    static {
        field_D = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_E = 480;
        field_C = "NA";
    }
}
