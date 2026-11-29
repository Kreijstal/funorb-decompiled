/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static boolean[] field_d;
    static int field_a;
    static Sprite[] field_b;
    static String field_c;
    static Sprite[] field_e;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_d = null;
        int var1 = -61 / ((17 - param0) / 56);
        field_b = null;
        field_c = null;
    }

    final static boolean refreshReconnectDeadlineAndCheckStage(int param0) {
        TorquingTextResources.field_c = true;
        DualLinkNode.field_k = 15000L + ClientClock.correctedCurrentTimeMillis(-1);
        if (param0 == 64) {
          return CachedTextureProvider.field_i == 11 ? true : false;
        }
        field_a = 82;
        return CachedTextureProvider.field_i == 11 ? true : false;
    }

    static {
        field_d = new boolean[64];
        field_c = "MEDIUM";
    }
}
