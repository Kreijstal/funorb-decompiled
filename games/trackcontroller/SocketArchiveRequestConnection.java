/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SocketArchiveRequestConnection extends ArchiveRequestConnection {
    static int field_m;
    private BufferedSocket field_q;
    static CrossfadingMidiPcmStream field_n;
    static Sprite[][] avatarSprites;
    static int field_o;

    final static PcmSoundEffectVolumeEntry playSoundEffect(PcmSample param0, int param1, byte param2) {
        RuntimeException var3 = null;
        PcmSoundEffectVolumeEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 > -108) {
            SocketArchiveRequestConnection.setSoundEffectsVolume(79, (byte) -19);
          }
          stackIn_3_0 = QuickChatMenuResources.registerSoundEffectStream(-31085, PcmSampleStream.createForPlaybackRate(param0, 100, param1));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("da.K(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void close(byte param0) {
        if (this.field_q != null) {
          this.field_q.close(param0 ^ 16777114);
        }
        if (param0 != 101) {
          SocketArchiveRequestConnection.setSoundEffectsVolume(-15, (byte) 51);
        }
    }

    final static int pollGameLogin(boolean param0, boolean param1, String param2, String param3, int param4, int param5) {
        try {
          int stackIn_6_0 = 0;
          int stackIn_9_0 = 0;
          int stackIn_35_0 = 0;
          boolean stackIn_47_0 = false;
          boolean stackIn_50_0 = false;
          int stackIn_79_0 = 0;
          int stackIn_85_0 = 0;
          int stackIn_90_0 = 0;
          int stackIn_97_0 = 0;
          int stackIn_100_0 = 0;
          RuntimeException stackIn_103_0 = null;
          StringBuilder stackIn_103_1 = null;
          String stackIn_104_2 = null;
          StringBuilder stackIn_106_1 = null;
          String stackIn_107_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          CharSequence var11 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = TrackController.field_F ? 1 : 0;
          try {
            if (CanvasInputAndProgressSupport.field_i == null &&
              !WhirlpoolDigest.pollGameConnectionRequest(param1, (byte) 104)) {
              stackIn_6_0 = -1;
              return stackIn_6_0;
            }
            if (param4 <= 67) {
              stackIn_9_0 = 76;
              return stackIn_9_0;
            }
            if (SoundCache.field_a == RankingResponseHandler.field_a) {
              if (param1) {
                var10 = (String) null;
                AccountNameAvailabilityValidator.field_o = AccountIdentifierAndResourceSupport.createLoginCredentials(ClientException.field_e, param3, false, (String) null, (byte) -119);
              } else {
                AccountNameAvailabilityValidator.field_o = LoginPanel.createLoginCredentialsFromText(20, false, param3, param2);
              }
              LevelView.field_C.position = 0;
              LevelView.field_C.writeByte(14, (byte) -72);
              LevelView.field_C.writeByte(AccountNameAvailabilityValidator.field_o.getCredentialKind(false).field_b, (byte) -100);
              MovingBlock.flushPendingGamePackets(-1, -1);
              SoundCache.field_a = ArchiveLoadingStage.field_d;
            }
            if (SoundCache.field_a == ArchiveLoadingStage.field_d &&
              DiskArchiveStore.readPendingGameSocketBytes(1, false)) {
              var6_int = HyperlinkRenderer.field_a.readUnsignedByte(16383);
              if (var6_int == 0) {
                SoundCache.field_a = LoginAndAchievementPackets.field_e;
              } else {
                ConfirmedEmailAvailabilityValidator.field_o = -1;
                InboundPacketAndTextSupport.field_c = var6_int;
                SoundCache.field_a = CrossMarkCheckboxRenderer.field_j;
              }
              HyperlinkRenderer.field_a.position = 0;
            }
            if (SoundCache.field_a == LoginAndAchievementPackets.field_e &&
              DiskArchiveStore.readPendingGameSocketBytes(8, false)) {
              MouseWheelInput.field_d = HyperlinkRenderer.field_a.readLong((byte) 110);
              HyperlinkRenderer.field_a.position = 0;
              LoginAndAchievementPackets.writeLoginPacket(AccountNameAvailabilityValidator.field_o, param5, param1, -1, param0);
              SoundCache.field_a = AccountValidationAndDecoderState.field_b;
            }
            boolean decompiledFrameRemainder0 = true;
            if (AccountValidationAndDecoderState.field_b == SoundCache.field_a &&
              DiskArchiveStore.readPendingGameSocketBytes(1, false)) {
              var6_intLifetime1 = HyperlinkRenderer.field_a.readUnsignedByte(16383);
              GameKeyboardAndMusicState.field_a = null;
              InboundPacketAndTextSupport.field_c = var6_intLifetime1;
              HyperlinkRenderer.field_a.position = 0;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (8 != var6_intLifetime1) {
                  SoundCache.field_a = CrossMarkCheckboxRenderer.field_j;
                  ConfirmedEmailAvailabilityValidator.field_o = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  GameKeyHandler.closeGameSocket((byte) 124);
                  GameKeyboardAndMusicState.field_f = false;
                  stackIn_35_0 = var6_intLifetime1;
                  return stackIn_35_0;
                }
              }
              if (decompiledFrameRemainder0) {
                ConfirmedEmailAvailabilityValidator.field_o = -1;
                SoundCache.field_a = CrossfadingMidiPcmStream.field_C;
              }
            }
            if (SoundCache.field_a == CrossfadingMidiPcmStream.field_C &&
              ByteStorage.readIncomingPacketPayload(520)) {
              ClientException.field_e = HyperlinkRenderer.field_a.readLong((byte) 28);
              LevelGrid.field_j = HyperlinkRenderer.field_a.readUnsignedByte(16383);
              HyperlinkRenderer.field_a.readUnsignedByte(16383);
              SocketConnector.field_d = HyperlinkRenderer.field_a.readUnsignedShort((byte) -67);
              var6 = HyperlinkRenderer.field_a.readOptionalString(19016);
              var7 = HyperlinkRenderer.field_a.readUnsignedByte(16383);
              if ((1 & var7) != 0) {
                SpriteBackedWidgetStyle.persistSessionSeedBytes(8770);
              }
              if (!param1) {
                stackIn_47_0 = ((4 & var7) != 0);
                IndexedSpriteState.field_i = stackIn_47_0;
                stackIn_50_0 = ((8 & var7) != 0);
                TextHotspotBounds.field_o = stackIn_50_0;
                if (TextHotspotBounds.field_o) {
                }
              }
              if (FullscreenNoticeType.field_c) {
                HyperlinkRenderer.field_a.readUnsignedByte(16383);
                HyperlinkRenderer.field_a.readUnsignedByte(16383);
                HyperlinkRenderer.field_a.readInt((byte) 113);
                SliderWidgetRenderer.field_d = HyperlinkRenderer.field_a.readUnsignedShort((byte) -118);
                ProjectedVertexXCoordinates.field_a = new byte[SliderWidgetRenderer.field_d];
                for (var8 = 0; SliderWidgetRenderer.field_d > var8; var8++) {
                  ProjectedVertexXCoordinates.field_a[var8] = HyperlinkRenderer.field_a.readByte(-127);
                }
              }
              IntrusiveDequeCursor.field_a = HyperlinkRenderer.field_a.readString(0);
              var11 = (CharSequence) ((Object) IntrusiveDequeCursor.field_a);
              HighlightedTextWidgetRenderer.field_p = CanvasInputAndProgressSupport.normalizeAccountName(var11, -11133);
              IndexedSoundEffects.field_d = HyperlinkRenderer.field_a.readUnsignedByte(16383);
              SoundCache.field_a = PlayerNameAndScoreState.field_b;
              if (AccountNameAvailabilityValidator.field_o.getCredentialKind(false) != NameSuggestionsPanel.field_M) {
                if (AccountNameAvailabilityValidator.field_o.getCredentialKind(false) == DisplayMode.field_a) {
                  SpriteBackedWidgetStyle.field_f.rememberLoginMethod(CachedArchiveSource.getActiveApplet((byte) 77), -4);
                }
              } else {
                WidgetThemeAndTooltipStyle.field_o.rememberLoginMethod(CachedArchiveSource.getActiveApplet((byte) 77), -4);
              }
              GameKeyboardAndMusicState.field_f = false;
              if (var6 != null) {
                PendingProgressSubmission.writeAppletSettingsCookie(-19136, var6, CachedArchiveSource.getActiveApplet((byte) 77));
              }
              if (SocketConnector.field_d <= 0 &&
                !IndexedSpriteState.field_i) {
                try {
                  JavaScriptBridge.callWithoutArguments((byte) -128, "unzap", CachedArchiveSource.getActiveApplet((byte) 77));
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(CachedArchiveSource.getActiveApplet((byte) 77), new Object[]{IntrusiveDequeCursor.decodeBase37DisplayName(ClientException.field_e, (byte) 114)}, 7648, "zap");
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (SocketConnector.field_d > 0) {
                PackedTrackCellDirection.field_i = true;
              }
              LevelView.field_C.setCipherSeed((byte) -83, LeaderboardAndDisplayNameSupport.field_a);
              for (var8Lifetime1 = 0; 4 > var8Lifetime1; var8Lifetime1++) {
                LeaderboardAndDisplayNameSupport.field_a[var8Lifetime1] = LeaderboardAndDisplayNameSupport.field_a[var8Lifetime1] + 50;
              }
              HyperlinkRenderer.field_a.setCipherSeed((byte) -83, LeaderboardAndDisplayNameSupport.field_a);
              stackIn_79_0 = InboundPacketAndTextSupport.field_c;
              return stackIn_79_0;
            }
            if (SoundCache.field_a == CrossMarkCheckboxRenderer.field_j &&
              ByteStorage.readIncomingPacketPayload(520)) {
              GameKeyHandler.closeGameSocket((byte) 124);
              if (InboundPacketAndTextSupport.field_c == 7 &&
                !GameKeyboardAndMusicState.field_f) {
                GameKeyboardAndMusicState.field_f = true;
                stackIn_85_0 = -1;
                return stackIn_85_0;
              }
              if (InboundPacketAndTextSupport.field_c == 7) {
                InboundPacketAndTextSupport.field_c = 3;
              }
              TextHotspotBounds.field_t = HyperlinkRenderer.field_a.readString(0);
              GameKeyboardAndMusicState.field_f = false;
              stackIn_90_0 = InboundPacketAndTextSupport.field_c;
              return stackIn_90_0;
            }
            if (CanvasInputAndProgressSupport.field_i == null) {
              if (GameKeyboardAndMusicState.field_f) {
                if (SecondaryNodeHashTableWithCursor.getGameSocketIdleMillis(-21676) <= 30000L) {
                  TextHotspotBounds.field_t = PendingAchievementSubmission.field_m;
                } else {
                  TextHotspotBounds.field_t = PendingProgressQuery.field_j;
                }
                GameKeyboardAndMusicState.field_f = false;
                stackIn_97_0 = 3;
                return stackIn_97_0;
              }
              var6_intLifetime2 = ByteArrayPoolSupport.field_c;
              ByteArrayPoolSupport.field_c = CheckmarkCheckboxRenderer.field_c;
              CheckmarkCheckboxRenderer.field_c = var6_intLifetime2;
              GameKeyboardAndMusicState.field_f = true;
            }
            stackIn_100_0 = -1;
            return stackIn_100_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_103_0 = var6_ref;
            stackIn_103_1 = new StringBuilder().append("da.P(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_104_2 = "null";
            } else {
              stackIn_104_2 = "{...}";
            }
            stackIn_106_1 = ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',');
            if (param3 == null) {
              stackIn_107_2 = "null";
            } else {
              stackIn_107_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_103_0), ((StringBuilder) (Object) stackIn_106_1).append(stackIn_107_2).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void resetAfterValidationFailure(byte param0) {
        try {
          this.field_q.close(16777215);
        } catch (Exception exception) {
        }
        this.field_q = null;
        if (param0 <= 95) {
          field_m = 57;
        }
        this.field_b = -1;
        this.field_e = this.field_e + 1;
        this.field_i = (byte)(int)(1.0 + 255.0 * Math.random());
    }

    public static void clearStaticReferences(int param0) {
        field_n = null;
        avatarSprites = (Sprite[][]) null;
        if (param0 < 63) {
          avatarSprites = (Sprite[][]) null;
        }
    }

    private final void sendConnectionState(boolean param0, int param1) {
        try {
          IOException iOException = null;
          PacketBuffer stackIn_4_0 = null;
          int stackIn_5_1 = 0;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          if (null == this.field_q) {
            return;
          }
          try {
            this.field_g.position = 0;
            stackIn_4_0 = this.field_g;
            if (!param0) {
              stackIn_5_1 = 3;
            } else {
              stackIn_5_1 = 2;
            }
            ((PacketBuffer) (Object) stackIn_4_0).writeByte(stackIn_5_1, (byte) -127);
            this.field_g.writeLong40(2488, 0L);
            this.field_q.enqueueWrite(-103, this.field_g.payload, this.field_g.payload.length, param1);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            iOException = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_q.close(16777215);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var4 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_b = -2;
            this.field_e = this.field_e + 1;
            this.field_q = null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void setSoundEffectsVolume(int param0, byte param1) {
        PcmSoundEffectVolumeEntry var2 = null;
        int var3 = 0;
        boolean stackIn_13_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        PcmSoundEffectVolumeEntry var2Lifetime1;
        var3 = TrackController.field_F ? 1 : 0;
        try {
          CanvasAndMusicOutput.field_d = param0;
          var2 = (PcmSoundEffectVolumeEntry) (LoginCredentials.field_a.first(2));
          if (param1 != -74) {
            avatarSprites = (Sprite[][]) null;
          }
          while (var2 != null) {
            if (var2.field_k.isLinked(10000536)) {
              var2.field_j.setVolume(128 + var2.field_m * CanvasAndMusicOutput.field_d >> 8);
            } else {
              var2.unlink(-76);
            }
            var2 = (PcmSoundEffectVolumeEntry) (LoginCredentials.field_a.next(param1 ^ -68));
          }
          if (OverlayAndSoundEffectState.field_c != null) {
            var2Lifetime1 = (PcmSoundEffectVolumeEntry) (OverlayAndSoundEffectState.field_c.first(2));
            while (var2Lifetime1 != null) {
              stackIn_13_0 = var2Lifetime1.field_k.isLinked(param1 ^ -10000594);
              if (!stackIn_13_0) {
                var2Lifetime1.unlink(-33);
              } else {
                var2Lifetime1.field_j.setVolume(128 + CanvasAndMusicOutput.field_d * var2Lifetime1.field_m >> 8);
              }
              var2Lifetime1 = (PcmSoundEffectVolumeEntry) (OverlayAndSoundEffectState.field_c.next(10));
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var2_ref), "da.L(" + param0 + ',' + param1 + ')');
        }
    }

    public SocketArchiveRequestConnection() {
    }

    private final void sendProtocolSetup(byte param0) {
        try {
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          Exception var3 = null;
          if (this.field_q == null) {
            return;
          }
          try {
            this.field_g.position = 0;
            this.field_g.writeByte(6, (byte) -59);
            this.field_g.writeMedium((byte) -38, 3);
            this.field_g.writeShort(0, (byte) -118);
            this.field_q.enqueueWrite(-102, this.field_g.payload, this.field_g.payload.length, 0);
            if (param0 >= -5) {
              avatarSprites = (Sprite[][]) null;
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_q.close(16777215);
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_e = this.field_e + 1;
            this.field_b = -2;
            this.field_q = null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void attachSocket(byte param0, boolean param1, Object param2) {
        try {
          RuntimeException stackIn_28_0 = null;
          StringBuilder stackIn_28_1 = null;
          String stackIn_29_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          NetworkArchiveRequest var4_ref = null;
          IOException var4_ref2 = null;
          RuntimeException var4_ref3 = null;
          Exception var5 = null;
          int var6 = 0;
          NetworkArchiveRequest var4_refLifetime1;
          var6 = TrackController.field_F ? 1 : 0;
          try {
            if (null != this.field_q) {
              try {
                this.field_q.close(16777215);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
              }
              this.field_q = null;
            }
            this.field_q = (BufferedSocket) (param2);
            this.sendProtocolSetup((byte) -42);
            this.sendConnectionState(param1, 0);
            this.field_l = null;
            this.field_a.position = 0;
            while (true) {
              var4_ref = (NetworkArchiveRequest) (this.field_c.removeFirst(-58));
              if (var4_ref != null) {
                this.field_f.addLast(var4_ref, true);
                continue;
              }
              break;
            }
            while (true) {
              var4_refLifetime1 = (NetworkArchiveRequest) (this.field_k.removeFirst(-58));
              if (var4_refLifetime1 != null) {
                this.field_h.addLast(var4_refLifetime1, true);
                continue;
              }
              break;
            }
            if (param0 != 121) {
              this.close((byte) 104);
            }
            if (this.field_i != 0) {
              try {
                this.field_g.position = 0;
                this.field_g.writeByte(4, (byte) -112);
                this.field_g.writeByte((int) this.field_i, (byte) -99);
                this.field_g.writeInt(false, 0);
                this.field_q.enqueueWrite(-126, this.field_g.payload, this.field_g.payload.length, 0);
              } catch (java.io.IOException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var4_ref2 = (IOException) (Object) decompiledCaughtException;
                try {
                  this.field_q.close(16777215);
                } catch (java.lang.Exception decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var5 = (Exception) (Object) decompiledCaughtException;
                }
                this.field_b = -2;
                this.field_q = null;
                this.field_e = this.field_e + 1;
              }
            }
            this.field_d = 0;
            this.field_j = ChatHistoryUpdates.correctedCurrentTimeMillis(false);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var4_ref3 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_28_0 = var4_ref3;
            stackIn_28_1 = new StringBuilder().append("da.F(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_29_2 = "null";
            } else {
              stackIn_29_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean pollNetwork(int param0) {
        try {
          int var2_int = 0;
          int stackIn_62_0 = 0;
          int stackIn_78_0 = 0;
          Throwable decompiledCaughtException = null;
          long var2_long = 0L;
          NetworkArchiveRequest var2 = null;
          IOException var2_ref = null;
          int var3_int = 0;
          Exception var3 = null;
          int var4 = 0;
          Exception var5_ref_Exception = null;
          int var5 = 0;
          int var6 = 0;
          int var7 = 0;
          int var8 = 0;
          int var9 = 0;
          int var10 = 0;
          int var11 = 0;
          long var12 = 0L;
          Object var14 = null;
          NetworkArchiveRequest var14_ref = null;
          int var15 = 0;
          int var16 = 0;
          NetworkArchiveRequest var2Lifetime1;
          var16 = TrackController.field_F ? 1 : 0;
          if (null != this.field_q) {
            var2_long = ChatHistoryUpdates.correctedCurrentTimeMillis(false);
            var4 = (int)(-this.field_j + var2_long);
            if (200 < var4) {
              var4 = 200;
            }
            this.field_j = var2_long;
            this.field_d = this.field_d + var4;
            if (30000 < this.field_d) {
              try {
                this.field_q.close(param0 + 16748049);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var5_ref_Exception = (Exception) (Object) decompiledCaughtException;
              }
              this.field_q = null;
            }
          }
          if (null == this.field_q) {
            if (0 != this.getPriorityRequestCount((byte) 105)) {
              return false;
            }
            if (0 == this.getPrefetchRequestCount(param0 ^ 29161)) {
              return true;
            }
            return false;
          }
          if (param0 != 29166) {
            return true;
          }
          try {
            this.field_q.checkWriteError(true);
            var2 = (NetworkArchiveRequest) (this.field_f.beginQueueTraversal(48));
            while (var2 != null) {
              this.field_g.position = 0;
              this.field_g.writeByte(1, (byte) -96);
              this.field_g.writeLong40(2488, var2.field_m);
              this.field_q.enqueueWrite(-124, this.field_g.payload, this.field_g.payload.length, 0);
              this.field_c.addLast(var2, true);
              var2 = (NetworkArchiveRequest) (this.field_f.nextQueuedNode((byte) 108));
            }
            var2Lifetime1 = (NetworkArchiveRequest) (this.field_h.beginQueueTraversal(48));
            while (var2Lifetime1 != null) {
              this.field_g.position = 0;
              this.field_g.writeByte(0, (byte) -74);
              this.field_g.writeLong40(2488, var2Lifetime1.field_m);
              this.field_q.enqueueWrite(-106, this.field_g.payload, this.field_g.payload.length, 0);
              this.field_k.addLast(var2Lifetime1, true);
              var2Lifetime1 = (NetworkArchiveRequest) (this.field_h.nextQueuedNode((byte) 113));
            }
            for (var2_int = 0; var2_int < 100; var2_int++) {
              var3_int = this.field_q.availableBytes(0);
              if (var3_int < 0) {
                throw new IOException();
              }
              if (0 != var3_int) {
                this.field_d = 0;
                var4 = 0;
                if (null == this.field_l) {
                  var4 = 10;
                } else {
                  if (this.field_l.field_z == 0) {
                    var4 = 1;
                  }
                }
                if (var4 > 0) {
                  var5 = var4 - this.field_a.position;
                  if (var3_int < var5) {
                    var5 = var3_int;
                  }
                  this.field_q.readFully(this.field_a.payload, 0, var5, this.field_a.position);
                  if (this.field_i != 0) {
                    for (var6 = 0; var5 > var6; var6++) {
                      this.field_a.payload[this.field_a.position + var6] = (byte)CheckmarkCheckboxRenderer.bitwiseXor((int) this.field_a.payload[this.field_a.position + var6], (int) this.field_i);
                    }
                  }
                  this.field_a.position = this.field_a.position + var5;
                  if (this.field_a.position >= var4) {
                    if (null != this.field_l) {
                      if (0 != this.field_l.field_z) {
                        throw new IOException();
                      }
                      if (this.field_a.payload[0] == -1) {
                        this.field_l.field_z = 1;
                        this.field_a.position = 0;
                      } else {
                        this.field_l = null;
                      }
                    } else {
                      this.field_a.position = 0;
                      var6 = this.field_a.readUnsignedByte(16383);
                      var7 = this.field_a.readInt((byte) 113);
                      var8 = this.field_a.readUnsignedByte(16383);
                      var9 = this.field_a.readInt((byte) 113);
                      var10 = var8 & 127;
                      stackIn_62_0 = ((128 & var8) == 0) ? 0 : 1;
                      boolean decompiledFrameRemainder0 = true;
                      boolean decompiledFrameCompleted0 = true;
                      var11 = stackIn_62_0;
                      var12 = (long)var7 + ((long)var6 << 32);
                      var14 = null;
                      if (var11 == 0) {
                        var14_ref = (NetworkArchiveRequest) (this.field_c.beginQueueTraversal(48));
                        while (var14_ref != null) {
                          if (var12 == var14_ref.field_m) {
                            decompiledFrameCompleted0 = false;
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_c.nextQueuedNode((byte) 118));
                        }
                        decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
                      }
                      if ((decompiledFrameRemainder0) &&
                        (decompiledFrameCompleted0)) {
                        var14_ref = (NetworkArchiveRequest) (this.field_k.beginQueueTraversal(48));
                        while (var14_ref != null) {
                          if (~var12 == ~var14_ref.field_m) {
                            break;
                          }
                          var14_ref = (NetworkArchiveRequest) (this.field_k.nextQueuedNode((byte) 109));
                        }
                      }
                      if (var14_ref == null) {
                        throw new IOException();
                      }
                      stackIn_78_0 = (0 == var10) ? 5 : 9;
                      var15 = stackIn_78_0;
                      this.field_l = var14_ref;
                      this.field_l.field_x = new PacketBuffer(var9 - (-var15 - this.field_l.field_B));
                      this.field_l.field_x.writeByte(var10, (byte) -120);
                      this.field_l.field_x.writeInt(false, var9);
                      this.field_l.field_z = 10;
                      this.field_a.position = 0;
                    }
                  }
                } else {
                  var5 = -this.field_l.field_B + this.field_l.field_x.payload.length;
                  var6 = -this.field_l.field_z + 512;
                  if (var6 > -this.field_l.field_x.position + var5) {
                    var6 = var5 - this.field_l.field_x.position;
                  }
                  if (var3_int < var6) {
                    var6 = var3_int;
                  }
                  this.field_q.readFully(this.field_l.field_x.payload, 0, var6, this.field_l.field_x.position);
                  if (this.field_i != 0) {
                    for (var7 = 0; var7 < var6; var7++) {
                      this.field_l.field_x.payload[this.field_l.field_x.position + var7] = (byte)CheckmarkCheckboxRenderer.bitwiseXor((int) this.field_l.field_x.payload[this.field_l.field_x.position + var7], (int) this.field_i);
                    }
                  }
                  this.field_l.field_x.position = this.field_l.field_x.position + var6;
                  this.field_l.field_z = this.field_l.field_z + var6;
                  if (var5 != this.field_l.field_x.position) {
                    if (this.field_l.field_z == 512) {
                      this.field_l.field_z = 0;
                    }
                  } else {
                    this.field_l.unlinkSecondary(param0 - 29166);
                    this.field_l.field_w = false;
                    this.field_l = null;
                  }
                }
                continue;
              }
              break;
            }
            return true;
          } catch (java.io.IOException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (IOException) (Object) decompiledCaughtException;
            try {
              this.field_q.close(16777215);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              var3 = (Exception) (Object) decompiledCaughtException;
            }
            this.field_q = null;
            this.field_b = -2;
            this.field_e = this.field_e + 1;
            if (this.getPriorityRequestCount((byte) 105) == 0 &&
              0 == this.getPrefetchRequestCount(7)) {
              return true;
            }
            return false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_m = 20;
    }
}
