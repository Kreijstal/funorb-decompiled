/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientNoticeArtwork {
    static FullscreenNoticeType field_a;
    static String field_c;
    static RgbSprite field_b;

    final static void drawClientNoticeFrame(int param0) {
        int var1 = WorldParticle.getNoticeContentWidth((byte) -18);
        int var2 = SavedAchievementRequest.getNoticeContentHeight(0);
        if (param0 == -1178583839) {
          ContextualClientException.field_b.drawFrame(-123, -RememberedLoginMethod.field_d + AchievementSubmission.field_o, var2 + (CachedArchiveSource.field_z << 1), AccountInterfaceSupport.field_h - CachedArchiveSource.field_z, (RememberedLoginMethod.field_d << 1) + var1);
          TilePathCandidate.drawNoticeTextRows((byte) -22);
          return;
        }
        field_b = (RgbSprite) null;
        ContextualClientException.field_b.drawFrame(-123, -RememberedLoginMethod.field_d + AchievementSubmission.field_o, var2 + (CachedArchiveSource.field_z << 1), AccountInterfaceSupport.field_h - CachedArchiveSource.field_z, (RememberedLoginMethod.field_d << 1) + var1);
        TilePathCandidate.drawNoticeTextRows((byte) -22);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != -1178583839) {
          field_c = (String) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_c = "Prepare your defences!";
        field_a = new FullscreenNoticeType();
    }
}
