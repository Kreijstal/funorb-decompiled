/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TriangleRasterViewport {
    static int field_d;
    private static int[] field_f;
    static int[] field_b;
    static int field_i;
    static int field_c;
    static int field_e;
    private static int[] field_h;
    static int[] field_g;
    private static int[] field_a;

    private final static void updateViewportCenter() {
        field_i = field_d / 2;
        field_c = field_e / 2;
    }

    final static void syncViewportToRasterClip() {
        TriangleRasterViewport.setViewportBounds(SoftwareRasterizer.field_a, SoftwareRasterizer.field_k, SoftwareRasterizer.field_c, SoftwareRasterizer.field_l);
    }

    private final static void setViewportBounds(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        field_d = param2 - param0;
        field_e = param3 - param1;
        TriangleRasterViewport.updateViewportCenter();
        if (field_b.length < field_e) {
          field_b = new int[FullscreenNoticeType.roundUpPowerOfTwo(true, field_e)];
        }
        int var4 = param1 * SoftwareRasterizer.width + param0;
        for (var5 = 0; var5 < field_e; var5++) {
          field_b[var5] = var4;
          var4 = var4 + SoftwareRasterizer.width;
        }
    }

    public static void clearStaticReferences() {
        field_b = null;
        field_h = null;
        field_a = null;
        field_g = null;
        field_f = null;
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_f = new int[2048];
        field_b = new int[1024];
        field_h = new int[512];
        field_a = new int[2048];
        field_g = new int[2048];
        for (var0 = 1; var0 < 512; var0++) {
          field_h[var0] = 32768 / var0;
        }
        for (var0Lifetime1 = 1; var0Lifetime1 < 2048; var0Lifetime1++) {
          field_a[var0Lifetime1] = 65536 / var0Lifetime1;
        }
        for (var0Lifetime2 = 0; var0Lifetime2 < 2048; var0Lifetime2++) {
          field_g[var0Lifetime2] = (int)(65536.0 * Math.sin((double)var0Lifetime2 * 0.0030679615));
          field_f[var0Lifetime2] = (int)(65536.0 * Math.cos((double)var0Lifetime2 * 0.0030679615));
        }
    }
}
