/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RadialSelectorWidget extends InteractiveWidget {
    static int field_I;
    static int field_K;
    int field_M;
    static String field_J;
    int field_Q;
    int field_P;
    int field_L;
    int field_N;
    int field_O;

    final static void updateWeaponFire(boolean param0) {
        int var1;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        var8 = SolKnight.field_L ? 1 : 0;
        var1 = -ArchiveSource.field_c + 320;
        var2 = -SingleChildWidgetContainer.field_E + (-SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] + 720);
        if (ClientException.field_b >= 0) {
          var3 = -var1 - ArchiveSource.field_c + ((ArchiveRequest.field_o >> 4) + 320);
          var4 = -var2 - SingleChildWidgetContainer.field_E + (AccountServiceResult.field_e >> 4);
        } else {
          var4 = -var2 + BufferedSocket.field_m;
          var3 = PacketBuffer.field_j - var1;
        }
        regionExit1: {
          var5 = (int)Math.sqrt((double)(var3 * var3 + var4 * var4));
          if ((!(0 > PacketBuffer.field_j) ||
            LoginCredentialType.field_c != 0) && (!(LoginCredentialType.field_b > 0) ||
            !(ClientProtocolPhaseAndLevelState.field_b >= 7))) {
            if (var5 <= MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b]) {
              var4 = SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] - 720 + ProgressMessageDialog.field_sb;
              var3 = FrameTimer.field_b;
              var5 = (int)Math.sqrt((double)(var3 * var3 + var4 * var4));
            }
            FrameTimer.field_b = (32 + MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b]) * var3 / var5;
            ProgressMessageDialog.field_sb = -SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] + 720 + (32 + MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b]) * var4 / var5;
            InheritableWidgetStyle.field_t = (int)(Math.atan2((double)(-var3), (double)(-var4)) * 128.0 / 3.141592653589793);
            var3 = FrameTimer.field_b;
            var4 = ProgressMessageDialog.field_sb + (SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] - 720);
            break regionExit1;
          }
          var3 = FrameTimer.field_b;
          var4 = ProgressMessageDialog.field_sb + SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] - 720;
        }
        var5 = (int)Math.sqrt((double)(var3 * var3 + var4 * var4));
        if (ClientException.field_b > 250) {
          return;
        }
        if (param0) {
          RadialSelectorWidget.clearRadialSelectorReference(-111);
        }
        regionExit2: {
          var6 = ClientProtocolPhaseAndLevelState.field_b;
          if (0 == var6) {
            if (LoginCredentialType.field_b > 0) {
              if (12 == LoginCredentialType.field_b) {
                LoginIdentifier.playScaledSoundEffect(true, 2, 256);
              }
              LoginCredentialType.field_b = LoginCredentialType.field_b - 1;
            } else {
              if (LoginCredentialType.field_c == 1 &&
                FullscreenFocusCanvas.field_b == 0 ||
                !(0 > ClientException.field_b)) {
                if (SectorCacheStore.field_h != 1) {
                  LoginIdentifier.playScaledSoundEffect(!param0, 3, 256);
                } else {
                  LoginIdentifier.playScaledSoundEffect(!param0, 3, 128);
                }
                LoginCredentialType.field_b = 25;
                if (SectorCacheStore.field_h > 0) {
                  LoginCredentialType.field_b = 13;
                }
                if (2 > SectorCacheStore.field_h) {
                  AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(0, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 128 / var5, var3 * 128 / var5);
                } else {
                  var6 = var3 * 128 / var5;
                  var7 = 128 * var4 / var5;
                  AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(0, (ProgressMessageDialog.field_sb << 4) + var6, -var7 + (FrameTimer.field_b << 4), (byte) -6, var7, var6);
                  AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(0, -var6 + (ProgressMessageDialog.field_sb << 4), var7 + (FrameTimer.field_b << 4), (byte) -6, var7, var6);
                }
              }
            }
          } else {
            if (var6 == 2) {
              if (LoginCredentialType.field_b > 0) {
                if (LoginCredentialType.field_b == 12) {
                  LoginIdentifier.playScaledSoundEffect(true, 2, 256);
                }
                LoginCredentialType.field_b = LoginCredentialType.field_b - 1;
              } else {
                if (((LoginCredentialType.field_c == 1 &&
                  0 == FullscreenFocusCanvas.field_b) ||
                  !(ClientException.field_b < 0))) {
                  if (SectorCacheStore.field_h != 1) {
                    LoginIdentifier.playScaledSoundEffect(true, 8, 256);
                  } else {
                    LoginIdentifier.playScaledSoundEffect(true, 8, 128);
                  }
                  LoginCredentialType.field_b = 37;
                  if (0 < SectorCacheStore.field_h) {
                    LoginCredentialType.field_b = 18;
                  }
                  if (SectorCacheStore.field_h < 2) {
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(1, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 32 / var5, 32 * var3 / var5);
                  } else {
                    var6 = 32 * (var4 + var3) / var5;
                    var7 = (-var3 + var4) * 32 / var5;
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(1, (ProgressMessageDialog.field_sb << 4) + var6 * 4, -(var7 * 4) + (FrameTimer.field_b << 4), (byte) -6, var7, var6);
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(1, (ProgressMessageDialog.field_sb << 4) + var7 * 4, (FrameTimer.field_b << 4) + 4 * var6, (byte) -6, var6, -var7);
                  }
                }
              }
              break regionExit2;
            }
            switch (var6) {
              case 1:
                if (0 < LoginCredentialType.field_b) {
                  if (LoginCredentialType.field_b == 12) {
                    LoginIdentifier.playScaledSoundEffect(!param0, 2, 256);
                  }
                  LoginCredentialType.field_b = LoginCredentialType.field_b - 1;
                  break;
                }
                if ((LoginCredentialType.field_c != 1 ||
                  FullscreenFocusCanvas.field_b != 0) &&
                  0 > ClientException.field_b) {
                  break;
                }
                LoginIdentifier.playScaledSoundEffect(true, 15, 256);
                LoginCredentialType.field_b = 50;
                if (SectorCacheStore.field_h > 0) {
                  LoginCredentialType.field_b = 25;
                }
                AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(2, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 96 / var5, var3 * 96 / var5);
                break;
              case 3:
                if (LoginCredentialType.field_b > 0) {
                  if (12 == LoginCredentialType.field_b) {
                    LoginIdentifier.playScaledSoundEffect(true, 2, 256);
                  }
                  LoginCredentialType.field_b = LoginCredentialType.field_b - 1;
                  break;
                }
                if ((LoginCredentialType.field_c != 1 ||
                  FullscreenFocusCanvas.field_b != 0) &&
                  ClientException.field_b < 0) {
                  break;
                }
                LoginIdentifier.playScaledSoundEffect(true, 10, 256);
                LoginCredentialType.field_b = 75;
                if (SectorCacheStore.field_h > 0) {
                  LoginCredentialType.field_b = 37;
                }
                AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(3, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 96 / var5, var3 * 96 / var5);
                break;
              case 4:
                if (LoginCredentialType.field_b > 0) {
                  LoginCredentialType.field_b = LoginCredentialType.field_b - 1;
                } else {
                  if ((LoginCredentialType.field_c != 1 ||
                    FullscreenFocusCanvas.field_b != 0) &&
                    ClientException.field_b < 0) {
                    break;
                  }
                  LoginIdentifier.playScaledSoundEffect(true, 11, 256);
                  LoginCredentialType.field_b = 8;
                  if (SectorCacheStore.field_h >= 0) {
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(4, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 256 / var5, var3 * 256 / var5);
                  }
                  if (SectorCacheStore.field_h >= 1) {
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(4, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, 256 * var4 / var5 - var3 * 32 / var5, 256 * var3 / var5 + var4 * 32 / var5);
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(4, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, 256 * var4 / var5 + 32 * var3 / var5, -(var4 * 32 / var5) + var3 * 256 / var5);
                  }
                  if (2 <= SectorCacheStore.field_h) {
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(4, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, 192 * var4 / var5 - 48 * var3 / var5, 192 * var3 / var5 + var4 * 48 / var5);
                    AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(4, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, 192 * var4 / var5 + 48 * var3 / var5, -(48 * var4 / var5) + 192 * var3 / var5);
                  }
                }
                break;
              case 5:
                if (LoginCredentialType.field_b > 0) {
                  LoginCredentialType.field_b = LoginCredentialType.field_b - 1;
                  break;
                }
                if ((LoginCredentialType.field_c != 1 ||
                  FullscreenFocusCanvas.field_b != 0) &&
                  ClientException.field_b < 0) {
                  break;
                }
                LoginIdentifier.playScaledSoundEffect(true, 5, 256);
                LoginCredentialType.field_b = 8;
                AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(5, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, (128 - SectorCacheStore.field_h * 32) * var4 / var5, (128 - 32 * SectorCacheStore.field_h) * var3 / var5);
                break;
              default:
                break;
              case 7:
                if (LoginCredentialType.field_b <= 0) {
                  if (LoginCredentialType.field_c == 1 &&
                    0 == FullscreenFocusCanvas.field_b ||
                    !(ClientException.field_b < 0)) {
                    LoginCredentialType.field_b = 175;
                    LoginIdentifier.playScaledSoundEffect(true, 19, 256);
                  }
                } else {
                  LoginCredentialType.field_b = LoginCredentialType.field_b - 4;
                  if (LoginCredentialType.field_b > 50) {
                    LoginCredentialType.field_b = LoginCredentialType.field_b - 4;
                  }
                }
                if (LoginCredentialType.field_b >= 46 &&
                  LoginCredentialType.field_b < 54) {
                  LoginIdentifier.playScaledSoundEffect(!param0, 20, 256);
                }
                if (LoginCredentialType.field_b > 0) {
                  if (LoginCredentialType.field_b >= 50) {
                    break;
                  }
                  AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(7, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 128 / var5, var3 * 128 / var5);
                }
                break;
              case 6:
                if (LoginCredentialType.field_b > 0) {
                  LoginCredentialType.field_b = LoginCredentialType.field_b - 1;
                  if (0 == LoginCredentialType.field_b ||
                    LoginCredentialType.field_b == 10 ||
                    LoginCredentialType.field_b == 20 ||
                    LoginCredentialType.field_b == 30 ||
                    LoginCredentialType.field_b == 40) {
                    LoginIdentifier.playScaledSoundEffect(!param0, 18, 256);
                  }
                }
                if (LoginCredentialType.field_b <= 0 && (LoginCredentialType.field_c == 1 &&
                  0 == FullscreenFocusCanvas.field_b ||
                  !(0 > ClientException.field_b))) {
                  LoginCredentialType.field_b = 100;
                }
                if (LoginCredentialType.field_b == 90 ||
                  LoginCredentialType.field_b == 70 ||
                  LoginCredentialType.field_b == 50) {
                  LoginIdentifier.playScaledSoundEffect(true, 17, 256);
                  AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(6, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 128 / var5, var3 * 128 / var5);
                }
                if (80 == LoginCredentialType.field_b ||
                  LoginCredentialType.field_b == 60 ||
                  !(SectorCacheStore.field_h < 1) &&
                  (LoginCredentialType.field_b == 55 ||
                  LoginCredentialType.field_b == 70 ||
                  85 == LoginCredentialType.field_b)) {
                  LoginIdentifier.playScaledSoundEffect(true, 17, 256);
                  AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(6, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 128 / var5 + var3 * 64 / var5, var3 * 128 / var5 - var4 * 64 / var5);
                  AchievementSubmissionQueueSupport.createTrackedPlayfieldObject(6, ProgressMessageDialog.field_sb << 4, FrameTimer.field_b << 4, (byte) -6, var4 * 128 / var5 - var3 * 64 / var5, var4 * 64 / var5 + 128 * var3 / var5);
                }
                if (LoginCredentialType.field_b == 50) {
                  if (SectorCacheStore.field_h != 2) {
                    break;
                  }
                  LoginCredentialType.field_b = 0;
                }
                break;
            }
          }
        }
    }

    final boolean pointerPressed(int param0, int param1, boolean param2, int param3, int param4, int param5, UiWidget param6) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        double var10 = 0.0;
        int var12 = 0;
        var12 = SolKnight.field_L ? 1 : 0;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            if (!param2) {
              return false;
            }
            return true;
          }
          var8_int = -this.field_m + (-param1 - this.field_N) + param3;
          var9 = -this.field_P - this.field_j - param5 + param4;
          if (var8_int * var8_int + var9 * var9 < this.field_O * this.field_O) {
            var10 = Math.atan2((double)var9, (double)var8_int) - NetworkArchiveRequest.field_w;
            if (var10 < 0.0) {
              var10 = var10 - 3.141592653589793 / (double)this.field_L;
            } else {
              if (var10 > 0.0) {
                var10 = var10 + 3.141592653589793 / (double)this.field_L;
              }
            }
            this.field_Q = (int)((double)this.field_L * var10 / 6.283185307179586);
            while (this.field_Q >= this.field_L) {
              this.field_Q = this.field_Q - this.field_L;
            }
            while (this.field_Q < 0) {
              this.field_Q = this.field_Q + this.field_L;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_22_0 = var8;
          stackIn_22_1 = new StringBuilder().append("be.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static byte[] readPackedByteArray(byte param0, byte[] param1, BitPacketBuffer param2, int param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        byte[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = SolKnight.field_L ? 1 : 0;
        try {
          var4_int = param2.readBits((byte) 48, param3);
          if (var4_int == 0) {
            return null;
          }
          if (param1 == null ||
            var4_int != param1.length) {
            param1 = new byte[var4_int];
          }
          var5 = param2.readBits((byte) 48, 3);
          var6 = (byte)param2.readBits((byte) 48, 8);
          if (var5 > 0) {
            for (var7 = 0; var7 < var4_int; var7++) {
              param1[var7] = (byte)(var6 + param2.readBits((byte) 48, var5));
            }
          } else {
            for (var7 = 0; var4_int > var7; var7++) {
              param1[var7] = (byte)var6;
            }
          }
          if (param0 != 63) {
            RadialSelectorWidget.clearRadialSelectorReference(-63);
          }
          stackIn_18_0 = (byte[]) (param1);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("be.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void recordMaximumHeapMegabytes(int param0) {
        try {
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          try {
            if (param0 != 4) {
              return;
            }
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 != null) {
              try {
                var2 = Runtime.getRuntime();
                var4 = (Object[]) null;
                var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
                SectorCacheStore.field_a = (int)(var3.longValue() / 1048576L) + 1;
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2_ref = decompiledCaughtException;
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearRadialSelectorReference(int param0) {
        field_J = null;
        if (param0 != -3) {
          BitPacketBuffer var2 = (BitPacketBuffer) null;
          RadialSelectorWidget.readPackedByteArray((byte) -106, (byte[]) null, (BitPacketBuffer) null, 51);
        }
    }

    private RadialSelectorWidget() throws Throwable {
        throw new Error();
    }

    static {
        field_J = "Members";
    }
}
