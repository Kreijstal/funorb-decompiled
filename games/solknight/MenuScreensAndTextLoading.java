/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuScreensAndTextLoading {
    static MenuScreen[] screens;
    private static String field_e;
    static String field_a;
    static int field_b;
    static int field_c;

    final static byte[] readNamedClientTextBytes(String param0, int param1) {
        RuntimeException var2 = null;
        byte[] stackIn_2_0 = null;
        byte[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 4) {
            stackIn_4_0 = SoundCache.field_e.getFileByName(4, "", param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (byte[]) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("vd.A(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static AccountReplyAndRasterState readIncomingChatRecord(int param0, boolean param1) {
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
        QuickChatPhraseDefinition var9 = null;
        var7 = SolKnight.field_L ? 1 : 0;
        var8 = AlphaWidgetContainer.field_N;
        var2 = var8;
        var3 = var8.readUnsignedByte(255);
        stackIn_3_0 = ((var3 & 128) != 0);
        SimpleModeAndTextSupport.field_e = stackIn_3_0;
        ProxySocketConnector.field_m = 127 & var3;
        DropTargetWidgetContainer.field_I = var8.readUnsignedByte(255);
        WhirlpoolAndAccountRequestState.field_b = var8.readLong(10526);
        if (ProxySocketConnector.field_m != 2) {
          AccountAndGameInputState.field_c = 0;
          MenuAndCacheResources.field_b = 0;
        } else {
          MenuAndCacheResources.field_b = var8.readUnsignedShort(-127);
          AccountAndGameInputState.field_c = var8.readUnsignedMedium(false);
        }
        stackIn_9_0 = (var8.readUnsignedByte(255) != 1) ? 0 : 1;
        var4 = stackIn_9_0;
        field_e = var8.readString(40);
        if (var4 != 0) {
          field_a = var8.readString(112);
        } else {
          field_a = field_e;
        }
        if (1 == ProxySocketConnector.field_m) {
          var8.readUnsignedShort(-117);
          var8.readString(27);
        } else {
          if (4 == ProxySocketConnector.field_m) {
            var8.readUnsignedShort(-117);
            var8.readString(27);
          }
        }
        if (!param1) {
          SavedAccountTextState.field_a = TextFieldValidator.readHuffmanCompressedText(var8, 80, false);
          RegistrationAgreementPane.field_G = null;
        } else {
          var5 = var8.readUnsignedShort(12);
          try {
            var9 = SpriteBackedWidgetStyle.field_f.loadQuickChatPhrase((byte) -109, var5);
            SavedAccountTextState.field_a = var9.getPreviewText((byte) 100);
            if (!field_a.equals(ArchiveSourceManager.field_g)) {
              stackIn_22_0 = var9.field_n;
            } else {
              stackIn_22_0 = null;
            }
            RegistrationAgreementPane.field_G = stackIn_22_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            ThreePieceFrameSprites.reportClientError((Throwable) ((Object) var6), "CC1", 1);
            RegistrationAgreementPane.field_G = null;
            SavedAccountTextState.field_a = null;
          }
        }
        var5 = -3 / ((-23 - param0) / 57);
        return new AccountReplyAndRasterState(param1);
    }

    final static String decodeCp1252String(byte[] param0, int param1, int param2, int param3) {
        int var6 = 0;
        int incrementValue$0 = 0;
        char[] var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var9 = 0;
        char[] var10 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        int var8 = 0;
        var9 = SolKnight.field_L ? 1 : 0;
        try {
          if (param3 != 160) {
            MenuScreensAndTextLoading.clearStaticReferences((byte) 114);
          }
          var10 = new char[param2];
          var4 = var10;
          var5 = 0;
          for (var6 = 0; var6 < param2; var6++) {
            var7 = param0[var6 + param1] & 255;
            if (var7 != 0) {
              if (var7 >= 128 &&
                var7 < 160) {
                var8 = RichTextLayout.field_e[-128 + var7];
                if (var8 == 0) {
                  var8 = 63;
                }
                var7 = var8;
              }
              incrementValue$0 = var5;
              var5++;
              var10[incrementValue$0] = (char)var7;
            }
          }
          stackIn_17_0 = new String(var10, 0, var5);
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_20_0 = var4_ref;
          stackIn_20_1 = new StringBuilder().append("vd.D(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 <= 9) {
          field_e = (String) null;
        }
        screens = null;
        field_a = null;
    }

    static {
        screens = new MenuScreen[10];
    }
}
