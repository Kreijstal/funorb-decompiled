/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IncomingChatAndAccountDialog {
    static AccountCreationPhaseAndText field_a;

    final static void showAccountRegistrationPanel(int param0) {
        int var1 = -66 % ((param0 + 11) / 59);
        BufferedSocket.field_g = new AccountRegistrationPanel();
        CachedArchiveSource.field_h.replaceContent(20317, BufferedSocket.field_g);
    }

    final static ChatRecordAndNameSuggestionText readIncomingChatRecord(int param0, boolean param1) {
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
        var7 = StarCannon.field_A;
        var8 = RichTextLayout.field_p;
        var2 = var8;
        var3 = var8.readUnsignedByte(7909);
        if (param0 != 13607) {
          return (ChatRecordAndNameSuggestionText) null;
        }
        AccountRequestState.field_e = var3 & 127;
        stackIn_5_0 = ((var3 & 128) != 0);
        ConfirmedEmailAvailabilityValidator.field_r = stackIn_5_0;
        RegistrationAndArchiveErrorText.field_i = var8.readUnsignedByte(7909);
        IndexedSpriteState.field_d = var8.readLong((byte) 5);
        if (AccountRequestState.field_e == 2) {
          GameTitleAndFullscreenText.field_f = var8.readUnsignedShort(-1174051992);
          AwtRasterBuffer.field_e = var8.readUnsignedMedium(127);
        } else {
          GameTitleAndFullscreenText.field_f = 0;
          AwtRasterBuffer.field_e = 0;
        }
        stackIn_11_0 = (1 != var8.readUnsignedByte(7909)) ? 0 : 1;
        var4 = stackIn_11_0;
        CharacterEncodingAndFrameState.field_d = var8.readString(-117);
        if (var4 != 0) {
          ChatRecordAndNameSuggestionText.field_e = var8.readString(-72);
        } else {
          ChatRecordAndNameSuggestionText.field_e = CharacterEncodingAndFrameState.field_d;
        }
        if (1 == AccountRequestState.field_e) {
          var8.readUnsignedShort(-1174051992);
          var8.readString(-95);
        } else {
          if (AccountRequestState.field_e == 4) {
            var8.readUnsignedShort(-1174051992);
            var8.readString(-95);
          }
        }
        if (!param1) {
          EmailLoginCredentials.field_e = UtcCalendarAndPacketHelpers.readHuffmanCompressedText(var8, 80, 0);
          RichTextLayout.field_o = null;
          return new ChatRecordAndNameSuggestionText(param1);
        }
        var5 = var8.readUnsignedShort(param0 - 1174065599);
        try {
          var9 = LabeledWidgetContainer.field_C.loadQuickChatPhrase(var5, -32769);
          EmailLoginCredentials.field_e = var9.formatPhrasePreview(-95);
          if (ChatRecordAndNameSuggestionText.field_e.equals(AccountIdentifierAndBytePoolState.field_i)) {
            stackIn_24_0 = null;
          } else {
            stackIn_24_0 = var9.field_s;
          }
          RichTextLayout.field_o = stackIn_24_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          ClientErrorReportingAndSignupText.reportClientError((Throwable) ((Object) var6), "CC1", (byte) 81);
          RichTextLayout.field_o = null;
          EmailLoginCredentials.field_e = null;
          return new ChatRecordAndNameSuggestionText(param1);
        }
        return new ChatRecordAndNameSuggestionText(param1);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 < 70) {
          field_a = (AccountCreationPhaseAndText) null;
        }
    }

    static {
        field_a = new AccountCreationPhaseAndText();
    }
}
