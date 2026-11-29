/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscorePlayerEntry {
    static IndexedSprite field_e;
    boolean field_g;
    static String field_f;
    String field_h;
    static String field_c;
    String field_d;
    static String field_i;
    static LobbyWidget field_b;
    static String field_j;
    static LobbyWidget field_a;

    final static RgbSprite[] loadSpriteFramesByName(ResourceArchive param0, String param1, int param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite[] stackIn_2_0 = null;
        RgbSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param0.getGroupIdByName(param3, 0);
          if (param2 != 2993) {
            stackIn_2_0 = (RgbSprite[]) null;
            return stackIn_2_0;
          }
          var5 = param0.getFileIdByName(param1, 7, var4_int);
          stackIn_4_0 = IntrusiveDequeIterator.loadSpriteFramesById(var5, var4_int, (byte) 108, param0);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("ao.B(");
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
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static int fitPopupWidth(int param0, boolean param1, int param2, int param3) {
        if (param2 + param0 <= SoftwareRasterizer.field_h) {
          return param2;
        }
        if (!param1) {
          HighscorePlayerEntry.clearStaticReferences(5);
          if (param2 - (-param3 + param0) >= 0) {
            return param2 - (-param3 + param0);
          }
          return SoftwareRasterizer.field_h - param0;
        }
        if (param2 - (-param3 + param0) >= 0) {
          return param2 - (-param3 + param0);
        }
        return SoftwareRasterizer.field_h - param0;
    }

    final static void shutdownAppletClient(int param0) {
        SpriteDecodeAndDisplaySupport.exitFullscreen(true);
        if (DirectByteStorage.field_h != null) {
          IntrusiveNodeHashTable.detachCanvasInputListeners(DirectByteStorage.field_h, (byte) -114);
        }
        MouseInputHandler.clearGlobalKeyboardInputHandler(76);
        if (param0 != -25220) {
          field_i = (String) null;
          AccountResultAndMouseInputState.clearMouseInputHandler((byte) -72);
          BrowserLoginMethod.closeArchiveAndCacheServices((byte) -91);
          if (ChessBoardAndScoreSupport.isLobbyConnectionReady(param0 ^ 25329)) {
            EditableTextField.field_U.writeCipheredByte(1, param0 ^ 25285);
            LobbyOutputAndQuickChatSupport.flushLobbyPackets(0, (byte) -58);
            ImageProducerRasterBuffer.closeLobbySocket(65280);
            return;
          }
          ImageProducerRasterBuffer.closeLobbySocket(65280);
          return;
        }
        AccountResultAndMouseInputState.clearMouseInputHandler((byte) -72);
        BrowserLoginMethod.closeArchiveAndCacheServices((byte) -91);
        if (!ChessBoardAndScoreSupport.isLobbyConnectionReady(param0 ^ 25329)) {
          ImageProducerRasterBuffer.closeLobbySocket(65280);
          return;
        }
        EditableTextField.field_U.writeCipheredByte(1, param0 ^ 25285);
        LobbyOutputAndQuickChatSupport.flushLobbyPackets(0, (byte) -58);
        ImageProducerRasterBuffer.closeLobbySocket(65280);
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_j = null;
        field_i = null;
        field_b = null;
        if (param0 == 1) {
          field_c = null;
          field_f = null;
          field_a = null;
          return;
        }
    }

    static {
        field_i = "Warning: if you quit, you will lose any game you are in the middle of!";
        field_f = "Password is valid";
        field_j = "Player";
        field_c = "Sound: ";
    }
}
