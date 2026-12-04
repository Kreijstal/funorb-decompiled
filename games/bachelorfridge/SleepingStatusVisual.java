/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SleepingStatusVisual extends CreatureStatusVisual {
    private IntrusiveDeque field_j;
    private Sprite field_l;
    static ResourceArchive field_i;
    static UiComponent field_k;

    final boolean advanceStatusVisual(boolean param0, boolean param1) {
        BattleParticle var3 = null;
        int var4 = 0;
        int var5 = BachelorFridge.field_y;
        BattleParticle var3Lifetime1;
        int var4Lifetime1;
        if (param0) {
          this.advanceStatusVisual(true, false);
          var3 = (BattleParticle) (this.field_j.beginForward((byte) 90));
          while (var3 != null) {
            var3.update(!param0 ? true : false);
            var3 = (BattleParticle) (this.field_j.nextForward(0));
          }
          var4 = ResourceArchive.field_b & 127;
          if (var4 > 32) {
            return !this.field_j.isEmpty(12917) ? true : false;
          }
          if (0 != (var4 & 15)) {
            return !this.field_j.isEmpty(12917) ? true : false;
          }
          this.spawnSleepParticle((byte) -104);
          return !this.field_j.isEmpty(12917) ? true : false;
        }
        var3Lifetime1 = (BattleParticle) (this.field_j.beginForward((byte) 90));
        while (var3Lifetime1 != null) {
          var3Lifetime1.update(!param0 ? true : false);
          var3Lifetime1 = (BattleParticle) (this.field_j.nextForward(0));
        }
        var4Lifetime1 = ResourceArchive.field_b & 127;
        if (var4Lifetime1 <= 32 &&
          0 == (var4Lifetime1 & 15)) {
          this.spawnSleepParticle((byte) -104);
          return !this.field_j.isEmpty(12917) ? true : false;
        }
        return !this.field_j.isEmpty(12917) ? true : false;
    }

    public SleepingStatusVisual() {
        super(29);
        this.field_j = new IntrusiveDeque();
        this.field_l = ThreePieceButtonRenderer.field_u.toRgbSprite();
    }

    public static void releaseStatics(int param0) {
        field_i = null;
        if (param0 != 127) {
          return;
        }
        field_k = null;
    }

    private final void spawnSleepParticle(byte param0) {
        int var3 = 0;
        BattleParticle var4 = null;
        int var2 = DiveBomberAnimation.nextIntBelowBound(256, WidgetContainer.field_z, -2147483648);
        if (param0 < -80) {
          var3 = DiveBomberAnimation.nextIntBelowBound(1024, WidgetContainer.field_z, -2147483648);
          var4 = new BattleParticle(var2, 0, var3);
          var4.setOpacityAndFadeRate(119, 128, -2);
          var4.setVelocity(0, -15, 0, 0);
          var4.setVerticalAcceleration(-120, 0);
          this.field_j.addLast(var4, true);
          return;
        }
    }

    final void drawStatusOverheadLayer(int param0, byte param1, int param2) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = BachelorFridge.field_y;
        param0 -= 80;
        param2 += 12;
        BattleParticle var4 = (BattleParticle) (this.field_j.beginForward((byte) 90));
        while (var4 != null) {
          var5 = 256 - (var4.field_o << 1);
          var6 = this.field_l.field_n * var5 >> 8;
          var7 = var5 * this.field_l.field_o >> 8;
          this.field_l.drawScaledAlpha((var4.field_i >> 4) + param2 - (var6 >> 1), (var4.field_h >> 9) + param0 - (-(var4.field_q >> 5) + (var7 >> 1)), var6, var7, var4.field_o);
          var4 = (BattleParticle) (this.field_j.nextForward(0));
        }
        if (param1 > 7) {
          return;
        }
        this.spawnSleepParticle((byte) -11);
    }

    static {
    }
}
