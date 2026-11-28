/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginRetryState {
    static boolean field_b;
    static String field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 < 10) {
          return;
        }
        field_a = null;
    }

    final static boolean scheduleLoginRetryAfterDisconnect(byte param0) {
        AccountErrorFactory.field_b = true;
        if (param0 == -75) {
          EmailFormatValidator.field_n = ClientClock.correctedCurrentTimeMillis(110) + 15000L;
          return ContentTransitionDialog.field_U == 11 ? true : false;
        }
        return false;
    }

    static {
        field_a = "Username: ";
    }
}
