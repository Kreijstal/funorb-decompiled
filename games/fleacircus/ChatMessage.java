/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessage {
    private String field_m;
    String field_l;
    static RgbSprite field_f;
    private int field_d;
    static String field_a;
    int field_j;
    int[] field_c;
    static MouseInputHandler field_i;
    private boolean field_k;
    int field_e;
    int field_b;
    private long field_g;
    static BufferedSocket field_h;

    final static SoundEffectPlayback registerSoundEffectPlayback(byte param0, RawPcmStream param1) {
        SoundEffectPlayback var2 = null;
        RuntimeException var2_ref = null;
        SoundEffectPlayback stackIn_2_0 = null;
        SoundEffectPlayback stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 20) {
            stackIn_2_0 = (SoundEffectPlayback) null;
            return stackIn_2_0;
          }
          var2 = new SoundEffectPlayback(param1, param1);
          TutorialAndNoticeDrawing.field_d.addLast(false, var2);
          FleaPositionState.field_f.addChildStream(param1);
          stackIn_4_0 = var2;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_7_0 = var2_ref;
          stackIn_7_1 = new StringBuilder().append("sg.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static boolean isAllowedNameCharacter(char param0, byte param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        char[] var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = fleas.field_A ? 1 : 0;
        try {
          if (Character.isISOControl(param0)) {
            return false;
          }
          if (ClientErrorFormatting.isAsciiLetterOrDigit(param1 + 96, param0)) {
            return true;
          }
          var2 = MidiPcmStream.field_m;
          var3 = 0;
          if (param1 != -95) {
            ChatMessage.readIncomingChatMessage(false, -117);
          }
          while (var2.length > var3) {
            var4 = var2[var3];
            if (~param0 != ~var4) {
              var3++;
              continue;
            }
            return true;
          }
          var2Lifetime1 = LoadingMessageSupport.field_a;
          var3Lifetime1 = 0;
          while (true) {
            if (var3Lifetime1 >= var2Lifetime1.length) {
              return false;
            }
            var4Lifetime1 = var2Lifetime1[var3Lifetime1];
            if (var4Lifetime1 != param0) {
              var3Lifetime1++;
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2_ref), "sg.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static ChatMessage readIncomingChatMessage(boolean param0, int param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = fleas.field_A ? 1 : 0;
        var8 = AccountRequestState.field_a;
        var3 = var8.readUnsignedByte(false);
        stackIn_3_0 = (0 != (var3 & 128));
        HighscoreTableRequest.field_j = stackIn_3_0;
        MarkerSlider.field_N = 127 & var3;
        ContactEntry.field_ob = var8.readUnsignedByte(false);
        AwardListRequests.field_b = var8.readLong(-83);
        if (MarkerSlider.field_N == 2) {
          AgeValidator.field_o = var8.readUnsignedShort((byte) -60);
          WidgetTheme.field_t = var8.readUnsignedMedium(true);
        } else {
          WidgetTheme.field_t = 0;
          AgeValidator.field_o = 0;
        }
        stackIn_9_0 = (var8.readUnsignedByte(false) != 1) ? 0 : 1;
        var4 = stackIn_9_0;
        PcmResampler.field_e = var8.readString(0);
        if (var4 == 0) {
          ArchiveContainerDecoder.field_d = PcmResampler.field_e;
        } else {
          ArchiveContainerDecoder.field_d = var8.readString(0);
        }
        if (MarkerSlider.field_N == 1 ||
          MarkerSlider.field_N == 4) {
          var8.readUnsignedShort((byte) -121);
          var8.readString(0);
        }
        if (param1 < 22) {
          field_f = (RgbSprite) null;
        }
        if (param0) {
          var5 = var8.readUnsignedShort((byte) 59);
          try {
            var9 = DisplayNameSelectionPanel.field_F.getPhraseDefinition(32768, var5);
            SecondaryNodeDeque.field_d = var9.getPhrasePreviewText((byte) 103);
            if (ArchiveContainerDecoder.field_d.equals(PlayerDisplayNameState.field_e)) {
              stackIn_24_0 = null;
            } else {
              stackIn_24_0 = var9.field_z;
            }
            SpriteSheetDecoder.field_c = stackIn_24_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            OutgoingPacketState.reportClientError("CC1", (Throwable) ((Object) var6), 0);
            SpriteSheetDecoder.field_c = null;
            SecondaryNodeDeque.field_d = null;
          }
        } else {
          SecondaryNodeDeque.field_d = AlphaWidgetContainer.readHuffmanCompressedText(var8, 0, 80);
          SpriteSheetDecoder.field_c = null;
        }
        return new ChatMessage(param0);
    }

    final int getChatHistoryCategory(int param0) {
        if (!this.field_k && (this.field_j != 2 ||
          0 >= this.field_d)) {
          if (FramedCheckboxPainter.field_b == this.field_g) {
            return 1;
          }
          if (AccountDialogState.field_i == 2 &&
            UsernameLoginCredentials.hasFriendWithName((byte) 119, this.field_m)) {
            return 1;
          }
          if (param0 == 0) {
            return 0;
          }
          this.getChatHistoryCategory(53);
          return 0;
        }
        return 2;
    }

    public static void clearStaticReferences(int param0) {
        field_i = null;
        field_f = null;
        if (param0 != -3) {
          ChatMessage.clearStaticReferences(-59);
        }
        field_h = null;
        field_a = null;
    }

    private ChatMessage(boolean param0) {
        if (!param0) {
          this.field_c = null;
        } else {
          this.field_c = SpriteSheetDecoder.field_c;
        }
        this.field_j = MarkerSlider.field_N;
        this.field_e = WidgetTheme.field_t;
        this.field_l = SecondaryNodeDeque.field_d;
        this.field_g = AwardListRequests.field_b;
        this.field_b = AgeValidator.field_o;
        this.field_k = HighscoreTableRequest.field_j;
        this.field_m = ArchiveContainerDecoder.field_d;
        this.field_d = ContactEntry.field_ob;
    }

    static {
        field_i = new MouseInputHandler();
    }
}
