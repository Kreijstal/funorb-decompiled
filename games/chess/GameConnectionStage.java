/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class GameConnectionStage {
    static MeshData field_i;
    static String field_c;
    static BitPacketBuffer field_h;
    static String field_f;
    static int field_b;
    static BitmapFont field_a;
    static LobbyWidget field_d;
    static ResourceArchive field_g;
    static int field_e;

    final static void initializeChatHistory(int param0, int param1) {
        LobbyChatMenuState.field_c = 0;
        GzipInflater.field_f = new int[3];
        int var2 = -114 / ((param1 + 25) / 36);
        NodeHashTableIterator.field_i = new LobbyChatMessage[param0 * 15];
        FaceNormal.field_b = param0;
    }

    final boolean canCommunicate(byte param0) {
        if (param0 > -63) {
          return false;
        }
        if (MusicPatchEnvelope.field_j == this) {
          return true;
        }
        if (this == NoticeStyleAndSpriteSupport.field_d) {
          return true;
        }
        if (NodeHashTableIterator.field_e != this) {
          return false;
        }
        return true;
    }

    final static void disposeClientAudioOutputs(int param0) {
        if (param0 == -2919) {
          if (null != AccountNameCheck.field_d) {
            AccountNameCheck.field_d.dispose();
          }
          if (null != SingleChildWidgetContainer.field_F) {
            SingleChildWidgetContainer.field_F.dispose();
          }
          return;
        }
        field_e = 41;
        if (null != AccountNameCheck.field_d) {
          AccountNameCheck.field_d.dispose();
        }
        if (null != SingleChildWidgetContainer.field_F) {
          SingleChildWidgetContainer.field_F.dispose();
        }
    }

    public static void clearGameConnectionStageReferences(byte param0) {
        if (param0 == 77) {
          field_h = null;
          field_f = null;
          field_c = null;
          field_g = null;
          field_a = null;
          field_i = null;
          field_d = null;
          return;
        }
        GameConnectionStage.disposeClientAudioOutputs(-49);
        field_h = null;
        field_f = null;
        field_c = null;
        field_g = null;
        field_a = null;
        field_i = null;
        field_d = null;
    }

    final static boolean readIncomingBytes(int param0, int param1) {
        try {
          if (!(param1 > field_h.position)) {
            return true;
          }
          if (null == ArchiveIndex.field_a) {
            return false;
          }
          int var3 = 64 / ((param0 + 77) / 42);
          int var2_int = ArchiveIndex.field_a.availableBytes(0);
          if (0 < var2_int) {
            if (!(param1 - field_h.position >= var2_int)) {
              var2_int = param1 - field_h.position;
            }
            ArchiveIndex.field_a.readFully(field_h.data, var2_int, (byte) -87, field_h.position);
            GrowableIntArray.field_d = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
            field_h.position = field_h.position + var2_int;
            if (param1 > field_h.position) {
              return false;
            }
            field_h.position = 0;
            return true;
          }
          try {
            if (false) throw (IOException) null;
            if (0 <= var2_int &&
              ValidationStatusWidget.getLoginRequestElapsedMillis((byte) -128) <= 30000L) {
              return false;
            }
            ImageProducerRasterBuffer.closeLobbySocket(65280);
          } catch (IOException iOException) {
            ImageProducerRasterBuffer.closeLobbySocket(65280);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_c = "Player Name: ";
        field_f = "Rating";
    }
}
