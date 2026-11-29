/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static int field_b;
    static int field_a;

    final static Sprite[] createPanelHighlightSprites(int param0, int param1, int param2, int param3, byte param4) {
        if (param4 != -80) {
          return (Sprite[]) null;
        }
        return MenuSelectionState.buildNineSlicePanelSprites(param1, 1, param0, param3, param2, 1, -1, 1, 3);
    }

    final static void setActiveAppletStartupMarker(int param0) {
        if (param0 != 1) {
          field_b = 82;
          AppletStartupMarker.setAppletStartupMarker(EmailLoginCredentials.getActiveApplet((byte) -9), false);
          return;
        }
        AppletStartupMarker.setAppletStartupMarker(EmailLoginCredentials.getActiveApplet((byte) -9), false);
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = 0;
        field_a = 0;
    }
}
