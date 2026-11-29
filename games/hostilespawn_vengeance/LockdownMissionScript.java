/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LockdownMissionScript extends MissionScript {
    private ObjectiveWaypointIndicator[] field_h;
    private MissionTextPrompt field_k;
    private MissionTextPrompt field_e;
    static volatile int field_l;
    private MissionTextPrompt field_f;
    static boolean field_d;
    static RgbSprite[][] field_i;
    private MissionTextPrompt[] field_g;
    private MissionTextPrompt field_j;
    private WorldEntity[] field_m;

    final String getMissionBriefingText(boolean param0) {
        if (param0) {
          WorldEntity var3 = (WorldEntity) null;
          this.isDoorLocked((WorldEntity) null, (byte) 32);
        }
        if (StatefulWidgetRenderer.field_t == 10) {
          return QuickChatPhraseArchive.field_f;
        }
        return BitWidthAndAppletSessionSupport.field_c;
    }

    final static void advanceProjectileThroughCollisionMap(WorldObject param0, int param1, int[] param2, boolean param3) {
        int fieldTemp$0 = 0;
        int dupTemp$1 = 0;
        int stackIn_10_0 = 0;
        int stackIn_59_0 = 0;
        int stackIn_69_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException stackIn_137_0 = null;
        StringBuilder stackIn_137_1 = null;
        String stackIn_138_2 = null;
        StringBuilder stackIn_140_1 = null;
        String stackIn_141_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var4_double = 0.0;
        RuntimeException var4 = null;
        int var6 = 0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        double var16 = 0.0;
        double var18 = 0.0;
        Object var20 = null;
        double var21 = 0.0;
        double var23 = 0.0;
        double var25 = 0.0;
        double var27 = 0.0;
        double var29 = 0.0;
        double var31 = 0.0;
        double var33 = 0.0;
        int var35 = 0;
        int var36_int = 0;
        WorldObject var36 = null;
        int var37 = 0;
        double var38 = 0.0;
        double var40 = 0.0;
        int var42 = 0;
        double var43 = 0.0;
        double var45 = 0.0;
        int var47 = 0;
        int var48 = 0;
        double var49 = 0.0;
        int var51 = 0;
        int var52 = 0;
        int var53 = 0;
        int[] var54 = null;
        WorldEntity var55 = null;
        WorldEntity var56 = null;
        WorldObject var57 = null;
        int var35Lifetime1;
        var53 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param3) {
            var54 = (int[]) null;
            LockdownMissionScript.advanceProjectileThroughCollisionMap((WorldObject) null, -67, (int[]) null, true);
          }
          var6 = param0.field_i;
          var7 = param0.field_c;
          if (0 == param0.field_e) {
            var9 = param0.field_l.field_f + (double)param0.field_j.field_e;
            var11 = param0.field_l.field_a + (double)param0.field_j.field_g;
            var13 = 0;
            var14 = 0;
            if (param0.field_i != 20) {
              stackIn_10_0 = (32 == param0.field_i) ? 1 : 0;
            } else {
              stackIn_10_0 = 1;
            }
            var15 = stackIn_10_0;
            param2[param1] = 0;
            while (true) {
              var14++;
              param0.field_l.offsetAlongHeading(2, (byte) 94, param0.field_c);
              param0.normalizeGridCoordinates(8573);
              if (param2[param0.field_j.getClampedTileIndex(-4)] == 2) {
                var13 = 1;
                param0.field_e = 1;
                if (param0.field_i == 32) {
                  param0.field_i = -1;
                } else {
                  param0.field_i = 33;
                  param0.field_c = (double)ShadedMeshRenderer.traceWallFacing(var11, 124, var9, param0.field_c);
                }
              } else {
                if (18 == param0.field_i &&
                  var14 >= 70) {
                  param0.field_i = -1;
                  param0.field_e = 1;
                }
              }
              if (param0.field_e == 0) {
                if (var15 == 0) {
                  continue;
                }
                if (10 > var14) {
                  continue;
                }
              }
              param2[param1] = 3;
              var16 = (double)param0.field_j.field_e + param0.field_l.field_f;
              var18 = (double)param0.field_j.field_g + param0.field_l.field_a;
              if (var13 != 0) {
                var18 = 0.5 + ((double)param0.field_j.field_g + param0.field_l.field_a);
                var16 = (double)param0.field_j.field_e + param0.field_l.field_f + 0.5;
              }
              var20 = null;
              var21 = (-var18 + var11) * (-var18 + var11) + (var9 - var16) * (-var16 + var9);
              for (var35 = 1; var35 < HuffmanDecoder.field_e; var35++) {
                boolean decompiledFrameRemainder1 = true;
                var56 = GameMenuController.field_n[var35];
                var20 = var56;
                var20 = var56;
                var37 = var56.field_i;
                if (var56.field_I > 0 && (var37 < 10 ||
                  var37 >= 18)) {
                  var38 = 1.0;
                  var40 = 1.0;
                  if (var37 == 20) {
                    var40 = 0.5;
                    var38 = 0.5;
                  }
                  if ((var37 == 10 ||
                    var37 == 129 ||
                    131 == var37 ||
                    var37 == 133 ||
                    var37 == 11 ||
                    var37 == 129 ||
                    var37 == 131 ||
                    var37 == 133) &&
                    (decompiledFrameRemainder1 = (var56.field_h != 0))) {
                    var40 = 0.5;
                  }
                  if (decompiledFrameRemainder1) {
                    var31 = var56.field_l.field_f + (double)var56.field_j.field_e;
                    var33 = (double)var56.field_j.field_g + var56.field_l.field_a;
                    if (var37 == 24 ||
                      var37 == 4) {
                      var33 = var33 + 1.0;
                      var31 = var31 + 1.0;
                    }
                    boolean decompiledFrameRemainder0 = true;
                    boolean decompiledFrameCompleted0 = true;
                    var25 = -var40 + var33;
                    var29 = var33 + var40;
                    var23 = var31 - var38;
                    var27 = var31 + var38;
                    var42 = 0;
                    if (var56.field_u != null) {
                      var43 = -var9 + var16;
                      var45 = var18 - var11;
                      var47 = -(var56.field_u.field_z >> 1) + (int)(var31 * 24.0);
                      var48 = -(var56.field_u.field_A >> 1) + (int)(var33 * 24.0);
                      var49 = 0.0;
                      while (1.0 > var49) {
                        if (var42 != 0) {
                          decompiledFrameCompleted0 = false;
                          break;
                        }
                        var51 = (int)(24.0 * (var9 + var43 * var49));
                        var52 = (int)((var49 * var45 + var11) * 24.0);
                        stackIn_59_0 = (!var56.field_u.isOpaqueAt(var47, var48, var51, var52)) ? 0 : 1;
                        var42 = stackIn_59_0;
                        if (var42 != 0) {
                          var9 = var9 + var43 * var49;
                          var11 = var11 + var45 * var49;
                        }
                        var49 = var49 + 0.05;
                      }
                      decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
                    }
                    if ((decompiledFrameRemainder0) &&
                      (decompiledFrameCompleted0)) {
                      if (!HostileRevenantMissionScript.segmentsIntersectStrictly(var25, (byte) 43, var29, var16, var23, var11, var27, var18, var9)) {
                        stackIn_69_0 = (HostileRevenantMissionScript.segmentsIntersectStrictly(var29, (byte) 43, var25, var16, var23, var11, var27, var18, var9)) ? 1 : 0;
                      } else {
                        stackIn_69_0 = 1;
                      }
                      var42 = stackIn_69_0;
                    }
                    if (var42 != 0) {
                      var4_double = (-var31 + var9) * (-var31 + var9) + (-var33 + var11) * (var11 - var33);
                      if (var21 > var4_double) {
                        var20 = var56;
                        var21 = var4_double;
                      }
                    }
                  }
                }
              }
              if (var20 == null) {
                var55 = (WorldEntity) null;
                LabeledWidgetContainer.playEntityDefeatSound((WorldEntity) null, -29966);
                break;
              }
              stackIn_81_0 = (((WorldEntity) (var20)).field_I <= 0) ? 0 : 1;
              var35Lifetime1 = stackIn_81_0;
              if (((WorldEntity) (var20)).canTakeDamageFrom(var6, -125)) {
                if (((WorldEntity) (var20)).field_i != 5 &&
                  ((WorldEntity) (var20)).field_i != 22) {
                  var36_int = var6;
                  if (18 == var36_int) {
                    ((WorldEntity) (var20)).field_K = var7;
                    ((WorldEntity) (var20)).field_I = ((WorldEntity) (var20)).field_I - 4;
                    ((WorldEntity) (var20)).field_t = 5;
                  } else {
                    if (var36_int != 23) {
                      if (var36_int != 20) {
                        ((WorldEntity) (var20)).field_I = ((WorldEntity) (var20)).field_I - 1;
                      } else {
                        ((WorldEntity) (var20)).field_I = ((WorldEntity) (var20)).field_I - 2;
                      }
                    } else {
                      ((WorldEntity) (var20)).field_I = ((WorldEntity) (var20)).field_I - 8;
                      LogoMeshMaterial.spawnRadialEffects(17, param0.field_j, true, 16, param0.field_l, 4);
                    }
                  }
                  if (((WorldEntity) (var20)).field_b &&
                    ((WorldEntity) (var20)).field_I > 0) {
                    StartupAudioAndSamplePlayback.playSoundEffect(8, MeshFaceBucketsAndSoundEffects.field_c, 1, true);
                  }
                }
                if (((WorldEntity) (var20)).field_b) {
                  fieldTemp$0 = LoginPanelAndScoreState.field_c;
                  LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                  var57 = AlphaWidgetContainer.field_F[fieldTemp$0];
                  var36 = var57;
                  var36.field_i = 36;
                  var57.field_j.copyCoordinatesFrom((byte) 46, ((WorldEntity) (var20)).field_j);
                  var57.field_l.copyFrom(((WorldEntity) (var20)).field_l, -28860);
                  var57.field_l.field_a = var57.field_l.field_a - 0.5;
                  var57.field_l.field_f = var57.field_l.field_f - 0.5;
                  var36.field_c = var7;
                  if (((WorldEntity) (var20)).field_i == 4 ||
                    ((WorldEntity) (var20)).field_i == 24) {
                    var57.field_l.field_a = var57.field_l.field_a + 1.0;
                    var57.field_l.field_f = var57.field_l.field_f + 1.0;
                  }
                  var57.field_l.offsetAlongHeading(15, (byte) 94, var7);
                  var57.normalizeGridCoordinates(8573);
                  var36.field_e = 8;
                }
              }
              ((WorldEntity) (var20)).field_F = 255;
              param0.field_e = 1;
              if (0 > ((WorldEntity) (var20)).field_I) {
                ((WorldEntity) (var20)).field_I = 0;
              }
              if (null != ((WorldEntity) (var20)).field_u) {
                param0.field_l.field_f = var9 - (double)(int)var9;
                param0.field_l.field_a = var11 - (double)(int)var11;
                param0.field_j.field_g = (int)var11;
                param0.field_j.field_e = (int)var9;
                param0.field_l.offsetAlongHeading(var21 * 2.0, param0.field_c, 105);
              } else {
                param0.normalizeSubtilePosition((byte) 117);
                param0.field_c = 255.0 * Math.random();
                param0.field_j.field_g = ((WorldEntity) (var20)).field_j.field_g;
                param0.field_j.field_e = ((WorldEntity) (var20)).field_j.field_e;
                param0.field_l.field_f = -0.5 + (((WorldEntity) (var20)).field_l.field_f + Math.random());
                param0.field_l.field_a = ((WorldEntity) (var20)).field_l.field_a + Math.random() - 0.5;
              }
              if (((WorldEntity) (var20)).field_I <= 0) {
                if (((WorldEntity) (var20)).field_b &&
                  var35Lifetime1 != 0 &&
                  ((WorldEntity) (var20)).field_i != 27) {
                  if (var6 == 18) {
                    dupTemp$1 = ValidationStatusWidget.field_U[0] + 1;
                    ValidationStatusWidget.field_U[0] = dupTemp$1;
                    if (dupTemp$1 == 30) {
                      LinkTextWidgetRenderer.unlockAchievement(250, (byte) -123, 5);
                    }
                  } else {
                    ValidationStatusWidget.field_U[5] = ValidationStatusWidget.field_U[5] + 1;
                  }
                }
                param0.field_i = 3;
              }
              LabeledWidgetContainer.playEntityDefeatSound((WorldEntity) (var20), -29966);
              if (((WorldEntity) (var20)).field_i != 5 &&
                !((WorldEntity) (var20)).isTypeSixEffect(6) &&
                ((WorldEntity) (var20)).field_i != 22) {
                break;
              }
              if (PendingByteArrayRead.field_l != 1) {
                break;
              }
              RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[11], 100, EncodedNameCredentials.field_i);
              break;
            }
          }
          if (param0.field_e > 0) {
            param0.field_e = param0.field_e + 1;
          }
          if (param0.field_e > 32) {
            param0.field_i = -1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_137_0 = var4;
          stackIn_137_1 = new StringBuilder().append("pa.V(");
          if (param0 == null) {
            stackIn_138_2 = "null";
          } else {
            stackIn_138_2 = "{...}";
          }
          stackIn_140_1 = ((StringBuilder) (Object) stackIn_137_1).append(stackIn_138_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_141_2 = "null";
          } else {
            stackIn_141_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_137_0), ((StringBuilder) (Object) stackIn_140_1).append(stackIn_141_2).append(',').append(param3).append(')').toString());
        }
    }

    final void onMissionPickupCollected(int param0, WorldObject param1) {
        int var4 = 0;
        int var3_int = 0;
        int var5 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          var3_int = -113 % ((param0 - 36) / 63);
          for (var4 = 0; var4 < this.field_g.length; var4++) {
            this.field_g[var4].field_a = 2;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("pa.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearLockdownSprites(int param0) {
        field_i = (RgbSprite[][]) null;
        if (param0 <= 118) {
          CipherPacketBuffer var2 = (CipherPacketBuffer) null;
          LockdownMissionScript.readPackedShortArray((byte) 6, (short[]) null, 99, (CipherPacketBuffer) null);
        }
    }

    final static RgbSprite[] buildDecodedRgbSpriteFrames(int param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = HostileSpawn.field_I ? 1 : 0;
        RgbSprite[] var1 = new RgbSprite[AsyncUrlDownload.field_c];
        for (var2 = 0; var2 < AsyncUrlDownload.field_c; var2++) {
          var3 = TextInputField.field_X[var2] * ConfirmedEmailAvailabilityValidator.field_r[var2];
          var4 = StartupResourceLoadTracker.field_e[var2];
          var5 = new int[var3];
          for (var6 = 0; var6 < var3; var6++) {
            var5[var6] = WhirlpoolHasher.field_d[PcmOutputWorker.bitwiseAnd((int) var4[var6], 255)];
          }
          var1[var2] = new RgbSprite(RadialSelectorRenderer.field_a, GameCanvas.field_e, ScrollableMenuPane.field_Jb[var2], LabeledWidgetContainer.field_O[var2], TextInputField.field_X[var2], ConfirmedEmailAvailabilityValidator.field_r[var2], var5);
        }
        if (param0 != 14) {
          field_d = true;
        }
        PendingByteArrayRead.clearSpriteDecodeStaging(param0 + 101);
        return var1;
    }

    final void initializeMission(int param0) {
        GridPoint[] var2;
        int var3;
        int var4;
        int var8;
        GridPoint[] var9;
        GridPoint[] var5;
        int var6;
        GridPoint var7;
        int var10;
        int var4Lifetime1;
        var8 = HostileSpawn.field_I ? 1 : 0;
        var9 = new GridPoint[5];
        var2 = var9;
        var9[0] = new GridPoint(AccountSessionSnapshot.field_a.field_v[2], AccountSessionSnapshot.field_a.field_v[3]);
        var9[1] = new GridPoint(AccountSessionSnapshot.field_a.field_v[6], AccountSessionSnapshot.field_a.field_v[7]);
        var9[2] = new GridPoint(AccountSessionSnapshot.field_a.field_v[8], AccountSessionSnapshot.field_a.field_v[9]);
        var9[3] = new GridPoint(AccountSessionSnapshot.field_a.field_v[16], AccountSessionSnapshot.field_a.field_v[17]);
        var9[4] = new GridPoint(AccountSessionSnapshot.field_a.field_v[18], AccountSessionSnapshot.field_a.field_v[19]);
        this.field_m = new WorldEntity[5];
        var3 = 0;
        this.field_g = new MissionTextPrompt[this.field_m.length];
        for (var4 = 0; ProxySocketFactory.field_j > var4; var4++) {
          if (DropTargetWidgetContainer.isDoorOrBarrierTileType(TextHotspotBounds.field_m[var4].field_i, 1)) {
            var5 = var9;
            var6 = 0;
            while (var6 < var5.length) {
              var7 = var5[var6];
              if (ByteStorage.chebyshevDistance(TextHotspotBounds.field_m[var4].field_j, var7, -28835) > 1) {
                var6++;
                continue;
              }
              TextHotspotBounds.field_m[var4].field_N = true;
              this.field_m[var3] = TextHotspotBounds.field_m[var4];
              this.field_g[var3] = new MissionTextPrompt(AudioPresetFader.field_b, 0, 0);
              var3++;
              break;
            }
          }
        }
        SocketArchiveNetworkClient.field_y = new GridPoint[6];
        SocketArchiveNetworkClient.field_y[0] = new GridPoint(AccountSessionSnapshot.field_a.field_v[0], AccountSessionSnapshot.field_a.field_v[1]);
        SocketArchiveNetworkClient.field_y[1] = new GridPoint(AccountSessionSnapshot.field_a.field_v[4], AccountSessionSnapshot.field_a.field_v[5]);
        SocketArchiveNetworkClient.field_y[2] = new GridPoint(AccountSessionSnapshot.field_a.field_v[10], AccountSessionSnapshot.field_a.field_v[11]);
        SocketArchiveNetworkClient.field_y[3] = new GridPoint(AccountSessionSnapshot.field_a.field_v[12], AccountSessionSnapshot.field_a.field_v[13]);
        SocketArchiveNetworkClient.field_y[4] = new GridPoint(AccountSessionSnapshot.field_a.field_v[14], AccountSessionSnapshot.field_a.field_v[15]);
        SocketArchiveNetworkClient.field_y[5] = new GridPoint(AccountSessionSnapshot.field_a.field_v[20], AccountSessionSnapshot.field_a.field_v[21]);
        var10 = param0;
        var4Lifetime1 = var10;
        while (var10 < 5) {
          this.field_h[var10] = new ObjectiveWaypointIndicator(SocketArchiveNetworkClient.field_y[var10 + 1]);
          var10++;
        }
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(10, param0 ^ 1);
        LabeledWidgetContainer.field_E.setCoordinates(-1, 8360, -1);
        this.field_j = new MissionTextPrompt(GameMenuController.field_B, 0, 0, 200, false);
        this.field_j.field_l = 0;
        this.field_k = new MissionTextPrompt(AccountServiceResult.field_h, 0, 0, 200, false);
        this.field_k.field_l = 0;
        this.field_f = new MissionTextPrompt(StandardContentDialog.field_lb, 0, 0, 200, false);
        this.field_f.field_l = SocketArchiveNetworkClient.field_y[0].field_e * 24 - 100;
        this.field_f.field_d = SocketArchiveNetworkClient.field_y[0].field_g * 24 + 60;
        this.field_e = new MissionTextPrompt(ProxyAuthenticationRequiredException.field_d, 0, 0, 200, false);
        this.field_e.field_l = 0;
    }

    final boolean drawMarkersAndAllowDefaultOverlay(int param0) {
        int var4 = 0;
        int var2;
        ObjectiveWaypointIndicator[] var3;
        ObjectiveWaypointIndicator var5;
        int var6;
        boolean stackIn_14_0 = false;
        var6 = HostileSpawn.field_I ? 1 : 0;
        var2 = -86 / ((param0 - 38) / 53);
        if (10 != StatefulWidgetRenderer.field_t) {
          stackIn_14_0 = (ClientLookupTables.field_d != WeightedObjectCache.field_i);
          return stackIn_14_0;
        }
        if (100 >= ReflectionCheckRequest.field_u) {
          return false;
        }
        var3 = this.field_h;
        for (var4 = 0; var3.length > var4; var4++) {
          var5 = var3[var4];
          if (var5.field_d.field_e >= 0) {
            var5.drawWaypoint((byte) -46);
          }
        }
        return false;
    }

    final void updateMission(int param0) {
        int var8 = 0;
        int stackIn_10_0 = 0;
        int stackIn_10_1 = 0;
        double stackIn_24_0 = 0.0;
        int stackIn_25_1 = 0;
        GridPoint var3;
        int var4;
        int var5;
        int var6;
        int var7_int;
        WorldEntity var7;
        double var8_double;
        double var10;
        int var12;
        WorldEntity var13;
        int var4Lifetime1;
        int var7_intLifetime1;
        var12 = HostileSpawn.field_I ? 1 : 0;
        if (param0 != -1) {
          return;
        }
        regionExit1: {
          var13 = TextHotspotBounds.field_m[0];
          var3 = var13.field_j;
          if (StatefulWidgetRenderer.field_t == 10) {
            LabeledWidgetContainer.field_E.setCoordinates(-1, 8360, -1);
            var5 = 0;
            var6 = -1;
            for (var7_int = 1; var7_int <= 5; var7_int++) {
              stackIn_10_0 = 0;
              stackIn_10_1 = SocketArchiveNetworkClient.field_y[var7_int].field_e;
              if (stackIn_10_0 <= stackIn_10_1) {
                var4 = SocketArchiveNetworkClient.manhattanDistance(var3, (byte) -110, SocketArchiveNetworkClient.field_y[var7_int]);
                if (var4 >= 2) {
                  var5 = 1;
                } else {
                  var6 = var7_int;
                }
              }
            }
            if (var6 >= 0) {
              var7_intLifetime1 = 0;
              var8_double = (double)(1 + SocketArchiveNetworkClient.field_y[var6].field_e);
              var10 = 0.5 + (double)SocketArchiveNetworkClient.field_y[var6].field_g;
              if (var6 == 1) {
                var10 = var10 + 0.5;
                var7_intLifetime1 = 64;
                var8_double = var8_double - 0.5;
              }
              stackIn_24_0 = var8_double;
              if (var5 == 0) {
                stackIn_25_1 = 1;
              } else {
                stackIn_25_1 = 0;
              }
              LoginCredentials.startScriptedPlayerSequence(stackIn_24_0, stackIn_25_1, var10, true, var7_intLifetime1);
              SocketArchiveNetworkClient.field_y[var6].field_e = -1;
            }
            if (!MedicalMissionScript.field_h) {
              for (var8 = 0; this.field_m.length > var8; var8++) {
                var7 = this.field_m[var8];
                if (var7.field_N) {
                  if (0 >= var7.field_I) {
                    var7.field_N = false;
                  } else {
                    var4Lifetime1 = SocketArchiveNetworkClient.manhattanDistance(var3, (byte) -115, var7.field_j);
                    if (var4Lifetime1 < 4) {
                      if (DiskArchiveRequest.isDoorSegmentType(var7.field_i, true)) {
                        if (var7.field_j.field_e < var3.field_e) {
                          this.field_g[var8].field_l = -this.field_g[var8].field_m - 24 + var7.field_j.field_e * 24;
                        } else {
                          this.field_g[var8].field_l = 24 + 24 * var7.field_j.field_e;
                        }
                        this.field_g[var8].field_d = -30 + var7.field_j.field_g * 24;
                      } else {
                        if (var7.field_j.field_g >= var3.field_g) {
                          this.field_g[var8].field_d = 24 * var7.field_j.field_g + this.field_g[var8].field_h;
                        } else {
                          this.field_g[var8].field_d = -this.field_g[var8].field_h - 24 + var7.field_j.field_g * 24;
                        }
                        this.field_g[var8].field_l = var7.field_j.field_e * 24 - 100;
                      }
                      this.field_g[var8].field_a = 1;
                    }
                  }
                }
              }
            }
            if (var5 != 0) {
              if (((0 == this.field_j.field_l)) &&
                (!(!MedicalMissionScript.field_h))) {
                this.field_j.field_d = var3.field_g * 24 - 100;
                this.field_j.field_l = var3.field_e * 24;
              }
              break regionExit1;
            }
            if (ClientLookupTables.field_d != WeightedObjectCache.field_i) {
              CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
              LabeledWidgetContainer.field_E.copyCoordinatesFrom((byte) 46, SocketArchiveNetworkClient.field_y[0]);
              this.field_k.field_d = -this.field_k.field_h + var3.field_g * 24 - 60;
              this.field_k.field_l = 24 * var3.field_e - 100;
            } else {
              if (((0 == this.field_j.field_l)) &&
                (!(!MedicalMissionScript.field_h))) {
                this.field_j.field_d = var3.field_g * 24 - 100;
                this.field_j.field_l = var3.field_e * 24;
              }
              break regionExit1;
            }
          }
          if (0 == this.field_j.field_l &&
            MedicalMissionScript.field_h) {
            this.field_j.field_d = var3.field_g * 24 - 100;
            this.field_j.field_l = var3.field_e * 24;
          }
        }
        if (this.field_e.field_l == 0 &&
          VolumeRampingMidiPcmStream.field_Q[7]) {
          this.field_e.field_d = -180 + var3.field_g * 24;
          this.field_e.field_l = -60 + var3.field_e * 24;
        }
        if (StatefulWidgetRenderer.field_t == 0) {
          super.updateMission(-1);
        }
    }

    final void drawMissionPrompts(byte param0) {
        int var3 = 0;
        int var2;
        int var4;
        int var2Lifetime1;
        var4 = HostileSpawn.field_I ? 1 : 0;
        if (MedicalMissionScript.field_h) {
          var2 = MissionMap.field_A.stringWidth(FieldValidationStatus.field_e[11]) + 10;
          SoftwareRasterizer.fillRectangleAlpha(100, 40, var2, 20, 0, 128);
          SoftwareRasterizer.drawRectangleOutline(100, 40, var2, 20, 16776960);
          MissionMap.field_A.drawString(FieldValidationStatus.field_e[11], 105, 55, 16776960, -1);
        }
        if (this.field_j.field_l > 0 &&
          !this.field_j.drawIfVisible((byte) -75)) {
          this.field_j.field_l = -1;
        }
        if (0 < this.field_k.field_l &&
          !this.field_k.drawIfVisible((byte) -77)) {
          this.field_k.field_l = -1;
        }
        var2Lifetime1 = 84 / ((param0 + 48) / 38);
        if (ReflectionCheckRequest.field_u > 50 &&
          this.field_f.field_l > 0 &&
          !this.field_f.drawIfVisible((byte) -120)) {
          this.field_f.field_l = -1;
        }
        if (0 >= this.field_e.field_l) {
          for (var3 = 0; this.field_g.length > var3; var3++) {
            if (this.field_m[var3].field_I <= 0) {
              this.field_g[var3].field_a = 2;
            }
            if (this.field_g[var3].field_a == 1 &&
              !this.field_g[var3].drawIfVisible((byte) -112)) {
              this.field_g[var3].field_a = 0;
            }
          }
        } else {
          if (!this.field_e.drawIfVisible((byte) -118)) {
            this.field_e.field_l = -1;
          }
        }
    }

    final static short[] readPackedShortArray(byte param0, short[] param1, int param2, CipherPacketBuffer param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        short[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          var4_int = param3.readBits(param2, true);
          if (var4_int == 0) {
            return null;
          }
          if (param1 == null ||
            var4_int != param1.length) {
            param1 = new short[var4_int];
          }
          var5 = param3.readBits(4, true);
          var6 = (short)param3.readBits(16, true);
          if (var5 <= 0) {
            for (var7 = 0; var4_int > var7; var7++) {
              param1[var7] = (short)var6;
            }
          } else {
            for (var7 = 0; var4_int > var7; var7++) {
              param1[var7] = (short)(var6 + param3.readBits(var5, true));
            }
          }
          if (param0 != 87) {
            LockdownMissionScript.countSetBits((byte) 98, 124);
          }
          stackIn_18_0 = (short[]) (param1);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("pa.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final boolean isDoorLocked(WorldEntity param0, byte param1) {
        RuntimeException var3 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -5) {
            this.field_g = (MissionTextPrompt[]) null;
          }
          stackIn_6_0 = (param0.field_N) && (!MedicalMissionScript.field_h);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("pa.P(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final void onMissionEnded(int param0) {
        if (!MedicalMissionScript.field_h) {
          LinkTextWidgetRenderer.unlockAchievement(233, (byte) -120, 22);
        }
        if (param0 != 0) {
          this.initializeMission(-21);
        }
    }

    final static int countSetBits(byte param0, int param1) {
        param1 = ((-1431655766 & param1) >>> 1) + (1431655765 & param1);
        param1 = (param1 >>> 2 & -214748365) + (param1 & 858993459);
        param1 = 252645135 & param1 + (param1 >>> 4);
        param1 = param1 + (param1 >>> 8);
        param1 = param1 + (param1 >>> 16);
        if (param0 != -19) {
          return -89;
        }
        return param1 & 255;
    }

    public LockdownMissionScript() {
        this.field_h = new ObjectiveWaypointIndicator[5];
    }

    static {
        field_d = false;
        field_l = 0;
    }
}
