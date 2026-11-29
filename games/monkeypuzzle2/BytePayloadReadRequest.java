/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BytePayloadReadRequest extends IntrusiveNode {
    static TrackerMusicModule field_e;

    final static float[] scaleVector(float[] param0, float param1, byte param2) {
        float[] var3 = null;
        RuntimeException var3_ref = null;
        float[] var4 = null;
        float[] var5 = null;
        float[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 < 13) {
            var4 = (float[]) null;
            BytePayloadReadRequest.scaleVector((float[]) null, -2.973829984664917f, (byte) 31);
          }
          var5 = new float[2];
          var3 = var5;
          var5[0] = param0[0] * param1;
          var5[1] = param1 * param0[1];
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("uh.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void setMenuPageDefaultAction(byte param0, int param1) {
        if (!(ProxyAuthenticationRequiredException.field_d.length > param1)) {
          return;
        }
        if (param1 < 0) {
          return;
        }
        if (param0 < -87) {
          ProxyAuthenticationRequiredException.field_d[param1].field_e = param1;
          return;
        }
        field_e = (TrackerMusicModule) null;
        ProxyAuthenticationRequiredException.field_d[param1].field_e = param1;
    }

    public static void clearTitleMusicReference(boolean param0) {
        field_e = null;
        if (!param0) {
          BytePayloadReadRequest.setMenuPageDefaultAction((byte) -56, -98);
        }
    }

    private BytePayloadReadRequest() throws Throwable {
        throw new Error();
    }

    static {
    }
}
