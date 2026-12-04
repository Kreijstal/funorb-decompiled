/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GameFullNoticeState extends TileEffect {
    private int field_h;
    private IntrusiveDeque field_g;
    static long field_f;
    static String field_i;

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = 0;
        int var3 = 0;
        int stackIn_11_0 = 0;
        int stackIn_12_1 = 0;
        BattleEffectParticle stackIn_14_0;
        BattleEffectParticle stackIn_14_1;
        int stackIn_14_2;
        int stackIn_14_3;
        int stackIn_14_4;
        BattleEffectParticle stackIn_15_0;
        BattleEffectParticle stackIn_15_1;
        int stackIn_15_5;
        int var2;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        BattleEffectParticle var9;
        int var10;
        var10 = BachelorFridge.field_y;
        if (param0 <= 21) {
          return false;
        }
        fieldTemp$0 = this.field_h - 2;
        this.field_h = this.field_h - 2;
        if (0 == fieldTemp$0) {
          return true;
        }
        if (this.field_h <= 126) {
          var2 = this.field_h;
          var2 += 16;
          for (var3 = 0; var3 < 32; var3++) {
            var4 = DiveBomberAnimation.nextIntBelowBound(this.field_h, this.field_e.field_h.field_w, -2147483648) - (this.field_h >> 1);
            stackIn_11_0 = (this.field_h >> 2) - Math.abs(var4) / 2;
            if (DiveBomberAnimation.nextIntBelowBound(2, this.field_e.field_h.field_w, -2147483648) <= 0) {
              stackIn_12_1 = -1;
            } else {
              stackIn_12_1 = 1;
            }
            var5 = stackIn_11_0 * stackIn_12_1;
            DiveBomberAnimation.nextIntBelowBound(50, this.field_e.field_h.field_w, -2147483648);
            var6 = var4 + 64;
            var7 = var5 + 32;
            var8 = (int)(Math.sin(300.0 * (double)var2) * 100.0) * 0;
            stackIn_14_0 = null;
            stackIn_14_1 = null;
            stackIn_14_2 = var6;
            stackIn_14_3 = var8;
            stackIn_14_4 = var7;
            if (5 <= DiveBomberAnimation.nextIntBelowBound(20, this.field_e.field_h.field_w, -2147483648)) {
              stackIn_15_0 = null;
              stackIn_15_1 = null;
              stackIn_15_5 = 16711680;
            } else {
              stackIn_15_0 = null;
              stackIn_15_1 = null;
              stackIn_15_5 = 16631867;
            }
            var9 = new BattleEffectParticle(stackIn_14_2, stackIn_14_3, stackIn_14_4, stackIn_15_5);
            DiveBomberAnimation.nextIntBelowBound(3, this.field_e.field_h.field_w, -2147483648);
            DiveBomberAnimation.nextIntBelowBound(5000, this.field_e.field_h.field_w, -2147483648);
            var9.field_o = (double)(-1 - DiveBomberAnimation.nextIntBelowBound(2, this.field_e.field_h.field_w, -2147483648));
            var9.field_n = 25 - DiveBomberAnimation.nextIntBelowBound(10, this.field_e.field_h.field_w, -2147483648);
            var9.field_h = -1;
            this.field_g.addLast(var9, true);
          }
        }
        BattleCreature.advanceEffectParticles(this.field_e.field_h.field_w, true, this.field_g, this.field_h);
        return false;
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          this.field_g = (IntrusiveDeque) null;
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        BananarangAnimation.drawBattleEffectParticleTrails(this.field_g, true, 65280, param2, param0, 10);
        if (param1 != 0) {
          GameFullNoticeState.releaseStatics(85);
        }
    }

    GameFullNoticeState(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
        try {
          this.field_h = 128;
          this.field_g = new IntrusiveDeque();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oia.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_i = null;
        int var1 = 50 / ((param0 - 13) / 37);
    }

    static {
        field_i = "Game full";
    }
}
