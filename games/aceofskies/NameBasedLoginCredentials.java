/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameBasedLoginCredentials extends LoginCredentials {
    static String field_c;
    private String field_d;
    static int field_g;
    static int field_e;
    private String field_f;

    final void writeLoginCredentials(PacketBuffer param0, boolean param1) {
        try {
          if (!param1) {
            this.getCredentialKind(87);
          }
          param0.writePrefixedString(!param1 ? true : false, this.field_d);
          param0.writeBase38String(0, this.field_f);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ki.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final TaggedUiOptionAndLogoState getCredentialKind(int param0) {
        if (param0 > -51) {
          return (TaggedUiOptionAndLogoState) null;
        }
        return SteeringMode.field_a;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 64) {
          NameBasedLoginCredentials.clearStaticReferences(-115);
          field_c = null;
          return;
        }
        field_c = null;
    }

    NameBasedLoginCredentials(String param0, String param1) {
        try {
          this.field_d = param0;
          this.field_f = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ki.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = "classic";
        field_g = 64;
        field_e = 0;
    }
}
