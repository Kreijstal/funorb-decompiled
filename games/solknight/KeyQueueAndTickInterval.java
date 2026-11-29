/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyQueueAndTickInterval {
    static char field_d;
    static boolean field_b;
    static long field_a;
    static ClientProtocolPhaseAndLevelState field_e;
    static String[] field_c;

    final static int getAccountRequestAge(byte param0) {
        int var1 = 124 / ((43 - param0) / 37);
        return StarSpritesAndAccountText.field_d;
    }

    final static void pumpAccountDialogInput(byte param0, int param1) {
        if (param0 < 9) {
          return;
        }
        AccountTimeoutAndPooledRecords.pollAccountDialogResult(-104);
    }

    final static void sortAndLimitRankingRows(byte param0, int param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = SolKnight.field_L ? 1 : 0;
        try {
          var2_int = -28 % ((57 - param0) / 48);
          MenuPainterAndFontLoadingState.sortRankingRange(RadialSelectorWidget.field_I, param1, true, GzipDecompressor.field_c, (byte) -81, LoginPanel.field_G, 0);
          for (var3 = 0; GzipDecompressor.field_c > var3; var3++) {
            RasterBuffer.field_e[param1 + var3] = var3;
          }
          MenuPainterAndFontLoadingState.sortRankingRange(EmailFormatValidator.field_o, param1 + param1, false, param1 + GzipDecompressor.field_c, (byte) -81, SectorCacheStore.field_e, param1);
          if (param1 >= GzipDecompressor.field_c) {
            return;
          }
          GzipDecompressor.field_c = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "ta.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static void initializeMenuThemeAndFullscreen(boolean param0, int param1, Sprite[] param2, int param3, int param4, BitmapFont param5, int param6, int param7, int param8, Sprite[] param9, int param10, int param11, BitmapFont param12, int param13, boolean param14) {
        try {
          Sprite[] var16 = (Sprite[]) null;
          ValidationStatusWidget.configureMenuThemeFromSprites(param1, 0, param4, param12, param7, FrameTimer.field_c, 480, InputFieldPainterAndLoginFactory.field_b, param13, param9, param3, (byte) -111, (Sprite[]) null, MenuAndCacheResources.field_d, param8, param11, param6, param5, 0, param10, param2);
          if (param0) {
            KeyQueueAndTickInterval.clearFrameAndMenuState((byte) 72);
          }
          IntrusiveDequeIterator.initializeFullscreenOverlay(param14, (byte) 66);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ta.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + param8 + ',' + (param9 != null ? "{...}" : "null") + ',' + param10 + ',' + param11 + ',' + (param12 != null ? "{...}" : "null") + ',' + param13 + ',' + param14 + ')');
        }
    }

    public static void clearFrameAndMenuState(byte param0) {
        if (param0 != 14) {
          KeyQueueAndTickInterval.getAccountRequestAge((byte) -21);
          field_e = null;
          field_c = null;
          return;
        }
        field_e = null;
        field_c = null;
    }

    static {
        field_c = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
        field_a = 20000000L;
        field_e = new ClientProtocolPhaseAndLevelState();
    }
}
