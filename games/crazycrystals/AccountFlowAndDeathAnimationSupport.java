/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountFlowAndDeathAnimationSupport {
    static String field_e;
    static LoginMethodToken field_d;
    static int field_c;
    static String field_a;
    static String field_b;

    final static Boolean takeAccountLookupResult(int param0) {
        Boolean var1 = null;
        Boolean var1Lifetime1;
        if (param0 != -23387) {
          AccountFlowAndDeathAnimationSupport.takeAccountLookupResult(73);
          var1 = LevelCompleteScene.field_f;
          LevelCompleteScene.field_f = null;
          return var1;
        }
        var1Lifetime1 = LevelCompleteScene.field_f;
        LevelCompleteScene.field_f = null;
        return var1Lifetime1;
    }

    final static PlayerTileAnimation createPlayerDeathAnimation(PlayerTileEntity param0, byte param1, PuzzleTile param2, PuzzleTile[][] param3) {
        PlayerTileAnimation stackIn_2_0 = null;
        PlayerFallIntoHoleAnimation stackIn_6_0 = null;
        SpiderAttackPlayerAnimation stackIn_9_0 = null;
        PlayerExplosionAnimation stackIn_12_0 = null;
        PlayerSparkBurstAnimation stackIn_16_0 = null;
        PlayerElectrocutionAnimation stackIn_18_0 = null;
        SingleSequencePlayerAnimation stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param1 <= 115) {
            stackIn_2_0 = (PlayerTileAnimation) null;
            return stackIn_2_0;
          }
          if (param2 instanceof FallingTileEntity) {
            ArchiveProgressDisplay.field_f.accumulateSpatialSound(128, 12 * param0.field_A + param0.field_o * param0.field_m, 12 * param0.field_t + param0.field_s * param0.field_m, 0, (byte) -111);
            stackIn_20_0 = new SingleSequencePlayerAnimation(param0, 20);
            return (PlayerTileAnimation) ((Object) stackIn_20_0);
          }
          if (param2 instanceof HoleTile) {
            stackIn_6_0 = new PlayerFallIntoHoleAnimation(param0, param3);
            return (PlayerTileAnimation) ((Object) stackIn_6_0);
          }
          if (param2 instanceof Spider) {
            SocketConnector.field_a.accumulateSpatialSound(128, param0.field_m * param0.field_o + 12 * param0.field_A, param0.field_m * param0.field_s + param0.field_t * 12, 0, (byte) -111);
            stackIn_9_0 = new SpiderAttackPlayerAnimation(param0, (Spider) (param2));
            return (PlayerTileAnimation) ((Object) stackIn_9_0);
          }
          if (param2 instanceof ExplosionTileOverlay) {
            CrystalTile.field_p.accumulateSpatialSound(128, 12 * param0.field_A + param0.field_m * param0.field_o, param0.field_t * 12 + param0.field_m * param0.field_s, 0, (byte) -111);
            stackIn_12_0 = new PlayerExplosionAnimation(param0);
            return (PlayerTileAnimation) ((Object) stackIn_12_0);
          }
          if (!(param2 instanceof StickyBall) &&
            !(param2 instanceof BouncyBall)) {
            SurvivalBonus.field_k.accumulateSpatialSound(128, param0.field_m * param0.field_o + param0.field_A * 12, param0.field_s * param0.field_m + 12 * param0.field_t, 0, (byte) -111);
            stackIn_16_0 = new PlayerSparkBurstAnimation(param0);
            return (PlayerTileAnimation) ((Object) stackIn_16_0);
          }
          AccountCreationResultPanel.field_mb.accumulateSpatialSound(128, param0.field_o * param0.field_m + param0.field_A * 12, param0.field_s * param0.field_m + param0.field_t * 12, 0, (byte) -111);
          stackIn_18_0 = new PlayerElectrocutionAnimation(param0);
          return (PlayerTileAnimation) ((Object) stackIn_18_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_23_0 = var4;
          stackIn_23_1 = new StringBuilder().append("gg.D(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    final static int pollAccountCreation(boolean param0, byte param1, int param2, String param3, int param4, String param5, String param6) {
        AccountFormValue var7 = null;
        RuntimeException var7_ref = null;
        AccountFormValue var8 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 119) {
            stackIn_2_0 = -2;
            return stackIn_2_0;
          }
          var7 = new AccountFormValue(param5);
          var8 = new AccountFormValue(param3);
          stackIn_4_0 = AsyncUrlDownload.pollAccountServiceRequest(var7, param0, param6, param2, var8, (byte) 92, param4);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_7_0 = var7_ref;
          stackIn_7_1 = new StringBuilder().append("gg.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        field_e = null;
        field_d = null;
        if (param0 > -104) {
          AccountFlowAndDeathAnimationSupport.createPlayerDeathAnimation((PlayerTileEntity) null, (byte) -7, (PuzzleTile) null, (PuzzleTile[][]) null);
        }
    }

    static {
        field_e = "This is a laser beam.<br>Do you wish to pass?<br>You may be able to block<br>it with something.";
        field_c = 0;
        field_a = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_d = new LoginMethodToken("email");
        field_b = "Connection lost - attempting to reconnect";
    }
}
