/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedPacket extends IntrusiveNode {
    static RgbSprite field_p;
    static RgbSprite field_m;
    static IntrusiveDeque field_q;
    static int field_l;
    static boolean field_i;
    static RgbSprite field_n;
    byte[] field_r;
    long field_j;
    int field_s;
    static String field_k;
    static IntrusiveDeque field_h;
    static MissionBriefingScreen field_o;
    static boolean field_t;

    final static void updateEnemyCombatBehavior(int param0, int param1, GridPoint param2, boolean param3, SubtilePosition param4, GridPoint param5, int param6, int param7, boolean param8, WorldEntity param9, int param10, int param11, int param12, int param13, int param14, int param15, GridPoint param16) {
        int fieldTemp$0 = 0;
        SubtilePosition dupTemp$1 = null;
        SubtilePosition dupTemp$2 = null;
        SubtilePosition dupTemp$3 = null;
        GridPoint dupTemp$4 = null;
        SubtilePosition dupTemp$5 = null;
        GridPoint dupTemp$6 = null;
        int fieldTemp$7 = 0;
        int stackIn_15_0 = 0;
        int stackIn_33_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_123_0 = 0;
        int stackIn_126_0 = 0;
        int stackIn_129_0 = 0;
        int stackIn_132_0 = 0;
        int stackIn_135_0 = 0;
        int stackIn_142_0 = 0;
        int stackIn_156_0 = 0;
        int stackIn_160_0 = 0;
        int stackIn_164_0 = 0;
        int stackIn_168_0 = 0;
        int stackIn_173_0 = 0;
        int stackIn_177_0 = 0;
        int stackIn_181_0 = 0;
        int stackIn_185_0 = 0;
        int stackIn_225_0 = 0;
        int stackIn_229_0 = 0;
        int stackIn_233_0 = 0;
        int stackIn_237_0 = 0;
        int stackIn_249_0 = 0;
        int stackIn_253_0 = 0;
        int stackIn_257_0 = 0;
        int stackIn_261_0 = 0;
        RuntimeException stackIn_474_0 = null;
        StringBuilder stackIn_474_1 = null;
        String stackIn_475_2 = null;
        StringBuilder stackIn_477_1 = null;
        String stackIn_478_2 = null;
        StringBuilder stackIn_480_1 = null;
        String stackIn_481_2 = null;
        StringBuilder stackIn_483_1 = null;
        String stackIn_484_2 = null;
        StringBuilder stackIn_486_1 = null;
        String stackIn_487_2 = null;
        RuntimeException decompiledCaughtException = null;
        WorldEntity var17 = null;
        RuntimeException var17_ref = null;
        double var18 = 0.0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        RgbSprite[][] var22_ref_bd____ = null;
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
        int var37 = 0;
        int var38 = 0;
        int var39 = 0;
        int var40 = 0;
        var40 = HostileSpawn.field_I ? 1 : 0;
        try {
          param9.field_G = 2;
          var17 = TextHotspotBounds.field_m[0];
          var18 = LabeledWidgetContainer.getWorldObjectHeading(-12149, param9, var17);
          if (var18 < 0.0) {
            var18 = var18 + 256.0;
          }
          if (param3) {
            if (param11 < param1) {
              if (param15 <= param1) {
                if (-param1 < param11) {
                  stackIn_15_0 = (param15 <= -param1) ? 0 : 1;
                } else {
                  stackIn_15_0 = 0;
                }
              } else {
                stackIn_15_0 = 0;
              }
            } else {
              stackIn_15_0 = 0;
            }
          } else {
            stackIn_15_0 = 0;
          }
          var20 = stackIn_15_0;
          if (19 == param9.field_i &&
            param9.field_w == 4 &&
            var20 == 0 &&
            param8) {
            param9.field_w = 1;
          }
          if (param3) {
            if (param11 < param0) {
              if (param0 > param15) {
                if (param11 > -param0) {
                  stackIn_33_0 = (param15 <= -param0) ? 0 : 1;
                } else {
                  stackIn_33_0 = 0;
                }
              } else {
                stackIn_33_0 = 0;
              }
            } else {
              stackIn_33_0 = 0;
            }
          } else {
            stackIn_33_0 = 0;
          }
          var21 = stackIn_33_0;
          if (19 == param9.field_i && (!param8 ||
            var20 != 0)) {
            stackIn_40_0 = (!NetworkArchiveRequest.hasClearProjectilePath(var17, param9, -62)) ? 0 : 1;
            var20 = stackIn_40_0;
            if (var20 == 0 &&
              param9.field_w == 4) {
              param9.field_w = 1;
            }
          }
          if (param9.field_i == 27 &&
            !param9.field_s &&
            var21 == 0 &&
            param9.field_w != 0) {
            param9.field_w = 0;
            param9.field_z = 0;
          }
          if (param9.field_B > -100) {
            param9.field_B = param9.field_B - 1;
          }
          fieldTemp$0 = param9.field_p + 1;
          param9.field_p = param9.field_p + 1;
          if (param9.field_C <= fieldTemp$0) {
            param9.field_z = param9.field_z + 1;
            param9.field_p = 0;
          }
          if (0 < param9.field_B &&
            param9.field_w != 1) {
            param9.field_B = 0;
          }
          var22 = param9.field_w;
          if (var22 != 0) {
            if (var22 != 1) {
              if (var22 != 2) {
                if (var22 == 3) {
                  param9.turnTowardHeading(225, -64.0 + param9.field_c, param7);
                  if (param9.field_c % 64.0 < 4.0) {
                    param9.field_w = 1;
                    param9.field_c = Math.floor(param9.field_c / 64.0) * 64.0;
                  }
                } else {
                  if (var22 == 4) {
                    param9.field_p = param9.field_p + 2;
                    if (!param8 &&
                      param9.field_i != 19) {
                      param9.field_w = 1;
                    } else {
                      if (var21 == 0) {
                        if (var20 == 0 &&
                          param8) {
                          param9.field_w = 1;
                        } else {
                          if (19 == param9.field_i) {
                            var22 = param9.field_z % AccountServicePacketHandlers.field_a[4].length;
                            if (var22 == 4 &&
                              param9.field_p == 2) {
                              param9.field_e = 50;
                              StartupAudioAndSamplePlayback.playSoundEffect(3, MeshFaceBucketsAndSoundEffects.field_c, 62, true);
                              AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c = param9.field_c;
                              AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j.copyCoordinatesFrom((byte) 46, param2);
                              AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.copyFrom(param4, -28860);
                              dupTemp$1 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l;
                              dupTemp$1.field_f = dupTemp$1.field_f - 0.5;
                              dupTemp$2 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l;
                              dupTemp$2.field_a = dupTemp$2.field_a - 0.5;
                              if (0.0 > AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.field_f) {
                                dupTemp$3 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l;
                                dupTemp$3.field_f = dupTemp$3.field_f + 1.0;
                                dupTemp$4 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j;
                                dupTemp$4.field_e = dupTemp$4.field_e - 1;
                              }
                              if (AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.field_a < 0.0) {
                                dupTemp$5 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l;
                                dupTemp$5.field_a = dupTemp$5.field_a + 1.0;
                                dupTemp$6 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j;
                                dupTemp$6.field_g = dupTemp$6.field_g - 1;
                              }
                              AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_e = 0;
                              AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_h = 0;
                              AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_i = 13;
                              AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.offsetAlongHeading(20, (byte) 94, AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c);
                              LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                              if (Math.random() < 0.5) {
                                param9.field_c = param9.field_c + 64.0;
                                param9.moveWithEntityCollision(-27757, (int)(Math.random() * 10.0), AccountSessionSnapshot.field_a);
                                param9.field_c = param9.field_c - 64.0;
                              } else {
                                param9.field_c = param9.field_c - 64.0;
                                param9.moveWithEntityCollision(-27757, (int)(Math.random() * 10.0), AccountSessionSnapshot.field_a);
                                param9.field_c = param9.field_c + 64.0;
                              }
                            }
                            param5.copyCoordinatesFrom((byte) 46, param16);
                            param5.subtractCoordinates(param2, 24161);
                            var18 = param5.directionInAngleUnits(25124);
                            param9.turnTowardHeading(225, var18, 5);
                          } else {
                            if (param9.field_i != 27) {
                              regionExit1: {
                                if ((3 & param9.field_e) == 0 &&
                                  RasterAndMixerState.field_g > 0 &&
                                  Math.abs(param11) <= 48 &&
                                  Math.abs(param15) <= 48) {
                                  MouseInput.applyPlayerPressureEffect(1, 45);
                                  if (PendingByteArrayRead.field_l == 1 &&
                                    0 >= param9.field_e) {
                                    param9.field_e = 30;
                                    var22 = param9.field_i;
                                    if (var22 != 1 &&
                                      var22 != 25) {
                                      switch (var22) {
                                        case 24:
                                          StartupAudioAndSamplePlayback.playSoundEffect(1, MeshFaceBucketsAndSoundEffects.field_c, 0, true);
                                          break regionExit1;
                                        case 27:
                                          break regionExit1;
                                        case 26:
                                          break regionExit1;
                                        case 19:
                                          break regionExit1;
                                        case 23:
                                          break regionExit1;
                                        default:
                                          break regionExit1;
                                        case 8:
                                          param9.field_e = 60;
                                          StartupAudioAndSamplePlayback.playSoundEffect(5, MeshFaceBucketsAndSoundEffects.field_c, 35, true);
                                          break regionExit1;
                                        case 18:
                                          break;
                                      }
                                    }
                                    StartupAudioAndSamplePlayback.playSoundEffect(1, MeshFaceBucketsAndSoundEffects.field_c, 0, true);
                                  }
                                }
                              }
                              if (param9.field_e > 0) {
                                param9.field_e = param9.field_e - 1;
                              }
                              param5.copyCoordinatesFrom((byte) 46, param16);
                              param5.subtractCoordinates(param2, 24161);
                              var18 = param5.directionInAngleUnits(25124);
                              param9.turnTowardHeading(225, var18, 5);
                            } else {
                              var22 = param9.field_z % LockdownMissionScript.field_i[4].length;
                              if (var22 >= 14 &&
                                17 >= var22 &&
                                RasterAndMixerState.field_g > 0 &&
                                Math.abs(param11) <= 48 &&
                                48 >= Math.abs(param15)) {
                                MouseInput.applyPlayerPressureEffect(3, 126);
                                if (1 == PendingByteArrayRead.field_l &&
                                  param9.field_e <= 0) {
                                }
                                if (param9.field_e > 0) {
                                  param9.field_e = param9.field_e - 1;
                                }
                              }
                              param5.copyCoordinatesFrom((byte) 46, param16);
                              param5.subtractCoordinates(param2, 24161);
                              var18 = param5.directionInAngleUnits(25124);
                              param9.turnTowardHeading(225, var18, 5);
                            }
                          }
                        }
                      } else {
                        param9.field_J = true;
                        param9.field_w = 1;
                      }
                    }
                  } else {
                    if (var22 == 5) {
                      param9.field_l.moveWithCollision(25302, true, param9.field_K, param9.field_t, AccountSessionSnapshot.field_a, 1, param9.field_j);
                      param9.normalizeSubtilePosition((byte) 117);
                      var22_ref_bd____ = param9.getDirectionalSpriteFrames(127);
                      var23 = 3;
                      if (var22_ref_bd____ != null &&
                        var22_ref_bd____[5] != null) {
                        var23 = var22_ref_bd____[5].length;
                      }
                      if (param9.field_z >= var23) {
                        if (3 == StatefulWidgetRenderer.field_t &&
                          param9.field_i == 8 &&
                          0 == FieldValidationStatus.field_c) {
                          CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                        }
                        if (param9.field_i == 23) {
                          AccountServiceResult.replaceEntityWithExplosion(16, param9);
                        }
                        if (param9.field_i == 8) {
                          for (var24 = 0; var24 < 10; var24++) {
                            TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(param9.field_j, 3, MissionSelectionAndResourceAccess.field_c);
                            ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
                          }
                        }
                        param9.switchToDeathSprite((byte) -123);
                        BufferedRandomAccessFile.awardEntityScore(3, param9);
                      }
                    }
                  }
                }
              } else {
                param9.turnTowardHeading(225, param9.field_c + 64.0, param7);
                if (4.0 > param9.field_c % 64.0) {
                  param9.field_w = 1;
                  param9.field_c = 64.0 * Math.floor(param9.field_c / 64.0);
                }
              }
            } else {
              if (param9.field_i == 27) {
                if (AccountSessionSnapshot.field_a.field_c[param12] == 6) {
                  AccountSessionSnapshot.field_a.field_c[param12] = 5;
                }
                if (AccountSessionSnapshot.field_a.field_c[-1 + param12] == 6) {
                  AccountSessionSnapshot.field_a.field_c[-1 + param12] = 0;
                }
                if (6 == AccountSessionSnapshot.field_a.field_c[param12 - AccountSessionSnapshot.field_a.field_d]) {
                  AccountSessionSnapshot.field_a.field_c[param12 - AccountSessionSnapshot.field_a.field_d] = 0;
                }
                if (AccountSessionSnapshot.field_a.field_c[param12 + (-AccountSessionSnapshot.field_a.field_d - 1)] == 6) {
                  AccountSessionSnapshot.field_a.field_c[-1 + (param12 - AccountSessionSnapshot.field_a.field_d)] = 0;
                }
              }
              boolean decompiledFrameRemainder1 = true;
              if (param8) {
                if (var20 != 0 &&
                  var21 == 0) {
                  param9.field_w = 4;
                } else {
                  if (var21 == 0) {
                    param9.field_J = false;
                  } else {
                    param9.field_w = 1;
                    param9.field_J = true;
                    if (param9.field_B > 0) {
                      param9.field_B = 0;
                    }
                  }
                  var22 = ScoreLookupAndRoutefindingState.field_c[param12];
                  var23 = param12 - param10;
                  var24 = param12 + param10;
                  var25 = param12 + 1;
                  var26 = -1 + param12;
                  stackIn_123_0 = (3 == param9.field_i) ? 0 : 1;
                  var27 = stackIn_123_0;
                  stackIn_126_0 = (1 >= AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, var23)) ? 0 : 1;
                  var28 = stackIn_126_0;
                  stackIn_129_0 = (1 >= AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, var24)) ? 0 : 1;
                  var29 = stackIn_129_0;
                  stackIn_132_0 = (AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, var25) <= 1) ? 0 : 1;
                  var30 = stackIn_132_0;
                  stackIn_135_0 = (AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, var26) <= 1) ? 0 : 1;
                  var31 = stackIn_135_0;
                  if (var28 == 0 &&
                    var29 == 0 &&
                    var30 == 0 &&
                    var31 == 0) {
                    stackIn_142_0 = 0;
                  } else {
                    stackIn_142_0 = 1;
                  }
                  var32 = stackIn_142_0;
                  if (var32 == 0 && (!(1 >= AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, -1 + var23)) ||
                    !(AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, 1 + var23) <= 1) ||
                    !(AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, var24 - 1) <= 1) ||
                    !(AccountSessionSnapshot.field_a.findBlockingTileWithRadius(var27, 5857, var24 + 1) <= 1))) {
                    var32 = 1;
                  }
                  var33 = 0;
                  if (var32 != 0) {
                    var33 = 1;
                  } else {
                    if (!param9.field_J) {
                      if (var22 <= ScoreLookupAndRoutefindingState.field_c[var23] &&
                        var28 == 0) {
                        stackIn_173_0 = 1;
                      } else {
                        stackIn_173_0 = 0;
                      }
                      var34 = stackIn_173_0;
                      if (var22 <= ScoreLookupAndRoutefindingState.field_c[var26] &&
                        var31 == 0) {
                        stackIn_177_0 = 1;
                      } else {
                        stackIn_177_0 = 0;
                      }
                      var37 = stackIn_177_0;
                      if (ScoreLookupAndRoutefindingState.field_c[var24] >= var22 &&
                        var29 == 0) {
                        stackIn_181_0 = 1;
                      } else {
                        stackIn_181_0 = 0;
                      }
                      var35 = stackIn_181_0;
                      if (ScoreLookupAndRoutefindingState.field_c[var25] >= var22 &&
                        var30 == 0) {
                        stackIn_185_0 = 1;
                      } else {
                        stackIn_185_0 = 0;
                      }
                      var36 = stackIn_185_0;
                    } else {
                      if (ScoreLookupAndRoutefindingState.field_c[var24] <= var22 &&
                        var29 == 0) {
                        stackIn_156_0 = 1;
                      } else {
                        stackIn_156_0 = 0;
                      }
                      var34 = stackIn_156_0;
                      if (var22 >= ScoreLookupAndRoutefindingState.field_c[var26] &&
                        var31 == 0) {
                        stackIn_160_0 = 1;
                      } else {
                        stackIn_160_0 = 0;
                      }
                      var36 = stackIn_160_0;
                      if (var22 >= ScoreLookupAndRoutefindingState.field_c[var23] &&
                        var28 == 0) {
                        stackIn_164_0 = 1;
                      } else {
                        stackIn_164_0 = 0;
                      }
                      var35 = stackIn_164_0;
                      if (var22 >= ScoreLookupAndRoutefindingState.field_c[var25] &&
                        var30 == 0) {
                        stackIn_168_0 = 1;
                      } else {
                        stackIn_168_0 = 0;
                      }
                      var37 = stackIn_168_0;
                    }
                    if ((var18 >= 224.0 ||
                      var18 < 32.0) &&
                      var34 == 0) {
                      var33 = 1;
                    } else {
                      if (32.0 <= var18 &&
                        96.0 > var18 &&
                        var37 == 0) {
                        var33 = 1;
                      } else {
                        if (96.0 <= var18 &&
                          var18 < 160.0 &&
                          var35 == 0) {
                          var33 = 1;
                        } else {
                          if (var18 >= 160.0 &&
                            224.0 > var18 &&
                            var36 == 0) {
                            var33 = 1;
                          }
                        }
                      }
                    }
                  }
                  if (var33 == 0) {
                    if (1 == param9.field_i &&
                      !param9.field_J) {
                      if (0 < MusicPatchNode.field_q) {
                        if (-25 >= param9.field_B) {
                          param9.field_B = (int)((0.5 * Math.random() + 0.5) * 100.0);
                        }
                        if (ClientLookupTables.field_a == 0 &&
                          Math.random() < 0.4) {
                          var38 = EncodedNameCredentials.field_i;
                          if (param11 >= 4 ||
                            param15 >= 4) {
                            var38 = var38 / 2;
                          }
                          FullscreenStatusDialog.playSoundSampleVariant(var38, (byte) 49, 12, MeshFaceBucketsAndSoundEffects.field_c, 6);
                          ClientLookupTables.field_a = 20 + (int)(50.0 * Math.random());
                        }
                      } else {
                        if (param9.field_B <= -100 &&
                          Math.random() < 0.04) {
                          param9.field_B = (int)((0.5 + Math.random() * 0.5) * 100.0);
                        }
                        if (ClientLookupTables.field_a == 0 &&
                          Math.random() < 0.4) {
                          var38 = EncodedNameCredentials.field_i;
                          if (param11 >= 4 ||
                            4 <= param15) {
                            var38 = var38 / 2;
                          }
                          FullscreenStatusDialog.playSoundSampleVariant(var38, (byte) 40, 12, MeshFaceBucketsAndSoundEffects.field_c, 6);
                          ClientLookupTables.field_a = (int)(50.0 * Math.random()) + 20;
                        }
                      }
                    }
                    if (0 < param9.field_B) {
                      param6 = param6 * 3;
                      param9.field_p = param9.field_p + 2;
                      if (param9.field_p >= param9.field_C) {
                        param9.field_p = 0;
                        param9.field_z = param9.field_z + 1;
                      }
                    }
                    param9.turnTowardHeading(225, var18, 3);
                    MatchingFieldValidator.field_r = param9.moveWithBlockingTileSearch(AccountSessionSnapshot.field_a, 128, param6);
                    if (MatchingFieldValidator.field_r[0] ||
                      MatchingFieldValidator.field_r[1]) {
                      param9.field_D = 50;
                      param9.field_w = 0;
                    }
                  } else {
                    if (1 == param9.field_i &&
                      !param9.field_J) {
                      if (MusicPatchNode.field_q > 0) {
                        if (param9.field_B <= -25) {
                          param9.field_B = (int)((Math.random() + 0.5) * 100.0);
                        }
                      } else {
                        if (param9.field_B <= -100 &&
                          Math.random() < 0.02) {
                          param9.field_B = (int)(100.0 * (Math.random() + 0.5));
                        }
                      }
                    }
                    if (param9.field_B > 0) {
                      param6 = param6 * 3;
                      param9.field_p = param9.field_p + 2;
                      if (param9.field_p >= param9.field_C) {
                        param9.field_p = 0;
                        param9.field_z = param9.field_z + 1;
                      }
                    }
                    if (!param9.field_J) {
                      if (var22 <= ScoreLookupAndRoutefindingState.field_c[var26] &&
                        var31 == 0) {
                        stackIn_249_0 = 1;
                      } else {
                        stackIn_249_0 = 0;
                      }
                      var37 = stackIn_249_0;
                      if (ScoreLookupAndRoutefindingState.field_c[var25] >= var22 &&
                        var30 == 0) {
                        stackIn_253_0 = 1;
                      } else {
                        stackIn_253_0 = 0;
                      }
                      var36 = stackIn_253_0;
                      if (var22 <= ScoreLookupAndRoutefindingState.field_c[var24] &&
                        var29 == 0) {
                        stackIn_257_0 = 1;
                      } else {
                        stackIn_257_0 = 0;
                      }
                      var35 = stackIn_257_0;
                      if (var22 <= ScoreLookupAndRoutefindingState.field_c[var23] &&
                        var28 == 0) {
                        stackIn_261_0 = 1;
                      } else {
                        stackIn_261_0 = 0;
                      }
                      var34 = stackIn_261_0;
                      if (var34 == 0 &&
                        var35 == 0 &&
                        var36 == 0 &&
                        var37 == 0) {
                        if (var30 == 0) {
                          var36 = 1;
                        } else {
                          if (var28 == 0) {
                            var34 = 1;
                          }
                        }
                      }
                    } else {
                      if (ScoreLookupAndRoutefindingState.field_c[var24] <= var22 &&
                        var29 == 0) {
                        stackIn_225_0 = 1;
                      } else {
                        stackIn_225_0 = 0;
                      }
                      var34 = stackIn_225_0;
                      if (var22 >= ScoreLookupAndRoutefindingState.field_c[var26] &&
                        var31 == 0) {
                        stackIn_229_0 = 1;
                      } else {
                        stackIn_229_0 = 0;
                      }
                      var36 = stackIn_229_0;
                      if (var22 >= ScoreLookupAndRoutefindingState.field_c[var23] &&
                        var28 == 0) {
                        stackIn_233_0 = 1;
                      } else {
                        stackIn_233_0 = 0;
                      }
                      var35 = stackIn_233_0;
                      if (ScoreLookupAndRoutefindingState.field_c[var25] <= var22 &&
                        var30 == 0) {
                        stackIn_237_0 = 1;
                      } else {
                        stackIn_237_0 = 0;
                      }
                      var37 = stackIn_237_0;
                      if (var34 == 0 &&
                        var35 == 0 &&
                        var36 == 0 &&
                        var37 == 0) {
                        if (var30 == 0) {
                          var37 = 1;
                        } else {
                          if (var28 == 0) {
                            var35 = 1;
                          }
                        }
                      }
                    }
                    if (var34 != 0) {
                      var18 = 0.0;
                    }
                    if (var35 != 0) {
                      var18 = 128.0;
                    }
                    if (var36 != 0) {
                      var18 = 192.0;
                    }
                    if (var37 != 0) {
                      var18 = 64.0;
                    }
                    param9.turnTowardHeading(225, var18, 3);
                    if (64.0 == var18 ||
                      192.0 == var18) {
                      if (0.5 > param4.field_a) {
                        param4.field_a = param4.field_a + 0.01;
                      }
                      if (0.5 < param4.field_a) {
                        param4.field_a = param4.field_a - 0.01;
                      }
                    }
                    if (0.0 == var18 ||
                      var18 == 128.0) {
                      if (0.5 > param4.field_f) {
                        param4.field_f = param4.field_f + 0.01;
                      }
                      if (param4.field_f > 0.5) {
                        param4.field_f = param4.field_f - 0.01;
                      }
                    }
                    var38 = param6;
                    var39 = var38 / 2;
                    var38 = var38 - var39;
                    MatchingFieldValidator.field_r = param9.moveWithBlockingTileSearch(AccountSessionSnapshot.field_a, 128, var39);
                    if ((MatchingFieldValidator.field_r[0] ||
                      MatchingFieldValidator.field_r[1]) && (param9.field_i == 27 &&
                      !param9.field_s)) {
                      param9.field_I = param9.field_x;
                      param9.field_L = 100;
                      param9.field_s = true;
                    }
                    var39 = var38 / 2;
                    param9.turnTowardHeading(225, var18, 1);
                    MatchingFieldValidator.field_r = param9.moveWithBlockingTileSearch(AccountSessionSnapshot.field_a, 128, var39);
                    var38 = var38 - var39;
                    if (!MatchingFieldValidator.field_r[0] &&
                      !MatchingFieldValidator.field_r[1]) {
                    }
                    param9.turnTowardHeading(225, var18, 1);
                    MatchingFieldValidator.field_r = param9.moveWithBlockingTileSearch(AccountSessionSnapshot.field_a, 128, var38);
                    if (!MatchingFieldValidator.field_r[0] &&
                      !MatchingFieldValidator.field_r[1]) {
                    }
                  }
                }
              } else {
                if (0 < param9.field_B) {
                  param9.field_B = 0;
                }
                if (0 <= param9.field_I) {
                  param9.field_t = param6;
                  param9.field_K = param9.field_c;
                }
                MatchingFieldValidator.field_r = param9.moveWithObjectCollision(param6, 3, AccountSessionSnapshot.field_a);
                if (!MatchingFieldValidator.field_r[0] &&
                  !MatchingFieldValidator.field_r[1]) {
                  if (!(!(0.01 > Math.random()))) {
                    param9.field_D = 50;
                    param9.field_w = 0;
                  }
                  decompiledFrameRemainder1 = false;
                }
                else {
                  param9.field_w = 0;
                  param9.field_D = 50;
                }
              }
              if (param9.field_i == 27) {
                AccountSessionSnapshot.field_a.field_c[param12] = 6;
                if (0 == AccountSessionSnapshot.field_a.field_c[-1 + param12]) {
                  AccountSessionSnapshot.field_a.field_c[-1 + param12] = 6;
                }
                if (0 == AccountSessionSnapshot.field_a.field_c[-1 - AccountSessionSnapshot.field_a.field_d + param12]) {
                  AccountSessionSnapshot.field_a.field_c[-AccountSessionSnapshot.field_a.field_d + (param12 - 1)] = 6;
                }
                if (AccountSessionSnapshot.field_a.field_c[-AccountSessionSnapshot.field_a.field_d + param12] == 0) {
                  AccountSessionSnapshot.field_a.field_c[param12 - AccountSessionSnapshot.field_a.field_d] = 6;
                }
              }
            }
          } else {
            if (param9.field_i != 27 ||
              param9.field_s ||
              var21 != 0) {
              if (param8) {
                if (var21 == 0) {
                  param9.field_J = false;
                  if (var20 == 0) {
                    param9.field_w = 1;
                    param9.turnTowardHeading(225, var18, param14);
                  } else {
                    param9.field_w = 4;
                    param9.field_c = var18;
                  }
                } else {
                  param9.field_w = 1;
                  param9.field_J = true;
                }
              } else {
                fieldTemp$7 = param9.field_D - 1;
                param9.field_D = param9.field_D - 1;
                if (fieldTemp$7 < 0) {
                  var22 = (int)(Math.random() * 3.0);
                  if (var22 != 0) {
                    if (var22 != 1) {
                      if (var22 == 2) {
                        param9.field_w = 3;
                      }
                    } else {
                      param9.field_w = 2;
                    }
                  } else {
                    param9.field_w = 1;
                  }
                }
              }
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (param9.field_w != 5) {
            if (var21 != 0) {
              param9.field_J = true;
              param9.field_w = 1;
            }
            if (param11 <= param1 &&
              param1 >= param15 &&
              -param1 <= param11 &&
              -param1 <= param15) {
              if (((param9.field_i != 19)) &&
                (!(param9.field_J))) {
                param9.field_w = 4;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              param9.field_J = false;
            }
          }
          if (param9.field_I <= 0) {
            MusicPatchNode.field_q = 2;
            if (param9.field_i != 27 &&
              param9.field_w != 5) {
              param9.field_z = 0;
              param9.field_w = 5;
              param9.onEntityDestroyed((byte) -49);
              if (8 == param9.field_i) {
                param9.field_C = 16;
              }
            }
          }
          DisplayMode.field_f = DisplayMode.field_f + 1;
          if (param13 < 12) {
            return;
          }
          if (param8) {
            DisplayMode.field_f = DisplayMode.field_f + 50;
          }
          if (param9.field_w == 4) {
            DisplayMode.field_f = DisplayMode.field_f + 450;
          }
          if (param9.field_i == 27) {
            if (4 != param9.field_w) {
              var22 = ScoreLookupAndRoutefindingState.field_c[param9.field_j.getClampedTileIndex(-4)];
              if (0 < var22) {
                WeightedCacheEntry.field_q = WeightedCacheEntry.field_q + var22 * 50;
              }
            } else {
              WeightedCacheEntry.field_q = 256;
            }
            if (WeightedCacheEntry.field_q >= 20) {
              return;
            }
            WeightedCacheEntry.field_q = 20;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17_ref = decompiledCaughtException;
          stackIn_474_0 = var17_ref;
          stackIn_474_1 = new StringBuilder().append("ei.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_475_2 = "null";
          } else {
            stackIn_475_2 = "{...}";
          }
          stackIn_477_1 = ((StringBuilder) (Object) stackIn_474_1).append(stackIn_475_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_478_2 = "null";
          } else {
            stackIn_478_2 = "{...}";
          }
          stackIn_480_1 = ((StringBuilder) (Object) stackIn_477_1).append(stackIn_478_2).append(',');
          if (param5 == null) {
            stackIn_481_2 = "null";
          } else {
            stackIn_481_2 = "{...}";
          }
          stackIn_483_1 = ((StringBuilder) (Object) stackIn_480_1).append(stackIn_481_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_484_2 = "null";
          } else {
            stackIn_484_2 = "{...}";
          }
          stackIn_486_1 = ((StringBuilder) (Object) stackIn_483_1).append(stackIn_484_2).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_487_2 = "null";
          } else {
            stackIn_487_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_474_0), ((StringBuilder) (Object) stackIn_486_1).append(stackIn_487_2).append(')').toString());
        }
    }

    final static RgbSprite[] createSolidNineSliceFrame(int param0, int param1, int param2, int param3, int param4) {
        RgbSprite[] var6 = new RgbSprite[9];
        RgbSprite[] var5 = var6;
        RgbSprite dupTemp$0 = ProxySocketFactory.createSolidSquareSprite(-7, param1, param3);
        var6[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        if (param4 <= 101) {
          field_o = (MissionBriefingScreen) null;
        }
        RgbSprite dupTemp$1 = ProxySocketFactory.createSolidSquareSprite(-122, param1, param0);
        var6[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        if (param2 != 0) {
          var6[4] = ProxySocketFactory.createSolidSquareSprite(-115, 64, param2);
        }
        return var5;
    }

    final static void drawMissionEntryTransition(int param0) {
        int stackIn_4_0;
        int stackIn_4_1;
        int stackIn_4_2;
        int stackIn_4_3;
        int stackIn_4_4;
        int stackIn_5_5 = 0;
        int var1;
        int var2;
        int var3;
        int var4;
        int var5;
        var5 = HostileSpawn.field_I ? 1 : 0;
        if (FullscreenNoticeType.field_d < 50) {
          stackIn_4_0 = 0;
          stackIn_4_1 = 0;
          stackIn_4_2 = 640;
          stackIn_4_3 = 480;
          stackIn_4_4 = 0;
          if (FullscreenNoticeType.field_d < 25) {
            stackIn_5_5 = 0;
          } else {
            stackIn_5_5 = -50 + 2 * FullscreenNoticeType.field_d;
          }
          SoftwareRasterizer.fillRectangleAlpha(stackIn_4_0, stackIn_4_1, stackIn_4_2, stackIn_4_3, stackIn_4_4, -(stackIn_5_5 * 5) + 250);
          var1 = -72 + TextHotspotBounds.field_m[0].field_j.field_e * 24 - PendingByteArrayRead.field_p.field_e;
          var2 = -48 + 24 * TextHotspotBounds.field_m[0].field_j.field_g - PendingByteArrayRead.field_p.field_g;
          if (MusicPatchPcmStream.field_n != null) {
            var3 = 0;
            var4 = 1;
            if (FieldValidationStatus.field_c == 0) {
              if (MissionSelectionAndResourceAccess.field_c == 0) {
                var4 = 0;
              }
              if (MissionSelectionAndResourceAccess.field_c == 1) {
                var3 = 1;
              }
            } else {
              if (MissionSelectionAndResourceAccess.field_c <= 4) {
                var3 = 1;
              }
              if (0 == MissionSelectionAndResourceAccess.field_c) {
                var4 = 0;
              }
              if (MissionSelectionAndResourceAccess.field_c == 8) {
                var4 = 0;
              }
              if (MissionSelectionAndResourceAccess.field_c == 9) {
                var4 = 0;
              }
            }
            if (var4 != 0) {
              InvasionMissionScript.field_e[0].drawRotatedAroundCenter(true, 128, 192, var1 + MusicPatchPcmStream.field_n.field_z / 2, MusicPatchPcmStream.field_n.field_z / 2 + var2);
              if (var3 == 0) {
                if (FullscreenNoticeType.field_d >= 40) {
                  MusicPatchPcmStream.field_n.drawScaledAlpha(-((50 - FullscreenNoticeType.field_d) / 2) + var1, -((-FullscreenNoticeType.field_d + 50) / 2) + var2, -FullscreenNoticeType.field_d + MusicPatchPcmStream.field_n.field_u + 50, 50 + MusicPatchPcmStream.field_n.field_r - FullscreenNoticeType.field_d, -(25 * FullscreenNoticeType.field_d) + 1250);
                } else {
                  MusicPatchPcmStream.field_n.drawScaled(var1 - (-FullscreenNoticeType.field_d + 50) / 2, var2 - (50 - FullscreenNoticeType.field_d) / 2, 50 + (MusicPatchPcmStream.field_n.field_u - FullscreenNoticeType.field_d), 50 + (MusicPatchPcmStream.field_n.field_r - FullscreenNoticeType.field_d));
                  SoftwareRasterizer.fillRectangleAlpha(-((-FullscreenNoticeType.field_d + 50) / 2) + var1, -((-FullscreenNoticeType.field_d + 50) / 2) + var2, MusicPatchPcmStream.field_n.field_u + 50 - FullscreenNoticeType.field_d, 50 + MusicPatchPcmStream.field_n.field_r - FullscreenNoticeType.field_d, 0, (10200 - 255 * FullscreenNoticeType.field_d) / 40);
                }
              } else {
                if (FullscreenNoticeType.field_d < 40) {
                  MusicPatchPcmStream.field_n.drawRotated(var1 + MusicPatchPcmStream.field_n.field_z / 2, var2 + MusicPatchPcmStream.field_n.field_z / 2, 0, FullscreenNoticeType.field_d + 78 << 5);
                } else {
                  MusicPatchPcmStream.field_n.drawScaledAlpha((50 - FullscreenNoticeType.field_d) / 4 + var1, var2 + (-FullscreenNoticeType.field_d + 50) / 4, -((-FullscreenNoticeType.field_d + 50) / 2) + MusicPatchPcmStream.field_n.field_u, MusicPatchPcmStream.field_n.field_r - (50 - FullscreenNoticeType.field_d) / 2, -(25 * FullscreenNoticeType.field_d) + 1250);
                }
              }
            }
          }
        }
        if (param0 > -8) {
          DelayedPacket.drawMissionEntryTransition(-29);
        }
    }

    final static void advanceProjectileAndMarkImpact(WorldObject param0, byte param1, int[] param2, int param3, int[] param4, int[] param5) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        GridPoint var7 = null;
        SubtilePosition var8 = null;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        var14 = HostileSpawn.field_I ? 1 : 0;
        try {
          param0.normalizeGridCoordinates(param1 ^ -8463);
          param0.field_e = 0;
          if (param1 != -116) {
            DelayedPacket.drawMissionEntryTransition(49);
          }
          var6_int = 0;
          var7 = param0.field_j;
          var8 = param0.field_l;
          var9 = param0.field_c;
          param4[param3] = 0;
          var11 = AccountSessionSnapshot.field_a.field_r[param3] ? 1 : 0;
          while (param0.field_e == 0) {
            if (var6_int < 104) {
              var8.offsetAlongHeading(5, (byte) 94, var9);
              var6_int++;
              param0.normalizeGridCoordinates(param1 + 8689);
              var12 = var7.getClampedTileIndex(-4);
              if (var11 == 0 &&
                !ResizableModalDialog.field_Z &&
                AccountSessionSnapshot.field_a.field_r[var12]) {
                param0.field_e = 1;
              }
              var11 = AccountSessionSnapshot.field_a.field_r[var12] ? 1 : 0;
              if (param2[var12] == 1) {
                if (4 <= var6_int) {
                  param0.field_e = 1;
                } else {
                  TriangleRasterizer.floodFillConnectedTiles(var12, param1 + 30543);
                }
              }
              if (param4[var12] == 2) {
                param0.field_e = 1;
              }
              var13 = 26 - (var6_int >> 2);
              if (param5[var12] >= var13) {
                continue;
              }
              param5[var12] = var13;
              continue;
            }
            break;
          }
          param4[param3] = 3;
          param0.field_i = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_24_0 = var6;
          stackIn_24_1 = new StringBuilder().append("ei.D(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param5 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    public static void clearDelayedPacketGlobals(int param0) {
        field_p = null;
        field_m = null;
        field_k = null;
        field_o = null;
        field_h = null;
        field_n = null;
        if (param0 != 3) {
          String var2 = (String) null;
          DelayedPacket.loadNamedRgbSprites((ResourceArchive) null, 102, (String) null, (String) null);
        }
        field_q = null;
    }

    final static RgbSprite[] loadNamedRgbSprites(ResourceArchive param0, int param1, String param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        GridPoint var6 = null;
        RgbSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param0.getGroupIdByName((byte) -2, param2);
          if (param1 < 88) {
            var6 = (GridPoint) null;
            DelayedPacket.updateEnemyCombatBehavior(36, -95, (GridPoint) null, true, (SubtilePosition) null, (GridPoint) null, 63, -21, false, (WorldEntity) null, -5, 22, 60, 105, 79, 88, (GridPoint) null);
          }
          var5 = param0.getFileIdByName(var4_int, param3, -1);
          stackIn_3_0 = PendingIntegerRecordUpdate.loadRgbSpriteSheet(44, param0, var5, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("ei.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    DelayedPacket(long param0, int param1, byte[] param2) {
        try {
          this.field_r = param2;
          this.field_j = param0;
          this.field_s = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ei.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = false;
        field_l = 0;
        field_k = "Passwords must be between 5 and 20 characters long";
        field_q = new IntrusiveDeque();
        field_t = true;
        field_h = new IntrusiveDeque();
    }
}
