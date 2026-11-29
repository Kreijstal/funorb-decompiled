/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class EnemyShip extends MovingTunnelEntity {
    static int field_rb;
    Quaternion field_Eb;
    Quaternion field_tb;
    EntityShieldEffects field_fb;
    EntityMotionSnapshot field_nb;
    DynamicLight field_ib;
    double field_qb;
    int field_ob;
    double field_Y;
    private LightningArc field_mb;
    double field_cb;
    private double field_T;
    boolean field_ab;
    private double field_bb;
    double field_ub;
    int field_Ab;
    private double field_Q;
    double field_Db;
    EnemyFighter field_eb;
    boolean field_db;
    boolean field_kb;
    private double field_Cb;
    double field_X;
    double field_hb;
    private int field_jb;
    boolean field_vb;
    private double field_lb;
    double field_Z;
    boolean field_yb;
    double field_xb;
    double field_R;
    private SpatialSoundSource field_pb;
    int field_zb;
    boolean field_gb;
    int field_sb;
    private double field_U;
    boolean field_S;
    int field_wb;
    int field_V;
    int field_Bb;
    int field_W;

    final void randomizeTunnelMotionFromPosition(byte param0, int param1) {
        double stackIn_3_1 = 0.0;
        double var3;
        double var5;
        double var7;
        double var9;
        double var11;
        double var13;
        double var15;
        double var17;
        int var19;
        double var17Lifetime1;
        var19 = Confined.field_J ? 1 : 0;
        this.field_A.field_x.interpolateCrossSectionCenter(3, param1, this.field_D);
        var3 = this.field_E - this.field_A.field_x.field_B;
        var5 = this.field_t - this.field_A.field_x.field_G;
        var7 = Math.sqrt(var5 * var5 + var3 * var3);
        if (var7 >= 0.001) {
          stackIn_3_1 = Math.atan2(var3, -var5);
        } else {
          stackIn_3_1 = Math.random() * 6.283185307179586;
        }
        this.field_hb = stackIn_3_1;
        if (param0 < 124) {
          this.field_V = -58;
        }
        var9 = 6.283185307179586 * Math.random();
        var11 = this.field_A.field_J.field_b * Math.sin(var9);
        var13 = this.field_A.field_J.field_b * Math.cos(var9);
        this.field_qb = var11;
        var15 = this.field_A.field_x.getMinimumRadiusAfterClearance((byte) 78, this.field_C);
        if (var7 > var15) {
          var7 = var15;
        }
        if (Math.random() < var7 / var15) {
          this.field_R = 0.0;
          this.field_X = 1.5707963267948966;
          this.field_Db = Math.random() * var13;
          var17 = -var15 + (var7 + var15) * Math.random();
          var15 = Math.random() * (var15 - var7) + var7;
          this.field_ub = 0.5 * (var15 + var17);
          this.field_Z = (-var17 + var15) * 0.5;
        } else {
          this.field_X = 6.283185307179586 * Math.random();
          this.field_R = Math.random() * 0.2;
          this.field_Db = Math.random() * var13;
          this.field_ub = 0.0;
          this.field_Z = Math.random() * (var15 - var7) + var7;
        }
        if (!(this.field_Z >= 0.001)) {
          this.field_cb = 6.283185307179586 * Math.random();
        } else {
          var17Lifetime1 = (-this.field_ub + var7) / this.field_Z;
          if (!(var17Lifetime1 >= 1.0)) {
            if (var17Lifetime1 <= -1.0) {
              this.field_cb = 3.141592653589793;
            } else {
              this.field_cb = Math.asin(var17Lifetime1);
              if (0.5 <= Math.random()) {
                this.field_cb = -this.field_cb + 3.141592653589793;
              }
            }
          } else {
            this.field_cb = 0.0;
          }
        }
    }

    abstract TunnelEntity createEnergyBolt(byte param0);

    final void shiftWorldOrigin(double param0, byte param1, double param2, double param3) {
        super.shiftWorldOrigin(param0, param1, param2, param3);
        this.field_nb.shiftSnapshotOrigin(param0, param3, param2, 100);
    }

    final static void writeRsaXteaEnvelope(PacketBuffer param0, java.math.BigInteger param1, int param2, int param3, byte[] param4, java.math.BigInteger param5, int param6) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = Confined.field_J ? 1 : 0;
        try {
          var7_int = QuickChatPhraseArchive.alignLengthToEightBytes((byte) 125, param6);
          if (CanvasRasterBufferFactory.field_d == null) {
            CanvasRasterBufferFactory.field_d = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = CanvasRasterBufferFactory.field_d.nextInt();
          }
          if (null == ArchiveNetworkClient.field_b ||
            !(var7_int <= ArchiveNetworkClient.field_b.payload.length)) {
            ArchiveNetworkClient.field_b = new PacketBuffer(var7_int);
          }
          ArchiveNetworkClient.field_b.position = 0;
          ArchiveNetworkClient.field_b.writeBytes(param6, param3, param4, 109);
          ArchiveNetworkClient.field_b.padZerosTo(var7_int, (byte) 25);
          ArchiveNetworkClient.field_b.encryptXtea(65280, var13);
          if (null == DiskCacheWorker.field_j ||
            !(100 <= DiskCacheWorker.field_j.payload.length)) {
            DiskCacheWorker.field_j = new PacketBuffer(100);
          }
          DiskCacheWorker.field_j.position = 0;
          DiskCacheWorker.field_j.writeByte(117, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            DiskCacheWorker.field_j.writeInt(-126, var13[var11]);
            var11++;
          }
          DiskCacheWorker.field_j.writeShort(param6, 8);
          DiskCacheWorker.field_j.applyRsa(param1, 0, param5);
          if (param2 <= 29) {
            field_rb = 41;
          }
          param0.writeBytes(DiskCacheWorker.field_j.position, 0, DiskCacheWorker.field_j.payload, 93);
          param0.writeBytes(ArchiveNetworkClient.field_b.position, 0, ArchiveNetworkClient.field_b.payload, 127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("id.LB(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param5 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param6).append(')').toString());
        }
    }

    final void dispatchEntityCollision(TunnelEntity param0, int param1) {
        try {
          if (param1 >= -81) {
            this.shiftWorldOrigin(-0.8161853895945157, (byte) -4, -0.33336518185274866, 0.5249105804573666);
          }
          param0.onMovingEntityContact(true, (MovingTunnelEntity) (this));
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "id.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final double[] getPositionAndVelocity(int param0) {
        if (param0 != 3008) {
          this.field_db = true;
        }
        return this.field_nb.getPositionAndVelocity(16777215);
    }

    final void placeShipOnTunnelPath(int param0, int param1) {
        double var3 = this.field_ub + this.field_Z * Math.sin(this.field_cb);
        if (param1 >= -52) {
          this.updateShipSteering(110, (byte) -60);
        }
        this.field_A.field_x.interpolateCrossSectionCenter(3, param0, this.field_D);
        this.field_E = this.field_A.field_x.field_B + var3 * Math.sin(this.field_hb);
        this.field_t = this.field_A.field_x.field_G - var3 * Math.cos(this.field_hb);
        this.advanceTunnelMotionAngles(12);
        var3 = this.field_ub + this.field_Z * Math.sin(this.field_cb);
        this.field_A.field_x.interpolateCrossSectionCenter(3, param0, this.field_L + this.field_D);
        this.field_K = this.field_A.field_x.field_B + var3 * Math.sin(this.field_hb) - this.field_E;
        this.field_G = this.field_A.field_x.field_G - Math.cos(this.field_hb) * var3 - this.field_t;
        if (this.field_yb) {
          this.aimAtPlayer(0.0, 1.0, false, 0.0);
        }
        if (this.field_gb) {
          this.aimAlongTunnel(0.0, true, 0.0, 1.0);
        }
    }

    final void aimAtPlayer(double param0, double param1, boolean param2, double param3) {
        this.field_yb = true;
        double var8 = this.field_A.field_B.field_Lb.field_i - this.field_E;
        double var10 = -this.field_t + this.field_A.field_B.field_Lb.field_f;
        double var12 = this.field_A.field_B.field_Lb.field_j - this.field_D;
        this.alignShipAxis(param3, var8, (byte) 121, var12, var10, param0, param1);
        if (param2) {
          TunnelEntity var14 = (TunnelEntity) null;
          this.canBeTargetedBy(false, (TunnelEntity) null);
        }
    }

    void collectEntityLights(PrimaryNodeDeque param0, byte param1) {
        try {
          this.field_fb.addShieldLight(-104, param0);
          int var3_int = 70 / ((-2 - param1) / 62);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "id.OA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean canBeTargetedBy(boolean param0, TunnelEntity param1) {
        RuntimeException var3 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            this.configureTunnelOscillation(0.3696081545462991, -1.49477050488514, 0.3668563040992294, -1.7765318072222878, -0.8734525371023923, (byte) -19, 1.6304989655706312, 1.0689660871787772, 0.6101916020456307);
          }
          stackIn_6_0 = (this.field_ob < 128) && (param1.isAlliedWithPlayer(-63));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("id.CB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static GameCanvas createFullscreenCanvas(int param0, PlatformTaskDispatcher param1, int param2, int param3, int param4, int param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        GameCanvas var7 = null;
        PlatformTaskDispatcher var8 = null;
        java.awt.Frame var9 = null;
        Object stackIn_2_0 = null;
        GameCanvas stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = BasicMine.openFullscreenFrame(param4, param5, param3, param2, param1, 23221);
          var6 = var9;
          if (var9 == null) {
            stackIn_2_0 = null;
            return (GameCanvas) (stackIn_2_0);
          }
          if (param0 != 2401) {
            var8 = (PlatformTaskDispatcher) null;
            EnemyShip.createFullscreenCanvas(62, (PlatformTaskDispatcher) null, 51, -70, 79, 121);
          }
          var7 = new GameCanvas();
          var7.field_e = var9;
          var7.field_e.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param2, param5);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_6_0 = var7;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_9_0 = var6_ref;
          stackIn_9_1 = new StringBuilder().append("id.TB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    abstract TunnelEntity createMissile(byte param0);

    abstract void updateShipSteering(int param0, byte param1);

    final boolean canBeHitByProjectileRay(int param0) {
        if (param0 != 5) {
          return false;
        }
        return true;
    }

    private final void turnShipAxisToward(double param0, boolean param1, double param2, double param3) {
        double var23 = 0.0;
        double[] var27 = new double[12];
        double[] var26 = var27;
        double[] var25 = var26;
        double[] var8 = var25;
        this.field_Eb.writeRotationMatrix((byte) 75, var27);
        double var9 = var27[9] * this.field_Cb + (var27[3] * this.field_bb + var27[6] * this.field_U);
        double var11 = this.field_Cb * var27[10] + (var27[4] * this.field_bb + var27[7] * this.field_U);
        double var13 = this.field_Cb * var27[11] + (var27[5] * this.field_bb + var27[8] * this.field_U);
        if (param1) {
          this.placeShipOnTunnelPath(123, -65);
        }
        double var15 = -(var13 * param3) + param2 * var11;
        double var17 = -(var9 * param2) + param0 * var13;
        double var19 = -(param0 * var11) + param3 * var9;
        double var21 = Math.sqrt(var19 * var19 + (var17 * var17 + var15 * var15));
        if (var21 >= 0.0001) {
          var19 = var19 / var21;
          var15 = var15 / var21;
          var17 = var17 / var21;
          var23 = Math.atan2(var21, var11 * param3 + var9 * param0 + var13 * param2);
          if (0.1 < var23) {
            var23 = 0.1;
          }
          AccountNameDecodingSupport.field_e.setFromAxisAngle(var23, var19, var15, var17, 7);
          this.field_Eb.multiplyRotation(-100, AccountNameDecodingSupport.field_e);
        }
    }

    final void tickEnemyShipMotion(byte param0, int param1) {
        this.field_fb.tickShieldEffects(this.field_nb, 3);
        this.field_Eb.multiplyRotation(-51, this.field_tb);
        this.field_K = this.field_K * 0.998;
        this.field_L = this.field_L * 0.998;
        this.field_G = this.field_G * 0.998;
        int var3 = -11 / ((param0 - 37) / 43);
        super.updateForTunnelSegment(11878, param1);
        this.field_nb.advanceSampledPosition(16777215);
        if (this.field_ob > 0) {
          this.field_ob = this.field_ob - 16;
        }
        if (128 > this.field_ob) {
          this.field_nb.captureEntityMotion(118);
        }
    }

    final void initializeShipLightning(int param0) {
        this.field_mb = new LightningArc((TunnelEntity) (this), IntArrayReadRequest.field_r);
        this.field_pb = new SpatialSoundSource((TunnelEntity) (this), BeamSoundSource.field_F);
        if (param0 != 22475) {
          this.field_vb = true;
        }
        this.field_pb.field_m = 0;
    }

    final boolean isAlliedWithPlayer(int param0) {
        if (param0 >= -54) {
          this.field_mb = (LightningArc) null;
          return false;
        }
        return false;
    }

    final boolean canBeHitByLightningArcFrom(TunnelEntity param0, byte param1) {
        RuntimeException var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 72) {
            stackIn_4_0 = param0.isAlliedWithPlayer(-59);
            return stackIn_4_0;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("id.WA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void alignShipAxis(double param0, double param1, byte param2, double param3, double param4, double param5, double param6) {
        double var30 = 0.0;
        double var30Lifetime1;
        this.field_bb = param5;
        this.field_U = param0;
        this.field_Cb = param6;
        double[] var34 = new double[12];
        double[] var33 = var34;
        double[] var32 = var33;
        double[] var14 = var32;
        this.field_Eb.writeRotationMatrix((byte) 41, var34);
        double var15 = var34[6] * param0 + param5 * var34[3] + var34[9] * param6;
        int var21 = -66 % ((54 - param2) / 63);
        double var17 = param6 * var34[10] + (param0 * var34[7] + var34[4] * param5);
        double var19 = var34[11] * param6 + (param5 * var34[5] + param0 * var34[8]);
        double var22 = -(param4 * var19) + var17 * param3;
        double var24 = param1 * var19 - param3 * var15;
        double var26 = param4 * var15 - var17 * param1;
        double var28 = Math.sqrt(var24 * var24 + var22 * var22 + var26 * var26);
        if (var28 >= 0.0001) {
          var26 = var26 / var28;
          var22 = var22 / var28;
          var24 = var24 / var28;
          var30 = Math.atan2(var28, var19 * param3 + (param1 * var15 + var17 * param4));
          AccountNameDecodingSupport.field_e.setFromAxisAngle(var30, var26, var22, var24, 7);
          this.field_Eb.multiplyRotation(-13, AccountNameDecodingSupport.field_e);
        }
        var26 = param3;
        var22 = param1;
        var24 = param4;
        var28 = 1.0 / Math.sqrt(var26 * var26 + (var22 * var22 + var24 * var24));
        var24 = var24 * var28;
        var22 = var22 * var28;
        var26 = var26 * var28;
        var30Lifetime1 = 6.283185307179586 * Math.random();
        AccountNameDecodingSupport.field_e.setFromAxisAngle(var30Lifetime1, var26, var22, var24, 7);
        this.field_Eb.multiplyRotation(-40, AccountNameDecodingSupport.field_e);
    }

    EnemyShip(GameSession param0, double param1, double param2, double param3, double param4, double param5, double param6, double param7, double param8, boolean param9, int param10, double param11, double param12) {
        super(param0, param1, param2, param3, param7, param8);
        this.field_Eb = new Quaternion();
        this.field_tb = new Quaternion();
        this.field_nb = new EntityMotionSnapshot((MovingTunnelEntity) (this));
        this.field_ib = new DynamicLight((TunnelEntity) (this));
        this.field_yb = false;
        this.field_eb = null;
        this.field_jb = 0;
        this.field_lb = 5.0;
        this.field_Q = 0.0;
        this.field_gb = false;
        try {
          this.field_K = param4;
          this.field_G = param5;
          this.field_L = param6;
          this.field_nb.captureEntityMotion(118);
          this.field_fb = new EntityShieldEffects((MovingTunnelEntity) (this), false, param9, param10);
          this.field_xb = param11;
          this.field_T = param12;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "id.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    final double applyDamage(int param0, boolean param1, double param2) {
        if (param0 != 14170) {
          this.field_Q = 0.0065937605579924185;
        }
        return this.field_fb.applyDamageThroughShield(0, false, param1, param2);
    }

    EnemyShip(GameSession param0, double param1, double param2, double param3, int param4, double param5, double param6) {
        this(param0, 0.0, 0.0, param1, 0.0, 0.0, 0.0, param2, param3, true, param4, param5, param6);
        try {
          this.initializeShipLightning(22475);
          this.field_lb = 2.0;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "id.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final void steerAlongTunnelPath(byte param0, int param1) {
        double var3 = this.field_ub + this.field_Z * Math.sin(this.field_cb);
        this.field_A.field_x.interpolateCrossSectionCenter(3, param1, this.field_D);
        double var5 = this.field_A.field_x.field_B + var3 * Math.sin(this.field_hb);
        double var7 = this.field_A.field_x.field_G - Math.cos(this.field_hb) * var3;
        this.advanceTunnelMotionAngles(12);
        var3 = this.field_ub + this.field_Z * Math.sin(this.field_cb);
        this.field_A.field_x.interpolateCrossSectionCenter(3, param1, this.field_L + this.field_D);
        double var9 = this.field_A.field_x.field_B + Math.sin(this.field_hb) * var3 - var5 + (var5 - this.field_E) * 0.1;
        double var11 = this.field_A.field_x.field_G - Math.cos(this.field_hb) * var3 - var7 + (-this.field_t + var7) * 0.1;
        var9 = var9 - this.field_K;
        var11 = var11 - this.field_G;
        int var15 = 6 / ((param0 - 58) / 35);
        double var13 = Math.sqrt(var9 * var9 + var11 * var11);
        if (var13 > 0.04) {
          var13 = 0.04 / var13;
        } else {
          var13 = 1.0;
        }
        this.field_G = this.field_G + var11 * var13;
        this.field_K = this.field_K + var13 * var9;
    }

    final void aimAlongTunnel(double param0, boolean param1, double param2, double param3) {
        this.field_gb = param1 ? true : false;
        this.alignShipAxis(param0, 0.0, (byte) 119, -1.0, 0.0, param2, param3);
    }

    void updateForTunnelSegment(int param0, int param1) {
        int stackIn_34_1 = 0;
        Object stackIn_35_2 = null;
        double var3;
        double var5;
        double var7;
        int var9;
        double var3Lifetime1;
        var9 = Confined.field_J ? 1 : 0;
        if (this.field_A.field_y ||
          null != this.field_A.field_K) {
          this.destroyEntity(10797);
        }
        this.field_fb.tickShieldEffects(this.field_nb, param0 - 11875);
        if (this.field_yb) {
          var3 = -this.field_E + this.field_A.field_B.field_Lb.field_i;
          var5 = this.field_A.field_B.field_Lb.field_f - this.field_t;
          var7 = -this.field_D + this.field_A.field_B.field_Lb.field_j;
          this.turnShipAxisToward(var3, false, var7, var5);
        }
        this.field_Eb.multiplyRotation(-101, this.field_tb);
        if (!this.field_S) {
          this.field_V = 0;
          this.updateShipSteering(param1, (byte) 120);
          if (this.field_ab) {
            var3Lifetime1 = 0.01 * (this.field_xb + this.field_A.field_B.field_Lb.field_j - this.field_D);
            if (var3Lifetime1 >= 0.0) {
              if (0.01 < var3Lifetime1) {
                var3Lifetime1 = 0.01;
              }
              this.field_L = this.field_L + var3Lifetime1;
            }
          }
        } else {
          this.field_V = this.field_V + 1;
          this.computeTargetVelocityCorrection((TunnelEntity) (this.field_A.field_B), (byte) 106);
          this.applyVelocityCorrection(false, this.field_T, param0 + 15993);
        }
        if (this.field_gb) {
          this.turnShipAxisToward(this.field_K, false, -0.05 + this.field_L, this.field_G);
        }
        this.field_L = this.field_L * 0.98;
        this.field_K = this.field_K * 0.98;
        this.field_G = this.field_G * 0.98;
        super.updateForTunnelSegment(param0, param1);
        this.field_nb.advanceSampledPosition(param0 ^ 16765337);
        if (this.field_wb > 0) {
          this.field_Bb = this.field_Bb - 1;
          if (this.field_Bb == 0) {
            this.field_Bb = this.field_wb;
            this.field_nb.captureEntityMotion(118);
            ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), 0, this.createEnergyBolt((byte) 59));
          }
        }
        if (0 < this.field_sb) {
          this.field_W = this.field_W - 1;
          if (this.field_W == 0) {
            this.field_W = this.field_sb;
            this.field_nb.captureEntityMotion(118);
            ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), param0 - 11878, this.createMissile((byte) 96));
          }
        }
        if (this.field_jb <= 0) {
          if (this.field_Ab > 0 &&
            Math.random() < 0.01) {
            this.field_jb = 50;
            stackIn_34_1 = 0;
            if (this.field_Ab == 1) {
              stackIn_35_2 = new BasicMine(this.field_A, (MovingTunnelEntity) (this), this.field_Eb);
            } else {
              stackIn_35_2 = new ClusterMine(this.field_A, (MovingTunnelEntity) (this), this.field_Eb);
            }
            ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), stackIn_34_1, (IntrusiveNode) (stackIn_35_2));
            this.field_nb.captureEntityMotion(param0 ^ 11792);
          }
        } else {
          this.field_jb = this.field_jb - 1;
        }
        if (this.field_vb) {
          this.field_Q = this.field_Q * 0.92;
          this.field_mb.configureLightningArc(16736448, param0 ^ 11878, 50.0, 0.5);
          if (this.field_mb.selectLightningTarget((LightningArc[]) null, false, this.field_lb)) {
            this.field_nb.captureEntityMotion(param0 - 11760);
            this.field_A.field_F.addLast((IntrusiveNode) (this.field_mb), (byte) -84);
            this.field_Q = this.field_Q + 4.0;
          }
          this.field_pb.field_m = (int)(Math.sqrt(this.field_Q) * 16.0);
        }
        if (this.field_kb) {
          if (this.field_ob < 256) {
            this.field_ob = this.field_ob + 16;
          }
        } else {
          if (this.field_ob > 0) {
            this.field_ob = this.field_ob - 16;
          }
        }
        if (this.field_ob < 128) {
          this.field_nb.captureEntityMotion(118);
        }
        while (this.field_eb != null) {
          if (this.field_eb.isInactiveFighter(640)) {
            this.field_eb = this.field_eb.field_eb;
            continue;
          }
          break;
        }
        if (!this.field_ab &&
          this.field_D < 0.0 &&
          this.field_eb == null) {
          this.field_s = 2;
          this.field_z = true;
        }
    }

    final static void resendPendingHighscoreRequests(int param0, int param1) {
        HighscoresRequest var2 = null;
        int var3 = 0;
        PlatformTaskDispatcher var4 = null;
        HighscoreSubmissionRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = Confined.field_J ? 1 : 0;
        try {
          var5 = (HighscoreSubmissionRequest) (MatchingFieldValidator.field_k.beginForward(-124));
          while (var5 != null) {
            MatchingFieldValidator.writeHighscoreSubmission(param1, 74, var5);
            var5 = (HighscoreSubmissionRequest) (MatchingFieldValidator.field_k.nextForward(2123));
          }
          if (param0 != -1) {
            var4 = (PlatformTaskDispatcher) null;
            EnemyShip.createFullscreenCanvas(-71, (PlatformTaskDispatcher) null, 89, -73, -25, -28);
          }
          var2 = (HighscoresRequest) (RichTextWidget.field_T.beginForward(59));
          while (var2 != null) {
            ProgressMessageDialog.writeHighscoreQueryRequest(param1, var2, param0 ^ -21822);
            var2 = (HighscoresRequest) (RichTextWidget.field_T.nextForward(2123));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2_ref), "id.VB(" + param0 + ',' + param1 + ')');
        }
    }

    final void advanceTunnelMotionAngles(int param0) {
        int var4 = Confined.field_J ? 1 : 0;
        double var2 = this.field_Db * Math.sin(this.field_X);
        if (param0 != 12) {
          this.field_yb = false;
        }
        this.field_hb = this.field_hb + var2;
        while (this.field_hb >= 6.283185307179586) {
          this.field_hb = this.field_hb - 6.283185307179586;
        }
        while (this.field_hb < 0.0) {
          this.field_hb = this.field_hb + 6.283185307179586;
        }
        this.field_cb = this.field_cb + this.field_qb;
        while (this.field_cb >= 6.283185307179586) {
          this.field_cb = this.field_cb - 6.283185307179586;
        }
        while (0.0 > this.field_cb) {
          this.field_cb = this.field_cb + 6.283185307179586;
        }
        this.field_X = this.field_X + this.field_R;
        while (this.field_X >= 6.283185307179586) {
          this.field_X = this.field_X - 6.283185307179586;
        }
        while (this.field_X < 0.0) {
          this.field_X = this.field_X + 6.283185307179586;
        }
    }

    final void configureTunnelOscillation(double param0, double param1, double param2, double param3, double param4, byte param5, double param6, double param7, double param8) {
        param4 = param4 * 6.283185307179586;
        double var18 = param1 * Math.sin(param4);
        if (param5 < 24) {
          this.field_jb = -4;
        }
        double var20 = Math.cos(param4) * param1;
        this.field_hb = param6 * 6.283185307179586;
        if (!(param8 >= 0.5)) {
          this.field_ub = param7 * param0;
          this.field_qb = var18;
          this.field_cb = 6.283185307179586 * param2;
          this.field_Z = -this.field_ub + param7;
          this.field_X = 1.5707963267948966;
          this.field_R = 0.0;
          this.field_Db = param3 * var20;
        } else {
          this.field_qb = var18;
          this.field_R = 0.2 * param3;
          this.field_Db = var20 * param3;
          this.field_cb = param2 * 6.283185307179586;
          this.field_X = param0 * 6.283185307179586;
          this.field_ub = 0.0;
          this.field_Z = param7;
        }
    }

    static {
        field_rb = -1;
    }
}
