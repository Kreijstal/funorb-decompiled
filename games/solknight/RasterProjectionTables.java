/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterProjectionTables {
    private static int[] field_g;
    static int[] field_d;
    static int[] field_c;
    static int field_i;
    static int field_e;
    private static int[] field_h;
    static int field_f;
    private static int[] field_b;
    static int field_a;

    final static void syncRasterClip() {
        RasterProjectionTables.setViewportBounds(SoftwareRasterizer.field_b, SoftwareRasterizer.field_l, SoftwareRasterizer.field_k, SoftwareRasterizer.field_e);
    }

    private final static void setViewportBounds(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        field_i = param2 - param0;
        field_a = param3 - param1;
        RasterProjectionTables.centerProjection();
        if (field_d.length < field_a) {
          field_d = new int[FiringInstructions.roundUpPowerOfTwo(field_a, true)];
        }
        int var4 = param1 * SoftwareRasterizer.field_a + param0;
        for (var5 = 0; var5 < field_a; var5++) {
          field_d[var5] = var4;
          var4 = var4 + SoftwareRasterizer.field_a;
        }
    }

    public static void clearStaticReferences() {
        field_d = null;
        field_h = null;
        field_g = null;
        field_c = null;
        field_b = null;
    }

    private final static void centerProjection() {
        field_f = field_i / 2;
        field_e = field_a / 2;
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_c = new int[2048];
        field_d = new int[1024];
        field_g = new int[2048];
        field_h = new int[512];
        field_b = new int[2048];
        for (var0 = 1; var0 < 512; var0++) {
          field_h[var0] = 32768 / var0;
        }
        for (var0Lifetime1 = 1; var0Lifetime1 < 2048; var0Lifetime1++) {
          field_g[var0Lifetime1] = 65536 / var0Lifetime1;
        }
        for (var0Lifetime2 = 0; var0Lifetime2 < 2048; var0Lifetime2++) {
          field_c[var0Lifetime2] = (int)(65536.0 * Math.sin((double)var0Lifetime2 * 0.0030679615));
          field_b[var0Lifetime2] = (int)(65536.0 * Math.cos((double)var0Lifetime2 * 0.0030679615));
        }
    }
}
