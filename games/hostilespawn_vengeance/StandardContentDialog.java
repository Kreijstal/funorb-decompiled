/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static String field_kb;
    static String field_lb;
    static int[] field_mb;
    static RgbSprite field_jb;

    final static boolean isGuestSession(int param0) {
        if (param0 != 3) {
          field_mb = (int[]) null;
        }
        return DirectByteStorage.field_k;
    }

    final void replaceContent(UiWidget param0, byte param1) {
        try {
          super.replaceContent(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ta.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void initializeMission(byte param0, int param1) {
        int incrementValue$0 = 0;
        boolean stackIn_5_0 = false;
        boolean stackIn_12_0 = false;
        boolean[] stackIn_20_0 = null;
        int stackIn_20_1 = 0;
        boolean stackIn_21_2 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        boolean[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var2_intLifetime3;
        int var3Lifetime1;
        int var3Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var8Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        var10 = HostileSpawn.field_I ? 1 : 0;
        try {
          ReflectionCheckRequest.field_k = false;
          Math.random();
          GameMenuInputDispatcher.field_b = 0;
          AccountNameAvailabilityValidator.field_o = false;
          MusicPatchPcmStream.field_l = false;
          ClientLookupTables.field_d = PasswordTextWidgetRenderer.field_A;
          TextLineMetrics.field_d = 26;
          MissionSelectAndCp1252Support.field_d = 0;
          DialogMessagePane.field_J = 0;
          WeightedObjectCache.field_b = 0;
          PacketBuffer.field_p = null;
          AccountNameNormalizationSupport.field_a = false;
          LabeledWidgetContainer.field_H = 0;
          BinarySubmissionAndPickupResources.field_h = false;
          TickedSliderWidget.field_N = 0;
          HudTextAndScoreLookupSupport.setAlternateMovementKeysWithIntGuard(-123, SavedRasterState.field_q);
          LoginPanelAndScoreState.hasActiveResultCountdown((byte) -72);
          MissionSelectionAndResourceAccess.field_c = param1;
          stackIn_5_0 = (FieldValidationStatus.field_c == 0) && (9 == MissionSelectionAndResourceAccess.field_c);
          boolean decompiledFrameRemainder0 = true;
          LockdownMissionScript.field_d = stackIn_5_0;
          FullscreenNoticeType.field_d = 0;
          if (FieldValidationStatus.field_c == 0 && (3 == MissionSelectionAndResourceAccess.field_c ||
            8 == MissionSelectionAndResourceAccess.field_c ||
            MissionSelectionAndResourceAccess.field_c == 9)) {
            stackIn_12_0 = true;
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_12_0 = false;
          }
          ResizableModalDialog.field_Z = stackIn_12_0;
          if (FieldValidationStatus.field_c != 0) {
            if (OverlayMenuAndArchiveSetup.field_d == MissionSelectionAndResourceAccess.field_c) {
              VolumeRampingMidiPcmStream.field_Q[0] = true;
              VolumeRampingMidiPcmStream.field_cb[0] = false;
              for (var2_int = 1; var2_int < VolumeRampingMidiPcmStream.field_Q.length; var2_int++) {
                VolumeRampingMidiPcmStream.field_Q[var2_int] = false;
                VolumeRampingMidiPcmStream.field_cb[var2_int] = false;
              }
              LogoMesh.clearIntArray(VolumeRampingMidiPcmStream.field_ib, false);
              VolumeRampingMidiPcmStream.field_U[1] = 0;
              VolumeRampingMidiPcmStream.field_U[0] = 0;
            }
            MusicPatchPcmStream.field_n = new RgbSprite(72, 72);
            MusicPatchPcmStream.field_n.bindAsRenderTarget();
            for (var2_int = 0; var2_int < 3; var2_int++) {
              for (var3 = 0; var3 < 3; var3++) {
                PlanetsideMissionScript.field_d[8 * var3 + (var2_int + 424)].drawOpaque(24 * var2_int, var3 * 24);
              }
            }
            InvasionMissionScript.field_e[0].drawRotatedAroundCenter(true, 128, 192, 36, 36);
            TormentMissionScript.field_n.setAsRasterTarget((byte) 125);
          } else {
            if (MissionSelectionAndResourceAccess.field_c == OverlayMenuAndArchiveSetup.field_d ||
              3 == MissionSelectionAndResourceAccess.field_c) {
              for (var2_int = 0; var2_int < VolumeRampingMidiPcmStream.field_Q.length; var2_int++) {
                stackIn_20_0 = VolumeRampingMidiPcmStream.field_Q;
                stackIn_20_1 = var2_int;
                stackIn_21_2 = !(var2_int >= 2);
                stackIn_20_0[stackIn_20_1] = stackIn_21_2;
                VolumeRampingMidiPcmStream.field_cb[var2_int] = false;
              }
              LogoMesh.clearIntArray(VolumeRampingMidiPcmStream.field_ib, false);
              VolumeRampingMidiPcmStream.field_ib[0] = 1200;
              VolumeRampingMidiPcmStream.field_U[0] = 1;
              VolumeRampingMidiPcmStream.field_U[1] = 0;
            }
            if (MissionSelectionAndResourceAccess.field_c != 3) {
              MusicPatchPcmStream.field_n = new RgbSprite(72, 72);
              MusicPatchPcmStream.field_n.bindAsRenderTarget();
              for (var2_int = 0; 3 > var2_int; var2_int++) {
                for (var3 = 0; 3 > var3; var3++) {
                  PlanetsideMissionScript.field_d[var3 * 8 + var2_int + 139].drawOpaque(var2_int * 24, 24 * var3);
                }
              }
              InvasionMissionScript.field_e[0].drawRotatedAroundCenter(true, 128, 192, 36, 36);
              TormentMissionScript.field_n.setAsRasterTarget((byte) 127);
            } else {
              FullscreenNoticeType.field_d = 50;
              MusicPatchPcmStream.field_n = null;
            }
          }
          TriangleRasterizer.field_a = false;
          DebouncedFieldValidator.field_a = false;
          if (OverlayMenuAndArchiveSetup.field_d == MissionSelectionAndResourceAccess.field_c) {
            ImageProducerRasterBuffer.field_p = 0;
            ArrayBlockSupport.clearInts(ValidationStatusWidget.field_U, 0, 6);
            ArchiveSourceManager.field_i = 0;
          }
          StartupCanvasAndEntityShadows.field_a = ReflectionCheckRequest.field_u;
          ReflectionCheckRequest.field_u = 0;
          TormentMissionScript.field_n.setAsRasterTarget((byte) -20);
          MissionTrackAndProjectileSupport.field_a = 1;
          ProxySocketFactory.field_j = 0;
          if (FieldValidationStatus.field_c == 0 &&
            MissionSelectionAndResourceAccess.field_c == 0) {
            ModalDialog.field_L = 0;
          } else {
            ModalDialog.field_L = -1;
          }
          AccountValidationError.field_a = 0;
          LoginPanelAndScoreState.field_c = 0;
          DualLinkNode.field_o = 0;
          for (var2_intLifetime1 = 0; 3000 > var2_intLifetime1; var2_intLifetime1++) {
            TextHotspotBounds.field_m[var2_intLifetime1] = null;
          }
          var2_intLifetime2 = -118 / ((param0 + 46) / 37);
          for (var3Lifetime1 = 0; var3Lifetime1 < 3000; var3Lifetime1++) {
            InvasionMissionScript.field_w[var3Lifetime1] = null;
          }
          LinkTextWidgetRenderer.field_f.setCoordinates(-1, 8360, -1);
          AccountSessionSnapshot.field_a = null;
          AccountSessionSnapshot.field_a = new MissionMap(GridPoint.field_h[FieldValidationStatus.field_c][MissionSelectionAndResourceAccess.field_c]);
          TextHotspotBounds.populateMissionEntitiesFromMap(AccountSessionSnapshot.field_a, true);
          if (0 > LinkTextWidgetRenderer.field_f.field_e) {
            System.err.println("Map failed to set player position.");
            LinkTextWidgetRenderer.field_f.setCoordinates(100, 8360, 100);
          }
          LinkTextWidgetRenderer.field_f.field_g = LinkTextWidgetRenderer.field_f.field_g + 1;
          LinkTextWidgetRenderer.field_f.field_e = LinkTextWidgetRenderer.field_f.field_e + 1;
          TextHotspotBounds.field_m[0] = new WorldEntity(LinkTextWidgetRenderer.field_f, 0, MissionSelectionAndResourceAccess.field_c);
          StartupProgressAndStatusResources.field_c = null;
          StartupProgressAndStatusResources.field_c = new RgbSprite(AccountSessionSnapshot.field_a.field_a, AccountSessionSnapshot.field_a.field_d);
          StartupProgressAndStatusResources.field_c.bindAsRenderTarget();
          var2_intLifetime3 = AccountSessionSnapshot.field_a.field_a;
          var3Lifetime2 = AccountSessionSnapshot.field_a.field_d;
          var4 = 0;
          var5 = AccountSessionSnapshot.field_a.field_B;
          for (var6 = 0; var2_intLifetime3 > var6; var6++) {
            for (var7 = 0; var7 < var3Lifetime2; var7++) {
              if (var5[var4++]) {
                SoftwareRasterizer.addPixel(var7, var6, 16384);
              }
            }
          }
          TormentMissionScript.field_n.setAsRasterTarget((byte) -111);
          MenuWidget.field_D = 0;
          if (!AccountNameNormalizationSupport.field_b) {
            if (FieldValidationStatus.field_c == 0 &&
              MissionSelectionAndResourceAccess.field_c == 9) {
              MenuWidget.field_D = 7500;
            } else {
              if (0 == FieldValidationStatus.field_c &&
                3 == MissionSelectionAndResourceAccess.field_c) {
                MenuWidget.field_D = 12000;
              }
            }
          } else {
            MenuWidget.field_D = 100 * AccountConnectionPhase.field_a[FieldValidationStatus.field_c][MissionSelectionAndResourceAccess.field_c] + 1500;
          }
          if (AccountNameNormalizationSupport.field_b &&
            0 == FieldValidationStatus.field_c) {
            if (MissionSelectionAndResourceAccess.field_c == 3) {
              DestructibleTileSupport.field_b[AccountValidationError.field_a].field_c = 0.0;
              DestructibleTileSupport.field_b[AccountValidationError.field_a].field_j.setCoordinates(55, 8360, 83);
              DestructibleTileSupport.field_b[AccountValidationError.field_a].field_l.setCoordinates(0.0, 0.0, 1);
              DestructibleTileSupport.field_b[AccountValidationError.field_a].field_e = 0;
              DestructibleTileSupport.field_b[AccountValidationError.field_a].field_h = 1;
              DestructibleTileSupport.field_b[AccountValidationError.field_a].field_i = 0;
              AccountValidationError.field_a = AccountValidationError.field_a + 1;
            }
            if (MissionSelectionAndResourceAccess.field_c == 5) {
              for (var6Lifetime1 = 0; var6Lifetime1 < 3; var6Lifetime1++) {
                for (var7Lifetime1 = 0; var7Lifetime1 < 3; var7Lifetime1++) {
                  DestructibleTileSupport.field_b[AccountValidationError.field_a].field_c = 0.0;
                  DestructibleTileSupport.field_b[AccountValidationError.field_a].field_j.setCoordinates(var6Lifetime1 + 35, 8360, 36 + var7Lifetime1);
                  DestructibleTileSupport.field_b[AccountValidationError.field_a].field_l.setCoordinates(0.0, 0.0, 1);
                  DestructibleTileSupport.field_b[AccountValidationError.field_a].field_e = 0;
                  DestructibleTileSupport.field_b[AccountValidationError.field_a].field_h = 3;
                  DestructibleTileSupport.field_b[AccountValidationError.field_a].field_i = 1;
                  AccountValidationError.field_a = AccountValidationError.field_a + 1;
                }
              }
            }
          }
          AccountSessionSnapshot.field_a.updateLocalLightingAndCollision(-2, 1);
          StatefulWidgetRenderer.field_t = -1;
          FullscreenFocusCanvas.field_d = 0;
          if (FieldValidationStatus.field_c == 0) {
            if (MissionSelectionAndResourceAccess.field_c != 3) {
              if (MissionSelectionAndResourceAccess.field_c == 4) {
                CrossfadingMidiPcmStream.selectObjectiveWaypoint(1, 1);
              } else {
                if (5 != MissionSelectionAndResourceAccess.field_c) {
                  if (MissionSelectionAndResourceAccess.field_c != 6) {
                    if (MissionSelectionAndResourceAccess.field_c == 7) {
                      CrossfadingMidiPcmStream.selectObjectiveWaypoint(2, 1);
                      MissionTrackAndProjectileSupport.field_a = 2;
                    } else {
                      if (MissionSelectionAndResourceAccess.field_c == 8) {
                        CrossfadingMidiPcmStream.selectObjectiveWaypoint(3, 1);
                        MissionTrackAndProjectileSupport.field_a = 2;
                      } else {
                        if (9 == MissionSelectionAndResourceAccess.field_c) {
                          CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                          MissionTrackAndProjectileSupport.field_a = 0;
                        } else {
                          if (MissionSelectionAndResourceAccess.field_c == 0) {
                            CrossfadingMidiPcmStream.selectObjectiveWaypoint(4, 1);
                          } else {
                            if (MissionSelectionAndResourceAccess.field_c != 1) {
                              if (MissionSelectionAndResourceAccess.field_c == 2) {
                                CrossfadingMidiPcmStream.selectObjectiveWaypoint(1, 1);
                              } else {
                                CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                              }
                            } else {
                              CrossfadingMidiPcmStream.selectObjectiveWaypoint(10, 1);
                            }
                          }
                        }
                      }
                    }
                  } else {
                    CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                  }
                } else {
                  CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
                }
              }
            } else {
              CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
            }
          }
          PendingByteArrayRead.field_p.field_g = (int)(24.0 * (TextHotspotBounds.field_m[0].field_l.field_a + (double)TextHotspotBounds.field_m[0].field_j.field_g) - 240.0);
          PendingByteArrayRead.field_p.field_e = (int)(-320.0 + (TextHotspotBounds.field_m[0].field_l.field_f + (double)TextHotspotBounds.field_m[0].field_j.field_e) * 24.0);
          if (null != DirectByteStorage.field_g) {
            for (var6Lifetime2 = 0; var6Lifetime2 < DirectByteStorage.field_g.length; var6Lifetime2++) {
              DirectByteStorage.field_g[var6Lifetime2].stopLoop(18421);
              DirectByteStorage.field_g[var6Lifetime2] = null;
            }
          }
          var6Lifetime3 = 0;
          var7Lifetime2 = 0;
          for (var8 = 0; var8 < AccountSessionSnapshot.field_a.field_h.length; var8++) {
            var9 = AccountSessionSnapshot.field_a.field_h[var8];
            if (var9 != 0 &&
              (var6Lifetime3 & 1 << var9) == 0) {
              var7Lifetime2++;
              var6Lifetime3 = var6Lifetime3 | 1 << var9;
            }
          }
          if (DirectByteStorage.field_g == null ||
            var7Lifetime2 != DirectByteStorage.field_g.length) {
            DirectByteStorage.field_g = new AmbientSoundLoop[var7Lifetime2];
          }
          var8Lifetime1 = 0;
          var9Lifetime1 = 1;
          while (var8Lifetime1 < var7Lifetime2) {
            if ((var6Lifetime3 & 1 << var9Lifetime1) != 0) {
              incrementValue$0 = var8Lifetime1;
              var8Lifetime1++;
              DirectByteStorage.field_g[incrementValue$0] = new AmbientSoundLoop(var9Lifetime1, 0, 640);
            }
            var9Lifetime1++;
          }
          ActiveMissionAndAudioState.field_g = null;
          GameMenuController.field_l = true;
          if (FieldValidationStatus.field_c == 1 &&
            MissionSelectionAndResourceAccess.field_c != -1) {
            var9Lifetime2 = MissionSelectionAndResourceAccess.field_c;
            if (var9Lifetime2 != 0) {
              if (1 != var9Lifetime2) {
                if (2 == var9Lifetime2) {
                  ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new BreachMissionScript());
                } else {
                  if (var9Lifetime2 == 3) {
                    ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new InfestStationMissionScript());
                  } else {
                    if (4 != var9Lifetime2) {
                      if (var9Lifetime2 != 5) {
                        if (var9Lifetime2 != 6) {
                          if (var9Lifetime2 == 7) {
                            ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new TormentMissionScript());
                          } else {
                            if (8 != var9Lifetime2) {
                              if (var9Lifetime2 == 9) {
                                ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new HostileRevenantMissionScript());
                              }
                            } else {
                              ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new PlanetsideMissionScript());
                            }
                          }
                        } else {
                          ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new InvasionMissionScript());
                        }
                      } else {
                        ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new NightmareMissionScript());
                      }
                    } else {
                      ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new BridgeMissionScript());
                    }
                  }
                }
              } else {
                ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new LockdownMissionScript());
              }
            } else {
              ActiveMissionAndAudioState.field_g = (MissionScript) ((Object) new MedicalMissionScript());
            }
          }
          MidiNoteMask.initializeMissionPrompts(-102);
          if (ActiveMissionAndAudioState.field_g != null) {
            ActiveMissionAndAudioState.field_g.initializeMission(0);
          }
          RichTextLayout.field_s.fadeToDefaultPreset(500, 8000);
          DestructibleTileSupport.field_f = true;
          if (!AccountNameNormalizationSupport.field_b) {
            if (VolumeRampingMidiPcmStream.field_ab.matchesMission(FieldValidationStatus.field_c, -28, MissionSelectionAndResourceAccess.field_c)) {
              VolumeRampingMidiPcmStream.field_ab.restoreCheckpoint(64);
            } else {
              VolumeRampingMidiPcmStream.field_ab.saveCheckpoint(-32238);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "ta.G(" + param0 + ',' + param1 + ')');
        }
    }

    final static EmailAvailabilityRequest createEmailAvailabilityRequest(boolean param0, String param1) {
        RuntimeException var2 = null;
        EmailAvailabilityRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            field_lb = (String) null;
          }
          stackIn_3_0 = new EmailAvailabilityRequest(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ta.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearStandardDialogStatics(byte param0) {
        field_jb = null;
        if (param0 != 24) {
          StandardContentDialog.isGuestSession(-39);
        }
        field_mb = null;
        field_kb = null;
        field_lb = null;
    }

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final static void openAppletRelativePage(int param0, String param1, java.applet.Applet param2) {
        try {
          java.net.URL var3 = null;
          if (param0 != -320) {
            StandardContentDialog.initializeMission((byte) 125, -53);
          }
          try {
            var3 = new java.net.URL(param2.getCodeBase(), param1);
            var3 = ByteStorage.addUpdatedSessionParameters(param2, true, var3);
            ArchiveIndex.openExternalUrl(param2, var3.toString(), (byte) -97, true);
          } catch (Exception exception) {
            exception.printStackTrace();
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_lb = "There are five more security locks active on this level. I need to find and deactivate them.";
        field_kb = "The bridge is up this corridor. I'll need to deal with the turrets.";
    }
}
