/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static int field_h;
    static String field_g;

    EmailFormatValidator(TextInputWidget param0) {
        super(param0);
    }

    final static void blitGradientThroughMask(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6, int[] param7, int param8, int param9) {
        int var12 = 0;
        int incrementValue$2 = 0;
        int incrementValue$4 = 0;
        int incrementValue$6 = 0;
        int incrementValue$8 = 0;
        int incrementValue$0 = 0;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var10_int = 0;
        RuntimeException var10 = null;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        int var13Lifetime1;
        var14 = BachelorFridge.field_y;
        try {
          var10_int = -(param0 >> 2);
          param0 = -(3 & param0);
          var11 = 90 % ((37 - param4) / 50);
          for (var12 = -param9; var12 < 0; var12++) {
            for (var13 = var10_int; 0 > var13; var13++) {
              incrementValue$2 = param1;
              param1++;
              if ((-16777216 & param7[incrementValue$2]) == -16777216) {
                param6[param3++] = param5;
              } else {
                param3++;
              }
              incrementValue$4 = param1;
              param1++;
              if ((-16777216 & param7[incrementValue$4]) != -16777216) {
                param3++;
              } else {
                param6[param3++] = param5;
              }
              incrementValue$6 = param1;
              param1++;
              if ((-16777216 & param7[incrementValue$6]) == -16777216) {
                param6[param3++] = param5;
              } else {
                param3++;
              }
              incrementValue$8 = param1;
              param1++;
              if ((param7[incrementValue$8] & -16777216) != -16777216) {
                param3++;
              } else {
                param6[param3++] = param5;
              }
            }
            for (var13Lifetime1 = param0; var13Lifetime1 < 0; var13Lifetime1++) {
              incrementValue$0 = param1;
              param1++;
              if ((-16777216 & param7[incrementValue$0]) != -16777216) {
                param3++;
              } else {
                param6[param3++] = param5;
              }
            }
            param1 = param1 + param8;
            param3 = param3 + param2;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_30_0 = var10;
          stackIn_30_1 = new StringBuilder().append("el.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param7 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(param1, false) == FoodShopPanel.field_f) {
            stackIn_2_0 = ScoringTileFlash.field_g;
            return stackIn_2_0;
          }
          var3_int = 87 % ((param0 + 8) / 45);
          stackIn_4_0 = Bzip2State.field_j;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("el.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void rasterizeFlatTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9;
        var9 = BachelorFridge.field_y;
        if (param2 > param4) {
          if (param7 <= param2) {
            if (param7 <= param4) {
              DisableEvent.rasterizeHalfBlendedFlatTriangle(param2, param6, (byte) -79, SoftwareRasterizer.field_e, param7, param4, param3, param5, param1);
            } else {
              DisableEvent.rasterizeHalfBlendedFlatTriangle(param2, param5, (byte) -99, SoftwareRasterizer.field_e, param4, param7, param3, param6, param1);
            }
          } else {
            DisableEvent.rasterizeHalfBlendedFlatTriangle(param7, param5, (byte) -73, SoftwareRasterizer.field_e, param4, param2, param3, param1, param6);
          }
        } else {
          if (param7 > param4) {
            DisableEvent.rasterizeHalfBlendedFlatTriangle(param7, param1, (byte) -115, SoftwareRasterizer.field_e, param2, param4, param3, param5, param6);
          } else {
            if (param7 > param2) {
              DisableEvent.rasterizeHalfBlendedFlatTriangle(param4, param1, (byte) -93, SoftwareRasterizer.field_e, param2, param7, param3, param6, param5);
            } else {
              DisableEvent.rasterizeHalfBlendedFlatTriangle(param4, param6, (byte) -105, SoftwareRasterizer.field_e, param7, param2, param3, param1, param5);
            }
          }
        }
        if (param0 != 29322) {
          field_h = -114;
        }
    }

    public static void clearEmailValidationLabel(byte param0) {
        field_g = null;
        if (param0 != -24) {
          EmailFormatValidator.drawDateSelectorMenu((byte) -102);
        }
    }

    final static void drawDateSelectorMenu(byte param0) {
        if (param0 < 20) {
          field_g = (String) null;
        }
        int var1 = BomberTileDropAnimation.getDateSelectorMenuHeight((byte) 89);
        int var2 = DateInputCounterState.getDateInputCounter((byte) -74);
        DraggableWidgetContainer.field_I.drawFrame((LabeledWidgetContainer.field_I << 1) + var2, 9, -TransformedCreatureSpriteBank.field_j + StatusEffectInfo.field_a, GasCloudSpecial.field_q - LabeledWidgetContainer.field_I, (TransformedCreatureSpriteBank.field_j << 1) + var1);
        ArchiveProceduralTextureProvider.drawCenteredMenuEntries(true);
    }

    final InputValidationResult getValidationStatus(String param0, boolean param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        InputValidationResult stackIn_5_0 = null;
        InputValidationResult stackIn_8_0 = null;
        InputValidationResult stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_3_0 = (null != ChangeCreatureStatOrHealthEffect.validateEmailAddress(107, param0)) ? 0 : 1;
          var3_int = stackIn_3_0;
          if (param1) {
            stackIn_5_0 = (InputValidationResult) null;
            return stackIn_5_0;
          }
          if (var3_int != 0) {
            stackIn_10_0 = PasswordMaskedTextRenderer.field_u;
            return stackIn_10_0;
          }
          stackIn_8_0 = FoodShopPanel.field_f;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("el.C(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_g = "Select your team by clicking on the creatures, note the team limit at the bottom left. For this match, you are allowed two creatures. Examine creatures with right click. Click START when you are ready.";
    }
}
