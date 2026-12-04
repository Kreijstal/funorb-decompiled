/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class CreatureOverlayEffect extends IntrusiveNode {
    CreatureActor field_h;
    Random field_f;
    int field_g;

    final static void checkCreatureOverlaySetupGuard(boolean param0) {
        if (param0) {
          CreatureOverlayEffect.checkCreatureOverlaySetupGuard(false);
        }
    }

    void drawCreatureOverlay(int param0, int param1, int param2) {
        if (param1 != 25415) {
          this.drawCreatureOverlay(61, 127, 83);
        }
    }

    boolean advanceCreatureOverlay(int param0) {
        if (param0 > 0) {
          CreatureOverlayEffect.checkCreatureOverlaySetupGuard(false);
          return false;
        }
        return false;
    }

    CreatureOverlayEffect(BattleScreen param0, CreatureActor param1) {
        this.field_f = new Random();
        try {
          this.field_h = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tia.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
