/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    static AccountRequestState field_P;
    private int field_E;
    private RgbSprite field_K;
    private FieldValidator field_L;
    private String field_N;
    static PcmSample field_H;
    static SpatialSoundEffect field_M;
    static String field_J;
    static int field_O;
    static String[] field_I;

    final String getTooltipText(byte param0) {
        if (param0 < -23) {
          return null;
        }
        return (String) null;
    }

    final boolean takeFocus(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("io.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void setMembershipAssetArchives(int param0, ResourceArchive param1, ResourceArchive param2) {
        try {
          DraggableWidgetContainer.field_H = param2;
          MusicPatchPcmStream.field_m = param1;
          if (param0 != 4096) {
            field_P = (AccountRequestState) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "io.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearValidationWidgetSharedReferences(int param0) {
        field_H = null;
        field_P = null;
        field_M = null;
        field_J = null;
        if (param0 <= -120) {
          field_I = null;
          return;
        }
        PlatformTaskDispatcher var2 = (PlatformTaskDispatcher) null;
        ValidationStatusWidget.createFullscreenCanvas(89, 18, -26, (PlatformTaskDispatcher) null, -101, 42);
        field_I = null;
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, LaserHubTile.getDefaultTextWidgetRenderer(false));
        try {
          this.field_N = param1;
          this.field_L = param0;
          this.setBounds(param5, param2, param3, param4, (byte) -52);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "io.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        FieldValidationState var6;
        int var9;
        int var10;
        int var13;
        String var17;
        Object var18;
        RgbSprite var19;
        Object var22;
        Object var27;
        Object var31;
        Object var35;
        Object var39;
        Object var43;
        Object var47;
        TextWidgetRenderer var51;
        String var5;
        int var11;
        int var12;
        RgbSprite var20;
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
        RgbSprite var36;
        RgbSprite var37;
        RgbSprite var38;
        RgbSprite var40;
        RgbSprite var41;
        RgbSprite var42;
        RgbSprite var44;
        RgbSprite var45;
        RgbSprite var46;
        RgbSprite var48;
        RgbSprite var49;
        RgbSprite var50;
        TextWidgetRenderer var52;
        TextWidgetRenderer var53;
        TextWidgetRenderer var54;
        TextWidgetRenderer var55;
        TextWidgetRenderer var56;
        TextWidgetRenderer var57;
        TextWidgetRenderer var58;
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
        int var9Lifetime2Lifetime1;
        int var10Lifetime1Lifetime1;
        int var10Lifetime2Lifetime1;
        int var11Lifetime1Lifetime1;
        int var11Lifetime2Lifetime1;
        int var12Lifetime1Lifetime1;
        int var12Lifetime2Lifetime1;
        FieldValidationState var6Lifetime1;
        FieldValidationState var6Lifetime2;
        FieldValidationState var6Lifetime3;
        FieldValidationState var6Lifetime1Lifetime1;
        var18 = null;
        var22 = null;
        var27 = null;
        var31 = null;
        var35 = null;
        var39 = null;
        var43 = null;
        var47 = null;
        var13 = CrazyCrystals.field_B;
        var6 = this.field_L.getValidationStatus((byte) 45);
        if (AnimatedScoreTallyPhase.field_h == var6) {
          var17 = AppletNavigation.field_b;
          if (!var17.equals(this.field_o)) {
            this.field_o = var17;
            this.rebuildHotspotBounds(true);
          }
          if (param1 > -12) {
            this.field_N = (String) null;
            super.drawWidget(param0, (byte) -110, param2, param3);
            var6 = this.field_L.getValidationStatus((byte) 45);
            var51 = (TextWidgetRenderer) ((Object) this.field_i);
            var9 = param2 + this.field_r;
            var10 = var51.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var51.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
            if (var6 != AnimatedScoreTallyPhase.field_h &&
              SurvivalBonus.field_h != var6) {
              if (var6 == AccountDialogActions.field_c) {
                var20 = KeyboardFrameStateSupport.field_b[2];
                var20.drawAdditive(var9, -(var20.field_u >> 1) + var10, 256);
                return;
              }
              if (GzipDecompressor.field_b != var6) {
                return;
              }
              var19 = KeyboardFrameStateSupport.field_b[1];
              var19.drawAdditive(var9, -(var19.field_u >> 1) + var10, 256);
              return;
            }
            var21 = KeyboardFrameStateSupport.field_b[0];
            var11 = var21.field_n << 1;
            var12 = var21.field_o << 1;
            if (this.field_K != null &&
              var11 <= this.field_K.field_l &&
              var12 <= this.field_K.field_u) {
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_K = new RgbSprite(var11, var12);
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            }
            var21.drawRotatedAbout(112, 144, var21.field_n << 4, var21.field_o << 4, -this.field_E << 10, 4096);
            QuickChatPhraseRepository.popRasterState(1);
            this.field_K.drawAdditive(var9 - (var21.field_n >> 1), var10 - var21.field_o, 256);
            return;
          }
          super.drawWidget(param0, (byte) -110, param2, param3);
          var6 = this.field_L.getValidationStatus((byte) 45);
          var52 = (TextWidgetRenderer) ((Object) this.field_i);
          var9Lifetime5 = param2 + this.field_r;
          var10Lifetime5 = var52.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var52.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
          if (var6 != AnimatedScoreTallyPhase.field_h &&
            SurvivalBonus.field_h != var6) {
            if (var6 == AccountDialogActions.field_c) {
              var24 = KeyboardFrameStateSupport.field_b[2];
              var24.drawAdditive(var9Lifetime5, -(var24.field_u >> 1) + var10Lifetime5, 256);
              return;
            }
            if (GzipDecompressor.field_b != var6) {
              return;
            }
            var23 = KeyboardFrameStateSupport.field_b[1];
            var23.drawAdditive(var9Lifetime5, -(var23.field_u >> 1) + var10Lifetime5, 256);
            return;
          }
          var25 = KeyboardFrameStateSupport.field_b[0];
          var11Lifetime5 = var25.field_n << 1;
          var12Lifetime5 = var25.field_o << 1;
          if (this.field_K == null) {
            this.field_K = new RgbSprite(var11Lifetime5, var12Lifetime5);
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
          } else {
            if (var11Lifetime5 > this.field_K.field_l) {
              this.field_K = new RgbSprite(var11Lifetime5, var12Lifetime5);
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            } else {
              if (var12Lifetime5 <= this.field_K.field_u) {
                PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_K = new RgbSprite(var11Lifetime5, var12Lifetime5);
                PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
              }
            }
          }
          var25.drawRotatedAbout(112, 144, var25.field_n << 4, var25.field_o << 4, -this.field_E << 10, 4096);
          QuickChatPhraseRepository.popRasterState(1);
          this.field_K.drawAdditive(var9Lifetime5 - (var25.field_n >> 1), var10Lifetime5 - var25.field_o, 256);
          return;
        }
        if (SurvivalBonus.field_h == var6) {
          var26 = AppletNavigation.field_b;
          if (!var26.equals(this.field_o)) {
            this.field_o = var26;
            this.rebuildHotspotBounds(true);
          }
          if (param1 > -12) {
            this.field_N = (String) null;
            super.drawWidget(param0, (byte) -110, param2, param3);
            var6 = this.field_L.getValidationStatus((byte) 45);
            var53 = (TextWidgetRenderer) ((Object) this.field_i);
            var9Lifetime1 = param2 + this.field_r;
            var10Lifetime1 = var53.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var53.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
            if (var6 != AnimatedScoreTallyPhase.field_h &&
              SurvivalBonus.field_h != var6) {
              if (var6 == AccountDialogActions.field_c) {
                var29 = KeyboardFrameStateSupport.field_b[2];
                var29.drawAdditive(var9Lifetime1, -(var29.field_u >> 1) + var10Lifetime1, 256);
                return;
              }
              if (GzipDecompressor.field_b != var6) {
                return;
              }
              var28 = KeyboardFrameStateSupport.field_b[1];
              var28.drawAdditive(var9Lifetime1, -(var28.field_u >> 1) + var10Lifetime1, 256);
              return;
            }
            var30 = KeyboardFrameStateSupport.field_b[0];
            var11Lifetime1 = var30.field_n << 1;
            var12Lifetime1 = var30.field_o << 1;
            if (this.field_K != null &&
              var11Lifetime1 <= this.field_K.field_l &&
              var12Lifetime1 <= this.field_K.field_u) {
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_K = new RgbSprite(var11Lifetime1, var12Lifetime1);
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            }
            var30.drawRotatedAbout(112, 144, var30.field_n << 4, var30.field_o << 4, -this.field_E << 10, 4096);
            QuickChatPhraseRepository.popRasterState(1);
            this.field_K.drawAdditive(var9Lifetime1 - (var30.field_n >> 1), var10Lifetime1 - var30.field_o, 256);
            return;
          }
          super.drawWidget(param0, (byte) -110, param2, param3);
          var6 = this.field_L.getValidationStatus((byte) 45);
          var54 = (TextWidgetRenderer) ((Object) this.field_i);
          var9Lifetime1Lifetime1 = param2 + this.field_r;
          var10Lifetime1Lifetime1 = var54.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var54.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
          if (var6 != AnimatedScoreTallyPhase.field_h &&
            SurvivalBonus.field_h != var6) {
            if (var6 == AccountDialogActions.field_c) {
              var33 = KeyboardFrameStateSupport.field_b[2];
              var33.drawAdditive(var9Lifetime1Lifetime1, -(var33.field_u >> 1) + var10Lifetime1Lifetime1, 256);
              return;
            }
            if (GzipDecompressor.field_b != var6) {
              return;
            }
            var32 = KeyboardFrameStateSupport.field_b[1];
            var32.drawAdditive(var9Lifetime1Lifetime1, -(var32.field_u >> 1) + var10Lifetime1Lifetime1, 256);
            return;
          }
          var34 = KeyboardFrameStateSupport.field_b[0];
          var11Lifetime1Lifetime1 = var34.field_n << 1;
          var12Lifetime1Lifetime1 = var34.field_o << 1;
          if (this.field_K == null) {
            this.field_K = new RgbSprite(var11Lifetime1Lifetime1, var12Lifetime1Lifetime1);
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
          } else {
            if (var11Lifetime1Lifetime1 > this.field_K.field_l) {
              this.field_K = new RgbSprite(var11Lifetime1Lifetime1, var12Lifetime1Lifetime1);
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            } else {
              if (var12Lifetime1Lifetime1 > this.field_K.field_u) {
                this.field_K = new RgbSprite(var11Lifetime1Lifetime1, var12Lifetime1Lifetime1);
                PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
              } else {
                PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
                SoftwareRasterizer.clearRaster();
              }
            }
          }
          var34.drawRotatedAbout(112, 144, var34.field_n << 4, var34.field_o << 4, -this.field_E << 10, 4096);
          QuickChatPhraseRepository.popRasterState(1);
          this.field_K.drawAdditive(var9Lifetime1Lifetime1 - (var34.field_n >> 1), var10Lifetime1Lifetime1 - var34.field_o, 256);
          return;
        }
        var5 = this.field_L.getValidationMessage(-16774);
        if (var5 == null) {
          var5 = this.field_N;
        }
        if (var5.equals(this.field_o)) {
          if (param1 <= -12) {
            super.drawWidget(param0, (byte) -110, param2, param3);
            var6Lifetime1 = this.field_L.getValidationStatus((byte) 45);
            var58 = (TextWidgetRenderer) ((Object) this.field_i);
            var9Lifetime2 = param2 + this.field_r;
            var10Lifetime2 = var58.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var58.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
            if (var6Lifetime1 != AnimatedScoreTallyPhase.field_h &&
              SurvivalBonus.field_h != var6Lifetime1) {
              if (var6Lifetime1 == AccountDialogActions.field_c) {
                var49 = KeyboardFrameStateSupport.field_b[2];
                var49.drawAdditive(var9Lifetime2, -(var49.field_u >> 1) + var10Lifetime2, 256);
                return;
              }
              if (GzipDecompressor.field_b != var6Lifetime1) {
                return;
              }
              var48 = KeyboardFrameStateSupport.field_b[1];
              var48.drawAdditive(var9Lifetime2, -(var48.field_u >> 1) + var10Lifetime2, 256);
              return;
            }
            var50 = KeyboardFrameStateSupport.field_b[0];
            var11Lifetime2 = var50.field_n << 1;
            var12Lifetime2 = var50.field_o << 1;
            if (this.field_K != null &&
              var11Lifetime2 <= this.field_K.field_l &&
              var12Lifetime2 <= this.field_K.field_u) {
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_K = new RgbSprite(var11Lifetime2, var12Lifetime2);
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            }
            var50.drawRotatedAbout(112, 144, var50.field_n << 4, var50.field_o << 4, -this.field_E << 10, 4096);
            QuickChatPhraseRepository.popRasterState(1);
            this.field_K.drawAdditive(var9Lifetime2 - (var50.field_n >> 1), var10Lifetime2 - var50.field_o, 256);
            return;
          }
          this.field_N = (String) null;
          super.drawWidget(param0, (byte) -110, param2, param3);
          var6Lifetime1Lifetime1 = this.field_L.getValidationStatus((byte) 45);
          var57 = (TextWidgetRenderer) ((Object) this.field_i);
          var9Lifetime2Lifetime1 = param2 + this.field_r;
          var10Lifetime2Lifetime1 = var57.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var57.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
          if (var6Lifetime1Lifetime1 != AnimatedScoreTallyPhase.field_h &&
            SurvivalBonus.field_h != var6Lifetime1Lifetime1) {
            if (var6Lifetime1Lifetime1 == AccountDialogActions.field_c) {
              var45 = KeyboardFrameStateSupport.field_b[2];
              var45.drawAdditive(var9Lifetime2Lifetime1, -(var45.field_u >> 1) + var10Lifetime2Lifetime1, 256);
              return;
            }
            if (GzipDecompressor.field_b != var6Lifetime1Lifetime1) {
              return;
            }
            var44 = KeyboardFrameStateSupport.field_b[1];
            var44.drawAdditive(var9Lifetime2Lifetime1, -(var44.field_u >> 1) + var10Lifetime2Lifetime1, 256);
            return;
          }
          var46 = KeyboardFrameStateSupport.field_b[0];
          var11Lifetime2Lifetime1 = var46.field_n << 1;
          var12Lifetime2Lifetime1 = var46.field_o << 1;
          if (this.field_K != null &&
            var11Lifetime2Lifetime1 <= this.field_K.field_l &&
            var12Lifetime2Lifetime1 <= this.field_K.field_u) {
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_K = new RgbSprite(var11Lifetime2Lifetime1, var12Lifetime2Lifetime1);
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
          }
          var46.drawRotatedAbout(112, 144, var46.field_n << 4, var46.field_o << 4, -this.field_E << 10, 4096);
          QuickChatPhraseRepository.popRasterState(1);
          this.field_K.drawAdditive(var9Lifetime2Lifetime1 - (var46.field_n >> 1), var10Lifetime2Lifetime1 - var46.field_o, 256);
          return;
        }
        this.field_o = var5;
        this.rebuildHotspotBounds(true);
        if (param1 > -12) {
          this.field_N = (String) null;
          super.drawWidget(param0, (byte) -110, param2, param3);
          var6Lifetime2 = this.field_L.getValidationStatus((byte) 45);
          var55 = (TextWidgetRenderer) ((Object) this.field_i);
          var9Lifetime3 = param2 + this.field_r;
          var10Lifetime3 = var55.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var55.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
          if (var6Lifetime2 != AnimatedScoreTallyPhase.field_h &&
            SurvivalBonus.field_h != var6Lifetime2) {
            if (var6Lifetime2 == AccountDialogActions.field_c) {
              var37 = KeyboardFrameStateSupport.field_b[2];
              var37.drawAdditive(var9Lifetime3, -(var37.field_u >> 1) + var10Lifetime3, 256);
              return;
            }
            if (GzipDecompressor.field_b != var6Lifetime2) {
              return;
            }
            var36 = KeyboardFrameStateSupport.field_b[1];
            var36.drawAdditive(var9Lifetime3, -(var36.field_u >> 1) + var10Lifetime3, 256);
            return;
          }
          var38 = KeyboardFrameStateSupport.field_b[0];
          var11Lifetime3 = var38.field_n << 1;
          var12Lifetime3 = var38.field_o << 1;
          if (this.field_K != null &&
            var11Lifetime3 <= this.field_K.field_l &&
            var12Lifetime3 <= this.field_K.field_u) {
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_K = new RgbSprite(var11Lifetime3, var12Lifetime3);
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
          }
          var38.drawRotatedAbout(112, 144, var38.field_n << 4, var38.field_o << 4, -this.field_E << 10, 4096);
          QuickChatPhraseRepository.popRasterState(1);
          this.field_K.drawAdditive(var9Lifetime3 - (var38.field_n >> 1), var10Lifetime3 - var38.field_o, 256);
          return;
        }
        super.drawWidget(param0, (byte) -110, param2, param3);
        var6Lifetime3 = this.field_L.getValidationStatus((byte) 45);
        var56 = (TextWidgetRenderer) ((Object) this.field_i);
        var9Lifetime4 = param2 + this.field_r;
        var10Lifetime4 = var56.getTextOriginY(param0, (byte) 50, (UiWidget) (this)) + (var56.getTextLayout((UiWidget) (this), 1).getLayoutHeight((byte) -90) >> 1);
        if (var6Lifetime3 != AnimatedScoreTallyPhase.field_h &&
          SurvivalBonus.field_h != var6Lifetime3) {
          if (var6Lifetime3 == AccountDialogActions.field_c) {
            var41 = KeyboardFrameStateSupport.field_b[2];
            var41.drawAdditive(var9Lifetime4, -(var41.field_u >> 1) + var10Lifetime4, 256);
            return;
          }
          if (GzipDecompressor.field_b != var6Lifetime3) {
            return;
          }
          var40 = KeyboardFrameStateSupport.field_b[1];
          var40.drawAdditive(var9Lifetime4, -(var40.field_u >> 1) + var10Lifetime4, 256);
          return;
        }
        var42 = KeyboardFrameStateSupport.field_b[0];
        var11Lifetime4 = var42.field_n << 1;
        var12Lifetime4 = var42.field_o << 1;
        if (this.field_K == null) {
          this.field_K = new RgbSprite(var11Lifetime4, var12Lifetime4);
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
        } else {
          if (var11Lifetime4 > this.field_K.field_l) {
            this.field_K = new RgbSprite(var11Lifetime4, var12Lifetime4);
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
          } else {
            if (var12Lifetime4 <= this.field_K.field_u) {
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_K = new RgbSprite(var11Lifetime4, var12Lifetime4);
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, this.field_K);
            }
          }
        }
        var42.drawRotatedAbout(112, 144, var42.field_n << 4, var42.field_o << 4, -this.field_E << 10, 4096);
        QuickChatPhraseRepository.popRasterState(1);
        this.field_K.drawAdditive(var9Lifetime4 - (var42.field_n >> 1), var10Lifetime4 - var42.field_o, 256);
        return;
    }

    final static FullscreenFocusCanvas createFullscreenCanvas(int param0, int param1, int param2, PlatformTaskDispatcher param3, int param4, int param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        java.awt.Frame var8 = null;
        Object stackIn_2_0 = null;
        FullscreenFocusCanvas stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = GameCanvas.enterFullscreenFrame((byte) 112, param4, param0, param1, param3, param5);
          var6 = var8;
          if (var8 == null) {
            stackIn_2_0 = null;
            return (FullscreenFocusCanvas) (stackIn_2_0);
          }
          var7 = new FullscreenFocusCanvas();
          if (param2 != 1038170945) {
            field_M = (SpatialSoundEffect) null;
          }
          var7.fullscreenFrame = var8;
          var7.fullscreenFrame.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param0, param4);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_6_0 = var7;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_9_0 = var6_ref;
          stackIn_9_1 = new StringBuilder().append("io.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        try {
          int var5_int = 31 / ((-50 - param1) / 59);
          this.field_E = this.field_E + 1;
          super.updatePointer(param0, 72, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "io.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_P = new AccountRequestState();
        field_J = "This level is available as a taster of the '<%0>' section.";
        field_I = new String[]{"Over 50 more mind-bending puzzles", "Lasers and explosions", "Spiders to kill, balls to trap", "Make everything work together", "Picture levels, variety levels ...", "... and some truly zany levels!", "12 exacting two-player puzzles", "Kill each other ...", "... or work and die together!", "5 crazy three-player puzzles", "And you thought two was bad!", "25 frantic arcade levels", "Race and outrun the bombs!", "Spiders and balls take chase!", "Dodge balls for England!", "Start avalanches and chain reactions!", null, null, "<col=FF0000>WARNING: serious challenges ahead."};
    }
}
