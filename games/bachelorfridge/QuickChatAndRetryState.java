/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatAndRetryState extends IntrusiveNode {
    static VerticalScrollPane field_m;
    static String field_h;
    int field_i;
    static Sprite[] field_j;
    static String field_f;
    static String field_k;
    byte[] field_g;
    static QuickChatCategoryArchive field_l;

    final static void showLoginRetryPanel(byte param0) {
        if (null != AccountDialogAndTextJoinState.field_b) {
          AccountDialogAndTextJoinState.field_b.closeDialog(-79);
        }
        MartyrEvent.field_q = new DisplayNameSelectionPanel();
        if (param0 < -4) {
          ClientSurfaceAndLobbyLabels.field_l.replaceContent(MartyrEvent.field_q, 33);
          return;
        }
        field_j = (Sprite[]) null;
        ClientSurfaceAndLobbyLabels.field_l.replaceContent(MartyrEvent.field_q, 33);
    }

    public static void releaseStatics(boolean param0) {
        field_l = null;
        if (!param0) {
          field_j = null;
          field_f = null;
          field_k = null;
          field_h = null;
          field_m = null;
          return;
        }
        QuickChatAndRetryState.updatePendingDialog(-57, true);
        field_j = null;
        field_f = null;
        field_k = null;
        field_h = null;
        field_m = null;
    }

    final static void updatePendingDialog(int param0, boolean param1) {
        if (RefreshingSpecial.field_p != null) {
          RefreshingSpecial.field_p.drawComponentTree(param1, param0 + 17884);
        }
        if (param0 != -10082) {
          field_f = (String) null;
          return;
        }
    }

    private QuickChatAndRetryState() throws Throwable {
        throw new Error();
    }

    static {
        field_h = "Your food is now going mouldy. If it's left alone long enough, a creature will spawn from it!";
        field_k = "Retry";
        field_f = "Cancel";
    }
}
