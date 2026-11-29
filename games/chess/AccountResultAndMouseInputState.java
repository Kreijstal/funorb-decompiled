/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountResultAndMouseInputState {
    static String field_f;
    static Boolean field_b;
    static int field_d;
    static int field_a;
    static NineSlicePanelSprites field_g;
    static LobbyWidget field_c;
    static int[] field_e;

    final static LobbyWidget getContactListRowsWidget(int param0) {
        if (param0 != -17260) {
          return (LobbyWidget) null;
        }
        return LobbySelectionState.field_c.field_Kb;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        int var1 = -95 % ((-52 - param0) / 46);
        field_e = null;
        field_g = null;
        field_b = null;
        field_f = null;
    }

    final static void clearMouseInputHandler(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (param0 > -33) {
          field_g = (NineSlicePanelSprites) null;
        }
        if (ContentTransitionDialog.field_cb == null) {
          return;
        }
        var1 = ContentTransitionDialog.field_cb;
        synchronized (var1) {
          ContentTransitionDialog.field_cb = null;
        }
    }

    static {
        field_d = 24;
        field_f = "Similar rating";
        field_a = 2;
        field_e = new int[8192];
    }
}
