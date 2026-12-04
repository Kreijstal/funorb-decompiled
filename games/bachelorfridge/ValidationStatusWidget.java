/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends LinkTextWidget {
    static volatile boolean field_K;
    static Sprite[] field_P;
    private int field_Q;
    private Sprite field_N;
    static boolean field_M;
    private FieldValidator field_L;
    private String field_O;

    public static void clearStaticReferences(byte param0) {
        if (param0 > -110) {
          ValidationStatusWidget.clearStaticReferences((byte) 95);
          field_P = null;
          return;
        }
        field_P = null;
    }

    final boolean acquireFocus(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < -78) {
            return false;
          }
          this.getTooltip((byte) 91);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("nf.W(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        try {
          this.field_Q = this.field_Q + 1;
          super.updateMouseOver(param0, param1, param2, param3 ^ 0);
          if (param3 != 20) {
            field_K = false;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nf.O(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final void draw(byte param0, int param1, int param2, int param3) {
        String var5;
        InputValidationResult var6;
        int var14;
        int var7;
        WidgetMetrics var9;
        int var10;
        int var11;
        int var12;
        int var13;
        Sprite var16;
        Sprite var17;
        Sprite var18;
        Sprite var19;
        int var12Lifetime1;
        int var13Lifetime1;
        InputValidationResult var6Lifetime1;
        regionExit1: {
          regionExit2: {
            regionExit3: {
              var14 = BachelorFridge.field_y;
              var6 = this.field_L.getValidationStatus(-19704);
              if (ActiveSoundEffect.field_g != var6 &&
                var6 != IntegerValueNode.field_f) {
                var5 = this.field_L.getValidationMessage((byte) 110);
                if (var5 == null) {
                  var5 = this.field_O;
                  break regionExit3;
                }
                if (!var5.equals(this.text)) {
                  break regionExit2;
                }
                break regionExit1;
              }
              var5 = FlyCaptureFollowupAnimation.field_h;
            }
            if (var5.equals(this.text)) {
              break regionExit1;
            }
          }
          this.text = var5;
          this.rebuildHotspotBounds(21646);
        }
        var7 = -39 / ((param0 + 20) / 54);
        super.draw((byte) 86, param1, param2, param3);
        var6Lifetime1 = this.field_L.getValidationStatus(-19704);
        var9 = (WidgetMetrics) ((Object) this.renderer);
        var10 = param3 + this.x;
        var11 = var9.getTextOriginY((UiWidget) (this), param1, (byte) -54) + (var9.getTextLayout((UiWidget) (this), false).getLayoutHeight(false) >> 1);
        if (var6Lifetime1 == ActiveSoundEffect.field_g) {
          var19 = LobbyConnectionMessages.field_q[0];
          var12 = var19.field_n << 1;
          var13 = var19.field_o << 1;
          if (null == this.field_N) {
            this.field_N = new Sprite(var12, var13);
            ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
          } else {
            if (this.field_N.field_q < var12) {
              this.field_N = new Sprite(var12, var13);
              ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
            } else {
              if (var13 > this.field_N.field_p) {
                this.field_N = new Sprite(var12, var13);
                ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
              } else {
                ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
                SoftwareRasterizer.clear();
              }
            }
          }
          var19.drawRotatedAbout(112, 144, var19.field_n << 4, var19.field_o << 4, -this.field_Q << 10, 4096);
          StartupArchiveState.restoreRasterState(120);
          this.field_N.drawAdditive(-(var19.field_n >> 1) + var10, -var19.field_o + var11, 256);
          return;
        }
        if (var6Lifetime1 != IntegerValueNode.field_f) {
          if (FoodShopPanel.field_f == var6Lifetime1) {
            var16 = LobbyConnectionMessages.field_q[2];
            var16.drawAdditive(var10, var11 - (var16.field_p >> 1), 256);
            return;
          }
          if (var6Lifetime1 == PasswordMaskedTextRenderer.field_u) {
            var17 = LobbyConnectionMessages.field_q[1];
            var17.drawAdditive(var10, -(var17.field_p >> 1) + var11, 256);
          }
          return;
        }
        var18 = LobbyConnectionMessages.field_q[0];
        var12Lifetime1 = var18.field_n << 1;
        var13Lifetime1 = var18.field_o << 1;
        if (null == this.field_N) {
          this.field_N = new Sprite(var12Lifetime1, var13Lifetime1);
          ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
        } else {
          if (this.field_N.field_q < var12Lifetime1) {
            this.field_N = new Sprite(var12Lifetime1, var13Lifetime1);
            ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
          } else {
            if (var13Lifetime1 > this.field_N.field_p) {
              this.field_N = new Sprite(var12Lifetime1, var13Lifetime1);
              ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
            } else {
              ScoringTileFlash.pushSpriteRasterTarget(0, this.field_N);
              SoftwareRasterizer.clear();
            }
          }
        }
        var18.drawRotatedAbout(112, 144, var18.field_n << 4, var18.field_o << 4, -this.field_Q << 10, 4096);
        StartupArchiveState.restoreRasterState(120);
        this.field_N.drawAdditive(-(var18.field_n >> 1) + var10, -var18.field_o + var11, 256);
        return;
    }

    final String getTooltip(byte param0) {
        if (param0 == 16) {
          return null;
        }
        return (String) null;
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, ShuffleAnimation.getOrCreateChatComposerRenderer(false));
        try {
          this.field_L = param0;
          this.field_O = param1;
          this.setBounds(param2, param5, (byte) 59, param4, param3);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    static {
        field_K = true;
    }
}
