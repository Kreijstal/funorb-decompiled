/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseSnapshotSupport {
    static Boolean field_a;
    static PlatformTaskDispatcher field_b;

    final static void snapshotMouseInput(boolean param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = PlayerContextMenuResources.field_b;
        synchronized (var1) {
          SecondaryNodeDequeIterator.field_a = SecondaryNodeDequeIterator.field_a + 1;
          QuickChatPhraseDefinition.field_v = DisplayMode.field_f;
          PacketBuffer.field_n = LobbyTabAndPlayerListState.field_h;
          MenuProjectionAndPointerState.field_d = LobbyLayoutAndPacketState.field_c;
          PlayerState.field_s = SavedLoginMethod.field_f;
          SavedLoginMethod.field_f = param0;
          MouseClickAndLobbyFrameState.field_c = LevelCompletionAndScoreResources.field_a;
          ModalDialogHost.field_N = PendingConnectionRequest.field_o;
          MultiplayerLobbyState.field_e = NodeHashTableIterator.field_e;
          LevelCompletionAndScoreResources.field_a = 0;
        }
    }

    final static void toggleDebugAnimationOverride(byte param0) {
        if (BrickPatternTextureFilter.field_B != 1) {
          BrickPatternTextureFilter.field_B = 1;
          if (param0 > -40) {
            field_a = (Boolean) null;
            return;
          }
          return;
        }
        BrickPatternTextureFilter.field_B = -1;
        if (param0 > -40) {
          field_a = (Boolean) null;
          return;
        }
    }

    public static void clearFlagAndSignLinkReferences(boolean param0) {
        field_a = null;
        field_b = null;
        if (!param0) {
          MouseSnapshotSupport.snapshotMouseInput(false);
        }
    }

    final static void drawClippedDottedRectangle(int param0, int param1, int param2, int param3, int param4) {
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        var13 = Vertigo2.field_L ? 1 : 0;
        try {
          var5_int = param4 + param0;
          var6 = param2 + param1;
          if (param3 != 0) {
            field_b = (PlatformTaskDispatcher) null;
          }
          if (param4 > SoftwareRasterizer.field_d) {
            stackIn_6_0 = param4;
          } else {
            stackIn_6_0 = SoftwareRasterizer.field_d;
          }
          var7 = stackIn_6_0;
          if (param1 <= SoftwareRasterizer.field_f) {
            stackIn_9_0 = SoftwareRasterizer.field_f;
          } else {
            stackIn_9_0 = param1;
          }
          var8 = stackIn_9_0;
          if (SoftwareRasterizer.field_i > var5_int) {
            stackIn_12_0 = var5_int;
          } else {
            stackIn_12_0 = SoftwareRasterizer.field_i;
          }
          var9 = stackIn_12_0;
          if (SoftwareRasterizer.field_c > var6) {
            stackIn_15_0 = var6;
          } else {
            stackIn_15_0 = SoftwareRasterizer.field_c;
          }
          var10 = stackIn_15_0;
          if (SoftwareRasterizer.field_d <= param4 &&
            param4 < SoftwareRasterizer.field_i) {
            var11 = param4 + var8 * SoftwareRasterizer.field_e;
            var12 = var10 + 1 - var8 >> 1;
            while (true) {
              var12--;
              if (var12 < 0) {
                break;
              }
              SoftwareRasterizer.field_l[var11] = 16777215;
              var11 = var11 + 2 * SoftwareRasterizer.field_e;
            }
          }
          if (param1 >= SoftwareRasterizer.field_f &&
            SoftwareRasterizer.field_c > var6) {
            var11Lifetime1 = param1 * SoftwareRasterizer.field_e + var7;
            var12Lifetime1 = 1 + (var9 - var7) >> 1;
            while (true) {
              var12Lifetime1--;
              if (0 > var12Lifetime1) {
                break;
              }
              SoftwareRasterizer.field_l[var11Lifetime1] = 16777215;
              var11Lifetime1 += 2;
            }
          }
          if (SoftwareRasterizer.field_d <= var5_int &&
            SoftwareRasterizer.field_i > var5_int) {
            var11Lifetime2 = var5_int + SoftwareRasterizer.field_e * ((-param4 + var5_int & 1) + var8);
            var12Lifetime2 = -var8 + 1 + var10 >> 1;
            while (true) {
              var12Lifetime2--;
              if (var12Lifetime2 < 0) {
                break;
              }
              SoftwareRasterizer.field_l[var11Lifetime2] = 16777215;
              var11Lifetime2 = var11Lifetime2 + SoftwareRasterizer.field_e * 2;
            }
          }
          if (SoftwareRasterizer.field_f <= param1) {
            if (SoftwareRasterizer.field_c <= var6) {
              return;
            }
            var11Lifetime3 = var7 + (var6 * SoftwareRasterizer.field_e + (-param1 + var6 & 1));
            var12Lifetime3 = -var7 + var9 + 1 >> 1;
            while (true) {
              var12Lifetime3--;
              if (var12Lifetime3 < 0) {
                return;
              }
              SoftwareRasterizer.field_l[var11Lifetime3] = 16777215;
              var11Lifetime3 += 2;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var5), "mr.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void markAccountAppletRestart(boolean param0) {
        CrossfadingMidiPcmStream.setAppletStartupMarker(LoginPanel.getActiveApplet((byte) 99), 11514);
        if (param0) {
          field_a = (Boolean) null;
        }
    }

    final static String replaceAllOccurrences(String param0, byte param1, String param2, String param3) {
        int var4 = 0;
        int var5 = Vertigo2.field_L ? 1 : 0;
        if (param1 == -48) {
          var4 = param3.indexOf(param0);
          while (-1 != var4) {
            param3 = param3.substring(0, var4) + param2 + param3.substring(var4 + param0.length());
            var4 = param3.indexOf(param0, var4 + param2.length());
          }
          return param3;
        }
        return (String) null;
    }

    static {
    }
}
