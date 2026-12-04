/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterProjectionViewport {
    static int field_h;
    private static int[] field_a;
    static int[] field_f;
    private static int[] field_g;
    static int[] field_e;
    private static int[] field_c;
    static int field_d;
    static int field_i;
    static int field_b;

    public static void clearStaticReferences() {
        field_e = null;
        field_g = null;
        field_a = null;
        field_f = null;
        field_c = null;
    }

    final static void syncRasterClip() {
        RasterProjectionViewport.setViewportBounds(SoftwareRasterizer.field_j, SoftwareRasterizer.field_f, SoftwareRasterizer.field_h, SoftwareRasterizer.field_e);
    }

    private final static void updateViewportCenter() {
        field_d = field_b / 2;
        field_h = field_i / 2;
    }

    private final static void setViewportBounds(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        field_b = param2 - param0;
        field_i = param3 - param1;
        RasterProjectionViewport.updateViewportCenter();
        if (field_e.length < field_i) {
          field_e = new int[DisplayNameSelectionPanel.roundUpPowerOfTwo(-912121912, field_i)];
        }
        int var4 = param1 * SoftwareRasterizer.field_i + param0;
        for (var5 = 0; var5 < field_i; var5++) {
          field_e[var5] = var4;
          var4 = var4 + SoftwareRasterizer.field_i;
        }
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_a = new int[2048];
        field_f = new int[2048];
        field_e = new int[1024];
        field_c = new int[2048];
        field_g = new int[512];
        for (var0 = 1; var0 < 512; var0++) {
          field_g[var0] = 32768 / var0;
        }
        for (var0Lifetime1 = 1; var0Lifetime1 < 2048; var0Lifetime1++) {
          field_a[var0Lifetime1] = 65536 / var0Lifetime1;
        }
        for (var0Lifetime2 = 0; var0Lifetime2 < 2048; var0Lifetime2++) {
          field_f[var0Lifetime2] = (int)(65536.0 * Math.sin((double)var0Lifetime2 * 0.0030679615));
          field_c[var0Lifetime2] = (int)(65536.0 * Math.cos((double)var0Lifetime2 * 0.0030679615));
        }
    }
}
