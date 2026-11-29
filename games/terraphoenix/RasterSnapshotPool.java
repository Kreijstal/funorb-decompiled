/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterSnapshotPool {
    static IntrusiveDeque field_a;
    static String field_c;
    static int field_b;

    final static Sprite[] loadSpriteFramesById(int param0, boolean param1, int param2, Archive param3) {
        RuntimeException var4 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!DualLinkNode.decodeArchivedSpriteSheet(param0, param2, param3, true)) {
            return null;
          }
          if (param1) {
            RasterSnapshotPool.getActiveAccountName((byte) 72);
          }
          stackIn_6_0 = MeshMaterial.buildDecodedRgbSpriteFrames(-9);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("pb.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static String getActiveAccountName(byte param0) {
        if (IsaacCipher.field_f == SectorCacheStore.field_d) {
          return DelayedGamePacket.field_m;
        }
        if (param0 != -47) {
          return (String) null;
        }
        if (MissionDebriefLabels.field_a == SectorCacheStore.field_d) {
          return DualLinkNode.field_l;
        }
        if (FrameTimer.field_a.hasValidationResponse(param0 ^ 78)) {
          return VerticalScrollbar.field_Hb;
        }
        return DualLinkNode.field_l;
    }

    public static void clearRasterSnapshotPool(int param0) {
        field_c = null;
        field_a = null;
        if (param0 != -22970) {
          RasterSnapshotPool.getActiveAccountName((byte) -7);
        }
    }

    static {
        field_a = new IntrusiveDeque();
        field_c = "Please check if address is correct";
    }
}
