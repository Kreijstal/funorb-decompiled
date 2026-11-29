/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class CacheEntry extends DualLinkNode {
    static long[][] field_n;
    int field_o;
    static long[] field_q;
    static byte[][] field_p;
    static AccountNameValidationResult field_l;
    static String field_m;

    public static void clearCacheEntryStaticReferences(boolean param0) {
        field_l = null;
        field_n = (long[][]) null;
        if (param0) {
          return;
        }
        try {
          field_q = null;
          field_m = null;
          field_p = (byte[][]) null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "dl.D(" + param0 + ')');
        }
    }

    abstract Object getValue(byte param0);

    CacheEntry(int param0) {
        try {
          this.field_o = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "dl.<init>(" + param0 + ')');
        }
    }

    final static void loadLocalizedGameText(ResourceArchive param0, byte param1) {
        RuntimeException stackIn_249_0 = null;
        StringBuilder stackIn_249_1 = null;
        String stackIn_250_2 = null;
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
        try {
          AccountServiceResult.field_h = param0;
          var2 = GzipDecompressor.readLocalizedResource(10, "defaultlang");
          if (var2 != null) {
            ClientConnectionState.field_d = GameSubmissionSupport.decodeCp1252Bytes(104, var2);
          }
          var2Lifetime1 = GzipDecompressor.readLocalizedResource(10, "achievement_names,0");
          if (var2Lifetime1 != null) {
            IntrusiveDeque.field_a[0] = GameSubmissionSupport.decodeCp1252Bytes(120, var2Lifetime1);
          }
          var2Lifetime2 = GzipDecompressor.readLocalizedResource(10, "achievement_names,1");
          if (null != var2Lifetime2) {
            IntrusiveDeque.field_a[1] = GameSubmissionSupport.decodeCp1252Bytes(84, var2Lifetime2);
          }
          var2Lifetime3 = GzipDecompressor.readLocalizedResource(10, "achievement_names,2");
          if (null != var2Lifetime3) {
            IntrusiveDeque.field_a[2] = GameSubmissionSupport.decodeCp1252Bytes(97, var2Lifetime3);
          }
          var2Lifetime4 = GzipDecompressor.readLocalizedResource(10, "achievement_names,3");
          if (var2Lifetime4 != null) {
            IntrusiveDeque.field_a[3] = GameSubmissionSupport.decodeCp1252Bytes(111, var2Lifetime4);
          }
          var2Lifetime5 = GzipDecompressor.readLocalizedResource(10, "achievement_names,4");
          if (null != var2Lifetime5) {
            IntrusiveDeque.field_a[4] = GameSubmissionSupport.decodeCp1252Bytes(112, var2Lifetime5);
          }
          var2Lifetime6 = GzipDecompressor.readLocalizedResource(10, "achievement_names,5");
          if (null != var2Lifetime6) {
            IntrusiveDeque.field_a[5] = GameSubmissionSupport.decodeCp1252Bytes(126, var2Lifetime6);
          }
          var2Lifetime7 = GzipDecompressor.readLocalizedResource(10, "achievement_names,6");
          if (null != var2Lifetime7) {
            IntrusiveDeque.field_a[6] = GameSubmissionSupport.decodeCp1252Bytes(108, var2Lifetime7);
          }
          var2Lifetime8 = GzipDecompressor.readLocalizedResource(10, "achievement_names,7");
          if (var2Lifetime8 != null) {
            IntrusiveDeque.field_a[7] = GameSubmissionSupport.decodeCp1252Bytes(114, var2Lifetime8);
          }
          var2Lifetime9 = GzipDecompressor.readLocalizedResource(10, "achievement_names,8");
          if (null != var2Lifetime9) {
            IntrusiveDeque.field_a[8] = GameSubmissionSupport.decodeCp1252Bytes(110, var2Lifetime9);
          }
          var2Lifetime10 = GzipDecompressor.readLocalizedResource(10, "achievement_names,9");
          if (var2Lifetime10 != null) {
            IntrusiveDeque.field_a[9] = GameSubmissionSupport.decodeCp1252Bytes(96, var2Lifetime10);
          }
          var2Lifetime11 = GzipDecompressor.readLocalizedResource(10, "achievement_names,10");
          if (null != var2Lifetime11) {
            IntrusiveDeque.field_a[10] = GameSubmissionSupport.decodeCp1252Bytes(95, var2Lifetime11);
          }
          var2Lifetime12 = GzipDecompressor.readLocalizedResource(10, "achievement_names,11");
          if (null != var2Lifetime12) {
            IntrusiveDeque.field_a[11] = GameSubmissionSupport.decodeCp1252Bytes(84, var2Lifetime12);
          }
          var2Lifetime13 = GzipDecompressor.readLocalizedResource(10, "achievement_names,12");
          if (var2Lifetime13 != null) {
            IntrusiveDeque.field_a[12] = GameSubmissionSupport.decodeCp1252Bytes(102, var2Lifetime13);
          }
          var2Lifetime14 = GzipDecompressor.readLocalizedResource(10, "achievement_names,13");
          if (var2Lifetime14 != null) {
            IntrusiveDeque.field_a[13] = GameSubmissionSupport.decodeCp1252Bytes(107, var2Lifetime14);
          }
          var2Lifetime15 = GzipDecompressor.readLocalizedResource(10, "achievement_names,14");
          if (null != var2Lifetime15) {
            IntrusiveDeque.field_a[14] = GameSubmissionSupport.decodeCp1252Bytes(92, var2Lifetime15);
          }
          var2Lifetime16 = GzipDecompressor.readLocalizedResource(10, "achievement_names,15");
          if (var2Lifetime16 != null) {
            IntrusiveDeque.field_a[15] = GameSubmissionSupport.decodeCp1252Bytes(117, var2Lifetime16);
          }
          var2Lifetime17 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,0");
          if (var2Lifetime17 != null) {
            SoundCache.achievementDescriptions[0] = GameSubmissionSupport.decodeCp1252Bytes(109, var2Lifetime17);
          }
          var2Lifetime18 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,1");
          if (var2Lifetime18 != null) {
            SoundCache.achievementDescriptions[1] = GameSubmissionSupport.decodeCp1252Bytes(85, var2Lifetime18);
          }
          var2Lifetime19 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,2");
          if (null != var2Lifetime19) {
            SoundCache.achievementDescriptions[2] = GameSubmissionSupport.decodeCp1252Bytes(106, var2Lifetime19);
          }
          var2Lifetime20 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,3");
          if (var2Lifetime20 != null) {
            SoundCache.achievementDescriptions[3] = GameSubmissionSupport.decodeCp1252Bytes(86, var2Lifetime20);
          }
          var2Lifetime21 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,4");
          if (null != var2Lifetime21) {
            SoundCache.achievementDescriptions[4] = GameSubmissionSupport.decodeCp1252Bytes(125, var2Lifetime21);
          }
          var2Lifetime22 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,5");
          if (null != var2Lifetime22) {
            SoundCache.achievementDescriptions[5] = GameSubmissionSupport.decodeCp1252Bytes(124, var2Lifetime22);
          }
          var2Lifetime23 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,6");
          if (null != var2Lifetime23) {
            SoundCache.achievementDescriptions[6] = GameSubmissionSupport.decodeCp1252Bytes(95, var2Lifetime23);
          }
          var2Lifetime24 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,7");
          if (var2Lifetime24 != null) {
            SoundCache.achievementDescriptions[7] = GameSubmissionSupport.decodeCp1252Bytes(102, var2Lifetime24);
          }
          var2Lifetime25 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,8");
          if (null != var2Lifetime25) {
            SoundCache.achievementDescriptions[8] = GameSubmissionSupport.decodeCp1252Bytes(112, var2Lifetime25);
          }
          var2Lifetime26 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,9");
          if (null != var2Lifetime26) {
            SoundCache.achievementDescriptions[9] = GameSubmissionSupport.decodeCp1252Bytes(124, var2Lifetime26);
          }
          var2Lifetime27 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,10");
          if (var2Lifetime27 != null) {
            SoundCache.achievementDescriptions[10] = GameSubmissionSupport.decodeCp1252Bytes(118, var2Lifetime27);
          }
          var2Lifetime28 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,11");
          if (null != var2Lifetime28) {
            SoundCache.achievementDescriptions[11] = GameSubmissionSupport.decodeCp1252Bytes(88, var2Lifetime28);
          }
          var2Lifetime29 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,12");
          if (var2Lifetime29 != null) {
            SoundCache.achievementDescriptions[12] = GameSubmissionSupport.decodeCp1252Bytes(92, var2Lifetime29);
          }
          var2Lifetime30 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,13");
          if (var2Lifetime30 != null) {
            SoundCache.achievementDescriptions[13] = GameSubmissionSupport.decodeCp1252Bytes(111, var2Lifetime30);
          }
          var2Lifetime31 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,14");
          if (null != var2Lifetime31) {
            SoundCache.achievementDescriptions[14] = GameSubmissionSupport.decodeCp1252Bytes(118, var2Lifetime31);
          }
          var2Lifetime32 = GzipDecompressor.readLocalizedResource(10, "achievement_criteria,15");
          if (null != var2Lifetime32) {
            SoundCache.achievementDescriptions[15] = GameSubmissionSupport.decodeCp1252Bytes(112, var2Lifetime32);
          }
          var2Lifetime33 = GzipDecompressor.readLocalizedResource(10, "submit_for_space");
          var3 = 66 % ((param1 - 46) / 51);
          if (var2Lifetime33 != null) {
            SocketArchiveNetworkClient.field_z = GameSubmissionSupport.decodeCp1252Bytes(106, var2Lifetime33);
          }
          var2Lifetime34 = GzipDecompressor.readLocalizedResource(10, "submit");
          if (null != var2Lifetime34) {
            ModalDialogHost.field_z = GameSubmissionSupport.decodeCp1252Bytes(94, var2Lifetime34);
          }
          var2Lifetime35 = GzipDecompressor.readLocalizedResource(10, "shuffle");
          if (var2Lifetime35 != null) {
            LeaderboardAndShuffleText.shuffleLabel = GameSubmissionSupport.decodeCp1252Bytes(125, var2Lifetime35);
          }
          var2Lifetime36 = GzipDecompressor.readLocalizedResource(10, "variety_bonus");
          if (var2Lifetime36 != null) {
            GameSessionSummary.varietyBonusLabel = GameSubmissionSupport.decodeCp1252Bytes(88, var2Lifetime36);
          }
          var2Lifetime37 = GzipDecompressor.readLocalizedResource(10, "time_bonus");
          if (null != var2Lifetime37) {
            StartupLogoCompositor.timeBonusLabel = GameSubmissionSupport.decodeCp1252Bytes(115, var2Lifetime37);
          }
          var2Lifetime38 = GzipDecompressor.readLocalizedResource(10, "total");
          if (var2Lifetime38 != null) {
            ValidationStatusIcon.field_D = GameSubmissionSupport.decodeCp1252Bytes(99, var2Lifetime38);
          }
          var2Lifetime39 = GzipDecompressor.readLocalizedResource(10, "confirm_zero_score");
          if (var2Lifetime39 != null) {
            PendingServiceAcknowledgement.skipRoundPrompt = GameSubmissionSupport.decodeCp1252Bytes(98, var2Lifetime39);
          }
          var2Lifetime40 = GzipDecompressor.readLocalizedResource(10, "ok");
          if (var2Lifetime40 != null) {
            ConnectionErrorAndDialogLayout.field_a = GameSubmissionSupport.decodeCp1252Bytes(124, var2Lifetime40);
          }
          var2Lifetime41 = GzipDecompressor.readLocalizedResource(10, "cancel");
          if (var2Lifetime41 != null) {
            MusicPatchEnvelope.field_h = GameSubmissionSupport.decodeCp1252Bytes(93, var2Lifetime41);
          }
          var2Lifetime42 = GzipDecompressor.readLocalizedResource(10, "cont");
          if (var2Lifetime42 != null) {
            AccountRequestState.field_c = GameSubmissionSupport.decodeCp1252Bytes(108, var2Lifetime42);
          }
          var2Lifetime43 = GzipDecompressor.readLocalizedResource(10, "resume_tutorial");
          if (var2Lifetime43 != null) {
            Bzip2State.field_m = GameSubmissionSupport.decodeCp1252Bytes(113, var2Lifetime43);
          }
          var2Lifetime44 = GzipDecompressor.readLocalizedResource(10, "end_tutorial");
          if (null != var2Lifetime44) {
            DebouncedFieldValidator.field_a = GameSubmissionSupport.decodeCp1252Bytes(104, var2Lifetime44);
          }
          var2Lifetime45 = GzipDecompressor.readLocalizedResource(10, "loadingHalloween");
          if (var2Lifetime45 != null) {
            ArchiveProvider.field_c = GameSubmissionSupport.decodeCp1252Bytes(125, var2Lifetime45);
          }
          var2Lifetime46 = GzipDecompressor.readLocalizedResource(10, "waitingHalloween");
          if (var2Lifetime46 != null) {
            EmailValidationError.field_e = GameSubmissionSupport.decodeCp1252Bytes(83, var2Lifetime46);
          }
          var2Lifetime47 = GzipDecompressor.readLocalizedResource(10, "halloweenAchievemnts,0");
          if (null != var2Lifetime47) {
            TileLayoutAndRequestSupport.bonusWords[0] = GameSubmissionSupport.decodeCp1252Bytes(123, var2Lifetime47);
          }
          var2Lifetime48 = GzipDecompressor.readLocalizedResource(10, "halloweenAchievemnts,1");
          if (null != var2Lifetime48) {
            TileLayoutAndRequestSupport.bonusWords[1] = GameSubmissionSupport.decodeCp1252Bytes(104, var2Lifetime48);
          }
          var2Lifetime49 = GzipDecompressor.readLocalizedResource(10, "halloweenAchievemnts,2");
          if (null != var2Lifetime49) {
            TileLayoutAndRequestSupport.bonusWords[2] = GameSubmissionSupport.decodeCp1252Bytes(99, var2Lifetime49);
          }
          var2Lifetime50 = GzipDecompressor.readLocalizedResource(10, "halloweenAchievemnts,3");
          if (var2Lifetime50 != null) {
            TileLayoutAndRequestSupport.bonusWords[3] = GameSubmissionSupport.decodeCp1252Bytes(124, var2Lifetime50);
          }
          var2Lifetime51 = GzipDecompressor.readLocalizedResource(10, "all");
          if (var2Lifetime51 != null) {
            TextLineMetrics.field_c = GameSubmissionSupport.decodeCp1252Bytes(117, var2Lifetime51);
          }
          var2Lifetime52 = GzipDecompressor.readLocalizedResource(10, "mine");
          if (var2Lifetime52 != null) {
            SpriteState.field_q = GameSubmissionSupport.decodeCp1252Bytes(98, var2Lifetime52);
          }
          var2Lifetime53 = GzipDecompressor.readLocalizedResource(10, "besteach");
          if (var2Lifetime53 != null) {
            OverlayTextAndClientControls.field_b = GameSubmissionSupport.decodeCp1252Bytes(83, var2Lifetime53);
          }
          var2Lifetime54 = GzipDecompressor.readLocalizedResource(10, "languagecolon");
          if (null != var2Lifetime54) {
            DisplayNameSelectionPanel.field_H = GameSubmissionSupport.decodeCp1252Bytes(111, var2Lifetime54);
          }
          var2Lifetime55 = GzipDecompressor.readLocalizedResource(10, "instructions_pages,0");
          if (var2Lifetime55 != null) {
            IntHashTable.field_b[0] = GameSubmissionSupport.decodeCp1252Bytes(118, var2Lifetime55);
          }
          var2Lifetime56 = GzipDecompressor.readLocalizedResource(10, "instructions_pages,1");
          if (null != var2Lifetime56) {
            IntHashTable.field_b[1] = GameSubmissionSupport.decodeCp1252Bytes(93, var2Lifetime56);
          }
          var2Lifetime57 = GzipDecompressor.readLocalizedResource(10, "instructions_pages,2");
          if (var2Lifetime57 != null) {
            IntHashTable.field_b[2] = GameSubmissionSupport.decodeCp1252Bytes(93, var2Lifetime57);
          }
          var2Lifetime58 = GzipDecompressor.readLocalizedResource(10, "instructions_pages,3");
          if (null != var2Lifetime58) {
            IntHashTable.field_b[3] = GameSubmissionSupport.decodeCp1252Bytes(117, var2Lifetime58);
          }
          var2Lifetime59 = GzipDecompressor.readLocalizedResource(10, "instructions_pages,4");
          if (var2Lifetime59 != null) {
            IntHashTable.field_b[4] = GameSubmissionSupport.decodeCp1252Bytes(98, var2Lifetime59);
          }
          var2Lifetime60 = GzipDecompressor.readLocalizedResource(10, "instructions_pages,5");
          if (var2Lifetime60 != null) {
            IntHashTable.field_b[5] = GameSubmissionSupport.decodeCp1252Bytes(112, var2Lifetime60);
          }
          var2Lifetime61 = GzipDecompressor.readLocalizedResource(10, "submission_rack_label");
          if (var2Lifetime61 != null) {
            MusicPatchPcmStream.field_p = GameSubmissionSupport.decodeCp1252Bytes(125, var2Lifetime61);
          }
          var2Lifetime62 = GzipDecompressor.readLocalizedResource(10, "tuttext1");
          if (null != var2Lifetime62) {
            FullscreenNoticeType.field_a = GameSubmissionSupport.decodeCp1252Bytes(126, var2Lifetime62);
          }
          var2Lifetime63 = GzipDecompressor.readLocalizedResource(10, "tuttext2");
          if (var2Lifetime63 != null) {
            FullscreenStatusDialog.field_W = GameSubmissionSupport.decodeCp1252Bytes(126, var2Lifetime63);
          }
          var2Lifetime64 = GzipDecompressor.readLocalizedResource(10, "tuttext3");
          if (var2Lifetime64 != null) {
            ProxySocketConnector.field_g = GameSubmissionSupport.decodeCp1252Bytes(94, var2Lifetime64);
          }
          var2Lifetime65 = GzipDecompressor.readLocalizedResource(10, "readysetgo_str,0");
          if (var2Lifetime65 != null) {
            CountdownAndDialogAssets.countdownLabels[0] = GameSubmissionSupport.decodeCp1252Bytes(124, var2Lifetime65);
          }
          var2Lifetime66 = GzipDecompressor.readLocalizedResource(10, "readysetgo_str,1");
          if (var2Lifetime66 != null) {
            CountdownAndDialogAssets.countdownLabels[1] = GameSubmissionSupport.decodeCp1252Bytes(109, var2Lifetime66);
          }
          var2Lifetime67 = GzipDecompressor.readLocalizedResource(10, "readysetgo_str,2");
          if (var2Lifetime67 != null) {
            CountdownAndDialogAssets.countdownLabels[2] = GameSubmissionSupport.decodeCp1252Bytes(83, var2Lifetime67);
          }
          AccountServiceResult.field_h = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_249_0 = var2_ref;
          stackIn_249_1 = new StringBuilder().append("dl.E(");
          if (param0 == null) {
            stackIn_250_2 = "null";
          } else {
            stackIn_250_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_249_0), ((StringBuilder) (Object) stackIn_249_1).append(stackIn_250_2).append(',').append(param1).append(')').toString());
        }
    }

    abstract boolean isSoftReference(int param0);

    static {
        int var14 = 0;
        int var0;
        int var1;
        long var2;
        long var4;
        long var6;
        long var8;
        long var10;
        long var12;
        long stackIn_6_0 = 0L;
        field_n = new long[8][256];
        field_q = new long[11];
        var0 = 0;
        scanLoop1: while (var0 < 256) {
          var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
          if ((1 & var0) != 0) {
            stackIn_6_0 = (long)(var1 & 255);
          } else {
            stackIn_6_0 = (long)(var1 >>> 8);
          }
          var2 = stackIn_6_0;
          var4 = var2 << 1;
          if (256L <= var4) {
            var4 = var4 ^ 285L;
          }
          var6 = var4 << 1;
          if (256L <= var6) {
            var6 = var6 ^ 285L;
          }
          var8 = var2 ^ var6;
          var10 = var6 << 1;
          if (var10 >= 256L) {
            var10 = var10 ^ 285L;
          }
          var12 = var2 ^ var10;
          field_n[0][var0] = ClientConnectionState.bitwiseOr(ClientConnectionState.bitwiseOr(var4 << 8, ClientConnectionState.bitwiseOr(ClientConnectionState.bitwiseOr(var10 << 24, ClientConnectionState.bitwiseOr(ClientConnectionState.bitwiseOr(var6 << 40, ClientConnectionState.bitwiseOr(var2 << 48, var2 << 56)), var2 << 32)), var8 << 16)), var12);
          for (var14 = 1; var14 < 8; var14++) {
            field_n[var14][var0] = ClientConnectionState.bitwiseOr(field_n[-1 + var14][var0] << 56, field_n[-1 + var14][var0] >>> 8);
          }
          var0++;
        }
        field_q[0] = 0L;
        for (var0 = 1; 10 >= var0; var0++) {
          var1 = (-1 + var0) * 8;
          field_q[var0] = DequeWidgetContainer.bitwiseXor(MusicPatchPcmStream.bitwiseAnd(255L, field_n[7][7 + var1]), DequeWidgetContainer.bitwiseXor(MusicPatchPcmStream.bitwiseAnd(field_n[6][var1 + 6], 65280L), DequeWidgetContainer.bitwiseXor(MusicPatchPcmStream.bitwiseAnd(16711680L, field_n[5][5 + var1]), DequeWidgetContainer.bitwiseXor(DequeWidgetContainer.bitwiseXor(MusicPatchPcmStream.bitwiseAnd(1095216660480L, field_n[3][var1 + 3]), DequeWidgetContainer.bitwiseXor(DequeWidgetContainer.bitwiseXor(MusicPatchPcmStream.bitwiseAnd(field_n[1][1 + var1], 71776119061217280L), MusicPatchPcmStream.bitwiseAnd(-72057594037927936L, field_n[0][var1])), MusicPatchPcmStream.bitwiseAnd(field_n[2][var1 + 2], 280375465082880L))), MusicPatchPcmStream.bitwiseAnd(field_n[4][var1 + 4], 4278190080L)))));
        }
        field_p = new byte[50][];
        field_m = "Highscores";
    }
}
