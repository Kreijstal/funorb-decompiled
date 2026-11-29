/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingRankingListRequest extends IntrusiveNode {
    static AccountRequestState field_m;
    static String field_r;
    int field_o;
    static Sprite field_s;
    static int field_q;
    int field_t;
    static String field_k;
    static int field_p;
    static boolean field_u;
    static boolean field_n;
    static String field_l;

    final static void showAccountCreationForm(byte param0) {
        if (param0 == 91) {
          LoginPanel.field_B = new AccountRegistrationPanel();
          AccountDialogState.field_f.replaceContent(LoginPanel.field_B, 23143);
          return;
        }
        PendingRankingListRequest.resetGameTabSelection(true, -47);
        LoginPanel.field_B = new AccountRegistrationPanel();
        AccountDialogState.field_f.replaceContent(LoginPanel.field_B, 23143);
    }

    final static void resetGameTabSelection(boolean param0, int param1) {
        GzipDecompressor.field_b = 0;
        CipheredBitPacketBuffer.field_w = Base37DisplayNameDecoder.field_c;
        ObjectCacheEntry.field_v = 0;
        VertexNormal.field_c = 0;
        ValidationStatusWidget.field_L = new MenuSelectionState(2);
        if (param1 == 713) {
          ValidationStatusWidget.field_L.resetSelectionMode(PendingProgressQuery.findGameTabAt(1, StartupUiState.field_e, KeyHandler.field_a), -1, param0, false);
          return;
        }
        PendingRankingListRequest.resetGameTabSelection(false, -126);
        ValidationStatusWidget.field_L.resetSelectionMode(PendingProgressQuery.findGameTabAt(1, StartupUiState.field_e, KeyHandler.field_a), -1, param0, false);
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_m = null;
          field_r = null;
          field_l = null;
          field_s = null;
          field_k = null;
          return;
        }
        field_l = (String) null;
        field_m = null;
        field_r = null;
        field_l = null;
        field_s = null;
        field_k = null;
    }

    private PendingRankingListRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_r = "Highscores";
        field_k = "Create";
        field_m = new AccountRequestState();
        field_l = "Confirm Password: ";
    }
}
