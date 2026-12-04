/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NearestTextureFilterState {
    static TextureFilter field_a;
    static int field_b;

    final static void removeSoundPlayback(int param0, SoundPlayback param1) {
        if (param1 == null ||
          null == param1.field_g) {
          return;
        }
        try {
          if (param0 != 50) {
            field_b = -46;
          }
          ProceduralTextureNode.removePlaybackFromMixer(param1, -98);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jp.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_a = (TextureFilter) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_a = new TextureFilter();
        field_b = 50;
    }
}
