/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteDecodeAndPreviewSupport {
    static Sprite field_a;
    static FullscreenNoticeType field_b;
    static boolean[][] field_c;
    static int field_d;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_b = null;
        if (param0 < 24) {
          SpriteDecodeAndPreviewSupport.isFirstReflectionCheckReady(57);
          field_c = (boolean[][]) null;
          return;
        }
        field_c = (boolean[][]) null;
    }

    final static Sprite[] buildDecodedRgbOrArgbSprites(boolean param0) {
        Sprite[] var1;
        int var2;
        int var3;
        int var6_int;
        int var8;
        int[] var9;
        byte[] var26;
        int[] var27;
        int[] var6;
        int var7;
        int[] var13;
        int[] var16;
        byte[] var28;
        byte[] var29;
        int[] var30;
        byte[] var31;
        var8 = TorChallenge.field_F ? 1 : 0;
        if (param0) {
          var1 = new Sprite[OfflineSessionAndSaveSupport.field_b];
          for (var2 = 0; OfflineSessionAndSaveSupport.field_b > var2; var2++) {
            var3 = TextLayout.field_e[var2] * MusicPatchPcmStream.field_r[var2];
            var26 = NineSliceFrame.field_a[var2];
            if (!PreviewAndSpriteDecodeState.field_c[var2]) {
              var9 = new int[var3];
              var27 = var9;
              for (var6_int = 0; var3 > var6_int; var6_int++) {
                var9[var6_int] = WhirlpoolHasher.field_m[SavedProgressAndConnectionStatus.bitwiseAnd((int) var26[var6_int], 255)];
              }
              var1[var2] = new Sprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[var2], ImageProducerRasterBuffer.field_t[var2], MusicPatchPcmStream.field_r[var2], TextLayout.field_e[var2], var27);
            } else {
              var28 = MatchingFieldValidator.field_t[var2];
              var16 = new int[var3];
              var13 = var16;
              var6 = var13;
              for (var7 = 0; var3 > var7; var7++) {
                var6[var7] = TowerProjectionAndSpriteState.bitwiseOr(SavedProgressAndConnectionStatus.bitwiseAnd(255, (int) var28[var7]) << 24, WhirlpoolHasher.field_m[SavedProgressAndConnectionStatus.bitwiseAnd(255, (int) var26[var7])]);
              }
              var1[var2] = (Sprite) ((Object) new ArgbSprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[var2], ImageProducerRasterBuffer.field_t[var2], MusicPatchPcmStream.field_r[var2], TextLayout.field_e[var2], var16));
            }
          }
        } else {
          field_c = (boolean[][]) null;
          var1 = new Sprite[OfflineSessionAndSaveSupport.field_b];
          for (var2 = 0; OfflineSessionAndSaveSupport.field_b > var2; var2++) {
            var3 = TextLayout.field_e[var2] * MusicPatchPcmStream.field_r[var2];
            var29 = NineSliceFrame.field_a[var2];
            if (!PreviewAndSpriteDecodeState.field_c[var2]) {
              var9 = new int[var3];
              var30 = var9;
              for (var6_int = 0; var3 > var6_int; var6_int++) {
                var9[var6_int] = WhirlpoolHasher.field_m[SavedProgressAndConnectionStatus.bitwiseAnd((int) var29[var6_int], 255)];
              }
              var1[var2] = new Sprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[var2], ImageProducerRasterBuffer.field_t[var2], MusicPatchPcmStream.field_r[var2], TextLayout.field_e[var2], var30);
            } else {
              var31 = MatchingFieldValidator.field_t[var2];
              var16 = new int[var3];
              var13 = var16;
              var6 = var13;
              for (var7 = 0; var3 > var7; var7++) {
                var6[var7] = TowerProjectionAndSpriteState.bitwiseOr(SavedProgressAndConnectionStatus.bitwiseAnd(255, (int) var31[var7]) << 24, WhirlpoolHasher.field_m[SavedProgressAndConnectionStatus.bitwiseAnd(255, (int) var29[var7])]);
              }
              var1[var2] = (Sprite) ((Object) new ArgbSprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[var2], ImageProducerRasterBuffer.field_t[var2], MusicPatchPcmStream.field_r[var2], TextLayout.field_e[var2], var16));
            }
          }
        }
        TowerProjectionAndSpriteState.clearDecodedSpriteData(0);
        return var1;
    }

    final static boolean isFirstReflectionCheckReady(int param0) {
        int var2 = 0;
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          var4 = (ReflectionCheckRequest) (BenefitsAndVictoryAssets.field_d.first((byte) -66));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          for (var2 = 0; var1.field_p > var2; var2++) {
            if (null != var4.field_j[var2] &&
              var4.field_j[var2].status == 0) {
              return false;
            }
            if (null != var4.field_q[var2] &&
              var4.field_q[var2].status == 0) {
              return false;
            }
          }
          if (param0 != -1) {
            field_a = (Sprite) null;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1_ref), "de.D(" + param0 + ')');
        }
    }

    final static void syncCharacterPreviewAnimation(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        boolean[] var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        int var8Lifetime1;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          var1_int = FullscreenStatusDialog.field_hb.length;
          if (TextFieldValidator.field_j >= var1_int) {
            return;
          }
          var2 = TowerSceneRenderer.field_k[TextFieldValidator.field_j];
          if (!var2[LoginAndHighscoreState.field_c]) {
            return;
          }
          var3 = FullscreenStatusDialog.field_hb[TextFieldValidator.field_j];
          var4 = AsyncUrlDownload.field_l[TextFieldValidator.field_j];
          var5 = 200;
          var6 = var4 * var5;
          if (param0 != -131073) {
            return;
          }
          var7 = var3 * var6;
          var8 = AccountServiceResult.field_k % var7 / var6;
          LevelSelectionAndSoundState.field_j = -var8 + LoginAndHighscoreState.field_c;
          if (LevelSelectionAndSoundState.field_j < 0) {
            LevelSelectionAndSoundState.field_j = LevelSelectionAndSoundState.field_j + var3;
          }
          var10 = 0;
          var8Lifetime1 = var10;
          while (3 > var10) {
            if (ResourceArchive.field_n[var10] != null) {
              ResourceArchive.field_n[var10].field_kb = 0;
            }
            var10++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "de.B(" + param0 + ')');
        }
    }

    final static boolean tryLoadAllArchiveGroups(int param0, ResourceArchive param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 64 % ((-52 - param0) / 32);
          stackIn_1_0 = param1.tryLoadAllGroups((byte) 79);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("de.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static int approximateSquareRootFixed8(int param0, int param1) {
        int var2;
        int var3;
        var3 = TorChallenge.field_F ? 1 : 0;
        if (param0 >= 100) {
          if (param1 == 0) {
            return 0;
          }
          if (param1 < 0) {
            throw new IllegalArgumentException("");
          }
          if (32768 > param1) {
            if (param1 < 128) {
              if (param1 < 8) {
                if (param1 < 2) {
                  return 256;
                }
                var2 = 7;
              } else {
                var2 = (param1 >= 32) ? 5 : 6;
              }
            } else {
              if (2048 <= param1) {
                var2 = (param1 >= 8192) ? 1 : 2;
              } else {
                var2 = (param1 < 512) ? 4 : 3;
              }
            }
            param1 = param1 << (var2 << 1);
            return ImageProducerRasterBuffer.field_p[param1 - 32768] >> var2;
          }
          if (param1 < 131072) {
            return ImageProducerRasterBuffer.field_p[-32768 + param1];
          }
          if (param1 >= 33554432) {
            if (param1 >= 536870912) {
              var2 = 7;
            } else {
              if (param1 >= 134217728) {
                var2 = 6;
              } else {
                var2 = 5;
              }
            }
          } else {
            if (2097152 > param1) {
              if (param1 < 524288) {
                var2 = 1;
              } else {
                var2 = 2;
              }
            } else {
              if (param1 >= 8388608) {
                var2 = 4;
              } else {
                var2 = 3;
              }
            }
          }
        } else {
          SpriteDecodeAndPreviewSupport.isFirstReflectionCheckReady(-50);
          if (param1 == 0) {
            return 0;
          }
          if (param1 < 0) {
            throw new IllegalArgumentException("");
          }
          if (32768 > param1) {
            if (param1 < 128) {
              if (param1 < 8) {
                if (param1 < 2) {
                  return 256;
                }
                var2 = 7;
              } else {
                if (param1 < 32) {
                  var2 = 6;
                } else {
                  var2 = 5;
                }
              }
            } else {
              if (2048 <= param1) {
                if (param1 < 8192) {
                  var2 = 2;
                } else {
                  var2 = 1;
                }
              } else {
                if (param1 < 512) {
                  var2 = 4;
                } else {
                  var2 = 3;
                }
              }
            }
            param1 = param1 << (var2 << 1);
            return ImageProducerRasterBuffer.field_p[param1 - 32768] >> var2;
          }
          if (param1 < 131072) {
            return ImageProducerRasterBuffer.field_p[-32768 + param1];
          }
          if (param1 >= 33554432) {
            if (param1 >= 536870912) {
              var2 = 7;
            } else {
              if (param1 < 134217728) {
                var2 = 5;
                param1 = param1 >> (var2 << 1);
                return ImageProducerRasterBuffer.field_p[param1 - 32768] << var2;
              }
              var2 = 6;
            }
          } else {
            if (2097152 > param1) {
              if (param1 >= 524288) {
                var2 = 2;
              } else {
                var2 = 1;
              }
            } else {
              if (param1 < 8388608) {
                var2 = 3;
              } else {
                var2 = 4;
              }
            }
          }
        }
        param1 = param1 >> (var2 << 1);
        return ImageProducerRasterBuffer.field_p[param1 - 32768] << var2;
    }

    static {
        field_a = null;
        field_c = new boolean[][]{new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, true}, new boolean[]{true, true, false}, new boolean[]{false, false, false}, new boolean[]{false, false, false}, new boolean[]{false}, new boolean[]{false}};
        field_b = new FullscreenNoticeType();
        field_d = 0;
    }
}
