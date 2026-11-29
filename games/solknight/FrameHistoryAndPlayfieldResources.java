/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class FrameHistoryAndPlayfieldResources {
    static int field_b;
    static long[] field_d;
    static Sprite field_a;
    static String field_c;
    static boolean field_e;

    final static void readHighscoreResponse(byte param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        LeaderboardTable var4_ref_sd = null;
        int var5 = 0;
        PendingScoreSubmission var6 = null;
        int var6_int = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        BitPacketBuffer var27 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = SolKnight.field_L ? 1 : 0;
        try {
          if (param0 >= -112) {
            field_d = (long[]) null;
          }
          var27 = AlphaWidgetContainer.field_N;
          var2 = var27.readUnsignedByte(255);
          if (var2 == 0) {
            var3 = var27.readUnsignedShort(-109);
            var4_ref_sd = (LeaderboardTable) (IsaacRandom.field_b.beginBackward((byte) 51));
            while (var4_ref_sd != null) {
              if (var3 != var4_ref_sd.field_o) {
                var4_ref_sd = (LeaderboardTable) (IsaacRandom.field_b.nextBackward(-125));
                continue;
              }
              break;
            }
            if (var4_ref_sd == null) {
              ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
              return;
            }
            var5 = var27.readUnsignedByte(255);
            if (var5 != 0) {
              var6_int = var4_ref_sd.field_k;
              Archive.field_a[0].field_c = false;
              Archive.field_a[0].field_d = ArchiveSourceManager.field_g;
              var7 = var4_ref_sd.field_l;
              Archive.field_a[0].field_a = null;
              for (var8_int = 1; var5 > var8_int; var8_int++) {
                Archive.field_a[var8_int].field_d = var27.readString(115);
                Archive.field_a[var8_int].field_c = false;
                if (var27.readUnsignedByte(255) != 1) {
                  Archive.field_a[var8_int].field_a = null;
                } else {
                  Archive.field_a[var8_int].field_a = var27.readString(105);
                }
              }
              dupTemp$0 = new String[3][var6_int];
              var4_ref_sd.field_n = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6_int];
              dupTemp$1 = new long[3][var6_int];
              var4_ref_sd.field_m = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var7 * var6_int];
              var4_ref_sd.field_i = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var27.readUnsignedByte(255);
              if (0 < var18) {
                for (var19 = 0; var18 > var19; var19++) {
                  var20 = var27.readUnsignedByte(255);
                  var21 = Archive.field_a[var20].field_d;
                  var22 = var27.readLong(10526);
                  var24 = var27.position;
                  if (var6_int > var19) {
                    var8[0][var12] = var21;
                    var9[0][var12] = Archive.field_a[var20].field_a;
                    var10[0][var12] = var22;
                    for (var25 = 0; var7 > var25; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var27.readInt(true);
                    }
                    var12++;
                  }
                  if (var21 != null &&
                    RichTextWidget.matchesLocalDisplayName(var21, (byte) -47)) {
                    var8[1][var13] = ArchiveSourceManager.field_g;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var27.position = var24;
                    var13++;
                    for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var27.readInt(true);
                    }
                  }
                  if (var14 < var6_int &&
                    !Archive.field_a[var20].field_c) {
                    Archive.field_a[var20].field_c = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = Archive.field_a[var20].field_a;
                    var10[2][var14] = var22;
                    var27.position = var24;
                    var14++;
                    for (var25Lifetime2 = 0; var7 > var25Lifetime2; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var27.readInt(true);
                    }
                  }
                }
              }
            }
            var4_ref_sd.field_h = true;
            var4_ref_sd.unlink(10);
            return;
          }
          if (1 == var2) {
            var3Lifetime1 = var27.readUnsignedShort(-4);
            var4 = var27.readLong(10526);
            var6 = (PendingScoreSubmission) (PcmOutputWorker.field_c.beginBackward((byte) 51));
            while (var6 != null) {
              if (var6.field_u != var3Lifetime1) {
                var6 = (PendingScoreSubmission) (PcmOutputWorker.field_c.nextBackward(-111));
                continue;
              }
              break;
            }
            if (var6 == null) {
              ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
              return;
            }
            var6.field_n = var4;
            var6.unlink(10);
            return;
          }
          ThreePieceFrameSprites.reportClientError((Throwable) null, "HS1: " + QuickChatPhraseLoader.formatNetworkPacketDiagnostics(false), 1);
          ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "pg.A(" + param0 + ')');
        }
    }

    final static int advanceArchiveSocketHandshake(byte param0) {
        try {
          int stackIn_14_0 = 0;
          int stackIn_25_0 = 0;
          int stackIn_29_0 = 0;
          int stackIn_34_0 = 0;
          int stackIn_36_0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          PacketBuffer var2 = null;
          if (UsernameLoginCredentials.field_c.field_l >= 4) {
            if (-1 == UsernameLoginCredentials.field_c.field_c) {
              return 3;
            }
            if (UsernameLoginCredentials.field_c.field_c != -2) {
              return 1;
            }
            return 4;
          }
          try {
            if (0 == SocketConnector.field_f) {
              SecondaryNodeDeque.field_b = NodeHashTableIterator.field_a.requestDirectSocket(ProxySocketConnector.field_o, LocalizedGameTextLoader.field_a, -28148);
              SocketConnector.field_f = SocketConnector.field_f + 1;
            }
            if (SocketConnector.field_f == 1) {
              if (2 == SecondaryNodeDeque.field_b.status) {
                stackIn_14_0 = NameSuggestionsPanel.handleArchiveConnectionError(-1, (byte) -86);
                return stackIn_14_0;
              }
              if (SecondaryNodeDeque.field_b.status == 1) {
                SocketConnector.field_f = SocketConnector.field_f + 1;
              }
            }
            if (SocketConnector.field_f == 2) {
              AccountFeedbackAndFrameHistory.field_a = new BufferedSocket((java.net.Socket) (SecondaryNodeDeque.field_b.result), NodeHashTableIterator.field_a);
              var2 = new PacketBuffer(13);
              SingleChildWidgetContainer.writeConnectionGreeting(Bzip2State.field_x, (byte) 22, NameSuggestionAndMenuLayoutState.field_o, WhirlpoolAndAccountRequestState.field_a, var2);
              var2.writeByte(param0 + 35, 15);
              var2.writeInt(IntrusiveDeque.field_a, false);
              AccountFeedbackAndFrameHistory.field_a.enqueueWrite(-28748, 0, 13, var2.payload);
              SocketConnector.field_f = SocketConnector.field_f + 1;
              AccountTimeoutAndPooledRecords.field_c = 30000L + ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
            }
            if (SocketConnector.field_f == 3) {
              if (AccountFeedbackAndFrameHistory.field_a.availableBytes(-30119) <= 0) {
                if (AccountTimeoutAndPooledRecords.field_c < ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(param0 ^ 82)) {
                  stackIn_29_0 = NameSuggestionsPanel.handleArchiveConnectionError(-2, (byte) -86);
                  return stackIn_29_0;
                }
              } else {
                var1_int = AccountFeedbackAndFrameHistory.field_a.readByteOrEof(-116);
                if (0 != var1_int) {
                  stackIn_25_0 = NameSuggestionsPanel.handleArchiveConnectionError(var1_int, (byte) -86);
                  return stackIn_25_0;
                }
                SocketConnector.field_f = SocketConnector.field_f + 1;
              }
            }
            if (param0 != 83) {
              FrameHistoryAndPlayfieldResources.advanceArchiveSocketHandshake((byte) 9);
            }
            if (SocketConnector.field_f != 4) {
              stackIn_36_0 = -1;
              return stackIn_36_0;
            }
            UsernameLoginCredentials.field_c.attachSocket(PendingAchievementNotice.field_n, (byte) 106, AccountFeedbackAndFrameHistory.field_a);
            SocketConnector.field_f = 0;
            SecondaryNodeDeque.field_b = null;
            AccountFeedbackAndFrameHistory.field_a = null;
            stackIn_34_0 = 0;
            return stackIn_34_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (IOException) (Object) decompiledCaughtException;
            return NameSuggestionsPanel.handleArchiveConnectionError(-3, (byte) -86);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void configureMenuAnimationProgress(int param0, int param1) {
        RegistrationTextAndFrameState.field_b = (param0 << 16) / 150;
        if (param1 != 1) {
          field_e = false;
        }
        RegistrationTextAndFrameState.field_c = param0 * 400 / 150;
        RegistrationTextAndFrameState.field_e = param0 * 100 / 150;
    }

    public static void resetStaticState(byte param0) {
        if (param0 <= 112) {
          field_b = -11;
        }
        field_a = null;
        field_c = null;
        field_d = null;
    }

    static {
        field_d = new long[32];
        field_c = "Menu: 'ESC'";
    }
}
