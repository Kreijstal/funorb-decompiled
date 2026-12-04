/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlRenderbuffer extends DualLinkNode implements FramebufferAttachment {
    private OpenGlRenderer field_t;
    int field_u;
    int field_v;
    private int field_n;
    int field_o;
    private int field_q;
    static boolean field_r;
    private int field_p;
    private int field_s;

    final void releaseRenderbuffer(byte param0) {
        if (param0 == -108) {
          if (0 < this.field_p) {
            this.field_t.queueRenderbufferDeletion((byte) -126, this.field_o, this.field_p);
            this.field_p = 0;
          }
          return;
        }
    }

    final static boolean requiresPositionBufferCopy(byte param0, int param1, int param2) {
        if (param0 >= 101) {
          return (ExternalUrlLauncher.hasAnyFlagInMask21((byte) -101, param1, param2) | DiskCacheWorker.hasAnyFlagInMask22(param1, param2, (byte) -84) | NoiseOctavesAndDiscardPrompts.hasAnyFlagInMask34(param1, param2, (byte) -3)) & FullscreenFocusNoticeAndAudioState.hasFlag2048(param1, true, param2);
        }
        OpenGlRenderbuffer.showRegistrationPanel((byte) 81);
        return (ExternalUrlLauncher.hasAnyFlagInMask21((byte) -101, param1, param2) | DiskCacheWorker.hasAnyFlagInMask22(param1, param2, (byte) -84) | NoiseOctavesAndDiscardPrompts.hasAnyFlagInMask34(param1, param2, (byte) -3)) & FullscreenFocusNoticeAndAudioState.hasFlag2048(param1, true, param2);
    }

    public final void detachFramebufferAttachment(byte param0) {
        jaggl.OpenGL.glFramebufferRenderbufferEXT(this.field_n, this.field_q, 36161, 0);
        this.field_q = -1;
        this.field_n = -1;
        if (param0 != 11) {
          this.field_n = -123;
        }
    }

    protected final void finalize() throws Throwable {
        this.releaseRenderbuffer((byte) -108);
        super.finalize();
    }

    final void attachRenderbufferToFramebuffer(int param0, int param1, int param2) {
        if (param1 == -12658) {
          jaggl.OpenGL.glFramebufferRenderbufferEXT(param0, param2, 36161, this.field_p);
          this.field_n = param0;
          this.field_q = param2;
          return;
        }
        this.field_q = -125;
        jaggl.OpenGL.glFramebufferRenderbufferEXT(param0, param2, 36161, this.field_p);
        this.field_n = param0;
        this.field_q = param2;
    }

    final static void showRegistrationPanel(byte param0) {
        if (param0 > 76) {
          FixedCapacityNodeCache.field_e = new AccountRegistrationPanel();
          ClientException.field_d.replaceContent(FixedCapacityNodeCache.field_e, -30244);
          return;
        }
        field_r = true;
        FixedCapacityNodeCache.field_e = new AccountRegistrationPanel();
        ClientException.field_d.replaceContent(FixedCapacityNodeCache.field_e, -30244);
    }

    OpenGlRenderbuffer(OpenGlRenderer param0, int param1, int param2, int param3) {
        this.field_n = -1;
        this.field_q = -1;
        try {
          this.field_v = param3;
          this.field_u = param2;
          this.field_t = param0;
          this.field_s = param1;
          jaggl.OpenGL.glGenRenderbuffersEXT(1, RenderbufferIdScratch.field_a, 0);
          this.field_p = RenderbufferIdScratch.field_a[0];
          jaggl.OpenGL.glBindRenderbufferEXT(36161, this.field_p);
          jaggl.OpenGL.glRenderbufferStorageEXT(36161, this.field_s, this.field_u, this.field_v);
          this.field_o = this.field_v * this.field_u * this.field_t.getOpenGlPixelFormatComponentCount(-32334, this.field_s);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "cu.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_r = false;
    }
}
