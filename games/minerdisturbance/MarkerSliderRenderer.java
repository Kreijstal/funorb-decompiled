/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkerSliderRenderer implements WidgetRenderer {
    private int field_i;
    private int field_m;
    static ResourceArchive field_f;
    private BitmapFont field_k;
    static int field_c;
    static boolean field_d;
    private int field_g;
    private int field_e;
    static String[] field_b;
    static String field_h;
    static IndexedSprite[] field_j;
    private int field_a;
    private int field_l;

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        int var10 = 0;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        MarkerSlider var12 = null;
        var11 = MinerDisturbance.field_ab;
        try {
          if (param2 instanceof MarkerSlider) {
            stackIn_4_0 = (UiWidget) (param2);
          } else {
            stackIn_4_0 = null;
          }
          var12 = (MarkerSlider) (stackIn_4_0);
          SoftwareRasterizer.fillRectangle(param1 + param2.field_u, param3 + param2.field_t, param2.field_v, param2.field_q, this.field_l);
          if (param0 != 12088) {
            return;
          }
          if (var12 != null) {
          }
          var7 = -(var12.field_J * 2) + param2.field_v;
          var8 = param1 + (param2.field_u + var12.field_J);
          var9 = var12.field_P + (param2.field_t + param3);
          SoftwareRasterizer.drawLine(var8, var9, var8 + var7, var9, this.field_m);
          for (var10 = var12.getMarkerCount(22302) - 1; var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var7 * var12.getMarkerValue(var10, true) / var12.getMarkerRangeMaximum((byte) -84) + var8, var9, this.field_a, this.field_i);
          }
          if (this.field_k != null) {
            this.field_k.drawCentred(var12.field_s, var7 / 2 + var8, var12.field_P + (this.field_k.field_G + var9), this.field_e, this.field_g);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("fl.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_f = null;
        field_j = null;
        if (param0 != -1) {
          field_c = -85;
        }
        field_h = null;
        field_b = null;
    }

    final static void resetLoginPanelText(byte param0) {
        int var1 = -104 % ((param0 + 15) / 41);
        String var2 = (String) null;
        AccountServiceResult.replaceLoginPanel((String) null, "", -1);
    }

    final static String getDisplayNameValidationError(byte param0, CharSequence param1, boolean param2) {
        String var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        String stackIn_3_0 = null;
        String stackIn_9_0 = null;
        Object stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4Lifetime1;
        var5 = MinerDisturbance.field_ab;
        try {
          var3 = CheckboxWidgetRenderer.getAccountNameFormatError(param2, param1, false);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          for (var4 = 0; var4 < param1.length(); var4++) {
            if (!MineFluidGrid.isAllowedPlayerNameCharacter((byte) 121, param1.charAt(var4))) {
              stackIn_9_0 = CheckboxWidget.field_K;
              return stackIn_9_0;
            }
          }
          var4Lifetime1 = -56 % ((param0 + 37) / 55);
          stackIn_12_0 = null;
          return (String) (stackIn_12_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("fl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    MarkerSliderRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_a = param5;
          this.field_i = param6;
          this.field_g = param2;
          this.field_m = param3;
          this.field_l = param4;
          this.field_k = param0;
          this.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "fl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_d = false;
        field_h = "<%0> <times> 750 = <%1>";
        field_b = new String[255];
    }
}
