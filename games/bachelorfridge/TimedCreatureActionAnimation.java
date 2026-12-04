/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TimedCreatureActionAnimation extends BacteriumAnimation {
    static String[] field_j;
    static Random field_k;

    public static void releaseStatics(int param0) {
        if (param0 != 300) {
          TimedCreatureActionAnimation.releaseStatics(-106);
          field_j = null;
          field_k = null;
          return;
        }
        field_j = null;
        field_k = null;
    }

    final boolean advanceBacteriumAnimation(boolean param0) {
        int fieldTemp$0 = this.field_g + 1;
        this.field_g = this.field_g + 1;
        if (!(fieldTemp$0 <= this.getCreatureActionDuration(300))) {
          this.setCreatureActionState(-1);
          return true;
        }
        if (1 == this.field_g) {
          this.field_f.field_v.setCreatureAnimationState((byte) 77, this.field_f.field_g.field_o.field_b, 0);
          LevitateEvent.playRandomCreatureSound(3, this.field_f.field_g.field_o.field_e);
          if (param0) {
            return false;
          }
          return true;
        }
        if (param0) {
          return false;
        }
        return true;
    }

    final static void drawClientTreeWithPointerTooltip(boolean param0, int param1) {
        BattleVictoryWarningAndAssets.drawMainInterfaceTree(-11204, param0);
        if (null != MusicPatchPcmStream.field_m) {
          DreamsAnimation.drawPointerTooltip(-25942, MusicPatchPcmStream.field_m);
        }
        if (param1 > -72) {
          TimedCreatureActionAnimation.drawClientTreeWithPointerTooltip(false, -79);
          return;
        }
    }

    private final int getCreatureActionDuration(int param0) {
        if (param0 != 300) {
          field_k = (Random) null;
          return 300;
        }
        return 300;
    }

    private final void setCreatureActionState(int param0) {
        this.field_f.field_y = param0;
    }

    TimedCreatureActionAnimation(FridgeCreature param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ia.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = new String[]{"Meaty", "Dairy", "Sugary", "Bready", "Spooky", "Bouncy", "Fizzy", "Fishy", "Spicy", "Savoury"};
        field_k = new Random();
    }
}
