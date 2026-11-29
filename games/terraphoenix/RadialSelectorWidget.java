/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RadialSelectorWidget extends InteractiveWidget {
    static String field_L;
    int field_K;
    int field_R;
    int field_P;
    static String field_O;
    int field_Q;
    int field_M;
    int field_N;

    final boolean pointerPressed(boolean param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        double var10 = 0.0;
        int var12 = 0;
        var12 = Terraphoenix.field_V;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          var8_int = param1 + (-this.field_R + (-this.x - param3));
          var9 = param6 - (this.field_M + this.y + param2);
          if (var9 * var9 + var8_int * var8_int < this.field_Q * this.field_Q) {
            var10 = Math.atan2((double)var9, (double)var8_int) - BattleControlTooltips.field_b;
            if (!(var10 < 0.0)) {
              if (0.0 < var10) {
                var10 = var10 + 3.141592653589793 / (double)this.field_K;
              }
            } else {
              var10 = var10 - 3.141592653589793 / (double)this.field_K;
            }
            this.field_N = (int)(var10 * (double)this.field_K / 6.283185307179586);
            while (this.field_K <= this.field_N) {
              this.field_N = this.field_N - this.field_K;
            }
            while (this.field_N < 0) {
              this.field_N = this.field_N + this.field_K;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_19_0 = var8;
          stackIn_19_1 = new StringBuilder().append("gh.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearClientPaneStatics(int param0) {
        field_O = null;
        if (param0 >= -46) {
          RadialSelectorWidget.countVisibleClientPanes(-50);
        }
        field_L = null;
    }

    final static int countVisibleClientPanes(int param0) {
        int var2 = 0;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var3 = 0;
        int stackIn_3_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = Terraphoenix.field_V;
        try {
          if (param0 >= -114) {
            stackIn_3_0 = -82;
            return stackIn_3_0;
          }
          var1_int = 0;
          for (var2 = 0; var2 < 9; var2++) {
            if (ArchiveRequest.field_B[var2].field_c) {
              var1_int++;
            }
          }
          stackIn_11_0 = var1_int;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "gh.V(" + param0 + ')');
        }
    }

    private RadialSelectorWidget() throws Throwable {
        throw new Error();
    }

    static {
        field_L = "    2nd level";
        field_O = "    Wall";
    }
}
