/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameScreen {
    private int field_j;
    static int field_c;
    private int field_g;
    static AccountServiceResult field_h;
    static String field_a;
    static Sprite field_i;
    private int screenId;
    private int field_b;
    static int[] field_f;
    static String field_d;
    private MenuSelectionInput field_k;

    final void updateMenuSelectionFromInput(int param0, boolean param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 0;
          if (param0 != 3) {
            this.drawPulsingHighlightedSprite((Sprite) null, -82, 70, true, 62, (IndexedSprite) null);
          }
          if (this.screenId == 7) {
            var3_int = -1;
          }
          if (this.screenId == 0 &&
            this.field_k.field_j != -1) {
            var3_int = this.field_k.field_j;
          }
          if (this.screenId == 1 &&
            this.field_k.field_j != -1 &&
            DefaultTextWidgetRenderer.field_o != -1) {
            var3_int = this.field_k.field_j;
          }
          if (this.screenId == 3) {
            var3_int = 2;
          }
          this.field_k.initializeSelection((byte) -121, param1, var3_int, this.findMenuOptionAtPointer(param0 ^ -29803, MarkedSliderRenderer.field_d, ConfirmedEmailAvailabilityValidator.field_u));
          this.field_b = -1;
          if (this.screenId == 7) {
            ArchiveRequest.initializeBenefitsSlideshow(param0 + 84, param1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "pd.G(" + param0 + ',' + param1 + ')');
        }
    }

    final static int pollAccountCreationRequest(AccountInputValue param0, int param1, String param2, boolean param3, int param4, int param5, AccountInputValue param6) {
        int stackIn_9_0 = 0;
        PacketBuffer stackIn_26_0 = null;
        int stackIn_26_1 = 0;
        String stackIn_27_2 = null;
        PacketBuffer stackIn_30_0 = null;
        int stackIn_30_1 = 0;
        String stackIn_31_2 = null;
        int stackIn_56_0 = 0;
        int stackIn_69_0 = 0;
        int stackIn_85_0 = 0;
        int stackIn_99_0 = 0;
        int stackIn_102_0 = 0;
        RuntimeException stackIn_106_0 = null;
        StringBuilder stackIn_106_1 = null;
        String stackIn_107_2 = null;
        StringBuilder stackIn_110_1 = null;
        String stackIn_111_2 = null;
        StringBuilder stackIn_114_1 = null;
        String stackIn_115_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var7 = null;
        RuntimeException var7_ref = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = TorChallenge.field_F ? 1 : 0;
        try {
          var7 = param6.getText((byte) 97);
          if (param5 != -1) {
            GameScreen.pollAccountCreationRequest((AccountInputValue) null, -61, (String) null, false, -53, 47, (AccountInputValue) null);
          }
          var8 = param0.getText((byte) 46);
          if (null == MenuFontResources.field_a) {
            var9 = MidiNoteMask.pollGameSocketConnection(false, false) ? 1 : 0;
            if (var9 == 0) {
              stackIn_9_0 = -1;
              return stackIn_9_0;
            }
          }
          if (AccountAndRankingSupport.field_c == InteractiveWidget.field_A) {
            boolean decompiledFrameRemainder1 = true;
            NanoFrameTimer.field_k = null;
            TooltipAndWidgetTheme.field_s.position = 0;
            if (null != param2) {
              var9 = 0;
              if (param3) {
                var9 = var9 | 1;
              }
              DelegatingCanvas.field_e.position = 0;
              DelegatingCanvas.field_e.writeInt(ClientTimingAndPacketState.field_a.nextInt(), false);
              DelegatingCanvas.field_e.writeInt(ClientTimingAndPacketState.field_a.nextInt(), false);
              DelegatingCanvas.field_e.writePrefixedString((byte) 15, var7);
              DelegatingCanvas.field_e.writePrefixedString((byte) 70, var8);
              DelegatingCanvas.field_e.writePrefixedString((byte) 73, ViewportSizingController.sanitizeAsciiAccountName(-98, (CharSequence) ((Object) param2)));
              DelegatingCanvas.field_e.writeShort(param4, (byte) 106);
              DelegatingCanvas.field_e.writeByte(param1, (byte) 122);
              DelegatingCanvas.field_e.writeByte(var9, (byte) 122);
              TooltipAndWidgetTheme.field_s.writeByte(18, (byte) 122);
              TooltipAndWidgetTheme.field_s.position = TooltipAndWidgetTheme.field_s.position + 2;
              var10 = TooltipAndWidgetTheme.field_s.position;
              var11_ref_String = GameKeyHandler.readSavedAppletSettings(AppletAndFullscreenState.getActiveApplet(12476), 104);
              if (null == var11_ref_String) {
                var11_ref_String = "";
              }
              TooltipAndWidgetTheme.field_s.writeString(var11_ref_String, (byte) 97);
              LoginAndClientSupport.writeEncryptedCredentialPayload(HealthIconAndSpriteBuffers.field_a, (byte) -105, DelegatingCanvas.field_e, FrameTimer.field_f, TooltipAndWidgetTheme.field_s);
              TooltipAndWidgetTheme.field_s.patchShortLength(TooltipAndWidgetTheme.field_s.position - var10, (byte) -40);
              decompiledFrameRemainder1 = (var13 != 0);
            }
            if (decompiledFrameRemainder1) {
              DelegatingCanvas.field_e.position = 0;
              DelegatingCanvas.field_e.writeInt(ClientTimingAndPacketState.field_a.nextInt(), false);
              DelegatingCanvas.field_e.writeInt(ClientTimingAndPacketState.field_a.nextInt(), false);
              stackIn_26_0 = DelegatingCanvas.field_e;
              stackIn_26_1 = 105;
              if (param6.shouldSubmitValue((byte) -29)) {
                stackIn_27_2 = var7;
              } else {
                stackIn_27_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_26_0).writePrefixedString((byte) stackIn_26_1, stackIn_27_2);
              stackIn_30_0 = DelegatingCanvas.field_e;
              stackIn_30_1 = 26;
              if (!param0.shouldSubmitValue((byte) -29)) {
                stackIn_31_2 = "";
              } else {
                stackIn_31_2 = var8;
              }
              ((PacketBuffer) (Object) stackIn_30_0).writePrefixedString((byte) stackIn_30_1, stackIn_31_2);
              TooltipAndWidgetTheme.field_s.writeByte(16, (byte) 122);
              TooltipAndWidgetTheme.field_s.position = TooltipAndWidgetTheme.field_s.position + 1;
              var9 = TooltipAndWidgetTheme.field_s.position;
              LoginAndClientSupport.writeEncryptedCredentialPayload(HealthIconAndSpriteBuffers.field_a, (byte) -105, DelegatingCanvas.field_e, FrameTimer.field_f, TooltipAndWidgetTheme.field_s);
              TooltipAndWidgetTheme.field_s.patchByteLength(-var9 + TooltipAndWidgetTheme.field_s.position, -111);
            }
            ConnectionAndVolumeSupport.flushOutgoingGamePackets(-1, -1);
            AccountAndRankingSupport.field_c = ArchiveRequest.field_t;
          }
          boolean decompiledFrameRemainder0 = true;
          if (AccountAndRankingSupport.field_c == ArchiveRequest.field_t &&
            ProgressDialog.fillIncomingPacketBuffer((byte) 117, 1)) {
            var9 = ClientTimingAndPacketState.field_b.readUnsignedByte(-89);
            ClientTimingAndPacketState.field_b.position = 0;
            if (var9 >= 100 &&
              var9 <= 105) {
              AccountAndRankingSupport.field_c = ResourceArchive.field_r;
              TowerSceneRenderer.field_d = new String[var9 - 100];
            } else {
              if (var9 != 248) {
                if (var9 != 99) {
                  AccountAndRankingSupport.field_c = ProxySocketConnector.field_q;
                  TowerPassageAndCombatState.field_g = var9;
                  PcmOutputWorker.field_i = -1;
                  decompiledFrameRemainder0 = (var13 != 0);
                }
                if (decompiledFrameRemainder0) {
                  ProgressDialog.fillIncomingPacketBuffer((byte) 99, TowerSceneRenderer.getAccountValidationReplyLength(-2));
                  NanoFrameTimer.field_k = new Boolean(SavedProgressAndConnectionStatus.readBooleanByte((byte) 58, ClientTimingAndPacketState.field_b));
                  ClientTimingAndPacketState.field_b.position = 0;
                }
              }
              if ((decompiledFrameRemainder0) &&
                (var9 == 248 ||
                var13 != 0)) {
                LevelSelectionAndSoundState.setAppletStartupMarker((byte) 117, AppletAndFullscreenState.getActiveApplet(12476));
                SecondaryNodeDequeIterator.field_c = StatefulWidgetStyle.field_u;
                GameSocketAndScoreSupport.closeGameSocket(-103);
                PacketDiagnostics.field_b = false;
                stackIn_56_0 = var9;
                return stackIn_56_0;
              }
            }
          }
          if (AccountAndRankingSupport.field_c == ResourceArchive.field_r) {
            var9 = 2;
            if (ProgressDialog.fillIncomingPacketBuffer((byte) 113, var9)) {
              var10 = ClientTimingAndPacketState.field_b.readUnsignedShort(false);
              ClientTimingAndPacketState.field_b.position = 0;
              if (ProgressDialog.fillIncomingPacketBuffer((byte) 111, var10)) {
                var11 = TowerSceneRenderer.field_d.length;
                var12 = 0;
                do {
                  if (var12 >= var11) {
                    GameSocketAndScoreSupport.closeGameSocket(-90);
                    PacketDiagnostics.field_b = false;
                    break;
                  }
                  TowerSceneRenderer.field_d[var12] = ClientTimingAndPacketState.field_b.readPrefixedString((byte) 110);
                  var12++;
                } while (var13 == 0);
                stackIn_69_0 = 100 + var11;
                return stackIn_69_0;
              }
            }
          }
          if (ProxySocketConnector.field_q == AccountAndRankingSupport.field_c &&
            NodeHashTableIterator.readIncomingPacketPayloadIfReady((byte) 113)) {
            boolean decompiledSharedTail0 = (255 == TowerPassageAndCombatState.field_g);
            if (!decompiledSharedTail0) {
              SecondaryNodeDequeIterator.field_c = ClientTimingAndPacketState.field_b.readString(false);
              decompiledSharedTail0 = (var13 != 0);
            }
            if (decompiledSharedTail0) {
              var9_ref_String = ClientTimingAndPacketState.field_b.readOptionalString(-29648475);
              if (var9_ref_String != null) {
                ClientClockAndInterfaceSupport.writeAppletSettingsCookie(param5 ^ -116, AppletAndFullscreenState.getActiveApplet(12476), var9_ref_String);
              }
            }
            GameSocketAndScoreSupport.closeGameSocket(-86);
            PacketDiagnostics.field_b = false;
            stackIn_85_0 = TowerPassageAndCombatState.field_g;
            return stackIn_85_0;
          }
          if (MenuFontResources.field_a == null) {
            if (PacketDiagnostics.field_b) {
              if (ProxySocketConnector.getIncomingPacketIdleMillis(86) <= 30000L) {
                SecondaryNodeDequeIterator.field_c = FullscreenStatusDialog.field_ib;
                if (var13 != 0) {
                  SecondaryNodeDequeIterator.field_c = AccountAndRankingSupport.field_d;
                }
              } else {
                SecondaryNodeDequeIterator.field_c = AccountAndRankingSupport.field_d;
              }
              PacketDiagnostics.field_b = false;
              stackIn_99_0 = 249;
              return stackIn_99_0;
            }
            var9 = HighscoreQuery.field_x;
            HighscoreQuery.field_x = LoopingSoundAndInputSupport.field_h;
            LoopingSoundAndInputSupport.field_h = var9;
            PacketDiagnostics.field_b = true;
          }
          stackIn_102_0 = -1;
          return stackIn_102_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_106_0 = var7_ref;
          stackIn_106_1 = new StringBuilder().append("pd.P(");
          if (param0 == null) {
            stackIn_107_2 = "null";
          } else {
            stackIn_107_2 = "{...}";
          }
          stackIn_110_1 = ((StringBuilder) (Object) stackIn_106_1).append(stackIn_107_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_111_2 = "null";
          } else {
            stackIn_111_2 = "{...}";
          }
          stackIn_114_1 = ((StringBuilder) (Object) stackIn_110_1).append(stackIn_111_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_115_2 = "null";
          } else {
            stackIn_115_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_106_0), ((StringBuilder) (Object) stackIn_114_1).append(stackIn_115_2).append(')').toString());
        }
    }

    private final int findTimedPreviewEntry(int param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        boolean[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int stackIn_3_0 = 0;
        int stackIn_5_0 = 0;
        boolean stackIn_10_0 = false;
        int stackIn_20_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_27_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_9_0;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          var5_int = MidiNoteMask.field_q.length;
          var6 = 200;
          var7 = ClientClockAndInterfaceSupport.field_c;
          var8 = 0;
          var9 = (AccountServiceResult.field_k + param3) % param1;
          var10 = 0;
          if (param2 != -27) {
            stackIn_3_0 = -5;
            return stackIn_3_0;
          }
          while (true) {
            stackIn_5_0 = 3;
            if (stackIn_5_0 > var10) {
              stackIn_27_0 = 0;
              if (var12 == 0) {
                var11 = stackIn_27_0;
                while (var5_int > var11) {
                  stackOut_9_0 = var7[var11][var10];
                  stackIn_5_0 = stackOut_9_0 ? 1 : 0;
                  stackIn_10_0 = stackOut_9_0;
                  if (stackIn_10_0) {
                    var8 = var8 + var6;
                  }
                  if (var9 < var8) {
                    if (param0 == 0) {
                      stackIn_20_0 = var10;
                      return stackIn_20_0;
                    }
                    if (param0 == 1) {
                      stackIn_23_0 = var11;
                      return stackIn_23_0;
                    }
                  }
                  var11++;
                }
                var10++;
                continue;
              }
            } else {
              stackIn_27_0 = -1;
            }
            return stackIn_27_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5), "pd.QA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void tickMenuScreen(int param0) {
        int stackIn_48_0 = 0;
        boolean stackIn_49_1 = false;
        int stackIn_89_0 = 0;
        int stackIn_164_0 = 0;
        int stackIn_167_0 = 0;
        int stackIn_167_1 = 0;
        int stackIn_230_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (RasterBuffer.field_f >= 0) {
            RasterBuffer.field_f = RasterBuffer.field_f - 1;
          }
          if (220 < FrameTimingAndBossAssets.field_h) {
            FrameTimingAndBossAssets.field_h = 220;
          }
          if (ArchiveRequest.field_r > 256) {
            ArchiveRequest.field_r = 256;
          }
          QuickChatPhraseArchive.updateSceneMusicTrack(-49);
          if (ChecksumAndOverlayState.field_e) {
            if (this.screenId != 9 &&
              this.screenId != 11) {
              TowerLevelSession.advanceLevelSelectionTransition(param0 - 9169);
              return;
            }
            return;
          }
          if (0 == this.screenId &&
            ViewportSizingController.field_o) {
            ViewportSizingController.field_o = false;
          }
          if (this.screenId == 13) {
            if (FieldValidationStatus.field_g == -1) {
              MenuAndAccountSupport.selectGameMenu(0, (byte) -121, false);
            }
            this.tickCutscene(-22310);
          }
          if (this.screenId != 12) {
            HuffmanAndNoticeSupport.clearCroppedTowerSpriteCache(0);
          }
          if (this.screenId == 7) {
            if (ViewportSizingController.field_o) {
              ViewportSizingController.field_o = false;
            }
            stackIn_48_0 = 76;
            stackIn_49_1 = !(ResizableModalDialog.scheduleGameReconnect((byte) -105));
            var2_int = GameOverlayController.updateMembershipSlidesWithIntGuard(stackIn_48_0, stackIn_49_1);
            if (3 == var2_int) {
              if (null != AppletAndFullscreenState.field_d) {
                PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -126);
              }
              StrongCacheEntry.openSubscriptionPage(AppletAndFullscreenState.getActiveApplet(12476), param0 - 2320);
            }
            if (var2_int == 1) {
              MenuAndAccountSupport.selectGameMenu(0, (byte) -102, false);
            }
            if (var2_int == 2) {
              MenuAndAccountSupport.selectGameMenu(0, (byte) -106, true);
            }
            return;
          }
          if (this.screenId == 12) {
            RandomAccessCacheFile.field_e = RandomAccessCacheFile.field_e + 1;
            if (RandomAccessCacheFile.field_e >= ReflectionCheckRequest.field_n[ValidatedTextField.field_ib]) {
              ValidatedTextField.field_ib = ValidatedTextField.field_ib + 1;
              RandomAccessCacheFile.field_e = 0;
            }
            if (ValidatedTextField.field_ib == 5) {
              MenuAndAccountSupport.selectGameMenu(0, (byte) -127, false);
            }
          }
          if (this.screenId == 10 ||
            this.screenId == 8) {
            TourAndOverlayState.field_d = -1;
          }
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (DequeWidgetContainer.pollKeyboardEvent((byte) -109)) {
              DelegatingCanvas.field_f = true;
              stackIn_167_0 = ~RichTextLayout.field_g;
              stackIn_167_1 = -3;
              if (var4 != 0) {
                break scanLoop1;
              }
              stackIn_89_0 = (stackIn_167_0 > stackIn_167_1) ? 0 : 1;
              var2_intLifetime1 = stackIn_89_0;
              if (var2_intLifetime1 != 0 &&
                IntrusiveDequeCursor.field_c[1]) {
                PasswordValidator.field_p = true;
                LoginAndClientSupport.field_d = LoginAndClientSupport.field_d + 128;
                if (AccountAndRankingSupport.field_h) {
                  AccountAndRankingSupport.field_h = false;
                } else {
                  AccountAndRankingSupport.field_h = true;
                }
                GameProgressAndPlayerNameSupport.field_f = GameProgressAndPlayerNameSupport.field_f - 32;
              }
              if (13 != ModalDialog.field_J) {
                this.handleMenuNavigation(false);
                if (10 == this.screenId) {
                  LoadingDialogAndSpriteEffects.refreshLevelUnlockFlags(94);
                  if (this.field_k.field_j >= 0 &&
                    !IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][this.field_k.field_j]) {
                    this.field_k.field_j = -1;
                  }
                }
                if (this.field_k.field_j != -1) {
                  this.activateMenuOption(false, this.field_k.field_j, 3);
                }
              } else if (this.screenId != 1) {
                if (13 != this.screenId) {
                  if (this.screenId != 6) {
                    if (!ViewportSizingController.field_o) {
                      MenuAndAccountSupport.selectGameMenu(ConfirmedEmailAvailabilityValidator.field_v, (byte) -109, false);
                    } else {
                      if (GameClientBase.isOfflineMode(-91)) {
                        MenuAndAccountSupport.selectGameMenu(6, (byte) -127, false);
                        decompiledFrameRemainder0 = false;
                      }
                      else {
                        ViewportSizingController.field_o = false;
                        MenuAndAccountSupport.selectGameMenu(7, (byte) -118, false);
                        if (GameClientBase.isOfflineMode(-81)) {
                          this.resetRunProgress((byte) -97);
                        }
                      }
                    }
                  }
                } else {
                  this.skipCutscene(false);
                }
              } else {
                FullscreenFocusCanvas.field_j = false;
                if (FieldValidationStatus.field_g == -1) {
                  GameApplet.field_o = 0;
                  RichTextWidget.field_O = true;
                  if (0 <= TowerEntityAndLevelState.field_e - 6) {
                    GameApplet.field_o = 1;
                  }
                  MenuAndAccountSupport.selectGameMenu(-1, (byte) -106, false);
                } else {
                  MenuAndAccountSupport.selectGameMenu(13, (byte) -104, false);
                }
                stackIn_164_0 = (UiComponent.field_o > 0) ? 0 : 7;
                ConfirmedEmailAvailabilityValidator.field_v = stackIn_164_0;
              }
              if (decompiledFrameRemainder0) {
                continue;
              }
            }
            stackIn_167_0 = -12;
            stackIn_167_1 = ~this.screenId;
            break;
          }
          if ((stackIn_167_0 == stackIn_167_1 ||
            this.screenId == 9) &&
            TourAndOverlayState.field_d >= 0) {
            if (this.screenId == 11) {
              LoadingDialogAndSpriteEffects.refreshLevelUnlockFlags(110);
            }
            this.handleMenuNavigation(false);
            if (-1 != this.field_k.field_j) {
              this.activateMenuOption(false, this.field_k.field_j, param0 ^ 9507);
            }
          }
          var2_intLifetime2 = this.field_k.field_j;
          this.field_k.updatePointerSelection((byte) 2, this.findMenuOptionAtPointer(-29802, MarkedSliderRenderer.field_d, ConfirmedEmailAvailabilityValidator.field_u), this.findMenuOptionAtPointer(param0 - 39306, AgeValidator.field_m, GameOverlayController.field_a));
          if (this.field_k.field_j >= 0 &&
            var2_intLifetime2 != this.field_k.field_j) {
            DelegatingCanvas.field_f = false;
          }
          if (this.screenId == 10) {
            LoadingDialogAndSpriteEffects.refreshLevelUnlockFlags(param0 - 9377);
            if (this.field_k.field_j >= 0 &&
              !IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][this.field_k.field_j]) {
              this.field_k.field_j = -1;
            }
          }
          if (param0 != 9504) {
            GameScreen.clearGameScreenStatics(108);
          }
          if (this.field_k.field_j != -1) {
            this.activateMenuOption(true, this.field_k.field_j, 3);
          }
          if (this.screenId == 8 &&
            ChecksumAndOverlayState.field_a < 32) {
            ChecksumAndOverlayState.field_a = ChecksumAndOverlayState.field_a + 1;
          }
          if (0 != ArchiveNetworkClient.field_n) {
            this.field_j = AgeValidator.field_m;
            this.field_g = GameOverlayController.field_a;
            DelegatingCanvas.field_f = false;
          }
          if (this.screenId == 3 ||
            this.screenId == 8 ||
            this.screenId == 10) {
            AccountServiceResult.field_k = AccountServiceResult.field_k + 1;
          }
          stackIn_230_0 = (DefaultTextWidgetRenderer.field_o == PcmOutputWorker.activeScreenId) ? 0 : 1;
          var3 = stackIn_230_0;
          if (this.screenId == 10) {
            if (0 <= this.field_k.field_j &&
              ~NetworkArchiveRequest.field_z != ~this.field_k.field_j) {
              ByteStorage.field_e = 50;
              NetworkArchiveRequest.field_z = this.field_k.field_j;
            }
            if (~NetworkArchiveRequest.field_z != ~PointerAndTowerProjectionSupport.field_h) {
              if (ByteStorage.field_e > 0) {
                ByteStorage.field_e = ByteStorage.field_e - 1;
              }
              if (ByteStorage.field_e <= 0) {
                ByteStorage.field_e = 0;
                RichTextLayout.field_j = 25;
                PointerAndTowerProjectionSupport.field_h = NetworkArchiveRequest.field_z;
              }
            }
            if (0 < RichTextLayout.field_j) {
              RichTextLayout.field_j = RichTextLayout.field_j - 1;
              if (0 >= RichTextLayout.field_j) {
                RichTextLayout.field_j = 0;
              }
            }
            if (RichTextLayout.field_j < 0) {
              RichTextLayout.field_j = RichTextLayout.field_j + 1;
              if (RichTextLayout.field_j >= 0) {
                RichTextLayout.field_j = 0;
              }
            }
            if (RichTextLayout.field_j == 0 &&
              MenuSelectionInput.field_c != PointerAndTowerProjectionSupport.field_h &&
              PointerAndTowerProjectionSupport.field_h >= 0 &&
              PointerAndTowerProjectionSupport.field_h < 6) {
              MenuSelectionInput.field_c = PointerAndTowerProjectionSupport.field_h;
              ByteStorage.field_e = 50;
              RichTextLayout.field_j = -25;
              GameApplet.field_p = true;
            }
          }
          if (1 == this.screenId &&
            var3 == 0 &&
            DirectByteStorage.field_g) {
            if (!(EditableTextField.field_Q >= 0) ||
              ~EditableTextField.field_Q == ~ContentTransitionDialog.field_jb) {
              ContentTransitionDialog.field_jb = 0;
              if (var4 != 0) {
                ContentTransitionDialog.field_jb = EditableTextField.field_Q;
              }
            } else {
              ContentTransitionDialog.field_jb = EditableTextField.field_Q;
            }
            DirectByteStorage.field_g = false;
            if (DequeWidgetContainer.field_A >= 0 &&
              DequeWidgetContainer.field_A != AccountNameAvailabilityValidator.field_r) {
              AccountNameAvailabilityValidator.field_r = DequeWidgetContainer.field_A;
              if (var4 == 0) {
                return;
              }
            }
            AccountNameAvailabilityValidator.field_r = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.L(" + param0 + ')');
        }
    }

    public static void clearGameScreenStatics(int param0) {
        if (param0 != 1) {
          return;
        }
        try {
          field_a = null;
          field_d = null;
          field_f = null;
          field_h = null;
          field_i = null;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "pd.AB(" + param0 + ')');
        }
    }

    private final void drawMenuOptionPanel(int param0, int param1, int param2, int param3) {
        int stackIn_40_0 = 0;
        int stackIn_51_0 = 0;
        int stackIn_51_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        Sprite[] var22 = null;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28_int = 0;
        Sprite var28 = null;
        int var29 = 0;
        Sprite[] var22Lifetime1;
        int stackIn_40_0Lifetime1;
        int var5_intLifetime1;
        int var5_intLifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var27Lifetime1;
        var29 = TorChallenge.field_F ? 1 : 0;
        try {
          var5_int = TextLayout.field_d[this.screenId][1];
          var6 = TextLayout.field_d[this.screenId][3];
          var7 = TextLayout.field_d[this.screenId][7];
          var8 = TextLayout.field_d[this.screenId][8];
          var9 = TextLayout.field_d[this.screenId][6];
          var11 = 5;
          var12 = LoginPanel.field_M[0];
          var13 = LoginPanel.field_M[1];
          var14 = LoginPanel.field_M[2];
          var15 = LoginPanel.field_M[3];
          var16 = LoginPanel.field_M[4];
          var18 = TowerAndPanelRenderSupport.field_c[0];
          var19 = TowerAndPanelRenderSupport.field_c[1];
          var20 = TowerAndPanelRenderSupport.field_c[2];
          var21 = TowerAndPanelRenderSupport.field_c[3];
          var22 = DebouncedFieldValidator.field_i;
          var23 = 0;
          var24 = 7;
          if (param1 < 0) {
            if (param2 > param0) {
              var23 = var21 * param0 / param2 - var21;
              if (var29 != 0) {
                var23 = 0;
              }
            } else {
              var23 = 0;
            }
          }
          SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
          SoftwareRasterizer.intersectClip(0, var19, 640, 480);
          GzipDecoder.drawNineSlice(var22, var22[0].fullHeight + var21, var20 + 3, (byte) -74, var23 + (-var22[0].fullHeight + var19), var18);
          SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
          if (!ChecksumAndOverlayState.field_e) {
            SpriteAndPanelRenderSupport.drawSlidingMenuTitlePanel(this.screenId, EmailLoginCredentials.field_d, param1, -128, LevelSelectionAndSoundState.field_g);
          }
          SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
          SoftwareRasterizer.intersectClip(0, var19, 640, 480);
          var27 = 0;
          scanLoop1: while (true) {
            if (6 > var27) {
              stackIn_51_0 = ~this.field_k.field_j;
              stackIn_51_1 = ~var27;
              if (var29 != 0) {
                break scanLoop1;
              }
              if (stackIn_51_0 != stackIn_51_1) {
                var17 = 0;
                var10 = 0;
              } else {
                var17 = 1;
                var10 = 1;
              }
              MenuFontResources.field_c[var10].drawTransparent(var5_int, var6 + var23);
              if (DequeWidgetContainer.field_I[var27]) {
                LoginMethodPreference.field_c.drawQuarterSize(var5_int + var15, var16 + var6 + var23);
              } else if (IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][var27]) {
                DisplayNameSelectionPanel.field_M[2].drawTransparent(var5_int, var23 + var6);
                ArchiveIndex.field_x.drawCentred(Integer.toString(1 + var27), var5_int + (DisplayNameSelectionPanel.field_M[2].fullWidth >> 1), var23 - 2 + (9 + (DisplayNameSelectionPanel.field_M[2].fullHeight >> 1)) + var6, var17, -1);
              } else {
                WeightedLruCache.field_b.drawQuarterSize(-1 + (var5_int + var15), var23 + (var6 + var16));
              }
              var26 = 0;
              var28_int = 0;
              while (var11 > var28_int) {
                stackIn_40_0 = GameProgressAndPlayerNameSupport.field_d[OverlayLayoutState.field_b][var27] & 1 << var28_int;
                if (stackIn_40_0 > 0) {
                  SpriteRasterEffects.drawHalfSizeAreaAveraged(MusicPatchNode.field_j, var28_int * var14 + (var5_int + var12), var23 + (var13 + var6));
                }
                var28_int++;
              }
              var26 = var26 | 1 << var27;
              stackIn_40_0Lifetime1 = ~(QuickChatFieldType.field_b[OverlayLayoutState.field_b] & var26);
              if (stackIn_40_0Lifetime1 < -1) {
                var25 = 1;
              } else {
                var25 = 0;
              }
              if (var25 != 0) {
                DisplayNameSelectionPanel.field_M[3].drawTransparent(var7 + var5_int - DisplayNameSelectionPanel.field_M[var10].fullWidth, var6 + var23);
              } else {
                DisplayNameSelectionPanel.field_M[var10].drawTransparent(var7 + var5_int - DisplayNameSelectionPanel.field_M[var10].fullWidth, var23 + var6);
              }
              var6 = var6 + (var9 + var8);
              var27++;
              continue scanLoop1;
            }
            SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
            var5_int = RankingQuery.field_j[0];
            stackIn_51_0 = 47;
            stackIn_51_1 = (-66 - param3) / 48;
            break;
          }
          var27Lifetime1 = stackIn_51_0 / stackIn_51_1;
          var8Lifetime1 = RankingQuery.field_j[3];
          var22Lifetime1 = ValidationStatusWidget.field_cb[0];
          var6Lifetime1 = RankingQuery.field_j[1];
          var7Lifetime1 = RankingQuery.field_j[2];
          GzipDecoder.drawNineSlice(var22Lifetime1, var8Lifetime1, var7Lifetime1, (byte) 68, var6Lifetime1, var5_int);
          var5_intLifetime1 = RankingQuery.field_j[0];
          var8Lifetime2 = RankingQuery.field_j[3];
          var6Lifetime2 = RankingQuery.field_j[1];
          var7Lifetime2 = RankingQuery.field_j[2];
          var28 = AsyncUrlDownload.field_m[OverlayLayoutState.field_b + 1];
          SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
          SoftwareRasterizer.setClip(var24 + var5_intLifetime1, var24 + var6Lifetime2, -var24 + (var7Lifetime2 + var5_intLifetime1), -var24 + var8Lifetime2 + var6Lifetime2);
          var5_intLifetime1 = var5_intLifetime1 + (var7Lifetime2 - var28.fullWidth >> 1);
          var6Lifetime2 = (var8Lifetime2 - var28.fullHeight >> 1) + var6Lifetime2;
          if (OverlayLayoutState.field_b == 0) {
            var5_intLifetime1 -= 32;
            var6Lifetime2 += 96;
          }
          var28.drawTransparent(var5_intLifetime1, var6Lifetime2);
          SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
          var5_intLifetime2 = RankingQuery.field_j[0];
          var6Lifetime3 = RankingQuery.field_j[1];
          var22Lifetime1[0].drawTransparent(var5_intLifetime2, var6Lifetime3);
          var22Lifetime1[2].drawTransparent(var5_intLifetime2 + var7Lifetime2 - var22Lifetime1[2].fullWidth, var6Lifetime3);
          var22Lifetime1[6].drawTransparent(var5_intLifetime2, var6Lifetime3 + (var8Lifetime2 - var22Lifetime1[6].fullHeight));
          var22Lifetime1[8].drawTransparent(-var22Lifetime1[2].fullWidth + var7Lifetime2 + var5_intLifetime2, -var22Lifetime1[6].fullHeight + var8Lifetime2 + var6Lifetime3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5), "pd.FA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void tickCutscene(int param0) {
        int stackIn_12_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          if (HighscoreSubmission.field_m != null) {
            HighscoreSubmission.field_m.tickAchievementNotifications((byte) 88);
          }
          if (!GameClientBase.isOfflineMode(-94) &&
            UiComponent.field_o > 0) {
            stackIn_12_0 = 0;
          } else {
            stackIn_12_0 = 1;
          }
          boolean decompiledFrameRemainder2 = true;
          boolean decompiledFrameRemainder1 = true;
          var2_int = stackIn_12_0;
          RandomAccessCacheFile.field_e = RandomAccessCacheFile.field_e + 1;
          if (FieldValidationStatus.field_g != 0) {
            if (2 == FieldValidationStatus.field_g) {
              if (RandomAccessCacheFile.field_e <= 450 &&
                !NodeHashTableIterator.field_a) {
                boolean decompiledFrameRemainder0 = true;
                var3 = DraggableWidgetContainer.field_J;
                if (var3 < 6) {
                  if ((RandomAccessCacheFile.field_e == GrowableIntArray.field_c[1][var3]) &&
                    (decompiledFrameRemainder0 = !(6 <= var3))) {
                    NineSliceFrame.playUiSoundEffect(8, 4);
                    decompiledFrameRemainder0 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder0) &&
                    (~(25 + GrowableIntArray.field_c[1][var3]) == ~RandomAccessCacheFile.field_e)) {
                    var4 = -1;
                    if (0 == var3) {
                      var4 = 9;
                    }
                    if (var3 == 1) {
                      var4 = 10;
                    }
                    if (2 == var3) {
                      var4 = 11;
                    }
                    if (3 == var3) {
                      var4 = 12;
                    }
                    if (4 == var3) {
                      var4 = 13;
                    }
                    if (var3 == 5) {
                      var4 = 14;
                    }
                    if (var4 >= 0) {
                      NineSliceFrame.playUiSoundEffect(var4, 4);
                    }
                  }
                }
                decompiledFrameRemainder2 = (var5 != 0);
                if (decompiledFrameRemainder2) {
                  decompiledFrameRemainder1 = false;
                }
              }
              if ((decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1)) {
                NodeHashTableIterator.field_a = false;
                ShortValueRequest.startSceneTransition(4, true);
                DefaultTextWidgetRenderer.field_o = -1;
                PcmOutputWorker.activeScreenId = -1;
                LevelSelectionAndSoundState.field_b = true;
                this.startSelectedTowerLevel(30122);
                return;
              }
            }
            if ((decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1)) {
              if (FieldValidationStatus.field_g == 4) {
                if (RandomAccessCacheFile.field_e <= TowerEntityRenderState.field_a[0][0] &&
                  !NodeHashTableIterator.field_a) {
                  decompiledFrameRemainder2 = (~RandomAccessCacheFile.field_e == ~GrowableIntArray.field_c[0][0]);
                  if (decompiledFrameRemainder2) {
                    NineSliceFrame.playUiSoundEffect(15, 4);
                    decompiledFrameRemainder2 = (var5 != 0);
                  }
                } else {
                  NodeHashTableIterator.field_a = false;
                  ShortValueRequest.startSceneTransition(-1, true);
                  RichTextWidget.field_O = true;
                  PcmOutputWorker.activeScreenId = -1;
                  DefaultTextWidgetRenderer.field_o = -1;
                  if (ReflectionCheckRequest.field_x) {
                    GameApplet.field_o = 1;
                    if (var5 == 0) {
                      return;
                    }
                  }
                  GameApplet.field_o = 0;
                  return;
                }
              }
              if (decompiledFrameRemainder2) {
                if (FieldValidationStatus.field_g == 1) {
                  if (RandomAccessCacheFile.field_e <= 450 &&
                    !NodeHashTableIterator.field_a) {
                    var3Lifetime1 = TowerEntityAndLevelState.field_e;
                    if (var3Lifetime1 < 6) {
                      var3Lifetime1++;
                      if (var5 != 0) {
                        var3Lifetime1 = (1 + (var3Lifetime1 - 6)) * 2;
                      }
                    } else {
                      var3Lifetime1 = (1 + (var3Lifetime1 - 6)) * 2;
                    }
                    if (var3Lifetime1 < 6) {
                      if (RandomAccessCacheFile.field_e != GrowableIntArray.field_c[1][var3Lifetime1]) {
                        if (~RandomAccessCacheFile.field_e == ~(GrowableIntArray.field_c[1][var3Lifetime1] + 25)) {
                          var4Lifetime1 = -1;
                          if (var3Lifetime1 == 0) {
                            var4Lifetime1 = 9;
                          }
                          if (var3Lifetime1 == 1) {
                            var4Lifetime1 = 10;
                          }
                          if (var3Lifetime1 == 2) {
                            var4Lifetime1 = 11;
                          }
                          if (var3Lifetime1 == 3) {
                            var4Lifetime1 = 12;
                          }
                          if (var3Lifetime1 == 4) {
                            var4Lifetime1 = 13;
                          }
                          if (var3Lifetime1 == 5) {
                            var4Lifetime1 = 14;
                          }
                          if (var4Lifetime1 >= 0) {
                            NineSliceFrame.playUiSoundEffect(var4Lifetime1, 4);
                          }
                          if (var5 != 0) {
                            NineSliceFrame.playUiSoundEffect(8, 4);
                          }
                        }
                      } else {
                        NineSliceFrame.playUiSoundEffect(8, 4);
                      }
                    }
                    decompiledFrameRemainder2 = (var5 != 0);
                  } else {
                    NodeHashTableIterator.field_a = false;
                    ShortValueRequest.startSceneTransition(4, true);
                    DefaultTextWidgetRenderer.field_o = -1;
                    LevelSelectionAndSoundState.field_b = true;
                    PcmOutputWorker.activeScreenId = -1;
                    ImageProducerRasterBuffer.advanceTowerLevel(127);
                    return;
                  }
                }
                if (decompiledFrameRemainder2) {
                  if ((3 == FieldValidationStatus.field_g) &&
                    (decompiledFrameRemainder2 = (!(RandomAccessCacheFile.field_e <= 350) ||
                    NodeHashTableIterator.field_a))) {
                    NodeHashTableIterator.field_a = false;
                    ShortValueRequest.startSceneTransition(4, true);
                    PcmOutputWorker.activeScreenId = -1;
                    DefaultTextWidgetRenderer.field_o = -1;
                    LevelSelectionAndSoundState.field_b = true;
                    ImageProducerRasterBuffer.advanceTowerLevel(123);
                    return;
                  }
                  if (decompiledFrameRemainder2) {
                    if ((FieldValidationStatus.field_g == 5) &&
                      (decompiledFrameRemainder2 = (!(RandomAccessCacheFile.field_e <= TowerEntityRenderState.field_a[2][0]) ||
                      NodeHashTableIterator.field_a))) {
                      NodeHashTableIterator.field_a = false;
                      if (!PasswordValidator.field_p &&
                        var2_int != 0 &&
                        ReflectionCheckRequest.field_x) {
                        ShortValueRequest.startSceneTransition(7, true);
                        if (UiComponent.field_o > 0) {
                          ViewportSizingController.field_o = false;
                          if (var5 == 0) {
                            return;
                          }
                        }
                        ViewportSizingController.field_o = true;
                        if (var5 == 0) {
                          return;
                        }
                      }
                      if (!ReflectionCheckRequest.field_x ||
                        8 != TowerEntityAndLevelState.field_e) {
                        if ((TowerEntityAndLevelState.field_e + 1) % 2 != 0 ||
                          !(TowerEntityAndLevelState.field_e < 6)) {
                          DualLinkNodeDeque.field_d = true;
                          ShortValueRequest.startSceneTransition(1, true);
                          if (var5 == 0) {
                            return;
                          }
                        }
                        DualLinkNodeDeque.field_d = true;
                        ShortValueRequest.startSceneTransition(3, true);
                        if (var5 == 0) {
                          return;
                        }
                      }
                      ShortValueRequest.startSceneTransition(7, true);
                      return;
                    }
                    if (decompiledFrameRemainder2) {
                      if (FieldValidationStatus.field_g == 6) {
                        if (RandomAccessCacheFile.field_e <= 450 &&
                          !NodeHashTableIterator.field_a) {
                          decompiledFrameRemainder2 = (GrowableIntArray.field_c[4][0] == RandomAccessCacheFile.field_e);
                          if (decompiledFrameRemainder2) {
                            NineSliceFrame.playUiSoundEffect(16, param0 + 22314);
                            decompiledFrameRemainder2 = (var5 != 0);
                          }
                        } else {
                          NodeHashTableIterator.field_a = false;
                          ShortValueRequest.startSceneTransition(-1, true);
                          if (UiComponent.field_o <= 0) {
                            ViewportSizingController.field_o = true;
                            if (var5 != 0) {
                              ViewportSizingController.field_o = false;
                            }
                          } else {
                            ViewportSizingController.field_o = false;
                          }
                          if (!GameClientBase.isOfflineMode(-93) &&
                            SavedGameUpdate.field_l != 0) {
                            MenuAndAccountSupport.selectGameMenu(5, (byte) -113, false);
                            if (var5 == 0) {
                              return;
                            }
                          }
                          if (!GameClientBase.isOfflineMode(-76)) {
                            MenuAndAccountSupport.selectGameMenu(2, (byte) -128, false);
                            if (var5 == 0) {
                              return;
                            }
                          }
                          if (GameClientBase.isOfflineMode(-105)) {
                            MenuAndAccountSupport.selectGameMenu(6, (byte) -122, false);
                          }
                          return;
                        }
                      }
                      if ((decompiledFrameRemainder2) &&
                        (decompiledFrameRemainder2 = (FieldValidationStatus.field_g == 7))) {
                        if (RandomAccessCacheFile.field_e == 750) {
                          DefaultTextWidgetRenderer.field_o = 15;
                          PcmOutputWorker.activeScreenId = 15;
                          GameApplet.screens[PcmOutputWorker.activeScreenId].updateMenuSelectionFromInput(param0 + 22313, true);
                          return;
                        }
                        decompiledFrameRemainder2 = (!(RandomAccessCacheFile.field_e <= 800) ||
                          NodeHashTableIterator.field_a);
                        if (decompiledFrameRemainder2) {
                          NodeHashTableIterator.field_a = false;
                          ShortValueRequest.startSceneTransition(-1, true);
                          ShortValueRequest.startSceneTransition(-1, true);
                          if (UiComponent.field_o > 0) {
                            ViewportSizingController.field_o = false;
                            if (var5 != 0) {
                              ViewportSizingController.field_o = true;
                            }
                          } else {
                            ViewportSizingController.field_o = true;
                          }
                          if (!GameClientBase.isOfflineMode(-116) &&
                            0 != SavedGameUpdate.field_l) {
                            MenuAndAccountSupport.selectGameMenu(5, (byte) -120, false);
                            if (var5 == 0) {
                              return;
                            }
                          }
                          if (GameClientBase.isOfflineMode(-115)) {
                            if (!GameClientBase.isOfflineMode(-78)) {
                              return;
                            }
                            MenuAndAccountSupport.selectGameMenu(6, (byte) -109, false);
                            if (var5 == 0) {
                              return;
                            }
                          }
                          MenuAndAccountSupport.selectGameMenu(2, (byte) -105, false);
                          return;
                        }
                      }
                    }
                  }
                }
              }
            }
          }
          if (decompiledFrameRemainder2) {
            if (RandomAccessCacheFile.field_e <= 250 &&
              !NodeHashTableIterator.field_a) {
              if (RandomAccessCacheFile.field_e == 50) {
                NineSliceFrame.playUiSoundEffect(7, 4);
              }
              if ((RandomAccessCacheFile.field_e == 100)) {
                TowerSoundAndEffectState.playIndexedTowerSound(OverlayLayoutState.field_b, 8, param0 ^ 22364);
              }
              decompiledFrameRemainder2 = false;
            }
            else {
              NodeHashTableIterator.field_a = false;
              ShortValueRequest.startSceneTransition(2, true);
              PreviewAndSpriteDecodeState.clearCharacterPreviewSprites(0);
              return;
            }
          }
          if (param0 != -22310) {
            field_c = -101;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.BA(" + param0 + ')');
        }
    }

    private final void skipCutscene(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameRemainder8 = true;
          boolean decompiledFrameRemainder7 = true;
          boolean decompiledFrameRemainder6 = true;
          boolean decompiledFrameRemainder5 = true;
          boolean decompiledFrameRemainder4 = true;
          boolean decompiledFrameRemainder3 = true;
          boolean decompiledFrameRemainder2 = true;
          boolean decompiledFrameRemainder1 = true;
          boolean decompiledFrameRemainder0 = true;
          var3 = FieldValidationStatus.field_g;
          if ((var3 != 0) &&
            (decompiledFrameRemainder0 = (var3 != 2 ||
            var4 != 0)) &&
            (decompiledFrameRemainder1 = (var3 != 4)) &&
            (decompiledFrameRemainder2 = (var3 != 1 ||
            var4 != 0)) &&
            (decompiledFrameRemainder3 = (3 != var3 ||
            var4 != 0)) &&
            (decompiledFrameRemainder4 = (var3 != 5 ||
            var4 != 0)) &&
            (decompiledFrameRemainder5 = (var3 != 6 ||
            var4 != 0)) &&
            (decompiledFrameRemainder7 = (7 == var3))) {
            decompiledFrameRemainder6 = (var4 != 0);
          }
          if ((decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2) &&
            (decompiledFrameRemainder1) &&
            (decompiledFrameRemainder0)) {
            var2_int = 1;
            decompiledFrameRemainder8 = (var4 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2) &&
            (decompiledFrameRemainder1)) {
            var2_int = 1;
            decompiledFrameRemainder8 = (var4 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2)) {
            var2_int = 1;
            decompiledFrameRemainder8 = (var4 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3)) {
            var2_int = 1;
            decompiledFrameRemainder8 = (var4 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4)) {
            var2_int = 1;
            decompiledFrameRemainder8 = (var4 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5)) {
            var2_int = 1;
            decompiledFrameRemainder8 = (var4 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6)) {
            var2_int = 7;
            if (GameClientBase.isOfflineMode(-85)) {
              var2_int = 6;
            }
            decompiledFrameRemainder8 = !(UiComponent.field_o <= 0);
            if (decompiledFrameRemainder8) {
              var2_int = 0;
              decompiledFrameRemainder8 = (var4 != 0);
            }
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7)) {
            var2_int = 7;
            if (GameClientBase.isOfflineMode(-88)) {
              var2_int = 6;
            }
            decompiledFrameRemainder8 = !(UiComponent.field_o <= 0);
            if (decompiledFrameRemainder8) {
              var2_int = 0;
              decompiledFrameRemainder8 = (var4 != 0);
            }
          }
          if (decompiledFrameRemainder8) {
            var2_int = 1;
          }
          if (var2_int != 1) {
            ShortValueRequest.startSceneTransition(-1, true);
          }
          SoftwareRasterizer.setClip(0, 0, 640, 480);
          MenuAndAccountSupport.selectGameMenu(var2_int, (byte) -119, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.B(" + param0 + ')');
        }
    }

    private final void drawLetterboxedCutsceneLayers(int[] param0, int[] param1, int param2, int param3, int param4, int param5, int param6, byte param7, Sprite param8, Sprite param9, int[] param10, int param11, int param12, IndexedSprite param13, int param14, boolean param15) {
        RuntimeException stackIn_67_0 = null;
        StringBuilder stackIn_67_1 = null;
        String stackIn_68_2 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        StringBuilder stackIn_75_1 = null;
        String stackIn_76_2 = null;
        StringBuilder stackIn_79_1 = null;
        String stackIn_80_2 = null;
        StringBuilder stackIn_83_1 = null;
        String stackIn_84_2 = null;
        StringBuilder stackIn_87_1 = null;
        String stackIn_88_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var17_int = 0;
        RuntimeException var17 = null;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var17_intLifetime1;
        int var17_intLifetime2;
        int var18Lifetime1;
        int var18Lifetime2;
        int var19Lifetime1;
        int var24Lifetime1;
        int var24Lifetime2;
        var26 = TorChallenge.field_F ? 1 : 0;
        try {
          var19 = 0;
          var20 = 60;
          var21 = var20;
          SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
          if (param12 <= param5) {
            if (param5 > (param6 - param12)) {
              var21 = (-param5 + param6) * var20 / param12;
              var19Lifetime1 = 256 * (-param5 + param6) / param12;
              if (var26 != 0) {
                var19Lifetime1 = -1;
                var19Lifetime1 = param5 * 256 / param12;
                var21 = var20 * param5 / param12;
              }
            } else {
              var19Lifetime1 = -1;
              if (var26 != 0) {
                var19Lifetime1 = param5 * 256 / param12;
                var21 = var20 * param5 / param12;
              }
            }
          } else {
            var19Lifetime1 = param5 * 256 / param12;
            var21 = var20 * param5 / param12;
          }
          SoftwareRasterizer.fillRectangle(0, 0, 640, var21, 1);
          SoftwareRasterizer.fillRectangle(0, 479 - var21, 640, var21, 1);
          var22 = 35 / ((param7 + 3) / 59);
          SoftwareRasterizer.setClip(0, var21, 640, -var21 + 480);
          var18 = -param0[1];
          var17_int = -param0[0];
          if (var19Lifetime1 < 0) {
            param13.draw(var17_int, var18);
          }
          if (var19Lifetime1 >= 0 ||
            var26 != 0) {
            param13.drawTinted(var17_int, var18, var19Lifetime1, 1);
          }
          if (param8 != null) {
            var17_intLifetime1 = param1[0];
            var18Lifetime1 = param1[1];
            if (var19Lifetime1 >= 0) {
              param8.drawBlendedTowardColor(var17_intLifetime1, var18Lifetime1, var19Lifetime1, 1);
              if (var26 != 0) {
                param8.drawTransparent(var17_intLifetime1, var18Lifetime1);
              }
            } else {
              param8.drawTransparent(var17_intLifetime1, var18Lifetime1);
            }
          }
          var23 = 0;
          if (param15) {
            var24 = 2048 * (param5 % param3) / param3;
            var23 = CrossfadingMidiPcmStream.multiplyFixed16(1870096848, IntHashTable.field_a[var24], param14 << 16) >> 16;
          }
          var18Lifetime2 = param10[1] + var23;
          var17_intLifetime2 = param10[0];
          var24Lifetime1 = -1;
          var25 = 8;
          if (param11 <= param5 &&
            param5 <= param4 + param11) {
            var24Lifetime2 = (-param11 + param5) * 256 / param4;
            if (FieldValidationStatus.field_g == 0) {
              if (CommonInterfaceAssets.field_d == null) {
                SoundEffectPlayback.buildCharacterPreviewGlowSprites((byte) -36, var25);
                SoftwareRasterizer.setClip(0, var21, 640, 480 - var21);
              }
              CommonInterfaceAssets.field_d[OverlayLayoutState.field_b].drawAdditiveWithIntensity(-8 + var17_intLifetime2, var18Lifetime2 - 8, 256);
            }
            param9.drawBlendedTowardColor(var17_intLifetime2, var18Lifetime2, var24Lifetime2, 16777215);
          }
          if ((!(param11 <= param5) ||
            !(param5 <= param4 + param11) || var26 != 0) && (param11 <= param5)) {
            if (var19Lifetime1 < 0) {
              if (0 == FieldValidationStatus.field_g) {
                if (null == CommonInterfaceAssets.field_d) {
                  SoundEffectPlayback.buildCharacterPreviewGlowSprites((byte) -101, var25);
                  SoftwareRasterizer.setClip(0, var21, 640, 480 - var21);
                }
                CommonInterfaceAssets.field_d[OverlayLayoutState.field_b].drawAdditiveWithIntensity(-8 + var17_intLifetime2, var18Lifetime2 - 8, 256);
              }
              param9.drawTransparent(var17_intLifetime2, var18Lifetime2);
              if (var26 != 0) {
                if (0 == FieldValidationStatus.field_g) {
                  if (CommonInterfaceAssets.field_d == null) {
                    SoundEffectPlayback.buildCharacterPreviewGlowSprites((byte) -116, var25);
                    SoftwareRasterizer.setClip(0, var21, 640, -var21 + 480);
                  }
                  CommonInterfaceAssets.field_d[OverlayLayoutState.field_b].drawAdditiveWithIntensity(-8 + var17_intLifetime2, var18Lifetime2 - 8, var19Lifetime1);
                }
                param9.drawTransparentWithIntensity(var17_intLifetime2, var18Lifetime2, var19Lifetime1);
              }
            } else {
              if (0 == FieldValidationStatus.field_g) {
                if (CommonInterfaceAssets.field_d == null) {
                  SoundEffectPlayback.buildCharacterPreviewGlowSprites((byte) -116, var25);
                  SoftwareRasterizer.setClip(0, var21, 640, -var21 + 480);
                }
                CommonInterfaceAssets.field_d[OverlayLayoutState.field_b].drawAdditiveWithIntensity(-8 + var17_intLifetime2, var18Lifetime2 - 8, var19Lifetime1);
              }
              param9.drawTransparentWithIntensity(var17_intLifetime2, var18Lifetime2, var19Lifetime1);
            }
          }
          SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_67_0 = var17;
          stackIn_67_1 = new StringBuilder().append("pd.CB(");
          if (param0 == null) {
            stackIn_68_2 = "null";
          } else {
            stackIn_68_2 = "{...}";
          }
          stackIn_71_1 = ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(',');
          if (param1 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_75_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_76_2 = "null";
          } else {
            stackIn_76_2 = "{...}";
          }
          stackIn_79_1 = ((StringBuilder) (Object) stackIn_75_1).append(stackIn_76_2).append(',');
          if (param9 == null) {
            stackIn_80_2 = "null";
          } else {
            stackIn_80_2 = "{...}";
          }
          stackIn_83_1 = ((StringBuilder) (Object) stackIn_79_1).append(stackIn_80_2).append(',');
          if (param10 == null) {
            stackIn_84_2 = "null";
          } else {
            stackIn_84_2 = "{...}";
          }
          stackIn_87_1 = ((StringBuilder) (Object) stackIn_83_1).append(stackIn_84_2).append(',').append(param11).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_88_2 = "null";
          } else {
            stackIn_88_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_67_0), ((StringBuilder) (Object) stackIn_87_1).append(stackIn_88_2).append(',').append(param14).append(',').append(param15).append(')').toString());
        }
    }

    private final void drawCharacterSelectionCards(int param0) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Sprite var6 = null;
        Sprite[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var2_intLifetime3;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var5Lifetime1;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 > -57) {
            this.drawScreenBackdrop(false, -74);
          }
          var8 = 7;
          var9 = 0;
          while (3 > var9) {
            var4 = LabeledWidgetContainer.field_I[var9][2];
            var5 = LabeledWidgetContainer.field_I[var9][3];
            var2_int = LabeledWidgetContainer.field_I[var9][0];
            var3 = LabeledWidgetContainer.field_I[var9][1];
            if (var10 != 0) {
              return;
            }
            if (this.field_k.field_j != var9) {
              var7 = ValidationStatusWidget.field_cb[0];
            } else {
              var7 = ValidationStatusWidget.field_cb[1];
            }
            GzipDecoder.drawNineSlice(var7, var5, var4, (byte) 106, var3, var2_int);
            var6 = AsyncUrlDownload.field_m[var9 + 1];
            SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
            var2_int = var2_int + var8;
            var3 = var8 + var3;
            SoftwareRasterizer.intersectClip(var2_int, var3, var2_int + var4 - 2 * var8, -var8 + (var5 >> 1) + var3);
            var2_intLifetime1 = LabeledWidgetContainer.field_I[var9][0];
            var2_intLifetime1 = (-(var6.fullWidth >> 1) + var4 >> 1) + var2_intLifetime1;
            var3Lifetime1 = LabeledWidgetContainer.field_I[var9][1];
            var3Lifetime1 = ((var5 >> 1) - (var6.fullHeight >> 1) >> 1) + var3Lifetime1 + 32;
            if (var9 == 0) {
              var3Lifetime1 += 48;
              var2_intLifetime1 -= 16;
            }
            SpriteRasterEffects.drawHalfSizeAreaAveraged(var6, var2_intLifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
            var3Lifetime2 = LabeledWidgetContainer.field_I[var9][1];
            var2_intLifetime2 = LabeledWidgetContainer.field_I[var9][0];
            var7[0].drawTransparent(var2_intLifetime2, var3Lifetime2);
            var2_intLifetime2 = -var7[0].fullWidth + var4 + var2_intLifetime2;
            var7[2].drawTransparent(var2_intLifetime2, var3Lifetime2);
            var2_intLifetime3 = LabeledWidgetContainer.field_I[var9][0];
            var3Lifetime3 = TextLayout.field_d[this.screenId][3] + TextLayout.field_d[this.screenId][8];
            var5Lifetime1 = -var3Lifetime3 + (LabeledWidgetContainer.field_I[var9][1] + LabeledWidgetContainer.field_I[var9][3]);
            this.drawAnimatedCharacterPreview((byte) 42, var4, var2_intLifetime3, var5Lifetime1, var9, true, var3Lifetime3);
            var9++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.V(" + param0 + ')');
        }
    }

    private final void drawSelectedCharacterPortrait(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        Sprite var3 = null;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        Sprite var3Lifetime1;
        try {
          SoftwareRasterizer.setClip(0, 0, 640, 480);
          var2_int = 8;
          if (CommonInterfaceAssets.field_d == null) {
            SoundEffectPlayback.buildCharacterPreviewGlowSprites((byte) -24, var2_int);
          }
          var3 = CommonInterfaceAssets.field_d[OverlayLayoutState.field_b];
          var4 = 320 + (320 - var3.fullWidth) / 2;
          var5 = TextLayout.field_d[1][param0];
          var3.drawAdditiveWithIntensity(var4 - 8, -8 + var5, 256);
          var3Lifetime1 = AsyncUrlDownload.field_m[OverlayLayoutState.field_b + 1];
          var3Lifetime1.drawTransparent(var4, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.M(" + param0 + ')');
        }
    }

    private final void drawKeyframedCutsceneLayers(byte param0, int[][] param1, int param2, IndexedSprite param3, int param4, int param5, int[] param6, int[][] param7, int param8, Sprite param9, int param10, int[] param11, int param12, int param13, Sprite param14) {
        int stackIn_33_0 = 0;
        int stackIn_33_1 = 0;
        RuntimeException stackIn_83_0 = null;
        StringBuilder stackIn_83_1 = null;
        String stackIn_84_2 = null;
        StringBuilder stackIn_87_1 = null;
        String stackIn_88_2 = null;
        StringBuilder stackIn_91_1 = null;
        String stackIn_92_2 = null;
        StringBuilder stackIn_95_1 = null;
        String stackIn_96_2 = null;
        StringBuilder stackIn_99_1 = null;
        String stackIn_100_2 = null;
        StringBuilder stackIn_103_1 = null;
        String stackIn_104_2 = null;
        StringBuilder stackIn_107_1 = null;
        String stackIn_108_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var16_int = 0;
        RuntimeException var16 = null;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var16_intLifetime1;
        int var17Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var25Lifetime1;
        var27 = TorChallenge.field_F ? 1 : 0;
        try {
          var18 = 0;
          var19 = 39 / ((param0 + 31) / 60);
          var20 = 0;
          var21 = 0;
          var22 = 0;
          var23 = -1;
          if (param13 < param2 &&
            param2 < param4 + param13) {
            var22Lifetime1 = (-param13 + param2) * 256 / param4;
            if (var27 != 0) {
              if (param2 <= (param12 - param4) ||
                param12 <= param2) {
                var22Lifetime1 = -1;
                var22Lifetime1 = 256 * (param12 - param2) / param4;
              } else {
                var22Lifetime1 = 256 * (param12 - param2) / param4;
              }
            }
          } else {
            if (param2 <= (param12 - param4) ||
              param12 <= param2) {
              var22Lifetime1 = -1;
              if (var27 != 0) {
                var22Lifetime1 = 256 * (param12 - param2) / param4;
              }
            } else {
              var22Lifetime1 = 256 * (param12 - param2) / param4;
            }
          }
          if (param2 >= param4) {
            if (param2 > (param10 - param4)) {
              var21Lifetime1 = (param10 - param2) * 256 / param4;
              if (var27 != 0) {
                var21Lifetime1 = -1;
                var21Lifetime1 = param2 * 256 / param4;
              }
            } else {
              var21Lifetime1 = -1;
              if (var27 != 0) {
                var21Lifetime1 = param2 * 256 / param4;
              }
            }
          } else {
            var21Lifetime1 = param2 * 256 / param4;
          }
          var26 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (-1 + param8 <= var26))) {
            stackIn_33_0 = param2;
            stackIn_33_1 = param11[var26];
            if (var27 == 0) {
              if (stackIn_33_0 >= stackIn_33_1 &&
                param11[1 + var26] > param2) {
                var23 = var26;
              }
              var26++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_33_0 = -1;
            stackIn_33_1 = ~var23;
          }
          if (stackIn_33_0 < stackIn_33_1) {
            var23 = -1 + param8;
          }
          if (-1 + param8 <= var23) {
            var24 = param10 - param11[param8 - 1];
          }
          if (-1 + param8 > var23 ||
            var27 != 0) {
            var24 = param11[1 + var23] - param11[var23];
          }
          var17 = -param7[var23][1];
          var16_int = -param7[var23][0];
          var25 = param2 - param11[var23];
          if (var23 < param8 - 1) {
            var20 = -param7[var23 + 1][1] - var17;
            var18 = -param7[var23 + 1][0] - var16_int;
          }
          if (var24 > 0) {
            var17 = var25 * var20 / var24 + var17;
            var16_int = var18 * var25 / var24 + var16_int;
          }
          if (var24 <= 0 ||
            var27 != 0) {
            var17 = param7[var23][1];
            var16_int = param7[var23][0];
          }
          if (param3 == null) {
            if (var21Lifetime1 < 0) {
              param14.drawTransparent(var16_int, var17);
            }
            if (!(var21Lifetime1 < 0) ||
              var27 != 0) {
              param14.drawTransparentWithIntensity(var16_int, var17, var21Lifetime1);
              if (var27 != 0) {
                if (var21Lifetime1 >= 0) {
                  param3.drawTinted(var16_int, var17, var21Lifetime1, 1);
                  param3.draw(var16_int, var17);
                } else {
                  param3.draw(var16_int, var17);
                }
              }
            }} else {
            if (var21Lifetime1 >= 0) {
              param3.drawTinted(var16_int, var17, var21Lifetime1, 1);
              if (var27 != 0) {
                param3.draw(var16_int, var17);
              }
            } else {
              param3.draw(var16_int, var17);
            }
          }
          var17Lifetime1 = -param1[var23][1];
          var16_intLifetime1 = -param1[var23][0];
          var25Lifetime1 = -param11[var23] + param2;
          if ((-1 + param8) > var23) {
            var20 = -var17Lifetime1 - param1[1 + var23][1];
            var18 = -var16_intLifetime1 - param1[var23 + 1][0];
          }
          if (var24 <= 0) {
            var16_intLifetime1 = param1[var23][0];
            var17Lifetime1 = param1[var23][1];
          }
          if (var24 > 0 ||
            var27 != 0) {
            var17Lifetime1 = var17Lifetime1 + var20 * var25Lifetime1 / var24;
            var16_intLifetime1 = var16_intLifetime1 + var25Lifetime1 * var18 / var24;
          }
          var17Lifetime1 = var17Lifetime1 + param6[1];
          var16_intLifetime1 = var16_intLifetime1 + param6[0];
          if (param2 > param13 &&
            param2 < param12) {
            if (0 > var22Lifetime1) {
              param9.drawTransparent(var16_intLifetime1, var17Lifetime1);
              if (var27 == 0) {
                return;
              }
            }
            param9.drawTransparentWithIntensity(var16_intLifetime1, var17Lifetime1, var22Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var16 = decompiledCaughtException;
          stackIn_83_0 = var16;
          stackIn_83_1 = new StringBuilder().append("pd.EA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_84_2 = "null";
          } else {
            stackIn_84_2 = "{...}";
          }
          stackIn_87_1 = ((StringBuilder) (Object) stackIn_83_1).append(stackIn_84_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_88_2 = "null";
          } else {
            stackIn_88_2 = "{...}";
          }
          stackIn_91_1 = ((StringBuilder) (Object) stackIn_87_1).append(stackIn_88_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_92_2 = "null";
          } else {
            stackIn_92_2 = "{...}";
          }
          stackIn_95_1 = ((StringBuilder) (Object) stackIn_91_1).append(stackIn_92_2).append(',');
          if (param7 == null) {
            stackIn_96_2 = "null";
          } else {
            stackIn_96_2 = "{...}";
          }
          stackIn_99_1 = ((StringBuilder) (Object) stackIn_95_1).append(stackIn_96_2).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_100_2 = "null";
          } else {
            stackIn_100_2 = "{...}";
          }
          stackIn_103_1 = ((StringBuilder) (Object) stackIn_99_1).append(stackIn_100_2).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_104_2 = "null";
          } else {
            stackIn_104_2 = "{...}";
          }
          stackIn_107_1 = ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',').append(param12).append(',').append(param13).append(',');
          if (param14 == null) {
            stackIn_108_2 = "null";
          } else {
            stackIn_108_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_83_0), ((StringBuilder) (Object) stackIn_107_1).append(stackIn_108_2).append(')').toString());
        }
    }

    private final void drawAchievementsGrid(boolean param0, boolean param1) {
        int stackIn_7_0 = 0;
        int stackIn_84_0 = 0;
        int stackIn_104_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        String[] var24 = null;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var12Lifetime1;
        int var14Lifetime1;
        int var14Lifetime2;
        var28 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = RadialSelectorRenderer.isGameFeatureEnabled(104, 0) ? 1 : 0;
          var4 = BufferedSocket.field_n.length;
          if (var3_int == 0) {
            var4 = var4 - AgeValidator.getHiddenAchievementCount(25);
          }
          var5 = DebouncedFieldValidator.field_i[0].fullWidth;
          var6 = 32;
          var7 = DebouncedFieldValidator.field_i[0].fullHeight;
          var8 = 32;
          var9 = var4 / 2 + var4 % 2;
          var10 = 2;
          var11 = 2;
          var12 = 24;
          var13 = var5 * 2 + var9 * (2 * var11 + var6);
          var14 = var7 * 2 + var10 * (var8 + 2 * var11) + var12 + var11;
          var15 = -var13 + 640 >> 1;
          var16 = 124 - (var7 - 4);
          GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, var14, var13, (byte) 93, var16, var15);
          var15 = var15 + (var11 + var5);
          var16 = var16 + (var11 + var7);
          if (param0) {
            stackIn_7_0 = SavedGameUpdate.field_l;
          } else {
            stackIn_7_0 = CollectedSealAndAchievementState.field_c;
          }
          var17 = stackIn_7_0;
          var18 = 0;
          var19 = -1;
          var20 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4 <= var20))) {
            stackIn_84_0 = var17 & 1 << var20;
            if (var28 == 0) {
              boolean decompiledFrameRemainder0 = true;
              if (stackIn_84_0 == 0) {
                decompiledFrameRemainder0 = !(param0);
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameRemainder0 = (!(ConnectionAndVolumeSupport.isFeatureGatedAchievement(var20, (byte) 119)) ||
                  var3_int != 0))) {
                  if (ResizableModalDialog.isAchievementAvailableWithoutMembership(var20, 5)) {
                    WeightedLruCache.field_b.drawQuarterSize(var15, var16);
                  } else if (0 < UiComponent.field_o) {
                    WeightedLruCache.field_b.drawQuarterSize(var15, var16);
                  } else {
                    LoginMethodPreference.field_c.drawQuarterSize(var15, var16);
                  }
                }
              } else {
                ArchiveIndex.field_j[var20].drawQuarterSize(var15, var16);
              }
              if (decompiledFrameRemainder0) {
                if (var15 <= ConfirmedEmailAvailabilityValidator.field_u &&
                  36 + var15 >= ConfirmedEmailAvailabilityValidator.field_u &&
                  MarkedSliderRenderer.field_d >= var16 &&
                  var16 + 36 >= MarkedSliderRenderer.field_d) {
                  var19 = var20;
                  SoftwareRasterizer.drawRoundedRectangleOutline(var15 - 2, -2 + var16, 36, 36, 6, 8421504);
                }
                if (this.field_g >= var15 &&
                  var15 + 32 >= this.field_g &&
                  var16 <= this.field_j &&
                  this.field_j <= 32 + var16) {
                  this.field_g = -1;
                  if (~var20 != ~this.field_b) {
                    this.field_b = var20;
                  } else {
                    this.field_b = -1;
                  }
                }
                if (~var20 == ~this.field_b) {
                  SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var15, var16 - 2, 36, 36, 6, 1);
                }
                var18++;
                if (var18 != var9) {
                  var15 = var15 + (2 * var11 + var6);
                } else {
                  var16 = var16 + (var11 * 2 + var8);
                  var15 = var11 + (640 - var13 >> 1) + var5;
                  if (var4 % 2 == 1) {
                    var15 = var15 + (var6 / 2 + var11);
                  }
                }
              }
              var20++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            var20 = 2 + var12;
            stackIn_84_0 = param1 ? 1 : 0;
          }
          if (stackIn_84_0 != 1) {
            return;
          }
          var21 = 227 + (var20 << 1);
          var6Lifetime1 = 128;
          var22 = 8;
          var8Lifetime1 = 128;
          var13 = var22 + (3 * var6Lifetime1 + var5 * 2);
          var14Lifetime1 = var8Lifetime1 + var7 * 2;
          if (EnemyIndexAndChatSupport.field_b == 3) {
            var13 += 10;
          }
          var16 = var21 - var7;
          var15 = -var13 + 640 >> 1;
          GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, var14Lifetime1, var13, (byte) -66, var16, var15);
          if (0 <= this.field_b) {
            var19 = this.field_b;
          }
          if (var19 == -1) {
            ArchiveIndex.field_x.drawCentred(EmailLoginCredentials.field_c, 320, -var7 + (var14Lifetime1 / 2 + var21 - (var20 - 18)), 0, -1);
            if (!GameClientBase.isOfflineMode(-99)) {
              return;
            }
            SecondaryNodeDequeIterator.field_e.drawCentred(ArchiveAndInterfaceSupport.field_e, 320, SecondaryNodeDequeIterator.field_e.field_x + (var21 - (-(var14Lifetime1 / 2) + var7) + 2), 0, -1);
            if (var28 == 0) {
              return;
            }
          }
          stackIn_104_0 = (0 == (1 << var19 & var17)) ? 0 : 1;
          var23 = stackIn_104_0;
          var8Lifetime2 = 32;
          var15 = 640 - var13 >> 1;
          var6Lifetime2 = 32;
          var16 = 124 - var7;
          var14Lifetime2 = var11 + 18 + var10 * (2 * var11 + var8Lifetime2) + var7;
          var13 = 2 * var5 + var9 * (2 * var11 + var6Lifetime2);
          var6Lifetime3 = 128;
          if (var23 == 0) {
            ArchiveIndex.field_x.drawCentred(IntrusiveNode.field_a, 320, 4 + (var14Lifetime2 + var16), 0, -1);
          }
          if (var23 != 0 ||
            var28 != 0) {
            ArchiveIndex.field_x.drawCentred(ViewportSizingController.field_p, 320, var14Lifetime2 + var16 + 4, 0, -1);
          }
          var15 = var15 + var5;
          var8Lifetime3 = 128;
          var16 = var21;
          var21 += 18;
          if (var23 == 0) {
            if (!ResizableModalDialog.isAchievementAvailableWithoutMembership(var19, 5)) {
              if (UiComponent.field_o > 0) {
                WeightedLruCache.field_b.drawTransparent(var15, var16);
                if (var28 != 0) {
                  LoginMethodPreference.field_c.drawTransparent(var15, var16);
                  WeightedLruCache.field_b.drawTransparent(var15, var16);
                  ArchiveIndex.field_j[var19].drawTransparent(var15, var16);
                }
              } else {
                LoginMethodPreference.field_c.drawTransparent(var15, var16);
                if (var28 != 0) {
                  WeightedLruCache.field_b.drawTransparent(var15, var16);
                  ArchiveIndex.field_j[var19].drawTransparent(var15, var16);
                }
              }
            } else {
              WeightedLruCache.field_b.drawTransparent(var15, var16);
              if (var28 != 0) {
                ArchiveIndex.field_j[var19].drawTransparent(var15, var16);
              }
            }
          } else {
            ArchiveIndex.field_j[var19].drawTransparent(var15, var16);
          }
          var24 = new String[16];
          var13 = 2 * var6Lifetime3;
          if (EnemyIndexAndChatSupport.field_b == 3) {
            var13 += 10;
          }
          var25 = SecondaryNodeDequeIterator.field_e.wrapText(IndexedSpriteState.field_j[var19], new int[]{var13}, var24);
          var15 = var22 + (var6Lifetime3 + var15);
          ArchiveIndex.field_x.drawString(BufferedSocket.field_n[var19], var15, var21, 0, -1);
          var21 = var21 + var20;
          var12Lifetime1 = SecondaryNodeDequeIterator.field_e.field_x + SecondaryNodeDequeIterator.field_e.field_K;
          var20 = var12Lifetime1 + 2;
          var26 = 0;
          do {
            if (var26 >= var25) {
              var26 = 2;
              break;
            }
            SecondaryNodeDequeIterator.field_e.drawString(var24[var26], var15, var21, 0, -1);
            var21 = var21 + var20;
            var26++;
          } while (var28 == 0);
          var27 = var25;
          do {
            if (var26 <= var27) {
              var21 = var21 + (var20 >> 1);
              SecondaryNodeDequeIterator.field_e.drawString(CommonInterfaceAssets.field_a + 100 * StrongCacheEntry.field_w[var19], var15, var21, 0, -1);
              var21 = var21 + (var20 + (var20 >> 1));
              SecondaryNodeDequeIterator.field_e.drawString(HuffmanDecoder.field_c, var15, var21, 0, -1);
              var15 = var15 + SecondaryNodeDequeIterator.field_e.stringWidth(HuffmanDecoder.field_c);
              var16 = -(RankingBufferAndRotationSupport.field_b.fullHeight - SecondaryNodeDequeIterator.field_e.field_x >> 1) - SecondaryNodeDequeIterator.field_e.field_x + var21;
              break;
            }
            var21 = var21 + var20;
            var27++;
          } while (var28 == 0);
          var27 = 0;
          while (true) {
            if (var27 >= StrongCacheEntry.field_w[var19]) {
              return;
            }
            RankingBufferAndRotationSupport.field_b.drawTransparent(var15, var16);
            var15 = var15 + RankingBufferAndRotationSupport.field_b.storedWidth / 3;
            var27++;
            if (var28 != 0) {
              return;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.IA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void initializeCharacterPreviews(boolean param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameCompleted0 = true;
          var2_int = CommonInterfaceAssets.field_c;
          if (!NumericLoginCredentials.field_f) {
            ResourceArchive.field_n = new LevelEntity[3];
            NumericLoginCredentials.field_f = true;
            CollectedSealAndAchievementState.field_a = new Sprite[3];
            var3 = 0;
            while (var3 < 3) {
              CommonInterfaceAssets.field_c = var3;
              ResourceArchive.field_n[var3] = new LevelEntity(0, 0, 0, 0);
              CollectedSealAndAchievementState.field_a[var3] = new Sprite(192, 192);
              var3++;
              if (var4 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              CommonInterfaceAssets.field_c = var2_int;
            }
          }
          if (param0) {
            this.activateMenuOption(false, 56, 88);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.W(" + param0 + ')');
        }
    }

    private final void updateTimedCharacterPreview(byte param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3Lifetime1;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = AccountServiceResult.field_k % 1050;
          var3 = var2_int / 350;
          LevelSelectionAndSoundState.field_j = -var3 + LoginAndHighscoreState.field_c;
          if (LevelSelectionAndSoundState.field_j < 0) {
            LevelSelectionAndSoundState.field_j = 3 + LevelSelectionAndSoundState.field_j;
          }
          var3Lifetime1 = 0;
          while (var3Lifetime1 < 3) {
            if (var4 != 0) {
              return;
            }
            if (null != ResourceArchive.field_n[var3Lifetime1]) {
              ResourceArchive.field_n[var3Lifetime1].field_kb = 0;
            }
            var3Lifetime1++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.JA(" + param0 + ')');
        }
    }

    final static String getLoginAccountPrefill(byte param0) {
        String var1 = null;
        RuntimeException var1_ref = null;
        String stackIn_16_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 6) {
            GameScreen.getLoginAccountPrefill((byte) 117);
          }
          var1 = "";
          if (null != MidiPcmStream.field_O) {
            var1 = MidiPcmStream.field_O.getAccountIdentifier((byte) -39);
          }
          if (0 == var1.length()) {
            var1 = ResourceArchive.getCachedPlayerName((byte) -116);
          }
          if (var1.length() == 0) {
            var1 = RankingAndTowerRenderState.field_i;
          }
          stackIn_16_0 = var1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1_ref), "pd.S(" + param0 + ')');
        }
    }

    private final void updateScheduledCharacterPreview(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4Lifetime1;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = this.getTotalPreviewCycleTicks((byte) 37);
          var3 = this.getPreviewColumnStartTick(0, (byte) 25);
          var4 = this.findTimedPreviewEntry(0, var2_int, (byte) -27, var3);
          LevelSelectionAndSoundState.field_j = -var4 + LoginAndHighscoreState.field_c;
          if (0 > LevelSelectionAndSoundState.field_j) {
            LevelSelectionAndSoundState.field_j = 3 + LevelSelectionAndSoundState.field_j;
          }
          var4Lifetime1 = 0;
          var5 = -77 % ((param0 - 15) / 35);
          while (3 > var4Lifetime1) {
            if (null != ResourceArchive.field_n[var4Lifetime1]) {
              ResourceArchive.field_n[var4Lifetime1].field_kb = 0;
            }
            var4Lifetime1++;
            if (var6 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.DB(" + param0 + ')');
        }
    }

    private final void handleMenuNavigation(boolean param0) {
        int stackIn_61_0 = 0;
        int stackIn_65_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var4Lifetime1;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          if (this.screenId == 2 &&
            !GameClientBase.isOfflineMode(-91)) {
            if (ModalDialog.field_J == 96) {
              boolean decompiledSharedTail0 = !(this.field_k.field_j <= 0);
              if (!decompiledSharedTail0) {
                this.field_k.selectOption(-127, 2);
                decompiledSharedTail0 = (var6 != 0);
              }
              if ((decompiledSharedTail0) &&
                (3 != this.field_k.field_j)) {
                this.field_k.selectOption(-124, -1 + this.field_k.field_j);
              }
            }
            if (97 == ModalDialog.field_J) {
              if (this.field_k.field_j >= 2) {
                if (this.field_k.field_j == 2) {
                  this.field_k.selectOption(-127, 0);
                  if (var6 != 0) {
                    this.field_k.selectOption(-123, 1 + this.field_k.field_j);
                  }
                }
              } else {
                this.field_k.selectOption(-123, 1 + this.field_k.field_j);
              }
            }
            if (ModalDialog.field_J == 99) {
              if (!(this.field_k.field_j >= 0) ||
                !(this.field_k.field_j <= 2)) {
                this.field_k.selectOption(-121, BenefitsButtonHighlight.field_b);
                if (var6 != 0) {
                  this.field_k.selectOption(-121, 3);
                }
              } else {
                this.field_k.selectOption(-121, 3);
              }
            }
            if (ModalDialog.field_J == 98) {
              if (this.field_k.field_j == 3) {
                this.field_k.selectOption(-121, BenefitsButtonHighlight.field_b);
                if (var6 != 0) {
                  this.field_k.selectOption(-124, 3);
                }
              } else {
                this.field_k.selectOption(-124, 3);
              }
            }
            this.field_k.captureCurrentKey(0);
            return;
          }
          if (3 == this.screenId) {
            stackIn_61_0 = (TextFieldValidator.field_j != 0) ? 0 : 1;
            var2_int = stackIn_61_0;
            stackIn_65_0 = (~TextFieldValidator.field_j != ~(ClientTimingAndPlayback.field_b.length - 1)) ? 0 : 1;
            var3 = stackIn_65_0;
            if ((var2_int != 0 ||
              var3 != 0) && (ModalDialog.field_J == 96 ||
              ModalDialog.field_J == 97)) {
              this.field_k.handleHorizontalNavigation(0);
              if (var2_int == 0 ||
                this.field_k.field_j != 0) {
                if (var3 == 0 ||
                  2 != this.field_k.field_j) {
                  this.field_k.captureCurrentKey(0);
                  if (var6 == 0) {
                    return;
                  }
                }
                this.field_k.handleHorizontalNavigation(0);
                if (var6 == 0) {
                  return;
                }
              }
              this.field_k.handleHorizontalNavigation(0);
              return;
            }
            this.field_k.handleHorizontalNavigation(0);
            return;
          }
          var2_int = TextLayout.field_d[this.screenId][20];
          if (var2_int >= 0) {
            var2_int = TextLayout.field_d[GameConnectionState.field_b][20];
          }
          if (var2_int < 0) {
            if (param0) {
              this.pulseMenuIconPalettes(-105, false);
            }
            var3 = TextLayout.field_d[this.screenId][0];
            if (var3 == 1) {
              this.field_k.handleHorizontalNavigation(0);
              if (TourAndOverlayState.field_d != 96 &&
                TourAndOverlayState.field_d != 97) {
                return;
              }
              do {
                if (this.isMenuOptionEnabled(this.field_k.field_j, (byte) -115)) {
                  return;
                }
                this.field_k.handleHorizontalNavigation(0);
              } while (var6 == 0);
              return;
            }
            if (0 != var3) {
              this.field_k.handleVerticalNavigation(15275);
              if (ModalDialog.field_J != 98 &&
                99 != ModalDialog.field_J) {
                return;
              }
              do {
                if (this.isMenuOptionEnabled(this.field_k.field_j, (byte) 25)) {
                  return;
                }
                this.field_k.handleVerticalNavigation(15275);
              } while (var6 == 0);
              return;
            }
            this.field_k.handleVerticalNavigation(15275);
            if (TourAndOverlayState.field_d != 98 &&
              TourAndOverlayState.field_d != 99) {
              return;
            }
            do {
              if (this.isMenuOptionEnabled(this.field_k.field_j, (byte) -9)) {
                return;
              }
              this.field_k.handleVerticalNavigation(15275);
            } while (var6 == 0);
            return;
          }
          if (ModalDialog.field_J >= 0 && (this.screenId == 10 ||
            this.screenId == 8)) {
            TourAndOverlayState.field_d = ModalDialog.field_J;
          }
          if ((8 == this.screenId ||
            9 == this.screenId) &&
            GameConnectionState.field_b != this.screenId) {
            return;
          }
          if (this.screenId == 10) {
            if (~GameConnectionState.field_b != ~this.screenId) {
              return;
            }
            if (TourAndOverlayState.field_d == 96 ||
              97 == TourAndOverlayState.field_d) {
              GameConnectionState.field_b = var2_int;
              return;
            }
          }
          if (11 == this.screenId) {
            if (~GameConnectionState.field_b != ~this.screenId) {
              return;
            }
            if (TourAndOverlayState.field_d == 98 ||
              TourAndOverlayState.field_d == 99) {
              GameConnectionState.field_b = var2_int;
              GameApplet.screens[10].field_k.handleVerticalNavigation(15275);
              if (GameApplet.screens[10].field_k.field_j >= 0 &&
                !IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][GameApplet.screens[10].field_k.field_j]) {
                var3 = LevelSelectionAndSoundState.getHighestAvailableTower(94);
                GameApplet.screens[10].field_k.field_j = var3;
              }
              TourAndOverlayState.field_d = -1;
              return;
            }
          }
          var3 = 0;
          if (TourAndOverlayState.field_d == 80) {
            var3 = 1;
          }
          if (this.screenId == 8 &&
            TourAndOverlayState.field_d == 99) {
            var3 = 1;
          }
          if (this.screenId == 9 &&
            TourAndOverlayState.field_d == 98) {
            var3 = 1;
          }
          if (this.screenId == 10) {
            var4 = LevelSelectionAndSoundState.getHighestAvailableTower(110);
            if (TourAndOverlayState.field_d == 99 &&
              ~var4 == ~this.field_k.field_j) {
              var3 = 1;
            }
          }
          if (var3 != 0) {
            TourAndOverlayState.field_d = -1;
            GameConnectionState.field_b = var2_int;
            return;
          }
          var4Lifetime1 = TextLayout.field_d[GameConnectionState.field_b][0];
          if (var4Lifetime1 == 1 && (TourAndOverlayState.field_d == 96 ||
            TourAndOverlayState.field_d == 97)) {
            this.field_k.handleHorizontalNavigation(0);
            TourAndOverlayState.field_d = -1;
          }
          if (var4Lifetime1 == 0 && (98 == TourAndOverlayState.field_d ||
            TourAndOverlayState.field_d == 99)) {
            this.field_k.handleVerticalNavigation(15275);
            TourAndOverlayState.field_d = -1;
          }
          if (GameConnectionState.field_b == 10 &&
            this.field_k.field_j >= 0 &&
            !IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][this.field_k.field_j]) {
            var5 = LevelSelectionAndSoundState.getHighestAvailableTower(93);
            this.field_k.field_j = var5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.EB(" + param0 + ')');
        }
    }

    private final void drawCutscene(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        IndexedSprite var3 = null;
        Sprite var4 = null;
        int var5 = 0;
        Sprite var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var14 = 0;
        int var15 = 0;
        int[][] var16 = null;
        int[] var17 = null;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        Sprite var23 = null;
        int[] var24 = null;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int[][] var30 = null;
        int var31 = 0;
        int var32 = 0;
        IndexedSprite var3Lifetime1;
        Sprite var6Lifetime1;
        int[] var12Lifetime1;
        int[] var13Lifetime1;
        int[][] var16Lifetime1;
        int[] var17Lifetime1;
        IndexedSprite var3Lifetime2;
        IndexedSprite var3Lifetime3;
        Sprite var6Lifetime2;
        int[] var12Lifetime2;
        int[] var12Lifetime3;
        int[] var13Lifetime2;
        int[][] var16Lifetime2;
        int[] var17Lifetime2;
        int var2_intLifetime1;
        int var5Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var15Lifetime1;
        int var19Lifetime1;
        int var20Lifetime1;
        int var2_intLifetime2;
        int var5Lifetime2;
        int var7Lifetime2;
        int var8Lifetime2;
        int var9Lifetime2;
        int var10Lifetime2;
        int var11Lifetime2;
        var32 = TorChallenge.field_F ? 1 : 0;
        try {
          var14 = -99 / ((param0 + 30) / 59);
          if (RandomAccessCacheFile.field_e <= 0) {
            SoftwareRasterizer.clearRaster();
            return;
          }
          if (FieldValidationStatus.field_g != 0) {
            if (FieldValidationStatus.field_g != 2 &&
              FieldValidationStatus.field_g != 1) {
              if (FieldValidationStatus.field_g != 4) {
                if (FieldValidationStatus.field_g == 3) {
                  var2_int = 1 + TowerEntityAndLevelState.field_e;
                  var18 = var2_int / 2 - 1;
                  var5 = 15245826;
                  var3 = FullscreenFocusCanvas.field_e;
                  var9 = 50;
                  var6 = EmailAndAppletSupport.field_f[var18 + 1];
                  var8 = 50;
                  var10 = 100;
                  var11 = RandomAccessCacheFile.field_e;
                  var13 = PointerAndTowerProjectionSupport.field_a[var18];
                  var12 = GameClientBase.field_y;
                  var7 = 350;
                  this.drawLetterboxedCutsceneLayers(var12, (int[]) null, var5, 0, var10, var11, var7, (byte) 110, (Sprite) null, var6, var13, var9, var8, var3, 0, false);
                  this.drawTimedCutsceneStatusPanel(var2_int, (byte) -10, false, 5);
                  if (var32 == 0) {
                    return;
                  }
                }
                if (FieldValidationStatus.field_g == 5) {
                  var2_int = TowerEntityAndLevelState.field_e;
                  this.drawTimedCutsceneStatusPanel(var2_int, (byte) 88, true, 2);
                  if (var32 == 0) {
                    return;
                  }
                }
                if (FieldValidationStatus.field_g != 6) {
                  if (FieldValidationStatus.field_g != 7) {
                    return;
                  }
                  var3Lifetime2 = HealthIconAndSpriteBuffers.field_b;
                  var5 = 6831816;
                  var31 = CommonInterfaceAssets.field_c;
                  var7 = 800;
                  var12Lifetime2 = DelayedGamePacket.field_n;
                  var24 = InterfaceAndGamePacketState.field_g;
                  var13 = AchievementAndSavedProgressSupport.field_f[var31];
                  var11 = RandomAccessCacheFile.field_e;
                  var6 = BenefitsAndVictoryAssets.field_a[var31 + 1];
                  var21 = 25;
                  var22 = 200;
                  var23 = BenefitsAndVictoryAssets.field_a[4];
                  var8 = 50;
                  var9Lifetime2 = 50;
                  var10Lifetime2 = 50;
                  this.drawLetterboxedCutsceneLayers(var12Lifetime2, var24, var5, var22, var10Lifetime2, var11, var7, (byte) 127, var23, var6, var13, var9Lifetime2, var8, var3Lifetime2, var21, true);
                  var27 = 200;
                  var28 = 600;
                  var29 = 50;
                  this.drawCutsceneTextPanel(var27, var29, (byte) 85, var11, var28);
                  if (var32 == 0) {
                    return;
                  }
                }
                var2_int = TowerEntityAndLevelState.field_e;
                var6 = Bzip2State.field_w[1 + OverlayLayoutState.field_b];
                var12Lifetime3 = AchievementAndSoundSupport.field_a;
                var25 = 0;
                var17 = LocalizedClientText.field_a;
                var3Lifetime3 = WeightedCacheEntry.field_t;
                var13 = DualLinkNodeDeque.field_j[OverlayLayoutState.field_b];
                var7 = 450;
                var20 = 425;
                var11 = RandomAccessCacheFile.field_e;
                var26 = 350;
                var16 = WhirlpoolHasher.field_j;
                var5 = 6831816;
                var19 = 25;
                var8 = 50;
                this.drawCutsceneLayersWithShrinkingSprite((Sprite) null, var12Lifetime3, var25, var8, var3Lifetime3, var5, (int[]) null, var7, var6, 0, var11, var13, (byte) -116, false, 0, var26);
                this.drawTimedCutsceneStatusPanel(var2_int, (byte) 126, false, 4);
                if (var32 == 0) {
                  return;
                }
              }
              var2_int = TowerEntityAndLevelState.field_e;
              this.drawTimedCutsceneStatusPanel(var2_int, (byte) -66, true, 0);
              if (var32 == 0) {
                return;
              }
            }
            var2_intLifetime2 = TowerEntityAndLevelState.field_e + 1;
            if (FieldValidationStatus.field_g == 2) {
              var2_intLifetime2 = DraggableWidgetContainer.field_J;
            }
            var19Lifetime1 = 0;
            var7Lifetime2 = 450;
            var13Lifetime2 = NoticeAndArchiveSupport.field_d;
            var16Lifetime2 = NoticeAndArchiveSupport.field_h;
            var4 = SavedGameLoadRequest.field_p[1];
            var8Lifetime2 = 50;
            var6Lifetime2 = SavedGameLoadRequest.field_p[0];
            var20Lifetime1 = 450;
            var5Lifetime2 = -1;
            var30 = TowerProjectionAndSpriteState.field_a;
            var17Lifetime2 = SoundCache.field_c;
            var15 = 2;
            if (ReflectionCheckRequest.field_x) {
              var2_intLifetime2 = var2_intLifetime2 - 6 << 1;
            }
            var11Lifetime2 = RandomAccessCacheFile.field_e;
            this.drawKeyframedCutsceneLayers((byte) 68, var30, var11Lifetime2, (IndexedSprite) null, var8Lifetime2, var5Lifetime2, var13Lifetime2, var16Lifetime2, var15, var6Lifetime2, var7Lifetime2, var17Lifetime2, var20Lifetime1, var19Lifetime1, var4);
            this.drawTimedCutsceneStatusPanel(var2_intLifetime2, (byte) 0, false, 1);
            if (var32 == 0) {
              return;
            }
          }
          var2_intLifetime1 = TowerEntityAndLevelState.field_e;
          var8Lifetime1 = 50;
          var9Lifetime1 = 50;
          var11Lifetime1 = RandomAccessCacheFile.field_e;
          var13Lifetime1 = WeightedLruCache.field_h[OverlayLayoutState.field_b];
          var17Lifetime1 = SoundCache.field_c;
          var12Lifetime1 = ArchiveRequest.field_q;
          var10Lifetime1 = 100;
          var6Lifetime1 = AsyncUrlDownload.field_m[OverlayLayoutState.field_b + 1];
          var5Lifetime1 = 15245826;
          var15Lifetime1 = 2;
          var3Lifetime1 = InterfaceAndGamePacketState.field_c;
          var16Lifetime1 = NoticeAndArchiveSupport.field_h;
          var7Lifetime1 = 250;
          this.drawLetterboxedCutsceneLayers(var12Lifetime1, (int[]) null, var5Lifetime1, 0, var10Lifetime1, var11Lifetime1, var7Lifetime1, (byte) -64, (Sprite) null, var6Lifetime1, var13Lifetime1, var9Lifetime1, var8Lifetime1, var3Lifetime1, 0, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.K(" + param0 + ')');
        }
    }

    final void drawGameScreen(int param0) {
        BitmapFont stackIn_85_0 = null;
        boolean stackIn_85_1 = false;
        int stackIn_85_2 = 0;
        boolean stackIn_86_3 = false;
        boolean stackIn_90_4 = false;
        BitmapFont stackIn_97_0 = null;
        int stackIn_97_1 = 0;
        boolean stackIn_98_2 = false;
        boolean stackIn_102_3 = false;
        BitmapFont stackIn_109_0 = null;
        boolean stackIn_109_1 = false;
        boolean stackIn_110_2 = false;
        boolean stackIn_114_3 = false;
        BitmapFont stackIn_121_0 = null;
        boolean stackIn_121_1 = false;
        int stackIn_121_2 = 0;
        boolean stackIn_122_3 = false;
        boolean stackIn_126_4 = false;
        BitmapFont stackIn_129_0 = null;
        int stackIn_129_1 = 0;
        boolean stackIn_130_2 = false;
        boolean stackIn_134_3 = false;
        BitmapFont stackIn_137_0 = null;
        boolean stackIn_137_1 = false;
        boolean stackIn_138_2 = false;
        boolean stackIn_142_3 = false;
        int stackIn_165_0 = 0;
        boolean stackIn_178_0 = false;
        int stackIn_186_1 = 0;
        int stackIn_186_2 = 0;
        Object stackIn_187_0;
        boolean stackIn_187_3;
        boolean stackIn_201_0 = false;
        int stackIn_211_1 = 0;
        int stackIn_211_2 = 0;
        boolean stackIn_212_3 = false;
        int stackIn_218_1 = 0;
        int stackIn_218_2 = 0;
        Object stackIn_219_0;
        boolean stackIn_219_3;
        int stackIn_222_0 = 0;
        int stackIn_224_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_177_0;
        boolean stackOut_200_0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3_int = 0;
        String var3 = null;
        int var4_int = 0;
        long var4 = 0L;
        int var5 = 0;
        int var6_int = 0;
        long var6 = 0L;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var2_intLifetime1;
        int var3_intLifetime1;
        int var4_intLifetime1;
        int var5Lifetime1;
        int var2_intLifetime2;
        int var3_intLifetime2;
        int var3_intLifetime3;
        int var3_intLifetime4;
        int var3_intLifetime1Lifetime1;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          this.drawScreenBackdrop(false, this.screenId);
          if (this.screenId != 10 ||
            this.screenId == 10 &&
            ChecksumAndOverlayState.field_e) {
            SpriteAndPanelRenderSupport.drawSlidingMenuTitlePanel(this.screenId, EmailLoginCredentials.field_d, TowerAndBossState.field_b, -111, LevelSelectionAndSoundState.field_g);
          }
          boolean decompiledFrameRemainder1 = true;
          if (!ChecksumAndOverlayState.field_e) {
            if (this.screenId != 2) {
              if (this.screenId == 3) {
                this.drawInstructionsPage(10);
                decompiledFrameRemainder1 = (var11 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (this.screenId == 4) {
                  this.drawAchievementsGrid(false, true);
                  decompiledFrameRemainder1 = (var11 != 0);
                }
                if (decompiledFrameRemainder1) {
                  if (this.screenId != 5) {
                    if (6 != this.screenId) {
                      if (this.screenId != 7) {
                        if (this.screenId != 10) {
                          if (this.screenId == 8) {
                            this.drawCharacterSelectionCards(-96);
                            decompiledFrameRemainder1 = (var11 != 0);
                          }
                          if (decompiledFrameRemainder1) {
                            if (this.screenId == 0) {
                              DropTargetWidgetContainer.drawCharacterPreviewPair(true);
                              this.drawMenuFrameWithOptionalHighlight(323, 151, -1, 348, 148, false, GzipDecoder.field_a);
                              decompiledFrameRemainder1 = (var11 != 0);
                            }
                            if (decompiledFrameRemainder1) {
                              if (this.screenId != 1) {
                                if ((12 != this.screenId) &&
                                  (decompiledFrameRemainder1 = (13 == this.screenId ||
                                  15 == this.screenId))) {
                                  this.drawCutscene((byte) -119);
                                  decompiledFrameRemainder1 = (HighscoreSubmission.field_m != null);
                                  if (decompiledFrameRemainder1) {
                                    HighscoreSubmission.field_m.drawAchievementNotification((byte) -118);
                                    decompiledFrameRemainder1 = (var11 != 0);
                                  }
                                }
                                if (decompiledFrameRemainder1) {
                                  ClientException.drawStorySequenceFrame((byte) 68);
                                  decompiledFrameRemainder1 = (var11 != 0);
                                }
                              }
                              if (decompiledFrameRemainder1) {
                                var2_int = TextLayout.field_d[1][1];
                                var3_int = TextLayout.field_d[1][3];
                                var4_int = -var2_int + TextLayout.field_d[1][2];
                                var5 = -var3_int + TextLayout.field_d[1][4];
                                if (UiComponent.field_o > 0 &&
                                  ClientTimingAndPlayback.isPlatformFullscreenAvailable((byte) -119, ArchiveRequest.field_u)) {
                                  var5 = var5 * 7 / 6;
                                }
                                var3_int = -GzipDecoder.field_a[0].fullHeight + var3_int;
                                var2_int = var2_int - GzipDecoder.field_a[0].fullWidth;
                                var5 = 2 * GzipDecoder.field_a[0].fullHeight + var5;
                                var4_int = var4_int + GzipDecoder.field_a[0].fullWidth * 2;
                                this.drawMenuFrameWithOptionalHighlight(var5, var2_int, 192, var4_int, var3_int, false, GzipDecoder.field_a);
                                decompiledFrameRemainder1 = (var11 != 0);
                              }
                            }
                          }
                        }
                        if (decompiledFrameRemainder1) {
                          this.drawMenuOptionPanel(0, 0, 0, param0 ^ -1014667189);
                          decompiledFrameRemainder1 = (var11 != 0);
                        }
                      }
                      if (decompiledFrameRemainder1) {
                        IntrusiveDeque.drawMembershipBenefits(false);
                        return;
                      }
                    }
                    if (decompiledFrameRemainder1) {
                      var2_intLifetime2 = ArchiveIndex.field_x.stringWidth(InterfaceAndGamePacketState.field_e);
                      stackIn_85_0 = ArchiveIndex.field_x;
                      stackIn_85_1 = false;
                      stackIn_85_2 = 8586514;
                      stackIn_86_3 = (ArchiveIndex.field_o != 0);
                      stackIn_90_4 = (SavedGameUpdate.field_l != 0);
                      var3_intLifetime2 = ((BitmapFont) (Object) stackIn_85_0).stringWidth(ModalDialogHost.getSaveResultsLoginPrompt(stackIn_85_1, stackIn_85_2, stackIn_86_3, stackIn_90_4));
                      if (var3_intLifetime2 > var2_intLifetime2) {
                        var2_intLifetime2 = var3_intLifetime2;
                      }
                      stackIn_97_0 = ArchiveIndex.field_x;
                      stackIn_97_1 = 96;
                      stackIn_98_2 = (SavedGameUpdate.field_l != 0);
                      stackIn_102_3 = (ArchiveIndex.field_o != 0);
                      var3_intLifetime3 = ((BitmapFont) (Object) stackIn_97_0).stringWidth(MenuFontResources.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_97_1, stackIn_98_2, stackIn_102_3, false));
                      if (var3_intLifetime3 > var2_intLifetime2) {
                        var2_intLifetime2 = var3_intLifetime3;
                      }
                      stackIn_109_0 = ArchiveIndex.field_x;
                      stackIn_109_1 = false;
                      stackIn_110_2 = (0 != ArchiveIndex.field_o);
                      stackIn_114_3 = (SavedGameUpdate.field_l != 0);
                      var3_intLifetime4 = ((BitmapFont) (Object) stackIn_109_0).stringWidth(ArchiveNetworkClient.getDiscardResultsPromptEnding(stackIn_109_1, stackIn_110_2, stackIn_114_3, false));
                      if (var3_intLifetime4 > var2_intLifetime2) {
                        var2_intLifetime2 = var3_intLifetime4;
                      }
                      var4_intLifetime1 = 73;
                      var5Lifetime1 = 148;
                      var6_int = 504;
                      if (var2_intLifetime2 > var6_int) {
                        var6_int = 8 + var2_intLifetime2 + GzipDecoder.field_a[0].fullWidth * 2;
                        var4_intLifetime1 = 640 - var6_int >> 1;
                      }
                      var7 = 259;
                      this.drawMenuFrameWithOptionalHighlight(var7, var4_intLifetime1, -1, var6_int, var5Lifetime1, false, GzipDecoder.field_a);
                      var8 = 208;
                      var9 = 28;
                      var10 = 0;
                      ArchiveIndex.field_x.drawCentred(InterfaceAndGamePacketState.field_e, 320, var8, var10, -1);
                      stackIn_121_0 = ArchiveIndex.field_x;
                      stackIn_121_1 = false;
                      stackIn_121_2 = 8586514;
                      stackIn_122_3 = (ArchiveIndex.field_o != 0);
                      stackIn_126_4 = (SavedGameUpdate.field_l != 0);
                      ((BitmapFont) (Object) stackIn_121_0).drawCentred(ModalDialogHost.getSaveResultsLoginPrompt(stackIn_121_1, stackIn_121_2, stackIn_122_3, stackIn_126_4), 320, var9 + var8, var10, -1);
                      stackIn_129_0 = ArchiveIndex.field_x;
                      stackIn_129_1 = -15;
                      stackIn_130_2 = (SavedGameUpdate.field_l != 0);
                      stackIn_134_3 = (ArchiveIndex.field_o != 0);
                      ((BitmapFont) (Object) stackIn_129_0).drawCentred(MenuFontResources.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_129_1, stackIn_130_2, stackIn_134_3, false), 320, -18 + 2 * var9 + (var8 + 63), var10, -1);
                      stackIn_137_0 = ArchiveIndex.field_x;
                      stackIn_137_1 = false;
                      stackIn_138_2 = (ArchiveIndex.field_o != 0);
                      stackIn_142_3 = (0 != SavedGameUpdate.field_l);
                      ((BitmapFont) (Object) stackIn_137_0).drawCentred(ArchiveNetworkClient.getDiscardResultsPromptEnding(stackIn_137_1, stackIn_138_2, stackIn_142_3, false), 320, 108 + var9 * 2 + (var8 + 18), var10, -1);
                      decompiledFrameRemainder1 = (var11 != 0);
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    this.drawAchievementsGrid(true, true);
                    if (var11 != 0) {
                      this.drawHighscoreTables(param0 - 1014667111);
                      if (this.screenId == 8 ||
                        this.screenId == 10) {
                        this.drawCharacterSelectionTransition((byte) -105);
                      }
                    }
                  }
                }
              }
            } else {
              this.drawHighscoreTables(param0 - 1014667111);
              if ((var11 != 0) && (this.screenId == 8 ||
                this.screenId == 10)) {
                this.drawCharacterSelectionTransition((byte) -105);
              }
            }
          } else {
            if (this.screenId == 8 ||
              this.screenId == 10) {
              this.drawCharacterSelectionTransition((byte) -105);
            }
          }
          if (param0 != 1014667201) {
            field_d = (String) null;
          }
          stackIn_165_0 = (TextLayout.field_d[this.screenId][19] != 0) ? 0 : 1;
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder0 = true;
          var2_intLifetime1 = stackIn_165_0;
          if (var2_intLifetime1 != 0) {
            if (!ChecksumAndOverlayState.field_e ||
              this.screenId != 10 &&
              8 != this.screenId) {
              var3_intLifetime1 = 0;
              while (this.field_k.field_b > var3_intLifetime1) {
                stackOut_177_0 = this.isMenuOptionEnabled(var3_intLifetime1, (byte) -120);
                stackIn_224_0 = stackOut_177_0 ? 1 : 0;
                stackIn_178_0 = stackOut_177_0;
                if (var11 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (stackIn_178_0) {
                  stackIn_186_1 = -93;
                  stackIn_186_2 = var3_intLifetime1;
                  if (~var3_intLifetime1 != ~this.field_k.field_j) {
                    stackIn_187_0 = this;
                    stackIn_187_3 = false;
                  } else {
                    stackIn_187_0 = this;
                    stackIn_187_3 = true;
                  }
                  this.drawMenuOption(stackIn_186_1, stackIn_186_2, stackIn_187_3, (Sprite) null);
                }
                var3_intLifetime1++;
              }
              if (decompiledFrameCompleted0) {
                decompiledFrameRemainder0 = (var11 != 0);
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted0)) {
              if (ViewportSizingController.field_b >= DualLinkNodeHashTable.field_f >> 1) {
                return;
              }
              if (null == LocalizedClientText.field_d) {
                LocalizedClientText.field_d = new Sprite(640, 480);
              }
              LocalizedClientText.field_d.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              var3_intLifetime1Lifetime1 = 0;
              while (true) {
                if (var3_intLifetime1Lifetime1 < this.field_k.field_b) {
                  stackOut_200_0 = this.isMenuOptionEnabled(var3_intLifetime1Lifetime1, (byte) -10);
                  stackIn_222_0 = stackOut_200_0 ? 1 : 0;
                  stackIn_201_0 = stackOut_200_0;
                  if (var11 == 0) {
                    if (stackIn_201_0) {
                      if (ChecksumAndOverlayState.field_e) {
                        stackIn_211_1 = -110;
                        stackIn_211_2 = var3_intLifetime1Lifetime1;
                        stackIn_212_3 = (var3_intLifetime1Lifetime1 == this.field_k.field_j);
                        this.drawMenuOption(stackIn_211_1, stackIn_211_2, stackIn_212_3, LocalizedClientText.field_d);
                      } else {
                        stackIn_218_1 = -97;
                        stackIn_218_2 = var3_intLifetime1Lifetime1;
                        if (var3_intLifetime1Lifetime1 != this.field_k.field_j) {
                          stackIn_219_0 = this;
                          stackIn_219_3 = false;
                        } else {
                          stackIn_219_0 = this;
                          stackIn_219_3 = true;
                        }
                        this.drawMenuOption(stackIn_218_1, stackIn_218_2, stackIn_219_3, (Sprite) null);
                      }
                    }
                    var3_intLifetime1Lifetime1++;
                    continue;
                  }
                } else {
                  stackIn_222_0 = (-ViewportSizingController.field_b + (DualLinkNodeHashTable.field_f >> 1)) * 255 / (DualLinkNodeHashTable.field_f >> 1);
                }
                break;
              }
              var3_intLifetime1Lifetime1 = stackIn_222_0;
              LocalizedClientText.field_d.drawTransparentWithOpacity(0, 0, var3_intLifetime1Lifetime1);
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_224_0 = 0;
          }
          if (stackIn_224_0 != this.screenId &&
            this.screenId == 1) {
            this.drawSelectedCharacterPortrait(param0 - 1014667198);
          }
          if (DualLinkNodeDeque.field_h == null) {
            RankingQuery.buildMenuBorderSprites((byte) 123);
          }
          SecondaryNodeDequeIterator.drawMenuBorder(116);
          if (2 <= RichTextLayout.field_g) {
            var3 = "FPS:" + WhirlpoolAndBrowserSupport.field_e;
            ArchiveIndex.field_x.drawRightAligned(var3, 636, 80, 0, -1);
            var4 = Runtime.getRuntime().totalMemory();
            var6 = Runtime.getRuntime().freeMemory();
            ArchiveIndex.field_x.drawRightAligned((var4 - var6) / 1024L + " kB / " + var4 / 1024L + " kB", 636, 100, 0, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.R(" + param0 + ')');
        }
    }

    private final int getTotalPreviewCycleTicks(byte param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        boolean[][] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_6_0 = 0;
        boolean stackIn_11_0 = false;
        int stackIn_17_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_10_0;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = MidiNoteMask.field_q.length;
          var3 = 200;
          var4 = ClientClockAndInterfaceSupport.field_c;
          var5 = 0;
          if (param0 != 37) {
            field_a = (String) null;
          }
          var6 = 0;
          while (true) {
            stackIn_6_0 = -4;
            if (stackIn_6_0 < ~var6) {
              stackIn_17_0 = 0;
              if (var8 == 0) {
                var7 = stackIn_17_0;
                while (var7 < var2_int) {
                  stackOut_10_0 = var4[var7][var6];
                  stackIn_6_0 = stackOut_10_0 ? 1 : 0;
                  stackIn_11_0 = stackOut_10_0;
                  if (stackIn_11_0) {
                    var5 = var5 + var3;
                  }
                  var7++;
                }
                var6++;
                continue;
              }
            } else {
              stackIn_17_0 = var5;
            }
            return stackIn_17_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.RA(" + param0 + ')');
        }
    }

    private final int getMenuOptionRightEdge(int param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.screenId == 2 &&
            !GameClientBase.isOfflineMode(-67)) {
            stackIn_5_0 = this.getMenuOptionLeftEdge(param1 - 5933, param0) + 180;
            return stackIn_5_0;
          }
          if (param1 != 5826) {
            stackIn_8_0 = -120;
            return stackIn_8_0;
          }
          var3_int = TextLayout.field_d[this.screenId][0];
          if (var3_int == 1) {
            var4 = TextLayout.field_d[this.screenId][7];
            var5 = TextLayout.field_d[this.screenId][5] + var4;
            stackIn_11_0 = var4 + (var5 * param0 + AccountRequestState.field_b[this.screenId]);
            return stackIn_11_0;
          }
          if (0 == var3_int) {
            stackIn_16_0 = NanoFrameTimer.field_m[this.screenId];
            return stackIn_16_0;
          }
          stackIn_18_0 = NanoFrameTimer.field_m[this.screenId];
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.VA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void startSelectedTowerLevel(int param0) {
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          EnemyIndexAndChatSupport.field_a = null;
          if (param0 != 30122) {
            field_c = -98;
          }
          ContactAndAchievementSupport.field_r = null;
          HighscoreSubmission.field_m = new TowerLevelSession(DraggableWidgetContainer.field_J, OverlayLayoutState.field_b, MarkerSliderWidget.field_U);
          DefaultTextWidgetRenderer.field_o = -1;
          stackIn_7_0 = (0 < UiComponent.field_o) ? 0 : 7;
          ConfirmedEmailAvailabilityValidator.field_v = stackIn_7_0;
          PcmOutputWorker.activeScreenId = -1;
          TowerAndPanelRenderSupport.clearTowerSceneCaches(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.KA(" + param0 + ')');
        }
    }

    private final int getScreenLayoutValue(int param0, int param1) {
        int stackIn_1_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        try {
          var3_int = TextLayout.field_d[this.screenId][param0];
          stackIn_1_0 = var3_int;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.AA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void pulseMenuIconPalettes(int param0, boolean param1) {
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var6Lifetime1;
        var13 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = AccountServiceResult.field_k % param0;
          var4 = -1;
          var5 = param0 >> 1;
          if (var5 > var3_int) {
            var4 = var3_int * 255 / var5;
          }
          if (var5 < var3_int) {
            var4 = -(255 * (-var5 + var3_int) / var5) + 255;
          }
          if (var4 < 0) {
            return;
          }
          if (255 < var4) {
            var4 = 255;
          }
          var10 = 65025 - var4 * 255 >>> 8;
          if (!param1) {
            this.field_k = (MenuSelectionInput) null;
          }
          var11 = 0;
          while (var11 < MenuFontResources.field_e.length) {
            boolean decompiledFrameCompleted0 = true;
            if (var11 == 0 ||
              var11 == 5 ||
              var13 != 0) {
              var12 = 0;
              while (!(var12 >= MenuFontResources.field_e[var11].field_l.length)) {
                var6 = MenuFontResources.field_e[var11].field_l[var12];
                var8 = var6 >>> 8 & 255;
                var9 = 255 & var6;
                var7 = var6 >>> 16 & 255;
                var8 = (var4 * var8 >>> 8) + var10;
                var7 = (var4 * var7 >>> 8) + var10;
                var9 = (var9 * var4 >>> 8) + var10;
                var8 = var8 << 8 & 65386;
                var9 = var9 & 255;
                var7 = 16729654 & var7 << 16;
                var6Lifetime1 = var7 | var8 | var9;
                MenuFontResources.field_e[var11].field_l[var12] = var6Lifetime1;
                var12++;
                if (var13 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if (decompiledFrameCompleted0) {
              var11++;
            }
            if (var13 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.T(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawIconRowWithPulsingSelection(int param0, int param1, int param2, byte param3, int param4, int param5, int param6, int param7) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        int var10 = 0;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param6 >= 0) {
            if (param2 == 0) {
              this.drawPulsingHighlightedSprite(CachedArchiveSource.field_t[param6], param7, param0, false, param4, (IndexedSprite) null);
              if (var10 != 0) {
                CachedArchiveSource.field_t[param6].drawTransparent(param0, param7);
              }
            } else {
              CachedArchiveSource.field_t[param6].drawTransparent(param0, param7);
            }
          }
          if (param3 != 13) {
            return;
          }
          param0 += 30;
          if (param5 >= 0) {
            boolean decompiledSharedTail0 = (1 == param2);
            if (!decompiledSharedTail0) {
              CachedArchiveSource.field_t[param5].drawTransparent(param0, param7);
              decompiledSharedTail0 = (var10 != 0);
            }
            if (decompiledSharedTail0) {
              this.drawPulsingHighlightedSprite(CachedArchiveSource.field_t[param5], param7, param0, false, param4, (IndexedSprite) null);
            }
          }
          param0 += 30;
          if (0 <= param1) {
            if (param2 != 2) {
              CachedArchiveSource.field_t[param1].drawTransparent(param0, param7);
              if (var10 == 0) {
                return;
              }
            }
            this.drawPulsingHighlightedSprite(CachedArchiveSource.field_t[param1], param7, param0, false, param4, (IndexedSprite) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var9), "pd.DA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    private final void drawTimedCutsceneStatusPanel(int param0, byte param1, boolean param2, int param3) {
        RuntimeException decompiledCaughtException = null;
        Sprite var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        Sprite var5Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var16Lifetime1;
        var17 = TorChallenge.field_F ? 1 : 0;
        try {
          var14 = 76 / ((param1 - 40) / 40);
          var7 = TowerEntityRenderState.field_a[param3][0];
          var6 = AgeValidator.field_p[param3][0];
          if (1 == param3) {
            var6 = AgeValidator.field_p[param3][param0];
            var7 = TowerEntityRenderState.field_a[param3][param0];
          }
          if (param3 > 1) {
            this.drawTimedTowerCutsceneBackdrop(0, RandomAccessCacheFile.field_e, var7, param3 + 6, var6, true, param2);
          }
          if (param3 <= 1 ||
            var17 != 0) {
            this.drawTimedTowerCutsceneBackdrop(0, RandomAccessCacheFile.field_e, var7, param3, var6, true, param2);
          }
          var5 = ProgressDialog.field_eb[param3];
          if (param3 > 1) {
            var5 = ProgressDialog.field_eb[6 + param3];
          }
          var16 = 0;
          var13 = GzipDecoder.field_f[param3][0];
          var12 = GrowableIntArray.field_c[param3][0];
          if (param3 == 1) {
            var12 = GrowableIntArray.field_c[1][param0];
            var13 = GzipDecoder.field_f[1][param0];
          }
          var15 = RandomAccessCacheFile.field_e - var12;
          if (RandomAccessCacheFile.field_e <= var12) {
            return;
          }
          if (RandomAccessCacheFile.field_e >= var13) {
            return;
          }
          if (RandomAccessCacheFile.field_e >= var7) {
            return;
          }
          var8 = GrowableIntArray.field_g[0];
          var9 = GrowableIntArray.field_g[1];
          var11 = GrowableIntArray.field_g[3];
          if (var15 > 0 &&
            var6 > var15) {
            var16Lifetime1 = var15 * 256 / var6;
            if (var17 != 0) {
              if (-var6 + var13 >= RandomAccessCacheFile.field_e) {
                var16Lifetime1 = -1;
                var16Lifetime1 = (-RandomAccessCacheFile.field_e + var13) * 256 / var6;
              } else {
                var16Lifetime1 = (-RandomAccessCacheFile.field_e + var13) * 256 / var6;
              }
            }
          } else {
            if (-var6 + var13 >= RandomAccessCacheFile.field_e) {
              var16Lifetime1 = -1;
              if (var17 != 0) {
                var16Lifetime1 = (-RandomAccessCacheFile.field_e + var13) * 256 / var6;
              }
            } else {
              var16Lifetime1 = (-RandomAccessCacheFile.field_e + var13) * 256 / var6;
            }
          }
          var10 = GrowableIntArray.field_g[2];
          if (LevelEntity.field_E == null) {
            LevelEntity.field_E = new Sprite(var10, var11);
          }
          if (0 <= var16Lifetime1) {
            LevelEntity.field_E.bindAsRenderTarget();
            var8 = 0;
            SoftwareRasterizer.clearRaster();
            var9 = 0;
          }
          GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, var11, var10, (byte) -74, var9, var8);
          var8 = PcmOutputWorker.field_j[param3] + var8;
          var9 = var9 + 20;
          var5.drawTransparent(var8, var9);
          if (param3 == 1) {
            var5Lifetime1 = ProgressDialog.field_eb[param0 + 2];
            var8 = 269 + (-PcmOutputWorker.field_j[param3] + var8);
            var5Lifetime1.drawTransparent(var8, var9);
          }
          if (var16Lifetime1 >= 0) {
            var9Lifetime1 = GrowableIntArray.field_g[1];
            var8Lifetime1 = GrowableIntArray.field_g[0];
            SectorCacheStore.field_f.bindAsTarget(-54);
            LevelEntity.field_E.drawTransparentWithOpacity(var8Lifetime1, var9Lifetime1, var16Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5_ref), "pd.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void activateMenuOption(boolean param0, int param1, int param2) {
        int stackIn_212_0 = 0;
        int stackIn_223_0 = 0;
        int stackIn_243_0 = 0;
        int stackIn_414_0 = 0;
        int stackIn_589_0 = 0;
        int stackIn_600_0 = 0;
        int stackIn_610_0 = 0;
        int stackIn_621_0 = 0;
        int stackIn_631_0 = 0;
        int stackIn_642_0 = 0;
        boolean stackIn_652_0 = false;
        boolean stackIn_669_0 = false;
        int stackIn_694_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var6Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var6Lifetime1Lifetime1;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          var4_int = TextHotspotBounds.field_p[this.screenId][param1];
          var5 = this.field_k.isActivationRequested((byte) 117) ? 1 : 0;
          if (param2 != 3) {
            this.drawMenuFrameWithOptionalHighlight(98, -95, 10, 73, -4, true, (Sprite[]) null);
          }
          var6 = 0;
          var7 = 220;
          if (var4_int != 28 ||
            var5 == 0) {
            if (var4_int != 29 ||
              var5 == 0) {
              if (30 == var4_int &&
                var5 != 0) {
                NineSliceFrame.playUiSoundEffect(5, 4);
              }
              if ((30 != var4_int ||
                var5 == 0 || var12 != 0) && (var5 != 0) && (var4_int != 12) && (param1 != 13)) {
                NineSliceFrame.playUiSoundEffect(0, 4);
                if (var12 != 0) {
                  NineSliceFrame.playUiSoundEffect(4, 4);
                  NineSliceFrame.playUiSoundEffect(3, param2 + 1);
                }
              }} else {
              NineSliceFrame.playUiSoundEffect(4, 4);
              if (var12 != 0) {
                NineSliceFrame.playUiSoundEffect(3, param2 + 1);
              }
            }
          } else {
            NineSliceFrame.playUiSoundEffect(3, param2 + 1);
          }
          var8 = 256;
          var9 = var4_int;
          if (var9 != -1) {
            regionExit1: {
              regionExit2: {
                regionExit3: {
                  regionExit4: {
                    regionExit5: {
                      regionExit6: {
                        regionExit7: {
                          regionExit8: {
                            regionExit9: {
                              regionExit10: {
                                regionExit11: {
                                  regionExit12: {
                                    regionExit13: {
                                      regionExit14: {
                                        regionExit15: {
                                          regionExit16: {
                                            boolean decompiledFrameRemainder18 = true;
                                            boolean decompiledFrameRemainder17 = true;
                                            boolean decompiledFrameRemainder16 = true;
                                            boolean decompiledFrameRemainder15 = true;
                                            boolean decompiledFrameRemainder14 = true;
                                            boolean decompiledFrameRemainder13 = true;
                                            boolean decompiledFrameRemainder12 = true;
                                            boolean decompiledFrameRemainder11 = true;
                                            boolean decompiledFrameRemainder10 = true;
                                            boolean decompiledFrameRemainder9 = true;
                                            boolean decompiledFrameRemainder8 = true;
                                            boolean decompiledFrameRemainder7 = true;
                                            boolean decompiledFrameRemainder6 = true;
                                            boolean decompiledFrameRemainder5 = true;
                                            boolean decompiledFrameRemainder4 = true;
                                            boolean decompiledFrameRemainder3 = true;
                                            boolean decompiledFrameRemainder2 = true;
                                            boolean decompiledFrameRemainder1 = true;
                                            if (var9 != 20) {
                                              if ((var9 != 1 ||
                                                var12 != 0) &&
                                                (decompiledFrameRemainder1 = (5 != var9 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder2 = (var9 != 16 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder3 = (var9 != 14 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder4 = (var9 != 3 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder5 = (6 != var9)) &&
                                                (decompiledFrameRemainder6 = (var9 != 2 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder7 = (var9 != 12)) &&
                                                (decompiledFrameRemainder8 = (var9 != 13)) &&
                                                (decompiledFrameRemainder9 = (var9 != 4 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder10 = (7 != var9)) &&
                                                (decompiledFrameRemainder11 = (var9 != 8 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder12 = (var9 != 9)) &&
                                                (decompiledFrameRemainder13 = (var9 != 10 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder14 = (var9 != 15 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder15 = (var9 != 17)) &&
                                                (decompiledFrameRemainder16 = (var9 != 18 ||
                                                var12 != 0)) &&
                                                (decompiledFrameRemainder17 = (var9 != 11)) &&
                                                (decompiledFrameRemainder18 = (var9 != 22))) {
                                                if (var9 == 23) {
                                                  break regionExit16;
                                                }
                                                if (var9 == 24 &&
                                                  var12 == 0) {
                                                  break regionExit15;
                                                }
                                                if (var9 == 25 &&
                                                  var12 == 0) {
                                                  break regionExit14;
                                                }
                                                if (26 == var9) {
                                                  break regionExit13;
                                                }
                                                if (var9 == 27) {
                                                  break regionExit12;
                                                }
                                                if (28 == var9) {
                                                  break regionExit11;
                                                }
                                                if (var9 == 29 &&
                                                  var12 == 0) {
                                                  break regionExit10;
                                                }
                                                if (var9 == 30) {
                                                  break regionExit9;
                                                }
                                                if (var9 == 31) {
                                                  break regionExit8;
                                                }
                                                if (var9 == 19 &&
                                                  var12 == 0) {
                                                  break regionExit7;
                                                }
                                                if (var9 == 32 &&
                                                  var12 == 0) {
                                                  break regionExit6;
                                                }
                                                if (21 == var9) {
                                                  break regionExit5;
                                                }
                                                if (var9 == 33 &&
                                                  var12 == 0) {
                                                  break regionExit4;
                                                }
                                                if (34 == var9) {
                                                  break regionExit3;
                                                }
                                                if (var9 == 35 &&
                                                  var12 == 0) {
                                                  break regionExit2;
                                                }
                                                if (var9 == 36) {
                                                  break regionExit1;
                                                }
                                                return;
                                              }
                                            } else {
                                              if (this.field_k.isActivationRequested((byte) 90)) {
                                                MenuAndAccountSupport.selectGameMenu(8, (byte) -125, param0);
                                                GameApplet.screens[9].updateMenuSelectionFromInput(param2 + 0, param0);
                                                stackIn_212_0 = (UiComponent.field_o > 0) ? 0 : 7;
                                                ConfirmedEmailAvailabilityValidator.field_v = stackIn_212_0;
                                              }
                                              if (TourAndOverlayState.field_d != 84) {
                                                return;
                                              }
                                              if (GameConnectionState.field_b != 11) {
                                                return;
                                              }
                                              MenuAndAccountSupport.selectGameMenu(8, (byte) -125, param0);
                                              GameApplet.screens[9].updateMenuSelectionFromInput(3, param0);
                                              stackIn_223_0 = (UiComponent.field_o <= 0) ? 7 : 0;
                                              ConfirmedEmailAvailabilityValidator.field_v = stackIn_223_0;
                                              TourAndOverlayState.field_d = -1;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8) &&
                                              (decompiledFrameRemainder7) &&
                                              (decompiledFrameRemainder6) &&
                                              (decompiledFrameRemainder5) &&
                                              (decompiledFrameRemainder4) &&
                                              (decompiledFrameRemainder3) &&
                                              (decompiledFrameRemainder2) &&
                                              (decompiledFrameRemainder1)) {
                                              if (!this.field_k.isActivationRequested((byte) 64)) {
                                                return;
                                              }
                                              boolean decompiledSharedTail0 = (FieldValidationStatus.field_g == -1);
                                              if (!decompiledSharedTail0) {
                                                MenuAndAccountSupport.selectGameMenu(13, (byte) -121, false);
                                                decompiledSharedTail0 = (var12 != 0);
                                              }
                                              if (decompiledSharedTail0) {
                                                GameApplet.field_o = 0;
                                                RichTextWidget.field_O = true;
                                                if (TowerEntityAndLevelState.field_e - 6 >= 0) {
                                                  GameApplet.field_o = 1;
                                                }
                                                MenuAndAccountSupport.selectGameMenu(-1, (byte) -126, param0);
                                              }
                                              stackIn_243_0 = (0 >= UiComponent.field_o) ? 7 : 0;
                                              ConfirmedEmailAvailabilityValidator.field_v = stackIn_243_0;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8) &&
                                              (decompiledFrameRemainder7) &&
                                              (decompiledFrameRemainder6) &&
                                              (decompiledFrameRemainder5) &&
                                              (decompiledFrameRemainder4) &&
                                              (decompiledFrameRemainder3) &&
                                              (decompiledFrameRemainder2)) {
                                              if (this.field_k.isActivationRequested((byte) 74)) {
                                                if (ViewportSizingController.field_o) {
                                                  if (GameClientBase.isOfflineMode(-69)) {
                                                    MenuAndAccountSupport.selectGameMenu(6, (byte) -110, param0);
                                                    if (var12 == 0) {
                                                      return;
                                                    }
                                                  }
                                                  ViewportSizingController.field_o = false;
                                                  MenuAndAccountSupport.selectGameMenu(7, (byte) -115, param0);
                                                  if (var12 == 0) {
                                                    return;
                                                  }
                                                }
                                                MenuAndAccountSupport.selectGameMenu(0, (byte) -109, param0);
                                              }
                                              if (TourAndOverlayState.field_d != 84) {
                                                return;
                                              }
                                              if (GameConnectionState.field_b != 9) {
                                                return;
                                              }
                                              MenuAndAccountSupport.selectGameMenu(0, (byte) -115, param0);
                                              TourAndOverlayState.field_d = -1;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8) &&
                                              (decompiledFrameRemainder7) &&
                                              (decompiledFrameRemainder6) &&
                                              (decompiledFrameRemainder5) &&
                                              (decompiledFrameRemainder4) &&
                                              (decompiledFrameRemainder3)) {
                                              if (!this.field_k.isActivationRequested((byte) 117)) {
                                                return;
                                              }
                                              MenuAndAccountSupport.selectGameMenu(7, (byte) -118, param0);
                                              this.resetRunProgress((byte) -87);
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8) &&
                                              (decompiledFrameRemainder7) &&
                                              (decompiledFrameRemainder6) &&
                                              (decompiledFrameRemainder5) &&
                                              (decompiledFrameRemainder4)) {
                                              if (!this.field_k.isActivationRequested((byte) 109)) {
                                                return;
                                              }
                                              MenuAndAccountSupport.selectGameMenu(4, (byte) -127, param0);
                                              ConfirmedEmailAvailabilityValidator.field_v = this.screenId;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8) &&
                                              (decompiledFrameRemainder7) &&
                                              (decompiledFrameRemainder6) &&
                                              (decompiledFrameRemainder5)) {
                                              if (!this.field_k.isActivationRequested((byte) 122)) {
                                                return;
                                              }
                                              TextFieldValidator.field_j = 0;
                                              MenuAndAccountSupport.selectGameMenu(3, (byte) -103, param0);
                                              ConfirmedEmailAvailabilityValidator.field_v = this.screenId;
                                              DirectByteStorage.field_g = true;
                                              DequeWidgetContainer.field_A = AccountNameAvailabilityValidator.field_r;
                                              EditableTextField.field_Q = ContentTransitionDialog.field_jb;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8) &&
                                              (decompiledFrameRemainder7) &&
                                              (decompiledFrameRemainder6)) {
                                              if (!this.field_k.isActivationRequested((byte) 65)) {
                                                return;
                                              }
                                              MenuAndAccountSupport.selectGameMenu(ConfirmedEmailAvailabilityValidator.field_v, (byte) -104, param0);
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8) &&
                                              (decompiledFrameRemainder7)) {
                                              if (!this.field_k.isActivationRequested((byte) 41)) {
                                                return;
                                              }
                                              MenuAndAccountSupport.selectGameMenu(2, (byte) -120, param0);
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9) &&
                                              (decompiledFrameRemainder8)) {
                                              var6Lifetime1 = 0;
                                              if (this.field_k.isHomePressed(param2 ^ 8540)) {
                                                var6Lifetime1 = 1;
                                                RosterEntryAndVolumeSupport.setGameSoundVolume(0, (byte) 126);
                                              }
                                              if (this.field_k.isEndPressed(-120)) {
                                                RosterEntryAndVolumeSupport.setGameSoundVolume(var8, (byte) 78);
                                                var6Lifetime1 = 1;
                                              }
                                              if (this.field_k.isPointerHeld((byte) -79)) {
                                                var9 = 9 + (128 + UiComponent.field_s);
                                                var10 = (this.getMenuOptionLeftEdge(23, param1) - (-this.getMenuOptionRightEdge(param1, 5826) + var9) >> 1) + UiComponent.field_s + 8;
                                                var11 = var8 * (ConfirmedEmailAvailabilityValidator.field_u - var10 << 1) / 256;
                                                if (var11 <= 0) {
                                                  RosterEntryAndVolumeSupport.setGameSoundVolume(0, (byte) 96);
                                                  if (var12 != 0) {
                                                    if (var8 > var11) {
                                                      RosterEntryAndVolumeSupport.setGameSoundVolume(var11, (byte) 121);
                                                      RosterEntryAndVolumeSupport.setGameSoundVolume(var8, (byte) 93);
                                                    } else {
                                                      RosterEntryAndVolumeSupport.setGameSoundVolume(var8, (byte) 93);
                                                    }
                                                  }
                                                } else {
                                                  if (var8 > var11) {
                                                    RosterEntryAndVolumeSupport.setGameSoundVolume(var11, (byte) 121);
                                                    if (var12 != 0) {
                                                      RosterEntryAndVolumeSupport.setGameSoundVolume(var8, (byte) 93);
                                                    }
                                                  } else {
                                                    RosterEntryAndVolumeSupport.setGameSoundVolume(var8, (byte) 93);
                                                  }
                                                }
                                                var6Lifetime1 = 1;
                                              }
                                              if (this.field_k.isLeftPressed(false)) {
                                                ReceivedChatMessage.decreaseVolumeStep(var8, 0, (byte) 15);
                                                var6Lifetime1 = 1;
                                              }
                                              if (this.field_k.isRightPressed(-110)) {
                                                AudioVolumeControls.increaseVolumeStep(106, 0, var8);
                                                var6Lifetime1 = 1;
                                              }
                                              if (var6Lifetime1 == 0) {
                                                return;
                                              }
                                              DiskCacheWorker.playRateLimitedUiSound(-86, 10, 2);
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10) &&
                                              (decompiledFrameRemainder9)) {
                                              var6Lifetime1Lifetime1 = 0;
                                              if (this.field_k.isHomePressed(8543)) {
                                                ConnectionAndVolumeSupport.setMusicVolume(0, -1);
                                                var6Lifetime1Lifetime1 = 1;
                                              }
                                              if (this.field_k.isEndPressed(-85)) {
                                                ConnectionAndVolumeSupport.setMusicVolume(var7, -1);
                                                var6Lifetime1Lifetime1 = 1;
                                              }
                                              if (this.field_k.isPointerHeld((byte) -105)) {
                                                var9 = 137 + UiComponent.field_s;
                                                var10Lifetime1 = (this.getMenuOptionLeftEdge(-113, param1) + this.getMenuOptionRightEdge(param1, param2 + 5823) - var9 >> 1) + (UiComponent.field_s + 8);
                                                var11Lifetime1 = var7 * (ConfirmedEmailAvailabilityValidator.field_u - var10Lifetime1 << 1) / 256;
                                                var6Lifetime1Lifetime1 = 1;
                                                if (var11Lifetime1 > 0) {
                                                  if (var7 > var11Lifetime1) {
                                                    ConnectionAndVolumeSupport.setMusicVolume(var11Lifetime1, -1);
                                                    if (var12 != 0) {
                                                      ConnectionAndVolumeSupport.setMusicVolume(var7, -1);
                                                      ConnectionAndVolumeSupport.setMusicVolume(0, -1);
                                                    }
                                                  } else {
                                                    ConnectionAndVolumeSupport.setMusicVolume(var7, -1);
                                                    if (var12 != 0) {
                                                      ConnectionAndVolumeSupport.setMusicVolume(0, -1);
                                                    }
                                                  }
                                                } else {
                                                  ConnectionAndVolumeSupport.setMusicVolume(0, -1);
                                                }
                                              }
                                              if (this.field_k.isLeftPressed(false)) {
                                                ReceivedChatMessage.decreaseVolumeStep(var7, 1, (byte) -78);
                                                var6Lifetime1Lifetime1 = 1;
                                              }
                                              if (this.field_k.isRightPressed(param2 - 114)) {
                                                AudioVolumeControls.increaseVolumeStep(param2 ^ 100, 1, var7);
                                                var6Lifetime1Lifetime1 = 1;
                                              }
                                              if (var6Lifetime1Lifetime1 == 0) {
                                                return;
                                              }
                                              DiskCacheWorker.playRateLimitedUiSound(-104, 10, 2);
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11) &&
                                              (decompiledFrameRemainder10)) {
                                              if (!this.field_k.isActivationRequested((byte) 98)) {
                                                return;
                                              }
                                              if (null == AppletAndFullscreenState.field_d) {
                                                EmailFormatValidator.openConfiguredGameNoticeOverlay(param0, 0);
                                                if (var12 == 0) {
                                                  return;
                                                }
                                              }
                                              PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -107);
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12) &&
                                              (decompiledFrameRemainder11)) {
                                              if (!this.field_k.isActivationRequested((byte) 42)) {
                                                return;
                                              }
                                              boolean decompiledFrameRemainder0 = true;
                                              RegistrationAgreementPane.stopAmbientSoundLoops(true);
                                              LoopingSoundAndInputSupport.stopPositionalSoundLoop(125);
                                              LoopingSoundAndInputSupport.stopTimedSoundLoop(106);
                                              if (GameClientBase.isOfflineMode(param2 - 86)) {
                                                MenuAndAccountSupport.selectGameMenu(6, (byte) -120, param0);
                                                decompiledFrameRemainder0 = (var12 != 0);
                                              }
                                              if (decompiledFrameRemainder0) {
                                                if (!GameClientBase.isOfflineMode(-105) &&
                                                  null != HighscoreSubmission.field_m) {
                                                  HighscoreSubmission.field_m.queueRunScoreSubmission((byte) 107);
                                                }
                                                DirectByteStorage.saveCurrentTowerProgress(true, true, true);
                                                ContactAndAchievementSupport.evaluateRunAchievements((byte) -82);
                                                if (UiComponent.field_o > 0) {
                                                  ViewportSizingController.field_o = false;
                                                  if (var12 != 0) {
                                                    ViewportSizingController.field_o = true;
                                                  }
                                                } else {
                                                  ViewportSizingController.field_o = true;
                                                }
                                                ContactAndAchievementSupport.field_r = null;
                                                if (!GameClientBase.isOfflineMode(-73) &&
                                                  SavedGameUpdate.field_l != 0) {
                                                  MenuAndAccountSupport.selectGameMenu(5, (byte) -126, param0);
                                                  if (var12 != 0) {
                                                    if (GameClientBase.isOfflineMode(-103)) {
                                                      MenuAndAccountSupport.selectGameMenu(6, (byte) -112, param0);
                                                      MenuAndAccountSupport.selectGameMenu(2, (byte) -109, param0);
                                                    } else {
                                                      MenuAndAccountSupport.selectGameMenu(2, (byte) -109, param0);
                                                    }
                                                  }
                                                } else {
                                                  if (GameClientBase.isOfflineMode(-103)) {
                                                    MenuAndAccountSupport.selectGameMenu(6, (byte) -112, param0);
                                                    if (var12 != 0) {
                                                      MenuAndAccountSupport.selectGameMenu(2, (byte) -109, param0);
                                                    }
                                                  } else {
                                                    MenuAndAccountSupport.selectGameMenu(2, (byte) -109, param0);
                                                  }
                                                }
                                              }
                                              stackIn_414_0 = (0 < UiComponent.field_o) ? 0 : 7;
                                              ConfirmedEmailAvailabilityValidator.field_v = stackIn_414_0;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13) &&
                                              (decompiledFrameRemainder12)) {
                                              if (!this.field_k.isActivationRequested((byte) 106)) {
                                                return;
                                              }
                                              BenefitsButtonHighlight.field_b = 0;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14) &&
                                              (decompiledFrameRemainder13)) {
                                              if (!this.field_k.isActivationRequested((byte) 119)) {
                                                return;
                                              }
                                              BenefitsButtonHighlight.field_b = 1;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15) &&
                                              (decompiledFrameRemainder14)) {
                                              if (!this.field_k.isActivationRequested((byte) 104)) {
                                                return;
                                              }
                                              BenefitsButtonHighlight.field_b = 2;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16) &&
                                              (decompiledFrameRemainder15)) {
                                              if (!this.field_k.isActivationRequested((byte) 37)) {
                                                return;
                                              }
                                              if (this.screenId != 4 &&
                                                this.screenId != 2) {
                                                if (6 != this.screenId) {
                                                  return;
                                                }
                                                TowerAndBossState.startMenuTransition(6, param2 ^ 7287, 5);
                                                if (var12 == 0) {
                                                  return;
                                                }
                                              }
                                              TowerAndBossState.startMenuTransition(this.screenId, 7284, this.screenId);
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17) &&
                                              (decompiledFrameRemainder16)) {
                                              if (!this.field_k.isActivationRequested((byte) 67)) {
                                                return;
                                              }
                                              if (!this.isMenuOptionEnabled(param1, (byte) -122)) {
                                                return;
                                              }
                                              if (TextFieldValidator.field_j > 0) {
                                                LevelSelectionAndSoundState.field_j = 0;
                                                TextFieldValidator.field_j = TextFieldValidator.field_j - 1;
                                                if (TextFieldValidator.field_j == 4) {
                                                  IterableNodeHashTable.field_h = null;
                                                }
                                                if (TextFieldValidator.field_j == 5) {
                                                  RegistrationAgreementPane.prepareMenuBackground(3, true);
                                                }
                                                this.resetCharacterPreviewAnimations(false);
                                              }
                                              if (0 != TextFieldValidator.field_j) {
                                                return;
                                              }
                                              this.field_k.field_j = 1;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if ((decompiledFrameRemainder18) &&
                                              (decompiledFrameRemainder17)) {
                                              if (!this.field_k.isActivationRequested((byte) 86)) {
                                                return;
                                              }
                                              if (!this.isMenuOptionEnabled(param1, (byte) -127)) {
                                                return;
                                              }
                                              if (TextFieldValidator.field_j < 9) {
                                                TextFieldValidator.field_j = TextFieldValidator.field_j + 1;
                                                LevelSelectionAndSoundState.field_j = 0;
                                                if (4 == TextFieldValidator.field_j) {
                                                  IterableNodeHashTable.field_h = null;
                                                }
                                                if (5 == TextFieldValidator.field_j) {
                                                  RegistrationAgreementPane.prepareMenuBackground(3, true);
                                                }
                                                this.resetCharacterPreviewAnimations(false);
                                              }
                                              if (TextFieldValidator.field_j != 9) {
                                                return;
                                              }
                                              this.field_k.field_j = 1;
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if (decompiledFrameRemainder18) {
                                              if (!this.field_k.isActivationRequested((byte) 125)) {
                                                return;
                                              }
                                              if (AppletAndFullscreenState.field_d != null) {
                                                PasswordFieldRenderer.leaveFullscreenAndRestoreCanvas((byte) -98);
                                              }
                                              AccountServiceResult.openQuitPage((byte) -93, AppletAndFullscreenState.getActiveApplet(param2 + 12473));
                                              if (var12 == 0) {
                                                return;
                                              }
                                            }
                                            if (this.field_k.isActivationRequested((byte) 99)) {
                                              DraggableWidgetContainer.field_J = 0;
                                              ShortValueRequest.startSceneTransition(0, true);
                                            }
                                            if (TourAndOverlayState.field_d != 84) {
                                              return;
                                            }
                                            if (GameConnectionState.field_b != 10) {
                                              return;
                                            }
                                            DraggableWidgetContainer.field_J = 0;
                                            ShortValueRequest.startSceneTransition(0, true);
                                            if (var12 == 0) {
                                              return;
                                            }
                                          }
                                          if (this.field_k.isActivationRequested((byte) 50)) {
                                            DraggableWidgetContainer.field_J = 1;
                                            ShortValueRequest.startSceneTransition(0, true);
                                          }
                                          if (TourAndOverlayState.field_d != 84) {
                                            return;
                                          }
                                          if (GameConnectionState.field_b != 10) {
                                            return;
                                          }
                                          DraggableWidgetContainer.field_J = 1;
                                          ShortValueRequest.startSceneTransition(0, true);
                                          if (var12 == 0) {
                                            return;
                                          }
                                        }
                                        if (this.field_k.isActivationRequested((byte) 110)) {
                                          DraggableWidgetContainer.field_J = 2;
                                          ShortValueRequest.startSceneTransition(0, true);
                                        }
                                        if (TourAndOverlayState.field_d != 84) {
                                          return;
                                        }
                                        if (GameConnectionState.field_b != 10) {
                                          return;
                                        }
                                        DraggableWidgetContainer.field_J = 2;
                                        ShortValueRequest.startSceneTransition(0, true);
                                        if (var12 == 0) {
                                          return;
                                        }
                                      }
                                      if (this.field_k.isActivationRequested((byte) 79)) {
                                        DraggableWidgetContainer.field_J = 3;
                                        ShortValueRequest.startSceneTransition(0, true);
                                      }
                                      if (84 != TourAndOverlayState.field_d) {
                                        return;
                                      }
                                      if (GameConnectionState.field_b != 10) {
                                        return;
                                      }
                                      DraggableWidgetContainer.field_J = 3;
                                      ShortValueRequest.startSceneTransition(0, true);
                                      if (var12 == 0) {
                                        return;
                                      }
                                    }
                                    if (this.field_k.isActivationRequested((byte) 43)) {
                                      DraggableWidgetContainer.field_J = 4;
                                      ShortValueRequest.startSceneTransition(0, true);
                                    }
                                    if (TourAndOverlayState.field_d != 84) {
                                      return;
                                    }
                                    if (10 != GameConnectionState.field_b) {
                                      return;
                                    }
                                    DraggableWidgetContainer.field_J = 4;
                                    ShortValueRequest.startSceneTransition(0, true);
                                    if (var12 == 0) {
                                      return;
                                    }
                                  }
                                  if (this.field_k.isActivationRequested((byte) 38)) {
                                    DraggableWidgetContainer.field_J = 5;
                                    ShortValueRequest.startSceneTransition(0, true);
                                  }
                                  if (TourAndOverlayState.field_d != 84) {
                                    return;
                                  }
                                  if (GameConnectionState.field_b != 10) {
                                    return;
                                  }
                                  DraggableWidgetContainer.field_J = 5;
                                  ShortValueRequest.startSceneTransition(0, true);
                                  if (var12 == 0) {
                                    return;
                                  }
                                }
                                if (this.field_k.isActivationRequested((byte) 42)) {
                                  GameConnectionState.field_b = 10;
                                  OverlayLayoutState.field_b = 0;
                                  TowerLevelSession.advanceLevelSelectionTransition(335);
                                  GameApplet.screens[10].updateMenuSelectionFromInput(param2 + 0, param0);
                                  GameApplet.screens[11].updateMenuSelectionFromInput(param2 ^ 0, param0);
                                  stackIn_589_0 = (UiComponent.field_o > 0) ? 0 : 7;
                                  ConfirmedEmailAvailabilityValidator.field_v = stackIn_589_0;
                                }
                                if (TourAndOverlayState.field_d != 84) {
                                  return;
                                }
                                if (GameConnectionState.field_b != 8) {
                                  return;
                                }
                                OverlayLayoutState.field_b = 0;
                                GameConnectionState.field_b = 10;
                                TowerLevelSession.advanceLevelSelectionTransition(335);
                                GameApplet.screens[10].updateMenuSelectionFromInput(3, param0);
                                GameApplet.screens[11].updateMenuSelectionFromInput(param2 + 0, param0);
                                stackIn_600_0 = (UiComponent.field_o <= 0) ? 7 : 0;
                                ConfirmedEmailAvailabilityValidator.field_v = stackIn_600_0;
                                TourAndOverlayState.field_d = -1;
                                if (var12 == 0) {
                                  return;
                                }
                              }
                              if (this.field_k.isActivationRequested((byte) 84)) {
                                GameConnectionState.field_b = 10;
                                OverlayLayoutState.field_b = 1;
                                TowerLevelSession.advanceLevelSelectionTransition(param2 + 332);
                                GameApplet.screens[10].updateMenuSelectionFromInput(3, param0);
                                GameApplet.screens[11].updateMenuSelectionFromInput(param2 + 0, param0);
                                stackIn_610_0 = (0 >= UiComponent.field_o) ? 7 : 0;
                                ConfirmedEmailAvailabilityValidator.field_v = stackIn_610_0;
                              }
                              if (TourAndOverlayState.field_d != 84) {
                                return;
                              }
                              if (GameConnectionState.field_b != 8) {
                                return;
                              }
                              GameConnectionState.field_b = 10;
                              OverlayLayoutState.field_b = 1;
                              TowerLevelSession.advanceLevelSelectionTransition(335);
                              GameApplet.screens[10].updateMenuSelectionFromInput(3, param0);
                              GameApplet.screens[11].updateMenuSelectionFromInput(3, param0);
                              stackIn_621_0 = (UiComponent.field_o > 0) ? 0 : 7;
                              ConfirmedEmailAvailabilityValidator.field_v = stackIn_621_0;
                              TourAndOverlayState.field_d = -1;
                              if (var12 == 0) {
                                return;
                              }
                            }
                            if (this.field_k.isActivationRequested((byte) 73)) {
                              OverlayLayoutState.field_b = 2;
                              GameConnectionState.field_b = 10;
                              TowerLevelSession.advanceLevelSelectionTransition(335);
                              GameApplet.screens[10].updateMenuSelectionFromInput(3, param0);
                              GameApplet.screens[11].updateMenuSelectionFromInput(3, param0);
                              stackIn_631_0 = (0 >= UiComponent.field_o) ? 7 : 0;
                              ConfirmedEmailAvailabilityValidator.field_v = stackIn_631_0;
                            }
                            if (84 != TourAndOverlayState.field_d) {
                              return;
                            }
                            if (8 != GameConnectionState.field_b) {
                              return;
                            }
                            OverlayLayoutState.field_b = 2;
                            GameConnectionState.field_b = 10;
                            TowerLevelSession.advanceLevelSelectionTransition(335);
                            GameApplet.screens[10].updateMenuSelectionFromInput(3, param0);
                            GameApplet.screens[11].updateMenuSelectionFromInput(3, param0);
                            TourAndOverlayState.field_d = -1;
                            stackIn_642_0 = (UiComponent.field_o > 0) ? 0 : 7;
                            ConfirmedEmailAvailabilityValidator.field_v = stackIn_642_0;
                            if (var12 == 0) {
                              return;
                            }
                          }
                          if (this.field_k.isActivationRequested((byte) 41)) {
                            stackIn_652_0 = !(MarkerSliderWidget.field_U);
                            MarkerSliderWidget.field_U = stackIn_652_0;
                            if (null != HighscoreSubmission.field_m) {
                              DebouncedFieldValidator.field_b = MarkerSliderWidget.field_U;
                            }
                          }
                          if (TourAndOverlayState.field_d != 84) {
                            return;
                          }
                          if (9 != GameConnectionState.field_b &&
                            11 != GameConnectionState.field_b) {
                            return;
                          }
                          stackIn_669_0 = !(MarkerSliderWidget.field_U);
                          MarkerSliderWidget.field_U = stackIn_669_0;
                          if (null != HighscoreSubmission.field_m) {
                            DebouncedFieldValidator.field_b = MarkerSliderWidget.field_U;
                          }
                          TourAndOverlayState.field_d = -1;
                          if (var12 == 0) {
                            return;
                          }
                        }
                        if (!this.field_k.isActivationRequested((byte) 94)) {
                          return;
                        }
                        MenuAndAccountSupport.selectGameMenu(0, (byte) -113, param0);
                        if (var12 == 0) {
                          return;
                        }
                      }
                      if (!this.field_k.isActivationRequested((byte) 92)) {
                        return;
                      }
                      NodeHashTableIterator.field_a = true;
                      if (var12 == 0) {
                        return;
                      }
                    }
                    if (!this.field_k.isActivationRequested((byte) 80)) {
                      return;
                    }
                    MenuAndAccountSupport.selectGameMenu(10, (byte) -124, param0);
                    stackIn_694_0 = (UiComponent.field_o <= 0) ? 7 : 0;
                    ConfirmedEmailAvailabilityValidator.field_v = stackIn_694_0;
                    if (var12 == 0) {
                      return;
                    }
                  }
                  if (!this.field_k.isActivationRequested((byte) 49)) {
                    return;
                  }
                  LoginAndHighscoreState.field_c = 0;
                  if (TextFieldValidator.field_j != 2) {
                    if (TextFieldValidator.field_j == 3) {
                      this.updateScheduledCharacterPreview(param2 ^ 75);
                      if (var12 == 0) {
                        return;
                      }
                    }
                    if (4 != TextFieldValidator.field_j) {
                      return;
                    }
                    this.updateTimedCharacterPreview((byte) 70);
                    if (var12 == 0) {
                      return;
                    }
                  }
                  SpriteDecodeAndPreviewSupport.syncCharacterPreviewAnimation(param2 ^ -131076);
                  if (var12 == 0) {
                    return;
                  }
                }
                if (!this.field_k.isActivationRequested((byte) 86)) {
                  return;
                }
                LoginAndHighscoreState.field_c = 1;
                if (2 == TextFieldValidator.field_j) {
                  SpriteDecodeAndPreviewSupport.syncCharacterPreviewAnimation(-131073);
                  if (var12 == 0) {
                    return;
                  }
                }
                if (3 == TextFieldValidator.field_j) {
                  this.updateScheduledCharacterPreview(125);
                  if (var12 == 0) {
                    return;
                  }
                }
                if (TextFieldValidator.field_j != 4) {
                  return;
                }
                this.updateTimedCharacterPreview((byte) 118);
                if (var12 == 0) {
                  return;
                }
              }
              if (!this.field_k.isActivationRequested((byte) 84)) {
                return;
              }
              LoginAndHighscoreState.field_c = 2;
              if (TextFieldValidator.field_j != 2) {
                if (TextFieldValidator.field_j == 3) {
                  this.updateScheduledCharacterPreview(83);
                  if (var12 == 0) {
                    return;
                  }
                }
                if (4 != TextFieldValidator.field_j) {
                  return;
                }
                this.updateTimedCharacterPreview((byte) 67);
                if (var12 == 0) {
                  return;
                }
              }
              SpriteDecodeAndPreviewSupport.syncCharacterPreviewAnimation(param2 ^ -131076);
              if (var12 == 0) {
                return;
              }
            }
            if (this.field_k.isActivationRequested((byte) 48)) {
              DefaultTextWidgetRenderer.field_o = 13;
              PcmOutputWorker.activeScreenId = 13;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "pd.CA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void drawCutsceneLayersWithShrinkingSprite(Sprite param0, int[] param1, int param2, int param3, IndexedSprite param4, int param5, int[] param6, int param7, Sprite param8, int param9, int param10, int[] param11, byte param12, boolean param13, int param14, int param15) {
        RuntimeException stackIn_57_0 = null;
        StringBuilder stackIn_57_1 = null;
        String stackIn_58_2 = null;
        StringBuilder stackIn_61_1 = null;
        String stackIn_62_2 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var17_int = 0;
        RuntimeException var17 = null;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var17_intLifetime1;
        int var17_intLifetime2;
        int var18Lifetime1;
        int var18Lifetime2;
        int var21Lifetime1;
        int var23Lifetime1;
        int var23Lifetime2;
        var24 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param12 > -35) {
            field_h = (AccountServiceResult) null;
          }
          var21 = 0;
          var18 = -param1[1];
          if (param10 >= param3) {
            if (param7 - param3 < param10) {
              var21Lifetime1 = 256 * (-param10 + param7) / param3;
              if (var24 != 0) {
                var21Lifetime1 = -1;
                var21Lifetime1 = param10 * 256 / param3;
              }
            } else {
              var21Lifetime1 = -1;
              if (var24 != 0) {
                var21Lifetime1 = param10 * 256 / param3;
              }
            }
          } else {
            var21Lifetime1 = param10 * 256 / param3;
          }
          var17_int = -param1[0];
          if (0 > var21Lifetime1) {
            param4.draw(var17_int, var18);
          }
          if (0 <= var21Lifetime1 ||
            var24 != 0) {
            param4.drawTinted(var17_int, var18, var21Lifetime1, 1);
          }
          if (null != param0) {
            var17_intLifetime1 = param6[0];
            var18Lifetime1 = param6[1];
            if (0 <= var21Lifetime1) {
              param0.drawBlendedTowardColor(var17_intLifetime1, var18Lifetime1, var21Lifetime1, 1);
              if (var24 != 0) {
                param0.drawTransparent(var17_intLifetime1, var18Lifetime1);
              }
            } else {
              param0.drawTransparent(var17_intLifetime1, var18Lifetime1);
            }
          }
          var22 = 0;
          if (param13) {
            var23 = param10 % param14 * 2048 / param14;
            var22 = CrossfadingMidiPcmStream.multiplyFixed16(1870096848, IntHashTable.field_a[var23], param9 << 16) >> 16;
          }
          var18Lifetime2 = param11[1] + var22;
          var17_intLifetime2 = param11[0];
          var23Lifetime1 = -1;
          if (param2 > param10 ||
            param10 > param15 + param2) {
            if (param10 >= param2) {
              return;
            }
            if (var21Lifetime1 < 0) {
              param8.drawTransparent(var17_intLifetime2, var18Lifetime2);
              if (var24 == 0) {
                return;
              }
            }
            param8.drawTransparentWithIntensity(var17_intLifetime2, var18Lifetime2, var21Lifetime1);
            if (var24 == 0) {
              return;
            }
          }
          var23Lifetime2 = 256 - 256 * (-param2 + param10) / param15;
          if (0 > var23Lifetime2 ||
            var23Lifetime2 > 256) {
            var23Lifetime2 = 256;
          }
          var20 = param8.fullHeight * var23Lifetime2 >> 8;
          var19 = var23Lifetime2 * param8.fullWidth >> 8;
          var18Lifetime2 = var18Lifetime2 + (-var20 + param8.fullHeight >> 1);
          var17_intLifetime2 = var17_intLifetime2 + (-var19 + param8.fullWidth >> 1);
          if (var21Lifetime1 < 0) {
            param8.drawScaled(var17_intLifetime2, var18Lifetime2, var19, var20);
            if (var24 == 0) {
              return;
            }
          }
          param8.drawScaledWithIntensity(var17_intLifetime2, var18Lifetime2, var19, var20, var21Lifetime1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_57_0 = var17;
          stackIn_57_1 = new StringBuilder().append("pd.GA(");
          if (param0 == null) {
            stackIn_58_2 = "null";
          } else {
            stackIn_58_2 = "{...}";
          }
          stackIn_61_1 = ((StringBuilder) (Object) stackIn_57_1).append(stackIn_58_2).append(',');
          if (param1 == null) {
            stackIn_62_2 = "null";
          } else {
            stackIn_62_2 = "{...}";
          }
          stackIn_65_1 = ((StringBuilder) (Object) stackIn_61_1).append(stackIn_62_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          stackIn_77_1 = ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',').append(param9).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_57_0), ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(')').toString());
        }
    }

    private final boolean isMenuOptionEnabled(int param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (3 == this.screenId) {
            if (0 == param0 &&
              TextFieldValidator.field_j == 0) {
              return false;
            }
            if (param0 == 2 &&
              ~TextFieldValidator.field_j == ~(-1 + ClientTimingAndPlayback.field_b.length)) {
              return false;
            }
          }
          var3_int = -37 / ((-68 - param1) / 38);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.A(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawAnimatedCharacterPreview(byte param0, int param1, int param2, int param3, int param4, boolean param5, int param6) {
        LevelEntity dupTemp$0 = null;
        LevelEntity dupTemp$1 = null;
        LevelEntity dupTemp$2 = null;
        LevelEntity dupTemp$3 = null;
        LevelEntity dupTemp$4 = null;
        int stackIn_8_0 = 0;
        int stackIn_25_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        var16 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param5) {
            SoftwareRasterizer.saveClip(DebouncedFieldValidator.field_f);
          }
          this.initializeCharacterPreviews(false);
          var8_int = DisplayMode.isActionAnimationState((byte) 109, ResourceArchive.field_n[param4].field_L) ? 1 : 0;
          stackIn_8_0 = (ResourceArchive.field_n[param4].field_L != 17) ? 0 : 1;
          var9 = stackIn_8_0;
          var10 = 0;
          var10Lifetime1 = NanoFrameTimer.field_l ? 1 : 0;
          NanoFrameTimer.field_l = false;
          if (var8_int == 0 &&
            var9 == 0) {
            ResourceArchive.field_n[param4].field_L = 3;
            ResourceArchive.field_n[param4].field_kb = 0;
          }
          boolean decompiledFrameRemainder0 = true;
          if (var9 == 0) {
            CommonInterfaceAssets.field_c = param4;
            ResourceArchive.field_n[param4].updatePlayerAnimationFrame(false, false);
            ResourceArchive.field_n[param4].drawPlayerAnimationFrame(CollectedSealAndAchievementState.field_a[param4], 32, 128, (int[]) null, 0, -20861, 64, 0);
            if (NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][param4] - 1 <= ResourceArchive.field_n[param4].field_kb) {
              ResourceArchive.field_n[param4].field_kb = NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][param4] - 1;
            }
            var11 = EmailAndAppletSupport.field_e[ResourceArchive.field_n[param4].field_L];
            var12 = LoginAndHighscoreState.field_d[param4][var11][ResourceArchive.field_n[param4].field_kb][0];
            var13 = 2 * HighscoreQuery.field_u[param4][var11][ResourceArchive.field_n[param4].field_kb] - 1;
            stackIn_25_0 = (var13 > -ResourceArchive.field_n[param4].field_p + AccountServiceResult.field_k) ? 0 : 1;
            var14 = stackIn_25_0;
            var15 = FullscreenNoticeType.field_j[param4][var11][ResourceArchive.field_n[param4].field_kb] ? 1 : 0;
            if (var14 != 0 &&
              var15 != 0) {
              if (ResourceArchive.field_n[param4].field_L != 10 ||
                var12 == 17) {
                if (ResourceArchive.field_n[param4].field_L == 9 &&
                  var12 != 17) {
                  dupTemp$0 = ResourceArchive.field_n[param4];
                  dupTemp$0.field_kb = dupTemp$0.field_kb + 1;
                  ResourceArchive.field_n[param4].field_p = AccountServiceResult.field_k;
                  decompiledFrameRemainder0 = (var16 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (ResourceArchive.field_n[param4].field_L == 7) {
                    var12 = 17;
                  }
                  ResourceArchive.field_n[param4].field_L = var12;
                  ResourceArchive.field_n[param4].field_kb = 0;
                  dupTemp$1 = ResourceArchive.field_n[param4];
                  dupTemp$1.field_p = dupTemp$1.field_p + (1 + var13);
                  if (var16 != 0) {
                    dupTemp$2 = ResourceArchive.field_n[param4];
                    dupTemp$2.field_kb = dupTemp$2.field_kb + 1;
                    ResourceArchive.field_n[param4].field_p = AccountServiceResult.field_k;
                    if (var14 != 0) {
                      dupTemp$3 = ResourceArchive.field_n[param4];
                      dupTemp$3.field_kb = dupTemp$3.field_kb + 1;
                      dupTemp$4 = ResourceArchive.field_n[param4];
                      dupTemp$4.field_p = dupTemp$4.field_p + (1 + var13);
                    }
                  }
                }
              } else {
                dupTemp$2 = ResourceArchive.field_n[param4];
                dupTemp$2.field_kb = dupTemp$2.field_kb + 1;
                ResourceArchive.field_n[param4].field_p = AccountServiceResult.field_k;
                if ((var16 != 0) &&
                  (var14 != 0)) {
                  dupTemp$3 = ResourceArchive.field_n[param4];
                  dupTemp$3.field_kb = dupTemp$3.field_kb + 1;
                  dupTemp$4 = ResourceArchive.field_n[param4];
                  dupTemp$4.field_p = dupTemp$4.field_p + (1 + var13);
                }
              }
            } else {
              if (var14 != 0) {
                dupTemp$3 = ResourceArchive.field_n[param4];
                dupTemp$3.field_kb = dupTemp$3.field_kb + 1;
                dupTemp$4 = ResourceArchive.field_n[param4];
                dupTemp$4.field_p = dupTemp$4.field_p + (1 + var13);
              }
            }
          }
          if (!param5) {
            NanoFrameTimer.field_l = var10Lifetime1 != 0;
            return;
          }
          SectorCacheStore.field_f.bindAsTarget(-98);
          SoftwareRasterizer.restoreClip(DebouncedFieldValidator.field_f);
          var11Lifetime1 = CollectedSealAndAchievementState.field_a[param4].fullWidth;
          var12Lifetime1 = CollectedSealAndAchievementState.field_a[param4].fullHeight;
          if (param0 != 42) {
            field_h = (AccountServiceResult) null;
          }
          var13Lifetime1 = param3 - var12Lifetime1 >> 1;
          var14Lifetime1 = param1 - var11Lifetime1 >> 1;
          param2 = var14Lifetime1 + param2;
          param6 = var13Lifetime1 + param6;
          CollectedSealAndAchievementState.field_a[param4].drawTransparent(param2, param6);
          NanoFrameTimer.field_l = var10Lifetime1 != 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var8), "pd.Q(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    private final void drawCharacterSelectionTransition(byte param0) {
        RuntimeException runtimeException = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var37 = 0;
        int stackIn_71_0 = 0;
        int stackIn_71_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        int var3 = 0;
        int var9 = 0;
        int var10 = 0;
        Sprite var11 = null;
        Sprite[] var12 = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16_int = 0;
        String var16 = null;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        var37 = TorChallenge.field_F ? 1 : 0;
        try {
          var6 = -1;
          if (param0 != -105) {
            return;
          }
          var7 = -1;
          var8 = 7;
          var4 = TextLayout.field_d[8][7];
          var5 = TextLayout.field_d[8][8];
          FieldValidationStatus.drawConfiguredPanelFrame(2, 8, var5, SpriteAndPanelRenderSupport.field_b, var4);
          FullscreenNoticeType.field_b = -1;
          if (DualLinkNodeHashTable.field_f >> 2 <= ViewportSizingController.field_b) {
            if (!(ViewportSizingController.field_b >= (DualLinkNodeHashTable.field_f >> 2)) ||
              !(ViewportSizingController.field_b < DualLinkNodeHashTable.field_f >> 1)) {
              if (!(DualLinkNodeHashTable.field_f >> 1 <= ViewportSizingController.field_b) ||
                !(ViewportSizingController.field_b < (DualLinkNodeHashTable.field_f >> 2) * 3)) {
                if (3 * (DualLinkNodeHashTable.field_f >> 2) > ViewportSizingController.field_b) {
                  return;
                }
                this.drawMenuOptionPanel(-(3 * (DualLinkNodeHashTable.field_f >> 2)) + ViewportSizingController.field_b, -1, DualLinkNodeHashTable.field_f >> 2, -124);
                if (var37 == 0) {
                  return;
                }
              }
              var12 = ValidationStatusWidget.field_cb[0];
              var4 = RankingQuery.field_j[2];
              var3 = RankingQuery.field_j[1];
              var7 = 255 * (-(DualLinkNodeHashTable.field_f >> 1) + ViewportSizingController.field_b) / (DualLinkNodeHashTable.field_f >> 2);
              var5 = RankingQuery.field_j[3];
              var2_int = RankingQuery.field_j[0];
              GzipDecoder.drawNineSlice(var12, var5, var4, (byte) -67, var3, var2_int);
              var13 = RankingQuery.field_j[0];
              var14 = RankingQuery.field_j[1];
              var15 = RankingQuery.field_j[2];
              var13 = var13 + var8;
              var15 = -(var8 * 2) + var15;
              var11 = AsyncUrlDownload.field_m[1 + OverlayLayoutState.field_b];
              var14 = var8 + var14;
              var16_int = RankingQuery.field_j[3];
              var16_int = var16_int - var8 * 2;
              SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
              SoftwareRasterizer.setClip(var13, var14, var15 + var13, var16_int + var14);
              var15 = RankingQuery.field_j[2];
              var14 = RankingQuery.field_j[1];
              var13 = RankingQuery.field_j[0];
              var16_int = RankingQuery.field_j[3];
              var13 = (var15 - var11.fullWidth >> 1) + var13;
              var14 = (-var11.fullHeight + var16_int >> 1) + var14;
              if (OverlayLayoutState.field_b == 0) {
                var14 += 96;
                var13 -= 32;
              }
              var11.drawTransparent(var13, var14);
              SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
              var12[0].drawTransparent(var2_int, var3);
              var12[2].drawTransparent(var4 + var2_int - var12[2].fullWidth, var3);
              var12[6].drawTransparent(var2_int, -var12[6].fullHeight + var5 + var3);
              var12[8].drawTransparent(var4 + var2_int - var12[2].fullWidth, -var12[6].fullHeight + var5 + var3);
              if (var37 == 0) {
                return;
              }
            }
            var13 = LabeledWidgetContainer.field_I[OverlayLayoutState.field_b][0];
            var14 = LabeledWidgetContainer.field_I[OverlayLayoutState.field_b][1];
            var15 = LabeledWidgetContainer.field_I[OverlayLayoutState.field_b][2];
            var16_int = LabeledWidgetContainer.field_I[OverlayLayoutState.field_b][3];
            var17 = RankingQuery.field_j[0];
            var18 = RankingQuery.field_j[1];
            var19 = RankingQuery.field_j[2];
            var20 = RankingQuery.field_j[3];
            var21 = var13;
            var22 = var14;
            var23 = var15;
            var24 = var16_int;
            var25 = var17;
            var26 = var18;
            var27 = var19;
            var28 = var20;
            var11 = AsyncUrlDownload.field_m[OverlayLayoutState.field_b + 1];
            var14 = 32 + (var14 + ((var16_int >> 1) - (var11.fullHeight >> 1) >> 1));
            var13 = (-(var11.fullWidth >> 1) + var15 >> 1) + var13;
            var16_int = var11.fullHeight >> 1;
            var17 = (-var11.fullWidth + var19 >> 1) + var17;
            var18 = (-var11.fullHeight + var20 >> 1) + var18;
            var15 = var11.fullWidth >> 1;
            if (OverlayLayoutState.field_b == 0) {
              var14 += 48;
              var18 += 96;
              var17 -= 32;
              var13 -= 16;
            }
            var20 = var11.fullHeight;
            var19 = var11.fullWidth;
            var29 = (ViewportSizingController.field_b - (DualLinkNodeHashTable.field_f >> 2)) * (var17 - var13) / (DualLinkNodeHashTable.field_f >> 2) + var13;
            var30 = (-(DualLinkNodeHashTable.field_f >> 2) + ViewportSizingController.field_b) * (-var14 + var18) / (DualLinkNodeHashTable.field_f >> 2) + var14;
            var31 = (ViewportSizingController.field_b - (DualLinkNodeHashTable.field_f >> 2)) * (-var15 + var19) / (DualLinkNodeHashTable.field_f >> 2) + var15;
            var32 = var16_int + (-(DualLinkNodeHashTable.field_f >> 2) + ViewportSizingController.field_b) * (-var16_int + var20) / (DualLinkNodeHashTable.field_f >> 2);
            var35 = var23 - (-((-(DualLinkNodeHashTable.field_f >> 2) + ViewportSizingController.field_b) * (var27 - var23) / (DualLinkNodeHashTable.field_f >> 2)) + 2 * var8);
            var34 = var8 + (ViewportSizingController.field_b - (DualLinkNodeHashTable.field_f >> 2)) * (var26 - var22) / (DualLinkNodeHashTable.field_f >> 2) + var22;
            var33 = var8 + (ViewportSizingController.field_b - (DualLinkNodeHashTable.field_f >> 2)) * (var25 - var21) / (DualLinkNodeHashTable.field_f >> 2) + var21;
            var12 = ValidationStatusWidget.field_cb[0];
            var36 = -(2 * var8) + (var24 + (var28 - var24) * (-(DualLinkNodeHashTable.field_f >> 2) + ViewportSizingController.field_b) / (DualLinkNodeHashTable.field_f >> 2));
            GzipDecoder.drawNineSlice(var12, var36 + 2 * var8, var8 * 2 + var35, (byte) 55, -var8 + var34, -var8 + var33);
            SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
            SoftwareRasterizer.setClip(var33, var34, var35 + var33, var36 + var34);
            var11.drawScaled(var29, var30, var31, var32);
            SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
            var12[0].drawTransparent(var33 - var8, var34 - var8);
            var12[2].drawTransparent(var8 + var33 + var35 - var12[2].fullWidth, -var8 + var34);
            var12[6].drawTransparent(var33 - var8, var36 + var34 + var8 - var12[6].fullHeight);
            var12[8].drawTransparent(-var12[2].fullWidth + var8 + (var33 + var35), -var12[6].fullHeight + var8 + (var36 + var34));
            if (var37 == 0) {
              return;
            }
          }
          var13 = 0;
          while (var13 < 3) {
            stackIn_71_0 = ~OverlayLayoutState.field_b;
            stackIn_71_1 = ~var13;
            if (var37 != 0) {
              return;
            }
            if (stackIn_71_0 != stackIn_71_1 ||
              var37 != 0) {
              var6 = -1;
              var7 = -1;
              var4 = LabeledWidgetContainer.field_I[var13][2];
              var2_int = LabeledWidgetContainer.field_I[var13][0];
              var3 = LabeledWidgetContainer.field_I[var13][1];
              var5 = LabeledWidgetContainer.field_I[var13][3];
              var9 = var3 + var5;
              var12 = ValidationStatusWidget.field_cb[0];
              var11 = AsyncUrlDownload.field_m[var13 + 1];
              var10 = (-var3 + var9) * ViewportSizingController.field_b / (DualLinkNodeHashTable.field_f >> 2);
              var3 = var3 + var10;
              var7 = 255 * (-ViewportSizingController.field_b + (DualLinkNodeHashTable.field_f >> 2)) / (DualLinkNodeHashTable.field_f >> 2);
              if (LocalizedClientText.field_d == null) {
                LocalizedClientText.field_d = new Sprite(640, 480);
              }
              LocalizedClientText.field_d.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              GzipDecoder.drawNineSlice(var12, var5, var4, (byte) -55, var3, var2_int);
              var3 = var8 + var3;
              SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
              var2_int = var8 + var2_int;
              SoftwareRasterizer.intersectClip(var2_int, var3, -(2 * var8) + var4 + var2_int, (var5 >> 1) + (var3 - var8));
              var2_int = LabeledWidgetContainer.field_I[var13][0];
              var3 = LabeledWidgetContainer.field_I[var13][1];
              var2_int = (var4 - (var11.fullWidth >> 1) >> 1) + var2_int;
              var3 = (-(var11.fullHeight >> 1) + (var5 >> 1) >> 1) + (var3 + 32);
              var3 = var3 + var10;
              if (var13 == 0) {
                var2_int -= 16;
                var3 += 48;
              }
              SpriteRasterEffects.drawHalfSizeAreaAveraged(var11, var2_int, var3);
              SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
              var14 = AccountServiceResult.field_j[0];
              var2_int = TextLayout.field_d[8][1] + (TextLayout.field_d[8][7] + TextLayout.field_d[8][5]) * var13;
              var3 = TextLayout.field_d[8][3];
              var4 = TextLayout.field_d[8][7];
              var5 = TextLayout.field_d[8][8];
              var15 = AccountServiceResult.field_j[1];
              var2_int = -(-var4 + var14 >> 1) + var2_int;
              var3 = var3 - (-var5 + var15 >> 1);
              SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
              var3 = var3 + var10;
              SoftwareRasterizer.intersectClip(0, var3, 640, var9 - var12[7].fullHeight);
              SpriteDecodeAndPreviewSupport.field_a.drawTransparent(var2_int, var3);
              var17 = var13;
              switch ((var37 == 0
                || var17 == 2
                ) ? var17 : -1) {
                case 0:
                  var16 = AsyncUrlDownload.field_c[28][0];
                  {
                    break;
                  }
                case 1:
                  var16 = AsyncUrlDownload.field_c[29][0];
                  {
                    break;
                  }
                case 2:
                  var16 = AsyncUrlDownload.field_c[30][0];
                  {
                    break;
                  }
                default:
                  var16 = AsyncUrlDownload.field_c[28][0];
              }
              var17 = 24;
              ArchiveIndex.field_x.drawCentred(var16, (var14 >> 1) + var2_int, 18 + (var3 + (-var17 + var5 >> 1)), 0, -1);
              var3 = TextLayout.field_d[8][3] + TextLayout.field_d[8][8];
              var2_int = LabeledWidgetContainer.field_I[var13][0];
              var4 = LabeledWidgetContainer.field_I[var13][2];
              var5 = CollectedSealAndAchievementState.field_a[OverlayLayoutState.field_b].fullHeight;
              var3 = var3 + var10;
              this.drawAnimatedCharacterPreview((byte) 42, var4, 0, var5, var13, false, 0);
              LocalizedClientText.field_d.bindAsRenderTarget();
              CollectedSealAndAchievementState.field_a[OverlayLayoutState.field_b].drawTransparent(var2_int, var3);
              SectorCacheStore.field_f.bindAsTarget(113);
              LocalizedClientText.field_d.drawTransparentWithOpacity(0, 0, var7);
            }
            var13++;
          }
          var13 = 0;
          while (true) {
            stackIn_71_0 = 3;
            stackIn_71_1 = var13;
            if (stackIn_71_0 <= stackIn_71_1) {
              break;
            }
            if (var37 != 0) {
              return;
            }
            if (~var13 == ~OverlayLayoutState.field_b) {
              var5 = LabeledWidgetContainer.field_I[var13][3];
              var4 = LabeledWidgetContainer.field_I[var13][2];
              var2_int = LabeledWidgetContainer.field_I[var13][0];
              var3 = LabeledWidgetContainer.field_I[var13][1];
              var6 = -1;
              var6 = ViewportSizingController.field_b * 255 / (DualLinkNodeHashTable.field_f >> 2);
              var9 = var3 + var5;
              var12 = ValidationStatusWidget.field_cb[0];
              var11 = AsyncUrlDownload.field_m[var13 + 1];
              if (LocalizedClientText.field_d == null) {
                LocalizedClientText.field_d = new Sprite(640, 480);
              }
              GzipDecoder.drawNineSlice(var12, var5, var4, (byte) 69, var3, var2_int);
              var14 = AccountServiceResult.field_j[0];
              var3 = TextLayout.field_d[8][3];
              var5 = TextLayout.field_d[8][8];
              var15 = AccountServiceResult.field_j[1];
              var2_int = TextLayout.field_d[8][1] + var13 * (TextLayout.field_d[8][5] + TextLayout.field_d[8][7]);
              var4 = TextLayout.field_d[8][7];
              var2_int = var2_int - (-var4 + var14 >> 1);
              var10 = (-var3 + var9) * ViewportSizingController.field_b / (DualLinkNodeHashTable.field_f >> 2);
              var3 = var3 - (var15 - var5 >> 1);
              SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
              var3 = var3 + var10;
              SoftwareRasterizer.intersectClip(0, var3, 640, -var12[7].fullHeight + var9);
              SpriteDecodeAndPreviewSupport.field_a.drawTransparent(var2_int, var3);
              var17 = var13;
              switch (var17) {
                case 0:
                  var16 = AsyncUrlDownload.field_c[28][0];
                  {
                    break;
                  }
                case 1:
                  var16 = AsyncUrlDownload.field_c[29][0];
                  {
                    break;
                  }
                case 2:
                  var16 = AsyncUrlDownload.field_c[30][0];
                  {
                    break;
                  }
                default:
                  var16 = AsyncUrlDownload.field_c[28][0];
              }
              var17 = 24;
              ArchiveIndex.field_x.drawCentred(var16, var2_int + (var14 >> 1), var3 + ((var5 - var17 >> 1) + 18), 0, -1);
              var3 = TextLayout.field_d[8][8] + TextLayout.field_d[8][3];
              var2_int = LabeledWidgetContainer.field_I[var13][0];
              var5 = CollectedSealAndAchievementState.field_a[OverlayLayoutState.field_b].fullHeight;
              var4 = LabeledWidgetContainer.field_I[var13][2];
              var3 = var10 + var3;
              this.drawAnimatedCharacterPreview((byte) 42, var4, var2_int, var5, var13, true, var3);
              SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
              LocalizedClientText.field_d.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              var4 = LabeledWidgetContainer.field_I[var13][2];
              var5 = LabeledWidgetContainer.field_I[var13][3];
              var2_int = LabeledWidgetContainer.field_I[var13][0];
              var3 = LabeledWidgetContainer.field_I[var13][1];
              var2_int = var8 + var2_int;
              SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
              var3 = var8 + var3;
              SoftwareRasterizer.intersectClip(var2_int, var3, -(2 * var8) + (var2_int + var4), -TextLayout.field_d[8][8] + ((var5 >> 1) + var3) + var10 - var8);
              var2_int = LabeledWidgetContainer.field_I[var13][0];
              var2_int = (var4 - (var11.fullWidth >> 1) >> 1) + var2_int;
              var3 = LabeledWidgetContainer.field_I[var13][1];
              var3 = var3 + ((-(var11.fullHeight >> 1) + (var5 >> 1) >> 1) + 32);
              if (var13 == 0) {
                var2_int -= 16;
                var3 += 48;
              }
              SpriteRasterEffects.drawHalfSizeAreaAveraged(var11, var2_int, var3);
              SectorCacheStore.field_f.bindAsTarget(122);
              LocalizedClientText.field_d.drawBlendedTowardColor(0, 0, var6, 16777215);
            }
            var13++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "pd.PA(" + param0 + ')');
        }
    }

    private final void drawCutsceneTextPanel(int param0, int param1, byte param2, int param3, int param4) {
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        String[] var7 = null;
        String var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        var20 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param2 <= 54) {
            this.drawScrollingTowerBackdrop(false, false, 104, true, false, (Sprite) null);
          }
          if (!GameClientBase.isOfflineMode(-88) &&
            UiComponent.field_o > 0) {
            stackIn_11_0 = 0;
          } else {
            stackIn_11_0 = 1;
          }
          var6_int = stackIn_11_0;
          if (var6_int != 0) {
            var7 = TriangleMesh.field_b[0];
          }
          if (var6_int == 0 ||
            var20 != 0) {
            var7 = TriangleMesh.field_b[1];
          }
          var8 = var7[0] + LinkTextRenderer.field_a[OverlayLayoutState.field_b] + var7[1];
          var9 = 384;
          var10 = ArchiveIndex.field_x.lineCount(var8, var9);
          var11 = 26;
          var12 = var11 * var10;
          var13 = -var9 + 640 >> 1;
          var14 = 120;
          var15 = MarkedSliderRenderer.field_m[0].fullWidth;
          var16 = MarkedSliderRenderer.field_m[0].fullHeight;
          var18 = -1;
          var19 = -param1 + param4;
          if (param0 > param3) {
            return;
          }
          var17 = param3 - param0;
          if (param4 < var17) {
            return;
          }
          if (var17 < param1) {
            var18 = var17 * 256 / param1;
          }
          if (var19 < var17) {
            var17 = param4 - var17;
            var18 = var17 * 256 / param1;
          }
          if (var18 >= 0) {
            TowerAndPanelRenderSupport.drawNineSliceFrameWithOpacity(var18, -(2 * var15) + var13, -(2 * var16) + var14, var12 + 4 * var16, true, var9 + 4 * var15, MarkedSliderRenderer.field_m);
            ArchiveIndex.field_x.drawParagraphAlpha(var8, var13, var14, var9, var12, 0, -1, var18, 0, 0, 26);
            if (var20 == 0) {
              return;
            }
          }
          GzipDecoder.drawNineSlice(MarkedSliderRenderer.field_m, var16 * 4 + var12, 4 * var15 + var9, (byte) -66, -(var16 * 2) + var14, var13 - var15 * 2);
          ArchiveIndex.field_x.drawParagraph(var8, var13, var14, var9, var12, 0, -1, 0, 0, 26);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var6), "pd.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void drawScrollingTowerBackdrop(boolean param0, boolean param1, int param2, boolean param3, boolean param4, Sprite param5) {
        RuntimeException stackIn_76_0 = null;
        StringBuilder stackIn_76_1 = null;
        String stackIn_77_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var7_intLifetime1;
        int var8Lifetime1;
        try {
          var7_int = 0;
          if (param2 != -15318) {
            field_i = (Sprite) null;
          }
          var8 = 0;
          var9 = 0;
          var10 = 0;
          var11 = 1568 + SecondaryNodeDeque.field_h * 256 - 1;
          var12 = 0;
          var13 = SecondaryNodeDeque.field_h;
          if (!param0) {
            var12 = BenefitsAndTileCollisionState.field_i ? 1 : 0;
            BenefitsAndTileCollisionState.field_i = false;
          }
          var14 = -1;
          if (this.screenId == 10) {
            if (GameApplet.field_p) {
              GameApplet.field_p = false;
              if (MenuSelectionInput.field_c >= 0 &&
                6 > MenuSelectionInput.field_c) {
                var13 = MenuSelectionInput.field_c;
              }
              if (var13 < 0 ||
                var13 >= 6) {
                var13 = 0;
              }
              TowerProjectionSetup.initializeTowerProjection(var13, -22081);
            }
            if (0 < RichTextLayout.field_j) {
              var14 = RichTextLayout.field_j * 255 / 25;
            }
            if (RichTextLayout.field_j < 0) {
              var14 = (25 + RichTextLayout.field_j) * 255 / 25;
            }
          }
          if (!ArchiveNetworkClient.field_q) {
            if (null != SpriteAndPanelRenderSupport.field_i) {
              SavedRasterState.field_m = SpriteAndPanelRenderSupport.field_i;
              if (TorChallenge.field_F) {
                TowerProjectionSetup.initializeTowerProjection(var13, -22081);
                ArchiveNetworkClient.field_q = true;
              }
            } else {
              TowerProjectionSetup.initializeTowerProjection(var13, -22081);
              ArchiveNetworkClient.field_q = true;
            }
          }
          DialogMessagePane.field_N = DialogMessagePane.field_N + 1;
          if (param3) {
            SavedGameUpdate.field_n = SavedGameUpdate.field_n + PointerAndTowerProjectionSupport.field_i;
          }
          if (DialogMessagePane.field_N >= 2048) {
            DialogMessagePane.field_N = 0;
          }
          if (SavedGameUpdate.field_n < 0) {
            PointerAndTowerProjectionSupport.field_i = 1;
            SavedGameUpdate.field_n = 0;
          }
          if (var11 <= SavedGameUpdate.field_n) {
            PointerAndTowerProjectionSupport.field_i = -1;
            SavedGameUpdate.field_n = var11 - 1;
          }
          var7_intLifetime1 = DialogMessagePane.field_N;
          var8Lifetime1 = SavedGameUpdate.field_n;
          if (BenefitsAndTileCollisionState.field_i) {
            BenefitsAndTileCollisionState.field_i = false;
          }
          if (param1) {
            SavedRasterState.field_m.drawTowerScene(false, 18, false, param5, 3, var7_intLifetime1, var8Lifetime1, var9, var10);
          }
          if (param4) {
            SavedRasterState.field_m.drawTowerScene(false, 18, false, param5, 6, var7_intLifetime1, var8Lifetime1, var9, var10);
          }
          if (var14 >= 0 &&
            var14 < 256) {
            AccountRegistrationPanel.scaleRasterBrightness(var14, true);
          }
          if (!param0) {
            BenefitsAndTileCollisionState.field_i = var12 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_76_0 = var7;
          stackIn_76_1 = new StringBuilder().append("pd.SA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_77_2 = "null";
          } else {
            stackIn_77_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_76_0), ((StringBuilder) (Object) stackIn_76_1).append(stackIn_77_2).append(')').toString());
        }
    }

    private final String drawHighscoreListFrame(int param0, int param1, byte param2, BinaryBitmapFont param3) {
        String var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = SecondaryNodeDeque.field_b;
          var6 = (param3.stringWidth("10. ") >> 1) + DebouncedFieldValidator.field_i[0].fullWidth;
          GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, DebouncedFieldValidator.field_i[6].fullHeight + param0 * param1 + DebouncedFieldValidator.field_i[0].fullHeight, var6 * 2 + 315, (byte) -81, 123 - DebouncedFieldValidator.field_i[0].fullHeight, -var6 + 162);
          if (param2 == 6) {
            stackIn_4_0 = var5;
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_8_0 = var5_ref;
          stackIn_8_1 = new StringBuilder().append("pd.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void drawMenuFrameWithOptionalHighlight(int param0, int param1, int param2, int param3, int param4, boolean param5, Sprite[] param6) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        try {
          if (param5) {
            this.drawCutsceneLayersWithShrinkingSprite((Sprite) null, (int[]) null, -42, 68, (IndexedSprite) null, -99, (int[]) null, 94, (Sprite) null, -113, 77, (int[]) null, (byte) -56, false, 38, 44);
          }
          if (param2 >= 0) {
            TowerAndPanelRenderSupport.drawNineSliceFrameWithOpacity(param2, param1, param4, param0, true, param3, param6);
            if (!TorChallenge.field_F) {
              return;
            }
          }
          GzipDecoder.drawNineSlice(param6, param0, param3, (byte) 84, param4, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_13_0 = var8;
          stackIn_13_1 = new StringBuilder().append("pd.UA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final void resetCharacterPreviewAnimations(boolean param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (null == ResourceArchive.field_n) {
            return;
          }
          if (param0) {
            this.field_g = 91;
          }
          var2_int = 0;
          while (var2_int < 3) {
            ResourceArchive.field_n[var2_int].field_L = 0;
            ResourceArchive.field_n[var2_int].field_p = AccountServiceResult.field_k;
            ResourceArchive.field_n[var2_int].field_kb = 0;
            var2_int++;
            if (var3 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.NA(" + param0 + ')');
        }
    }

    private final void drawScreenBackdrop(boolean param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (TextLayout.field_d[param1][17] == 2) {
            return;
          }
          if (TextLayout.field_d[param1][17] == 0) {
            SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 25, 2048, 14022908, 10533565);
            SoftwareRasterizer.fillRectangleVerticalGradient(615, 0, 25, 2048, 14022908, 10533565);
            if (null != SavedRasterState.field_m) {
              MouseWheelInput.drawScrollingBackgroundClouds(DialogMessagePane.field_N, SavedGameUpdate.field_n, -15516);
            }
            this.drawScrollingTowerBackdrop(false, true, -15318, true, true, (Sprite) null);
          }
          if (TextLayout.field_d[param1][17] == 1) {
            if (-1 != FieldValidationStatus.field_g &&
              FieldValidationStatus.field_g != 4 &&
              FieldValidationStatus.field_g != 5) {
              this.drawCutscene((byte) 46);
              SoftwareRasterizer.softenRaster();
              if (TorChallenge.field_F) {
                ViewportSizingController.refreshMenuDialogs(-1, -1, true, 119, false);
              }
            } else {
              ViewportSizingController.refreshMenuDialogs(-1, -1, true, 119, false);
            }
          }
          if (param0) {
            this.field_j = -41;
          }
          if (TextLayout.field_d[param1][17] == 3) {
            SectorCacheStore.field_f.bindAsTarget(112);
            GzipDecoder.drawNineSlice(DualLinkNodeHashTable.field_k, FrameTimingAndBossAssets.field_f[3], FrameTimingAndBossAssets.field_f[2], (byte) 121, FrameTimingAndBossAssets.field_f[1], FrameTimingAndBossAssets.field_f[0]);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.WA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawInstructionsPage(int param0) {
        int stackIn_48_0 = 0;
        int stackIn_48_1 = 0;
        int stackIn_155_0 = 0;
        int stackIn_155_1 = 0;
        int stackIn_169_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String var10 = null;
        String[] var11_ref_String__ = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        String var15 = null;
        int var15_int = 0;
        boolean[][] var15_array = null;
        int var16_int = 0;
        String var16 = null;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var6Lifetime1;
        int var7Lifetime1;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var16_intLifetime1;
        int var17Lifetime1;
        int var17Lifetime2;
        int var18Lifetime1;
        int var19Lifetime1;
        int var6Lifetime1Lifetime1;
        int var6Lifetime1Lifetime2;
        int var7Lifetime1Lifetime1;
        int var7Lifetime1Lifetime2;
        int var11Lifetime1Lifetime1;
        int var11Lifetime2Lifetime1;
        int var11Lifetime2Lifetime2;
        int var11Lifetime2Lifetime3;
        int var11Lifetime2Lifetime4;
        int var12Lifetime1Lifetime1;
        int var12Lifetime1Lifetime2;
        int var13Lifetime1Lifetime1;
        int var13Lifetime1Lifetime2;
        int var14Lifetime1Lifetime1;
        int var14Lifetime1Lifetime2;
        int var18Lifetime1Lifetime1;
        var21 = TorChallenge.field_F ? 1 : 0;
        try {
          var8 = SecondaryNodeDequeIterator.field_e.field_K + SecondaryNodeDequeIterator.field_e.field_x;
          var9 = (-(DebouncedFieldValidator.field_i[0].fullWidth * 2) + 557) / 3;
          if (MenuFontResources.field_e == null) {
            DebouncedFieldValidator.configureInlineKeySprites(-123);
          }
          boolean decompiledFrameCompleted1 = true;
          GzipDecoder.drawNineSlice(AccountRegistrationPanel.field_J, 298, 640, (byte) -98, 112, 0);
          GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, 262, 557, (byte) -80, 129, 47);
          var5 = 26;
          var10 = RasterBuffer.helpTopicTitles[TextFieldValidator.field_j];
          var2_int = DebouncedFieldValidator.field_i[0].fullWidth + 63;
          var3 = 129 - (-var5 + 6) + (DebouncedFieldValidator.field_i[0].fullHeight + 8);
          ArchiveIndex.field_x.drawString(var10, var2_int, var3, 0, -1);
          if (ClientTimingAndPlayback.field_b[TextFieldValidator.field_j] != null) {
            var11_ref_String__ = new String[16];
            var12 = SecondaryNodeDequeIterator.field_e.wrapText(ClientTimingAndPlayback.field_b[TextFieldValidator.field_j], new int[]{-32 - DebouncedFieldValidator.field_i[2].fullWidth + (-DebouncedFieldValidator.field_i[0].fullWidth + 557)}, var11_ref_String__);
            var13 = 0;
            var14 = var3 + (var5 + 4);
            while (var13 < var12) {
              var3 = var14;
              SecondaryNodeDequeIterator.field_e.drawString(var11_ref_String__[var13], var2_int, var14, 0, -1);
              var14 = var14 + var5 * 2 / 3;
              var13++;
              if (var21 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
            }
            if (decompiledFrameCompleted1) {
              var3 = var3 + SecondaryNodeDequeIterator.field_e.field_K;
            }
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder0 = true;
          var4 = -DebouncedFieldValidator.field_i[0].fullWidth + 557 + (-DebouncedFieldValidator.field_i[2].fullWidth - 32);
          var2_intLifetime1 = (525 + (-DebouncedFieldValidator.field_i[0].fullWidth - DebouncedFieldValidator.field_i[2].fullWidth)) / 2 + 47 + DebouncedFieldValidator.field_i[0].fullWidth + 16;
          if (0 == TextFieldValidator.field_j) {
            var3 = -(2 * var5 / 3) + (-TourAndOverlayState.field_a[3].fullHeight + (-DebouncedFieldValidator.field_i[7].fullHeight + 391 - var3)) / 2 + var3;
            var2_intLifetime1 = -(TourAndOverlayState.field_a[3].fullWidth / 2) + var2_intLifetime1;
            TourAndOverlayState.field_a[3].drawTransparent(var2_intLifetime1, var3);
            var3 = var3 + (TourAndOverlayState.field_a[3].fullHeight + 18 + 4);
            var2_intLifetime1 = TourAndOverlayState.field_a[3].fullWidth / 2 + var2_intLifetime1;
            ProxySocketConnector.field_p.drawCentred(ReflectionCheckRequest.field_y, var2_intLifetime1, var3, 8015912, -1);
            decompiledFrameRemainder0 = (var21 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (TextFieldValidator.field_j == 1) {
              var2_intLifetime1 = DebouncedFieldValidator.field_i[0].fullWidth + 47;
              var2_intLifetime1 = var2_intLifetime1 + (-64 + var9 >> 1);
              var3 = 4 + var3;
              var11 = 0;
              while (var11 < 3) {
                var6 = 32 + var2_intLifetime1;
                var7 = var8 + 4 + var3 + 96;
                this.drawInstructionCharacterDemo(-1, var3, 0, 0, var2_intLifetime1, 22158, 50, var11);
                var2_intLifetime1 = var2_intLifetime1 + var9;
                ProxySocketConnector.field_p.drawCentred(LinkTextRenderer.field_a[var11], var6, var7, 8015912, -1);
                var11++;
                if (var21 != 0) {
                  return;
                }
              }
              decompiledFrameRemainder0 = (var21 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (TextFieldValidator.field_j == 2) {
                var12Lifetime1 = AccountServiceResult.field_k % 800 / 200;
                var13Lifetime1 = AccountServiceResult.field_k % 2400 / 800;
                var14Lifetime1 = FullscreenStatusDialog.field_hb[TextFieldValidator.field_j];
                var13Lifetime1 = (LevelSelectionAndSoundState.field_j + var13Lifetime1) % var14Lifetime1;
                var16_int = 0;
                while (true) {
                  if (StandardContentDialog.field_ob.length > var16_int) {
                    var2_intLifetime1 = 16 + DebouncedFieldValidator.field_i[0].fullWidth + 47;
                    var3 = 38 * var16_int + (40 + DebouncedFieldValidator.field_i[0].fullHeight) + (SecondaryNodeDequeIterator.field_e.field_x + 129) + 16;
                    stackIn_48_0 = var16_int;
                    stackIn_48_1 = var12Lifetime1;
                    if (var21 == 0) {
                      if (stackIn_48_0 == stackIn_48_1) {
                        this.pulseMenuIconPalettes(50, true);
                      }
                      var11Lifetime1 = SecondaryNodeDequeIterator.field_e.textHeight(TowerProjectionAndSpriteState.field_d[0][var16_int], var9, 0);
                      SecondaryNodeDequeIterator.field_e.drawParagraph(TowerProjectionAndSpriteState.field_d[0][var16_int], var2_intLifetime1, var3 - SecondaryNodeDequeIterator.field_e.field_x, var9, var11Lifetime1, 0, -1, 0, 0, 0);
                      if (1 == StandardContentDialog.field_ob[var16_int].length) {
                        var15 = StandardContentDialog.field_ob[var16_int][0];
                      } else if (var13Lifetime1 != 2) {
                        var15 = StandardContentDialog.field_ob[var16_int][0];
                      } else {
                        var15 = StandardContentDialog.field_ob[var16_int][1];
                      }
                      var2_intLifetime1 = DebouncedFieldValidator.field_i[0].fullWidth + (47 + var9);
                      var3 = 129 + (SecondaryNodeDequeIterator.field_e.field_x + (DebouncedFieldValidator.field_i[0].fullHeight + 40)) - (-(var16_int * 38) - 14);
                      var11Lifetime1Lifetime1 = SecondaryNodeDequeIterator.field_e.textHeight(var15, var9, 0);
                      SecondaryNodeDequeIterator.field_e.drawParagraph(var15, var2_intLifetime1, -SecondaryNodeDequeIterator.field_e.field_x + var3, var9, var11Lifetime1Lifetime1, 0, -1, 0, 0, 0);
                      if (var16_int == var12Lifetime1) {
                        this.restoreMenuIconPalettes(97);
                      }
                      var16_int++;
                      continue;
                    }
                  } else {
                    var16_int = CommonInterfaceAssets.field_c;
                    var3 = DebouncedFieldValidator.field_i[0].fullHeight + SecondaryNodeDequeIterator.field_e.field_x + 169;
                    CommonInterfaceAssets.field_c = var13Lifetime1;
                    var2_intLifetime1 = -var9 + (-DebouncedFieldValidator.field_i[0].fullWidth + 604) + (-64 + var9 >> 1);
                    stackIn_48_0 = AccountServiceResult.field_k;
                    stackIn_48_1 = 200;
                  }
                  break;
                }
                var17 = stackIn_48_0 % stackIn_48_1;
                var18 = 0;
                var19 = 0;
                if (0 == var12Lifetime1) {
                  var19 = 1;
                  var18 = 0;
                  if (var17 > 100) {
                    var19 = -1;
                  }
                }
                if (1 == var12Lifetime1) {
                  if (var17 < 100) {
                    var18 = 1;
                    if (var21 != 0) {
                      var18 = 2;
                    }
                  } else {
                    var18 = 2;
                  }
                }
                if (var12Lifetime1 == 2) {
                  var18 = 3;
                }
                if (var12Lifetime1 == 3) {
                  var18 = 0;
                  ButtonSpriteRenderer.field_z = true;
                }
                this.drawInstructionCharacterDemo(200, var3, var19, var18, var2_intLifetime1, 22158, 50, var13Lifetime1);
                var3 = 10 + DebouncedFieldValidator.field_i[0].fullHeight + 129;
                var2_intLifetime1 = -16 - DebouncedFieldValidator.field_i[0].fullWidth + 604 - 90;
                if (var12Lifetime1 == 3) {
                  ButtonSpriteRenderer.field_z = false;
                }
                this.drawIconRowWithPulsingSelection(var2_intLifetime1, 2, var13Lifetime1, (byte) 13, 50, 1, 0, var3);
                CommonInterfaceAssets.field_c = var16_int;
                decompiledFrameRemainder0 = (var21 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (TextFieldValidator.field_j != 3) {
                  if (TextFieldValidator.field_j == 4) {
                    var11Lifetime2 = AccountServiceResult.field_k % 1050;
                    var12Lifetime1Lifetime1 = var11Lifetime2 % 350;
                    var13Lifetime1Lifetime1 = var11Lifetime2 / 350;
                    var13Lifetime1Lifetime1 = var13Lifetime1Lifetime1 + LevelSelectionAndSoundState.field_j;
                    var13Lifetime1Lifetime1 = var13Lifetime1Lifetime1 % 3;
                    var14Lifetime1Lifetime1 = var13Lifetime1Lifetime1;
                    var3 = 391 - (DebouncedFieldValidator.field_i[0].fullHeight + 30);
                    var2_intLifetime1 = (-(DebouncedFieldValidator.field_i[0].fullWidth * 2) + 557 >> 1) + DebouncedFieldValidator.field_i[0].fullWidth + 47;
                    var15_int = 0;
                    var16_intLifetime1 = 0;
                    var17Lifetime1 = 0;
                    if (~var13Lifetime1Lifetime1 != ~DraggableWidgetContainer.field_G ||
                      IterableNodeHashTable.field_h == null) {
                      IterableNodeHashTable.field_h = new Sprite(RasterStateAndInterfaceResources.field_f[var13Lifetime1Lifetime1][1].fullWidth, RasterStateAndInterfaceResources.field_f[var13Lifetime1Lifetime1][1].fullHeight);
                      LoginAndClientSupport.field_a = new Sprite(RasterStateAndInterfaceResources.field_f[var13Lifetime1Lifetime1][1].fullWidth, RasterStateAndInterfaceResources.field_f[var13Lifetime1Lifetime1][1].fullHeight);
                      IterableNodeHashTable.field_h.bindAsRenderTarget();
                      RasterStateAndInterfaceResources.field_f[var13Lifetime1Lifetime1][1].drawBlendedTowardColor(0, 0, 0, 47211);
                      SectorCacheStore.field_f.bindAsTarget(105);
                      DraggableWidgetContainer.field_G = var13Lifetime1Lifetime1;
                    }
                    var3 = var3 - IterableNodeHashTable.field_h.fullHeight;
                    if (var12Lifetime1Lifetime1 >= 100) {
                      var17Lifetime1 = 1;
                      var15_int = 4;
                      var16_intLifetime1 = 100 + (-var12Lifetime1Lifetime1 + 250);
                    }
                    if (var12Lifetime1Lifetime1 < 100 ||
                      var21 != 0) {
                      DequeWidgetContainer.field_D = 0;
                      var15_int = 4 * var12Lifetime1Lifetime1 / 100;
                    }
                    var2_intLifetime1 = -(IterableNodeHashTable.field_h.fullWidth >> 1) + var2_intLifetime1;
                    DequeWidgetContainer.field_D = MenuAndAccountSupport.drawPlayerEnergyMeter(var17Lifetime1 != 0, var15_int, var13Lifetime1Lifetime1, var3, var2_intLifetime1, param0 ^ 19, DequeWidgetContainer.field_D, var16_intLifetime1);
                    RasterStateAndInterfaceResources.field_f[var13Lifetime1Lifetime1][0].drawTransparent(var2_intLifetime1, var3);
                    var3 = 10 + (129 + DebouncedFieldValidator.field_i[0].fullHeight);
                    var2_intLifetime1 = -16 + (604 - DebouncedFieldValidator.field_i[0].fullWidth - 90);
                    this.drawIconRowWithPulsingSelection(var2_intLifetime1, 2, var14Lifetime1Lifetime1, (byte) 13, 50, 1, 0, var3);
                    RichTextWidget.field_O = true;
                    decompiledFrameRemainder0 = (var21 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    if (TextFieldValidator.field_j == 5) {
                      var2_intLifetime1 = DebouncedFieldValidator.field_i[0].fullWidth + 47;
                      var3 += 8;
                      var11Lifetime2Lifetime1 = var2_intLifetime1;
                      var12Lifetime1Lifetime1 = var3;
                      var13Lifetime1Lifetime1 = -(2 * DebouncedFieldValidator.field_i[0].fullWidth) + 557;
                      SoftwareRasterizer.saveClip(BenefitsAndVictoryAssets.field_g);
                      SoftwareRasterizer.intersectClip(var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, 240 + var11Lifetime2Lifetime1, 64 + var12Lifetime1Lifetime1);
                      ByteStorage.drawTowerHud(var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, (byte) 107, false, 0);
                      var11Lifetime2Lifetime1 += 16;
                      SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
                      var12Lifetime1Lifetime1 = -SecondaryNodeDequeIterator.field_e.field_K + (TowerWallArtwork.field_f[3] + (var3 + 8 + var8));
                      SecondaryNodeDequeIterator.field_e.drawString(IntrusiveDeque.field_d[0], var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, 0, -1);
                      var11Lifetime2Lifetime1 = var13Lifetime1Lifetime1 + var2_intLifetime1 - 240;
                      var12Lifetime1Lifetime1 = var3;
                      SoftwareRasterizer.intersectClip(var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, var11Lifetime2Lifetime1 + 240, var12Lifetime1Lifetime1 + 64);
                      var11Lifetime2Lifetime1 = var11Lifetime2Lifetime1 - 400;
                      ByteStorage.drawTowerHud(var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, (byte) 93, false, 0);
                      SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
                      var12Lifetime1Lifetime1 = 16 + (var3 + TowerWallArtwork.field_f[3] + var8 - SecondaryNodeDequeIterator.field_e.field_K);
                      var11Lifetime2Lifetime1 = -50 - FullscreenStatusDialog.field_db[2] + (var13Lifetime1Lifetime1 + var2_intLifetime1);
                      var14Lifetime1Lifetime1 = SecondaryNodeDequeIterator.field_e.textHeight(IntrusiveDeque.field_d[1], 220, 0);
                      SecondaryNodeDequeIterator.field_e.drawParagraph(IntrusiveDeque.field_d[1], var11Lifetime2Lifetime1, -SecondaryNodeDequeIterator.field_e.field_x + var12Lifetime1Lifetime1, 220, var14Lifetime1Lifetime1, 0, -1, 0, 0, 0);
                      var12Lifetime1Lifetime1 = -16 + (-GameSocketAndScoreSupport.field_b[3] + 391 - DebouncedFieldValidator.field_i[0].fullHeight);
                      var11Lifetime2Lifetime1 = var2_intLifetime1;
                      SoftwareRasterizer.intersectClip(var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, var11Lifetime2Lifetime1 + 360, GameSocketAndScoreSupport.field_b[3] + (var12Lifetime1Lifetime1 + 16));
                      var12Lifetime1Lifetime1 = 16 + GameSocketAndScoreSupport.field_b[3] + (-480 + var12Lifetime1Lifetime1);
                      ByteStorage.drawTowerHud(var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, (byte) 80, false, 0);
                      var11Lifetime2Lifetime1 = var2_intLifetime1 + 16;
                      SoftwareRasterizer.restoreClip(BenefitsAndVictoryAssets.field_g);
                      var12Lifetime1Lifetime1 = SecondaryNodeDequeIterator.field_e.field_x + (-(var8 * 3) + (-16 - DebouncedFieldValidator.field_i[0].fullHeight)) + (391 - GameSocketAndScoreSupport.field_b[3]);
                      var14Lifetime1Lifetime1 = SecondaryNodeDequeIterator.field_e.textHeight(IntrusiveDeque.field_d[2], 240, 0);
                      SecondaryNodeDequeIterator.field_e.drawParagraph(IntrusiveDeque.field_d[2], var11Lifetime2Lifetime1, var12Lifetime1Lifetime1 - SecondaryNodeDequeIterator.field_e.field_x, 240, var14Lifetime1Lifetime1, 0, -1, 0, 0, 0);
                      var11Lifetime2Lifetime1 = var2_intLifetime1 + LocalizedClientText.field_e[0];
                      var12Lifetime1Lifetime1 = SecondaryNodeDequeIterator.field_e.field_x - var8 + (391 + (-DebouncedFieldValidator.field_i[0].fullHeight - GameSocketAndScoreSupport.field_b[3] - 16));
                      SecondaryNodeDequeIterator.field_e.drawString(IntrusiveDeque.field_d[3], var11Lifetime2Lifetime1, var12Lifetime1Lifetime1, 0, -1);
                      RichTextWidget.field_O = true;
                      decompiledFrameRemainder0 = (var21 != 0);
                    }
                    if (decompiledFrameRemainder0) {
                      if (TextFieldValidator.field_j == 6) {
                        var11Lifetime2Lifetime2 = var3;
                        var12Lifetime1Lifetime1 = DebouncedFieldValidator.field_i[0].fullWidth + 63;
                        var2_intLifetime1 = (-TooltipAndWidgetTheme.field_c[0][0].fullWidth + var4 / 4) / 2 + var12Lifetime1Lifetime1;
                        var3 = 16 + (var3 + (-TooltipAndWidgetTheme.field_c[0][0].fullHeight + TooltipAndWidgetTheme.field_c[3][0].fullHeight) / 2);
                        TooltipAndWidgetTheme.field_c[0][0].drawTransparent(var2_intLifetime1, var3);
                        var6Lifetime1 = var4 / 8 + var12Lifetime1Lifetime1;
                        var7Lifetime1 = -SecondaryNodeDequeIterator.field_e.field_K + TooltipAndWidgetTheme.field_c[3][0].fullHeight + (var3 + (4 + var8));
                        ProxySocketConnector.field_p.drawCentred(QuickChatFieldType.field_a[0], var6Lifetime1, var7Lifetime1, 8015912, -1);
                        var3 = 16 + var11Lifetime2Lifetime2 + (-TooltipAndWidgetTheme.field_c[1][0].fullHeight + TooltipAndWidgetTheme.field_c[3][0].fullHeight) / 2;
                        var2_intLifetime1 = (var4 / 4 - TooltipAndWidgetTheme.field_c[1][0].fullWidth) / 2 + (var4 / 4 + var12Lifetime1Lifetime1);
                        var6Lifetime1 = var4 / 8 + var12Lifetime1Lifetime1 + var4 / 4;
                        TooltipAndWidgetTheme.field_c[1][0].drawTransparent(var2_intLifetime1, var3);
                        ProxySocketConnector.field_p.drawCentred(QuickChatFieldType.field_a[1], var6Lifetime1, var7Lifetime1, 8015912, -1);
                        var3 = 16 + (var11Lifetime2Lifetime2 + (TooltipAndWidgetTheme.field_c[3][0].fullHeight - TooltipAndWidgetTheme.field_c[2][0].fullHeight) / 2);
                        var2_intLifetime1 = (-TooltipAndWidgetTheme.field_c[2][0].fullWidth + var4 / 4) / 2 + (var12Lifetime1Lifetime1 + var4 / 2);
                        var6Lifetime1 = var4 / 8 + (var12Lifetime1Lifetime1 + var4 / 2);
                        TooltipAndWidgetTheme.field_c[2][0].drawTransparent(var2_intLifetime1, var3);
                        ProxySocketConnector.field_p.drawCentred(QuickChatFieldType.field_a[2], var6Lifetime1, var7Lifetime1, 8015912, -1);
                        var2_intLifetime1 = 3 * var4 / 4 + (var12Lifetime1Lifetime1 + (var4 / 4 - TooltipAndWidgetTheme.field_c[3][0].fullWidth) / 2);
                        var3 = var11Lifetime2Lifetime2 + (16 + (TooltipAndWidgetTheme.field_c[3][0].fullHeight - TooltipAndWidgetTheme.field_c[3][0].fullHeight) / 2);
                        var6Lifetime1 = var12Lifetime1Lifetime1 + var4 * 3 / 4 + var4 / 8;
                        TooltipAndWidgetTheme.field_c[3][0].drawTransparent(var2_intLifetime1, var3);
                        ProxySocketConnector.field_p.drawCentred(QuickChatFieldType.field_a[3], var6Lifetime1, var7Lifetime1, 8015912, -1);
                        decompiledFrameRemainder0 = (var21 != 0);
                      }
                      if (decompiledFrameRemainder0) {
                        if (TextFieldValidator.field_j == 7) {
                          var2_intLifetime1 = (-TourAndOverlayState.field_a[0].fullWidth + var4 / 2) / 2 + (-(var4 / 2) + var2_intLifetime1 - TourAndOverlayState.field_a[0].fullWidth / 2);
                          var3 = 16 + var3;
                          TourAndOverlayState.field_a[0].drawTransparent(var2_intLifetime1, var3);
                          var6Lifetime1Lifetime1 = 8 + (var2_intLifetime1 + TourAndOverlayState.field_a[0].fullWidth);
                          var7Lifetime1Lifetime1 = SecondaryNodeDequeIterator.field_e.field_x + ((TourAndOverlayState.field_a[0].storedHeight - var8) / 2 + var3);
                          ProxySocketConnector.field_p.drawString(ArchiveProvider.field_d[0], var6Lifetime1Lifetime1, var7Lifetime1Lifetime1, 8015912, -1);
                          var3 = -TourAndOverlayState.field_a[1].fullHeight + (-TourAndOverlayState.field_a[1].storedHeight + TourAndOverlayState.field_a[1].fullHeight) / 2 - 2 + (var3 + TourAndOverlayState.field_a[0].fullHeight / 2);
                          var2_intLifetime1 = 32 + var4 / 2 + (16 + (DebouncedFieldValidator.field_i[0].fullWidth + 47) - (-TourAndOverlayState.field_a[1].storedWidth + TourAndOverlayState.field_a[1].fullWidth) / 2);
                          if (EnemyIndexAndChatSupport.field_b == 3) {
                            var2_intLifetime1 += 15;
                          }
                          var11Lifetime2Lifetime3 = 0;
                          while (2 > var11Lifetime2Lifetime3) {
                            stackIn_169_0 = 0;
                            if (var21 != 0) {
                              decompiledFrameCompleted0 = false;
                              break;
                            }
                            var12Lifetime1Lifetime1 = stackIn_169_0;
                            while (var12Lifetime1Lifetime1 < 5) {
                              TourAndOverlayState.field_a[1].drawTransparent(var2_intLifetime1 + var12Lifetime1Lifetime1 * 30, var3);
                              var12Lifetime1Lifetime1++;
                            }
                            var3 = var3 + (TourAndOverlayState.field_a[1].storedHeight + 4);
                            var11Lifetime2Lifetime3++;
                          }
                          if (decompiledFrameCompleted0) {
                            decompiledFrameRemainder0 = (var21 != 0);
                          }
                        }
                        if ((decompiledFrameRemainder0) &&
                          (decompiledFrameCompleted0)) {
                          if (TextFieldValidator.field_j == 8) {
                            var2_intLifetime1 = 16 + (47 + DebouncedFieldValidator.field_i[0].fullWidth);
                            var3 = 16 + var3;
                            var6Lifetime1Lifetime2 = (var4 / 4 - TourAndOverlayState.field_a[6].fullWidth) / 2 + (var4 / 4 + var2_intLifetime1 - 16);
                            TourAndOverlayState.field_a[6].drawTransparent(var6Lifetime1Lifetime2, var3);
                            var7Lifetime1Lifetime2 = SecondaryNodeDequeIterator.field_e.field_x + 8 + (TourAndOverlayState.field_a[6].fullHeight + var3);
                            var6Lifetime1Lifetime2 = TourAndOverlayState.field_a[6].fullHeight / 2 + var6Lifetime1Lifetime2;
                            ProxySocketConnector.field_p.drawCentred(ArchiveProvider.field_d[1], var6Lifetime1Lifetime2, var7Lifetime1Lifetime2, 8015912, -1);
                            var6Lifetime1Lifetime2 = (-TourAndOverlayState.field_a[7 + OverlayLayoutState.field_b].fullWidth + var4 / 4) / 2 + var4 / 2 + (var2_intLifetime1 + 16);
                            TourAndOverlayState.field_a[7 + OverlayLayoutState.field_b].drawTransparent(var6Lifetime1Lifetime2, var3);
                            var6Lifetime1Lifetime2 = var6Lifetime1Lifetime2 + TourAndOverlayState.field_a[7 + OverlayLayoutState.field_b].fullHeight / 2;
                            ProxySocketConnector.field_p.drawCentred(ArchiveProvider.field_d[2], var6Lifetime1Lifetime2, var7Lifetime1Lifetime2, 8015912, -1);
                            decompiledFrameRemainder0 = (var21 != 0);
                          }
                          if ((decompiledFrameRemainder0) &&
                            (decompiledFrameRemainder0 = (9 == TextFieldValidator.field_j))) {
                            var2_intLifetime1 = DebouncedFieldValidator.field_i[0].fullWidth + 63;
                            var6Lifetime1Lifetime2 = (-TourAndOverlayState.field_a[5].fullWidth + var4) / 2 + var2_intLifetime1;
                            var3 = var3 + 16;
                            TourAndOverlayState.field_a[5].drawTransparent(var6Lifetime1Lifetime2, var3);
                            var6Lifetime1Lifetime2 = var6Lifetime1Lifetime2 + TourAndOverlayState.field_a[5].fullWidth / 2;
                            var7Lifetime1Lifetime2 = 8 + (var3 + TourAndOverlayState.field_a[5].fullHeight + SecondaryNodeDequeIterator.field_e.field_x);
                            ProxySocketConnector.field_p.drawCentred(ArchiveProvider.field_d[3], var6Lifetime1Lifetime2, var7Lifetime1Lifetime2, 8015912, -1);
                            var11Lifetime2Lifetime4 = AccountServiceResult.field_k % 240;
                            if (119 <= var11Lifetime2Lifetime4) {
                              var6Lifetime1Lifetime2 = var4 / 2 + var2_intLifetime1;
                              var7Lifetime1Lifetime2 = var3 + MarkedSliderRenderer.field_m[1].fullHeight;
                              if (ViewportSizingController.field_c != 30) {
                                AchievementAndSavedProgressSupport.updateTooltipTransitionWithIntGuard(-73, true, ViewportSizingController.field_c, AgeValidator.field_q, MatchingFieldValidator.field_v, false);
                              }
                              SingleChildWidgetContainer.drawTooltipTransitionWithIntGuard(TourAndOverlayState.field_a[5].fullHeight / 2 + var7Lifetime1Lifetime2, ViewportSizingController.field_c, var6Lifetime1Lifetime2, var4, MatchingFieldValidator.field_v, MatchingFieldValidator.field_v, 127, true);
                            }
                            if (119 > var11Lifetime2Lifetime4 ||
                              var21 != 0) {
                              MatchingFieldValidator.field_v = ArchiveProvider.field_f;
                              AgeValidator.field_q = ReflectionCheckRequest.field_y;
                              ViewportSizingController.field_c = 1;
                            }
                            decompiledFrameRemainder0 = (var21 != 0);
                          }
                        }
                      }
                    }
                  }
                }
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameCompleted0)) {
                  var11Lifetime3 = this.getTotalPreviewCycleTicks((byte) 37);
                  var12Lifetime1Lifetime2 = this.getPreviewColumnStartTick(LevelSelectionAndSoundState.field_j, (byte) 25);
                  var13Lifetime1Lifetime2 = this.findTimedPreviewEntry(0, var11Lifetime3, (byte) -27, var12Lifetime1Lifetime2);
                  var14Lifetime1Lifetime2 = this.findTimedPreviewEntry(1, var11Lifetime3, (byte) -27, var12Lifetime1Lifetime2);
                  var15_array = ClientClockAndInterfaceSupport.field_c;
                  var19Lifetime1 = 0;
                  while (true) {
                    if (TowerProjectionAndSpriteState.field_c.length > var19Lifetime1) {
                      var3 = 16 + (var19Lifetime1 * 38 + DebouncedFieldValidator.field_i[0].fullHeight + 129 + (SecondaryNodeDequeIterator.field_e.field_x + 40));
                      var2_intLifetime1 = 47 - (-DebouncedFieldValidator.field_i[0].fullWidth - 16);
                      stackIn_155_0 = ~var14Lifetime1Lifetime2;
                      stackIn_155_1 = ~var19Lifetime1;
                      if (var21 == 0) {
                        if (stackIn_155_0 != stackIn_155_1) {
                          if (!var15_array[var19Lifetime1][var13Lifetime1Lifetime2]) {
                            this.dimMenuIconPalettes((byte) 93);
                          }
                        } else {
                          this.pulseMenuIconPalettes(50, true);
                        }
                        var18Lifetime1 = SecondaryNodeDequeIterator.field_e.textHeight(TowerProjectionAndSpriteState.field_d[1][var19Lifetime1], var9, 0);
                        SecondaryNodeDequeIterator.field_e.drawParagraph(TowerProjectionAndSpriteState.field_d[1][var19Lifetime1], var2_intLifetime1, -SecondaryNodeDequeIterator.field_e.field_x + var3, var9, var18Lifetime1, 0, -1, 0, 0, 0);
                        if (var15_array[var19Lifetime1][var13Lifetime1Lifetime2]) {
                          if (TowerProjectionAndSpriteState.field_c[var19Lifetime1].length != 1) {
                            var16 = TowerProjectionAndSpriteState.field_c[var19Lifetime1][0] + TowerProjectionAndSpriteState.field_c[var19Lifetime1][1];
                          } else {
                            var16 = TowerProjectionAndSpriteState.field_c[var19Lifetime1][0];
                          }
                          var17Lifetime2 = 0;
                        } else {
                          var17Lifetime2 = 16711680;
                          var16 = TowerProjectionAndSpriteState.field_c[var19Lifetime1][0] + CachedArchiveSource.field_B;
                        }
                        var3 = 14 + var19Lifetime1 * 38 + (40 + SecondaryNodeDequeIterator.field_e.field_x) + 129 + DebouncedFieldValidator.field_i[0].fullHeight;
                        var2_intLifetime1 = var9 + (DebouncedFieldValidator.field_i[0].fullWidth + 47);
                        var18Lifetime1Lifetime1 = SecondaryNodeDequeIterator.field_e.textHeight(var16, var9, 0);
                        SecondaryNodeDequeIterator.field_e.drawParagraph(var16, var2_intLifetime1, var3 - SecondaryNodeDequeIterator.field_e.field_x, var9, var18Lifetime1Lifetime1, var17Lifetime2, -1, 0, 0, 0);
                        if (~var14Lifetime1Lifetime2 == ~var19Lifetime1 ||
                          !var15_array[var19Lifetime1][var13Lifetime1Lifetime2]) {
                          this.restoreMenuIconPalettes(param0 - 71);
                        }
                        var19Lifetime1++;
                        continue;
                      }
                    } else {
                      var19Lifetime1 = CommonInterfaceAssets.field_c;
                      CommonInterfaceAssets.field_c = var13Lifetime1Lifetime2;
                      var2_intLifetime1 = (-64 + var9 >> 1) + 604 - (DebouncedFieldValidator.field_i[0].fullWidth + var9);
                      stackIn_155_0 = 40 + DebouncedFieldValidator.field_i[0].fullHeight + 129;
                      stackIn_155_1 = -SecondaryNodeDequeIterator.field_e.field_x;
                    }
                    break;
                  }
                  var3 = stackIn_155_0 - stackIn_155_1;
                  var20 = 0;
                  if (var14Lifetime1Lifetime2 == 0) {
                    var20 = 10;
                  }
                  if (var14Lifetime1Lifetime2 == 1) {
                    var20 = 9;
                  }
                  if (var14Lifetime1Lifetime2 == 2) {
                    var20 = 7;
                  }
                  if (3 == var14Lifetime1Lifetime2) {
                    var20 = 6;
                  }
                  this.drawInstructionCharacterDemo(200, var3, 0, var20, var2_intLifetime1, param0 + 22148, 50, var13Lifetime1Lifetime2);
                  var2_intLifetime1 = -16 + (-DebouncedFieldValidator.field_i[0].fullWidth + 514);
                  var3 = 10 + (DebouncedFieldValidator.field_i[0].fullHeight + 129);
                  this.drawIconRowWithPulsingSelection(var2_intLifetime1, 2, var13Lifetime1Lifetime2, (byte) 13, 50, 1, 0, var3);
                  CommonInterfaceAssets.field_c = var19Lifetime1;
                }
              }
            }
          }
          if (decompiledFrameCompleted0) {
            var3 = -8 - DebouncedFieldValidator.field_i[0].fullHeight + (391 + (-var8 + SecondaryNodeDequeIterator.field_e.field_x));
            stackIn_169_0 = 588 - DebouncedFieldValidator.field_i[0].fullWidth;
          }
          var2_intLifetime2 = stackIn_169_0;
          SecondaryNodeDequeIterator.field_e.drawRightAligned(WidgetStyleLayer.formatPageCounter(param0, (byte) -123, 1 + TextFieldValidator.field_j), var2_intLifetime2, var3, 0, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.U(" + param0 + ')');
        }
    }

    private final void drawMenuOption(int param0, int param1, boolean param2, Sprite param3) {
        String[] stackIn_19_0 = null;
        int stackIn_20_1 = 0;
        String[] stackIn_27_0 = null;
        int stackIn_28_1 = 0;
        int stackIn_80_0 = 0;
        RuntimeException stackIn_90_0 = null;
        StringBuilder stackIn_90_1 = null;
        String stackIn_91_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[][] var9 = null;
        int var10 = 0;
        String var11 = null;
        int var12 = 0;
        int var13 = 0;
        Sprite[] var14 = null;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        BitmapFont var19 = null;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var20Lifetime1;
        var25 = TorChallenge.field_F ? 1 : 0;
        try {
          var5_int = this.getMenuOptionTopEdge(param1, (byte) -109);
          var6 = this.getMenuOptionLeftEdge(-111, param1);
          var7 = AccountServiceResult.field_j[0];
          var8 = AccountServiceResult.field_j[1];
          var9 = TextLayout.field_d;
          if (EnemyIndexAndChatSupport.field_b == 1 &&
            null != SocketArchiveNetworkClient.field_t[this.screenId]) {
            var9 = SocketArchiveNetworkClient.field_t;
          }
          if (EnemyIndexAndChatSupport.field_b == 3 &&
            LevelProgressAndHelpState.field_c[this.screenId] != null) {
            var9 = LevelProgressAndHelpState.field_c;
          }
          var10 = TextHotspotBounds.field_p[this.screenId][param1];
          var11 = AsyncUrlDownload.field_c[var10][0];
          if (var10 == 31) {
            stackIn_19_0 = AsyncUrlDownload.field_c[var10];
            if (!MarkerSliderWidget.field_U) {
              stackIn_20_1 = 1;
            } else {
              stackIn_20_1 = 0;
            }
            var11 = stackIn_19_0[stackIn_20_1];
          }
          if (20 == var10) {
            stackIn_27_0 = AsyncUrlDownload.field_c[var10];
            if (this.screenId != 0) {
              stackIn_28_1 = 1;
            } else {
              stackIn_28_1 = 0;
            }
            var11 = stackIn_27_0[stackIn_28_1];
          }
          if (var10 == 5 &&
            this.screenId == 9) {
            var11 = AsyncUrlDownload.field_c[20][1];
          }
          if (var11 == null) {
            var11 = WhirlpoolAndBrowserSupport.field_a;
          }
          var12 = var9[this.screenId][7];
          if (2 == this.screenId &&
            !GameClientBase.isOfflineMode(-117)) {
            var12 = 180;
          }
          var13 = var9[this.screenId][8];
          var14 = SpriteAndPanelRenderSupport.field_b;
          if (~FullscreenNoticeType.field_b != ~this.screenId) {
            FullscreenNoticeType.field_b = this.screenId;
            FieldValidationStatus.drawConfiguredPanelFrame(2, this.screenId, var13, var14, var12);
          }
          if (param3 != null) {
            param3.bindAsRenderTarget();
          }
          if (param0 >= -87) {
            this.field_b = 92;
          }
          var15 = var7 - var12 >> 1;
          var16 = var8 - var13 >> 1;
          SpriteDecodeAndPreviewSupport.field_a.drawTransparent(-var15 + var6, -var16 + var5_int);
          var17 = 0;
          if (param2) {
            var17 = 1;
          }
          if (8 <= var10 &&
            var10 <= 10 &&
            BenefitsButtonHighlight.field_b == param1) {
            var17 = 1;
          }
          var18 = TextLayout.field_d[this.screenId][20];
          if (var18 >= 0) {
            var18 = TextLayout.field_d[GameConnectionState.field_b][20];
          }
          if (var18 >= 0 &&
            DelegatingCanvas.field_f &&
            ~this.screenId != ~GameConnectionState.field_b) {
            var17 = 0;
          }
          var19 = ArchiveIndex.field_x;
          var20 = var19.field_x;
          var20Lifetime1 = 18;
          var21 = -var20Lifetime1 - SpriteAndPanelRenderSupport.field_b[6].storedHeight + (-SpriteAndPanelRenderSupport.field_b[0].storedHeight + var13) - var19.field_K;
          if (12 == var10 ||
            var10 == 13) {
            var22 = UiComponent.field_s + 137;
            var23 = var6 + (-var22 + var12 >> 1);
            var19.drawString(var11, var23, (var21 >> 1) + var20Lifetime1 + (var5_int + SpriteAndPanelRenderSupport.field_b[0].storedHeight), var17, -1);
            var23 = var23 + (8 + UiComponent.field_s);
            SoftwareRasterizer.drawRectangleOutline(var23, var5_int + (var13 / 2 - 1), 129, 2, var17);
            if (var10 != 12) {
              stackIn_80_0 = FrameTimingAndBossAssets.field_h;
            } else {
              stackIn_80_0 = ArchiveRequest.field_r;
            }
            var24 = stackIn_80_0;
            var24 = var24 * 128;
            if (var10 != 12) {
              var24 = var24 / 220;
            }
            if (var10 == 12 ||
              var25 != 0) {
              var24 = var24 / 256;
            }
            ValidationStatusWidget.field_Y.drawTransparent(-1 + var23 + var24, -2 + (ValidationStatusWidget.field_Y.fullHeight >> 1) + var5_int);
            if (var25 == 0) {
              return;
            }
          }
          var19.drawCentred(var11, var6 + (var12 >> 1), (var21 >> 1) + (var20Lifetime1 + var5_int + SpriteAndPanelRenderSupport.field_b[0].storedHeight), var17, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_90_0 = var5;
          stackIn_90_1 = new StringBuilder().append("pd.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_91_2 = "null";
          } else {
            stackIn_91_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_90_0), ((StringBuilder) (Object) stackIn_90_1).append(stackIn_91_2).append(')').toString());
        }
    }

    private final int getPreviewColumnStartTick(int param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        boolean[][] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int stackIn_6_0 = 0;
        int stackIn_14_0 = 0;
        boolean stackIn_18_0 = false;
        int stackIn_24_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_17_0;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = MidiNoteMask.field_q.length;
          if (param1 != 25) {
            field_f = (int[]) null;
          }
          var4 = 200;
          var5 = ClientClockAndInterfaceSupport.field_c;
          var6 = 0;
          var7 = 0;
          while (true) {
            stackIn_6_0 = 3;
            if (stackIn_6_0 > var7) {
              stackIn_24_0 = var7;
              if (var9 == 0) {
                if (stackIn_24_0 == param0) {
                  stackIn_14_0 = var6;
                  return stackIn_14_0;
                }
                var8 = 0;
                while (var3_int > var8) {
                  stackOut_17_0 = var5[var8][var7];
                  stackIn_6_0 = stackOut_17_0 ? 1 : 0;
                  stackIn_18_0 = stackOut_17_0;
                  if (stackIn_18_0) {
                    var6 = var6 + var4;
                  }
                  var8++;
                }
                var7++;
                continue;
              }
            } else {
              stackIn_24_0 = -1;
            }
            return stackIn_24_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.TA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawHighscoreTables(int param0) {
        int stackIn_69_0 = 0;
        int stackIn_69_1 = 0;
        String stackIn_76_0 = null;
        RuntimeException decompiledCaughtException = null;
        String var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        HighscoreQuery var5_ref_ae = null;
        int var6 = 0;
        String[][] var6_ref_String____ = null;
        int[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        String var14_ref_String = null;
        int var14 = 0;
        int var15_int = 0;
        String var15 = null;
        int var16 = 0;
        int var17 = 0;
        String var2Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var17 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder1 = true;
          var3 = 2 + SecondaryNodeDequeIterator.field_e.field_K + SecondaryNodeDequeIterator.field_e.field_x;
          var4 = 13;
          if (GameClientBase.isOfflineMode(-91)) {
            var5 = (SecondaryNodeDequeIterator.field_e.stringWidth("10. ") >> 1) + DebouncedFieldValidator.field_i[0].fullWidth;
            GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, var3 * var4 + (DebouncedFieldValidator.field_i[0].fullHeight + DebouncedFieldValidator.field_i[6].fullHeight), var5 * 2 + 315, (byte) 61, -DebouncedFieldValidator.field_i[0].fullHeight + 123, -var5 + 162);
            var2 = MouseInputHandler.field_c;
            decompiledFrameRemainder1 = (var17 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (ContactAndAchievementSupport.field_r == null) {
              ContactAndAchievementSupport.field_r = ValidationStatusWidget.requestHighscores(31, 10, (byte) -69, 1, 3);
            }
            var5_ref_ae = ContactAndAchievementSupport.field_r;
            if (!var5_ref_ae.field_n) {
              var2 = QuickChatPhrase.field_y;
              var6 = (SecondaryNodeDequeIterator.field_e.stringWidth("10. ") >> 1) + DebouncedFieldValidator.field_i[0].fullWidth;
              GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, DebouncedFieldValidator.field_i[6].fullHeight + DebouncedFieldValidator.field_i[0].fullHeight + var4 * var3, 2 * var6 + 315, (byte) -110, 123 - DebouncedFieldValidator.field_i[0].fullHeight, -var6 + 162);
              decompiledFrameRemainder1 = (var17 != 0);
            }
            if (decompiledFrameRemainder1) {
              boolean decompiledFrameRemainder0 = true;
              var6_ref_String____ = var5_ref_ae.field_i;
              var7 = var5_ref_ae.field_l;
              var8 = BenefitsButtonHighlight.field_b;
              if (var6_ref_String____ == null) {
                var2 = this.drawHighscoreListFrame(var4, var3, (byte) 6, SecondaryNodeDequeIterator.field_e);
                decompiledFrameRemainder0 = (var17 != 0);
              }
              if (decompiledFrameRemainder0) {
                boolean decompiledSharedTail0 = (!(var8 < 0) &&
                  !(var8 >= var6_ref_String____.length));
                if (!decompiledSharedTail0) {
                  var2 = this.drawHighscoreListFrame(var4, var3, (byte) 6, SecondaryNodeDequeIterator.field_e);
                  decompiledSharedTail0 = (var17 != 0);
                }
                if ((decompiledSharedTail0) &&
                  (null == var6_ref_String____[var8])) {
                  var2 = this.drawHighscoreListFrame(var4, var3, (byte) 6, SecondaryNodeDequeIterator.field_e);
                }
              }
              if (var7 == null) {
                var2 = this.drawHighscoreListFrame(var4, var3, (byte) 6, SecondaryNodeDequeIterator.field_e);
                decompiledFrameRemainder1 = (var17 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (0 > var8 ||
                  var7.length <= var8) {
                  var2 = this.drawHighscoreListFrame(var4, var3, (byte) 6, SecondaryNodeDequeIterator.field_e);
                  decompiledFrameRemainder1 = (var17 != 0);
                }
                if (decompiledFrameRemainder1) {
                  if (var7[var8] != null) {
                    var2 = MouseInputHandler.field_c;
                    var9 = LabeledWidgetContainer.findSubmittedHighscoreRow(var8, EnemyIndexAndChatSupport.field_a, 21179, var5_ref_ae);
                    var10 = SecondaryNodeDequeIterator.field_e.stringWidth("10. ") >> 1;
                    var11 = (SecondaryNodeDequeIterator.field_e.stringWidth("10. ") >> 1) + DebouncedFieldValidator.field_i[0].fullWidth;
                    GzipDecoder.drawNineSlice(DebouncedFieldValidator.field_i, DebouncedFieldValidator.field_i[6].fullHeight + DebouncedFieldValidator.field_i[0].fullHeight + var3 * var4, 2 * var11 + 315, (byte) 113, 123 - DebouncedFieldValidator.field_i[0].fullHeight, -var11 + 162);
                    var12 = SecondaryNodeDequeIterator.field_e.field_x + 123;
                    var13 = 0;
                    while (var13 < 10) {
                      stackIn_69_0 = ~var6_ref_String____[var8].length;
                      stackIn_69_1 = ~var13;
                      if (var17 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_69_0 < stackIn_69_1 && (var13 < var7[var8].length ||
                        var17 != 0)) {
                        var14_ref_String = var6_ref_String____[var8][var13];
                        var15_int = var7[var8][var13];
                        if (null != var14_ref_String) {
                          var2 = "";
                          var16 = 6488064;
                          if (var9 == var13) {
                            var16 = 16711680;
                          }
                          SecondaryNodeDequeIterator.field_e.drawRightAligned(var13 + 1 + ". ", 162 + var10, var12, var16, -1);
                          SecondaryNodeDequeIterator.field_e.drawString(var14_ref_String, var10 + 162, var12, var16, -1);
                          SecondaryNodeDequeIterator.field_e.drawRightAligned(Integer.toString(var15_int), 477, var12, var16, -1);
                          var12 = var12 + var3;
                        }
                      }
                      var13++;
                    }
                    if (decompiledFrameCompleted0) {
                      var13Lifetime1 = 10;
                      if (HighscoreSubmission.field_m != null &&
                        var9 == -1) {
                        var12Lifetime1 = var13Lifetime1 * var3 + (SecondaryNodeDequeIterator.field_e.field_x + 123);
                        var14 = 16711680;
                        var15 = LevelDecoder.field_a;
                        if (null != var15) {
                          SecondaryNodeDequeIterator.field_e.drawString(var15, 162 + var10, var12Lifetime1, var14, -1);
                        }
                        SecondaryNodeDequeIterator.field_e.drawRightAligned(Integer.toString(ArchiveIndex.field_o), 477, var12Lifetime1, var14, -1);
                      }
                      if (var17 != 0) {
                        var2 = this.drawHighscoreListFrame(var4, var3, (byte) 6, SecondaryNodeDequeIterator.field_e);
                      }
                    }
                  } else {
                    var2 = this.drawHighscoreListFrame(var4, var3, (byte) 6, SecondaryNodeDequeIterator.field_e);
                  }
                }
              }
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_69_0 = 10 * var3 / 2 + 123;
            stackIn_69_1 = -SecondaryNodeDequeIterator.field_e.field_x;
          }
          var5Lifetime1 = stackIn_69_0 - stackIn_69_1;
          var6Lifetime1 = 6488064;
          if (param0 < 22) {
            this.field_b = 122;
          }
          SecondaryNodeDequeIterator.field_e.drawCentred(var2, 320, var5Lifetime1, var6Lifetime1, -1);
          if (!GameClientBase.isOfflineMode(-107)) {
            stackIn_76_0 = SoundEffectPlayback.field_j;
          } else {
            stackIn_76_0 = ArchiveAndInterfaceSupport.field_e;
          }
          var2Lifetime1 = stackIn_76_0;
          SecondaryNodeDequeIterator.field_e.drawCentred(var2Lifetime1, 320, SecondaryNodeDequeIterator.field_e.field_x + (123 + var3 * (-1 + var4)), 6488064, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "pd.LA(" + param0 + ')');
        }
    }

    private final void restoreMenuIconPalettes(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = 0;
          var3 = 103 / ((param0 - 20) / 59);
          while (var2_int < MenuFontResources.field_e.length) {
            boolean decompiledFrameCompleted0 = true;
            if (var2_int == 0 ||
              var2_int == 5 ||
              var5 != 0) {
              var4 = 0;
              while (!(MenuFontResources.field_e[var2_int].field_l.length <= var4)) {
                MenuFontResources.field_e[var2_int].field_l[var4] = SoundEffectPlayback.field_p[var2_int][var4];
                var4++;
                if (var5 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if (decompiledFrameCompleted0) {
              var2_int++;
            }
            if (var5 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.BB(" + param0 + ')');
        }
    }

    private final void drawTimedTowerCutsceneBackdrop(int param0, int param1, int param2, int param3, int param4, boolean param5, boolean param6) {
        int stackIn_5_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          stackIn_5_0 = (SocketConnector.field_g[param3] != 0) ? 0 : 1;
          var8_int = stackIn_5_0;
          if (var8_int != 0) {
            return;
          }
          var9 = SocketConnector.field_g[param3];
          var10 = -1;
          if (var9 != 1) {
            if (var9 == 2) {
              if (param2 <= param1) {
                var10 = 0;
              }
              if ((!(param2 <= param1) ||
                var12 != 0) &&
                (!(param1 <= param2 - param4)) &&
                (!(param1 >= param2))) {
                var10 = 256 * (param2 - param1) / param4;
                if (var12 != 0) {
                  if (param1 <= 0) {
                    var10 = 0;
                    if (var12 != 0 && (param1 > 0 &&
                      param1 < param4)) {
                      var10 = 256 * param1 / param4;
                    }
                  } else {
                    if (param1 > 0 &&
                      param1 < param4) {
                      var10 = 256 * param1 / param4;
                    }
                  }
                }
              }}
          } else {
            if (param1 <= 0) {
              var10 = 0;
              if (var12 != 0 && (param1 > 0 &&
                param1 < param4)) {
                var10 = 256 * param1 / param4;
              }
            } else {
              if (param1 > 0 &&
                param1 < param4) {
                var10 = 256 * param1 / param4;
              }
            }
          }
          var11 = param0;
          if (TowerEntityAndLevelState.field_e - 6 >= 0) {
            var11 = 1;
          }
          ViewportSizingController.refreshMenuDialogs(var10, var11, param6, 126, param5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var8), "pd.J(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    private final void drawInstructionCharacterDemo(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        var15 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param5 != 22158) {
            return;
          }
          this.initializeCharacterPreviews(false);
          var9_int = AccountServiceResult.field_k % param0;
          var10 = DisplayMode.isActionAnimationState((byte) 107, param3) ? 1 : 0;
          stackIn_7_0 = (ResourceArchive.field_n[param7].field_L != 17) ? 0 : 1;
          var11 = stackIn_7_0;
          var12 = NanoFrameTimer.field_l ? 1 : 0;
          NanoFrameTimer.field_l = false;
          CommonInterfaceAssets.field_c = param7;
          if (var11 != 0 &&
            var9_int < 15) {
            var11 = 0;
            ResourceArchive.field_n[param7].field_p = AccountServiceResult.field_k;
          }
          if (param3 == 10 &&
            var11 == 0) {
            ResourceArchive.field_n[param7].field_L = param3;
          }
          if (param3 != 10 ||
            var11 != 0 || var15 != 0) {
            if (9 != param3 ||
              var11 != 0) {
              if (param3 != 7 ||
                var11 != 0) {
                if (6 != param3 ||
                  3 == ResourceArchive.field_n[param7].field_L ||
                  4 == param3) {
                  if ((var10 == 0) &&
                    (var11 == 0)) {
                    ResourceArchive.field_n[param7].field_L = param3;
                    if (var15 != 0) {
                      ResourceArchive.field_n[param7].field_L = param3;
                      ResourceArchive.field_n[param7].field_L = param3;
                      ResourceArchive.field_n[param7].field_L = param3;
                    }
                  }
                } else {
                  ResourceArchive.field_n[param7].field_L = param3;
                  if (var15 != 0) {
                    ResourceArchive.field_n[param7].field_L = param3;
                    ResourceArchive.field_n[param7].field_L = param3;
                  }
                }
              } else {
                ResourceArchive.field_n[param7].field_L = param3;
                if (var15 != 0) {
                  ResourceArchive.field_n[param7].field_L = param3;
                }
              }
            } else {
              ResourceArchive.field_n[param7].field_L = param3;
            }
          }
          ResourceArchive.field_n[param7].field_Q = param2;
          ResourceArchive.field_n[param7].field_h = 0;
          ResourceArchive.field_n[param7].field_a = 1;
          if (param2 < 0) {
            ResourceArchive.field_n[param7].field_a = -1;
          }
          if (param3 == 2 &&
            param0 * 3 >> 2 < var9_int) {
            ResourceArchive.field_n[param7].field_L = 0;
            ResourceArchive.field_n[param7].field_eb = true;
          }
          if (param3 != 2 ||
            param0 * 3 >> 2 >= var9_int || var15 != 0) {
            ResourceArchive.field_n[param7].field_eb = false;
          }
          if (var11 == 0) {
            ResourceArchive.field_n[param7].updatePlayerAnimationFrame(false, false);
          }
          var13 = -1;
          if (param0 > 0) {
            var14 = param6 >> 1;
            if (var9_int < var14) {
              var13 = 255 * var9_int / var14;
            }
            if (param0 - var14 < var9_int) {
              var13 = -(255 * (var9_int + var14 - param0) / (var14 - 10)) + 255;
              if (0 > var13) {
                var13 = 0;
              }
            }
          }
          if (var13 >= 0) {
            if (var10 != 0) {
              this.drawAnimatedCharacterPreview((byte) 42, ResourceArchive.field_n[param7].field_I, 0, ResourceArchive.field_n[param7].field_w, param7, false, 16);
            }
            if (var10 == 0 ||
              var15 != 0) {
              ResourceArchive.field_n[param7].drawPlayerAnimationFrame(CollectedSealAndAchievementState.field_a[param7], 32, 128, (int[]) null, 0, -20861, 64, 0);
            }
            SectorCacheStore.field_f.bindAsTarget(-74);
            param1 = -32 + param1;
            param4 = param4 - (CollectedSealAndAchievementState.field_a[param7].fullWidth - ResourceArchive.field_n[param7].field_I >> 1);
            if (0 > ResourceArchive.field_n[param7].field_a) {
              param4 += 16;
            }
            CollectedSealAndAchievementState.field_a[param7].drawTransparentWithOpacity(param4, param1, var13);
            if (var15 != 0) {
              if (var10 == 0) {
                ResourceArchive.field_n[param7].drawPlayerAnimationFrame((Sprite) null, param1, ResourceArchive.field_n[param7].field_I + param4, (int[]) null, 0, -20861, param4, 0);
                this.drawAnimatedCharacterPreview((byte) 42, ResourceArchive.field_n[param7].field_I, param4, ResourceArchive.field_n[param7].field_w, param7, true, 16 + param1);
              } else {
                this.drawAnimatedCharacterPreview((byte) 42, ResourceArchive.field_n[param7].field_I, param4, ResourceArchive.field_n[param7].field_w, param7, true, 16 + param1);
              }
            }
          } else {
            boolean decompiledSharedTail0 = (var10 != 0);
            if (!decompiledSharedTail0) {
              ResourceArchive.field_n[param7].drawPlayerAnimationFrame((Sprite) null, param1, ResourceArchive.field_n[param7].field_I + param4, (int[]) null, 0, -20861, param4, 0);
              decompiledSharedTail0 = (var15 != 0);
            }
            if (decompiledSharedTail0) {
              this.drawAnimatedCharacterPreview((byte) 42, ResourceArchive.field_n[param7].field_I, param4, ResourceArchive.field_n[param7].field_w, param7, true, 16 + param1);
            }
          }
          CommonInterfaceAssets.field_c = OverlayLayoutState.field_b;
          NanoFrameTimer.field_l = var12 != 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var9), "pd.HA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    private final void drawPulsingHighlightedSprite(Sprite param0, int param1, int param2, boolean param3, int param4, IndexedSprite param5) {
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          var7_int = AccountServiceResult.field_k % param4;
          if (param3) {
            return;
          }
          var8 = -1;
          var9 = param4 >> 1;
          if (var7_int < var9) {
            var8 = var7_int * 255 / var9;
          }
          if (var9 < var7_int) {
            var8 = 255 - 255 * (-var9 + var7_int) / var9;
          }
          if (0 > var8) {
            if (param5 != null) {
              param5.draw(param2, param1);
              if (var10 == 0) {
                return;
              }
            }
            param0.drawTransparent(param2, param1);
            if (var10 == 0) {
              return;
            }
          }
          if (null != param5) {
            param5.drawTinted(param2, param1, var8, 16777215);
            if (var10 == 0) {
              return;
            }
          }
          param0.drawBlendedTowardColor(param2, param1, var8, 16777215);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_29_0 = var7;
          stackIn_29_1 = new StringBuilder().append("pd.I(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    private final int getMenuOptionTopEdge(int param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_8_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_21_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.screenId == 2 &&
            !GameClientBase.isOfflineMode(-86)) {
            if (param0 >= 3) {
              stackIn_10_0 = EmailFormatValidator.field_q[this.screenId] + TowerEntityAndLevelState.field_d[this.screenId];
              return stackIn_10_0;
            }
            stackIn_8_0 = EmailFormatValidator.field_q[this.screenId];
            return stackIn_8_0;
          }
          var3_int = TextLayout.field_d[this.screenId][0];
          if (var3_int == 1) {
            stackIn_13_0 = EmailFormatValidator.field_q[this.screenId];
            return stackIn_13_0;
          }
          if (0 == var3_int) {
            stackIn_16_0 = TowerEntityAndLevelState.field_d[this.screenId] * param0 + EmailFormatValidator.field_q[this.screenId];
            return stackIn_16_0;
          }
          if (param1 > -13) {
            field_f = (int[]) null;
          }
          stackIn_21_0 = EmailFormatValidator.field_q[this.screenId];
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.MA(" + param0 + ',' + param1 + ')');
        }
    }

    GameScreen(int param0, TorChallenge param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_g = -1;
        this.field_b = -1;
        try {
          this.screenId = param0;
          this.field_k = new MenuSelectionInput(TextHotspotBounds.field_p[param0].length);
          MenuAndAccountSupport.field_e = param1;
          if (param0 == 8) {
            OverlayLayoutState.field_b = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("pd.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final int findMenuOptionAtPointer(int param0, int param1, int param2) {
        boolean stackIn_7_0 = false;
        int stackIn_23_0 = 0;
        int stackIn_26_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_48_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_6_0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var4_intLifetime1;
        int var5Lifetime1;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != -29802) {
            this.field_g = 73;
          }
          var4_int = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(TextHotspotBounds.field_p[this.screenId].length > var4_int)))) {
            var5 = this.getMenuOptionTopEdge(var4_int, (byte) -14);
            stackOut_6_0 = this.isMenuOptionEnabled(var4_int, (byte) 90);
            stackIn_26_0 = stackOut_6_0 ? 1 : 0;
            stackIn_7_0 = stackOut_6_0;
            if (var9 == 0) {
              if (stackIn_7_0 &&
                param2 >= this.getMenuOptionLeftEdge(-89, var4_int) &&
                param2 < this.getMenuOptionRightEdge(var4_int, 5826) &&
                var5 <= param1 &&
                param1 < (var5 + this.getScreenLayoutValue(8, var4_int))) {
                stackIn_23_0 = var4_int;
                return stackIn_23_0;
              }
              var4_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_26_0 = this.screenId;
          }
          boolean decompiledFrameCompleted0 = true;
          if (stackIn_26_0 == 8) {
            var8 = 0;
            while (var8 < 3) {
              var4_intLifetime1 = LabeledWidgetContainer.field_I[var8][0];
              var7 = LabeledWidgetContainer.field_I[var8][3];
              var5Lifetime1 = LabeledWidgetContainer.field_I[var8][1];
              var6 = LabeledWidgetContainer.field_I[var8][2];
              stackIn_48_0 = ~var4_intLifetime1;
              if (var9 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_48_0 > ~param2 &&
                (var4_intLifetime1 + var6) > param2 &&
                param1 > var5Lifetime1 &&
                var5Lifetime1 + var7 > param1) {
                stackIn_45_0 = var8;
                return stackIn_45_0;
              }
              var8++;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_48_0 = -1;
          }
          return stackIn_48_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "pd.O(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final int getMenuOptionLeftEdge(int param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_8_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_20_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (2 == this.screenId &&
            !GameClientBase.isOfflineMode(-73)) {
            if (param1 >= 3) {
              stackIn_10_0 = 228;
              return stackIn_10_0;
            }
            stackIn_8_0 = 28 + 200 * param1;
            return stackIn_8_0;
          }
          var4 = 99 % ((-49 - param0) / 33);
          var3_int = TextLayout.field_d[this.screenId][0];
          if (1 == var3_int) {
            var5 = TextLayout.field_d[this.screenId][7] + TextLayout.field_d[this.screenId][5];
            stackIn_13_0 = AccountRequestState.field_b[this.screenId] + var5 * param1;
            return stackIn_13_0;
          }
          if (var3_int == 0) {
            stackIn_18_0 = AccountRequestState.field_b[this.screenId];
            return stackIn_18_0;
          }
          stackIn_20_0 = AccountRequestState.field_b[this.screenId];
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "pd.OA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void dimMenuIconPalettes(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var3Lifetime1;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = 112;
          if (param0 < 68) {
            return;
          }
          var7 = 0;
          while (var7 < MenuFontResources.field_e.length) {
            boolean decompiledFrameCompleted0 = true;
            if (var7 == 0 ||
              var7 == 5 ||
              var9 != 0) {
              var8 = 0;
              while (!(var8 >= MenuFontResources.field_e[var7].field_l.length)) {
                var3 = MenuFontResources.field_e[var7].field_l[var8];
                var4 = (var3 & 16711680) >>> 16;
                var6 = 255 & var3;
                var5 = 255 & var3 >>> 8;
                var5 = var5 * var2_int >>> 8;
                var6 = var2_int * var6 >>> 8;
                var4 = var2_int * var4 >>> 8;
                var4 = 16774972 & var4 << 16;
                var6 = var6 & 255;
                var5 = (var5 & -1962934017) << 8;
                var3Lifetime1 = var6 | (var4 | var5);
                MenuFontResources.field_e[var7].field_l[var8] = var3Lifetime1;
                var8++;
                if (var9 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if (decompiledFrameCompleted0) {
              var7++;
            }
            if (var9 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.N(" + param0 + ')');
        }
    }

    private final void resetRunProgress(byte param0) {
        int stackIn_21_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var2_intLifetime1;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameCompleted0 = true;
          CollectedSealAndAchievementState.field_c = 0;
          SavedGameUpdate.field_l = 0;
          RankingAndTowerRenderState.field_g.clear(-14341);
          DequeWidgetContainer.field_B.clear(-14341);
          if (AchievementAndSavedProgressSupport.field_d != null) {
            var2_int = 0;
            while (!(var2_int >= AchievementAndSavedProgressSupport.field_d.length)) {
              AchievementAndSavedProgressSupport.field_d[var2_int] = (byte) 0;
              var2_int++;
              if (var4 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
          }
          if (decompiledFrameCompleted0) {
            EmailValidationError.field_a = 0;
          }
          var2_intLifetime1 = 0;
          scanLoop1: while (true) {
            if (var2_intLifetime1 < 3) {
              stackIn_21_0 = 0;
              if (var4 != 0) {
                break scanLoop1;
              }
              var3 = stackIn_21_0;
              while (var3 < 6) {
                GameProgressAndPlayerNameSupport.field_d[var2_intLifetime1][var3] = 0;
                var3++;
              }
              QuickChatFieldType.field_b[var2_intLifetime1] = 0;
              AmbientSoundController.field_c[var2_intLifetime1] = 0;
              var2_intLifetime1++;
              continue scanLoop1;
            }
            ProxyAuthenticationRequiredException.resetTowerRunState((byte) 71);
            MusicPatchEnvelope.field_d = 1;
            ArchiveIndex.field_o = 0;
            stackIn_21_0 = param0;
            break;
          }
          if (stackIn_21_0 >= -80) {
            this.field_j = -65;
          }
          while (NetworkArchiveRequest.field_D.first((byte) 113) != null) {
            NetworkArchiveRequest.field_D.pollFirst((byte) 60);
            if (var4 != 0) {
              return;
            }
          }
          TextFieldFrameRenderer.field_t = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "pd.H(" + param0 + ')');
        }
    }

    static {
        field_a = "This password contains your email address, and would be easy to guess";
        field_f = new int[]{0, 0, 1};
        field_i = null;
        field_d = "Type your email address again to make sure it's correct";
    }
}
