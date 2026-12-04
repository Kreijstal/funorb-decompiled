/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Direct3DEnvironmentWaterEffect extends RenderEffect {
    private HardwareWaterTextureResources field_g;
    private jagdx.IDirect3DVertexShader field_i;
    private boolean field_l;
    private HardwareDirect3DRenderer field_f;
    private jagdx.IDirect3DPixelShader field_h;
    private static float[] field_k;
    private boolean field_j;

    final void updateEffectTextureTransform(int param0) {
        if (this.field_j) {
          jagdx.IDirect3DDevice var2 = this.field_f.field_Rc;
          AffineTransform3D var3 = this.field_b.getActiveTextureTransform(-108);
          var2.SetVertexShaderConstantF(12, var3.writeFirstTwoRows(false, field_k), 2);
        }
        if (param0 == 18580) {
          return;
        }
        HardwareTexture var4 = (HardwareTexture) null;
        this.bindEffectTexture(111, 53, (HardwareTexture) null);
    }

    final void disableEffect(boolean param0) {
        if (this.field_j) {
          this.field_f.bindVertexShader((jagdx.IDirect3DVertexShader) null, 5243);
          this.field_f.bindPixelShader(68, (jagdx.IDirect3DPixelShader) null);
          this.field_b.setActiveTextureStage(1, (byte) 107);
          this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
          this.field_b.setActiveTextureStage(0, (byte) 83);
          this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
          this.field_j = false;
        }
        if (param0) {
          return;
        }
        field_k = (float[]) null;
    }

    final void updateEffectModelView(byte param0) {
        if (param0 == -25) {
          if (this.field_j) {
            jagdx.IDirect3DDevice var2 = this.field_f.field_Rc;
            AffineTransform3D var3 = this.field_f.getModelViewTransform((byte) -49);
            var2.setVertexShaderConstantVectors(0, var3.writeRowMajorMatrix(field_k, 77));
          }
          return;
        }
    }

    Direct3DEnvironmentWaterEffect(HardwareDirect3DRenderer param0, ResourceArchive param1, HardwareWaterTextureResources param2) {
        super(param0);
        this.field_g = param2;
        this.field_f = param0;
        if (param1 == null) {
          this.field_l = false;
          this.field_i = null;
          this.field_h = null;
          return;
        }
        if (!this.field_b.field_Pb) {
          this.field_l = false;
          this.field_i = null;
          this.field_h = null;
          return;
        }
        if (!this.field_b.field_J) {
          this.field_l = false;
          this.field_i = null;
          this.field_h = null;
          return;
        }
        if ((65535 & this.field_f.field_Bc.VertexShaderVersion) < 257) {
          this.field_l = false;
          this.field_i = null;
          this.field_h = null;
          return;
        }
        this.field_i = this.field_f.field_Rc.createVertexShader(param1.getFileByName("dx", (byte) -71, "environment_mapped_water_v"));
        this.field_h = this.field_f.field_Rc.createPixelShader(param1.getFileByName("dx", (byte) -71, "environment_mapped_water_f"));
        boolean stackIn_9_1 = (null != this.field_i) && (null != this.field_h) && (this.field_g.ensureWaterNormalVolume(0));
        this.field_l = stackIn_9_1;
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        if (param0 == 1786747298) {
          if (this.field_j) {
            jagdx.IDirect3DDevice var4 = this.field_f.field_Rc;
            int var5 = 1 << (3 & param1);
            float var6 = (float)(1 << ((param1 & 56) >> 3)) / 32.0f;
            int var7 = 65535 & param2;
            var4.setVertexShaderConstantVector(14, (float)(this.field_b.field_r * var5 % 40000) / 40000.0f, 0.0f, 0.0f, 0.0f);
            float var8 = (float)((param2 & 257550) >> 16) / 8.0f;
            var4.setVertexShaderConstantVector(15, var6, 0.0f, 0.0f, 0.0f);
            var4.setPixelShaderConstantVector(4, (float)var7, 0.0f, 0.0f, 0.0f);
            var4.setPixelShaderConstantVector(5, var8, 0.0f, 0.0f, 0.0f);
          }
          return;
        }
    }

    final void enableEffect(boolean param0, byte param1) {
        HardwareCubeTexture var3 = this.field_b.getEnvironmentCubeTexture(29190);
        if (this.field_l &&
          var3 != null) {
          jagdx.IDirect3DDevice var4 = this.field_f.field_Rc;
          this.field_f.bindVertexShader(this.field_i, 5243);
          this.field_f.bindPixelShader(124, this.field_h);
          this.field_b.setActiveTextureStage(1, (byte) 34);
          this.field_b.setActiveTextureBinding(var3, -9135);
          this.field_b.setActiveTextureStage(0, (byte) 90);
          this.field_b.setActiveTextureBinding(this.field_g.field_a, -9135);
          this.field_j = true;
          this.updateEffectRenderMode(-120);
          this.updateEffectTextureTransform(18580);
          this.updateEffectProjection(404277666);
          this.updateEffectFogParameters(10);
          var4.setPixelShaderConstantVector(1, -this.field_b.field_Jb[0], -this.field_b.field_Jb[1], -this.field_b.field_Jb[2], 0.0f);
          var4.setPixelShaderConstantVector(2, this.field_b.field_g, this.field_b.field_rb, this.field_b.field_Hb, 1.0f);
          var4.setPixelShaderConstantVector(3, Math.abs(this.field_b.field_Jb[1]) * 928.0f + 96.0f, 0.0f, 0.0f, 0.0f);
        }
        if (param1 >= 2) {
          return;
        }
        this.enableEffect(false, (byte) -39);
    }

    final boolean isEffectSupported(int param0) {
        if (param0 != 3) {
          this.field_g = (HardwareWaterTextureResources) null;
          return this.field_l;
        }
        return this.field_l;
    }

    final void updateEffectRenderMode(int param0) {
        if (this.field_j) {
          jagdx.IDirect3DDevice var2 = this.field_f.field_Rc;
          AffineTransform3D var3 = this.field_f.getViewTransform(-11198);
          AffineTransform3D var4 = this.field_f.getModelViewTransform((byte) -69);
          var2.setVertexShaderConstantVectors(0, var4.writeRowMajorMatrix(field_k, 107));
          var2.setVertexShaderConstantVectors(4, var3.writeRowMajorLinearMatrix(field_k, 35));
        }
        if (param0 < -117) {
          return;
        }
        this.field_g = (HardwareWaterTextureResources) null;
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        if (param0) {
          this.field_l = false;
        }
    }

    final void updateEffectFogParameters(int param0) {
        if (param0 == 10) {
          if (this.field_j) {
            jagdx.IDirect3DDevice var7 = this.field_f.field_Rc;
            if (this.field_b.field_p > 0) {
              float var3 = this.field_b.field_y;
              float var4 = this.field_b.field_Xb;
              var7.setVertexShaderConstantVector(16, var3, 1.0f / (-var4 + var3), 0.0f, 0.0f);
            } else {
              var7.setVertexShaderConstantVector(16, 0.0f, 0.0f, 0.0f, 0.0f);
            }
            var7.setPixelShaderConstantVector(0, (float)((16741111 & this.field_b.field_X) >> 16) / 255.0f, (float)(this.field_b.field_X >> 8 & 255) / 255.0f, (float)(this.field_b.field_X & 255) / 255.0f, 0.0f);
          }
          return;
        }
        HardwareTexture var5 = (HardwareTexture) null;
        this.bindEffectTexture(-38, 45, (HardwareTexture) null);
        if (this.field_j) {
          jagdx.IDirect3DDevice var6 = this.field_f.field_Rc;
          if (this.field_b.field_p > 0) {
            float var3Lifetime1 = this.field_b.field_y;
            float var4Lifetime1 = this.field_b.field_Xb;
            var6.setVertexShaderConstantVector(16, var3Lifetime1, 1.0f / (-var4Lifetime1 + var3Lifetime1), 0.0f, 0.0f);
          } else {
            var6.setVertexShaderConstantVector(16, 0.0f, 0.0f, 0.0f, 0.0f);
          }
          var6.setPixelShaderConstantVector(0, (float)((16741111 & this.field_b.field_X) >> 16) / 255.0f, (float)(this.field_b.field_X >> 8 & 255) / 255.0f, (float)(this.field_b.field_X & 255) / 255.0f, 0.0f);
        }
    }

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        if (param1 < 66) {
          this.refreshEffectState(true, false);
        }
    }

    final void updateEffectProjection(int param0) {
        if (this.field_j) {
          jagdx.IDirect3DDevice var2 = this.field_f.field_Rc;
          var2.setVertexShaderConstantVectors(8, this.field_b.copyProjectionMatrixTransposed(12, field_k));
        }
        if (param0 == 404277666) {
          return;
        }
        this.updateEffectRenderMode(98);
    }

    static {
        field_k = new float[16];
    }
}
