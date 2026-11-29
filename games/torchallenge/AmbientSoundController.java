/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AmbientSoundController {
    static int[][][][] field_a;
    static boolean field_b;
    static int[] field_c;
    static int field_e;
    static boolean field_d;

    final static void updateAmbientSoundLoops(int param0) {
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        PcmSample var3 = null;
        int var4 = 0;
        int var6 = 0;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          var4 = -1;
          if (ArchiveRequest.field_r == 0) {
            return;
          }
          NetworkArchiveRequest.updateAmbientSoundSources(-56);
          for (var5 = 0; var5 < 2; var5++) {
            if (TextFieldFrameRenderer.field_u[var5] > 0) {
              TextFieldFrameRenderer.field_u[var5] = TextFieldFrameRenderer.field_u[var5] - 1;
            }
            boolean decompiledFrameRemainder0 = true;
            if (0 >= TowerAndBossState.field_h[var5]) {
              if (SpriteState.field_r[var5] != null &&
                TowerSoundAndEffectState.field_d[var5]) {
                WeightedLruCache.removeChildAudioStream((byte) 15, SpriteState.field_r[var5]);
              }
              TowerSoundAndEffectState.field_d[var5] = false;
            } else {
              var2 = CrossfadingMidiPcmStream.field_p[var5];
              if (TowerEntityAndLevelState.field_g != null &&
                var2 >= 0 &&
                TowerEntityAndLevelState.field_g.length > var2) {
                var1_int = TowerAndBossState.field_h[var5];
                if (SpriteState.field_r[var5] == null) {
                  if (var5 == 0) {
                    var4 = 11;
                  }
                  if (var5 == 1) {
                    var4 = 12;
                  }
                  decompiledFrameRemainder0 = !(var4 < 0);
                  if (decompiledFrameRemainder0) {
                    var3 = LevelSelectionAndSoundState.field_h[var4];
                    SpriteState.field_r[var5] = RawPcmStream.createForPlaybackRate(var3, 100, var1_int);
                    SpriteState.field_r[var5].setLoopCount(-1);
                    SpriteState.field_r[var5].setLoopBounds(0, var3.field_k.length);
                    IntrusiveNode.field_g[var5] = AsyncUrlDownload.registerSoundEffectStream(SpriteState.field_r[var5], 6222);
                    TowerSoundAndEffectState.field_d[var5] = true;
                    TextFieldFrameRenderer.field_u[var5] = 25;
                  }
                }
                if (decompiledFrameRemainder0) {
                  if (!TowerSoundAndEffectState.field_d[var5]) {
                    SpriteState.field_r[var5].setScaledVolume(var1_int);
                    IntrusiveNode.field_g[var5] = AsyncUrlDownload.registerSoundEffectStream(SpriteState.field_r[var5], 6222);
                    TowerSoundAndEffectState.field_d[var5] = true;
                    TextFieldFrameRenderer.field_u[var5] = 25;
                  }
                  if (TowerSoundAndEffectState.field_d[var5] &&
                    TextFieldFrameRenderer.field_u[var5] == 0) {
                    SpriteState.field_r[var5].rampScaledVolume(25, var1_int);
                    TextFieldFrameRenderer.field_u[var5] = 25;
                  }
                }
              }
            }
          }
          if (param0 <= 93) {
            AmbientSoundController.updateAmbientSoundLoops(-56);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "hk.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = (int[][][][]) null;
        if (param0 != 0) {
          field_c = (int[]) null;
        }
    }

    static {
        field_c = new int[3];
        field_a = new int[][][][]{new int[][][]{new int[][]{new int[]{-1, -1}, new int[]{-1, -1}, new int[]{-1, -1}, new int[]{-1, -1}, new int[]{-1, -1}, new int[]{0, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{17, 0}, new int[]{17, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}}}, new int[][][]{new int[][]{new int[]{-1, -1}, new int[]{-1, -1}, new int[]{-1, -1}, new int[]{-1, -1}, new int[]{-1, -1}, new int[]{4, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{5, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{3, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{0, 0}}, new int[][]{new int[]{-1, 0}}}, new int[][][]{new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{0, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{0, 0}}, new int[][]{new int[]{-1, 0}}, new int[][]{new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{-1, 0}, new int[]{0, 0}}}};
        field_b = false;
    }
}
