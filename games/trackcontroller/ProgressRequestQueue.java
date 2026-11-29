/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressRequestQueue {
    static IntrusiveDeque field_c;
    static long field_b;
    static volatile int idleTicks;

    public static void clearStaticReferences(byte param0) {
        if (param0 > -120) {
          return;
        }
        field_c = null;
    }

    final static void resendPendingProgressRequests(int param0, byte param1) {
        int var3 = 0;
        PendingProgressSubmission var4 = null;
        PendingProgressQuery var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = TrackController.field_F ? 1 : 0;
        try {
          var4 = (PendingProgressSubmission) (field_c.first(param1 - 38));
          while (var4 != null) {
            MovingBlock.writeProgressSubmissionPacket(var4, 0, param0);
            var4 = (PendingProgressSubmission) (field_c.next(param1 - 30));
          }
          if (param1 != 40) {
            ProgressRequestQueue.isAppletStartupMarkerSet((byte) 41);
          }
          var5 = (PendingProgressQuery) (GrowableIntArray.field_e.first(param1 ^ 42));
          while (var5 != null) {
            LevelCatalog.writeProgressQueryPacket(2, var5, param0);
            var5 = (PendingProgressQuery) (GrowableIntArray.field_e.next(10));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var2), "pa.B(" + param0 + ',' + param1 + ')');
        }
    }

    final static boolean isAppletStartupMarkerSet(byte param0) {
        if (param0 != 91) {
          return true;
        }
        return AccountNameAvailabilityValidator.isAppletStartupMarkerSet(9819, CachedArchiveSource.getActiveApplet((byte) 77));
    }

    static {
        field_c = new IntrusiveDeque();
        idleTicks = 0;
    }
}
