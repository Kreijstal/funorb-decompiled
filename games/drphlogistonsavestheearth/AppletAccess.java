/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletAccess {
    static boolean field_d;
    static LevelDefinition field_a;
    static String field_c;
    static RgbSprite field_b;

    final static java.applet.Applet getActiveApplet(int param0) {
        if (null != AccountAndArchiveServices.field_d) {
          return AccountAndArchiveServices.field_d;
        }
        int var1 = 37 / ((3 - param0) / 62);
        return (java.applet.Applet) ((Object) ActCompletionArtwork.field_e);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 76) {
          return;
        }
        field_c = null;
        field_a = null;
        field_b = null;
    }

    static {
        field_d = false;
        field_a = null;
        field_c = "members-only content";
    }
}
