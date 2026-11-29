/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientShutdown {
    static long field_d;
    static String field_b;
    static int field_a;
    static int field_e;
    static int field_f;
    static String field_c;

    final static void shutdownGameConnectionAndInput(boolean param0) {
        ClientClock.exitFullscreenAndRestoreCanvas((byte) 108);
        if (MenuSelectionState.field_j != null) {
          CheckboxWidget.detachCanvasInputListeners(-26621, MenuSelectionState.field_j);
        }
        HuffmanTextDecoder.releaseKeyHandler(-91);
        MouseHandlerCleanup.releaseMouseHandler(126);
        if (!param0) {
          DefaultTextWidgetRenderer.closeArchiveAndCacheServices(true);
          if (EmailFormatValidator.hasGameSocketAtOrPastLoginReply((byte) 58)) {
            StandardContentDialog.field_fb.writeCipheredByte(1, 950);
            GamePacketState.flushGamePackets((byte) -96, 0);
          }
          IntrusiveDeque.closeGameSocket(-2290);
          return;
        }
        field_d = -85L;
        DefaultTextWidgetRenderer.closeArchiveAndCacheServices(!param0 ? true : false);
        if (EmailFormatValidator.hasGameSocketAtOrPastLoginReply((byte) 58)) {
          StandardContentDialog.field_fb.writeCipheredByte(1, 950);
          GamePacketState.flushGamePackets((byte) -96, 0);
        }
        IntrusiveDeque.closeGameSocket(-2290);
    }

    public static void resetStaticState(int param0) {
        if (param0 != -6081) {
          field_e = -69;
          field_c = null;
          field_b = null;
          return;
        }
        field_c = null;
        field_b = null;
    }

    static {
        field_b = "Email (Login):";
        field_e = -1;
        field_c = "Names cannot contain consecutive spaces";
    }
}
