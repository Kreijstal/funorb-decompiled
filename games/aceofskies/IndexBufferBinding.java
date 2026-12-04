/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexBufferBinding {
    static String field_a;
    private HardwareIndexBuffer field_b;
    static Sprite field_c;
    static int field_d;

    final void releaseIndexBufferBinding(byte param0) {
        if (this.field_b != null) {
          this.field_b.releaseBuffer(4665);
          if (param0 != 29) {
            this.field_b = (HardwareIndexBuffer) null;
            return;
          }
          return;
        }
        if (param0 == 29) {
          return;
        }
        this.field_b = (HardwareIndexBuffer) null;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        int var1 = -69 / ((71 - param0) / 39);
        field_a = null;
    }

    IndexBufferBinding(boolean param0) {
    }

    static {
        field_a = "Log in";
    }
}
