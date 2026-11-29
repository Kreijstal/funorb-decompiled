/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuScreen {
    private int field_c;
    private int field_d;
    static String field_g;
    static String field_a;
    MenuSelectionInput field_j;
    static ViewportSizingController field_b;
    private int field_e;
    private int field_h;
    private int field_f;
    private int field_i;

    private final int getOptionTop(int param0, int param1) {
        int var4 = 0;
        int var3;
        int var5;
        var5 = Transmogrify.field_A ? 1 : 0;
        if (param1 != 206) {
          this.field_i = 39;
        }
        if (this.field_i == 2 &&
          !IntrusiveDeque.isInteractiveLoginEnabled((byte) 112)) {
          if (param0 >= 3) {
            return MenuPageLayouts.field_b[this.field_i] + MenuPageLayouts.field_a[this.field_i];
          }
          return MenuPageLayouts.field_a[this.field_i];
        }
        if (this.field_i == 3) {
          return MenuPageLayouts.field_a[this.field_i];
        }
        if (this.field_i != 1 &&
          this.field_i != 7) {
          return MenuPageLayouts.field_a[this.field_i] + param0 * MenuPageLayouts.field_b[this.field_i];
        }
        var3 = MenuPageLayouts.field_a[this.field_i];
        for (var4 = 0; var4 < param0; var4++) {
          if (this.isOptionVisible(var4, false)) {
            var3 = var3 + MenuPageLayouts.field_b[this.field_i];
          }
        }
        return var3;
    }

    private final void drawHelpPage(int param0, int param1) {
        int var7 = Transmogrify.field_A ? 1 : 0;
        String[] var8 = new String[16];
        String[] var3 = var8;
        int var4 = IntrusiveNode.field_d.wrapText(IntHashTable.field_b[FullscreenAndLogoSupport.field_a], ClientClockAndArchiveSupport.field_e, var3);
        int var5 = 0;
        int var6 = 156 + param0;
        while (var4 > var5) {
          IntrusiveNode.field_d.drawString(var8[var5], 54, var6, 119, -1);
          var5++;
          var6 += 22;
        }
        if (param1 >= -25) {
          this.drawOption(true, -9, -1, 116);
        }
        IntrusiveNode.field_d.drawRightAligned(ArchiveRequest.formatPageNumberAndCount((byte) 117, 1 + FullscreenAndLogoSupport.field_a), 548, param0 + 142, 0, -1);
        SpriteState.field_t.draw(166, param0);
    }

    private final boolean isOptionVisible(int param0, boolean param1) {
        if (param1) {
          return false;
        }
        if (3 == this.field_i) {
          if (param0 == 0 &&
            FullscreenAndLogoSupport.field_a == 0) {
            return false;
          }
          if (2 == param0 &&
            FullscreenAndLogoSupport.field_a == -1 + IntHashTable.field_b.length) {
            return false;
          }
          if (param0 == 3 &&
            -1 + IntHashTable.field_b.length != FullscreenAndLogoSupport.field_a) {
            return false;
          }
          if (param0 == 3) {
            if (GameScenarioRepository.field_d == 1) {
              return false;
            }
            if (GameScenarioRepository.field_d == 7) {
              return false;
            }
          }
        }
        if ((this.field_i == 1 ||
          this.field_i == 7) &&
          (MenuPageLayouts.field_h[this.field_i][param0] == 4 &&
          UsernameLoginCredentials.field_o <= 0)) {
          return false;
        }
        return true;
    }

    private final int getOptionLeft(int param0, byte param1) {
        if (this.field_i == 2 &&
          !IntrusiveDeque.isInteractiveLoginEnabled((byte) 80)) {
          if (param0 < 3) {
            return MenuPageLayouts.field_e[this.field_i] + param0 * 200;
          }
          return 200 + MenuPageLayouts.field_e[this.field_i];
        }
        if (this.field_i == 3) {
          if (param0 == 3) {
            return MenuPageLayouts.field_e[this.field_i] + 400;
          }
          return param0 * 200 + MenuPageLayouts.field_e[this.field_i];
        }
        if (param1 != 123) {
          return -90;
        }
        return MenuPageLayouts.field_e[this.field_i];
    }

    private final void drawAchievementPanel(boolean param0, int param1, int param2) {
        int incrementValue$0 = 0;
        int stackIn_3_0 = 0;
        int stackIn_46_0 = 0;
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
        int var4Lifetime1;
        int var5Lifetime1;
        int var9Lifetime1;
        int var14Lifetime1;
        var15 = Transmogrify.field_A ? 1 : 0;
        var4 = 283;
        var5 = 112;
        if (!param0) {
          stackIn_3_0 = ArchiveRequest.unlockedAchievementMask;
        } else {
          stackIn_3_0 = StrongCacheEntry.field_u;
        }
        var6 = stackIn_3_0;
        var7 = 0;
        var8 = -1;
        for (var9 = 0; IntrusiveDeque.field_a.length > var9; var9++) {
          regionExit1: {
            if (AccountRegistrationPanel.isStartupFeatureEnabled(false, 0) ||
              var9 != 15 ||
              (32768 & var6) != 0) {
              if ((1 << var9 & var6) != 0) {
                AccountNameValidationResult.field_h[var9].drawQuarterSizeAveraged(var4, param2 + var5);
              } else {
                if (param0) {
                  break regionExit1;
                }
                LoginPanel.field_z.drawQuarterSizeAveraged(var4, var5 + param2);
              }
              if (var4 <= PacketBuffer.field_j &&
                32 + var4 >= PacketBuffer.field_j &&
                param2 + var5 <= SecondaryLinkDeque.field_a &&
                SecondaryLinkDeque.field_a <= param2 + (var5 + 32)) {
                SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var4, -2 + var5, 36, 36, 6, 8421504);
                var8 = var9;
              }
              if (var4 <= this.field_d &&
                this.field_d <= 32 + var4 &&
                param2 + var5 <= this.field_h &&
                32 + (var5 + param2) >= this.field_h) {
                this.field_d = -1;
                if (var9 != this.field_e) {
                  this.field_e = var9;
                } else {
                  this.field_e = -1;
                }
              }
              if (this.field_e == var9) {
                SoftwareRasterizer.drawRoundedRectangleOutline(var4 - 2, var5 - 2, 36, 36, 6, 1579032);
              }
              incrementValue$0 = var7;
              var7++;
              if (incrementValue$0 != 7) {
                var4 += 40;
              } else {
                var4 = 283;
                var5 += 40;
              }
            }
          }
        }
        if (-1 < this.field_e) {
          var8 = this.field_e;
        }
        if (param1 != -2) {
          return;
        }
        if (var8 != -1) {
          var9Lifetime1 = IntrusiveNode.field_d.field_t + (IntrusiveNode.field_d.field_D + 2);
          IntrusiveNode.field_d.drawCentred(IntrusiveDeque.field_a[var8], 438, param2 + 206, 0, -1);
          stackIn_46_0 = ((var6 & 1 << var8) == 0) ? 0 : 1;
          var10 = stackIn_46_0;
          if (var10 != 0) {
            IntrusiveNode.field_d.drawCentred(WhirlpoolHasher.field_i, 438, 206 + (var9Lifetime1 + param2), 0, -1);
          } else {
            IntrusiveNode.field_d.drawCentred(LoginPanel.field_x, 438, var9Lifetime1 + 206 + param2, 16711680, -1);
          }
          if (var10 == 0) {
            LoginPanel.field_z.draw(263, 206 + var9Lifetime1 + param2);
          } else {
            AccountNameValidationResult.field_h[var8].draw(263, param2 + (206 + var9Lifetime1));
          }
          var11 = 4 + (IntrusiveNode.field_d.field_y * 2 + (206 + param2));
          var12 = new String[16];
          var13 = IntrusiveNode.field_d.wrapText(SoundCache.achievementDescriptions[var8], new int[]{219}, var12);
          var11 = var11 + ((-var13 + 4) * var9Lifetime1 >> 1);
          for (var14 = 0; var14 < var13; var14++) {
            IntrusiveNode.field_d.drawString(var12[var14], 394, var11, 0, -1);
            var11 = var11 + var9Lifetime1;
          }
          if (var13 < 3) {
            var11 = var11 + var9Lifetime1;
          }
          IntrusiveNode.field_d.drawString(BufferedSocket.field_f + EditableTextField.field_B[var8], 394, var11, 0, -1);
          var4Lifetime1 = 394;
          var11 = var11 + var9Lifetime1;
          IntrusiveNode.field_d.drawString(DisplayNameSelectionPanel.field_F, var4Lifetime1, var11, 0, -1);
          var4Lifetime1 = var4Lifetime1 + IntrusiveNode.field_d.stringWidth(DisplayNameSelectionPanel.field_F);
          for (var14Lifetime1 = 0; MidiNoteMask.field_k[var8] > var14Lifetime1; var14Lifetime1++) {
            DialogAndOverlayRendering.field_b.draw(var4Lifetime1, -IntrusiveNode.field_d.field_y + var11);
            var4Lifetime1 = var4Lifetime1 + DialogAndOverlayRendering.field_b.field_n / 3;
          }
        } else {
          var5Lifetime1 = param2 + 206 - IntrusiveNode.field_d.field_y;
          var9Lifetime1 = IntrusiveNode.field_d.field_t + IntrusiveNode.field_d.field_y;
          var5Lifetime1 = var5Lifetime1 + var9Lifetime1 * IntrusiveNode.field_d.drawParagraph(DequeWidgetContainer.field_v, 283, var5Lifetime1, 310, 1000, 0, -1, 1, 0, var9Lifetime1);
          var5Lifetime1 = var5Lifetime1 + var9Lifetime1;
          if (IntrusiveDeque.isInteractiveLoginEnabled((byte) 95)) {
            IntrusiveNode.field_d.drawParagraph(SocketArchiveNetworkClient.field_t, 283, var5Lifetime1, 310, 1000, 0, -1, 1, 0, var9Lifetime1);
          }
        }
    }

    final void resetSelection(boolean param0, int param1) {
        if (param1 != 256) {
          field_g = (String) null;
        }
        int var3 = 0;
        if (this.field_i == 0 &&
          this.field_j.field_d != -1) {
          var3 = this.field_j.field_d;
        }
        if (this.field_i == 1 && this.field_j.field_d != -1 &&
          CachedArchiveSource.field_q != -1) {
          var3 = this.field_j.field_d;
        }
        if (this.field_i == 3) {
          var3 = 2;
        }
        this.field_j.resetSelection(this.findOptionAt(PacketBuffer.field_j, param1 + 1192, SecondaryLinkDeque.field_a), var3, (byte) 61, param0);
        this.field_e = -1;
        this.field_f = 0;
    }

    private final void handleOptionInput(boolean param0, int param1, boolean param2) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_3_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        var10 = Transmogrify.field_A ? 1 : 0;
        stackIn_3_0 = (!MouseWheelInput.field_b) ? 0 : 1;
        var4 = stackIn_3_0;
        if (null != StartupLogoCompositor.field_c &&
          !StartupLogoCompositor.field_c.field_c) {
          var4 = 1;
        }
        var5 = MenuPageLayouts.field_h[this.field_i][param1];
        if (!param2) {
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        if (var5 == 0 &&
          OverlayTextAndClientControls.field_d) {
          if (!IntrusiveDeque.isInteractiveLoginEnabled((byte) 120)) {
            if (null == FullscreenNoticeType.field_c) {
              OverlayTextAndClientControls.field_d = false;
              decompiledFrameRemainder0 = false;
            }
            else {
              if (!FullscreenNoticeType.field_c.field_k) {
                OverlayTextAndClientControls.field_d = false;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (null == FullscreenNoticeType.field_c.field_l) {
                  OverlayTextAndClientControls.field_d = false;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (FullscreenNoticeType.field_c.field_l[1][0] != 0) {
                    OverlayTextAndClientControls.field_d = false;
                    decompiledFrameRemainder0 = false;
                  }
                }
              }
            }
          }
          if (decompiledFrameRemainder0) {
            var5 = 20;
          }
        }
        regionExit1: {
          regionExit2: {
            var9 = var5;
            if (0 != var9) {
              if (var9 != 20) {
                if (var9 != 1 &&
                  var9 != 21) {
                  if (var9 == 5) {
                    if (!this.field_j.isActivationRequested(-9112)) {
                      break regionExit2;
                    }
                    ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 127, FullscreenFocusCanvas.field_d[0]);
                    QuickChatAndAccountPrompts.field_d = 0;
                    break regionExit1;
                  }
                  if (16 == var9) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 89, FullscreenFocusCanvas.field_d[0]);
                      QuickChatAndAccountPrompts.field_d = 0;
                    }
                    break regionExit1;
                  }
                  if (var9 == 14) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 120, FullscreenFocusCanvas.field_d[0]);
                      QuickChatAndAccountPrompts.field_d = 4;
                    }
                    break regionExit1;
                  }
                  if (var9 == 3) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 110, FullscreenFocusCanvas.field_d[0]);
                      GameScenarioRepository.field_d = this.field_i;
                      QuickChatAndAccountPrompts.field_d = 3;
                      FullscreenAndLogoSupport.field_a = 0;
                    }
                    break regionExit1;
                  }
                  if (var9 == 6) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 125, FullscreenFocusCanvas.field_d[0]);
                      QuickChatAndAccountPrompts.field_d = GameScenarioRepository.field_d;
                    }
                    break regionExit1;
                  }
                  if (var9 == 2) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 91, FullscreenFocusCanvas.field_d[0]);
                      QuickChatAndAccountPrompts.field_d = 2;
                    }
                    break regionExit1;
                  }
                  if (12 == var9) {
                    var6 = MusicPatchNode.field_g;
                    var7 = 0;
                    if (this.field_j.isHomePressed(0)) {
                      SocketConnector.setSoundEffectVolume(0, 9956);
                    }
                    if (this.field_j.isEndPressed(-4135)) {
                      var7 = 1;
                      SocketConnector.setSoundEffectVolume(256, 9956);
                    }
                    if (this.field_j.isPointerHeld((byte) 78)) {
                      var9 = 256 * (PacketBuffer.field_j - this.field_c) / 80;
                      if (var9 <= 0) {
                        SocketConnector.setSoundEffectVolume(0, 9956);
                      } else {
                        if (var9 >= 256) {
                          SocketConnector.setSoundEffectVolume(256, 9956);
                        } else {
                          SocketConnector.setSoundEffectVolume(var9, 9956);
                        }
                      }
                    }
                    if (this.field_j.isLeftPressed(param2)) {
                      IntrusiveDeque.decreaseSoundEffectVolume(-127);
                    }
                    if (this.field_j.isRightPressed((byte) -72)) {
                      WeightedLruCache.increaseSoundEffectVolume((byte) -125);
                      var7 = 1;
                    }
                    if (MusicPatchNode.field_g == var6 &&
                      var7 == 0) {
                      break regionExit2;
                    }
                    if ((!(InteractiveWidget.field_u.isLinked(8)) ||
                      InteractiveWidget.field_u.isSamplePositionOutOfRange())) {
                      InteractiveWidget.field_u.setSamplePosition(0);
                      InteractiveWidget.field_u.setScaledVolume(255);
                      SoundPlaybackAndDrawingState.registerSoundEffectPlayback(InteractiveWidget.field_u, 4);
                    }
                    break regionExit1;
                  }
                  if (13 == var9) {
                    if (this.field_j.isHomePressed(0)) {
                      OverlayTextAndClientControls.setMusicVolume(0, (byte) -118);
                    }
                    var8 = 128;
                    if (this.field_j.isEndPressed(-4135)) {
                      OverlayTextAndClientControls.setMusicVolume(var8, (byte) -121);
                    }
                    if (this.field_j.isPointerHeld((byte) 83)) {
                      var9 = 256 * (PacketBuffer.field_j - this.field_c) / 80;
                      if (var9 <= 0) {
                        OverlayTextAndClientControls.setMusicVolume(0, (byte) -117);
                      } else {
                        if (var9 >= 256) {
                          OverlayTextAndClientControls.setMusicVolume(var8, (byte) -127);
                        } else {
                          OverlayTextAndClientControls.setMusicVolume(128 * var9 >> 8, (byte) -122);
                        }
                      }
                    }
                    if (this.field_j.isLeftPressed(param2)) {
                      if (AccountInputAndLoginState.field_a <= var8 >> 3) {
                        OverlayTextAndClientControls.setMusicVolume(0, (byte) -125);
                      } else {
                        OverlayTextAndClientControls.setMusicVolume(-(var8 >> 3) + AccountInputAndLoginState.field_a, (byte) -124);
                      }
                    }
                    if (!this.field_j.isRightPressed((byte) -72)) {
                      break regionExit2;
                    }
                    if (var8 * 7 >> 3 <= AccountInputAndLoginState.field_a) {
                      OverlayTextAndClientControls.setMusicVolume(var8, (byte) -127);
                    } else {
                      OverlayTextAndClientControls.setMusicVolume((var8 >> 3) + AccountInputAndLoginState.field_a, (byte) -123);
                    }
                    break regionExit1;
                  }
                  if (var9 == 4) {
                    if (!this.field_j.isActivationRequested(-9112)) {
                      break regionExit2;
                    }
                    ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 83, FullscreenFocusCanvas.field_d[0]);
                    if (null != StartupLogoCompositor.field_c) {
                      GzipDecompressor.restoreWindowedDisplay(5);
                    } else {
                      var9 = param0 ? 1 : 0;
                      ByteStorage.configureClientDisplay(param2, var9 != 0);
                    }
                    break regionExit1;
                  }
                  if (var9 == 7) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 120, FullscreenFocusCanvas.field_d[0]);
                      if (StrongCacheEntry.field_u == 0 &&
                        SecondaryNodeDeque.field_g == 0) {
                        QuickChatAndAccountPrompts.field_d = 0;
                      } else {
                        if (IntrusiveDeque.isInteractiveLoginEnabled((byte) 82)) {
                          QuickChatAndAccountPrompts.field_d = 5;
                        } else {
                          IsaacRandom.submitEligibleScore(true);
                          if (StrongCacheEntry.field_u != 0) {
                            QuickChatAndAccountPrompts.field_d = 6;
                          } else {
                            QuickChatAndAccountPrompts.field_d = 2;
                          }
                          FullscreenNoticeType.field_c = null;
                        }
                      }
                      GameScenarioRepository.field_d = 0;
                    }
                    break regionExit1;
                  }
                  if (var9 == 22) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 127, FullscreenFocusCanvas.field_d[0]);
                      GameScenarioRepository.field_d = 0;
                      QuickChatAndAccountPrompts.field_d = 0;
                    }
                    break regionExit1;
                  }
                  if (8 == var9) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 92, FullscreenFocusCanvas.field_d[0]);
                      DisplayNameSelectionPanel.field_y = 0;
                    }
                    break regionExit1;
                  }
                  if (var9 == 9) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 88, FullscreenFocusCanvas.field_d[0]);
                      DisplayNameSelectionPanel.field_y = 1;
                    }
                    break regionExit1;
                  }
                  if (var9 == 10) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 105, FullscreenFocusCanvas.field_d[0]);
                      DisplayNameSelectionPanel.field_y = 2;
                    }
                    break regionExit1;
                  }
                  if (var9 == 15) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 92, FullscreenFocusCanvas.field_d[0]);
                      if (4 != this.field_i &&
                        this.field_i != 2) {
                        if ((this.field_i == 5)) {
                          MenuPageTransitions.scheduleMenuPageTransition(5, 6, (byte) 99);
                        }
                      } else {
                        MenuPageTransitions.scheduleMenuPageTransition(this.field_i, this.field_i, (byte) 121);
                      }
                    }
                    break regionExit1;
                  }
                  if (var9 == 18) {
                    if (!this.field_j.isActivationRequested(-9112)) {
                      break regionExit2;
                    }
                    if (!(!this.isOptionVisible(param1, false))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 105, FullscreenFocusCanvas.field_d[0]);
                      FullscreenAndLogoSupport.field_a = FullscreenAndLogoSupport.field_a - 1;
                      if ((FullscreenAndLogoSupport.field_a == 0)) {
                        this.field_j.field_d = 2;
                      }
                    }
                    break regionExit1;
                  }
                  if (var9 == 19) {
                    if (!this.field_j.isActivationRequested(-9112)) {
                      break regionExit2;
                    }
                    if (!(!this.isOptionVisible(param1, false))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 127, FullscreenFocusCanvas.field_d[0]);
                      FullscreenAndLogoSupport.field_a = FullscreenAndLogoSupport.field_a + 1;
                      if ((-1 + IntHashTable.field_b.length == FullscreenAndLogoSupport.field_a)) {
                        if (GameScenarioRepository.field_d != 1 &&
                          GameScenarioRepository.field_d != 7) {
                          this.field_j.field_d = 3;
                        } else {
                          this.field_j.field_d = 1;
                        }
                      }
                    }
                    break regionExit1;
                  }
                  if (var9 == 11) {
                    if (!(!this.field_j.isActivationRequested(-9112))) {
                      ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 106, FullscreenFocusCanvas.field_d[0]);
                      DraggableWidgetContainer.openAppletQuitPage((byte) 93, AppletHostLookup.getActiveApplet(125));
                    }
                    break regionExit1;
                  }
                  if (17 != var9) {
                    break regionExit1;
                  }
                  if (this.field_j.isNextOptionRequested(104)) {
                    ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 120, FullscreenFocusCanvas.field_d[0]);
                    while (true) {
                      fieldTemp$0 = PendingScoreSubmission.field_n + 1;
                      PendingScoreSubmission.field_n = PendingScoreSubmission.field_n + 1;
                      if (fieldTemp$0 == BufferedRandomAccessFile.field_l.length) {
                        PendingScoreSubmission.field_n = 0;
                      }
                      if (BufferedRandomAccessFile.field_l[PendingScoreSubmission.field_n].field_g) {
                        continue;
                      }
                      break;
                    }
                  }
                  if (!this.field_j.isPreviousOptionRequested((byte) -112)) {
                    break regionExit1;
                  }
                  ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 113, FullscreenFocusCanvas.field_d[0]);
                  while (true) {
                    fieldTemp$1 = PendingScoreSubmission.field_n - 1;
                    PendingScoreSubmission.field_n = PendingScoreSubmission.field_n - 1;
                    if (fieldTemp$1 < 0) {
                      PendingScoreSubmission.field_n = -1 + BufferedRandomAccessFile.field_l.length;
                    }
                    if (BufferedRandomAccessFile.field_l[PendingScoreSubmission.field_n].field_g) {
                      continue;
                    }
                    break;
                  }
                  break regionExit2;
                }
                if ((!(!this.field_j.isActivationRequested(-9112))) &&
                  ((var4 != 0))) {
                  ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 112, FullscreenFocusCanvas.field_d[0]);
                  GameScenarioRepository.field_d = 0;
                  QuickChatAndAccountPrompts.field_d = -1;
                }
                break regionExit1;
              }
              if (!this.field_j.isActivationRequested(-9112)) {
                break regionExit1;
              }
              if (var4 != 0) {
                ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 105, FullscreenFocusCanvas.field_d[0]);
                FullscreenNoticeType.field_c = null;
                ArchiveRequest.field_t = null;
                InputValidationIssue.resetTileBoardLayout(true, (byte) -13);
                GameScenarioRepository.field_d = 0;
                QuickChatAndAccountPrompts.field_d = -1;
                OverlayTextAndClientControls.field_d = false;
                MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, true, AlternateUsernameLoginCredentials.field_u[1]);
              }
            } else {
              if (!this.field_j.isActivationRequested(-9112)) {
                break regionExit1;
              }
              if (var4 != 0) {
                ByteArrayPoolSupport.playSoundEffectAtDefaultSettings((byte) 91, FullscreenFocusCanvas.field_d[0]);
                FullscreenNoticeType.field_c = null;
                ArchiveRequest.field_t = null;
                InputValidationIssue.resetTileBoardLayout(false, (byte) -13);
                GameScenarioRepository.field_d = 0;
                QuickChatAndAccountPrompts.field_d = -1;
                MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, true, AlternateUsernameLoginCredentials.field_u[1]);
              }
            }
          }
        }
    }

    private final int getOptionHeight(int param0, int param1) {
        if (param0 <= 100) {
          this.field_d = 62;
        }
        if (ResourceArchive.field_g[this.field_i]) {
          return GuestPlayConfirmationForm.field_x.getBaseSpriteHeight(true);
        }
        return MenuPageLayouts.field_b[this.field_i];
    }

    final void updateMenuInput(byte param0) {
        int var3;
        var3 = Transmogrify.field_A ? 1 : 0;
        this.field_f = this.field_f + 1;
        while (NamedSpriteLoader.pollKeyEvent(-128)) {
          if (13 != ClientExceptionFactory.field_d) {
            this.moveKeyboardSelection((byte) -120);
            if (this.field_j.field_d == -1) {
              continue;
            }
            this.handleOptionInput(false, this.field_j.field_d, true);
            continue;
          }
          if (this.field_i != 1 &&
            this.field_i != 7) {
            if (this.field_i == 5) {
              continue;
            }
            QuickChatAndAccountPrompts.field_d = GameScenarioRepository.field_d;
            continue;
          }
          QuickChatAndAccountPrompts.field_d = -1;
        }
        if (3 == this.field_i) {
          ValidationStatusWidget.captureIndexedTileSprite(1, 2, GameSessionSummary.field_p, this.field_f);
        }
        if ((this.field_i == 2 ||
          this.field_i == 6) &&
          null == ClientErrorReporter.field_e) {
          MidiNoteMask.switchMusicTrackAtDefaultVolume(17099, true, AlternateUsernameLoginCredentials.field_u[6]);
        }
        if (param0 != 122) {
          this.drawHighscores(-27, -43);
        }
        this.field_j.updatePointerSelection(-107, this.findOptionAt(TextLineMetrics.field_b, 1448, LoginCredentialType.field_c), this.findOptionAt(PacketBuffer.field_j, 1448, SecondaryLinkDeque.field_a));
        if (-1 != this.field_j.field_d) {
          this.handleOptionInput(true, this.field_j.field_d, true);
        }
        if (DisplayNameAndMenuLayout.field_d != 0) {
          this.field_h = LoginCredentialType.field_c;
          this.field_d = TextLineMetrics.field_b;
        }
    }

    final static boolean isValidPlayerName(boolean param0, CharSequence param1, byte param2) {
        int var6 = 0;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param1 == null) {
            return false;
          }
          var3_int = param1.length();
          if (var3_int < 1) {
            return false;
          }
          if (var3_int > 12) {
            return false;
          }
          var4 = BitPacketBuffer.normalizePlayerName((byte) -125, param1);
          if (var4 != null &&
            var4.length() >= 1) {
            if (!AccountNameAndEmailValidation.isPlayerNameSeparator(var4.charAt(0), (byte) -56) &&
              !AccountNameAndEmailValidation.isPlayerNameSeparator(var4.charAt(-1 + var4.length()), (byte) -104)) {
              if (param2 != 26) {
                GameMenuScreen.clearStaticReferences((byte) -35);
              }
              var5 = 0;
              for (var6 = 0; var6 < param1.length(); var6++) {
                var7 = param1.charAt(var6);
                if (AccountNameAndEmailValidation.isPlayerNameSeparator((char) var7, (byte) -121)) {
                  var5++;
                } else {
                  var5 = 0;
                }
                if (var5 >= 2 &&
                  !param0) {
                  return false;
                }
              }
              if (var5 <= 0) {
                return true;
              }
              return false;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_39_0 = var3;
          stackIn_39_1 = new StringBuilder().append("vg.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -60) {
          return;
        }
        field_b = null;
        field_g = null;
        field_a = null;
    }

    private final int getOptionRight(int param0, int param1) {
        if (this.field_i == 2 &&
          !IntrusiveDeque.isInteractiveLoginEnabled((byte) 94)) {
          return 180 + this.getOptionLeft(param0, (byte) 123);
        }
        if (this.field_i == 3) {
          return this.getOptionLeft(param0, (byte) 123) + 180;
        }
        if (param1 != 180) {
          GameMenuScreen.sortRankingRows(127, 64, false, true, 96, 2, 81);
        }
        return MenuPageLayouts.field_c[this.field_i];
    }

    private final void drawHighscores(int param0, int param1) {
        int var13_int = 0;
        String var3;
        int var4;
        BinaryBitmapFont var5_ref_mi;
        int var5;
        LeaderboardRequest var6;
        int var7;
        int var8;
        String[] var9;
        int var12;
        Sprite var13;
        int var14;
        int var15;
        int var16;
        String var17;
        Sprite var18;
        int var19;
        int[] var26;
        long[] var27;
        int var5Lifetime1;
        regionExit1: {
          var19 = Transmogrify.field_A ? 1 : 0;
          var4 = -66 / ((param0 - 41) / 60);
          if (IntrusiveDeque.isInteractiveLoginEnabled((byte) 93)) {
            var3 = SocketArchiveNetworkClient.field_t;
          } else {
            if (FullscreenNoticeType.field_c == null) {
              FullscreenNoticeType.field_c = NetworkArchiveRequest.queueLeaderboardRequestIfAbsent(29, (byte) -10, 3, 10, 1);
            }
            var5_ref_mi = IntrusiveNode.field_d;
            var6 = FullscreenNoticeType.field_c;
            var7 = DisplayNameSelectionPanel.field_y;
            if (var6.field_k) {
              if (var6.field_m != null) {
                var3 = LeaderboardAndShuffleText.field_e;
                var8 = 0;
                var9 = var6.field_m[var7];
                var27 = var6.field_g[var7];
                var26 = var6.field_l[var7];
                var12 = param1 + var5_ref_mi.field_y + 23;
                for (var13_int = 0; var13_int < 10; var13_int++) {
                  if (var9[var13_int] != null) {
                    var14 = 119;
                    var15 = var26[var13_int] >> 6;
                    var16 = 63 & var26[var13_int];
                    var17 = var9[var13_int];
                    if (UiWidget.isLocalPlayerName(var17, (byte) 106) &&
                      var8 == 0 &&
                      ArchiveRequest.field_t != null &&
                      var27[var13_int] == ArchiveRequest.field_t.field_o &&
                      SecondaryNodeDeque.field_g == var15 &&
                      MouseInputHandler.field_c.field_o == var16) {
                      var8 = 1;
                      var14 = 255;
                    }
                    var5_ref_mi.drawRightAligned(var13_int + 1 + ". ", 268, var12, var14, -1);
                    var5_ref_mi.drawString(var17, 268, var12, var14, -1);
                    var5_ref_mi.drawRightAligned(Integer.toString(var15), 520, var12, var14, -1);
                    var18 = BufferedRandomAccessFile.field_l[var16].field_a;
                    var18.drawOpaque(528, -1 + (-var5_ref_mi.field_y + (var12 + var5_ref_mi.field_C)) - (24 - (-var18.field_m + 24) / 2));
                    var3 = "";
                  }
                  var12 += 28;
                }
                if (((-2147483648 != SecondaryNodeDeque.field_g)) &&
                  ((var8 == 0)) &&
                  ((SecondaryNodeDeque.field_g != 0))) {
                  var5_ref_mi.drawString(NodeHashTableIterator.field_a, 268, var12, 255, -1);
                  var5_ref_mi.drawRightAligned(Integer.toString(SecondaryNodeDeque.field_g), 520, var12, 255, -1);
                  var13 = MouseInputHandler.field_c.field_a;
                  var13.drawOpaque(528, (24 - var13.field_m) / 2 + (-1 + var5_ref_mi.field_C - var5_ref_mi.field_y) + (var12 - 24));
                }
                break regionExit1;
              }
              var3 = SecondaryNodeDequeIterator.field_e;
            } else {
              var3 = ArchiveAndClientRequestSupport.field_d;
            }
          }
        }
        var5 = param1 + 163;
        IntrusiveNode.field_d.drawParagraph(var3, 224, var5, 346, 1000, 119, -1, 1, 0, -4 + (IntrusiveNode.field_d.field_t + IntrusiveNode.field_d.field_y));
        if (0 == var3.length()) {
          var5Lifetime1 = 331 + param1;
          DialogAndOverlayRendering.field_a.drawParagraph(GameSessionSummary.field_o, 224, var5Lifetime1, 346, 1000, 119, -1, 1, 0, DialogAndOverlayRendering.field_a.field_y - (-DialogAndOverlayRendering.field_a.field_t + 4));
        }
    }

    final void drawMenu(int param0, int param1) {
        boolean stackIn_10_0 = false;
        boolean stackIn_11_1 = false;
        boolean stackIn_13_2 = false;
        boolean stackIn_14_3 = false;
        int stackIn_16_0 = 0;
        boolean stackIn_16_1 = false;
        boolean stackIn_17_2 = false;
        boolean stackIn_20_3 = false;
        boolean stackIn_22_0 = false;
        boolean stackIn_23_1 = false;
        int stackIn_25_2 = 0;
        boolean stackIn_26_3;
        boolean stackIn_39_1 = false;
        int var3;
        int var4;
        int var5;
        int var7;
        String var8;
        String var9;
        String var10;
        int var3Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        var7 = Transmogrify.field_A ? 1 : 0;
        GameScenarioDefinition.field_r[this.field_i].drawOpaque(0, param1);
        if (this.field_i != 2) {
          if (3 == this.field_i) {
            this.drawHelpPage(param1, -92);
          } else {
            if (4 == this.field_i) {
              this.drawAchievementPanel(false, -2, param1);
            } else {
              if (this.field_i != 6) {
                if (this.field_i == 5) {
                  var3 = 130 + param1;
                  var4 = 4 + IntrusiveNode.field_d.field_t + IntrusiveNode.field_d.field_D;
                  var5 = var4 * IntrusiveNode.field_d.lineCount(ProgressDialog.field_Q, 341);
                  IntrusiveNode.field_d.drawParagraph(ProgressDialog.field_Q, 150, var3, 341, var5, 0, -1, 1, 0, var4);
                  var3 = var3 + var5;
                  stackIn_10_0 = true;
                  stackIn_11_1 = (StrongCacheEntry.field_u == 0) ? false : true;
                  stackIn_13_2 = false;
                  stackIn_14_3 = (SecondaryNodeDeque.field_g == 0) ? false : true;
                  var8 = DequeWidgetContainer.getSaveResultsLoginPrompt(stackIn_10_0, stackIn_11_1, stackIn_13_2, stackIn_14_3);
                  var5Lifetime1 = var4 * IntrusiveNode.field_d.lineCount(var8, 341);
                  IntrusiveNode.field_d.drawParagraph(var8, 150, var3, 341, var5Lifetime1, 0, -1, 1, 0, var4);
                  var3 = var3 + var5Lifetime1;
                  var3 = var3 + (GuestPlayConfirmationForm.field_x.getBaseSpriteHeight(true) + var4);
                  stackIn_16_0 = -85;
                  stackIn_16_1 = false;
                  stackIn_17_2 = (SecondaryNodeDeque.field_g == 0) ? false : true;
                  stackIn_20_3 = (StrongCacheEntry.field_u == 0) ? false : true;
                  var9 = AchievementNotice.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_16_0, stackIn_16_1, stackIn_17_2, stackIn_20_3);
                  var5Lifetime2 = var4 * IntrusiveNode.field_d.lineCount(var9, 341);
                  IntrusiveNode.field_d.drawParagraph(var9, 150, var3, 341, var5Lifetime2, 0, -1, 1, 0, var4);
                  var3 = var3 + var5Lifetime2;
                  var3 = var3 + GuestPlayConfirmationForm.field_x.getBaseSpriteHeight(true);
                  stackIn_22_0 = false;
                  stackIn_23_1 = (StrongCacheEntry.field_u == 0) ? false : true;
                  stackIn_25_2 = -106;
                  stackIn_26_3 = (SecondaryNodeDeque.field_g == 0) ? false : true;
                  var10 = BufferedRandomAccessFile.getDiscardPromptSuffix(stackIn_22_0, stackIn_23_1, stackIn_25_2, stackIn_26_3);
                  var5Lifetime3 = IntrusiveNode.field_d.lineCount(var10, 341) * var4;
                  IntrusiveNode.field_d.drawParagraph(var10, 150, var3, 341, var5Lifetime3, 0, -1, 1, 0, var4);
                }
              } else {
                this.drawAchievementPanel(true, -2, param1);
              }
            }
          }
        } else {
          this.drawHighscores(param0 - 20002, param1);
        }
        if (param0 != 20104) {
          return;
        }
        for (var3Lifetime1 = 0; this.field_j.field_a > var3Lifetime1; var3Lifetime1++) {
          if (this.isOptionVisible(var3Lifetime1, false)) {
            stackIn_39_1 = (var3Lifetime1 == this.field_j.field_d);
            this.drawOption(stackIn_39_1, -118, param1, var3Lifetime1);
          }
        }
    }

    private final void moveKeyboardSelection(byte param0) {
        int var3;
        var3 = Transmogrify.field_A ? 1 : 0;
        if (2 == this.field_i &&
          !IntrusiveDeque.isInteractiveLoginEnabled((byte) 114)) {
          if (!this.field_j.isPointerHeld((byte) 117)) {
            if (ClientExceptionFactory.field_d == 96) {
              this.field_j.field_f = false;
              if (this.field_j.field_d > 0) {
                if (this.field_j.field_d != 3) {
                  this.field_j.field_d = this.field_j.field_d - 1;
                }
              } else {
                this.field_j.field_d = 2;
              }
            }
            if (ClientExceptionFactory.field_d == 97) {
              if (2 <= this.field_j.field_d) {
                if (this.field_j.field_d == 2) {
                  this.field_j.field_d = 0;
                }
              } else {
                this.field_j.field_d = this.field_j.field_d + 1;
              }
              this.field_j.field_f = false;
            }
            if (ClientExceptionFactory.field_d == 99) {
              this.field_j.field_f = false;
              if (0 <= this.field_j.field_d &&
                this.field_j.field_d <= 2) {
                this.field_j.field_d = 3;
              } else {
                this.field_j.field_d = DisplayNameSelectionPanel.field_y;
              }
            }
            if (98 == ClientExceptionFactory.field_d) {
              this.field_j.field_f = false;
              if (this.field_j.field_d != 3) {
                this.field_j.field_d = 3;
              } else {
                this.field_j.field_d = DisplayNameSelectionPanel.field_y;
              }
            }
          }
          this.field_j.captureCurrentKey(false);
          return;
        }
        if (this.field_i == 3) {
          this.field_j.handleHorizontalNavigation(false);
          if (ClientExceptionFactory.field_d != 96 &&
            ClientExceptionFactory.field_d != 97) {
            return;
          }
          while (!this.isOptionVisible(this.field_j.field_d, false)) {
            this.field_j.handleHorizontalNavigation(false);
          }
          return;
        }
        this.field_j.handleVerticalNavigation((byte) -6);
        if (ClientExceptionFactory.field_d == 98 ||
          ClientExceptionFactory.field_d == 99) {
          while (!this.isOptionVisible(this.field_j.field_d, false)) {
            this.field_j.handleVerticalNavigation((byte) -6);
          }
        }
        if (param0 != -120) {
          this.field_i = 51;
        }
    }

    GameMenuScreen(int param0) {
        this.field_c = -1;
        this.field_d = -1;
        this.field_e = -1;
        this.field_i = param0;
        this.field_j = new MenuSelectionInput(MenuPageLayouts.field_h[param0].length);
    }

    private final int findOptionAt(int param0, int param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        var6 = Transmogrify.field_A ? 1 : 0;
        for (var4 = 0; MenuPageLayouts.field_h[this.field_i].length > var4; var4++) {
          var5 = this.getOptionTop(var4, 206);
          if (this.isOptionVisible(var4, false) &&
            param0 >= this.getOptionLeft(var4, (byte) 123) &&
            param0 < this.getOptionRight(var4, 180) &&
            var5 <= param2 &&
            var5 + this.getOptionHeight(param1 ^ 1476, var4) > param2) {
            return var4;
          }
        }
        if (param1 == 1448) {
          return -1;
        }
        return 99;
    }

    final static void sortRankingRows(int param0, int param1, boolean param2, boolean param3, int param4, int param5, int param6) {
        int var11 = 0;
        int incrementValue$0 = 0;
        int stackIn_24_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        var14 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param0 <= param5) {
            return;
          }
          if (1 + param5 >= param1) {
            return;
          }
          if (5 + param5 < param1 &&
            param4 != param6) {
            var7_int = (param6 >> 1) + ((param4 >> 1) + (1 & (param4 & param6)));
            var8 = param5;
            var9 = param6;
            var10 = param4;
            for (var11 = param5; var11 < param1; var11++) {
              var12 = ClientClockAndArchiveSupport.field_d[var11];
              if (param3) {
                stackIn_24_0 = ArchiveSourceManager.field_k[var12];
              } else {
                stackIn_24_0 = LoginPacketAndOverlayResources.field_d[var12];
              }
              var13 = stackIn_24_0;
              if (var13 > var7_int) {
                ClientClockAndArchiveSupport.field_d[var11] = ClientClockAndArchiveSupport.field_d[var8];
                if (var9 > var13) {
                  var9 = var13;
                }
                incrementValue$0 = var8;
                var8++;
                ClientClockAndArchiveSupport.field_d[incrementValue$0] = var12;
              } else {
                if (var13 > var10) {
                  var10 = var13;
                }
              }
            }
            GameMenuScreen.sortRankingRows(param0, var8, true, param3, var9, param5, param6);
            GameMenuScreen.sortRankingRows(param0, param1, param2, param3, param4, var8, var10);
            return;
          }
          for (var7_intLifetime1 = -1 + param1; var7_intLifetime1 > param5; var7_intLifetime1--) {
            for (var8Lifetime1 = param5; var8Lifetime1 < var7_intLifetime1; var8Lifetime1++) {
              var9Lifetime1 = ClientClockAndArchiveSupport.field_d[var8Lifetime1];
              var10Lifetime1 = ClientClockAndArchiveSupport.field_d[1 + var8Lifetime1];
              if (DefaultTextWidgetRenderer.shouldSortScoreSummaryRowBefore(var9Lifetime1, var10Lifetime1, -7079, param3)) {
                ClientClockAndArchiveSupport.field_d[var8Lifetime1] = var10Lifetime1;
                ClientClockAndArchiveSupport.field_d[1 + var8Lifetime1] = var9Lifetime1;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var7), "vg.J(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    private final void drawOption(boolean param0, int param1, int param2, int param3) {
        int stackIn_12_0 = 0;
        int stackIn_40_0 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        String var9;
        int var10;
        BinaryBitmapFont var11;
        int var12;
        Sprite var12_ref_ti;
        int var13;
        int var14;
        int var15;
        int var16;
        var16 = Transmogrify.field_A ? 1 : 0;
        var5 = param2 + this.getOptionTop(param3, 206);
        var6 = this.getOptionLeft(param3, (byte) 123);
        var7 = this.getOptionRight(param3, 180);
        var8 = MenuPageLayouts.field_h[this.field_i][param3];
        var9 = SharedTextAndAccountResults.field_c[var8];
        if (TintedButtonSprites.field_d) {
          if (1 == var8) {
            var9 = Bzip2State.field_m;
          }
          if (var8 == 7) {
            var9 = DebouncedFieldValidator.field_a;
          }
        }
        if (var9 == null) {
          var9 = "ERROR: missing text";
        }
        stackIn_12_0 = (param0) ? 0 : 119;
        var10 = stackIn_12_0;
        if (param1 > -116) {
          return;
        }
        var11 = IntrusiveNode.field_d;
        if (var8 != 12 &&
          var8 != 13) {
          if (var8 == 17) {
            var12_ref_ti = BufferedRandomAccessFile.field_l[PendingScoreSubmission.field_n].field_a;
            var13 = var11.stringWidth(var9);
            var14 = 36 + var13;
            var15 = var6 + var7 - var14 >> 1;
            var12_ref_ti.draw(var13 + (var15 + (36 - var12_ref_ti.field_n) / 2), -24 + var5 + (var11.field_C - 1) + (-var12_ref_ti.field_m + 24) / 2);
            if (!param0) {
              var11.drawString(var9, var15, var11.field_y + var5, var10, -1);
            } else {
              RichTextWidget.field_A.drawString(var9, var15, var11.field_y + var5, var10, -1);
            }
          } else if (!ResourceArchive.field_g[this.field_i]) {
            if (!param0) {
              var11.drawCentred(var9, var7 + var6 >> 1, var11.field_y + var5, var10, -1);
            } else {
              RichTextWidget.field_A.drawCentred(var9, var6 + var7 >> 1, var5 + var11.field_y, var10, -1);
            }
          } else {
            var12 = 16710412;
            if (var8 >= 8 &&
              var8 <= 10 &&
              param3 == DisplayNameSelectionPanel.field_y) {
              var12 = 9240408;
            }
            if (param0) {
              var12 = 16776867;
            }
            DialRenderer.drawTextButtonWithPointerHover(var5, var9, 39935, var12, -var6 + var7, var12, var6, -10, 39935);
          }
        } else {
          if (this.field_c == -1) {
            var12 = var11.stringWidth(SharedTextAndAccountResults.field_c[12]);
            var13 = var11.stringWidth(SharedTextAndAccountResults.field_c[13]);
            if (var13 > var12) {
              var12 = var13;
            }
            this.field_c = var6 + var7 - (-var12 + 81) >> 1;
          }
          SoftwareRasterizer.drawRectangleOutline(this.field_c, MenuPageLayouts.field_b[this.field_i] / 2 + var5 - 1, 81, 2, var10);
          if (var8 != 12) {
            stackIn_40_0 = (AccountInputAndLoginState.field_a << 8) / 128;
          } else {
            stackIn_40_0 = MusicPatchNode.field_g;
          }
          var12 = stackIn_40_0;
          var12 = 80 * var12 / 256;
          SoftwareRasterizer.drawRectangleOutline(var12 + (this.field_c - 1), 3 + var5, 3, -6 + MenuPageLayouts.field_b[this.field_i], var10);
          if (param0) {
            RichTextWidget.field_A.drawRightAligned(var9, this.field_c, var5 + var11.field_y, var10, -1);
          } else {
            var11.drawRightAligned(var9, this.field_c, var5 + var11.field_y, var10, -1);
          }
        }
    }

    static {
        field_g = "Members";
        field_a = "Waiting for graphics";
        field_b = null;
    }
}
