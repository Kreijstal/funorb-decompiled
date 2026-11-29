/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletHostLookup {
    static String field_b;
    static java.awt.Font field_a;

    final static java.applet.Applet getActiveApplet(int param0) {
        if (null != ClientAppletAndStartupResources.field_f) {
          return ClientAppletAndStartupResources.field_f;
        }
        if (param0 <= 63) {
          return (java.applet.Applet) null;
        }
        return (java.applet.Applet) ((Object) CheckboxRenderer.field_f);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -19424) {
          field_a = (java.awt.Font) null;
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_b = "Unpacking graphics";
    }
}
