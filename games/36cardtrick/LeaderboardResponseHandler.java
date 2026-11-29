/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardResponseHandler {
    static RgbSprite field_a;

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != -663255224) {
          String var2 = (String) null;
          LeaderboardResponseHandler.passesPasswordRestrictions((String) null, 6, (String) null);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void handleLeaderboardResponse(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        LeaderboardDataRequest var4 = null;
        int var4_int = 0;
        int var5 = 0;
        PendingLeaderboardAcknowledgement var5_ref_gh = null;
        int[] var6 = null;
        int var8 = 0;
        BitPacketBuffer var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        var8 = Main.field_T;
        try {
          var9 = EmailFormatValidator.field_j;
          var2 = var9.readUnsignedByte(-98);
          var3 = var9.readUnsignedByte(92);
          if (param0 == ~var2) {
            var4 = (LeaderboardDataRequest) (StrongCacheEntry.field_q.beginForward((byte) 74));
            if (var4 == null) {
              GameConnectionCleanup.closeGameConnection((byte) -126);
              return;
            }
            var5 = -var9.position + IncomingPacketState.field_a;
            var11 = var4.field_i;
            var10 = var11;
            var6 = var10;
            if (var5 > var11.length << 2) {
              var5 = var11.length << 2;
            }
            for (var7 = 0; var5 > var7; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var9.readUnsignedByte(-126) << (ScoreRowDecoder.bitwiseAnd(var7, 3) << 8));
            }
            var4.unlink(106);
            return;
          }
          if (1 != var2) {
            DebouncedFieldValidator.reportClientError((Throwable) null, (byte) 79, "LR1: " + TooltipStyle.formatIncomingPacketDiagnostics((byte) 92));
            GameConnectionCleanup.closeGameConnection((byte) -127);
            return;
          }
          var4_int = var9.readSignedSmart((byte) 59);
          var5_ref_gh = (PendingLeaderboardAcknowledgement) (KeyboardAndLeaderboardState.field_a.beginForward((byte) 74));
          while (var5_ref_gh != null) {
            if (var3 != var5_ref_gh.field_m ||
              var4_int != var5_ref_gh.field_l) {
              var5_ref_gh = (PendingLeaderboardAcknowledgement) (KeyboardAndLeaderboardState.field_a.nextForward((byte) -106));
              continue;
            }
            break;
          }
          if (var5_ref_gh == null) {
            GameConnectionCleanup.closeGameConnection((byte) -128);
            return;
          }
          var5_ref_gh.unlink(param0 ^ -99);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "f.C(" + param0 + ')');
        }
    }

    final static boolean passesPasswordRestrictions(String param0, int param1, String param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AppletUrlAndChatText.containsNonAsciiAlphanumeric(param0, 0)) {
            return false;
          }
          if (StartupMusicState.isRepeatedCharacterString((byte) -33, param0)) {
            return false;
          }
          if (param1 <= 86) {
            return true;
          }
          if (MouseWheelInput.hasInvalidPasswordLength(false, param0)) {
            return false;
          }
          if (param2.length() == 0) {
            return true;
          }
          if (SoundPlaybackNode.containsTextOrReverse(param0, -123, param2)) {
            return false;
          }
          if (ArchiveRequest.containsNameOrReverseWithoutUnderscores(param2, (byte) -115, param0)) {
            return false;
          }
          if (!DequeWidgetContainer.containsNameOrReverseWithoutUnderscores(param2, param0, -1)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_31_0 = var3;
          stackIn_31_1 = new StringBuilder().append("f.A(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    static {
    }
}
