/*
 * Decompiled by CFR-JS 0.4.0.
 */
class OpenGlClientMemoryBuffer {
    private OpenGlRenderer field_a;
    private jaclib.memory.Buffer field_b;

    OpenGlClientMemoryBuffer(OpenGlRenderer param0, byte[] param1, int param2) {
        this.field_a = param0;
        this.field_b = (jaclib.memory.Buffer) ((Object) this.field_a.field_mb.allocate(param2, false));
        if (param1 != null) {
          this.field_b.putBytes(param1, 0, 0, param2);
        }
    }
}
