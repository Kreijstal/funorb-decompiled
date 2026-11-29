/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardQuery extends IntrusiveNode {
    int field_r;
    static IndexedSprite[] field_v;
    int field_q;
    static int field_s;
    String[][] field_t;
    static ResourceArchive field_o;
    int field_k;
    int[][] field_j;
    int field_m;
    boolean field_l;
    int field_u;
    int field_p;
    static String field_n;

    public static void clearStaticReferences(byte param0) {
        field_o = null;
        field_n = null;
        field_v = null;
        int var1 = -24 % ((-47 - param0) / 56);
    }

    final static void showQuickChatMenu(byte param0, QuickChatMenu param1) {
        if (param1 == null) {
          return;
        }
        LobbyTextIconWidget.field_Fb = param1;
        ArchiveLoadingProgress.field_c.field_I.clear(param0 ^ 31039);
        ArchiveLoadingProgress.field_c.addChildWidget((byte) 126, LobbyTextIconWidget.field_Fb);
        if (param0 != -18) {
          return;
        }
        try {
          MusicVolumeAndChatState.field_c = true;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "pg.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountRequestText getAccountIdentifierRequestText(int param0) {
        if (param0 != -12316) {
          return (AccountRequestText) null;
        }
        return new AccountRequestText(DebouncedFieldValidator.getActiveAccountIdentifier(param0 ^ -12410), DraggableWidgetContainer.isAccountNameCheckPending(param0 + 12205));
    }

    LeaderboardQuery() {
    }

    static {
        field_n = "Concluded";
    }
}
