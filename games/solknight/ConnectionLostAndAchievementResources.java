/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConnectionLostAndAchievementResources {
    static String field_a;
    static byte[][] field_c;
    static Sprite field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 == 1731) {
          field_c = (byte[][]) null;
          field_a = null;
          return;
        }
        ConnectionLostAndAchievementResources.clearStaticReferences(16);
        field_c = (byte[][]) null;
        field_a = null;
    }

    static {
        field_z = "jc.A(";
        field_a = "Connection lost. <%0>";
    }
}
