/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Direct3DUnderwaterEffect extends RenderEffect {
    private boolean field_n;
    private jagdx.IDirect3DVertexShader field_f;
    private static float[] field_m;
    private boolean field_q;
    private HardwareDirect3DRenderer field_j;
    private HardwareTexture2D field_k;
    private boolean field_h;
    private jagdx.IDirect3DVertexShader field_g;
    private jagdx.IDirect3DVertexShader field_l;
    private static float[] field_o;
    private jagdx.IDirect3DVertexShader field_i;
    private jagdx.IDirect3DVertexShader field_p;

    private final void selectUnderwaterVertexShader(byte param0) {
        jagdx.IDirect3DVertexShader var2 = null;
        int var3 = 86 / ((-73 - param0) / 32);
        jagdx.IDirect3DDevice var4 = this.field_j.field_Rc;
        int var5 = this.field_b.getWaterShaderPlaneDistance((byte) -104);
        AffineTransform3D var6 = this.field_b.getViewTransform(-11198);
        if (!this.field_q) {
          var2 = var5 == 2147483647 ? this.field_g : this.field_p;
        } else {
          var2 = var5 == 2147483647 ? this.field_l : this.field_i;
        }
        if (this.field_f != var2) {
          this.field_f = var2;
          this.field_j.bindVertexShader(var2, 5243);
          this.uploadUnderwaterLightingConstants(-48);
          this.updateEffectProjection(404277666);
          this.updateEffectTextureTransform(18580);
          this.updateEffectModelView((byte) -25);
          this.updateEffectRenderMode(-127);
          this.updateEffectFogParameters(10);
        }
        var6.transformPlane(0.0f, -1.0f, field_o, 0.0f, (float)var5, 11);
        var4.setVertexShaderConstantVectors(12, field_o);
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        if (param0 != 1786747298) {
          field_o = (float[]) null;
        }
    }

    final void updateEffectModelView(byte param0) {
        if (param0 == -25) {
          if (this.field_f != null) {
            jagdx.IDirect3DDevice var2 = this.field_j.field_Rc;
            AffineTransform3D var3 = this.field_j.getModelViewTransform((byte) 68);
            var2.setVertexShaderConstantVectors(0, var3.writeRowMajorMatrix(field_m, 78));
          }
          return;
        }
        this.updateEffectParameters(77, -13, -23);
        if (this.field_f != null) {
          jagdx.IDirect3DDevice var2Lifetime1 = this.field_j.field_Rc;
          AffineTransform3D var3Lifetime1 = this.field_j.getModelViewTransform((byte) 68);
          var2Lifetime1.setVertexShaderConstantVectors(0, var3Lifetime1.writeRowMajorMatrix(field_m, 78));
        }
    }

    final void updateEffectFogParameters(int param0) {
        if (null != this.field_f) {
          jagdx.IDirect3DDevice var2 = this.field_j.field_Rc;
          int var3 = this.field_b.getFarClipDistance();
          int var4 = this.field_b.getNearClipDistance();
          float var5 = (float)var3 - 0.125f * (float)(-var4 + var3);
          float var6 = (float)var3 - 0.25f * (float)(var3 - var4);
          var2.setVertexShaderConstantVector(10, var6, 1.0f / (-var6 + var5), var5, 1.0f / (-var5 + (float)var3));
          var2.setVertexShaderConstantVector(11, 1.0f / (float)this.field_b.getWaterShaderDepthScale((byte) 5), (float)this.field_b.getWaterShaderIntensity(param0 + 73) / 255.0f, this.field_b.field_y, 1.0f / (-this.field_b.field_Xb + this.field_b.field_y));
          this.field_b.setTextureFactorColor((byte) -74, this.field_b.getWaterTextureConstantColor(0));
        }
        if (param0 == 10) {
          return;
        }
        this.updateEffectParameters(122, 20, -87);
    }

    final void updateEffectRenderMode(int param0) {
        if (this.field_f != null) {
          jagdx.IDirect3DDevice var2 = this.field_j.field_Rc;
          AffineTransform3D var3 = this.field_j.getModelViewTransform((byte) -83);
          var2.setVertexShaderConstantVectors(0, var3.writeRowMajorMatrix(field_m, 59));
        }
        if (param0 < -117) {
          return;
        }
        this.field_i = (jagdx.IDirect3DVertexShader) null;
    }

    Direct3DUnderwaterEffect(HardwareDirect3DRenderer param0, ResourceArchive param1) {
        super(param0);
        this.field_h = false;
        this.field_j = param0;
        if (param1 == null) {
          this.field_n = false;
        } else if ((65535 & this.field_j.field_Bc.VertexShaderVersion) < 257) {
          this.field_n = false;
        } else {
          this.field_g = this.field_j.field_Rc.createVertexShader(param1.getFileByName("dx", (byte) -71, "uw_ground_unlit"));
          this.field_l = this.field_j.field_Rc.createVertexShader(param1.getFileByName("dx", (byte) -71, "uw_ground_lit"));
          this.field_p = this.field_j.field_Rc.createVertexShader(param1.getFileByName("dx", (byte) -71, "uw_model_unlit"));
          this.field_i = this.field_j.field_Rc.createVertexShader(param1.getFileByName("dx", (byte) -71, "uw_model_lit"));
          boolean stackIn_5_0 = !(null == this.field_p);
          boolean stackIn_8_1 = !(this.field_l == null);
          boolean stackIn_11_2 = !(null == this.field_g);
          boolean stackIn_13_0 = stackIn_5_0 & (stackIn_8_1 & stackIn_11_2);
          boolean stackIn_14_1 = !(this.field_i == null);
          if (!(stackIn_13_0 & stackIn_14_1)) {
            this.field_n = false;
          } else {
            this.field_k = this.field_b.createArgbTextureFromPixels(new int[]{0, -1}, 2, 0, false, 1);
            this.field_k.setTextureWrap(false, false, (byte) -127);
            this.field_n = true;
          }
        }
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        if (param0) {
          this.field_h = true;
        }
    }

    final void enableEffect(boolean param0, byte param1) {
        this.field_q = param0 ? true : false;
        if (param1 >= 2) {
          this.field_b.setActiveTextureStage(1, (byte) 123);
          this.field_b.setActiveTextureBinding(this.field_k, -9135);
          this.field_b.setActiveTextureCombineOperations(VertexDataBuffer.field_l, true, Bzip2State.field_C);
          this.field_b.setTextureColorSource((byte) 125, 0, GameKeyHandler.field_a);
          this.field_b.setTextureColorArgument(true, 2, true, CipherPacketBuffer.field_p, false);
          this.field_b.setTextureAlphaSource(ArchiveNetworkClient.field_i, 0, 0);
          this.field_b.setActiveTextureStage(0, (byte) 45);
          this.selectUnderwaterVertexShader((byte) -111);
          return;
        }
        this.field_q = true;
        this.field_b.setActiveTextureStage(1, (byte) 123);
        this.field_b.setActiveTextureBinding(this.field_k, -9135);
        this.field_b.setActiveTextureCombineOperations(VertexDataBuffer.field_l, true, Bzip2State.field_C);
        this.field_b.setTextureColorSource((byte) 125, 0, GameKeyHandler.field_a);
        this.field_b.setTextureColorArgument(true, 2, true, CipherPacketBuffer.field_p, false);
        this.field_b.setTextureAlphaSource(ArchiveNetworkClient.field_i, 0, 0);
        this.field_b.setActiveTextureStage(0, (byte) 45);
        this.selectUnderwaterVertexShader((byte) -111);
    }

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        if (param2 != null) {
          if (this.field_h) {
            this.field_b.setTextureColorSource((byte) 118, 0, CipherPacketBuffer.field_p);
            this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
            this.field_h = false;
          }
          this.field_b.setActiveTextureBinding(param2, -9135);
          this.field_b.setTextureCombineMode(param0, false);
          if (param1 < 66) {
            this.field_h = true;
            return;
          }
          return;
        }
        if (this.field_h) {
          if (param1 < 66) {
            this.field_h = true;
            return;
          }
          return;
        }
        this.field_b.setActiveTextureBinding(this.field_b.field_Kb, -9135);
        this.field_b.setTextureCombineMode(1, false);
        this.field_b.setTextureColorSource((byte) 118, 0, ArchiveNetworkClient.field_i);
        this.field_b.setTextureAlphaSource(ArchiveNetworkClient.field_i, 0, 0);
        this.field_h = true;
        if (param1 >= 66) {
          return;
        }
        this.field_h = true;
    }

    final void disableEffect(boolean param0) {
        this.field_b.setActiveTextureStage(1, (byte) 114);
        this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
        this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, param0, ModulateTextureOperationState.field_a);
        this.field_b.setTextureColorSource((byte) 125, 0, CipherPacketBuffer.field_p);
        this.field_b.setTextureColorSource((byte) 122, 2, GameKeyHandler.field_a);
        this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
        if (!param0) {
          field_m = (float[]) null;
          this.field_b.setActiveTextureStage(0, (byte) 56);
          if (!this.field_h) {
            if (this.field_f == null) {
              return;
            }
            this.field_j.bindVertexShader((jagdx.IDirect3DVertexShader) null, 5243);
            this.field_f = null;
            return;
          }
          this.field_b.setTextureColorSource((byte) 118, 0, CipherPacketBuffer.field_p);
          this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
          this.field_h = false;
          if (this.field_f != null) {
            this.field_j.bindVertexShader((jagdx.IDirect3DVertexShader) null, 5243);
            this.field_f = null;
            return;
          }
          return;
        }
        this.field_b.setActiveTextureStage(0, (byte) 56);
        if (this.field_h) {
          this.field_b.setTextureColorSource((byte) 118, 0, CipherPacketBuffer.field_p);
          this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
          this.field_h = false;
          if (this.field_f == null) {
            return;
          }
          this.field_j.bindVertexShader((jagdx.IDirect3DVertexShader) null, 5243);
          this.field_f = null;
          return;
        }
        if (this.field_f == null) {
          return;
        }
        this.field_j.bindVertexShader((jagdx.IDirect3DVertexShader) null, 5243);
        this.field_f = null;
    }

    final void updateEffectTextureTransform(int param0) {
        if (this.field_f != null) {
          jagdx.IDirect3DDevice var2 = this.field_j.field_Rc;
          AffineTransform3D var3 = this.field_b.getActiveTextureTransform(-120);
          var2.SetVertexShaderConstantF(8, var3.writeFirstTwoRows(false, field_m), 2);
        }
        if (param0 == 18580) {
          return;
        }
        this.field_h = false;
    }

    private final void uploadUnderwaterLightingConstants(int param0) {
        if (this.field_f != null &&
          this.field_q) {
          AffineTransform3D var4 = this.field_b.getHardwareTextureTransform(false);
          AffineTransform3D var2_ref_ec = var4;
          jagdx.IDirect3DDevice var3 = this.field_j.field_Rc;
          var3.setVertexShaderConstantVector(13, this.field_b.field_g * this.field_b.field_Wb, this.field_b.field_rb * this.field_b.field_Wb, this.field_b.field_Hb * this.field_b.field_Wb, 1.0f);
          var3.setVertexShaderConstantVector(14, this.field_b.field_fb * this.field_b.field_g, this.field_b.field_fb * this.field_b.field_rb, this.field_b.field_fb * this.field_b.field_Hb, 1.0f);
          var3.setVertexShaderConstantVector(16, this.field_b.field_g * this.field_b.field_ub, this.field_b.field_rb * this.field_b.field_ub, this.field_b.field_Hb * this.field_b.field_ub, 1.0f);
          var4.transformDirection(this.field_b.field_Jb[1], field_o, -11232, this.field_b.field_Jb[2], this.field_b.field_Jb[0]);
          var3.SetVertexShaderConstantF(15, field_o, 1);
          var4.transformDirection(this.field_b.field_Gb[1], field_o, -11232, this.field_b.field_Gb[2], this.field_b.field_Gb[0]);
          var3.SetVertexShaderConstantF(17, field_o, 1);
        }
        int var2 = -25 / ((param0 + 87) / 36);
    }

    final void updateEffectProjection(int param0) {
        if (param0 == 404277666) {
          if (this.field_f != null) {
            jagdx.IDirect3DDevice var2 = this.field_j.field_Rc;
            var2.setVertexShaderConstantVectors(4, this.field_b.copyProjectionMatrixTransposed(param0 - 404277654, field_m));
          }
          return;
        }
    }

    final boolean isEffectSupported(int param0) {
        if (param0 != 3) {
          this.updateEffectParameters(-128, -51, 116);
          return this.field_n;
        }
        return this.field_n;
    }

    static {
        field_m = new float[16];
        field_o = new float[4];
    }
}
