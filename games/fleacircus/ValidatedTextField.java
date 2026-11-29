/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    static int field_V;
    private int field_X;
    static double field_Y;
    private FieldValidator field_W;

    final String getTooltipText(int param0) {
        if (!this.field_x) {
          return null;
        }
        if (this.field_m == null) {
          return null;
        }
        if (param0 == 4) {
          GameAppletShell.setTooltipAnchor(-25343, LoginCredentials.field_b, WeightedLruCache.field_f + (-this.field_X + this.field_u));
          return this.field_m;
        }
        this.field_X = 39;
        GameAppletShell.setTooltipAnchor(-25343, LoginCredentials.field_b, WeightedLruCache.field_f + (-this.field_X + this.field_u));
        return this.field_m;
    }

    final void notifyTextChanged(int param0) {
        super.notifyTextChanged(param0);
        if (null != this.field_W) {
          this.field_W.recordInputChange(-1283);
        }
    }

    final static void resetTooltipTracking(int param0) {
        FadingTooltip.field_w = false;
        EditableTextField.field_S = 0;
        ByteArrayPoolSupport.field_b = null;
        if (param0 <= -17) {
          DebouncedFieldValidator.field_f = -1;
          OutlinedTextPainter.field_t = -1;
          return;
        }
        field_Y = -0.41482136694826427;
        DebouncedFieldValidator.field_f = -1;
        OutlinedTextPainter.field_t = -1;
    }

    public final FieldValidator getFieldValidator(byte param0) {
        int var2 = -113 % ((param0 + 50) / 46);
        return this.field_W;
    }

    final static void drawHorizontalThreeSlice(RgbSprite[] param0, int param1, int param2, byte param3, int param4) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = fleas.field_A ? 1 : 0;
        try {
          if (param0 != null &&
            0 < param4) {
            var5_int = param0[0].field_x;
            var6 = param0[2].field_x;
            var7 = param0[1].field_x;
            var8 = -61 % ((13 - param3) / 44);
            param0[0].draw(param2, param1);
            param0[2].draw(-var6 + param4 + param2, param1);
            SoftwareRasterizer.saveClip(SoundCache.field_a);
            SoftwareRasterizer.intersectClip(param2 + var5_int, param1, param4 + param2 - var6, param0[1].field_r + param1);
            var9 = param2 + var5_int;
            var10 = param2 + param4 - var6;
            for (param2 = var9; var10 > param2; param2 = param2 + var7) {
              param0[1].draw(param2, param1);
            }
            SoftwareRasterizer.restoreClip(SoundCache.field_a);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("bc.GA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final void updatePointer(int param0, int param1, UiComponent param2, byte param3) {
        try {
          super.updatePointer(param0, param1, param2, (byte) -93);
          this.field_X = WeightedLruCache.field_f - this.field_y - param1;
          if (param3 >= -85) {
            UiComponent var6 = (UiComponent) null;
            this.updatePointer(-113, 27, (UiComponent) null, (byte) 36);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bc.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void setMembershipBenefitsArchives(ResourceArchive param0, int param1, ResourceArchive param2) {
        try {
          if (param1 != 1) {
            field_Y = 0.266666013076163;
          }
          SecondaryNodeDeque.field_b = param0;
          MembershipAssets.field_b = param2;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bc.CA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void setFieldValidator(boolean param0, FieldValidator param1) {
        try {
          this.field_W = param1;
          if (!param0) {
            field_V = -41;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bc.EA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_Y = 0.1;
    }
}
