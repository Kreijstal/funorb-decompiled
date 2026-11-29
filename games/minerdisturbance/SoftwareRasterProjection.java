/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoftwareRasterProjection {
    static int field_d;
    static int field_b;
    private static int[] field_i;
    static int[] field_g;
    private static int[] field_e;
    static int field_c;
    static int[] field_a;
    private static int[] field_h;
    static int field_f;

    private final static void centerProjection() {
        field_d = field_b / 2;
        field_c = field_f / 2;
    }

    final static void syncProjectionToRasterClip() {
        SoftwareRasterProjection.setProjectionViewportBounds(SoftwareRasterizer.field_a, SoftwareRasterizer.field_d, SoftwareRasterizer.field_k, SoftwareRasterizer.field_e);
    }

    private final static void setProjectionViewportBounds(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        field_b = param2 - param0;
        field_f = param3 - param1;
        SoftwareRasterProjection.centerProjection();
        if (field_a.length < field_f) {
          field_a = new int[CanvasSupport.roundUpPowerOfTwo(field_f, 15952)];
        }
        int var4 = param1 * SoftwareRasterizer.field_g + param0;
        for (var5 = 0; var5 < field_f; var5++) {
          field_a[var5] = var4;
          var4 = var4 + SoftwareRasterizer.field_g;
        }
    }

    public static void clearStaticReferences() {
        field_a = null;
        field_h = null;
        field_e = null;
        field_g = null;
        field_i = null;
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_g = new int[2048];
        field_e = new int[2048];
        field_i = new int[2048];
        field_h = new int[512];
        field_a = new int[1024];
        for (var0 = 1; var0 < 512; var0++) {
          field_h[var0] = 32768 / var0;
        }
        for (var0Lifetime1 = 1; var0Lifetime1 < 2048; var0Lifetime1++) {
          field_e[var0Lifetime1] = 65536 / var0Lifetime1;
        }
        for (var0Lifetime2 = 0; var0Lifetime2 < 2048; var0Lifetime2++) {
          field_g[var0Lifetime2] = (int)(65536.0 * Math.sin((double)var0Lifetime2 * 0.0030679615));
          field_i[var0Lifetime2] = (int)(65536.0 * Math.cos((double)var0Lifetime2 * 0.0030679615));
        }
    }
}
