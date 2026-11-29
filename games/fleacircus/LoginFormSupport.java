/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginFormSupport {
    static int field_b;
    static String field_a;

    final static void returnToLoginForm(int param0) {
        String var2 = null;
        String var2Lifetime1;
        if (param0 == 0) {
          var2 = (String) null;
          NameSuggestionsPanel.replaceAccountContentWithLoginForm(-1, PendingBinarySubmission.field_o, (String) null);
          return;
        }
        LoginFormSupport.returnToLoginForm(47);
        var2Lifetime1 = (String) null;
        NameSuggestionsPanel.replaceAccountContentWithLoginForm(-1, PendingBinarySubmission.field_o, (String) null);
    }

    public static void resetStaticState(boolean param0) {
        field_a = null;
        if (param0) {
          field_b = 31;
        }
    }

    static {
        field_a = "<%0>Spikes:<%1> these skewer fleas, so avoid them.";
    }
}
