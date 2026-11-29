/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountControlsAndOrbCoinResources {
    static FullscreenAndScoreMenuState field_a;
    static Sprite field_c;
    static ModalDialogHost field_b;
    static volatile int field_d;
    static String field_e;

    public static void clearStaticReferences(int param0) {
        if (param0 != 2) {
          return;
        }
        field_c = null;
        field_a = null;
        field_b = null;
        field_e = null;
    }

    final static void handleAccountFlagResetPacket(int param0) {
        MenuAndAccountFlowState.field_a = false;
        AlphaWidgetContainer.field_N.readUnsignedByte(255);
        if (param0 != 2) {
          AccountControlsAndOrbCoinResources.handleAccountFlagResetPacket(-98);
        }
    }

    static {
        field_d = 0;
        field_a = new FullscreenAndScoreMenuState(0, 2, 2, 1);
        field_e = "Back";
    }
}
