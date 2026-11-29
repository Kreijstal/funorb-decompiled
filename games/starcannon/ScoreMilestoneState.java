/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoreMilestoneState extends IntrusiveNode {
    static volatile int field_g;
    static int field_f;

    private ScoreMilestoneState() throws Throwable {
        throw new Error();
    }

    final static void unlockScoreMilestoneAchievements(boolean param0, byte param1) {
        ScoreAndInputEventState.field_a = BitPacketBuffer.field_k * 10;
        if (WhirlpoolHasher.field_l != 0) {
          if (param1 > -39) {
            ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -105);
          }
        } else {
          ScoreAndInputEventState.field_a = ScoreAndInputEventState.field_a >> 2;
          if (param1 > -39) {
            ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -105);
            if (2 == WhirlpoolHasher.field_l) {
              ScoreAndInputEventState.field_a = ScoreAndInputEventState.field_a << 1;
            }
            if (param0) {
              if (50000 <= ScoreAndInputEventState.field_a) {
                ProgressMessageDialog.unlockAchievement(243, false, 12);
              }
              if (100000 > ScoreAndInputEventState.field_a) {
                if (ScoreAndInputEventState.field_a >= 200000) {
                  ProgressMessageDialog.unlockAchievement(241, false, 14);
                }
                return;
              }
              ProgressMessageDialog.unlockAchievement(242, false, 13);
              if (ScoreAndInputEventState.field_a < 200000) {
                return;
              }
              ProgressMessageDialog.unlockAchievement(241, false, 14);
            }
            return;
          }
        }
        if (2 == WhirlpoolHasher.field_l) {
          ScoreAndInputEventState.field_a = ScoreAndInputEventState.field_a << 1;
        }
        if (!param0) {
          return;
        }
        if (50000 <= ScoreAndInputEventState.field_a) {
          ProgressMessageDialog.unlockAchievement(243, false, 12);
        }
        if (100000 > ScoreAndInputEventState.field_a) {
          if (ScoreAndInputEventState.field_a < 200000) {
            return;
          }
          ProgressMessageDialog.unlockAchievement(241, false, 14);
          return;
        }
        ProgressMessageDialog.unlockAchievement(242, false, 13);
        if (ScoreAndInputEventState.field_a >= 200000) {
          ProgressMessageDialog.unlockAchievement(241, false, 14);
        }
    }

    static {
        field_g = 0;
        field_f = 0;
    }
}
