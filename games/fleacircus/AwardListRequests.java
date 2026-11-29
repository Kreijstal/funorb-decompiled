/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AwardListRequests {
    static String field_e;
    static long field_b;
    static int field_a;
    static RgbSprite[] field_c;
    static int field_d;

    final static void writeAwardListRequest(int param0, int param1) {
        BitPacketBuffer var2 = OutgoingPacketState.field_b;
        var2.writeCipheredByte(8, param0);
        var2.writeByte(-11, param1);
        var2.writeByte(-11, 2);
    }

    public static void clearAwardListSupportReferences(byte param0) {
        field_c = null;
        if (param0 >= -70) {
          AwardListRequests.writeAwardListRequest(-51, 44);
          field_e = null;
          return;
        }
        field_e = null;
    }

    static {
        field_e = "Click";
    }
}
