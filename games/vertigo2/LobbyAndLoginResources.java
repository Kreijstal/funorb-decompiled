/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyAndLoginResources {
    static UiPanel field_f;
    static String field_e;
    static boolean field_d;
    static String field_c;
    static long field_b;
    static String field_a;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 != 37) {
          return;
        }
        field_e = null;
        field_f = null;
        field_a = null;
    }

    final static java.awt.Canvas getActiveGameCanvas(int param0) {
        if (param0 != -22798) {
          return (java.awt.Canvas) null;
        }
        return CellularNoiseTextureFilter.field_L != null ? (java.awt.Canvas) ((Object) CellularNoiseTextureFilter.field_L) : DisplayNameSelectionPanel.field_F;
    }

    static {
        field_e = "<%0> is offering a rematch.";
        field_c = "Who can join";
        field_a = "Logging in...";
    }
}
