/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IncomingEvent extends SpecialEvent {
    int field_t;
    int field_s;
    int field_q;
    int field_r;

    IncomingEvent(int param0, CreatureRef param1, int param2, int param3, int param4, int param5) {
        super(param0, param1);
        try {
          this.field_r = param3;
          this.field_t = param4;
          this.field_s = param2;
          this.field_q = param5;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "av.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    IncomingEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        try {
          this.moveId = param0.readUnsignedShort((byte) 123);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (0 > var2_int) {
              break;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
          this.field_s = param0.readUnsignedByte(16711935);
          this.field_r = param0.readUnsignedByte(16711935);
          this.field_t = param0.readUnsignedByte(16711935);
          this.field_q = param0.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "av.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          int var3_int = -127 % ((param1 - 12) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "av.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        try {
          if (param0 >= -12) {
            this.field_s = 78;
          }
          super.writeEventData((byte) -38, param1);
          param1.writeByte(this.field_s, 0);
          param1.writeByte(this.field_r, 0);
          param1.writeByte(this.field_t, 0);
          param1.writeByte(this.field_q, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "av.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawRasterToCanvas(int param0, int param1, java.awt.Canvas param2, int param3) {
        java.awt.Graphics var4 = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            if (param1 > -21) {
              return;
            }
            var4 = param2.getGraphics();
            ProgressDialog.field_U.drawImage((byte) 80, param0, var4, param3);
            var4.dispose();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param2.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("av.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        PacketBuffer var4 = null;
        IncomingAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            var4 = (PacketBuffer) null;
            this.writeEventData((byte) -84, (PacketBuffer) null);
          }
          stackIn_3_0 = new IncomingAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("av.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void drawClientTreeAndPointerTooltip(int param0, boolean param1) {
        TimedCreatureActionAnimation.drawClientTreeWithPointerTooltip(param1, -84);
        if (param0 != 0) {
          return;
        }
    }

    static {
    }
}
