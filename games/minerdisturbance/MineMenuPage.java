/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineMenuPage {
    private int field_m;
    private int field_j;
    private int field_n;
    static int field_d;
    private int field_k;
    private int[] field_r;
    private MenuSelectionInput field_o;
    private int field_e;
    private int field_h;
    private int field_q;
    private int field_i;
    private int field_g;
    static char[] field_c;
    private boolean field_b;
    private boolean field_p;
    private int field_l;
    static int field_a;
    private int field_f;

    private final int activateMenuOption(int param0, int param1) {
        boolean stackIn_87_0 = false;
        boolean stackIn_127_1 = false;
        MembershipExpansionPanel stackIn_142_0 = null;
        boolean stackIn_143_1 = false;
        boolean stackIn_209_0 = false;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var5_ref_Exception = null;
        int var6 = 0;
        int var7 = 0;
        var7 = MinerDisturbance.field_ab;
        if (param0 != 468) {
          return -66;
        }
        var3 = this.field_r[param1];
        var4 = -2;
        var5 = (DelimitedTextField.field_t + ProgressMessageDialog.field_sb + (RasterTargetSnapshot.field_w + GameAppletShell.field_e)) % 8;
        if (var5 != 0) {
          if (var5 == 1) {
            MidiPcmStream.field_X = MidiPcmStream.field_X + NineSliceFrame.field_b;
            GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M - 1;
          } else {
            if (var5 != 2) {
              if (var5 != 3) {
                if (var5 == 4) {
                  NineSliceFrame.field_b = NineSliceFrame.field_b + 1;
                  FillOilEditorTool.field_g = FillOilEditorTool.field_g + GuestPlayConfirmationForm.field_M;
                } else {
                  if (var5 != 5) {
                    if (var5 == 6) {
                      FillOilEditorTool.field_g = FillOilEditorTool.field_g - GuestPlayConfirmationForm.field_M;
                      NineSliceFrame.field_b = NineSliceFrame.field_b - 1;
                    } else {
                      if (var5 == 7) {
                        FillOilEditorTool.field_g = FillOilEditorTool.field_g - NineSliceFrame.field_b;
                        GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M - 1;
                      }
                    }
                  } else {
                    GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M + 1;
                    FillOilEditorTool.field_g = FillOilEditorTool.field_g + NineSliceFrame.field_b;
                  }
                }
              } else {
                GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M + 1;
                MidiPcmStream.field_X = MidiPcmStream.field_X - NineSliceFrame.field_b;
              }
            } else {
              NineSliceFrame.field_b = NineSliceFrame.field_b + 1;
              MidiPcmStream.field_X = MidiPcmStream.field_X - GuestPlayConfirmationForm.field_M;
            }
          }
        } else {
          MidiPcmStream.field_X = MidiPcmStream.field_X + GuestPlayConfirmationForm.field_M;
          NineSliceFrame.field_b = NineSliceFrame.field_b - 1;
        }
        var5 = (DelimitedTextField.field_t + (ProgressMessageDialog.field_sb + (RasterTargetSnapshot.field_w + GameAppletShell.field_e))) % 4;
        if (var5 != 0) {
          if (1 == var5) {
            PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b - GrowableIntArray.field_b;
            PlaceBouldersEditorTool.field_b = PlaceBouldersEditorTool.field_b - 1;
          } else {
            if (var5 != 2) {
              if (var5 == 3) {
                GrowableIntArray.field_b = GrowableIntArray.field_b - 1;
                PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b - PlaceBouldersEditorTool.field_b;
              }
            } else {
              GrowableIntArray.field_b = GrowableIntArray.field_b + 1;
              PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b + PlaceBouldersEditorTool.field_b;
            }
          }
        } else {
          PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b + GrowableIntArray.field_b;
          PlaceBouldersEditorTool.field_b = PlaceBouldersEditorTool.field_b + 1;
        }
        boolean decompiledFrameRemainder0 = true;
        var5 = var3;
        if (var5 == 3) {
          if (this.field_o.isActivationRequested((byte) 113)) {
            if (IncomingGamePacketState.isGuestSession(false) &&
              this.field_n != 0) {
              var4 = 8;
            } else {
              var4 = 3;
            }
            PlaceEffluviumOreEditorTool.field_a = true;
          }
        } else {
          if (17 != var5) {
            if (19 != var5) {
              if (12 != var5) {
                if (7 != var5) {
                  if (var5 != 18) {
                    if (var5 != 9) {
                      if (var5 != 8) {
                        if (2 != var5) {
                          if (25 != var5) {
                            if (var5 != 1) {
                              if (var5 == 10) {
                                if (this.field_o.isActivationRequested((byte) 113) &&
                                  this.field_k < 6 &&
                                  !this.isMenuPanelTransitionActive(117)) {
                                  this.field_g = this.field_k;
                                  this.beginMenuPanelTransition(1, -502);
                                  this.field_k = this.field_k + 1;
                                }
                              } else {
                                if (var5 != 11) {
                                  if (var5 != 15) {
                                    if (0 == var5) {
                                      if (this.field_o.isActivationRequested((byte) 15)) {
                                        PlaceEffluviumOreEditorTool.field_a = true;
                                        if (0 == MinerMarket.field_w &&
                                          AlphaWidgetContainer.field_J != 2 &&
                                          AlphaWidgetContainer.field_J != 5) {
                                          var4 = 0;
                                        } else {
                                          var4 = 4;
                                        }
                                      }
                                    } else {
                                      if (var5 == 16) {
                                        if (this.field_o.isActivationRequested((byte) 112)) {
                                          MineAudioAndAssetSupport.field_c = true;
                                          EmailAvailabilityQuery.field_b = this.field_n;
                                          if (8 == this.field_n) {
                                            MineHintPopup.field_v = 3;
                                          } else {
                                            if (this.field_n == 6 &&
                                              MineProgressSupport.hasNewAchievementFlags(-20144)) {
                                              MineHintPopup.field_v = 5;
                                            } else {
                                              if (9 == this.field_n) {
                                                MineHintPopup.field_v = 9;
                                              } else {
                                                MineHintPopup.field_v = 2;
                                              }
                                            }
                                          }
                                        }
                                      } else {
                                        if (var5 == 6) {
                                          if (this.field_o.isHomePressed(-96)) {
                                            QuickChatPhrase.setGameMusicVolume(0, (byte) 97);
                                          }
                                          if (this.field_o.isEndPressed(98)) {
                                            QuickChatPhrase.setGameMusicVolume(256, (byte) 89);
                                          }
                                          if (this.field_o.isPointerHeld((byte) 77)) {
                                            var5 = 8;
                                            if (AccountFormState.field_c == 2) {
                                              var5 += 20;
                                            }
                                            var6 = -var5 - 134 + RasterTargetSnapshot.field_w;
                                            if (var6 > 0) {
                                              if (144 <= var6) {
                                                QuickChatPhrase.setGameMusicVolume(256, (byte) 62);
                                              } else {
                                                QuickChatPhrase.setGameMusicVolume(256 * var6 / 144, (byte) 68);
                                              }
                                            } else {
                                              QuickChatPhrase.setGameMusicVolume(0, (byte) 54);
                                            }
                                          }
                                          if (this.field_o.isLeftPressed(-95)) {
                                            LoginPanel.decreaseMusicVolumeStep(param0 - 403);
                                          }
                                          if (this.field_o.isRightPressed((byte) 126)) {
                                            MineStoryText.increaseMusicVolumeStep((byte) -94);
                                          }
                                        } else {
                                          if (22 == var5) {
                                            if (this.field_o.isActivationRequested((byte) -87)) {
                                              PlaceEffluviumOreEditorTool.field_a = true;
                                              var4 = 10;
                                            }
                                          } else {
                                            if (var5 != 23) {
                                              if (var5 != 14) {
                                                if (var5 != 21) {
                                                  if (var5 != 24 &&
                                                    var5 != 20) {
                                                    if (var5 == 4) {
                                                      if (!(!this.field_o.isActivationRequested((byte) -45))) {
                                                        MusicPatchEnvelope.leaveFullscreenAndRestoreCanvasFocus((byte) 73);
                                                        try {
                                                          SocketArchiveNetworkClient.openQuitPage(13, RichTextLayout.getActiveApplet(param0 - 555));
                                                        } catch (java.lang.Exception decompiledCaughtParameter0) {
                                                          decompiledCaughtException = decompiledCaughtParameter0;
                                                          var5_ref_Exception = (Exception) (Object) decompiledCaughtException;
                                                          var5_ref_Exception.printStackTrace();
                                                        }
                                                      }
                                                    } else {
                                                      if (var5 == 13) {
                                                        if (!(!this.field_o.isActivationRequested((byte) -57))) {
                                                          var4 = -1;
                                                          MineMusicSelection.field_c = true;
                                                        }
                                                      } else {
                                                        if ((var5 == 5)) {
                                                          if (this.field_o.isHomePressed(-94)) {
                                                            DraggableWidgetContainer.setSoundEffectVolume(-124, 0);
                                                          }
                                                          if (this.field_o.isEndPressed(-64)) {
                                                            DraggableWidgetContainer.setSoundEffectVolume(-107, 256);
                                                          }
                                                          if (this.field_o.isPointerHeld((byte) 77)) {
                                                            var5 = 8;
                                                            if (AccountFormState.field_c == 2) {
                                                              var5 += 20;
                                                            }
                                                            var6 = RasterTargetSnapshot.field_w - (var5 + 134);
                                                            if (var6 <= 0) {
                                                              EmailLoginCredentials.field_f = 0;
                                                            } else {
                                                              if (144 <= var6) {
                                                                EmailLoginCredentials.field_f = 256;
                                                              } else {
                                                                EmailLoginCredentials.field_f = var6 * 256 / 144;
                                                              }
                                                            }
                                                          }
                                                          if (this.field_o.isLeftPressed(112)) {
                                                            QuickChatPhrase.decreaseSoundEffectVolumeStep(false);
                                                          }
                                                          if (!(!this.field_o.isRightPressed((byte) 127))) {
                                                            PlaceIceEditorTool.increaseSoundEffectVolume(60);
                                                          }
                                                        }
                                                      }
                                                    }
                                                    decompiledFrameRemainder0 = false;
                                                  }
                                                } else {
                                                  decompiledFrameRemainder0 = !(PlaceMythEditorTool.field_a <= 0);
                                                  if (decompiledFrameRemainder0) {
                                                    decompiledFrameRemainder0 = !(!AwtRasterBuffer.field_b);
                                                  }
                                                }
                                                if ((decompiledFrameRemainder0) &&
                                                  (this.field_o.isActivationRequested((byte) 122))) {
                                                  if (var3 != 20 &&
                                                    24 != var3 &&
                                                    0 < PlaceMythEditorTool.field_a) {
                                                    if (21 == var3) {
                                                      DialogFadeOutState.field_f = 1;
                                                    }
                                                  } else {
                                                    decompiledFrameRemainder0 = !(!GuestPlayConfirmationForm.field_S);
                                                    if (decompiledFrameRemainder0) {
                                                      DialogFadeOutState.field_f = 0;
                                                    }
                                                  }
                                                  if (decompiledFrameRemainder0) {
                                                    if (HighscoreAndContactSupport.hasLoadedHighscoreEntry(DialogFadeOutState.field_f, param0 ^ 469) ||
                                                      MarkerSlider.isMineAchievementUnlocked((byte) 10, 27)) {
                                                      AchievementPopupEntry.field_n = AchievementPopupEntry.field_n + 1;
                                                    }
                                                    if (!HintAndKeyboardSupport.field_c) {
                                                      BeveledFrameFactory.field_b = false;
                                                      if (0 == AchievementPopupEntry.field_n) {
                                                        BeveledFrameFactory.field_b = true;
                                                        if (BeveledFrameFactory.field_b) {
                                                          stackIn_209_0 = !(AgeValidator.haveAllApplicableMineHintsBeenSeen(122));
                                                          BeveledFrameFactory.field_b = stackIn_209_0;
                                                        }
                                                      }
                                                      OutgoingGamePacketState.field_b[1] = null;
                                                      OutgoingGamePacketState.field_b[0] = null;
                                                      GzipDecompressor.field_b.field_Q = new MinerMarket(GzipDecompressor.field_b, this.field_o.field_d);
                                                      var4 = -1;
                                                      MineMusicSelection.field_c = true;
                                                    } else {
                                                      OutgoingGamePacketState.field_b[1] = null;
                                                      OutgoingGamePacketState.field_b[0] = null;
                                                      GzipDecompressor.field_b.field_Q = new MinerMarket(GzipDecompressor.field_b, this.field_o.field_d);
                                                      var4 = -1;
                                                      MineMusicSelection.field_c = true;
                                                    }
                                                  }
                                                }
                                              } else {
                                                if (this.field_o.isActivationRequested((byte) 125)) {
                                                  PlaceEffluviumOreEditorTool.field_a = true;
                                                  var4 = 9;
                                                }
                                              }
                                            } else {
                                              if (this.field_o.isActivationRequested((byte) -72)) {
                                                PlaceEffluviumOreEditorTool.field_a = true;
                                                var4 = 11;
                                              }
                                            }
                                          }
                                        }
                                      }
                                    }
                                  } else {
                                    if (this.field_o.isActivationRequested((byte) -46)) {
                                      var4 = 4;
                                      PlaceEffluviumOreEditorTool.field_a = true;
                                      stackIn_142_0 = ExpansionPanelState.field_a;
                                      stackIn_143_1 = !(LoadingTextAndAccountLabels.getTicksSinceMouseInput(-4440) >= LabeledCheckboxRenderer.getKeyboardTickCount(58));
                                      ((MembershipExpansionPanel) (Object) stackIn_142_0).resetExpansionSlideshow(stackIn_143_1, true);
                                    }
                                  }
                                } else {
                                  if (this.field_o.isActivationRequested((byte) -101) &&
                                    this.field_k > 0 &&
                                    !this.isMenuPanelTransitionActive(121)) {
                                    this.field_g = this.field_k;
                                    this.beginMenuPanelTransition(1, param0 - 970);
                                    this.field_k = this.field_k - 1;
                                    this.field_p = true;
                                  }
                                }
                              }
                            } else {
                              if (this.field_o.isActivationRequested((byte) 108)) {
                                PlaceEffluviumOreEditorTool.field_a = true;
                                var4 = 1;
                              }
                            }
                          } else {
                            if (this.field_o.isActivationRequested((byte) 27) &&
                              !this.isMenuPanelTransitionActive(99)) {
                              this.beginMenuPanelTransition(3, -502);
                              this.field_i = (1 + this.field_i) % 2;
                              stackIn_127_1 = (RasterTargetSnapshot.field_w > 468) && (520 > RasterTargetSnapshot.field_w);
                              this.field_p = stackIn_127_1;
                            }
                          }
                        } else {
                          if (this.field_o.isActivationRequested((byte) 126)) {
                            if (this.field_n != 5) {
                              var4 = (!IncomingGamePacketState.isGuestSession(false)) ? 2 : 7;
                            } else {
                              var4 = 2;
                              MembershipExpansionPanel.initializeExpansionMenuSelection(AchievementPopupEntry.field_o, (byte) -93);
                            }
                            PlaceEffluviumOreEditorTool.field_a = true;
                          }
                        }
                      } else {
                        if (this.field_o.isActivationRequested((byte) 115) &&
                          !this.isMenuPanelTransitionActive(111) &&
                          this.field_f != 1) {
                          this.field_g = this.field_f;
                          this.beginMenuPanelTransition(2, -502);
                          this.field_f = 1;
                        }
                      }
                    } else {
                      if (this.field_o.isActivationRequested((byte) 113) &&
                        !this.isMenuPanelTransitionActive(123) &&
                        this.field_f != 2) {
                        this.field_g = this.field_f;
                        this.beginMenuPanelTransition(2, -502);
                        this.field_f = 2;
                      }
                    }
                  } else {
                    if (this.field_o.isActivationRequested((byte) 112)) {
                      IncomingGamePacketState.resetTutorialHints(-62);
                    }
                  }
                } else {
                  if (this.field_o.isActivationRequested((byte) -9) &&
                    !this.isMenuPanelTransitionActive(param0 ^ 446) &&
                    this.field_f != 0) {
                    this.field_g = this.field_f;
                    this.beginMenuPanelTransition(2, param0 - 970);
                    this.field_f = 0;
                  }
                }
              } else {
                if (this.field_o.isActivationRequested((byte) 10)) {
                  if (null != MineMenuInitialization.field_d) {
                    MusicPatchEnvelope.leaveFullscreenAndRestoreCanvasFocus((byte) -122);
                  } else {
                    LoginPanel.requestFullscreenFromMenu(-64);
                  }
                }
              }
            } else {
              if (this.field_o.isActivationRequested((byte) 16)) {
                HintAndKeyboardSupport.field_c = true;
                if (BeveledFrameFactory.field_b) {
                  TextLineMetrics.clearMineHintPopups((byte) -125);
                }
                stackIn_87_0 = !(BeveledFrameFactory.field_b);
                BeveledFrameFactory.field_b = stackIn_87_0;
              }
            }
          } else {
            if (this.field_o.isActivationRequested((byte) -3)) {
              PlaceRockEditorTool.setMineRunEndState((byte) -38, 6);
              GzipDecompressor.field_b.captureReplayPromptPointer(param0 ^ 428);
              var4 = -1;
              MineMusicSelection.field_c = true;
            }
          }
        }
        return var4;
    }

    final boolean allowsPageTransition(int param0) {
        if (param0 >= -29) {
          return true;
        }
        return true;
    }

    final static void loadMineDepthProfiles(PacketBuffer param0, byte param1, PacketBuffer param2) {
        MineDepthProfile[] array$0 = null;
        MineDepthProfile dupTemp$3 = null;
        MineDepthProfile[] array$1 = null;
        MineDepthProfile dupTemp$2 = null;
        RuntimeException stackIn_77_0 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
        StringBuilder stackIn_80_1 = null;
        String stackIn_81_2 = null;
        RuntimeException decompiledCaughtException = null;
        MineDepthProfile[] var3 = null;
        RuntimeException var3_ref = null;
        String[][] var4 = null;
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
        int var17_int = 0;
        MineDepthProfile[] var17 = null;
        int var18 = 0;
        MineDepthProfile var18_ref_ql = null;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        MineDepthProfile var24 = null;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        String[][] var28 = null;
        MineDepthProfile[] var29 = null;
        String[][] var30 = null;
        String[][] var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17_intLifetime1;
        int var23Lifetime1;
        var25 = MinerDisturbance.field_ab;
        try {
          array$0 = new MineDepthProfile[MineTile.field_N[0]];
          DequeWidgetContainer.field_H[0] = array$0;
          var29 = array$0;
          var3 = var29;
          var28 = CsvAndClientPacketSupport.parseCsvTable(65, param2);
          var4 = var28;
          var5 = -1;
          if (param1 != 0) {
            return;
          }
          var6 = -1;
          var7 = -1;
          var8 = -1;
          var9 = -1;
          var10 = -1;
          var11 = -1;
          var12 = -1;
          var13 = -1;
          var14 = -1;
          var15 = -1;
          var16 = -1;
          for (var17_int = 0; var28[0].length > var17_int; var17_int++) {
            if (var28[0][var17_int].equalsIgnoreCase("Iron Prob")) {
              var5 = var17_int;
            } else {
              if (!var28[0][var17_int].equalsIgnoreCase("Silver Prob")) {
                if (!var28[0][var17_int].equalsIgnoreCase("Gold Prob")) {
                  if (!var28[0][var17_int].equalsIgnoreCase("Effluvium Prob")) {
                    if (!var28[0][var17_int].equalsIgnoreCase("Diamond Prob")) {
                      if (!var28[0][var17_int].equalsIgnoreCase("Boulder Prob")) {
                        if (var28[0][var17_int].equalsIgnoreCase("Hole Prob")) {
                          var11 = var17_int;
                        } else {
                          if (!var28[0][var17_int].equalsIgnoreCase("Water Cell")) {
                            if (!var28[0][var17_int].equalsIgnoreCase("Gas Cell")) {
                              if (!var28[0][var17_int].equalsIgnoreCase("Random Water Cell")) {
                                if (!var28[0][var17_int].equalsIgnoreCase("Random Gas Cell")) {
                                  if (var28[0][var17_int].equalsIgnoreCase("Central Hole")) {
                                    var16 = var17_int;
                                  }
                                } else {
                                  var15 = var17_int;
                                }
                              } else {
                                var13 = var17_int;
                              }
                            } else {
                              var14 = var17_int;
                            }
                          } else {
                            var12 = var17_int;
                          }
                        }
                      } else {
                        var10 = var17_int;
                      }
                    } else {
                      var9 = var17_int;
                    }
                  } else {
                    var8 = var17_int;
                  }
                } else {
                  var7 = var17_int;
                }
              } else {
                var6 = var17_int;
              }
            }
          }
          var26 = 0;
          var17_intLifetime1 = var26;
          while (var29.length > var26) {
            dupTemp$3 = new MineDepthProfile();
            var3[var26] = dupTemp$3;
            var18_ref_ql = dupTemp$3;
            var18_ref_ql.field_o[0] = Integer.parseInt(var4[var26 + 1][var5]);
            var18_ref_ql.field_o[1] = Integer.parseInt(var4[var26 + 1][var6]);
            var18_ref_ql.field_o[2] = Integer.parseInt(var4[var26 + 1][var7]);
            var18_ref_ql.field_o[3] = Integer.parseInt(var4[var26 + 1][var8]);
            var18_ref_ql.field_o[4] = Integer.parseInt(var4[1 + var26][var9]);
            var18_ref_ql.field_e = Integer.parseInt(var4[1 + var26][var10]);
            var18_ref_ql.field_d = Integer.parseInt(var4[1 + var26][var11]);
            var18_ref_ql.field_f = Boolean.valueOf(var4[var26 + 1][var14]).booleanValue();
            var18_ref_ql.field_k = Boolean.valueOf(var4[var26 + 1][var12]).booleanValue();
            var18_ref_ql.field_i = Boolean.valueOf(var4[var26 + 1][var13]).booleanValue();
            var18_ref_ql.field_b = Boolean.valueOf(var4[var26 + 1][var15]).booleanValue();
            var18_ref_ql.field_n = Boolean.valueOf(var4[1 + var26][var16]).booleanValue();
            var26++;
          }
          array$1 = new MineDepthProfile[MineTile.field_N[1]];
          DequeWidgetContainer.field_H[1] = array$1;
          var17 = array$1;
          var8Lifetime1 = -1;
          var12Lifetime1 = -1;
          var6Lifetime1 = -1;
          var7Lifetime1 = -1;
          var15Lifetime1 = -1;
          var13Lifetime1 = -1;
          var16Lifetime1 = -1;
          var30 = CsvAndClientPacketSupport.parseCsvTable(65, param0);
          var4Lifetime1 = var30;
          var10Lifetime1 = -1;
          var5Lifetime1 = -1;
          var14Lifetime1 = -1;
          var11Lifetime1 = -1;
          var9Lifetime1 = -1;
          var18 = -1;
          var19 = -1;
          var20 = -1;
          var21 = -1;
          var22 = -1;
          for (var23 = 0; var23 < var30[0].length; var23++) {
            if (var30[0][var23].equalsIgnoreCase("Iron Prob")) {
              var5Lifetime1 = var23;
            } else {
              if (!var30[0][var23].equalsIgnoreCase("Silver Prob")) {
                if (!var30[0][var23].equalsIgnoreCase("Gold Prob")) {
                  if (!var30[0][var23].equalsIgnoreCase("Effluvium Prob")) {
                    if (var30[0][var23].equalsIgnoreCase("Diamond Prob")) {
                      var9Lifetime1 = var23;
                    } else {
                      if (!var30[0][var23].equalsIgnoreCase("Boulder Prob")) {
                        if (!var30[0][var23].equalsIgnoreCase("Hole Prob")) {
                          if (!var30[0][var23].equalsIgnoreCase("Water Cell")) {
                            if (!var30[0][var23].equalsIgnoreCase("Gas Cell")) {
                              if (!var30[0][var23].equalsIgnoreCase("Random Water Cell")) {
                                if (var30[0][var23].equalsIgnoreCase("Oil Cell")) {
                                  var18 = var23;
                                } else {
                                  if (!var30[0][var23].equalsIgnoreCase("Earth Prob")) {
                                    if (var30[0][var23].equalsIgnoreCase("Freeze Prob")) {
                                      var19 = var23;
                                    } else {
                                      if (var30[0][var23].equalsIgnoreCase("Random Gas Cell")) {
                                        var15Lifetime1 = var23;
                                      } else {
                                        if (!var30[0][var23].equalsIgnoreCase("Monster Is Walrus")) {
                                          if (var30[0][var23].equalsIgnoreCase("Has Penguin")) {
                                            var22 = var23;
                                          } else {
                                            if (var30[0][var23].equalsIgnoreCase("Central Hole")) {
                                              var16Lifetime1 = var23;
                                            }
                                          }
                                        } else {
                                          var21 = var23;
                                        }
                                      }
                                    }
                                  } else {
                                    var20 = var23;
                                  }
                                }
                              } else {
                                var13Lifetime1 = var23;
                              }
                            } else {
                              var14Lifetime1 = var23;
                            }
                          } else {
                            var12Lifetime1 = var23;
                          }
                        } else {
                          var11Lifetime1 = var23;
                        }
                      } else {
                        var10Lifetime1 = var23;
                      }
                    }
                  } else {
                    var8Lifetime1 = var23;
                  }
                } else {
                  var7Lifetime1 = var23;
                }
              } else {
                var6Lifetime1 = var23;
              }
            }
          }
          var27 = 0;
          var23Lifetime1 = var27;
          while (var27 < var17.length) {
            dupTemp$2 = new MineDepthProfile();
            var17[var27] = dupTemp$2;
            var24 = dupTemp$2;
            var24.field_o[0] = Integer.parseInt(var4Lifetime1[var27 + 1][var5Lifetime1]);
            var24.field_o[1] = Integer.parseInt(var4Lifetime1[1 + var27][var6Lifetime1]);
            var24.field_o[2] = Integer.parseInt(var4Lifetime1[var27 + 1][var7Lifetime1]);
            var24.field_o[3] = Integer.parseInt(var4Lifetime1[var27 + 1][var8Lifetime1]);
            var24.field_o[4] = Integer.parseInt(var4Lifetime1[1 + var27][var9Lifetime1]);
            var24.field_o[5] = Integer.parseInt(var4Lifetime1[1 + var27][var19]);
            var24.field_e = Integer.parseInt(var4Lifetime1[var27 + 1][var10Lifetime1]);
            var24.field_d = Integer.parseInt(var4Lifetime1[var27 + 1][var11Lifetime1]);
            var24.field_l = Integer.parseInt(var4Lifetime1[var27 + 1][var20]);
            var24.field_a = Boolean.valueOf(var4Lifetime1[var27 + 1][var18]).booleanValue();
            var24.field_f = Boolean.valueOf(var4Lifetime1[var27 + 1][var14Lifetime1]).booleanValue();
            var24.field_k = Boolean.valueOf(var4Lifetime1[var27 + 1][var12Lifetime1]).booleanValue();
            var24.field_i = Boolean.valueOf(var4Lifetime1[var27 + 1][var13Lifetime1]).booleanValue();
            var24.field_b = Boolean.valueOf(var4Lifetime1[var27 + 1][var15Lifetime1]).booleanValue();
            var24.field_h = Boolean.valueOf(var4Lifetime1[var27 + 1][var21]).booleanValue();
            var24.field_g = Boolean.valueOf(var4Lifetime1[var27 + 1][var22]).booleanValue();
            var24.field_n = Boolean.valueOf(var4Lifetime1[1 + var27][var16Lifetime1]).booleanValue();
            var27++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_77_0 = var3_ref;
          stackIn_77_1 = new StringBuilder().append("ml.R(");
          if (param0 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          stackIn_80_1 = ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_81_2 = "null";
          } else {
            stackIn_81_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_77_0), ((StringBuilder) (Object) stackIn_80_1).append(stackIn_81_2).append(')').toString());
        }
    }

    final void setHighscoreVolcanoMode(byte param0, int param1) {
        if (param0 != 7) {
          this.drawMenuPage(120, -118, -86);
        }
        this.field_i = param1;
    }

    final void drawMenuPage(int param0, int param1, int param2) {
        int stackIn_25_1 = 0;
        boolean stackIn_26_2 = false;
        int stackIn_30_1 = 0;
        boolean stackIn_31_2 = false;
        Object stackIn_33_0;
        int stackIn_33_3;
        int stackIn_33_4;
        Object stackIn_34_0;
        boolean stackIn_34_5;
        boolean stackIn_37_0;
        int stackIn_37_1;
        boolean stackIn_37_2;
        int stackIn_37_3;
        boolean stackIn_38_4 = false;
        int stackIn_49_1 = 0;
        int stackIn_49_2 = 0;
        Object stackIn_50_0;
        boolean stackIn_50_3;
        int stackIn_65_1 = 0;
        boolean stackIn_66_2 = false;
        int var4;
        int var5;
        int var6;
        int var7;
        int var4Lifetime1;
        var7 = MinerDisturbance.field_ab;
        if (param1 != -22674) {
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        var5 = this.field_n;
        if (2 == var5) {
          if (this.isMenuPanelTransitionActive(96)) {
            var5 = this.field_g;
            if (this.field_j == 3) {
              var5 = this.field_f;
            }
            stackIn_25_1 = param2;
            stackIn_26_2 = !(this.field_p);
            this.drawHighscorePanel(stackIn_25_1, stackIn_26_2, var5, (byte) 121);
            this.drawHighscorePanel(param2, this.field_p, this.field_f, (byte) 121);
            for (var6 = 0; this.field_r.length > var6; var6++) {
              stackIn_30_1 = param2;
              stackIn_31_2 = (var6 == this.field_o.field_e);
              stackIn_33_0 = this;
              stackIn_33_3 = 95;
              stackIn_33_4 = var6;
              if (this.field_p) {
                stackIn_34_0 = this;
                stackIn_34_5 = false;
              } else {
                stackIn_34_0 = this;
                stackIn_34_5 = true;
              }
              this.drawMenuOption(stackIn_30_1, stackIn_31_2, (byte) stackIn_33_3, stackIn_33_4, stackIn_34_5);
            }
          } else {
            this.drawHighscorePanel(param2, false, this.field_f, (byte) 121);
          }
        } else {
          if (var5 != 8 &&
            var5 != 3) {
            if (var5 == 5) {
              IntegerArrayQuery.drawAchievementGridWithIntGuard(true, -59, false, param2, false);
            } else {
              if (var5 == 7) {
                this.drawNoHighscoresPanel(80, param2);
              } else {
                if (1 == var5) {
                  if (!this.isMenuPanelTransitionActive(121)) {
                    this.drawMineStoryPage(this.field_k, param1 + 22674, false, param2);
                  } else {
                    stackIn_49_1 = this.field_g;
                    stackIn_49_2 = 0;
                    if (this.field_p) {
                      stackIn_50_0 = this;
                      stackIn_50_3 = false;
                    } else {
                      stackIn_50_0 = this;
                      stackIn_50_3 = true;
                    }
                    this.drawMineStoryPage(stackIn_49_1, stackIn_49_2, stackIn_50_3, param2);
                    this.drawMineStoryPage(this.field_k, 0, this.field_p, param2);
                  }
                } else {
                  if (var5 == 6) {
                    this.drawUnsavedResultsPanel(param2, (byte) -125);
                  } else {
                    if (var5 == 11) {
                      SoftwareRasterizer.setClip(-param2, 0, 640, 480);
                      ExpansionPanelState.field_a.drawMembershipExpansionPanel(117);
                      SoftwareRasterizer.resetClip();
                    } else {
                      if (var5 != 4) {
                        if ((var5 == 9)) {
                          var4 = 640 + param2 - 640;
                          SingleChildWidgetContainer.field_G.draw(320 + var4 - (SingleChildWidgetContainer.field_G.field_x >> 1), 15);
                        }
                      } else {
                        GameAppletShell.field_m.draw(param2, 0);
                        if (!DefaultTextWidgetRenderer.isGuestOrAccountValueMissing(112)) {
                          FullscreenFocusCanvas.field_c.draw(640 - (FullscreenFocusCanvas.field_c.field_x + param2), -FullscreenFocusCanvas.field_c.field_A + 480);
                        } else {
                          if (!SessionTransitionSupport.field_e) {
                            RequiredMineHintGate.field_c.draw(-param2 + 640 - RequiredMineHintGate.field_c.field_x, -RequiredMineHintGate.field_c.field_A + 480);
                          } else {
                            var5 = -KeyboardInputHandler.field_a.field_A + 480;
                            var6 = -param2 + (-KeyboardInputHandler.field_a.field_x + 640);
                            KeyboardInputHandler.field_a.draw(var6, 10 * (GuestPlayConfirmationForm.field_R / 20) + var5);
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_37_0 = false;
            stackIn_37_1 = 43;
            stackIn_37_2 = false;
            stackIn_37_3 = param2;
            stackIn_38_4 = (MinerMarket.field_w == 0);
            if (!IntegerArrayQuery.drawAchievementGridWithIntGuard(stackIn_37_0, stackIn_37_1, stackIn_37_2, stackIn_37_3, stackIn_38_4) &&
              IncomingGamePacketState.isGuestSession(false)) {
              if (this.field_n != 8) {
                MineAchievementMenu.field_d.drawParagraph(AccountConnectionResources.field_c, 170 - param2, 230, 300, 60, 1, -1, 1, 0, 0);
              } else {
                MineAchievementMenu.field_d.drawParagraph(ArchiveProvider.field_d, 220 - param2, 320, 200, 60, 1, -1, 1, 0, 0);
              }
            }
          }
        }
        if (this.field_n != 11) {
          for (var4Lifetime1 = 0; var4Lifetime1 < this.field_r.length; var4Lifetime1++) {
            stackIn_65_1 = param2;
            stackIn_66_2 = (this.field_o.field_e == var4Lifetime1);
            this.drawMenuOption(stackIn_65_1, stackIn_66_2, (byte) 85, var4Lifetime1, false);
          }
        }
    }

    final void resetMenuPage(byte param0) {
        this.field_k = 0;
        int var2 = -87 / ((-10 - param0) / 43);
        this.resetMenuPanelTransition(-111);
    }

    private final void drawMineStoryPage(int param0, int param1, boolean param2, int param3) {
        int stackIn_3_0 = 0;
        int stackIn_4_1 = 0;
        int stackIn_8_0 = 0;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int[] var13_ref_int__;
        int var14;
        int var15;
        int var16;
        int[] var17;
        int[] var18;
        String[] var19;
        int[] var20;
        int[] var23;
        BinaryBitmapFont var25;
        String var26;
        BinaryBitmapFont var28;
        String var29;
        int[] var30;
        int var7Lifetime1;
        int var11Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        var16 = MinerDisturbance.field_ab;
        var19 = MineStoryText.field_b[param0];
        if (!this.field_p) {
          stackIn_8_0 = (param2) ? 0 : 640;
          var7 = stackIn_8_0 + this.field_e;
          var6 = var7 + (-640 - param3) + 125 + 640;
        } else {
          stackIn_3_0 = -this.field_e;
          stackIn_4_1 = (param2) ? -640 : 0;
          var7 = stackIn_3_0 + stackIn_4_1;
          var6 = var7 + param3 + 125;
        }
        AccountTextSupport.field_a.draw(param3 - (-320 + (AccountTextSupport.field_a.field_x >> 1)), 15);
        var7Lifetime1 = 390;
        var8 = MineAchievementMenu.field_d.field_E + MineAchievementMenu.field_d.field_I - 2;
        var9 = PrintMineValueAction.field_a.field_E + PrintMineValueAction.field_a.field_I;
        var10 = param1;
        for (var11 = 0; var19.length > var11; var11++) {
          var10 = var10 + MineAchievementMenu.field_d.lineCount(var19[var11], var7Lifetime1);
        }
        var10 = var10 * var8;
        var10 = var10 + (4 + var9);
        if (param0 != 2) {
          if (param0 != 4) {
            if (param0 == 5) {
              var10 = var10 + 5 * var8;
            }
          } else {
            var10 = var10 + 3 * var8;
          }
        } else {
          var10 = var10 - 5 * var8;
        }
        ArchiveIndex.drawNineSliceFrame(90, var10 + 50, var6 - 30, 450, (byte) 53, IndexedSpriteState.field_d);
        if (3 == param0) {
          var7Lifetime1 -= 32;
          var6 += 32;
        }
        regionExit1: {
          var11Lifetime1 = 130;
          PrintMineValueAction.field_a.drawString(AccountTextInput.field_f[param0], var6, var11Lifetime1, 1, -1);
          var11Lifetime1 = var11Lifetime1 + var9;
          if (param0 == 1) {
            for (var12 = 0; var19.length > var12; var12++) {
              if (var12 != 0) {
                if (var12 != 1) {
                  if (var12 != 2) {
                    var13 = MineAchievementMenu.field_d.wrapText(var19[var12], CheckboxWidget.field_N, MineEntity.field_a);
                    for (var14 = 0; var14 < var13; var14++) {
                      MineAchievementMenu.field_d.drawString(MineEntity.field_a[var14], var6 - (-var7Lifetime1 + CheckboxWidget.field_N[var14]), var11Lifetime1, 1, -1);
                      var11Lifetime1 = var11Lifetime1 + var8;
                    }
                  } else {
                    var11Lifetime1 = var11Lifetime1 + var8 * MineAchievementMenu.field_d.drawParagraph(var19[var12], var6, var11Lifetime1 - MineAchievementMenu.field_d.field_I, var7Lifetime1, 480, 1, -1, 0, 0, var8);
                    var11Lifetime1 = var11Lifetime1 + var8;
                    FillGasEditorTool.field_a.draw(var6, var11Lifetime1);
                  }
                } else {
                  var11Lifetime1 = var11Lifetime1 + MineAchievementMenu.field_d.drawParagraph(var19[var12], var6 + 40, -MineAchievementMenu.field_d.field_I + var11Lifetime1, var7Lifetime1 - 40, 480, 1, -1, 0, 0, var8) * var8;
                  var11Lifetime1 = var11Lifetime1 + var8;
                }
              } else {
                MineAchievementMenu.field_d.drawParagraph(var19[var12], var6, var11Lifetime1 - MineAchievementMenu.field_d.field_I, 40, 480, 1, -1, 0, 0, var8);
              }
            }
          } else if (param0 == 2) {
            var12 = 0;
            for (var13 = 0; var13 < var19.length; var13++) {
              if (var13 != 3 &&
                7 != var13) {
                if (var13 == 0) {
                  MarkerSliderRenderer.field_j[0].drawOpaque(var6 + 180, var11Lifetime1 - 20);
                  MarkerSliderRenderer.field_j[1].drawOpaque(214 + var6, var11Lifetime1 - 20);
                  MarkerSliderRenderer.field_j[2].drawOpaque(var6 + 180, 14 + var11Lifetime1);
                } else {
                  if (var13 == 4) {
                    MarkerSliderRenderer.field_j[13].drawOpaque(var6 + 180, -20 + var11Lifetime1);
                    MarkerSliderRenderer.field_j[14].drawOpaque(var6 + 180, 14 + var11Lifetime1);
                  }
                }
                var14 = var6;
                if (0 != var13 &&
                  var13 != 4) {
                  if (var13 != 1 &&
                    var13 != 5) {
                    var14 += 260;
                  } else {
                    var14 += 60;
                  }
                } else {
                  var14 += 0;
                }
                var15 = MineAchievementMenu.field_d.drawParagraph(var19[var13], var14, var11Lifetime1 - MineAchievementMenu.field_d.field_I, var7Lifetime1 / 3, 480, 1, -1, 0, 0, var8);
                var12 = Math.max(var12, var15);
                if (2 == var13 ||
                  6 == var13) {
                  var11Lifetime1 = var11Lifetime1 + var8 * (var12 + 1);
                  var12 = 0;
                }
              } else {
                var11Lifetime1 = var11Lifetime1 + (1 + MineAchievementMenu.field_d.drawParagraph(var19[var13], var6, -MineAchievementMenu.field_d.field_I + var11Lifetime1, var7Lifetime1, 480, 1, -1, 0, 0, var8)) * var8;
              }
            }
          } else if (param0 != 4 &&
            5 != param0) {
            var12 = var6;
            if (param0 == 3) {
              MarkerSliderRenderer.field_j[3].drawOpaque(-33 + var6, 139);
              MarkerSliderRenderer.field_j[4].drawOpaque(-33 + var6, 180);
              MarkerSliderRenderer.field_j[5].drawOpaque(-33 + var6, 222);
              MarkerSliderRenderer.field_j[7].drawOpaque(var6 - 33, 258);
              MarkerSliderRenderer.field_j[6].drawOpaque(var6 - 33, 291);
              var12 += 5;
              var6 -= 32;
            }
            for (var13 = 0; var13 < var19.length; var13++) {
              var11Lifetime1 = var11Lifetime1 + MineAchievementMenu.field_d.drawParagraph(var19[var13], var12, var11Lifetime1 - MineAchievementMenu.field_d.field_I, var7Lifetime1, 480, 1, -1, 0, 0, var8) * var8;
            }
          } else if (4 == param0) {
            var7Lifetime1 -= 32;
            var6 += 32;
            var12 = 0;
            var18 = new int[2];
            var30 = var18;
            while (var12 < 2) {
              var18[var12] = -15 + var11Lifetime1;
              var11Lifetime1 = var11Lifetime1 + MineAchievementMenu.field_d.drawParagraph(var19[var12], 5 + var6, -MineAchievementMenu.field_d.field_I + var11Lifetime1, var7Lifetime1, 480, 1, -1, 0, 0, var8) * var8;
              var11Lifetime1 = var11Lifetime1 + var8;
              var12++;
            }
            var6 -= 32;
            var7Lifetime1 += 32;
            while (var12 < var19.length) {
              var11Lifetime1 = var11Lifetime1 + var8 * MineAchievementMenu.field_d.drawParagraph(var19[var12], var6, -MineAchievementMenu.field_d.field_I + var11Lifetime1, var7Lifetime1, 480, 1, -1, 0, 0, var8);
              var12++;
            }
            MarkerSliderRenderer.field_j[8].drawOpaque(-1 + var6, var30[0]);
            MarkerSliderRenderer.field_j[9].drawOpaque(-1 + var6, var30[1]);
          } else {
            if (param0 != 5) {
              var26 = param0 + 1 + "/" + 7;
              var25 = PrintMineValueAction.field_a;
              var14 = 345 + var6;
              var15 = var25.field_E + var25.field_I + 90;
              var25.drawString(var26, var14, var25.field_N + var15, 1, -1);
              break regionExit1;
            }
            var12 = 0;
            var11Lifetime1 = var11Lifetime1 + MineAchievementMenu.field_d.drawParagraph(var19[var12], var6, var11Lifetime1 - MineAchievementMenu.field_d.field_I, var7Lifetime1, 480, 1, -1, 0, 0, var8) * var8;
            var7Lifetime1 -= 32;
            var6 += 32;
            var12++;
            var11Lifetime1 = var11Lifetime1 + var8;
            var23 = new int[4];
            var20 = var23;
            var17 = var20;
            var13_ref_int__ = var17;
            while (var12 < 5) {
              var17[-1 + var12] = -15 + var11Lifetime1;
              var14 = MineAchievementMenu.field_d.drawParagraph(var19[var12], 5 + var6, var11Lifetime1 - MineAchievementMenu.field_d.field_I, var7Lifetime1, 480, 1, -1, 0, 0, var8);
              if (var14 == 1) {
                var14++;
              }
              var11Lifetime1 = var11Lifetime1 + var8 * var14;
              var11Lifetime1 = var11Lifetime1 + var8;
              var12++;
            }
            var6 -= 32;
            MarkerSliderRenderer.field_j[10].drawOpaque(var6 - 1, var23[0]);
            MarkerSliderRenderer.field_j[11].drawOpaque(-1 + var6, var23[1]);
            MarkerSliderRenderer.field_j[12].drawOpaque(-1 + var6, var23[2]);
            MarkerSliderRenderer.field_j[15].drawOpaque(-1 + var6, var23[3]);
          }
          var29 = param0 + 1 + "/" + 7;
          var28 = PrintMineValueAction.field_a;
          var14Lifetime1 = 345 + var6;
          var15Lifetime1 = var28.field_E + var28.field_I + 90;
          var28.drawString(var29, var14Lifetime1, var28.field_N + var15Lifetime1, 1, -1);
        }
    }

    private final void drawOutlinedMenuText(int param0, int param1, int param2, String param3, int param4, BinaryBitmapFont param5, int param6, int param7, boolean param8) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        try {
          param2 = param2 + this.field_l;
          param5.drawString(param3, -2 + param0, param2, 4, param1);
          param5.drawString(param3, param0 + 2, param2, 4, param1);
          param5.drawString(param3, param0, param2 + 2, 4, param1);
          param5.drawString(param3, param0 - 1, param2 - 1, 4, param1);
          param5.drawString(param3, param0 + 1, param2 + param7, 4, param1);
          param5.drawString(param3, param0 - 1, 1 + param2, 4, param1);
          param5.drawString(param3, 1 + param0, 1 + param2, 4, param1);
          if (param8) {
            param5.drawString(param3, param0, param2, param4, -1);
          } else {
            param5.drawString(param3, param0, param2, param6, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_6_0 = var10;
          stackIn_6_1 = new StringBuilder().append("ml.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    final int handleMenuPageInput(int param0) {
        int stackIn_5_0 = 0;
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = MinerDisturbance.field_ab;
        if (!this.field_b) {
          stackIn_5_0 = (this.field_n != 2) ? 0 : 1;
          boolean decompiledFrameRemainder0 = true;
          var2 = stackIn_5_0;
          if (DelimitedTextField.field_t == 98 &&
            var2 != 0) {
            this.field_o.captureCurrentKey((byte) 126);
            if (!(this.field_o.isPointerHeld((byte) 77))) {
              if (this.field_o.field_e < 0) {
                this.field_o.selectOption(0, 0);
              } else {
                if (this.field_o.field_e == 3) {
                  this.field_o.selectOption(1, 0);
                } else {
                  if (0 >= PlaceMythEditorTool.field_a) {
                    this.field_o.selectOption(3, param0 ^ 1);
                  } else {
                    if (this.field_o.field_e >= 4) {
                      this.field_o.selectOption(3, 0);
                    } else {
                      this.field_o.selectOption(4, param0 ^ 1);
                    }
                  }
                }
              }
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (DelimitedTextField.field_t == 98 &&
              1 == this.field_n &&
              this.field_k == 6) {
              this.field_o.captureCurrentKey((byte) 94);
              if (!(this.field_o.isPointerHeld((byte) 77))) {
                if (this.field_o.field_e < 0) {
                  this.field_o.selectOption(0, 0);
                } else {
                  if (3 >= this.field_o.field_e) {
                    this.field_o.selectOption(3, 0);
                  } else {
                    this.field_o.selectOption(this.field_o.field_e, 0);
                  }
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (DelimitedTextField.field_t == 99 &&
                var2 != 0) {
                this.field_o.captureCurrentKey((byte) 93);
                if (!(this.field_o.isPointerHeld((byte) 77))) {
                  if (this.field_o.field_e == 4) {
                    this.field_o.selectOption(1, 0);
                  } else {
                    if (this.field_o.field_e < 3) {
                      this.field_o.selectOption(3, param0 - 1);
                    } else {
                      if ((this.field_o.field_e == 3)) {
                        if (PlaceMythEditorTool.field_a <= 0) {
                          this.field_o.selectOption(1, param0 ^ 1);
                        } else {
                          this.field_o.selectOption(4, 0);
                        }
                      }
                    }
                  }
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (99 == DelimitedTextField.field_t &&
                  1 == this.field_n &&
                  6 == this.field_k) {
                  this.field_o.captureCurrentKey((byte) 118);
                  if (!(this.field_o.isPointerHeld((byte) 77))) {
                    if (this.field_o.field_e < 0) {
                      this.field_o.selectOption(3, 0);
                    } else {
                      if (this.field_o.field_e < 3) {
                        this.field_o.selectOption(this.field_o.field_e, 0);
                      } else {
                        this.field_o.selectOption(1, 0);
                      }
                    }
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  this.field_o.handleHorizontalNavigation(-4664);
                }
              }
            }
          }
          if (this.field_n == 1) {
            if (this.field_o.field_e == 3 &&
              this.field_k != 6) {
              if (DelimitedTextField.field_t == 97) {
                this.field_o.field_e = 0;
              } else {
                this.field_o.field_e = 2;
              }
            }
            if (2 == this.field_o.field_e &&
              this.field_k == 6 &&
              97 == DelimitedTextField.field_t) {
              this.field_o.field_e = 3;
            }
          }
        } else {
          this.field_o.handleVerticalNavigation((byte) -81);
        }
        if (param0 != 1) {
          field_d = 109;
        }
        var2Lifetime1 = -2;
        if (this.field_o.field_e != -1) {
          var2Lifetime1 = this.activateMenuOption(468, this.field_o.field_e);
        }
        return var2Lifetime1;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 12 % ((32 - param0) / 58);
        field_c = null;
    }

    private final void beginMenuPanelTransition(int param0, int param1) {
        this.field_e = 0;
        this.field_j = param0;
        if (param1 != -502) {
          field_a = 90;
        }
    }

    private final int findVerticalMenuItemAtPoint(int param0, int param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        var6 = MinerDisturbance.field_ab;
        if (param0 != -21377) {
          return 33;
        }
        for (var4 = 0; var4 < this.field_r.length; var4++) {
          var5 = DisplaySupport.field_b.maxLineWidth(GameAppletShell.field_g[var4], 640);
          if (this.field_m - var5 / 2 <= param2 &&
            var5 / 2 + this.field_m > param2 &&
            param1 >= var4 * this.field_l + this.field_q &&
            param1 < DisplaySupport.field_b.field_I + var4 * this.field_l + this.field_q + DisplaySupport.field_b.field_E) {
            return var4;
          }
        }
        return -1;
    }

    private final void resetMenuPanelTransition(int param0) {
        this.field_j = 0;
        this.field_e = -640;
        this.field_p = false;
        int var2 = 122 % ((78 - param0) / 47);
    }

    private final void drawMenuOption(int param0, boolean param1, byte param2, int param3, boolean param4) {
        StringBuilder stackIn_19_0 = null;
        String stackIn_20_1 = null;
        StringBuilder stackIn_24_0 = null;
        String stackIn_25_1 = null;
        int stackIn_51_0 = 0;
        int stackIn_54_0 = 0;
        int stackIn_55_1 = 0;
        int stackIn_62_0 = 0;
        int stackIn_68_0 = 0;
        int var6;
        int var7;
        BinaryBitmapFont var8;
        String var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        Sprite var16_ref_ea;
        int var16;
        int var17;
        int var18;
        int var19;
        String var20;
        int var15Lifetime1;
        int var15Lifetime2;
        int var15Lifetime3;
        int var15Lifetime4;
        int var16Lifetime1;
        int var17Lifetime1;
        int var17Lifetime2;
        int var18Lifetime1;
        int var18Lifetime2;
        String var9Lifetime1;
        String var9Lifetime2;
        var19 = MinerDisturbance.field_ab;
        var6 = this.field_r[param3];
        var7 = this.field_r.length;
        if (this.field_n != 1) {
          if (this.field_n == 2) {
            var7--;
            if (0 < PlaceMythEditorTool.field_a) {
              var7--;
            }
          }
        } else {
          if (0 == this.field_k &&
            11 == var6) {
            return;
          }
          if (6 == this.field_k &&
            var6 == 10) {
            return;
          }
          var7--;
          if (var6 == 18 &&
            this.field_k != 6) {
            return;
          }
          if (var6 == 18) {
            param3 = 0;
            var7 = 1;
          }
        }
        var8 = DisplaySupport.field_b;
        var20 = GameAppletShell.field_g[var6];
        var9 = var20;
        var9Lifetime1 = var20;
        var9Lifetime2 = var20;
        if (var6 == 12) {
          stackIn_19_0 = new StringBuilder().append(var20);
          if (MineMenuInitialization.field_d == null) {
            stackIn_20_1 = MineDebrisParticles.field_a;
          } else {
            stackIn_20_1 = MineSplashSound.field_b;
          }
          var9Lifetime2 = ((StringBuilder) (Object) stackIn_19_0).append(stackIn_20_1).toString();
        }
        if (19 == var6) {
          stackIn_24_0 = new StringBuilder().append(var9Lifetime2);
          if (!BeveledFrameFactory.field_b) {
            stackIn_25_1 = MineDebrisParticles.field_a;
          } else {
            stackIn_25_1 = MineSplashSound.field_b;
          }
          var9Lifetime2 = ((StringBuilder) (Object) stackIn_24_0).append(stackIn_25_1).toString();
        }
        if (var6 == 0 &&
          MinerMarket.field_w == 0 && (this.field_n == 1 ||
          this.field_n == 3)) {
          var9Lifetime2 = MineScoreAndPlayerAssets.field_b;
        }
        if (param2 <= 14) {
          return;
        }
        var12 = 8218369;
        var13 = 16502531;
        var14 = 15885602;
        if (!this.field_b) {
          if ((1 & var7) != 0) {
            var10 = this.field_m - (this.field_l * (var7 / 2) + (-(param3 * this.field_l) - param0));
          } else {
            var15 = this.field_m - this.field_l / 2 - (-1 + var7) / 2 * this.field_l;
            var10 = var15 + param3 * this.field_l + param0;
          }
          var11 = this.field_q;
          if (18 != var6) {
            if (0 == var6 &&
              this.field_n == 2) {
              var10 = this.field_m + param0;
              var11 = var11 + (DisplaySupport.field_b.field_I + DisplaySupport.field_b.field_E);
            }
          } else {
            var11 = var11 - (DisplaySupport.field_b.field_I + DisplaySupport.field_b.field_E);
          }
        } else {
          var11 = this.field_l * param3 + this.field_q;
          var10 = param0 + this.field_m;
        }
        if (var6 == 25) {
          if (this.field_p) {
            stackIn_54_0 = -this.field_e;
            stackIn_55_1 = (param4) ? -640 : 0;
            var15Lifetime1 = stackIn_54_0 + stackIn_55_1;
          } else {
            stackIn_51_0 = (param4) ? 0 : 640;
            var15Lifetime1 = stackIn_51_0 + this.field_e;
          }
          var10 = var15Lifetime1 - param0 + 120;
          if (RasterTargetSnapshot.field_w > 120) {
            stackIn_62_0 = (RasterTargetSnapshot.field_w < 172) ? 1 : 0;
          } else {
            stackIn_62_0 = 0;
          }
          var17 = stackIn_62_0;
          if (RasterTargetSnapshot.field_w > 468) {
            stackIn_68_0 = (RasterTargetSnapshot.field_w < 520) ? 1 : 0;
          } else {
            stackIn_68_0 = 0;
          }
          regionExit1: {
            var18 = stackIn_68_0;
            if ((!param1 ||
              var17 == 0) && (!param1 ||
              var18 != 0)) {
              var16_ref_ea = CacheValueEntry.field_w;
              break regionExit1;
            }
            var16_ref_ea = ClientTextAndRasterSupport.field_c;
          }
          regionExit2: {
            var16_ref_ea.drawOpaque(var10, 83);
            var10 = var15Lifetime1 + (-param0 + 468);
            if ((!param1 ||
              var18 == 0) && (!param1 ||
              var17 != 0)) {
              var16_ref_ea = CacheValueEntry.field_w;
              break regionExit2;
            }
            var16_ref_ea = ClientTextAndRasterSupport.field_c;
          }
          var16_ref_ea.flipHorizontal();
          var16_ref_ea.drawOpaque(var10, 83);
          var16_ref_ea.flipHorizontal();
          return;
        }
        if (var6 == 20 &&
          !GuestPlayConfirmationForm.field_S) {
          var13 = 11184810;
          var9Lifetime2 = GameCanvas.field_c;
          var14 = 14235957;
        }
        if (var6 == 21 &&
          !AwtRasterBuffer.field_b) {
          var14 = 16755370;
          var13 = 11184810;
          var9Lifetime2 = ContentTransitionDialog.field_lb;
        }
        if (var6 == 18 &&
          ArchiveIndex.hasNoSeenHintsInCurrentGroup(-36)) {
          var15Lifetime2 = 3355443;
          this.drawCenteredOutlinedMenuText(var11, var10, -22542, var8, 6776679, 14013909, var9Lifetime2, var15Lifetime2, param1);
        } else if (this.field_b &&
          this.field_n != 6) {
          this.drawOutlinedMenuText(var10, var12, var11, var9Lifetime2, var14, var8, var13, -1, param1);
        } else {
          this.drawCenteredOutlinedMenuText(var11, var10, -22542, var8, var13, var14, var9Lifetime2, var12, param1);
        }
        if (6 == var6) {
          var15Lifetime3 = var13;
          var16 = 0;
          if (AccountFormState.field_c == 2) {
            var16 = 20;
          }
          var17Lifetime1 = 134 + var16;
          SoftwareRasterizer.fillCircle(2 + var10 + var17Lifetime1, 28 + var11, 4, var12);
          SoftwareRasterizer.fillCircle(2 + (144 + var17Lifetime1) + var10, 28 + var11, 4, var12);
          SoftwareRasterizer.fillCircle(-1 + (var10 + var17Lifetime1), var11 + 26, 3, var15Lifetime3);
          SoftwareRasterizer.drawCircleOutline(var17Lifetime1 + var10 - 1, 26 + var11, 4, 1);
          SoftwareRasterizer.fillCircle(-1 + (var10 + var17Lifetime1 + 144), var11 + 26, 3, var15Lifetime3);
          SoftwareRasterizer.drawCircleOutline(143 + var10 + var17Lifetime1, var11 + 26, 4, 1);
          SoftwareRasterizer.fillRectangle(var17Lifetime1 + var10, 23 + var11, 144, 10, var12);
          SoftwareRasterizer.drawHorizontalLine(var10 + var17Lifetime1, var11 + 30, 144, 1);
          SoftwareRasterizer.fillRectangle(var17Lifetime1 + var10, 23 + var11, 144, 7, var15Lifetime3);
          SoftwareRasterizer.drawHorizontalLine(var17Lifetime1 + var10, 22 + var11, 144, 1);
          var18Lifetime1 = -2 + var17Lifetime1 + (var10 + NetworkArchiveRequest.field_J * 144 / 256);
          SoftwareRasterizer.drawRectangleOutline(var18Lifetime1 - 1, 18 + var11, 6, 18, 1);
          SoftwareRasterizer.fillRectangle(var18Lifetime1, var11 + 19, 4, 16, var15Lifetime3);
        }
        if (var6 == 5) {
          var15Lifetime4 = var13;
          var16Lifetime1 = 0;
          if (2 == AccountFormState.field_c) {
            var16Lifetime1 = 20;
          }
          var17Lifetime2 = 134 + var16Lifetime1;
          SoftwareRasterizer.fillCircle(var17Lifetime2 + var10 + 2, 28 + var11, 4, var12);
          SoftwareRasterizer.fillCircle(144 + var10 + var17Lifetime2 + 2, 28 + var11, 4, var12);
          SoftwareRasterizer.fillCircle(-1 + var10 + var17Lifetime2, 26 + var11, 3, var15Lifetime4);
          SoftwareRasterizer.drawCircleOutline(var17Lifetime2 + var10 - 1, 26 + var11, 4, 1);
          SoftwareRasterizer.fillCircle(var10 + var17Lifetime2 + 143, 26 + var11, 3, var15Lifetime4);
          SoftwareRasterizer.drawCircleOutline(144 + (var10 + var17Lifetime2 - 1), 26 + var11, 4, 1);
          SoftwareRasterizer.fillRectangle(var10 + var17Lifetime2, 23 + var11, 144, 10, var12);
          SoftwareRasterizer.drawHorizontalLine(var17Lifetime2 + var10, 30 + var11, 144, 1);
          SoftwareRasterizer.fillRectangle(var17Lifetime2 + var10, 23 + var11, 144, 7, var15Lifetime4);
          SoftwareRasterizer.drawHorizontalLine(var10 + var17Lifetime2, var11 + 22, 144, 1);
          var18Lifetime2 = -2 + (144 * EmailLoginCredentials.field_f / 256 + var17Lifetime2) + var10;
          SoftwareRasterizer.drawRectangleOutline(-1 + var18Lifetime2, 18 + var11, 6, 18, 1);
          SoftwareRasterizer.fillRectangle(var18Lifetime2, var11 + 19, 4, 16, var15Lifetime4);
        }
        return;
    }

    private final boolean isMenuPanelTransitionActive(int param0) {
        if (param0 <= 87) {
          return false;
        }
        return this.field_j != 0 ? true : false;
    }

    final static int lookupFixedPointSine(int param0, byte param1) {
        if (param1 >= -107) {
          return 83;
        }
        return SoftwareRasterProjection.field_g[param0 & 2047];
    }

    final static void copySpriteWithRecoloredEdges(byte param0, int param1, Sprite param2, Sprite param3) {
        int var9 = 0;
        int var10 = 0;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int[] var5 = null;
        int[] var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var11 = 0;
        int var12 = 0;
        int[] var13 = null;
        int[] var14 = null;
        var12 = MinerDisturbance.field_ab;
        try {
          var4_int = 0;
          var14 = param3.field_D;
          var13 = var14;
          var5 = var13;
          var6 = param2.field_D;
          if (param0 != 93) {
            return;
          }
          var7 = param3.field_C;
          var8 = param3.field_y;
          for (var9 = 0; var9 < var7; var9++) {
            for (var10 = 0; var8 > var10; var10++) {
              var11 = var14[var4_int];
              if (var11 != 0 &&
                var11 != param1) {
                if (var10 != 0 &&
                  var5[-1 + var4_int] != 0) {
                  if (var10 != -1 + var8 &&
                    var5[1 + var4_int] != 0) {
                    if (var9 != 0 &&
                      var5[var4_int - var8] != 0) {
                      if (var7 - 1 == var9 ||
                        var5[var8 + var4_int] == 0) {
                        var11 = param1;
                      }
                    } else {
                      var11 = param1;
                    }
                  } else {
                    var11 = param1;
                  }
                } else {
                  var11 = param1;
                }
                var6[var4_int++] = var11;
              } else {
                var4_int++;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_30_0 = var4;
          stackIn_30_1 = new StringBuilder().append("ml.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param3 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final void initializeMenuSelection(int param0, int param1) {
        MenuSelectionInput stackIn_11_0 = null;
        boolean stackIn_12_1 = false;
        if (4 != this.field_n && (0 != this.field_n ||
          param1 == -1)) {
          this.field_o.field_e = 0;
          if (this.field_n == 1) {
            this.field_o.field_e = 1;
          } else {
            if (this.field_n == 2) {
              this.field_o.field_e = 2;
            }
          }
        }
        stackIn_11_0 = this.field_o;
        stackIn_12_1 = (LoadingTextAndAccountLabels.getTicksSinceMouseInput(-4440) >= LabeledCheckboxRenderer.getKeyboardTickCount(117)) ? false : true;
        ((MenuSelectionInput) (Object) stackIn_11_0).resetPointerSelection(stackIn_12_1, param0, 116);
    }

    private final int findHorizontalMenuItemAtPoint(int param0, int param1, int param2) {
        int stackIn_3_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var7Lifetime1;
        int var7Lifetime2;
        var10 = MinerDisturbance.field_ab;
        stackIn_3_0 = (this.field_n != 2) ? 0 : 1;
        var4 = stackIn_3_0;
        if (var4 != 0 &&
          0 < PlaceMythEditorTool.field_a &&
          83 < param2 &&
          111 > param2) {
          if ((param1 <= 120 ||
            param1 >= 172) &&
            (param1 <= 468 ||
            520 <= param1)) {
            return -1;
          }
          return 4;
        }
        if ((var4 != 0 ||
          !(param2 > DisplaySupport.field_b.field_I + this.field_q + DisplaySupport.field_b.field_E)) &&
          (this.field_n == 1 ||
          this.field_q <= param2)) {
          if (1 == this.field_n &&
            DisplaySupport.field_b.field_E + (this.field_q - DisplaySupport.field_b.field_I) > param2) {
            return -1;
          }
          if (var4 != 0 &&
            param2 > 3 * (DisplaySupport.field_b.field_I + DisplaySupport.field_b.field_E) + this.field_q) {
            return -1;
          }
          var5 = this.field_r.length;
          if (1 == this.field_n) {
            var5--;
          } else {
            if (var4 != 0) {
              var5--;
              if (PlaceMythEditorTool.field_a > 0) {
                var5--;
              }
            }
          }
          if (0 == (var5 & 1)) {
            var6 = -((var5 - 1) / 2 * this.field_l) + (-(this.field_l / 2) + this.field_m);
          } else {
            var6 = this.field_m - var5 / 2 * this.field_l;
          }
          if (this.field_n == 1 &&
            this.field_q > param2) {
            var7 = DisplaySupport.field_b.maxLineWidth(GameAppletShell.field_g[18], 640);
            if (-(var7 / 2) + this.field_m < param1 &&
              param1 < this.field_m + var7 / 2) {
              return 3;
            }
          }
          if (var4 != 0 &&
            param2 <= this.field_q + (DisplaySupport.field_b.field_E + DisplaySupport.field_b.field_I) * 3 &&
            param2 > DisplaySupport.field_b.field_E + (DisplaySupport.field_b.field_I + this.field_q)) {
            var7Lifetime1 = DisplaySupport.field_b.maxLineWidth(GameAppletShell.field_g[0], 640);
            if (param1 > -(var7Lifetime1 / 2) + this.field_m &&
              this.field_m + var7Lifetime1 / 2 > param1) {
              return 3;
            }
            return -1;
          }
          var7Lifetime2 = var6;
          var8 = 0;
          if (param0 != 640) {
            return -122;
          }
          while (var5 > var8) {
            var9 = DisplaySupport.field_b.maxLineWidth(GameAppletShell.field_g[this.field_r[var8]], 640);
            if (var7Lifetime2 - var9 / 2 < param1 &&
              param1 < var7Lifetime2 + var9 / 2) {
              return var8;
            }
            var8++;
            var7Lifetime2 = var7Lifetime2 + this.field_l;
          }
          return -1;
        }
        return -1;
    }

    private final void drawHighscorePanel(int param0, boolean param1, int param2, byte param3) {
        int stackIn_5_0 = 0;
        int stackIn_8_1 = 0;
        int stackIn_17_0 = 0;
        int stackIn_22_0 = 0;
        int stackIn_26_0 = 0;
        String stackIn_46_0 = null;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var6Lifetime1;
        var12 = MinerDisturbance.field_ab;
        if (IncomingGamePacketState.isGuestSession(false)) {
          return;
        }
        var5 = this.field_i;
        stackIn_5_0 = (this.field_p) ? 0 : 1;
        stackIn_8_1 = (param1) ? 0 : 1;
        if ((stackIn_5_0 ^ stackIn_8_1) != 0 &&
          this.field_j == 3) {
          var5 = (1 + this.field_i) % 2;
        }
        if (OutgoingGamePacketState.field_b[var5] == null) {
          stackIn_17_0 = (0 == var5) ? 6 : 7;
          var6 = stackIn_17_0;
          OutgoingGamePacketState.field_b[var5] = GradientBorderTextRenderer.getOrRequestHighscoreRows(3, 1, var6, DefaultTextWidgetRenderer.bitwiseXor((int) param3, -18), 10);
        }
        if (!this.field_p) {
          stackIn_26_0 = (param1) ? 0 : 640;
          var6Lifetime1 = stackIn_26_0 + this.field_e;
        } else {
          stackIn_22_0 = (!param1) ? 0 : -640;
          var6Lifetime1 = stackIn_22_0 - this.field_e;
        }
        var7 = var6Lifetime1;
        if (this.field_j == 3) {
          var7 = 0;
        }
        if (param2 == 0) {
          StatefulWidgetRenderer.field_x.draw(640 + (-(StatefulWidgetRenderer.field_x.field_x >> 1) + (320 + (-param0 - 640)) + var7), 6);
        } else {
          if (param2 == 2) {
            PlaceSnowEditorTool.field_e.draw(var7 + 640 + (-(PlaceSnowEditorTool.field_e.field_x >> 1) - param0 - 320), 6);
          } else {
            if (param2 == 1) {
              CipherPacketBuffer.field_x.draw(var7 - (CipherPacketBuffer.field_x.field_x >> 1) + (320 - param0) + 0, 6);
            }
          }
        }
        var8 = 410;
        var9 = var6Lifetime1 + 115 - param0;
        var10 = 60 + var8;
        var11 = 285;
        var10 = var10 - (RequiredMineHintGate.field_a[0].field_x + RequiredMineHintGate.field_a[2].field_x);
        var10 = var10 / RequiredMineHintGate.field_a[1].field_x * RequiredMineHintGate.field_a[1].field_x;
        var11 = var11 - (RequiredMineHintGate.field_a[0].field_A + RequiredMineHintGate.field_a[6].field_A);
        var10 = var10 + (RequiredMineHintGate.field_a[0].field_x + RequiredMineHintGate.field_a[2].field_x);
        var11 = RequiredMineHintGate.field_a[3].field_A * (1 + var11 / RequiredMineHintGate.field_a[3].field_A);
        var11 = var11 + (RequiredMineHintGate.field_a[6].field_A + RequiredMineHintGate.field_a[0].field_A);
        if (var10 < var8) {
          var10 = var10 + RequiredMineHintGate.field_a[1].field_x;
        }
        if (param3 != 121) {
          return;
        }
        if (285 > var11) {
          var11 = var11 + RequiredMineHintGate.field_a[1].field_A;
        }
        ArchiveIndex.drawNineSliceFrame(80, var11, var9 + (var8 - var10) / 2, var10, (byte) 113, RequiredMineHintGate.field_a);
        MineMenuRenderSupport.field_f.draw(var9 + (var8 - MineMenuRenderSupport.field_f.field_x) / 2, 85);
        if (0 != var5) {
          stackIn_46_0 = PlaceRockEditorTool.field_a;
        } else {
          stackIn_46_0 = StartupMediaSupport.field_a;
        }
        AccountRequestState.drawCenteredGradientText(stackIn_46_0, var9 + var8 / 2, param3 - 121, 109);
        this.drawHighscoreRows(param3 ^ 110, var5, var8, OutgoingGamePacketState.field_b[var5], var9, param2);
        MineAchievementMenu.field_d.drawParagraph(LabeledWidgetContainer.field_N, 0 - param0 + 130 + var6Lifetime1, 310, 380, 30, 1, -1, 1, 1, 0);
        return;
    }

    private final void drawHighscoreRows(int param0, int param1, int param2, HighscoreRequest param3, int param4, int param5) {
        int var14_int = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var7 = null;
        int var7_int = 0;
        RuntimeException var7_ref = null;
        int var8 = 0;
        String[] var8_ref_String__ = null;
        BinaryBitmapFont var9 = null;
        int var10_int = 0;
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        String var14 = null;
        int var15 = 0;
        String var16 = null;
        int var17 = 0;
        PacketBuffer var18 = null;
        int[] var22 = null;
        var17 = MinerDisturbance.field_ab;
        try {
          if (!param3.field_t) {
            var7 = MineMenuBackdrop.field_d;
            var8 = 100 + DisplaySupport.field_b.field_I + 76;
            DisplaySupport.field_b.drawCentred(var7, param2 / 2 + param4, var8, 16689702, -1);
          } else {
            if (null != param3.field_p) {
              var7_int = 0;
              var8_ref_String__ = param3.field_p[param5];
              var9 = MineAchievementMenu.field_d;
              if (var8_ref_String__ != null) {
                stackIn_8_0 = (DisplayMode.field_a != param1) ? 0 : 1;
                var10_int = stackIn_8_0;
                var22 = param3.field_n[param5];
                var12 = 100 - (-var9.field_I - 25);
                var13 = 0;
                for (var14_int = 0; var14_int < 10; var14_int++) {
                  if (null != var8_ref_String__[var14_int]) {
                    var7_int = 1;
                    var15 = var22[var14_int];
                    var16 = var8_ref_String__[var14_int] + " <col=666666>" + this.getScoreRankTitle(256, var15, param1) + "</col>";
                    if (var10_int != 0 &&
                      var13 == 0 &&
                      AccountTextSupport.field_b >= 0 &&
                      var15 == Math.abs(AccountTextSupport.field_b) &&
                      AwtRasterBuffer.matchesLocalDisplayName(-27933, var8_ref_String__[var14_int])) {
                      var13 = 1;
                      var9.drawRightAligned(1 + var14_int + ". ", param4 + 45, var12, 16610816, -1);
                      var9.drawString(var16, 45 + param4, var12, 16610816, -1);
                      var9.drawRightAligned(CanvasSupport.formatLocalizedFixedPointNumber(0, AccountFormState.field_c, true, (long)var15, true), param2 + (param4 - 35), var12, 16610816, -1);
                    } else {
                      var9.drawRightAligned(var14_int + 1 + ". ", 45 + param4, var12, 1, -1);
                      var9.drawString(var16, 45 + param4, var12, 1, -1);
                      var9.drawRightAligned(CanvasSupport.formatLocalizedFixedPointNumber(0, AccountFormState.field_c, true, (long)var15, true), param2 + (param4 - 35), var12, 1, -1);
                    }
                  }
                  var12 += 17;
                }
                if (var13 == 0 &&
                  !(AccountTextSupport.field_b <= 0) &&
                  var10_int != 0) {
                  var14 = CheckboxWidget.field_J + " " + this.getScoreRankTitle(256, AccountTextSupport.field_b, param1);
                  var9.drawString(var14, param4 + 45, var12, 16724225, -1);
                  var9.drawRightAligned(CanvasSupport.formatLocalizedFixedPointNumber(0, AccountFormState.field_c, true, (long)Math.abs(AccountTextSupport.field_b), true), param2 + (param4 - 35), var12, 16724225, -1);
                }
              }
              if (var7_int == 0) {
                var10 = ClientConnectionState.field_b;
                var11 = 76 + DisplaySupport.field_b.field_I + 100;
                DisplaySupport.field_b.drawCentred(var10, param4 + param2 / 2, var11, 16689702, -1);
              }
            } else {
              var7 = MineMenuRenderSupport.field_d;
              var8 = DisplaySupport.field_b.field_I + 100 + 76;
              DisplaySupport.field_b.drawCentred(var7, param4 + param2 / 2, var8, 16689702, -1);
            }
          }
          if (param0 != 23) {
            var18 = (PacketBuffer) null;
            MineMenuPage.loadMineDepthProfiles((PacketBuffer) null, (byte) 74, (PacketBuffer) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_34_0 = var7_ref;
          stackIn_34_1 = new StringBuilder().append("ml.BA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final int updateMenuPointerSelection(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var2Lifetime1;
        var5 = MinerDisturbance.field_ab;
        if (this.isMenuPanelTransitionActive(107)) {
          this.field_e = this.field_e - 32;
          if (this.field_e < -640) {
            this.resetMenuPanelTransition(param0 - 8654);
          }
        }
        if (1 == this.field_n) {
          if (this.field_o.field_e >= 0 && (this.field_k == 0 &&
            this.field_r[this.field_o.field_e] == 11 ||
            this.field_k == 6 &&
            this.field_r[this.field_o.field_e] == 10)) {
            for (var2 = 0; this.field_r.length > var2; var2++) {
              if (0 == this.field_r[var2]) {
                this.field_o.field_e = var2;
                break;
              }
            }
          }
        } else {
          if (3 == this.field_n ||
            this.field_n == 8 ||
            this.field_n == 5) {
            MineResultsProcessor.processMineResultsAndAchievements((byte) -103);
          }
        }
        if (param0 != 8779) {
          this.field_k = -5;
        }
        if (this.field_n != 11 &&
          this.field_b) {
          if (this.field_n != 6) {
            this.field_o.updatePointerSelectionFromBounds(this.field_q, this.field_m, 140, this.field_l, this.field_h + this.field_m);
          } else {
            var2Lifetime1 = this.findVerticalMenuItemAtPoint(-21377, GameAppletShell.field_e, TintedButtonRenderer.field_w);
            var3 = this.findVerticalMenuItemAtPoint(-21377, NodeHashTableIterator.field_e, RasterTargetSnapshot.field_w);
            this.field_o.updatePointerSelection(var3, var2Lifetime1, -1);
          }
        } else {
          var2Lifetime1 = -1;
          var3 = -1;
          if (this.field_n != 11) {
            var2Lifetime1 = this.findHorizontalMenuItemAtPoint(640, TintedButtonRenderer.field_w, GameAppletShell.field_e);
            var3 = this.findHorizontalMenuItemAtPoint(param0 - 8139, RasterTargetSnapshot.field_w, NodeHashTableIterator.field_e);
            this.field_o.updatePointerSelection(var3, var2Lifetime1, param0 ^ -8780);
          } else {
            var4 = ExpansionPanelState.field_a.updateExpansionSlidesAndInput(true, 1);
            if (1 == var4) {
              PlaceEffluviumOreEditorTool.field_a = true;
              return 4;
            }
            if (var4 == 2) {
              PlaceEffluviumOreEditorTool.field_a = true;
              return 4;
            }
          }
        }
        if (this.field_o.field_e != -1) {
          return this.activateMenuOption(468, this.field_o.field_e);
        }
        return -2;
    }

    private final String getScoreRankTitle(int param0, int param1, int param2) {
        if (param0 != 256) {
          return (String) null;
        }
        if (0 == param2) {
          if (0 == param1) {
            return MineRankDescriptions.field_c[0][0];
          }
          if (param1 < 1000) {
            return MineRankDescriptions.field_c[0][1];
          }
          if (5000 > param1) {
            return MineRankDescriptions.field_c[0][2];
          }
          if (param1 < 25000) {
            return MineRankDescriptions.field_c[0][3];
          }
          if (param1 < 50000) {
            return MineRankDescriptions.field_c[0][4];
          }
          if (param1 < 100000) {
            return MineRankDescriptions.field_c[0][5];
          }
          if (param1 < 200000) {
            return MineRankDescriptions.field_c[0][6];
          }
          if (500000 > param1) {
            return MineRankDescriptions.field_c[0][7];
          }
          if (1000000 > param1) {
            return MineRankDescriptions.field_c[0][8];
          }
          return MineRankDescriptions.field_c[0][9];
        }
        if (0 == param1) {
          return MineRankDescriptions.field_c[1][0];
        }
        if (5000 > param1) {
          return MineRankDescriptions.field_c[1][1];
        }
        if (param1 < 25000) {
          return MineRankDescriptions.field_c[1][2];
        }
        if (param1 < 50000) {
          return MineRankDescriptions.field_c[1][3];
        }
        if (param1 < 100000) {
          return MineRankDescriptions.field_c[1][4];
        }
        if (param1 < 200000) {
          return MineRankDescriptions.field_c[1][5];
        }
        if (param1 < 500000) {
          return MineRankDescriptions.field_c[1][6];
        }
        if (1000000 > param1) {
          return MineRankDescriptions.field_c[1][7];
        }
        if (param1 < 2000000) {
          return MineRankDescriptions.field_c[1][8];
        }
        return MineRankDescriptions.field_c[1][9];
    }

    private final void drawUnsavedResultsPanel(int param0, byte param1) {
        int var3 = param0 + 172;
        int var4 = 70;
        int var5 = 296;
        int var6 = 116;
        if (param1 >= -79) {
          return;
        }
        ArchiveIndex.drawNineSliceFrame(var4, var6 + 30, var3 - 20, 40 + var5, (byte) 80, IndexedSpriteState.field_d);
        int var7 = MineAchievementMenu.field_d.field_I + MineAchievementMenu.field_d.field_E;
        var4 += 50;
        DisplaySupport.field_b.drawCentred(ClientConnectionSupport.field_e, 320 + param0, var4, 0, -1);
        var4 = var4 + var7;
        MineAchievementMenu.field_d.drawParagraph(AwtRasterBuffer.field_j, var3 + 10, var4, -20 + var5, 300, 0, -1, 1, 0, 14);
        ArchiveIndex.drawNineSliceFrame(285, 90, var3 - 20, var5 + 40, (byte) 47, IndexedSpriteState.field_d);
        MineAchievementMenu.field_d.drawParagraph(MineEditorTools.field_a, var3 + 10, 310, var5 - 20, 300, 0, -1, 1, 0, 14);
    }

    private final void drawNoHighscoresPanel(int param0, int param1) {
        int var3 = this.field_e;
        int var4 = var3 + (-param1 + 755);
        StatefulWidgetRenderer.field_x.draw(var3 + (-param1 + 640 + (320 - (StatefulWidgetRenderer.field_x.field_x >> 1))), 15);
        ArchiveIndex.drawNineSliceFrame(param0, 235, var4, 410, (byte) 113, IndexedSpriteState.field_d);
        String var5 = ClientConnectionState.field_b;
        int var6 = 176 + DisplaySupport.field_b.field_I;
        DisplaySupport.field_b.drawCentred(var5, var3 + (-param1 + 640) + 320, var6, 16689702, -1);
        MineAchievementMenu.field_d.drawParagraph(ArchiveProvider.field_d, var3 + (130 - param1) + 640, 260, 380, 30, 1, -1, 1, 1, 0);
    }

    private final void drawCenteredOutlinedMenuText(int param0, int param1, int param2, BinaryBitmapFont param3, int param4, int param5, String param6, int param7, boolean param8) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        try {
          param0 += 42;
          param3.drawCentred(param6, -2 + param1, param0, 4, param7);
          param3.drawCentred(param6, 2 + param1, param0, 4, param7);
          param3.drawCentred(param6, param1, param0 - 2, 4, param7);
          param3.drawCentred(param6, param1, param0 + 2, 4, param7);
          if (param2 != -22542) {
            this.field_n = 46;
          }
          param3.drawCentred(param6, -1 + param1, -1 + param0, 4, param7);
          param3.drawCentred(param6, 1 + param1, param0 - 1, 4, param7);
          param3.drawCentred(param6, -1 + param1, 1 + param0, 4, param7);
          param3.drawCentred(param6, 1 + param1, param0 + 1, 4, param7);
          if (param8) {
            param3.drawCentred(param6, param1, param0, param5, -1);
          } else {
            param3.drawCentred(param6, param1, param0, param4, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_8_0 = var10;
          stackIn_8_1 = new StringBuilder().append("ml.W(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    MineMenuPage(int param0, int[] param1, int param2, int param3, int param4, int param5, int param6, boolean param7, int param8) {
        int var10_int = 0;
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        this.field_e = -640;
        this.field_k = 0;
        this.field_i = 0;
        this.field_p = false;
        this.field_f = 0;
        this.field_g = -1;
        try {
          this.field_l = param6;
          this.field_m = param2;
          this.field_n = param0;
          this.field_q = param3;
          this.field_r = param1;
          stackIn_4_1 = (param7);
          this.field_b = stackIn_4_1;
          this.field_h = param4;
          this.field_o = new MenuSelectionInput(this.field_r.length);
          if (this.field_n == 1) {
            for (var10_int = 0; var10_int < 11; var10_int++) {
              if (var10_int < 8) {
                CheckboxWidget.field_N[var10_int] = -10 - FillGasEditorTool.field_a.field_x + 390;
              } else {
                CheckboxWidget.field_N[var10_int] = 390;
              }
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_14_0 = var10;
          stackIn_14_1 = new StringBuilder().append("ml.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    static {
        field_d = 9;
        field_c = new char[]{(char)91, (char)93, (char)35};
    }
}
