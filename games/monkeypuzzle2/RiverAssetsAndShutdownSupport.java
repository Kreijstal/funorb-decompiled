/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RiverAssetsAndShutdownSupport {
    static String field_d;
    static int[] field_c;
    static ResourceArchive field_b;
    static Sprite[] field_a;

    final static void shutdownClientServices(int param0) {
        ArchiveNetworkClient.exitFullscreenAndRestoreWindow((byte) 102);
        if (IntHashTable.field_e != null) {
          ValidationStatusIcon.detachCanvasInputListeners(IntHashTable.field_e, (byte) -118);
        }
        GameSocketAndFontSupport.clearSharedInputHandler(true);
        MatchingFieldValidator.clearSharedMouseHandler(false);
        ArchiveShutdownAndResponseSupport.closeArchiveAndCacheServices(param0);
        if (!LoginDialogAndPreviewState.hasLoginOrGameSocket(param0 + 25951)) {
          PacketBuffer.closeGameSocket(-1);
          return;
        }
        SectorCacheStore.field_c.writeCipheredByte(true, 1);
        SocketConnector.flushGamePackets((byte) -71, 0);
        PacketBuffer.closeGameSocket(-1);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 > -125) {
          return;
        }
        field_b = null;
        field_a = null;
        field_d = null;
    }

    static {
        field_c = new int[8192];
    }
}
