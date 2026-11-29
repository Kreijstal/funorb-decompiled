/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchingFieldValidator extends TextFieldValidator {
    private EditableTextField field_o;
    static PcmStreamMixer field_n;
    static boolean[] keyDown;

    final OverlayAndLoadingStatus getValidationStatus(int param0, String param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        OverlayAndLoadingStatus stackIn_6_0 = null;
        OverlayAndLoadingStatus stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_o instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_o)).getFieldValidator((byte) -109);
            if (var3 != null &&
              var3.getValidationStatus((byte) -120) != TrackController.field_G) {
              stackIn_6_0 = StartupLogoModels.field_b;
              return stackIn_6_0;
            }
          }
          if (param0 >= -106) {
            var4 = (String) null;
            this.getValidationStatus(124, (String) null);
          }
          if (!param1.equals(this.field_o.field_s)) {
            stackIn_12_0 = StartupLogoModels.field_b;
          } else {
            stackIn_12_0 = TrackController.field_G;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("ni.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, int param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        String stackIn_16_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_o instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_o)).getFieldValidator((byte) -100);
            if (var3 != null) {
              if (var3.getValidationStatus((byte) 107) == TrackController.field_G &&
                !param0.equals(this.field_o.field_s)) {
                stackIn_8_0 = TextLayout.field_c;
                return stackIn_8_0;
              }
              stackIn_10_0 = var3.getValidationMessage(15914);
              return stackIn_10_0;
            }
          }
          if (param1 != 426) {
            this.field_o = (EditableTextField) null;
          }
          if (param0.equals(this.field_o.field_s)) {
            return null;
          }
          stackIn_16_0 = TextLayout.field_c;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("ni.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    MatchingFieldValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        try {
          this.field_o = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ni.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        keyDown = null;
        if (param0 != 112) {
          keyDown = (boolean[]) null;
          field_n = null;
          return;
        }
        field_n = null;
    }

    final static void notifyBrowserResizeState(int param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          try {
            if (param0 > -115) {
              keyDown = (boolean[]) null;
            }
            JavaScriptBridge.callWithArguments(CachedArchiveSource.getActiveApplet((byte) 77), new Object[]{new Integer(param1)}, 7648, "resizing");
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        keyDown = new boolean[112];
    }
}
