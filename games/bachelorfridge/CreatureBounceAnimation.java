/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureBounceAnimation extends AnimationNode {
    private int field_n;
    static UiComponent field_l;
    static FridgePlayerProfile field_m;
    static int field_k;
    private CreatureActor field_j;
    static String field_p;
    static String field_o;

    final static String getPendingAccountPagePath(int param0) {
        if (param0 != 320) {
          return (String) null;
        }
        return DropTargetWidgetContainer.field_D;
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = this.field_n - 1;
        this.field_n = this.field_n - 1;
        if (fieldTemp$0 <= 0) {
          this.resetCreatureBounceOffset((byte) -56);
          return true;
        }
        int var2 = this.field_n * (320 * (50 - this.field_n)) / 2500;
        int var3 = -17 % ((param0 - 71) / 47);
        this.field_j.field_k = var2;
        return false;
    }

    private final void resetCreatureBounceOffset(byte param0) {
        if (param0 != -56) {
          field_o = (String) null;
          this.field_j.field_k = 0;
          return;
        }
        this.field_j.field_k = 0;
    }

    final static PcmSample getCreatureSoundSample(byte param0, int param1) {
        PcmSample var2 = null;
        if (param0 > -114) {
          return (PcmSample) null;
        }
        if (param1 != -1) {
          var2 = PizzaPartyAnimation.field_y[param1];
          return var2;
        }
        return null;
    }

    public static void releaseStatics(int param0) {
        field_p = null;
        int var1 = 107 / ((param0 - 24) / 42);
        field_o = null;
        field_l = null;
        field_m = null;
    }

    CreatureBounceAnimation(CreatureActor param0) {
        try {
          this.field_n = 50;
          this.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = "Flingstuff</col>";
        field_o = "New Game";
    }
}
