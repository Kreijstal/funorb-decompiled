/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static int field_a;
    static RgbSprite field_b;

    final static void drawGameHudAndSidebar(int param0) {
        int stackIn_138_0 = 0;
        int stackIn_141_0 = 0;
        RgbSprite[] stackIn_142_1 = null;
        int stackIn_145_0 = 0;
        boolean stackIn_145_1 = false;
        int stackIn_146_2 = 0;
        String stackIn_160_0 = null;
        int stackIn_160_1 = 0;
        int stackIn_161_2 = 0;
        int stackIn_180_0 = 0;
        int stackIn_183_0 = 0;
        RgbSprite[] stackIn_184_1 = null;
        int stackIn_187_0 = 0;
        boolean stackIn_187_1 = false;
        int stackIn_188_2 = 0;
        String stackIn_191_0 = null;
        int stackIn_191_1 = 0;
        int stackIn_192_2 = 0;
        int stackIn_208_0 = 0;
        int stackIn_211_0 = 0;
        RgbSprite[] stackIn_212_1 = null;
        int stackIn_215_0 = 0;
        boolean stackIn_215_1 = false;
        int stackIn_216_2 = 0;
        String stackIn_219_0 = null;
        int stackIn_219_1 = 0;
        int stackIn_220_2 = 0;
        int stackIn_233_0 = 0;
        int stackIn_236_0 = 0;
        RgbSprite[] stackIn_237_1 = null;
        int stackIn_240_0 = 0;
        boolean stackIn_240_1 = false;
        int stackIn_241_2 = 0;
        String stackIn_244_0 = null;
        int stackIn_244_1 = 0;
        int stackIn_245_2 = 0;
        int stackIn_247_0 = 0;
        int stackIn_247_1 = 0;
        boolean stackIn_261_0 = false;
        int stackIn_268_0 = 0;
        int stackIn_293_0 = 0;
        int stackIn_293_1 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_260_0;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3_int = 0;
        String var3 = null;
        int var4_int = 0;
        String var4 = null;
        int var5_int = 0;
        Object var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        PlayerTileEntity var10 = null;
        int var11 = 0;
        String var4Lifetime1;
        Object var5Lifetime1;
        int stackIn_293_0Lifetime1;
        int stackIn_293_1Lifetime1;
        int var3_intLifetime1;
        int var4_intLifetime1;
        int var5_intLifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var3_intLifetime1Lifetime1;
        int var3_intLifetime1Lifetime2;
        int var3_intLifetime1Lifetime3;
        var11 = CrazyCrystals.field_B;
        try {
          SoftwareRasterizer.fillRectangle(param0, 0, 160, 480, 0);
          var1_int = 480;
          if (!AlternateUsernameLoginCredentials.field_n &&
            AlternateUsernameLoginCredentials.field_p == null &&
            !FullscreenStatusDialog.pollLoginRetryReadiness(false)) {
            if (DebouncedFieldValidator.field_a == null) {
              if (ModalDialog.field_D instanceof LevelCompleteScene) {
                var1_int -= 20;
                if (var11 != 0) {
                  var1_int -= 40;
                  var1_int -= 20;
                }
              } else {
                var1_int -= 40;
                if (var11 != 0) {
                  var1_int -= 20;
                }
              }
            } else {
              var1_int -= 20;
            }
          }
          if (!PlayerLevelStatistics.field_a ||
            DebouncedFieldValidator.field_a != null) {
            SoftwareRasterizer.setClip(480, 54, 640, 168);
            BombTallyStep.drawNineSliceFrameWithOpacity(160, 54, 116, LoginCredentials.field_b, 480, 160, 2);
            SoftwareRasterizer.resetClip();
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder1 = true;
          if (null == DebouncedFieldValidator.field_a) {
            if (!PlayerLevelStatistics.field_a) {
              SoftwareRasterizer.setClip(480, 168, 640, 270);
              BombTallyStep.drawNineSliceFrameWithOpacity(160, 166, 106, LoginCredentials.field_b, 480, 160, 2);
              SoftwareRasterizer.resetClip();
              var2 = 480;
              if (!AlternateUsernameLoginCredentials.field_n &&
                null == AlternateUsernameLoginCredentials.field_p &&
                !FullscreenStatusDialog.pollLoginRetryReadiness(false)) {
                if (!(ModalDialog.field_D instanceof LevelCompleteScene)) {
                  var2 -= 40;
                  if (var11 != 0) {
                    var2 -= 20;
                  }
                } else {
                  var2 -= 20;
                }
              }
              SoftwareRasterizer.setClip(480, 270, 640, var2);
              BombTallyStep.drawNineSliceFrameWithOpacity(160, 268, -268 + var2, LoginCredentials.field_b, 480, 160, 2);
              SoftwareRasterizer.resetClip();
              var3_int = 182;
              var4_int = 0;
              while (2 > var4_int) {
                stackIn_247_0 = 0;
                stackIn_247_1 = ArchivedSpriteDecoder.field_c[var4_int];
                if (var11 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (stackIn_247_0 < stackIn_247_1) {
                  FriendlyFirePenalty.field_l.drawRightAligned(Integer.toString(ArchivedSpriteDecoder.field_c[var4_int]), 608, 12 + var3_int + 5, 8438015, -1);
                  SecondaryIntrusiveHashTable.field_i[var4_int][SecondaryIntrusiveDeque.field_d % SecondaryIntrusiveHashTable.field_i[var4_int].length].draw(506, -24 + var3_int);
                }
                var3_int += 48;
                var4_int++;
              }
              if (decompiledFrameCompleted0) {
                if (!AlternateUsernameLoginCredentials.field_n &&
                  AlternateUsernameLoginCredentials.field_p == null &&
                  null == ModalDialog.field_D &&
                  !FullscreenStatusDialog.pollLoginRetryReadiness(false)) {
                  FriendlyFirePenalty.field_l.drawParagraph(EncodedNameLoginCredentials.field_i, 484, -FriendlyFirePenalty.field_l.field_o + 15 + 4 + var3_int, 152, 1000, 16760896, -1, 1, 0, 20);
                  if (ScoreModifierCountStep.field_o.isEmpty() &&
                    ResizableModalDialog.field_O == 0 &&
                    ReflectionCheckAndCameraState.field_d == null) {
                    var4_intLifetime1 = 16760896;
                    var5_int = FriendlyFirePenalty.field_l.lineCount(PuzzleTile.field_e, 152);
                    var6 = -(10 * var5_int) + 100;
                    if (var5_int >= 3) {
                      var6 += 10;
                    }
                    var7 = 20 * var5_int + var6;
                    if (ScoreModifierCountStep.field_i >= 480 &&
                      ScoreModifierCountStep.field_i < 640 &&
                      IsaacRandom.field_h >= (4 + var3_int + var6) &&
                      var7 + 4 + var3_int > IsaacRandom.field_h) {
                      var4_intLifetime1 = 16777215;
                    }
                    FriendlyFirePenalty.field_l.drawParagraph(PuzzleTile.field_e, 484, -FriendlyFirePenalty.field_l.field_o + (15 + (4 + var3_int + var6)), 152, 1000, var4_intLifetime1, -1, 1, 0, 20);
                  }
                }
                decompiledFrameRemainder1 = (var11 != 0);
              }
            }
            if ((decompiledFrameRemainder1) &&
              (decompiledFrameCompleted0)) {
              BombTallyStep.drawNineSliceFrameWithOpacity(160, 54, var1_int - 54, LoginCredentials.field_b, 480, 160, param0 ^ 482);
              if ((ScoreModifierCountStep.field_o.isEmpty()) &&
                (ResizableModalDialog.field_O == 0) &&
                (ReflectionCheckAndCameraState.field_d == null) &&
                (!(ModalDialog.field_D instanceof LevelCompleteScene)) &&
                (!FriendlyFirePenalty.field_i)) {
                SoftwareRasterizer.setClip(484, 58, 636, var1_int - 4);
                StripedProgressWidget.drawTutorialBoardHints((byte) -51);
                SoftwareRasterizer.resetClip();
                if (var11 != 0) {
                  SoftwareRasterizer.setClip(480, 168, 640, var1_int);
                  BombTallyStep.drawNineSliceFrameWithOpacity(160, 166, -166 + var1_int, LoginCredentials.field_b, 480, 160, param0 - 478);
                  SoftwareRasterizer.resetClip();
                  DebouncedFieldValidator.field_a.drawTileInspectionPanel(-51);
                }
              }
            }
          } else {
            SoftwareRasterizer.setClip(480, 168, 640, var1_int);
            BombTallyStep.drawNineSliceFrameWithOpacity(160, 166, -166 + var1_int, LoginCredentials.field_b, 480, 160, param0 - 478);
            SoftwareRasterizer.resetClip();
            DebouncedFieldValidator.field_a.drawTileInspectionPanel(-51);
          }
          if (decompiledFrameCompleted0) {
            boolean decompiledFrameRemainder0 = true;
            if (!AlternateUsernameLoginCredentials.field_n &&
              AlternateUsernameLoginCredentials.field_p == null &&
              !FullscreenStatusDialog.pollLoginRetryReadiness(false)) {
              var2 = 476;
              if (null != DebouncedFieldValidator.field_a) {
                if (ScoreModifierCountStep.field_i >= 480 &&
                  640 > ScoreModifierCountStep.field_i &&
                  (var2 - 16) <= IsaacRandom.field_h &&
                  (4 + var2) > IsaacRandom.field_h) {
                  stackIn_138_0 = 1;
                } else {
                  stackIn_138_0 = 0;
                }
                var3_intLifetime1 = stackIn_138_0;
                stackIn_141_0 = 192;
                if (var3_intLifetime1 != 0) {
                  stackIn_142_1 = Spider.field_x;
                } else {
                  stackIn_142_1 = TextHotspotBounds.field_g;
                }
                MarkedValueWidgetRenderer.drawFrameFromSlices(stackIn_141_0, stackIn_142_1, 160, 20, 2, 480, var2 - 16);
                stackIn_145_0 = var2;
                stackIn_145_1 = false;
                if (var3_intLifetime1 == 0) {
                  stackIn_146_2 = 16760896;
                } else {
                  stackIn_146_2 = 16777215;
                }
                TextLayout.drawOutlinedSmallText(stackIn_145_0, stackIn_145_1, stackIn_146_2, 488, BombRevealStep.field_l);
                var4 = AlternateUsernameLoginCredentials.field_o;
                var5 = DebouncedFieldValidator.field_a;
                scanLoop1: while (true) {
                  if (null != ((TileInspectionEntry) (var5)).field_n) {
                    var5 = ((TileInspectionEntry) (var5)).field_n;
                    if (var11 == 0) {
                      continue;
                    }
                  } else {
                    if (!DebouncedFieldValidator.field_a.field_i &&
                      0 != DebouncedFieldValidator.field_a.field_g) {
                      break scanLoop1;
                    }
                  }
                  var4 = TextFieldValidator.field_g;
                  break;
                }
                stackIn_160_0 = var4;
                stackIn_160_1 = var2;
                if (var3_intLifetime1 != 0) {
                  stackIn_161_2 = 16777215;
                } else {
                  stackIn_161_2 = 12640511;
                }
                DefaultTextWidgetRenderer.drawRightAlignedOutlinedText(stackIn_160_0, stackIn_160_1, stackIn_161_2, 632, -60);
                decompiledFrameRemainder0 = (var11 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (ModalDialog.field_D instanceof LevelCompleteScene) {
                  if (ScoreModifierCountStep.field_i >= 480 &&
                    ScoreModifierCountStep.field_i < 640 &&
                    IsaacRandom.field_h >= var2 - 16 &&
                    IsaacRandom.field_h < 4 + var2) {
                    stackIn_180_0 = 1;
                  } else {
                    stackIn_180_0 = 0;
                  }
                  var3_intLifetime1Lifetime1 = stackIn_180_0;
                  stackIn_183_0 = 192;
                  if (var3_intLifetime1Lifetime1 == 0) {
                    stackIn_184_1 = TextHotspotBounds.field_g;
                  } else {
                    stackIn_184_1 = Spider.field_x;
                  }
                  MarkedValueWidgetRenderer.drawFrameFromSlices(stackIn_183_0, stackIn_184_1, 160, 20, 2, 480, -16 + var2);
                  stackIn_187_0 = var2;
                  stackIn_187_1 = false;
                  if (var3_intLifetime1Lifetime1 != 0) {
                    stackIn_188_2 = 16777215;
                  } else {
                    stackIn_188_2 = 16760896;
                  }
                  TextLayout.drawOutlinedSmallText(stackIn_187_0, stackIn_187_1, stackIn_188_2, 488, SparkBurstTileOverlay.field_u);
                  stackIn_191_0 = AccountNameCheckResultState.field_b;
                  stackIn_191_1 = var2;
                  if (var3_intLifetime1Lifetime1 != 0) {
                    stackIn_192_2 = 16777215;
                  } else {
                    stackIn_192_2 = 12640511;
                  }
                  DefaultTextWidgetRenderer.drawRightAlignedOutlinedText(stackIn_191_0, stackIn_191_1, stackIn_192_2, 632, -102);
                  decompiledFrameRemainder0 = (var11 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (ScoreModifierCountStep.field_i >= 480 &&
                    ScoreModifierCountStep.field_i < 640 &&
                    -16 + var2 <= IsaacRandom.field_h &&
                    (4 + var2) > IsaacRandom.field_h) {
                    stackIn_208_0 = 1;
                  } else {
                    stackIn_208_0 = 0;
                  }
                  var3_intLifetime1Lifetime2 = stackIn_208_0;
                  stackIn_211_0 = 192;
                  if (var3_intLifetime1Lifetime2 != 0) {
                    stackIn_212_1 = Spider.field_x;
                  } else {
                    stackIn_212_1 = TextHotspotBounds.field_g;
                  }
                  MarkedValueWidgetRenderer.drawFrameFromSlices(stackIn_211_0, stackIn_212_1, 160, 20, 2, 480, -16 + var2);
                  stackIn_215_0 = var2;
                  stackIn_215_1 = false;
                  if (var3_intLifetime1Lifetime2 != 0) {
                    stackIn_216_2 = 16777215;
                  } else {
                    stackIn_216_2 = 16760896;
                  }
                  TextLayout.drawOutlinedSmallText(stackIn_215_0, stackIn_215_1, stackIn_216_2, 488, SparkBurstTileOverlay.field_u);
                  stackIn_219_0 = ResizableModalDialog.field_I;
                  stackIn_219_1 = var2;
                  if (var3_intLifetime1Lifetime2 == 0) {
                    stackIn_220_2 = 12640511;
                  } else {
                    stackIn_220_2 = 16777215;
                  }
                  DefaultTextWidgetRenderer.drawRightAlignedOutlinedText(stackIn_219_0, stackIn_219_1, stackIn_220_2, 632, param0 ^ 414);
                  var2 -= 20;
                  if (ScoreModifierCountStep.field_i >= 480 &&
                    ScoreModifierCountStep.field_i < 640 &&
                    IsaacRandom.field_h >= (-16 + var2) &&
                    IsaacRandom.field_h < (4 + var2)) {
                    stackIn_233_0 = 1;
                  } else {
                    stackIn_233_0 = 0;
                  }
                  var3_intLifetime1Lifetime3 = stackIn_233_0;
                  stackIn_236_0 = 192;
                  if (var3_intLifetime1Lifetime3 != 0) {
                    stackIn_237_1 = Spider.field_x;
                  } else {
                    stackIn_237_1 = TextHotspotBounds.field_g;
                  }
                  MarkedValueWidgetRenderer.drawFrameFromSlices(stackIn_236_0, stackIn_237_1, 160, 20, 2, 480, var2 - 16);
                  stackIn_240_0 = var2;
                  stackIn_240_1 = false;
                  if (var3_intLifetime1Lifetime3 != 0) {
                    stackIn_241_2 = 16777215;
                  } else {
                    stackIn_241_2 = 16760896;
                  }
                  TextLayout.drawOutlinedSmallText(stackIn_240_0, stackIn_240_1, stackIn_241_2, 488, BoundedRandomAccessFile.field_f);
                  stackIn_244_0 = DialogMessagePane.field_J;
                  stackIn_244_1 = var2;
                  if (var3_intLifetime1Lifetime3 == 0) {
                    stackIn_245_2 = 12640511;
                  } else {
                    stackIn_245_2 = 16777215;
                  }
                  DefaultTextWidgetRenderer.drawRightAlignedOutlinedText(stackIn_244_0, stackIn_244_1, stackIn_245_2, 632, 9);
                }
              }
            }
            SoftwareRasterizer.setClip(0, 0, 640, 54);
            MarkedValueWidgetRenderer.drawFrameFromSlices(224, ByteArrayPoolSupport.field_d, 162, 56, 2, 480, 0);
            SoftwareRasterizer.resetClip();
            var2 = CampaignAndOfflineSupport.field_a.size();
            stackIn_247_0 = 1;
            stackIn_247_1 = CrystalTile.field_o;
          }
          if (stackIn_247_0 == stackIn_247_1) {
            var2 = 70;
            if (60 > FrameTimer.field_b[CrystalTile.field_o]) {
              var2 = 60;
            }
          }
          var3 = AgeValidator.substituteIndexedPlaceholders(new String[]{Integer.toString(PlayerExplosionAnimation.field_o + 1), Integer.toString(var2)}, QuickChatPhraseRepository.field_e, 3);
          FriendlyFirePenalty.field_l.drawCentred(var3, 559, 22, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var3, 561, 22, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var3, 560, 21, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var3, 560, 23, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var3, 560, 22, 16760896, -1);
          var4Lifetime1 = ((CampaignLevel) (CampaignAndOfflineSupport.field_a.elementAt(PlayerExplosionAnimation.field_o))).field_e;
          FriendlyFirePenalty.field_l.drawCentred(var4Lifetime1, 559, 42, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var4Lifetime1, 561, 42, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var4Lifetime1, 560, 41, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var4Lifetime1, 560, 43, 0, -1);
          FriendlyFirePenalty.field_l.drawCentred(var4Lifetime1, 560, 42, 12640511, -1);
          if (!PlayerLevelStatistics.field_a) {
            if (!(ModalDialog.field_D instanceof LevelCompleteScene) &&
              !FriendlyFirePenalty.field_i) {
              var5_intLifetime1 = 0;
              var6Lifetime1 = 0;
              while (true) {
                if (var6Lifetime1 < 3) {
                  stackOut_260_0 = PlayerResultState.field_a[var6Lifetime1].field_b;
                  stackIn_268_0 = stackOut_260_0 ? 1 : 0;
                  stackIn_261_0 = stackOut_260_0;
                  if (var11 == 0) {
                    if (stackIn_261_0) {
                      var5_intLifetime1++;
                    }
                    var6Lifetime1++;
                    continue;
                  }
                } else {
                  var6Lifetime1 = 536 - 26 * (var5_intLifetime1 - 1);
                  stackIn_268_0 = 0;
                }
                break;
              }
              var7Lifetime1 = stackIn_268_0;
              while (var7Lifetime1 < 3) {
                if (var11 != 0) {
                  return;
                }
                if (PlayerResultState.field_a[var7Lifetime1].field_b) {
                  boolean decompiledFrameRemainder2 = true;
                  if (null == PlayerAndAccountResultSupport.field_a[var7Lifetime1]) {
                    var8 = ScoreModifierCountStep.field_o.size();
                    var9 = 0;
                    scanLoop2: while (true) {
                      if (var9 < var8) {
                        var10 = (PlayerTileEntity) (ScoreModifierCountStep.field_o.elementAt(var9));
                        stackIn_293_0 = ~var10.field_u;
                        stackIn_293_1 = ~var7Lifetime1;
                        if (stackIn_293_0 == stackIn_293_1) {
                          var10.field_I.drawPlayerAnimation(false, 24, 24, (byte) -97, true, var6Lifetime1, 72);
                          break scanLoop2;
                        }
                        var9++;
                        continue;
                      }
                      DialogMessagePane.field_A.drawGrayModulated(var6Lifetime1, 60, LevelCompleteEntrancePhase.field_f[var7Lifetime1]);
                      break;
                    }
                    decompiledFrameRemainder2 = false;
                  }
                  else {
                    PlayerAnimationSprites.field_a[3][(SecondaryIntrusiveDeque.field_d >> 2) % TallyAnimationData.field_c[3]].drawGrayModulated(var6Lifetime1, 48, LevelCompleteEntrancePhase.field_f[var7Lifetime1]);
                    RasterClipManager.field_b[var7Lifetime1].draw(-(RasterClipManager.field_b[var7Lifetime1].field_n / 2) + (24 + var6Lifetime1), 110);
                  }
                  stackIn_293_0Lifetime1 = ~PlayerResultState.field_a[var7Lifetime1].field_i;
                  stackIn_293_1Lifetime1 = -1;
                  if (stackIn_293_0Lifetime1 < stackIn_293_1Lifetime1) {
                    LevelMenuRow.field_q.drawCentred(Integer.toString(PlayerResultState.field_a[var7Lifetime1].field_i), 23 + var6Lifetime1, 160, LevelCompleteEntrancePhase.field_f[var7Lifetime1], -1);
                  }
                  var6Lifetime1 += 52;
                }
                var7Lifetime1++;
              }
              if (var11 == 0) {
                return;
              }
            }
            if (CrystalTile.field_o == 1) {
              var5Lifetime1 = null;
              if (PlayerExplosionAnimation.field_o == 19) {
                var5Lifetime1 = AgeValidator.substituteIndexedPlaceholders(new String[]{"80C0FF", CipherPacketBuffer.field_t[0], CipherPacketBuffer.field_t[1]}, PlayerTileAnimation.field_e, 3);
              }
              if (39 == PlayerExplosionAnimation.field_o) {
                var5Lifetime1 = AgeValidator.substituteIndexedPlaceholders(new String[]{"80C0FF", CipherPacketBuffer.field_t[1], CipherPacketBuffer.field_t[2]}, PlayerTileAnimation.field_e, 3);
              }
              if (PlayerExplosionAnimation.field_o == 59) {
                var5Lifetime1 = AgeValidator.substituteIndexedPlaceholders(new String[]{"80C0FF", CipherPacketBuffer.field_t[2]}, CheckboxWidget.field_G, 3);
              }
              if (69 == PlayerExplosionAnimation.field_o) {
                var5Lifetime1 = PasswordValidator.field_n;
              }
              if (var5Lifetime1 != null) {
                FriendlyFirePenalty.field_l.drawParagraph((String) (var5Lifetime1), 486, 54, 148, 114, 16760896, -1, 1, 1, 20);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "qb.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        try {
          field_b = null;
          int var1_int = 107 / ((param0 + 36) / 38);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qb.A(" + param0 + ')');
        }
    }

    abstract byte[] getBytes(int param0);

    abstract void setBytes(byte[] param0, int param1);

    final static void loadSharedInterfaceText(ResourceArchive param0, int param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2590_0;
            StringBuilder stackIn_2590_1;
            String stackIn_2591_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            ResourceArchive param0;
            int param1;
            boolean finished;
            ClientTextLoader(ResourceArchive initialParam0, int initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2590_0 = null;
                this.stackIn_2590_1 = null;
                this.stackIn_2591_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                AgeValidator.field_i = param0;
                var2 = WhirlpoolHasher.readLocalizedTextResource("loginm3", 5236);
                if (var2 != null) {
                  MouseWheelInput.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loginm2", 5236);
                if (null != var2) {
                  MainMenu.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loginm1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("idlemessage20min", 5236);
                if (var2 != null) {
                  RasterStateSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("error_js5crc", 5236);
                if (null != var2) {
                  ArchivedSpriteDecoder.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("error_js5io", 5236);
                if (null != var2) {
                  Bomb.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("error_js5connect_full", 5236);
                if (null != var2) {
                  KeyboardFrameStateSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("error_js5connect", 5236);
                if (var2 != null) {
                  AgeValidator.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_gameupdated", 5236);
                if (var2 != null) {
                  TeleportParticleOverlay.field_o = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_unable", 5236);
                if (null != var2) {
                  CloneableTileOverlay.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_ineligible", 5236);
                if (var2 != null) {
                  StartupLogoAndAccountSupport.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("usernameprompt", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("passwordprompt", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("andagainprompt", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ticketing_read", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ticketing_ignore", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ticketing_oneunread", 5236);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ticketing_xunread", 5236);
                if (null != var2) {
                  BouncyBall.field_t = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ticketing_gotowebsite", 5236);
                if (null != var2) {
                  LastCrystalBonus.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ticketing_waitingformessages", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_on", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_off", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_lobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_public", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_ignore", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_tips", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_private", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_entered_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_joined_your_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_entered_other_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_left_lobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_lost_con", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_cannot_join_full", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_cannot_join_inprogress", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_declined_invite", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_withdrew_request", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_removed", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_x_dropped_out", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_entered_other_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_game_is_full", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_game_has_started", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_you_declined_invite", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_invite_withdrawn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_request_declined", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_request_withdrawn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_all_players_have_left", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_lobby_name", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_lobby_rating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_lobby_friend_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_lobby_friend_rm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_lobby_name_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_lobby_name_rm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_lobby_location", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gamelist_all_games", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gamelist_status", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gamelist_owner", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gamelist_players", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gamelist_avg_rating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gamelist_options", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gamelist_elapsed_time", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_play_rated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_create_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_options", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_options_whocanjoin", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_options_players", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_options_dontmind", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_options_allow_spectate", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_options_ratedgametype", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("yes", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("no", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_invite_players", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("close", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("add_x_to_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("add_x_to_ignore", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rm_x_from_friends", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rm_x_from_ignore", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("send_pm_to_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("send_qc_to_x", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("send_pm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("invite_accept_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("invite_decline_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("join_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("join_request_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("join_withdraw_request_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gameopt_kick_x_from_this_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gameopt_withdraw_invite_to_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gameopt_accept_x_into_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gameopt_reject_x_from_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_gameopt_invite_x_to_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("report_x_for_abuse", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unable_to_send_message_password_a", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unable_to_send_message_password_b", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_lobby_show_all", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_lobby_friends_only", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_lobby_friends", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_lobby_hide", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_game_show_all", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_game_friends_only", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_game_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_game_hide", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_pm_show_all", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_pm_friends_only", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_pm_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mu_chat_invisible_and_silent_mode", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_have_been_removed_from_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("your_rating_is_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_are_on_x_server", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rated_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unrated_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rated_game_tips", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("searching_for_opponent_singular", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("searching_for_opponents_plural", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("find_opponent_singular", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("find_opponents_plural", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rated_game_tips_setup_singular", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rated_game_tips_setup_plural", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waiting_to_start_hint", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("your_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("game_full", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("join_requests_one", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("join_requests_many", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waiting_for_x_to_start_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("game_options_changed", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("players_x_of_y", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("message_lobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_lobby", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("message_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("message_team", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("kick", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("inviting_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("x_wants_to_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("accept", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reject", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("invite", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("status_concluded", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("status_spectate", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("status_playing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("status_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("status_private", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("status_full", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("players_in_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_are_invited_to_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("asking_to_join_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("who_can_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_can_join", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_can_ask_to_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_cannot_join_in_progress", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_can_spectate", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("you_can_not_spectate", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("spectate_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hide_players_in_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("show_players_in_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("connecting_to_friend_server_twoline", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading", 5236);
                if (null != var2) {
                  ArchiveProgressDisplay.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("offline", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("multiconst_invite_only", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("multiconst_clan", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("multiconst_friends", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("multiconst_similar_rating", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("multiconst_open", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("no_options_available", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reportabuse", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("presstabtochat", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pressf10toquickchat", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("dob_chatdisabled", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("dob_enterforchat", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("tab_hidechattemporarily", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("esc_cancelprivatemessage", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("esc_cancelthisline", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("privatequickchat_from_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("privatequickchat_to_x", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("privatechat_blankarea_explanation", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("publicchat_unavailable_ratedgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("privatechat_friend_offline", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("privatechat_friend_notlisted", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("chatviewscrolledup", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("thisisrunescapeclan", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("thisisrunescapeclan_notowner", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("runescapeclan", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rated_membersonly", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_membersonly", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_1moreratedgame", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_moreratedgames", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_needrating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_unratedonly", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_notunlocked", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_cannotbecombined1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_cannotbecombined2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_playernotmember", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_younotmember", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_playerneedsrating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_youneedrating", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_playerneedsratedgames", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_youneedratedgames", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_playerneeds1ratedgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_youneed1ratedgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_playerhasntunlocked", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_youhaventunlocked", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_trychanging1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_trychanging2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_needchanging1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_needchanging2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_mightchange", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_playersdontqualify", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_playersdontqualify_selectgametab", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_unselectedoptions", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_pleaseselectoption1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_pleaseselectoption2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_badnumplayers", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_inviteplayers_or_trychanging1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_inviteplayers_or_trychanging2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_novalidcombos", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameopt_pleasetrychanging", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ra_title", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ra_mutethisplayer", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ra_suggestmute", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ra_intro", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ra_intro_no_name", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ra_explanation", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_pillar_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_0_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_0_1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_0_2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_0_3", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_0_4", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_0_5", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_pillar_1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_1_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_1_1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_1_2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_1_3", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_1_4", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_pillar_2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_2_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_2_1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rule_2_2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("createafreeaccount", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("cancel", 5236);
                if (null != var2) {
                  GameAppletShell.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleaselogintoplay", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleaselogin", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleaselogin_member", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("invaliduserorpass", 5236);
                if (null != var2) {
                  DisplayMode.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleasetryagain", 5236);
                if (var2 != null) {
                  SecondaryNodeDeque.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleasereenterpass", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("playfreeversion", 5236);
                if (var2 != null) {
                  GameCanvas.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reloadgame", 5236);
                if (var2 != null) {
                  PacketBuffer.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("toserverlist", 5236);
                if (null != var2) {
                  MenuControl.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("tocustomersupport", 5236);
                if (var2 != null) {
                  ValidationStatusIcon.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("changedisplayname", 5236);
                if (null != var2) {
                  TextMenuLabel.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("returntohomepage", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("justplay", 5236);
                if (null != var2) {
                  MarkedValueWidgetRenderer.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("justplay_excl", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login", 5236);
                if (var2 != null) {
                  NameAvailabilityCheck.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("goback", 5236);
                if (null != var2) {
                  ProfileDataRequest.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("otheroptions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("proceed", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("connectingtoserver", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleasewait", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("logging_in", 5236);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("backtoerror", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleasecheckinternet", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("attemptingtoreconnect", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("connectionlost_reconnecting", 5236);
                if (null != var2) {
                  AccountFlowAndDeathAnimationSupport.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("connectionlost_withreason", 5236);
                if (var2 != null) {
                  SpatialSoundEffect.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("passwordverificationrequired", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("invalidpass", 5236);
                if (var2 != null) {
                  TeleportTile.field_r = EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("retry", 5236);
                if (var2 != null) {
                  BombClearingBonus.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("back", 5236);
                if (var2 != null) {
                  HighScoreAndQuickChatSupport.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("exitfullscreenmode", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quittowebsite", 5236);
                if (null != var2) {
                  ClientExceptionSupport.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("connectionrestored", 5236);
                if (null != var2) {
                  ChatHistoryAndTallySupport.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("warning_ifyouquit", 5236);
                if (var2 != null) {
                  OffsetEntityTile.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("warning_ifyouquitorleavepage", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("resubscribe_withoutlosing_fs", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("resubscribe_withoutlosing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("customersupport_withoutlosing_fs", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("customersupport_withoutlosing", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("js5help_withoutlosing_fs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("js5help_withoutlosing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("checkinternet_withoutlosing_fs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("checkinternet_withoutlosing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_intro", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_sameaccounttip_unnamed", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("dateofbirthprompt", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fetchingcountrylist", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("countryprompt", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("countrylisterror", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("theonlypersonalquestions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_submittingdata", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("check", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_pleasechooseausername", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_usernameblurb", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("checkingavailability", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("checking", 5236);
                if (null != var2) {
                  AppletNavigation.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_namealreadytaken", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_sameaccounttip_named", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_nosuggestions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alternativelygoback", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_available", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_willnowshowtermsandconditions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fetchingterms", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("termserror", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_iagree", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_idisagree", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_pleasescrolldowntoaccept", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_linkaddress", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("openinpopupwindow", 5236);
                if (null != var2) {
                  HighScoreSubmission.field_r = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create", 5236);
                if (var2 != null) {
                  TextLinkRenderer.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_pleasechooseapassword", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_passwordblurb", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_nevergivepassword", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("creatingyouraccount", 5236);
                if (null != var2) {
                  GuestAccountMenu.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_youmustaccept", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_passwordsdifferent", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_success", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("day", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("month", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("year", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,0", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,1", 5236);
                if (null != var2) {
                  Bzip2State.field_E[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,2", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,3", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,4", 5236);
                if (null != var2) {
                  Bzip2State.field_E[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,5", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,6", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,7", 5236);
                if (null != var2) {
                  Bzip2State.field_E[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,8", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,9", 5236);
                if (null != var2) {
                  Bzip2State.field_E[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,10", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("monthnames,11", 5236);
                if (null != var2) {
                  Bzip2State.field_E[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_welcome", 5236);
                if (var2 != null) {
                  BufferedSocket.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_u13_welcome", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_createanaccount", 5236);
                if (var2 != null) {
                  LaserTraceCursor.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_username", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_displayname", 5236);
                if (var2 != null) {
                  TextLayout.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_password", 5236);
                if (var2 != null) {
                  SpiderClearingBonus.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_password_confirm", 5236);
                if (null != var2) {
                  AccountServiceResult.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_email", 5236);
                if (null != var2) {
                  ArchiveLoadingProgress.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_email_confirm", 5236);
                if (var2 != null) {
                  BombRevealStep.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_age", 5236);
                if (null != var2) {
                  DecodedSpritePixels.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_u13_email", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_u13_email_confirm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_dob", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_country", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alternatives_header", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alternatives_select", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_suggestions", 5236);
                if (null != var2) {
                  IntrusiveDeque.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_more_suggestions", 5236);
                if (null != var2) {
                  SpiderAttackPlayerAnimation.field_p = EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_select_alternative", 5236);
                if (null != var2) {
                  KeyRevealStep.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_optin_news", 5236);
                if (var2 != null) {
                  Bzip2State.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_agreeterms", 5236);
                if (var2 != null) {
                  SingleSequencePlayerAnimation.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_u13terms", 5236);
                if (null != var2) {
                  MembershipOfferSupport.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_username_email", 5236);
                if (var2 != null) {
                  CachedArchiveSource.field_q = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_username", 5236);
                if (null != var2) {
                  LoadingScreenState.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_email", 5236);
                if (null != var2) {
                  ContactListEntry.field_bb = EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_username_tooltip", 5236);
                if (null != var2) {
                  IntrusiveDequeIterator.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_password_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_login_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_create_tooltip", 5236);
                if (var2 != null) {
                  GameCanvas.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_justplay_tooltip", 5236);
                if (null != var2) {
                  CipherPacketBuffer.field_o = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_back_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_no_displayname", 5236);
                if (var2 != null) {
                  AccountFlowAndDeathAnimationSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_username_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_username_hint", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_displayname_tooltip", 5236);
                if (null != var2) {
                  BallRevealStep.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_displayname_hint", 5236);
                if (var2 != null) {
                  SpiderClearingBonus.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_password_tooltip", 5236);
                if (null != var2) {
                  LevelProgressUpdate.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_password_hint", 5236);
                if (var2 != null) {
                  ArchiveSourceManager.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_password_confirm_tooltip", 5236);
                if (var2 != null) {
                  SecondCrystalCountStep.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_email_tooltip", 5236);
                if (var2 != null) {
                  FriendlyFirePenalty.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_email_confirm_tooltip", 5236);
                if (var2 != null) {
                  MarkedValueWidget.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_age_tooltip", 5236);
                if (null != var2) {
                  LoginPacketSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_optin_news_tooltip", 5236);
                if (var2 != null) {
                  ProgressMessageDialog.field_fb = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_u13_email_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_u13_email_confirm_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_dob_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_country_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_optin_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_continue", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_username_unavailable", 5236);
                if (var2 != null) {
                  ResourceArchive.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_username_available", 5236);
                if (null != var2) {
                  KeyboardFrameStateSupport.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_namelength", 5236);
                if (var2 != null) {
                  SingleChildWidgetContainer.field_v = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_namechars", 5236);
                if (null != var2) {
                  AccountLoginText.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_nameleadingspace", 5236);
                if (var2 != null) {
                  StartupLogoAndAccountSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_doublespace", 5236);
                if (null != var2) {
                  LevelLostExitPhase.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_passchars", 5236);
                if (var2 != null) {
                  ScoreTallyStep.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_passrepeated", 5236);
                if (null != var2) {
                  StyledWidgetRenderer.field_q = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_passlength", 5236);
                if (var2 != null) {
                  MarkedValueWidget.field_G = EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_passcontainsname", 5236);
                if (null != var2) {
                  HighScoreNameEntry.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_passcontainsemail", 5236);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_passcontainsname_partial", 5236);
                if (var2 != null) {
                  LoginResultAndFriendLookup.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_checkname", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_invalidemail", 5236);
                if (null != var2) {
                  LoginCredentials.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_email_unavailable", 5236);
                if (var2 != null) {
                  AsyncUrlDownload.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_invaliddate", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_invalidage", 5236);
                if (var2 != null) {
                  TextLineMetrics.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_yearrange", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_alert_mismatch", 5236);
                if (null != var2) {
                  FontAndLevelProgressSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_passwordvalid", 5236);
                if (null != var2) {
                  OffsetEntityTile.field_u = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_emailvalid", 5236);
                if (null != var2) {
                  FirstCrystalTallyStep.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("create_account_success", 5236);
                if (null != var2) {
                  StartupProgressState.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("invalid_name", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("cannot_add_yourself", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unable_to_add_friend", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unable_to_add_ignore", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unable_to_delete_friend", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unable_to_delete_ignore", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("friendlistfull", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("friendlistdupe", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("friendnotfound", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ignorelistfull", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ignorelistdupe", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ignorenotfound", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("removeignorefirst", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("removefriendfirst", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("enterfriend_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("enterfriend_del", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("enterignore_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("enterignore_del", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("text_removed_from_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("text_lobby_pleaselogin_free", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("opengl", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("sse", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("purejava", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_graphics", 5236);
                if (var2 != null) {
                  MainMenu.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_models", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_fonts", 5236);
                if (var2 != null) {
                  NetworkArchiveRequest.field_w = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_soundeffects", 5236);
                if (var2 != null) {
                  AccountDialogActions.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_music", 5236);
                if (null != var2) {
                  ClientSessionPacketSupport.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_instruments", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_levels", 5236);
                if (null != var2) {
                  PlayerAnimationSprites.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_extradata", 5236);
                if (null != var2) {
                  ClientServicesAndAudioState.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_languages", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_textures", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("waitingfor_animations", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_graphics", 5236);
                if (var2 != null) {
                  ProfileDataRequest.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_models", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_fonts", 5236);
                if (null != var2) {
                  PasswordValidator.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_soundeffects", 5236);
                if (null != var2) {
                  MenuOverlay.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_music", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_instruments", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_levels", 5236);
                if (var2 != null) {
                  AccountFormValue.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_extradata", 5236);
                if (var2 != null) {
                  ResultScenePhase.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_languages", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_textures", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("loading_animations", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_graphics", 5236);
                if (null != var2) {
                  FieldValidationState.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_models", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_soundeffects", 5236);
                if (null != var2) {
                  BoundedRandomAccessFile.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_music", 5236);
                if (var2 != null) {
                  SecondaryNodeDeque.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_levels", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_languages", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_animations", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unpacking_toolkit", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("instructions", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("tutorial", 5236);
                if (null != var2) {
                  AsyncUrlDownload.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("playtutorial", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("sound_colon", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("music_colon", 5236);
                if (null != var2) {
                  MembershipOfferSupport.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fullscreen", 5236);
                if (null != var2) {
                  ArchiveProgressDisplay.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("screensize", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("highscores", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rankings", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("achievements", 5236);
                if (var2 != null) {
                  TextMenuLabel.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("achievementsthisgame", 5236);
                if (null != var2) {
                  PcmOutputWorker.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("achievementsthissession", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("watchintroduction", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quit", 5236);
                if (var2 != null) {
                  AccountRegistrationPanel.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("login_createaccount", 5236);
                if (var2 != null) {
                  AccountServiceResult.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("tohighscores", 5236);
                if (var2 != null) {
                  ArchivedSpriteDecoder.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("returntomainmenu", 5236);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  SpiderSpritesAndMenuText.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("returntopausemenu", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("returntooptionsmenu_notpaused", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mainmenu", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pausemenu", 5236);
                if (null != var2) {
                  ResizableModalDialog.field_I = EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("optionsmenu_notpaused", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("menu", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("selectlevel", 5236);
                if (var2 != null) {
                  WeightedLruCache.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("nextlevel", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("startgame", 5236);
                if (null != var2) {
                  TextMenuButton.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("newgame", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("resumegame", 5236);
                if (var2 != null) {
                  ResumeLoginMenu.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("resumetutorial", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("skip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("skiptutorial", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("skipending", 5236);
                if (null != var2) {
                  AccountNameCheckResultState.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("restartlevel", 5236);
                if (var2 != null) {
                  DialogMessagePane.field_J = EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("endtest", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("endgame", 5236);
                if (null != var2) {
                  TooltipRenderer.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("endtutorial", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ok", 5236);
                if (var2 != null) {
                  RankingTableRequest.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("on", 5236);
                if (var2 != null) {
                  StyledWidgetRenderer.field_t = EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("off", 5236);
                if (null != var2) {
                  LoginPanel.field_D = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("previous", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("prev", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("next", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_colon", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hotseatmultiplayer", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("entermultiplayerlobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("singleplayergame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("returntogame", 5236);
                if (var2 != null) {
                  ArchiveLoadingProgress.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("endgameresign", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("offerdraw", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("canceldraw", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("acceptdraw", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("resign", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("returntolobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("cont", 5236);
                if (var2 != null) {
                  FriendlyFirePenalty.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("continue_spectating", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("messages", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_fastest", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_medium", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_best", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_directx", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_opengl", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_java", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_quality_high", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_quality_low", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_mode", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_quality", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mode", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quality", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("keys", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("objective", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("currentobjective", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pressescforpausemenu", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pressescforpausemenuortoskiptutorial", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pressescforoptionsmenu_doesntpause", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pressescforoptionsmenu_doesntpause_short", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("powerups", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("latestlevel_suffix", 5236);
                if (null != var2) {
                  DiskArchiveRequest.field_r = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedlevel_name", 5236);
                if (var2 != null) {
                  AdvanceLevelAfterTallyPhase.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedlevel_cannotplayreason", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedlevel_cannotplayreason_shorter", 5236);
                if (var2 != null) {
                  FriendlyFirePenalty.field_k = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedworld_cannotplayreason", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("memberslevel_name", 5236);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("memberslevel_cannotplayreason", 5236);
                if (var2 != null) {
                  LevelMenuRow.field_u = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("membersworld_cannotplayreason", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedlevel_createtip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedlevel_createtip_line1", 5236);
                if (null != var2) {
                  AccountErrorAndReportState.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedlevel_createtip_line2", 5236);
                if (null != var2) {
                  AppletNavigation.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("unreachedlevel_logintip", 5236);
                if (var2 != null) {
                  TextLineMetrics.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("memberslevel_logintip", 5236);
                if (var2 != null) {
                  ArchiveProgressDisplay.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("displayname_none", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("levelxofy1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("levelxofy2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("levelxofy", 5236);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_e = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ingame_level", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mouseoveranicon", 5236);
                if (null != var2) {
                  StickyBall.field_A = EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("notyetachieved", 5236);
                if (null != var2) {
                  CheckboxRenderer.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("achieved", 5236);
                if (null != var2) {
                  IsaacRandom.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("orbpoints", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("orbcoins", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("orbpoints_colon", 5236);
                if (var2 != null) {
                  GzipDecompressor.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("orbcoins_colon", 5236);
                if (var2 != null) {
                  AccountCreationAndBoardSupport.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("achieved_colon_description", 5236);
                if (null != var2) {
                  CheckboxIconRenderer.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("secretachievement", 5236);
                if (null != var2) {
                  PlayerLevelStatistics.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("no_highscores", 5236);
                if (var2 != null) {
                  CrazyCrystals.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_name", 5236);
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_G = EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_level", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_fromlevel", 5236);
                if (null != var2) {
                  GuestAccountMenu.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_tolevel", 5236);
                if (var2 != null) {
                  StartupRasterAndLoginSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_score", 5236);
                if (null != var2) {
                  AnimatedResultScene.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_end", 5236);
                if (var2 != null) {
                  WhirlpoolHasher.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("ingame_score", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("score_colon", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_leavegame", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_offerrematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_offerrematch_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_acceptrematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_acceptrematch_unrated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_cancelrematch", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_cancelrematch_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_rematchnewgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_rematchnewgame_unrated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_wantstodraw", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_offersrematch", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_offersrematch_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_youofferrematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_youofferrematch_unrated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_youofferdraw", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_youresigned", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_youresigned_rematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_hasresignedandleft", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_hasresigned_rematch", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_hasresigned", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_hasleft", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_haswon", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_youhavewon", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_gamedrawn", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_timeremaining", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_x_turn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_yourturn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("gameover", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_hidechat", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_showchat_nounread", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_showchat_unread1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mp_showchat_unread2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("click_to_quickchat", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("autorespond", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_help", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_help_title", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_help,0", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_help,1", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_help,2", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_help,3", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_help,4", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_help,5", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_keys,0", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_keys,1", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_keys,2", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_keys,3", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_keys,4", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("quickchat_shortcut_keys,5", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("keychar_the_character_under_questionmark", 5236);
                if (null != var2) {
                  NetworkArchiveRequest.decodeCp1252Byte(-35, var2[0]);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_noratings", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_rating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_played", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_won", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_lost", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_drawn", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("benefits_fullscreen", 5236);
                if (null != var2) {
                  TextMenuButton.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("benefits_noadverts", 5236);
                if (null != var2) {
                  SpiderCountStep.field_j = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("benefits_price", 5236);
                if (var2 != null) {
                  Bzip2State.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("members_expansion_benefits,0", 5236);
                if (null != var2) {
                  MembershipAndSessionMenuSupport.field_b[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("members_expansion_benefits,1", 5236);
                if (var2 != null) {
                  MembershipAndSessionMenuSupport.field_b[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("members_expansion_benefits,2", 5236);
                if (null != var2) {
                  MembershipAndSessionMenuSupport.field_b[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("members_expansion_price_top", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("members_expansion_price_bottom", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_lost_seq,0", 5236);
                if (var2 != null) {
                  StripedProgressWidget.field_G[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_lost_seq,1", 5236);
                if (var2 != null) {
                  StripedProgressWidget.field_G[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_lost_seq,2", 5236);
                if (null != var2) {
                  StripedProgressWidget.field_G[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_lost_seq,3", 5236);
                if (var2 != null) {
                  StripedProgressWidget.field_G[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_lost", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_restored", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_please_check", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_wait", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_retry", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_resume", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_or", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_exitfs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_exitfs_quit", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_quit", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_check_fs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("reconnect_check_nonfs", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_accept_beforeaccept", 5236);
                if (null != var2) {
                  AccountCreationResultPanel.field_rb = EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_button_accept", 5236);
                if (var2 != null) {
                  BombTallyStep.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_accept_afteraccept", 5236);
                if (null != var2) {
                  PlayerSparkBurstAnimation.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_button_cancel", 5236);
                if (null != var2) {
                  IntrusiveNode.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_accept_aftercancel", 5236);
                if (var2 != null) {
                  AchievementSubmission.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_accept_countdown_sing", 5236);
                if (var2 != null) {
                  LoginResultAndFriendLookup.field_b = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_accept_countdown_pl", 5236);
                if (null != var2) {
                  ModelMesh.field_t = EncodedNameLoginCredentials.decodeCp1252Text((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_nonmember", 5236);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_button_close", 5236);
                if (var2 != null) {
                  SpiderAttackPlayerAnimation.field_o = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_button_members", 5236);
                if (var2 != null) {
                  ExplosionTileOverlay.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_unavailable", 5236);
                if (param1 >= -53) {
                  field_b = (RgbSprite) null;
                }
                if (var2 != null) {
                  WeightedCacheEntry.field_m = EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_unavailable_try_signed_applet", 5236);
                if (null != var2) {
                  FullscreenStatusDialog.field_U = EncodedNameLoginCredentials.decodeCp1252Text((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_focus", 5236);
                if (null != var2) {
                  NameSuggestionsPanel.field_C = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_focus_or_resolution", 5236);
                if (null != var2) {
                  CipherPacketBuffer.field_n = EncodedNameLoginCredentials.decodeCp1252Text((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_timeout", 5236);
                if (null != var2) {
                  BallClearingBonus.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("fs_button_tryagain", 5236);
                if (var2 != null) {
                  MostCrystalsBonus.field_h = EncodedNameLoginCredentials.decodeCp1252Text((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_ui_fs_countdown", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_caption_title", 5236);
                if (null != var2) {
                  SaveResultsAndMembershipSupport.field_d = EncodedNameLoginCredentials.decodeCp1252Text((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_including_gamename", 5236);
                if (null != var2) {
                  TextMenuLabel.field_l = EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_full_access_1", 5236);
                if (var2 != null) {
                  SpiderAttackPlayerAnimation.field_i = EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_full_access_2", 5236);
                if (var2 != null) {
                  ByteStorageAndMenuSupport.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_achievement_count_1", 5236);
                if (var2 != null) {
                  PlayerTileEntity.field_z = EncodedNameLoginCredentials.decodeCp1252Text((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_achievement_count_2", 5236);
                if (var2 != null) {
                  MirrorTile.field_s = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_exclusive_1", 5236);
                if (var2 != null) {
                  NanoFrameTimer.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mb_exclusive_2", 5236);
                if (var2 != null) {
                  IntrusiveNode.field_c = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("me_extra_benefits", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_friend_tip", 5236);
                if (null != var2) {
                  PlayerFallIntoHoleAnimation.field_g = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_friend_tip_multi", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_mode_name,0", 5236);
                if (null != var2) {
                  EditableTextField.field_Q[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_mode_name,1", 5236);
                if (null != var2) {
                  EditableTextField.field_Q[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("hs_mode_name,2", 5236);
                if (null != var2) {
                  EditableTextField.field_Q[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_mode_name,0", 5236);
                if (null != var2) {
                  ByteStorageAndMenuSupport.field_b[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_mode_name,1", 5236);
                if (var2 != null) {
                  ByteStorageAndMenuSupport.field_b[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_mode_long_name,0", 5236);
                if (null != var2) {
                  NetworkArchiveRequest.field_x[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("rating_mode_long_name,1", 5236);
                if (var2 != null) {
                  NetworkArchiveRequest.field_x[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_fixed_size", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_resizable", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_fullscreen", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_done", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_apply", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_title", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_instruction", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("graphics_config_need_memory", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("pleasewait_dotdotdot", 5236);
                if (var2 != null) {
                  ClientErrorReporter.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("serviceunavailable", 5236);
                if (null != var2) {
                  FrameTimer.field_a = EncodedNameLoginCredentials.decodeCp1252Text((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("createtouse", 5236);
                if (null != var2) {
                  SingleSequencePlayerAnimation.field_f = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("achievementsoffline", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("warning", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("DEFAULT_PLAYER_NAME", 5236);
                if (var2 != null) {
                  StandardContentDialog.field_eb = EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin1", 5236);
                if (null != var2) {
                  ArchiveIndex.field_o = EncodedNameLoginCredentials.decodeCp1252Text((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin2,1", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin2,2", 5236);
                if (null != var2) {
                  SpiderWebTile.field_m[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin2,3", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin2,4", 5236);
                if (null != var2) {
                  SpiderWebTile.field_m[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin2,5", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin2,6", 5236);
                if (null != var2) {
                  SpiderWebTile.field_m[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin2,7", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin3,1", 5236);
                if (null != var2) {
                  LoginRequestType.field_a[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin3,2", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin3,3", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin3,4", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin3,5", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin3,6", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin3,7", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("discard", 5236);
                if (null != var2) {
                  StyledWidgetRenderer.field_y = EncodedNameLoginCredentials.decodeCp1252Text((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin4,1", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin4,2", 5236);
                if (var2 != null) {
                  PuzzleTile.field_h[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin4,3", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin4,4", 5236);
                if (var2 != null) {
                  PuzzleTile.field_h[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin4,5", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin4,6", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin4,7", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_notloggedin", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_alternate,1", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_alternate,2", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_alternate,3", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_alternate,4", 5236);
                if (null != var2) {
                  BombTallyStep.field_g[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_alternate,5", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_alternate,6", 5236);
                if (null != var2) {
                  BombTallyStep.field_g[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("mustlogin_alternate,7", 5236);
                if (null != var2) {
                  BombTallyStep.field_g[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,0", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[0] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,1", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[1] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,2", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[2] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,3", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[3] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,4", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[4] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,5", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[5] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,6", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[6] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,7", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[7] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,8", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[8] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,9", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[9] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,10", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[10] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,11", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[11] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("subscription_cost_monthly,12", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[12] = EncodedNameLoginCredentials.decodeCp1252Text((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.readLocalizedTextResource("sentence_separator", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.decodeCp1252Text((byte) -87, var2);
                }
                AgeValidator.field_i = null;
            }
            void run() {
                var3 = CrazyCrystals.field_B;
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                  loadLoginPromptsAndSubscriptionText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2590_0 = (RuntimeException) (var2_ref);
                  stackIn_2590_1 = new StringBuilder().append("qb.D(");
                  if (param0 == null) {
                    stackIn_2591_2 = "null";
                  } else {
                    stackIn_2591_2 = "{...}";
                  }
                  throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_2590_0), ((StringBuilder) (Object) stackIn_2590_1).append(stackIn_2591_2).append(',').append(param1).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = GameAppletShell.field_e;
                  var4++;
                  GameAppletShell.field_e = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    static {
    }
}
