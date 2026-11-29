/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    static int field_t;
    boolean field_y;
    volatile boolean field_w;
    static int field_A;
    static int field_s;
    static String field_r;
    static int field_v;
    static int[] field_z;
    boolean field_u;
    static int field_x;

    abstract int getProgressPercent(boolean param0);

    final static void resetAccountUiForReconnect(int param0) {
        AchievementNotification.resetAccountFlowState(-1);
        SoundCache.field_a = true;
        SpriteState.field_r = true;
        IsaacRandom.field_d.closeAllDialogs((byte) 67);
        if (param0 >= 57) {
          WhirlpoolHasher.showLoginProgressDialog(false, 12757, ArchiveGroupLoadingStatus.field_b);
          return;
        }
        ArchiveRequest.setOverlayAnchor(117, 22, -7);
        WhirlpoolHasher.showLoginProgressDialog(false, 12757, ArchiveGroupLoadingStatus.field_b);
    }

    abstract byte[] getData(int param0);

    public static void clearOverlayAndMeshScratchReferences(int param0) {
        if (param0 != 16384) {
          ArchiveRequest.setOverlayAnchor(-43, -90, 83);
          field_z = null;
          field_r = null;
          return;
        }
        field_z = null;
        field_r = null;
    }

    final static void setOverlayAnchor(int param0, int param1, int param2) {
        if (param2 > -115) {
          ArchiveRequest.setOverlayAnchor(-70, -86, 61);
          HighscoreResponseHandler.field_g = param1;
          DualLinkDequeIterator.field_b = param0;
          return;
        }
        HighscoreResponseHandler.field_g = param1;
        DualLinkDequeIterator.field_b = param0;
    }

    ArchiveRequest() {
        this.field_w = true;
    }

    static {
        field_r = "Unfortunately you are not eligible to create an account.";
        field_v = 0;
        field_z = new int[16384];
    }
}
