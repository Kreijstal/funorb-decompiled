/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidget extends InteractiveWidget {
    static long field_E;
    static IntrusiveDeque field_G;
    static java.awt.Image field_F;

    public static void clearDeclaredStaticReferences(int param0) {
        int var1 = 40 / ((param0 - 6) / 45);
        field_G = null;
        field_F = null;
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, SharedUiTheme.field_a.field_i, param1);
        try {
          this.field_v = SharedUiTheme.field_a.field_m;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, boolean param1, int param2, int param3) {
        this.field_D = !this.field_D ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_v = SharedUiTheme.field_a.field_m;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_D = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ua.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_G = new IntrusiveDeque();
    }
}
