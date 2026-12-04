/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BacteriumHorizontalSlideAnimation extends BacteriumAnimation {
    private int field_j;
    private int field_n;
    static TwoAxisScrollPane field_q;
    private double field_p;
    static String field_m;
    static int[][] field_l;
    static String field_k;
    static Sprite field_o;

    final static Object storeBytes(boolean param0, byte[] param1, int param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_4_0 = null;
        DirectByteStorage stackIn_8_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -19524) {
            field_l = (int[][]) null;
          }
          if (param1 == null) {
            stackIn_4_0 = null;
            return stackIn_4_0;
          }
          if (param1.length > 136) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes((byte) 43, param1);
            stackIn_8_0 = var3;
            return stackIn_8_0;
          }
          if (param0) {
            stackIn_13_0 = LobbyChatEntry.copyBytes((byte) 119, param1);
            return stackIn_13_0;
          }
          stackIn_11_0 = (byte[]) (param1);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("ug.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void checkHorizontalSlideAnimationGuard(int param0) {
        if (param0 != 1) {
          field_o = (Sprite) null;
        }
    }

    private final int getBacteriumSlideProgressPercent(int param0) {
        if (param0 == -137) {
          return Math.abs(this.field_j) * 100 / 56 >> 1;
        }
        field_k = (String) null;
        return Math.abs(this.field_j) * 100 / 56 >> 1;
    }

    private final int getInterpolatedBacteriumX(int param0) {
        if (param0 == -27656) {
          return (int)((double)this.field_g * this.field_p) + this.field_n;
        }
        this.field_n = 102;
        return (int)((double)this.field_g * this.field_p) + this.field_n;
    }

    final boolean advanceBacteriumAnimation(boolean param0) {
        int fieldTemp$0 = this.field_g + 1;
        this.field_g = this.field_g + 1;
        if (fieldTemp$0 > this.getBacteriumSlideProgressPercent(-137)) {
          this.checkHorizontalSlideAnimationGuard(1);
          return true;
        }
        if (this.field_j == 0) {
          this.checkHorizontalSlideAnimationGuard(1);
          return true;
        }
        if (param0) {
          if (this.field_g == 1) {
            this.field_f.field_u = this.field_f.field_u + this.field_j / 56;
            this.field_f.field_v.setCreatureAnimationState((byte) 13, this.field_f.field_g.field_o.field_b, 1);
          }
          this.field_f.field_n = this.getInterpolatedBacteriumX(-27656);
          return false;
        }
        field_k = (String) null;
        if (this.field_g == 1) {
          this.field_f.field_u = this.field_f.field_u + this.field_j / 56;
          this.field_f.field_v.setCreatureAnimationState((byte) 13, this.field_f.field_g.field_o.field_b, 1);
        }
        this.field_f.field_n = this.getInterpolatedBacteriumX(-27656);
        return false;
    }

    BacteriumHorizontalSlideAnimation(FridgeCreature param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_j = param1;
          this.field_f = param0;
          this.field_n = this.field_f.field_n;
          this.field_p = (double)this.field_j / (double)this.getBacteriumSlideProgressPercent(-137);
          if (0 <= this.field_j) {
            this.field_f.field_s = true;
            return;
          }
          this.field_f.field_s = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ug.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_l = (int[][]) null;
        field_m = null;
        if (param0 == 10) {
          field_k = null;
          field_o = null;
          field_q = null;
          return;
        }
        field_k = (String) null;
        field_k = null;
        field_o = null;
        field_q = null;
    }

    static {
        field_m = "Passwords must be between 5 and 20 letters and numbers";
        field_k = "Please enter your age in years";
        field_l = new int[][]{new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 1, 1, 0, 1, 1, 1, 1, 0, 0, 0}, new int[]{0, 2, 2, 0, 1, 1, 1, 1, 0, 2, 2}, new int[]{0, 3, 3, 0, 3, 3, 1, 1, 0, 3, 2}, new int[]{0, 4, 4, 0, 2, 2, 1, 1, 0, 3, 4}};
    }
}
