/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteDecodeBufferCleanup {
    static int field_b;
    static ResourceArchive field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -73) {
          SpriteDecodeBufferCleanup.clearStaticReferences((byte) -37);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void clearDecodedSpriteBuffers(int param0) {
        if (param0 == 500) {
          MusicPatchPcmStream.field_t = null;
          CachedResourceArchiveFactory.field_b = null;
          DialControlRenderer.field_k = null;
          DecodedSpriteMetrics.field_f = null;
          RichTextLayout.field_g = null;
          DecodedSpritePixelBuffers.field_q = (byte[][]) null;
          return;
        }
        field_a = (ResourceArchive) null;
        MusicPatchPcmStream.field_t = null;
        CachedResourceArchiveFactory.field_b = null;
        DialControlRenderer.field_k = null;
        DecodedSpriteMetrics.field_f = null;
        RichTextLayout.field_g = null;
        DecodedSpritePixelBuffers.field_q = (byte[][]) null;
    }

    static {
        field_b = 500;
    }
}
