/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ToggleButton extends InteractiveWidget {
    static String[][] field_H;
    static String field_K;
    static SecondaryNodeHashTable field_I;
    static int field_J;

    final void activateFromInput(int param0, int param1, byte param2, int param3) {
        this.field_G = !this.field_G ? true : false;
        if (param2 > 111) {
          super.activateFromInput(param0, param1, (byte) 126, param3);
          return;
        }
        ToggleButton.clearStaticReferences(false);
        super.activateFromInput(param0, param1, (byte) 126, param3);
    }

    private ToggleButton(String param0, WidgetListener param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.listener = LoginDialogState.field_c.field_g;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ck.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    ToggleButton(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_G = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ck.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_K = null;
        if (!param0) {
          return;
        }
        field_H = (String[][]) null;
        field_I = null;
    }

    private ToggleButton(String param0, WidgetEventListener param1) {
        this(param0, LoginDialogState.field_c.field_p, param1);
        try {
          this.listener = LoginDialogState.field_c.field_g;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ck.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_K = "Message lobby";
    }
}
