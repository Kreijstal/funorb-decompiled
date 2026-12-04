/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameCanvas extends java.awt.Canvas {
    static GameConnectionStage field_a;
    private java.awt.Component field_d;
    static String[] field_e;
    static String field_c;
    static String field_b;

    public static void clearCanvasSharedReferences(byte param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        if (param0 > -104) {
          ResourceArchive var2 = (ResourceArchive) null;
          GameCanvas.initializeAccountInterface((byte) 1, (ResourceArchive) null, false, (ResourceArchive) null, (ResourceArchive) null);
        }
        field_e = null;
    }

    final static int integerPower(int param0, int param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        int stackIn_13_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = CrazyCrystals.field_B;
        try {
          if (param2 != -2) {
            field_a = (GameConnectionStage) null;
          }
          var3_int = 1;
          while (param1 > 1) {
            if (0 != (1 & param1)) {
              var3_int = var3_int * param0;
            }
            param0 = param0 * param0;
            param1 = param1 >> 1;
          }
          if (param1 == 1) {
            stackIn_13_0 = param0 * var3_int;
            return stackIn_13_0;
          }
          stackIn_15_0 = var3_int;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "pg.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void initializeAccountInterface(byte param0, ResourceArchive param1, boolean param2, ResourceArchive param3, ResourceArchive param4) {
        try {
          if (param0 >= -96) {
            ResourceArchive var6 = (ResourceArchive) null;
            GameCanvas.initializeAccountInterface((byte) 43, (ResourceArchive) null, false, (ResourceArchive) null, (ResourceArchive) null);
          }
          RadialSelectorRenderer.field_e = AccountCreationAndBoardSupport.createNameAvailabilityCheck("", (byte) 51);
          RadialSelectorRenderer.field_e.completeNameAvailabilityCheck(106, false);
          NameAvailabilityCheck.loadCommonInterfaceAssets(4, param1, param4, param3);
          MeshMaterial.initializeAccountDialogHost(-3121);
          AccountNameCheckStatus.field_b = SocketConnector.field_e;
          AccountCreationAndBoardSupport.field_c = SocketConnector.field_e;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pg.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static java.awt.Frame enterFullscreenFrame(byte param0, int param1, int param2, int param3, PlatformTaskDispatcher param4, int param5) {
        Object stackIn_3_0 = null;
        Object stackIn_7_0 = null;
        Object stackIn_33_0 = null;
        Object stackIn_36_0 = null;
        java.awt.Frame stackIn_38_0 = null;
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        RuntimeException decompiledCaughtException = null;
        DisplayMode[] var6 = null;
        RuntimeException var6_ref = null;
        int var7_int = 0;
        java.awt.Frame var7 = null;
        int var8 = 0;
        int var9 = 0;
        DisplayMode[] var10 = null;
        PlatformTask var11 = null;
        int var8Lifetime1;
        var9 = CrazyCrystals.field_B;
        try {
          if (!param4.isFullscreenAvailable(5)) {
            stackIn_3_0 = null;
            return (java.awt.Frame) (stackIn_3_0);
          }
          if (param5 == 0) {
            var10 = DisplayModeCatalog.enumerateDisplayModes(param4, (byte) 27);
            var6 = var10;
            if (var6 == null) {
              stackIn_7_0 = null;
              return (java.awt.Frame) (stackIn_7_0);
            }
            var7_int = 0;
            for (var8 = 0; var8 < var10.length; var8++) {
              if (param2 == var10[var8].field_i &&
                param1 == var10[var8].field_g && ((0 == param3 ||
                var10[var8].field_e == param3) &&
                (var7_int == 0 ||
                !(param5 >= var10[var8].field_b)))) {
                param5 = var10[var8].field_b;
                var7_int = 1;
              }
            }
            if (var7_int == 0) {
              return null;
            }
          }
          var11 = param4.requestFullscreenEnter(param2, param1, param5, param3, (byte) 4);
          while (0 == var11.status) {
            SpiderClearingBonus.sleepMillis(true, 10L);
          }
          var7 = (java.awt.Frame) (var11.result);
          if (var7 == null) {
            stackIn_33_0 = null;
            return (java.awt.Frame) (stackIn_33_0);
          }
          var8Lifetime1 = 101 % ((param0 - 14) / 62);
          if (2 != var11.status) {
            stackIn_38_0 = var7;
            return stackIn_38_0;
          }
          CloneableTileOverlay.exitFullscreenFrame(param4, var7, 1);
          stackIn_36_0 = null;
          return (java.awt.Frame) (stackIn_36_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_41_0 = var6_ref;
          stackIn_41_1 = new StringBuilder().append("pg.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param5).append(')').toString());
        }
    }

    public final void update(java.awt.Graphics param0) {
        try {
          this.field_d.update(param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pg.update(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    GameCanvas(java.awt.Component param0) {
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paint(java.awt.Graphics param0) {
        try {
          this.field_d.paint(param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pg.paint(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new String[]{"Teleroom", "Sacrifice", "Crystal Beyond", "Shufflesworth", "City", "Double Trouble", "Mining", "Bomb Tower", "The Pit", "Come Again Rock", "Which Way?", "Stop Pushing!"};
        field_c = "Create your own free Jagex account";
        field_b = "Play free version";
        field_a = new GameConnectionStage();
    }
}
