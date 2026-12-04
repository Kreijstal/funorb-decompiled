/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static int[] field_d;
    static String field_b;
    static String field_f;
    static String field_e;
    static String field_c;
    static String field_a;

    final static boolean canMessagePrivateChatRecipient(byte param0) {
        if (param0 != 127) {
          field_a = (String) null;
        }
        return TileTextureFilter.isOnlineFriendOrRoomPlayer((byte) -125, VerticalScrollbar.field_Nb, ToggleOptionWidget.field_Kb);
    }

    abstract byte[] getBytes(int param0);

    final static void setCurrentLevelResult(int param0, int param1, boolean param2) {
        if (!param2) {
          field_f = (String) null;
        }
        ChatPanelSetup.field_d = param1;
        GameKeyHandler.field_d = param0;
        LobbyAndRasterUtilities.field_d.sendTimeAttackCompletion(param0, -24066);
    }

    abstract void setBytes(byte[] param0, boolean param1);

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 != -1) {
          return;
        }
        field_a = null;
        field_f = null;
        field_c = null;
        field_d = null;
        field_b = null;
    }

    final static void drawRasterToCanvas(int param0, byte param1, java.awt.Canvas param2, int param3) {
        java.awt.Graphics var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        try {
          try {
            var4 = param2.getGraphics();
            if (param1 >= -2) {
              field_d = (int[]) null;
            }
            TextLayout.field_g.drawImage(var4, param3, 15698, param0);
            var4.dispose();
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param2.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("dh.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void postLocalChatMessage(byte param0, String param1, int param2, String param3, int param4, String param5) {
        ChatMessage var6 = null;
        try {
          if (param0 >= -3) {
            field_a = (String) null;
          }
          var6 = new ChatMessage(param2, param5, param4, param3, param1);
          ChatHistoryAndClientUi.appendBoundedChatHistory(var6, 640);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "dh.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static int pollAccountLoginProtocol(int param0, boolean param1, String param2, String param3, int param4, boolean param5) {
        try {
          int stackIn_5_0 = 0;
          int stackIn_31_0 = 0;
          boolean stackIn_41_0 = false;
          boolean stackIn_46_0 = false;
          boolean stackIn_49_0 = false;
          boolean stackIn_52_0 = false;
          int stackIn_81_0 = 0;
          int stackIn_93_0 = 0;
          int stackIn_95_0 = 0;
          int stackIn_104_0 = 0;
          int stackIn_106_0 = 0;
          RuntimeException stackIn_109_0 = null;
          StringBuilder stackIn_109_1 = null;
          String stackIn_110_2 = null;
          StringBuilder stackIn_112_1 = null;
          String stackIn_113_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          java.awt.Canvas var10 = null;
          String var11 = null;
          CharSequence var12 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = Vertigo2.field_L ? 1 : 0;
          try {
            if (null == WeightedObjectCache.field_k &&
              !DisplayNameAndLobbySupport.pollGameConnectionRequest((byte) 13, param5)) {
              stackIn_5_0 = -1;
              return stackIn_5_0;
            }
            if (RasterStateSnapshot.field_w == ProxyAuthenticationRequiredException.field_d) {
              if (param5) {
                var11 = (String) null;
                EmailLocalPartValidation.field_y = StripePatternTextureFilter.createLoginCredentials(param2, (String) null, (byte) -7, false, ChatMessage.field_p);
              } else {
                EmailLocalPartValidation.field_y = ContextMenuWidget.createLoginCredentialsFromText(false, param2, param0 ^ -24430, param3);
              }
              LobbyRoom.field_Wb.position = 0;
              LobbyRoom.field_Wb.writeByte(14, -47);
              LobbyRoom.field_Wb.writeByte(EmailLocalPartValidation.field_y.getLoginRequestType((byte) -83).field_b, param0 ^ 24323);
              HorizontalGradientTextureFilter.flushGamePacketsAndSendKeepalive(72, -1);
              ProxyAuthenticationRequiredException.field_d = CampaignScoreSubmission.field_D;
            }
            if (ProxyAuthenticationRequiredException.field_d == CampaignScoreSubmission.field_D &&
              AccountNameLoginRequest.pollGamePacketBytes(1, (byte) -104)) {
              var6_int = SoundCache.field_f.readUnsignedByte(-11);
              SoundCache.field_f.position = 0;
              if (var6_int != 0) {
                SpriteSheetDecoder.field_f = var6_int;
                LobbyLayoutAndPacketState.field_b = -1;
                ProxyAuthenticationRequiredException.field_d = AudioAndDisplayState.field_f;
              } else {
                ProxyAuthenticationRequiredException.field_d = BezierTexturePrimitive.field_l;
              }
            }
            if (BezierTexturePrimitive.field_l == ProxyAuthenticationRequiredException.field_d &&
              AccountNameLoginRequest.pollGamePacketBytes(8, (byte) -104)) {
              CellularNoiseTextureFilter.field_F = SoundCache.field_f.readLong(-31016);
              SoundCache.field_f.position = 0;
              LoginPacketAndMeshSupport.writeGameLoginRequest(param5, param1, (byte) 101, param4, EmailLocalPartValidation.field_y);
              ProxyAuthenticationRequiredException.field_d = PacketDelayAndLobbyResources.field_c;
            }
            boolean decompiledFrameRemainder0 = true;
            if (PacketDelayAndLobbyResources.field_c == ProxyAuthenticationRequiredException.field_d &&
              AccountNameLoginRequest.pollGamePacketBytes(1, (byte) -104)) {
              var6_intLifetime1 = SoundCache.field_f.readUnsignedByte(-11);
              SpriteSheetDecoder.field_f = var6_intLifetime1;
              SoundCache.field_f.position = 0;
              CharacterAnimationSequence.field_g = null;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (var6_intLifetime1 != 8) {
                  LobbyLayoutAndPacketState.field_b = -1;
                  ProxyAuthenticationRequiredException.field_d = AudioAndDisplayState.field_f;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  TileTextureFilter.closeGameServiceSocket((byte) -11);
                  LobbyAndLoginResources.field_d = false;
                  stackIn_31_0 = var6_intLifetime1;
                  return stackIn_31_0;
                }
              }
              if (decompiledFrameRemainder0) {
                ProxyAuthenticationRequiredException.field_d = Vertigo2.field_E;
                LobbyLayoutAndPacketState.field_b = -1;
              }
            }
            if (ProxyAuthenticationRequiredException.field_d == Vertigo2.field_E &&
              AccountResponseAndPendingRequests.pollVariableLengthGamePacket((byte) -126)) {
              ChatMessage.field_p = SoundCache.field_f.readLong(-31016);
              CrossPatternTextureFilter.field_A = param2;
              HashNoiseTextureFilter.field_z = SoundCache.field_f.readUnsignedByte(-11);
              LobbyRoom.field_oc = SoundCache.field_f.readUnsignedByte(param0 - 24440);
              QuickChatPhraseDefinition.field_y = SoundCache.field_f.readUnsignedShort((byte) -11);
              var6 = SoundCache.field_f.readNullableString(param0 - 24553);
              var7 = SoundCache.field_f.readUnsignedByte(-11);
              if (0 != (var7 & 1)) {
                FaceNormal.storeLoginRandomData(param0 ^ 24429);
              }
              stackIn_41_0 = ((var7 & 16) != 0);
              WeightedObjectCache.field_i = stackIn_41_0;
              if (!param5) {
                stackIn_46_0 = ((var7 & 8) != 0);
                MusicPatchNode.field_r = stackIn_46_0;
                stackIn_49_0 = ((var7 & 4) != 0);
                BirthDateValidator.field_m = stackIn_49_0;
                stackIn_52_0 = ((2 & var7) != 0);
                AudioAndDisplayState.field_b = stackIn_52_0;
                if (MusicPatchNode.field_r) {
                  AudioAndDisplayState.field_b = true;
                }
              }
              if (IrregularBrickTextureFilter.field_G) {
                SoundCache.field_f.readUnsignedByte(param0 - 24440);
                SoundCache.field_f.readUnsignedByte(-11);
                SoundCache.field_f.readInt(true);
                RadialSelectorWidget.field_H = SoundCache.field_f.readUnsignedShort((byte) -11);
                SectorCacheStore.field_d = new byte[RadialSelectorWidget.field_H];
                for (var8 = 0; var8 < RadialSelectorWidget.field_H; var8++) {
                  SectorCacheStore.field_d[var8] = SoundCache.field_f.readSignedByte(96);
                }
              }
              ValidationStatusWidget.field_V = SoundCache.field_f.readString(128);
              var12 = (CharSequence) ((Object) ValidationStatusWidget.field_V);
              Vertigo2.field_F = PlayerNameAndMenuSupport.normalizePlayerName(var12, 320);
              PlayerNameAndMenuSupport.field_b = SoundCache.field_f.readUnsignedByte(-11);
              ProxyAuthenticationRequiredException.field_d = LinearRemapTextureFilter.field_I;
              if (EmailLocalPartValidation.field_y.getLoginRequestType((byte) -83) == LobbyTabLayout.field_e) {
                IntrusiveNode.field_j.rememberLoginMethod(LoginPanel.getActiveApplet((byte) -93), (byte) -121);
              } else {
                if (EmailLocalPartValidation.field_y.getLoginRequestType((byte) -83) == MatchingFieldValidator.field_n) {
                  FixedCapacityNodeCache.field_i.rememberLoginMethod(LoginPanel.getActiveApplet((byte) 116), (byte) -99);
                }
              }
              LobbyAndLoginResources.field_d = false;
              if (var6 != null) {
                PendingIntegerArrayRequest.writeAppletSettingsCookie(var6, -1, LoginPanel.getActiveApplet((byte) -67));
              }
              if (QuickChatPhraseDefinition.field_y <= 0 &&
                !BirthDateValidator.field_m) {
                try {
                  JavaScriptBridge.callWithoutArguments(LoginPanel.getActiveApplet((byte) 127), false, "unzap");
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments((byte) -63, "zap", LoginPanel.getActiveApplet((byte) -117), new Object[]{ClampTextureFilter.decodeBase37DisplayName(0, ChatMessage.field_p)});
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (0 < QuickChatPhraseDefinition.field_y) {
                EllipseTexturePrimitive.field_i = true;
              }
              LobbyRoom.field_Wb.setCipherSeed(ProceduralTextureGraph.field_u, 124);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                ProceduralTextureGraph.field_u[var8Lifetime1] = ProceduralTextureGraph.field_u[var8Lifetime1] + 50;
              }
              SoundCache.field_f.setCipherSeed(ProceduralTextureGraph.field_u, 61);
              stackIn_81_0 = SpriteSheetDecoder.field_f;
              return stackIn_81_0;
            }
            if (param0 != 24429) {
              var10 = (java.awt.Canvas) null;
              ByteStorage.drawRasterToCanvas(-113, (byte) 112, (java.awt.Canvas) null, 37);
            }
            if (ProxyAuthenticationRequiredException.field_d == AudioAndDisplayState.field_f &&
              AccountResponseAndPendingRequests.pollVariableLengthGamePacket((byte) 103)) {
              TileTextureFilter.closeGameServiceSocket((byte) 119);
              if (7 == SpriteSheetDecoder.field_f &&
                !LobbyAndLoginResources.field_d) {
                LobbyAndLoginResources.field_d = true;
                stackIn_95_0 = -1;
                return stackIn_95_0;
              }
              if (7 == SpriteSheetDecoder.field_f) {
                SpriteSheetDecoder.field_f = 3;
              }
              IconLabelWidget.field_Kb = SoundCache.field_f.readString(128);
              LobbyAndLoginResources.field_d = false;
              stackIn_93_0 = SpriteSheetDecoder.field_f;
              return stackIn_93_0;
            }
            if (WeightedObjectCache.field_k == null) {
              if (LobbyAndLoginResources.field_d) {
                if (30000L < DraggableWidgetContainer.getElapsedConnectionMillis(false)) {
                  IconLabelWidget.field_Kb = ChatPacketAndOverlaySupport.field_m;
                } else {
                  IconLabelWidget.field_Kb = BirthDateValidationStatus.field_c;
                }
                LobbyAndLoginResources.field_d = false;
                stackIn_104_0 = 3;
                return stackIn_104_0;
              }
              var6_intLifetime2 = DisplayMode.field_d;
              DisplayMode.field_d = DisplayNameSelectionPanel.field_P;
              DisplayNameSelectionPanel.field_P = var6_intLifetime2;
              LobbyAndLoginResources.field_d = true;
            }
            stackIn_106_0 = -1;
            return stackIn_106_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_109_0 = var6_ref;
            stackIn_109_1 = new StringBuilder().append("dh.H(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_110_2 = "null";
            } else {
              stackIn_110_2 = "{...}";
            }
            stackIn_112_1 = ((StringBuilder) (Object) stackIn_109_1).append(stackIn_110_2).append(',');
            if (param3 == null) {
              stackIn_113_2 = "null";
            } else {
              stackIn_113_2 = "{...}";
            }
            throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_109_0), ((StringBuilder) (Object) stackIn_112_1).append(stackIn_113_2).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_d = new int[8192];
        field_c = "Account created successfully!";
        field_f = "Unpacking animations";
        field_a = "Player";
        field_e = "coop complete";
        field_b = "Single-player game";
    }
}
