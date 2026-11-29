/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IndexedSpriteState {
    static int field_j;
    int field_a;
    int field_g;
    int field_d;
    int field_e;
    static HighscoreSubmission field_b;
    static FireworkEmitter field_i;
    int field_h;
    static int field_f;
    int field_c;

    final static void showNoticeIfGameOverlayOpen(byte param0) {
        if (!AchievementUnlockRequest.isGameOverlayOpen((byte) -72)) {
          return;
        }
        if (param0 == -28) {
          GameAppletSupport.showClientNotice(4, 1, false);
          return;
        }
        IndexedSpriteState.showNoticeIfGameOverlayOpen((byte) 87);
        GameAppletSupport.showClientNotice(4, 1, false);
    }

    public static void clearRankingSupportReferences(int param0) {
        field_i = null;
        if (param0 < 44) {
          IndexedSpriteState.getNameCheckReplyLength(91);
          field_b = null;
          return;
        }
        field_b = null;
    }

    abstract void draw(int param0, int param1);

    final static int getNameCheckReplyLength(int param0) {
        if (param0 < 34) {
          return 54;
        }
        return 1;
    }

    final static void prepareSortedRankingRows(int param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_intLifetime1;
        var3 = fleas.field_A ? 1 : 0;
        try {
          ArchiveProvider.sortRankingRowRange(true, 0, DiskArchiveRequest.field_D, -3300, ArchiveConnectionState.field_u, param0, AppletSettingsSupport.field_a);
          for (var2_int = 0; DiskArchiveRequest.field_D > var2_int; var2_int++) {
            PasswordTextPainter.field_y[param0 + var2_int] = var2_int;
          }
          var2_intLifetime1 = -9 % ((79 - param1) / 38);
          ArchiveProvider.sortRankingRowRange(false, param0, DiskArchiveRequest.field_D + param0, -3300, FadingTooltip.field_L, param0 + param0, AccountCreationStage.field_f);
          if (param0 >= DiskArchiveRequest.field_D) {
            return;
          }
          DiskArchiveRequest.field_D = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "cm.I(" + param0 + ',' + param1 + ')');
        }
    }

    abstract void drawAlpha(int param0, int param1, int param2);

    static {
        field_b = null;
    }
}
