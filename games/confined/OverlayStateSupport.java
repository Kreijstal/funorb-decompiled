/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayStateSupport {
    static double[] field_c;
    static volatile boolean field_a;
    static int field_b;

    public static void clearOverlaySupportStatics(byte param0) {
        if (param0 != -54) {
          OverlayStateSupport.resetOverlayState(false);
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void resetOverlayState(boolean param0) {
        UiTheme.field_o = false;
        KeyboardInput.field_a = null;
        HighscoreSubmissionRequest.field_m = param0 ? true : false;
        Quaternion.field_e = null;
        EmailValidationError.field_b = null;
        IntrusiveNodeHashTable.field_k = false;
        NineSliceFrame.field_e = null;
        ByteStorage.field_e = false;
        AccountNameAndChatSupport.field_d = null;
        ValidationStatusWidget.field_X = 0;
    }

    final static void attachCanvasInputListeners(java.awt.Canvas param0, byte param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          EmailLoginCredentials.attachKeyboardListeners((java.awt.Component) ((Object) param0), 30);
          if (param1 >= -72) {
            return;
          }
          CheckboxWidget.attachMouseListeners(false, (java.awt.Component) ((Object) param0));
          if (null == PacketAndLoadingSupport.field_c) {
            return;
          }
          PacketAndLoadingSupport.field_c.attach((java.awt.Component) ((Object) param0), 4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("ac.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = false;
        field_c = new double[]{-708.0, -328.0, 156.0, 704.0, -344.0, 156.0, -744.0, 308.0, 260.0, 740.0, 292.0, 260.0};
    }
}
