/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterStateSnapshot extends IntrusiveNode {
    static int field_g;
    int field_o;
    int field_h;
    int field_j;
    static RememberedLoginMethod field_k;
    int field_m;
    int field_e;
    static int[] field_f;
    static String field_p;
    static boolean field_i;
    int[] field_l;
    int field_n;

    final static int findLowestPieceTop(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        PuzzlePiece var2 = null;
        int var3 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1_int = param0;
          var2 = (PuzzlePiece) (GameMenuAndGuestPlaySupport.field_a.beginBackward((byte) -117));
          while (var2 != null) {
            if (var2.field_q - (float)var2.field_y > (float)var1_int) {
              var1_int = (int)((float)(-var2.field_y) + var2.field_q);
            }
            var2 = (PuzzlePiece) (GameMenuAndGuestPlaySupport.field_a.nextBackward((byte) 63));
          }
          stackIn_7_0 = var1_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "jf.B(" + param0 + ')');
        }
    }

    final void captureRasterState(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int[] param7) {
        try {
          this.field_l = param7;
          this.field_e = param5;
          this.field_o = param1;
          this.field_j = param6;
          this.field_m = param3;
          this.field_n = param4;
          this.field_h = param0;
          if (param2 <= 103) {
            int[] var10 = (int[]) null;
            this.captureRasterState(67, 55, 21, -107, -21, 22, 114, (int[]) null);
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "jf.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ')');
        }
    }

    RasterStateSnapshot() {
    }

    public static void clearRasterSnapshotStatics(int param0) {
        field_p = null;
        field_f = null;
        field_k = null;
        if (param0 > -15) {
          RasterStateSnapshot.findLowestPieceTop(-105);
        }
    }

    static {
        field_g = 0;
        field_k = new RememberedLoginMethod("");
        field_f = new int[10];
        field_p = "Accept";
    }
}
