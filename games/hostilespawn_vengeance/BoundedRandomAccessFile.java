/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BoundedRandomAccessFile {
    static QuickChatParameterType field_a;
    private long field_c;
    private RandomAccessFile field_i;
    static QuickChatParameterType field_h;
    private long field_f;
    static AccountRequestState field_b;
    static RgbSprite field_g;
    static RgbSprite[] field_d;
    static int field_e;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 0) {
          BoundedRandomAccessFile.clearStaticReferences(121);
        }
        field_a = null;
        field_g = null;
        field_h = null;
        field_d = null;
    }

    final static int sampleAdjacentTileLight(int param0, int param1, boolean param2) {
        if (param2) {
          return 95;
        }
        if (AccountSessionSnapshot.field_a.field_o[param1] >= 0) {
          return TileLightingAndMenuResources.getTileLightLevel((byte) -118, param1) >> 1;
        }
        return TileLightingAndMenuResources.getTileLightLevel((byte) -115, param1);
    }

    final void close(int param0) throws IOException {
        if (param0 != -1) {
          String var3 = (String) null;
          BoundedRandomAccessFile.pollGameLoginHandshake(true, 30, true, -25, (String) null, (String) null);
        }
        if (this.field_i != null) {
          this.field_i.close();
          this.field_i = null;
        }
    }

    protected final void finalize() throws Throwable {
        if (this.field_i != null) {
          System.out.println("");
          this.close(-1);
        }
    }

    final void seek(int param0, long param1) throws IOException {
        this.field_i.seek(param1);
        if (param0 != -18127) {
          BoundedRandomAccessFile.clearStaticReferences(35);
        }
        this.field_f = param1;
    }

    final int read(byte[] param0, boolean param1, int param2, int param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            field_b = (AccountRequestState) null;
          }
          var5_int = this.field_i.read(param0, param3, param2);
          if (var5_int > 0) {
            this.field_f = this.field_f + (long)var5_int;
          }
          stackIn_6_0 = var5_int;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ee.H(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void write(int param0, byte[] param1, int param2, int param3) throws IOException {
        if (param0 != 0) {
          return;
        }
        try {
          if (this.field_c < (long)param3 + this.field_f) {
            this.field_i.seek(this.field_c);
            this.field_i.write(1);
            throw new EOFException();
          }
          this.field_i.write(param1, param2, param3);
          this.field_f = this.field_f + (long)param3;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ee.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static int pollGameLoginHandshake(boolean param0, int param1, boolean param2, int param3, String param4, String param5) {
        try {
          int stackIn_5_0 = 0;
          int stackIn_33_0 = 0;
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
          RuntimeException var6 = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          String var11 = null;
          String var12 = null;
          CharSequence var13 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = HostileSpawn.field_I ? 1 : 0;
          try {
            if (null == UiWidget.field_t &&
              !ContentTransitionDialog.pollGameSocketConnection(param0, 107)) {
              stackIn_5_0 = -1;
              return stackIn_5_0;
            }
            if (param3 > -85) {
              var10 = (String) null;
              BoundedRandomAccessFile.pollGameLoginHandshake(true, 46, false, -119, (String) null, (String) null);
            }
            if (HuffmanDecoder.field_a == TileLightingAndMenuResources.field_c) {
              if (!param0) {
                AchievementNotification.field_i = AccountRegistrationPanel.createCredentialsFromIdentifier(false, param5, 113, param4);
              } else {
                var11 = (String) null;
                AchievementNotification.field_i = ModalDialog.createLoginCredentials(false, (String) null, LoginPanelAndScoreState.field_d, param5, 112);
              }
              AccountRequestIdentifier.field_b.field_i = 0;
              AccountRequestIdentifier.field_b.writeByte(94, 14);
              AccountRequestIdentifier.field_b.writeByte(89, AchievementNotification.field_i.getCredentialKind(false).field_a);
              RichTextLayout.flushOutgoingGamePackets(-1, -22370);
              HuffmanDecoder.field_a = MouseInput.field_h;
            }
            if (HuffmanDecoder.field_a == MouseInput.field_h &&
              GameMenuController.readPendingGameSocketBytes((byte) 33, 1)) {
              var6_int = AsyncUrlDownload.field_g.readUnsignedByte(32270);
              if (var6_int != 0) {
                PendingScoreSubmission.field_q = -1;
                ImageProducerRasterBuffer.field_k = var6_int;
                HuffmanDecoder.field_a = InvalidFieldStatusAndEffectRendering.field_a;
              } else {
                HuffmanDecoder.field_a = StartupLogoAndProgressDisplay.field_e;
              }
              AsyncUrlDownload.field_g.field_i = 0;
            }
            if (StartupLogoAndProgressDisplay.field_e == HuffmanDecoder.field_a &&
              GameMenuController.readPendingGameSocketBytes((byte) 33, 8)) {
              NetworkGameClient.field_y = AsyncUrlDownload.field_g.readLong(10818);
              AsyncUrlDownload.field_g.field_i = 0;
              AccountSessionSnapshot.writeGameLoginPacket(AchievementNotification.field_i, (byte) -73, param1, param0, param2);
              HuffmanDecoder.field_a = ArchiveNetworkClient.field_q;
            }
            boolean decompiledFrameRemainder0 = true;
            if (ArchiveNetworkClient.field_q == HuffmanDecoder.field_a &&
              GameMenuController.readPendingGameSocketBytes((byte) 33, 1)) {
              var6_intLifetime1 = AsyncUrlDownload.field_g.readUnsignedByte(32270);
              ImageProducerRasterBuffer.field_k = var6_intLifetime1;
              AsyncUrlDownload.field_g.field_i = 0;
              IntrusiveDequeCursor.field_b = null;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (var6_intLifetime1 != 8) {
                  PendingScoreSubmission.field_q = -1;
                  HuffmanDecoder.field_a = InvalidFieldStatusAndEffectRendering.field_a;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  MenuWidget.closeGameConnection((byte) 67);
                  AlphaWidgetContainer.field_C = false;
                  stackIn_33_0 = var6_intLifetime1;
                  return stackIn_33_0;
                }
              }
              if (decompiledFrameRemainder0) {
                HuffmanDecoder.field_a = ValidationStatusIcon.field_N;
                PendingScoreSubmission.field_q = -1;
              }
            }
            if (HuffmanDecoder.field_a == ValidationStatusIcon.field_N &&
              ClientAwtAndPacketSupport.readPendingGamePacketPayload(13372)) {
              LoginPanelAndScoreState.field_d = AsyncUrlDownload.field_g.readLong(10818);
              MatchingFieldValidator.field_q = AsyncUrlDownload.field_g.readUnsignedByte(32270);
              AsyncUrlDownload.field_g.readUnsignedByte(32270);
              ResizableModalDialog.field_S = AsyncUrlDownload.field_g.readUnsignedShort(8);
              var12 = AsyncUrlDownload.field_g.readNullableString((byte) 28);
              var7 = AsyncUrlDownload.field_g.readUnsignedByte(32270);
              if ((1 & var7) != 0) {
                SoundCache.storeClientRandomSeed(-6);
              }
              if (!param0) {
                stackIn_47_0 = ((4 & var7) != 0);
                AccountCreationResultPanel.field_ub = stackIn_47_0;
                stackIn_50_0 = ((8 & var7) != 0);
                DelayedPacket.field_t = stackIn_50_0;
                if (!DelayedPacket.field_t) {
                }
              }
              if (PanelTextWidgetRenderer.field_u) {
                AsyncUrlDownload.field_g.readUnsignedByte(32270);
                AsyncUrlDownload.field_g.readUnsignedByte(32270);
                AsyncUrlDownload.field_g.readInt(8195);
                Base37AccountNames.field_a = AsyncUrlDownload.field_g.readUnsignedShort(8);
                EntityMovementAndScoreRequests.field_h = new byte[Base37AccountNames.field_a];
                for (var8 = 0; Base37AccountNames.field_a > var8; var8++) {
                  EntityMovementAndScoreRequests.field_h[var8] = AsyncUrlDownload.field_g.readSignedByte(0);
                }
              }
              PositionalAmbientSoundLoop.field_r = AsyncUrlDownload.field_g.readString(32);
              var13 = (CharSequence) ((Object) PositionalAmbientSoundLoop.field_r);
              GameAppletShell.field_c = AccountNameAndAchievementSupport.normalizeAccountName(false, var13);
              LoginCredentials.field_a = AsyncUrlDownload.field_g.readUnsignedByte(32270);
              HuffmanDecoder.field_a = MouseInput.field_d;
              if (AchievementNotification.field_i.getCredentialKind(false) == ArchiveProvider.field_a) {
                AccountConnectionPhase.field_b.rememberLoginMethod((byte) -126, BufferedRandomAccessFile.getActiveApplet(-1));
              } else {
                if (AchievementNotification.field_i.getCredentialKind(false) == AccountSessionSnapshot.field_l) {
                  DestructibleTileSupport.field_c.rememberLoginMethod((byte) -109, BufferedRandomAccessFile.getActiveApplet(-1));
                }
              }
              AlphaWidgetContainer.field_C = false;
              if (var12 != null) {
                ResourceArchive.writeSettingsCookie((byte) 62, BufferedRandomAccessFile.getActiveApplet(-1), var12);
              }
              if (0 >= ResizableModalDialog.field_S &&
                !AccountCreationResultPanel.field_ub) {
                try {
                  JavaScriptBridge.callWithoutArguments("unzap", BufferedRandomAccessFile.getActiveApplet(-1), -124);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(BufferedRandomAccessFile.getActiveApplet(-1), new Object[]{TextLineMetrics.decodeBase37DisplayName(LoginPanelAndScoreState.field_d, (byte) 100)}, "zap", -13730);
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (ResizableModalDialog.field_S > 0) {
                ArchiveIndex.field_g = true;
              }
              AccountRequestIdentifier.field_b.setCipherSeed(MissionMusicFader.field_s, 8);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                MissionMusicFader.field_s[var8Lifetime1] = MissionMusicFader.field_s[var8Lifetime1] + 50;
              }
              AsyncUrlDownload.field_g.setCipherSeed(MissionMusicFader.field_s, 8);
              stackIn_79_0 = ImageProducerRasterBuffer.field_k;
              return stackIn_79_0;
            }
            if (InvalidFieldStatusAndEffectRendering.field_a == HuffmanDecoder.field_a &&
              ClientAwtAndPacketSupport.readPendingGamePacketPayload(13372)) {
              MenuWidget.closeGameConnection((byte) 83);
              if (ImageProducerRasterBuffer.field_k == 7 &&
                !AlphaWidgetContainer.field_C) {
                AlphaWidgetContainer.field_C = true;
                stackIn_85_0 = -1;
                return stackIn_85_0;
              }
              if (7 == ImageProducerRasterBuffer.field_k) {
                ImageProducerRasterBuffer.field_k = 3;
              }
              PasswordTextWidgetRenderer.field_x = AsyncUrlDownload.field_g.readString(32);
              AlphaWidgetContainer.field_C = false;
              stackIn_90_0 = ImageProducerRasterBuffer.field_k;
              return stackIn_90_0;
            }
            if (UiWidget.field_t == null) {
              if (AlphaWidgetContainer.field_C) {
                if (PendingBinarySubmission.getGameConnectionElapsedMillis(true) <= 30000L) {
                  PasswordTextWidgetRenderer.field_x = IntrusiveDequeCursor.field_d;
                } else {
                  PasswordTextWidgetRenderer.field_x = DropTargetWidgetContainer.field_H;
                }
                AlphaWidgetContainer.field_C = false;
                stackIn_97_0 = 3;
                return stackIn_97_0;
              }
              var6_intLifetime2 = DualLinkNodeHashTable.field_c;
              DualLinkNodeHashTable.field_c = GzipDecompressor.field_b;
              GzipDecompressor.field_b = var6_intLifetime2;
              AlphaWidgetContainer.field_C = true;
            }
            stackIn_100_0 = -1;
            return stackIn_100_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_103_0 = var6;
            stackIn_103_1 = new StringBuilder().append("ee.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
            if (param4 == null) {
              stackIn_104_2 = "null";
            } else {
              stackIn_104_2 = "{...}";
            }
            stackIn_106_1 = ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',');
            if (param5 == null) {
              stackIn_107_2 = "null";
            } else {
              stackIn_107_2 = "{...}";
            }
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_103_0), ((StringBuilder) (Object) stackIn_106_1).append(stackIn_107_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final long length(int param0) throws IOException {
        if (param0 != -1) {
          return -92L;
        }
        return this.field_i.length();
    }

    BoundedRandomAccessFile(File param0, String param1, long param2) throws IOException {
        int var5_int = 0;
        try {
          if (param2 == -1L) {
            param2 = 9223372036854775807L;
          }
          if (param0.length() > param2) {
            param0.delete();
          }
          this.field_i = new RandomAccessFile(param0, param1);
          this.field_f = 0L;
          this.field_c = param2;
          var5_int = this.field_i.read();
          if (var5_int != -1 &&
            !param1.equals("r")) {
            this.field_i.seek(0L);
            this.field_i.write(var5_int);
          }
          this.field_i.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ee.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_a = new QuickChatParameterType(15, 0, 1, 0);
        field_h = new QuickChatParameterType(8, 0, 4, 1);
        field_b = new AccountRequestState();
        field_e = 0;
    }
}
