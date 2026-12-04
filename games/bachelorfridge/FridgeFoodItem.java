/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FridgeFoodItem {
    static FixedCapacityNodeCache field_o;
    private int field_k;
    int field_e;
    boolean field_f;
    int field_m;
    int field_h;
    CreatureTableEntry field_d;
    int field_b;
    boolean field_a;
    static int[] field_l;
    int field_j;
    static int field_r;
    private int field_q;
    static IndexedSprite field_i;
    static InterfaceFrameSprites field_s;
    int field_p;
    static double[] field_c;
    int field_n;
    boolean field_g;

    final void randomizeMouldPattern(byte param0) {
        int discarded$0 = 0;
        if (param0 >= -13) {
          discarded$0 = this.getGridPixelY(95);
        }
        this.field_k = DiveBomberAnimation.nextIntBelowBound(100, BattleSoundAndDisarmState.field_a, -2147483648);
        this.field_q = DiveBomberAnimation.nextIntBelowBound(100, BattleSoundAndDisarmState.field_a, -2147483648);
    }

    public static void releaseStatics(int param0) {
        if (param0 <= 102) {
          field_c = (double[]) null;
        }
        field_l = null;
        field_c = null;
        field_s = null;
        field_o = null;
        field_i = null;
    }

    final void drawFoodItem(boolean param0, int param1) {
        int var4;
        var4 = BachelorFridge.field_y;
        if (this.field_a) {
          RemoveDefeatedCreatureEffect.field_m.drawRotated(0, 20 + this.field_j, 36 + (this.field_p + param1), -1049413117, (-this.field_b + 1024) * 4);
        }
        ScaledSpriteRasterizer.drawScaledSprite(WhiteNoiseOperator.field_k, param1 + 16 + this.field_p, 4 + this.field_j, 48, 28);
        if (this.field_a) {
          if (this.field_b == 0) {
            MouldyFoodIconState.field_c[this.field_e].draw(16 + this.field_p + param1, -22 + this.field_j);
          } else {
            PerlinNoiseOperator.field_y[this.field_e].draw(param1 + (16 + this.field_p), -22 + this.field_j);
            if (256 - (this.field_b >> 2) > 0) {
              FoodMouldRenderer.copyMaskedFoodMouldPixels(this.field_j - 22, PerlinNoiseOperator.field_y[this.field_e], -(this.field_b >> 2) + 256, this.field_k, EmailLoginLabelState.field_d, this.field_q, -26512, param1 + this.field_p + 16);
            }
            if (0 < -(this.field_b >> 1) + 256) {
              FoodMouldRenderer.copyMaskedFoodMouldPixels(-22 + this.field_j, PerlinNoiseOperator.field_y[this.field_e], -(this.field_b >> 1) + 256, this.field_k, SauceOfFlameAnimation.field_y, this.field_q, -26512, param1 + (16 + this.field_p));
            }
          }
        } else {
          PassiveMoveDefinition.field_n[this.field_e].draw(this.field_p + 16 + param1, this.field_j - 22);
        }
        if (param0) {
          this.checkFoodItemLayoutGuard(true);
        }
    }

    private final int getGridPixelY(int param0) {
        int var2 = -117 % ((param0 - 8) / 58);
        return this.field_m * 39 + 84;
    }

    final void advanceFoodSpoilage(int param0) {
        if (param0 != 24981) {
          this.field_b = -103;
        }
        if (!FridgeViewProgressState.field_a) {
          return;
        }
        this.field_b = this.field_b - 1;
        if (this.field_b < 0) {
          this.field_b = 0;
        }
        if (this.field_b == 512) {
          Crc32Table.handleCurrentTutorialEvent(8, (byte) -44);
        }
        if (this.field_f) {
          if (this.field_n > 0) {
            this.field_n = this.field_n - 1;
          }
          if (this.field_n < 0) {
            this.field_n = 0;
          }
        }
    }

    final void checkFoodItemLayoutGuard(boolean param0) {
        if (!param0) {
          this.field_p = -25;
        }
    }

    private final int getGridPixelX(int param0) {
        int var2 = 69 / ((77 - param0) / 42);
        return 10 + this.field_h * 56;
    }

    final static void sortAndLimitRankingRows(int param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = BachelorFridge.field_y;
        try {
          BacteriumVerticalStepAnimation.sortRankingRowRange(param1, HslAdjustOperator.field_u, DirectionalCreatureParticleSweep.field_l, true, StatisticsBoundsAndArchiveErrors.field_a, param0 - 2392, 0);
          if (param0 != 8766) {
            FridgeFoodItem.sortAndLimitRankingRows(127, 20);
          }
          for (var2_int = 0; var2_int < DirectionalCreatureParticleSweep.field_l; var2_int++) {
            EmbossOperator.field_k[var2_int + param1] = var2_int;
          }
          BacteriumVerticalStepAnimation.sortRankingRowRange(param1 + param1, AccountRequestState.field_c, param1 + DirectionalCreatureParticleSweep.field_l, false, ScavengerSpecial.field_r, 6374, param1);
          if (param1 < DirectionalCreatureParticleSweep.field_l) {
            DirectionalCreatureParticleSweep.field_l = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "it.B(" + param0 + ',' + param1 + ')');
        }
    }

    FridgeFoodItem(int param0, int param1, int param2) {
        this.field_a = true;
        this.field_e = param2;
        this.field_m = param1;
        this.field_h = param0;
        this.field_d = FoodDefinitionTableState.field_h[this.field_e];
        this.field_p = this.getGridPixelX(120);
        this.field_j = this.getGridPixelY(-97);
        this.field_b = 1024;
    }

    FridgeFoodItem(PacketBuffer param0) {
        this.field_a = true;
        try {
          this.field_e = param0.readUnsignedByte(16711935);
          this.field_h = param0.readUnsignedByte(16711935);
          this.field_m = param0.readUnsignedByte(16711935);
          this.field_d = FoodDefinitionTableState.field_h[this.field_e];
          this.field_p = this.getGridPixelX(-19);
          this.field_j = this.getGridPixelY(98);
          this.field_b = param0.readUnsignedShort((byte) 87);
          this.field_a = param0.readUnsignedByte(16711935) == 1 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "it.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = new FixedCapacityNodeCache(16);
        field_c = new double[]{50.0, 100.0, 120.0, 140.0, 160.0, 200.0};
    }
}
