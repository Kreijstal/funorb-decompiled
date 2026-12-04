/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FramebufferEffect extends IntrusiveNode {
    private boolean field_f;
    OpenGlRenderer field_g;
    static BufferedRandomAccessFile field_e;

    final static void resendQueuedProgressAndIndexRequests(byte param0, int param1) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          LogoIntroAndResourceState var4 = (LogoIntroAndResourceState) (ClientErrorAndReconnectState.field_b.first(268435455));
          while (var4 != null) {
            OpenGlRidgedNoiseVolume.writeProgressSubmissionPacket(param1, (byte) -76, var4);
            var4 = (LogoIntroAndResourceState) (ClientErrorAndReconnectState.field_b.next((byte) 103));
          }
          if (param0 < 107) {
            FramebufferEffect.resendQueuedProgressAndIndexRequests((byte) 89, -36);
          }
          QueuedIndexedRequest var5 = (QueuedIndexedRequest) (CachedArchiveProvider.field_r.first(268435455));
          while (var5 != null) {
            HardwareTextureFallbackEffect.writeIndexedQueryRequest(var5, param1, (byte) -15);
            var5 = (QueuedIndexedRequest) (CachedArchiveProvider.field_r.next((byte) 103));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2), "eq.G(" + param0 + ',' + param1 + ')');
        }
    }

    final boolean isEffectEnabled(int param0) {
        if (param0 >= -109) {
          return false;
        }
        return this.field_f;
    }

    FramebufferEffect(OpenGlRenderer param0) {
        try {
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "eq.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    abstract void releaseEffectResources(byte param0);

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 >= -36) {
          field_e = (BufferedRandomAccessFile) null;
        }
    }

    static {
    }
}
