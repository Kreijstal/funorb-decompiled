/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameStringTable extends IntrusiveNode {
    int field_l;
    static String field_i;
    int field_k;
    static int field_j;

    final static void loadLocalizedGameText(int param0, Archive param1) {
        RuntimeException stackIn_294_0 = null;
        StringBuilder stackIn_294_1 = null;
        String stackIn_295_2 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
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
        var3 = TrackController.field_F ? 1 : 0;
        try {
          IndexedSoundEffects.field_b = param1;
          var2 = DualLinkNode.readNamedGameTextBytes("game_name", -523);
          if (null != var2) {
            Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2);
          }
          var2Lifetime1 = DualLinkNode.readNamedGameTextBytes("pauseanim", -523);
          if (var2Lifetime1 != null) {
            ModalDialogHost.field_E = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime1);
          }
          var2Lifetime2 = DualLinkNode.readNamedGameTextBytes("first_page", -523);
          if (var2Lifetime2 != null) {
            EmailFormatValidator.field_n = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime2);
          }
          var2Lifetime3 = DualLinkNode.readNamedGameTextBytes("next_page", -523);
          if (var2Lifetime3 != null) {
            ChatMessageRecord.field_o = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime3);
          }
          var2Lifetime4 = DualLinkNode.readNamedGameTextBytes("button_pause_options", -523);
          if (var2Lifetime4 != null) {
            NineSliceFrame.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime4);
          }
          var2Lifetime5 = DualLinkNode.readNamedGameTextBytes("button_esc_key", param0 ^ -522);
          if (null != var2Lifetime5) {
            LoginMethod.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 ^ 32203, var2Lifetime5);
          }
          var2Lifetime6 = DualLinkNode.readNamedGameTextBytes("button_restart_level", -523);
          if (var2Lifetime6 != null) {
            AccountValidationAndDecoderState.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime6);
          }
          var2Lifetime7 = DualLinkNode.readNamedGameTextBytes("button_bkspc_key", -523);
          if (var2Lifetime7 != null) {
            PendingAchievementQuery.field_i = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime7);
          }
          var2Lifetime8 = DualLinkNode.readNamedGameTextBytes("level_bonus", param0 ^ -522);
          if (null != var2Lifetime8) {
            QuickChatPhraseDefinition.field_o = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime8);
          }
          var2Lifetime9 = DualLinkNode.readNamedGameTextBytes("level_bonus_doubled", param0 - 526);
          if (null != var2Lifetime9) {
            RandomAccessCacheFile.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime9);
          }
          var2Lifetime10 = DualLinkNode.readNamedGameTextBytes("hint_level3", -523);
          if (var2Lifetime10 != null) {
            QuickChatPhraseCache.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime10);
          }
          var2Lifetime11 = DualLinkNode.readNamedGameTextBytes("hint_oops", -523);
          if (null != var2Lifetime11) {
            DelayedInboundPacket.field_n = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 ^ 32203, var2Lifetime11);
          }
          var2Lifetime12 = DualLinkNode.readNamedGameTextBytes("hint_controls", -523);
          if (null != var2Lifetime12) {
            AsyncUrlDownload.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime12);
          }
          var2Lifetime13 = DualLinkNode.readNamedGameTextBytes("hint_move_push", param0 ^ -522);
          if (null != var2Lifetime13) {
            TextLineMetrics.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime13);
          }
          var2Lifetime14 = DualLinkNode.readNamedGameTextBytes("hint_ditto", -523);
          if (param0 != 3) {
            field_j = -91;
          }
          if (var2Lifetime14 != null) {
            OverlayAndSoundEffectState.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime14);
          }
          var2Lifetime15 = DualLinkNode.readNamedGameTextBytes("hint_finish", -523);
          if (null != var2Lifetime15) {
            ArchiveLoadingProgress.field_g = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime15);
          }
          var2Lifetime16 = DualLinkNode.readNamedGameTextBytes("hint_tooltips", param0 - 526);
          if (null != var2Lifetime16) {
            InboundPacketAndTextSupport.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime16);
          }
          var2Lifetime17 = DualLinkNode.readNamedGameTextBytes("continu", -523);
          if (var2Lifetime17 != null) {
            TrackController.field_C = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 ^ 32203, var2Lifetime17);
          }
          var2Lifetime18 = DualLinkNode.readNamedGameTextBytes("score_colon", -523);
          if (null != var2Lifetime18) {
            AccountServiceResult.field_d = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime18);
          }
          var2Lifetime19 = DualLinkNode.readNamedGameTextBytes("level_value_colon", -523);
          if (null != var2Lifetime19) {
            GameServiceMode.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime19);
          }
          var2Lifetime20 = DualLinkNode.readNamedGameTextBytes("time_bonus_colon", param0 - 526);
          if (var2Lifetime20 != null) {
            WeightedObjectCache.field_c = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime20);
          }
          var2Lifetime21 = DualLinkNode.readNamedGameTextBytes("level", -523);
          if (null != var2Lifetime21) {
            LevelView.field_r = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime21);
          }
          var2Lifetime22 = DualLinkNode.readNamedGameTextBytes("colon_space", -523);
          if (var2Lifetime22 != null) {
            TrackAnimationParticle.field_k = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime22);
          }
          var2Lifetime23 = DualLinkNode.readNamedGameTextBytes("congratulations", -523);
          if (var2Lifetime23 != null) {
            DirectByteStorage.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime23);
          }
          var2Lifetime24 = DualLinkNode.readNamedGameTextBytes("instructionLabels,0", param0 - 526);
          if (var2Lifetime24 != null) {
            MovingBlock.field_p[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime24);
          }
          var2Lifetime25 = DualLinkNode.readNamedGameTextBytes("instructionLabels,1", -523);
          if (null != var2Lifetime25) {
            MovingBlock.field_p[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime25);
          }
          var2Lifetime26 = DualLinkNode.readNamedGameTextBytes("instructionLabels,2", param0 ^ -522);
          if (var2Lifetime26 != null) {
            MovingBlock.field_p[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime26);
          }
          var2Lifetime27 = DualLinkNode.readNamedGameTextBytes("instructionLabels,3", -523);
          if (var2Lifetime27 != null) {
            MovingBlock.field_p[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime27);
          }
          var2Lifetime28 = DualLinkNode.readNamedGameTextBytes("tooltips,0", -523);
          if (null != var2Lifetime28) {
            LeaderboardPlayerName.field_c[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(CheckmarkCheckboxRenderer.bitwiseXor(param0, 32203), var2Lifetime28);
          }
          var2Lifetime29 = DualLinkNode.readNamedGameTextBytes("tooltips,1", -523);
          if (null != var2Lifetime29) {
            LeaderboardPlayerName.field_c[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime29);
          }
          var2Lifetime30 = DualLinkNode.readNamedGameTextBytes("tooltips,2", -523);
          if (null != var2Lifetime30) {
            LeaderboardPlayerName.field_c[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime30);
          }
          var2Lifetime31 = DualLinkNode.readNamedGameTextBytes("tooltips,3", -523);
          if (var2Lifetime31 != null) {
            LeaderboardPlayerName.field_c[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(CheckmarkCheckboxRenderer.bitwiseXor(param0, 32203), var2Lifetime31);
          }
          var2Lifetime32 = DualLinkNode.readNamedGameTextBytes("tooltips,4", -523);
          if (var2Lifetime32 != null) {
            LeaderboardPlayerName.field_c[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime32);
          }
          var2Lifetime33 = DualLinkNode.readNamedGameTextBytes("tooltips,5", param0 ^ -522);
          if (var2Lifetime33 != null) {
            LeaderboardPlayerName.field_c[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime33);
          }
          var2Lifetime34 = DualLinkNode.readNamedGameTextBytes("tooltips,6", param0 - 526);
          if (var2Lifetime34 != null) {
            LeaderboardPlayerName.field_c[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime34);
          }
          var2Lifetime35 = DualLinkNode.readNamedGameTextBytes("tooltips,7", -523);
          if (null != var2Lifetime35) {
            LeaderboardPlayerName.field_c[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(CheckmarkCheckboxRenderer.bitwiseXor(param0, 32203), var2Lifetime35);
          }
          var2Lifetime36 = DualLinkNode.readNamedGameTextBytes("tooltips,8", -523);
          if (var2Lifetime36 != null) {
            LeaderboardPlayerName.field_c[8] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime36);
          }
          var2Lifetime37 = DualLinkNode.readNamedGameTextBytes("tooltips,9", -523);
          if (var2Lifetime37 != null) {
            LeaderboardPlayerName.field_c[9] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime37);
          }
          var2Lifetime38 = DualLinkNode.readNamedGameTextBytes("tooltips,10", -523);
          if (var2Lifetime38 != null) {
            LeaderboardPlayerName.field_c[10] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime38);
          }
          var2Lifetime39 = DualLinkNode.readNamedGameTextBytes("tooltips,11", -523);
          if (null != var2Lifetime39) {
            LeaderboardPlayerName.field_c[11] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime39);
          }
          var2Lifetime40 = DualLinkNode.readNamedGameTextBytes("tooltips,12", -523);
          if (null != var2Lifetime40) {
            LeaderboardPlayerName.field_c[12] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime40);
          }
          var2Lifetime41 = DualLinkNode.readNamedGameTextBytes("achievement_names,0", param0 - 526);
          if (null != var2Lifetime41) {
            DelayedInboundPacket.field_k[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime41);
          }
          var2Lifetime42 = DualLinkNode.readNamedGameTextBytes("achievement_names,1", -523);
          if (null != var2Lifetime42) {
            DelayedInboundPacket.field_k[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime42);
          }
          var2Lifetime43 = DualLinkNode.readNamedGameTextBytes("achievement_names,2", -523);
          if (var2Lifetime43 != null) {
            DelayedInboundPacket.field_k[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime43);
          }
          var2Lifetime44 = DualLinkNode.readNamedGameTextBytes("achievement_names,3", -523);
          if (var2Lifetime44 != null) {
            DelayedInboundPacket.field_k[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime44);
          }
          var2Lifetime45 = DualLinkNode.readNamedGameTextBytes("achievement_names,4", -523);
          if (null != var2Lifetime45) {
            DelayedInboundPacket.field_k[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime45);
          }
          var2Lifetime46 = DualLinkNode.readNamedGameTextBytes("achievement_names,5", -523);
          if (null != var2Lifetime46) {
            DelayedInboundPacket.field_k[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime46);
          }
          var2Lifetime47 = DualLinkNode.readNamedGameTextBytes("achievement_names,6", -523);
          if (var2Lifetime47 != null) {
            DelayedInboundPacket.field_k[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(CheckmarkCheckboxRenderer.bitwiseXor(param0, 32203), var2Lifetime47);
          }
          var2Lifetime48 = DualLinkNode.readNamedGameTextBytes("achievement_names,7", -523);
          if (null != var2Lifetime48) {
            DelayedInboundPacket.field_k[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(CheckmarkCheckboxRenderer.bitwiseXor(param0, 32203), var2Lifetime48);
          }
          var2Lifetime49 = DualLinkNode.readNamedGameTextBytes("achievement_names,8", param0 ^ -522);
          if (null != var2Lifetime49) {
            DelayedInboundPacket.field_k[8] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime49);
          }
          var2Lifetime50 = DualLinkNode.readNamedGameTextBytes("achievement_names,9", -523);
          if (var2Lifetime50 != null) {
            DelayedInboundPacket.field_k[9] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime50);
          }
          var2Lifetime51 = DualLinkNode.readNamedGameTextBytes("achievement_names,10", -523);
          if (var2Lifetime51 != null) {
            DelayedInboundPacket.field_k[10] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime51);
          }
          var2Lifetime52 = DualLinkNode.readNamedGameTextBytes("achievement_names,11", -523);
          if (null != var2Lifetime52) {
            DelayedInboundPacket.field_k[11] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime52);
          }
          var2Lifetime53 = DualLinkNode.readNamedGameTextBytes("achievement_names,12", -523);
          if (var2Lifetime53 != null) {
            DelayedInboundPacket.field_k[12] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime53);
          }
          var2Lifetime54 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,0", -523);
          if (null != var2Lifetime54) {
            LevelCatalog.field_b[0] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime54);
          }
          var2Lifetime55 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,1", -523);
          if (var2Lifetime55 != null) {
            LevelCatalog.field_b[1] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime55);
          }
          var2Lifetime56 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,2", -523);
          if (null != var2Lifetime56) {
            LevelCatalog.field_b[2] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime56);
          }
          var2Lifetime57 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,3", -523);
          if (null != var2Lifetime57) {
            LevelCatalog.field_b[3] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime57);
          }
          var2Lifetime58 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,4", param0 - 526);
          if (var2Lifetime58 != null) {
            LevelCatalog.field_b[4] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime58);
          }
          var2Lifetime59 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,5", -523);
          if (var2Lifetime59 != null) {
            LevelCatalog.field_b[5] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime59);
          }
          var2Lifetime60 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,6", param0 - 526);
          if (null != var2Lifetime60) {
            LevelCatalog.field_b[6] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime60);
          }
          var2Lifetime61 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,7", -523);
          if (var2Lifetime61 != null) {
            LevelCatalog.field_b[7] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime61);
          }
          var2Lifetime62 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,8", -523);
          if (var2Lifetime62 != null) {
            LevelCatalog.field_b[8] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime62);
          }
          var2Lifetime63 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,9", -523);
          if (var2Lifetime63 != null) {
            LevelCatalog.field_b[9] = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime63);
          }
          var2Lifetime64 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,10", param0 - 526);
          if (var2Lifetime64 != null) {
            LevelCatalog.field_b[10] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime64);
          }
          var2Lifetime65 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,11", param0 ^ -522);
          if (null != var2Lifetime65) {
            LevelCatalog.field_b[11] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime65);
          }
          var2Lifetime66 = DualLinkNode.readNamedGameTextBytes("achievement_criteria,12", -523);
          if (var2Lifetime66 != null) {
            LevelCatalog.field_b[12] = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime66);
          }
          var2Lifetime67 = DualLinkNode.readNamedGameTextBytes("login_register", param0 ^ -522);
          if (null != var2Lifetime67) {
            IntrusiveNode.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime67);
          }
          var2Lifetime68 = DualLinkNode.readNamedGameTextBytes("str_tooltips", param0 ^ -522);
          if (var2Lifetime68 != null) {
            LeaderboardPlayerName.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime68);
          }
          var2Lifetime69 = DualLinkNode.readNamedGameTextBytes("okay", -523);
          if (var2Lifetime69 != null) {
            ProxyAuthenticationRequiredException.field_a = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime69);
          }
          var2Lifetime70 = DualLinkNode.readNamedGameTextBytes("all", -523);
          if (null != var2Lifetime70) {
            RotatedTrackSpriteFrames.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 ^ 32203, var2Lifetime70);
          }
          var2Lifetime71 = DualLinkNode.readNamedGameTextBytes("mine", -523);
          if (null != var2Lifetime71) {
            AccountCreationResultPanel.field_qb = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime71);
          }
          var2Lifetime72 = DualLinkNode.readNamedGameTextBytes("besteach", -523);
          if (var2Lifetime72 != null) {
            ModalDialogHost.field_J = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime72);
          }
          var2Lifetime73 = DualLinkNode.readNamedGameTextBytes("showall", -523);
          if (null != var2Lifetime73) {
            IsaacRandom.field_h = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime73);
          }
          var2Lifetime74 = DualLinkNode.readNamedGameTextBytes("showmine", param0 ^ -522);
          if (var2Lifetime74 != null) {
            PlayerNameAndScoreState.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime74);
          }
          var2Lifetime75 = DualLinkNode.readNamedGameTextBytes("showbesteach", -523);
          if (var2Lifetime75 != null) {
            LeaderboardPlayerName.field_g = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime75);
          }
          var2Lifetime76 = DualLinkNode.readNamedGameTextBytes("instructions1", -523);
          if (var2Lifetime76 != null) {
            EmailAndRasterSupport.field_b = Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime76);
          }
          var2Lifetime77 = DualLinkNode.readNamedGameTextBytes("instructions2", -523);
          if (null != var2Lifetime77) {
            RotarySelectorRenderer.field_e = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime77);
          }
          var2Lifetime78 = DualLinkNode.readNamedGameTextBytes("congrats_free", -523);
          if (var2Lifetime78 != null) {
            Cp1252AndAccountSupport.decodeCp1252Bytes(param0 + 32197, var2Lifetime78);
          }
          var2Lifetime79 = DualLinkNode.readNamedGameTextBytes("congrats_full", -523);
          if (null != var2Lifetime79) {
            PasswordValidator.field_n = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime79);
          }
          var2Lifetime80 = DualLinkNode.readNamedGameTextBytes("benefits_25levels", -523);
          if (var2Lifetime80 != null) {
            Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime80);
          }
          var2Lifetime81 = DualLinkNode.readNamedGameTextBytes("unreachedlevel_custommessage", -523);
          if (var2Lifetime81 != null) {
            GameKeyHandler.field_f = Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var2Lifetime81);
          }
          IndexedSoundEffects.field_b = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_294_0 = var2_ref;
          stackIn_294_1 = new StringBuilder().append("vk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_295_2 = "null";
          } else {
            stackIn_295_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_294_0), ((StringBuilder) (Object) stackIn_294_1).append(stackIn_295_2).append(')').toString());
        }
        if (GameApplet.field_j != 0) {
          TrackController.field_F = (var3 == 0);
        }
    }

    final static String getPendingAccountPagePath(boolean param0) {
        RuntimeException var1 = null;
        String stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_j = -13;
          }
          stackIn_4_0 = NamedRgbSpriteLoader.field_b;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "vk.C(" + param0 + ')');
        }
    }

    private GameStringTable() throws Throwable {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          throw new Error();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "vk.<init>()");
        }
    }

    public static void clearGameStringTableReferences(int param0) {
        if (param0 != 2) {
          return;
        }
        try {
          field_i = null;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "vk.A(" + param0 + ')');
        }
    }

    static {
        field_i = "Try again";
    }
}
