/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPrefillAndInputSupport {
    static String field_b;
    static String field_c;
    static String field_e;
    static int[] field_a;
    static MouseWheelInput field_d;

    public static void clearPlatformInputStatics(int param0) {
        field_c = null;
        field_e = null;
        if (param0 == 5540) {
          field_b = null;
          field_a = null;
          field_d = null;
          return;
        }
        LoginPrefillAndInputSupport.settleDialogsForLoading(23);
        field_b = null;
        field_a = null;
        field_d = null;
    }

    final static void settleDialogsForLoading(int param0) {
        if (param0 != 9407) {
          field_c = (String) null;
          AccountNameAvailabilityValidator.settleClientDialogs((byte) 113);
          return;
        }
        AccountNameAvailabilityValidator.settleClientDialogs((byte) 113);
    }

    final static String getLoginPrefillIdentifier(int param0) {
        String var1 = null;
        String var1Lifetime1;
        if (param0 <= -30) {
          var1 = "";
          if (QuickChatPhrase.field_s != null) {
            var1 = QuickChatPhrase.field_s.getAccountIdentifier(false);
          }
          if (var1.length() == 0) {
            var1 = EditableTextField.getRegistrationAgreementText((byte) 123);
          }
          if (var1.length() == 0) {
            var1 = AchievementNotification.field_k;
          }
          return var1;
        }
        LoginPrefillAndInputSupport.settleDialogsForLoading(-99);
        var1Lifetime1 = "";
        if (QuickChatPhrase.field_s != null) {
          var1Lifetime1 = QuickChatPhrase.field_s.getAccountIdentifier(false);
        }
        if (var1Lifetime1.length() == 0) {
          var1Lifetime1 = EditableTextField.getRegistrationAgreementText((byte) 123);
        }
        if (var1Lifetime1.length() == 0) {
          var1Lifetime1 = AchievementNotification.field_k;
        }
        return var1Lifetime1;
    }

    final static void checkLoginPrefillGuard(int param0) {
        if (param0 < 79) {
          LoginPrefillAndInputSupport.getLoginPrefillIdentifier(-88);
        }
    }

    static {
        field_e = "Name is available";
        field_c = "Begin Mission";
        field_b = "ACT III, Retaliation";
    }
}
