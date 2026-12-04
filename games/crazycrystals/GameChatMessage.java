/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameChatMessage {
    int field_d;
    private boolean field_j;
    static boolean[] field_i;
    int[] field_k;
    private String field_b;
    private int field_a;
    String field_h;
    int field_l;
    static ResourceArchive field_e;
    int field_f;
    private long field_g;
    static KeyboardInputHandler field_c;

    final int getChatDisplayPriority(boolean param0) {
        if (this.field_j) {
          return 2;
        }
        if (this.field_f != 2) {
          if (~this.field_g == ~BoundedRandomAccessFile.field_i) {
            return 1;
          }
          if (TextMenuButton.field_h == 2 &&
            HighscoreCategoryMenu.hasFriendWithName((byte) -126, this.field_b)) {
            return 1;
          }
          if (param0) {
            return 0;
          }
          return 56;
        }
        if (this.field_a > 0) {
          return 2;
        }
        if (~this.field_g == ~BoundedRandomAccessFile.field_i) {
          return 1;
        }
        if (TextMenuButton.field_h == 2 &&
          HighscoreCategoryMenu.hasFriendWithName((byte) -126, this.field_b)) {
          return 1;
        }
        if (!param0) {
          return 56;
        }
        return 0;
    }

    public static void clearStaticReferences(int param0) {
        field_i = null;
        field_c = null;
        field_e = null;
        if (param0 != 0) {
          GameChatMessage.clearStaticReferences(-25);
        }
    }

    GameChatMessage(boolean param0) {
        this.field_a = FullscreenFocusCanvas.field_b;
        this.field_l = AchievementSubmission.field_m;
        if (!param0) {
          this.field_k = null;
        } else {
          this.field_k = WhirlpoolLookupTables.field_f;
        }
        this.field_j = SingleChildWidgetContainer.field_u;
        this.field_h = PlayerTileAnimation.field_b;
        this.field_d = ProgressMessageDialog.field_kb;
        this.field_f = FontAndLevelProgressSupport.field_b;
        this.field_b = CipherPacketBuffer.field_s;
        this.field_g = KeyboardInputHandler.field_d;
    }

    static {
        field_i = new boolean[64];
        field_c = new KeyboardInputHandler();
    }
}
