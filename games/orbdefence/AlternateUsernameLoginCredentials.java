/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateUsernameLoginCredentials extends UsernameLoginCredentials {
    static volatile int field_g;
    private static String field_z;

    AlternateUsernameLoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final LoginCredentialKind getCredentialKind(int param0) {
        if (param0 != 10277) {
          this.getCredentialKind(1);
          return RichTextWidget.field_M;
        }
        return RichTextWidget.field_M;
    }

    static {
        field_z = "ic.B(";
        field_g = -1;
    }
}
