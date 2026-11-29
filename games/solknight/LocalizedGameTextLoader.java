/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LocalizedGameTextLoader {
    static int field_a;

    final static void loadLocalizedGameText(Archive param0, int param1) {
        RuntimeException stackIn_355_0 = null;
        StringBuilder stackIn_355_1 = null;
        String stackIn_356_2 = null;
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
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          TextArchiveAndMouseSupport.field_a = param0;
          var2 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "gamename");
          if (null != var2) {
            SaveResultsPromptAndUiResources.field_c = Archive.decodeCp1252(true, var2);
          }
          var2Lifetime1 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "captions,0");
          if (null != var2Lifetime1) {
            StatefulWidgetTheme.field_s[0] = Archive.decodeCp1252(true, var2Lifetime1);
          }
          var2Lifetime2 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "captions,1");
          if (null != var2Lifetime2) {
            StatefulWidgetTheme.field_s[1] = Archive.decodeCp1252(true, var2Lifetime2);
          }
          var2Lifetime3 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "captions,2");
          if (var2Lifetime3 != null) {
            StatefulWidgetTheme.field_s[2] = Archive.decodeCp1252(true, var2Lifetime3);
          }
          var2Lifetime4 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,0");
          if (var2Lifetime4 != null) {
            BufferedCacheFile.field_m[0] = Archive.decodeCp1252(true, var2Lifetime4);
          }
          var2Lifetime5 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,1");
          if (null != var2Lifetime5) {
            BufferedCacheFile.field_m[1] = Archive.decodeCp1252(true, var2Lifetime5);
          }
          var2Lifetime6 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,2");
          if (var2Lifetime6 != null) {
            BufferedCacheFile.field_m[2] = Archive.decodeCp1252(true, var2Lifetime6);
          }
          var2Lifetime7 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,3");
          if (var2Lifetime7 != null) {
            BufferedCacheFile.field_m[3] = Archive.decodeCp1252(true, var2Lifetime7);
          }
          var2Lifetime8 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,4");
          if (var2Lifetime8 != null) {
            BufferedCacheFile.field_m[4] = Archive.decodeCp1252(true, var2Lifetime8);
          }
          var2Lifetime9 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,5");
          if (null != var2Lifetime9) {
            BufferedCacheFile.field_m[5] = Archive.decodeCp1252(true, var2Lifetime9);
          }
          var2Lifetime10 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,6");
          if (null != var2Lifetime10) {
            BufferedCacheFile.field_m[6] = Archive.decodeCp1252(true, var2Lifetime10);
          }
          var2Lifetime11 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,7");
          if (var2Lifetime11 != null) {
            BufferedCacheFile.field_m[7] = Archive.decodeCp1252(true, var2Lifetime11);
          }
          var2Lifetime12 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,8");
          if (null != var2Lifetime12) {
            BufferedCacheFile.field_m[8] = Archive.decodeCp1252(true, var2Lifetime12);
          }
          var2Lifetime13 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,9");
          if (var2Lifetime13 != null) {
            BufferedCacheFile.field_m[9] = Archive.decodeCp1252(true, var2Lifetime13);
          }
          var2Lifetime14 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,10");
          if (null != var2Lifetime14) {
            BufferedCacheFile.field_m[10] = Archive.decodeCp1252(true, var2Lifetime14);
          }
          var2Lifetime15 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,11");
          if (null != var2Lifetime15) {
            BufferedCacheFile.field_m[11] = Archive.decodeCp1252(true, var2Lifetime15);
          }
          var2Lifetime16 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,12");
          if (var2Lifetime16 != null) {
            BufferedCacheFile.field_m[12] = Archive.decodeCp1252(true, var2Lifetime16);
          }
          var2Lifetime17 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,13");
          if (var2Lifetime17 != null) {
            BufferedCacheFile.field_m[13] = Archive.decodeCp1252(true, var2Lifetime17);
          }
          var2Lifetime18 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,14");
          if (null != var2Lifetime18) {
            BufferedCacheFile.field_m[14] = Archive.decodeCp1252(true, var2Lifetime18);
          }
          var2Lifetime19 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_names,15");
          if (null != var2Lifetime19) {
            BufferedCacheFile.field_m[15] = Archive.decodeCp1252(true, var2Lifetime19);
          }
          var2Lifetime20 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,0");
          if (var2Lifetime20 != null) {
            AppletSessionAndPoolState.field_a[0] = Archive.decodeCp1252(true, var2Lifetime20);
          }
          var2Lifetime21 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,1");
          if (var2Lifetime21 != null) {
            AppletSessionAndPoolState.field_a[1] = Archive.decodeCp1252(true, var2Lifetime21);
          }
          var2Lifetime22 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,2");
          if (var2Lifetime22 != null) {
            AppletSessionAndPoolState.field_a[2] = Archive.decodeCp1252(true, var2Lifetime22);
          }
          var2Lifetime23 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,3");
          if (null != var2Lifetime23) {
            AppletSessionAndPoolState.field_a[3] = Archive.decodeCp1252(true, var2Lifetime23);
          }
          var2Lifetime24 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,4");
          if (null != var2Lifetime24) {
            AppletSessionAndPoolState.field_a[4] = Archive.decodeCp1252(true, var2Lifetime24);
          }
          var2Lifetime25 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,5");
          if (var2Lifetime25 != null) {
            AppletSessionAndPoolState.field_a[5] = Archive.decodeCp1252(true, var2Lifetime25);
          }
          var2Lifetime26 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,6");
          if (null != var2Lifetime26) {
            AppletSessionAndPoolState.field_a[6] = Archive.decodeCp1252(true, var2Lifetime26);
          }
          var2Lifetime27 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,7");
          if (var2Lifetime27 != null) {
            AppletSessionAndPoolState.field_a[7] = Archive.decodeCp1252(true, var2Lifetime27);
          }
          var2Lifetime28 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,8");
          if (null != var2Lifetime28) {
            AppletSessionAndPoolState.field_a[8] = Archive.decodeCp1252(true, var2Lifetime28);
          }
          var2Lifetime29 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,9");
          if (var2Lifetime29 != null) {
            AppletSessionAndPoolState.field_a[9] = Archive.decodeCp1252(true, var2Lifetime29);
          }
          var2Lifetime30 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,10");
          if (var2Lifetime30 != null) {
            AppletSessionAndPoolState.field_a[10] = Archive.decodeCp1252(true, var2Lifetime30);
          }
          var2Lifetime31 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,11");
          if (var2Lifetime31 != null) {
            AppletSessionAndPoolState.field_a[11] = Archive.decodeCp1252(true, var2Lifetime31);
          }
          var2Lifetime32 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,12");
          if (null != var2Lifetime32) {
            AppletSessionAndPoolState.field_a[12] = Archive.decodeCp1252(true, var2Lifetime32);
          }
          var2Lifetime33 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,13");
          if (null != var2Lifetime33) {
            AppletSessionAndPoolState.field_a[13] = Archive.decodeCp1252(true, var2Lifetime33);
          }
          var2Lifetime34 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,14");
          if (null != var2Lifetime34) {
            AppletSessionAndPoolState.field_a[14] = Archive.decodeCp1252(true, var2Lifetime34);
          }
          var2Lifetime35 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "achievement_criteria,15");
          if (null != var2Lifetime35) {
            AppletSessionAndPoolState.field_a[15] = Archive.decodeCp1252(true, var2Lifetime35);
          }
          var2Lifetime36 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "levstartmsg");
          if (null != var2Lifetime36) {
            LevelIntroAndArchiveRecord.field_j = Archive.decodeCp1252(true, var2Lifetime36);
          }
          var2Lifetime37 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,0");
          if (null != var2Lifetime37) {
            ProgressMessageDialog.field_gb[0] = Archive.decodeCp1252(true, var2Lifetime37);
          }
          var2Lifetime38 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,1");
          if (null != var2Lifetime38) {
            ProgressMessageDialog.field_gb[1] = Archive.decodeCp1252(true, var2Lifetime38);
          }
          var2Lifetime39 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,2");
          if (null != var2Lifetime39) {
            ProgressMessageDialog.field_gb[2] = Archive.decodeCp1252(true, var2Lifetime39);
          }
          var2Lifetime40 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,3");
          if (null != var2Lifetime40) {
            ProgressMessageDialog.field_gb[3] = Archive.decodeCp1252(true, var2Lifetime40);
          }
          var2Lifetime41 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,4");
          if (null != var2Lifetime41) {
            ProgressMessageDialog.field_gb[4] = Archive.decodeCp1252(true, var2Lifetime41);
          }
          var2Lifetime42 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,5");
          if (var2Lifetime42 != null) {
            ProgressMessageDialog.field_gb[5] = Archive.decodeCp1252(true, var2Lifetime42);
          }
          var2Lifetime43 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,6");
          if (null != var2Lifetime43) {
            ProgressMessageDialog.field_gb[6] = Archive.decodeCp1252(true, var2Lifetime43);
          }
          var2Lifetime44 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "planetnames,7");
          if (null != var2Lifetime44) {
            ProgressMessageDialog.field_gb[7] = Archive.decodeCp1252(true, var2Lifetime44);
          }
          var2Lifetime45 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapon,0");
          if (var2Lifetime45 != null) {
            MidiPcmStream.field_y[0] = Archive.decodeCp1252(true, var2Lifetime45);
          }
          var2Lifetime46 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapon,1");
          if (var2Lifetime46 != null) {
            MidiPcmStream.field_y[1] = Archive.decodeCp1252(true, var2Lifetime46);
          }
          var2Lifetime47 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapon,2");
          if (var2Lifetime47 != null) {
            MidiPcmStream.field_y[2] = Archive.decodeCp1252(true, var2Lifetime47);
          }
          var2Lifetime48 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapon,3");
          if (null != var2Lifetime48) {
            MidiPcmStream.field_y[3] = Archive.decodeCp1252(true, var2Lifetime48);
          }
          var2Lifetime49 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapon,4");
          if (null != var2Lifetime49) {
            MidiPcmStream.field_y[4] = Archive.decodeCp1252(true, var2Lifetime49);
          }
          var2Lifetime50 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapon,5");
          if (null != var2Lifetime50) {
            MidiPcmStream.field_y[5] = Archive.decodeCp1252(true, var2Lifetime50);
          }
          var2Lifetime51 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapon,6");
          if (null != var2Lifetime51) {
            MidiPcmStream.field_y[6] = Archive.decodeCp1252(true, var2Lifetime51);
          }
          var2Lifetime52 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapondesc,0");
          if (null != var2Lifetime52) {
            AccountRegistrationPanel.field_N[0] = Archive.decodeCp1252(true, var2Lifetime52);
          }
          var2Lifetime53 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapondesc,1");
          if (null != var2Lifetime53) {
            AccountRegistrationPanel.field_N[1] = Archive.decodeCp1252(true, var2Lifetime53);
          }
          var2Lifetime54 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapondesc,2");
          if (var2Lifetime54 != null) {
            AccountRegistrationPanel.field_N[2] = Archive.decodeCp1252(true, var2Lifetime54);
          }
          var2Lifetime55 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapondesc,3");
          if (var2Lifetime55 != null) {
            AccountRegistrationPanel.field_N[3] = Archive.decodeCp1252(true, var2Lifetime55);
          }
          var2Lifetime56 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapondesc,4");
          if (null != var2Lifetime56) {
            AccountRegistrationPanel.field_N[4] = Archive.decodeCp1252(true, var2Lifetime56);
          }
          var2Lifetime57 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapondesc,5");
          if (null != var2Lifetime57) {
            AccountRegistrationPanel.field_N[5] = Archive.decodeCp1252(true, var2Lifetime57);
          }
          var2Lifetime58 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextweapondesc,6");
          if (param1 != 0) {
            field_a = -70;
          }
          if (var2Lifetime58 != null) {
            AccountRegistrationPanel.field_N[6] = Archive.decodeCp1252(true, var2Lifetime58);
          }
          var2Lifetime59 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,0");
          if (var2Lifetime59 != null) {
            RegistrationTextAndFrameState.field_h[0] = Archive.decodeCp1252(true, var2Lifetime59);
          }
          var2Lifetime60 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,1");
          if (var2Lifetime60 != null) {
            RegistrationTextAndFrameState.field_h[1] = Archive.decodeCp1252(true, var2Lifetime60);
          }
          var2Lifetime61 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,2");
          if (var2Lifetime61 != null) {
            RegistrationTextAndFrameState.field_h[2] = Archive.decodeCp1252(true, var2Lifetime61);
          }
          var2Lifetime62 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,3");
          if (null != var2Lifetime62) {
            RegistrationTextAndFrameState.field_h[3] = Archive.decodeCp1252(true, var2Lifetime62);
          }
          var2Lifetime63 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,4");
          if (var2Lifetime63 != null) {
            RegistrationTextAndFrameState.field_h[4] = Archive.decodeCp1252(true, var2Lifetime63);
          }
          var2Lifetime64 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,5");
          if (null != var2Lifetime64) {
            RegistrationTextAndFrameState.field_h[5] = Archive.decodeCp1252(true, var2Lifetime64);
          }
          var2Lifetime65 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,6");
          if (var2Lifetime65 != null) {
            RegistrationTextAndFrameState.field_h[6] = Archive.decodeCp1252(true, var2Lifetime65);
          }
          var2Lifetime66 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "titles,7");
          if (var2Lifetime66 != null) {
            RegistrationTextAndFrameState.field_h[7] = Archive.decodeCp1252(true, var2Lifetime66);
          }
          var2Lifetime67 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "howtoplay");
          if (null != var2Lifetime67) {
            FiringInstructions.field_a = Archive.decodeCp1252(true, var2Lifetime67);
          }
          var2Lifetime68 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "levcomp");
          if (null != var2Lifetime68) {
            DebouncedFieldValidator.field_b = Archive.decodeCp1252(true, var2Lifetime68);
          }
          var2Lifetime69 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "nextwep");
          if (null != var2Lifetime69) {
            WeaponAndMusicMenuLabels.field_b = Archive.decodeCp1252(true, var2Lifetime69);
          }
          var2Lifetime70 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "freegamecomp");
          if (var2Lifetime70 != null) {
            SaveResultsPromptAndUiResources.field_d = Archive.decodeCp1252(true, var2Lifetime70);
          }
          var2Lifetime71 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "levcomplcaps");
          if (null != var2Lifetime71) {
            LevelResultsAndNameSuggestionResources.field_e = Archive.decodeCp1252(true, var2Lifetime71);
          }
          var2Lifetime72 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "congrats");
          if (null != var2Lifetime72) {
            HighscoreMenuResources.field_a = Archive.decodeCp1252(true, var2Lifetime72);
          }
          var2Lifetime73 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "finalscoresubst");
          if (var2Lifetime73 != null) {
            InheritableWidgetStyle.field_I = Archive.decodeCp1252(true, var2Lifetime73);
          }
          var2Lifetime74 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "finalscore_twolines");
          if (var2Lifetime74 != null) {
            FinalScoreAndPlayfieldState.field_j = Archive.decodeCp1252(true, var2Lifetime74);
          }
          var2Lifetime75 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "victorybonus_twolines");
          if (null != var2Lifetime75) {
            AchievementQueueAndMenuFrameResources.field_d = Archive.decodeCp1252(true, var2Lifetime75);
          }
          var2Lifetime76 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "combobonus_twolines");
          if (var2Lifetime76 != null) {
            ValidatedTextField.field_X = Archive.decodeCp1252(true, var2Lifetime76);
          }
          var2Lifetime77 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "currentscore_twolines");
          if (var2Lifetime77 != null) {
            EmailFormatValidator.field_m = Archive.decodeCp1252(true, var2Lifetime77);
          }
          var2Lifetime78 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "earthsaved");
          if (var2Lifetime78 != null) {
            ReconnectAndVictoryState.field_e = Archive.decodeCp1252(true, var2Lifetime78);
          }
          var2Lifetime79 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "livescolon");
          if (null != var2Lifetime79) {
            PlayfieldHudAndArchiveSupport.field_a = Archive.decodeCp1252(true, var2Lifetime79);
          }
          var2Lifetime80 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "combosub");
          if (null != var2Lifetime80) {
            ComboAndScoreRowState.field_m = Archive.decodeCp1252(true, var2Lifetime80);
          }
          var2Lifetime81 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "scoresub");
          if (var2Lifetime81 != null) {
            ArchiveIndex.field_p = Archive.decodeCp1252(true, var2Lifetime81);
          }
          var2Lifetime82 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "combopowsub");
          if (null != var2Lifetime82) {
            ValidationStatusWidget.field_T = Archive.decodeCp1252(true, var2Lifetime82);
          }
          var2Lifetime83 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "megapowsub");
          if (var2Lifetime83 != null) {
            FullscreenAndAccountMenuResources.field_i = Archive.decodeCp1252(true, var2Lifetime83);
          }
          var2Lifetime84 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "combopower");
          if (null != var2Lifetime84) {
            ValidationStatusIcon.field_M = Archive.decodeCp1252(true, var2Lifetime84);
          }
          var2Lifetime85 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "megapower");
          if (var2Lifetime85 != null) {
            IterableNodeHashTable.field_a = Archive.decodeCp1252(true, var2Lifetime85);
          }
          var2Lifetime86 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "destroyedpc");
          if (var2Lifetime86 != null) {
            DelegatingCanvas.field_a = Archive.decodeCp1252(true, var2Lifetime86);
          }
          var2Lifetime87 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "incoming");
          if (var2Lifetime87 != null) {
            NameSuggestionAndLockedAchievementResources.field_b = Archive.decodeCp1252(true, var2Lifetime87);
          }
          var2Lifetime88 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "hs_destroyed");
          if (null != var2Lifetime88) {
            ArchiveSourceManager.field_a = Archive.decodeCp1252(true, var2Lifetime88);
          }
          var2Lifetime89 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "instructiontext");
          if (null != var2Lifetime89) {
            StripedProgressWidget.field_E = Archive.decodeCp1252(true, var2Lifetime89);
          }
          var2Lifetime90 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "firingmouse");
          if (null != var2Lifetime90) {
            PlayfieldAndMenuResources.field_c = Archive.decodeCp1252(true, var2Lifetime90);
          }
          var2Lifetime91 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "menuescape");
          if (null != var2Lifetime91) {
            FrameHistoryAndPlayfieldResources.field_c = Archive.decodeCp1252(true, var2Lifetime91);
          }
          var2Lifetime92 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "aiming");
          if (var2Lifetime92 != null) {
            IterableNodeHashTable.field_i = Archive.decodeCp1252(true, var2Lifetime92);
          }
          var2Lifetime93 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "instructions_pages,0");
          if (var2Lifetime93 != null) {
            AccountRegistrationPanel.field_Q[0] = Archive.decodeCp1252(true, var2Lifetime93);
          }
          var2Lifetime94 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "instructions_pages,1");
          if (null != var2Lifetime94) {
            AccountRegistrationPanel.field_Q[1] = Archive.decodeCp1252(true, var2Lifetime94);
          }
          var2Lifetime95 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "instructions_pages,2");
          if (var2Lifetime95 != null) {
            AccountRegistrationPanel.field_Q[2] = Archive.decodeCp1252(true, var2Lifetime95);
          }
          var2Lifetime96 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "continu");
          if (var2Lifetime96 != null) {
            AccountAndGameInputState.field_g = Archive.decodeCp1252(true, var2Lifetime96);
          }
          var2Lifetime97 = Bzip2State.readLocalizedGameTextBytes((byte) -2, "benefits");
          if (var2Lifetime97 != null) {
            NameSuggestionsPanel.field_E = Archive.decodeCp1252(true, var2Lifetime97);
          }
          TextArchiveAndMouseSupport.field_a = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_355_0 = var2_ref;
          stackIn_355_1 = new StringBuilder().append("ue.A(");
          if (param0 == null) {
            stackIn_356_2 = "null";
          } else {
            stackIn_356_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_355_0), ((StringBuilder) (Object) stackIn_355_1).append(stackIn_356_2).append(',').append(param1).append(')').toString());
        }
        if (GameApplet.field_l) {
          SolKnight.field_L = (var3 == 0);
        }
    }

    final static int encodeCp1252(int param0, CharSequence param1, int param2, int param3, byte[] param4, int param5) {
        int stackIn_3_0 = 0;
        int stackIn_187_0 = 0;
        RuntimeException stackIn_191_0 = null;
        StringBuilder stackIn_191_1 = null;
        String stackIn_192_2 = null;
        StringBuilder stackIn_195_1 = null;
        String stackIn_196_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = SolKnight.field_L ? 1 : 0;
        try {
          var6_int = param2 - param5;
          var7 = 0;
          if (param3 != 352) {
            stackIn_3_0 = -101;
            return stackIn_3_0;
          }
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var7 >= var6_int))) {
            var8 = param1.charAt(param5 + var7);
            stackIn_187_0 = 0;
            if (var9 == 0) {
              regionExit1: {
                if (stackIn_187_0 < var8 &&
                  128 > var8 ||
                  var8 >= 160 &&
                  var8 <= 255) {
                  param4[param0 + var7] = (byte)var8;
                } else {
                  switch (var8) {
                    case 8218:
                      param4[var7 + param0] = (byte) -126;
                      break regionExit1;
                    case 402:
                      param4[param0 + var7] = (byte) -125;
                      break regionExit1;
                    case 8222:
                      param4[var7 + param0] = (byte) -124;
                      break regionExit1;
                    case 8230:
                      param4[var7 + param0] = (byte) -123;
                      break regionExit1;
                    case 8225:
                      param4[var7 + param0] = (byte) -121;
                      break regionExit1;
                    case 710:
                      param4[param0 + var7] = (byte) -120;
                      break regionExit1;
                    default:
                      switch (var8) {
                        case 8249:
                          param4[param0 + var7] = (byte) -117;
                          break regionExit1;
                        case 381:
                          param4[param0 + var7] = (byte) -114;
                          break regionExit1;
                        case 8212:
                          param4[param0 + var7] = (byte) -105;
                          break regionExit1;
                        case 8482:
                          param4[param0 + var7] = (byte) -103;
                          break regionExit1;
                        case 8250:
                          param4[param0 + var7] = (byte) -101;
                          break regionExit1;
                        case 339:
                          param4[var7 + param0] = (byte) -100;
                          break regionExit1;
                        case 382:
                          param4[param0 + var7] = (byte) -98;
                          break regionExit1;
                        default:
                          param4[param0 + var7] = (byte) 63;
                          break regionExit1;
                        case 376:
                          param4[param0 + var7] = (byte) -97;
                          break regionExit1;
                        case 353:
                          param4[var7 + param0] = (byte) -102;
                          break regionExit1;
                        case 732:
                          param4[param0 + var7] = (byte) -104;
                          break regionExit1;
                        case 8211:
                          param4[var7 + param0] = (byte) -106;
                          break regionExit1;
                        case 8226:
                          param4[param0 + var7] = (byte) -107;
                          break regionExit1;
                        case 8221:
                          param4[var7 + param0] = (byte) -108;
                          break regionExit1;
                        case 8220:
                          param4[var7 + param0] = (byte) -109;
                          break regionExit1;
                        case 8217:
                          param4[var7 + param0] = (byte) -110;
                          break regionExit1;
                        case 8216:
                          param4[var7 + param0] = (byte) -111;
                          break regionExit1;
                        case 338:
                          param4[var7 + param0] = (byte) -116;
                          break regionExit1;
                      }
                    case 352:
                      param4[param0 + var7] = (byte) -118;
                      break regionExit1;
                    case 8240:
                      param4[var7 + param0] = (byte) -119;
                      break regionExit1;
                    case 8224:
                      param4[param0 + var7] = (byte) -122;
                      break regionExit1;
                    case 8364:
                      param4[param0 + var7] = (byte) -128;
                      break;
                  }
                }
              }
              var7++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_187_0 = var6_int;
          }
          return stackIn_187_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_191_0 = var6;
          stackIn_191_1 = new StringBuilder().append("ue.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_192_2 = "null";
          } else {
            stackIn_192_2 = "{...}";
          }
          stackIn_195_1 = ((StringBuilder) (Object) stackIn_191_1).append(stackIn_192_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_196_2 = "null";
          } else {
            stackIn_196_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_191_0), ((StringBuilder) (Object) stackIn_195_1).append(stackIn_196_2).append(',').append(param5).append(')').toString());
        }
    }

    static {
    }
}
