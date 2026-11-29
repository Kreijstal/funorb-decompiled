/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    private int field_T;
    static String[] field_R;
    private RgbSprite field_Q;
    private FieldValidator field_S;
    private String field_V;
    static byte[][] field_U;

    final String getTooltipText(int param0) {
        if (param0 == 4) {
          return null;
        }
        this.field_Q = (RgbSprite) null;
        return null;
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, MenuControl.getDefaultTextStyle(17641));
        try {
          this.field_V = param1;
          this.field_S = param0;
          this.setBounds(param2, param4, param3, param5, 80);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "v.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void updatePointer(int param0, int param1, UiComponent param2, byte param3) {
        try {
          this.field_T = this.field_T + 1;
          super.updatePointer(param0, param1, param2, (byte) -112);
          if (param3 >= -85) {
            this.field_S = (FieldValidator) null;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "v.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        LoginPacketSupport var6;
        int var9;
        int var10;
        int var13;
        String var17;
        Object var18;
        RgbSprite var19;
        RgbSprite var20;
        Object var22;
        Object var26;
        Object var36;
        TextWidgetRenderer var40;
        String var5;
        int var11;
        int var12;
        RgbSprite var16;
        RgbSprite var21;
        RgbSprite var23;
        RgbSprite var24;
        RgbSprite var25;
        RgbSprite var27;
        RgbSprite var28;
        RgbSprite var29;
        RgbSprite var30;
        RgbSprite var37;
        RgbSprite var38;
        RgbSprite var39;
        TextWidgetRenderer var41;
        TextWidgetRenderer var42;
        TextWidgetRenderer var43;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10Lifetime1;
        int var10Lifetime2;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        int var9Lifetime3;
        int var10Lifetime3;
        int var11Lifetime4;
        int var12Lifetime4;
        LoginPacketSupport var6Lifetime1;
        LoginPacketSupport var6Lifetime2;
        var18 = null;
        var22 = null;
        var26 = null;
        var36 = null;
        var13 = fleas.field_A ? 1 : 0;
        var6 = this.field_S.getValidationStatus(false);
        if (AppletSettingsSupport.field_b == var6) {
          var17 = AccountDialogSupport.field_b;
          if (!var17.equals(this.field_i)) {
            this.field_i = var17;
            this.rebuildHotspotBounds(424);
            super.drawWidget(param0, param1, true, param3);
            var6 = this.field_S.getValidationStatus(false);
            var40 = (TextWidgetRenderer) ((Object) this.field_p);
            var9 = param1 + this.field_y;
            var10 = var40.getTextOriginY(param0, (UiComponent) (this), (byte) -59) + (var40.getTextLayout((UiComponent) (this), (byte) -35).getLayoutHeight(param2) >> 1);
            if (AppletSettingsSupport.field_b != var6 &&
              var6 != ArchiveNetworkClient.field_e) {
              if (var6 == LabeledWidgetContainer.field_K) {
                var19 = GameMenuController.field_h[2];
                var19.drawAdditive(var9, var10 - (var19.field_t >> 1), 256);
                return;
              }
              if (SocketConnector.field_b != var6) {
                return;
              }
              var20 = GameMenuController.field_h[1];
              var20.drawAdditive(var9, -(var20.field_t >> 1) + var10, 256);
              return;
            }
            var21 = GameMenuController.field_h[0];
            var11 = var21.field_x << 1;
            var12 = var21.field_r << 1;
            if (this.field_Q != null &&
              var11 <= this.field_Q.field_w &&
              this.field_Q.field_t >= var12) {
              TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_Q = new RgbSprite(var11, var12);
              TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
            }
            var21.drawRotatedAbout(112, 144, var21.field_x << 4, var21.field_r << 4, -this.field_T << 10, 4096);
            AwardListRequest.restoreSavedRasterState(-66);
            this.field_Q.drawAdditive(var9 - (var21.field_x >> 1), -var21.field_r + var10, 256);
            return;
          }
          super.drawWidget(param0, param1, true, param3);
          var6 = this.field_S.getValidationStatus(false);
          var41 = (TextWidgetRenderer) ((Object) this.field_p);
          var9Lifetime3 = param1 + this.field_y;
          var10Lifetime3 = var41.getTextOriginY(param0, (UiComponent) (this), (byte) -59) + (var41.getTextLayout((UiComponent) (this), (byte) -35).getLayoutHeight(param2) >> 1);
          if (AppletSettingsSupport.field_b != var6 &&
            var6 != ArchiveNetworkClient.field_e) {
            if (var6 == LabeledWidgetContainer.field_K) {
              var23 = GameMenuController.field_h[2];
              var23.drawAdditive(var9Lifetime3, var10Lifetime3 - (var23.field_t >> 1), 256);
              return;
            }
            if (SocketConnector.field_b != var6) {
              return;
            }
            var24 = GameMenuController.field_h[1];
            var24.drawAdditive(var9Lifetime3, -(var24.field_t >> 1) + var10Lifetime3, 256);
            return;
          }
          var25 = GameMenuController.field_h[0];
          var11Lifetime4 = var25.field_x << 1;
          var12Lifetime4 = var25.field_r << 1;
          if (this.field_Q == null) {
            this.field_Q = new RgbSprite(var11Lifetime4, var12Lifetime4);
            TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
          } else {
            if (var11Lifetime4 > this.field_Q.field_w) {
              this.field_Q = new RgbSprite(var11Lifetime4, var12Lifetime4);
              TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
            } else {
              if (this.field_Q.field_t >= var12Lifetime4) {
                TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_Q = new RgbSprite(var11Lifetime4, var12Lifetime4);
                TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
              }
            }
          }
          var25.drawRotatedAbout(112, 144, var25.field_x << 4, var25.field_r << 4, -this.field_T << 10, 4096);
          AwardListRequest.restoreSavedRasterState(-66);
          this.field_Q.drawAdditive(var9Lifetime3 - (var25.field_x >> 1), -var25.field_r + var10Lifetime3, 256);
          return;
        }
        if (var6 != ArchiveNetworkClient.field_e) {
          var5 = this.field_S.getValidationMessage(-19);
          if (var5 == null) {
            var5 = this.field_V;
          }
        } else {
          var5 = AccountDialogSupport.field_b;
        }
        if (var5.equals(this.field_i)) {
          super.drawWidget(param0, param1, true, param3);
          var6Lifetime1 = this.field_S.getValidationStatus(false);
          var43 = (TextWidgetRenderer) ((Object) this.field_p);
          var9Lifetime1 = param1 + this.field_y;
          var10Lifetime1 = var43.getTextOriginY(param0, (UiComponent) (this), (byte) -59) + (var43.getTextLayout((UiComponent) (this), (byte) -35).getLayoutHeight(param2) >> 1);
          if (AppletSettingsSupport.field_b != var6Lifetime1 &&
            var6Lifetime1 != ArchiveNetworkClient.field_e) {
            if (var6Lifetime1 == LabeledWidgetContainer.field_K) {
              var37 = GameMenuController.field_h[2];
              var37.drawAdditive(var9Lifetime1, var10Lifetime1 - (var37.field_t >> 1), 256);
              return;
            }
            if (SocketConnector.field_b != var6Lifetime1) {
              return;
            }
            var38 = GameMenuController.field_h[1];
            var38.drawAdditive(var9Lifetime1, -(var38.field_t >> 1) + var10Lifetime1, 256);
            return;
          }
          var39 = GameMenuController.field_h[0];
          var11Lifetime1 = var39.field_x << 1;
          var12Lifetime1 = var39.field_r << 1;
          if (this.field_Q == null) {
            this.field_Q = new RgbSprite(var11Lifetime1, var12Lifetime1);
            TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
          } else {
            if (var11Lifetime1 > this.field_Q.field_w) {
              this.field_Q = new RgbSprite(var11Lifetime1, var12Lifetime1);
              TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
            } else {
              if (this.field_Q.field_t < var12Lifetime1) {
                this.field_Q = new RgbSprite(var11Lifetime1, var12Lifetime1);
                TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
              } else {
                TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
                SoftwareRasterizer.clearRaster();
              }
            }
          }
          var39.drawRotatedAbout(112, 144, var39.field_x << 4, var39.field_r << 4, -this.field_T << 10, 4096);
          AwardListRequest.restoreSavedRasterState(-66);
          this.field_Q.drawAdditive(var9Lifetime1 - (var39.field_x >> 1), -var39.field_r + var10Lifetime1, 256);
          return;
        }
        this.field_i = var5;
        this.rebuildHotspotBounds(424);
        super.drawWidget(param0, param1, true, param3);
        var6Lifetime2 = this.field_S.getValidationStatus(false);
        var42 = (TextWidgetRenderer) ((Object) this.field_p);
        var9Lifetime2 = param1 + this.field_y;
        var10Lifetime2 = var42.getTextOriginY(param0, (UiComponent) (this), (byte) -59) + (var42.getTextLayout((UiComponent) (this), (byte) -35).getLayoutHeight(param2) >> 1);
        if (AppletSettingsSupport.field_b == var6Lifetime2) {
          var27 = GameMenuController.field_h[0];
          var11Lifetime2 = var27.field_x << 1;
          var12Lifetime2 = var27.field_r << 1;
          if (this.field_Q != null &&
            var11Lifetime2 <= this.field_Q.field_w &&
            this.field_Q.field_t >= var12Lifetime2) {
            TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_Q = new RgbSprite(var11Lifetime2, var12Lifetime2);
            TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
          }
          var27.drawRotatedAbout(112, 144, var27.field_x << 4, var27.field_r << 4, -this.field_T << 10, 4096);
          AwardListRequest.restoreSavedRasterState(-66);
          this.field_Q.drawAdditive(var9Lifetime2 - (var27.field_x >> 1), -var27.field_r + var10Lifetime2, 256);
          return;
        }
        if (var6Lifetime2 != ArchiveNetworkClient.field_e) {
          if (var6Lifetime2 == LabeledWidgetContainer.field_K) {
            var28 = GameMenuController.field_h[2];
            var28.drawAdditive(var9Lifetime2, var10Lifetime2 - (var28.field_t >> 1), 256);
            return;
          }
          if (SocketConnector.field_b != var6Lifetime2) {
            return;
          }
          var29 = GameMenuController.field_h[1];
          var29.drawAdditive(var9Lifetime2, -(var29.field_t >> 1) + var10Lifetime2, 256);
          return;
        }
        var30 = GameMenuController.field_h[0];
        var16 = var30;
        var11Lifetime3 = var30.field_x << 1;
        var12Lifetime3 = var30.field_r << 1;
        if (this.field_Q == null) {
          this.field_Q = new RgbSprite(var11Lifetime3, var12Lifetime3);
          TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
        } else {
          if (var11Lifetime3 > this.field_Q.field_w) {
            this.field_Q = new RgbSprite(var11Lifetime3, var12Lifetime3);
            TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
          } else {
            if (this.field_Q.field_t >= var12Lifetime3) {
              TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_Q = new RgbSprite(var11Lifetime3, var12Lifetime3);
              TextFieldValidator.pushSpriteRasterTarget(this.field_Q, 45);
            }
          }
        }
        var30.drawRotatedAbout(112, 144, var30.field_x << 4, var30.field_r << 4, -this.field_T << 10, 4096);
        AwardListRequest.restoreSavedRasterState(-66);
        this.field_Q.drawAdditive(var9Lifetime2 - (var30.field_x >> 1), -var30.field_r + var10Lifetime2, 256);
        return;
    }

    final boolean takeFocus(UiComponent param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= -26) {
            return false;
          }
          field_R = (String[]) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("v.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void resetDeclaredStaticReferences(int param0) {
        field_U = (byte[][]) null;
        field_R = null;
        if (param0 != -8011) {
          field_U = (byte[][]) null;
        }
    }

    static {
        field_U = new byte[250][];
    }
}
