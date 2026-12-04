/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailAvailabilityRequest {
    static int field_d;
    private boolean field_a;
    private String field_b;
    static AircraftDefinition field_f;
    static String field_e;
    private boolean field_c;

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        if (param0 != 106) {
          field_f = (AircraftDefinition) null;
          field_e = null;
          return;
        }
        field_e = null;
    }

    final boolean isEmailAvailable(int param0) {
        if (param0 != -1915) {
          this.field_c = false;
          return this.field_a;
        }
        return this.field_a;
    }

    final void completeEmailAvailabilityCheck(boolean param0, boolean param1) {
        this.field_c = true;
        this.field_a = param1 ? true : false;
        if (param0) {
          this.field_a = true;
        }
    }

    final String getEmailAddress(int param0) {
        if (param0 != 2) {
          field_f = (AircraftDefinition) null;
          return this.field_b;
        }
        return this.field_b;
    }

    final boolean isEmailAvailabilityCheckComplete(boolean param0) {
        if (param0) {
          this.field_c = true;
          return this.field_c;
        }
        return this.field_c;
    }

    EmailAvailabilityRequest(String param0) {
        this.field_a = false;
        this.field_c = false;
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "id.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_f = new AircraftDefinition(1.2, 2, 2, 300, 3, 7.0, 10.0, 16, 0);
        field_e = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
    }
}
