/*
 * Decompiled by CFR-JS 0.4.0.
 */
class MineHintTimingNode extends DualLinkNode {
    static int field_u;
    static byte[] field_v;
    private static String field_z;

    public static void resetStaticState(int param0) {
        field_v = null;
        if (param0 != 150) {
          field_u = -108;
        }
    }

    MineHintTimingNode() {
    }

    static {
        field_z = "ja.I(";
        field_u = 150;
    }
}
