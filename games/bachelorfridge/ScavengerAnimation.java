/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScavengerAnimation extends EventAnimation {
    private ScavengerEvent field_v;
    static Sprite field_w;

    final boolean isFinished(byte param0) {
        CreatureActor var2 = this.field_v.creature.resolveCreatureView(-27449, this.screen);
        int var3 = 61 / ((param0 - 71) / 47);
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (0 <= fieldTemp$0) {
          if (this.field_l == 25) {
            this.applyScavengerBattleEvents((byte) 94);
          }
          if (this.field_l != 45) {
            return false;
          }
          var2.playAnimation(-1, 20);
          PizzaArenaTheme.playAngryCreatureVoice(49, var2.field_s.field_o.field_e);
          return false;
        }
        this.checkScavengerAnimationGuard(107);
        return true;
    }

    private final void checkScavengerAnimationGuard(int param0) {
        if (param0 <= 57) {
          field_w = (Sprite) null;
        }
    }

    private final void applyScavengerBattleEvents(byte param0) {
        EventEffect var3 = null;
        int var4 = BachelorFridge.field_y;
        BattleCreature var2 = this.field_v.creature.resolveCreature(73, this.screen.field_h);
        EventEffect var3Lifetime1;
        if (var2.isDown(82)) {
          return;
        }
        if (param0 != 94) {
          this.isFinished((byte) 60);
        } else {
          var3 = (EventEffect) (this.field_v.effects.beginForward((byte) 90));
          CreaturePartAnimationReference.findMoveDefinitionById(99, this.field_v.moveId);
          while (var3 != null) {
            var3.apply(var2, this.screen.field_h, 12);
            var3 = (EventEffect) (this.field_v.effects.nextForward(0));
          }
          return;
        }
        var3Lifetime1 = (EventEffect) (this.field_v.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(99, this.field_v.moveId);
        while (var3Lifetime1 != null) {
          var3Lifetime1.apply(var2, this.screen.field_h, 12);
          var3Lifetime1 = (EventEffect) (this.field_v.effects.nextForward(0));
        }
    }

    ScavengerAnimation(BattleScreen param0, ScavengerEvent param1) {
        super(param0, param1);
        try {
          this.field_v = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "eja.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void fillUnclippedCircleWithBorder(byte param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        int var17 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int[] var27 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int[] var31 = null;
        int[] var32 = null;
        int[] var35 = null;
        int stackIn_22_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var20Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        var25 = BachelorFridge.field_y;
        try {
          if (param0 != -60) {
            field_w = (Sprite) null;
          }
          DreamsAnimation.ensureRasterScratchCapacity(true, param1);
          var7_int = 0;
          var8 = -param2 + param1;
          if (var8 < 0) {
            var8 = 0;
          }
          var9 = param1;
          var10 = -param1;
          var11 = var8;
          var12 = -var8;
          var13 = -1;
          var14 = -1;
          var35 = ShapeRasterState.field_b[param3];
          var16 = param6 - var8;
          TargetedAttackEvent.fillRasterSpan(param4, param6 - param1, var35, param0 + 67, var16);
          var17 = param6 + var8;
          TargetedAttackEvent.fillRasterSpan(param5, var16, var35, 7, var17);
          TargetedAttackEvent.fillRasterSpan(param4, var17, var35, param0 ^ -61, param1 + param6);
          while (var9 > var7_int) {
            var13 += 2;
            var14 += 2;
            var12 = var12 + var14;
            var10 = var10 + var13;
            if (0 <= var12 &&
              var11 >= 1) {
              FridgeFoodItem.field_l[var11] = var7_int;
              var11--;
              var12 = var12 - (var11 << 1);
            }
            var7_int++;
            if (var10 >= 0) {
              var9--;
              var10 = var10 - (var9 << 1);
              if (var8 > var9) {
                var29 = ShapeRasterState.field_b[param3 + var9];
                var30 = ShapeRasterState.field_b[-var9 + param3];
                var20 = FridgeFoodItem.field_l[var9];
                var21 = param6 + var7_int;
                var22 = -var7_int + param6;
                var23 = var20 + param6;
                var24 = -var20 + param6;
                TargetedAttackEvent.fillRasterSpan(param4, var22, var29, param0 ^ -61, var24);
                TargetedAttackEvent.fillRasterSpan(param5, var24, var29, 7, var23);
                TargetedAttackEvent.fillRasterSpan(param4, var23, var29, 7, var21);
                TargetedAttackEvent.fillRasterSpan(param4, var22, var30, 7, var24);
                TargetedAttackEvent.fillRasterSpan(param5, var24, var30, 7, var23);
                TargetedAttackEvent.fillRasterSpan(param4, var23, var30, 7, var21);
              } else {
                var27 = ShapeRasterState.field_b[param3 + var9];
                var28 = ShapeRasterState.field_b[-var9 + param3];
                var20 = var7_int + param6;
                var21 = param6 - var7_int;
                TargetedAttackEvent.fillRasterSpan(param4, var21, var27, 7, var20);
                TargetedAttackEvent.fillRasterSpan(param4, var21, var28, 7, var20);
              }
            }
            var31 = ShapeRasterState.field_b[var7_int + param3];
            var32 = ShapeRasterState.field_b[-var7_int + param3];
            var20Lifetime1 = param6 + var9;
            var21Lifetime1 = -var9 + param6;
            if (var7_int >= var8) {
              TargetedAttackEvent.fillRasterSpan(param4, var21Lifetime1, var31, param0 ^ -61, var20Lifetime1);
              TargetedAttackEvent.fillRasterSpan(param4, var21Lifetime1, var32, 7, var20Lifetime1);
              continue;
            }
            if (var11 < var7_int) {
              stackIn_22_0 = FridgeFoodItem.field_l[var7_int];
            } else {
              stackIn_22_0 = var11;
            }
            var22Lifetime1 = stackIn_22_0;
            var23Lifetime1 = var22Lifetime1 + param6;
            var24Lifetime1 = -var22Lifetime1 + param6;
            TargetedAttackEvent.fillRasterSpan(param4, var21Lifetime1, var31, param0 + 67, var24Lifetime1);
            TargetedAttackEvent.fillRasterSpan(param5, var24Lifetime1, var31, param0 + 67, var23Lifetime1);
            TargetedAttackEvent.fillRasterSpan(param4, var23Lifetime1, var31, 7, var20Lifetime1);
            TargetedAttackEvent.fillRasterSpan(param4, var21Lifetime1, var32, param0 + 67, var24Lifetime1);
            TargetedAttackEvent.fillRasterSpan(param5, var24Lifetime1, var32, 7, var23Lifetime1);
            TargetedAttackEvent.fillRasterSpan(param4, var23Lifetime1, var32, 7, var20Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var7), "eja.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 < 94) {
          field_w = (Sprite) null;
          field_w = null;
          return;
        }
        field_w = null;
    }

    static {
    }
}
