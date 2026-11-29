/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountReplyAndRasterClipState {
    static ClientProtocolPhase field_c;
    static QuickChatDynamicCommand field_b;
    static int[] field_a;

    final static void drawFpsCounter(byte param0) {
        if (param0 <= 3) {
          AccountReplyAndRasterClipState.clearStaticReferences((byte) -28);
          if (!DequeWidgetContainer.hasAuthenticatedGameConnection(7)) {
            return;
          }
          if (NanoFrameTimer.field_f >= 2) {
            LoginMethodPreference.field_b.drawString(AccountCreationResultPanel.joinCharSequences((byte) -124, (CharSequence[]) ((Object) new String[]{SecondaryLinkDeque.field_f, Integer.toString(ClientExceptionFactory.field_c)})), 20, 60, 16711680, -1);
            return;
          }
          return;
        }
        if (!DequeWidgetContainer.hasAuthenticatedGameConnection(7)) {
          return;
        }
        if (NanoFrameTimer.field_f >= 2) {
          LoginMethodPreference.field_b.drawString(AccountCreationResultPanel.joinCharSequences((byte) -124, (CharSequence[]) ((Object) new String[]{SecondaryLinkDeque.field_f, Integer.toString(ClientExceptionFactory.field_c)})), 20, 60, 16711680, -1);
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 < 83) {
          field_c = (ClientProtocolPhase) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_c = new ClientProtocolPhase();
        field_a = new int[4];
        field_b = new QuickChatDynamicCommand(4, 1, 1, 1);
    }
}
