/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MovingTunnelEntity extends TunnelEntity {
    static String field_J;
    static int[][] field_H;
    static String field_P;
    static int[][] field_O;
    double field_K;
    double field_G;
    static int[] field_I;
    double field_M;
    boolean field_N;
    static String field_F;
    double field_L;

    private final int findLargestValueIndex(int param0, double[] param1) {
        int var6 = 0;
        double var3_double = 0.0;
        int var5 = 0;
        int var7 = 0;
        int stackIn_9_0 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var7 = Confined.field_J ? 1 : 0;
        try {
          var3_double = param1[param0];
          var5 = 0;
          for (var6 = 1; var6 < param1.length; var6++) {
            if (param1[var6] > var3_double) {
              var3_double = param1[var6];
              var5 = var6;
            }
          }
          stackIn_9_0 = var5;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ee.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean participatesInEntityCollisions(byte param0) {
        if (param0 <= 64) {
          this.field_K = -0.4193451825618426;
          return true;
        }
        return true;
    }

    void onMovingEntityContact(boolean param0, MovingTunnelEntity param1) {
        try {
          this.resolveMovingEntityCollision(param1, 1.0, -85);
          if (!param0) {
            this.field_K = 1.2037409437819238;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final TunnelEntity findTargetInDirection(double param0, double param1, double param2, boolean param3) {
        Object var9;
        Object var10;
        int var11;
        DequeCursor var12;
        TunnelEntity var13;
        TunnelEntity var14;
        TunnelEntity var15;
        Object var16;
        TunnelEntity var16_ref;
        var16 = null;
        var11 = Confined.field_J ? 1 : 0;
        PasswordValidator.field_m = param1;
        ProgressSubmissionRequest.field_t = 1.7976931348623157e+308;
        CanvasAndOverlaySupport.field_b = param2;
        ExpandingPulseProjectile.field_gb = null;
        var12 = this.field_A.field_N;
        IntRecordWriteRequest.field_q = param0;
        var12.startForwardAt((IntrusiveNode) (this), 0);
        var14 = (TunnelEntity) (var12.nextNode(0));
        var9 = var14;
        var12.startBackwardAt((IntrusiveNode) (this), 6);
        if (param3) {
          return (TunnelEntity) null;
        }
        var13 = (TunnelEntity) (var12.previousNode(73));
        var10 = var13;
        if (var13 != null &&
          (var13.field_D - this.field_D) * (var13.field_D - this.field_D) > ProgressSubmissionRequest.field_t) {
          var10 = null;
        }
        if (var14 != null &&
          ProgressSubmissionRequest.field_t < (this.field_D - var14.field_D) * (-var14.field_D + this.field_D)) {
          var9 = null;
        }
        while (true) {
          if (var9 == null &&
            var10 == null) {
            return ExpandingPulseProjectile.field_gb;
          }
          if (var9 != null && (var10 == null ||
            -((TunnelEntity) (var9)).field_D + this.field_D < ((TunnelEntity) (var10)).field_D - this.field_D)) {
            this.considerDirectionalTarget((TunnelEntity) (var9), -16654);
            var12.startForwardAt((IntrusiveNode) (var9), 0);
            var16_ref = (TunnelEntity) (var12.nextNode(0));
            if (var16_ref == null) {
              continue;
            }
            if (!((-var16_ref.field_D + this.field_D) * (this.field_D - var16_ref.field_D) > ProgressSubmissionRequest.field_t)) {
              continue;
            }
            var9 = null;
            continue;
          }
          this.considerDirectionalTarget((TunnelEntity) (var10), -16654);
          var12.startBackwardAt((IntrusiveNode) (var10), 6);
          var15 = (TunnelEntity) (var12.previousNode(-78));
          if (var15 == null) {
            continue;
          }
          if (!(ProgressSubmissionRequest.field_t < (-this.field_D + var15.field_D) * (-this.field_D + var15.field_D))) {
            continue;
          }
          var10 = null;
        }
    }

    void updateForTunnelSegment(int param0, int param1) {
        if (param0 != 11878) {
          return;
        }
        this.field_t = this.field_t + this.field_G;
        this.field_N = false;
        this.field_D = this.field_D + this.field_L;
        this.field_E = this.field_E + this.field_K;
    }

    private final void considerDirectionalTarget(TunnelEntity param0, int param1) {
        double var3_double = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        TunnelEntity var13 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 != -16654) {
            var13 = (TunnelEntity) null;
            this.computeTargetVelocityCorrection((TunnelEntity) null, (byte) 14);
          }
          if (!param0.field_z) {
            if (!param0.canBeTargetedBy(true, (TunnelEntity) (this))) {
              return;
            }
            var3_double = -this.field_E + param0.field_E;
            var5 = param0.field_t - this.field_t;
            var7 = -this.field_D + param0.field_D;
            var9 = var7 * var7 + (var3_double * var3_double + var5 * var5) + param0.getTargetSelectionPenalty(-7672);
            if (!(var9 < ProgressSubmissionRequest.field_t)) {
              return;
            }
            var11 = var5 * PasswordValidator.field_m + IntRecordWriteRequest.field_q * var3_double + var7 * CanvasAndOverlaySupport.field_b;
            if (var11 >= 0.0 &&
              var9 * 0.9698463103929542 <= var11 * var11) {
              ExpandingPulseProjectile.field_gb = param0;
              ProgressSubmissionRequest.field_t = var9;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("ee.Q(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_F = null;
        field_H = (int[][]) null;
        field_O = (int[][]) null;
        field_P = null;
        if (param0 != 2) {
          return;
        }
        field_J = null;
        field_I = null;
    }

    void resolveTunnelWallContact(int param0, double param1, double param2, double param3, double param4, double param5, double param6) {
        this.field_E = this.field_C * param2 + param3;
        this.field_D = this.field_C * param6 + param5;
        this.field_t = param4 * this.field_C + param1;
        double var14 = -(this.field_G * param4 + param2 * this.field_K + param6 * this.field_L);
        if (var14 > 0.0) {
          var14 = var14 * 2.0;
          this.field_L = this.field_L + var14 * param6;
          this.field_K = this.field_K + var14 * param2;
          this.field_G = this.field_G + param4 * var14;
          this.applyCollisionDamage(param0 - 232, var14);
        }
        if (param0 != 256) {
          field_J = (String) null;
        }
    }

    final boolean isTargetGoneOrBehind(double param0, TunnelEntity param1, double param2, int param3, double param4) {
        double[] var9 = null;
        RuntimeException var9_ref = null;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double[] var16 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1.field_z) {
            return true;
          }
          var16 = param1.getPositionAndVelocity(3008);
          var9 = var16;
          var10 = var16[0] - this.field_E;
          var12 = -this.field_t + var16[param3];
          var14 = var16[2] - this.field_D;
          if (!(param0 * var14 + (param4 * var12 + param2 * var10) < 0.0)) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_10_0 = var9_ref;
          stackIn_10_1 = new StringBuilder().append("ee.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    void dispatchEntityCollision(TunnelEntity param0, int param1) {
        if (param1 >= -81) {
          return;
        }
        try {
          param0.onMovingEntityContact(true, this);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void applyCollisionDamage(int param0, double param1) {
        this.applyDamage(14170, false, 64.0 * param1);
        int var4 = -30 % ((-16 - param0) / 34);
    }

    void onAcceleratingProjectileContact(int param0, AcceleratingProjectile param1) {
        try {
          int var3_int = 61 % ((14 - param0) / 53);
          param1.onMovingEntityContact(true, this);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    void onCameraContact(int param0, TunnelCamera param1) {
        try {
          if (param0 != -1) {
            this.field_K = -0.3138488451216291;
          }
          param1.onMovingEntityContact(true, this);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.DA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void onProjectileHit(ProjectileRay param0, int param1) {
        try {
          this.applyDamage(14170, false, param0.field_u);
          if (param1 <= 122) {
            this.findTargetInDirection(-1.6274644343931168, -0.5484616269360983, 0.8200691142147363, true);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.P(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    double[] getPositionAndVelocity(int param0) {
        if (param0 != 3008) {
          TunnelEntity var3 = (TunnelEntity) null;
          this.dispatchEntityCollision((TunnelEntity) null, 22);
        }
        return new double[]{this.field_E, this.field_t, this.field_D, this.field_K, this.field_G, this.field_L};
    }

    abstract double applyDamage(int param0, boolean param1, double param2);

    MovingTunnelEntity(GameSession param0, double param1, double param2, double param3, double param4, double param5) {
        super(param0, param1, param2, param3, param4);
        this.field_K = 0.0;
        this.field_G = 0.0;
        this.field_L = 0.0;
        try {
          this.field_M = param5;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final void computeTargetVelocityCorrection(TunnelEntity param0, byte param1) {
        double[] var20 = null;
        double[] var19 = null;
        double[] var18 = null;
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var10Lifetime1;
        try {
          var20 = param0.getPositionAndVelocity(3008);
          var19 = var20;
          var18 = var19;
          double[] var3 = var18;
          var4 = -this.field_E + var20[0];
          var6 = var20[1] - this.field_t;
          if (param1 != 106) {
            field_H = (int[][]) null;
          }
          var8 = -this.field_D + var20[2];
          var10 = Math.sqrt(var6 * var6 + var4 * var4 + var8 * var8);
          if (0.001 > var10) {
            var10 = 0.001;
          }
          var8 = var8 / var10;
          var4 = var4 / var10;
          var6 = var6 / var10;
          var12 = this.field_K - var20[3];
          var14 = -var20[4] + this.field_G;
          var16 = this.field_L - var20[5];
          var10Lifetime1 = var6 * var14 + var4 * var12 + var8 * var16 + 0.1;
          if (0.1 > var10Lifetime1) {
            var10Lifetime1 = 0.1;
          }
          EntityMotionSnapshot.field_e = var8 * var10Lifetime1 - var16;
          IndexedSpriteState.field_f = -var12 + var4 * var10Lifetime1;
          ProjectedSpriteSupport.field_a = var6 * var10Lifetime1 - var14;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.GA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void onPowerUpContact(PowerUpPickup param0, byte param1) {
        try {
          param0.onMovingEntityContact(true, this);
          int var3_int = -86 / ((param1 + 35) / 60);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void resolveMovingEntityCollision(MovingTunnelEntity param0, double param1, int param2) {
        double var19 = 0.0;
        double var21 = 0.0;
        double var5_double = -this.field_E + param0.field_E;
        double var7 = -this.field_t + param0.field_t;
        double var9 = param0.field_D - this.field_D;
        double var11 = var9 * var9 + (var5_double * var5_double + var7 * var7);
        if (var11 >= 0.000001) {
          var11 = Math.sqrt(var11);
          var5_double = var5_double / var11;
          var7 = var7 / var11;
          var9 = var9 / var11;
        } else {
          var9 = 0.0;
          var5_double = 0.0;
          var7 = 1.0;
        }
        double var13 = (this.field_M * this.field_K + param0.field_M * param0.field_K) / (this.field_M + param0.field_M);
        double var15 = (param0.field_M * param0.field_G + this.field_G * this.field_M) / (param0.field_M + this.field_M);
        this.field_K = this.field_K - var13;
        double var17 = (this.field_L * this.field_M + param0.field_M * param0.field_L) / (this.field_M + param0.field_M);
        this.field_G = this.field_G - var15;
        this.field_L = this.field_L - var17;
        if (param2 >= -51) {
          return;
        }
        try {
          param0.field_G = param0.field_G - var15;
          param0.field_K = param0.field_K - var13;
          param0.field_L = param0.field_L - var17;
          var19 = this.field_K * var5_double + var7 * this.field_G + this.field_L * var9;
          var21 = -(param0.field_G * var7 + param0.field_K * var5_double + var9 * param0.field_L);
          if (0.0 < var19 + var21) {
            param1 = param1 + 1.0;
            this.field_L = this.field_L - param1 * var19 * var9;
            this.field_K = this.field_K - param1 * var19 * var5_double;
            this.field_G = this.field_G - param1 * var19 * var7;
            param0.field_G = param0.field_G + var7 * (var21 * param1);
            param0.field_L = param0.field_L + var21 * param1 * var9;
            param0.field_K = param0.field_K + var21 * param1 * var5_double;
            this.applyCollisionDamage(62, var19 * param1);
            param0.applyCollisionDamage(94, param1 * var21);
          }
          this.field_G = this.field_G + var15;
          this.field_L = this.field_L + var17;
          this.field_K = this.field_K + var13;
          param0.field_L = param0.field_L + var17;
          param0.field_G = param0.field_G + var15;
          param0.field_K = param0.field_K + var13;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.KA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void steerRotationTowardCorrection(Quaternion param0, boolean param1) {
        double stackIn_10_0 = 0.0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        double[] var3 = null;
        RuntimeException var3_ref = null;
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        double var20 = 0.0;
        double var22 = 0.0;
        double var24 = 0.0;
        Quaternion var26 = null;
        double[] var27 = null;
        double[] var28 = null;
        double[] var29 = null;
        double var16Lifetime1;
        try {
          var29 = new double[12];
          var28 = var29;
          var27 = var28;
          var3 = var27;
          param0.writeRotationMatrix((byte) 20, var29);
          var4 = var29[9];
          var6 = var29[10];
          var8 = var29[11];
          if (!param1) {
            var26 = (Quaternion) null;
            this.steerRotationTowardCorrection((Quaternion) null, true);
          }
          var10 = IndexedSpriteState.field_f;
          var12 = ProjectedSpriteSupport.field_a;
          var14 = EntityMotionSnapshot.field_e;
          var16 = Math.sqrt(var14 * var14 + (var12 * var12 + var10 * var10));
          if (0.01 > var16) {
            var16 = 0.01;
          }
          var12 = var12 / var16;
          var14 = var14 / var16;
          var10 = var10 / var16;
          var18 = var6 * var14 - var12 * var8;
          var20 = var8 * var10 - var14 * var4;
          var22 = var4 * var12 - var6 * var10;
          var16Lifetime1 = Math.sqrt(var20 * var20 + var18 * var18 + var22 * var22);
          if (var16Lifetime1 >= 0.0001) {
            if (var16Lifetime1 >= 0.999) {
              stackIn_10_0 = 0.02;
            } else {
              stackIn_10_0 = Math.asin(var16Lifetime1);
            }
            var24 = stackIn_10_0;
            var22 = var22 / var16Lifetime1;
            var20 = var20 / var16Lifetime1;
            if (0.02 < var24) {
              var24 = 0.02;
            }
            var18 = var18 / var16Lifetime1;
            AccountNameDecodingSupport.field_e.setFromAxisAngle(var24, var22, var18, var20, 7);
            param0.multiplyRotation(-91, AccountNameDecodingSupport.field_e);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("ee.HA(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    void onHomingProjectileContact(int param0, HomingProjectile param1) {
        try {
          if (param0 >= -29) {
            this.resolveTunnelWallContact(19, 0.6826226506172444, 0.5623858788480278, 0.7056895288642552, -0.8758068971631948, -1.64897438613869, -1.046208021627717);
          }
          param1.onMovingEntityContact(true, this);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    void onShockwaveContact(int param0, ShockwaveBlast param1) {
        try {
          param1.onMovingEntityContact(true, this);
          if (param0 != -23154) {
            this.field_L = -0.4803378919303036;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void applyVelocityCorrection(boolean param0, double param1, int param2) {
        double var5;
        double var7;
        double var9;
        double var11;
        TunnelEntity var13;
        double var11Lifetime1;
        var5 = IndexedSpriteState.field_f;
        var7 = ProjectedSpriteSupport.field_a;
        var9 = EntityMotionSnapshot.field_e;
        if (param2 != 27871) {
          var13 = (TunnelEntity) null;
          this.considerDirectionalTarget((TunnelEntity) null, 22);
        }
        var11 = var9 * var9 + (var7 * var7 + var5 * var5);
        if (var11 >= param1 * param1) {
          var11 = param1 / Math.sqrt(var11);
          var9 = var9 * var11;
          var5 = var5 * var11;
          var7 = var7 * var11;
        }
        if (param0) {
          var11Lifetime1 = Math.sqrt(this.field_K * this.field_K + this.field_G * this.field_G + this.field_L * this.field_L);
          if (var11Lifetime1 >= 0.001) {
            this.field_G = this.field_G + var7;
            this.field_L = this.field_L + var9;
            this.field_K = this.field_K + var5;
            var11Lifetime1 = var11Lifetime1 / Math.sqrt(this.field_G * this.field_G + this.field_K * this.field_K + this.field_L * this.field_L);
            this.field_L = this.field_L * var11Lifetime1;
            this.field_K = this.field_K * var11Lifetime1;
            this.field_G = this.field_G * var11Lifetime1;
          }
        } else {
          this.field_G = this.field_G + var7;
          this.field_L = this.field_L + var9;
          this.field_K = this.field_K + var5;
        }
    }

    final static void loadStartupFinalFrameSlices(ResourceArchive param0, byte param1) {
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          var2 = new RgbSprite(param0.getFileByName(-75, "final_frame.jpg", ""), (java.awt.Component) ((Object) AccountFormAndClientSupport.field_b));
          var3 = var2.field_u;
          var4 = var2.field_w;
          AlternateNameLoginCredentials.pushRasterState(param1 ^ 198);
          if (param1 != 70) {
            MovingTunnelEntity.clearStaticReferences(-74);
          }
          ArchiveLoadingProgress.field_b = new RgbSprite(var3, var4 * 3 / 4);
          ArchiveLoadingProgress.field_b.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          BitLengthAndHudAssets.field_a = new RgbSprite(var3, var4 - ArchiveLoadingProgress.field_b.field_w);
          BitLengthAndHudAssets.field_a.bindAsRenderTarget();
          var2.drawOpaque(0, -ArchiveLoadingProgress.field_b.field_w);
          BitLengthAndHudAssets.field_a.field_v = ArchiveLoadingProgress.field_b.field_w;
          StripedProgressWidget.popSpriteRasterTarget(false);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void collectNearestTargets(TunnelEntity[] param0, boolean param1) {
        int var6_int = 0;
        int var9 = 0;
        int incrementValue$0 = 0;
        RuntimeException stackIn_55_0 = null;
        StringBuilder stackIn_55_1 = null;
        String stackIn_56_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        double[] var5 = null;
        Object var6 = null;
        Object var7 = null;
        int var8 = 0;
        double var9_double = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        int var17 = 0;
        int var18 = 0;
        PowerUpPickup var19 = null;
        Object var20 = null;
        Object var21 = null;
        int var22 = 0;
        DequeCursor var23 = null;
        Object var24 = null;
        TunnelEntity var24_ref = null;
        double[] var25 = null;
        Object var26 = null;
        TunnelEntity var26_ref = null;
        Object var27 = null;
        Object var28 = null;
        double[] var30 = null;
        Object var31 = null;
        TunnelEntity var31_ref = null;
        Object var32 = null;
        TunnelEntity var32_ref = null;
        double var9_doubleLifetime1;
        double var11Lifetime1;
        double var13Lifetime1;
        double var15Lifetime1;
        int var17Lifetime1;
        var24 = null;
        var26 = null;
        var31 = null;
        var32 = null;
        var18 = Confined.field_J ? 1 : 0;
        try {
          var23 = this.field_A.field_w;
          var4 = 0;
          var30 = new double[param0.length];
          var25 = var30;
          var5 = var25;
          for (var6_int = 0; param0.length > var6_int; var6_int++) {
            param0[var6_int] = null;
            var5[var6_int] = 1.7976931348623157e+308;
          }
          var23.startForwardAt((IntrusiveNode) (this), 0);
          var24_ref = (TunnelEntity) (var23.nextNode(0));
          var6 = var24_ref;
          var23.startBackwardAt((IntrusiveNode) (this), 6);
          var26_ref = (TunnelEntity) (var23.previousNode(122));
          var7 = var26_ref;
          if (var24_ref != null &&
            (this.field_D - var24_ref.field_D) * (-var24_ref.field_D + this.field_D) > var30[var4]) {
            var6 = null;
          }
          if (var26_ref != null &&
            var30[var4] < (var26_ref.field_D - this.field_D) * (-this.field_D + var26_ref.field_D)) {
            var7 = null;
          }
          if (param1) {
            var19 = (PowerUpPickup) null;
            this.onPowerUpContact((PowerUpPickup) null, (byte) -6);
          }
          scanLoop1: while (true) {
            if (var6 == null &&
              var7 == null) {
              var8 = 0;
              for (var9 = 1; param0.length > var9; var9++) {
                if (param0[var9] == null) {
                  incrementValue$0 = var8;
                  var8++;
                  param0[var9] = param0[incrementValue$0];
                }
              }
              return;
            }
            if (var6 != null && (var7 == null ||
              this.field_D - ((TunnelEntity) (var6)).field_D < ((TunnelEntity) (var7)).field_D - this.field_D)) {
              var20 = var6;
              var27 = var20;
              if (!((TunnelEntity) (var27)).field_z &&
                ((TunnelEntity) (var27)).canBeTargetedBy(true, (TunnelEntity) (this))) {
                var9_double = -this.field_E + ((TunnelEntity) (var27)).field_E;
                var11 = ((TunnelEntity) (var27)).field_t - this.field_t;
                var13 = -this.field_D + ((TunnelEntity) (var27)).field_D;
                var15 = var13 * var13 + (var11 * var11 + var9_double * var9_double);
                var17 = 0;
                while (param0.length > var17) {
                  if (null != param0[var17] &&
                    !(var30[var17] > var15)) {
                    var17++;
                    continue;
                  }
                  param0[var17] = (TunnelEntity) (var20);
                  var30[var17] = var15;
                  if (var4 != var17) {
                    break;
                  }
                  var4 = this.findLargestValueIndex(0, var30);
                  break;
                }
              }
              var23.startForwardAt((IntrusiveNode) (var6), 0);
              var6 = (TunnelEntity) (var23.nextNode(0));
              if (null == var6) {
                continue;
              }
              if (!((this.field_D - ((TunnelEntity) (var6)).field_D) * (this.field_D - ((TunnelEntity) (var6)).field_D) > var30[var4])) {
                continue;
              }
              var6 = null;
              continue;
            }
            var21 = var7;
            var28 = var21;
            if (!((TunnelEntity) (var28)).field_z &&
              ((TunnelEntity) (var28)).canBeTargetedBy(true, (TunnelEntity) (this))) {
              var9_doubleLifetime1 = ((TunnelEntity) (var28)).field_E - this.field_E;
              var11Lifetime1 = ((TunnelEntity) (var28)).field_t - this.field_t;
              var13Lifetime1 = -this.field_D + ((TunnelEntity) (var28)).field_D;
              var15Lifetime1 = var11Lifetime1 * var11Lifetime1 + var9_doubleLifetime1 * var9_doubleLifetime1 + var13Lifetime1 * var13Lifetime1;
              var22 = 0;
              var17Lifetime1 = var22;
              while (var22 < param0.length) {
                if (null != param0[var22] &&
                  !(var30[var22] > var15Lifetime1)) {
                  var22++;
                  continue;
                }
                param0[var22] = (TunnelEntity) (var21);
                var30[var22] = var15Lifetime1;
                if (var22 == var4) {
                  var4 = this.findLargestValueIndex(0, var30);
                  break;
                }
                var23.startBackwardAt((IntrusiveNode) (var7), 6);
                var31_ref = (TunnelEntity) (var23.previousNode(-71));
                if (var31_ref == null) {
                  continue scanLoop1;
                }
                if (!(var30[var4] < (-this.field_D + var31_ref.field_D) * (-this.field_D + var31_ref.field_D))) {
                  continue scanLoop1;
                }
                var7 = null;
                continue scanLoop1;
              }
            }
            var23.startBackwardAt((IntrusiveNode) (var7), 6);
            var32_ref = (TunnelEntity) (var23.previousNode(-71));
            if (var32_ref == null) {
              continue;
            }
            if (!(var30[var4] < (-this.field_D + var32_ref.field_D) * (-this.field_D + var32_ref.field_D))) {
              continue;
            }
            var7 = null;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_55_0 = var3;
          stackIn_55_1 = new StringBuilder().append("ee.BA(");
          if (param0 == null) {
            stackIn_56_2 = "null";
          } else {
            stackIn_56_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_55_0), ((StringBuilder) (Object) stackIn_55_1).append(stackIn_56_2).append(',').append(param1).append(')').toString());
        }
    }

    void onDampedProjectileContact(byte param0, DampedProjectile param1) {
        try {
          param1.onMovingEntityContact(true, this);
          if (param0 != 9) {
            this.field_M = -0.688303011888119;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.M(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    void onLightningArcContact(LightningArc param0, boolean param1) {
        try {
          this.applyDamage(14170, false, param0.field_u);
          if (!param1) {
            this.field_L = -0.23152132377068765;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.CA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void computeContactVelocityCorrection(MovingTunnelEntity param0, int param1) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var3_double = 0.0;
        RuntimeException var3 = null;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        DampedProjectile var17 = null;
        double var9Lifetime1;
        try {
          var3_double = param0.field_E - this.field_E;
          var5 = -this.field_t + param0.field_t;
          var7 = param0.field_D - this.field_D;
          var9 = Math.sqrt(var3_double * var3_double + var5 * var5 + var7 * var7);
          if (var9 < 0.001) {
            var9 = 0.001;
          }
          var5 = var5 / var9;
          var3_double = var3_double / var9;
          var7 = var7 / var9;
          if (param1 != 12) {
            var17 = (DampedProjectile) null;
            this.onDampedProjectileContact((byte) -51, (DampedProjectile) null);
          }
          var11 = -param0.field_K + this.field_K;
          var13 = -param0.field_G + this.field_G;
          var15 = this.field_L - param0.field_L;
          var9Lifetime1 = var5 * var13 + var3_double * var11 + var7 * var15 + 0.1;
          if (0.1 > var9Lifetime1) {
            var9Lifetime1 = 0.1;
          }
          ProjectedSpriteSupport.field_a = var9Lifetime1 * var5 - var13;
          IndexedSpriteState.field_f = -var11 + var9Lifetime1 * var3_double;
          EntityMotionSnapshot.field_e = var9Lifetime1 * var7 - var15;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("ee.U(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    boolean participatesInTunnelCollisions(int param0) {
        if (param0 != 8) {
          return false;
        }
        return true;
    }

    void onExpandingPulseContact(boolean param0, ExpandingPulseProjectile param1) {
        try {
          if (param0) {
            this.field_N = true;
          }
          param1.onMovingEntityContact(true, this);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ee.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_P = "1 metre to Level <%1>";
        field_J = "<col=FFFFFF>Homing missiles:</col> these are much like concussion missiles, except they will automatically select a target and attempt to steer into it. Use <col=FFFFFF><%0></col> to fire. Can be unreliable with small, fast-moving aliens.";
        field_I = new int[]{15, 8, 12, 9};
        field_O = new int[][]{new int[field_I[0]], new int[field_I[1]], new int[field_I[2]], new int[field_I[3]]};
        field_H = new int[][]{new int[field_I[0]], new int[field_I[1]], new int[field_I[2]], new int[field_I[3]]};
    }
}
