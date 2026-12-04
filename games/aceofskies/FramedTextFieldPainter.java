/*
 * Decompiled by CFR-JS 0.4.0.
 */
class FramedTextFieldPainter extends DefaultTextWidgetRenderer {
    static AircraftDefinition field_p;
    static IndexedSprite[] field_o;
    static String field_q;
    static String field_n;

    public static void clearStaticReferences(int param0) {
        field_p = null;
        field_q = null;
        int var1 = 7 % ((param0 + 58) / 61);
        field_n = null;
        field_o = null;
    }

    FramedTextFieldPainter(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.maxAscent, -1, 2147483647, false);
    }

    final static void popSoftwareRasterState(int param0) {
        if (param0 != 2765) {
          return;
        }
        RasterStateSnapshot var1 = (RasterStateSnapshot) (RenderStateStack.field_i.removeLast(4095));
        if (var1 == null) {
          throw new IllegalStateException();
        }
        SoftwareRasterizer.setRasterTarget(var1.field_g, var1.field_f, var1.field_p);
        SoftwareRasterizer.setClip(var1.field_m, var1.field_k, var1.field_i, var1.field_j);
        var1.field_g = null;
        SpriteDecodeWidthAndCanvasPaintState.field_b.addLast(99, var1);
    }

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        try {
          if (param0) {
            BinaryRequestAndTextFieldSupport.drawBeveledWidgetBorder(param3.field_h + param4, (byte) 70, param3.field_p + param2, param3.field_q, param3.field_n);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "sl.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    FramedTextFieldPainter(int param0) {
        this(DialogFontAndRenderState.field_b, param0);
    }

    static {
        field_p = new AircraftDefinition(1.0, 15, 1, 100, 2, 7.0, 10.0, 16, 0);
        field_q = "Mouse over an icon for details";
        field_n = "Please try again in a few minutes.";
    }
}
