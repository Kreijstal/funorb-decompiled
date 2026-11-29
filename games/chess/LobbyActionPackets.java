/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyActionPackets {
    static String field_b;
    static String field_a;
    static boolean field_c;
    static int field_e;
    static LobbyWidget field_d;

    final static void writePendingLobbyRequest(int param0, PendingLobbyRequest param1, byte param2) {
        BitPacketBuffer var3 = null;
        RuntimeException var3_ref = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = EditableTextField.field_U;
          var3.writeCipheredByte(param0, -94);
          var3.writeByte(param1.field_l, (byte) -88);
          var3.writeShort(param1.field_n, 109);
          if (param2 >= 9) {
            return;
          }
          field_e = -102;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("ue.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void writeInviteOrAcceptPlayer(long param0, int param1, int param2) {
        BitPacketBuffer var4 = EditableTextField.field_U;
        var4.writeCipheredByte(param2, -75);
        var4.position = var4.position + 1;
        int var5 = var4.position;
        var4.writeByte(6, (byte) 92);
        if (param1 == 16581) {
          var4.writeLong(-99, param0);
          var4.backpatchByteLength(var4.position - var5, -1);
          return;
        }
        field_c = true;
        var4.writeLong(-99, param0);
        var4.backpatchByteLength(var4.position - var5, -1);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        field_d = null;
        if (param0 != 6) {
          field_b = (String) null;
        }
    }

    static {
        field_b = "Cancel";
        field_a = "You are offering to draw.";
    }
}
