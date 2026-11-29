/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    int field_G;
    int field_m;
    int field_c;
    int field_J;
    byte[] field_z;
    int[][] field_r;
    int field_p;
    int field_u;
    int field_i;
    int[] field_k;
    static String field_n;
    int[] field_x;
    int field_t;
    byte[] field_A;
    static QuickChatParameterType field_o;
    int field_F;
    int field_E;
    byte[] field_I;
    byte field_B;
    int field_d;
    int field_e;
    byte[] field_C;
    int[] field_g;
    static String field_b;
    boolean[] field_y;
    byte[] field_D;
    int[] field_s;
    int field_h;
    int field_v;
    int[][] field_l;
    byte[] field_H;
    byte[][] field_w;
    boolean[] field_a;
    int field_f;
    static String field_j;
    int[][] field_q;

    final static void settleDialogAnimations(byte param0) {
        if (TunnelCamera.field_Z != null) {
          TunnelCamera.field_Z.snapAndPruneDialogs((byte) -3);
        }
        if (AccountDiagnosticsAndInterfaceResources.field_c != null) {
          AccountDiagnosticsAndInterfaceResources.field_c.freezeNormalProgressAnimation((byte) 127);
        }
        FullscreenStatusDialog.resetTooltipState((byte) -107);
        if (param0 < -99) {
          return;
        }
        Bzip2State.settleDialogAnimations((byte) -85);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 12) {
          return;
        }
        field_b = null;
        field_o = null;
        field_j = null;
        field_n = null;
    }

    Bzip2State() {
        this.field_p = 0;
        this.field_m = 0;
        this.field_C = new byte[256];
        this.field_I = new byte[18002];
        this.field_g = new int[6];
        this.field_k = new int[256];
        this.field_r = new int[6][258];
        this.field_s = new int[16];
        this.field_x = new int[257];
        this.field_y = new boolean[256];
        this.field_H = new byte[4096];
        this.field_D = new byte[18002];
        this.field_a = new boolean[16];
        this.field_w = new byte[6][258];
        this.field_l = new int[6][258];
        this.field_q = new int[6][258];
    }

    static {
        field_o = new QuickChatParameterType(7, 0, 1, 1);
        field_b = null;
        field_j = "The alien inhabitants have some highly advanced#technology - but unlike us, they have yet#to master long-distance space travel.";
    }
}
