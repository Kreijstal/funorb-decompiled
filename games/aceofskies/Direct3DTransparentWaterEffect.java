/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Direct3DTransparentWaterEffect extends RenderEffect {
    private HardwareDirect3DRenderer field_g;
    private static float[] field_h;
    private jagdx.IDirect3DVertexShader field_f;
    private HardwareWaterTextureResources field_i;

    final void updateEffectModelView(byte param0) {
        if (null != this.field_f) {
          jagdx.IDirect3DDevice var2 = this.field_g.field_Rc;
          AffineTransform3D var3 = this.field_g.getModelViewTransform((byte) 56);
          var2.setVertexShaderConstantVectors(0, var3.writeRowMajorMatrix(field_h, param0 ^ 74));
        }
        if (param0 == -25) {
          return;
        }
        this.field_f = (jagdx.IDirect3DVertexShader) null;
    }

    final void updateEffectRenderMode(int param0) {
        if (null != this.field_f) {
          jagdx.IDirect3DDevice var2 = this.field_g.field_Rc;
          AffineTransform3D var3 = this.field_g.getModelViewTransform((byte) -80);
          var2.setVertexShaderConstantVectors(0, var3.writeRowMajorMatrix(field_h, -72));
        }
        if (param0 <= -117) {
          return;
        }
        this.disableEffect(true);
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        jagdx.IDirect3DDevice var4 = this.field_g.field_Rc;
        if (this.field_i.field_e) {
          float var5_float = (float)(this.field_b.field_r % 4000) / 4000.0f;
          this.field_b.setActiveTextureBinding(this.field_i.field_f, -9135);
          var4.setVertexShaderConstantVector(11, var5_float, 0.0f, 0.0f, 0.0f);
        } else {
          int var5 = 16 * (this.field_b.field_r % 4000) / 4000;
          this.field_b.setActiveTextureBinding(this.field_i.field_i[var5], -9135);
          var4.setVertexShaderConstantVector(11, 0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (param0 == 1786747298) {
          return;
        }
        this.updateEffectFogParameters(71);
    }

    final void updateEffectTextureTransform(int param0) {
        if (param0 == 18580) {
          if (this.field_f != null) {
            jagdx.IDirect3DDevice var2 = this.field_g.field_Rc;
            AffineTransform3D var3 = this.field_b.getActiveTextureTransform(param0 - 18494);
            var3.writeFirstTwoRows(false, field_h);
            field_h[7] = field_h[7] * 0.25f;
            field_h[3] = field_h[3] * 0.25f;
            field_h[1] = field_h[1] * 0.25f;
            field_h[0] = field_h[0] * 0.25f;
            field_h[2] = field_h[2] * 0.25f;
            field_h[4] = field_h[4] * 0.25f;
            field_h[6] = field_h[6] * 0.25f;
            field_h[5] = field_h[5] * 0.25f;
            var2.SetVertexShaderConstantF(8, field_h, 2);
          }
          return;
        }
    }

    final void enableEffect(boolean param0, byte param1) {
        this.field_b.setTextureColorSource((byte) 127, 0, CipherPacketBuffer.field_p);
        this.field_b.setTextureColorSource((byte) 122, 1, GameKeyHandler.field_a);
        this.field_b.setTextureColorArgument(false, 2, true, SoftwareDepthBuffer.field_b, true);
        this.field_b.setFogEnabled(false, -113);
        this.field_g.bindVertexShader(this.field_f, 5243);
        this.updateEffectModelView((byte) -25);
        this.updateEffectTextureTransform(18580);
        this.updateEffectProjection(404277666);
        this.updateEffectFogParameters(10);
        if (param1 <= 2) {
          this.field_g = (HardwareDirect3DRenderer) null;
        }
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        this.field_b.setActiveTextureCombineOperations(VertexDataBuffer.field_l, !param0 ? true : false, OpenGlEnvironmentWaterEffect.field_j);
        if (param0) {
          this.enableEffect(true, (byte) -77);
          return;
        }
    }

    final void updateEffectFogParameters(int param0) {
        if (param0 == 10) {
          if (null == this.field_f) {
          } else {
            jagdx.IDirect3DDevice var2 = this.field_g.field_Rc;
            if (0 < this.field_b.field_p) {
              float var3 = this.field_b.field_y;
              float var4 = this.field_b.field_Xb;
              float var5 = var4 - 512.0f;
              var2.setVertexShaderConstantVector(10, var5, 1.0f / (-var5 + var4), var4, 1.0f / (-var4 + var3));
            } else {
              var2.setVertexShaderConstantVector(10, 0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.field_b.setTextureFactorColor((byte) -74, this.field_b.field_X);
          }
          return;
        }
    }

    Direct3DTransparentWaterEffect(HardwareDirect3DRenderer param0, ResourceArchive param1, HardwareWaterTextureResources param2) {
        super(param0);
        this.field_g = param0;
        this.field_i = param2;
        if (param1 != null &&
          this.field_i.hasWaterNoiseTextures(false) &&
          (65535 & this.field_g.field_Bc.VertexShaderVersion) >= 257) {
          this.field_f = this.field_g.field_Rc.createVertexShader(param1.getFileByName("dx", (byte) -71, "transparent_water"));
        } else {
          this.field_f = null;
        }
    }

    final void disableEffect(boolean param0) {
        this.field_g.bindVertexShader((jagdx.IDirect3DVertexShader) null, 5243);
        this.field_b.setTextureColorSource((byte) 119, 0, CipherPacketBuffer.field_p);
        this.field_b.setTextureColorSource((byte) 123, 1, SoftwareDepthBuffer.field_b);
        this.field_b.setTextureColorSource((byte) 119, 2, GameKeyHandler.field_a);
        this.field_b.setFogEnabled(param0, -121);
    }

    final void updateEffectProjection(int param0) {
        if (this.field_f != null) {
          jagdx.IDirect3DDevice var2 = this.field_g.field_Rc;
          var2.setVertexShaderConstantVectors(4, this.field_b.copyProjectionMatrixTransposed(12, field_h));
        }
        if (param0 == 404277666) {
          return;
        }
        this.disableEffect(false);
    }

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        if (param1 < 66) {
          this.field_i = (HardwareWaterTextureResources) null;
        }
    }

    final boolean isEffectSupported(int param0) {
        if (param0 != 3) {
          return false;
        }
        return this.field_f != null ? true : false;
    }

    static {
        field_h = new float[16];
    }
}
