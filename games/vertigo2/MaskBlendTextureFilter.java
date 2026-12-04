/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MaskBlendTextureFilter extends TextureOperator {
    static UiPanel field_z;
    static int field_y;

    final int[][] getColorRow(int param0, int param1) {
        int[][] var3 = null;
        int[] var7 = null;
        int[] var8 = null;
        int[] var9 = null;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int[][] var20 = null;
        int[][] var21 = null;
        int[][] var31 = null;
        int[][] var50 = null;
        int[][] var51 = null;
        int[] var52 = null;
        int[] var53 = null;
        int[] var54 = null;
        int[] var55 = null;
        int[] var56 = null;
        int[] var57 = null;
        int[] var58 = null;
        int[] var56Lifetime1;
        var19 = Vertigo2.field_L ? 1 : 0;
        if (param0 != -3780) {
          field_y = 109;
        }
        var31 = this.field_v.getColorRow(param1, param0 ^ 3778);
        var21 = var31;
        var20 = var21;
        var3 = var20;
        if (this.field_v.field_c) {
          var52 = this.getInputMonochromeRow(2, -1, param1);
          var50 = this.getInputColorRow(0, 3, param1);
          var51 = this.getInputColorRow(1, 3, param1);
          var7 = var31[0];
          var8 = var31[1];
          var9 = var31[2];
          var53 = var50[0];
          var54 = var50[1];
          var55 = var50[2];
          var56 = var51[0];
          var57 = var51[1];
          var58 = var51[2];
          var16 = 0;
          while (!(var16 >= StripedProgressWidget.field_M)) {
            var17 = var52[var16];
            if (var17 == 4096) {
              var7[var16] = var53[var16];
              var8[var16] = var54[var16];
              var9[var16] = var55[var16];
            }
            if (var17 != 4096 ||
              var19 != 0) {
              var56Lifetime1 = var51[0];
              if (var17 != 0) {
                var18 = -var17 + 4096;
                var7[var16] = var56Lifetime1[var16] * var18 + var17 * var53[var16] >> 12;
                var8[var16] = var57[var16] * var18 + var17 * var54[var16] >> 12;
                var9[var16] = var58[var16] * var18 + var17 * var55[var16] >> 12;
                if (var19 != 0) {
                  var56Lifetime1 = var51[0];
                  var7[var16] = var56Lifetime1[var16];
                  var8[var16] = var57[var16];
                  var9[var16] = var58[var16];
                }
              } else {
                var56Lifetime1 = var51[0];
                var7[var16] = var56Lifetime1[var16];
                var8[var16] = var57[var16];
                var9[var16] = var58[var16];
              }
            }
            var16++;
            if (var19 == 0) {
              continue;
            }
            break;
          }
        }
        return var20;
    }

    public MaskBlendTextureFilter() {
        super(3, false);
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int[] var3 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int[] var10 = null;
        int[] var20 = null;
        int[] var21 = null;
        int[] var22 = null;
        int stackIn_14_0 = 0;
        int stackIn_14_1 = 0;
        boolean decompiledFrameCompleted0 = true;
        var9 = Vertigo2.field_L ? 1 : 0;
        var10 = this.field_x.getMonochromeRow(param0, (byte) -59);
        var3 = var10;
        if (this.field_x.field_i) {
          var21 = this.getInputMonochromeRow(0, -1, param0);
          var22 = this.getInputMonochromeRow(1, -1, param0);
          var20 = this.getInputMonochromeRow(2, -1, param0);
          var7 = 0;
          while (!(StripedProgressWidget.field_M <= var7)) {
            var8 = var20[var7];
            stackIn_14_0 = -4097;
            stackIn_14_1 = ~var8;
            if (var9 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
            if (stackIn_14_0 != stackIn_14_1) {
              if (var8 != 0) {
                var10[var7] = var21[var7] * var8 + (-var8 + 4096) * var22[var7] >> 12;
              } else {
                var10 = var3;
                var10[var7] = var22[var7];
              }
            } else {
              var10 = var3;
              var10[var7] = var21[var7];
            }
            var7++;
          }
        }
        if (decompiledFrameCompleted0) {
          stackIn_14_0 = param1;
          stackIn_14_1 = 91;
        }
        if (stackIn_14_0 < stackIn_14_1) {
          this.getMonochromeRow(-97, -12);
        }
        return var10;
    }

    final static void requestGameMenuTransition(byte param0, boolean param1, int param2, int param3) {
        int var4;
        int var4Lifetime1;
        LevelRenderer.field_n = param3;
        HighscoreSummaryRow.field_c = 0;
        RegistrationAgreementPane.field_O = param2;
        if (MusicPatch.hasSelectedMenuIndex(LevelRenderer.field_n, (byte) -94)) {
          var4 = 0;
          if (LevelRenderer.field_n == 13 ||
            LevelRenderer.field_n == 19) {
            var4 = 1;
          }
          if (LevelRenderer.field_n != 0 &&
            LevelRenderer.field_n != 21 &&
            LevelRenderer.field_n != 1 &&
            2 != LevelRenderer.field_n &&
            LevelRenderer.field_n != 22 &&
            3 != LevelRenderer.field_n &&
            LevelRenderer.field_n != 4) {
            var4 = IntrusiveDequeCursor.getMenuOptionCount((byte) 76, LevelRenderer.field_n) - 1;
          }
          if (LevelRenderer.field_n == 7) {
            var4 = 1;
          }
          StatusMessageDialogSupport.field_y[LevelRenderer.field_n].restoreMenuSelection(-121, param1, var4);
        }
        var4Lifetime1 = 72 % ((-10 - param0) / 41);
    }

    final static void updateRoomSetupPanel(boolean param0, int param1, boolean param2, int param3, boolean param4) {
        UiPanel stackIn_21_0 = null;
        boolean stackIn_22_1 = false;
        int stackIn_37_0 = 0;
        int stackIn_37_1 = 0;
        int stackIn_48_0 = 0;
        int stackIn_55_0 = 0;
        int stackIn_55_1 = 0;
        int stackIn_63_0 = 0;
        int stackIn_69_0 = 0;
        boolean stackIn_108_0 = false;
        int stackIn_126_0 = 0;
        boolean stackIn_136_0 = false;
        boolean stackIn_153_0 = false;
        int stackIn_160_0 = 0;
        UiPanel stackIn_178_0 = null;
        int stackIn_178_1 = 0;
        boolean stackIn_179_2 = false;
        UiPanel stackIn_183_0 = null;
        int stackIn_183_1 = 0;
        boolean stackIn_184_2 = false;
        UiPanel stackIn_188_0 = null;
        int stackIn_188_1 = 0;
        boolean stackIn_189_2 = false;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_107_0;
        boolean stackOut_135_0;
        boolean stackOut_152_0;
        RuntimeException var5 = null;
        UiPanel var6 = null;
        UiPanel var7 = null;
        UiPanel var8 = null;
        String var9_ref_String = null;
        int var9 = 0;
        String var10_ref_String = null;
        int var10 = 0;
        int var11_int = 0;
        Object var11 = null;
        int var12 = 0;
        int[] var13 = null;
        int var13_int = 0;
        String var13_ref = null;
        int var14_int = 0;
        String var14 = null;
        int var15 = 0;
        int var16 = 0;
        int var17_int = 0;
        IntrusiveDeque var17 = null;
        Object var18 = null;
        int var18_int = 0;
        LobbyPlayerRow var18_ref = null;
        int var19 = 0;
        int[] var20 = null;
        UiPanel var22 = null;
        int[] var23 = null;
        String var24 = null;
        String var25 = null;
        int[] var26 = null;
        UiPanel var27 = null;
        int stackIn_55_0Lifetime1;
        int stackIn_55_1Lifetime1;
        int stackIn_63_0Lifetime1;
        int var13_intLifetime1;
        int var18_intLifetime1;
        int var13_intLifetime2;
        var18 = null;
        var19 = Vertigo2.field_L ? 1 : 0;
        try {
          SpriteSheetLoader.layoutSlidingLobbyPanels(NineSliceFrame.field_b, -127);
          if (null != BezierTexturePrimitive.field_j) {
            boolean decompiledFrameRemainder3 = true;
            DisplayNameSelectionPanel.field_G.field_lb = true;
            var22 = GameMenuScreen.field_f;
            var27 = var22;
            GameMenuScreen.field_f.field_db = 0;
            var27.field_Fb = 0;
            OutgoingPlayerInputQueue.field_g.field_db = 0;
            var6 = OutgoingPlayerInputQueue.field_g;
            var6.field_Fb = 0;
            ColorImageRowCache.field_f.field_db = 0;
            var7 = ColorImageRowCache.field_f;
            var7.field_Fb = 0;
            if (!LevelCamera.isLocalPlayerLobbyHost(false)) {
              var9_ref_String = BezierTexturePrimitive.field_j.field_Nb;
              QuickChatCategoryDefinition.field_x.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{var9_ref_String}, VerticalScrollbar.field_Rb, 20).toUpperCase();
              ColorImageRowCache.field_f.setBoundsAndResetScroll(88, LobbyTabLayout.field_c.field_Fb, 40, -40 + LobbyTabLayout.field_c.field_db, 0);
              ColorImageRowCache.field_f.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{var9_ref_String}, ScrollableWidgetPane.field_Ob, 78);
              var8 = ColorImageRowCache.field_f;
              decompiledFrameRemainder3 = (var19 != 0);
            }
            if (decompiledFrameRemainder3) {
              QuickChatCategoryDefinition.field_x.field_S = IndexedSpriteState.field_a.toUpperCase();
              var9 = (2 + LobbyTabLayout.field_c.field_Fb) / 2;
              GameMenuScreen.field_f.setBoundsAndResetScroll(93, var9 - 2, 40, LobbyTabLayout.field_c.field_db - 40, 0);
              if (BezierTexturePrimitive.field_j.field_uc > BezierTexturePrimitive.field_j.field_Qb) {
                GameMenuScreen.field_f.field_S = FixedPointTrigAndRasterSupport.field_g.toUpperCase();
                GameMenuScreen.field_f.field_lb = true;
                if (var19 != 0) {
                  GameMenuScreen.field_f.field_S = ProgressDialog.field_db.toUpperCase();
                  GameMenuScreen.field_f.field_lb = false;
                }
              } else {
                GameMenuScreen.field_f.field_S = ProgressDialog.field_db.toUpperCase();
                GameMenuScreen.field_f.field_lb = false;
              }
              GameMenuScreen.field_f.field_Bb = SpriteState.field_u.field_Bb;
              if (ColorImageRowCache.field_j > 0) {
                boolean decompiledSharedTail1 = (1 != ColorImageRowCache.field_j);
                if (!decompiledSharedTail1) {
                  var10_ref_String = WidgetAppearance.field_l;
                  decompiledSharedTail1 = (var19 != 0);
                }
                if (decompiledSharedTail1) {
                  var10_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(ColorImageRowCache.field_j)}, QuickChatCategoryArchive.field_c, 111);
                }
                if (0 == (WeightedObjectCache.field_d & 16) &&
                  !BufferedRandomAccessFile.field_g) {
                  GameMenuScreen.field_f.field_Bb = SpriteState.field_u.field_Q;
                }
                GameMenuScreen.field_f.field_S = GameMenuScreen.field_f.field_S + "<br>" + var10_ref_String;
              }
              OutgoingPlayerInputQueue.field_g.setBoundsAndResetScroll(82, -var9 + LobbyTabLayout.field_c.field_Fb, 40, LobbyTabLayout.field_c.field_db - 40, var9);
              OutgoingPlayerInputQueue.field_g.field_S = AccountNameAndModeSupport.field_a.toUpperCase();
              stackIn_21_0 = OutgoingPlayerInputQueue.field_g;
              stackIn_22_1 = (param0) && (Archive.field_h == 0L);
              stackIn_21_0.field_lb = stackIn_22_1;
              var8 = OutgoingPlayerInputQueue.field_g;
              var10 = 2;
              if (FullscreenStatusDialog.field_W != null) {
                if (null == WidgetAppearance.field_c) {
                  WidgetAppearance.field_c = new byte[BrickPatternTextureFilter.field_A];
                  ColorImageRowEntry.field_t = new boolean[BrickPatternTextureFilter.field_A];
                }
                var11_int = 0;
                do {
                  if (!(BrickPatternTextureFilter.field_A > var11_int)) {
                    var10 = 0;
                    break;
                  }
                  ColorImageRowEntry.field_t[var11_int] = false;
                  var11_int++;
                } while (var19 == 0);
                scanLoop1: while (true) {
                  if (2 > var10) {
                    var11_int = 0;
                    stackIn_69_0 = 0;
                    if (var19 != 0) {
                      break scanLoop1;
                    }
                    var12 = stackIn_69_0;
                    while (true) {
                      stackIn_37_0 = FullscreenStatusDialog.field_W.length;
                      stackIn_37_1 = var12;
                      if (stackIn_37_0 > stackIn_37_1) {
                        var26 = FullscreenStatusDialog.field_W[var12];
                        var23 = var26;
                        var20 = var23;
                        var13 = var20;
                        stackIn_63_0 = 0;
                        var14_int = stackIn_63_0;
                        scanLoop2: while (true) {
                          if (var26.length > var14_int) {
                            var15 = var26[var14_int];
                            var16 = var20[var14_int + 1];
                            stackIn_55_0 = var15;
                            stackIn_55_1 = -1;
                            if (stackIn_55_0 == stackIn_55_1) {
                              if (var10 == 0) {
                                stackIn_48_0 = BezierTexturePrimitive.field_j.field_uc;
                              } else {
                                stackIn_48_0 = BezierTexturePrimitive.field_j.field_Qb;
                              }
                              var17_int = stackIn_48_0;
                              if (var16 != var17_int &&
                                var19 == 0) {
                                break scanLoop2;
                              }
                            } else {
                              if ((255 & BezierTexturePrimitive.field_j.field_fc[var15]) != var16) {
                                break scanLoop2;
                              }
                            }
                            var14_int += 2;
                            continue;
                          }
                          var11_int = 1;
                          var14_int = -1;
                          var15 = 0;
                          while (true) {
                            stackIn_55_0Lifetime1 = var15;
                            stackIn_55_1Lifetime1 = var26.length;
                            if (stackIn_55_0Lifetime1 >= stackIn_55_1Lifetime1) {
                              break;
                            }
                            var16 = var26[var15];
                            stackIn_37_0 = var16;
                            stackIn_37_1 = var14_int;
                            if (stackIn_37_0 > stackIn_37_1) {
                              var14_int = var16;
                            }
                            var15 += 2;
                          }
                          ColorImageRowEntry.field_t[var14_int] = true;
                          break;
                        }
                        var12++;
                        continue;
                      }
                      break;
                    }
                    stackIn_63_0Lifetime1 = var11_int;
                    if (stackIn_63_0Lifetime1 == 0 ||
                      var19 != 0) {
                      var10++;
                      continue;
                    }
                  }
                  stackIn_69_0 = 2;
                  break;
                }
                if (!(stackIn_69_0 > HashNoiseTextureFilter.field_z) &&
                  UiPanel.field_eb[12]) {
                  var10 = 2;
                }
              }
              boolean decompiledFrameRemainder1 = true;
              boolean decompiledFrameCompleted0 = true;
              boolean decompiledFrameRemainder2 = true;
              if ((var10 >= 2) &&
                (decompiledFrameRemainder3 = (MedalTimeAndNameStatus.field_f != null ||
                ConstantColorTextureFilter.field_D != null ||
                SectorCacheStore.field_e != null ||
                null != MouseWheelInput.field_b))) {
                var11_int = 0;
                var12 = 0;
                var13_int = 0;
                var14_int = 0;
                var15 = 0;
                var16 = 0;
                boolean decompiledNaturalLoopExit0 = false;
                while (!(decompiledNaturalLoopExit0 = (!(var16 < BrickPatternTextureFilter.field_A)))) {
                  var17_int = 255 & BezierTexturePrimitive.field_j.field_fc[var16];
                  if (var19 == 0) {
                    if (MedalTimeAndNameStatus.field_f != null &&
                      MedalTimeAndNameStatus.field_f[var16] != null &&
                      MedalTimeAndNameStatus.field_f[var16][var17_int]) {
                      var11_int = 1;
                    }
                    if (null != ConstantColorTextureFilter.field_D &&
                      ConstantColorTextureFilter.field_D[var16] != null) {
                      var18_int = ConstantColorTextureFilter.field_D[var16][var17_int];
                      if (var13_int < var18_int) {
                        var13_int = var18_int;
                      }
                      if (var18_int != 0 &&
                        !DirectByteStorage.field_g) {
                        var11_int = 1;
                      }
                    }
                    if (MouseWheelInput.field_b != null &&
                      null != MouseWheelInput.field_b[var16]) {
                      var15 = var15 | MouseWheelInput.field_b[var16][var17_int];
                    }
                    if (null != SectorCacheStore.field_e &&
                      null != SectorCacheStore.field_e[var16]) {
                      var18_intLifetime1 = SectorCacheStore.field_e[var16][var17_int];
                      if (var18_intLifetime1 != 0 &&
                        !DirectByteStorage.field_g) {
                        var11_int = 1;
                      }
                      if (var14_int < var18_intLifetime1) {
                        var14_int = var18_intLifetime1;
                      }
                    }
                    var16++;
                    continue;
                  }
                  break;
                }
                if (decompiledNaturalLoopExit0) {
                  var16 = 0;
                }
                var17 = RoomPlayerListAndSpriteSupport.field_d.field_Nb.field_M;
                var18_ref = (LobbyPlayerRow) (var17.beginBackward((byte) 100));
                scanLoop3: while (true) {
                  boolean decompiledFrameRemainder0 = true;
                  if (var18_ref != null) {
                    stackOut_107_0 = var18_ref.isUnlinkedLobbyPlayer(param3 + 15);
                    stackIn_126_0 = stackOut_107_0 ? 1 : 0;
                    stackIn_108_0 = stackOut_107_0;
                    if (var19 != 0) {
                      break scanLoop3;
                    }
                    if (!stackIn_108_0 ||
                      var19 != 0) {
                      if (var11_int != 0 &&
                        !var18_ref.field_Zb) {
                        var16 = 1;
                        decompiledFrameRemainder0 = false;
                      }
                      else {
                        if (var18_ref.field_Rb < var13_int) {
                          var16 = 1;
                          decompiledFrameRemainder0 = false;
                        }
                        else {
                          if (var18_ref.field_Mb < var14_int) {
                            var16 = 1;
                            decompiledFrameRemainder0 = false;
                          }
                          else {
                            if ((var15 & ~var18_ref.field_Kb) > 0) {
                              var16 = 1;
                              decompiledFrameRemainder0 = false;
                            }
                            else {
                              if (var12 != 0) {
                                var16 = 1;
                                decompiledFrameRemainder0 = false;
                              }
                            }
                          }
                        }
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      var18_ref = (LobbyPlayerRow) (var17.nextBackward(35));
                      continue;
                    }
                  }
                  stackIn_126_0 = HashNoiseTextureFilter.field_z;
                  break;
                }
                if (stackIn_126_0 >= 2 &&
                  UiPanel.field_eb[12]) {
                  var16 = 0;
                }
                if ((var16 == 0) &&
                  (decompiledFrameRemainder3 = (var19 != 0))) {
                  OutgoingPlayerInputQueue.field_g.field_lb = false;
                  decompiledFrameRemainder3 = !(!OutgoingPlayerInputQueue.field_g.field_G);
                  if (decompiledFrameRemainder3) {
                    var11 = null;
                    var12 = 0;
                    var13_intLifetime2 = 0;
                    decompiledFrameRemainder2 = !(var13_intLifetime2 >= BrickPatternTextureFilter.field_A);
                    if (decompiledFrameRemainder2) {
                      stackOut_135_0 = ColorImageRowEntry.field_t[var13_intLifetime2];
                      stackIn_160_0 = stackOut_135_0 ? 1 : 0;
                      stackIn_136_0 = stackOut_135_0;
                      decompiledFrameRemainder1 = false;
                    }
                  }
                }
                if ((decompiledFrameRemainder3) &&
                  (decompiledFrameRemainder2) &&
                  (decompiledFrameRemainder1)) {
                  OutgoingPlayerInputQueue.field_g.field_lb = false;
                  if (OutgoingPlayerInputQueue.field_g.field_G) {
                    if (IterableNodeHashTable.field_e.field_b.field_Kb != 0) {
                      NumericDateInputWidget.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{RotationQuaternion.field_k}, MeshRasterAndLobbyResources.field_e, param3 ^ -117);
                      if (var19 != 0) {
                        NumericDateInputWidget.field_S = BoxBlurTextureFilter.field_y;
                      }
                    } else {
                      NumericDateInputWidget.field_S = BoxBlurTextureFilter.field_y;
                    }
                  }
                  decompiledFrameRemainder3 = (var19 != 0);
                }
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1)) {
                OutgoingPlayerInputQueue.field_g.field_lb = false;
                decompiledFrameRemainder3 = !(!OutgoingPlayerInputQueue.field_g.field_G);
                if (decompiledFrameRemainder3) {
                  var11 = null;
                  var12 = 0;
                  var13_intLifetime1 = 0;
                  while (!(var13_intLifetime1 >= BrickPatternTextureFilter.field_A)) {
                    stackOut_152_0 = ColorImageRowEntry.field_t[var13_intLifetime1];
                    stackIn_160_0 = stackOut_152_0 ? 1 : 0;
                    stackIn_153_0 = stackOut_152_0;
                    if (var19 != 0) {
                      decompiledFrameCompleted0 = false;
                      break;
                    }
                    if (stackIn_153_0) {
                      var25 = "<col=A00000>" + RandomLineTextureFilter.field_C[var13_intLifetime1] + "</col>";
                      if (var11 != null) {
                        var12 = 1;
                        var11 = (String) (var11) + ", " + var25;
                      } else {
                        var11 = var25;
                      }
                    }
                    var13_intLifetime1++;
                  }
                }
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder1) &&
                (decompiledFrameCompleted0)) {
                stackIn_160_0 = -1;
              }
              if (decompiledFrameRemainder3) {
                if (stackIn_160_0 != ~var10) {
                  var13_ref = WeightedObjectCache.field_a;
                  boolean decompiledSharedTail0 = (var12 == 0);
                  if (!decompiledSharedTail0) {
                    var14 = QuickChatAndAccountResources.field_e + (String) (var11);
                    decompiledSharedTail0 = (var19 != 0);
                  }
                  if (decompiledSharedTail0) {
                    var14 = Vertigo2.substituteIndexedPlaceholders(new String[]{(String) (var11)}, SocketArchiveNetworkClient.field_q, -123);
                  }
                } else {
                  var13_ref = MovingLevelTile.field_y;
                  if (var12 == 0) {
                    var14 = Vertigo2.substituteIndexedPlaceholders(new String[]{(String) (var11)}, QueuedPlayerSlot.field_t, 14);
                    if (var19 != 0) {
                      var14 = NetworkArchiveRequest.field_H + (String) (var11);
                    }
                  } else {
                    var14 = NetworkArchiveRequest.field_H + (String) (var11);
                  }
                }
                NumericDateInputWidget.field_S = "<col=A00000>" + var13_ref + "<br>" + var14;
              }
            }
            if (Archive.field_h != 0L) {
              var9 = (int)(Archive.field_h - SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param3 + 108));
              var9 = (var9 + 999) / 1000;
              if (var9 < 1) {
                var9 = 1;
              }
              var8.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var9)}, GameOptionsAndLoadingMessages.field_a, param3 ^ 89);
            }
            CrossPatternTextureFilter.field_D.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(BezierTexturePrimitive.field_j.field_Qb), Integer.toString(BezierTexturePrimitive.field_j.field_uc)}, DiskArchiveRequest.field_I, 9);
          }
          stackIn_178_0 = AccountNameAvailabilityValidator.field_o;
          stackIn_178_1 = 0;
          stackIn_179_2 = (param4) && (!param2) && (!BufferedRandomAccessFile.field_g);
          ((UiPanel) (Object) stackIn_178_0).layoutWidgetInRaster(stackIn_178_1, stackIn_179_2);
          stackIn_183_0 = LobbyTabLayout.field_c;
          stackIn_183_1 = 0;
          stackIn_184_2 = (param4) && (!param2) && (!BufferedRandomAccessFile.field_g);
          ((UiPanel) (Object) stackIn_183_0).layoutWidgetInRaster(stackIn_183_1, stackIn_184_2);
          stackIn_188_0 = PasswordValidator.field_m;
          stackIn_188_1 = param3;
          stackIn_189_2 = (param4) && (!param2) && (BufferedRandomAccessFile.field_g);
          ((UiPanel) (Object) stackIn_188_0).layoutWidgetInRaster(stackIn_188_1, stackIn_189_2);
          IterableNodeHashTable.field_e.field_b.updateTabSelection(0);
          if (BezierTexturePrimitive.field_j != null) {
            if (DisplayNameSelectionPanel.field_G.field_tb != 0) {
              TiledSpriteTextureFilter.sendLobbyRoomCommand(BezierTexturePrimitive.field_j.getLobbyRoomId((byte) -38), param1, 18964);
            }
            if (OutgoingPlayerInputQueue.field_g.field_tb != 0) {
              AgeValidator.field_p = true;
            }
            if (GameMenuScreen.field_f.field_tb != 0) {
              BufferedRandomAccessFile.field_g = true;
            }
            if (Vertigo2.field_M.field_tb != 0) {
              BufferedRandomAccessFile.field_g = false;
            }
            LabeledWidgetContainer.updateLobbyGameOptionControls(false, param1, false, BezierTexturePrimitive.field_j);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var5), "gj.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param1 == 0) {
            stackIn_4_1 = (1 == param2.readUnsignedByte(-11));
            this.field_o = stackIn_4_1;
          }
          if (param0 != 110) {
            this.getMonochromeRow(-57, -56);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("gj.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -68) {
          MaskBlendTextureFilter.clearStaticReferences((byte) -14);
        }
        field_z = null;
    }

    static {
    }
}
