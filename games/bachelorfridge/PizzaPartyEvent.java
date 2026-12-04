/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PizzaPartyEvent extends SpecialEvent {
    int field_r;
    int field_q;
    int field_t;
    IntPoint[] field_s;
    int field_u;

    final int[][] createPizzaPartyAreaPattern(int param0) {
        int[][] var5 = new int[17][17];
        int[][] var4 = var5;
        int[][] var3 = var4;
        int[][] var2 = var3;
        var5[5][8] = 1;
        var5[6][7] = 1;
        var5[7][7] = 1;
        var5[6][8] = 1;
        var5[6][9] = 1;
        var5[7][6] = 1;
        var5[7][9] = 1;
        var5[8][6] = 1;
        var5[7][10] = 1;
        var5[8][5] = 1;
        var5[8][7] = 1;
        var5[7][8] = 1;
        var5[9][7] = 1;
        var5[9][6] = 1;
        var5[8][8] = 1;
        var5[8][10] = 1;
        var5[8][11] = 1;
        var5[8][9] = 1;
        var5[9][8] = 1;
        var5[9][10] = 1;
        var5[9][9] = 1;
        var5[10][7] = 1;
        var5[10][9] = 1;
        if (param0 != 9268) {
          return (int[][]) null;
        }
        var5[10][8] = 1;
        var5[11][8] = 1;
        return var2;
    }

    PizzaPartyEvent(int param0, CreatureRef param1) {
        super(param0, param1);
        try {
          this.field_u = 0;
          this.field_s = new IntPoint[6];
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "naa.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        PacketBuffer var4 = null;
        PizzaPartyAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            var4 = (PacketBuffer) null;
            this.writeEventData((byte) 60, (PacketBuffer) null);
          }
          stackIn_3_0 = new PizzaPartyAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("naa.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = BachelorFridge.field_y;
        try {
          super.writeEventData((byte) -86, param1);
          if (param0 > -12) {
            this.createPizzaPartyAreaPattern(-70);
          }
          param1.writeByte(this.field_q, 0);
          param1.writeByte(this.field_t, 0);
          param1.writeByte(this.field_u, 0);
          param1.writeByte(this.field_r, 0);
          for (var3_int = 0; var3_int < this.field_u; var3_int++) {
            param1.writeByte(this.field_s[var3_int].field_c, 0);
            param1.writeByte(this.field_s[var3_int].field_a, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("naa.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        int var3_int = 0;
        int var4 = 0;
        IntPoint var5 = null;
        BoardTile var6 = null;
        int var7 = 0;
        BoardTile stackIn_8_0 = null;
        int stackIn_9_1 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var7 = BachelorFridge.field_y;
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          param0.setTerrainAtTilePositions(this.field_u, this.field_s, 38, (byte) -36);
          var4 = 60 / ((12 - param1) / 35);
          for (var3_int = 0; this.field_u > var3_int; var3_int++) {
            var5 = this.field_s[var3_int];
            var6 = param0.tiles[var5.field_c][var5.field_a];
            if (var6.terrain != 38) {
              throw new RuntimeException();
            }
            stackIn_8_0 = var6;
            if (var3_int == this.field_r) {
              stackIn_9_1 = 1;
            } else {
              stackIn_9_1 = 0;
            }
            stackIn_8_0.field_j = stackIn_9_1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("naa.E(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    PizzaPartyEvent(PacketBuffer param0) {
        super(param0);
        int var3 = 0;
        int var2_int = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 83);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (0 <= var2_int) {
              this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
              continue;
            }
            break;
          }
          this.field_q = param0.readUnsignedByte(16711935);
          this.field_t = param0.readUnsignedByte(16711935);
          this.field_u = param0.readUnsignedByte(16711935);
          this.field_r = param0.readUnsignedByte(16711935);
          this.field_s = new IntPoint[this.field_u];
          for (var3 = 0; this.field_u > var3; var3++) {
            this.field_s[var3] = new IntPoint(param0.readUnsignedByte(16711935), param0.readUnsignedByte(16711935));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("naa.<init>(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
    }
}
