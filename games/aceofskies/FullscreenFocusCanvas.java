/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    java.awt.Frame field_a;
    volatile boolean field_b;

    final static void drawStartupLoadingScreen(java.awt.Canvas param0, int param1) {
        try {
          if (param1 == ~SoundCache.field_d) {
            BlendFactorAndModelDecodeSupport.clearStaticReferences((byte) 87);
          }
          HardwareCubeTextureProvider.showClientLoadingProgress(NetworkGameClient.loadingPercent, 0, EmailValidationError.field_a, AccountRequestState.loadingMessage);
          ArchiveIndex.drawRasterToCanvas(0, false, param0, 0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hj.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_b = true;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hj.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
    }

    public final void paint(java.awt.Graphics param0) {
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final void exitFullscreen(byte param0, SystemTaskService param1) {
        try {
          TextureFilter.exitFullscreenAndDisposeFrame(973, param1, this.field_a);
          if (param0 != 87) {
            java.awt.Canvas var4 = (java.awt.Canvas) null;
            FullscreenFocusCanvas.drawStartupLoadingScreen((java.awt.Canvas) null, 95);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hj.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static Sprite loadFirstSpriteById(boolean param0, int param1, int param2, ResourceArchive param3) {
        String stackIn_10_2 = null;
        try {
          if (param0) {
            Sprite stackIn_2_0 = (Sprite) null;
            return stackIn_2_0;
          }
          if (GuestPlayConfirmationForm.decodeArchivedSpriteSheet(param3, (byte) -127, param1, param2)) {
            return OpenGlVertexBufferObject.buildFirstDecodedSprite(30346);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var4;
          StringBuilder stackIn_9_1 = new StringBuilder().append("hj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    FullscreenFocusCanvas() {
    }

    static {
    }
}
