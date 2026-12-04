/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedIncomingPacket extends IntrusiveNode {
    byte[] field_g;
    long field_k;
    static BitmapFont field_m;
    static int[] field_h;
    static int field_f;
    static PcmSample field_i;
    static int field_l;
    int field_j;

    final static void reopenLoginFormWithRetainedName(byte param0) {
        String var2 = (String) null;
        LevelSelectionMenu.showLoginFormWithPrefill(Cp1252AndClientTiming.field_a, 114, (String) null);
        if (param0 >= -53) {
          field_l = 108;
        }
    }

    final static void setOverlayLineMetrics(int param0, int param1, int param2, int param3, byte param4) {
        BouncyBall.field_w = param3;
        CampaignLevel.field_h = param1;
        ValidationStatusWidget.field_O = param0;
        CampaignKeyRequest.field_g = param2;
        if (param4 != -16) {
          field_l = -54;
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_m = null;
        field_h = null;
        int var1 = -12 % ((param0 - 45) / 52);
        field_i = null;
    }

    DelayedIncomingPacket(long param0, int param1, byte[] param2) {
        try {
          this.field_j = param1;
          this.field_k = param0;
          this.field_g = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mo.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = new int[]{-1, 1, 0, 0};
    }
}
