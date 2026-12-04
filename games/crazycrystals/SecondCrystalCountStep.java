/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondCrystalCountStep extends SecondCrystalTallyStep {
    static RgbSprite field_h;
    static String field_j;
    private int field_g;
    static PcmSample field_k;
    private int field_i;

    final void playQueuedTallySounds(byte param0) {
        int var2 = 57 / ((29 - param0) / 42);
        TextLayout.field_d.playSampleWithPan(StandardContentDialog.field_cb, 100, 48 * (KeyTile.field_m * this.field_i), this.field_g / this.field_i);
        this.field_i = 0;
        this.field_g = 0;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_k = null;
        field_j = null;
        field_h = null;
        if (param0 != 0) {
          field_h = (RgbSprite) null;
        }
    }

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 >= -127) {
          this.nextTallyStep((byte) 105);
          return (ScoreTallyStep) ((Object) new FirstCrystalCountStep());
        }
        return (ScoreTallyStep) ((Object) new FirstCrystalCountStep());
    }

    final void applyRemainingTallyPoints(boolean param0, int param1, int param2, int param3) {
        if (param0) {
          KeyTallyStep.field_g[param1] = KeyTallyStep.field_g[param1] + param2 * 100;
          return;
        }
        this.applyRemainingTallyPoints(true, 97, 64, -58);
        KeyTallyStep.field_g[param1] = KeyTallyStep.field_g[param1] + param2 * 100;
    }

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            this.field_g = -58;
          }
          this.field_i = this.field_i + 1;
          this.field_g = this.field_g + param3;
          RegistrationAgreementPane.addTallyScoreAndFloatingLabel(100, (byte) 107, param1, param4);
          stackIn_3_0 = IsaacRandom.field_g;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("ad.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    SecondCrystalCountStep() {
        this.field_g = 0;
        this.field_i = 0;
    }

    static {
        field_j = "Type your password again to make sure it's correct";
    }
}
