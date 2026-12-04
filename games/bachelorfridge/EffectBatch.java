/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EffectBatch extends BattleUpdate {
    static LobbyGameRosterEntry field_n;
    IntrusiveDeque field_m;
    static Sprite[] field_k;
    static UiComponent field_l;

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        EffectBatchAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new EffectBatchAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("rv.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void appendBattleEffect(boolean param0, EventEffect param1) {
        try {
          this.field_m.addLast(param1, param0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rv.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void fillAndOutlineClippedEllipse(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var8 = 15 % ((-53 - param3) / 36);
        if (param2 == param4) {
          WhirlpoolDigest.fillBorderedCircle(param4, param7, param5, param0, param1, param6, 512);
          return;
        }
        if (param7 - param4 < DualLinkNode.field_l) {
          ColorRowCache.fillClippedBorderedEllipse(param0, param1, (byte) -95, param2, param6, param5, param7, param4);
          return;
        }
        if (SnowAnimation.field_x < param4 + param7) {
          ColorRowCache.fillClippedBorderedEllipse(param0, param1, (byte) -95, param2, param6, param5, param7, param4);
          return;
        }
        if (param5 - param2 < SpriteTileOperator.field_q) {
          ColorRowCache.fillClippedBorderedEllipse(param0, param1, (byte) -95, param2, param6, param5, param7, param4);
          return;
        }
        if (param2 + param5 > GreenCreatureParticleBurst.field_n) {
          ColorRowCache.fillClippedBorderedEllipse(param0, param1, (byte) -95, param2, param6, param5, param7, param4);
          return;
        }
        SnowAnimation.fillInBoundsBorderedEllipse(true, param4, param1, param6, param5, param2, param0, param7);
    }

    final void apply(BattleState param0, boolean param1) {
        int var4 = 0;
        EventEffect var5 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = BachelorFridge.field_y;
        try {
          if (param1) {
            EffectBatch.fillAndOutlineClippedEllipse(120, 93, 90, -30, -60, 118, -97, -20);
          }
          var5 = (EventEffect) (this.field_m.beginForward((byte) 90));
          while (var5 != null) {
            var5.apply((BattleCreature) null, param0, 12);
            var5 = (EventEffect) (this.field_m.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("rv.K(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_k = null;
        if (param0 != -4) {
          return;
        }
        field_l = null;
        field_n = null;
    }

    EffectBatch(PacketBuffer param0) {
        super(5);
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        try {
          this.field_m = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              return;
            }
            var3 = param0.readUnsignedByte(16711935);
            if (var3 == 1) {
              this.field_m.addLast(TextureShape.decodeChangeHealthAndStatusEffect(-44, param0), true);
              continue;
            }
            if (var3 == 2) {
              this.field_m.addLast(StartupArchiveState.decodeCreatureStatOrHealthEffect(param0, 95), true);
              continue;
            }
            if (var3 == 3) {
              this.field_m.addLast(BananarangSpecial.decodeClearCreatureStatusEffect(16866, param0), true);
              continue;
            }
            if (var3 == 4) {
              this.field_m.addLast(LobbyGameRosterEntry.decodeCreaturePoseEffect(param0, -7), true);
              continue;
            }
            if (5 == var3) {
              this.field_m.addLast(TextureOperator.decodeSetMoveSlotCooldownEffect(false, param0), true);
              continue;
            }
            if (var3 == 6) {
              this.field_m.addLast(DualLinkNode.decodeRemoveDefeatedCreatureEffect(param0, -4479), true);
              continue;
            }
            if (var3 != 7) {
              throw new RuntimeException();
            }
            this.field_m.addLast(ClamsEvent.decodeClearPendingPetAttackEffect(-1547040176, param0), true);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("rv.<init>(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final void write(PacketBuffer param0, int param1) {
        EventEffect var3 = null;
        int var4 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var4 = BachelorFridge.field_y;
        try {
          param0.writeByte(this.field_m.countWithOffset(0), 0);
          if (param1 != -9) {
            return;
          }
          var3 = (EventEffect) (this.field_m.beginForward((byte) 90));
          while (var3 != null) {
            if (!(var3 instanceof ChangeHealthAndStatusEffect)) {
              if (!(var3 instanceof ChangeCreatureStatOrHealthEffect)) {
                if (var3 instanceof ClearCreatureStatusEffect) {
                  param0.writeByte(3, 0);
                } else {
                  if (!(var3 instanceof CreaturePoseEffect)) {
                    if (var3 instanceof SetMoveSlotCooldownEffect) {
                      param0.writeByte(5, 0);
                    } else {
                      if (var3 instanceof RemoveDefeatedCreatureEffect) {
                        param0.writeByte(6, param1 ^ -9);
                      } else {
                        if (!(var3 instanceof ClearPendingPetAttackEffect)) {
                          throw new RuntimeException();
                        }
                        param0.writeByte(7, 0);
                      }
                    }
                  } else {
                    param0.writeByte(4, 0);
                  }
                }
              } else {
                param0.writeByte(2, param1 ^ -9);
              }
            } else {
              param0.writeByte(1, 0);
            }
            var3.write(param0, (byte) -56);
            var3 = (EventEffect) (this.field_m.nextForward(param1 ^ -9));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_24_0 = var3_ref;
          stackIn_24_1 = new StringBuilder().append("rv.O(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    public EffectBatch() {
        super(5);
        this.field_m = new IntrusiveDeque();
    }

    static {
    }
}
