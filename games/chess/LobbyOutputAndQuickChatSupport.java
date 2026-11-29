/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LobbyOutputAndQuickChatSupport {
    static String field_f;
    static String[] field_b;
    static int field_g;
    static boolean field_e;
    static String field_h;
    static String field_d;
    static String field_a;
    static int field_c;

    final static boolean handleQuickChatMenuKey(int param0, int param1, int param2) {
        if (AccountRequestText.field_a == 13) {
          MusicPatch.closeActiveQuickChatMenu(-87);
          return true;
        }
        if (102 == AccountRequestText.field_a) {
          LobbyTextIconWidget.field_Fb.closeQuickChatSubmenu(-70);
          return true;
        }
        if (param0 < 1) {
          LobbyOutputAndQuickChatSupport.handleQuickChatMenuKey(-29, -66, -74);
          if (null == LobbyTextIconWidget.field_Fb) {
            return false;
          }
          if (LobbyTextIconWidget.field_Fb.handleQuickChatKeyboardShortcut((byte) -63, param2, param1)) {
            return true;
          }
          return false;
        }
        if (null == LobbyTextIconWidget.field_Fb) {
          return false;
        }
        if (LobbyTextIconWidget.field_Fb.handleQuickChatKeyboardShortcut((byte) -63, param2, param1)) {
          return true;
        }
        return false;
    }

    public static void clearLobbyOutputAndChatResources(int param0) {
        field_d = null;
        field_h = null;
        field_f = null;
        field_b = null;
        if (param0 == 102) {
          field_a = null;
          return;
        }
        String var2 = (String) null;
        LobbyOutputAndQuickChatSupport.readLocalizedGameTextBytes((byte) 46, (String) null);
        field_a = null;
    }

    final static void flushLobbyPackets(int param0, byte param1) {
        try {
          IOException iOException = null;
          int var2 = 0;
          Throwable decompiledCaughtException = null;
          var2 = 94 / ((16 - param1) / 37);
          if (ArchiveIndex.field_a != null && (param0 < 0 ||
            ConnectionStageAndAccountUiSupport.field_f == NodeHashTableIterator.field_e)) {
            if (EditableTextField.field_U.position == 0 &&
              (10000L + SpriteStateButton.field_t) < ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2)) {
              EditableTextField.field_U.writeCipheredByte(param0, -105);
            }
            if (EditableTextField.field_U.position > 0) {
              try {
                ArchiveIndex.field_a.queueWrite(0, EditableTextField.field_U.position, (byte) -92, EditableTextField.field_U.data);
                SpriteStateButton.field_t = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                ImageProducerRasterBuffer.closeLobbySocket(65280);
              }
              EditableTextField.field_U.position = 0;
            }
            return;
          }
          EditableTextField.field_U.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static byte[] readLocalizedGameTextBytes(byte param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 41) {
            field_d = (String) null;
          }
          stackIn_3_0 = ClientOverlayAndReplySupport.field_e.getFileByName("", 30045, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("vh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_f = "2D MODE";
        field_h = "Set up new game";
        field_a = "You have been removed from <%0>'s game.";
        field_d = "Options";
        field_b = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
