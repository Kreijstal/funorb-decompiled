/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IncomingGamePacketState {
    static int field_c;
    static LeaderboardQueryResult field_b;
    static int field_a;
    private static String field_z;

    public static void releaseStatics(boolean param0) {
        if (param0) {
          IncomingGamePacketState.releaseStatics(false);
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_z = "ri.A(";
        field_a = -1;
        field_b = null;
    }
}
