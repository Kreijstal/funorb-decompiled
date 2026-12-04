/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlVertexArrayBuffer extends OpenGlVertexBufferObject implements OpenGlVertexSource {
    static String field_g;

    final void bindVertexBuffer(byte param0) {
        if (param0 <= 32) {
          this.bindVertexBuffer((byte) -14);
          this.field_b.bindVertexArrayBuffer((byte) -120, (OpenGlVertexSource) (this));
          return;
        }
        this.field_b.bindVertexArrayBuffer((byte) -120, (OpenGlVertexSource) (this));
    }

    OpenGlVertexArrayBuffer(OpenGlRenderer param0, int param1, byte[] param2, int param3, boolean param4) {
        super(param0, 34962, param2, param3, param4);
    }

    public final int getBufferObjectId(int param0) {
        if (param0 != 6530) {
          this.getBufferObjectId(60);
          return this.field_f;
        }
        return this.field_f;
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        if (param0 != 34962) {
          field_g = (String) null;
        }
    }

    static {
        field_g = "Password is valid";
    }
}
