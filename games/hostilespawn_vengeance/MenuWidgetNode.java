/*
 * Decompiled by CFR-JS 0.4.0.
 */
class MenuWidgetNode extends DualLinkNode {
    static RgbSprite[] field_u;
    static String field_r;
    static RgbSprite field_t;
    static RgbSprite[] field_q;
    static int field_s;

    final static void drawOverlayScene(boolean param0, boolean param1, byte param2) {
        if (param0) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_e, SoftwareRasterizer.field_k, 0, 192);
          if (param2 <= 5) {
            field_u = (RgbSprite[]) null;
            AmbientSoundLoop.drawModalDialogLayers((byte) 84, param0);
            return;
          }
          AmbientSoundLoop.drawModalDialogLayers((byte) 84, param0);
          return;
        }
        SoftwareRasterizer.clearRaster();
        if (param2 <= 5) {
          field_u = (RgbSprite[]) null;
          AmbientSoundLoop.drawModalDialogLayers((byte) 84, param0);
          return;
        }
        AmbientSoundLoop.drawModalDialogLayers((byte) 84, param0);
    }

    public static void clearSharedGraphicsAndText(boolean param0) {
        field_r = null;
        field_q = null;
        field_t = null;
        field_u = null;
        if (param0) {
          GridPoint var2 = (GridPoint) null;
          MenuWidgetNode.advanceStationaryEntityAnimation((GridPoint) null, (byte) 67, -84, (GridPoint) null);
        }
    }

    final static void initializeGameResourceArchives(int param0) {
        int var1;
        int var1Lifetime1;
        if (EncodedNameCredentials.field_m == null) {
          var1 = -33 % ((param0 + 22) / 61);
          ModalDialog.field_P = SceneryObject.openGameplayResourceArchive(1, 1);
          InteractiveWidget.field_F = SceneryObject.openGameplayResourceArchive(1, 2);
          ArchiveNetworkClient.field_h = SceneryObject.openGameplayResourceArchive(1, 7);
          StartupAudioAndSamplePlayback.field_a = SceneryObject.openGameplayResourceArchive(1, 3);
          DequeWidgetContainer.field_C = SceneryObject.openGameplayResourceArchive(1, 4);
          IsaacGenerator.field_h = SceneryObject.openGameplayResourceArchive(1, 5);
          InvalidFieldStatusAndEffectRendering.field_h = SceneryObject.openGameplayResourceArchive(1, 6);
          MissionMusicFader.field_t = SceneryObject.openGameplayResourceArchive(1, 12);
          RegistrationAgreementPane.field_J = SceneryObject.openGameplayResourceArchive(1, 8);
          if (MissionSelectAndCp1252Support.field_c == 0) {
            AsyncUrlDownload.initializeMenuOptionLabels((byte) 118);
          }
          if (ResizableModalDialog.field_S <= 0) {
            ArchiveRequest.setMembershipUiArchives(IncomingGamePacketReader.field_a, 110, ResourceArchive.field_a);
          }
          return;
        }
        LoginPanelAndScoreState.loadGameInterfaceText(EncodedNameCredentials.field_m, (byte) 35);
        EncodedNameCredentials.field_m = null;
        MissionScript.resetGameTiming(8036);
        var1Lifetime1 = -33 % ((param0 + 22) / 61);
        ModalDialog.field_P = SceneryObject.openGameplayResourceArchive(1, 1);
        InteractiveWidget.field_F = SceneryObject.openGameplayResourceArchive(1, 2);
        ArchiveNetworkClient.field_h = SceneryObject.openGameplayResourceArchive(1, 7);
        StartupAudioAndSamplePlayback.field_a = SceneryObject.openGameplayResourceArchive(1, 3);
        DequeWidgetContainer.field_C = SceneryObject.openGameplayResourceArchive(1, 4);
        IsaacGenerator.field_h = SceneryObject.openGameplayResourceArchive(1, 5);
        InvalidFieldStatusAndEffectRendering.field_h = SceneryObject.openGameplayResourceArchive(1, 6);
        MissionMusicFader.field_t = SceneryObject.openGameplayResourceArchive(1, 12);
        RegistrationAgreementPane.field_J = SceneryObject.openGameplayResourceArchive(1, 8);
        if (MissionSelectAndCp1252Support.field_c == 0) {
          AsyncUrlDownload.initializeMenuOptionLabels((byte) 118);
        }
        if (ResizableModalDialog.field_S <= 0) {
          ArchiveRequest.setMembershipUiArchives(IncomingGamePacketReader.field_a, 110, ResourceArchive.field_a);
        }
    }

    MenuWidgetNode() {
    }

    final static void updateAccountProgressScreen(boolean param0) {
        if (RememberedLoginMethod.field_c == 10) {
          LogoMesh.showAccountModeLoginDialog((byte) -64);
          RememberedLoginMethod.field_c = 11;
          LogoMeshDecoder.field_d = param0;
          return;
        }
        if (!ImageProducerRasterBuffer.isStartupAccountGateReady(0)) {
          LogoMesh.showAccountModeLoginDialog((byte) -64);
          RememberedLoginMethod.field_c = 11;
          LogoMeshDecoder.field_d = param0;
          return;
        }
        LogoMeshDecoder.field_d = param0;
    }

    final static void advanceStationaryEntityAnimation(GridPoint param0, byte param1, int param2, GridPoint param3) {
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        WorldEntity var6 = null;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          var6 = TextHotspotBounds.field_m[param2];
          if (var6.field_w == 5) {
            var6.field_p = var6.field_p + 1;
            if (var6.field_p >= 8) {
              var6.field_p = 0;
              var6.field_z = var6.field_z + 1;
            }
            if (var6.field_z > 2) {
              var6.switchToDeathSprite((byte) 74);
              BufferedRandomAccessFile.awardEntityScore(3, var6);
            }
          } else {
            if (var6.field_I <= 0) {
              var6.field_z = 0;
              var6.field_w = 5;
              var6.onEntityDestroyed((byte) -49);
            } else {
              var6.field_p = var6.field_p + 2;
              if (var6.field_p >= var6.field_C) {
                var6.field_z = var6.field_z + 1;
                var6.field_p = 0;
              }
            }
          }
          if (param1 >= 42) {
            return;
          }
          field_u = (RgbSprite[]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("cf.V(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    static {
        field_r = "Waiting for fonts";
        field_s = 0;
    }
}
