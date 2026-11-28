/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class vf {
    static Sprite field_a;
    static hi field_b;

    final static void a(byte param0, float param1, String param2) {
        try {
          ViewportSizingController.field_n = param2;
          int var3_int = -91 / ((param0 + 66) / 55);
          DelegatingCanvas.field_a = param1;
        } catch (RuntimeException runtimeException) {
          throw ch.wrapClientException((Throwable) ((Object) runtimeException), "vf.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void a(pg param0, int param1, int param2, int param3) {
        try {
          FullscreenFocusCanvas.field_b = param2;
          if (param3 <= 96) {
            vf.a(false);
          }
          SocketArchiveNetworkClient.field_y = param1;
          NanoFrameTimer.field_i = param0;
        } catch (RuntimeException runtimeException) {
          throw ch.wrapClientException((Throwable) ((Object) runtimeException), "vf.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void a(boolean param0) {
        if (!param0) {
          vf.b(false);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    final static void b(boolean param0) {
        int[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Transmogrify.field_A ? 1 : 0;
        try {
          var5 = mh.field_b;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          if (param0) {
            return;
          }
          field_a = (Sprite) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ch.wrapClientException((Throwable) ((Object) var1_ref), "vf.B(" + param0 + ')');
        }
    }

    static {
        field_b = new hi();
    }
}
