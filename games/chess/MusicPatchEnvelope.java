/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchEnvelope {
    int field_d;
    int field_g;
    static String field_h;
    int field_f;
    static GameConnectionStage field_j;
    byte[] field_k;
    int field_e;
    byte[] field_a;
    static String field_m;
    int field_b;
    int field_l;
    static int field_n;
    int field_i;
    static MeshData[] field_c;

    final static IndexedSprite[] buildDecodedIndexedSpriteFrames(int param0) {
        int var2 = 0;
        int var3 = Chess.field_G;
        IndexedSprite[] var1 = new IndexedSprite[SavedRasterState.field_n];
        for (var2 = 0; var2 < SavedRasterState.field_n; var2++) {
          var1[var2] = new IndexedSprite(ChessReplayButton.field_p, MouseWheelInput.field_a, FrameAndChatAssets.field_a[var2], FullscreenFocusCanvas.field_c[var2], ArchiveNetworkClient.field_b[var2], SpriteDecodeAndDisplaySupport.field_c[var2], ChatAndSpriteState.field_d[var2], AccountNameAvailabilityValidator.field_r);
        }
        if (param0 != -15326) {
          MusicPatchEnvelope.buildDecodedIndexedSpriteFrames(-33);
        }
        ProgressDialog.clearDecodedSpriteWorkspace(4210752);
        return var1;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 7) {
          field_h = (String) null;
        }
        field_m = null;
        field_h = null;
        field_j = null;
        field_c = null;
    }

    static {
        field_h = "<%0> has lost connection.";
        field_m = "Only show lobby chat from my friends";
        field_n = -1;
        field_j = new GameConnectionStage();
        field_c = new MeshData[7];
    }
}
