/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GameMenuController {
    int field_b;
    private int field_j;
    static int field_a;
    private int field_d;
    private int field_o;
    private int field_h;
    static ClientStateMarker field_l;
    private int field_e;
    private Lexicominos field_k;
    private MenuSelectionInput field_c;
    WordBoard field_m;
    int field_g;
    private int field_n;
    static FullscreenNoticeType field_i;
    static String field_f;

    private final void handleMenuKeyEvent(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = Lexicominos.field_L ? 1 : 0;
        try {
          if (2 == this.field_d &&
            PendingAchievementSubmission.field_i >= 2 &&
            IsaacRandom.field_b >= 97 &&
            122 >= IsaacRandom.field_b) {
            if (IsaacRandom.field_b == 115 &&
              this.field_n != 1) {
              this.field_n = this.field_n + 1;
            } else {
              if (IsaacRandom.field_b == 115) {
                this.field_n = 1;
              } else {
                if (117 == IsaacRandom.field_b &&
                  1 == this.field_n) {
                  this.field_n = this.field_n + 1;
                } else {
                  this.field_n = 0;
                }
              }
            }
            if (this.field_n == 4) {
              System.out.println(IntHashTable.field_c.field_C);
              this.field_n = 0;
            }
          }
          if (param0 != -17253) {
            this.initializeMenuSelection(true, false);
          }
          if (this.field_d != 3 &&
            this.field_d != 12 &&
            this.field_d != 13) {
            if (this.field_d != 4 &&
              this.field_d != 11) {
              if (this.field_d == 8) {
                if (MouseInputHandler.field_b == 98) {
                  if (this.field_c.field_d != -1 &&
                    1 >= this.field_c.field_d) {
                    this.field_c.selectOption(2, 101);
                  } else {
                    this.field_c.selectOption(0, 91);
                  }
                }
                if (MouseInputHandler.field_b == 99) {
                  if (this.field_c.field_d == 2) {
                    this.field_c.selectOption(0, 91);
                  } else {
                    this.field_c.selectOption(2, 108);
                  }
                }
                if (MouseInputHandler.field_b == 96) {
                  if (1 > this.field_c.field_d) {
                    this.field_c.selectOption(1, 113);
                  } else {
                    if (this.field_c.field_d == 1) {
                      this.field_c.selectOption(0, 87);
                    }
                  }
                }
                if (97 == MouseInputHandler.field_b) {
                  if (this.field_c.field_d != 0) {
                    if (this.field_c.field_d < 2) {
                      this.field_c.selectOption(0, 89);
                    }
                  } else {
                    this.field_c.selectOption(1, 120);
                  }
                }
                this.field_c.captureCurrentKey((byte) 24);
                return;
              }
              if (this.field_d > 8 &&
                this.field_d < 11) {
                if (98 == MouseInputHandler.field_b) {
                  if (this.field_c.field_d != -1 &&
                    this.field_c.field_d <= 2) {
                    this.field_c.selectOption(3, 126);
                  } else {
                    this.field_c.selectOption(1, 114);
                  }
                }
                if (MouseInputHandler.field_b == 99) {
                  if (this.field_c.field_d == 3) {
                    this.field_c.selectOption(1, param0 ^ -17167);
                  } else {
                    this.field_c.selectOption(3, 88);
                  }
                }
                if (MouseInputHandler.field_b == 96) {
                  if (this.field_c.field_d < 1) {
                    this.field_c.selectOption(2, 97);
                  } else {
                    if (3 > this.field_c.field_d) {
                      this.field_c.selectOption(this.field_c.field_d - 1, 104);
                    }
                  }
                }
                if (MouseInputHandler.field_b == 97) {
                  if (0 != this.field_c.field_d) {
                    if (this.field_c.field_d != 1) {
                      if (3 > this.field_c.field_d) {
                        this.field_c.selectOption(0, 90);
                      }
                    } else {
                      this.field_c.selectOption(2, param0 + 17344);
                    }
                  } else {
                    this.field_c.selectOption(1, 121);
                  }
                }
                this.field_c.captureCurrentKey((byte) 86);
                return;
              }
              this.field_c.handleVerticalNavigation((byte) -123);
              return;
            }
            if (MouseInputHandler.field_b == 98) {
              if (this.field_c.field_d != -1 &&
                this.field_c.field_d <= 1) {
                this.field_c.selectOption(2, 107);
              } else {
                this.field_c.selectOption(1, param0 + 17376);
              }
            }
            if (MouseInputHandler.field_b == 99) {
              if (this.field_c.field_d != 2) {
                this.field_c.selectOption(2, param0 ^ -17213);
              } else {
                this.field_c.selectOption(1, 86);
              }
            }
            if (96 == MouseInputHandler.field_b) {
              if (this.field_c.field_d < 1) {
                this.field_c.selectOption(1, 116);
              } else {
                if (1 == this.field_c.field_d) {
                  this.field_c.selectOption(0, 103);
                }
              }
            }
            if (MouseInputHandler.field_b == 97) {
              if (0 == this.field_c.field_d) {
                this.field_c.selectOption(1, 109);
              } else {
                if (this.field_c.field_d < 2) {
                  this.field_c.selectOption(0, param0 + 17341);
                }
              }
            }
            this.field_c.captureCurrentKey((byte) -128);
            return;
          }
          this.field_c.handleHorizontalNavigation((byte) 110);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "sg.W(" + param0 + ')');
        }
    }

    final static void attachKeyboardListeners(java.awt.Component param0, int param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          param0.setFocusTraversalKeysEnabled(false);
          if (param1 != 2) {
            GameMenuController.isGuestMode(false);
          }
          param0.addKeyListener(AccountNameAvailabilityValidator.field_l);
          param0.addFocusListener(AccountNameAvailabilityValidator.field_l);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("sg.F(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void drawTutorialControlHighlight(byte param0, int param1, int param2) {
        try {
          SoftwareRasterizer.drawRoundedRectangleOutline(param2, param1, 40, 40, 6, 12845056);
          int var4_int = 22 / ((param0 - 2) / 34);
          SoftwareRasterizer.drawRoundedRectangleOutline(param2 + 1, 1 + param1, 38, 38, 4, 12845056);
          SoftwareRasterizer.drawRoundedRectangleOutline(param2 + 2, param1 + 2, 36, 36, 2, 12845056);
          SoftwareRasterizer.drawRoundedRectangleOutline(param2 + 2, param1 + 2, 36, 36, 3, 12845056);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "sg.R(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void drawAchievementDetails(boolean param0, int param1) {
        int stackIn_5_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_16_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        String var10Lifetime1;
        String var10Lifetime2;
        var15 = Lexicominos.field_L ? 1 : 0;
        try {
          if (!param0) {
            stackIn_5_0 = FieldValidationState.field_g;
          } else {
            stackIn_5_0 = MouseWheelInput.field_a;
          }
          var3_int = stackIn_5_0;
          var4 = -50 / ((param1 + 36) / 58);
          if (this.field_e <= -1) {
            if (!AccountRequestState.isOfflineMode((byte) -116)) {
              KeyboardInputHandler.field_a.drawParagraph(TextFieldValidator.field_k, 48, 50, 242, MenuLayoutTables.field_c[this.field_d] - 100, 0, -1, 1, 1, KeyboardInputHandler.field_a.field_C);
            } else {
              KeyboardInputHandler.field_a.drawParagraph(TextFieldValidator.field_k + "<br><br>" + ModalDialog.field_G, 48, 50, 242, MenuLayoutTables.field_c[this.field_d] - 100, 0, -1, 1, 1, KeyboardInputHandler.field_a.field_C);
            }
            return;
          }
          stackIn_10_0 = ((1 << this.field_e & var3_int) != 0) ? 1 : 0;
          var5 = stackIn_10_0;
          if (this.field_e < 15) {
            stackIn_16_0 = 0;
          } else {
            stackIn_16_0 = (var5 == 0) ? 1 : 0;
          }
          var6 = stackIn_16_0;
          KeyboardInputHandler.field_a.drawCentred(ChatMessage.field_d[this.field_e], 155, 58, 0, -1);
          var7 = KeyboardInputHandler.field_a.field_C;
          var8 = 58 + var7;
          if (var5 == 0) {
            KeyboardInputHandler.field_a.drawCentred(ProgressMessageDialog.field_mb, 155, var8, 16711680, -1);
            this.drawBrightnessLimitedSprite(ArchiveIndex.field_u, 0, 91, var8);
          } else {
            KeyboardInputHandler.field_a.drawCentred(AccountTextSupport.field_c, 155, var8, 0, -1);
            this.drawBrightnessLimitedSprite(LoginCredentialsFactory.field_d[this.field_e], 0, 91, var8);
          }
          var8 = var8 + (128 + KeyboardInputHandler.field_a.field_E);
          var9 = SocialContactEntry.field_ib[this.field_e];
          if (var6 != 0) {
            var9 = TileDropGraphBuilder.field_b;
            var10 = var9;
            var10Lifetime2 = var9;
          }
          KeyboardInputHandler.field_a.drawParagraph(var9, 48, -KeyboardInputHandler.field_a.field_E + var8, 242, 1000, 0, -1, 1, 0, var7);
          var8 = var8 + 2 * var7;
          var10Lifetime1 = Integer.toString(GameOverlayRenderer.field_c[this.field_e] * 100);
          if (var6 != 0) {
            var10Lifetime1 = "?";
          }
          KeyboardInputHandler.field_a.drawCentred(UiWidget.field_s + var10Lifetime1, 169, var8, 0, -1);
          var8 = var8 + var7;
          var11 = KeyboardInputHandler.field_a.stringWidth(DualLinkHashTable.field_i);
          if (var6 == 0) {
            var12 = GameOverlayRenderer.field_c[this.field_e];
            var13 = (var12 - 1) * 10 + (var11 + (OrbCoinArtwork.field_e.field_p >> 2));
            var14 = -var13 + 338 >> 1;
            KeyboardInputHandler.field_a.drawString(DualLinkHashTable.field_i, var14, var8, 0, -1);
            var14 = var14 + var11;
            while (0 < var12) {
              OrbCoinArtwork.field_e.drawQuarterSizeAveraged(var14, -KeyboardInputHandler.field_a.field_E + var8);
              var14 += 10;
              var12--;
            }
          } else {
            var12 = var11 - (-(OrbCoinArtwork.field_e.field_p >> 2) - KeyboardInputHandler.field_a.stringWidth(GradientPanelPainter.field_t));
            var13 = 338 - var12 >> 1;
            KeyboardInputHandler.field_a.drawString(DualLinkHashTable.field_i, var13, var8, 0, -1);
            var13 = var13 + var11;
            OrbCoinArtwork.field_e.drawQuarterSizeAveraged(var13, var8 - KeyboardInputHandler.field_a.field_E);
            KeyboardInputHandler.field_a.drawString(GradientPanelPainter.field_t, var13 + (OrbCoinArtwork.field_e.field_p >> 2), var8, 0, -1);
          }
          var8 = var8 + OrbCoinArtwork.field_e.field_u;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "sg.G(" + param0 + ',' + param1 + ')');
        }
    }

    final static FullscreenFocusCanvas createFullscreenCanvas(int param0, int param1, int param2, int param3, int param4, PlatformTaskDispatcher param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        java.awt.Frame var8 = null;
        Object stackIn_2_0 = null;
        FullscreenFocusCanvas stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = FullscreenFrameSupport.enterFullscreenFrame(param2, param1, param4, (byte) 64, param3, param5);
          var6 = var8;
          if (var8 == null) {
            stackIn_2_0 = null;
            return (FullscreenFocusCanvas) (stackIn_2_0);
          }
          var7 = new FullscreenFocusCanvas();
          var7.fullscreenFrame = var8;
          var7.fullscreenFrame.add((java.awt.Component) ((Object) var7));
          var7.setBounds(param0, 0, param1, param2);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_4_0 = var7;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_8_0 = var6_ref;
          stackIn_8_1 = new StringBuilder().append("sg.Q(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void handleMenuOptionInput(int param0, boolean param1, int param2) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_187_0 = 0;
        Lexicominos stackIn_191_0 = null;
        int stackIn_191_1 = 0;
        boolean stackIn_191_2 = false;
        int stackIn_192_3;
        int stackIn_257_0 = 0;
        int stackIn_265_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        GameMenuController var7 = null;
        GameMenuController var8 = null;
        var6 = Lexicominos.field_L ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          var4_int = MenuLayoutTables.field_a[this.field_d][param2];
          if (var4_int != 1) {
            if (var4_int == 2) {
              if (this.field_c.isActivationRequested(0)) {
                if (this.field_d >= 8 &&
                  11 >= this.field_d) {
                  this.field_k.startMenuTransition((byte) -51, param1, 0, 0);
                } else {
                  this.field_k.startMenuTransition((byte) -73, param1, this.field_g, BrowserNavigationSupport.field_d[this.field_g].field_g);
                }
              }
            } else {
              if (var4_int != 14) {
                if (5 == var4_int) {
                  if (this.field_c.isActivationRequested(0)) {
                    this.field_k.startMenuTransition((byte) 98, param1, 1, 0);
                  }
                } else {
                  if (16 != var4_int) {
                    if (var4_int == 17) {
                      if (this.field_c.isActivationRequested(0)) {
                        if (this.field_d != 4) {
                          if (this.field_d != 13) {
                            if (this.field_d > 8 &&
                              11 >= this.field_d) {
                              this.field_k.startMenuTransition((byte) -44, param1, -1 + this.field_d, 14);
                              var4_int = -1;
                              for (var5 = 0; var5 < MenuLayoutTables.field_a[this.field_d - 1].length; var5++) {
                                if (17 == MenuLayoutTables.field_a[-1 + this.field_d][var5]) {
                                  var4_int = var5;
                                }
                              }
                              if (-1 == var4_int) {
                                for (var5 = 0; var5 < MenuLayoutTables.field_a[-1 + this.field_d].length; var5++) {
                                  if (MenuLayoutTables.field_a[this.field_d - 1][var5] == 16) {
                                    var4_int = var5;
                                  }
                                }
                              }
                              var8 = BrowserNavigationSupport.field_d[-1 + this.field_d];
                              var8.field_c.initializeSelection(0, param1, var8.findMenuOptionAt(AccountCreationState.field_b, ResourceArchive.field_e, 640), var4_int);
                            }
                          } else {
                            this.field_k.startMenuTransition((byte) 120, param1, 12, this.field_g);
                          }
                        } else {
                          this.field_k.startMenuTransition((byte) 121, param1, 3, this.field_g);
                        }
                      }
                    } else {
                      if (var4_int != 13) {
                        if (var4_int != 6) {
                          if (var4_int == 19) {
                            if (this.field_c.isActivationRequested(0)) {
                              this.field_k.startMenuTransition((byte) 116, param1, this.field_g, 14);
                            }
                          } else {
                            if (var4_int != 20) {
                              if (var4_int != 8) {
                                if (var4_int == 15) {
                                  if (this.field_c.isActivationRequested(0)) {
                                    this.field_k.startMenuTransition((byte) -85, param1, 5, this.field_d);
                                  }
                                } else {
                                  if (12 != var4_int) {
                                    if (var4_int != 11) {
                                      if (var4_int == 9) {
                                        if (this.field_c.isNextOptionRequested(-98) ||
                                          this.field_c.isPreviousOptionRequested(471859200)) {
                                          PendingPayloadRequest.field_j = 32 / PendingPayloadRequest.field_j;
                                        }
                                      } else {
                                        if (var4_int != 10) {
                                          if (var4_int == 4) {
                                            if (this.field_c.isHomePressed((byte) -60)) {
                                              MatchingFieldValidator.setSoundEffectsVolume(0, 118);
                                            }
                                            if (this.field_c.isEndPressed(-104)) {
                                              MatchingFieldValidator.setSoundEffectsVolume(256, 92);
                                            }
                                            if (this.field_c.isPointerHeld(-1)) {
                                              var4_int = this.getSliderValueAt(AccountCreationState.field_b, ResourceArchive.field_e, (byte) 95);
                                              if (0 <= var4_int) {
                                                MatchingFieldValidator.setSoundEffectsVolume(var4_int, 107);
                                              }
                                            }
                                            if (this.field_c.isLeftPressed(98)) {
                                              if (FullscreenNoticeType.field_e <= 32) {
                                                MatchingFieldValidator.setSoundEffectsVolume(0, 112);
                                              } else {
                                                MatchingFieldValidator.setSoundEffectsVolume(-32 + FullscreenNoticeType.field_e, 80);
                                              }
                                            }
                                            if (this.field_c.isRightPressed((byte) 85)) {
                                              if (FullscreenNoticeType.field_e >= 224) {
                                                MatchingFieldValidator.setSoundEffectsVolume(256, 115);
                                              } else {
                                                MatchingFieldValidator.setSoundEffectsVolume(32 + FullscreenNoticeType.field_e, 89);
                                              }
                                            }
                                          } else {
                                            if (7 != var4_int) {
                                              if (var4_int != 3) {
                                                if (var4_int == 18) {
                                                  if (this.field_c.isActivationRequested(0)) {
                                                    this.field_k.startMenuTransition((byte) 83, param1, 8, 14);
                                                  }
                                                } else {
                                                  if (var4_int != 21) {
                                                    throw new IllegalStateException();
                                                  }
                                                  if (this.field_c.isActivationRequested(0) &&
                                                    param1) {
                                                    var4_int = this.findDifficultySelectorSegmentAt(false, ProxyAuthenticationRequiredException.field_a, LoginCredentialsFactory.field_a, -89);
                                                    if (var4_int != -1) {
                                                      LabeledWidgetContainer.field_I = var4_int;
                                                    }
                                                  }
                                                  if (this.field_c.isLeftPressed(-126) &&
                                                    !param1) {
                                                    fieldTemp$0 = LabeledWidgetContainer.field_I - 1;
                                                    LabeledWidgetContainer.field_I = LabeledWidgetContainer.field_I - 1;
                                                    if (fieldTemp$0 < 0) {
                                                      LabeledWidgetContainer.field_I = CoverageFontBuilder.field_a.length - 1;
                                                    }
                                                  }
                                                  if (this.field_c.isRightPressed((byte) 88) &&
                                                    !param1) {
                                                    fieldTemp$1 = LabeledWidgetContainer.field_I + 1;
                                                    LabeledWidgetContainer.field_I = LabeledWidgetContainer.field_I + 1;
                                                    if (fieldTemp$1 == CoverageFontBuilder.field_a.length) {
                                                      LabeledWidgetContainer.field_I = 0;
                                                    }
                                                  }
                                                }
                                              } else {
                                                if (this.field_c.isPreviousOptionRequested(471859200)) {
                                                  stackIn_257_0 = StartupLogoRenderer.field_b;
                                                  while (true) {
                                                    if (stackIn_257_0 == 0) {
                                                      StartupLogoRenderer.field_b = GradientPanelPainter.field_w.length;
                                                    }
                                                    StartupLogoRenderer.field_b = StartupLogoRenderer.field_b - 1;
                                                    if (!GradientPanelPainter.field_w[StartupLogoRenderer.field_b].field_e) {
                                                      break;
                                                    }
                                                    stackIn_257_0 = StartupLogoRenderer.field_b;
                                                  }
                                                }
                                                if (this.field_c.isNextOptionRequested(-98)) {
                                                  stackIn_265_0 = StartupLogoRenderer.field_b;
                                                  while (true) {
                                                    StartupLogoRenderer.field_b = stackIn_265_0 + 1;
                                                    if (StartupLogoRenderer.field_b == GradientPanelPainter.field_w.length) {
                                                      StartupLogoRenderer.field_b = 0;
                                                    }
                                                    if (!GradientPanelPainter.field_w[StartupLogoRenderer.field_b].field_e) {
                                                      break;
                                                    }
                                                    stackIn_265_0 = StartupLogoRenderer.field_b;
                                                  }
                                                }
                                              }
                                            } else {
                                              if (this.field_c.isHomePressed((byte) -60)) {
                                                CrossfadingMidiPcmStream.field_n.setVolume(0, 0);
                                              }
                                              if (this.field_c.isEndPressed(-104)) {
                                                CrossfadingMidiPcmStream.field_n.setVolume(0, 256);
                                              }
                                              if (this.field_c.isPointerHeld(-1)) {
                                                var4_int = this.getSliderValueAt(AccountCreationState.field_b, ResourceArchive.field_e, (byte) 95);
                                                if (var4_int >= 0) {
                                                  CrossfadingMidiPcmStream.field_n.setVolume(0, var4_int);
                                                }
                                              }
                                              if (this.field_c.isLeftPressed(-50)) {
                                                if (CrossfadingMidiPcmStream.field_n.field_u > 32) {
                                                  CrossfadingMidiPcmStream.field_n.setVolume(0, CrossfadingMidiPcmStream.field_n.field_u - 32);
                                                } else {
                                                  CrossfadingMidiPcmStream.field_n.setVolume(0, 0);
                                                }
                                              }
                                              if (this.field_c.isRightPressed((byte) 126)) {
                                                if (CrossfadingMidiPcmStream.field_n.field_u < 224) {
                                                  CrossfadingMidiPcmStream.field_n.setVolume(0, CrossfadingMidiPcmStream.field_n.field_u + 32);
                                                } else {
                                                  CrossfadingMidiPcmStream.field_n.setVolume(0, 256);
                                                }
                                              }
                                            }
                                          }
                                        } else {
                                          if (this.field_c.isActivationRequested(0)) {
                                            if (null == LitMeshRenderer.field_b) {
                                              var4_int = param1 ? 1 : 0;
                                              DiskCacheWorker.applyAccountOverlayTheme(3 * KeyboardInputHandler.field_a.field_E >> 1, 4, 320, AppletRuntimeResources.field_b, 12, KeyboardInputHandler.field_a, 4, (byte) -33, GameMusicSelector.field_c, var4_int != 0, 1 + KeyboardInputHandler.field_a.field_E, 240);
                                            } else {
                                              FullscreenExitController.exitFullscreen(-85);
                                            }
                                          }
                                        }
                                      }
                                    } else {
                                      if (this.field_c.isActivationRequested(0)) {
                                        IntHashTable.field_c.setBoardPhase((byte) 99, 4);
                                        BitPacketBuffer.field_o[2].setLoopCount(0);
                                        if (!AccountRequestState.isOfflineMode((byte) -118)) {
                                          stackIn_191_0 = this.field_k;
                                          stackIn_191_1 = -52;
                                          stackIn_191_2 = param1;
                                          if (0 >= MouseWheelInput.field_a) {
                                            stackIn_192_3 = 1;
                                          } else {
                                            stackIn_192_3 = 7;
                                          }
                                          ((Lexicominos) (Object) stackIn_191_0).startMenuTransition((byte) stackIn_191_1, stackIn_191_2, stackIn_192_3, 0);
                                        } else {
                                          stackIn_187_0 = ((MouseWheelInput.field_a | IntHashTable.field_c.field_J) != 0) ? 6 : 0;
                                          var4_int = stackIn_187_0;
                                          this.field_k.startMenuTransition((byte) -47, param1, var4_int, var4_int);
                                        }
                                      }
                                    }
                                  } else {
                                    if (this.field_c.isActivationRequested(0)) {
                                      this.field_k.startMenuTransition((byte) -74, param1, -2, -2);
                                    }
                                  }
                                }
                              } else {
                                if (this.field_c.isActivationRequested(0)) {
                                  if (this.field_d != 2 &&
                                    this.field_d != 14) {
                                    this.field_k.startMenuTransition((byte) -126, param1, 3, this.field_d);
                                  } else {
                                    this.field_k.startMenuTransition((byte) 76, param1, 12, this.field_d);
                                  }
                                }
                              }
                            } else {
                              if (this.field_c.isActivationRequested(0)) {
                                this.field_k.startMenuTransition((byte) -54, param1, 0, 0);
                              }
                            }
                          }
                        } else {
                          if (this.field_c.isActivationRequested(0)) {
                            this.field_k.startMenuTransition((byte) -83, param1, -1, 2);
                          }
                        }
                      } else {
                        if (this.field_c.isActivationRequested(0)) {
                          if (this.field_d != 5 &&
                            this.field_d != 1) {
                            if ((6 == this.field_d)) {
                              MenuLayoutTables.startSessionFade(this.field_d, 7, 64);
                            }
                            decompiledFrameRemainder0 = false;
                          }
                          else {
                            MenuLayoutTables.startSessionFade(this.field_d, this.field_d, 39);
                          }
                        }
                      }
                    }
                  } else {
                    if (this.field_c.isActivationRequested(0)) {
                      if (3 == this.field_d) {
                        this.field_k.startMenuTransition((byte) -47, param1, 4, this.field_g);
                      } else {
                        if (this.field_d != 12) {
                          if (this.field_d >= 8 &&
                            this.field_d < 11) {
                            this.field_k.startMenuTransition((byte) 115, param1, 1 + this.field_d, 14);
                            var4_int = -1;
                            for (var5 = 0; MenuLayoutTables.field_a[1 + this.field_d].length > var5; var5++) {
                              if (16 == MenuLayoutTables.field_a[1 + this.field_d][var5]) {
                                var4_int = var5;
                              }
                            }
                            if (var4_int == -1) {
                              for (var5 = 0; var5 < MenuLayoutTables.field_a[this.field_d + 1].length; var5++) {
                                if (MenuLayoutTables.field_a[this.field_d + 1][var5] == 1) {
                                  var4_int = var5;
                                }
                              }
                            }
                            var7 = BrowserNavigationSupport.field_d[this.field_d + 1];
                            var7.field_c.initializeSelection(0, param1, var7.findMenuOptionAt(AccountCreationState.field_b, ResourceArchive.field_e, 640), var4_int);
                          }
                        } else {
                          this.field_k.startMenuTransition((byte) 119, param1, 13, this.field_g);
                        }
                      }
                    }
                  }
                }
              } else {
                if (this.field_c.isActivationRequested(0)) {
                  this.field_k.startMenuTransition((byte) 118, param1, 0, 0);
                }
              }
            }
          } else {
            if (this.field_c.isActivationRequested(0)) {
              if (TextLayout.field_a &&
                !AccountRequestState.isOfflineMode((byte) -118)) {
                if (!DraggableWidgetContainer.field_N.field_k) {
                  TextLayout.field_a = false;
                } else {
                  if (DraggableWidgetContainer.field_N.field_n != null) {
                    if (DraggableWidgetContainer.field_N.field_n[1][0] != 0) {
                      TextLayout.field_a = false;
                    }
                  } else {
                    TextLayout.field_a = false;
                  }
                }
              }
              if (!TextLayout.field_a) {
                if (IntHashTable.field_c != null &&
                  !IntHashTable.field_c.isBoardRoundFinished((byte) 94)) {
                  this.field_k.startMenuTransition((byte) -105, param1, -1, 2);
                } else {
                  DraggableWidgetContainer.field_N = null;
                  if (PendingAchievementSubmission.field_i >= 2 &&
                    PendingGameSubmission.field_j[82]) {
                    HalfBlendTriangleRasterizer.field_a = 0;
                  }
                  AccountRequestState.field_d = null;
                  IntHashTable.field_c = new WordBoard(this.field_k, GradientPanelPainter.field_w[StartupLogoRenderer.field_b], new Random());
                  this.field_k.startMenuTransition((byte) 126, param1, -1, 2);
                  AccountRequestState.pickNextGameplayTrack(960000, IntHashTable.field_c.field_I, -128);
                }
              } else {
                this.field_k.startMenuTransition((byte) 127, param1, 8, 14);
              }
            }
          }
          if (param0 <= 89) {
            this.field_d = -27;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var4), "sg.O(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearMenuSupportReferences(int param0) {
        try {
          field_i = null;
          field_f = null;
          field_l = null;
          if (param0 != 0) {
            GameMenuController.clearMenuSupportReferences(80);
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "sg.I(" + param0 + ')');
        }
    }

    private final int getMenuOptionY(byte param0, int param1) {
        int stackIn_2_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_26_0 = 0;
        int stackIn_28_0 = 0;
        int stackIn_31_0 = 0;
        int stackIn_33_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != -19) {
            stackIn_2_0 = -42;
            return stackIn_2_0;
          }
          if (this.field_d != 3 &&
            12 != this.field_d &&
            13 != this.field_d) {
            if (this.field_d == 4) {
              if (param1 >= 2) {
                stackIn_14_0 = MenuLayoutTables.field_c[this.field_d];
                return stackIn_14_0;
              }
              stackIn_12_0 = ConnectedGameState.field_a[0].field_x + MenuLayoutTables.field_c[this.field_d];
              return stackIn_12_0;
            }
            if (this.field_d != 8 &&
              this.field_d != 11) {
              if (this.field_d > 8 &&
                this.field_d < 11) {
                if (param1 < 3) {
                  stackIn_26_0 = MenuLayoutTables.field_c[this.field_d] + ConnectedGameState.field_a[0].field_x;
                  return stackIn_26_0;
                }
                stackIn_28_0 = MenuLayoutTables.field_c[this.field_d];
                return stackIn_28_0;
              }
              stackIn_21_0 = param1 * ProgressDialog.field_U[this.field_d] + MenuLayoutTables.field_c[this.field_d];
              return stackIn_21_0;
            }
            if (2 <= param1) {
              stackIn_33_0 = MenuLayoutTables.field_c[this.field_d];
              return stackIn_33_0;
            }
            stackIn_31_0 = MenuLayoutTables.field_c[this.field_d] + ConnectedGameState.field_a[0].field_x;
            return stackIn_31_0;
          }
          stackIn_8_0 = MenuLayoutTables.field_c[this.field_d];
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "sg.D(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawAchievementGrid(boolean param0, int param1) {
        int var11 = 0;
        int stackIn_5_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_27_0 = 0;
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
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var5Lifetime1;
        var15 = Lexicominos.field_L ? 1 : 0;
        try {
          if (AccountCreationState.field_b != -1) {
            stackIn_5_0 = GameAppletShell.field_b[ResourceArchive.field_e * 640 + AccountCreationState.field_b];
          } else {
            stackIn_5_0 = 0;
          }
          var5 = stackIn_5_0;
          if (var5 < 0) {
            var3_int = -1;
            var4 = -1;
          } else {
            var4 = 2 + (var5 & 2047) >> 2;
            var3_int = (2047 & var5 >> 11) + 2 >> 2;
          }
          if (-1 == this.field_o) {
            stackIn_12_0 = 0;
          } else {
            stackIn_12_0 = GameAppletShell.field_b[this.field_o + this.field_j * 640];
          }
          var5Lifetime1 = stackIn_12_0;
          if (var5Lifetime1 >= 0) {
            var6 = 2 + ((4193020 & var5Lifetime1) >> 11) >> 2;
            var7 = (2047 & var5Lifetime1) + 2 >> 2;
          } else {
            var6 = -1;
            var7 = -1;
          }
          if (!param0) {
            stackIn_19_0 = FieldValidationState.field_g;
          } else {
            stackIn_19_0 = MouseWheelInput.field_a;
          }
          var8 = stackIn_19_0;
          var9 = 0;
          var10 = -1 + LabeledWidgetContainer.countSetBits((byte) 108, MouseWheelInput.field_a);
          this.field_e = -1;
          if (param1 != 640) {
            field_a = 35;
          }
          for (var11 = 0; ChatMessage.field_d.length > var11; var11++) {
            stackIn_27_0 = ((var8 & 1 << var11) != 0) ? 1 : 0;
            var12 = stackIn_27_0;
            if (var12 != 0 ||
              var11 != 14 &&
              !param0) {
              if (param0) {
                var13 = DefaultTextWidgetRenderer.field_s[ClientConnectionSetup.field_e[var10][var9]];
                var14 = DefaultTextWidgetRenderer.field_b[ClientConnectionSetup.field_e[var10][var9]];
                var9++;
              } else {
                var13 = DefaultTextWidgetRenderer.field_s[var11];
                var14 = DefaultTextWidgetRenderer.field_b[var11];
              }
              if (var12 != 0) {
                LoginCredentialsFactory.field_d[var11].drawQuarterSizeAveraged(var13, var14);
              } else {
                ArchiveIndex.field_u.drawQuarterSizeAveraged(var13, var14);
              }
              if (var3_int >= var13 &&
                var3_int <= 32 + var13 &&
                var4 >= var14 &&
                var4 <= 32 + var14) {
                this.field_e = var11;
                if (var12 != 0) {
                  StripedProgressWidget.field_A[var11].drawQuarterSizeAveraged(var13, var14);
                } else {
                  CoverageFontBuilder.field_c.drawQuarterSizeAveraged(var13, var14);
                }
              }
              if (-1 != this.field_o &&
                var13 <= var6 &&
                var6 <= var13 + 32 &&
                var7 >= var14 &&
                var14 + 32 >= var7) {
                this.field_o = -1;
                if (this.field_h == var11) {
                  this.field_h = -1;
                } else {
                  this.field_h = var11;
                }
              }
              if (this.field_h == var11) {
                if (var12 != 0) {
                  WordBoard.field_e[var11].drawQuarterSizeAveraged(var13, var14);
                } else {
                  DebouncedFieldValidator.field_b.drawQuarterSizeAveraged(var13, var14);
                }
              }
            }
          }
          if (this.field_h > -1) {
            this.field_e = this.field_h;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "sg.K(" + param0 + ',' + param1 + ')');
        }
    }

    private final boolean isMenuOptionVisible(int param0, int param1) {
        int discarded$1 = 0;
        RuntimeException var3 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 0) {
            return true;
          }
          discarded$1 = this.getMenuOptionX((byte) -126, -123);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "sg.J(" + param0 + ',' + param1 + ')');
        }
    }

    private final int getMenuOptionHeight(int param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 14638) {
            field_l = (ClientStateMarker) null;
          }
          stackIn_3_0 = ConnectedGameState.field_a[0].field_x;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "sg.P(" + param0 + ',' + param1 + ')');
        }
    }

    final static SocialContactEntry findSecondaryContactByName(byte param0, String param1) {
        String var2 = null;
        SocialContactEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        Object stackIn_14_0 = null;
        SocialContactEntry stackIn_20_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = Lexicominos.field_L ? 1 : 0;
        try {
          if (param0 < 63) {
            field_l = (ClientStateMarker) null;
          }
          if (AlternateBase37LoginCredentials.field_n == null) {
            return null;
          }
          if (null == param1) {
            return null;
          }
          if (param1.length() == 0) {
            return null;
          }
          var6 = (CharSequence) ((Object) param1);
          var2 = ProxyAuthenticationRequiredException.normalizeAccountName(var6, (byte) -48);
          if (var2 == null) {
            stackIn_14_0 = null;
            return (SocialContactEntry) (stackIn_14_0);
          }
          var3 = (SocialContactEntry) (AlternateBase37LoginCredentials.field_n.get((long)var2.hashCode(), true));
          while (true) {
            if (var3 == null) {
              return null;
            }
            var7 = (CharSequence) ((Object) var3.field_R);
            var4 = ProxyAuthenticationRequiredException.normalizeAccountName(var7, (byte) -48);
            if (!var4.equals(var2)) {
              var3 = (SocialContactEntry) (AlternateBase37LoginCredentials.field_n.nextMatchingKey(-109));
              continue;
            }
            break;
          }
          stackIn_20_0 = var3;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_26_0 = var2_ref;
          stackIn_26_1 = new StringBuilder().append("sg.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    private final int getSliderValueAt(int param0, int param1, byte param2) {
        int discarded$1 = 0;
        int var4_int = 0;
        int stackIn_14_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_20_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param2 != 95) {
            discarded$1 = this.getMenuOptionX((byte) 81, 21);
          }
          var4_int = GameAppletShell.field_b[param1 * 640 + param0];
          if (param0 < 0 ||
            param1 < 0 ||
            640 <= param0 ||
            param1 >= 480) {
            var4_int = -1;
          }
          param1 = -1;
          param0 = -1;
          if (var4_int >= -1) {
            stackIn_20_0 = -1;
            return stackIn_20_0;
          }
          param1 = 2 + (2047 & var4_int) >> 2;
          param0 = ((var4_int & 4192829) >> 11) + 2 >> 2;
          param0 = param0 - (118 + LabeledWidgetContainer.field_N.field_r / 2);
          if (param0 < 0) {
            stackIn_18_0 = 0;
            return stackIn_18_0;
          }
          if (param0 >= 128) {
            stackIn_16_0 = 256;
            return stackIn_16_0;
          }
          stackIn_14_0 = param0 << 1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var4), "sg.AA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void initializeMenuSelection(boolean param0, boolean param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        java.awt.Component var4 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 0;
          if (this.field_d == 0 &&
            this.field_c.field_d != -1) {
            var3_int = this.field_c.field_d;
          }
          if ((this.field_d == 2 ||
            this.field_d == 14) &&
            (this.field_c.field_d != -1 &&
            -1 != ImageProducerRasterBuffer.field_j)) {
            var3_int = this.field_c.field_d;
          }
          if (!param1) {
            var4 = (java.awt.Component) null;
            GameMenuController.attachKeyboardListeners((java.awt.Component) null, -7);
          }
          if (this.field_d == 3) {
            var3_int = 1;
          }
          this.field_c.initializeSelection(0, param0, this.findMenuOptionAt(AccountCreationState.field_b, ResourceArchive.field_e, 640), var3_int);
          this.field_h = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "sg.A(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawBrightnessLimitedSpriteWithAlpha(int param0, int param1, int param2, RgbSprite param3, int param4) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var13Lifetime1;
        int var13Lifetime2;
        try {
          param0 = param0 + param3.field_w;
          param4 = param4 + param3.field_s;
          var6_int = param4 + param0 * SoftwareRasterizer.field_f;
          var7 = 0;
          var8 = param3.field_u;
          var10 = 117 / ((param1 + 50) / 45);
          var9 = param3.field_p;
          var11 = SoftwareRasterizer.field_f - var9;
          if (SoftwareRasterizer.field_c > param0) {
            var13 = -param0 + SoftwareRasterizer.field_c;
            var6_int = var6_int + var13 * SoftwareRasterizer.field_f;
            var8 = var8 - var13;
            param0 = SoftwareRasterizer.field_c;
            var7 = var7 + var9 * var13;
          }
          var12 = 0;
          if (SoftwareRasterizer.field_h < var8 + param0) {
            var8 = var8 - (var8 + param0 - SoftwareRasterizer.field_h);
          }
          if (SoftwareRasterizer.field_g > param4) {
            var13Lifetime1 = SoftwareRasterizer.field_g - param4;
            var12 = var12 + var13Lifetime1;
            var11 = var11 + var13Lifetime1;
            var6_int = var6_int + var13Lifetime1;
            param4 = SoftwareRasterizer.field_g;
            var7 = var7 + var13Lifetime1;
            var9 = var9 - var13Lifetime1;
          }
          if (var9 + param4 > SoftwareRasterizer.field_e) {
            var13Lifetime2 = -SoftwareRasterizer.field_e + param4 + var9;
            var9 = var9 - var13Lifetime2;
            var11 = var11 + var13Lifetime2;
            var12 = var12 + var13Lifetime2;
          }
          if (var9 > 0 &&
            var8 > 0) {
            HighScoreNameEntry.blendBrightnessLimitedSpritePixels(param2, param3.field_y, var11, var8, var12, var9, var7, -61498200, SoftwareRasterizer.field_b, 0, var6_int);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_22_0 = var6;
          stackIn_22_1 = new StringBuilder().append("sg.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void drawBrightnessLimitedSprite(RgbSprite param0, int param1, int param2, int param3) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var11Lifetime1;
        int var11Lifetime2;
        try {
          param2 = param2 + param0.field_s;
          param3 = param3 + param0.field_w;
          var5_int = param2 + param3 * SoftwareRasterizer.field_f;
          var6 = 0;
          var7 = param0.field_u;
          var8 = param0.field_p;
          var9 = SoftwareRasterizer.field_f - var8;
          if (param3 < SoftwareRasterizer.field_c) {
            var11 = SoftwareRasterizer.field_c - param3;
            param3 = SoftwareRasterizer.field_c;
            var6 = var6 + var11 * var8;
            var5_int = var5_int + SoftwareRasterizer.field_f * var11;
            var7 = var7 - var11;
          }
          var10 = 0;
          if (param2 < SoftwareRasterizer.field_g) {
            var11Lifetime1 = SoftwareRasterizer.field_g - param2;
            var10 = var10 + var11Lifetime1;
            var9 = var9 + var11Lifetime1;
            var5_int = var5_int + var11Lifetime1;
            var8 = var8 - var11Lifetime1;
            var6 = var6 + var11Lifetime1;
            param2 = SoftwareRasterizer.field_g;
          }
          if (var7 + param3 > SoftwareRasterizer.field_h) {
            var7 = var7 - (param3 + var7 - SoftwareRasterizer.field_h);
          }
          if (SoftwareRasterizer.field_e < var8 + param2) {
            var11Lifetime2 = -SoftwareRasterizer.field_e + var8 + param2;
            var9 = var9 + var11Lifetime2;
            var8 = var8 - var11Lifetime2;
            var10 = var10 + var11Lifetime2;
          }
          if (var8 > 0 &&
            var7 > 0) {
            WhirlpoolHasher.drawBrightnessLimitedSpritePixels(var7, var8, SoftwareRasterizer.field_b, var6, param1, var10, param1 ^ 8, var5_int, param0.field_y, var9);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("sg.M(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final int findMenuOptionAt(int param0, int param1, int param2) {
        int stackIn_6_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_51_0 = 0;
        int stackIn_54_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RgbSprite var11 = null;
        int var12 = 0;
        var12 = Lexicominos.field_L ? 1 : 0;
        try {
          if (param0 >= 0 &&
            param1 >= 0) {
            if (param0 < param2 &&
              param1 < 480) {
              var4_int = GameAppletShell.field_b[param0 + param1 * 640];
              if (var4_int < 0 &&
                -1 != var4_int) {
                var5 = (2047 & var4_int >> 11) + 2 >> 2;
                var6 = 2 + (2047 & var4_int) >> 2;
                var7 = 0;
                if (this.field_d == 3 ||
                  this.field_d == 12) {
                  var7 = 1;
                }
                if (this.field_d == 4 ||
                  this.field_d == 13) {
                  var7 = 1;
                }
                if (this.field_d >= 8 &&
                  this.field_d <= 11) {
                  var7 = 1;
                }
                if (var7 == 0) {
                  for (var8 = 0; var8 < MenuLayoutTables.field_a[this.field_d].length; var8++) {
                    var9 = this.getMenuOptionY((byte) -19, var8);
                    if (this.isMenuOptionVisible(var8, 0) &&
                      var9 <= var6 &&
                      var6 < this.getMenuOptionHeight(14638, var8) + var9) {
                      stackIn_51_0 = var8;
                      return stackIn_51_0;
                    }
                  }
                } else {
                  for (var8 = 0; MenuLayoutTables.field_a[this.field_d].length > var8; var8++) {
                    var9 = this.getMenuOptionX((byte) 46, var8);
                    var10 = this.getMenuOptionY((byte) -19, var8);
                    var11 = ConnectedGameState.field_a[MenuLayoutTables.field_a[this.field_d][var8] - 1];
                    if (this.isMenuOptionVisible(var8, 0) &&
                      var5 >= var9 + var11.field_s &&
                      var5 < var11.field_p + var9 + var11.field_s &&
                      var6 >= var10 &&
                      var6 < this.getMenuOptionHeight(14638, var8) + var10) {
                      stackIn_41_0 = var8;
                      return stackIn_41_0;
                    }
                  }
                  stackIn_44_0 = -1;
                  return stackIn_44_0;
                }
              }
              stackIn_54_0 = -1;
              return stackIn_54_0;
            }
            stackIn_12_0 = -1;
            return stackIn_12_0;
          }
          stackIn_6_0 = -1;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var4), "sg.L(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawMenuContent(int param0) {
        int var8_int = 0;
        int var5 = 0;
        boolean stackIn_14_1 = false;
        int stackIn_50_0 = 0;
        BinaryBitmapFont stackIn_50_1 = null;
        int stackIn_51_2 = 0;
        int stackIn_54_0;
        BinaryBitmapFont stackIn_54_1;
        int stackIn_54_2;
        boolean stackIn_54_3;
        int stackIn_54_4;
        int stackIn_55_0 = 0;
        BinaryBitmapFont stackIn_55_1 = null;
        int stackIn_55_2 = 0;
        boolean stackIn_55_5 = false;
        int stackIn_58_0;
        BinaryBitmapFont stackIn_58_1;
        int stackIn_58_2;
        int stackIn_58_3;
        int stackIn_59_4 = 0;
        int stackIn_62_0;
        BinaryBitmapFont stackIn_62_1;
        int stackIn_62_2;
        int stackIn_62_3;
        int stackIn_62_4;
        int stackIn_63_0 = 0;
        BinaryBitmapFont stackIn_63_1 = null;
        int stackIn_63_2 = 0;
        int stackIn_63_3 = 0;
        int stackIn_63_4 = 0;
        boolean stackIn_63_5 = false;
        int stackIn_66_0 = 0;
        int stackIn_66_1 = 0;
        BinaryBitmapFont stackIn_66_2 = null;
        int stackIn_67_3 = 0;
        int stackIn_70_0;
        int stackIn_70_1;
        BinaryBitmapFont stackIn_70_2;
        int stackIn_70_3;
        int stackIn_71_0;
        int stackIn_71_1;
        BinaryBitmapFont stackIn_71_2;
        int stackIn_71_3;
        boolean stackIn_71_4;
        int stackIn_88_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        String var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var6 = 0;
        String var6_ref_String = null;
        int var7 = 0;
        String var8 = null;
        String var9 = null;
        RgbSprite var10 = null;
        int var11 = 0;
        int var12 = 0;
        String[] var13 = null;
        String[] var14 = null;
        RgbSprite var16 = null;
        int[] var19 = null;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var12 = Lexicominos.field_L ? 1 : 0;
        try {
          if (param0 != 1) {
            this.field_o = 75;
          }
          if (IntrusiveNodeHashTable.field_a[this.field_d] != null) {
            this.drawBrightnessLimitedSprite(IntrusiveNodeHashTable.field_a[this.field_d], 0, 0, 0);
          }
          for (var2_int = 0; var2_int < this.field_c.field_h; var2_int++) {
            if (this.isMenuOptionVisible(var2_int, 0)) {
              stackIn_14_1 = (this.field_c.field_d == var2_int);
              this.drawMenuOption(stackIn_14_1, var2_int, 1956587489);
            }
          }
          boolean decompiledFrameRemainder1 = true;
          if (this.field_d == 1) {
            boolean decompiledFrameRemainder0 = true;
            var3 = SocialUpdateHandler.field_d + (SocialUpdateHandler.field_d >> 1);
            if (!AccountRequestState.isOfflineMode((byte) -108)) {
              if (DraggableWidgetContainer.field_N == null) {
                DraggableWidgetContainer.field_N = HighScoreTableRequests.getOrRequestHighScoreTable(1, -68, 10, 3, 9);
              }
              if (DraggableWidgetContainer.field_N.field_k) {
                if (DraggableWidgetContainer.field_N.field_j != null) {
                  var2 = PcmOutputWorker.field_a;
                  var14 = DraggableWidgetContainer.field_N.field_j[LabeledWidgetContainer.field_I];
                  var19 = DraggableWidgetContainer.field_N.field_n[LabeledWidgetContainer.field_I];
                  var6 = RasterState.findSubmittedScoreRow(AccountRequestState.field_d, DraggableWidgetContainer.field_N, param0 ^ 52, LabeledWidgetContainer.field_I);
                  var7 = 38;
                  for (var8_int = 0; 10 > var8_int; var8_int++) {
                    if (var14[var8_int] != null) {
                      var9 = var14[var8_int];
                      var10 = GradientPanelPainter.field_w[63 & var19[var8_int]].field_h;
                      stackIn_88_0 = (var6 != var8_int) ? 0 : 10161935;
                      var11 = stackIn_88_0;
                      KeyboardInputHandler.field_a.drawString(var9, 66, SocialUpdateHandler.field_d + (var7 + (24 - SocialUpdateHandler.field_d) / 2), var11, -1);
                      KeyboardInputHandler.field_a.drawRightAligned(Integer.toString(var19[var8_int] >> 6), 301, SocialUpdateHandler.field_d + (var7 + (24 - SocialUpdateHandler.field_d) / 2), var11, -1);
                      this.drawBrightnessLimitedSpriteWithAlpha(-(var10.field_u / 2) + var7 + 12, param0 ^ -109, 64, var10, -(var10.field_p / 2) + 36);
                      var2 = "";
                      KeyboardInputHandler.field_a.drawRightAligned(1 + var8_int + ".", 50, var7 - (-SocialUpdateHandler.field_d - (24 - SocialUpdateHandler.field_d) / 2), var11, -1);
                    }
                    var7 += 27;
                  }
                  if (((null != IntHashTable.field_c)) &&
                    ((var6 == -1))) {
                    var8 = SliderWidgetPainter.field_c;
                    var16 = IntHashTable.field_c.field_m.field_h;
                    KeyboardInputHandler.field_a.drawString(var8, 66, var7 + SocialUpdateHandler.field_d + (-SocialUpdateHandler.field_d + 24) / 2, 10161935, -1);
                    KeyboardInputHandler.field_a.drawRightAligned(Integer.toString(IntHashTable.field_c.field_J), 301, SocialUpdateHandler.field_d + var7 + (-SocialUpdateHandler.field_d + 24) / 2, 10161935, -1);
                    this.drawBrightnessLimitedSpriteWithAlpha(12 + var7 - var16.field_u / 2, param0 ^ -102, 64, var16, 36 - var16.field_p / 2);
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  var2 = EmailFormatValidator.field_l;
                }
              } else {
                var2 = IntrusiveDequeCursor.field_b;
              }
            } else {
              var2 = PcmOutputWorker.field_a;
              AppletRuntimeResources.field_d.drawParagraph(ModalDialog.field_G, 20, -AppletRuntimeResources.field_d.field_E + 280, 271, 1000, 0, -1, 1, 0, var3);
            }
            KeyboardInputHandler.field_a.drawParagraph(var2, 20, -KeyboardInputHandler.field_a.field_E + 200, 271, 1000, 0, -1, 1, 0, var3);
          } else {
            if (this.field_d != 5) {
              if (7 != this.field_d) {
                if (this.field_d == 6) {
                  var2_intLifetime1 = 50 + KeyboardInputHandler.field_a.field_E;
                  var3 = KeyboardInputHandler.field_a.field_G + (KeyboardInputHandler.field_a.field_t + 4);
                  var2_intLifetime1 = var2_intLifetime1 + var3 * KeyboardInputHandler.field_a.drawParagraph(QuickChatPhrase.field_u, 40, -KeyboardInputHandler.field_a.field_E + var2_intLifetime1, 254, 1000, 0, -1, 1, 0, var3);
                  stackIn_50_0 = var2_intLifetime1;
                  stackIn_50_1 = KeyboardInputHandler.field_a;
                  if (MouseWheelInput.field_a == 0) {
                    stackIn_51_2 = 0;
                  } else {
                    stackIn_51_2 = 1;
                  }
                  stackIn_54_0 = stackIn_50_0;
                  stackIn_54_1 = stackIn_50_1;
                  stackIn_54_2 = stackIn_51_2;
                  stackIn_54_3 = false;
                  stackIn_54_4 = -84;
                  if (IntHashTable.field_c.field_J == 0) {
                    stackIn_55_0 = stackIn_54_0;
                    stackIn_55_1 = stackIn_54_1;
                    stackIn_55_2 = stackIn_54_2;
                    stackIn_55_5 = false;
                  } else {
                    stackIn_55_0 = stackIn_50_0;
                    stackIn_55_1 = stackIn_50_1;
                    stackIn_55_2 = stackIn_51_2;
                    stackIn_55_5 = true;
                  }
                  var2_intLifetime1 = stackIn_55_0 + ((BinaryBitmapFont) (Object) stackIn_55_1).drawParagraph(FullscreenStatusDialog.getSavePromptLeadIn(stackIn_55_2 != 0, stackIn_54_3, stackIn_54_4, stackIn_55_5), 40, var2_intLifetime1 - KeyboardInputHandler.field_a.field_E, 254, 1000, 0, -1, 1, 0, var3) * var3;
                  var2_intLifetime1 = var2_intLifetime1 + (ConnectedGameState.field_a[0].field_x * 2 + var3);
                  stackIn_58_0 = var2_intLifetime1;
                  stackIn_58_1 = KeyboardInputHandler.field_a;
                  stackIn_58_2 = 0;
                  stackIn_58_3 = param0 - 102;
                  if (MouseWheelInput.field_a == 0) {
                    stackIn_59_4 = 0;
                  } else {
                    stackIn_59_4 = 1;
                  }
                  stackIn_62_0 = stackIn_58_0;
                  stackIn_62_1 = stackIn_58_1;
                  stackIn_62_2 = stackIn_58_2;
                  stackIn_62_3 = stackIn_58_3;
                  stackIn_62_4 = stackIn_59_4;
                  if (0 == IntHashTable.field_c.field_J) {
                    stackIn_63_0 = stackIn_62_0;
                    stackIn_63_1 = stackIn_62_1;
                    stackIn_63_2 = stackIn_62_2;
                    stackIn_63_3 = stackIn_62_3;
                    stackIn_63_4 = stackIn_62_4;
                    stackIn_63_5 = false;
                  } else {
                    stackIn_63_0 = stackIn_58_0;
                    stackIn_63_1 = stackIn_58_1;
                    stackIn_63_2 = stackIn_58_2;
                    stackIn_63_3 = stackIn_58_3;
                    stackIn_63_4 = stackIn_59_4;
                    stackIn_63_5 = true;
                  }
                  var2_intLifetime1 = stackIn_63_0 + ((BinaryBitmapFont) (Object) stackIn_63_1).drawParagraph(HorizontalFrameRenderer.getAlternateClickHint(stackIn_63_2 != 0, stackIn_63_3, stackIn_63_4 != 0, stackIn_63_5), 40, -KeyboardInputHandler.field_a.field_E + var2_intLifetime1, 254, 1000, 0, -1, 1, 0, var3) * var3;
                  var2_intLifetime1 = var2_intLifetime1 + ConnectedGameState.field_a[0].field_x;
                  stackIn_66_0 = var2_intLifetime1;
                  stackIn_66_1 = var3;
                  stackIn_66_2 = KeyboardInputHandler.field_a;
                  if (IntHashTable.field_c.field_J == 0) {
                    stackIn_67_3 = 0;
                  } else {
                    stackIn_67_3 = 1;
                  }
                  stackIn_70_0 = stackIn_66_0;
                  stackIn_70_1 = stackIn_66_1;
                  stackIn_70_2 = stackIn_66_2;
                  stackIn_70_3 = stackIn_67_3;
                  if (MouseWheelInput.field_a == 0) {
                    stackIn_71_0 = stackIn_70_0;
                    stackIn_71_1 = stackIn_70_1;
                    stackIn_71_2 = stackIn_70_2;
                    stackIn_71_3 = stackIn_70_3;
                    stackIn_71_4 = false;
                  } else {
                    stackIn_71_0 = stackIn_66_0;
                    stackIn_71_1 = stackIn_66_1;
                    stackIn_71_2 = stackIn_66_2;
                    stackIn_71_3 = stackIn_67_3;
                    stackIn_71_4 = true;
                  }
                  var2_intLifetime1 = stackIn_71_0 + stackIn_71_1 * ((BinaryBitmapFont) (Object) stackIn_71_2).drawParagraph(AwtRasterBuffer.getDiscardPrompt(stackIn_71_3 != 0, stackIn_71_4, false, -11902), 40, var2_intLifetime1 - KeyboardInputHandler.field_a.field_E, 254, 1000, 0, -1, 1, 0, var3);
                } else {
                  if (this.field_d != 3 &&
                    this.field_d != 12) {
                    if (this.field_d != 4 &&
                      this.field_d != 13) {
                      if (this.field_d == 8) {
                        var2_intLifetime1 = SocialUpdateHandler.field_d + (SocialUpdateHandler.field_d >> 1);
                        var3 = 40;
                        AppletRuntimeResources.field_d.drawParagraph(RichTextLayout.field_n, 40, -AppletRuntimeResources.field_d.field_E + var3, 254, 1000, 0, -1, 0, 0, var2_intLifetime1);
                        TileFallConstraint.field_h.drawRightAligned(MusicPatchNode.field_D, 294, SoftwareRasterizer.field_a - 10, 0, -1);
                      } else {
                        if (this.field_d == 9) {
                          var2_intLifetime1 = (SocialUpdateHandler.field_d >> 1) + SocialUpdateHandler.field_d;
                          var3 = 40;
                          AppletRuntimeResources.field_d.drawParagraph(TriangleMesh.field_D, 40, -AppletRuntimeResources.field_d.field_E + var3, 254, 1000, 0, -1, 0, 0, var2_intLifetime1);
                          TileFallConstraint.field_h.drawRightAligned(NanoFrameTimer.field_k, 294, -10 + SoftwareRasterizer.field_a, 0, -1);
                        } else {
                          if (this.field_d == 10) {
                            var2_intLifetime1 = SocialUpdateHandler.field_d + (SocialUpdateHandler.field_d >> 1);
                            var3 = 40;
                            AppletRuntimeResources.field_d.drawParagraph(EmailValidationError.field_b, 40, var3 - AppletRuntimeResources.field_d.field_E, 254, 1000, 0, -1, 0, 0, var2_intLifetime1);
                            TileFallConstraint.field_h.drawRightAligned(DisplayModeController.field_a, 294, SoftwareRasterizer.field_a - 10, 0, -1);
                          } else {
                            if ((this.field_d == 11)) {
                              var2_intLifetime1 = (SocialUpdateHandler.field_d >> 1) + SocialUpdateHandler.field_d;
                              var3 = 40;
                              AppletRuntimeResources.field_d.drawParagraph(RichTextLayout.field_q, 40, -AppletRuntimeResources.field_d.field_E + var3, 254, 1000, 0, -1, 0, 0, var2_intLifetime1);
                              TileFallConstraint.field_h.drawRightAligned(ModalDialogHost.field_E, 294, -10 + SoftwareRasterizer.field_a, 0, -1);
                            }
                          }
                        }
                      }
                    } else {
                      var2_intLifetime1 = 18;
                      var3 = 40;
                      var13 = TextLayout.field_b;
                      for (var5 = 0; var5 < var13.length; var5++) {
                        var6_ref_String = var13[var5];
                        var3 = var3 + var2_intLifetime1 * AppletRuntimeResources.field_d.drawParagraph(var6_ref_String, 40, var3 - AppletRuntimeResources.field_d.field_E, 254, 1000, 0, -1, 0, 0, var2_intLifetime1);
                        var3 = var3 + var2_intLifetime1;
                      }
                      TileFallConstraint.field_h.drawRightAligned(ModalDialogHost.field_E, 294, SoftwareRasterizer.field_a - 10, 0, -1);
                    }
                    decompiledFrameRemainder1 = false;
                  }
                  else {
                    TileFallConstraint.field_h.drawRightAligned(NanoFrameTimer.field_k, 294, -10 + SoftwareRasterizer.field_a, 0, -1);
                  }
                }
              } else {
                this.drawAchievementDetails(true, param0 + 73);
              }
            } else {
              this.drawAchievementDetails(false, param0 + 35);
            }
          }
          if (null != this.field_m) {
            if (this.field_d == 8) {
              if (this.field_m.field_J != 0) {
                if (this.field_m.field_J > this.field_m.field_r) {
                  var2_intLifetime2 = 256 * this.field_m.field_r / this.field_m.field_J;
                  AlphaWidgetContainer.field_G.drawWithOpacity(50, 213, -var2_intLifetime2 + 256);
                  InteractiveWidget.field_A[1].drawWithOpacity(0, this.field_m.field_M, var2_intLifetime2);
                } else {
                  InteractiveWidget.field_A[1].draw(0, this.field_m.field_M);
                }
              } else {
                AlphaWidgetContainer.field_G.draw(50, 213);
                if (this.field_m.field_A) {
                  this.drawTutorialControlHighlight((byte) 66, 215, 53);
                }
                if (this.field_m.field_v) {
                  this.drawTutorialControlHighlight((byte) 46, 215, 151);
                }
                if (this.field_m.field_E) {
                  this.drawTutorialControlHighlight((byte) -51, 215, 190);
                }
                if (this.field_m.field_O) {
                  this.drawTutorialControlHighlight((byte) 90, 215, 229);
                }
              }
            } else {
              if (11 != this.field_d) {
                InteractiveWidget.field_A[1].draw(0, this.field_m.field_M);
              }
            }
            this.field_m.updateAndCullWordAnimations((byte) -109);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2_ref), "sg.C(" + param0 + ')');
        }
    }

    final void drawMenuBackdropAndBoard(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        String[] var8 = null;
        String[] var9 = null;
        int var10 = 0;
        FloatingScoreLabel var11 = null;
        String var12 = null;
        int var2_intLifetime1;
        int var3Lifetime1;
        int var5Lifetime1;
        int var2_intLifetime2;
        var7 = Lexicominos.field_L ? 1 : 0;
        try {
          if (TileDropComponent.field_n[this.field_d] != null) {
            TileDropComponent.field_n[this.field_d].draw(0, 0);
          }
          if (param0 != 48) {
            field_l = (ClientStateMarker) null;
          }
          boolean decompiledFrameRemainder0 = true;
          if (5 == this.field_d) {
            this.drawAchievementGrid(false, 640);
          } else {
            if (this.field_d != 7) {
              if (this.field_d != 3 &&
                this.field_d != 12) {
                if (this.field_d != 4 &&
                  this.field_d != 13) {
                  if (((this.field_d == 1)) &&
                    (!(AccountRequestState.isOfflineMode((byte) -114)))) {
                    var2_int = (SocialUpdateHandler.field_d >> 1) + SocialUpdateHandler.field_d;
                    AppletRuntimeResources.field_d.drawParagraph(CoverageFontBuilder.field_b, 12, -AppletRuntimeResources.field_d.field_E + 370, 278, 1000, 0, -1, 0, 0, var2_int);
                  }
                } else {
                  var2_int = 18;
                  var3 = 40;
                  var8 = WordBoardDictionary.field_c;
                  for (var5 = 0; var5 < var8.length; var5++) {
                    var12 = var8[var5];
                    var3 = var3 + var2_int * AppletRuntimeResources.field_d.drawParagraph(var12, 12, var3 - AppletRuntimeResources.field_d.field_E, 278, 1000, 0, -1, 0, 0, var2_int);
                    var3 = var3 + var2_int;
                  }
                  TileFallConstraint.field_h.drawString(DisplayModeController.field_a, 12, -10 + SoftwareRasterizer.field_a, 0, -1);
                }
              } else {
                var2_intLifetime2 = 18;
                var3Lifetime1 = 240;
                var9 = TextFieldValidator.field_j;
                var10 = 0;
                var5Lifetime1 = var10;
                while (var9.length > var10) {
                  var6 = var9[var10];
                  var3Lifetime1 = var3Lifetime1 + var2_intLifetime2 * AppletRuntimeResources.field_d.drawParagraph(var6, 12, -AppletRuntimeResources.field_d.field_E + var3Lifetime1, 278, 1000, 0, -1, 0, 0, var2_intLifetime2);
                  var3Lifetime1 = var3Lifetime1 + var2_intLifetime2;
                  var10++;
                }
                TileFallConstraint.field_h.drawString(MusicPatchNode.field_D, 12, SoftwareRasterizer.field_a - 10, 0, -1);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.drawAchievementGrid(true, 640);
            }
          }
          if (null != this.field_m) {
            this.field_m.drawWordBoard(50);
            if (this.field_d == 11) {
              SoftwareRasterizer.setClip(0, 8, 311, 450);
              var2_intLifetime1 = -300 + (-88 + this.field_m.field_r);
              if (200 < var2_intLifetime1) {
                var2_intLifetime1 = 200;
              }
              TileLetterRenderer.drawTileText(0, SocketConnector.field_c, 10 + 24 * ((12 - HighScoreTable.field_l.length()) / 2), 0, HighScoreTable.field_l, var2_intLifetime1);
              TileLetterRenderer.drawTileText(0, SocketConnector.field_c, 10 + (-PackedWordDictionary.field_a.length() + 12) / 2 * 24, 0, PackedWordDictionary.field_a, 24 + var2_intLifetime1);
              TileLetterRenderer.drawTileText(0, SocketConnector.field_c, 10 + 24 * ((-ArchiveLoadingProgress.field_g.length() + 12) / 2), param0 - 48, ArchiveLoadingProgress.field_g, 48 + var2_intLifetime1);
              var11 = (FloatingScoreLabel) (this.field_m.field_j.beginForward(true));
              while (var11 != null) {
                var11.drawScoreLabel((byte) -34);
                var11 = (FloatingScoreLabel) (this.field_m.field_j.nextForward(2));
              }
              SoftwareRasterizer.resetClip();
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "sg.N(" + param0 + ')');
        }
    }

    private final void drawMenuOption(boolean param0, int param1, int param2) {
        int stackIn_10_0 = 0;
        int stackIn_17_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6_int = 0;
        RgbSprite var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var7Lifetime1;
        var10 = Lexicominos.field_L ? 1 : 0;
        try {
          if (param2 != 1956587489) {
            this.field_b = 65;
          }
          var4_int = this.getMenuOptionY((byte) -19, param1);
          var5 = MenuLayoutTables.field_a[this.field_d][param1];
          if (var5 == 21) {
            var6_int = this.findDifficultySelectorSegmentAt(true, ResourceArchive.field_e, AccountCreationState.field_b, -107);
            for (var7 = 0; 4 > var7; var7++) {
              GameOverlayRenderer.field_b[var7].draw(95 * var7, var4_int);
              stackIn_10_0 = (var7 == 3) ? 2 : var7;
              var8 = stackIn_10_0;
              var9 = 0;
              if (var8 == LabeledWidgetContainer.field_I) {
                if (!this.field_c.field_i &&
                  param0) {
                  stackIn_17_0 = 16777215;
                } else {
                  stackIn_17_0 = 16755370;
                }
                var9 = stackIn_17_0;
              }
              if (this.field_c.field_i &&
                param0 &&
                var6_int == var8) {
                var9 = 16777215;
              }
              if (16777215 == var9) {
                NetworkArchiveRequest.field_z[var7].draw(95 * var7, var4_int);
              } else {
                if (var9 != 0) {
                  NetworkArchiveRequest.field_z[var7].drawWithOpacity(95 * var7, var4_int, 128);
                }
              }
            }
          } else {
            var6_int = this.getMenuOptionX((byte) 46, param1);
            if (param0) {
              ReflectionCheckReplyWriter.field_b[-1 + var5].draw(var6_int, var4_int);
            }
            ConnectedGameState.field_a[var5 - 1].draw(var6_int, var4_int);
          }
          var7Lifetime1 = var5;
          if (var7Lifetime1 != 4) {
            if (var7Lifetime1 != 7) {
              if (var7Lifetime1 != 3) {
                if (var7Lifetime1 == 9) {
                  EncryptedBufferWriter.field_c[-1 + PendingPayloadRequest.field_j / 4].draw(163, var4_int);
                }
              } else {
                var6 = GradientPanelPainter.field_w[StartupLogoRenderer.field_b].field_h;
                var6.draw(199 + (-var6.field_p + 36 >> 1), (24 - var6.field_u >> 1) + 9 + var4_int);
              }
            } else {
              var7Lifetime1 = CrossfadingMidiPcmStream.field_n.field_u;
              if (var7Lifetime1 < 0) {
                var7Lifetime1 = 0;
              }
              LabeledWidgetContainer.field_N.draw(var7Lifetime1 / 2 + 118, 11 + var4_int);
            }
          } else {
            var7Lifetime1 = FullscreenNoticeType.field_e;
            if (0 > var7Lifetime1) {
              var7Lifetime1 = 0;
            }
            LabeledWidgetContainer.field_N.draw(118 + var7Lifetime1 / 2, var4_int + 11);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var4), "sg.U(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean isGuestMode(boolean param0) {
        RuntimeException var1 = null;
        boolean stackIn_3_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            GameMenuController.clearMenuSupportReferences(78);
          }
          stackIn_3_0 = DualLinkNode.field_k;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "sg.T(" + param0 + ')');
        }
    }

    private final int findDifficultySelectorSegmentAt(boolean param0, int param1, int param2, int param3) {
        int var6 = 0;
        int stackIn_12_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_32_0 = 0;
        int stackIn_34_0 = 0;
        int stackIn_37_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var7 = 0;
        int var5_intLifetime1;
        var7 = Lexicominos.field_L ? 1 : 0;
        try {
          if (this.field_d != 1) {
            throw new RuntimeException();
          }
          if (0 <= param2 &&
            param1 >= 0 &&
            param2 < 640 &&
            480 > param1) {
            if (param0) {
              var5_int = this.findMenuOptionAt(param2, param1, 640);
              if (var5_int == -1 ||
                21 != MenuLayoutTables.field_a[this.field_d][var5_int]) {
                stackIn_19_0 = -1;
                return stackIn_19_0;
              }
            }
            var5_intLifetime1 = GameAppletShell.field_b[AccountCreationState.field_b + ResourceArchive.field_e * 640];
            if (var5_intLifetime1 >= -1) {
              stackIn_23_0 = -1;
              return stackIn_23_0;
            }
            param2 = (2047 & var5_intLifetime1 >> 11) + 2 >> 2;
            param1 = 2 + (var5_intLifetime1 & 2047) >> 2;
            if (param3 > -26) {
              field_l = (ClientStateMarker) null;
            }
            for (var6 = 0; NetworkArchiveRequest.field_z.length > var6; var6++) {
              if (NetworkArchiveRequest.field_z[var6].field_s + var6 * 95 <= param2 &&
                param2 < NetworkArchiveRequest.field_z[var6].field_p + NetworkArchiveRequest.field_z[var6].field_s + 95 * var6) {
                if (var6 != 3) {
                  stackIn_34_0 = var6;
                  return stackIn_34_0;
                }
                stackIn_32_0 = 2;
                return stackIn_32_0;
              }
            }
            stackIn_37_0 = -1;
            return stackIn_37_0;
          }
          stackIn_12_0 = -1;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var5), "sg.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final int getMenuOptionX(byte param0, int param1) {
        int stackIn_2_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_26_0 = 0;
        int stackIn_29_0 = 0;
        int stackIn_31_0 = 0;
        int stackIn_36_0 = 0;
        int stackIn_38_0 = 0;
        int stackIn_40_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != 46) {
            stackIn_2_0 = 101;
            return stackIn_2_0;
          }
          if (this.field_d != 3 &&
            this.field_d != 12) {
            if (this.field_d != 4 &&
              this.field_d != 13) {
              if (this.field_d == 8) {
                if (param1 < 2) {
                  stackIn_36_0 = 100 * param1;
                  return stackIn_36_0;
                }
                stackIn_38_0 = 0;
                return stackIn_38_0;
              }
              if (this.field_d > 8 &&
                11 > this.field_d) {
                if (param1 >= 3) {
                  stackIn_31_0 = 0;
                  return stackIn_31_0;
                }
                stackIn_29_0 = param1 * 100 - 100;
                return stackIn_29_0;
              }
              if (this.field_d != 11) {
                stackIn_26_0 = 0;
                return stackIn_26_0;
              }
              if (2 <= param1) {
                return 0;
              }
              stackIn_23_0 = 100 * (param1 - 1);
              return stackIn_23_0;
            }
            if (0 != param1) {
              stackIn_12_0 = 0;
              return stackIn_12_0;
            }
            stackIn_10_0 = -100;
            return stackIn_10_0;
          }
          stackIn_40_0 = 100 * param1;
          return stackIn_40_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var3), "sg.V(" + param0 + ',' + param1 + ')');
        }
    }

    final void updateMenuAndBoard(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        java.awt.Component var4 = null;
        var3 = Lexicominos.field_L ? 1 : 0;
        try {
          while (IterableNodeHashTable.pollKeyboardEvent((byte) -72)) {
            if (MouseInputHandler.field_b != 13) {
              this.handleMenuKeyEvent(-17253);
              if (this.field_c.field_d == -1) {
                continue;
              }
              this.handleMenuOptionInput(param0 ^ -34, false, this.field_c.field_d);
              continue;
            }
            if (2 == this.field_d) {
              this.field_k.startMenuTransition((byte) 117, false, -1, 2);
              continue;
            }
            this.field_k.startMenuTransition((byte) 114, false, this.field_g, BrowserNavigationSupport.field_d[this.field_g].field_g);
            if (8 > this.field_d) {
              continue;
            }
            if (11 < this.field_d) {
              continue;
            }
            BrowserNavigationSupport.field_d[14].field_g = this.field_d;
          }
          this.field_c.updatePointerSelection(this.findMenuOptionAt(LoginCredentialsFactory.field_a, ProxyAuthenticationRequiredException.field_a, 640), this.findMenuOptionAt(AccountCreationState.field_b, ResourceArchive.field_e, 640), param0 ^ 49);
          if (param0 != -88) {
            var4 = (java.awt.Component) null;
            GameMenuController.attachKeyboardListeners((java.awt.Component) null, -97);
          }
          if (this.field_c.field_d != -1) {
            this.handleMenuOptionInput(95, true, this.field_c.field_d);
          }
          if (NetworkGameClient.field_z != 0) {
            this.field_j = ProxyAuthenticationRequiredException.field_a;
            this.field_o = LoginCredentialsFactory.field_a;
          }
          if (null != this.field_m) {
            TextLayout.field_a = false;
            this.field_m.advanceBoardTick(1);
            if (this.field_m.isBoardRoundFinished((byte) 94)) {
              this.field_b = this.field_b + 1;
            }
            if (this.field_b >= 250 &&
              this.field_d < 11) {
              this.field_k.startMenuTransition((byte) 104, false, 1 + this.field_d, 14);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2), "sg.S(" + param0 + ')');
        }
    }

    GameMenuController(Lexicominos param0, int param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_j = -1;
        this.field_h = -1;
        this.field_o = -1;
        this.field_e = -1;
        this.field_g = 0;
        this.field_n = 0;
        try {
          this.field_k = param0;
          this.field_d = param1;
          ProgressDialog.field_U[param1] = ConnectedGameState.field_a[0].field_x;
          this.field_c = new MenuSelectionInput(MenuLayoutTables.field_a[param1].length);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("sg.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_l = new ClientStateMarker();
        field_f = "Waiting for languages";
        field_i = new FullscreenNoticeType();
    }
}
