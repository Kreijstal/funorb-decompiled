/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoAndShieldArtwork {
    static AccountConnectionPhase field_c;
    static Sprite field_a;
    static Sprite field_b;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        int var1 = -95 / ((param0 + 11) / 56);
        field_b = null;
    }

    static {
        field_z = "s.A(";
        field_c = new AccountConnectionPhase();
        field_a = new Sprite(270, 70);
    }
}
