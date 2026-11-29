/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    DualLinkNode field_m;
    static java.awt.Frame field_q;
    static Sprite[] field_p;
    static String field_k;
    DualLinkNode field_l;
    static String field_n;
    long field_o;

    final void unlinkSecondary(byte param0) {
        if (param0 != 36) {
          return;
        }
        if (this.field_l == null) {
          return;
        }
        this.field_l.field_m = this.field_m;
        this.field_m.field_l = this.field_l;
        this.field_m = null;
        this.field_l = null;
    }

    final static void detachKeyboardListeners(java.awt.Component param0, boolean param1) {
        param0.removeKeyListener(SessionInputState.field_e);
        param0.removeFocusListener(SessionInputState.field_e);
        if (param1) {
          return;
        }
        try {
          GuestPlayConfirmationForm.field_H = -1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ah.EB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        if (param0 != -31) {
          return;
        }
        field_n = null;
        field_q = null;
        field_p = null;
    }

    final static boolean isStandaloneMode(int param0) {
        if (param0 != -1) {
          DualLinkNode.isAppletStartupMarked(12);
          return OverlayUiTheme.field_a;
        }
        return OverlayUiTheme.field_a;
    }

    final static boolean isAppletStartupMarked(int param0) {
        if (param0 != -12171) {
          field_q = (java.awt.Frame) null;
          return ArchiveSourceManager.isAppletStartupMarkerSet(true, EmailLoginCredentials.getActiveApplet((byte) -6));
        }
        return ArchiveSourceManager.isAppletStartupMarkerSet(true, EmailLoginCredentials.getActiveApplet((byte) -6));
    }

    protected DualLinkNode() {
    }

    static {
        field_k = "<img=4><img=0><img=5> - Thrust and turn<br><img=1> - Fire guns<br>Destroy the asteroids to progress";
        field_n = "This game has been updated! Please reload this page.";
    }
}
