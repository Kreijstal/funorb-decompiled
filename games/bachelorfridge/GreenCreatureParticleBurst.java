/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GreenCreatureParticleBurst extends CreatureOverlayEffect {
    static int field_n;
    private IntrusiveDeque field_j;
    static ResourceArchive field_i;
    static int field_l;
    static int[] field_m;
    static int field_k;

    final boolean advanceCreatureOverlay(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        DirectionalBattleParticle var8 = null;
        int var9 = BachelorFridge.field_y;
        int fieldTemp$0 = this.field_g - 2;
        this.field_g = this.field_g - 2;
        if (fieldTemp$0 <= 0) {
          return false;
        }
        if (30 < this.field_g) {
          var2 = this.field_g;
          var2 += 16;
          for (var3 = 0; var3 < 16; var3++) {
            var4 = 15 + DiveBomberAnimation.nextIntBelowBound(300, this.field_f, -2147483648) - 150;
            var5 = -(int)((double)((64 + DiveBomberAnimation.nextIntBelowBound(50, this.field_f, -2147483648) - 25) * (16384 / (var2 / 16))) * Math.sin((double)var4));
            var6 = -(int)((double)(6144 / (var2 / 16) * (-25 + DiveBomberAnimation.nextIntBelowBound(50, this.field_f, -2147483648) + 64)) * Math.cos((double)var4));
            var7 = (int)(Math.sin((double)var2 * 300.0) * 100.0);
            var8 = new DirectionalBattleParticle(var5, var7, var6);
            DiveBomberAnimation.nextIntBelowBound(10, this.field_f, -2147483648);
            var8.field_p = -DiveBomberAnimation.nextIntBelowBound(5000, this.field_f, -2147483648);
            var8.field_k = -DiveBomberAnimation.nextIntBelowBound(5000, this.field_f, -2147483648);
            var8.field_g = -DiveBomberAnimation.nextIntBelowBound(5000, this.field_f, -2147483648);
            var8.field_m = -2;
            var8.field_o = this.field_g - 10;
            var8.field_r = (double)var4;
            var8.field_l = 0;
            this.field_j.addLast(var8, true);
          }
        }
        ParticleLaunchAndGameOptions.launchActiveParticles((byte) 11, this.field_j, this.field_g, this.field_f);
        if (param0 > 0) {
          return true;
        }
        return true;
    }

    final static void setCreatureActionPanelDimensions(int param0, int param1, boolean param2) {
        CreatureActionPanelState.field_n = param1;
        if (param2) {
          GreenCreatureParticleBurst.releaseStatics(true);
        }
        StripeOperator.field_o = param0;
    }

    final void drawCreatureOverlay(int param0, int param1, int param2) {
        MeshObject.drawBoardParticlesWithOpacity(param0, 20, 65280, (byte) -101, param2, this.field_j);
        if (param1 != 25415) {
          this.field_j = (IntrusiveDeque) null;
        }
    }

    GreenCreatureParticleBurst(BattleScreen param0, CreatureActor param1) {
        super(param0, param1);
        try {
          this.field_g = 128;
          this.field_j = new IntrusiveDeque();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ha.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(boolean param0) {
        if (!param0) {
          field_m = (int[]) null;
        }
        field_i = null;
        field_m = null;
    }

    static {
        field_n = 100;
        field_m = new int[8192];
        field_l = 0;
        field_k = field_l;
    }
}
