/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    volatile AudioMixer[] field_e;
    volatile boolean field_b;
    static ProgressDialog field_d;
    PlatformTaskDispatcher field_h;
    static java.awt.Color field_a;
    volatile boolean field_c;
    static int[] field_g;
    static byte[][][] field_i;
    static String field_f;

    final static void queueStoredAchievementUnlocksAndProgressQuery(byte param0) {
        AchievementUnlockRequest var3 = null;
        int var2 = stellarshard.field_B;
        try {
          var3 = (AchievementUnlockRequest) (ResourceDataSupport.field_a.beginForward(-92));
          while (var3 != null) {
            EmailLoginCredentials.queueAchievementUnlock(var3, 58, 5);
            var3 = (AchievementUnlockRequest) (ResourceDataSupport.field_a.nextForward((byte) 109));
          }
          if (param0 != -125) {
            PcmOutputWorker.queueStoredAchievementUnlocksAndProgressQuery((byte) 102);
          }
          IntrusiveNode.field_f = ByteArrayPoolSupport.queueProgressQuery(5, 0, (byte) -124, 1);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "qf.B(" + param0 + ')');
        }
    }

    public final void run() {
        int var1_int = 0;
        AudioMixer var2 = null;
        int var4 = stellarshard.field_B;
        this.field_c = true;
        try {
          while (!this.field_b) {
            for (var1_int = 0; var1_int < 2; var1_int++) {
              var2 = this.field_e[var1_int];
              if (var2 == null) {
              } else {
                var2.serviceOutput();
              }
            }
            MusicTrackDefinition.sleepMillis((byte) -117, 10L);
            Object var5 = (Object) null;
            StartupUiState.postAwtWakeupEvent(this.field_h, (Object) null, -117);
          }
        } catch (Exception exception) {
          String var6 = (String) null;
          GameEntity.reportClientError(68, (String) null, (Throwable) ((Object) exception));
        } finally {
          this.field_c = false;
        }
    }

    PcmOutputWorker() {
        this.field_e = new AudioMixer[2];
        this.field_b = false;
        this.field_c = false;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -15967) {
          return;
        }
        field_i = (byte[][][]) null;
        field_g = null;
        field_f = null;
        field_d = null;
        field_a = null;
    }

    static {
        field_a = new java.awt.Color(10040319);
        field_f = "Level              ";
    }
}
