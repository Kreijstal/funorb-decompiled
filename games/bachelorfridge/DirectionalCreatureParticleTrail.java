/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DirectionalCreatureParticleTrail extends CreatureOverlayEffect {
    private double field_m;
    private int field_i;
    private IntrusiveDeque field_n;
    static int field_l;
    private int field_j;
    private double field_k;

    private final int[] getParticleTrailOffset(int param0) {
        if (param0 <= 31) {
          field_l = -48;
        }
        int[] var3 = new int[2];
        int[] var2 = var3;
        var3[1] = (int)(this.field_m * (double)(128 - this.field_g * 2));
        var3[0] = (int)(this.field_k * (double)(128 - this.field_g * 2));
        return var3;
    }

    final void drawCreatureOverlay(int param0, int param1, int param2) {
        if (param1 != 25415) {
          return;
        }
        ArenaBoardLayout.drawDirectionalParticleSprites(65280, param2, 100, this.field_n, param1 + 265923678, param0);
    }

    final boolean advanceCreatureOverlay(int param0) {
        int var2 = 0;
        double var3 = 0.0;
        int[] var13 = null;
        int var6 = 0;
        int var7 = 0;
        DirectionalBattleParticle var8 = null;
        int var9 = BachelorFridge.field_y;
        int fieldTemp$0 = this.field_g - 1;
        this.field_g = this.field_g - 1;
        if (fieldTemp$0 <= 0) {
          return false;
        }
        if (param0 > 0) {
          this.advanceCreatureOverlay(-70);
        }
        if (!(this.field_g <= 32)) {
          for (var2 = 0; var2 < 2; var2++) {
            var3 = -(3.141592653589793 * (double)((DiveBomberAnimation.nextIntBelowBound(50, this.field_f, -2147483648) + 50 * (-1 + this.field_j)) * 2) / 200.0 - 1.5707963267948966);
            var13 = this.getParticleTrailOffset(64);
            var6 = var13[0] + (DiveBomberAnimation.nextIntBelowBound(30, this.field_f, -2147483648) - 15 >> 1);
            var7 = var13[1] + (DiveBomberAnimation.nextIntBelowBound(30, this.field_f, -2147483648) - 15 >> 1);
            var8 = new DirectionalBattleParticle(var6 << 4, 0, var7 << 4);
            DiveBomberAnimation.nextIntBelowBound(30, this.field_f, -2147483648);
            var8.field_p = 4 - DiveBomberAnimation.nextIntBelowBound(8, this.field_f, -2147483648);
            var8.field_k = -DiveBomberAnimation.nextIntBelowBound(8, this.field_f, -2147483648) + 4;
            var8.field_g = 4 - DiveBomberAnimation.nextIntBelowBound(8, this.field_f, -2147483648);
            var8.field_m = -1;
            var8.field_o = 32;
            var8.field_l = 0;
            var8.field_r = var3;
            this.field_n.addLast(var8, true);
          }
        }
        BattleScreen.updateParticleList((byte) 116, this.field_n, this.field_f, this.field_g);
        return true;
    }

    DirectionalCreatureParticleTrail(BattleScreen param0, CreatureActor param1, int param2, int param3) {
        super(param0, param1);
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          this.field_i = param3;
          this.field_j = param2;
          Math.sqrt(20480.0);
          this.field_g = 64;
          this.field_n = new IntrusiveDeque();
          this.field_k = (double)(128 * this.field_i / 64);
          this.field_m = (double)(this.field_i * 64 / 64);
          if (this.field_j == 1) {
            this.field_m = this.field_m * -1.0;
          } else {
            if (this.field_j == 3) {
              this.field_k = this.field_k * -1.0;
            } else {
              if (this.field_j == 2) {
                this.field_m = this.field_m * -1.0;
                this.field_k = this.field_k * -1.0;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("ah.<init>(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static String formatChatMessagePrefix(LobbyChatEntry param0, byte param1) {
        String stackIn_32_0 = null;
        Object stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        int var3 = 0;
        Object var4 = null;
        String var4_ref = null;
        int var5 = 0;
        String var6 = null;
        Object var4Lifetime1;
        Object var4Lifetime1Lifetime1;
        var5 = BachelorFridge.field_y;
        try {
          var3 = -85 % ((param1 + 11) / 55);
          var2 = null;
          if (param0.field_e != null) {
            var6 = param0.field_e;
            var2 = var6;
            var4 = var2;
            var2 = var6;
            var2 = var6;
            if (param0.field_b == 1) {
              var2 = "<img=0>" + var6;
            }
            if (2 == param0.field_b) {
              var2 = "<img=1>" + (String) (var2);
              var4Lifetime1 = var2;
              var4Lifetime1Lifetime1 = var2;
            }
          }
          var4_ref = "";
          if (param0.field_p != 2) {
            if (param0.field_p == 0 &&
              ResizableModalDialog.field_O) {
              var4_ref = "[" + FlyEvent.field_r + "] ";
            }
            if (1 == param0.field_p) {
              var4_ref = "[" + FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0.field_k}, HomingMissileSpecial.field_r) + "] ";
            }
            if (4 == param0.field_p &&
              QuickChatCategoryDefinition.field_n != null) {
              var4_ref = "[" + QuickChatCategoryDefinition.field_n + "] ";
            }
            if (param0.field_p == 3) {
              var4_ref = "[#" + param0.field_k + "] ";
            }
            if (!param0.field_i) {
              var4_ref = var4_ref + (String) (var2) + ": ";
            }
          } else {
            if (!param0.field_i) {
              if (param0.field_m == 0 &&
                param0.field_j == 0) {
                var4_ref = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{(String) (var2)}, EliminateBattleTeamChange.field_q);
              } else {
                var4_ref = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{(String) (var2)}, ColorKeyOperator.field_n);
              }
            }
          }
          stackIn_32_0 = var4_ref;
          return stackIn_32_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_35_0 = var2;
          stackIn_35_1 = new StringBuilder().append("ah.E(");
          if (param0 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) (stackIn_35_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void writeChatEntryRequest(int param0, int param1) {
        BitPacketBuffer var2 = StandardContentDialog.field_fb;
        var2.writeCipheredByte(param1, (byte) 118);
        var2.writeByte(1, 0);
        var2.writeByte(2, param0 ^ param0);
    }

    final static void pushAndIntersectRasterClip(int param0, byte param1, int param2, int param3, int param4) {
        int var5 = 71 / ((param1 - 52) / 45);
        BacteriumTimedPoseAnimation.pushRasterState(107);
        SoftwareRasterizer.intersectClip(param3, param2, param0, param4);
    }

    static {
    }
}
