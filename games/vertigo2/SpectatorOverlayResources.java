/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpectatorOverlayResources {
    static StandardContentDialog field_b;
    static Sprite field_a;
    static String field_c;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        int var1 = 48 % ((4 - param0) / 42);
    }

    static {
        field_z = "n.A(";
        field_a = new Sprite(540, 140);
        field_c = "You can spectate this game";
    }
}
