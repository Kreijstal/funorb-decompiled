/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ParticleCloud extends TunnelEntity {
    private int[] field_K;
    private int field_N;
    private int[] field_P;
    private int[] field_U;
    static String field_H;
    double[] field_I;
    static IncomingChatMessage[] field_R;
    static BufferedSocket field_G;
    double[] field_T;
    private int[] field_L;
    double[] field_S;
    double[] field_Q;
    double[] field_M;
    private int[] field_F;
    double[] field_O;
    SpatialSoundSource field_J;

    final void onHomingProjectileContact(int param0, HomingProjectile param1) {
        try {
          if (param0 > -29) {
            this.canBeHitByProjectileRay(-49);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void onProjectileHit(ProjectileRay param0, int param1) {
        try {
          if (param1 <= 122) {
            field_G = (BufferedSocket) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.P(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void onAcceleratingProjectileContact(int param0, AcceleratingProjectile param1) {
        try {
          int var3_int = -96 / ((param0 - 14) / 53);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -16420) {
          ParticleCloud.clearStaticReferences(119);
        }
        field_G = null;
        field_R = null;
        field_H = null;
    }

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var7_double = 0.0;
        RuntimeException var7 = null;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        double var17 = 0.0;
        double var19 = 0.0;
        double var21 = 0.0;
        double var23 = 0.0;
        double var25 = 0.0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        double var31 = 0.0;
        double var33 = 0.0;
        int var35 = 0;
        int var36 = 0;
        int var37 = 0;
        HomingProjectile var38 = null;
        var37 = Confined.field_J ? 1 : 0;
        try {
          this.advanceParticleCloud(false);
          if (param2 > -5) {
            var38 = (HomingProjectile) null;
            this.onHomingProjectileContact(5, (HomingProjectile) null);
          }
          var7_double = this.field_E - param3.field_T;
          var9 = -param3.field_L + this.field_t;
          var11 = -param3.field_O + this.field_D;
          var13 = param3.field_R * var7_double + param3.field_ab * var9 + var11 * param3.field_M;
          var15 = var7_double * param3.field_V + var9 * param3.field_U + var11 * param3.field_F;
          var17 = param3.field_P * var7_double + param3.field_H * var9 + var11 * param3.field_N;
          if (0.15 <= var17) {
            var19 = 640.0 * (var13 / var17) + 320.0;
            var21 = 188.0 + var15 / var17 * 640.0;
            var23 = 640.0 * (this.field_C / var17);
            var25 = 2.0 * (1.0 - var11 / param1);
            var25 = HighscoresRequest.field_v.attenuateBrightnessToDepth(var25, 0, this.field_D);
            if (0.0 < var25) {
              if (var25 > 1.0) {
                var25 = 1.0;
              }
              var27 = this.field_Q.length;
              var28 = 0;
              while (var27 > var28) {
                if (this.field_P[var28] <= 0) {
                  return;
                }
                var29 = (int)((this.field_Q[var28] * var23 + var19) * 16.0);
                var30 = (int)(16.0 * (var23 * this.field_T[var28] + var21));
                var31 = 16.0 * (0.02 / var17 * 640.0);
                var33 = var25 * (double)this.field_P[var28];
                if (!(16.0 > var31)) {
                  var36 = (int)var33;
                  var35 = (int)var31;
                } else {
                  var35 = 16;
                  var36 = (int)(var33 * var31 * var31) >> 8;
                }
                SoftwareRasterizer.addRadialGlow(var29, var30, var35, var36, this.field_U);
                var28++;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_19_0 = var7;
          stackIn_19_1 = new StringBuilder().append("kl.QA(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param4 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final void onShockwaveContact(int param0, ShockwaveBlast param1) {
        try {
          if (param0 != -23154) {
            this.field_O = (double[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void onMovingEntityContact(boolean param0, MovingTunnelEntity param1) {
        try {
          if (!param0) {
            this.field_K = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void onExpandingPulseContact(boolean param0, ExpandingPulseProjectile param1) {
        try {
          if (param0) {
            this.field_Q = (double[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean participatesInTunnelCollisions(int param0) {
        if (param0 != 8) {
          return false;
        }
        return false;
    }

    private final double sampleParticleFieldComponent(int param0, int param1) {
        int var4 = 0;
        int var5 = Confined.field_J ? 1 : 0;
        int var3 = 0;
        for (var4 = param0; var4 < 9; var4++) {
          var3 = var3 + TriangleRasterizer.field_j[2047 & this.field_L[9 * param1 + var4]] * MouseInput.field_b[var4];
          var3 = var3 + TriangleRasterizer.field_m[2047 & this.field_L[param1 * 9 + var4]] * MouseInput.field_b[var4 + 9];
        }
        return (double)var3 * SocketArchiveNetworkClient.field_r;
    }

    private final void advanceParticleCloud(boolean param0) {
        boolean stackIn_18_1 = false;
        int var2;
        int var3;
        int var4;
        double var5;
        double var7;
        int var9;
        double var10;
        double var12;
        double var14;
        double var16;
        int var18;
        TunnelEntity var19;
        int var9Lifetime1;
        var18 = Confined.field_J ? 1 : 0;
        var2 = this.field_N;
        if (var2 == 0) {
          return;
        }
        this.field_N = 0;
        var3 = 1;
        var4 = this.field_Q.length;
        SocketArchiveNetworkClient.field_r = (double)var2 * 9.313225746154785e-13;
        var5 = (double)var2 * 0.5;
        var7 = Math.pow(0.5, (double)var2);
        for (var9 = 0; var4 > var9; var9++) {
          if (this.field_P[var9] > 0) {
            MouseWheelInput.configureParticleFieldCoefficients(-1942300510, this.field_Q[var9], this.field_T[var9], this.field_S[var9]);
            var10 = this.field_O[var9];
            var12 = this.field_I[var9];
            var14 = this.field_M[var9];
            var10 = var10 + this.sampleParticleFieldComponent(0, 0);
            var12 = var12 + this.sampleParticleFieldComponent(0, 1);
            var14 = var14 + this.sampleParticleFieldComponent(0, 2);
            var16 = 1.0 - var5 * Math.sqrt(var14 * var14 + (var10 * var10 + var12 * var12));
            if (var7 > var16) {
              var16 = var7;
            }
            var12 = var12 * var16;
            var10 = var10 * var16;
            var14 = var14 * var16;
            this.field_O[var9] = var10;
            this.field_I[var9] = var12;
            this.field_M[var9] = var14;
            this.field_Q[var9] = this.field_Q[var9] + (double)var2 * var10;
            this.field_T[var9] = this.field_T[var9] + (double)var2 * var12;
            this.field_S[var9] = this.field_S[var9] + (double)var2 * var14;
            this.field_P[var9] = this.field_P[var9] - var2 * this.field_K[var9];
            if (this.field_P[var9] > 0) {
              var3 = 0;
            } else {
              this.field_P[var9] = 0;
            }
            continue;
          }
          break;
        }
        stackIn_18_1 = (var3 != 0);
        this.field_z = stackIn_18_1;
        var9Lifetime1 = 0;
        if (param0) {
          var19 = (TunnelEntity) null;
          this.canBeTargetedBy(true, (TunnelEntity) null);
        }
        while (var9Lifetime1 < 9) {
          this.field_L[var9Lifetime1] = this.field_L[var9Lifetime1] + this.field_F[var9Lifetime1] * var2;
          var9Lifetime1++;
        }
        return;
    }

    final boolean canBeHitByLightningArcFrom(TunnelEntity param0, byte param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 72) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("kl.WA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final void onDampedProjectileContact(byte param0, DampedProjectile param1) {
        try {
          if (param0 != 9) {
            this.field_Q = (double[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.M(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isAlliedWithPlayer(int param0) {
        if (param0 > -54) {
          this.isAlliedWithPlayer(96);
          return false;
        }
        return false;
    }

    final void onPowerUpContact(PowerUpPickup param0, byte param1) {
        try {
          int var3_int = -60 % ((param1 + 35) / 60);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean participatesInEntityCollisions(byte param0) {
        if (param0 < 64) {
          PowerUpPickup var3 = (PowerUpPickup) null;
          this.onPowerUpContact((PowerUpPickup) null, (byte) -112);
        }
        return false;
    }

    final boolean canBeTargetedBy(boolean param0, TunnelEntity param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            return false;
          }
          field_R = (IncomingChatMessage[]) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("kl.CB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final boolean canBeHitByProjectileRay(int param0) {
        if (param0 != 5) {
          return true;
        }
        return false;
    }

    ParticleCloud(GameSession param0, double param1, double param2, double param3, double param4, int param5, int[] param6, boolean param7) {
        super(param0, param1, param2, param3, param4);
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var13_int = 0;
        RuntimeException var13 = null;
        int var14 = 0;
        int var13_intLifetime1;
        this.field_N = 0;
        this.field_L = new int[27];
        this.field_F = new int[27];
        try {
          this.field_M = new double[param5];
          this.field_K = new int[param5];
          this.field_U = param6;
          this.field_P = new int[param5];
          this.field_T = new double[param5];
          this.field_O = new double[param5];
          this.field_I = new double[param5];
          this.field_Q = new double[param5];
          this.field_S = new double[param5];
          for (var13_int = 0; var13_int < param5; var13_int++) {
            this.field_P[var13_int] = 255;
            var14 = (int)Math.pow(4.0, (double)var13_int / (double)param5 + 1.0);
            this.field_K[var13_int] = var14;
          }
          for (var13_intLifetime1 = 0; 27 > var13_intLifetime1; var13_intLifetime1++) {
            this.field_L[var13_intLifetime1] = (int)(2048.0 * Math.random());
            this.field_F[var13_intLifetime1] = (int)(64.99 * Math.random()) - 32;
          }
          if (param7) {
            param0.field_a = this;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var13 = decompiledCaughtException;
          stackIn_12_0 = var13;
          stackIn_12_1 = new StringBuilder().append("kl.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param7).append(')').toString());
        }
    }

    final void dispatchEntityCollision(TunnelEntity param0, int param1) {
        try {
          if (param1 >= -81) {
            this.field_O = (double[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void onLightningArcContact(LightningArc param0, boolean param1) {
        try {
          if (!param1) {
            TunnelEntity var4 = (TunnelEntity) null;
            this.dispatchEntityCollision((TunnelEntity) null, 92);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.CA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void onCameraContact(int param0, TunnelCamera param1) {
        try {
          if (param0 != -1) {
            this.field_T = (double[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "kl.DA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void updateForTunnelSegment(int param0, int param1) {
        if (this.field_z) {
          this.field_J.field_t = null;
        }
        if (param0 != 11878) {
          TunnelEntity var4 = (TunnelEntity) null;
          this.dispatchEntityCollision((TunnelEntity) null, 28);
        }
        this.field_N = this.field_N + 1;
    }

    static {
        field_H = "Service unavailable";
    }
}
