/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WingPod extends MovingTunnelEntity {
    static TrackerPlayback field_R;
    static int[] field_V;
    EntityMotionSnapshot field_Z;
    EntityShieldEffects field_ab;
    static int field_W;
    private int field_bb;
    static MeshData field_Y;
    double[] field_T;
    ProjectileRay field_Q;
    private int field_U;
    LightningArc field_X;

    final boolean canBeTargetedBy(boolean param0, TunnelEntity param1) {
        RuntimeException var3 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            stackIn_6_0 = !(param1.isAlliedWithPlayer(-107));
            return stackIn_6_0;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("h.CB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        if (this.field_N) {
          return;
        }
        this.drawModelWithSilhouetteBlend(512, true, param1, (byte) 44, NineSliceAndAchievementSupport.field_d, this.field_A.field_B.field_jb, param3, param4, param0, this.field_U);
        if (param2 >= -5) {
          return;
        }
        try {
          this.field_ab.drawProjectedShieldEffects(param3, param1, (byte) 125);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "h.QA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean canBeHitByProjectileRay(int param0) {
        if (param0 != 5) {
          return true;
        }
        return true;
    }

    final void collectEntityLights(PrimaryNodeDeque param0, byte param1) {
        try {
          int var3_int = 61 / ((-2 - param1) / 62);
          this.field_ab.addShieldLight(-117, param0);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "h.OA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void onPowerUpContact(PowerUpPickup param0, byte param1) {
        try {
          int var3_int = 53 % ((param1 + 35) / 60);
          param0.applyPowerUpToShip((byte) -77, this.field_A.field_B);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "h.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean participatesInTunnelCollisions(int param0) {
        boolean stackIn_7_0 = false;
        if (param0 != 8) {
          this.field_U = -15;
        }
        stackIn_7_0 = (this.field_A.field_K == null) || !(this.field_D > this.field_A.field_x.field_r[-1 + this.field_A.field_x.field_a]);
        return stackIn_7_0;
    }

    final double[] getPositionAndVelocity(int param0) {
        if (param0 != 3008) {
          this.canBeHitByProjectileRay(-47);
        }
        return this.field_Z.getPositionAndVelocity(param0 + 16774207);
    }

    final static void resetRunAndStageState(byte param0, boolean param1) {
        OverlayStateSupport.resetOverlayState(false);
        TunnelMesh.field_J = null;
        if (param0 != -6) {
          WingPod.clearDeclaredStaticReferences(95);
        }
        StrongCacheEntry.field_B = 0;
        DelayedServerPacket.field_u = UnderlinedLinkRenderer.field_f;
        KeyboardInput.field_f = 0;
        StandardContentDialog.field_tb = 3001;
        HighscoresRequest.field_v.field_J.field_o = 1;
        HighscoresRequest.field_v.field_y = false;
        StartupLogoMesh.field_f = null;
        HighscoresRequest.field_v.field_J.configureCurrentStage(12631, true);
        HighscoresRequest.field_v.field_l = -HighscoresRequest.field_v.field_x.field_r[HighscoresRequest.field_v.field_x.field_t];
    }

    final void shiftWorldOrigin(double param0, byte param1, double param2, double param3) {
        super.shiftWorldOrigin(param0, param1, param2, param3);
        this.field_Z.shiftSnapshotOrigin(param0, param3, param2, 70);
    }

    final void dispatchEntityCollision(TunnelEntity param0, int param1) {
        if (param1 >= -81) {
          return;
        }
        try {
          param0.onWingPodContact(640, this);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "h.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean isAlliedWithPlayer(int param0) {
        if (param0 >= -54) {
          this.applyDamage(64, true, -1.505505235267183);
          return true;
        }
        return true;
    }

    WingPod(GameSession param0, PlayerShip param1, int param2) {
        super(param0, param1.field_E, param1.field_t, -0.1 + (-param1.field_C + param1.field_D), 0.1, 0.01);
        this.field_Z = new EntityMotionSnapshot((MovingTunnelEntity) (this));
        this.field_U = 0;
        this.field_T = new double[3];
        this.field_X = new LightningArc((TunnelEntity) (this), AccountDialogState.field_a);
        try {
          this.field_Q = new ProjectileRay((TunnelEntity) (this), (PcmSample) null, 0);
          this.field_L = param1.field_L;
          this.field_G = param1.field_G;
          this.field_bb = param2;
          this.field_K = param1.field_K;
          this.field_Z.captureEntityMotion(118);
          this.field_ab = new EntityShieldEffects((MovingTunnelEntity) (this), true, false, param1.field_Bb.field_b - 4);
          if (param1.field_Bb.field_b <= 8) {
            this.field_ab.field_d = 0;
          }
          this.field_ab.field_l = param1.field_Bb.field_l;
          if (param1.field_Gb > 0) {
            this.field_U = 256;
          }
          new SpatialSoundSource((TunnelEntity) (this), ArchiveLoadingStateAndAssets.field_b).field_w = this.field_C * 2.0;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "h.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static CoverageBitmapFont buildFontFromDecodedGlyphs(boolean param0, byte[] param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        byte[] var3 = null;
        Object stackIn_2_0 = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          var2 = new CoverageBitmapFont(param1, DualLinkNode.field_p, SkeletalAnimationRig.field_r, InteractiveWidget.field_I, TextLineMetrics.field_f, AchievementUnlockEvent.field_p, AccountReconnectAndClientResources.field_f);
          StageDirector.clearIndexedSpriteDecodeBuffers(param0);
          if (param0) {
            var3 = (byte[]) null;
            WingPod.buildFontFromDecodedGlyphs(true, (byte[]) null);
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("h.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final double applyDamage(int param0, boolean param1, double param2) {
        if (param0 != 14170) {
          return -0.6423134079966774;
        }
        return this.field_ab.applyDamageThroughShield(param0 ^ 14170, false, param1, param2);
    }

    final static void handleConnectionProgressNotice(int param0) {
        int var1;
        int var2;
        var2 = Confined.field_J ? 1 : 0;
        DropTargetWidgetContainer.field_K = false;
        GameAudioAndConnectionNotice.field_b = null;
        if (param0 != -31574) {
          field_R = (TrackerPlayback) null;
        }
        if (IntrusiveNode.field_f) {
          AccountDialogState.field_c.showConnectionFailure((byte) 92);
        } else {
          var1 = DynamicLight.field_q;
          if (var1 > 0) {
            if (var1 == 1) {
              GameAudioAndConnectionNotice.field_b = PacketAndLoadingSupport.field_b;
            } else {
              GameAudioAndConnectionNotice.field_b = CheckboxRenderer.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, GameCanvas.field_g, param0 + 32751);
            }
            GameAudioAndConnectionNotice.field_b = BufferedRandomAccessFile.joinAllText(11739, new CharSequence[]{(CharSequence) ((Object) GameAudioAndConnectionNotice.field_b), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) ScaledSpriteFrameFactory.field_a)});
          }
          AccountDialogState.field_c.closeDialog(10);
          AccountTextValue.showProgressNotice(param0 + 31574);
        }
    }

    final void handleDestruction(int param0) {
        if (param0 != 26402) {
          DynamicLight var3 = (DynamicLight) null;
          this.drawInTunnel((PrimaryNodeDeque) null, -0.7945570901746162, -12, (TunnelCamera) null, (DynamicLight) null);
        }
        ExplosionEffect var2 = this.spawnExplosionEffect((byte) -116, MouseWheelInput.field_a, 2.0);
        var2.field_M.field_w = this.field_C * 4.0;
        this.field_A.field_B.field_Nb[this.field_bb] = null;
        UiTheme.queueEntityHudMessage(AccountTextFieldRenderer.field_u, (TunnelEntity) (this), param0 - 26281, false);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_Y = null;
        field_V = null;
        field_R = null;
    }

    final boolean canBeHitByLightningArcFrom(TunnelEntity param0, byte param1) {
        RuntimeException var3 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 72) {
            this.field_Q = (ProjectileRay) null;
          }
          stackIn_5_0 = !(param0.isAlliedWithPlayer(-94));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("h.WA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final void updateForTunnelSegment(int param0, int param1) {
        int var13_int = 0;
        double var5;
        double var7;
        double var9;
        double var11;
        WingPod var14;
        int var29;
        PlayerShip var30;
        double[] var34;
        double var13;
        double var15;
        double var17;
        double var19;
        double var21;
        double var23;
        double var25;
        double var27;
        double var11Lifetime1;
        double var11Lifetime2;
        double var13Lifetime1;
        double var15Lifetime1;
        double var15Lifetime2;
        double var17Lifetime1;
        double var17Lifetime2;
        double var19Lifetime1;
        double var19Lifetime2;
        double var21Lifetime1;
        double var23Lifetime1;
        var29 = Confined.field_J ? 1 : 0;
        var30 = this.field_A.field_B;
        var34 = new double[12];
        var30.field_jb.writeRotationMatrix((byte) 122, var34);
        var5 = var34[9];
        var7 = var34[10];
        var9 = var34[11];
        var11 = 0.01;
        for (var13_int = 0; var13_int < 5; var13_int++) {
          var14 = var30.field_Nb[var13_int];
          if (var14 != null) {
            if (this == var14) {
              var11 = -0.01;
            } else {
              var15 = var14.field_E - this.field_E;
              var17 = var14.field_t - this.field_t;
              var15 = var15 + 8.0 * (var14.field_K - this.field_K);
              var17 = var17 + 8.0 * (var14.field_G - this.field_G);
              var19 = -this.field_D + var14.field_D;
              var19 = var19 + 8.0 * (var14.field_L - this.field_L);
              var21 = var15 * var5 + var7 * var17 + var19 * var9;
              var19 = var19 - var9 * var21;
              var17 = var17 - var7 * var21;
              var15 = var15 - var5 * var21;
              var23 = var19 * var19 + (var15 * var15 + var17 * var17);
              if (var23 >= 0.1) {
                var23 = 0.01 / var23;
                var17 = var17 * var23;
                var19 = var19 * var23;
                var15 = var15 * var23;
              } else {
                var15 = var11;
                var19 = 0.0;
                var17 = 0.0;
              }
              this.field_K = this.field_K - var15;
              this.field_G = this.field_G - var17;
              this.field_L = this.field_L - var19;
            }
          }
        }
        var13 = -var30.field_E + this.field_E;
        var15Lifetime1 = this.field_t - var30.field_t;
        var13 = var13 + 8.0 * (this.field_K - var30.field_K);
        var15Lifetime1 = var15Lifetime1 + (this.field_G - var30.field_G) * 8.0;
        var17Lifetime1 = -var30.field_D + this.field_D;
        var17Lifetime1 = var17Lifetime1 + (-var30.field_L + this.field_L) * 8.0;
        var19Lifetime1 = var17Lifetime1 * var9 + (var13 * var5 + var15Lifetime1 * var7);
        var15Lifetime1 = var15Lifetime1 - var19Lifetime1 * var7;
        var17Lifetime1 = var17Lifetime1 - var9 * var19Lifetime1;
        var13 = var13 - var5 * var19Lifetime1;
        var21Lifetime1 = (var30.field_C * 2.0 - Math.sqrt(var17Lifetime1 * var17Lifetime1 + (var15Lifetime1 * var15Lifetime1 + var13 * var13))) * 0.07;
        this.field_L = this.field_L + var21Lifetime1 * var17Lifetime1;
        this.field_K = this.field_K + var13 * var21Lifetime1;
        this.field_G = this.field_G + var15Lifetime1 * var21Lifetime1;
        var23Lifetime1 = -(var17Lifetime1 * var7) + var9 * var15Lifetime1;
        var25 = -(var13 * var9) + var5 * var17Lifetime1;
        this.field_G = this.field_G + 0.005 * var25;
        var27 = var13 * var7 - var15Lifetime1 * var5;
        this.field_K = this.field_K + var23Lifetime1 * 0.005;
        this.field_L = this.field_L + var27 * 0.005;
        var11Lifetime1 = -this.field_E + var30.field_E;
        var13Lifetime1 = var30.field_t - this.field_t;
        var15Lifetime2 = -this.field_D + var30.field_D;
        var17Lifetime2 = var9 * var15Lifetime2 + (var7 * var13Lifetime1 + var5 * var11Lifetime1);
        var19Lifetime2 = 0.01 + 0.05 * (-0.1 + (-var30.field_C + var17Lifetime2));
        this.field_L = 0.95 * (var19Lifetime2 * var9 + this.field_L);
        this.field_G = 0.95 * (var19Lifetime2 * var7 + this.field_G);
        this.field_K = 0.95 * (var19Lifetime2 * var5 + this.field_K);
        var11Lifetime2 = this.field_K * this.field_K + this.field_G * this.field_G + this.field_L * this.field_L;
        if (0.09 < var11Lifetime2) {
          var11Lifetime2 = 0.3 / Math.sqrt(var11Lifetime2);
          this.field_L = this.field_L * var11Lifetime2;
          this.field_K = this.field_K * var11Lifetime2;
          this.field_G = this.field_G * var11Lifetime2;
        }
        super.updateForTunnelSegment(param0, param1);
        this.field_Z.advanceSampledPosition(16777215);
        this.field_ab.tickShieldEffects(this.field_Z, 3);
        if (this.field_A.field_B.field_Gb <= 0) {
          if (this.field_U > 0) {
            this.field_U = this.field_U - 16;
          }
        } else {
          if (256 > this.field_U) {
            this.field_U = this.field_U + 16;
          }
        }
    }

    static {
        field_V = new int[]{1, 1, 1, 1, 3, 0, 0, 0, 3, 2, 2, 2, 4, 3, 2, 3, 4, 0, 2, 4, 5, 3, 5, 4, 5};
    }
}
