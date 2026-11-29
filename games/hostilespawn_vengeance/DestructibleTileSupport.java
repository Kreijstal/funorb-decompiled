/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DestructibleTileSupport {
    static String field_a;
    static RgbSprite field_e;
    static WorldObject[] field_b;
    static boolean field_f;
    static RememberedLoginMethod field_c;
    static CoverageBitmapFont field_d;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_a = null;
        if (param0 != 0) {
          field_a = (String) null;
        }
        field_d = null;
        field_b = null;
        field_c = null;
    }

    final static void drawFullscreenDialog(int param0) {
        int var1 = NetworkArchiveRequest.getFullscreenOverlayWidth(0);
        int var2 = LinkTextWidgetRenderer.getFullscreenOverlayHeight((byte) -1);
        PendingIntegerRecordUpdate.field_j.drawFrame(var1 + (QuickChatPhraseArchive.field_a << 1), AccountRequestIdentifier.field_g - QuickChatPhraseArchive.field_g, var2 + (QuickChatPhraseArchive.field_g << 1), CredentialPayloadWriter.field_f - QuickChatPhraseArchive.field_a, 5);
        DiskArchiveRequest.drawFullscreenMenuRows((byte) -93);
        if (param0 <= 99) {
          field_e = (RgbSprite) null;
        }
    }

    final static void applyTileDestruction(boolean param0, int param1) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (AccountSessionSnapshot.field_a.field_c[param1] == 2 ||
            AccountSessionSnapshot.field_a.field_c[param1] == 4) {
            AccountSessionSnapshot.field_a.field_c[param1] = 0;
          }
          if (0 <= AccountSessionSnapshot.field_a.field_o[param1]) {
            if (Bzip2State.hasDestructibleTileOverlay(-62, -AccountSessionSnapshot.field_a.field_d + param1)) {
              AccountSessionSnapshot.field_a.field_o[param1 - AccountSessionSnapshot.field_a.field_d] = 664;
            }
            if (Bzip2State.hasDestructibleTileOverlay(-74, param1 - 1)) {
              AccountSessionSnapshot.field_a.field_o[-1 + param1] = 679;
            }
            if (Bzip2State.hasDestructibleTileOverlay(119, 1 + param1)) {
              AccountSessionSnapshot.field_a.field_o[1 + param1] = 681;
            }
            if (Bzip2State.hasDestructibleTileOverlay(-87, AccountSessionSnapshot.field_a.field_d + param1)) {
              AccountSessionSnapshot.field_a.field_o[param1 + AccountSessionSnapshot.field_a.field_d] = 696;
            }
            AccountSessionSnapshot.field_a.field_o[param1] = -1;
          }
          if (AccountSessionSnapshot.field_a.field_c[param1] == 3) {
            for (var2_int = 0; var2_int < ProxySocketFactory.field_j; var2_int++) {
              if (TextHotspotBounds.field_m[var2_int] != null &&
                !TextHotspotBounds.field_m[var2_int].field_b &&
                TextHotspotBounds.field_m[var2_int].field_i != 0 &&
                TextHotspotBounds.field_m[var2_int].field_i != 231 &&
                param1 == TextHotspotBounds.field_m[var2_int].field_j.getClampedTileIndex(-4)) {
                TextHotspotBounds.field_m[var2_int].field_I = 0;
                AccountSessionSnapshot.field_a.field_c[param1] = 0;
                break;
              }
            }
          }
          if (AccountSessionSnapshot.field_a.field_f[param1] == 0) {
            AccountSessionSnapshot.field_a.field_f[param1] = 1;
          }
          if (148 == AccountSessionSnapshot.field_a.field_y[param1]) {
            AccountNameAndAchievementSupport.awardMissionAchievement(!param0, 4);
          }
          if (!param0) {
            return;
          }
          if (AccountSessionSnapshot.field_a.field_y[param1] >= 480 &&
            AccountSessionSnapshot.field_a.field_y[param1] <= 583) {
            return;
          }
          AccountSessionSnapshot.field_a.field_y[param1] = 513;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "wh.A(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_a = "Unpacking music";
        field_c = new RememberedLoginMethod("usename");
    }
}
