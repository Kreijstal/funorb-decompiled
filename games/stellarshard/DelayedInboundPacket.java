/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedInboundPacket extends IntrusiveNode {
    static ArchiveLoadingProgress field_n;
    static PlatformTaskDispatcher field_p;
    long field_m;
    byte[] field_l;
    static Sprite[] field_k;
    int field_o;

    final static boolean isLoginStartupAllowed(int param0) {
        if (param0 > -10) {
          DelayedInboundPacket.pollArchiveServices(-118);
          return true;
        }
        return true;
    }

    public static void clearPacketSupportReferences(boolean param0) {
        field_p = null;
        if (param0) {
          DelayedInboundPacket.pollArchiveServices(64);
          field_k = null;
          field_n = null;
          return;
        }
        field_k = null;
        field_n = null;
    }

    final static int pollArchiveServices(int param0) {
        RadixParsingSupport.field_c.pollArchiveSources((byte) -123);
        if (param0 != 0) {
          field_p = (PlatformTaskDispatcher) null;
          if (!QuickChatPhrase.field_v.pollNetwork(26348)) {
            return ArchiveLoadStep.pollArchiveConnectionHandshake((byte) 35);
          }
          return 0;
        }
        if (!QuickChatPhrase.field_v.pollNetwork(26348)) {
          return ArchiveLoadStep.pollArchiveConnectionHandshake((byte) 35);
        }
        return 0;
    }

    final static void resendQueuedRankingRequests(int param0, int param1) {
        int var3 = 0;
        PendingRankingRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = stellarshard.field_B;
        try {
          var4 = (PendingRankingRequest) (ByteStorage.field_c.beginForward(-79));
          if (param1 > -49) {
            return;
          }
          while (var4 != null) {
            ValidationStatusIcon.writeRankingRequestPacket(var4, param0, (byte) 107);
            var4 = (PendingRankingRequest) (ByteStorage.field_c.nextForward((byte) 95));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "fa.B(" + param0 + ',' + param1 + ')');
        }
    }

    DelayedInboundPacket(long param0, int param1, byte[] param2) {
        try {
          this.field_m = param0;
          this.field_l = param2;
          this.field_o = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "fa.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
