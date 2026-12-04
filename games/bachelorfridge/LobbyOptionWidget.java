/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyOptionWidget extends UiComponent {
    private UiComponent field_wb;
    UiComponent field_vb;

    final static void refreshFridgeSurfaceSprites(byte param0) {
        int var1 = 20 % ((-9 - param0) / 54);
        RestoreBaseTileFlags.rebuildFridgeDirtSprites(new Sprite(AdvanceTimedTileStage.field_p, (java.awt.Component) ((Object) TBomberAnimation.field_y)), 6, FridgeDirtLevelState.field_m);
    }

    LobbyOptionWidget(long param0, UiComponent param1, UiComponent param2, UiComponent param3, Sprite param4, String param5) {
        super(param0, param1);
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        try {
          if (param4 != null) {
            this.field_wb = new UiComponent(0L, param2);
            this.field_wb.field_v = param4;
            this.addChildComponent(-1, this.field_wb);
          }
          if (param5 != null) {
            this.field_vb = new UiComponent(0L, param3, param5);
            this.addChildComponent(-1, this.field_vb);
            this.markChildComponentsDirty((byte) 121);
          } else {
            this.markChildComponentsDirty((byte) 121);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_9_0 = var8;
          stackIn_9_1 = new StringBuilder().append("gna.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param5 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static void blitSpriteRegionToRaster(int param0, int param1, int param2, int param3, int param4, int param5, Sprite param6, int param7, int param8) {
        try {
          if (param1 >= -90) {
            LobbyOptionWidget.packRasterColorChannels(11, (byte) 124, -90, -102);
          }
          PacketBuffer.blitTransformedSpriteRegion(0, param6, 0, (byte) -4, 0, param0, param7, 0, param2, 0, param4, SoftwareRasterizer.field_e, param5, param6.field_v, param3, param8, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gna.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    private final void layoutRowContents(boolean param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (param0) {
          var4 = -param1;
          var5 = -param1;
          if (null != this.field_wb) {
            var4 = this.field_wb.measurePreferredWidth(-1);
          }
          if (this.field_vb != null) {
            var5 = this.field_vb.measureContentWidth(-param2 + (-var4 - param2 + this.field_sb - param1), 127);
          }
          var6 = param2 + (param2 + (var4 + param1 + var5));
          if (this.field_sb < var6) {
            var5 = var5 + (this.field_sb - var6);
            var6 = this.field_sb;
          }
          if (1 == this.field_N) {
            param2 = param2 + (-var6 + this.field_sb) / 2;
          }
          if (2 == this.field_N) {
            param2 = param2 + (this.field_sb - var6);
          }
          if (this.field_wb != null) {
            this.field_wb.setBounds(this.field_p, 31407, var4, param2, 0);
            this.field_wb.field_Y = this.field_Y;
          }
          if (null == this.field_vb) {
            return;
          }
          this.field_vb.setBounds(this.field_p, 31407, var5, param1 + param2 + var4, 0);
          this.field_vb.field_Y = this.field_Y;
          if (this.field_wb != null) {
            this.field_vb.field_N = 0;
          } else {
            this.field_vb.field_N = this.field_N;
          }
          return;
        }
        this.field_wb = (UiComponent) null;
        var4Lifetime1 = -param1;
        var5Lifetime1 = -param1;
        if (null != this.field_wb) {
          var4Lifetime1 = this.field_wb.measurePreferredWidth(-1);
        }
        if (this.field_vb != null) {
          var5Lifetime1 = this.field_vb.measureContentWidth(-param2 + (-var4Lifetime1 - param2 + this.field_sb - param1), 127);
        }
        var6Lifetime1 = param2 + (param2 + (var4Lifetime1 + param1 + var5Lifetime1));
        if (this.field_sb < var6Lifetime1) {
          var5Lifetime1 = var5Lifetime1 + (this.field_sb - var6Lifetime1);
          var6Lifetime1 = this.field_sb;
        }
        if (1 == this.field_N) {
          param2 = param2 + (-var6Lifetime1 + this.field_sb) / 2;
        }
        if (2 == this.field_N) {
          param2 = param2 + (this.field_sb - var6Lifetime1);
        }
        if (this.field_wb != null) {
          this.field_wb.setBounds(this.field_p, 31407, var4Lifetime1, param2, 0);
          this.field_wb.field_Y = this.field_Y;
        }
        if (null == this.field_vb) {
          return;
        }
        this.field_vb.setBounds(this.field_p, 31407, var5Lifetime1, param1 + param2 + var4Lifetime1, 0);
        this.field_vb.field_Y = this.field_Y;
        if (this.field_wb != null) {
          this.field_vb.field_N = 0;
        } else {
          this.field_vb.field_N = this.field_N;
        }
    }

    final static void renderMessageLineToSprite(boolean param0, int[] param1, String param2, int param3, boolean param4, int param5) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int[] var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        try {
          TextureOperator.saveSoftwareRasterClipBounds(3685);
          var12 = SoftwareRasterizer.field_e;
          var11 = var12;
          var10 = var11;
          var6 = var10;
          var7 = SoftwareRasterizer.field_i;
          var8 = SoftwareRasterizer.field_c;
          if (null != MouseWheelInput.field_a &&
            FullscreenNoticeType.field_b != null) {
            param5 = param5 - (FullscreenNoticeType.field_b.field_F - FullscreenNoticeType.field_b.field_B);
            var9 = FullscreenNoticeType.field_b.stringWidth(param2) + 10;
            MouseWheelInput.field_a.bindAsRenderTarget();
            if ((1 & var9) == 1) {
              var9++;
            }
            SoftwareRasterizer.clear();
            FullscreenNoticeType.field_b.drawText(param2, 5, 3 + FullscreenNoticeType.field_b.field_u, 0, -1);
            SoftwareRasterizer.setTarget(var12, var7, var8);
            HomingMissileEvent.restoreSavedRasterClipBounds((byte) -111);
            if (param4) {
              LobbyOptionWidget.refreshFridgeSurfaceSprites((byte) -62);
            }
            if (param0) {
              PlaceCreatureEffect.blendSpriteEdgesIntoRaster((byte) -63, var9, ArchiveLoadingStep.field_c, param1, param3, param5, MouseWheelInput.field_a);
              return;
            }
            NumericDateInputWidget.drawGradientThroughSpriteMask(var9, param3, 0, MouseWheelInput.field_a, param5, param1);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_15_0 = var6_ref;
          stackIn_15_1 = new StringBuilder().append("gna.CA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final int measureRowWidth(int param0, int param1, int param2) {
        int var4 = -param1;
        int var5 = -param1;
        if (param0 > 117) {
          if (this.field_wb != null) {
            var4 = this.field_wb.measurePreferredWidth(-1);
          }
          if (null != this.field_vb) {
            var5 = this.field_vb.measurePreferredWidth(-1);
          }
          return var5 + (var4 + param2 + (param1 + param2));
        }
        LobbyOptionWidget.refreshFridgeSurfaceSprites((byte) 127);
        if (this.field_wb != null) {
          var4 = this.field_wb.measurePreferredWidth(-1);
        }
        if (null != this.field_vb) {
          var5 = this.field_vb.measurePreferredWidth(-1);
        }
        return var5 + (var4 + param2 + (param1 + param2));
    }

    final void layoutOptionRow(int param0, int param1, int param2, int param3, int param4, byte param5, int param6) {
        this.setBounds(param2, 31407, param0, param3, param6);
        int var8 = -127 / ((param5 + 43) / 32);
        this.layoutRowContents(true, param4, param1);
    }

    final static int reverseLowBits(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = BachelorFridge.field_y;
        try {
          if (param0 != 255) {
            stackIn_3_0 = 109;
            return stackIn_3_0;
          }
          var3_int = 0;
          while (0 < param1) {
            var3_int = var3_int << 1 | param2 & 1;
            param1--;
            param2 = param2 >>> 1;
          }
          stackIn_8_0 = var3_int;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "gna.EA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static int packRasterColorChannels(int param0, byte param1, int param2, int param3) {
        int var4 = 23 / ((18 - param1) / 44);
        return param0 << 16 & 16766326 | (1409286399 & param3) << 8 | 255 & param2;
    }

    static {
    }
}
