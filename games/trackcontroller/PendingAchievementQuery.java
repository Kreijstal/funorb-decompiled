/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingAchievementQuery extends IntrusiveNode {
    int field_m;
    static String field_i;
    static String field_n;
    int[] field_k;
    static int field_l;
    boolean field_j;

    final static void clearClientFeatureFlags(int param0) {
        if (param0 != -31574) {
          field_i = (String) null;
          Model.field_U = 0;
          return;
        }
        Model.field_U = 0;
    }

    final static LoginIdentifier buildAccountValidationIdentifier(int param0) {
        String var1 = EmailFormatValidator.getLoginIdentifierText(0);
        if (var1 != null &&
          0 <= var1.indexOf('@')) {
          var1 = "";
        }
        if (param0 >= 36) {
          return new LoginIdentifier(EmailFormatValidator.getLoginIdentifierText(0), PendingAchievementSubmission.isAccountNameValidationActive((byte) 41));
        }
        return (LoginIdentifier) null;
    }

    PendingAchievementQuery() {
        this.field_j = false;
    }

    public static void resetStaticState(int param0) {
        field_n = null;
        field_i = null;
        if (param0 != 0) {
          field_l = -45;
        }
    }

    static {
        field_i = "(Backspace)";
    }
}
