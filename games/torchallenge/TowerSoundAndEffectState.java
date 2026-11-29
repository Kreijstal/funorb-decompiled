/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerSoundAndEffectState {
    static boolean[] field_d;
    static Sprite[] field_f;
    static int field_e;
    static long field_c;
    static String field_a;
    static boolean field_b;

    public static void resetStaticState(boolean param0) {
        if (param0) {
          field_b = false;
        }
        field_d = null;
        field_f = null;
        field_a = null;
    }

    final static void playIndexedTowerSound(int param0, int param1, int param2) {
        if (param2 > -49) {
          return;
        }
        PcmSample var3 = TowerLevelSession.field_c[param1][param0];
        int var4 = RankingAndTowerRenderState.field_c[param1][param0];
        ClientTimingAndPlayback.playSoundEffectAtRate(-127, var3, var4);
    }

    final static int hashCp1252Text(byte param0, CharSequence param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        CharSequence var6 = null;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = param1.length();
          var3 = 0;
          for (var4 = 0; var4 < var2_int; var4++) {
            var3 = (var3 << 5) - var3 + NoticeAndArchiveSupport.encodeCp1252Character((byte) -126, param1.charAt(var4));
          }
          if (param0 != 68) {
            var6 = (CharSequence) null;
            TowerSoundAndEffectState.hashCp1252Text((byte) -60, (CharSequence) null);
          }
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("wh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
        field_d = new boolean[]{false, false};
        field_e = 0;
        field_a = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
    }
}
