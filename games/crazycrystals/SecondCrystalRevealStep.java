/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondCrystalRevealStep extends SecondCrystalTallyStep {
    private int field_h;
    private int field_i;
    static GameConnectionStage field_j;
    static int field_g;
    static ArchiveLoadingProgress field_k;

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        CrystalTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            SecondCrystalRevealStep.clearStaticReferences(true);
          }
          this.field_i = this.field_i + 1;
          this.field_h = this.field_h + param3;
          stackIn_3_0 = new CrystalTile(IsaacRandom.field_g, 1);
          return (PuzzleTile) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("ul.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void propagateLaserThroughBoard(LaserTraceCursor param0, boolean param1, PuzzleTile[][] param2, byte param3) {
        int var5 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = CrazyCrystals.field_B;
        try {
          while (true) {
            param0.advanceOneTile(120);
            if (param2[param0.field_c][param0.field_b].canReceiveLaserBeam(false, param2, param0)) {
              param2[param0.field_c][param0.field_b] = param2[param0.field_c][param0.field_b].applyLaserBeam(param0, (byte) -119, param1, param2);
              continue;
            }
            break;
          }
          if (param3 >= 18) {
            return;
          }
          SecondCrystalRevealStep.propagateLaserThroughBoard((LaserTraceCursor) null, true, (PuzzleTile[][]) null, (byte) 24);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ul.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final void playQueuedTallySounds(byte param0) {
        TextLayout.field_d.playSampleWithPan(GameLoginHandshake.field_a, 100, this.field_i * (48 * KeyTile.field_m), this.field_h / this.field_i);
        int var2 = -101 % ((29 - param0) / 42);
        this.field_i = 0;
        this.field_h = 0;
    }

    final static boolean isCampaignReadyToPlay(boolean param0) {
        if (!param0) {
          SecondCrystalRevealStep.clearStaticReferences(false);
          if (ModalDialogHost.field_z[0 >= DelayedIncomingPacket.field_l ? 1 : 2] == null) {
            return false;
          }
          if (!CampaignProgressLoadState.field_b) {
            return CampaignAndOfflineSupport.isOfflinePlayActive(-82) ? true : false;
          }
          if (!BouncyBall.field_y) {
            return CampaignAndOfflineSupport.isOfflinePlayActive(-82) ? true : false;
          }
          return true;
        }
        if (ModalDialogHost.field_z[0 >= DelayedIncomingPacket.field_l ? 1 : 2] == null) {
          return false;
        }
        if (CampaignProgressLoadState.field_b) {
          if (BouncyBall.field_y) {
            return true;
          }
          return CampaignAndOfflineSupport.isOfflinePlayActive(-82) ? true : false;
        }
        if (CampaignAndOfflineSupport.isOfflinePlayActive(-82)) {
          return true;
        }
        return false;
    }

    SecondCrystalRevealStep() {
        this.field_h = 0;
        this.field_i = 0;
    }

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 > -127) {
          this.field_h = 60;
          return (ScoreTallyStep) ((Object) new FirstCrystalRevealStep());
        }
        return (ScoreTallyStep) ((Object) new FirstCrystalRevealStep());
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_k = (ArchiveLoadingProgress) null;
          field_j = null;
          field_k = null;
          return;
        }
        field_j = null;
        field_k = null;
    }

    static {
        field_j = new GameConnectionStage();
    }
}
