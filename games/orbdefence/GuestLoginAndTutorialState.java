/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestLoginAndTutorialState {
    static boolean field_b;
    static FullscreenNoticeType field_c;
    static int field_d;
    static String[] field_a;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 17) {
          return;
        }
        field_a = null;
    }

    final static void queueAccountDialogAction17(boolean param0) {
        if (!param0) {
          field_a = (String[]) null;
          SecondaryNodeDeque.queueAccountDialogAction(17, 0);
          return;
        }
        SecondaryNodeDeque.queueAccountDialogAction(17, 0);
    }

    static {
        field_c = new FullscreenNoticeType();
        field_a = new String[]{"Defend your orbs from the invading Norbs!", "Place turrets using the mouse", "You can upgrade flashing turrets by clicking on them", "Press 'SPACE' to start the first wave of Norbs", null, null, null, "The big shot turret is now available to build", "The ice shot turret is now available to build", "The beam blast turret is now available to build", "You can now upgrade fast blasts to their maximum power", "You can now upgrade chain shots to their maximum power", "You can now upgrade big shots to their maximum power", "You can now upgrade ice shots to their maximum power", "You can now upgrade beam blasts to their maximum power", "Select different turrets by clicking on the buttons below", "The electroshock turret is now available to build", "You can now upgrade electroshocks to their maximum power", "Use barriers to build a maze!"};
    }
}
