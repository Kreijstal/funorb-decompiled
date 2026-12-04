/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationFlow {
    static String field_b;
    static boolean field_c;
    static String field_d;
    static java.awt.Font field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 < 7) {
          field_b = (String) null;
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static void processAccountDialogInput(int param0, int param1) {
        ArchiveLoadQueue.pollAccountDialogAction(false);
        if (param1 <= 120) {
          String var3 = (String) null;
          AccountCreationFlow.beginAccountCreation((String) null, true, false, (String) null, (AccountRegistrationPanel) null, -5, (String) null);
        }
    }

    final static boolean beginAccountCreation(String param0, boolean param1, boolean param2, String param3, AccountRegistrationPanel param4, int param5, String param6) {
        RuntimeException var7 = null;
        AccountCreationResultPanel var8 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (WhirlpoolHasher.field_i != GameSocketState.field_e) {
            return false;
          }
          if (!param2) {
            AccountCreationFlow.clearStaticReferences(91);
          }
          var8 = new AccountCreationResultPanel(IndexedParticleEmitter.field_w, param4);
          IndexedParticleEmitter.field_w.showDialog(var8, -1);
          if (AccountRegistrationPanel.hasHostedStatusButtonFlag((byte) -125)) {
            var8.showAccountCreationConnectionFailure(102);
            return true;
          }
          field_d = param0;
          MouseInput.field_b = null;
          NetworkGameClient.field_E = param1;
          ArchiveLoadQueue.field_g = param5;
          AgeValidator.field_m = param6;
          WhirlpoolHasher.field_i = DelegatingCanvas.field_f;
          NodeHashTableIterator.field_i = param3;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_16_0 = var7;
          stackIn_16_1 = new StringBuilder().append("td.B(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param4 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    static {
        field_b = "Passwords must be between 5 and 20 letters and numbers";
        field_c = false;
    }
}
