/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class WeightedCacheEntry extends DualLinkNode {
    static String field_m;
    int field_n;
    static int[] field_l;

    public static void releaseDeclaredStaticReferences(int param0) {
        field_l = null;
        if (param0 != 31438) {
          field_l = (int[]) null;
          field_m = null;
          return;
        }
        field_m = null;
    }

    final static void readCampaignKeyResponse(int param0) {
        CipherPacketBuffer var3 = null;
        CampaignKeyRequest var1 = (CampaignKeyRequest) (RasterStateSupport.field_c.beginForward(32073));
        int var2 = -21 / ((param0 - 61) / 40);
        if (var1 != null) {
          var3 = ConfirmedEmailAvailabilityValidator.field_n;
          var1.field_j = new int[]{var3.readInt((byte) -98), var3.readInt((byte) 126), var3.readInt((byte) 126), var3.readInt((byte) 14)};
          var1.unlink(false);
          return;
        }
        GameLoginHandshake.closeGameSocket(4);
    }

    abstract Object getCachedValue(int param0);

    abstract boolean isSoftCacheEntry(int param0);

    WeightedCacheEntry(int param0) {
        this.field_n = param0;
    }

    static {
        field_m = "Unfortunately your configuration doesn't support fullscreen mode.";
    }
}
