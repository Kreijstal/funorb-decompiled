/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationAndDialogState {
    static int field_b;
    static String field_a;
    static LoginPanel field_c;

    public static void clearStaticReferences(int param0) {
        int var1 = -63 / ((param0 + 15) / 33);
        field_a = null;
        field_c = null;
    }

    final static java.awt.Container getActiveCanvasContainer(byte param0) {
        if (AppletWindowAndBenefitsState.field_d != null) {
          return (java.awt.Container) ((Object) AppletWindowAndBenefitsState.field_d);
        }
        if (param0 <= 103) {
          field_a = (String) null;
          return (java.awt.Container) ((Object) DelayedPacketAndLoginHelpers.getActiveApplet(78));
        }
        return (java.awt.Container) ((Object) DelayedPacketAndLoginHelpers.getActiveApplet(78));
    }

    final static boolean isAdaptiveCanvasResizeAllowed(int param0) {
        if (param0 != -10214) {
          field_c = (LoginPanel) null;
          if (NameSuggestionsPanel.field_B == null) {
            return false;
          }
          if (NameSuggestionsPanel.field_B.canUseAdaptiveSize(0)) {
            return true;
          }
          return false;
        }
        if (NameSuggestionsPanel.field_B == null) {
          return false;
        }
        if (NameSuggestionsPanel.field_B.canUseAdaptiveSize(0)) {
          return true;
        }
        return false;
    }

    static {
        field_a = "Email is valid";
    }
}
