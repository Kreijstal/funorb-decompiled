/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceGoldOreEditorTool implements MineEditorAction {
    static String field_b;
    static int field_c;
    static LoginCredentials field_d;
    static int field_h;
    static boolean field_e;
    static int field_a;
    static String field_g;
    static int field_f;

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          field_d = (LoginCredentials) null;
          MusicPatchPcmStream.field_x = 2;
          field_a = 1;
          return;
        }
        MusicPatchPcmStream.field_x = 2;
        field_a = 1;
    }

    final static ChatHistoryEntry readIncomingChatRecord(boolean param0, int param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_22_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        CipherPacketBuffer var8 = null;
        QuickChatPhrase var9 = null;
        var7 = MinerDisturbance.field_ab;
        var8 = IncomingGamePacketState.field_a;
        var3 = var8.readUnsignedByte((byte) -54);
        AccountTextInput.field_i = var3 & 127;
        stackIn_3_0 = ((128 & var3) != 0);
        SoundEffectPlayback.field_u = stackIn_3_0;
        LabeledCheckboxRenderer.field_a = var8.readUnsignedByte((byte) -54);
        ProgressRecordSubmission.field_v = var8.readLong(param1 + 120);
        if (AccountTextInput.field_i == 2) {
          ViewportSizingController.field_c = var8.readUnsignedShort(param1 ^ 32);
          MineProgressSupport.field_e = var8.readUnsignedMedium(3);
        } else {
          ViewportSizingController.field_c = 0;
          MineProgressSupport.field_e = 0;
        }
        stackIn_9_0 = (var8.readUnsignedByte((byte) -54) != 1) ? 0 : 1;
        var4 = stackIn_9_0;
        DisplayNameSelectionPanel.field_L = var8.readString(false);
        if (var4 == 0) {
          CrossfadingMidiPcmStream.field_x = DisplayNameSelectionPanel.field_L;
        } else {
          CrossfadingMidiPcmStream.field_x = var8.readString(false);
        }
        if (~AccountTextInput.field_i == param1) {
          var8.readUnsignedShort(-76);
          var8.readString(false);
        } else {
          if (AccountTextInput.field_i == 4) {
            var8.readUnsignedShort(-76);
            var8.readString(false);
          }
        }
        if (!param0) {
          MineEditorTools.field_c = ClientNoticeAndMouseSupport.readHuffmanCompressedText(var8, 80, -27898);
          IntrusiveNode.field_l = null;
          return new ChatHistoryEntry(param0);
        }
        var5 = var8.readUnsignedShort(param1 ^ 50);
        try {
          var9 = AsyncUrlDownload.field_b.getQuickChatPhrase(param1 ^ -25461, var5);
          MineEditorTools.field_c = var9.getPhrasePreviewText(1);
          if (CrossfadingMidiPcmStream.field_x.equals(CheckboxWidget.field_J)) {
            stackIn_22_0 = null;
          } else {
            stackIn_22_0 = var9.field_y;
          }
          IntrusiveNode.field_l = stackIn_22_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          MidiPcmStream.reportClientError((Throwable) ((Object) var6), 1, "CC1");
          MineEditorTools.field_c = null;
          IntrusiveNode.field_l = null;
          return new ChatHistoryEntry(param0);
        }
        return new ChatHistoryEntry(param0);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        if (param0 != 127) {
          return;
        }
        field_g = null;
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = -97 % ((-33 - param0) / 62);
        return "Make Ore Gold";
    }

    final static IndexedSprite[] loadNamedIndexedSpriteFrames(String param0, String param1, ResourceArchive param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite[] stackIn_2_0 = null;
        IndexedSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param2.getGroupIdByName(125, param1);
          if (param3 != 1) {
            stackIn_2_0 = (IndexedSprite[]) null;
            return stackIn_2_0;
          }
          var5 = param2.getFileIdByName(param0, var4_int, -120);
          stackIn_4_0 = FrameTimer.loadIndexedSpriteFramesById(var4_int, param2, param3 ^ 20838, var5);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("tb.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = "Accept";
        field_e = true;
        field_g = "Shaft: Pre-excavated shaft.";
        field_d = null;
    }
}
