/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingValueRequest extends IntrusiveNode {
    static java.applet.Applet field_j;
    static MouseWheelInput field_i;
    int field_g;
    static String field_k;
    int field_h;
    static RememberedLoginMethod field_l;
    static int field_f;
    static IntrusiveDeque field_m;

    public static void clearValueRequestSupportReferences(byte param0) {
        field_i = null;
        field_l = null;
        field_k = null;
        if (param0 > 73) {
          field_j = null;
          field_m = null;
          return;
        }
        PendingValueRequest.advanceMenuOrbIfPresent(-85);
        field_j = null;
        field_m = null;
    }

    final static void advanceMenuOrbIfPresent(int param0) {
        if (!MenuRasterAndAnimationSupport.isMenuOrbAnimationAbsent(39)) {
          TextHotspotBounds.field_f.advanceOrbAnimation(56);
        }
        if (param0 != -21108) {
          field_i = (MouseWheelInput) null;
          return;
        }
    }

    private PendingValueRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_k = "Cancel";
        field_l = new RememberedLoginMethod("email");
        field_m = new IntrusiveDeque();
    }
}
