/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameOverlayController {
    static String[] field_c;
    static int[][][] field_d;
    static int field_a;
    static String field_e;
    static long field_b;

    final static void openInitialGameOverlay(boolean param0, int param1) {
        int var2;
        int var3;
        var3 = TorChallenge.field_F ? 1 : 0;
        if (UiComponent.field_o <= 0) {
          if (GameClientBase.isOfflineMode(-110)) {
            var2 = 0;
            if (param1 != -27055) {
              GameOverlayController.clearStaticReferences(false);
            }
            if (ArchiveIndex.field_h != null) {
              return;
            }
            if (DelayedGamePacket.field_j) {
              WidgetStyleLayer.openGameOverlayMenu(param1 ^ 27054, var2, param0);
            }
            return;
          }
          var2 = 1;
        } else {
          if (ArchiveIndex.field_h == null) {
            AppletAndFullscreenState.field_d = ImageProducerRasterBuffer.openFullscreenCanvas(0, ArchiveRequest.field_u, param1 + 27137, 640, 0, 480);
          } else {
            AppletAndFullscreenState.field_d = ArchiveIndex.field_h.enterFullscreen((byte) -88);
            ConnectionAndVolumeSupport.notifyBrowserResizing(2, true);
          }
          if (null == AppletAndFullscreenState.field_d) {
            var2 = 3;
          } else {
            SpriteLoader.attachCanvasInputListeners(AppletAndFullscreenState.field_d, false);
            var2 = 2;
          }
        }
        if (param1 != -27055) {
          GameOverlayController.clearStaticReferences(false);
        }
        if (ArchiveIndex.field_h != null) {
          return;
        }
        if (DelayedGamePacket.field_j) {
          WidgetStyleLayer.openGameOverlayMenu(param1 ^ 27054, var2, param0);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_d = (int[][][]) null;
        field_e = null;
        if (param0) {
          return;
        }
        GameOverlayController.clearStaticReferences(true);
    }

    final static int updateMembershipSlides(byte param0, boolean param1) {
        int stackIn_58_0 = 0;
        int stackIn_61_0 = 0;
        int stackIn_69_0 = 0;
        int stackIn_73_0 = 0;
        int stackIn_77_0 = 0;
        int stackIn_79_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          EmailLoginCredentials.field_i = EmailLoginCredentials.field_i + 65536;
          if (param0 != 76) {
            field_b = 6L;
          }
          while (65536 <= CrossfadingMidiPcmStream.multiplyFixed16(1870096848, EmailLoginCredentials.field_i, SavedGameUpdate.field_o)) {
            BenefitsAndTileCollisionState.field_h = BenefitsAndTileCollisionState.field_h + 1;
            EmailLoginCredentials.field_i = EmailLoginCredentials.field_i - SavedGameUpdate.field_o;
          }
          var2_int = -1;
          if (AppletAndFullscreenState.field_f == null) {
            if (null != SecondaryNodeDeque.field_i) {
              var2_int = SecondaryNodeDeque.field_i.length;
            }
          } else {
            var2_int = AppletAndFullscreenState.field_f.length;
          }
          if (-1 != var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (SavedGameUpdate.field_m > FullscreenNoticeType.field_d) {
              FullscreenNoticeType.field_d = FullscreenNoticeType.field_d + 1;
              if (FullscreenNoticeType.field_d > SavedGameUpdate.field_k && (null == AppletAndFullscreenState.field_f ||
                AppletAndFullscreenState.field_f[DirectByteStorage.field_j] == null)) {
                FullscreenNoticeType.field_d = FullscreenNoticeType.field_d - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (FullscreenNoticeType.field_d >= SavedGameUpdate.field_m &&
                  null == AppletAndFullscreenState.field_f[(DirectByteStorage.field_j + 1) % var2_int]) {
                  FullscreenNoticeType.field_d = FullscreenNoticeType.field_d - 1;
                }
              }
            }
            if (FullscreenNoticeType.field_d >= SavedGameUpdate.field_m) {
              TowerProjectionAndSpriteState.field_b = DirectByteStorage.field_j;
              if (PasswordValidator.field_r) {
                DirectByteStorage.field_j = DirectByteStorage.field_j + 1;
                if (var2_int <= DirectByteStorage.field_j) {
                  DirectByteStorage.field_j = DirectByteStorage.field_j - var2_int;
                }
              } else {
                DirectByteStorage.field_j = DirectByteStorage.field_j - 1;
                if (DirectByteStorage.field_j < 0) {
                  DirectByteStorage.field_j = DirectByteStorage.field_j + var2_int;
                }
              }
              FullscreenNoticeType.field_d = FullscreenNoticeType.field_d - SavedGameUpdate.field_m;
            }
            if (FullscreenNoticeType.field_d > SavedGameUpdate.field_k) {
              PasswordValidator.field_r = true;
            }
          }
          if (BenefitsAndLoginState.field_e != null) {
            var3 = -(BenefitsAndLoginState.field_e.fullHeight / 2) + 357;
            var4 = 0;
            if (ArchiveNetworkClient.field_n != 0 &&
              var3 < AgeValidator.field_m &&
              BenefitsAndLoginState.field_e.storedHeight + var3 > AgeValidator.field_m) {
              if (field_a > 269 - BenefitsAndLoginState.field_e.storedWidth &&
                field_a < 269) {
                PasswordValidator.field_r = false;
                var4 = 1;
                FullscreenNoticeType.field_d = SavedGameUpdate.field_m;
              }
              if (586 < field_a &&
                586 + BenefitsAndLoginState.field_e.storedWidth > field_a) {
                var4 = 1;
                PasswordValidator.field_r = true;
                FullscreenNoticeType.field_d = SavedGameUpdate.field_m;
              }
            }
            if (var4 == 0 &&
              FullscreenNoticeType.field_d > SavedGameUpdate.field_k &&
              MarkedSliderRenderer.field_d > var3 &&
              MarkedSliderRenderer.field_d < var3 + BenefitsAndLoginState.field_e.storedHeight) {
              if (-BenefitsAndLoginState.field_e.storedWidth + 269 < ConfirmedEmailAvailabilityValidator.field_u &&
                269 > ConfirmedEmailAvailabilityValidator.field_u) {
                FullscreenNoticeType.field_d = SavedGameUpdate.field_k;
              }
              if (ConfirmedEmailAvailabilityValidator.field_u > 586 &&
                586 + BenefitsAndLoginState.field_e.storedWidth > ConfirmedEmailAvailabilityValidator.field_u) {
                FullscreenNoticeType.field_d = SavedGameUpdate.field_k;
              }
            }
          }
          if (param1) {
            ByteStorage.field_c.updatePointerSelection((byte) 34, BenefitsAndVictoryAssets.findBenefitsButtonAtPoint(MarkedSliderRenderer.field_d, -19503, ConfirmedEmailAvailabilityValidator.field_u), BenefitsAndVictoryAssets.findBenefitsButtonAtPoint(AgeValidator.field_m, -19503, field_a));
            if (ByteStorage.field_c.isActivationRequested((byte) 49)) {
              if (ByteStorage.field_c.field_j == 0) {
                stackIn_58_0 = 3;
                return stackIn_58_0;
              }
              if (1 == ByteStorage.field_c.field_j) {
                stackIn_61_0 = 2;
                return stackIn_61_0;
              }
            }
            while (DequeWidgetContainer.pollKeyboardEvent((byte) -44)) {
              ByteStorage.field_c.handleArrowNavigation(0, 0);
              if (ByteStorage.field_c.isActivationRequested((byte) 79)) {
                if (ByteStorage.field_c.field_j == 0) {
                  stackIn_69_0 = 3;
                  return stackIn_69_0;
                }
                if (1 == ByteStorage.field_c.field_j) {
                  stackIn_73_0 = 1;
                  return stackIn_73_0;
                }
              }
              if (13 != ModalDialog.field_J) {
                continue;
              }
              stackIn_77_0 = 1;
              return stackIn_77_0;
            }
          }
          stackIn_79_0 = 0;
          return stackIn_79_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "ik.C(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_d = new int[][][]{new int[][]{new int[]{6, 6, 6}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}}, new int[][]{new int[]{6, 6, 6}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}}, new int[][]{new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}}, new int[][]{new int[]{4, 4, 4}, new int[]{4, 4, 4}, new int[]{4, 4, 4}, new int[]{4, 4, 4}, new int[]{4, 4, 4}, new int[]{4, 4, 4}, new int[]{4, 4, 4}, new int[]{4, 4, 4}}, new int[][]{new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}}, new int[][]{new int[]{8, 8, 8}, new int[]{18, 18, 18}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}}, new int[][]{new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{18, 18, 18}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}}, new int[][]{new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}, new int[]{8, 8, 8}}};
        field_a = 0;
        field_c = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_e = "Previous";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static int updateMembershipSlidesWithIntGuard(int param0, boolean param1) {
        int stackIn_58_0 = 0;
        int stackIn_61_0 = 0;
        int stackIn_69_0 = 0;
        int stackIn_73_0 = 0;
        int stackIn_77_0 = 0;
        int stackIn_79_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          EmailLoginCredentials.field_i = EmailLoginCredentials.field_i + 65536;
          if (param0 != 76) {
            field_b = 6L;
          }
          while (65536 <= CrossfadingMidiPcmStream.multiplyFixed16(1870096848, EmailLoginCredentials.field_i, SavedGameUpdate.field_o)) {
            BenefitsAndTileCollisionState.field_h = BenefitsAndTileCollisionState.field_h + 1;
            EmailLoginCredentials.field_i = EmailLoginCredentials.field_i - SavedGameUpdate.field_o;
          }
          var2_int = -1;
          if (AppletAndFullscreenState.field_f == null) {
            if (null != SecondaryNodeDeque.field_i) {
              var2_int = SecondaryNodeDeque.field_i.length;
            }
          } else {
            var2_int = AppletAndFullscreenState.field_f.length;
          }
          if (-1 != var2_int) {
            boolean decompiledFrameRemainder0 = true;
            if (SavedGameUpdate.field_m > FullscreenNoticeType.field_d) {
              FullscreenNoticeType.field_d = FullscreenNoticeType.field_d + 1;
              if (FullscreenNoticeType.field_d > SavedGameUpdate.field_k && (null == AppletAndFullscreenState.field_f ||
                AppletAndFullscreenState.field_f[DirectByteStorage.field_j] == null)) {
                FullscreenNoticeType.field_d = FullscreenNoticeType.field_d - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (FullscreenNoticeType.field_d >= SavedGameUpdate.field_m &&
                  null == AppletAndFullscreenState.field_f[(DirectByteStorage.field_j + 1) % var2_int]) {
                  FullscreenNoticeType.field_d = FullscreenNoticeType.field_d - 1;
                }
              }
            }
            if (FullscreenNoticeType.field_d >= SavedGameUpdate.field_m) {
              TowerProjectionAndSpriteState.field_b = DirectByteStorage.field_j;
              if (PasswordValidator.field_r) {
                DirectByteStorage.field_j = DirectByteStorage.field_j + 1;
                if (var2_int <= DirectByteStorage.field_j) {
                  DirectByteStorage.field_j = DirectByteStorage.field_j - var2_int;
                }
              } else {
                DirectByteStorage.field_j = DirectByteStorage.field_j - 1;
                if (DirectByteStorage.field_j < 0) {
                  DirectByteStorage.field_j = DirectByteStorage.field_j + var2_int;
                }
              }
              FullscreenNoticeType.field_d = FullscreenNoticeType.field_d - SavedGameUpdate.field_m;
            }
            if (FullscreenNoticeType.field_d > SavedGameUpdate.field_k) {
              PasswordValidator.field_r = true;
            }
          }
          if (BenefitsAndLoginState.field_e != null) {
            var3 = -(BenefitsAndLoginState.field_e.fullHeight / 2) + 357;
            var4 = 0;
            if (ArchiveNetworkClient.field_n != 0 &&
              var3 < AgeValidator.field_m &&
              BenefitsAndLoginState.field_e.storedHeight + var3 > AgeValidator.field_m) {
              if (field_a > 269 - BenefitsAndLoginState.field_e.storedWidth &&
                field_a < 269) {
                PasswordValidator.field_r = false;
                var4 = 1;
                FullscreenNoticeType.field_d = SavedGameUpdate.field_m;
              }
              if (586 < field_a &&
                586 + BenefitsAndLoginState.field_e.storedWidth > field_a) {
                var4 = 1;
                PasswordValidator.field_r = true;
                FullscreenNoticeType.field_d = SavedGameUpdate.field_m;
              }
            }
            if (var4 == 0 &&
              FullscreenNoticeType.field_d > SavedGameUpdate.field_k &&
              MarkedSliderRenderer.field_d > var3 &&
              MarkedSliderRenderer.field_d < var3 + BenefitsAndLoginState.field_e.storedHeight) {
              if (-BenefitsAndLoginState.field_e.storedWidth + 269 < ConfirmedEmailAvailabilityValidator.field_u &&
                269 > ConfirmedEmailAvailabilityValidator.field_u) {
                FullscreenNoticeType.field_d = SavedGameUpdate.field_k;
              }
              if (ConfirmedEmailAvailabilityValidator.field_u > 586 &&
                586 + BenefitsAndLoginState.field_e.storedWidth > ConfirmedEmailAvailabilityValidator.field_u) {
                FullscreenNoticeType.field_d = SavedGameUpdate.field_k;
              }
            }
          }
          if (param1) {
            ByteStorage.field_c.updatePointerSelection((byte) 34, BenefitsAndVictoryAssets.findBenefitsButtonAtPoint(MarkedSliderRenderer.field_d, -19503, ConfirmedEmailAvailabilityValidator.field_u), BenefitsAndVictoryAssets.findBenefitsButtonAtPoint(AgeValidator.field_m, -19503, field_a));
            if (ByteStorage.field_c.isActivationRequested((byte) 49)) {
              if (ByteStorage.field_c.field_j == 0) {
                stackIn_58_0 = 3;
                return stackIn_58_0;
              }
              if (1 == ByteStorage.field_c.field_j) {
                stackIn_61_0 = 2;
                return stackIn_61_0;
              }
            }
            while (DequeWidgetContainer.pollKeyboardEvent((byte) -44)) {
              ByteStorage.field_c.handleArrowNavigation(0, 0);
              if (ByteStorage.field_c.isActivationRequested((byte) 79)) {
                if (ByteStorage.field_c.field_j == 0) {
                  stackIn_69_0 = 3;
                  return stackIn_69_0;
                }
                if (1 == ByteStorage.field_c.field_j) {
                  stackIn_73_0 = 1;
                  return stackIn_73_0;
                }
              }
              if (13 != ModalDialog.field_J) {
                continue;
              }
              stackIn_77_0 = 1;
              return stackIn_77_0;
            }
          }
          stackIn_79_0 = 0;
          return stackIn_79_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "ik.C(" + param0 + ',' + param1 + ')');
        }
    }
}
