/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidget extends InteractiveWidget {
    static int field_L;
    static volatile int field_O;
    static String field_K;
    static String field_M;
    static java.security.SecureRandom field_N;

    public static void resetStaticState(boolean param0) {
        field_K = null;
        field_M = null;
        field_N = null;
        if (param0) {
          field_L = 18;
        }
    }

    private CheckboxWidget(String param0, ComponentLayout param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_p = DisplayNameSelectionPanel.field_M.field_d;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "vk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_G = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "vk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, DisplayNameSelectionPanel.field_M.field_p, param1);
        try {
          this.field_p = DisplayNameSelectionPanel.field_M.field_d;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "vk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_G = !this.field_G ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    static {
        field_L = 0;
        field_K = "Quit to website";
        field_O = 0;
        field_M = "Achieved";
    }
}
