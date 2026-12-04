/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FlipOperator extends TextureOperator {
    private boolean field_k;
    private boolean field_l;

    final int[][] getColorRow(boolean param0, int param1) {
        int stackIn_4_1 = 0;
        int stackIn_4_2 = 0;
        int stackIn_5_3 = 0;
        int[][] var3;
        int[] var5;
        int[] var6;
        int[] var7;
        int[] var8;
        int[] var9;
        int[] var10;
        int var11;
        int var12;
        int[][] var13;
        int[][] var15;
        int[] var16;
        int[] var17;
        int[] var18;
        int[][] var20;
        int[] var21;
        int[] var22;
        int[] var23;
        int[][] var25;
        var12 = BachelorFridge.field_y;
        var20 = this.field_h.getColorRow(param1, -858);
        var15 = var20;
        var13 = var15;
        var3 = var13;
        if (this.field_h.field_b) {
          stackIn_4_1 = -80;
          stackIn_4_2 = 0;
          if (this.field_l) {
            stackIn_5_3 = -param1 + FridgeFoodItem.field_r;
          } else {
            stackIn_5_3 = param1;
          }
          var25 = this.getInputColorRow((byte) stackIn_4_1, stackIn_4_2, stackIn_5_3);
          var21 = var25[0];
          var16 = var21;
          var5 = var16;
          var22 = var25[1];
          var17 = var22;
          var6 = var17;
          var23 = var25[2];
          var18 = var23;
          var7 = var18;
          var8 = var20[0];
          var9 = var20[1];
          var10 = var20[2];
          if (this.field_k) {
            for (var11 = 0; AccountRequestField.field_d > var11; var11++) {
              var8[var11] = var5[DetonateTimedTileChange.field_r - var11];
              var9[var11] = var6[-var11 + DetonateTimedTileChange.field_r];
              var10[var11] = var7[-var11 + DetonateTimedTileChange.field_r];
            }
          } else {
            for (var11 = 0; var11 < AccountRequestField.field_d; var11++) {
              var8[var11] = var21[var11];
              var9[var11] = var22[var11];
              var10[var11] = var23[var11];
            }
          }
        }
        if (!param0) {
          return var3;
        }
        return (int[][]) null;
    }

    public FlipOperator() {
        super(1, false);
        this.field_k = true;
        this.field_l = true;
    }

    final static void drawMessagePanelFrame(int param0) {
        int var1 = CreatureDetailsPanel.getMessagePanelWidth(26858);
        int var2 = Bzip2State.getMessagePanelHeight((byte) -71);
        if (param0 != -1488922239) {
          return;
        }
        FridgeFoodItem.field_s.drawFrame(var2 + (InterfaceFrameSprites.field_a << 1), 56, -MidiNote.field_v + RaiseSpecial.field_p, HailSpecial.field_s - InterfaceFrameSprites.field_a, var1 + (MidiNote.field_v << 1));
        CreatureDetailsPanel.drawMessagePanelRows(param0 ^ -1488922240);
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int[] var4 = null;
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        int[] var7 = this.field_j.getMonochromeRow(param0, -1);
        int[] var3 = var7;
        if (!this.field_j.field_m) {
        } else {
          var4 = this.getInputMonochromeRow(0, this.field_l ? -param0 + FridgeFoodItem.field_r : param0, (byte) 109);
          if (!this.field_k) {
            ArrayOperations.copy(var4, 0, var7, 0, AccountRequestField.field_d);
          } else {
            for (var5 = 0; AccountRequestField.field_d > var5; var5++) {
              var3[var5] = var4[DetonateTimedTileChange.field_r - var5];
            }
          }
        }
        if (param1 != 0) {
          FlipOperator.drawMessagePanelFrame(13);
        }
        return var3;
    }

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        boolean stackIn_12_1 = false;
        boolean stackIn_16_1 = false;
        boolean stackIn_20_1 = false;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = BachelorFridge.field_y;
        try {
          if (param0 != -71) {
            this.field_k = false;
          }
          var4_int = param2;
          if (0 != var4_int) {
            if (1 != var4_int) {
              if (var4_int == 2) {
                stackIn_20_1 = (param1.readUnsignedByte(16711935) == 1);
                this.field_f = stackIn_20_1;
              }
            } else {
              stackIn_16_1 = (param1.readUnsignedByte(16711935) == 1);
              this.field_l = stackIn_16_1;
            }
          } else {
            stackIn_12_1 = (1 == param1.readUnsignedByte(16711935));
            this.field_k = stackIn_12_1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_24_0 = var4;
          stackIn_24_1 = new StringBuilder().append("oba.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
    }
}
