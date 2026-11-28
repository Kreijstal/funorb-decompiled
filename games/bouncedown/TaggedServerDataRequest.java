/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TaggedServerDataRequest extends IntrusiveNode {
    static RgbSprite field_n;
    static int field_i;
    static volatile long field_k;
    static String field_m;
    static CipherPacketBuffer field_g;
    static BitmapFont field_h;
    int field_j;
    int field_l;

    public static void resetStaticState(boolean param0) {
        field_m = null;
        field_h = null;
        if (param0) {
          field_n = null;
          field_g = null;
          return;
        }
        field_k = 68L;
        field_n = null;
        field_g = null;
    }

    final static ResourceArchive openResourceArchiveWithCacheOptions(int param0, boolean param1, int param2, int param3, boolean param4) {
        if (param3 == 0) {
          return DelayedIncomingPacket.openCachedResourceArchive(param1, (byte) -104, false, param0, param4, param2);
        }
        field_i = 4;
        return DelayedIncomingPacket.openCachedResourceArchive(param1, (byte) -104, false, param0, param4, param2);
    }

    private TaggedServerDataRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_m = "Friends can be added in multiplayer<nbsp>games";
        field_k = 0L;
    }
}
