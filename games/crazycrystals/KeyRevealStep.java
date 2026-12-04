/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyRevealStep extends KeyTallyStep {
    static int[] field_j;
    static String field_l;
    static java.awt.Font field_i;
    private int field_h;
    private int field_k;

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        KeyTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_k = this.field_k + 1;
          this.field_h = this.field_h + param3;
          if (param0) {
            this.playQueuedTallySounds((byte) 104);
          }
          stackIn_3_0 = new KeyTile(3 & PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_c[param2], IsaacRandom.field_g);
          return (PuzzleTile) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("fg.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 >= -127) {
          return (ScoreTallyStep) null;
        }
        return (ScoreTallyStep) ((Object) new SpiderRevealStep());
    }

    final static void handleLoginLoadingFrame(byte param0) {
        if (param0 != 95) {
          KeyRevealStep.releaseDeclaredStaticReferences(-20);
        }
    }

    final void playQueuedTallySounds(byte param0) {
        int var2 = -55 / ((29 - param0) / 42);
        TextLayout.field_d.playSampleWithPan(SpiderCountStep.field_m, 100, this.field_k * (KeyTile.field_m * 48), this.field_h / this.field_k);
        this.field_h = 0;
        this.field_k = 0;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_i = null;
        field_l = null;
        field_j = null;
        int var1 = -114 % ((param0 + 30) / 53);
    }

    KeyRevealStep() {
        this.field_h = 0;
        this.field_k = 0;
    }

    static {
        field_j = new int[]{0, 0, 0, 0, -1, -1, -1, -1, 12, 0, 0, 12, 9, 8, 8, -1, 12, 12, 12, 12, -1, 11, 18};
        field_l = "Use this alternative as your account name";
    }
}
