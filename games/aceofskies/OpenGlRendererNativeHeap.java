/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlRendererNativeHeap extends GraphicsMemoryHeap {
    static int field_f;
    jaclib.memory.heap.NativeHeap field_g;
    static boolean field_e;

    final void closeOpenGlRendererHeap(int param0) {
        if (param0 >= -116) {
          return;
        }
        this.field_g.deallocate();
    }

    final static byte[] readNamedGameTextResource(int param0, String param1) {
        String stackIn_7_2 = null;
        try {
          if (param0 < 33) {
            field_e = false;
          }
          byte[] stackIn_3_0 = LegacyOpenGlCubeTexture.field_q.getFileByName("", (byte) -71, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var2;
          StringBuilder stackIn_6_1 = new StringBuilder().append("im.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    OpenGlRendererNativeHeap(int param0) {
        this.field_g = new jaclib.memory.heap.NativeHeap(param0);
    }

    final static boolean shouldShowClientLoadingView(boolean param0) {
        if (!param0) {
          OpenGlRendererNativeHeap.shouldShowClientLoadingView(false);
          if (SectorCacheStore.field_c < 20) {
            return true;
          }
          if (!QuickChatPhraseDefinition.hasReachedGameplayState((byte) 32)) {
            return true;
          }
          if (ArchiveNetworkClient.field_c <= 0) {
            return false;
          }
          if (!FullscreenTimeoutNoticeState.isLoginStartupAllowed(-111)) {
            return true;
          }
          return false;
        }
        if (SectorCacheStore.field_c < 20) {
          return true;
        }
        if (!QuickChatPhraseDefinition.hasReachedGameplayState((byte) 32)) {
          return true;
        }
        if (ArchiveNetworkClient.field_c <= 0) {
          return false;
        }
        if (!FullscreenTimeoutNoticeState.isLoginStartupAllowed(-111)) {
          return true;
        }
        return false;
    }

    static {
        field_f = 9;
    }
}
