/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementUnlockState {
    static int field_e;
    static int field_d;
    static boolean field_a;
    static int field_b;
    static int field_c;

    final static ArchiveFileKeyRequest queueArchiveFileKeyRequest(int param0, int param1, int param2, int param3) {
        ArchiveFileKeyRequest var4 = new ArchiveFileKeyRequest();
        if (param2 == 27375) {
          var4.field_k = param1;
          var4.field_l = param3;
          ContactRosterEntry.field_nb.addFirst((byte) 54, var4);
          ArchiveConnectionProgress.sendArchiveFileKeyRequest(var4, true, param0);
          return var4;
        }
        AchievementUnlockState.queueArchiveFileKeyRequest(5, -19, -58, -17);
        var4.field_k = param1;
        var4.field_l = param3;
        ContactRosterEntry.field_nb.addFirst((byte) 54, var4);
        ArchiveConnectionProgress.sendArchiveFileKeyRequest(var4, true, param0);
        return var4;
    }

    final static void resendRankingRequests(int param0, int param1) {
        int var3 = 0;
        RankingRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Torquing.field_u;
        try {
          var4 = (RankingRequest) (RankingRequestQueue.field_c.beginBackward(param1 + 21386));
          if (param1 != -21386) {
            return;
          }
          while (var4 != null) {
            RankingRequestWriter.sendRankingRequest(true, param0, var4);
            var4 = (RankingRequest) (RankingRequestQueue.field_c.nextBackward(param1 - 2673));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2), "fa.A(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_d = 5;
        field_e = -1;
        field_a = false;
    }
}
