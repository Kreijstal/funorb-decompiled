/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiveBomberEvent extends SpecialEvent {
    static PlatformTaskDispatcher field_r;
    static int[] field_q;

    DiveBomberEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    public static void releaseStatics(byte param0) {
        field_q = null;
        if (param0 != -67) {
          return;
        }
        field_r = null;
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          int var3_int = 4 / ((param1 - 12) / 35);
          this.applySpecialEventUpdates(param0, (byte) -2);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ju.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    DiveBomberEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 53);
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
          stackIn_7_1 = new StringBuilder().append("ju.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final int[][] createDiveBomberAreaPattern(byte param0) {
        int[][] var4 = null;
        int[][] var2 = null;
        int[][] var4Lifetime1;
        int[][] var2Lifetime1;
        if (param0 == 27) {
          var4 = new int[17][17];
          var2 = var4;
          var4[7][9] = 1;
          var4[7][8] = 1;
          var4[7][7] = 1;
          var4[8][7] = 1;
          var4[8][9] = 1;
          var4[9][7] = 1;
          var4[9][9] = 1;
          var4[9][8] = 1;
          return var2;
        }
        BattleScreen var3 = (BattleScreen) null;
        this.createAnimation(-99, (BattleScreen) null);
        var4Lifetime1 = new int[17][17];
        var2Lifetime1 = var4Lifetime1;
        var4Lifetime1[7][9] = 1;
        var4Lifetime1[7][8] = 1;
        var4Lifetime1[7][7] = 1;
        var4Lifetime1[8][7] = 1;
        var4Lifetime1[8][9] = 1;
        var4Lifetime1[9][7] = 1;
        var4Lifetime1[9][9] = 1;
        var4Lifetime1[9][8] = 1;
        return var2Lifetime1;
    }

    final static boolean isTerrainTraversable(int param0, int param1) {
        if (param1 == 22) {
          return false;
        }
        if (param1 == 21) {
          return false;
        }
        if (param1 == 28) {
          return false;
        }
        if (39 == param1) {
          return false;
        }
        if (param1 == 36) {
          return false;
        }
        if (param0 == 23745) {
          return true;
        }
        DiveBomberEvent.releaseStatics((byte) -97);
        return true;
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        DiveBomberAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            DiveBomberEvent.isTerrainTraversable(17, -17);
          }
          stackIn_3_0 = new DiveBomberAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ju.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_q = new int[]{6500, 5000, 3500, 2750, 2000};
    }
}
