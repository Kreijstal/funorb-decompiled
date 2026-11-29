/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CanvasHostSupport {
    static boolean field_b;
    static int field_c;
    static int field_e;
    static long[] field_d;
    static int field_a;

    final static java.awt.Container getActiveCanvasHost(byte param0) {
        if (null != ValidatedTextField.field_cb) {
          return (java.awt.Container) ((Object) ValidatedTextField.field_cb);
        }
        if (param0 != -62) {
          return (java.awt.Container) null;
        }
        return (java.awt.Container) ((Object) EmailLoginCredentials.getActiveApplet(false));
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        int var1 = -12 / ((param0 + 4) / 44);
    }

    static {
        field_d = new long[32];
    }
}
