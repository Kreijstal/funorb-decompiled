/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingAchievementSubmission extends IntrusiveNode {
    int field_i;
    int field_j;
    static String field_m;
    int field_k;
    int field_o;
    static int[] field_p;
    int field_l;
    int field_n;

    final static boolean isAccountNameValidationActive(byte param0) {
        if (param0 != 41) {
          field_p = (int[]) null;
        }
        return IntHashTable.field_b == ProgressDialog.field_X ? true : false;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 29211) {
          return;
        }
        field_m = null;
        field_p = null;
    }

    final static byte[] whirlpoolDigest(int param0, byte[] param1, int param2, int param3) {
        int var5_int = 0;
        byte[] var4 = null;
        int var7 = 0;
        byte[] var8 = null;
        byte[] stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        WhirlpoolDigest var5 = null;
        byte[] var6 = null;
        byte[] var9 = null;
        byte[] var10 = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          if (param0 > 0) {
            var8 = new byte[param2];
            var4 = var8;
            for (var5_int = 0; var5_int < param2; var5_int++) {
              var8[var5_int] = param1[var5_int + param0];
            }
          } else {
            var4 = param1;
          }
          if (param3 != -6196) {
            field_m = (String) null;
          }
          var5 = new WhirlpoolDigest();
          var5.reset(param3 + 6185);
          var5.updateBits(var4, (long)(param2 * 8), 30654);
          var10 = new byte[64];
          var9 = var10;
          var6 = var9;
          var5.finishDigest(var10, 0, -513);
          stackIn_9_0 = var6;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("cf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    PendingAchievementSubmission(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_n = param3;
        this.field_j = param0;
        this.field_o = param5;
        this.field_l = param4;
        this.field_k = param1;
        this.field_i = param2;
    }

    static {
        field_m = "Error connecting to server. Please try using a different server.";
    }
}
