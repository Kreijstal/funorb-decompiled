/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextLineMetrics {
    int[] field_i;
    static int field_c;
    static String field_b;
    static int[] field_f;
    int field_e;
    static String field_h;
    static int field_a;
    static int field_g;
    int field_d;

    final int findNearestCharacterIndex(int param0, int param1) {
        int var3 = 0;
        int var4;
        var4 = Chess.field_G;
        if (param1 != -1) {
          return 55;
        }
        if (this.field_i == null) {
          return 0;
        }
        if (this.field_i.length == 0) {
          return 0;
        }
        for (var3 = 1; var3 < this.field_i.length; var3++) {
          if (this.field_i[var3] + this.field_i[-1 + var3] >> 1 > param0) {
            return var3 - 1;
          }
        }
        return this.field_i.length - 1;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -27 % ((69 - param0) / 39);
        field_f = null;
        field_h = null;
        field_b = null;
    }

    final static void writeAcceptTableInvitation(int param0, int param1, int param2) {
        BitPacketBuffer var3 = EditableTextField.field_U;
        var3.writeCipheredByte(param0, -109);
        var3.writeByte(param1, (byte) -79);
        var3.writeByte(8, (byte) -113);
        var3.writeShort(param2, 116);
    }

    final static void setChatHeaderText(String param0, int param1, int param2, String param3, int param4) {
        try {
          BoundedRandomAccessFile.field_f.field_S = param3;
          BoundedRandomAccessFile.field_f.field_ib = param4;
          if (param2 != -1) {
            field_h = (String) null;
          }
          BoundedRandomAccessFile.field_f.field_M = BoundedRandomAccessFile.field_f.field_M + AccountResultAndMouseInputState.field_c.field_M;
          BoundedRandomAccessFile.field_f.field_db = param0;
          AccountResultAndMouseInputState.field_c.field_mb = AccountResultAndMouseInputState.field_c.field_mb + AccountResultAndMouseInputState.field_c.field_M;
          AccountResultAndMouseInputState.field_c.field_M = param1;
          BoundedRandomAccessFile.field_f.field_M = BoundedRandomAccessFile.field_f.field_M - AccountResultAndMouseInputState.field_c.field_M;
          AccountResultAndMouseInputState.field_c.field_mb = AccountResultAndMouseInputState.field_c.field_mb - AccountResultAndMouseInputState.field_c.field_M;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fj.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static void closeLobbyInputOverlays(int param0) {
        ContextMenuOverlayState.closeLobbyContextMenu(param0 - 393711775);
        PendingAccountFlagQuery.clearContactNamePrompt(param0 ^ 16777215);
        GzipInflater.field_h = null;
        ChatAndFontSupport.closeQuickChatMenu(param0);
    }

    final int getRightX(boolean param0) {
        int stackIn_7_0 = 0;
        if (param0) {
          TextLineMetrics.updateChatHistoryRows(117, 25, -75, -73);
        }
        if (null != this.field_i &&
          0 != this.field_i.length) {
          stackIn_7_0 = this.field_i[this.field_i.length - 1];
        } else {
          stackIn_7_0 = 0;
        }
        return stackIn_7_0;
    }

    TextLineMetrics(int param0, int param1, int param2) {
        this.field_d = param0;
        this.field_i = new int[1 + param2];
        this.field_e = param1;
    }

    final static LobbyChatMessage updateChatHistoryRows(int param0, int param1, int param2, int param3) {
        boolean stackIn_50_0 = false;
        Object var4;
        int var5;
        int var6;
        int var7;
        int var8;
        LobbyChatMessage var8_ref_ld;
        int var9;
        LobbyChatMessage var9_ref_ld;
        int var10_int;
        String var10;
        String var11;
        int var12;
        int var13;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        var13 = Chess.field_G;
        ChessAchievementSubmission.field_j.field_Kb.field_I.clear(-31023);
        var4 = null;
        var5 = 0;
        if (param3 != 8) {
          TextLineMetrics.writeAcceptTableInvitation(71, 83, -95);
        }
        var6 = 0;
        for (var7 = LobbyChatMenuState.field_c - 1; var7 >= 0; var7--) {
          var8_ref_ld = NodeHashTableIterator.field_i[var7];
          var9 = 0;
          if (!LobbyChatMenuState.field_b &&
            FaceNormal.field_b > var5) {
            var10_int = ChatVisibilityAndAccountResultState.getChatVisibilityPreference(param3 ^ -43, var8_ref_ld.field_k);
            if (var10_int <= var8_ref_ld.getChatMessageVisibilityLevel(2) && (var8_ref_ld.field_d ||
              !AccountAndContactSupport.isIgnoredPlayerName(var8_ref_ld.field_i, -19554))) {
              var9 = 1;
            }
          }
          if (var9 != 0) {
            var5++;
            if (null == var8_ref_ld.field_f ||
              EmailFormatValidator.field_l) {
              if (var8_ref_ld.field_f == null) {
                DisplayNameSelectionPanel.field_O = DisplayNameSelectionPanel.field_O + 1;
              }
              var10 = ProxySocketConnector.formatChatSenderLabel((byte) -30, var8_ref_ld);
              var11 = var10 + BitmapFont.escapeMarkup(var8_ref_ld.field_n);
              var12 = ChatColorAndFrameSupport.getChatMessageColor(param3 ^ -9, var8_ref_ld);
              var8_ref_ld.field_f = new LobbyWidget(0L, ModalDialog.field_M, var11);
              var8_ref_ld.field_f.field_ib = var12;
              var8_ref_ld.field_f.field_xb = LobbyAssetsAndRequests.field_a;
              var6 = var6 + param2;
              var8_ref_ld.field_f.field_P = -(8355711 & var12 >> 1) + var12 + ((ModalDialog.field_M.field_P & 16711423) >> 1);
              var8_ref_ld.field_f.field_O = var12 - ((16711423 & var12) >> 1) + ((16711422 & ModalDialog.field_M.field_O) >> 1);
            }
          } else {
            var8_ref_ld.field_f = null;
          }
        }
        var7Lifetime1 = 0;
        for (var8 = 0; var8 < LobbyChatMenuState.field_c; var8++) {
          var9_ref_ld = NodeHashTableIterator.field_i[var8];
          if (var9_ref_ld.field_f != null) {
            ChessAchievementSubmission.field_j.field_Kb.addChildWidget((byte) 124, var9_ref_ld.field_f);
            var9_ref_ld.field_f.setWidgetBounds(param0, var9_ref_ld.field_f.measureUnconstrainedWidth((byte) 89), param3 + 2147483640, param2, var7Lifetime1);
            var7Lifetime1 = var7Lifetime1 + param2;
            if (var9_ref_ld.field_f.field_L != 0) {
              var4 = var9_ref_ld;
            }
          }
        }
        var8Lifetime1 = ChessAchievementSubmission.field_j.field_Kb.field_pb + ChessAchievementSubmission.field_j.field_Kb.field_N - (-var6 + var7Lifetime1);
        ChessAchievementSubmission.field_j.field_Kb.field_V = ChessAchievementSubmission.field_j.field_Kb.field_V + var8Lifetime1;
        ChessAchievementSubmission.field_j.field_Kb.field_pb = ChessAchievementSubmission.field_j.field_Kb.field_pb - var8Lifetime1;
        if (EmailFormatValidator.field_l) {
          ChessAchievementSubmission.field_j.field_Kb.field_pb = var7Lifetime1;
        }
        ChessAchievementSubmission.field_j.field_Kb.field_N = var7Lifetime1 - ChessAchievementSubmission.field_j.field_Kb.field_pb;
        if (EmailFormatValidator.field_l) {
          EmailFormatValidator.field_l = false;
          ChessAchievementSubmission.field_j.field_Kb.field_V = -ChessAchievementSubmission.field_j.field_Kb.field_pb + ChessAchievementSubmission.field_j.field_Jb.field_pb;
          ReflectionCheckRequest.field_j = true;
          ChessAchievementSubmission.field_j.field_Kb.field_vb = 0;
        }
        if (SingleChildWidgetContainer.field_L &&
          ChessAchievementSubmission.field_l != null) {
          ReflectionCheckRequest.field_j = true;
        }
        var9Lifetime1 = -ChessAchievementSubmission.field_j.field_Kb.field_pb - ChessAchievementSubmission.field_j.field_Kb.field_N + ChessAchievementSubmission.field_j.field_Jb.field_pb;
        if (ReflectionCheckRequest.field_j) {
          ChessAchievementSubmission.field_j.field_Kb.field_vb = var9Lifetime1 - ChessAchievementSubmission.field_j.field_Kb.field_V;
        }
        ChessAchievementSubmission.field_j.updateLobbyScrollPosition((byte) -109, param2, true, param1 * 2 * param2);
        stackIn_50_0 = (ChessAchievementSubmission.field_j.field_Kb.field_V + ChessAchievementSubmission.field_j.field_Kb.field_vb == var9Lifetime1);
        ReflectionCheckRequest.field_j = stackIn_50_0;
        return (LobbyChatMessage) (var4);
    }

    static {
        field_f = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        field_b = "This option cannot be combined with the current '<%0>' setting.";
        field_c = 0;
    }
}
