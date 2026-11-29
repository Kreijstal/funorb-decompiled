/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VineAndMusicSupport {
    static int field_b;
    static AccountNameEncodingAndStartupState field_c;
    static int field_d;
    static int[] field_a;

    final static void resetVineParticles(int param0) {
        int var1_int = 0;
        int var2 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var1_intLifetime1;
        try {
          for (var1_int = 0; var1_int < 17; var1_int++) {
            HuffmanDecoder.field_d[var1_int].field_e[0] = (float)(-(10 * var1_int) + 320);
            HuffmanDecoder.field_d[var1_int].field_e[1] = (float)(-20 - 20 * var1_int);
            HuffmanDecoder.field_d[var1_int].field_i[0] = (float)(320 - 10 * var1_int);
            HuffmanDecoder.field_d[var1_int].field_i[1] = (float)(-20 - 20 * var1_int);
            HuffmanDecoder.field_d[var1_int].field_f[0] = 0.0f;
            HuffmanDecoder.field_d[var1_int].field_f[1] = 1000.0f;
          }
          var1_intLifetime1 = -38 / ((param0 - 78) / 46);
          TextHotspotBounds.field_f = 640;
          LabeledWidgetContainer.field_D = 640;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fl.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        if (param0 != -45) {
          VineAndMusicSupport.clearStaticReferences((byte) 31);
        }
    }

    final static void increaseMusicVolume(int param0) {
        if (~IsaacRandom.field_e > param0) {
          RankingAndMusicSupport.setMusicVolume(-1, 32 + IsaacRandom.field_e);
          return;
        }
        RankingAndMusicSupport.setMusicVolume(-1, 256);
    }

    static {
        field_a = new int[11];
        field_c = new AccountNameEncodingAndStartupState();
    }
}
