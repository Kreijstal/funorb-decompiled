/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BagpipeEvent extends SpecialEvent {
    BagpipeEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 123);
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
          stackIn_7_1 = new StringBuilder().append("ir.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final int[][] createBagpipeAreaPattern(int param0) {
        int[][] var5 = new int[17][17];
        int[][] var4 = var5;
        int[][] var3 = var4;
        int[][] var2 = var3;
        var5[5][8] = 1;
        var5[6][7] = 1;
        var5[6][9] = 1;
        var5[7][6] = 1;
        var5[7][7] = 1;
        var5[6][8] = 1;
        var5[7][8] = 1;
        var5[8][6] = 1;
        var5[8][5] = 1;
        var5[7][10] = 1;
        var5[7][9] = 1;
        var5[8][7] = 1;
        var5[8][10] = 1;
        var5[9][8] = 1;
        var5[9][7] = 1;
        var5[8][11] = 1;
        var5[param0][6] = 1;
        var5[8][9] = 1;
        var5[10][8] = 1;
        var5[9][9] = 1;
        var5[10][7] = 1;
        var5[9][10] = 1;
        var5[11][8] = 1;
        var5[10][9] = 1;
        return var2;
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          int var3_int = -97 / ((param1 - 12) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ir.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    BagpipeEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        BagpipeAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new BagpipeAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ir.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
    }
}
