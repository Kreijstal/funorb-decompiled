/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReportTextField extends InteractiveWidget {
    static volatile int field_A;
    static String field_D;

    private ReportTextField(String param0, WidgetRenderer param1, WidgetListener param2) {
        super(param0, param1, param2);
        try {
          this.renderer = RemoveDefeatedCreatureEffect.field_i.field_h;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dia.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, int param1, boolean param2, int param3) {
        this.field_B = !this.field_B ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    ReportTextField(String param0, WidgetListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_B = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dia.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private ReportTextField(String param0, WidgetListener param1) {
        this(param0, RemoveDefeatedCreatureEffect.field_i.field_r, param1);
        try {
          this.renderer = RemoveDefeatedCreatureEffect.field_i.field_h;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dia.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_D = null;
        if (param0 != 14213) {
          ReportTextField.releaseStatics(-32);
        }
    }

    static {
        field_A = -1;
        field_D = "To report a player, click on the most suitable option from the Rules of Conduct. Please do not abuse this form.";
    }
}
