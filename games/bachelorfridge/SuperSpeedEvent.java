/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SuperSpeedEvent extends SpecialEvent {
    static int field_s;
    static String[] field_q;
    static boolean field_r;

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          int var3_int = -128 % ((12 - param1) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jl.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void fillBorderedRectangleRows(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var14 = 0;
        int[] var18 = null;
        int var12Lifetime1;
        int var12Lifetime2;
        var14 = BachelorFridge.field_y;
        try {
          var9 = param3 - param0;
          var8_int = param5 + param0;
          for (var12 = param5; var8_int > var12; var12++) {
            TargetedAttackEvent.fillRasterSpan(param7, param1, ShapeRasterState.field_b[var12], 7, param6);
          }
          if (param4 != -1) {
            SuperSpeedEvent.resetStaticState(62);
          }
          var10 = param1 + param0;
          for (var12Lifetime1 = param3; var12Lifetime1 > var9; var12Lifetime1--) {
            TargetedAttackEvent.fillRasterSpan(param7, param1, ShapeRasterState.field_b[var12Lifetime1], 7, param6);
          }
          var11 = param6 - param0;
          for (var12Lifetime2 = var8_int; var9 >= var12Lifetime2; var12Lifetime2++) {
            var18 = ShapeRasterState.field_b[var12Lifetime2];
            TargetedAttackEvent.fillRasterSpan(param7, param1, var18, param4 + 8, var10);
            TargetedAttackEvent.fillRasterSpan(param2, var10, var18, 7, var11);
            TargetedAttackEvent.fillRasterSpan(param7, var11, var18, param4 ^ -8, param6);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var8), "jl.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        BattleState var4 = null;
        SuperSpeedAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            var4 = (BattleState) null;
            this.applySpecialEvent((BattleState) null, -117);
          }
          stackIn_3_0 = new SuperSpeedAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("jl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    SuperSpeedEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 78);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              return;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("jl.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    SuperSpeedEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    public static void resetStaticState(int param0) {
        if (param0 != -17509) {
          field_r = false;
          field_q = null;
          return;
        }
        field_q = null;
    }

    static {
        field_s = -1;
        field_q = new String[]{"attack", "move", "passive", "special"};
    }
}
