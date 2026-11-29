/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyActionAndBoardResources {
    static int field_a;
    static int field_c;
    static String field_f;
    static SoftwareModelMesh field_g;
    static int field_e;
    static String field_h;
    static String field_b;
    static String field_d;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_d = null;
        if (param0 == 59) {
          field_g = null;
          field_f = null;
          field_h = null;
          return;
        }
        LobbyActionAndBoardResources.clearStaticReferences((byte) -67);
        field_g = null;
        field_f = null;
        field_h = null;
    }

    static {
        field_z = "sl.A(";
        field_h = "Spectate <%0>'s game";
        field_b = "Join";
        field_f = "<%0> is offering an unrated rematch.";
        field_d = "Create your own free Jagex account";
    }
}
