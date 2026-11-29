/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntArrayReadRequest extends IntrusiveNode {
    int[] field_k;
    static LoginMethod field_l;
    boolean field_n;
    int field_m;
    static int field_j;

    public static void clearStaticReferences(int param0) {
        field_l = null;
        if (param0 != 13809) {
          java.awt.Component var2 = (java.awt.Component) null;
          IntArrayReadRequest.attachKeyboardListeners((java.awt.Component) null, 108);
        }
    }

    IntArrayReadRequest() {
    }

    final static void attachKeyboardListeners(java.awt.Component param0, int param1) {
        try {
          param0.setFocusTraversalKeysEnabled(false);
          if (param1 != -8662) {
            IntArrayReadRequest.clearStaticReferences(10);
          }
          param0.addKeyListener(FrameTimer.field_b);
          param0.addFocusListener(FrameTimer.field_b);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "h.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_l = new LoginMethod("usename");
    }
}
