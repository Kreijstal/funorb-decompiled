/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LeaderboardRequestAndAccountSupport {
    static String field_a;
    static long field_c;
    static String field_b;

    final static void clearAppletSessionCookie(int param0, java.applet.Applet param1) {
        try {
          AchievementResponsesAndAudioSettings.writeAppletSessionCookie(param1, param0 ^ 1263, "");
          if (param0 != 0) {
            LeaderboardRequestAndAccountSupport.clearStaticReferences((byte) 108);
          }
          ChatMessageRecord.reloadAppletPage(param1, param0 - 1);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "we.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void checkOverlayConfigurationGuard(int param0, int param1, int param2, NineSliceFrame param3) {
        try {
          if (param1 <= 64) {
            NineSliceFrame var5 = (NineSliceFrame) null;
            LeaderboardRequestAndAccountSupport.checkOverlayConfigurationGuard(-85, 1, -73, (NineSliceFrame) null);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "we.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeLeaderboardQueryPacket(int param0, PendingHighscoreSubmission param1, byte param2) {
        BitPacketBuffer var8 = null;
        BitPacketBuffer var9 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = TrackController.field_F ? 1 : 0;
        try {
          var8 = LevelView.field_C;
          var9 = var8;
          var9.writeCipheredByte(param0, 7);
          var9.position = var9.position + 1;
          var4 = var9.position;
          var9.writeByte(1, (byte) -119);
          var9.writeShort(param1.field_q, (byte) -127);
          var9.writeShort(param1.field_p, (byte) -120);
          var9.writeShort(param1.field_n, (byte) -119);
          var9.writeInt(false, param1.field_r);
          var9.writeInt(false, param1.field_k);
          var9.writeInt(false, param1.field_l);
          var9.writeInt(false, param1.field_i);
          var9.writeByte(param1.field_o.length, (byte) -75);
          int var5 = 18 % ((param2 - 54) / 62);
          for (var6 = 0; param1.field_o.length > var6; var6++) {
            var8.writeInt(false, param1.field_o[var6]);
          }
          var9.appendCrc32(var4, false);
          var9.backpatchByteLength(true, var9.position - var4);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "we.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 < 15) {
          field_a = (String) null;
        }
    }

    static {
        field_a = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
        field_b = "Email (Login):";
    }
}
