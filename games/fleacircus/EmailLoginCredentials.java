/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    static int field_k;
    static int field_o;
    private String field_l;
    private String field_h;
    static boolean field_m;
    static IntrusiveDeque field_i;
    static boolean field_j;
    static boolean field_n;

    final void writeCredentialPayload(PacketBuffer param0, byte param1) {
        try {
          param0.writePrefixedString(this.field_l, (byte) 81);
          int var3_int = 110 % ((param1 + 62) / 38);
          param0.writeBase38String(this.field_h, (byte) 94);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rj.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final LoginCredentialType getCredentialType(boolean param0) {
        if (!param0) {
          EmailLoginCredentials.clearStaticReferences((byte) -81);
          return WhirlpoolHasher.field_g;
        }
        return WhirlpoolHasher.field_g;
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_h = param1;
          this.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        if (param0 != 75) {
          EmailLoginCredentials.clearStaticReferences((byte) 16);
        }
    }

    static {
        field_k = -1;
        field_i = new IntrusiveDeque();
        field_n = false;
    }
}
