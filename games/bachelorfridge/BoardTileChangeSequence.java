/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BoardTileChangeSequence extends BoardActionSequence {
    private IntPoint[] field_n;
    static int[] field_l;
    static Object[] field_m;
    private BattleScreen field_o;

    final boolean isFinished(byte param0) {
        int var4 = 0;
        IntPoint var5 = null;
        TileFlameBorderAnimation var6 = null;
        int var7 = BachelorFridge.field_y;
        RasterBuffer.playBattleSound(37, 7758);
        IntPoint[] var8 = this.field_n;
        IntPoint[] var2 = var8;
        int var3 = -71 % ((param0 - 71) / 47);
        for (var4 = 0; var4 < var8.length; var4++) {
          var5 = var8[var4];
          var6 = new TileFlameBorderAnimation(this.field_o, var5.field_c, var5.field_a);
          ((TileEffect) ((Object) var6)).attachTileEffect(0);
          this.field_o.field_h.tiles[var5.field_c][var5.field_a].field_j = 2;
        }
        return true;
    }

    public static void releaseStatics(byte param0) {
        if (param0 != -47) {
          field_l = (int[]) null;
        }
        field_l = null;
        field_m = null;
    }

    BoardTileChangeSequence(BattleScreen param0, IntPoint[] param1) {
        int var4 = 0;
        IntPoint[] var3 = null;
        IntPoint var5 = null;
        BattleCreature var6 = null;
        IntPoint[] var8 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          this.field_o = param0;
          this.field_n = param1;
          var8 = this.field_n;
          var3 = var8;
          for (var4 = 0; var4 < var8.length; var4++) {
            var5 = var8[var4];
            var6 = this.field_o.field_h.tiles[var5.field_c][var5.field_a].occupant;
            if (var6 != null) {
              var6.applyDamageOrHealing(-76, 40);
              this.addChild(27799, new DamagePopupAnimation(this.field_o, this.field_o.getCreatureActor(var6, -23990), 40));
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("lv.<init>(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_l = TextLayout.createEightWordStateArray((byte) 126);
        int[] var13 = field_l;
        int[] var1 = var13;
        int[] var0 = var1;
        var0[0] = MassPoisonSpecial.bitwiseOr(var13[0], 4);
        int[] var14 = field_l;
        int[] var2 = var14;
        var0 = var2;
        var0[0] = MassPoisonSpecial.bitwiseOr(var14[0], 4096);
        int[] var15 = field_l;
        int[] var3 = var15;
        var0 = var3;
        var0[0] = MassPoisonSpecial.bitwiseOr(var15[0], 8192);
        int[] var16 = field_l;
        int[] var4 = var16;
        var0 = var4;
        var0[0] = MassPoisonSpecial.bitwiseOr(var16[0], 16384);
        int[] var17 = field_l;
        int[] var5 = var17;
        var0 = var5;
        var0[0] = MassPoisonSpecial.bitwiseOr(var17[0], 131072);
        int[] var18 = field_l;
        int[] var6 = var18;
        var0 = var6;
        var0[0] = MassPoisonSpecial.bitwiseOr(var18[0], 262144);
        int[] var19 = field_l;
        int[] var7 = var19;
        var0 = var7;
        var0[1] = MassPoisonSpecial.bitwiseOr(var19[1], 8);
        int[] var20 = field_l;
        int[] var8 = var20;
        var0 = var8;
        var0[1] = MassPoisonSpecial.bitwiseOr(var20[1], 512);
        int[] var21 = field_l;
        int[] var9 = var21;
        var0 = var9;
        var0[1] = MassPoisonSpecial.bitwiseOr(var21[1], 2048);
        int[] var22 = field_l;
        int[] var10 = var22;
        var0 = var10;
        var0[1] = MassPoisonSpecial.bitwiseOr(var22[1], 4096);
        int[] var23 = field_l;
        int[] var11 = var23;
        var0 = var11;
        var0[1] = MassPoisonSpecial.bitwiseOr(var23[1], 8192);
        int[] var24 = field_l;
        int[] var12 = var24;
        var0 = var12;
        var0[1] = MassPoisonSpecial.bitwiseOr(var24[1], 65536);
        field_m = new Object[1];
    }
}
