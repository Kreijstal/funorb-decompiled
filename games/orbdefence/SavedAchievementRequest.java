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
        if (null == oj.field_q) {
          ti.field_bb = new DisplayNameSelectionPanel();
          kg.field_j.replaceContent(false, ti.field_bb);
          return;
        }
        oj.field_q.closeDialog(4210752);
        ti.field_bb = new DisplayNameSelectionPanel();
        kg.field_j.replaceContent(false, ti.field_bb);
    }

    SavedAchievementRequest() {
        this.field_g = false;
    }

    static {
        field_j = 0L;
    }
}
