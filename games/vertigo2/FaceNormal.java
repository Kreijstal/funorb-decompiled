/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FaceNormal {
    static QuickChatParameterType field_f;
    int field_d;
    int field_c;
    int field_a;
    static String field_b;
    static String field_e;

    final static int alignLengthToEightBytes(int param0, int param1) {
        int var2 = 0;
        if ((7 & param0) != 0) {
          var2 = -(param0 & 7) + 8;
        }
        int var3 = param0 + var2;
        if (param1 == -25349) {
          return var3;
        }
        field_f = (QuickChatParameterType) null;
        return var3;
    }

    final static void storeLoginRandomData(int param0) {
        try {
          Exception var1 = null;
          Throwable decompiledCaughtException = null;
          if (null != PlayerContextMenuResources.field_d) {
            try {
              PlayerContextMenuResources.field_d.seek(-23669, 0L);
              PlayerContextMenuResources.field_d.write(param0 ^ 0, 24, SoundCache.field_f.position, SoundCache.field_f.payload);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              if (param0 == 0) {
                SoundCache.field_f.position = SoundCache.field_f.position + 24;
                return;
              }
              FaceNormal.switchActiveGameScreen(11);
              SoundCache.field_f.position = SoundCache.field_f.position + 24;
              return;
            }
          }
          if (param0 != 0) {
            FaceNormal.switchActiveGameScreen(11);
          }
          SoundCache.field_f.position = SoundCache.field_f.position + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void consumeQueuedResponseAcknowledgement(boolean param0) {
        EmailLocalPartValidation var1 = (EmailLocalPartValidation) (ConstantColorTextureFilter.field_z.beginBackward((byte) 100));
        if (var1 == null) {
          TileTextureFilter.closeGameServiceSocket((byte) 85);
          return;
        }
        BitPacketBuffer var2 = SoundCache.field_f;
        var2.readInt(true);
        var2.readInt(!param0 ? true : false);
        var2.readInt(true);
        var2.readInt(!param0 ? true : false);
        if (!param0) {
          var1.unlink(2);
          return;
        }
        field_b = (String) null;
        var1.unlink(2);
    }

    final static void resetChatToPublicChannel(byte param0) {
        if (param0 != -10) {
          return;
        }
        TextureMaterialProperties.field_g = 0;
        CrossPatternTextureFilter.refreshChatConversationMode(param0 - 14819);
    }

    final static void switchActiveGameScreen(int param0) {
        int stackIn_10_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_33_0 = 0;
        int stackIn_37_0 = 0;
        int stackIn_61_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_98_0 = 0;
        int stackIn_102_0 = 0;
        int stackIn_120_0 = 0;
        int stackIn_135_0 = 0;
        int var1;
        int var2;
        int var3;
        var3 = Vertigo2.field_L ? 1 : 0;
        if (SpriteSheetDecoder.field_b == LevelRenderer.field_n) {
          return;
        }
        if (MusicPatch.hasSelectedMenuIndex(SpriteSheetDecoder.field_b, (byte) -94)) {
          StatusMessageDialogSupport.field_y[SpriteSheetDecoder.field_b].clearLeaderboardDataOnLeave(20);
          SectorCacheStore.field_g = SpriteSheetDecoder.field_d;
          HighscoreSummaryRow.field_c = 0;
          SpriteSheetDecoder.field_b = LevelRenderer.field_n;
          if (SpriteSheetDecoder.field_b == -1) {
            var1 = 0;
            var2 = 0;
            if (null != LobbyAndRasterUtilities.field_d) {
              var1 = LobbyAndRasterUtilities.field_d.field_D.getLevelIndex(-6133);
              stackIn_14_0 = (1 != LobbyAndRasterUtilities.field_d.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
              var2 = stackIn_14_0;
            } else {
              if (null != AccountCreationResultPanel.field_pb) {
                var1 = AccountCreationResultPanel.field_pb.field_D.getLevelIndex(-6133);
                stackIn_10_0 = (1 != AccountCreationResultPanel.field_pb.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
                var2 = stackIn_10_0;
              }
            }
            if (var2 != 0) {
              MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) 117, WeaveTextureFilter.field_B[var1 % WeaveTextureFilter.field_B.length], false, 12);
            }
          } else {
            if (1 == SpriteSheetDecoder.field_b) {
              var1 = 0;
              var2 = 0;
              if (null != LobbyAndRasterUtilities.field_d) {
                var1 = LobbyAndRasterUtilities.field_d.field_D.getLevelIndex(-6133);
                stackIn_37_0 = (1 != LobbyAndRasterUtilities.field_d.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
                var2 = stackIn_37_0;
              } else {
                if (null != AccountCreationResultPanel.field_pb) {
                  var1 = AccountCreationResultPanel.field_pb.field_D.getLevelIndex(-6133);
                  stackIn_33_0 = (1 != AccountCreationResultPanel.field_pb.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
                  var2 = stackIn_33_0;
                }
              }
              if (var2 != 0) {
                MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) 117, WeaveTextureFilter.field_B[var1 % WeaveTextureFilter.field_B.length], false, 12);
              }
            } else {
              if (2 != SpriteSheetDecoder.field_b &&
                SpriteSheetDecoder.field_b != 22 &&
                3 != SpriteSheetDecoder.field_b &&
                SpriteSheetDecoder.field_b != 4 &&
                SpriteSheetDecoder.field_b != 18) {
                MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) -128, ControlGuideIconResources.field_d, true, 12);
              } else {
                var1 = 0;
                var2 = 0;
                if (null != LobbyAndRasterUtilities.field_d) {
                  var1 = LobbyAndRasterUtilities.field_d.field_D.getLevelIndex(-6133);
                  stackIn_65_0 = (1 != LobbyAndRasterUtilities.field_d.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
                  var2 = stackIn_65_0;
                } else {
                  if (null != AccountCreationResultPanel.field_pb) {
                    var1 = AccountCreationResultPanel.field_pb.field_D.getLevelIndex(-6133);
                    stackIn_61_0 = (1 != AccountCreationResultPanel.field_pb.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
                    var2 = stackIn_61_0;
                  }
                }
                if (var2 != 0) {
                  MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) 117, WeaveTextureFilter.field_B[var1 % WeaveTextureFilter.field_B.length], false, 12);
                }
              }
            }
          }
          if (AnimatedMenuBackdrop.field_c) {
            LobbyAndRasterUtilities.field_d = null;
            AnimatedMenuBackdrop.field_c = false;
            AccountCreationResultPanel.field_pb = null;
          }
          if (param0 != 7) {
            FaceNormal.resetChatToPublicChannel((byte) 107);
          }
          if (SectorCacheStore.field_f) {
            IncomingGamePacketReader.field_n = null;
            AnimationSkeleton.field_y = null;
            LobbyRoom.field_Xb = null;
            ProgressDialog.field_eb.clear(0);
            TextFieldStyle.field_z = 0;
            TextureDrawingPrimitive.field_e = 0;
            DiskCacheWorker.field_l = 0;
            WidgetWrapper.field_D.clear(0);
            SectorCacheStore.field_f = false;
          }
        } else {
          SectorCacheStore.field_g = SpriteSheetDecoder.field_d;
          HighscoreSummaryRow.field_c = 0;
          SpriteSheetDecoder.field_b = LevelRenderer.field_n;
          if (SpriteSheetDecoder.field_b != -1 &&
            1 != SpriteSheetDecoder.field_b &&
            2 != SpriteSheetDecoder.field_b &&
            SpriteSheetDecoder.field_b != 22 &&
            3 != SpriteSheetDecoder.field_b &&
            SpriteSheetDecoder.field_b != 4) {
            if (SpriteSheetDecoder.field_b == 18) {
              var1 = 0;
              var2 = 0;
              if (null != LobbyAndRasterUtilities.field_d) {
                var1 = LobbyAndRasterUtilities.field_d.field_D.getLevelIndex(-6133);
                stackIn_102_0 = (1 != LobbyAndRasterUtilities.field_d.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
                var2 = stackIn_102_0;
              } else {
                if (null != AccountCreationResultPanel.field_pb) {
                  var1 = AccountCreationResultPanel.field_pb.field_D.getLevelIndex(-6133);
                  stackIn_98_0 = (1 != AccountCreationResultPanel.field_pb.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
                  var2 = stackIn_98_0;
                }
              }
              if (var2 != 0) {
                MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) 117, WeaveTextureFilter.field_B[var1 % WeaveTextureFilter.field_B.length], false, 12);
              }
              if (AnimatedMenuBackdrop.field_c) {
                LobbyAndRasterUtilities.field_d = null;
                AnimatedMenuBackdrop.field_c = false;
                AccountCreationResultPanel.field_pb = null;
              }
              if (param0 != 7) {
                FaceNormal.resetChatToPublicChannel((byte) 107);
              }
              if (SectorCacheStore.field_f) {
                IncomingGamePacketReader.field_n = null;
                AnimationSkeleton.field_y = null;
                LobbyRoom.field_Xb = null;
                ProgressDialog.field_eb.clear(0);
                TextFieldStyle.field_z = 0;
                TextureDrawingPrimitive.field_e = 0;
                DiskCacheWorker.field_l = 0;
                WidgetWrapper.field_D.clear(0);
                SectorCacheStore.field_f = false;
              }
              if (AccountCreationSupport.field_g) {
                RasterSpanAndClientResources.dismissTransientChatMenus((byte) -107);
                GzipDecompressor.clearMultiplayerSessionUi(false);
                LobbyConnectionState.clearLobbySessionState((byte) -22);
                AccountCreationSupport.field_g = false;
              }
              return;
            }
            MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) -128, ControlGuideIconResources.field_d, true, 12);
            if (AnimatedMenuBackdrop.field_c) {
              LobbyAndRasterUtilities.field_d = null;
              AnimatedMenuBackdrop.field_c = false;
              AccountCreationResultPanel.field_pb = null;
            }
            if (param0 != 7) {
              FaceNormal.resetChatToPublicChannel((byte) 107);
              if (SectorCacheStore.field_f) {
                IncomingGamePacketReader.field_n = null;
                AnimationSkeleton.field_y = null;
                LobbyRoom.field_Xb = null;
                ProgressDialog.field_eb.clear(0);
                TextFieldStyle.field_z = 0;
                TextureDrawingPrimitive.field_e = 0;
                DiskCacheWorker.field_l = 0;
                WidgetWrapper.field_D.clear(0);
                SectorCacheStore.field_f = false;
              }
            } else {
              if (!SectorCacheStore.field_f) {
                if (!AccountCreationSupport.field_g) {
                  return;
                }
                RasterSpanAndClientResources.dismissTransientChatMenus((byte) -107);
                GzipDecompressor.clearMultiplayerSessionUi(false);
                LobbyConnectionState.clearLobbySessionState((byte) -22);
                AccountCreationSupport.field_g = false;
                return;
              }
              IncomingGamePacketReader.field_n = null;
              AnimationSkeleton.field_y = null;
              LobbyRoom.field_Xb = null;
              ProgressDialog.field_eb.clear(0);
              TextFieldStyle.field_z = 0;
              TextureDrawingPrimitive.field_e = 0;
              DiskCacheWorker.field_l = 0;
              WidgetWrapper.field_D.clear(0);
              SectorCacheStore.field_f = false;
            }
            if (AccountCreationSupport.field_g) {
              RasterSpanAndClientResources.dismissTransientChatMenus((byte) -107);
              GzipDecompressor.clearMultiplayerSessionUi(false);
              LobbyConnectionState.clearLobbySessionState((byte) -22);
              AccountCreationSupport.field_g = false;
            }
            return;
          }
          var1 = 0;
          var2 = 0;
          if (null != LobbyAndRasterUtilities.field_d) {
            var1 = LobbyAndRasterUtilities.field_d.field_D.getLevelIndex(-6133);
            stackIn_135_0 = (1 != LobbyAndRasterUtilities.field_d.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
            var2 = stackIn_135_0;
          } else {
            if (null != AccountCreationResultPanel.field_pb) {
              var1 = AccountCreationResultPanel.field_pb.field_D.getLevelIndex(-6133);
              stackIn_120_0 = (1 != AccountCreationResultPanel.field_pb.field_D.field_r.getSimulationPhase(9979)) ? 0 : 1;
              var2 = stackIn_120_0;
              if (var2 != 0) {
                MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) 117, WeaveTextureFilter.field_B[var1 % WeaveTextureFilter.field_B.length], false, 12);
              }
              if (AnimatedMenuBackdrop.field_c) {
                LobbyAndRasterUtilities.field_d = null;
                AnimatedMenuBackdrop.field_c = false;
                AccountCreationResultPanel.field_pb = null;
              }
              if (param0 != 7) {
                FaceNormal.resetChatToPublicChannel((byte) 107);
              }
              if (SectorCacheStore.field_f) {
                IncomingGamePacketReader.field_n = null;
                AnimationSkeleton.field_y = null;
                LobbyRoom.field_Xb = null;
                ProgressDialog.field_eb.clear(0);
                TextFieldStyle.field_z = 0;
                TextureDrawingPrimitive.field_e = 0;
                DiskCacheWorker.field_l = 0;
                WidgetWrapper.field_D.clear(0);
                SectorCacheStore.field_f = false;
              }
              if (AccountCreationSupport.field_g) {
                RasterSpanAndClientResources.dismissTransientChatMenus((byte) -107);
                GzipDecompressor.clearMultiplayerSessionUi(false);
                LobbyConnectionState.clearLobbySessionState((byte) -22);
                AccountCreationSupport.field_g = false;
              }
              return;
            }
          }
          if (var2 != 0) {
            MidiPcmStream.queueClientMidiTrackSwitch(false, 12, (byte) 117, WeaveTextureFilter.field_B[var1 % WeaveTextureFilter.field_B.length], false, 12);
            if (AnimatedMenuBackdrop.field_c) {
              LobbyAndRasterUtilities.field_d = null;
              AnimatedMenuBackdrop.field_c = false;
              AccountCreationResultPanel.field_pb = null;
            }
            if (param0 != 7) {
              FaceNormal.resetChatToPublicChannel((byte) 107);
            }
            if (SectorCacheStore.field_f) {
              IncomingGamePacketReader.field_n = null;
              AnimationSkeleton.field_y = null;
              LobbyRoom.field_Xb = null;
              ProgressDialog.field_eb.clear(0);
              TextFieldStyle.field_z = 0;
              TextureDrawingPrimitive.field_e = 0;
              DiskCacheWorker.field_l = 0;
              WidgetWrapper.field_D.clear(0);
              SectorCacheStore.field_f = false;
            }
          } else {
            if (AnimatedMenuBackdrop.field_c) {
              LobbyAndRasterUtilities.field_d = null;
              AnimatedMenuBackdrop.field_c = false;
              AccountCreationResultPanel.field_pb = null;
            }
            if (param0 == 7) {
              if (SectorCacheStore.field_f) {
                IncomingGamePacketReader.field_n = null;
                AnimationSkeleton.field_y = null;
                LobbyRoom.field_Xb = null;
                ProgressDialog.field_eb.clear(0);
                TextFieldStyle.field_z = 0;
                TextureDrawingPrimitive.field_e = 0;
                DiskCacheWorker.field_l = 0;
                WidgetWrapper.field_D.clear(0);
                SectorCacheStore.field_f = false;
              }
              if (!AccountCreationSupport.field_g) {
                return;
              }
              RasterSpanAndClientResources.dismissTransientChatMenus((byte) -107);
              GzipDecompressor.clearMultiplayerSessionUi(false);
              LobbyConnectionState.clearLobbySessionState((byte) -22);
              AccountCreationSupport.field_g = false;
              return;
            }
            FaceNormal.resetChatToPublicChannel((byte) 107);
            if (!SectorCacheStore.field_f) {
              if (!AccountCreationSupport.field_g) {
                return;
              }
              RasterSpanAndClientResources.dismissTransientChatMenus((byte) -107);
              GzipDecompressor.clearMultiplayerSessionUi(false);
              LobbyConnectionState.clearLobbySessionState((byte) -22);
              AccountCreationSupport.field_g = false;
              return;
            }
            IncomingGamePacketReader.field_n = null;
            AnimationSkeleton.field_y = null;
            LobbyRoom.field_Xb = null;
            ProgressDialog.field_eb.clear(0);
            TextFieldStyle.field_z = 0;
            TextureDrawingPrimitive.field_e = 0;
            DiskCacheWorker.field_l = 0;
            WidgetWrapper.field_D.clear(0);
            SectorCacheStore.field_f = false;
          }
        }
        if (AccountCreationSupport.field_g) {
          RasterSpanAndClientResources.dismissTransientChatMenus((byte) -107);
          GzipDecompressor.clearMultiplayerSessionUi(false);
          LobbyConnectionState.clearLobbySessionState((byte) -22);
          AccountCreationSupport.field_g = false;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_f = null;
        if (param0) {
          field_e = (String) null;
          field_e = null;
          return;
        }
        field_e = null;
    }

    static {
        field_f = new QuickChatParameterType(0, 2, 2, 1);
        field_e = "You are invited to <%0>'s game.";
        field_b = "Seriously offensive language";
    }
}
