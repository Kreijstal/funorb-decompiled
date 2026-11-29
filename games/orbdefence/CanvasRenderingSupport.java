/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CanvasRenderingSupport {
    static String field_b;
    static PcmStreamMixer field_a;
    static String field_c;

    final static CoverageBitmapFont loadBitmapFontFromArchives(ResourceArchive param0, int param1, boolean param2, int param3, ResourceArchive param4) {
        RuntimeException var5 = null;
        Object stackIn_4_0 = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param2) {
            CanvasRenderingSupport.createMouseWheelInput((byte) -108);
          }
          if (LoginPanel.decodeSpriteSheetFromArchive(107, param1, param0, param3)) {
            stackIn_6_0 = PendingTurretShot.buildDecodedBitmapFont(-3362, param4.getFile(param1, false, param3));
            return stackIn_6_0;
          }
          stackIn_4_0 = null;
          return (CoverageBitmapFont) (stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("de.C(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void bindSpriteRasterBuffer(int param0, RgbSprite param1) {
        try {
          LabeledWidgetContainer.pushRasterState(125);
          SoftwareRasterizer.setRasterBuffer(param1.field_v, param1.field_s, param1.field_t);
          if (param0 >= -120) {
            CanvasRenderingSupport.clearStaticReferences(-128);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "de.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -2079) {
          return;
        }
        field_c = null;
        field_a = null;
        field_b = null;
    }

    final static MouseWheelInput createMouseWheelInput(byte param0) {
        try {
          Throwable var1 = null;
          MouseWheelInput stackIn_3_0 = null;
          Throwable decompiledCaughtException = null;
          if (param0 != -112) {
            return (MouseWheelInput) null;
          }
          try {
            stackIn_3_0 = (MouseWheelInput) (Class.forName("MouseWheelHandler").newInstance());
            return stackIn_3_0;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = decompiledCaughtException;
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_c = "LIGHTNING BOLT";
    }
}
