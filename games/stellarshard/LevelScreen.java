/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelScreen extends MenuRowController {
    int field_u;
    int field_t;
    int field_s;
    int field_r;
    private boolean field_o;
    int field_p;
    private int field_q;

    final void handleMenuKeyboardInput(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = stellarshard.field_B;
        try {
          if (ArchiveNetworkClient.field_n > 0) {
            return;
          }
          var2_int = 0;
          var3 = this.field_j - 1;
          if (DualLinkDequeIterator.field_i) {
            var3 -= 3;
            if (!(PendingClientRecord.field_k > 0)) {
              var3--;
              if (var4 != 0 &&
                DropTargetWidgetContainer.field_A <= 1) {
                var2_int = 1;
              }
            }
          } else {
            if (DropTargetWidgetContainer.field_A <= 1) {
              var2_int = 1;
            }
          }
          if (ProxyAuthenticationRequiredException.field_c == 4) {
            var2_int = 8;
            var3 = 9;
          }
          if (ProxyAuthenticationRequiredException.field_c == 1) {
            var3 = 10;
            var2_int = 9;
          }
          if (ProxyAuthenticationRequiredException.field_c == 2) {
            var2_int = 8;
            var3 = 10;
          }
          if (ProxyAuthenticationRequiredException.field_c == 3) {
            var2_int = 8;
            var3 = 10;
          }
          if (param0 == ProxyAuthenticationRequiredException.field_c &&
            SectorCacheStore.field_f == 96) {
            this.field_l = 1;
            if ((var4 != 0) && (ProxyAuthenticationRequiredException.field_c == 8 &&
              SectorCacheStore.field_f == 97)) {
              this.field_l = 0;
            }
          } else {
            if (ProxyAuthenticationRequiredException.field_c == 8 &&
              SectorCacheStore.field_f == 97) {
              this.field_l = 0;
            }
          }
          if (SectorCacheStore.field_f == 98) {
            if (ProxyAuthenticationRequiredException.field_c != 0 &&
              ProxyAuthenticationRequiredException.field_c != 4 &&
              ProxyAuthenticationRequiredException.field_c != 1 &&
              ProxyAuthenticationRequiredException.field_c != 2 &&
              3 != ProxyAuthenticationRequiredException.field_c) {
              return;
            }
            this.field_l = this.field_l - 1;
            if (this.field_l == 0 &&
              DualLinkDequeIterator.field_i) {
              this.field_l = -1 + var3;
            }
            if (1 == this.field_l &&
              DualLinkDequeIterator.field_i) {
              this.field_l = this.field_l - 1;
            }
            if (var2_int > this.field_l &&
              DualLinkDequeIterator.field_i) {
              this.field_l = 1;
            }
            if (var2_int <= this.field_l) {
              return;
            }
            this.field_l = var3 - 1;
            if (var4 == 0) {
              return;
            }
          }
          if (SectorCacheStore.field_f == 99) {
            if (ProxyAuthenticationRequiredException.field_c != 0 &&
              ProxyAuthenticationRequiredException.field_c != 4 &&
              ProxyAuthenticationRequiredException.field_c != 1 &&
              2 != ProxyAuthenticationRequiredException.field_c &&
              ProxyAuthenticationRequiredException.field_c != 3) {
              return;
            }
            this.field_l = this.field_l + 1;
            if (this.field_l == 2 &&
              DualLinkDequeIterator.field_i) {
              this.field_l = var2_int;
            }
            if (this.field_l == 1 &&
              DualLinkDequeIterator.field_i) {
              this.field_l = this.field_l + 1;
            }
            if (this.field_l >= var3 &&
              DualLinkDequeIterator.field_i) {
              this.field_l = 1;
            }
            if (this.field_l < var2_int) {
              this.field_l = var2_int;
            }
            if (var3 > this.field_l) {
              return;
            }
            this.field_l = var2_int;
            if (var4 == 0) {
              return;
            }
          }
          this.handleSelectedMenuRowShortcut(this.field_l, -3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "ij.I(" + param0 + ')');
        }
    }

    final int findMenuRowAt(byte param0, int param1, int param2) {
        boolean discarded$1 = false;
        int var4_int = 0;
        RuntimeException var4 = null;
        int stackIn_8_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_37_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 >= this.field_e &&
            param2 < this.field_i &&
            this.field_b <= param1) {
            if (param0 != 59) {
              discarded$1 = this.drawInteractiveMenuLabel(-41, -5, true, 42, true, (String) null, -77);
            }
            var4_int = (param1 - this.field_b) / this.field_a;
            if (this.field_j <= var4_int) {
              stackIn_14_0 = -1;
              return stackIn_14_0;
            }
            if (DualLinkDequeIterator.field_i &&
              ProxyAuthenticationRequiredException.field_c == 0) {
              if (var4_int >= 1) {
                var4_int++;
              }
              if (var4_int > 4 &&
                PendingClientRecord.field_k <= 0) {
                var4_int = 1;
              }
              if (5 < var4_int &&
                PendingClientRecord.field_k > 0) {
                var4_int = 1;
              }
            }
            stackIn_37_0 = var4_int;
            return stackIn_37_0;
          }
          stackIn_8_0 = -1;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var4), "ij.J(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void handleMenuPointerAction(int param0, int param1, byte param2, int param3, int param4, boolean param5) {
        boolean stackIn_41_1 = false;
        boolean stackIn_89_1 = false;
        boolean stackIn_108_0 = false;
        boolean stackIn_134_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        var8 = stellarshard.field_B;
        try {
          if (param2 != 8) {
            this.field_o = true;
          }
          if (ProxyAuthenticationRequiredException.field_c != 2 ||
            param3 != 8 ||
            DualLinkNode.isStandaloneMode(-1)) {
            if (0 == ProxyAuthenticationRequiredException.field_c) {
              if (1 != param3 ||
                DualLinkDequeIterator.field_i ||
                !(DropTargetWidgetContainer.field_A > 1)) {
                if (param3 != 3) {
                  if (4 != param3) {
                    super.handleMenuPointerAction(param0, param1, (byte) 8, param3, param4, param5);
                    if (var8 == 0) {
                      return;
                    }
                  }
                  stackIn_41_1 = (320 <= param1) && (param1 < 420);
                  this.field_o = stackIn_41_1;
                  if (param5) {
                    this.field_o = true;
                  }
                  boolean decompiledFrameRemainder0 = true;
                  if (this.field_o) {
                    IterableNodeHashTable.field_c = param1 - 320;
                    if (IterableNodeHashTable.field_c < 0) {
                      IterableNodeHashTable.field_c = 0;
                    }
                    if (IterableNodeHashTable.field_c > 100) {
                      IterableNodeHashTable.field_c = 100;
                    }
                    decompiledFrameRemainder0 = (DialogMessagePane.field_L == null);
                    if (decompiledFrameRemainder0) {
                      DialogMessagePane.field_L = MouseWheelInput.field_c;
                      ChatMessage.field_o.addListener(DialogMessagePane.field_L);
                      decompiledFrameRemainder0 = (var8 != 0);
                    }
                  }
                  if ((decompiledFrameRemainder0) && ((320 - FaceNormal.field_f.stringWidth(DropTargetWidgetContainer.field_D)) <= param1 &&
                    param1 < 320 &&
                    !param5)) {
                    if (null != DialogMessagePane.field_L) {
                      ChatMessage.field_o.removeOwnedListener(DialogMessagePane.field_L);
                      DialogMessagePane.field_L.resetWhileDetached();
                      DialogMessagePane.field_L = null;
                      if (var8 != 0) {
                        DialogMessagePane.field_L = MouseWheelInput.field_c;
                        ChatMessage.field_o.addListener(DialogMessagePane.field_L);
                      }
                    } else {
                      DialogMessagePane.field_L = MouseWheelInput.field_c;
                      ChatMessage.field_o.addListener(DialogMessagePane.field_L);
                    }
                  }
                  if (DialogMessagePane.field_L == null) {
                    return;
                  }
                  DialogMessagePane.field_L.setMasterVolume(IterableNodeHashTable.field_c / 2);
                  if (var8 == 0) {
                    return;
                  }
                }
                stackIn_89_1 = (param1 >= 320) && (param1 < 420);
                this.field_o = stackIn_89_1;
                if (param5) {
                  this.field_o = true;
                }
                if (!this.field_o) {
                  if ((!(param1 < (320 - FaceNormal.field_f.stringWidth(ProjectileAndImpactEffect.field_h)))) &&
                    (!(param1 >= 320)) &&
                    (!param5)) {
                    stackIn_108_0 = !(MouseWheelInput.field_e);
                    MouseWheelInput.field_e = stackIn_108_0;
                    if (var8 != 0) {
                      SessionInputState.field_h = param1 - 320;
                      MouseWheelInput.field_e = true;
                      if (SessionInputState.field_h < 0) {
                        SessionInputState.field_h = 0;
                      }
                      if (SessionInputState.field_h > 100) {
                        SessionInputState.field_h = 100;
                      }
                    }
                  }
                } else {
                  SessionInputState.field_h = param1 - 320;
                  MouseWheelInput.field_e = true;
                  if (SessionInputState.field_h < 0) {
                    SessionInputState.field_h = 0;
                  }
                  if (SessionInputState.field_h > 100) {
                    SessionInputState.field_h = 100;
                  }
                }
                if (!MouseWheelInput.field_e) {
                  return;
                }
                if (param5) {
                  return;
                }
                TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[0], 50, SessionInputState.field_h * 2);
                if (var8 == 0) {
                  return;
                }
              }
              stackIn_134_1 = (param1 >= 320) && (param1 < 420);
              this.field_o = stackIn_134_1;
              if (param5) {
                this.field_o = true;
              }
              if (!this.field_o) {
                return;
              }
              var7_int = -320 + param1;
              if (0 > var7_int) {
                var7_int = 0;
              }
              if (100 < var7_int) {
                var7_int = 100;
              }
              GameTickState.level = 1 + (-2 + DropTargetWidgetContainer.field_A * var7_int) / 100;
              if (var8 == 0) {
                return;
              }
            }
            super.handleMenuPointerAction(param0, param1, (byte) 8, param3, param4, param5);
            if (var8 == 0) {
              return;
            }
          }
          if (StartupUiState.field_e < 224) {
            WidgetStyleProperties.field_X = 0;
            if (var8 == 0) {
              return;
            }
          }
          if (416 >= StartupUiState.field_e) {
            WidgetStyleProperties.field_X = 1;
            if (var8 == 0) {
              return;
            }
          }
          WidgetStyleProperties.field_X = 2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var7), "ij.K(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void handleSecondaryMenuAction(int param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = stellarshard.field_B;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (1 == param0 &&
            !DualLinkDequeIterator.field_i &&
            DropTargetWidgetContainer.field_A > 1 &&
            ProxyAuthenticationRequiredException.field_c == 0) {
            GameTickState.level = GameTickState.level - 1;
            decompiledFrameRemainder0 = !(1 <= GameTickState.level);
            if (decompiledFrameRemainder0) {
              GameTickState.level = 1;
              decompiledFrameRemainder0 = (var4 != 0);
            }
          }
          if (decompiledFrameRemainder0) {
            if (param0 == 3) {
              SessionInputState.field_h = SessionInputState.field_h - 12;
              decompiledFrameRemainder0 = !(SessionInputState.field_h >= 10);
              if (decompiledFrameRemainder0) {
                SessionInputState.field_h = 10;
                MouseWheelInput.field_e = false;
              }
            }
            if ((decompiledFrameRemainder0) &&
              (param0 != 3 ||
              var4 != 0) &&
              (4 == param0)) {
              IterableNodeHashTable.field_c = IterableNodeHashTable.field_c - 12;
              if (IterableNodeHashTable.field_c < 10) {
                IterableNodeHashTable.field_c = 10;
                if (DialogMessagePane.field_L != null) {
                  ChatMessage.field_o.removeOwnedListener(DialogMessagePane.field_L);
                  DialogMessagePane.field_L.resetWhileDetached();
                  DialogMessagePane.field_L = null;
                }
              }
              if (null != DialogMessagePane.field_L) {
                DialogMessagePane.field_L.setMasterVolume(IterableNodeHashTable.field_c / 2);
              }
            }
          }
          if (param1 != -1) {
            this.field_s = -58;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "ij.B(" + param0 + ',' + param1 + ')');
        }
    }

    final void activateMenuRow(int param0, int param1) {
        int stackIn_27_1 = 0;
        boolean stackIn_150_0 = false;
        boolean stackIn_220_0 = false;
        int stackIn_348_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = stellarshard.field_B;
        try {
          if (SessionInputState.isSessionFlagSet(-12663, 0) &&
            MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[51 + (int)(Math.random() * 10.0)], (int)(Math.random() * 100.0) + 50, SessionInputState.field_h * 2);
          }
          if (param0 != 424) {
            this.increaseMenuSetting(true, 82);
          }
          if (ProxyAuthenticationRequiredException.field_c != 8) {
            if (ProxyAuthenticationRequiredException.field_c == 3 && (ArchiveNetworkClient.field_n == 0 ||
              1 == ClientInputTiming.field_c)) {
              if (param1 == 8 &&
                DualLinkNode.isStandaloneMode(param0 ^ -425)) {
                LoginIdentifier.beginMenuScreenTransition(3, 3, param0 ^ 466);
                if (var4 == 0) {
                  return;
                }
              }
              if (param1 != 8 ||
                !ReflectionCheckQueue.field_d) {
                if (param1 != 9) {
                  return;
                }
                StartupLogoMesh.field_L = 255;
                if (AsyncUrlDownload.field_e) {
                  this.field_l = -1;
                  if (var4 != 0) {
                    this.field_l = 7;
                  }
                } else {
                  this.field_l = 7;
                }
                ProxyAuthenticationRequiredException.field_c = 0;
                if (AlphaWidgetContainer.field_D) {
                  return;
                }
                ProxyAuthenticationRequiredException.field_c = 8;
                AlphaWidgetContainer.field_D = true;
                PendingRankingListRequest.resetGameTabSelection(AsyncUrlDownload.field_e, 713);
                if (var4 == 0) {
                  return;
                }
              }
              ProxyAuthenticationRequiredException.field_c = 2;
              ReflectionCheckQueue.field_d = false;
              StartupLogoMesh.field_L = 255;
              if (!AsyncUrlDownload.field_e) {
                this.field_l = 9;
                if (var4 == 0) {
                  return;
                }
              }
              this.field_l = -1;
              if (var4 == 0) {
                return;
              }
            }
            if (2 == ProxyAuthenticationRequiredException.field_c) {
              if (param1 == 8 &&
                DualLinkNode.isStandaloneMode(-1)) {
                LoginIdentifier.beginMenuScreenTransition(2, 2, param0 - 544);
                if (var4 == 0) {
                  return;
                }
              }
              if (param1 != 8) {
                if (param1 != 9) {
                  return;
                }
                StartupLogoMesh.field_L = 255;
                if (!AsyncUrlDownload.field_e) {
                  this.field_l = 6;
                  if (var4 != 0) {
                    this.field_l = -1;
                  }
                } else {
                  this.field_l = -1;
                }
                ProxyAuthenticationRequiredException.field_c = 0;
                if (AlphaWidgetContainer.field_D) {
                  return;
                }
                AlphaWidgetContainer.field_D = true;
                ProxyAuthenticationRequiredException.field_c = 8;
                PendingRankingListRequest.resetGameTabSelection(AsyncUrlDownload.field_e, 713);
                if (var4 == 0) {
                  return;
                }
              }
              WidgetStyleProperties.field_X = WidgetStyleProperties.field_X + 1;
              if (3 > WidgetStyleProperties.field_X) {
                return;
              }
              WidgetStyleProperties.field_X = WidgetStyleProperties.field_X - 3;
              if (var4 == 0) {
                return;
              }
            }
            if (ProxyAuthenticationRequiredException.field_c != 1) {
              if (4 == ProxyAuthenticationRequiredException.field_c) {
                if (param1 != 8) {
                  return;
                }
                if (!AsyncUrlDownload.field_e) {
                  this.field_l = 9;
                  if (var4 != 0) {
                    this.field_l = -1;
                  }
                } else {
                  this.field_l = -1;
                }
                ProxyAuthenticationRequiredException.field_c = 0;
                StartupLogoMesh.field_L = 255;
                ClientInputTiming.field_d = null;
                if (!DualLinkNode.isStandaloneMode(-1)) {
                  if (0 < GamePacketState.field_a) {
                    ProxyAuthenticationRequiredException.field_c = 2;
                  }
                  if (ReflectionCheckQueue.field_d) {
                    ProxyAuthenticationRequiredException.field_c = 3;
                  }
                  if (ProxyAuthenticationRequiredException.field_c == 0) {
                    return;
                  }
                  stackIn_150_0 = !(PendingClientRecord.field_k <= 0);
                  AlphaWidgetContainer.field_D = stackIn_150_0;
                  if (var4 == 0) {
                    return;
                  }
                }
                ReflectionCheckQueue.field_d = false;
                if (var4 == 0) {
                  return;
                }
              }
              if (ProxyAuthenticationRequiredException.field_c != 0) {
                return;
              }
              var3_int = this.field_j;
              if (DualLinkDequeIterator.field_i) {
                var3_int -= 3;
                if (PendingClientRecord.field_k <= 0) {
                  var3_int--;
                }
              }
              if (var3_int <= param1) {
                return;
              }
              boolean decompiledFrameRemainder0 = true;
              if (param1 != 8 ||
                ArchiveNetworkClient.field_n != 0 &&
                ClientInputTiming.field_c != 1) {
                if (param1 == 0 &&
                  DisplayMode.entities[0] != null &&
                  DisplayMode.entities[0].kind == -1) {
                  IsaacRandom.field_j = null;
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if ((param1 == 0 && (null == DisplayMode.entities[0] ||
                    DisplayMode.entities[0].kind != -1)) &&
                    (decompiledFrameRemainder0 = !(DropTargetWidgetContainer.field_A <= 1))) {
                    MatchingFieldValidator.clearCurrentGameState((byte) 97);
                    ArchiveLoadStep.field_h.startNewRun((byte) 127);
                    IsaacRandom.field_j = null;
                    stellarshard.field_K = false;
                    ClientRecordNode.field_u = null;
                    if (GameTickState.level > 0) {
                      GameTickState.level = GameTickState.level - 1;
                    }
                    PendingHighscoreSubmission.field_r = false;
                    DualLinkDequeIterator.field_i = true;
                    ProxyAuthenticationRequiredException.field_a = 0;
                    decompiledFrameRemainder0 = (GameTickState.level == 0);
                    if (decompiledFrameRemainder0) {
                      PendingHighscoreSubmission.field_r = true;
                      stellarshard.field_K = true;
                      TooltipState.field_c = false;
                      decompiledFrameRemainder0 = (var4 != 0);
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    if (1 != param1) {
                      if (param1 == 3) {
                        stackIn_220_0 = !(MouseWheelInput.field_e);
                        MouseWheelInput.field_e = stackIn_220_0;
                        decompiledFrameRemainder0 = (var4 != 0);
                      }
                      if (decompiledFrameRemainder0) {
                        if (4 == param1) {
                          if (null == DialogMessagePane.field_L) {
                            DialogMessagePane.field_L = MouseWheelInput.field_c;
                            ChatMessage.field_o.addListener(DialogMessagePane.field_L);
                            decompiledFrameRemainder0 = (var4 != 0);
                          }
                          if (decompiledFrameRemainder0) {
                            ChatMessage.field_o.removeOwnedListener(DialogMessagePane.field_L);
                            DialogMessagePane.field_L.resetWhileDetached();
                            DialogMessagePane.field_L = null;
                            decompiledFrameRemainder0 = (var4 != 0);
                          }
                        }
                        if (decompiledFrameRemainder0) {
                          if (param1 == 2) {
                            if (1 != ProxyAuthenticationRequiredException.field_c) {
                              StartupLogoMesh.field_L = 255;
                            }
                            ProxyAuthenticationRequiredException.field_c = 1;
                            if (!AsyncUrlDownload.field_e) {
                              this.field_l = 9;
                              decompiledFrameRemainder0 = (var4 != 0);
                            }
                            if (decompiledFrameRemainder0) {
                              this.field_l = -1;
                              decompiledFrameRemainder0 = (var4 != 0);
                            }
                          }
                          if (decompiledFrameRemainder0) {
                            if (param1 == 7) {
                              if (!DualLinkDequeIterator.field_i) {
                                if (ProxyAuthenticationRequiredException.field_c != 3) {
                                  StartupLogoMesh.field_L = 255;
                                }
                                if (AsyncUrlDownload.field_e) {
                                  this.field_l = -1;
                                  if (var4 != 0) {
                                    this.field_l = 9;
                                  }
                                } else {
                                  this.field_l = 9;
                                }
                                ProxyAuthenticationRequiredException.field_c = 3;
                              }
                              ReflectionCheckQueue.field_d = false;
                              decompiledFrameRemainder0 = (var4 != 0);
                            }
                            if (decompiledFrameRemainder0) {
                              if ((param1 != 6) &&
                                (decompiledFrameRemainder0 = (param1 == 5))) {
                                if (null == DualLinkDequeIterator.field_e) {
                                  ArchiveLoadStep.field_h.enterFullscreen((byte) -119);
                                  decompiledFrameRemainder0 = (var4 != 0);
                                }
                                if (decompiledFrameRemainder0) {
                                  CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
                                  DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -105);
                                  DualLinkDequeIterator.field_e = null;
                                  MenuSelectionState.field_j.requestFocus();
                                  decompiledFrameRemainder0 = (var4 != 0);
                                }
                              }
                              if ((decompiledFrameRemainder0) &&
                                (decompiledFrameRemainder0 = !(DualLinkDequeIterator.field_i))) {
                                if (!DualLinkNode.isStandaloneMode(-1)) {
                                  ClientInputTiming.field_d = AccountNameValidationResult.getOrRequestRankingTable(3, 10, 1, param0 ^ 441, 5);
                                }
                                if (2 != ProxyAuthenticationRequiredException.field_c) {
                                  StartupLogoMesh.field_L = 255;
                                }
                                ProxyAuthenticationRequiredException.field_c = 2;
                                if (AsyncUrlDownload.field_e) {
                                  this.field_l = -1;
                                  decompiledFrameRemainder0 = (var4 != 0);
                                }
                                if (decompiledFrameRemainder0) {
                                  this.field_l = 9;
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                    if ((decompiledFrameRemainder0) &&
                      (1 == param1 ||
                      var4 != 0)) {
                      if (DisplayMode.entities[0] == null ||
                        DisplayMode.entities[0].kind != -1) {
                        if (!(DropTargetWidgetContainer.field_A > 1)) {
                          MatchingFieldValidator.clearCurrentGameState((byte) 93);
                          ArchiveLoadStep.field_h.startNewRun((byte) 127);
                          DualLinkDequeIterator.field_i = true;
                          GameEntity.field_e = 0;
                          PendingHighscoreSubmission.field_r = true;
                          stellarshard.field_K = true;
                          ProxyAuthenticationRequiredException.field_a = 0;
                          ClientRecordNode.field_u = null;
                          if (GameTickState.level > 0) {
                            GameTickState.level = GameTickState.level - 1;
                          }
                          IsaacRandom.field_j = null;
                          IsaacRandom.field_j = null;
                          if (var4 != 0) {
                            StripedProgressWidget.field_H = 0;
                            DisplayMode.entities[0].field_g = -150;
                            IsaacRandom.field_j = null;
                            if (DualLinkDequeIterator.field_e != null) {
                              CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
                              DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -104);
                              DualLinkDequeIterator.field_e = null;
                              MenuSelectionState.field_j.requestFocus();
                            }
                            SliderRenderer.openQuitPage(false, EmailLoginCredentials.getActiveApplet((byte) -93));
                          }
                        }
                      } else {
                        StripedProgressWidget.field_H = 0;
                        DisplayMode.entities[0].field_g = -150;
                        IsaacRandom.field_j = null;
                        if (var4 != 0) {
                          if (DualLinkDequeIterator.field_e != null) {
                            CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
                            DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -104);
                            DualLinkDequeIterator.field_e = null;
                            MenuSelectionState.field_j.requestFocus();
                          }
                          SliderRenderer.openQuitPage(false, EmailLoginCredentials.getActiveApplet((byte) -93));
                        }
                      }
                    }
                  }
                }
              } else {
                if (DualLinkDequeIterator.field_e != null) {
                  CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
                  DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -104);
                  DualLinkDequeIterator.field_e = null;
                  MenuSelectionState.field_j.requestFocus();
                }
                SliderRenderer.openQuitPage(false, EmailLoginCredentials.getActiveApplet((byte) -93));
              }
              if (var4 == 0) {
                return;
              }
            }
            if (param1 == 9) {
              StartupLogoMesh.field_L = 255;
              ProxyAuthenticationRequiredException.field_c = 0;
              if (AsyncUrlDownload.field_e) {
                this.field_l = -1;
                if (var4 == 0) {
                  return;
                }
              }
              if (1 >= DropTargetWidgetContainer.field_A &&
                !DualLinkDequeIterator.field_i) {
                stackIn_348_1 = 3;
              } else {
                stackIn_348_1 = 2;
              }
              this.field_l = stackIn_348_1;
            }
          } else {
            if (param1 == 0) {
              boolean decompiledSharedTail0 = !(AsyncUrlDownload.field_e);
              if (!decompiledSharedTail0) {
                this.field_l = -1;
                decompiledSharedTail0 = (var4 != 0);
              }
              if (decompiledSharedTail0) {
                if (DropTargetWidgetContainer.field_A <= 1) {
                  stackIn_27_1 = 1;
                } else {
                  stackIn_27_1 = 0;
                }
                this.field_l = stackIn_27_1;
              }
              StartupLogoMesh.field_L = 255;
              ProxyAuthenticationRequiredException.field_c = 0;
              if (var4 == 0) {
                return;
              }
            }
            if (param1 == 1) {
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "ij.F(" + param0 + ',' + param1 + ')');
        }
    }

    LevelScreen(stellarshard param0) {
        super(10, 64, 576, 196, 28);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_u = -1;
        this.field_t = -5;
        this.field_s = 30;
        this.field_r = -1;
        this.field_p = 0;
        try {
          ChatMessage.field_f = new int[10];
          StartupLogoMesh.field_L = 255;
          ProxyAuthenticationRequiredException.field_c = 0;
          this.field_l = 0;
          if (!DualLinkDequeIterator.field_i &&
            DropTargetWidgetContainer.field_A <= 1) {
            this.field_l = 1;
          }
          ArchiveLoadStep.field_h = param0;
          if (ReflectionCheckQueue.field_d) {
            this.field_l = 9;
            ProxyAuthenticationRequiredException.field_c = 3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_13_0 = runtimeException;
          stackIn_13_1 = new StringBuilder().append("ij.<init>(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void drawMenuRow(boolean param0, int param1, int param2, int param3) {
        int stackIn_120_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = stellarshard.field_B;
        try {
          if (param1 != -9) {
            return;
          }
          if (DualLinkDequeIterator.field_i &&
            0 < param2) {
            boolean decompiledSharedTail0 = (param2 == 1);
            if (!decompiledSharedTail0) {
              param3 = param3 - this.field_a;
              decompiledSharedTail0 = (var6 != 0);
            }
            if (decompiledSharedTail0) {
              param3 = param3 + this.field_a * 3;
              if (0 < PendingClientRecord.field_k) {
                param3 = param3 + this.field_a;
              }
            }
          }
          if (ProxyAuthenticationRequiredException.field_c == 0) {
            var5_int = 5883647;
            if (param2 == 0) {
              if (DisplayMode.entities[0] != null &&
                DisplayMode.entities[0].kind == -1) {
                DebouncedFieldValidator.drawCenteredGameStatusBanner(AccountUiStep.field_c, param2, -1, false, 320, var5_int, param3);
                if (var6 == 0) {
                  return;
                }
              }
              if (1 >= DropTargetWidgetContainer.field_A) {
                return;
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner(IconCheckboxRenderer.field_c + GameTickState.level, param2, -1, false, 320, var5_int, param3);
              if (var6 == 0) {
                return;
              }
            }
            if (1 == param2) {
              if (null != DisplayMode.entities[0] &&
                -1 == DisplayMode.entities[0].kind) {
                DebouncedFieldValidator.drawCenteredGameStatusBanner(AgeValidator.field_n, param2, -1, false, 320, var5_int, param3);
                if (var6 == 0) {
                  return;
                }
              }
              if (DropTargetWidgetContainer.field_A > 1) {
                DebouncedFieldValidator.drawCenteredGameStatusBanner(PcmOutputWorker.field_f, param2, -1, false, 320, var5_int, param3);
                BufferedSocket.field_k[0].draw(316, param3 + 3);
                BufferedSocket.field_k[2].draw(418, 3 + param3);
                BufferedSocket.field_k[1].draw(-3 + ((100 * GameTickState.level - 100) / (-1 + DropTargetWidgetContainer.field_A) + 320), 3 + param3);
                if (var6 == 0) {
                  return;
                }
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner(DiskCacheWorker.field_b, param2, -1, false, 320, var5_int, param3);
              if (var6 == 0) {
                return;
              }
            }
            if (3 == param2) {
              if (!MouseWheelInput.field_e) {
                DebouncedFieldValidator.drawCenteredGameStatusBanner(MenuAndResultText.field_d, param2, -1, false, 320, var5_int, param3);
                if (var6 == 0) {
                  return;
                }
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner(HighscoreResponseHandler.field_b, param2, -1, false, 320, var5_int, param3);
              BufferedSocket.field_k[0].draw(316, 2 + param3);
              BufferedSocket.field_k[2].draw(418, 2 + param3);
              BufferedSocket.field_k[1].draw(320 + SessionInputState.field_h - 3, 2 + param3);
              if (var6 == 0) {
                return;
              }
            }
            if (param2 != 4) {
              if (param2 != 5) {
                if (param2 == 2) {
                  DebouncedFieldValidator.drawCenteredGameStatusBanner(InteractiveWidget.field_C, param2, -1, false, 320, var5_int, param3);
                  if (var6 == 0) {
                    return;
                  }
                }
                if (param2 != 6) {
                  if (param2 != 7) {
                    if (param2 != 8) {
                      return;
                    }
                    if (DualLinkDequeIterator.field_i) {
                      return;
                    }
                    DebouncedFieldValidator.drawCenteredGameStatusBanner(PasswordFieldRenderer.field_x, param2, -1, false, 320, var5_int, param3);
                    if (var6 == 0) {
                      return;
                    }
                  }
                  if (DualLinkDequeIterator.field_i) {
                    return;
                  }
                  DebouncedFieldValidator.drawCenteredGameStatusBanner(SocketConnector.field_b, param2, -1, false, 320, var5_int, param3);
                  if (var6 == 0) {
                    return;
                  }
                }
                if (DualLinkDequeIterator.field_i) {
                  return;
                }
                DebouncedFieldValidator.drawCenteredGameStatusBanner(PendingRankingListRequest.field_r, param2, -1, false, 320, var5_int, param3);
                if (var6 == 0) {
                  return;
                }
              }
              if (DualLinkDequeIterator.field_i &&
                PendingClientRecord.field_k <= 0) {
                return;
              }
              if (DualLinkDequeIterator.field_e == null) {
                if (!ArchiveIndex.isPlatformFullscreenAvailable(DebouncedFieldValidator.field_d, (byte) -119)) {
                  stackIn_120_0 = (param0) ? 16777215 : 8421504;
                  var5_int = stackIn_120_0;
                }
                DebouncedFieldValidator.drawCenteredGameStatusBanner(MenuAndResultText.field_a, param2, -1, false, 320, var5_int, param3);
                if (var6 == 0) {
                  return;
                }
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner(MenuAndResultText.field_a, param2, -1, false, 320, var5_int, param3);
              if (var6 == 0) {
                return;
              }
            }
            if (DialogMessagePane.field_L != null) {
              DebouncedFieldValidator.drawCenteredGameStatusBanner(MouseWheelInput.field_f, param2, -1, false, 320, var5_int, param3);
              BufferedSocket.field_k[0].draw(316, 2 + param3);
              BufferedSocket.field_k[2].draw(418, param3 + 2);
              BufferedSocket.field_k[1].draw(IterableNodeHashTable.field_c + 317, 2 + param3);
              if (var6 == 0) {
                return;
              }
            }
            DebouncedFieldValidator.drawCenteredGameStatusBanner(NanoFrameTimer.field_f, param2, -1, false, 320, var5_int, param3);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var5), "ij.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void increaseMenuSetting(boolean param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = stellarshard.field_B;
        try {
          if (!param0) {
            this.field_p = -111;
          }
          if (param1 == 1 &&
            !DualLinkDequeIterator.field_i &&
            DropTargetWidgetContainer.field_A > 1 &&
            ProxyAuthenticationRequiredException.field_c == 0) {
            GameTickState.level = GameTickState.level + 1;
            if (GameTickState.level <= DropTargetWidgetContainer.field_A) {
              return;
            }
            GameTickState.level = DropTargetWidgetContainer.field_A;
            if (var4 == 0) {
              return;
            }
          }
          if (param1 != 3) {
            if (param1 != 4) {
              return;
            }
            IterableNodeHashTable.field_c = IterableNodeHashTable.field_c + 12;
            if (IterableNodeHashTable.field_c > 100) {
              IterableNodeHashTable.field_c = 100;
            }
            if (null == DialogMessagePane.field_L) {
              DialogMessagePane.field_L = MouseWheelInput.field_c;
              ChatMessage.field_o.addListener(DialogMessagePane.field_L);
            }
            if (DialogMessagePane.field_L == null) {
              return;
            }
            DialogMessagePane.field_L.setMasterVolume(IterableNodeHashTable.field_c / 2);
            if (var4 == 0) {
              return;
            }
          }
          SessionInputState.field_h = SessionInputState.field_h + 12;
          MouseWheelInput.field_e = true;
          if (SessionInputState.field_h > 100) {
            SessionInputState.field_h = 100;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "ij.A(" + param0 + ',' + param1 + ')');
        }
    }

    private final void handleSelectedMenuRowShortcut(int param0, int param1) {
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = stellarshard.field_B;
        try {
          if (param1 != -3) {
            this.handleSelectedMenuRowShortcut(-34, 99);
          }
          if (SectorCacheStore.field_f != 96 ||
            param0 != 8 &&
            ProxyAuthenticationRequiredException.field_c == 2) {
            if (97 == SectorCacheStore.field_f && (param0 == 8 ||
              ProxyAuthenticationRequiredException.field_c != 2)) {
              WidgetStyleProperties.field_X = WidgetStyleProperties.field_X + 1;
              if (WidgetStyleProperties.field_X >= 3) {
                WidgetStyleProperties.field_X = WidgetStyleProperties.field_X - 3;
              }
              this.increaseMenuSetting(true, param0);
              if (var4 == 0) {
                return;
              }
            }
            if (SectorCacheStore.field_f != 84 &&
              83 != SectorCacheStore.field_f) {
              return;
            }
            this.activateMenuRow(param1 ^ -427, param0);
            if (var4 == 0) {
              return;
            }
          }
          WidgetStyleProperties.field_X = WidgetStyleProperties.field_X - 1;
          if (WidgetStyleProperties.field_X < 0) {
            WidgetStyleProperties.field_X = WidgetStyleProperties.field_X + 3;
          }
          this.handleSecondaryMenuAction(param0, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "ij.D(" + param0 + ',' + param1 + ')');
        }
    }

    private final boolean drawInteractiveMenuLabel(int param0, int param1, boolean param2, int param3, boolean param4, String param5, int param6) {
        RuntimeException stackIn_45_0 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        try {
          var8_int = FaceNormal.field_f.stringWidth(param5);
          param3 += 4;
          param0 = param0 + var8_int / 2;
          if (StartupUiState.field_e > (-4 - var8_int + param0) &&
            param0 >= StartupUiState.field_e &&
            param3 - FaceNormal.field_f.field_N < KeyHandler.field_a &&
            KeyHandler.field_a <= param3 &&
            param4) {
            if (param6 != 5883647) {
              param6 = 16748431;
              if (stellarshard.field_B != 0) {
                param6 = 16777215;
              }
            } else {
              param6 = 16777215;
            }
          }
          if (param2) {
            param6 = 16777215;
          }
          FaceNormal.field_f.drawRightAligned(param5, param0 - 2, param1 + param3, param6, -1);
          if (param6 == 16777215 &&
            0 != ArchiveNetworkClient.field_n &&
            param4) {
            return true;
          }
          if (param6 == 16777215 &&
            WidgetStyleProperties.field_jb[84] &&
            param2) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_45_0 = var8;
          stackIn_45_1 = new StringBuilder().append("ij.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_45_0), ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',').append(param6).append(')').toString());
        }
    }

    final static MusicTrackDefinition loadTrackerModuleByName(int param0, SoundCache param1, String param2, ResourceArchive param3, String param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        MusicTrackDefinition stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = param3.getGroupIdByName(param4, (byte) -118);
          if (param0 != 576) {
            LevelScreen.loadTrackerModuleByName(-91, (SoundCache) null, (String) null, (ResourceArchive) null, (String) null);
          }
          var6 = param3.getFileIdByName(var5_int, param2, (byte) -11);
          stackIn_4_0 = LocalizedTextAndPacketSupport.loadTrackerModuleById(var5_int, 24325, var6, param3, param1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ij.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final void drawMenu(byte param0) {
        int incrementValue$0 = 0;
        BinaryBitmapFont stackIn_104_0 = null;
        boolean stackIn_105_1 = false;
        boolean stackIn_109_2 = false;
        boolean stackIn_113_3 = false;
        int stackIn_116_1 = 0;
        int stackIn_116_2 = 0;
        boolean stackIn_117_3 = false;
        BinaryBitmapFont stackIn_126_0 = null;
        boolean stackIn_127_1 = false;
        boolean stackIn_131_2 = false;
        int stackIn_134_3;
        boolean stackIn_135_4 = false;
        int stackIn_138_1 = 0;
        int stackIn_138_2 = 0;
        boolean stackIn_139_3 = false;
        BinaryBitmapFont stackIn_145_0 = null;
        boolean stackIn_146_1 = false;
        boolean stackIn_150_2 = false;
        int stackIn_153_3;
        boolean stackIn_154_4;
        int stackIn_156_0 = 0;
        int stackIn_156_1 = 0;
        int stackIn_196_0 = 0;
        int stackIn_197_0 = 0;
        BinaryBitmapFont stackIn_255_0;
        String stackIn_255_1;
        int stackIn_255_2;
        int stackIn_255_3;
        int stackIn_256_4 = 0;
        int stackIn_289_0 = 0;
        int stackIn_407_0 = 0;
        int stackIn_407_1 = 0;
        RuntimeException decompiledCaughtException = null;
        double var2_double = 0.0;
        int var2_int = 0;
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        String var3_ref_String = null;
        int var3 = 0;
        String[] var3_ref_String__ = null;
        double var4_double = 0.0;
        int var4 = 0;
        long[] var4_ref_long__ = null;
        String var5_ref_String = null;
        int[] var5_ref_int__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        PendingHighscoreSubmission var8_ref_nf = null;
        int var9 = 0;
        MeshData var10_ref_pa = null;
        int var10 = 0;
        int var11 = 0;
        int var12_int = 0;
        Object var12 = null;
        PerspectiveModel var13_ref_bj = null;
        int var13 = 0;
        int var14 = 0;
        String var5_ref_StringLifetime1;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var2_intLifetime3;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var4Lifetime1;
        int var4Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10Lifetime1;
        int var2_intLifetime1Lifetime1;
        int var3Lifetime1Lifetime1;
        int var3Lifetime1Lifetime2;
        int var3Lifetime1Lifetime3;
        int var3Lifetime1Lifetime4;
        var14 = stellarshard.field_B;
        try {
          if (ProxyAuthenticationRequiredException.field_c == 8) {
            SocketArchiveNetworkClient.drawMembershipBenefitsScreen((byte) 57);
          }
          boolean decompiledFrameRemainder3 = true;
          if (ProxyAuthenticationRequiredException.field_c == 6) {
            UiWidget.initializeStandaloneLoginFlow((byte) -94);
            ProxyAuthenticationRequiredException.field_c = 7;
            decompiledFrameRemainder3 = (var14 != 0);
          }
          if ((decompiledFrameRemainder3) &&
            (ProxyAuthenticationRequiredException.field_c == 7)) {
            if (DualLinkNode.isStandaloneMode(-1)) {
              StartupLogoMesh.field_L = 255;
              ProxyAuthenticationRequiredException.field_c = RadialSelectorWidget.field_O;
              decompiledFrameRemainder3 = (var14 != 0);
            }
            if (decompiledFrameRemainder3) {
              MouseHandler.field_g = StartupAndAchievementQueries.queueAchievementQuery(-5094, 4);
              ProxyAuthenticationRequiredException.field_c = MatchingFieldValidator.field_p;
              if (ProxyAuthenticationRequiredException.field_c == 4) {
                PcmOutputWorker.queueStoredAchievementUnlocksAndProgressQuery((byte) -125);
                MeshFaceMaterial.queueSingleValueProgressQuery(-94);
                ArchiveLoadStep.field_h.requestScoreSubmission(param0 + 42, MembershipOfferArtwork.field_c);
                ReflectionCheckQueue.field_d = false;
                if (ProxyAuthenticationRequiredException.field_a > 0) {
                  ReflectionCheckQueue.field_d = true;
                }
                TooltipUpdater.field_a = TooltipUpdater.field_a + MembershipOfferArtwork.field_c;
                MembershipOfferArtwork.field_c = 0;
              }
            }
          }
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameRemainder2 = true;
          if ((ProxyAuthenticationRequiredException.field_c != 5) &&
            (decompiledFrameRemainder2 = (ProxyAuthenticationRequiredException.field_c == 4))) {
            if (this.field_t < 0) {
              return;
            }
            var8 = this.field_t;
            var9 = 0;
            while (var9 <= 50) {
              var2_double = 3.141592653589793 * (double)var9 / 25.0;
              stackIn_156_0 = -26;
              stackIn_156_1 = ~var9;
              if (var14 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
              if (stackIn_156_0 == stackIn_156_1) {
                var10_ref_pa = new MeshData(MeshDepthBuckets.field_b, false, false, false, false);
                this.field_q = this.field_q + 1;
                if (this.field_q > 256) {
                  this.field_q = this.field_q - 256;
                }
                var11 = (int)(Math.cos((double)this.field_q * 3.141592653589793 / 128.0) * 65536.0);
                var12_int = (int)(65536.0 * Math.sin(3.141592653589793 * (double)this.field_q / 128.0));
                var10_ref_pa.transformVertices(new int[]{0, 0, 0, -65536, 0, 0, 0, -65536, 0, 0, 0, 65536});
                var10_ref_pa.transformVertices(new int[]{0, 0, 0, 65536, 0, 0, 0, 0, -65536, 0, 65536, 0});
                var10_ref_pa.transformVertices(new int[]{0, 0, 0, 65536, 0, 0, 0, var11, -var12_int, 0, var12_int, var11});
                var10_ref_pa.transformVertices(new int[]{0, 0, 0, var11, 0, -var12_int, 0, 65536, 0, var12_int, 0, var11});
                var10_ref_pa.transformVertices(new int[]{0, 0, 0, var11, -var12_int, 0, var12_int, var11, 0, 0, 0, 65536});
                var13_ref_bj = var10_ref_pa.createModel(32, 346, 50, 50, -50);
                var13_ref_bj.drawPerspective(0, 0, 0, 0, 0, 0, 1000, -1L);
                RichTextLayout.field_h.setAsRasterTarget((byte) -107);
              }
              var4_double = (double)(var9 + 1) * 3.141592653589793 / 25.0;
              var6 = (int)(128.0 * Math.cos(var2_double));
              Math.cos(var4_double);
              var7 = (int)(Math.sin(var2_double) * -64.0);
              Math.sin(var4_double);
              if (var8 > 0) {
                if (var8 > var9 &&
                  Bzip2State.field_t <= var9) {
                  SoftwareRasterizer.addRadialGlow(var6 + 320 << 4, 240 + var7 << 4, 256, 255 * var9 / var8, ModalDialogHost.field_I);
                } else if (var8 == var9) {
                  SoftwareRasterizer.addRadialGlow(320 + var6 << 4, 240 + var7 << 4, 256, var9 * 255 / var8, ModalDialogHost.field_B);
                } else {
                  SoftwareRasterizer.addRadialGlow(var6 + 320 << 4, var7 + 240 << 4, 128, 64, ModalDialogHost.field_I);
                }
                var6 = var6 * 9 / 10;
                var7 = 9 * var7 / 10;
                if (var8 > var9 &&
                  Bzip2State.field_t <= var9) {
                  SoftwareRasterizer.addRadialGlow(var6 + 320 << 4, 240 + var7 << 4, 192, var9 * 255 / var8, ModalDialogHost.field_I);
                }
                if (var9 == var8) {
                  SoftwareRasterizer.addRadialGlow(320 + var6 << 4, var7 + 240 << 4, 192, 255 * var9 / var8, ModalDialogHost.field_B);
                }
                var7 = 9 * var7 / 10;
                var6 = 9 * var6 / 10;
                if (var8 > var9 &&
                  var9 >= Bzip2State.field_t) {
                  SoftwareRasterizer.addRadialGlow(320 + var6 << 4, 240 + var7 << 4, 128, var9 * 255 / var8, ModalDialogHost.field_I);
                }
                if (~var9 == ~var8) {
                  SoftwareRasterizer.addRadialGlow(320 + var6 << 4, var7 + 240 << 4, 128, 255 * var9 / var8, ModalDialogHost.field_B);
                }
                var6 = 9 * var6 / 10;
                var7 = 9 * var7 / 10;
                if (var8 > var9 &&
                  Bzip2State.field_t <= var9) {
                  SoftwareRasterizer.addRadialGlow(var6 + 320 << 4, 240 + var7 << 4, 64, var9 * 255 / var8, ModalDialogHost.field_I);
                }
                if (~var8 == ~var9) {
                  SoftwareRasterizer.addRadialGlow(var6 + 320 << 4, 240 + var7 << 4, 64, 255 * var9 / var8, ModalDialogHost.field_B);
                }
              }
              var9++;
            }
            if (decompiledFrameCompleted1) {
              var2_int = 5883647;
              if (0 >= ProxyAuthenticationRequiredException.field_a) {
                DebouncedFieldValidator.drawCenteredGameStatusBanner(AccountUiStep.field_c, 8, -1, false, 320, var2_int, 415);
                if (var14 != 0) {
                  DebouncedFieldValidator.drawCenteredGameStatusBanner(AccountUiStep.field_c, 8, -1, false, 320, var2_int, 415);
                }
              } else {
                DebouncedFieldValidator.drawCenteredGameStatusBanner(AccountUiStep.field_c, 8, -1, false, 320, var2_int, 415);
              }
              var3_ref_String = GameConnectionSetup.field_d + GameTickState.level + CachedArchiveSource.field_l + GamePacketState.field_a;
              FaceNormal.field_f.drawParagraph(var3_ref_String, -1, 260, 640, 180, 0, -1, 1, 1, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var3_ref_String, 1, 260, 640, 180, 0, -1, 1, 1, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var3_ref_String, 0, 259, 640, 180, 0, -1, 1, 1, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var3_ref_String, 0, 261, 640, 180, 0, -1, 1, 1, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var3_ref_String, 0, 260, 640, 180, 10742263, -1, 1, 1, FaceNormal.field_f.field_N);
              decompiledFrameRemainder2 = (var14 != 0);
            }
          }
          if ((decompiledFrameRemainder2) &&
            (decompiledFrameCompleted1)) {
            var2 = GameFontResources.field_a;
            var3 = var2.field_N + 200;
            var4 = 4 + (var2.field_x + var2.field_r);
            SoftwareRasterizer.fillRectangleAlpha(112, 190, 416, 20 + 5 * var4 + 60, 0, 192);
            NineSliceRenderer.drawNineSliceFrame(-6313, 103, 183, RadialSelectorWidget.field_P, 434, 80 + var4 * 5 + 14);
            var2.drawCentred(GameFontResources.field_b, 320, var3, 10742263, -1);
            stackIn_104_0 = var2;
            stackIn_105_1 = !(ResourceDataSupport.field_a.isEmpty(0));
            stackIn_109_2 = (ProxyAuthenticationRequiredException.field_a != 0);
            stackIn_113_3 = (0 != MembershipOfferArtwork.field_c);
            ((BinaryBitmapFont) (Object) stackIn_104_0).drawCentred(MenuAndResultText.getSaveResultsRequirementLine(stackIn_105_1, stackIn_109_2, stackIn_113_3, 0), 320, var4 + var3, 10742263, -1);
            stackIn_116_1 = 320;
            stackIn_116_2 = -4;
            stackIn_117_3 = (StrongObjectCacheEntry.field_F == 0);
            if (this.drawInteractiveMenuLabel(stackIn_116_1, stackIn_116_2, stackIn_117_3, var4 * 3 + var3, AsyncUrlDownload.field_e, ContentTransitionDialog.field_T, 5883647) &&
              StartupLogoMesh.field_L <= 0) {
              LoginIdentifier.beginMenuScreenTransition(5, 4, -122);
            }
            stackIn_126_0 = var2;
            stackIn_127_1 = (MembershipOfferArtwork.field_c != 0);
            stackIn_131_2 = !(ResourceDataSupport.field_a.isEmpty(0));
            stackIn_134_3 = -72;
            stackIn_135_4 = (ProxyAuthenticationRequiredException.field_a != 0);
            ((BinaryBitmapFont) (Object) stackIn_126_0).drawCentred(LoginInterfaceSupport.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_127_1, stackIn_131_2, stackIn_134_3, stackIn_135_4), 320, 30 + (3 * var4 + var3), 10742263, -1);
            stackIn_138_1 = 320;
            stackIn_138_2 = param0 ^ -87;
            stackIn_139_3 = (StrongObjectCacheEntry.field_F == 1);
            if (this.drawInteractiveMenuLabel(stackIn_138_1, stackIn_138_2, stackIn_139_3, 30 + var4 / 2 + (var3 + 4 * var4), AsyncUrlDownload.field_e, GameConnectionSetup.field_b, 5883647)) {
              ReflectionCheckQueue.field_d = false;
              ProxyAuthenticationRequiredException.field_a = 0;
              GamePacketState.field_a = 0;
              PendingRankingListRequest.resetGameTabSelection(true, 713);
              GamePacketState.field_c.clear((byte) -8);
              ResourceDataSupport.field_a.clear((byte) -8);
              GameTickState.level = 0;
              StartupLogoMesh.field_L = 255;
              ProxyAuthenticationRequiredException.field_c = 8;
            }
            stackIn_145_0 = var2;
            stackIn_146_1 = (0 != MembershipOfferArtwork.field_c);
            stackIn_150_2 = (ProxyAuthenticationRequiredException.field_a != 0);
            stackIn_153_3 = 6;
            stackIn_154_4 = !(ResourceDataSupport.field_a.isEmpty(param0 - 85));
            ((BinaryBitmapFont) (Object) stackIn_145_0).drawCentred(stellarshard.getDiscardResultsSuffix(stackIn_146_1, stackIn_150_2, stackIn_153_3, stackIn_154_4), 320, 4 * var4 + var3 + 60, 10742263, -1);
            SoftwareRasterizer.fillRectangleAlpha(112, 190, 416, 80 + var4 * 5, 16777215, StartupLogoMesh.field_L);
          }
          if (decompiledFrameCompleted1) {
            stackIn_156_0 = ~ProxyAuthenticationRequiredException.field_c;
            stackIn_156_1 = -1;
          }
          if (stackIn_156_0 == stackIn_156_1) {
            this.field_u = -1;
            if (!DualLinkDequeIterator.field_i) {
            }
          }
          if (ProxyAuthenticationRequiredException.field_c == 1) {
            PendingRankingTableRequest.field_l[1].draw(0, 0);
            SoftwareRasterizer.fillRectangleAlpha(12, 96, 616, 336, 0, 192);
            NineSliceRenderer.drawNineSliceFrame(-6313, 3, 89, RadialSelectorWidget.field_P, 634, 343);
            DebouncedFieldValidator.drawCenteredGameStatusBanner(QuickChatParameterType.field_b, 9, -1, false, 320, 5883647, 439);
            var2_intLifetime1 = 84;
            var3Lifetime1 = 104;
            GameFontResources.field_a.drawCentred(MouseHandler.field_a, 320, var3Lifetime1 + 12, 10742263, -1);
            var3Lifetime1 += 14;
            GameFontResources.field_a.drawCentred(AchievementRecorder.field_c, 320, var3Lifetime1 + 12, 10742263, -1);
            var3Lifetime1 += 22;
            GameFontResources.field_a.drawParagraph(ValidatedTextField.field_V, 160, var3Lifetime1 - 6, 416, 32, 10742263, -1, 0, 0, 13);
            TooltipState.field_g[8].draw(var2_intLifetime1, -36 + (var3Lifetime1 + 4));
            var3Lifetime1 += 12;
            var2_intLifetime1 -= 64;
            var4Lifetime1 = var3Lifetime1;
            TooltipState.field_g[0].draw(var2_intLifetime1, var3Lifetime1);
            var3Lifetime1 += 40;
            GameFontResources.field_a.drawString(ModalDialogHost.field_A, var2_intLifetime1 + 68, 12 + var3Lifetime1, 16777215, -1);
            TooltipState.field_g[1].draw(var2_intLifetime1, var3Lifetime1);
            var3Lifetime1 += 40;
            GameFontResources.field_a.drawString(AppletPageLauncher.field_a, var2_intLifetime1 + 68, 12 + var3Lifetime1, 16777215, -1);
            TooltipState.field_g[2].draw(var2_intLifetime1, var3Lifetime1);
            var3Lifetime1 += 40;
            GameFontResources.field_a.drawString(PacketBuffer.field_l, var2_intLifetime1 + 68, var3Lifetime1 + 12, 16777215, -1);
            TooltipState.field_g[3].draw(var2_intLifetime1, var3Lifetime1);
            var3Lifetime1 += 40;
            GameFontResources.field_a.drawString(PendingProgressReply.field_l, 68 + var2_intLifetime1, 12 + var3Lifetime1, 16777215, -1);
            TooltipState.field_g[4].draw(var2_intLifetime1, var3Lifetime1);
            var3Lifetime1 += 40;
            GameFontResources.field_a.drawString(AccountDialogInput.field_e, var2_intLifetime1 + 68, var3Lifetime1 + 12, 16777215, -1);
            var2_intLifetime1 += 192;
            var3Lifetime1Lifetime1 = var4Lifetime1;
            TooltipState.field_g[5].draw(var2_intLifetime1, var3Lifetime1Lifetime1);
            var3Lifetime1Lifetime1 += 40;
            GameFontResources.field_a.drawString(SocketConnector.field_f, 68 + var2_intLifetime1, var3Lifetime1Lifetime1 + 12, 16777215, -1);
            TooltipState.field_g[6].draw(var2_intLifetime1, var3Lifetime1Lifetime1);
            var3Lifetime1Lifetime1 += 40;
            GameFontResources.field_a.drawString(PcmResampler.field_h, 68 + var2_intLifetime1, 12 + var3Lifetime1Lifetime1, 16777215, -1);
            TooltipState.field_g[7].draw(var2_intLifetime1, var3Lifetime1Lifetime1);
            var3Lifetime1Lifetime1 += 40;
            GameFontResources.field_a.drawString(WhirlpoolHasher.field_e, var2_intLifetime1 + 68, 12 + var3Lifetime1Lifetime1, 16777215, -1);
            TooltipState.field_g[9].draw(var2_intLifetime1, var3Lifetime1Lifetime1);
            var3Lifetime1Lifetime1 += 40;
            GameFontResources.field_a.drawString(MembershipOfferArtwork.field_b, 68 + var2_intLifetime1, var3Lifetime1Lifetime1 + 12, 16777215, -1);
            TooltipState.field_g[10].draw(var2_intLifetime1, var3Lifetime1Lifetime1);
            var3Lifetime1Lifetime1 += 40;
            GameFontResources.field_a.drawString(CipheredBitPacketBuffer.field_x, var2_intLifetime1 + 68, 12 + var3Lifetime1Lifetime1, 16777215, -1);
            var2_intLifetime1 += 192;
            var3Lifetime1Lifetime2 = var4Lifetime1;
            TooltipState.field_g[11].draw(var2_intLifetime1, var3Lifetime1Lifetime2);
            var3Lifetime1Lifetime2 += 40;
            GameFontResources.field_a.drawString(IndexedSpriteLoader.field_c, var2_intLifetime1 + 68, 12 + var3Lifetime1Lifetime2, 16777215, -1);
            TooltipState.field_g[12].draw(var2_intLifetime1, var3Lifetime1Lifetime2);
            var3Lifetime1Lifetime2 += 40;
            GameFontResources.field_a.drawString(ClientException.field_e, var2_intLifetime1 + 68, var3Lifetime1Lifetime2 + 12, 16777215, -1);
            TooltipState.field_g[13].draw(var2_intLifetime1, var3Lifetime1Lifetime2);
            var3Lifetime1Lifetime2 += 40;
            GameFontResources.field_a.drawString(SliderWidget.field_O, 68 + var2_intLifetime1, var3Lifetime1Lifetime2 + 12, 16777215, -1);
            TooltipState.field_g[14].draw(var2_intLifetime1, var3Lifetime1Lifetime2);
            var3Lifetime1Lifetime2 += 40;
            GameFontResources.field_a.drawString(TextHotspotBounds.field_k, var2_intLifetime1 + 68, var3Lifetime1Lifetime2 + 12, 16777215, -1);
            TooltipState.field_g[15].draw(var2_intLifetime1, var3Lifetime1Lifetime2);
            var3Lifetime1Lifetime2 += 40;
            GameFontResources.field_a.drawString(AccountPasswordRules.field_b, 68 + var2_intLifetime1, 12 + var3Lifetime1Lifetime2, 16777215, -1);
            var2_intLifetime1 += 144;
            var3Lifetime1Lifetime3 = var4Lifetime1;
            var3Lifetime1Lifetime4 = 400;
            var2_intLifetime1Lifetime1 = 320;
            var5_ref_String = SliderWidget.field_N;
            GameFontResources.field_a.drawCentred(var5_ref_String, 1 + var2_intLifetime1Lifetime1, var3Lifetime1Lifetime4, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_String, var2_intLifetime1Lifetime1 - 1, var3Lifetime1Lifetime4, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_String, var2_intLifetime1Lifetime1, var3Lifetime1Lifetime4 + 1, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_String, var2_intLifetime1Lifetime1, var3Lifetime1Lifetime4 - 1, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_String, var2_intLifetime1Lifetime1, var3Lifetime1Lifetime4, 16777215, -1);
            var5_ref_StringLifetime1 = FlightControlTextAndShipSprites.field_e;
            var3Lifetime1Lifetime4 += 16;
            GameFontResources.field_a.drawCentred(var5_ref_StringLifetime1, 1 + var2_intLifetime1Lifetime1, var3Lifetime1Lifetime4, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_StringLifetime1, var2_intLifetime1Lifetime1 - 1, var3Lifetime1Lifetime4, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_StringLifetime1, var2_intLifetime1Lifetime1, 1 + var3Lifetime1Lifetime4, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_StringLifetime1, var2_intLifetime1Lifetime1, var3Lifetime1Lifetime4 - 1, 0, -1);
            GameFontResources.field_a.drawCentred(var5_ref_StringLifetime1, var2_intLifetime1Lifetime1, var3Lifetime1Lifetime4, 16777215, -1);
            SoftwareRasterizer.fillRectangleAlpha(12, 96, 616, 336, 16777215, StartupLogoMesh.field_L);
          }
          boolean decompiledFrameCompleted0 = true;
          if (ProxyAuthenticationRequiredException.field_c == 2) {
            boolean decompiledFrameRemainder1 = true;
            PendingRankingTableRequest.field_l[0].draw(0, 0);
            SoftwareRasterizer.fillRectangleAlpha(128, 105, 384, 295, 0, 192);
            NineSliceRenderer.drawNineSliceFrame(-6313, 119, 98, RadialSelectorWidget.field_P, 402, 302);
            DebouncedFieldValidator.drawCenteredGameStatusBanner(QuickChatParameterType.field_b, 9, -1, false, 320, 5883647, 439);
            if (DualLinkNode.isStandaloneMode(-1)) {
              GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 320, 159, 0, -1);
              GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 320, 161, 0, -1);
              GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 319, 160, 0, -1);
              GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 321, 160, 0, -1);
              GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 320, 160, 16777215, -1);
              if (DualLinkNode.isStandaloneMode(param0 ^ -86)) {
                GameFontResources.field_a.drawParagraph(AchievementRecorder.field_e, 220, 192, 200, 200, 16777215, 0, 1, 0, GameFontResources.field_a.field_N);
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner(ContentTransitionDialog.field_T, 8, -1, false, 320, 5883647, 411);
              decompiledFrameRemainder1 = (var14 != 0);
            }
            if (decompiledFrameRemainder1) {
              if (ClientInputTiming.field_d == null) {
                ClientInputTiming.field_d = AccountNameValidationResult.getOrRequestRankingTable(3, 10, 1, 17, 5);
              }
              boolean decompiledFrameRemainder0 = true;
              if (!ClientInputTiming.field_d.field_s) {
                GameFontResources.field_a.drawCentred(QuickChatPhraseLoader.field_g, 320, 159, 0, -1);
                GameFontResources.field_a.drawCentred(QuickChatPhraseLoader.field_g, 320, 161, 0, -1);
                GameFontResources.field_a.drawCentred(QuickChatPhraseLoader.field_g, 319, 160, 0, -1);
                GameFontResources.field_a.drawCentred(QuickChatPhraseLoader.field_g, 321, 160, 0, -1);
                GameFontResources.field_a.drawCentred(QuickChatPhraseLoader.field_g, 320, 160, 16777215, -1);
                decompiledFrameRemainder0 = (var14 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (ClientInputTiming.field_d.field_u == null) {
                  GameFontResources.field_a.drawCentred(MenuRowController.field_d, 320, 159, 0, -1);
                  GameFontResources.field_a.drawCentred(MenuRowController.field_d, 320, 161, 0, -1);
                  GameFontResources.field_a.drawCentred(MenuRowController.field_d, 319, 160, 0, -1);
                  GameFontResources.field_a.drawCentred(MenuRowController.field_d, 321, 160, 0, -1);
                  GameFontResources.field_a.drawCentred(MenuRowController.field_d, 320, 160, 16777215, -1);
                  decompiledFrameRemainder0 = (var14 != 0);
                }
                if (decompiledFrameRemainder0) {
                  var3_ref_String__ = ClientInputTiming.field_d.field_u[WidgetStyleProperties.field_X];
                  var4_ref_long__ = ClientInputTiming.field_d.field_w[WidgetStyleProperties.field_X];
                  var5_ref_int__ = ClientInputTiming.field_d.field_o[WidgetStyleProperties.field_X];
                  var6Lifetime1 = 0;
                  var7Lifetime1 = 0;
                  var8_ref_nf = ClientRecordNode.field_u;
                  var9Lifetime1 = 123;
                  var10 = 0;
                  while (true) {
                    boolean decompiledFrameRemainder4 = true;
                    boolean decompiledFrameRemainder5 = true;
                    if (var6Lifetime1 == 0) {
                      stackIn_197_0 = GamePacketState.field_a;
                      decompiledFrameRemainder4 = (var14 == 0);
                      if ((decompiledFrameRemainder4) &&
                        (stackIn_197_0 > 0)) {
                        stackIn_196_0 = 11;
                        decompiledFrameRemainder5 = false;
                      }
                    }
                    if ((decompiledFrameRemainder5) &&
                      (decompiledFrameRemainder4)) {
                      stackIn_196_0 = 10;
                    }
                    if (decompiledFrameRemainder4) {
                      stackIn_197_0 = ~stackIn_196_0;
                    }
                    if (stackIn_197_0 < ~var10) {
                      var2_intLifetime2 = 10742263;
                      if (10 > var10 &&
                        var6Lifetime1 == 0 &&
                        var8_ref_nf != null &&
                        PendingRankingTableRequest.matchesLocalDisplayName(89, var3_ref_String__[var10]) &&
                        var4_ref_long__[var10] == var8_ref_nf.field_k &&
                        ~var5_ref_int__[var10] == ~GamePacketState.field_a) {
                        var6Lifetime1 = 1;
                        var2_intLifetime2 = 16777215;
                      }
                      if (var10 == 10 ||
                        var3_ref_String__[var10] != null) {
                        var7Lifetime1 = 1;
                        var11 = 0;
                        if (var10 < 10) {
                          var11 = var5_ref_int__[var10];
                        }
                        var12 = null;
                        if (10 > var10) {
                          var12 = var3_ref_String__[var10];
                        }
                        var12 = var10 + 1 + "." + (String) (var12);
                        if (var6Lifetime1 == 0 &&
                          var10 == 10 &&
                          0 < GamePacketState.field_a) {
                          var11 = GamePacketState.field_a;
                          var12 = ArchiveProvider.field_b;
                          var2_intLifetime2 = 16777215;
                          var12 = TextFieldRenderer.field_s + (String) (var12);
                        }
                        var13 = 162;
                        GameFontResources.field_a.drawString((String) (var12), var13 + 1, var9Lifetime1 + 16, 0, -1);
                        GameFontResources.field_a.drawString((String) (var12), -1 + var13, var9Lifetime1 + 16, 0, -1);
                        GameFontResources.field_a.drawString((String) (var12), var13, 1 + var9Lifetime1 + 16, 0, -1);
                        GameFontResources.field_a.drawString((String) (var12), var13, -1 + var9Lifetime1 + 16, 0, -1);
                        GameFontResources.field_a.drawString((String) (var12), var13, 16 + var9Lifetime1, var2_intLifetime2, -1);
                        GameFontResources.field_a.drawRightAligned("" + var11, 477, var9Lifetime1 + 16, 0, -1);
                        GameFontResources.field_a.drawRightAligned("" + var11, 479, 16 + var9Lifetime1, 0, -1);
                        GameFontResources.field_a.drawRightAligned("" + var11, 478, var9Lifetime1 - 1 + 16, 0, -1);
                        GameFontResources.field_a.drawRightAligned("" + var11, 478, var9Lifetime1 + 1 + 16, 0, -1);
                        GameFontResources.field_a.drawRightAligned("" + var11, 478, var9Lifetime1 + 16, var2_intLifetime2, -1);
                      }
                      var9Lifetime1 += 20;
                      var10++;
                      if (var14 == 0) {
                        continue;
                      }
                    }
                    break;
                  }
                  if (var7Lifetime1 == 0) {
                    GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 320, 159, 0, -1);
                    GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 320, 161, 0, -1);
                    GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 319, 160, 0, -1);
                    GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 321, 160, 0, -1);
                    GameFontResources.field_a.drawCentred(RichTextLayout.field_p, 320, 160, 16777215, -1);
                  }
                  SoftwareRasterizer.setClip(129, 0, 511, 479);
                  GameFontResources.field_a.drawCentred(RegistrationAgreementPane.field_C, 320 - IndexedSpriteSheetLoader.field_c, 366, 0, -1);
                  GameFontResources.field_a.drawCentred(RegistrationAgreementPane.field_C, -IndexedSpriteSheetLoader.field_c + 320, 368, 0, -1);
                  GameFontResources.field_a.drawCentred(RegistrationAgreementPane.field_C, 319 - IndexedSpriteSheetLoader.field_c, 367, 0, -1);
                  GameFontResources.field_a.drawCentred(RegistrationAgreementPane.field_C, -IndexedSpriteSheetLoader.field_c + 321, 367, 0, -1);
                  GameFontResources.field_a.drawCentred(RegistrationAgreementPane.field_C, 320 - IndexedSpriteSheetLoader.field_c, 367, 16777215, -1);
                  SoftwareRasterizer.resetClip();
                }
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner("                                                ", 8, -1, false, 320, 5883647, 411);
              var3Lifetime2 = -1;
              while (var3Lifetime2 <= 1) {
                FaceNormal.field_f.drawCentred(QuickChatPhrase.field_w[1 + var3Lifetime2], 192 * var3Lifetime2 + 319, 435, 0, 0);
                FaceNormal.field_f.drawCentred(QuickChatPhrase.field_w[1 + var3Lifetime2], 320 + 192 * var3Lifetime2, 434, 0, 0);
                if (var14 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                stackIn_255_0 = FaceNormal.field_f;
                stackIn_255_1 = QuickChatPhrase.field_w[var3Lifetime2 + 1];
                stackIn_255_2 = 192 * var3Lifetime2 + 320;
                stackIn_255_3 = 435;
                if (~var3Lifetime2 == ~(WidgetStyleProperties.field_X - 1)) {
                  stackIn_256_4 = 16777215;
                } else {
                  stackIn_256_4 = 5883647;
                }
                ((BinaryBitmapFont) (Object) stackIn_255_0).drawCentred(stackIn_255_1, stackIn_255_2, stackIn_255_3, stackIn_256_4, -1);
                var3Lifetime2++;
              }
            }
            if (decompiledFrameCompleted0) {
              SoftwareRasterizer.fillRectangleAlpha(128, 105, 384, 295, 16777215, StartupLogoMesh.field_L);
            }
          }
          if (ProxyAuthenticationRequiredException.field_c == 3) {
            this.field_r = -1;
            SoftwareRasterizer.fillRectangleAlpha(108, 112, 424, 296, 0, 192);
            NineSliceRenderer.drawNineSliceFrame(-6313, 99, 105, RadialSelectorWidget.field_P, 442, 303);
            SoftwareRasterizer.drawRoundedRectangleOutline(175, 129, 282, 82, 4, 2387345);
            boolean decompiledSharedTail0 = (3 == CheckboxRenderer.field_d);
            if (!decompiledSharedTail0) {
              SoftwareRasterizer.drawRoundedRectangleOutline(130, -96 + (GameFontResources.field_a.field_N * 5 / 2 + 321), 380, 132, 4, 2387345);
              decompiledSharedTail0 = (var14 != 0);
            }
            if (decompiledSharedTail0) {
              SoftwareRasterizer.drawRoundedRectangleOutline(126, -98 + (330 + 5 * GameFontResources.field_a.field_N / 2) - 7, 388, 132, 4, 2387345);
            }
            if (ReflectionCheckQueue.field_d) {
              PendingRankingTableRequest.field_l[3].draw(0, 0);
              if (var14 != 0) {
                PendingRankingTableRequest.field_l[2].draw(0, 0);
              }
            } else {
              PendingRankingTableRequest.field_l[2].draw(0, 0);
            }
            DebouncedFieldValidator.drawCenteredGameStatusBanner(QuickChatParameterType.field_b, 9, -1, false, 320, 5883647, 439);
            if (ReflectionCheckQueue.field_d) {
              DebouncedFieldValidator.drawCenteredGameStatusBanner(PendingRankingListRequest.field_r, 8, -1, false, 320, 5883647, 411);
            }
            if (DualLinkNode.isStandaloneMode(param0 - 86)) {
              DebouncedFieldValidator.drawCenteredGameStatusBanner(ContentTransitionDialog.field_T, 8, -1, false, 320, 5883647, 411);
            }
            var2_intLifetime3 = 180;
            var3Lifetime3 = 134;
            if (ReflectionCheckQueue.field_d) {
              stackIn_289_0 = ProxyAuthenticationRequiredException.field_a;
            } else {
              if (!DualLinkNode.isStandaloneMode(-1)) {
                stackIn_289_0 = ScorePopup.field_d;
              } else {
                stackIn_289_0 = 0;
              }
            }
            var4Lifetime2 = stackIn_289_0;
            var5 = 0;
            var6Lifetime2 = 1;
            var7Lifetime2 = 0;
            while (true) {
              if (NanoFrameTimer.field_e.length > var7Lifetime2) {
                stackIn_407_0 = var7Lifetime2;
                stackIn_407_1 = 13;
                if (var14 == 0) {
                  boolean decompiledFrameRemainder6 = true;
                  if (stackIn_407_0 == stackIn_407_1 &&
                    !SessionInputState.isSessionFlagSet(-12663, 0) &&
                    (var4Lifetime2 & 1 << var7Lifetime2) == 0) {
                    var5++;
                  } else {
                    var8Lifetime1 = 0;
                    if (var2_intLifetime3 <= StartupUiState.field_e &&
                      StartupUiState.field_e <= (32 + var2_intLifetime3) &&
                      KeyHandler.field_a >= var3Lifetime3 &&
                      var3Lifetime3 + 32 >= KeyHandler.field_a) {
                      this.field_r = var7Lifetime2;
                      var8Lifetime1 = 2;
                      if (this.field_u != -1) {
                        SoftwareRasterizer.drawRoundedRectangleOutline(var2_intLifetime3 - 2, -2 + var3Lifetime3, 36, 36, 4, 1193544);
                      }
                    }
                    if (~var7Lifetime2 == ~this.field_u) {
                      var8Lifetime1 = 2;
                      SoftwareRasterizer.drawRoundedRectangleOutline(-3 + var2_intLifetime3, var3Lifetime3 - 3, 38, 38, 4, 2387345);
                    }
                    if (0 == (1 << var7Lifetime2 & var4Lifetime2)) {
                      decompiledFrameRemainder6 = !(ReflectionCheckQueue.field_d);
                      if (decompiledFrameRemainder6) {
                        if (6 == var7Lifetime2 ||
                          var7Lifetime2 == 8 ||
                          !(PendingClientRecord.field_k <= 0)) {
                          HighscorePlayerInfo.field_g.drawDownscaledAreaAveraged(-var8Lifetime1 + var2_intLifetime3, -var8Lifetime1 + var3Lifetime3, 2 * var8Lifetime1 + 32, 32 + var8Lifetime1 * 2);
                        } else {
                          FrameTimingHistory.field_a.drawDownscaledAreaAveraged(var2_intLifetime3 - var8Lifetime1, -var8Lifetime1 + var3Lifetime3, 32 + var8Lifetime1 * 2, 32 + 2 * var8Lifetime1);
                        }
                      }
                    } else {
                      MeshFaceMaterial.field_e[var7Lifetime2].drawDownscaledAreaAveraged(var2_intLifetime3 - var8Lifetime1, -var8Lifetime1 + var3Lifetime3, var8Lifetime1 * 2 + 32, 2 * var8Lifetime1 + 32);
                    }
                    if (decompiledFrameRemainder6) {
                      if (~var7Lifetime2 == ~this.field_u ||
                        this.field_u == -1 &&
                        !(var2_intLifetime3 > StartupUiState.field_e) &&
                        !((32 + var2_intLifetime3) < StartupUiState.field_e) &&
                        !(var3Lifetime3 > KeyHandler.field_a) &&
                        !(KeyHandler.field_a > var3Lifetime3 + 32)) {
                        GameFontResources.field_a.drawCentred(NanoFrameTimer.field_e[var7Lifetime2], 320, 230, 16777215, -1);
                        var6Lifetime2 = 0;
                        if ((1 << var7Lifetime2 & var4Lifetime2) != 0) {
                          GameFontResources.field_a.drawCentred(AccountCreationResultPanel.field_ob, 320, GameFontResources.field_a.field_N + 234, 16777215, -1);
                        } else {
                          GameFontResources.field_a.drawCentred(ResourceDataSupport.field_c, 320, 234 + GameFontResources.field_a.field_N, 16711680, -1);
                        }
                        var9Lifetime2 = GameFontResources.field_a.field_N * 5 / 2 + 323 - 96;
                        if ((1 << var7Lifetime2 & var4Lifetime2) != 0) {
                          MeshFaceMaterial.field_e[var7Lifetime2].draw(132, var9Lifetime2);
                        } else if (var7Lifetime2 != 6 &&
                          8 != var7Lifetime2 &&
                          PendingClientRecord.field_k <= 0) {
                          FrameTimingHistory.field_a.draw(132, var9Lifetime2);
                        } else {
                          HighscorePlayerInfo.field_g.draw(132, var9Lifetime2);
                        }
                        var9Lifetime2 = var9Lifetime2 + GameFontResources.field_a.field_N;
                        GameFontResources.field_a.drawParagraph(WidgetThemeAndTooltipStyle.field_t[var7Lifetime2] + "<br><br>" + CheckboxRenderer.field_h + ArchiveProvider.field_d[var7Lifetime2] + "<br><br>" + HuffmanTextDecoder.field_b + LoginIdentifier.field_d[var7Lifetime2], 280, -GameFontResources.field_a.field_N + var9Lifetime2, 228, 92, 10742263, -1, 1, 1, 2 + GameFontResources.field_a.field_N);
                        var10Lifetime1 = LoginIdentifier.field_d[var7Lifetime2];
                        var11 = 0;
                        while (var10Lifetime1 > var11) {
                          PendingProgressQuery.field_n.drawQuarterSizeAveraged(-16 - 4 * (var10Lifetime1 - 1) + 8 * var11 + 394, 126 + var9Lifetime2 - (GameFontResources.field_a.field_N + 32));
                          var11++;
                        }
                      }
                      incrementValue$0 = var5;
                      var5++;
                      if (6 != incrementValue$0) {
                        var2_intLifetime3 += 40;
                      } else {
                        var3Lifetime3 += 40;
                        var2_intLifetime3 = 180;
                      }
                    }
                  }
                  var7Lifetime2++;
                  continue;
                }
              } else {
                if (var6Lifetime2 != 0) {
                  var7Lifetime2 = 330 - (-(GameFontResources.field_a.field_N * 5 / 2) + 96);
                  var7Lifetime2 = var7Lifetime2 + GameFontResources.field_a.field_N;
                  GameFontResources.field_a.drawCentred(DefaultTextWidgetRenderer.field_l, 320, var7Lifetime2, 10742263, -1);
                  if (DualLinkNode.isStandaloneMode(-1)) {
                    GameFontResources.field_a.drawCentred(AchievementRecorder.field_e, 320, var7Lifetime2 + 100, 10742263, -1);
                  }
                }
                stackIn_407_0 = 108;
                stackIn_407_1 = 80;
              }
              break;
            }
            SoftwareRasterizer.fillRectangleAlpha(stackIn_407_0, stackIn_407_1, 424, 328, 16777215, StartupLogoMesh.field_L);
          }
          super.drawMenu(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "ij.C(" + param0 + ')');
        }
    }

    static {
    }
}
