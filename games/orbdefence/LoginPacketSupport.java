/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPacketSupport {
    static int field_a;
    static ResourceArchive field_c;
    static String field_b;

    final static void writeGameLoginPacket(int param0, int param1, LoginCredentials param2, boolean param3, boolean param4) {
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          ChatMessage.field_n[0] = GameConnectionPhase.field_f.nextInt();
          ChatMessage.field_n[1] = GameConnectionPhase.field_f.nextInt();
          ChatMessage.field_n[param0] = (int)FriendLookupAndAwardSupport.field_a;
          ChatMessage.field_n[2] = (int)(FriendLookupAndAwardSupport.field_a >> 32);
          CredentialPacketBuffer.field_c.position = 0;
          CredentialPacketBuffer.field_c.writeInt(ChatMessage.field_n[0], -1);
          CredentialPacketBuffer.field_c.writeInt(ChatMessage.field_n[1], -1);
          CredentialPacketBuffer.field_c.writeInt(ChatMessage.field_n[2], -1);
          CredentialPacketBuffer.field_c.writeInt(ChatMessage.field_n[3], -1);
          Turret.writeClientRandomSeed(CredentialPacketBuffer.field_c, false);
          CredentialPacketBuffer.field_c.writeShort((byte) -60, param1);
          param2.writeCredentialPayload(CredentialPacketBuffer.field_c, 27557);
          GameOutputPacketState.field_b.position = 0;
          if (param3) {
            GameOutputPacketState.field_b.writeByte(18, -55);
          } else {
            GameOutputPacketState.field_b.writeByte(16, -10);
          }
          GameOutputPacketState.field_b.position = GameOutputPacketState.field_b.position + 2;
          var5_int = GameOutputPacketState.field_b.position;
          GameOutputPacketState.field_b.writeInt(TilePathCandidate.field_e, -1);
          GameOutputPacketState.field_b.writeLong(DisplayNameSelectionPanel.field_G, -16943);
          var6 = 0;
          if (DefaultTextWidgetRenderer.field_b) {
            var6 = var6 | 1;
          }
          if (PacketBuffer.field_g) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (MatchingFieldValidator.field_r != null) {
            var6 = var6 | 16;
          }
          GameOutputPacketState.field_b.writeByte(var6, -37);
          var7 = StartupMeshAndSettingsSupport.readSavedAppletSettings((byte) -41, AsyncUrlDownload.getActiveApplet((byte) -120));
          if (var7 == null) {
            var7 = "";
          }
          GameOutputPacketState.field_b.writeString(var7, -6528);
          if (null != MatchingFieldValidator.field_r) {
            GameOutputPacketState.field_b.writePrefixedString(false, MatchingFieldValidator.field_r);
          }
          TilePathMinHeap.writeEncryptedCredentialPayload(GameOutputPacketState.field_b, StandardContentDialog.field_W, 0, GameMenuState.field_ab, CredentialPacketBuffer.field_c);
          GameOutputPacketState.field_b.backpatchShortLength(GameOutputPacketState.field_b.position - var5_int, -2);
          ClientNetworkPump.flushOutgoingGamePackets(-1, param0 - 4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("lg.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static SavedAchievementRequest requestSavedAchievements(int param0, boolean param1) {
        SavedAchievementRequest var2 = new SavedAchievementRequest();
        PendingValueRequest.field_m.addLast(-125, var2);
        if (param1) {
          return (SavedAchievementRequest) null;
        }
        FriendLookupAndAwardSupport.writeAwardListRequest(-87, param0);
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        int var1 = -14 / ((param0 - 40) / 62);
        field_b = null;
    }

    final static void writeAwardStatusQuery(int param0, int param1) {
        BitPacketBuffer var2 = GameOutputPacketState.field_b;
        var2.writeCipheredByte(param0, -114);
        var2.writeByte(1, -55);
        var2.writeByte(0, -32);
        int var3 = 56 % ((-11 - param1) / 56);
    }

    final static boolean tryLoadArchiveMasterIndex(byte param0) {
        if (param0 != -2) {
          return false;
        }
        return TextLineMetrics.field_b.loadMasterIndex(param0 + 2);
    }

    static {
        field_a = 0;
    }
}
