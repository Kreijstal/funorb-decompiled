/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TickMarkSlider extends InteractiveWidget {
    static ArgbSprite field_M;
    int field_K;
    static int[] field_N;
    private GrowableIntArray field_I;
    private int field_H;
    static String field_J;
    int field_L;

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_N = (int[]) null;
        }
        field_N = null;
        field_M = null;
        field_J = null;
    }

    final int getSliderTickValue(int param0, byte param1) {
        if (0 <= param0 &&
          this.field_I.size(125) > param0) {
          if (param1 <= 121) {
            this.getSliderTickValue(112, (byte) -62);
          }
          return this.field_I.get(0, param0);
        }
        return -1;
    }

    final static void positionAnimatedChatPanel(int param0, int param1) {
        RegistrationAgreementPane.setAnimatedChatPanelPosition((byte) 77, param0);
        if (param1 < 84) {
          TickMarkSlider.positionAnimatedChatPanel(-61, 78);
        }
    }

    final int getSliderTickCount(byte param0) {
        if (param0 > -44) {
          this.getSliderTickValue(-3, (byte) 2);
        }
        return this.field_I.size(117);
    }

    final static int fitPopupHorizontalPosition(int param0, int param1, int param2, int param3) {
        if (param3 != 1) {
          return -100;
        }
        if (SoftwareRasterizer.field_e >= param0 + param2) {
          return param2;
        }
        if (0 <= -param0 + (param1 + param2)) {
          return -param0 + param2 + param1;
        }
        return SoftwareRasterizer.field_e - param0;
    }

    final int getSliderMaximum(boolean param0) {
        if (!param0) {
          field_N = (int[]) null;
        }
        return this.field_H;
    }

    private TickMarkSlider() throws Throwable {
        throw new Error();
    }

    final boolean pointerPressed(int param0, int param1, int param2, UiWidget param3, int param4, byte param5, int param6) {
        int var12 = 0;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        var14 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, (byte) -115, param6)) {
            if (param5 >= -107) {
              field_N = (int[]) null;
            }
            return false;
          }
          var8_int = -param1 + (param0 - this.field_K);
          var9 = this.width - this.field_K * 2;
          if (var9 < var8_int) {
            var8_int = var9;
          }
          if (var8_int < 0) {
            var8_int = 0;
          }
          var8_int = this.field_H * var8_int / var9;
          if (param4 == 1) {
            this.field_I.append((byte) 103, var8_int);
          } else {
            if (2 == param4) {
              var10 = 2147483647;
              var11 = -1;
              for (var12 = 0; var12 < this.field_I.size(127); var12++) {
                var13 = -var8_int + this.field_I.get(0, var12);
                var13 = var13 * var13;
                if (var10 > var13) {
                  var10 = var13;
                  var11 = var12;
                }
              }
              if (var11 < 0) {
                return true;
              }
              this.field_I.removeAt(var11, 7810);
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_29_0 = var8;
          stackIn_29_1 = new StringBuilder().append("jf.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    static {
        field_J = "Unable to add name - system busy";
    }
}
