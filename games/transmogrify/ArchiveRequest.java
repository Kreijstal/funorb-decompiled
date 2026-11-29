/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    static PendingScoreSubmission field_t;
    volatile boolean field_m;
    static IntrusiveDeque field_r;
    boolean field_o;
    private static DynamicTextParameterType field_u;
    boolean field_p;
    static AccountRequestState field_v;
    static Sprite[] field_l;
    static Sprite field_s;
    static int unlockedAchievementMask;
    static BitmapFont field_q;

    final static String formatPageNumberAndCount(byte param0, int param1) {
        int var2 = -95 % ((param0 - 72) / 37);
        return param1 + "/" + IntHashTable.field_b.length;
    }

    final static DynamicTextParameterType[] listClientParameterTypes(int param0) {
        if (param0 == -26481) {
          return new DynamicTextParameterType[]{WordLanguage.field_m, DialogAndOverlayRendering.field_d, PacketBuffer.field_l, field_u, PcmOutputWorker.field_e, UpdateHandshakeAndSpriteResources.field_b, StandardContentDialog.field_db, UpdateHandshakeAndSpriteResources.field_d, QueuedPayloadRequest.field_g, CrossfadingMidiPcmStream.field_m, StartupLogoAndArchiveText.field_c, WidgetStyleNodeBase.field_q, ProgressMessageDialog.field_cb, TextHotspotBounds.field_g};
        }
        return (DynamicTextParameterType[]) null;
    }

    public static void clearStaticReferences(boolean param0) {
        field_s = null;
        field_t = null;
        field_l = null;
        field_u = null;
        field_v = null;
        field_q = null;
        if (param0) {
          field_r = null;
          return;
        }
        field_t = (PendingScoreSubmission) null;
        field_r = null;
    }

    abstract int getProgressPercent(int param0);

    abstract byte[] getData(int param0);

    ArchiveRequest() {
        this.field_m = true;
    }

    static {
        field_t = null;
        field_r = new IntrusiveDeque();
        field_u = new DynamicTextParameterType(4, 1, 1, 1);
    }
}
