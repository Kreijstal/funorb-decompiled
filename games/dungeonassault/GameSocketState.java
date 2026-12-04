/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameSocketState {
    static RgbSprite field_d;
    static String[] field_g;
    static RgbSprite field_a;
    static int field_h;
    static AccountRequestState field_e;
    static String field_f;
    static BufferedSocket field_c;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_e = null;
        field_c = null;
        field_f = null;
        field_b = null;
        field_d = null;
        field_g = null;
        if (!param0) {
          GameSocketState.clearStaticReferences(true);
        }
    }

    static {
        field_z = "sp.A(";
        field_g = new String[]{"Reconnoitre", "Using a combination of diplomacy, bribery and intimidation, the <%0> prepares for the raid by learning the contents of any two dungeon rooms. (Single use)"};
        field_f = "Ogre Brute";
        field_b = "Close";
        field_e = new AccountRequestState();
    }
}
