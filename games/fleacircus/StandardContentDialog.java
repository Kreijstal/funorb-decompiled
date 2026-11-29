/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static AccountRequestState field_ob;
    static boolean[] field_mb;
    static AccountRequestState field_kb;
    static String field_lb;
    static MouseWheelInput field_pb;
    static LoginCredentialType field_nb;

    public static void clearDialogAndMouseReferences(boolean param0) {
        field_lb = null;
        field_ob = null;
        field_mb = null;
        field_kb = null;
        field_pb = null;
        field_nb = null;
        if (param0) {
          java.awt.Component var2 = (java.awt.Component) null;
          StandardContentDialog.detachMouseListeners((java.awt.Component) null, 22);
        }
    }

    final static void detachMouseListeners(java.awt.Component param0, int param1) {
        try {
          param0.removeMouseListener(ChatMessage.field_i);
          if (param1 < 106) {
            java.awt.Component var3 = (java.awt.Component) null;
            StandardContentDialog.detachMouseListeners((java.awt.Component) null, -120);
          }
          param0.removeMouseMotionListener(ChatMessage.field_i);
          param0.removeFocusListener(ChatMessage.field_i);
          StripedProgressWidget.field_J = 0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ui.BA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    StandardContentDialog(ModalDialogHost param0, UiComponent param1) {
        super(param0, param1, 33, 20, 30);
    }

    final void replaceContent(UiComponent param0, int param1) {
        try {
          super.replaceContent(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ui.IA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_ob = new AccountRequestState();
        field_mb = new boolean[64];
        field_lb = "<%0>One-touch wall:<%1> if a flea hits one of these from the side, the flea is turned around and the wall immediately crumbles away.";
        field_nb = new LoginCredentialType(0);
    }
}
