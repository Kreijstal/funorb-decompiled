/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static DiskCacheWorker field_b;
    static byte field_a;
    static String field_c;

    final static void buildPopupMenu(int param0, byte param1, boolean param2) {
        int stackIn_31_0 = 0;
        int stackIn_34_0 = 0;
        String[] stackIn_41_0 = null;
        int stackIn_41_1 = 0;
        String stackIn_42_2 = null;
        String[] stackIn_46_0 = null;
        int stackIn_46_1 = 0;
        int stackIn_46_2 = 0;
        int stackIn_46_3 = 0;
        String stackIn_49_2 = null;
        boolean stackIn_90_0 = false;
        boolean stackIn_91_1 = false;
        int stackIn_115_0 = 0;
        int stackIn_116_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        String[] var11 = null;
        String var12 = null;
        String var13 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var10 = Main.field_T;
        try {
          PendingLeaderboardAcknowledgement.field_g = true;
          ValidatedTextField.field_R = param0;
          if (ValidatedTextField.field_R == 0) {
            var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, BufferedRandomAccessFile.field_l, AchievementQueueAndOverlayResources.field_a);
            var4 = 3 + var3_int;
            MenuThemeAndChatHistory.field_a = new String[var4];
            RankingAndAccountDialogSupport.field_d = new int[var4];
            for (var5 = 0; var4 > var5; var5++) {
              RankingAndAccountDialogSupport.field_d[var5] = -1;
            }
            WhirlpoolHasher.field_j = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              MenuThemeAndChatHistory.field_a[var5] = AchievementQueueAndOverlayResources.field_a[var5];
            }
            MenuThemeAndChatHistory.field_a[-3 + var4] = "";
            MenuThemeAndChatHistory.field_a[-2 + var4] = LabeledWidgetContainer.field_I;
            RankingAndAccountDialogSupport.field_d[var4 - 2] = 0;
            WhirlpoolHasher.field_j[0] = 4;
            MenuThemeAndChatHistory.field_a[-1 + var4] = PendingLeaderboardAcknowledgement.field_i;
            RankingAndAccountDialogSupport.field_d[var4 - 1] = 1;
            WhirlpoolHasher.field_j[1] = 5;
          } else if (1 == ValidatedTextField.field_R) {
            var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, BufferedRandomAccessFile.field_l, AchievementQueueAndOverlayResources.field_a);
            var4 = var3_int + 2;
            MenuThemeAndChatHistory.field_a = new String[var4];
            RankingAndAccountDialogSupport.field_d = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              RankingAndAccountDialogSupport.field_d[var5] = -1;
            }
            WhirlpoolHasher.field_j = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              MenuThemeAndChatHistory.field_a[var5] = AchievementQueueAndOverlayResources.field_a[var5];
            }
            MenuThemeAndChatHistory.field_a[var4 - 2] = "";
            MenuThemeAndChatHistory.field_a[var4 - 1] = PendingLeaderboardAcknowledgement.field_i;
            RankingAndAccountDialogSupport.field_d[-1 + var4] = 0;
            WhirlpoolHasher.field_j[0] = 5;
          } else if (2 != ValidatedTextField.field_R) {
            if (ValidatedTextField.field_R == 3) {
              if (AccountRequestText.field_a.privilegedTasksEnabled) {
                var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, UsernameLoginAndArchiveState.field_b, AchievementQueueAndOverlayResources.field_a);
              } else {
                var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, FullscreenAndAccountMessages.field_a, AchievementQueueAndOverlayResources.field_a);
              }
              var4 = var3_int + 2;
              MenuThemeAndChatHistory.field_a = new String[var4];
              RankingAndAccountDialogSupport.field_d = new int[var4];
              for (var5 = 0; var4 > var5; var5++) {
                RankingAndAccountDialogSupport.field_d[var5] = -1;
              }
              WhirlpoolHasher.field_j = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                MenuThemeAndChatHistory.field_a[var5] = AchievementQueueAndOverlayResources.field_a[var5];
              }
              MenuThemeAndChatHistory.field_a[var4 - 2] = "";
              MenuThemeAndChatHistory.field_a[var4 - 1] = PendingLeaderboardAcknowledgement.field_i;
              RankingAndAccountDialogSupport.field_d[var4 - 1] = 0;
              WhirlpoolHasher.field_j[0] = 5;
            } else if (ValidatedTextField.field_R == 4) {
              var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, LoginCredentialType.field_d, AchievementQueueAndOverlayResources.field_a);
              var4 = var3_int + 2;
              MenuThemeAndChatHistory.field_a = new String[var4];
              RankingAndAccountDialogSupport.field_d = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                RankingAndAccountDialogSupport.field_d[var5] = -1;
              }
              WhirlpoolHasher.field_j = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                MenuThemeAndChatHistory.field_a[var5] = AchievementQueueAndOverlayResources.field_a[var5];
              }
              MenuThemeAndChatHistory.field_a[-2 + var4] = "";
              MenuThemeAndChatHistory.field_a[-1 + var4] = PendingLeaderboardAcknowledgement.field_i;
              RankingAndAccountDialogSupport.field_d[var4 - 1] = 0;
              WhirlpoolHasher.field_j[0] = 5;
            } else {
              if (ValidatedTextField.field_R != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, AchievementQueueAndOverlayResources.field_b, AchievementQueueAndOverlayResources.field_a);
              var4 = var3_int + 3;
              RankingAndAccountDialogSupport.field_d = new int[var4];
              MenuThemeAndChatHistory.field_a = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                RankingAndAccountDialogSupport.field_d[var5] = -1;
              }
              WhirlpoolHasher.field_j = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                MenuThemeAndChatHistory.field_a[var5] = AchievementQueueAndOverlayResources.field_a[var5];
              }
              MenuThemeAndChatHistory.field_a[-3 + var4] = "";
              MenuThemeAndChatHistory.field_a[var4 - 2] = DisplayNameSelectionPanel.field_D;
              RankingAndAccountDialogSupport.field_d[-2 + var4] = 0;
              WhirlpoolHasher.field_j[0] = 3;
              MenuThemeAndChatHistory.field_a[var4 - 1] = PendingLeaderboardAcknowledgement.field_i;
              RankingAndAccountDialogSupport.field_d[var4 - 1] = 1;
              WhirlpoolHasher.field_j[1] = 5;
            }
          } else {
            var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, GameMenuScreen.substituteIndexedPlaceholders(AsyncUrlDownload.field_g, new String[]{"<br><%0><br>"}, (byte) -50), AchievementQueueAndOverlayResources.field_a);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(AchievementQueueAndOverlayResources.field_a[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            MenuAssetsAndLoginText.field_d = new String[var4];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndOverlayResources.field_a, 0, MenuAssetsAndLoginText.field_d, 0, var4);
            SoundCache.field_c = new String[-1 + (var3_int - var4)];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndOverlayResources.field_a, 1 + var4, SoundCache.field_c, 0, -1 + (var3_int - var4));
            var3_int = AccountResponseAndChatArchive.wrapTextIntoLines(false, AchievementProgressRequest.field_o, LoginAndMenuTextResources.field_a, GameMenuScreen.substituteIndexedPlaceholders(FullscreenAndLoginResources.field_b, new String[]{"<br><%0><br>"}, (byte) -50), AchievementQueueAndOverlayResources.field_a);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(AchievementQueueAndOverlayResources.field_a[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            StrongCacheEntry.field_p = new String[var4];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndOverlayResources.field_a, 0, StrongCacheEntry.field_p, 0, var4);
            ValidationStatusIcon.field_G = new String[var3_int + (-var4 - 1)];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndOverlayResources.field_a, var4 + 1, ValidationStatusIcon.field_G, 0, -var4 + (var3_int - 1));
            if (MenuAssetsAndLoginText.field_d.length >= StrongCacheEntry.field_p.length) {
              stackIn_31_0 = MenuAssetsAndLoginText.field_d.length;
            } else {
              stackIn_31_0 = StrongCacheEntry.field_p.length;
            }
            var5 = stackIn_31_0;
            if (SoundCache.field_c.length < ValidationStatusIcon.field_G.length) {
              stackIn_34_0 = ValidationStatusIcon.field_G.length;
            } else {
              stackIn_34_0 = SoundCache.field_c.length;
            }
            var6 = stackIn_34_0;
            var7 = var6 + var5 + 7;
            RankingAndAccountDialogSupport.field_d = new int[var7];
            MenuThemeAndChatHistory.field_a = new String[var7];
            for (var8 = 0; var8 < var7; var8++) {
              RankingAndAccountDialogSupport.field_d[var8] = -1;
            }
            RankingAndAccountDialogSupport.field_d[1] = 0;
            MenuThemeAndChatHistory.field_a[1] = IntrusiveDequeIterator.field_b;
            WhirlpoolHasher.field_j = new int[2];
            MenuThemeAndChatHistory.field_a[0] = AudioAndViewportState.field_c;
            MenuThemeAndChatHistory.field_a[3] = ArchiveLoadProgress.field_a;
            RankingAndAccountDialogSupport.field_d[3] = 1;
            WhirlpoolHasher.field_j[1] = 2;
            MenuThemeAndChatHistory.field_a[4] = FullscreenAndAccountMessages.field_b;
            WhirlpoolHasher.field_j[0] = 5;
            MenuThemeAndChatHistory.field_a[2] = AgeValidator.field_l;
            MenuThemeAndChatHistory.field_a[5] = "";
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_41_0 = MenuThemeAndChatHistory.field_a;
              stackIn_41_1 = 6 + var8Lifetime2;
              if (-var5 + var8Lifetime2 + StrongCacheEntry.field_p.length < 0) {
                stackIn_42_2 = "";
              } else {
                stackIn_42_2 = StrongCacheEntry.field_p[StrongCacheEntry.field_p.length + var8Lifetime2 - var5];
              }
              stackIn_41_0[stackIn_41_1] = stackIn_42_2;
            }
            MenuThemeAndChatHistory.field_a[6 + var5] = null;
            RankingAndAccountDialogSupport.field_d[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_46_0 = MenuThemeAndChatHistory.field_a;
              stackIn_46_1 = var8Lifetime3 + 7 + var5;
              stackIn_46_2 = ValidationStatusIcon.field_G.length;
              stackIn_46_3 = var8Lifetime3;
              if (stackIn_46_2 <= stackIn_46_3) {
                stackIn_49_2 = "";
              } else {
                stackIn_49_2 = ValidationStatusIcon.field_G[var8Lifetime3];
              }
              stackIn_46_0[stackIn_46_1] = stackIn_49_2;
            }
            EmailLoginCredentials.field_c = ClientClockAndStartupResources.correctedCurrentTimeMillis(79);
          }
          TextFieldValidator.field_e.field_i = WhirlpoolHasher.field_j.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; MenuThemeAndChatHistory.field_a.length > var4Lifetime1; var4Lifetime1++) {
            stackIn_90_0 = false;
            stackIn_91_1 = !(RankingAndAccountDialogSupport.field_d[var4Lifetime1] < 0);
            var5Lifetime1 = AccountNameAvailabilityValidator.measureMenuTextWidth(stackIn_90_0, stackIn_91_1, MenuThemeAndChatHistory.field_a[var4Lifetime1]);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (ValidatedTextField.field_R == 2) {
            var11 = MenuAssetsAndLoginText.field_d;
            var4_ref_String__ = var11;
            for (var5Lifetime2 = 0; var5Lifetime2 < var11.length; var5Lifetime2++) {
              var12 = var11[var5Lifetime2];
              var7Lifetime1 = AccountNameAvailabilityValidator.measureMenuTextWidth(false, false, var12);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = SoundCache.field_c;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              var13 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = AccountNameAvailabilityValidator.measureMenuTextWidth(false, false, var13);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          ClientProtocolPhase.field_d = LeaderboardDataRequest.field_g + var3_intLifetime1 - (var3_intLifetime1 >> 1);
          ClientProtocolPhase.field_e = TextFieldValidator.field_e.field_i * (FaceNormal.field_i + SocketArchiveNetworkClient.field_o << 1);
          GameConnectionState.field_i = LeaderboardDataRequest.field_g - (var3_intLifetime1 >> 1);
          for (var4Lifetime2 = 0; MenuThemeAndChatHistory.field_a.length > var4Lifetime2; var4Lifetime2++) {
            stackIn_115_0 = ClientProtocolPhase.field_e;
            if (0 > RankingAndAccountDialogSupport.field_d[var4Lifetime2]) {
              stackIn_116_1 = KeyQueueAndRankingState.field_d;
            } else {
              stackIn_116_1 = SocketConnector.field_b;
            }
            ClientProtocolPhase.field_e = stackIn_115_0 + stackIn_116_1;
          }
          RegistrationAgreementPane.field_E = TextJustification.field_c - (ClientProtocolPhase.field_e >> 1);
          MenuHitRegionsAndFrameTiming.field_a = new int[MenuThemeAndChatHistory.field_a.length][];
          var4Lifetime3 = 0;
          var6Lifetime1 = 90 / ((61 - param1) / 54);
          var5Lifetime3 = RegistrationAgreementPane.field_E;
          while (var4Lifetime3 < MenuThemeAndChatHistory.field_a.length) {
            var7Lifetime2 = RankingAndAccountDialogSupport.field_d[var4Lifetime3];
            if (var7Lifetime2 >= 0) {
              var8Lifetime1 = AccountNameAvailabilityValidator.measureMenuTextWidth(false, true, MenuThemeAndChatHistory.field_a[var4Lifetime3]);
              var5Lifetime3 = var5Lifetime3 + FaceNormal.field_i;
              var9 = LeaderboardDataRequest.field_g - (var8Lifetime1 >> 1);
              MenuHitRegionsAndFrameTiming.field_a[var4Lifetime3] = new int[4];
              MenuHitRegionsAndFrameTiming.field_a[var4Lifetime3][0] = var9 - OverlayFrameResources.field_b;
              MenuHitRegionsAndFrameTiming.field_a[var4Lifetime3][1] = var5Lifetime3;
              MenuHitRegionsAndFrameTiming.field_a[var4Lifetime3][2] = var8Lifetime1 + (OverlayFrameResources.field_b << 1);
              var5Lifetime3 = var5Lifetime3 + ((SocketArchiveNetworkClient.field_o << 1) + FaceNormal.field_i + SocketConnector.field_b);
              MenuHitRegionsAndFrameTiming.field_a[var4Lifetime3][3] = (SocketArchiveNetworkClient.field_o << 1) + SocketConnector.field_b;
            } else {
              var5Lifetime3 = var5Lifetime3 + KeyQueueAndRankingState.field_d;
            }
            var4Lifetime3++;
          }
          if (2 != ValidatedTextField.field_R) {
            TextFieldValidator.field_e.initializeSelection(-91, ProgressMessageDialog.findOverlayMenuItemAt(AchievementQueueAndOverlayResources.field_e, true, ButtonSpritesAndOverlayState.field_b), 0, param2);
          } else {
            TextFieldValidator.field_e.initializeSelection(-88, -1, -1, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var3), "sc.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 178313985) {
          field_c = (String) null;
        }
        field_b = null;
    }

    final static void restartMusicStream(byte param0, TrackerMusicPlayer param1) {
        try {
          ProgressDialog.replaceActiveMusicStream(true, param1, false);
          int var2_int = 57 % ((param0 + 15) / 39);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "sc.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void advanceStartupFrame(byte param0) {
        if (param0 != 20) {
          field_c = (String) null;
        }
        if (MarkerSliderWidget.field_F != 0 - IntrusiveNodeHashTable.field_b &&
          MarkerSliderWidget.field_F != -IntrusiveNodeHashTable.field_b + 250) {
        }
        MarkerSliderWidget.field_F = MarkerSliderWidget.field_F + 1;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_c = "Unpacking sound effects";
    }
}
