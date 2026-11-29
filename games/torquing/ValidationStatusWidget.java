/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    private int field_H;
    private FieldValidator field_I;
    private Sprite field_G;
    static IndexedSprite[] field_L;
    private String field_J;
    static String field_K;

    final void updatePointer(int param0, UiWidget param1, int param2, int param3) {
        try {
          this.field_H = this.field_H + 1;
          int var5_int = 44 / ((-28 - param0) / 43);
          super.updatePointer(-88, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "bj.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        MeshVertexCapacitySupport var6;
        int var9;
        int var10;
        int var13;
        UiWidget var14;
        String var18;
        Object var19;
        Sprite var20;
        Sprite var21;
        Object var26;
        Object var31;
        TextWidgetRenderer var35;
        int var11;
        int var12;
        Sprite var17;
        Sprite var22;
        String var25;
        Sprite var27;
        Sprite var28;
        Sprite var29;
        String var30;
        Sprite var32;
        Sprite var33;
        Sprite var34;
        TextWidgetRenderer var36;
        TextWidgetRenderer var37;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var9Lifetime2;
        int var10Lifetime2;
        int var11Lifetime2;
        int var12Lifetime2;
        MeshVertexCapacitySupport var6Lifetime1;
        Sprite var17Lifetime1;
        var19 = null;
        var26 = null;
        var31 = null;
        var13 = Torquing.field_u;
        if (param1 > -7) {
          var14 = (UiWidget) null;
          this.updatePointer(-111, (UiWidget) null, -90, 97);
        }
        var6 = this.field_I.getValidationStatus((byte) -88);
        if (IntrusiveNode.field_a != var6 &&
          IsaacCipher.field_h != var6) {
          var25 = this.field_I.getValidationMessage(126);
          if (var25 == null) {
            var30 = this.field_J;
            if (!var30.equals(this.text)) {
              this.text = var30;
              this.rebuildHotspotBounds((byte) -36);
            }
            super.drawWidget(param0, (byte) -63, param2, param3);
            var6 = this.field_I.getValidationStatus((byte) -84);
            var37 = (TextWidgetRenderer) ((Object) this.renderer);
            var9 = this.x + param3;
            var10 = var37.getTextOriginY((UiWidget) (this), param2, -101) + (var37.getTextLayout((byte) 116, (UiWidget) (this)).getLayoutHeight(false) >> 1);
            if (var6 != IntrusiveNode.field_a &&
              var6 != IsaacCipher.field_h) {
              if (var6 == VerticalCoordinateTextureOperation.field_u) {
                var33 = AlternateUsernameLoginCredentials.field_h[2];
                var33.drawAdditive(var9, -(var33.field_t >> 1) + var10, 256);
                return;
              }
              if (var6 != VerticalCoordinateTextureOperation.field_s) {
                return;
              }
              var32 = AlternateUsernameLoginCredentials.field_h[1];
              var32.drawAdditive(var9, -(var32.field_t >> 1) + var10, 256);
              return;
            }
            var34 = AlternateUsernameLoginCredentials.field_h[0];
            var11 = var34.field_w << 1;
            var12 = var34.field_u << 1;
            if (this.field_G == null) {
              this.field_G = new Sprite(var11, var12);
              GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
            } else {
              if (var11 > this.field_G.field_s) {
                this.field_G = new Sprite(var11, var12);
                GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
              } else {
                if (var12 > this.field_G.field_t) {
                  this.field_G = new Sprite(var11, var12);
                  GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
                } else {
                  GzipDecompressor.pushSpriteRasterTarget((byte) 31, this.field_G);
                  SoftwareRasterizer.clearRaster();
                }
              }
            }
            var34.drawRotatedAbout(112, 144, var34.field_w << 4, var34.field_u << 4, -this.field_H << 10, 4096);
            RasterStateSupport.popRasterState(126);
            this.field_G.drawAdditive(var9 - (var34.field_w >> 1), var10 - var34.field_u, 256);
            return;
          }
          if (!var25.equals(this.text)) {
            this.text = var25;
            this.rebuildHotspotBounds((byte) -36);
          }
          super.drawWidget(param0, (byte) -63, param2, param3);
          var6 = this.field_I.getValidationStatus((byte) -84);
          var36 = (TextWidgetRenderer) ((Object) this.renderer);
          var9Lifetime2 = this.x + param3;
          var10Lifetime2 = var36.getTextOriginY((UiWidget) (this), param2, -101) + (var36.getTextLayout((byte) 116, (UiWidget) (this)).getLayoutHeight(false) >> 1);
          if (var6 != IntrusiveNode.field_a &&
            var6 != IsaacCipher.field_h) {
            if (var6 == VerticalCoordinateTextureOperation.field_u) {
              var28 = AlternateUsernameLoginCredentials.field_h[2];
              var28.drawAdditive(var9Lifetime2, -(var28.field_t >> 1) + var10Lifetime2, 256);
              return;
            }
            if (var6 != VerticalCoordinateTextureOperation.field_s) {
              return;
            }
            var27 = AlternateUsernameLoginCredentials.field_h[1];
            var27.drawAdditive(var9Lifetime2, -(var27.field_t >> 1) + var10Lifetime2, 256);
            return;
          }
          var29 = AlternateUsernameLoginCredentials.field_h[0];
          var17 = var29;
          var11Lifetime2 = var29.field_w << 1;
          var12Lifetime2 = var29.field_u << 1;
          if (this.field_G == null) {
            this.field_G = new Sprite(var11Lifetime2, var12Lifetime2);
            GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
          } else {
            if (var11Lifetime2 > this.field_G.field_s) {
              this.field_G = new Sprite(var11Lifetime2, var12Lifetime2);
              GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
            } else {
              if (var12Lifetime2 <= this.field_G.field_t) {
                GzipDecompressor.pushSpriteRasterTarget((byte) 31, this.field_G);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_G = new Sprite(var11Lifetime2, var12Lifetime2);
                GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
              }
            }
          }
          var29.drawRotatedAbout(112, 144, var29.field_w << 4, var29.field_u << 4, -this.field_H << 10, 4096);
          RasterStateSupport.popRasterState(126);
          this.field_G.drawAdditive(var9Lifetime2 - (var29.field_w >> 1), var10Lifetime2 - var29.field_u, 256);
          return;
        }
        var18 = RandomBlockTextureOperation.field_C;
        if (!var18.equals(this.text)) {
          this.text = var18;
          this.rebuildHotspotBounds((byte) -36);
        }
        super.drawWidget(param0, (byte) -63, param2, param3);
        var6Lifetime1 = this.field_I.getValidationStatus((byte) -84);
        var35 = (TextWidgetRenderer) ((Object) this.renderer);
        var9Lifetime1 = this.x + param3;
        var10Lifetime1 = var35.getTextOriginY((UiWidget) (this), param2, -101) + (var35.getTextLayout((byte) 116, (UiWidget) (this)).getLayoutHeight(false) >> 1);
        if (var6Lifetime1 != IntrusiveNode.field_a &&
          var6Lifetime1 != IsaacCipher.field_h) {
          if (var6Lifetime1 == VerticalCoordinateTextureOperation.field_u) {
            var21 = AlternateUsernameLoginCredentials.field_h[2];
            var21.drawAdditive(var9Lifetime1, -(var21.field_t >> 1) + var10Lifetime1, 256);
          } else {
            if (var6Lifetime1 != VerticalCoordinateTextureOperation.field_s) {
              return;
            }
            var20 = AlternateUsernameLoginCredentials.field_h[1];
            var20.drawAdditive(var9Lifetime1, -(var20.field_t >> 1) + var10Lifetime1, 256);
          }
          return;
        }
        var22 = AlternateUsernameLoginCredentials.field_h[0];
        var17Lifetime1 = var22;
        var11Lifetime1 = var22.field_w << 1;
        var12Lifetime1 = var22.field_u << 1;
        if (this.field_G == null) {
          this.field_G = new Sprite(var11Lifetime1, var12Lifetime1);
          GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
        } else {
          if (var11Lifetime1 > this.field_G.field_s) {
            this.field_G = new Sprite(var11Lifetime1, var12Lifetime1);
            GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
          } else {
            if (var12Lifetime1 <= this.field_G.field_t) {
              GzipDecompressor.pushSpriteRasterTarget((byte) 31, this.field_G);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_G = new Sprite(var11Lifetime1, var12Lifetime1);
              GzipDecompressor.pushSpriteRasterTarget((byte) 97, this.field_G);
            }
          }
        }
        var22.drawRotatedAbout(112, 144, var22.field_w << 4, var22.field_u << 4, -this.field_H << 10, 4096);
        RasterStateSupport.popRasterState(126);
        this.field_G.drawAdditive(var9Lifetime1 - (var22.field_w >> 1), var10Lifetime1 - var22.field_u, 256);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -37) {
          ValidationStatusWidget.clearStaticReferences((byte) 58);
          field_L = null;
          field_K = null;
          return;
        }
        field_L = null;
        field_K = null;
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, BufferedSocket.getDefaultTextWidgetRenderer(true));
        try {
          this.field_J = param1;
          this.field_I = param0;
          this.setBounds((byte) 125, param2, param3, param5, param4);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "bj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final String getTooltipText(int param0) {
        if (param0 == 0) {
          return null;
        }
        UiWidget var3 = (UiWidget) null;
        this.updatePointer(102, (UiWidget) null, -69, -47);
        return null;
    }

    final boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            this.drawWidget(94, (byte) 61, 68, 60);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("bj.JA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_K = "Confirm Password: ";
    }
}
