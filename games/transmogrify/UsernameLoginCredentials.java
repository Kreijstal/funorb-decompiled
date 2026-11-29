/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentials {
    static String field_i;
    static PlatformTask field_j;
    static String field_k;
    private long field_m;
    static String field_l;
    static int field_o;
    private String field_n;
    static int field_h;

    final static void showLoginPromptAndMarkActive(int param0) {
        if (param0 == 480) {
          MenuPageLayouts.showAccountPromptWithMessages(param0 ^ 410, true, LeaderboardPlayerEntry.field_h, DirectByteStorage.field_g);
          OverlayTextAndLoginSupport.field_b = true;
          return;
        }
        UsernameLoginCredentials.showLoginPromptAndMarkActive(122);
        MenuPageLayouts.showAccountPromptWithMessages(param0 ^ 410, true, LeaderboardPlayerEntry.field_h, DirectByteStorage.field_g);
        OverlayTextAndLoginSupport.field_b = true;
    }

    final void writeCredentials(byte param0, PacketBuffer param1) {
        try {
          param1.writeLong(1908720528, this.field_m);
          if (param0 > -50) {
            UsernameLoginCredentials.showLoginPromptAndMarkActive(-65);
          }
          param1.writeBase38String((byte) 112, this.field_n);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "wj.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        if (param0 == 480) {
          field_l = null;
          field_i = null;
          field_j = null;
          return;
        }
        field_j = (PlatformTask) null;
        field_l = null;
        field_i = null;
        field_j = null;
    }

    LoginCredentialType getCredentialType(int param0) {
        if (param0 != -184) {
          this.getCredentialType(52);
          return ValidatedTextField.field_G;
        }
        return ValidatedTextField.field_G;
    }

    UsernameLoginCredentials(long param0, String param1) {
        try {
          this.field_n = param1;
          this.field_m = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "wj.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_l = "Type your age in years";
        field_i = "Email is valid";
        field_h = 480;
    }
}
