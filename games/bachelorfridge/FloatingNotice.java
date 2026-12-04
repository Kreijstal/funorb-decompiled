/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FloatingNotice extends IntrusiveNode {
    static UiComponent field_h;
    private int field_k;
    private int field_o;
    private int field_j;
    private Sprite field_g;
    static String field_i;
    static String field_m;
    static String[] field_f;
    private int field_l;
    private int field_n;

    public static void releaseStatics(int param0) {
        field_f = null;
        field_i = null;
        field_m = null;
        field_h = null;
        if (param0 != 488250252) {
          field_i = (String) null;
        }
    }

    final boolean blocksLaterNoticeUpdates(byte param0) {
        int var2 = 11 % ((param0 - 76) / 48);
        return this.field_l < this.field_g.field_p + 20 ? true : false;
    }

    final static void resetLobbyRequestThrottle(boolean param0) {
        if (!param0) {
          FloatingNotice.resetLobbyRequestThrottle(true);
          DessertArenaTheme.field_g = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          RisingStatusIconEffect.field_f = 0;
          return;
        }
        DessertArenaTheme.field_g = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
        RisingStatusIconEffect.field_f = 0;
    }

    private final void renderTextSprite(int param0, int param1, int param2, String param3, BitmapFont param4) {
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        Sprite var10 = null;
        try {
          var6_int = 2 + (param4.stringWidth(param3) + param3.length() * 4);
          var7 = 8 + (param4.field_B + param4.field_u + 2);
          this.field_g = new Sprite(var6_int, var7);
          ScoringTileFlash.pushSpriteRasterTarget(0, this.field_g);
          ChargeAttackEvent.renderCenteredMessageArtwork(true, param0, 1 + param4.field_u, param3, 1, true);
          StartupArchiveState.restoreRasterState(119);
          this.field_g.addOutline((param0 & 16579836) >> 2);
          if (~param1 != param2) {
            var8 = var6_int;
            var9 = var7;
            var10 = new Sprite(var8, var9);
            ScoringTileFlash.pushSpriteRasterTarget(0, var10);
            this.field_g.drawScaled(0, 0, var8, var9);
            StartupArchiveState.restoreRasterState(111);
            this.field_g = var10;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vca.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    FloatingNotice(BitmapFont param0, String param1, int param2, int param3, int param4, int param5) {
        this(param0, param1, param2, 4096, param3, param4, param5);
    }

    final void drawAt(int param0, int param1, boolean param2) {
        int var7 = 0;
        int var8 = 0;
        int var6 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        if (this.field_l < this.field_n) {
          var4 = (this.field_l << 8) / this.field_n;
          var5 = (-this.field_l + this.field_n) * 160 / this.field_n;
          if (this.field_n - 5 <= this.field_l) {
            var6 = (-this.field_l + (-5 + this.field_n)) * 512 / (-5 + this.field_n) + 4608;
          } else {
            var6 = 4608 * this.field_l / (this.field_n - 5);
          }
          if (this.field_n - 5 <= this.field_l) {
            var6 = (-10 + (-this.field_l + this.field_n * 2) << 12) / (this.field_n - 10);
          }
          var7 = this.field_g.field_q * var6 >> 12;
          var8 = this.field_g.field_p * var6 >> 12;
          this.field_g.drawScaledAlpha(-(var7 >> 1) + param1, (var5 >> 4) + this.field_j + (param0 - (20 + (var8 >> 1))), var7, var8, var4);
          return;
        }
        if (this.field_n + this.field_o > this.field_l) {
          this.field_g.draw(param1 - (this.field_g.field_q >> 1), -(this.field_g.field_p >> 1) - 20 + (param0 + this.field_j));
          return;
        }
        var4Lifetime1 = -this.field_n + (this.field_l - this.field_o);
        var5Lifetime1 = (-var4Lifetime1 + this.field_k << 8) / this.field_k;
        if (param2) {
          return;
        }
        var6Lifetime1 = 40 * var4Lifetime1 / this.field_k;
        if (var5Lifetime1 > 0) {
          this.field_g.drawWithOpacity(-(this.field_g.field_q >> 1) + param1, -(this.field_g.field_p >> 1) + (this.field_j + param0 - (20 + var6Lifetime1)), var5Lifetime1);
          return;
        }
    }

    final boolean advanceAndCheckFinished(boolean param0) {
        int fieldTemp$0 = 0;
        if (!param0) {
          fieldTemp$0 = this.field_l + 1;
          this.field_l = this.field_l + 1;
          return this.field_k + (this.field_n + this.field_o) < fieldTemp$0 ? true : false;
        }
        this.field_j = 42;
        int fieldTemp$1 = this.field_l + 1;
        this.field_l = this.field_l + 1;
        return this.field_k + (this.field_n + this.field_o) < fieldTemp$1 ? true : false;
    }

    private FloatingNotice(BitmapFont param0, String param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_o = param5;
          this.field_k = param6;
          this.field_l = 0;
          this.field_n = param4;
          this.renderTextSprite(param2, param3, -4097, param1, param0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vca.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    FloatingNotice(BitmapFont param0, String param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_o = param5;
          this.field_j = param7;
          this.field_k = param6;
          this.field_n = param4;
          this.field_l = 0;
          this.renderTextSprite(param2, param3, -4097, param1, param0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vca.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    FloatingNotice(Sprite param0, int param1, int param2, int param3) {
        try {
          this.field_n = param1;
          this.field_g = param0;
          this.field_o = param2;
          this.field_l = 0;
          this.field_k = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vca.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_f = new String[]{"Bakery", "Meat", "Fish", "Dairy", "Fruit n Veg", "Drinks", "Ready Meal", "Misc"};
        field_i = "achievements to collect";
        field_m = "Invite <%0> to this game";
    }
}
