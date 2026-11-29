/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    static String field_O;
    static String[] field_M;
    static int field_Q;
    static boolean field_T;
    private String field_R;
    private int field_V;
    static CoverageBitmapFont field_Z;
    static String field_S;
    private RgbSprite field_P;
    static String field_X;
    static int[] field_W;
    static int[] field_U;
    private FieldValidator field_Y;
    static NineSliceFrame field_N;

    final String getTooltipText(int param0) {
        if (param0 == 34) {
          return null;
        }
        return (String) null;
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_U = null;
        field_X = null;
        field_N = null;
        field_W = null;
        field_O = null;
        field_M = null;
        if (param0 == 78) {
          field_Z = null;
          field_S = null;
          return;
        }
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= 0) {
            var4 = (UiWidget) null;
            this.updatePointer((UiWidget) null, -14, 37, 1);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("al.LA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, EntityTypeAndRenderSupport.getDefaultTextWidgetRenderer(101));
        try {
          this.field_R = param1;
          this.field_Y = param0;
          this.setBounds(param4, param3, 0, param2, param5);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "al.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        try {
          this.field_V = this.field_V + 1;
          super.updatePointer(param0, param1, param2 ^ param2, param3);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "al.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        FieldValidationStatus var6;
        int var9;
        int var10;
        int var13;
        String var17;
        Object var18;
        RgbSprite var19;
        RgbSprite var20;
        Object var22;
        Object var27;
        Object var31;
        Object var36;
        Object var42;
        Object var46;
        TextWidgetRenderer var50;
        String var5;
        int var11;
        int var12;
        RgbSprite var16;
        RgbSprite var21;
        RgbSprite var23;
        RgbSprite var24;
        RgbSprite var25;
        String var26;
        RgbSprite var28;
        RgbSprite var29;
        RgbSprite var30;
        RgbSprite var32;
        RgbSprite var33;
        RgbSprite var34;
        String var35;
        RgbSprite var37;
        RgbSprite var38;
        RgbSprite var39;
        RgbSprite var43;
        RgbSprite var44;
        RgbSprite var45;
        RgbSprite var47;
        RgbSprite var48;
        RgbSprite var49;
        TextWidgetRenderer var51;
        TextWidgetRenderer var52;
        TextWidgetRenderer var53;
        TextWidgetRenderer var54;
        TextWidgetRenderer var55;
        TextWidgetRenderer var56;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        int var10Lifetime4;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var11Lifetime4;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        int var12Lifetime4;
        int var9Lifetime5;
        int var10Lifetime5;
        int var11Lifetime5;
        int var12Lifetime5;
        int var9Lifetime1Lifetime1;
        int var10Lifetime1Lifetime1;
        int var11Lifetime1Lifetime1;
        int var12Lifetime1Lifetime1;
        FieldValidationStatus var6Lifetime1;
        FieldValidationStatus var6Lifetime2;
        var18 = null;
        var22 = null;
        var27 = null;
        var31 = null;
        var36 = null;
        var42 = null;
        var46 = null;
        var13 = HostileSpawn.field_I ? 1 : 0;
        var6 = this.field_Y.getValidationStatus(-110);
        if (MissionStatisticsAndMenuDefaults.field_c == var6) {
          var17 = SpriteSheetAndEffectSupport.field_d;
          if (!var17.equals(this.field_n)) {
            this.field_n = var17;
            this.rebuildHotspotBounds(-25638);
          }
          super.drawWidget(param0, param1, (byte) 107, param3);
          var6 = this.field_Y.getValidationStatus(-100);
          if (param2 <= 42) {
            field_Q = 125;
            var50 = (TextWidgetRenderer) ((Object) this.field_h);
            var9 = this.field_v + param1;
            var10 = var50.getTextOriginY(-1, (UiWidget) (this), param0) + (var50.getTextLayout((UiWidget) (this), 1).getLayoutHeight(true) >> 1);
            if (var6 != MissionStatisticsAndMenuDefaults.field_c &&
              PendingBinarySubmission.field_n != var6) {
              if (InvalidFieldStatusAndEffectRendering.field_d == var6) {
                var20 = MenuWidgetNode.field_u[2];
                var20.drawAdditive(var9, -(var20.field_A >> 1) + var10, 256);
                return;
              }
              if (var6 != QuickChatParameterType.field_d) {
                return;
              }
              var19 = MenuWidgetNode.field_u[1];
              var19.drawAdditive(var9, var10 - (var19.field_A >> 1), 256);
              return;
            }
            var21 = MenuWidgetNode.field_u[0];
            var11 = var21.field_u << 1;
            var12 = var21.field_r << 1;
            if (this.field_P != null &&
              this.field_P.field_z >= var11 &&
              this.field_P.field_A >= var12) {
              RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -117);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_P = new RgbSprite(var11, var12);
              RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
            }
            var21.drawRotatedAboutBilinear(112, 144, var21.field_u << 4, var21.field_r << 4, -this.field_V << 10, 4096);
            RasterAndMixerState.popRasterState(false);
            this.field_P.drawAdditive(-(var21.field_u >> 1) + var9, var10 - var21.field_r, 256);
            return;
          }
          var51 = (TextWidgetRenderer) ((Object) this.field_h);
          var9Lifetime5 = this.field_v + param1;
          var10Lifetime5 = var51.getTextOriginY(-1, (UiWidget) (this), param0) + (var51.getTextLayout((UiWidget) (this), 1).getLayoutHeight(true) >> 1);
          if (var6 != MissionStatisticsAndMenuDefaults.field_c &&
            PendingBinarySubmission.field_n != var6) {
            if (InvalidFieldStatusAndEffectRendering.field_d == var6) {
              var24 = MenuWidgetNode.field_u[2];
              var24.drawAdditive(var9Lifetime5, -(var24.field_A >> 1) + var10Lifetime5, 256);
              return;
            }
            if (var6 != QuickChatParameterType.field_d) {
              return;
            }
            var23 = MenuWidgetNode.field_u[1];
            var23.drawAdditive(var9Lifetime5, var10Lifetime5 - (var23.field_A >> 1), 256);
            return;
          }
          var25 = MenuWidgetNode.field_u[0];
          var11Lifetime5 = var25.field_u << 1;
          var12Lifetime5 = var25.field_r << 1;
          if (this.field_P == null) {
            this.field_P = new RgbSprite(var11Lifetime5, var12Lifetime5);
            RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
          } else {
            if (this.field_P.field_z < var11Lifetime5) {
              this.field_P = new RgbSprite(var11Lifetime5, var12Lifetime5);
              RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
            } else {
              if (this.field_P.field_A >= var12Lifetime5) {
                RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -117);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_P = new RgbSprite(var11Lifetime5, var12Lifetime5);
                RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
              }
            }
          }
          var25.drawRotatedAboutBilinear(112, 144, var25.field_u << 4, var25.field_r << 4, -this.field_V << 10, 4096);
          RasterAndMixerState.popRasterState(false);
          this.field_P.drawAdditive(-(var25.field_u >> 1) + var9Lifetime5, var10Lifetime5 - var25.field_r, 256);
          return;
        }
        if (var6 == PendingBinarySubmission.field_n) {
          var26 = SpriteSheetAndEffectSupport.field_d;
          if (!var26.equals(this.field_n)) {
            this.field_n = var26;
            this.rebuildHotspotBounds(-25638);
          }
          super.drawWidget(param0, param1, (byte) 107, param3);
          var6 = this.field_Y.getValidationStatus(-100);
          if (param2 <= 42) {
            field_Q = 125;
            var52 = (TextWidgetRenderer) ((Object) this.field_h);
            var9Lifetime1 = this.field_v + param1;
            var10Lifetime1 = var52.getTextOriginY(-1, (UiWidget) (this), param0) + (var52.getTextLayout((UiWidget) (this), 1).getLayoutHeight(true) >> 1);
            if (var6 != MissionStatisticsAndMenuDefaults.field_c &&
              PendingBinarySubmission.field_n != var6) {
              if (InvalidFieldStatusAndEffectRendering.field_d == var6) {
                var29 = MenuWidgetNode.field_u[2];
                var29.drawAdditive(var9Lifetime1, -(var29.field_A >> 1) + var10Lifetime1, 256);
                return;
              }
              if (var6 != QuickChatParameterType.field_d) {
                return;
              }
              var28 = MenuWidgetNode.field_u[1];
              var28.drawAdditive(var9Lifetime1, var10Lifetime1 - (var28.field_A >> 1), 256);
              return;
            }
            var30 = MenuWidgetNode.field_u[0];
            var11Lifetime1 = var30.field_u << 1;
            var12Lifetime1 = var30.field_r << 1;
            if (this.field_P != null &&
              this.field_P.field_z >= var11Lifetime1 &&
              this.field_P.field_A >= var12Lifetime1) {
              RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -117);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_P = new RgbSprite(var11Lifetime1, var12Lifetime1);
              RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
            }
            var30.drawRotatedAboutBilinear(112, 144, var30.field_u << 4, var30.field_r << 4, -this.field_V << 10, 4096);
            RasterAndMixerState.popRasterState(false);
            this.field_P.drawAdditive(-(var30.field_u >> 1) + var9Lifetime1, var10Lifetime1 - var30.field_r, 256);
            return;
          }
          var53 = (TextWidgetRenderer) ((Object) this.field_h);
          var9Lifetime1Lifetime1 = this.field_v + param1;
          var10Lifetime1Lifetime1 = var53.getTextOriginY(-1, (UiWidget) (this), param0) + (var53.getTextLayout((UiWidget) (this), 1).getLayoutHeight(true) >> 1);
          if (var6 != MissionStatisticsAndMenuDefaults.field_c &&
            PendingBinarySubmission.field_n != var6) {
            if (InvalidFieldStatusAndEffectRendering.field_d == var6) {
              var33 = MenuWidgetNode.field_u[2];
              var33.drawAdditive(var9Lifetime1Lifetime1, -(var33.field_A >> 1) + var10Lifetime1Lifetime1, 256);
              return;
            }
            if (var6 != QuickChatParameterType.field_d) {
              return;
            }
            var32 = MenuWidgetNode.field_u[1];
            var32.drawAdditive(var9Lifetime1Lifetime1, var10Lifetime1Lifetime1 - (var32.field_A >> 1), 256);
            return;
          }
          var34 = MenuWidgetNode.field_u[0];
          var11Lifetime1Lifetime1 = var34.field_u << 1;
          var12Lifetime1Lifetime1 = var34.field_r << 1;
          if (this.field_P == null) {
            this.field_P = new RgbSprite(var11Lifetime1Lifetime1, var12Lifetime1Lifetime1);
            RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
          } else {
            if (this.field_P.field_z < var11Lifetime1Lifetime1) {
              this.field_P = new RgbSprite(var11Lifetime1Lifetime1, var12Lifetime1Lifetime1);
              RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
            } else {
              if (this.field_P.field_A < var12Lifetime1Lifetime1) {
                this.field_P = new RgbSprite(var11Lifetime1Lifetime1, var12Lifetime1Lifetime1);
                RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
              } else {
                RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -117);
                SoftwareRasterizer.clearRaster();
              }
            }
          }
          var34.drawRotatedAboutBilinear(112, 144, var34.field_u << 4, var34.field_r << 4, -this.field_V << 10, 4096);
          RasterAndMixerState.popRasterState(false);
          this.field_P.drawAdditive(-(var34.field_u >> 1) + var9Lifetime1Lifetime1, var10Lifetime1Lifetime1 - var34.field_r, 256);
          return;
        }
        var5 = this.field_Y.getValidationMessage(-56);
        if (var5 == null) {
          var35 = this.field_R;
          var5 = var35;
          if (!var35.equals(this.field_n)) {
            this.field_n = var35;
            this.rebuildHotspotBounds(-25638);
          }
          super.drawWidget(param0, param1, (byte) 107, param3);
          var6Lifetime1 = this.field_Y.getValidationStatus(-100);
          if (param2 <= 42) {
            field_Q = 125;
          }
          var54 = (TextWidgetRenderer) ((Object) this.field_h);
          var9Lifetime2 = this.field_v + param1;
          var10Lifetime2 = var54.getTextOriginY(-1, (UiWidget) (this), param0) + (var54.getTextLayout((UiWidget) (this), 1).getLayoutHeight(true) >> 1);
          if (var6Lifetime1 != MissionStatisticsAndMenuDefaults.field_c &&
            PendingBinarySubmission.field_n != var6Lifetime1) {
            if (InvalidFieldStatusAndEffectRendering.field_d == var6Lifetime1) {
              var38 = MenuWidgetNode.field_u[2];
              var38.drawAdditive(var9Lifetime2, -(var38.field_A >> 1) + var10Lifetime2, 256);
            } else {
              if (var6Lifetime1 != QuickChatParameterType.field_d) {
                return;
              }
              var37 = MenuWidgetNode.field_u[1];
              var37.drawAdditive(var9Lifetime2, var10Lifetime2 - (var37.field_A >> 1), 256);
            }
            return;
          }
          var39 = MenuWidgetNode.field_u[0];
          var16 = var39;
          var11Lifetime2 = var39.field_u << 1;
          var12Lifetime2 = var39.field_r << 1;
          if (this.field_P == null) {
            this.field_P = new RgbSprite(var11Lifetime2, var12Lifetime2);
            RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
          } else {
            if (this.field_P.field_z < var11Lifetime2) {
              this.field_P = new RgbSprite(var11Lifetime2, var12Lifetime2);
              RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
            } else {
              if (this.field_P.field_A >= var12Lifetime2) {
                RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -117);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_P = new RgbSprite(var11Lifetime2, var12Lifetime2);
                RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
              }
            }
          }
          var39.drawRotatedAboutBilinear(112, 144, var39.field_u << 4, var39.field_r << 4, -this.field_V << 10, 4096);
          RasterAndMixerState.popRasterState(false);
          this.field_P.drawAdditive(-(var39.field_u >> 1) + var9Lifetime2, var10Lifetime2 - var39.field_r, 256);
          return;
        }
        if (!var5.equals(this.field_n)) {
          this.field_n = var5;
          this.rebuildHotspotBounds(-25638);
        }
        super.drawWidget(param0, param1, (byte) 107, param3);
        var6Lifetime2 = this.field_Y.getValidationStatus(-100);
        if (param2 > 42) {
          var56 = (TextWidgetRenderer) ((Object) this.field_h);
          var9Lifetime3 = this.field_v + param1;
          var10Lifetime3 = var56.getTextOriginY(-1, (UiWidget) (this), param0) + (var56.getTextLayout((UiWidget) (this), 1).getLayoutHeight(true) >> 1);
          if (var6Lifetime2 != MissionStatisticsAndMenuDefaults.field_c &&
            PendingBinarySubmission.field_n != var6Lifetime2) {
            if (InvalidFieldStatusAndEffectRendering.field_d == var6Lifetime2) {
              var48 = MenuWidgetNode.field_u[2];
              var48.drawAdditive(var9Lifetime3, -(var48.field_A >> 1) + var10Lifetime3, 256);
              return;
            }
            if (var6Lifetime2 != QuickChatParameterType.field_d) {
              return;
            }
            var47 = MenuWidgetNode.field_u[1];
            var47.drawAdditive(var9Lifetime3, var10Lifetime3 - (var47.field_A >> 1), 256);
            return;
          }
          var49 = MenuWidgetNode.field_u[0];
          var11Lifetime3 = var49.field_u << 1;
          var12Lifetime3 = var49.field_r << 1;
          if (this.field_P != null &&
            this.field_P.field_z >= var11Lifetime3 &&
            this.field_P.field_A >= var12Lifetime3) {
            RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -117);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_P = new RgbSprite(var11Lifetime3, var12Lifetime3);
            RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
          }
          var49.drawRotatedAboutBilinear(112, 144, var49.field_u << 4, var49.field_r << 4, -this.field_V << 10, 4096);
          RasterAndMixerState.popRasterState(false);
          this.field_P.drawAdditive(-(var49.field_u >> 1) + var9Lifetime3, var10Lifetime3 - var49.field_r, 256);
          return;
        }
        field_Q = 125;
        var55 = (TextWidgetRenderer) ((Object) this.field_h);
        var9Lifetime4 = this.field_v + param1;
        var10Lifetime4 = var55.getTextOriginY(-1, (UiWidget) (this), param0) + (var55.getTextLayout((UiWidget) (this), 1).getLayoutHeight(true) >> 1);
        if (var6Lifetime2 != MissionStatisticsAndMenuDefaults.field_c &&
          PendingBinarySubmission.field_n != var6Lifetime2) {
          if (InvalidFieldStatusAndEffectRendering.field_d == var6Lifetime2) {
            var44 = MenuWidgetNode.field_u[2];
            var44.drawAdditive(var9Lifetime4, -(var44.field_A >> 1) + var10Lifetime4, 256);
            return;
          }
          if (var6Lifetime2 != QuickChatParameterType.field_d) {
            return;
          }
          var43 = MenuWidgetNode.field_u[1];
          var43.drawAdditive(var9Lifetime4, var10Lifetime4 - (var43.field_A >> 1), 256);
          return;
        }
        var45 = MenuWidgetNode.field_u[0];
        var11Lifetime4 = var45.field_u << 1;
        var12Lifetime4 = var45.field_r << 1;
        if (this.field_P != null &&
          this.field_P.field_z >= var11Lifetime4 &&
          this.field_P.field_A >= var12Lifetime4) {
          RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -117);
          SoftwareRasterizer.clearRaster();
        } else {
          this.field_P = new RgbSprite(var11Lifetime4, var12Lifetime4);
          RasterAndKeyboardOperations.pushSpriteRaster(this.field_P, -120);
        }
        var45.drawRotatedAboutBilinear(112, 144, var45.field_u << 4, var45.field_r << 4, -this.field_V << 10, 4096);
        RasterAndMixerState.popRasterState(false);
        this.field_P.drawAdditive(-(var45.field_u >> 1) + var9Lifetime4, var10Lifetime4 - var45.field_r, 256);
        return;
    }

    static {
        field_O = "Pick-ups";
        field_M = new String[255];
        field_Q = 0;
        field_S = "Collect ammo packs to replenish your stocks. If you run out of ammo you will have to rely on your pistol.<br>The auto gun and the C.R.A.G. share ammo packs, while the railgun and plasma cannon share energy cells.";
        field_X = "Accept";
        field_U = new int[6];
        field_W = new int[128];
    }
}
