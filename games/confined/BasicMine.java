/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BasicMine extends DampedProjectile {
    static PrimaryNodeDeque field_cb;
    static String field_ab;
    static int field_Z;
    static String field_bb;
    static String field_U;

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        if (param2 >= -5) {
          return;
        }
        if (this.field_N) {
          return;
        }
        try {
          this.drawLitEntityModel(ClientTimeAndListSupport.field_c, this.field_S, param4, (byte) 64, param1, param0, param3, 128);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "af.QA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    BasicMine(GameSession param0, MovingTunnelEntity param1, Quaternion param2) {
        super(param0, param1, param2, 0.2, 0.03, 16.0);
        try {
          AudioAndDisplayResourceSupport.playEntitySoundEffect(EnemyFighter.field_Hb, 96, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "af.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_bb = null;
        field_cb = null;
        if (param0 > -59) {
          return;
        }
        field_ab = null;
        field_U = null;
    }

    final static java.awt.Frame openFullscreenFrame(int param0, int param1, int param2, int param3, PlatformTaskDispatcher param4, int param5) {
        int var8 = 0;
        Object stackIn_3_0 = null;
        Object stackIn_8_0 = null;
        Object stackIn_26_0 = null;
        java.awt.Frame stackIn_29_0 = null;
        Object stackIn_35_0 = null;
        Object stackIn_39_0 = null;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        DisplayMode[] var6 = null;
        RuntimeException var6_ref = null;
        int var7_int = 0;
        java.awt.Frame var7 = null;
        int var9 = 0;
        DisplayMode[] var10 = null;
        PlatformTask var11 = null;
        var9 = Confined.field_J ? 1 : 0;
        try {
          if (!param4.isFullscreenAvailable(-121)) {
            stackIn_3_0 = null;
            return (java.awt.Frame) (stackIn_3_0);
          }
          if (param0 == 0) {
            var10 = AccountNameAndChatSupport.enumerateDisplayModes(param4, 94);
            var6 = var10;
            if (var6 == null) {
              stackIn_8_0 = null;
              return (java.awt.Frame) (stackIn_8_0);
            }
            var7_int = 0;
            for (var8 = 0; var8 < var10.length; var8++) {
              if (~param3 == ~var10[var8].field_j &&
                var10[var8].field_c == param1 && ((param2 == 0 ||
                param2 == var10[var8].field_k) &&
                (var7_int == 0 ||
                !(var10[var8].field_h <= param0)))) {
                param0 = var10[var8].field_h;
                var7_int = 1;
              }
            }
            if (var7_int == 0) {
              stackIn_26_0 = null;
              return (java.awt.Frame) (stackIn_26_0);
            }
          }
          if (param5 != 23221) {
            stackIn_29_0 = (java.awt.Frame) null;
            return stackIn_29_0;
          }
          var11 = param4.requestFullscreenEnter((byte) -101, param3, param2, param0, param1);
          while (0 == var11.status) {
            GameEffectAndFrameSupport.sleepMillis(1, 10L);
          }
          var7 = (java.awt.Frame) (var11.result);
          if (var7 == null) {
            stackIn_35_0 = null;
            return (java.awt.Frame) (stackIn_35_0);
          }
          if (var11.status != 2) {
            return var7;
          }
          LoginPacketMethod.exitFullscreenAndDisposeFrame(var7, param4, true);
          stackIn_39_0 = null;
          return (java.awt.Frame) (stackIn_39_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_42_0 = var6_ref;
          stackIn_42_1 = new StringBuilder().append("af.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param5).append(')').toString());
        }
    }

    final void handleDestruction(int param0) {
        this.spawnExplosionEffect((byte) -123, Quaternion.field_g, 1.5);
        if (param0 != 26402) {
          this.handleDestruction(55);
        }
    }

    static {
        field_bb = "<col=FFFFFF>Nuclear missiles:</col> awarded after every boss.";
        field_cb = new PrimaryNodeDeque();
        field_U = "Loading sound effects";
    }
}
