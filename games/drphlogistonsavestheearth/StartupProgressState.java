/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupProgressState {
    static IndexedSprite field_g;
    static IndexedSprite[] field_c;
    static int[] field_e;
    static int field_f;
    static IndexedSprite[] field_b;
    static String field_d;
    static char[] field_a;
    static String field_h;

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_e = null;
        field_b = null;
        field_h = null;
        field_d = null;
        field_c = null;
        if (param0 == 120) {
          field_a = null;
          return;
        }
    }

    final static void playPcmSample(boolean param0, PcmSample param1) {
        if (param1 == null) {
          return;
        }
        try {
          if (param0) {
            field_a = (char[]) null;
          }
          PacketBuffer.queueSoundSamplePlayback(-1630758008, PcmSampleStream.createForPlaybackRate(param1, 100, 96));
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "we.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setLoadingProgress(String param0, int param1, float param2) {
        try {
          if (param1 >= -75) {
            field_b = (IndexedSprite[]) null;
          }
          ClientInterfaceState.field_d = param2;
          DequeCursor.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "we.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_f = 0;
        field_e = new int[75];
        field_d = "Open in popup window";
        field_a = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
        field_h = "Fastest";
    }
}
