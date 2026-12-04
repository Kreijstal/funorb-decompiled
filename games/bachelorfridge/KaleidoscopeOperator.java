/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KaleidoscopeOperator extends TextureOperator {
    static Sprite field_k;

    private final void mapKaleidoscopeCoordinates(int param0, int param1, int param2) {
        int var4;
        int var5;
        float var6;
        int var7;
        var7 = BachelorFridge.field_y;
        var4 = MaskBlendOperator.field_k[param2];
        var5 = ShapeRasterState.field_f[param1];
        if (param0 != 1) {
          return;
        }
        var6 = (float)Math.atan2((double)(-2048 + var4), (double)(-2048 + var5));
        if ((double)var6 >= -3.141592653589793 &&
          (double)var6 <= -2.356194490192345) {
          AttackUpAllEvent.field_s = param1;
          ArchiveSourceManager.field_g = param2;
        } else if (-1.5707963267948966 >= (double)var6 &&
          -2.356194490192345 <= (double)var6) {
          AttackUpAllEvent.field_s = param2;
          ArchiveSourceManager.field_g = param1;
        } else if (-0.7853981633974483 >= (double)var6 &&
          -1.5707963267948966 <= (double)var6) {
          ArchiveSourceManager.field_g = -param1 + AccountRequestField.field_d;
          AttackUpAllEvent.field_s = param2;
        } else if (var6 <= 0.0f &&
          (double)var6 >= -0.7853981633974483) {
          ArchiveSourceManager.field_g = param2;
          AttackUpAllEvent.field_s = IconButtonMenuScreen.field_g - param1;
        } else if (0.0f <= var6 &&
          0.7853981633974483 >= (double)var6) {
          AttackUpAllEvent.field_s = IconButtonMenuScreen.field_g - param1;
          ArchiveSourceManager.field_g = -param2 + AccountRequestField.field_d;
        } else if (0.7853981633974483 <= (double)var6 &&
          (double)var6 <= 1.5707963267948966) {
          ArchiveSourceManager.field_g = -param1 + AccountRequestField.field_d;
          AttackUpAllEvent.field_s = -param2 + IconButtonMenuScreen.field_g;
        } else if (1.5707963267948966 <= (double)var6 &&
          (double)var6 <= 2.356194490192345) {
          AttackUpAllEvent.field_s = -param2 + IconButtonMenuScreen.field_g;
          ArchiveSourceManager.field_g = param1;
        } else {
          if ((double)var6 >= 2.356194490192345 &&
            (double)var6 <= 3.141592653589793) {
            ArchiveSourceManager.field_g = -param2 + AccountRequestField.field_d;
            AttackUpAllEvent.field_s = param1;
          }
        }
        ArchiveSourceManager.field_g = ArchiveSourceManager.field_g & DetonateTimedTileChange.field_r;
        AttackUpAllEvent.field_s = AttackUpAllEvent.field_s & FridgeFoodItem.field_r;
    }

    final int[][] getColorRow(boolean param0, int param1) {
        int[] var4 = null;
        int[] var5 = null;
        int[] var6 = null;
        int var7 = 0;
        int[][] var14 = null;
        int var9 = BachelorFridge.field_y;
        if (param0) {
          this.getColorRow(false, -63);
        }
        int[][] var13 = this.field_h.getColorRow(param1, -858);
        int[][] var11 = var13;
        int[][] var10 = var11;
        int[][] var3 = var10;
        if (this.field_h.field_b) {
          var4 = var13[0];
          var5 = var13[1];
          var6 = var13[2];
          for (var7 = 0; var7 < AccountRequestField.field_d; var7++) {
            this.mapKaleidoscopeCoordinates(1, param1, var7);
            var14 = this.getInputColorRow((byte) -91, 0, AttackUpAllEvent.field_s);
            var4[var7] = var14[0][ArchiveSourceManager.field_g];
            var5[var7] = var14[1][ArchiveSourceManager.field_g];
            var6[var7] = var14[2][ArchiveSourceManager.field_g];
          }
        }
        return var10;
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int var4 = 0;
        int[] var5 = null;
        int var6 = BachelorFridge.field_y;
        if (param1 != 0) {
          this.getColorRow(false, 106);
        }
        int[] var7 = this.field_j.getMonochromeRow(param0, -1);
        int[] var3 = var7;
        if (this.field_j.field_m) {
          for (var4 = 0; AccountRequestField.field_d > var4; var4++) {
            this.mapKaleidoscopeCoordinates(param1 ^ 1, param0, var4);
            var5 = this.getInputMonochromeRow(0, AttackUpAllEvent.field_s, (byte) 118);
            var7[var4] = var5[ArchiveSourceManager.field_g];
          }
        }
        return var3;
    }

    public static void releaseStatics(int param0) {
        if (param0 <= 87) {
          return;
        }
        field_k = null;
    }

    public KaleidoscopeOperator() {
        super(1, false);
    }

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        PacketBuffer var5 = null;
        boolean stackIn_5_1 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param2 == 0) {
            stackIn_5_1 = (param1.readUnsignedByte(param0 + 16712006) == 1);
            this.field_f = stackIn_5_1;
          }
          if (param0 != -71) {
            var5 = (PacketBuffer) null;
            this.decodeParameter((byte) 63, (PacketBuffer) null, 61);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("aea.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
    }
}
