/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginDialogSupport {
    static ClientNoticeText field_b;
    static String field_a;
    static String[] field_c;
    static int[][] field_d;

    final static void showLoginDialog(int param0, boolean param1) {
        if (param0 <= 1) {
          LoginDialogSupport.showLoginDialog(-55, true);
          ArchiveRequest.showLoginDialogWithOptions(-100, param1, false);
          return;
        }
        ArchiveRequest.showLoginDialogWithOptions(-100, param1, false);
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void showLoginOptionsPanel(byte param0) {
        AchievementNotification.field_j.replaceContent(false, new GuestPlayConfirmationForm());
        if (param0 < 116) {
          LoginDialogSupport.showLoginOptionsPanel((byte) -27);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_d = (int[][]) null;
        field_b = null;
        int var1 = 57 % ((param0 - 21) / 39);
    }

    static {
        field_a = "Waiting for music";
        field_b = new ClientNoticeText();
        field_c = new String[255];
    }
}
