/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SignInPromptTextSupport {
    static QuickChatParameterType field_b;
    static LoginCredentialKind field_e;
    static byte[][] field_a;
    static String field_d;
    static String field_c;

    final static String getSignInPromptText(boolean param0, boolean param1, int param2, boolean param3) {
        int var4;
        int var4Lifetime1;
        if (param2 == 22890) {
          var4 = 0;
          if (param0) {
            var4 += 4;
          }
          if (param3) {
            var4 += 2;
          }
          if (!param1) {
            return LoginNoticeAndSpriteState.field_b[var4];
          }
          var4++;
          return LoginNoticeAndSpriteState.field_b[var4];
        }
        field_c = (String) null;
        var4Lifetime1 = 0;
        if (param0) {
          var4Lifetime1 += 4;
        }
        if (param3) {
          var4Lifetime1 += 2;
        }
        if (!param1) {
          return LoginNoticeAndSpriteState.field_b[var4Lifetime1];
        }
        var4Lifetime1++;
        return LoginNoticeAndSpriteState.field_b[var4Lifetime1];
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 == 1000) {
          field_a = (byte[][]) null;
          field_c = null;
          field_d = null;
          field_e = null;
          return;
        }
        SignInPromptTextSupport.getSignInPromptText(true, true, 10, false);
        field_a = (byte[][]) null;
        field_c = null;
        field_d = null;
        field_e = null;
    }

    static {
        field_b = new QuickChatParameterType(11, 0, 1, 2);
        field_e = new LoginCredentialKind(0);
        field_d = "If you do nothing the game will revert to normal view in <%0> seconds.";
        field_a = new byte[1000][];
        field_c = "Menu";
    }
}
