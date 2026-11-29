/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RosterEntryAndVolumeSupport {
    boolean field_e;
    static long field_f;
    static String field_c;
    String field_g;
    static Sprite field_d;
    static boolean field_b;
    String field_a;
    static int field_h;
    static LevelEntity field_i;
    static int field_k;
    static int field_j;

    final static void setGameSoundVolume(int param0, byte param1) {
        SoundEffectPlayback var2 = null;
        int var3 = 0;
        boolean stackIn_15_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        SoundEffectPlayback var2Lifetime1;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          ArchiveRequest.field_r = param0;
          if (param1 < 66) {
            return;
          }
          var2 = (SoundEffectPlayback) (BenefitsButtonHighlight.field_e.first((byte) 107));
          while (var2 != null) {
            if (var2.field_k.isLinked(11163)) {
              var2.field_n.setVolume(128 + ArchiveRequest.field_r * var2.field_l >> 8);
            } else {
              var2.unlink(true);
            }
            var2 = (SoundEffectPlayback) (BenefitsButtonHighlight.field_e.next(-270));
          }
          if (null == TorChallenge.field_I) {
            return;
          }
          var2Lifetime1 = (SoundEffectPlayback) (TorChallenge.field_I.first((byte) 119));
          while (var2Lifetime1 != null) {
            stackIn_15_0 = var2Lifetime1.field_k.isLinked(11163);
            if (stackIn_15_0) {
              var2Lifetime1.field_n.setVolume(128 + ArchiveRequest.field_r * var2Lifetime1.field_l >> 8);
            } else {
              var2Lifetime1.unlink(true);
            }
            var2Lifetime1 = (SoundEffectPlayback) (TorChallenge.field_I.next(-270));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "vk.A(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 111 % ((-3 - param0) / 47);
        field_d = null;
        field_i = null;
        field_c = null;
    }

    static {
        field_c = "Play the game without logging in just yet";
        field_b = false;
    }
}
