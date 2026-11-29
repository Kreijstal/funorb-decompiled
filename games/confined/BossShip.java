/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BossShip extends EnemyShip {
    private int field_Lb;
    private int field_ec;
    private SpatialSoundSource field_Fb;
    private int field_Sb;
    static QuickChatPhraseArchive field_Ub;
    private boolean field_Rb;
    static RgbSprite[] field_nc;
    static int field_Ob;
    private int field_Tb;
    private ProjectileRay[] field_ic;
    private boolean field_Jb;
    private int field_lc;
    static int field_hc;
    private int field_mc;
    private int field_Mb;
    private SpatialSoundSource field_cc;
    private int field_Ib;
    private int field_Vb;
    private SpatialSoundSource field_Kb;
    private int field_fc;
    private int field_Zb;
    private int field_Xb;
    static String field_jc;
    private int field_Nb;
    private int field_kc;
    private int field_Hb;
    private boolean field_ac;
    private int field_gc;
    private int field_Pb;
    private int field_Yb;
    private SpatialSoundSource field_Gb;
    private int field_Qb;
    private double[] field_bc;
    private boolean field_dc;
    static ResourceArchive field_Wb;

    public static void clearBossAndArchiveStatics(int param0) {
        if (param0 != 0) {
          String var2 = (String) null;
          BossShip.isRepeatedCharacterString((String) null, 83);
        }
        field_Wb = null;
        field_jc = null;
        field_nc = null;
        field_Ub = null;
    }

    private final void beginBossCombatPhase(int param0, int param1) {
        boolean stackIn_3_1 = false;
        boolean stackIn_6_1 = false;
        boolean stackIn_11_1 = false;
        boolean stackIn_16_1 = false;
        boolean stackIn_19_1 = false;
        boolean stackIn_22_1 = false;
        boolean stackIn_25_1 = false;
        EntityShieldEffects stackIn_27_0 = null;
        boolean stackIn_28_1 = false;
        int stackIn_31_1 = 0;
        this.field_Nb = param1;
        this.field_Ib = 250;
        stackIn_3_1 = ((1 << param1 & this.field_mc) != 0);
        this.field_Jb = stackIn_3_1;
        stackIn_6_1 = ((1 << param1 & this.field_Vb) != 0);
        this.field_dc = stackIn_6_1;
        if (!this.field_Jb) {
          this.field_Bb = 0;
          this.field_wb = 0;
        }
        stackIn_11_1 = ((1 << param1 & this.field_gc) != 0);
        this.field_kb = stackIn_11_1;
        if (!this.field_dc) {
          this.field_sb = 0;
          this.field_W = 0;
        }
        stackIn_16_1 = ((this.field_Pb & 1 << param1) != 0);
        this.field_ac = stackIn_16_1;
        stackIn_19_1 = (param0 != ~(this.field_Yb & 1 << param1));
        this.field_vb = stackIn_19_1;
        stackIn_22_1 = !(this.field_ac);
        this.field_yb = stackIn_22_1;
        stackIn_25_1 = (0 != (1 << param1 & this.field_ec));
        this.field_Rb = stackIn_25_1;
        stackIn_27_0 = this.field_fb;
        stackIn_28_1 = (0 == (1 << param1 & this.field_lc)) ? false : true;
        stackIn_27_0.field_l = stackIn_28_1;
        if ((1 << param1 & this.field_Lb) != 0) {
          stackIn_31_1 = 40;
        } else {
          stackIn_31_1 = 0;
        }
        this.field_Sb = stackIn_31_1;
        if (this.field_Rb) {
          this.field_Db = 0.0;
          this.field_qb = 0.0;
        }
        if (this.field_ac) {
          this.field_A.field_B.field_X = false;
        }
    }

    private final void advanceBossCombatPhase(boolean param0, int param1) {
        if (!param0) {
          return;
        }
        this.randomizeTunnelMotionFromPosition((byte) 125, param1);
        this.beginBossCombatPhase(-1, (this.field_Nb + 1) % this.field_Hb);
    }

    private final void setBossActionFrame(int param0, int param1) {
        int var3 = 117 / ((param0 - 57) / 56);
        this.field_Xb = param1;
        this.field_kc = -1 + EntityMotionSnapshot.field_c[this.field_Zb][param1];
        if (null != this.field_Fb) {
          this.field_Fb.field_m = this.field_Xb * 192 / EntityMotionSnapshot.field_b[this.field_Zb];
        }
    }

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var8 = 0;
        MeshData var9 = null;
        MeshData var10 = null;
        var8 = Confined.field_J ? 1 : 0;
        try {
          var9 = new MeshData(BytePayloadWriteRequest.field_n[this.field_Zb], false, true, true, true);
          var10 = var9;
          if ((1 << this.field_Zb & 7) != 0) {
            var10.applyAnimationFrame(DialWidgetRenderer.field_m, MovingTunnelEntity.field_H[this.field_Zb][this.field_Qb]);
            var10.applyAnimationFrame(DialWidgetRenderer.field_m, EntityMotionSnapshot.field_n[this.field_Zb][this.field_Xb]);
          } else {
            if (this.field_Xb != 0) {
              var10.applyAnimationFrame(DialWidgetRenderer.field_m, EntityMotionSnapshot.field_n[this.field_Zb][this.field_Xb]);
            } else {
              var9.applyAnimationFrame(DialWidgetRenderer.field_m, MovingTunnelEntity.field_H[this.field_Zb][this.field_Qb]);
            }
          }
          if (param2 > -5) {
            return;
          }
          this.drawEntityModelWithFade(this.field_ob, var10, 27902, this.field_Eb, 128, param4, param1, param3, param0);
          this.field_fb.drawProjectedShieldEffects(param3, param1, (byte) 125);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_12_0 = var7;
          stackIn_12_1 = new StringBuilder().append("wc.QA(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    BossShip(GameSession param0, int param1, double param2, int param3, int param4) {
        super(param0, param2, 1.5, 5.0, param4, 14.0, 0.001);
        int fieldTemp$0 = 0;
        int stackIn_9_1 = 0;
        RuntimeException stackIn_52_0 = null;
        StringBuilder stackIn_52_1 = null;
        String stackIn_53_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8_int = 0;
        PcmSample var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var8_intLifetime1;
        int var8_intLifetime2;
        int var8_intLifetime3;
        int var10Lifetime1;
        int var7_intLifetime1;
        this.field_Tb = 0;
        this.field_fc = 0;
        try {
          this.configureTunnelOscillation(Math.random(), param0.field_J.field_b, Math.random(), Math.random(), Math.random(), (byte) 27, Math.random(), param0.field_x.getMinimumRadiusAfterClearance((byte) 78, this.field_C), Math.random());
          this.placeShipOnTunnelPath(param1, -96);
          this.field_nb.captureEntityMotion(118);
          this.field_Zb = param3;
          this.aimAtPlayer(EmailValidationError.field_c[3 * param3], EmailValidationError.field_c[2 + 3 * param3], false, EmailValidationError.field_c[1 + 3 * param3]);
          var7_int = NumericTextAndOverlayState.field_c[param3].length / 3;
          this.field_bc = new double[3 * var7_int];
          this.field_ic = new ProjectileRay[var7_int];
          for (var8_int = 0; var8_int < var7_int; var8_int++) {
            this.field_ic[var8_int] = new ProjectileRay((TunnelEntity) (this), ArchiveIndex.field_b, 117 * var8_int);
            this.field_bc[2 + 3 * var8_int] = -1.0;
          }
          this.setBossBaseAnimationFrame(-122, 0);
          this.setBossActionFrame(115, 0);
          this.field_Y = param0.field_J.field_B;
          this.field_gc = 0;
          this.field_Yb = 0;
          this.field_lc = 0;
          this.field_Vb = 0;
          this.field_ab = true;
          this.field_mc = 0;
          if ((param0.field_J.field_n & 1024) == 0) {
            if ((param0.field_J.field_n & 512) != 0) {
              stackIn_9_1 = 1;
            } else {
              stackIn_9_1 = 0;
            }
          } else {
            stackIn_9_1 = 2;
          }
          this.field_Ab = stackIn_9_1;
          this.field_Pb = 0;
          this.field_Lb = 0;
          this.field_ec = 0;
          this.field_Hb = 0;
          var7_intLifetime1 = 63 & param0.field_J.field_n;
          while (var7_intLifetime1 != 0) {
            var8_intLifetime1 = 0;
            var9 = 0;
            for (var10 = 0; var10 < 6; var10++) {
              if ((1 << var10 & var7_intLifetime1) != 0) {
                var9++;
                if (var9 == 1 ||
                  1.0 > Math.random() * (double)var9) {
                  var8_intLifetime1 = var10;
                }
              }
            }
            var7_intLifetime1 = var7_intLifetime1 & ~(1 << var8_intLifetime1);
            fieldTemp$0 = this.field_Hb;
            this.field_Hb = this.field_Hb + 1;
            var10Lifetime1 = fieldTemp$0;
            var11 = var8_intLifetime1;
            if (var11 == 0) {
              this.field_mc = this.field_mc | 1 << var10Lifetime1;
              continue;
            }
            if (var11 == 1) {
              this.field_ec = this.field_ec | 1 << var10Lifetime1;
              continue;
            }
            if (var11 == 3) {
              this.field_Pb = this.field_Pb | 1 << var10Lifetime1;
              continue;
            }
            if (var11 == 2) {
              this.field_Vb = this.field_Vb | 1 << var10Lifetime1;
              continue;
            }
            if (5 == var11) {
              this.field_Lb = this.field_Lb | 1 << var10Lifetime1;
              continue;
            }
            if (var11 != 4) {
              continue;
            }
            this.field_gc = this.field_gc | 1 << var10Lifetime1;
          }
          if ((param0.field_J.field_n & 64) != 0) {
            this.field_Yb = this.field_Yb | this.field_Pb;
          }
          if ((param0.field_J.field_n & 256) != 0) {
            for (var8_intLifetime2 = 0; this.field_Hb > var8_intLifetime2; var8_intLifetime2++) {
              if ((1 << var8_intLifetime2 & (this.field_Lb | (this.field_ec | (this.field_Vb | this.field_mc)))) == 0) {
                this.field_gc = this.field_gc | 1 << var8_intLifetime2;
              }
            }
          }
          if ((128 & param0.field_J.field_n) != 0) {
            for (var8_intLifetime3 = 0; this.field_Hb > var8_intLifetime3; var8_intLifetime3++) {
              if (0 == (1 << var8_intLifetime3 & (this.field_Lb | this.field_gc))) {
                this.field_lc = this.field_lc | 1 << var8_intLifetime3;
              }
            }
          }
          this.field_zb = param0.field_J.field_p;
          this.beginBossCombatPhase(-1, 0);
          if (WingPod.field_R != null) {
            WingPod.field_R.queueOrderChange(MatchingFieldValidator.field_m[param3], 32);
          }
          this.field_cc = new SpatialSoundSource((TunnelEntity) (this), ResourceArchive.field_b[param3]);
          this.field_cc.field_w = this.field_C;
          this.field_cc.field_m = 192;
          var8 = TextLayout.field_h[param3];
          if (var8 != null) {
            this.field_Fb = new SpatialSoundSource((TunnelEntity) (this), var8);
            this.field_Fb.field_w = this.field_C;
            this.field_Fb.field_m = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_52_0 = var7;
          stackIn_52_1 = new StringBuilder().append("wc.<init>(");
          if (param0 == null) {
            stackIn_53_2 = "null";
          } else {
            stackIn_53_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_52_0), ((StringBuilder) (Object) stackIn_52_1).append(stackIn_53_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final TunnelEntity createMissile(byte param0) {
        double[] var2;
        Object var3;
        int var4;
        double[] var5;
        double[] var6;
        double[] var7;
        var4 = Confined.field_J ? 1 : 0;
        if (param0 != 96) {
          this.field_Lb = -59;
        }
        var7 = new double[12];
        var6 = var7;
        var5 = var6;
        var2 = var5;
        this.field_Eb.writeRotationMatrix((byte) 91, var7);
        if (this.field_zb == 0) {
          var3 = new ConcussionMissile(this.field_A, (MovingTunnelEntity) (this), var7, NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb], NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb + 1], NumericTextAndOverlayState.field_c[this.field_Zb][2 + this.field_Tb]);
        } else {
          if (this.field_zb == 1) {
            var3 = new HomingMissile(this.field_A, (MovingTunnelEntity) (this), var7, NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb], NumericTextAndOverlayState.field_c[this.field_Zb][1 + this.field_Tb], NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb + 2]);
          } else {
            var3 = new ClusterMissile(this.field_A, (MovingTunnelEntity) (this), var7, NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb], NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb + 1], NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb + 2]);
          }
        }
        this.field_Tb = (this.field_Tb + 3) % NumericTextAndOverlayState.field_c[this.field_Zb].length;
        return (TunnelEntity) (var3);
    }

    final void updateForTunnelSegment(int param0, int param1) {
        int var12 = 0;
        double var3;
        PcmSample var3_ref_bi;
        int var3_int;
        int var4;
        double var5;
        double var7;
        int var7_int;
        EnemyFighter var8;
        double var9;
        int var9_int;
        double var11;
        double var13_double;
        ProjectileRay var13;
        int var15;
        ShockwaveBlast var16;
        PcmSample var17;
        double[] var21;
        double var3Lifetime1;
        double var5Lifetime1;
        double var5Lifetime2;
        double var7Lifetime1;
        double var9Lifetime1;
        var15 = Confined.field_J ? 1 : 0;
        if (this.field_fc > 0) {
          this.field_fc = this.field_fc - 1;
          if (this.field_fc != 0) {
            if (0 == (this.field_fc & 4)) {
              var3 = this.field_C * 0.8 * Math.pow(Math.random(), 0.3333333333333333);
              var5 = Math.random() * 1.998 - 0.999;
              var7 = var3 * Math.sqrt(-(var5 * var5) + 1.0);
              var5 = var5 * var3;
              var9 = Math.random() * 6.283185307179586;
              var11 = Math.sin(var9) * var7;
              var13_double = Math.cos(var9) * var7;
              ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), 0, new ExplosionEffect(this.field_A, this.field_E + var11, var13_double + this.field_t, this.field_D + var5, 0.5, (PcmSample) null));
            }
            this.tickEnemyShipMotion((byte) -24, param1);
            return;
          }
          this.field_Kb.field_t = null;
          this.field_Gb.field_t = null;
          var16 = new ShockwaveBlast((TunnelEntity) (this), 2.0, 0.2, 0.0003, AccountConnectionState.field_e[this.field_Zb]);
          var16.field_M.field_w = this.field_C * 2.0;
          var16.field_M.field_m = 192;
          ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), param0 - 11878, var16);
          this.field_z = true;
          this.field_A.addScore((byte) 50, 5000);
          this.field_A.field_J.field_j = true;
          if (this.field_A.field_J.field_o == 3) {
            NineSliceAndAchievementSupport.recordAchievementUnlock(param0 ^ -22261, 255, 0);
          }
          if (7 == this.field_A.field_J.field_o) {
            NineSliceAndAchievementSupport.recordAchievementUnlock(-30867, 254, 1);
          }
          if (this.field_A.field_J.field_o == 11) {
            NineSliceAndAchievementSupport.recordAchievementUnlock(param0 - 42745, 253, 2);
          }
          if (this.field_A.field_J.field_o == 15) {
            NineSliceAndAchievementSupport.recordAchievementUnlock(-30867, 252, 3);
          }
          if (this.field_A.field_J.field_o == 19) {
            NineSliceAndAchievementSupport.recordAchievementUnlock(-30867, 251, 4);
          }
          if (this.field_A.field_J.field_o == 24) {
            NineSliceAndAchievementSupport.recordAchievementUnlock(param0 ^ -22261, 250, 5);
          }
          return;
        }
        if (0 != this.field_Mb) {
          this.field_Mb = this.field_Mb - 1;
        } else {
          this.setBossBaseAnimationFrame(-124, (1 + this.field_Qb) % MovingTunnelEntity.field_I[this.field_Zb]);
        }
        if (param0 != 11878) {
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_kc != 0) {
          this.field_kc = this.field_kc - 1;
        } else {
          if (!this.field_Jb &&
            !this.field_dc &&
            !this.field_Rb) {
            if (!(0 >= this.field_Xb)) {
              if ((7 & 1 << this.field_Zb) != 0) {
                this.setBossActionFrame(115, -1 + this.field_Xb);
              } else {
                this.setBossActionFrame(param0 - 11752, (this.field_Xb + 1) % EntityMotionSnapshot.field_b[this.field_Zb]);
              }
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (RegistrationAgreementPane.field_U[this.field_Zb] <= this.field_Xb) {
              if (this.field_Jb) {
                if (this.field_wb == 0) {
                  this.field_Bb = 1;
                  this.field_wb = 6;
                  if (this.field_dc &&
                    this.field_sb == 0) {
                    this.field_sb = 40;
                    this.field_W = 1;
                  }
                } else {
                  if (this.field_dc &&
                    this.field_sb == 0) {
                    this.field_sb = 40;
                    this.field_W = 1;
                  }
                }
              } else {
                if (this.field_dc &&
                  this.field_sb == 0) {
                  this.field_sb = 40;
                  this.field_W = 1;
                }
              }
            } else {
              if (this.field_Xb == 0) {
                var17 = EmailFormatValidator.field_j[this.field_Zb];
                var3_ref_bi = var17;
                if (var3_ref_bi != null) {
                  new SpatialSoundSource((TunnelEntity) (this), var17, 0).field_w = 4.0 * this.field_C;
                }
              }
              this.setBossActionFrame(114, 1 + this.field_Xb);
            }
          }
        }
        this.steerHardpointDirectionsTowardTarget(this.field_bc, this.field_A.field_B, 0.08, this.field_Eb, NumericTextAndOverlayState.field_c[this.field_Zb], -105);
        if (!this.field_ac) {
          this.field_S = false;
          if (this.field_Sb <= 0) {
            if (this.field_Ib == 0) {
              this.advanceBossCombatPhase(true, param1);
            }
          } else {
            this.field_Sb = this.field_Sb - 1;
            if (this.field_Sb == 0) {
              if (this.field_Ib > 0) {
                var3_int = 0;
                if ((1 & this.field_A.field_J.field_q) != 0) {
                  var3_int += 2;
                }
                if ((2 & this.field_A.field_J.field_q) != 0) {
                  var3_int += 2;
                }
                if ((4 & this.field_A.field_J.field_q) != 0) {
                  var3_int++;
                }
                if ((8 & this.field_A.field_J.field_q) != 0) {
                  var3_int += 4;
                }
                var4 = (int)(Math.random() * (-0.01 + (double)var3_int));
                if (0 == (this.field_A.field_J.field_q & 1)) {
                  var4 += 2;
                }
                if (0 == (2 & this.field_A.field_J.field_q) &&
                  2 <= var4) {
                  var4 += 2;
                }
                if ((this.field_A.field_J.field_q & 4) == 0 &&
                  var4 >= 4) {
                  var4++;
                }
                if (5 > var4) {
                  if (var4 >= 4) {
                    var4 = 2;
                  } else {
                    var4 = (var4 < 2) ? 0 : 1;
                  }
                } else {
                  var4 = 3;
                }
                var5Lifetime1 = this.field_D - this.field_C;
                var7_int = (int)(Math.random() * (double)DisplayNameSelectionPanel.field_L[var4].length);
                var8 = this.field_A.field_J.createStageEnemy(var5Lifetime1, 0, this.field_E, this.field_t, true, DisplayNameSelectionPanel.field_L[var4][var7_int], (RockObstacle) null, this.field_A.field_J.field_o, 583, var4, (EnemyFighter) null, true, new boolean[]{true});
                for (var9_int = param1; var9_int > 0; var9_int--) {
                  if (this.field_A.field_x.field_r[var9_int] > var5Lifetime1) {
                    continue;
                  }
                  break;
                }
                var8.randomizeTunnelMotionFromPosition((byte) 126, var9_int);
                ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), 0, var8);
                this.field_A.field_o = this.field_A.field_o + 1;
                this.field_Sb = 40;
              } else {
                this.advanceBossCombatPhase(true, param1);
              }
            }
          }
        } else {
          if (this.field_A.field_B.field_Lb.field_j > this.field_D) {
            this.field_Ib = 0;
            this.field_S = false;
          } else {
            if (this.field_D > this.field_xb * 0.5 + this.field_A.field_B.field_Lb.field_j) {
              if (this.field_Ib > 0) {
                this.field_S = true;
              } else {
                if (!this.field_A.field_B.field_X) {
                  NineSliceAndAchievementSupport.recordAchievementUnlock(-30867, 241, 14);
                }
                this.advanceBossCombatPhase(true, param1);
              }
            }
          }
        }
        super.updateForTunnelSegment(param0 ^ 0, param1);
        if (this.field_Rb &&
          RegistrationAgreementPane.field_U[this.field_Zb] == this.field_Xb) {
          var3Lifetime1 = this.field_E - this.field_A.field_B.field_E;
          var5Lifetime2 = -this.field_A.field_B.field_t + this.field_t;
          var7Lifetime1 = -this.field_A.field_B.field_D + this.field_D;
          var9Lifetime1 = this.field_xb * 1.5;
          if (var9Lifetime1 * var9Lifetime1 > var7Lifetime1 * var7Lifetime1 + (var5Lifetime2 * var5Lifetime2 + var3Lifetime1 * var3Lifetime1)) {
            var21 = new double[12];
            this.field_Eb.writeRotationMatrix((byte) 95, var21);
            for (var12 = 0; NumericTextAndOverlayState.field_c[this.field_Zb].length > var12; var12 += 3) {
              this.transformLocalPointToWorld(false, var21, var12, NumericTextAndOverlayState.field_c[this.field_Zb]);
              this.field_ib.field_t = AnimationArchiveAndDialogResources.field_c;
              this.field_ib.field_o = RasterStateSnapshot.field_o;
              this.field_ib.field_p = ProgressMessageDialog.field_sb;
              var13 = this.field_ic[var12 / 3];
              var13.configureStraightBeam(RasterStateSnapshot.field_o, 16744512, this.field_bc[2 + var12], 0.5, 1.0, ProgressMessageDialog.field_sb, AnimationArchiveAndDialogResources.field_c, this.field_bc[var12], false, this.field_bc[1 + var12]);
              this.field_A.field_b.addLast((IntrusiveNode) (var13), (byte) 123);
            }
          }
        }
        if (this.field_Ib > 0) {
          this.field_Ib = this.field_Ib - 1;
        }
    }

    final void handleDestruction(int param0) {
        double var2;
        double var4;
        if (0 == this.field_fc &&
          !StartupLogoAndDisplayOptions.field_a) {
          this.field_fc = 200;
          this.field_cc.removeSpatialSound(128);
          this.field_cc = null;
          this.field_Gb = new SpatialSoundSource((TunnelEntity) (this), CombatAndConnectionResources.field_b, 0);
          this.field_Gb.field_m = 192;
          this.field_Gb.field_w = this.field_C * 2.0;
          this.field_Kb = new SpatialSoundSource((TunnelEntity) (this), ArchiveSourceManager.field_b[this.field_Zb], 0);
          this.field_Kb.field_w = 2.0 * this.field_C;
          this.field_Kb.field_m = 192;
          if (null != WingPod.field_R) {
            WingPod.field_R.queueOrderChange(DirectByteStorage.field_j[1 + this.field_A.field_J.field_o], 32);
          }
          if (this.field_A.field_J.field_o == 24) {
            this.field_A.field_i = true;
          }
          var2 = -this.field_D + (this.field_A.field_B.field_D + 38.0);
          if (this.field_D < this.field_A.field_B.field_D) {
            var2 = var2 + (this.field_A.field_B.field_D - this.field_D);
          }
          var4 = var2 * 0.006061554119591299;
          if (var4 > this.field_L) {
            this.field_L = var4;
          }
        }
        if (param0 != 26402) {
          this.setBossBaseAnimationFrame(-4, 112);
        }
    }

    final void updateShipSteering(int param0, byte param1) {
        if (param1 < 94) {
          return;
        }
        this.steerAlongTunnelPath((byte) -30, param0);
    }

    private final void setBossBaseAnimationFrame(int param0, int param1) {
        this.field_Qb = param1;
        if (param0 > -28) {
          this.field_Yb = 70;
        }
        this.field_Mb = -1 + MovingTunnelEntity.field_O[this.field_Zb][param1];
        if (this.field_Zb == 2) {
          if (1 == this.field_Qb) {
            new SpatialSoundSource((TunnelEntity) (this), ClientHudAndSessionSupport.field_c, 0).field_w = 4.0 * this.field_C;
          }
          if (1 == this.field_Qb) {
            new SpatialSoundSource((TunnelEntity) (this), SpatialSoundSource.field_q, 0).field_w = this.field_C * 4.0;
          }
        }
    }

    final static boolean isRepeatedCharacterString(String param0, int param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        String var5 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Confined.field_J ? 1 : 0;
        try {
          if (param1 >= -11) {
            var5 = (String) null;
            BossShip.isRepeatedCharacterString((String) null, 26);
          }
          var2_int = param0.charAt(0);
          for (var3 = 1; var3 < param0.length(); var3++) {
            if (param0.charAt(var3) != var2_int) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("wc.N(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    final void onMovingEntityContact(boolean param0, MovingTunnelEntity param1) {
        try {
          if (param1 instanceof PlayerShip) {
            this.field_A.field_B.field_X = true;
          }
          super.onMovingEntityContact(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "wc.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final TunnelEntity createEnergyBolt(byte param0) {
        if (param0 <= 15) {
          return (TunnelEntity) null;
        }
        double[] var4 = new double[12];
        double[] var2 = var4;
        this.field_Eb.writeRotationMatrix((byte) 26, var4);
        EnemyEnergyBolt var3 = new EnemyEnergyBolt(this.field_A, (MovingTunnelEntity) (this), var4, NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb], NumericTextAndOverlayState.field_c[this.field_Zb][1 + this.field_Tb], NumericTextAndOverlayState.field_c[this.field_Zb][this.field_Tb + 2], this.field_Y, this.field_db);
        this.field_Tb = (3 + this.field_Tb) % NumericTextAndOverlayState.field_c[this.field_Zb].length;
        return (TunnelEntity) ((Object) var3);
    }

    static {
        field_jc = "Connection lost - attempting to reconnect";
    }
}
