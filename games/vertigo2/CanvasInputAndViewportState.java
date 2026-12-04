/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CanvasInputAndViewportState {
    static int field_b;
    static int field_c;
    static int[] field_a;

    final static void attachKeyboardListeners(java.awt.Component param0, int param1) {
        try {
          param0.setFocusTraversalKeysEnabled(false);
          if (param1 != 11631) {
            CanvasInputAndViewportState.resetStaticState(-6);
          }
          param0.addKeyListener(CheckboxSpriteStyle.field_a);
          param0.addFocusListener(CheckboxSpriteStyle.field_a);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "vm.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean routeLobbyChatShortcuts(int param0, int param1, int param2, int param3) {
        if (MusicPatchNode.field_r) {
          return TextLineMetrics.field_a.processKeyInput(-88, DebouncedFieldValidator.field_f, TextureOperator.field_r);
        }
        if (BufferedSocket.field_a) {
          return SecondaryNodeDequeIterator.handleQuickChatMenuKey(31077, param0, param3);
        }
        if (NineSliceFrame.handleChatComposerCommandKey(param3, param0, param2 ^ 1899)) {
          return true;
        }
        if (param2 != 19466) {
          return true;
        }
        if (!AudioAndDisplayState.field_b) {
          return NodeHashTableIterator.handleChatComposerTextKey(param0, param1, 69);
        }
        return false;
    }

    public static void resetStaticState(int param0) {
        if (param0 != -586) {
          field_b = 106;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
    }
}
