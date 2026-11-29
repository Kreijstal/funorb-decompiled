/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountConnectionPhase {
    static RememberedLoginMethod field_b;
    static RgbSprite field_c;
    static int[][] field_a;

    final static void setOverlayRowGeometry(int param0, int param1, int param2, int param3, byte param4) {
        EmailFormatValidator.field_q = param3;
        if (param4 == -127) {
          PanelTextWidgetRenderer.field_s = param2;
          RasterAndMixerState.field_d = param1;
          MouseWheelInput.field_d = param0;
          return;
        }
        field_a = (int[][]) null;
        PanelTextWidgetRenderer.field_s = param2;
        RasterAndMixerState.field_d = param1;
        MouseWheelInput.field_d = param0;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 90) {
          field_b = null;
          field_c = null;
          field_a = (int[][]) null;
          return;
        }
        field_b = (RememberedLoginMethod) null;
        field_b = null;
        field_c = null;
        field_a = (int[][]) null;
    }

    final boolean isEstablishedAccountPhase(boolean param0) {
        if (!param0) {
          field_a = (int[][]) null;
          if (ArchiveNetworkClient.field_q == this) {
            return true;
          }
          if (this != ValidationStatusIcon.field_N) {
            return this == MouseInput.field_d ? true : false;
          }
          return true;
        }
        if (ArchiveNetworkClient.field_q == this) {
          return true;
        }
        if (this == ValidationStatusIcon.field_N) {
          return true;
        }
        if (this != MouseInput.field_d) {
          return false;
        }
        return true;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = new RememberedLoginMethod("email");
        field_a = new int[][]{new int[]{25, 40, 45, 45, 95, 70, 35, 90, 90, 60}, new int[]{60, 120, 90, 100, 90, 205, 150, 150, 130, 180}};
    }
}
