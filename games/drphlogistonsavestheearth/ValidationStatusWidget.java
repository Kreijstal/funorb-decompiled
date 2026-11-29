/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    private int field_X;
    private FieldValidator field_V;
    static int field_W;
    private RgbSprite field_Z;
    static volatile boolean field_U;
    static String field_K;
    private String field_Y;

    public static void resetStaticState(int param0) {
        field_K = null;
        if (param0 > -45) {
          field_W = 31;
        }
    }

    final String getTooltipText(int param0) {
        if (param0 <= -39) {
          return null;
        }
        field_W = 81;
        return null;
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, IndexedSpriteState.getDefaultLabelPainter(2147483647));
        try {
          this.field_V = param0;
          this.field_Y = param1;
          this.setBounds(param3, param5, param2, 16535, param4);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ci.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        this.field_X = this.field_X + 1;
        if (param3 > -127) {
          return;
        }
        try {
          super.updatePointer(param0, param1, param2, (byte) -128);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ci.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        TextValidationStatus var6;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        RgbSprite var16;
        String var17;
        Object var18;
        RgbSprite var19;
        RgbSprite var20;
        RgbSprite var21;
        String var22;
        Object var23;
        RgbSprite var24;
        RgbSprite var25;
        RgbSprite var26;
        String var27;
        Object var28;
        RgbSprite var29;
        RgbSprite var30;
        RgbSprite var31;
        String var32;
        Object var33;
        RgbSprite var34;
        RgbSprite var35;
        RgbSprite var36;
        TextWidgetRenderer var38;
        TextWidgetRenderer var39;
        TextWidgetRenderer var40;
        TextWidgetRenderer var41;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        TextValidationStatus var6Lifetime1;
        TextValidationStatus var6Lifetime2;
        var18 = null;
        var23 = null;
        var28 = null;
        var33 = null;
        var13 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var6 = this.field_V.getValidationStatus(-12317);
        if (var6 == QuickChatPhrase.field_A) {
          var17 = MidiPcmStream.field_T;
          if (!var17.equals(this.field_p)) {
            this.field_p = var17;
            this.rebuildHotspotBounds(126);
          }
          super.drawWidget(param0, param1, param2, param3);
          var6 = this.field_V.getValidationStatus(-12317);
          var38 = (TextWidgetRenderer) ((Object) this.field_l);
          var9 = param0 + this.field_o;
          var10 = var38.getTextOriginY((UiWidget) (this), param3, (byte) -121) + (var38.getTextLayout((UiWidget) (this), true).getLayoutHeight(20111) >> 1);
          if (QuickChatPhrase.field_A != var6 &&
            var6 != RadialSelectorWidget.field_P) {
            if (var6 == LoginCredentials.field_b) {
              var20 = MutableModelMesh.field_n[2];
              var20.drawAdditive(var9, var10 - (var20.field_w >> 1), 256);
              return;
            }
            if (ArchiveContainerDecoder.field_e != var6) {
              return;
            }
            var19 = MutableModelMesh.field_n[1];
            var19.drawAdditive(var9, var10 - (var19.field_w >> 1), 256);
            return;
          }
          var21 = MutableModelMesh.field_n[0];
          var11 = var21.field_z << 1;
          var12 = var21.field_C << 1;
          if (null == this.field_Z) {
            this.field_Z = new RgbSprite(var11, var12);
            MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
          } else {
            if (this.field_Z.field_y < var11) {
              this.field_Z = new RgbSprite(var11, var12);
              MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
            } else {
              if (this.field_Z.field_w < var12) {
                this.field_Z = new RgbSprite(var11, var12);
                MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
              } else {
                MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 83);
                SoftwareRasterizer.clearRaster();
              }
            }
          }
          var21.drawRotatedAboutBilinear(112, 144, var21.field_z << 4, var21.field_C << 4, -this.field_X << 10, 4096);
          SocketArchiveNetworkClient.popRasterState((byte) -94);
          this.field_Z.drawAdditive(-(var21.field_z >> 1) + var9, -var21.field_C + var10, 256);
          return;
        }
        if (RadialSelectorWidget.field_P == var6) {
          var22 = MidiPcmStream.field_T;
          if (!var22.equals(this.field_p)) {
            this.field_p = var22;
            this.rebuildHotspotBounds(126);
          }
          super.drawWidget(param0, param1, param2, param3);
          var6 = this.field_V.getValidationStatus(-12317);
          var39 = (TextWidgetRenderer) ((Object) this.field_l);
          var9Lifetime1 = param0 + this.field_o;
          var10Lifetime1 = var39.getTextOriginY((UiWidget) (this), param3, (byte) -121) + (var39.getTextLayout((UiWidget) (this), true).getLayoutHeight(20111) >> 1);
          if (QuickChatPhrase.field_A != var6 &&
            var6 != RadialSelectorWidget.field_P) {
            if (var6 == LoginCredentials.field_b) {
              var25 = MutableModelMesh.field_n[2];
              var25.drawAdditive(var9Lifetime1, var10Lifetime1 - (var25.field_w >> 1), 256);
              return;
            }
            if (ArchiveContainerDecoder.field_e != var6) {
              return;
            }
            var24 = MutableModelMesh.field_n[1];
            var24.drawAdditive(var9Lifetime1, var10Lifetime1 - (var24.field_w >> 1), 256);
            return;
          }
          var26 = MutableModelMesh.field_n[0];
          var11Lifetime1 = var26.field_z << 1;
          var12Lifetime1 = var26.field_C << 1;
          if (null == this.field_Z) {
            this.field_Z = new RgbSprite(var11Lifetime1, var12Lifetime1);
            MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
          } else {
            if (this.field_Z.field_y < var11Lifetime1) {
              this.field_Z = new RgbSprite(var11Lifetime1, var12Lifetime1);
              MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
            } else {
              if (this.field_Z.field_w >= var12Lifetime1) {
                MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 83);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_Z = new RgbSprite(var11Lifetime1, var12Lifetime1);
                MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
              }
            }
          }
          var26.drawRotatedAboutBilinear(112, 144, var26.field_z << 4, var26.field_C << 4, -this.field_X << 10, 4096);
          SocketArchiveNetworkClient.popRasterState((byte) -94);
          this.field_Z.drawAdditive(-(var26.field_z >> 1) + var9Lifetime1, -var26.field_C + var10Lifetime1, 256);
          return;
        }
        var27 = this.field_V.getValidationMessage(-16034);
        if (var27 == null) {
          var32 = this.field_Y;
          if (!var32.equals(this.field_p)) {
            this.field_p = var32;
            this.rebuildHotspotBounds(126);
          }
          super.drawWidget(param0, param1, param2, param3);
          var6Lifetime1 = this.field_V.getValidationStatus(-12317);
          var41 = (TextWidgetRenderer) ((Object) this.field_l);
          var9Lifetime2 = param0 + this.field_o;
          var10Lifetime2 = var41.getTextOriginY((UiWidget) (this), param3, (byte) -121) + (var41.getTextLayout((UiWidget) (this), true).getLayoutHeight(20111) >> 1);
          if (QuickChatPhrase.field_A != var6Lifetime1 &&
            var6Lifetime1 != RadialSelectorWidget.field_P) {
            if (var6Lifetime1 == LoginCredentials.field_b) {
              var35 = MutableModelMesh.field_n[2];
              var35.drawAdditive(var9Lifetime2, var10Lifetime2 - (var35.field_w >> 1), 256);
              return;
            }
            if (ArchiveContainerDecoder.field_e != var6Lifetime1) {
              return;
            }
            var34 = MutableModelMesh.field_n[1];
            var34.drawAdditive(var9Lifetime2, var10Lifetime2 - (var34.field_w >> 1), 256);
            return;
          }
          var36 = MutableModelMesh.field_n[0];
          var16 = var36;
          var11Lifetime2 = var36.field_z << 1;
          var12Lifetime2 = var36.field_C << 1;
          if (null != this.field_Z &&
            this.field_Z.field_y >= var11Lifetime2) {
            if (this.field_Z.field_w >= var12Lifetime2) {
              MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 83);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_Z = new RgbSprite(var11Lifetime2, var12Lifetime2);
              MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
            }
          } else {
            this.field_Z = new RgbSprite(var11Lifetime2, var12Lifetime2);
            MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
          }
          var36.drawRotatedAboutBilinear(112, 144, var36.field_z << 4, var36.field_C << 4, -this.field_X << 10, 4096);
          SocketArchiveNetworkClient.popRasterState((byte) -94);
          this.field_Z.drawAdditive(-(var36.field_z >> 1) + var9Lifetime2, -var36.field_C + var10Lifetime2, 256);
          return;
        }
        if (!var27.equals(this.field_p)) {
          this.field_p = var27;
          this.rebuildHotspotBounds(126);
        }
        super.drawWidget(param0, param1, param2, param3);
        var6Lifetime2 = this.field_V.getValidationStatus(-12317);
        var40 = (TextWidgetRenderer) ((Object) this.field_l);
        var9Lifetime3 = param0 + this.field_o;
        var10Lifetime3 = var40.getTextOriginY((UiWidget) (this), param3, (byte) -121) + (var40.getTextLayout((UiWidget) (this), true).getLayoutHeight(20111) >> 1);
        if (QuickChatPhrase.field_A != var6Lifetime2 &&
          var6Lifetime2 != RadialSelectorWidget.field_P) {
          if (var6Lifetime2 == LoginCredentials.field_b) {
            var30 = MutableModelMesh.field_n[2];
            var30.drawAdditive(var9Lifetime3, var10Lifetime3 - (var30.field_w >> 1), 256);
            return;
          }
          if (ArchiveContainerDecoder.field_e != var6Lifetime2) {
            return;
          }
          var29 = MutableModelMesh.field_n[1];
          var29.drawAdditive(var9Lifetime3, var10Lifetime3 - (var29.field_w >> 1), 256);
          return;
        }
        var31 = MutableModelMesh.field_n[0];
        var11Lifetime3 = var31.field_z << 1;
        var12Lifetime3 = var31.field_C << 1;
        if (null == this.field_Z) {
          this.field_Z = new RgbSprite(var11Lifetime3, var12Lifetime3);
          MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
        } else {
          if (this.field_Z.field_y < var11Lifetime3) {
            this.field_Z = new RgbSprite(var11Lifetime3, var12Lifetime3);
            MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
          } else {
            if (this.field_Z.field_w < var12Lifetime3) {
              this.field_Z = new RgbSprite(var11Lifetime3, var12Lifetime3);
              MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 85);
            } else {
              MouseInput.pushSpriteRasterTarget(this.field_Z, (byte) 83);
              SoftwareRasterizer.clearRaster();
            }
          }
        }
        var31.drawRotatedAboutBilinear(112, 144, var31.field_z << 4, var31.field_C << 4, -this.field_X << 10, 4096);
        SocketArchiveNetworkClient.popRasterState((byte) -94);
        this.field_Z.drawAdditive(-(var31.field_z >> 1) + var9Lifetime3, -var31.field_C + var10Lifetime3, 256);
    }

    final boolean takeFocus(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ci.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_U = false;
        field_K = "Type your age in years";
    }
}
