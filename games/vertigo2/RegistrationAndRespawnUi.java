/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAndRespawnUi {
    static String field_a;
    static String field_b;
    static String field_c;
    static int field_d;

    final static AccountFormValue getAccountFieldSubmission(boolean param0) {
        String var1 = null;
        String var1Lifetime1;
        if (!param0) {
          var1 = CurveTextureFilter.getLoginFormAccountName(-101);
          if (var1 != null &&
            0 <= var1.indexOf('@')) {
            var1 = "";
          }
          return new AccountFormValue(CurveTextureFilter.getLoginFormAccountName(-104), IsaacCipher.isAccountNameValidationPending((byte) -119));
        }
        RegistrationAndRespawnUi.clearStaticReferences(13);
        var1Lifetime1 = CurveTextureFilter.getLoginFormAccountName(-101);
        if (var1Lifetime1 != null &&
          0 <= var1Lifetime1.indexOf('@')) {
          var1Lifetime1 = "";
        }
        return new AccountFormValue(CurveTextureFilter.getLoginFormAccountName(-104), IsaacCipher.isAccountNameValidationPending((byte) -119));
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        int var1 = -61 % ((param0 + 10) / 34);
        field_b = null;
    }

    static {
        field_a = "Suggested names: ";
        field_b = "Quit to website";
        field_c = "Respawning in <%0>";
    }
}
