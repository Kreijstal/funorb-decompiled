/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpiderCountStep extends SpiderTallyStep {
    static PcmSample field_l;
    static boolean field_o;
    private int field_n;
    private int field_k;
    static PcmSample field_m;
    static String field_j;

    final static int parseDecimalInteger(int param0, CharSequence param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 100) {
            var3 = (CharSequence) null;
            SpiderCountStep.parseDecimalInteger(92, (CharSequence) null);
          }
          stackIn_3_0 = ContentTransitionDialog.parseIntInRadix(param1, 10, (byte) -76, true);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ti.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_k = this.field_k + 1;
          this.field_n = this.field_n + param3;
          if (param0) {
            field_j = (String) null;
          }
          RegistrationAgreementPane.addTallyScoreAndFloatingLabel(100, (byte) 107, param1, param4);
          stackIn_3_0 = IsaacRandom.field_g;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("ti.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void playQueuedTallySounds(byte param0) {
        int var2 = -79 / ((param0 - 29) / 42);
        TextLayout.field_d.playSampleWithPan(SpiderTallyStep.field_i, 100, 48 * (KeyTile.field_m * this.field_k), this.field_n / this.field_k);
        this.field_k = 0;
        this.field_n = 0;
    }

    final void applyRemainingTallyPoints(boolean param0, int param1, int param2, int param3) {
        KeyTallyStep.field_g[param1] = KeyTallyStep.field_g[param1] + 100 * param2;
        if (!param0) {
          this.playQueuedTallySounds((byte) -20);
        }
    }

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 > -127) {
          return (ScoreTallyStep) null;
        }
        return (ScoreTallyStep) ((Object) new ScoreModifierCountStep());
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_l = null;
        field_m = null;
        field_j = null;
        int var1 = 124 % ((52 - param0) / 38);
    }

    SpiderCountStep() {
        this.field_n = 0;
        this.field_k = 0;
    }

    static {
        field_j = "No adverts";
    }
}
