/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongObjectCacheEntry extends ObjectCacheEntry {
    static ResourceArchive field_G;
    static String[] field_x;
    static NineSliceFrame field_y;
    static int field_A;
    static int field_C;
    static String field_z;
    private Object field_B;
    static int field_F;
    static int field_E;
    static String field_D;

    final boolean isSoftReference(int param0) {
        if (param0 != 0) {
          return false;
        }
        return false;
    }

    final Object getValue(int param0) {
        if (param0 > -114) {
          field_z = (String) null;
          return this.field_B;
        }
        return this.field_B;
    }

    StrongObjectCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_B = param0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ld.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_y = null;
        field_D = null;
        field_z = null;
        field_x = null;
        if (param0 == 13438) {
          field_G = null;
          return;
        }
        StrongObjectCacheEntry.clearStaticReferences(64);
        field_G = null;
    }

    final static void resetTooltipState(byte param0) {
        if (param0 != -111) {
          return;
        }
        QuickChatPhraseLoader.field_c = false;
        LoginCredentialsFactory.field_c = -1;
        LoginIdentifier.field_f = -1;
        PendingRankingTableRequest.field_m = null;
        ArchiveRequest.field_v = 0;
    }

    static {
        field_x = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_A = 0;
        field_E = -1;
        field_F = 0;
        field_D = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
    }
}
