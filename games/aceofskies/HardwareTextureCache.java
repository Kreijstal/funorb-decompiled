/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareTextureCache {
    private TextureProvider field_d;
    private WeightedObjectCache field_b;
    static IntrusiveDeque field_c;
    private HardwareRenderer field_a;

    final HardwareTexture2D getOrLoadHardwareTexture(byte param0, int param1) {
        int stackIn_8_0 = 0;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        Object var3 = this.field_b.getCachedValue((long)param1, -120);
        if (var3 != null) {
          return (HardwareTexture2D) (var3);
        }
        if (!this.field_d.isTextureReady(param1, -3804)) {
          return null;
        }
        TextureMaterialDefinition var5 = this.field_d.getTextureMetadata(false, param1);
        if (!var5.field_o) {
          stackIn_8_0 = this.field_a.field_kc;
        } else {
          stackIn_8_0 = 64;
        }
        int var6 = stackIn_8_0;
        if (!var5.field_i) {
          if (var5.field_q == 2) {
            int[] var7_array = this.field_d.loadPixels(param1, -10805, var6, false, 0.699999988079071f, var6);
            HardwareRenderer stackIn_14_0 = this.field_a;
            int[] stackIn_14_1 = var7_array;
            int stackIn_14_2 = var6;
            int stackIn_14_3 = param0 ^ -69;
            boolean stackIn_15_4 = (0 == var5.field_k) ? false : true;
            HardwareTexture2D var13 = ((HardwareRenderer) (Object) stackIn_14_0).createArgbTextureFromPixels(stackIn_14_1, stackIn_14_2, stackIn_14_3, stackIn_15_4, var6);
            var13.setTextureWrap(var5.field_l, var5.field_d, (byte) -127);
            this.field_b.putUnitWeightValue((long)param1, var13, -123);
            if (param0 != -69) {
              byte[] var9 = (byte[]) null;
              HardwareTextureCache.measureGlyphKerning((byte[][]) null, 68, 35, (int[]) null, (int[]) null, (byte[][]) null, 64, (byte[]) null);
            }
            return var13;
          }
          if (!PointerAndTextureVariantState.usesAlternateTexturePixelProcessing((int) var5.field_c, (byte) -109)) {
            int[] var7_arrayLifetime4 = this.field_d.loadPixels(param1, -10805, var6, false, 0.699999988079071f, var6);
            HardwareRenderer stackIn_20_0 = this.field_a;
            int[] stackIn_20_1 = var7_arrayLifetime4;
            int stackIn_20_2 = var6;
            int stackIn_20_3 = param0 ^ -69;
            boolean stackIn_21_4 = (0 == var5.field_k) ? false : true;
            HardwareTexture2D var14 = ((HardwareRenderer) (Object) stackIn_20_0).createArgbTextureFromPixels(stackIn_20_1, stackIn_20_2, stackIn_20_3, stackIn_21_4, var6);
            var14.setTextureWrap(var5.field_l, var5.field_d, (byte) -127);
            this.field_b.putUnitWeightValue((long)param1, var14, -123);
            if (param0 != -69) {
              byte[] var9Lifetime5 = (byte[]) null;
              HardwareTextureCache.measureGlyphKerning((byte[][]) null, 68, 35, (int[]) null, (int[]) null, (byte[][]) null, 64, (byte[]) null);
            }
            return var14;
          }
          int[] var7_arrayLifetime5 = this.field_d.loadPixels(var6, param1, (byte) -18, true, var6, 0.699999988079071f);
          HardwareRenderer stackIn_26_0 = this.field_a;
          int[] stackIn_26_1 = var7_arrayLifetime5;
          int stackIn_26_2 = var6;
          int stackIn_26_3 = param0 ^ -69;
          boolean stackIn_27_4 = (0 == var5.field_k) ? false : true;
          HardwareTexture2D var4 = ((HardwareRenderer) (Object) stackIn_26_0).createArgbTextureFromPixels(stackIn_26_1, stackIn_26_2, stackIn_26_3, stackIn_27_4, var6);
          var4.setTextureWrap(var5.field_l, var5.field_d, (byte) -127);
          this.field_b.putUnitWeightValue((long)param1, var4, -123);
          if (param0 == -69) {
            return var4;
          }
          byte[] var9Lifetime6 = (byte[]) null;
          HardwareTextureCache.measureGlyphKerning((byte[][]) null, 68, 35, (int[]) null, (int[]) null, (byte[][]) null, 64, (byte[]) null);
          return var4;
        }
        if (this.field_a.supportsFloatingPointTextures()) {
          float[] var12 = this.field_d.loadFloatPixels(var6, false, param1, 0.699999988079071f, var6, true);
          float[] var11 = var12;
          float[] var10 = var11;
          float[] var7 = var10;
          HardwareRenderer stackIn_58_0 = this.field_a;
          boolean stackIn_59_1 = (var5.field_k == 0) ? false : true;
          HardwareTexture2D var22 = ((HardwareRenderer) (Object) stackIn_58_0).createPackedFloatTexture(stackIn_59_1, var6, var12, IterableNodeHashTable.field_g, (byte) 40, var6);
          var22.setTextureWrap(var5.field_l, var5.field_d, (byte) -127);
          this.field_b.putUnitWeightValue((long)param1, var22, -123);
          if (param0 == -69) {
            return var22;
          }
          byte[] var9Lifetime1 = (byte[]) null;
          HardwareTextureCache.measureGlyphKerning((byte[][]) null, 68, 35, (int[]) null, (int[]) null, (byte[][]) null, 64, (byte[]) null);
          return var22;
        }
        if (var5.field_q == 2) {
          int[] var7_arrayLifetime1 = this.field_d.loadPixels(param1, -10805, var6, false, 0.699999988079071f, var6);
          HardwareRenderer stackIn_37_0 = this.field_a;
          int[] stackIn_37_1 = var7_arrayLifetime1;
          int stackIn_37_2 = var6;
          int stackIn_37_3 = param0 ^ -69;
          boolean stackIn_38_4 = (0 == var5.field_k) ? false : true;
          HardwareTexture2D var19 = ((HardwareRenderer) (Object) stackIn_37_0).createArgbTextureFromPixels(stackIn_37_1, stackIn_37_2, stackIn_37_3, stackIn_38_4, var6);
          HardwareTexture2D var4Lifetime1 = var19;
          var19.setTextureWrap(var5.field_l, var5.field_d, (byte) -127);
          this.field_b.putUnitWeightValue((long)param1, var19, -123);
          if (param0 == -69) {
            return var19;
          }
          byte[] var9Lifetime2 = (byte[]) null;
          HardwareTextureCache.measureGlyphKerning((byte[][]) null, 68, 35, (int[]) null, (int[]) null, (byte[][]) null, 64, (byte[]) null);
          return var19;
        }
        if (PointerAndTextureVariantState.usesAlternateTexturePixelProcessing((int) var5.field_c, (byte) -109)) {
          int[] var7_arrayLifetime2 = this.field_d.loadPixels(var6, param1, (byte) -18, true, var6, 0.699999988079071f);
          HardwareRenderer stackIn_51_0 = this.field_a;
          int[] stackIn_51_1 = var7_arrayLifetime2;
          int stackIn_51_2 = var6;
          int stackIn_51_3 = param0 ^ -69;
          boolean stackIn_52_4 = (0 == var5.field_k) ? false : true;
          HardwareTexture2D var21 = ((HardwareRenderer) (Object) stackIn_51_0).createArgbTextureFromPixels(stackIn_51_1, stackIn_51_2, stackIn_51_3, stackIn_52_4, var6);
          HardwareTexture2D var4Lifetime2 = var21;
          var21.setTextureWrap(var5.field_l, var5.field_d, (byte) -127);
          this.field_b.putUnitWeightValue((long)param1, var21, -123);
          if (param0 == -69) {
            return var21;
          }
          byte[] var9Lifetime3 = (byte[]) null;
          HardwareTextureCache.measureGlyphKerning((byte[][]) null, 68, 35, (int[]) null, (int[]) null, (byte[][]) null, 64, (byte[]) null);
          return var21;
        }
        int[] var7_arrayLifetime3 = this.field_d.loadPixels(param1, -10805, var6, false, 0.699999988079071f, var6);
        HardwareRenderer stackIn_44_0 = this.field_a;
        int[] stackIn_44_1 = var7_arrayLifetime3;
        int stackIn_44_2 = var6;
        int stackIn_44_3 = param0 ^ -69;
        boolean stackIn_45_4 = (0 == var5.field_k) ? false : true;
        HardwareTexture2D var20 = ((HardwareRenderer) (Object) stackIn_44_0).createArgbTextureFromPixels(stackIn_44_1, stackIn_44_2, stackIn_44_3, stackIn_45_4, var6);
        HardwareTexture2D var4Lifetime3 = var20;
        var20.setTextureWrap(var5.field_l, var5.field_d, (byte) -127);
        this.field_b.putUnitWeightValue((long)param1, var20, -123);
        if (param0 == -69) {
          return var20;
        }
        byte[] var9Lifetime4 = (byte[]) null;
        HardwareTextureCache.measureGlyphKerning((byte[][]) null, 68, 35, (int[]) null, (int[]) null, (byte[][]) null, 64, (byte[]) null);
        return var20;
    }

    final void ageCachedHardwareTextures(byte param0) {
        if (param0 <= 110) {
          return;
        }
        this.field_b.demoteIdleCacheEntries((byte) -117, 5);
    }

    final static int measureGlyphKerning(byte[][] param0, int param1, int param2, int[] param3, int[] param4, byte[][] param5, int param6, byte[] param7) {
        String stackIn_20_2 = null;
        String stackIn_23_2 = null;
        String stackIn_26_2 = null;
        String stackIn_29_2 = null;
        String stackIn_32_2 = null;
        int var21 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var8_int = param4[param6];
          int var9 = param3[param6] + var8_int;
          int var10 = param4[param1];
          int var11 = var10 + param3[param1];
          int var12 = var8_int;
          if (var10 > var8_int) {
            var12 = var10;
          }
          int var13 = var9;
          if (var11 < var9) {
            var13 = var11;
          }
          int var14 = param7[param6] & 255;
          if (var14 > (255 & param7[param1])) {
            var14 = 255 & param7[param1];
          }
          byte[] var15 = param0[param6];
          byte[] var16 = param5[param1];
          int var17 = var12 - var8_int;
          int var18 = -var10 + var12;
          int var19 = var12;
          if (param2 != -1) {
            int stackIn_10_0 = 5;
            return stackIn_10_0;
          }
          while (var13 > var19) {
            int incrementValue$0 = var18;
            var18++;
            int incrementValue$1 = var17;
            var17++;
            int var20 = var16[incrementValue$0] + var15[incrementValue$1];
            if (var14 > var20) {
              var14 = var20;
            }
            var19++;
          }
          int stackIn_16_0 = -var14;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_19_0 = var8;
          StringBuilder stackIn_19_1 = new StringBuilder().append("sb.B(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          StringBuilder stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          StringBuilder stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param4 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          StringBuilder stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',');
          if (param5 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          StringBuilder stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    final static double distanceBetweenPoints(int param0, Vector2 param1, Vector2 param2) {
        String stackIn_8_2 = null;
        String stackIn_11_2 = null;
        try {
          if (param0 > 9) {
            double stackIn_4_0 = Math.sqrt(IterableNodeHashTable.distanceSquaredBetweenPoints(param1, false, param2));
            return stackIn_4_0;
          }
          double stackIn_2_0 = 0.5045225109294477;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var3;
          StringBuilder stackIn_7_1 = new StringBuilder().append("sb.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearTextureCacheSharedReference(int param0) {
        field_c = null;
        if (param0 > 117) {
          return;
        }
        Vector2 var2 = (Vector2) null;
        HardwareTextureCache.distanceBetweenPoints(-47, (Vector2) null, (Vector2) null);
    }

    HardwareTextureCache(HardwareRenderer param0, TextureProvider param1) {
        this.field_b = new WeightedObjectCache(256);
        try {
          this.field_d = param1;
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "sb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = new IntrusiveDeque();
    }
}
