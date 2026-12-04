/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScorchSpriteDataState {
    static SpriteData[] scorchSpriteData;
    static int field_a;

    final static void writeRsaPacketPayload(java.math.BigInteger param0, java.math.BigInteger param1, PacketBuffer param2, PacketBuffer param3, int param4) {
        try {
          SmokeParticle.writeEncryptedCredentialBlocks(param3.payload, param2, 25215, param0, param3.position, param1, 0);
          if (param4 < 34) {
            ScorchSpriteDataState.clearStaticReferences((byte) -87);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gn.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -72) {
          ScorchSpriteDataState.clearStaticReferences((byte) 7);
          scorchSpriteData = null;
          return;
        }
        scorchSpriteData = null;
    }

    static {
        field_a = 256;
    }
}
