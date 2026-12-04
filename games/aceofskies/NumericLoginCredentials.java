/*
 * Decompiled by CFR-JS 0.4.0.
 */
class NumericLoginCredentials extends LoginCredentials {
    private String field_c;
    private long field_e;
    static String field_d;

    TaggedUiOptionAndLogoState getCredentialKind(int param0) {
        if (param0 >= -51) {
          field_d = (String) null;
          return QueuedBinaryRequest.field_e;
        }
        return QueuedBinaryRequest.field_e;
    }

    NumericLoginCredentials(long param0, String param1) {
        try {
          this.field_e = param0;
          this.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "pm.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 82) {
          NumericLoginCredentials.clearStaticReferences(122);
          field_d = null;
          return;
        }
        field_d = null;
    }

    final void writeLoginCredentials(PacketBuffer param0, boolean param1) {
        try {
          param0.writeLong((byte) -102, this.field_e);
          param0.writeBase38String(0, this.field_c);
          if (!param1) {
            this.getCredentialKind(-32);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "pm.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_d = "ACHIEVEMENTS THIS GAME";
    }
}
