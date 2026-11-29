/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientNoticeAndMenuTransitions {
    static String[] field_b;
    static PcmSampleStream field_a;
    static int[] field_c;

    final static void allocateAchievementPanelBuffers(byte param0) {
        AchievementNoticeAndErrorSupport.field_f = new Sprite[3];
        AchievementNoticeAndErrorSupport.field_f[0] = new Sprite(410, 67);
        if (param0 == -31) {
          AchievementNoticeAndErrorSupport.field_f[1] = new Sprite(221, 190);
          AchievementNoticeAndErrorSupport.field_f[2] = new Sprite(178, 190);
          return;
        }
        field_c = (int[]) null;
        AchievementNoticeAndErrorSupport.field_f[1] = new Sprite(221, 190);
        AchievementNoticeAndErrorSupport.field_f[2] = new Sprite(178, 190);
    }

    public static void clearNoticeSupportReferences(int param0) {
        field_c = null;
        field_b = null;
        if (param0 == 1) {
          field_a = null;
          return;
        }
        NineSliceFrame var2 = (NineSliceFrame) null;
        ClientNoticeAndMenuTransitions.configureClientNoticeTheme(-38, -19, -44, 117, -100, -28, 19, -46, 44, (BitmapFont) null, 126, -70, (BitmapFont) null, 108, (NineSliceFrame) null, 59, 98, 43, 6, (NineSliceFrame) null, (NineSliceFrame) null);
        field_a = null;
    }

    final static void configureClientNoticeTheme(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, BitmapFont param9, int param10, int param11, BitmapFont param12, int param13, NineSliceFrame param14, int param15, int param16, int param17, int param18, NineSliceFrame param19, NineSliceFrame param20) {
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
        RuntimeException var21 = null;
        try {
          PcmOutputWorker.configureNoticeTextMetrics(false, param9, param12, param3);
          PendingIntegerRecordWrite.setMenuTextLayoutMetrics(param10, param17, param0, 8192, param16);
          if (param15 >= -88) {
            field_c = (int[]) null;
          }
          NoticeLayoutAndBrowserLinks.setNoticeCenter((byte) 33, param6, param13);
          IntroAndAchievementSupport.configureNoticeChoiceFrameStyles(param19, param8, param11, param18, -1, param20);
          AsyncUrlDownload.configureNoticePanelFrame((byte) -39, param14, param1, param5);
          RankingAndMusicSupport.setNoticeTextColors(param7, param4, param2, -21734);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("gj.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param13).append(',');
          if (param14 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param15).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',');
          if (param19 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param20 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void beginMenuPageTransition(int param0, int param1, int param2) {
        HighscoreSubmissionAndStartupSupport.field_c = param1;
        ArchiveShutdownAndResponseSupport.field_e = 1;
        PreviousPageTextSupport.field_b = param0;
        ArchiveRetryAndInputState.field_c = param2;
    }

    static {
        field_b = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
        field_a = null;
        field_c = new int[8192];
    }
}
