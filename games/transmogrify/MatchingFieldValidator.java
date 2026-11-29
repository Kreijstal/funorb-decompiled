/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchingFieldValidator extends TextFieldValidator {
    static int field_l;
    private EditableTextField field_j;
    static volatile int field_k;

    final static boolean isPendingReflectionCheckReady(int param0) {
        int var2 = 0;
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          var4 = (ReflectionCheckRequest) (SecondaryNodeDequeIterator.field_f.beginForward((byte) -95));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          if (param0 != -5591) {
            field_k = -92;
          }
          for (var2 = 0; var1.field_p > var2; var2++) {
            if (var4.field_m[var2] != null &&
              var4.field_m[var2].status == 0) {
              return false;
            }
            if (null != var4.field_o[var2] &&
              var4.field_o[var2].status == 0) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1_ref), "cg.E(" + param0 + ')');
        }
    }

    MatchingFieldValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        try {
          this.field_j = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "cg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resetOverlayDialogs(byte param0) {
        int var1 = 118 / ((68 - param0) / 37);
        NineSliceSpriteRenderer.resetOverlayPresentation(0);
    }

    final InputValidationIssue getValidationStatus(int param0, String param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        InputValidationIssue stackIn_7_0 = null;
        InputValidationIssue stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 95) {
            var4 = (String) null;
            this.getValidationStatus(41, (String) null);
          }
          if (this.field_j instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_j)).getFieldValidator((byte) 113);
            if (var3 != null &&
              var3.getValidationStatus(27835) != ClientConnectionState.field_b) {
              stackIn_7_0 = SocketConnector.field_d;
              return stackIn_7_0;
            }
          }
          if (!param1.equals(this.field_j.field_k)) {
            stackIn_11_0 = SocketConnector.field_d;
          } else {
            stackIn_11_0 = ClientConnectionState.field_b;
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("cg.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static ResourceArchive openGameArchive(byte param0, int param1) {
        if (param0 == -82) {
          return ArchiveAndClientRequestSupport.openCachedArchive(-26159, false, true, false, 1, param1);
        }
        field_k = 79;
        return ArchiveAndClientRequestSupport.openCachedArchive(-26159, false, true, false, 1, param1);
    }

    final String getValidationMessage(int param0, String param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        String stackIn_11_0 = null;
        String stackIn_15_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_j instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_j)).getFieldValidator((byte) 94);
            if (var3 != null) {
              if (var3.getValidationStatus(param0 ^ -27836) == ClientConnectionState.field_b &&
                !param1.equals(this.field_j.field_k)) {
                stackIn_6_0 = AlphaWidgetContainer.field_C;
                return stackIn_6_0;
              }
              stackIn_8_0 = var3.getValidationMessage(param0 + 30524);
              return stackIn_8_0;
            }
          }
          if (param0 != -1) {
            stackIn_11_0 = (String) null;
            return stackIn_11_0;
          }
          if (param1.equals(this.field_j.field_k)) {
            return null;
          }
          stackIn_15_0 = AlphaWidgetContainer.field_C;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("cg.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    static {
        field_k = 0;
    }
}
