/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchNode extends IntrusiveNode {
    int field_z;
    int field_s;
    int field_k;
    MusicPatch field_p;
    int field_v;
    int field_l;
    int field_t;
    int field_i;
    static int field_F;
    int field_r;
    int field_j;
    static AccountFeedbackAndFrameHistory field_E;
    int field_n;
    int field_q;
    PcmSample field_u;
    int field_x;
    int field_h;
    int field_o;
    MusicPatchEnvelope field_D;
    int field_A;
    RawPcmStream field_w;
    static int field_y;
    int field_m;
    static int[] field_B;
    int field_C;

    final void releaseReferences(byte param0) {
        this.field_D = null;
        if (param0 <= 90) {
          return;
        }
        this.field_w = null;
        this.field_u = null;
        this.field_p = null;
    }

    final static void submitLoginCredentials(int param0, String param1, String param2) {
        try {
          MenuAndCacheResources.startLoginWithCredentials(param2, false, param1, false);
          if (param0 != 8192) {
            String var4 = (String) null;
            MusicPatchNode.submitLoginCredentials(40, (String) null, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "hg.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_B = null;
        if (param0 != 8192) {
          MusicPatchNode.clearDeclaredStaticReferences(15);
          field_E = null;
          return;
        }
        field_E = null;
    }

    MusicPatchNode() {
    }

    static {
        field_F = 0;
        field_E = new AccountFeedbackAndFrameHistory();
        field_B = new int[8192];
    }
}
