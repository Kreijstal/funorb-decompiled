/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatCacheSupport implements QuickChatPhraseCacheMarker {
    static int[] field_c;
    static String field_e;
    static int field_d;
    static int field_a;
    static int field_b;
    static String field_f;

    public static void clearQuickChatSupportReferences(int param0) {
        field_c = null;
        field_f = null;
        if (param0 != 0) {
          QuickChatCacheSupport.refreshAccountOverlayLayout(-92);
          field_e = null;
          return;
        }
        field_e = null;
    }

    final static void refreshAccountOverlayLayout(int param0) {
        DebouncedFieldValidator.layoutChatPanelTransition((byte) -89);
        int var1 = -107 % ((param0 + 14) / 54);
        AccountOverlayLayout.layoutAccountOverlayWidgets(LobbyAssetsAndRequests.field_e, -128, StrongCacheEntry.field_z[0].field_v, BirthDateValidator.field_g, DiskCacheWorker.field_e, SoundCache.field_g);
    }

    final static IndexedSprite takeFirstDecodedIndexedSprite(int param0) {
        IndexedSprite var1 = new IndexedSprite(ChessReplayButton.field_p, MouseWheelInput.field_a, FrameAndChatAssets.field_a[0], FullscreenFocusCanvas.field_c[param0], ArchiveNetworkClient.field_b[0], SpriteDecodeAndDisplaySupport.field_c[0], ChatAndSpriteState.field_d[0], AccountNameAvailabilityValidator.field_r);
        ProgressDialog.clearDecodedSpriteWorkspace(4210752);
        return var1;
    }

    static {
        field_e = "Show all game chat";
        field_c = new int[12];
        field_f = "This is your RuneScape clan if you have one.";
        field_d = 0;
    }
}
