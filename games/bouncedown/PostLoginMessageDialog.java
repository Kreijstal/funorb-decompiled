/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PostLoginMessageDialog {
    static LoginHandshakeStage field_b;
    static int field_a;

    public static void clearNameSuggestionsStage(int param0) {
        if (param0 != -9192) {
          PostLoginMessageDialog.showUnreadMessagesDialog(-118);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void showUnreadMessagesDialog(int param0) {
        if (param0 == 808) {
          DisplayNameSelectionPanel.field_N.closeAllDialogs(-20281);
          if (DisplayNameSelectionPanel.field_A == null) {
            DisplayNameSelectionPanel.field_A = new ProgressDialog(DisplayNameSelectionPanel.field_N, AccountServiceResponseHandler.field_c);
          }
          DisplayNameSelectionPanel.field_N.showDialog(DisplayNameSelectionPanel.field_A, false);
          return;
        }
        PostLoginMessageDialog.clearNameSuggestionsStage(-78);
        DisplayNameSelectionPanel.field_N.closeAllDialogs(-20281);
        if (DisplayNameSelectionPanel.field_A == null) {
          DisplayNameSelectionPanel.field_A = new ProgressDialog(DisplayNameSelectionPanel.field_N, AccountServiceResponseHandler.field_c);
        }
        DisplayNameSelectionPanel.field_N.showDialog(DisplayNameSelectionPanel.field_A, false);
    }

    static {
        field_b = new LoginHandshakeStage();
    }
}
