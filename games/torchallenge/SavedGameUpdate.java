/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedGameUpdate extends IntrusiveNode {
    int field_j;
    static int field_k;
    static int field_m;
    static AccountRequestState field_p;
    static int field_o;
    static int field_l;
    byte[] field_i;
    static int field_n;

    final static boolean overlapsIndexedEntity(int param0, int param1, int[] param2, int param3, LevelEntity param4) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        LevelEntity var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        LevelEntity var14 = null;
        try {
          if (param1 != -30917) {
            field_o = 49;
          }
          if (param2[param3] < 0) {
            return false;
          }
          if (TowerEntityAndLevelState.field_g.length <= param2[param3]) {
            return false;
          }
          var14 = TowerEntityAndLevelState.field_g[param2[param3]];
          var5 = var14;
          if (var5 != param4 &&
            var5 != null) {
            var6 = var14.field_e;
            var7 = -var14.field_w + var14.field_z;
            var8 = var14.field_I;
            var9 = var14.field_w;
            var10 = param4.field_e;
            var11 = -param4.field_w + param4.field_z;
            var12 = param4.field_I;
            var13 = param4.field_w;
            if (ShortValueRequest.rectanglesOverlap(var13, var7, var12, var8, var9, var10, var6, (byte) 9, var11)) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_19_0 = var5_ref;
          stackIn_19_1 = new StringBuilder().append("eh.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static boolean hasStartupIntroFinished(int param0) {
        if (param0 == 50) {
          return IndexedSpriteState.field_c > 250 ? true : false;
        }
        field_o = 9;
        return IndexedSpriteState.field_c > 250 ? true : false;
    }

    public static void clearSharedLevelReference(byte param0) {
        field_p = null;
        if (param0 != 121) {
          LevelEntity var2 = (LevelEntity) null;
          SavedGameUpdate.overlapsIndexedEntity(65, 6, (int[]) null, 124, (LevelEntity) null);
        }
    }

    final static void initializeBenefitsPanelState(byte param0) {
        if (param0 >= -45) {
          field_l = -119;
          BenefitsAndVictoryAssets.field_d = new IntrusiveDeque();
          return;
        }
        BenefitsAndVictoryAssets.field_d = new IntrusiveDeque();
    }

    SavedGameUpdate(byte[] param0) {
        try {
          this.field_i = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "eh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        ShortValueRequest.setScaledUiTiming(28, 50);
        field_n = 0;
    }
}
