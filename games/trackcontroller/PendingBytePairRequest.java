/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingBytePairRequest extends IntrusiveNode {
    int field_m;
    static String[] field_i;
    int field_k;
    static int field_j;
    static FullscreenNoticeType field_l;

    final static void resetAccountLoginState(int param0) {
        RotarySelectorRenderer.field_k = false;
        SavedRasterState.field_o = false;
        ProxySocketConnector.setPendingAccountAction(-1, (byte) -42);
        if (param0 != 640) {
          return;
        }
        ProgressDialog.field_X = DiskArchiveStore.field_f;
        IndexedSpriteState.field_h = DiskArchiveStore.field_f;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 640) {
          PendingBytePairRequest.clearStaticReferences(-73);
          field_l = null;
          field_i = null;
          return;
        }
        field_l = null;
        field_i = null;
    }

    private PendingBytePairRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_j = 640;
        field_l = new FullscreenNoticeType();
    }
}
