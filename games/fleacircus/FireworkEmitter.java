/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FireworkEmitter {
    private FireworkBurst[] field_f;
    static int field_c;
    static RgbSprite field_g;
    int[] field_d;
    static FireworkEmitter field_e;
    static RgbSprite field_b;
    static LevelProgressRequest[] field_a;

    final void updateFireworkBursts(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7;
        var7 = fleas.field_A ? 1 : 0;
        for (var6 = -1 + this.field_f.length; var6 >= 0; var6--) {
          if (null == this.field_f[var6]) {
            this.field_f[var6] = new FireworkBurst(param2, param0, param1, param4, this.field_d);
          } else {
            if (this.field_f[var6].advanceBurstAndCheckFinished(param3 + 4522)) {
              this.field_f[var6] = new FireworkBurst(param2, param0, param1, param4, this.field_d);
            }
          }
        }
        if (param3 == -4575) {
          return;
        }
        this.updateFireworkBursts(-12, -98, -85, -78, -93);
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 != -9) {
          return;
        }
        field_a = null;
        field_g = null;
        field_e = null;
    }

    final void drawFireworkBursts(int param0) {
        int var2 = 0;
        int var3;
        var3 = fleas.field_A ? 1 : 0;
        for (var2 = this.field_f.length - param0; var2 >= 0; var2--) {
          if (null != this.field_f[var2]) {
            this.field_f[var2].drawBurstParticles(-55);
          }
        }
    }

    final static Boolean takeAccountNameCheckResult(boolean param0) {
        Boolean var1 = null;
        Boolean var1Lifetime1;
        if (!param0) {
          field_b = (RgbSprite) null;
          var1 = InteractiveWidget.field_A;
          InteractiveWidget.field_A = null;
          return var1;
        }
        var1Lifetime1 = InteractiveWidget.field_A;
        InteractiveWidget.field_A = null;
        return var1Lifetime1;
    }

    FireworkEmitter(int param0, int param1) {
        int var3 = 0;
        NodeHashTableIterator.field_c = new Random((long)param1);
        this.field_f = new FireworkBurst[param0];
        this.field_d = new int[255];
        for (var3 = 0; var3 < 255; var3++) {
          this.field_d[var3] = var3 * 65793;
        }
    }

    static {
        field_a = new LevelProgressRequest[2];
    }
}
