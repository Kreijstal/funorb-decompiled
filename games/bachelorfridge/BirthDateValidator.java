/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BirthDateValidator extends DebouncedFieldValidator implements TextFieldListener, NumericDateInputMarker {
    static String field_g;
    DateInputWidget field_e;
    static String field_f;

    final static boolean isPlayerOnFriendList(int param0, String param1) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 3) {
            BirthDateValidator.releaseStatics(0);
          }
          stackIn_5_0 = (null != DisableAnimation.findFriendByName(-56, param1));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("gl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    public final void onTextSubmitted(TextInputWidget param0, int param1) {
        try {
          if (param1 != 0) {
            field_g = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gl.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final String evaluateValidationMessage(byte param0) {
        NumberFormatException numberFormatException = null;
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String stackIn_4_0 = null;
        Throwable decompiledCaughtException = null;
        try {
          var2_int = this.field_e.getDay((byte) 112);
          var3 = this.field_e.getMonthIndex((byte) 99);
          var4 = this.field_e.getYear(-1);
          var5 = InterfaceSpriteBounds.getCurrentCalendarYear(27168);
          if (1890 <= var4 &&
            -3 + var5 >= var4) {
            if (MidiPcmStream.isValidCalendarDate(var4, var3, (byte) 85, var2_int)) {
              return null;
            }
            if (param0 <= 97) {
              field_g = (String) null;
            }
          } else {
            stackIn_4_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{"1890", Integer.toString(var5 - 3)}, TextureShape.field_c);
            return stackIn_4_0;
          }
        } catch (java.lang.NumberFormatException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          numberFormatException = (NumberFormatException) (Object) decompiledCaughtException;
        }
        return FishRainSpecial.field_s;
    }

    public BirthDateValidator() {
    }

    public static void releaseStatics(int param0) {
        field_f = null;
        field_g = null;
        if (param0 > -1) {
          field_f = (String) null;
        }
    }

    public final boolean hasMissingInput(byte param0) {
        if (param0 == 5) {
          return this.field_e.isDateEmpty(param0 ^ -81);
        }
        BirthDateValidator.releaseStatics(97);
        return this.field_e.isDateEmpty(param0 ^ -81);
    }

    final InputValidationResult evaluateValidationStatus(byte param0) {
        int var2_int = 0;
        NumberFormatException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        InputValidationResult stackIn_5_0 = null;
        InputValidationResult stackIn_9_0 = null;
        InputValidationResult stackIn_13_0 = null;
        Throwable decompiledCaughtException = null;
        try {
          var2_int = this.field_e.getDay((byte) 107);
          var3 = this.field_e.getMonthIndex((byte) 73);
          var4 = this.field_e.getYear(param0 - 36);
          if (param0 != 35) {
            field_g = (String) null;
          }
          var5 = InterfaceSpriteBounds.getCurrentCalendarYear(27168);
          if (var4 < 1890) {
            stackIn_5_0 = FoodShopPanel.field_f;
            return stackIn_5_0;
          }
          if (var5 - 3 < var4) {
            stackIn_9_0 = FoodShopPanel.field_f;
            return stackIn_9_0;
          }
          if (!MidiPcmStream.isValidCalendarDate(var4, var3, (byte) 91, var2_int)) {
            stackIn_13_0 = FoodShopPanel.field_f;
            return stackIn_13_0;
          }
        } catch (java.lang.NumberFormatException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (NumberFormatException) (Object) decompiledCaughtException;
          return FoodShopPanel.field_f;
        }
        return PasswordMaskedTextRenderer.field_u;
    }

    public final void onTextChanged(TextInputWidget param0, byte param1) {
        try {
          int var3_int = -85 / ((param1 - 0) / 49);
          this.recordInputChange(574);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gl.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_g = "Remove <%0> from friend list";
        field_f = "You have not yet unlocked this option for use.";
    }
}
