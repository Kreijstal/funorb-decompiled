/*
 * Decompiled by CFR-JS 0.4.0.
 */
class CreatureAttackAnimation extends AnimationNode {
    BattleScreen field_l;
    static String field_m;
    AttackEvent field_k;
    static int field_n;
    int field_j;

    final void applyAttackVisualEffects(byte param0) {
        int var7 = 0;
        int stackIn_97_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        BattleCreature var3 = null;
        Object var4 = null;
        EventEffect var4_ref = null;
        Object var5 = null;
        BasicMoveDefinition var5_ref = null;
        int var6 = 0;
        BoardTile var8 = null;
        int var8_int = 0;
        FloatingTileNumberEffect var9 = null;
        int var10 = 0;
        TileEffect var11 = null;
        CreatureHitFlashAnimation var11_ref = null;
        RisingStatusIconEffect var11_ref2 = null;
        int var11_int = 0;
        CreatureActor var12 = null;
        GreenTileParticleEffect var13 = null;
        int var14 = 0;
        DamageTileEffect var15 = null;
        BattleCreature var16 = null;
        AnimationNode var17 = null;
        CreatureActor var18 = null;
        BattleCreature var19 = null;
        CreatureActor var20 = null;
        DamageTileEffect var21 = null;
        int var6Lifetime1;
        var4 = null;
        var5 = null;
        var14 = BachelorFridge.field_y;
        try {
          var2_int = -128 / ((-44 - param0) / 40);
          if (!this.field_k.field_r &&
            !this.field_k.field_n) {
            var3 = this.field_k.creature.resolveCreature(67, this.field_l.field_h);
            if (var3.isDown(87)) {
              return;
            }
            var4_ref = (EventEffect) (this.field_k.field_o.beginForward((byte) 90));
            var5_ref = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(106, this.field_k.moveId));
            var6 = 0;
            while (var4_ref != null) {
              boolean decompiledFrameRemainder0 = true;
              if (!(var4_ref instanceof DamageEffect)) {
                if (var4_ref instanceof DamageTileEffect) {
                  var15 = (DamageTileEffect) (var4_ref);
                  var21 = var15;
                  var8 = this.field_l.field_h.tiles[var15.field_i][var15.field_l];
                  var9 = new FloatingTileNumberEffect(this.field_l, var21.field_i, var21.field_l, var21.field_f);
                  ((TileEffect) ((Object) var9)).attachTileEffect(0);
                  stackIn_97_0 = (var8.terrain != 28) ? 0 : 1;
                  var10 = stackIn_97_0;
                  if (var10 != 0 &&
                    var8.field_h <= var21.field_f) {
                    var11 = (TileEffect) ((Object) new TileDamageParticleCloud(this.field_l, var21, var3));
                    var11.field_b = ((TileEffect) ((Object) var9)).field_b;
                    ((TileEffect) ((Object) var9)).field_b = var11;
                  } else {
                    var21.apply(var3, this.field_l.field_h, 12);
                  }
                } else {
                  if (var4_ref instanceof ClearTileFlagEffect) {
                    ((ClearTileFlagEffect) (var4_ref)).apply(var3, this.field_l.field_h, 12);
                  } else {
                    if (var4_ref instanceof ChangeAllCreaturesHealthEffect) {
                      for (var7 = 0; this.field_l.field_h.width > var7; var7++) {
                        for (var8_int = 0; this.field_l.field_h.height > var8_int; var8_int++) {
                          var19 = this.field_l.field_h.tiles[var7][var8_int].occupant;
                          if (var19 != null) {
                            var20 = new CreatureRef(var19).resolveCreatureView(-27449, this.field_l);
                            this.addChild(27799, new DamagePopupAnimation(this.field_l, var20, var4_ref.field_f));
                          }
                        }
                      }
                      this.field_l.field_s.shakeBoardOrigin(-1907, 20);
                      ((ChangeAllCreaturesHealthEffect) (var4_ref)).apply(var3, this.field_l.field_h, 12);
                    } else {
                      if (var4_ref instanceof SetTileTerrainEffect) {
                        ((SetTileTerrainEffect) (var4_ref)).apply(var3, this.field_l.field_h, 12);
                      }
                    }
                  }
                }
              } else {
                var16 = var4_ref.target.resolveCreature(54, this.field_l.field_h);
                if (var16.hasStatus(13, (byte) 104)) {
                  var3.applyDamageAndRecordSource(5, var16, (byte) 2);
                  this.addChild(27799, new DamagePopupAnimation(this.field_l, this.field_k.creature.resolveCreatureView(-27449, this.field_l), 5));
                }
                var8_int = this.field_k.field_q;
                if (this instanceof TargetedAttackAnimation) {
                  var8_int = MouseInputHandler.getDominantDirectionBetweenCreatures(var16, var3, (byte) 104);
                }
                var17 = ((DamageEffect) (var4_ref)).applyDamageToCreatureView(this.field_k.creature.resolveCreatureView(-27449, this.field_l), this.field_l, false, var8_int);
                if (var17 != null) {
                  this.addChild(27799, var17);
                }
                var18 = var4_ref.target.resolveCreatureView(-27449, this.field_l);
                if (this.field_k.moveId != 61) {
                  if (this.field_k.moveId != 62) {
                    if (this.field_k.moveId != 63) {
                      var18.playAnimation(-1, 6);
                    } else {
                      var18.playAnimation(-1, 7);
                    }
                  } else {
                    var18.playAnimation(-1, 7);
                  }
                } else {
                  var18.playAnimation(-1, 7);
                }
                if (!((DamageEffect) (var4_ref)).field_j) {
                  if (0 >= var4_ref.field_f) {
                    if (var5_ref.field_p != 4 ||
                      var4_ref.field_f != 0) {
                      this.addChild(27799, new DamagePopupAnimation(this.field_l, var18, var4_ref.field_f));
                    }
                  } else {
                    this.addChild(27799, new DamagePopupAnimation(this.field_l, var18, var4_ref.field_f));
                    var11_ref = new CreatureHitFlashAnimation(this.field_l, var18.field_s.tileX, var18.field_s.tileY, var18.field_f);
                    ((TileEffect) ((Object) var11_ref)).attachTileEffect(0);
                  }
                } else {
                  var18.queueFloatingCreatureText(16777215, 106, RestoreBaseTileFlags.field_n);
                  if (var5_ref.field_p != 4 ||
                    0 != var4_ref.field_f) {
                    this.addChild(27799, new DamagePopupAnimation(this.field_l, var18, var4_ref.field_f));
                  }
                }
                if (0 != var5_ref.field_u &&
                  15 != var5_ref.field_u &&
                  var5_ref.field_u != 45 &&
                  var5_ref.field_u != 46 &&
                  23 != var5_ref.field_u &&
                  var5_ref.field_u != 20 && (var18.field_s.statusId != 32 ||
                  var5_ref.canAffectLevitatingCreature(27863))) {
                  if (!var18.field_s.isCarryingFlag((byte) 85)) {
                    var18.queueFloatingCreatureText(24831, 14, CreatureStatusEffectEntry.field_g[var5_ref.field_u]);
                    if (LobbyActionMenu.field_zb[var5_ref.field_u].field_i != -1 &&
                      var5_ref.field_u != 9) {
                      var11_ref2 = new RisingStatusIconEffect(this.field_l, var18.field_s.tileX, var18.field_s.tileY, LobbyActionMenu.field_zb[var5_ref.field_u].field_i);
                      ((TileEffect) ((Object) var11_ref2)).attachTileEffect(0);
                    }
                  } else {
                    var18.queueFloatingCreatureText(24831, 87, ClamsAnimation.field_A);
                  }
                }
                var6Lifetime1 = var4_ref.field_f;
                HoveringStatusVisual.playCreatureSoundVariant(1220394217, var16.field_o.field_e);
                var11_int = ((BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(112, this.field_k.moveId))).field_s;
                if (this.field_k.field_p == 31) {
                  var11_int = 0;
                }
                if ((this.field_k.moveId != 68 &&
                  this.field_k.moveId != 69 &&
                  70 != this.field_k.moveId) &&
                  (decompiledFrameRemainder0 = (var11_int != 0))) {
                  var3.applyDamageAndRecordSource(var11_int, var3, (byte) 2);
                  if (this.field_k.creature.resolveCreatureView(-27449, this.field_l) != null) {
                    this.field_k.creature.resolveCreatureView(-27449, this.field_l).queueFloatingCreatureText(65280, 121, Integer.toString(-var11_int));
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    var4_ref = (EventEffect) (this.field_k.field_o.nextForward(0));
                    continue;
                  }
                }
                if (decompiledFrameRemainder0) {
                  var3.applyDamageAndRecordSource(-var6Lifetime1, var3, (byte) 2);
                  if (null != this.field_k.creature.resolveCreatureView(-27449, this.field_l) &&
                    var6Lifetime1 != 0) {
                    var12 = this.field_k.creature.resolveCreatureView(-27449, this.field_l);
                    this.field_k.creature.resolveCreatureView(-27449, this.field_l).queueFloatingCreatureText(65280, 9, Integer.toString(var6Lifetime1));
                    var13 = new GreenTileParticleEffect(this.field_l, var12.field_s.tileX, var12.field_s.tileY);
                    ((TileEffect) ((Object) var13)).attachTileEffect(0);
                  }
                }
              }
              var4_ref = (EventEffect) (this.field_k.field_o.nextForward(0));
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "mv.H(" + param0 + ')');
        }
    }

    void finishAttackAnimation(int param0) {
        if (param0 <= 16) {
          return;
        }
        BattleCreature var2 = this.field_k.creature.resolveCreature(44, this.field_l.field_h);
        if (var2.isDown(-85)) {
          return;
        }
        try {
          this.field_k.creature.resolveCreatureView(-27449, this.field_l).restoreCreatureRestingPose(false);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mv.B(" + param0 + ')');
        }
    }

    boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        BattleCreature var4 = null;
        CreatureActor var5 = null;
        int var6 = 0;
        int var7 = 0;
        Object var8 = null;
        BasicMoveDefinition var8_ref = null;
        var8 = null;
        var7 = BachelorFridge.field_y;
        try {
          var3 = 14 % ((71 - param0) / 47);
          var8_ref = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(88, this.field_k.moveId));
          var4 = this.field_k.creature.resolveCreature(72, this.field_l.field_h);
          var5 = this.field_k.creature.resolveCreatureView(-27449, this.field_l);
          this.field_l.field_s.centerBoardOnTile((byte) -57, var4.tileY, var4.tileX);
          var6 = LobbyRosterPanel.getCreatureSoundDuration(var8_ref.field_n, -26684) + 12;
          if (var6 >= 100) {
            var6 = 99;
          }
          fieldTemp$0 = this.field_j - 1;
          this.field_j = this.field_j - 1;
          if (fieldTemp$0 < 0) {
            this.finishAttackAnimation(30);
            return true;
          }
          if (var6 == this.field_j) {
            CreatureProfileDialog.playMoveSound(var8_ref.field_n, -101);
          }
          if (this.field_j == 25 &&
            !this.field_k.isAttackAnimationComplete((byte) -70)) {
            this.applyAttackVisualEffects((byte) -111);
          }
          if (this.field_j == 25 &&
            !this.field_k.isAttackAnimationComplete((byte) -73)) {
            this.highlightAttackArea(87);
          }
          if (15 == this.field_j &&
            !this.field_k.isAttackAnimationComplete((byte) -112) &&
            4 == var8_ref.field_r) {
            this.field_l.field_fb.addLast(new GreenCreatureParticleBurst(this.field_l, var5), true);
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_j == 35 &&
            !this.field_k.isAttackAnimationComplete((byte) -81)) {
            if (this.field_k.moveId != 31 &&
              this.field_k.moveId != 32 &&
              this.field_k.moveId != 33) {
              if (var8_ref.field_r == 6) {
                this.field_l.field_fb.addLast(new DirectionalCreatureParticleBurst(this.field_l, var5, this.field_k.field_q), true);
              } else {
                if (var8_ref.field_r == 8) {
                  this.field_l.field_fb.addLast(new DirectionalCreatureParticleTrail(this.field_l, var5, this.field_k.field_q, 2), true);
                } else {
                  if ((var8_ref.field_r == 7)) {
                    this.field_l.field_fb.addLast(new DirectionalCreatureSpriteReveal(this.field_l, var5, this.field_k.field_q), true);
                  }
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_l.field_fb.addLast(new DirectionalCreatureParticleSweep(this.field_l, var5, this.field_k.field_q, this.field_k.field_p), true);
            }
          }
          if (this.field_j < 25 &&
            !this.field_k.isAttackAnimationComplete((byte) -53)) {
            this.restoreTargetRestingPoses(-32);
          }
          if (50 == this.field_j) {
            if (this.field_k.isAttackAnimationComplete((byte) -120)) {
              return false;
            }
            var5.playAnimation(-1, var8_ref.field_o);
            PizzaArenaTheme.playAngryCreatureVoice(49, var5.field_s.field_o.field_e);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "mv.A(" + param0 + ')');
        }
    }

    void restoreTargetRestingPoses(int param0) {
        EventEffect var2 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        CreatureActor var3 = null;
        var4 = BachelorFridge.field_y;
        try {
          if (~this.field_k.field_p == param0) {
            return;
          }
          var2 = (EventEffect) (this.field_k.field_o.beginForward((byte) 90));
          while (var2 != null) {
            if (var2 instanceof DamageEffect) {
              var3 = var2.target.resolveCreatureView(-27449, this.field_l);
              if (var3.field_f.field_u.field_e) {
                var3.restoreCreatureRestingPose(false);
              }
            }
            var2 = (EventEffect) (this.field_k.field_o.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "mv.I(" + param0 + ')');
        }
    }

    final void highlightAttackArea(int param0) {
        int var12 = 0;
        int var13 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        BattleCreature var3 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var14 = 0;
        int var15 = 0;
        Object var16 = null;
        int var17 = 0;
        BattleState var19 = null;
        int[][] var22 = null;
        var17 = BachelorFridge.field_y;
        try {
          CreaturePartAnimationReference.findMoveDefinitionById(91, this.field_k.moveId);
          var19 = this.field_l.field_h;
          var3 = this.field_k.creature.resolveCreature(84, this.field_l.field_h);
          var22 = BoardTileDropAnimation.buildMoveAreaMask(1, var3.getAttackShape(124, this.field_k.moveId), this.field_k.field_q);
          var5 = var3.tileX;
          var6 = var3.tileY;
          if (this.field_k.field_q == 2) {
            var5 = var5 - this.field_k.field_p;
          } else {
            if (4 != this.field_k.field_q) {
              if (1 == this.field_k.field_q) {
                var6 = var6 - this.field_k.field_p;
              } else {
                if (this.field_k.field_q == 3) {
                  var6 = var6 + this.field_k.field_p;
                }
              }
            } else {
              var5 = var5 + this.field_k.field_p;
            }
          }
          if (31 == this.field_k.field_p) {
            var22[8][8] = 1;
          }
          var7 = 17;
          var8 = 17;
          var9 = -1 + var7 >> 1;
          var11 = -31 / ((param0 - 27) / 42);
          var10 = -1 + var8 >> 1;
          for (var12 = 0; var7 > var12; var12++) {
            for (var13 = 0; var8 > var13; var13++) {
              if (1 == var22[var12][var13]) {
                var14 = var12 - (var9 - var5);
                var15 = var6 + var13 - var10;
                if (var14 >= 0 &&
                  var14 < var19.width &&
                  var15 >= 0 &&
                  var19.height > var15 &&
                  this.field_l.field_h.tiles[var14][var15].isTraversableTerrain(-88)) {
                  var16 = null;
                  if (this.field_k.moveId != 61 &&
                    62 != this.field_k.moveId &&
                    63 != this.field_k.moveId) {
                    if (this.field_k.moveId != 24 &&
                      this.field_k.moveId != 25 &&
                      this.field_k.moveId != 26) {
                      if (this.field_l.field_h.tiles[var14][var15].occupant == null) {
                        var16 = new ColoredTilePulseEffect(this.field_l, var14, var15, 16711680);
                      }
                    } else {
                      var16 = null;
                    }
                  } else {
                    var16 = new GreenTileParticleEffect(this.field_l, var14, var15);
                  }
                  if (var16 != null) {
                    ((TileEffect) (var16)).attachTileEffect(0);
                  }
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "mv.F(" + param0 + ')');
        }
    }

    public static void clearCreatureAttackSharedText(byte param0) {
        try {
          field_m = null;
          if (param0 <= 0) {
            field_m = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mv.G(" + param0 + ')');
        }
    }

    CreatureAttackAnimation(BattleScreen param0, AttackEvent param1) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        RuntimeException stackIn_28_0 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        CreatureActor var4 = null;
        BasicMoveDefinition var6 = null;
        try {
          this.field_k = param1;
          this.field_l = param0;
          var6 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-91, this.field_k.moveId));
          var4 = this.field_k.creature.resolveCreatureView(-27449, this.field_l);
          if (var6.field_p != 2 &&
            var6.field_p != 3) {
            this.addChild(27799, new ActorAnimation(this.field_l, var4));
          }
          if (!var4.field_s.isDown(-120)) {
            this.field_j = 100;
            if (this.field_k.field_s) {
              var4.queueFloatingCreatureText(16777152, 72, NetworkArchiveRequest.field_w);
            } else {
              if (!this.field_k.field_r) {
                if (!this.field_k.field_n) {
                  var4.queueFloatingCreatureText(12648384, 43, var6.getMoveName((byte) 37));
                  this.field_j = 100;
                  var4.field_s.applyMoveCooldown(this.field_k.moveId, (byte) -120);
                } else {
                  var4.queueFloatingCreatureText(16761024, 84, PerlinNoiseOperator.field_o);
                }
              } else {
                var4.queueFloatingCreatureText(16777152, 41, BattleSoundAndDisarmState.field_c);
              }
            }
          }
          if (this.field_k.field_q != 0) {
            var4.field_s.field_s = this.field_k.field_q;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("mv.<init>(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_27_0 = stackIn_23_0;
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param1 == null) {
            stackIn_28_0 = stackIn_27_0;
            stackIn_28_2 = "null";
          } else {
            stackIn_28_0 = stackIn_23_0;
            stackIn_28_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    static {
        field_m = "Create unrated game";
    }
}
