/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Direct3DVolumeTexture extends Direct3DTexture implements HardwareVolumeTexture {
    private int field_f;
    private int field_i;
    private jagdx.IDirect3DVolumeTexture field_g;
    private int field_h;

    final jagdx.IDirect3DBaseTexture getDirect3DTextureHandle(int param0) {
        if (param0 <= 87) {
          this.bindTexture((byte) 104);
          return (jagdx.IDirect3DBaseTexture) ((Object) this.field_g);
        }
        return (jagdx.IDirect3DBaseTexture) ((Object) this.field_g);
    }

    Direct3DVolumeTexture(HardwareDirect3DRenderer param0, TextureComponentLayout param1, int param2, int param3, int param4, byte[] param5) {
        super(param0, param1, BufferElementType.field_h, false, param2 * param3 * param4);
        this.field_h = param3;
        this.field_f = param4;
        this.field_i = param2;
        this.field_g = this.field_c.field_Rc.createVolumeTexture(param2, param3, param4, 1, 0, HardwareDirect3DRenderer.getDirect3dPixelFormat(param1, this.field_d, false), 1);
        jagdx.PixelBuffer var15 = this.field_c.field_Ec;
        int var8 = this.field_g.LockBox(0, 0, 0, 0, param2, param3, param4, 0, var15);
        if (jagdx.HResult.succeeded((byte) 64, var8)) {
          int var9 = this.field_e.field_b * this.field_i;
          int var10 = var9 * this.field_h;
          int var11 = var15.getSlicePitch();
          if (var10 != var11) {
            int var12 = var15.getRowPitch();
            if (var9 == var12) {
              for (int var13 = 0; this.field_f > var13; var13++) {
                var15.putBytes(param5, var10 * var13, var11 * var13, var10);
              }
              this.field_g.UnlockBox(0);
              return;
            }
            for (int var13Lifetime1 = 0; this.field_f > var13Lifetime1; var13Lifetime1++) {
              for (int var14 = 0; this.field_h > var14; var14++) {
                var15.putBytes(param5, var10 * var13Lifetime1 + var9 * var14, var12 * var14 + var11 * var13Lifetime1, var9);
              }
            }
            this.field_g.UnlockBox(0);
            return;
          }
          var15.putBytes(param5, 0, 0, this.field_f * this.field_h * var9);
          this.field_g.UnlockBox(0);
        }
    }

    public final void bindTexture(byte param0) {
        this.field_c.bindVolumeTexture(param0 + 66, this);
        if (param0 != -50) {
          this.getDirect3DTextureHandle(15);
        }
    }

    public final void setTextureFilter(TextureFilter param0, int param1) {
        super.setTextureFilter(param0, param1);
    }
}
