/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class BattleScreen extends BattleScreenBase {
    int field_L;
    int field_db;
    BattleSessionController field_e;
    BoardView field_s;
    CreatureOrder field_Z;
    private int[] field_v;
    private boolean field_eb;
    int field_u;
    private MoveInfoPanel field_W;
    int[] field_T;
    IntrusiveDeque field_fb;
    private int field_B;
    IntrusiveDeque field_j;
    private int field_t;
    static Sprite field_F;
    int field_U;
    private boolean field_d;
    private UiComponent field_bb;
    private IntrusiveDeque field_X;
    int field_p;
    CreatureActor field_P;
    CreatureOrder[] field_Y;
    private boolean field_Q;
    private int field_f;
    private CreatureDetailsPanel field_A;
    boolean field_l;
    CreatureActor[][] field_o;
    private int field_H;
    boolean field_m;
    private int field_I;
    boolean field_w;
    int field_g;
    int field_k;
    private int field_R;
    private UiComponent field_C;
    private Sprite field_x;
    private int field_q;
    CreatureActor[] field_G;
    boolean field_J;
    boolean field_r;
    int field_M;
    TileEffect[][] field_D;
    private UiComponent field_z;
    int field_n;
    BattleState field_h;
    boolean field_ab;
    private int field_K;
    int field_V;
    boolean field_cb;
    private int field_N;
    private UiComponent field_O;
    private IntrusiveDeque field_S;
    private int field_i;
    private CreatureSelectPanel field_y;
    private int field_E;

    final void showCreatureDetails(CreatureActor param0, byte param1) {
        if (param0 == null) {
          return;
        }
        try {
          if (param1 != -52) {
            CreatureActor var4 = (CreatureActor) null;
            this.applyCreatureStatusWithNotice(-9, (CreatureActor) null, -49);
          }
          this.closeCreatureDetails(param1 + 8007);
          if (this.field_A == null) {
            this.field_A = new CreatureDetailsPanel(this, this.field_z, param0);
          }
          this.field_A.setCreature(0, param0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.AA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void updateTileEffects(int param0) {
        int var2 = 0;
        int var3 = 0;
        TileEffect var4;
        int var5;
        var5 = BachelorFridge.field_y;
        for (var2 = 0; this.field_h.width > var2; var2++) {
          for (var3 = 0; var3 < this.field_h.height; var3++) {
            var4 = this.field_D[var2][var3];
            if (var4 != null &&
              var4.advanceTileEffect(74)) {
              this.field_D[var2][var3] = var4.field_b;
            }
          }
        }
        if (param0 != 32307) {
          this.field_K = -53;
        }
    }

    final void clearCreatureSelection(int param0) {
        RasterBuffer.playBattleSound(param0, 7758);
        this.field_l = false;
        FoodListSelectionState.field_c = 1;
        this.field_J = false;
        this.field_ab = false;
        this.field_P = null;
        this.field_w = false;
        this.field_Z = null;
    }

    final int getTerrainAt(int param0, int param1, int param2) {
        if (param0 != -18254) {
          this.beginAttackOrder(-102, 39);
        }
        return this.field_h.tiles[param2][param1].terrain;
    }

    private final void updateBattleAnimations(int param0) {
        int var6 = 0;
        int var9 = 0;
        AnimationNode var3;
        FloatingNotice var4;
        CreatureActor[][] var5;
        CreatureActor[] var7;
        CreatureActor[] var8;
        CreatureActor var10;
        int var11;
        int var12;
        CreatureOverlayEffect var13;
        var12 = BachelorFridge.field_y;
        this.updateTileEffects(32307);
        var13 = (CreatureOverlayEffect) (this.field_fb.beginForward((byte) 90));
        while (var13 != null) {
          if (!var13.advanceCreatureOverlay(-59)) {
            var13.unlink(false);
          }
          var13 = (CreatureOverlayEffect) (this.field_fb.nextForward(0));
        }
        var3 = (AnimationNode) (this.field_j.beginForward((byte) 90));
        if (var3 != null &&
          var3.update(21807)) {
          var3.unlink(false);
        }
        var4 = (FloatingNotice) (this.field_S.beginForward((byte) 90));
        while (var4 != null) {
          if (var4.advanceAndCheckFinished(false)) {
            var4.unlink(false);
          }
          var4 = (FloatingNotice) (this.field_S.nextForward(0));
        }
        if (null == this.field_o) {
          return;
        }
        var5 = this.field_o;
        if (param0 != 17) {
          return;
        }
        for (var6 = 0; var5.length > var6; var6++) {
          var7 = var5[var6];
          if (var7 != null) {
            var8 = var7;
            for (var9 = 0; var9 < var8.length; var9++) {
              var10 = var8[var9];
              if (var10 != null) {
                var10.advanceCreatureVisualState(104);
                var11 = 1;
                if (39 == var10.field_s.statusId) {
                  var11 = 0;
                }
                if (17 == var10.field_s.statusId) {
                  var11 = 2;
                }
                if (28 == var10.field_s.statusId) {
                  var11 = 3;
                }
                while (true) {
                  var11--;
                  if (0 > var11) {
                    break;
                  }
                  var10.field_f.advanceAnimation(11);
                  if (!var10.field_f.field_u.field_e) {
                    continue;
                  }
                  var10.restoreCreatureRestingPose(false);
                }
              }
            }
          }
        }
        return;
    }

    private final void selectCreature(boolean param0, CreatureActor param1) {
        IntPoint var5 = null;
        try {
          this.clearCreatureSelection(10);
          if (param0) {
            BattleState var4 = (BattleState) null;
            this.initializeBattleScreen((CreatureProfile[]) null, (BattleState) null, -93, 119);
          }
          this.field_P = param1;
          if (this.field_P != null) {
            RasterBuffer.playBattleSound(33, 7758);
            this.field_q = param1.field_s.tileX;
            this.field_E = param1.field_s.tileY;
            this.field_s.centerBoardOnTile((byte) -57, param1.field_s.tileY, param1.field_s.tileX);
            var5 = this.field_s.getTileScreenPosition(param1.field_s.tileY, (byte) -91, param1.field_s.tileX);
            this.field_W.positionAndRebuildMovePanel(-80 + var5.field_a, -40 + var5.field_c, -40);
            this.field_J = true;
            this.field_f = 5;
            Crc32Table.handleCurrentTutorialEvent(20, (byte) -63);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void moveCreatureInDirection(int param0, CreatureActor param1, int param2, int param3, CreatureActor param4) {
        int var8 = 0;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var9 = 0;
        LobbyPlayerEntry var10 = null;
        var9 = BachelorFridge.field_y;
        try {
          var6_int = param4.field_s.tileX;
          var7 = param4.field_s.tileY;
          if (param4.field_s.statusId == 43) {
            for (var8 = 0; param2 > var8; var8++) {
              if (2 != param3) {
                if (param3 != 4) {
                  if (1 != param3) {
                    if (3 == param3) {
                      this.field_h.setTerrain((byte) -72, 29, param4.field_s.tileX, param4.field_s.tileY + var8);
                    }
                  } else {
                    this.field_h.setTerrain((byte) -122, 29, param4.field_s.tileX, param4.field_s.tileY - var8);
                  }
                } else {
                  this.field_h.setTerrain((byte) 66, 29, param4.field_s.tileX + var8, param4.field_s.tileY);
                }
              } else {
                this.field_h.setTerrain((byte) -76, 29, param4.field_s.tileX - var8, param4.field_s.tileY);
              }
            }
          }
          if (2 == param3) {
            var6_int = var6_int - param2;
          } else {
            if (param3 == 4) {
              var6_int = var6_int + param2;
            } else {
              if (param3 == 1) {
                var7 = var7 - param2;
              } else {
                if (param3 == 3) {
                  var7 = var7 + param2;
                }
              }
            }
          }
          if (param0 != 132) {
            var10 = (LobbyPlayerEntry) null;
            BattleScreen.insertSortedSocialEntry((byte) 117, (LobbyPlayerEntry) null);
          }
          if (param4.field_s.statusId == 40) {
            param4.field_s.statusId = 0;
          }
          this.relocateCreature(param4, var7, param1, var6_int, (byte) -97);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_31_0 = var6;
          stackIn_31_1 = new StringBuilder().append("gj.PB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    private final void queueSpriteNotice(int param0, Sprite param1) {
        try {
          if (param0 != 3) {
            this.field_K = 121;
          }
          this.field_S.addLast(new FloatingNotice(param1, 20, 30, 50), true);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.DB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final CreatureActor getCreatureActor(BattleCreature param0, int param1) {
        CreatureActor var3 = null;
        RuntimeException var3_ref = null;
        CreatureActor stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            return null;
          }
          var3 = this.field_o[param0.ownerIndex][param0.rosterSlot];
          if (param1 != -23990) {
            this.field_m = true;
          }
          stackIn_6_0 = var3;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("gj.LB(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawBattleScreen(int param0, boolean param1) {
        int var5 = 0;
        Object stackIn_17_0 = null;
        CreatureActor stackIn_17_1 = null;
        BinaryBitmapFont stackIn_65_0;
        String stackIn_65_1;
        int stackIn_65_2;
        int stackIn_65_3;
        int stackIn_66_4;
        int var3;
        int var4;
        int var6;
        BattleCreature var7;
        FloatingNotice var8;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        var6 = BachelorFridge.field_y;
        SoftwareRasterizer.clear();
        SoftwareRasterizer.setClip(0, 0, 640, SoundCache.field_a.field_rb);
        if (param0 < 29) {
          var7 = (BattleCreature) null;
          this.isLocalPlayerCreature((BattleCreature) null, -122);
        }
        if (0 == this.field_h.field_A &&
          0 == this.field_K) {
          if (this.field_n >= 0) {
            this.field_y.drawCreatureSelectionPanel(65793);
          } else {
            NoEffectSpecialEvent.field_r.draw(120, 100);
            TileCaptureFlash.field_g.drawParagraph(BagAndTileDropSprites.field_b, 230, 160, 200, 200, 16777215, -1, 1, 0, 14);
          }
          if (null != this.field_A) {
            this.field_A.draw(false);
          }
        } else {
          if (null != this.field_s) {
            this.field_s.drawBoard(-32095);
          }
          this.drawBattleStatusHud((byte) -86);
          if (this.field_M != 0) {
            TileTargetIndicator.field_g.draw(-TileTargetIndicator.field_g.field_q + 640, 0);
            if (this.field_n >= 0 &&
              !this.field_cb) {
              var3 = (int)(Math.sin((double)ActiveBattleScreenState.field_c.field_L / 10.0 * 0.5) * 5.0);
              var4 = 1;
              for (var5 = 0; var5 < this.field_G.length; var5++) {
                stackIn_17_0 = null;
                stackIn_17_1 = this.field_G[var5];
                if (stackIn_17_0 != stackIn_17_1 &&
                  !this.field_G[var5].field_l) {
                  var4 = 0;
                }
              }
              if (var4 != 0) {
                this.field_x.drawScaledAdditive(-8 + (this.field_C.field_kb - (var3 >> 1)), -(var3 >> 1) + this.field_C.field_rb - 7, var3 + 16 + this.field_C.field_sb, this.field_C.field_p + (16 + var3), 256);
              }
              SauceOfFlameEvent.field_t.draw(574, 64);
              if (this.field_C.field_T) {
                ShieldSpecial.field_s.draw(574, 64);
              }
              AnimatedSpriteParticle.field_t.drawParagraph(NetworkGameClient.field_q, 580, 41, 40, 30, 0, -1, 1, 0, 10);
            }
            if (null != this.field_G) {
              this.drawLocalRoster(-1);
            }
            if (this.field_n < 0) {
              ShuffleSpecial.field_r.draw(-ShuffleSpecial.field_r.field_q + AnimatedSpriteParticle.field_t.stringWidth(BufferedSocket.field_a) + 20, 5);
              AnimatedSpriteParticle.field_t.drawText(BufferedSocket.field_a, 5, -8 + AnimatedSpriteParticle.field_t.field_u, 0, -1);
            }
            if (this.field_Y != null &&
              this.field_Y[0] != null) {
              this.drawQueuedAttackIcons((byte) 93);
            }
          }
          if (this.field_M != 0) {
            this.drawTurnPhaseAndTimer(-92);
          }
          this.drawBattleStatusHud((byte) -63);
          SoftwareRasterizer.setClip(0, 0, 640, SoundCache.field_a.field_rb);
          if (this.field_eb) {
            this.field_O.drawComponentTree(true, 7802);
          }
          if (null != this.field_P &&
            this.field_J &&
            this.field_P.field_s.hp > 0) {
            this.field_W.drawMovePanel(0, -98, -10);
          }
          var8 = (FloatingNotice) (this.field_S.beginForward((byte) 90));
          while (var8 != null) {
            var8.drawAt(240, 320, false);
            var8 = (FloatingNotice) (this.field_S.nextForward(0));
          }
          if (this.field_e.field_a) {
            ShieldAnimation.field_w.draw(0, -ShieldAnimation.field_w.field_p + SoundCache.field_a.field_rb);
            var4Lifetime2 = 16776960;
            if (DualLinkNodeHashTable.field_b > 0 &&
              this.field_L % 40 > 20) {
              var4Lifetime2 = 16711680;
            }
            EliminatePlayerChange.drawCenteredBattleLabel(38, var4Lifetime2, ArenaTheme.field_e, true, 12 + (-ShieldAnimation.field_w.field_p + SoundCache.field_a.field_rb + TileCaptureFlash.field_g.field_u), -100);
          }
        }
        if (BananarangSpecial.field_r >= 2) {
          var3Lifetime1 = this.field_h.computeChecksum((byte) -10);
          TileCaptureFlash.field_g.drawCentred("Client: " + Integer.toHexString(var3Lifetime1), 320, 20, 8421631, -1);
          TileCaptureFlash.field_g.drawCentred("Server: " + Integer.toHexString(this.field_g), 320, 40, 8421504, -1);
          var4Lifetime1 = var3Lifetime1 ^ this.field_g;
          stackIn_65_0 = TileCaptureFlash.field_g;
          stackIn_65_1 = "Diff: " + Integer.toHexString(var4Lifetime1);
          stackIn_65_2 = 320;
          stackIn_65_3 = 60;
          stackIn_66_4 = (var4Lifetime1 == 0) ? 8421504 : 16711680;
          ((BinaryBitmapFont) (Object) stackIn_65_0).drawCentred(stackIn_65_1, stackIn_65_2, stackIn_65_3, stackIn_66_4, -1);
        }
        SoftwareRasterizer.resetClip();
        if (this.field_d) {
          this.drawTerrainTooltip(8910);
        }
        if (null != this.field_A) {
          this.field_A.draw(false);
        }
        if (AccountRequestState.field_a) {
          DiveBomberAnimation.drawCurrentTutorialHighlights(true);
        }
    }

    final void beginOrderEntryPhase(boolean param0) {
        this.field_M = !this.field_h.field_N ? 1 : 2;
        Crc32Table.handleCurrentTutorialEvent(23, (byte) -54);
        if (!(this.field_h.field_e > 0)) {
          Crc32Table.handleCurrentTutorialEvent(29, (byte) 111);
        }
        this.prepareBattleOrders((byte) 52);
        if (param0) {
          CreatureActor var3 = (CreatureActor) null;
          this.findQueuedCreatureOrder((CreatureActor) null, false);
        }
    }

    final void markTileWithRedEffect(int param0, int param1, int param2) {
        if (param0 != 30996) {
          return;
        }
        this.field_h.tiles[param1][param2].field_m = true;
        ColoredTilePulseEffect var4 = new ColoredTilePulseEffect(this, param1, param2, 16711680);
        ((TileEffect) ((Object) var4)).attachTileEffect(0);
    }

    private final boolean allowsTileEntryPowerup(CreatureActor param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_h.field_o != 3) {
            return true;
          }
          if (!this.field_h.isFlagBaseTile((byte) -124, param0.field_s.ownerIndex, param0.field_s.tileX, param0.field_s.tileY)) {
            return true;
          }
          if (!param1) {
            this.tallyControlTileOwners(-89);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("gj.EB(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void confirmAttackTarget(int param0) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        BasicMoveDefinition var8;
        int var9;
        CreatureActor var10;
        int var7Lifetime1;
        var9 = BachelorFridge.field_y;
        var10 = this.field_G[this.field_Z.creature.field_f];
        this.field_H = this.field_s.field_h;
        this.field_N = this.field_s.field_s;
        if (0 > this.field_N) {
          return;
        }
        if (this.field_h.width > this.field_N &&
          this.field_H >= 0 &&
          this.field_h.height > this.field_H) {
          var3 = 124 % ((-58 - param0) / 54);
          var4 = var10.field_s.tileX;
          var5 = var10.field_s.tileY;
          var6 = MusicPatchEnvelope.getDirectionCodeForOffset(126, this.field_H - var5, this.field_N - var4);
          var7 = 0;
          if (this.field_N - var4 == 0) {
            var7Lifetime1 = Math.abs(-var5 + this.field_H);
          } else {
            if (0 != -var5 + this.field_H) {
              var7Lifetime1 = 255;
            } else {
              var7Lifetime1 = Math.abs(this.field_N - var4);
            }
          }
          var8 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-98, this.field_P.field_s.field_o.field_g.field_b[this.field_P.field_s.field_m[this.field_db]]));
          if (var7Lifetime1 >= var8.field_w) {
            if (var10.field_s.getMoveMaxRange(87, this.field_P.field_s.field_o.field_g.field_b[this.field_P.field_s.field_m[this.field_db]]) < var7Lifetime1) {
              this.clearCreatureSelection(10);
            } else {
              if ((var8.field_j == 80 ||
                var8.field_j == 81) &&
                this.field_h.tiles[this.field_N][this.field_H].occupant != null) {
                this.clearCreatureSelection(10);
                FoodListSelectionState.field_c = 0;
                this.field_f = 5;
                return;
              }
              if (var8.field_p == 2) {
                var7Lifetime1++;
              }
              if (var8.field_p == 3) {
                var7Lifetime1++;
              }
              if (0 != var6) {
                this.field_P.field_s.field_s = var6;
              }
              ((AttackOrder) (this.field_Z)).field_j = var6;
              ((AttackOrder) (this.field_Z)).field_k = var7Lifetime1 - 1;
              this.queueSelectedOrder(-1);
              this.field_ab = false;
              Crc32Table.handleCurrentTutorialEvent(25, (byte) 114);
            }
          } else {
            this.clearCreatureSelection(10);
          }
          FoodListSelectionState.field_c = 0;
          this.field_f = 5;
          return;
        }
    }

    private final boolean hasActiveTileEffects(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = BachelorFridge.field_y;
        if (param0 <= 76) {
          CreatureActor var5 = (CreatureActor) null;
          this.splitCreatureActor(28, (CreatureActor) null);
        }
        for (var2 = 0; this.field_h.width > var2; var2++) {
          for (var3 = 0; var3 < this.field_h.height; var3++) {
            if (null != this.field_D[var2][var3]) {
              return true;
            }
          }
        }
        return false;
    }

    private final void drawQueuedAttackIcons(byte param0) {
        int var2 = 0;
        CreatureOrder var3;
        MoveDefinition var4;
        int var9;
        int var5;
        int var6;
        int var7;
        int var8;
        var9 = BachelorFridge.field_y;
        if (param0 <= 90) {
          return;
        }
        if (this.field_K > 0 &&
          this.field_Y[0] != null) {
          for (var2 = 0; var2 < this.field_Y.length; var2++) {
            var3 = this.field_Y[var2];
            if (var3 == null) {
              break;
            }
            var4 = CreaturePartAnimationReference.findMoveDefinitionById(-110, var3.moveId);
            AccountRequestField.field_b[var4.field_h].draw(var3.creature.field_f * 39 + 16, 28);
            if (AccountRequestField.field_b[var4.field_h].isOpaqueAt(39 * var3.creature.field_f + 16, 28, CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m)) {
              var5 = 640;
              var6 = 480;
              var7 = 4 + CreatureProfileDialog.field_p;
              var8 = PointerYAndBoardTileState.field_m + 4;
              ByteArrayPoolSupport.drawMoveTooltip(this.field_G[var3.creature.field_f].field_s.getAttackDamageMultiplier(var4, -5313), var7, var4, (byte) 74, var8, var5, var6);
            }
          }
        }
    }

    private final void drawBattleStatusHud(byte param0) {
        int var4 = 0;
        int var2;
        int var3;
        int var5;
        int var6;
        int var7;
        CreatureActor var8;
        int var2Lifetime1;
        var7 = BachelorFridge.field_y;
        var2 = 0;
        if (this.field_h.field_J > this.field_h.field_A) {
          var2Lifetime1 = CreatureActor.field_h.stringWidth(ClampOperator.field_o[this.field_h.field_o - 1]);
        } else {
          var2Lifetime1 = Math.max(CreatureActor.field_h.stringWidth(ClampOperator.field_o[this.field_h.field_o - 1]), CreatureActor.field_h.stringWidth(RatedGameAndSuddenDeathLabels.field_b));
        }
        SoftwareRasterizer.fillRoundedRectangleAlpha(635 + (-var2Lifetime1 - 10), -ScavengerAnimation.field_w.field_p + SoundCache.field_a.field_rb - 26, var2Lifetime1 + 20, 32, 7, 65793, 128);
        if (this.field_h.field_J <= this.field_h.field_A) {
          CreatureActor.field_h.drawRightAligned(RatedGameAndSuddenDeathLabels.field_b, 630, SoundCache.field_a.field_rb - ScavengerAnimation.field_w.field_p - 12, 0, -1);
        } else {
          CreatureActor.field_h.drawRightAligned(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString((this.field_h.field_A - 1) / 2 + 1), Integer.toString(this.field_h.field_J / 2)}, FishRainSpecial.field_q), 630, -12 + SoundCache.field_a.field_rb - ScavengerAnimation.field_w.field_p, 0, -1);
        }
        if (param0 > -61) {
          var8 = (CreatureActor) null;
          this.findQueuedCreatureOrder((CreatureActor) null, true);
        }
        CreatureActor.field_h.drawRightAligned(ClampOperator.field_o[-1 + this.field_h.field_o], 630, -ScavengerAnimation.field_w.field_p + SoundCache.field_a.field_rb, 0, -1);
        var3 = -(this.field_h.playerCount * 132) + 592;
        ScavengerAnimation.field_w.draw(var3, 4 - ScavengerAnimation.field_w.field_p + SoundCache.field_a.field_rb);
        for (var4 = 0; var4 < this.field_h.playerCount; var4++) {
          var5 = var4 * 132 + 40;
          AnimatedSpriteParticle.field_t.drawCentred(this.field_h.field_y[var4], var3 + (var5 + 67), 10 - ScavengerAnimation.field_w.field_p + (SoundCache.field_a.field_rb + 12), var4 + 2, -1);
          SoftwareRasterizer.fillRoundedRectangleAlpha(7 + (var3 + var5), 14 - ScavengerAnimation.field_w.field_p + SoundCache.field_a.field_rb + 10, 130, 16, 7, 65793, 128);
          if (this.field_h.field_o == 1) {
            for (var6 = 0; 7 > var6; var6++) {
              if (this.field_h.rosters[var4].field_b[var6] != null) {
                if (this.field_h.rosters[var4].field_b[var6].isDown(-124)) {
                  CurryArenaTheme.field_g.drawScaledAlpha(18 * var6 + (var3 + var5 + 12), 27 - ScavengerAnimation.field_w.field_p + SoundCache.field_a.field_rb, CurryArenaTheme.field_g.field_q >> 1, CurryArenaTheme.field_g.field_p >> 1, 192);
                } else {
                  this.field_o[var4][var6].field_f.drawCreatureThumbnail(1024, 10 + (-ScavengerAnimation.field_w.field_p + SoundCache.field_a.field_rb - 12), 256, 8, 1024, 18 * var6 + var3 + var5 - 20);
                }
              }
            }
          } else if (this.field_h.field_o == 2) {
            for (var6 = 0; var6 < this.field_T[var4]; var6++) {
              GrayscaleOperator.field_k[0].draw(10 + var5 + var3 + var6 * 14, -ScavengerAnimation.field_w.field_p + SoundCache.field_a.field_rb + 22);
            }
          } else {
            if (3 == this.field_h.field_o) {
              for (var6 = 0; var6 < this.field_h.field_C[var4]; var6++) {
                DisableMoveSlotEffect.field_j[0].draw(var6 * 14 + var3 + (var5 + 10), 12 + SoundCache.field_a.field_rb + (-ScavengerAnimation.field_w.field_p + 10));
              }
            }
          }
          if (this.field_h.hasPlayerOfferedDraw((byte) -60, var4)) {
            AnimatedSpriteParticle.field_t.drawCentred(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{this.field_h.field_y[var4]}, DisableSpecial.field_p), 72 + var3 + (var5 - 5), 50 + SoundCache.field_a.field_rb - ScavengerAnimation.field_w.field_p, 0, -1);
          } else {
            if (this.field_h.hasPlayerResigned((byte) 106, var4)) {
              AnimatedSpriteParticle.field_t.drawCentred(ZombiesAnimation.field_w, 72 + (-5 + var5 + var3), 26 + (-ScavengerAnimation.field_w.field_p + (SoundCache.field_a.field_rb + 24)), 0, -1);
            } else {
              if (this.field_h.rosters[var4].field_c) {
                AnimatedSpriteParticle.field_t.drawCentred(HomingMissilePhase.field_a, 72 + (-5 + var3 + var5), 50 + (SoundCache.field_a.field_rb - ScavengerAnimation.field_w.field_p), 0, -1);
              }
            }
          }
        }
    }

    private final void createBattleControls(int param0, CreatureProfile[] param1) {
        try {
          this.field_z = FridgeRouteNode.createStyledWidget(13558251, param0, 13558251, (byte) -128, TileCaptureFlash.field_g, 13558251, 16777215, 13558251);
          this.field_z.field_db = BattleState.field_I;
          this.field_z.field_eb = WidgetStyle.field_w;
          this.field_z.field_A = RageSpecial.field_p;
          this.field_z.field_N = 1;
          this.field_z.field_B = 12;
          this.field_W = new MoveInfoPanel(this, this.field_z);
          if (param1 != null) {
            this.field_y = new CreatureSelectPanel(this, this.field_z, param1);
          }
          this.field_C = new UiComponent("endturn", this.field_z, 574, 64, 50, 24, NetworkGameClient.field_q);
          this.field_O = new UiComponent("cancelorder", (UiComponent) null, 15, 125, 32, 32, "");
          this.field_O.field_v = AccountRequestField.field_b[2];
          this.field_bb = new UiComponent("abortorder", (UiComponent) null, 15, 125, 16, 16, "");
          this.field_bb.field_v = TextureEllipse.field_j;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.JB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void setMoveOrderDirectionAndDistance(boolean param0, byte param1, MoveOrder param2, int param3) {
        if (param1 != -88) {
          return;
        }
        try {
          if (param0) {
            param2.field_i = param3 > 0 ? 3 : 1;
          } else {
            param2.field_i = param3 > 0 ? 4 : 2;
          }
          param2.field_l = Math.abs(param3);
          this.field_P.field_s.field_s = param2.field_i;
          this.queueSelectedOrder(-1);
          this.field_l = false;
          Crc32Table.handleCurrentTutorialEvent(21, (byte) 122);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.TA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void updateBattle(boolean param0, boolean param1) {
        IntrusiveDeque stackIn_25_0 = null;
        AnimationNode stackIn_25_1 = null;
        boolean stackIn_26_2 = false;
        boolean stackIn_51_0 = false;
        boolean stackIn_60_1 = false;
        int var3;
        AnimationNode var4_ref_at;
        int var4;
        int var5;
        BattleUpdate var6;
        var5 = BachelorFridge.field_y;
        if (3 == ClientModeAndKeyboardState.field_m) {
          return;
        }
        if (ClientModeAndKeyboardState.field_m == -5) {
          return;
        }
        if (AccountRequestState.field_a) {
          ClearPendingPetAttackEffect.updateTutorialAndBattleResults(69);
        }
        if (this.field_e.field_a) {
          this.field_p = this.field_p - 1;
          this.field_u = this.field_u - 1;
        }
        if (null != this.field_s) {
          this.field_s.updatePointerTiles((byte) 81);
        }
        if (param1) {
          this.isCreatureDetailsOpen((byte) 126);
        }
        this.updateBattleAnimations(17);
        if (this.field_h.field_A == 0) {
          if (this.field_A != null &&
            !this.field_A.updateControls(-214844415)) {
            this.field_A = null;
          }
          if (this.field_n >= 0) {
            this.field_y.updateCreatureSelectionPanel((byte) 108);
          }
        } else {
          if (this.field_h.field_r &&
            null != this.field_h.field_p &&
            !this.field_Q) {
            this.field_X.addLast(this.field_h.field_p, true);
            this.field_Q = true;
          }
          if (this.field_j.isEmpty(12917) &&
            this.field_fb.isEmpty(12917)) {
            if (this.field_X.isEmpty(12917)) {
              if (!this.hasActiveTileEffects(108)) {
                if (this.field_h.field_r) {
                  this.showBattleResults(-122);
                }
                this.field_e.reportBattleCompletion((byte) -16);
              }
            } else {
              var6 = (BattleUpdate) (this.field_X.removeFirst(false));
              var4_ref_at = var6.createAnimation(5, this);
              stackIn_25_0 = this.field_j;
              stackIn_25_1 = var4_ref_at;
              stackIn_26_2 = (param1) ? false : true;
              ((IntrusiveDeque) (Object) stackIn_25_0).addLast(stackIn_25_1, stackIn_26_2);
            }
          }
          this.field_L = this.field_L + 1;
          if (!param0) {
            return;
          }
          var3 = 1;
          if (this.field_e.field_a) {
            if ((!PasswordSubstringAndLoginState.field_d ||
              !CreatureSpriteRenderer.field_q) &&
              !InvincibleAnimation.hasActiveChatOverlay((byte) -59)) {
              if (!(CreatureProfileDialog.field_p <= 0) &&
                !(CreatureProfileDialog.field_p >= ShieldAnimation.field_w.field_q) &&
                !(SoundCache.field_a.field_rb - ShieldAnimation.field_w.field_p >= PointerYAndBoardTileState.field_m) &&
                !(SoundCache.field_a.field_rb <= PointerYAndBoardTileState.field_m) &&
                FoodListSelectionState.field_c == 1) {
                stackIn_51_0 = !(UiWidget.field_g);
                UiWidget.field_g = stackIn_51_0;
                FoodListSelectionState.field_c = 0;
              }
            } else {
              var3 = 0;
            }
            if (UiWidget.field_g) {
              var3 = 0;
            }
          }
          if (this.field_M == 1 ||
            this.field_M == 2) {
            stackIn_60_1 = !(param1);
            this.handleBattleInput(stackIn_60_1);
          }
          if (0 == this.field_M) {
            this.field_P = null;
          }
          if (this.field_s != null &&
            this.field_fb.isEmpty(12917) &&
            this.field_j.isEmpty(12917)) {
            var4 = 0;
            if (var3 != 0) {
              if (InvincibleEvent.field_q[98] ||
                InvincibleEvent.field_q[SlowAllEvent.field_r]) {
                this.field_s.panBoardBy(0, 8, 2962);
                var4 = 1;
              }
              if (InvincibleEvent.field_q[99] ||
                InvincibleEvent.field_q[RageTileReactionAnimation.field_g]) {
                var4 = 1;
                this.field_s.panBoardBy(0, -8, 2962);
              }
              if (InvincibleEvent.field_q[96] ||
                InvincibleEvent.field_q[AccountDialogAndTextJoinState.field_a]) {
                var4 = 1;
                this.field_s.panBoardBy(8, 0, 2962);
              }
              if (InvincibleEvent.field_q[97] ||
                InvincibleEvent.field_q[MartyrEvent.field_s]) {
                this.field_s.panBoardBy(-8, 0, 2962);
                var4 = 1;
              }
            }
            if (ShieldTileAnimation.field_h == 4) {
              this.field_s.panBoardBy(CreatureProfileDialog.field_p - this.field_R, PointerYAndBoardTileState.field_m - this.field_t, 2962);
              this.field_t = PointerYAndBoardTileState.field_m;
              var4 = 1;
              this.field_R = CreatureProfileDialog.field_p;
            }
            if (var4 != 0) {
              Crc32Table.handleCurrentTutorialEvent(40, (byte) -126);
            }
          }
          if (this.field_f > 0) {
            this.field_f = this.field_f - 1;
          }
        }
    }

    final void applyCreatureStatusWithNotice(int param0, CreatureActor param1, int param2) {
        int var4_int = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var4_int = param1.field_s.hasStatus(32, (byte) 109) ? 1 : 0;
          param1.field_s.tryApplyStatus(-2049, param2);
          param1.queueFloatingCreatureText(24831, 45, CreatureStatusEffectEntry.field_g[param2]);
          if (param0 != -16007) {
            this.field_g = -44;
          }
          if (var4_int != 0) {
            if (param1.field_s.hasStatus(32, (byte) -110)) {
              return;
            }
            this.applyCreatureTileEntry(param1, (CreatureActor) null, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("gj.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void queueSelectedOrder(int param0) {
        int var3 = 0;
        int[] var2;
        CreatureOrder var4;
        int var5;
        int[] var6;
        int[] var7;
        var5 = BachelorFridge.field_y;
        RasterBuffer.playBattleSound(10, 7758);
        int fieldTemp$1 = this.field_U;
        this.field_U = this.field_U + 1;
        this.field_Y[fieldTemp$1] = this.field_Z;
        this.field_G[this.field_Z.creature.field_f].field_l = true;
        this.field_w = false;
        this.field_P = null;
        this.field_ab = false;
        this.field_l = false;
        this.field_Z = null;
        this.field_J = false;
        var7 = new int[7];
        var6 = var7;
        var2 = var6;
        for (var3 = 0; var3 < 7; var3++) {
          var4 = this.field_Y[var3];
          if (var4 != null) {
            var2[var3] = -this.field_G[var4.creature.field_f].field_s.field_v;
          } else {
            var2[var3] = 2147483646;
          }
        }
        if (param0 != -1) {
          this.field_x = (Sprite) null;
        }
        IncomingSpecial.sortObjectsByIntKeyWithIntGuard(this.field_Y, 94, var7);
        this.field_f = 5;
    }

    private final boolean isValidSpecialTarget(int param0) {
        boolean stackIn_32_0 = false;
        CreatureProfile[] var3;
        SpecialMoveDefinition var4;
        if (param0 != 2) {
          var3 = (CreatureProfile[]) null;
          this.createBattleControls(28, (CreatureProfile[]) null);
        }
        var4 = (SpecialMoveDefinition) (WhirlpoolDigest.field_e[this.field_Z.moveId]);
        if (var4.getSpecialRangeCategory(0) == 0) {
          if (var4.field_j != 130) {
            return true;
          }
          stackIn_32_0 = (this.field_h.tiles[this.field_N][this.field_H].occupant == null) && (this.field_h.tiles[this.field_N][this.field_H].isTraversableTerrain(-123));
          return stackIn_32_0;
        }
        boolean decompiledFrameRemainder0 = true;
        if (var4.getSpecialRangeCategory(0) != 1) {
          if (var4.getSpecialRangeCategory(0) == 3) {
            if (93 == var4.field_j &&
              this.field_h.getCreatureAt(this.field_N, this.field_H, -123) != null &&
              this.field_h.getCreatureAt(this.field_N, this.field_H, 127).field_A) {
              return true;
            }
            if (this.field_h.tiles[this.field_N][this.field_H].occupant != null) {
              return true;
            }
            return false;
          }
          if (var4.getSpecialRangeCategory(0) == 2) {
            if (this.field_N == this.field_P.field_s.tileX + 1 &&
              this.field_P.field_s.tileY == this.field_H) {
              return true;
            }
            if (this.field_N == -1 + this.field_P.field_s.tileX &&
              this.field_P.field_s.tileY == this.field_H) {
              return true;
            }
            decompiledFrameRemainder0 = (this.field_P.field_s.tileX != this.field_N ||
              1 + this.field_P.field_s.tileY != this.field_H);
            if ((decompiledFrameRemainder0) && (this.field_P.field_s.tileX == this.field_N &&
              this.field_H == this.field_P.field_s.tileY - 1)) {
              return true;
            }
          }
          if (decompiledFrameRemainder0) {
            return false;
          }
        }
        return true;
    }

    private final void drawLocalRoster(int param0) {
        int var5 = 0;
        int var2;
        int var3;
        CreatureActor[] var4;
        CreatureActor var6;
        BattleCreature var7;
        int var8;
        int var9;
        int var10;
        var10 = BachelorFridge.field_y;
        var2 = 14;
        var3 = this.field_h.rosters[this.field_n].countRosterCreatures((byte) -43);
        ShuffleSpecial.field_r.draw(var3 * 39 - ShuffleSpecial.field_r.field_q, 5);
        if (param0 != -1) {
          this.field_n = 83;
        }
        var4 = this.field_G;
        for (var5 = 0; var4.length > var5; var5++) {
          var6 = var4[var5];
          if (var6 != null) {
            var7 = var6.field_s;
            FullHealAnimation.field_C.draw(-17 + var2, 6);
            if (null != this.field_P &&
              this.field_P.field_s.rosterSlot == var7.rosterSlot &&
              this.field_P.field_s.ownerIndex == var7.ownerIndex) {
              this.field_x.drawAdditive(var2 - 17, 1, 128);
            }
            if (!var6.field_s.isDown(100)) {
              var6.field_f.drawCreatureThumbnail(2048, -43, 255, 8, 2048, var2 - 66);
            } else {
              CurryArenaTheme.field_g.drawWithOpacity(var2, 15, 192);
            }
            var8 = -7 + var2;
            var9 = 11;
            if (!var6.field_s.isDown(param0 ^ -111)) {
              AnimatedSpriteParticle.field_t.drawText("" + var7.field_v, var8 - 4, 6 + var9, 2 + this.field_n, -1);
            }
            var2 += 40;
          }
        }
    }

    final void cancelQueuedOrder(int param0, byte param1) {
        int fieldTemp$0 = 0;
        int var5_int = 0;
        CreatureOrder var3;
        int var4;
        CreatureActor var5;
        CreatureOrder[] var7;
        int var8;
        int var9;
        MoveOrder var10;
        BattleCreature var11;
        CreatureOrder var12;
        MoveOrder var13;
        BattleCreature var14;
        CreatureOrder[] var15;
        var9 = BachelorFridge.field_y;
        fieldTemp$0 = this.field_U - 1;
        this.field_U = this.field_U - 1;
        var3 = this.field_Y[fieldTemp$0];
        var4 = this.field_U;
        if (param0 != -1) {
          for (var5_int = 0; this.field_Y.length > var5_int; var5_int++) {
            var12 = this.field_Y[var5_int];
            if (var12 != null &&
              param0 == var12.creature.field_f) {
              var3 = var12;
              var4 = var5_int;
            }
          }
        }
        var5 = this.field_G[var3.creature.field_f];
        var5.field_l = false;
        var11 = var5.field_s;
        var14 = var11;
        if (var3 instanceof MoveOrder) {
          var10 = (MoveOrder) (var3);
          var13 = var10;
          if (var13.field_i == 2) {
            this.field_h.tiles[-var13.field_l + var14.tileX][var14.tileY].field_g = false;
          } else {
            if (var13.field_i != 4) {
              if (var13.field_i == 3) {
                this.field_h.tiles[var14.tileX][var14.tileY + var13.field_l].field_g = false;
              } else {
                if (1 == var13.field_i) {
                  this.field_h.tiles[var14.tileX][-var13.field_l + var14.tileY].field_g = false;
                }
              }
            } else {
              this.field_h.tiles[var10.field_l + var11.tileX][var11.tileY].field_g = false;
            }
          }
        }
        var8 = 25 / ((param1 - 70) / 54);
        var4++;
        var15 = new CreatureOrder[this.field_Y.length];
        var7 = var15;
        if (var4 > 0) {
          ArrayOperations.copy(this.field_Y, 0, var15, 0, -1 + var4);
          ArrayOperations.copy(this.field_Y, var4, var7, var4 - 1, -var4 + this.field_Y.length - 1);
        }
        this.field_Y = var7;
        if (this.field_P == var5) {
          this.field_W.rebuildMoveButtons(-95);
        }
        this.field_ab = false;
        this.field_w = false;
        this.field_l = false;
    }

    private final void drawTerrainTooltip(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        if (this.field_s != null && this.field_s.field_q >= 0 && this.field_s.field_q < this.field_h.width && this.field_s.field_r >= 0 &&
          !(this.field_h.height <= this.field_s.field_r)) {
          var2 = CreatureProfileDialog.field_p;
          var3 = PointerYAndBoardTileState.field_m;
          var4 = this.getTerrainAt(-18254, this.field_s.field_r, this.field_s.field_q);
          var5 = CreatureActor.field_h.maxLineWidth(BuffVendorAnimation.field_w[this.getTerrainAt(-18254, this.field_s.field_r, this.field_s.field_q)].field_d, 100) + 20;
          var6 = 20 + CreatureActor.field_h.maxLineWidth(BuffVendorAnimation.field_w[this.getTerrainAt(-18254, this.field_s.field_r, this.field_s.field_q)].field_a, 100);
          var5 = Math.max(var5, var6);
          if (640 < var2 + var5) {
            var2 = var2 + (640 - var2 - var5);
          }
          var7 = 20 + CreatureActor.field_h.measureWrappedHeight(BuffVendorAnimation.field_w[this.getTerrainAt(-18254, this.field_s.field_r, this.field_s.field_q)].field_d, 100, 12) + CreatureActor.field_h.measureWrappedHeight(BuffVendorAnimation.field_w[this.getTerrainAt(-18254, this.field_s.field_r, this.field_s.field_q)].field_a, 100, 12);
          if (SoundCache.field_a.field_rb < var7 + var3) {
            var3 = var3 + (SoundCache.field_a.field_rb - var3 - var7);
          }
          SoftwareRasterizer.fillRoundedRectangleAlpha(var2, var3, var5, var7, 5, 65793, 192);
          CreatureActor.field_h.drawCentred(BuffVendorAnimation.field_w[var4].field_a, var2 + (var5 >> 1), var3 + 15, 0, -1);
          CreatureActor.field_h.drawParagraph(BuffVendorAnimation.field_w[var4].field_d, 10 + var2, var3 + 20, -20 + var5, 80, 0, -1, 1, 0, 12);
        }
        if (param0 != 8910) {
          this.field_q = 34;
        }
    }

    final CreatureActor splitCreatureActor(int param0, CreatureActor param1) {
        boolean discarded$1 = false;
        RuntimeException var3 = null;
        CreatureActor var4 = null;
        BattleCreature var5 = null;
        BattleCreature var6 = null;
        BattleCreature var7 = null;
        Object stackIn_4_0 = null;
        CreatureActor stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = this.field_h.splitCreatureIntoAdjacentTile((byte) -120, param1.field_s);
          var7 = var6;
          if (param0 != 21915) {
            var5 = (BattleCreature) null;
            discarded$1 = this.isCreatureOwnedLocally((BattleCreature) null, (byte) 21);
          }
          if (var7 == null) {
            stackIn_4_0 = null;
            return (CreatureActor) (stackIn_4_0);
          }
          var4 = new CreatureActor(var7);
          param1.initializeCreatureVisualState((byte) -73);
          var4.initializeCreatureVisualState((byte) -102);
          if (var7.ownerIndex == this.field_n) {
            this.field_G[var6.rosterSlot] = var4;
            if (this.field_K < var7.rosterSlot + 1) {
              this.field_K = var7.rosterSlot + 1;
            }
          }
          this.field_o[var6.ownerIndex][var6.rosterSlot] = var4;
          stackIn_9_0 = var4;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("gj.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final boolean isCreatureOwnedLocally(BattleCreature param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 101 % ((param1 + 59) / 36);
          stackIn_3_0 = (this.field_n == param0.ownerIndex);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("gj.G(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final CreatureOrder findQueuedCreatureOrder(CreatureActor param0, boolean param1) {
        int var4 = 0;
        CreatureOrder[] var3 = null;
        CreatureOrder var5 = null;
        int var6 = 0;
        CreatureOrder stackIn_10_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = BachelorFridge.field_y;
        try {
          if (!param1) {
            this.field_bb = (UiComponent) null;
          }
          var3 = this.field_Y;
          for (var4 = 0; var4 < var3.length; var4++) {
            var5 = var3[var4];
            if (var5 != null &&
              param0.field_s.rosterSlot == var5.creature.field_f) {
              stackIn_10_0 = var5;
              return stackIn_10_0;
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("gj.JA(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final void swapCreatureTiles(CreatureActor param0, CreatureActor param1, boolean param2) {
        int var4_int = 0;
        int var5 = 0;
        if (!param0.field_s.canTraverseTerrain(this.field_h.tiles[param1.field_s.tileX][param1.field_s.tileY].terrain, param2)) {
          return;
        }
        if (!param1.field_s.canTraverseTerrain(this.field_h.tiles[param0.field_s.tileX][param0.field_s.tileY].terrain, false)) {
          return;
        }
        try {
          var4_int = param0.field_s.tileX;
          var5 = param0.field_s.tileY;
          param0.field_s.tileX = param1.field_s.tileX;
          param0.field_s.tileY = param1.field_s.tileY;
          param1.field_s.tileX = var4_int;
          param1.field_s.tileY = var5;
          this.applyCreatureTileEntry(param0, param1, true);
          this.applyCreatureTileEntry(param1, param0, !param2 ? true : false);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.PA(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void collectPendingBattleEvents(byte param0) {
        int var2 = 62 / ((param0 + 16) / 44);
        IntrusiveDeque var3 = this.field_h.field_U;
        var3.moveAllTo(this.field_X, 12632256);
    }

    final void applyCreatureTileEntry(CreatureActor param0, CreatureActor param1, boolean param2) {
        int var8 = 0;
        int stackIn_30_0 = 0;
        int stackIn_33_0 = 0;
        RuntimeException stackIn_57_0 = null;
        StringBuilder stackIn_57_1 = null;
        String stackIn_58_2 = null;
        StringBuilder stackIn_60_1 = null;
        String stackIn_61_2 = null;
        RuntimeException decompiledCaughtException = null;
        BoardTile var4 = null;
        RuntimeException var4_ref = null;
        TileCaptureFlash var5_ref_jha = null;
        RisingTileIconEffect var5_ref_nj = null;
        int var5 = 0;
        int var6 = 0;
        Object var7 = null;
        int var7_int = 0;
        DamagePopupAnimation var8_ref_ek = null;
        TileCaptureFlash var10 = null;
        int var11 = 0;
        BoardTile var13 = null;
        TileSpriteRevealEffect var14 = null;
        BoardTile var15 = null;
        int[][] var22 = null;
        int[] var23 = null;
        Object var7Lifetime1;
        var11 = BachelorFridge.field_y;
        try {
          var13 = param0.field_s.battle.tiles[param0.field_s.tileX][param0.field_s.tileY];
          var15 = var13;
          var4 = var15;
          var4.occupant = param0.field_s;
          if (param0.field_s.hasStatus(32, (byte) 61)) {
            return;
          }
          if (!param2) {
            this.field_x = (Sprite) null;
          }
          if (21 == var15.terrain) {
            var14 = new TileSpriteRevealEffect(this, param0.field_s.tileX, param0.field_s.tileY, param0.field_f, this.field_s.field_k.field_b[93]);
            var14 = var14;
            ((TileEffect) ((Object) var14)).attachTileEffect(0);
          }
          if (BuffVendorAnimation.field_w[var13.terrain].field_b &&
            var15.field_m &&
            this.allowsTileEntryPowerup(param0, param2) &&
            33 != param0.field_s.statusId) {
            if (var15.getPowerupStatusId(-36) != 16 &&
              var15.getPowerupStatusId(-36) != 18 &&
              17 != var15.getPowerupStatusId(-36) &&
              19 != var15.getPowerupStatusId(-36)) {
              if (var15.getPowerupStatusId(-36) != 4 &&
                var15.getPowerupStatusId(-36) != 6 &&
                5 != var15.getPowerupStatusId(-36) &&
                var15.getPowerupStatusId(-36) != 7) {
                var5_ref_jha = new TileCaptureFlash(this, param0.field_s.tileX, param0.field_s.tileY, param0.field_s.ownerIndex);
                ((TileEffect) ((Object) var5_ref_jha)).attachTileEffect(0);
              } else {
                TextFieldValidator.playCreatureSound((byte) -52, 15);
              }
            } else {
              TextFieldValidator.playCreatureSound((byte) -53, 16);
              var5_ref_nj = new RisingTileIconEffect(this, param0.field_s.tileX, param0.field_s.tileY, BuffVendorAnimation.field_w[var13.terrain].field_f);
              ((TileEffect) ((Object) var5_ref_nj)).attachTileEffect(0);
            }
            param0.queueFloatingCreatureText(24831, 11, CreatureStatusEffectEntry.field_g[var15.getPowerupStatusId(-36)]);
          }
          stackIn_30_0 = (var15.terrain != 38) ? 0 : 1;
          var5 = stackIn_30_0;
          stackIn_33_0 = (var15.field_j != 0) ? 0 : 1;
          var6 = stackIn_33_0;
          param0.field_s.applyTerrainEffects(var15, -122);
          if (var5 != 0) {
            if (var6 != 0) {
              var7 = new GreenTileParticleEffect(this, param0.field_s.tileX, param0.field_s.tileY);
              var8_ref_ek = new DamagePopupAnimation(this, param0, -30);
              this.field_j.addLast(var8_ref_ek, true);
            } else {
              var7 = new GameFullNoticeState(this, param0.field_s.tileX, param0.field_s.tileY);
              var8_ref_ek = new DamagePopupAnimation(this, param0, 75);
              this.field_j.addLast(var8_ref_ek, param2);
            }
            ((TileEffect) (var7)).attachTileEffect(0);
          }
          var22 = param0.field_s.battle.field_i;
          for (var8 = 0; var8 < var22.length; var8++) {
            var23 = var22[var8];
            if (param0.field_s.tileX == var23[0] &&
              var23[1] == param0.field_s.tileY) {
              var10 = new TileCaptureFlash(this, param0.field_s.tileX, param0.field_s.tileY, param0.field_s.ownerIndex);
              ((TileEffect) ((Object) var10)).attachTileEffect(0);
              if (param0.field_s.ownerIndex != this.field_n) {
                TextFieldValidator.playCreatureSound((byte) -117, 18);
              } else {
                TextFieldValidator.playCreatureSound((byte) 43, 17);
              }
            }
          }
          if (3 == this.field_h.field_o) {
            if (param0.field_s.isCarryingFlag((byte) 85)) {
              var7_int = this.field_h.getCarriedFlagTeam((byte) 99, param0.field_s);
              this.field_h.field_c[var7_int] = new int[]{param0.field_s.tileX, param0.field_s.tileY};
            }
            if (this.canReturnCarriedFlag((byte) -87, param0)) {
              var7Lifetime1 = new ScoringTileFlash(this, param0.field_s.tileX, param0.field_s.tileY, param0.field_s.ownerIndex);
              ((TileEffect) (var7Lifetime1)).attachTileEffect(0);
              this.field_h.returnFlagToBase(this.field_h.getCarriedFlagTeam((byte) 121, param0.field_s), (byte) 97);
              this.field_h.field_C[param0.field_s.ownerIndex] = this.field_h.field_C[param0.field_s.ownerIndex] + 1;
              param0.field_s.statusId = 0;
              param0.queueFloatingCreatureText(this.getTeamColor(param0.field_s.ownerIndex, 2271), 46, FlyCaptureAnimation.field_r);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_57_0 = var4_ref;
          stackIn_57_1 = new StringBuilder().append("gj.F(");
          if (param0 == null) {
            stackIn_58_2 = "null";
          } else {
            stackIn_58_2 = "{...}";
          }
          stackIn_60_1 = ((StringBuilder) (Object) stackIn_57_1).append(stackIn_58_2).append(',');
          if (param1 == null) {
            stackIn_61_2 = "null";
          } else {
            stackIn_61_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_57_0), ((StringBuilder) (Object) stackIn_60_1).append(stackIn_61_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void clearQueuedOrderReservations(byte param0) {
        int var4 = 0;
        int var3;
        CreatureOrder var5;
        CreatureActor var6;
        BattleCreature var7;
        MoveOrder var8;
        int var9;
        CreatureOrder[] var10;
        var9 = BachelorFridge.field_y;
        var10 = this.field_Y;
        var3 = -17 % ((-79 - param0) / 47);
        for (var4 = 0; var4 < var10.length; var4++) {
          var5 = var10[var4];
          if (var5 != null) {
            var6 = this.field_G[var5.creature.field_f];
            var7 = var6.field_s;
            var6.field_l = false;
            if (var5 instanceof MoveOrder) {
              var8 = (MoveOrder) (var5);
              if (var8.field_i != 2) {
                if (4 == var8.field_i) {
                  this.field_h.tiles[var7.tileX + var8.field_l][var7.tileY].field_g = false;
                } else {
                  if (3 != var8.field_i) {
                    if (var8.field_i == 1) {
                      this.field_h.tiles[var7.tileX][var7.tileY - var8.field_l].field_g = false;
                    }
                  } else {
                    this.field_h.tiles[var7.tileX][var8.field_l + var7.tileY].field_g = false;
                  }
                }
              } else {
                this.field_h.tiles[-var8.field_l + var7.tileX][var7.tileY].field_g = false;
              }
            }
          }
        }
    }

    private final void relocateCreature(CreatureActor param0, int param1, CreatureActor param2, int param3, byte param4) {
        try {
          param0.field_s.battle.tiles[param0.field_s.tileX][param0.field_s.tileY].occupant = null;
          if (param4 > -35) {
            CreatureActor var7 = (CreatureActor) null;
            this.splitCreatureActor(-101, (CreatureActor) null);
          }
          param0.field_s.tileY = param1;
          param0.field_s.tileX = param3;
          this.applyCreatureTileEntry(param0, param2, true);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.J(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void resetBattleAnimationClock(byte param0) {
        if (param0 != 50) {
          this.field_L = 11;
        }
    }

    private final void queueTextNotice(int param0, String param1, int param2) {
        boolean discarded$0 = false;
        try {
          this.field_S.addLast(new FloatingNotice(ActorAnimation.field_u, param1, param0, 8192, 20, 30, 50, 80), true);
          if (param2 != -22468) {
            CreatureActor var5 = (CreatureActor) null;
            discarded$0 = this.canReturnCarriedFlag((byte) -101, (CreatureActor) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.LA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void showBattleResults(int param0) {
        SoftwareRasterizer.darkenRectangle(0, 0, 640, 480);
        if (param0 >= -54) {
          return;
        }
        Sprite var2 = new Sprite(640, 480);
        OhNoSpecial.copyRasterPixelsToSprite(480, 640, var2, 0, (byte) 124, 0);
        AccountServiceResult.showActiveArenaBattle(var2, this, (byte) -111);
        OrbitingCreatureHighlight.field_h = false;
        FramedMessageDialog.switchClientScreenMode(true, 3, false);
    }

    final void beginAttackOrder(int param0, int param1) {
        BasicMoveDefinition var5 = null;
        if (null != this.field_P) {
          if (!this.isCreatureOwnedLocally(this.field_P.field_s, (byte) -107) ||
            this.field_P.field_s.hasStatus(9, (byte) -110)) {
            return;
          }
          this.field_l = false;
          this.field_w = false;
          if (param1 != -1) {
            CreatureActor var4 = (CreatureActor) null;
            this.showCreatureDetails((CreatureActor) null, (byte) -47);
          }
          RasterBuffer.playBattleSound(10, param1 ^ -7759);
          this.field_db = param0;
          var5 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(116, this.field_P.field_s.field_o.field_g.field_b[this.field_P.field_s.field_m[this.field_db]]));
          this.field_P.queueFloatingCreatureText(16776960, 41, var5.name);
          this.field_Z = (CreatureOrder) ((Object) new AttackOrder(CreaturePartAnimationReference.findMoveDefinitionById(94, this.field_P.field_s.field_o.field_g.field_b[this.field_P.field_s.field_m[this.field_db]]).field_j, this.field_P.field_s));
          this.field_ab = true;
          return;
        }
    }

    private final boolean canReturnCarriedFlag(byte param0, CreatureActor param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_h.field_o != 3) {
            return false;
          }
          var3_int = -37 % ((param0 - 30) / 32);
          if (this.field_h.isCreatureAdjacentToOwnFlagBase(param1.field_s, (byte) 114) &&
            param1.field_s.isCarryingFlag((byte) 85)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("gj.VA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void updateParticleList(byte param0, IntrusiveDeque param1, Random param2, int param3) {
        int var5 = 0;
        int var6 = 0;
        BattleParticle var7 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var6 = BachelorFridge.field_y;
        try {
          var5 = -16 / ((param0 - 55) / 40);
          var7 = (BattleParticle) (param1.beginForward((byte) 90));
          while (var7 != null) {
            var7.update(true);
            var7 = (BattleParticle) (param1.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("gj.RA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final void prepareBattleOrders(byte param0) {
        Object var2;
        int var3;
        int var4;
        int var5;
        var5 = BachelorFridge.field_y;
        if (param0 <= 2) {
          return;
        }
        if (this.field_h.field_r) {
          return;
        }
        this.field_s.rebuildCreatureDrawOrder(-22048);
        if (this.field_h.field_J - 1 != this.field_h.field_A) {
          if (this.field_M != 1) {
            if (this.field_M == 2) {
              this.queueSpriteNotice(3, PetAttackAnimation.field_y);
            }
          } else {
            this.queueSpriteNotice(3, LoginPanel.field_C);
          }
        } else {
          this.queueSpriteNotice(3, InvincibleEvent.field_r);
        }
        if (this.field_G != null) {
          var2 = null;
          var3 = 0;
          while (true) {
            if (var3 < 7) {
              if (null != this.field_G[var3] &&
                !this.field_G[var3].field_s.isDown(-102)) {
                var2 = this.field_G[var3];
              } else {
                var3++;
                continue;
              }
            }
            if (0 >= this.field_h.rosters[this.field_n].countLivingCreatures((byte) 97)) {
              break;
            }
            var3 = -(128 * (((CreatureActor) (var2)).field_s.tileX - ((CreatureActor) (var2)).field_s.tileY) >> 1) + 256;
            var4 = 208 - ((((CreatureActor) (var2)).field_s.tileY + ((CreatureActor) (var2)).field_s.tileX) * 64 >> 1);
            this.field_j.addLast(new BattleCameraPanAnimation(this, this.field_s.field_b, this.field_s.field_B, var3, var4), true);
            break;
          }
        }
        this.field_h.assignTurnOrderIndices(-1);
        this.field_h.field_j = new CreatureOrder[this.field_h.playerCount][7];
        this.resetTurnOrders(-15503);
    }

    final static void insertSortedSocialEntry(byte param0, LobbyPlayerEntry param1) {
        RuntimeException runtimeException = null;
        LobbyPlayerEntry var2 = null;
        int var3 = 0;
        int var4 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = BachelorFridge.field_y;
        try {
          param1.unlink(false);
          var2 = (LobbyPlayerEntry) (SpectatorListState.field_l.beginForward((byte) 90));
          while (var2 != null) {
            if (var2.ranksAheadOf(0, param1)) {
              var2 = (LobbyPlayerEntry) (SpectatorListState.field_l.nextForward(0));
              continue;
            }
            break;
          }
          if (var2 != null) {
            stackIn_8_0 = -106;
            RageAnimation.insertAdjacentNodeWithIntGuard(stackIn_8_0, var2, param1);
          } else {
            SpectatorListState.field_l.addLast(param1, true);
          }
          var3 = 113 % ((param0 + 10) / 47);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_13_0 = runtimeException;
          stackIn_13_1 = new StringBuilder().append("gj.OB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void moveCreatureByTiles(int param0, int param1, CreatureActor param2, int param3) {
        try {
          if (param0 >= -118) {
            this.collectPendingBattleEvents((byte) -56);
          }
          this.moveCreatureInDirection(132, (CreatureActor) null, param1, param3, param2);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.M(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void beginSpecialOrder(int param0, int param1) {
        SpecialMoveDefinition var6 = null;
        SpecialMoveDefinition var3 = null;
        int var4 = 0;
        int var5 = 0;
        SpecialMoveDefinition var7 = null;
        if (null != this.field_P) {
          if (!this.isCreatureOwnedLocally(this.field_P.field_s, (byte) -124)) {
            return;
          }
          this.field_l = false;
          this.field_ab = false;
          RasterBuffer.playBattleSound(10, 7758);
          this.field_db = param1;
          var6 = (SpecialMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-103, this.field_P.field_s.field_o.field_g.field_b[this.field_P.field_s.field_m[this.field_db]]));
          var3 = var6;
          if (param0 != 16776960) {
            return;
          }
          var4 = 0;
          if (119 == var6.field_j) {
            var5 = this.field_h.field_O;
            var4 = 1;
            if (var5 >= 31) {
              var5++;
            }
            var7 = (SpecialMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(94, var5 + 88));
            var3 = var7;
            this.field_P.queueFloatingCreatureText(16776960, param0 ^ 16777086, var7.name);
          }
          this.field_Z = (CreatureOrder) ((Object) new SpecialOrder(var3.field_j, this.field_P.field_s, var4 != 0));
          if (var3.hasConfiguredSpecialRange(-2)) {
            this.field_w = true;
          } else {
            this.queueSelectedOrder(-1);
          }
          return;
        }
    }

    final void initializeBoardAndRosterActors(int param0) {
        int var2 = 0;
        int var3 = 0;
        BattleCreature var4;
        int var5;
        var5 = BachelorFridge.field_y;
        this.field_y = null;
        this.field_K = 0;
        if (param0 > -56) {
          return;
        }
        for (var2 = 0; var2 < this.field_h.playerCount; var2++) {
          for (var3 = 0; var3 < 7; var3++) {
            var4 = this.field_h.rosters[var2].field_b[var3];
            if (var4 != null) {
              this.field_o[var2][var3] = new CreatureActor(var4);
              if (var2 == this.field_n) {
                this.field_K = this.field_K + 1;
              }
              if (0 >= var4.hp) {
                this.field_o[var2][var3].playAnimation(-1, 5);
                this.field_o[var2][var3].field_f.field_u.seekNearSequenceEnd((byte) -84);
              }
            }
          }
        }
        this.field_h.assignTurnOrderIndices(-1);
        this.field_s = new BoardView(this);
        this.resetTurnOrders(-15503);
        if (AccountRequestState.field_a) {
          this.field_h.tiles[3][6].field_h = 20;
          this.field_h.tiles[3][6].terrain = 39;
          this.field_h.tiles[4][5].terrain = 39;
          this.field_h.tiles[4][5].field_h = 20;
          this.field_h.tiles[0][2].terrain = 39;
          this.field_h.tiles[0][2].field_h = 20;
          this.field_h.field_e = 3;
        }
        RatedQueueAndKeyboardState.switchBattleMusic(1 + this.field_h.field_E, -1);
        return;
    }

    final void showControlVictoryWarning(int param0, int param1, int param2) {
        String var4 = null;
        if (param1 == -1) {
          return;
        }
        if (2 != this.field_M) {
          return;
        }
        if (this.field_n != param1) {
          var4 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{this.field_h.field_y[param1], Integer.toString(param2)}, BattleVictoryWarningAndAssets.field_c);
          this.queueTextNotice(16711680, var4, -22468);
        } else {
          var4 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(param2)}, ByteStorage.field_g);
          this.queueTextNotice(65280, var4, -22468);
        }
        if (param0 != 640) {
          this.field_P = (CreatureActor) null;
        }
    }

    private final void confirmSpecialTarget(int param0) {
        int var3;
        int var4;
        int var5;
        Object var6;
        SpecialMoveDefinition var7;
        SpecialOrder var8;
        CreatureActor var9;
        var9 = this.field_G[this.field_Z.creature.field_f];
        this.field_H = this.field_s.field_h;
        this.field_N = this.field_s.field_s;
        if (this.field_N < 0) {
          return;
        }
        if (this.field_N < this.field_h.width &&
          this.field_H >= 0 &&
          this.field_H < this.field_h.height) {
          var3 = var9.field_s.tileX;
          if (param0 != -17) {
            this.field_K = -53;
          }
          var4 = var9.field_s.tileY;
          var5 = MusicPatchEnvelope.getDirectionCodeForOffset(param0 + 105, -var4 + this.field_H, -var3 + this.field_N);
          if (this.isValidSpecialTarget(param0 + 19)) {
            var6 = null;
            var7 = (SpecialMoveDefinition) (WhirlpoolDigest.field_e[this.field_Z.moveId]);
            if (var7.getSpecialRangeCategory(0) == 3) {
              var6 = this.field_h.tiles[this.field_N][this.field_H].occupant;
              if (var7.field_j == 93) {
                var6 = this.field_h.getCreatureAt(this.field_N, this.field_H, param0 + 19);
              }
            }
            if (var5 != 0) {
              this.field_P.field_s.field_s = var5;
            }
            var8 = (SpecialOrder) (this.field_Z);
            var8.field_i = var5;
            var8.field_k = this.field_N;
            var8.field_n = this.field_H;
            if (var6 != null) {
              var8.field_j = new CreatureRef((BattleCreature) (var6));
            }
            this.queueSelectedOrder(-1);
            this.field_w = false;
          } else {
            this.clearCreatureSelection(param0 + 27);
          }
          this.field_f = 5;
          FoodListSelectionState.field_c = 0;
          return;
        }
    }

    final void moveCreatureToTile(int param0, CreatureActor param1, byte param2, int param3) {
        try {
          this.relocateCreature(param1, param3, (CreatureActor) null, param0, (byte) -126);
          int var5_int = 108 % ((-45 - param2) / 42);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void placePlayerRoster(int param0, CreatureActor[] param1, boolean param2) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[][] var4 = null;
        RuntimeException var4_ref = null;
        CreatureActor var6 = null;
        BattleCreature var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int[][] var11 = null;
        int[][] var12 = null;
        int[][] var13 = null;
        var10 = BachelorFridge.field_y;
        try {
          for (var4_int = 0; var4_int < param1.length; var4_int++) {
            this.field_G[var4_int] = param1[var4_int];
            this.field_G[var4_int].field_s.rosterSlot = var4_int;
          }
          if (param2) {
            this.field_v = (int[]) null;
          }
          var13 = this.field_h.field_L.getBoardCoordinateSet(this.field_n, -73);
          var12 = var13;
          var11 = var12;
          var4 = var11;
          for (var5 = 0; 7 > var5; var5++) {
            var6 = this.field_G[var5];
            if (var6 != null &&
              var13.length > var5) {
              var7 = var6.field_s;
              var8 = var13[var5][0];
              var9 = var13[var5][1];
              var7.tileY = var9;
              var7.tileX = var8;
              var7.rosterSlot = var5;
              this.field_h.setRosterCreature(var7, 1, this.field_n, var5);
            }
          }
          this.field_h.guardRosterInitialization(127);
          this.resetTurnOrders(-15503);
          this.field_e.startBattleSession(0, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_19_0 = var4_ref;
          stackIn_19_1 = new StringBuilder().append("gj.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(')').toString());
        }
    }

    final boolean isLocalPlayerCreature(BattleCreature param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 2) {
            this.handleBattleKeyPress(-33);
          }
          stackIn_5_0 = (param0.ownerIndex == this.field_n);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("gj.S(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void initializeBattleScreen(CreatureProfile[] param0, BattleState param1, int param2, int param3) {
        try {
          this.field_h = param1;
          this.field_n = param3;
          this.createBattleControls(13558251, param0);
          this.field_o = new CreatureActor[this.field_h.playerCount][7];
          if (this.field_n >= 0) {
            this.field_G = this.field_o[this.field_n];
          }
          this.field_K = 0;
          if (0 != this.field_h.field_A) {
            this.initializeBoardAndRosterActors(param2 ^ -19211);
          }
          if (param2 != 19273) {
            this.showBattleResults(-67);
          }
          this.field_D = new TileEffect[this.field_h.width][this.field_h.height];
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gj.MA(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final boolean hasPointerMovedPastClickThreshold(int param0) {
        int var2 = this.field_B - CreatureProfileDialog.field_p;
        if (param0 != -3985) {
          CreatureActor var4 = (CreatureActor) null;
          this.splitCreatureActor(117, (CreatureActor) null);
        }
        int var3 = -PointerYAndBoardTileState.field_m + this.field_I;
        return var2 * var2 + var3 * var3 > 64 ? true : false;
    }

    private final void handleRosterClick(boolean param0) {
        int var3 = 0;
        int var2 = 4;
        int var3Lifetime1;
        if (this.field_cb) {
          return;
        }
        if (null != this.field_A) {
          return;
        }
        if (QuickChatCategoryDefinition.field_r > 3 && QuickChatCategoryDefinition.field_r < 50 && PointerXState.field_a > var2 &&
          !(8 + this.field_h.field_k * 39 <= PointerXState.field_a)) {
          var3 = -1;
          var3Lifetime1 = (PointerXState.field_a - 4) / 39;
          if (FoodListSelectionState.field_c != 0 &&
            !(this.field_h.field_k <= var3Lifetime1)) {
            if (null == this.field_G[var3Lifetime1]) {
              return;
            }
            this.field_q = this.field_G[var3Lifetime1].field_s.tileX;
            this.field_E = this.field_G[var3Lifetime1].field_s.tileY;
            this.selectCreature(false, this.getCreatureActorAtTile(this.field_E, false, this.field_q));
            if (ShieldTileAnimation.field_h == 4) {
              this.showCreatureDetails(this.field_P, (byte) -52);
            }
          }
        }
        if (!param0) {
          this.field_g = 103;
        }
    }

    private final void handleBattleInput(boolean param0) {
        int stackIn_73_0 = 0;
        Object stackIn_113_0;
        boolean stackIn_113_1;
        Object stackIn_113_2;
        int stackIn_113_3;
        Object stackIn_114_0;
        Object stackIn_114_2;
        boolean stackIn_114_4;
        int var2;
        int var3;
        IntPoint var4;
        IntPoint var5;
        var3 = BachelorFridge.field_y;
        if (this.field_n >= 0) {
          this.field_C.updateComponentTreeInput(19842, true);
        }
        this.field_W.updateMovePanelWidgets(param0);
        if (this.field_P != null &&
          this.field_J) {
          var4 = this.field_s.getTileScreenPosition(this.field_P.field_s.tileY, (byte) 56, this.field_P.field_s.tileX);
          this.field_W.positionMovePanel(-3, var4.field_c - 40, -90 + var4.field_a);
        }
        if (FoodListSelectionState.field_c == 1 &&
          !this.field_C.field_T &&
          !this.field_O.field_T) {
          if (this.field_M == 1 &&
            this.field_l) {
            this.confirmMovementTarget((byte) 122);
          }
          if (this.field_M == 2 &&
            this.field_ab) {
            this.confirmAttackTarget(18);
          }
          if (this.field_w) {
            this.confirmSpecialTarget(-17);
          }
        }
        if (FoodListSelectionState.field_c == 2) {
          this.field_R = CreatureProfileDialog.field_p;
          this.field_B = CreatureProfileDialog.field_p;
          this.field_t = PointerYAndBoardTileState.field_m;
          this.field_I = PointerYAndBoardTileState.field_m;
        }
        if (!this.field_cb &&
          null == this.field_A &&
          this.field_s != null &&
          !this.field_l &&
          !this.field_ab &&
          !this.field_O.field_T &&
          this.field_f <= 0 &&
          (ShieldTileAnimation.field_h & 4) == 0 &&
          -1 != this.field_B &&
          !this.field_J) {
          if (!this.hasPointerMovedPastClickThreshold(-3985)) {
            var5 = this.field_s.findTileAtScreenPoint(CreatureProfileDialog.field_p, 9, PointerYAndBoardTileState.field_m);
            if (var5 != null) {
              this.field_q = var5.field_c;
              this.field_E = var5.field_a;
            }
            if (this.field_q >= 0 &&
              this.field_q < this.field_h.width &&
              this.field_E >= 0 &&
              this.field_E < this.field_h.height &&
              this.field_h.tiles[this.field_q][this.field_E].occupant != null &&
              this.field_h.tiles[this.field_q][this.field_E].occupant.ownerIndex == this.field_n) {
              this.showCreatureDetails(this.getCreatureActorAtTile(this.field_E, false, this.field_q), (byte) -52);
            } else {
              this.field_d = true;
              this.field_i = 150;
            }
          }
          this.field_B = -1;
        }
        if (null != this.field_P &&
          0 == (4 & ShieldTileAnimation.field_h) &&
          this.field_B != -1 &&
          this.field_J) {
          if (!this.hasPointerMovedPastClickThreshold(-3985)) {
            this.clearCreatureSelection(10);
            RasterBuffer.playBattleSound(34, 7758);
            this.field_f = 5;
          }
          this.field_B = -1;
        }
        if (null != this.field_A &&
          !this.field_A.updateControls(-214844415)) {
          this.field_A = null;
        }
        if (null != this.field_Y[0]) {
          if (this.field_eb) {
            this.field_O.updateComponentTreeInput(19842, true);
          }
          if (this.field_eb &&
            this.field_O.field_R == 1) {
            if (null != this.field_P &&
              this.field_P.field_s.ownerIndex == this.field_n) {
              stackIn_73_0 = this.field_P.field_s.rosterSlot;
            } else {
              stackIn_73_0 = -1;
            }
            var2 = stackIn_73_0;
            this.cancelQueuedOrder(var2, (byte) 127);
          }
        } else {
          this.field_O.field_T = false;
        }
        if (!this.field_cb &&
          this.field_m &&
          this.field_A == null) {
          if (this.field_J) {
            if (this.field_P != null &&
              !this.field_P.field_s.hasStatus(10, (byte) -82) &&
              !this.field_P.field_s.hasStatus(2, (byte) 122)) {
              this.field_W.handleMoveButtonInput((byte) 118);
            }
            if (this.field_W.field_l.field_R == 1) {
              this.showCreatureDetails(this.field_P, (byte) -52);
              this.field_J = false;
              FoodListSelectionState.field_c = 0;
            }
          }
          if (this.field_C.field_R == 1 &&
            !this.field_l &&
            !this.field_ab &&
            !this.field_w &&
            !this.field_cb &&
            PasswordMaskedTextRenderer.field_v) {
            this.clearQueuedOrderReservations((byte) -126);
            this.field_cb = true;
            this.field_J = false;
            this.field_e.submitBattleOrders(false, this.field_Y, this.field_h.field_A);
            Crc32Table.handleCurrentTutorialEvent(22, (byte) 103);
            RasterBuffer.playBattleSound(35, 7758);
          }
          this.field_k = this.field_k - 1;
        }
        if (1 < this.field_k) {
        }
        if (!this.field_cb &&
          this.field_A == null &&
          this.field_s != null &&
          !this.field_l &&
          !this.field_ab &&
          !this.field_O.field_T &&
          this.field_f <= 0 &&
          !this.field_J &&
          1 == FoodListSelectionState.field_c) {
          this.field_E = this.field_s.field_h;
          this.field_q = this.field_s.field_s;
          if (ShieldTileAnimation.field_h == 1 &&
            0 <= this.field_q &&
            this.field_h.width > this.field_q &&
            this.field_E >= 0 &&
            this.field_E < this.field_h.height &&
            null != this.field_h.tiles[this.field_q][this.field_E].occupant &&
            this.field_n == this.field_h.tiles[this.field_q][this.field_E].occupant.ownerIndex) {
            stackIn_113_0 = this;
            stackIn_113_1 = false;
            stackIn_113_2 = this;
            stackIn_113_3 = this.field_E;
            if (param0) {
              stackIn_114_0 = this;
              stackIn_114_2 = this;
              stackIn_114_4 = false;
            } else {
              stackIn_114_0 = this;
              stackIn_114_2 = this;
              stackIn_114_4 = true;
            }
            this.selectCreature(stackIn_113_1, this.getCreatureActorAtTile(stackIn_113_3, stackIn_114_4, this.field_q));
          }
        }
        if (this.field_d) {
          this.field_i = this.field_i - 1;
          if (this.field_i <= 0) {
            this.field_d = false;
          }
        }
        if (this.field_n >= 0) {
          this.handleRosterClick(true);
        }
        if (this.field_e.field_a &&
          !this.field_cb &&
          this.field_u <= 500) {
          if (null != this.field_Z) {
            this.clearCreatureSelection(10);
          }
          this.clearQueuedOrderReservations((byte) 126);
          this.field_cb = true;
          this.field_J = false;
          this.field_e.submitBattleOrders(false, this.field_Y, this.field_h.field_A);
        }
        if (this.field_p == 250) {
          RasterBuffer.playBattleSound(36, 7758);
        }
        if (this.field_n >= 0 &&
          (this.field_h.rosters[this.field_n].field_c ||
          this.field_h.hasPlayerResigned((byte) 61, this.field_n)) &&
          !this.field_cb) {
          this.clearQueuedOrderReservations((byte) 54);
          this.field_cb = true;
          this.field_J = false;
        }
    }

    public static void releaseStatics(int param0) {
        field_F = null;
        if (param0 != -1) {
          field_F = (Sprite) null;
        }
    }

    private final void confirmMovementTarget(byte param0) {
        CreatureActor var3;
        int var4;
        CreatureMovementDefinition var5;
        int var6;
        int var7;
        int var8;
        MoveOrder var9;
        MoveOrder var10;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = BachelorFridge.field_y;
        var9 = (MoveOrder) (this.field_Z);
        var10 = var9;
        var3 = this.field_G[this.field_Z.creature.field_f];
        this.field_N = this.field_s.field_s;
        this.field_H = this.field_s.field_h;
        if (this.field_N < 0) {
          return;
        }
        if (this.field_h.width > this.field_N &&
          this.field_H >= 0 &&
          this.field_h.height > this.field_H) {
          var4 = var3.field_s.getBaseMovementRange((byte) 127);
          var5 = (CreatureMovementDefinition) (WhirlpoolDigest.field_e[var9.moveId]);
          if (param0 <= 103) {
            this.beginAttackOrder(102, -121);
          }
          if (32 != var3.field_s.statusId &&
            this.field_h.field_E == 0 &&
            !this.field_h.tiles[var3.field_s.tileX][var3.field_s.tileY].field_i) {
            var4 = var4 >> 1;
          }
          if (AlphaWidgetContainer.isStandardTargetLayer((byte) 100, var10.moveId)) {
            var4 = var4 << 1;
            var4 = var4 + var5.field_l;
          }
          boolean decompiledFrameRemainder0 = true;
          if (var3.field_s.tileX == this.field_N &&
            !this.field_h.tiles[this.field_N][this.field_H].field_g) {
            this.field_h.tiles[this.field_N][this.field_H].field_g = true;
            var6 = this.field_H - var3.field_s.tileY;
            var7 = Math.abs(var6);
            scanLoop1: while (true) {
              if (var7 > 0) {
                if (var6 > 0) {
                  if (!(this.field_h.height > var3.field_s.tileY + var7) ||
                    !var3.field_s.canTraverseTerrain(this.field_h.tiles[var3.field_s.tileX][var7 + var3.field_s.tileY].terrain, false)) {
                    var6 = -1 + var7;
                    if (this.field_h.height <= var3.field_s.tileY + var7) {
                      break scanLoop1;
                    }
                  }
                } else {
                  if (var6 >= 0) {
                    continue;
                  }
                  if (!(var3.field_s.tileY - var7 >= 0) ||
                    !var3.field_s.canTraverseTerrain(this.field_h.tiles[var3.field_s.tileX][-var7 + var3.field_s.tileY].terrain, false)) {
                    var6 = -(-1 + var7);
                    if (var3.field_s.tileY - var7 <= 0) {
                      break scanLoop1;
                    }
                  }
                }
                var7--;
                continue;
              }
              break;
            }
            if (var6 != 0 &&
              Math.abs(var6) <= var4) {
              this.setMoveOrderDirectionAndDistance(true, (byte) -88, var10, var6);
            } else {
              this.clearCreatureSelection(10);
              this.field_h.tiles[this.field_N][this.field_H].field_g = false;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.field_H == var3.field_s.tileY &&
              !this.field_h.tiles[this.field_N][this.field_H].field_g) {
              var6Lifetime1 = -var3.field_s.tileX + this.field_N;
              this.field_h.tiles[this.field_N][this.field_H].field_g = true;
              var7Lifetime1 = Math.abs(var6Lifetime1);
              scanLoop2: while (true) {
                if (var7Lifetime1 > 0) {
                  if (var6Lifetime1 > 0) {
                    if (!(var3.field_s.tileX + var7Lifetime1 < this.field_h.width) ||
                      !var3.field_s.canTraverseTerrain(this.field_h.tiles[var7Lifetime1 + var3.field_s.tileX][var3.field_s.tileY].terrain, false)) {
                      var6Lifetime1 = var7Lifetime1 - 1;
                      if (this.field_q + var7Lifetime1 >= -1 + this.field_h.width) {
                        break scanLoop2;
                      }
                    }
                  } else {
                    if (var6Lifetime1 >= 0) {
                      continue;
                    }
                    if (!(0 <= -var7Lifetime1 + var3.field_s.tileX) ||
                      !var3.field_s.canTraverseTerrain(this.field_h.tiles[-var7Lifetime1 + var3.field_s.tileX][var3.field_s.tileY].terrain, false)) {
                      var6Lifetime1 = -(var7Lifetime1 - 1);
                      if (-var7Lifetime1 + this.field_q <= 0) {
                        break scanLoop2;
                      }
                    }
                  }
                  var7Lifetime1--;
                  continue;
                }
                break;
              }
              if (0 != var6Lifetime1 &&
                Math.abs(var6Lifetime1) <= var4) {
                this.setMoveOrderDirectionAndDistance(false, (byte) -88, var10, var6Lifetime1);
              } else {
                this.clearCreatureSelection(10);
                this.field_h.tiles[this.field_N][this.field_H].field_g = false;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.clearCreatureSelection(10);
              this.field_h.tiles[this.field_N][this.field_H].field_g = false;
            }
          }
          this.field_N = -1;
          this.field_H = -1;
          return;
        }
    }

    private final void drawTurnPhaseAndTimer(int param0) {
        EliminatePlayerChange.drawCenteredBattleLabel(592, 16776960, TileEffectAnimation.field_j[-1 + this.field_M][0], true, 16, 86);
        EliminatePlayerChange.drawCenteredBattleLabel(592, 16776960, TileEffectAnimation.field_j[-1 + this.field_M][1], true, 30, -66);
        if (this.field_e.field_a) {
          FridgeLevelManifest.drawMinutesAndSeconds(3, 2, 563, 16777215, -54, 52, this.field_p / 50, 256);
          FridgeLevelManifest.drawMinutesAndSeconds(3, 1, 597, 16777215, -120, 52, this.field_p / 50, 256);
        }
        int var2 = 63 / ((param0 - 66) / 46);
    }

    final void closeCreatureDetails(int param0) {
        if (param0 != 7955) {
          return;
        }
        if (this.field_A != null) {
          this.field_A.close(15204352);
        }
    }

    final void tallyControlTileOwners(int param0) {
        int var3 = 0;
        int dupTemp$0 = 0;
        int var2;
        int var4;
        var4 = BachelorFridge.field_y;
        var2 = -90 % ((47 - param0) / 50);
        if (this.field_h.field_o != 2) {
          return;
        }
        for (var3 = 0; var3 < this.field_h.field_i.length; var3++) {
          if (-1 != this.field_h.field_i[var3][2]) {
            dupTemp$0 = this.field_h.field_i[var3][2];
            this.field_T[dupTemp$0] = this.field_T[dupTemp$0] + 1;
          }
        }
    }

    BattleScreen(BattleState param0, int param1, CreatureProfile[] param2, boolean param3) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int[] var9 = null;
        int[] var16 = null;
        int[] var17 = null;
        this.field_B = -1;
        this.field_I = -1;
        this.field_r = true;
        this.field_d = false;
        try {
          this.initializeBattleScreen(param2, param0, 19273, param1);
          this.field_e = new BattleSessionController(this, param3);
          this.field_j = new IntrusiveDeque();
          this.field_X = new IntrusiveDeque();
          this.resetTurnOrders(-15503);
          this.field_S = new IntrusiveDeque();
          this.field_fb = new IntrusiveDeque();
          this.field_v = new int[255];
          for (var5_int = 0; var5_int < 255; var5_int++) {
            this.field_v[var5_int] = 256 * var5_int;
          }
          this.field_T = new int[param0.playerCount];
          if (0 == param0.field_A) {
            CreatureSpriteRenderer.field_q = false;
          }
          UiWidget.field_g = CreatureSpriteRenderer.field_q;
          var9 = new int[256];
          var16 = var9;
          for (var6 = 0; var6 < 256; var6++) {
            var9[var6] = 65793 * var6;
          }
          this.field_x = new Sprite(45, 45);
          this.field_x.bindAsRenderTarget();
          SoftwareRasterizer.addRadialGlow(352, 352, 352, 255, var16);
          ProgressDialog.field_U.setAsRasterTarget((byte) 120);
          var17 = TextureLine.field_i;
          for (var7 = 0; var7 < 8; var7++) {
            var17[var7] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("gj.<init>(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean isCreatureDetailsOpen(byte param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 115) {
          return true;
        }
        stackIn_6_0 = (null != this.field_A) && (this.field_A.field_b);
        return stackIn_6_0;
    }

    final void handleBattleKeyPress(int param0) {
        int var2;
        Sprite var3;
        int var4;
        CreatureActor var5;
        var4 = BachelorFridge.field_y;
        if (13 != TileSpriteParticleAnimation.field_k) {
          if (param0 != 480) {
            var5 = (CreatureActor) null;
            this.applyCreatureStatusWithNotice(96, (CreatureActor) null, -66);
          }
          if (TileSpriteParticleAnimation.field_k == 102) {
            this.field_s.centerBoardOnTile((byte) -57, this.field_E, this.field_q);
          }
          if (BananarangSpecial.field_r >= 2 &&
            TileSpriteParticleAnimation.field_k == 50 &&
            InvincibleEvent.field_q[82]) {
            StandardContentDialog.field_fb.writeCipheredByte(93, (byte) 113);
            System.out.println("--- STATE DUMP REQUESTED ---");
            System.out.println(this.field_h.describeBattleState((byte) -72));
            System.out.println("--- STATE DUMP ENDS ---");
            return;
          }
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        var2 = 1;
        if (this.field_e.field_a) {
          if (this.field_n >= 0 &&
            (1 << this.field_n & this.field_h.field_s) == 0) {
            if (!this.field_h.field_r) {
              var2 = 2;
            } else {
              SoftwareRasterizer.darkenRectangle(0, 0, 640, 480);
              var3 = new Sprite(640, 480);
              OhNoSpecial.copyRasterPixelsToSprite(480, 640, var3, 0, (byte) -90, 0);
              AccountServiceResult.showActiveArenaBattle(var3, this, (byte) -111);
              OrbitingCreatureHighlight.field_h = false;
              var2 = 3;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            var2 = 4;
          }
        }
        FramedMessageDialog.switchClientScreenMode(true, var2, false);
    }

    final CreatureActor getCreatureActorAtTile(int param0, boolean param1, int param2) {
        if (param1) {
          this.field_X = (IntrusiveDeque) null;
        }
        return this.getCreatureActor(this.field_h.tiles[param2][param0].occupant, -23990);
    }

    final void beginMoveOrder(byte param0, int param1) {
        boolean discarded$0 = false;
        CreatureMovementDefinition var4 = null;
        if (this.field_P != null) {
          if (!this.isCreatureOwnedLocally(this.field_P.field_s, (byte) 19) ||
            this.field_P.field_s.hasStatus(8, (byte) 55)) {
            return;
          }
          RasterBuffer.playBattleSound(10, 7758);
          this.field_ab = false;
          this.field_w = false;
          this.field_l = true;
          if (param0 > -28) {
            discarded$0 = this.hasPointerMovedPastClickThreshold(107);
          }
          this.field_db = param1;
          var4 = (CreatureMovementDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-113, this.field_P.field_s.field_o.field_g.field_b[this.field_P.field_s.field_m[this.field_db]]));
          this.field_P.queueFloatingCreatureText(16776960, 89, var4.name);
          this.field_Z = (CreatureOrder) ((Object) new MoveOrder(this.field_P.field_s.field_o.field_g.field_b[this.field_P.field_s.field_m[this.field_db]], this.field_P.field_s));
          return;
        }
    }

    private final void resetTurnOrders(int param0) {
        int var3 = 0;
        int var6 = 0;
        CreatureActor[][] var2;
        CreatureActor[] var4;
        CreatureActor[] var5;
        CreatureActor var7;
        int var8;
        CreatureActor[][] var10;
        CreatureActor var9;
        var8 = BachelorFridge.field_y;
        this.field_U = 0;
        this.field_Y = new CreatureOrder[7];
        if (null != this.field_o) {
          var10 = this.field_o;
          var2 = var10;
          for (var3 = 0; var10.length > var3; var3++) {
            var4 = var10[var3];
            var5 = var4;
            for (var6 = 0; var6 < var5.length; var6++) {
              var7 = var5[var6];
              if (var7 != null) {
                var7.field_l = false;
                if (var7.field_s.hp > 0) {
                  var7.restoreCreatureRestingPose(false);
                }
              }
            }
          }
        }
        if (param0 != -15503) {
          var9 = (CreatureActor) null;
          this.relocateCreature((CreatureActor) null, -22, (CreatureActor) null, -20, (byte) -100);
        }
    }

    final int getTeamColor(int param0, int param1) {
        int var4 = BachelorFridge.field_y;
        int var3 = 8421504;
        if (param1 != 2271) {
          this.field_I = 87;
        }
        if (param0 != -1) {
          if (param0 == 0) {
            var3 = 16711680;
          } else {
            if (param0 == 1) {
              var3 = 6735384;
            } else {
              if (param0 == 2) {
                var3 = 16776960;
              } else {
                if (param0 == 3) {
                  var3 = 33243;
                }
              }
            }
          }
        }
        return var3;
    }

    static {
    }
}
