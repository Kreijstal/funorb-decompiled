/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TrackedSoundNode extends IntrusiveNode {
    IntrusiveNode field_j;
    static int field_k;
    int field_l;
    RawPcmStream field_h;
    static String field_m;
    static int field_i;

    public static void resetStaticState(boolean param0) {
        field_m = null;
        if (param0) {
          field_k = -37;
        }
    }

    private TrackedSoundNode() throws Throwable {
        throw new Error();
    }

    static {
        field_k = -1605303501;
        field_m = "Unable to connect to the data server. Please check any firewall you are using.";
    }
}
