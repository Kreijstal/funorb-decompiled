/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidget extends InteractiveWidget {
    static long field_L;
    static String field_I;
    static String[] field_N;
    static String field_H;
    static int field_K;
    static int field_G;

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_D = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "of.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_j = WidgetThemeState.field_a.field_e;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "of.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_I = null;
        field_H = null;
        if (param0 != -83) {
          field_N = (String[]) null;
          field_N = null;
          return;
        }
        field_N = null;
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_D = !this.field_D ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, WidgetThemeState.field_a.field_l, param1);
        try {
          this.field_j = WidgetThemeState.field_a.field_e;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "of.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_N = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
        field_I = "This level is only available to members.";
        field_G = 0;
    }
}
