/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementNotification extends IntrusiveNode {
    static AccountRequestState field_g;
    int field_h;

    public static void clearStaticReferences(int param0) {
        if (param0 != 20364) {
          AchievementNotification.getPlayerDisplayName((byte) -87);
          field_g = null;
          return;
        }
        field_g = null;
    }

    final static String getPlayerDisplayName(byte param0) {
        String var1;
        String var1Lifetime1;
        if (param0 == 23) {
          var1 = "";
          if (null != LoginDialogState.field_a) {
            var1 = LoginDialogState.field_a.getAccountIdentifier((byte) -99);
          }
          if (var1.length() == 0) {
            var1 = ValidationResultCode.getLocalPlayerDisplayNameOrEmpty(param0 + 91);
          }
          if (var1.length() == 0) {
            var1 = QuickChatPhraseDefinition.field_l;
          }
          return var1;
        }
        field_g = (AccountRequestState) null;
        var1Lifetime1 = "";
        if (null != LoginDialogState.field_a) {
          var1Lifetime1 = LoginDialogState.field_a.getAccountIdentifier((byte) -99);
        }
        if (var1Lifetime1.length() == 0) {
          var1Lifetime1 = ValidationResultCode.getLocalPlayerDisplayNameOrEmpty(param0 + 91);
        }
        if (var1Lifetime1.length() == 0) {
          var1Lifetime1 = QuickChatPhraseDefinition.field_l;
        }
        return var1Lifetime1;
    }

    AchievementNotification(int param0) {
        this.field_h = param0;
    }

    static {
        field_g = new AccountRequestState();
    }
}
