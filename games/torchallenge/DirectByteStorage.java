/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectByteStorage extends ByteStorage {
    static boolean field_g;
    static int field_j;
    private java.nio.ByteBuffer buffer;
    static String field_h;

    final byte[] getBytes(int param0) {
        byte[] var3 = new byte[this.buffer.capacity()];
        byte[] var2 = var3;
        if (param0 != 2) {
          this.getBytes(-92);
        }
        this.buffer.position(0);
        this.buffer.get(var3);
        return var3;
    }

    final static void saveCurrentTowerProgress(boolean param0, boolean param1, boolean param2) {
        int var14 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var15 = 0;
        var15 = TorChallenge.field_F ? 1 : 0;
        try {
          if (!ReflectionCheckRequest.field_x) {
            GameProgressAndPlayerNameSupport.field_d[CommonInterfaceAssets.field_c][TowerEntityAndLevelState.field_e] = TowerProjectionAndSpriteState.bitwiseOr(GameProgressAndPlayerNameSupport.field_d[CommonInterfaceAssets.field_c][TowerEntityAndLevelState.field_e], EmailValidationError.field_a);
          }
          if (!ReflectionCheckRequest.field_x &&
            !param0) {
            QuickChatFieldType.field_b[CommonInterfaceAssets.field_c] = TowerProjectionAndSpriteState.bitwiseOr(QuickChatFieldType.field_b[CommonInterfaceAssets.field_c], 1 << TowerEntityAndLevelState.field_e);
            TextLineMetrics.recordTowerClearScoreBonus(false);
          }
          if (ReflectionCheckRequest.field_x &&
            !param0) {
            AmbientSoundController.field_c[CommonInterfaceAssets.field_c] = TowerProjectionAndSpriteState.bitwiseOr(AmbientSoundController.field_c[CommonInterfaceAssets.field_c], 1 << -6 + TowerEntityAndLevelState.field_e);
            TextLineMetrics.recordTowerClearScoreBonus(false);
          }
          var3_int = 28;
          if (null == AchievementAndSavedProgressSupport.field_d ||
            !(var3_int <= AchievementAndSavedProgressSupport.field_d.length)) {
            AchievementAndSavedProgressSupport.field_d = null;
            AchievementAndSavedProgressSupport.field_d = new byte[var3_int];
          }
          var4 = CommonInterfaceAssets.field_c;
          var5 = 8 * var4;
          var6 = 0;
          if (!param1) {
            DirectByteStorage.findCollisionBandForRow((byte) -108, 92);
          }
          var7 = 0;
          for (var10 = 0; 4 > var10; var10++) {
            regionExit1: {
              var8 = 0;
              var9 = 0;
              if (var10 == 0) {
                var9 = 255;
              } else {
                switch (var10) {
                  case 2:
                    var9 = 16711680;
                    break;
                  default:
                    var8 = var8 | AchievementAndSavedProgressSupport.field_d[var5 + var10];
                    var6 = var6 | (255 & var8) << 8 * var10 & var9;
                    break regionExit1;
                  case 3:
                    var9 = -16777216;
                    break;
                  case 1:
                    var9 = 65280;
                    break;
                }
              }
              var8 = var8 | AchievementAndSavedProgressSupport.field_d[var5 + var10];
              var6 = var6 | (255 & var8) << 8 * var10 & var9;
            }
          }
          for (var10 = 0; var10 < 4; var10++) {
            var8 = 0;
            var9 = 0;
            var8 = var8 | AchievementAndSavedProgressSupport.field_d[var10 + var5 + 4];
            if (0 == var10) {
              var9 = 255;
            } else {
              if (var10 != 1) {
                if (var10 == 2) {
                  var9 = 16711680;
                } else {
                  if (var10 == 3) {
                    var9 = -16777216;
                  }
                }
              } else {
                var9 = 65280;
              }
            }
            var7 = var7 | (255 & var8) << var10 * 8 & var9;
          }
          var11 = 0;
          var13 = TowerEntityAndLevelState.field_e - 6;
          if (!ReflectionCheckRequest.field_x) {
            for (var14 = 0; TowerLevelSession.field_l[TowerEntityAndLevelState.field_e] > var14; var14++) {
              var12 = GameProgressAndPlayerNameSupport.field_d[var4][TowerEntityAndLevelState.field_e];
              if (TowerSceneRenderer.field_p[TowerEntityAndLevelState.field_e][var14] < 0) {
                var12 = var12 >> -TowerSceneRenderer.field_p[TowerEntityAndLevelState.field_e][var14];
              } else {
                var12 = var12 << TowerSceneRenderer.field_p[TowerEntityAndLevelState.field_e][var14];
              }
              var12 = DiskArchiveRequest.field_A[TowerEntityAndLevelState.field_e][var14] & var12;
              var10 = (0 != DelayedGamePacket.field_p[TowerEntityAndLevelState.field_e][var14]) ? var7 : var6;
              var10 = var10 & DiskArchiveRequest.field_A[TowerEntityAndLevelState.field_e][var14];
              if ((var12 ^ var10) != 0) {
                var11 = 1;
              }
              if (var11 != 0) {
                var5 = var4 * 8 + 4 * DelayedGamePacket.field_p[TowerEntityAndLevelState.field_e][var14];
                AchievementAndSavedProgressSupport.field_d[var5 + 0] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var5 + 0], SavedProgressAndConnectionStatus.bitwiseAnd(var12, 255));
                AchievementAndSavedProgressSupport.field_d[var5 + 1] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var5 + 1], SavedProgressAndConnectionStatus.bitwiseAnd(SavedProgressAndConnectionStatus.bitwiseAnd(65280, var12) >> 8, 255));
                AchievementAndSavedProgressSupport.field_d[2 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[2 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(16741916, SavedProgressAndConnectionStatus.bitwiseAnd(16711680, var12)) >> 16);
                AchievementAndSavedProgressSupport.field_d[3 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[3 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(255, SavedProgressAndConnectionStatus.bitwiseAnd(var12 >> 24, -1)));
              }
              var11 = 0;
            }
            if (!param0) {
              var11 = 0;
              var12 = QuickChatFieldType.field_b[var4];
              if (DraggableWidgetContainer.field_U[TowerEntityAndLevelState.field_e] >= 0) {
                var12 = var12 << DraggableWidgetContainer.field_U[TowerEntityAndLevelState.field_e];
              } else {
                var12 = var12 >> -DraggableWidgetContainer.field_U[TowerEntityAndLevelState.field_e];
              }
              var10 = (ModalDialog.field_N[TowerEntityAndLevelState.field_e] == 0) ? var6 : var7;
              var12 = var12 & RandomAccessCacheFile.field_h[TowerEntityAndLevelState.field_e];
              var10 = var10 & RandomAccessCacheFile.field_h[TowerEntityAndLevelState.field_e];
              if (0 != (var12 ^ var10)) {
                var11 = 1;
              }
              if ((TowerEntityAndLevelState.field_e + 1) % 2 == 0) {
                var11 = 0;
              }
              if (var11 != 0) {
                var5 = 8 * var4 + ModalDialog.field_N[TowerEntityAndLevelState.field_e] * 4;
                AchievementAndSavedProgressSupport.field_d[0 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[0 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(var12, 255));
                AchievementAndSavedProgressSupport.field_d[1 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[1 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(255, SavedProgressAndConnectionStatus.bitwiseAnd(65280, var12) >> 8));
                AchievementAndSavedProgressSupport.field_d[2 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[2 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(SavedProgressAndConnectionStatus.bitwiseAnd(16711680, var12), 16759179) >> 16);
                AchievementAndSavedProgressSupport.field_d[var5 + 3] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var5 + 3], SavedProgressAndConnectionStatus.bitwiseAnd(255, SavedProgressAndConnectionStatus.bitwiseAnd(-16777216, var12) >> 24));
              }
              var11 = 0;
            }
          }
          if (ReflectionCheckRequest.field_x &&
            !param0) {
            var12 = AmbientSoundController.field_c[var4];
            var11 = 0;
            if (ArchiveAndInterfaceSupport.field_c[var13] >= 0) {
              var12 = var12 << ArchiveAndInterfaceSupport.field_c[var13];
            } else {
              var12 = var12 >> -ArchiveAndInterfaceSupport.field_c[var13];
            }
            var10 = (GameScreen.field_f[var13] == 0) ? var6 : var7;
            var12 = var12 & ValidatedTextField.field_jb[var13];
            var10 = var10 & ValidatedTextField.field_jb[var13];
            if (0 != (var12 ^ var10)) {
              var11 = 1;
            }
            if (var11 != 0) {
              var5 = GameScreen.field_f[var13] * 4 + 8 * var4;
              AchievementAndSavedProgressSupport.field_d[var5 + 0] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var5 + 0], SavedProgressAndConnectionStatus.bitwiseAnd(255, var12));
              AchievementAndSavedProgressSupport.field_d[var5 + 1] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var5 + 1], SavedProgressAndConnectionStatus.bitwiseAnd(SavedProgressAndConnectionStatus.bitwiseAnd(var12, 65280), 65479) >> 8);
              AchievementAndSavedProgressSupport.field_d[var5 + 2] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var5 + 2], SavedProgressAndConnectionStatus.bitwiseAnd(16744105, SavedProgressAndConnectionStatus.bitwiseAnd(16711680, var12)) >> 16);
              AchievementAndSavedProgressSupport.field_d[3 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[3 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(SavedProgressAndConnectionStatus.bitwiseAnd(-16777216, var12) >> 24, 255));
            }
            var11 = 0;
          }
          var11 = 0;
          var5 = 24;
          var6 = AchievementAndSavedProgressSupport.field_d[var5] + ((AchievementAndSavedProgressSupport.field_d[var5 + 1] << 8) + ((AchievementAndSavedProgressSupport.field_d[var5 + 2] << 16) + (AchievementAndSavedProgressSupport.field_d[3 + var5] << 24)));
          if (!ReflectionCheckRequest.field_x) {
            var12 = GzipDecoder.field_c[var4];
            if (ProxyAuthenticationRequiredException.field_a[var4] < 0) {
              var12 = var12 >> -ProxyAuthenticationRequiredException.field_a[var4];
            } else {
              var12 = var12 << ProxyAuthenticationRequiredException.field_a[var4];
            }
            var10 = var6;
            var12 = RasterBuffer.field_b[var4] & var12;
            var10 = RasterBuffer.field_b[var4] & var10;
            if ((var12 ^ var10) != 0) {
              var11 = 1;
            }
            if (var11 != 0) {
              var5 = 4 * RasterBuffer.field_a[var4] + 24;
              AchievementAndSavedProgressSupport.field_d[0 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[0 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(var12, 255));
              AchievementAndSavedProgressSupport.field_d[1 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[1 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(65506, SavedProgressAndConnectionStatus.bitwiseAnd(65280, var12)) >> 8);
              AchievementAndSavedProgressSupport.field_d[2 + var5] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[2 + var5], SavedProgressAndConnectionStatus.bitwiseAnd(SavedProgressAndConnectionStatus.bitwiseAnd(var12 >> 16, 255), 255));
              AchievementAndSavedProgressSupport.field_d[var5 + 3] = (byte)TowerProjectionAndSpriteState.bitwiseOr((int) AchievementAndSavedProgressSupport.field_d[var5 + 3], SavedProgressAndConnectionStatus.bitwiseAnd(255, SavedProgressAndConnectionStatus.bitwiseAnd(-16777216, var12) >> 24));
            }
            var11 = 0;
          }
          if (param2 &&
            !PasswordValidator.field_p &&
            !GameClientBase.isOfflineMode(-113)) {
            LevelProgressAndHelpState.field_b.addLast(new SavedGameUpdate(AchievementAndSavedProgressSupport.field_d), -50);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "oi.J(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void configureNoticeTextColors(int param0, int param1, boolean param2, int param3) {
        if (!param2) {
          DirectByteStorage.saveCurrentTowerProgress(true, true, true);
        }
        AccountInputValue.field_f = param1;
        HuffmanAndNoticeSupport.field_d = param0;
        TextLayout.field_f = param3;
    }

    final static int findCollisionBandForRow(byte param0, int param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int[][][] var3 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_4_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_17_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4Lifetime1;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = TowerSceneRenderer.field_j[0];
          if (param1 == var2_int) {
            stackIn_4_0 = 0;
            return stackIn_4_0;
          }
          var3 = IsaacPacketBuffer.field_v;
          var4 = -1;
          var4Lifetime1 = 0;
          if (param0 >= -31) {
            DirectByteStorage.findCollisionBandForRow((byte) 8, -19);
          }
          while (var4Lifetime1 <= 2) {
            var7 = var3[var4Lifetime1][0][3];
            var6 = var3[var4Lifetime1][0][2];
            for (var5 = var6; var5 <= var7; var5++) {
              if (~param1 == ~var5) {
                stackIn_13_0 = var4Lifetime1;
                return stackIn_13_0;
              }
            }
            var4Lifetime1++;
          }
          stackIn_17_0 = -1;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "oi.G(" + param0 + ',' + param1 + ')');
        }
    }

    final void setBytes(int param0, byte[] param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param1.length);
          this.buffer.position(0);
          this.buffer.put(param1);
          if (param0 != 50) {
            DirectByteStorage.resetStaticState(-112);
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "oi.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_h = null;
        if (param0 != 10166) {
          field_g = true;
        }
    }

    DirectByteStorage() {
    }

    static {
        field_h = "Score: ";
        field_g = false;
    }
}
