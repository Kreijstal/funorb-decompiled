/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlTextureCache {
    static SpriteData[] counterPanelSpriteData;
    private TextureProvider field_d;
    private WeightedObjectCache field_a;
    private OpenGlRenderer field_b;

    final LegacyOpenGlTexture2D getOrCreateOpenGlTexture(int param0, byte param1) {
        int[] var7;
        int stackIn_8_0 = 0;
        boolean stackIn_18_7 = false;
        boolean stackIn_23_7 = false;
        boolean stackIn_33_7 = false;
        int stackIn_42_0 = 0;
        boolean stackIn_47_7 = false;
        boolean stackIn_52_7 = false;
        boolean stackIn_56_7 = false;
        boolean stackIn_62_7 = false;
        boolean stackIn_67_7 = false;
        boolean stackIn_72_7 = false;
        boolean stackIn_76_7 = false;
        int[] var7Lifetime1;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param1 != 14) {
          this.field_d = (TextureProvider) null;
          Object var3 = this.field_a.getCachedValue((long)param0, -105);
          if (var3 != null) {
            return (LegacyOpenGlTexture2D) (var3);
          }
          if (!this.field_d.isTextureReady(param0, param1 ^ -3798)) {
            return null;
          }
          TextureMaterialDefinition var12 = this.field_d.getTextureMetadata(false, param0);
          TextureMaterialDefinition var5 = var12;
          if (!var12.field_o) {
            stackIn_8_0 = this.field_b.field_Ab;
          } else {
            stackIn_8_0 = 64;
          }
          int var6 = stackIn_8_0;
          if (!var12.field_i) {
            if (var12.field_q == 2) {
              var7 = this.field_d.loadPixels(param0, -10805, var6, false, 0.699999988079071f, var6);
            } else if (PointerAndTextureVariantState.usesAlternateTexturePixelProcessing((int) var12.field_c, (byte) -125)) {
              var7 = this.field_d.loadPixels(var6, param0, (byte) -18, true, var6, 0.699999988079071f);
            } else {
              var7 = this.field_d.loadPixels(param0, -10805, var6, false, 0.699999988079071f, var6);
            }
            LegacyOpenGlTexture2D stackIn_17_0 = null;
            LegacyOpenGlTexture2D stackIn_17_1 = null;
            OpenGlRenderer stackIn_17_2 = this.field_b;
            int stackIn_17_3 = 3553;
            int stackIn_17_4 = 6408;
            int stackIn_17_5 = var6;
            int stackIn_17_6 = var6;
            if (var12.field_k == 0) {
              stackIn_18_7 = false;
            } else {
              LegacyOpenGlTexture2D stackIn_18_0 = null;
              LegacyOpenGlTexture2D stackIn_18_1 = null;
              stackIn_18_7 = true;
            }
            LegacyOpenGlTexture2D var13 = new LegacyOpenGlTexture2D(stackIn_17_2, stackIn_17_3, stackIn_17_4, stackIn_17_5, stackIn_17_6, stackIn_18_7, var7, 0, 0, false);
            var13.setTextureWrapModes(var12.field_l, 11779, var12.field_d);
            this.field_a.putUnitWeightValue((long)param0, var13, -46);
            return var13;
          }
          if (this.field_b.supportsFloatingPointTextures()) {
            float[] var11 = this.field_d.loadFloatPixels(var6, false, param0, 0.699999988079071f, var6, true);
            float[] var10 = var11;
            float[] var9 = var10;
            float[] var7_array = var9;
            LegacyOpenGlTexture2D stackIn_22_0 = null;
            LegacyOpenGlTexture2D stackIn_22_1 = null;
            OpenGlRenderer stackIn_22_2 = this.field_b;
            int stackIn_22_3 = 3553;
            int stackIn_22_4 = 34842;
            int stackIn_22_5 = var6;
            int stackIn_22_6 = var6;
            if (var12.field_k == 0) {
              stackIn_23_7 = false;
            } else {
              LegacyOpenGlTexture2D stackIn_23_0 = null;
              LegacyOpenGlTexture2D stackIn_23_1 = null;
              stackIn_23_7 = true;
            }
            LegacyOpenGlTexture2D var37 = new LegacyOpenGlTexture2D(stackIn_22_2, stackIn_22_3, stackIn_22_4, stackIn_22_5, stackIn_22_6, stackIn_23_7, var11, 6408);
            var37.setTextureWrapModes(var12.field_l, 11779, var12.field_d);
            this.field_a.putUnitWeightValue((long)param0, var37, -46);
            return var37;
          }
          if (var12.field_q == 2) {
            var7Lifetime1 = this.field_d.loadPixels(param0, -10805, var6, false, 0.699999988079071f, var6);
          } else if (PointerAndTextureVariantState.usesAlternateTexturePixelProcessing((int) var12.field_c, (byte) -125)) {
            var7Lifetime1 = this.field_d.loadPixels(var6, param0, (byte) -18, true, var6, 0.699999988079071f);
          } else {
            var7Lifetime1 = this.field_d.loadPixels(param0, -10805, var6, false, 0.699999988079071f, var6);
          }
          LegacyOpenGlTexture2D stackIn_32_0 = null;
          LegacyOpenGlTexture2D stackIn_32_1 = null;
          OpenGlRenderer stackIn_32_2 = this.field_b;
          int stackIn_32_3 = 3553;
          int stackIn_32_4 = 6408;
          int stackIn_32_5 = var6;
          int stackIn_32_6 = var6;
          if (var12.field_k == 0) {
            stackIn_33_7 = false;
          } else {
            LegacyOpenGlTexture2D stackIn_33_0 = null;
            LegacyOpenGlTexture2D stackIn_33_1 = null;
            stackIn_33_7 = true;
          }
          LegacyOpenGlTexture2D var18 = new LegacyOpenGlTexture2D(stackIn_32_2, stackIn_32_3, stackIn_32_4, stackIn_32_5, stackIn_32_6, stackIn_33_7, var7Lifetime1, 0, 0, false);
          var18.setTextureWrapModes(var12.field_l, 11779, var12.field_d);
          this.field_a.putUnitWeightValue((long)param0, var18, -46);
          return var18;
        }
        Object var3Lifetime1 = this.field_a.getCachedValue((long)param0, -105);
        if (var3Lifetime1 != null) {
          return (LegacyOpenGlTexture2D) (var3Lifetime1);
        }
        if (!this.field_d.isTextureReady(param0, param1 ^ -3798)) {
          return null;
        }
        TextureMaterialDefinition var38 = this.field_d.getTextureMetadata(false, param0);
        TextureMaterialDefinition var5Lifetime1 = var38;
        if (!var38.field_o) {
          stackIn_42_0 = this.field_b.field_Ab;
        } else {
          stackIn_42_0 = 64;
        }
        int var6Lifetime1 = stackIn_42_0;
        if (!var38.field_i) {
          if (var38.field_q == 2) {
            int[] var59 = this.field_d.loadPixels(param0, -10805, var6Lifetime1, false, 0.699999988079071f, var6Lifetime1);
            LegacyOpenGlTexture2D stackIn_46_0 = null;
            LegacyOpenGlTexture2D stackIn_46_1 = null;
            OpenGlRenderer stackIn_46_2 = this.field_b;
            int stackIn_46_3 = 3553;
            int stackIn_46_4 = 6408;
            int stackIn_46_5 = var6Lifetime1;
            int stackIn_46_6 = var6Lifetime1;
            if (var38.field_k == 0) {
              stackIn_47_7 = false;
            } else {
              LegacyOpenGlTexture2D stackIn_47_0 = null;
              LegacyOpenGlTexture2D stackIn_47_1 = null;
              stackIn_47_7 = true;
            }
            LegacyOpenGlTexture2D var40 = new LegacyOpenGlTexture2D(stackIn_46_2, stackIn_46_3, stackIn_46_4, stackIn_46_5, stackIn_46_6, stackIn_47_7, var59, 0, 0, false);
            var40.setTextureWrapModes(var38.field_l, 11779, var38.field_d);
            this.field_a.putUnitWeightValue((long)param0, var40, -46);
            return var40;
          }
          if (!PointerAndTextureVariantState.usesAlternateTexturePixelProcessing((int) var38.field_c, (byte) -125)) {
            int[] var60 = this.field_d.loadPixels(param0, -10805, var6Lifetime1, false, 0.699999988079071f, var6Lifetime1);
            LegacyOpenGlTexture2D stackIn_55_0 = null;
            LegacyOpenGlTexture2D stackIn_55_1 = null;
            OpenGlRenderer stackIn_55_2 = this.field_b;
            int stackIn_55_3 = 3553;
            int stackIn_55_4 = 6408;
            int stackIn_55_5 = var6Lifetime1;
            int stackIn_55_6 = var6Lifetime1;
            if (var38.field_k == 0) {
              stackIn_56_7 = false;
            } else {
              LegacyOpenGlTexture2D stackIn_56_0 = null;
              LegacyOpenGlTexture2D stackIn_56_1 = null;
              stackIn_56_7 = true;
            }
            LegacyOpenGlTexture2D var42 = new LegacyOpenGlTexture2D(stackIn_55_2, stackIn_55_3, stackIn_55_4, stackIn_55_5, stackIn_55_6, stackIn_56_7, var60, 0, 0, false);
            var42.setTextureWrapModes(var38.field_l, 11779, var38.field_d);
            this.field_a.putUnitWeightValue((long)param0, var42, -46);
            return var42;
          }
          int[] var61 = this.field_d.loadPixels(var6Lifetime1, param0, (byte) -18, true, var6Lifetime1, 0.699999988079071f);
          LegacyOpenGlTexture2D stackIn_51_0 = null;
          LegacyOpenGlTexture2D stackIn_51_1 = null;
          OpenGlRenderer stackIn_51_2 = this.field_b;
          int stackIn_51_3 = 3553;
          int stackIn_51_4 = 6408;
          int stackIn_51_5 = var6Lifetime1;
          int stackIn_51_6 = var6Lifetime1;
          if (var38.field_k == 0) {
            stackIn_52_7 = false;
          } else {
            LegacyOpenGlTexture2D stackIn_52_0 = null;
            LegacyOpenGlTexture2D stackIn_52_1 = null;
            stackIn_52_7 = true;
          }
          LegacyOpenGlTexture2D var44 = new LegacyOpenGlTexture2D(stackIn_51_2, stackIn_51_3, stackIn_51_4, stackIn_51_5, stackIn_51_6, stackIn_52_7, var61, 0, 0, false);
          var44.setTextureWrapModes(var38.field_l, 11779, var38.field_d);
          this.field_a.putUnitWeightValue((long)param0, var44, -46);
          return var44;
        }
        if (this.field_b.supportsFloatingPointTextures()) {
          float[] var11Lifetime1 = this.field_d.loadFloatPixels(var6Lifetime1, false, param0, 0.699999988079071f, var6Lifetime1, true);
          float[] var10Lifetime1 = var11Lifetime1;
          float[] var9Lifetime1 = var10Lifetime1;
          float[] var7_arrayLifetime1 = var9Lifetime1;
          LegacyOpenGlTexture2D stackIn_61_0 = null;
          LegacyOpenGlTexture2D stackIn_61_1 = null;
          OpenGlRenderer stackIn_61_2 = this.field_b;
          int stackIn_61_3 = 3553;
          int stackIn_61_4 = 34842;
          int stackIn_61_5 = var6Lifetime1;
          int stackIn_61_6 = var6Lifetime1;
          if (var38.field_k == 0) {
            stackIn_62_7 = false;
          } else {
            LegacyOpenGlTexture2D stackIn_62_0 = null;
            LegacyOpenGlTexture2D stackIn_62_1 = null;
            stackIn_62_7 = true;
          }
          LegacyOpenGlTexture2D var4 = new LegacyOpenGlTexture2D(stackIn_61_2, stackIn_61_3, stackIn_61_4, stackIn_61_5, stackIn_61_6, stackIn_62_7, var11Lifetime1, 6408);
          var4.setTextureWrapModes(var38.field_l, 11779, var38.field_d);
          this.field_a.putUnitWeightValue((long)param0, var4, -46);
          return var4;
        }
        if (var38.field_q == 2) {
          int[] var62 = this.field_d.loadPixels(param0, -10805, var6Lifetime1, false, 0.699999988079071f, var6Lifetime1);
          LegacyOpenGlTexture2D stackIn_66_0 = null;
          LegacyOpenGlTexture2D stackIn_66_1 = null;
          OpenGlRenderer stackIn_66_2 = this.field_b;
          int stackIn_66_3 = 3553;
          int stackIn_66_4 = 6408;
          int stackIn_66_5 = var6Lifetime1;
          int stackIn_66_6 = var6Lifetime1;
          if (var38.field_k == 0) {
            stackIn_67_7 = false;
          } else {
            LegacyOpenGlTexture2D stackIn_67_0 = null;
            LegacyOpenGlTexture2D stackIn_67_1 = null;
            stackIn_67_7 = true;
          }
          LegacyOpenGlTexture2D var46 = new LegacyOpenGlTexture2D(stackIn_66_2, stackIn_66_3, stackIn_66_4, stackIn_66_5, stackIn_66_6, stackIn_67_7, var62, 0, 0, false);
          var46.setTextureWrapModes(var38.field_l, 11779, var38.field_d);
          this.field_a.putUnitWeightValue((long)param0, var46, -46);
          return var46;
        }
        if (!PointerAndTextureVariantState.usesAlternateTexturePixelProcessing((int) var38.field_c, (byte) -125)) {
          int[] var63 = this.field_d.loadPixels(param0, -10805, var6Lifetime1, false, 0.699999988079071f, var6Lifetime1);
          LegacyOpenGlTexture2D stackIn_75_0 = null;
          LegacyOpenGlTexture2D stackIn_75_1 = null;
          OpenGlRenderer stackIn_75_2 = this.field_b;
          int stackIn_75_3 = 3553;
          int stackIn_75_4 = 6408;
          int stackIn_75_5 = var6Lifetime1;
          int stackIn_75_6 = var6Lifetime1;
          if (var38.field_k == 0) {
            stackIn_76_7 = false;
          } else {
            LegacyOpenGlTexture2D stackIn_76_0 = null;
            LegacyOpenGlTexture2D stackIn_76_1 = null;
            stackIn_76_7 = true;
          }
          LegacyOpenGlTexture2D var48 = new LegacyOpenGlTexture2D(stackIn_75_2, stackIn_75_3, stackIn_75_4, stackIn_75_5, stackIn_75_6, stackIn_76_7, var63, 0, 0, false);
          var48.setTextureWrapModes(var38.field_l, 11779, var38.field_d);
          this.field_a.putUnitWeightValue((long)param0, var48, -46);
          return var48;
        }
        int[] var64 = this.field_d.loadPixels(var6Lifetime1, param0, (byte) -18, true, var6Lifetime1, 0.699999988079071f);
        LegacyOpenGlTexture2D stackIn_71_0 = null;
        LegacyOpenGlTexture2D stackIn_71_1 = null;
        OpenGlRenderer stackIn_71_2 = this.field_b;
        int stackIn_71_3 = 3553;
        int stackIn_71_4 = 6408;
        int stackIn_71_5 = var6Lifetime1;
        int stackIn_71_6 = var6Lifetime1;
        if (var38.field_k == 0) {
          stackIn_72_7 = false;
        } else {
          LegacyOpenGlTexture2D stackIn_72_0 = null;
          LegacyOpenGlTexture2D stackIn_72_1 = null;
          stackIn_72_7 = true;
        }
        LegacyOpenGlTexture2D var50 = new LegacyOpenGlTexture2D(stackIn_71_2, stackIn_71_3, stackIn_71_4, stackIn_71_5, stackIn_71_6, stackIn_72_7, var64, 0, 0, false);
        var50.setTextureWrapModes(var38.field_l, 11779, var38.field_d);
        this.field_a.putUnitWeightValue((long)param0, var50, -46);
        return var50;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 64) {
          OpenGlTextureCache.clearStaticReferences(-61);
          counterPanelSpriteData = null;
          return;
        }
        counterPanelSpriteData = null;
    }

    final void ageTextureCache(int param0) {
        this.field_a.demoteIdleCacheEntries((byte) -86, 5);
        if (param0 != 64) {
          OpenGlTextureCache.clearStaticReferences(116);
        }
    }

    OpenGlTextureCache(OpenGlRenderer param0, TextureProvider param1) {
        this.field_a = new WeightedObjectCache(256);
        try {
          this.field_d = param1;
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "eb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
