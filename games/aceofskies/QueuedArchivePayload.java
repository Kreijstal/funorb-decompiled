/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QueuedArchivePayload extends IntrusiveNode {
    static int field_f;
    long field_e;
    int field_i;
    static String field_g;
    byte[] field_h;

    public static void clearStaticReferences(int param0) {
        field_g = null;
        if (param0 != 256) {
          QueuedArchivePayload.clearStaticReferences(11);
        }
    }

    QueuedArchivePayload(long param0, int param1, byte[] param2) {
        try {
          this.field_h = param2;
          this.field_i = param1;
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "m.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void playClientMusicTrack(MusicTrack param0, int param1, boolean param2) {
        try {
          if (param1 != 27966) {
            MusicTrack var4 = (MusicTrack) null;
            QueuedArchivePayload.playClientMusicTrack((MusicTrack) null, 18, false);
          }
          GraphicsRenderer.changeMusicTrack(param0, (byte) -109, param2, 256);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "m.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_g = "Open in popup window";
    }
}
