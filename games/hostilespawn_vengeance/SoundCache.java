/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    private ResourceArchive field_f;
    static RgbSprite field_a;
    static boolean field_d;
    private ResourceArchive field_c;
    static String field_g;
    static int field_h;
    private CursorNodeHashTable field_b;
    private CursorNodeHashTable field_e;

    private final PcmSample loadMusicSample(int[] param0, int param1, int param2, byte param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_3_0 = null;
        Object stackIn_11_0 = null;
        PcmSample stackIn_15_0 = null;
        Object stackIn_18_0 = null;
        PcmSample stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param2 ^ (param1 >>> 12 | (-1610608641 & param1) << 4);
          var5_int = var5_int | param1 << 16;
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_e.findByKey(false, var6));
          if (var8 != null) {
            stackIn_3_0 = var8;
            return stackIn_3_0;
          }
          if (param0 != null &&
            0 >= param0[0]) {
            return null;
          }
          var9 = (VorbisSample) (this.field_b.findByKey(false, var6));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_c, param1, param2);
            if (var9 == null) {
              stackIn_11_0 = null;
              return (PcmSample) (stackIn_11_0);
            }
            this.field_b.put(-122, var6, var9);
          }
          var8Lifetime1 = var9.decodeToPcm(param0);
          if (param3 != 97) {
            stackIn_15_0 = (PcmSample) null;
            return stackIn_15_0;
          }
          if (var8Lifetime1 == null) {
            stackIn_18_0 = null;
            return (PcmSample) (stackIn_18_0);
          }
          var9.unlink(126);
          this.field_e.put(param3 ^ -21, var6, var8Lifetime1);
          stackIn_20_0 = var8Lifetime1;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("rd.G(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffect(int param0, int param1, int[] param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        int var10 = 0;
        PcmSample var11 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_6_0 = null;
        PcmSample stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param3 ^ ((-1879044097 & param1) << 4 | param1 >>> 12);
          var5_int = var5_int | param1 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_e.findByKey(false, var6));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param2 != null &&
            param2[0] <= 0) {
            stackIn_6_0 = null;
            return (PcmSample) (stackIn_6_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_f, param1, param3);
          if (var9 == null) {
            return null;
          }
          var11 = var9.toPcmSample();
          var8Lifetime1 = var11;
          this.field_e.put(-107, var6, var8Lifetime1);
          if (param2 != null) {
            param2[0] = param2[0] - var11.field_k.length;
          }
          var10 = -41 % ((param0 + 60) / 44);
          stackIn_14_0 = var8Lifetime1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("rd.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    final PcmSample loadMusicSampleById(byte param0, int[] param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_6_0 = null;
        PcmSample stackIn_9_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -22) {
            stackIn_2_0 = (PcmSample) null;
            return stackIn_2_0;
          }
          if (1 == this.field_c.getGroupCapacity(-120)) {
            stackIn_6_0 = this.loadMusicSample(param1, 0, param2, (byte) 97);
            return stackIn_6_0;
          }
          if (1 != this.field_c.getFileCapacity(0, param2)) {
            throw new RuntimeException();
          }
          stackIn_9_0 = this.loadMusicSample(param1, param2, 0, (byte) 97);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("rd.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    final PcmSample loadSoundEffectById(int[] param0, int param1, int param2) {
        PcmSample discarded$1 = null;
        RuntimeException var4 = null;
        int[] var5 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_8_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_f.getGroupCapacity(-114) == 1) {
            stackIn_3_0 = this.loadSoundEffect(-117, 0, param0, param2);
            return stackIn_3_0;
          }
          if (param1 != 128) {
            var5 = (int[]) null;
            discarded$1 = this.loadSoundEffect(44, 65, (int[]) null, 71);
          }
          if (this.field_f.getFileCapacity(0, param2) != 1) {
            throw new RuntimeException();
          }
          stackIn_8_0 = this.loadSoundEffect(param1 - 76, param2, param0, 0);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("rd.F(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1) {
          return;
        }
        field_a = null;
        field_g = null;
    }

    final static void drawGameplayFrame(boolean param0) {
        int var20 = 0;
        int stackIn_11_0 = 0;
        int stackIn_12_1 = 0;
        int stackIn_14_2 = 0;
        int stackIn_15_3 = 0;
        int stackIn_117_0;
        int stackIn_117_1;
        int stackIn_117_2;
        int stackIn_117_3;
        int stackIn_117_4;
        int stackIn_118_5 = 0;
        int stackIn_120_0;
        int stackIn_120_1;
        int stackIn_120_2;
        int stackIn_120_3;
        int stackIn_120_4;
        int stackIn_121_5 = 0;
        int stackIn_123_0;
        int stackIn_123_1;
        int stackIn_123_2;
        int stackIn_123_3;
        int stackIn_123_4;
        int stackIn_124_5;
        int stackIn_140_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        WorldEntity var5 = null;
        GridPoint var6_ref_oc = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        GridPoint var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        boolean[] var16 = null;
        boolean[] var17 = null;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        boolean[] var29 = null;
        boolean[] var34 = null;
        int[] var39 = null;
        int[] var40 = null;
        int[] var41 = null;
        boolean[] var42 = null;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var21Lifetime1;
        int var21Lifetime2;
        int var22Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        var24 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param0) {
            field_h = -14;
          }
          LogoMesh.field_I = null;
          if ((5 & ProxySocketFactory.field_m) == 0) {
            PendingIntegerArrayRequest.field_h = -1;
          }
          var1_int = AccountSessionSnapshot.field_a.field_d;
          var2 = AccountSessionSnapshot.field_a.field_n;
          var3 = PendingByteArrayRead.field_p.field_e;
          var4 = PendingByteArrayRead.field_p.field_g;
          if (1 == AccountSessionSnapshot.field_a.field_m) {
            SoftwareRasterizer.clearRaster();
          } else {
            MedicalMissionScript.field_i[4].drawOpaque(-24 + -var3 / 16, -var4 / 16 - 24);
          }
          stackIn_11_0 = TileLightingAndSpriteDecoding.field_b;
          if (80 > TileLightingAndSpriteDecoding.field_b) {
            stackIn_12_1 = 0;
          } else {
            stackIn_12_1 = -80 + TileLightingAndSpriteDecoding.field_b;
          }
          stackIn_14_2 = 640 - TileLightingAndSpriteDecoding.field_b;
          if (TileLightingAndSpriteDecoding.field_b < 80) {
            stackIn_15_3 = 480;
          } else {
            stackIn_15_3 = 80 + (-TileLightingAndSpriteDecoding.field_b + 480);
          }
          boolean decompiledFrameRemainder1 = true;
          boolean decompiledFrameRemainder0 = true;
          SoftwareRasterizer.setClip(stackIn_11_0, stackIn_12_1, stackIn_14_2, stackIn_15_3);
          var5 = TextHotspotBounds.field_m[0];
          if (CredentialPayloadWriter.field_e == 1) {
            var6_ref_oc = new GridPoint();
            AccountSessionSnapshot.field_a.updateLocalLightingAndCollision(-2, 1);
            var10 = var5.field_j;
            if (FullscreenNoticeType.field_c == 0) {
              var11 = var10.field_e;
              var12 = var10.field_g;
              if (StatefulWidgetRenderer.field_t != 5) {
                if (StatefulWidgetRenderer.field_t == 6 &&
                  var11 >= LabeledWidgetContainer.field_E.field_e &&
                  LabeledWidgetContainer.field_E.field_g <= var12 &&
                  LabeledWidgetContainer.field_E.field_e + 2 >= var11 &&
                  var12 <= 2 + LabeledWidgetContainer.field_E.field_g) {
                  CrossfadingMidiPcmStream.selectObjectiveWaypoint(9, 1);
                } else {
                  if ((StatefulWidgetRenderer.field_t == 0 &&
                    var11 >= LabeledWidgetContainer.field_E.field_e &&
                    var12 >= LabeledWidgetContainer.field_E.field_g &&
                    LabeledWidgetContainer.field_E.field_e + 2 >= var11 &&
                    var12 <= 2 + LabeledWidgetContainer.field_E.field_g ||
                    StatefulWidgetRenderer.field_t == 14 &&
                    !(LabeledWidgetContainer.field_E.field_e > var11) &&
                    !(var12 < -3 + LabeledWidgetContainer.field_E.field_g) &&
                    !(var11 > LabeledWidgetContainer.field_E.field_e + 4) &&
                    !(var12 > 4 + LabeledWidgetContainer.field_E.field_g)) && FieldValidationStatus.field_c == 0) {
                    if (MissionSelectionAndResourceAccess.field_c == 0 &&
                      !DebouncedFieldValidator.field_a) {
                      DebouncedFieldValidator.field_a = true;
                    } else {
                      if (MissionSelectionAndResourceAccess.field_c == 1 &&
                        !TriangleRasterizer.field_a) {
                        TriangleRasterizer.field_a = true;
                      } else {
                        if (MissionSelectionAndResourceAccess.field_c == 9) {
                          AccountNameAndAchievementSupport.awardMissionAchievement(false, 3);
                          LinkTextWidgetRenderer.unlockAchievement(253, (byte) -122, 2);
                        } else {
                          if (2 == MissionSelectionAndResourceAccess.field_c) {
                            AccountNameAndAchievementSupport.awardMissionAchievement(false, 2);
                            LinkTextWidgetRenderer.unlockAchievement(255, (byte) -112, 0);
                          } else {
                            AccountNameAndAchievementSupport.awardMissionAchievement(false, 2);
                            if (6 == MissionSelectionAndResourceAccess.field_c) {
                              LinkTextWidgetRenderer.unlockAchievement(254, (byte) -10, 1);
                            }
                          }
                        }
                      }
                    }
                  }
                }
              } else {
                var13 = var11 - LabeledWidgetContainer.field_E.field_e;
                if (0 > var13) {
                  var13 = -var13;
                }
                var14 = var12 - LabeledWidgetContainer.field_E.field_g;
                if (var14 < 0) {
                  var14 = -var14;
                }
                if (var13 < 10 &&
                  var14 < 10) {
                  CrossfadingMidiPcmStream.selectObjectiveWaypoint(6, 1);
                }
              }
              if (RasterAndMixerState.field_g <= 0) {
                if (4 > NameSuggestionsPanel.field_I) {
                  RasterAndMixerState.field_c.playSample(SpriteLoadingAndHighscoreSupport.field_b[17], 100, 2 * EncodedNameCredentials.field_i);
                }
                AccountNameAndAchievementSupport.awardMissionAchievement(false, 4);
              }
            }
            var11Lifetime1 = var3 / 24;
            var12Lifetime1 = -1 + var4 / 24;
            var14Lifetime1 = 20 + var12Lifetime1 + 1;
            var13Lifetime1 = 2 + var11Lifetime1 + 26;
            if (var12Lifetime1 <= 0) {
              var12Lifetime1 = 1;
            }
            if (var1_int - 1 <= var14Lifetime1) {
              var14Lifetime1 = var1_int - 2;
            }
            if (var13Lifetime1 >= -1 + var1_int) {
              var13Lifetime1 = -2 + var1_int;
            }
            if (var11Lifetime1 <= 0) {
              var11Lifetime1 = 1;
            }
            var40 = AccountSessionSnapshot.field_a.field_y;
            var34 = AccountSessionSnapshot.field_a.field_B;
            var29 = var34;
            var16 = var29;
            var17 = AccountSessionSnapshot.field_a.field_r;
            var39 = AccountSessionSnapshot.field_a.field_o;
            var42 = AccountSessionSnapshot.field_a.field_e;
            for (var20 = var12Lifetime1; var20 <= var14Lifetime1; var20++) {
              var9 = -var4 + var20 * 24;
              var7 = var1_int * var20 + var11Lifetime1;
              for (var21 = var11Lifetime1; var21 <= var13Lifetime1; var21++) {
                var7++;
                var22 = var39[var7];
                if ((var22 >> 8 != 4 ||
                  FieldValidationStatus.field_c != 0 ||
                  MissionSelectionAndResourceAccess.field_c != 2 ||
                  StatefulWidgetRenderer.field_t == 14) && (-1 == var39[var7] ||
                  !(0 >= DisplayMode.field_b[var22].field_a)) && (!LockdownMissionScript.field_d ||
                  var16[var7] ||
                  !var17[var7]) && PlanetsideMissionScript.field_d[var40[var7]] != null) {
                  var8 = -var3 + 24 * var21;
                  PlanetsideMissionScript.field_d[var40[var7]].draw(var8, var9);
                }
              }
            }
            var9Lifetime1 = 0;
            var8Lifetime1 = 0;
            var41 = AccountSessionSnapshot.field_a.field_u;
            var6_ref_oc.field_g = var12Lifetime1;
            while (var14Lifetime1 >= var6_ref_oc.field_g) {
              var6_ref_oc.field_e = var11Lifetime1;
              while (var13Lifetime1 >= var6_ref_oc.field_e) {
                var7Lifetime2 = var6_ref_oc.getClampedTileIndex(-4);
                CheckboxWidget.raiseTileLightLevel(-63, var7Lifetime2);
                if (18 <= var40[var7Lifetime2] &&
                  21 >= var40[var7Lifetime2] &&
                  16 > var41[var7Lifetime2]) {
                  var41[var7Lifetime2] = 16;
                }
                var6_ref_oc.field_e = var6_ref_oc.field_e + 1;
              }
              var6_ref_oc.field_g = var6_ref_oc.field_g + 1;
            }
            NanoFrameTimer.drawSceneryLayer(var4, 0, 0, var3);
            InvalidFieldStatusAndEffectRendering.drawRotatedWorldEntities(var4, -457, var41, var3);
            ViewportSizingController.drawHighlightedMapMarkers(var4, var8Lifetime1, var3, 101, var9Lifetime1, var42, var34);
            if (14 == ModalDialog.field_L ||
              TriangleRasterizer.field_a &&
              ClientLookupTables.field_d != WeightedObjectCache.field_i) {
              var21Lifetime1 = 688 - var3;
              var22Lifetime1 = 560 - var4;
              stackIn_117_0 = var21Lifetime1;
              stackIn_117_1 = var22Lifetime1;
              stackIn_117_2 = 64;
              stackIn_117_3 = 64;
              stackIn_117_4 = 16776960;
              if (LoginCredentials.field_c >= 256) {
                stackIn_118_5 = 512 - LoginCredentials.field_c;
              } else {
                stackIn_118_5 = LoginCredentials.field_c;
              }
              SoftwareRasterizer.drawRectangleOutlineAlpha(stackIn_117_0, stackIn_117_1, stackIn_117_2, stackIn_117_3, stackIn_117_4, stackIn_118_5 >> 1);
              var23 = 511 & LoginCredentials.field_c + 64;
              stackIn_120_0 = 4 + var21Lifetime1;
              stackIn_120_1 = 4 + var22Lifetime1;
              stackIn_120_2 = 56;
              stackIn_120_3 = 56;
              stackIn_120_4 = 16776960;
              if (var23 < 256) {
                stackIn_121_5 = var23;
              } else {
                stackIn_121_5 = 512 - var23;
              }
              SoftwareRasterizer.drawRectangleOutlineAlpha(stackIn_120_0, stackIn_120_1, stackIn_120_2, stackIn_120_3, stackIn_120_4, stackIn_121_5 >> 1);
              var23 = var23 + 64 & 511;
              stackIn_123_0 = var21Lifetime1 + 8;
              stackIn_123_1 = 8 + var22Lifetime1;
              stackIn_123_2 = 48;
              stackIn_123_3 = 48;
              stackIn_123_4 = 16776960;
              if (var23 < 256) {
                stackIn_124_5 = var23;
              } else {
                stackIn_124_5 = -var23 + 512;
              }
              SoftwareRasterizer.drawRectangleOutlineAlpha(stackIn_123_0, stackIn_123_1, stackIn_123_2, stackIn_123_3, stackIn_123_4, stackIn_124_5 >> 1);
            }
            if (InvasionMissionScript.field_g != 1) {
              if (InvasionMissionScript.field_g == 2) {
                StartupCanvasAndEntityShadows.drawEntityShadows((byte) -118);
              }
            } else {
              AmbientSoundLoop.drawEntityShadows((byte) -122);
            }
            CheckboxWidget.drawWorldTileOverlays(var1_int, var2, var11Lifetime1, 28, var12Lifetime1, var14Lifetime1, var13Lifetime1);
            NanoFrameTimer.drawSceneryLayer(var4, 0, 1, var3);
            SocketArchiveNetworkClient.drawAnimatedScenery(-15587, var1_int);
            ByteStorage.drawWorldEffects(11178);
            PcmResampler.drawVisibleEntitiesAndLighting(var1_int, 3);
            TextFieldValidator.drawSpawnSpatterEffects(false);
            TileLightingAndSpriteDecoding.drawTerrainLighting(var11Lifetime1, 18, var12Lifetime1, var13Lifetime1, var14Lifetime1, var1_int, var2);
            DelayedPacket.drawMissionEntryTransition(-114);
            if (null != LogoMesh.field_I) {
              MissionMap.field_A.drawCentred(LogoMesh.field_I, AchievementPagesAndMeshScratch.field_a, -8 + SpriteBase.field_d, 16772608, 0);
            }
            BridgeMissionScript.drawContextualGameplayPrompts(-125);
            decompiledFrameRemainder0 = (null == ActiveMissionAndAudioState.field_g ||
              ActiveMissionAndAudioState.field_g.drawMarkersAndAllowDefaultOverlay(96));
            if (decompiledFrameRemainder0) {
              if (ModalDialog.field_L <= 1) {
                stackIn_140_0 = (ModalDialog.field_L == -1) ? 1 : 0;
              } else {
                stackIn_140_0 = 1;
              }
              var21Lifetime2 = stackIn_140_0;
              if (FieldValidationStatus.field_c == 0 &&
                MissionSelectionAndResourceAccess.field_c == 0 &&
                ClientLookupTables.field_d == WeightedObjectCache.field_i) {
                var21Lifetime2 = 0;
              }
              if (0 == FieldValidationStatus.field_c &&
                1 == MissionSelectionAndResourceAccess.field_c &&
                WeightedObjectCache.field_i == ClientLookupTables.field_d) {
                var21Lifetime2 = 0;
              }
              if (FieldValidationStatus.field_c == 0 &&
                8 == MissionSelectionAndResourceAccess.field_c &&
                3 == StatefulWidgetRenderer.field_t &&
                TextLineMetrics.field_a) {
                var21Lifetime2 = 0;
              }
              if (var21Lifetime2 != 0) {
                LabeledWidgetContainer.field_P.drawWaypoint((byte) -46);
                decompiledFrameRemainder0 = false;
              }
              else {
                var6 = 0;
                if (NameSuggestionsPanel.field_I == 5) {
                  var6 = 16777215;
                }
                if (0 < FullscreenNoticeType.field_c &&
                  128 > FullscreenNoticeType.field_c) {
                  SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, var6, FullscreenNoticeType.field_c * 2);
                }
                if (128 <= FullscreenNoticeType.field_c &&
                  FullscreenNoticeType.field_c < 256) {
                  SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, var6, 512 - 2 * FullscreenNoticeType.field_c);
                }
                DualLinkNodeHashTable.drawGameplayHud(631, var5);
                if (!(0 >= NanoFrameTimer.field_f)) {
                  for (var7Lifetime3 = 0; 20 > var7Lifetime3; var7Lifetime3++) {
                    SoftwareRasterizer.drawRectangleOutlineAlpha(0 + var7Lifetime3, 0 + var7Lifetime3, -(var7Lifetime3 * 2) + 640, -(var7Lifetime3 * 2) + 480, 16711680, NanoFrameTimer.field_f * (20 - var7Lifetime3) / 4);
                  }
                }
                decompiledFrameRemainder1 = false;
              }
            }
          }
          if ((decompiledFrameRemainder1) &&
            (decompiledFrameRemainder0)) {
            MedicalMissionScript.field_i[4].drawOpaque(-(MedicalMissionScript.field_i[4].field_z / 2) + 320, 240 - MedicalMissionScript.field_i[4].field_A / 2);
          }
          if (decompiledFrameRemainder1) {
            var6Lifetime1 = 0;
            if (NameSuggestionsPanel.field_I == 5) {
              var6Lifetime1 = 16777215;
            }
            if (0 < FullscreenNoticeType.field_c &&
              128 > FullscreenNoticeType.field_c) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, var6Lifetime1, FullscreenNoticeType.field_c * 2);
            }
            if (128 <= FullscreenNoticeType.field_c &&
              FullscreenNoticeType.field_c < 256) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, var6Lifetime1, 512 - 2 * FullscreenNoticeType.field_c);
            }
            DualLinkNodeHashTable.drawGameplayHud(631, var5);
            if (0 < NanoFrameTimer.field_f) {
              for (var7Lifetime1 = 0; 20 > var7Lifetime1; var7Lifetime1++) {
                SoftwareRasterizer.drawRectangleOutlineAlpha(0 + var7Lifetime1, 0 + var7Lifetime1, -(var7Lifetime1 * 2) + 640, -(var7Lifetime1 * 2) + 480, 16711680, NanoFrameTimer.field_f * (20 - var7Lifetime1) / 4);
              }
            }
          }
          if (MatchingFieldValidator.field_q < 2) {
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "rd.A(" + param0 + ')');
        }
    }

    final static void storeClientRandomSeed(int param0) {
        try {
          if (param0 != -6) {
            SoundCache.drawGameplayFrame(false);
          }
          if (null != ActiveMissionAndAudioState.field_b) {
            try {
              ActiveMissionAndAudioState.field_b.seek(0L, (byte) 109);
              ActiveMissionAndAudioState.field_b.write(24, AsyncUrlDownload.field_g.field_i, AsyncUrlDownload.field_g.field_n, (byte) 60);
            } catch (Exception exception) {
            }
          }
          AsyncUrlDownload.field_g.field_i = AsyncUrlDownload.field_g.field_i + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_b = new CursorNodeHashTable(256);
        this.field_e = new CursorNodeHashTable(256);
        try {
          this.field_f = param0;
          this.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "rd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = "Waiting for music";
        field_h = 10;
        field_d = false;
    }
}
