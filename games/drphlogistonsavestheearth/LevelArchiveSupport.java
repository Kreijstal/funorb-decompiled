/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelArchiveSupport {
    static ResourceArchive field_a;
    static int field_b;
    static IndexedSprite[] field_g;
    static String field_e;
    static int field_f;
    static int field_d;
    static RgbSprite field_c;

    final static void writeHighscoreTableRequestPacket(int param0, byte param1, HighscoreTableRequest param2) {
        BitPacketBuffer var3 = null;
        try {
          int var4 = -117 % ((-28 - param1) / 32);
          var3 = WhirlpoolHasher.field_p;
          var3.writeCipheredByte(param0, -18392);
          var3.writeByte(5, (byte) -99);
          var3.writeByte(0, (byte) -88);
          var3.writeShort(param2.field_i, -17402);
          var3.writeByte(param2.field_h, (byte) -127);
          var3.writeByte(param2.field_m, (byte) -99);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "mh.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_a = null;
        field_c = null;
        if (param0 != -9) {
          field_g = (IndexedSprite[]) null;
          field_g = null;
          return;
        }
        field_g = null;
    }

    static {
        field_f = 0;
        field_e = "More suggestions";
    }
}
