/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementIconEntry extends IntrusiveNode {
    static boolean[] field_m;
    static String field_l;
    boolean field_r;
    int field_o;
    static AudioOutput field_n;
    int field_p;
    static int field_k;
    int field_i;
    static String field_t;
    static String field_j;
    static RgbSprite field_q;
    static int field_s;

    final static void applyMenuChoiceAction(int param0, int param1, boolean param2, int param3) {
        int stackIn_34_0 = 0;
        int stackIn_67_0 = 0;
        boolean stackIn_75_0 = false;
        int var4;
        int var5;
        int var6;
        String var9;
        var6 = DungeonAssault.field_K;
        var4 = param0;
        if (var4 == 2) {
          var4 = param2 ? 1 : 0;
          stackIn_34_0 = (FixedPointVector3.usesStandardClientDisplay(false)) ? 12 : 0;
          DungeonImageButton.switchDungeonScreen(stackIn_34_0, 0, -1, var4 != 0);
        } else {
          if (var4 == 4) {
            var4 = param2 ? 1 : 0;
            DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 3, var4 != 0);
          } else {
            if (var4 == 9) {
              var4 = param2 ? 1 : 0;
              DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 0, var4 != 0);
            } else {
              if (var4 == 17) {
                var4 = param2 ? 1 : 0;
                DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 12, var4 != 0);
                IntrusiveNodeHashTable.field_a = true;
              } else {
                if (var4 == 5) {
                  var4 = param2 ? 1 : 0;
                  DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 4, var4 != 0);
                } else {
                  if (var4 == 6) {
                    var4 = param2 ? 1 : 0;
                    DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 5, var4 != 0);
                  } else {
                    if (var4 == 15) {
                      var4 = param2 ? 1 : 0;
                      DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 8, var4 != 0);
                    } else {
                      if (7 != var4) {
                        if (var4 == 10) {
                          var4 = RaidPresentationResources.field_Hb;
                          var5 = param2 ? 1 : 0;
                          DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, var4, var5 != 0);
                        } else {
                          if (3 == var4) {
                            var4 = param2 ? 1 : 0;
                            DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 2, var4 != 0);
                          } else {
                            if (var4 != 13 &&
                              14 != var4) {
                              if (var4 == 8) {
                                if (null == RegistrationAgreementPane.field_R) {
                                  var4 = param2 ? 1 : 0;
                                  AsyncUrlDownload.field_d = false;
                                  IntegerListNode.configureStartupInterface(320, IntrusiveNode.field_c.field_N, IntrusiveNode.field_c, true, var4 != 0, 8, 240, 2, 8, IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_N, (RgbSprite[]) null, (RgbSprite[]) null);
                                  if (null != RegistrationAgreementPane.field_R) {
                                    SavedRasterState.field_A.requestCursorVisibility((java.awt.Component) ((Object) RegistrationAgreementPane.field_R), (byte) 101, false);
                                  }
                                } else {
                                  DungeonGridDimensions.exitFullscreen(930);
                                }
                              } else {
                                if (11 == var4) {
                                  if (null != CurrentRaidView.field_e) {
                                    AccountRequestState.clearScreenWipeTransition((byte) 37);
                                    if (CurrentRaidView.field_e != null) {
                                      CurrentRaidView.field_e.leaveRaidScreen(17158, param2);
                                      DungeonRoomDefinitions.field_f = true;
                                    }
                                  }
                                } else {
                                  if (var4 != 16) {
                                    if (var4 == 18) {
                                      if (0 < RaidActionResult.field_e) {
                                        IntrusiveDeque.selectInstructionPage(20631, -1 + RaidActionResult.field_e);
                                      }
                                    } else {
                                      if (var4 != 19) {
                                        if (var4 == 12) {
                                          WeightedLruCache.openQuitPage((byte) -105, DebouncedFieldValidator.getActiveApplet(true));
                                        } else {
                                          if (var4 != 20) {
                                            if (var4 == 21) {
                                              DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 13, false);
                                            } else {
                                              if (var4 == 22) {
                                                if (AchievementSubmission.field_o[0] <= DungeonProfileState.field_d.field_m) {
                                                  KeyboardEventState.showMasteryOrbOverview(1);
                                                }
                                              } else {
                                                if (var4 != 23) {
                                                  if (28 == var4) {
                                                    stackIn_75_0 = !(DungeonViewSettings.field_Lb);
                                                    DungeonViewSettings.field_Lb = stackIn_75_0;
                                                    if (null != CurrentRaidView.field_e) {
                                                      CurrentRaidView.field_e.createRaidBoardView((byte) 113);
                                                    }
                                                  }
                                                } else {
                                                  MouseInput.showDungeonTitleOverview(-1);
                                                }
                                              }
                                            }
                                          } else {
                                            if (!ScrollableWidgetContainer.isOfflineMode(true)) {
                                              stackIn_67_0 = (!FixedPointVector3.usesStandardClientDisplay(false)) ? 0 : 12;
                                              DungeonImageButton.switchDungeonScreen(stackIn_67_0, 0, -3, false);
                                            } else {
                                              GlowingOrbAnimation.field_f[Bzip2State.field_z].field_b = (DungeonModalDialog) ((Object) new DungeonConfirmationDialog(DecodedSpritePixelBuffers.field_k.toUpperCase(), DecodedSpritePixelBuffers.field_r, CachedResourceArchiveFactory.field_e.toUpperCase(), RaiderSelectionWidget.field_X, 0));
                                            }
                                          }
                                        }
                                      } else {
                                        if (-1 + DungeonAssetInitialization.field_e.length > RaidActionResult.field_e) {
                                          IntrusiveDeque.selectInstructionPage(20631, 1 + RaidActionResult.field_e);
                                        }
                                      }
                                    }
                                  } else {
                                    if (ClientScreenTransitionState.field_b == 10) {
                                      var9 = (String) null;
                                      CurrentRaidView.setLoadingPhase((String) null, 24, 9);
                                    } else {
                                      if (ClientScreenTransitionState.field_b == 8) {
                                        CurrentRaidView.setLoadingPhase(RichTextWidget.field_Q, 95, ClientScreenTransitionState.field_b);
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      } else {
                        IntrusiveDeque.selectInstructionPage(20631, 0);
                        var4 = param2 ? 1 : 0;
                        DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 7, var4 != 0);
                      }
                    }
                  }
                }
              }
            }
          }
        }
        if (param3 > -18) {
          field_l = (String) null;
        }
    }

    public static void clearAchievementIconStatics(int param0) {
        if (param0 != 269) {
          AnimatedTooltipDisplay var2 = (AnimatedTooltipDisplay) null;
          AchievementIconEntry.updateHoveredWidgetTooltip((AnimatedTooltipDisplay) null, 77);
        }
        field_m = null;
        field_n = null;
        field_j = null;
        field_l = null;
        field_q = null;
        field_t = null;
    }

    final static void clearRenownRankingRows(int param0) {
        int var1_int = 0;
        int var2 = DungeonAssault.field_K;
        try {
          if (WidgetTransitionPhase.field_d != null) {
            for (var1_int = 0; var1_int < WidgetTransitionPhase.field_d.length; var1_int++) {
              WidgetTransitionPhase.field_d[var1_int] = null;
            }
          }
          if (param0 != 0) {
            AnimatedTooltipDisplay var3 = (AnimatedTooltipDisplay) null;
            AchievementIconEntry.updateHoveredWidgetTooltip((AnimatedTooltipDisplay) null, 35);
          }
          DropTargetWidgetContainer.field_G = true;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "hm.A(" + param0 + ')');
        }
    }

    AchievementIconEntry(int param0, boolean param1) {
        this.field_r = param1 ? true : false;
        this.field_i = param0;
    }

    final static int updateMembershipSlides(boolean param0, byte param1) {
        int stackIn_10_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_68_0 = 0;
        int stackIn_74_0 = 0;
        int stackIn_78_0 = 0;
        int stackIn_82_0 = 0;
        int stackIn_84_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = DungeonAssault.field_K;
        try {
          ArchiveLoadStep.field_c = ArchiveLoadStep.field_c + 65536;
          while (MouseInput.multiplyFixedPoint16(true, ArchiveLoadStep.field_c, MenuFrameState.field_d) >= 65536) {
            DecodedSpriteMetrics.field_e = DecodedSpriteMetrics.field_e + 1;
            ArchiveLoadStep.field_c = ArchiveLoadStep.field_c - MenuFrameState.field_d;
          }
          var2_int = -1;
          if (null != MusicPatchEnvelope.field_q) {
            var2_int = MusicPatchEnvelope.field_q.length;
          } else {
            if (DungeonTooltip.field_b != null) {
              var2_int = DungeonTooltip.field_b.length;
            }
          }
          if (param1 != -20) {
            stackIn_10_0 = -25;
            return stackIn_10_0;
          }
          if (-1 != var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (MenuFrameState.field_c > WeightedCacheEntry.field_x) {
              WeightedCacheEntry.field_x = WeightedCacheEntry.field_x + 1;
              if (WeightedCacheEntry.field_x > MenuFrameState.field_g && (MusicPatchEnvelope.field_q == null ||
                null == MusicPatchEnvelope.field_q[DisplayNameAvailabilityCheck.field_f])) {
                WeightedCacheEntry.field_x = WeightedCacheEntry.field_x - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (WeightedCacheEntry.field_x >= MenuFrameState.field_c &&
                  null == MusicPatchEnvelope.field_q[(DisplayNameAvailabilityCheck.field_f + 1) % var2_int]) {
                  WeightedCacheEntry.field_x = WeightedCacheEntry.field_x - 1;
                }
              }
            }
            if (WeightedCacheEntry.field_x >= MenuFrameState.field_c) {
              DungeonTileState.field_n = DisplayNameAvailabilityCheck.field_f;
              WeightedCacheEntry.field_x = WeightedCacheEntry.field_x - MenuFrameState.field_c;
              if (SoundEffectVolumeSettings.field_a) {
                DisplayNameAvailabilityCheck.field_f = DisplayNameAvailabilityCheck.field_f + 1;
                if (DisplayNameAvailabilityCheck.field_f >= var2_int) {
                  DisplayNameAvailabilityCheck.field_f = DisplayNameAvailabilityCheck.field_f - var2_int;
                }
              } else {
                DisplayNameAvailabilityCheck.field_f = DisplayNameAvailabilityCheck.field_f - 1;
                if (DisplayNameAvailabilityCheck.field_f < 0) {
                  DisplayNameAvailabilityCheck.field_f = DisplayNameAvailabilityCheck.field_f + var2_int;
                }
              }
            }
            if (MenuFrameState.field_g < WeightedCacheEntry.field_x) {
              SoundEffectVolumeSettings.field_a = true;
            }
          }
          if (DelegatingCanvas.field_c != null) {
            var3 = 357 - DelegatingCanvas.field_c.field_G / 2;
            var4 = 0;
            if (ClientTooltipState.field_d != 0 &&
              field_k > var3 &&
              field_k < var3 + DelegatingCanvas.field_c.field_v) {
              if (-DelegatingCanvas.field_c.field_y + 269 < SoundCache.field_c &&
                SoundCache.field_c < 269) {
                WeightedCacheEntry.field_x = MenuFrameState.field_c;
                SoundEffectVolumeSettings.field_a = false;
                var4 = 1;
              }
              if (586 < SoundCache.field_c &&
                DelegatingCanvas.field_c.field_y + 586 > SoundCache.field_c) {
                SoundEffectVolumeSettings.field_a = true;
                WeightedCacheEntry.field_x = MenuFrameState.field_c;
                var4 = 1;
              }
            }
            if (var4 == 0 &&
              WeightedCacheEntry.field_x > MenuFrameState.field_g &&
              SpriteAnimation.field_h > var3 &&
              DelegatingCanvas.field_c.field_v + var3 > SpriteAnimation.field_h) {
              if (RaiderSelectionWidget.field_S > 269 - DelegatingCanvas.field_c.field_y &&
                269 > RaiderSelectionWidget.field_S) {
                WeightedCacheEntry.field_x = MenuFrameState.field_g;
              }
              if (RaiderSelectionWidget.field_S > 586 &&
                RaiderSelectionWidget.field_S < 586 + DelegatingCanvas.field_c.field_y) {
                WeightedCacheEntry.field_x = MenuFrameState.field_g;
              }
            }
          }
          if (!param0) {
            return 0;
          }
          DungeonSoundEffectPlayback.field_i.updatePointerSelection(param1 ^ 7718, DungeonBuilderInterfaceSupport.findMembershipButtonAt(SoundCache.field_c, field_k, param1 ^ -19), DungeonBuilderInterfaceSupport.findMembershipButtonAt(RaiderSelectionWidget.field_S, SpriteAnimation.field_h, 1));
          if (DungeonSoundEffectPlayback.field_i.isActivationRequested(50)) {
            if (DungeonSoundEffectPlayback.field_i.field_b == 0) {
              stackIn_64_0 = 3;
              return stackIn_64_0;
            }
            if (DungeonSoundEffectPlayback.field_i.field_b == 1) {
              stackIn_68_0 = 2;
              return stackIn_68_0;
            }
          }
          while (true) {
            if (!ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
              stackIn_84_0 = 0;
              return stackIn_84_0;
            }
            DungeonSoundEffectPlayback.field_i.handleArrowNavigation(0, (byte) -107);
            if (DungeonSoundEffectPlayback.field_i.isActivationRequested(-76)) {
              if (DungeonSoundEffectPlayback.field_i.field_b == 0) {
                stackIn_74_0 = 3;
                return stackIn_74_0;
              }
              if (DungeonSoundEffectPlayback.field_i.field_b == 1) {
                stackIn_78_0 = 1;
                return stackIn_78_0;
              }
            }
            if (ProgressUpdateRequest.field_t != 13) {
              continue;
            }
            break;
          }
          stackIn_82_0 = 1;
          return stackIn_82_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "hm.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static void updateHoveredWidgetTooltip(AnimatedTooltipDisplay param0, int param1) {
        DungeonWidget var2 = null;
        try {
          var2 = ProgressDialog.field_ob;
          if (var2 != null &&
            var2.field_n != null) {
            BoundedRandomSupport.setCurrentTooltipContent(var2.field_n, 95);
          }
          if (DebouncedFieldValidator.field_e != null &&
            TutorialMessagePage.field_h == 20 &&
            param0 != null) {
            DebouncedFieldValidator.field_e.showTooltipInDisplay(param1 + 21, param0);
          }
          if (null == DebouncedFieldValidator.field_e) {
            TutorialMessagePage.field_h = 0;
            DebouncedFieldValidator.field_e = CheckboxWidget.field_O;
          } else {
            if (CheckboxWidget.field_O != DebouncedFieldValidator.field_e) {
              DebouncedFieldValidator.field_e = null;
              ByteStorage.field_e = null;
            }
            TutorialMessagePage.field_h = TutorialMessagePage.field_h + 1;
          }
          if (param1 != -21) {
            field_m = (boolean[]) null;
          }
          CheckboxWidget.field_O = null;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "hm.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_m = new boolean[]{false, true, true, true, true, true};
        field_j = "You have <%0> unread messages!";
        field_l = "Order your raider to engage the monster in combat. <br><br><col=2E5D17>Advancing</col> leaves your raider's skill levels unchanged.<br><br>Requires: <col=FF0000>Attack</col>, <col=0A7500>Defence</col>";
        field_s = 0;
        field_t = "to over <%0> great games";
        field_k = 0;
    }
}
