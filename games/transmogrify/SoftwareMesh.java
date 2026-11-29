/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SoftwareMesh {
    short[] field_L;
    private boolean field_z;
    int[] field_Q;
    int[] field_m;
    short[] field_s;
    short[] field_n;
    int field_k;
    short[] field_v;
    static String field_I;
    short[] field_J;
    int[] field_D;
    static String field_q;
    short field_l;
    short field_M;
    short[] field_N;
    int field_i;
    int[] field_E;
    short[] field_e;
    short[] field_B;
    short field_C;
    short[] field_d;
    int[] field_a;
    byte[] field_y;
    int field_P;
    int[] field_g;
    int[] field_j;
    short[] field_H;
    short[] field_G;
    short[] field_f;
    int[] field_p;
    short[] field_b;
    int field_t;
    short[] field_o;
    short[] field_F;
    short[] field_r;
    static String field_x;
    int[] field_c;
    int field_O;
    int field_u;
    byte field_w;
    short[] field_A;
    short[] field_h;

    final void computeVertexBounds(int param0) {
        int var8 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var9;
        int var10;
        int var11;
        int var12;
        var12 = Transmogrify.field_A ? 1 : 0;
        if (this.field_z) {
          return;
        }
        this.field_z = true;
        var2 = 32767;
        var3 = 32767;
        var4 = 32767;
        if (param0 != 22856) {
          return;
        }
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; var8 < this.field_M; var8++) {
          var9 = this.field_v[var8];
          var10 = this.field_d[var8];
          if (var10 > var6) {
            var6 = var10;
          }
          if (var9 > var5) {
            var5 = var9;
          }
          if (var10 < var3) {
            var3 = var10;
          }
          var11 = this.field_B[var8];
          if (var9 < var2) {
            var2 = var9;
          }
          if (var11 < var4) {
            var4 = var11;
          }
          if (var7 < var11) {
            var7 = var11;
          }
        }
        this.field_P = var2;
        this.field_i = var7;
        this.field_u = var6;
        this.field_O = var3;
        this.field_t = var5;
        this.field_k = var4;
    }

    final void translateVertices(int param0, int param1, int param2, byte param3) {
        int var6 = Transmogrify.field_A ? 1 : 0;
        int var5 = 0;
        if (param3 >= -126) {
          this.field_h = (short[]) null;
        }
        while (this.field_M > var5) {
          this.field_v[var5] = (short)(this.field_v[var5] + param1);
          this.field_d[var5] = (short)(this.field_d[var5] + param2);
          this.field_B[var5] = (short)(this.field_B[var5] + param0);
          var5++;
        }
        this.invalidateVertexBounds(10);
    }

    final static String formatCookieExpiryDate(long param0, byte param1) {
        AppletNavigationAndCookies.field_a.setTime(new Date(param0));
        int var3 = AppletNavigationAndCookies.field_a.get(7);
        int var4 = AppletNavigationAndCookies.field_a.get(5);
        int var5 = AppletNavigationAndCookies.field_a.get(2);
        int var6 = AppletNavigationAndCookies.field_a.get(1);
        int var7 = AppletNavigationAndCookies.field_a.get(11);
        if (param1 >= -76) {
          SoftwareMesh.formatCookieExpiryDate(-53L, (byte) 59);
        }
        int var8 = AppletNavigationAndCookies.field_a.get(12);
        int var9 = AppletNavigationAndCookies.field_a.get(13);
        return WeekdayNamesAndMenuAssets.field_b[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + SoundEffectsAndDateLabels.field_b[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 38) {
          field_q = (String) null;
        }
        field_q = null;
        field_I = null;
        field_x = null;
    }

    final void scaleVertices(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = Transmogrify.field_A ? 1 : 0;
        for (var6 = 0; var6 < this.field_M; var6++) {
          this.field_v[var6] = (short)(param2 * this.field_v[var6] / param0);
          this.field_d[var6] = (short)(param3 * this.field_d[var6] / param0);
          this.field_B[var6] = (short)(this.field_B[var6] * param4 / param0);
        }
        this.invalidateVertexBounds(param1 ^ -22855);
        if (param1 != -22861) {
          this.invalidateVertexBounds(118);
        }
    }

    private final void invalidateVertexBounds(int param0) {
        this.field_z = false;
        if (param0 != 10) {
          this.invalidateVertexBounds(93);
        }
    }

    SoftwareMesh() {
        this.field_z = false;
        this.field_w = (byte) 0;
    }

    static {
        field_q = "Login: ";
        field_x = "Unfortunately your configuration doesn't support fullscreen mode.";
    }
}
