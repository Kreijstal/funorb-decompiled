/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

public final class fleas extends NetworkGameClient {
    private RgbSprite field_C;
    static String field_H;
    static Random field_F;
    private static long[] field_J;
    private double field_M;
    private RgbSprite field_D;
    static int field_E;
    private RgbSprite[] field_N;
    static int field_L;
    private static int[][] field_G;
    private static SoundCache field_K;
    static PacketBuffer field_B;
    static String field_I;
    public static boolean field_A;

    private final void handleFleaTileContact(int param0, boolean param1, int param2, int param3, int param4) {
        int stackIn_4_0 = 0;
        int stackIn_4_1 = 0;
        int stackIn_8_0 = 0;
        char stackIn_10_0 = 0;
        int stackIn_27_0 = 0;
        int stackIn_42_0 = 0;
        int stackIn_74_0 = 0;
        int stackIn_74_1 = 0;
        int stackIn_143_0 = 0;
        PcmSample stackIn_144_1 = null;
        int stackIn_165_0 = 0;
        int stackIn_182_0 = 0;
        int stackIn_182_1 = 0;
        int stackIn_186_0 = 0;
        char stackIn_188_1 = 0;
        int stackIn_208_0 = 0;
        int stackIn_213_0 = 0;
        int stackIn_213_1 = 0;
        int stackIn_217_0 = 0;
        int stackIn_233_0 = 0;
        int stackIn_248_0 = 0;
        RuntimeException decompiledCaughtException = null;
        char stackOut_9_0;
        char stackOut_187_1;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int stackIn_4_0Lifetime1;
        int stackIn_4_1Lifetime1;
        int stackIn_182_0Lifetime1;
        int stackIn_182_1Lifetime1;
        int stackIn_213_0Lifetime1;
        int stackIn_213_1Lifetime1;
        int stackIn_233_0Lifetime1;
        int var6_intLifetime1;
        int var6_intLifetime2;
        int var6_intLifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        int var8Lifetime4Lifetime1;
        int var9Lifetime4Lifetime1;
        var12 = field_A ? 1 : 0;
        try {
          boolean decompiledFrameCompleted4 = true;
          if (10 == IntHashTable.field_c[param3][param0]) {
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(105, Cp1252TextDecoder.field_a, 100, 63);
            CorrectedClock.field_c[ArchiveSourceManager.field_h] = param3;
            ClientNoticeContent.field_e[ArchiveSourceManager.field_h] = param0;
            TypeDescriptorResolver.field_a[ArchiveSourceManager.field_h] = PacketBuffer.field_j;
            ArchiveSourceManager.field_h = ArchiveSourceManager.field_h + 1;
            var6_int = param3 - 1;
            while (true) {
              stackIn_4_0 = param3 + 1;
              stackIn_4_1 = var6_int;
              if (stackIn_4_0 < stackIn_4_1) {
                break;
              }
              stackIn_27_0 = -1 + param0;
              if (var12 != 0) {
                decompiledFrameCompleted4 = false;
                break;
              }
              var7 = stackIn_27_0;
              while (true) {
                stackIn_8_0 = var7;
                if (stackIn_8_0 <= param0 + 1) {
                  stackOut_9_0 = IntHashTable.field_c[var6_int][var7];
                  stackIn_4_0Lifetime1 = stackOut_9_0;
                  stackIn_10_0 = stackOut_9_0;
                  stackIn_4_1Lifetime1 = 15;
                  if (stackIn_10_0 == stackIn_4_1Lifetime1) {
                    IntHashTable.field_c[var6_int][2 + var7] = '\002';
                  }
                  IntHashTable.field_c[var6_int][var7] = '\0';
                  this.refreshFanAirflowBounds((byte) -120, var7, var6_int);
                  var8 = 0;
                  while (var8 < 4) {
                    stackIn_8_0 = 0;
                    var9 = stackIn_8_0;
                    while (var9 < 4) {
                      IntrusiveNode.field_e[var8 + 4 * var6_int][4 * var7 + var9] = 0;
                      var9++;
                    }
                    var8++;
                  }
                  var7++;
                  continue;
                }
                break;
              }
              var6_int++;
            }
          }
          if (decompiledFrameCompleted4) {
            stackIn_27_0 = IntHashTable.field_c[param3][param0];
          }
          boolean decompiledFrameCompleted3 = true;
          if (stackIn_27_0 == 5) {
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(102, BitPacketBuffer.field_l, 100, 63);
            IntHashTable.field_c[param3][param0] = '\0';
            this.refreshFanAirflowBounds((byte) -117, param0, param3);
            WidgetTheme.field_o[param2] = 1;
            var8Lifetime1 = 0;
            while (var8Lifetime1 < 4) {
              stackIn_42_0 = 0;
              if (var12 != 0) {
                decompiledFrameCompleted3 = false;
                break;
              }
              var9Lifetime1 = stackIn_42_0;
              while (4 > var9Lifetime1) {
                IntrusiveNode.field_e[var8Lifetime1 + param3 * 4][var9Lifetime1 + param0 * 4] = 0;
                var9Lifetime1++;
              }
              var8Lifetime1++;
            }
          }
          if (decompiledFrameCompleted3) {
            stackIn_42_0 = ~IntHashTable.field_c[param3][param0];
          }
          if (stackIn_42_0 == -7 &&
            param4 == 2) {
            IntHashTable.field_c[param3][param0] = '!';
            field_G[param3][param0] = 2;
            WidgetTheme.field_o[param2] = 2;
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(-70, LinkTextPainter.field_k, 100, 384 / DialControlPainter.field_h);
            DialControlPainter.field_h = DialControlPainter.field_h + 12;
            if (DialControlPainter.field_h > 32) {
              DialControlPainter.field_h = 32;
            }
          }
          if (7 == IntHashTable.field_c[param3][param0] &&
            2 == param4 &&
            0 == ModalDialog.field_H) {
            var7Lifetime1 = MenuSelectionInput.field_g;
            var6_intLifetime1 = 0;
            while (true) {
              if (MenuSelectionInput.field_g > var6_intLifetime1) {
                stackIn_74_0 = param3;
                stackIn_74_1 = ModalDialogHost.field_F[var6_intLifetime1];
                if (var12 == 0) {
                  if (stackIn_74_0 == stackIn_74_1 &&
                    param0 == ReconnectDialogSupport.field_b[var6_intLifetime1]) {
                    var7Lifetime1 = var6_intLifetime1;
                  }
                  var6_intLifetime1++;
                  continue;
                }
              } else {
                stackIn_74_0 = ~var7Lifetime1;
                stackIn_74_1 = ~MenuSelectionInput.field_g;
              }
              if (stackIn_74_0 == stackIn_74_1 ||
                ArchiveSourceManager.field_b[var7Lifetime1] != 4) {
                ArchiveSourceManager.field_b[var7Lifetime1] = 4;
                QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(-91, AchievementUnlockRequest.field_p, 100, 63);
              }
              if (~MenuSelectionInput.field_g != ~var7Lifetime1) {
                break;
              }
              ModalDialogHost.field_F[var7Lifetime1] = param3;
              ReconnectDialogSupport.field_b[var7Lifetime1] = param0;
              WidgetStyleProperties.field_C[var7Lifetime1] = 0;
              IntHashTable.field_c[param3][param0 - 2] = '\036';
              this.refreshFanAirflowBounds((byte) -89, param0 - 2, param3);
              MenuSelectionInput.field_g = MenuSelectionInput.field_g + 1;
              break;
            }
          }
          if ((IntHashTable.field_c[param3][param0] == 13 ||
            27 == IntHashTable.field_c[param3][param0]) &&
            3 != param4) {
            AwardServiceSupport.field_d[param2] = 1;
            EditableTextField.field_U = true;
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(-59, SectorCacheStore.field_a, 100, 63);
          }
          if (16 == IntHashTable.field_c[param3][param0] ||
            IntHashTable.field_c[param3][param0] == 29) {
            if (~IsaacRandom.field_b == ~param3 &&
              ~CheckboxPainter.field_m == ~param0) {
              var10 = TrigonometricLookupTables.field_d;
              var11 = DisplayMode.field_b;
              if (var12 != 0) {
                var10 = IsaacRandom.field_b;
                var11 = CheckboxPainter.field_m;
              }
            } else {
              var10 = IsaacRandom.field_b;
              var11 = CheckboxPainter.field_m;
            }
            if (IntHashTable.field_c[var10][var11] == 16 ||
              IntHashTable.field_c[var10][var11] == 29) {
              if (FleaHorizontalMotionState.field_a[param2] > 0 &&
                0 >= IntrusiveNode.field_e[4 + var10 * 4][4 * var11]) {
                FleaPositionState.field_a[param2] = 16 + 16 * var10;
                ReconnectOverlaySupport.field_b[param2] = var11 * 16;
                QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(89, RasterStateSnapshot.field_s, 100, 63);
              }
              if (0 > FleaHorizontalMotionState.field_a[param2] &&
                IntrusiveNode.field_e[var10 * 4 - 1][4 * var11] <= 0) {
                FleaPositionState.field_a[param2] = var10 * 16 - 4;
                ReconnectOverlaySupport.field_b[param2] = 16 * var11;
                QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(116, RasterStateSnapshot.field_s, 100, 63);
              }
            }
          }
          if (17 == IntHashTable.field_c[param3][param0] ||
            IntHashTable.field_c[param3][param0] == 31) {
            AwardServiceSupport.field_d[param2] = 1;
            MenuSelectionInput.field_f = MenuSelectionInput.field_f + 1;
            MenuControl.field_p.addLevelPoints(-121, 100);
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(102, AccountDialogState.field_f, 100, 63);
          }
          if (!param1) {
            field_K = (SoundCache) null;
          }
          if (IntHashTable.field_c[param3][param0] == 19 &&
            IntrusiveDequeCursor.field_c == 0) {
            stackIn_143_0 = 117;
            if (RadialSelectorWidget.field_L < 0) {
              stackIn_144_1 = DelayedInboundPacket.field_o;
            } else {
              stackIn_144_1 = RankingRequest.field_k;
            }
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(stackIn_143_0, stackIn_144_1, 100, 63);
            GouraudSpanRenderer.field_d = -GouraudSpanRenderer.field_d;
            RadialSelectorWidget.field_L = -RadialSelectorWidget.field_L;
            IntrusiveDequeCursor.field_c = 3;
            ModalDialog.field_H = 4 - ModalDialog.field_H;
            if (param4 < 2) {
              FleaHorizontalMotionState.field_a[param2] = -FleaHorizontalMotionState.field_a[param2];
            }
          }
          boolean decompiledFrameCompleted2 = true;
          if (IntHashTable.field_c[param3][param0] == 21 &&
            param4 < 2) {
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(-102, ReflectionCheckRequest.field_l, 100, 63);
            IntHashTable.field_c[param3][param0] = '\0';
            this.refreshFanAirflowBounds((byte) -115, param0, param3);
            FleaHorizontalMotionState.field_a[param2] = -FleaHorizontalMotionState.field_a[param2];
            var8Lifetime2 = 0;
            while (var8Lifetime2 < 4) {
              stackIn_165_0 = 0;
              if (var12 != 0) {
                decompiledFrameCompleted2 = false;
                break;
              }
              var9Lifetime2 = stackIn_165_0;
              while (var9Lifetime2 < 4) {
                IntrusiveNode.field_e[var8Lifetime2 + 4 * param3][4 * param0 + var9Lifetime2] = 0;
                var9Lifetime2++;
              }
              var8Lifetime2++;
            }
          }
          if (decompiledFrameCompleted2) {
            stackIn_165_0 = IntHashTable.field_c[param3][param0];
          }
          if (stackIn_165_0 == 22 &&
            2 == param4) {
            IntHashTable.field_c[param3][param0] = '\032';
            ArchiveIndex.field_e[PasswordValidator.field_q] = param3;
            DisplayMode.field_d[PasswordValidator.field_q] = param0;
            LoginMethodCookie.field_d[PasswordValidator.field_q] = param2;
            PasswordValidator.field_q = PasswordValidator.field_q + 1;
          }
          boolean decompiledFrameCompleted1 = true;
          if (IntHashTable.field_c[param3][param0] == 23) {
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(-120, ByteArrayPoolSupport.field_g, 100, 63);
            if (15 == CurrentLevelState.field_a &&
              field_E == 0) {
              RankingRequest.unlockAward(-25389, 4, 251, CurrentLevelState.field_a);
            }
            var6_intLifetime2 = 0;
            while (true) {
              stackIn_182_0 = var6_intLifetime2;
              stackIn_182_1 = 40;
              if (stackIn_182_0 >= stackIn_182_1) {
                break;
              }
              stackIn_208_0 = 0;
              if (var12 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
              var7Lifetime2 = stackIn_208_0;
              while (true) {
                stackIn_186_0 = var7Lifetime2;
                if (stackIn_186_0 < 21) {
                  stackIn_182_0Lifetime1 = 23;
                  stackOut_187_1 = IntHashTable.field_c[var6_intLifetime2][var7Lifetime2];
                  stackIn_182_1Lifetime1 = stackOut_187_1;
                  stackIn_188_1 = stackOut_187_1;
                  if (stackIn_182_0Lifetime1 == stackIn_188_1 ||
                    IntHashTable.field_c[var6_intLifetime2][var7Lifetime2] == 20) {
                    IntHashTable.field_c[var6_intLifetime2][var7Lifetime2] = '\0';
                    this.refreshFanAirflowBounds((byte) -122, var7Lifetime2, var6_intLifetime2);
                    var8Lifetime3 = 0;
                    while (4 > var8Lifetime3) {
                      stackIn_186_0 = 0;
                      var9Lifetime3 = stackIn_186_0;
                      while (4 > var9Lifetime3) {
                        IntrusiveNode.field_e[var8Lifetime3 + var6_intLifetime2 * 4][var9Lifetime3 + var7Lifetime2 * 4] = 0;
                        var9Lifetime3++;
                      }
                      var8Lifetime3++;
                    }
                  }
                  var7Lifetime2++;
                  continue;
                }
                break;
              }
              var6_intLifetime2++;
            }
          }
          if (decompiledFrameCompleted1) {
            stackIn_208_0 = IntHashTable.field_c[param3][param0];
          }
          boolean decompiledFrameCompleted0 = true;
          if (stackIn_208_0 == 24) {
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(117, ByteArrayPoolSupport.field_g, 100, 63);
            var6_intLifetime3 = 0;
            while (true) {
              stackIn_213_0 = 40;
              stackIn_213_1 = var6_intLifetime3;
              if (stackIn_213_0 <= stackIn_213_1) {
                break;
              }
              stackIn_248_0 = 0;
              if (var12 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              var7Lifetime3 = stackIn_248_0;
              while (true) {
                stackIn_217_0 = 21;
                if (stackIn_217_0 > var7Lifetime3) {
                  stackIn_213_0Lifetime1 = ~IntHashTable.field_c[var6_intLifetime3][var7Lifetime3];
                  stackIn_213_1Lifetime1 = -25;
                  if (stackIn_213_0Lifetime1 == stackIn_213_1Lifetime1) {
                    IntHashTable.field_c[var6_intLifetime3][var7Lifetime3] = '\0';
                    this.refreshFanAirflowBounds((byte) -109, var7Lifetime3, var6_intLifetime3);
                    var8Lifetime4 = 0;
                    while (var8Lifetime4 < 4) {
                      stackIn_233_0 = 0;
                      var9Lifetime4 = stackIn_233_0;
                      while (4 > var9Lifetime4) {
                        IntrusiveNode.field_e[var6_intLifetime3 * 4 + var8Lifetime4][var7Lifetime3 * 4 + var9Lifetime4] = 0;
                        var9Lifetime4++;
                      }
                      var8Lifetime4++;
                    }
                  }
                  stackIn_233_0Lifetime1 = -19;
                  if (stackIn_233_0Lifetime1 == ~IntHashTable.field_c[var6_intLifetime3][var7Lifetime3]) {
                    IntHashTable.field_c[var6_intLifetime3][var7Lifetime3] = '\002';
                    this.refreshFanAirflowBounds((byte) -99, var7Lifetime3, var6_intLifetime3);
                    var8Lifetime4Lifetime1 = 0;
                    while (var8Lifetime4Lifetime1 < 4) {
                      stackIn_217_0 = 0;
                      var9Lifetime4Lifetime1 = stackIn_217_0;
                      while (var9Lifetime4Lifetime1 < 4) {
                        IntrusiveNode.field_e[var6_intLifetime3 * 4 + var8Lifetime4Lifetime1][var7Lifetime3 * 4 + var9Lifetime4Lifetime1] = 1;
                        var9Lifetime4Lifetime1++;
                      }
                      var8Lifetime4Lifetime1++;
                    }
                  }
                  var7Lifetime3++;
                  continue;
                }
                break;
              }
              var6_intLifetime3++;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_248_0 = -26;
          }
          if (stackIn_248_0 == ~IntHashTable.field_c[param3][param0]) {
            if (param4 == 3 ||
              RadialSelectorWidget.field_L != 1) {
              if (param4 == 1) {
                return;
              }
              if (-1 != RadialSelectorWidget.field_L) {
                return;
              }
            }
            AwardServiceSupport.field_d[param2] = 1;
            QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(87, LoginCredentials.field_e, 100, 63);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var6), "fleas.G(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void disposeClient(byte param0) {
        WidgetStyleProperties.disposeAudioOutputs(0);
        if (null != ResourceArchive.field_p) {
          IntrusiveNode.exitFullscreenMode(false);
        }
        if (param0 != -61) {
          return;
        }
        try {
          ClientShutdownSupport.shutdownClientServices(param0 ^ -62);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fleas.F(" + param0 + ')');
        }
    }

    private final void loadGameArtwork(byte param0) {
        int[] array$0 = null;
        int[] array$1 = null;
        int[] array$2 = null;
        RgbSprite[] array$3 = null;
        RgbSprite[] array$4 = null;
        RgbSprite dupTemp$5 = null;
        RgbSprite dupTemp$6 = null;
        int stackIn_3_0 = 0;
        int stackIn_3_1 = 0;
        int stackIn_17_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_19_1 = 0;
        int stackIn_40_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int[][] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4_int = 0;
        RgbSprite[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7_int = 0;
        int[] var7 = null;
        int var8_int = 0;
        RgbSprite var8 = null;
        RgbSprite[] var9 = null;
        RgbSprite[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        BeveledMenuButton var13 = null;
        BeveledMenuButton var14 = null;
        int var15_int = 0;
        VolumeSlider var15 = null;
        VolumeSlider var16 = null;
        int var17 = 0;
        int var6Lifetime1;
        var17 = field_A ? 1 : 0;
        try {
          QuickChatPhraseDefinition.field_t = ArchiveLoadProgress.loadBitmapSpriteFramesByName("blocks", "", SocketConnector.field_g, 89);
          VolumeSlider.field_s = ArchiveLoadProgress.loadBitmapSpriteFramesByName("fleas", "", SocketConnector.field_g, 67);
          var3 = -24 % ((-43 - param0) / 62);
          IntrusiveNode.field_b = (BitmapFont) ((Object) ArchiveLoadStep.loadBitmapFontByName(MusicPatchEnvelope.field_h, "squarish16", SocketConnector.field_g, (byte) 120, ""));
          var2 = new int[2][];
          var2[0] = ((PalettedBitmapFont) (IntrusiveNode.field_b)).field_P[0];
          array$0 = new int[var2[0].length];
          var2[1] = array$0;
          var4_int = 1;
          while (true) {
            stackIn_3_0 = var4_int;
            stackIn_3_1 = 2;
            if (stackIn_3_0 < stackIn_3_1) {
              stackIn_17_0 = 0;
              if (var17 == 0) {
                var5 = stackIn_17_0;
                while (var2[var4_int].length > var5) {
                  stackIn_3_0 = 3;
                  stackIn_3_1 = var5;
                  if (stackIn_3_0 <= stackIn_3_1) {
                    var2[var4_int][var5] = 1;
                  } else {
                    var2[var4_int][var5] = var2[0][var5];
                  }
                  var5++;
                }
                var4_int++;
                continue;
              }
            } else {
              ((PalettedBitmapFont) (IntrusiveNode.field_b)).field_P = var2;
              MatchingFieldValidator.field_p = (BitmapFont) ((Object) ArchiveLoadStep.loadBitmapFontByName(MusicPatchEnvelope.field_h, "fleafont_filled", SocketConnector.field_g, (byte) 115, ""));
              var2 = new int[4][];
              var2[0] = ((PalettedBitmapFont) (MatchingFieldValidator.field_p)).field_P[0];
              array$1 = new int[var2[0].length];
              var2[1] = array$1;
              array$2 = new int[var2[0].length];
              var2[2] = array$2;
              stackIn_17_0 = 1;
            }
            var4_int = stackIn_17_0;
            while (true) {
              stackIn_19_0 = 3;
              stackIn_19_1 = var4_int;
              if (stackIn_19_0 > stackIn_19_1) {
                stackIn_40_0 = 0;
                if (var17 == 0) {
                  var5 = stackIn_40_0;
                  while (var5 < var2[var4_int].length) {
                    stackIn_19_0 = var5;
                    stackIn_19_1 = 3;
                    if (stackIn_19_0 >= stackIn_19_1) {
                      if (1 == var4_int) {
                        var2[var4_int][var5] = 16777215;
                      } else if (var4_int == 2) {
                        var6 = var2[0][var5] >> 16 & 255;
                        var7_int = (65376 & var2[0][var5]) >> 8;
                        var8_int = var2[0][var5] & 255;
                        var2[var4_int][var5] = TextLayout.bitwiseOr(var8_int / 2, TextLayout.bitwiseOr(var6 / 2 << 16, var7_int / 2 << 8));
                      }
                    } else {
                      var2[var4_int][var5] = var2[0][var5];
                    }
                    var5++;
                  }
                  var4_int++;
                  continue;
                }
              } else {
                TerrainBackdropSprites.field_a = new RgbSprite[3];
                ((PalettedBitmapFont) (MatchingFieldValidator.field_p)).field_P = var2;
                TerrainBackdropSprites.field_a[0] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "texture_1");
                TerrainBackdropSprites.field_a[1] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "texture_3");
                TerrainBackdropSprites.field_a[2] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "texture_5");
                TriangleMesh.field_C = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "main_background");
                ArchiveContainerDecoder.field_c = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "back_background");
                TypeDescriptorResolver.field_d = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "ingame_back");
                TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "ingame_banner");
                ResizableModalDialog.field_P = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "ingame_title");
                stackIn_40_0 = QuickChatPhraseDefinition.field_t.length + 1;
              }
              var4 = new RgbSprite[stackIn_40_0];
              var5 = 0;
              do {
                if (!(QuickChatPhraseDefinition.field_t.length > var5)) {
                  var4[32] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "block_water");
                  QuickChatPhraseDefinition.field_t = var4;
                  CanvasRasterSupport.field_c = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_select_arrow");
                  MusicPatchNode.field_m = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_select_arrow_pressed");
                  LoginHandshakeValue.field_b = FullscreenNoticeType.loadTrimmedNineSliceFramesByName(SocketConnector.field_g, "level_select_frame", "", (byte) 61);
                  GameAppletSupport.field_a = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_select_preview_frame");
                  DualLinkNode.field_n = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_select_slider_tab");
                  MouseInputHandler.field_e = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_select_bracket");
                  GuestPlayConfirmationForm.field_G = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_select_scroll_bg");
                  MusicPatchEnvelope.field_a = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "main_title");
                  ReflectionCheckRequest.field_j = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "achievements_title");
                  QuickChatPhraseDefinition.field_v = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "instructions_title");
                  ViewportSizingController.field_g = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "highscores_title");
                  LevelSelectionArtwork.field_f = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "selectlevel_title");
                  RasterStateSnapshot.field_k = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_box_420");
                  ReconnectDialogSupport.field_c = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_box_480");
                  ModalDialog.field_I = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_complete_congratulations");
                  ModalDialogHost.field_E = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_complete_1");
                  LinkTextPainter.field_g = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_complete_2");
                  MusicPatchNode.field_s = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "level_complete_3");
                  TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "game_complete_backdrop");
                  this.field_C = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "mb_price_background");
                  this.field_N = ArchiveLoadProgress.loadBitmapSpriteFramesByName("mb_screenshots", "", SocketConnector.field_g, 92);
                  this.field_D = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "mb_foreground");
                  ArchiveConnectionState.field_t = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "game_complete_title");
                  LoginBufferState.field_e = SocketConnector.loadFirstIndexedSpriteByName("slider_back", SocketConnector.field_g, (byte) 127, "");
                  GameDataReplySupport.field_c = SocketConnector.loadFirstIndexedSpriteByName("slider_left", SocketConnector.field_g, (byte) -71, "");
                  CorrectedClock.field_f = SocketConnector.loadFirstIndexedSpriteByName("slider_right", SocketConnector.field_g, (byte) -79, "");
                  IncomingPacketSupport.field_f = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "slider_tab");
                  MusicPatchPcmStream.field_m = SocketConnector.loadFirstIndexedSpriteByName("checkbox_value_0", SocketConnector.field_g, (byte) -88, "");
                  UiComponent.field_l = SocketConnector.loadFirstIndexedSpriteByName("checkbox_value_1", SocketConnector.field_g, (byte) -13, "");
                  EmailFormatValidator.field_n = ArchiveLoadProgress.loadBitmapSpriteFramesByName("countdown", "", SocketConnector.field_g, 103);
                  FireworkParticle.field_f = new RgbSprite[EmailFormatValidator.field_n.length];
                  break;
                }
                var4[var5] = QuickChatPhraseDefinition.field_t[var5];
                var5++;
              } while (var17 == 0);
              var5 = EmailFormatValidator.field_n.length - 1;
              do {
                if (var5 < 0) {
                  ArchiveProvider.field_b.setAsRasterTarget((byte) 125);
                  var5 = SoftwareRasterizer.field_d;
                  break;
                }
                FireworkParticle.field_f[var5] = EmailFormatValidator.field_n[var5].copy();
                FireworkParticle.field_f[var5].normalizeCanvas();
                FireworkParticle.field_f[var5].bindAsRenderTarget();
                SoftwareRasterizer.blurRectangle(5, 1, 0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
                var5--;
              } while (var17 == 0);
              var6Lifetime1 = SoftwareRasterizer.field_k;
              var7 = SoftwareRasterizer.field_a;
              var8 = new RgbSprite(640, 480);
              var8.bindAsRenderTarget();
              ArchiveContainerDecoder.field_c.drawScaled(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
              SoftwareRasterizer.blurRectangle(5, 5, 0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
              ArchiveContainerDecoder.field_c = var8;
              SoftwareRasterizer.setRasterBuffer(var7, var5, var6Lifetime1);
              AccountRegistrationPanel.field_P = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "explosion");
              HighscorePlayerEntry.field_d = ArchiveLoadProgress.loadBitmapSpriteFramesByName("achievementicons", "", SocketConnector.field_g, 103);
              var9 = new RgbSprite[3];
              var10 = new RgbSprite[3];
              var9[0] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "ingame_background_1");
              var9[1] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "ingame_background_2");
              var9[2] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "ingame_background_3");
              var11 = 0;
              do {
                if (var11 >= 3) {
                  ArchiveProvider.field_b.setAsRasterTarget((byte) 111);
                  LevelBackgroundSprites.field_c = new RgbSprite[2][];
                  array$3 = new RgbSprite[MenuSelectionInput.field_l[0]];
                  LevelBackgroundSprites.field_c[0] = array$3;
                  array$4 = new RgbSprite[MenuSelectionInput.field_l[1]];
                  LevelBackgroundSprites.field_c[1] = array$4;
                  break;
                }
                var10[var11] = new RgbSprite(640, 350);
                var10[var11].bindAsRenderTarget();
                var9[var11].drawScaled(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
                SoftwareRasterizer.blurRectangle(2, 2, 0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
                SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
                var11++;
              } while (var17 == 0);
              var11 = 0;
              do {
                if (var11 >= 10) {
                  var11 = 10;
                  break;
                }
                LevelBackgroundSprites.field_c[1][var11] = var10[0];
                var11++;
              } while (var17 == 0);
              do {
                if (20 <= var11) {
                  var11 = 20;
                  break;
                }
                LevelBackgroundSprites.field_c[1][var11] = var10[1];
                var11++;
              } while (var17 == 0);
              do {
                if (!(var11 < LevelBackgroundSprites.field_c[1].length)) {
                  var11 = 0;
                  break;
                }
                LevelBackgroundSprites.field_c[1][var11] = var10[2];
                var11++;
              } while (var17 == 0);
              do {
                if (var11 >= 14) {
                  var11 = 14;
                  break;
                }
                LevelBackgroundSprites.field_c[0][var11] = var10[0];
                var11++;
              } while (var17 == 0);
              do {
                if (28 <= var11) {
                  var11 = 28;
                  break;
                }
                LevelBackgroundSprites.field_c[0][var11] = var10[1];
                var11++;
              } while (var17 == 0);
              do {
                if (!(var11 < LevelBackgroundSprites.field_c[0].length)) {
                  ValidationStatusIcon.field_O = new RgbSprite[6];
                  ValidationStatusIcon.field_O[0] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_character_1");
                  ValidationStatusIcon.field_O[1] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_character_2");
                  ValidationStatusIcon.field_O[2] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_character_3");
                  ValidationStatusIcon.field_O[3] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_character_4");
                  ValidationStatusIcon.field_O[4] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_character_5");
                  ValidationStatusIcon.field_O[5] = TutorialHintText.loadFirstBitmapSpriteByName(252, SocketConnector.field_g, "", "menu_character_6");
                  dupTemp$5 = ValidationStatusIcon.field_O[0];
                  dupTemp$5.field_v = dupTemp$5.field_v - 200;
                  dupTemp$6 = ValidationStatusIcon.field_O[1];
                  dupTemp$6.field_v = dupTemp$6.field_v - 200;
                  SoundEffectPlayback.field_k = FullscreenNoticeType.loadTrimmedNineSliceFramesByName(SocketConnector.field_g, "frame", "", (byte) 61);
                  DequeWidgetContainer.field_E = FullscreenNoticeType.loadTrimmedNineSliceFramesByName(SocketConnector.field_g, "frame_bright", "", (byte) 61);
                  SpriteGeometry.field_z = FullscreenNoticeType.loadTrimmedNineSliceFramesByName(SocketConnector.field_g, "button_frame", "", (byte) 61);
                  LevelSelectionArtwork.field_b = FullscreenNoticeType.loadTrimmedNineSliceFramesByName(SocketConnector.field_g, "button_raised", "", (byte) 61);
                  OutgoingPacketState.initializeGameMenuDecorations((byte) 47);
                  var11 = MatchingFieldValidator.field_p.field_N;
                  FullscreenFocusCanvas.field_a = new RgbSprite(var11, var11);
                  FullscreenFocusCanvas.field_a.bindAsRenderTarget();
                  BufferedSocket.field_m.drawDownscaledAreaAveraged(0, 0, var11, var11);
                  BufferedSocket.field_m = null;
                  ArchiveProvider.field_b.setAsRasterTarget((byte) 109);
                  break;
                }
                LevelBackgroundSprites.field_c[0][var11] = var10[2];
                var11++;
              } while (var17 == 0);
              var12 = 10 * MatchingFieldValidator.field_p.field_N;
              ResourceArchive.field_c = new LevelSelectionList(45, -(var12 / 2) + 250, 340, var12, MatchingFieldValidator.field_p, CanvasRasterSupport.field_c, MusicPatchNode.field_m, DualLinkNode.field_n, GuestPlayConfirmationForm.field_G);
              ResourceArchive.field_c.field_Q = -16777216;
              ResourceArchive.field_c.field_r = -1862275584;
              ResourceArchive.field_c.field_F = -2241536;
              ResourceArchive.field_c.field_H = -16777214;
              ResourceArchive.field_c.field_u = 134217728;
              ResourceArchive.field_c.field_s = 0;
              ResourceArchive.field_c.field_w = 553648127;
              ResourceArchive.field_c.field_O = -1593901056;
              SingleChildWidgetContainer.field_C = new BeveledMenuButton("", 360, 20, MatchingFieldValidator.field_p);
              LoginPacketSupport.field_a = new BeveledMenuButton("", 360, 178, MatchingFieldValidator.field_p);
              MusicPatchEnvelope.field_b = new BeveledMenuButton("", 360, 395, MatchingFieldValidator.field_p);
              var13 = MusicPatchEnvelope.field_b;
              SingleChildWidgetContainer.field_C.field_d = 36;
              var14 = LoginPacketSupport.field_a;
              var14.field_d = 36;
              var13.field_d = 36;
              SingleChildWidgetContainer.field_C.field_n = 145;
              LoginPacketSupport.field_a.field_n = 205;
              MusicPatchEnvelope.field_b.field_n = 220;
              AppletCanvasState.field_f = new SpriteToggleButton(LoginPacketSupport.field_a.field_l, 420, MusicPatchPcmStream.field_m, UiComponent.field_l, InteractiveWidget.field_H, IntrusiveNode.field_b);
              AppletCanvasState.field_f.field_t = IntHashTable.field_f;
              var15_int = EmailValidationError.field_c.length - 1;
              do {
                if (var15_int < 0) {
                  var15_int = -1 + QuickChatPhraseRepository.field_a.length;
                  break;
                }
                EmailValidationError.field_c[var15_int] = new FadingTooltip(-1000, -1000, FleaPositionState.field_d[var15_int], AccountNameCheck.field_d);
                var15_int--;
              } while (var17 == 0);
              do {
                if (var15_int < 0) {
                  StripedProgressWidget.field_D = new BeveledMenuButton(FireworkBurst.field_d.toLowerCase(), 415, MusicPatchEnvelope.field_b.field_l, MatchingFieldValidator.field_p);
                  StripedProgressWidget.field_D.field_w = 16711680;
                  StripedProgressWidget.field_D.field_n = 220;
                  StripedProgressWidget.field_D.field_k = false;
                  StripedProgressWidget.field_D.field_A = 0;
                  StripedProgressWidget.field_D.field_C = -2;
                  StripedProgressWidget.field_D.field_x = -1;
                  StripedProgressWidget.field_D.field_E = 8388608;
                  StripedProgressWidget.field_D.field_B = 4194304;
                  StripedProgressWidget.field_D.field_d = 30;
                  StripedProgressWidget.field_D.field_D = 2;
                  StripedProgressWidget.field_D.field_F = 0;
                  TriangleMesh.field_y = new BeveledMenuButton(PendingGameDataQuery.field_l.toLowerCase(), StripedProgressWidget.field_D.field_a, StripedProgressWidget.field_D.field_l, MatchingFieldValidator.field_p);
                  TriangleMesh.field_y.field_C = StripedProgressWidget.field_D.field_C;
                  TriangleMesh.field_y.field_B = StripedProgressWidget.field_D.field_B;
                  TriangleMesh.field_y.field_A = StripedProgressWidget.field_D.field_A;
                  TriangleMesh.field_y.field_D = StripedProgressWidget.field_D.field_D;
                  TriangleMesh.field_y.field_d = 30;
                  TriangleMesh.field_y.field_E = StripedProgressWidget.field_D.field_E;
                  TriangleMesh.field_y.field_F = StripedProgressWidget.field_D.field_F;
                  TriangleMesh.field_y.field_k = true;
                  TriangleMesh.field_y.field_w = StripedProgressWidget.field_D.field_w;
                  TriangleMesh.field_y.field_x = StripedProgressWidget.field_D.field_x;
                  TriangleMesh.field_y.field_n = 220;
                  ModalDialogHost.field_G = new VolumeSlider(100, 100, 150, GameDataReplySupport.field_c, LoginBufferState.field_e, CorrectedClock.field_f, (RgbSprite) null, IncomingPacketSupport.field_f);
                  WeightedCacheEntry.field_w = new VolumeSlider(100, 100, 150, GameDataReplySupport.field_c, LoginBufferState.field_e, CorrectedClock.field_f, (RgbSprite) null, IncomingPacketSupport.field_f);
                  ModalDialogHost.field_G.field_A = 256;
                  break;
                }
                QuickChatPhraseRepository.field_a[var15_int] = new FadingTooltip(320, 240, TutorialHintText.field_a[var15_int], AccountNameCheck.field_d);
                QuickChatPhraseRepository.field_a[var15_int].field_J = 100;
                var15_int--;
              } while (var17 == 0);
              var15 = ModalDialogHost.field_G;
              var15.field_t = 256;
              var16 = WeightedCacheEntry.field_w;
              WeightedCacheEntry.field_w.field_A = 256;
              var16.field_t = 256;
              ModalDialogHost.field_G.field_r = true;
              SocketConnector.field_g = null;
              WeightedCacheEntry.field_w.field_r = true;
              return;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2_ref), "fleas.P(" + param0 + ')');
        }
    }

    final void renderClientFrame(boolean param0) {
        Object stackIn_5_0 = null;
        Object stackIn_11_0 = null;
        boolean stackIn_12_1 = false;
        boolean stackIn_77_0 = false;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var3Lifetime1;
        int var3Lifetime2;
        var4 = field_A ? 1 : 0;
        try {
          if (null != ResourceArchive.field_p) {
            stackIn_5_0 = ResourceArchive.field_p;
          } else {
            stackIn_5_0 = AppletCanvasState.field_e;
          }
          var2 = stackIn_5_0;
          if (StartupScreenState.shouldShowStartupOrConnectionScreen((byte) 123)) {
            stackIn_11_0 = var2;
            if (null == ResourceArchive.field_p) {
              stackIn_12_1 = DelayedInboundPacket.field_k;
            } else {
              stackIn_12_1 = true;
            }
            DiskCacheWorker.drawStartupOrLoginFrame((java.awt.Canvas) (stackIn_11_0), stackIn_12_1, param0);
            return;
          }
          if (!RadialSelectorWidget.field_T) {
            AccountDialogSupport.drawStartupProgressFrame((byte) -75, (java.awt.Canvas) (var2));
            return;
          }
          if (!BufferedSocket.isSavedProgressReady(-89)) {
            ResizableModalDialog.setStartupProgress(100.0f, IterableNodeHashTable.field_h, true);
            AccountDialogSupport.drawStartupProgressFrame((byte) -104, (java.awt.Canvas) (var2));
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          if (~ValidatedTextField.field_V != ~Cp1252TextDecoder.field_b) {
            if (DiskCacheWorker.field_g >= 16) {
              if (DiskCacheWorker.field_g == 16 &&
                ValidatedTextField.field_V == 10) {
                QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(114, WidgetTheme.field_q, 100, 63);
              }
              if (3 != Cp1252TextDecoder.field_b) {
              }
              if (-1 == ValidatedTextField.field_V) {
                FullscreenNoticeType.drawGameplayBoard(126);
                if (var4 != 0) {
                  TextLineMetrics.field_b[ValidatedTextField.field_V].drawMenuScreen(2);
                }
              } else {
                TextLineMetrics.field_b[ValidatedTextField.field_V].drawMenuScreen(2);
              }
              var3 = -DiskCacheWorker.field_g + 32 + 1;
              var3 = var3 * 16;
              if (var3 > 255) {
                var3 = 255;
              }
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 1, var3);
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (Cp1252TextDecoder.field_b == -1) {
                FullscreenNoticeType.drawGameplayBoard(-21);
                if (var4 != 0) {
                  TextLineMetrics.field_b[Cp1252TextDecoder.field_b].drawMenuScreen(2);
                }
              } else {
                TextLineMetrics.field_b[Cp1252TextDecoder.field_b].drawMenuScreen(2);
              }
              var3Lifetime2 = 1 + DiskCacheWorker.field_g;
              var3Lifetime2 = var3Lifetime2 * 16;
              if (var3Lifetime2 > 255) {
                var3Lifetime2 = 255;
              }
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 1, var3Lifetime2);
              if (var4 != 0) {
                if (-1 == Cp1252TextDecoder.field_b) {
                  FullscreenNoticeType.drawGameplayBoard(126);
                  TextLineMetrics.field_b[Cp1252TextDecoder.field_b].drawMenuScreen(2);
                } else {
                  TextLineMetrics.field_b[Cp1252TextDecoder.field_b].drawMenuScreen(2);
                }
              }
            }
          } else {
            if (-1 == Cp1252TextDecoder.field_b) {
              FullscreenNoticeType.drawGameplayBoard(126);
              if (var4 != 0) {
                TextLineMetrics.field_b[Cp1252TextDecoder.field_b].drawMenuScreen(2);
              }
            } else {
              TextLineMetrics.field_b[Cp1252TextDecoder.field_b].drawMenuScreen(2);
            }
          }
          if (!AchievementUnlockRequest.isGameOverlayOpen((byte) -72)) {
            if (AppletCookieSupport.requestConnectionAndCheckReady(15000)) {
              if (ResourceArchive.field_p == null) {
                stackIn_77_0 = DelayedInboundPacket.field_k;
              } else {
                stackIn_77_0 = true;
              }
              ReconnectOverlaySupport.drawDimmedDialogOverlay(stackIn_77_0, (byte) 121);
              if (var4 != 0) {
                SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
                NoticeFrameSetup.configureNoticeFrame(SoundEffectPlayback.field_k, SoundEffectPlayback.field_k[0].field_w, SoundEffectPlayback.field_k[0].field_t, (byte) 100);
              }
            }
          } else {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k);
            NoticeFrameSetup.configureNoticeFrame(SoundEffectPlayback.field_k, SoundEffectPlayback.field_k[0].field_w, SoundEffectPlayback.field_k[0].field_t, (byte) 100);
          }
          if (CheckboxWidget.field_L != 0) {
            var3Lifetime1 = DiskCacheWorker.field_g * 256 / 32;
            if (var3Lifetime1 > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k, 0, var3Lifetime1);
            }
          }
          if (DirectByteStorage.field_k >= 2) {
            AccountNameCheck.field_d.drawRightAligned("FPS: " + AccountCreationStage.field_c, 640, 480, 255, 16776960);
          }
          LoginPanel.drawRecentAwardNotification(param0);
          CanvasRasterSupport.drawRasterToCanvas(0, (java.awt.Canvas) (var2), (byte) -127, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2_ref), "fleas.D(" + param0 + ')');
        }
    }

    final void clearClientResources(int param0) {
        try {
          fleas.clearGameStaticReferences(param0 + 0);
          AccountDialogState.clearStaticReferences((byte) 69);
          GameLoginRequestState.clearStaticReferences(21230);
          ArchiveConnectionState.clearStaticReferences((byte) 99);
          Cp1252BufferSupport.clearStaticReferences(-12);
          IntrusiveDeque.clearStaticReferences(-29943);
          MidiPcmStream.clearDeclaredStaticReferences(-16257);
          AwardServiceSupport.clearAwardServiceStaticReferences(-2);
          SpriteSheetDecoder.clearStaticReferences(-29049);
          ArchiveContainerDecoder.clearStaticReferences((byte) -113);
          NetworkGameClient.clearAppletClientStaticReferences(param0 + 0);
          ContextualRuntimeException.clearStaticReferences(param0 ^ 55);
          GameAppletShell.clearAppletLoadingReferences(true);
          MouseInputHandler.clearStaticReferences((byte) -19);
          MouseWheelInput.clearStaticReferences(param0 ^ 107);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences((byte) -110);
          BitmapFont.clearStaticReferences();
          FleaPositionState.clearStaticReferences(false);
          IncomingPacketSupport.clearStaticReferences((byte) -72);
          CorrectedClock.clearStaticReferences(param0 + 1);
          AwardListRequests.clearAwardListSupportReferences((byte) -92);
          CanvasRasterSupport.clearStaticReferences(false);
          GuestProgressText.clearStaticReferences((byte) 81);
          LevelPreviewSupport.clearStaticReferences((byte) 71);
          TerrainBackdropSprites.clearStaticReferences(true);
          LocalPlayerNameState.clearLocalNameReference((byte) -127);
          ChatMessage.clearStaticReferences(param0 ^ 2);
          ClientNoticeContent.clearStaticReferences(3);
          PlayerDisplayNameState.clearStaticReferences(2);
          OutgoingPacketState.clearStaticReferences((byte) 85);
          FrameTimer.clearStaticReferences(param0 - 95);
          AwtRasterBuffer.clearStaticReferences((byte) -118);
          ArchiveLoadProgress.clearStaticReferences(71);
          FullscreenFocusCanvas.clearSpriteLoaderReference(-29039);
          ViewportSizingController.clearViewportStaticReferences((byte) 126);
          SoundCache.clearStaticReferences(0);
          ArchiveNetworkClient.clearStaticReferences(5);
          DiskCacheWorker.clearClientRuntimeReferences(105);
          ArchiveSourceManager.resetStaticState(true);
          BufferedRandomAccessFile.clearCacheFileReferences(-40);
          BufferedSocket.clearStaticReferences(123167272);
          LevelDefinition.clearStaticReferences((byte) -97);
          LevelSelectionList.releaseLevelListText(false);
          BeveledMenuButton.clearStaticReferences((byte) -53);
          VolumeSlider.clearStaticReferences(30537);
          SpriteToggleButton.clearStaticReferences(109);
          FadingTooltip.clearDeclaredStaticReferences(false);
          GameMenuController.clearStaticReferences(9973);
          GameScoreTracker.clearStaticReferences(true);
          TooltipState.clearStaticReferences((byte) 71);
          TutorialAndNoticeDrawing.clearStaticReferences(param0 ^ -6565);
          IntrusiveNode.clearStaticReferences(1);
          IntrusiveNodeHashTable.clearStaticReferences((byte) 87);
          MusicPatchNode.clearDeclaredStaticReferences(param0 ^ 93);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearDeclaredStaticReferences((byte) 112);
          AudioOutput.clearStaticReferences();
          CrossfadingMidiPcmStream.resetStaticState(false);
          CurrentLevelState.clearStaticReferences(false);
          MenuSelectionInput.clearMenuStaticReferences(param0 + 1);
          LoadingMessageSupport.clearStaticReferences((byte) 33);
          GouraudSpanRenderer.resetStaticState(param0 - 6617886);
          GameAudioResources.clearStaticReferences((byte) -120);
          FleaHorizontalMotionState.clearStaticReferences((byte) -79);
          GameAppletSupport.clearStaticReferences(13480);
          ArchiveIndex.clearStaticReferences((byte) 119);
          GzipDecompressor.clearStaticReferences((byte) -3);
          ArchiveProvider.clearStaticReferences((byte) 96);
          LoginRsaModulus.clearStaticReferences((byte) -127);
          RankingScoreColumn.clearStaticReferences(32768);
          LevelBackgroundSprites.clearStaticReferences((byte) -33);
          ModalDialogHost.releaseDeclaredStaticReferences(-7409);
          AccountCreationResultPanel.releaseDeclaredStaticReferences((byte) 124);
          StandardContentDialog.clearDialogAndMouseReferences(false);
          ProgressMessageDialog.clearDeclaredStaticReferences((byte) 127);
          AccountRegistrationPanel.clearAccountFormReferences(100);
          GuestPlayConfirmationForm.releaseLoginNoticeResources(param0 ^ 107);
          LoginPanel.releaseDeclaredStaticReferences(16777215);
          DisplayNameSelectionPanel.clearDeclaredStaticReferences((byte) -50);
          LoginHandshakeValue.clearStaticReferences((byte) 42);
          WidgetTheme.clearWidgetThemeStaticReferences((byte) 72);
          EmailFieldResources.clearStaticReferences((byte) 92);
          SynthesizerVoice.clearStaticReferences();
          RetainedLoginText.clearStaticReferences(-23740);
          TypeDescriptorResolver.clearStaticReferences(param0 ^ -99);
          DualLinkNode.clearDeclaredStaticReferences(-6);
          IndexedSpriteState.clearRankingSupportReferences(param0 ^ -91);
          SpriteGeometry.clearStaticReferences((byte) 62);
          AppletSettingsSupport.clearStaticReferences((byte) -95);
          GameSubmissionPackets.clearStaticReferences((byte) 123);
          FireworkEmitter.clearStaticReferences((byte) -9);
          BitPacketBuffer.clearDeclaredStaticReferences(8);
          PendingControlRequestState.clearStaticReferences(true);
          MenuControl.clearStaticReferences(false);
          PcmResampler.clearStaticReferences((byte) 127);
          MouseXState.clearStaticReferences(-1);
          PcmOutputWorker.clearStaticReferences(124);
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          MembershipAssets.clearStaticReferences(17077);
          AppletCookieSupport.clearStaticReferences(-9435);
          LevelUnlockState.clearStaticReferences(-5928);
          LoginCredentialType.clearStaticReferences((byte) 126);
          LoginCredentials.clearStaticReferences(param0 ^ -2);
          LoginTimingState.resetStaticState((byte) -73);
          ClientShutdownSupport.clearShutdownSupportReferences(true);
          IsaacRandom.clearStaticReferences(param0 - 119);
          MidiNoteMask.clearDeclaredStaticReferences(param0 ^ -100);
          MusicPatch.clearOptionalLoginText(-24464);
          MusicPatchEnvelope.clearStaticReferences(0);
          SocketArchiveNetworkClient.resetStaticState(false);
          SecondaryNodeQueue.clearStaticReferences(false);
          NetworkArchiveRequest.clearAccountDialogReferences(105);
          SectorCacheStore.clearKeyMapReferences(true);
          DiskArchiveRequest.resetStaticState(false);
          CachedArchiveSource.clearArchiveAndAccountSupportReferences(1);
          BoundedRandomAccessFile.clearStaticReferences(-930374320);
          StartupAudioTiming.resetStaticState(-2355);
          ArchiveRequest.releaseDeclaredStaticReferences(2);
          ReconnectDialogSupport.clearStaticReferences((byte) -42);
          FullscreenStatusDialog.discardDeclaredStaticReferences(-101);
          StartupScreenState.clearStaticReferences((byte) 87);
          DefaultTextWidgetRenderer.clearStaticReferences((byte) -92);
          MeshRasterViewport.clearStaticReferences();
          LoginBufferState.clearLoginBufferState(9330);
          MeshMaterial.clearStaticReferences((byte) -56);
          TriangleMesh.clearStaticReferences(param0 ^ -66);
          TrigonometricLookupTables.clearStaticReferences(true);
          LoginFormSupport.resetStaticState(false);
          FriendNameIndex.resetStaticState(26189);
          GameDataReplySupport.clearGameDataSupportReferences((byte) -127);
          NoticeActionState.clearStaticReferences(118);
          TutorialHintText.clearStaticReferences((byte) -24);
          WidgetStyleProperties.clearStaticReferences(true);
          SecondaryNodeHashTable.clearStaticReferences(param0 + 1);
          DelegatingCanvas.clearAccountResultResources((byte) -95);
          NoticeFrameSetup.clearStaticReferences((byte) 65);
          IntHashTable.clearStaticReferences(26113);
          ByteStorage.clearStaticReferences((byte) -75);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearBzip2StateReferences(true);
          ReflectionCheckRequest.clearDeclaredStaticReferences(-5);
          ByteArrayPoolSupport.clearStaticReferences(-46);
          AccountDialogSupport.clearAccountSupportText((byte) -120);
          StatefulWidgetPainter.clearDeclaredStaticReferences((byte) 116);
          DialControlPainter.clearStaticReferences(1);
          MarkerSliderPainter.clearMarkerSliderPainterStaticReferences(-111);
          TextLayout.clearStaticReferences((byte) -84);
          UiComponent.clearDeclaredStaticReferences(0);
          InteractiveWidget.releaseDeclaredStaticReferences(-1);
          SingleChildWidgetContainer.clearStaticReferences((byte) 2);
          ResizableModalDialog.clearStaticReferences(true);
          ModalDialog.releaseDeclaredStaticReferences(0);
          DequeWidgetContainer.clearStaticReferences((byte) -112);
          Cp1252TextDecoder.clearStaticReferences(param0 + 1);
          ClientErrorFormatting.resetStaticState(param0 + 6);
          QuickChatPhraseDefinition.releaseDeclaredStaticReferences(113);
          AppletCanvasState.clearStaticReferences(true);
          QuickChatPhraseRepository.clearStaticReferences(1);
          WeightedLruCache.resetStaticState(param0 + 1);
          RankingRatioNumeratorColumn.clearStaticReferences(4);
          HuffmanDecoder.clearStaticReferences((byte) -40);
          ClientMusicAndChatSupport.clearStaticReferences(-106);
          SocketConnector.clearStaticReferences(2067);
          ProxyAuthenticationRequiredException.clearStaticReferences(3505);
          NanoFrameTimer.clearStaticReferences((byte) 82);
          ImageProducerRasterBuffer.clearStaticReferences(0);
          DisplayMode.clearStaticReferences(-124);
          WhirlpoolHasher.clearStaticReferences(param0 ^ 1730);
          RecentAwardUnlock.clearStaticReferences(false);
          LabeledWidgetContainer.resetStaticState(1);
          ContentTransitionDialog.clearAccountCreationText((byte) -110);
          StripedProgressWidget.clearStaticReferences(true);
          NameSuggestionsPanel.clearDeclaredStaticReferences((byte) -20);
          RichTextWidget.discardDeclaredStaticReferences(-91);
          ValidationStatusIcon.clearGameResourceReferences(93);
          ValidationStatusWidget.resetDeclaredStaticReferences(-8011);
          CheckboxWidget.resetStaticState(false);
          TextFieldValidator.clearDisplayModeReferences(0);
          KeyboardSnapshotSupport.clearStaticReferences((byte) -73);
          RadialSelectorWidget.resetStaticState((byte) -101);
          MarkerSlider.discardDeclaredStaticReferences(-1);
          SoundFilter.clearStaticReferences();
          ReconnectOverlaySupport.resetStaticState(120);
          RichTextLayout.clearRichTextSupportReferences(-113);
          DirectByteStorage.clearGlowSupportReference(-1);
          GrowableIntArray.clearStaticReferences((byte) 110);
          DraggableWidgetContainer.clearDeclaredStaticReferences((byte) 89);
          DropTargetWidgetContainer.resetStaticState(param0 ^ 124);
          QuickChatParameterType.clearStaticReferences((byte) -94);
          IterableNodeHashTable.clearStaticReferences((byte) -112);
          SecondaryNodeDeque.clearStaticReferences(0);
          WeightedCacheEntry.releaseDeclaredStaticReferences(param0 ^ 67);
          StrongCacheEntry.discardDeclaredStaticReferences(-103);
          ProxySocketConnector.clearDeclaredStaticReferences(28);
          LevelSelectionArtwork.clearAppletDrawingReferences((byte) 126);
          NodeHashTableIterator.clearStaticReferences(105);
          SecondaryNodeDequeIterator.clearStaticReferences((byte) 58);
          HighscoreTableRequest.resetStaticState(61);
          HighscoreSubmission.clearDeclaredStaticReferences(param0 ^ 125);
          HighscorePlayerEntry.clearMembershipBenefitsReferences(-70);
          SoundEffectPlayback.clearStaticReferences((byte) -89);
          PendingControlRequest.clearControlRequestStaticReferences(-889323520);
          TintedButtonPainter.clearDeclaredStaticReferences((byte) -97);
          LinkTextPainter.clearStaticReferences(param0 ^ -4284);
          OutlinedTextPainter.clearStaticReferences(-122);
          PasswordTextPainter.resetStaticState(705);
          FramedCheckboxPainter.clearCheckboxPainterReferences(param0 - 36);
          AlphaWidgetContainer.clearDialogStatusReferences(0);
          ContactEntry.clearDeclaredStaticReferences(false);
          RankingRequest.clearStaticReferences((byte) 108);
          ArchiveLoadStep.clearStaticReferences((byte) -75);
          AwardListRequest.clearMenuLayoutReferences(true);
          AchievementUnlockRequest.clearStaticReferences((byte) -117);
          LevelProgressRequest.clearDeclaredStaticReferences(param0 + param0);
          LevelProgressUpdate.clearStaticReferences((byte) -92);
          AccountRequestState.releaseStatics((byte) -114);
          AccountServiceResult.clearStaticReferences(122);
          AccountNameCheck.clearStaticReferences((byte) 84);
          LoginProtocolState.clearStaticReferences(20760);
          DelayedInboundPacket.clearStaticReferences(false);
          DialogMessagePane.clearStaticReferences(false);
          FireworkBurst.clearStaticReferences((byte) -105);
          FireworkParticle.clearStaticReferences(-122);
          LoginMethodCookie.clearStaticReferences(param0 ^ 250);
          UsernameLoginCredentials.clearStaticReferences((byte) -117);
          AlternateUsernameLoginCredentials.clearStaticReferences(true);
          EmailLoginCredentials.clearStaticReferences((byte) 75);
          FullscreenNoticeType.clearPlatformTaskReferences(-100);
          RasterStateSnapshot.clearRasterAndTextReferences(8);
          PendingGameDataQuery.clearDeclaredStaticReferences(param0 ^ 116);
          PendingBinarySubmission.clearStaticReferences((byte) -88);
          WidgetStyleLayer.clearStaticReferences(false);
          TextLineMetrics.clearStaticReferences((byte) 11);
          AccountNameAvailabilityValidator.resetStaticState(false);
          EmailFormatValidator.clearStaticReferences((byte) -10);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences((byte) 2);
          AgeValidator.resetStaticState((byte) 113);
          MatchingFieldValidator.clearStaticReferences((byte) 115);
          AccountCreationStage.clearStaticReferences(false);
          TextHotspotBounds.clearRasterSupportReferences((byte) 27);
          LoginPacketSupport.clearLoginPacketSupportReferences(false);
          DebouncedFieldValidator.clearStaticReferences(param0 ^ -125);
          EmailValidationError.clearStaticReferences(param0 ^ 73);
          this.field_C = null;
          this.field_N = null;
          this.field_D = null;
          this.field_n = null;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fleas.M(" + param0 + ')');
        }
    }

    final static void resetFrameTiming(byte param0) {
        RuntimeException runtimeException = null;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_intLifetime1;
        var3 = field_A ? 1 : 0;
        try {
          SpriteSheetDecoder.field_b.resetTiming(12445);
          var1_int = 0;
          while (var1_int < 32) {
            HighscoreSubmission.field_q[var1_int] = 0L;
            var1_int++;
            if (var3 == 0) {
              continue;
            }
            break;
          }
          var2 = -69 / ((param0 + 16) / 46);
          var1_intLifetime1 = 0;
          while (var1_intLifetime1 < 32) {
            MembershipAssets.field_c[var1_intLifetime1] = 0L;
            var1_intLifetime1++;
            if (var3 != 0) {
              return;
            }
          }
          ArchiveNetworkClient.field_r = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fleas.C(" + param0 + ')');
        }
    }

    private final boolean loadGameResources(boolean param0, int param1) {
        LevelDefinition[] array$0 = null;
        LevelDefinition[] array$1 = null;
        Object stackIn_126_0 = null;
        byte[] stackIn_126_1 = null;
        Object stackIn_137_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        String var4_ref_String = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        Object stackIn_126_0Lifetime1;
        byte[] stackIn_126_1Lifetime1;
        byte[] var3Lifetime1;
        String var4_ref_StringLifetime1;
        var10 = field_A ? 1 : 0;
        try {
          MidiPcmStream.initializeGameTutorialText(true);
          if (null != GameAudioResources.field_a) {
            if (LevelSelectionArtwork.field_a.ensureIndexLoaded((byte) -100) &&
              LevelSelectionArtwork.field_a.tryLoadGroupByName("basic", -116) &&
              LevelSelectionArtwork.field_a.tryLoadGroupByName("roman12", -112) &&
              LevelSelectionArtwork.field_a.tryLoadGroupByName("roman20", -113)) {
              if (GameAudioResources.field_a.ensureIndexLoaded((byte) -110) &&
                GameAudioResources.field_a.tryLoadAllGroups(-116)) {
                if (MarkerSliderPainter.field_f.ensureIndexLoaded((byte) -125) &&
                  MarkerSliderPainter.field_f.tryLoadAllGroups(-128)) {
                  if (DualLinkNode.field_l.ensureIndexLoaded((byte) -102) &&
                    DualLinkNode.field_l.tryLoadAllGroups(-22)) {
                    if (EmailValidationError.field_d.ensureIndexLoaded((byte) -108) &&
                      EmailValidationError.field_d.tryLoadAllGroups(-72)) {
                      if (FramedCheckboxPainter.field_e.ensureIndexLoaded((byte) -104) &&
                        FramedCheckboxPainter.field_e.tryLoadAllGroups(-36)) {
                        if (SocketConnector.field_g.ensureIndexLoaded((byte) -124) &&
                          SocketConnector.field_g.tryLoadAllGroups(-76)) {
                          if (MusicPatchEnvelope.field_h.ensureIndexLoaded((byte) -122) &&
                            MusicPatchEnvelope.field_h.tryLoadAllGroups(-54)) {
                            if (GameAppletSupport.field_b.ensureIndexLoaded((byte) -106) &&
                              GameAppletSupport.field_b.tryLoadGroupByName("roman12", -106) &&
                              GameAppletSupport.field_b.tryLoadGroupByName("roman20", -118)) {
                              ResizableModalDialog.setStartupProgress(55.0f, TintedButtonPainter.field_s, true);
                              if (!param0) {
                                return false;
                              }
                              LoginMethodCookie.dismissProgressDialog(-128);
                              this.renderClientFrame(true);
                              field_K = new SoundCache(GameAudioResources.field_a, MarkerSliderPainter.field_f);
                              FrameTimer.field_b[0] = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "menu_select").toPcmSample();
                              FrameTimer.field_b[1] = AwardListRequest.generateSineToneSample(882, 2500, 1);
                              this.loadGameSoundEffects((byte) 87);
                              GameAudioResources.field_a = null;
                              fleas.resetFrameTiming((byte) -110);
                              return false;
                            }
                            ResizableModalDialog.setStartupProgress(31.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(GameAppletSupport.field_b, "roman12", MusicPatchEnvelope.field_j, AlternateUsernameLoginCredentials.field_q, (byte) 46), true);
                            return false;
                          }
                          ResizableModalDialog.setStartupProgress(30.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(MusicPatchEnvelope.field_h, "", MusicPatchEnvelope.field_j, AlternateUsernameLoginCredentials.field_q, (byte) 46), true);
                          return false;
                        }
                        ResizableModalDialog.setStartupProgress(25.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(SocketConnector.field_g, "", SecondaryNodeQueue.field_f, IterableNodeHashTable.field_e, (byte) 46), true);
                        return false;
                      }
                      ResizableModalDialog.setStartupProgress(20.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(FramedCheckboxPainter.field_e, "", CurrentLevelState.field_b, TextHotspotBounds.field_p, (byte) 46), true);
                      return false;
                    }
                    ResizableModalDialog.setStartupProgress(18.0f, MeshMaterial.formatArchiveGroupProgressById((byte) 127, 0, EmailValidationError.field_d, RankingRatioNumeratorColumn.field_c, GameLoginRequestState.field_b), true);
                    return false;
                  }
                  ResizableModalDialog.setStartupProgress(15.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(DualLinkNode.field_l, "", Bzip2State.field_G, KeyboardSnapshotSupport.field_c, (byte) 46), true);
                  return false;
                }
                ResizableModalDialog.setStartupProgress(10.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(MarkerSliderPainter.field_f, "", NetworkArchiveRequest.field_x, AccountNameAvailabilityValidator.field_n, (byte) 46), true);
                return false;
              }
              ResizableModalDialog.setStartupProgress(5.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(GameAudioResources.field_a, "", NetworkArchiveRequest.field_x, AccountNameAvailabilityValidator.field_n, (byte) 46), true);
              return false;
            }
            ResizableModalDialog.setStartupProgress(3.0f, LoadingMessageSupport.formatNamedArchiveGroupProgress(LevelSelectionArtwork.field_a, "basic", SecondaryNodeQueue.field_f, IterableNodeHashTable.field_e, (byte) 46), true);
            return false;
          }
          if (null != MarkerSliderPainter.field_f) {
            ResizableModalDialog.setStartupProgress(60.0f, TintedButtonPainter.field_s, true);
            this.renderClientFrame(true);
            MenuControl.loadCelebrationSound(-14277);
            MarkerSliderPainter.field_f = null;
            fleas.resetFrameTiming((byte) 76);
            return false;
          }
          if (FramedCheckboxPainter.field_e != null) {
            ResizableModalDialog.setStartupProgress(65.0f, WeightedCacheEntry.field_q, true);
            this.renderClientFrame(true);
            BufferedSocket.field_j = MusicTrack.load(FramedCheckboxPainter.field_e, "", "Flea Circus Titlescreen");
            DebouncedFieldValidator.field_h.prepareTrackSamples(field_K, EmailValidationError.field_d, 11498, 0, BufferedSocket.field_j);
            DisplayMode.field_e[0] = MusicTrack.load(FramedCheckboxPainter.field_e, "", "Flea Circus 1");
            DisplayMode.field_e[1] = MusicTrack.load(FramedCheckboxPainter.field_e, "", "Flea Circus 2");
            DisplayMode.field_e[2] = MusicTrack.load(FramedCheckboxPainter.field_e, "", "Flea Circus 3");
            var3_int = 0;
            do {
              if (var3_int >= 3) {
                field_K = null;
                EmailValidationError.field_d = null;
                FramedCheckboxPainter.field_e = null;
                fleas.resetFrameTiming((byte) -114);
                break;
              }
              DebouncedFieldValidator.field_h.prepareTrackSamples(field_K, EmailValidationError.field_d, 11498, 0, DisplayMode.field_e[var3_int]);
              var3_int++;
            } while (var10 == 0);
            return false;
          }
          if (null != LevelSelectionArtwork.field_a) {
            ResizableModalDialog.setStartupProgress(70.0f, ModalDialogHost.field_H, true);
            this.renderClientFrame(true);
            WeightedCacheEntry.field_u = TutorialHintText.loadFirstBitmapSpriteByName(252, LevelSelectionArtwork.field_a, "basic", "unachieved");
            BufferedSocket.field_m = TutorialHintText.loadFirstBitmapSpriteByName(252, LevelSelectionArtwork.field_a, "basic", "orbcoin");
            ProxyAuthenticationRequiredException.padSpriteToFourPixelGrid(BufferedSocket.field_m, (byte) -85);
            FireworkEmitter.field_g = TutorialHintText.loadFirstBitmapSpriteByName(252, LevelSelectionArtwork.field_a, "basic", "locked");
            AccountNameCheck.field_d = (BitmapFont) ((Object) MembershipAssets.loadBinaryBitmapFontByName("roman12", LevelSelectionArtwork.field_a, "", GameAppletSupport.field_b, 32));
            StripedProgressWidget.field_Q = (BitmapFont) ((Object) MembershipAssets.loadBinaryBitmapFontByName("roman20", LevelSelectionArtwork.field_a, "", GameAppletSupport.field_b, 32));
            LevelSelectionArtwork.field_a = null;
            fleas.resetFrameTiming((byte) 33);
            return false;
          }
          if (SocketConnector.field_g != null) {
            ResizableModalDialog.setStartupProgress(72.0f, ModalDialogHost.field_H, true);
            this.renderClientFrame(true);
            this.loadGameArtwork((byte) -111);
            MusicPatchEnvelope.field_h = null;
            SocketConnector.field_g = null;
            fleas.resetFrameTiming((byte) -116);
            return false;
          }
          if (DualLinkNode.field_l == null) {
            var3_int = 0;
            do {
              if (var3_int >= 11) {
                Cp1252TextDecoder.field_b = 0;
                BufferedRandomAccessFile.playBackgroundMusic(0, BufferedSocket.field_j);
                var3_int = 3072;
                break;
              }
              TextLineMetrics.field_b[var3_int] = new GameMenuController(var3_int);
              var3_int++;
            } while (var10 == 0);
            var4 = 30;
            var5 = 15;
            var6 = 10;
            var7 = -2;
            if (param1 <= 0) {
              fleas.readPackedMeshMaterials((BitPacketBuffer) null, -35);
            }
            var8 = this.field_C.field_w - 20;
            var9 = this.field_C.field_t - 20;
            GuestPlayConfirmationForm.configureGameNoticeLayout(var5, var6, var9, this.field_C, var8, var3_int, (byte) 125, var4, var7);
            GouraudSpanRenderer.setMembershipSlideshowSprites((byte) -122, this.field_N);
            StartupScreenState.setMenuTitleArtwork(this.field_D, BitPacketBuffer.field_m, 0);
            DualLinkNode.setMembershipGameLogo(false, ResizableModalDialog.field_P);
            VolumeSlider.configureMembershipOffers((java.applet.Applet) (this), 150, (byte) 44, 15488514, WidgetTheme.field_g, 1052688);
            IntrusiveDequeCursor.setSlideshowTiming(50, 106);
            LevelProgressRequests.setTargetFrameRate(50, 114);
            fleas.resetFrameTiming((byte) -71);
            return true;
          }
          ResizableModalDialog.setStartupProgress(98.0f, GuestProgressText.field_c, true);
          this.renderClientFrame(true);
          var5 = MenuSelectionInput.field_l[0];
          array$0 = new LevelDefinition[var5];
          AwardListRequest.field_m[0] = array$0;
          var6 = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameCompleted0 = true;
            boolean decompiledFrameCompleted1 = true;
            if (var5 > var6) {
              var4_ref_String = 1 + var6 + ".lvl";
              var3 = DualLinkNode.field_l.getFileByName(0, var4_ref_String, "");
              stackIn_126_0 = null;
              stackIn_126_1 = var3;
              if (var10 != 0) {
                while (true) {
                  if (stackIn_126_0 != stackIn_126_1) {
                    AwardListRequest.field_m[1][var6] = new LevelDefinition(var3);
                  }
                  var6++;
                  decompiledFrameCompleted1 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted1) {
                if (stackIn_126_0 != stackIn_126_1) {
                  AwardListRequest.field_m[0][var6] = new LevelDefinition(var3);
                }
                var6++;
                if (var10 == 0) {
                  continue;
                }
              }
            }
            if (decompiledFrameCompleted1) {
              var5 = MenuSelectionInput.field_l[1];
              array$1 = new LevelDefinition[var5];
              AwardListRequest.field_m[1] = array$1;
              var6 = 0;
              while (var6 < var5) {
                var4_ref_StringLifetime1 = "classic_" + (1 + var6) + ".lvl";
                var3Lifetime1 = DualLinkNode.field_l.getFileByName(0, var4_ref_StringLifetime1, "");
                stackIn_137_0 = null;
                if (var10 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                stackIn_126_0Lifetime1 = stackIn_137_0;
                stackIn_126_1Lifetime1 = var3Lifetime1;
                if (stackIn_126_0Lifetime1 != stackIn_126_1Lifetime1) {
                  AwardListRequest.field_m[1][var6] = new LevelDefinition(var3Lifetime1);
                }
                var6++;
              }
            }
            if (decompiledFrameCompleted0) {
              var6 = 0;
              while (var6 < 50) {
                CrossfadingMidiPcmStream.field_v[var6] = new RgbSprite(20, 20);
                EmailFieldResources.field_b[var6] = new RgbSprite(20, 20);
                var6++;
                if (var10 != 0) {
                  break scanLoop1;
                }
              }
              stackIn_137_0 = null;
            }
            DualLinkNode.field_l = (ResourceArchive) (stackIn_137_0);
            ProxySocketConnector.field_l = 2;
            CurrentLevelState.field_a = 0;
            fleas.resetFrameTiming((byte) -72);
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var3_ref), "fleas.R(" + param0 + ',' + param1 + ')');
        }
    }

    final void updateClient(int param0) {
        boolean discarded$0 = false;
        boolean stackIn_11_1 = false;
        int stackIn_165_1 = 0;
        boolean stackIn_166_2 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        AchievementUnlockRequest var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        var3 = field_A ? 1 : 0;
        try {
          PacketBuffer.field_j = PacketBuffer.field_j + 1;
          EmailFormatValidator.serviceAudioAndPruneEffects(-20846);
          if (ResourceArchive.field_p != null &&
            ResourceArchive.field_p.focusLost) {
            IntrusiveNode.exitFullscreenMode(false);
            IndexedSpriteState.showNoticeIfGameOverlayOpen((byte) -28);
          }
          stackIn_11_1 = (ResourceArchive.field_p != null);
          this.serviceFramework(stackIn_11_1, (byte) 63);
          if (MarkerSlider.field_Q) {
            this.openGameResourceArchives(true);
            MarkerSlider.field_Q = false;
          }
          if (DirectByteStorage.field_k >= 2) {
            boolean decompiledFrameCompleted0 = true;
            if (MidiPcmStream.field_H[1]) {
              var2_int = -1 + LevelUnlockState.field_a.length;
              while (var2_int >= 0) {
                LevelUnlockState.field_a[var2_int] = 999;
                var2_int--;
                if (var3 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if ((decompiledFrameCompleted0) && (MidiPcmStream.field_H[2] &&
              Cp1252TextDecoder.field_b == -1)) {
              BufferedSocket.advanceToNextLevel(120);
            }
            if (MidiPcmStream.field_H[86]) {
              if (MidiPcmStream.field_H[16]) {
                RankingRequest.unlockAward(-25389, 0, 255, 0);
              }
              if (MidiPcmStream.field_H[17]) {
                RankingRequest.unlockAward(-25389, 1, 254, 0);
              }
              if (MidiPcmStream.field_H[18]) {
                RankingRequest.unlockAward(-25389, 2, 253, 0);
              }
              if (MidiPcmStream.field_H[19]) {
                RankingRequest.unlockAward(-25389, 3, 252, 0);
              }
              if (MidiPcmStream.field_H[20]) {
                RankingRequest.unlockAward(param0 - 46823, 4, 251, 0);
              }
              if (MidiPcmStream.field_H[21]) {
                RankingRequest.unlockAward(param0 - 46823, 5, 250, 0);
              }
              if (MidiPcmStream.field_H[22]) {
                RankingRequest.unlockAward(-25389, 6, 249, 0);
              }
              if (MidiPcmStream.field_H[23]) {
                RankingRequest.unlockAward(-25389, 7, 248, 0);
              }
              if (MidiPcmStream.field_H[24]) {
                RankingRequest.unlockAward(-25389, 8, 247, 0);
              }
              if (MidiPcmStream.field_H[25]) {
                RankingRequest.unlockAward(param0 - 46823, 9, 246, 0);
              }
              if (MidiPcmStream.field_H[32]) {
                RankingRequest.unlockAward(-25389, 10, 245, 0);
              }
              if (MidiPcmStream.field_H[33]) {
                RankingRequest.unlockAward(-25389, 11, 244, 0);
              }
              if (MidiPcmStream.field_H[34]) {
                RankingRequest.unlockAward(-25389, 12, 243, 0);
              }
              if (MidiPcmStream.field_H[35]) {
                RankingRequest.unlockAward(-25389, 13, 242, 0);
              }
              if (MidiPcmStream.field_H[36]) {
                RankingRequest.unlockAward(param0 - 46823, 14, 241, 0);
              }
              if (MidiPcmStream.field_H[37]) {
                RankingRequest.unlockAward(-25389, 15, 240, 0);
              }
            }
          }
          if (StartupScreenState.shouldShowStartupOrConnectionScreen((byte) 80)) {
            this.updateLoginFlow((byte) -124);
            if (StartupScreenState.shouldShowStartupOrConnectionScreen((byte) -112)) {
              if (LevelBackgroundSprites.isClientReadyForGameplay(52)) {
                discarded$0 = this.loadGameResources(false, 47);
              }
              return;
            }
          }
          if (param0 != 21434) {
            this.field_C = (RgbSprite) null;
          }
          boolean decompiledFrameRemainder0 = true;
          if (RadialSelectorWidget.field_T) {
            if (!BufferedSocket.isSavedProgressReady(-101)) {
              AccountDialogState.pollSavedAwardsAndLevelProgress(false);
              decompiledFrameRemainder0 = !(!BufferedSocket.isSavedProgressReady(-104));
              if (decompiledFrameRemainder0) {
                LoginMethodCookie.dismissProgressDialog(-98);
                ProxyAuthenticationRequiredException.configureGameMenuScreens(param0 - 21512);
                if (8 == Cp1252TextDecoder.field_b) {
                  AccountNameAvailabilityValidator.refreshLevelSelectionEntries(-6359);
                }
                decompiledFrameRemainder0 = (Cp1252TextDecoder.field_b == 5);
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameRemainder0 = (field_L == 0))) {
                  Cp1252TextDecoder.field_b = 2;
                  PendingBinarySubmission.switchMenuScreen(2, false, param0 ^ -21496);
                  decompiledFrameRemainder0 = (var3 != 0);
                }
              }
            }
            if (decompiledFrameRemainder0) {
              if (AchievementUnlockRequest.isGameOverlayOpen((byte) -72)) {
                if (CheckboxWidget.field_L == 0) {
                  var2_int = StripedProgressWidget.pollNoticeMenuAction(param0 ^ 31053);
                  switch (var2_int) {
                    case 3:
                      EditableTextField.configureNoticeThemeAndDisplay(320, (byte) 110, MatchingFieldValidator.field_p.field_K + MatchingFieldValidator.field_p.field_y, LevelSelectionArtwork.field_b, 8, 2, MatchingFieldValidator.field_p, SpriteGeometry.field_z, 240, MatchingFieldValidator.field_p.field_y, true, 8);
                    default:
                      break;
                    case 4:
                      LinkTextPainter.startMenuTransition(-2, 0, false);
                      if (var3 == 0) {
                        break;
                      }
                    case 2:
                      IntrusiveNode.exitFullscreenMode(false);
                      break;
                  }
                  if (var3 != 0) {
                    this.updateMenuOrGame((byte) -85);
                  }
                } else {
                  this.updateMenuOrGame((byte) -85);
                }
                decompiledFrameRemainder0 = !(AchievementUnlockRequest.isGameOverlayOpen((byte) -72));
                if (decompiledFrameRemainder0) {
                  TextLineMetrics.field_b[Cp1252TextDecoder.field_b].initializeMenuSelection(true, true);
                  decompiledFrameRemainder0 = (var3 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                if (AppletCookieSupport.requestConnectionAndCheckReady(param0 - 6434)) {
                  stackIn_165_1 = -81;
                  stackIn_166_2 = (ResourceArchive.field_p != null);
                  var2_int = this.pollAccountUiActions((byte) stackIn_165_1, stackIn_166_2);
                  if (1 == var2_int ||
                    2 == var2_int) {
                    if (null != ResourceArchive.field_p) {
                      IntrusiveNode.exitFullscreenMode(false);
                    }
                    if (var2_int == 2) {
                      DisplayMode.openQuitPage(BoundedRandomAccessFile.getApplet((byte) -110), -52);
                    }
                  }
                  if (var3 != 0) {
                    this.updateMenuOrGame((byte) -85);
                    WidgetStyleLayer.pollAccountInterface(0, PendingControlRequestState.field_f);
                    if (this.loadGameResources(true, 46)) {
                      RadialSelectorWidget.field_T = true;
                    }
                  }
                } else {
                  this.updateMenuOrGame((byte) -85);
                  if (var3 != 0) {
                    WidgetStyleLayer.pollAccountInterface(0, PendingControlRequestState.field_f);
                    if (this.loadGameResources(true, 46)) {
                      RadialSelectorWidget.field_T = true;
                    }
                  }
                }
              }
            }
          } else {
            WidgetStyleLayer.pollAccountInterface(0, PendingControlRequestState.field_f);
            if (this.loadGameResources(true, 46)) {
              RadialSelectorWidget.field_T = true;
            }
          }
          if (!DiskArchiveRequest.isOfflineMode((byte) 79)) {
            do {
              var2 = (AchievementUnlockRequest) (LevelSelectionArtwork.field_e.removeFirst(-22033));
              if (null == var2) {
                if (var3 == 0) {
                  break;
                }
              } else {
                AccountDialogSupport.queueAchievementUnlock(var2, 4, -90);
              }
            } while (var3 == 0);
          }
          do {
            if (!IncomingPacketSupport.pollIncomingGamePacket(-55, TextLayout.field_b)) {
              SingleChildWidgetContainer.flushOutgoingGamePackets((byte) 41, 0);
              break;
            }
            this.dispatchCommonPacket(-12);
          } while (var3 == 0);
          if (StripedProgressWidget.shouldPollGameLogin(param0 ^ 21424)) {
            var2_int = this.reconnectAndResendRequests(false);
            if (var2_int == 2) {
              GrowableIntArray.enterConnectionLostState(false);
            }
          }
          RankingRequest.updateScoreVerificationCounters(-79);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2_ref), "fleas.B(" + param0 + ')');
        }
    }

    private final void updateMenuOrGame(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = field_A ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (0 == CheckboxWidget.field_L) {
            if (ValidatedTextField.field_V == Cp1252TextDecoder.field_b) {
              if (Cp1252TextDecoder.field_b == -1) {
                this.updateGameplay(param0 + 212);
                decompiledFrameRemainder0 = (var3 != 0);
              }
              if (decompiledFrameRemainder0) {
                TextLineMetrics.field_b[Cp1252TextDecoder.field_b].updateMenuInput((byte) 26);
                decompiledFrameRemainder0 = (var3 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              DiskCacheWorker.field_g = DiskCacheWorker.field_g + 1;
              if (DiskCacheWorker.field_g == 16 &&
                Cp1252TextDecoder.field_b == 10) {
                BufferedSocket.advanceToNextLevel(94);
              }
              if (Cp1252TextDecoder.field_b >= 0) {
                TextLineMetrics.field_b[Cp1252TextDecoder.field_b].advanceScrollingMenuSprites(-400);
              }
              decompiledFrameRemainder0 = (DiskCacheWorker.field_g == 32);
              if (decompiledFrameRemainder0) {
                if (Cp1252TextDecoder.field_b == 2) {
                  NoticeActionState.field_b = null;
                }
                Cp1252TextDecoder.field_b = ValidatedTextField.field_V;
                DiskCacheWorker.field_g = 0;
                decompiledFrameRemainder0 = (var3 != 0);
              }
            }
          }
          if (decompiledFrameRemainder0) {
            if (CheckboxWidget.field_L == 1) {
              DiskCacheWorker.field_g = DiskCacheWorker.field_g + 1;
              decompiledFrameRemainder0 = (32 == DiskCacheWorker.field_g);
              if (decompiledFrameRemainder0) {
                if (AchievementUnlockRequest.isGameOverlayOpen((byte) -72)) {
                  LabeledWidgetContainer.showLoginAfterOfflinePlay((byte) 106);
                  if (var3 != 0) {
                    NineSliceFrame.showOnlineLoginFromOfflineMode(500);
                  }
                } else {
                  NineSliceFrame.showOnlineLoginFromOfflineMode(500);
                }
                CheckboxWidget.field_L = 2;
                decompiledFrameRemainder0 = (var3 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              if (2 != CheckboxWidget.field_L) {
                DiskCacheWorker.field_g = DiskCacheWorker.field_g - 1;
                decompiledFrameRemainder0 = (DiskCacheWorker.field_g == 0);
                if (decompiledFrameRemainder0) {
                  CheckboxWidget.field_L = 0;
                  decompiledFrameRemainder0 = (var3 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                if (!DiskArchiveRequest.isOfflineMode((byte) 123)) {
                  ReflectionCheckRequest.field_x = LoginProtocolState.requestSavedAwards(16777215, 4);
                  if (null != MenuControl.field_p) {
                    MenuControl.field_p.queueHighscoreSubmission(param0 + 84);
                  }
                  Cp1252TextDecoder.field_b = ArchiveNetworkClient.field_l;
                  LabeledWidgetContainer.submitDeferredLevelProgress(param0 + 14);
                  if (Cp1252TextDecoder.field_b == -2) {
                    Cp1252TextDecoder.field_b = 0;
                    EditableTextField.configureNoticeThemeAndDisplay(320, (byte) 111, MatchingFieldValidator.field_p.field_y + MatchingFieldValidator.field_p.field_K, LevelSelectionArtwork.field_b, 8, 2, MatchingFieldValidator.field_p, SpriteGeometry.field_z, 240, MatchingFieldValidator.field_p.field_y, false, 8);
                    if (var3 != 0) {
                      Cp1252TextDecoder.field_b = FireworkEmitter.field_c;
                    }
                  }
                } else {
                  Cp1252TextDecoder.field_b = FireworkEmitter.field_c;
                }
                CheckboxWidget.field_L = 3;
                ValidatedTextField.field_V = Cp1252TextDecoder.field_b;
              }
            }
          }
          if (param0 != -85) {
            field_L = 71;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "fleas.N(" + param0 + ')');
        }
    }

    private final void openGameResourceArchives(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (TextLayout.field_a != null) {
            RasterStateSnapshot.loadLocalizedGameText((byte) -128, TextLayout.field_a);
            TextLayout.field_a = null;
            fleas.resetFrameTiming((byte) 79);
          }
          SocketConnector.field_g = GameDataReplySupport.openGameResourceArchive(8192, 1);
          GameAudioResources.field_a = GameDataReplySupport.openGameResourceArchive(8192, 2);
          if (!param0) {
            return;
          }
          DualLinkNode.field_l = GameDataReplySupport.openGameResourceArchive(8192, 3);
          MarkerSliderPainter.field_f = GameDataReplySupport.openGameResourceArchive(8192, 4);
          EmailValidationError.field_d = GameDataReplySupport.openGameResourceArchive(8192, 5);
          FramedCheckboxPainter.field_e = GameDataReplySupport.openGameResourceArchive(8192, 6);
          MusicPatchEnvelope.field_h = GameDataReplySupport.openGameResourceArchive(8192, 7);
          if (0 == CachedArchiveSource.field_y) {
            MidiPcmStream.initializeGameTutorialText(true);
          }
          ValidatedTextField.setMembershipBenefitsArchives(GameAppletSupport.field_b, 1, LevelSelectionArtwork.field_a);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "fleas.Q(" + param0 + ')');
        }
    }

    private final void refreshFanAirflowBounds(byte param0, int param1, int param2) {
        try {
          DialogMessagePane.recalculateFanAirflowBounds((byte) 31);
          if (param0 > -47) {
            fleas.resetFrameTiming((byte) -92);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fleas.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void writePendingControlRequest(int param0, PendingControlRequest param1, int param2) {
        RuntimeException runtimeException = null;
        BitPacketBuffer var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = OutgoingPacketState.field_b;
          var3.writeCipheredByte(8, param0);
          if (param2 != 2) {
            return;
          }
          var3.writeByte(-11, param1.field_n);
          var3.writeShort((byte) 76, param1.field_m);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("fleas.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void loadGameSoundEffects(byte param0) {
        PcmResampler var2 = null;
        try {
          var2 = new PcmResampler(22050, AudioOutput.field_a);
          FullscreenStatusDialog.field_ab = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_drops").toPcmSample().resample(var2);
          LevelProgressRequest.field_n = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_flea_die").toPcmSample().resample(var2);
          AccountDialogState.field_f = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_escape").toPcmSample().resample(var2);
          BoundedRandomAccessFile.field_g = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_placeblock").toPcmSample().resample(var2);
          VolumeSlider.field_C = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_placeramp").toPcmSample().resample(var2);
          BitPacketBuffer.field_l = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_balloon").toPcmSample().resample(var2);
          int var3 = 36 / ((-23 - param0) / 33);
          RankingRequest.field_n = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_land").toPcmSample().resample(var2);
          LinkTextPainter.field_k = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_spring").toPcmSample().resample(var2);
          SecondaryNodeQueue.field_d = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_spinplatform").toPcmSample().resample(var2);
          Cp1252TextDecoder.field_a = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_bomb").toPcmSample().resample(var2);
          SectorCacheStore.field_a = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_drowning").toPcmSample().resample(var2);
          ResourceArchive.field_n = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_fanloop").toPcmSample().resample(var2);
          AchievementUnlockRequest.field_p = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_spider").toPcmSample().resample(var2);
          RasterStateSnapshot.field_s = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_teleport_in").toPcmSample().resample(var2);
          ArchiveProvider.field_d = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_noplace").toPcmSample().resample(var2);
          RankingRequest.field_k = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_gravity_up").toPcmSample().resample(var2);
          DelayedInboundPacket.field_o = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_gravity_down").toPcmSample().resample(var2);
          ByteArrayPoolSupport.field_g = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_switch").toPcmSample().resample(var2);
          ReflectionCheckRequest.field_l = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_crumble").toPcmSample().resample(var2);
          DisplayMode.field_g = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_bridgecollapse").toPcmSample().resample(var2);
          LoginCredentials.field_e = SynthesizedSoundEffect.loadByName(GameAudioResources.field_a, "", "FLEA_death").toPcmSample().resample(var2);
          GameAudioResources.field_a = null;
          MidiNoteMask.field_i = RawPcmStream.createForPlaybackRate(ResourceArchive.field_n, 100, 0);
          MidiNoteMask.field_i.setLoopCount(-1);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fleas.L(" + param0 + ')');
        }
    }

    final void initializeClient(byte param0) {
        this.initializeFramework(9, 11, 22, false, 0, 8, 8, 10);
        MidiPcmStream var2 = new MidiPcmStream();
        var2.setChannelProgram(9, 128, 238);
        ByteStorage.initializeClientAudioOutputs(220, var2, 22050, 11, 22050, ReflectionCheckRequest.field_q, (java.awt.Component) ((Object) AppletCanvasState.field_e), true);
        ClientNoticeContent.field_c = 0;
        AlternateUsernameLoginCredentials.field_n = 1;
        IndexedSpriteState.field_j = 0;
        this.configureOptionalPacketHandlers(false, true, true, true, param0 ^ 100);
        field_F = new Random();
        if (param0 != -14) {
          return;
        }
        try {
          MidiPcmStream.initializeGameTutorialText(true);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fleas.H(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(12, 8, "fleacircus");
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fleas.init()");
        }
    }

    private final void placeSelectedTerrainPiece(int param0, int param1, int param2) {
        int stackIn_28_0 = 0;
        int stackIn_28_1 = 0;
        int stackIn_44_0 = 0;
        PcmSample stackIn_48_1 = null;
        int stackIn_50_0 = 0;
        int stackIn_50_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_50_0Lifetime1;
        int stackIn_50_1Lifetime1;
        var8 = field_A ? 1 : 0;
        try {
          if (param0 >= -90) {
            return;
          }
          if (param1 < 338 &&
            param1 >= 2 &&
            2 <= param2 &&
            param2 < 642) {
            var4_int = param2 / 16;
            var5 = param1 / 16;
            var7 = 4 * var5;
            var6 = var4_int * 4;
            if (var4_int >= 0 &&
              0 <= var5 &&
              40 > var4_int &&
              var5 < 21) {
              param2 = var6;
              while (true) {
                stackIn_28_0 = param2;
                stackIn_28_1 = var6 + 4;
                if (stackIn_28_0 < stackIn_28_1) {
                  stackIn_44_0 = var7;
                  if (var8 == 0) {
                    param1 = stackIn_44_0;
                    while ((4 + var7) > param1) {
                      stackIn_28_0 = 0;
                      stackIn_28_1 = IntrusiveNode.field_e[param2][param1];
                      if (stackIn_28_0 != stackIn_28_1) {
                        if (LevelSelectionList.field_R) {
                          QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(107, ArchiveProvider.field_d, 100, 96);
                          LevelSelectionList.field_R = false;
                        }
                        return;
                      }
                      param1++;
                    }
                    param2++;
                    continue;
                  }
                } else {
                  stackIn_44_0 = -109;
                }
                if (PasswordTextPainter.field_u != 1) {
                  stackIn_48_1 = VolumeSlider.field_C;
                } else {
                  stackIn_48_1 = BoundedRandomAccessFile.field_g;
                }
                QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(stackIn_44_0, stackIn_48_1, 100, 63);
                LevelSelectionList.field_R = false;
                IntHashTable.field_c[var4_int][var5] = (char)(1 + PasswordTextPainter.field_u);
                this.refreshFanAirflowBounds((byte) -91, var5, var4_int);
                param2 = var6;
                while (true) {
                  stackIn_50_0 = param2;
                  stackIn_50_1 = 4 + var6;
                  if (stackIn_50_0 >= stackIn_50_1) {
                    return;
                  }
                  if (var8 != 0) {
                    return;
                  }
                  param1 = var7;
                  while ((var7 + 4) > param1) {
                    stackIn_50_0Lifetime1 = -2;
                    stackIn_50_1Lifetime1 = ~PasswordTextPainter.field_u;
                    if (stackIn_50_0Lifetime1 == stackIn_50_1Lifetime1) {
                      IntrusiveNode.field_e[param2][param1] = 1;
                    }
                    if (PasswordTextPainter.field_u == 2 &&
                      param2 - var6 == -param1 + (var7 + 3)) {
                      IntrusiveNode.field_e[param2][param1] = 1;
                    }
                    if (PasswordTextPainter.field_u == 3 &&
                      ~(-var7 + param1) == ~(-var6 + param2)) {
                      IntrusiveNode.field_e[param2][param1] = 1;
                    }
                    param1++;
                  }
                  param2++;
                }
              }
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var4), "fleas.K(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public fleas() {
    }

    final static MeshMaterial[] readPackedMeshMaterials(BitPacketBuffer param0, int param1) {
        Object stackIn_8_0 = null;
        MeshMaterial[] stackIn_16_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        MeshMaterial[] var4 = null;
        int var5 = 0;
        MeshMaterial var6_ref_re = null;
        int var6 = 0;
        int var7 = 0;
        var7 = field_A ? 1 : 0;
        try {
          if (param1 != -6383) {
            fleas.readPackedMeshMaterials((BitPacketBuffer) null, -51);
          }
          var2_int = param0.readBits(8, (byte) -87);
          if (var2_int > 0) {
            stackIn_8_0 = null;
            return (MeshMaterial[]) (stackIn_8_0);
          }
          var3 = param0.readBits(12, (byte) -87);
          var4 = new MeshMaterial[var3];
          var5 = 0;
          while (var5 < var3) {
            boolean decompiledSharedTail0 = !(ClientNoticeContent.readBitFlag((byte) 98, param0));
            if (!decompiledSharedTail0) {
              var6_ref_re = new MeshMaterial();
              param0.readBits(24, (byte) -87);
              param0.readBits(24, (byte) -87);
              var6_ref_re.field_a = param0.readBits(24, (byte) -87);
              param0.readBits(9, (byte) -87);
              param0.readBits(12, (byte) -87);
              param0.readBits(12, (byte) -87);
              param0.readBits(12, (byte) -87);
              var4[var5] = var6_ref_re;
              decompiledSharedTail0 = (var7 != 0);
            }
            if (decompiledSharedTail0) {
              var6 = param0.readBits(DiskArchiveRequest.measureSignedBitLength(3, -1 + var5), (byte) -87);
              var4[var5] = var4[var6];
            }
            var5++;
            if (var7 == 0) {
              continue;
            }
            break;
          }
          stackIn_16_0 = var4;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("fleas.J(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void updateGameplay(int param0) {
        StringBuilder discarded$0 = null;
        FadingTooltip dupTemp$1 = null;
        FadingTooltip dupTemp$2 = null;
        int[] dupTemp$3 = null;
        int dupTemp$4 = 0;
        int stackIn_42_0 = 0;
        int stackIn_42_1 = 0;
        int stackIn_61_0 = 0;
        int stackIn_100_0 = 0;
        int stackIn_104_0 = 0;
        BeveledMenuButton stackIn_113_0 = null;
        boolean stackIn_114_1 = false;
        int stackIn_211_0 = 0;
        int stackIn_211_1 = 0;
        int stackIn_292_0 = 0;
        int stackIn_292_1 = 0;
        int stackIn_314_0 = 0;
        int stackIn_314_1 = 0;
        int stackIn_376_0 = 0;
        int stackIn_376_1 = 0;
        int stackIn_465_0 = 0;
        int stackIn_492_0 = 0;
        int stackIn_496_0 = 0;
        int stackIn_496_1 = 0;
        int stackIn_521_0 = 0;
        int stackIn_521_1 = 0;
        int stackIn_537_0 = 0;
        int stackIn_539_0 = 0;
        int stackIn_539_1 = 0;
        char stackIn_544_0 = 0;
        int stackIn_552_0 = 0;
        RuntimeException decompiledCaughtException = null;
        char stackOut_543_0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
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
        int var14 = 0;
        int var15 = 0;
        LevelDefinition var16 = null;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        FadingTooltip var23 = null;
        int var24 = 0;
        int stackIn_292_0Lifetime1;
        int stackIn_292_1Lifetime1;
        int stackIn_376_0Lifetime1;
        int stackIn_376_1Lifetime1;
        int stackIn_492_0Lifetime1;
        int stackIn_496_0Lifetime1;
        int stackIn_496_1Lifetime1;
        int stackIn_521_0Lifetime1;
        int stackIn_521_1Lifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var19Lifetime1;
        int var20Lifetime1;
        int var21Lifetime1;
        int var4Lifetime2Lifetime1;
        int var5Lifetime1Lifetime1;
        int var6Lifetime1Lifetime1;
        int var7Lifetime2Lifetime1;
        int var8Lifetime2Lifetime1;
        var24 = field_A ? 1 : 0;
        try {
          if (GzipDecompressor.field_d >= 0) {
            GzipDecompressor.field_d = GzipDecompressor.field_d + 1;
          }
          this.field_M = 1.0 + LocalPlayerNameState.lookupSineRadians((double)PacketBuffer.field_j / 10.0, 109);
          if (!StripedProgressWidget.field_D.field_k) {
            if (!(GzipDecompressor.field_d < 0)) {
              TriangleMesh.field_y.field_a = (int)(415.0 - 2.0 * this.field_M);
              TriangleMesh.field_y.field_n = (int)(4.0 * this.field_M + 220.0);
              TriangleMesh.field_y.field_l = (int)(395.0 - this.field_M * 2.0);
              TriangleMesh.field_y.field_d = (int)(4.0 * this.field_M + 30.0);
              if (var24 != 0) {
                StripedProgressWidget.field_D.field_d = (int)(30.0 + this.field_M * 4.0);
                StripedProgressWidget.field_D.field_a = (int)(-(2.0 * this.field_M) + 415.0);
                StripedProgressWidget.field_D.field_l = (int)(-(this.field_M * 2.0) + 395.0);
                StripedProgressWidget.field_D.field_n = (int)(4.0 * this.field_M + 220.0);
              }
            }
          } else {
            StripedProgressWidget.field_D.field_d = (int)(30.0 + this.field_M * 4.0);
            StripedProgressWidget.field_D.field_a = (int)(-(2.0 * this.field_M) + 415.0);
            StripedProgressWidget.field_D.field_l = (int)(-(this.field_M * 2.0) + 395.0);
            StripedProgressWidget.field_D.field_n = (int)(4.0 * this.field_M + 220.0);
          }
          var2_int = CurrentLevelState.field_a;
          if (LevelBackgroundSprites.field_c[field_E].length <= CurrentLevelState.field_a) {
            var2_int = -1 + LevelBackgroundSprites.field_c[field_E].length;
          }
          boolean decompiledNaturalLoopExit2 = false;
          while (!(decompiledNaturalLoopExit2 = (!SecondaryNodeDeque.pollKeyboardEvent(-118)))) {
            var3 = GrowableIntArray.field_b;
            stackIn_42_0 = -33;
            stackIn_42_1 = ~var3;
            if (var24 == 0) {
              if ((stackIn_42_0 == stackIn_42_1 ||
                ClientErrorFormatting.isAsciiLetterOrDigit(1, (char) var3)) &&
                AwtRasterBuffer.field_a.length() < 16) {
                discarded$0 = AwtRasterBuffer.field_a.append((char) var3);
              }
              if (FireworkParticle.field_a == 85 &&
                AwtRasterBuffer.field_a.length() > 0) {
                ArchiveSourceManager.resizeBuilderWithPadding(-1 + AwtRasterBuffer.field_a.length(), AwtRasterBuffer.field_a, ' ', -120);
              }
              if (FireworkParticle.field_a == 84) {
              }
              if (FireworkParticle.field_a == 13) {
                PendingBinarySubmission.switchMenuScreen(1, false, -109);
                return;
              }
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit2) {
            stackIn_42_0 = ~LoginCredentials.field_f;
            stackIn_42_1 = -1;
          }
          if (stackIn_42_0 == stackIn_42_1) {
            LevelSelectionList.field_R = true;
          }
          DialControlPainter.field_h = DialControlPainter.field_h - (DialControlPainter.field_h + 1 >> 3);
          if (10 == ProxySocketConnector.field_l) {
          }
          if (DualLinkNode.field_o == 1) {
            return;
          }
          DiskArchiveRequest.field_z = 0;
          MouseWheelInput.field_e = 0;
          var3Lifetime1 = 0;
          boolean decompiledNaturalLoopExit1 = false;
          while (!(decompiledNaturalLoopExit1 = (!(var3Lifetime1 < AccountDialogState.field_b)))) {
            stackIn_61_0 = AwardServiceSupport.field_d[var3Lifetime1];
            if (var24 == 0) {
              if (stackIn_61_0 == 0) {
                DiskArchiveRequest.field_z = DiskArchiveRequest.field_z + 1;
              } else {
                MouseWheelInput.field_e = MouseWheelInput.field_e + 1;
              }
              var3Lifetime1++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit1) {
            MouseWheelInput.field_e = MouseWheelInput.field_e - MenuSelectionInput.field_f;
            stackIn_61_0 = ~DiskArchiveRequest.field_z;
          }
          if (stackIn_61_0 != -1) {
            ProxyAuthenticationRequiredException.field_b = ProxyAuthenticationRequiredException.field_b - 1;
          }
          SingleChildWidgetContainer.field_C.updateButtonInput(true);
          LoginPacketSupport.field_a.updateButtonInput(true);
          MusicPatchEnvelope.field_b.updateButtonInput(true);
          var15 = PasswordTextPainter.field_u;
          if (SingleChildWidgetContainer.field_C.field_g ||
            MidiPcmStream.field_H[16]) {
            PasswordTextPainter.field_u = 1;
          }
          if (LoginPacketSupport.field_a.field_g ||
            MidiPcmStream.field_H[17]) {
            PasswordTextPainter.field_u = 2;
          }
          if (MusicPatchEnvelope.field_b.field_g ||
            MidiPcmStream.field_H[18]) {
            PasswordTextPainter.field_u = 3;
          }
          if (PasswordTextPainter.field_u != var15) {
            LevelSelectionList.playSoundEffect(FrameTimer.field_b[0], (byte) -84);
          }
          boolean decompiledFrameRemainder0 = true;
          var16 = AwardListRequest.field_m[field_E][var2_int];
          if (ProxySocketConnector.field_l != 10 &&
            MenuSelectionInput.field_f < var16.field_e && (!(DirectByteStorage.field_k >= 2) ||
            FireworkParticle.field_a != 2)) {
            stackIn_100_0 = 0;
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_100_0 = 1;
          }
          var17 = stackIn_100_0;
          stackIn_104_0 = (var16.field_e <= (var16.field_f - MouseWheelInput.field_e)) ? 0 : 1;
          var18 = stackIn_104_0;
          if (var18 != 0 &&
            0 > GzipDecompressor.field_d) {
            GzipDecompressor.field_d = 0;
          }
          StripedProgressWidget.field_D.field_k = var17 != 0;
          stackIn_113_0 = TriangleMesh.field_y;
          stackIn_114_1 = !(StripedProgressWidget.field_D.field_k);
          stackIn_113_0.field_k = stackIn_114_1;
          if (var17 != 0) {
            if (5 == CurrentLevelState.field_a) {
              RankingRequest.unlockAward(-25389, 0, 255, CurrentLevelState.field_a);
              if (TrigonometricLookupTables.field_g) {
                RankingRequest.unlockAward(-25389, 12, 243, CurrentLevelState.field_a);
              }
            }
            if (CurrentLevelState.field_a == 10) {
              RankingRequest.unlockAward(-25389, 1, 254, CurrentLevelState.field_a);
              if (TrigonometricLookupTables.field_g) {
                RankingRequest.unlockAward(-25389, 13, 242, CurrentLevelState.field_a);
              }
            }
            if (CurrentLevelState.field_a == 20) {
              RankingRequest.unlockAward(-25389, 2, 253, CurrentLevelState.field_a);
              if (TrigonometricLookupTables.field_g) {
                RankingRequest.unlockAward(-25389, 14, 241, CurrentLevelState.field_a);
              }
            }
            if (~MenuSelectionInput.field_f == ~LabeledWidgetContainer.field_O) {
              if (0 == CurrentLevelState.field_a &&
                field_E == 1) {
                RankingRequest.unlockAward(-25389, 5, 250, CurrentLevelState.field_a);
              }
              if (CurrentLevelState.field_a == 1 &&
                field_E == 1) {
                RankingRequest.unlockAward(-25389, 6, 249, CurrentLevelState.field_a);
              }
              if (CurrentLevelState.field_a == 2 &&
                field_E == 1) {
                RankingRequest.unlockAward(-25389, 7, 248, CurrentLevelState.field_a);
              }
              if (3 == CurrentLevelState.field_a &&
                field_E == 1) {
                RankingRequest.unlockAward(-25389, 8, 247, CurrentLevelState.field_a);
              }
              if (CurrentLevelState.field_a == 4 &&
                field_E == 1) {
                RankingRequest.unlockAward(-25389, 9, 246, CurrentLevelState.field_a);
              }
              PendingBinarySubmission.switchMenuScreen(10, true, -125);
            }
          }
          boolean decompiledFrameCompleted0 = true;
          AppletCanvasState.field_f.field_t = IntHashTable.field_f;
          AppletCanvasState.field_f.updateToggleInput(47);
          IntHashTable.field_f = AppletCanvasState.field_f.field_t;
          if (IntHashTable.field_f) {
            var19 = WeightedLruCache.field_f / 16;
            var20 = LoginCredentials.field_b / 16;
            var21 = -1;
            if (var20 < 21 &&
              var19 < 40 &&
              var20 >= 0 &&
              0 <= var19) {
              var21 = IntHashTable.field_c[var19][var20];
            }
            var22 = EmailValidationError.field_c.length - 1;
            while (var22 >= 0) {
              stackIn_211_0 = ~var22;
              stackIn_211_1 = ~var21;
              if (var24 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_211_0 != stackIn_211_1) {
                var23 = EmailValidationError.field_c[var22];
                EmailValidationError.field_c[var22].field_z = 0;
                var23.field_G = 0;
              } else {
                EmailValidationError.field_c[var22].field_l = var19 * 16;
                EmailValidationError.field_c[var22].field_a = var20 * 16;
                dupTemp$1 = EmailValidationError.field_c[var22];
                dupTemp$1.field_l = dupTemp$1.field_l - EmailValidationError.field_c[var22].field_n / 2;
                EmailValidationError.field_c[var22].field_a = LoginCredentials.field_b / 16 * 16;
                dupTemp$2 = EmailValidationError.field_c[var22];
                dupTemp$2.field_a = dupTemp$2.field_a + 32;
                EmailValidationError.field_c[var22].field_C = var19 * 16;
                EmailValidationError.field_c[var22].field_H = var20 * 16;
                var23 = EmailValidationError.field_c[var22];
                EmailValidationError.field_c[var22].field_z = 16;
                var23.field_G = 16;
                if (EmailValidationError.field_c[var22].field_l < 0) {
                  EmailValidationError.field_c[var22].field_l = 0;
                }
                if (EmailValidationError.field_c[var22].field_a < 0) {
                  EmailValidationError.field_c[var22].field_a = 0;
                }
                if (EmailValidationError.field_c[var22].field_l + EmailValidationError.field_c[var22].field_n > 640) {
                  EmailValidationError.field_c[var22].field_l = 640 - EmailValidationError.field_c[var22].field_n;
                }
              }
              EmailValidationError.field_c[var22].updateTooltipFade(98);
              var22--;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_211_0 = LoginCredentials.field_f;
            stackIn_211_1 = 1;
          }
          if (stackIn_211_0 != stackIn_211_1) {
            PendingBinarySubmission.field_n = false;
          }
          if ((stackIn_211_0 == stackIn_211_1 ||
            var24 != 0) &&
            !PendingBinarySubmission.field_n) {
            this.placeSelectedTerrainPiece(-94, LoginCredentials.field_b, WeightedLruCache.field_f);
          }
          StripedProgressWidget.field_D.updateButtonInput(true);
          TriangleMesh.field_y.updateButtonInput(true);
          if (StripedProgressWidget.field_D.field_g) {
            PendingBinarySubmission.switchMenuScreen(10, true, 91);
            LevelSelectionList.playSoundEffect(FrameTimer.field_b[0], (byte) -84);
          }
          if (TriangleMesh.field_y.field_g && (!(0 < FleaPositionState.field_c) ||
            0 != AccountDialogState.field_b)) {
            GameLoginRequestState.resumeLevelAfterPrompt(-25319);
            LevelSelectionList.playSoundEffect(FrameTimer.field_b[0], (byte) -84);
          }
          if (var17 != 0) {
            if (120 > Cp1252BufferSupport.field_f) {
              Cp1252BufferSupport.field_f = Cp1252BufferSupport.field_f + 1;
            }
            if (ProxySocketConnector.field_l == 10 &&
              Cp1252BufferSupport.field_f < 360 &&
              ProxyAuthenticationRequiredException.field_b == 0 &&
              DiskArchiveRequest.field_y == 0) {
              Cp1252BufferSupport.field_f = Cp1252BufferSupport.field_f + 1;
            }
          }
          if ((PacketBuffer.field_j & 1) != 0) {
            return;
          }
          RecentAwardUnlock.field_i = (RecentAwardUnlock.field_i + 1) % 8;
          var3Lifetime2 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(var3Lifetime2 < LevelPreviewSupport.field_a)))) {
            var4 = IntHashTable.field_c[GrowableIntArray.field_h[var3Lifetime2]][ArchiveSourceManager.field_e[var3Lifetime2]];
            stackIn_314_0 = var4;
            stackIn_314_1 = PcmResampler.field_c[var3Lifetime2];
            if (var24 == 0) {
              boolean decompiledFrameRemainder4 = true;
              if (stackIn_314_0 == stackIn_314_1 ||
                ~ReflectionCheckRequest.field_u[var3Lifetime2] == ~var4) {
                if (0 != FadingTooltip.field_s[var3Lifetime2]) {
                  if ((PcmResampler.field_c[var3Lifetime2] == 8)) {
                    var7 = GrowableIntArray.field_h[var3Lifetime2] * 16;
                    var13 = 0;
                    var8 = ArchiveSourceManager.field_e[var3Lifetime2] * 16;
                    var4 = 0;
                    while (var4 < AccountDialogState.field_b) {
                      stackIn_292_0 = 0;
                      stackIn_292_1 = AwardServiceSupport.field_d[var4];
                      if (stackIn_292_0 == stackIn_292_1 &&
                        var7 <= FleaPositionState.field_a[var4] &&
                        var8 <= ReconnectOverlaySupport.field_b[var4] &&
                        FleaPositionState.field_a[var4] < (16 + var7) &&
                        ReconnectOverlaySupport.field_b[var4] < (var8 + 16)) {
                        var13 = 1;
                      }
                      var4++;
                    }
                    stackIn_292_0Lifetime1 = 1;
                    stackIn_292_1Lifetime1 = var13;
                    if (stackIn_292_0Lifetime1 != stackIn_292_1Lifetime1) {
                      IntHashTable.field_c[GrowableIntArray.field_h[var3Lifetime2]][ArchiveSourceManager.field_e[var3Lifetime2]] = '\b';
                    } else {
                      if (IntHashTable.field_c[GrowableIntArray.field_h[var3Lifetime2]][ArchiveSourceManager.field_e[var3Lifetime2]] == 8) {
                        QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(-91, SecondaryNodeQueue.field_d, 100, 63);
                      }
                      IntHashTable.field_c[GrowableIntArray.field_h[var3Lifetime2]][ArchiveSourceManager.field_e[var3Lifetime2]] = '\t';
                    }
                  }
                  decompiledFrameRemainder4 = false;
                }
                else {
                  if (RecentAwardUnlock.field_i == 0) {
                    IntHashTable.field_c[GrowableIntArray.field_h[var3Lifetime2]][ArchiveSourceManager.field_e[var3Lifetime2]] = (char)PcmResampler.field_c[var3Lifetime2];
                  }
                  if (RecentAwardUnlock.field_i == 4) {
                    IntHashTable.field_c[GrowableIntArray.field_h[var3Lifetime2]][ArchiveSourceManager.field_e[var3Lifetime2]] = (char)ReflectionCheckRequest.field_u[var3Lifetime2];
                  }
                }
              }
              var3Lifetime2++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_314_0 = LabeledWidgetContainer.field_O;
            stackIn_314_1 = AccountDialogState.field_b;
          }
          if (stackIn_314_0 > stackIn_314_1) {
            FleaPositionState.field_c = FleaPositionState.field_c - 1;
            if (!(1 <= FleaPositionState.field_c)) {
              AccountDialogState.field_b = AccountDialogState.field_b + 1;
              FleaPositionState.field_c = 6;
              QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(105, FullscreenStatusDialog.field_ab, 100, 63);
              if (var24 != 0) {
                FleaPositionState.field_c = -1;
              }
            }
          } else {
            FleaPositionState.field_c = -1;
          }
          var19Lifetime1 = 0;
          var3Lifetime3 = 0;
          while (true) {
            if (!(AccountDialogState.field_b > var3Lifetime3)) {
              MidiNoteMask.field_i.setScaledVolume((int)(32.0 * Math.log((double)(1 + var19Lifetime1))));
              stackIn_465_0 = 0;
              break;
            }
            stackIn_465_0 = AwardServiceSupport.field_d[var3Lifetime3];
            if (var24 == 0) {
              if (stackIn_465_0 == 0 &&
                WidgetTheme.field_o[var3Lifetime3] != 1 &&
                IntHashTable.field_c[FleaPositionState.field_a[var3Lifetime3] / 16][ReconnectOverlaySupport.field_b[var3Lifetime3] / 16] == 2) {
                AwardServiceSupport.field_d[var3Lifetime3] = 1;
                QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(-77, LevelProgressRequest.field_n, 100, 63);
              }
              if (AwardServiceSupport.field_d[var3Lifetime3] == 0) {
                var7Lifetime1 = FleaPositionState.field_a[var3Lifetime3];
                var8Lifetime1 = ReconnectOverlaySupport.field_b[var3Lifetime3];
                var9 = FleaHorizontalMotionState.field_a[var3Lifetime3];
                var10 = var7Lifetime1 / 4;
                if (var9 < 0) {
                  ViewportSizingController.field_t[var3Lifetime3] = RecentAwardUnlock.field_i % 2;
                } else {
                  ViewportSizingController.field_t[var3Lifetime3] = 2 + RecentAwardUnlock.field_i % 2;
                }
                var12 = var9 / 4;
                var11 = var8Lifetime1 / 4;
                var14 = 0;
                var4Lifetime1 = 0;
                while (true) {
                  if (ArchiveContainerDecoder.field_f > var4Lifetime1) {
                    stackIn_376_0 = var7Lifetime1;
                    stackIn_376_1 = PendingBinarySubmission.field_m[var4Lifetime1];
                    if (stackIn_376_0 >= stackIn_376_1 &&
                      var7Lifetime1 < ArchiveConnectionState.field_v[var4Lifetime1] &&
                      var8Lifetime1 >= RasterStateSnapshot.field_n[var4Lifetime1] &&
                      AccountRegistrationPanel.field_G[var4Lifetime1] > var8Lifetime1 &&
                      LinkTextPainter.field_i[var4Lifetime1] == 0) {
                      if ((var7Lifetime1 / 16) > SpriteToggleButton.field_u[var4Lifetime1]) {
                        FleaHorizontalMotionState.field_a[var3Lifetime3] = 4;
                        var9 = 4;
                        var12 = 1;
                      } else {
                        FleaHorizontalMotionState.field_a[var3Lifetime3] = -4;
                        var12 = -1;
                        var9 = -4;
                      }
                      var19Lifetime1++;
                      var14 = 1;
                      if (~var19Lifetime1 == ~DiskArchiveRequest.field_z &&
                        ~AwardListRequest.field_m[field_E][var2_int].field_f == ~DiskArchiveRequest.field_z) {
                        RankingRequest.unlockAward(-25389, 11, 244, var2_int);
                      }
                    }
                    var4Lifetime1++;
                    continue;
                  }
                  break;
                }
                stackIn_376_0Lifetime1 = ~WidgetTheme.field_o[var3Lifetime3];
                stackIn_376_1Lifetime1 = -1;
                if (stackIn_376_0Lifetime1 == stackIn_376_1Lifetime1) {
                  IntrusiveNode.field_e[var10][var11] = 0;
                  if (IntrusiveNode.field_e[var10][var11 + RadialSelectorWidget.field_L] == 2 &&
                    var14 == 0) {
                    this.handleFleaTileContact((RadialSelectorWidget.field_L + var11) / 4, true, var3Lifetime3, var10 / 4, 2);
                  }
                  if (IntrusiveNode.field_e[var10][var11 - RadialSelectorWidget.field_L] == 2 &&
                    var14 == 0) {
                    this.handleFleaTileContact((var11 - RadialSelectorWidget.field_L) / 4, true, var3Lifetime3, var10 / 4, 3);
                  }
                  if ((!(0 >= IntrusiveNode.field_e[var10][var11 + RadialSelectorWidget.field_L]) ||
                    var14 != 0) &&
                    IntrusiveNode.field_e[var10 + var12][var11] == 2) {
                    this.handleFleaTileContact(var11 / 4, true, var3Lifetime3, (var10 + var12) / 4, var12);
                  }
                  boolean decompiledFrameRemainder3 = true;
                  var7Lifetime1 = FleaPositionState.field_a[var3Lifetime3];
                  var8Lifetime1 = ReconnectOverlaySupport.field_b[var3Lifetime3];
                  var9 = FleaHorizontalMotionState.field_a[var3Lifetime3];
                  var10 = var7Lifetime1 / 4;
                  var12 = var9 / 4;
                  var11 = var8Lifetime1 / 4;
                  if (WidgetTheme.field_o[var3Lifetime3] != 2) {
                    if (!(IntrusiveNode.field_e[var10][RadialSelectorWidget.field_L + var11] <= 0) ||
                      var14 != 0) {
                      if (IntrusiveNode.field_e[var12 + var10][var11] > 0 &&
                        IntrusiveNode.field_e[var10][-RadialSelectorWidget.field_L + var11] <= 0 &&
                        IntrusiveNode.field_e[var12 + var10][var11 - RadialSelectorWidget.field_L] <= 0) {
                        var8Lifetime1 = var8Lifetime1 - GouraudSpanRenderer.field_d;
                        var7Lifetime1 = var7Lifetime1 + var9;
                      } else {
                        if (0 >= IntrusiveNode.field_e[var12 + var10][var11]) {
                          var7Lifetime1 = var7Lifetime1 + var9;
                        } else {
                          var9 = -var9;
                        }
                      }
                      decompiledFrameRemainder3 = false;
                    }
                    else {
                      var8Lifetime1 = var8Lifetime1 + GouraudSpanRenderer.field_d;
                    }
                  }
                  var10 = var7Lifetime1 / 4;
                  var11 = var8Lifetime1 / 4;
                  if (1 != WidgetTheme.field_o[var3Lifetime3] &&
                    AwardServiceSupport.field_d[var3Lifetime3] == 0) {
                    IntrusiveNode.field_e[var10][var11] = 1;
                  }
                } else {
                  boolean decompiledFrameRemainder2 = true;
                  if (WidgetTheme.field_o[var3Lifetime3] == 1) {
                    var5 = var7Lifetime1 / 16;
                    var8Lifetime1 = var8Lifetime1 - GouraudSpanRenderer.field_d;
                    var6 = var8Lifetime1 / 16;
                    if (0 <= var6 &&
                      21 > var6) {
                      if (((IntHashTable.field_c[var5][var6] == 11)) &&
                        ((var8Lifetime1 % 16 == 4))) {
                        WidgetTheme.field_o[var3Lifetime3] = 0;
                        var9 = -4;
                        FleaHorizontalMotionState.field_a[var3Lifetime3] = -4;
                        QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(89, RankingRequest.field_n, 100, 63);
                      }
                      decompiledFrameRemainder2 = false;
                    }
                    else {
                      AwardServiceSupport.field_d[var3Lifetime3] = 1;
                      QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(86, LevelProgressRequest.field_n, 100, 63);
                    }
                  }
                  if (2 == WidgetTheme.field_o[var3Lifetime3]) {
                    IntrusiveNode.field_e[var10][var11] = 0;
                    if (IntrusiveNode.field_e[var10][-RadialSelectorWidget.field_L + var11] == 2) {
                      this.handleFleaTileContact((var11 - 1) / 4, true, var3Lifetime3, var10 / 4, 3);
                    }
                    var9 = FleaHorizontalMotionState.field_a[var3Lifetime3];
                    var7Lifetime1 = FleaPositionState.field_a[var3Lifetime3];
                    var8Lifetime1 = ReconnectOverlaySupport.field_b[var3Lifetime3];
                    var11 = var8Lifetime1 / 4;
                    var10 = var7Lifetime1 / 4;
                    var12 = var9 / 4;
                    var8Lifetime1 = var8Lifetime1 - GouraudSpanRenderer.field_d;
                    var11 = var11 - RadialSelectorWidget.field_L;
                    if (!(IntrusiveNode.field_e[var10][var11] <= 0) ||
                      var14 != 0) {
                      var8Lifetime1 = var8Lifetime1 + GouraudSpanRenderer.field_d;
                      var11 = var11 + RadialSelectorWidget.field_L;
                      WidgetTheme.field_o[var3Lifetime3] = 0;
                    }
                    IntrusiveNode.field_e[var10][var11] = 1;
                  }
                }
                FleaPositionState.field_a[var3Lifetime3] = var7Lifetime1;
                ReconnectOverlaySupport.field_b[var3Lifetime3] = var8Lifetime1;
                FleaHorizontalMotionState.field_a[var3Lifetime3] = var9;
              }
              var3Lifetime3++;
              continue;
            }
            break;
          }
          var3Lifetime4 = stackIn_465_0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder1 = true;
            if (var3Lifetime4 < PasswordValidator.field_q) {
              var5Lifetime1 = ArchiveIndex.field_e[var3Lifetime4];
              var6Lifetime1 = DisplayMode.field_d[var3Lifetime4];
              var4Lifetime2 = LoginMethodCookie.field_d[var3Lifetime4];
              stackIn_496_0 = -1;
              stackIn_496_1 = ~AwardServiceSupport.field_d[var4Lifetime2];
              if (var24 != 0) {
                decompiledFrameRemainder1 = !(stackIn_496_0 <= stackIn_496_1);
                if (decompiledFrameRemainder1) {
                  var6Lifetime1 = ReconnectDialogSupport.field_b[var3Lifetime4];
                  var5Lifetime1 = ModalDialogHost.field_F[var3Lifetime4];
                  var7Lifetime2 = 16 * var5Lifetime1;
                  var8Lifetime2 = (-2 + var6Lifetime1) * 16 + WidgetStyleProperties.field_C[var3Lifetime4];
                  stackIn_537_0 = 0;
                  break scanLoop1;
                }
              } else {
                if (stackIn_496_0 != stackIn_496_1 ||
                  WidgetTheme.field_o[var4Lifetime2] != 0 ||
                  FleaPositionState.field_a[var4Lifetime2] / 16 != var5Lifetime1 ||
                  var6Lifetime1 * 4 - 1 != ReconnectOverlaySupport.field_b[var4Lifetime2] / 4) {
                  QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(101, DisplayMode.field_g, 100, 63);
                  IntHashTable.field_c[var5Lifetime1][var6Lifetime1] = '\0';
                  this.refreshFanAirflowBounds((byte) -79, var6Lifetime1, var5Lifetime1);
                  var20Lifetime1 = 0;
                  while (var20Lifetime1 < 4) {
                    stackIn_492_0 = 0;
                    var21Lifetime1 = stackIn_492_0;
                    while (var21Lifetime1 < 4) {
                      IntrusiveNode.field_e[var5Lifetime1 * 4 + var20Lifetime1][var21Lifetime1 + 4 * var6Lifetime1] = 0;
                      var21Lifetime1++;
                    }
                    var20Lifetime1++;
                  }
                  stackIn_492_0Lifetime1 = PasswordValidator.field_q - 1;
                  PasswordValidator.field_q = stackIn_492_0Lifetime1;
                  ArchiveIndex.field_e[var3Lifetime4] = ArchiveIndex.field_e[PasswordValidator.field_q];
                  DisplayMode.field_d[var3Lifetime4] = DisplayMode.field_d[PasswordValidator.field_q];
                  LoginMethodCookie.field_d[var3Lifetime4] = LoginMethodCookie.field_d[PasswordValidator.field_q];
                  var3Lifetime4--;
                }
                var3Lifetime4++;
                continue;
              }
            }
            if (decompiledFrameRemainder1) {
              var3Lifetime4 = 0;
              while (true) {
                stackIn_496_0Lifetime1 = MenuSelectionInput.field_g;
                stackIn_496_1Lifetime1 = var3Lifetime4;
                if (stackIn_496_0Lifetime1 <= stackIn_496_1Lifetime1) {
                  break;
                }
                var6Lifetime1Lifetime1 = ReconnectDialogSupport.field_b[var3Lifetime4];
                var5Lifetime1Lifetime1 = ModalDialogHost.field_F[var3Lifetime4];
                var7Lifetime2Lifetime1 = 16 * var5Lifetime1Lifetime1;
                var8Lifetime2Lifetime1 = (-2 + var6Lifetime1Lifetime1) * 16 + WidgetStyleProperties.field_C[var3Lifetime4];
                stackIn_537_0 = 0;
                if (var24 != 0) {
                  break scanLoop1;
                }
                var4Lifetime2Lifetime1 = stackIn_537_0;
                while (var4Lifetime2Lifetime1 < AccountDialogState.field_b) {
                  stackIn_521_0 = FleaPositionState.field_a[var4Lifetime2Lifetime1];
                  stackIn_521_1 = -4 + var7Lifetime2Lifetime1;
                  if (stackIn_521_0 >= stackIn_521_1 &&
                    (20 + var7Lifetime2Lifetime1) > FleaPositionState.field_a[var4Lifetime2Lifetime1] &&
                    var8Lifetime2Lifetime1 <= ReconnectOverlaySupport.field_b[var4Lifetime2Lifetime1] &&
                    (var8Lifetime2Lifetime1 + 20) > ReconnectOverlaySupport.field_b[var4Lifetime2Lifetime1]) {
                    if (0 == AwardServiceSupport.field_d[var4Lifetime2Lifetime1]) {
                      AwardServiceSupport.field_d[var4Lifetime2Lifetime1] = 1;
                      QuickChatParameterType.startPcmSamplePlaybackWithIntGuard(93, LevelProgressRequest.field_n, 100, 63);
                    }
                    IntrusiveNode.field_e[FleaPositionState.field_a[var4Lifetime2Lifetime1] / 4][ReconnectOverlaySupport.field_b[var4Lifetime2Lifetime1] / 4] = 0;
                  }
                  var4Lifetime2Lifetime1++;
                }
                WidgetStyleProperties.field_C[var3Lifetime4] = WidgetStyleProperties.field_C[var3Lifetime4] + ArchiveSourceManager.field_b[var3Lifetime4];
                stackIn_521_0Lifetime1 = WidgetStyleProperties.field_C[var3Lifetime4];
                stackIn_521_1Lifetime1 = 16;
                if (stackIn_521_0Lifetime1 >= stackIn_521_1Lifetime1) {
                  WidgetStyleProperties.field_C[var3Lifetime4] = 16;
                  ArchiveSourceManager.field_b[var3Lifetime4] = -4;
                }
                if (0 == WidgetStyleProperties.field_C[var3Lifetime4]) {
                  IntHashTable.field_c[var5Lifetime1Lifetime1][-2 + var6Lifetime1Lifetime1] = '\017';
                  this.refreshFanAirflowBounds((byte) -86, var6Lifetime1Lifetime1 - 2, var5Lifetime1Lifetime1);
                  var4Lifetime2Lifetime1 = var3Lifetime4;
                  while (var4Lifetime2Lifetime1 < MenuSelectionInput.field_g) {
                    ModalDialogHost.field_F[var4Lifetime2Lifetime1] = ModalDialogHost.field_F[1 + var4Lifetime2Lifetime1];
                    ReconnectDialogSupport.field_b[var4Lifetime2Lifetime1] = ReconnectDialogSupport.field_b[1 + var4Lifetime2Lifetime1];
                    WidgetStyleProperties.field_C[var4Lifetime2Lifetime1] = WidgetStyleProperties.field_C[1 + var4Lifetime2Lifetime1];
                    ArchiveSourceManager.field_b[var4Lifetime2Lifetime1] = ArchiveSourceManager.field_b[var4Lifetime2Lifetime1 + 1];
                    var4Lifetime2Lifetime1++;
                  }
                  MenuSelectionInput.field_g = MenuSelectionInput.field_g - 1;
                }
                var3Lifetime4++;
              }
            }
            stackIn_537_0 = 20;
            break;
          }
          var6Lifetime2 = stackIn_537_0;
          while (true) {
            stackIn_539_0 = ~var6Lifetime2;
            stackIn_539_1 = -1;
            if (stackIn_539_0 <= stackIn_539_1) {
              stackIn_552_0 = 39;
              if (var24 == 0) {
                var5Lifetime2 = stackIn_552_0;
                while (var5Lifetime2 >= 0) {
                  stackOut_543_0 = IntHashTable.field_c[var5Lifetime2][var6Lifetime2];
                  stackIn_539_0 = stackOut_543_0;
                  stackIn_544_0 = stackOut_543_0;
                  stackIn_539_1 = 33;
                  if (stackIn_544_0 == stackIn_539_1) {
                    dupTemp$3 = field_G[var5Lifetime2];
                    dupTemp$4 = dupTemp$3[var6Lifetime2];
                    dupTemp$3[var6Lifetime2] = dupTemp$4 - 1;
                    if (dupTemp$4 < 0) {
                      IntHashTable.field_c[var5Lifetime2][var6Lifetime2] = '\006';
                    }
                  }
                  var5Lifetime2--;
                }
                var6Lifetime2--;
                continue;
              }
            } else {
              stackIn_552_0 = param0;
            }
            if (stackIn_552_0 <= 126) {
              return;
            }
            if (0 < IntrusiveDequeCursor.field_c) {
              IntrusiveDequeCursor.field_c = IntrusiveDequeCursor.field_c - 1;
            }
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "fleas.O(" + param0 + ')');
        }
    }

    public static void clearGameStaticReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_B = null;
          field_H = null;
          field_F = null;
          if (param0 != -1) {
            fleas.clearGameStaticReferences(59);
          }
          field_K = null;
          field_I = null;
          field_J = null;
          field_G = (int[][]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "fleas.I(" + param0 + ')');
        }
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_H = "Must save: <%0>";
        field_J = new long[256];
        field_E = 0;
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; 8 > var3; var3++) {
            if (1L != (var0 & 1L)) {
              var0 = var0 >>> 1;
            } else {
              var0 = var0 >>> 1 ^ -3932672073523589310L;
            }
          }
          field_J[var2] = var0;
        }
        field_G = new int[40][21];
        field_I = "Bonus: <%0>";
    }
}
