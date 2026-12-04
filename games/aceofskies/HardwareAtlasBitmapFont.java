/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareAtlasBitmapFont extends RendererBitmapFont {
    private HardwareVertexBuffer field_h;
    private boolean field_g;
    private HardwareRenderer field_f;
    private HardwareTexture2D field_e;

    final void drawGlyphWithMask(char glyph, int x, int y, int color, boolean shadowPass, GlyphMask mask, int maskX, int maskY) {
    }

    HardwareAtlasBitmapFont(HardwareRenderer param0, BitmapFontMetrics param1, SpriteData[] param2, boolean param3) {
        super(param0, param1);
        int stackIn_22_2 = 0;
        int var8;
        int var13_int;
        int var14;
        int var15;
        byte[] var16_ref_byte__;
        int var17;
        int var18_int;
        int var19_int;
        int var20_int;
        this.field_f = param0;
        int var5 = 0;
        for (int var6 = 0; var6 < 256; var6++) {
          SpriteData var25 = param2[var6];
          if (var25.height > var5) {
            var5 = var25.height;
          }
          if (var25.width > var5) {
            var5 = var25.width;
          }
        }
        int var6Lifetime1 = var5 * 16;
        if (!param3) {
          int[] var39 = new int[var6Lifetime1 * var6Lifetime1];
          int[] var32 = var39;
          int[] var7_ref_int__ = var32;
          for (var8 = 0; var8 < 256; var8++) {
            SpriteData var29 = param2[var8];
            int[] var10_ref_int__ = var29.palette;
            byte[] var37 = var29.alpha;
            byte[] var30 = var37;
            byte[] var11_ref_byte__ = var30;
            byte[] var38 = var29.indices;
            byte[] var31 = var38;
            byte[] var12_ref_byte__ = var31;
            var13_int = var29.height;
            var14 = var29.width;
            var15 = var8 % 16 * var5;
            int var16 = var8 / 16 * var5;
            var17 = var16 * var6Lifetime1 + var15;
            var18_int = 0;
            if (var11_ref_byte__ != null) {
              for (var19_int = 0; var19_int < var13_int; var19_int++) {
                for (var20_int = 0; var20_int < var14; var20_int++) {
                  int incrementValue$3 = var17;
                  var17++;
                  var7_ref_int__[incrementValue$3] = var37[var18_int] << 24 | var10_ref_int__[var38[var18_int] & 255];
                  var18_int++;
                }
                var17 = var17 + (var6Lifetime1 - var14);
              }
            } else {
              for (var19_int = 0; var19_int < var13_int; var19_int++) {
                for (var20_int = 0; var20_int < var14; var20_int++) {
                  int incrementValue$0 = var18_int;
                  var18_int++;
                  byte dupTemp$1 = var12_ref_byte__[incrementValue$0];
                  int var21_int = dupTemp$1;
                  if (dupTemp$1 == 0) {
                    var17++;
                  } else {
                    int incrementValue$2 = var17;
                    var17++;
                    var7_ref_int__[incrementValue$2] = -16777216 | var10_ref_int__[var21_int & 255];
                  }
                }
                var17 = var17 + (var6Lifetime1 - var14);
              }
            }
          }
          this.field_e = param0.createArgbTextureFromPixels(var39, var6Lifetime1, 0, false, var6Lifetime1);
          this.field_g = false;
        } else {
          byte[] var35 = new byte[var6Lifetime1 * var6Lifetime1];
          byte[] var27 = var35;
          byte[] var7_ref_byte__ = var27;
          for (var8 = 0; var8 < 256; var8++) {
            SpriteData var26 = param2[var8];
            int var10_int = var26.height;
            int var11_int = var26.width;
            int var12 = var8 % 16 * var5;
            var13_int = var8 / 16 * var5;
            var14 = var13_int * var6Lifetime1 + var12;
            var15 = 0;
            if (var26.alpha != null) {
              var16_ref_byte__ = var26.alpha;
              for (var17 = 0; var17 < var10_int; var17++) {
                for (var18_int = 0; var18_int < var11_int; var18_int++) {
                  var7_ref_byte__[var14++] = var16_ref_byte__[var15++];
                }
                var14 = var14 + (var6Lifetime1 - var11_int);
              }
            } else {
              var16_ref_byte__ = var26.indices;
              for (var17 = 0; var17 < var10_int; var17++) {
                for (var18_int = 0; var18_int < var11_int; var18_int++) {
                  int incrementValue$6 = var14;
                  var14++;
                  int incrementValue$7 = var15;
                  var15++;
                  byte[] stackIn_21_0 = var7_ref_byte__;
                  int stackIn_21_1 = incrementValue$6;
                  stackIn_22_2 = (var16_ref_byte__[incrementValue$7] != 0) ? (-1) : (0);
                  stackIn_21_0[stackIn_21_1] = (byte)stackIn_22_2;
                }
                var14 = var14 + (var6Lifetime1 - var11_int);
              }
            }
          }
          if (!param0.supportsVolumeTextureFormat(BufferElementType.field_h, 0, OpenGlIndexBuffer.field_o)) {
            int[] var36 = new int[var35.length];
            int[] var28 = var36;
            int[] var8_ref_int__ = var28;
            for (int var9 = 0; var9 < var35.length; var9++) {
              var8_ref_int__[var9] = var35[var9] << 24;
            }
            this.field_e = param0.createArgbTextureFromPixels(var36, var6Lifetime1, 0, false, var6Lifetime1);
          } else {
            this.field_e = param0.createPackedByteTexture(var35, var6Lifetime1, true, var6Lifetime1, OpenGlIndexBuffer.field_o, false);
          }
          this.field_g = true;
        }
        this.field_e.setTextureFilter(NearestTextureFilterState.field_a, -31662);
        this.field_h = param0.createVertexBuffer(false, (byte) 126);
        this.field_h.allocateVertexBuffer(20, -121, 20480);
        int var7 = 0;
        while (var7 < 4) {
          jaclib.memory.Buffer var33 = this.field_h.lockVertexBuffer(true, (byte) -126);
          if (var33 != null) {
            jaclib.memory.Stream var34 = this.field_f.getBufferWriteStream(112, var33);
            float var10 = this.field_e.toTextureU(118, (float)var6Lifetime1) / (float)var6Lifetime1;
            float var11 = this.field_e.toTextureV((float)var6Lifetime1, (byte) -32) / (float)var6Lifetime1;
            int var24 = 0;
            int var12Lifetime1 = var24;
            while (var24 < 256) {
              SpriteData var13 = param2[var24];
              int var14Lifetime1 = var13.height;
              int var15Lifetime1 = var13.width;
              int var16Lifetime1 = var13.padTop;
              int var17Lifetime1 = var13.padLeft;
              float var18 = (float)(var24 % 16 * var5);
              float var19 = (float)(var24 / 16 * var5);
              float var20 = var18 * var10;
              float var21 = var19 * var11;
              float var22 = (var18 + (float)var15Lifetime1) * var10;
              float var23 = (var19 + (float)var14Lifetime1) * var11;
              if (!jaclib.memory.Stream.isNativeBigEndian()) {
                var34.writeFloatLittleEndian((float)var17Lifetime1);
                var34.writeFloatLittleEndian((float)var16Lifetime1);
                var34.writeFloatLittleEndian(0.0f);
                var34.writeFloatLittleEndian(var20);
                var34.writeFloatLittleEndian(var21);
                var34.writeFloatLittleEndian((float)var17Lifetime1);
                var34.writeFloatLittleEndian((float)(var16Lifetime1 + var14Lifetime1));
                var34.writeFloatLittleEndian(0.0f);
                var34.writeFloatLittleEndian(var20);
                var34.writeFloatLittleEndian(var23);
                var34.writeFloatLittleEndian((float)(var17Lifetime1 + var15Lifetime1));
                var34.writeFloatLittleEndian((float)(var16Lifetime1 + var14Lifetime1));
                var34.writeFloatLittleEndian(0.0f);
                var34.writeFloatLittleEndian(var22);
                var34.writeFloatLittleEndian(var23);
                var34.writeFloatLittleEndian((float)(var17Lifetime1 + var15Lifetime1));
                var34.writeFloatLittleEndian((float)var16Lifetime1);
                var34.writeFloatLittleEndian(0.0f);
                var34.writeFloatLittleEndian(var22);
                var34.writeFloatLittleEndian(var21);
              } else {
                var34.writeFloatBigEndian((float)var17Lifetime1);
                var34.writeFloatBigEndian((float)var16Lifetime1);
                var34.writeFloatBigEndian(0.0f);
                var34.writeFloatBigEndian(var20);
                var34.writeFloatBigEndian(var21);
                var34.writeFloatBigEndian((float)var17Lifetime1);
                var34.writeFloatBigEndian((float)(var16Lifetime1 + var14Lifetime1));
                var34.writeFloatBigEndian(0.0f);
                var34.writeFloatBigEndian(var20);
                var34.writeFloatBigEndian(var23);
                var34.writeFloatBigEndian((float)(var17Lifetime1 + var15Lifetime1));
                var34.writeFloatBigEndian((float)(var16Lifetime1 + var14Lifetime1));
                var34.writeFloatBigEndian(0.0f);
                var34.writeFloatBigEndian(var22);
                var34.writeFloatBigEndian(var23);
                var34.writeFloatBigEndian((float)(var17Lifetime1 + var15Lifetime1));
                var34.writeFloatBigEndian((float)var16Lifetime1);
                var34.writeFloatBigEndian(0.0f);
                var34.writeFloatBigEndian(var22);
                var34.writeFloatBigEndian(var21);
              }
              var24++;
            }
            var34.flush();
            if (this.field_h.unlockVertexBuffer((byte) -60)) {
              return;
            }
          }
          var7++;
        }
        return;
    }

    final void drawGlyph(char glyph, int x, int y, int color, boolean shadowPass) {
        this.field_f.prepareUntexturedGeometry(-23608);
        this.field_f.setActiveTextureBinding(this.field_e, -9135);
        if (!this.field_g &&
          !shadowPass) {
          this.field_f.setActiveTextureCombineOperations(Bzip2State.field_C, true, Bzip2State.field_C);
        } else {
          this.field_f.setActiveTextureCombineOperations(Bzip2State.field_C, true, ModulateTextureOperationState.field_a);
          this.field_f.setTextureColorSource((byte) 122, 0, GameKeyHandler.field_a);
          this.field_f.setTextureFactorColor((byte) -74, color);
        }
        AffineTransform3D var6 = this.field_f.getDrawTransform(-108);
        var6.setIntegerTranslation(0, (byte) 106, x, y);
        this.field_f.useDrawModelViewTransform((byte) 57);
        this.field_f.bindVertexStream(1, this.field_h, 0);
        this.field_f.bindVertexLayout(this.field_f.field_Eb, (byte) 75);
        this.field_f.drawPrimitives(true, OpenGlCubeTexture.field_j, 2, glyph * 4);
        if (this.field_g ||
          shadowPass) {
          this.field_f.setTextureColorSource((byte) 118, 0, CipherPacketBuffer.field_p);
        }
    }
}
