/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static int[] field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static boolean isFullscreenActive(byte param0) {
        if (param0 >= -28) {
          return false;
        }
        return null != CheckboxPainter.field_a ? true : OpenGlRendererNativeHeap.field_e;
    }

    final static GraphicsRenderer createLegacyOpenGlRenderer(java.awt.Canvas param0, byte param1, int param2, TextureProvider param3) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        try {
          if (param1 != 66) {
            field_a = (int[]) null;
          }
          OpenGlRenderer stackIn_3_0 = new OpenGlRenderer(param0, param3, param2);
          return (GraphicsRenderer) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var4;
          StringBuilder stackIn_6_1 = new StringBuilder().append("lh.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 2800) {
          field_a = (int[]) null;
        }
    }

    static {
    }
}
