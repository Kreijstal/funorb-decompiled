/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingServerRequest extends IntrusiveNode {
    static RgbSprite field_j;
    static String field_h;
    static MusicTrack field_o;
    static int field_l;
    int field_m;
    static String field_k;
    static ResourceArchive field_i;
    int field_n;

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_i = null;
        field_o = null;
        if (param0 > -100) {
          return;
        }
        field_j = null;
        field_k = null;
    }

    private PendingServerRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_h = "Waiting for graphics";
        field_k = "Now head back to the lift to finish the level.";
    }
}
