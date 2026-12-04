/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileCaptureFlash extends TileEffect {
    private Sprite field_h;
    static BinaryBitmapFont field_g;
    private int field_k;
    static byte[] field_j;
    private int field_f;
    static IntrusiveDeque field_i;

    public static void releaseStatics(byte param0) {
        if (param0 <= 95) {
          field_g = (BinaryBitmapFont) null;
        }
        field_g = null;
        field_j = null;
        field_i = null;
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        int var4 = (int)(128.0 * (1.0 - Math.cos(3.141592653589793 * (double)this.field_f / 32.0)));
        super.drawTileEffectUnderlay(param0, param1 + param1, param2);
        this.field_h.drawWithOpacity(param2, param0, var4);
    }

    TileCaptureFlash(BattleScreen param0, int param1, int param2, int param3) {
        super(param0, param1, param2);
        Sprite var5 = null;
        try {
          this.field_f = 64;
          this.field_k = param3;
          var5 = param0.field_s.field_p;
          this.field_h = new Sprite(var5.field_q, var5.field_p);
          ScoringTileFlash.pushSpriteRasterTarget(0, this.field_h);
          var5.drawGrayRampTinted(0, 0, 16777215);
          StartupArchiveState.restoreRasterState(73);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "jha.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static Sprite loadFirstRgbSprite(ResourceArchive param0, byte param1, int param2, int param3) {
        RuntimeException var4 = null;
        Sprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MidiNoteMask.decodeArchivedSpriteSheet(param2, param3, param1 ^ -30740, param0)) {
            return null;
          }
          if (param1 != 4) {
            field_j = (byte[]) null;
          }
          stackIn_6_0 = FirstDecodedSpriteFactory.buildFirstDecodedColorSprite((byte) 98);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("jha.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static UiComponent getSocialPanelContentWidget(int param0) {
        if (param0 != -31068) {
          return (UiComponent) null;
        }
        return ScavengerSpecial.getFriendsListContentWidget(0);
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          this.field_h = (Sprite) null;
        }
    }

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$1 = 0;
        int var3 = 0;
        int[][] var2;
        int[] var4;
        int var6;
        int[][] var7;
        int[][] var8;
        int[] var9;
        int[][] var10;
        int[] var11;
        int var5;
        var6 = BachelorFridge.field_y;
        if (param0 <= 21) {
          return true;
        }
        fieldTemp$1 = this.field_f - 1;
        this.field_f = this.field_f - 1;
        if (fieldTemp$1 <= 0) {
          return true;
        }
        if (32 != this.field_f) {
          return false;
        }
        var10 = this.field_e.field_h.field_i;
        var8 = var10;
        var7 = var8;
        var2 = var7;
        for (var3 = 0; var3 < var10.length; var3++) {
          var11 = var10[var3];
          var9 = var11;
          var4 = var9;
          if (this.field_d == var11[0] &&
            var11[1] == this.field_c) {
            var5 = var11[2];
            if (-1 != var5) {
              this.field_e.field_T[var5] = this.field_e.field_T[var5] - 1;
            }
            var4[2] = this.field_k;
            this.field_e.field_T[this.field_k] = this.field_e.field_T[this.field_k] + 1;
          }
        }
        return false;
    }

    static {
        field_j = new byte[]{(byte)5, (byte)3, (byte)4, (byte)3, (byte)4};
        field_i = null;
    }
}
