/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressMarkerRequest extends IntrusiveNode {
    static int[] field_m;
    int field_s;
    static BufferedRandomAccessFile field_q;
    static String field_r;
    static RgbSprite[] field_t;
    static int field_n;
    int[] field_p;
    static int field_u;
    boolean field_o;

    final static AccountServiceResult createAccountErrorResult(int param0, String param1, int param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var3.message = param1;
          var3.statusCode = param2;
          if (param0 != 4) {
            ProgressMarkerRequest.clearProgressRequestStatics((byte) 14);
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("gd.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearProgressRequestStatics(byte param0) {
        if (param0 == -3) {
          field_r = null;
          field_q = null;
          field_m = null;
          field_t = null;
          return;
        }
        TunnelEntity var2 = (TunnelEntity) null;
        ProgressMarkerRequest.playSpatialOneShot(21, 49, (PcmSample) null, (TunnelEntity) null);
        field_r = null;
        field_q = null;
        field_m = null;
        field_t = null;
    }

    final static void playSpatialOneShot(int param0, int param1, PcmSample param2, TunnelEntity param3) {
        try {
          Quaternion.playSpatialOneShot(param0, 0, param2, false, param3);
          int var4_int = -74 / ((param1 + 76) / 32);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "gd.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    ProgressMarkerRequest() {
        this.field_o = false;
    }

    static {
        field_r = "Account created successfully!";
        field_u = 4;
    }
}
