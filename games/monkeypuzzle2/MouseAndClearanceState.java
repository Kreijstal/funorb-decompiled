/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseAndClearanceState {
    static volatile int field_a;
    static int field_b;
    static int[] field_d;
    static String field_c;
    static String field_e;

    final static boolean pollConnectionLostState(byte param0) {
        int var1 = -32 / ((-77 - param0) / 44);
        return FullscreenNoticeType.refreshConnectionLostTimeout((byte) 104);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_e = null;
        field_d = null;
        int var1 = 114 / ((0 - param0) / 44);
    }

    static {
        field_a = 0;
        field_c = "Connection lost. <%0>";
        field_e = "Loading fonts";
    }
}
