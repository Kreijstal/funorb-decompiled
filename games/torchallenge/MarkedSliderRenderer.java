/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkedSliderRenderer implements WidgetRenderer {
    private int field_n;
    private int field_c;
    static RosterEntryAndVolumeSupport[] field_b;
    private int field_j;
    private BitmapFont field_l;
    private int field_i;
    static int field_d;
    private int field_g;
    private int field_k;
    static Sprite[] field_o;
    static int field_e;
    static String[] field_a;
    static Sprite[] field_h;
    static Sprite[] field_m;
    static String field_f;

    final static boolean isGameCanvasFocusedOrFullscreen(byte param0) {
        if (param0 != -40) {
          return false;
        }
        return AppletAndFullscreenState.field_d != null ? true : GrowableIntArray.field_d;
    }

    public final void paintWidget(UiComponent param0, int param1, int param2, byte param3, boolean param4) {
        int var10 = 0;
        UiComponent stackIn_6_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        UiComponent var12 = null;
        MarkerSliderWidget var13 = null;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param3 != 97) {
            var12 = (UiComponent) null;
            this.paintWidget((UiComponent) null, 19, 73, (byte) 52, true);
          }
          if (param0 instanceof MarkerSliderWidget) {
            stackIn_6_0 = (UiComponent) (param0);
          } else {
            stackIn_6_0 = null;
          }
          var13 = (MarkerSliderWidget) (stackIn_6_0);
          SoftwareRasterizer.fillRectangle(param2 + param0.field_m, param1 + param0.field_i, param0.field_p, param0.field_l, this.field_j);
          if (var13 == null) {
          }
          var7 = param0.field_p - 2 * var13.field_W;
          var8 = param0.field_m + (param2 + var13.field_W);
          var9 = var13.field_Y + (param1 + param0.field_i);
          SoftwareRasterizer.drawLine(var8, var9, var7 + var8, var9, this.field_n);
          for (var10 = -1 + var13.getMarkerCount(true); var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var8 + var7 * var13.getMarkerPosition(-20, var10) / var13.getTrackRange(-1), var9, this.field_k, this.field_c);
          }
          if (this.field_l != null) {
            this.field_l.drawCentred(var13.field_v, var7 / 2 + var8, this.field_l.field_G + (var9 + var13.field_Y), this.field_g, this.field_i);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("ph.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 2) {
          MarkedSliderRenderer.clearStaticReferences(115);
        }
        field_b = null;
        field_h = null;
        field_m = null;
        field_a = null;
        field_o = null;
        field_f = null;
    }

    MarkedSliderRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_n = param3;
          this.field_k = param5;
          this.field_i = param2;
          this.field_c = param6;
          this.field_l = param0;
          this.field_g = param1;
          this.field_j = param4;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ph.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        int var0 = 0;
        field_a = new String[]{"Connection lost - attempting to reconnect", "Connection lost - attempting to reconnect.", "Connection lost - attempting to reconnect..", "Connection lost - attempting to reconnect..."};
        field_d = 0;
        field_b = new RosterEntryAndVolumeSupport[255];
        field_f = "Quit to website";
        for (var0 = 0; var0 < field_b.length; var0++) {
          field_b[var0] = new RosterEntryAndVolumeSupport();
        }
    }
}
