/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyFrameAndArchiveSupport {
    static String field_f;
    static LobbyWidget field_c;
    static boolean[] field_a;
    static boolean field_b;
    static String field_d;
    static DefaultTextWidgetRenderer field_e;

    final static int handleArchiveConnectionFailure(int param0, int param1) {
        int var4 = Chess.field_G;
        TextFieldValidator.field_k = 0;
        ClientOverlayAndReplySupport.field_a = null;
        LoginCredentials.field_b = null;
        int var2 = MenuSelectionInput.field_g;
        MenuSelectionInput.field_g = ChatVisibilityAndAccountResultState.field_f;
        int var3 = 30 / ((73 - param0) / 38);
        if (param1 == 51) {
          IntHashTable.field_c.field_c = 2;
          IntHashTable.field_c.field_g = IntHashTable.field_c.field_g + 1;
          ChatVisibilityAndAccountResultState.field_f = var2;
          if (IntHashTable.field_c.field_g < 2) {
            if (IntHashTable.field_c.field_g >= 2) {
              if (param1 == 50) {
                return 5;
              }
              if (!(IntHashTable.field_c.field_g < 4)) {
                return 1;
              }
              return -1;
            }
            if (!(IntHashTable.field_c.field_g < 4)) {
              return 1;
            }
            return -1;
          }
          if (param1 == 51) {
            return 2;
          }
          if (IntHashTable.field_c.field_g >= 2) {
            if (param1 == 50) {
              return 5;
            }
            if (!(IntHashTable.field_c.field_g < 4)) {
              return 1;
            }
            return -1;
          }
          if (!(IntHashTable.field_c.field_g < 4)) {
            return 1;
          }
          return -1;
        }
        if (param1 == 50) {
          IntHashTable.field_c.field_c = 5;
          IntHashTable.field_c.field_g = IntHashTable.field_c.field_g + 1;
          ChatVisibilityAndAccountResultState.field_f = var2;
          if (IntHashTable.field_c.field_g >= 2 &&
            param1 == 51) {
            return 2;
          }
          if (IntHashTable.field_c.field_g >= 2) {
            if (param1 == 50) {
              return 5;
            }
            if (!(IntHashTable.field_c.field_g < 4)) {
              return 1;
            }
            return -1;
          }
          if (!(IntHashTable.field_c.field_g < 4)) {
            return 1;
          }
          return -1;
        }
        IntHashTable.field_c.field_c = 1;
        IntHashTable.field_c.field_g = IntHashTable.field_c.field_g + 1;
        ChatVisibilityAndAccountResultState.field_f = var2;
        if (IntHashTable.field_c.field_g >= 2 &&
          param1 == 51) {
          return 2;
        }
        if (IntHashTable.field_c.field_g >= 2) {
          if (param1 == 50) {
            return 5;
          }
          if (!(IntHashTable.field_c.field_g < 4)) {
            return 1;
          }
          return -1;
        }
        if (!(IntHashTable.field_c.field_g < 4)) {
          return 1;
        }
        return -1;
    }

    final static void updateLobbyInterfaceFrame(boolean param0, boolean param1, boolean param2, int param3, boolean param4, int param5, int param6, boolean param7, int param8, int param9, boolean param10, int param11, int param12, int param13) {
        ReportPlayerPanel.field_Mb = null;
        IntrusiveDeque.showPendingLoginNotice(-26285);
        param4 = RichTextLayout.processLobbyOverlayInput((byte) 111, param5, param4, param12, param6, param3, param8);
        LogoMeshData.updateLobbyPanelLayoutAndInput(param13, 2, param0, param9, param11, param4, param7, param3, param1, param10);
        LobbyAndLogoSupport.updateLobbyContactInteractions(param10, (byte) -107, param9);
        ChessTextAndInterfaceSupport.updateChatPanelInputAndRows(-6844, param9, param4, param5);
        if (!param2) {
          return;
        }
        field_f = (String) null;
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (param0) {
          return;
        }
        field_f = null;
        field_a = null;
        field_e = null;
        field_c = null;
    }

    static {
        field_f = "Suggested names: ";
        field_a = new boolean[]{true, false, false, false, true, true, true, false, false, false, false, false, false};
        field_d = "Please select options in the following rows:  ";
    }
}
