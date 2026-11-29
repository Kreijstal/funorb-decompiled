/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static String field_q;
    static int[] field_r;
    private String field_p;
    private MatchingFieldValidator field_o;
    private boolean field_s;

    final static void checkEffectDrawGuard(int param0, int param1, int param2, WorldObject param3) {
        try {
          int var4_int = 5 % ((89 - param1) / 34);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "hd.F(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void loadStartupLogoMeshes(ResourceArchive param0, boolean param1) {
        int var3 = 0;
        int var4 = 0;
        LogoMesh var5 = null;
        int[] var6 = null;
        int var7 = 0;
        CipherPacketBuffer var8 = null;
        int var9 = 0;
        CipherPacketBuffer var10 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var4Lifetime1;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          var8 = new CipherPacketBuffer(param0.getFileByName("", "logo.fo3d", 0));
          var10 = var8;
          var3 = var10.readUnsignedByte(32270);
          var10.beginBitAccess(false);
          TextLayout.field_f = StartupProgressAndMeshMaterials.decodeLogoMeshMaterials(param1, var10);
          ValidationStatusIcon.field_J = new LogoMesh[var3];
          ClientLookupTables.field_f = new int[var3][];
          for (var4 = 0; var4 < var3; var4++) {
            ValidationStatusIcon.field_J[var4] = LogoMeshDecoder.decodeLogoMesh(4, var8);
          }
          var10.endBitAccess(-28);
          var9 = 0;
          var4Lifetime1 = var9;
          while (var3 > var9) {
            var5 = ValidationStatusIcon.field_J[var9];
            var5.scaleVertices(6, 6, (byte) 40, 1, 6);
            var5.computeVertexBounds(-128);
            var6 = new int[]{var5.field_J + var5.field_d >> 1, var5.field_C + var5.field_a >> 1, var5.field_t + var5.field_D >> 1};
            ClientLookupTables.field_f[var9] = var6;
            var5.translateVertices(-var6[0], (byte) -85, -var6[1], -var6[2]);
            var9++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("hd.G(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearEmailAndEntityStatics(int param0) {
        if (param0 != -1) {
          WorldEntity var2 = (WorldEntity) null;
          ConfirmedEmailAvailabilityValidator.updateEntityMovementAndInteractions(-95, -103, (WorldEntity) null, -61, 40);
        }
        field_q = null;
        field_r = null;
    }

    final static void updateMissionEntities(byte param0, GridPoint param1) {
        SubtilePosition dupTemp$2 = null;
        WorldEntity dupTemp$0 = null;
        WorldEntity dupTemp$1 = null;
        int stackIn_116_0 = 0;
        boolean stackIn_161_0 = false;
        RuntimeException stackIn_367_0 = null;
        StringBuilder stackIn_367_1 = null;
        String stackIn_368_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        WorldEntity var5 = null;
        GridPoint var6 = null;
        int var7 = 0;
        int[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        GridPoint var15_ref_oc = null;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        SubtilePosition var20 = null;
        double var21 = 0.0;
        double var23 = 0.0;
        int var25 = 0;
        int var26 = 0;
        double var26_double = 0.0;
        int var27 = 0;
        double var28_double = 0.0;
        int var28 = 0;
        int var29 = 0;
        double var30_double = 0.0;
        int var30 = 0;
        double var32 = 0.0;
        double var34 = 0.0;
        double var36 = 0.0;
        int var38 = 0;
        WorldEntity var39 = null;
        GridPoint var40 = null;
        int[] var41 = null;
        SceneryObject var43 = null;
        int[] var44 = null;
        int[] var47 = null;
        WorldEntity var39Lifetime1;
        WorldEntity var39Lifetime2;
        int var13Lifetime1;
        int var13Lifetime2;
        int var13Lifetime3;
        int var14Lifetime1;
        int var14Lifetime2;
        int var16Lifetime1;
        int var17Lifetime1;
        var38 = HostileSpawn.field_I ? 1 : 0;
        try {
          var40 = new GridPoint();
          SpriteSheetAndEffectSupport.field_c = 0;
          DisplayMode.field_f = 0;
          FullscreenStatusDialog.field_db = 0;
          WeightedCacheEntry.field_q = 0;
          MissionSelectAndCp1252Support.field_b = 0;
          var3 = ProxySocketFactory.field_j;
          var4 = AccountSessionSnapshot.field_a.field_d;
          var5 = TextHotspotBounds.field_m[0];
          var39 = var5;
          var39Lifetime1 = var5;
          var6 = var5.field_j;
          var7 = var6.getClampedTileIndex(-4);
          var47 = AccountSessionSnapshot.field_a.field_f;
          var44 = AccountSessionSnapshot.field_a.field_c;
          var41 = var44;
          var9 = var41;
          var10 = var6.field_e;
          var11 = var6.field_g;
          if (param0 != 61) {
            field_q = (String) null;
          }
          if (MusicPatchNode.field_q > 0) {
            MusicPatchNode.field_q = MusicPatchNode.field_q - 1;
          }
          var12 = 0;
          for (var13 = 0; var3 > var13; var13++) {
            var9[TextHotspotBounds.field_m[var13].field_j.getClampedTileIndex(-4)] = 0;
          }
          for (var13Lifetime1 = 0; var3 > var13Lifetime1; var13Lifetime1++) {
            boolean decompiledFrameRemainder0 = true;
            var39Lifetime2 = TextHotspotBounds.field_m[var13Lifetime1];
            if (var39Lifetime2 != null) {
              if (var39Lifetime2.field_i == 8) {
                var12 = 1;
              }
              var39Lifetime2.normalizeSubtilePosition((byte) 117);
              var15_ref_oc = var39Lifetime2.field_j;
              var16 = var15_ref_oc.getClampedTileIndex(-4);
              var17 = -var10 + var15_ref_oc.field_e;
              var18 = -var11 + var15_ref_oc.field_g;
              if (0 > var17) {
                var17 = -var17;
              }
              if (0 > var18) {
                var18 = -var18;
              }
              var19 = var18 + var17;
              if (var19 <= 50) {
                if (FieldValidationStatus.field_c == 0 &&
                  StatefulWidgetRenderer.field_t == 4 &&
                  var39Lifetime2.field_i == 125 &&
                  var19 < 5) {
                  var5.field_c = ProxySocketFactory.getHeadingBetweenPoints((double)var10, (double)LabeledWidgetContainer.field_E.field_e, 16, (double)var11, (double)LabeledWidgetContainer.field_E.field_g);
                  LoginCredentials.startScriptedPlayerSequence(81.5, 1, 37.0, true, 64);
                  CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                }
                regionExit1: {
                  var39Lifetime2.field_G = 0;
                  var20 = var5.field_l;
                  var21 = var20.field_f;
                  var23 = var20.field_a;
                  var26 = var39Lifetime2.field_i;
                  if (var26 == 0) {
                    var26_double = var21 + (double)var10 - 0.5;
                    var28_double = -0.5 + ((double)var11 + var23);
                    var30_double = StartupProgressAndMeshMaterials.tileXToScreenX(var26_double, -4);
                    var32 = TextInputField.tileYToScreenY(param0 ^ 37, var28_double);
                    var34 = 1.0 + Math.atan2((double)(-MousePositionAndCp1252Input.field_c) + var30_double, (double)(-CachedArchiveSource.field_m) + var32) * 128.0 / 3.141592653589793;
                    if (MusicPatchPcmStream.field_l) {
                      var34 = 0.0;
                    }
                    if (2 == AccountSessionSnapshot.field_a.field_y[var7]) {
                      FullscreenFocusCanvas.field_d = 0;
                    }
                    var36 = var34 - var39Lifetime2.field_c;
                    if (128.0 <= var36) {
                      var36 = var36 - 256.0;
                    }
                    if (var36 < -128.0) {
                      var36 = var36 + 256.0;
                    }
                    boolean decompiledFrameRemainder1 = true;
                    var36 = Math.abs(var36);
                    if (WeightedObjectCache.field_i != ClientLookupTables.field_d && (!(ByteArrayPoolSupport.field_i < 0) ||
                      MousePositionAndCp1252Input.field_c != GameCanvas.field_g ||
                      DiskArchiveRequest.field_A != CachedArchiveSource.field_m ||
                      32.0 < Math.abs(var36))) {
                      var39Lifetime2.turnTowardHeading(param0 + 164, var34, 8);
                      if (var36 > 1.0) {
                        GameCanvas.field_g = -2;
                      } else {
                        GameCanvas.field_g = MousePositionAndCp1252Input.field_c;
                        DiskArchiveRequest.field_A = CachedArchiveSource.field_m;
                      }
                      decompiledFrameRemainder1 = false;
                    }
                    else {
                      DiskArchiveRequest.field_A = CachedArchiveSource.field_m;
                      GameCanvas.field_g = MousePositionAndCp1252Input.field_c;
                    }
                    if (LabeledWidgetContainer.field_H != 2 &&
                      LabeledWidgetContainer.field_H != 3) {
                      stackIn_116_0 = 2;
                    } else {
                      stackIn_116_0 = 1;
                    }
                    var25 = stackIn_116_0;
                    if (PasswordTextWidgetRenderer.field_A == ClientLookupTables.field_d) {
                      var25 = 5;
                    }
                    if (var39Lifetime2.field_p >= var25) {
                      GameMenuInputDispatcher.field_b = GameMenuInputDispatcher.field_b + 1;
                      var39Lifetime2.field_z = var39Lifetime2.field_z + 1;
                      var39Lifetime2.field_p = 0;
                      if (MenuWidgetNode.field_q.length <= var39Lifetime2.field_z) {
                        var39Lifetime2.field_z = 0;
                      }
                      if (ReflectionCheckRequest.field_p[LabeledWidgetContainer.field_H] != null &&
                        GameMenuInputDispatcher.field_b >= ReflectionCheckRequest.field_p[LabeledWidgetContainer.field_H].length) {
                        GameMenuInputDispatcher.field_b = 0;
                      }
                      WeightedObjectCache.field_b = WeightedObjectCache.field_b + 1;
                      if (WeightedObjectCache.field_i == ClientLookupTables.field_d &&
                        ClientLookupTables.field_d.length <= WeightedObjectCache.field_b) {
                        WeightedObjectCache.field_b = 0;
                        ClientLookupTables.field_d = PasswordTextWidgetRenderer.field_A;
                      } else {
                        if (null != ClientLookupTables.field_d &&
                          WeightedObjectCache.field_b >= ClientLookupTables.field_d.length) {
                          WeightedObjectCache.field_b = 0;
                        }
                      }
                    }
                  } else {
                    if (var26 != 30) {
                      if (var26 == 18) {
                        if (!var39Lifetime2.field_n && (!(0 >= AccountSessionSnapshot.field_a.field_i[var16]) ||
                          !(0 >= AccountSessionSnapshot.field_a.field_i[var16 - 1]) ||
                          !(0 >= AccountSessionSnapshot.field_a.field_i[var16 - AccountSessionSnapshot.field_a.field_d - 1]))) {
                          var39Lifetime2.field_n = true;
                          if (0 == RegistrationAgreementPane.field_K) {
                            var26 = EncodedNameCredentials.field_i;
                            RegistrationAgreementPane.field_K = (int)(Math.random() * 50.0) + 20;
                            if (var17 >= 4 ||
                              var18 >= 4) {
                              var26 = var26 / 2;
                            }
                            FullscreenStatusDialog.playSoundSampleVariant(var26, (byte) 29, 18, MeshFaceBucketsAndSoundEffects.field_c, 3);
                          }
                        }
                        if (!var39Lifetime2.field_n) {
                          MenuWidgetNode.advanceStationaryEntityAnimation(param1, (byte) 44, var13Lifetime1, var40);
                        } else {
                          EntityMovementAndScoreRequests.updateMissionEntityMovement(-90, var13Lifetime1, param1, var40);
                        }
                      } else {
                        if (var26 == 27) {
                          if (!var39Lifetime2.field_n) {
                            if (StartupProgressAndMeshMaterials.isMarkedTileNearPlayer(var16, var15_ref_oc.field_g, -122, var15_ref_oc.field_e) ||
                              StartupProgressAndMeshMaterials.isMarkedTileNearPlayer(var16 - 1, var15_ref_oc.field_g, -112, -1 + var15_ref_oc.field_e) ||
                              StartupProgressAndMeshMaterials.isMarkedTileNearPlayer(var16 - 1 - AccountSessionSnapshot.field_a.field_d, var15_ref_oc.field_g - 1, -94, -1 + var15_ref_oc.field_e) ||
                              StartupProgressAndMeshMaterials.isMarkedTileNearPlayer(-AccountSessionSnapshot.field_a.field_d + var16, var15_ref_oc.field_g - 1, -124, var15_ref_oc.field_e)) {
                              StartupAudioAndSamplePlayback.playSoundEffect(3, MeshFaceBucketsAndSoundEffects.field_c, 28, true);
                              var39Lifetime2.field_n = true;
                            }
                          } else {
                            stackIn_161_0 = (6 != MissionSelectionAndResourceAccess.field_c);
                            AccountNameAvailabilityValidator.field_o = stackIn_161_0;
                            EntityMovementAndScoreRequests.updateMissionEntityMovement(-126, var13Lifetime1, param1, var40);
                          }
                        } else {
                          if (var26 != 1 &&
                            var26 != 19) {
                            if (225 == var26) {
                              if (var39Lifetime2.field_I > 0 &&
                                AccountSessionSnapshot.field_a.field_i[var16] <= 0 &&
                                AccountSessionSnapshot.field_a.field_i[var16 - 1] <= 0 &&
                                AccountSessionSnapshot.field_a.field_i[-1 + (-AccountSessionSnapshot.field_a.field_d + var16)] <= 0) {
                                MenuWidgetNode.advanceStationaryEntityAnimation(param1, (byte) 124, var13Lifetime1, var40);
                                var44[var16] = 4;
                              } else {
                                var44[var16] = 0;
                                var39Lifetime2.initializeEntity(false, 0, 21963, 1, MissionSelectionAndResourceAccess.field_c, var15_ref_oc);
                              }
                            } else {
                              if (23 != var26 &&
                                var26 != 28) {
                                if (var26 == 24) {
                                  MusicPatchEnvelope.updateSpawnableEnemyState((byte) 126, var39Lifetime2, var16);
                                } else {
                                  if (var26 == 2) {
                                    MissionMusicFader.applyEnemyContactDamage(var23, var15_ref_oc, var10, var21, var39Lifetime2, param0 ^ -5, var11);
                                  } else {
                                    if (var26 != 25 &&
                                      var26 != 3) {
                                      if (var26 == 4) {
                                        WorldEntity.updateSpawnCluster(var39Lifetime2, var15_ref_oc, var11, var23, var10, var21, true);
                                      } else {
                                        if (var26 != 5 &&
                                          var26 != 22) {
                                          if (var26 == 6) {
                                            if (!(var39Lifetime2.field_I > 0)) {
                                              AccountServiceResult.replaceEntityWithExplosion(16, var39Lifetime2);
                                            }
                                          } else {
                                            if (var26 == 7) {
                                              if ((StatefulWidgetRenderer.field_t == 0 ||
                                                14 == StatefulWidgetRenderer.field_t ||
                                                StatefulWidgetRenderer.field_t == 17)) {
                                                var39Lifetime2.field_I = 10;
                                                var39Lifetime2.field_b = true;
                                                var39Lifetime2.field_i = 1;
                                                var39Lifetime2.field_C = Base37AccountNames.getAttackIntervalForEntityType(-28, var39Lifetime2.field_i);
                                              }
                                            } else {
                                              if (var26 == 8) {
                                                if (1 == FieldValidationStatus.field_c &&
                                                  MissionSelectionAndResourceAccess.field_c == -1) {
                                                  EntityMovementAndScoreRequests.updateMissionEntityMovement(-121, var13Lifetime1, param1, var40);
                                                } else {
                                                  if (null == PacketBuffer.field_p) {
                                                    NineSliceFrame.updateSpawnQueenMovement(var5, 5, var39Lifetime2);
                                                  } else {
                                                    LogoMeshMaterial.updateLinkedEntityMovement(param1, var40, var13Lifetime1, param0 ^ 61);
                                                  }
                                                }
                                              } else {
                                                if (var26 != 10 &&
                                                  var26 != 129 &&
                                                  var26 != 131 &&
                                                  var26 != 133) {
                                                  if (var26 != 11 &&
                                                    var26 != 128 &&
                                                    var26 != 130) {
                                                    if (var26 == 132) {
                                                      MissionScript.updateDoorState(var20, param0 ^ -120, var6, var39Lifetime2, true);
                                                    } else {
                                                      if (20 == var26) {
                                                        AccountHandshakeAndMissionMusic.updateThreeTileDoor(var44, var39Lifetime2, var4, var16, 0);
                                                      } else {
                                                        if (21 == var26) {
                                                          if (var39Lifetime2.field_I > 0) {
                                                            var44[var16] = 2;
                                                          } else {
                                                            if (var44[var16] == 2) {
                                                              var44[var16] = 0;
                                                            }
                                                            AccountSessionSnapshot.field_a.field_y[var16] = 146;
                                                            var39Lifetime2.field_i = -1;
                                                          }
                                                        } else {
                                                          if (var26 == 12) {
                                                            StartupResourceLoadTracker.advanceTimedEnemySpawn(var39Lifetime2, (byte) 113, var15_ref_oc);
                                                          } else {
                                                            if (var26 == 13) {
                                                              var44[var16] = 2;
                                                              var9[-1 + var16] = 2;
                                                              var9[var16 - var4] = 2;
                                                              var9[var16 - var4 - 1] = 2;
                                                            } else {
                                                              if (var26 == 14) {
                                                                var44[var16] = 2;
                                                                var9[-1 + var16] = 2;
                                                                var9[var16 - var4] = 2;
                                                                var9[var16 - var4 - 1] = 2;
                                                              } else {
                                                                if (15 == var26) {
                                                                  RadialSelectorRenderer.updateTwoTileObstacle(1, var44, var16, var39Lifetime2, var47);
                                                                } else {
                                                                  if (var26 != 16 &&
                                                                    229 != var26) {
                                                                    if (17 == var26) {
                                                                      var39Lifetime2.field_e = var39Lifetime2.field_e - 1;
                                                                      if (!(var39Lifetime2.field_e > -3000)) {
                                                                        var39Lifetime2.field_i = -1;
                                                                      }
                                                                      break regionExit1;
                                                                    }
                                                                    if (var26 != 227) {
                                                                      if (var26 == 226) {
                                                                        var39Lifetime2.field_e = var39Lifetime2.field_e - 1;
                                                                        if (!(var39Lifetime2.field_e > -3000)) {
                                                                          var39Lifetime2.field_i = -1;
                                                                        }
                                                                        break regionExit1;
                                                                      }
                                                                      if (var26 != 228 &&
                                                                        var26 != 232) {
                                                                        if (var26 == 125) {
                                                                          if (!(var39Lifetime2.field_I > 0)) {
                                                                            if (FieldValidationStatus.field_c == 0 &&
                                                                              0 == MissionSelectionAndResourceAccess.field_c) {
                                                                              var39Lifetime2.field_I = 100;
                                                                            } else {
                                                                              PowerLinkedEntitySupport.deactivatePowerLinkedEntity(var39Lifetime2, param0 ^ 46);
                                                                            }
                                                                          }
                                                                        } else {
                                                                          if (((231 == var26)) &&
                                                                            (!(var39Lifetime2.field_I > 0))) {
                                                                            var39Lifetime2.switchToDeathSprite((byte) 64);
                                                                            for (var26 = 0; var26 < 10; var26++) {
                                                                              TextHotspotBounds.field_m[ProxySocketFactory.field_j] = new WorldEntity(var39Lifetime2.field_j, 3, MissionSelectionAndResourceAccess.field_c);
                                                                              ProxySocketFactory.field_j = ProxySocketFactory.field_j + 1;
                                                                            }
                                                                            StartupAudioAndSamplePlayback.playSoundEffect(3, MeshFaceBucketsAndSoundEffects.field_c, 32, true);
                                                                            FullscreenStatusDialog.playSoundSampleVariant(EncodedNameCredentials.field_i * 3 / 2, (byte) 118, 47, MeshFaceBucketsAndSoundEffects.field_c, 3);
                                                                          }
                                                                        }
                                                                        break regionExit1;
                                                                      }
                                                                    }
                                                                  }
                                                                  var39Lifetime2.field_e = var39Lifetime2.field_e - 1;
                                                                  if (!(var39Lifetime2.field_e > -3000)) {
                                                                    var39Lifetime2.field_i = -1;
                                                                  }
                                                                }
                                                              }
                                                            }
                                                          }
                                                        }
                                                      }
                                                    }
                                                  } else {
                                                    MissionScript.updateDoorState(var20, param0 ^ -120, var6, var39Lifetime2, true);
                                                  }
                                                } else {
                                                  MissionScript.updateDoorState(var20, -125, var6, var39Lifetime2, false);
                                                }
                                              }
                                            }
                                          }
                                        } else {
                                          ProxyAuthenticationRequiredException.updateEnemyMovementAndAttack(var4, false, var6, var15_ref_oc, var16, var23, var40, var39Lifetime2, var21, var11, var10);
                                        }
                                      }
                                    } else {
                                      if (1 == FieldValidationStatus.field_c &&
                                        MissionSelectionAndResourceAccess.field_c == -1) {
                                        EntityMovementAndScoreRequests.updateMissionEntityMovement(-97, var13Lifetime1, param1, var40);
                                      } else {
                                        GrowableIntArray.updateRoamingEnemy(3, var39Lifetime2, var40, var6, var11, var10, var21, var5, var15_ref_oc, var23);
                                      }
                                    }
                                  }
                                }
                              } else {
                                if (((FieldValidationStatus.field_c == 1)) &&
                                  ((MissionSelectionAndResourceAccess.field_c == -1))) {
                                  EntityMovementAndScoreRequests.updateMissionEntityMovement(param0 - 185, var13Lifetime1, param1, var40);
                                }
                              }
                            }
                            break regionExit1;
                          }
                          EntityMovementAndScoreRequests.updateMissionEntityMovement(-90, var13Lifetime1, param1, var40);
                        }
                      }
                    } else {
                      var26 = var39Lifetime2.field_j.field_g * 24;
                      if (PendingByteArrayRead.field_p.field_g - 24 <= var26 &&
                        var26 < 480 + PendingByteArrayRead.field_p.field_g) {
                        AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c = 256.0 * Math.random();
                        AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j.copyCoordinatesFrom((byte) 46, var39Lifetime2.field_j);
                        AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.copyFrom(var39Lifetime2.field_l, -28860);
                        dupTemp$2 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l;
                        dupTemp$2.field_f = dupTemp$2.field_f + (Math.random() + -0.5);
                        AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_e = 0;
                        AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_h = 0;
                        AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_i = 6;
                        LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                      }
                      AccountSessionSnapshot.field_a.field_c[var39Lifetime2.field_j.getClampedTileIndex(FieldValidationStatus.bitwiseXor((int) param0, -63))] = 4;
                      if (0 == (TickCounterAndSoundEffects.field_c & 7)) {
                        var27 = (int)((-var39Lifetime2.field_l.field_f + (var21 + (double)var10 - (double)var15_ref_oc.field_e)) * 24.0);
                        var28 = (int)(24.0 * (var23 + (double)var11 - (double)var15_ref_oc.field_g - var39Lifetime2.field_l.field_a));
                        var29 = (int)Math.sqrt((double)(var27 * var27 + var28 * var28));
                        if (var29 <= 400) {
                          var30 = 400 - var29;
                          if (SpriteSheetAndEffectSupport.field_c < var30) {
                            SpriteSheetAndEffectSupport.field_c = var30;
                          }
                        }
                      }
                    }
                  }
                }
                if (27 == var39Lifetime2.field_i) {
                  var44[var16] = 6;
                  if (var9[var16 - 1] == 0) {
                    var9[-1 + var16] = 6;
                  }
                  if (0 == var9[-AccountSessionSnapshot.field_a.field_d + var16]) {
                    var9[-AccountSessionSnapshot.field_a.field_d + var16] = 6;
                  }
                  if (var9[var16 - AccountSessionSnapshot.field_a.field_d - 1] == 0) {
                    var9[-1 + var16 - AccountSessionSnapshot.field_a.field_d] = 6;
                  }
                }
                if (var39Lifetime2.field_i > 0 &&
                  var39Lifetime2.field_i != 7 && (!(var39Lifetime2.field_i >= 10) ||
                  var39Lifetime2.field_i == 22 ||
                  var39Lifetime2.field_i == 231)) {
                  if (2 != var39Lifetime2.field_i) {
                    if (var39Lifetime2.field_i != 5 &&
                      var39Lifetime2.field_i != 22) {
                      if ((!var39Lifetime2.field_b ||
                        var39Lifetime2.field_i == 225) &&
                        var39Lifetime2.field_i != 231) {
                        if ((0 != var39Lifetime2.field_i)) {
                          var44[var16] = 3;
                          if (var9[1 + var16] == 0) {
                            var9[var16 + 1] = 1;
                          }
                          if ((var9[var16 + AccountSessionSnapshot.field_a.field_d] == 0)) {
                            var9[AccountSessionSnapshot.field_a.field_d + var16] = 1;
                          }
                        }
                      } else {
                        var44[var16] = 5;
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      var9[var15_ref_oc.getClampedTileIndex(param0 - 65)] = 4;
                    }
                  } else {
                    if (MissionTrackAndProjectileSupport.field_a == 0 &&
                      var39Lifetime2.field_F > 250) {
                      var44[var16] = 3;
                    }
                  }
                }
              }
            }
          }
          if (var12 == 0 &&
            3 == StatefulWidgetRenderer.field_t) {
            CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
          }
          for (var13Lifetime2 = 0; DualLinkNode.field_o > var13Lifetime2; var13Lifetime2++) {
            var43 = InvasionMissionScript.field_w[var13Lifetime2];
            if (var43 != null) {
              var15 = var43.field_j.field_e - var10;
              if (var15 < 0) {
                var15 = -var15;
              }
              var16Lifetime1 = var43.field_j.field_g - var11;
              if (var16Lifetime1 < 0) {
                var16Lifetime1 = -var16Lifetime1;
              }
              var17Lifetime1 = var16Lifetime1 + var15;
              if (StatefulWidgetRenderer.field_t == 10 &&
                var43.field_j.hasSameCoordinates(LabeledWidgetContainer.field_E, -126) &&
                var17Lifetime1 < 3) {
                MissionTrackAndProjectileSupport.field_a = 1;
                LoginCredentials.startScriptedPlayerSequence(19.0, 0, 32.4, true, 0);
                CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                TriangleRasterizer.field_a = true;
              }
            } else {
              InvasionMissionScript.field_w[var13Lifetime2] = InvasionMissionScript.field_w[DualLinkNode.field_o];
              DualLinkNode.field_o = DualLinkNode.field_o - 1;
            }
          }
          for (var14 = ProxySocketFactory.field_j - 1; var14 > 0; var14--) {
            var13Lifetime3 = 0;
            if (TextHotspotBounds.field_m[var14].field_G > 0) {
              var13Lifetime3 = 16;
            }
            if (var13Lifetime3 > TextHotspotBounds.field_m[var14].field_q) {
              dupTemp$0 = TextHotspotBounds.field_m[var14];
              dupTemp$0.field_q = dupTemp$0.field_q + 1;
            }
            if (TextHotspotBounds.field_m[var14].field_q > var13Lifetime3) {
              dupTemp$1 = TextHotspotBounds.field_m[var14];
              dupTemp$1.field_q = dupTemp$1.field_q - 1;
            }
            if (-1 == TextHotspotBounds.field_m[var14].field_i) {
              ProxySocketFactory.field_j = ProxySocketFactory.field_j - 1;
              TextHotspotBounds.field_m[var14] = TextHotspotBounds.field_m[ProxySocketFactory.field_j];
              TextHotspotBounds.field_m[ProxySocketFactory.field_j] = null;
            }
          }
          if (RasterAndMixerState.field_g > 0 &&
            CredentialPayloadWriter.field_e == 1) {
            var14Lifetime1 = 0;
            if (50 <= DisplayMode.field_f) {
              var14Lifetime1++;
            }
            if (150 <= DisplayMode.field_f) {
              var14Lifetime1++;
            }
            if (DisplayMode.field_f >= 400) {
              var14Lifetime1++;
            }
            if (DisplayMode.field_f >= 700) {
              var14Lifetime1++;
            }
            if (32 > RasterAndMixerState.field_g) {
              var14Lifetime1++;
            }
            if (MenuWidget.field_D > 0 &&
              MenuWidget.field_D < 6000) {
              var14Lifetime1 = var14Lifetime1 + 6000 / MenuWidget.field_D;
            }
            if (var14Lifetime1 >= RichTextLayout.field_s.field_g.length) {
              var14Lifetime1 = -1 + RichTextLayout.field_s.field_g.length;
            }
            RichTextLayout.field_s.fadeToPreset(var14Lifetime1, (byte) 112);
          }
          if (0 < RasterAndMixerState.field_g &&
            CredentialPayloadWriter.field_e == 1) {
            if (256 < WeightedCacheEntry.field_q) {
              WeightedCacheEntry.field_q = 256;
            }
            if (WeightedCacheEntry.field_q <= RichTextLayout.field_s.field_v) {
              if (RichTextLayout.field_s.field_v > WeightedCacheEntry.field_q) {
                RichTextLayout.field_s.field_v = RichTextLayout.field_s.field_v - 1;
              }
            } else {
              RichTextLayout.field_s.field_v = Math.min(WeightedCacheEntry.field_q, RichTextLayout.field_s.field_v + 8);
            }
          }
          if (RasterAndMixerState.field_g > 0 &&
            1 == CredentialPayloadWriter.field_e) {
            if (MissionSelectAndCp1252Support.field_b < 100 &&
              StatefulWidgetRenderer.field_t == 3) {
              MissionSelectAndCp1252Support.field_b = 100;
            }
            if (MissionSelectAndCp1252Support.field_b > RichTextLayout.field_s.field_u) {
              RichTextLayout.field_s.field_u = Math.min(MissionSelectAndCp1252Support.field_b, RichTextLayout.field_s.field_u + 8);
            } else {
              if (MissionSelectAndCp1252Support.field_b < RichTextLayout.field_s.field_u) {
                RichTextLayout.field_s.field_u = Math.max(MissionSelectAndCp1252Support.field_b, -8 + RichTextLayout.field_s.field_u);
              }
            }
          }
          if ((TickCounterAndSoundEffects.field_c & 7) == 0) {
            if (FullscreenStatusDialog.field_db > 0) {
              if (null != HudTextAndScoreLookupSupport.field_b) {
                HudTextAndScoreLookupSupport.field_b.setScaledVolume(EncodedNameCredentials.field_i * FullscreenStatusDialog.field_db / 400);
              } else {
                HudTextAndScoreLookupSupport.field_b = RawPcmStream.createForPlaybackRate(NetworkArchiveRequest.field_A[5], 100, EncodedNameCredentials.field_i * FullscreenStatusDialog.field_db / 400);
                HudTextAndScoreLookupSupport.field_b.setLoopCount(-1);
                RasterAndMixerState.field_c.addChildStream(HudTextAndScoreLookupSupport.field_b);
              }
            } else {
              if (null != HudTextAndScoreLookupSupport.field_b) {
                RasterAndMixerState.field_c.removeChildStream(HudTextAndScoreLookupSupport.field_b);
                HudTextAndScoreLookupSupport.field_b = null;
              }
            }
            if (SpriteSheetAndEffectSupport.field_c > 0) {
              if (null == ActiveMissionAndAudioState.field_i) {
                ActiveMissionAndAudioState.field_i = RawPcmStream.createForPlaybackRate(SpriteLoadingAndHighscoreSupport.field_b[25], 100, EncodedNameCredentials.field_i * SpriteSheetAndEffectSupport.field_c / 400);
                ActiveMissionAndAudioState.field_i.setLoopCount(-1);
                RasterAndMixerState.field_c.addChildStream(ActiveMissionAndAudioState.field_i);
              } else {
                ActiveMissionAndAudioState.field_i.setScaledVolume(EncodedNameCredentials.field_i * SpriteSheetAndEffectSupport.field_c / 400);
              }
            } else {
              if (null != ActiveMissionAndAudioState.field_i) {
                RasterAndMixerState.field_c.removeChildStream(ActiveMissionAndAudioState.field_i);
                ActiveMissionAndAudioState.field_i = null;
              }
            }
            if (TickedSliderWidget.field_N > 0) {
              if (MembershipExpansionPanel.field_l == null) {
                MembershipExpansionPanel.field_l = RawPcmStream.createForPlaybackRate(SpriteLoadingAndHighscoreSupport.field_b[26], 100, 10);
                MembershipExpansionPanel.field_l.setLoopCount(-1);
                RasterAndMixerState.field_c.addChildStream(MembershipExpansionPanel.field_l);
              } else {
                var14Lifetime2 = MembershipExpansionPanel.field_l.getScaledTargetVolume();
                if (var14Lifetime2 < 2 * EncodedNameCredentials.field_i) {
                  MembershipExpansionPanel.field_l.setScaledVolume(var14Lifetime2 + 20);
                } else {
                  if (2 * EncodedNameCredentials.field_i < var14Lifetime2) {
                    MembershipExpansionPanel.field_l.setScaledVolume(EncodedNameCredentials.field_i * 2);
                  }
                }
              }
            } else {
              if (MembershipExpansionPanel.field_l != null) {
                var14Lifetime2 = MembershipExpansionPanel.field_l.getScaledTargetVolume();
                if (var14Lifetime2 > 10) {
                  MembershipExpansionPanel.field_l.setScaledVolume(var14Lifetime2 - 10);
                } else {
                  RasterAndMixerState.field_c.removeChildStream(MembershipExpansionPanel.field_l);
                  MembershipExpansionPanel.field_l = null;
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_367_0 = var2;
          stackIn_367_1 = new StringBuilder().append("hd.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_368_2 = "null";
          } else {
            stackIn_368_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_367_0), ((StringBuilder) (Object) stackIn_367_1).append(stackIn_368_2).append(')').toString());
        }
    }

    final FieldValidationStatus getValidationStatus(String param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        EmailAvailabilityRequest var4 = null;
        FieldValidationStatus stackIn_3_0 = null;
        FieldValidationStatus stackIn_8_0 = null;
        FieldValidationStatus stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -120 / ((param1 - 3) / 42);
          if (this.field_o.getValidationStatus(param0, (byte) -117) == InvalidFieldStatusAndEffectRendering.field_d) {
            stackIn_3_0 = InvalidFieldStatusAndEffectRendering.field_d;
            return stackIn_3_0;
          }
          if (!param0.equals(this.field_p)) {
            var4 = QuickChatParameterType.getOrStartEmailAvailabilityRequest(3888, param0);
            if (!var4.isComplete((byte) -22)) {
              stackIn_8_0 = PendingBinarySubmission.field_n;
              return stackIn_8_0;
            }
            this.field_p = param0;
            this.field_s = var4.isEmailAvailable(17539);
          }
          if (this.field_s) {
            stackIn_13_0 = QuickChatParameterType.field_d;
          } else {
            stackIn_13_0 = InvalidFieldStatusAndEffectRendering.field_d;
          }
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("hd.L(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_p = "";
        this.field_s = false;
        try {
          this.field_o = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "hd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_o.getValidationStatus(param1, (byte) -107) == InvalidFieldStatusAndEffectRendering.field_d) {
            stackIn_3_0 = this.field_o.getValidationMessage((byte) 19, param1);
            return stackIn_3_0;
          }
          var3_int = -8 / ((-24 - param0) / 35);
          if (this.getValidationStatus(param1, (byte) -54) != InvalidFieldStatusAndEffectRendering.field_d) {
            return DisplayMode.field_g;
          }
          stackIn_7_0 = AgeValidator.field_r;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("hd.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void updateEntityMovementAndInteractions(int param0, int param1, WorldEntity param2, int param3, int param4) {
        int var5_int = 0;
        int dupTemp$0 = 0;
        int dupTemp$1 = 0;
        int dupTemp$2 = 0;
        int dupTemp$3 = 0;
        int stackIn_134_0 = 0;
        int stackIn_167_0 = 0;
        int stackIn_315_0 = 0;
        RuntimeException stackIn_325_0 = null;
        StringBuilder stackIn_325_1 = null;
        String stackIn_326_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        double var7_double = 0.0;
        int var7_int = 0;
        RgbSprite[] var7 = null;
        double var8_double = 0.0;
        int var8 = 0;
        double var9_double = 0.0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        WorldEntity var16 = null;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var8Lifetime1;
        int var9Lifetime1;
        int var6Lifetime4;
        var15 = HostileSpawn.field_I ? 1 : 0;
        try {
          AccountSessionSnapshot.field_a.field_c[param3] = param4;
          if (param2.field_t > 0 &&
            !MusicPatchPcmStream.field_l) {
            param2.field_l.moveWithAdjacentTileCollision(param2.field_t, param2.field_K, param2.field_j, false, AccountSessionSnapshot.field_a);
            param2.normalizeSubtilePosition((byte) 117);
            param2.field_t = param2.field_t - 1;
          }
          if (ClientLookupTables.field_h == null &&
            FullscreenNoticeType.field_c == 0) {
            if (FieldValidationStatus.field_c == 0 &&
              MissionSelectionAndResourceAccess.field_c == 5 &&
              param0 >= 46 &&
              param0 <= 56 &&
              param1 <= 9) {
              var6 = 0;
              for (var5_int = 0; var5_int < TextHotspotBounds.field_m.length; var5_int++) {
                var16 = TextHotspotBounds.field_m[var5_int];
                if (var16 != null &&
                  var16.field_j.field_g < 15 &&
                  var16.field_I > 0 && (var16.field_i == 5 ||
                  var16.field_i == 22)) {
                  var6++;
                }
              }
              if (var6 >= 2) {
                param2.field_I = 0;
                MouseInput.applyPlayerPressureEffect(100, 55);
              }
            }
            if (InfestStationMissionScript.field_v == 4) {
              param2.field_c = param2.field_c - 128.0;
              param2.moveWithEntityCollision(-27757, DisplayModeEnumerator.field_a[1], AccountSessionSnapshot.field_a);
              param2.field_c = param2.field_c + 128.0;
            }
            var6Lifetime4 = 0;
            if (MusicPatchPcmStream.field_l) {
              VerticalScrollbar.field_Pb = 0.0;
              var6Lifetime4 = 1;
            } else {
              if (MissionMapEditor.field_m[TextIdentifierCredentials.field_g]) {
                VerticalScrollbar.field_Pb = (double)(int)param2.field_c;
                if (MissionMapEditor.field_m[BitWidthAndAppletSessionSupport.field_a]) {
                  VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb + 32.0;
                }
                var6Lifetime4 = 1;
                if (MissionMapEditor.field_m[VerticalScrollbar.field_Ob]) {
                  VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb - 32.0;
                }
              } else {
                if (MissionMapEditor.field_m[FullscreenStatusDialog.field_fb]) {
                  VerticalScrollbar.field_Pb = (double)(int)(param2.field_c + 128.0);
                  if (MissionMapEditor.field_m[BitWidthAndAppletSessionSupport.field_a]) {
                    VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb - 32.0;
                  }
                  if (MissionMapEditor.field_m[VerticalScrollbar.field_Ob]) {
                    VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb + 32.0;
                  }
                  var6Lifetime4 = 1;
                } else {
                  if (!MissionMapEditor.field_m[BitWidthAndAppletSessionSupport.field_a]) {
                    if (!MissionMapEditor.field_m[VerticalScrollbar.field_Ob]) {
                      if (MissionMapEditor.field_m[AccountSessionSnapshot.field_q]) {
                        VerticalScrollbar.field_Pb = 0.0;
                        if (MissionMapEditor.field_m[StatefulWidgetRenderer.field_v]) {
                          VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb + 32.0;
                        }
                        if (MissionMapEditor.field_m[DualLinkNodeDeque.field_b]) {
                          VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb - 32.0;
                        }
                        var6Lifetime4 = 1;
                      } else {
                        if (!MissionMapEditor.field_m[VerticalScrollbar.field_Jb]) {
                          if (MissionMapEditor.field_m[StatefulWidgetRenderer.field_v]) {
                            var6Lifetime4 = 1;
                            VerticalScrollbar.field_Pb = 64.0;
                          } else {
                            if (MissionMapEditor.field_m[DualLinkNodeDeque.field_b]) {
                              VerticalScrollbar.field_Pb = 192.0;
                              var6Lifetime4 = 1;
                            }
                          }
                        } else {
                          VerticalScrollbar.field_Pb = 128.0;
                          if (MissionMapEditor.field_m[StatefulWidgetRenderer.field_v]) {
                            VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb - 32.0;
                          }
                          if (MissionMapEditor.field_m[DualLinkNodeDeque.field_b]) {
                            VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb + 32.0;
                          }
                          var6Lifetime4 = 1;
                        }
                      }
                    } else {
                      VerticalScrollbar.field_Pb = (double)(int)(192.0 + param2.field_c);
                      var6Lifetime4 = 1;
                    }
                  } else {
                    VerticalScrollbar.field_Pb = (double)(int)(64.0 + param2.field_c);
                    var6Lifetime4 = 1;
                  }
                }
              }
            }
            if (WeightedObjectCache.field_i == ClientLookupTables.field_d) {
              var6Lifetime4 = 0;
              var7_double = (double)param2.field_j.field_e + param2.field_l.field_f - PacketBuffer.field_h;
              param2.field_c = (double)DialogMessagePane.field_N;
              var9_double = -MidiNoteMask.field_i + ((double)param2.field_j.field_g + param2.field_l.field_a);
              if (0.1 < var7_double) {
                param2.field_l.field_f = param2.field_l.field_f - 0.1;
              } else {
                if (-0.1 > var7_double) {
                  param2.field_l.field_f = param2.field_l.field_f + 0.1;
                } else {
                  param2.field_l.field_f = param2.field_l.field_f - var7_double;
                }
              }
              if (!(var9_double > 0.1)) {
                if (!(-0.1 > var9_double)) {
                  param2.field_l.field_a = param2.field_l.field_a - var9_double;
                } else {
                  param2.field_l.field_a = param2.field_l.field_a + 0.1;
                }
              } else {
                param2.field_l.field_a = param2.field_l.field_a - 0.1;
              }
              param2.normalizeSubtilePosition((byte) 117);
              if (HostileSpawn.field_F &&
                0 == param2.field_p &&
                WeightedObjectCache.field_b == 15) {
                RasterAndMixerState.field_c.playSample(SpriteLoadingAndHighscoreSupport.field_b[22], 100, EncodedNameCredentials.field_i);
              }
            }
            var7_int = DisplayModeEnumerator.field_a[1];
            if (DualLinkNodeDeque.field_d > 0) {
              var7_int = (int)((double)var7_int * 1.5);
            }
            if (var6Lifetime4 != 0) {
              var8_double = param2.field_c;
              param2.field_c = VerticalScrollbar.field_Pb;
              MatchingFieldValidator.field_r = param2.moveWithEntityCollision(-27757, var7_int, AccountSessionSnapshot.field_a);
              param2.field_c = var8_double;
            }
            boolean decompiledFrameRemainder2 = true;
            if (var6Lifetime4 != 0) {
              if (MatchingFieldValidator.field_r[0] &&
                MatchingFieldValidator.field_r[1]) {
                var6Lifetime4 = 0;
              } else {
                if (!MatchingFieldValidator.field_r[1]) {
                  if (MatchingFieldValidator.field_r[0]) {
                    if (64.0 != VerticalScrollbar.field_Pb &&
                      VerticalScrollbar.field_Pb != 192.0) {
                      if (!(64.0 > VerticalScrollbar.field_Pb) &&
                        !(VerticalScrollbar.field_Pb > 192.0)) {
                        VerticalScrollbar.field_Pb = 128.0;
                      } else {
                        VerticalScrollbar.field_Pb = 0.0;
                      }
                      decompiledFrameRemainder2 = false;
                    }
                    else {
                      var6Lifetime4 = 0;
                    }
                  }
                } else {
                  if (0.0 != VerticalScrollbar.field_Pb &&
                    VerticalScrollbar.field_Pb != 128.0) {
                    if (VerticalScrollbar.field_Pb < 128.0) {
                      VerticalScrollbar.field_Pb = 64.0;
                    } else {
                      VerticalScrollbar.field_Pb = 192.0;
                    }
                    decompiledFrameRemainder2 = false;
                  }
                  else {
                    var6Lifetime4 = 0;
                  }
                }
              }
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameRemainder1 = true;
            var8 = 0;
            if (var6Lifetime4 != 0) {
              var9 = (int)(VerticalScrollbar.field_Pb - param2.field_c);
              var9 = var9 & 255;
              var10 = 32;
              var11 = 224;
              var12 = 96;
              var13 = 160;
              var14 = LabeledWidgetContainer.field_H;
              if (1 == var14) {
                var11 -= 4;
                var10 += 4;
              } else {
                if (var14 != 2) {
                  if (4 == var14) {
                    var12 -= 4;
                    var13 += 4;
                  } else {
                    if (3 != var14) {
                      if (var10 < var9 &&
                        var11 > var9) {
                        if (var12 > var9) {
                          var8 = 2;
                        } else if (var9 <= var13) {
                          var8 = 4;
                        } else {
                          var8 = 3;
                        }
                      } else {
                        var8 = 1;
                      }
                      stackIn_134_0 = (var8 == LabeledWidgetContainer.field_H) ? 0 : 1;
                      var9 = stackIn_134_0;
                      if (var9 != 0 &&
                        var8 == 0 &&
                        LabeledWidgetContainer.field_H == 1 &&
                        6 != GameMenuInputDispatcher.field_b &&
                        7 != GameMenuInputDispatcher.field_b &&
                        GameMenuInputDispatcher.field_b != 18 &&
                        GameMenuInputDispatcher.field_b != 19) {
                        VerticalScrollbar.field_Pb = param2.field_c;
                        var9 = 0;
                      }
                      if (var9 != 0) {
                        if (var8 != 1 &&
                          4 != var8) {
                          GameMenuInputDispatcher.field_b = 0;
                        } else {
                          GameMenuInputDispatcher.field_b = 6;
                        }
                        LabeledWidgetContainer.field_H = var8;
                      }
                      VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb + (double)(-MatchingFieldValidator.field_u[LabeledWidgetContainer.field_H] + 256);
                      while (256.0 <= VerticalScrollbar.field_Pb) {
                        VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb - 256.0;
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      var13 -= 4;
                      var11 += 4;
                    }
                  }
                } else {
                  var10 -= 4;
                  var12 += 4;
                }
              }
              if (decompiledFrameRemainder0) {
                if (var10 < var9 &&
                  var11 > var9) {
                  if (var12 > var9) {
                    var8 = 2;
                  } else {
                    if (var9 <= var13) {
                      var8 = 4;
                    } else {
                      var8 = 3;
                    }
                  }
                  decompiledFrameRemainder1 = false;
                }
                else {
                  var8 = 1;
                }
              }
            }
            if (decompiledFrameRemainder0) {
              stackIn_167_0 = (var8 == LabeledWidgetContainer.field_H) ? 0 : 1;
              var9Lifetime1 = stackIn_167_0;
              if (var9Lifetime1 != 0 &&
                var8 == 0 &&
                LabeledWidgetContainer.field_H == 1 &&
                6 != GameMenuInputDispatcher.field_b &&
                7 != GameMenuInputDispatcher.field_b &&
                GameMenuInputDispatcher.field_b != 18 &&
                GameMenuInputDispatcher.field_b != 19) {
                VerticalScrollbar.field_Pb = param2.field_c;
                var9Lifetime1 = 0;
              }
              if (var9Lifetime1 != 0) {
                if (var8 != 1 &&
                  4 != var8) {
                  GameMenuInputDispatcher.field_b = 0;
                } else {
                  GameMenuInputDispatcher.field_b = 6;
                }
                LabeledWidgetContainer.field_H = var8;
              }
              VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb + (double)(-MatchingFieldValidator.field_u[LabeledWidgetContainer.field_H] + 256);
              while (256.0 <= VerticalScrollbar.field_Pb) {
                VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb - 256.0;
              }
            }
            while (0.0 > VerticalScrollbar.field_Pb) {
              VerticalScrollbar.field_Pb = VerticalScrollbar.field_Pb + 256.0;
            }
            if (MusicPatchPcmStream.field_l) {
              VerticalScrollbar.field_Pb = 0.0;
            }
            if (LabeledWidgetContainer.field_H != 0) {
              if (GameMenuInputDispatcher.field_b == 3 &&
                param2.field_p == 0) {
                RasterAndMixerState.field_c.playSample(TickCounterAndSoundEffects.field_a[11], 100, EncodedNameCredentials.field_i);
              } else {
                if (GameMenuInputDispatcher.field_b == 15 &&
                  param2.field_p == 1 &&
                  PendingByteArrayRead.field_l == 1) {
                  RasterAndMixerState.field_c.playSample(TickCounterAndSoundEffects.field_a[12], 100, EncodedNameCredentials.field_i);
                }
              }
            }
            param2.field_p = param2.field_p + 1;
            if (GameMenuController.field_l) {
              BinarySubmissionAndPickupResources.spawnThreeShotSpread(192);
            }
            QuickChatParameterType.updateAmbientSoundLoops(AccountSessionSnapshot.field_a.field_h[param3], param2, param4 + 18459);
          }
          if (SectorCacheStore.field_e > 0 &&
            NameSuggestionsPanel.field_I != 4) {
            SectorCacheStore.field_e = SectorCacheStore.field_e - 1;
            var6Lifetime1 = StripedProgressWidget.getRankPressureLimit((byte) 87);
            if (var6Lifetime1 > RasterAndMixerState.field_g) {
              RasterAndMixerState.field_g = RasterAndMixerState.field_g + 1;
            }
            if (-RasterAndMixerState.field_g + var6Lifetime1 > SectorCacheStore.field_e) {
              RasterAndMixerState.field_g = RasterAndMixerState.field_g + (-RasterAndMixerState.field_g + var6Lifetime1) / Math.max(SectorCacheStore.field_e, 1);
            }
          }
          if (0 > PendingIntegerArrayRequest.field_h) {
            var6Lifetime2 = EditableTextField.field_L;
            if (1 == var6Lifetime2) {
              GzipDecompressor.field_c[0] = true;
              GzipDecompressor.field_c[1] = false;
            } else {
              if (var6Lifetime2 == 2) {
                GzipDecompressor.field_c[1] = true;
                GzipDecompressor.field_c[0] = false;
              } else {
                if ((1 & ProxySocketFactory.field_m) == 0) {
                  if ((4 & ProxySocketFactory.field_m) == 0) {
                    GzipDecompressor.field_c[1] = false;
                    GzipDecompressor.field_c[0] = false;
                  } else {
                    GzipDecompressor.field_c[0] = false;
                    GzipDecompressor.field_c[1] = true;
                  }
                } else {
                  GzipDecompressor.field_c[0] = true;
                  GzipDecompressor.field_c[1] = false;
                }
              }
            }
          } else {
            if (1 != LogoMesh.field_o) {
              if (LogoMesh.field_o == 2) {
                AchievementNotification.selectWeaponForSlot(-128, 1, PendingIntegerArrayRequest.field_h);
              }
            } else {
              AchievementNotification.selectWeaponForSlot(35, 0, PendingIntegerArrayRequest.field_h);
            }
            GzipDecompressor.field_c[1] = false;
            GzipDecompressor.field_c[0] = false;
          }
          if (LabeledWidgetContainer.field_M > 0) {
            LabeledWidgetContainer.field_M = LabeledWidgetContainer.field_M - 1;
            if (LabeledWidgetContainer.field_M == 0) {
              WeightedObjectCache.field_j = -1;
            }
          }
          var6Lifetime3 = -1;
          if (ClientLookupTables.field_d == WeightedObjectCache.field_i) {
            ByteArrayPoolSupport.field_i = -1;
          } else {
            if (MouseInput.field_a[0] <= 0 &&
              0 >= MouseInput.field_a[1]) {
              ByteArrayPoolSupport.field_i = -1;
            }
            if (0 < NetworkGameClient.field_u) {
              NetworkGameClient.field_u = NetworkGameClient.field_u - 1;
              if (VolumeRampingMidiPcmStream.field_U[0] == 3 &&
                VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[0]]] > 0) {
                dupTemp$0 = BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[0]];
                VolumeRampingMidiPcmStream.field_ib[dupTemp$0] = VolumeRampingMidiPcmStream.field_ib[dupTemp$0] - 1;
                MouseInput.field_a[0] = AgeValidator.fireSelectedWeapon(-44, VolumeRampingMidiPcmStream.field_U[0]);
                var6Lifetime3 = VolumeRampingMidiPcmStream.field_U[0];
                ByteArrayPoolSupport.field_i = var6Lifetime3;
              }
              if (VolumeRampingMidiPcmStream.field_U[1] == 3 &&
                VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[1]]] > 0) {
                dupTemp$1 = BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[1]];
                VolumeRampingMidiPcmStream.field_ib[dupTemp$1] = VolumeRampingMidiPcmStream.field_ib[dupTemp$1] - 1;
                MouseInput.field_a[1] = AgeValidator.fireSelectedWeapon(-11, VolumeRampingMidiPcmStream.field_U[1]);
                var6Lifetime3 = VolumeRampingMidiPcmStream.field_U[1];
                ByteArrayPoolSupport.field_i = var6Lifetime3;
              }
            }
            if (MouseInput.field_a[0] <= 0) {
              if (null == ClientLookupTables.field_h &&
                FullscreenNoticeType.field_c == 0) {
                if (0 < VolumeRampingMidiPcmStream.field_U[0]) {
                  if (GzipDecompressor.field_c[0] &&
                    VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[0]]] <= 0) {
                    MouseInput.field_a[0] = AgeValidator.fireSelectedWeapon(-7, 0);
                    var6Lifetime3 = 0;
                  }
                  if (GzipDecompressor.field_c[0] &&
                    VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[0]]] > 0) {
                    dupTemp$2 = BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[0]];
                    VolumeRampingMidiPcmStream.field_ib[dupTemp$2] = VolumeRampingMidiPcmStream.field_ib[dupTemp$2] - 1;
                    MouseInput.field_a[0] = AgeValidator.fireSelectedWeapon(-25, VolumeRampingMidiPcmStream.field_U[0]);
                    var6Lifetime3 = VolumeRampingMidiPcmStream.field_U[0];
                  }
                } else {
                  if (GzipDecompressor.field_c[0] &&
                    WeightedObjectCache.field_j < 2) {
                    MouseInput.field_a[0] = AgeValidator.fireSelectedWeapon(FieldValidationStatus.bitwiseXor(param4, -39), 0);
                    if (VolumeRampingMidiPcmStream.field_U[1] == 0) {
                      MouseInput.field_a[1] = MouseInput.field_a[0];
                    }
                    var6Lifetime3 = 0;
                  }
                }
              }
            } else {
              MouseInput.field_a[0] = MouseInput.field_a[0] - 1;
              if (GzipDecompressor.field_c[0] && (!(BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[0]] >= 0) ||
                !(VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[0]]] <= 0))) {
                var6Lifetime3 = VolumeRampingMidiPcmStream.field_U[0];
              }
            }
            if (MouseInput.field_a[1] <= 0) {
              if (ClientLookupTables.field_h == null &&
                FullscreenNoticeType.field_c == 0) {
                if (VolumeRampingMidiPcmStream.field_U[1] > 0) {
                  if (GzipDecompressor.field_c[1] &&
                    VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[1]]] <= 0) {
                    MouseInput.field_a[1] = AgeValidator.fireSelectedWeapon(-104, 0);
                    var6Lifetime3 = 0;
                  }
                  if (GzipDecompressor.field_c[1] &&
                    0 < VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[1]]]) {
                    dupTemp$3 = BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[1]];
                    VolumeRampingMidiPcmStream.field_ib[dupTemp$3] = VolumeRampingMidiPcmStream.field_ib[dupTemp$3] - 1;
                    MouseInput.field_a[1] = AgeValidator.fireSelectedWeapon(param4 - 105, VolumeRampingMidiPcmStream.field_U[1]);
                    var6Lifetime3 = VolumeRampingMidiPcmStream.field_U[1];
                  }
                } else {
                  if (GzipDecompressor.field_c[1] &&
                    WeightedObjectCache.field_j < 2) {
                    MouseInput.field_a[1] = AgeValidator.fireSelectedWeapon(-104, 0);
                    var6Lifetime3 = 0;
                    if (VolumeRampingMidiPcmStream.field_U[0] == 0) {
                      MouseInput.field_a[0] = MouseInput.field_a[1];
                    }
                  }
                }
              }
            } else {
              MouseInput.field_a[1] = MouseInput.field_a[1] - 1;
              if (var6Lifetime3 < 0 &&
                GzipDecompressor.field_c[1] && (!(0 <= BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[1]]) ||
                !(0 >= VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[VolumeRampingMidiPcmStream.field_U[1]]]))) {
                var6Lifetime3 = VolumeRampingMidiPcmStream.field_U[1];
              }
            }
          }
          if (var6Lifetime3 > 0 &&
            VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[var6Lifetime3]] <= 0) {
            var6Lifetime3 = -1;
          }
          if (null != HuffmanDecoder.field_c &&
            var6Lifetime3 != 3) {
            CheckboxWidgetRenderer.queuePendingSoundSample((byte) 119);
            RasterAndMixerState.field_c.playSample(TextInputField.field_V[36], 100, EncodedNameCredentials.field_i);
          }
          if (CursorNodeHashTable.field_e >= 0 &&
            var6Lifetime3 != 1) {
            RasterAndMixerState.field_c.playSample(TextInputField.field_V[5 + CursorNodeHashTable.field_e], 100, EncodedNameCredentials.field_i);
            if (UiWidget.field_k > 4) {
              RasterAndMixerState.field_c.playSample(TextInputField.field_V[(int)(2.0 * Math.random()) + 10], 100, EncodedNameCredentials.field_i);
            }
            UiWidget.field_k = 0;
            CursorNodeHashTable.field_e = -1;
          }
          if (ObjectiveWaypointIndicator.field_b >= 0 &&
            var6Lifetime3 != 6) {
            ObjectiveWaypointIndicator.field_b = -1;
          }
          var7 = PasswordTextWidgetRenderer.field_A;
          if (LabeledWidgetContainer.field_H != 0) {
            var7 = MenuWidgetNode.field_q;
          }
          if (0 <= ByteArrayPoolSupport.field_i) {
            var7 = DropTargetWidgetContainer.field_G;
          }
          if (ClientLookupTables.field_d != var7) {
            stackIn_315_0 = (ClientLookupTables.field_d != WeightedObjectCache.field_i) ? 1 : 0;
          } else {
            stackIn_315_0 = 0;
          }
          var8Lifetime1 = stackIn_315_0;
          if (var8Lifetime1 != 0) {
            ClientLookupTables.field_d = var7;
            WeightedObjectCache.field_b = 0;
          }
          if (ClientLookupTables.field_d != DropTargetWidgetContainer.field_G) {
            InfestStationMissionScript.field_v = -1;
          }
          AccountSessionSnapshot.field_a.field_c[param3] = 3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_325_0 = var5;
          stackIn_325_1 = new StringBuilder().append("hd.H(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_326_2 = "null";
          } else {
            stackIn_326_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_325_0), ((StringBuilder) (Object) stackIn_325_1).append(stackIn_326_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_q = "This game has been updated! Please reload this page.";
    }
}
