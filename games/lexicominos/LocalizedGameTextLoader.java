/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LocalizedGameTextLoader {
    static int[] field_c;
    static String field_d;
    static String[] field_a;
    static AudioOutput field_b;

    final static void showGameOverlayIfEnabled(int param0) {
        if (!FullscreenFocusCanvas.isGameOverlayOpen(-17977)) {
          return;
        }
        try {
          GradientPanelPainter.showGameOverlay(param0, false, (byte) -36);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ce.D(" + param0 + ')');
        }
    }

    final static PendingAchievementQuery queueAchievementQuery(int param0, int param1) {
        PendingAchievementQuery stackIn_1_0 = null;
        RuntimeException decompiledCaughtException = null;
        PendingAchievementQuery var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        try {
          var2 = new PendingAchievementQuery();
          var3 = -126 % ((param1 + 11) / 51);
          DualLinkDeque.field_f.addLast(109, var2);
          ProxyAuthenticationRequiredException.writeSingleByteRequest(param0, 2);
          stackIn_1_0 = var2;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2_ref), "ce.C(" + param0 + ',' + param1 + ')');
        }
    }

    final static void loadLocalizedGameText(boolean param0, ResourceArchive param1) {
        String stackIn_44_0 = null;
        boolean stackIn_45_1 = false;
        String stackIn_55_0 = null;
        boolean stackIn_56_1 = false;
        String stackIn_77_0 = null;
        boolean stackIn_78_1 = false;
        String stackIn_84_0 = null;
        boolean stackIn_85_1 = false;
        String stackIn_106_0 = null;
        boolean stackIn_107_1 = false;
        String stackIn_114_0 = null;
        boolean stackIn_115_1 = false;
        String stackIn_126_0 = null;
        boolean stackIn_127_1 = false;
        String stackIn_141_0 = null;
        boolean stackIn_142_1 = false;
        String stackIn_151_0 = null;
        boolean stackIn_152_1 = false;
        String stackIn_200_0 = null;
        boolean stackIn_201_1 = false;
        String stackIn_208_0 = null;
        boolean stackIn_209_1 = false;
        String stackIn_224_0 = null;
        boolean stackIn_225_1 = false;
        String stackIn_232_0 = null;
        boolean stackIn_233_1 = false;
        String stackIn_242_0 = null;
        boolean stackIn_243_1 = false;
        String stackIn_257_0 = null;
        boolean stackIn_258_1 = false;
        String stackIn_277_0 = null;
        boolean stackIn_278_1 = false;
        String stackIn_290_0 = null;
        boolean stackIn_291_1 = false;
        RuntimeException stackIn_303_0 = null;
        StringBuilder stackIn_303_1 = null;
        String stackIn_304_2 = null;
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
        try {
          BitPacketBuffer.field_u = param1;
          var2 = ArchiveIndex.readLocalizedGameTextBytes("defaultlang", true);
          if (var2 != null) {
            CachedArchiveSource.field_s = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2);
          }
          var2Lifetime1 = ArchiveIndex.readLocalizedGameTextBytes("waitingfor_animations", true);
          if (null != var2Lifetime1) {
            MouseWheelInput.field_e = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime1);
          }
          var2Lifetime2 = ArchiveIndex.readLocalizedGameTextBytes("loading_animations", true);
          if (null != var2Lifetime2) {
            AlphaWidgetContainer.field_F = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime2);
          }
          var2Lifetime3 = ArchiveIndex.readLocalizedGameTextBytes("unpacking_animations", true);
          if (null != var2Lifetime3) {
            HuffmanCodec.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime3);
          }
          var2Lifetime4 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,0", true);
          if (var2Lifetime4 != null) {
            ChatMessage.field_d[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime4);
          }
          if (param0) {
            LocalizedGameTextLoader.queueAchievementQuery(-91, 19);
          }
          var2Lifetime5 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,1", true);
          if (null != var2Lifetime5) {
            ChatMessage.field_d[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime5);
          }
          var2Lifetime6 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,2", true);
          if (null != var2Lifetime6) {
            ChatMessage.field_d[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime6);
          }
          var2Lifetime7 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,3", true);
          if (null != var2Lifetime7) {
            ChatMessage.field_d[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime7);
          }
          var2Lifetime8 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,4", true);
          if (null != var2Lifetime8) {
            ChatMessage.field_d[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime8);
          }
          var2Lifetime9 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,5", true);
          if (null != var2Lifetime9) {
            ChatMessage.field_d[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime9);
          }
          var2Lifetime10 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,6", true);
          if (var2Lifetime10 != null) {
            ChatMessage.field_d[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime10);
          }
          stackIn_44_0 = "achievement_names,7";
          stackIn_45_1 = !(param0);
          var2Lifetime11 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_44_0, stackIn_45_1);
          if (null != var2Lifetime11) {
            ChatMessage.field_d[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime11);
          }
          var2Lifetime12 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,8", true);
          if (null != var2Lifetime12) {
            ChatMessage.field_d[8] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime12);
          }
          stackIn_55_0 = "achievement_names,9";
          stackIn_56_1 = !(param0);
          var2Lifetime13 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_55_0, stackIn_56_1);
          if (var2Lifetime13 != null) {
            ChatMessage.field_d[9] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime13);
          }
          var2Lifetime14 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,10", true);
          if (null != var2Lifetime14) {
            ChatMessage.field_d[10] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime14);
          }
          var2Lifetime15 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,11", true);
          if (var2Lifetime15 != null) {
            ChatMessage.field_d[11] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime15);
          }
          var2Lifetime16 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,12", true);
          if (null != var2Lifetime16) {
            ChatMessage.field_d[12] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime16);
          }
          var2Lifetime17 = ArchiveIndex.readLocalizedGameTextBytes("achievement_names,13", true);
          if (var2Lifetime17 != null) {
            ChatMessage.field_d[13] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime17);
          }
          stackIn_77_0 = "achievement_names,14";
          stackIn_78_1 = !(param0);
          var2Lifetime18 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_77_0, stackIn_78_1);
          if (var2Lifetime18 != null) {
            ChatMessage.field_d[14] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime18);
          }
          stackIn_84_0 = "achievement_names,15";
          stackIn_85_1 = !(param0);
          var2Lifetime19 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_84_0, stackIn_85_1);
          if (null != var2Lifetime19) {
            ChatMessage.field_d[15] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime19);
          }
          var2Lifetime20 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,0", true);
          if (var2Lifetime20 != null) {
            SocialContactEntry.field_ib[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime20);
          }
          var2Lifetime21 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,1", true);
          if (var2Lifetime21 != null) {
            SocialContactEntry.field_ib[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime21);
          }
          var2Lifetime22 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,2", true);
          if (null != var2Lifetime22) {
            SocialContactEntry.field_ib[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime22);
          }
          var2Lifetime23 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,3", true);
          if (var2Lifetime23 != null) {
            SocialContactEntry.field_ib[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime23);
          }
          stackIn_106_0 = "achievement_criteria,4";
          stackIn_107_1 = !(param0);
          var2Lifetime24 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_106_0, stackIn_107_1);
          if (var2Lifetime24 != null) {
            SocialContactEntry.field_ib[4] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime24);
          }
          stackIn_114_0 = "achievement_criteria,5";
          stackIn_115_1 = !(param0);
          var2Lifetime25 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_114_0, stackIn_115_1);
          if (var2Lifetime25 != null) {
            SocialContactEntry.field_ib[5] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime25);
          }
          var2Lifetime26 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,6", true);
          if (var2Lifetime26 != null) {
            SocialContactEntry.field_ib[6] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime26);
          }
          stackIn_126_0 = "achievement_criteria,7";
          stackIn_127_1 = !(param0);
          var2Lifetime27 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_126_0, stackIn_127_1);
          if (null != var2Lifetime27) {
            SocialContactEntry.field_ib[7] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime27);
          }
          var2Lifetime28 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,8", true);
          if (null != var2Lifetime28) {
            SocialContactEntry.field_ib[8] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime28);
          }
          var2Lifetime29 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,9", true);
          if (var2Lifetime29 != null) {
            SocialContactEntry.field_ib[9] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime29);
          }
          stackIn_141_0 = "achievement_criteria,10";
          stackIn_142_1 = !(param0);
          var2Lifetime30 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_141_0, stackIn_142_1);
          if (null != var2Lifetime30) {
            SocialContactEntry.field_ib[10] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime30);
          }
          var2Lifetime31 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,11", true);
          if (null != var2Lifetime31) {
            SocialContactEntry.field_ib[11] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime31);
          }
          stackIn_151_0 = "achievement_criteria,12";
          stackIn_152_1 = !(param0);
          var2Lifetime32 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_151_0, stackIn_152_1);
          if (var2Lifetime32 != null) {
            SocialContactEntry.field_ib[12] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime32);
          }
          var2Lifetime33 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,13", true);
          if (var2Lifetime33 != null) {
            SocialContactEntry.field_ib[13] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime33);
          }
          var2Lifetime34 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,14", true);
          if (var2Lifetime34 != null) {
            SocialContactEntry.field_ib[14] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime34);
          }
          var2Lifetime35 = ArchiveIndex.readLocalizedGameTextBytes("achievement_criteria,15", true);
          if (null != var2Lifetime35) {
            SocialContactEntry.field_ib[15] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime35);
          }
          var2Lifetime36 = ArchiveIndex.readLocalizedGameTextBytes("gameover", true);
          if (var2Lifetime36 != null) {
            ClientCanvasRenderer.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime36);
          }
          var2Lifetime37 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p1,0", true);
          if (var2Lifetime37 != null) {
            TextFieldValidator.field_j[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime37);
          }
          var2Lifetime38 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p1,1", true);
          if (var2Lifetime38 != null) {
            TextFieldValidator.field_j[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime38);
          }
          var2Lifetime39 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p3,0", true);
          if (null != var2Lifetime39) {
            WordBoardDictionary.field_c[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime39);
          }
          var2Lifetime40 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p3,1", true);
          if (var2Lifetime40 != null) {
            WordBoardDictionary.field_c[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime40);
          }
          var2Lifetime41 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p3,2", true);
          if (var2Lifetime41 != null) {
            WordBoardDictionary.field_c[2] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime41);
          }
          var2Lifetime42 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p3,3", true);
          if (var2Lifetime42 != null) {
            WordBoardDictionary.field_c[3] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime42);
          }
          var2Lifetime43 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p4,0", true);
          if (null != var2Lifetime43) {
            TextLayout.field_b[0] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime43);
          }
          var2Lifetime44 = ArchiveIndex.readLocalizedGameTextBytes("instructions_p4,1", true);
          if (null != var2Lifetime44) {
            TextLayout.field_b[1] = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime44);
          }
          stackIn_200_0 = "_1of4";
          stackIn_201_1 = !(param0);
          var2Lifetime45 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_200_0, stackIn_201_1);
          if (var2Lifetime45 != null) {
            MusicPatchNode.field_D = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime45);
          }
          stackIn_208_0 = "_2of4";
          stackIn_209_1 = !(param0);
          var2Lifetime46 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_208_0, stackIn_209_1);
          if (var2Lifetime46 != null) {
            NanoFrameTimer.field_k = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime46);
          }
          var2Lifetime47 = ArchiveIndex.readLocalizedGameTextBytes("_3of4", true);
          if (null != var2Lifetime47) {
            DisplayModeController.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime47);
          }
          var2Lifetime48 = ArchiveIndex.readLocalizedGameTextBytes("_4of4", true);
          if (var2Lifetime48 != null) {
            ModalDialogHost.field_E = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime48);
          }
          stackIn_224_0 = "tutorial_p1";
          stackIn_225_1 = !(param0);
          var2Lifetime49 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_224_0, stackIn_225_1);
          if (null != var2Lifetime49) {
            RichTextLayout.field_n = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime49);
          }
          stackIn_232_0 = "tutorial_p2";
          stackIn_233_1 = !(param0);
          var2Lifetime50 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_232_0, stackIn_233_1);
          if (null != var2Lifetime50) {
            TriangleMesh.field_D = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime50);
          }
          var2Lifetime51 = ArchiveIndex.readLocalizedGameTextBytes("tutorial_p3", true);
          if (var2Lifetime51 != null) {
            EmailValidationError.field_b = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime51);
          }
          stackIn_242_0 = "tutorial_p4";
          stackIn_243_1 = !(param0);
          var2Lifetime52 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_242_0, stackIn_243_1);
          if (var2Lifetime52 != null) {
            RichTextLayout.field_q = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime52);
          }
          var2Lifetime53 = ArchiveIndex.readLocalizedGameTextBytes("END", true);
          if (var2Lifetime53 != null) {
            HighScoreTable.field_l = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime53);
          }
          var2Lifetime54 = ArchiveIndex.readLocalizedGameTextBytes("OF", true);
          if (null != var2Lifetime54) {
            PackedWordDictionary.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime54);
          }
          stackIn_257_0 = "TUTORIAL";
          stackIn_258_1 = !(param0);
          var2Lifetime55 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_257_0, stackIn_258_1);
          if (null != var2Lifetime55) {
            ArchiveLoadingProgress.field_g = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime55);
          }
          var2Lifetime56 = ArchiveIndex.readLocalizedGameTextBytes("xquest", true);
          if (null != var2Lifetime56) {
            GradientPanelPainter.field_t = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime56);
          }
          var2Lifetime57 = ArchiveIndex.readLocalizedGameTextBytes("tutorialp1_word1", true);
          if (var2Lifetime57 != null) {
            LoginCredentialKind.field_a = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime57);
          }
          var2Lifetime58 = ArchiveIndex.readLocalizedGameTextBytes("tutorialp2_word1", true);
          if (null != var2Lifetime58) {
            StripedProgressWidget.field_L = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime58);
          }
          stackIn_277_0 = "tutorialp3_word1";
          stackIn_278_1 = !(param0);
          var2Lifetime59 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_277_0, stackIn_278_1);
          if (var2Lifetime59 != null) {
            DelayedGamePacket.field_n = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime59);
          }
          var2Lifetime60 = ArchiveIndex.readLocalizedGameTextBytes("tutorialp3_word2", true);
          if (var2Lifetime60 != null) {
            ProxySocketConnector.field_d = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime60);
          }
          var2Lifetime61 = ArchiveIndex.readLocalizedGameTextBytes("tutorialp3_word3", true);
          if (var2Lifetime61 != null) {
            LabeledWidgetContainer.field_G = AccountTextSupport.decodeCp1252Bytes((byte) -55, var2Lifetime61);
          }
          stackIn_290_0 = "keycode_rotate_1";
          stackIn_291_1 = !(param0);
          var2Lifetime62 = ArchiveIndex.readLocalizedGameTextBytes(stackIn_290_0, stackIn_291_1);
          if (var2Lifetime62 != null) {
            ArchiveLoadStep.field_c = var2Lifetime62[0] & 255;
          }
          var2Lifetime63 = ArchiveIndex.readLocalizedGameTextBytes("keycode_antirotate_1", true);
          if (null != var2Lifetime63) {
            GzipDecompressor.field_e = var2Lifetime63[0] & 255;
          }
          BitPacketBuffer.field_u = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_303_0 = var2_ref;
          stackIn_303_1 = new StringBuilder().append("ce.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_304_2 = "null";
          } else {
            stackIn_304_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_303_0), ((StringBuilder) (Object) stackIn_303_1).append(stackIn_304_2).append(')').toString());
        }
    }

    public static void clearLocalizedTextSupportReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_c = null;
          if (param0 != -5602) {
            LocalizedGameTextLoader.showGameOverlayIfEnabled(52);
          }
          field_a = null;
          field_b = null;
          field_d = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "ce.B(" + param0 + ')');
        }
    }

    static {
        field_c = new int[]{19, 33, 31, 40, 50, 26, 49, 30, 33};
        field_a = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
