/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LoginHandshakeStage {
    static java.util.zip.CRC32 field_b;
    static int field_a;
    static int[] field_c;

    public static void clearChatMetadataAndChecksum(int param0) {
        if (param0 != 32578) {
          LoginHandshakeStage.getLoginTextForState((byte) -121);
          field_c = null;
          field_b = null;
          return;
        }
        field_c = null;
        field_b = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static String getLoginTextForState(byte param0) {
        if (DialWidget.field_B == MultiplayerLeaderboardRequest.field_g) {
          return ProxySocketConnectorFactory.field_a;
        }
        if (param0 > -107) {
          LoginHandshakeStage.clearChatMetadataAndChecksum(-94);
          if (MultiplayerLeaderboardRequest.field_g == RichTextWidget.field_F) {
            return StrongCacheEntry.field_t;
          }
          if (!ViewportSizingController.field_k.isComplete(1000)) {
            return StrongCacheEntry.field_t;
          }
          return ArchiveLoadProgress.field_b;
        }
        if (MultiplayerLeaderboardRequest.field_g == RichTextWidget.field_F) {
          return StrongCacheEntry.field_t;
        }
        if (!ViewportSizingController.field_k.isComplete(1000)) {
          return StrongCacheEntry.field_t;
        }
        return ArchiveLoadProgress.field_b;
    }

    final boolean isActiveLoginStage(int param0) {
        if (param0 > -15) {
          field_a = 89;
          if (HuffmanDecoder.field_g == this) {
            return true;
          }
          if (Platform.field_e != this) {
            return GameLoginHandshake.field_b == this ? true : false;
          }
          return true;
        }
        if (HuffmanDecoder.field_g == this) {
          return true;
        }
        if (Platform.field_e == this) {
          return true;
        }
        if (GameLoginHandshake.field_b != this) {
          return false;
        }
        return true;
    }

    static {
        field_b = new java.util.zip.CRC32();
    }
}
