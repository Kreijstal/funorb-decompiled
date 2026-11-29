/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntroAndAchievementSupport {
    static String field_c;
    static int[] field_b;
    static PuzzlePiece[] field_a;

    final static boolean rankingEntryPrecedes(boolean param0, int param1, int param2, byte param3) {
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (param0) {
          if (WhirlpoolHasher.field_e[param2] < WhirlpoolHasher.field_e[param1]) {
            return true;
          }
          if (WhirlpoolHasher.field_e[param1] < WhirlpoolHasher.field_e[param2]) {
            return false;
          }
          if (AccountServiceResult.field_c[param1] > AccountServiceResult.field_c[param2]) {
            return true;
          }
          if (AccountServiceResult.field_c[param1] < AccountServiceResult.field_c[param2]) {
            return false;
          }
          var4 = SocialContactEntry.field_fb[param2] + EmailQueryAndPieceConnectionSupport.field_a[param2] + DebouncedFieldValidator.field_c[param2];
          var6 = -70 / ((param3 - 51) / 41);
          var5 = EmailQueryAndPieceConnectionSupport.field_a[param1] - (-DebouncedFieldValidator.field_c[param1] - SocialContactEntry.field_fb[param1]);
          if (var4 < var5) {
            return true;
          }
          if (var5 < var4) {
            return false;
          }
          return !(param2 >= param1);
        }
        if (AccountServiceResult.field_c[param1] > AccountServiceResult.field_c[param2]) {
          return true;
        }
        if (AccountServiceResult.field_c[param1] < AccountServiceResult.field_c[param2]) {
          return false;
        }
        if (WhirlpoolHasher.field_e[param1] > WhirlpoolHasher.field_e[param2]) {
          return true;
        }
        if (WhirlpoolHasher.field_e[param2] > WhirlpoolHasher.field_e[param1]) {
          return false;
        }
        var4Lifetime1 = SocialContactEntry.field_fb[param2] + EmailQueryAndPieceConnectionSupport.field_a[param2] + DebouncedFieldValidator.field_c[param2];
        var6Lifetime1 = -70 / ((param3 - 51) / 41);
        var5Lifetime1 = EmailQueryAndPieceConnectionSupport.field_a[param1] - (-DebouncedFieldValidator.field_c[param1] - SocialContactEntry.field_fb[param1]);
        if (var4Lifetime1 < var5Lifetime1) {
          return true;
        }
        if (var5Lifetime1 < var4Lifetime1) {
          return false;
        }
        if (param2 >= param1) {
          return false;
        }
        return true;
    }

    final static void appendEncryptedAccountBuffer(java.math.BigInteger param0, java.math.BigInteger param1, byte param2, PacketBuffer param3, PacketBuffer param4) {
        try {
          int var5_int = 123 / ((param2 - 0) / 41);
          TextLineMetrics.writeEncryptedAccountPayload(param3, param1, -101, 0, param4.position, param0, param4.payload);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "e.E(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void unlockAchievement(int param0, byte param1, int param2) {
        int var3 = 1 << param2;
        if ((FullscreenNoticeType.field_c & var3) != 0) {
          return;
        }
        int var4 = param2;
        int var5 = (1 << var4 & IndexedSpriteState.field_g) != 0 ? 1 : 0;
        if (var5 == 0) {
          IndexedSpriteState.field_g = IndexedSpriteState.field_g | 1 << var4;
          CacheValueEntry.field_m = CacheValueEntry.field_m - (1 << var4);
          DebouncedFieldValidator.field_f.field_P = DebouncedFieldValidator.field_f.field_P + 1;
          FrameTimer.field_b = FrameTimer.field_b | var3;
          FullscreenNoticeType.field_c = FullscreenNoticeType.field_c | var3;
          if (param1 == 40) {
            var4 = AchievementQueueAndSpriteState.field_e.isEmpty(11253) ? 1 : 0;
            AchievementQueueAndSpriteState.field_e.addFirst(param1 - 8252, new AchievementNotificationEntry(param2));
            if (var4 == 0) {
              CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
              return;
            }
            AchievementNoticeAndErrorSupport.initializeAchievementNotification(8192);
            CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
            return;
          }
          field_a = (PuzzlePiece[]) null;
          var4 = AchievementQueueAndSpriteState.field_e.isEmpty(11253) ? 1 : 0;
          AchievementQueueAndSpriteState.field_e.addFirst(param1 - 8252, new AchievementNotificationEntry(param2));
          if (var4 == 0) {
            CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
            return;
          }
          AchievementNoticeAndErrorSupport.initializeAchievementNotification(8192);
          CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
          return;
        }
        DebouncedFieldValidator.field_f.field_P = DebouncedFieldValidator.field_f.field_P + 1;
        FrameTimer.field_b = FrameTimer.field_b | var3;
        FullscreenNoticeType.field_c = FullscreenNoticeType.field_c | var3;
        if (param1 != 40) {
          field_a = (PuzzlePiece[]) null;
          var4 = AchievementQueueAndSpriteState.field_e.isEmpty(11253) ? 1 : 0;
          AchievementQueueAndSpriteState.field_e.addFirst(param1 - 8252, new AchievementNotificationEntry(param2));
          if (var4 == 0) {
            CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
            return;
          }
          AchievementNoticeAndErrorSupport.initializeAchievementNotification(8192);
          CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
          return;
        }
        var4 = AchievementQueueAndSpriteState.field_e.isEmpty(11253) ? 1 : 0;
        AchievementQueueAndSpriteState.field_e.addFirst(param1 - 8252, new AchievementNotificationEntry(param2));
        if (var4 == 0) {
          CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
          return;
        }
        AchievementNoticeAndErrorSupport.initializeAchievementNotification(8192);
        CheckboxWidget.field_C.addFirst(-8212, new PendingGameProgressWrite(param2, param0, IndexedSpriteState.field_g, CacheValueEntry.field_m, AccountNameEncodingAndStartupState.field_e, EmailQueryAndPieceConnectionSupport.field_e));
    }

    final static void drawAnimatedTitleScene(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        PuzzlePiece var7_ref_ki = null;
        int var8 = 0;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          NoticeAndStartupArtwork.field_c.drawOpaque(0, 0);
          var1_int = -290 + PlayerStatsRequest.field_h;
          if (var1_int < 0) {
            var1_int = 0;
          }
          var1_int = var1_int * 16;
          var2 = -PlayerStatsRequest.field_h + 50;
          if (var2 < -50) {
            var2 = -50;
          } else {
            if (var2 > 0) {
              var2 = 0;
            }
          }
          var3 = -(-(PlayerStatsRequest.field_h * 16) + 1700);
          if (var3 > 0) {
            var3 = 0;
          }
          var4 = -(VineParticle.field_g.field_n >> 1) + (240 + var1_int);
          VineParticle.field_g.draw(var2 + (320 - (VineParticle.field_g.field_m >> 1)), var4);
          EmailFormatValidator.field_n.draw(500, var3 + (30 + var4));
          var5 = -330 + PlayerStatsRequest.field_h;
          if (0 > var5) {
            var5 = 0;
          }
          var5 = var5 * 14;
          var6 = 240 - (VineParticle.field_g.field_n >> 1) + var5;
          if (param0 != 117) {
            return;
          }
          UiWidget.field_f[BeveledTextWidget.field_q].draw(var2 + (-(UiWidget.field_f[BeveledTextWidget.field_q].field_m >> 1) + 320), var6 - (UiWidget.field_f[BeveledTextWidget.field_q].field_n - 40));
          var7_ref_ki = (PuzzlePiece) (LoginDialogAndPreviewState.field_b.beginBackward((byte) -117));
          while (var7_ref_ki != null) {
            var7_ref_ki.field_q = var7_ref_ki.field_q + (float)var1_int;
            var7_ref_ki.field_B = var7_ref_ki.field_B + (float)var2;
            var7_ref_ki.drawPiece((byte) -65);
            var7_ref_ki = (PuzzlePiece) (LoginDialogAndPreviewState.field_b.nextBackward((byte) 63));
          }
          for (var7 = 0; WidgetStyleProperties.field_E > var7; var7++) {
            if (WidgetStyleProperties.field_U[var7] >= 0) {
              RankingAndMusicSupport.field_b[WidgetStyleProperties.field_U[var7]].draw((int)((float)(-(RankingAndMusicSupport.field_b[0].field_m >> 1)) + EmailQueryAndPieceConnectionSupport.field_f[var7][0]) + var2, (int)((float)(-(RankingAndMusicSupport.field_b[0].field_n >> 1)) + EmailQueryAndPieceConnectionSupport.field_f[var7][1] + (float)var1_int));
            }
          }
          AccountIdCredentials.drawBackgroundTileReveal(PlayerStatsRequest.field_h - 374, (byte) 84);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "e.F(" + param0 + ')');
        }
    }

    final static void configureNoticeChoiceFrameStyles(NineSliceFrame param0, int param1, int param2, int param3, int param4, NineSliceFrame param5) {
        try {
          BeveledTextWidget.field_u = param5;
          RasterStateSupport.field_b = param3;
          BoundedRandomAccessFile.field_h = param2;
          SoundCache.field_a = param1;
          HighscoreTableRequest.field_j = param0;
          if (param4 != -1) {
            field_b = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "e.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 != 31) {
          return;
        }
        field_a = null;
        field_c = null;
    }

    static {
        field_a = new PuzzlePiece[1000];
        field_b = new int[4];
    }
}
