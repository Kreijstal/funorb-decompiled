/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BacteriumHorizontalStepAnimation extends BacteriumAnimation {
    private double field_j;
    static UiComponent field_p;
    static UiComponent field_l;
    static int field_o;
    static String field_m;
    private int field_n;
    private int field_k;

    private final int getHorizontalStepProgressPercent(int param0) {
        if (param0 >= 121) {
          return 100 * Math.abs(this.field_k) / 56;
        }
        this.field_k = -18;
        return 100 * Math.abs(this.field_k) / 56;
    }

    final static boolean canHandleFocusedGameInput(int param0) {
        if (param0 != 11) {
          return true;
        }
        if (!DirectionalCreatureSpriteReveal.isGameCanvasFocusedOrFullscreen(param0 - 16114)) {
          return false;
        }
        if ((ResourceArchive.field_b & 8) == 0) {
          return true;
        }
        return false;
    }

    public static void releaseStatics(int param0) {
        field_l = null;
        int var1 = -36 % ((param0 - 28) / 40);
        field_p = null;
        field_m = null;
    }

    private final void checkHorizontalStepGuard(int param0) {
        if (param0 != 64) {
          this.field_n = 44;
        }
    }

    private final int getInterpolatedStepHeight(byte param0) {
        if (param0 < -14) {
          return this.field_n + (int)((double)this.field_g * this.field_j);
        }
        this.field_k = 90;
        return this.field_n + (int)((double)this.field_g * this.field_j);
    }

    final boolean advanceBacteriumAnimation(boolean param0) {
        int discarded$1 = 0;
        int fieldTemp$0 = this.field_g + 1;
        this.field_g = this.field_g + 1;
        if (fieldTemp$0 > this.getHorizontalStepProgressPercent(124)) {
          this.checkHorizontalStepGuard(64);
          return true;
        }
        if (param0) {
          if (this.field_g == 1) {
            if (this.field_k >= 0) {
              this.field_f.field_u = this.field_f.field_u + 1;
            } else {
              this.field_f.field_u = this.field_f.field_u - 1;
            }
            this.field_f.field_v.setCreatureAnimationState((byte) 49, this.field_f.field_g.field_o.field_b, 15);
          }
          this.field_f.field_n = this.getInterpolatedStepHeight((byte) -92);
          return false;
        }
        discarded$1 = this.getHorizontalStepProgressPercent(-44);
        if (this.field_g == 1) {
          if (this.field_k >= 0) {
            this.field_f.field_u = this.field_f.field_u + 1;
          } else {
            this.field_f.field_u = this.field_f.field_u - 1;
          }
          this.field_f.field_v.setCreatureAnimationState((byte) 49, this.field_f.field_g.field_o.field_b, 15);
        }
        this.field_f.field_n = this.getInterpolatedStepHeight((byte) -92);
        return false;
    }

    BacteriumHorizontalStepAnimation(FridgeCreature param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_k = param1;
          this.field_f = param0;
          this.field_n = this.field_f.field_n;
          this.field_j = (double)this.field_k / (double)this.getHorizontalStepProgressPercent(124);
          if (this.field_k < 0) {
            this.field_f.field_s = false;
            return;
          }
          this.field_f.field_s = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("aja.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_o = 64;
        field_m = "As you are under 13, we won't save your email address on our systems. Your email address will still be used to log in, but you won't recieve any emails from Jagex. For more information, please check the relevant parts of our <%0><hotspot=0>Terms and Conditions</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
