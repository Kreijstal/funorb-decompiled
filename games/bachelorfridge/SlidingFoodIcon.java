/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SlidingFoodIcon {
    int field_a;
    int field_c;
    float field_d;
    float field_f;
    static BitmapFont field_b;
    boolean field_e;
    int field_g;

    final static boolean loadStartupMusicTracks(int param0) {
        int stackIn_32_0 = 0;
        int stackIn_36_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_48_0 = 0;
        int stackIn_52_0 = 0;
        int stackIn_56_0 = 0;
        int stackIn_60_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_68_0 = 0;
        int stackIn_72_0 = 0;
        int stackIn_76_0 = 0;
        int stackIn_80_0 = 0;
        int stackIn_84_0 = 0;
        int stackIn_88_0 = 0;
        int stackIn_92_0 = 0;
        int stackIn_96_0 = 0;
        int stackIn_100_0 = 0;
        int stackIn_104_0 = 0;
        int stackIn_108_0 = 0;
        int stackIn_112_0 = 0;
        int var1;
        int var2;
        int var3;
        int var1Lifetime1;
        var3 = BachelorFridge.field_y;
        var1 = 1;
        var2 = SmallInterfaceFontState.field_a;
        if (0 == var2) {
          HazmatSpecial.field_p = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_titlescreen_version2");
          stackIn_32_0 = (HazmatSpecial.field_p == null) ? 0 : 1;
          var1Lifetime1 = stackIn_32_0;
        } else {
          if (var2 == 1) {
            PizzaPartyAnimation.field_z = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_shopping_screen");
            stackIn_36_0 = (null == PizzaPartyAnimation.field_z) ? 0 : 1;
            var1Lifetime1 = stackIn_36_0;
          } else {
            if (var2 != 2) {
              if (var2 == 3) {
                IncomingAnimation.field_z = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_main_view2");
                stackIn_44_0 = (IncomingAnimation.field_z == null) ? 0 : 1;
                var1Lifetime1 = stackIn_44_0;
              } else {
                if (var2 != 4) {
                  if (5 == var2) {
                    LoginPacketKind.field_e[1] = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_new_battle3");
                    stackIn_52_0 = (null == LoginPacketKind.field_e[1]) ? 0 : 1;
                    var1Lifetime1 = stackIn_52_0;
                  } else {
                    if (var2 == 6) {
                      LoginPacketKind.field_e[2] = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_new_battle2");
                      stackIn_56_0 = (LoginPacketKind.field_e[2] == null) ? 0 : 1;
                      var1Lifetime1 = stackIn_56_0;
                    } else {
                      if (var2 == 7) {
                        ArenaCombatTutorialLesson.field_m = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_competition_arena_intro_jingle");
                        stackIn_60_0 = (null == ArenaCombatTutorialLesson.field_m) ? 0 : 1;
                        var1Lifetime1 = stackIn_60_0;
                      } else {
                        if (var2 == 8) {
                          ByteStorage.field_h = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_competition_lose_jingle");
                          stackIn_64_0 = (null == ByteStorage.field_h) ? 0 : 1;
                          var1Lifetime1 = stackIn_64_0;
                        } else {
                          if (var2 != 9) {
                            if (var2 != 10) {
                              if (var2 == 11) {
                                stackIn_76_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, HazmatSpecial.field_p, BattleSoundAndArtworkState.field_d, (byte) -98, 22050)) ? 0 : 1;
                                var1Lifetime1 = stackIn_76_0;
                              } else {
                                if (var2 != 12) {
                                  if (var2 == 13) {
                                    stackIn_84_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, TileSpriteRevealEffect.field_i, BattleSoundAndArtworkState.field_d, (byte) -13, 22050)) ? 0 : 1;
                                    var1Lifetime1 = stackIn_84_0;
                                  } else {
                                    if (14 == var2) {
                                      stackIn_88_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, IncomingAnimation.field_z, BattleSoundAndArtworkState.field_d, (byte) 103, 22050)) ? 0 : 1;
                                      var1Lifetime1 = stackIn_88_0;
                                    } else {
                                      if (15 == var2) {
                                        stackIn_92_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, LoginPacketKind.field_e[0], BattleSoundAndArtworkState.field_d, (byte) 107, 22050)) ? 0 : 1;
                                        var1Lifetime1 = stackIn_92_0;
                                      } else {
                                        if (var2 == 16) {
                                          stackIn_96_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, LoginPacketKind.field_e[1], BattleSoundAndArtworkState.field_d, (byte) -91, 22050)) ? 0 : 1;
                                          var1Lifetime1 = stackIn_96_0;
                                        } else {
                                          if (17 == var2) {
                                            stackIn_100_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, LoginPacketKind.field_e[2], BattleSoundAndArtworkState.field_d, (byte) 116, 22050)) ? 0 : 1;
                                            var1Lifetime1 = stackIn_100_0;
                                          } else {
                                            if (18 != var2) {
                                              if (var2 != 19) {
                                                if (20 != var2) {
                                                  UnratedGameLabelState.field_c.releasePatchSampleIds(-5359);
                                                  return true;
                                                }
                                                stackIn_112_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, FridgePlayerProfile.field_d, BattleSoundAndArtworkState.field_d, (byte) -102, 22050)) ? 0 : 1;
                                                var1Lifetime1 = stackIn_112_0;
                                              } else {
                                                stackIn_108_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, ByteStorage.field_h, BattleSoundAndArtworkState.field_d, (byte) -89, 22050)) ? 0 : 1;
                                                var1Lifetime1 = stackIn_108_0;
                                              }
                                            } else {
                                              stackIn_104_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, ArenaCombatTutorialLesson.field_m, BattleSoundAndArtworkState.field_d, (byte) 118, 22050)) ? 0 : 1;
                                              var1Lifetime1 = stackIn_104_0;
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                } else {
                                  stackIn_80_0 = (!UnratedGameLabelState.field_c.prepareTrackSamples(StartupArchiveState.field_a, PizzaPartyAnimation.field_z, BattleSoundAndArtworkState.field_d, (byte) -26, 22050)) ? 0 : 1;
                                  var1Lifetime1 = stackIn_80_0;
                                }
                              }
                            } else {
                              LobbyPlayerPanelAndNoiseState.field_c = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_combat_arena");
                              stackIn_72_0 = (null == LobbyPlayerPanelAndNoiseState.field_c) ? 0 : 1;
                              var1Lifetime1 = stackIn_72_0;
                            }
                          } else {
                            FridgePlayerProfile.field_d = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_competition_victory_jingle");
                            stackIn_68_0 = (null == FridgePlayerProfile.field_d) ? 0 : 1;
                            var1Lifetime1 = stackIn_68_0;
                          }
                        }
                      }
                    }
                  }
                } else {
                  LoginPacketKind.field_e[0] = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_new_battle1");
                  stackIn_48_0 = (LoginPacketKind.field_e[0] == null) ? 0 : 1;
                  var1Lifetime1 = stackIn_48_0;
                }
              }
            } else {
              TileSpriteRevealEffect.field_i = MusicTrack.load(TileFlameAndSharedArtwork.field_b, "", "bf_main_view1");
              stackIn_40_0 = (TileSpriteRevealEffect.field_i == null) ? 0 : 1;
              var1Lifetime1 = stackIn_40_0;
            }
          }
        }
        if (param0 <= 12) {
          field_b = (BitmapFont) null;
        }
        if (var1Lifetime1 == 0) {
          return false;
        }
        SmallInterfaceFontState.field_a = SmallInterfaceFontState.field_a + 1;
        return false;
    }

    final void drawSlidingFoodIcon(boolean param0) {
        if (!param0) {
          this.field_c = -117;
        }
        PerlinNoiseOperator.field_y[this.field_g].draw((int)this.field_f - 12, -12 + (int)this.field_d);
    }

    private final boolean isWithinTwoPixels(float param0, float param1, byte param2) {
        if (param2 > -79) {
          SlidingFoodIcon.loadStartupMusicTracks(-39);
        }
        return 2.0f > Math.abs(-param1 + param0) ? true : false;
    }

    final static int getPendingRegistrationAge(byte param0) {
        if (param0 >= -47) {
          SlidingFoodIcon.releaseStatics(-54);
        }
        return FloatingTileNumberEffect.field_f;
    }

    SlidingFoodIcon(int param0, int param1, int param2) {
        this.field_f = (float)param0;
        this.field_d = (float)param1;
        this.field_g = param2;
        RasterBuffer.playBattleSound(4, 7758);
    }

    final static void tickChatPanelTransition(byte param0) {
        if (0 < FishRainSpecial.field_t) {
          FishRainSpecial.field_t = FishRainSpecial.field_t - 1;
        }
        if (ProgressDialog.field_U.field_f != QuickChatPhraseDefinition.field_p) {
          BattleSessionController.field_f = BattleSessionController.field_f + (ProgressDialog.field_U.field_f - QuickChatPhraseDefinition.field_p);
          QuickChatPhraseDefinition.field_p = ProgressDialog.field_U.field_f;
        }
        if (param0 <= 59) {
          field_b = (BitmapFont) null;
        }
        if (!(FishRainSpecial.field_t <= 0)) {
          DamageEffect.layoutChatPanelTransition(false);
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 1) {
          field_b = (BitmapFont) null;
        }
        field_b = null;
    }

    final void advanceFoodIconSlide(byte param0) {
        if (this.field_e) {
          this.field_d = this.field_d + (-this.field_d + (float)this.field_a) * 0.1599999964237213f;
          this.field_f = this.field_f + ((float)this.field_c - this.field_f) * 0.1599999964237213f;
        }
        if (param0 == 50) {
          if (this.isWithinTwoPixels(this.field_f, (float)this.field_c, (byte) -103) &&
            this.isWithinTwoPixels(this.field_d, (float)this.field_a, (byte) -98)) {
            this.field_e = false;
          }
          return;
        }
    }

    final static void drawStartupProgressBar(String param0, java.awt.Color param1, int param2, boolean param3, int param4) {
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        Exception var6 = null;
        int var7 = 0;
        int var8 = 0;
        java.awt.Graphics var9 = null;
        java.awt.Graphics var10 = null;
        try {
          try {
            var9 = TBomberAnimation.field_y.getGraphics();
            if (null == StartupTextFontState.field_b) {
              StartupTextFontState.field_b = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param3) {
              var9.setColor(java.awt.Color.black);
              var9.fillRect(0, 0, MissileLaunchTileReveal.field_j, MouseInputHandler.field_b);
            }
            if (param1 == null) {
              param1 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (null == WaveformOperator.field_m) {
                WaveformOperator.field_m = TBomberAnimation.field_y.createImage(304, 34);
              }
              var10 = WaveformOperator.field_m.getGraphics();
              var10.setColor(param1);
              var10.drawRect(0, 0, 303, 33);
              var10.fillRect(2, 2, 3 * param2, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(1, 1, 301, 31);
              var10.fillRect(2 + 3 * param2, 2, -(param4 * param2) + 300, 30);
              var10.setFont(StartupTextFontState.field_b);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param0, (304 - 6 * param0.length()) / 2, 22);
              var9.drawImage(WaveformOperator.field_m, MissileLaunchTileReveal.field_j / 2 - 152, -18 + MouseInputHandler.field_b / 2, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              var7 = -152 + MissileLaunchTileReveal.field_j / 2;
              var8 = MouseInputHandler.field_b / 2 - 18;
              var9.setColor(param1);
              var9.drawRect(var7, var8, 303, 33);
              var9.fillRect(2 + var7, var8 + 2, 3 * param2, 30);
              var9.setColor(java.awt.Color.black);
              var9.drawRect(var7 + 1, 1 + var8, 301, 31);
              var9.fillRect(3 * param2 + var7 + 2, 2 + var8, -(3 * param2) + 300, 30);
              var9.setFont(StartupTextFontState.field_b);
              var9.setColor(java.awt.Color.white);
              var9.drawString(param0, var7 + (-(param0.length() * 6) + 304) / 2, var8 + 22);
            }
            if (AchievementsMenu.field_r != null) {
              var9.setFont(StartupTextFontState.field_b);
              var9.setColor(java.awt.Color.white);
              var9.drawString(AchievementsMenu.field_r, MissileLaunchTileReveal.field_j / 2 - 6 * AchievementsMenu.field_r.length() / 2, -26 + MouseInputHandler.field_b / 2);
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            TBomberAnimation.field_y.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_20_0 = var5_ref;
          stackIn_20_1 = new StringBuilder().append("lha.I(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void openSupportPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "tosupport.ws");
              param0.getAppletContext().showDocument(SetBoardTileTimers.applyAppletSessionOverrides(var2, (byte) -91, param0), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            if (param1 != -17672) {
              SlidingFoodIcon.releaseStatics(-63);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("lha.E(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
