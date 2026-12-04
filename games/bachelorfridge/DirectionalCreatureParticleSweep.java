/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DirectionalCreatureParticleSweep extends CreatureOverlayEffect {
    private int field_k;
    static int field_o;
    private CurvePoint field_i;
    private CubicBezierCurve field_j;
    static Sprite[] field_r;
    static UiComponent field_q;
    private IntrusiveDeque field_n;
    static int field_l;
    static AccountNameValidation field_m;
    private int field_p;

    final static void checkClientStartupGuard(int param0) {
        int var1 = 117 / ((param0 + 74) / 48);
    }

    DirectionalCreatureParticleSweep(BattleScreen param0, CreatureActor param1, int param2, int param3) {
        super(param0, param1);
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        CurvePoint var8 = null;
        CurvePoint var9 = null;
        CurvePoint var10 = null;
        CurvePoint var11 = null;
        try {
          this.field_k = param2;
          this.field_p = 1 + param3;
          this.field_n = new IntrusiveDeque();
          var5_int = 128 * this.field_p >> 1;
          var6 = this.field_p * 64 >> 1;
          var7 = 20 * this.field_p;
          if (this.field_k != 1) {
            if (this.field_k == 3) {
              var5_int = var5_int * -1;
            } else {
              if (this.field_k == 2) {
                var6 = var6 * -1;
                var5_int = var5_int * -1;
              }
            }
          } else {
            var6 = var6 * -1;
          }
          var8 = new CurvePoint(0, 0);
          var9 = new CurvePoint(var5_int, var6);
          var10 = new CurvePoint(0, -var7);
          var11 = new CurvePoint(var5_int, var6 - var7);
          this.field_j = new CubicBezierCurve(var8, var10, var11, var9, 65793);
          this.field_g = 64;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("ut.<init>(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_q = null;
        if (param0 != -8696) {
          field_o = -3;
        }
        field_r = null;
        field_m = null;
    }

    final void drawCreatureOverlay(int param0, int param1, int param2) {
        ChangeCreatureStatOrHealthEffect.drawRisingEffectParticles(this.field_n, param2, param0, param1 ^ -28638);
        if (param1 != 25415) {
          BitmapFont var5 = (BitmapFont) null;
          DirectionalCreatureParticleSweep.wrapOverlayText((String[]) null, 124, (String) null, (BitmapFont) null, 98);
        }
    }

    final static int wrapOverlayText(String[] args, int param1, String param2, BitmapFont param3, int param4) {
        int var10 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_26_0 = 0;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        String var12 = null;
        int var13 = 0;
        int var14 = 0;
        int var7Lifetime1;
        var14 = BachelorFridge.field_y;
        try {
          var5_int = param3.stringWidth(param2);
          var6 = -36 / ((param4 - 69) / 55);
          if (param1 >= var5_int &&
            param2.indexOf("<br>") == -1) {
            args[0] = param2;
            stackIn_5_0 = 1;
            return stackIn_5_0;
          }
          var7 = (param1 + (var5_int - 1)) / param1;
          param1 = var5_int / var7;
          var7Lifetime1 = 0;
          var8 = 0;
          var9 = param2.length();
          for (var10 = 0; var9 > var10; var10++) {
            var11 = param2.charAt(var10);
            if (var11 == 32 ||
              var11 == 45) {
              var12 = param2.substring(var8, var10 + 1).trim();
              var13 = param3.stringWidth(var12);
              if (param1 <= var13) {
                incrementValue$1 = var7Lifetime1;
                var7Lifetime1++;
                args[incrementValue$1] = var12;
                var8 = 1 + var10;
              }
            }
            if (62 == var11 &&
              param2.regionMatches(-3 + var10, "<br>", 0, 4)) {
              incrementValue$2 = var7Lifetime1;
              var7Lifetime1++;
              args[incrementValue$2] = param2.substring(var8, -3 + var10).trim();
              var8 = var10 + 1;
            }
          }
          if (var8 < var9) {
            incrementValue$0 = var7Lifetime1;
            var7Lifetime1++;
            args[incrementValue$0] = param2.substring(var8, var9).trim();
          }
          stackIn_26_0 = var7Lifetime1;
          return stackIn_26_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("ut.A(");
          if (args == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',');
          if (param3 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param4).append(')').toString());
        }
    }

    final boolean advanceCreatureOverlay(int param0) {
        int var2 = 0;
        boolean stackIn_13_0 = false;
        int var3;
        int var4;
        int var5;
        DirectionalBattleParticle var6;
        int var7;
        var7 = BachelorFridge.field_y;
        this.field_g = this.field_g - 1;
        if (this.field_g > 0 &&
          this.field_g < 64) {
          for (var2 = 0; var2 < (120 - this.field_g) / 32; var2++) {
            this.field_i = this.field_j.sampleCurvePoint((double)(64 - this.field_g) / 64.0, 68);
            var3 = -15 + (this.field_i.field_c << 4) + DiveBomberAnimation.nextIntBelowBound(30, this.field_f, -2147483648);
            var4 = -15 + (this.field_i.field_a << 4) + DiveBomberAnimation.nextIntBelowBound(30, this.field_f, -2147483648);
            var5 = 0;
            var6 = new DirectionalBattleParticle(var3, var5, var4);
            DiveBomberAnimation.nextIntBelowBound(100, this.field_f, -2147483648);
            var6.field_p = 16 - DiveBomberAnimation.nextIntBelowBound(32, this.field_f, -2147483648);
            var6.field_k = 16 - DiveBomberAnimation.nextIntBelowBound(32, this.field_f, -2147483648);
            var6.field_g = -DiveBomberAnimation.nextIntBelowBound(32, this.field_f, -2147483648) + 16;
            var6.field_m = -1;
            var6.field_o = 32;
            var6.field_l = 0;
            this.field_n.addLast(var6, true);
          }
        }
        ChatDisplayGroupCounts.updateParticleList(this.field_g, this.field_f, this.field_n, this.field_j, -72, this.field_i);
        if (param0 >= 0) {
          return false;
        }
        stackIn_13_0 = !(this.field_g < 0) || !(this.field_n.isEmpty(12917));
        return stackIn_13_0;
    }

    final static void initializeLowercaseLabelIndex(int param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = BachelorFridge.field_y;
        try {
          PasswordConfirmationAndNameIndex.field_b = new IntrusiveNodeHashTable(8);
          for (var1_int = 0; NoEffectSpecialAnimation.field_k.length > var1_int; var1_int++) {
            PasswordConfirmationAndNameIndex.field_b.put((long)NoEffectSpecialAnimation.field_k[var1_int].toLowerCase().hashCode(), (byte) -81, new IntegerValueNode(var1_int));
          }
          if (param0 != -22021) {
            DirectionalCreatureParticleSweep.resetStaticState(11);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "ut.E(" + param0 + ')');
        }
    }

    static {
    }
}
