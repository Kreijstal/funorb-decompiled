/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BombRevealStep extends BombTallyStep {
    private int field_k;
    static String field_l;
    static String field_m;
    private int field_j;

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 > -127) {
          return (ScoreTallyStep) null;
        }
        return (ScoreTallyStep) ((Object) new BallRevealStep());
    }

    final void playQueuedTallySounds(byte param0) {
        int var2 = -16 / ((param0 - 29) / 42);
        TextLayout.field_d.playSampleWithPan(TeleportTile.field_p, 100, this.field_k * (KeyTile.field_m * 48), this.field_j / this.field_k);
        this.field_j = 0;
        this.field_k = 0;
    }

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        Bomb stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_j = this.field_j + param3;
          if (param0) {
            field_m = (String) null;
          }
          this.field_k = this.field_k + 1;
          stackIn_3_0 = new Bomb(IsaacRandom.field_g, 0, 0, 0);
          return (PuzzleTile) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("sh.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_l = null;
        if (param0 <= 83) {
          BombRevealStep.releaseDeclaredStaticReferences(100);
          field_m = null;
          return;
        }
        field_m = null;
    }

    BombRevealStep() {
        this.field_k = 0;
        this.field_j = 0;
    }

    static {
        field_m = "Confirm Email:";
        field_l = "Enter";
    }
}
