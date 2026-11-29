/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameConnectionCleanup {
    static int[] field_b;
    static String field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 != 8192) {
          GameConnectionCleanup.closeGameConnection((byte) 46);
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static void closeGameConnection(byte param0) {
        if (GameConnectionState.field_j != null) {
          GameConnectionState.field_j.close(true);
          GameConnectionState.field_j = null;
        }
        if (param0 > -124) {
          field_b = (int[]) null;
          return;
        }
    }

    static {
        field_a = "Passwords must be between 5 and 20 letters and numbers";
        field_b = new int[8192];
    }
}
