/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlVertexAttributeDescription {
    static int field_a;
    private static String field_z;

    final static void refreshActiveInterfaceState(int param0) {
        if (param0 != -1889) {
          OpenGlVertexAttributeDescription.refreshActiveInterfaceState(78);
          OpenGlTextureCombineMode.refreshDialogAndTooltipState(4);
          return;
        }
        OpenGlTextureCombineMode.refreshDialogAndTooltipState(4);
    }

    OpenGlVertexAttributeDescription(OpenGlVertexSource param0, int param1, int param2, int param3) {
    }

    static {
        field_z = "hl.A(";
    }
}
