/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class MenuScreen {
    static long[] field_g;
    private AccountServiceAndBytePoolSupport field_f;
    private int field_e;
    static long[][] field_c;
    private int field_b;
    private int field_d;
    private int field_a;

    private final int getMenuItemHeight(byte param0, int param1) {
        if (param0 >= -100) {
          this.processMenuInput(11);
        }
        return 37;
    }

    private final int findMenuItemAt(int param0, byte param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        var6 = SolKnight.field_L ? 1 : 0;
        for (var4 = 0; NetworkGameClient.field_s[this.field_d].length > var4; var4++) {
          var5 = this.getMenuItemTopEdge(param1 - 225, var4);
          if (this.isMenuItemSelectable((byte) -4, var4) &&
            this.getMenuItemLeftEdge(var4, -3) <= param0 &&
            param0 < this.getMenuItemRightEdge(var4, (byte) 55) &&
            param2 >= var5 &&
            this.getMenuItemHeight((byte) -113, var4) + var5 > param2) {
            return var4;
          }
        }
        if (param1 != 111) {
          this.drawHighscoreTable(113);
        }
        return -1;
    }

    private final void handleMenuItemInput(boolean param0, int param1, int param2) {
        int stackIn_40_0 = 0;
        int stackIn_46_0 = 0;
        int stackIn_151_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        var8 = SolKnight.field_L ? 1 : 0;
        if (param1 != 2647) {
          this.field_b = -116;
        }
        regionExit1: {
          var4 = NetworkGameClient.field_s[this.field_d][param2];
          var5 = var4;
          if (var5 != 0) {
            if (var5 != 1) {
              if (var5 != 5) {
                if (var5 == 16) {
                  if (this.field_f.hasSelectionActivationEvent(0)) {
                    PacketBuffer.switchMenuScreen(param0, 9, -128);
                    LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                  }
                } else {
                  if (var5 != 14) {
                    if (var5 == 3) {
                      if (!(!this.field_f.hasSelectionActivationEvent(0))) {
                        PacketBuffer.switchMenuScreen(param0, 4, param1 - 2774);
                        MenuAndAccountFlowState.field_c = this.field_d;
                        LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                      }
                      break regionExit1;
                    }
                    if (6 == var5) {
                      if (this.field_f.hasSelectionActivationEvent(0)) {
                        PacketBuffer.switchMenuScreen(param0, MenuAndAccountFlowState.field_c, param1 - 2775);
                        LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                      }
                    } else {
                      if (var5 == 2) {
                        if (!(!this.field_f.hasSelectionActivationEvent(0))) {
                          PacketBuffer.switchMenuScreen(param0, 2, -127);
                          LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                        }
                        break regionExit1;
                      }
                      if (17 == var5) {
                        if (!(!this.field_f.hasSelectionActivationEvent(param1 ^ 2647))) {
                          if (!FrameHistoryAndPlayfieldResources.field_e) {
                            AchievementArchiveAndSessionState.field_a = AchievementArchiveAndSessionState.field_a + ImageProducerRasterBuffer.field_m * 100;
                          }
                          ClientProtocolPhaseAndLevelState.field_b = ClientProtocolPhaseAndLevelState.field_b + 1;
                          ResultsAndAccountStatusState.field_b = FinalScoreAndPlayfieldState.field_k;
                          DialogLayoutAndTextState.field_c = 0;
                          if (ClientProtocolPhaseAndLevelState.field_b == 4) {
                            ValidationStatusWidget.selectMusicTrack((byte) -96, 2, true);
                          }
                          if (ClientProtocolPhaseAndLevelState.field_b == 7) {
                            ValidationStatusWidget.selectMusicTrack((byte) -96, 3, true);
                          }
                          DirectByteStorage.field_d = 0;
                          ImageProducerRasterBuffer.field_m = 0;
                          FullscreenFocusCanvas.field_b = 10;
                          MidiPcmStream.field_A = 0;
                          AppletInputAndLoginRandomState.field_h = 0;
                          ModalDialog.field_G = new Asteroid[10];
                          LoginRetryAndKeyboardState.field_a = 0;
                          FrameHistoryAndPlayfieldResources.field_e = false;
                          ResultsAndAccountStatusState.field_f = 0;
                          RichTextLayout.field_p = 0;
                          SectorCacheStore.field_h = 0;
                          for (var5 = 0; var5 < FullscreenStatusDialog.field_W.length; var5 += 2) {
                            FullscreenStatusDialog.field_W[var5] = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(1280, EmailLoginCredentials.field_g, (byte) -116) - 640;
                            FullscreenStatusDialog.field_W[var5 + 1] = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(720, EmailLoginCredentials.field_g, (byte) 83);
                          }
                          PacketBuffer.switchMenuScreen(param0, -1, -128);
                          LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                        }
                        break regionExit1;
                      }
                      if (var5 == 18) {
                        if (!(!this.field_f.hasSelectionActivationEvent(0))) {
                          DirectByteStorage.field_d = 0;
                          ClientException.field_b = 0;
                          ReconnectAndVictoryState.field_d = 255;
                          FrameHistoryAndPlayfieldResources.field_e = true;
                          InsetInputFieldRenderer.field_p = -1;
                          if (!UsernameLoginCredentials.isGuestSessionMode(param1 ^ 2988)) {
                            AccountAndGameInputState.submitHighscoreIfNeeded(true);
                          }
                          ReconnectAndVictoryState.field_c = null;
                          if (UsernameLoginCredentials.isGuestSessionMode(507)) {
                            PacketBuffer.switchMenuScreen(param0, 8, -128);
                          } else {
                            if (SecondaryNodeDequeIterator.field_d != 0) {
                              PacketBuffer.switchMenuScreen(param0, 7, -127);
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            } else {
                              PacketBuffer.switchMenuScreen(param0, 2, -127);
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            }
                          }
                        }
                        break regionExit1;
                      }
                      if (var5 != 12) {
                        if (var5 == 13) {
                          if (this.field_f.isSliderMinimumKey((byte) 11)) {
                            IntrusiveNode.setMusicVolume(0, 10);
                          }
                          if (this.field_f.isSliderMaximumKey(12542)) {
                            IntrusiveNode.setMusicVolume(256, 10);
                          }
                          if (this.field_f.isPointerHeld(param1 ^ 2570)) {
                            var5 = 64 + (LoginCredentialType.field_a + 9);
                            var6 = (this.getMenuItemLeftEdge(param2, -3) + (this.getMenuItemRightEdge(param2, (byte) 55) - var5) >> 1) + LoginCredentialType.field_a + 8;
                            var7 = PacketBuffer.field_j - var6 << 2;
                            if (var7 <= 0) {
                              IntrusiveNode.setMusicVolume(0, 10);
                            } else {
                              if (var7 < 256) {
                                IntrusiveNode.setMusicVolume(var7, param1 - 2637);
                              } else {
                                IntrusiveNode.setMusicVolume(256, 10);
                              }
                            }
                          }
                          if (this.field_f.isDecreaseKey(0)) {
                            if (MenuPainterAndWeaponResources.field_l > 32) {
                              var5 = MenuPainterAndWeaponResources.field_l % 32;
                              if (var5 == 0) {
                                var5 = 32;
                              }
                              IntrusiveNode.setMusicVolume(MenuPainterAndWeaponResources.field_l - var5, 10);
                            } else {
                              IntrusiveNode.setMusicVolume(0, param1 - 2637);
                            }
                          }
                          if (!(!this.field_f.isIncreaseKey((byte) -72))) {
                            if (MenuPainterAndWeaponResources.field_l >= 224) {
                              IntrusiveNode.setMusicVolume(256, param1 ^ 2653);
                            } else {
                              var5 = MenuPainterAndWeaponResources.field_l % 32;
                              IntrusiveNode.setMusicVolume(32 + (MenuPainterAndWeaponResources.field_l - var5), 10);
                            }
                          }
                          break regionExit1;
                        }
                        if (4 == var5) {
                          if (!(!this.field_f.wasSelectionActivated((byte) -107))) {
                            if (FullscreenCanvasState.field_k != null) {
                              ProxySocketConnector.restoreCanvasAfterResize(14995);
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            } else {
                              var5 = param0 ? 1 : 0;
                              KeyQueueAndTickInterval.initializeMenuThemeAndFullscreen(false, 320, AchievementQueueAndMenuFrameResources.field_b, 2, SocketConnector.field_g.field_F + SocketConnector.field_g.field_s, SocketConnector.field_g, 8, BufferedSocket.field_b.field_F + BufferedSocket.field_b.field_s, BufferedSocket.field_b.field_F, AchievementQueueAndMenuFrameResources.field_b, 8, 240, BufferedSocket.field_b, SocketConnector.field_g.field_F, var5 != 0);
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            }
                          }
                          break regionExit1;
                        }
                        switch (var5) {
                          case 7:
                            if (!this.field_f.wasSelectionActivated((byte) -49)) {
                              break;
                            }
                            if (!UsernameLoginCredentials.isGuestSessionMode(507)) {
                              if (!UsernameLoginCredentials.isGuestSessionMode(507)) {
                                AccountAndGameInputState.submitHighscoreIfNeeded(true);
                              }
                              ReconnectAndVictoryState.field_c = null;
                              if (0 == SecondaryNodeDequeIterator.field_d) {
                                PacketBuffer.switchMenuScreen(param0, 2, -128);
                              } else {
                                PacketBuffer.switchMenuScreen(param0, 7, -127);
                              }
                            } else {
                              if (ResultsAndAccountStatusState.field_e != 0) {
                                PacketBuffer.switchMenuScreen(param0, 8, -128);
                              } else {
                                PacketBuffer.switchMenuScreen(param0, 0, -127);
                              }
                            }
                            stackIn_151_0 = (0 < ComboAndFullscreenStatusState.field_l) ? 0 : 9;
                            MenuAndAccountFlowState.field_c = stackIn_151_0;
                            LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            ValidationStatusWidget.selectMusicTrack((byte) -96, 0, true);
                            break;
                          case 8:
                            if (!this.field_f.wasSelectionActivated((byte) -94)) {
                              break;
                            }
                            NameValidationAndGameOverResources.field_c = 0;
                            LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            break;
                          case 9:
                            if (this.field_f.wasSelectionActivated((byte) -17)) {
                              NameValidationAndGameOverResources.field_c = 1;
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            }
                            break;
                          case 15:
                            if (!this.field_f.wasSelectionActivated((byte) -58)) {
                              break;
                            }
                            if (this.field_d != 3 &&
                              2 != this.field_d) {
                              if (8 != this.field_d) {
                                LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                                break;
                              }
                              LoginPanel.startMenuTransition((byte) -14, 7, 8);
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                              break;
                            }
                            LoginPanel.startMenuTransition((byte) -14, this.field_d, this.field_d);
                            LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            break;
                          default:
                            break;
                          case 11:
                            if (!this.field_f.hasSelectionActivationEvent(0)) {
                              break;
                            }
                            if (FullscreenCanvasState.field_k != null) {
                              ProxySocketConnector.restoreCanvasAfterResize(14995);
                            }
                            LevelResultsAndNameSuggestionResources.openQuitPage(-1, ContactListEntry.getActiveApplet(-81));
                            LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            break;
                          case 19:
                            if (this.field_f.hasSelectionActivationEvent(0)) {
                              if (null != FullscreenCanvasState.field_k) {
                                ProxySocketConnector.restoreCanvasAfterResize(14995);
                              }
                              GameAssetsAndFrameTimerState.openSubscriptionPage(25, ContactListEntry.getActiveApplet(-55));
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            }
                            break;
                          case 10:
                            if (this.field_f.wasSelectionActivated((byte) -42)) {
                              NameValidationAndGameOverResources.field_c = 2;
                              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                            }
                            break;
                        }
                      } else {
                        if (this.field_f.isSliderMinimumKey((byte) 11)) {
                          AccountAndGameInputState.setSoundVolume((byte) -88, 0);
                        }
                        if (this.field_f.isSliderMaximumKey(12542)) {
                          AccountAndGameInputState.setSoundVolume((byte) -52, 256);
                        }
                        if (this.field_f.isPointerHeld(65)) {
                          var5 = 64 + (LoginCredentialType.field_a + 9);
                          var6 = 8 + (-var5 + (this.getMenuItemLeftEdge(param2, -3) + this.getMenuItemRightEdge(param2, (byte) 55)) >> 1) + LoginCredentialType.field_a;
                          var7 = -var6 + PacketBuffer.field_j << 2;
                          if (0 >= var7) {
                            AccountAndGameInputState.setSoundVolume((byte) -86, 0);
                          } else {
                            if (256 <= var7) {
                              AccountAndGameInputState.setSoundVolume((byte) -82, 256);
                            } else {
                              AccountAndGameInputState.setSoundVolume((byte) -97, var7);
                            }
                          }
                        }
                        if (this.field_f.isDecreaseKey(0)) {
                          EmailValidationError.decreaseSoundVolumeStep(121);
                        }
                        if (this.field_f.isIncreaseKey((byte) -57)) {
                          ProxyAuthenticationRequiredException.increaseSoundVolumeStep((byte) -39);
                        }
                      }
                    }
                  } else {
                    if (this.field_f.hasSelectionActivationEvent(param1 - 2647)) {
                      PacketBuffer.switchMenuScreen(param0, 3, -128);
                      MenuAndAccountFlowState.field_c = this.field_d;
                      LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                    }
                  }
                }
              } else {
                if (this.field_f.hasSelectionActivationEvent(0)) {
                  PacketBuffer.switchMenuScreen(param0, 0, -128);
                  LoginIdentifier.playScaledSoundEffect(true, 14, 256);
                }
              }
            } else {
              if (this.field_f.hasSelectionActivationEvent(0)) {
                PacketBuffer.switchMenuScreen(param0, -1, -128);
                stackIn_46_0 = (ComboAndFullscreenStatusState.field_l > 0) ? 0 : 9;
                MenuAndAccountFlowState.field_c = stackIn_46_0;
                LoginIdentifier.playScaledSoundEffect(true, 14, 256);
              }
            }
          } else {
            if (this.field_f.hasSelectionActivationEvent(0)) {
              ImageProducerRasterBuffer.field_n = false;
              ClientException.field_b = -1;
              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + ClientRequestAndFrameState.field_p;
              SectorCacheStore.field_b = null;
              ReconnectAndVictoryState.field_c = null;
              DialogLayoutAndTextState.field_c = 0;
              SecondaryNodeDequeIterator.field_d = 0;
              ClientRequestAndFrameState.field_p = 0;
              ClientRequestAndFrameState.field_h = ClientRequestAndFrameState.field_h - LogoSpriteAndProjectionState.field_f;
              ImageProducerRasterBuffer.field_m = 0;
              RegistrationAndAchievementState.field_c = 0;
              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t - (SectorCacheStore.field_i >>> 11) * LogoSpriteAndProjectionState.field_f;
              InsetInputFieldRenderer.field_p = 2;
              FullscreenFocusCanvas.field_b = 10;
              ClientProtocolPhaseAndLevelState.field_b = 0;
              FrameHistoryAndPlayfieldResources.field_e = false;
              LoginRetryAndKeyboardState.field_a = 0;
              LogoSpriteAndProjectionState.field_f = 0;
              SectorCacheStore.field_h = 0;
              AchievementArchiveAndSessionState.field_a = 0;
              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + ResultsAndAccountStatusState.field_e;
              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t - (ClientRequestAndFrameState.field_h >>> 17) * FinalScoreAndPlayfieldState.field_k;
              SectorCacheStore.field_i = SectorCacheStore.field_i - FinalScoreAndPlayfieldState.field_k;
              AppletInputAndLoginRandomState.field_h = 0;
              MidiPcmStream.field_A = 0;
              ProxyAuthenticationRequiredException.field_a = 0;
              ResultsAndAccountStatusState.field_b = 0;
              ResultsAndAccountStatusState.field_e = 0;
              RichTextLayout.field_p = 0;
              ProgressMessageDialog.field_ib = 0;
              ComboAndFullscreenStatusState.field_j = 0;
              ContactListEntry.field_hb = 0;
              ResultsAndAccountStatusState.field_f = 0;
              FinalScoreAndPlayfieldState.field_k = 0;
              ModalDialog.field_G = null;
              ValidationStatusWidget.selectMusicTrack((byte) -96, 1, true);
              PacketBuffer.switchMenuScreen(param0, -1, param1 ^ -2601);
              stackIn_40_0 = (ComboAndFullscreenStatusState.field_l > 0) ? 0 : 9;
              MenuAndAccountFlowState.field_c = stackIn_40_0;
              LoginIdentifier.playScaledSoundEffect(true, 14, 256);
            }
          }
        }
    }

    private final void updateMenuKeyboardSelection(int param0) {
        int var3;
        var3 = SolKnight.field_L ? 1 : 0;
        if (this.field_d == 2 &&
          !UsernameLoginCredentials.isGuestSessionMode(507)) {
          if (MatchingFieldValidator.field_n == 96) {
            if (this.field_f.field_f > 0) {
              if (3 != this.field_f.field_f) {
                this.field_f.selectItemByKeyboard((byte) 111, this.field_f.field_f - 1);
              }
            } else {
              this.field_f.selectItemByKeyboard((byte) 111, 2);
            }
          }
          if (97 == MatchingFieldValidator.field_n) {
            if (2 > this.field_f.field_f) {
              this.field_f.selectItemByKeyboard((byte) 111, 1 + this.field_f.field_f);
            } else {
              if (2 == this.field_f.field_f) {
                this.field_f.selectItemByKeyboard((byte) 111, 0);
              }
            }
          }
          if (MatchingFieldValidator.field_n == 99) {
            if (this.field_f.field_f >= 0 &&
              this.field_f.field_f <= 2) {
              this.field_f.selectItemByKeyboard((byte) 111, 3);
            } else {
              this.field_f.selectItemByKeyboard((byte) 111, NameValidationAndGameOverResources.field_c);
            }
          }
          if (MatchingFieldValidator.field_n == 98) {
            if (this.field_f.field_f == 3) {
              this.field_f.selectItemByKeyboard((byte) 111, NameValidationAndGameOverResources.field_c);
            } else {
              this.field_f.selectItemByKeyboard((byte) 111, 3);
            }
          }
          this.field_f.recordSelectionKey((byte) 108);
          return;
        }
        if (param0 != -257) {
          MenuScreen.drawRedCursorMarker(49, -110, -117);
        }
        if (9 == this.field_d) {
          this.field_f.handleHorizontalSelectionKey(0, false);
        } else {
          this.field_f.handleVerticalSelectionKey(true);
        }
    }

    private final int getMenuItemRightEdge(int param0, byte param1) {
        int var3 = 0;
        String var4 = null;
        int var5 = 0;
        int discarded$0 = 0;
        if (2 == this.field_d &&
          !UsernameLoginCredentials.isGuestSessionMode(507)) {
          return 180 + this.getMenuItemLeftEdge(param0, param1 ^ -54);
        }
        if (!IntrusiveNode.field_f[this.field_d]) {
          var3 = NetworkGameClient.field_s[this.field_d][param0];
          var4 = AlphaWidgetContainer.field_I[var3];
          if (var4 == null) {
            return EmailLoginCredentials.field_a[this.field_d];
          }
          var5 = BufferedSocket.field_b.stringWidth(var4) + 20;
          return LoginPanel.field_P[this.field_d] + (EmailLoginCredentials.field_a[this.field_d] + var5) >> 1;
        }
        if (param1 != 55) {
          discarded$0 = this.getMenuItemHeight((byte) -96, -95);
        }
        return LoginPanel.field_P[this.field_d];
    }

    public static void clearStaticReferences(byte param0) {
        field_c = (long[][]) null;
        if (param0 != 101) {
          field_c = (long[][]) null;
        }
        field_g = null;
    }

    private final void drawMenuItem(boolean param0, boolean param1, int param2) {
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_24_0 = 0;
        int var4;
        int var5;
        int var6;
        String var7;
        int var8;
        int var9;
        int var10;
        int var11;
        BinaryBitmapFont var12;
        int var13;
        int var14;
        int var15;
        int var16;
        var4 = this.getMenuItemTopEdge(123, param2);
        var5 = this.getMenuItemLeftEdge(param2, -3);
        var6 = NetworkGameClient.field_s[this.field_d][param2];
        var7 = AlphaWidgetContainer.field_I[var6];
        if (param0) {
          return;
        }
        if (var7 == null) {
          var7 = "ERROR: missing text";
        }
        stackIn_7_0 = (!param1) ? 1134591 : 16777215;
        var8 = stackIn_7_0;
        stackIn_10_0 = (!param1) ? 8421504 : 1134591;
        var9 = stackIn_10_0;
        var10 = -var5 + this.getMenuItemRightEdge(param2, (byte) 55);
        var11 = this.getMenuItemHeight((byte) -125, param2);
        if (8 <= var6 &&
          var6 <= 10 &&
          NameValidationAndGameOverResources.field_c == param2) {
          var8 = 16776960;
        }
        if (!IntrusiveNode.field_f[this.field_d]) {
          DisplayMode.drawNineSliceFrame(var10, var11, var5, AchievementQueueAndMenuFrameResources.field_b, var4, 2);
        }
        var12 = BufferedSocket.field_b;
        var13 = -AchievementQueueAndMenuFrameResources.field_b[0].field_r + var11 + (-AchievementQueueAndMenuFrameResources.field_b[6].field_r + (-var12.field_F - var12.field_s));
        if (12 != var6 &&
          var6 != 13) {
          var12.drawCentred(var7, var5 + (var10 >> 1), (var13 >> 1) + (var12.field_F + (var4 + AchievementQueueAndMenuFrameResources.field_b[0].field_r)), var8, var9);
          return;
        }
        var14 = 9 + (LoginCredentialType.field_a + 64);
        var15 = var5 + (-var14 + var10 >> 1);
        var12.drawString(var7, var15, (var13 >> 1) + var4 - (-var12.field_F - AchievementQueueAndMenuFrameResources.field_b[0].field_r), var8, var9);
        var15 = var15 + (LoginCredentialType.field_a + 8);
        if (12 == var6) {
          stackIn_24_0 = DialogLayoutAndTextState.field_a;
        } else {
          stackIn_24_0 = MenuPainterAndWeaponResources.field_l;
        }
        var16 = stackIn_24_0;
        SoftwareRasterizer.fillRectangle(var15 + 1, var4 + (var11 >> 1), 65, 4, var9);
        SoftwareRasterizer.fillRectangle(var15 + (var16 >> 2), 2 + ((var11 - 20 >> 1) + var4), 3, 20, var9);
        SoftwareRasterizer.fillRectangle(var15, -1 + var4 + (var11 >> 1), 65, 4, var8);
        SoftwareRasterizer.fillRectangle(var15 + (var16 >> 2) - 1, 1 + (-20 + var11 >> 1) + var4, 3, 20, var8);
        return;
    }

    final static void drawRedCursorMarker(int param0, int param1, int param2) {
        if (param2 < 20) {
          field_c = (long[][]) null;
        }
        SoftwareRasterizer.drawCircleOutline(param0, param1, 8, 16711680);
        SoftwareRasterizer.drawHorizontalLine(param0 - 8, param1, 4, 16711680);
        SoftwareRasterizer.drawHorizontalLine(param0 + 8 - 4, param1, 4, 16711680);
        SoftwareRasterizer.drawVerticalLine(param0, -8 + param1, 4, 16711680);
        SoftwareRasterizer.drawVerticalLine(param0, -4 + param1 + 8, 4, 16711680);
    }

    final void processMenuInput(int param0) {
        int stackIn_23_0 = 0;
        int var2;
        int var3;
        var3 = SolKnight.field_L ? 1 : 0;
        if (ClientException.field_b > 240) {
          if (MusicPatchNode.field_F == 0 &&
            !GameAssetsAndFrameTimerState.field_d[83] &&
            !GameAssetsAndFrameTimerState.field_d[84]) {
            return;
          }
          ClientException.field_b = 240;
          return;
        }
        if (9 == this.field_d) {
          var2 = LabeledWidgetContainer.updateMembershipSlides(true, true);
          if (var2 == 3) {
            GameAssetsAndFrameTimerState.openSubscriptionPage(62, ContactListEntry.getActiveApplet(param0 ^ -89));
          }
          if (var2 == 1) {
            PacketBuffer.switchMenuScreen(false, 0, -128);
            this.field_f.field_f = 0;
          }
          if (2 == var2) {
            PacketBuffer.switchMenuScreen(true, 0, param0 ^ -128);
          }
        }
        while (DelegatingCanvas.pollKeyboardEvent((byte) -56)) {
          if (13 == MatchingFieldValidator.field_n &&
            5 != this.field_d) {
            if (this.field_d == 1) {
              PacketBuffer.switchMenuScreen(false, -1, param0 ^ -127);
              stackIn_23_0 = (ComboAndFullscreenStatusState.field_l > 0) ? 0 : 9;
              MenuAndAccountFlowState.field_c = stackIn_23_0;
              continue;
            }
            if (8 == this.field_d) {
              continue;
            }
            PacketBuffer.switchMenuScreen(false, MenuAndAccountFlowState.field_c, -127);
            continue;
          }
          this.updateMenuKeyboardSelection(-257);
          if (this.field_f.field_f == -1) {
            continue;
          }
          this.handleMenuItemInput(false, 2647, this.field_f.field_f);
        }
        this.field_f.updatePointerSelection(param0 - 125, this.findMenuItemAt(PacketBuffer.field_j, (byte) 111, BufferedSocket.field_m), this.findMenuItemAt(SpriteState.field_o, (byte) 111, StandardContentDialog.field_gb));
        if (-1 != this.field_f.field_f) {
          this.handleMenuItemInput(true, 2647, this.field_f.field_f);
        }
        if (param0 != MusicPatchNode.field_F) {
          this.field_b = StandardContentDialog.field_gb;
          this.field_a = SpriteState.field_o;
        }
    }

    private final int getMenuItemTopEdge(int param0, int param1) {
        if (2 == this.field_d &&
          !UsernameLoginCredentials.isGuestSessionMode(507)) {
          if (3 > param1) {
            return AccountAndGameInputState.field_i[this.field_d];
          }
          return AccountAndGameInputState.field_i[this.field_d] + SingleChildWidgetContainer.field_F[this.field_d];
        }
        int var3 = 121 % ((45 - param0) / 60);
        return AccountAndGameInputState.field_i[this.field_d] + SingleChildWidgetContainer.field_F[this.field_d] * param1;
    }

    private final boolean isMenuItemSelectable(byte param0, int param1) {
        if (param0 != -4) {
          this.field_b = -115;
          return true;
        }
        return true;
    }

    private final int getMenuItemLeftEdge(int param0, int param1) {
        int var3 = 0;
        String var4 = null;
        int var5 = 0;
        if (param1 == ~this.field_d &&
          !UsernameLoginCredentials.isGuestSessionMode(param1 + 510)) {
          if (param0 < 3) {
            return 200 * param0 + EmailLoginCredentials.field_a[this.field_d];
          }
          return 200 + EmailLoginCredentials.field_a[this.field_d];
        }
        if (!IntrusiveNode.field_f[this.field_d]) {
          var3 = NetworkGameClient.field_s[this.field_d][param0];
          var4 = AlphaWidgetContainer.field_I[var3];
          if (var4 == null) {
            return EmailLoginCredentials.field_a[this.field_d];
          }
          var5 = 20 + BufferedSocket.field_b.stringWidth(var4);
          return EmailLoginCredentials.field_a[this.field_d] + (LoginPanel.field_P[this.field_d] - var5) >> 1;
        }
        return EmailLoginCredentials.field_a[this.field_d];
    }

    final void initializeMenuLayout(boolean param0, int param1) {
        int stackIn_5_0;
        int stackIn_5_1;
        BinaryBitmapFont stackIn_5_2;
        int stackIn_5_3;
        boolean stackIn_6_4 = false;
        boolean stackIn_8_5;
        boolean stackIn_9_6 = false;
        int stackIn_11_0 = 0;
        BinaryBitmapFont stackIn_11_1 = null;
        boolean stackIn_12_2 = false;
        boolean stackIn_15_3 = false;
        int stackIn_17_0 = 0;
        BinaryBitmapFont stackIn_17_1 = null;
        boolean stackIn_18_2 = false;
        int stackIn_20_3;
        boolean stackIn_20_4;
        boolean stackIn_21_5;
        int var3;
        int var4;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        if (param1 != 3367) {
          return;
        }
        if (this.field_d == 8) {
          var3 = 4 + BufferedSocket.field_b.field_s + BufferedSocket.field_b.field_m;
          var4 = var3 * BufferedSocket.field_b.lineCount(QuickChatPhraseDefinition.field_r, 600);
          stackIn_5_0 = var4;
          stackIn_5_1 = var3;
          stackIn_5_2 = BufferedSocket.field_b;
          stackIn_5_3 = 71;
          stackIn_6_4 = (ResultsAndAccountStatusState.field_e == 0) ? false : true;
          stackIn_8_5 = false;
          stackIn_9_6 = (SecondaryNodeDequeIterator.field_d == 0) ? false : true;
          var4Lifetime1 = stackIn_5_0 + stackIn_5_1 * ((BinaryBitmapFont) (Object) stackIn_5_2).lineCount(SaveResultsPromptAndUiResources.getSaveResultsLoginPromptWithIntGuard(stackIn_5_3, stackIn_6_4, stackIn_8_5, stackIn_9_6), 600);
          AccountAndGameInputState.field_i[this.field_d] = var4Lifetime1 + 2;
          var4Lifetime1 = var4Lifetime1 + (var3 + 41);
          stackIn_11_0 = var4Lifetime1;
          stackIn_11_1 = BufferedSocket.field_b;
          stackIn_12_2 = (SecondaryNodeDequeIterator.field_d == 0) ? false : true;
          stackIn_15_3 = (ResultsAndAccountStatusState.field_e == 0) ? false : true;
          var4Lifetime2 = stackIn_11_0 + ((BinaryBitmapFont) (Object) stackIn_11_1).lineCount(GameKeyHandler.getDiscardProgressPromptPrefix(stackIn_12_2, stackIn_15_3, false, (byte) 8), 600) * var3;
          SingleChildWidgetContainer.field_F[this.field_d] = var4Lifetime2 + 2 - AccountAndGameInputState.field_i[this.field_d];
          var4Lifetime2 += 41;
          stackIn_17_0 = var4Lifetime2;
          stackIn_17_1 = BufferedSocket.field_b;
          stackIn_18_2 = (ResultsAndAccountStatusState.field_e == 0) ? false : true;
          stackIn_20_3 = param1 - 3451;
          stackIn_20_4 = false;
          stackIn_21_5 = (SecondaryNodeDequeIterator.field_d == 0) ? false : true;
          var4Lifetime3 = stackIn_17_0 + ((BinaryBitmapFont) (Object) stackIn_17_1).lineCount(SecondaryNodeDequeIterator.getDiscardProgressPromptSuffix(stackIn_18_2, stackIn_20_3, stackIn_20_4, stackIn_21_5), 600) * var3;
          DialogNoticeAndContinueResources.field_b = 480 - var4Lifetime3 >> 1;
          AccountAndGameInputState.field_i[this.field_d] = AccountAndGameInputState.field_i[this.field_d] + DialogNoticeAndContinueResources.field_b;
        }
        if (this.field_d == 9) {
          AccountNameAvailabilityValidator.initializeAccountChoiceSelection(0, true);
        }
        var3Lifetime1 = 0;
        if (9 == this.field_d) {
          var3Lifetime1 = -1;
        }
        if (this.field_d == 0 &&
          this.field_f.field_f != -1) {
          var3Lifetime1 = this.field_f.field_f;
        }
        if (this.field_d == 1 &&
          -1 != this.field_f.field_f &&
          -1 != MenuSelectionAndLevelParameters.currentScreenIndex) {
          var3Lifetime1 = this.field_f.field_f;
        }
        this.field_f.resetSelectionMode(param0, var3Lifetime1, this.findMenuItemAt(PacketBuffer.field_j, (byte) 111, BufferedSocket.field_m), 127);
        this.field_e = -1;
    }

    final void drawMenuScreen(int param0) {
        boolean stackIn_37_1 = false;
        int stackIn_59_0 = 0;
        BinaryBitmapFont stackIn_59_1 = null;
        int stackIn_59_2 = 0;
        boolean stackIn_60_3 = false;
        boolean stackIn_62_4;
        boolean stackIn_63_5 = false;
        int stackIn_65_0 = 0;
        int stackIn_65_1 = 0;
        BinaryBitmapFont stackIn_65_2 = null;
        boolean stackIn_66_3 = false;
        boolean stackIn_69_4 = false;
        int stackIn_71_0 = 0;
        BinaryBitmapFont stackIn_71_1 = null;
        boolean stackIn_72_2 = false;
        int stackIn_74_3;
        boolean stackIn_74_4;
        boolean stackIn_75_5;
        boolean stackIn_86_1 = false;
        boolean stackIn_87_2 = false;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        String var12_ref_String;
        int var13;
        String var13_ref_String;
        int var14;
        String var14_ref_String;
        int var15;
        int var16;
        int var2Lifetime1;
        int var2Lifetime2;
        int var3Lifetime1;
        int var3Lifetime2;
        int var6Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var9Lifetime1Lifetime1;
        int var10Lifetime1Lifetime1;
        int var11Lifetime1Lifetime1;
        int var9Lifetime1Lifetime2;
        var16 = SolKnight.field_L ? 1 : 0;
        if (9 == this.field_d) {
          AccountMenuPainter.drawMembershipBenefitsScreen(true);
          return;
        }
        if (this.field_d == 0 ||
          this.field_d == 1) {
          AccountAndGameInputState.drawPlanetAndPlayfieldBackground(false, param0 ^ 577);
          ClientClockAndMusicLoadingText.updateRegisteredDialogBounds(-75, -128, PacketBuffer.field_j);
        }
        if (!FrameHistoryAndPlayfieldResources.field_e &&
          PacketBuffer.field_j != -1) {
          MenuScreen.drawRedCursorMarker(PacketBuffer.field_j, BufferedSocket.field_m, param0 ^ 520);
        }
        if (400 <= ClientException.field_b) {
          var2 = (-ClientException.field_b + 500) * 96 / 100;
          SoftwareRasterizer.fillCircleAlpha(320, 240, var2, 16711680, 128);
          SoftwareRasterizer.fillCircleAlpha(320, 240, var2 * 62 / 64, 16776960, 128);
          SoftwareRasterizer.fillCircleAlpha(320, 240, 60 * var2 / 64, 16776960, 128);
          SoftwareRasterizer.fillCircleAlpha(320, 240, var2 * 58 / 64, 16777215, 128);
          SoftwareRasterizer.fillCircleAlpha(320, 240, var2 * 57 / 64, 16777215, 128);
          SoftwareRasterizer.fillCircleAlpha(320, 240, 56 * var2 / 64, 16777215, 128);
          SoftwareRasterizer.fillCircleAlpha(320, 240, 55 * var2 / 64, 16777215, 128);
          SoftwareRasterizer.fillCircleAlpha(320, 240, var2 * 54 / 64, 16777215, 128);
        } else {
          if (ClientException.field_b >= 350) {
            var2 = 96;
            var3 = -(440 * (ClientException.field_b - 350) / 50) + 440;
            SoftwareRasterizer.fillCircleAlpha(320, 240, var2, 16711680, 128);
            SoftwareRasterizer.fillCircleAlpha(320, 240, 62 * var2 / 64, 16776960, 128);
            SoftwareRasterizer.fillCircleAlpha(320, 240, 60 * var2 / 64, 16776960, 128);
            SoftwareRasterizer.fillCircleAlpha(320, 240, 58 * var2 / 64, 16777215, 128);
            SoftwareRasterizer.fillCircleAlpha(320, 240, 57 * var2 / 64, 16777215, 128);
            SoftwareRasterizer.fillCircleAlpha(320, 240, var2 * 56 / 64, 16777215, 128);
            SoftwareRasterizer.fillCircleAlpha(320, 240, 55 * var2 / 64, 16777215, 128);
            SoftwareRasterizer.fillCircleAlpha(320, 240, 54 * var2 / 64, 16777215, 128);
            Bzip2State.field_n.drawScaled(320 - Bzip2State.field_n.field_q * 200 / Bzip2State.field_n.field_r, -440 + var3, Bzip2State.field_n.field_q * 400 / Bzip2State.field_n.field_r, 400);
          } else {
            if (ClientException.field_b >= 250) {
              Bzip2State.field_n.drawScaled(320 - 250 * Bzip2State.field_n.field_q / Bzip2State.field_n.field_r, -10, 500 * Bzip2State.field_n.field_q / Bzip2State.field_n.field_r, 500);
              Bzip2State.field_p.draw(320 - Bzip2State.field_p.field_q / 2, 3 * (480 - Bzip2State.field_p.field_r) / 5);
              if (330 <= ClientException.field_b) {
                SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16777215, -3944 + 12 * ClientException.field_b);
              }
            }
          }
        }
        if (ClientException.field_b >= 250) {
          return;
        }
        IntrusiveNodeHashTable.field_f[this.field_d].draw(10, 11);
        var2Lifetime1 = 224;
        var3Lifetime1 = 416;
        var4 = AccountAndGameInputState.field_i[this.field_d];
        var5 = SingleChildWidgetContainer.field_F[this.field_d] * this.field_f.field_g + var4;
        if (this.field_d == 5) {
          var2Lifetime1 = 100;
          var4 = 40;
          var3Lifetime1 = -var2Lifetime1 + 640;
        }
        var6 = -var2Lifetime1 + var3Lifetime1 >> 1;
        var7 = -var4 + var5;
        if (IntrusiveNode.field_f[this.field_d]) {
          var3Lifetime2 = LoginPanel.field_P[this.field_d];
          var2Lifetime2 = EmailLoginCredentials.field_a[this.field_d];
          var6Lifetime1 = -var2Lifetime2 + var3Lifetime2 >> 1;
          DisplayMode.drawNineSliceFrame((var6Lifetime1 << 1) + 40, var7 + 50, -20 + var2Lifetime2, PlayfieldAndMenuResources.field_d, var4 - 20, 2);
        }
        if (this.field_d == 0) {
          SocketConnector.field_g.drawCentred(RegistrationTextAndFrameState.field_h[ClientProtocolPhaseAndLevelState.field_b], 480, 95, 16776960, 1);
          var8 = 28;
          var9 = 110;
          var10 = 316;
          var11 = PlayfieldAndMenuResources.field_b.field_q * var10 / PlayfieldAndMenuResources.field_b.field_r;
          PlayfieldAndMenuResources.field_b.drawScaled(var8, var9, var11, var10);
          PlayfieldAndMenuResources.field_b.drawScaled(-var11 + (640 - var8), var9, var11, var10);
        }
        regionExit1: {
          if (2 == this.field_d) {
            this.drawHighscoreTable(-56);
          } else {
            if (4 != this.field_d) {
              if (this.field_d != 3 &&
                7 != this.field_d) {
                if (8 != this.field_d) {
                  if (this.field_d == 9) {
                    BufferedSocket.field_b.drawParagraph(NameSuggestionsPanel.field_E, 30, 80, 580, 300, 0, -1, 0, 0, 0);
                  } else {
                    if (this.field_d != 5) {
                      if ((6 == this.field_d)) {
                        var8 = 220;
                        var9Lifetime1 = 118;
                        var10Lifetime1 = var9Lifetime1 - 10 >> 1;
                        var11Lifetime1 = -37 + (-var8 + 480) + var10Lifetime1 >> 1;
                        WhirlpoolHasher.drawInsetResultsPanelFrame(var9Lifetime1, true, 1, 230, 638, var8, var11Lifetime1);
                        BufferedSocket.field_b.drawCentred(Integer.toString(100 * ImageProducerRasterBuffer.field_m), 112, -103 + (var11Lifetime1 + 155), 16777215, -1);
                        SocketConnector.field_g.drawParagraph(ValidatedTextField.field_X, 112, 57 + var11Lifetime1, 0, 0, 16777215, -1, 1, 0, SocketConnector.field_g.field_F + SocketConnector.field_g.field_s);
                        if (ComboAndFullscreenStatusState.field_l > 0) {
                          var15 = 5000;
                          var13_ref_String = AchievementQueueAndMenuFrameResources.field_d;
                          var12_ref_String = ReconnectAndVictoryState.field_e;
                          var14_ref_String = LoginPanel.substituteIndexedPlaceholders(InheritableWidgetStyle.field_I, new String[]{Integer.toString(ResultsAndAccountStatusState.field_e)}, -63);
                        } else {
                          var12_ref_String = LoginPanel.substituteIndexedPlaceholders(LevelResultsAndNameSuggestionResources.field_e, new String[]{Integer.toString(ClientProtocolPhaseAndLevelState.field_b + 1)}, -63);
                          var15 = ImageProducerRasterBuffer.field_m * 100 + ResultsAndAccountStatusState.field_e;
                          var13_ref_String = FinalScoreAndPlayfieldState.field_j;
                          var14_ref_String = SaveResultsPromptAndUiResources.field_d;
                        }
                        BufferedSocket.field_b.drawParagraph(var12_ref_String, 222, -103 + (71 + var11Lifetime1), 194, 82, 16776960, 16777215, 1, 1, BufferedSocket.field_b.field_s + BufferedSocket.field_b.field_F);
                        BufferedSocket.field_b.drawCentred(Integer.toString(var15), 528, var11Lifetime1 + 155 - 103, 16777215, -1);
                        SocketConnector.field_g.drawParagraph(var13_ref_String, 528, -103 + (160 + var11Lifetime1), 0, 0, 16777215, -1, 1, 0, SocketConnector.field_g.field_F + SocketConnector.field_g.field_s);
                        BufferedSocket.field_b.drawCentred(var14_ref_String, 320, var11Lifetime1 + 229 - 103, 16776960, -1);
                        PlayfieldAndMenuResources.field_b.drawScaled(45, var11Lifetime1 + 200 - 103, 100 * PlayfieldAndMenuResources.field_b.field_q / PlayfieldAndMenuResources.field_b.field_r, 100);
                        PlayfieldAndMenuResources.field_b.drawScaled(-(100 * PlayfieldAndMenuResources.field_b.field_q / PlayfieldAndMenuResources.field_b.field_r) + 595, -103 + (var11Lifetime1 + 200), PlayfieldAndMenuResources.field_b.field_q * 100 / PlayfieldAndMenuResources.field_b.field_r, 100);
                        BufferedSocket.field_b.drawCentred(HighscoreMenuResources.field_a, 320, 277 - (-var11Lifetime1 + 103), 16727871, -1);
                        AccountAndGameInputState.field_i[this.field_d] = var8 + var11Lifetime1;
                      }
                    } else {
                      var8 = ClientProtocolPhaseAndLevelState.field_b;
                      if (MenuSelectionAndLevelParameters.currentScreenIndex == this.field_d &&
                        this.field_d != MenuPainterAndFontLoadingState.field_f) {
                        var8--;
                      }
                      var9Lifetime1Lifetime2 = BufferedSocket.field_b.lineCount(AccountRegistrationPanel.field_N[var8], 564);
                      var10Lifetime1Lifetime1 = 220 + var9Lifetime1Lifetime2 * 28;
                      var11Lifetime1Lifetime1 = 118;
                      var12 = -10 + var11Lifetime1Lifetime1 >> 1;
                      var13 = -37 + (480 + (-var10Lifetime1Lifetime1 + var12)) >> 1;
                      WhirlpoolHasher.drawInsetResultsPanelFrame(var11Lifetime1Lifetime1, true, 1, 230, 638, var10Lifetime1Lifetime1, var13);
                      BufferedSocket.field_b.drawParagraph(LoginPanel.substituteIndexedPlaceholders(LevelResultsAndNameSuggestionResources.field_e, new String[]{Integer.toString(1 + var8)}, -63), 222, -32 + var13, 194, 82, 16776960, 16777215, 1, 1, BufferedSocket.field_b.field_F + BufferedSocket.field_b.field_s);
                      BufferedSocket.field_b.drawCentred(Integer.toString(ImageProducerRasterBuffer.field_m * 100), 112, var13 + 52, 16777215, -1);
                      SocketConnector.field_g.drawParagraph(ValidatedTextField.field_X, 112, var13 + 57, 0, 0, 16777215, -1, 1, 0, SocketConnector.field_g.field_s + SocketConnector.field_g.field_F);
                      BufferedSocket.field_b.drawCentred(Integer.toString(ImageProducerRasterBuffer.field_m * 100 + ResultsAndAccountStatusState.field_e), 528, 52 + var13, 16777215, -1);
                      SocketConnector.field_g.drawParagraph(EmailFormatValidator.field_m, 528, -103 + (160 + var13), 0, 0, 16777215, -1, 1, 0, SocketConnector.field_g.field_s + SocketConnector.field_g.field_F);
                      BufferedSocket.field_b.drawCentred(WeaponAndMusicMenuLabels.field_b, 320, 229 + var13 - 103, 16776960, -1);
                      var14 = var8 + 1 << 3;
                      if (var8 == 0) {
                        var14 = 16;
                      }
                      if (var8 == 1) {
                        var14 = 8;
                      }
                      MenuPainterAndWeaponResources.field_e[var14 + MusicPatchNode.field_y].draw(83, 248 + var13 - 103);
                      MenuPainterAndWeaponResources.field_e[MusicPatchNode.field_y + var14].draw(526, var13 + 145);
                      BufferedSocket.field_b.drawCentred(MidiPcmStream.field_y[var8], 320, -103 + (var13 + 277), 16727871, -1);
                      BufferedSocket.field_b.drawParagraph(AccountRegistrationPanel.field_N[var8], 38, var13 + 193, 564, 480, 16777215, -1, 1, 0, 28);
                      AccountAndGameInputState.field_i[this.field_d] = var13 + var10Lifetime1Lifetime1;
                    }
                  }
                } else {
                  var8 = DialogNoticeAndContinueResources.field_b;
                  var9Lifetime1Lifetime1 = 4 + (BufferedSocket.field_b.field_m + BufferedSocket.field_b.field_s);
                  var8 = var8 + var9Lifetime1Lifetime1 * BufferedSocket.field_b.drawParagraph(QuickChatPhraseDefinition.field_r, 20, var8, 600, 1000, 16777215, -1, 1, 0, var9Lifetime1Lifetime1);
                  stackIn_59_0 = var8;
                  stackIn_59_1 = BufferedSocket.field_b;
                  stackIn_59_2 = 71;
                  stackIn_60_3 = (ResultsAndAccountStatusState.field_e != 0);
                  stackIn_62_4 = false;
                  stackIn_63_5 = (SecondaryNodeDequeIterator.field_d != 0);
                  var8 = stackIn_59_0 + ((BinaryBitmapFont) (Object) stackIn_59_1).drawParagraph(SaveResultsPromptAndUiResources.getSaveResultsLoginPromptWithIntGuard(stackIn_59_2, stackIn_60_3, stackIn_62_4, stackIn_63_5), 20, var8, 600, 1000, 16777215, -1, 1, 0, var9Lifetime1Lifetime1) * var9Lifetime1Lifetime1;
                  var8 = var8 + (41 + var9Lifetime1Lifetime1);
                  stackIn_65_0 = var8;
                  stackIn_65_1 = var9Lifetime1Lifetime1;
                  stackIn_65_2 = BufferedSocket.field_b;
                  stackIn_66_3 = (SecondaryNodeDequeIterator.field_d != 0);
                  stackIn_69_4 = (ResultsAndAccountStatusState.field_e != 0);
                  var8 = stackIn_65_0 + stackIn_65_1 * ((BinaryBitmapFont) (Object) stackIn_65_2).drawParagraph(GameKeyHandler.getDiscardProgressPromptPrefix(stackIn_66_3, stackIn_69_4, false, (byte) 8), 20, var8, 600, 1000, 16777215, -1, 1, 0, var9Lifetime1Lifetime1);
                  var8 += 41;
                  stackIn_71_0 = var8;
                  stackIn_71_1 = BufferedSocket.field_b;
                  stackIn_72_2 = (0 != ResultsAndAccountStatusState.field_e);
                  stackIn_74_3 = -116;
                  stackIn_74_4 = false;
                  stackIn_75_5 = (SecondaryNodeDequeIterator.field_d != 0);
                  var8 = stackIn_71_0 + ((BinaryBitmapFont) (Object) stackIn_71_1).drawParagraph(SecondaryNodeDequeIterator.getDiscardProgressPromptSuffix(stackIn_72_2, stackIn_74_3, stackIn_74_4, stackIn_75_5), 20, var8, 600, 1000, 16777215, -1, 1, 0, var9Lifetime1Lifetime1) * var9Lifetime1Lifetime1;
                }
                break regionExit1;
              }
              WhirlpoolHasher.drawInsetResultsPanelFrame(118, true, 1, 398, 638, 277, 129);
              stackIn_37_1 = (7 == this.field_d);
              this.drawAchievementGrid(stackIn_37_1, param0 - 590);
            } else {
              this.drawGameInstructions((byte) 101);
            }
          }
        }
        if (param0 != 582) {
          return;
        }
        for (var8 = 0; var8 < this.field_f.field_g; var8++) {
          if (this.isMenuItemSelectable((byte) -4, var8)) {
            stackIn_86_1 = false;
            stackIn_87_2 = (var8 == this.field_f.field_f);
            this.drawMenuItem(stackIn_86_1, stackIn_87_2, var8);
          }
        }
        return;
    }

    private final void drawGameInstructions(byte param0) {
        int var2 = SocketConnector.field_g.field_F + SocketConnector.field_g.field_s;
        int var3 = SocketConnector.field_g.lineCount(StripedProgressWidget.field_E, 600);
        int var4 = (4 + var3) * var2 + 60;
        int var5 = -var4 + 574 >> 1;
        AccountAndGameInputState.field_i[this.field_d] = -30 + var5 + var4;
        DisplayMode.drawNineSliceFrame(638, var4, 1, PlayfieldAndMenuResources.field_d, var5 - 30, 2);
        if (param0 <= 39) {
          field_c = (long[][]) null;
        }
        var5 = var5 + SocketConnector.field_g.drawParagraph(StripedProgressWidget.field_E, 20, var5, 600, 640, 16777215, -1, 1, 0, var2) * var2;
        var5 = var5 + (var2 << 1);
        SocketConnector.field_g.drawCentred(IterableNodeHashTable.field_i, 320, var5, 16776960, -1);
        var5 = var5 + var2;
        SocketConnector.field_g.drawCentred(FrameHistoryAndPlayfieldResources.field_c, 320, var5, 16776960, -1);
        var5 = var5 + var2;
        SocketConnector.field_g.drawCentred(PlayfieldAndMenuResources.field_c, 320, var5, 16776960, -1);
    }

    private final void drawHighscoreTable(int param0) {
        int var9 = 0;
        String stackIn_29_0 = null;
        String var2;
        BinaryBitmapFont var3;
        LeaderboardTable var4_ref_sd;
        int var4;
        String[] var5;
        int var7;
        int var8;
        int var10;
        int var11;
        String var12;
        int var13;
        int[] var17;
        int var8Lifetime1;
        String var2Lifetime1;
        var13 = SolKnight.field_L ? 1 : 0;
        if (param0 > -22) {
          this.field_e = -45;
        }
        regionExit1: {
          var3 = SocketConnector.field_g;
          DisplayMode.drawNineSliceFrame(638, 313, 1, PlayfieldAndMenuResources.field_d, 86, 2);
          if (!UsernameLoginCredentials.isGuestSessionMode(507)) {
            if (ReconnectAndVictoryState.field_c == null) {
              ReconnectAndVictoryState.field_c = LoginIdentifier.findOrRequestHighscoreTable(15, 1, (byte) 123, 10, 3);
            }
            var4_ref_sd = ReconnectAndVictoryState.field_c;
            if (!var4_ref_sd.field_h) {
              var2 = AccountFeedbackAndFrameHistory.field_g;
            } else {
              if (null != var4_ref_sd.field_n) {
                var2 = FullscreenAndAccountMenuResources.field_k;
                var5 = var4_ref_sd.field_n[NameValidationAndGameOverResources.field_c];
                var17 = var4_ref_sd.field_i[NameValidationAndGameOverResources.field_c];
                var7 = HighscoreMenuResources.findSubmittedScoreRow(SectorCacheStore.field_b, NameValidationAndGameOverResources.field_c, var4_ref_sd, 0);
                var8 = var3.field_F + 127;
                for (var9 = 0; 10 > var9; var9++) {
                  if (var5[var9] != null) {
                    var10 = 16777215;
                    var11 = var17[var9];
                    var12 = var5[var9];
                    if (var7 == var9) {
                      var10 = 16776960;
                    }
                    var3.drawRightAligned(var9 + 1 + ". ", 73, var8, var10, -1);
                    var3.drawString(var12, 73, var8, var10, -1);
                    var3.drawRightAligned(LoginPanel.substituteIndexedPlaceholders("<%0>%", new String[]{Integer.toString(var11 % 101)}, -63), 380, var8, var10, -1);
                    var2 = "";
                    var3.drawRightAligned(Integer.toString(var11 / 101), 582, var8, var10, -1);
                  }
                  var8 += 21;
                }
                if (SectorCacheStore.field_b != null &&
                  var7 == -1) {
                  var3.drawString(ArchiveSourceManager.field_g, 73, var8, 16776960, -1);
                  var3.drawRightAligned(LoginPanel.substituteIndexedPlaceholders("<%0>%", new String[]{Integer.toString(SectorCacheStore.field_b.field_r[0] % 101)}, -63), 380, var8, 16776960, -1);
                  var3.drawRightAligned(Integer.toString(SectorCacheStore.field_b.field_r[0] / 101), 582, var8, 16776960, -1);
                }
                if ((var2.length() == 0)) {
                  var8Lifetime1 = 106 + var3.field_F;
                  var3.drawRightAligned(ArchiveSourceManager.field_a, 380, var8Lifetime1, 1134591, -1);
                  var3.drawRightAligned(MidiPcmStream.field_K, 582, var8Lifetime1, 1134591, -1);
                }
                break regionExit1;
              }
              var2 = ResultsAndAccountStatusState.field_a;
            }
          } else {
            var2 = FullscreenAndAccountMenuResources.field_k;
          }
        }
        var4 = 105 + (106 + var3.field_F);
        var3.drawCentred(var2, 327, var4, 1134591, -1);
        if (UsernameLoginCredentials.isGuestSessionMode(507)) {
          stackIn_29_0 = MidiPcmStream.field_n;
        } else {
          stackIn_29_0 = BufferedSocket.field_o;
        }
        var2Lifetime1 = stackIn_29_0;
        var3.drawCentred(var2Lifetime1, 320, 106 + var3.field_F + 252, 1134591, -1);
    }

    private final void drawAchievementGrid(boolean param0, int param1) {
        int incrementValue$0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_46_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        String[] var12;
        int var13;
        int var14;
        int var15;
        int var3Lifetime1;
        int var8Lifetime1;
        int var14Lifetime1;
        var15 = SolKnight.field_L ? 1 : 0;
        var3 = 144;
        if (param1 != -8) {
          this.field_d = -81;
        }
        var4 = 103;
        if (param0) {
          stackIn_5_0 = SecondaryNodeDequeIterator.field_d;
        } else {
          stackIn_5_0 = AccountAndGameInputState.field_f;
        }
        var5 = stackIn_5_0;
        var6 = 0;
        var7 = -1;
        for (var8 = 0; var8 < BufferedCacheFile.field_m.length; var8++) {
          regionExit1: {
            if ((var5 & 1 << var8) != 0) {
              IterableNodeHashTable.field_f[var8].drawQuarterSize(var3, var4);
            } else {
              if (param0) {
                break regionExit1;
              }
              if (ComboAndFullscreenStatusState.field_l <= 0) {
                if ((1 << var8 & 28032) != 0) {
                  NameSuggestionAndLockedAchievementResources.field_a.drawQuarterSize(var3, var4);
                } else {
                  ConnectionLostAndAchievementResources.field_b.drawQuarterSize(var3, var4);
                }
              } else {
                ConnectionLostAndAchievementResources.field_b.drawQuarterSize(var3, var4);
              }
            }
            if (var3 <= PacketBuffer.field_j &&
              PacketBuffer.field_j <= 32 + var3 &&
              var4 <= BufferedSocket.field_m &&
              BufferedSocket.field_m <= 32 + var4) {
              var7 = var8;
              SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var3, var4 - 2, 36, 36, 6, 1134591);
            }
            if (this.field_a >= var3 &&
              var3 + 32 >= this.field_a &&
              var4 <= this.field_b &&
              32 + var4 >= this.field_b) {
              if (this.field_e != var8) {
                this.field_e = var8;
              } else {
                this.field_e = -1;
              }
              this.field_a = -1;
            }
            if (var8 == this.field_e) {
              SoftwareRasterizer.drawRoundedRectangleOutline(var3 - 2, var4 - 2, 36, 36, 6, 16776960);
            }
            incrementValue$0 = var6;
            var6++;
            if (incrementValue$0 == 8) {
              var4 += 40;
              var3 = 144;
            }
            var3 += 40;
          }
        }
        if (this.field_e >= 0) {
          var7 = this.field_e;
        }
        if (var7 != -1) {
          var8Lifetime1 = BufferedSocket.field_b.field_s + BufferedSocket.field_b.field_m;
          BufferedSocket.field_b.drawCentred(BufferedCacheFile.field_m[var7], 320, 226, 16776960, -1);
          var9 = var8Lifetime1;
          var10 = 226 + BufferedSocket.field_b.field_F + BufferedSocket.field_b.field_s;
          stackIn_46_0 = ((var5 & 1 << var7) == 0) ? 0 : 1;
          var11 = stackIn_46_0;
          if (var11 == 0) {
            BufferedSocket.field_b.drawCentred(MouseWheelInput.field_b, 320, var10, 16727871, -1);
          } else {
            BufferedSocket.field_b.drawCentred(MenuAndCacheResources.field_f, 320, var10, 16777215, -1);
          }
          if (var11 == 0) {
            if (ComboAndFullscreenStatusState.field_l <= 0) {
              if ((1 << var7 & 28032) == 0) {
                ConnectionLostAndAchievementResources.field_b.draw(36, 226);
              } else {
                NameSuggestionAndLockedAchievementResources.field_a.draw(36, 226);
              }
            } else {
              ConnectionLostAndAchievementResources.field_b.draw(36, 226);
            }
          } else {
            IterableNodeHashTable.field_f[var7].draw(36, 226);
          }
          var10 = var10 + (BufferedSocket.field_b.field_F + BufferedSocket.field_b.field_s);
          var12 = new String[16];
          var13 = BufferedSocket.field_b.wrapText(AppletSessionAndPoolState.field_a[var7], new int[]{410}, var12);
          for (var14 = 0; var13 > var14; var14++) {
            BufferedSocket.field_b.drawString(var12[var14], 190, var10, 16777215, -1);
            var10 = var10 + var9;
          }
          var10 += 5;
          BufferedSocket.field_b.drawString(FullscreenAndScoreMenuState.field_d + 100 * MusicPatch.field_n[var7], 190, var10, 16777215, -1);
          var10 = var10 + var9;
          var3Lifetime1 = 190;
          BufferedSocket.field_b.drawString(BitCountAndViewportState.field_b, var3Lifetime1, var10, 16777215, -1);
          var3Lifetime1 = var3Lifetime1 + BufferedSocket.field_b.stringWidth(BitCountAndViewportState.field_b);
          for (var14Lifetime1 = 0; var14Lifetime1 < MusicPatch.field_n[var7]; var14Lifetime1++) {
            FrameHistoryAndPlayfieldResources.field_a.draw(var3Lifetime1, -BufferedSocket.field_b.field_m + var10);
            var3Lifetime1 = var3Lifetime1 + FrameHistoryAndPlayfieldResources.field_a.field_p / 3;
          }
        } else {
          if (UsernameLoginCredentials.isGuestSessionMode(param1 ^ -509)) {
            BufferedSocket.field_b.drawParagraph(GzipDecompressor.field_b, 25, -BufferedSocket.field_b.field_F + 241, 590, 1000, 16776960, -1, 1, 0, BufferedSocket.field_b.field_s + BufferedSocket.field_b.field_F);
            BufferedSocket.field_b.drawParagraph(MidiPcmStream.field_n, 25, 2 * BufferedSocket.field_b.field_F + 241, 590, 1000, 16776960, -1, 1, 0, BufferedSocket.field_b.field_s + BufferedSocket.field_b.field_F);
          } else {
            BufferedSocket.field_b.drawCentred(GzipDecompressor.field_b, 320, 296, 16776960, -1);
          }
        }
    }

    MenuScreen(int param0) {
        this.field_e = -1;
        this.field_a = -1;
        this.field_d = param0;
        this.field_f = new AccountServiceAndBytePoolSupport(NetworkGameClient.field_s[param0].length);
    }

    final static void showLoginForStoredIdentifier(int param0) {
        String var2 = (String) null;
        TextLineMetrics.replaceLoginPanel(-88, SocketConnector.field_d, (String) null);
        if (param0 > -98) {
          MenuScreen.drawRedCursorMarker(-121, 32, 65);
        }
    }

    static {
        int var1 = 0;
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        long var8 = 0L;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        field_c = new long[8][256];
        field_g = new long[11];
        int var0 = 0;
        while (var0 < 256) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = (var0 & 1) != 0 ? (long)(var1 & 255) : (long)(var1 >>> 8);
            var4 = var2 << 1;
            if (256L <= var4) {
                var4 = var4 ^ 285L;
            }
            var6 = var4 << 1;
            if (var6 >= 256L) {
                var6 = var6 ^ 285L;
            }
            var8 = var2 ^ var6;
            var10 = var6 << 1;
            if (var10 >= 256L) {
                var10 = var10 ^ 285L;
            }
            var12 = var10 ^ var2;
            field_c[0][var0] = MenuPainterAndWeaponResources.bitwiseOr(MenuPainterAndWeaponResources.bitwiseOr(var4 << 8, MenuPainterAndWeaponResources.bitwiseOr(var8 << 16, MenuPainterAndWeaponResources.bitwiseOr(MenuPainterAndWeaponResources.bitwiseOr(MenuPainterAndWeaponResources.bitwiseOr(var6 << 40, MenuPainterAndWeaponResources.bitwiseOr(var2 << 56, var2 << 48)), var2 << 32), var10 << 24))), var12);
            for (var14 = 1; 8 > var14; var14++) {
                field_c[var14][var0] = MenuPainterAndWeaponResources.bitwiseOr(field_c[var14 - 1][var0] << 56, field_c[-1 + var14][var0] >>> 8);
            }
            var0++;
        }
        field_g[0] = 0L;
        int var15 = 1;
        var0 = var15;
        while (var15 <= 10) {
            var1 = 8 * (-1 + var15);
            field_g[var15] = LabeledWidgetContainer.bitwiseXor(LabeledWidgetContainer.bitwiseXor(StrongCacheEntry.bitwiseAnd(field_c[6][6 + var1], 65280L), LabeledWidgetContainer.bitwiseXor(LabeledWidgetContainer.bitwiseXor(LabeledWidgetContainer.bitwiseXor(StrongCacheEntry.bitwiseAnd(1095216660480L, field_c[3][3 + var1]), LabeledWidgetContainer.bitwiseXor(LabeledWidgetContainer.bitwiseXor(StrongCacheEntry.bitwiseAnd(-72057594037927936L, field_c[0][var1]), StrongCacheEntry.bitwiseAnd(71776119061217280L, field_c[1][1 + var1])), StrongCacheEntry.bitwiseAnd(280375465082880L, field_c[2][var1 + 2]))), StrongCacheEntry.bitwiseAnd(field_c[4][4 + var1], 4278190080L)), StrongCacheEntry.bitwiseAnd(field_c[5][5 + var1], 16711680L))), StrongCacheEntry.bitwiseAnd(255L, field_c[7][var1 + 7]));
            var15++;
        }
    }
}
