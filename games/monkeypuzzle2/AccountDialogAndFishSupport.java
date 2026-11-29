/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogAndFishSupport {
    static String[] field_b;
    static String field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 == 0) {
          field_a = null;
          field_b = null;
          return;
        }
        String var2 = (String) null;
        AccountDialogAndFishSupport.showAccountDialog((String) null, 23, false);
        field_a = null;
        field_b = null;
    }

    final static void showAccountDialog(String param0, int param1, boolean param2) {
        RegistrationAgreementPane.field_F = param2;
        HighscoreAndArchiveState.field_h = true;
        if (param1 != 12345) {
          return;
        }
        try {
          ShortValueWriteRequest.field_f = new ProgressMessageDialog(VineParticle.field_j, IntrusiveDeque.field_c, param0, LoginCredentialKind.field_a, RegistrationAgreementPane.field_F);
          VineParticle.field_j.showDialog((byte) -63, ShortValueWriteRequest.field_f);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "vi.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static int parseDecimalInt(int param0, CharSequence param1) {
        RuntimeException var2 = null;
        String var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 39) {
            var3 = (String) null;
            AccountDialogAndFishSupport.showAccountDialog((String) null, 30, false);
          }
          stackIn_3_0 = RadixParsingAndLoginState.parseIntInRadix(90, 10, param1, true);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("vi.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void resetBackgroundFish(boolean param0) {
        if (!param0) {
          CharSequence var2 = (CharSequence) null;
          AccountDialogAndFishSupport.parseDecimalInt(97, (CharSequence) null);
          FrameTimer.field_a = 0;
          return;
        }
        FrameTimer.field_a = 0;
    }

    static {
        field_b = new String[16];
        field_a = "Data server full or too many connections from your address. Please try again in a few minutes.";
    }
}
