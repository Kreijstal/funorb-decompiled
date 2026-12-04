/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    static String field_d;
    static int field_c;
    static RgbSprite[] field_h;
    static volatile boolean field_f;
    int field_e;
    int field_b;
    static RgbSprite field_a;
    int field_g;
    int field_i;

    final static boolean useFullscreenStartupLayout(byte param0) {
        if (param0 != 2) {
          DisplayMode.clearDisplayModeSharedReferences(-100);
          return RegistrationAgreementPane.field_E == null ? LoginMethodToken.field_d : true;
        }
        return RegistrationAgreementPane.field_E == null ? LoginMethodToken.field_d : true;
    }

    public static void clearDisplayModeSharedReferences(int param0) {
        field_d = null;
        field_h = null;
        field_a = null;
        if (param0 != 31753) {
          DisplayMode.getTicksSinceMouseInput(false);
        }
    }

    final static int getTicksSinceMouseInput(boolean param0) {
        if (param0) {
          return -37;
        }
        return PasswordFieldRenderer.field_s;
    }

    static {
        field_d = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_f = true;
    }
}
