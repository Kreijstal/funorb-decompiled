/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuInputDispatcher {
    static String field_e;
    static volatile int field_d;
    static int field_b;
    static String field_c;
    static int field_a;

    final static void dispatchGameMenuInput(int param0) {
        int stackIn_7_0 = 0;
        boolean stackIn_8_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var1_intLifetime1;
        int var1_intLifetime2;
        int var1_intLifetime3;
        var2 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (ClientLookupTables.field_h.field_d != 3) {
            while (AlphaWidgetContainer.pollKeyboardEvent((byte) 121)) {
              if (InfestStationMissionScript.field_e == 80 &&
                ClientLookupTables.field_h.field_p == 0) {
                ClientLookupTables.field_h.field_p = 256;
                stackIn_7_0 = -123;
                stackIn_8_1 = !(SavedRasterState.field_q);
                HudTextAndScoreLookupSupport.setAlternateMovementKeysWithIntGuard(stackIn_7_0, stackIn_8_1);
              }
              if (ClientLookupTables.field_h == null) {
                continue;
              }
              ClientLookupTables.field_h.field_K = true;
              if (13 == InfestStationMissionScript.field_e &&
                0 == ClientLookupTables.field_h.field_p) {
                if (1 == PendingByteArrayRead.field_l) {
                  RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[4], 100, EncodedNameCredentials.field_i);
                }
                ClientLookupTables.field_h.activateDefaultActionForScreen((byte) -100);
                continue;
              }
              if (ClientLookupTables.field_h.field_d != 1 &&
                7 != ClientLookupTables.field_h.field_d) {
                if (InfestStationMissionScript.field_e == 98) {
                  if (PendingByteArrayRead.field_l == 1) {
                    RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[3], 100, EncodedNameCredentials.field_i);
                  }
                  ClientLookupTables.field_h.handleUpNavigation((byte) -104);
                }
                if (InfestStationMissionScript.field_e == 99) {
                  if (1 == PendingByteArrayRead.field_l) {
                    RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[3], 100, EncodedNameCredentials.field_i);
                  }
                  ClientLookupTables.field_h.handleDownNavigation((byte) 124);
                }
                if (102 == InfestStationMissionScript.field_e) {
                  if (1 == PendingByteArrayRead.field_l) {
                    var1_int = 1;
                    if (ClientLookupTables.field_h.field_f == 12 &&
                      EncodedNameCredentials.field_i <= 0) {
                      var1_int = 0;
                    }
                    if (ClientLookupTables.field_h.field_f == 13 &&
                      PositionalAmbientSoundLoop.field_p <= 0) {
                      var1_int = 0;
                    }
                    if (var1_int != 0) {
                      RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[4], 100, EncodedNameCredentials.field_i);
                    }
                  }
                  ClientLookupTables.field_h.handleLeftNavigation(-109);
                  ClientLookupTables.field_h.handleLeftNavigation(-96);
                  ClientLookupTables.field_h.handleLeftNavigation(-64);
                  ClientLookupTables.field_h.handleLeftNavigation(param0 + 27474);
                  ClientLookupTables.field_h.handleLeftNavigation(-113);
                  ClientLookupTables.field_h.handleLeftNavigation(-16);
                  ClientLookupTables.field_h.handleLeftNavigation(-57);
                  ClientLookupTables.field_h.handleLeftNavigation(-74);
                }
                if (InfestStationMissionScript.field_e == 103) {
                  if (PendingByteArrayRead.field_l == 1) {
                    var1_intLifetime3 = 1;
                    if (12 == ClientLookupTables.field_h.field_f &&
                      EncodedNameCredentials.field_i >= 64) {
                      var1_intLifetime3 = 0;
                    }
                    if (13 == ClientLookupTables.field_h.field_f &&
                      PositionalAmbientSoundLoop.field_p >= 256) {
                      var1_intLifetime3 = 0;
                    }
                    if (var1_intLifetime3 != 0) {
                      RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[4], 100, EncodedNameCredentials.field_i);
                    }
                  }
                  ClientLookupTables.field_h.handleRightNavigation(param0 ^ 27640);
                  ClientLookupTables.field_h.handleRightNavigation(param0 ^ 27547);
                  ClientLookupTables.field_h.handleRightNavigation(-63);
                  ClientLookupTables.field_h.handleRightNavigation(-127);
                  ClientLookupTables.field_h.handleRightNavigation(106);
                  ClientLookupTables.field_h.handleRightNavigation(param0 + 27474);
                  ClientLookupTables.field_h.handleRightNavigation(param0 ^ 27559);
                  ClientLookupTables.field_h.handleRightNavigation(param0 ^ 27548);
                }
              } else {
                GamePacketDiagnostics.field_i = InfestStationMissionScript.field_e;
              }
              if (96 == InfestStationMissionScript.field_e) {
                if (PendingByteArrayRead.field_l == 1) {
                  var1_intLifetime1 = 1;
                  if (ClientLookupTables.field_h.field_f == 12 &&
                    0 >= EncodedNameCredentials.field_i) {
                    var1_intLifetime1 = 0;
                  }
                  if (13 == ClientLookupTables.field_h.field_f &&
                    PositionalAmbientSoundLoop.field_p <= 0) {
                    var1_intLifetime1 = 0;
                  }
                  if (var1_intLifetime1 != 0) {
                    RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[3], 100, EncodedNameCredentials.field_i);
                  }
                }
                ClientLookupTables.field_h.handleLeftNavigation(param0 ^ 27620);
              }
              if (97 == InfestStationMissionScript.field_e) {
                if (PendingByteArrayRead.field_l == 1) {
                  var1_intLifetime2 = 1;
                  if (ClientLookupTables.field_h.field_f == 12 &&
                    EncodedNameCredentials.field_i >= 64) {
                    var1_intLifetime2 = 0;
                  }
                  if (13 == ClientLookupTables.field_h.field_f &&
                    256 <= PositionalAmbientSoundLoop.field_p) {
                    var1_intLifetime2 = 0;
                  }
                  if (var1_intLifetime2 != 0) {
                    RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[3], 100, EncodedNameCredentials.field_i);
                  }
                }
                ClientLookupTables.field_h.handleRightNavigation(param0 ^ 27552);
              }
              if (InfestStationMissionScript.field_e != 84 &&
                InfestStationMissionScript.field_e != 83) {
                continue;
              }
              if (PendingByteArrayRead.field_l == 1) {
                RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[4], 100, EncodedNameCredentials.field_i);
              }
              ClientLookupTables.field_h.activateMenuSelection((byte) 90);
            }
          }
          if (ClientLookupTables.field_h != null) {
            ClientLookupTables.field_h.updateMenuTick(LogoMesh.field_o, CachedArchiveSource.field_m, MousePositionAndCp1252Input.field_c, -99);
          }
          if (PendingIntegerArrayRequest.field_o) {
            LabeledWidgetContainer.toggleFullscreenNotice(false, (byte) -64);
            PendingIntegerArrayRequest.field_o = false;
          }
          if (param0 != -27587) {
            field_a = 95;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "cg.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        if (param0) {
          field_c = (String) null;
        }
        field_c = null;
    }

    static {
        field_d = 0;
        field_b = 0;
        field_c = "Plant explosives at each incursion point.";
    }
}
