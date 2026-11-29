/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class BrickPatternTextureOperation extends TextureOperation {
    private int field_B;
    private int[][] field_z;
    private int field_C;
    private int[] field_v;
    private int field_w;
    static String field_E;
    private int field_y;
    private int field_t;
    private int field_A;
    private int field_D;
    private int[][] field_H;
    private int field_s;
    private int field_F;
    private int field_u;
    private int field_x;

    final static String getDiscardResultsPromptSuffix(boolean param0, int param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param3) {
          var4 += 4;
        }
        if (param0) {
          var4 += 2;
        }
        if (param1 != 2) {
          BrickPatternTextureOperation.clearStaticReferences(true);
        }
        if (param2) {
          var4++;
        }
        return AccountServiceResult.field_f[var4];
    }

    private final void buildBrickPattern(boolean param0) {
        int var5 = 0;
        int[] stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        int stackIn_15_2 = 0;
        int var3;
        int var4;
        int var6;
        int var7;
        int var8;
        int var9;
        Random var10;
        Random var11;
        int var6Lifetime1;
        int var7Lifetime1;
        var9 = Torquing.field_u;
        var10 = new Random((long)this.field_w);
        var11 = var10;
        this.field_y = 4096 / this.field_s;
        this.field_F = 4096 / this.field_w;
        this.field_A = this.field_t / 2;
        var3 = this.field_y / 2;
        this.field_H = new int[this.field_w][this.field_s];
        var4 = this.field_F / 2;
        this.field_z = new int[this.field_w][1 + this.field_s];
        if (param0) {
          this.field_x = 70;
        }
        this.field_v = new int[1 + this.field_w];
        this.field_v[0] = 0;
        for (var5 = 0; var5 < this.field_w; var5++) {
          if (var5 > 0) {
            var6 = this.field_F;
            var7 = (RadialSelectorWidget.nextBoundedRandomInt(4096, (byte) 127, var11) - 2048) * this.field_D >> 12;
            var6 = var6 + (var4 * var7 >> 12);
            this.field_v[var5] = var6 + this.field_v[var5 - 1];
          }
          this.field_z[var5][0] = 0;
          for (var6Lifetime1 = 0; var6Lifetime1 < this.field_s; var6Lifetime1++) {
            if (var6Lifetime1 > 0) {
              var7Lifetime1 = this.field_y;
              var8 = (-2048 + RadialSelectorWidget.nextBoundedRandomInt(4096, (byte) 127, var11)) * this.field_C >> 12;
              var7Lifetime1 = var7Lifetime1 + (var3 * var8 >> 12);
              this.field_z[var5][var6Lifetime1] = var7Lifetime1 + this.field_z[var5][-1 + var6Lifetime1];
            }
            stackIn_14_0 = this.field_H[var5];
            stackIn_14_1 = var6Lifetime1;
            if (this.field_x > 0) {
              stackIn_15_2 = -RadialSelectorWidget.nextBoundedRandomInt(this.field_x, (byte) 121, var10) + 4096;
            } else {
              stackIn_15_2 = 4096;
            }
            stackIn_14_0[stackIn_14_1] = stackIn_15_2;
          }
          this.field_z[var5][this.field_s] = 4096;
        }
        this.field_v[this.field_w] = 4096;
    }

    final void postDecode(byte param0) {
        this.buildBrickPattern(false);
        if (param0 < 123) {
          BrickPatternTextureOperation.getDiscardResultsPromptSuffix(true, -8, false, false);
        }
    }

    final void decodeParameter(PacketBuffer param0, int param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = Torquing.field_u;
        try {
          if (param1 != 35) {
            return;
          }
          var4_int = param2;
          if (0 != var4_int) {
            if (var4_int == 1) {
              this.field_w = param0.readUnsignedByte((byte) -101);
            } else {
              if (var4_int == 2) {
                this.field_C = param0.readUnsignedShort(7088);
              } else {
                if (var4_int == 3) {
                  this.field_D = param0.readUnsignedShort(param1 ^ 7059);
                } else {
                  if (var4_int == 4) {
                    this.field_u = param0.readUnsignedShort(7088);
                  } else {
                    if (var4_int != 5) {
                      if (6 == var4_int) {
                        this.field_t = param0.readUnsignedShort(7088);
                      } else {
                        if (var4_int == 7) {
                          this.field_x = param0.readUnsignedShort(7088);
                        }
                      }
                    } else {
                      this.field_B = param0.readUnsignedShort(7088);
                    }
                  }
                }
              }
            }
          } else {
            this.field_s = param0.readUnsignedByte((byte) -101);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_25_0 = var4;
          stackIn_25_1 = new StringBuilder().append("qn.H(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_E = null;
        if (param0) {
          BrickPatternTextureOperation.clearStaticReferences(true);
        }
    }

    public BrickPatternTextureOperation() {
        super(0, true);
        this.field_B = 0;
        this.field_t = 81;
        this.field_D = 204;
        this.field_C = 409;
        this.field_w = 8;
        this.field_u = 1024;
        this.field_s = 4;
        this.field_x = 1024;
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        int var4 = 0;
        int stackIn_15_0 = 0;
        int stackIn_24_0 = 0;
        int[] var3;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int[] var18;
        int[] var19;
        var17 = Torquing.field_u;
        var19 = this.field_l.getRow(param1, 25657);
        var18 = var19;
        var3 = var18;
        if (param0 < 86) {
          this.field_s = -48;
        }
        if (this.field_l.field_b) {
          var7 = 0;
          for (var9 = ByteStorage.field_a[param1] + this.field_B; 0 > var9; var9 += 4096) {
          }
          while (var9 > 4096) {
            var9 -= 4096;
          }
          while (this.field_w > var7) {
            if (this.field_v[var7] <= var9) {
              var7++;
              continue;
            }
            break;
          }
          var11 = -1 + var7;
          stackIn_15_0 = ((var7 & 1) != 0) ? 0 : 1;
          var12 = stackIn_15_0;
          var15 = this.field_v[var7];
          var16 = this.field_v[-1 + var7];
          if (this.field_A + var16 < var9 &&
            -this.field_A + var15 > var9) {
            for (var4 = 0; var4 < AccountValidationSupport.field_c; var4++) {
              if (var12 != 0) {
                stackIn_24_0 = this.field_u;
              } else {
                stackIn_24_0 = -this.field_u;
              }
              var5 = stackIn_24_0;
              var6 = 0;
              for (var8 = (this.field_y * var5 >> 12) + IntrusiveNode.field_b[var4]; var8 < 0; var8 += 4096) {
              }
              while (var8 > 4096) {
                var8 -= 4096;
              }
              while (this.field_s > var6) {
                if (this.field_z[var11][var6] <= var8) {
                  var6++;
                  continue;
                }
                break;
              }
              var10 = -1 + var6;
              var13 = this.field_z[var11][var10];
              var14 = this.field_z[var11][var6];
              if (var13 + this.field_A < var8 &&
                -this.field_A + var14 > var8) {
                var3[var4] = this.field_H[var11][var10];
              } else {
                var19[var4] = 0;
              }
            }
          } else {
            ArrayBlockSupport.fillInts(var19, 0, AccountValidationSupport.field_c, 0);
          }
        }
        return var3;
    }

    static {
        field_E = "Confirm Email:";
    }
}
