/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    boolean success;
    boolean field_e;
    int statusCode;
    String message;
    String[] suggestions;
    static int[] field_a;
    static String[] field_f;

    final static LoginCredentials createLoginCredentials(int param0, boolean param1, long param2, String param3, String param4) {
        RuntimeException var6 = null;
        LoginCredentials stackIn_2_0 = null;
        EmailLoginCredentials stackIn_6_0 = null;
        AlternateUsernameLoginCredentials stackIn_10_0 = null;
        UsernameLoginCredentials stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -78) {
            stackIn_2_0 = (LoginCredentials) null;
            return stackIn_2_0;
          }
          if (param2 == 0L &&
            param3 != null) {
            stackIn_6_0 = new EmailLoginCredentials(param3, param4);
            return (LoginCredentials) ((Object) stackIn_6_0);
          }
          if (param1) {
            stackIn_10_0 = new AlternateUsernameLoginCredentials(param2, param4);
            return (LoginCredentials) ((Object) stackIn_10_0);
          }
          stackIn_12_0 = new UsernameLoginCredentials(param2, param4);
          return (LoginCredentials) ((Object) stackIn_12_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("nk.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 2) {
          AccountServiceResult.clearStaticReferences(47);
          field_f = null;
          field_a = null;
          return;
        }
        field_f = null;
        field_a = null;
    }

    final static void showLoginResult(int param0, int param1, String param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          OutlinedTextWidgetRenderer.field_p = false;
          TextFieldValidator.field_f = false;
          if (Crc32Table.field_a != null &&
            Crc32Table.field_a.field_E) {
            if (param0 == 8) {
              if (DirectByteArrayStore.field_e) {
                param2 = UiFontTextWidgetRenderer.field_t;
              } else {
                param2 = LoginMessagesAndChatCount.field_d;
              }
              param0 = 2;
              LoginDialogState.field_a.setAccountAndClearPassword(StripedProgressWidget.field_y, -95);
            }
            var3_int = 1;
            if (param0 == 10) {
              var3_int = 0;
              TextLineMetrics.showDisplayNameForm(param1 ^ -10);
            }
            if (var3_int != 0) {
              if (TextFieldValidator.field_f) {
                param2 = GameMenuScreen.substituteIndexedPlaceholders(UiWidget.field_p, new String[]{param2}, (byte) -50);
              }
              if (AchievementQueueAndOverlayResources.field_g) {
                param2 = SecondaryNodeHashTable.field_a;
              }
              Crc32Table.field_a.showResult(param2, (byte) -109, param0);
            }
            if (param0 != 256 &&
              param0 != 10 &&
              !DirectByteArrayStore.field_e) {
              LoginDialogState.field_a.clearCredentials(-31940);
            }
          }
          if (param1 == -9) {
            return;
          }
          AccountServiceResult.clearStaticReferences(40);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_28_0 = var3;
          stackIn_28_1 = new StringBuilder().append("nk.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    final static AccountNameValidationResult createAccountNameValidationResult(boolean param0, String param1) {
        RuntimeException var2 = null;
        AccountNameValidationResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            field_f = (String[]) null;
          }
          stackIn_3_0 = new AccountNameValidationResult(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("nk.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_f = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
