/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyThemeAndLeaderboardSupport {
    static PcmSample[][] field_b;
    static int[] field_e;
    static String field_d;
    static SoftwareModelMesh field_a;
    static int field_c;

    final static boolean isGameOptionEnabled(byte param0, int param1) {
        if (-1 == param1) {
          return true;
        }
        if (param0 <= -68) {
          return (ServerReplyDispatcher.field_c & 1 << param1) != 0 ? true : false;
        }
        LobbyThemeAndLeaderboardSupport.isGameOptionEnabled((byte) 50, 2);
        return (ServerReplyDispatcher.field_c & 1 << param1) != 0 ? true : false;
    }

    final static void configureInterfaceTheme(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, NineSliceFrame param7, NineSliceFrame param8, int param9, byte param10, int param11, NineSliceFrame param12, int param13, int param14, BitmapFont param15, int param16, int param17, int param18, int param19) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var20 = null;
        try {
          if (param10 != 24) {
            LobbyThemeAndLeaderboardSupport.isGameOptionEnabled((byte) 31, -11);
          }
          OutgoingPlayerInputQueue.field_f = param0;
          ReflectionCheckRequest.field_s = param15;
          DiskCacheWorker.setLobbyThemeLayoutMetrics(param17, param3, param4, param18, (byte) 89);
          MonochromeImageRowCache.checkLobbyThemeInitializationGuard(param12, (byte) -122, param19, param9);
          QuickChatAndAccountResources.configureMenuFrameLayout((byte) 107, param6, param2, param1, param7, param8);
          DateInputWidget.configureMenuAnchor(param11, param16, (byte) 122);
          FrameTimer.setClientNoticeRowColors((byte) -113, param5, param14, param13);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var20 = decompiledCaughtException;
          stackIn_6_0 = var20;
          stackIn_6_1 = new StringBuilder().append("on.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param8 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param13).append(',').append(param14).append(',');
          if (param15 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(')').toString());
        }
    }

    public static void clearThemeAndLobbyChatReferences(boolean param0) {
        field_e = null;
        field_b = (PcmSample[][]) null;
        if (param0) {
          field_a = null;
          field_d = null;
          return;
        }
        BitmapFont var2 = (BitmapFont) null;
        LobbyThemeAndLeaderboardSupport.configureInterfaceTheme((BitmapFont) null, -20, -80, 55, -39, 122, -59, (NineSliceFrame) null, (NineSliceFrame) null, 108, (byte) -25, -117, (NineSliceFrame) null, 111, 97, (BitmapFont) null, 20, -31, 110, 20);
        field_a = null;
        field_d = null;
    }

    final static LeaderboardRequest getOrRequestCampaignLeaderboard(int param0, int param1, int param2, byte param3, int param4) {
        int var6 = Vertigo2.field_L ? 1 : 0;
        LeaderboardRequest var5 = (LeaderboardRequest) (ModelAnimationPlayer.field_i.beginBackward((byte) 100));
        while (var5 != null) {
          if (var5.field_p == param4) {
            return var5;
          }
          var5 = (LeaderboardRequest) (ModelAnimationPlayer.field_i.nextBackward(99));
        }
        LeaderboardRequest var7 = new LeaderboardRequest();
        var5 = var7;
        var7.field_q = param2;
        if (param3 > 70) {
          var5.field_o = param0;
          var5.field_p = param4;
          ModelAnimationPlayer.field_i.addFirst(var5, false);
          HighscoreAndChatSupport.writeHighscoreQuery(param1, var5, (byte) 108);
          return var5;
        }
        return (LeaderboardRequest) null;
    }

    final static void dismissQuickChatMenu(int param0) {
        if (BufferedSocket.field_a) {
          LinearRemapTextureFilter.closeQuickChatMenu(0);
          if (param0 != 9110) {
            field_e = (int[]) null;
            return;
          }
          return;
        }
        if (param0 == 9110) {
          return;
        }
        field_e = (int[]) null;
    }

    static {
        field_d = "Hide lobby chat";
        field_b = new PcmSample[30][1];
        field_a = new SoftwareModelMesh(4096, 4096, 4096, false, true, false, false, 0, 0);
        field_c = 0;
    }
}
