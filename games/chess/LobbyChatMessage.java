/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyChatMessage {
    static int field_g;
    String field_i;
    int field_c;
    long field_m;
    String field_o;
    int field_h;
    int field_e;
    boolean field_d;
    String field_n;
    LobbyWidget field_f;
    int[] field_l;
    int field_k;
    static String field_j;
    String field_b;
    int field_q;
    static String field_a;
    static int[] field_p;

    final int getChatMessageVisibilityLevel(int param0) {
        if (!this.field_d && (2 != this.field_k ||
          this.field_h <= 0)) {
          if (~NetworkGameClient.field_t == ~this.field_m) {
            return 1;
          }
          if (param0 == field_g &&
            RichTextLayout.hasFriendWithName(this.field_i, 76)) {
            return 1;
          }
          return 0;
        }
        return 2;
    }

    final static void showLoginWithMessage(String param0, String param1, int param2) {
        try {
          if (null != ArchiveProvider.field_d) {
            ArchiveProvider.field_d.closeDialog((byte) 95);
          }
          ResourceArchive.field_b = new LoginPanel(param0, param1, false, true, true);
          if (param2 != 0) {
            LobbyChatMessage.clearStaticReferences(-20);
          }
          StatefulWidgetRenderer.field_w.replaceContent(ResourceArchive.field_b, 69);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ld.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          LobbyChatMessage.clearStaticReferences(-22);
        }
        field_a = null;
        field_p = null;
        field_j = null;
    }

    LobbyChatMessage(boolean param0) {
        this.field_i = LobbyActionAndArchiveSupport.field_e;
        this.field_b = ArrayWidgetContainer.field_H;
        this.field_e = AccountAndContactSupport.field_a;
        this.field_o = MusicVolumeAndChatState.field_a;
        this.field_m = EmailSyntaxResult.field_e;
        this.field_c = EditableTextField.field_M;
        this.field_k = GameConnectionStage.field_b;
        this.field_n = HuffmanCodec.field_g;
        this.field_q = ClientClockAndDisplaySupport.field_a;
        if (!param0) {
          this.field_l = null;
        } else {
          this.field_l = FieldValidationResult.field_d;
        }
        this.field_d = LobbyActionPackets.field_c;
        this.field_h = TextLineMetrics.field_a;
    }

    LobbyChatMessage(int param0, String param1, int param2, String param3, String param4) {
        try {
          this.field_b = param3;
          this.field_c = param2;
          this.field_q = 0;
          this.field_o = param1;
          this.field_h = 0;
          this.field_n = param4;
          this.field_e = 0;
          this.field_l = null;
          this.field_i = param1;
          this.field_d = true;
          this.field_k = param0;
          this.field_m = 0L;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ld.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = "Invite more players, or alternatively try changing the '<%0>' setting.";
        field_a = "Waiting for extra data";
        field_p = new int[8192];
    }
}
