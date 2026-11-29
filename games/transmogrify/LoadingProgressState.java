/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingProgressState {
    static Sprite field_a;
    static ClientConnectionState field_b;

    final static void setLoadingProgress(byte param0, float param1, String param2) {
        try {
          ViewportSizingController.field_n = param2;
          int var3_int = -91 / ((param0 + 66) / 55);
          DelegatingCanvas.field_a = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "vf.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setProgressDialogBorder(NineSliceSpriteRenderer param0, int param1, int param2, int param3) {
        try {
          FullscreenFocusCanvas.field_b = param2;
          if (param3 <= 96) {
            LoadingProgressState.clearLoadingProgressResources(false);
          }
          SocketArchiveNetworkClient.field_y = param1;
          NanoFrameTimer.field_i = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "vf.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearLoadingProgressResources(boolean param0) {
        if (!param0) {
          LoadingProgressState.clearRasterFaceBucketCounts(false);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    final static void clearRasterFaceBucketCounts(boolean param0) {
        int[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Transmogrify.field_A ? 1 : 0;
        try {
          var5 = ArchiveAndClientRequestSupport.field_b;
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
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1_ref), "vf.B(" + param0 + ')');
        }
    }

    static {
        field_b = new ClientConnectionState();
    }
}
