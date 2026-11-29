/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactListEntry extends InheritableWidgetStyle {
    String field_gb;
    static int field_hb;
    int field_jb;
    String field_ib;
    static int field_kb;
    private static String field_lb;

    final static java.applet.Applet getActiveApplet(int param0) {
        if (StandardContentDialog.field_jb != null) {
          return StandardContentDialog.field_jb;
        }
        int var1 = -18 % ((param0 - 36) / 46);
        return (java.applet.Applet) ((Object) AppletInputAndLoginRandomState.field_l);
    }

    ContactListEntry() {
        super(0L, (InheritableWidgetStyle) null);
    }

    static {
        field_lb = "ia.D(";
    }
}
