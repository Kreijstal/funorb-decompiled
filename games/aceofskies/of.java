/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class of {
    static long field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static int a(boolean param0) {
        if (param0) {
          return -107;
        }
        return OpenGlWaterReflectionEffect.field_h;
    }

    final static void a(int param0) {
        if (param0 <= 104) {
          return;
        }
        SoftwareScanlineMask.showLoadingPanel(-113);
        CommonUiArchiveAndFontState.a(4, 20665);
    }

    final static int[] a(int param0, int param1, int param2) {
        int var3 = tg.sampleFixedPointSine(param2, -4097);
        if (param1 > -17) {
          of.a(111);
        }
        int var4 = HardwareAnimatedVolumeEffect.a(-123, param2);
        int var5 = tg.sampleFixedPointSine(param0, -4097);
        int var6 = HardwareAnimatedVolumeEffect.a(-116, param0);
        int var7 = (int)((long)var5 * (long)var3 >> 16);
        int var8 = (int)((long)var3 * (long)var6 >> 16);
        int var9 = (int)((long)var5 * (long)var4 >> 16);
        int var10 = (int)((long)var4 * (long)var6 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    static {
    }
}
