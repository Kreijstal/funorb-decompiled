/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    volatile boolean field_e;
    volatile boolean field_d;
    volatile AudioOutput[] field_g;
    PlatformTaskDispatcher field_b;
    static MusicTrack field_f;
    static String field_a;
    static PcmSample[] field_c;

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = HostileSpawn.field_I ? 1 : 0;
        this.field_e = true;
        try {
          while (!this.field_d) {
            for (var1_int = 0; var1_int < 2; var1_int++) {
              var2 = this.field_g[var1_int];
              if (var2 != null) {
                var2.serviceOutput();
              }
            }
            InvasionMissionScript.sleepMillis(10L, (byte) -49);
            Object var5 = (Object) null;
            ClientAwtAndPacketSupport.postAwtWakeupEvent(this.field_b, 1001, (Object) null);
          }
        } catch (Exception exception) {
          String var6 = (String) null;
          PendingHighscoreLookup.reportClientError((byte) -125, (String) null, (Throwable) ((Object) exception));
        } finally {
          this.field_e = false;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        if (param0 != 60) {
          return;
        }
        field_f = null;
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    final static float moveFloatTowardTarget(byte param0, float param1, float param2, float param3) {
        if (param0 > 0) {
          field_c = (PcmSample[]) null;
        }
        if (!(param2 < param1)) {
          if (param2 > param1) {
            param2 = param2 - param3;
            if (param2 < param1) {
              param2 = param1;
            }
          }
        } else {
          param2 = param2 + param3;
          if (param1 < param2) {
            param2 = param1;
          }
        }
        return param2;
    }

    PcmOutputWorker() {
        this.field_g = new AudioOutput[2];
        this.field_d = false;
        this.field_e = false;
    }

    static {
        field_a = "Player Name: ";
        field_c = new PcmSample[]{};
    }
}
