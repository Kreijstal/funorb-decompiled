/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterProjectionViewport {
    static int[] field_e;
    static int[] field_d;
    private static int[] field_i;
    static int field_f;
    static int field_b;
    static int field_h;
    private static int[] field_g;
    private static int[] field_a;
    static int field_c;

    final static void useRasterClip() {
        RasterProjectionViewport.setViewportBounds(SoftwareRasterizer.field_b, SoftwareRasterizer.field_j, SoftwareRasterizer.field_l, SoftwareRasterizer.field_a);
    }

    public static void clearStaticReferences() {
        field_e = null;
        field_g = null;
        field_i = null;
        field_d = null;
        field_a = null;
    }

    private final static void centerProjection() {
        field_c = field_h / 2;
        field_b = field_f / 2;
    }

    private final static void setViewportBounds(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        field_h = param2 - param0;
        field_f = param3 - param1;
        RasterProjectionViewport.centerProjection();
        if (field_e.length < field_f) {
          field_e = new int[TileLightingAndSpriteDecoding.roundUpPowerOfTwo(field_f, -1)];
        }
        int var4 = param1 * SoftwareRasterizer.field_e + param0;
        for (var5 = 0; var5 < field_f; var5++) {
          field_e[var5] = var4;
          var4 = var4 + SoftwareRasterizer.field_e;
        }
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_d = new int[2048];
        field_e = new int[1024];
        field_g = new int[512];
        field_a = new int[2048];
        field_i = new int[2048];
        for (var0 = 1; var0 < 512; var0++) {
          field_g[var0] = 32768 / var0;
        }
        for (var0Lifetime1 = 1; var0Lifetime1 < 2048; var0Lifetime1++) {
          field_i[var0Lifetime1] = 65536 / var0Lifetime1;
        }
        for (var0Lifetime2 = 0; var0Lifetime2 < 2048; var0Lifetime2++) {
          field_d[var0Lifetime2] = (int)(65536.0 * Math.sin((double)var0Lifetime2 * 0.0030679615));
          field_a[var0Lifetime2] = (int)(65536.0 * Math.cos((double)var0Lifetime2 * 0.0030679615));
        }
    }
}
