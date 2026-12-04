/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TickMarkSliderStyle implements WidgetListener {
    private int field_a;
    static int field_b;
    private int field_c;
    private int field_k;
    static boolean field_d;
    private int field_e;
    private int field_f;
    static int[] field_h;
    static String[] field_g;
    private int field_j;
    private BitmapFont field_i;

    final static void writeServiceProbeHeader(PacketBuffer param0, int param1, int param2, int param3, int param4) {
        try {
          int var5_int = 110 % ((param3 + 26) / 41);
          param0.writeByte(12, 116);
          param0.writeShort(17, -1783);
          param0.writeShort(param4, -1783);
          param0.writeShort(param1, -1783);
          param0.writeByte(param2, -107);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "jo.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 2) {
          TickMarkSliderStyle.clearStaticReferences(40);
          field_g = null;
          field_h = null;
          return;
        }
        field_g = null;
        field_h = null;
    }

    public final void paintWidget(boolean param0, int param1, boolean param2, UiWidget param3, int param4) {
        int var10 = 0;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        TickMarkSlider var12 = null;
        var11 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!(param3 instanceof TickMarkSlider)) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = (UiWidget) (param3);
          }
          var12 = (TickMarkSlider) (stackIn_4_0);
          if (!param2) {
            this.field_c = -7;
          }
          if (var12 == null) {
          }
          SoftwareRasterizer.fillRectangle(param1 + param3.x, param4 + param3.y, param3.width, param3.height, this.field_e);
          var7 = param3.width - 2 * var12.field_K;
          var8 = var12.field_K + param3.x + param1;
          var9 = param4 + (param3.y + var12.field_L);
          SoftwareRasterizer.drawLine(var8, var9, var7 + var8, var9, this.field_a);
          for (var10 = var12.getSliderTickCount((byte) -104) - 1; var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var8 + var12.getSliderTickValue(var10, (byte) 122) * var7 / var12.getSliderMaximum(param2), var9, this.field_j, this.field_k);
          }
          if (null == this.field_i) {
            return;
          }
          this.field_i.drawCentred(var12.text, var7 / 2 + var8, var12.field_L + this.field_i.field_D + var9, this.field_f, this.field_c);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("jo.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    TickMarkSliderStyle(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_k = param6;
          this.field_c = param2;
          this.field_a = param3;
          this.field_i = param0;
          this.field_f = param1;
          this.field_j = param5;
          this.field_e = param4;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "jo.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
    }
}
