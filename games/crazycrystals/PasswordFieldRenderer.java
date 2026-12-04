/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordFieldRenderer extends BorderedTextFieldRenderer {
    static boolean field_r;
    static volatile int field_s;
    static PcmSample field_t;

    private PasswordFieldRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    PasswordFieldRenderer(int param0) {
        this(AsyncUrlDownload.field_h, param0);
    }

    public static void clearStaticReferences(int param0) {
        field_t = null;
        if (param0 >= -23) {
          PasswordFieldRenderer.clearStaticReferences(51);
        }
    }

    final String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -1) {
            stackIn_4_0 = LevelLostScene.repeatCharacter(true, '*', param0.field_o.length());
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("aq.R(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void attachMouseListeners(byte param0, java.awt.Component param1) {
        try {
          param1.addMouseListener(IntrusiveDequeIterator.field_b);
          param1.addMouseMotionListener(IntrusiveDequeIterator.field_b);
          param1.addFocusListener(IntrusiveDequeIterator.field_b);
          if (param0 < 36) {
            java.awt.Component var3 = (java.awt.Component) null;
            PasswordFieldRenderer.attachMouseListeners((byte) -118, (java.awt.Component) null);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "aq.W(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_r = false;
        field_s = 0;
    }
}
