/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    int port;
    static short[] field_c;
    static String field_d;
    String host;

    final static void requestGameFullscreen(int param0, boolean param1) {
        int var2;
        int var3;
        var3 = Vertigo2.field_L ? 1 : 0;
        if (param0 != 9790) {
          SocketConnector.updateChatComposerForChannel(false, 96, 75, 14, 14, -20, -1);
          if (QuickChatPhraseDefinition.field_y <= 0) {
            if (!QuickChatMenuBuilder.isGuestMode(49)) {
              var2 = 1;
              if (DiskCacheWorker.field_m == null) {
                if (!KaleidoscopeTextureFilter.field_C) {
                  return;
                }
                LevelSelectionList.openClientNoticeMenu(param1, var2, param0 ^ -24272);
              }
              return;
            }
            var2 = 0;
            if (DiskCacheWorker.field_m == null) {
              if (!KaleidoscopeTextureFilter.field_C) {
                return;
              }
              LevelSelectionList.openClientNoticeMenu(param1, var2, param0 ^ -24272);
            }
            return;
          }
          if (null == DiskCacheWorker.field_m) {
            CellularNoiseTextureFilter.field_L = SoundCache.createFullscreenFocusCanvas(0, 0, (byte) 94, 640, ClientRuntimeState.field_s, 480);
            if (null == CellularNoiseTextureFilter.field_L) {
              var2 = 3;
            } else {
              CanvasInputAndMusicPatchSupport.attachCanvasInputListeners(CellularNoiseTextureFilter.field_L, -8228);
              var2 = 2;
            }
            if (DiskCacheWorker.field_m != null) {
              return;
            }
            if (KaleidoscopeTextureFilter.field_C) {
              LevelSelectionList.openClientNoticeMenu(param1, var2, param0 ^ -24272);
            }
            return;
          }
          CellularNoiseTextureFilter.field_L = DiskCacheWorker.field_m.enterFullscreen((byte) 115);
          ModalDialog.notifyAppletResize(false, 2);
          if (null == CellularNoiseTextureFilter.field_L) {
            var2 = 3;
            if (DiskCacheWorker.field_m == null) {
              if (!KaleidoscopeTextureFilter.field_C) {
                return;
              }
              LevelSelectionList.openClientNoticeMenu(param1, var2, param0 ^ -24272);
            }
            return;
          }
          CanvasInputAndMusicPatchSupport.attachCanvasInputListeners(CellularNoiseTextureFilter.field_L, -8228);
          var2 = 2;
        } else {
          if (QuickChatPhraseDefinition.field_y <= 0) {
            if (!QuickChatMenuBuilder.isGuestMode(49)) {
              var2 = 1;
            } else {
              var2 = 0;
            }
          } else {
            if (null == DiskCacheWorker.field_m) {
              CellularNoiseTextureFilter.field_L = SoundCache.createFullscreenFocusCanvas(0, 0, (byte) 94, 640, ClientRuntimeState.field_s, 480);
              if (null == CellularNoiseTextureFilter.field_L) {
                var2 = 3;
              } else {
                CanvasInputAndMusicPatchSupport.attachCanvasInputListeners(CellularNoiseTextureFilter.field_L, -8228);
                var2 = 2;
              }
              if (DiskCacheWorker.field_m == null &&
                KaleidoscopeTextureFilter.field_C) {
                LevelSelectionList.openClientNoticeMenu(param1, var2, param0 ^ -24272);
              }
              return;
            }
            CellularNoiseTextureFilter.field_L = DiskCacheWorker.field_m.enterFullscreen((byte) 115);
            ModalDialog.notifyAppletResize(false, 2);
            if (null == CellularNoiseTextureFilter.field_L) {
              var2 = 3;
            } else {
              CanvasInputAndMusicPatchSupport.attachCanvasInputListeners(CellularNoiseTextureFilter.field_L, -8228);
              var2 = 2;
            }
          }
        }
        if (DiskCacheWorker.field_m != null) {
          return;
        }
        if (!KaleidoscopeTextureFilter.field_C) {
          return;
        }
        LevelSelectionList.openClientNoticeMenu(param1, var2, param0 ^ -24272);
    }

    final static void updateChatComposerForChannel(boolean param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        String var7 = null;
        if (param2 != TextureMaterialProperties.field_g) {
          var7 = WeaveTextureFilter.field_D;
        } else {
          var7 = DisplayNameSuggestionSupport.field_e;
        }
        RangeMaskTextureFilter.updateChatComposerPanel(param4, param5, 115, param3, param6, var7, param1, param0);
    }

    public static void clearConnectorSupportResources(int param0) {
        if (param0 != -1) {
          SocketConnector.requestGameFullscreen(60, false);
          field_c = null;
          field_d = null;
          return;
        }
        field_c = null;
        field_d = null;
    }

    abstract java.net.Socket openSocket(int param0) throws IOException;

    final static AccountTextValidationRequest getOrRefreshAccountValidation(String param0, boolean param1) {
        RuntimeException var2 = null;
        String var3 = null;
        AccountTextValidationRequest stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            var3 = (String) null;
            SocketConnector.getOrRefreshAccountValidation((String) null, true);
          }
          if (DisplayMode.field_c.isValidationComplete((byte) -82) &&
            !param0.equals(DisplayMode.field_c.getValidationText((byte) 105))) {
            DisplayMode.field_c = WeightedCacheEntry.createAccountTextValidation(0, param0);
          }
          stackIn_6_0 = DisplayMode.field_c;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("ig.F(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final java.net.Socket openDirectSocket(byte param0) throws IOException {
        if (param0 == -39) {
          return new java.net.Socket(this.host, this.port);
        }
        SocketConnector.clearConnectorSupportResources(29);
        return new java.net.Socket(this.host, this.port);
    }

    static {
        field_d = "Encouraging rule breaking";
    }
}
