/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    static String field_i;
    static RgbSprite field_h;
    volatile boolean field_d;
    static int[] field_b;
    static String field_e;
    static double field_g;
    static int field_f;
    static double[] field_a;
    volatile AudioOutput[] field_k;
    PlatformTaskDispatcher field_c;
    volatile boolean field_j;

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_a = null;
        field_i = null;
        field_e = null;
        field_b = null;
        int var1 = -119 % ((-13 - param0) / 55);
    }

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = Confined.field_J ? 1 : 0;
        this.field_j = true;
        try {
          while (!this.field_d) {
            for (var1_int = 0; 2 > var1_int; var1_int++) {
              var2 = this.field_k[var1_int];
              if (var2 != null) {
                var2.serviceOutput();
              }
            }
            GameEffectAndFrameSupport.sleepMillis(1, 10L);
            ShockwaveBlast.postAwtWakeupEvent((Object) null, 1001, this.field_c);
          }
        } catch (Exception exception) {
          String var5 = (String) null;
          ShockwaveBlast.reportClientError((String) null, true, (Throwable) ((Object) exception));
        } finally {
          this.field_j = false;
        }
    }

    final static void sortRankingRowRange(int param0, int param1, int param2, int param3, byte param4, int param5, boolean param6) {
        int var11 = 0;
        int incrementValue$0 = 0;
        int stackIn_23_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        var14 = Confined.field_J ? 1 : 0;
        try {
          if (param0 >= param5) {
            return;
          }
          if (1 + param0 >= param3) {
            return;
          }
          if (5 + param0 < param3 &&
            param1 != param2) {
            var7_int = (param2 & param1 & 1) + ((param2 >> 1) + (param1 >> 1));
            var8 = param0;
            var9 = param2;
            var10 = param1;
            for (var11 = param0; var11 < param3; var11++) {
              var12 = ContentTransitionDialog.field_rb[var11];
              if (!param6) {
                stackIn_23_0 = ClusterMissile.field_cb[var12];
              } else {
                stackIn_23_0 = AchievementUnlockEvent.field_n[var12];
              }
              var13 = stackIn_23_0;
              if (var7_int < var13) {
                ContentTransitionDialog.field_rb[var11] = ContentTransitionDialog.field_rb[var8];
                incrementValue$0 = var8;
                var8++;
                ContentTransitionDialog.field_rb[incrementValue$0] = var12;
                if (var9 > var13) {
                  var9 = var13;
                }
              } else {
                if (var13 > var10) {
                  var10 = var13;
                }
              }
            }
            PcmOutputWorker.sortRankingRowRange(param0, var9, param2, var8, param4, param5, param6);
            PcmOutputWorker.sortRankingRowRange(var8, param1, var10, param3, (byte) 92, param5, param6);
            return;
          }
          for (var7_intLifetime1 = param3 - 1; param0 < var7_intLifetime1; var7_intLifetime1--) {
            for (var8Lifetime1 = param0; var8Lifetime1 < var7_intLifetime1; var8Lifetime1++) {
              var9Lifetime1 = ContentTransitionDialog.field_rb[var8Lifetime1];
              var10Lifetime1 = ContentTransitionDialog.field_rb[var8Lifetime1 + 1];
              if (EntityShieldEffects.rankingRowPrecedes(-124, var10Lifetime1, param6, var9Lifetime1)) {
                ContentTransitionDialog.field_rb[var8Lifetime1] = var10Lifetime1;
                ContentTransitionDialog.field_rb[1 + var8Lifetime1] = var9Lifetime1;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var7), "sb.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    PcmOutputWorker() {
        this.field_k = new AudioOutput[2];
        this.field_d = false;
        this.field_j = false;
    }

    static {
        field_i = "Cancel";
        field_b = new int[]{100, 100, 100, 200, 200, 300, 500, 100, 300, 1000, 100, 100, 200, 300, 100, 100, 300, 500, 1000, 200};
        field_a = new double[]{8.0, 8.0, 5.0, 5.0};
        field_e = "Good morning.#Awakening from cryogenic inertia cocoon.";
        field_f = 51;
    }
}
