/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameAndTextResources {
    static LoginMethod field_f;
    static int field_c;
    static String field_b;
    static PcmStreamMixer field_a;
    static StringBuilder wordBuffer;
    static AccountRequestState field_d;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        wordBuffer = null;
        field_a = null;
        if (param0 == -21068) {
          field_f = null;
          return;
        }
        wordBuffer = (StringBuilder) null;
        field_f = null;
    }

    final static void populateLocalizedMenuLabels(int param0) {
        SharedTextAndAccountResults.field_c[21] = SectorCacheStore.field_c;
        SharedTextAndAccountResults.field_c[19] = ArchiveSourceManager.field_a;
        SharedTextAndAccountResults.field_c[12] = SecondaryNodeDeque.field_f;
        SharedTextAndAccountResults.field_c[8] = TextLineMetrics.field_c;
        SharedTextAndAccountResults.field_c[15] = BufferedRandomAccessFile.field_b;
        SharedTextAndAccountResults.field_c[5] = RasterStateSnapshot.field_i;
        SharedTextAndAccountResults.field_c[6] = RasterStateSnapshot.field_i;
        SharedTextAndAccountResults.field_c[0] = EmailFormatValidator.field_j;
        SharedTextAndAccountResults.field_c[17] = DisplayNameSelectionPanel.field_H;
        SharedTextAndAccountResults.field_c[16] = MusicPatchEnvelope.field_l;
        SharedTextAndAccountResults.field_c[11] = SpriteDecodeAndTextResources.field_c;
        SharedTextAndAccountResults.field_c[20] = ContextualRuntimeException.field_e;
        SharedTextAndAccountResults.field_c[10] = OverlayTextAndClientControls.field_b;
        SharedTextAndAccountResults.field_c[18] = ValidationStatusWidget.field_M;
        SharedTextAndAccountResults.field_c[2] = CacheEntry.field_m;
        SharedTextAndAccountResults.field_c[9] = SpriteState.field_q;
        SharedTextAndAccountResults.field_c[7] = PendingServiceAcknowledgement.endGameLabel;
        SharedTextAndAccountResults.field_c[14] = AccountAndGraphicsLoadingResources.field_h;
        SharedTextAndAccountResults.field_c[1] = IntrusiveNode.field_e;
        SharedTextAndAccountResults.field_c[param0] = ClientAppletAndStartupResources.field_e;
        SharedTextAndAccountResults.field_c[13] = LoginCredentials.field_e;
        SharedTextAndAccountResults.field_c[4] = TextHotspotBounds.field_m;
        SharedTextAndAccountResults.field_c[3] = StripedProgressWidget.field_v;
    }

    static {
        field_b = "Change display name";
        field_f = new LoginMethod("usename");
        wordBuffer = new StringBuilder(12);
        field_d = new AccountRequestState();
    }
}
