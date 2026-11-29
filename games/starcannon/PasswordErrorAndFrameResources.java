/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordErrorAndFrameResources {
    static IntrusiveDeque field_a;
    static Sprite field_e;
    static int field_c;
    static String field_b;
    static int[] field_d;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_e = null;
        if (param0 != 4) {
          return;
        }
        field_b = null;
    }

    final static void showAccountConnectionProgress(byte param0) {
        EventQueueAndGameDataSupport.showConnectionProgressDialog(-123);
        if (param0 != -64) {
          PasswordErrorAndFrameResources.showAccountConnectionProgress((byte) 86);
          GraphicsAndResumeMenuLabels.setAccountDialogResult(4, 0);
          return;
        }
        GraphicsAndResumeMenuLabels.setAccountDialogResult(4, 0);
    }

    final static void openOfflineLoginPanelAtStage(int param0) {
        if (!NodeHashTableWithCursor.field_c) {
          throw new IllegalStateException();
        }
        FullscreenNoticeResources.field_t = true;
        LoginIdentifier.openLoginPanelWithMode(true, 0);
        LoginScreenState.field_a = param0;
    }

    static {
        field_a = new IntrusiveDeque();
        field_d = new int[4];
        field_b = "Invalid password.";
    }
}
