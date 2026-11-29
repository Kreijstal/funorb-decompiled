/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteGeometry extends DualLinkNode {
    static String field_s;
    static int field_y;
    int field_q;
    int field_w;
    static RgbSprite[] field_z;
    static int field_u;
    int field_t;
    int field_v;
    int field_x;
    int field_r;

    public static void clearStaticReferences(byte param0) {
        int var1 = -122 % ((-53 - param0) / 38);
        field_z = null;
        field_s = null;
    }

    final static RgbSprite[] buildStandardBeveledFrame(int param0, int param1, int param2, int param3, int param4) {
        if (param2 == -2843) {
          return OutgoingPacketState.buildBeveledNineSliceFrame(param3, 3, param2 + 7558, 1, 1, param4, param1, 1, param0);
        }
        field_y = -101;
        return OutgoingPacketState.buildBeveledNineSliceFrame(param3, 3, param2 + 7558, 1, 1, param4, param1, 1, param0);
    }

    final static String readIncomingPacketString(int param0) {
        if (param0 != -15040) {
          return (String) null;
        }
        return AccountRequestState.field_a.readString(param0 + 15040);
    }

    final static void completeAccountNameCheck(boolean param0, int param1) {
        AwtRasterBuffer.field_c.complete(param0, 10518);
        if (param1 <= 43) {
          SpriteGeometry.buildStandardBeveledFrame(19, 19, 119, 12, 2);
        }
    }

    SpriteGeometry() {
    }

    static {
        field_s = "<%0>Balloons & Landing Pad:<%1> Each balloon caries a single flea up to a landing pad.";
        field_u = 0;
    }
}
