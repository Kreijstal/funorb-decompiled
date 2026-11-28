/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentials {
    private String field_c;
    static QuickChatCommandType field_d;
    private long field_e;

    LoginCredentialType getType(byte param0) {
        if (param0 >= -57) {
          return (LoginCredentialType) null;
        }
        return AccountCreationController.field_b;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        int var1 = 39 / ((-41 - param0) / 51);
    }

    final void writeToPacket(boolean param0, PacketBuffer param1) {
        try {
          if (param0) {
            this.field_c = (String) null;
          }
          param1.writeLong(252186072, this.field_e);
          param1.writeBase38String(this.field_c, (byte) -118);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ji.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    UsernameLoginCredentials(long param0, String param1) {
        try {
          this.field_e = param0;
          this.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ji.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new QuickChatCommandType(8, 0, 4, 1);
    }
}
