/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaiderTypeDefinitions {
    static RaiderDefinition[] field_b;
    static String field_a;
    static String field_d;
    static SoundEffect[] field_c;

    final static void writeBinaryServiceLookupPacket(int param0, byte param1) {
        CipherPacketBuffer var2 = DungeonRoomType.field_B;
        var2.writeCipheredByte((byte) -88, param0);
        if (param1 > 66) {
          var2.writeByte(6, 1);
          var2.writeByte(6, 0);
          return;
        }
        field_a = (String) null;
        var2.writeByte(6, 1);
        var2.writeByte(6, 0);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        if (param0 == 35) {
          field_a = null;
          field_b = null;
          return;
        }
        field_d = (String) null;
        field_a = null;
        field_b = null;
    }

    static {
        field_d = "Spy";
        field_b = new RaiderDefinition[35];
        field_a = "Confirm Email:";
    }
}
