/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ShadowTexture extends DualLinkNode implements TextureProvider {
    private int[] field_s;
    private int field_q;
    private static LruNodeCache field_r;
    private static IntrusiveDeque field_t;
    private static IntrusiveDeque field_u;

    final void returnToReuseQueue() {
        if (!this.isSecondaryLinked((byte) 73)) {
          field_t.addFirst((byte) 54, (IntrusiveNode) (this));
        }
    }

    final static ShadowTexture getFullyShadedTexture(TextureProvider param0, int param1) {
        int var7 = 0;
        int var8 = 0;
        ShadowTexture var11 = null;
        int[] var9 = null;
        int var10 = 0;
        long var2 = (long)param1;
        ShadowTexture var4 = (ShadowTexture) (field_r.get(var2, 4604));
        if (var4 != null) {
          return var4;
        }
        int[] var13 = param0.getTexturePixels(param1, TriangleRasterizer.field_d);
        int[] var12 = var13;
        int[] var5 = var12;
        int var6 = LitModelMesh.scaleHslLightness(param0.getAverageTextureColor(param1), 64);
        if (var5 != null) {
          var7 = param0.isTextureSize64(param1) ? 64 : 128;
          var8 = var7 * var7;
          var11 = var7 == 64 ? (ShadowTexture) (field_t.removeLast((byte) -119)) : (ShadowTexture) (field_u.removeLast((byte) 122));
          var4 = var11;
          if (var11 == null) {
            var4 = new ShadowTexture(var6, new int[var8]);
          } else {
            var11.field_q = var6;
          }
          var9 = var4.field_s;
          for (var10 = var8 - 1; var10 >= 0; var10--) {
            var9[var10] = ShadowTexture.halveRgbChannels(var13[var10]);
          }
          field_r.put(var2, var4, 0);
          return var4;
        }
        return ShadowTexture.createShadedFlatColorTexture(new long[64], var6);
    }

    final static ShadowTexture createShadedFlatColorTexture(long[] param0, int param1) {
        long var8 = 0L;
        int var10 = 0;
        int var2 = TriangleRasterizer.field_a[param1];
        ShadowTexture var3 = (ShadowTexture) (field_t.removeLast((byte) -114));
        if (var3 == null) {
          var3 = new ShadowTexture(var2, new int[4096]);
        } else {
          var3.field_q = var2;
        }
        int var4 = TriangleRasterizer.field_a[LitModelMesh.scaleHslLightness(param1, 64)];
        int[] var5 = var3.field_s;
        int var6 = 63;
        int var7 = 4096;
        while (var6 >= 0) {
          var8 = param0[var6];
          for (var10 = 63; var10 >= 0; var10--) {
            var7--;
            var5[var7] = var8 % 2L == 0L ? var2 : var4;
            var8 = var8 >> 1;
          }
          var6--;
        }
        return var3;
    }

    public final int getTextureAlphaMode(int param0) {
        return 0;
    }

    public final boolean isTextureSize64(int param0) {
        return this.field_s.length == 4096;
    }

    public final int[] getTexturePixels(int param0, float param1) {
        return this.field_s;
    }

    final static ShadowTexture createPartiallyShadedTexture(long[] param0, TextureProvider param1, int param2) {
        int incrementValue$8 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int stackIn_5_0 = 0;
        IntrusiveNode stackIn_8_0 = null;
        int[] stackIn_19_0 = null;
        int stackIn_19_1 = 0;
        int stackIn_20_2 = 0;
        int[] var3;
        int var4;
        int var5;
        ShadowTexture var6;
        int[] var7;
        int var8;
        int var9;
        long var10;
        int var12;
        int var13;
        int[] var14;
        int[] var15;
        int var8Lifetime1;
        int var9Lifetime1;
        long var10Lifetime1;
        int var12Lifetime1;
        long var10Lifetime1Lifetime1;
        int var12Lifetime1Lifetime1;
        var15 = param1.getTexturePixels(param2, TriangleRasterizer.field_d);
        var14 = var15;
        var3 = var14;
        if (var3 == null) {
          return ShadowTexture.createShadedFlatColorTexture(param0, param1.getAverageTextureColor(param2));
        }
        stackIn_5_0 = (!param1.isTextureSize64(param2)) ? 128 : 64;
        var4 = stackIn_5_0;
        var5 = var4 * var4;
        if (var4 != 64) {
          stackIn_8_0 = field_u.removeLast((byte) -98);
        } else {
          stackIn_8_0 = field_t.removeLast((byte) -123);
        }
        var6 = (ShadowTexture) (stackIn_8_0);
        if (var6 != null) {
          var6.field_q = param1.getAverageTextureColor(param2);
        } else {
          var6 = new ShadowTexture(param1.getAverageTextureColor(param2), new int[var5]);
        }
        var7 = var6.field_s;
        if (var4 == 64) {
          var8 = 63;
          var9 = var5 - 1;
          while (var8 >= 0) {
            var10 = param0[var8];
            for (var12 = 63; var12 >= 0; var12--) {
              var13 = var15[var9];
              incrementValue$8 = var9;
              var9--;
              stackIn_19_0 = var7;
              stackIn_19_1 = incrementValue$8;
              if (var10 % 2L == 0L) {
                stackIn_20_2 = var13;
              } else {
                stackIn_20_2 = ShadowTexture.halveRgbChannels(var13);
              }
              stackIn_19_0[stackIn_19_1] = stackIn_20_2;
              var10 = var10 >> 1;
            }
            var8--;
          }
          return var6;
        }
        var8Lifetime1 = 63;
        var9Lifetime1 = var5 - 1;
        while (var8Lifetime1 >= 0) {
          var10Lifetime1 = param0[var8Lifetime1];
          for (var12Lifetime1 = 63; var12Lifetime1 >= 0; var12Lifetime1--) {
            if (var10Lifetime1 % 2L == 0L) {
              incrementValue$4 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$4] = var15[var9Lifetime1];
              incrementValue$5 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$5] = var15[var9Lifetime1];
            } else {
              incrementValue$6 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$6] = ShadowTexture.halveRgbChannels(var15[var9Lifetime1]);
              incrementValue$7 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$7] = ShadowTexture.halveRgbChannels(var15[var9Lifetime1]);
            }
            var10Lifetime1 = var10Lifetime1 >> 1;
          }
          var10Lifetime1Lifetime1 = param0[var8Lifetime1];
          for (var12Lifetime1Lifetime1 = 63; var12Lifetime1Lifetime1 >= 0; var12Lifetime1Lifetime1--) {
            if (var10Lifetime1Lifetime1 % 2L == 0L) {
              incrementValue$0 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$0] = var15[var9Lifetime1];
              incrementValue$1 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$1] = var15[var9Lifetime1];
            } else {
              incrementValue$2 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$2] = ShadowTexture.halveRgbChannels(var15[var9Lifetime1]);
              incrementValue$3 = var9Lifetime1;
              var9Lifetime1--;
              var7[incrementValue$3] = ShadowTexture.halveRgbChannels(var15[var9Lifetime1]);
            }
            var10Lifetime1Lifetime1 = var10Lifetime1Lifetime1 >> 1;
          }
          var8Lifetime1--;
        }
        return var6;
    }

    private ShadowTexture(int param0, int[] param1) {
        this.field_q = param0;
        this.field_s = param1;
    }

    private final static int halveRgbChannels(int param0) {
        return param0 - (8355711 & param0 >> 1);
    }

    public static void clearStaticReferences() {
        field_r = null;
        field_t = null;
        field_u = null;
    }

    public final boolean hasTexture(int param0) {
        return true;
    }

    public final int getAverageTextureColor(int param0) {
        return this.field_q;
    }

    static {
        field_r = new LruNodeCache(16);
        field_t = new IntrusiveDeque();
        field_u = new IntrusiveDeque();
    }
}
