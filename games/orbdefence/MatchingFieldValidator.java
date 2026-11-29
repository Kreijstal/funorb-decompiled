/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchingFieldValidator extends TextFieldValidator {
    static GameConnectionPhase field_p;
    static String field_o;
    private EditableTextField field_n;
    static int field_q;
    static String field_r;

    final static boolean isPlatformFullscreenAvailable(byte param0, PlatformTaskDispatcher param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -88 / ((2 - param0) / 56);
          stackIn_1_0 = param1.isFullscreenAvailable((byte) -72);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("ug.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final String getValidationMessage(int param0, String param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        String stackIn_7_0 = null;
        String stackIn_9_0 = null;
        String stackIn_12_0 = null;
        String stackIn_16_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_n instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_n)).getFieldValidator((byte) -115);
            if (var3 != null) {
              if (var3.getValidationStatus(param0 + 3453) == GameMenuState.field_bb &&
                !param1.equals(this.field_n.field_l)) {
                stackIn_7_0 = TextHotspotBounds.field_i;
                return stackIn_7_0;
              }
              stackIn_9_0 = var3.getValidationMessage(123);
              return stackIn_9_0;
            }
          }
          if (!param1.equals(this.field_n.field_l)) {
            stackIn_12_0 = TextHotspotBounds.field_i;
            return stackIn_12_0;
          }
          if (param0 == -11300) {
            return null;
          }
          stackIn_16_0 = (String) null;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("ug.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_o = null;
        int var1 = 49 / ((param0 - 7) / 43);
        field_r = null;
        field_p = null;
    }

    final static void drawGameplayPanelFrame(int param0, int param1, int param2, int param3, int param4) {
        SoftwareRasterizer.drawRectangleOutline(param2, param1, param4, param3, 0);
        param1++;
        param3 -= 2;
        param2++;
        param4 -= 2;
        SoftwareRasterizer.fillRectangleVerticalGradient(param2, param1, param4, param3, 11184810, 4605510);
        param2 += 2;
        param3 -= 4;
        param1 += 2;
        param4 -= 4;
        SoftwareRasterizer.addRectangleVerticalGradient(param2, param1, param4, param3, 2500134, 5921370);
        param3 -= 2;
        param1++;
        param4 -= 2;
        param2++;
        if (param0 >= 32) {
          SoftwareRasterizer.drawRectangleOutline(param2, param1, param4, param3, 0);
          param1++;
          param2++;
          param4 -= 2;
          param3 -= 2;
          SoftwareRasterizer.fillRectangleVerticalGradient(param2, param1, param4, param3, 394758, 1710618);
          MouseInputListener.field_a.drawScaledAdditive(param2, param1, param4, param3, 64);
          return;
        }
    }

    final LoginDialogSupport getValidationStatus(String param0, byte param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        LoginDialogSupport stackIn_6_0 = null;
        LoginDialogSupport stackIn_9_0 = null;
        LoginDialogSupport stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_n instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_n)).getFieldValidator((byte) 22);
            if (var3 != null &&
              var3.getValidationStatus(-7847) != GameMenuState.field_bb) {
              stackIn_6_0 = RasterStateSnapshot.field_h;
              return stackIn_6_0;
            }
          }
          if (param1 != -99) {
            stackIn_9_0 = (LoginDialogSupport) null;
            return stackIn_9_0;
          }
          if (!param0.equals(this.field_n.field_l)) {
            stackIn_13_0 = RasterStateSnapshot.field_h;
          } else {
            stackIn_13_0 = GameMenuState.field_bb;
          }
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("ug.C(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    MatchingFieldValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        try {
          this.field_n = param1;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ug.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = "MEGA SHOT";
        field_p = new GameConnectionPhase();
    }
}
