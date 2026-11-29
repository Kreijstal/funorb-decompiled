/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndAccountMessages {
    static String field_a;
    static String field_b;
    static String[] field_f;
    static String field_g;
    static ResourceArchive field_e;
    static int field_c;
    static int field_d;

    final static void drawRasterToCanvas(int param0, byte param1, java.awt.Canvas param2, int param3) {
        java.awt.Graphics var4 = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        java.awt.Canvas var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var4 = param2.getGraphics();
            ArchiveLoadProgress.field_e.drawImage(var4, param3, param0, (byte) 123);
            if (param1 != 115) {
              var5 = (java.awt.Canvas) null;
              FullscreenAndAccountMessages.drawRasterToCanvas(95, (byte) 7, (java.awt.Canvas) null, 48);
            }
            var4.dispose();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param2.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("ll.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_b = null;
        if (param0 != 0) {
          return;
        }
        field_a = null;
        field_f = null;
        field_g = null;
    }

    static {
        field_g = "Password is valid";
        field_a = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_c = 0;
        field_d = 0;
        field_b = "to return to the normal view.";
    }
}
