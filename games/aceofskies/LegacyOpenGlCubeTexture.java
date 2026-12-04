/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LegacyOpenGlCubeTexture extends FixedFunctionOpenGlTexture {
    private int field_m;
    static CipherPacketBuffer outgoingPacket;
    static String field_l;
    static boolean[] field_k;
    static ResourceArchive field_q;
    static SpriteData[] bigFontSpriteData;
    private int field_n;

    public final void detachFramebufferAttachment(byte param0) {
        jaggl.OpenGL.glFramebufferTexture2DEXT(this.field_m, this.field_n, 3553, 0, 0);
        this.field_n = -1;
        this.field_m = -1;
        if (param0 != 11) {
          field_q = (ResourceArchive) null;
        }
    }

    public static void clearStaticReferences(int param0) {
        outgoingPacket = null;
        int var1 = -126 / ((-5 - param0) / 53);
        bigFontSpriteData = null;
        field_k = null;
        field_q = null;
        field_l = null;
    }

    LegacyOpenGlCubeTexture(OpenGlRenderer param0, int param1, int param2, boolean param3, byte[][] param4, int param5) {
        super(param0, 34067, param1, 6 * param2 * param2, param3);
        this.field_m = -1;
        this.field_n = -1;
        try {
          this.field_j.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) (this), 1);
          for (int var7_int = 0; var7_int < 6; var7_int++) {
            jaggl.OpenGL.glTexImage2Dub(var7_int + 34069, 0, this.field_b, param2, param2, 0, param5, 5121, param4[var7_int], 0);
          }
          this.setLinearFiltering(true, -128);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "q.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    static {
        field_l = "Discard";
    }
}
