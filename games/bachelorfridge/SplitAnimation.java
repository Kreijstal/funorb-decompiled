/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SplitAnimation extends EventAnimation {
    private SplitEvent field_y;
    static FullscreenNoticeType field_x;
    static FirstDecodedSpriteFactory field_w;
    static int field_v;

    private final void checkSplitAnimationGuard(boolean param0) {
        if (param0) {
          this.isFinished((byte) 26);
        }
    }

    SplitAnimation(BattleScreen param0, SplitEvent param1) {
        super(param0, param1);
        try {
          this.field_y = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tma.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void applySplitEffects(int param0) {
        int var5 = BachelorFridge.field_y;
        BattleCreature var2 = this.field_y.creature.resolveCreature(116, this.screen.field_h);
        if (var2.isDown(105)) {
          return;
        }
        this.screen.splitCreatureActor(21915, this.screen.getCreatureActor(var2, -23990));
        EventEffect var3 = (EventEffect) (this.field_y.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(88, this.field_y.moveId);
        int var4 = 96 / ((param0 + 68) / 50);
        while (var3 != null) {
          var3.apply(var2, this.screen.field_h, 12);
          var3 = (EventEffect) (this.field_y.effects.nextForward(0));
        }
    }

    public static void resetStaticState(boolean param0) {
        field_w = null;
        if (param0) {
          field_v = -47;
          field_x = null;
          return;
        }
        field_x = null;
    }

    final boolean isFinished(byte param0) {
        if (this.field_y.field_p) {
          return true;
        }
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (0 > fieldTemp$0) {
          int var2 = 97 / ((param0 - 71) / 47);
          this.checkSplitAnimationGuard(false);
          return true;
        }
        if (this.field_l == 25) {
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 70);
          this.applySplitEffects(-18);
          return false;
        }
        return false;
    }

    final static void setSoftwareRasterRows(int[][] param0, int param1) {
        try {
          if (param1 != -5) {
            field_x = (FullscreenNoticeType) null;
          }
          ShapeRasterState.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tma.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static BattleUpdate decodeBattleUpdateByType(PacketBuffer param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        BattleUpdate stackIn_6_0 = null;
        BattleUpdate stackIn_10_0 = null;
        BattleUpdate stackIn_14_0 = null;
        BattleUpdate stackIn_17_0 = null;
        BattleUpdate stackIn_20_0 = null;
        BattleUpdate stackIn_23_0 = null;
        BattleUpdate stackIn_26_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param0.readUnsignedByte(16711935);
          if (255 == var2_int) {
            return null;
          }
          if (var2_int == 2) {
            stackIn_6_0 = FirstBattleTutorialLesson.decodeMoveEvent(param0, param1 ^ -276);
            return stackIn_6_0;
          }
          if (var2_int == 1) {
            stackIn_10_0 = BrickPatternOperator.decodeTypedAttackEvent(param0, 104);
            return stackIn_10_0;
          }
          if (var2_int == 4) {
            stackIn_14_0 = TargetedAttackAnimation.decodeSpecialBattleEvent(param0, (byte) 119);
            return stackIn_14_0;
          }
          if (param1 != -50) {
            stackIn_17_0 = (BattleUpdate) null;
            return stackIn_17_0;
          }
          if (var2_int == 5) {
            stackIn_20_0 = MagnifierHoverSpriteState.decodeEffectBatch(29428, param0);
            return stackIn_20_0;
          }
          if (var2_int == 6) {
            stackIn_23_0 = SplitSpecial.decodeBoardChangeBatch((byte) -121, param0);
            return stackIn_23_0;
          }
          if (var2_int != 7) {
            throw new IllegalStateException("Invalid move category");
          }
          stackIn_26_0 = DirectByteStorage.decodeMatchResultBattleUpdate(param0, (byte) -19);
          return stackIn_26_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_30_0 = var2;
          stackIn_30_1 = new StringBuilder().append("tma.F(");
          if (param0 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_x = new FullscreenNoticeType();
        field_w = new FirstDecodedSpriteFactory();
    }
}
