/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CommonUiArchiveAndFontState {
    static ResourceArchive field_d;
    static String field_b;
    static BitmapFont field_c;
    static ResourceArchive field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 == 2801) {
          field_c = null;
          field_b = null;
          field_d = null;
          return;
        }
        CommonUiArchiveAndFontState.clearStaticReferences(-40);
        field_c = null;
        field_b = null;
        field_d = null;
    }

    final static CanvasImageBuffer createSoftwareCanvasSurface(java.awt.Canvas param0, int param1, int param2, int param3) {
        try {
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              Class var4 = Class.forName("BufferedImageCanvasImageBuffer");
              if (param1 > -12) {
                field_a = (ResourceArchive) null;
              }
              CanvasImageBuffer var5 = (CanvasImageBuffer) (var4.newInstance());
              var5.initializeCanvasImage(-12189, param2, param0, param3);
              CanvasImageBuffer stackIn_3_0 = var5;
              return stackIn_3_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Throwable var4_ref = decompiledCaughtException;
              ImageProducerCanvasImageBuffer var5_ref = new ImageProducerCanvasImageBuffer();
              ((CanvasImageBuffer) ((Object) var5_ref)).initializeCanvasImage(-12189, param2, param0, param3);
              ImageProducerCanvasImageBuffer stackIn_5_0 = var5_ref;
              return (CanvasImageBuffer) ((Object) stackIn_5_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_8_0 = var4_ref2;
            StringBuilder stackIn_8_1 = new StringBuilder().append("oi.A(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void setAccountActionCode(int param0, int param1) {
        if (param1 != 20665) {
          java.awt.Canvas var3 = (java.awt.Canvas) null;
          CommonUiArchiveAndFontState.createSoftwareCanvasSurface((java.awt.Canvas) null, 77, -52, -1);
          InstrumentEnvelope.field_c = param0;
          return;
        }
        InstrumentEnvelope.field_c = param0;
    }

    static {
        field_b = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
    }
}
