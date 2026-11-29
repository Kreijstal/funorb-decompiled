/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmResampler {
    private int field_e;
    private static int[] field_h;
    private int[][] field_b;
    private int field_g;
    static int[] field_c;
    static RgbSprite field_f;
    static boolean field_a;
    static int field_j;
    static String field_d;
    static int field_i;

    final byte[] resampleBytes(byte[] param0, int param1) {
        byte[] stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int[] var14 = null;
        int[] var16 = null;
        int[] var18 = null;
        int var7Lifetime1;
        int var8Lifetime1;
        int var10Lifetime1;
        var11 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param1 != 0) {
            field_f = (RgbSprite) null;
          }
          if (null != this.field_b) {
            var3_int = (int)((long)this.field_e * (long)param0.length / (long)this.field_g) + 14;
            var16 = new int[var3_int];
            var14 = var16;
            var4 = var14;
            var5 = 0;
            var6 = 0;
            for (var7 = 0; param0.length > var7; var7++) {
              var8 = param0[var7];
              var18 = this.field_b[var6];
              for (var10 = 0; var10 < 14; var10++) {
                var4[var10 + var5] = var4[var10 + var5] + var8 * var18[var10];
              }
              var6 = var6 + this.field_e;
              var10Lifetime1 = var6 / this.field_g;
              var6 = var6 - this.field_g * var10Lifetime1;
              var5 = var5 + var10Lifetime1;
            }
            param0 = new byte[var3_int];
            var12 = 0;
            var7Lifetime1 = var12;
            while (var12 < var3_int) {
              var8Lifetime1 = 32768 + var16[var12] >> 16;
              if (var8Lifetime1 >= -128) {
                if (var8Lifetime1 > 127) {
                  param0[var12] = (byte)127;
                } else {
                  param0[var12] = (byte)var8Lifetime1;
                }
              } else {
                param0[var12] = (byte)-128;
              }
              var12++;
            }
          }
          stackIn_20_0 = (byte[]) (param0);
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("nm.B(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawVisibleEntitiesAndLighting(int param0, int param1) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        WorldEntity var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        RgbSprite[] var12_ref_bd__ = null;
        int var12 = 0;
        double var13_double = 0.0;
        int var13 = 0;
        double var14_double = 0.0;
        int var14 = 0;
        int var15 = 0;
        double var16_double = 0.0;
        int var16 = 0;
        int var18 = 0;
        RgbSprite var19 = null;
        RgbSprite var20 = null;
        RgbSprite var21 = null;
        RgbSprite var22 = null;
        RgbSprite var23 = null;
        RgbSprite var24 = null;
        RgbSprite var25 = null;
        RgbSprite var26 = null;
        RgbSprite var27 = null;
        RgbSprite var28 = null;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        double var14_doubleLifetime1;
        double var14_doubleLifetime2;
        double var16_doubleLifetime1;
        double var16_doubleLifetime2;
        int var12Lifetime2;
        int var12Lifetime3;
        int var12Lifetime4;
        int var13Lifetime2;
        int var13Lifetime3;
        int var11Lifetime1Lifetime1;
        int var12Lifetime1Lifetime1;
        var18 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5 = 24 + PendingByteArrayRead.field_p.field_e;
          var6 = PendingByteArrayRead.field_p.field_g;
          var7 = 0;
          if (param1 != 3) {
            return;
          }
          for (var2_int = 0; HuffmanDecoder.field_e > var2_int; var2_int++) {
            var8 = GameMenuController.field_n[var2_int];
            var9 = var8.field_j.getClampedTileIndex(-4);
            var3 = -var5 + (int)((var8.field_l.field_f + (double)var8.field_j.field_e) * 24.0);
            var4 = -var6 + (int)(24.0 * ((double)var8.field_j.field_g + var8.field_l.field_a));
            if (var3 >= -96 && (-96 <= var4 ||
              var8.field_i == 30) && (var3 <= 736 &&
              var4 <= 576)) {
              if (var8.field_i == 0) {
                AccountSessionSnapshot.field_a.field_e[var9] = true;
                var10 = -12 + var3;
                var11 = var4 - 12;
                SpriteSheetAndRadialShading.applyRadialShading(var10 << 4, var11 << 4, 384, 128, EntityTypeAndRenderSupport.field_c);
                if (SectorCacheStore.field_e > 0) {
                  SoftwareRasterizer.addRadialGlow(var10 << 4, var11 << 4, Math.abs(-SectorCacheStore.field_e + 50) + 24 << 4, SectorCacheStore.field_e, VolumeRampingMidiPcmStream.field_bb);
                }
                if (0 < RasterAndMixerState.field_g) {
                  var12_ref_bd__ = ReflectionCheckRequest.field_p[LabeledWidgetContainer.field_H];
                  if (var12_ref_bd__ != null) {
                    if (GameMenuInputDispatcher.field_b >= var12_ref_bd__.length) {
                      GameMenuInputDispatcher.field_b = 0;
                    }
                    var12_ref_bd__[GameMenuInputDispatcher.field_b].drawRotatedAroundCenterSubpixel((double)var11, (double)var10, false, VerticalScrollbar.field_Pb, 128);
                  }
                  if (null != ClientLookupTables.field_d) {
                    var13_double = var8.field_c;
                    if (ClientLookupTables.field_d.length <= WeightedObjectCache.field_b) {
                      WeightedObjectCache.field_b = 0;
                    }
                    if (ClientLookupTables.field_d == DropTargetWidgetContainer.field_G &&
                      LabeledWidgetContainer.field_H == 0) {
                      WeightedObjectCache.field_b = 0;
                    }
                    ClientLookupTables.field_d[WeightedObjectCache.field_b].drawRotatedAroundCenter(true, 128, (int)var13_double, var10, var11);
                  }
                } else {
                  var12 = FullscreenNoticeType.field_c / 25;
                  if (var12 > 4) {
                    var12 = 4;
                  }
                  if (null != BitWidthAndAppletSessionSupport.field_d &&
                    var12 < BitWidthAndAppletSessionSupport.field_d.length) {
                    BitWidthAndAppletSessionSupport.field_d[var12].drawRotatedAroundCenter(true, 128, (int)var8.field_c, var10, var11);
                  }
                }
                if (0 <= InfestStationMissionScript.field_v &&
                  InfestStationMissionScript.field_v <= 3) {
                  var12Lifetime2 = var3;
                  var13 = var4;
                  var12Lifetime2 -= 12;
                  var14_double = 3.141592653589793 * var8.field_c / 128.0;
                  var13 -= 12;
                  var16_double = 2.1561944901923447;
                  var12Lifetime2 = (int)((double)var12Lifetime2 + 28.0 * (Math.sin(var16_double + var14_double) + Math.cos(var16_double + var14_double)));
                  var13 = (int)((double)var13 + 28.0 * (Math.cos(var14_double + var16_double) - Math.sin(var16_double + var14_double)));
                  GrowableIntArray.field_g[1 & InfestStationMissionScript.field_v].drawRotatedAroundCenter(true, 128, (int)var8.field_c, var12Lifetime2, var13);
                }
                if (4 <= InfestStationMissionScript.field_v &&
                  InfestStationMissionScript.field_v <= 5) {
                  var12Lifetime3 = -12 + var3;
                  var13Lifetime2 = var4 - 12;
                  var14_doubleLifetime1 = 3.141592653589793 * var8.field_c / 128.0;
                  var16_doubleLifetime1 = 2.1561944901923447;
                  var12Lifetime3 = (int)((double)var12Lifetime3 + (Math.sin(var14_doubleLifetime1 + var16_doubleLifetime1) + Math.cos(var16_doubleLifetime1 + var14_doubleLifetime1)) * 28.0);
                  var13Lifetime2 = (int)((double)var13Lifetime2 + (Math.cos(var16_doubleLifetime1 + var14_doubleLifetime1) - Math.sin(var14_doubleLifetime1 + var16_doubleLifetime1)) * 28.0);
                  GrowableIntArray.field_g[0].drawRotatedAroundCenter(true, 128, (int)var8.field_c, var12Lifetime3, var13Lifetime2);
                }
                if (InfestStationMissionScript.field_v >= 10 &&
                  12 > InfestStationMissionScript.field_v) {
                  var12Lifetime4 = var3 - 12;
                  var13Lifetime3 = var4 - 12;
                  var14_doubleLifetime2 = 3.141592653589793 * var8.field_c / 128.0;
                  var16_doubleLifetime2 = 2.1761944901923447;
                  var12Lifetime4 = (int)((double)var12Lifetime4 + (Math.sin(var16_doubleLifetime2 + var14_doubleLifetime2) + Math.cos(var14_doubleLifetime2 + var16_doubleLifetime2)) * 28.0);
                  var13Lifetime3 = (int)((double)var13Lifetime3 + (Math.cos(var14_doubleLifetime2 + var16_doubleLifetime2) - Math.sin(var16_doubleLifetime2 + var14_doubleLifetime2)) * 28.0);
                  GrowableIntArray.field_g[3 - (1 & InfestStationMissionScript.field_v)].drawRotatedAroundCenter(true, 128, (int)var8.field_c, var12Lifetime4, var13Lifetime3);
                }
              }
              if (FullscreenFocusCanvas.field_d == 0) {
                var8.field_F = 255;
                var11Lifetime1 = var8.field_i;
                if (var11Lifetime1 != 30) {
                  if (1 != var11Lifetime1) {
                    if (var11Lifetime1 != 18) {
                      if (var11Lifetime1 == 19) {
                        var21 = AccountServicePacketHandlers.field_a[var8.field_w][var8.field_z % AccountServicePacketHandlers.field_a[var8.field_w].length];
                        var21.drawRotatedAroundCenter(true, 128, (int)var8.field_c, var3 - 12, -12 + var4);
                      } else {
                        if (var11Lifetime1 == 3) {
                          var22 = WhirlpoolHasher.field_f[var8.field_w][var8.field_z % WhirlpoolHasher.field_f[var8.field_w].length];
                          var22.drawRotatedAroundCenter(true, 171, (int)var8.field_c, var3, var4);
                        } else {
                          if (var11Lifetime1 != 4) {
                            if (var11Lifetime1 == 8) {
                              var23 = GameMenuController.field_D[var8.field_w][var8.field_z % GameMenuController.field_D[var8.field_w].length];
                              var23.drawRotatedAroundCenter(true, 128, (int)var8.field_c, var3 - 12, -12 + var4);
                            } else {
                              if (var11Lifetime1 != 12 &&
                                var11Lifetime1 != 13 &&
                                var11Lifetime1 != 14) {
                                if (var11Lifetime1 == 26) {
                                  var24 = FullscreenStatusDialog.field_eb[var8.field_w][var8.field_z % FullscreenStatusDialog.field_eb[var8.field_w].length];
                                  var24.drawRotatedAroundCenter(true, 128, (int)var8.field_c, var3 - 12, var4 - 12);
                                } else {
                                  if (var11Lifetime1 != 23) {
                                    if (var11Lifetime1 == 25) {
                                      var26 = DequeWidgetContainer.field_y[var8.field_w][var8.field_z % DequeWidgetContainer.field_y[var8.field_w].length];
                                      var26.drawRotatedAroundCenter(true, 128, (int)var8.field_c, -12 + var3, -12 + var4);
                                    } else {
                                      if (var11Lifetime1 != 27) {
                                        if (28 == var11Lifetime1) {
                                          var28 = ClientLookupTables.field_c[var8.field_w][var8.field_z % ClientLookupTables.field_c[var8.field_w].length];
                                          var28.drawRotatedAroundCenter(true, 128, (int)var8.field_c, var3 - 12, -12 + var4);
                                        } else {
                                          if (var11Lifetime1 != 24 &&
                                            225 != var11Lifetime1 &&
                                            var11Lifetime1 == 231) {
                                            if (var7 == 0) {
                                              var7 = 1;
                                              for (var11Lifetime1 = RoutefindingAndMeshBuckets.field_c; var11Lifetime1 >= 1; var11Lifetime1--) {
                                                var12Lifetime1 = (int)(24.0 * ((double)PacketBuffer.field_p[var11Lifetime1].field_j.field_e + PacketBuffer.field_p[var11Lifetime1].field_l.field_f)) - var5;
                                                var13Lifetime1 = -var6 + (int)(24.0 * (PacketBuffer.field_p[var11Lifetime1].field_l.field_a + (double)PacketBuffer.field_p[var11Lifetime1].field_j.field_g));
                                                PositionalAmbientSoundLoop.field_q.drawRotatedAroundCenter(true, 128, (int)(64.0 + PacketBuffer.field_p[var11Lifetime1].field_c), 24 + var12Lifetime1 - 12, 24 + var13Lifetime1 - 12);
                                              }
                                            }
                                            MissionBriefingScreen.field_v.drawRotatedAroundCenter(true, 128, (int)(var8.field_c + 64.0), -12 + (var3 + 24), 12 + var4);
                                          }
                                        }
                                      } else {
                                        var27 = LockdownMissionScript.field_i[var8.field_w][var8.field_z % LockdownMissionScript.field_i[var8.field_w].length];
                                        var27.drawRotatedAroundCenter(true, 171, (int)var8.field_c, -12 + var3, var4 - 12);
                                      }
                                    }
                                  } else {
                                    var25 = Bzip2State.field_y[var8.field_w][var8.field_z % Bzip2State.field_y[var8.field_w].length];
                                    var25.drawRotatedAroundCenter(true, 128, (int)var8.field_c, -12 + var3, var4 - 12);
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    } else {
                      if (var8.field_n) {
                        var20 = ConnectionAndRoutefindingState.field_b[var8.field_w][var8.field_z % ConnectionAndRoutefindingState.field_b[var8.field_w].length];
                        var20.drawRotatedAroundCenter(true, 128, (int)var8.field_c, -12 + var3, var4 - 12);
                      }
                    }
                  } else {
                    var19 = ArchiveIndex.field_f[var8.field_w][var8.field_z % ArchiveIndex.field_f[var8.field_w].length];
                    var19.drawRotatedAroundCenter(true, 128, (int)var8.field_c, -12 + var3, -12 + var4);
                  }
                } else {
                  if (var8.field_p == 0) {
                    var11Lifetime1 = KerrusDebriefAndSceneryResources.field_f[0].field_A;
                    var12Lifetime1 = 4 * ArchiveSourceManager.field_i % var11Lifetime1;
                    var13Lifetime1 = var4 - 12;
                    var14 = 24 * var8.field_z + var4 - 12;
                    var4 = var4 + var12Lifetime1;
                    SoftwareRasterizer.setClip(0, var13Lifetime1, 640, var14);
                    var15 = 2 * KerrusDebriefAndSceneryResources.field_f.length - 2;
                    var16 = ArchiveSourceManager.field_i / 2 % var15;
                    if (var16 >= KerrusDebriefAndSceneryResources.field_f.length) {
                      var16 = -var16 + var15;
                    }
                    while (var4 > -var11Lifetime1 + var13Lifetime1) {
                      var4 = var4 - var11Lifetime1;
                    }
                    while (var4 < var14) {
                      KerrusDebriefAndSceneryResources.field_f[var16].draw(-12 + var3, var4);
                      var4 = var4 + var11Lifetime1;
                    }
                    SoftwareRasterizer.resetClip();
                  }
                }
                var11Lifetime1Lifetime1 = var8.field_i;
                if ((var11Lifetime1Lifetime1 != 7 &&
                  (!(var11Lifetime1Lifetime1 >= 10) ||
                  !(var11Lifetime1Lifetime1 < 22) &&
                  !(var11Lifetime1Lifetime1 > 28)) || !(73 > var11Lifetime1Lifetime1)) && (var11Lifetime1Lifetime1 != 7 &&
                  (!(var11Lifetime1Lifetime1 >= 10) ||
                  !(var11Lifetime1Lifetime1 < 22) &&
                  !(var11Lifetime1Lifetime1 > 28)) || !(76 < var11Lifetime1Lifetime1))) {
                  if (2 != var11Lifetime1Lifetime1) {
                    if (!var8.field_b ||
                      !(var8.field_I <= 0)) {
                      var12Lifetime1Lifetime1 = 3;
                      if (var8.field_b &&
                        var8.field_i != 225 &&
                        var8.field_i != 27) {
                        var12Lifetime1Lifetime1 = 5;
                      }
                      AccountSessionSnapshot.field_a.field_c[var9] = var12Lifetime1Lifetime1;
                      if (3 == var12Lifetime1Lifetime1 &&
                        var8.field_i != 0 &&
                        var8.field_i != 27) {
                        if (AccountSessionSnapshot.field_a.field_c[var9 + 1] == 0) {
                          AccountSessionSnapshot.field_a.field_c[1 + var9] = 1;
                        }
                        if (AccountSessionSnapshot.field_a.field_c[param0 + var9] == 0) {
                          AccountSessionSnapshot.field_a.field_c[var9 + param0] = 1;
                        }
                      }
                    }
                  } else {
                    if (0 == MissionTrackAndProjectileSupport.field_a &&
                      var8.field_F > 250) {
                      AccountSessionSnapshot.field_a.field_c[var9] = 3;
                    }
                  }
                }}
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "nm.H(" + param0 + ',' + param1 + ')');
        }
    }

    final static void initializeStartupLogoAnimation(int param0, ResourceArchive param1, int param2, PcmStreamMixer param3) {
        if (param2 > -118) {
          return;
        }
        try {
          StartupAudioAndSamplePlayback.field_d = param0 * RasterAndMixerState.getConfiguredTickRate((byte) -126) / 1000;
          StartupAudioAndSamplePlayback.preloadStartupLogoAudio(true, param1);
          ConfirmedEmailAvailabilityValidator.loadStartupLogoMeshes(param1, false);
          ResourceArchive.loadFinalFrameSprites(param1, -11310);
          StatefulWidgetRenderer.initializeLogoGammaTable(255);
          MusicPatchEnvelope.buildStartupLogoGlowSprite(-16183);
          StartupAudioAndSamplePlayback.field_e = -StartupAudioAndSamplePlayback.field_d + 0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "nm.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final int scaleRate(int param0, boolean param1) {
        if (null != this.field_b) {
          param0 = (int)((long)this.field_e * (long)param0 / (long)this.field_g);
        }
        if (!param1) {
          return -33;
        }
        return param0;
    }

    public static void resetStaticState(byte param0) {
        field_h = null;
        field_c = null;
        field_f = null;
        if (param0 <= 5) {
          field_j = 26;
        }
        field_d = null;
    }

    final int scalePosition(int param0, byte param1) {
        if (this.field_b != null) {
          param0 = 6 + (int)((long)param0 * (long)this.field_e / (long)this.field_g);
        }
        if (param1 != -59) {
          PcmStreamMixer var4 = (PcmStreamMixer) null;
          PcmResampler.initializeStartupLogoAnimation(-73, (ResourceArchive) null, 7, (PcmStreamMixer) null);
        }
        return param0;
    }

    final static String decodeCp1252Bytes(int param0, byte[] param1) {
        RuntimeException var2 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 121) {
            PcmResampler.resetStaticState((byte) -36);
          }
          stackIn_3_0 = PasswordValidator.decodeCp1252String(param1, 0, (byte) -126, param1.length);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("nm.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    PcmResampler(int param0, int param1) {
        int var4 = 0;
        int var3;
        int[] var5;
        double var6;
        int var8;
        int var9;
        double var10;
        double var12;
        double var14;
        if (param1 == param0) {
          return;
        }
        var3 = StartupAudioAndSamplePlayback.greatestCommonDivisor(param1, (byte) 44, param0);
        param1 = param1 / var3;
        param0 = param0 / var3;
        this.field_g = param0;
        this.field_e = param1;
        this.field_b = new int[param0][14];
        for (var4 = 0; param0 > var4; var4++) {
          var5 = this.field_b[var4];
          var6 = (double)var4 / (double)param0 + 6.0;
          var8 = (int)Math.floor(1.0 + (var6 - 7.0));
          if (0 > var8) {
            var8 = 0;
          }
          var9 = (int)Math.ceil(7.0 + var6);
          if (var9 > 14) {
            var9 = 14;
          }
          var10 = (double)param1 / (double)param0;
          while (var9 > var8) {
            var12 = (-var6 + (double)var8) * 3.141592653589793;
            var14 = var10;
            if (var12 < -0.0001 ||
              var12 > 0.0001) {
              var14 = var14 * (Math.sin(var12) / var12);
            }
            var14 = var14 * (0.54 + 0.46 * Math.cos(((double)var8 - var6) * 0.2243994752564138));
            var5[var8] = (int)Math.floor(65536.0 * var14 + 0.5);
            var8++;
          }
        }
        return;
    }

    final static void checkWorldEffectDrawGuard(int param0, WorldObject param1, int param2, int param3) {
        try {
          if (param3 != 25) {
            PcmResampler.drawVisibleEntitiesAndLighting(66, -85);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "nm.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        int var0 = 0;
        long var4 = 0L;
        long var6 = 0L;
        int var2 = 0;
        int var3 = 0;
        int var1 = 0;
        field_h = new int[98304];
        for (var0 = 92682; 46341 <= var0; var0--) {
          var4 = (long)(-1 + (var0 << 1));
          var6 = (long)((var0 << 1) + 1);
          var2 = (int)(-32768L + (var4 * var4 >> 18));
          var3 = (int)((var6 * var6 >> 18) - 32768L);
          if (var3 >= field_h.length) {
            var3 = -1 + field_h.length;
          }
          for (var1 = var2 < 0 ? 0 : var2; var3 >= var1; var1++) {
            field_h[var1] = var0;
          }
        }
        field_j = 0;
        field_c = new int[]{26};
        field_d = "Now you have the data, proceed back to the lift.";
    }
}
