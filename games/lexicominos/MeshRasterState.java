/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshRasterState {
    private static int[] field_h;
    static int field_g;
    static int field_f;
    static int[] field_e;
    static int field_d;
    private static int[] field_i;
    private static int[] field_c;
    private static int[] field_b;
    static int field_a;

    private final static void setViewportBounds(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        field_f = param2 - param0;
        field_d = param3 - param1;
        MeshRasterState.centerProjection();
        if (field_e.length < field_d) {
          field_e = new int[LoginSessionState.roundUpPowerOfTwo(-102, field_d)];
        }
        int var4 = param1 * SoftwareRasterizer.field_f + param0;
        for (var5 = 0; var5 < field_d; var5++) {
          field_e[var5] = var4;
          var4 = var4 + SoftwareRasterizer.field_f;
        }
    }

    public static void clearStaticReferences() {
        field_e = null;
        field_b = null;
        field_i = null;
        field_c = null;
        field_h = null;
    }

    final static void syncViewportToRasterClip() {
        MeshRasterState.setViewportBounds(SoftwareRasterizer.field_g, SoftwareRasterizer.field_c, SoftwareRasterizer.field_e, SoftwareRasterizer.field_h);
    }

    private final static void centerProjection() {
        field_g = field_f / 2;
        field_a = field_d / 2;
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_c = new int[2048];
        field_e = new int[1024];
        field_h = new int[2048];
        field_i = new int[2048];
        field_b = new int[512];
        for (var0 = 1; var0 < 512; var0++) {
          field_b[var0] = 32768 / var0;
        }
        for (var0Lifetime1 = 1; var0Lifetime1 < 2048; var0Lifetime1++) {
          field_i[var0Lifetime1] = 65536 / var0Lifetime1;
        }
        for (var0Lifetime2 = 0; var0Lifetime2 < 2048; var0Lifetime2++) {
          field_c[var0Lifetime2] = (int)(65536.0 * Math.sin((double)var0Lifetime2 * 0.0030679615));
          field_h[var0Lifetime2] = (int)(65536.0 * Math.cos((double)var0Lifetime2 * 0.0030679615));
        }
    }
}
