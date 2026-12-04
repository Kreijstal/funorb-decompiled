/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ProgressRequestSupport extends DualLinkNode {
    static int[] field_v;
    static String field_w;

    final static void resendPendingProgressRequests(boolean param0, int param1) {
        int var3 = 0;
        ProgressUpdateRequest var4 = null;
        ProgressLookupRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = DungeonAssault.field_K;
        try {
          if (!param0) {
            ProgressRequestSupport.resendPendingProgressRequests(true, -24);
          }
          var4 = (ProgressUpdateRequest) (DebouncedFieldValidator.field_a.beginBackward(-24172));
          while (var4 != null) {
            MenuTextAndBackdropSupport.writeProgressUpdatePacket(param1, var4, true);
            var4 = (ProgressUpdateRequest) (DebouncedFieldValidator.field_a.nextBackward(4));
          }
          var5 = (ProgressLookupRequest) (DiskCacheWorker.field_i.beginBackward(-24172));
          while (var5 != null) {
            GameRequestBuffers.writeProgressLookupPacket((byte) 11, param1, var5);
            var5 = (ProgressLookupRequest) (DiskCacheWorker.field_i.nextBackward(4));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ko.M(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 >= -65) {
          return;
        }
        field_v = null;
        field_w = null;
    }

    ProgressRequestSupport() {
    }

    static {
        field_v = new int[8192];
        field_w = "Requires two hits.";
    }
}
