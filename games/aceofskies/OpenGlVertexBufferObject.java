/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class OpenGlVertexBufferObject {
    int field_f;
    private int field_e;
    private boolean field_a;
    OpenGlRenderer field_b;
    private boolean field_c;
    static ProgressDialog field_d;

    protected final void finalize() throws Throwable {
        if (!this.field_c) {
          this.field_b.queueBufferDeletion(this.field_f, this.field_e, 107);
          this.field_c = true;
        }
        super.finalize();
    }

    abstract void bindVertexBuffer(byte param0);

    final static int[] allocateReplyValues(boolean param0) {
        if (!param0) {
          return (int[]) null;
        }
        return new int[8];
    }

    final static Sprite buildFirstDecodedSprite(int param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var1 = LegacyOpenGlCubeTextureProvider.field_e[0] * SpriteWidthAndTextureCoordinateState.field_b[0];
        byte[] var2 = IndexedSpritePixelScratch.field_a[0];
        int[] var3 = new int[var1];
        int var4_int = 0;
        if (param0 != 30346) {
          field_d = (ProgressDialog) null;
        }
        while (var4_int < var1) {
          var3[var4_int] = ProceduralTextureNode.field_e[CanvasListenerRegistration.bitwiseAnd((int) var2[var4_int], 255)];
          var4_int++;
        }
        Sprite var4 = new Sprite(SpriteDecodeWidthAndCanvasPaintState.field_a, JaggrabDownloader.field_i, FullscreenNoticeType.field_a[0], RidgedNoiseVolume.field_j[0], SpriteWidthAndTextureCoordinateState.field_b[0], LegacyOpenGlCubeTextureProvider.field_e[0], var3);
        OpenGlUnderwaterEffect.clearSpriteDecodeBuffers(1);
        return var4;
    }

    OpenGlVertexBufferObject(OpenGlRenderer param0, int param1, byte[] param2, int param3, boolean param4) {
        this.field_c = false;
        try {
          this.field_a = param4 ? true : false;
          this.field_b = param0;
          this.field_e = param3;
          jaggl.OpenGL.glGenBuffersARB(1, RegistrationAgreementPane.field_w, 0);
          this.field_f = RegistrationAgreementPane.field_w[0];
          this.bindVertexBuffer((byte) 52);
          jaggl.OpenGL.glBufferDataARBub(param1, this.field_e, param2, 0, !this.field_a ? 35044 : 35040);
          this.field_b.field_ib = this.field_b.field_ib + this.field_e;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "fu.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void clearVertexBufferStatics(byte param0) {
        field_d = null;
        if (param0 != 89) {
          OpenGlVertexBufferObject.allocateReplyValues(false);
        }
    }

    static {
    }
}
