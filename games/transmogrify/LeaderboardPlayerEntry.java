/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardPlayerEntry {
    static ResourceArchive field_d;
    String field_e;
    static String field_b;
    String field_a;
    boolean field_c;
    static String field_g;
    static AccountRegistrationPanel field_f;
    static String field_h;

    final static int alignLengthToEightBytes(int param0, int param1) {
        int var2 = param0;
        if (0 != (7 & param1)) {
          var2 = -(7 & param1) + 8;
        }
        int var3 = var2 + param1;
        return var3;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_h = null;
        field_g = null;
        if (param0 == 7) {
          field_f = null;
          field_d = null;
          return;
        }
        LeaderboardPlayerEntry.alignLengthToEightBytes(120, -46);
        field_f = null;
        field_d = null;
    }

    static {
        field_b = "Quit to website";
        field_g = "This game has been updated! Please reload this page.";
    }
}
