/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    final static ChatMessageRecord readChatMessagePacket(boolean param0, int param1) {
        boolean stackIn_5_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        BitPacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = TrackController.field_F ? 1 : 0;
        if (param1 != 21552) {
          return (ChatMessageRecord) null;
        }
        var8 = HyperlinkRenderer.field_a;
        var2 = var8;
        var3 = var8.readUnsignedByte(16383);
        IndexedSpriteState.field_e = 127 & var3;
        stackIn_5_0 = (0 != (128 & var3));
        ClientException.field_b = stackIn_5_0;
        NodeHashTable.field_h = var8.readUnsignedByte(16383);
        LogoMaterialsAndBase37Alphabet.field_a = var8.readLong((byte) 84);
        if (IndexedSpriteState.field_e == 2) {
          ClientAudioAndAccountSetup.field_d = var8.readUnsignedShort((byte) -124);
          PlayerNameAndScoreState.field_c = var8.readUnsignedMedium(8);
        } else {
          PlayerNameAndScoreState.field_c = 0;
          ClientAudioAndAccountSetup.field_d = 0;
        }
        stackIn_11_0 = (var8.readUnsignedByte(16383) != 1) ? 0 : 1;
        var4 = stackIn_11_0;
        FrameTimingAndBoardControlState.field_c = var8.readString(0);
        if (var4 != 0) {
          GameMenuText.field_b = var8.readString(0);
        } else {
          GameMenuText.field_b = FrameTimingAndBoardControlState.field_c;
        }
        if (IndexedSpriteState.field_e == 1) {
          var8.readUnsignedShort((byte) -117);
          var8.readString(0);
        } else {
          if (IndexedSpriteState.field_e == 4) {
            var8.readUnsignedShort((byte) -117);
            var8.readString(0);
          }
        }
        if (!param0) {
          PcmSoundEffectVolumeEntry.field_l = NameSuggestionsPanel.readHuffmanCompressedText(-101, var8, 80);
          NetworkArchiveRequest.field_A = null;
          return new ChatMessageRecord(param0);
        }
        var5 = var8.readUnsignedShort((byte) -67);
        try {
          var9 = CameraDepthAndAccountState.field_a.getQuickChatPhrase(98, var5);
          PcmSoundEffectVolumeEntry.field_l = var9.formatPhrasePreview((byte) 2);
          if (GameMenuText.field_b.equals(IntrusiveDequeCursor.field_a)) {
            stackIn_24_0 = null;
          } else {
            stackIn_24_0 = var9.field_r;
          }
          NetworkArchiveRequest.field_A = stackIn_24_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          WeightedObjectCache.reportClientError((Throwable) ((Object) var6), param1 ^ 21552, "CC1");
          PcmSoundEffectVolumeEntry.field_l = null;
          NetworkArchiveRequest.field_A = null;
          return new ChatMessageRecord(param0);
        }
        return new ChatMessageRecord(param0);
    }

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final void replaceContent(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.replaceContent(param0, -77);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("pj.O(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final static IndexedSprite loadFirstIndexedSpriteById(Archive param0, int param1, int param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_5_0 = null;
        IndexedSprite stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!ArchiveLoadingProgress.decodeArchivedSpriteSheet(param1, param0, 1, param3)) {
            return null;
          }
          if (param2 < -123) {
            stackIn_7_0 = PendingReflectionCheck.buildFirstDecodedIndexedSprite((byte) 106);
            return stackIn_7_0;
          }
          stackIn_5_0 = (IndexedSprite) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("pj.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
    }
}
