/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationAndBoardSupport {
    static AccountRequestState field_c;
    static int field_e;
    static String field_b;
    static int field_d;
    static int field_a;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        if (param0 >= -10) {
          AccountCreationAndBoardSupport.recordMaximumHeapMegabytes(-1);
        }
    }

    final static void recordMaximumHeapMegabytes(int param0) {
        try {
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          try {
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 != null) {
              try {
                var2 = Runtime.getRuntime();
                var4 = (Object[]) null;
                var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
                PlayerSparkBurstAnimation.field_f = (int)(var3.longValue() / 1048576L) + 1;
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2_ref = decompiledCaughtException;
              }
            }
            if (param0 != 24536) {
              field_e = 76;
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void shiftColumnBoardRowsUp(int param0) {
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var4 = 0;
        int var5 = 0;
        int var1_intLifetime1;
        int var1_intLifetime2;
        int var2Lifetime1;
        var4 = CrazyCrystals.field_B;
        try {
          for (var1_int = 18; var1_int < 32; var1_int++) {
            for (var2 = 0; var2 < LaserBeamTile.field_n.length; var2++) {
              for (var3 = 0; var3 < 9; var3++) {
                FloatingScoreLabel.field_a[var1_int][HighscoreCategoryMenu.field_l[var2] + var3] = FloatingScoreLabel.field_a[var1_int + 1][var3 + HighscoreCategoryMenu.field_l[var2]];
              }
            }
          }
          if (param0 != -1) {
            field_b = (String) null;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < LaserBeamTile.field_n.length; var1_intLifetime1++) {
            var5 = 0;
            var2Lifetime1 = var5;
            while (var5 < 9) {
              FloatingScoreLabel.field_a[32][var5 + HighscoreCategoryMenu.field_l[var1_intLifetime1]] = IsaacRandom.field_g;
              var5++;
            }
          }
          for (var1_intLifetime2 = 0; LaserBeamTile.field_n.length > var1_intLifetime2; var1_intLifetime2++) {
            TextHotspotBounds.field_m[var1_intLifetime2] = TextHotspotBounds.field_m[var1_intLifetime2] - 1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "lc.D(" + param0 + ')');
        }
    }

    final static NameAvailabilityCheck createNameAvailabilityCheck(String param0, byte param1) {
        RuntimeException var2 = null;
        NameAvailabilityCheck stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 51) {
            field_d = 49;
          }
          stackIn_3_0 = new NameAvailabilityCheck(param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("lc.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = "Orb coins: ";
        field_e = 10;
    }
}
