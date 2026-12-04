/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ServerReplyDispatcher {
    static String field_b;
    static int field_c;
    static String field_a;
    static int field_e;
    static String field_f;
    static String field_d;

    final static void dispatchServerReply(byte param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        IncomingGamePacketReader var3_ref_j = null;
        int var3 = 0;
        int var4_int = 0;
        PendingConnectionRequest var4 = null;
        Object var5 = null;
        int var6 = 0;
        BitPacketBuffer var8 = null;
        byte[] var12 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 > -40) {
            return;
          }
          var8 = SoundCache.field_f;
          var2 = var8.readUnsignedByte(-11);
          if (var2 == 0) {
            var3_ref_j = (IncomingGamePacketReader) (ArithmeticCombineTextureFilter.field_C.beginBackward((byte) 100));
            if (var3_ref_j == null) {
              TileTextureFilter.closeGameServiceSocket((byte) -61);
              return;
            }
            var4_int = var8.readUnsignedByte(-11);
            if (var4_int != 0) {
              var12 = new byte[var4_int];
              var8.readBytes(0, var12, var4_int, -89);
            } else {
              var5 = null;
            }
            var8.position = var8.position + 4;
            if (!var8.verifyTrailingCrc32(-4111)) {
              TileTextureFilter.closeGameServiceSocket((byte) 94);
              return;
            }
            var3_ref_j.unlink(2);
            return;
          }
          if (1 != var2) {
            HuffmanCodec.reportClientError((Throwable) null, "A1: " + RotationQuaternion.formatIncomingPacketDiagnostics(122), 0);
            TileTextureFilter.closeGameServiceSocket((byte) 117);
            return;
          }
          var3 = var8.readInt(true);
          var4 = (PendingConnectionRequest) (ShapeDrawingTextureFilter.field_B.beginBackward((byte) 100));
          while (var4 != null) {
            if (var3 != var4.field_q) {
              var4 = (PendingConnectionRequest) (ShapeDrawingTextureFilter.field_B.nextBackward(29));
              continue;
            }
            break;
          }
          if (var4 != null) {
            var4.unlink(2);
            return;
          }
          TileTextureFilter.closeGameServiceSocket((byte) 87);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "to.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_b = null;
        field_d = null;
        if (param0 <= 73) {
          field_d = (String) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_b = "Lost";
        field_c = 0;
        field_e = 0;
        field_d = "At the bottom of this level is a puller block. It sucks you towards it, but won't harm you if you touch it. Later levels also have pusher blocks (which are yellow). Notice that one of the blocks on this level is only there half the time? That's a phased block; it still needs painting, though!";
        field_f = "-<%0>";
        field_a = "You can ask to join this game";
    }
}
