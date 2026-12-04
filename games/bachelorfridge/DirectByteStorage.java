/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectByteStorage extends ByteStorage {
    static Sprite field_j;
    private java.nio.ByteBuffer buffer;
    static boolean field_k;

    public static void clearFridgeViewBackdrop(byte param0) {
        field_j = null;
        if (param0 != -62) {
          PacketBuffer var2 = (PacketBuffer) null;
          DirectByteStorage.decodeMatchResultBattleUpdate((PacketBuffer) null, (byte) -126);
        }
    }

    final static BattleUpdate decodeMatchResultBattleUpdate(PacketBuffer param0, byte param1) {
        RuntimeException var2 = null;
        MatchResultBattleUpdate stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -19) {
            field_j = (Sprite) null;
          }
          stackIn_3_0 = new MatchResultBattleUpdate(param0);
          return (BattleUpdate) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("gla.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final byte[] getBytes(boolean param0) {
        byte[] var3 = new byte[this.buffer.capacity()];
        byte[] var2 = var3;
        if (!param0) {
          this.buffer.position(0);
          this.buffer.get(var3);
          return var3;
        }
        this.buffer = (java.nio.ByteBuffer) null;
        this.buffer.position(0);
        this.buffer.get(var3);
        return var3;
    }

    final static void configureSpriteMenuFrame(int param0, int param1, int param2, Sprite[] param3) {
        try {
          if (param0 > -97) {
            PacketBuffer var5 = (PacketBuffer) null;
            DirectByteStorage.decodeMatchResultBattleUpdate((PacketBuffer) null, (byte) 47);
          }
          FridgeFoodItem.field_s = new InterfaceFrameSprites(param3);
          MidiNote.field_v = param2;
          InterfaceFrameSprites.field_a = param1;
          FlipOperator.drawMessagePanelFrame(-1488922239);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gla.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    DirectByteStorage() {
    }

    final void setBytes(byte param0, byte[] param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param1.length);
          this.buffer.position(0);
          this.buffer.put(param1);
          if (param0 < 14) {
            PacketBuffer var4 = (PacketBuffer) null;
            DirectByteStorage.decodeMatchResultBattleUpdate((PacketBuffer) null, (byte) 36);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gla.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = true;
    }
}
