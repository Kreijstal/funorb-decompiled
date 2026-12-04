/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoftwareScanlineMask extends GlyphMask {
    static int field_e;
    int[] field_h;
    int[] field_g;
    static DialogFontAndRenderState field_f;

    final static void showLoadingPanel(int param0) {
        AgeValidator.field_f.closeAllDialogs((byte) 116);
        if (OpenGlVertexBufferObject.field_d != null) {
          AgeValidator.field_f.showDialog(OpenGlVertexBufferObject.field_d, 0);
          int var1 = -46 / ((11 - param0) / 46);
          return;
        }
        OpenGlVertexBufferObject.field_d = new ProgressDialog(AgeValidator.field_f, WidgetMenuEntryAndDisplayState.field_e);
        AgeValidator.field_f.showDialog(OpenGlVertexBufferObject.field_d, 0);
        int var1Lifetime1 = -46 / ((11 - param0) / 46);
    }

    final static void initializeLoginUi(int param0) {
        if (param0 != -8129) {
          return;
        }
        ArchiveRequest.field_n = ClientConnectionAndThemeState.createDefaultWidgetTheme((byte) 116);
        AgeValidator.field_f = new ModalDialogHost();
        DraggableWidgetContainer.showLoginDialogWithoutPreset(true, true, true);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -59) {
          field_f = (DialogFontAndRenderState) null;
          field_f = null;
          return;
        }
        field_f = null;
    }

    private SoftwareScanlineMask() throws Throwable {
        throw new Error();
    }

    static {
        field_f = new DialogFontAndRenderState();
    }
}
