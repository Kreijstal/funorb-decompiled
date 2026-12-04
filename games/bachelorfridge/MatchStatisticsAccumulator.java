/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchStatisticsAccumulator {
    int[] field_w;
    int[] field_b;
    int[] field_k;
    int[] field_c;
    int[] field_l;
    boolean[] field_j;
    int[] field_y;
    int[] field_f;
    int[] field_v;
    int[] field_i;
    static String field_h;
    int[] field_B;
    long[] field_C;
    int[] field_g;
    int[] field_F;
    long[] field_t;
    int[] field_o;
    boolean[] field_u;
    int[] field_p;
    int[] field_q;
    private BattleState field_z;
    boolean[] field_d;
    long[] field_r;
    boolean[] field_x;
    int[] field_e;
    boolean[] field_G;
    int[] field_E;
    int[] field_I;
    int[] field_n;
    boolean[] field_a;
    int[] field_s;
    int[] field_A;
    int[][] field_m;
    int[] field_D;

    public static void releaseStatics(int param0) {
        field_h = null;
        if (param0 != 2) {
          field_h = (String) null;
        }
    }

    final PlayerMatchStats createPlayerMatchStats(byte param0, int param1) {
        int var4 = BachelorFridge.field_y;
        int var3 = 0;
        int var3Lifetime1;
        if (1 == this.field_z.field_o) {
          var3 = this.field_w[param1];
          if (param0 != 9) {
            MatchStatisticsAccumulator.releaseStatics(-63);
            return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3);
          }
          return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3);
        }
        if (2 != this.field_z.field_o) {
          if (this.field_z.field_o != 3) {
            if (param0 != 9) {
              MatchStatisticsAccumulator.releaseStatics(-63);
              return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3);
            }
            return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3);
          }
          var3 = this.field_s[param1];
          if (param0 == 9) {
            return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3);
          }
          MatchStatisticsAccumulator.releaseStatics(-63);
          return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3);
        }
        var3Lifetime1 = this.field_A[param1];
        if (param0 == 9) {
          return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3Lifetime1);
        }
        MatchStatisticsAccumulator.releaseStatics(-63);
        return new PlayerMatchStats(this.field_f[param1], this.field_b[param1], this.field_F[param1], this.field_i[param1], this.field_l[param1], this.field_v[param1], this.field_E[param1], this.field_e[param1], this.field_p[param1], this.field_I[param1], this.field_D[param1], this.field_B[param1], this.field_k[param1], this.field_c[param1], this.field_o[param1], this.field_g[param1], this.field_q[param1], var3Lifetime1);
    }

    final static boolean scheduleSessionReconnect(int param0) {
        CreatureSpriteRenderer.field_f = true;
        StandardContentDialog.field_hb = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) + (long)param0;
        return DirectionalCreatureParticleBurst.field_j == 11 ? true : false;
    }

    MatchStatisticsAccumulator(BattleState param0) {
        int var2_int = 0;
        try {
          this.field_z = param0;
          var2_int = this.field_z.playerCount;
          this.field_m = new int[var2_int][50];
          this.field_v = new int[var2_int];
          this.field_C = new long[var2_int];
          this.field_o = new int[var2_int];
          this.field_B = new int[var2_int];
          this.field_q = new int[var2_int];
          this.field_f = new int[var2_int];
          this.field_g = new int[var2_int];
          this.field_G = new boolean[var2_int];
          this.field_p = new int[var2_int];
          this.field_l = new int[var2_int];
          this.field_F = new int[var2_int];
          this.field_n = new int[var2_int];
          this.field_s = new int[var2_int];
          this.field_w = new int[var2_int];
          this.field_I = new int[var2_int];
          this.field_d = new boolean[var2_int];
          this.field_A = new int[var2_int];
          this.field_a = new boolean[var2_int];
          this.field_i = new int[var2_int];
          this.field_j = new boolean[var2_int];
          this.field_k = new int[var2_int];
          this.field_e = new int[var2_int];
          this.field_E = new int[var2_int];
          this.field_t = new long[var2_int];
          this.field_b = new int[var2_int];
          this.field_r = new long[var2_int];
          this.field_x = new boolean[var2_int];
          this.field_y = new int[var2_int];
          this.field_D = new int[var2_int];
          this.field_u = new boolean[var2_int];
          this.field_c = new int[var2_int];
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "paa.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = "The fridge can only house 8 creatures at a time, the freezer is used to store extra creatures";
    }
}
