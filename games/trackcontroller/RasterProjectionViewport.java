/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterProjectionViewport {
    static int[] field_i;
    private static int[] field_c;
    private static int[] field_f;
    static int field_d;
    static int field_a;
    static int field_h;
    static int field_g;
    private static int[] field_e;
    private static int[] field_b;

    public static void clearStaticReferences() {
        field_i = null;
        field_e = null;
        field_c = null;
        field_b = null;
        field_f = null;
    }

    private final static void centerProjection() {
        field_h = field_g / 2;
        field_a = field_d / 2;
    }

    final static void syncViewportToRasterClip() {
        RasterProjectionViewport.setViewportBounds(SoftwareRasterizer.clipLeft, SoftwareRasterizer.clipTop, SoftwareRasterizer.clipRight, SoftwareRasterizer.clipBottom);
    }

    private final static void setViewportBounds(int param0, int param1, int param2, int param3) {
        int var5 = 0;
        field_g = param2 - param0;
        field_d = param3 - param1;
        RasterProjectionViewport.centerProjection();
        if (field_i.length < field_d) {
          field_i = new int[BufferedSocket.roundUpPowerOfTwo(field_d, -73)];
        }
        int var4 = param1 * SoftwareRasterizer.stride + param0;
        for (var5 = 0; var5 < field_d; var5++) {
          field_i[var5] = var4;
          var4 = var4 + SoftwareRasterizer.stride;
        }
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_f = new int[2048];
        field_i = new int[1024];
        field_c = new int[2048];
        field_e = new int[512];
        field_b = new int[2048];
        for (var0 = 1; var0 < 512; var0++) {
          field_e[var0] = 32768 / var0;
        }
        for (var0Lifetime1 = 1; var0Lifetime1 < 2048; var0Lifetime1++) {
          field_c[var0Lifetime1] = 65536 / var0Lifetime1;
        }
        for (var0Lifetime2 = 0; var0Lifetime2 < 2048; var0Lifetime2++) {
          field_b[var0Lifetime2] = (int)(65536.0 * Math.sin((double)var0Lifetime2 * 0.0030679615));
          field_f[var0Lifetime2] = (int)(65536.0 * Math.cos((double)var0Lifetime2 * 0.0030679615));
        }
    }
}
