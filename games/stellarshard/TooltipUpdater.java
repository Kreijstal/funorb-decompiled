/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipUpdater {
    static int field_a;

    final static Sprite createSolidSquareSprite(int param0, int param1, int param2) {
        int var5 = 0;
        int var6 = stellarshard.field_B;
        int var4 = -71 % ((param1 - 61) / 52);
        Sprite var7 = new Sprite(param2, param2);
        Sprite var3 = var7;
        for (var5 = 0; var3.field_z.length > var5; var5++) {
          var7.field_z[var5] = param0;
        }
        return var3;
    }

    final static void checkCleanupGuard(byte param0) {
        int var1 = 19 % ((38 - param0) / 55);
    }

    final static void updateTooltipState(String param0, byte param1) {
        int stackIn_17_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = stellarshard.field_B;
        try {
          ArchiveRequest.field_v = ArchiveRequest.field_v + 1;
          if (TextLayout.field_b == -1 &&
            -1 == ClientException.field_c) {
            ClientException.field_c = KeyHandler.field_a;
            TextLayout.field_b = StartupUiState.field_e;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param0 != null) {
            decompiledFrameRemainder0 = !(param0.equals(PendingRankingTableRequest.field_m));
          } else {
            decompiledFrameRemainder0 = (null == PendingRankingTableRequest.field_m);
          }
          if (decompiledFrameRemainder0) {
            if (!QuickChatPhraseLoader.field_c) {
              if (BufferedRandomAccessFile.field_g <= ArchiveRequest.field_v) {
                stackIn_17_0 = (ArchiveRequest.field_v < BufferedRandomAccessFile.field_g + NameSuggestionsPanel.field_D) ? 1 : 0;
              } else {
                stackIn_17_0 = 0;
              }
            } else {
              stackIn_17_0 = 0;
            }
            var2_int = stackIn_17_0;
            if (param0 == null) {
              ArchiveRequest.field_v = 0;
            } else {
              if (QuickChatPhraseLoader.field_c) {
                ArchiveRequest.field_v = BufferedRandomAccessFile.field_g;
              } else {
                if (var2_int == 0) {
                  ArchiveRequest.field_v = 0;
                } else {
                  ArchiveRequest.field_v = BufferedRandomAccessFile.field_g;
                }
              }
            }
            LoginIdentifier.field_f = TextLayout.field_b;
            if (param0 == null) {
              if (var2_int != 0) {
                QuickChatPhraseLoader.field_c = true;
              }
            } else {
              QuickChatPhraseLoader.field_c = false;
            }
            LoginCredentialsFactory.field_c = ClientException.field_c;
          }
          if (!QuickChatPhraseLoader.field_c &&
            BufferedRandomAccessFile.field_g > ArchiveRequest.field_v &&
            NineSliceFrame.field_a) {
            LoginIdentifier.field_f = TextLayout.field_b;
            ArchiveRequest.field_v = 0;
            LoginCredentialsFactory.field_c = ClientException.field_c;
          }
          PendingRankingTableRequest.field_m = param0;
          if (QuickChatPhraseLoader.field_c &&
            ArchiveRequest.field_v == AccountDialogInput.field_b) {
            ArchiveRequest.field_v = 0;
            QuickChatPhraseLoader.field_c = false;
          }
          TextLayout.field_b = -1;
          ClientException.field_c = -1;
          if (param1 > 79) {
            return;
          }
          TooltipUpdater.createSolidSquareSprite(-42, 42, 30);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_44_0 = var2;
          stackIn_44_1 = new StringBuilder().append("cl.D(");
          if (param0 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param1).append(')').toString());
        }
    }

    final static byte[] copyBytes(int param0, byte[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        byte[] stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.length;
          var3 = new byte[var2_int];
          ArrayBlockSupport.copyByteRange(param1, param0, var3, 0, var2_int);
          stackIn_1_0 = var3;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("cl.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    static {
        field_a = -1605303501;
    }
}
