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
        na.field_a = BitPacketBuffer.field_k * 10;
        if (WhirlpoolHasher.field_l != 0) {
          if (param1 > -39) {
            ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -105);
          }
        } else {
          na.field_a = na.field_a >> 2;
          if (param1 > -39) {
            ScoreMilestoneState.unlockScoreMilestoneAchievements(true, (byte) -105);
            if (2 == WhirlpoolHasher.field_l) {
              na.field_a = na.field_a << 1;
            }
            if (param0) {
              if (50000 <= na.field_a) {
                ProgressMessageDialog.a(243, false, 12);
              }
              if (100000 > na.field_a) {
                if (na.field_a >= 200000) {
                  ProgressMessageDialog.a(241, false, 14);
                }
                return;
              }
              ProgressMessageDialog.a(242, false, 13);
              if (na.field_a < 200000) {
                return;
              }
              ProgressMessageDialog.a(241, false, 14);
            }
            return;
          }
        }
        if (2 == WhirlpoolHasher.field_l) {
          na.field_a = na.field_a << 1;
        }
        if (!param0) {
          return;
        }
        if (50000 <= na.field_a) {
          ProgressMessageDialog.a(243, false, 12);
        }
        if (100000 > na.field_a) {
          if (na.field_a < 200000) {
            return;
          }
          ProgressMessageDialog.a(241, false, 14);
          return;
        }
        ProgressMessageDialog.a(242, false, 13);
        if (na.field_a >= 200000) {
          ProgressMessageDialog.a(241, false, 14);
        }
    }

    static {
        field_g = 0;
        field_f = 0;
    }
}
