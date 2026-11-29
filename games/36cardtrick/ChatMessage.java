/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessage {
    static int field_b;
    private String field_g;
    int field_h;
    int field_c;
    String field_i;
    private long field_d;
    int[] field_a;
    int field_k;
    static String field_j;
    private int field_l;
    static QuickChatDynamicCommand field_e;
    private boolean field_f;

    final int getChatMessageDisplayCategory(int param0) {
        if (this.field_f) {
          return 2;
        }
        if (this.field_k != 2) {
          if (~this.field_d == ~HighscoreRequest.field_p) {
            return 1;
          }
          if (ClientFocusAndValidationState.field_c != param0) {
            return 0;
          }
          if (NameSuggestionSupport.hasContactInSecondaryList(this.field_g, false)) {
            return 1;
          }
          return 0;
        }
        if (this.field_l > 0) {
          return 2;
        }
        if (~this.field_d == ~HighscoreRequest.field_p) {
          return 1;
        }
        if (ClientFocusAndValidationState.field_c != param0) {
          return 0;
        }
        if (!NameSuggestionSupport.hasContactInSecondaryList(this.field_g, false)) {
          return 0;
        }
        return 1;
    }

    public static void resetStaticState(int param0) {
        if (param0 != 1) {
          field_b = -122;
          field_j = null;
          field_e = null;
          return;
        }
        field_j = null;
        field_e = null;
    }

    ChatMessage(boolean param0) {
        this.field_d = LoginCredentials.field_a;
        this.field_l = KeyboardInputHandler.field_a;
        this.field_f = RasterRestoreAndMusicSupport.field_a;
        if (!param0) {
          this.field_a = null;
        } else {
          this.field_a = HighscorePlayerEntry.field_c;
        }
        this.field_k = IsaacRandom.field_b;
        this.field_g = GameApplet.field_c;
        this.field_c = MatchingFieldValidator.field_l;
        this.field_i = AppletUrlAndChatText.field_b;
        this.field_h = AppletSettings.field_a;
    }

    static {
        field_j = "LEVEL";
        field_e = new QuickChatDynamicCommand(13, 0, 1, 0);
    }
}
