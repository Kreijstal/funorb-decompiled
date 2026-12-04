/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IncomingGamePacketReader extends IntrusiveNode {
    static String field_s;
    static CampaignScoreSubmission field_n;
    static String field_o;
    static String field_p;
    static Random field_r;
    static UiPanel field_q;

    private IncomingGamePacketReader() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(int param0) {
        field_p = null;
        field_s = null;
        field_n = null;
        field_q = null;
        field_r = null;
        field_o = null;
        if (param0 != 0) {
          field_r = (Random) null;
          return;
        }
    }

    final static boolean pollIncomingGamePacket(int param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedIncomingPacket var4_ref_hl = null;
        int var4 = 0;
        DelayedIncomingPacket var5 = null;
        int var7 = 0;
        var7 = Vertigo2.field_L ? 1 : 0;
        try {
          if (LinearRemapTextureFilter.field_I != ProxyAuthenticationRequiredException.field_d) {
            return false;
          }
          if (param0 != 0) {
            return true;
          }
          var2_long = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(109);
          if (PacketDelayAndLobbyResources.field_d != 0 &&
            GrayscaleAverageTextureFilter.field_A < 0) {
            var4_ref_hl = (DelayedIncomingPacket) (LeaderboardRequest.field_t.beginBackward((byte) 100));
            if (var4_ref_hl != null &&
              var2_long > var4_ref_hl.field_p) {
              var4_ref_hl.unlink(2);
              LobbyLayoutAndPacketState.field_b = var4_ref_hl.field_n.length;
              SoundCache.field_f.position = 0;
              for (var5_int = 0; LobbyLayoutAndPacketState.field_b > var5_int; var5_int++) {
                SoundCache.field_f.payload[var5_int] = var4_ref_hl.field_n[var5_int];
              }
              NodeHashTableIterator.field_d = HslAdjustmentTextureFilter.field_G;
              HslAdjustmentTextureFilter.field_G = FullscreenAndNameEntrySupport.field_c;
              FullscreenAndNameEntrySupport.field_c = SpriteSheetDecoder.field_f;
              SpriteSheetDecoder.field_f = var4_ref_hl.field_r;
              return true;
            }
          }
          while (true) {
            if (0 > GrayscaleAverageTextureFilter.field_A) {
              SoundCache.field_f.position = 0;
              if (!AccountNameLoginRequest.pollGamePacketBytes(1, (byte) -104)) {
                return false;
              }
              GrayscaleAverageTextureFilter.field_A = SoundCache.field_f.readCipheredByte((byte) 35);
              SoundCache.field_f.position = 0;
              LobbyLayoutAndPacketState.field_b = param1[GrayscaleAverageTextureFilter.field_A];
            }
            if (!AccountResponseAndPendingRequests.pollVariableLengthGamePacket((byte) 113)) {
              return false;
            }
            if (PacketDelayAndLobbyResources.field_d == 0) {
              NodeHashTableIterator.field_d = HslAdjustmentTextureFilter.field_G;
              HslAdjustmentTextureFilter.field_G = FullscreenAndNameEntrySupport.field_c;
              FullscreenAndNameEntrySupport.field_c = SpriteSheetDecoder.field_f;
              SpriteSheetDecoder.field_f = GrayscaleAverageTextureFilter.field_A;
              GrayscaleAverageTextureFilter.field_A = -1;
              return true;
            }
            var4 = PacketDelayAndLobbyResources.field_d;
            if (0.0 != MouseWheelInput.field_e) {
              var4 = (int)((double)var4 + field_r.nextGaussian() * MouseWheelInput.field_e);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedIncomingPacket((long)var4 + var2_long, GrayscaleAverageTextureFilter.field_A, new byte[LobbyLayoutAndPacketState.field_b]);
            for (var6 = 0; LobbyLayoutAndPacketState.field_b > var6; var6++) {
              var5.field_n[var6] = SoundCache.field_f.payload[var6];
            }
            LeaderboardRequest.field_t.addFirst(var5, false);
            GrayscaleAverageTextureFilter.field_A = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_40_0 = var2;
          stackIn_40_1 = new StringBuilder().append("j.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    static {
        field_o = "Starting game...";
        field_n = null;
        field_s = "You have entered another game.";
        field_r = new Random();
    }
}
