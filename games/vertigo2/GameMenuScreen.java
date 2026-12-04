/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuScreen {
    static UiPanel field_f;
    private int field_b;
    static boolean field_d;
    static MusicTrack field_e;
    private MenuSelectionCursor field_a;
    static UiPanel field_c;

    final void clearLeaderboardDataOnLeave(int param0) {
        if (this.field_b == 19) {
          RegistrationAgreementPane.field_J = null;
        }
        if (param0 != 20) {
          return;
        }
        if (this.field_b == 6) {
          SpriteImageTextureFilter.field_D = null;
        }
        if (this.field_b == 5) {
          PlayerContextMenuResources.field_e = null;
        }
    }

    private final void drawMatchOutcomeCaption(int param0, MatchSession param1, int param2) {
        int var5 = 0;
        Object var4 = null;
        int var6 = 0;
        Object stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          var4 = null;
          for (var5 = 0; param1.field_l.length > var5; var5++) {
            if ((1 << var5 & param1.field_u) != 0) {
              if (var5 == param0) {
                var4 = ResignationAndConnectionState.field_c;
              } else {
                var4 = Vertigo2.substituteIndexedPlaceholders(new String[]{param1.field_w[var5]}, LobbyLayoutAndPacketState.field_e, param2 - 27609);
              }
            }
          }
          if (param2 != 27670) {
            field_d = false;
          }
          if (var4 != null) {
            DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor((String) (var4), 16777215, -1, 320, 380, 2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_18_0 = var4;
          stackIn_18_1 = new StringBuilder().append("fo.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) (stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
        }
    }

    final void processMenuInputAndUpdates(byte param0) {
        int var3 = 0;
        boolean[] stackIn_57_0 = null;
        int stackIn_57_1 = 0;
        boolean stackIn_58_2 = false;
        boolean[] stackIn_78_0 = null;
        int stackIn_78_1 = 0;
        boolean stackIn_79_2 = false;
        int var2;
        int var4;
        String var5;
        int var2Lifetime1;
        var4 = Vertigo2.field_L ? 1 : 0;
        if (!ProxyAuthenticationRequiredException.field_b &&
          !FlipTextureFilter.field_C) {
          while (NodeHashTableIterator.pollKeyEvent(false)) {
            if (DebouncedFieldValidator.field_f != 13) {
              this.applyMenuKeyEvent((byte) 106);
              if (-1 == this.field_a.selectedIndex) {
                continue;
              }
              this.dispatchMenuOptionInput(this.field_a.selectedIndex, false, 404);
              continue;
            }
            if (this.field_b == 0) {
              continue;
            }
            if ((1 != this.field_b ||
              LobbyAndRasterUtilities.field_d == null) &&
              (this.field_b != 2 &&
              22 != this.field_b &&
              this.field_b != 3 &&
              this.field_b != 4)) {
              if (21 != this.field_b &&
                9 != this.field_b &&
                this.field_b != 11 &&
                this.field_b != 5) {
                if (this.field_b != 14 &&
                  this.field_b != 15 &&
                  this.field_b != 16) {
                  if (this.field_b != 18 &&
                    this.field_b != 7) {
                    if (10 == this.field_b) {
                      continue;
                    }
                    if (RegistrationAgreementPane.field_O == 1) {
                      continue;
                    }
                    if (RegistrationAgreementPane.field_O == 2) {
                      continue;
                    }
                    if (RegistrationAgreementPane.field_O == 18) {
                      continue;
                    }
                    if (RegistrationAgreementPane.field_O == 3) {
                      continue;
                    }
                    if (4 == RegistrationAgreementPane.field_O) {
                      continue;
                    }
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) 116, false, RegistrationAgreementPane.field_O, RegistrationAgreementPane.field_O);
                    continue;
                  }
                  MaskBlendTextureFilter.requestGameMenuTransition((byte) -65, false, RegistrationAgreementPane.field_O, RegistrationAgreementPane.field_O);
                  continue;
                }
                this.handleMenuAction(true, (byte) -66, false, 0);
                continue;
              }
              if (this.field_b == 11) {
                AnimatedMenuBackdrop.field_c = true;
                SpriteSheetDecoder.field_d = false;
              }
              MaskBlendTextureFilter.requestGameMenuTransition((byte) 116, false, LevelRenderer.field_n, 0);
              continue;
            }
            MaskBlendTextureFilter.requestGameMenuTransition((byte) 116, false, LevelRenderer.field_n, -1);
          }
          this.field_a.updatePointerSelection((byte) -29, this.findMenuOptionAtPointer(31, PacketBuffer.field_n, MenuProjectionAndPointerState.field_d), this.findMenuOptionAtPointer(121, ModalDialogHost.field_N, MultiplayerLobbyState.field_e));
          if (this.field_a.selectedIndex != -1) {
            this.dispatchMenuOptionInput(this.field_a.selectedIndex, true, 404);
          }
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_b == 8) {
          this.updateAchievementSelection(false, (byte) -116);
        } else {
          if (this.field_b != 9 &&
            this.field_b != 10) {
            if (13 == this.field_b) {
              for (var2 = 0; var2 < FullscreenFocusCanvas.field_d.field_k.length; var2++) {
                stackIn_78_0 = FullscreenFocusCanvas.field_d.field_y;
                stackIn_78_1 = var2;
                stackIn_79_2 = !(DiskCacheWorker.field_l < var2);
                stackIn_78_0[stackIn_78_1] = stackIn_79_2;
              }
              if (0 <= FullscreenFocusCanvas.field_d.field_t) {
                if (DiskCacheWorker.field_l >= FullscreenFocusCanvas.field_d.field_t &&
                  EmailAndPasswordLoginRequest.field_f != FullscreenFocusCanvas.field_d.field_t) {
                  LobbyTabLayout.field_d.loadLevel((byte) 99, FullscreenFocusCanvas.field_d.field_t, CheckboxLabelStyle.field_h[0][FullscreenFocusCanvas.field_d.field_t]);
                  EmailAndPasswordLoginRequest.field_f = FullscreenFocusCanvas.field_d.field_t;
                  AccountNameAndModeSupport.playIndexedGameSound(29, (byte) -55);
                }
                if (ChatPacketAndOverlaySupport.field_l != null &&
                  LobbyTabLayout.field_d != null) {
                  ChatPacketAndOverlaySupport.field_l.advancePreviewRenderState(LobbyTabLayout.field_d, 0, -88);
                }
              } else {
                if (ChatPacketAndOverlaySupport.field_l != null &&
                  LobbyTabLayout.field_d != null) {
                  ChatPacketAndOverlaySupport.field_l.advancePreviewRenderState(LobbyTabLayout.field_d, 0, -88);
                }
              }
              FullscreenFocusCanvas.field_d.updateLevelSelectionInput(false);
              if (!(!FullscreenFocusCanvas.field_d.pollLevelActivation(-71))) {
                this.handleMenuAction(true, (byte) -120, true, 1);
              }
            } else {
              if ((this.field_b == 19)) {
                if (!SpriteWidthsAndLobbySetup.field_a) {
                  LobbyRoom.field_Wb.writeCipheredByte(64, 123);
                  LobbyRoom.field_Wb.writeByte(1, 107);
                  LobbyRoom.field_Wb.writeByte(0, 101);
                  SpriteWidthsAndLobbySetup.field_a = true;
                }
                var2Lifetime1 = DiskCacheWorker.field_l;
                for (var3 = 0; var3 < CanvasInputAndMusicPatchSupport.field_d.field_k.length; var3++) {
                  stackIn_57_0 = CanvasInputAndMusicPatchSupport.field_d.field_y;
                  stackIn_57_1 = var3;
                  stackIn_58_2 = !(var2Lifetime1 < var3);
                  stackIn_57_0[stackIn_57_1] = stackIn_58_2;
                }
                if (CanvasInputAndMusicPatchSupport.field_d.field_t >= 0) {
                  if (CanvasInputAndMusicPatchSupport.field_d.field_t <= var2Lifetime1 &&
                    CanvasInputAndMusicPatchSupport.field_d.field_t != EmailAndPasswordLoginRequest.field_f) {
                    TextLineMetrics.field_b.loadLevel((byte) 74, CanvasInputAndMusicPatchSupport.field_d.field_t, CheckboxLabelStyle.field_h[0][CanvasInputAndMusicPatchSupport.field_d.field_t]);
                    EmailAndPasswordLoginRequest.field_f = CanvasInputAndMusicPatchSupport.field_d.field_t;
                    AccountNameAndModeSupport.playIndexedGameSound(29, (byte) -55);
                  }
                  if (ChatPacketAndOverlaySupport.field_l != null &&
                    TextLineMetrics.field_b != null) {
                    ChatPacketAndOverlaySupport.field_l.advancePreviewRenderState(TextLineMetrics.field_b, 0, -109);
                  }
                } else {
                  if (ChatPacketAndOverlaySupport.field_l != null &&
                    TextLineMetrics.field_b != null) {
                    ChatPacketAndOverlaySupport.field_l.advancePreviewRenderState(TextLineMetrics.field_b, 0, -109);
                  }
                }
                CanvasInputAndMusicPatchSupport.field_d.updateLevelSelectionInput(false);
                if (!(!CanvasInputAndMusicPatchSupport.field_d.pollLevelActivation(85))) {
                  this.handleMenuAction(true, (byte) -74, true, 1);
                }
              }
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            this.updateAchievementSelection(true, (byte) 60);
          }
        }
        if (param0 > -120) {
          var5 = (String) null;
          this.drawMatchRankingRow(30, 11, -49, (byte) -91, -84, -65, (String) null, -36, 99);
        }
    }

    private final void drawCampaignProgressSummary(int param0) {
        int var4 = Vertigo2.field_L ? 1 : 0;
        if (!LevelRenderer.field_b &&
          !PacketBuffer.field_q) {
          return;
        }
        if (param0 != 380) {
          field_d = false;
        }
        MatchSession var5 = LevelRenderer.field_b ? LobbyAndRasterUtilities.field_d.field_D : AccountCreationResultPanel.field_pb.field_D;
        MatchSession var2 = var5;
        int var3 = LevelRenderer.field_b ? LobbyAndRasterUtilities.field_d.field_B : -1;
        if (var5.getWinningPlayerIndex((byte) 115) < 0) {
          DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(CharacterAnimationSequence.field_d, 16777215, -1, 320, 350, 2);
        } else {
          if (var5.getLevelIndex(-6133) >= CheckboxLabelStyle.field_h[1].length - 1) {
            DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(NetworkArchiveRequest.field_I, 16777215, -1, 320, 380, param0 ^ 382);
          } else {
            DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(1 + var5.getLevelIndex(-6133))}, LobbyRoom.field_lc, 105), 16777215, -1, 320, 380, 2);
          }
        }
        this.drawMatchOutcomeCaption(var3, var5, 27670);
        this.drawMatchStatistics((byte) 7, var5);
    }

    private final void drawMatchLeaderboardWithProgress(byte param0) {
        if (param0 < 102) {
          this.drawMatchLeaderboard(false);
        }
    }

    private final int getMenuOptionRightEdge(int param0, int param1) {
        int var3 = -115 / ((63 - param1) / 62);
        if (NameSuggestionsPanel.field_Q[this.field_b]) {
          if ((this.field_b == 5 || this.field_b == 6) &&
            2 == this.field_a.itemCount) {
            if (param0 == 0) {
              return 24 + (320 + DefaultTextWidgetRenderer.field_s.measureTextWidth(1, ResizableModalDialog.field_Q) / 2);
            }
            return this.getMenuOptionLeftEdge(param0, 26) + 160;
          }
          return this.getMenuOptionLeftEdge(param0, 31) + NameSuggestionsPanel.field_H[this.field_b];
        }
        return NameSuggestionsPanel.field_I[this.field_b];
    }

    private final void updateAchievementSelection(boolean param0, byte param1) {
        int var4 = 0;
        int var3 = 54 % ((param1 + 46) / 59);
        ConfirmedEmailAvailabilityValidator.field_q = this.findAchievementAtPointer(param0, PacketBuffer.field_n, (byte) 121, MenuProjectionAndPointerState.field_d);
        if (MouseClickAndLobbyFrameState.field_c == 1) {
          var4 = this.findAchievementAtPointer(param0, ModalDialogHost.field_N, (byte) 119, MultiplayerLobbyState.field_e);
          if (WeightedCacheEntry.field_t == var4) {
            WeightedCacheEntry.field_t = -1;
          } else {
            if (-1 != var4) {
              WeightedCacheEntry.field_t = var4;
            }
          }
        }
    }

    private final void drawHighscoresScreen(int param0) {
        TextureDrawingPrimitive.drawRoundedGameDialogFrame(92, 20, 110, 360, 310);
        if (!QuickChatMenuBuilder.isGuestMode(49)) {
          this.drawCampaignHighscoreTable(2);
        } else {
          this.drawMatchLeaderboardWithProgress((byte) 109);
        }
        String var2 = !QuickChatMenuBuilder.isGuestMode(49) ? GameplayScreen.field_O : BitmapFontAndDateSupport.field_b;
        MusicPatchPcmStream.drawTranslucentDialogFrame(36, 32 + DefaultTextWidgetRenderer.field_s.measureTextWidth(param0 - 11058, var2), 425, -(DefaultTextWidgetRenderer.field_s.measureTextWidth(param0 - 11058, var2) / 2) - 16 + 320, 73, 100);
        DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var2, 16777215, -1, 320, 450, 2);
        if (param0 != 11059) {
          this.field_b = -90;
        }
    }

    private final void drawLevelTimeComparison(byte param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        var3 = Vertigo2.field_L ? 1 : 0;
        TextureDrawingPrimitive.drawRoundedGameDialogFrame(87, 160, 180, 320, 140);
        if (null == SocketConnector.field_c) {
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        if (ChatPanelSetup.field_d < SocketConnector.field_c[GameKeyHandler.field_d]) {
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 120, -1, 180, Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(1 + GameKeyHandler.field_d)}, QueuedPlayerSlot.field_r, -123), 210);
          ArchiveNetworkClient.field_c.drawRightAligned(Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-36, true, false, ChatPanelSetup.field_d)}, AlphaWidgetContainer.field_L, -121), 460, 240, 16777215, -1);
          ArchiveNetworkClient.field_c.drawRightAligned(Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-99, true, false, (int) SocketConnector.field_c[GameKeyHandler.field_d])}, RotationQuaternion.field_g, -20), 460, 260, 16777215, -1);
          ArchiveNetworkClient.field_c.drawRightAligned(Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-65, true, false, -ChatPanelSetup.field_d + SocketConnector.field_c[GameKeyHandler.field_d])}, ServerReplyDispatcher.field_f, -120), 460, 280, 65280, -1);
          if (ConstantColorTextureFilter.field_B[GameKeyHandler.field_d] < ChatPanelSetup.field_d) {
            if (ChatPanelSetup.field_d <= MedalTimeAndNameStatus.field_e[GameKeyHandler.field_d]) {
              if (SocketConnector.field_c[GameKeyHandler.field_d] > MedalTimeAndNameStatus.field_e[GameKeyHandler.field_d]) {
                ArchiveNetworkClient.field_c.drawString(OutgoingPlayerInputQueue.field_h, 180, 240, 16777215, -1);
                ContextMenuWidget.field_Kb.drawOpaque(208, 256);
                var2 = -24 % ((33 - param0) / 60);
              } else {
                ArchiveNetworkClient.field_c.drawString(HuffmanCodec.field_c, 180, 240, 16777215, -1);
                ContextMenuWidget.field_Kb.drawOpaque(208, 256);
                var2Lifetime3 = -24 % ((33 - param0) / 60);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (DisplacementTextureFilter.field_E[GameKeyHandler.field_d] < ChatPanelSetup.field_d) {
                var2Lifetime2 = -24 % ((33 - param0) / 60);
                decompiledFrameRemainder0 = false;
              }
              else {
                if (SocketConnector.field_c[GameKeyHandler.field_d] <= DisplacementTextureFilter.field_E[GameKeyHandler.field_d]) {
                  ArchiveNetworkClient.field_c.drawString(HuffmanCodec.field_c, 180, 240, 16777215, -1);
                  QuickChatAndRotationSupport.field_a.drawOpaque(208, 256);
                } else {
                  ArchiveNetworkClient.field_c.drawString(OutgoingPlayerInputQueue.field_h, 180, 240, 16777215, -1);
                  QuickChatAndRotationSupport.field_a.drawOpaque(208, 256);
                }
              }
            }
          } else {
            if (ConstantColorTextureFilter.field_B[GameKeyHandler.field_d] < SocketConnector.field_c[GameKeyHandler.field_d]) {
              ArchiveNetworkClient.field_c.drawString(OutgoingPlayerInputQueue.field_h, 180, 240, 16777215, -1);
              MouseWheelInput.field_c.drawOpaque(208, 256);
            } else {
              ArchiveNetworkClient.field_c.drawString(HuffmanCodec.field_c, 180, 240, 16777215, -1);
              MouseWheelInput.field_c.drawOpaque(208, 256);
            }
          }
        } else {
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 124, -1, 180, Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(1 + GameKeyHandler.field_d)}, Bzip2State.field_k, -11), 210);
          ArchiveNetworkClient.field_c.drawRightAligned(Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-89, true, false, ChatPanelSetup.field_d)}, AlphaWidgetContainer.field_L, -127), 460, 240, 16777215, -1);
          ArchiveNetworkClient.field_c.drawRightAligned(Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-72, true, false, (int) SocketConnector.field_c[GameKeyHandler.field_d])}, ProceduralTextureGraph.field_t, 62), 460, 260, 16777215, -1);
          ArchiveNetworkClient.field_c.drawRightAligned(Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-48, true, false, ChatPanelSetup.field_d - SocketConnector.field_c[GameKeyHandler.field_d])}, ValidationStatusIcon.field_K, 39), 460, 280, 16711680, -1);
          ArchiveNetworkClient.field_c.drawString(HuffmanCodec.field_c, 180, 240, 16777215, -1);
          if (SocketConnector.field_c[GameKeyHandler.field_d] <= ConstantColorTextureFilter.field_B[GameKeyHandler.field_d]) {
            MouseWheelInput.field_c.drawOpaque(208, 256);
          } else {
            if (MedalTimeAndNameStatus.field_e[GameKeyHandler.field_d] < SocketConnector.field_c[GameKeyHandler.field_d]) {
              if (SocketConnector.field_c[GameKeyHandler.field_d] <= DisplacementTextureFilter.field_E[GameKeyHandler.field_d]) {
                QuickChatAndRotationSupport.field_a.drawOpaque(208, 256);
              }
            } else {
              ContextMenuWidget.field_Kb.drawOpaque(208, 256);
            }
          }
        }
        if (decompiledFrameRemainder0) {
          var2Lifetime1 = -24 % ((33 - param0) / 60);
        }

    }

    private final void drawAchievementGrid(int param0, boolean param1) {
        int incrementValue$0 = 0;
        int var18 = 0;
        int stackIn_3_0 = 0;
        int stackIn_32_0 = 0;
        int stackIn_40_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        Sprite var8_ref_er;
        int var9;
        int var10;
        int var11;
        int var12;
        String[] var13;
        String var14;
        int var15;
        int var16;
        int var17;
        int var19;
        int var7Lifetime1;
        int var8Lifetime1;
        int var16Lifetime1;
        var19 = Vertigo2.field_L ? 1 : 0;
        var3 = 84;
        var4 = 130;
        if (!param1) {
          stackIn_3_0 = TextFieldStyle.field_z;
        } else {
          stackIn_3_0 = TextureDrawingPrimitive.field_e;
        }
        var5 = stackIn_3_0;
        if (param0 != ~(4096 & var5) ||
          LobbyThemeAndLeaderboardSupport.isGameOptionEnabled((byte) -85, 0)) {
          var3 -= 20;
        }
        var6 = 0;
        MusicPatchPcmStream.drawTranslucentDialogFrame(100, 600, 100, 20, 63, 150);
        MusicPatchPcmStream.drawTranslucentDialogFrame(200, 600, 210, 20, 69, 150);
        for (var7 = 0; var7 < BlastDebrisModel.field_i.length; var7++) {
          regionExit1: {
            if (0 == (var5 & 1 << var7)) {
              if (param1) {
                break regionExit1;
              }
              if (var7 == 12 &&
                !LobbyThemeAndLeaderboardSupport.isGameOptionEnabled((byte) -104, 0)) {
                break regionExit1;
              }
              var8_ref_er = IntrusiveDequeCursor.field_b;
            } else {
              var8_ref_er = DisplayNameSuggestionSupport.field_b[var7];
            }
            if (WeightedCacheEntry.field_t == var7) {
              var8_ref_er.drawQuarterSizeAveraged(var3 + 4, -4 + var4);
            } else {
              if (var7 != ConfirmedEmailAvailabilityValidator.field_q) {
                var8_ref_er.drawQuarterSizeAveraged(var3, var4);
              } else {
                var8_ref_er.drawQuarterSizeAveraged(var3 + 2, -2 + var4);
              }
            }
            incrementValue$0 = var6;
            var6++;
            if (incrementValue$0 == 12) {
              var3 = 84;
              var4 += 40;
            } else {
              var3 += 40;
            }
          }
        }
        if (WeightedCacheEntry.field_t != -1) {
          stackIn_32_0 = WeightedCacheEntry.field_t;
        } else {
          stackIn_32_0 = ConfirmedEmailAvailabilityValidator.field_q;
        }
        var7Lifetime1 = stackIn_32_0;
        if (QuickChatMenuBuilder.isGuestMode(49)) {
          var8 = 240 + NameSuggestionsPanel.field_F[this.field_b] >> 1;
          DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(BitmapFontAndDateSupport.field_b, 16777215, -1, 320, var8, 2);
        }
        if (var7Lifetime1 != -1) {
          if (!QuickChatMenuBuilder.isGuestMode(49)) {
            var8Lifetime1 = DefaultTextWidgetRenderer.field_s.field_c + DefaultTextWidgetRenderer.field_s.field_g;
            DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 115, -1, 250, BlastDebrisModel.field_i[var7Lifetime1], 240);
            stackIn_40_0 = ((1 << var7Lifetime1 & var5) == 0) ? 0 : 1;
            var9 = stackIn_40_0;
            if (var9 != 0) {
              DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16725760, (byte) 84, -1, 250, AchievementLabelsAndKeyboardState.field_a, 10 + var8Lifetime1 + 240);
            } else {
              DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16725760, (byte) 91, -1, 250, UiPanel.field_Z, 240 + var8Lifetime1 + 10);
            }
            var10 = 240;
            if (var9 == 0) {
              IntrusiveDequeCursor.field_b.draw(80, var10);
            } else {
              ((ArgbSprite) (DisplayNameSuggestionSupport.field_b[var7Lifetime1])).draw(80, var10);
            }
            var10 = var10 + (DefaultTextWidgetRenderer.field_s.field_j + var8Lifetime1);
            var11 = var10;
            var10 = var10 + DefaultTextWidgetRenderer.field_s.field_j;
            var12 = 128 + var11 - DefaultTextWidgetRenderer.field_s.field_j;
            var13 = new String[16];
            var14 = IntrusiveDeque.field_i[var7Lifetime1];
            if (var9 == 0 &&
              var7Lifetime1 == 12) {
              var14 = UiWidget.field_z;
            }
            var15 = ArchiveNetworkClient.field_c.wrapText(var14, new int[]{310}, var13);
            for (var16 = 0; var16 < var15; var16++) {
              ArchiveNetworkClient.field_c.drawString(var13[var16], 250, var10, 16777215, -1);
              var10 = var10 + var8Lifetime1;
            }
            ArchiveNetworkClient.field_c.drawString(EllipseTexturePrimitive.field_j + MonochromeImageRowCache.field_d[var7Lifetime1], 250, -(GzipDecompressor.field_c.field_t * 2) + var12 - ArchiveNetworkClient.field_c.field_M, 16777215, -1);
            ArchiveNetworkClient.field_c.drawString(HighscoreSummaryRow.field_f, 250, -ArchiveNetworkClient.field_c.field_M + var12, 16777215, -1);
            var16Lifetime1 = ArchiveNetworkClient.field_c.stringWidth(HighscoreSummaryRow.field_f) + 250;
            var17 = -((GzipDecompressor.field_c.field_t + DefaultTextWidgetRenderer.field_s.field_j) / 2) + (var12 - ArchiveNetworkClient.field_c.field_M);
            for (var18 = 0; var18 < MouseInputHandler.field_d[var7Lifetime1]; var18++) {
              GzipDecompressor.field_c.draw(var16Lifetime1, var17);
              var16Lifetime1 = var16Lifetime1 + GzipDecompressor.field_c.field_y / 3;
            }
          }
        } else {
          if (!QuickChatMenuBuilder.isGuestMode(49)) {
            DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(ProgressMessageDialog.field_hb, 16777215, -1, 320, 240, 2);
          }
        }
    }

    private final void drawMatchRankingRow(int param0, int param1, int param2, byte param3, int param4, int param5, String param6, int param7, int param8) {
        String var15 = null;
        String var16 = null;
        String var17 = null;
        int var10_int = param8 + param2 + param0;
        if (-1 != param5) {
          ArchiveNetworkClient.field_c.drawRightAligned(param5 + 1 + ". ", 60, param1, param7, -1);
        }
        if (var10_int != 0) {
          param0 = (param0 * 200 + var10_int) / (2 * var10_int);
          param2 = (var10_int + param2 * 200) / (2 * var10_int);
          param8 = (var10_int + param8 * 200) / (var10_int * 2);
        }
        String var12 = param6;
        ArchiveNetworkClient.field_c.drawString(var12, 60, param1, param7, -1);
        String var13 = "" + param4;
        ArchiveNetworkClient.field_c.drawCentred(var13, RichTextWidget.field_K[0], param1, param7, -1);
        String var14 = var10_int < 50 ? Integer.toString(var10_int) : "50+";
        String var11 = var14;
        ArchiveNetworkClient.field_c.drawCentred(var14, RichTextWidget.field_K[1], param1, param7, -1);
        if (param3 <= 22) {
          return;
        }
        try {
          var15 = param8 + "%";
          ArchiveNetworkClient.field_c.drawCentred(var15, RichTextWidget.field_K[2], param1, param7, -1);
          var16 = param2 + "%";
          ArchiveNetworkClient.field_c.drawCentred(var16, RichTextWidget.field_K[3], param1, param7, -1);
          var17 = param0 + "%";
          ArchiveNetworkClient.field_c.drawCentred(var17, RichTextWidget.field_K[4], param1, param7, -1);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "fo.P(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    private final void drawMatchStatistics(byte param0, MatchSession param1) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        try {
          var3_int = 8;
          var4 = var3_int * 2 + 210;
          if (param0 != 7) {
            field_c = (UiPanel) null;
          }
          var5 = 190;
          var6 = 180;
          var7 = var6;
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 64, -1, var4, CrossfadingMidiPcmStream.field_G, var6);
          DefaultTextWidgetRenderer.field_s.renderRightAlignedText(var4 + var5, -43, 16777215, var6, -1, Integer.toString(1 + param1.field_e));
          var6 += 20;
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 62, -1, var4, GameHelpAndAccountText.field_a, var6);
          DefaultTextWidgetRenderer.field_s.renderRightAlignedText(var5 + var4, -40, 16777215, var6, -1, Integer.toString(CheckboxLabelStyle.field_h[param1.field_j].length > param1.field_e + param1.field_c ? param1.field_c + param1.field_e : CheckboxLabelStyle.field_h[param1.field_j].length));
          var6 += 20;
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 103, -1, var4, StripedProgressWidget.field_H, var6);
          DefaultTextWidgetRenderer.field_s.renderRightAlignedText(var5 + var4, param0 ^ -27, 16777215, var6, -1, Integer.toString(1 + param1.getLevelIndex(-6133)));
          var6 += 20;
          if (!PacketBuffer.field_q) {
            DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 103, -1, var4, VerticalGradientTextureFilter.field_B, var6);
            DefaultTextWidgetRenderer.field_s.renderRightAlignedText(var5 + var4, param0 - 25, 16777215, var6, -1, Integer.toString(param1.field_h));
            var6 += 20;
            DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 74, -1, var4, VertexNormalAccumulator.field_c, var6);
            DefaultTextWidgetRenderer.field_s.renderRightAlignedText(var4 + var5, -32, 16777215, var6, -1, Integer.toString(param1.getLocalTilesPainted(-89)));
            var6 += 20;
            DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 90, -1, var4, CachedNoisePermutation.field_u, var6);
            DefaultTextWidgetRenderer.field_s.renderRightAlignedText(var5 + var4, param0 ^ -53, 16777215, var6, -1, Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-39, false, false, param1.field_q)}, ChatMessage.field_g, param0 + 22));
            var6 += 20;
          } else {
            DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 67, -1, var4, LobbyPlayerRow.field_Vb, var6);
            DefaultTextWidgetRenderer.field_s.renderRightAlignedText(var5 + var4, param0 ^ -72, 16777215, var6, -1, Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-37, false, false, param1.field_q)}, ChatMessage.field_g, -117));
            var6 += 20;
          }
          MusicPatchPcmStream.drawTranslucentDialogFrame(-var7 + var6 + (DefaultTextWidgetRenderer.field_s.field_c + DefaultTextWidgetRenderer.field_s.field_j), 220, var7 - (DefaultTextWidgetRenderer.field_s.field_j + DefaultTextWidgetRenderer.field_s.field_c + var3_int), var4 - var3_int * 2, -110, 200);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "fo.BA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void applyMenuKeyEvent(byte param0) {
        int discarded$0 = 0;
        int var3;
        LevelSelectionList stackIn_7_0 = null;
        boolean stackIn_8_1 = false;
        boolean decompiledFrameRemainder0 = true;
        var3 = Vertigo2.field_L ? 1 : 0;
        if (13 == this.field_b) {
          if ((DebouncedFieldValidator.field_f != 96 &&
            DebouncedFieldValidator.field_f != 97) &&
            (decompiledFrameRemainder0 = !(!FullscreenFocusCanvas.field_d.field_e))) {
            return;
          }
          if (decompiledFrameRemainder0) {
            stackIn_7_0 = FullscreenFocusCanvas.field_d;
            stackIn_8_1 = !(FullscreenFocusCanvas.field_d.field_e);
            stackIn_7_0.field_e = stackIn_8_1;
          }
        }
        if (param0 <= 105) {
          discarded$0 = this.getMenuOptionRightEdge(-63, 122);
        }
        if (NameSuggestionsPanel.field_Q[this.field_b]) {
          this.field_a.handleArrowNavigation(1, true);
          if (this.field_a.selectedIndex > -1 &&
            !this.isMenuOptionEnabled(this.field_a.selectedIndex, (byte) 58)) {
            if (this.field_a.isRightPressed(-98)) {
              this.field_a.selectedIndex = this.field_a.selectedIndex + 1;
            } else {
              this.field_a.selectedIndex = this.field_a.selectedIndex - 2;
              if (!(this.field_a.selectedIndex >= 0)) {
                this.field_a.selectedIndex = -1 + this.field_a.itemCount;
              }
            }
          }
        } else {
          this.field_a.handleVerticalNavigation((byte) 37);
        }

    }

    private final boolean isMenuOptionEnabled(int param0, byte param1) {
        if (param1 < 46) {
          this.drawMatchResultSummary((byte) -76);
        }
        if (7 == this.field_b) {
          if (param0 == 0 &&
            0 == TextureDrawingPrimitive.field_b) {
            return false;
          }
          if (1 == param0 &&
            TextureDrawingPrimitive.field_b == 4) {
            return false;
          }
        }
        if (this.field_b != 1) {
          return true;
        }
        if (param0 == 1 &&
          (null == LobbyAndRasterUtilities.field_d || LobbyAndRasterUtilities.field_d.field_D.field_r.field_f[0].isOutOfLives((byte) 117))) {
          return false;
        }
        return true;
    }

    private final void drawCenteredMenuIllustration(int param0) {
        if (param0 != 3767) {
          field_c = (UiPanel) null;
        }
        VerticalScrollbar.field_Hb.draw(-(VerticalScrollbar.field_Hb.field_y / 2) + 320, 240 - VerticalScrollbar.field_Hb.field_t / 2);
    }

    private final void drawAccountRequiredNotice(int param0) {
        DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(BitmapFontAndDateSupport.field_b, 16777215, -1, 320, 220 + (DefaultTextWidgetRenderer.field_s.field_j + 120), 2);
        if (param0 < 106) {
          this.applyMenuKeyEvent((byte) 58);
        }
    }

    private final int findMenuOptionAtPointer(int param0, int param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        var6 = Vertigo2.field_L ? 1 : 0;
        if (param0 < 25) {
          this.handleMenuAction(true, (byte) 118, false, -99);
        }
        for (var4 = 0; NameSuggestionsPanel.field_O[this.field_b].length > var4; var4++) {
          var5 = this.getMenuOptionTopEdge(var4, (byte) -80);
          if (this.isMenuOptionEnabled(var4, (byte) 54) &&
            this.getMenuOptionLeftEdge(var4, 121) <= param1 &&
            this.getMenuOptionRightEdge(var4, 127) > param1 &&
            var5 <= param2 &&
            param2 < this.getMenuOptionHeight(var4, (byte) -116) + var5) {
            return var4;
          }
        }
        return -1;
    }

    private final void drawMenuOption(int param0, boolean param1, int param2) {
        int stackIn_58_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_66_0;
        int stackIn_66_1;
        int stackIn_66_2;
        int stackIn_66_3;
        int stackIn_67_4 = 0;
        int stackIn_69_0;
        int stackIn_69_1;
        int stackIn_69_2;
        int stackIn_69_3;
        int stackIn_70_4 = 0;
        int var4;
        String var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        Sprite[] var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        Sprite var19;
        int var20;
        String var21;
        int var17Lifetime1;
        var20 = Vertigo2.field_L ? 1 : 0;
        if (!this.isMenuOptionEnabled(param0, (byte) 98)) {
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        var4 = NameSuggestionsPanel.field_O[this.field_b][param0];
        var21 = RichTextLayout.field_q[var4];
        var5 = var21;
        var5 = var21;
        var5 = var21;
        if (var4 == 8) {
          if (RegistrationAgreementPane.field_O != 0 &&
            LevelRenderer.field_n != 0) {
            if (RegistrationAgreementPane.field_O == 21) {
              var5 = RichTextLayout.field_q[34];
            } else {
              if (RegistrationAgreementPane.field_O != 1 &&
                LevelRenderer.field_n != 1) {
                if (2 != RegistrationAgreementPane.field_O &&
                  LevelRenderer.field_n != 2 &&
                  RegistrationAgreementPane.field_O != 3 &&
                  LevelRenderer.field_n != 3 &&
                  4 != RegistrationAgreementPane.field_O &&
                  LevelRenderer.field_n != 4 &&
                  22 != RegistrationAgreementPane.field_O &&
                  22 != LevelRenderer.field_n) {
                  var5 = IncomingGamePacketReader.field_o;
                } else {
                  var5 = PauseMenuResources.field_d;
                }
              } else {
                var5 = PauseMenuResources.field_d;
              }
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            var5 = RichTextLayout.field_q[7];
          }
        } else {
          if (var4 == 30) {
            var5 = var21 + ConstantColorTextureFilter.field_H[GrayscaleAverageTextureFilter.field_B];
          }
        }
        var6 = DefaultTextWidgetRenderer.field_s.measureTextWidth(1, var5);
        var7 = this.getMenuOptionLeftEdge(param0, 26);
        var8 = this.getMenuOptionRightEdge(param0, -55);
        var9 = this.getMenuOptionTopEdge(param0, (byte) -80) + this.getMenuOptionHeight(param0, (byte) -116) / 2;
        if (var4 == 20 ||
          21 == var4) {
          var6 = GameShell.field_x + 120;
        }
        var10 = -var6 + var8 + var7 >> 1;
        var11 = -var7 + var8;
        var12 = ColorImageRowEntry.field_o;
        if (param1) {
          var12 = LobbyAndRasterUtilities.field_b;
        }
        if (!this.isMenuOptionEnabled(param0, (byte) 111) ||
          (14 == var4 &&
          CampaignProgressUpdate.field_v == 0 ||
          var4 == 15 &&
          CampaignProgressUpdate.field_v == 1 ||
          var4 == 16 &&
          CampaignProgressUpdate.field_v == 2 ||
          var4 == 36 &&
          CampaignProgressUpdate.field_v == 4 ||
          var4 == 17 &&
          HighscoreSummaryRow.field_k == 0) ||
          18 == var4 &&
          HighscoreSummaryRow.field_k == 1) {
          var12 = LobbyRosterAndAchievementLabels.field_a;
        }
        var13 = var12[2].field_y + var12[0].field_y;
        var14 = (-var13 + var11) / var12[param2].field_y;
        var13 = var13 + var14 * var12[1].field_y;
        var15 = -(var12[0].field_t / 2) + var9;
        var16 = (-var13 + var11) / 2 + var7;
        var12[0].draw(var16, var15);
        var16 = var16 + var12[0].field_y;
        for (var17 = 0; var14 > var17; var17++) {
          var12[1].draw(var16, var15);
          var16 = var16 + var12[1].field_y;
        }
        var12[2].draw(var16, var15);
        if (param1 &&
          this.isMenuOptionEnabled(param0, (byte) 68)) {
          stackIn_58_0 = 15637810;
        } else {
          stackIn_58_0 = 16777215;
        }
        var17Lifetime1 = stackIn_58_0;
        DefaultTextWidgetRenderer.field_s.renderTextToOverlay(var17Lifetime1, (byte) 112, -1, var10, var5, var9 + (-DefaultTextWidgetRenderer.field_s.field_c - (DefaultTextWidgetRenderer.field_s.field_g - var12[1].field_t)) / 2);
        if (var4 != 20 &&
          var4 != 21) {
          return;
        }
        var10 = var10 + GameShell.field_x;
        if (var4 == 20) {
          stackIn_64_0 = DelegatingCanvas.field_e * 120 / 256;
        } else {
          stackIn_64_0 = 120 * AlternateAccountNameLoginRequest.field_k / 128;
        }
        var18 = stackIn_64_0;
        stackIn_66_0 = var10;
        stackIn_66_1 = -5 + var9;
        stackIn_66_2 = var18;
        stackIn_66_3 = 10;
        if (param1) {
          stackIn_67_4 = 9053858;
        } else {
          stackIn_67_4 = 8947850;
        }
        SoftwareRasterizer.fillRectangle(stackIn_66_0, stackIn_66_1, stackIn_66_2, stackIn_66_3, stackIn_67_4);
        stackIn_69_0 = var10 + var18;
        stackIn_69_1 = -5 + var9;
        stackIn_69_2 = 120 - var18;
        stackIn_69_3 = 10;
        if (param1) {
          stackIn_70_4 = 8947850;
        } else {
          stackIn_70_4 = 16777215;
        }
        SoftwareRasterizer.fillRectangle(stackIn_69_0, stackIn_69_1, stackIn_69_2, stackIn_69_3, stackIn_70_4);
        SoftwareRasterizer.drawRectangleBorder(var10, -5 + var9, 121, 10, 2, 1);
        var19 = RotationQuaternion.field_b;
        if (param1) {
          var19 = ResignationAndConnectionState.field_b;
        }
        var19.draw(var10 + var18 - 2, -2 + (-(var19.field_t / 2) + var9));
        return;
    }

    private final void dispatchMenuOptionInput(int param0, boolean param1, int param2) {
        if (param2 != 404) {
          return;
        }
        this.handleMenuAction(false, (byte) -95, param1, param0);
    }

    private final void drawLevelPreviewHighscores(int param0) {
        int var8 = 0;
        int var2;
        String var3;
        String var4;
        String[] var5_ref_String__;
        int var5;
        int var7;
        int var9;
        int var10;
        int var11;
        int[] var15;
        String var3Lifetime1;
        String var3Lifetime2;
        String var4Lifetime1;
        var11 = Vertigo2.field_L ? 1 : 0;
        if (null == RegistrationAgreementPane.field_J) {
          RegistrationAgreementPane.field_J = LobbyThemeAndLeaderboardSupport.getOrRequestCampaignLeaderboard(1, 3, 10, (byte) 71, 2);
        }
        var2 = 2;
        var4 = MusicPatchEnvelope.formatElapsedGameTime(-120, false, true, 1500000);
        var3 = var4;
        var4Lifetime1 = var3;
        var3Lifetime1 = var4Lifetime1;
        TextureDrawingPrimitive.drawRoundedGameDialogFrame(63, 332, 270, 274, 150);
        DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 76, -1, 348, QuickChatAndAccountResources.field_c, DefaultTextWidgetRenderer.field_s.field_j + 280);
        DefaultTextWidgetRenderer.field_s.renderRightAlignedText(580, -34, 16777215, DefaultTextWidgetRenderer.field_s.field_j + 280, -1, LobbyAndChatMessages.field_f);
        if (RegistrationAgreementPane.field_J.field_s) {
          if (RegistrationAgreementPane.field_J.field_x != null) {
            var3Lifetime2 = ValidationStatusWidget.field_V;
            var4Lifetime1 = var3Lifetime2;
            var4Lifetime1 = var3Lifetime2;
            var5_ref_String__ = RegistrationAgreementPane.field_J.field_x[var2];
            var15 = RegistrationAgreementPane.field_J.field_n[var2];
            var7 = ArchiveNetworkClient.field_c.field_z + 280 + 40;
            for (var8 = 0; var8 < 5; var8++) {
              if (var5_ref_String__[var8] != null &&
                var5_ref_String__[var8].equals("")) {
                var9 = 16777215;
                var10 = -var15[var8];
                ArchiveNetworkClient.field_c.drawRightAligned(1 + var8 + ". ", 360, var7, var9, -1);
                ArchiveNetworkClient.field_c.drawString(var5_ref_String__[var8], 360, var7, var9, -1);
                ArchiveNetworkClient.field_c.drawRightAligned(MusicPatchEnvelope.formatElapsedGameTime(-53, false, true, var10), 580, var7, var9, -1);
                var4Lifetime1 = "";
                var3Lifetime2 = "";
              }
              var7 += 18;
            }
          } else {
            var3Lifetime2 = ModalDialogHost.field_G;
          }
        } else {
          var3Lifetime2 = PlayerContextMenu.field_f;
        }
        var5 = 35 + (280 + ArchiveNetworkClient.field_c.field_z);
        if (param0 != -14189) {
          return;
        }
        ArchiveNetworkClient.field_c.drawString(var3Lifetime2, 350, var5, 16777215, -1);
        ArchiveNetworkClient.field_c.drawRightAligned(var4Lifetime1, 590, var5, 16777215, -1);
    }

    private final int getMenuOptionLeftEdge(int param0, int param1) {
        if (param1 < 1) {
          field_e = (MusicTrack) null;
        }
        if (!NameSuggestionsPanel.field_Q[this.field_b]) {
          return NameSuggestionsPanel.field_M[this.field_b];
        }
        if (-1 + this.field_a.itemCount == param0 && (this.field_b == 7 ||
          this.field_b == 9 ||
          8 == this.field_b ||
          this.field_b == 5 ||
          6 == this.field_b ||
          this.field_b == 17 ||
          this.field_b == 18)) {
          return 20;
        }
        if (this.field_b == 13 &&
          param0 == 2) {
          return NameSuggestionsPanel.field_H[this.field_b] + NameSuggestionsPanel.field_M[this.field_b];
        }
        if ((this.field_b == 5 ||
          this.field_b == 6) &&
          (this.field_a.itemCount == 2 &&
          param0 == 0)) {
          return -24 - DefaultTextWidgetRenderer.field_s.measureTextWidth(1, ResizableModalDialog.field_Q) / 2 + 320;
        }
        return param0 * NameSuggestionsPanel.field_H[this.field_b] + NameSuggestionsPanel.field_M[this.field_b];
    }

    private final void drawMatchResultSummary(byte param0) {
        MatchSession stackIn_6_0 = null;
        int stackIn_9_0 = 0;
        MatchSession var2;
        int var3;
        String var4;
        String var5;
        int var6;
        MatchSession var7;
        var6 = Vertigo2.field_L ? 1 : 0;
        if (!LevelRenderer.field_b &&
          !PacketBuffer.field_q) {
          return;
        }
        if (LevelRenderer.field_b) {
          stackIn_6_0 = LobbyAndRasterUtilities.field_d.field_D;
        } else {
          stackIn_6_0 = AccountCreationResultPanel.field_pb.field_D;
        }
        var7 = stackIn_6_0;
        var2 = var7;
        if (!LevelRenderer.field_b) {
          stackIn_9_0 = -1;
        } else {
          stackIn_9_0 = LobbyAndRasterUtilities.field_d.field_B;
        }
        var3 = stackIn_9_0;
        if (0 == var3) {
          if (0 == var7.getWinningPlayerIndex((byte) 116)) {
            GameOverlayResources.field_d[2].draw(-(GameOverlayResources.field_d[2].field_x / 2) + 320, 0);
          } else {
            if (var7.getWinningPlayerIndex((byte) 116) != 1) {
              GameOverlayResources.field_d[4].draw(320 - GameOverlayResources.field_d[4].field_x / 2, 0);
            } else {
              GameOverlayResources.field_d[3].draw(-(GameOverlayResources.field_d[3].field_x / 2) + 320, 0);
            }
          }
        } else {
          if (var3 != 1) {
            GameOverlayResources.field_d[6].draw(-(GameOverlayResources.field_d[6].field_x / 2) + 320, 0);
            var4 = var7.field_w[0];
            var5 = var7.field_w[1];
            if (var7.getWinningPlayerIndex((byte) 106) == 0) {
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(Vertigo2.substituteIndexedPlaceholders(new String[]{var4}, Vertigo2.field_D, param0 ^ -124), 16777215, -1, 320, 340, 2);
            } else {
              if (var7.getWinningPlayerIndex((byte) 115) == 1) {
                DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(Vertigo2.substituteIndexedPlaceholders(new String[]{var5}, Vertigo2.field_D, 1), 16777215, -1, 320, 340, 2);
              } else {
                DefaultTextWidgetRenderer.field_s.renderWrappedTextToOverlay(1, -1, Vertigo2.substituteIndexedPlaceholders(new String[]{var4, var5}, SoftwareMesh.field_u, param0 ^ -17), 80, 340, 40, 1, 560, 0, 16777215);
              }
            }
          } else {
            if (var7.getWinningPlayerIndex((byte) 114) == 1) {
              GameOverlayResources.field_d[2].draw(-(GameOverlayResources.field_d[2].field_x / 2) + 320, 0);
            } else {
              if (var7.getWinningPlayerIndex((byte) 123) == 0) {
                GameOverlayResources.field_d[3].draw(320 - GameOverlayResources.field_d[3].field_x / 2, 0);
              } else {
                GameOverlayResources.field_d[4].draw(-(GameOverlayResources.field_d[4].field_x / 2) + 320, 0);
              }
            }
          }
        }
        this.drawMatchOutcomeCaption(var3, var7, param0 ^ 27767);
        if (param0 != 97) {
          field_e = (MusicTrack) null;
        }
        DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var7.field_f), Integer.toString(var7.field_g)}, OutgoingPlayerInputQueue.field_c, -127), 16777215, -1, 320, 140, param0 - 95);
        this.drawMatchStatistics((byte) 7, var7);
    }

    private final int findAchievementAtPointer(boolean param0, int param1, byte param2, int param3) {
        int var9 = 0;
        int incrementValue$0 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var10;
        int stackIn_3_0 = 0;
        var10 = Vertigo2.field_L ? 1 : 0;
        var5 = 84;
        var6 = 130;
        if (!param0) {
          stackIn_3_0 = TextFieldStyle.field_z;
        } else {
          stackIn_3_0 = TextureDrawingPrimitive.field_e;
        }
        var7 = stackIn_3_0;
        if (param2 <= 118) {
          return 107;
        }
        if (0 != (4096 & var7) ||
          LobbyThemeAndLeaderboardSupport.isGameOptionEnabled((byte) -69, 0)) {
          var5 -= 20;
        }
        var8 = 0;
        for (var9 = 0; var9 < BlastDebrisModel.field_i.length; var9++) {
          if (0 != (var7 & 1 << var9) ||
            !param0 &&
            (var9 != 12 ||
            LobbyThemeAndLeaderboardSupport.isGameOptionEnabled((byte) -71, 0))) {
            if (param1 >= var5 &&
              param1 <= 32 + var5 &&
              var6 <= param3 &&
              var6 + 32 >= param3) {
              return var9;
            }
            incrementValue$0 = var8;
            var8++;
            if (incrementValue$0 == 12) {
              var5 = 84;
              var6 += 40;
            } else {
              var5 += 40;
            }
          }
        }
        return -1;
    }

    GameMenuScreen(int param0) {
        this.field_b = param0;
        this.field_a = new MenuSelectionCursor(NameSuggestionsPanel.field_O[this.field_b].length);
    }

    private final void drawCampaignHighscoreTable(int param0) {
        int stackIn_3_0 = 0;
        LeaderboardRequest stackIn_15_0 = null;
        RasterTextOverlay stackIn_22_0;
        int stackIn_22_1;
        int stackIn_22_2;
        int stackIn_22_3;
        int stackIn_22_4;
        int stackIn_22_5;
        String stackIn_23_6;
        String var2;
        int var3;
        LeaderboardRequest var4;
        int var5;
        String[] var6_ref_String__;
        int var6;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        String var13;
        int var14;
        int[] var18;
        int var10Lifetime1;
        String var13Lifetime1;
        String var13Lifetime2;
        var14 = Vertigo2.field_L ? 1 : 0;
        stackIn_3_0 = (CampaignProgressUpdate.field_v != 4) ? 0 : 1;
        var3 = stackIn_3_0;
        if (var3 == 0) {
          if (PlayerContextMenuResources.field_e == null) {
            PlayerContextMenuResources.field_e = LobbyThemeAndLeaderboardSupport.getOrRequestCampaignLeaderboard(1, 3, 10, (byte) 109, 0);
          }
          if (var3 != 0 &&
            null == RegistrationAgreementPane.field_J) {
            RegistrationAgreementPane.field_J = LobbyThemeAndLeaderboardSupport.getOrRequestCampaignLeaderboard(1, 3, 10, (byte) 120, 2);
          }
        } else {
          if (null == RegistrationAgreementPane.field_J) {
            RegistrationAgreementPane.field_J = LobbyThemeAndLeaderboardSupport.getOrRequestCampaignLeaderboard(1, 3, 10, (byte) 120, 2);
          }
        }
        if (var3 == 0) {
          stackIn_15_0 = PlayerContextMenuResources.field_e;
        } else {
          stackIn_15_0 = RegistrationAgreementPane.field_J;
        }
        var4 = stackIn_15_0;
        var5 = CampaignProgressUpdate.field_v;
        if (var3 != 0) {
          var5 = 2;
        }
        regionExit1: {
          if (!var4.field_s) {
            var2 = PlayerContextMenu.field_f;
          } else {
            if (null != var4.field_x) {
              DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 95, -1, 48, QuickChatAndAccountResources.field_c, 120 + DefaultTextWidgetRenderer.field_s.field_j);
              stackIn_22_0 = DefaultTextWidgetRenderer.field_s;
              stackIn_22_1 = 360;
              stackIn_22_2 = -19;
              stackIn_22_3 = 16777215;
              stackIn_22_4 = DefaultTextWidgetRenderer.field_s.field_j + 120;
              stackIn_22_5 = -1;
              if (var3 != 0) {
                stackIn_23_6 = LobbyAndChatMessages.field_f;
              } else {
                stackIn_23_6 = AccountResponseAndPendingRequests.field_a;
              }
              ((RasterTextOverlay) (Object) stackIn_22_0).renderRightAlignedText(stackIn_22_1, stackIn_22_2, stackIn_22_3, stackIn_22_4, stackIn_22_5, stackIn_23_6);
              var2 = SavedLoginMethod.field_b;
              var13 = var2;
              var13Lifetime1 = var2;
              var6_ref_String__ = var4.field_x[var5];
              var18 = var4.field_n[var5];
              var8 = 50 + (ArchiveNetworkClient.field_c.field_z + 110);
              var9 = UiWidget.findMatchingLocalHighscoreRow(var5, var4, -1, LobbyRoom.field_Xb);
              for (var10 = 0; 10 > var10; var10++) {
                if (var6_ref_String__[var10] != null) {
                  var11 = 16777215;
                  if (var10 == var9) {
                    var11 = 15637810;
                  }
                  var12 = var18[var10];
                  ArchiveNetworkClient.field_c.drawRightAligned(var10 + 1 + ". ", 60, var8, var11, -1);
                  ArchiveNetworkClient.field_c.drawString(var6_ref_String__[var10], 60, var8, var11, -1);
                  var13Lifetime2 = Integer.toString(var12);
                  if (var3 != 0) {
                    var13Lifetime2 = MusicPatchEnvelope.formatElapsedGameTime(-127, false, true, -var12);
                  }
                  ArchiveNetworkClient.field_c.drawRightAligned(var13Lifetime2, 360, var8, var11, -1);
                  var2 = "";
                }
                var8 += 23;
              }
              if (((LobbyRoom.field_Xb != null)) &&
                (!(0 <= var9)) &&
                ((var3 == 0))) {
                var8 += 4;
                var10Lifetime1 = LobbyRoom.field_Xb.field_o[0];
                ArchiveNetworkClient.field_c.drawString(ValidationStatusWidget.field_V, 60, var8, 15637810, -1);
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(var10Lifetime1), 360, var8, 15637810, -1);
              }
              break regionExit1;
            }
            var2 = ModalDialogHost.field_G;
          }
        }
        var6 = DefaultTextWidgetRenderer.field_s.field_j + 225;
        DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var2, 16777215, -1, 210, var6, param0);
    }

    private final int getMenuOptionTopEdge(int param0, byte param1) {
        if (param1 != -80) {
          this.drawHighscoresScreen(-72);
        }
        if (!NameSuggestionsPanel.field_Q[this.field_b]) {
          if (this.field_a.itemCount - 1 == param0) {
            if (this.field_b == 7 ||
              this.field_b == 8 ||
              6 == this.field_b ||
              this.field_b == 17 ||
              this.field_b == 18 ||
              this.field_b == 21) {
              return 430;
            }
            if (5 == this.field_b) {
              return 380;
            }
          }
          return NameSuggestionsPanel.field_F[this.field_b] + param0 * NameSuggestionsPanel.field_H[this.field_b];
        }
        if (13 == this.field_b &&
          param0 == 2) {
          return NameSuggestionsPanel.field_F[this.field_b] - 38;
        }
        return NameSuggestionsPanel.field_F[this.field_b];
    }

    private final int getMenuOptionHeight(int param0, byte param1) {
        if (param1 != -116) {
          this.field_b = -4;
        }
        return 30;
    }

    private final void handleMenuAction(boolean param0, byte param1, boolean param2, int param3) {
        int stackIn_11_0 = 0;
        int stackIn_81_0 = 0;
        GameplayScreen stackIn_201_0 = null;
        int var5;
        int var6;
        int var7;
        int var8;
        String var8_ref_String;
        GameplayScreen var8_ref_tr;
        int var9;
        String var9_ref_String;
        int var10;
        int var11;
        String var12;
        GameplayScreen var13;
        int var9Lifetime1;
        int var10Lifetime1;
        int var10Lifetime1Lifetime1;
        var11 = Vertigo2.field_L ? 1 : 0;
        if (param1 > -56) {
          this.field_b = 20;
        }
        var5 = NameSuggestionsPanel.field_O[this.field_b][param3];
        if (var5 != 21 &&
          var5 != 20 &&
          this.field_a.isActivationRequested(84)) {
          WidgetAppearance.playSoundEffect(LobbyThemeAndLeaderboardSupport.field_b[0][0], false);
        }
        if (FullscreenFocusCanvas.field_d.field_t >= 0) {
          stackIn_11_0 = FullscreenFocusCanvas.field_d.field_t;
        } else {
          stackIn_11_0 = 0;
        }
        regionExit1: {
          var6 = stackIn_11_0;
          var8 = var5;
          if (0 != var8) {
            regionExit2: {
              if (var8 == 28) {
                if (this.field_a.isActivationRequested(84)) {
                  var8 = param2 ? 1 : 0;
                  MaskBlendTextureFilter.requestGameMenuTransition((byte) 79, var8 != 0, LevelRenderer.field_n, -3);
                }
              } else {
                if (35 == var8) {
                  if (!(!this.field_a.isActivationRequested(84))) {
                    var8 = param2 ? 1 : 0;
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) -60, var8 != 0, LevelRenderer.field_n, -7);
                  }
                  break regionExit1;
                }
                if (32 == var8) {
                  if (!(!this.field_a.isActivationRequested(84))) {
                    if (QuickChatMenuBuilder.isGuestMode(49)) {
                      SoundCache.openLoginForGuestSession(23);
                    } else {
                      ColorGradientTextureFilter.field_E = new PlayerState[1];
                      ColorGradientTextureFilter.field_E[0] = new PlayerState(0, false, 0, false, false, false);
                      TextLineMetrics.field_b = new LevelSimulation(3, ColorGradientTextureFilter.field_E, false, false);
                      if (CanvasInputAndMusicPatchSupport.field_d.field_t < 0) {
                        stackIn_81_0 = 0;
                      } else {
                        stackIn_81_0 = CanvasInputAndMusicPatchSupport.field_d.field_t;
                      }
                      var8 = stackIn_81_0;
                      TextLineMetrics.field_b.loadLevel((byte) 63, var8, CheckboxLabelStyle.field_h[0][var8]);
                      if (!ValidationStatusWidget.field_V.equals("")) {
                        var9_ref_String = ValidationStatusWidget.field_V;
                      } else {
                        var9_ref_String = PacketBuffer.field_o;
                      }
                      ChatPacketAndOverlaySupport.field_l = new LevelRenderer(0, 1, new String[]{var9_ref_String});
                      SpriteWidthsAndLobbySetup.field_a = false;
                      var10 = param2 ? 1 : 0;
                      MaskBlendTextureFilter.requestGameMenuTransition((byte) 55, var10 != 0, LevelRenderer.field_n, 19);
                    }
                  }
                  break regionExit1;
                }
                if (33 == var8) {
                  if (!(!this.field_a.isActivationRequested(84))) {
                    var8 = param2 ? 1 : 0;
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) -51, var8 != 0, LevelRenderer.field_n, -6);
                  }
                  break regionExit1;
                }
                if (var8 == 34) {
                  if (!(!this.field_a.isActivationRequested(84))) {
                    if (!QuickChatMenuBuilder.isGuestMode(49)) {
                      var8 = param2 ? 1 : 0;
                      MaskBlendTextureFilter.requestGameMenuTransition((byte) 124, var8 != 0, LevelRenderer.field_n, 21);
                    } else {
                      ColorGradientTextureFilter.field_E = new PlayerState[1];
                      ColorGradientTextureFilter.field_E[0] = new PlayerState(0, false, 0, false, false, false);
                      LobbyTabLayout.field_d = new LevelSimulation(0, ColorGradientTextureFilter.field_E, false, false);
                      LobbyTabLayout.field_d.loadLevel((byte) -51, var6, CheckboxLabelStyle.field_h[0][var6]);
                      if (null == ValidationStatusWidget.field_V) {
                        var8_ref_String = PacketBuffer.field_o;
                      } else {
                        var8_ref_String = ValidationStatusWidget.field_V;
                      }
                      ChatPacketAndOverlaySupport.field_l = new LevelRenderer(0, 1, new String[]{var8_ref_String});
                      var9 = param2 ? 1 : 0;
                      MaskBlendTextureFilter.requestGameMenuTransition((byte) -87, var9 != 0, LevelRenderer.field_n, 13);
                    }
                  }
                  break regionExit1;
                }
                if (var8 == 1) {
                  if (!(!this.field_a.isActivationRequested(84))) {
                    if (QuickChatMenuBuilder.isGuestMode(49)) {
                      var8 = 0;
                      MusicPatchPcmStream.openGameNoticeOverlay(true, (byte) 127, var8, param2, HuffmanCodec.field_g);
                    } else {
                      var8 = param2 ? 1 : 0;
                      MaskBlendTextureFilter.requestGameMenuTransition((byte) 70, var8 != 0, LevelRenderer.field_n, -4);
                    }
                  }
                  break regionExit1;
                }
                if (var8 == 2) {
                  if (!(!this.field_a.isActivationRequested(84))) {
                    var8 = param2 ? 1 : 0;
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) -90, var8 != 0, LevelRenderer.field_n, -1);
                  }
                  break regionExit1;
                }
                if (7 == var8) {
                  if (!(!this.field_a.isActivationRequested(84))) {
                    if (this.field_b == 11) {
                      MouseWheelInput.field_a = false;
                      AnimatedMenuBackdrop.field_c = true;
                      SpriteSheetDecoder.field_d = false;
                    }
                    var8 = param2 ? 1 : 0;
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) -74, var8 != 0, LevelRenderer.field_n, 0);
                  }
                  break regionExit1;
                }
                if (var8 == 24) {
                  if (this.field_a.isActivationRequested(84)) {
                    var8 = param2 ? 1 : 0;
                    MaskBlendTextureFilter.requestGameMenuTransition((byte) 114, var8 != 0, LevelRenderer.field_n, 0);
                    SectorCacheStore.field_f = true;
                  }
                } else {
                  if (var8 != 22) {
                    if (5 == var8) {
                      if (!(!this.field_a.isActivationRequested(84))) {
                        TextureDrawingPrimitive.field_b = 0;
                        var8 = param2 ? 1 : 0;
                        MaskBlendTextureFilter.requestGameMenuTransition((byte) 33, var8 != 0, LevelRenderer.field_n, 7);
                      }
                      break regionExit1;
                    }
                    if (var8 == 8) {
                      if (this.field_a.isActivationRequested(84)) {
                        var8 = RegistrationAgreementPane.field_O;
                        var9Lifetime1 = param2 ? 1 : 0;
                        MaskBlendTextureFilter.requestGameMenuTransition((byte) 46, var9Lifetime1 != 0, LevelRenderer.field_n, var8);
                      }
                    } else {
                      if (var8 == 4) {
                        if (!(!this.field_a.isActivationRequested(84))) {
                          var8 = param2 ? 1 : 0;
                          MaskBlendTextureFilter.requestGameMenuTransition((byte) -90, var8 != 0, LevelRenderer.field_n, 6);
                        }
                        break regionExit1;
                      }
                      if (var8 == 3) {
                        if (!(!this.field_a.isActivationRequested(84))) {
                          if (9 != this.field_b) {
                            var8 = param2 ? 1 : 0;
                            MaskBlendTextureFilter.requestGameMenuTransition((byte) -127, var8 != 0, LevelRenderer.field_n, 5);
                          } else {
                            var8 = param2 ? 1 : 0;
                            MaskBlendTextureFilter.requestGameMenuTransition((byte) 92, var8 != 0, LevelRenderer.field_n, 5);
                          }
                        }
                        break regionExit1;
                      }
                      if (var8 == 20) {
                        var7 = 0;
                        if (this.field_a.isHomePressed((byte) 45) &&
                          0 < DelegatingCanvas.field_e) {
                          var7 = 1;
                          TextHotspotBounds.setSoundEffectVolume(106, 0);
                        }
                        if (this.field_a.isEndPressed(0) &&
                          DelegatingCanvas.field_e < 256) {
                          var7 = 1;
                          TextHotspotBounds.setSoundEffectVolume(31, 256);
                        }
                        if (this.field_a.isPointerHeld((byte) 85)) {
                          var8 = this.getMenuOptionLeftEdge(param3, 26) - (-this.getMenuOptionRightEdge(param3, 127) - GameShell.field_x) - 120 >> 1;
                          var9Lifetime1 = PacketBuffer.field_n - var8;
                          var10Lifetime1 = var9Lifetime1 * 256 / 120;
                          var7 = 1;
                          if (var10Lifetime1 > 0) {
                            if (256 <= var10Lifetime1) {
                              TextHotspotBounds.setSoundEffectVolume(-79, 256);
                            } else {
                              TextHotspotBounds.setSoundEffectVolume(-73, var10Lifetime1);
                            }
                          } else {
                            TextHotspotBounds.setSoundEffectVolume(103, 0);
                          }
                        }
                        if (this.field_a.isLeftPressed(-101) &&
                          0 < DelegatingCanvas.field_e) {
                          var7 = 1;
                          EmailFormatValidator.decreaseSoundEffectVolume((byte) -94);
                        }
                        if (this.field_a.isRightPressed(-98) &&
                          DelegatingCanvas.field_e < 256) {
                          var7 = 1;
                          MeshProjectionAndLobbyResources.increaseSoundEffectVolume(10);
                        }
                        if ((var7 != 0)) {
                          if (this.field_a.isPointerHeld((byte) 85) &&
                            ProxyAuthenticationRequiredException.field_f <= CellularNoiseTextureFilter.field_O) {
                            break regionExit2;
                          }
                          WidgetAppearance.playSoundEffect(LobbyThemeAndLeaderboardSupport.field_b[0][0], false);
                          CellularNoiseTextureFilter.field_O = ProxyAuthenticationRequiredException.field_f + 20;
                        }
                        break regionExit1;
                      }
                      if (var8 == 21) {
                        if (this.field_a.isHomePressed((byte) 45)) {
                          AudioAndDisplayState.setMusicPlaybackVolume(0, (byte) 126);
                        }
                        if (this.field_a.isEndPressed(0)) {
                          AudioAndDisplayState.setMusicPlaybackVolume(128, (byte) 124);
                        }
                        if (this.field_a.isPointerHeld((byte) 85)) {
                          var8 = -120 + (this.getMenuOptionLeftEdge(param3, 49) + this.getMenuOptionRightEdge(param3, 127)) + GameShell.field_x >> 1;
                          var9Lifetime1 = -var8 + PacketBuffer.field_n;
                          var10Lifetime1Lifetime1 = var9Lifetime1 * 128 / 120;
                          if (0 >= var10Lifetime1Lifetime1) {
                            AudioAndDisplayState.setMusicPlaybackVolume(0, (byte) 122);
                          } else {
                            if (var10Lifetime1Lifetime1 < 128) {
                              AudioAndDisplayState.setMusicPlaybackVolume(var10Lifetime1Lifetime1, (byte) 122);
                            } else {
                              AudioAndDisplayState.setMusicPlaybackVolume(128, (byte) 123);
                            }
                          }
                        }
                        if (this.field_a.isLeftPressed(-90)) {
                          AudioAndDisplayState.setMusicPlaybackVolume(AlternateAccountNameLoginRequest.field_k - 16, (byte) 125);
                        }
                        if (this.field_a.isRightPressed(-98)) {
                          AudioAndDisplayState.setMusicPlaybackVolume(AlternateAccountNameLoginRequest.field_k + 16, (byte) 122);
                        }
                        if (AlternateAccountNameLoginRequest.field_k >= 128) {
                          AudioAndDisplayState.setMusicPlaybackVolume(128, (byte) 126);
                        }
                        if (!(AlternateAccountNameLoginRequest.field_k > 0)) {
                          AudioAndDisplayState.setMusicPlaybackVolume(0, (byte) 122);
                        }
                        break regionExit1;
                      }
                      if (6 == var8) {
                        if (!(!this.field_a.isActivationRequested(84))) {
                          if (CellularNoiseTextureFilter.field_L != null) {
                            FullscreenAndNameEntrySupport.leaveAlternateDisplayFrame((byte) 125);
                          } else {
                            SocketConnector.requestGameFullscreen(9790, param2);
                          }
                        }
                        break regionExit1;
                      }
                      if (var8 == 30) {
                        if (!(!this.field_a.isActivationRequested(84))) {
                          var8 = GrayscaleAverageTextureFilter.field_B;
                          var8++;
                          if (ConstantColorTextureFilter.field_H.length <= var8) {
                            var8 = 0;
                          }
                          BitPacketBuffer.selectGraphicsQualityPreset(-32460, var8);
                        }
                        break regionExit1;
                      }
                      if (var8 != 9) {
                        if (var8 == 10) {
                          if (!(!this.field_a.isActivationRequested(84))) {
                            LobbyAndRasterUtilities.field_d.sendDrawOfferAction(-101);
                            var8 = param2 ? 1 : 0;
                            MaskBlendTextureFilter.requestGameMenuTransition((byte) 94, var8 != 0, LevelRenderer.field_n, -1);
                          }
                          break regionExit1;
                        }
                        if (var8 != 11) {
                          if (12 != var8) {
                            if (27 == var8) {
                              if (this.field_a.isActivationRequested(84) ||
                                param0) {
                                if (null == LobbyAndRasterUtilities.field_d) {
                                  stackIn_201_0 = AccountCreationResultPanel.field_pb;
                                } else {
                                  stackIn_201_0 = LobbyAndRasterUtilities.field_d;
                                }
                                var13 = stackIn_201_0;
                                var8_ref_tr = var13;
                                if (var13.field_D.field_j == 0) {
                                  var13.leaveGameAndSelectResultsScreen(2, param2);
                                  AnimatedMenuBackdrop.field_c = true;
                                  SpriteSheetDecoder.field_d = false;
                                  break regionExit1;
                                }
                                if (var13.field_D.field_j == 3) {
                                  SpriteWidthsAndLobbySetup.field_a = false;
                                  var13.leaveGameAndSelectResultsScreen(2, param2);
                                  SpriteSheetDecoder.field_d = false;
                                  AnimatedMenuBackdrop.field_c = true;
                                  var9Lifetime1 = param2 ? 1 : 0;
                                  MaskBlendTextureFilter.requestGameMenuTransition((byte) -124, var9Lifetime1 != 0, LevelRenderer.field_n, 19);
                                }
                              }
                            } else {
                              if (13 != var8) {
                                if (var8 == 14) {
                                  if (!this.field_a.isActivationRequested(84)) {
                                    break regionExit2;
                                  }
                                  CampaignProgressUpdate.field_v = 0;
                                  break regionExit1;
                                }
                                if (var8 == 15) {
                                  if (!this.field_a.isActivationRequested(84)) {
                                    break regionExit2;
                                  }
                                  CampaignProgressUpdate.field_v = 1;
                                  break regionExit1;
                                }
                                if (var8 == 16) {
                                  if (!this.field_a.isActivationRequested(84)) {
                                    break regionExit2;
                                  }
                                  CampaignProgressUpdate.field_v = 2;
                                  break regionExit1;
                                }
                                if (var8 == 36) {
                                  if (!this.field_a.isActivationRequested(84)) {
                                    break regionExit2;
                                  }
                                  CampaignProgressUpdate.field_v = 4;
                                  break regionExit1;
                                }
                                if (var8 == 17) {
                                  if (!(!this.field_a.isActivationRequested(84))) {
                                    HighscoreSummaryRow.field_k = 0;
                                  }
                                  break regionExit1;
                                }
                                if (var8 == 18) {
                                  if (!this.field_a.isActivationRequested(84)) {
                                    break regionExit2;
                                  }
                                  HighscoreSummaryRow.field_k = 1;
                                  break regionExit1;
                                }
                                if (var8 == 23) {
                                  if (!(!this.field_a.isActivationRequested(84))) {
                                    if (this.field_b == 10) {
                                      var12 = (String) null;
                                      StartupProgressAndChatButton.setStartupProgress((byte) -91, (String) null, 9);
                                    } else {
                                      if (this.field_b != 8 &&
                                        5 != this.field_b &&
                                        this.field_b != 6 &&
                                        this.field_b != 13 &&
                                        this.field_b != 19) {
                                        break regionExit2;
                                      }
                                      StartupProgressAndChatButton.setStartupProgress((byte) -99, ReflectionCheckRequest.field_x, this.field_b);
                                    }
                                  }
                                  break regionExit1;
                                }
                                if (var8 == 25) {
                                  if (!this.field_a.isActivationRequested(84)) {
                                    break regionExit2;
                                  }
                                  if (!this.isMenuOptionEnabled(param3, (byte) 72)) {
                                    break regionExit2;
                                  }
                                  TextureDrawingPrimitive.field_b = TextureDrawingPrimitive.field_b - 1;
                                  break regionExit1;
                                }
                                if (var8 == 26) {
                                  if (!this.field_a.isActivationRequested(84)) {
                                    break regionExit2;
                                  }
                                  if (!this.isMenuOptionEnabled(param3, (byte) 111)) {
                                    break regionExit2;
                                  }
                                  TextureDrawingPrimitive.field_b = TextureDrawingPrimitive.field_b + 1;
                                  break regionExit1;
                                }
                                if (var8 == 19) {
                                  if (!(!this.field_a.isActivationRequested(84))) {
                                    MedalTimeAndNameStatus.openQuitPage(LoginPanel.getActiveApplet((byte) -95), -115);
                                  }
                                  break regionExit1;
                                }
                                if (var8 == 29) {
                                  if (!(!this.field_a.isActivationRequested(84))) {
                                    var8 = param2 ? 1 : 0;
                                    MaskBlendTextureFilter.requestGameMenuTransition((byte) 54, var8 != 0, LevelRenderer.field_n, 17);
                                  }
                                  break regionExit1;
                                }
                                if (var8 != 31) {
                                  break regionExit1;
                                }
                                if (!this.field_a.isActivationRequested(84)) {
                                  break regionExit1;
                                }
                                var8 = param2 ? 1 : 0;
                                MaskBlendTextureFilter.requestGameMenuTransition((byte) -98, var8 != 0, LevelRenderer.field_n, 18);
                                break regionExit2;
                              }
                            }
                            if ((this.field_a.isActivationRequested(84) ||
                              param0)) {
                              if (LevelRenderer.field_b) {
                                var8 = param2 ? 1 : 0;
                                MaskBlendTextureFilter.requestGameMenuTransition((byte) 92, var8 != 0, LevelRenderer.field_n, -5);
                              }
                              if (!(!PacketBuffer.field_q)) {
                                LobbyPlayerRow.sendSpectateGameRequest(11, (byte) -47, 0);
                              }
                            }
                            break regionExit1;
                          }
                          if (this.field_a.isActivationRequested(84)) {
                            LobbyAndRasterUtilities.field_d.sendRematchRequest(-27588);
                            var8 = param2 ? 1 : 0;
                            MaskBlendTextureFilter.requestGameMenuTransition((byte) -57, var8 != 0, LevelRenderer.field_n, -1);
                          }
                        } else {
                          if (this.field_a.isActivationRequested(84)) {
                            LobbyAndRasterUtilities.field_d.sendResignRequest(true);
                            var8 = param2 ? 1 : 0;
                            MaskBlendTextureFilter.requestGameMenuTransition((byte) -84, var8 != 0, LevelRenderer.field_n, -1);
                          }
                        }
                      } else {
                        if (this.field_a.isActivationRequested(84)) {
                          LobbyAndRasterUtilities.field_d.leaveGameAndSelectResultsScreen(2, param2);
                          AnimatedMenuBackdrop.field_c = true;
                          SpriteSheetDecoder.field_d = false;
                        }
                      }
                    }
                  } else {
                    if (this.field_a.isActivationRequested(84)) {
                      var8 = param2 ? 1 : 0;
                      MaskBlendTextureFilter.requestGameMenuTransition((byte) -84, var8 != 0, LevelRenderer.field_n, 8);
                    }
                  }
                }
              }
            }
          } else {
            if (this.field_a.isActivationRequested(84)) {
              ColorGradientTextureFilter.field_E = new PlayerState[1];
              ColorGradientTextureFilter.field_E[0] = new PlayerState(0, false, 0, false, false, false);
              LobbyTabLayout.field_d = new LevelSimulation(0, ColorGradientTextureFilter.field_E, false, false);
              LobbyTabLayout.field_d.loadLevel((byte) 91, var6, CheckboxLabelStyle.field_h[0][var6]);
              ChatPacketAndOverlaySupport.field_l = new LevelRenderer(0, 1, new String[]{ValidationStatusWidget.field_V});
              var8 = param2 ? 1 : 0;
              MaskBlendTextureFilter.requestGameMenuTransition((byte) 74, var8 != 0, LevelRenderer.field_n, 13);
            }
          }
        }
    }

    final void restoreMenuSelection(int param0, boolean param1, int param2) {
        if (param0 > -78) {
          this.drawMenuOption(67, true, -90);
        }
        if (0 < this.field_a.selectedIndex) {
          param2 = this.field_a.selectedIndex;
        }
        this.field_a.initializeSelection(param1, this.findMenuOptionAtPointer(110, PacketBuffer.field_n, MenuProjectionAndPointerState.field_d), param2, (byte) 80);
        WeightedCacheEntry.field_t = -1;
        CellularNoiseTextureFilter.field_O = ProxyAuthenticationRequiredException.field_f;
        ConfirmedEmailAvailabilityValidator.field_q = -1;
    }

    final void drawMenuScreen(byte param0) {
        int discarded$0 = 0;
        RasterTextOverlay stackIn_32_0 = null;
        boolean stackIn_32_1 = false;
        boolean stackIn_33_2 = false;
        RasterTextOverlay stackIn_35_0 = null;
        int stackIn_35_1 = 0;
        boolean stackIn_36_2 = false;
        RasterTextOverlay stackIn_38_0 = null;
        boolean stackIn_39_1 = false;
        int stackIn_70_1 = 0;
        boolean stackIn_71_2 = false;
        Object stackIn_74_0;
        int stackIn_74_1;
        int stackIn_74_2;
        int stackIn_74_3;
        int var2;
        Sprite var2_ref_er;
        int var3;
        Sprite var4;
        regionExit1: {
          var3 = Vertigo2.field_L ? 1 : 0;
          if (this.field_b == 0) {
            MeshMaterial.field_a.draw(-70, 480 - (MeshMaterial.field_a.field_t + 20));
            ClampTextureFilter.field_F.draw(50, 10);
            MusicPatchPcmStream.drawTranslucentDialogFrame(this.getMenuOptionTopEdge(this.field_a.itemCount - 1, (byte) -80) + (this.getMenuOptionHeight(-1 + this.field_a.itemCount, (byte) -116) - (this.getMenuOptionTopEdge(0, (byte) -80) - 2 * IntrusiveNode.field_f)), this.getMenuOptionRightEdge(0, -99) + (-this.getMenuOptionLeftEdge(0, 24) + 2 * IntrusiveNode.field_f), this.getMenuOptionTopEdge(0, (byte) -80) - IntrusiveNode.field_f, this.getMenuOptionLeftEdge(0, param0 ^ -17) - IntrusiveNode.field_f, -101, 150);
          } else {
            if (this.field_b != 17 &&
              this.field_b != 18 &&
              this.field_b != 21) {
              if (1 != this.field_b &&
                this.field_b != 2 &&
                this.field_b != 22 &&
                this.field_b != 3 &&
                this.field_b != 4) {
                if (13 == this.field_b) {
                  if (ChatPacketAndOverlaySupport.field_l != null &&
                    LobbyTabLayout.field_d != null) {
                    TriangleRasterizer.setProjectionCenter(450, 240);
                    ChatPacketAndOverlaySupport.field_l.drawLevelSelectionPreview(0, param0 + 223, LobbyTabLayout.field_d);
                  }
                  TriangleRasterizer.centerProjection();
                  MusicPatchPcmStream.drawTranslucentDialogFrame(320, 280, 100, 30, 86, 150);
                  FullscreenFocusCanvas.field_d.drawLevelSelectionRows(param0 + 116);
                } else {
                  if (19 == this.field_b) {
                    if (null != ChatPacketAndOverlaySupport.field_l &&
                      null != TextLineMetrics.field_b) {
                      TriangleRasterizer.setProjectionCenter(545, 160);
                      ChatPacketAndOverlaySupport.field_l.drawAlternateLevelPreview(false, 0, TextLineMetrics.field_b, (byte) 119);
                    }
                    TriangleRasterizer.centerProjection();
                    MusicPatchPcmStream.drawTranslucentDialogFrame(320, 280, 100, 30, 75, 150);
                    CanvasInputAndMusicPatchSupport.field_d.drawLevelSelectionRows(2);
                    MusicPatchPcmStream.drawTranslucentDialogFrame(160, 148, 100, 330, 91, 150);
                    if (SocketConnector.field_c != null) {
                      var2 = SocketConnector.field_c[CanvasInputAndMusicPatchSupport.field_d.field_t];
                      if (null != SocketConnector.field_c &&
                        CanvasInputAndMusicPatchSupport.field_d.field_t >= 0 &&
                        CanvasInputAndMusicPatchSupport.field_d.field_t < 50) {
                        ArchiveNetworkClient.field_c.drawCentred(Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-49, true, false, var2)}, AlphaWidgetContainer.field_L, ~param0), 404, 125, 16777215, -1);
                      }
                      MouseWheelInput.field_c.drawScaled(350, 140, 28, 26);
                      ArchiveNetworkClient.field_c.drawString(MusicPatchEnvelope.formatElapsedGameTime(-42, false, false, ConstantColorTextureFilter.field_B[CanvasInputAndMusicPatchSupport.field_d.field_t]), 390, 160, 16777215, -1);
                      ContextMenuWidget.field_Kb.drawScaled(350, 175, 28, 26);
                      ArchiveNetworkClient.field_c.drawString(MusicPatchEnvelope.formatElapsedGameTime(param0 + 1, false, false, MedalTimeAndNameStatus.field_e[CanvasInputAndMusicPatchSupport.field_d.field_t]), 390, 195, 16777215, -1);
                      QuickChatAndRotationSupport.field_a.drawScaled(350, 210, 28, 26);
                      ArchiveNetworkClient.field_c.drawString(MusicPatchEnvelope.formatElapsedGameTime(-88, false, false, DisplacementTextureFilter.field_E[CanvasInputAndMusicPatchSupport.field_d.field_t]), 390, 230, 16777215, -1);
                    }
                    this.drawLevelPreviewHighscores(-14189);
                  } else {
                    if (10 != this.field_b) {
                      if (this.field_b == 5) {
                        this.drawHighscoresScreen(11059);
                      } else {
                        if (this.field_b == 7) {
                          PlayerNameAndMenuSupport.drawGameplayHelpPage(-32163);
                        } else {
                          if (this.field_b == 8) {
                            this.drawAchievementGrid(-1, false);
                          } else {
                            if (this.field_b == 9) {
                              this.drawAchievementGrid(-1, true);
                            } else {
                              if (this.field_b == 14) {
                                this.drawCenteredMenuIllustration(3767);
                              } else {
                                if (this.field_b == 20) {
                                  this.drawLevelTimeComparison((byte) 122);
                                } else {
                                  if (this.field_b == 15) {
                                    this.drawCampaignProgressSummary(380);
                                  } else {
                                    if (this.field_b == 16) {
                                      this.drawMatchResultSummary((byte) 97);
                                    } else {
                                      if (this.field_b == 6) {
                                        this.drawMatchLeaderboard(true);
                                      } else {
                                        if ((11 == this.field_b)) {
                                          DefaultTextWidgetRenderer.field_s.renderWrappedTextToOverlay(1, -1, HuffmanCodec.field_i, 480, 0, 100, 1, 440, 1, 16777215);
                                        }
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    } else {
                      var2 = this.getMenuOptionTopEdge(0, (byte) -80) - 95;
                      MusicPatchPcmStream.drawTranslucentDialogFrame(280, 490, var2, 75, param0 ^ -10, 150);
                      var2 += 40;
                      DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(IntrusiveNodeHashTable.field_f, 16777215, -1, 320, var2, 2);
                      var2 += 40;
                      stackIn_32_0 = DefaultTextWidgetRenderer.field_s;
                      stackIn_32_1 = true;
                      stackIn_33_2 = (TextureDrawingPrimitive.field_e != 0);
                      ((RasterTextOverlay) (Object) stackIn_32_0).renderTextAlignedByWidthDivisor(LoginDialogState.getResultSavingPromptPrefix(stackIn_32_1, stackIn_33_2, 6337, true), 16777215, -1, 320, var2, 2);
                      var2 += 100;
                      stackIn_35_0 = DefaultTextWidgetRenderer.field_s;
                      stackIn_35_1 = 116;
                      stackIn_36_2 = (0 != TextureDrawingPrimitive.field_e);
                      ((RasterTextOverlay) (Object) stackIn_35_0).renderTextAlignedByWidthDivisor(CampaignScoreSubmission.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_35_1, stackIn_36_2, true, true), 16777215, -1, 320, var2, 2);
                      var2 += 80;
                      stackIn_38_0 = DefaultTextWidgetRenderer.field_s;
                      stackIn_39_1 = (TextureDrawingPrimitive.field_e != 0);
                      ((RasterTextOverlay) (Object) stackIn_38_0).renderTextAlignedByWidthDivisor(SoundCache.getUnsavedResultsDiscardPromptSuffix(stackIn_39_1, 1342181375, true, true), 16777215, -1, 320, var2, 2);
                    }
                  }
                }
              } else {
                MusicPatchPcmStream.drawTranslucentDialogFrame(this.getMenuOptionTopEdge(-1 + this.field_a.itemCount, (byte) -80) + this.getMenuOptionHeight(this.field_a.itemCount - 1, (byte) -116) - this.getMenuOptionTopEdge(0, (byte) -80) + IntrusiveNode.field_f * 2, this.getMenuOptionRightEdge(0, 127) - this.getMenuOptionLeftEdge(0, 89) + 2 * IntrusiveNode.field_f, this.getMenuOptionTopEdge(0, (byte) -80) - IntrusiveNode.field_f, this.getMenuOptionLeftEdge(0, 25) - IntrusiveNode.field_f, -72, 150);
              }
              break regionExit1;
            }
            MusicPatchPcmStream.drawTranslucentDialogFrame(this.getMenuOptionTopEdge(-2 + this.field_a.itemCount, (byte) -80) - (-this.getMenuOptionHeight(this.field_a.itemCount - 2, (byte) -116) + this.getMenuOptionTopEdge(0, (byte) -80)) + 2 * IntrusiveNode.field_f, this.getMenuOptionRightEdge(0, param0 + 239) - this.getMenuOptionLeftEdge(0, 119) + 2 * IntrusiveNode.field_f, this.getMenuOptionTopEdge(0, (byte) -80) - IntrusiveNode.field_f, this.getMenuOptionLeftEdge(0, 17) - IntrusiveNode.field_f, param0 + 51, 150);
          }
        }
        if (0 <= this.field_b &&
          StartupProgressTracker.field_f[this.field_b] != null) {
          var4 = StartupProgressTracker.field_f[this.field_b];
          var2_ref_er = var4;
          var2_ref_er.draw(-(var4.field_y / 2) + 320, 50 - var4.field_t / 2);
        }
        for (var2 = 0; var2 < this.field_a.itemCount; var2++) {
          stackIn_70_1 = var2;
          stackIn_71_2 = (~var2 == ~this.field_a.selectedIndex);
          this.drawMenuOption(stackIn_70_1, stackIn_71_2, 1);
        }
        DefaultTextWidgetRenderer.field_s.compositePendingTextOverlay(param0 ^ 72);
        if (param0 != -114) {
          stackIn_74_0 = this;
          stackIn_74_1 = 98;
          stackIn_74_2 = -113;
          stackIn_74_3 = 89;
          discarded$0 = this.findMenuOptionAtPointer(stackIn_74_1, stackIn_74_2, stackIn_74_3);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_e = null;
        int var1 = -61 / ((62 - param0) / 47);
        field_c = null;
    }

    private final void drawMatchLeaderboard(boolean param0) {
        int var8 = 0;
        int var2;
        int var3;
        String var4;
        String[] var5;
        int[] var6;
        int var7;
        int var9;
        int var2Lifetime1;
        int var3Lifetime1;
        int var3Lifetime1Lifetime1;
        var9 = Vertigo2.field_L ? 1 : 0;
        TextureDrawingPrimitive.drawRoundedGameDialogFrame(78, 20, 100, 600, 320);
        if (QuickChatMenuBuilder.isGuestMode(49)) {
          this.drawAccountRequiredNotice(126);
          return;
        }
        if (SpriteImageTextureFilter.field_D == null) {
          SpriteImageTextureFilter.field_D = AnimationSkeleton.requestHighScoreTable(0, 10, (byte) -89, 7);
        }
        var2 = 120 + DefaultTextWidgetRenderer.field_s.field_j;
        if (!param0) {
          this.drawCampaignProgressSummary(1);
        }
        regionExit1: {
          var3 = 16777215;
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(var3, (byte) 123, -1, 48, QuickChatAndAccountResources.field_c, var2 - 10);
          DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(SavedLoginMethod.field_e, var3, -1, RichTextWidget.field_K[0], var2 - 10, 2);
          DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(IntrusiveNodeHashTable.field_h, var3, -1, RichTextWidget.field_K[1], var2 - 10, 2);
          DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(StrongCacheEntry.field_D, var3, -1, RichTextWidget.field_K[2], var2 - 10, 2);
          DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(ServerReplyDispatcher.field_b, var3, -1, RichTextWidget.field_K[3], -10 + var2, 2);
          DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(YawTransformConfiguration.field_a, var3, -1, RichTextWidget.field_K[4], -10 + var2, 2);
          var2 = 150 + ArchiveNetworkClient.field_c.field_z;
          if (!SpriteImageTextureFilter.field_D.field_v) {
            var4 = PlayerContextMenu.field_f;
          } else {
            if (SpriteImageTextureFilter.field_D.field_t != null) {
              var4 = LobbyRosterAndAchievementLabels.field_d;
              var5 = SpriteImageTextureFilter.field_D.field_t[HighscoreSummaryRow.field_k];
              var6 = SpriteImageTextureFilter.field_D.field_q[HighscoreSummaryRow.field_k];
              var7 = 0;
              for (var8 = 0; var8 < 10; var8++) {
                if (null != var5[var8]) {
                  var3Lifetime1 = 16777215;
                  if (PasswordValidator.isCurrentPlayerName(var5[var8], param0)) {
                    var7 = 1;
                    var3Lifetime1 = 15637810;
                  }
                  this.drawMatchRankingRow(var6[var8 * 4 + 2], var2, var6[4 * var8 + 3], (byte) 28, var6[var8 * 4], var8, var5[var8], var3Lifetime1, var6[var8 * 4 + 1]);
                  var4 = "";
                }
                var2 += 20;
              }
              if ((var7 == 0)) {
                var3Lifetime1Lifetime1 = 16777215;
                this.drawMatchRankingRow(SpriteImageTextureFilter.field_D.field_u, var2, SpriteImageTextureFilter.field_D.field_p, (byte) 30, SpriteImageTextureFilter.field_D.field_y, -1, ValidationStatusWidget.field_V, var3Lifetime1Lifetime1, SpriteImageTextureFilter.field_D.field_s);
              }
              break regionExit1;
            }
            var4 = ModalDialogHost.field_G;
          }
        }
        var2Lifetime1 = DefaultTextWidgetRenderer.field_s.field_j + 365;
        DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var4, 16777215, -1, 335, var2Lifetime1, 2);
        return;
    }

    static {
    }
}
