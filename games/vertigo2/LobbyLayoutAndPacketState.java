/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyLayoutAndPacketState {
    static UiPanel field_f;
    static int field_g;
    static UiPanel field_h;
    static int[] field_a;
    static String field_e;
    static int field_b;
    static volatile int field_c;
    static String field_d;

    final static void layoutChatComposerPanel(int param0, int param1, int param2, int param3, int param4, int param5, String param6, int param7, int param8) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        if (param7 < 101) {
          return;
        }
        try {
          PlayerAvatarRenderer.field_j.field_S = param6;
          if (2 != TextureMaterialProperties.field_g) {
            ConfirmedEmailAvailabilityValidator.field_s.field_S = TextFieldStyle.field_x;
          } else {
            ConfirmedEmailAvailabilityValidator.field_s.field_S = IntrusiveDeque.field_c;
          }
          var9_int = 495;
          var10 = 5;
          SamplePlaybackEntry.field_o.setBoundsAndResetScroll(88, -10 + var9_int, param3, var10, 5);
          SharedPanelAndClientSettingsResources.field_d.setBoundsAndResetScroll(97, -TextureMaterialProperties.field_b.field_Fb + SamplePlaybackEntry.field_o.field_Fb, param3, 0, 0);
          var10 = var10 + (param8 + param3);
          TextureMaterialProperties.field_b.setBoundsAndResetScroll(83, TextureMaterialProperties.field_b.field_Fb, param3, 0, SharedPanelAndClientSettingsResources.field_d.field_Fb);
          ColorImageRowCache.field_a.setBoundsAndResetScroll(94, ColorImageRowCache.field_a.measurePreferredWidth(-21391), param1, var10, 5);
          var11 = ConfirmedEmailAvailabilityValidator.field_s.measurePreferredWidth(-21391);
          ConfirmedEmailAvailabilityValidator.field_s.setBoundsAndResetScroll(120, var11, param1, var10, -5 + var9_int - var11);
          PlayerAvatarRenderer.field_j.setBoundsAndResetScroll(121, var9_int, param4, 0, 0);
          var12 = 5 + var10 + param1;
          IrregularBrickTextureFilter.field_F.setBoundsAndResetScroll(120, var9_int, var12, param4, 0);
          IrregularBrickTextureFilter.field_F.field_Bb = HighscoreSummaryRow.createGradientNineSliceFrame(IrregularBrickTextureFilter.field_F.field_db, 3, 0, 2105376, 11579568, 8421504);
          var12 = var12 + param4;
          SpriteArchiveAndClientClock.field_c.setBoundsAndResetScroll(72, var9_int, var12, param0 - var12 / 2, -(var9_int / 2) + param5);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ca.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static Sprite[] createSolidNineSliceFrame(byte param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = Vertigo2.field_L ? 1 : 0;
        Sprite[] var7 = new Sprite[9];
        Sprite[] var4 = var7;
        if (param0 <= -73) {
          var7[0] = PacketBuffer.createSolidSquareSprite(param3, param2, false);
          for (var5 = 1; var5 < 9; var5++) {
            var7[var5] = var7[0];
          }
          var4[4] = PacketBuffer.createSolidSquareSprite(param1, 64, false);
          return var4;
        }
        return (Sprite[]) null;
    }

    final static void drawGamePanelsAndOverlays(boolean param0, int param1) {
        int var2;
        int stackIn_17_0 = 0;
        boolean stackIn_18_1 = false;
        int stackIn_27_0 = 0;
        boolean stackIn_28_1 = false;
        int stackIn_39_0 = 0;
        boolean stackIn_40_1 = false;
        boolean stackIn_48_0 = false;
        int stackIn_53_0 = 0;
        boolean stackIn_54_1 = false;
        boolean stackIn_61_0 = false;
        int stackIn_66_0 = 0;
        boolean stackIn_67_1 = false;
        int stackIn_77_0 = 0;
        boolean stackIn_82_0 = false;
        int stackIn_87_0 = 0;
        boolean stackIn_88_1 = false;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        if (LobbyAndRasterUtilities.field_d != null) {
          LobbyAndRasterUtilities.field_d.advancePredictedSimulation(param0, (byte) -28);
        }
        if (param1 != -16237) {
          return;
        }
        if (null == AccountCreationResultPanel.field_pb) {
          DefaultTextWidgetRenderer.field_s.compositePendingTextOverlay(119);
          if (SectorCacheStore.field_g) {
            if (!SpriteSheetDecoder.field_d) {
              return;
            }
            if (LevelRenderer.field_b) {
              stackIn_77_0 = (MouseWheelInput.field_a) ? 1 : 0;
            } else {
              stackIn_77_0 = 0;
            }
            var2 = stackIn_77_0;
            stackIn_82_0 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(param1 + 16109)) && (var2 == 0);
            ArchiveIndex.drawLobbyInterface(stackIn_82_0, 11182);
            if (var2 == 0) {
              return;
            }
            stackIn_87_0 = 100;
            stackIn_88_1 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(-121));
            StartupLogoLightingResources.updateClientPanelStackWithIntGuard(stackIn_87_0, stackIn_88_1);
          }
          return;
        }
        AccountCreationResultPanel.field_pb.advancePredictedSimulation(param0, (byte) -28);
        DefaultTextWidgetRenderer.field_s.compositePendingTextOverlay(119);
        if (!SectorCacheStore.field_g) {
          return;
        }
        if (!SpriteSheetDecoder.field_d) {
          return;
        }
        if (!LevelRenderer.field_b) {
          var2Lifetime1 = 0;
          if (!param0) {
            ArchiveIndex.drawLobbyInterface(false, 11182);
            if (var2Lifetime1 != 0) {
              stackIn_17_0 = 100;
              stackIn_18_1 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(-121));
              StartupLogoLightingResources.updateClientPanelStackWithIntGuard(stackIn_17_0, stackIn_18_1);
            }
            return;
          }
          if (!GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(param1 + 16109)) {
            ArchiveIndex.drawLobbyInterface(false, 11182);
            if (var2Lifetime1 != 0) {
              stackIn_27_0 = 100;
              stackIn_28_1 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(-121));
              StartupLogoLightingResources.updateClientPanelStackWithIntGuard(stackIn_27_0, stackIn_28_1);
            }
            return;
          }
          ArchiveIndex.drawLobbyInterface((var2Lifetime1 == 0), 11182);
          if (var2Lifetime1 != 0) {
            stackIn_39_0 = 100;
            stackIn_40_1 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(-121));
            StartupLogoLightingResources.updateClientPanelStackWithIntGuard(stackIn_39_0, stackIn_40_1);
          }
          return;
        }
        if (!MouseWheelInput.field_a) {
          var2Lifetime2 = 0;
          stackIn_48_0 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(param1 + 16109)) && (var2Lifetime2 == 0);
          ArchiveIndex.drawLobbyInterface(stackIn_48_0, 11182);
          if (var2Lifetime2 != 0) {
            stackIn_53_0 = 100;
            stackIn_54_1 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(-121));
            StartupLogoLightingResources.updateClientPanelStackWithIntGuard(stackIn_53_0, stackIn_54_1);
          }
          return;
        }
        var2Lifetime3 = 1;
        stackIn_61_0 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(param1 + 16109)) && (var2Lifetime3 == 0);
        ArchiveIndex.drawLobbyInterface(stackIn_61_0, 11182);
        if (var2Lifetime3 == 0) {
          return;
        }
        stackIn_66_0 = 100;
        stackIn_67_1 = (param0) && (GrayscaleAverageTextureFilter.shouldUpdateFocusedLobbyInput(-121));
        StartupLogoLightingResources.updateClientPanelStackWithIntGuard(stackIn_66_0, stackIn_67_1);
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_a = null;
        field_f = null;
        field_h = null;
        if (param0 == -90) {
          field_e = null;
          return;
        }
        LobbyLayoutAndPacketState.clearStaticReferences((byte) 63);
        field_e = null;
    }

    static {
        field_e = "<%0> has resigned.";
        field_c = -1;
        field_d = "Accept";
    }
}
