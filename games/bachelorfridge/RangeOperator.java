/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RangeOperator extends TextureOperator {
    private int field_n;
    static String field_m;
    private int field_p;
    static int field_l;
    static int field_k;
    private int field_o;

    final int[][] getColorRow(boolean param0, int param1) {
        int[][] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int[] var31 = null;
        int[] var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        int var11 = 0;
        int var12 = BachelorFridge.field_y;
        int[][] var20 = this.field_h.getColorRow(param1, -858);
        int[][] var15 = var20;
        int[][] var13 = var15;
        int[][] var3 = var13;
        if (param0) {
          field_k = -38;
        }
        if (this.field_h.field_b) {
          var28 = this.getInputColorRow((byte) -101, 0, param1);
          var29 = var28[0];
          var30 = var28[1];
          var31 = var28[2];
          var8 = var20[0];
          var9 = var20[1];
          var10 = var20[2];
          for (var11 = 0; AccountRequestField.field_d > var11; var11++) {
            var8[var11] = (this.field_n * var29[var11] >> 12) + this.field_o;
            var9[var11] = this.field_o + (this.field_n * var30[var11] >> 12);
            var10[var11] = this.field_o + (var31[var11] * this.field_n >> 12);
          }
        }
        return var13;
    }

    public static void releaseStatics(boolean param0) {
        field_m = null;
        if (param0) {
          RangeOperator.releaseStatics(true);
        }
    }

    final void finishDecoding(byte param0) {
        this.field_n = this.field_p - this.field_o;
        if (param0 != -68) {
          field_k = 76;
        }
    }

    public RangeOperator() {
        super(1, false);
        this.field_n = 2048;
        this.field_p = 3072;
        this.field_o = 1024;
    }

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        boolean stackIn_11_1 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = BachelorFridge.field_y;
        try {
          var4_int = param2;
          if (0 == var4_int) {
            this.field_o = param1.readUnsignedShort((byte) 98);
          } else {
            if (var4_int != 1) {
              if (2 == var4_int) {
                stackIn_11_1 = (param1.readUnsignedByte(16711935) == 1);
                this.field_f = stackIn_11_1;
              }
            } else {
              this.field_p = param1.readUnsignedShort((byte) 45);
            }
          }
          if (param0 != -71) {
            field_l = -88;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("ef.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int[] var4 = null;
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        if (param1 != 0) {
          this.field_o = 69;
        }
        int[] var7 = this.field_j.getMonochromeRow(param0, -1);
        int[] var3 = var7;
        if (this.field_j.field_m) {
          var4 = this.getInputMonochromeRow(0, param0, (byte) 122);
          for (var5 = 0; var5 < AccountRequestField.field_d; var5++) {
            var7[var5] = (var4[var5] * this.field_n >> 12) + this.field_o;
          }
        }
        return var3;
    }

    static {
        field_m = "<%0> might change the options - wait and see.";
        field_l = -1;
    }
}
