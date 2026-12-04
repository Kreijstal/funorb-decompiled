/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FlightGameAndAccountPacketState {
    static int field_b;
    static boolean[] field_a;
    static FlightSession flightSession;

    final static void writeRankingQuery(int param0, byte param1, FullscreenUnavailableAndAccountState param2) {
        try {
          if (param1 != -92) {
            FlightGameAndAccountPacketState.clearStaticReferences((byte) -18);
          }
          CipherPacketBuffer var3 = LegacyOpenGlCubeTexture.outgoingPacket;
          var3.writeCipheredOpcode(param1 ^ -33, param0);
          var3.writeByte(param1 - 1336879868, param2.field_l);
          var3.writeByte(-1336879960, param2.field_f);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "sg.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean pollMasterArchiveIndex(int param0) {
        if (param0 <= 107) {
          FlightGameAndAccountPacketState.clearStaticReferences((byte) 52);
          return OpenGlClientVertexSource.field_c.loadMasterIndex(117);
        }
        return OpenGlClientVertexSource.field_c.loadMasterIndex(117);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 102) {
          flightSession = (FlightSession) null;
          flightSession = null;
          field_a = null;
          return;
        }
        flightSession = null;
        field_a = null;
    }

    static {
    }
}
