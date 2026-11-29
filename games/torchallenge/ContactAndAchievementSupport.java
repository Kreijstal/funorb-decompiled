/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ContactAndAchievementSupport extends DualLinkNode {
    static HighscoreQuery field_r;
    static boolean field_u;
    static PlatformTaskDispatcher field_t;
    static String field_q;
    static String[] field_s;
    static Sprite[] field_p;

    public static void clearContactAndAchievementReferences(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (!param0) {
            field_q = (String) null;
          }
          field_p = null;
          field_t = null;
          field_s = null;
          field_r = null;
          field_q = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "rc.M(" + param0 + ')');
        }
    }

    final static void spawnAttackHitPuffs(int param0, int param1, boolean param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int stackIn_33_0 = 0;
        int stackIn_34_0 = 0;
        int stackIn_34_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int stackIn_34_0Lifetime1;
        int stackIn_34_1Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var18Lifetime1;
        int var19Lifetime1;
        int var20Lifetime1;
        int var21Lifetime1;
        int var24Lifetime1;
        int var27Lifetime1;
        int var27Lifetime2;
        int var28Lifetime1;
        var33 = TorChallenge.field_F ? 1 : 0;
        try {
          var9_int = (param3 >> 1) + param5;
          var10 = -(param4 >> 1) + param7;
          var11 = param8 + (param1 >> 1);
          var12 = param0 - (param6 >> 1);
          var13 = 1;
          var14 = 1;
          var15 = 2048;
          var9_int = var9_int % var15;
          var11 = var11 % var15;
          var16 = var11 - var9_int;
          if (var16 < 0) {
            var13 = -1;
          }
          var16 = var16 * var13;
          if (var16 > var15 >> 1) {
            var13 = -var13;
            var16 = var15 - var16;
          }
          var16 = (var16 >> 1) * var13 + var9_int;
          var16 = var16 % var15;
          var17 = var12 - var10;
          if (var17 < 0) {
            var14 = -1;
          }
          var17 = var17 * var14;
          var17 = (var17 >> 1) * var14 + var10;
          var18 = var16 / 32;
          var19 = 256 * (var16 - var18 * 32) / 32;
          var20 = var17 / 64;
          var21 = (-(var20 * 64) + var17) * 256 / 64;
          var22 = -1;
          var23 = 0;
          var24 = 0;
          var25 = ClientTimingAndPlayback.field_c[var23][var24][4];
          var27 = 0;
          scanLoop1: while (true) {
            if (8 > var27) {
              var26 = 1;
              stackIn_33_0 = 0;
              if (var33 != 0) {
                break scanLoop1;
              }
              var28 = stackIn_33_0;
              while (3 > var28) {
                stackIn_34_0 = ~ClientTimingAndPlayback.field_c[var27][var28][4];
                stackIn_34_1 = -1;
                if (stackIn_34_0 < stackIn_34_1) {
                  if (var25 > ClientTimingAndPlayback.field_c[var27][var28][4]) {
                    var24Lifetime1 = var28;
                    var23 = var27;
                    var25 = ClientTimingAndPlayback.field_c[var27][var28][4];
                  }
                  var26 = 0;
                }
                var28++;
              }
              if (var26 != 0) {
                var22 = var27;
              } else {
                var27++;
                continue;
              }
            }
            stackIn_33_0 = 0;
            break;
          }
          stackIn_34_0Lifetime1 = stackIn_33_0;
          stackIn_34_1Lifetime1 = var22;
          if (stackIn_34_0Lifetime1 > stackIn_34_1Lifetime1) {
            var22 = var23;
          }
          var27Lifetime1 = 0;
          ClientTimingAndPlayback.field_c[var22][var27Lifetime1][0] = var18;
          ClientTimingAndPlayback.field_c[var22][var27Lifetime1][2] = var19;
          ClientTimingAndPlayback.field_c[var22][var27Lifetime1][1] = var20;
          ClientTimingAndPlayback.field_c[var22][var27Lifetime1][3] = var21;
          ClientTimingAndPlayback.field_c[var22][var27Lifetime1][4] = 24;
          if (!param2) {
            ContactAndAchievementSupport.evaluateRunAchievements((byte) 127);
          }
          var31 = var16;
          var32 = var17;
          var27Lifetime2 = 1;
          while (3 > var27Lifetime2) {
            var28Lifetime1 = SoundEffectPlayback.nextGameRandomInt((byte) 57, 32);
            var29 = SoundEffectPlayback.nextGameRandomInt((byte) 57, 32);
            var30 = SoundEffectPlayback.nextGameRandomInt((byte) 57, 6);
            var17Lifetime1 = var29 + var32 - 16;
            ClientTimingAndPlayback.field_c[var22][var27Lifetime2][4] = var30 + 24;
            var16Lifetime1 = -16 + var31 + var28Lifetime1;
            var18Lifetime1 = var16Lifetime1 / 32;
            var20Lifetime1 = var17Lifetime1 / 64;
            var19Lifetime1 = (var16Lifetime1 - 32 * var18Lifetime1) * 256 / 32;
            ClientTimingAndPlayback.field_c[var22][var27Lifetime2][0] = var18Lifetime1;
            var21Lifetime1 = (var17Lifetime1 - 64 * var20Lifetime1) * 256 / 64;
            ClientTimingAndPlayback.field_c[var22][var27Lifetime2][2] = var19Lifetime1;
            ClientTimingAndPlayback.field_c[var22][var27Lifetime2][1] = var20Lifetime1;
            ClientTimingAndPlayback.field_c[var22][var27Lifetime2][3] = var21Lifetime1;
            var27Lifetime2++;
            if (var33 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var9), "rc.K(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    ContactAndAchievementSupport() {
    }

    final static void handleContactListPacket(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_15_0 = 0;
        boolean stackIn_58_0 = false;
        int stackIn_65_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_57_0;
        IsaacPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        int var4 = 0;
        String var4_ref_String = null;
        String var5 = null;
        ContactEntry var5_ref = null;
        ContactEntry var6 = null;
        String var6_ref = null;
        ContactEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 < 68) {
            ContactAndAchievementSupport.clearContactAndAchievementReferences(true);
          }
          var1 = ClientTimingAndPacketState.field_b;
          var2 = var1.readUnsignedByte(-126);
          if (var2 == 0) {
            if (AssetAndAccountSupport.field_e == null) {
              AssetAndAccountSupport.field_e = new DualLinkNodeHashTable(128);
              MouseWheelInput.field_a = 0;
            }
            stackIn_15_0 = (var1.readUnsignedByte(-107) != 1) ? 0 : 1;
            var3_int = stackIn_15_0;
            var4_ref_String = var1.readString(false);
            if (var3_int != 0) {
              var1.readString(false);
            }
            var5_ref = NoticeAndArchiveSupport.findContactByName((byte) -123, var4_ref_String);
            var6_ref = var1.readString(false);
            var7_ref = EmailFormatValidator.normalizeAccountName((CharSequence) ((Object) var4_ref_String), (byte) 21);
            if (var7_ref == null) {
              var7_ref = var4_ref_String;
            }
            if (null == var5_ref) {
              var5_ref = NoticeAndArchiveSupport.findContactByName((byte) -123, var6_ref);
              if (var5_ref != null) {
                AssetAndAccountSupport.field_e.put((long)var7_ref.hashCode(), var5_ref, -102);
              }
            }
            if (null == var5_ref) {
              var5_ref = new ContactEntry();
              AssetAndAccountSupport.field_e.put((long)var7_ref.hashCode(), var5_ref, 118);
              fieldTemp$1 = MouseWheelInput.field_a;
              MouseWheelInput.field_a = MouseWheelInput.field_a + 1;
              var5_ref.field_ob = fieldTemp$1;
              RasterStateAndInterfaceResources.field_d.addLast(var5_ref, -42);
            }
            var5_ref.field_F = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              if (LocalizedClientText.field_f == 1) {
                LocalizedClientText.field_f = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (LocalizedClientText.field_f == 2) {
                LocalizedClientText.field_f = 1;
              }
              return;
            }
            if (var2 != 4) {
              WhirlpoolHasher.reportClientError("F1: " + PacketDiagnostics.formatIncomingPacketDiagnostics(-13299), (Throwable) null, (byte) -70);
              GameSocketAndScoreSupport.closeGameSocket(-128);
              return;
            }
            LocalizedClientText.field_f = 1;
            var3 = var1.readString(false);
            LinkTextRenderer.field_d = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(-108);
            NanoFrameTimer.decodePackedVisibilityModes(-116, var4);
            return;
          }
          if (SocketConnector.field_e == null) {
            SocketConnector.field_e = new DualLinkNodeHashTable(128);
            EnemyIndexAndChatSupport.field_c = 0;
          }
          var3Lifetime1 = var1.readString(false);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(false);
          var5 = var1.readString(false);
          var6 = AlternateNumericLoginCredentials.findContactByNormalizedName(0, var4_ref_StringLifetime1);
          if (null == var6) {
            var6 = AlternateNumericLoginCredentials.findContactByNormalizedName(0, var5);
            if (var6 != null) {
              SocketConnector.field_e.put((long)EmailFormatValidator.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), (byte) 21).hashCode(), var6, -47);
            }
          }
          if (var6 == null) {
            var6 = new ContactEntry();
            SocketConnector.field_e.put((long)EmailFormatValidator.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), (byte) 21).hashCode(), var6, 121);
            fieldTemp$0 = EnemyIndexAndChatSupport.field_c;
            EnemyIndexAndChatSupport.field_c = EnemyIndexAndChatSupport.field_c + 1;
            var6.field_ob = fieldTemp$0;
            BufferedCacheFile.field_g.addLast(var6, -35);
          }
          if (var3Lifetime1 != null) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_mb = (String) (var3Lifetime1);
          var6.field_F = var4_ref_StringLifetime1;
          var6.unlink(true);
          var7 = (ContactEntry) (BufferedCacheFile.field_g.first((byte) -7));
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var7 != null) {
              stackOut_57_0 = IterableNodeHashTable.contactSortsAfter(var6, 116, var7);
              stackIn_65_0 = stackOut_57_0 ? 1 : 0;
              stackIn_58_0 = stackOut_57_0;
              decompiledFrameRemainder0 = (var8 == 0);
              if ((decompiledFrameRemainder0) &&
                (stackIn_58_0)) {
                var7 = (ContactEntry) (BufferedCacheFile.field_g.next(-270));
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              if (var7 == null) {
                break scanLoop1;
              }
              stackIn_65_0 = 52;
            }
            NumericLoginCredentials.insertAdjacentNodeWithIntGuard(stackIn_65_0, var7, var6);
            if (var8 == 0) {
              return;
            }
            break;
          }
          BufferedCacheFile.field_g.addLast(var6, -86);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1_ref), "rc.J(" + param0 + ')');
        }
    }

    final static void evaluateRunAchievements(byte param0) {
        int stackIn_58_0 = 0;
        int stackIn_58_1 = 0;
        int stackIn_96_0 = 0;
        int stackIn_96_1 = 0;
        int stackIn_108_0 = 0;
        int stackIn_108_1 = 0;
        int stackIn_122_0 = 0;
        int stackIn_122_1 = 0;
        int stackIn_133_0 = 0;
        int stackIn_133_1 = 0;
        int stackIn_143_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var5Lifetime5;
        int var5Lifetime6;
        int var6Lifetime1;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          var3 = 0;
          if (GameClientBase.isOfflineMode(-115)) {
            var4 = SavedGameUpdate.field_l;
            if (var7 != 0) {
              var4 = CollectedSealAndAchievementState.field_c;
            }
          } else {
            var4 = CollectedSealAndAchievementState.field_c;
          }
          HighscoreQuery.field_z = HighscoreQuery.field_z ^ 32;
          LoginAndClientSupport.field_d = LoginAndClientSupport.field_d ^ 32;
          if (!LoginCredentials.isBitSet(0, var4, 121) &&
            0 < LoginPanel.field_N &&
            0 < ByteStorage.field_f &&
            !ReflectionCheckRequest.field_x &&
            ContactEntry.field_lb >= ByteStorage.field_f + LoginPanel.field_N) {
            AchievementAndSavedProgressSupport.unlockAchievement(255, param0 + 110, 0);
          }
          if (!LoginCredentials.isBitSet(1, var4, 117) &&
            ByteStorage.field_f > 0 &&
            !ReflectionCheckRequest.field_x &&
            LevelProgressAndHelpState.field_a >= ByteStorage.field_f &&
            TowerEntityAndLevelState.field_e > 0) {
            AchievementAndSavedProgressSupport.unlockAchievement(254, 89, 1);
          }
          if (!LoginCredentials.isBitSet(2, var4, 126) &&
            0 < MatchingFieldValidator.countLowFiveBits(GzipDecoder.field_c[CommonInterfaceAssets.field_c], (byte) 78)) {
            AchievementAndSavedProgressSupport.unlockAchievement(253, 13, 2);
          }
          if (!LoginCredentials.isBitSet(3, var4, 121) &&
            MatchingFieldValidator.countLowFiveBits(GzipDecoder.field_c[CommonInterfaceAssets.field_c], (byte) 78) >= 3) {
            AchievementAndSavedProgressSupport.unlockAchievement(252, param0 ^ -62, 3);
          }
          if (!LoginCredentials.isBitSet(4, var4, 117)) {
            var5 = 0;
            while (true) {
              if (3 > var5) {
                stackIn_58_0 = 3;
                stackIn_58_1 = MatchingFieldValidator.countLowFiveBits(GzipDecoder.field_c[var5], (byte) 78);
                if (var7 == 0) {
                  if (stackIn_58_0 <= stackIn_58_1) {
                    var1_int++;
                  }
                  var5++;
                  continue;
                }
              } else {
                stackIn_58_0 = var1_int;
                stackIn_58_1 = 3;
              }
              if (stackIn_58_0 < stackIn_58_1) {
                break;
              }
              AchievementAndSavedProgressSupport.unlockAchievement(251, 121, 4);
              break;
            }
          }
          if (!LoginCredentials.isBitSet(5, var4, 123) &&
            2 <= MusicPatchEnvelope.field_d) {
            AchievementAndSavedProgressSupport.unlockAchievement(250, 98, 5);
          }
          if (!LoginCredentials.isBitSet(6, var4, 126) &&
            MusicPatchEnvelope.field_d >= 4) {
            AchievementAndSavedProgressSupport.unlockAchievement(249, 55, 6);
          }
          if (!LoginCredentials.isBitSet(7, var4, 113) &&
            6 <= MusicPatchEnvelope.field_d) {
            AchievementAndSavedProgressSupport.unlockAchievement(248, 125, 7);
          }
          boolean decompiledFrameCompleted0 = true;
          if (!LoginCredentials.isBitSet(8, var4, 116)) {
            var5Lifetime1 = 0;
            while (3 > var5Lifetime1) {
              stackIn_96_0 = ~(1 << var5Lifetime1 & AmbientSoundController.field_c[CommonInterfaceAssets.field_c]);
              stackIn_96_1 = -1;
              if (var7 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_96_0 < stackIn_96_1) {
                var2++;
              }
              var5Lifetime1++;
            }
            if (decompiledFrameCompleted0) {
              if (var2 > 0) {
                AchievementAndSavedProgressSupport.unlockAchievement(247, param0 ^ -68, 8);
              }
              var2 = 0;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_96_0 = 9;
            stackIn_96_1 = var4;
          }
          if (!LoginCredentials.isBitSet(stackIn_96_0, stackIn_96_1, param0 + 196)) {
            var5Lifetime2 = 0;
            while (true) {
              if (var5Lifetime2 < 3) {
                stackIn_108_0 = ~(1 << var5Lifetime2 & AmbientSoundController.field_c[CommonInterfaceAssets.field_c]);
                stackIn_108_1 = -1;
                if (var7 == 0) {
                  if (stackIn_108_0 < stackIn_108_1) {
                    var2++;
                  }
                  var5Lifetime2++;
                  continue;
                }
              } else {
                stackIn_108_0 = 2;
                stackIn_108_1 = var2;
              }
              break;
            }
            if (stackIn_108_0 <= stackIn_108_1) {
              AchievementAndSavedProgressSupport.unlockAchievement(246, 112, 9);
            }
            var2 = 0;
          }
          if (!LoginCredentials.isBitSet(10, var4, param0 ^ -45)) {
            var5Lifetime3 = 0;
            while (true) {
              if (var5Lifetime3 < 3) {
                stackIn_122_0 = 0;
                stackIn_122_1 = 1 << var5Lifetime3 & AmbientSoundController.field_c[CommonInterfaceAssets.field_c];
                if (var7 == 0) {
                  if (stackIn_122_0 < stackIn_122_1) {
                    var2++;
                  }
                  var5Lifetime3++;
                  continue;
                }
              } else {
                stackIn_122_0 = ~var2;
                stackIn_122_1 = -4;
              }
              break;
            }
            if (stackIn_122_0 <= stackIn_122_1) {
              AchievementAndSavedProgressSupport.unlockAchievement(245, 86, 10);
            }
            var2 = 0;
          }
          if (param0 != -82) {
            return;
          }
          if (!LoginCredentials.isBitSet(11, var4, 127)) {
            var5Lifetime4 = 0;
            while (true) {
              stackIn_133_0 = 3;
              stackIn_133_1 = var5Lifetime4;
              if (stackIn_133_0 > stackIn_133_1) {
                stackIn_143_0 = 0;
                if (var7 == 0) {
                  var6 = stackIn_143_0;
                  while (var6 < 3) {
                    stackIn_133_0 = ~(AmbientSoundController.field_c[var5Lifetime4] & 1 << var6);
                    stackIn_133_1 = -1;
                    if (stackIn_133_0 < stackIn_133_1) {
                      var2++;
                    }
                    var6++;
                  }
                  var5Lifetime4++;
                  continue;
                }
              } else {
                stackIn_143_0 = -10;
              }
              if (stackIn_143_0 >= ~var2) {
                AchievementAndSavedProgressSupport.unlockAchievement(244, 113, 11);
              }
              var2 = 0;
              break;
            }
          }
          if (!LoginCredentials.isBitSet(12, var4, 117) &&
            BufferedCacheFile.countSealBits((byte) -119, GameProgressAndPlayerNameSupport.field_d[CommonInterfaceAssets.field_c]) >= 20) {
            AchievementAndSavedProgressSupport.unlockAchievement(243, param0 + 172, 12);
          }
          if (!LoginCredentials.isBitSet(13, var4, 113) &&
            30 <= BufferedCacheFile.countSealBits((byte) 118, GameProgressAndPlayerNameSupport.field_d[CommonInterfaceAssets.field_c])) {
            AchievementAndSavedProgressSupport.unlockAchievement(242, 101, 13);
          }
          if (!LoginCredentials.isBitSet(14, var4, 121)) {
            var5Lifetime5 = 0;
            while (true) {
              if (var5Lifetime5 < 3) {
                var3 = var3 + BufferedCacheFile.countSealBits((byte) 49, GameProgressAndPlayerNameSupport.field_d[var5Lifetime5]);
                var5Lifetime5++;
                if (var7 == 0) {
                  continue;
                }
              } else {
                if (90 > var3) {
                  break;
                }
              }
              AchievementAndSavedProgressSupport.unlockAchievement(241, 29, 14);
              break;
            }
          }
          if (!LoginCredentials.isBitSet(15, var4, param0 + 196) &&
            ReflectionCheckRequest.field_m &&
            TowerEntityAndLevelState.field_e > 0) {
            AchievementAndSavedProgressSupport.unlockAchievement(240, 100, 15);
          }
          if (!LoginCredentials.isBitSet(16, var4, 116) &&
            RadialSelectorRenderer.isGameFeatureEnabled(125, 0) &&
            RegistrationAgreementPane.field_J >= 150) {
            var5Lifetime6 = 16;
            var6Lifetime1 = 255 - var5Lifetime6;
            AchievementAndSavedProgressSupport.unlockAchievement(var6Lifetime1, param0 + 97, var5Lifetime6);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "rc.L(" + param0 + ')');
        }
    }

    final static int pollAccountUiAction(int param0, int param1, boolean param2, int param3) {
        RuntimeException var4 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -2) {
            stackIn_4_0 = QuickChatPhrase.pollAccountDialogAction(0);
            return stackIn_4_0;
          }
          stackIn_2_0 = 89;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "rc.I(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_r = null;
        field_u = false;
        field_q = "Back";
        Sprite discarded$0 = new Sprite(96, 96);
        field_s = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
    }
}
