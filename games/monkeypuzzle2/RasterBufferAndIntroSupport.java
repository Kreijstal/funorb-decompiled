/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterBufferAndIntroSupport {
    static String field_d;
    static int field_b;
    static String field_c;
    static boolean field_a;

    final static void clearStaticReferences(int param0) {
        if (param0 != 250) {
          field_d = (String) null;
        }
    }

    final static AwtRasterBuffer createComponentRasterBuffer(byte param0, int param1, java.awt.Component param2, int param3) {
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
              if (param0 >= -46) {
                RasterBufferAndIntroSupport.clearStaticReferences(-125);
              }
              var4 = Class.forName("BufferedImageRasterBuffer");
              var5 = (AwtRasterBuffer) (var4.newInstance());
              var5.initialize(param1, param2, param3, -103);
              stackIn_3_0 = var5;
              return stackIn_3_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = decompiledCaughtException;
              var5_ref = new ImageProducerRasterBuffer();
              ((AwtRasterBuffer) ((Object) var5_ref)).initialize(param1, param2, param3, -119);
              stackIn_5_0 = var5_ref;
              return (AwtRasterBuffer) ((Object) stackIn_5_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var4_ref2;
            stackIn_8_1 = new StringBuilder().append("ub.D(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static boolean hasStartupIntroFinished(boolean param0) {
        if (param0) {
          return DiskCacheWorker.field_i > 250 ? true : false;
        }
        field_b = 104;
        return DiskCacheWorker.field_i > 250 ? true : false;
    }

    public static void clearRasterSupportReferences(boolean param0) {
        field_d = null;
        field_c = null;
        if (param0) {
          RasterBufferAndIntroSupport.hasStartupIntroFinished(true);
        }
    }

    static {
        field_d = "Play free version";
        field_c = "Name is available";
    }
}
