/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClusterMissile extends AcceleratingProjectile {
    static int[] field_cb;
    private DynamicLight field_bb;

    final void collectEntityLights(PrimaryNodeDeque param0, byte param1) {
        double[] var13 = null;
        double[] var12 = null;
        double[] var11 = null;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        try {
          var13 = new double[12];
          var12 = var13;
          var11 = var12;
          double[] var3 = var11;
          int var4 = 21 % ((param1 + 2) / 62);
          this.field_ab.writeRotationMatrix((byte) 33, var13);
          var5 = var13[9];
          var7 = var13[10];
          this.field_bb.field_o = -(var7 * this.field_C) + this.field_t;
          this.field_bb.field_t = this.field_E - var5 * this.field_C;
          var9 = var13[11];
          this.field_bb.field_w = true;
          this.field_bb.field_x = -var7;
          this.field_bb.field_u = 30.0;
          this.field_bb.field_p = -(this.field_C * var9) + this.field_D;
          this.field_bb.field_v = -var9;
          this.field_bb.field_m = -var5;
          param0.addLast((IntrusiveNode) (this.field_bb), (byte) 99);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ik.OA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_cb = null;
        if (!param0) {
          field_cb = (int[]) null;
        }
    }

    final static EmailValidationError validateEmailDomainLabel(byte param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_5_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_17_0 = null;
        EmailValidationError stackIn_21_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = Confined.field_J ? 1 : 0;
        try {
          if (param0 != -126) {
            field_cb = (int[]) null;
          }
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_5_0 = DefaultTextWidgetRenderer.field_q;
            return stackIn_5_0;
          }
          if (var2_int > 63) {
            stackIn_8_0 = SoundCache.field_g;
            return stackIn_8_0;
          }
          for (var3 = 0; var2_int > var3; var3++) {
            var4 = param1.charAt(var3);
            if (var4 == 45) {
              if (0 == var3 ||
                var2_int - 1 == var3) {
                stackIn_17_0 = StageDirector.field_k;
                return stackIn_17_0;
              }
            } else {
              if (-1 == ProjectileRay.field_W.indexOf(var4)) {
                stackIn_21_0 = StageDirector.field_k;
                return stackIn_21_0;
              }
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("ik.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    ClusterMissile(GameSession param0, PlayerShip param1) {
        super(param0, param1, 0.4, 0.02, 64.0, EndgameTunnelEffect.field_h);
        this.field_bb = new DynamicLight((TunnelEntity) (this));
        try {
          AudioAndDisplayResourceSupport.playEntitySoundEffect(BytePayloadReadRequest.field_o, 96, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ik.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean openHttpUrlOnWindows(String param0, int param1) {
        String var2 = null;
        Exception var2_ref = null;
        RuntimeException var2_ref2 = null;
        int var3 = 0;
        int var4 = 0;
        String var5 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        Throwable decompiledCaughtException = null;
        var4 = Confined.field_J ? 1 : 0;
        try {
          try {
            if (!PlatformTaskDispatcher.field_f.startsWith("win")) {
              return false;
            }
            if (param1 != -1) {
              var5 = (String) null;
              ClusterMissile.openHttpUrlOnWindows((String) null, 56);
            }
            if (!param0.startsWith("http://") &&
              !param0.startsWith("https://")) {
              return false;
            }
            var2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            var3 = 0;
            while (true) {
              if (var3 >= param0.length()) {
                Runtime.getRuntime().exec("cmd /c start \"j\" \"" + param0 + "\"");
                return true;
              }
              if (var2.indexOf((int) param0.charAt(var3)) != -1) {
                var3++;
                continue;
              }
              break;
            }
            return false;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
            return false;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_22_0 = var2_ref2;
          stackIn_22_1 = new StringBuilder().append("ik.J(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    ClusterMissile(GameSession param0, MovingTunnelEntity param1, double[] param2, double param3, double param4, double param5) {
        super(param0, param1, 0.4, 0.02, 16.0, param2, param3, param4, param5, EndgameTunnelEffect.field_h);
        this.field_bb = new DynamicLight((TunnelEntity) (this));
        try {
          AudioAndDisplayResourceSupport.playEntitySoundEffect(BytePayloadReadRequest.field_o, 96, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ik.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        int stackIn_7_0 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        double[] var7 = null;
        RuntimeException var7_ref = null;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        int var14 = 0;
        double[] var15 = null;
        double[] var16 = null;
        double[] var17 = null;
        try {
          if (this.field_N) {
            return;
          }
          var17 = new double[12];
          var16 = var17;
          var15 = var16;
          var7 = var15;
          this.field_ab.writeRotationMatrix((byte) 89, var17);
          var8 = var17[9];
          if (param2 > -5) {
            return;
          }
          var10 = var17[10];
          var12 = var17[11];
          stackIn_7_0 = (!(param3.field_N * var12 + (param3.field_H * var10 + param3.field_P * var8) > 0.0)) ? 0 : 1;
          var14 = stackIn_7_0;
          if (var14 != 0) {
            this.drawLitEntityModel(GameSession.field_f, this.field_ab, param4, (byte) 64, param1, param0, param3, 512);
          }
          ProjectedSpriteSupport.drawProjectedAdditiveSprite(-(this.field_C * var8) + this.field_E, 0.4 * this.field_C, (byte) -11, 256, -(this.field_C * var12) + this.field_D, this.field_t - this.field_C * var10, InterfaceTextAndLoadingSupport.field_a, param1, param3);
          if (var14 == 0) {
            this.drawLitEntityModel(GameSession.field_f, this.field_ab, param4, (byte) 64, param1, param0, param3, 512);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_15_0 = var7_ref;
          stackIn_15_1 = new StringBuilder().append("ik.QA(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param4 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final void handleDestruction(int param0) {
        int var2 = 0;
        int var3 = Confined.field_J ? 1 : 0;
        ArchiveTimeoutAndEffectSupport.setEffectExtent(this.spawnExplosionEffect((byte) 108, StripedProgressWidget.field_J, 1.5), 4);
        this.collectNearestTargets(ArchiveNameHashAndStartupState.field_b, false);
        for (var2 = 0; var2 < 5; var2++) {
          ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), param0 - 26402, new ClusterMissileShell(this.field_A, (MovingTunnelEntity) (this), this.field_ab, ArchiveNameHashAndStartupState.field_b[var2]));
        }
        if (param0 != 26402) {
          PrimaryNodeDeque var4 = (PrimaryNodeDeque) null;
          this.collectEntityLights((PrimaryNodeDeque) null, (byte) 88);
        }
    }

    static {
    }
}
