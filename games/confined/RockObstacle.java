/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RockObstacle extends MovingTunnelEntity {
    static MeshData field_T;
    private int field_V;
    private double field_S;
    static String field_U;
    private Quaternion field_W;
    private int field_R;
    private Quaternion field_Q;

    final boolean canBeTargetedBy(boolean param0, TunnelEntity param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            return true;
          }
          field_U = (String) null;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("u.CB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final boolean isAlliedWithPlayer(int param0) {
        if (param0 >= -54) {
          return true;
        }
        return false;
    }

    final double applyDamage(int param0, boolean param1, double param2) {
        if (param0 != 14170) {
          this.updateForTunnelSegment(96, -108);
          this.field_S = this.field_S - param2;
          if (!(0.0 >= this.field_S)) {
            return 0.0;
          }
          this.destroyEntity(10797);
          return -this.field_S;
        }
        this.field_S = this.field_S - param2;
        if (!(0.0 >= this.field_S)) {
          return 0.0;
        }
        this.destroyEntity(10797);
        return -this.field_S;
    }

    final void handleDestruction(int param0) {
        int var8 = 0;
        double var2;
        double var4;
        int var6;
        int var7;
        RockObstacle var9;
        double var10;
        double var12;
        double var14;
        int var16;
        ExplosionEffect var18;
        ExplosionEffect var19;
        var16 = Confined.field_J ? 1 : 0;
        if (this.field_V >= 2) {
          if (GameSession.field_I) {
            var18 = this.spawnExplosionEffect((byte) 120, DialogMessagePane.field_U, 1.0);
            var18.field_M.field_m = 96 >> this.field_V;
          }
        } else {
          var2 = 0.25 * this.field_M;
          var4 = var2 * 16.0 / 1.0;
          var6 = (int)(-this.field_S / var4);
          if (0 > var6) {
            var6 = 0;
          }
          if (var6 > 4) {
            var6 = 4;
          }
          this.field_S = this.field_S + var4 * (double)var6;
          if (this.field_V == 0) {
            var7 = HighscoreGroup.field_f[1] + 4 * HighscoreGroup.field_f[2];
          } else {
            var7 = HighscoreGroup.field_f[2];
          }
          this.field_A.addScore((byte) 50, var7 * var6);
          for (var8 = 0; -var6 + 4 > var8; var8++) {
            var9 = new RockObstacle(this.field_A, this.field_E, this.field_t, this.field_D, 0.6299605249474366 * this.field_C, var2, this.field_V + 1);
            var10 = 1.998 * Math.random() - 0.999;
            var12 = Math.sqrt(1.0 - var10 * var10) * 0.04;
            var14 = 6.283185307179586 * Math.random();
            var9.field_K = Math.sin(var14) * var12;
            var9.field_G = Math.cos(var14) * var12;
            var9.field_L = var10 * 0.04;
            ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), param0 - 26402, var9);
            if (this.field_S < 0.0) {
              GameSession.field_I = false;
              this.field_S = -var9.applyDamage(14170, true, -this.field_S);
              GameSession.field_I = true;
            }
          }
          if (GameSession.field_I) {
            var19 = this.spawnExplosionEffect((byte) 120, DialogMessagePane.field_U, 1.0);
            var19.field_M.field_m = 96 >> this.field_V;
          }
        }
        if (param0 != 26402) {
          this.applyCollisionDamage(84, -0.09469503278387087);
        }
        this.field_A.addScore((byte) 50, HighscoreGroup.field_f[this.field_V]);
    }

    private RockObstacle(GameSession param0, double param1, double param2, double param3, double param4, double param5, int param6) {
        super(param0, param1, param2, param3, param4, param5);
        double var13_double = 0.0;
        double var15 = 0.0;
        double var17 = 0.0;
        this.field_W = new Quaternion();
        this.field_Q = new Quaternion();
        try {
          this.field_V = param6;
          this.field_R = (int)(Math.random() * 3.99);
          this.field_S = 16.0 * param5 / 1.0;
          var13_double = -0.999 + Math.random() * 1.998;
          var15 = Math.sqrt(1.0 - var13_double * var13_double);
          var17 = 2.0 * (Math.random() * 3.141592653589793);
          this.field_Q.setFromAxisAngle(0.1 * Math.random(), var13_double, var15 * Math.sin(var17), Math.cos(var17) * var15, 7);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "u.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        if (this.field_N) {
          return;
        }
        try {
          if (param2 > -5) {
            this.field_Q = (Quaternion) null;
          }
          this.drawLitEntityModel(DisplayNameSelectionPanel.field_R[this.field_V][this.field_R], this.field_W, param4, (byte) 64, param1, param0, param3, 128);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "u.QA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean canBeHitByLightningArcFrom(TunnelEntity param0, byte param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 72) {
            RockObstacle.clearStaticReferences((byte) 61);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("u.WA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean canBeHitByProjectileRay(int param0) {
        if (param0 != 5) {
          return true;
        }
        return true;
    }

    final void applyCollisionDamage(int param0, double param1) {
        int var4 = 92 % ((-16 - param0) / 34);
    }

    final void updateForTunnelSegment(int param0, int param1) {
        this.field_W.multiplyRotation(param0 ^ -11789, this.field_Q);
        super.updateForTunnelSegment(param0, param1);
        if (0.0 > this.field_D) {
          this.field_s = 2;
          this.field_z = true;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_T = null;
        field_U = null;
        if (param0 != -118) {
          field_T = (MeshData) null;
        }
    }

    RockObstacle(GameSession param0, double param1, double param2, double param3) {
        this(param0, param1, param2, param3, 0.4, 1.0, 0);
        double var8_double = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var10Lifetime1;
        try {
          var8_double = 1.998 * Math.random() - 0.999;
          var10 = Math.sqrt(-(var8_double * var8_double) + 1.0);
          var12 = Math.random() * 6.283185307179586;
          var14 = Math.sin(var12) * var10;
          var16 = var10 * Math.cos(var12);
          var10Lifetime1 = Math.pow(Math.random(), 0.3333333333333333) * 0.01;
          this.field_G = var10Lifetime1 * var16;
          this.field_L = var10Lifetime1 * var8_double;
          this.field_K = var10Lifetime1 * var14;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "u.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_U = "<col=FFFFFF>Ctrl</col> also still works.";
    }
}
