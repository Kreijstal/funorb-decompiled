/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class BomberTileDropAnimation extends TileEffect {
    private int field_i;
    private int field_g;
    static String field_f;
    private int field_h;

    final static void closeArchiveAndCacheServices(byte param0) {
        try {
          int var1_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var1 = null;
          RuntimeException var1_ref = null;
          IOException var2 = null;
          int var3 = 0;
          var3 = BachelorFridge.field_y;
          try {
            if (HomingMissileAnimation.field_G != null) {
              HomingMissileAnimation.field_G.close(20);
            }
            if (param0 <= 39) {
              BomberTileDropAnimation.clearBomberTileDropSharedAssets(26);
            }
            if (null != StrongWeightedCacheEntry.field_q) {
              StrongWeightedCacheEntry.field_q.shutdown((byte) -36);
            }
            if (null != MonotonicClientClock.field_a) {
              try {
                MonotonicClientClock.field_a.close(-120);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var1 = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (null == LobbyConnectionMessages.field_m) {
              return;
            }
            for (var1_int = 0; LobbyConnectionMessages.field_m.length > var1_int; var1_int++) {
              if (LobbyConnectionMessages.field_m[var1_int] != null) {
                try {
                  LobbyConnectionMessages.field_m[var1_int].close(-7);
                } catch (java.io.IOException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var2 = (IOException) (Object) decompiledCaughtException;
                }
              }
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "te.J(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearBomberTileDropSharedAssets(int param0) {
        if (param0 != 35) {
          BomberTileDropAnimation.closeArchiveAndCacheServices((byte) -70);
          field_f = null;
          return;
        }
        field_f = null;
    }

    final static int lookupCatalogAbilityIndex(int param0, byte param1) {
        int var3 = 70 % ((18 - param1) / 42);
        String var2 = TextInputWidget.field_E[param0][7];
        var2 = var2.trim();
        var2 = var2.toLowerCase();
        if (!var2.equals("")) {
          return ((IntegerValueNode) (BattleResultsMenu.field_h.get(true, (long)var2.hashCode()))).field_h;
        }
        return 0;
    }

    final boolean advanceTileEffect(int param0) {
        if (this.field_g == 60) {
          MusicPatchPcmStream.playBattleSampleWithGain(192, -1, 25);
        }
        int fieldTemp$0 = this.field_g - 1;
        this.field_g = this.field_g - 1;
        if (fieldTemp$0 < 0) {
          this.field_e.field_h.setTerrain((byte) 106, 35, this.field_d, this.field_c);
          MusicPatchPcmStream.playBattleSampleWithGain(128, -1, 24);
          return true;
        }
        if (param0 > 21) {
          return false;
        }
        this.advanceTileEffect(1);
        return false;
    }

    final static int getDateSelectorMenuHeight(byte param0) {
        if (param0 != 89) {
          field_f = (String) null;
          return BattleScreenBase.field_b - StatusEffectInfo.field_a;
        }
        return BattleScreenBase.field_b - StatusEffectInfo.field_a;
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        IndexedSprite var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var4 = this.field_g * ((-(this.field_g * 655360) + 52428800 >> 16) + 400) / 80;
        IndexedSprite var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        if (param1 == 0) {
          var5 = ReportAbuseLabelAndAssets.field_c;
          var6 = -(this.field_g * this.field_i / 80) + param2;
          var7 = -var4 + (param0 - this.field_h * this.field_g / 80);
          var5.draw(var6, var7 - 64);
          return;
        }
        this.field_h = -112;
        var5Lifetime1 = ReportAbuseLabelAndAssets.field_c;
        var6Lifetime1 = -(this.field_g * this.field_i / 80) + param2;
        var7Lifetime1 = -var4 + (param0 - this.field_h * this.field_g / 80);
        var5Lifetime1.draw(var6Lifetime1, var7Lifetime1 - 64);
    }

    BomberTileDropAnimation(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
        try {
          this.field_g = 80;
          this.field_i = DiveBomberAnimation.nextIntBelowBound(129, BattleSoundAndDisarmState.field_a, -2147483648) - 64;
          this.field_h = -32 + DiveBomberAnimation.nextIntBelowBound(65, BattleSoundAndDisarmState.field_a, -2147483648);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "te.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          BomberTileDropAnimation.closeArchiveAndCacheServices((byte) 59);
        }
    }

    static {
        field_f = "Location";
    }
}
