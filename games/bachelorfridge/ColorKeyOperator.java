/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ColorKeyOperator extends TextureOperator {
    private int field_k;
    private int field_p;
    private int field_m;
    private int field_l;
    private int[] field_o;
    static String field_n;

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        int var5 = 0;
        int var6 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        var6 = BachelorFridge.field_y;
        try {
          var5 = param2;
          if (var5 == 0) {
            this.field_k = param1.readUnsignedShort((byte) 95);
          } else {
            if (var5 == 1) {
              this.field_p = param1.readUnsignedShort((byte) 54);
            } else {
              if (var5 == 2) {
                this.field_l = param1.readUnsignedShort((byte) 118);
              } else {
                if (var5 == 3) {
                  this.field_m = param1.readUnsignedShort((byte) 108);
                } else {
                  if (var5 == 4) {
                    var4_int = param1.readUnsignedMedium(3);
                    this.field_o[0] = MissileLaunchTileReveal.bitwiseAnd(var4_int, 16711680) << 4;
                    this.field_o[2] = MissileLaunchTileReveal.bitwiseAnd(var4_int, 255) >> 12;
                    this.field_o[1] = MissileLaunchTileReveal.bitwiseAnd(4080, var4_int >> 4);
                  }
                }
              }
            }
          }
          if (param0 != -71) {
            ColorKeyOperator.releaseStatics(-67);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("wla.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    public ColorKeyOperator() {
        super(1, false);
        this.field_k = 409;
        this.field_p = 4096;
        this.field_l = 4096;
        this.field_m = 4096;
        this.field_o = new int[3];
    }

    public static void releaseStatics(int param0) {
        if (param0 != 1) {
          ColorKeyOperator.releaseStatics(110);
        }
        field_n = null;
    }

    final int[][] getColorRow(boolean param0, int param1) {
        int var11 = 0;
        int[][] var3;
        int[] var8;
        int[] var9;
        int[] var10;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int[][] var17;
        int[][] var19;
        int[] var21;
        int[] var24;
        int[] var25;
        int[][] var27;
        int[] var29;
        int[] var32;
        int[] var33;
        int[][] var38;
        int[] var39;
        int[] var40;
        int[] var41;
        int[] var29Lifetime1;
        int[] var32Lifetime1;
        int[] var40Lifetime1;
        var16 = BachelorFridge.field_y;
        var27 = this.field_h.getColorRow(param1, -858);
        var19 = var27;
        var17 = var19;
        var3 = var17;
        if (param0) {
          this.field_k = 28;
        }
        if (this.field_h.field_b) {
          var38 = this.getInputColorRow((byte) -120, 0, param1);
          var39 = var38[0];
          var40 = var38[1];
          var41 = var38[2];
          var29 = var27[0];
          var21 = var29;
          var8 = var21;
          var32 = var27[1];
          var24 = var32;
          var9 = var24;
          var33 = var27[2];
          var25 = var33;
          var10 = var25;
          for (var11 = 0; var11 < AccountRequestField.field_d; var11++) {
            var13 = var39[var11];
            var12 = -this.field_o[0] + var13;
            if (var12 < 0) {
              var12 = -var12;
            }
            if (var12 > this.field_k) {
              var29Lifetime1 = var27[0];
              var32Lifetime1 = var27[1];
              var40Lifetime1 = var38[1];
              var29Lifetime1[var11] = var13;
              var9[var11] = var40Lifetime1[var11];
              var10[var11] = var41[var11];
            } else {
              var29Lifetime1 = var27[0];
              var32Lifetime1 = var27[1];
              var40Lifetime1 = var38[1];
              var14 = var40Lifetime1[var11];
              var12 = -this.field_o[1] + var14;
              if (var12 < 0) {
                var12 = -var12;
              }
              if (this.field_k >= var12) {
                var15 = var41[var11];
                var12 = -this.field_o[2] + var15;
                if (var12 < 0) {
                  var12 = -var12;
                }
                if (var12 > this.field_k) {
                  var29Lifetime1[var11] = var13;
                  var32Lifetime1[var11] = var14;
                  var33[var11] = var15;
                } else {
                  var8[var11] = var13 * this.field_m >> 12;
                  var9[var11] = var14 * this.field_l >> 12;
                  var10[var11] = this.field_p * var15 >> 12;
                }
              } else {
                var29Lifetime1[var11] = var13;
                var32Lifetime1[var11] = var14;
                var10[var11] = var41[var11];
              }
            }
          }
        }
        return var3;
    }

    static {
        field_n = "From <%0>: ";
    }
}
