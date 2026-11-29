/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentials {
    private String field_c;
    static String field_d;
    private long field_e;
    static ResourceArchive field_b;
    static int field_f;

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (!param0) {
          field_d = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    final void writeToLoginBuffer(PacketBuffer param0, byte param1) {
        try {
          param0.writeLong(118, this.field_e);
          param0.writeBase38String((byte) 107, this.field_c);
          if (param1 != -71) {
            UsernameLoginCredentials.clearStaticReferences(true);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "e.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    UsernameLoginCredentials(long param0, String param1) {
        try {
          this.field_e = param0;
          this.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "e.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          field_d = (String) null;
          return TorquingTextResources.field_f;
        }
        return TorquingTextResources.field_f;
    }

    static {
        field_d = "This game has been updated! Please reload this page.";
    }
}
