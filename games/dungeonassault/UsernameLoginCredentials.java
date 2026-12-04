/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentials {
    private long field_m;
    static LogoMeshMaterial[] field_n;
    static String field_l;
    private String field_o;

    LoginRequestType getLoginRequestType(int param0) {
        int var2 = 33 / ((-56 - param0) / 41);
        return MidiPcmStream.field_w;
    }

    final void writeLoginCredentials(PacketBuffer param0, byte param1) {
        try {
          param0.writeLong(71, this.field_m);
          param0.writeBase38String(this.field_o, (byte) 122);
          if (param1 >= -5) {
            this.field_m = -95L;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ch.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_l = null;
        field_n = null;
    }

    final static void checkStartupGuard(byte param0) {
        int var1 = -28 % ((param0 - 28) / 55);
    }

    final static void writeProgressUpdatePacket(byte param0, HighscoreSubmission param1, int param2) {
        CipherPacketBuffer var7 = null;
        CipherPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = DungeonAssault.field_K;
        try {
          var7 = DungeonRoomType.field_B;
          var8 = var7;
          var8.writeCipheredByte((byte) -93, param2);
          var8.position = var8.position + 1;
          var4 = var8.position;
          if (param0 != -16) {
            field_l = (String) null;
          }
          var8.writeByte(param0 ^ -10, 1);
          var8.writeShort(param1.field_r, -102);
          var8.writeShort(param1.field_s, -115);
          var8.writeShort(param1.field_l, param0 - 105);
          var8.writeInt((byte) 63, param1.field_i);
          var8.writeInt((byte) 63, param1.field_n);
          var8.writeInt((byte) 63, param1.field_m);
          var8.writeInt((byte) 63, param1.field_k);
          var8.writeByte(6, param1.field_p.length);
          for (var5 = 0; var5 < param1.field_p.length; var5++) {
            var7.writeInt((byte) 63, param1.field_p[var5]);
          }
          var8.appendCrc32((byte) -106, var4);
          var8.backpatchByteLength(var8.position - var4, -1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ch.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    UsernameLoginCredentials(long param0, String param1) {
        try {
          this.field_o = param1;
          this.field_m = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ch.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_l = "Your raider snuck past trap and disarmed it.";
    }
}
