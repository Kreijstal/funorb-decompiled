/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GameScoreTracker {
    int field_b;
    static RgbSprite field_c;
    static String field_a;

    final void queueHighscoreSubmission(int param0) {
        if (param0 <= ~MenuControl.field_b) {
          return;
        }
        if (null == IndexedSpriteState.field_b) {
          IndexedSpriteState.field_b = ViewportSizingController.queueLeaderboardSubmission(mc.field_b, 40, pg.field_d, 65495, vh.field_o, (byte) -102, 3, new int[]{MenuControl.field_b}, mc.field_a);
          return;
        }
    }

    final void bankLevelScore(boolean param0) {
        RichTextLayout.field_f = RichTextLayout.field_f ^ this.field_b;
        vh.field_o = vh.field_o ^ RichTextLayout.field_f;
        MenuControl.field_b = MenuControl.field_b + RichTextLayout.field_f;
        pg.field_d = pg.field_d ^ RichTextLayout.field_f;
        RichTextLayout.field_f = this.field_b;
        if (!param0) {
          mc.field_a = MenuControl.field_b & 65535;
          mc.field_b = -65536 & MenuControl.field_b;
          return;
        }
        field_c = (RgbSprite) null;
        mc.field_a = MenuControl.field_b & 65535;
        mc.field_b = -65536 & MenuControl.field_b;
    }

    final void addLevelPoints(int param0, int param1) {
        if (param0 <= -111) {
          RichTextLayout.field_f = RichTextLayout.field_f ^ this.field_b;
          RichTextLayout.field_f = RichTextLayout.field_f + param1;
          RichTextLayout.field_f = RichTextLayout.field_f ^ this.field_b;
          return;
        }
        this.addLevelPoints(-120, 73);
        RichTextLayout.field_f = RichTextLayout.field_f ^ this.field_b;
        RichTextLayout.field_f = RichTextLayout.field_f + param1;
        RichTextLayout.field_f = RichTextLayout.field_f ^ this.field_b;
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_a = (String) null;
          field_a = null;
          field_c = null;
          return;
        }
        field_a = null;
        field_c = null;
    }

    GameScoreTracker() {
        fleas.field_L = 0;
        this.field_b = ModalDialog.a((byte) -115, DirectByteStorage.field_j, 65536) << 16;
        this.field_b = this.field_b + ModalDialog.a((byte) -115, DirectByteStorage.field_j, 65536);
        mc.field_b = 0;
        MenuControl.field_b = 0;
        pg.field_d = 61453;
        mc.field_a = 0;
        vh.field_o = -889323520;
    }

    static {
        field_a = "Hints (2/2)";
    }
}
