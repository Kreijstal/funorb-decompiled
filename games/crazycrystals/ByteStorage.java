/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static int field_a;
    static RgbSprite field_b;

    final static void b(int param0) {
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
          if (!uh.field_n &&
            uh.field_p == null &&
            !FullscreenStatusDialog.d(false)) {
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
            BombTallyStep.a(160, 54, 116, LoginCredentials.field_b, 480, 160, 2);
            SoftwareRasterizer.resetClip();
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder1 = true;
          if (null == DebouncedFieldValidator.field_a) {
            if (!PlayerLevelStatistics.field_a) {
              SoftwareRasterizer.setClip(480, 168, 640, 270);
              BombTallyStep.a(160, 166, 106, LoginCredentials.field_b, 480, 160, 2);
              SoftwareRasterizer.resetClip();
              var2 = 480;
              if (!uh.field_n &&
                null == uh.field_p &&
                !FullscreenStatusDialog.d(false)) {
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
              BombTallyStep.a(160, 268, -268 + var2, LoginCredentials.field_b, 480, 160, 2);
              SoftwareRasterizer.resetClip();
              var3_int = 182;
              var4_int = 0;
              while (2 > var4_int) {
                stackIn_247_0 = 0;
                stackIn_247_1 = gm.field_c[var4_int];
                if (var11 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (stackIn_247_0 < stackIn_247_1) {
                  FriendlyFirePenalty.field_l.drawRightAligned(Integer.toString(gm.field_c[var4_int]), 608, 12 + var3_int + 5, 8438015, -1);
                  SecondaryIntrusiveHashTable.field_i[var4_int][SecondaryIntrusiveDeque.field_d % SecondaryIntrusiveHashTable.field_i[var4_int].length].draw(506, -24 + var3_int);
                }
                var3_int += 48;
                var4_int++;
              }
              if (decompiledFrameCompleted0) {
                if (!uh.field_n &&
                  uh.field_p == null &&
                  null == ModalDialog.field_D &&
                  !FullscreenStatusDialog.d(false)) {
                  FriendlyFirePenalty.field_l.drawParagraph(EncodedNameLoginCredentials.field_i, 484, -FriendlyFirePenalty.field_l.field_o + 15 + 4 + var3_int, 152, 1000, 16760896, -1, 1, 0, 20);
                  if (ScoreModifierCountStep.field_o.isEmpty() &&
                    ResizableModalDialog.field_O == 0 &&
                    cn.field_d == null) {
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
              BombTallyStep.a(160, 54, var1_int - 54, LoginCredentials.field_b, 480, 160, param0 ^ 482);
              if ((ScoreModifierCountStep.field_o.isEmpty()) &&
                (ResizableModalDialog.field_O == 0) &&
                (cn.field_d == null) &&
                (!(ModalDialog.field_D instanceof LevelCompleteScene)) &&
                (!FriendlyFirePenalty.field_i)) {
                SoftwareRasterizer.setClip(484, 58, 636, var1_int - 4);
                StripedProgressWidget.d((byte) -51);
                SoftwareRasterizer.resetClip();
                if (var11 != 0) {
                  SoftwareRasterizer.setClip(480, 168, 640, var1_int);
                  BombTallyStep.a(160, 166, -166 + var1_int, LoginCredentials.field_b, 480, 160, param0 - 478);
                  SoftwareRasterizer.resetClip();
                  DebouncedFieldValidator.field_a.drawTileInspectionPanel(-51);
                }
              }
            }
          } else {
            SoftwareRasterizer.setClip(480, 168, 640, var1_int);
            BombTallyStep.a(160, 166, -166 + var1_int, LoginCredentials.field_b, 480, 160, param0 - 478);
            SoftwareRasterizer.resetClip();
            DebouncedFieldValidator.field_a.drawTileInspectionPanel(-51);
          }
          if (decompiledFrameCompleted0) {
            boolean decompiledFrameRemainder0 = true;
            if (!uh.field_n &&
              uh.field_p == null &&
              !FullscreenStatusDialog.d(false)) {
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
                MarkedValueWidgetRenderer.a(stackIn_141_0, stackIn_142_1, 160, 20, 2, 480, var2 - 16);
                stackIn_145_0 = var2;
                stackIn_145_1 = false;
                if (var3_intLifetime1 == 0) {
                  stackIn_146_2 = 16760896;
                } else {
                  stackIn_146_2 = 16777215;
                }
                TextLayout.a(stackIn_145_0, stackIn_145_1, stackIn_146_2, 488, BombRevealStep.field_l);
                var4 = uh.field_o;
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
                DefaultTextWidgetRenderer.a(stackIn_160_0, stackIn_160_1, stackIn_161_2, 632, -60);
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
                  MarkedValueWidgetRenderer.a(stackIn_183_0, stackIn_184_1, 160, 20, 2, 480, -16 + var2);
                  stackIn_187_0 = var2;
                  stackIn_187_1 = false;
                  if (var3_intLifetime1Lifetime1 != 0) {
                    stackIn_188_2 = 16777215;
                  } else {
                    stackIn_188_2 = 16760896;
                  }
                  TextLayout.a(stackIn_187_0, stackIn_187_1, stackIn_188_2, 488, SparkBurstTileOverlay.field_u);
                  stackIn_191_0 = nn.field_b;
                  stackIn_191_1 = var2;
                  if (var3_intLifetime1Lifetime1 != 0) {
                    stackIn_192_2 = 16777215;
                  } else {
                    stackIn_192_2 = 12640511;
                  }
                  DefaultTextWidgetRenderer.a(stackIn_191_0, stackIn_191_1, stackIn_192_2, 632, -102);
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
                  MarkedValueWidgetRenderer.a(stackIn_211_0, stackIn_212_1, 160, 20, 2, 480, -16 + var2);
                  stackIn_215_0 = var2;
                  stackIn_215_1 = false;
                  if (var3_intLifetime1Lifetime2 != 0) {
                    stackIn_216_2 = 16777215;
                  } else {
                    stackIn_216_2 = 16760896;
                  }
                  TextLayout.a(stackIn_215_0, stackIn_215_1, stackIn_216_2, 488, SparkBurstTileOverlay.field_u);
                  stackIn_219_0 = ResizableModalDialog.field_I;
                  stackIn_219_1 = var2;
                  if (var3_intLifetime1Lifetime2 == 0) {
                    stackIn_220_2 = 12640511;
                  } else {
                    stackIn_220_2 = 16777215;
                  }
                  DefaultTextWidgetRenderer.a(stackIn_219_0, stackIn_219_1, stackIn_220_2, 632, param0 ^ 414);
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
                  MarkedValueWidgetRenderer.a(stackIn_236_0, stackIn_237_1, 160, 20, 2, 480, var2 - 16);
                  stackIn_240_0 = var2;
                  stackIn_240_1 = false;
                  if (var3_intLifetime1Lifetime3 != 0) {
                    stackIn_241_2 = 16777215;
                  } else {
                    stackIn_241_2 = 16760896;
                  }
                  TextLayout.a(stackIn_240_0, stackIn_240_1, stackIn_241_2, 488, BoundedRandomAccessFile.field_f);
                  stackIn_244_0 = DialogMessagePane.field_J;
                  stackIn_244_1 = var2;
                  if (var3_intLifetime1Lifetime3 == 0) {
                    stackIn_245_2 = 12640511;
                  } else {
                    stackIn_245_2 = 16777215;
                  }
                  DefaultTextWidgetRenderer.a(stackIn_244_0, stackIn_244_1, stackIn_245_2, 632, 9);
                }
              }
            }
            SoftwareRasterizer.setClip(0, 0, 640, 54);
            MarkedValueWidgetRenderer.a(224, ByteArrayPoolSupport.field_d, 162, 56, 2, 480, 0);
            SoftwareRasterizer.resetClip();
            var2 = rc.field_a.size();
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
          var4Lifetime1 = ((CampaignLevel) (rc.field_a.elementAt(PlayerExplosionAnimation.field_o))).field_e;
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
                  stackOut_260_0 = q.field_a[var6Lifetime1].field_b;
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
                if (q.field_a[var7Lifetime1].field_b) {
                  boolean decompiledFrameRemainder2 = true;
                  if (null == oe.field_a[var7Lifetime1]) {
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
                    vj.field_a[3][(SecondaryIntrusiveDeque.field_d >> 2) % bp.field_c[3]].drawGrayModulated(var6Lifetime1, 48, LevelCompleteEntrancePhase.field_f[var7Lifetime1]);
                    jf.field_b[var7Lifetime1].draw(-(jf.field_b[var7Lifetime1].field_n / 2) + (24 + var6Lifetime1), 110);
                  }
                  stackIn_293_0Lifetime1 = ~q.field_a[var7Lifetime1].field_i;
                  stackIn_293_1Lifetime1 = -1;
                  if (stackIn_293_0Lifetime1 < stackIn_293_1Lifetime1) {
                    an.field_q.drawCentred(Integer.toString(q.field_a[var7Lifetime1].field_i), 23 + var6Lifetime1, 160, LevelCompleteEntrancePhase.field_f[var7Lifetime1], -1);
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
          throw dn.wrapClientException((Throwable) ((Object) var1), "qb.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        try {
          field_b = null;
          int var1_int = 107 / ((param0 + 36) / 38);
        } catch (RuntimeException runtimeException) {
          throw dn.wrapClientException((Throwable) ((Object) runtimeException), "qb.A(" + param0 + ')');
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
                var2 = WhirlpoolHasher.a("loginm3", 5236);
                if (var2 != null) {
                  MouseWheelInput.field_f = EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("loginm2", 5236);
                if (null != var2) {
                  MainMenu.field_k = EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("loginm1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("idlemessage20min", 5236);
                if (var2 != null) {
                  hd.field_a = EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("error_js5crc", 5236);
                if (null != var2) {
                  gm.field_a = EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("error_js5io", 5236);
                if (null != var2) {
                  Bomb.field_C = EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("error_js5connect_full", 5236);
                if (null != var2) {
                  ao.field_a = EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("error_js5connect", 5236);
                if (var2 != null) {
                  AgeValidator.field_j = EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("login_gameupdated", 5236);
                if (var2 != null) {
                  TeleportParticleOverlay.field_o = EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("create_unable", 5236);
                if (null != var2) {
                  bo.field_m = EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("create_ineligible", 5236);
                if (var2 != null) {
                  on.field_c = EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("usernameprompt", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("passwordprompt", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("andagainprompt", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("ticketing_read", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("ticketing_ignore", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("ticketing_oneunread", 5236);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_a = EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("ticketing_xunread", 5236);
                if (null != var2) {
                  BouncyBall.field_t = EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("ticketing_gotowebsite", 5236);
                if (null != var2) {
                  LastCrystalBonus.field_h = EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("ticketing_waitingformessages", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_on", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_off", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_lobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_public", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_ignore", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_tips", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_private", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_entered_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_joined_your_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_entered_other_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_left_lobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_lost_con", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_cannot_join_full", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_cannot_join_inprogress", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_declined_invite", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_withdrew_request", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_removed", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("mu_x_dropped_out", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("mu_entered_other_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("mu_game_is_full", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("mu_game_has_started", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("mu_you_declined_invite", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("mu_invite_withdrawn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("mu_request_declined", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("mu_request_withdrawn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("mu_all_players_have_left", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("mu_lobby_name", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("mu_lobby_rating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("mu_lobby_friend_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("mu_lobby_friend_rm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("mu_lobby_name_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("mu_lobby_name_rm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("mu_lobby_location", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gamelist_all_games", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gamelist_status", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gamelist_owner", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gamelist_players", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gamelist_avg_rating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gamelist_options", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gamelist_elapsed_time", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("mu_play_rated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("mu_create_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("mu_options", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("mu_options_whocanjoin", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("mu_options_players", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("mu_options_dontmind", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("mu_options_allow_spectate", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("mu_options_ratedgametype", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("yes", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("no", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("mu_invite_players", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("close", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("add_x_to_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("add_x_to_ignore", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("rm_x_from_friends", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("rm_x_from_ignore", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("send_pm_to_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("send_qc_to_x", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("send_pm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("invite_accept_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("invite_decline_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("join_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("join_request_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("join_withdraw_request_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gameopt_kick_x_from_this_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gameopt_withdraw_invite_to_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gameopt_accept_x_into_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gameopt_reject_x_from_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("mu_gameopt_invite_x_to_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("report_x_for_abuse", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("unable_to_send_message_password_a", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("unable_to_send_message_password_b", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_lobby_show_all", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_lobby_friends_only", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_lobby_friends", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_lobby_hide", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_game_show_all", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_game_friends_only", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_game_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_game_hide", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_pm_show_all", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_pm_friends_only", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_pm_friends", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("mu_chat_invisible_and_silent_mode", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("you_have_been_removed_from_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("your_rating_is_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("you_are_on_x_server", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("rated_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("unrated_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("rated_game_tips", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("searching_for_opponent_singular", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("searching_for_opponents_plural", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("find_opponent_singular", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("find_opponents_plural", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("rated_game_tips_setup_singular", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("rated_game_tips_setup_plural", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("waiting_to_start_hint", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("your_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("game_full", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("join_requests_one", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("join_requests_many", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("waiting_for_x_to_start_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("game_options_changed", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("players_x_of_y", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("message_lobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_lobby", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("message_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("message_team", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("kick", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("inviting_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("x_wants_to_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("accept", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("reject", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("invite", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("status_concluded", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("status_spectate", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("status_playing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("status_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("status_private", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("status_full", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("players_in_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("you_are_invited_to_xs_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("asking_to_join_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.a("who_can_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("you_can_join", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("you_can_ask_to_join", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("you_cannot_join_in_progress", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("you_can_spectate", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("you_can_not_spectate", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("spectate_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("hide_players_in_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("show_players_in_xs_game", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("connecting_to_friend_server_twoline", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("loading", 5236);
                if (null != var2) {
                  vl.field_b = EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("offline", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("multiconst_invite_only", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("multiconst_clan", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("multiconst_friends", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("multiconst_similar_rating", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.a("multiconst_open", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("no_options_available", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("reportabuse", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("presstabtochat", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("pressf10toquickchat", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("dob_chatdisabled", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("dob_enterforchat", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("tab_hidechattemporarily", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("esc_cancelprivatemessage", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("esc_cancelthisline", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("privatequickchat_from_x", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("privatequickchat_to_x", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("privatechat_blankarea_explanation", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("publicchat_unavailable_ratedgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("privatechat_friend_offline", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("privatechat_friend_notlisted", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("chatviewscrolledup", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("thisisrunescapeclan", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("thisisrunescapeclan_notowner", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("runescapeclan", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("rated_membersonly", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_membersonly", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_1moreratedgame", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_moreratedgames", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_needrating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_unratedonly", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_notunlocked", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_cannotbecombined1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_cannotbecombined2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_playernotmember", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_younotmember", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_playerneedsrating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_youneedrating", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_playerneedsratedgames", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_youneedratedgames", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_playerneeds1ratedgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_youneed1ratedgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_playerhasntunlocked", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_youhaventunlocked", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_trychanging1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_trychanging2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_needchanging1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_needchanging2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_mightchange", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_playersdontqualify", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_playersdontqualify_selectgametab", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_unselectedoptions", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_pleaseselectoption1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_pleaseselectoption2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_badnumplayers", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_inviteplayers_or_trychanging1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_inviteplayers_or_trychanging2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_novalidcombos", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("gameopt_pleasetrychanging", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("ra_title", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("ra_mutethisplayer", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("ra_suggestmute", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("ra_intro", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("ra_intro_no_name", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("ra_explanation", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("rule_pillar_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("rule_0_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("rule_0_1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("rule_0_2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("rule_0_3", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("rule_0_4", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("rule_0_5", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("rule_pillar_1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("rule_1_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("rule_1_1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("rule_1_2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("rule_1_3", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("rule_1_4", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("rule_pillar_2", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("rule_2_0", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("rule_2_1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("rule_2_2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("createafreeaccount", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("cancel", 5236);
                if (null != var2) {
                  GameAppletShell.field_k = EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("pleaselogintoplay", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("pleaselogin", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = WhirlpoolHasher.a("pleaselogin_member", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("invaliduserorpass", 5236);
                if (null != var2) {
                  DisplayMode.field_d = EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("pleasetryagain", 5236);
                if (var2 != null) {
                  SecondaryNodeDeque.field_a = EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("pleasereenterpass", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("playfreeversion", 5236);
                if (var2 != null) {
                  GameCanvas.field_b = EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("reloadgame", 5236);
                if (var2 != null) {
                  PacketBuffer.field_i = EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("toserverlist", 5236);
                if (null != var2) {
                  MenuControl.field_f = EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("tocustomersupport", 5236);
                if (var2 != null) {
                  ValidationStatusIcon.field_C = EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("changedisplayname", 5236);
                if (null != var2) {
                  nk.field_k = EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("returntohomepage", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("justplay", 5236);
                if (null != var2) {
                  MarkedValueWidgetRenderer.field_b = EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("justplay_excl", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("login", 5236);
                if (var2 != null) {
                  NameAvailabilityCheck.field_b = EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("goback", 5236);
                if (null != var2) {
                  ProfileDataRequest.field_i = EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("otheroptions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("proceed", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("connectingtoserver", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("pleasewait", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("logging_in", 5236);
                if (var2 != null) {
                  AccountNameAvailabilityValidator.field_i = EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("backtoerror", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("pleasecheckinternet", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("attemptingtoreconnect", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("connectionlost_reconnecting", 5236);
                if (null != var2) {
                  gg.field_b = EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("connectionlost_withreason", 5236);
                if (var2 != null) {
                  SpatialSoundEffect.field_a = EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("passwordverificationrequired", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("invalidpass", 5236);
                if (var2 != null) {
                  TeleportTile.field_r = EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("retry", 5236);
                if (var2 != null) {
                  BombClearingBonus.field_l = EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("back", 5236);
                if (var2 != null) {
                  cf.field_h = EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("exitfullscreenmode", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("quittowebsite", 5236);
                if (null != var2) {
                  dn.field_c = EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("connectionrestored", 5236);
                if (null != var2) {
                  kj.field_c = EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("warning_ifyouquit", 5236);
                if (var2 != null) {
                  OffsetEntityTile.field_n = EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("warning_ifyouquitorleavepage", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("resubscribe_withoutlosing_fs", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("resubscribe_withoutlosing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("customersupport_withoutlosing_fs", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("customersupport_withoutlosing", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("js5help_withoutlosing_fs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("js5help_withoutlosing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("checkinternet_withoutlosing_fs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("checkinternet_withoutlosing", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("create_intro", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("create_sameaccounttip_unnamed", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("dateofbirthprompt", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("fetchingcountrylist", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("countryprompt", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("countrylisterror", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("theonlypersonalquestions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("create_submittingdata", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("check", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("create_pleasechooseausername", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("create_usernameblurb", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("checkingavailability", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("checking", 5236);
                if (null != var2) {
                  vo.field_b = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("create_namealreadytaken", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("create_sameaccounttip_named", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("create_nosuggestions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("create_alternativelygoback", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("create_available", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("create_willnowshowtermsandconditions", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("fetchingterms", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("termserror", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("create_iagree", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("create_idisagree", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("create_pleasescrolldowntoaccept", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("create_linkaddress", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("openinpopupwindow", 5236);
                if (null != var2) {
                  hp.field_r = EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("create", 5236);
                if (var2 != null) {
                  ok.field_i = EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("create_pleasechooseapassword", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("create_passwordblurb", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("create_nevergivepassword", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("creatingyouraccount", 5236);
                if (null != var2) {
                  GuestAccountMenu.field_i = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("create_youmustaccept", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("create_passwordsdifferent", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.a("create_success", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("day", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("month", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("year", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,0", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[0] = EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,1", 5236);
                if (null != var2) {
                  Bzip2State.field_E[1] = EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,2", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[2] = EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,3", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[3] = EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,4", 5236);
                if (null != var2) {
                  Bzip2State.field_E[4] = EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,5", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[5] = EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,6", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[6] = EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,7", 5236);
                if (null != var2) {
                  Bzip2State.field_E[7] = EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,8", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[8] = EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,9", 5236);
                if (null != var2) {
                  Bzip2State.field_E[9] = EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,10", 5236);
                if (var2 != null) {
                  Bzip2State.field_E[10] = EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("monthnames,11", 5236);
                if (null != var2) {
                  Bzip2State.field_E[11] = EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("create_welcome", 5236);
                if (var2 != null) {
                  BufferedSocket.field_h = EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("create_u13_welcome", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("create_createanaccount", 5236);
                if (var2 != null) {
                  LaserTraceCursor.field_d = EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("create_username", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("create_displayname", 5236);
                if (var2 != null) {
                  TextLayout.field_c = EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("create_password", 5236);
                if (var2 != null) {
                  SpiderClearingBonus.field_h = EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("create_password_confirm", 5236);
                if (null != var2) {
                  AccountServiceResult.field_c = EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("create_email", 5236);
                if (null != var2) {
                  ArchiveLoadingProgress.field_h = EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("create_email_confirm", 5236);
                if (var2 != null) {
                  BombRevealStep.field_m = EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("create_age", 5236);
                if (null != var2) {
                  ui.field_b = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("create_u13_email", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("create_u13_email_confirm", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("create_dob", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("create_country", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("create_alternatives_header", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("create_alternatives_select", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("create_suggestions", 5236);
                if (null != var2) {
                  IntrusiveDeque.field_b = EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("create_more_suggestions", 5236);
                if (null != var2) {
                  SpiderAttackPlayerAnimation.field_p = EncodedNameLoginCredentials.a((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.a("create_select_alternative", 5236);
                if (null != var2) {
                  KeyRevealStep.field_l = EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("create_optin_news", 5236);
                if (var2 != null) {
                  Bzip2State.field_j = EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("create_agreeterms", 5236);
                if (var2 != null) {
                  SingleSequencePlayerAnimation.field_h = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("create_u13terms", 5236);
                if (null != var2) {
                  cc.field_d = EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("login_username_email", 5236);
                if (var2 != null) {
                  CachedArchiveSource.field_q = EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("login_username", 5236);
                if (null != var2) {
                  to.field_e = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("login_email", 5236);
                if (null != var2) {
                  ContactListEntry.field_bb = EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("login_username_tooltip", 5236);
                if (null != var2) {
                  IntrusiveDequeIterator.field_c = EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("login_password_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("login_login_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("login_create_tooltip", 5236);
                if (var2 != null) {
                  GameCanvas.field_c = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("login_justplay_tooltip", 5236);
                if (null != var2) {
                  CipherPacketBuffer.field_o = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("login_back_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("login_no_displayname", 5236);
                if (var2 != null) {
                  gg.field_a = EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("create_username_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("create_username_hint", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.a("create_displayname_tooltip", 5236);
                if (null != var2) {
                  BallRevealStep.field_k = EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("create_displayname_hint", 5236);
                if (var2 != null) {
                  SpiderClearingBonus.field_g = EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("create_password_tooltip", 5236);
                if (null != var2) {
                  LevelProgressUpdate.field_l = EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("create_password_hint", 5236);
                if (var2 != null) {
                  ArchiveSourceManager.field_f = EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("create_password_confirm_tooltip", 5236);
                if (var2 != null) {
                  SecondCrystalCountStep.field_j = EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("create_email_tooltip", 5236);
                if (var2 != null) {
                  FriendlyFirePenalty.field_g = EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("create_email_confirm_tooltip", 5236);
                if (var2 != null) {
                  MarkedValueWidget.field_C = EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("create_age_tooltip", 5236);
                if (null != var2) {
                  tf.field_a = EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("create_optin_news_tooltip", 5236);
                if (var2 != null) {
                  ProgressMessageDialog.field_fb = EncodedNameLoginCredentials.a((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.a("create_u13_email_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("create_u13_email_confirm_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("create_dob_tooltip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("create_country_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("create_optin_tooltip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("create_continue", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("create_username_unavailable", 5236);
                if (var2 != null) {
                  ResourceArchive.field_f = EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("create_username_available", 5236);
                if (null != var2) {
                  ao.field_c = EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_namelength", 5236);
                if (var2 != null) {
                  SingleChildWidgetContainer.field_v = EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_namechars", 5236);
                if (null != var2) {
                  vg.field_c = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_nameleadingspace", 5236);
                if (var2 != null) {
                  on.field_a = EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_doublespace", 5236);
                if (null != var2) {
                  FadeOutTallyBoardPhase.field_e = EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_passchars", 5236);
                if (var2 != null) {
                  ScoreTallyStep.field_c = EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_passrepeated", 5236);
                if (null != var2) {
                  StyledWidgetRenderer.field_q = EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_passlength", 5236);
                if (var2 != null) {
                  MarkedValueWidget.field_G = EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_passcontainsname", 5236);
                if (null != var2) {
                  tp.field_d = EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_passcontainsemail", 5236);
                if (null != var2) {
                  ConfirmedEmailAvailabilityValidator.field_k = EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_passcontainsname_partial", 5236);
                if (var2 != null) {
                  rg.field_c = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_checkname", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_invalidemail", 5236);
                if (null != var2) {
                  LoginCredentials.field_f = EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_email_unavailable", 5236);
                if (var2 != null) {
                  AsyncUrlDownload.field_l = EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_invaliddate", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_invalidage", 5236);
                if (var2 != null) {
                  TextLineMetrics.field_d = EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_yearrange", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("create_alert_mismatch", 5236);
                if (null != var2) {
                  lj.field_a = EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("create_passwordvalid", 5236);
                if (null != var2) {
                  OffsetEntityTile.field_u = EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("create_emailvalid", 5236);
                if (null != var2) {
                  FirstCrystalTallyStep.field_f = EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("create_account_success", 5236);
                if (null != var2) {
                  td.field_a = EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("invalid_name", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("cannot_add_yourself", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("unable_to_add_friend", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("unable_to_add_ignore", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("unable_to_delete_friend", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("unable_to_delete_ignore", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("friendlistfull", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("friendlistdupe", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("friendnotfound", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("ignorelistfull", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("ignorelistdupe", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("ignorenotfound", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("removeignorefirst", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("removefriendfirst", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("enterfriend_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("enterfriend_del", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("enterignore_add", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("enterignore_del", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("text_removed_from_game", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("text_lobby_pleaselogin_free", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("opengl", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("sse", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("purejava", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_graphics", 5236);
                if (var2 != null) {
                  MainMenu.field_n = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_models", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_fonts", 5236);
                if (var2 != null) {
                  NetworkArchiveRequest.field_w = EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_soundeffects", 5236);
                if (var2 != null) {
                  rk.field_e = EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_music", 5236);
                if (null != var2) {
                  jl.field_f = EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_instruments", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_levels", 5236);
                if (null != var2) {
                  vj.field_c = EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_extradata", 5236);
                if (null != var2) {
                  gf.field_d = EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_languages", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_textures", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("waitingfor_animations", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("loading_graphics", 5236);
                if (var2 != null) {
                  ProfileDataRequest.field_j = EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("loading_models", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("loading_fonts", 5236);
                if (null != var2) {
                  PasswordValidator.field_k = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("loading_soundeffects", 5236);
                if (null != var2) {
                  MenuOverlay.field_a = EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("loading_music", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("loading_instruments", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("loading_levels", 5236);
                if (var2 != null) {
                  AccountFormValue.field_e = EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("loading_extradata", 5236);
                if (var2 != null) {
                  ResultScenePhase.field_a = EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("loading_languages", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("loading_textures", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.a("loading_animations", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_graphics", 5236);
                if (null != var2) {
                  oi.field_b = EncodedNameLoginCredentials.a((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_models", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_soundeffects", 5236);
                if (null != var2) {
                  BoundedRandomAccessFile.field_l = EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_music", 5236);
                if (var2 != null) {
                  SecondaryNodeDeque.field_b = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_levels", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_languages", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_animations", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("unpacking_toolkit", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("instructions", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("tutorial", 5236);
                if (null != var2) {
                  AsyncUrlDownload.field_n = EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("playtutorial", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("sound_colon", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.field_m = EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("music_colon", 5236);
                if (null != var2) {
                  cc.field_b = EncodedNameLoginCredentials.a((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.a("fullscreen", 5236);
                if (null != var2) {
                  vl.field_e = EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("screensize", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("highscores", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("rankings", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("achievements", 5236);
                if (var2 != null) {
                  nk.field_n = EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("achievementsthisgame", 5236);
                if (null != var2) {
                  PcmOutputWorker.field_a = EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("achievementsthissession", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("watchintroduction", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("quit", 5236);
                if (var2 != null) {
                  AccountRegistrationPanel.field_C = EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("login_createaccount", 5236);
                if (var2 != null) {
                  AccountServiceResult.field_a = EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("tohighscores", 5236);
                if (var2 != null) {
                  gm.field_b = EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("returntomainmenu", 5236);
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  ag.field_a = EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("returntopausemenu", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("returntooptionsmenu_notpaused", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("mainmenu", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("pausemenu", 5236);
                if (null != var2) {
                  ResizableModalDialog.field_I = EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("optionsmenu_notpaused", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("menu", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("selectlevel", 5236);
                if (var2 != null) {
                  WeightedLruCache.field_b = EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("nextlevel", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("startgame", 5236);
                if (null != var2) {
                  TextMenuButton.field_m = EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("newgame", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("resumegame", 5236);
                if (var2 != null) {
                  ResumeLoginMenu.field_k = EncodedNameLoginCredentials.a((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.a("resumetutorial", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("skip", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("skiptutorial", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("skipending", 5236);
                if (null != var2) {
                  nn.field_b = EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("restartlevel", 5236);
                if (var2 != null) {
                  DialogMessagePane.field_J = EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("endtest", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("endgame", 5236);
                if (null != var2) {
                  TooltipRenderer.field_k = EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("endtutorial", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("ok", 5236);
                if (var2 != null) {
                  hb.field_i = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("on", 5236);
                if (var2 != null) {
                  StyledWidgetRenderer.field_t = EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("off", 5236);
                if (null != var2) {
                  LoginPanel.field_D = EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("previous", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("prev", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("next", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_colon", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("hotseatmultiplayer", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -80, var2);
                }
                var2 = WhirlpoolHasher.a("entermultiplayerlobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("singleplayergame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("returntogame", 5236);
                if (var2 != null) {
                  ArchiveLoadingProgress.field_e = EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("endgameresign", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("offerdraw", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("canceldraw", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.a("acceptdraw", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("resign", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("returntolobby", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("cont", 5236);
                if (var2 != null) {
                  FriendlyFirePenalty.field_j = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("continue_spectating", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("messages", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_fastest", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_medium", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_best", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_directx", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_opengl", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_java", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_quality_high", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_quality_low", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_mode", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_quality", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("mode", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("quality", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("keys", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("objective", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("currentobjective", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -76, var2);
                }
                var2 = WhirlpoolHasher.a("pressescforpausemenu", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.a("pressescforpausemenuortoskiptutorial", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("pressescforoptionsmenu_doesntpause", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("pressescforoptionsmenu_doesntpause_short", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("powerups", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("latestlevel_suffix", 5236);
                if (null != var2) {
                  DiskArchiveRequest.field_r = EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedlevel_name", 5236);
                if (var2 != null) {
                  AdvanceLevelAfterTallyPhase.field_h = EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedlevel_cannotplayreason", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedlevel_cannotplayreason_shorter", 5236);
                if (var2 != null) {
                  FriendlyFirePenalty.field_k = EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedworld_cannotplayreason", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("memberslevel_name", 5236);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_d = EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("memberslevel_cannotplayreason", 5236);
                if (var2 != null) {
                  an.field_u = EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("membersworld_cannotplayreason", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedlevel_createtip", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedlevel_createtip_line1", 5236);
                if (null != var2) {
                  me.field_d = EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedlevel_createtip_line2", 5236);
                if (null != var2) {
                  vo.field_a = EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("unreachedlevel_logintip", 5236);
                if (var2 != null) {
                  TextLineMetrics.field_a = EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("memberslevel_logintip", 5236);
                if (var2 != null) {
                  vl.field_c = EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("displayname_none", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("levelxofy1", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("levelxofy2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("levelxofy", 5236);
                if (var2 != null) {
                  QuickChatPhraseRepository.field_e = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("ingame_level", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("mouseoveranicon", 5236);
                if (null != var2) {
                  StickyBall.field_A = EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("notyetachieved", 5236);
                if (null != var2) {
                  CheckboxRenderer.field_l = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("achieved", 5236);
                if (null != var2) {
                  IsaacRandom.field_j = EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("orbpoints", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("orbcoins", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("orbpoints_colon", 5236);
                if (var2 != null) {
                  GzipDecompressor.field_d = EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("orbcoins_colon", 5236);
                if (var2 != null) {
                  lc.field_b = EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("achieved_colon_description", 5236);
                if (null != var2) {
                  wn.field_a = EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("secretachievement", 5236);
                if (null != var2) {
                  PlayerLevelStatistics.field_n = EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("no_highscores", 5236);
                if (var2 != null) {
                  CrazyCrystals.field_C = EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("hs_name", 5236);
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_G = EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("hs_level", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("hs_fromlevel", 5236);
                if (null != var2) {
                  GuestAccountMenu.field_m = EncodedNameLoginCredentials.a((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.a("hs_tolevel", 5236);
                if (var2 != null) {
                  tg.field_a = EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("hs_score", 5236);
                if (null != var2) {
                  AnimatedResultScene.field_d = EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("hs_end", 5236);
                if (var2 != null) {
                  WhirlpoolHasher.field_d = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("ingame_score", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("score_colon", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("mp_leavegame", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("mp_offerrematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -108, var2);
                }
                var2 = WhirlpoolHasher.a("mp_offerrematch_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("mp_acceptrematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("mp_acceptrematch_unrated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("mp_cancelrematch", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("mp_cancelrematch_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("mp_rematchnewgame", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("mp_rematchnewgame_unrated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_wantstodraw", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_offersrematch", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_offersrematch_unrated", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("mp_youofferrematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("mp_youofferrematch_unrated", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("mp_youofferdraw", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -75, var2);
                }
                var2 = WhirlpoolHasher.a("mp_youresigned", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("mp_youresigned_rematch", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_hasresignedandleft", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_hasresigned_rematch", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_hasresigned", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_hasleft", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_haswon", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("mp_youhavewon", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("mp_gamedrawn", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("mp_timeremaining", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("mp_x_turn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("mp_yourturn", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("gameover", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -109, var2);
                }
                var2 = WhirlpoolHasher.a("mp_hidechat", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("mp_showchat_nounread", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("mp_showchat_unread1", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("mp_showchat_unread2", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("click_to_quickchat", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("autorespond", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_help", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_help_title", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -85, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_help,0", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[0] = EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_help,1", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[1] = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_help,2", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[2] = EncodedNameLoginCredentials.a((byte) -99, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_help,3", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[3] = EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_help,4", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[4] = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_help,5", 5236);
                if (var2 != null) {
                  HighscoreCategoryMenu.field_e[5] = EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_keys,0", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[0] = EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_keys,1", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[1] = EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_keys,2", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[2] = EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_keys,3", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[3] = EncodedNameLoginCredentials.a((byte) -117, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_keys,4", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[4] = EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("quickchat_shortcut_keys,5", 5236);
                if (null != var2) {
                  CampaignLevel.field_c[5] = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("keychar_the_character_under_questionmark", 5236);
                if (null != var2) {
                  NetworkArchiveRequest.decodeCp1252Byte(-35, var2[0]);
                }
                var2 = WhirlpoolHasher.a("rating_noratings", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("rating_rating", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("rating_played", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -115, var2);
                }
                var2 = WhirlpoolHasher.a("rating_won", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
                }
                var2 = WhirlpoolHasher.a("rating_lost", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("rating_drawn", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -111, var2);
                }
                var2 = WhirlpoolHasher.a("benefits_fullscreen", 5236);
                if (null != var2) {
                  TextMenuButton.field_j = EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("benefits_noadverts", 5236);
                if (null != var2) {
                  SpiderCountStep.field_j = EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("benefits_price", 5236);
                if (var2 != null) {
                  Bzip2State.field_C = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("members_expansion_benefits,0", 5236);
                if (null != var2) {
                  cm.field_b[0] = EncodedNameLoginCredentials.a((byte) -71, var2);
                }
                var2 = WhirlpoolHasher.a("members_expansion_benefits,1", 5236);
                if (var2 != null) {
                  cm.field_b[1] = EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("members_expansion_benefits,2", 5236);
                if (null != var2) {
                  cm.field_b[2] = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("members_expansion_price_top", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("members_expansion_price_bottom", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_lost_seq,0", 5236);
                if (var2 != null) {
                  StripedProgressWidget.field_G[0] = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_lost_seq,1", 5236);
                if (var2 != null) {
                  StripedProgressWidget.field_G[1] = EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_lost_seq,2", 5236);
                if (null != var2) {
                  StripedProgressWidget.field_G[2] = EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_lost_seq,3", 5236);
                if (var2 != null) {
                  StripedProgressWidget.field_G[3] = EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_lost", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -110, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_restored", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_please_check", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_wait", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_retry", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_resume", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -127, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_or", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -81, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_exitfs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -120, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_exitfs_quit", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_quit", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_check_fs", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("reconnect_check_nonfs", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("fs_accept_beforeaccept", 5236);
                if (null != var2) {
                  AccountCreationResultPanel.field_rb = EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("fs_button_accept", 5236);
                if (var2 != null) {
                  BombTallyStep.field_h = EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("fs_accept_afteraccept", 5236);
                if (null != var2) {
                  PlayerSparkBurstAnimation.field_h = EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("fs_button_cancel", 5236);
                if (null != var2) {
                  IntrusiveNode.field_a = EncodedNameLoginCredentials.a((byte) -123, var2);
                }
                var2 = WhirlpoolHasher.a("fs_accept_aftercancel", 5236);
                if (var2 != null) {
                  AchievementSubmission.field_g = EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("fs_accept_countdown_sing", 5236);
                if (var2 != null) {
                  rg.field_b = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("fs_accept_countdown_pl", 5236);
                if (null != var2) {
                  ModelMesh.field_t = EncodedNameLoginCredentials.a((byte) -72, var2);
                }
                var2 = WhirlpoolHasher.a("fs_nonmember", 5236);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_a = EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("fs_button_close", 5236);
                if (var2 != null) {
                  SpiderAttackPlayerAnimation.field_o = EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("fs_button_members", 5236);
                if (var2 != null) {
                  ExplosionTileOverlay.field_m = EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("fs_unavailable", 5236);
                if (param1 >= -53) {
                  field_b = (RgbSprite) null;
                }
                if (var2 != null) {
                  WeightedCacheEntry.field_m = EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("fs_unavailable_try_signed_applet", 5236);
                if (null != var2) {
                  FullscreenStatusDialog.field_U = EncodedNameLoginCredentials.a((byte) -67, var2);
                }
                var2 = WhirlpoolHasher.a("fs_focus", 5236);
                if (null != var2) {
                  NameSuggestionsPanel.field_C = EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("fs_focus_or_resolution", 5236);
                if (null != var2) {
                  CipherPacketBuffer.field_n = EncodedNameLoginCredentials.a((byte) -79, var2);
                }
                var2 = WhirlpoolHasher.a("fs_timeout", 5236);
                if (null != var2) {
                  BallClearingBonus.field_i = EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("fs_button_tryagain", 5236);
                if (var2 != null) {
                  MostCrystalsBonus.field_h = EncodedNameLoginCredentials.a((byte) -101, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_ui_fs_countdown", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("mb_caption_title", 5236);
                if (null != var2) {
                  fp.field_d = EncodedNameLoginCredentials.a((byte) -86, var2);
                }
                var2 = WhirlpoolHasher.a("mb_including_gamename", 5236);
                if (null != var2) {
                  nk.field_l = EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("mb_full_access_1", 5236);
                if (var2 != null) {
                  SpiderAttackPlayerAnimation.field_i = EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("mb_full_access_2", 5236);
                if (var2 != null) {
                  fj.field_a = EncodedNameLoginCredentials.a((byte) -114, var2);
                }
                var2 = WhirlpoolHasher.a("mb_achievement_count_1", 5236);
                if (var2 != null) {
                  PlayerTileEntity.field_z = EncodedNameLoginCredentials.a((byte) -88, var2);
                }
                var2 = WhirlpoolHasher.a("mb_achievement_count_2", 5236);
                if (var2 != null) {
                  MirrorTile.field_s = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("mb_exclusive_1", 5236);
                if (var2 != null) {
                  NanoFrameTimer.field_f = EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("mb_exclusive_2", 5236);
                if (var2 != null) {
                  IntrusiveNode.field_c = EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("me_extra_benefits", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("hs_friend_tip", 5236);
                if (null != var2) {
                  PlayerFallIntoHoleAnimation.field_g = EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("hs_friend_tip_multi", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("hs_mode_name,0", 5236);
                if (null != var2) {
                  EditableTextField.field_Q[0] = EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("hs_mode_name,1", 5236);
                if (null != var2) {
                  EditableTextField.field_Q[1] = EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("hs_mode_name,2", 5236);
                if (null != var2) {
                  EditableTextField.field_Q[2] = EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("rating_mode_name,0", 5236);
                if (null != var2) {
                  fj.field_b[0] = EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("rating_mode_name,1", 5236);
                if (var2 != null) {
                  fj.field_b[1] = EncodedNameLoginCredentials.a((byte) -69, var2);
                }
                var2 = WhirlpoolHasher.a("rating_mode_long_name,0", 5236);
                if (null != var2) {
                  NetworkArchiveRequest.field_x[0] = EncodedNameLoginCredentials.a((byte) -96, var2);
                }
                var2 = WhirlpoolHasher.a("rating_mode_long_name,1", 5236);
                if (var2 != null) {
                  NetworkArchiveRequest.field_x[1] = EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_fixed_size", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_resizable", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -118, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_fullscreen", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_done", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -68, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_apply", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -104, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_title", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_instruction", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("graphics_config_need_memory", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -93, var2);
                }
                var2 = WhirlpoolHasher.a("pleasewait_dotdotdot", 5236);
                if (var2 != null) {
                  wp.field_a = EncodedNameLoginCredentials.a((byte) -113, var2);
                }
                var2 = WhirlpoolHasher.a("serviceunavailable", 5236);
                if (null != var2) {
                  FrameTimer.field_a = EncodedNameLoginCredentials.a((byte) -107, var2);
                }
                var2 = WhirlpoolHasher.a("createtouse", 5236);
                if (null != var2) {
                  SingleSequencePlayerAnimation.field_f = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("achievementsoffline", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -91, var2);
                }
                var2 = WhirlpoolHasher.a("warning", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -128, var2);
                }
                var2 = WhirlpoolHasher.a("DEFAULT_PLAYER_NAME", 5236);
                if (var2 != null) {
                  StandardContentDialog.field_eb = EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin1", 5236);
                if (null != var2) {
                  ArchiveIndex.field_o = EncodedNameLoginCredentials.a((byte) -94, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin2,1", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[1] = EncodedNameLoginCredentials.a((byte) -63, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin2,2", 5236);
                if (null != var2) {
                  SpiderWebTile.field_m[2] = EncodedNameLoginCredentials.a((byte) -121, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin2,3", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[3] = EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin2,4", 5236);
                if (null != var2) {
                  SpiderWebTile.field_m[4] = EncodedNameLoginCredentials.a((byte) -92, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin2,5", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[5] = EncodedNameLoginCredentials.a((byte) -112, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin2,6", 5236);
                if (null != var2) {
                  SpiderWebTile.field_m[6] = EncodedNameLoginCredentials.a((byte) -125, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin2,7", 5236);
                if (var2 != null) {
                  SpiderWebTile.field_m[7] = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin3,1", 5236);
                if (null != var2) {
                  LoginRequestType.field_a[1] = EncodedNameLoginCredentials.a((byte) -98, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin3,2", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[2] = EncodedNameLoginCredentials.a((byte) -122, var2);
                }
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                var2 = WhirlpoolHasher.a("mustlogin3,3", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[3] = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin3,4", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[4] = EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin3,5", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[5] = EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin3,6", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[6] = EncodedNameLoginCredentials.a((byte) -89, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin3,7", 5236);
                if (var2 != null) {
                  LoginRequestType.field_a[7] = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("discard", 5236);
                if (null != var2) {
                  StyledWidgetRenderer.field_y = EncodedNameLoginCredentials.a((byte) -65, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin4,1", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[1] = EncodedNameLoginCredentials.a((byte) -70, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin4,2", 5236);
                if (var2 != null) {
                  PuzzleTile.field_h[2] = EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin4,3", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[3] = EncodedNameLoginCredentials.a((byte) -124, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin4,4", 5236);
                if (var2 != null) {
                  PuzzleTile.field_h[4] = EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin4,5", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[5] = EncodedNameLoginCredentials.a((byte) -90, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin4,6", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[6] = EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin4,7", 5236);
                if (null != var2) {
                  PuzzleTile.field_h[7] = EncodedNameLoginCredentials.a((byte) -66, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_notloggedin", 5236);
                if (var2 != null) {
                  EncodedNameLoginCredentials.a((byte) -106, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_alternate,1", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[1] = EncodedNameLoginCredentials.a((byte) -84, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_alternate,2", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[2] = EncodedNameLoginCredentials.a((byte) -73, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_alternate,3", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[3] = EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_alternate,4", 5236);
                if (null != var2) {
                  BombTallyStep.field_g[4] = EncodedNameLoginCredentials.a((byte) -102, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_alternate,5", 5236);
                if (var2 != null) {
                  BombTallyStep.field_g[5] = EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_alternate,6", 5236);
                if (null != var2) {
                  BombTallyStep.field_g[6] = EncodedNameLoginCredentials.a((byte) -83, var2);
                }
                var2 = WhirlpoolHasher.a("mustlogin_alternate,7", 5236);
                if (null != var2) {
                  BombTallyStep.field_g[7] = EncodedNameLoginCredentials.a((byte) -77, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,0", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[0] = EncodedNameLoginCredentials.a((byte) -116, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,1", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[1] = EncodedNameLoginCredentials.a((byte) -103, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,2", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[2] = EncodedNameLoginCredentials.a((byte) -100, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,3", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[3] = EncodedNameLoginCredentials.a((byte) -97, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,4", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[4] = EncodedNameLoginCredentials.a((byte) -82, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,5", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[5] = EncodedNameLoginCredentials.a((byte) -119, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,6", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[6] = EncodedNameLoginCredentials.a((byte) -64, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,7", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[7] = EncodedNameLoginCredentials.a((byte) -78, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,8", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[8] = EncodedNameLoginCredentials.a((byte) -105, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,9", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[9] = EncodedNameLoginCredentials.a((byte) -95, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,10", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[10] = EncodedNameLoginCredentials.a((byte) -74, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,11", 5236);
                if (null != var2) {
                  FallingTileEntity.field_t[11] = EncodedNameLoginCredentials.a((byte) -126, var2);
                }
                var2 = WhirlpoolHasher.a("subscription_cost_monthly,12", 5236);
                if (var2 != null) {
                  FallingTileEntity.field_t[12] = EncodedNameLoginCredentials.a((byte) -122, var2);
                }
                var2 = WhirlpoolHasher.a("sentence_separator", 5236);
                if (null != var2) {
                  EncodedNameLoginCredentials.a((byte) -87, var2);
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
                  throw dn.wrapClientException((Throwable) ((Object) stackIn_2590_0), ((StringBuilder) (Object) stackIn_2590_1).append(stackIn_2591_2).append(',').append(param1).append(')').toString());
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
