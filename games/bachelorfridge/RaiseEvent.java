/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaiseEvent extends SpecialEvent {
    static PacketBuffer field_t;
    static BufferedSocket field_s;
    CreatureRef field_q;
    static String field_r;

    public static void releaseStatics(int param0) {
        field_s = null;
        field_r = null;
        if (param0 > -64) {
          field_t = (PacketBuffer) null;
          field_t = null;
          return;
        }
        field_t = null;
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          int var3_int = -37 % ((param1 - 12) / 35);
          this.applySpecialEventUpdates(param0, (byte) -2);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hla.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    RaiseEvent(int param0, CreatureRef param1, CreatureRef param2) {
        super(param0, param1);
        try {
          this.field_q = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hla.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        RaiseAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new RaiseAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hla.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    RaiseEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        try {
          this.moveId = param0.readUnsignedShort((byte) 72);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              break;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
          this.field_q = CreatureReferenceAndRemovalState.readPackedCreatureReference(param0, (byte) 12);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hla.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        if (param0 > -12) {
          return;
        }
        try {
          super.writeEventData((byte) -107, param1);
          FlirtAnimation.writePackedCreatureReference(this.field_q, 112, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hla.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static AntialiasedBitmapFont buildAntialiasedFontFromIndexedGlyphs(int param0, IndexedSprite[] param1, byte[] param2) {
        int var8 = 0;
        AntialiasedBitmapFont stackIn_5_0 = null;
        AntialiasedBitmapFont stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int[] var4 = null;
        int[] var5 = null;
        int[] var6 = null;
        byte[][] var7 = null;
        int var9 = 0;
        int[] var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        byte[][] var15 = null;
        int[] var16 = null;
        int[] var17 = null;
        int[] var18 = null;
        int[] var19 = null;
        byte[][] var20 = null;
        var9 = BachelorFridge.field_y;
        try {
          if (param1.length != 256) {
            throw new IllegalArgumentException();
          }
          var16 = new int[256];
          var11 = var16;
          var10 = var11;
          var3 = var10;
          var17 = new int[256];
          var12 = var17;
          var4 = var12;
          var18 = new int[256];
          var13 = var18;
          var5 = var13;
          if (param0 != 4676) {
            stackIn_5_0 = (AntialiasedBitmapFont) null;
            return stackIn_5_0;
          }
          var19 = new int[256];
          var14 = var19;
          var6 = var14;
          var20 = new byte[256][];
          var15 = var20;
          var7 = var15;
          for (var8 = 0; var8 < 256; var8++) {
            var10[var8] = param1[var8].field_f;
            var4[var8] = param1[var8].field_c;
            var5[var8] = param1[var8].field_d;
            var6[var8] = param1[var8].field_e;
            var7[var8] = param1[var8].field_g;
          }
          stackIn_10_0 = new AntialiasedBitmapFont(param2, var16, var17, var18, var19, param1[0].field_h, var20);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("hla.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_t = new PacketBuffer(30000);
        field_r = "Connection lost - attempting to reconnect";
    }
}
