/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerContextMenuResources {
    static BufferedRandomAccessFile field_d;
    static String field_f;
    static String field_c;
    static String field_a;
    static MouseInputHandler field_b;
    static LeaderboardRequest field_e;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_e = null;
        field_f = null;
        field_c = null;
        if (param0 >= -38) {
          return;
        }
        field_b = null;
        field_a = null;
    }

    final static Boolean takePendingAccountCheckResult(int param0) {
        if (param0 != -599) {
          return (Boolean) null;
        }
        Boolean var1 = MouseSnapshotSupport.field_a;
        MouseSnapshotSupport.field_a = null;
        return var1;
    }

    static {
        field_f = "Show players in <%0>'s game";
        field_a = null;
        field_c = "Report <%0> for abuse";
        field_e = null;
        field_b = new MouseInputHandler();
    }
}
