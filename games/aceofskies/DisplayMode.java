/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    static String field_c;
    static int field_e;
    int field_f;
    int field_d;
    int field_a;
    int field_b;
    static int[] field_g;

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_c = null;
        if (param0 <= 109) {
          field_g = (int[]) null;
        }
    }

    final static boolean ensureIncomingPacketPayload(int param0) {
        if (~ArchiveRequest.field_s == param0) {
          if (!RasterStateSnapshot.pollIncomingBytes(1, true)) {
            return false;
          }
          ArchiveRequest.field_s = IntKeyLookup.incomingPacket.readUnsignedByte(43);
          IntKeyLookup.incomingPacket.position = 0;
        }
        if (ArchiveRequest.field_s == -2) {
          if (RasterStateSnapshot.pollIncomingBytes(2, true)) {
            ArchiveRequest.field_s = IntKeyLookup.incomingPacket.readUnsignedShort((byte) 0);
            IntKeyLookup.incomingPacket.position = 0;
            return RasterStateSnapshot.pollIncomingBytes(ArchiveRequest.field_s, true);
          }
          return false;
        }
        return RasterStateSnapshot.pollIncomingBytes(ArchiveRequest.field_s, true);
    }

    static {
        field_c = "Connection timed out. Please try using a different server.";
        field_e = 0;
    }
}
