/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineEditorTools {
    static int field_d;
    static String field_c;
    private MineEditorAction[] field_b;
    static String field_a;

    final MineEditorAction[] getEditorInputTools(int param0) {
        if (param0 != -27555) {
          return (MineEditorAction[]) null;
        }
        return this.field_b;
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    public static void clearMineEditorSharedText(int param0) {
        if (param0 != 48) {
          MineEditorTools.clearSharedKeyboardHandler(-40);
          field_c = null;
          field_a = null;
          return;
        }
        field_c = null;
        field_a = null;
    }

    final void drawEditorTileCursor(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        if (PlaceGoldOreEditorTool.field_a == 0) {
          return;
        }
        if (0 <= RasterTargetSnapshot.field_w) {
          if (NodeHashTableIterator.field_e < 0) {
            if (param0 >= -57) {
              field_d = -48;
              return;
            }
            return;
          }
          var2 = RasterTargetSnapshot.field_w + ToggleEndGameScreenAction.field_c;
          var3 = NodeHashTableIterator.field_e + ClientException.field_d;
          var4 = var2 / 32 * 32 - ToggleEndGameScreenAction.field_c;
          var5 = -ClientException.field_d + 32 * (var3 / 32);
          SoftwareRasterizer.drawHorizontalLine(var4, var5, 8, 16711680);
          SoftwareRasterizer.drawVerticalLine(var4, var5, 8, 16711680);
          SoftwareRasterizer.drawHorizontalLine(var4, var5 + 32, 8, 16711680);
          SoftwareRasterizer.drawVerticalLine(var4, 24 + var5, 8, 16711680);
          SoftwareRasterizer.drawHorizontalLine(var4 + 24, var5, 8, 16711680);
          SoftwareRasterizer.drawVerticalLine(var4 + 32, var5, 8, 16711680);
          SoftwareRasterizer.drawHorizontalLine(var4 + 24, var5, 8, 16711680);
          SoftwareRasterizer.drawVerticalLine(var4 + 32, var5 + 24, 8, 16711680);
        }
        if (param0 < -57) {
          return;
        }
        field_d = -48;
    }

    final static void clearSharedKeyboardHandler(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 < 91) {
          MineEditorTools.clearMineEditorSharedText(-21);
        }
        if (null == MidiPcmStream.field_O) {
          return;
        }
        var1 = MidiPcmStream.field_O;
        synchronized (var1) {
          MidiPcmStream.field_O = null;
        }
    }

    final void applyEditorToolToTile(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = MinerDisturbance.field_ab;
        if (param0 == 32) {
          if (PlaceGoldOreEditorTool.field_a != 0 &&
            AgeValidator.field_j >= 2) {
            if (TintedButtonRenderer.field_w < 0) {
              return;
            }
            if (GameAppletShell.field_e < 0) {
              return;
            }
            if (ContentTransitionDialog.field_ab == 0) {
              return;
            }
            var2 = RasterTargetSnapshot.field_w + ToggleEndGameScreenAction.field_c;
            var3 = ClientException.field_d + NodeHashTableIterator.field_e;
            var4 = var2 / 32;
            var5 = var3 / 32;
            WhirlpoolHasher.field_f = true;
            MidiPcmStream.field_X = MidiPcmStream.field_X + 1;
            if (PlaceGoldOreEditorTool.field_a == 1) {
              PlaceSilverOreEditorTool.field_e[var4][var5].field_U = MusicPatchPcmStream.field_x;
            }
            if (2 == PlaceGoldOreEditorTool.field_a) {
              if (0 == SecondaryNodeDequeIterator.field_a) {
                PlaceSilverOreEditorTool.field_e[var4][var5].field_a = false;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_E = false;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_v = false;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_b = false;
              }
              if (SecondaryNodeDequeIterator.field_a == 4) {
                PlaceSilverOreEditorTool.field_e[var4][var5].field_b = true;
              }
              if (2 == SecondaryNodeDequeIterator.field_a) {
                PlaceSilverOreEditorTool.field_e[var4][var5].field_a = true;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_v = true;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_E = false;
              }
              if (SecondaryNodeDequeIterator.field_a == 3) {
                PlaceSilverOreEditorTool.field_e[var4][var5].field_a = true;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_v = false;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_E = true;
              }
              if (SecondaryNodeDequeIterator.field_a == 1) {
                PlaceSilverOreEditorTool.field_e[var4][var5].field_a = true;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_v = false;
                PlaceSilverOreEditorTool.field_e[var4][var5].field_E = false;
              }
            }
            if (3 == PlaceGoldOreEditorTool.field_a) {
              PlaceSilverOreEditorTool.field_e[var4][var5].field_a = false;
              PlaceSilverOreEditorTool.field_e[var4][var5].field_E = false;
              PlaceSilverOreEditorTool.field_e[var4][var5].field_v = false;
              PlaceSilverOreEditorTool.field_e[var4][var5].field_b = false;
              if (AccountTextSupport.field_e == 0) {
                MineTile.field_O.clearTileFluids(var5, var4, 4);
              } else {
                if (AccountTextSupport.field_e == 1) {
                  MineTile.field_O.fillTileWithGas(var5, var4, (byte) -48);
                } else {
                  if (AccountTextSupport.field_e == 2) {
                    MineTile.field_O.fillTileWithWater(var4, 4, var5);
                  } else {
                    if (AccountTextSupport.field_e != 3) {
                      if (PlaceGoldOreEditorTool.field_a != 4) {
                        return;
                      }
                      PlaceSilverOreEditorTool.field_e[var4][var5].field_a = false;
                      PlaceSilverOreEditorTool.field_e[var4][var5].field_E = false;
                      PlaceSilverOreEditorTool.field_e[var4][var5].field_v = false;
                      PlaceSilverOreEditorTool.field_e[var4][var5].field_b = false;
                      SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 100)] = new MineEntity(var4, var5, SecondaryNodeHashTable.field_g);
                      return;
                    }
                    MineTile.field_O.fillTileWithOil(var5, var4, -5);
                  }
                }
              }
            }
            if (PlaceGoldOreEditorTool.field_a == 4) {
              PlaceSilverOreEditorTool.field_e[var4][var5].field_a = false;
              PlaceSilverOreEditorTool.field_e[var4][var5].field_E = false;
              PlaceSilverOreEditorTool.field_e[var4][var5].field_v = false;
              PlaceSilverOreEditorTool.field_e[var4][var5].field_b = false;
              SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 100)] = new MineEntity(var4, var5, SecondaryNodeHashTable.field_g);
            }
            return;
          }
          return;
        }
        this.drawEditorTileCursor(94);
        if (PlaceGoldOreEditorTool.field_a == 0) {
          return;
        }
        if (AgeValidator.field_j < 2) {
          return;
        }
        if (TintedButtonRenderer.field_w < 0) {
          return;
        }
        if (GameAppletShell.field_e < 0) {
          return;
        }
        if (ContentTransitionDialog.field_ab == 0) {
          return;
        }
        var2Lifetime1 = RasterTargetSnapshot.field_w + ToggleEndGameScreenAction.field_c;
        var3Lifetime1 = ClientException.field_d + NodeHashTableIterator.field_e;
        var4Lifetime1 = var2Lifetime1 / 32;
        var5Lifetime1 = var3Lifetime1 / 32;
        WhirlpoolHasher.field_f = true;
        MidiPcmStream.field_X = MidiPcmStream.field_X + 1;
        if (PlaceGoldOreEditorTool.field_a == 1) {
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_U = MusicPatchPcmStream.field_x;
        }
        if (2 == PlaceGoldOreEditorTool.field_a) {
          if (0 == SecondaryNodeDequeIterator.field_a) {
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_a = false;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_E = false;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_v = false;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_b = false;
          }
          if (SecondaryNodeDequeIterator.field_a == 4) {
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_b = true;
          }
          if (2 == SecondaryNodeDequeIterator.field_a) {
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_a = true;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_v = true;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_E = false;
          }
          if (SecondaryNodeDequeIterator.field_a == 3) {
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_a = true;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_v = false;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_E = true;
          }
          if (SecondaryNodeDequeIterator.field_a == 1) {
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_a = true;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_v = false;
            PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_E = false;
          }
        }
        if (3 == PlaceGoldOreEditorTool.field_a) {
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_a = false;
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_E = false;
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_v = false;
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_b = false;
          if (AccountTextSupport.field_e == 0) {
            MineTile.field_O.clearTileFluids(var5Lifetime1, var4Lifetime1, 4);
          } else {
            if (AccountTextSupport.field_e == 1) {
              MineTile.field_O.fillTileWithGas(var5Lifetime1, var4Lifetime1, (byte) -48);
            } else {
              if (AccountTextSupport.field_e == 2) {
                MineTile.field_O.fillTileWithWater(var4Lifetime1, 4, var5Lifetime1);
              } else {
                if (AccountTextSupport.field_e != 3) {
                  if (PlaceGoldOreEditorTool.field_a != 4) {
                    return;
                  }
                  PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_a = false;
                  PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_E = false;
                  PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_v = false;
                  PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_b = false;
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 100)] = new MineEntity(var4Lifetime1, var5Lifetime1, SecondaryNodeHashTable.field_g);
                  return;
                }
                MineTile.field_O.fillTileWithOil(var5Lifetime1, var4Lifetime1, -5);
              }
            }
          }
        }
        if (PlaceGoldOreEditorTool.field_a == 4) {
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_a = false;
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_E = false;
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_v = false;
          PlaceSilverOreEditorTool.field_e[var4Lifetime1][var5Lifetime1].field_b = false;
          SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 100)] = new MineEntity(var4Lifetime1, var5Lifetime1, SecondaryNodeHashTable.field_g);
        }
    }

    MineEditorTools() {
        this.field_b = new MineEditorAction[23];
        this.field_b[0] = (MineEditorAction) ((Object) new PlaceBonesEditorTool());
        this.field_b[1] = (MineEditorAction) ((Object) new PlaceMythEditorTool());
        this.field_b[2] = (MineEditorAction) ((Object) new PlaceWalrusEditorTool());
        this.field_b[3] = (MineEditorAction) ((Object) new PlaceBouldersEditorTool());
        this.field_b[4] = (MineEditorAction) ((Object) new PlaceDiamondOreEditorTool());
        this.field_b[5] = (MineEditorAction) ((Object) new PlaceEffluviumOreEditorTool());
        this.field_b[6] = (MineEditorAction) ((Object) new PlaceFreeziumOreEditorTool());
        this.field_b[7] = (MineEditorAction) ((Object) new FillGasEditorTool());
        this.field_b[8] = (MineEditorAction) ((Object) new FillOilEditorTool());
        this.field_b[9] = (MineEditorAction) ((Object) new FillWaterEditorTool());
        this.field_b[10] = (MineEditorAction) ((Object) new PlaceGoldOreEditorTool());
        this.field_b[11] = (MineEditorAction) ((Object) new PlaceIronOreEditorTool());
        this.field_b[12] = (MineEditorAction) ((Object) new ClearFluidEditorTool());
        this.field_b[13] = (MineEditorAction) ((Object) new ClearRockEditorTool());
        this.field_b[14] = (MineEditorAction) ((Object) new PlaceIceEditorTool());
        this.field_b[15] = (MineEditorAction) ((Object) new PlaceSnowEditorTool());
        this.field_b[16] = (MineEditorAction) ((Object) new PlaceRockEditorTool());
        this.field_b[17] = (MineEditorAction) ((Object) new PlaceSilverOreEditorTool());
        this.field_b[18] = (MineEditorAction) ((Object) new PrintMineValueAction());
        this.field_b[19] = (MineEditorAction) ((Object) new CenterCameraOnMinerAction());
        this.field_b[20] = (MineEditorAction) ((Object) new ShowMinerAndLightAction());
        this.field_b[21] = (MineEditorAction) ((Object) new ToggleEndGameScreenAction());
        this.field_b[22] = (MineEditorAction) ((Object) new FinishEditingAction());
    }

    static {
        field_a = "Alternatively, click 'Discard Results' to delete your score, progress and Achievements.";
    }
}
