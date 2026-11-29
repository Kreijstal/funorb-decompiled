/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static MenuSelectionInput field_c;
    static Sprite field_b;
    static boolean[][][] field_a;
    static int field_d;
    static int field_f;
    static int field_e;

    abstract void setBytes(int param0, byte[] param1);

    final static byte[] extractBytes(byte param0, boolean param1, Object param2) {
        byte[] var3 = null;
        int var3_int = 0;
        RuntimeException var3_ref = null;
        ByteStorage var4 = null;
        Object stackIn_2_0 = null;
        byte[] stackIn_7_0 = null;
        byte[] stackIn_9_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == null) {
            stackIn_2_0 = null;
            return (byte[]) (stackIn_2_0);
          }
          if (param2 instanceof byte[]) {
            var3 = (byte[]) (param2);
            if (param1) {
              stackIn_9_0 = StripedProgressWidget.copyBytes(var3, -43);
              return stackIn_9_0;
            }
            stackIn_7_0 = var3;
            return stackIn_7_0;
          }
          if (!(param2 instanceof ByteStorage)) {
            var3_int = -55 / ((65 - param0) / 60);
            throw new IllegalArgumentException();
          }
          var4 = (ByteStorage) (param2);
          stackIn_13_0 = var4.getBytes(2);
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("of.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static TooltipAndWidgetTheme getDefaultWidgetTheme(int param0) {
        if (BenefitsAndVictoryAssets.field_f == null) {
          BenefitsAndVictoryAssets.field_f = new TooltipAndWidgetTheme();
          BenefitsAndVictoryAssets.field_f.buildDefaultWidgetStyles(RasterBuffer.field_g, -22373);
          BenefitsAndVictoryAssets.field_f.field_e = 7697781;
          BenefitsAndVictoryAssets.field_f.field_r = 5;
          BenefitsAndVictoryAssets.field_f.field_o = 4;
          BenefitsAndVictoryAssets.field_f.field_h = 0;
          BenefitsAndVictoryAssets.field_f.field_t = GameApplet.field_f;
          BenefitsAndVictoryAssets.field_f.field_k = 6;
          BenefitsAndVictoryAssets.field_f.field_n = 14;
          BenefitsAndVictoryAssets.field_f.field_p = 2763306;
        }
        int var1 = 24 % ((52 - param0) / 61);
        return BenefitsAndVictoryAssets.field_f;
    }

    public static void clearHudAndSelectionReferences(int param0) {
        field_c = null;
        field_b = null;
        field_a = (boolean[][][]) null;
        if (param0 != 8727) {
          ByteStorage.drawTowerHud(85, -111, (byte) -85, true, -34);
        }
    }

    final static void drawTowerHud(int param0, int param1, byte param2, boolean param3, int param4) {
        int stackIn_17_0 = 0;
        int[][] stackIn_82_0;
        int stackIn_82_1;
        int stackIn_82_2;
        int stackIn_82_3;
        boolean stackIn_83_4;
        int[][] stackIn_101_0;
        int stackIn_101_1;
        int stackIn_101_2;
        int stackIn_101_3;
        boolean stackIn_102_4;
        int[][] stackIn_118_0;
        int stackIn_118_1;
        int stackIn_118_2;
        int stackIn_118_3;
        boolean stackIn_119_4;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        LevelEntity var19 = null;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        String var29 = null;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        int var10Lifetime4;
        int var10Lifetime5;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var11Lifetime4;
        int var11Lifetime5;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        int var12Lifetime4;
        int var12Lifetime5;
        int var13Lifetime1;
        int var13Lifetime2;
        int var13Lifetime3;
        int var18Lifetime1;
        int var20Lifetime1;
        int var20Lifetime2;
        int var20Lifetime3;
        int var20Lifetime4;
        int var20Lifetime5;
        int var20Lifetime6;
        int var21Lifetime1;
        int var21Lifetime2;
        int var22Lifetime1;
        int var22Lifetime2;
        int var23Lifetime1;
        int var24Lifetime1;
        int var25Lifetime1;
        int var26Lifetime1;
        int var27Lifetime1;
        int var13Lifetime4;
        int var21Lifetime3;
        int var22Lifetime3;
        int var24Lifetime2;
        int var24Lifetime3;
        int var10Lifetime3Lifetime1;
        int var11Lifetime3Lifetime1;
        int var12Lifetime1Lifetime1;
        int var12Lifetime3Lifetime1;
        int var20Lifetime1Lifetime1;
        int var20Lifetime2Lifetime1;
        int var21Lifetime2Lifetime1;
        int var22Lifetime1Lifetime1;
        int var22Lifetime2Lifetime1;
        var28 = TorChallenge.field_F ? 1 : 0;
        try {
          var5_int = ReflectionCheckRequest.field_x ? 1 : 0;
          var6 = DefaultTextWidgetRenderer.field_o;
          var7 = PcmOutputWorker.activeScreenId;
          if (var5_int != 0) {
            if (-1 != var6) {
              if (var6 != 13) {
                if (var6 == 1 &&
                  var7 == -1) {
                  stackIn_17_0 = 1;
                } else {
                  if (var6 == 1) {
                    stackIn_17_0 = (var7 == 13) ? 1 : 0;
                  } else {
                    stackIn_17_0 = 0;
                  }
                }
              } else {
                stackIn_17_0 = 1;
              }
            } else {
              stackIn_17_0 = 1;
            }
          } else {
            stackIn_17_0 = 0;
          }
          var8 = stackIn_17_0;
          if (var8 != 0) {
            SoftwareRasterizer.saveClip(ArchiveRequest.field_w);
            SoftwareRasterizer.intersectClip(0, 0, 320, 240);
          }
          SpriteRasterEffects.drawAdditiveWithShiftIntensity(param0, param1, 1, 7, 6, ResourceArchive.field_o[0]);
          if (var8 != 0) {
            SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
          }
          SpriteRasterEffects.drawAdditiveWithShiftIntensity(param0, param1 + (479 - ResourceArchive.field_o[1].fullHeight), 1, 7, 6, ResourceArchive.field_o[1]);
          DraggableWidgetContainer.field_N.drawTransparent(param0, param1);
          if (param2 < 32) {
            return;
          }
          boolean decompiledFrameRemainder1 = true;
          var10 = 5 + FullscreenStatusDialog.field_db[0];
          var11 = FullscreenStatusDialog.field_db[1] + 5;
          var12 = (-8 + FullscreenStatusDialog.field_db[2]) / 5;
          var14 = 0;
          var15 = 0;
          var16 = -1;
          var17 = 0;
          var18 = 24;
          if (param3 && (param4 == 0 ||
            param4 == 2)) {
            for (var20 = 0; var20 < 5; var20++) {
              if (0 < (1 << var20 & EmailValidationError.field_a)) {
                var19 = TowerEntityAndLevelState.field_g[AssetAndAccountSupport.field_d[var20]];
                if (!ProgressMessageDialog.field_pb[-(TowerEntityAndLevelState.field_e * 5) + var19.variant] &&
                  var15 == 0) {
                  var17 = var19.field_D;
                  var16 = var20;
                  var15 = 1;
                }
                var14++;
              }
            }
            decompiledFrameRemainder1 = false;
          }
          else {
            if (!param3) {
              var14 = AccountServiceResult.field_k % 300;
              var14 = var14 / 50;
              var17 = AccountServiceResult.field_k % 50;
              var15 = 1;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (param3 && (param4 == 0 ||
            param4 == 2)) {
            for (var20Lifetime1 = 0; var20Lifetime1 < 5; var20Lifetime1++) {
              if ((EmailValidationError.field_a & 1 << var20Lifetime1) > 0) {
                if (var15 != 0 &&
                  var16 == var20Lifetime1) {
                  MusicPatchNode.field_j.drawBlendedTowardColor(var10 + param0, param1 + var11, -(5 * var17) + 255, 16777215);
                } else {
                  MusicPatchNode.field_j.drawTransparent(param0 + var10, param1 + var11);
                }
              }
              var10 = var10 + var12;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (!param3) {
              for (var20Lifetime1Lifetime1 = 0; var20Lifetime1Lifetime1 < var14 - 1; var20Lifetime1Lifetime1++) {
                MusicPatchNode.field_j.drawTransparent(var10 + param0, var11 + param1);
                var10 = var10 + var12;
              }
              if (var15 != 0 &&
                0 < var14) {
                MusicPatchNode.field_j.drawBlendedTowardColor(var10 + param0, var11 + param1, 255 - 5 * var17, 16777215);
              } else {
                if (var14 > 0) {
                  MusicPatchNode.field_j.drawTransparent(param0 + var10, param1 + var11);
                }
              }
            }
          }
          if (0 == param4 ||
            param4 == 1) {
            var20Lifetime2 = 0;
            var21 = 0;
            var22 = 0;
            var23 = -1;
            if (param3) {
              var21Lifetime3 = BufferedSocket.field_p.field_d;
              var20Lifetime2Lifetime1 = BufferedSocket.field_p.field_db;
              var22Lifetime3 = CollectedSealAndAchievementState.countCollectedSeals(255);
              if (DualLinkNodeDeque.field_i > 0) {
                var23 = 255 * DualLinkNodeDeque.field_i / 50;
              }
            } else {
              var21Lifetime3 = 5;
              var20Lifetime2Lifetime1 = AccountServiceResult.field_k % 250 / 50;
              var22Lifetime3 = AccountServiceResult.field_k % 300 / 50;
              var20Lifetime2Lifetime1 = var21Lifetime3 - var20Lifetime2Lifetime1;
            }
            var10Lifetime1 = 10 + GameSocketAndScoreSupport.field_b[0];
            var11Lifetime1 = 10 + GameSocketAndScoreSupport.field_b[1];
            var12Lifetime1 = (-8 + GameSocketAndScoreSupport.field_b[2] - 20) / 9;
            var10Lifetime1 = var10Lifetime1 + (-(9 * var12Lifetime1) + (-28 + GameSocketAndScoreSupport.field_b[2])) / 2;
            var13 = GameSocketAndScoreSupport.field_b[3] - 20;
            for (var24 = 0; var24 < var20Lifetime2Lifetime1; var24++) {
              if (FullscreenFocusCanvas.field_b.length > var24) {
                if (0 < var23 &&
                  var24 >= MenuAndAccountSupport.field_d) {
                  HealthIconAndSpriteBuffers.field_d[0].drawBlendedTowardColor(var10Lifetime1 + param0, param1 + var11Lifetime1, var23, 16777215);
                } else {
                  HealthIconAndSpriteBuffers.field_d[0].drawTransparent(var10Lifetime1 + param0, var11Lifetime1 + param1);
                }
                stackIn_82_0 = FullscreenFocusCanvas.field_b[var24];
                stackIn_82_1 = var11Lifetime1 + param1;
                stackIn_82_2 = HealthIconAndSpriteBuffers.field_d[0].fullHeight;
                stackIn_82_3 = 4;
                stackIn_83_4 = (0 == SpriteDecodeAndPreviewSupport.field_d % 8);
                AchievementSubmission.drawRadialGlowParticles(stackIn_82_0, stackIn_82_1, stackIn_82_2, stackIn_82_3, stackIn_83_4, 4, -1012815519, HealthIconAndSpriteBuffers.field_d[0].fullWidth, param0 + var10Lifetime1, 2);
                var10Lifetime1 = var10Lifetime1 + (1 + var12Lifetime1);
                continue;
              }
              break;
            }
            for (var24Lifetime2 = var20Lifetime2Lifetime1; var21Lifetime3 > var24Lifetime2; var24Lifetime2++) {
              if (FullscreenFocusCanvas.field_b.length > var24Lifetime2) {
                HealthIconAndSpriteBuffers.field_d[2].drawTransparent(param0 + var10Lifetime1, param1 + var11Lifetime1);
                var10Lifetime1 = var10Lifetime1 + (1 + var12Lifetime1);
                continue;
              }
              break;
            }
            var24Lifetime3 = 5 - var22Lifetime3 % 5;
            var13Lifetime4 = HealthIconAndSpriteBuffers.field_d[0].fullHeight;
            var12Lifetime1Lifetime1 = HealthIconAndSpriteBuffers.field_d[0].fullWidth;
            if (var22Lifetime3 % 5 > 0) {
              HealthIconAndSpriteBuffers.field_d[0].drawDownscaledAreaAveraged(-var12Lifetime1Lifetime1 + (-10 + GameSocketAndScoreSupport.field_b[2] + (GameSocketAndScoreSupport.field_b[0] - (-param0 - var24Lifetime3))), var24Lifetime3 + (var11Lifetime1 + param1), -(2 * var24Lifetime3) + var12Lifetime1Lifetime1, -(var24Lifetime3 * 2) + var13Lifetime4);
            }
          }
          if (param4 == 2 &&
            ShortValueRequest.field_l > 0) {
            var11Lifetime2 = IsaacRandom.field_i[1] + 4 - (TourAndOverlayState.field_a[1].fullWidth >> 2);
            var12Lifetime2 = IsaacRandom.field_i[2];
            var10Lifetime2 = -(TourAndOverlayState.field_a[1].fullWidth >> 2) + IsaacRandom.field_i[0] + 1;
            for (var20Lifetime3 = 0; 10 > var20Lifetime3; var20Lifetime3++) {
              if (NetworkArchiveRequest.field_B <= var20Lifetime3) {
                TourAndOverlayState.field_a[2].drawTransparent(var10Lifetime2, var11Lifetime2);
              } else {
                TourAndOverlayState.field_a[1].drawTransparent(var10Lifetime2, var11Lifetime2);
                stackIn_101_0 = TowerProjectionAndSpriteState.field_f[var20Lifetime3];
                stackIn_101_1 = (TourAndOverlayState.field_a[1].fullWidth >> 2) + var11Lifetime2;
                stackIn_101_2 = TourAndOverlayState.field_a[1].fullHeight >> 1;
                stackIn_101_3 = 4;
                stackIn_102_4 = (0 == SpriteDecodeAndPreviewSupport.field_d % 8);
                AchievementSubmission.drawRadialGlowParticles(stackIn_101_0, stackIn_101_1, stackIn_101_2, stackIn_101_3, stackIn_102_4, 4, -1012815519, TourAndOverlayState.field_a[1].fullWidth >> 1, var10Lifetime2 + (TourAndOverlayState.field_a[1].fullWidth >> 2), 2);
              }
              var10Lifetime2 = var10Lifetime2 + (TourAndOverlayState.field_a[1].storedWidth + 1);
            }
          }
          if (1 == param4) {
            var11Lifetime3 = 6 + ArchiveSourceManager.field_a[1];
            var20Lifetime4 = 8;
            var10Lifetime3 = ArchiveSourceManager.field_a[0] + 7;
            if (null != LevelSelectionAndSoundState.field_f) {
              MenuSelectionInput.field_h[TowerAndBossState.field_e].drawTransparent(var10Lifetime3, var11Lifetime3);
            }
            var11Lifetime3Lifetime1 = ArchiveSourceManager.field_a[1] + (ArchiveSourceManager.field_a[3] - HealthIconAndSpriteBuffers.field_d[1].fullHeight >> 1);
            var10Lifetime3Lifetime1 = ArchiveSourceManager.field_a[0] - (-10 - MenuSelectionInput.field_h[TowerAndBossState.field_e].fullWidth);
            var13Lifetime1 = ArchiveSourceManager.field_a[3];
            var12Lifetime3 = -MenuSelectionInput.field_h[TowerAndBossState.field_e].fullWidth + (ArchiveSourceManager.field_a[2] - 20 - var20Lifetime4 + 1);
            var21Lifetime1 = var12Lifetime3 / var20Lifetime4;
            var22Lifetime1 = (-(var21Lifetime1 * var20Lifetime4) + var12Lifetime3) / 2 + var10Lifetime3Lifetime1;
            var12Lifetime3Lifetime1 = var21Lifetime1 * var20Lifetime4;
            var23Lifetime1 = 0;
            var24Lifetime1 = 0;
            if (LevelSelectionAndSoundState.field_f != null) {
              var23Lifetime1 = LevelSelectionAndSoundState.field_f.field_db;
              var24Lifetime1 = LevelSelectionAndSoundState.field_f.field_d;
              if (var23Lifetime1 <= 0) {
                var23Lifetime1 = 0;
              }
            }
            var25 = var10Lifetime3Lifetime1;
            SoftwareRasterizer.saveClip(ArchiveRequest.field_w);
            var26 = var22Lifetime1 + (var20Lifetime4 - 1 + var12Lifetime3Lifetime1) * var23Lifetime1 / var24Lifetime1;
            SoftwareRasterizer.intersectClip(var25, var11Lifetime3Lifetime1, var26, var11Lifetime3Lifetime1 + var13Lifetime1);
            for (var27 = 0; var27 < var20Lifetime4; var27++) {
              HealthIconAndSpriteBuffers.field_d[1].drawTransparent(var22Lifetime1, var11Lifetime3Lifetime1);
              stackIn_118_0 = FullscreenFocusCanvas.field_b[var27];
              stackIn_118_1 = var11Lifetime3Lifetime1;
              stackIn_118_2 = HealthIconAndSpriteBuffers.field_d[1].fullHeight;
              stackIn_118_3 = 4;
              stackIn_119_4 = (SpriteDecodeAndPreviewSupport.field_d % 8 == 0);
              AchievementSubmission.drawRadialGlowParticles(stackIn_118_0, stackIn_118_1, stackIn_118_2, stackIn_118_3, stackIn_119_4, 4, -1012815519, HealthIconAndSpriteBuffers.field_d[1].fullWidth, var22Lifetime1, 2);
              var22Lifetime1 = var22Lifetime1 + (1 + var21Lifetime1);
            }
            var25Lifetime1 = var26;
            SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
            var26Lifetime1 = var20Lifetime4 - 1 + (var12Lifetime3Lifetime1 + var22Lifetime1);
            SoftwareRasterizer.saveClip(ArchiveRequest.field_w);
            SoftwareRasterizer.intersectClip(var25Lifetime1, var11Lifetime3Lifetime1, var26Lifetime1, var13Lifetime1 + var11Lifetime3Lifetime1);
            var22Lifetime1Lifetime1 = var10Lifetime3Lifetime1 + 1;
            for (var27Lifetime1 = 0; var27Lifetime1 < var20Lifetime4; var27Lifetime1++) {
              HealthIconAndSpriteBuffers.field_d[2].drawTransparent(var22Lifetime1Lifetime1, var11Lifetime3Lifetime1);
              var22Lifetime1Lifetime1 = var22Lifetime1Lifetime1 + (var21Lifetime1 + 1);
            }
            SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
          }
          var12Lifetime4 = LocalizedClientText.field_e[2];
          var11Lifetime4 = LocalizedClientText.field_e[1];
          var10Lifetime4 = LocalizedClientText.field_e[0];
          var13Lifetime2 = LocalizedClientText.field_e[3];
          var10Lifetime4 = 2 + (var10Lifetime4 + (var12Lifetime4 >> 1) + 12);
          var18Lifetime1 = 24;
          var20Lifetime5 = 0;
          if (!param3) {
            var20Lifetime6 = AccountServiceResult.field_k % 300;
            var20Lifetime6 = var20Lifetime6 / 100;
            var20Lifetime6 = 3 - var20Lifetime6;
          } else {
            var20Lifetime6 = SocketConnector.field_k;
          }
          ArchiveIndex.field_x.drawCentred(Integer.toString(var20Lifetime6), var10Lifetime4 + param0, param1 + var11Lifetime4 + ((var13Lifetime2 - var18Lifetime1 >> 1) + 18), 0, -1);
          if (param4 != 0 &&
            param4 != 1) {
            if (param4 == 2) {
              var11Lifetime5 = TowerWallArtwork.field_f[1];
              var12Lifetime5 = TowerWallArtwork.field_f[2];
              var9 = DualLinkNode.field_j + (ShortValueRequest.field_l / 50 + 1);
              var10Lifetime5 = TowerWallArtwork.field_f[0];
              var13Lifetime3 = TowerWallArtwork.field_f[3];
              ArchiveIndex.field_x.drawString(var9, 13 + var10Lifetime5, (var13Lifetime3 - var18Lifetime1 >> 1) + (var11Lifetime5 + 18), 0, -1);
            }
          } else {
            var21Lifetime2 = 0;
            var22Lifetime2 = 0;
            if (!param3) {
              var21Lifetime2Lifetime1 = 100 * (AccountServiceResult.field_k % 1000);
              var22Lifetime2Lifetime1 = AccountServiceResult.field_k % 500 / 200;
            } else {
              var21Lifetime2Lifetime1 = ArchiveIndex.field_o;
              var22Lifetime2Lifetime1 = MusicPatchEnvelope.field_d;
            }
            var10Lifetime5 = TowerWallArtwork.field_f[0];
            var9 = DirectByteStorage.field_h + var21Lifetime2Lifetime1;
            var11Lifetime5 = TowerWallArtwork.field_f[1];
            var13Lifetime3 = TowerWallArtwork.field_f[3];
            var12Lifetime5 = TowerWallArtwork.field_f[2];
            ArchiveIndex.field_x.drawString(var9, 13 + var10Lifetime5 + param0, param1 + var11Lifetime5 + (var13Lifetime3 - var18Lifetime1 >> 1) + 18, 0, -1);
            if (1 < var22Lifetime2Lifetime1) {
              var11Lifetime5 = SecondaryNodeDequeIterator.field_e.field_x + ((var13Lifetime3 - SecondaryNodeDequeIterator.field_e.field_K - SecondaryNodeDequeIterator.field_e.field_x >> 1) + var11Lifetime5);
              var29 = CommonInterfaceAssets.field_b + var22Lifetime2Lifetime1;
              var10Lifetime5 = var12Lifetime5 + var10Lifetime5;
              SecondaryNodeDequeIterator.field_e.drawRightAligned(var29, var10Lifetime5 + (param0 - 13), param1 + var11Lifetime5, 0, -1);
            }
          }
          if ((0 == param4 ||
            param4 == 2) &&
            param3) {
            TorChallenge.field_E = MenuAndAccountSupport.drawPlayerEnergyMeter(GameKeyHandler.field_b, TooltipAndWidgetTheme.field_a, CommonInterfaceAssets.field_c, param1 + ValidatedTextField.field_eb[CommonInterfaceAssets.field_c][1], ValidatedTextField.field_eb[CommonInterfaceAssets.field_c][0] + param0, 25, TorChallenge.field_E, AchievementAndSavedProgressSupport.field_c);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5), "of.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    abstract byte[] getBytes(int param0);

    static {
        field_b = new Sprite(160, 160);
        field_a = new boolean[][][]{new boolean[][]{new boolean[]{false, false, false, false, false, true}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false, false, false, false, true, true}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false}}, new boolean[][]{new boolean[]{false, false, false, false, false, true}, new boolean[]{false, false, false, false, true}, new boolean[]{false, false, false, true}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false, false, false, false, false, false, true}, new boolean[]{false}}, new boolean[][]{new boolean[]{false, false, false, false, false, true}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false, false, false, false, false, true}, new boolean[]{false}, new boolean[]{false, false, false, false, false, true}}};
        field_d = 65;
    }
}
