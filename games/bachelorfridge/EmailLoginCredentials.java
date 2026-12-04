/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    private String field_e;
    static LoginPacketKind field_g;
    private String field_f;

    final LoginPacketKind getLoginPacketKind(byte param0) {
        if (param0 != -106) {
          field_g = (LoginPacketKind) null;
          return DelayedGamePacket.field_g;
        }
        return DelayedGamePacket.field_g;
    }

    final void writeCredentials(PacketBuffer param0, boolean param1) {
        try {
          if (param1) {
            this.getLoginPacketKind((byte) -118);
          }
          param0.writePrefixedString(this.field_f, 70);
          param0.writeBase38String(-117, this.field_e);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jda.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 0) {
          EmailLoginCredentials.releaseStatics(72);
          field_g = null;
          return;
        }
        field_g = null;
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_f = param0;
          this.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jda.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = new LoginPacketKind(0);
    }
}
