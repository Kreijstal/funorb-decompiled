/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedAchievementRequest extends IntrusiveNode {
    static volatile long field_j;
    boolean field_g;
    int[] field_f;
    int field_i;
    static IndexedSprite[] field_h;

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_h = null;
    }

    final static int getNoticeContentHeight(int param0) {
        if (param0 != 0) {
          return -44;
        }
        return AccountRegistrationPanel.field_C;
    }

    final static void showAccountNameForm(byte param0) {
        int var1 = 114 % ((-46 - param0) / 61);
        if (null == ResourceOrb.field_q) {
          SocialContactEntry.field_bb = new DisplayNameSelectionPanel();
          AchievementNotification.field_j.replaceContent(false, SocialContactEntry.field_bb);
          return;
        }
        ResourceOrb.field_q.closeDialog(4210752);
        SocialContactEntry.field_bb = new DisplayNameSelectionPanel();
        AchievementNotification.field_j.replaceContent(false, SocialContactEntry.field_bb);
    }

    SavedAchievementRequest() {
        this.field_g = false;
    }

    static {
        field_j = 0L;
    }
}
