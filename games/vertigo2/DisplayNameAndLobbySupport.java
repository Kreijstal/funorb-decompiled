/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DisplayNameAndLobbySupport {
    static boolean field_c;
    static String field_a;
    static String field_d;
    static int field_b;

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        field_a = null;
        if (!param0) {
          field_a = (String) null;
        }
    }

    final static void fillRasterColumn(int param0, byte param1, int param2, int param3, int param4) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var7 = 0;
        int var5_intLifetime1;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param1 >= 0) {
            return;
          }
          if (param4 >= param2) {
            for (var5_int = param2; param4 > var5_int; var5_int++) {
              HighscoreSummaryRow.field_e[var5_int][param0] = param3;
            }
            return;
          }
          var7 = param4;
          var5_intLifetime1 = var7;
          while (param2 > var7) {
            HighscoreSummaryRow.field_e[var7][param0] = param3;
            var7++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var5), "ce.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static boolean pollGameConnectionRequest(byte param0, boolean param1) {
        long dupTemp$2 = 0L;
        int var2;
        if (null == PlayerAvatarRenderer.field_q) {
          PlayerAvatarRenderer.field_q = ArchiveSourceManager.field_g.requestSocket(-121, DisplayMode.field_d, CrossPatternTextureFilter.field_y);
        }
        if (PlayerAvatarRenderer.field_q.status == 0) {
          return false;
        }
        dupTemp$2 = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(99);
        LinearRemapTextureFilter.field_H = dupTemp$2;
        LobbyAndLoginResources.field_b = dupTemp$2;
        var2 = 67 % ((param0 - 60) / 39);
        if (1 != PlayerAvatarRenderer.field_q.status) {
        }
        ProxyAuthenticationRequiredException.field_d = NodeHashTableIterator.field_h;
        PlayerAvatarRenderer.field_q = null;
        return true;
    }

    final static String getDisplayNameCharacterError(byte param0, boolean param1, CharSequence param2) {
        String var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        String stackIn_3_0 = null;
        String stackIn_8_0 = null;
        Object stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          var3 = StripePatternTextureFilter.getDisplayNameFormatError(param2, false, param1);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          var4 = 0;
          while (true) {
            if (var4 >= param2.length()) {
              if (param0 < -112) {
                return null;
              }
              field_d = (String) null;
              stackIn_13_0 = null;
              return (String) (stackIn_13_0);
            }
            if (DiagonalWaveTextureFilter.isAllowedDisplayNameCharacter(param2.charAt(var4), (byte) 123)) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_8_0 = QuickChatCategoryDefinition.field_w;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("ce.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void insertSortedLobbyRoom(boolean param0, LobbyRoom param1) {
        LobbyRoom var2 = null;
        int var3 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          param1.unlink(2);
          if (!param0) {
            field_b = -90;
          }
          var2 = (LobbyRoom) (CachedMaterialTextureSource.field_p.beginBackward((byte) 100));
          while (var2 != null) {
            if (var2.sortsBeforeLobbyRoom(true, param1)) {
              var2 = (LobbyRoom) (CachedMaterialTextureSource.field_p.nextBackward(25));
              continue;
            }
            break;
          }
          if (var2 == null) {
            CachedMaterialTextureSource.field_p.addFirst(param1, false);
          } else {
            QuickChatPhraseArchive.insertNodeBefore(param1, var2, 18724);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_13_0 = var2_ref;
          stackIn_13_1 = new StringBuilder().append("ce.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    static {
        field_a = "Enter name of friend to delete from list";
        field_d = "Unable to add friend - system busy";
        field_b = 480;
    }
}
