/*
 * Decompiled by CFR-JS 0.4.0.
 */
class Base37LoginCredentials extends LoginCredentials {
    static int field_e;
    static IntrusiveDeque field_i;
    private long field_g;
    static long field_h;
    static String[] field_c;
    static String field_j;
    static int[] field_d;
    private String field_f;

    final void writeCredentials(PacketBuffer param0, int param1) {
        try {
          if (param1 != 7895) {
            this.getCredentialKind((byte) 17);
          }
          param0.writeLong(this.field_g, (byte) 37);
          param0.writeBase38String(param1 - 7895, this.field_f);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "fk.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        if (param0) {
          return;
        }
        field_d = null;
        field_i = null;
        field_j = null;
    }

    LoginCredentialKind getCredentialKind(byte param0) {
        if (param0 != 45) {
          field_j = (String) null;
          return ReflectionCheckReplyWriter.field_a;
        }
        return ReflectionCheckReplyWriter.field_a;
    }

    final static void initializeAccountInterface(boolean param0, ResourceArchive param1, byte param2, ResourceArchive param3, ResourceArchive param4) {
        try {
          HuffmanCodec.field_c = AccountServiceResult.createLoginIdentifier((byte) -63, "");
          HuffmanCodec.field_c.setValidationResult((byte) 121, false);
          RasterState.loadCommonInterfaceAssets(param1, param4, param3, (byte) 109);
          if (param2 != 40) {
            Base37LoginCredentials.clearStaticReferences(false);
          }
          InteractiveWidget.initializeAccountDialogs(1);
          AccountCreationState.field_c = DelayedGamePacket.field_m;
          MouseWheelInput.field_c = DelayedGamePacket.field_m;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "fk.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountRequestValue createAccountEmailRequestValue(int param0) {
        int var1 = -90 % ((35 - param0) / 37);
        return new AccountRequestValue(TextLayout.getAccountEmailInput(25594), SoundCache.shouldSendAccountEmail(-2116060060));
    }

    Base37LoginCredentials(long param0, String param1) {
        try {
          this.field_f = param1;
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "fk.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = -1;
        field_c = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        field_j = "Invalid password.";
        field_d = new int[8192];
    }
}
