/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NormalMapOperator extends TextureOperator {
    private int field_n;
    static Sprite[] field_l;
    static int field_k;
    private boolean field_m;

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        boolean stackIn_9_1 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -71) {
            field_k = -126;
          }
          var4_int = param2;
          if (var4_int == 0) {
            this.field_n = param1.readUnsignedShort((byte) 107);
            return;
          }
          if (var4_int != 1) {
            return;
          }
          stackIn_9_1 = (param1.readUnsignedByte(param0 + 16712006) == 1);
          this.field_m = stackIn_9_1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("qna.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void writeInitialGameServiceRequest(int param0, int param1) {
        BitPacketBuffer var2 = StandardContentDialog.field_fb;
        var2.writeCipheredByte(param0, (byte) 124);
        var2.writeByte(1, param1 ^ param1);
        var2.writeByte(0, param1 ^ 0);
    }

    public static void releaseStatics(byte param0) {
        if (param0 != -106) {
          NormalMapOperator.writeInitialGameServiceRequest(18, -38);
          field_l = null;
          return;
        }
        field_l = null;
    }

    public NormalMapOperator() {
        super(1, false);
        this.field_n = 4096;
        this.field_m = true;
    }

    final int[][] getColorRow(boolean param0, int param1) {
        int[][] var3;
        int[] var5;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        int var20;
        int var21;
        int[][] var22;
        int[][] var23;
        int[][] var29;
        int[] var30;
        int[] var31;
        int[] var32;
        int[] var33;
        int[] var34;
        int[] var35;
        int[] var36;
        int[] var37;
        int[] var38;
        int[] var39;
        int[] var45;
        int[] var46;
        int[] var47;
        int[] var48;
        int[] var49;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var18Lifetime1;
        int var19Lifetime1;
        int var20Lifetime1;
        int[][] var3Lifetime1;
        int[] var5Lifetime1;
        int[][] var22Lifetime1;
        int[][] var23Lifetime1;
        int[][] var29Lifetime1;
        var21 = BachelorFridge.field_y;
        if (!param0) {
          var29 = this.field_h.getColorRow(param1, -858);
          var23 = var29;
          var22 = var23;
          var3 = var22;
          if (!this.field_h.field_b) {
            return var22;
          }
          var46 = this.getInputMonochromeRow(0, FridgeFoodItem.field_r & -1 + param1, (byte) 117);
          var5 = this.getInputMonochromeRow(0, param1, (byte) 106);
          var45 = this.getInputMonochromeRow(0, param1 + 1 & FridgeFoodItem.field_r, (byte) 124);
          var47 = var29[0];
          var48 = var29[1];
          var49 = var29[2];
          for (var10 = 0; AccountRequestField.field_d > var10; var10++) {
            var14 = (var45[var10] - var46[var10]) * this.field_n;
            var15 = (-var5[-1 + var10 & DetonateTimedTileChange.field_r] + var5[var10 + 1 & DetonateTimedTileChange.field_r]) * this.field_n;
            var16 = var15 >> 12;
            var17 = var14 >> 12;
            var18 = var16 * var16 >> 12;
            var19 = var17 * var17 >> 12;
            var20 = (int)(4096.0 * Math.sqrt((double)((float)(4096 + (var19 + var18)) / 4096.0f)));
            if (var20 == 0) {
              var13 = 0;
              var11 = 0;
              var12 = 0;
            } else {
              var12 = var14 / var20;
              var11 = var15 / var20;
              var13 = 16777216 / var20;
            }
            if (this.field_m) {
              var13 = (var13 >> 1) + 2048;
              var12 = (var12 >> 1) + 2048;
              var11 = 2048 + (var11 >> 1);
            }
            var47[var10] = var11;
            var48[var10] = var12;
            var49[var10] = var13;
          }
          return var22;
        }
        this.getColorRow(false, -96);
        var29Lifetime1 = this.field_h.getColorRow(param1, -858);
        var23Lifetime1 = var29Lifetime1;
        var22Lifetime1 = var23Lifetime1;
        var3Lifetime1 = var22Lifetime1;
        if (!this.field_h.field_b) {
          return var22Lifetime1;
        }
        var36 = this.getInputMonochromeRow(0, FridgeFoodItem.field_r & -1 + param1, (byte) 117);
        var31 = var36;
        var5Lifetime1 = this.getInputMonochromeRow(0, param1, (byte) 106);
        var35 = this.getInputMonochromeRow(0, param1 + 1 & FridgeFoodItem.field_r, (byte) 124);
        var30 = var35;
        var37 = var29Lifetime1[0];
        var32 = var37;
        var38 = var29Lifetime1[1];
        var33 = var38;
        var39 = var29Lifetime1[2];
        var34 = var39;
        for (var10Lifetime1 = 0; AccountRequestField.field_d > var10Lifetime1; var10Lifetime1++) {
          var14Lifetime1 = (var35[var10Lifetime1] - var36[var10Lifetime1]) * this.field_n;
          var15Lifetime1 = (-var5Lifetime1[-1 + var10Lifetime1 & DetonateTimedTileChange.field_r] + var5Lifetime1[var10Lifetime1 + 1 & DetonateTimedTileChange.field_r]) * this.field_n;
          var16Lifetime1 = var15Lifetime1 >> 12;
          var17Lifetime1 = var14Lifetime1 >> 12;
          var18Lifetime1 = var16Lifetime1 * var16Lifetime1 >> 12;
          var19Lifetime1 = var17Lifetime1 * var17Lifetime1 >> 12;
          var20Lifetime1 = (int)(4096.0 * Math.sqrt((double)((float)(4096 + (var19Lifetime1 + var18Lifetime1)) / 4096.0f)));
          if (var20Lifetime1 == 0) {
            var13Lifetime1 = 0;
            var11Lifetime1 = 0;
            var12Lifetime1 = 0;
          } else {
            var12Lifetime1 = var14Lifetime1 / var20Lifetime1;
            var11Lifetime1 = var15Lifetime1 / var20Lifetime1;
            var13Lifetime1 = 16777216 / var20Lifetime1;
          }
          if (this.field_m) {
            var13Lifetime1 = (var13Lifetime1 >> 1) + 2048;
            var12Lifetime1 = (var12Lifetime1 >> 1) + 2048;
            var11Lifetime1 = 2048 + (var11Lifetime1 >> 1);
          }
          var37[var10Lifetime1] = var11Lifetime1;
          var38[var10Lifetime1] = var12Lifetime1;
          var39[var10Lifetime1] = var13Lifetime1;
        }
        return var22Lifetime1;
    }

    static {
    }
}
