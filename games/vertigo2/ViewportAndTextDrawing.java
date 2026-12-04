/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportAndTextDrawing {
    static UiPanel field_a;
    static int field_b;

    final static int getViewportWidth(int param0) {
        if (param0 > -89) {
          ViewportAndTextDrawing.clearStaticReferences((byte) -32);
          return -VertexNormalAccumulator.field_d + AccountNameLoginRequest.field_e;
        }
        return -VertexNormalAccumulator.field_d + AccountNameLoginRequest.field_e;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 < 76) {
          return;
        }
        field_a = null;
    }

    final static void updatePrivateChatPanel(int param0, int param1, int param2, boolean param3) {
        if (param2 < 119) {
          return;
        }
        SocketConnector.updateChatComposerForChannel(param3, NetworkArchiveRequest.field_G, 2, NanoFrameTimer.field_k, param1, param0, Archive.field_f);
    }

    static {
    }
}
