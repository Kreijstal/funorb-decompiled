/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    private String field_p;
    private boolean field_t;
    static int field_s;
    private MatchingFieldValidator field_q;
    static int field_r;
    static int field_n;
    static boolean[] field_o;

    final FieldValidationState getValidationStatus(String param0, int param1) {
        EmailAvailabilityQuery var3 = null;
        RuntimeException var3_ref = null;
        FieldValidationState stackIn_3_0 = null;
        FieldValidationState stackIn_10_0 = null;
        FieldValidationState stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_q.getValidationStatus(param0, param1 ^ 0) == IsaacRandom.field_h) {
            stackIn_3_0 = IsaacRandom.field_h;
            return stackIn_3_0;
          }
          if (param1 != 3917) {
            field_o = (boolean[]) null;
          }
          if (!param0.equals(this.field_p)) {
            var3 = EmailQueryAndPieceConnectionSupport.getOrRefreshEmailQuery(param1 - 4015, param0);
            if (!var3.isComplete(param1 - 3917)) {
              stackIn_10_0 = AccountIdCredentials.field_g;
              return stackIn_10_0;
            }
            this.field_p = param0;
            this.field_t = var3.isAvailable(param1 ^ 3879);
          }
          if (this.field_t) {
            stackIn_15_0 = TextFieldValidator.field_i;
          } else {
            stackIn_15_0 = IsaacRandom.field_h;
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("fd.B(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_t = false;
        this.field_p = "";
        try {
          this.field_q = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "fd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getValidationMessage(int param0, String param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_9_0 = null;
        String stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_q.getValidationStatus(param1, 3917) == IsaacRandom.field_h) {
            stackIn_3_0 = this.field_q.getValidationMessage(1, param1);
            return stackIn_3_0;
          }
          if (this.getValidationStatus(param1, 3917) == IsaacRandom.field_h) {
            stackIn_6_0 = LoginPanel.field_J;
            return stackIn_6_0;
          }
          if (param0 == 1) {
            stackIn_11_0 = AlphaWidgetContainer.field_E;
            return stackIn_11_0;
          }
          stackIn_9_0 = (String) null;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("fd.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_o = null;
        if (param0 != -28970) {
          ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences(-42);
        }
    }

    static {
        field_o = new boolean[5];
        field_r = 0;
    }
}
