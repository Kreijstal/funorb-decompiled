/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingDialogAndSpriteEffects {
    static IndexedSprite[] field_d;
    static volatile boolean field_a;
    static Sprite field_b;
    static Sprite[][][] field_c;

    final static void drawSpriteWithHorizontalAlphaGradient(int param0, int param1, int param2, int param3, Sprite param4, int param5) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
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
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        var20 = TorChallenge.field_F ? 1 : 0;
        try {
          var6_int = (-param0 + param3 << 8) / param4.fullWidth;
          param1 = param1 + param4.offsetY;
          param2 = param2 + param4.offsetX;
          var7 = (param0 << 8) + param4.offsetX * var6_int;
          var8 = param1 * SoftwareRasterizer.width + param2;
          var9 = 0;
          var10 = param4.storedHeight;
          var11 = param4.storedWidth;
          var12 = -var11 + SoftwareRasterizer.width;
          if (param1 < SoftwareRasterizer.field_k) {
            var14 = SoftwareRasterizer.field_k - param1;
            var9 = var9 + var11 * var14;
            var8 = var8 + SoftwareRasterizer.width * var14;
            param1 = SoftwareRasterizer.field_k;
            var10 = var10 - var14;
          }
          var13 = 0;
          if (param2 < SoftwareRasterizer.field_a) {
            var14Lifetime1 = -param2 + SoftwareRasterizer.field_a;
            var11 = var11 - var14Lifetime1;
            param2 = SoftwareRasterizer.field_a;
            var7 = var7 + var14Lifetime1 * var6_int;
            var9 = var9 + var14Lifetime1;
            var12 = var12 + var14Lifetime1;
            var13 = var13 + var14Lifetime1;
            var8 = var8 + var14Lifetime1;
          }
          if (SoftwareRasterizer.field_l < param1 + var10) {
            var10 = var10 - (-SoftwareRasterizer.field_l + param1 + var10);
          }
          if (SoftwareRasterizer.field_c < param2 + var11) {
            var14Lifetime2 = -SoftwareRasterizer.field_c + (param2 + var11);
            var11 = var11 - var14Lifetime2;
            var13 = var13 + var14Lifetime2;
            var12 = var12 + var14Lifetime2;
          }
          if (param5 < 51) {
            field_d = (IndexedSprite[]) null;
          }
          if (var11 > 0 &&
            var10 > 0) {
            for (param1 = -var10; param1 < 0; param1++) {
              var14Lifetime3 = var7;
              for (param2 = -var11; param2 < 0; param2++) {
                var15 = var14Lifetime3 >> 8;
                var14Lifetime3 = var14Lifetime3 + var6_int;
                var16 = 256 - var15;
                if (var15 >= 0) {
                  incrementValue$0 = var9;
                  var9++;
                  var17 = param4.pixels[incrementValue$0];
                  if (var17 != 0) {
                    if (255 >= var15) {
                      var18 = SoftwareRasterizer.pixels[var8];
                      var19 = var15 * (16711935 & var17) + var16 * (var18 & 16711935) >> 8 & 16711935;
                      SoftwareRasterizer.pixels[var8] = var19 + SavedProgressAndConnectionStatus.bitwiseAnd(var16 * SavedProgressAndConnectionStatus.bitwiseAnd(65280, var18) + var15 * SavedProgressAndConnectionStatus.bitwiseAnd(65280, var17) >> 8, 65280);
                    } else {
                      SoftwareRasterizer.pixels[var8] = var17;
                    }
                  }
                  var8++;
                } else {
                  var8++;
                  var9++;
                }
              }
              var9 = var9 + var13;
              var8 = var8 + var12;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_34_0 = var6;
          stackIn_34_1 = new StringBuilder().append("c.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          Sprite var2 = (Sprite) null;
          LoadingDialogAndSpriteEffects.drawSpriteWithHorizontalAlphaGradient(93, -47, -27, 44, (Sprite) null, 19);
        }
        field_b = null;
        field_c = (Sprite[][][]) null;
        field_d = null;
    }

    final static int floorDivideByPositiveDivisor(int param0, int param1, int param2) {
        if (param1 != 1067751487) {
          field_b = (Sprite) null;
        }
        int var3 = param2 >>> 31;
        return -var3 + (param2 + var3) / param0;
    }

    final static void refreshLevelUnlockFlags(int param0) {
        int var4 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var5 = 0;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var1_int = 5;
          if (!GameClientBase.isOfflineMode(-88)) {
            stackIn_7_0 = (UiComponent.field_o <= 0) ? 1 : 0;
          } else {
            stackIn_7_0 = 1;
          }
          var2 = stackIn_7_0;
          for (var3 = 0; var3 < 3; var3++) {
            IsaacPacketBuffer.field_s[var3][0] = true;
          }
          var3Lifetime1 = 0;
          if (param0 < 86) {
            field_a = true;
          }
          while (var3Lifetime1 < 6) {
            for (var4 = 0; var4 < var1_int; var4++) {
              if ((var2 == 0 ||
                var3Lifetime1 <= 1) &&
                (1 << var3Lifetime1 & GameProgressAndPlayerNameSupport.field_d[OverlayLayoutState.field_b][SecondaryNodeDeque.field_h]) <= 0) {
              }
            }
            if (var3Lifetime1 != 5) {
              if ((1 << var3Lifetime1 & QuickChatFieldType.field_b[OverlayLayoutState.field_b]) <= 0) {
                IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][1 + var3Lifetime1] = false;
              } else {
                IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][1 + var3Lifetime1] = true;
              }
              if (var2 != 0 &&
                var3Lifetime1 > 0) {
                IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][1 + var3Lifetime1] = false;
              }
              if (AccountAndRankingSupport.field_h) {
                IsaacPacketBuffer.field_s[OverlayLayoutState.field_b][var3Lifetime1 + 1] = true;
              }
            }
            var3Lifetime1++;
          }
          for (var3Lifetime2 = 0; var3Lifetime2 < 6; var3Lifetime2++) {
            DequeWidgetContainer.field_I[var3Lifetime2] = false;
            if (var2 != 0 &&
              1 < var3Lifetime2) {
              DequeWidgetContainer.field_I[var3Lifetime2] = true;
            }
            if (PasswordValidator.field_p &&
              AccountAndRankingSupport.field_h) {
              LoginAndClientSupport.field_d = LoginAndClientSupport.field_d + 64;
              GameProgressAndPlayerNameSupport.field_a = GameProgressAndPlayerNameSupport.field_a + 128;
              DequeWidgetContainer.field_I[var3Lifetime2] = false;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "c.G(" + param0 + ')');
        }
    }

    final static void sleepMillis(int param0, long param1) {
        if (param1 <= 0L) {
          return;
        }
        if (param1 % 10L != 0L) {
          RandomAccessCacheFile.sleepIgnoringInterrupts(123, param1);
        } else {
          RandomAccessCacheFile.sleepIgnoringInterrupts(117, -1L + param1);
          RandomAccessCacheFile.sleepIgnoringInterrupts(125, 1L);
        }
        int var3 = 70 % ((param0 + 35) / 61);
    }

    final static void drawDialogLayers(boolean param0, boolean param1) {
        LoginCredentials.field_b.drawAllLayers(0, 0, 0);
        if (param1) {
          field_b = (Sprite) null;
        }
    }

    final static void showLoadingProgressDialog(String param0, int param1, boolean param2, float param3) {
        try {
          if (null == ArchiveSourceManager.field_k) {
            ArchiveSourceManager.field_k = new ProgressDialog(LoginCredentials.field_b, SavedProgressAndConnectionStatus.field_a);
            LoginCredentials.field_b.showDialog((byte) 86, (UiComponent) (ArchiveSourceManager.field_k));
          }
          ArchiveSourceManager.field_k.setProgress(param2, param0, param3, false);
          SoftwareRasterizer.clearRaster();
          int var4_int = -58 / ((-64 - param1) / 51);
          LoadingDialogAndSpriteEffects.drawDialogLayers(true, false);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "c.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_a = true;
        field_c = new Sprite[20][3][];
    }
}
