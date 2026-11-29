/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AgeValidator extends TextFieldValidator {
    static String field_o;
    static ClientStateMarker field_m;
    static String field_l;
    static int field_n;

    final static void drawHalfBlendedRgbTriangle(int param0, int param1, int param2, byte param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15) {
        int var17;
        var17 = Lexicominos.field_L ? 1 : 0;
        if (param9 < param6) {
          if (param15 > param6) {
            RasterState.rasterizeHalfBlendedRgbTriangle(param2, param15, param0, param9, SoftwareRasterizer.field_b, param11, param6, param10, param14, param8, param7, param12, -1464114640, param1, param5, param13, param4);
          } else {
            if (param15 > param9) {
              RasterState.rasterizeHalfBlendedRgbTriangle(param7, param6, param13, param9, SoftwareRasterizer.field_b, param11, param15, param10, param5, param4, param2, param12, -1464114640, param1, param14, param0, param8);
            } else {
              RasterState.rasterizeHalfBlendedRgbTriangle(param7, param6, param13, param15, SoftwareRasterizer.field_b, param2, param9, param14, param5, param1, param11, param0, -1464114640, param4, param10, param12, param8);
            }
          }
        } else {
          if (param15 > param9) {
            RasterState.rasterizeHalfBlendedRgbTriangle(param2, param15, param0, param6, SoftwareRasterizer.field_b, param7, param9, param5, param14, param1, param11, param13, -1464114640, param8, param10, param12, param4);
          } else {
            if (param6 < param15) {
              RasterState.rasterizeHalfBlendedRgbTriangle(param11, param9, param12, param6, SoftwareRasterizer.field_b, param7, param15, param5, param10, param4, param2, param13, param3 - 1464114612, param8, param14, param0, param1);
            } else {
              RasterState.rasterizeHalfBlendedRgbTriangle(param11, param9, param12, param15, SoftwareRasterizer.field_b, param2, param6, param14, param10, param8, param7, param0, param3 - 1464114612, param4, param5, param13, param1);
            }
          }
        }
        if (param3 == -28) {
          return;
        }
        field_n = -121;
    }

    public static void clearStaticReferences(boolean param0) {
        field_l = null;
        field_o = null;
        if (param0) {
          return;
        }
        field_m = null;
    }

    final String getValidationMessage(byte param0, String param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.getValidationStatus(param0 ^ -126, param1) == AccountTextSupport.field_b) {
            stackIn_2_0 = Bzip2State.field_d;
            return stackIn_2_0;
          }
          if (param0 == -126) {
            return null;
          }
          stackIn_6_0 = (String) null;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("uf.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    AgeValidator(EditableTextField param0) {
        super(param0);
    }

    final FieldValidationState getValidationStatus(int param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        CharSequence var4 = null;
        CharSequence var5 = null;
        FieldValidationState stackIn_4_0 = null;
        FieldValidationState stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            field_m = (ClientStateMarker) null;
          }
          var4 = (CharSequence) ((Object) param1);
          if (!RichTextWidget.isDecimalInteger(false, var4)) {
            stackIn_4_0 = AccountTextSupport.field_b;
            return stackIn_4_0;
          }
          var5 = (CharSequence) ((Object) param1);
          var3_int = ArchiveRequest.parseDecimalInteger((byte) 123, var5);
          if (var3_int > 0 &&
            130 >= var3_int) {
            return WeightedCacheEntry.field_p;
          }
          stackIn_9_0 = AccountTextSupport.field_b;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("uf.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void startLoginWithAccountDetails(String param0, int param1, String param2, boolean param3) {
        try {
          AwtRasterBuffer.field_d = param0;
          ClientTimingSupport.field_b = param2;
          LoginMethod.showAccountLoginDialog(DualLinkNode.field_o, -118, param3);
          int var4_int = -15 % ((param1 - 43) / 40);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "uf.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    static {
        field_o = "Age:";
        field_l = "This password contains your Player Name, and would be easy to guess";
        field_n = -1;
    }
}
