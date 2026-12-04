/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingConnectionRequest extends IntrusiveNode {
    byte[] field_p;
    int field_q;
    static String[][] field_u;
    static int[] field_r;
    static int field_w;
    static int[] field_s;
    static int field_v;
    static volatile int field_o;
    static int field_n;
    static boolean field_t;

    final static void buildLookAtCameraTransform(boolean param0, int param1, int param2, int[] param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10) {
        double var17 = 0.0;
        double[] var21 = null;
        double[] var20 = null;
        double[] var19 = null;
        double var17Lifetime1;
        double var17Lifetime2;
        param3[0] = param6;
        param3[1] = param4;
        param3[2] = param2;
        double var11_double = (double)(-param6 + param1);
        double var13 = (double)(-param4 + param5);
        double var15 = (double)(-param2 + param7);
        if (param0) {
          return;
        }
        try {
          var17 = Math.sqrt(var13 * var13 + var11_double * var11_double + var15 * var15);
          param3[9] = (int)(var11_double / var17 * 65536.0);
          param3[11] = (int)(var15 / var17 * 65536.0);
          param3[10] = (int)(65536.0 * (var13 / var17));
          var21 = new double[3];
          var20 = var21;
          var19 = var20;
          var19[0] = -((double)param10 * var15) + var13 * (double)param9;
          var19[1] = var15 * (double)param8 - var11_double * (double)param9;
          var19[2] = var11_double * (double)param10 - (double)param8 * var13;
          var17Lifetime1 = Math.sqrt(var21[2] * var21[2] + (var21[1] * var21[1] + var21[0] * var21[0]));
          param3[5] = (int)(var21[2] / var17Lifetime1 * DelegatingCanvas.field_f);
          param3[3] = (int)(var21[0] / var17Lifetime1 * DelegatingCanvas.field_f);
          param3[4] = (int)(var21[1] / var17Lifetime1 * DelegatingCanvas.field_f);
          var19[0] = -(var15 * (double)param3[4]) + (double)param3[5] * var13;
          var19[1] = -(var11_double * (double)param3[5]) + (double)param3[3] * var15;
          var19[2] = -(var13 * (double)param3[3]) + (double)param3[4] * var11_double;
          var17Lifetime2 = Math.sqrt(var21[2] * var21[2] + (var21[0] * var21[0] + var21[1] * var21[1]));
          param3[6] = (int)(var21[0] / var17Lifetime2 * DelegatingCanvas.field_f);
          param3[7] = (int)(var21[1] / var17Lifetime2 * DelegatingCanvas.field_f);
          param3[8] = (int)(var21[2] / var17Lifetime2 * DelegatingCanvas.field_f);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "hn.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ')');
        }
    }

    private PendingConnectionRequest() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(byte param0) {
        field_s = null;
        if (param0 < 10) {
          return;
        }
        field_u = (String[][]) null;
        field_r = null;
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_u = new String[][]{new String[]{"Paint blocks purple!"}, new String[]{"Coins = Points!!"}, new String[]{"Fan = Highjump!"}, new String[]{"Double Tap jump = use jetpack!", "Glue Block = No jump!"}, new String[]{"Teleport to reach top!", "Break cracked blocks to finish!"}, new String[]{"Press <img=14> / <img=15> rotate camera!", "Land on bomb block to detonate!"}, new String[]{"Press <img=6> / <img=13> to use dynamite!", "Stars are checkpoints for the level!"}, new String[]{"Skull block = Death!", "Collect 1-Up for extra life!"}, new String[]{"Use up blue paint!", "Compass = level view!"}, new String[]{"Puller block will attract you!", "Paint phasing block when solid!"}};
        field_r = new int[256];
        for (var1 = 0; var1 < 256; var1++) {
          var0 = var1;
          for (var2 = 0; var2 < 8; var2++) {
            if ((var0 & 1) == 1) {
              var0 = -306674912 ^ var0 >>> 1;
            } else {
              var0 = var0 >>> 1;
            }
          }
          field_r[var1] = var0;
        }
        field_o = 0;
        field_n = -1;
        field_v = 45;
    }
}
