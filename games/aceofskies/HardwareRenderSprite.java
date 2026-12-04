/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareRenderSprite extends RenderSprite {
    private boolean field_f;
    private int field_d;
    private int field_b;
    private int field_a;
    private int field_h;
    private int field_k;
    private HardwareRenderer field_e;
    private boolean field_i;
    private int field_l;
    private boolean field_j;
    private HardwareTexture2D field_g;
    static String field_m;
    static String field_c;

    public static void clearHardwareSpriteSharedText(int param0) {
        if (param0 != 16523) {
          HardwareRenderSprite.advanceStartupLogoFrame(89);
          field_c = null;
          field_m = null;
          return;
        }
        field_c = null;
        field_m = null;
    }

    final int getFullHeight() {
        return this.field_b + this.field_h + this.field_l;
    }

    final static void advanceStartupLogoFrame(int param0) {
        if (param0 != 1) {
          field_c = (String) null;
          if (SoftwareRendererThreadContext.field_c == -BufferElementType.field_k + 0) {
            SoftwareRendererThreadContext.field_c = SoftwareRendererThreadContext.field_c + 1;
            return;
          }
          if (250 - BufferElementType.field_k == SoftwareRendererThreadContext.field_c) {
            SoftwareRendererThreadContext.field_c = SoftwareRendererThreadContext.field_c + 1;
            return;
          }
          SoftwareRendererThreadContext.field_c = SoftwareRendererThreadContext.field_c + 1;
          return;
        }
        if (SoftwareRendererThreadContext.field_c == -BufferElementType.field_k + 0) {
          SoftwareRendererThreadContext.field_c = SoftwareRendererThreadContext.field_c + 1;
          return;
        }
        if (250 - BufferElementType.field_k == SoftwareRendererThreadContext.field_c) {
          SoftwareRendererThreadContext.field_c = SoftwareRendererThreadContext.field_c + 1;
          return;
        }
        SoftwareRendererThreadContext.field_c = SoftwareRendererThreadContext.field_c + 1;
    }

    final void drawAffine(float param0, float param1, float param2, float param3, float param4, float param5, int param6, int param7, int param8, int param9) {
        AffineTransform3D var27 = this.field_e.getDrawTransform(-125);
        AffineTransform3D var12 = this.field_e.getTextureTransformForActiveStage(12343);
        HardwareTexture2D stackIn_4_0 = this.field_g;
        if (this.field_f) {
          ((HardwareTexture2D) (Object) stackIn_4_0).setTextureFilter(NearestTextureFilterState.field_a, -31662);
        } else if (this.field_i) {
          ((HardwareTexture2D) (Object) stackIn_4_0).setTextureFilter(NearestTextureFilterState.field_a, -31662);
        } else if ((1 & param9) != 0) {
          ((HardwareTexture2D) (Object) stackIn_4_0).setTextureFilter(CachedArchiveProvider.field_A, -31662);
        } else {
          ((HardwareTexture2D) (Object) stackIn_4_0).setTextureFilter(NearestTextureFilterState.field_a, -31662);
        }
        this.field_e.prepareHardwareSpriteDrawing((byte) 112);
        this.field_e.setActiveTextureBinding(this.field_g, -9135);
        this.field_e.setAlphaBlendMode(true, param8);
        this.field_e.setTextureCombineMode(param6, false);
        this.field_e.setTextureColorSource((byte) 124, 1, GameKeyHandler.field_a);
        this.field_e.setTextureAlphaSource(GameKeyHandler.field_a, 1, 0);
        this.field_e.setTextureFactorColor((byte) -74, param7);
        if (this.field_j) {
          float var13 = (float)this.getFullWidth();
          float var14 = (float)this.getFullHeight();
          float var15 = (param2 - param0) / var13;
          float var16 = (-param1 + param3) / var13;
          float var17 = (-param0 + param4) / var14;
          float var18 = (param5 - param1) / var14;
          float var19 = var17 * (float)this.field_h;
          float var20 = (float)this.field_h * var18;
          float var21 = var15 * (float)this.field_a;
          float var22 = (float)this.field_a * var16;
          float var23 = -var15 * (float)this.field_d;
          float var24 = -var16 * (float)this.field_d;
          float var25 = (float)this.field_b * -var17;
          param1 = var20 + (var22 + param1);
          param4 = var25 + (param4 + var21);
          param0 = var21 + param0 + var19;
          param2 = var23 + param2 + var19;
          float var26 = -var18 * (float)this.field_b;
          param3 = param3 + var24 + var20;
          param5 = var22 + param5 + var26;
        }
        var27.setLinearComponents(-9596, 0.0f, -param0 + param4, 1.0f, -param0 + param2, 0.0f, 0.0f, -param1 + param5, 0.0f, param3 - param1);
        var27.translate(param1, (byte) -128, 0.0f, param0);
        var12.setScale(this.field_g.toTextureV((float)this.field_l, (byte) -32), this.field_g.toTextureU(112, (float)this.field_k), 1.0f, 32);
        this.field_e.setActiveTextureTransformMode(SavedGameListAndBlendState.field_a, (byte) 103);
        this.field_e.useDrawModelViewTransform((byte) 83);
        this.field_e.drawSpriteQuad(2);
        this.field_e.resetActiveTextureTransform(-21041);
        this.field_e.setTextureColorSource((byte) 118, 1, ArchiveNetworkClient.field_i);
        this.field_e.setTextureAlphaSource(ArchiveNetworkClient.field_i, 1, 0);
    }

    final int getHeight() {
        return this.field_l;
    }

    final void drawScaled(int x, int y, int destinationWidth, int destinationHeight, int param4, int param5, int param6, int param7) {
        TextureFilter stackIn_5_1 = null;
        AffineTransform3D var11 = this.field_e.getDrawTransform(-118);
        AffineTransform3D var10 = this.field_e.getTextureTransformForActiveStage(12343);
        HardwareTexture2D stackIn_4_0 = this.field_g;
        if (!this.field_f &&
          !this.field_i &&
          (param7 & 1) != 0) {
          stackIn_5_1 = CachedArchiveProvider.field_A;
        } else {
          stackIn_5_1 = NearestTextureFilterState.field_a;
        }
        ((HardwareTexture2D) (Object) stackIn_4_0).setTextureFilter(stackIn_5_1, -31662);
        this.field_e.prepareHardwareSpriteDrawing((byte) 107);
        this.field_e.setActiveTextureBinding(this.field_g, -9135);
        this.field_e.setAlphaBlendMode(true, param6);
        this.field_e.setTextureCombineMode(param4, false);
        this.field_e.setTextureColorSource((byte) 124, 1, GameKeyHandler.field_a);
        this.field_e.setTextureAlphaSource(GameKeyHandler.field_a, 1, 0);
        this.field_e.setTextureFactorColor((byte) -74, param5);
        var10.setScale(this.field_g.toTextureV((float)this.field_l, (byte) -32), this.field_g.toTextureU(84, (float)this.field_k), 1.0f, -82);
        if (this.field_j) {
          destinationWidth = destinationWidth * this.field_k / this.getFullWidth();
          destinationHeight = destinationHeight * this.field_l / this.getFullHeight();
          x = x + this.field_a * destinationWidth / this.field_k;
          y = y + this.field_h * destinationHeight / this.field_l;
        }
        var11.setScale((float)destinationHeight, (float)destinationWidth, 0.0f, 68);
        var11.translateByIntegers(y, x, 0, -120);
        this.field_e.setActiveTextureTransformMode(SavedGameListAndBlendState.field_a, (byte) -111);
        this.field_e.useDrawModelViewTransform((byte) 119);
        this.field_e.drawSpriteQuad(2);
        this.field_e.resetActiveTextureTransform(-21041);
        this.field_e.setTextureColorSource((byte) 120, 1, ArchiveNetworkClient.field_i);
        this.field_e.setTextureAlphaSource(ArchiveNetworkClient.field_i, 1, 0);
    }

    final int getFullWidth() {
        return this.field_d + (this.field_a + this.field_k);
    }

    final void drawBlended(int x, int y, int blendMode, int argb, int param4) {
        AffineTransform3D var8 = this.field_e.getDrawTransform(-112);
        AffineTransform3D var7 = this.field_e.getTextureTransformForActiveStage(12343);
        y = y + this.field_h;
        x = x + this.field_a;
        this.field_g.setTextureFilter(NearestTextureFilterState.field_a, -31662);
        this.field_e.prepareHardwareSpriteDrawing((byte) 117);
        this.field_e.setActiveTextureBinding(this.field_g, -9135);
        this.field_e.setAlphaBlendMode(true, param4);
        this.field_e.setTextureCombineMode(blendMode, false);
        this.field_e.setTextureColorSource((byte) 120, 1, GameKeyHandler.field_a);
        this.field_e.setTextureAlphaSource(GameKeyHandler.field_a, 1, 0);
        this.field_e.setTextureFactorColor((byte) -74, argb);
        var8.setScale((float)this.field_l, (float)this.field_k, 0.0f, -83);
        var8.translateByIntegers(y, x, 0, 124);
        var7.setScale(this.field_g.toTextureV((float)this.field_l, (byte) -32), this.field_g.toTextureU(118, (float)this.field_k), 1.0f, -94);
        this.field_e.setActiveTextureTransformMode(SavedGameListAndBlendState.field_a, (byte) 55);
        this.field_e.useDrawModelViewTransform((byte) 73);
        this.field_e.drawSpriteQuad(2);
        this.field_e.resetActiveTextureTransform(-21041);
        this.field_e.setTextureColorSource((byte) 126, 1, ArchiveNetworkClient.field_i);
        this.field_e.setTextureAlphaSource(ArchiveNetworkClient.field_i, 1, 0);
    }

    final void setSpriteInsets(int param0, int param1, int param2, int param3) {
        this.field_d = param2;
        this.field_b = param3;
        this.field_a = param0;
        this.field_h = param1;
        if (this.field_a != 0) {
          this.field_j = true;
        } else if (this.field_h != 0) {
          this.field_j = true;
        } else if (this.field_d != 0) {
          this.field_j = true;
        } else if (this.field_b != 0) {
          this.field_j = true;
        } else {
          this.field_j = false;
        }
    }

    HardwareRenderSprite(HardwareRenderer param0, int param1, int param2, int[] param3, int param4, int param5) {
        String stackIn_15_2 = null;
        String stackIn_18_2 = null;
        this.field_h = 0;
        this.field_d = 0;
        this.field_b = 0;
        this.field_a = 0;
        this.field_j = false;
        try {
          this.field_k = param1;
          this.field_l = param2;
          this.field_e = param0;
          this.field_g = param0.createTextureFromArgb(param4, true, false, param2, param5, param3, param1);
          this.field_g.setTextureWrap(true, true, (byte) -127);
          boolean stackIn_4_1 = (this.field_g.getTextureWidth(72) != param1);
          this.field_f = stackIn_4_1;
          boolean stackIn_7_1 = (param2 != this.field_g.getTextureHeight((byte) 87));
          this.field_i = stackIn_7_1;
          if (!this.field_f) {
            this.field_g.usesNormalizedTextureCoordinates((byte) -113);
          }
          if (this.field_i) {
            return;
          }
          this.field_g.usesNormalizedTextureCoordinates((byte) -127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_14_0 = var7;
          StringBuilder stackIn_14_1 = new StringBuilder().append("rp.<init>(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          StringBuilder stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final int getWidth() {
        return this.field_k;
    }

    static {
        field_c = "This entry doesn't match";
    }
}
