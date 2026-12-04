/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SequentialTileHighlight extends AnimationNode {
    private BattleScreen field_j;
    static String field_n;
    private int field_o;
    private int field_q;
    static int field_k;
    private IntPoint[] field_m;
    static LoginBufferAndProfileNoticeState[] field_l;
    private int field_p;

    public static void releaseStatics(byte param0) {
        field_n = null;
        field_l = null;
        int var1 = 17 / ((-49 - param0) / 54);
    }

    private final void checkSequentialHighlightGuard(boolean param0) {
        if (param0) {
          SequentialTileHighlight.releaseStatics((byte) 97);
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$3 = 0;
        ColoredTilePulseEffect var3;
        int var4;
        IntPoint var5;
        IntPoint var6;
        int fieldTemp$2 = this.field_q - 1;
        this.field_q = this.field_q - 1;
        if (0 <= fieldTemp$2) {
          return false;
        }
        if (this.field_p <= this.field_o) {
          this.checkSequentialHighlightGuard(false);
          return true;
        }
        fieldTemp$3 = this.field_o;
        this.field_o = this.field_o + 1;
        var5 = this.field_m[fieldTemp$3];
        var6 = var5;
        var3 = new ColoredTilePulseEffect(this.field_j, var6.field_c, var6.field_a, 16777215);
        ((TileEffect) ((Object) var3)).attachTileEffect(0);
        this.field_j.field_h.tiles[var5.field_c][var5.field_a].field_i = true;
        this.field_j.field_s.rebuildTerrainCornerMasks(74);
        var4 = -120 / ((71 - param0) / 47);
        this.field_q = 200 / (this.field_j.field_h.height + this.field_j.field_h.width);
        if (1 > this.field_q) {
          this.field_q = 1;
        }
        if (this.field_o == 1) {
          MartyrAnimation.playIndexedSoundEffect(19, (byte) 126);
        } else {
          if (0 == this.field_o % (100 / this.field_q)) {
            MartyrAnimation.playIndexedSoundEffect(19, (byte) 126);
          }
        }
        return false;
    }

    SequentialTileHighlight(BattleScreen param0, RestoreBaseTileFlags param1) {
        int fieldTemp$0 = 0;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        IntPoint var6 = null;
        BattleState var8 = null;
        BattleState var9 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        try {
          this.field_j = param0;
          var8 = this.field_j.field_h;
          var9 = var8;
          this.field_p = 0;
          for (var4 = 0; var4 < var9.width; var4++) {
            for (var5 = 0; var5 < var9.height; var5++) {
              if (!var8.tiles[var4][var5].field_i &&
                var8.field_L.field_o[var4][var5].terrain == 1) {
                this.field_p = this.field_p + 1;
              }
            }
          }
          this.field_m = new IntPoint[this.field_p];
          this.field_o = 0;
          for (var4Lifetime1 = 0; var9.width > var4Lifetime1; var4Lifetime1++) {
            for (var5Lifetime1 = 0; var5Lifetime1 < var9.height; var5Lifetime1++) {
              if (!var8.tiles[var4Lifetime1][var5Lifetime1].field_i &&
                1 == var8.field_L.field_o[var4Lifetime1][var5Lifetime1].terrain) {
                fieldTemp$0 = this.field_o;
                this.field_o = this.field_o + 1;
                this.field_m[fieldTemp$0] = new IntPoint(var4Lifetime1, var5Lifetime1);
              }
            }
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < this.field_p; var4Lifetime2++) {
            var5Lifetime2 = DiveBomberAnimation.nextIntBelowBound(this.field_p, BattleSoundAndDisarmState.field_a, -2147483648);
            if (var5Lifetime2 != var4Lifetime2) {
              var6 = this.field_m[var4Lifetime2];
              this.field_m[var4Lifetime2] = this.field_m[var5Lifetime2];
              this.field_m[var5Lifetime2] = var6;
            }
          }
          this.field_o = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_28_0 = var3;
          stackIn_28_1 = new StringBuilder().append("mi.<init>(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    static {
        int var0 = 0;
        field_k = 480;
        field_n = "If you are not, please change your password to something more obscure!";
        field_l = new LoginBufferAndProfileNoticeState[255];
        for (var0 = 0; field_l.length > var0; var0++) {
          field_l[var0] = new LoginBufferAndProfileNoticeState();
        }
    }
}
