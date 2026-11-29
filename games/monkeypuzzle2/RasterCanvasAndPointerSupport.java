/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterCanvasAndPointerSupport {
    static String field_a;
    static int field_c;
    static volatile boolean field_b;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != 4) {
          java.awt.Canvas var2 = (java.awt.Canvas) null;
          RasterCanvasAndPointerSupport.drawRasterToCanvas(-36, (byte) -57, -3, (java.awt.Canvas) null);
        }
    }

    final static void setTooltipAnchor(int param0, int param1, int param2) {
        if (param2 <= 50) {
          field_a = (String) null;
          PacketBuffer.field_e = param1;
          GrowableIntArray.field_f = param0;
          return;
        }
        PacketBuffer.field_e = param1;
        GrowableIntArray.field_f = param0;
    }

    final static void drawRasterToCanvas(int param0, byte param1, int param2, java.awt.Canvas param3) {
        java.awt.Graphics var4 = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            if (param1 < 11) {
              field_c = 89;
            }
            var4 = param3.getGraphics();
            ClientRasterAndVectorSupport.field_a.drawImage(param2, 7, var4, param0);
            var4.dispose();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param3.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("oh.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_a = "Loading music";
        field_b = false;
    }
}
