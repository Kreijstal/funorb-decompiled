/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScaledAnimationFrameCache extends IntrusiveNode {
    int field_q;
    static int field_l;
    static RgbSprite field_j;
    static String field_o;
    static String field_n;
    CachedSpriteReference[] field_k;
    static RgbSprite field_i;
    static int[] field_m;
    int field_p;

    final static boolean tryLoadAllArchiveGroups(int param0, ResourceArchive param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -37 / ((70 - param0) / 37);
          stackIn_1_0 = param1.tryLoadAllGroups((byte) 59);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("fl.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static void drawStartupOverlay(boolean param0, byte param1) {
        HighscorePlayerNameRecord.drawDialogBackdropAndLayers(false, param0, true);
        if (param1 >= 117) {
          return;
        }
        ScaledAnimationFrameCache.resendPendingHighscoreRequests((byte) -71, -27);
    }

    final static void resendPendingHighscoreRequests(byte param0, int param1) {
        int var3 = 0;
        HighscoreLookupRequest var4 = null;
        HighscoreSubmission var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = DungeonAssault.field_K;
        try {
          var5 = (HighscoreSubmission) (HighscoreSubmissionQueue.field_a.beginBackward(-24172));
          if (param0 >= -74) {
            field_i = (RgbSprite) null;
          }
          while (var5 != null) {
            UsernameLoginCredentials.writeProgressUpdatePacket((byte) -16, var5, param1);
            var5 = (HighscoreSubmission) (HighscoreSubmissionQueue.field_a.nextBackward(4));
          }
          var4 = (HighscoreLookupRequest) (MusicPatchPcmStream.field_n.beginBackward(-24172));
          while (var4 != null) {
            LoginCredentials.writeHighscoreLookupPacket(param1, -124, var4);
            var4 = (HighscoreLookupRequest) (MusicPatchPcmStream.field_n.nextBackward(4));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "fl.B(" + param0 + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_o = null;
        field_m = null;
        field_n = null;
        field_j = null;
        field_i = null;
        if (param0 == 63) {
          return;
        }
        field_l = 29;
    }

    final static IndexedSprite loadFirstIndexedSpriteById(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MusicPatch.decodeSpriteSheetFromArchive(param1, param0 + 2, param3, param2)) {
            return null;
          }
          if (param0 != -1) {
            field_j = (RgbSprite) null;
          }
          stackIn_6_0 = PacketBuffer.buildFirstDecodedIndexedSprite(0);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("fl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    ScaledAnimationFrameCache(int param0, int param1, int param2) {
        this.field_k = new CachedSpriteReference[param2];
        this.field_p = param1;
        this.field_q = param0;
    }

    static {
        field_l = -1;
        field_o = "Age:";
        field_n = "Your dungeon will be destroyed on:<br><%0>";
        field_m = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, 85, 80, 84, -1, 91, -1, -1, -1, 81, 82, 86, -1, -1, -1, -1, -1, -1, -1, -1, 13, -1, -1, -1, -1, 83, 104, 105, 103, 102, 96, 98, 97, 99, -1, -1, -1, -1, -1, -1, -1, 25, 16, 17, 18, 19, 20, 21, 22, 23, 24, -1, -1, -1, -1, -1, -1, -1, 48, 68, 66, 50, 34, 51, 52, 53, 39, 54, 55, 56, 70, 69, 40, 41, 32, 35, 49, 36, 38, 67, 33, 65, 37, 64, -1, -1, -1, -1, -1, 228, 231, 227, 233, 224, 219, 225, 230, 226, 232, 89, 87, -1, 88, 229, 90, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, -1, -1, -1, 101, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 100, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }
}
