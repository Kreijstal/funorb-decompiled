/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ComboAndFullscreenStatusState extends IntrusiveNode {
    static int field_l;
    byte[] field_k;
    int field_i;
    static int field_h;
    static int[] field_m;
    static int field_j;

    final static void detachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(ModalDialogHost.field_J);
          param1.removeFocusListener(ModalDialogHost.field_J);
          LoginRetryAndKeyboardState.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ob.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_m = null;
    }

    private ComboAndFullscreenStatusState() throws Throwable {
        throw new Error();
    }

    static {
        field_h = -1;
        field_m = new int[8192];
    }
}
