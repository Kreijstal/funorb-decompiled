/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineSplashSound {
    static boolean field_a;
    static String field_b;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        int var1 = 77 % ((58 - param0) / 41);
    }

    final static void playRandomMineSplash(int param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = MinerDisturbance.field_ab;
        try {
          if (param0 != 100) {
            MineSplashSound.playRandomMineSplash(26);
          }
          var1_int = 0;
          while (true) {
            if (var1_int >= 3) {
              return;
            }
            if (null != LoadingStatusDisplay.field_a[var1_int] &&
              !LoadingStatusDisplay.field_a[var1_int].isSamplePositionOutOfRange()) {
              var1_int++;
              continue;
            }
            break;
          }
          LoadingStatusDisplay.field_a[var1_int] = RawPcmStream.createForPlaybackRate(PlaceIronOreEditorTool.field_a[BufferedSocket.nextGameRandomInt((byte) -73, 5) + 25], 100, EmailLoginCredentials.field_f);
          TextLineMetrics.registerSoundEffectStream(1963987425, LoadingStatusDisplay.field_a[var1_int]);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "gm.B(" + param0 + ')');
        }
    }

    static {
        field_a = false;
        field_c = "Loading music";
        field_b = "ON";
    }
}
