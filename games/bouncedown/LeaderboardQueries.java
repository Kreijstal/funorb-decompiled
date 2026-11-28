/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardQueries {
    static int field_c;
    static RgbSprite[] field_a;
    static boolean field_e;
    static LeaderboardQuery field_f;
    static String field_h;
    static int field_d;
    static String field_b;
    static String field_g;

    final static LeaderboardQuery getOrQueueLeaderboardQuery(int param0, int param1, int param2, int param3, int param4) {
        int var6 = Bounce.field_N;
        LeaderboardQuery var5 = (LeaderboardQuery) (LoginCredentialsFactory.field_f.beginForward((byte) -50));
        while (var5 != null) {
          if (~param4 == ~var5.field_n) {
            return var5;
          }
          var5 = (LeaderboardQuery) (LoginCredentialsFactory.field_f.nextForward((byte) -24));
        }
        var5 = new LeaderboardQuery();
        var5.field_n = param4;
        var5.field_g = param1;
        var5.field_m = param2;
        LoginCredentialsFactory.field_f.addLast(1, var5);
        AsyncAssetDownload.writeLeaderboardRequest(-17765, var5, param0);
        if (param3 == -16947) {
          return var5;
        }
        return (LeaderboardQuery) null;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_h = null;
        field_f = null;
        if (param0 == 0) {
          field_g = null;
          field_a = null;
          return;
        }
        LeaderboardQueries.clearStaticReferences(49);
        field_g = null;
        field_a = null;
    }

    final static IndexedSprite[] createIndexedSpritesFromDecodedSheet(int param0) {
        int var2 = 0;
        int var3 = Bounce.field_N;
        IndexedSprite[] var1 = new IndexedSprite[EmailFormatValidator.field_p];
        for (var2 = param0; EmailFormatValidator.field_p > var2; var2++) {
          var1[var2] = new IndexedSprite(DropTargetWidgetContainer.field_C, CacheSectorScratch.field_e, ConfirmedEmailAvailabilityValidator.field_n[var2], HuffmanDecoder.field_c[var2], InheritableRenderProperties.field_V[var2], NameCheckRequest.field_i[var2], LoginMethodPreference.field_c[var2], LeaderboardSubmission.field_k);
        }
        FlatCheckboxStyle.clearDecodedSpriteSheet((byte) 122);
        return var1;
    }

    static {
        field_e = false;
        field_h = "Back";
        field_b = "Player Name: ";
        field_g = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
    }
}
