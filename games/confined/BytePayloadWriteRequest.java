/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BytePayloadWriteRequest extends IntrusiveNode {
    static ViewportSizingController field_m;
    int field_o;
    static String[] field_p;
    static RgbSprite[] field_q;
    static MeshData[] field_n;

    public static void clearStaticReferences(int param0) {
        field_p = null;
        if (param0 <= 7) {
          return;
        }
        field_q = null;
        field_m = null;
        field_n = null;
    }

    private BytePayloadWriteRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_m = null;
        field_p = new String[]{"bosses/sphere/sphere", "bosses/cube/cube", "bosses/bird/bird", "bosses/humanoid/humanoid"};
        field_n = new MeshData[4];
    }
}
