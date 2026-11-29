/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TorquingTextResources {
    static Random field_e;
    static int[] field_d;
    static int field_a;
    static TooltipPanel[] field_b;
    static boolean field_c;
    static LoginCredentialKind field_f;

    final static void loadLocalizedGameText(byte param0, ResourceArchive param1) {
        RuntimeException stackIn_354_0 = null;
        StringBuilder stackIn_354_1 = null;
        String stackIn_355_2 = null;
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
        byte[] var2Lifetime82;
        byte[] var2Lifetime83;
        byte[] var2Lifetime84;
        byte[] var2Lifetime85;
        byte[] var2Lifetime86;
        byte[] var2Lifetime87;
        byte[] var2Lifetime88;
        byte[] var2Lifetime89;
        byte[] var2Lifetime90;
        byte[] var2Lifetime91;
        byte[] var2Lifetime92;
        byte[] var2Lifetime93;
        byte[] var2Lifetime94;
        byte[] var2Lifetime95;
        byte[] var2Lifetime96;
        byte[] var2Lifetime97;
        byte[] var2Lifetime98;
        byte[] var2Lifetime99;
        try {
          AccountServiceResult.field_i = param1;
          var2 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 115, "gamename");
          if (var2 != null) {
            ScaledCubicCurve.field_i = SecondaryNodeDeque.decodeCp1252(var2, false);
          }
          var2Lifetime1 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 117, "benefits_6worlds");
          if (var2Lifetime1 != null) {
            DialWidgetRenderer.field_b = SecondaryNodeDeque.decodeCp1252(var2Lifetime1, false);
          }
          var2Lifetime2 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -25, "benefits_30levels");
          if (null != var2Lifetime2) {
            ColorGradientTextureOperation.field_t = SecondaryNodeDeque.decodeCp1252(var2Lifetime2, false);
          }
          var2Lifetime3 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 110, "benefits_newtwists");
          if (var2Lifetime3 != null) {
            TriangleContactSupport.field_j = SecondaryNodeDeque.decodeCp1252(var2Lifetime3, false);
          }
          var2Lifetime4 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 106, "spikes");
          if (null != var2Lifetime4) {
            MeshScalingSupport.field_b = SecondaryNodeDeque.decodeCp1252(var2Lifetime4, false);
          }
          var2Lifetime5 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -59, "gyro");
          if (var2Lifetime5 != null) {
            InvertTextureOperation.field_u = SecondaryNodeDeque.decodeCp1252(var2Lifetime5, false);
          }
          var2Lifetime6 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 112, "shield");
          if (null != var2Lifetime6) {
            UnderlinedTextRenderer.field_i = SecondaryNodeDeque.decodeCp1252(var2Lifetime6, false);
          }
          var2Lifetime7 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -79, "skin");
          if (null != var2Lifetime7) {
            ScrollingCircleRenderer.field_c = SecondaryNodeDeque.decodeCp1252(var2Lifetime7, false);
          }
          var2Lifetime8 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -43, "unknown_quantity");
          if (null != var2Lifetime8) {
            MenuLayer.field_b = SecondaryNodeDeque.decodeCp1252(var2Lifetime8, false);
          }
          var2Lifetime9 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -51, "space_x_unknown");
          if (null != var2Lifetime9) {
            DirectionalLightingTextureOperation.field_u = SecondaryNodeDeque.decodeCp1252(var2Lifetime9, false);
          }
          var2Lifetime10 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -98, "yourscore");
          if (null != var2Lifetime10) {
            ColorRowCache.field_e = SecondaryNodeDeque.decodeCp1252(var2Lifetime10, false);
          }
          var2Lifetime11 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 124, "freegame_completed");
          if (null != var2Lifetime11) {
            ArchiveLoadProgress.field_m = SecondaryNodeDeque.decodeCp1252(var2Lifetime11, false);
          }
          var2Lifetime12 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -56, "worldcolon");
          if (var2Lifetime12 != null) {
            OutgoingPacketState.field_c = SecondaryNodeDeque.decodeCp1252(var2Lifetime12, false);
          }
          var2Lifetime13 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 104, "levelcolon");
          if (null != var2Lifetime13) {
            SecondaryNodeDeque.field_b = SecondaryNodeDeque.decodeCp1252(var2Lifetime13, false);
          }
          var2Lifetime14 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -84, "achievement_names,0");
          if (var2Lifetime14 != null) {
            QuickChatParameterKind.field_b[0] = SecondaryNodeDeque.decodeCp1252(var2Lifetime14, false);
          }
          var2Lifetime15 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 113, "achievement_names,1");
          if (var2Lifetime15 != null) {
            QuickChatParameterKind.field_b[1] = SecondaryNodeDeque.decodeCp1252(var2Lifetime15, false);
          }
          var2Lifetime16 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -61, "achievement_names,2");
          if (null != var2Lifetime16) {
            QuickChatParameterKind.field_b[2] = SecondaryNodeDeque.decodeCp1252(var2Lifetime16, false);
          }
          var2Lifetime17 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 108, "achievement_names,3");
          if (var2Lifetime17 != null) {
            QuickChatParameterKind.field_b[3] = SecondaryNodeDeque.decodeCp1252(var2Lifetime17, false);
          }
          var2Lifetime18 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -61, "achievement_names,4");
          if (null != var2Lifetime18) {
            QuickChatParameterKind.field_b[4] = SecondaryNodeDeque.decodeCp1252(var2Lifetime18, false);
          }
          var2Lifetime19 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 112, "achievement_names,5");
          if (null != var2Lifetime19) {
            QuickChatParameterKind.field_b[5] = SecondaryNodeDeque.decodeCp1252(var2Lifetime19, false);
          }
          var2Lifetime20 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -69, "achievement_names,6");
          if (var2Lifetime20 != null) {
            QuickChatParameterKind.field_b[6] = SecondaryNodeDeque.decodeCp1252(var2Lifetime20, false);
          }
          var2Lifetime21 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -50, "achievement_names,7");
          if (null != var2Lifetime21) {
            QuickChatParameterKind.field_b[7] = SecondaryNodeDeque.decodeCp1252(var2Lifetime21, false);
          }
          var2Lifetime22 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -49, "achievement_names,8");
          if (var2Lifetime22 != null) {
            QuickChatParameterKind.field_b[8] = SecondaryNodeDeque.decodeCp1252(var2Lifetime22, false);
          }
          var2Lifetime23 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 104, "achievement_names,9");
          if (var2Lifetime23 != null) {
            QuickChatParameterKind.field_b[9] = SecondaryNodeDeque.decodeCp1252(var2Lifetime23, false);
          }
          var2Lifetime24 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -97, "achievement_names,10");
          if (null != var2Lifetime24) {
            QuickChatParameterKind.field_b[10] = SecondaryNodeDeque.decodeCp1252(var2Lifetime24, false);
          }
          var2Lifetime25 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -120, "achievement_names,11");
          if (null != var2Lifetime25) {
            QuickChatParameterKind.field_b[11] = SecondaryNodeDeque.decodeCp1252(var2Lifetime25, false);
          }
          var2Lifetime26 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 106, "achievement_names,12");
          if (null != var2Lifetime26) {
            QuickChatParameterKind.field_b[12] = SecondaryNodeDeque.decodeCp1252(var2Lifetime26, false);
          }
          var2Lifetime27 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -60, "achievement_names,13");
          if (var2Lifetime27 != null) {
            QuickChatParameterKind.field_b[13] = SecondaryNodeDeque.decodeCp1252(var2Lifetime27, false);
          }
          var2Lifetime28 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -104, "achievement_names,14");
          if (var2Lifetime28 != null) {
            QuickChatParameterKind.field_b[14] = SecondaryNodeDeque.decodeCp1252(var2Lifetime28, false);
          }
          var2Lifetime29 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -22, "achievement_names,15");
          if (null != var2Lifetime29) {
            QuickChatParameterKind.field_b[15] = SecondaryNodeDeque.decodeCp1252(var2Lifetime29, false);
          }
          var2Lifetime30 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -73, "achievement_names,16");
          if (var2Lifetime30 != null) {
            QuickChatParameterKind.field_b[16] = SecondaryNodeDeque.decodeCp1252(var2Lifetime30, false);
          }
          var2Lifetime31 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -62, "achievement_criteria,0");
          if (var2Lifetime31 != null) {
            AchievementRequirements.field_a[0] = SecondaryNodeDeque.decodeCp1252(var2Lifetime31, false);
          }
          var2Lifetime32 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -49, "achievement_criteria,1");
          if (null != var2Lifetime32) {
            AchievementRequirements.field_a[1] = SecondaryNodeDeque.decodeCp1252(var2Lifetime32, false);
          }
          var2Lifetime33 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 109, "achievement_criteria,2");
          if (var2Lifetime33 != null) {
            AchievementRequirements.field_a[2] = SecondaryNodeDeque.decodeCp1252(var2Lifetime33, false);
          }
          var2Lifetime34 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 125, "achievement_criteria,3");
          if (var2Lifetime34 != null) {
            AchievementRequirements.field_a[3] = SecondaryNodeDeque.decodeCp1252(var2Lifetime34, false);
          }
          var2Lifetime35 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 113, "achievement_criteria,4");
          if (var2Lifetime35 != null) {
            AchievementRequirements.field_a[4] = SecondaryNodeDeque.decodeCp1252(var2Lifetime35, false);
          }
          var2Lifetime36 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 116, "achievement_criteria,5");
          if (null != var2Lifetime36) {
            AchievementRequirements.field_a[5] = SecondaryNodeDeque.decodeCp1252(var2Lifetime36, false);
          }
          var2Lifetime37 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 108, "achievement_criteria,6");
          var3 = -99 / ((20 - param0) / 43);
          if (null != var2Lifetime37) {
            AchievementRequirements.field_a[6] = SecondaryNodeDeque.decodeCp1252(var2Lifetime37, false);
          }
          var2Lifetime38 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -112, "achievement_criteria,7");
          if (var2Lifetime38 != null) {
            AchievementRequirements.field_a[7] = SecondaryNodeDeque.decodeCp1252(var2Lifetime38, false);
          }
          var2Lifetime39 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 119, "achievement_criteria,8");
          if (null != var2Lifetime39) {
            AchievementRequirements.field_a[8] = SecondaryNodeDeque.decodeCp1252(var2Lifetime39, false);
          }
          var2Lifetime40 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 111, "achievement_criteria,9");
          if (var2Lifetime40 != null) {
            AchievementRequirements.field_a[9] = SecondaryNodeDeque.decodeCp1252(var2Lifetime40, false);
          }
          var2Lifetime41 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 127, "achievement_criteria,10");
          if (null != var2Lifetime41) {
            AchievementRequirements.field_a[10] = SecondaryNodeDeque.decodeCp1252(var2Lifetime41, false);
          }
          var2Lifetime42 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 106, "achievement_criteria,11");
          if (var2Lifetime42 != null) {
            AchievementRequirements.field_a[11] = SecondaryNodeDeque.decodeCp1252(var2Lifetime42, false);
          }
          var2Lifetime43 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 104, "achievement_criteria,12");
          if (null != var2Lifetime43) {
            AchievementRequirements.field_a[12] = SecondaryNodeDeque.decodeCp1252(var2Lifetime43, false);
          }
          var2Lifetime44 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 117, "achievement_criteria,13");
          if (var2Lifetime44 != null) {
            AchievementRequirements.field_a[13] = SecondaryNodeDeque.decodeCp1252(var2Lifetime44, false);
          }
          var2Lifetime45 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 121, "achievement_criteria,14");
          if (null != var2Lifetime45) {
            AchievementRequirements.field_a[14] = SecondaryNodeDeque.decodeCp1252(var2Lifetime45, false);
          }
          var2Lifetime46 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 115, "achievement_criteria,15");
          if (null != var2Lifetime46) {
            AchievementRequirements.field_a[15] = SecondaryNodeDeque.decodeCp1252(var2Lifetime46, false);
          }
          var2Lifetime47 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -48, "achievement_criteria,16");
          if (null != var2Lifetime47) {
            AchievementRequirements.field_a[16] = SecondaryNodeDeque.decodeCp1252(var2Lifetime47, false);
          }
          var2Lifetime48 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -54, "powerup_descriptions,0");
          if (null != var2Lifetime48) {
            ViewportSizingController.field_n[0] = SecondaryNodeDeque.decodeCp1252(var2Lifetime48, false);
          }
          var2Lifetime49 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -71, "powerup_descriptions,1");
          if (null != var2Lifetime49) {
            ViewportSizingController.field_n[1] = SecondaryNodeDeque.decodeCp1252(var2Lifetime49, false);
          }
          var2Lifetime50 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 118, "powerup_descriptions,2");
          if (var2Lifetime50 != null) {
            ViewportSizingController.field_n[2] = SecondaryNodeDeque.decodeCp1252(var2Lifetime50, false);
          }
          var2Lifetime51 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 105, "powerup_descriptions,4");
          if (null != var2Lifetime51) {
            ViewportSizingController.field_n[4] = SecondaryNodeDeque.decodeCp1252(var2Lifetime51, false);
          }
          var2Lifetime52 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -114, "powerup_descriptions,5");
          if (null != var2Lifetime52) {
            ViewportSizingController.field_n[5] = SecondaryNodeDeque.decodeCp1252(var2Lifetime52, false);
          }
          var2Lifetime53 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 112, "powerup_descriptions,6");
          if (null != var2Lifetime53) {
            ViewportSizingController.field_n[6] = SecondaryNodeDeque.decodeCp1252(var2Lifetime53, false);
          }
          var2Lifetime54 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -100, "powerup_descriptions,7");
          if (var2Lifetime54 != null) {
            ViewportSizingController.field_n[7] = SecondaryNodeDeque.decodeCp1252(var2Lifetime54, false);
          }
          var2Lifetime55 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 119, "powerup_descriptions,8");
          if (var2Lifetime55 != null) {
            ViewportSizingController.field_n[8] = SecondaryNodeDeque.decodeCp1252(var2Lifetime55, false);
          }
          var2Lifetime56 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 112, "powerup_descriptions,9");
          if (var2Lifetime56 != null) {
            ViewportSizingController.field_n[9] = SecondaryNodeDeque.decodeCp1252(var2Lifetime56, false);
          }
          var2Lifetime57 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -29, "powerup_descriptions,18");
          if (var2Lifetime57 != null) {
            ViewportSizingController.field_n[18] = SecondaryNodeDeque.decodeCp1252(var2Lifetime57, false);
          }
          var2Lifetime58 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -74, "surface_descriptions,0");
          if (null != var2Lifetime58) {
            ClientException.field_d[0] = SecondaryNodeDeque.decodeCp1252(var2Lifetime58, false);
          }
          var2Lifetime59 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 114, "surface_descriptions,1");
          if (var2Lifetime59 != null) {
            ClientException.field_d[1] = SecondaryNodeDeque.decodeCp1252(var2Lifetime59, false);
          }
          var2Lifetime60 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 127, "surface_descriptions,2");
          if (null != var2Lifetime60) {
            ClientException.field_d[2] = SecondaryNodeDeque.decodeCp1252(var2Lifetime60, false);
          }
          var2Lifetime61 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -119, "surface_descriptions,3");
          if (var2Lifetime61 != null) {
            ClientException.field_d[3] = SecondaryNodeDeque.decodeCp1252(var2Lifetime61, false);
          }
          var2Lifetime62 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 117, "surface_descriptions,4");
          if (null != var2Lifetime62) {
            ClientException.field_d[4] = SecondaryNodeDeque.decodeCp1252(var2Lifetime62, false);
          }
          var2Lifetime63 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 119, "surface_descriptions,5");
          if (null != var2Lifetime63) {
            ClientException.field_d[5] = SecondaryNodeDeque.decodeCp1252(var2Lifetime63, false);
          }
          var2Lifetime64 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 109, "nameofthegame");
          if (null != var2Lifetime64) {
            ClientMusicState.field_a = SecondaryNodeDeque.decodeCp1252(var2Lifetime64, false);
          }
          var2Lifetime65 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 117, "gyro_warning");
          if (var2Lifetime65 != null) {
            LevelPhysicsIntegrator.field_c = SecondaryNodeDeque.decodeCp1252(var2Lifetime65, false);
          }
          var2Lifetime66 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -108, "lookoutfor");
          if (var2Lifetime66 != null) {
            DebouncedFieldValidator.field_c = SecondaryNodeDeque.decodeCp1252(var2Lifetime66, false);
          }
          var2Lifetime67 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -70, "surfaces_colon");
          if (var2Lifetime67 != null) {
            NameSuggestionsPanel.field_G = SecondaryNodeDeque.decodeCp1252(var2Lifetime67, false);
          }
          var2Lifetime68 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 123, "noanimalsharmed");
          if (null != var2Lifetime68) {
            IntrusiveNode.field_i = SecondaryNodeDeque.decodeCp1252(var2Lifetime68, false);
          }
          var2Lifetime69 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -119, "timemeanspoints");
          if (var2Lifetime69 != null) {
            SecondaryNodeDeque.decodeCp1252(var2Lifetime69, false);
          }
          var2Lifetime70 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -93, "torquing_bonus");
          if (var2Lifetime70 != null) {
            SocketJs5Transport.field_s = SecondaryNodeDeque.decodeCp1252(var2Lifetime70, false);
          }
          var2Lifetime71 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 111, "world_level");
          if (var2Lifetime71 != null) {
            HighscorePlayerNameEntry.field_b = SecondaryNodeDeque.decodeCp1252(var2Lifetime71, false);
          }
          var2Lifetime72 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -87, "click_to_skip");
          if (null != var2Lifetime72) {
            VolumeScaledPcmStream.field_q = SecondaryNodeDeque.decodeCp1252(var2Lifetime72, false);
          }
          var2Lifetime73 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -121, "world_complete");
          if (null != var2Lifetime73) {
            DefaultTextWidgetRenderer.field_n = SecondaryNodeDeque.decodeCp1252(var2Lifetime73, false);
          }
          var2Lifetime74 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -26, "powerups_collected");
          if (null != var2Lifetime74) {
            ColorCacheRow.field_l = SecondaryNodeDeque.decodeCp1252(var2Lifetime74, false);
          }
          var2Lifetime75 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 119, "highscores_all");
          if (null != var2Lifetime75) {
            ContactRosterEntry.field_lb = SecondaryNodeDeque.decodeCp1252(var2Lifetime75, false);
          }
          var2Lifetime76 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -55, "highscores_mine");
          if (var2Lifetime76 != null) {
            DelayedPacketQueue.field_a = SecondaryNodeDeque.decodeCp1252(var2Lifetime76, false);
          }
          var2Lifetime77 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -64, "highscores_besteach");
          if (var2Lifetime77 != null) {
            DelayedIncomingPacket.field_m = SecondaryNodeDeque.decodeCp1252(var2Lifetime77, false);
          }
          var2Lifetime78 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 107, "graphics_low");
          if (null != var2Lifetime78) {
            SpriteSampleTextureOperation.field_t = SecondaryNodeDeque.decodeCp1252(var2Lifetime78, false);
          }
          var2Lifetime79 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -87, "graphics_medium");
          if (var2Lifetime79 != null) {
            FullscreenNoticeType.field_c = SecondaryNodeDeque.decodeCp1252(var2Lifetime79, false);
          }
          var2Lifetime80 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -84, "graphics_high");
          if (null != var2Lifetime80) {
            SpriteState.field_q = SecondaryNodeDeque.decodeCp1252(var2Lifetime80, false);
          }
          var2Lifetime81 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 123, "soundcolon");
          if (null != var2Lifetime81) {
            IntHashTable.field_e = SecondaryNodeDeque.decodeCp1252(var2Lifetime81, false);
          }
          var2Lifetime82 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -71, "musiccolon");
          if (var2Lifetime82 != null) {
            TextureOperation.field_o = SecondaryNodeDeque.decodeCp1252(var2Lifetime82, false);
          }
          var2Lifetime83 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -124, "graphicscolonspace");
          if (var2Lifetime83 != null) {
            ArchiveContainerSupport.field_a = SecondaryNodeDeque.decodeCp1252(var2Lifetime83, false);
          }
          var2Lifetime84 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -67, "nursery_slopes");
          if (var2Lifetime84 != null) {
            CrossedWaveMaskTextureOperation.field_x = SecondaryNodeDeque.decodeCp1252(var2Lifetime84, false);
          }
          var2Lifetime85 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 122, "squared_away");
          if (null != var2Lifetime85) {
            LevelProgressRequestState.field_r = SecondaryNodeDeque.decodeCp1252(var2Lifetime85, false);
          }
          var2Lifetime86 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 117, "next_steps");
          if (null != var2Lifetime86) {
            PolarDisplacementTextureOperation.field_u = SecondaryNodeDeque.decodeCp1252(var2Lifetime86, false);
          }
          var2Lifetime87 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 121, "straight_and_narrow");
          if (null != var2Lifetime87) {
            AccountAndAchievementLabels.field_b = SecondaryNodeDeque.decodeCp1252(var2Lifetime87, false);
          }
          var2Lifetime88 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -122, "bombing_along");
          if (var2Lifetime88 != null) {
            TextureMetadata.field_f = SecondaryNodeDeque.decodeCp1252(var2Lifetime88, false);
          }
          var2Lifetime89 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 116, "amazing");
          if (var2Lifetime89 != null) {
            InheritedWidgetStyle.field_gb = SecondaryNodeDeque.decodeCp1252(var2Lifetime89, false);
          }
          var2Lifetime90 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 106, "circuitous_route");
          if (null != var2Lifetime90) {
            ScrollingCircleRenderer.field_b = SecondaryNodeDeque.decodeCp1252(var2Lifetime90, false);
          }
          var2Lifetime91 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -29, "leap_of_faith");
          if (var2Lifetime91 != null) {
            MeshFaceNormal.field_e = SecondaryNodeDeque.decodeCp1252(var2Lifetime91, false);
          }
          var2Lifetime92 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -30, "mustlogin,0");
          if (var2Lifetime92 != null) {
            TriangleContactSupport.field_k[0] = SecondaryNodeDeque.decodeCp1252(var2Lifetime92, false);
          }
          var2Lifetime93 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -101, "mustlogin,1");
          if (null != var2Lifetime93) {
            TriangleContactSupport.field_k[1] = SecondaryNodeDeque.decodeCp1252(var2Lifetime93, false);
          }
          var2Lifetime94 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 117, "mustlogin,2");
          if (null != var2Lifetime94) {
            TriangleContactSupport.field_k[2] = SecondaryNodeDeque.decodeCp1252(var2Lifetime94, false);
          }
          var2Lifetime95 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -26, "mustlogin,3");
          if (var2Lifetime95 != null) {
            TriangleContactSupport.field_k[3] = SecondaryNodeDeque.decodeCp1252(var2Lifetime95, false);
          }
          var2Lifetime96 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 126, "mustlogin,4");
          if (var2Lifetime96 != null) {
            TriangleContactSupport.field_k[4] = SecondaryNodeDeque.decodeCp1252(var2Lifetime96, false);
          }
          var2Lifetime97 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 123, "mustlogin,5");
          if (var2Lifetime97 != null) {
            TriangleContactSupport.field_k[5] = SecondaryNodeDeque.decodeCp1252(var2Lifetime97, false);
          }
          var2Lifetime98 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) 126, "mustlogin,6");
          if (var2Lifetime98 != null) {
            TriangleContactSupport.field_k[6] = SecondaryNodeDeque.decodeCp1252(var2Lifetime98, false);
          }
          var2Lifetime99 = AccountIdentifierState.loadAccountResourceGroupBytes((byte) -66, "mustlogin,7");
          if (var2Lifetime99 != null) {
            TriangleContactSupport.field_k[7] = SecondaryNodeDeque.decodeCp1252(var2Lifetime99, false);
          }
          AccountServiceResult.field_i = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_354_0 = var2_ref;
          stackIn_354_1 = new StringBuilder().append("hg.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_355_2 = "null";
          } else {
            stackIn_355_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_354_0), ((StringBuilder) (Object) stackIn_354_1).append(stackIn_355_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_f = null;
        field_e = null;
        if (param0) {
          return;
        }
        try {
          field_d = null;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "hg.B(" + param0 + ')');
        }
    }

    final static void drawHorizontalThreeSlice(boolean param0, int param1, int param2, int param3, Sprite[] param4) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = Torquing.field_u;
        try {
          if (param4 != null &&
            param2 > 0) {
            if (param0) {
              field_e = (Random) null;
            }
            var5_int = param4[0].field_w;
            var6 = param4[2].field_w;
            var7 = param4[1].field_w;
            param4[0].draw(param1, param3);
            param4[2].draw(param1 - (-param2 + var6), param3);
            SoftwareRasterizer.saveClip(SecondaryNodeDeque.field_c);
            SoftwareRasterizer.intersectClip(param1 + var5_int, param3, -var6 + param2 + param1, param3 + param4[1].field_u);
            var8 = var5_int + param1;
            var9 = -var6 + param1 + param2;
            param1 = var8;
            while (param1 < var9) {
              param4[1].draw(param1, param3);
              param1 = param1 + var7;
              if (var10 != 0) {
                return;
              }
            }
            SoftwareRasterizer.restoreClip(SecondaryNodeDeque.field_c);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("hg.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    static {
        field_e = new Random();
        field_a = 0;
        field_f = new LoginCredentialKind(2);
    }
}
