/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentials {
    static String field_d;
    private long field_b;
    private String field_f;
    static String field_a;
    static IntrusiveDeque field_c;
    static String field_e;

    final void writeCredentialPayload(PacketBuffer param0, int param1) {
        try {
          param0.writeLong(this.field_b, -16943);
          if (param1 != 27557) {
            field_d = (String) null;
          }
          param0.writeBase38String((byte) 113, this.field_f);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ii.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        field_e = null;
        if (param0 != -26268) {
          UsernameLoginCredentials.clearStaticReferences(-100);
          field_a = null;
          return;
        }
        field_a = null;
    }

    LoginCredentialKind getCredentialKind(int param0) {
        if (param0 != 10277) {
          UsernameLoginCredentials.clearStaticReferences(77);
          return ResourceOrb.field_j;
        }
        return ResourceOrb.field_j;
    }

    UsernameLoginCredentials(long param0, String param1) {
        try {
          this.field_b = param0;
          this.field_f = param1;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ii.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = "Loading instruments";
        field_e = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_a = "to keep fullscreen or";
    }
}
