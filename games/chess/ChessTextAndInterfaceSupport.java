/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChessTextAndInterfaceSupport {
    static String field_c;
    static SoftwareModelMesh[] field_b;
    static String field_a;

    final static void loadLocalizedChessText(int param0, ResourceArchive param1) {
        RuntimeException stackIn_315_0 = null;
        StringBuilder stackIn_315_1 = null;
        String stackIn_316_2 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        byte[] var2Lifetime1;
        byte[] var2Lifetime2;
        byte[] var2Lifetime3;
        byte[] var2Lifetime4;
        byte[] var2Lifetime5;
        byte[] var2Lifetime6;
        byte[] var2Lifetime7;
        byte[] var2Lifetime8;
        byte[] var2Lifetime9;
        byte[] var2Lifetime10;
        byte[] var2Lifetime11;
        byte[] var2Lifetime12;
        byte[] var2Lifetime13;
        byte[] var2Lifetime14;
        byte[] var2Lifetime15;
        byte[] var2Lifetime16;
        byte[] var2Lifetime17;
        byte[] var2Lifetime18;
        byte[] var2Lifetime19;
        byte[] var2Lifetime20;
        byte[] var2Lifetime21;
        byte[] var2Lifetime22;
        byte[] var2Lifetime23;
        byte[] var2Lifetime24;
        byte[] var2Lifetime25;
        byte[] var2Lifetime26;
        byte[] var2Lifetime27;
        byte[] var2Lifetime28;
        byte[] var2Lifetime29;
        byte[] var2Lifetime30;
        byte[] var2Lifetime31;
        byte[] var2Lifetime32;
        byte[] var2Lifetime33;
        byte[] var2Lifetime34;
        byte[] var2Lifetime35;
        byte[] var2Lifetime36;
        byte[] var2Lifetime37;
        byte[] var2Lifetime38;
        byte[] var2Lifetime39;
        byte[] var2Lifetime40;
        byte[] var2Lifetime41;
        byte[] var2Lifetime42;
        byte[] var2Lifetime43;
        byte[] var2Lifetime44;
        byte[] var2Lifetime45;
        byte[] var2Lifetime46;
        byte[] var2Lifetime47;
        byte[] var2Lifetime48;
        byte[] var2Lifetime49;
        byte[] var2Lifetime50;
        byte[] var2Lifetime51;
        byte[] var2Lifetime52;
        byte[] var2Lifetime53;
        byte[] var2Lifetime54;
        byte[] var2Lifetime55;
        byte[] var2Lifetime56;
        byte[] var2Lifetime57;
        byte[] var2Lifetime58;
        byte[] var2Lifetime59;
        byte[] var2Lifetime60;
        byte[] var2Lifetime61;
        byte[] var2Lifetime62;
        byte[] var2Lifetime63;
        byte[] var2Lifetime64;
        byte[] var2Lifetime65;
        byte[] var2Lifetime66;
        byte[] var2Lifetime67;
        byte[] var2Lifetime68;
        byte[] var2Lifetime69;
        byte[] var2Lifetime70;
        byte[] var2Lifetime71;
        byte[] var2Lifetime72;
        byte[] var2Lifetime73;
        byte[] var2Lifetime74;
        byte[] var2Lifetime75;
        byte[] var2Lifetime76;
        byte[] var2Lifetime77;
        byte[] var2Lifetime78;
        byte[] var2Lifetime79;
        byte[] var2Lifetime80;
        byte[] var2Lifetime81;
        byte[] var2Lifetime82;
        byte[] var2Lifetime83;
        byte[] var2Lifetime84;
        byte[] var2Lifetime85;
        byte[] var2Lifetime86;
        try {
          ClientOverlayAndReplySupport.field_e = param1;
          var2 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 115, "TUTORIAL_SHARED,0");
          if (var2 != null) {
            ProgressMessageDialog.field_ub[0] = DualLinkDeque.decodeCp1252Bytes(LoginCredentials.bitwiseXor(param0, -29413), var2);
          }
          var2Lifetime1 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 113, "TUTORIAL_SHARED,1");
          if (null != var2Lifetime1) {
            ProgressMessageDialog.field_ub[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime1);
          }
          var2Lifetime2 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 50, "HELP_HEAD_MAIN");
          if (null != var2Lifetime2) {
            ChatTextAndNavigationSupport.field_a = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime2);
          }
          var2Lifetime3 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 122, "HELP_HEAD,0");
          if (var2Lifetime3 != null) {
            IntrusiveNode.field_i[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime3);
          }
          var2Lifetime4 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 104, "HELP_HEAD,1");
          if (var2Lifetime4 != null) {
            IntrusiveNode.field_i[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime4);
          }
          var2Lifetime5 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 87, "HELP_HEAD,2");
          if (null != var2Lifetime5) {
            IntrusiveNode.field_i[2] = DualLinkDeque.decodeCp1252Bytes(LoginCredentials.bitwiseXor(param0, -29413), var2Lifetime5);
          }
          var2Lifetime6 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 53, "HELP_HEAD,3");
          if (var2Lifetime6 != null) {
            IntrusiveNode.field_i[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime6);
          }
          var2Lifetime7 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 42, "HELP_HEAD,4");
          if (var2Lifetime7 != null) {
            IntrusiveNode.field_i[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime7);
          }
          var2Lifetime8 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 69, "HELP_HEAD,5");
          if (null != var2Lifetime8) {
            IntrusiveNode.field_i[5] = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime8);
          }
          var2Lifetime9 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 120, "HELP_MAIN");
          if (var2Lifetime9 != null) {
            ArchiveNetworkClient.field_i = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime9);
          }
          var2Lifetime10 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 82, "HELP,0");
          if (null != var2Lifetime10) {
            PendingProgressQuery.field_j[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime10);
          }
          var2Lifetime11 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 61, "HELP,1");
          if (var2Lifetime11 != null) {
            PendingProgressQuery.field_j[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime11);
          }
          var2Lifetime12 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 70, "HELP,2");
          if (var2Lifetime12 != null) {
            PendingProgressQuery.field_j[2] = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime12);
          }
          var2Lifetime13 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 111, "HELP,3");
          if (null != var2Lifetime13) {
            PendingProgressQuery.field_j[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime13);
          }
          var2Lifetime14 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 104, "HELP,4");
          if (null != var2Lifetime14) {
            PendingProgressQuery.field_j[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime14);
          }
          var2Lifetime15 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 88, "HELP,5");
          if (var2Lifetime15 != null) {
            PendingProgressQuery.field_j[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime15);
          }
          var2Lifetime16 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 76, "achievement_names,0");
          if (null != var2Lifetime16) {
            CachedArchiveSource.field_m[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime16);
          }
          var2Lifetime17 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 80, "achievement_names,1");
          if (null != var2Lifetime17) {
            CachedArchiveSource.field_m[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime17);
          }
          var2Lifetime18 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 119, "achievement_names,2");
          if (null != var2Lifetime18) {
            CachedArchiveSource.field_m[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime18);
          }
          var2Lifetime19 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 83, "achievement_names,3");
          if (null != var2Lifetime19) {
            CachedArchiveSource.field_m[3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime19);
          }
          var2Lifetime20 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 53, "achievement_names,4");
          if (var2Lifetime20 != null) {
            CachedArchiveSource.field_m[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime20);
          }
          var2Lifetime21 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 102, "achievement_names,5");
          if (null != var2Lifetime21) {
            CachedArchiveSource.field_m[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime21);
          }
          var2Lifetime22 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 50, "achievement_names,6");
          if (var2Lifetime22 != null) {
            CachedArchiveSource.field_m[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime22);
          }
          var2Lifetime23 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 77, "achievement_names,7");
          if (null != var2Lifetime23) {
            CachedArchiveSource.field_m[7] = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime23);
          }
          var2Lifetime24 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 75, "achievement_names,8");
          if (null != var2Lifetime24) {
            CachedArchiveSource.field_m[8] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime24);
          }
          var2Lifetime25 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 42, "achievement_names,9");
          if (null != var2Lifetime25) {
            CachedArchiveSource.field_m[9] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime25);
          }
          var2Lifetime26 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 56, "achievement_names,10");
          if (var2Lifetime26 != null) {
            CachedArchiveSource.field_m[10] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime26);
          }
          var2Lifetime27 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 61, "achievement_criteria,0");
          if (null != var2Lifetime27) {
            WidgetAppearance.field_a[0] = DualLinkDeque.decodeCp1252Bytes(LoginCredentials.bitwiseXor(param0, -29413), var2Lifetime27);
          }
          var2Lifetime28 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 100, "achievement_criteria,1");
          if (var2Lifetime28 != null) {
            WidgetAppearance.field_a[1] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime28);
          }
          var2Lifetime29 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 61, "achievement_criteria,2");
          if (null != var2Lifetime29) {
            WidgetAppearance.field_a[2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime29);
          }
          var2Lifetime30 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 97, "achievement_criteria,3");
          if (null != var2Lifetime30) {
            WidgetAppearance.field_a[3] = DualLinkDeque.decodeCp1252Bytes(LoginCredentials.bitwiseXor(param0, -29413), var2Lifetime30);
          }
          var2Lifetime31 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 71, "achievement_criteria,4");
          if (null != var2Lifetime31) {
            WidgetAppearance.field_a[4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime31);
          }
          var2Lifetime32 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 83, "achievement_criteria,5");
          if (null != var2Lifetime32) {
            WidgetAppearance.field_a[5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime32);
          }
          var2Lifetime33 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 93, "achievement_criteria,6");
          if (null != var2Lifetime33) {
            WidgetAppearance.field_a[6] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime33);
          }
          var2Lifetime34 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 46, "achievement_criteria,7");
          if (var2Lifetime34 != null) {
            WidgetAppearance.field_a[7] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime34);
          }
          var2Lifetime35 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 58, "achievement_criteria,8");
          if (null != var2Lifetime35) {
            WidgetAppearance.field_a[8] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime35);
          }
          var2Lifetime36 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 89, "achievement_criteria,9");
          if (null != var2Lifetime36) {
            WidgetAppearance.field_a[9] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime36);
          }
          var2Lifetime37 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 76, "achievement_criteria,10");
          if (null != var2Lifetime37) {
            WidgetAppearance.field_a[10] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime37);
          }
          var2Lifetime38 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 46, "gameoptlabels,0");
          if (var2Lifetime38 != null) {
            MouseWheelInput.field_f[0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime38);
          }
          var2Lifetime39 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 106, "gameoptnames,0,0");
          if (var2Lifetime39 != null) {
            ChatColorAndFrameSupport.field_g[0][0] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime39);
          }
          var2Lifetime40 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 86, "gameoptnames,0,1");
          if (var2Lifetime40 != null) {
            ChatColorAndFrameSupport.field_g[0][1] = DualLinkDeque.decodeCp1252Bytes(LoginCredentials.bitwiseXor(param0, -29413), var2Lifetime40);
          }
          var2Lifetime41 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 87, "gameoptnames,0,2");
          if (var2Lifetime41 != null) {
            ChatColorAndFrameSupport.field_g[0][2] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime41);
          }
          var2Lifetime42 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 75, "gameoptnames,0,3");
          if (null != var2Lifetime42) {
            ChatColorAndFrameSupport.field_g[0][3] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime42);
          }
          var2Lifetime43 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 47, "gameoptnames,0,4");
          if (null != var2Lifetime43) {
            ChatColorAndFrameSupport.field_g[0][4] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime43);
          }
          var2Lifetime44 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 68, "gameoptnames,0,5");
          if (var2Lifetime44 != null) {
            ChatColorAndFrameSupport.field_g[0][5] = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime44);
          }
          var2Lifetime45 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 99, "gameoptnames,0,6");
          if (var2Lifetime45 != null) {
            ChatColorAndFrameSupport.field_g[0][6] = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime45);
          }
          var2Lifetime46 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 85, "VICTORY_WHITE");
          if (null != var2Lifetime46) {
            IntrusiveNodeHashTable.field_l = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime46);
          }
          var2Lifetime47 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 44, "VICTORY_BLACK");
          if (null != var2Lifetime47) {
            LobbyCheckbox.field_Eb = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime47);
          }
          var2Lifetime48 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 64, "VICTORY_NONE");
          if (var2Lifetime48 != null) {
            LobbyAndAccountResources.field_d = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime48);
          }
          var2Lifetime49 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 66, "VICTORY_STALEMATE");
          if (var2Lifetime49 != null) {
            ScrollableLobbyPane.field_Nb = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime49);
          }
          var2Lifetime50 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 74, "USER_RAN_OUT_OF_TIME");
          if (null != var2Lifetime50) {
            DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime50);
          }
          var2Lifetime51 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 50, "WHITE_IN_CHECK");
          if (var2Lifetime51 != null) {
            DualLinkNode.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime51);
          }
          var2Lifetime52 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 88, "BLACK_IN_CHECK");
          if (var2Lifetime52 != null) {
            MarkerSliderRenderer.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime52);
          }
          var2Lifetime53 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 59, "MENU_TEXT_GENERAL_INFO");
          if (null != var2Lifetime53) {
            ArchiveErrorAndLobbyText.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime53);
          }
          var2Lifetime54 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 94, "MENU_TEXT_PAWN");
          if (null != var2Lifetime54) {
            AccountAndArchiveBootstrapSupport.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime54);
          }
          var2Lifetime55 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 121, "MENU_TEXT_ROOK");
          if (var2Lifetime55 != null) {
            PasswordLoginCredentials.field_g = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime55);
          }
          var2Lifetime56 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 81, "MENU_TEXT_KNIGHT");
          if (var2Lifetime56 != null) {
            RichTextWidget.field_Z = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime56);
          }
          var2Lifetime57 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 112, "MENU_TEXT_BISHOP");
          if (null != var2Lifetime57) {
            LoginPanel.field_P = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime57);
          }
          var2Lifetime58 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 119, "MENU_TEXT_QUEEN");
          if (var2Lifetime58 != null) {
            DequeWidgetContainer.field_H = DualLinkDeque.decodeCp1252Bytes(param0 ^ -29413, var2Lifetime58);
          }
          var2Lifetime59 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 52, "MENU_TEXT_KING");
          if (null != var2Lifetime59) {
            ChessAchievementSubmission.field_p = DualLinkDeque.decodeCp1252Bytes(param0 ^ -29413, var2Lifetime59);
          }
          if (param0 != 5) {
            return;
          }
          var2Lifetime60 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 96, "MENU_TEXT_MOVES_COLON");
          if (var2Lifetime60 != null) {
            ArchiveSourceManager.field_k = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime60);
          }
          var2Lifetime61 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 77, "MENU_TEXT_GRAPHICS_FASTEST");
          if (var2Lifetime61 != null) {
            LoginCredentials.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime61);
          }
          var2Lifetime62 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 50, "MENU_TEXT_GRAPHICS_MEDIUM");
          if (null != var2Lifetime62) {
            MarkerSliderRenderer.field_t = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime62);
          }
          var2Lifetime63 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 81, "MENU_TEXT_GRAPHICS_BEST");
          if (null != var2Lifetime63) {
            MatchPointerControl.field_h = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime63);
          }
          var2Lifetime64 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 77, "YOUR_MOVE");
          if (null != var2Lifetime64) {
            DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime64);
          }
          var2Lifetime65 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 42, "WHITE_TO_MOVE");
          if (var2Lifetime65 != null) {
            AccountNameCheck.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime65);
          }
          var2Lifetime66 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 99, "BLACK_TO_MOVE");
          if (var2Lifetime66 != null) {
            FullscreenNoticeType.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime66);
          }
          var2Lifetime67 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 52, "PLAYER_TO_MOVE");
          if (var2Lifetime67 != null) {
            ChatAndFontSupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime67);
          }
          var2Lifetime68 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 85, "SEL_PIECE_CANNOT_MOVE");
          if (var2Lifetime68 != null) {
            RegistrationAgreementPane.field_N = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime68);
          }
          var2Lifetime69 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 49, "YOU_ARE_PLAYING_AS");
          if (var2Lifetime69 != null) {
            IsaacCipher.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime69);
          }
          var2Lifetime70 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 57, "PLAYER");
          if (null != var2Lifetime70) {
            HighscorePlayerEntry.field_j = DualLinkDeque.decodeCp1252Bytes(param0 ^ -29413, var2Lifetime70);
          }
          var2Lifetime71 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 73, "RATING");
          if (var2Lifetime71 != null) {
            GameConnectionStage.field_f = DualLinkDeque.decodeCp1252Bytes(param0 ^ -29413, var2Lifetime71);
          }
          var2Lifetime72 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 126, "PLAYED");
          if (var2Lifetime72 != null) {
            ChessBoardRenderer.field_y = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime72);
          }
          var2Lifetime73 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 79, "RATING_PER_WON");
          if (null != var2Lifetime73) {
            ModalDialogHost.field_O = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime73);
          }
          var2Lifetime74 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 75, "RATING_PER_LOST");
          if (var2Lifetime74 != null) {
            AccountNameCheck.field_g = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime74);
          }
          var2Lifetime75 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 48, "RATING_PER_DRAWN");
          if (var2Lifetime75 != null) {
            IntrusiveNodeHashTable.field_a = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime75);
          }
          var2Lifetime76 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 84, "PERCENT");
          if (null != var2Lifetime76) {
            LoginPanel.field_S = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime76);
          }
          var2Lifetime77 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 83, "NA");
          if (null != var2Lifetime77) {
            Chess.field_C = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime77);
          }
          var2Lifetime78 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 102, "COLSTR_WHITE");
          if (var2Lifetime78 != null) {
            ChatVisibilityAndAccountResultState.field_e = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime78);
          }
          var2Lifetime79 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 95, "COLSTR_BLACK");
          if (null != var2Lifetime79) {
            WidgetTextLinkRenderer.field_e = DualLinkDeque.decodeCp1252Bytes(param0 ^ -29413, var2Lifetime79);
          }
          var2Lifetime80 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 64, "OTHER_PLAYER_RESIGNED_BEFORE_FIRST_MOVE");
          if (var2Lifetime80 != null) {
            DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime80);
          }
          var2Lifetime81 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 56, "BOTH_PLAYERS_RESIGNED_BEFORE_FIRST_MOVE");
          if (null != var2Lifetime81) {
            DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime81);
          }
          var2Lifetime82 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 63, "GAME_FINISHED_BEFORE_FIRST_MOVE");
          if (null != var2Lifetime82) {
            TextFieldFrameRenderer.field_F = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime82);
          }
          var2Lifetime83 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 60, "PLAYERNAME_YOU");
          if (var2Lifetime83 != null) {
            AccountRequestText.field_b = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime83);
          }
          var2Lifetime84 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 66, "PLAYERNAME_YOUR_FRIEND");
          if (null != var2Lifetime84) {
            ChessBoardAndInterfaceAssets.field_c = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime84);
          }
          var2Lifetime85 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 119, "_2D_MODE");
          if (var2Lifetime85 != null) {
            LobbyOutputAndQuickChatSupport.field_f = DualLinkDeque.decodeCp1252Bytes(-29410, var2Lifetime85);
          }
          var2Lifetime86 = LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 121, "_3D_MODE");
          if (var2Lifetime86 != null) {
            NodeHashTableIterator.field_f = DualLinkDeque.decodeCp1252Bytes(param0 - 29415, var2Lifetime86);
          }
          ClientOverlayAndReplySupport.field_e = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_315_0 = var2_ref;
          stackIn_315_1 = new StringBuilder().append("q.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_316_2 = "null";
          } else {
            stackIn_316_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_315_0), ((StringBuilder) (Object) stackIn_315_1).append(stackIn_316_2).append(')').toString());
        }
    }

    final static String normalizeAccountNameForRequest(CharSequence param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        char[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        String stackIn_33_0 = null;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Chess.field_G;
        try {
          var2_int = param0.length();
          var3 = -67 / ((param1 - 58) / 59);
          if (var2_int > 20) {
            var2_int = 20;
          }
          var4 = new char[var2_int];
          var5 = 0;
          while (var5 < var2_int) {
            var6 = param0.charAt(var5);
            if (var6 >= 65 &&
              var6 <= 90) {
              var4[var5] = (char)(32 + var6);
              if (var7 != 0) {
                if (var6 >= 97 &&
                  122 >= var6 ||
                  var6 >= 48 &&
                  var6 <= 57) {
                  var4[var5] = (char) var6;
                  var4[var5] = '_';
                } else {
                  var4[var5] = '_';
                }
              }
            } else {
              if (var6 >= 97 &&
                122 >= var6 ||
                var6 >= 48 &&
                var6 <= 57) {
                var4[var5] = (char) var6;
                if (var7 != 0) {
                  var4[var5] = '_';
                }
              } else {
                var4[var5] = '_';
              }
            }
            var5++;
            if (var7 == 0) {
              continue;
            }
            break;
          }
          stackIn_33_0 = new String(var4);
          return stackIn_33_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_37_0 = var2;
          stackIn_37_1 = new StringBuilder().append("q.B(");
          if (param0 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void attachQuickChatSubmenu(QuickChatMenu param0, int param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            return;
          }
          ArchiveLoadingProgress.field_c.addChildWidget((byte) 127, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("q.F(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearChessTextAndInterfaceReferences(int param0) {
        try {
          field_b = null;
          field_a = null;
          field_c = null;
          if (param0 != 5) {
            ChessTextAndInterfaceSupport.normalizeAccountNameForRequest((CharSequence) null, (byte) 34);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "q.C(" + param0 + ')');
        }
    }

    final static void resendPendingAchievementPackets(int param0, int param1) {
        Object var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = Chess.field_G;
        try {
          var2 = (ChessAchievementSubmission) (ProgressMessageDialog.field_vb.beginBackward(-18110));
          do {
            if (null == var2) {
              var2 = ArrayWidgetContainer.field_D.beginBackward(-18110);
              break;
            }
            GameAppletShell.writeChessAchievementSubmission((ChessAchievementSubmission) (var2), 15079, param0);
            var2 = (ChessAchievementSubmission) (ProgressMessageDialog.field_vb.nextBackward((byte) -106));
          } while (var3 == 0);
          if (param1 < 30) {
            field_c = (String) null;
          }
          while (null != var2) {
            StrongCacheEntry.writeAccountFlagQuery(4, param0);
            var2 = ArrayWidgetContainer.field_D.nextBackward((byte) -117);
            if (var3 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) (var2), "q.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static void updateChatPanelInputAndRows(int param0, int param1, boolean param2, int param3) {
        LobbyWidget stackIn_36_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        LobbyChatMessage var4 = null;
        RuntimeException var4_ref = null;
        LobbyWidget var5 = null;
        String var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        var7 = Chess.field_G;
        try {
          if (EncodedNameLoginCredentials.field_j.field_i != Chess.field_E) {
            VertexNormalAccumulator.field_a = VertexNormalAccumulator.field_a + (-Chess.field_E + EncodedNameLoginCredentials.field_j.field_i);
            Chess.field_E = EncodedNameLoginCredentials.field_j.field_i;
          }
          if (LoginCredentialType.field_b > CachedArchiveSource.field_F) {
            CachedArchiveSource.field_F = CachedArchiveSource.field_F + 1;
          }
          if (CachedArchiveSource.field_F <= 0) {
            return;
          }
          DebouncedFieldValidator.layoutChatPanelTransition((byte) -89);
          AccountNameAvailabilityValidator.field_m.updateRootWidgetInput(param2, (byte) 88);
          if (AccountRegistrationPanel.field_O != null) {
            boolean decompiledSharedTail0 = !(!LobbyChatMenuState.field_b);
            if (!decompiledSharedTail0) {
              AccountRegistrationPanel.field_O = null;
              decompiledSharedTail0 = (var7 != 0);
            }
            if (decompiledSharedTail0) {
              AccountRegistrationPanel.field_O.processPointerInput(param0 + 6725, AccountNameAvailabilityValidator.field_m.field_wb, AccountNameAvailabilityValidator.field_m.field_U, param2);
            }
          }
          if (param0 != -6844) {
            ChessTextAndInterfaceSupport.normalizeAccountNameForRequest((CharSequence) null, (byte) 55);
          }
          var4_int = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4_int >= 5))) {
            var5 = DelegatingCanvas.field_d[var4_int];
            stackIn_36_0 = var5;
            if (var7 == 0) {
              if (stackIn_36_0 != null) {
                if (var5.field_L != 0) {
                  LobbyChatMenuState.openChatVisibilityContextMenu(var4_int, var5, (byte) 62);
                }
                var6 = ChatVisibilityAndAccountResultState.getChatVisibilityPreference(99, var4_int);
                ChessPieceAndFontSupport.field_i[var4_int].field_jb = StrongCacheEntry.field_z[var6];
                UiWidget.field_l[var4_int].field_db = BitPacketBuffer.field_x[var6];
              }
              var4_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_36_0 = ContentTransitionDialog.field_jb;
          }
          if (stackIn_36_0.field_L != 0) {
            GzipInflater.field_h = new ReportPlayerPanel(ContentTransitionDialog.field_jb.field_U, ContentTransitionDialog.field_jb.field_wb, ContentTransitionDialog.field_jb.field_M, ContentTransitionDialog.field_jb.field_pb, param3, ToggleCheckboxWidget.field_P, PendingProgressSubmission.field_s, SectorCacheStore.field_b, EditableTextField.field_P, QuickChatCategoryCache.field_g, MarkerSliderRenderer.field_k, (String) null, 0L);
          }
          var4 = TextLineMetrics.updateChatHistoryRows(BirthDateValidator.field_g, param1, SoundCache.field_g, param0 ^ -6836);
          if (var4 != null) {
            ChatContextAndLeaderboardSupport.openChatMessageContextMenu(var4, -90);
          }
          var5_ref = NineSlicePanelSprites.updateChatInputLabelAndGetHint((byte) 93);
          if (var5_ref != null) {
            ReportPlayerPanel.field_Mb = var5_ref;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var4_ref), "q.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_b = new SoftwareModelMesh[7];
        field_a = "Passwords can only contain letters and numbers";
        field_c = "Unpacking models";
    }
}
