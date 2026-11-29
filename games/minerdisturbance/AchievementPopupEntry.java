/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementPopupEntry extends IntrusiveNode {
    static ClientConnectionState field_p;
    int field_s;
    static int field_r;
    static int field_o;
    static int field_q;
    static int field_n;

    final static void writeLoginHandshakePacket(byte param0, boolean param1, int param2, LoginCredentials param3, boolean param4) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          PlaceBonesEditorTool.field_b[0] = ClientSocketRequestState.field_a.nextInt();
          PlaceBonesEditorTool.field_b[1] = ClientSocketRequestState.field_a.nextInt();
          LoginAndMineState.field_c.position = 0;
          PlaceBonesEditorTool.field_b[2] = (int)(MusicPatchPcmStream.field_s >> 32);
          PlaceBonesEditorTool.field_b[3] = (int)MusicPatchPcmStream.field_s;
          LoginAndMineState.field_c.writeInt((byte) 81, PlaceBonesEditorTool.field_b[0]);
          LoginAndMineState.field_c.writeInt((byte) 125, PlaceBonesEditorTool.field_b[1]);
          LoginAndMineState.field_c.writeInt((byte) 119, PlaceBonesEditorTool.field_b[2]);
          LoginAndMineState.field_c.writeInt((byte) 114, PlaceBonesEditorTool.field_b[3]);
          CachedArchiveSource.writeClientRandomSeed(true, LoginAndMineState.field_c);
          LoginAndMineState.field_c.writeShort((byte) 125, param2);
          param3.writeCredentials(LoginAndMineState.field_c, (byte) -87);
          OutgoingGamePacketState.field_c.position = 0;
          if (param1) {
            OutgoingGamePacketState.field_c.writeByte(18, 25564);
          } else {
            OutgoingGamePacketState.field_c.writeByte(16, 25564);
          }
          OutgoingGamePacketState.field_c.position = OutgoingGamePacketState.field_c.position + 2;
          var5_int = OutgoingGamePacketState.field_c.position;
          OutgoingGamePacketState.field_c.writeInt((byte) 106, PlaceSilverOreEditorTool.field_c);
          OutgoingGamePacketState.field_c.writeLong(-1, ResourceArchive.field_a);
          var6 = 0;
          if (PlaceBonesEditorTool.field_e) {
            var6 = var6 | 1;
          }
          if (NameSuggestionsPanel.field_L) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (MineHintAndSpriteState.field_d != null) {
            var6 = var6 | 16;
          }
          OutgoingGamePacketState.field_c.writeByte(var6, 25564);
          if (param0 != 6) {
            return;
          }
          var7 = MineHintAndSpriteState.readSavedAppletSettings(RichTextLayout.getActiveApplet(-90), true);
          if (var7 == null) {
            var7 = "";
          }
          OutgoingGamePacketState.field_c.writeString(23446, var7);
          if (null != MineHintAndSpriteState.field_d) {
            OutgoingGamePacketState.field_c.writePrefixedString(8, MineHintAndSpriteState.field_d);
          }
          MatchingFieldValidator.writeEncryptedCredentialPayload(AccountConnectionResources.field_b, param0 - 108, LoginAndMineState.field_c, TitleMusicAndTextSupport.field_g, OutgoingGamePacketState.field_c);
          OutgoingGamePacketState.field_c.backpatchShortLength(OutgoingGamePacketState.field_c.position - var5_int, param0 - 506270862);
          ArchiveSourceManager.flushOutgoingPackets((byte) -64, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_24_0 = var5;
          stackIn_24_1 = new StringBuilder().append("cm.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param4).append(')').toString());
        }
    }

    final static boolean hasAppletStartupMarker(boolean param0) {
        if (!param0) {
          field_o = -3;
          return AppletStartupSupport.isAppletStartupMarkerSet((byte) 27, RichTextLayout.getActiveApplet(-118));
        }
        return AppletStartupSupport.isAppletStartupMarkerSet((byte) 27, RichTextLayout.getActiveApplet(-118));
    }

    AchievementPopupEntry(int param0) {
        this.field_s = param0;
    }

    final static void queueReflectionCheckReplies(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        CipherPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = MinerDisturbance.field_ab;
        try {
          if (param0 != 24683) {
            return;
          }
          var1 = OutgoingGamePacketState.field_c;
          while (ShowMinerAndLightAction.isPendingReflectionCheckReady(14921)) {
            var1.writeCipheredByte((byte) -51, 8);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            PlaceMythEditorTool.writeReflectionCheckResults((byte) 119, var1);
            OutgoingGamePacketState.field_c.backpatchByteLength(-1, var1.position - var2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1_ref), "cm.A(" + param0 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_p = null;
        if (param0 != 18) {
          field_p = (ClientConnectionState) null;
        }
    }

    static {
        field_p = new ClientConnectionState();
        field_n = 0;
    }
}
