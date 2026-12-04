/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    PlatformTask[] field_m;
    int[] field_n;
    int field_i;
    static TooltipRenderer field_j;
    int[] field_f;
    int field_l;
    PlatformTask[] field_k;
    static int field_o;
    int[] field_g;
    byte[][][] field_h;

    public static void resetStaticState(int param0) {
        if (param0 < 76) {
          field_o = 112;
          field_j = null;
          return;
        }
        field_j = null;
    }

    final static java.awt.Container getAppletContainer(int param0) {
        if (param0 != 0) {
          ReflectionCheckRequest.pollPendingAccountDialogInput(32, 84);
          if (null == MenuOverlay.field_d) {
            return (java.awt.Container) ((Object) FirstTryBonus.getActiveApplet((byte) -20));
          }
          return (java.awt.Container) ((Object) MenuOverlay.field_d);
        }
        if (null == MenuOverlay.field_d) {
          return (java.awt.Container) ((Object) FirstTryBonus.getActiveApplet((byte) -20));
        }
        return (java.awt.Container) ((Object) MenuOverlay.field_d);
    }

    ReflectionCheckRequest() {
    }

    final static void pollPendingAccountDialogInput(int param0, int param1) {
        EditableTextField.pollAccountDialogAction(-1);
        int var2 = 97 / ((param1 + 34) / 55);
    }

    static {
        field_o = 0;
    }
}
