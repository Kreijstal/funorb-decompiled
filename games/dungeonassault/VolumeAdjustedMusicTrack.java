/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VolumeAdjustedMusicTrack {
    static String field_c;
    static NormalMappedSprite field_g;
    static boolean field_d;
    static long field_e;
    static int field_a;
    MusicTrack field_b;
    int field_f;

    final static void closeGameAudioOutputs(int param0) {
        if (param0 != 96) {
          return;
        }
        if (null != DecodedSpritePixelBuffers.field_n) {
          DecodedSpritePixelBuffers.field_n.dispose();
          if (null != AchievementIconEntry.field_n) {
            AchievementIconEntry.field_n.dispose();
            return;
          }
          return;
        }
        if (null == AchievementIconEntry.field_n) {
          return;
        }
        AchievementIconEntry.field_n.dispose();
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 96) {
          return;
        }
        field_c = null;
        field_g = null;
    }

    VolumeAdjustedMusicTrack(MusicTrack param0, int param1) {
        try {
          this.field_f = param1;
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "wh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static BinaryBitmapFont decodeAlphaMaskFont(byte[] param0, byte param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_4_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -122) {
            VolumeAdjustedMusicTrack.clearStaticReferences(-53);
          }
          if (param0 == null) {
            stackIn_4_0 = null;
            return (BinaryBitmapFont) (stackIn_4_0);
          }
          var2 = new BinaryBitmapFont(param0, MusicPatchPcmStream.field_t, RichTextLayout.field_g, DecodedSpriteMetrics.field_f, DialControlRenderer.field_k, DecodedSpritePixelBuffers.field_q);
          SpriteDecodeBufferCleanup.clearDecodedSpriteBuffers(500);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("wh.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = 96;
        field_c = "Select rooms to place from the panel on the left";
    }
}
