/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatPacketDecoder {
    static int field_b;
    static int[] field_a;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        if (param0) {
          field_a = (int[]) null;
        }
    }

    final static AccountRequestValue createIdentifierRequestValue(boolean param0) {
        String var1 = ClientStateMarker.getCurrentAccountIdentifier(param0);
        if (var1 != null &&
          0 <= var1.indexOf('@')) {
          var1 = "";
        }
        return new AccountRequestValue(ClientStateMarker.getCurrentAccountIdentifier(false), DualLinkNode.shouldSendAccountName((byte) 81));
    }

    final static PendingAchievementSubmission queueAchievementSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        PendingAchievementSubmission var8 = new PendingAchievementSubmission(param5, param4, param7, param3, param2, param0);
        AchievementSubmissionQueue.field_a.addLast(param1 - 11680, var8);
        if (param1 == 11803) {
          PendingAchievementQuery.writeRequestPacketWithChecksum(param6, var8, 1);
          return var8;
        }
        ChatPacketDecoder.createIdentifierRequestValue(false);
        PendingAchievementQuery.writeRequestPacketWithChecksum(param6, var8, 1);
        return var8;
    }

    final static ChatMessage decodeIncomingChatMessage(int param0, boolean param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_22_0 = null;
        Throwable decompiledCaughtException = null;
        BitPacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        QuickChatPhrase var9 = null;
        var7 = Lexicominos.field_L ? 1 : 0;
        var8 = IntroAnimationDecoder.field_a;
        var2 = var8;
        var3 = var8.readUnsignedByte(true);
        stackIn_3_0 = ((128 & var3) != param0);
        EmailValidationError.field_a = stackIn_3_0;
        LoginCredentials.field_a = var3 & 127;
        EditableTextField.field_E = var8.readUnsignedByte(true);
        LabeledWidgetContainer.field_P = var8.readLong((byte) 8);
        if (2 != LoginCredentials.field_a) {
          WhirlpoolHasher.field_c = 0;
          PcmOutputWorker.field_g = 0;
        } else {
          PcmOutputWorker.field_g = var8.readUnsignedShort(-1698573656);
          WhirlpoolHasher.field_c = var8.readUnsignedMedium(86);
        }
        stackIn_9_0 = (1 != var8.readUnsignedByte(true)) ? 0 : 1;
        var4 = stackIn_9_0;
        DefaultTextWidgetRenderer.field_k = var8.readString(false);
        if (var4 != 0) {
          GzipDecompressor.field_c = var8.readString(false);
        } else {
          GzipDecompressor.field_c = DefaultTextWidgetRenderer.field_k;
        }
        if (1 == LoginCredentials.field_a) {
          var8.readUnsignedShort(-1698573656);
          var8.readString(false);
        } else {
          if (LoginCredentials.field_a == 4) {
            var8.readUnsignedShort(-1698573656);
            var8.readString(false);
          }
        }
        if (!param1) {
          HalfBlendTriangleRasterizer.field_b = TileDropComponent.readHuffmanCompressedText(80, -22651, var8);
          PackedWordDictionary.field_d = null;
          return new ChatMessage(param1);
        }
        var5 = var8.readUnsignedShort(-1698573656);
        try {
          var9 = GameOverlayRenderer.field_d.getPhrase(param0 + 27467, var5);
          HalfBlendTriangleRasterizer.field_b = var9.getPreviewText(-97);
          if (GzipDecompressor.field_c.equals(SliderWidgetPainter.field_c)) {
            stackIn_22_0 = null;
          } else {
            stackIn_22_0 = var9.field_r;
          }
          PackedWordDictionary.field_d = stackIn_22_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          HyperlinkWidgetPainter.reportClientError("CC1", (Throwable) ((Object) var6), 1);
          PackedWordDictionary.field_d = null;
          HalfBlendTriangleRasterizer.field_b = null;
          return new ChatMessage(param1);
        }
        return new ChatMessage(param1);
    }

    static {
        field_a = new int[8192];
    }
}
