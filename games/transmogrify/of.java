/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class of {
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
        de.field_c[21] = SectorCacheStore.field_c;
        de.field_c[19] = ArchiveSourceManager.field_a;
        de.field_c[12] = SecondaryNodeDeque.field_f;
        de.field_c[8] = TextLineMetrics.field_c;
        de.field_c[15] = BufferedRandomAccessFile.field_b;
        de.field_c[5] = RasterStateSnapshot.field_i;
        de.field_c[6] = RasterStateSnapshot.field_i;
        de.field_c[0] = EmailFormatValidator.field_j;
        de.field_c[17] = DisplayNameSelectionPanel.field_H;
        de.field_c[16] = MusicPatchEnvelope.field_l;
        de.field_c[11] = cc.field_c;
        de.field_c[20] = ContextualRuntimeException.field_e;
        de.field_c[10] = uc.field_b;
        de.field_c[18] = ValidationStatusWidget.field_M;
        de.field_c[2] = CacheEntry.field_m;
        de.field_c[9] = SpriteState.field_q;
        de.field_c[7] = PendingServiceAcknowledgement.endGameLabel;
        de.field_c[14] = aa.field_h;
        de.field_c[1] = IntrusiveNode.field_e;
        de.field_c[param0] = i.field_e;
        de.field_c[13] = LoginCredentials.field_e;
        de.field_c[4] = TextHotspotBounds.field_m;
        de.field_c[3] = StripedProgressWidget.field_v;
    }

    static {
        field_b = "Change display name";
        field_f = new LoginMethod("usename");
        wordBuffer = new StringBuilder(12);
        field_d = new AccountRequestState();
    }
}
