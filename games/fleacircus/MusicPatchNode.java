/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchNode extends IntrusiveNode {
    int field_j;
    int field_A;
    int field_l;
    int field_r;
    int field_C;
    MusicPatch field_D;
    int field_B;
    RawPcmStream field_k;
    int field_F;
    int field_w;
    PcmSample field_z;
    int field_t;
    int field_o;
    MusicPatchEnvelope field_i;
    static RgbSprite field_m;
    int field_q;
    int field_p;
    int field_n;
    int field_v;
    int field_x;
    static RgbSprite field_s;
    int field_u;
    static String field_y;
    int field_E;

    final void releaseReferences(int param0) {
        int var2 = 4 % ((param0 - 40) / 58);
        this.field_i = null;
        this.field_z = null;
        this.field_k = null;
        this.field_D = null;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_m = null;
        field_s = null;
        field_y = null;
        if (param0 >= -90) {
          MusicPatchNode.clearDeclaredStaticReferences(40);
        }
    }

    final static void defineMenuPageLayout(int param0, int param1, int[] param2, int param3, int param4, int param5, int param6) {
        try {
          AwardListRequest.field_p[param5] = param2;
          AwardListRequest.field_t[param5] = param1;
          AwardListRequest.field_l[param5] = param3;
          AwardListRequest.field_j[param5] = param6;
          if (param4 > -116) {
            field_y = (String) null;
          }
          AwardListRequest.field_r[param5] = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "tk.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    MusicPatchNode() {
    }

    static {
        field_y = "Create";
    }
}
