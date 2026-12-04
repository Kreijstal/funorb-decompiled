/*
 * Decompiled by CFR-JS 0.4.0.
 */
class BacteriumAnimation extends IntrusiveNode {
    FridgeCreature field_f;
    static String field_h;
    static int field_i;
    int field_g;

    public static void releaseStatics(int param0) {
        field_h = null;
        if (param0 != -15565) {
          BacteriumAnimation.releaseStatics(47);
        }
    }

    boolean advanceBacteriumAnimation(boolean param0) {
        if (!param0) {
          return true;
        }
        return false;
    }

    final static void sleepIgnoringInterrupts(int param0, long param1) {
        try {
          Throwable decompiledCaughtException = null;
          InterruptedException var3 = null;
          try {
            Thread.sleep(param1);
            if (param0 != 20182) {
              BacteriumAnimation.sleepIgnoringInterrupts(24, -57L);
            }
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (InterruptedException) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void layoutLobbyPanels(boolean param0, boolean param1) {
        int var6 = 0;
        int var11 = 0;
        int stackIn_6_0 = 0;
        boolean stackIn_9_1 = false;
        UiComponent stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        int stackIn_11_2 = 0;
        int stackIn_12_3 = 0;
        Object stackIn_33_0 = null;
        LobbyOptionWidget stackIn_33_1 = null;
        int stackIn_57_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        UiComponent var7_ref_sna = null;
        int var7 = 0;
        int var8_int = 0;
        UiComponent var8 = null;
        LobbyOptionWidget var9_ref_gna = null;
        int var9 = 0;
        LobbyOptionWidget var10 = null;
        int var10_int = 0;
        int var12 = 0;
        int var13 = 0;
        UiComponent var14 = null;
        int var15 = 0;
        var13 = BachelorFridge.field_y;
        try {
          if (!param1) {
            field_i = -56;
          }
          StopFloodEffect.field_i = SoftwareRasterizer.field_c;
          FullscreenFocusCanvas.field_b = SoftwareRasterizer.field_i;
          if (param0) {
            stackIn_6_0 = CreatureActionPanelState.field_p;
          } else {
            stackIn_6_0 = FridgeFontState.field_m;
          }
          stackIn_9_1 = !(param1);
          TabbedWidgetContainer.layoutLobbyTabTransition(stackIn_6_0, stackIn_9_1);
          BitPacketBuffer.field_n.layoutLobbyTabPanel(0, DisableMoveSlotEffect.field_i.field_p - 42, 0, DisableMoveSlotEffect.field_i.field_sb, (byte) 99);
          StampedeSpecial.field_t.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, ByteStorage.field_f.field_sb, 0, 0);
          stackIn_11_0 = FlirtEvent.field_t;
          stackIn_11_1 = 18;
          stackIn_11_2 = 31407;
          if (!IntrusiveDeque.field_c) {
            stackIn_12_3 = 0;
          } else {
            stackIn_12_3 = 4 + TextureCubicCurve.field_j + 40;
          }
          ((UiComponent) (Object) stackIn_11_0).setBounds(stackIn_11_1, stackIn_11_2, -stackIn_12_3 + ByteStorage.field_f.field_sb, 0, LeaderboardRequestAndNoticeState.field_h + 2);
          DirectionalCreatureParticleSweep.field_q.setBounds(18, 31407, 42 + TextureCubicCurve.field_j, -40 + (ByteStorage.field_f.field_sb - TextureCubicCurve.field_j - 2), LeaderboardRequestAndNoticeState.field_h + 2);
          SnowEvent.field_q.layoutVerticalScrollPane((byte) -58, -2 + (ByteStorage.field_f.field_p - (LeaderboardRequestAndNoticeState.field_h + 20)), 0, 22 + LeaderboardRequestAndNoticeState.field_h, ByteStorage.field_f.field_sb, TextureCubicCurve.field_j, 2);
          IndexedGameOptionWidget.field_wb.setBounds(40, 31407, DisableMoveSlotEffect.field_i.field_sb, 0, -40 + DisableMoveSlotEffect.field_i.field_p);
          GzipDecompressor.field_a.setBounds(30, 31407, CreatureFoodSlotEntry.field_g.field_sb, 0, 0);
          ArchiveNetworkClient.field_i.setBounds(-40 + (CreatureFoodSlotEntry.field_g.field_p - 32), 31407, CreatureFoodSlotEntry.field_g.field_sb, 0, 30);
          var2_int = 3 + CreatureActionPanelState.field_q;
          if (ArchiveLoadingProgress.field_c.length < 2) {
            var2_int--;
          }
          if (param0) {
            var2_int--;
          }
          var3 = (-10 + (ArchiveNetworkClient.field_i.field_p - 5) + (-5 - (-2 - (1 + var2_int) / 2))) / (1 + var2_int) - 2;
          if (var3 > 30) {
            var3 = 30;
          }
          var4 = -5 + ArchiveNetworkClient.field_i.field_p - 5 - (var3 + 2) * var2_int;
          if (var4 > 40) {
            var4 = 40;
          }
          CreaturePoseEffect.field_j.setBounds(var4, 31407, -5 + (ArchiveNetworkClient.field_i.field_sb - 5), 5, 5);
          var5 = var4 + 5 + 2;
          for (var6 = 0; 4 + CreatureActionPanelState.field_q > var6; var6++) {
            if ((1 != var6 ||
              !(ArchiveLoadingProgress.field_c.length < 2)) && (var6 != 3 ||
              !(BattleSpriteParticle.field_u <= 1))) {
              if (!param0 &&
                3 == var6) {
                var14 = LinkWidgetRenderer.field_b[var6];
                var7_ref_sna = var14;
                LinkWidgetRenderer.field_b[var6].field_p = 0;
                var14.field_sb = 0;
                for (var8_int = 0; PointerYAndBoardTileState.field_n[var6].length > var8_int; var8_int++) {
                  stackIn_33_0 = null;
                  stackIn_33_1 = PointerYAndBoardTileState.field_n[var6][var8_int];
                  if (stackIn_33_0 != stackIn_33_1) {
                    var9_ref_gna = PointerYAndBoardTileState.field_n[var6][var8_int];
                    PointerYAndBoardTileState.field_n[var6][var8_int].field_p = 0;
                    var9_ref_gna.field_sb = 0;
                  }
                }
              } else if (param0 &&
                var6 == 0) {
                var7_ref_sna = LinkWidgetRenderer.field_b[var6];
                LinkWidgetRenderer.field_b[var6].field_p = 0;
                var7_ref_sna.field_sb = 0;
                for (var8_int = 0; var8_int < PointerYAndBoardTileState.field_n[var6].length; var8_int++) {
                  if (null != PointerYAndBoardTileState.field_n[var6][var8_int]) {
                    var9_ref_gna = PointerYAndBoardTileState.field_n[var6][var8_int];
                    PointerYAndBoardTileState.field_n[var6][var8_int].field_p = 0;
                    var9_ref_gna.field_sb = 0;
                  }
                }
              } else {
                if (param0) {
                  if (var6 >= 4) {
                    if (null != IceTrayTopSpriteState.field_e) {
                      stackIn_57_0 = (IceTrayTopSpriteState.field_e[var6 - 4]) ? 1 : 0;
                    } else {
                      stackIn_57_0 = 0;
                    }
                  } else {
                    stackIn_57_0 = 0;
                  }
                } else {
                  stackIn_57_0 = 0;
                }
                var7 = stackIn_57_0;
                if (var7 != 0) {
                  var8 = LinkWidgetRenderer.field_b[var6];
                  LinkWidgetRenderer.field_b[var6].field_p = 0;
                  var8.field_sb = 0;
                  var15 = 0;
                  var9 = var15;
                  while (PointerYAndBoardTileState.field_n[var6].length > var15) {
                    if (null != PointerYAndBoardTileState.field_n[var6][var15]) {
                      var10 = PointerYAndBoardTileState.field_n[var6][var15];
                      PointerYAndBoardTileState.field_n[var6][var15].field_p = 0;
                      var10.field_sb = 0;
                    }
                    var15++;
                  }
                } else {
                  LinkWidgetRenderer.field_b[var6].setBounds(var3, 31407, 103, 5, var5);
                  var8_int = 110;
                  if (!param0) {
                    if (null != PointerYAndBoardTileState.field_n[var6][0]) {
                      var9_ref_gna = PointerYAndBoardTileState.field_n[var6][0];
                      PointerYAndBoardTileState.field_n[var6][0].field_p = 0;
                      var9_ref_gna.field_sb = 0;
                    }
                  } else {
                    PointerYAndBoardTileState.field_n[var6][0].layoutOptionRow(38, 2, var3, var8_int, LobbyTabPanel.field_d, (byte) -113, var5);
                    var8_int += 40;
                  }
                  var9 = CreatureFoodSlotEntry.field_g.field_sb + (-5 - var8_int + 2);
                  var10_int = -1 + PointerYAndBoardTileState.field_n[var6].length;
                  for (var11 = 0; var10_int > var11; var11++) {
                    var12 = var11 * var9 / var10_int;
                    PointerYAndBoardTileState.field_n[var6][var11 + 1].layoutOptionRow(-var12 + (var9 * (1 + var11) / var10_int - 2), 2, var3, var12 + var8_int, LobbyTabPanel.field_d, (byte) -9, var5);
                  }
                  var5 = var5 + (2 + var3);
                }
              }
            }
          }
          ClientCanvasLayoutState.field_b.setBounds(-124 + (SoftwareRasterizer.field_c - 10 - 10), 31407, 360, SoftwareRasterizer.field_i - 360 >> 1, 10);
          FridgeInterface.field_f.setBounds(24, 31407, ClientCanvasLayoutState.field_b.field_sb, 0, 0);
          ArchiveIndex.field_q.setBounds(-24 + ClientCanvasLayoutState.field_b.field_p, 31407, ClientCanvasLayoutState.field_b.field_sb, 0, 24);
          ArchiveIndex.field_q.field_eb = FridgePlayerProfile.createRoundedPanelBorderSprites(11579568, 3, ArchiveIndex.field_q.field_p, 8421504, 1, (byte) 17);
          CreatureMovementDefinition.field_o.setBounds(-26 + (-10 + ArchiveIndex.field_q.field_p), 31407, ArchiveIndex.field_q.field_sb - 10, 5, 5);
          FloatingNotice.field_h.setBounds(24, 31407, 80, (ArchiveIndex.field_q.field_sb - 80) / 2, -24 + ArchiveIndex.field_q.field_p - 5);
          RageEvent.layoutLobbyRosterScrollPane(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "pv.B(" + param0 + ',' + param1 + ')');
        }
    }

    BacteriumAnimation() {
    }

    static {
        field_i = 50;
        field_h = "Similar rating";
    }
}
