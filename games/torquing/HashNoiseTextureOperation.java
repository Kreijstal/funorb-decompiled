/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HashNoiseTextureOperation extends TextureOperation {
    static volatile boolean field_v;
    static int field_x;
    static int[] field_u;
    static int field_w;
    static String[] field_s;
    static double[] field_t;

    final static int getOverlayContentHeight(byte param0) {
        if (param0 <= 108) {
          HashNoiseTextureOperation.getOverlayContentHeight((byte) 51);
        }
        return LongArrayPoolEntry.field_k;
    }

    final static int positiveModulo(int param0, int param1, int param2) {
        if (param2 != -25034) {
          field_w = 5;
        }
        int var3 = param0 - 1 & param1 >> 31;
        return var3 + ((param1 >>> 31) + param1) % param0;
    }

    public HashNoiseTextureOperation() {
        super(0, true);
    }

    public static void clearStaticReferences(int param0) {
        field_t = null;
        field_s = null;
        if (param0 != 16060) {
          HashNoiseTextureOperation.clearStaticReferences(118);
        }
        field_u = null;
    }

    private final int hashSampleCoordinates(int param0, int param1, int param2) {
        if (param0 != -5951) {
          field_u = (int[]) null;
        }
        int var4 = param2 + param1 * 57;
        var4 = var4 << 1 ^ var4;
        return -((1376312589 + (var4 * var4 * 15731 + 789221) * var4 & 2147483647) / 262144) + 4096;
    }

    final static void decreaseEffectsVolume(int param0) {
        if (param0 <= 8) {
          field_x = -106;
        }
        if (MenuBackdropState.field_c <= 20) {
          DiagonalTileMaskTextureOperation.setEffectsVolume(false, 0);
        } else {
          DiagonalTileMaskTextureOperation.setEffectsVolume(false, MenuBackdropState.field_c - 20);
        }
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        int var4 = 0;
        int var5 = 0;
        int var6 = Torquing.field_u;
        int[] var7 = this.field_l.getRow(param1, 25657);
        int[] var3 = var7;
        if (param0 < 86) {
          return (int[]) null;
        }
        if (this.field_l.field_b) {
          var4 = ByteStorage.field_a[param1];
          for (var5 = 0; var5 < AccountValidationSupport.field_c; var5++) {
            var7[var5] = this.hashSampleCoordinates(-5951, var4, IntrusiveNode.field_b[var5]) % 4096;
          }
        }
        return var3;
    }

    static {
        field_v = false;
        field_t = new double[3];
        field_s = new String[]{"Showing by rating", "Showing by win percentage"};
    }
}
