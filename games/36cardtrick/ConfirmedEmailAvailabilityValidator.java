/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    private MatchingFieldValidator field_o;
    static int field_k;
    static int field_l;
    private String field_j;
    static int[] field_n;
    private boolean field_m;

    final static QuickChatDynamicCommand findQuickChatCommandById(int param0, int param1) {
        int var3 = 0;
        QuickChatDynamicCommand[] var2;
        int var4;
        QuickChatDynamicCommand[] var5;
        var4 = Main.field_T;
        var5 = AccountCreationResultPanel.getQuickChatDynamicCommands(113);
        var2 = var5;
        for (var3 = 0; var3 < var5.length; var3++) {
          if (~param1 == ~var5[var3].field_a) {
            return var5[var3];
          }
        }
        if (param0 != -1) {
          return (QuickChatDynamicCommand) null;
        }
        return null;
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_j = "";
        this.field_m = false;
        try {
          this.field_o = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "p.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_n = null;
    }

    final String getValidationMessage(String param0, boolean param1) {
        RuntimeException var3 = null;
        String stackIn_5_0 = null;
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            this.field_j = (String) null;
          }
          if (this.field_o.getValidationStatus(param0, -79) == ArchiveProvider.field_b) {
            stackIn_5_0 = this.field_o.getValidationMessage(param0, param1);
            return stackIn_5_0;
          }
          if (this.getValidationStatus(param0, -99) != ArchiveProvider.field_b) {
            stackIn_10_0 = SoundPlaybackNode.field_g;
            return stackIn_10_0;
          }
          stackIn_8_0 = IntrusiveDeque.field_b;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("p.I(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final ValidationResultCode getValidationStatus(String param0, int param1) {
        AccountNameValidationResult var3 = null;
        RuntimeException var3_ref = null;
        ValidationResultCode stackIn_5_0 = null;
        ValidationResultCode stackIn_11_0 = null;
        ValidationResultCode stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -58) {
            ConfirmedEmailAvailabilityValidator.clearDeclaredStaticReferences(126);
          }
          if (this.field_o.getValidationStatus(param0, -61) == ArchiveProvider.field_b) {
            stackIn_5_0 = ArchiveProvider.field_b;
            return stackIn_5_0;
          }
          if (!param0.equals(this.field_j)) {
            var3 = IsaacRandom.getAccountNameValidationResult(param0, (byte) -125);
            if (!var3.hasValidationResult(640)) {
              stackIn_11_0 = SocketArchiveNetworkClient.field_n;
              return stackIn_11_0;
            }
            this.field_j = param0;
            this.field_m = var3.isNameAvailable(640);
          }
          if (this.field_m) {
            stackIn_16_0 = ClientFocusAndValidationState.field_e;
          } else {
            stackIn_16_0 = ArchiveProvider.field_b;
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("p.M(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_k = -1;
    }
}
