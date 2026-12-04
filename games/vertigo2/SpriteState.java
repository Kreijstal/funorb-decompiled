/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    int field_B;
    int field_x;
    int field_t;
    static boolean[][] field_w;
    int field_y;
    int field_C;
    int field_z;
    static StringBuilder field_D;
    static int field_E;
    static Model field_v;
    static String field_A;
    static UiPanel field_u;

    abstract void drawScaledAlpha(int param0, int param1, int param2, int param3, int param4);

    abstract void drawScaled(int param0, int param1, int param2, int param3);

    final static void resetChatTextInput(int param0) {
        field_D.setLength(param0);
        TextureMaterialProperties.field_g = 0;
    }

    final static boolean isClientStartupReady(int param0) {
        if (param0 != 11) {
          return false;
        }
        if (ResizableModalDialog.field_V) {
          if (DisplayNameSuggestionSupport.field_h) {
            return true;
          }
          return QuickChatMenuBuilder.isGuestMode(49) ? true : false;
        }
        if (!QuickChatMenuBuilder.isGuestMode(49)) {
          return false;
        }
        return true;
    }

    public static void clearChatAndInterfaceResources(byte param0) {
        field_v = null;
        field_D = null;
        field_A = null;
        field_u = null;
        if (param0 >= 91) {
          field_w = (boolean[][]) null;
          return;
        }
        SpriteState.drawLobbyAndQuickChatOverlays(-125, false);
        field_w = (boolean[][]) null;
    }

    final static void drawLobbyAndQuickChatOverlays(int param0, boolean param1) {
        if (ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 117)) {
          param1 = false;
        }
        InteractiveWidget.drawLobbyPanelOverlays(69, param1);
        EditableTextField.drawQuickChatMenuOverlay(param0);
    }

    SpriteState() {
    }

    static {
        field_w = new boolean[][]{new boolean[11], new boolean[10]};
        field_D = new StringBuilder(80);
        field_E = 0;
        RotationQuaternion discarded$0 = new RotationQuaternion();
        field_A = "Lobby";
    }
}
