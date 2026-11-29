/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServicePacketHandlers {
    static int field_b;
    static RgbSprite[][] field_a;
    static String field_c;

    final static void readAchievementAndIntegerArrayReply(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        CipherPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var10 = null;
        int[] var11 = null;
        PendingAchievementScoreLookup var12 = null;
        PendingIntegerArrayRequest var13 = null;
        CipherPacketBuffer var14 = null;
        PendingIntegerArrayRequest var15 = null;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          var14 = AsyncUrlDownload.field_g;
          if (param0 != -20785) {
            AccountServicePacketHandlers.clearStaticReferences(107);
          }
          var2 = var14.readUnsignedByte(32270);
          if (0 == var2) {
            var11 = MusicPatch.newEightIntArray(false);
            var3 = var11;
            var10 = var11;
            var4 = var10;
            var5 = var14;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(32270);
            for (var7 = 0; var7 < var6; var7++) {
              var10[var7] = ((PacketBuffer) ((Object) var5)).readInt(8195);
            }
            var13 = (PendingIntegerArrayRequest) (DelayedPacket.field_h.beginForward(-63));
            if (var13 == null) {
              MenuWidget.closeGameConnection((byte) 53);
              return;
            }
            var13.field_j = var3;
            var13.field_l = true;
            var13.unlink(111);
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              var15 = (PendingIntegerArrayRequest) (DelayedPacket.field_h.beginForward(param0 ^ 20755));
              if (var15 == null) {
                MenuWidget.closeGameConnection((byte) 66);
                return;
              }
              var15.field_j = MusicPatch.newEightIntArray(false);
              var15.field_l = true;
              var15.unlink(param0 ^ 20777);
            } else {
              PendingHighscoreLookup.reportClientError((byte) -118, "A1: " + GamePacketDiagnostics.formatGamePacketDiagnostics((byte) -125), (Throwable) null);
              MenuWidget.closeGameConnection((byte) 78);
            }
          } else {
            var12 = (PendingAchievementScoreLookup) (SocketArchiveNetworkClient.field_x.beginForward(-117));
            if (var12 == null) {
              MenuWidget.closeGameConnection((byte) 81);
              return;
            }
            var12.unlink(-76);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "lb.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != -16182) {
          return;
        }
        field_a = (RgbSprite[][]) null;
    }

    final static int pollAccountServiceRequest(int param0, byte param1, AccountRequestIdentifier param2, boolean param3, AccountRequestIdentifier param4, String param5, int param6) {
        int var12 = 0;
        int stackIn_3_0 = 0;
        int stackIn_9_0 = 0;
        PacketBuffer stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        String stackIn_15_2 = null;
        PacketBuffer stackIn_17_0 = null;
        int stackIn_17_1 = 0;
        String stackIn_18_2 = null;
        int stackIn_36_0 = 0;
        int stackIn_46_0 = 0;
        int stackIn_57_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_67_0 = 0;
        RuntimeException stackIn_70_0 = null;
        StringBuilder stackIn_70_1 = null;
        String stackIn_71_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        StringBuilder stackIn_76_1 = null;
        String stackIn_77_2 = null;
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
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = HostileSpawn.field_I ? 1 : 0;
        try {
          var14 = param2.getIdentifier(16751324);
          var11_ref_String = var14;
          if (param1 <= 123) {
            stackIn_3_0 = 6;
            return stackIn_3_0;
          }
          var8 = param4.getIdentifier(16751324);
          var11_ref_StringLifetime1 = var8;
          var11_ref_StringLifetime2 = var8;
          if (null == UiWidget.field_t &&
            !ContentTransitionDialog.pollGameSocketConnection(false, 96)) {
            stackIn_9_0 = -1;
            return stackIn_9_0;
          }
          if (TileLightingAndMenuResources.field_c == HuffmanDecoder.field_a) {
            EmailAvailabilityRequest.field_h = null;
            AccountRequestIdentifier.field_b.field_i = 0;
            if (param5 != null) {
              var9 = 0;
              NightmareMissionScript.field_s.field_i = 0;
              if (param3) {
                var9 = var9 | 1;
              }
              NightmareMissionScript.field_s.writeInt(AccountNameAndMenuSupport.field_b.nextInt(), 25251);
              NightmareMissionScript.field_s.writeInt(AccountNameAndMenuSupport.field_b.nextInt(), 25251);
              NightmareMissionScript.field_s.writeCircumfixedString(110, var14);
              NightmareMissionScript.field_s.writeCircumfixedString(110, var8);
              var15 = (CharSequence) ((Object) param5);
              NightmareMissionScript.field_s.writeCircumfixedString(83, AccountNameAndMenuSupport.normalizeAccountNameForRequest((byte) 104, var15));
              NightmareMissionScript.field_s.writeShort((byte) -121, param0);
              NightmareMissionScript.field_s.writeByte(81, param6);
              NightmareMissionScript.field_s.writeByte(88, var9);
              AccountRequestIdentifier.field_b.writeByte(94, 18);
              AccountRequestIdentifier.field_b.field_i = AccountRequestIdentifier.field_b.field_i + 2;
              var10 = AccountRequestIdentifier.field_b.field_i;
              var11_ref_StringLifetime3 = PendingScoreLookup.readSavedAppletSettings(-120, BufferedRandomAccessFile.getActiveApplet(-1));
              if (var11_ref_StringLifetime3 == null) {
                var11_ref_StringLifetime3 = "";
              }
              AccountRequestIdentifier.field_b.writeString(var11_ref_StringLifetime3, 0);
              AccountValidationAndPacketSupport.writeCredentialBufferPayload(AccountRequestIdentifier.field_b, GuestPlayConfirmationForm.field_L, 0, NetworkArchiveRequest.field_z, NightmareMissionScript.field_s);
              AccountRequestIdentifier.field_b.patchShortLength(true, AccountRequestIdentifier.field_b.field_i - var10);
            } else {
              NightmareMissionScript.field_s.field_i = 0;
              NightmareMissionScript.field_s.writeInt(AccountNameAndMenuSupport.field_b.nextInt(), 25251);
              NightmareMissionScript.field_s.writeInt(AccountNameAndMenuSupport.field_b.nextInt(), 25251);
              stackIn_14_0 = NightmareMissionScript.field_s;
              stackIn_14_1 = 124;
              if (param2.shouldIncludeInLookup((byte) -80)) {
                stackIn_15_2 = var14;
              } else {
                stackIn_15_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_14_0).writeCircumfixedString(stackIn_14_1, stackIn_15_2);
              stackIn_17_0 = NightmareMissionScript.field_s;
              stackIn_17_1 = 36;
              if (param4.shouldIncludeInLookup((byte) -80)) {
                stackIn_18_2 = var8;
              } else {
                stackIn_18_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_17_0).writeCircumfixedString(stackIn_17_1, stackIn_18_2);
              AccountRequestIdentifier.field_b.writeByte(86, 16);
              AccountRequestIdentifier.field_b.field_i = AccountRequestIdentifier.field_b.field_i + 1;
              var9 = AccountRequestIdentifier.field_b.field_i;
              AccountValidationAndPacketSupport.writeCredentialBufferPayload(AccountRequestIdentifier.field_b, GuestPlayConfirmationForm.field_L, 0, NetworkArchiveRequest.field_z, NightmareMissionScript.field_s);
              AccountRequestIdentifier.field_b.patchByteLength(-var9 + AccountRequestIdentifier.field_b.field_i, -19720);
            }
            RichTextLayout.flushOutgoingGamePackets(-1, -22370);
            HuffmanDecoder.field_a = GameMenuController.field_r;
          }
          if (GameMenuController.field_r == HuffmanDecoder.field_a &&
            GameMenuController.readPendingGameSocketBytes((byte) 33, 1)) {
            var9Lifetime1 = AsyncUrlDownload.field_g.readUnsignedByte(32270);
            AsyncUrlDownload.field_g.field_i = 0;
            if (var9Lifetime1 >= 100 &&
              105 >= var9Lifetime1) {
              CanvasInputAndScoreSubmissionSupport.field_a = new String[var9Lifetime1 - 100];
              HuffmanDecoder.field_a = StartupProgressAndMeshMaterials.field_b;
            } else {
              if (var9Lifetime1 == 248) {
                RichTextWidget.setAppletStartupMarker(BufferedRandomAccessFile.getActiveApplet(-1), 0);
                PasswordTextWidgetRenderer.field_x = ArchiveSourceManager.field_g;
                MenuWidget.closeGameConnection((byte) 119);
                AlphaWidgetContainer.field_C = false;
                stackIn_36_0 = var9Lifetime1;
                return stackIn_36_0;
              }
              if (99 == var9Lifetime1) {
                GameMenuController.readPendingGameSocketBytes((byte) 33, NightmareMissionScript.getEmailAvailabilityReplySize((byte) -79));
                EmailAvailabilityRequest.field_h = new Boolean(ViewportSizingController.readAccountResponseFlag(0, AsyncUrlDownload.field_g));
                AsyncUrlDownload.field_g.field_i = 0;
              } else {
                HuffmanDecoder.field_a = AccountHandshakeAndMissionMusic.field_c;
                ImageProducerRasterBuffer.field_k = var9Lifetime1;
                PendingScoreSubmission.field_q = -1;
              }
            }
          }
          if (HuffmanDecoder.field_a == StartupProgressAndMeshMaterials.field_b) {
            var9Lifetime2 = 2;
            if (GameMenuController.readPendingGameSocketBytes((byte) 33, var9Lifetime2)) {
              var10Lifetime1 = AsyncUrlDownload.field_g.readUnsignedShort(8);
              AsyncUrlDownload.field_g.field_i = 0;
              if (GameMenuController.readPendingGameSocketBytes((byte) 33, var10Lifetime1)) {
                var11 = CanvasInputAndScoreSubmissionSupport.field_a.length;
                for (var12 = 0; var12 < var11; var12++) {
                  CanvasInputAndScoreSubmissionSupport.field_a[var12] = AsyncUrlDownload.field_g.readCircumfixedString(-31298);
                }
                MenuWidget.closeGameConnection((byte) 98);
                AlphaWidgetContainer.field_C = false;
                stackIn_46_0 = var11 + 100;
                return stackIn_46_0;
              }
            }
          }
          if (HuffmanDecoder.field_a == AccountHandshakeAndMissionMusic.field_c &&
            ClientAwtAndPacketSupport.readPendingGamePacketPayload(13372)) {
            if (255 == ImageProducerRasterBuffer.field_k) {
              var9_ref_String = AsyncUrlDownload.field_g.readNullableString((byte) 28);
              if (var9_ref_String != null) {
                ResourceArchive.writeSettingsCookie((byte) 98, BufferedRandomAccessFile.getActiveApplet(-1), var9_ref_String);
              }
            } else {
              PasswordTextWidgetRenderer.field_x = AsyncUrlDownload.field_g.readString(32);
            }
            MenuWidget.closeGameConnection((byte) 84);
            AlphaWidgetContainer.field_C = false;
            stackIn_57_0 = ImageProducerRasterBuffer.field_k;
            return stackIn_57_0;
          }
          if (null == UiWidget.field_t) {
            if (AlphaWidgetContainer.field_C) {
              if (PendingBinarySubmission.getGameConnectionElapsedMillis(true) <= 30000L) {
                PasswordTextWidgetRenderer.field_x = IntrusiveDequeCursor.field_d;
              } else {
                PasswordTextWidgetRenderer.field_x = DropTargetWidgetContainer.field_H;
              }
              AlphaWidgetContainer.field_C = false;
              stackIn_65_0 = 249;
              return stackIn_65_0;
            }
            var9Lifetime3 = DualLinkNodeHashTable.field_c;
            DualLinkNodeHashTable.field_c = GzipDecompressor.field_b;
            AlphaWidgetContainer.field_C = true;
            GzipDecompressor.field_b = var9Lifetime3;
          }
          stackIn_67_0 = -1;
          return stackIn_67_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_70_0 = var7;
          stackIn_70_1 = new StringBuilder().append("lb.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_71_2 = "null";
          } else {
            stackIn_71_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          stackIn_76_1 = ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',');
          if (param5 == null) {
            stackIn_77_2 = "null";
          } else {
            stackIn_77_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_70_0), ((StringBuilder) (Object) stackIn_76_1).append(stackIn_77_2).append(',').append(param6).append(')').toString());
        }
    }

    static {
        field_c = "CLICK TO BEGIN";
    }
}
