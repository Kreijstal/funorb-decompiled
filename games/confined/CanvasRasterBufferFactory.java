/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class CanvasRasterBufferFactory {
    static int[] field_f;
    static java.security.SecureRandom field_d;
    static String field_b;
    static boolean field_e;
    static String[] field_c;
    static int field_a;

    final static AwtRasterBuffer createComponentRasterBuffer(java.awt.Component param0, int param1, int param2, int param3) {
        try {
          Class var4 = null;
          Throwable var4_ref = null;
          RuntimeException var4_ref2 = null;
          AwtRasterBuffer var5 = null;
          ImageProducerRasterBuffer var5_ref = null;
          AwtRasterBuffer stackIn_3_0 = null;
          ImageProducerRasterBuffer stackIn_5_0 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var4 = Class.forName("BufferedImageRasterBuffer");
              if (param3 != 1359) {
                field_d = (java.security.SecureRandom) null;
              }
              var5 = (AwtRasterBuffer) (var4.newInstance());
              var5.initialize(param0, param2, param3 - 1477, param1);
              stackIn_3_0 = var5;
              return stackIn_3_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = decompiledCaughtException;
              var5_ref = new ImageProducerRasterBuffer();
              ((AwtRasterBuffer) ((Object) var5_ref)).initialize(param0, param2, -68, param1);
              stackIn_5_0 = var5_ref;
              return (AwtRasterBuffer) ((Object) stackIn_5_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var4_ref2;
            stackIn_8_1 = new StringBuilder().append("on.N(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == -14330) {
          field_f = null;
          field_d = null;
          field_b = null;
          field_c = null;
          return;
        }
        CanvasRasterBufferFactory.clearStaticReferences(-91);
        field_f = null;
        field_d = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_b = "<col=FFFFFF>Lightning cannon:</col> gives your ship a powerful electric charge, resulting in everything nearby being zapped by lightning! Hold <col=FFFFFF><%0></col> to operate, and remember to manage your ready energy.";
        field_f = new int[128];
        field_c = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
        field_a = 0;
    }
}
