/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    java.awt.Frame field_d;
    static String field_e;
    static Sprite field_c;
    static String field_a;
    volatile boolean field_b;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        if (param0 != 79) {
          return;
        }
        field_e = null;
    }

    final void disposeFullscreenFrame(boolean param0, PlatformTaskDispatcher param1) {
        try {
          if (param0) {
            java.awt.Graphics var4 = (java.awt.Graphics) null;
            this.paint((java.awt.Graphics) null);
          }
          FullscreenFrameDisposer.exitFullscreenAndDisposeFrame((byte) 105, param1, this.field_d);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "l.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static EmailAvailabilityQuery getOrCreateEmailAvailabilityQuery(String param0, byte param1) {
        RuntimeException var2 = null;
        String var3 = null;
        EmailAvailabilityQuery stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -126) {
            var3 = (String) null;
            FullscreenFocusCanvas.getOrCreateEmailAvailabilityQuery((String) null, (byte) 111);
          }
          if (PcmResampler.field_f.isComplete(0) &&
            !param0.equals(PcmResampler.field_f.getRequestedEmail(false))) {
            PcmResampler.field_f = DualLinkNode.createEmailAvailabilityQuery(-10218, param0);
          }
          stackIn_6_0 = PcmResampler.field_f;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("l.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void update(java.awt.Graphics param0) {
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_b = true;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "l.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    FullscreenFocusCanvas() {
    }

    public final void paint(java.awt.Graphics param0) {
    }

    static {
        field_e = "Waiting for extra data";
        field_a = "Error connecting to server. Please try using a different server.";
    }
}
