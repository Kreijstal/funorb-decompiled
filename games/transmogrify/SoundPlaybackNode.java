/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundPlaybackNode extends IntrusiveNode {
    int field_k;
    static String field_h;
    IntrusiveNode field_i;
    static LeaderboardPlayerEntry[] field_l;
    PcmSampleStream field_j;
    static TileRack submissionRack;

    SoundPlaybackNode(PcmSampleStream param0, IntrusiveNode param1) {
        try {
          this.field_j = param0;
          this.field_k = param0.getTargetVolume();
          this.field_i = param1;
          this.field_j.setVolume(128 + MusicPatchNode.field_g * this.field_k >> 8);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "od.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        submissionRack = null;
        field_h = null;
        if (!param0) {
          return;
        }
        field_l = null;
    }

    static {
        int var0 = 0;
        field_l = new LeaderboardPlayerEntry[255];
        for (var0 = 0; var0 < field_l.length; var0++) {
          field_l[var0] = new LeaderboardPlayerEntry();
        }
        submissionRack = new TileRack(12, 34, 114);
    }
}
