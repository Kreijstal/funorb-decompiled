/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressSubmissionRequest extends IntrusiveNode {
    int field_q;
    int field_v;
    static double field_t;
    int field_m;
    int field_r;
    static java.awt.Frame field_o;
    int field_u;
    static String field_s;
    static PcmSample field_p;
    int field_n;

    final static void consumeProgressResponseByte(int param0) {
        Quaternion.field_i = false;
        if (param0 == -52) {
          QuickChatParameterType.field_c.readUnsignedByte(32);
          return;
        }
        ProgressSubmissionRequest.handleArchiveHandshakeFailure(94, (byte) -124);
        QuickChatParameterType.field_c.readUnsignedByte(32);
    }

    final static void showOptionsOrProgressConfirmation(boolean param0, int param1) {
        boolean stackIn_13_0 = false;
        boolean stackIn_13_1 = false;
        boolean stackIn_14_2 = false;
        boolean stackIn_17_3 = false;
        boolean stackIn_21_0 = false;
        boolean stackIn_21_1 = false;
        boolean stackIn_22_2 = false;
        boolean stackIn_25_3 = false;
        int var2;
        var2 = 96 % ((param1 + 16) / 47);
        AccountConnectionPhase.field_b = false;
        if (!CachedArchiveSource.isGuestSessionActive(true)) {
          if (StrongCacheEntry.field_B != 0) {
            UiTheme.field_o = true;
          }
          if (InteractiveWidget.field_K) {
            InteractiveWidget.field_K = false;
            HighscoreSubmissionRequest.field_m = true;
          }
          ByteStorage.field_e = false;
          FullscreenStatusDialog.openActiveOptionsMenu(-87, param0);
        } else {
          if (StrongCacheEntry.field_B != 0) {
            ByteStorage.field_e = true;
            stackIn_13_0 = false;
            stackIn_13_1 = param0;
            stackIn_14_2 = (StrongCacheEntry.field_B == 0) ? false : true;
            stackIn_17_3 = (null == TunnelMesh.field_J) ? false : true;
            AccountNameAndChatSupport.field_d = ProgressPromptAndTextSupport.createProgressConfirmationMenu(stackIn_13_0, stackIn_13_1, stackIn_14_2, stackIn_17_3, (byte) 120);
          } else {
            if (TunnelMesh.field_J == null) {
              if (StrongCacheEntry.field_B != 0) {
                UiTheme.field_o = true;
              }
              if (InteractiveWidget.field_K) {
                InteractiveWidget.field_K = false;
                HighscoreSubmissionRequest.field_m = true;
              }
              ByteStorage.field_e = false;
              FullscreenStatusDialog.openActiveOptionsMenu(-87, param0);
            } else {
              ByteStorage.field_e = true;
              stackIn_21_0 = false;
              stackIn_21_1 = param0;
              stackIn_22_2 = (StrongCacheEntry.field_B == 0) ? false : true;
              stackIn_25_3 = (null == TunnelMesh.field_J) ? false : true;
              AccountNameAndChatSupport.field_d = ProgressPromptAndTextSupport.createProgressConfirmationMenu(stackIn_21_0, stackIn_21_1, stackIn_22_2, stackIn_25_3, (byte) 120);
            }
          }
        }
    }

    public static void clearStaticReferences(int param0) {
        field_p = null;
        field_o = null;
        if (param0 <= 83) {
          ProgressSubmissionRequest.clearStaticReferences(-104);
          field_s = null;
          return;
        }
        field_s = null;
    }

    final static int handleArchiveHandshakeFailure(int param0, byte param1) {
        int var2 = 0;
        int var3 = Confined.field_J ? 1 : 0;
        int var2Lifetime1;
        if (param1 > -58) {
          field_p = (PcmSample) null;
          SpatialSoundSource.field_u = null;
          ArchiveIndex.field_k = 0;
          ClientHudAndSessionSupport.field_a = null;
          var2 = CheckboxWidget.field_P;
          CheckboxWidget.field_P = DisplayMode.field_f;
          if (param0 != 51) {
            if (50 != param0) {
              IntRecordWriteRequest.field_s.field_e = 1;
              DisplayMode.field_f = var2;
              IntRecordWriteRequest.field_s.field_a = IntRecordWriteRequest.field_s.field_a + 1;
              if (2 > IntRecordWriteRequest.field_s.field_a) {
                if (2 > IntRecordWriteRequest.field_s.field_a) {
                  if (IntRecordWriteRequest.field_s.field_a < 4) {
                    return -1;
                  }
                  return 1;
                }
                if (param0 != 50) {
                  if (IntRecordWriteRequest.field_s.field_a >= 4) {
                    return 1;
                  }
                  return -1;
                }
                return 5;
              }
              if (param0 != 51) {
                if (2 <= IntRecordWriteRequest.field_s.field_a &&
                  param0 == 50) {
                  return 5;
                }
                if (IntRecordWriteRequest.field_s.field_a >= 4) {
                  return 1;
                }
                return -1;
              }
              return 2;
            }
            IntRecordWriteRequest.field_s.field_e = 5;
            DisplayMode.field_f = var2;
            IntRecordWriteRequest.field_s.field_a = IntRecordWriteRequest.field_s.field_a + 1;
            if (2 > IntRecordWriteRequest.field_s.field_a) {
              if (2 <= IntRecordWriteRequest.field_s.field_a &&
                param0 == 50) {
                return 5;
              }
              if (IntRecordWriteRequest.field_s.field_a >= 4) {
                return 1;
              }
              return -1;
            }
            if (param0 != 51) {
              if (2 <= IntRecordWriteRequest.field_s.field_a &&
                param0 == 50) {
                return 5;
              }
              if (IntRecordWriteRequest.field_s.field_a >= 4) {
                return 1;
              }
              return -1;
            }
            return 2;
          }
          IntRecordWriteRequest.field_s.field_e = 2;
          DisplayMode.field_f = var2;
          IntRecordWriteRequest.field_s.field_a = IntRecordWriteRequest.field_s.field_a + 1;
          if (2 > IntRecordWriteRequest.field_s.field_a) {
            if (2 <= IntRecordWriteRequest.field_s.field_a &&
              param0 == 50) {
              return 5;
            }
            if (IntRecordWriteRequest.field_s.field_a >= 4) {
              return 1;
            }
            return -1;
          }
          if (param0 != 51) {
            if (2 <= IntRecordWriteRequest.field_s.field_a &&
              param0 == 50) {
              return 5;
            }
            if (IntRecordWriteRequest.field_s.field_a >= 4) {
              return 1;
            }
            return -1;
          }
          return 2;
        }
        SpatialSoundSource.field_u = null;
        ArchiveIndex.field_k = 0;
        ClientHudAndSessionSupport.field_a = null;
        var2Lifetime1 = CheckboxWidget.field_P;
        CheckboxWidget.field_P = DisplayMode.field_f;
        if (param0 != 51) {
          if (50 != param0) {
            IntRecordWriteRequest.field_s.field_e = 1;
            DisplayMode.field_f = var2Lifetime1;
            IntRecordWriteRequest.field_s.field_a = IntRecordWriteRequest.field_s.field_a + 1;
            if (2 <= IntRecordWriteRequest.field_s.field_a &&
              param0 == 51) {
              return 2;
            }
            if (2 <= IntRecordWriteRequest.field_s.field_a &&
              param0 == 50) {
              return 5;
            }
            if (IntRecordWriteRequest.field_s.field_a >= 4) {
              return 1;
            }
            return -1;
          }
          IntRecordWriteRequest.field_s.field_e = 5;
          DisplayMode.field_f = var2Lifetime1;
          IntRecordWriteRequest.field_s.field_a = IntRecordWriteRequest.field_s.field_a + 1;
          if (2 <= IntRecordWriteRequest.field_s.field_a &&
            param0 == 51) {
            return 2;
          }
          if (2 <= IntRecordWriteRequest.field_s.field_a &&
            param0 == 50) {
            return 5;
          }
          if (IntRecordWriteRequest.field_s.field_a >= 4) {
            return 1;
          }
          return -1;
        }
        IntRecordWriteRequest.field_s.field_e = 2;
        DisplayMode.field_f = var2Lifetime1;
        IntRecordWriteRequest.field_s.field_a = IntRecordWriteRequest.field_s.field_a + 1;
        if (2 <= IntRecordWriteRequest.field_s.field_a &&
          param0 == 51) {
          return 2;
        }
        if (2 <= IntRecordWriteRequest.field_s.field_a &&
          param0 == 50) {
          return 5;
        }
        if (IntRecordWriteRequest.field_s.field_a >= 4) {
          return 1;
        }
        return -1;
    }

    ProgressSubmissionRequest(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_q = param5;
        this.field_n = param2;
        this.field_u = param1;
        this.field_m = param4;
        this.field_r = param0;
        this.field_v = param3;
    }

    static {
        field_s = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
    }
}
