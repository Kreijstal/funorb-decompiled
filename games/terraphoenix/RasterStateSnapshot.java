/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterStateSnapshot extends IntrusiveNode {
    int field_o;
    static Sprite field_j;
    int field_h;
    int field_n;
    int[] field_p;
    int field_q;
    static String field_r;
    static int field_m;
    int field_i;
    static boolean[] field_k;
    int field_l;

    public static void clearStaticReferences(boolean param0) {
        field_j = null;
        field_r = null;
        if (!param0) {
          field_j = (Sprite) null;
          field_k = null;
          return;
        }
        field_k = null;
    }

    final void captureRasterState(int param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_h = param3;
          this.field_o = param0;
          this.field_p = param1;
          this.field_l = param2;
          this.field_n = param5;
          this.field_i = param4;
          this.field_q = param7;
          int var9_int = 22 % ((5 - param6) / 38);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "aa.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static HighscoreQuery getOrRequestHighscores(int param0, int param1, int param2, int param3, int param4) {
        int var6 = Terraphoenix.field_V;
        HighscoreQuery var5 = (HighscoreQuery) (BattleUnit.field_Q.beginBackward(9272));
        while (var5 != null) {
          if (~param2 == ~var5.field_s) {
            return var5;
          }
          var5 = (HighscoreQuery) (BattleUnit.field_Q.nextBackward((byte) -119));
        }
        var5 = new HighscoreQuery();
        var5.field_j = param1;
        var5.field_s = param2;
        var5.field_n = param4;
        BattleUnit.field_Q.addFirst(var5, -16611);
        if (param0 == 8166) {
          WidgetContainer.writeHighscoreQuery((byte) 15, var5, param3);
          return var5;
        }
        RasterStateSnapshot.getOrRequestHighscores(2, 40, -127, -46, 80);
        WidgetContainer.writeHighscoreQuery((byte) 15, var5, param3);
        return var5;
    }

    RasterStateSnapshot() {
    }

    static {
        field_r = " has died.";
    }
}
