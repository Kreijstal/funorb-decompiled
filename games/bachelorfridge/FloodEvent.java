/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FloodEvent extends SpecialEvent {
    static boolean field_q;

    FloodEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 72);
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
          stackIn_7_1 = new StringBuilder().append("ku.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        FloodAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new FloodAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ku.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void generateStackedTileBand(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = BachelorFridge.field_y;
        try {
          var1_int = WelcomeTutorialLesson.field_m[0];
          if (param0 != -372) {
            field_q = false;
          }
          for (var2 = 1; var2 < WelcomeTutorialLesson.field_m.length; var2++) {
            var3 = WelcomeTutorialLesson.field_m[var2];
            ArrayOperations.copy(PizzaPartySpecial.field_q, var2 << 4, PizzaPartySpecial.field_q, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "ku.B(" + param0 + ')');
        }
    }

    FloodEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        int var4 = 0;
        int var3_int = 0;
        int var5 = BachelorFridge.field_y;
        int var3_intLifetime1;
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          for (var3_int = 0; param0.width > var3_int; var3_int++) {
            for (var4 = 0; param0.height > var4; var4++) {
              if (param0.tiles[var3_int][var4].field_i) {
              }
              param0.tiles[var3_int][var4].field_i = false;
            }
          }
          var3_intLifetime1 = -50 / ((12 - param1) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ku.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void registerTutorialInstructionLayout(int param0, int param1, int[] param2, int param3, int param4, int param5, int param6) {
        try {
          BufferedSocket.field_b[param6] = param2;
          BufferedSocket.field_c[param6] = param4;
          int var7_int = 77 % ((-13 - param0) / 38);
          BufferedSocket.field_l[param6] = param1;
          BufferedSocket.field_h[param6] = param3;
          BufferedSocket.field_o[param6] = param5;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ku.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        if (param0 >= -12) {
          return;
        }
        try {
          super.writeEventData((byte) -98, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ku.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_q = true;
    }
}
