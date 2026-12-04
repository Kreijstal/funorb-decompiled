/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IconButtonMenuScreen extends GameMenuScreen {
    static long field_j;
    static PcmSample[] field_i;
    static int field_g;
    static UiComponent field_h;

    final static void drawMoveTooltip(int param0, boolean param1, int param2, MoveDefinition param3, int param4, int param5, int param6, boolean param7, double param8) {
        int stackIn_4_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_21_1 = 0;
        int stackIn_21_2 = 0;
        int stackIn_22_3 = 0;
        int stackIn_24_1 = 0;
        int stackIn_25_2 = 0;
        RuntimeException stackIn_56_0 = null;
        StringBuilder stackIn_56_1 = null;
        String stackIn_57_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        String var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        String var23 = null;
        String var24 = null;
        String var25 = null;
        int var26 = 0;
        String var27 = null;
        var26 = BachelorFridge.field_y;
        try {
          var27 = param3.getMoveName((byte) 37);
          var11 = param3.description;
          stackIn_4_0 = (param3.kind != 1) ? 0 : 1;
          var12 = stackIn_4_0;
          var13 = 0;
          if (var12 != 0) {
            stackIn_10_0 = (param3.field_g > 0) ? 1 : 0;
          } else {
            stackIn_10_0 = 0;
          }
          var14 = stackIn_10_0;
          if (var12 != 0) {
            stackIn_16_0 = (((BasicMoveDefinition) (param3)).field_u != 0) ? 1 : 0;
          } else {
            stackIn_16_0 = 0;
          }
          var15 = stackIn_16_0;
          var16 = 10 + CreatureActor.field_h.maxLineWidth(var11, 200);
          stackIn_19_0 = (var14 == 0) ? 0 : 10;
          stackIn_21_1 = CreatureActor.field_h.measureWrappedHeight(var11, 200, var13);
          stackIn_21_2 = CreatureActor.field_h.field_F;
          if (var12 != 0) {
            stackIn_22_3 = 2;
          } else {
            stackIn_22_3 = 1;
          }
          stackIn_24_1 = stackIn_21_1 + (stackIn_21_2 << stackIn_22_3);
          if (var15 != 0) {
            stackIn_25_2 = CreatureActor.field_h.field_F;
          } else {
            stackIn_25_2 = 0;
          }
          var17 = stackIn_19_0 + (stackIn_24_1 + stackIn_25_2);
          if (param7 ||
            param1) {
            var17 = var17 + CreatureActor.field_h.field_F;
          }
          if (param5 < param2 + var16 + param4) {
            param4 = param4 + (param5 - 20 - (param4 + var16));
          }
          if (param6 + var17 > param0) {
            param6 = param6 + (param0 + (-param6 - var17));
          }
          SoftwareRasterizer.fillRoundedRectangleAlpha(param4 + 13, param6, 6 + var16, var17, 10, 65793, 192);
          CreatureActor.field_h.drawText(var27, 20 + param4, 16 + param6, 0, -1);
          CreatureActor.field_h.drawParagraph(var11, param4 + 20, param6 + 24, 200, 200, 0, -1, 0, 0, var13);
          var18 = CreatureActor.field_h.measureWrappedHeight(var11, 200, 0);
          if (var12 != 0) {
            var19 = ((BasicMoveDefinition) (param3)).field_q;
            var20 = ((BasicMoveDefinition) (param3)).field_u;
            if (var19 >= 0) {
              var19 = (int)((double)var19 * param8);
            }
            var21 = param3.field_g;
            var22 = 40 + (param6 + var18);
            var23 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{String.valueOf(var19)}, DamageAmountLabelState.field_a);
            var24 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{CreatureStatusEffectEntry.field_g[var20]}, ModalDialog.field_D);
            var25 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{Integer.toString(var21 - 1)}, FridgeFoodIconWidget.field_xb);
            CreatureActor.field_h.drawText(var23, param4 + 20, var22, 0, -1);
            if (var20 != 0) {
              var22 = var22 + CreatureActor.field_h.field_F;
              CreatureActor.field_h.drawText(var24, param4 + 20, var22, 0, -1);
            }
            if (var21 > 0) {
              CreatureActor.field_h.drawText(var25, 20 + param4, CreatureActor.field_h.field_F + var22, 0, -1);
            }
            if (!param7) {
              if (param1) {
                CreatureActor.field_h.drawText(FullHealEvent.field_r, 20 + param4, CreatureActor.field_h.field_F + var22, 2, -1);
              }
            } else {
              CreatureActor.field_h.drawText(QuickChatLobbyMessages.field_n, 20 + param4, CreatureActor.field_h.field_F * 2 + var22, 2, -1);
            }
          } else {
            if (param7) {
              CreatureActor.field_h.drawText(QuickChatLobbyMessages.field_n, 20 + param4, var18 + CreatureActor.field_h.field_F + ((CreatureActor.field_h.field_F << 1) + (-4 + param6)), 2, -1);
            } else {
              if (param1) {
                CreatureActor.field_h.drawText(FullHealEvent.field_r, param4 + 20, var18 + CreatureActor.field_h.field_F + param6 + (-4 + (CreatureActor.field_h.field_F << 1)), 2, -1);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_56_0 = var10;
          stackIn_56_1 = new StringBuilder().append("bi.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_57_2 = "null";
          } else {
            stackIn_57_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_56_0), ((StringBuilder) (Object) stackIn_56_1).append(stackIn_57_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    public static void releaseIconMenuStatics(byte param0) {
        field_h = null;
        if (param0 != -97) {
          IconButtonMenuScreen.drawMoveTooltip(8, true, 97, (MoveDefinition) null, -49, 70, 87, true, 1.3991795379432221);
        }
        field_i = null;
    }

    final static void showClientMessagePanel(int param0) {
        if (param0 != 2) {
          IconButtonMenuScreen.drawMoveTooltip(49, true, -128, (MoveDefinition) null, 0, 127, 48, false, -0.8479634019263611);
        }
        DirectionalCreatureSpriteReveal.field_m.closeAllDialogs((byte) -66);
        if (null == FridgeViewProgressState.field_d) {
          FridgeViewProgressState.field_d = new ProgressDialog(DirectionalCreatureSpriteReveal.field_m, AnimationNode.field_i);
        }
        DirectionalCreatureSpriteReveal.field_m.showDialog((UiWidget) (FridgeViewProgressState.field_d), (byte) 111);
    }

    void drawMenuButton(boolean param0, int param1, int param2) {
        int var10 = 0;
        Sprite var11 = this.getButtonIcon(param1, (byte) 74);
        int var5 = this.canUseMenuButton(param1, param2 + 26891) ? 1 : 0;
        String var6 = this.getMenuButtonLabel(false, BufferedSocket.field_b[this.field_b][param1]);
        PalettedBitmapFont var7 = EmbossOperator.field_n;
        int var8 = var5 != 0 ? !param0 ? 9 : 10 : 8;
        int var9 = this.getButtonLeft(param1, true) + this.getButtonRight(param1, 40) >> 1;
        if (param2 == 0) {
          var10 = this.getButtonTop(param1, (byte) -81) + (this.getButtonHeight(-26, param1) >> 1);
          if (var5 != 0) {
            var11.draw(-(var11.field_n >> 1) + var9, -22 + var10);
          } else {
            var11.drawTransparentWithIntensity(-(var11.field_n >> 1) + var9, -22 + var10, 128);
          }
          ((BitmapFont) ((Object) var7)).drawCentred(var6, var9, var10 + 6, var8, -1);
          return;
        }
    }

    final void drawMenuBackground(int param0) {
        super.drawMenuBackground(param0);
        SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
        ByteStorage.field_e.draw(-5, 0);
    }

    IconButtonMenuScreen(int param0) {
        super(param0);
    }

    abstract Sprite getButtonIcon(int param0, byte param1);

    static {
        field_i = new PcmSample[2];
    }
}
