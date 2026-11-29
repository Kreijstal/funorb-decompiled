/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateBase37LoginCredentials extends Base37LoginCredentials {
    static int field_k;

    final LoginCredentialKind getCredentialKind(int param0) {
        if (param0 != 160) {
          field_k = -55;
          return RichTextWidget.field_J;
        }
        return RichTextWidget.field_J;
    }

    final static void writeSavedDataQueryPacket(int param0, int param1) {
        CipheredBitPacketBuffer var2 = StandardContentDialog.field_fb;
        var2.writeCipheredByte(param1, 950);
        var2.writeByte(false, param0);
        var2.writeByte(false, 0);
    }

    AlternateBase37LoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final static ChatMessage readChatMessagePacket(boolean param0, byte param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_23_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        Exception var7 = null;
        int var8 = 0;
        CipheredBitPacketBuffer var9 = null;
        QuickChatPhrase var10 = null;
        var8 = stellarshard.field_B;
        var9 = EditableTextField.field_N;
        var3 = var9.readUnsignedByte(4);
        ValidationStatusIcon.field_J = var3 & 127;
        stackIn_3_0 = ((var3 & 128) != 0);
        HighscoreResponseHandler.field_d = stackIn_3_0;
        CipheredBitPacketBuffer.field_t = var9.readUnsignedByte(4);
        StartupFrameResources.field_d = var9.readLong(0);
        if (ValidationStatusIcon.field_J != 2) {
          PasswordFieldRenderer.field_w = 0;
          Bzip2State.field_y = 0;
        } else {
          Bzip2State.field_y = var9.readUnsignedShort((byte) 79);
          PasswordFieldRenderer.field_w = var9.readUnsignedMedium(true);
        }
        stackIn_9_0 = (var9.readUnsignedByte(4) != 1) ? 0 : 1;
        var4 = stackIn_9_0;
        StrongObjectCacheEntry.field_z = var9.readString((byte) 122);
        var5 = -101 % ((param1 - 46) / 36);
        if (var4 == 0) {
          FullscreenFrameFactory.field_d = StrongObjectCacheEntry.field_z;
        } else {
          FullscreenFrameFactory.field_d = var9.readString((byte) 110);
        }
        if (ValidationStatusIcon.field_J == 1) {
          var9.readUnsignedShort((byte) 105);
          var9.readString((byte) 106);
        } else {
          if (ValidationStatusIcon.field_J == 4) {
            var9.readUnsignedShort((byte) 105);
            var9.readString((byte) 106);
          }
        }
        if (!param0) {
          IntrusiveDequeCursor.field_b = StartupUiState.readHuffmanCompressedText(false, 80, var9);
          NanoFrameTimer.field_k = null;
          return new ChatMessage(param0);
        }
        var6 = var9.readUnsignedShort((byte) 62);
        try {
          var10 = PcmResampler.field_e.getQuickChatPhrase(32767, var6);
          IntrusiveDequeCursor.field_b = var10.formatPhrasePreview(0);
          if (!FullscreenFrameFactory.field_d.equals(ArchiveProvider.field_b)) {
            stackIn_23_0 = var10.field_y;
          } else {
            stackIn_23_0 = null;
          }
          NanoFrameTimer.field_k = stackIn_23_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = (Exception) (Object) decompiledCaughtException;
          GameEntity.reportClientError(-105, "CC1", (Throwable) ((Object) var7));
          NanoFrameTimer.field_k = null;
          IntrusiveDequeCursor.field_b = null;
          return new ChatMessage(param0);
        }
        return new ChatMessage(param0);
    }

    static {
    }
}
