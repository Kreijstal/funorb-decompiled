/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AirstrikeEvent extends SpecialEvent {
    static IntrusiveDeque field_q;
    int field_r;
    int field_v;
    IntPoint[] field_t;
    static String field_s;
    int field_u;

    final static void stopActiveMenuSounds(int param0) {
        int var1;
        int var1Lifetime1;
        int var1Lifetime2;
        if (null != IntHashTable.field_c) {
          ModalDialogHost.removeSoundEffectPlayback(true, IntHashTable.field_c);
          if (ModalDialogSoundState.field_a != null) {
            ModalDialogHost.removeSoundEffectPlayback(true, ModalDialogSoundState.field_a);
          }
          if (null != BattleSoundAndDisarmState.field_b) {
            ModalDialogHost.removeSoundEffectPlayback(true, BattleSoundAndDisarmState.field_b);
          }
          var1 = -27 % ((param0 + 33) / 39);
          return;
        }
        if (ModalDialogSoundState.field_a == null) {
          if (null != BattleSoundAndDisarmState.field_b) {
            ModalDialogHost.removeSoundEffectPlayback(true, BattleSoundAndDisarmState.field_b);
          }
          var1Lifetime1 = -27 % ((param0 + 33) / 39);
          return;
        }
        ModalDialogHost.removeSoundEffectPlayback(true, ModalDialogSoundState.field_a);
        if (null != BattleSoundAndDisarmState.field_b) {
          ModalDialogHost.removeSoundEffectPlayback(true, BattleSoundAndDisarmState.field_b);
        }
        var1Lifetime2 = -27 % ((param0 + 33) / 39);
        return;
    }

    AirstrikeEvent(int param0, CreatureRef param1) {
        super(param0, param1);
        try {
          this.field_u = 0;
          this.field_t = new IntPoint[6];
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tla.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void blendPixelWithinClip(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        if (param0 < SoftwareRasterizer.field_f) {
          return;
        }
        if (!(param0 < SoftwareRasterizer.field_h)) {
          return;
        }
        if (param3 < SoftwareRasterizer.field_j) {
          return;
        }
        if (SoftwareRasterizer.field_k <= param3) {
          return;
        }
        int var5 = 65280 & param2;
        if (param1 == -1898743704) {
          var5 = var5 * param4;
          param2 = param2 & 16711935;
          param2 = param2 * param4;
          var5 = var5 & 16711680;
          param2 = param2 & -16711936;
          var6 = SoftwareRasterizer.field_i * param3 + param0;
          var7 = SoftwareRasterizer.field_e[var6];
          var5 = var5 + (16711680 & (var7 & 65280) * (256 - param4));
          param2 = param2 + ((16711935 & var7) * (256 - param4) & -16711936);
          SoftwareRasterizer.field_e[var6] = MassPoisonSpecial.bitwiseOr(param2, var5) >>> 8;
          return;
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        AirstrikeAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new AirstrikeAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("tla.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    AirstrikeEvent(PacketBuffer param0) {
        super(param0);
        int var3 = 0;
        int var2_int = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 46);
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
          this.field_v = param0.readUnsignedByte(16711935);
          this.field_r = param0.readUnsignedByte(16711935);
          this.field_u = param0.readUnsignedByte(16711935);
          this.field_t = new IntPoint[this.field_u];
          for (var3 = 0; this.field_u > var3; var3++) {
            this.field_t[var3] = new IntPoint(param0.readUnsignedByte(16711935), param0.readUnsignedByte(16711935));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("tla.<init>(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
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
          super.writeEventData((byte) -82, param1);
          param1.writeByte(this.field_v, 0);
          param1.writeByte(this.field_r, 0);
          param1.writeByte(this.field_u, 0);
          if (param0 >= -12) {
            return;
          }
          for (var3_int = 0; this.field_u > var3_int; var3_int++) {
            param1.writeByte(this.field_t[var3_int].field_c, 0);
            param1.writeByte(this.field_t[var3_int].field_a, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("tla.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final int[][] createAirstrikeAreaPattern(boolean param0) {
        int[][] var5 = new int[17][17];
        int[][] var4 = var5;
        int[][] var3 = var4;
        int[][] var2 = var3;
        var5[5][8] = 1;
        if (param0) {
          AirstrikeEvent.releaseStatics(false);
        }
        var5[6][7] = 1;
        var5[7][7] = 1;
        var5[7][6] = 1;
        var5[6][9] = 1;
        var5[6][8] = 1;
        var5[7][10] = 1;
        var5[8][7] = 1;
        var5[8][6] = 1;
        var5[7][9] = 1;
        var5[7][8] = 1;
        var5[8][5] = 1;
        var5[8][8] = 1;
        var5[9][7] = 1;
        var5[9][6] = 1;
        var5[8][9] = 1;
        var5[8][10] = 1;
        var5[8][11] = 1;
        var5[9][10] = 1;
        var5[9][9] = 1;
        var5[9][8] = 1;
        var5[10][7] = 1;
        var5[10][9] = 1;
        var5[10][8] = 1;
        var5[11][8] = 1;
        return var2;
    }

    public static void releaseStatics(boolean param0) {
        field_q = null;
        field_s = null;
        if (param0) {
          AirstrikeEvent.releaseStatics(true);
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          int var3_int = -53 / ((param1 - 12) / 35);
          this.applySpecialEventUpdates(param0, (byte) -2);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tla.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_s = "Click";
        field_q = new IntrusiveDeque();
    }
}
