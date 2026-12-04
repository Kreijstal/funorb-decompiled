/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SliderTickRenderer implements WidgetRenderer {
    private BitmapFont field_a;
    private int field_b;
    private int field_c;
    static boolean field_h;
    private int field_g;
    private int field_d;
    private int field_e;
    private int field_f;

    final static void sendEditedGameOptions(int param0, int param1) {
        int var4 = 0;
        BitPacketBuffer var2 = StandardContentDialog.field_fb;
        int var4Lifetime1;
        var2.writeCipheredByte(param1, (byte) 113);
        var2.position = var2.position + 1;
        int var3 = var2.position;
        var2.writeByte(5, 0);
        if (param0 > -107) {
          field_h = false;
          var2.writeByte(SnowAnimation.field_w.field_Pb, 0);
          var4 = (SnowAnimation.field_w.field_Lb << 6) + SnowAnimation.field_w.field_Kb;
          var2.writeByte(var4, 0);
          var2.writeBytes(0, -77, SnowAnimation.field_w.field_Eb.length, SnowAnimation.field_w.field_Eb);
          var2.writeLengthByte((byte) -32, -var3 + var2.position);
          return;
        }
        var2.writeByte(SnowAnimation.field_w.field_Pb, 0);
        var4Lifetime1 = (SnowAnimation.field_w.field_Lb << 6) + SnowAnimation.field_w.field_Kb;
        var2.writeByte(var4Lifetime1, 0);
        var2.writeBytes(0, -77, SnowAnimation.field_w.field_Eb.length, SnowAnimation.field_w.field_Eb);
        var2.writeLengthByte((byte) -32, -var3 + var2.position);
    }

    final static void updateStartupPanelLayout(int param0, int param1) {
        PasswordMaskedTextRenderer.positionStartupPanel(param1, (byte) -111);
        if (param0 != -14305) {
          field_h = false;
        }
    }

    final static void loadFridgeInstructionArtwork(ResourceArchive param0, boolean param1) {
        try {
          ArenaOverlaySpriteAndLabelState.field_b = new Sprite(param0.getFileByName((byte) 123, "dirty-floor.jpg", ""), (java.awt.Component) ((Object) TBomberAnimation.field_y));
          if (!param1) {
            field_h = true;
          }
          FridgeTutorialAndAssetState.field_n = new Sprite(param0.getFileByName((byte) 123, "instr_fridge_view.jpg", ""), (java.awt.Component) ((Object) TBomberAnimation.field_y));
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bka.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        int var10 = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        DiscreteSliderWidget var12 = null;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var11 = BachelorFridge.field_y;
        try {
          if (param1 instanceof DiscreteSliderWidget) {
            stackIn_4_0 = (UiWidget) (param1);
          } else {
            stackIn_4_0 = null;
          }
          var12 = (DiscreteSliderWidget) (stackIn_4_0);
          if (var12 == null) {
          }
          SoftwareRasterizer.fillRectangle(param0 + param1.x, param1.y + param3, param1.width, param1.height, this.field_g);
          var7 = -(2 * var12.field_A) + param1.width;
          var8 = var12.field_A + param0 + param1.x;
          var9 = param3 - (-param1.y - var12.field_D);
          SoftwareRasterizer.drawLine(var8, var9, var8 + var7, var9, this.field_f);
          if (param2 != 32679) {
            return;
          }
          for (var10 = -1 + var12.getSliderStopCount(param2 ^ 32677); var10 >= 0; var10--) {
            SoftwareRasterizer.fillCircle(var8 + var12.getSliderStopValue(var10, -1) * var7 / var12.getSliderMaximum(param2 - 32679), var9, this.field_e, this.field_c);
          }
          if (this.field_a == null) {
            return;
          }
          this.field_a.drawCentred(var12.text, var8 + var7 / 2, var12.field_D + (var9 + this.field_a.field_F), this.field_d, this.field_b);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("bka.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    SliderTickRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_g = param4;
          this.field_d = param1;
          this.field_c = param6;
          this.field_b = param2;
          this.field_f = param3;
          this.field_e = param5;
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bka.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
    }
}
