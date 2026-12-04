/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshFaceNormal {
    int field_b;
    int field_a;
    int field_e;
    static FridgePanelLayout field_c;
    static String field_d;

    final static void shutdownAppletServices(boolean param0) {
        if (!param0) {
          MeshFaceNormal.releaseStatics(25);
        }
        FridgeRoutePlanner.leaveFullscreen((byte) 112);
        if (TBomberAnimation.field_y != null) {
          WidgetStyle.detachCanvasInputListeners((byte) 70, TBomberAnimation.field_y);
        }
        LobbyRatingAndInvitePrompts.clearSharedKeyboardListener(-705481812);
        CreatureReferenceAndRemovalState.clearSharedMouseListener(-1);
        BomberTileDropAnimation.closeArchiveAndCacheServices((byte) 94);
        if (ClanLabelAndArtworkState.hasActiveLoginSocket((byte) 99)) {
          StandardContentDialog.field_fb.writeCipheredByte(1, (byte) 125);
          ConfirmedEmailAvailabilityValidator.flushOutgoingAccountPackets(0, 68);
        }
        GameStartedAndIgnoreListState.closeAccountTransport((byte) -96);
    }

    public static void releaseStatics(int param0) {
        if (param0 != 1) {
          field_c = (FridgePanelLayout) null;
          field_c = null;
          field_d = null;
          return;
        }
        field_c = null;
        field_d = null;
    }

    static {
        field_d = "<%0> wins!";
    }
}
