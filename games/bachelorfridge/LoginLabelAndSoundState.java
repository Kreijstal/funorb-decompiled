/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginLabelAndSoundState {
    static String field_b;
    static IndexedSprite field_a;
    private static String field_z;

    public static void releaseStatics(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 >= -48) {
          field_b = (String) null;
        }
    }

    static {
        field_z = "rw.A(";
        field_b = "Login: ";
    }
}
