/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    TextHotspotBounds field_e;
    static BufferedRandomAccessFile[] field_o;
    int field_n;
    int field_i;
    int field_j;
    static int field_m;
    static byte[][] field_k;
    static int field_f;
    static TrackerMusicModule field_g;
    int field_l;
    int field_h;

    public static void clearDeclaredStaticReferences(int param0) {
        field_k = (byte[][]) null;
        if (param0 != 0) {
          return;
        }
        field_o = null;
        field_g = null;
    }

    final static void playTrackerMusicImmediately(int param0, TrackerMusicModule param1) {
        try {
          if (param0 != 50) {
            TextHotspotBounds.clearDeclaredStaticReferences(87);
          }
          PasswordFieldPainter.switchTrackerMusic(82, 0, 0, param1);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "bl.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_n = param2;
        this.field_h = param0;
        this.field_j = param4;
        this.field_l = param1;
        this.field_i = param3;
    }

    static {
        field_k = new byte[50][];
    }
}
