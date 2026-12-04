/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlRenderSprite extends RenderSprite {
    private int field_k;
    private int field_a;
    private int field_b;
    OpenGlSpriteTexture field_j;
    private OpenGlRenderer field_g;
    private OpenGlSpriteTexture field_f;
    private boolean field_e;
    private int field_c;
    private int field_d;
    static PrimitiveTopology field_h;
    static int[] field_l;
    static int rendererSpaceExpansionQ8;

    final void drawBlended(int x, int y, int blendMode, int argb, int param4) {
        this.field_j.setLinearFiltering(false, -128);
        this.field_g.prepareOpenGlSpriteDrawing(1025208104);
        this.field_g.setOpenGlBlendMode((byte) -113, param4);
        jaggl.OpenGL.glColor4ub((byte)(argb >> 16), (byte)(argb >> 8), (byte)argb, (byte)(argb >> 24));
        x = x + this.field_c;
        y = y + this.field_a;
        if (this.field_f != null) {
          this.configureSpriteMaskTextureUnit(false, blendMode);
          this.field_f.setLinearFiltering(false, -128);
          jaggl.OpenGL.glBegin(7);
          jaggl.OpenGL.glMultiTexCoord2f(33985, 0.0f, this.field_j.field_p);
          jaggl.OpenGL.glTexCoord2f(0.0f, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(x, y);
          jaggl.OpenGL.glMultiTexCoord2f(33985, 0.0f, 0.0f);
          jaggl.OpenGL.glTexCoord2f(0.0f, 0.0f);
          jaggl.OpenGL.glVertex2i(x, this.field_j.field_o + y);
          jaggl.OpenGL.glMultiTexCoord2f(33985, this.field_j.field_r, 0.0f);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, 0.0f);
          jaggl.OpenGL.glVertex2i(this.field_j.field_q + x, this.field_j.field_o + y);
          jaggl.OpenGL.glMultiTexCoord2f(33985, this.field_j.field_r, this.field_j.field_p);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(this.field_j.field_q + x, y);
          jaggl.OpenGL.glEnd();
          this.restoreSpriteMaskTextureUnit(118);
        } else {
          this.field_g.bindTextureOnActiveStage(this.field_j, 1);
          this.field_g.setOpenGlTextureCombineMode(blendMode, (byte) -39);
          jaggl.OpenGL.glBegin(7);
          jaggl.OpenGL.glTexCoord2f(0.0f, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(x, y);
          jaggl.OpenGL.glTexCoord2f(0.0f, 0.0f);
          jaggl.OpenGL.glVertex2i(x, y + this.field_j.field_o);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, 0.0f);
          jaggl.OpenGL.glVertex2i(x + this.field_j.field_q, y + this.field_j.field_o);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(x + this.field_j.field_q, y);
          jaggl.OpenGL.glEnd();
        }
    }

    final int getFullHeight() {
        return this.field_b + (this.field_j.field_o + this.field_a);
    }

    final void setSpriteInsets(int param0, int param1, int param2, int param3) {
        this.field_d = param2;
        this.field_a = param1;
        this.field_c = param0;
        this.field_b = param3;
        boolean stackIn_7_1 = (this.field_c != 0) || (this.field_a != 0) || (this.field_d != 0) || (this.field_b != 0);
        this.field_e = stackIn_7_1;
    }

    final void drawAffine(float param0, float param1, float param2, float param3, float param4, float param5, int param6, int param7, int param8, int param9) {
        if (this.field_e) {
          float var11 = (float)this.getFullWidth();
          float var12 = (float)this.getFullHeight();
          float var13 = (param2 - param0) / var11;
          float var14 = (param3 - param1) / var11;
          float var15 = (-param0 + param4) / var12;
          float var16 = (param5 - param1) / var12;
          float var17 = var15 * (float)this.field_a;
          float var18 = (float)this.field_a * var16;
          float var19 = (float)this.field_c * var13;
          float var20 = (float)this.field_c * var14;
          float var21 = (float)this.field_d * -var13;
          float var22 = -var14 * (float)this.field_d;
          float var23 = -var15 * (float)this.field_b;
          param0 = var17 + (param0 + var19);
          param2 = param2 + var21 + var17;
          param4 = var23 + (var19 + param4);
          float var24 = -var16 * (float)this.field_b;
          param3 = var18 + (var22 + param3);
          param1 = var18 + (param1 + var20);
          param5 = var24 + (var20 + param5);
        }
        float var11Lifetime1 = param4 + (-param0 + param2);
        this.field_j.setLinearFiltering((1 & param9) != 0 ? true : false, -128);
        float var12Lifetime1 = param3 + (-param1 + param5);
        this.field_g.prepareOpenGlSpriteDrawing(1025208104);
        this.field_g.bindTextureOnActiveStage(this.field_j, 1);
        this.field_g.setOpenGlBlendMode((byte) -126, param8);
        this.field_g.setOpenGlTextureCombineMode(param6, (byte) -39);
        jaggl.OpenGL.glColor4ub((byte)(param7 >> 16), (byte)(param7 >> 8), (byte)param7, (byte)(param7 >> 24));
        jaggl.OpenGL.glBegin(7);
        jaggl.OpenGL.glTexCoord2f(0.0f, this.field_j.field_p);
        jaggl.OpenGL.glVertex2f(param0, param1);
        jaggl.OpenGL.glTexCoord2f(0.0f, 0.0f);
        jaggl.OpenGL.glVertex2f(param4, param5);
        jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, 0.0f);
        jaggl.OpenGL.glVertex2f(var11Lifetime1, var12Lifetime1);
        jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, this.field_j.field_p);
        jaggl.OpenGL.glVertex2f(param2, param3);
        jaggl.OpenGL.glEnd();
    }

    final static void setTargetFrameRate(int param0, int param1) {
        if (param1 > -87) {
          field_l = (int[]) null;
        }
        AccountResultAndClientResetState.field_b = 1000000000L / (long)param0;
    }

    private final void restoreSpriteMaskTextureUnit(int param0) {
        this.field_g.selectOpenGlTextureUnit(false, 1);
        this.field_g.bindTextureOnActiveStage((FixedFunctionOpenGlTexture) null, 1);
        this.field_g.setTextureCombineOperations(8448, -26625, 8448);
        if (param0 < 82) {
          OpenGlRenderSprite.setTargetFrameRate(47, -9);
        }
        this.field_g.setOpenGlColorCombineArgument(34168, 768, 34176, 1);
        this.field_g.setOpenGlAlphaCombineArgument(770, 5890, 0, (byte) 113);
        this.field_g.selectOpenGlTextureUnit(false, 0);
        this.field_g.setOpenGlColorCombineArgument(34168, 768, 34176, 1);
    }

    private final void configureSpriteMaskTextureUnit(boolean param0, int param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        this.field_g.selectOpenGlTextureUnit(param0, 1);
        this.field_g.bindTextureOnActiveStage(this.field_j, 1);
        this.field_g.setTextureCombineOperations(this.field_g.getOpenGlTextureCombineOperation(true, param1), -26625, 7681);
        this.field_g.setOpenGlColorCombineArgument(34167, 768, 34176, 1);
        this.field_g.setOpenGlAlphaCombineArgument(770, 34168, 0, (byte) 103);
        this.field_g.selectOpenGlTextureUnit(false, 0);
        this.field_g.bindTextureOnActiveStage(this.field_f, 1);
        this.field_g.setTextureCombineOperations(34479, -26625, 7681);
        this.field_g.setOpenGlColorCombineArgument(34166, 768, 34176, 1);
        if (this.field_k == 0) {
          this.field_g.setTextureEnvironmentRgba(0.5f, 0.5f, 1.0f, 0.0f, (byte) 35);
        } else if (this.field_k == 1) {
          this.field_g.setTextureEnvironmentRgba(0.5f, 1.0f, 0.5f, 0.0f, (byte) 35);
        } else if (2 == this.field_k) {
          this.field_g.setTextureEnvironmentRgba(1.0f, 0.5f, 0.5f, 0.0f, (byte) 35);
        } else if (3 == this.field_k) {
          this.field_g.setTextureEnvironmentRgba(128.5f, 128.5f, 128.5f, 0.0f, (byte) 35);
        }
    }

    final void copyFramebufferToSpriteTexture(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (!this.field_g.field_eb) {
          this.field_j.copyFramebufferRegionIntoTexture(param3, param1, param2, param6, param4, param0, 83);
        } else {
          int[] var14 = this.field_g.readFramebufferPixels(param1, param6, (byte) -78, param0, param3);
          int[] var12 = var14;
          int[] var11 = var12;
          int[] var15 = var11;
          if (var11 != null) {
            for (int var9 = 0; var9 < var14.length; var9++) {
              var11[var9] = TextFieldValidator.bitwiseOr(var14[var9], -16777216);
            }
            this.uploadSpritePixels(var15, param2, 0, param0, param0, param4, param6, 0);
          }
        }
        if (param5 != -14164) {
          this.drawBlended(46, 40, 8, -47, 93);
        }
    }

    final int getWidth() {
        return this.field_j.field_q;
    }

    final void drawScaled(int x, int y, int destinationWidth, int destinationHeight, int param4, int param5, int param6, int param7) {
        int var15 = AceOfSkies.obfuscationControl ? 1 : 0;
        OpenGlSpriteTexture stackIn_2_0 = this.field_j;
        boolean stackIn_3_1 = ((param7 & 1) == 0) ? false : true;
        ((OpenGlSpriteTexture) (Object) stackIn_2_0).setLinearFiltering(stackIn_3_1, -128);
        this.field_g.prepareOpenGlSpriteDrawing(1025208104);
        this.field_g.setOpenGlBlendMode((byte) -97, param6);
        jaggl.OpenGL.glColor4ub((byte)(param5 >> 16), (byte)(param5 >> 8), (byte)param5, (byte)(param5 >> 24));
        if (this.field_e) {
          float var9 = (float)destinationWidth / (float)this.getFullWidth();
          float var10 = (float)destinationHeight / (float)this.getFullHeight();
          float var11 = (float)this.field_c * var9 + (float)x;
          float var12 = (float)y + var10 * (float)this.field_a;
          float var13 = var11 + (float)this.field_j.field_q * var9;
          float var14 = (float)this.field_j.field_o * var10 + var12;
          if (null != this.field_f) {
            this.configureSpriteMaskTextureUnit(false, param4);
            this.field_f.setLinearFiltering(true, -128);
            jaggl.OpenGL.glBegin(7);
            jaggl.OpenGL.glMultiTexCoord2f(33985, 0.0f, this.field_j.field_p);
            jaggl.OpenGL.glTexCoord2f(0.0f, this.field_j.field_p);
            jaggl.OpenGL.glVertex2f(var11, var12);
            jaggl.OpenGL.glMultiTexCoord2f(33985, 0.0f, 0.0f);
            jaggl.OpenGL.glTexCoord2f(0.0f, 0.0f);
            jaggl.OpenGL.glVertex2f(var11, var14);
            jaggl.OpenGL.glMultiTexCoord2f(33985, this.field_j.field_r, 0.0f);
            jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, 0.0f);
            jaggl.OpenGL.glVertex2f(var13, var14);
            jaggl.OpenGL.glMultiTexCoord2f(33985, this.field_j.field_r, this.field_j.field_p);
            jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, this.field_j.field_p);
            jaggl.OpenGL.glVertex2f(var13, var12);
            jaggl.OpenGL.glEnd();
            this.restoreSpriteMaskTextureUnit(85);
          } else {
            this.field_g.bindTextureOnActiveStage(this.field_j, 1);
            this.field_g.setOpenGlTextureCombineMode(param4, (byte) -39);
            jaggl.OpenGL.glBegin(7);
            jaggl.OpenGL.glTexCoord2f(0.0f, this.field_j.field_p);
            jaggl.OpenGL.glVertex2f(var11, var12);
            jaggl.OpenGL.glTexCoord2f(0.0f, 0.0f);
            jaggl.OpenGL.glVertex2f(var11, var14);
            jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, 0.0f);
            jaggl.OpenGL.glVertex2f(var13, var14);
            jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, this.field_j.field_p);
            jaggl.OpenGL.glVertex2f(var13, var12);
            jaggl.OpenGL.glEnd();
          }
        } else if (null == this.field_f) {
          this.field_g.bindTextureOnActiveStage(this.field_j, 1);
          this.field_g.setOpenGlTextureCombineMode(param4, (byte) -39);
          jaggl.OpenGL.glBegin(7);
          jaggl.OpenGL.glTexCoord2f(0.0f, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(x, y);
          jaggl.OpenGL.glTexCoord2f(0.0f, 0.0f);
          jaggl.OpenGL.glVertex2i(x, y + destinationHeight);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, 0.0f);
          jaggl.OpenGL.glVertex2i(x + destinationWidth, destinationHeight + y);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(destinationWidth + x, y);
          jaggl.OpenGL.glEnd();
        } else {
          this.configureSpriteMaskTextureUnit(false, param4);
          this.field_f.setLinearFiltering(true, -128);
          jaggl.OpenGL.glBegin(7);
          jaggl.OpenGL.glMultiTexCoord2f(33985, 0.0f, this.field_j.field_p);
          jaggl.OpenGL.glTexCoord2f(0.0f, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(x, y);
          jaggl.OpenGL.glMultiTexCoord2f(33985, 0.0f, 0.0f);
          jaggl.OpenGL.glTexCoord2f(0.0f, 0.0f);
          jaggl.OpenGL.glVertex2i(x, y + destinationHeight);
          jaggl.OpenGL.glMultiTexCoord2f(33985, this.field_j.field_r, 0.0f);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, 0.0f);
          jaggl.OpenGL.glVertex2i(destinationWidth + x, y + destinationHeight);
          jaggl.OpenGL.glMultiTexCoord2f(33985, this.field_j.field_r, this.field_j.field_p);
          jaggl.OpenGL.glTexCoord2f(this.field_j.field_r, this.field_j.field_p);
          jaggl.OpenGL.glVertex2i(x + destinationWidth, y);
          jaggl.OpenGL.glEnd();
          this.restoreSpriteMaskTextureUnit(123);
        }
    }

    final int getHeight() {
        return this.field_j.field_o;
    }

    public static void clearOpenGlSpriteSharedAssets(int param0) {
        if (param0 > -127) {
          int[] var2 = (int[]) null;
          OpenGlRenderSprite.fillHalfBlendedTriangleScanlines(124, 122, 112, -109, 59, (int[]) null, 37, -107, -100);
        }
        field_l = null;
        field_h = null;
    }

    final int getFullWidth() {
        return this.field_c + (this.field_j.field_q + this.field_d);
    }

    private final void uploadSpritePixels(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_j.uploadTextureInts(param3, param1, param6, true, param5, param0, param7, (byte) 0, param4);
          if (param2 != 0) {
            this.drawAffine(-1.3366332054138184f, -0.0905967578291893f, 1.239539384841919f, -0.2479313760995865f, 0.13926813006401062f, -0.1986529529094696f, -78, 35, 110, -22);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "tm.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static void fillHalfBlendedTriangleScanlines(int param0, int param1, int param2, int param3, int param4, int[] param5, int param6, int param7, int param8) {
        String stackIn_75_2 = null;
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        boolean var13 = false;
        int var15 = 0;
        int var19 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param1 >= 0 &&
            TriangleRasterViewport.field_f > param6) {
            if (param4 < 0 &&
              param0 < 0 &&
              param2 < 0) {
              return;
            }
            if (TriangleRasterViewport.field_b <= param4 &&
              TriangleRasterViewport.field_b <= param0 &&
              param2 >= TriangleRasterViewport.field_b) {
              return;
            }
            if (param3 != 14250) {
              field_h = (PrimitiveTopology) null;
            }
            int var14 = -param6 + param1;
            if (param7 == param6) {
              if (param6 != param1) {
                var15 = -param7 + param1;
                if (param4 < param0) {
                  var11 = (-param4 + param2 << 16) / var14;
                  var9_int = param4 << 16;
                  var10 = param0 << 16;
                  var12 = (param2 - param0 << 16) / var15;
                } else {
                  var12 = (param2 - param4 << 16) / var14;
                  var9_int = param0 << 16;
                  var10 = param4 << 16;
                  var11 = (param2 - param0 << 16) / var15;
                }
              } else {
                var11 = 0;
                var12 = 0;
                var10 = param0 << 16;
                var9_int = param4 << 16;
              }
              if (param6 < 0) {
                param6 = Math.min(-param6, -param6 + param7);
                var10 = var10 + param6 * var12;
                var9_int = var9_int + param6 * var11;
                param6 = 0;
              }
              var13 = false;
            } else {
              var10 = param4 << 16;
              var9_int = param4 << 16;
              var15 = -param6 + param7;
              var12 = (-param4 + param2 << 16) / var14;
              var11 = (param0 - param4 << 16) / var15;
              if (var11 < var12) {
                var13 = false;
              } else {
                var13 = true;
                int var16 = var11;
                var11 = var12;
                var12 = var16;
              }
              boolean decompiledFrameRemainder0 = true;
              if (param6 < 0) {
                if (0 > param7) {
                  param6 = -param6 + param7;
                  var10 = var10 + var12 * param6;
                  var9_int = var9_int + var11 * param6;
                  param6 = param7;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  param6 = -param6;
                  var9_int = var9_int + param6 * var11;
                  var10 = var10 + param6 * var12;
                  param6 = 0;
                }
              }
              if (decompiledFrameRemainder0) {
                int var16Lifetime2 = TriangleRasterViewport.field_i[param6];
                while (param6 < param7) {
                  int var17 = var9_int >> 16;
                  if (TriangleRasterViewport.field_b > var17) {
                    int var18 = -(var9_int >> 16) + (var10 >> 16);
                    if (var18 != 0) {
                      if (var18 + var17 >= TriangleRasterViewport.field_b) {
                        var18 = -1 + (TriangleRasterViewport.field_b - var17);
                      }
                      if (var17 >= 0) {
                        ClientUpdateNoticeState.blendHalfOpacityRasterSpan(var18, (byte) -96, param5, param8, var17 + var16Lifetime2);
                      } else {
                        ClientUpdateNoticeState.blendHalfOpacityRasterSpan(var18 + var17, (byte) -96, param5, param8, var16Lifetime2);
                      }
                    } else if (var17 >= 0 &&
                      TriangleRasterViewport.field_b > var17) {
                      ClientUpdateNoticeState.blendHalfOpacityRasterSpan(var18, (byte) -96, param5, param8, var17 + var16Lifetime2);
                    }
                  }
                  param6++;
                  if (TriangleRasterViewport.field_f <= param6) {
                    return;
                  }
                  var9_int = var9_int + var11;
                  var10 = var10 + var12;
                  var16Lifetime2 = var16Lifetime2 + SoftwareRasterizer.stride;
                }
              }
              int var16Lifetime3 = param1 - param7;
              if (var16Lifetime3 == 0) {
                var12 = 0;
                var11 = 0;
              } else {
                int var17Lifetime2 = param2 << 16;
                if (!var13) {
                  var9_int = param0 << 16;
                } else {
                  var10 = param0 << 16;
                }
                var12 = (-var10 + var17Lifetime2) / var16Lifetime3;
                var11 = (-var9_int + var17Lifetime2) / var16Lifetime3;
              }
            }
            if (0 > param6) {
              param6 = -param6;
              var10 = var10 + var12 * param6;
              var9_int = var9_int + var11 * param6;
              param6 = 0;
            }
            int var15Lifetime1 = TriangleRasterViewport.field_i[param6];
            while (param1 > param6) {
              int var16Lifetime1 = var9_int >> 16;
              if (var16Lifetime1 < TriangleRasterViewport.field_b) {
                int var17Lifetime1 = -(var9_int >> 16) + (var10 >> 16);
                if (var17Lifetime1 != 0) {
                  if (var16Lifetime1 + var17Lifetime1 >= TriangleRasterViewport.field_b) {
                    var17Lifetime1 = -1 + (-var16Lifetime1 + TriangleRasterViewport.field_b);
                  }
                  if (var16Lifetime1 >= 0) {
                    ClientUpdateNoticeState.blendHalfOpacityRasterSpan(var17Lifetime1, (byte) -96, param5, param8, var16Lifetime1 + var15Lifetime1);
                  } else {
                    ClientUpdateNoticeState.blendHalfOpacityRasterSpan(var17Lifetime1 + var16Lifetime1, (byte) -96, param5, param8, var15Lifetime1);
                  }
                } else if (var16Lifetime1 >= 0 &&
                  TriangleRasterViewport.field_b > var16Lifetime1) {
                  ClientUpdateNoticeState.blendHalfOpacityRasterSpan(var17Lifetime1, (byte) -96, param5, param8, var16Lifetime1 + var15Lifetime1);
                }
              }
              param6++;
              if (TriangleRasterViewport.field_f <= param6) {
                return;
              }
              var10 = var10 + var12;
              var15Lifetime1 = var15Lifetime1 + SoftwareRasterizer.stride;
              var9_int = var9_int + var11;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var9 = decompiledCaughtException;
          RuntimeException stackIn_74_0 = var9;
          StringBuilder stackIn_74_1 = new StringBuilder().append("tm.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_74_0), ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    OpenGlRenderSprite(OpenGlRenderer param0, int param1, int param2, int[] param3, int param4, int param5) {
        this.field_k = 0;
        this.field_b = 0;
        this.field_d = 0;
        this.field_c = 0;
        this.field_a = 0;
        this.field_e = false;
        try {
          this.field_g = param0;
          this.field_j = DequeWidgetContainer.createIntSpriteTexture(param0, -126, false, param3, param4, param5, param1, param2);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "tm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    static {
        field_h = new PrimitiveTopology();
        field_l = new int[8192];
        rendererSpaceExpansionQ8 = 0;
    }
}
