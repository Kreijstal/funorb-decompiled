/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static int[] field_jb;
    static int field_fb;
    static String field_ib;
    static int field_gb;
    static int[] field_hb;

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final static void createGameMenuScreens(int[] param0, int param1, int param2) {
        try {
          NameSuggestionsPanel.field_O[param1] = param0;
          if (param2 <= 40) {
            int[] var4 = (int[]) null;
            StandardContentDialog.createGameMenuScreens((int[]) null, -31, 97);
          }
          StatusMessageDialogSupport.field_y[param1] = new GameMenuScreen(param1);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ga.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearDialogResourceReferences(int param0) {
        field_ib = null;
        field_jb = null;
        if (param0 == 11840) {
          field_hb = null;
          return;
        }
        int[] var2 = (int[]) null;
        StandardContentDialog.createGameMenuScreens((int[]) null, 11, 116);
        field_hb = null;
    }

    final void replaceContent(boolean param0, UiWidget param1) {
        try {
          super.replaceContent(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ga.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_fb = 12;
        field_ib = "Waiting for models";
        field_gb = 50;
    }
}
