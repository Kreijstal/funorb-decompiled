/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndRankingSupport {
    static ResourceArchive field_f;
    static String field_a;
    static String[] field_e;
    static boolean field_h;
    static String field_d;
    static GameConnectionState field_c;
    static Sprite[] field_i;
    static java.applet.Applet field_g;
    static int field_b;

    final static int removeEnemyFromTileIndex(byte param0, LevelEntity param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_3_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 >= -76) {
            stackIn_3_0 = 24;
            return stackIn_3_0;
          }
          var4 = 0;
          if (!TriangleMesh.isTileIndexedEnemyType(param1.type, -1)) {
            return -1;
          }
          if (null != ContentTransitionDialog.field_kb &&
            param1 != null &&
            ContentTransitionDialog.field_kb[param1.x][param1.y] != null) {
            for (var3_int = 0; 8 > var3_int; var3_int++) {
              if (param2 == ContentTransitionDialog.field_kb[param1.x][param1.y][var3_int]) {
                ContentTransitionDialog.field_kb[param1.x][param1.y][var3_int] = -1;
              }
            }
            stackIn_19_0 = 1;
            return stackIn_19_0;
          }
          stackIn_11_0 = -1;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("aj.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param2).append(')').toString());
        }
    }

    final static EmailValidationError validateEmailAddress(String param0, boolean param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        String var4 = null;
        EmailValidationError var5 = null;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_13_0 = null;
        EmailValidationError stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null &&
            0 != param0.length()) {
            var2_int = param0.indexOf('@');
            if (-1 == var2_int) {
              stackIn_8_0 = EditableTextField.field_W;
              return stackIn_8_0;
            }
            if (!param1) {
              field_i = (Sprite[]) null;
            }
            var3 = param0.substring(0, var2_int);
            var4 = param0.substring(var2_int + 1);
            var5 = StrongCacheEntry.validateEmailLocalPart(var3, (byte) 104);
            if (var5 == null) {
              stackIn_15_0 = EmailAndAppletSupport.validateEmailDomain(var4, 96);
              return stackIn_15_0;
            }
            stackIn_13_0 = var5;
            return stackIn_13_0;
          }
          stackIn_4_0 = EmailAvailabilityResult.field_b;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("aj.C(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void readRankingResponse(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        RankingQuery var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        IsaacPacketBuffer var13 = null;
        int var14 = 0;
        IsaacPacketBuffer var15 = null;
        int[][] var19 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          var13 = ClientTimingAndPacketState.field_b;
          var15 = var13;
          var2 = var15.readUnsignedByte(-87);
          var3 = (RankingQuery) (TowerLevelSession.field_b.first((byte) -63));
          while (var3 != null) {
            if (var2 != var3.field_k) {
              var3 = (RankingQuery) (TowerLevelSession.field_b.next(param0 - 5697));
              continue;
            }
            break;
          }
          if (var3 == null) {
            GameSocketAndScoreSupport.closeGameSocket(param0 ^ -5466);
            return;
          }
          var4 = var15.readUnsignedByte(-90);
          if (var4 != 0) {
            var5 = var3.field_m;
            LevelDecoder.field_b[0] = LevelDecoder.field_a;
            for (var6_int = 1; var6_int < var4; var6_int++) {
              LevelDecoder.field_b[var6_int] = var13.readString(false);
            }
            RankingBufferAndRotationSupport.allocateRankingRowBuffers(param0 ^ 5425, var5, var4);
            for (var6_intLifetime1 = 0; var4 > var6_intLifetime1; var6_intLifetime1++) {
              GameSocketAndScoreSupport.readPackedScoreRow(-33, var15);
              if (var6_intLifetime1 == 0) {
                ImageProducerRasterBuffer.appendDecodedRankingRow(TextHotspotBounds.field_j, var6_intLifetime1, 27715, StandardContentDialog.field_sb, RadialSelectorWidget.field_U, LogoMeshMaterial.field_e);
              } else {
                ImageProducerRasterBuffer.appendDecodedRankingRow(TextHotspotBounds.field_j, var6_intLifetime1, param0 ^ 31088, StandardContentDialog.field_sb, RadialSelectorWidget.field_U, LogoMeshMaterial.field_e);
              }
            }
            ClientClockAndInterfaceSupport.sortAndLimitRankingRows((byte) -44, var5);
            var6 = new String[2][var5];
            var19 = new int[2][4 * var5];
            var8 = PcmOutputWorker.field_c;
            var9 = 0;
            var10 = 0;
            while (var8 > var9) {
              var11 = AlphaWidgetContainer.field_G[var9];
              var6[0][var10] = LevelDecoder.field_b[var11];
              var19[0][4 * var10] = LabeledWidgetContainer.field_Q[var11];
              var19[0][var10 * 4 + 1] = BufferedCacheFile.field_p[var11];
              var19[0][var10 * 4 + 2] = TowerEntityAndLevelState.field_a[var11];
              var19[0][3 + var10 * 4] = TowerPassageAndCombatState.field_e[var11];
              if (IndexedSpriteState.matchesLocalDisplayName(LevelDecoder.field_b[var11], 26691) &&
                TowerEntityAndLevelState.field_a[var11] + (BufferedCacheFile.field_p[var11] + TowerPassageAndCombatState.field_e[var11]) == 0) {
                var6[0][var10] = null;
                var10--;
              }
              var9++;
              var10++;
            }
            var9Lifetime1 = 0;
            var14 = 0;
            var10Lifetime1 = var14;
            while (var8 > var9Lifetime1) {
              var11Lifetime1 = AlphaWidgetContainer.field_G[var9Lifetime1 + var5];
              var6[1][var14] = LevelDecoder.field_b[var11Lifetime1];
              var19[1][var14 * 4] = LabeledWidgetContainer.field_Q[var11Lifetime1];
              var19[1][1 + 4 * var14] = BufferedCacheFile.field_p[var11Lifetime1];
              var19[1][2 + var14 * 4] = TowerEntityAndLevelState.field_a[var11Lifetime1];
              var19[1][3 + 4 * var14] = TowerPassageAndCombatState.field_e[var11Lifetime1];
              if (IndexedSpriteState.matchesLocalDisplayName(LevelDecoder.field_b[var11Lifetime1], 26691) &&
                BufferedCacheFile.field_p[var11Lifetime1] + (TowerEntityAndLevelState.field_a[var11Lifetime1] + TowerPassageAndCombatState.field_e[var11Lifetime1]) == 0) {
                var6[1][var14] = null;
                var14--;
              }
              var9Lifetime1++;
              var14++;
            }
          }
          if (param0 != 5427) {
            return;
          }
          var3.unlink(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "aj.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_i = null;
        field_f = null;
        field_g = null;
        field_e = null;
        if (param0 != 0) {
          return;
        }
        field_c = null;
    }

    final static void pollSavedGameAndAchievementReplies(int param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var3 = 0;
        int var1_intLifetime1;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != 3) {
            field_g = (java.applet.Applet) null;
          }
          if (!GameClientBase.isOfflineMode(-82)) {
            if (!NameSuggestionsPanel.field_N) {
              if (null == AccountInputValue.field_g) {
                AccountInputValue.field_g = MenuAndAccountSupport.requestAchievementState(4, 31315);
              }
              if (AccountInputValue.field_g.field_i) {
                SavedGameUpdate.field_l = SavedGameUpdate.field_l & ~AccountInputValue.field_g.field_m;
                CollectedSealAndAchievementState.field_c = CollectedSealAndAchievementState.field_c | AccountInputValue.field_g.field_m;
                AccountInputValue.field_g = null;
                NameSuggestionsPanel.field_N = true;
              }
            }
            if (SavedGameLoadRequest.field_l != null &&
              SavedGameLoadRequest.field_l.field_j) {
              if (SocketConnector.field_a &&
                null != SavedGameLoadRequest.field_l.field_q &&
                null != AchievementAndSavedProgressSupport.field_d) {
                OfflineSessionAndSaveSupport.mergeSavedGameState(SavedGameLoadRequest.field_l.field_q, 10);
                if (null != AchievementAndSavedProgressSupport.field_d) {
                  FrameTimer.decodeSavedGameProgress((byte) 121);
                }
                if (!PasswordValidator.field_p &&
                  !GameClientBase.isOfflineMode(param0 ^ -99)) {
                  LevelProgressAndHelpState.field_b.addLast(new SavedGameUpdate(AchievementAndSavedProgressSupport.field_d), -55);
                }
                if (EmailAvailabilityResult.field_d == null) {
                  SocketConnector.field_a = false;
                }
              } else if (SocketConnector.field_a &&
                null == SavedGameLoadRequest.field_l.field_q &&
                AchievementAndSavedProgressSupport.field_d != null) {
                FrameTimer.decodeSavedGameProgress((byte) 123);
                if (!PasswordValidator.field_p &&
                  !GameClientBase.isOfflineMode(-86)) {
                  LevelProgressAndHelpState.field_b.addLast(new SavedGameUpdate(AchievementAndSavedProgressSupport.field_d), -82);
                }
                if (EmailAvailabilityResult.field_d == null) {
                  SocketConnector.field_a = false;
                }
              } else {
                AchievementAndSavedProgressSupport.field_d = SavedGameLoadRequest.field_l.field_q;
                if (SocketConnector.field_a) {
                  SocketConnector.field_a = false;
                }
                if (null != AchievementAndSavedProgressSupport.field_d) {
                  FrameTimer.decodeSavedGameProgress((byte) 114);
                  if (EmailAvailabilityResult.field_d == null) {
                    MouseInputHandler.clampProgressToUnlockedLevels((byte) 109);
                  }
                }
              }
              SavedGameLoadRequest.field_l = null;
            }
          }
          if (EmailAvailabilityResult.field_d != null) {
            for (var1_int = 0; var1_int < 3; var1_int++) {
              if (EmailAvailabilityResult.field_d[var1_int].field_i) {
                DualLinkNodeDeque.field_f[var1_int] = EmailAvailabilityResult.field_d[var1_int].field_n;
                EmailAvailabilityResult.field_d[var1_int] = null;
              }
            }
            var1_intLifetime1 = 1;
            for (var2 = 0; var2 < 3; var2++) {
              if (EmailAvailabilityResult.field_d[var2] != null) {
                var1_intLifetime1 = 0;
              }
            }
            if (var1_intLifetime1 != 0) {
              EmailAvailabilityResult.field_d = null;
              if (SavedGameLoadRequest.field_l == null &&
                !SocketConnector.field_a) {
                MouseInputHandler.clampProgressToUnlockedLevels((byte) 115);
                return;
              }
              if (SavedGameLoadRequest.field_l != null) {
                return;
              }
              SocketConnector.field_a = false;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "aj.E(" + param0 + ')');
        }
    }

    static {
        field_a = "To server list";
        field_h = false;
        field_e = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        field_d = "Connection timed out. Please try using a different server.";
    }
}
