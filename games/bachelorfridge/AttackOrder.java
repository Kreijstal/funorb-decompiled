/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AttackOrder extends CreatureOrder {
    int field_k;
    int field_j;
    static String field_i;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -74) {
          AttackOrder.clearStaticReferences((byte) 13);
        }
        field_i = null;
    }

    AttackOrder(int param0, BattleCreature param1) {
        super(1, param0, new CreatureRef(param1));
    }

    final static void decodeSpriteSheetBuffers(int param0, byte[] param1) {
        byte dupTemp$1 = 0;
        byte dupTemp$0 = 0;
        int stackIn_29_0 = 0;
        int stackIn_30_1 = 0;
        int stackIn_45_0 = 0;
        int stackIn_46_1 = 0;
        RuntimeException stackIn_52_0 = null;
        StringBuilder stackIn_52_1 = null;
        String stackIn_53_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        byte[] var9 = null;
        byte[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        PacketBuffer var17 = null;
        PacketBuffer var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        byte[] var22 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var5Lifetime2;
        var16 = BachelorFridge.field_y;
        try {
          var17 = new PacketBuffer(param1);
          var18 = var17;
          var18.position = param1.length - 2;
          LobbyRosterPanel.field_vb = var18.readUnsignedShort((byte) 62);
          InsanoSauceSpecial.field_s = new int[LobbyRosterPanel.field_vb];
          AirstrikeAnimation.field_D = new int[LobbyRosterPanel.field_vb];
          BananarangAnimation.field_P = new byte[LobbyRosterPanel.field_vb][];
          WrappedAngleInterpolator.field_d = new byte[LobbyRosterPanel.field_vb][];
          UnratedGameLabelState.field_b = new boolean[LobbyRosterPanel.field_vb];
          MartyrDefeatAnimation.field_j = new int[LobbyRosterPanel.field_vb];
          ArrayWidgetContainer.field_A = new int[LobbyRosterPanel.field_vb];
          var18.position = -(8 * LobbyRosterPanel.field_vb) + param1.length - 7;
          LobbyRosterPanel.field_Bb = var18.readUnsignedShort((byte) 101);
          MassPoisonEvent.field_r = var18.readUnsignedShort((byte) 60);
          var3 = (var18.readUnsignedByte(16711935) & 255) + 1;
          for (var4 = 0; var4 < LobbyRosterPanel.field_vb; var4++) {
            MartyrDefeatAnimation.field_j[var4] = var17.readUnsignedShort((byte) 57);
          }
          for (var4Lifetime1 = 0; var4Lifetime1 < LobbyRosterPanel.field_vb; var4Lifetime1++) {
            AirstrikeAnimation.field_D[var4Lifetime1] = var18.readUnsignedShort((byte) 99);
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < LobbyRosterPanel.field_vb; var4Lifetime2++) {
            ArrayWidgetContainer.field_A[var4Lifetime2] = var18.readUnsignedShort((byte) 67);
          }
          var4Lifetime3 = 7 % ((param0 - 60) / 48);
          for (var5 = 0; var5 < LobbyRosterPanel.field_vb; var5++) {
            InsanoSauceSpecial.field_s[var5] = var18.readUnsignedShort((byte) 105);
          }
          var18.position = param1.length - (7 + 8 * LobbyRosterPanel.field_vb + (3 * var3 - 3));
          LoginIdentifierType.field_f = new int[var3];
          for (var5Lifetime1 = 1; var3 > var5Lifetime1; var5Lifetime1++) {
            LoginIdentifierType.field_f[var5Lifetime1] = var18.readUnsignedMedium(3);
            if (LoginIdentifierType.field_f[var5Lifetime1] == 0) {
              LoginIdentifierType.field_f[var5Lifetime1] = 1;
            }
          }
          var18.position = 0;
          for (var5Lifetime2 = 0; LobbyRosterPanel.field_vb > var5Lifetime2; var5Lifetime2++) {
            var6 = ArrayWidgetContainer.field_A[var5Lifetime2];
            var7 = InsanoSauceSpecial.field_s[var5Lifetime2];
            var8 = var6 * var7;
            var21 = new byte[var8];
            var19 = var21;
            var9 = var19;
            BananarangAnimation.field_P[var5Lifetime2] = var21;
            var22 = new byte[var8];
            var20 = var22;
            var10 = var20;
            WrappedAngleInterpolator.field_d[var5Lifetime2] = var22;
            var11 = 0;
            var12 = var18.readUnsignedByte(16711935);
            if ((1 & var12) == 0) {
              for (var13 = 0; var8 > var13; var13++) {
                var9[var13] = var18.readByte(true);
              }
              if ((2 & var12) != 0) {
                for (var13 = 0; var13 < var8; var13++) {
                  dupTemp$1 = var18.readByte(true);
                  var10[var13] = dupTemp$1;
                  var14 = dupTemp$1;
                  stackIn_29_0 = var11;
                  if (var14 == -1) {
                    stackIn_30_1 = 0;
                  } else {
                    stackIn_30_1 = 1;
                  }
                  var11 = stackIn_29_0 | stackIn_30_1;
                }
              }
            } else {
              for (var13 = 0; var6 > var13; var13++) {
                for (var14 = 0; var7 > var14; var14++) {
                  var9[var13 + var14 * var6] = var18.readByte(true);
                }
              }
              if (0 != (2 & var12)) {
                for (var13 = 0; var13 < var6; var13++) {
                  for (var14 = 0; var14 < var7; var14++) {
                    dupTemp$0 = var18.readByte(true);
                    var10[var6 * var14 + var13] = dupTemp$0;
                    var15 = dupTemp$0;
                    stackIn_45_0 = var11;
                    if (var15 == -1) {
                      stackIn_46_1 = 0;
                    } else {
                      stackIn_46_1 = 1;
                    }
                    var11 = stackIn_45_0 | stackIn_46_1;
                  }
                }
              }
            }
            UnratedGameLabelState.field_b[var5Lifetime2] = var11 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_52_0 = var2;
          stackIn_52_1 = new StringBuilder().append("hia.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_53_2 = "null";
          } else {
            stackIn_53_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_52_0), ((StringBuilder) (Object) stackIn_52_1).append(stackIn_53_2).append(')').toString());
        }
    }

    private final AttackEvent createTypedAttackEvent(boolean param0, boolean param1, boolean param2, int param3) {
        if (((BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(param3 ^ -366, this.moveId))).field_p == 3) {
          return (AttackEvent) ((Object) new ChargeAttackEvent(this.moveId, this.creature, this.field_j, param0, param2, param1, 0));
        }
        if (param3 != -279) {
          this.field_j = -73;
        }
        if (((BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(param3 + 240, this.moveId))).field_p == 2) {
          return (AttackEvent) ((Object) new TargetedAttackEvent(this.moveId, this.creature, this.field_j, this.field_k, param0, param2, param1, false));
        }
        return new AttackEvent(this.moveId, this.creature, this.field_j, this.field_k, param0, param2, param1);
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        AttackEvent stackIn_4_0 = null;
        AttackEvent stackIn_10_0 = null;
        AttackEvent stackIn_15_0 = null;
        TargetedAttackEvent stackIn_31_0 = null;
        Object stackIn_36_0 = null;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        BasicMoveDefinition var4 = null;
        Object var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        PacketBuffer var9 = null;
        BattleCreature var10 = null;
        int var6Lifetime1;
        var8 = BachelorFridge.field_y;
        try {
          var10 = this.creature.resolveCreature(44, param0);
          if (9 == var10.statusId) {
            stackIn_4_0 = this.createTypedAttackEvent(true, false, true, param1 ^ -278);
            return (CreatureEvent) ((Object) stackIn_4_0);
          }
          if (param1 != 3) {
            var9 = (PacketBuffer) null;
            this.writeOrderPayload(-51, (PacketBuffer) null);
          }
          if (2 == var10.statusId) {
            stackIn_10_0 = this.createTypedAttackEvent(true, false, true, param1 - 282);
            return (CreatureEvent) ((Object) stackIn_10_0);
          }
          if (11 == var10.statusId &&
            50 < DiveBomberAnimation.nextIntBelowBound(100, param0.field_w, -2147483648)) {
            stackIn_15_0 = this.createTypedAttackEvent(false, true, true, -279);
            return (CreatureEvent) ((Object) stackIn_15_0);
          }
          var4 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-107, this.moveId));
          if (var10.field_q < 10) {
          }
          DiveBomberAnimation.nextIntBelowBound(50, param0.field_w, param1 + 2147483645);
          var5 = null;
          if (var4.field_p == 3) {
            var6 = this.field_k;
            this.field_k = 0;
            var7 = 0;
            if (var4.field_u == 15 ||
              var4.field_u == 45 ||
              var4.field_u == 46) {
              var7 = 1;
            }
            var6 = ShuffleAnimation.findValidChargeDistance(this.field_j, (byte) 118, var10.tileY, var7 != 0, var6, var10, var10.tileX, param0);
            var5 = new ChargeAttackEvent(this.moveId, this.creature, this.field_j, false, false, false, var6);
            while (var6 > this.field_k) {
              this.buildAttackOrderEffects(104, ((AttackEvent) (var5)).field_o, param0);
              this.field_k = this.field_k + 1;
            }
          }
          if (2 == var4.field_p) {
            var6Lifetime1 = this.field_k;
            if (!param0.canCreatureLandInDirection(-9, var6Lifetime1, this.field_j, var10)) {
              stackIn_31_0 = new TargetedAttackEvent(this.moveId, this.creature, this.field_j, var6Lifetime1, false, false, false, true);
              return (CreatureEvent) ((Object) stackIn_31_0);
            }
            var5 = new TargetedAttackEvent(this.moveId, this.creature, this.field_j, var6Lifetime1, false, false, false, false);
          }
          if (var5 == null) {
            var5 = this.createTypedAttackEvent(false, false, false, -279);
          }
          this.buildAttackOrderEffects(param1 ^ 94, ((AttackEvent) (var5)).field_o, param0);
          stackIn_36_0 = var5;
          return (CreatureEvent) (stackIn_36_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_39_0 = var3;
          stackIn_39_1 = new StringBuilder().append("hia.A(");
          if (param0 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void buildAttackOrderEffects(int param0, IntrusiveDeque param1, BattleState param2) {
        int var17 = 0;
        int stackIn_6_0 = 0;
        int[] stackIn_25_0 = null;
        int stackIn_25_1 = 0;
        int stackIn_25_2 = 0;
        int stackIn_26_3 = 0;
        int stackIn_121_0 = 0;
        RuntimeException stackIn_134_0 = null;
        StringBuilder stackIn_134_1 = null;
        String stackIn_135_2 = null;
        StringBuilder stackIn_137_1 = null;
        String stackIn_138_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        BattleCreature var5 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        BoardTile var12_ref_wia = null;
        int var13 = 0;
        BattleCreature var13_ref_aga = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        DamageEffect var17_ref_iv = null;
        int var18 = 0;
        int var19 = 0;
        BoardTile var20 = null;
        BattleCreature var21 = null;
        DamageTileEffect var22_ref_sl = null;
        ClearTileFlagEffect var22_ref_ro = null;
        SetTileTerrainEffect var22_ref_bm = null;
        int var22 = 0;
        ChangeAllCreaturesHealthEffect var23_ref_o = null;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        DamageEffect var26 = null;
        int var27 = 0;
        Object var28 = null;
        BasicMoveDefinition var28_ref = null;
        BasicMoveDefinition var29 = null;
        int[][] var33 = null;
        var28 = null;
        var27 = BachelorFridge.field_y;
        try {
          var28_ref = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-103, this.moveId));
          var29 = var28_ref;
          var5 = this.creature.resolveCreature(67, param2);
          var33 = BoardTileDropAnimation.buildMoveAreaMask(1, var5.getAttackShape(125, this.moveId), this.field_j);
          var7 = var5.tileX;
          if (param0 <= 26) {
            this.field_j = -84;
          }
          var8 = var5.tileY;
          var9 = var29.field_q;
          stackIn_6_0 = (var9 > 0) ? 0 : 1;
          var10 = stackIn_6_0;
          if (var10 == 0) {
            var9 = (int)(var5.getAttackDamageMultiplier(var29, -5313) * (double)var9);
          }
          var11 = 0;
          if (this.field_k != 31) {
            if (2 != this.field_j) {
              if (this.field_j != 4) {
                if (this.field_j == 1) {
                  var8 = var8 - this.field_k;
                } else {
                  if (this.field_j == 3) {
                    var8 = var8 + this.field_k;
                  }
                }
              } else {
                var7 = var7 + this.field_k;
              }
            } else {
              var7 = var7 - this.field_k;
            }
            var12 = 17;
            var13 = 17;
            var14 = -1 + var12 >> 1;
            var15 = -1 + var13 >> 1;
            for (var16 = 0; var12 > var16; var16++) {
              for (var17 = 0; var13 > var17; var17++) {
                if (var33[var16][var17] == 1) {
                  if (71 == var29.field_j ||
                    var29.field_j == 72 ||
                    var29.field_j == 73 ||
                    var29.field_j == 12 ||
                    13 == var29.field_j ||
                    var29.field_j == 14) {
                    param2.field_T.field_B[var5.ownerIndex] = param2.field_T.field_B[var5.ownerIndex] + 1;
                  }
                  if (9 == var29.field_j ||
                    var29.field_j == 10 ||
                    11 == var29.field_j ||
                    var29.field_j == 54 ||
                    55 == var29.field_j ||
                    var29.field_j == 56) {
                    param2.field_T.field_k[var5.ownerIndex] = param2.field_T.field_k[var5.ownerIndex] + 1;
                  }
                  var18 = -var14 + (var16 + var7);
                  var19 = var8 + var17 - var15;
                  if (var18 >= 0 &&
                    var18 < param2.width &&
                    var19 >= 0 &&
                    param2.height > var19) {
                    var20 = param2.tiles[var18][var19];
                    var21 = var20.occupant;
                    if (var20.hasDurability((byte) -113)) {
                      var22_ref_sl = new DamageTileEffect(var9, var18, var19);
                      param1.addLast(var22_ref_sl, true);
                      if (var20.terrain == 34) {
                        var23_ref_o = new ChangeAllCreaturesHealthEffect(50);
                        param1.addLast(var23_ref_o, true);
                      }
                    }
                    if (var20.field_d) {
                      var22_ref_ro = new ClearTileFlagEffect(var18, var19);
                      param1.addLast(var22_ref_ro, true);
                    }
                    if (var29.field_j == 80) {
                      var22_ref_bm = new SetTileTerrainEffect(15, var18, var19);
                      if (param2.tiles[var18][var19].occupant == null) {
                        param1.addLast(var22_ref_bm, true);
                      }
                    } else {
                      if (var29.field_j == 81) {
                        var22_ref_bm = new SetTileTerrainEffect(14, var18, var19);
                        if (null == param2.tiles[var18][var19].occupant) {
                          param1.addLast(var22_ref_bm, true);
                        }
                      }
                    }
                    if (var21 != null) {
                      if (var5.statusId == 42) {
                        var5.field_G = true;
                      }
                      var22 = 0;
                      var23 = var9;
                      var24 = 1;
                      if (var29.field_p != 4) {
                        if (var20.terrain == 18) {
                          var23 = 0;
                        }
                        if (var21.statusId == 32 &&
                          !var29.canAffectLevitatingCreature(27863)) {
                          var23 = 0;
                        }
                        var24 = ArchiveDiskCacheWorkerState.field_b[var29.field_c][var21.field_o.field_k.field_b];
                        if (var20.field_d) {
                          var23 = var23 >> 1;
                        }
                      }
                      if (var5.friendly != var21.ownerIndex ||
                        var5.statusId != 37) {
                        if (var5.statusId == 53) {
                          var11++;
                        }
                        if (var5.statusId != 53) {
                          stackIn_121_0 = var29.field_u;
                        } else {
                          stackIn_121_0 = 53;
                        }
                        var25 = stackIn_121_0;
                        if (var21.statusId == 32 &&
                          !var29.canAffectLevitatingCreature(27863)) {
                          var25 = 0;
                        }
                        var26 = new DamageEffect(new CreatureRef(var21), var22 != 0, var24, var23, var25);
                        param1.addLast(var26, true);
                      }
                    }
                  }
                }
              }
            }
          } else {
            var12_ref_wia = param2.tiles[var7][var8];
            var13_ref_aga = var12_ref_wia.occupant;
            if (var13_ref_aga == null) {
              return;
            }
            var14 = 0;
            var15 = var9;
            var16 = 1;
            if (var29.field_p != 4) {
              if (var12_ref_wia.terrain == 18) {
                var15 = 0;
              }
              var16 = ArchiveDiskCacheWorkerState.field_b[var28_ref.field_c][var13_ref_aga.field_o.field_k.field_b];
              if (var16 == 2) {
                var15 = var15 << 1;
              } else {
                if (var16 == 0) {
                  var15 = var15 >> 1;
                }
              }
            }
            if (var15 > 0) {
              param2.field_T.field_f[var5.ownerIndex] = param2.field_T.field_f[var5.ownerIndex] + var15;
              param2.field_T.field_b[var13_ref_aga.ownerIndex] = param2.field_T.field_b[var13_ref_aga.ownerIndex] + var15;
              param2.field_T.field_n[var5.ownerIndex] = param2.field_T.field_n[var5.ownerIndex] + var15;
              param2.field_T.field_g[var13_ref_aga.ownerIndex] = param2.field_T.field_g[var13_ref_aga.ownerIndex] + 1;
              param2.field_T.field_y[var5.ownerIndex] = param2.field_T.field_y[var5.ownerIndex] + 1;
            } else {
              stackIn_25_0 = param2.field_T.field_F;
              stackIn_25_1 = var5.ownerIndex;
              stackIn_25_2 = param2.field_T.field_F[var5.ownerIndex];
              if (var15 <= var13_ref_aga.field_t - var13_ref_aga.hp) {
                stackIn_26_3 = var15;
              } else {
                stackIn_26_3 = -var13_ref_aga.hp + var13_ref_aga.field_t;
              }
              stackIn_25_0[stackIn_25_1] = stackIn_25_2 - stackIn_26_3;
              if (var13_ref_aga.ownerIndex != var5.ownerIndex) {
                param2.field_T.field_j[var13_ref_aga.ownerIndex] = true;
              }
            }
            if (-var15 + var13_ref_aga.hp <= 0) {
              param2.field_T.field_w[var5.ownerIndex] = param2.field_T.field_w[var5.ownerIndex] + 1;
              if (20 == var5.field_o.field_b &&
                var13_ref_aga.field_o.field_b == 3) {
                param2.field_T.field_x[var5.ownerIndex] = true;
              }
            }
            if (53 == var5.statusId) {
              var11++;
            }
            var17_ref_iv = new DamageEffect(new CreatureRef(var13_ref_aga), var14 != 0, var16, var15, var29.field_u);
            param1.addLast(var17_ref_iv, true);
          }
          if (var11 >= 3) {
            param2.field_T.field_d[var5.ownerIndex] = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_134_0 = var4;
          stackIn_134_1 = new StringBuilder().append("hia.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_135_2 = "null";
          } else {
            stackIn_135_2 = "{...}";
          }
          stackIn_137_1 = ((StringBuilder) (Object) stackIn_134_1).append(stackIn_135_2).append(',');
          if (param2 == null) {
            stackIn_138_2 = "null";
          } else {
            stackIn_138_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_134_0), ((StringBuilder) (Object) stackIn_137_1).append(stackIn_138_2).append(')').toString());
        }
    }

    final void writeOrderPayload(int param0, PacketBuffer param1) {
        try {
          int var3_int = 84 / ((61 - param0) / 53);
          param1.writeByte(this.field_j | this.field_k << 3, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hia.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void updateBattleTurnControlLabel(byte param0) {
        int var2;
        byte[] var3;
        var2 = BachelorFridge.field_y;
        if (((BattleScreenBase) ((Object) ActiveBattleScreenState.field_c)).field_a) {
          if ((ActiveBattleScreenState.field_c.field_h.field_f & 1 << ActiveBattleScreenState.field_c.field_n) == 0) {
            if (0 != ActiveBattleScreenState.field_c.field_h.field_f) {
              ArenaBoardLayout.field_k[12] = IterableNodeHashTable.field_g;
            } else {
              if ((1 << ActiveBattleScreenState.field_c.field_h.playerCount) - 1 == (1 << ActiveBattleScreenState.field_c.field_n | ActiveBattleScreenState.field_c.field_V)) {
                ArenaBoardLayout.field_k[12] = ShapeRasterizerOperator.field_m;
              } else {
                ArenaBoardLayout.field_k[12] = IntrusiveDequeCursor.field_b;
              }
            }
          } else {
            ArenaBoardLayout.field_k[12] = BoxShadowSpriteState.field_b;
          }
        } else {
          if (0 == (1 << ActiveBattleScreenState.field_c.field_n & ActiveBattleScreenState.field_c.field_h.field_f)) {
            if (ActiveBattleScreenState.field_c.field_h.field_f != 0) {
              ArenaBoardLayout.field_k[12] = EliminateBattleTeamChange.field_o;
            } else {
              if ((1 << ActiveBattleScreenState.field_c.field_h.playerCount) - 1 == (1 << ActiveBattleScreenState.field_c.field_n | ActiveBattleScreenState.field_c.field_V)) {
                ArenaBoardLayout.field_k[12] = MissileLaunchTileReveal.field_k;
              } else {
                ArenaBoardLayout.field_k[12] = TileFlameBorderAnimation.field_g;
              }
            }
          } else {
            ArenaBoardLayout.field_k[12] = IncomingSpecial.field_q;
          }
        }
        if (param0 > -99) {
          var3 = (byte[]) null;
          AttackOrder.decodeSpriteSheetBuffers(101, (byte[]) null);
        }
    }

    static {
        field_i = "<%0> cannot join; the game has started.";
    }
}
