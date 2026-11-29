/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static FramedPanelLayer field_cb;
    static int[] field_ab;
    static IntrusiveDeque field_Y;
    static Sprite field_db;
    static int field_bb;
    static int field_Z;

    final static DelayedPcmStream createDelayedPcmStream(int param0, byte param1, PcmStream param2) {
        RuntimeException var3 = null;
        DelayedPcmStream stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -112) {
            StandardContentDialog.resetStaticState(52);
          }
          stackIn_3_0 = new DelayedPcmStream(param2, AudioOutput.field_c * param0 / 1000);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("qc.OA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final void replaceContent(UiWidget param0, int param1) {
        try {
          if (param1 != 33) {
            field_db = (Sprite) null;
          }
          super.replaceContent(param0, param1 + 0);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "qc.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_ab = null;
        field_cb = null;
        field_db = null;
        field_Y = null;
        if (param0 != 1269) {
          field_bb = -19;
        }
    }

    static {
        field_Y = new IntrusiveDeque();
    }
}
