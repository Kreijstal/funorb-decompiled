/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuArtworkSupport {
    static RgbSprite field_c;
    static int field_b;
    static IndexedSprite[] field_a;
    static AccountServiceResult field_d;

    public static void resetStaticState(int param0) {
        if (param0 >= 109) {
          field_c = null;
          field_a = null;
          field_d = null;
          return;
        }
        field_b = 95;
        field_c = null;
        field_a = null;
        field_d = null;
    }

    final static boolean ensureArchiveMasterIndexLoaded(int param0) {
        int var1 = -2 % ((param0 - 72) / 39);
        return DisplayMode.field_a.loadMasterIndex(64);
    }

    final static int getOverlayMenuHeight(int param0) {
        if (param0 != 32059) {
          field_b = -26;
          return HyperlinkPainter.field_e - SocialContact.field_rb;
        }
        return HyperlinkPainter.field_e - SocialContact.field_rb;
    }

    static {
    }
}
