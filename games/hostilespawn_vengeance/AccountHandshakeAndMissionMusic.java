/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountHandshakeAndMissionMusic {
    static RgbSprite field_g;
    static int[] field_f;
    static int[] field_h;
    static String field_d;
    static AccountConnectionPhase field_c;
    static RgbSprite field_b;
    static ArchiveSourceManager field_a;
    static RgbSprite field_e;

    public static void clearStaticReferences(byte param0) {
        if (param0 == 58) {
          field_c = null;
          field_h = null;
          field_f = null;
          field_e = null;
          field_b = null;
          field_g = null;
          field_d = null;
          field_a = null;
          return;
        }
        field_h = (int[]) null;
        field_c = null;
        field_h = null;
        field_f = null;
        field_e = null;
        field_b = null;
        field_g = null;
        field_d = null;
        field_a = null;
    }

    final static int pollAccountSocketHandshake(boolean param0) {
        try {
          int stackIn_17_0 = 0;
          int stackIn_27_0 = 0;
          int stackIn_32_0 = 0;
          int stackIn_36_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (EditableTextField.field_N.field_k >= 4) {
            if (EditableTextField.field_N.field_e == -1) {
              return 3;
            }
            if (-2 != EditableTextField.field_N.field_e) {
              return 1;
            }
            return 4;
          }
          if (!param0) {
            field_b = (RgbSprite) null;
          }
          try {
            if (TextLayout.field_e == 0) {
              PasswordValidator.field_o = AccountServiceResult.field_k.requestDirectSocket(AccountRequestState.field_a, 76, RichTextLayout.field_p);
              TextLayout.field_e = TextLayout.field_e + 1;
            }
            if (TextLayout.field_e == 1) {
              if (PasswordValidator.field_o.status == 2) {
                stackIn_17_0 = ScrollableMenuPane.handleAccountConnectionFailure((byte) 125, -1);
                return stackIn_17_0;
              }
              if (PasswordValidator.field_o.status == 1) {
                TextLayout.field_e = TextLayout.field_e + 1;
              }
            }
            if (TextLayout.field_e == 2) {
              MenuSelectionInput.field_g = new BufferedSocket((java.net.Socket) (PasswordValidator.field_o.result), AccountServiceResult.field_k);
              var2 = new PacketBuffer(13);
              PendingAchievementScoreLookup.writeProtocolHandshakeHeader(ProxyAuthenticationRequiredException.field_c, TextHotspotBounds.field_s, var2, ByteStorage.field_a, 4122);
              var2.writeByte(87, 15);
              var2.writeInt(RegistrationAndIntegerParsing.field_a, 25251);
              MenuSelectionInput.field_g.queueWrite(13, var2.field_n, (byte) -70, 0);
              TextLayout.field_e = TextLayout.field_e + 1;
              DualLinkNodeHashTable.field_e = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80) + 30000L;
            }
            if (3 == TextLayout.field_e) {
              if (MenuSelectionInput.field_g.availableBytes((byte) 53) <= 0) {
                if (CorrectedClientClock.correctedCurrentTimeMillis((byte) 80) > DualLinkNodeHashTable.field_e) {
                  stackIn_32_0 = ScrollableMenuPane.handleAccountConnectionFailure((byte) 127, -2);
                  return stackIn_32_0;
                }
              } else {
                var1_int = MenuSelectionInput.field_g.readSingleByte((byte) 97);
                if (var1_int != 0) {
                  stackIn_27_0 = ScrollableMenuPane.handleAccountConnectionFailure((byte) 122, var1_int);
                  return stackIn_27_0;
                }
                TextLayout.field_e = TextLayout.field_e + 1;
              }
            }
            if (TextLayout.field_e != 4) {
              return -1;
            }
            EditableTextField.field_N.attachSocket(CrossfadingMidiPcmStream.field_q, (byte) 75, MenuSelectionInput.field_g);
            TextLayout.field_e = 0;
            PasswordValidator.field_o = null;
            MenuSelectionInput.field_g = null;
            stackIn_36_0 = 0;
            return stackIn_36_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return ScrollableMenuPane.handleAccountConnectionFailure((byte) 127, -3);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void startMissionSoundtrack(boolean param0) {
        int var3 = 0;
        MusicTrack var1 = null;
        MusicTrack var2 = null;
        int var4 = 0;
        MissionScript stackIn_9_0 = null;
        CrossfadingMidiPcmStream stackIn_11_0 = null;
        int stackIn_12_1 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          var1 = PendingServerRequest.field_o;
          var2 = MissionMusicAndPacketState.field_e;
          if (FieldValidationStatus.field_c == 1) {
            var2 = PcmOutputWorker.field_f;
            var1 = CipherPacketBuffer.field_u;
          }
          if (EmailAvailabilityRequest.usesPlanetMissionSoundtrack((byte) 30)) {
            var1 = MissionMusicAndPacketState.field_b;
          }
          StatefulWidgetRenderer.field_w.field_F.playTrack(param0, (byte) 123, var1);
          StatefulWidgetRenderer.field_w.field_C.playTrack(true, (byte) 123, ArchiveProvider.field_d);
          StatefulWidgetRenderer.field_w.field_B = var2;
          StatefulWidgetRenderer.field_w.field_n.playTrack(true, (byte) 12, var2);
          if (null == ActiveMissionAndAudioState.field_g) {
            stackIn_9_0 = FullscreenFocusCanvas.field_a;
          } else {
            stackIn_9_0 = ActiveMissionAndAudioState.field_g;
          }
          EntityTypeAndRenderSupport.field_e = ((MissionScript) (Object) stackIn_9_0).isAlternateMusicRegion(TextHotspotBounds.field_m[0].field_j, false, (byte) 109);
          stackIn_11_0 = StatefulWidgetRenderer.field_w;
          if (!EntityTypeAndRenderSupport.field_e) {
            stackIn_12_1 = 1048576;
          } else {
            stackIn_12_1 = -1048576;
          }
          stackIn_11_0.field_w = stackIn_12_1;
          StatefulWidgetRenderer.field_w.field_r = 128;
          StatefulWidgetRenderer.field_w.field_l = true;
          RichTextLayout.field_s.resetFade(256);
          for (var3 = 0; var3 < 16; var3++) {
            RichTextLayout.field_s.field_n.setChannelVolumeScale(0, var3, (byte) -95);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "sj.D(" + param0 + ')');
        }
    }

    final static void updateThreeTileDoor(int[] param0, WorldEntity param1, int param2, int param3, int param4) {
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param4 != 0) {
            AccountHandshakeAndMissionMusic.startMissionSoundtrack(true);
          }
          if (param1.field_I > 0 &&
            AccountSessionSnapshot.field_a.field_y[param3] == 82) {
            param0[param3 - param2] = 2;
            param0[param3] = 2;
            param0[param3 + param2] = 2;
            return;
          }
          if (param0[param3 - param2] == 2) {
            param0[param3 - param2] = 0;
          }
          if (2 == param0[param3]) {
            param0[param3] = 0;
          }
          if (param0[param2 + param3] == 2) {
            param0[param2 + param3] = 0;
          }
          AccountSessionSnapshot.field_a.field_y[-param2 + param3] = 144;
          AccountSessionSnapshot.field_a.field_y[param3] = 152;
          AccountSessionSnapshot.field_a.field_y[param2 + param3] = 145;
          param1.field_i = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("sj.C(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_f = new int[8192];
        field_d = "There are unusual life signs on the ship, so be careful in your search. Proceed towards your objective.";
        field_h = new int[]{370, 370, 410};
        field_c = new AccountConnectionPhase();
    }
}
