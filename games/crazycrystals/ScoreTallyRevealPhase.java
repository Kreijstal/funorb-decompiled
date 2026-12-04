/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoreTallyRevealPhase extends AnimatedScoreTallyPhase {
    static int field_l;
    static String[] field_o;
    static GameConnectionStage field_k;
    static int field_n;
    static PalettedBitmapFont field_m;
    private AnimatedScoreTallyPhase field_p;

    ScoreTallyRevealPhase() {
        super(new SecondCrystalRevealStep());
        this.field_p = (AnimatedScoreTallyPhase) ((Object) new ScoreTallyCountPhase());
    }

    final ResultScenePhase createPostTallyPhase(boolean param0) {
        if (param0) {
          return (ResultScenePhase) null;
        }
        return (ResultScenePhase) ((Object) new DelayedGamePhase(60, this.field_p));
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_o = null;
        if (param0 != 19) {
          ScoreTallyRevealPhase.clearStaticReferences(-48);
          field_m = null;
          return;
        }
        field_m = null;
    }

    final int handleTallyBoardFull(int param0) {
        if (param0 != -1) {
          field_o = (String[]) null;
          if (19 == this.field_p.field_g) {
            this.field_p = this.field_p.advanceToActiveTallyStep((byte) -120);
            return this.field_p.field_e.getTallyStepDelay((byte) -102, false);
          }
          AccountCreationAndBoardSupport.shiftColumnBoardRowsUp(-1);
          this.field_g = this.field_g - 1;
          this.field_p.field_g = this.field_p.field_g - 1;
          return 4;
        }
        if (19 == this.field_p.field_g) {
          this.field_p = this.field_p.advanceToActiveTallyStep((byte) -120);
          return this.field_p.field_e.getTallyStepDelay((byte) -102, false);
        }
        AccountCreationAndBoardSupport.shiftColumnBoardRowsUp(-1);
        this.field_g = this.field_g - 1;
        this.field_p.field_g = this.field_p.field_g - 1;
        return 4;
    }

    static {
    }
}
