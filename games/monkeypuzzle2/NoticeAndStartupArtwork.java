/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NoticeAndStartupArtwork {
    static LoginPanel field_e;
    static Sprite field_g;
    static boolean[] field_d;
    static int field_a;
    static Sprite field_c;
    static Sprite[] field_f;
    static String field_b;
    static String field_h;

    public static void clearMenuArtworkAndSupportReferences(int param0) {
        field_d = null;
        field_b = null;
        field_c = null;
        field_e = null;
        field_f = null;
        field_g = null;
        if (param0 == 5) {
          field_h = null;
          return;
        }
        NoticeAndStartupArtwork.pollClientNoticeAction(-51);
        field_h = null;
    }

    final static int pollClientNoticeAction(int param0) {
        int stackIn_10_0 = 0;
        int stackIn_29_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          while (AwtRasterBuffer.pollKeyboardEvent(-1)) {
            ModelMesh.field_f.updateVerticalKeyboardSelection(0);
            if (ModelMesh.field_f.isPrimaryActivation((byte) -84)) {
              var1_int = 1;
            }
            if (DropTargetWidgetContainer.field_H != 13) {
              continue;
            }
            var2 = 1;
          }
          if (param0 != 5) {
            stackIn_10_0 = 127;
            return stackIn_10_0;
          }
          ModelMesh.field_f.updatePointerSelection(AccountNameAndNoticeHitTesting.findNoticeActionAt(HighscoreAndAccountResponseSupport.field_a, (byte) -36, PointerAndAppletSupport.field_a), AccountNameAndNoticeHitTesting.findNoticeActionAt(DirectByteStorage.field_e, (byte) -36, GameSocketAndFullscreenSupport.field_c), true);
          if (ModelMesh.field_f.isPrimaryActivation((byte) -99)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            ModelMesh.field_f.field_a >= 0) {
            var3 = NetworkGameClient.field_B[ModelMesh.field_f.field_a];
            if (var3 == 2) {
              RasterRestoreAndSpriteSupport.resetClientNoticeAssets((byte) -123);
            } else if (var3 == 5) {
              RasterRestoreAndSpriteSupport.resetClientNoticeAssets((byte) -123);
            }
          } else {
            if (var2 != 0 &&
              SoundCache.field_b != 2) {
              RasterRestoreAndSpriteSupport.resetClientNoticeAssets((byte) -96);
            }
          }
          if (var3 == 0 &&
            SoundCache.field_b == 2) {
            var4 = ClientClockAndRandomSupport.correctedCurrentTimeMillis(0) - ArchiveRequest.field_n;
            var6 = (int)((-var4 + 10999L) / 1000L);
            if (0 >= var6) {
              var3 = 2;
              SingleChildWidgetContainer.configureClientNotice(-125, true, 5);
            }
          }
          stackIn_29_0 = var3;
          return stackIn_29_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "j.B(" + param0 + ')');
        }
    }

    static {
        field_b = "Try again";
        field_h = "Loading...";
    }
}
