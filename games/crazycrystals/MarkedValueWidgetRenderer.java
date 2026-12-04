/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkedValueWidgetRenderer implements WidgetRenderer {
    static String field_b;
    private int field_c;
    private int field_a;
    private BitmapFont field_f;
    private int field_h;
    private int field_e;
    private int field_g;
    private int field_d;

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -81) {
          field_b = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    public final void paintWidget(int param0, boolean param1, int param2, UiWidget param3, boolean param4) {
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
        MarkedValueWidget var12 = null;
        var11 = CrazyCrystals.field_B;
        try {
          if (!(param3 instanceof MarkedValueWidget)) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = (UiWidget) (param3);
          }
          var12 = (MarkedValueWidget) (stackIn_4_0);
          if (param1) {
            return;
          }
          if (var12 == null) {
          }
          SoftwareRasterizer.fillRectangle(param3.field_r + param2, param0 + param3.field_j, param3.field_g, param3.field_f, this.field_g);
          var7 = -(2 * var12.field_E) + param3.field_g;
          var8 = param2 - (-param3.field_r - var12.field_E);
          var9 = param0 + (param3.field_j + var12.field_J);
          SoftwareRasterizer.drawLine(var8, var9, var7 + var8, var9, this.field_a);
          for (var10 = var12.getMarkerCount((byte) -49) - 1; var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var12.getMarkerValue(var10, 6) * var7 / var12.getScaleRange(-1) + var8, var9, this.field_c, this.field_d);
          }
          if (this.field_f == null) {
            return;
          }
          this.field_f.drawCentred(var12.field_o, var8 + var7 / 2, this.field_f.field_y + var9 + var12.field_J, this.field_h, this.field_e);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("ip.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void initializeMembershipPreviewSelection(int param0, boolean param1) {
        LevelLostEntrancePhase.field_g = 0;
        LoginMethodToken.field_f = ByteArrayPoolSupport.field_b;
        FrontendMenu.field_a = 0;
        CheckboxIconRenderer.field_b = 0;
        AwtRasterBuffer.field_f = new MenuSelectionInput(2);
        AwtRasterBuffer.field_f.initializeSelection((byte) 41, param1, DequeWidgetContainer.hitTestMembershipButton(param0, IsaacRandom.field_h, ScoreModifierCountStep.field_i), -1);
    }

    final static void drawFrameFromSlices(int param0, RgbSprite[] param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          BombTallyStep.drawNineSliceFrameWithOpacity(param0, param6, param3, param1, param5, param2, param4);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ip.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    MarkedValueWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_a = param3;
          this.field_g = param4;
          this.field_f = param0;
          this.field_d = param6;
          this.field_h = param1;
          this.field_c = param5;
          this.field_e = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ip.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_b = "Just play";
    }
}
