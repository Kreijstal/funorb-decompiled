/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountCreationService {
    static ButtonSelectionGroup field_d;
    static String field_a;
    static String field_b;
    static int[] field_c;

    final static void flushOutgoingGamePackets(int param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (null != GameSocketState.field_c && (param1 < 0 ||
            VerticalScrollbar.field_A == ArchiveProvider.field_c)) {
            if (param0 == DungeonRoomType.field_B.position &&
              DungeonAssetInitialization.correctedCurrentTimeMillis(-2456) > 10000L + VolumeAdjustedMusicTrack.field_e) {
              DungeonRoomType.field_B.writeCipheredByte((byte) -91, param1);
            }
            if (0 < DungeonRoomType.field_B.position) {
              try {
                GameSocketState.field_c.queueWrite(DungeonRoomType.field_B.payload, false, 0, DungeonRoomType.field_B.position);
                VolumeAdjustedMusicTrack.field_e = DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                AsyncUrlDownload.closeGameSocket(117);
              }
              DungeonRoomType.field_B.position = 0;
            }
            return;
          }
          DungeonRoomType.field_B.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int pollAccountCreationOrValidation(LoginIdentifier param0, int param1, int param2, LoginIdentifier param3, String param4, int param5, boolean param6) {
        int var12 = 0;
        int stackIn_7_0 = 0;
        PacketBuffer stackIn_12_0 = null;
        int stackIn_12_1 = 0;
        String stackIn_13_2 = null;
        PacketBuffer stackIn_15_0 = null;
        int stackIn_15_1 = 0;
        String stackIn_16_2 = null;
        int stackIn_34_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_54_0 = 0;
        int stackIn_61_0 = 0;
        int stackIn_64_0 = 0;
        RuntimeException stackIn_67_0 = null;
        StringBuilder stackIn_67_1 = null;
        String stackIn_68_2 = null;
        StringBuilder stackIn_70_1 = null;
        String stackIn_71_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var13 = 0;
        String var14 = null;
        CharSequence var15 = null;
        String var11_ref_StringLifetime1;
        String var11_ref_StringLifetime2;
        String var11_ref_StringLifetime3;
        String var11_ref_StringLifetime4;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = DungeonAssault.field_K;
        try {
          if (param5 > -47) {
            AccountCreationService.flushOutgoingGamePackets(3, -113);
          }
          var14 = param0.getIdentifier(-1);
          var11_ref_String = var14;
          var11_ref_StringLifetime1 = var14;
          var8 = param3.getIdentifier(-1);
          var11_ref_StringLifetime2 = var8;
          var11_ref_StringLifetime3 = var8;
          if (null == GameSocketState.field_c &&
            !DungeonWidget.pollLoginSocketConnection((byte) 83, false)) {
            stackIn_7_0 = -1;
            return stackIn_7_0;
          }
          if (ClientTooltipState.field_c == VerticalScrollbar.field_A) {
            AchievementScreenEffects.field_e = null;
            DungeonRoomType.field_B.position = 0;
            if (param4 != null) {
              var9 = 0;
              if (param6) {
                var9 = var9 | 1;
              }
              GameRequestBuffers.field_c.position = 0;
              GameRequestBuffers.field_c.writeInt((byte) 63, ArchiveLoadStep.field_i.nextInt());
              GameRequestBuffers.field_c.writeInt((byte) 63, ArchiveLoadStep.field_i.nextInt());
              GameRequestBuffers.field_c.writePrefixedString(2, var14);
              GameRequestBuffers.field_c.writePrefixedString(2, var8);
              var15 = (CharSequence) ((Object) param4);
              GameRequestBuffers.field_c.writePrefixedString(2, TextTooltip.normalizeRegistrationPassword(var15, -1));
              GameRequestBuffers.field_c.writeShort(param1, -86);
              GameRequestBuffers.field_c.writeByte(6, param2);
              GameRequestBuffers.field_c.writeByte(6, var9);
              DungeonRoomType.field_B.writeByte(6, 18);
              DungeonRoomType.field_B.position = DungeonRoomType.field_B.position + 2;
              var10 = DungeonRoomType.field_B.position;
              var11_ref_StringLifetime4 = MenuTextAndBackdropSupport.readSavedAppletSettings(DebouncedFieldValidator.getActiveApplet(true), (byte) -21);
              if (var11_ref_StringLifetime4 == null) {
                var11_ref_StringLifetime4 = "";
              }
              DungeonRoomType.field_B.writeString(var11_ref_StringLifetime4, (byte) -20);
              MusicPatchEnvelope.writeEncryptedCredentialPayload(DungeonRoomType.field_B, DungeonAssetInitialization.field_d, MembershipBenefitsResources.field_c, (byte) -120, GameRequestBuffers.field_c);
              DungeonRoomType.field_B.backpatchShortLength(-var10 + DungeonRoomType.field_B.position, 1);
            } else {
              GameRequestBuffers.field_c.position = 0;
              GameRequestBuffers.field_c.writeInt((byte) 63, ArchiveLoadStep.field_i.nextInt());
              GameRequestBuffers.field_c.writeInt((byte) 63, ArchiveLoadStep.field_i.nextInt());
              stackIn_12_0 = GameRequestBuffers.field_c;
              stackIn_12_1 = 2;
              if (!param0.shouldRememberIdentifier((byte) -102)) {
                stackIn_13_2 = "";
              } else {
                stackIn_13_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_12_0).writePrefixedString(stackIn_12_1, stackIn_13_2);
              stackIn_15_0 = GameRequestBuffers.field_c;
              stackIn_15_1 = 2;
              if (param3.shouldRememberIdentifier((byte) 123)) {
                stackIn_16_2 = var8;
              } else {
                stackIn_16_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_15_0).writePrefixedString(stackIn_15_1, stackIn_16_2);
              DungeonRoomType.field_B.writeByte(6, 16);
              DungeonRoomType.field_B.position = DungeonRoomType.field_B.position + 1;
              var9 = DungeonRoomType.field_B.position;
              MusicPatchEnvelope.writeEncryptedCredentialPayload(DungeonRoomType.field_B, DungeonAssetInitialization.field_d, MembershipBenefitsResources.field_c, (byte) -116, GameRequestBuffers.field_c);
              DungeonRoomType.field_B.backpatchByteLength(DungeonRoomType.field_B.position - var9, -1);
            }
            AccountCreationService.flushOutgoingGamePackets(0, -1);
            VerticalScrollbar.field_A = ClientShutdownSupport.field_b;
          }
          if (VerticalScrollbar.field_A == ClientShutdownSupport.field_b &&
            DraggableWidgetContainer.fillIncomingGamePacketBuffer(-12929, 1)) {
            var9Lifetime1 = IntHashTable.field_c.readUnsignedByte(true);
            IntHashTable.field_c.position = 0;
            if (var9Lifetime1 >= 100 &&
              105 >= var9Lifetime1) {
              VerticalScrollbar.field_A = FixedPointCosineLookup.field_a;
              DungeonMaskArtwork.field_c = new String[-100 + var9Lifetime1];
            } else {
              if (248 == var9Lifetime1) {
                DungeonWidgetContainer.setAppletStartupMarker((byte) -126, DebouncedFieldValidator.getActiveApplet(true));
                SocketArchiveNetworkClient.field_v = DebouncedFieldValidator.field_f;
                AsyncUrlDownload.closeGameSocket(-84);
                ResourceArchive.field_e = false;
                stackIn_34_0 = var9Lifetime1;
                return stackIn_34_0;
              }
              if (99 == var9Lifetime1) {
                DraggableWidgetContainer.fillIncomingGamePacketBuffer(-12929, ChatMessage.getEmailValidationReplyLength(23940));
                AchievementScreenEffects.field_e = new Boolean(TextTemplateVariables.readBooleanByte(IntHashTable.field_c, -127));
                IntHashTable.field_c.position = 0;
              } else {
                AchievementDisplayState.field_b = -1;
                IncomingGamePacketState.field_c = var9Lifetime1;
                VerticalScrollbar.field_A = AlphaWidgetContainer.field_G;
              }
            }
          }
          if (VerticalScrollbar.field_A == FixedPointCosineLookup.field_a) {
            var9Lifetime2 = 2;
            if (DraggableWidgetContainer.fillIncomingGamePacketBuffer(-12929, var9Lifetime2)) {
              var10Lifetime1 = IntHashTable.field_c.readUnsignedShort(0);
              IntHashTable.field_c.position = 0;
              if (DraggableWidgetContainer.fillIncomingGamePacketBuffer(-12929, var10Lifetime1)) {
                var11 = DungeonMaskArtwork.field_c.length;
                for (var12 = 0; var11 > var12; var12++) {
                  DungeonMaskArtwork.field_c[var12] = IntHashTable.field_c.readPrefixedString(-21030);
                }
                AsyncUrlDownload.closeGameSocket(-60);
                ResourceArchive.field_e = false;
                stackIn_45_0 = var11 + 100;
                return stackIn_45_0;
              }
            }
          }
          if (VerticalScrollbar.field_A == AlphaWidgetContainer.field_G &&
            AccountNameAvailabilityValidator.pollLengthPrefixedGamePacket((byte) -75)) {
            if (IncomingGamePacketState.field_c != 255) {
              SocketArchiveNetworkClient.field_v = IntHashTable.field_c.readString(-101);
            } else {
              var9_ref_String = IntHashTable.field_c.readNullableString(true);
              if (var9_ref_String != null) {
                AccountCreationResultPanel.writeAppletSettingsCookie(true, var9_ref_String, DebouncedFieldValidator.getActiveApplet(true));
              }
            }
            AsyncUrlDownload.closeGameSocket(-59);
            ResourceArchive.field_e = false;
            stackIn_54_0 = IncomingGamePacketState.field_c;
            return stackIn_54_0;
          }
          if (null == GameSocketState.field_c) {
            if (ResourceArchive.field_e) {
              if (30000L >= ClientException.getElapsedClientMillis(119)) {
                SocketArchiveNetworkClient.field_v = RaiderDetailsTooltip.field_l;
              } else {
                SocketArchiveNetworkClient.field_v = ClientWidgetTheme.field_r;
              }
              ResourceArchive.field_e = false;
              stackIn_61_0 = 249;
              return stackIn_61_0;
            }
            var9Lifetime3 = StateStyledWidget.field_E;
            StateStyledWidget.field_E = TextLayout.field_b;
            ResourceArchive.field_e = true;
            TextLayout.field_b = var9Lifetime3;
          }
          stackIn_64_0 = -1;
          return stackIn_64_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_67_0 = var7;
          stackIn_67_1 = new StringBuilder().append("op.A(");
          if (param0 == null) {
            stackIn_68_2 = "null";
          } else {
            stackIn_68_2 = "{...}";
          }
          stackIn_70_1 = ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_71_2 = "null";
          } else {
            stackIn_71_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',');
          if (param4 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_67_0), ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_c = null;
        if (param0 > -8) {
          AccountCreationService.clearStaticReferences((byte) -85);
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_b = "Dark Elf Assassin";
        field_a = "Orb points: ";
    }
}
