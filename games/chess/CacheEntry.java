/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class CacheEntry extends DualLinkNode {
    static int field_w;
    int field_q;
    static FullscreenNoticeType field_t;
    static String[] field_r;
    static int field_u;
    static IndexedSprite field_s;
    static SecondaryNodeHashTable field_v;

    abstract boolean isSoftReference(int param0);

    abstract Object getValue(int param0);

    final static void decreaseMasterVolume(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (AudioVolumeAndLobbyText.field_b <= 10) {
          ClientAudioAndRenderSupport.setMasterVolumeFromLevel(80, 0);
          var1 = 4 % ((-52 - param0) / 51);
          return;
        }
        ClientAudioAndRenderSupport.setMasterVolumeFromLevel(80, AudioVolumeAndLobbyText.field_b - 10);
        var1Lifetime1 = 4 % ((-52 - param0) / 51);
    }

    CacheEntry(int param0) {
        this.field_q = param0;
    }

    public static void clearStaticReferences(boolean param0) {
        field_s = null;
        field_t = null;
        field_v = null;
        if (param0) {
          CacheEntry.clearStaticReferences(false);
          field_r = null;
          return;
        }
        field_r = null;
    }

    static {
        field_r = new String[]{"By rating", "By win percentage"};
        field_t = new FullscreenNoticeType();
    }
}
