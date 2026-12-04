/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelCompleteEntrancePhase extends ResultScenePhase {
    static GameConnectionStage field_h;
    static PacketBuffer field_g;
    static int[] field_f;
    static PacketBuffer field_e;

    final ResultScenePhase updatePhase(int param0) {
        GameLoginHandshake.field_b = GameLoginHandshake.field_b + 16;
        if (param0 != -2) {
          this.updatePhase(-85);
          if (GameLoginHandshake.field_b >= 0) {
            GameLoginHandshake.field_b = 0;
            return (ResultScenePhase) ((Object) new DelayedGamePhase(60, !PlayerLevelStatistics.field_a ? new ScoreTallyRevealPhase() : new AdvanceLevelAfterTallyPhase()));
          }
          return (ResultScenePhase) (this);
        }
        if (GameLoginHandshake.field_b >= 0) {
          GameLoginHandshake.field_b = 0;
          return (ResultScenePhase) ((Object) new DelayedGamePhase(60, !PlayerLevelStatistics.field_a ? new ScoreTallyRevealPhase() : new AdvanceLevelAfterTallyPhase()));
        }
        return (ResultScenePhase) (this);
    }

    LevelCompleteEntrancePhase() {
    }

    final ResultScenePhase fastForwardPhase(byte param0) {
        if (param0 != -90) {
          this.fastForwardPhase((byte) 103);
          return (ResultScenePhase) ((Object) new ScoreTallyRevealPhase());
        }
        return (ResultScenePhase) ((Object) new ScoreTallyRevealPhase());
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_g = null;
        field_e = null;
        field_h = null;
        if (param0 != 16) {
          LevelCompleteEntrancePhase.clearStaticReferences(19);
        }
    }

    static {
        field_f = new int[]{65344, 16744640, 4227327};
        field_h = new GameConnectionStage();
    }
}
