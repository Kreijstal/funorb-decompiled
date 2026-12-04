/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicVolumeAndLocalizedStartupState {
    int field_g;
    static String field_d;
    int field_h;
    static boolean[] field_c;
    int field_f;
    static long field_a;
    int field_e;
    static UiComponent field_b;

    public static void resetStaticState(byte param0) {
        field_d = null;
        field_c = null;
        if (param0 < 125) {
          field_a = -105L;
        }
        field_b = null;
    }

    final static void updateLobbyGameSetupPanel(boolean param0, boolean param1, int param2, boolean param3) {
        int stackIn_5_0 = 0;
        boolean stackIn_6_1 = false;
        int stackIn_16_0 = 0;
        String stackIn_30_0 = null;
        UiComponent stackIn_40_0 = null;
        String stackIn_41_1 = null;
        UiComponent stackIn_43_0 = null;
        boolean stackIn_43_1 = false;
        String[] stackIn_43_2 = null;
        String stackIn_44_3 = null;
        UiComponent stackIn_73_0 = null;
        int stackIn_73_1 = 0;
        boolean stackIn_74_2 = false;
        UiComponent stackIn_78_0 = null;
        int stackIn_78_1 = 0;
        boolean stackIn_79_2 = false;
        UiComponent stackIn_83_0 = null;
        int stackIn_83_1 = 0;
        boolean stackIn_84_2 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        UiComponent var5 = null;
        UiComponent var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        Object var9 = null;
        int var10 = 0;
        int var11_int = 0;
        Object var11 = null;
        String var11_ref = null;
        int var12 = 0;
        int var13 = 0;
        UiComponent var15 = null;
        String var16 = null;
        UiComponent var17 = null;
        Object var11Lifetime1;
        int var9_intLifetime1;
        int var10Lifetime1;
        var12 = BachelorFridge.field_y;
        try {
          if (!param0) {
            return;
          }
          stackIn_5_0 = CreatureActionPanelState.field_p;
          stackIn_6_1 = !(param0);
          TabbedWidgetContainer.layoutLobbyTabTransition(stackIn_5_0, stackIn_6_1);
          if (null != EffectBatch.field_n) {
            PlayerContextMenu.field_i.field_p = 0;
            var15 = PlayerContextMenu.field_i;
            var17 = var15;
            var17.field_sb = 0;
            PlaceCreatureEffect.field_j.field_p = 0;
            var5 = PlaceCreatureEffect.field_j;
            var5.field_sb = 0;
            VerticalScrollbar.field_yb.field_p = 0;
            var6 = VerticalScrollbar.field_yb;
            var6.field_sb = 0;
            GzipDecompressor.field_a.field_Z = RatedGameAndSuddenDeathLabels.field_d.toUpperCase();
            var7 = (2 + CreatureFoodSlotEntry.field_g.field_sb) / 2;
            VerticalScrollbar.field_yb.setBounds(40, 31407, var7 - 2, 0, CreatureFoodSlotEntry.field_g.field_p - 40);
            PlaceCreatureEffect.field_j.setBounds(40, 31407, -var7 + CreatureFoodSlotEntry.field_g.field_sb, var7, CreatureFoodSlotEntry.field_g.field_p - 40);
            if (1 == ArchiveLoadingProgress.field_c.length &&
              ArchiveLoadingProgress.field_c[0] == 2) {
              var8 = 0;
            } else {
              var8 = 0;
              var9_int = 0;
              var10 = 0;
              while (true) {
                if (var10 < ArchiveLoadingProgress.field_c.length) {
                  stackIn_16_0 = ((LevitateEvent.field_r[var10 / 8] & 1 << (7 & var10)) == 0) ? 0 : 1;
                  var11_int = stackIn_16_0;
                  if (var11_int != 0) {
                    var9_int++;
                  }
                  if (var11_int != 0 &&
                    ArchiveLoadingProgress.field_c[var10] != 2) {
                    var8 = 1;
                  } else {
                    var10++;
                    continue;
                  }
                }
                if (var9_int != 0) {
                  break;
                }
                var8 = 1;
                break;
              }
            }
            PlaceCreatureEffect.field_j.field_u = true;
            if (!ChargeAttackEvent.field_y) {
              stackIn_40_0 = PlaceCreatureEffect.field_j;
              if (var8 != 0) {
                stackIn_41_1 = ResetTileSweepTimer.field_m;
              } else {
                stackIn_41_1 = ReflectionCheckRequest.field_h;
              }
              stackIn_40_0.field_Z = ((String) (Object) stackIn_41_1).toUpperCase();
              stackIn_43_0 = (UiComponent) (field_b);
              stackIn_43_1 = true;
              stackIn_43_2 = new String[]{PlaceCreatureEffect.field_j.field_Z};
              if (var8 != 0) {
                stackIn_44_3 = AttackUpAllEvent.field_r;
              } else {
                stackIn_44_3 = RatedMatchSetupPanel.field_h;
              }
              stackIn_43_0.field_Z = FridgeRoutePlanner.substituteIndexedPlaceholders(stackIn_43_1, stackIn_43_2, stackIn_44_3);
              VerticalScrollbar.field_yb.field_Z = FullscreenNoticeType.field_a;
              ShieldSpecial.field_q = true;
              IndexedGameOptionWidget.field_wb.field_u = true;
              if (null != WeightedObjectCache.field_h) {
                FridgeFoodListTile.field_yb = false;
                ShieldSpecial.field_q = false;
                if (RestoreBaseTileFlags.field_o == null) {
                  RestoreBaseTileFlags.field_o = new byte[CreatureActionPanelState.field_q];
                  EmailUpdateMessages.field_b = new boolean[CreatureActionPanelState.field_q];
                }
                var13 = 0;
                var9_intLifetime1 = var13;
                while (var13 < CreatureActionPanelState.field_q) {
                  EmailUpdateMessages.field_b[var13] = false;
                  var13++;
                }
                BoardChangeAnimation.searchAllowedGameOptions(0, true, -81, -1, -1, EffectBatch.field_n, -1, CreatureActionPanelState.field_q);
                if (!(2 > BananarangSpecial.field_r) &&
                  InvincibleEvent.field_q[12]) {
                  ShieldSpecial.field_q = true;
                }
              }
              if (!ShieldSpecial.field_q) {
                PlaceCreatureEffect.field_j.field_u = false;
                if (PlaceCreatureEffect.field_j.field_E) {
                  var9 = null;
                  if (FridgeFoodListTile.field_yb) {
                    var9 = "<col=A00000>" + QueuedByteAndShortPacket.field_j + "</col>";
                    var11 = var9;
                    var9 = var11;
                    var11Lifetime1 = var9;
                    var9 = var11Lifetime1;
                  }
                  for (var10Lifetime1 = 0; CreatureActionPanelState.field_q > var10Lifetime1; var10Lifetime1++) {
                    if (EmailUpdateMessages.field_b[var10Lifetime1]) {
                      var11_ref = "<col=A00000>" + ClientSurfaceAndLobbyLabels.field_k[var10Lifetime1] + "</col>";
                      var9 = var11_ref;
                      var9 = var11_ref;
                      if (var9 == null) {
                        var9 = var11_ref;
                      } else {
                        var9 = (String) (var9) + ", " + var11_ref;
                      }
                    }
                  }
                  MusicPatchPcmStream.field_m = "<col=A00000>" + BoardActionSequence.field_k + "<br>" + BoardChange.field_l + (String) (var9);
                }
              }
            } else {
              IndexedGameOptionWidget.field_wb.field_u = false;
              field_b.field_Z = ShieldEvent.field_q;
              if (var8 != 0) {
                stackIn_30_0 = QuickChatPhraseArchive.field_e;
              } else {
                stackIn_30_0 = WeaveOperator.field_p;
              }
              var16 = stackIn_30_0;
              var9 = var16;
              var9 = var16;
              var9 = var16;
              var10Lifetime1 = VerticalScrollbar.field_yb.field_jb.stringWidth(var16) + VerticalScrollbar.field_yb.field_jb.charWidth('.') * 3;
              VerticalScrollbar.field_yb.field_N = 0;
              if ((MoveEventAnimation.field_v & 48) == 16) {
                var9 = var16 + ".";
              }
              VerticalScrollbar.field_yb.field_L = (VerticalScrollbar.field_yb.field_sb - var10Lifetime1) / 2;
              if ((MoveEventAnimation.field_v & 48) == 32) {
                var9 = (String) (var9) + "..";
              }
              if ((48 & MoveEventAnimation.field_v) == 48) {
                var9 = (String) (var9) + "...";
              }
              VerticalScrollbar.field_yb.field_Z = (String) (var9);
              PlaceCreatureEffect.field_j.field_Z = QuickChatAndRetryState.field_f.toUpperCase();
            }
          }
          stackIn_73_0 = DisableMoveSlotEffect.field_i;
          stackIn_73_1 = 19842;
          stackIn_74_2 = (param3) && (!param1) && (!ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_73_0).updateComponentTreeInput(stackIn_73_1, stackIn_74_2);
          stackIn_78_0 = CreatureFoodSlotEntry.field_g;
          stackIn_78_1 = 19842;
          stackIn_79_2 = (param3) && (!param1) && (!ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_78_0).updateComponentTreeInput(stackIn_78_1, stackIn_79_2);
          stackIn_83_0 = ClientCanvasLayoutState.field_b;
          stackIn_83_1 = 19842;
          stackIn_84_2 = (param3) && (!param1) && (ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_83_0).updateComponentTreeInput(stackIn_83_1, stackIn_84_2);
          BitPacketBuffer.field_n.field_a.updateSelectedTab(18632);
          if (null != EffectBatch.field_n) {
            if (IndexedGameOptionWidget.field_wb.field_R != 0) {
              HslAdjustOperator.writeNumberedGameServiceRequest(-22908, param2);
            }
            if (PlaceCreatureEffect.field_j.field_R != 0) {
              if (ChargeAttackEvent.field_y) {
                TBomberSpecial.writeNumberedGameServiceRequest(54, param2);
              } else {
                HomingMissileSpecial.writeClientSettingsPayload(param2, (byte) -124);
              }
            }
            DetonateTimedTileChange.updateLobbyGameOptionControls(false, EffectBatch.field_n, param2, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var4), "sr.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void decreaseMusicVolume(byte param0) {
        int var1 = 0;
        if (32 >= DelayedGamePacket.field_k) {
          FlyCaptureAnimation.setSharedAudioVolume(119, 0);
        } else {
          var1 = DelayedGamePacket.field_k % 32;
          if (var1 == 0) {
            var1 = 32;
          }
          FlyCaptureAnimation.setSharedAudioVolume(126, -var1 + DelayedGamePacket.field_k);
        }
        if (param0 > -9) {
          MusicVolumeAndLocalizedStartupState.resetStaticState((byte) -4);
        }
    }

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    final static void selectLocalizedStartupStatusMessages(int param0, byte param1) {
        if (param1 < 5) {
          field_c = (boolean[]) null;
        }
        PerlinNoiseOperator.field_m = UpdateConnectionMessages.field_a[param0];
        OneAnimation.field_G = StartupStatusTranslations.field_m[param0];
        TextureCubicCurve.field_q = BattleResultsMenu.field_k[param0];
    }

    final static void clearStartupTextReferences(int param0) {
        WaveformOperator.field_m = null;
        StartupTextFontState.field_b = null;
        if (param0 != 48) {
          MusicVolumeAndLocalizedStartupState.resetStaticState((byte) 41);
        }
    }

    static {
        field_d = "Dairy";
    }
}
