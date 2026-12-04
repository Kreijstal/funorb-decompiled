/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreaturePoseEffect extends EventEffect {
    boolean field_i;
    static PlatformTaskDispatcher field_l;
    static UiComponent field_k;
    static UiComponent field_j;

    public static void clearCreaturePoseSharedAssets(int param0) {
        if (param0 != -15947) {
          CreaturePoseEffect.updateLobbyTabPanel(true, true, true, 49, (byte) 86);
        }
        field_j = null;
        field_l = null;
        field_k = null;
    }

    final void write(PacketBuffer param0, byte param1) {
        try {
          int var3_int = -92 / ((param1 - 34) / 58);
          FlirtAnimation.writePackedCreatureReference(this.target, 126, param0);
          param0.writeByte(this.field_i ? 1 : 0, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mh.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        try {
          if (param2 != 12) {
            this.field_i = true;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mh.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void updateLobbyTabPanel(boolean param0, boolean param1, boolean param2, int param3, byte param4) {
        UiComponent stackIn_20_0 = null;
        boolean stackIn_21_1 = false;
        int stackIn_36_0 = 0;
        int stackIn_36_1 = 0;
        int stackIn_48_0 = 0;
        int stackIn_55_0 = 0;
        int stackIn_55_1 = 0;
        int stackIn_64_0 = 0;
        int stackIn_70_0 = 0;
        boolean stackIn_80_0 = false;
        int stackIn_87_0 = 0;
        boolean stackIn_134_0 = false;
        int stackIn_148_0 = 0;
        UiComponent stackIn_167_0 = null;
        int stackIn_167_1 = 0;
        boolean stackIn_168_2 = false;
        UiComponent stackIn_172_0 = null;
        int stackIn_172_1 = 0;
        boolean stackIn_173_2 = false;
        UiComponent stackIn_177_0 = null;
        int stackIn_177_1 = 0;
        boolean stackIn_178_2 = false;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_79_0;
        boolean stackOut_133_0;
        UiComponent var5 = null;
        int var5_int = 0;
        RuntimeException var5_ref = null;
        UiComponent var6 = null;
        UiComponent var7 = null;
        UiComponent var8 = null;
        String var9_ref_String = null;
        int var9 = 0;
        String var10_ref_String = null;
        int var10 = 0;
        int var11 = 0;
        Object var11_ref = null;
        int var12 = 0;
        int[] var13_ref_int__ = null;
        int var13 = 0;
        String var13_ref_String = null;
        int var14 = 0;
        String var14_ref_String = null;
        int var15 = 0;
        int var16 = 0;
        int var17_int = 0;
        IntrusiveDeque var17 = null;
        Object var18 = null;
        int var18_int = 0;
        LobbyPlayerEntry var18_ref = null;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        String var22 = null;
        int[] var23 = null;
        int stackIn_55_0Lifetime1;
        int stackIn_55_1Lifetime1;
        int stackIn_64_0Lifetime1;
        int var13Lifetime1;
        int var18_intLifetime1;
        var18 = null;
        var19 = BachelorFridge.field_y;
        try {
          TabbedWidgetContainer.layoutLobbyTabTransition(FridgeFontState.field_m, false);
          if (SnowAnimation.field_w != null) {
            boolean decompiledFrameRemainder1 = true;
            IndexedGameOptionWidget.field_wb.field_u = true;
            PlayerContextMenu.field_i.field_p = 0;
            var5 = PlayerContextMenu.field_i;
            var5.field_sb = 0;
            PlaceCreatureEffect.field_j.field_p = 0;
            var6 = PlaceCreatureEffect.field_j;
            var6.field_sb = 0;
            VerticalScrollbar.field_yb.field_p = 0;
            var7 = VerticalScrollbar.field_yb;
            var7.field_sb = 0;
            if (!ZombiesEvent.isLobbyGameSetupPanelOpen(-119)) {
              var9_ref_String = SnowAnimation.field_w.field_Jb;
              GzipDecompressor.field_a.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var9_ref_String}, HomingMissileSpecial.field_r).toUpperCase();
              VerticalScrollbar.field_yb.setBounds(40, 31407, CreatureFoodSlotEntry.field_g.field_sb, 0, -40 + CreatureFoodSlotEntry.field_g.field_p);
              VerticalScrollbar.field_yb.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var9_ref_String}, LeaderboardQueryResult.field_n);
              var8 = VerticalScrollbar.field_yb;
              decompiledFrameRemainder1 = (var19 != 0);
            }
            if (decompiledFrameRemainder1) {
              GzipDecompressor.field_a.field_Z = AccountCreationResultPanel.field_lb.toUpperCase();
              var9 = (2 + CreatureFoodSlotEntry.field_g.field_sb) / 2;
              PlayerContextMenu.field_i.setBounds(40, 31407, -2 + var9, 0, CreatureFoodSlotEntry.field_g.field_p - 40);
              if (SnowAnimation.field_w.field_Pb <= SnowAnimation.field_w.field_Rb) {
                PlayerContextMenu.field_i.field_Z = GameFullNoticeState.field_i.toUpperCase();
                PlayerContextMenu.field_i.field_u = false;
                if (var19 != 0) {
                  PlayerContextMenu.field_i.field_Z = VerticalGradientOperator.field_l.toUpperCase();
                  PlayerContextMenu.field_i.field_u = true;
                }
              } else {
                PlayerContextMenu.field_i.field_Z = VerticalGradientOperator.field_l.toUpperCase();
                PlayerContextMenu.field_i.field_u = true;
              }
              PlayerContextMenu.field_i.field_eb = TextureShape.field_b.field_eb;
              if (DialogMessagePane.field_J > 0) {
                if (DialogMessagePane.field_J != 1) {
                  var10_ref_String = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(DialogMessagePane.field_J)}, CreatureProfileDialog.field_y);
                  if (var19 != 0) {
                    var10_ref_String = FridgePlayerProfile.field_m;
                  }
                } else {
                  var10_ref_String = FridgePlayerProfile.field_m;
                }
                PlayerContextMenu.field_i.field_Z = PlayerContextMenu.field_i.field_Z + "<br>" + var10_ref_String;
                if ((16 & MoveEventAnimation.field_v) == 0 &&
                  !ArchiveProceduralTextureProvider.field_e) {
                  PlayerContextMenu.field_i.field_eb = TextureShape.field_b.field_A;
                }
              }
              PlaceCreatureEffect.field_j.setBounds(40, 31407, -var9 + CreatureFoodSlotEntry.field_g.field_sb, var9, CreatureFoodSlotEntry.field_g.field_p - 40);
              PlaceCreatureEffect.field_j.field_Z = SplitEvent.field_q.toUpperCase();
              stackIn_20_0 = PlaceCreatureEffect.field_j;
              stackIn_21_1 = (param0) && (FridgeGridCell.field_a == 0L);
              stackIn_20_0.field_u = stackIn_21_1;
              var8 = PlaceCreatureEffect.field_j;
              var10 = 2;
              if (WeightedObjectCache.field_h != null) {
                if (RestoreBaseTileFlags.field_o == null) {
                  EmailUpdateMessages.field_b = new boolean[CreatureActionPanelState.field_q];
                  RestoreBaseTileFlags.field_o = new byte[CreatureActionPanelState.field_q];
                }
                var11 = 0;
                do {
                  if (!(var11 < CreatureActionPanelState.field_q)) {
                    var10 = 0;
                    break;
                  }
                  EmailUpdateMessages.field_b[var11] = false;
                  var11++;
                } while (var19 == 0);
                scanLoop1: while (true) {
                  if (var10 < 2) {
                    var11 = 0;
                    stackIn_70_0 = 0;
                    if (var19 != 0) {
                      break scanLoop1;
                    }
                    var12 = stackIn_70_0;
                    while (true) {
                      stackIn_36_0 = ~var12;
                      stackIn_36_1 = ~WeightedObjectCache.field_h.length;
                      if (stackIn_36_0 > stackIn_36_1) {
                        var23 = WeightedObjectCache.field_h[var12];
                        var21 = var23;
                        var20 = var21;
                        var13_ref_int__ = var20;
                        stackIn_64_0 = 0;
                        var14 = stackIn_64_0;
                        scanLoop2: while (true) {
                          if (var23.length > var14) {
                            var15 = var23[var14];
                            var16 = var20[1 + var14];
                            stackIn_55_0 = 0;
                            stackIn_55_1 = ~var15;
                            if (stackIn_55_0 != stackIn_55_1) {
                              if ((255 & SnowAnimation.field_w.field_Eb[var15]) != var16) {
                                break scanLoop2;
                              }
                            } else {
                              if (var10 == 0) {
                                stackIn_48_0 = SnowAnimation.field_w.field_Pb;
                              } else {
                                stackIn_48_0 = SnowAnimation.field_w.field_Rb;
                              }
                              var17_int = stackIn_48_0;
                              if (~var16 != ~var17_int &&
                                var19 == 0) {
                                break scanLoop2;
                              }
                            }
                            var14 += 2;
                            continue;
                          }
                          var11 = 1;
                          var14 = -1;
                          var15 = 0;
                          while (true) {
                            stackIn_55_0Lifetime1 = var15;
                            stackIn_55_1Lifetime1 = var23.length;
                            if (stackIn_55_0Lifetime1 >= stackIn_55_1Lifetime1) {
                              break;
                            }
                            var16 = var23[var15];
                            stackIn_36_0 = var14;
                            stackIn_36_1 = var16;
                            if (stackIn_36_0 < stackIn_36_1) {
                              var14 = var16;
                            }
                            var15 += 2;
                          }
                          EmailUpdateMessages.field_b[var14] = true;
                          break;
                        }
                        var12++;
                        continue;
                      }
                      break;
                    }
                    stackIn_64_0Lifetime1 = var11;
                    if (stackIn_64_0Lifetime1 == 0 ||
                      var19 != 0) {
                      var10++;
                      continue;
                    }
                  }
                  stackIn_70_0 = ~BananarangSpecial.field_r;
                  break;
                }
                if (stackIn_70_0 <= -3 &&
                  InvincibleEvent.field_q[12]) {
                  var10 = 2;
                }
              }
              if (var10 < 2) {
                PlaceCreatureEffect.field_j.field_u = false;
                decompiledFrameRemainder1 = !(!PlaceCreatureEffect.field_j.field_E);
                if (decompiledFrameRemainder1) {
                  var11_ref = null;
                  var12 = 0;
                  var13 = 0;
                  while (true) {
                    if (CreatureActionPanelState.field_q > var13) {
                      stackOut_79_0 = EmailUpdateMessages.field_b[var13];
                      stackIn_87_0 = stackOut_79_0 ? 1 : 0;
                      stackIn_80_0 = stackOut_79_0;
                      if (var19 == 0) {
                        if (stackIn_80_0) {
                          var22 = "<col=A00000>" + ClientSurfaceAndLobbyLabels.field_k[var13] + "</col>";
                          if (var11_ref == null) {
                            var11_ref = var22;
                          } else {
                            var11_ref = (String) (var11_ref) + ", " + var22;
                            var12 = 1;
                          }
                        }
                        var13++;
                        continue;
                      }
                    } else {
                      stackIn_87_0 = 0;
                    }
                    break;
                  }
                  if (stackIn_87_0 != var10) {
                    var13_ref_String = CreatureRef.field_h;
                    boolean decompiledSharedTail2 = (var12 == 0);
                    if (!decompiledSharedTail2) {
                      var14_ref_String = LobbyRatingAndInvitePrompts.field_b + (String) (var11_ref);
                      decompiledSharedTail2 = (var19 != 0);
                    }
                    if (decompiledSharedTail2) {
                      var14_ref_String = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{(String) (var11_ref)}, LobbyInvitationMessages.field_b);
                    }
                  } else {
                    var13_ref_String = LinkTextWidget.field_H;
                    boolean decompiledSharedTail1 = (var12 == 0);
                    if (!decompiledSharedTail1) {
                      var14_ref_String = TileOperator.field_k + (String) (var11_ref);
                      decompiledSharedTail1 = (var19 != 0);
                    }
                    if (decompiledSharedTail1) {
                      var14_ref_String = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{(String) (var11_ref)}, EdgeDetectOperator.field_p);
                    }
                  }
                  MusicPatchPcmStream.field_m = "<col=A00000>" + var13_ref_String + "<br>" + var14_ref_String;
                }
              }
              if ((decompiledFrameRemainder1) && (!(var10 < 2) || var19 != 0) && (DelegatingCanvas.field_b != null ||
                null != DropTargetWidgetContainer.field_F ||
                null != ProceduralTextureMetadata.field_c ||
                null != FridgeGridCell.field_c)) {
                var11 = 0;
                var12 = 0;
                var13Lifetime1 = 0;
                var14 = 0;
                var15 = 0;
                var16 = 0;
                boolean decompiledNaturalLoopExit0 = false;
                while (!(decompiledNaturalLoopExit0 = (!(CreatureActionPanelState.field_q > var16)))) {
                  var17_int = SnowAnimation.field_w.field_Eb[var16] & 255;
                  if (var19 == 0) {
                    if (DelegatingCanvas.field_b != null &&
                      DelegatingCanvas.field_b[var16] != null &&
                      DelegatingCanvas.field_b[var16][var17_int]) {
                      var11 = 1;
                    }
                    if (null != DropTargetWidgetContainer.field_F &&
                      null != DropTargetWidgetContainer.field_F[var16]) {
                      var18_int = DropTargetWidgetContainer.field_F[var16][var17_int];
                      if (var18_int != 0 &&
                        !MembershipAccentColorState.field_l) {
                        var11 = 1;
                      }
                      if (var18_int > var13Lifetime1) {
                        var13Lifetime1 = var18_int;
                      }
                    }
                    if (null != FridgeGridCell.field_c &&
                      FridgeGridCell.field_c[var16] != null) {
                      var15 = var15 | FridgeGridCell.field_c[var16][var17_int];
                    }
                    if (null != ProceduralTextureMetadata.field_c &&
                      null != ProceduralTextureMetadata.field_c[var16]) {
                      var18_intLifetime1 = ProceduralTextureMetadata.field_c[var16][var17_int];
                      if (0 != var18_intLifetime1 &&
                        !MembershipAccentColorState.field_l) {
                        var11 = 1;
                      }
                      if (var18_intLifetime1 > var14) {
                        var14 = var18_intLifetime1;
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
                var17 = SnowEvent.field_q.field_vb.children;
                var18_ref = (LobbyPlayerEntry) (var17.beginForward((byte) 90));
                scanLoop3: while (true) {
                  boolean decompiledFrameRemainder0 = true;
                  if (var18_ref != null) {
                    stackOut_133_0 = var18_ref.isDetachedFromSecondaryList((byte) 21);
                    stackIn_148_0 = stackOut_133_0 ? 1 : 0;
                    stackIn_134_0 = stackOut_133_0;
                    if (var19 != 0) {
                      break scanLoop3;
                    }
                    if (!stackIn_134_0) {
                      if (var11 != 0 &&
                        !var18_ref.field_zb) {
                        var16 = 1;
                        decompiledFrameRemainder0 = false;
                      }
                      else {
                        if (var13Lifetime1 > var18_ref.field_Jb) {
                          var16 = 1;
                          decompiledFrameRemainder0 = false;
                        }
                        else {
                          if (var18_ref.field_Gb < var14) {
                            var16 = 1;
                            decompiledFrameRemainder0 = false;
                          }
                          else {
                            if ((var15 & ~var18_ref.field_xb) > 0) {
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
                      var18_ref = (LobbyPlayerEntry) (var17.nextForward(0));
                      continue;
                    }
                  }
                  stackIn_148_0 = -3;
                  break;
                }
                if (stackIn_148_0 >= ~BananarangSpecial.field_r &&
                  InvincibleEvent.field_q[12]) {
                  var16 = 0;
                }
                if (var16 != 0) {
                  PlaceCreatureEffect.field_j.field_u = false;
                  if (PlaceCreatureEffect.field_j.field_E) {
                    boolean decompiledSharedTail0 = (0 != BitPacketBuffer.field_n.field_a.field_yb);
                    if (!decompiledSharedTail0) {
                      MusicPatchPcmStream.field_m = BattleSpriteParticle.field_t;
                      decompiledSharedTail0 = (var19 != 0);
                    }
                    if (decompiledSharedTail0) {
                      MusicPatchPcmStream.field_m = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{WidgetWrapper.field_B}, AccountNameValidation.field_c);
                    }
                  }
                }
              }
            }
            if (FridgeGridCell.field_a != 0L) {
              var9 = (int)(-MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) + FridgeGridCell.field_a);
              var9 = (var9 + 999) / 1000;
              if (var9 < 1) {
                var9 = 1;
              }
              var8.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(var9)}, CreaturePoseAnimation.field_p);
            }
            StampedeSpecial.field_t.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(SnowAnimation.field_w.field_Rb), Integer.toString(SnowAnimation.field_w.field_Pb)}, CreaturePartTransform.field_b);
          }
          stackIn_167_0 = DisableMoveSlotEffect.field_i;
          stackIn_167_1 = 19842;
          stackIn_168_2 = (param2) && (!param1) && (!ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_167_0).updateComponentTreeInput(stackIn_167_1, stackIn_168_2);
          stackIn_172_0 = CreatureFoodSlotEntry.field_g;
          stackIn_172_1 = 19842;
          stackIn_173_2 = (param2) && (!param1) && (!ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_172_0).updateComponentTreeInput(stackIn_172_1, stackIn_173_2);
          stackIn_177_0 = ClientCanvasLayoutState.field_b;
          stackIn_177_1 = 19842;
          stackIn_178_2 = (param2) && (!param1) && (ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_177_0).updateComponentTreeInput(stackIn_177_1, stackIn_178_2);
          BitPacketBuffer.field_n.field_a.updateSelectedTab(18632);
          if (null != SnowAnimation.field_w) {
            if (0 != IndexedGameOptionWidget.field_wb.field_R) {
              ChargeAttackAnimation.writeLeaveLobbyGameRequest(param3, SnowAnimation.field_w.getLobbyGameId((byte) -62), 1);
            }
            if (PlayerContextMenu.field_i.field_R != 0) {
              ArchiveProceduralTextureProvider.field_e = true;
            }
            if (PlaceCreatureEffect.field_j.field_R != 0) {
              TextFieldValidator.field_f = true;
            }
            if (0 != FloatingNotice.field_h.field_R) {
              ArchiveProceduralTextureProvider.field_e = false;
            }
            DetonateTimedTileChange.updateLobbyGameOptionControls(false, SnowAnimation.field_w, param3, false);
          }
          var5_int = -73 / ((param4 - 27) / 42);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var5_ref), "mh.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    CreaturePoseEffect(CreatureRef param0, boolean param1) {
        try {
          this.target = param0;
          this.field_i = param1 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
    }
}
