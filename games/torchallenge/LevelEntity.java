/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelEntity {
    private boolean field_q;
    private boolean field_S;
    private boolean field_mb;
    int field_a;
    int field_z;
    int field_h;
    private int field_b;
    private boolean field_O;
    private int field_W;
    int field_B;
    int y;
    private boolean field_Z;
    int field_db;
    int variant;
    static int field_R;
    private int field_P;
    boolean field_s;
    private boolean field_jb;
    boolean field_nb;
    private boolean field_k;
    int field_p;
    private int field_M;
    static String field_J;
    int field_L;
    int type;
    int field_kb;
    boolean field_ab;
    int field_y;
    private boolean field_fb;
    int field_D;
    int field_d;
    int field_I;
    int field_Q;
    int field_f;
    int field_hb;
    int field_x;
    boolean field_j;
    private boolean field_m;
    private int field_K;
    boolean field_ib;
    static int[] field_A;
    int field_r;
    private boolean field_Y;
    static Sprite field_E;
    private boolean field_t;
    boolean field_c;
    int field_G;
    int x;
    private boolean field_cb;
    boolean field_n;
    private boolean field_v;
    private boolean field_X;
    private boolean field_i;
    private int field_l;
    private boolean field_T;
    boolean field_eb;
    private boolean field_gb;
    private int field_g;
    private int field_lb;
    static String field_bb;
    int field_e;
    boolean field_N;
    int field_w;
    private int field_C;
    int field_u;

    final void resetEntityFrameFlags(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != 96) {
            this.x = 91;
          }
          this.field_N = false;
          this.field_ab = false;
          this.field_j = false;
          if (this.type != 3 ||
            !this.field_k) {
            this.field_k = false;
          }
          this.field_c = false;
          this.field_s = false;
          if (this.type == 0 &&
            ButtonSpriteRenderer.field_z) {
            ButtonSpriteRenderer.field_z = false;
            if (2 != CommonInterfaceAssets.field_c) {
              this.field_w = 96;
            }
          }
          this.field_n = false;
          this.field_ib = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.O(" + param0 + ')');
        }
    }

    private final int getShortestDirectionTowardBounds(int param0, int param1, int param2) {
        int stackIn_31_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          var4_int = (this.field_I >> 1) + this.field_e;
          var5 = 2048;
          var6 = 0;
          if (var4_int >= var5) {
            var4_int = var4_int - var5;
          }
          if (param0 != 64) {
            this.tryStartSecondBossAttack(-55);
          }
          var7 = (param2 >> 1) + param1;
          if (var7 >= var5) {
            var7 = var7 - var5;
          }
          if (var4_int >= var7) {
            var6 = -1;
          }
          if ((var4_int < var7 ||
            var9 != 0) &&
            var7 > var4_int) {
            var6 = 1;
          }
          if (var6 > 0) {
            var8 = var7 - var4_int;
            if (var5 >> 1 < var8) {
              var6 = -var6;
              if (var9 != 0 &&
                var6 < 0) {
                var8 = var4_int - var7;
                if ((var5 >> 1) < var8) {
                  var6 = -var6;
                }
              }
            }
          } else {
            if (var6 < 0) {
              var8 = var4_int - var7;
              if ((var5 >> 1) < var8) {
                var6 = -var6;
              }
            }
          }
          stackIn_31_0 = var6;
          return stackIn_31_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "qe.FB(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final int getWrappedHorizontalMidpoint(int param0, int param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var6 = 0;
        try {
          var4_int = 0;
          if (param1 != 28) {
            this.field_n = true;
          }
          var5 = 2048;
          if (param0 <= param2) {
            var4_int = param0 + param2 >> 1;
          }
          if ((param0 > param2 ||
            TorChallenge.field_F) &&
            param0 > param2) {
            var6 = var5 + param2 - param0;
            var4_int = param0 + (var6 >> 1);
          }
          if (var5 <= var4_int) {
            var4_int = var4_int - var5;
          }
          stackIn_14_0 = var4_int;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "qe.JD(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void resetPlayerAttackSequence(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          PacketBuffer.field_k = false;
          TowerProjectionSetup.field_i = false;
          this.field_D = 0;
          if (param0 != LogoMeshMaterial.field_d) {
            this.field_kb = 0;
          }
          this.clearEnemyHitMarkers(96);
          RosterEntryAndVolumeSupport.field_b = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.EA(" + param0 + ')');
        }
    }

    private final void adjustVerticalVelocityTowardTarget(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = TextFieldValidator.field_k;
          if (param0 != -1) {
            this.field_j = true;
          }
          var3 = 40;
          var4 = 6;
          var5 = 6;
          if (var3 < (this.field_h * var2_int)) {
            if (var2_int * this.field_h <= var3) {
              return;
            }
            if (var4 > (-var3 + this.field_h * var2_int)) {
              var4 = 2;
            }
            this.field_h = this.field_h - var2_int * var4;
            if (!TorChallenge.field_F) {
              return;
            }
          }
          if ((-(this.field_h * var2_int) + var3) < var5) {
            var5 = 2;
          }
          this.field_h = this.field_h + var5 * var2_int;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.BD(" + param0 + ')');
        }
    }

    private final void tickThirdBoss(byte param0) {
        int stackIn_25_0 = 0;
        int stackIn_35_0 = 0;
        int stackIn_113_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var8Lifetime4;
        int var8Lifetime5;
        int var9Lifetime4;
        int var8Lifetime1Lifetime1;
        int var9Lifetime1Lifetime1;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          if (MidiNoteMask.field_m) {
            if (0 < IsaacRandom.field_c) {
              IsaacRandom.field_c = IsaacRandom.field_c - 1;
            }
            if (IsaacRandom.field_c == 0) {
              MidiNoteMask.field_m = false;
            }
          }
          this.enterDefeatStateIfHealthDepleted((byte) -85);
          if (13 == this.field_L) {
            this.advanceDefeatedBossMotion(115);
            return;
          }
          if (this.field_G > 0) {
            this.field_G = this.field_G - 1;
          }
          if (0 < LoginMethodPreference.field_f) {
            LoginMethodPreference.field_f = LoginMethodPreference.field_f - 1;
          }
          stackIn_25_0 = (ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_w, BufferedSocket.field_p.field_I, 1 - BufferedSocket.field_p.field_w + BufferedSocket.field_p.field_z)) ? 0 : 1;
          var2_int = stackIn_25_0;
          var3 = -1;
          var4 = -1;
          if (var2_int == 0) {
            var3 = DirectByteStorage.findCollisionBandForRow((byte) -75, BufferedSocket.field_p.y);
          }
          if (var3 >= 0) {
            var4 = BenefitsAndTileCollisionState.findOverlappingCollisionSpan(var3, 48, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
          }
          stackIn_35_0 = (ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, 1 - this.field_w + this.field_z)) ? 0 : 1;
          var5 = stackIn_35_0;
          var6 = -1;
          if (var5 == 0) {
            var6 = DirectByteStorage.findCollisionBandForRow((byte) -58, this.y);
          }
          if (var6 >= 0) {
            BenefitsAndTileCollisionState.findOverlappingCollisionSpan(var6, 87, this.field_e, this.field_I);
          }
          var7 = 8 / ((param0 + 53) / 60);
          if (var5 == 0 &&
            this.field_L != 1) {
            if (var6 != 0) {
              if (var6 != 1) {
                if (var6 != 2) {
                  return;
                }
                var8 = this.getShortestDirectionTowardBounds(64, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
                if (0 < this.field_G) {
                  var9 = -var8;
                  this.field_h = -(this.field_M >> 2);
                  this.field_lb = 0;
                  this.field_L = 1;
                  this.field_Q = var9 * this.field_K;
                }
                this.accelerateAndMoveHorizontally(false, this.field_C, true, true, true);
                if (var11 == 0) {
                  return;
                }
              }
              boolean decompiledFrameRemainder2 = true;
              if (!this.isThirdBossAttackState(8) &&
                this.field_lb == 0 &&
                !this.field_ib) {
                var8Lifetime4 = this.getShortestDirectionTowardBounds(64, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
                if (var8Lifetime4 != 0 &&
                  this.field_a != var8Lifetime4) {
                  this.field_lb = 25;
                }
                decompiledFrameRemainder2 = (var11 != 0);
              }
              if (decompiledFrameRemainder2) {
                if (this.field_lb > 0) {
                  this.field_lb = this.field_lb - 1;
                  if (this.field_lb == 0) {
                    this.field_Q = 0;
                    this.field_a = -this.field_a;
                    if (var11 != 0 &&
                      this.field_lb < 0) {
                      this.field_lb = 0;
                    }
                  }
                } else {
                  if (this.field_lb < 0) {
                    this.field_lb = 0;
                  }
                }
              }
              if (this.field_lb == 0 &&
                !this.field_ib &&
                LoginMethodPreference.field_f == 0) {
                this.field_ib = true;
                LoginMethodPreference.field_f = 200;
                this.field_L = 8;
                FullscreenFocusCanvas.field_a = false;
                this.resetBossAttackFrame((byte) -126);
              }
              if (this.isThirdBossAttackState(8)) {
                this.advanceBossAttackSequence(false, 14);
              }
              if (!this.isThirdBossAttackState(8) &&
                this.field_ib) {
                this.accelerateAndMoveHorizontally(false, this.field_C, true, true, true);
                stackIn_113_0 = (ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, this.field_z - this.field_w + 1)) ? 0 : 1;
                var5 = stackIn_113_0;
                if (var5 != 0) {
                  this.field_ib = false;
                }
              }
              var8Lifetime5 = this.getShortestDirectionTowardBounds(64, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
              if (this.field_G > 0) {
                var9Lifetime4 = -var8Lifetime5;
                this.field_Q = var9Lifetime4 * this.field_K;
                this.field_lb = 0;
                this.field_L = 1;
                this.field_h = -(this.field_M >> 2);
                this.applyVerticalPhysicsWithLanding(-123);
              }
              if (var11 == 0) {
                return;
              }
            }
            if (var3 != 0 &&
              var2_int == 0) {
              boolean decompiledFrameRemainder1 = true;
              if (this.isThirdBossAttackState(8)) {
                this.advanceBossAttackSequence(false, -120);
                decompiledFrameRemainder1 = (var11 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (this.field_lb <= 0) {
                  var8Lifetime1 = this.findLaneAtCurrentColumn(true);
                  if (0 <= var8Lifetime1) {
                    var9Lifetime1 = this.getDirectionTowardNearestLane(var4, -21293, var3, var8Lifetime1);
                    this.field_Q = var9Lifetime1 * this.field_K;
                    this.field_L = 1;
                    this.field_h = this.field_h - this.field_M;
                  }
                  if (var11 != 0) {
                    this.field_lb = this.field_lb - 1;
                    if (this.field_lb == 0) {
                      this.field_a = -this.field_a;
                      this.field_Q = 0;
                    }
                  }
                } else {
                  this.field_lb = this.field_lb - 1;
                  if (this.field_lb == 0) {
                    this.field_a = -this.field_a;
                    this.field_Q = 0;
                  }
                }
              }
              var8Lifetime1Lifetime1 = this.getShortestDirectionTowardBounds(64, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
              if (0 < this.field_G) {
                var9Lifetime1Lifetime1 = -var8Lifetime1Lifetime1;
                this.field_lb = 0;
                this.field_Q = this.field_K * var9Lifetime1Lifetime1;
                this.field_L = 1;
                this.field_h = -(this.field_M >> 2);
              }
              this.accelerateAndMoveHorizontally(true, this.field_C, true, true, true);
              this.applyVerticalPhysicsWithLanding(-123);
              if (var11 == 0) {
                return;
              }
            }
            if (DualLinkNodeDeque.field_e) {
              this.field_Q = (5 * this.field_K >> 2) * this.field_a;
              DualLinkNodeDeque.field_e = false;
              IsaacRandom.field_c = 200;
              MidiNoteMask.field_m = true;
              this.resetBossAttackFrame((byte) -121);
              this.field_L = 9;
            }
            boolean decompiledFrameRemainder0 = true;
            if (this.isThirdBossAttackState(8) ||
              this.field_lb != 0) {
              if ((0 >= this.field_lb) &&
                (decompiledFrameRemainder0 = !(this.field_lb >= 0))) {
                this.field_lb = 0;
                decompiledFrameRemainder0 = (var11 != 0);
              }
              if (decompiledFrameRemainder0) {
                this.field_lb = this.field_lb - 1;
                if (0 == this.field_lb) {
                  this.field_a = -this.field_a;
                  this.field_Q = 0;
                  if (var11 != 0) {
                    var8Lifetime2 = this.getShortestDirectionTowardBounds(64, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
                    if (var8Lifetime2 != 0 &&
                      ~this.field_a != ~var8Lifetime2) {
                      this.field_lb = 25;
                    }
                  }
                }
              }
            } else {
              var8Lifetime2 = this.getShortestDirectionTowardBounds(64, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
              if (var8Lifetime2 != 0 &&
                ~this.field_a != ~var8Lifetime2) {
                this.field_lb = 25;
              }
            }
            var8Lifetime3 = this.getDistanceAlongFacingDirection(BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I, true);
            if (!this.isThirdBossAttackState(8) &&
              0 == this.field_lb) {
              var9Lifetime2 = 32 * BufferedCacheFile.field_a[1];
              if (var8Lifetime3 <= var9Lifetime2) {
                this.field_L = 3;
              }
              if (this.isThirdBossAttackState(8)) {
                this.resetBossAttackFrame((byte) -115);
              }
            }
            var9Lifetime3 = this.getShortestDirectionTowardBounds(64, BufferedSocket.field_p.field_e, BufferedSocket.field_p.field_I);
            if (ArchiveLoadRequirement.field_b) {
              ArchiveLoadRequirement.field_b = false;
              var10 = -var9Lifetime3;
              this.field_lb = 0;
              this.field_L = 1;
              this.field_Q = var10 * (this.field_K >> 1) * 3;
              this.field_h = -(this.field_M >> 2);
              return;
            }
            this.accelerateAndMoveHorizontally(false, this.field_C, true, true, true);
            if (this.isThirdBossAttackState(8)) {
              this.advanceBossAttackSequence(false, -118);
            }
            if (var11 == 0) {
              return;
            }
          }
          if (this.field_L != 2 &&
            this.field_L != 1) {
            this.field_L = 2;
          }
          this.accelerateAndMoveHorizontally(true, 0, false, true, false);
          this.applyVerticalPhysicsWithLanding(-125);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.DA(" + param0 + ')');
        }
    }

    private final void drawRotatingDefeatedSprite(Sprite param0, int param1, int param2, int param3) {
        RuntimeException runtimeException = null;
        int var5_int = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (1024 == this.field_u &&
            this.y == -1 + SpriteAndPanelRenderSupport.field_i.field_a) {
            return;
          }
          param2 = param2 << 4;
          if (param3 <= 33) {
            this.field_t = true;
          }
          param1 = param1 << 4;
          var5_int = 65536 * this.field_W / 200;
          param0.rotateNearest(0, 0, param2, param1, var5_int, 4096);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_15_0 = runtimeException;
          stackIn_15_1 = new StringBuilder().append("qe.R(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void spawnSpittleProjectile(int param0) {
        RuntimeException decompiledCaughtException = null;
        LevelEntity var2 = null;
        RuntimeException var2_ref = null;
        try {
          this.field_Q = 0;
          if (param0 != -8) {
            this.field_eb = false;
          }
          var2 = new LevelEntity(this.x, this.y, 7, this.variant);
          AccountServiceResult.registerLevelEntity(0, var2);
          var2.field_u = this.field_u - 192;
          if (this.field_a > 0) {
            var2.field_B = this.field_B + 256 * (this.field_I >> 1) / 32;
            if ((TorChallenge.field_F) &&
              (this.field_a < 0)) {
              var2.field_B = this.field_B;
            }
          } else {
            if (this.field_a < 0) {
              var2.field_B = this.field_B;
            }
          }
          var2.field_a = this.field_a;
          var2.field_D = 250;
          var2.field_z = var2.y * 64 + var2.field_u * 64 / 256;
          var2.field_m = true;
          var2.field_e = var2.x * 32 + 32 * var2.field_B / 256;
          this.field_S = true;
          CheckboxWidget.playPositionalSoundEffect(54, BufferedSocket.field_p.y, this.variant, 6, BufferedSocket.field_p.x, AccountRegistrationPanel.field_T[this.type], this.y, this.x);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.KB(" + param0 + ')');
        }
    }

    private final LevelEntity tickHomingProjectile(int param0) {
        Object stackIn_10_0 = null;
        int stackIn_15_0 = 0;
        Object stackIn_23_0 = null;
        Object stackIn_26_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (LoopingSoundAndInputSupport.field_d > 0) {
            LoopingSoundAndInputSupport.field_d = LoopingSoundAndInputSupport.field_d - 1;
            decompiledFrameRemainder0 = !(!TorChallenge.field_F);
          }
          if ((decompiledFrameRemainder0) &&
            (0 >= LoopingSoundAndInputSupport.field_d)) {
            stackIn_10_0 = null;
            return (LevelEntity) (stackIn_10_0);
          }
          var2_int = BufferedSocket.field_p.field_e - this.field_e;
          var3 = BufferedSocket.field_p.field_z - this.field_z;
          var4 = var3 * var3 + var2_int * var2_int;
          var4 = var4 << 8;
          var4 = SpriteDecodeAndPreviewSupport.approximateSquareRootFixed8(107, var4);
          var4 = var4 >> 12;
          var5 = 96;
          var7 = 39 / ((-23 - param0) / 60);
          stackIn_15_0 = (var5 > var4) ? 0 : 1;
          var6 = stackIn_15_0;
          var8 = BufferedSocket.field_p.field_K * 3 / 4;
          if (var6 != 0) {
            this.field_h = var8 * var3 / var4;
            this.field_Q = var8 * var2_int / var4;
          }
          this.field_z = this.field_z + 64 * this.field_h / 256;
          this.field_e = this.field_Q * 32 / 256 + this.field_e;
          this.field_u = 256 * (this.field_z % 64) / 64;
          this.field_B = 256 * (this.field_e % 32) / 32;
          this.x = this.field_e / 32;
          this.y = this.field_z / 64;
          var9 = this.isWithinTileRegion((byte) -50, ChecksumAndOverlayState.field_b) ? 1 : 0;
          if (var9 == 0) {
            stackIn_23_0 = null;
            return (LevelEntity) (stackIn_23_0);
          }
          var10 = this.applyContactDamageToPlayer((byte) 116) ? 1 : 0;
          if (var10 == 0) {
            return this;
          }
          stackIn_26_0 = null;
          return (LevelEntity) (stackIn_26_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.VB(" + param0 + ')');
        }
    }

    public static void clearLevelEntityStatics(boolean param0) {
        field_J = null;
        field_bb = null;
        if (!param0) {
          return;
        }
        try {
          field_A = null;
          field_E = null;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qe.CB(" + param0 + ')');
        }
    }

    private final void resetBossAttackFrame(byte param0) {
        try {
          BufferedSocket.field_p.field_Y = false;
          this.field_kb = 0;
          DelayedGamePacket.field_r = false;
          this.field_D = 0;
          if (param0 > -111) {
            field_A = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qe.WC(" + param0 + ')');
        }
    }

    private final int getDirectionTowardNearestLane(int param0, int param1, int param2, int param3) {
        int stackIn_49_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int[][] var5 = null;
        RuntimeException var5_ref = null;
        int[][] var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var19Lifetime1;
        int var20Lifetime1;
        var21 = TorChallenge.field_F ? 1 : 0;
        try {
          var5 = IsaacPacketBuffer.field_v[1];
          var6 = NoticeAndArchiveSupport.field_c;
          var7 = 2048;
          var8 = 32 * var6[param3][0];
          if (var8 >= var7) {
            var8 = var8 - var7;
          }
          var9 = 32 * (1 + var6[param3][1]);
          if (var9 >= var7) {
            var9 = var9 - var7;
          }
          var10 = this.getWrappedHorizontalMidpoint(var8, 28, var9);
          if (param1 != -21293) {
            this.field_Q = 118;
          }
          var12 = MidiNoteMask.field_i[1];
          var16 = 0;
          var17 = -1;
          var18 = -1;
          var19 = -1;
          var20 = 0;
          var11 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var11 >= var12))) {
            var13 = 32 * var5[var11][0];
            stackIn_49_0 = var7;
            if (var21 == 0) {
              if (stackIn_49_0 <= var13) {
                var13 = var13 - var7;
              }
              var14 = 32 + 32 * var5[var11][1];
              if (var14 >= var7) {
                var14 = var14 - var7;
              }
              var15 = this.getWrappedHorizontalMidpoint(var13, 28, var14);
              var19Lifetime1 = -var10 + var15;
              var20Lifetime1 = 1;
              if (var15 < var10) {
                var19Lifetime1 = -var19Lifetime1;
                var20Lifetime1 = -1;
              }
              if (var7 / 2 < var19Lifetime1) {
                var19Lifetime1 = var7 - var19Lifetime1;
                var20Lifetime1 = -var20Lifetime1;
              }
              if (var17 < 0 && (1 != param2 ||
                var11 != param0)) {
                var17 = var11;
                var18 = var19Lifetime1;
                var16 = var20Lifetime1;
              }
              if (var18 > var19Lifetime1 && (param2 != 1 ||
                ~param0 != ~var11)) {
                var18 = var19Lifetime1;
                var16 = var20Lifetime1;
                var17 = var11;
              }
              var11++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_49_0 = var16;
          }
          return stackIn_49_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5_ref), "qe.G(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void moveSecondBossOutsideArena(byte param0) {
        boolean discarded$0 = false;
        int stackIn_81_0 = 0;
        int stackIn_81_1 = 0;
        boolean stackIn_91_0 = false;
        boolean stackIn_103_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int[][] var3 = null;
        int var3_int = 0;
        int[][] var4 = null;
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var18Lifetime1;
        int var14Lifetime2;
        int var18Lifetime2;
        var21 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = this.isWithinTileRegion((byte) -50, TextFieldFrameRenderer.field_s) ? 1 : 0;
          if (var2_int == 0) {
            var3_int = TextFieldFrameRenderer.field_s[0][0] * 32;
            var4_int = 32 * TextFieldFrameRenderer.field_s[0][1] + 32;
            var5 = TextFieldFrameRenderer.field_s[1][0] * 64;
            var6 = 64 * (TextFieldFrameRenderer.field_s[1][1] + 1);
            var7 = this.field_e;
            var8 = this.field_I + var7;
            var9 = this.field_z;
            var10 = var9 - this.field_w;
            var11 = 0;
            var12 = 0;
            var13 = 40;
            if (var3_int >= var7) {
              this.field_a = 1;
              var11 = 1;
            }
            if (var8 >= var4_int) {
              this.field_a = -1;
              var11 = 1;
            }
            if (var5 >= var10) {
              var12 = 1;
              TextFieldValidator.field_k = 1;
            }
            if (var6 <= var9) {
              var12 = 1;
              TextFieldValidator.field_k = -1;
            }
            if (var11 == 0) {
              this.field_Q = 0;
            }
            if (var11 != 0 ||
              var21 != 0) {
              this.field_Q = this.field_K * this.field_a;
            }
            if (var12 == 0) {
              this.field_h = 0;
            }
            if (var12 != 0 ||
              var21 != 0) {
              this.field_h = TextFieldValidator.field_k * var13;
            }
            if (var11 != 0) {
              var14 = 0;
              var15 = 0;
              discarded$0 = this.moveHorizontallyWithCollision(var14 != 0, (byte) -127, var15 != 0);
            }
            if (var12 != 0) {
              var14Lifetime2 = 1;
              this.applyGravityAndResolveVerticalCollision(true, var14Lifetime2 != 0);
            }
            return;
          }
          var3 = HighscoreQuery.field_j;
          var4 = MusicPatchPcmStream.field_n;
          if (param0 < 106) {
            this.spawnRockProjectile(92);
          }
          var5Lifetime1 = (1 + var3[0][1]) * 32;
          var6Lifetime1 = var3[1][0] * 32;
          var9Lifetime1 = this.field_e;
          var10Lifetime1 = this.field_I + var9Lifetime1;
          var11Lifetime1 = this.field_z;
          var12Lifetime1 = -this.field_w + var11Lifetime1;
          var13Lifetime1 = 16;
          var14Lifetime1 = -1;
          var15Lifetime1 = var12Lifetime1 + var11Lifetime1 >> 1;
          var16 = 40;
          var17 = 0;
          if (var9Lifetime1 >= var5Lifetime1 &&
            var6Lifetime1 >= var10Lifetime1) {
            var17 = 1;
          }
          boolean decompiledFrameCompleted0 = true;
          if (var17 != 0) {
            var17 = 0;
            var18 = 0;
            while (var18 < 2) {
              var7Lifetime1 = var4[1 + var18][0] * 64;
              var8Lifetime1 = var7Lifetime1 + var13Lifetime1;
              stackIn_81_0 = ~var7Lifetime1;
              stackIn_81_1 = ~var12Lifetime1;
              if (var21 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_81_0 <= stackIn_81_1 &&
                var11Lifetime1 >= var7Lifetime1) {
                var17 = 1;
              }
              var14Lifetime1 = var8Lifetime1 + var7Lifetime1 >> 1;
              if (var12Lifetime1 <= var8Lifetime1 &&
                var8Lifetime1 <= var11Lifetime1) {
                var17 = 1;
              }
              if (var17 == 0) {
                var18++;
                continue;
              }
              break;
            }
            if ((decompiledFrameCompleted0) &&
              (var17 != 0)) {
              if (var14Lifetime1 >= var15Lifetime1) {
                TextFieldValidator.field_k = -1;
              }
              this.field_Q = 0;
              if (var15Lifetime1 > var14Lifetime1) {
                TextFieldValidator.field_k = 1;
              }
              this.field_h = TextFieldValidator.field_k * var16;
              var18Lifetime2 = 1;
              this.applyGravityAndResolveVerticalCollision(true, var18Lifetime2 != 0);
              return;
            }
          }
          if (decompiledFrameCompleted0) {
            var18Lifetime1 = this.findContainingVerticalLane(false, -1);
            stackIn_81_0 = -1;
            stackIn_81_1 = ~var18Lifetime1;
          }
          if (stackIn_81_0 >= stackIn_81_1) {
            EnemyIndexAndChatSupport.field_d = 1;
            if (!BufferedCacheFile.field_e) {
              stackIn_91_0 = !(BufferedCacheFile.field_e);
              BufferedCacheFile.field_e = stackIn_91_0;
            }
            return;
          }
          var19 = this.findContainingHorizontalLane((byte) 109, false);
          if (var19 < 0) {
            TextFieldValidator.field_k = 1;
            this.field_h = TextFieldValidator.field_k * var16;
            var20 = 1;
            this.applyGravityAndResolveVerticalCollision(true, var20 != 0);
            return;
          }
          EnemyIndexAndChatSupport.field_d = 0;
          if (!BufferedCacheFile.field_e) {
            stackIn_103_0 = !(BufferedCacheFile.field_e);
            BufferedCacheFile.field_e = stackIn_103_0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.LB(" + param0 + ')');
        }
    }

    final void updateEnemyAnimationFrame(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (this.type != 23 &&
            this.type != 24) {
            if (param0 != 0) {
              return;
            }
            boolean decompiledFrameRemainder1 = true;
            var2_int = 1;
            if (this.field_L == 13 ||
              this.field_O ||
              this.field_db <= 0) {
              var2_int = 4;
              decompiledFrameRemainder1 = (var4 != 0);
            }
            if (decompiledFrameRemainder1) {
              if (12 != this.field_L) {
                if (this.field_L == 2 ||
                  this.field_L == 0 &&
                  this.field_eb) {
                  var2_int = 3;
                  decompiledFrameRemainder1 = (var4 != 0);
                }
                if (decompiledFrameRemainder1) {
                  if ((this.type == 7 ||
                    !(this.field_D > -GameOverlayController.field_d[2][AccountRegistrationPanel.field_T[this.type]][this.variant] + 200) ||
                    this.field_L != 0) &&
                    this.field_L != 1) {
                    if (this.field_L == 0) {
                      var2_int = 1;
                      if (var4 != 0) {
                        var2_int = 2;
                        var2_int = 1;
                      }
                    }
                  } else {
                    var2_int = 2;
                    if (var4 != 0) {
                      var2_int = 1;
                    }
                  }
                }
              } else {
                var2_int = 1;
              }
            }
            if (var2_int != 4) {
              if (this.type == 2 && (112 < this.field_D ||
                this.field_S)) {
                var2_int = 5;
              }
              boolean decompiledSharedTail0 = (3 != this.type || ((!(this.field_D > 112) ||
                !(this.y < BufferedSocket.field_p.y)) &&
                !(this.field_T)));
              if (!decompiledSharedTail0) {
                var2_int = 6;
                decompiledSharedTail0 = (var4 != 0);
              }
              if ((decompiledSharedTail0) && (3 == this.type &&
                2 == this.variant &&
                this.field_k)) {
                var2_int = 7;
              }
            }
            boolean decompiledFrameCompleted0 = true;
            if (~this.field_g != ~var2_int) {
              this.field_p = AccountServiceResult.field_k;
              this.field_g = var2_int;
              if (7 == this.field_g) {
                var3 = 0;
                while (!(NineSliceFrame.field_b[7][AccountRegistrationPanel.field_T[3]][0] <= var3)) {
                  SecondaryNodeDeque.field_j[var3][0] = -1;
                  var3++;
                  if (var4 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                }
              }
            }
            if (decompiledFrameCompleted0) {
              this.field_P = (AccountServiceResult.field_k - this.field_p) / GameOverlayController.field_d[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant];
            }
            if (RegistrationAgreementPane.field_O[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant]) {
              this.field_P = this.field_P % NineSliceFrame.field_b[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant];
            }
            if (this.field_P >= NineSliceFrame.field_b[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant]) {
              this.field_P = -1 + NineSliceFrame.field_b[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant];
            }
            boolean decompiledFrameRemainder0 = true;
            if (2 != this.field_g ||
              this.field_L != 1) {
              if (this.field_g == 2) {
                this.field_P = 0;
                decompiledFrameRemainder0 = (var4 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (this.field_g != 3 ||
                  2 != this.field_L) {
                  if (this.field_g == 3) {
                    if (this.field_v) {
                      this.field_p = AccountServiceResult.field_k;
                      this.field_v = false;
                    }
                    if ((AccountServiceResult.field_k - this.field_p) > GameOverlayController.field_d[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant]) {
                      this.field_eb = false;
                    }
                    this.field_P = 1;
                    if (var4 != 0) {
                      this.field_v = true;
                      this.field_P = 0;
                      this.field_P = 1;
                    }
                  }
                } else {
                  this.field_v = true;
                  this.field_P = 0;
                  if (var4 != 0) {
                    this.field_P = 1;
                  }
                }
              }
            } else {
              this.field_P = 1;
            }
            if (this.field_P >= NineSliceFrame.field_b[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant] &&
              NineSliceFrame.field_b[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant] > 0) {
              this.field_P = NineSliceFrame.field_b[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant] - 1;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.IB(" + param0 + ')');
        }
    }

    private final void resetEntityFlagsBeforeTick(byte param0) {
        try {
          int var2_int = -5 / ((17 - param0) / 63);
          this.resetEntityFrameFlags(96);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qe.AB(" + param0 + ')');
        }
    }

    private final boolean applyContactDamageToPlayer(byte param0) {
        int stackIn_67_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != 116) {
            this.field_Q = 16;
          }
          if (this.type == 0) {
            return false;
          }
          if (this.field_G > 0 &&
            this.type != 6) {
            this.field_jb = false;
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_L != 13 &&
            this.field_jb &&
            null != BufferedSocket.field_p &&
            BufferedSocket.field_p.field_db > 0) {
            var2_int = this.field_e;
            var3 = -this.field_w + this.field_z;
            var4 = this.field_I;
            var5 = this.field_w;
            var6 = BufferedSocket.field_p.field_e + 8;
            if (-var2_int + var6 > 1024) {
              var6 -= 2048;
            }
            if (var6 - var2_int < -1024) {
              var6 += 2048;
            }
            var7 = BufferedSocket.field_p.field_z - BufferedSocket.field_p.field_w;
            var8 = BufferedSocket.field_p.field_I - 16;
            var9 = BufferedSocket.field_p.field_w;
            if (BufferedSocket.field_p.field_L != 19 &&
              BufferedSocket.field_p.field_L != 20 &&
              BufferedSocket.field_p.field_L != 18) {
              if (TourAndOverlayState.field_e) {
                return false;
              }
              if (this.type == 23) {
                var2_int += 16;
                var3 += 16;
                var4 -= 32;
                var5 -= 32;
              }
              boolean decompiledFrameRemainder1 = true;
              if (2 == CommonInterfaceAssets.field_c &&
                ButtonSpriteRenderer.field_z &&
                this.field_a != BufferedSocket.field_p.field_a && (this.type != 7 ||
                this.variant != 2)) {
                stackIn_67_0 = 1;
                decompiledFrameRemainder1 = false;
              }
              else {
                stackIn_67_0 = 0;
              }
              var10 = stackIn_67_0;
              decompiledFrameRemainder0 = !(!ShortValueRequest.rectanglesOverlap(var9, var3, var8, var4, var5, var6, var2_int, (byte) 9, var7));
              if (decompiledFrameRemainder0) {
                this.field_Q = 0;
                if (!(BufferedSocket.field_p.field_G > 0) ||
                  !(BufferedSocket.field_p.field_G > 50) &&
                  this.type == 3) {
                  if (var10 == 0) {
                    BufferedSocket.field_p.field_G = BufferedSocket.field_p.field_G + 50;
                    if (GameKeyHandler.field_b) {
                      if (ConfirmedEmailAvailabilityValidator.field_w != null) {
                        ConfirmedEmailAvailabilityValidator.field_w[0][0] = 0;
                      }
                      ResourceArchive.field_b = 0;
                      AchievementAndSavedProgressSupport.field_c = 0;
                      TowerAndBossState.field_d = 0;
                      PreviewAndSpriteDecodeState.field_b = true;
                      TooltipAndWidgetTheme.field_a = 0;
                      GameKeyHandler.field_b = false;
                    }
                    BufferedSocket.field_p.field_db = BufferedSocket.field_p.field_db - 1;
                    if (BufferedSocket.field_p.field_db <= 0) {
                      if (!(BufferedSocket.field_p.field_db > 0)) {
                        TowerSoundAndEffectState.playIndexedTowerSound(CommonInterfaceAssets.field_c, 10, -125);
                        if (var11 != 0) {
                          Bzip2State.playRateLimitedTowerSound((byte) 66, BufferedSocket.field_p.field_db % 3 + 11, CommonInterfaceAssets.field_c);
                        }
                      }
                    } else {
                      Bzip2State.playRateLimitedTowerSound((byte) 66, BufferedSocket.field_p.field_db % 3 + 11, CommonInterfaceAssets.field_c);
                    }
                    CollectedSealAndAchievementState.field_d = false;
                    BufferedSocket.field_p.field_L = 12;
                    if (BufferedSocket.field_p.field_db > 0 &&
                      this.type == 3) {
                      BufferedSocket.field_p.field_G = BufferedSocket.field_p.field_G + 50;
                      BufferedSocket.field_p.field_db = BufferedSocket.field_p.field_db - 1;
                    }
                    BufferedSocket.field_p.field_D = 0;
                  }
                  if (var3 <= var7) {
                    BufferedSocket.field_p.field_h = -20;
                  }
                  BufferedSocket.field_p.field_Q = 64 * this.field_a;
                  if (var2_int >= var6) {
                    this.field_a = -1;
                  }
                  if (var2_int < var6 ||
                    var11 != 0) {
                    this.field_a = 1;
                  }
                  ArchiveProvider.field_a = true;
                  if (this.type == 6) {
                    this.field_a = -this.field_a;
                  }
                }
                decompiledFrameRemainder0 = (this.field_cb);
                if (decompiledFrameRemainder0) {
                  return true;
                }
              }
            }
            if (decompiledFrameRemainder0) {
              return false;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.B(" + param0 + ')');
        }
    }

    private final void applyGravityAndResolveVerticalCollision(boolean param0, boolean param1) {
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (this.field_h < 64) {
            this.field_h = this.field_h + 1;
          }
          this.field_u = this.field_u + this.field_h;
          if (this.field_u < 0) {
            this.field_u = this.field_u + 256;
            this.y = this.y - 1;
            if (var4 != 0 &&
              this.field_u >= 256) {
              this.y = this.y + 1;
              this.field_u = this.field_u - 256;
            }
          } else {
            if (this.field_u >= 256) {
              this.y = this.y + 1;
              this.field_u = this.field_u - 256;
            }
          }
          if (!param0) {
            this.enableEntityMovementCollision((byte) 54);
          }
          var3_int = this.field_h;
          while (ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, 32 * this.x + this.field_B * 32 / 256, this.field_w, this.field_I, -this.field_w + (this.field_u * 64 / 256 + 64 * this.y))) {
            if (var4 != 0) {
              return;
            }
            if (var3_int > 0) {
              this.field_u = this.field_u - 1;
            } else {
              if (var3_int < 0) {
                this.field_u = this.field_u + 1;
              }
            }
            if (this.field_u >= 0) {
              if (this.field_u >= 256) {
                this.y = this.y + 1;
                this.field_u = this.field_u - 256;
              }
            } else {
              this.y = this.y - 1;
              this.field_u = this.field_u + 256;
            }
            if (var3_int > 0) {
              this.field_h = 0;
              if (this.type == 0) {
                AudioVolumeControls.field_a.field_h = var3_int;
              }
              if (!param1) {
                boolean decompiledFrameRemainder0 = true;
                if (this.field_L == 2) {
                  this.field_eb = true;
                  if (this.type == 0) {
                    TowerSoundAndEffectState.playIndexedTowerSound(CommonInterfaceAssets.field_c, 1, -113);
                  } else {
                    if (28 != this.type) {
                      if (!(!TriangleMesh.isTileIndexedEnemyType(this.type, -1))) {
                        AccountInputValue.playRateLimitedPositionalSound(this.x, BufferedSocket.field_p.y, AccountRegistrationPanel.field_T[this.type], this, this.y, -1, 4, BufferedSocket.field_p.x, 25, this.variant);
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, 1);
                    }
                  }
                }
                this.field_L = 0;
                ArchiveProvider.field_a = false;
                if (this.type != 5) {
                  this.field_D = 0;
                }
              }
            } else {
              if (this.field_h < 64) {
                this.field_h = this.field_h + 1;
              }
            }
            if (this.y >= 0 &&
              this.y < ClientTimingAndPlayback.field_g.field_a) {
              continue;
            }
            var3_int = -var3_int;
          }
          this.field_z = this.field_u * 64 / 256 + this.y * 64;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.QA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void setAdjacentTowerPassageBlocked(byte param0, boolean param1) {
        int[] stackIn_10_0 = null;
        int stackIn_10_1 = 0;
        int stackIn_11_2 = 0;
        int[] stackIn_18_0 = null;
        int stackIn_18_1 = 0;
        int stackIn_19_2 = 0;
        int stackIn_55_0 = 0;
        int stackIn_55_1 = 0;
        int stackIn_65_0 = 0;
        int stackIn_65_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int stackIn_55_0Lifetime1;
        int stackIn_55_1Lifetime1;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 > -16) {
            return;
          }
          var3_int = this.x;
          var3_int++;
          if (64 <= var3_int) {
            var3_int -= 64;
          }
          var4 = var3_int;
          stackIn_10_0 = SingleChildWidgetContainer.field_E[var3_int];
          stackIn_10_1 = this.y;
          if (param1) {
            stackIn_11_2 = 31;
          } else {
            stackIn_11_2 = 0;
          }
          stackIn_10_0[stackIn_10_1] = stackIn_11_2;
          var3_int++;
          if (var3_int >= 64) {
            var3_int -= 64;
          }
          stackIn_18_0 = SingleChildWidgetContainer.field_E[var3_int];
          stackIn_18_1 = this.y;
          if (param1) {
            stackIn_19_2 = 31;
          } else {
            stackIn_19_2 = 0;
          }
          stackIn_18_0[stackIn_18_1] = stackIn_19_2;
          var5 = var3_int;
          var3_int++;
          if (var3_int >= 64) {
            var3_int -= 64;
          }
          if (!param1) {
            var10 = 0;
            do {
              if (DualLinkNode.field_m <= var10) {
                return;
              }
              var6 = TowerPassageAndCombatState.field_c[var10][0];
              var8 = TowerPassageAndCombatState.field_c[var10][1];
              var9 = TowerPassageAndCombatState.field_c[var10][3];
              var7 = TowerPassageAndCombatState.field_c[var10][2];
              if (var4 == var6 &&
                var8 == this.y ||
                var6 == var5 &&
                ~this.y == ~var8) {
                TowerPassageAndCombatState.field_c[var10][0] = -1;
                TowerPassageAndCombatState.field_c[var10][1] = -1;
                TowerPassageAndCombatState.field_c[var10][2] = -1;
                TowerPassageAndCombatState.field_c[var10][3] = -1;
              }
              if (~var4 == ~var7 &&
                ~var9 == ~this.y ||
                ~var5 == ~var7 &&
                ~this.y == ~var9) {
                TowerPassageAndCombatState.field_c[var10][0] = -1;
                TowerPassageAndCombatState.field_c[var10][1] = -1;
                TowerPassageAndCombatState.field_c[var10][2] = -1;
                TowerPassageAndCombatState.field_c[var10][3] = -1;
              }
              var10++;
            } while (var11 == 0);
            return;
          }
          var10 = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (DualLinkNode.field_m > var10) {
              var8 = TowerPassageAndCombatState.field_c[var10][1];
              var9 = TowerPassageAndCombatState.field_c[var10][3];
              var6 = TowerPassageAndCombatState.field_c[var10][0];
              var7 = TowerPassageAndCombatState.field_c[var10][2];
              stackIn_55_0 = ~var6;
              stackIn_55_1 = ~var4;
              if (var11 != 0) {
                if (stackIn_55_0 < stackIn_55_1) {
                  var6 = TowerPassageAndCombatState.field_c[var10][0];
                  stackIn_65_0 = ~var6;
                  stackIn_65_1 = -1;
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_55_0 == stackIn_55_1 &&
                  this.y == var8) {
                  return;
                }
                if (var5 == var6 &&
                  var8 == this.y) {
                  return;
                }
                if (~var4 == ~var7 &&
                  ~this.y == ~var9) {
                  return;
                }
                if (~var7 == ~var5 &&
                  ~this.y == ~var9) {
                  return;
                }
                var10++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              var10 = 0;
              while (true) {
                stackIn_55_0Lifetime1 = ~DualLinkNode.field_m;
                stackIn_55_1Lifetime1 = ~var10;
                if (stackIn_55_0Lifetime1 >= stackIn_55_1Lifetime1) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                var6 = TowerPassageAndCombatState.field_c[var10][0];
                stackIn_65_0 = ~var6;
                stackIn_65_1 = -1;
                if (var11 != 0) {
                  break scanLoop1;
                }
                if (stackIn_65_0 > stackIn_65_1) {
                  break;
                }
                var10++;
              }
              if (decompiledFrameCompleted0) {
                TowerPassageAndCombatState.field_c[var10][0] = var4;
                TowerPassageAndCombatState.field_c[var10][1] = this.y;
                TowerPassageAndCombatState.field_c[var10][2] = var5;
                TowerPassageAndCombatState.field_c[var10][3] = this.y;
                return;
              }
            }
            stackIn_65_0 = -1;
            stackIn_65_1 = ~DualLinkNode.field_m;
            break;
          }
          if (stackIn_65_0 <= stackIn_65_1) {
            return;
          }
          TowerPassageAndCombatState.field_c[0][1] = this.y;
          TowerPassageAndCombatState.field_c[0][2] = var5;
          TowerPassageAndCombatState.field_c[0][0] = var4;
          TowerPassageAndCombatState.field_c[0][3] = this.y;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.JC(" + param0 + ',' + param1 + ')');
        }
    }

    private final boolean overlapsPlayerInExpandedBounds(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = this.field_e - 32;
          var3 = -this.field_w + this.field_z;
          var4 = 64 + this.field_I;
          var5 = this.field_w + 128;
          var6 = BufferedSocket.field_p.field_e;
          if (-var2_int + var6 > 1024) {
            var6 -= 2048;
          }
          if (~(-var2_int + var6) > param0) {
            var6 += 2048;
          }
          var7 = BufferedSocket.field_p.field_z - this.field_w;
          var8 = BufferedSocket.field_p.field_I;
          var9 = BufferedSocket.field_p.field_w;
          if (!ShortValueRequest.rectanglesOverlap(var9, var3, var8, var4, var5, var6, var2_int, (byte) 9, var7)) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.UA(" + param0 + ')');
        }
    }

    private final void spawnHomingProjectile(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        LevelEntity var7 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = HuffmanDecoder.field_a.length;
          var3 = HuffmanDecoder.field_a[param0 + var2_int];
          var4 = var3[0] << 3;
          var5 = var3[1] << 3;
          var6 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[23]];
          var7 = new LevelEntity(this.x, this.y, 23, 0);
          var7.field_e = this.field_e;
          var7.field_z = var5 + (-this.field_w + this.field_z);
          if (0 > this.field_a) {
            var7.field_e = var7.field_e + (this.field_I - var4 - var6);
            var7.field_a = -1;
            if (TorChallenge.field_F) {
              var7.field_e = var7.field_e + var4;
            }
          } else {
            var7.field_e = var7.field_e + var4;
          }
          var7.field_cb = true;
          var7.field_B = 256 * (var7.field_e % 32) / 32;
          var7.field_u = 256 * (var7.field_z % 64) / 64;
          var7.y = var7.field_z / 64;
          var7.x = var7.field_e / 32;
          AccountServiceResult.registerLevelEntity(0, var7);
          LoopingSoundAndInputSupport.field_d = 350;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.I(" + param0 + ')');
        }
    }

    private final void tickSecondBoss(byte param0) {
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          var2_int = ArchiveLoadProgress.field_a[TowerAndBossState.field_e];
          stackIn_4_0 = (ProxySocketConnector.field_o < var2_int) ? 0 : 1;
          var3 = stackIn_4_0;
          this.enterDefeatStateIfHealthDepleted((byte) -69);
          if (param0 < 69) {
            this.drawBossAnimationFrame(41, 60, 113, (byte) -4, 97);
          }
          if (13 == this.field_L) {
            this.advanceDefeatedBossMotion(59);
            return;
          }
          if (this.field_G > 0) {
            this.field_G = this.field_G - 1;
            if (1 == EnemyIndexAndChatSupport.field_d) {
              this.field_L = 0;
              this.field_D = 0;
              this.field_kb = 0;
              this.recoverSecondBossMotionAfterHit(true);
              return;
            }
          }
          if (0 == EnemyIndexAndChatSupport.field_d) {
            var4 = TowerWallArtwork.isBossAttackState(-4275, this.field_L) ? 1 : 0;
            if (var3 == 0 &&
              var4 != 0) {
              this.field_D = 0;
              this.field_L = 0;
              this.field_kb = 0;
              BufferedSocket.field_p.field_Y = false;
            }
            this.moveSecondBossTowardVerticalLane(127);
            this.tryStartSecondBossAttack(0);
            return;
          }
          if (EnemyIndexAndChatSupport.field_d == 1) {
            if (FullscreenFocusCanvas.field_a) {
              this.moveSecondBossAlongLane(29647);
            }
            this.tryStartSecondBossAttack(0);
            return;
          }
          if (EnemyIndexAndChatSupport.field_d != 2) {
            return;
          }
          this.moveSecondBossOutsideArena((byte) 127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.C(" + param0 + ')');
        }
    }

    private final LevelEntity respawnOrCullEntity(int param0, int param1) {
        int stackIn_24_0 = 0;
        Object stackIn_82_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 != 0) {
            this.field_K = -75;
          }
          var3_int = -this.field_w + (64 * this.y - param0 + 64 * this.field_u / 256);
          var4 = -param0 + (this.field_f * 64 - this.field_w);
          var5 = 0;
          if (var4 < 2 * -this.field_w) {
            var5 = 1;
          }
          if ((480 + this.field_w * 2) < var4) {
            var5 = 1;
          }
          if (BufferedSocket.field_p != null) {
            var6 = Math.abs(this.field_r - BufferedSocket.field_p.x);
            if (32 < var6) {
              var6 = -var6 + 64;
            }
            if (var6 > 24) {
              var5 = 1;
            }
          }
          if (this == BufferedSocket.field_p) {
            stackIn_24_0 = (SocketConnector.field_k <= 0) ? 0 : 1;
            var5 = stackIn_24_0;
          }
          if (!this.field_Z ||
            this.field_L != 14 ||
            !(BufferedSocket.field_p.field_db > 0)) {
            if (this.type != 14 &&
              this.type != 18 ||
              (14 != this.field_L ||
              !(BufferedSocket.field_p.field_db <= 0))) {
              if (this.field_Z &&
                this.field_L == 14 &&
                !(BufferedSocket.field_p.field_db > 0)) {
                var5 = 0;
                this.field_l = 50;
                if (var7 != 0) {
                  this.field_l = 50;
                  var5 = 1;
                  var5 = 0;
                  this.field_l = 50;
                }
              }
            } else {
              this.field_l = 50;
              var5 = 1;
              if (var7 != 0) {
                var5 = 0;
                this.field_l = 50;
              }
            }
          } else {
            var5 = 0;
            this.field_l = 50;
          }
          if (null == BufferedSocket.field_p) {
            this.field_l = 50;
            var5 = 1;
            var3_int = 481;
          }
          if ((var3_int < (-this.field_w * 2) ||
            480 < var3_int ||
            this.field_L == 14 ||
            this.type == 0 &&
            this.field_L == 13) && var5 != 0) {
            if (this.field_f == -1) {
              stackIn_82_0 = null;
              return (LevelEntity) (stackIn_82_0);
            }
            this.field_l = this.field_l + 1;
            if (50 < this.field_l) {
              if (this.type == 6 &&
                13 != this.field_L) {
                this.setAdjacentTowerPassageBlocked((byte) -19, false);
              }
              AccountAndRankingSupport.removeEnemyFromTileIndex((byte) -101, this, this.field_y);
              this.y = this.field_f;
              this.x = this.field_r;
              EnemyIndexAndChatSupport.indexEnemyAtTile(this, this.field_y, param1 ^ 8);
              this.field_l = 0;
              this.field_db = this.field_d;
              this.field_h = 0;
              this.field_L = 0;
              this.field_W = 0;
              this.field_Q = 0;
              this.field_B = 0;
              this.field_u = 0;
              this.field_D = 0;
              if (this.type == 0) {
                ArchiveProvider.field_a = false;
                if (this.field_L == 13) {
                  this.field_L = 0;
                }
              }
              this.field_u = 256;
              this.field_G = 0;
              this.resetEntityFrameFlags(param1 + 96);
              this.field_b = 0;
              this.field_a = 0;
              this.alignEntityToTileSurface(true);
              this.field_z = 64 * this.field_u / 256 + this.y * 64;
              this.field_e = 32 * this.x + 32 * this.field_B / 256;
            }
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.NB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void updatePlayerFacingAndComboTimer(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.field_gb = true;
          this.field_fb = true;
          if (this.field_a == 0) {
            this.field_a = 1;
          }
          this.field_jb = false;
          this.field_mb = true;
          if (!DisplayMode.isActionAnimationState((byte) 121, this.field_L) && (!this.field_c ||
            this.field_a <= 0 ||
            this.field_Q <= 0) && (!this.field_N ||
            this.field_a >= 0 ||
            this.field_Q >= 0)) {
            if (this.field_c) {
              this.field_a = -1;
              if (TorChallenge.field_F &&
                this.field_N) {
                this.field_a = 1;
              }
            } else {
              if (this.field_N) {
                this.field_a = 1;
              }
            }
          }
          if (TooltipAndWidgetTheme.field_a >= 4) {
            if (AchievementAndSavedProgressSupport.field_c == 0) {
              GameKeyHandler.field_b = true;
              PreviewAndSpriteDecodeState.field_b = true;
              AchievementAndSavedProgressSupport.field_c = 250;
            }
            TowerAndBossState.field_d = 0;
            TooltipAndWidgetTheme.field_a = 4;
            if (AchievementAndSavedProgressSupport.field_c > 0) {
              AchievementAndSavedProgressSupport.field_c = AchievementAndSavedProgressSupport.field_c - 1;
            }
            if (AchievementAndSavedProgressSupport.field_c == 0) {
              GameKeyHandler.field_b = false;
              ResourceArchive.field_b = 0;
              PreviewAndSpriteDecodeState.field_b = true;
              if (ConfirmedEmailAvailabilityValidator.field_w != null) {
                ConfirmedEmailAvailabilityValidator.field_w[0][0] = 0;
              }
              TowerAndBossState.field_d = 0;
              TooltipAndWidgetTheme.field_a = 0;
            }
          }
          if (this.field_L != 0 &&
            this.field_L != 9) {
            SocketConnector.field_f = false;
            ValidationStatusIcon.field_P = false;
          }
          if (param0 > -50) {
            this.spawnHomingProjectile(96);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.IA(" + param0 + ')');
        }
    }

    private final boolean moveVerticallyWithRockCollision(int param0, int param1) {
        int stackIn_34_0 = 0;
        boolean stackIn_59_0 = false;
        int stackIn_80_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_58_0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var5Lifetime1;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 != -1 &&
            param1 != 1) {
            return false;
          }
          var3_int = this.y;
          this.field_h = this.field_h + param1;
          var4 = this.field_u;
          this.field_u = this.field_u + this.field_h;
          if (0 >= this.field_G && (this.field_L == 14 ||
            this.field_L == 13)) {
            this.field_G = this.field_G + 10;
          }
          scanLoop1: while (true) {
            if (this.field_u * param1 > 256) {
              stackIn_34_0 = ~param1;
              if (var9 != 0) {
                break scanLoop1;
              }
              if (stackIn_34_0 == 0 &&
                this.y > 0 ||
                param1 == 1 &&
                !(this.y >= SpriteAndPanelRenderSupport.field_i.field_a - 1)) {
                this.field_u = this.field_u + -param1 * 256;
                this.y = this.y + param1;
                continue;
              }
            }
            stackIn_34_0 = 1024 * param1;
            break;
          }
          if (stackIn_34_0 < this.field_u && (param1 == -1 &&
            0 >= this.y ||
            param1 == 1 &&
            !((SpriteAndPanelRenderSupport.field_i.field_a - 1) > this.y))) {
            this.field_u = 1024 * param1;
          }
          boolean decompiledFrameCompleted0 = true;
          if (22 == this.type) {
            var5 = 64 * var3_int + (var4 * 64 / 256 + this.field_w);
            var6 = this.field_w + (64 * this.y + 64 * this.field_u / 256);
            var7 = 32 * this.x + 32 * this.field_B / 256;
            if (var7 >= 2048) {
              var7 -= 2048;
            }
            var8 = var5;
            while (var6 > var8) {
              stackOut_58_0 = ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var7, this.field_w, this.field_I, var8 - this.field_w);
              stackIn_80_0 = stackOut_58_0 ? 1 : 0;
              stackIn_59_0 = stackOut_58_0;
              if (var9 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (!stackIn_59_0) {
                if (this.field_i) {
                  this.field_X = true;
                }
              } else {
                if (!this.field_i) {
                  this.field_i = true;
                }
                if (this.field_X) {
                  var8 = var8 + (this.field_w >> 1);
                  this.field_u = var8 % 64 * 256 / 64;
                  this.y = var8 / 64;
                  return true;
                }
              }
              var8 = var8 + this.field_w;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_80_0 = this.type;
          }
          if (stackIn_80_0 == 0 &&
            this.y >= ClientTimingAndPlayback.field_g.field_a &&
            this.field_db <= 0) {
            NanoFrameTimer.field_l = true;
          }
          this.field_z = 64 * this.field_u / 256 + this.y * 64;
          var5Lifetime1 = 7 / ((-12 - param0) / 59);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.A(" + param0 + ',' + param1 + ')');
        }
    }

    final LevelEntity tickLevelEntity(byte param0, int param1) {
        boolean discarded$0 = false;
        boolean discarded$1 = false;
        boolean discarded$2 = false;
        LevelEntity discarded$3 = null;
        LevelEntity stackIn_10_0 = null;
        LevelEntity stackIn_12_0 = null;
        Object stackIn_39_0 = null;
        int stackIn_58_0 = 0;
        int stackIn_59_1 = 0;
        Object stackIn_166_0 = null;
        Object stackIn_277_0 = null;
        RuntimeException decompiledCaughtException = null;
        LevelEntity var3 = null;
        int var3_int = 0;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        LevelEntity var3Lifetime1;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          if (this.field_x >= 0) {
            this.field_x = this.field_x - 1;
          }
          if (this.type == 23) {
            var3 = this.tickHomingProjectile(param0 ^ 39);
            stackIn_12_0 = var3;
            return stackIn_12_0;
          }
          if (this.type == 24) {
            var3Lifetime1 = this.tickHorizontalProjectile(param0 + 11198);
            stackIn_10_0 = var3Lifetime1;
            return stackIn_10_0;
          }
          if (this.type == 28 &&
            0 == TowerAndBossState.field_e) {
            this.tickFirstBoss(24888);
            this.updateBossAnimationFrame(-47);
            return this;
          }
          if (this.type == 28 &&
            TowerAndBossState.field_e == 1) {
            this.tickSecondBoss((byte) 122);
            this.updateBossAnimationFrame(123);
            return this;
          }
          if (this.type == 28 &&
            TowerAndBossState.field_e == 2) {
            this.tickThirdBoss((byte) 39);
            this.updateBossAnimationFrame(10);
            return this;
          }
          this.resetEntityCollisionFlags(param0 ^ -30);
          this.tickHitRecoveryTimer((byte) -70);
          this.enterDefeatStateIfHealthDepleted((byte) -113);
          if (this.respawnOrCullEntity(param1, 0) == null) {
            stackIn_39_0 = null;
            return (LevelEntity) (stackIn_39_0);
          }
          if (param0 != 29) {
            this.field_fb = true;
          }
          if (0 == this.type) {
            this.updatePlayerFacingAndComboTimer(-91);
          }
          if (TriangleMesh.isTileIndexedEnemyType(this.type, -1)) {
            this.loadEntityMovementFlags((byte) -121, this.type);
            this.updateEnemyMovementIntent(359, this.type);
          }
          if (this.type == 28) {
            this.enableEntityMovementCollision((byte) -35);
            this.resetEntityFlagsBeforeTick((byte) -66);
          }
          this.updatePickupContact(-15777);
          if (28 == this.type) {
            stackIn_58_0 = 0;
            if (this.field_jb) {
              stackIn_59_1 = 0;
            } else {
              stackIn_59_1 = 1;
            }
            if (stackIn_58_0 != stackIn_59_1) {
              this.field_jb = true;
            }
          }
          this.field_O = this.applyContactDamageToPlayer((byte) 116);
          if (this.field_O) {
            this.markEntityDefeatedAndStop(false);
          }
          if (this.field_lb > 0) {
            this.field_lb = this.field_lb - 1;
          }
          boolean decompiledFrameRemainder10 = true;
          boolean decompiledFrameRemainder7 = true;
          boolean decompiledFrameRemainder6 = true;
          var4 = this.field_L;
          if ((14 != var4 ||
            var5 != 0) &&
            (decompiledFrameRemainder7 = (13 != var4))) {
            boolean decompiledFrameRemainder5 = true;
            boolean decompiledFrameRemainder4 = true;
            boolean decompiledFrameRemainder3 = true;
            boolean decompiledFrameRemainder2 = true;
            boolean decompiledFrameRemainder1 = true;
            boolean decompiledFrameRemainder0 = true;
            if (var4 == 0 &&
              var5 == 0) {
              if (this.field_fb &&
                !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, -this.field_w + this.field_z + 1) &&
                22 != this.type) {
                this.field_L = 2;
                if (!(!TriangleMesh.isTileIndexedEnemyType(this.type, param0 ^ -30))) {
                  AccountInputValue.playRateLimitedPositionalSound(this.x, BufferedSocket.field_p.y, AccountRegistrationPanel.field_T[this.type], this, this.y, -1, 5, BufferedSocket.field_p.x, 25, this.variant);
                }
              } else {
                boolean decompiledFrameRemainder9 = true;
                if (this.type == 0) {
                  if (0 != this.type ||
                    CommonInterfaceAssets.field_c != 2 ||
                    !ArchiveProvider.field_a) {
                    if (!this.field_c &&
                      !this.field_N) {
                      this.field_j = true;
                    } else {
                      if (!this.field_c ||
                        this.field_Q <= 0) {
                        if (this.field_N &&
                          this.field_Q < 0) {
                          this.field_j = true;
                        } else {
                          if (0 > this.field_a &&
                            this.field_Q < -this.field_K) {
                            this.field_j = true;
                          } else {
                            if ((!(this.field_a <= 0)) &&
                              (!(this.field_Q <= this.field_K))) {
                              this.field_j = true;
                            }
                          }
                        }
                      } else {
                        this.field_j = true;
                      }
                    }
                    decompiledFrameRemainder9 = false;
                  }
                  else {
                    if (this.field_Q == 0) {
                      ArchiveProvider.field_a = false;
                    } else {
                      this.field_j = true;
                    }
                  }
                }
                boolean decompiledFrameRemainder8 = true;
                if (this.field_j) {
                  if (this.field_K < this.field_a * this.field_Q) {
                    this.field_j = false;
                  }
                  this.field_Q = 7 * this.field_Q >> 3;
                  if (this.field_Q >= 0) {
                    if (!(this.field_Q <= 0)) {
                      this.field_Q = this.field_Q - 1;
                    }
                    decompiledFrameRemainder8 = false;
                  }
                  else {
                    this.field_Q = this.field_Q + 1;
                  }
                }
                AccountAndRankingSupport.removeEnemyFromTileIndex((byte) -94, this, this.field_y);
                if (this.type == 0) {
                  this.applyPlayerHorizontalInput(12);
                } else if (this.type != 22) {
                  if (this.type != 0) {
                    this.field_O = this.updateEnemyHorizontalMotion(false);
                  }
                } else {
                  this.field_O = this.moveVerticallyWithRockCollision(-119, 1);
                  if (this.advanceDefeatedEntityHorizontalMotion(false) == null) {
                    stackIn_277_0 = null;
                    return (LevelEntity) (stackIn_277_0);
                  }
                }
                EnemyIndexAndChatSupport.indexEnemyAtTile(this, this.field_y, param0 - 21);
                if (this.field_O) {
                  this.markEntityDefeatedAndStop(false);
                } else {
                  if (this.type == 7 &&
                    0 >= this.field_D) {
                    this.field_O = true;
                    this.markEntityDefeatedAndStop(false);
                  } else {
                    if (this.field_ab &&
                      this.field_L != 2 &&
                      !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(param0 - 27, this.field_e, this.field_w, this.field_I, -16 + (this.field_z - this.field_w))) {
                      this.field_h = -this.field_M;
                      this.field_L = 1;
                      if (this.type != 0) {
                        if (this.type != 28) {
                          if (TriangleMesh.isTileIndexedEnemyType(this.type, -1)) {
                            AccountInputValue.playRateLimitedPositionalSound(this.x, BufferedSocket.field_p.y, AccountRegistrationPanel.field_T[this.type], this, this.y, param0 ^ -30, 3, BufferedSocket.field_p.x, 25, this.variant);
                          }
                        } else {
                          IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, 0);
                        }
                      } else {
                        TowerSoundAndEffectState.playIndexedTowerSound(CommonInterfaceAssets.field_c, 0, param0 - 82);
                      }
                      this.field_D = 0;
                    }
                    if (this.field_ib &&
                      this.type == 2) {
                      this.spawnSpittleProjectile(param0 - 37);
                    }
                    if (this.field_ib &&
                      this.type == 3) {
                      this.spawnRockProjectile(-126);
                    }
                    if ((0 == this.type)) {
                      this.startPlayerActionFromInput(false);
                    }
                  }
                }
              }
              decompiledFrameRemainder10 = false;
            } else {
              if ((var4 != 2) &&
                (decompiledFrameRemainder0 = (1 != var4 ||
                var5 != 0))) {
                decompiledFrameRemainder1 = (var4 != 3);
                if (((decompiledFrameRemainder1) &&
                  (decompiledFrameRemainder1 = (var4 != 4 ||
                  var5 != 0)) &&
                  (decompiledFrameRemainder1 = (var4 != 5 ||
                  var5 != 0)) &&
                  (decompiledFrameRemainder1 = (var4 != 7)) &&
                  (decompiledFrameRemainder1 = (var4 != 6 ||
                  var5 != 0)) &&
                  (decompiledFrameRemainder1 = (var4 != 8)) &&
                  (decompiledFrameRemainder1 = (var4 != 10 ||
                  var5 != 0)) &&
                  (decompiledFrameRemainder1 = (var4 != 9 ||
                  var5 != 0))) &&
                  (decompiledFrameRemainder2 = (12 != var4)) &&
                  (decompiledFrameRemainder3 = (18 != var4 ||
                  var5 != 0)) &&
                  (decompiledFrameRemainder4 = (var4 != 19)) &&
                  (decompiledFrameRemainder10 = (var4 == 20))) {
                  decompiledFrameRemainder5 = (var5 != 0);
                  decompiledFrameRemainder6 = !(decompiledFrameRemainder5);
                }
              }
            }
            if ((decompiledFrameRemainder10) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1) &&
              (decompiledFrameRemainder0)) {
              AccountAndRankingSupport.removeEnemyFromTileIndex((byte) -94, this, this.field_y);
              this.applyGravityAndResolveVerticalCollision(true, false);
              if (0 == this.type) {
                this.applyPlayerHorizontalInput(12);
                if (var5 != 0) {
                  this.field_O = this.updateEnemyHorizontalMotion(false);
                }
              } else {
                this.field_O = this.updateEnemyHorizontalMotion(false);
              }
              EnemyIndexAndChatSupport.indexEnemyAtTile(this, this.field_y, param0 - 21);
              if (this.field_O) {
                this.markEntityDefeatedAndStop(false);
                decompiledFrameRemainder10 = (var5 != 0);
              }
              if (decompiledFrameRemainder10) {
                if (this.field_ib &&
                  this.type == 0 &&
                  TowerAndPanelRenderSupport.field_a[CommonInterfaceAssets.field_c][EmailAndAppletSupport.field_e[10]] &&
                  this.field_h > 0 &&
                  !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(param0 ^ 31, this.field_e, (-this.field_w + 160) / 2, this.field_I, this.field_z)) {
                  this.field_kb = 0;
                  this.field_L = 10;
                  LogoMeshMaterial.field_d = 10;
                  this.field_D = 0;
                  DropTargetWidgetContainer.field_F = 0;
                  decompiledFrameRemainder10 = (var5 != 0);
                }
                if ((decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder10 = (this.field_ib)) &&
                  (decompiledFrameRemainder10 = (this.type == 0)) &&
                  (decompiledFrameRemainder10 = !(this.field_h <= 0))) {
                  this.field_L = 3;
                  this.resetPlayerAttackSequence(param0 ^ 20);
                  this.field_kb = 0;
                  decompiledFrameRemainder10 = (var5 != 0);
                }
              }
            }
            if ((decompiledFrameRemainder10) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1)) {
              this.field_D = this.field_D + 1;
              AccountAndRankingSupport.removeEnemyFromTileIndex((byte) -106, this, this.field_y);
              if (!BufferedSocket.field_p.field_ab &&
                this.field_h < MenuFontResources.field_f) {
                this.field_h = this.field_h + 1;
              }
              this.applyGravityAndResolveVerticalCollision(true, false);
              if (0 < this.field_h) {
                this.field_L = 2;
                if (TriangleMesh.isTileIndexedEnemyType(this.type, -1)) {
                  AccountInputValue.playRateLimitedPositionalSound(this.x, BufferedSocket.field_p.y, AccountRegistrationPanel.field_T[this.type], this, this.y, param0 - 30, 5, BufferedSocket.field_p.x, 20, this.variant);
                }
              }
              if (this.type != 0) {
                this.field_O = this.updateEnemyHorizontalMotion(false);
                if (var5 != 0) {
                  this.applyPlayerHorizontalInput(12);
                }
              } else {
                this.applyPlayerHorizontalInput(12);
              }
              EnemyIndexAndChatSupport.indexEnemyAtTile(this, this.field_y, 8);
              if (this.field_O) {
                this.markEntityDefeatedAndStop(false);
                decompiledFrameRemainder10 = (var5 != 0);
              }
              if ((decompiledFrameRemainder10) &&
                (decompiledFrameRemainder10 = (this.field_ib)) &&
                (decompiledFrameRemainder10 = (0 == this.type)) &&
                (decompiledFrameRemainder10 = !(!TowerAndPanelRenderSupport.field_a[CommonInterfaceAssets.field_c][EmailAndAppletSupport.field_e[10]]))) {
                LogoMeshMaterial.field_d = 10;
                this.field_L = 10;
                DropTargetWidgetContainer.field_F = 0;
                if (ButtonSpriteRenderer.field_s[CommonInterfaceAssets.field_c] > this.field_D) {
                  this.field_h = this.field_h - 7;
                  this.field_Q = this.field_Q + 20 * this.field_a;
                }
                if (this.type != 0) {
                  this.field_D = 0;
                }
                this.clearEnemyHitMarkers(param0 + 67);
                this.field_kb = 0;
                decompiledFrameRemainder10 = (var5 != 0);
              }
            }
            if ((decompiledFrameRemainder10) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2)) {
              if (this.type == 28) {
                this.advanceBossAttackSequence(true, -121);
                decompiledFrameRemainder10 = (var5 != 0);
              }
              if (decompiledFrameRemainder10) {
                this.advancePlayerActionSequence(param0 ^ 31);
                decompiledFrameRemainder10 = (var5 != 0);
              }
            }
            if ((decompiledFrameRemainder10) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3)) {
              this.field_D = this.field_D + 1;
              if (this.field_D > 24) {
                this.field_L = 0;
                if (this.type == 0) {
                  ArchiveProvider.field_a = false;
                }
              }
              if (TriangleMesh.isTileIndexedEnemyType(this.type, -1)) {
                AccountAndRankingSupport.removeEnemyFromTileIndex((byte) -123, this, this.field_y);
              }
              var3_int = this.field_D;
              this.applyGravityAndResolveVerticalCollision(true, false);
              this.field_D = var3_int;
              if (this.field_L == 0 &&
                24 >= this.field_D) {
                this.field_L = 12;
              }
              if (this.type == 0) {
                this.applyPlayerHorizontalInput(param0 ^ 17);
                if (var5 != 0) {
                  if (this.type == 28) {
                    this.advanceHorizontalMovementAndStopOnCollision(false);
                    this.field_O = this.updateEnemyHorizontalMotion(false);
                  } else {
                    this.field_O = this.updateEnemyHorizontalMotion(false);
                  }
                }
              } else {
                if (this.type == 28) {
                  this.advanceHorizontalMovementAndStopOnCollision(false);
                  if (var5 != 0) {
                    this.field_O = this.updateEnemyHorizontalMotion(false);
                  }
                } else {
                  this.field_O = this.updateEnemyHorizontalMotion(false);
                }
              }
              if (TriangleMesh.isTileIndexedEnemyType(this.type, -1)) {
                EnemyIndexAndChatSupport.indexEnemyAtTile(this, this.field_y, 8);
                if (this.field_O) {
                  this.markEntityDefeatedAndStop(false);
                  decompiledFrameRemainder10 = (var5 != 0);
                }
              }
              if ((decompiledFrameRemainder10) &&
                (decompiledFrameRemainder10 = (this.type == 0)) &&
                (decompiledFrameRemainder10 = !(!ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, 1 + (-this.field_w + this.field_z))))) {
                if ((!this.field_ib) &&
                  (decompiledFrameRemainder10 = (this.field_ab))) {
                  decompiledFrameRemainder10 = !(ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, -this.field_w + (this.field_z - 16)));
                }
                if (decompiledFrameRemainder10) {
                  this.field_L = 0;
                  ArchiveProvider.field_a = false;
                  this.resetPlayerAttackSequence(param0 - 20);
                  decompiledFrameRemainder10 = (var5 != 0);
                }
              }
            }
            if ((decompiledFrameRemainder10) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4)) {
              this.field_D = this.field_D + 1;
              decompiledFrameRemainder10 = !(this.field_D <= 50);
              if (decompiledFrameRemainder10) {
                AmbientSoundController.field_b = true;
                decompiledFrameRemainder10 = (var5 != 0);
              }
            }
            if ((decompiledFrameRemainder10) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5)) {
              this.field_D = this.field_D + 1;
              decompiledFrameRemainder10 = !(this.field_D <= 50);
              if (decompiledFrameRemainder10) {
                discarded$0 = this.overlapsExitTile((byte) 88, true);
                this.x = this.x + 32;
                if (this.x >= 64) {
                  this.x = this.x - 64;
                }
                this.field_e = 32 * this.x;
                var4 = 2048;
                this.field_D = 0;
                if (var4 <= this.field_e) {
                  this.field_e = this.field_e % var4;
                }
                this.field_L = 20;
                decompiledFrameRemainder10 = (var5 != 0);
              }
            }
            if ((decompiledFrameRemainder10) &&
              (decompiledFrameRemainder6)) {
              this.field_D = this.field_D + 1;
              if (!(50 >= this.field_D)) {
                TourAndOverlayState.field_e = true;
                this.field_L = 0;
                this.field_D = 0;
                AsyncUrlDownload.field_f = 100;
              }
              decompiledFrameRemainder10 = false;
            }
          }
          if ((decompiledFrameRemainder10) &&
            (decompiledFrameRemainder7)) {
            discarded$1 = this.moveVerticallyWithRockCollision(param0 - 102, -1);
            decompiledFrameRemainder10 = (var5 != 0);
          }
          if (decompiledFrameRemainder10) {
            if (!this.field_cb ||
              !this.field_q) {
              AccountAndRankingSupport.removeEnemyFromTileIndex((byte) -102, this, this.field_y);
              discarded$2 = this.moveVerticallyWithRockCollision(120, 1);
              discarded$3 = this.advanceDefeatedEntityHorizontalMotion(false);
              EnemyIndexAndChatSupport.indexEnemyAtTile(this, this.field_y, 8);
              decompiledFrameRemainder10 = (var5 != 0);
            }
            if (decompiledFrameRemainder10) {
              this.field_D = this.field_D + 1;
              if (32 <= this.field_D) {
                stackIn_166_0 = null;
                return (LevelEntity) (stackIn_166_0);
              }
            }
          }
          if (this.type == 6 &&
            BufferedSocket.field_p != null &&
            this.field_db > 0 &&
            BufferedSocket.field_p.field_z <= (-this.field_w + this.field_z)) {
            this.setAdjacentTowerPassageBlocked((byte) -74, true);
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3_ref), "qe.J(" + param0 + ',' + param1 + ')');
        }
    }

    private final void tryStartSecondBossAttack(int param0) {
        boolean discarded$0 = false;
        int stackIn_4_0 = 0;
        int stackIn_55_0 = 0;
        boolean stackIn_74_0 = false;
        boolean stackIn_84_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        try {
          var2_int = ArchiveLoadProgress.field_a[TowerAndBossState.field_e];
          stackIn_4_0 = (var2_int > ProxySocketConnector.field_o) ? 0 : 1;
          var3 = stackIn_4_0;
          var4 = TowerWallArtwork.isBossAttackState(-4275, this.field_L) ? 1 : 0;
          if (this.field_L != 8) {
            FullscreenFocusCanvas.field_a = true;
          }
          if (EnemyIndexAndChatSupport.field_d == 0) {
            var5 = this.findContainingHorizontalLane((byte) 109, false);
            var6 = this.getPlayerArenaLaneCode((byte) -74);
            var7 = StrongCacheEntry.matchesArenaLaneCode(-1, var6, var5, -1) ? 1 : 0;
            if (var3 == 0 &&
              var7 == 0) {
              return;
            }
          }
          var5Lifetime1 = this.findContainingVerticalLane(false, -1);
          var6Lifetime1 = BufferedSocket.field_p.findContainingVerticalLane(false, -1);
          if (var3 == 0 &&
            var4 == 0 &&
            var5Lifetime1 != var6Lifetime1) {
            return;
          }
          var7Lifetime1 = (this.field_I >> 1) + this.field_e;
          var8 = (BufferedSocket.field_p.field_I >> 1) + BufferedSocket.field_p.field_e;
          if (var3 == 0 &&
            var4 == 0 &&
            this.field_a >= 0 &&
            var8 < var7Lifetime1) {
            return;
          }
          if (var3 == 0 &&
            var4 == 0 &&
            this.field_a < 0 &&
            var7Lifetime1 < var8) {
            return;
          }
          if (var4 == 0) {
            this.field_D = 0;
            this.field_kb = 0;
            BufferedSocket.field_p.field_Y = false;
            this.field_L = 3;
          }
          stackIn_55_0 = (BufferedSocket.field_p.field_z <= this.field_z) ? 0 : 1;
          var9 = stackIn_55_0;
          if (var3 != 0 &&
            var9 != 0 &&
            EnemyIndexAndChatSupport.field_d == 1 &&
            0 >= LoginMethodPreference.field_f) {
            FullscreenFocusCanvas.field_a = false;
            this.field_kb = 0;
            LoginMethodPreference.field_f = 500;
            this.field_L = 8;
            this.field_D = 0;
            BufferedSocket.field_p.field_Y = false;
            var10 = TextFieldFrameRenderer.field_s[0][0] * 32;
            var11 = 32 * TextFieldFrameRenderer.field_s[0][1] + 32;
            var12 = var11 + var10 >> 1;
            if (var7Lifetime1 <= var12) {
              this.field_a = 1;
              stackIn_74_0 = !(AchievementStateRequest.field_j);
              AchievementStateRequest.field_j = stackIn_74_0;
              if ((TorChallenge.field_F) &&
                (var7Lifetime1 > var12)) {
                this.field_a = -1;
                stackIn_84_0 = !(AchievementStateRequest.field_j);
                AchievementStateRequest.field_j = stackIn_84_0;
              }
            } else {
              if (var7Lifetime1 > var12) {
                this.field_a = -1;
                stackIn_84_0 = !(AchievementStateRequest.field_j);
                AchievementStateRequest.field_j = stackIn_84_0;
              }
            }
          }
          if (param0 != 0) {
            discarded$0 = this.bossAttackBoundsOverlapPlayer(52);
          }
          this.advanceBossAttackSequence(false, -124);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.WB(" + param0 + ')');
        }
    }

    private final void applyPlayerHorizontalInput(int param0) {
        boolean discarded$0 = false;
        int stackIn_13_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_53_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        try {
          if (param0 != 12) {
            discarded$0 = this.moveVerticallyWithRockCollision(-114, -51);
          }
          var2_int = CommonInterfaceAssets.field_c;
          if (this.field_n &&
            !this.field_c &&
            !this.field_N) {
            stackIn_13_0 = 1;
          } else {
            stackIn_13_0 = 0;
          }
          var3 = stackIn_13_0;
          if (this.field_L == 0 &&
            var3 != 0 && (2 != var2_int ||
            this.type == 28)) {
            return;
          }
          if (this.field_L == 0 &&
            var3 != 0 &&
            var2_int == 2 &&
            !ArchiveProvider.field_a) {
            return;
          }
          if (this.field_Q != 0) {
            if (0 != this.field_L) {
              stackIn_44_0 = 1;
            } else {
              stackIn_44_0 = this.field_mb ? 1 : 0;
            }
            var4 = stackIn_44_0;
            if (this.field_L == 0 &&
              this.field_K < (this.field_Q * this.field_a)) {
              var4 = 0;
            }
            if (this.field_L == 0) {
              stackIn_53_0 = this.field_gb ? 1 : 0;
            } else {
              stackIn_53_0 = 0;
            }
            var5 = stackIn_53_0;
            var6 = this.moveHorizontallyWithCollision(var4 != 0, (byte) -127, var5 != 0) ? 1 : 0;
            if (var6 != 0) {
              this.field_Q = 0;
            }
          }
          if (this.field_c &&
            -this.field_K < this.field_Q &&
            !this.field_j) {
            this.field_Q = this.field_Q - this.field_C;
            if (!TorChallenge.field_F) {
              return;
            }
          }
          if (this.field_N &&
            this.field_Q < this.field_K &&
            !this.field_j) {
            this.field_Q = this.field_Q + this.field_C;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.HA(" + param0 + ')');
        }
    }

    private final boolean setCameraRelativeEntityColumn(byte param0, LevelEntity param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == param1) {
            return false;
          }
          param1.field_b = 0;
          var3_int = RichTextWidget.field_R / 32;
          if (param1.x < var3_int &&
            this.field_a > 0) {
            param1.field_b = 64;
          }
          if (param0 > -18) {
            this.spawnHomingProjectile(-61);
          }
          if (var3_int < param1.x &&
            this.field_a < 0) {
            param1.field_b = -64;
          }
          param1.field_b = param1.x - var3_int;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_25_0 = var3;
          stackIn_25_1 = new StringBuilder().append("qe.RC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    private final void enterDefeatStateIfHealthDepleted(byte param0) {
        RuntimeException decompiledCaughtException = null;
        LevelEntity var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        try {
          if (this.field_db <= 0 &&
            !this.field_Z && (6 != this.type ||
            this.variant != 0 &&
            2 != this.variant) && this.field_L != 13) {
            if (BufferedSocket.field_p == this) {
              if (GameKeyHandler.field_b) {
                PreviewAndSpriteDecodeState.field_b = true;
                if (ConfirmedEmailAvailabilityValidator.field_w != null) {
                  ConfirmedEmailAvailabilityValidator.field_w[0][0] = 0;
                }
                TowerAndBossState.field_d = 0;
                GameKeyHandler.field_b = false;
                TooltipAndWidgetTheme.field_a = 0;
                AchievementAndSavedProgressSupport.field_c = 0;
                ResourceArchive.field_b = 0;
              }
              if (SocketConnector.field_k > 0) {
                SocketConnector.field_k = SocketConnector.field_k - 1;
              }
            }
            this.field_D = 0;
            this.field_L = 13;
            if (this.field_nb) {
              this.field_nb = false;
              LevelProgressAndHelpState.field_a = LevelProgressAndHelpState.field_a + 1;
              var2 = new LevelEntity(this.x, this.y, 8 + this.variant, 0);
              AccountServiceResult.registerLevelEntity(0, var2);
              var2.field_B = this.field_B;
              var2.field_u = this.field_u;
              var2.field_L = 1;
              this.field_z = this.y * 64 + this.field_u * 64 / 256;
              var2.field_h = -10;
              this.field_e = 32 * this.field_B / 256 + this.x * 32;
              var2.field_Q = 0;
            }
            if (6 == this.type &&
              this.variant == 1) {
              this.setAdjacentTowerPassageBlocked((byte) -117, false);
            }
          }
          if (this.field_L == 13 ||
            this.field_O ||
            this.field_db <= 0) {
            this.field_W = this.field_W + 1;
          }
          if (this.field_W >= 200) {
            this.field_W = 0;
          }
          var2_int = 87 % ((param0 - 43) / 50);
          if (0 > this.field_W) {
            this.field_W = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.BC(" + param0 + ')');
        }
    }

    private final int findContainingVerticalLane(boolean param0, int param1) {
        int[][] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int stackIn_3_0 = 0;
        boolean stackIn_6_0 = false;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_5_0;
        RuntimeException var3_ref = null;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          var3 = MusicPatchPcmStream.field_n;
          var6 = this.field_z;
          var7 = var6 - this.field_w;
          var8 = 16;
          var11 = 0;
          if (param1 != -1) {
            stackIn_3_0 = 124;
            return stackIn_3_0;
          }
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (3 <= var11))) {
            var4 = var3[var11][0] * 64;
            var4 = var4 + var8;
            var5 = 64 * (1 + var3[var11][1]);
            var9 = -var4 + var5;
            var10 = -this.field_w + (var9 - 8);
            stackOut_5_0 = param0;
            stackIn_19_0 = stackOut_5_0 ? 1 : 0;
            stackIn_6_0 = stackOut_5_0;
            if (var12 == 0) {
              if (!stackIn_6_0) {
                var10 = 0;
              }
              if ((var4 + var10) <= var7 &&
                var5 >= var6) {
                stackIn_16_0 = var11;
                return stackIn_16_0;
              }
              var11++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_19_0 = -1;
          }
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3_ref), "qe.HC(" + param0 + ',' + param1 + ')');
        }
    }

    private final void moveSecondBossAlongLane(int param0) {
        boolean discarded$0 = false;
        boolean stackIn_10_0 = false;
        boolean stackIn_23_0 = false;
        int stackIn_29_0 = 0;
        boolean stackIn_40_0 = false;
        int stackIn_44_0 = 0;
        boolean stackIn_58_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var4Lifetime1;
        try {
          var4 = 0;
          var5 = this.isWithinTileRegion((byte) -50, TextFieldFrameRenderer.field_s) ? 1 : 0;
          if (var5 == 0) {
            if (!BufferedCacheFile.field_e) {
              stackIn_10_0 = !(BufferedCacheFile.field_e);
              BufferedCacheFile.field_e = stackIn_10_0;
            }
            this.field_Q = 0;
            EnemyIndexAndChatSupport.field_d = 2;
            this.field_h = 0;
            return;
          }
          var6 = this.findContainingVerticalLane(false, -1);
          if (var6 < 0) {
            EnemyIndexAndChatSupport.field_d = 2;
            this.field_Q = 0;
            this.field_h = 0;
            if (!BufferedCacheFile.field_e) {
              stackIn_23_0 = !(BufferedCacheFile.field_e);
              BufferedCacheFile.field_e = stackIn_23_0;
            }
            return;
          }
          this.field_a = this.getDirectionForLane(var6, -21);
          stackIn_29_0 = (this.field_a <= 0) ? 0 : 1;
          var7 = stackIn_29_0;
          var8 = this.getPlayerArenaLaneCode((byte) -74);
          var4Lifetime1 = StrongCacheEntry.matchesArenaLaneCode(-1, var8, var7, var6) ? 1 : 0;
          if (var4Lifetime1 != 0) {
            this.moveTowardLaneTopEdge((byte) 120, var6);
          }
          if (IntrusiveDeque.isArenaLaneAboveRow(var6, var7, var8, -22981)) {
            stackIn_40_0 = !(AchievementStateRequest.field_j);
            AchievementStateRequest.field_j = stackIn_40_0;
            this.field_a = -this.field_a;
            stackIn_44_0 = (0 >= this.field_a) ? 0 : 1;
            var7 = stackIn_44_0;
          }
          this.adjustHorizontalSpeedTowardLimit(-31487);
          var2_int = 0;
          var3 = 0;
          if (param0 != 29647) {
            this.variant = 96;
          }
          discarded$0 = this.moveHorizontallyWithCollision(var2_int != 0, (byte) -127, var3 != 0);
          var9 = this.findContainingHorizontalLane((byte) 109, var4Lifetime1 != 0);
          if (var7 == var9) {
            this.field_Q = 0;
            EnemyIndexAndChatSupport.field_d = 0;
            if (!BufferedCacheFile.field_e) {
              stackIn_58_0 = !(BufferedCacheFile.field_e);
              BufferedCacheFile.field_e = stackIn_58_0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.KA(" + param0 + ')');
        }
    }

    final void updatePlayerAnimationFrame(boolean param0, boolean param1) {
        int stackIn_261_0 = 0;
        int stackIn_273_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var5Lifetime1;
        int var6Lifetime1;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1) {
            return;
          }
          boolean decompiledFrameRemainder2 = true;
          if (this.field_L != 2 && (this.field_L != 0 ||
            !this.field_eb)) {
            if (this.field_L != 1) {
              if (this.field_L != 0 ||
                !ButtonSpriteRenderer.field_z) {
                if (this.field_L != 18) {
                  if (this.field_L != 19) {
                    if (this.field_L == 20) {
                      AccountNameAvailabilityValidator.field_r = 10;
                      decompiledFrameRemainder2 = (var7 != 0);
                    }
                    if (decompiledFrameRemainder2) {
                      if (this.field_L != 12 ||
                        this.field_Q <= 0 &&
                        this.field_g != 5) {
                        if (12 == this.field_L && (this.field_Q < 0 ||
                          this.field_g == 6)) {
                          AccountNameAvailabilityValidator.field_r = 6;
                          decompiledFrameRemainder2 = (var7 != 0);
                        }
                        if (decompiledFrameRemainder2) {
                          if (this.field_L != 0 ||
                            5 != this.field_g &&
                            this.field_g != 6) {
                            if (this.field_L != 9 && (this.field_L != 0 ||
                              !ValidationStatusIcon.field_P)) {
                              if (this.field_L != 0 ||
                                !this.field_j ||
                                this.field_Q == 0) {
                                if (this.field_L == 0 &&
                                  0 == this.field_Q) {
                                  AccountNameAvailabilityValidator.field_r = 0;
                                  decompiledFrameRemainder2 = (var7 != 0);
                                }
                                if (decompiledFrameRemainder2) {
                                  if (this.field_L != 0 ||
                                    0 == this.field_Q) {
                                    if (this.field_L != 3) {
                                      if (this.field_L == 4) {
                                        AccountNameAvailabilityValidator.field_r = 12;
                                        decompiledFrameRemainder2 = (var7 != 0);
                                      }
                                      if (decompiledFrameRemainder2) {
                                        if (this.field_L == 5) {
                                          AccountNameAvailabilityValidator.field_r = 13;
                                          decompiledFrameRemainder2 = (var7 != 0);
                                        }
                                        if (decompiledFrameRemainder2) {
                                          if (this.field_L != 6) {
                                            if (this.field_L != 7) {
                                              if (this.field_L == 10) {
                                                AccountNameAvailabilityValidator.field_r = 14;
                                                decompiledFrameRemainder2 = (var7 != 0);
                                              }
                                              if ((decompiledFrameRemainder2) &&
                                                (decompiledFrameRemainder2 = (this.field_L == 13))) {
                                                AccountNameAvailabilityValidator.field_r = 8;
                                                decompiledFrameRemainder2 = (var7 != 0);
                                              }
                                            }
                                            if (decompiledFrameRemainder2) {
                                              AccountNameAvailabilityValidator.field_r = 16;
                                              decompiledFrameRemainder2 = (var7 != 0);
                                            }
                                          }
                                          if (decompiledFrameRemainder2) {
                                            AccountNameAvailabilityValidator.field_r = 15;
                                            decompiledFrameRemainder2 = (var7 != 0);
                                          }
                                        }
                                      }
                                    }
                                    if (decompiledFrameRemainder2) {
                                      AccountNameAvailabilityValidator.field_r = 11;
                                      decompiledFrameRemainder2 = (var7 != 0);
                                    }
                                  }
                                  if (decompiledFrameRemainder2) {
                                    AccountNameAvailabilityValidator.field_r = 1;
                                    decompiledFrameRemainder2 = (var7 != 0);
                                  }
                                }
                              }
                              if (decompiledFrameRemainder2) {
                                AccountNameAvailabilityValidator.field_r = 4;
                                decompiledFrameRemainder2 = (var7 != 0);
                              }
                            }
                            if (decompiledFrameRemainder2) {
                              AccountNameAvailabilityValidator.field_r = 17;
                              decompiledFrameRemainder2 = (var7 != 0);
                            }
                          }
                          if (decompiledFrameRemainder2) {
                            AccountNameAvailabilityValidator.field_r = 7;
                            decompiledFrameRemainder2 = (var7 != 0);
                          }
                        }
                      }
                      if (decompiledFrameRemainder2) {
                        AccountNameAvailabilityValidator.field_r = 5;
                        decompiledFrameRemainder2 = (var7 != 0);
                      }
                    }
                  }
                  if (decompiledFrameRemainder2) {
                    AccountNameAvailabilityValidator.field_r = 9;
                    decompiledFrameRemainder2 = (var7 != 0);
                  }
                }
                if (decompiledFrameRemainder2) {
                  AccountNameAvailabilityValidator.field_r = 9;
                  if (var7 != 0) {
                    AccountNameAvailabilityValidator.field_r = 19;
                    AccountNameAvailabilityValidator.field_r = 2;
                    AccountNameAvailabilityValidator.field_r = 3;
                  }
                }
              } else {
                AccountNameAvailabilityValidator.field_r = 19;
                if (var7 != 0) {
                  AccountNameAvailabilityValidator.field_r = 2;
                  AccountNameAvailabilityValidator.field_r = 3;
                }
              }
            } else {
              AccountNameAvailabilityValidator.field_r = 2;
              if (var7 != 0) {
                AccountNameAvailabilityValidator.field_r = 3;
              }
            }
          } else {
            AccountNameAvailabilityValidator.field_r = 3;
          }
          var3_int = CommonInterfaceAssets.field_c;
          if (this.field_g != AccountNameAvailabilityValidator.field_r) {
            this.field_g = AccountNameAvailabilityValidator.field_r;
            this.field_p = AccountServiceResult.field_k;
          }
          boolean decompiledFrameRemainder1 = true;
          if (AccountNameAvailabilityValidator.field_r == 3) {
            if (this.field_L != 2) {
              if (this.field_v) {
                this.field_v = false;
                this.field_p = AccountServiceResult.field_k;
              }
              if ((AccountServiceResult.field_k - this.field_p) > PcmOutputWorker.field_k[AccountNameAvailabilityValidator.field_r][var3_int]) {
                this.field_eb = false;
              }
              ContentTransitionDialog.field_jb = 1;
              decompiledFrameRemainder1 = (var7 != 0);
            }
            if (decompiledFrameRemainder1) {
              ContentTransitionDialog.field_jb = 0;
              this.field_v = true;
              decompiledFrameRemainder1 = (var7 != 0);
            }
          }
          if (decompiledFrameRemainder1) {
            if (AccountNameAvailabilityValidator.field_r != 2) {
              if (!DisplayMode.isActionAnimationState((byte) 104, this.field_L) && (this.field_L != 0 ||
                AccountNameAvailabilityValidator.field_r != 17)) {
                ContentTransitionDialog.field_jb = (-this.field_p + AccountServiceResult.field_k) / PcmOutputWorker.field_k[AccountNameAvailabilityValidator.field_r][var3_int];
                if (ContentTransitionDialog.field_jb >= -1 + NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][var3_int] &&
                  !RankingQuery.field_i[AccountNameAvailabilityValidator.field_r][var3_int]) {
                  ContentTransitionDialog.field_jb = NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][var3_int] - 1;
                  if (var7 != 0) {
                    ContentTransitionDialog.field_jb = ContentTransitionDialog.field_jb % NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][var3_int];
                  }
                } else {
                  ContentTransitionDialog.field_jb = ContentTransitionDialog.field_jb % NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][var3_int];
                }
                decompiledFrameRemainder1 = (AccountNameAvailabilityValidator.field_r == 1);
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameRemainder1 = ((AccountServiceResult.field_k - this.field_p) % PcmOutputWorker.field_k[AccountNameAvailabilityValidator.field_r][var3_int] == 0)) &&
                  (decompiledFrameRemainder1 = !(!DisplayMode.field_e[var3_int][ContentTransitionDialog.field_jb]))) {
                  TowerSoundAndEffectState.playIndexedTowerSound(CommonInterfaceAssets.field_c, 3, -103);
                  decompiledFrameRemainder1 = (var7 != 0);
                }
              }
              if (decompiledFrameRemainder1) {
                ContentTransitionDialog.field_jb = this.field_kb;
                if (ContentTransitionDialog.field_jb >= (-1 + NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][var3_int])) {
                  ContentTransitionDialog.field_jb = -1 + NetworkArchiveRequest.field_x[AccountNameAvailabilityValidator.field_r][var3_int];
                }
                if ((AccountNameAvailabilityValidator.field_r == 17) &&
                  (0 == this.field_D) &&
                  (TowerAndMenuAssets.field_h[var3_int][ContentTransitionDialog.field_jb])) {
                  TowerSoundAndEffectState.playIndexedTowerSound(CommonInterfaceAssets.field_c, 4, -114);
                  if (var7 != 0) {
                    if (AccountServiceResult.field_k + (-this.field_p - PcmOutputWorker.field_k[AccountNameAvailabilityValidator.field_r][var3_int]) <= 0) {
                      ContentTransitionDialog.field_jb = 0;
                      ContentTransitionDialog.field_jb = 1;
                    } else {
                      ContentTransitionDialog.field_jb = 1;
                    }
                  }
                }
              }
            } else {
              if (AccountServiceResult.field_k + (-this.field_p - PcmOutputWorker.field_k[AccountNameAvailabilityValidator.field_r][var3_int]) <= 0) {
                ContentTransitionDialog.field_jb = 0;
                if (var7 != 0) {
                  ContentTransitionDialog.field_jb = 1;
                }
              } else {
                ContentTransitionDialog.field_jb = 1;
              }
            }
          }
          if (PreviewAndSpriteDecodeState.field_b) {
            boolean decompiledFrameCompleted0 = true;
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted1 = true;
            PreviewAndSpriteDecodeState.field_b = false;
            var4 = 4;
            if (null != ClientTimingAndPacketState.field_d) {
              var5 = 0;
              while (var5 < var4) {
                stackIn_261_0 = 0;
                if (var7 != 0) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
                var6 = stackIn_261_0;
                while (var6 < 4) {
                  ClientTimingAndPacketState.field_d[var5][var6] = 0;
                  var6++;
                }
                var5++;
              }
            }
            if ((decompiledFrameCompleted1) &&
              (decompiledFrameRemainder0 = (ConfirmedEmailAvailabilityValidator.field_w != null))) {
              stackIn_261_0 = 0;
            }
            if (decompiledFrameRemainder0) {
              var5Lifetime1 = stackIn_261_0;
              while (var4 > var5Lifetime1) {
                stackIn_273_0 = 0;
                if (var7 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                var6Lifetime1 = stackIn_273_0;
                while (var6Lifetime1 < 3) {
                  ConfirmedEmailAvailabilityValidator.field_w[var5Lifetime1][var6Lifetime1] = 0;
                  var6Lifetime1++;
                }
                var5Lifetime1++;
              }
            }
            if (decompiledFrameCompleted0) {
              RichTextLayout.field_t = -1;
              AchievementPopupEntry.field_m = 0;
              stackIn_273_0 = -1;
            }
            TourAndOverlayState.field_b = stackIn_273_0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.TA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void resetBossPhaseCounters(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != -1) {
            this.field_m = false;
          }
          DelayedGamePacket.field_r = false;
          ArchiveLoadRequirement.field_b = false;
          this.field_D = 0;
          AchievementStateRequest.field_n = 0;
          BufferedSocket.field_p.field_Y = false;
          TowerSceneRenderer.field_q = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.OD(" + param0 + ')');
        }
    }

    private final void updateEnemyMovementIntent(int param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != 359) {
            this.advanceHorizontalMovementAndStopOnCollision(false);
          }
          if (param1 == 1) {
            this.resetEntityFrameFlags(96);
            if (this.variant > 0) {
              this.field_D = this.field_D + 1;
            }
            if (this.field_a > 0) {
              this.field_N = true;
              if (var4 != 0) {
                this.field_c = true;
              }
            } else {
              this.field_c = true;
            }
            if (this.field_D <= 200) {
              return;
            }
            this.field_D = 0;
            this.field_ab = true;
            if (this.variant <= 1) {
              return;
            }
            this.faceTowardPlayer(true);
            this.field_k = true;
            if (var4 == 0) {
              return;
            }
          }
          if (2 == param1) {
            this.resetEntityFrameFlags(96);
            if (this.field_a <= 0) {
              this.field_c = true;
              if (var4 != 0) {
                this.field_N = true;
              }
            } else {
              this.field_N = true;
            }
            this.field_D = this.field_D + 1;
            if (0 == this.field_a) {
              this.field_a = 1;
            }
            if (this.field_S) {
              this.field_j = true;
              this.field_c = false;
              this.field_N = false;
            }
            if (this.field_D > 37) {
              this.field_S = false;
            }
            if (this.field_D <= 150 ||
              this.field_L != 0) {
              if (112 >= this.field_D) {
                return;
              }
              if (this.field_L != 0) {
                return;
              }
              this.field_N = false;
              this.field_j = true;
              this.field_c = false;
              if (this.variant <= 1) {
                return;
              }
              this.faceTowardPlayer(true);
              this.field_k = true;
              if (var4 == 0) {
                return;
              }
            }
            this.field_N = false;
            this.field_D = 0;
            this.field_c = false;
            this.field_ib = true;
            this.field_j = true;
            if (this.variant <= 1) {
              return;
            }
            this.faceTowardPlayer(true);
            this.field_k = true;
            if (var4 == 0) {
              return;
            }
          }
          if (param1 != 7) {
            if (22 == param1) {
              this.resetEntityFrameFlags(96);
              if (var4 == 0) {
                return;
              }
            }
            if (param1 == 3) {
              this.resetEntityFrameFlags(param0 ^ 263);
              if (this.field_a > 0) {
                this.field_N = true;
                if (var4 != 0) {
                  this.field_c = true;
                }
              } else {
                this.field_c = true;
              }
              if (this.field_T) {
                this.field_j = true;
                this.field_N = false;
                this.field_c = false;
              }
              if (this.field_T ||
                2 != this.variant ||
                !this.canTraverseAdjacentTowerSurface((byte) -25, this.field_a) &&
                !this.field_k) {
                if (this.variant > 0) {
                  this.field_D = this.field_D + 1;
                  if (this.field_D > 37) {
                    this.field_T = false;
                  }
                  if (this.field_D > 112 &&
                    BufferedSocket.field_p.y > this.y) {
                    if (this.variant > 1) {
                      this.faceTowardPlayer(true);
                    }
                    this.field_t = true;
                    this.field_j = true;
                  }
                }
                if (this.field_D > 150 &&
                  this.field_t) {
                  this.field_D = 0;
                  this.field_t = false;
                  this.field_ib = true;
                  if (var4 == 0) {
                    return;
                  }
                }
                if (this.field_D <= 150) {
                  return;
                }
                this.field_D = 0;
                if (var4 == 0) {
                  return;
                }
              }
              this.faceTowardPlayer(true);
              this.field_k = true;
              this.field_D = 0;
              if (var4 == 0) {
                return;
              }
            }
            if (param1 != 4) {
              if (param1 != 5) {
                if (param1 != 6) {
                  return;
                }
                if (this.field_db > 0) {
                  this.setAdjacentTowerPassageBlocked((byte) -30, false);
                }
                this.resetEntityFrameFlags(96);
                if (this.field_a <= 0) {
                  this.field_c = true;
                  if (var4 != 0) {
                    this.field_N = true;
                  }
                } else {
                  this.field_N = true;
                }
                if (2 != this.variant) {
                  return;
                }
                this.field_G = 0;
                if (var4 == 0) {
                  return;
                }
              }
              if (0 == this.variant) {
                this.field_Q = 0;
              }
              if (this.field_D <= 0) {
                if (BufferedSocket.field_p != null &&
                  this.overlapsPlayerInExpandedBounds(1023)) {
                  this.field_D = 1;
                }
                if (0 >= this.field_G) {
                  return;
                }
                this.field_D = 1;
                if (var4 == 0) {
                  return;
                }
              }
              if (2 == this.variant) {
                this.faceTowardPlayer(true);
                this.field_k = true;
              }
              this.field_fb = true;
              this.resetEntityFrameFlags(param0 ^ 263);
              if (0 >= this.field_a) {
                this.field_c = true;
                if (var4 == 0) {
                  return;
                }
              }
              this.field_N = true;
              if (var4 == 0) {
                return;
              }
            }
            this.resetEntityFrameFlags(96);
            if (this.variant > 0 &&
              this.field_L == 2) {
              this.faceTowardPlayer(true);
              this.field_k = true;
            }
            if (this.variant > 1) {
              this.field_D = this.field_D + 1;
            }
            if (this.field_D > 200) {
              this.field_D = 0;
              this.field_ab = true;
              this.faceTowardPlayer(true);
              this.field_k = true;
            }
            if (this.field_a > 0) {
              this.field_N = true;
              if (var4 == 0) {
                return;
              }
            }
            this.field_c = true;
            if (var4 == 0) {
              return;
            }
          }
          this.resetEntityFrameFlags(96);
          if (this.field_D > 0 &&
            this.field_L != 13) {
            this.field_D = this.field_D - 1;
          }
          this.field_Q = 64 * this.field_a;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.ID(" + param0 + ',' + param1 + ')');
        }
    }

    final void drawPlayerAnimationFrame(Sprite param0, int param1, int param2, int[] param3, int param4, int param5, int param6, int param7) {
        int stackIn_5_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_58_0 = 0;
        RuntimeException stackIn_379_0 = null;
        StringBuilder stackIn_379_1 = null;
        String stackIn_380_2 = null;
        StringBuilder stackIn_383_1 = null;
        String stackIn_384_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var12Lifetime1;
        int var24Lifetime1;
        int var12Lifetime1Lifetime1;
        var27 = TorChallenge.field_F ? 1 : 0;
        try {
          var9_int = CommonInterfaceAssets.field_c;
          stackIn_5_0 = (this.field_a >= 0) ? 0 : 1;
          var10 = stackIn_5_0;
          if (1 == param7 ||
            param7 == 2) {
            stackIn_15_0 = (param3[0] >= 0) ? 0 : 1;
            var10 = stackIn_15_0;
          }
          var11 = 0;
          var12 = 0;
          var13 = 0;
          var14 = AccountNameAvailabilityValidator.field_r;
          var15 = ContentTransitionDialog.field_jb;
          var16 = 7;
          if (param5 != -20861) {
            this.field_N = true;
          }
          var17 = 0;
          var18 = 1;
          if (NanoFrameTimer.field_l) {
            return;
          }
          if (param3 != null && (2 == param7 ||
            param7 == 1)) {
            if (param3.length >= 2) {
              var14 = param3[1];
            }
            if (4 <= param3.length) {
              var16 = param3[3];
            }
            if (param3.length >= 3) {
              var15 = param3[2];
            }
          }
          if (2 != var9_int &&
            PacketBuffer.field_o[var14][var9_int].length > var15 &&
            null != PacketBuffer.field_o[var14][var9_int][var15]) {
            if (PacketBuffer.field_o[var14][var9_int][var15].storedWidth <= 0 &&
              PacketBuffer.field_o[var14][var9_int][var15].storedHeight <= 0) {
              stackIn_58_0 = 0;
            } else {
              stackIn_58_0 = 1;
            }
            var17 = stackIn_58_0;
          }
          if (null == LoadingDialogAndSpriteEffects.field_c) {
            return;
          }
          if (0 > var14 ||
            !(LoadingDialogAndSpriteEffects.field_c.length > var14)) {
            var14 = 0;
          }
          if (LoadingDialogAndSpriteEffects.field_c.length != 0 &&
            null != LoadingDialogAndSpriteEffects.field_c[var14]) {
            if (var9_int < 0 ||
              !(LoadingDialogAndSpriteEffects.field_c[var14].length > var9_int)) {
              var9_int = 0;
            }
            if (LoadingDialogAndSpriteEffects.field_c[var14].length != 0 &&
              null != LoadingDialogAndSpriteEffects.field_c[var14][var9_int]) {
              if (var15 < 0 ||
                !(var15 < LoadingDialogAndSpriteEffects.field_c[var14][var9_int].length)) {
                var15 = 0;
              }
              if (LoadingDialogAndSpriteEffects.field_c[var14][var9_int].length != 0 &&
                null != LoadingDialogAndSpriteEffects.field_c[var14][var9_int]) {
                if (var10 != 0 &&
                  9 != var14 &&
                  10 != var14) {
                  ArchiveSourceManager.field_e.bindAsRenderTarget();
                  SoftwareRasterizer.clearRaster();
                  LoadingDialogAndSpriteEffects.field_c[var14][var9_int][var15].drawFlippedHorizontal(0, 0);
                  if (var17 != 0) {
                    ByteStorage.field_b.bindAsRenderTarget();
                    SoftwareRasterizer.clearRaster();
                    PacketBuffer.field_o[var14][var9_int][var15].drawFlippedHorizontal(0, 0);
                    if (param7 == 2) {
                      ArchiveSourceManager.field_e.bindAsRenderTarget();
                      SpriteRasterEffects.drawAdditiveWithShiftIntensity(0, 0, 0, var16, 0, ByteStorage.field_b);
                    }
                  }
                  SectorCacheStore.field_f.bindAsTarget(param5 ^ 20762);
                }
                param1 -= 32;
                var19 = 160;
                var20 = 160;
                if (param7 == 1 ||
                  2 == param7) {
                  var13 = MusicPatchNode.field_n[2];
                  var11 = MusicPatchNode.field_n[0];
                }
                param4 = -(-this.field_I + var20 >> 1);
                if (var14 != 9 &&
                  var14 != 10) {
                  if (0 >= this.field_G &&
                    !TourAndOverlayState.field_e ||
                    (2 == param7 ||
                    param7 == 1)) {
                    if (null != param0 ||
                      param7 != 2 ||
                      var10 == 0) {
                      if (null == param0 &&
                        2 == param7) {
                        SpriteRasterEffects.drawAdditiveWithShiftIntensity(var11, var13, 0, var16, 0, LoadingDialogAndSpriteEffects.field_c[var14][var9_int][var15]);
                        if (var17 != 0) {
                          SpriteRasterEffects.drawAdditiveWithShiftIntensity(var11, var13, 0, var16, 0, PacketBuffer.field_o[var14][var9_int][var15]);
                        }
                        if (var9_int != 2) {
                          return;
                        }
                        this.drawThirdCharacterAttackEffect(var13, DualLinkNodeHashTable.field_g, -72, false, var11, RichTextWidget.field_R);
                        if (var27 == 0) {
                          return;
                        }
                      }
                      if (null == param0 ||
                        1 != param7 ||
                        var10 == 0) {
                        if (param0 == null ||
                          1 != param7) {
                          if (param0 != null &&
                            var10 != 0) {
                            param0.bindAsRenderTarget();
                            SoftwareRasterizer.clearRaster();
                            ArchiveSourceManager.field_e.drawScaled(var11, param1, var20, var19);
                            if (var17 != 0) {
                              SpriteRasterEffects.drawAdditiveWithShiftIntensity(param6 + param4, param1, 0, var16, 0, ByteStorage.field_b);
                            }
                            if (var9_int != 2) {
                              return;
                            }
                            this.drawThirdCharacterAttackEffect(param1, DualLinkNodeHashTable.field_g, -118, true, param6 + param4, RichTextWidget.field_R);
                            if (var27 == 0) {
                              return;
                            }
                          }
                          if (var10 != 0) {
                            var11 = param6 + param4;
                            var12Lifetime1 = var11 + var20;
                            if ((this.field_l > 0 ||
                              !(0 < SocketConnector.field_k)) && DefaultTextWidgetRenderer.field_o != 3) {
                              if (var11 > 320 &&
                                ModalDialogHost.field_L[0] >= var11) {
                                var18 = 0;
                              }
                              if (var12Lifetime1 < 320 &&
                                ModalDialogHost.field_L[1] <= var12Lifetime1) {
                                var18 = 0;
                              }
                            }
                            if (var18 != 0) {
                              ArchiveSourceManager.field_e.drawScaled(param4 + param6, param1, var20, var19);
                            }
                            if (this.field_l > 0 ||
                              !(SocketConnector.field_k > 0)) {
                              ModalDialogHost.field_L[0] = var11;
                              ModalDialogHost.field_L[1] = var12Lifetime1;
                            }
                            if (var17 != 0) {
                              SpriteRasterEffects.drawAdditiveWithShiftIntensity(param4 + param6, param1, 0, var16, 0, ByteStorage.field_b);
                            }
                            if (var9_int != 2) {
                              return;
                            }
                            this.drawThirdCharacterAttackEffect(param1, DualLinkNodeHashTable.field_g, -126, true, param6 + param4, RichTextWidget.field_R);
                            if (var27 == 0) {
                              return;
                            }
                          }
                          if (param0 == null) {
                            var11 = param4 + param6;
                            var12Lifetime1 = var11 + var20;
                            if ((this.field_l > 0 ||
                              !(SocketConnector.field_k > 0)) && DefaultTextWidgetRenderer.field_o != 3) {
                              if (var11 > 320 &&
                                ModalDialogHost.field_L[0] >= var11) {
                                var18 = 0;
                              }
                              if (var12Lifetime1 < 320 &&
                                var12Lifetime1 >= ModalDialogHost.field_L[1]) {
                                var18 = 0;
                              }
                            }
                            if (var18 != 0) {
                              LoadingDialogAndSpriteEffects.field_c[var14][var9_int][var15].drawScaled(param6 + param4, param1, var20, var19);
                            }
                            if (0 < this.field_l ||
                              !(SocketConnector.field_k > 0)) {
                              ModalDialogHost.field_L[1] = var12Lifetime1;
                              ModalDialogHost.field_L[0] = var11;
                            }
                            if (var17 != 0) {
                              SpriteRasterEffects.drawAdditiveWithShiftIntensity(param4 + param6, param1, 0, var16, 0, PacketBuffer.field_o[var14][var9_int][var15]);
                            }
                            if (var9_int != 2) {
                              return;
                            }
                            this.drawThirdCharacterAttackEffect(param1, DualLinkNodeHashTable.field_g, -85, true, param4 + param6, RichTextWidget.field_R);
                            if (var27 == 0) {
                              return;
                            }
                          }
                          param0.bindAsRenderTarget();
                          SoftwareRasterizer.clearRaster();
                          LoadingDialogAndSpriteEffects.field_c[var14][var9_int][var15].drawScaled(param4 + param6, param1, var20, var19);
                          if (var17 != 0) {
                            SpriteRasterEffects.drawAdditiveWithShiftIntensity(param4 + param6, param1, 0, var16, 0, PacketBuffer.field_o[var14][var9_int][var15]);
                          }
                          if (var9_int != 2) {
                            return;
                          }
                          this.drawThirdCharacterAttackEffect(param1, DualLinkNodeHashTable.field_g, param5 ^ 20793, true, param4 + param6, RichTextWidget.field_R);
                          if (var27 == 0) {
                            return;
                          }
                        }
                        param0.bindAsRenderTarget();
                        SoftwareRasterizer.clearRaster();
                        LoadingDialogAndSpriteEffects.field_c[var14][var9_int][var15].drawMask(var11, var13, var16);
                        if (var27 == 0) {
                          return;
                        }
                      }
                      param0.bindAsRenderTarget();
                      SoftwareRasterizer.clearRaster();
                      ArchiveSourceManager.field_e.drawMask(var11, var13, param3[3]);
                      if (var27 == 0) {
                        return;
                      }
                    }
                    SpriteRasterEffects.drawAdditiveWithShiftIntensity(var11, var13, 0, var16, 0, ArchiveSourceManager.field_e);
                    if (var27 == 0) {
                      return;
                    }
                  }
                  var21 = this.field_G;
                  if (TourAndOverlayState.field_e) {
                    var21 = AsyncUrlDownload.field_f;
                  }
                  var22 = 50;
                  if (TourAndOverlayState.field_e) {
                    var22 = 200;
                  }
                  var23 = var22 >> 1;
                  var24 = 0;
                  var25 = 96;
                  if (TourAndOverlayState.field_e) {
                    var25 = 32;
                  }
                  if (var22 < var21) {
                    var21 = var22;
                  }
                  if (!TourAndOverlayState.field_e) {
                    if (var21 <= var23) {
                      var24Lifetime1 = var25 + (-var21 + var23) * (256 - var25) / var23;
                      if (var27 != 0) {
                        var24Lifetime1 = (var21 - var22) * (256 - var25) / var23 + 256;
                        var24Lifetime1 = var25 + (-var21 + var22) * (256 - var25) / var22;
                      }
                    } else {
                      var24Lifetime1 = (var21 - var22) * (256 - var25) / var23 + 256;
                      if (var27 != 0) {
                        var24Lifetime1 = var25 + (-var21 + var22) * (256 - var25) / var22;
                      }
                    }
                  } else {
                    var24Lifetime1 = var25 + (-var21 + var22) * (256 - var25) / var22;
                  }
                  var26 = 16711680;
                  if (TourAndOverlayState.field_e) {
                    var26 = 16777215;
                  }
                  SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
                  SpriteLoader.field_e.bindAsRenderTarget();
                  SoftwareRasterizer.clearRaster();
                  if (var10 == 0) {
                    LoadingDialogAndSpriteEffects.field_c[var14][var9_int][var15].drawScaled(0, 0, var20, var19);
                  }
                  if (var10 != 0 ||
                    var27 != 0) {
                    ArchiveSourceManager.field_e.drawScaled(0, 0, var20, var19);
                  }
                  SectorCacheStore.field_f.bindAsTarget(-72);
                  var11 = param6 + param4;
                  SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                  var12Lifetime1Lifetime1 = var11 + var20;
                  if ((this.field_l > 0 ||
                    !(SocketConnector.field_k > 0)) && (this.field_l > 0 ||
                    !(SocketConnector.field_k > 0))) {
                    if (var11 > 320 &&
                      ModalDialogHost.field_L[0] >= var11) {
                      var18 = 0;
                    }
                    if (var12Lifetime1Lifetime1 < 320 &&
                      ModalDialogHost.field_L[1] <= var12Lifetime1Lifetime1) {
                      var18 = 0;
                    }
                  }
                  if (var18 != 0) {
                    SpriteLoader.field_e.drawBlendedTowardColor(param6 + param4, param1, var24Lifetime1, var26);
                  }
                  if (this.field_l > 0 ||
                    !(SocketConnector.field_k > 0)) {
                    ModalDialogHost.field_L[1] = var12Lifetime1Lifetime1;
                    ModalDialogHost.field_L[0] = var11;
                  }
                  if (var27 == 0) {
                    return;
                  }
                }
                if (50 <= this.field_D) {
                  var16 = 0;
                  if (var27 != 0) {
                    if (this.field_D < 0) {
                      var16 = 255;
                      var16 = (12750 - 255 * this.field_D) / 50;
                    } else {
                      var16 = (12750 - 255 * this.field_D) / 50;
                    }
                  }
                } else {
                  if (this.field_D < 0) {
                    var16 = 255;
                    if (var27 != 0) {
                      var16 = (12750 - 255 * this.field_D) / 50;
                    }
                  } else {
                    var16 = (12750 - 255 * this.field_D) / 50;
                  }
                }
                if (var14 == 10) {
                  var16 = 255 - var16;
                }
                LoadingDialogAndSpriteEffects.field_c[var14][var9_int][var15].drawTransparentWithOpacity(param4 + param6, param1, var16);
                return;
              }
              return;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_379_0 = var9;
          stackIn_379_1 = new StringBuilder().append("qe.VC(");
          if (param0 == null) {
            stackIn_380_2 = "null";
          } else {
            stackIn_380_2 = "{...}";
          }
          stackIn_383_1 = ((StringBuilder) (Object) stackIn_379_1).append(stackIn_380_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_384_2 = "null";
          } else {
            stackIn_384_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_379_0), ((StringBuilder) (Object) stackIn_383_1).append(stackIn_384_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    private final void configureBossMovementCollision(boolean param0) {
        try {
          this.field_fb = true;
          this.field_gb = true;
          this.field_jb = false;
          this.field_mb = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qe.DD(" + param0 + ')');
        }
    }

    private final int findContainingHorizontalLane(byte param0, boolean param1) {
        int[][] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        boolean stackIn_7_0 = false;
        int stackIn_24_0 = 0;
        int stackIn_27_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_6_0;
        RuntimeException var3_ref = null;
        int var6 = 0;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != 109) {
            this.markEntityDefeatedAndStop(false);
          }
          var3 = SocketConnector.field_c;
          var7 = this.field_e;
          var8 = var7 + this.field_I;
          var9 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var9 >= 2))) {
            var4 = 32 * var3[var9][0];
            var5 = 32 * var3[var9][1] + 32;
            stackOut_6_0 = param1;
            stackIn_27_0 = stackOut_6_0 ? 1 : 0;
            stackIn_7_0 = stackOut_6_0;
            if (var10 == 0) {
              if (stackIn_7_0) {
                var6 = -var4 + var5;
                if (0 == var9) {
                  var5 = var5 - (-8 - this.field_I + var6);
                }
                if (var9 == 1) {
                  var4 = var4 + (var6 + (-this.field_I - 8));
                }
              }
              if (var4 <= var7 &&
                var8 <= var5) {
                stackIn_24_0 = var9;
                return stackIn_24_0;
              }
              var9++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_27_0 = -1;
          }
          return stackIn_27_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3_ref), "qe.DC(" + param0 + ',' + param1 + ')');
        }
    }

    private final void tickFirstBoss(int param0) {
        int stackIn_5_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_187_0 = 0;
        int stackIn_212_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int[][] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var7Lifetime1;
        int var7Lifetime2;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        var18 = TorChallenge.field_F ? 1 : 0;
        try {
          var2 = ProxyAuthenticationRequiredException.field_d;
          var3 = ImageProducerRasterBuffer.field_q;
          var8 = ResizableModalDialog.field_S[TowerAndBossState.field_e];
          var9 = ArchiveLoadProgress.field_a[TowerAndBossState.field_e];
          stackIn_5_0 = (var9 > ProxySocketConnector.field_o) ? 0 : 1;
          var10 = stackIn_5_0;
          this.enterDefeatStateIfHealthDepleted((byte) 104);
          if (this.field_L == 13) {
            this.advanceDefeatedBossMotion(87);
            return;
          }
          if (this.field_G > 0) {
            this.field_G = this.field_G - 1;
            if (!this.isUnsupportedDuringGroundMovement(-89) &&
              !TowerSoundAndEffectState.field_b) {
              this.field_ib = false;
              this.field_L = 0;
              var11 = -this.field_e + BufferedSocket.field_p.field_e;
              stackIn_23_0 = (var11 < 0) ? -1 : 1;
              var12 = stackIn_23_0;
              if (var12 * var11 > 1024) {
                var11 = -(var11 * var12) + 2048;
                var12 = -var12;
              }
              this.field_h = -this.field_M;
              TowerSoundAndEffectState.field_b = true;
              this.field_Q = this.field_K * -var12;
              EnemyIndexAndChatSupport.field_d = 3;
            }
          }
          if (EnemyIndexAndChatSupport.field_d == 0) {
            this.field_ib = false;
            this.configureBossMovementCollision(true);
            if (this.hasBossReachedDamageThreshold((byte) 58)) {
              this.startOrAdvanceFirstBossAttack(-30719);
            }
            if (this.field_a == 0) {
              this.field_a = 1;
            }
            var4 = 1;
            var5 = 0;
            this.accelerateInFacingDirection(this.field_a, 85);
            var6 = this.moveHorizontallyWithCollision(var4 != 0, (byte) -127, var5 != 0) ? 1 : 0;
            if (var6 != 0) {
              this.field_a = -this.field_a;
              this.field_Q = 0;
            }
            if (this.isUnsupportedDuringGroundMovement(-119)) {
              EnemyIndexAndChatSupport.field_d = 1;
            }
            return;
          }
          if (EnemyIndexAndChatSupport.field_d == 1) {
            this.configureBossMovementCollision(true);
            this.field_L = 2;
            this.field_ib = false;
            var7 = 0;
            this.applyGravityAndResolveVerticalCollision(true, var7 != 0);
            if (this.field_L == 0) {
              this.field_ib = false;
              EnemyIndexAndChatSupport.field_d = 2;
              EnemyIndexAndChatSupport.field_d = TextLayout.getBossPhaseAtRow((byte) 84, this.y);
              if (EnemyIndexAndChatSupport.field_d < 0) {
                EnemyIndexAndChatSupport.field_d = 0;
              }
            }
            return;
          }
          if (EnemyIndexAndChatSupport.field_d == 2) {
            this.configureBossMovementCollision(true);
            this.field_mb = false;
            EnemyIndexAndChatSupport.field_d = TextLayout.getBossPhaseAtRow((byte) 84, this.y);
            if (EnemyIndexAndChatSupport.field_d < 0) {
              EnemyIndexAndChatSupport.field_d = 0;
            }
            if (this.isUnsupportedDuringGroundMovement(80)) {
              EnemyIndexAndChatSupport.field_d = 1;
            }
            var4Lifetime1 = 0;
            this.accelerateInFacingDirection(this.field_a, 76);
            var5Lifetime1 = 0;
            var6Lifetime1 = this.moveHorizontallyWithCollision(var4Lifetime1 != 0, (byte) -127, var5Lifetime1 != 0) ? 1 : 0;
            if (var6Lifetime1 != 0) {
              EnemyIndexAndChatSupport.field_d = 3;
              this.field_h = -this.field_M;
              this.field_Q = 0;
            }
            var11Lifetime1 = TextLayout.getBossPhaseAtRow((byte) 84, BufferedSocket.field_p.y);
            if (this.hasBossReachedDamageThreshold((byte) 112) ||
              var11Lifetime1 < 0 ||
              var11Lifetime1 == 2) {
              this.startOrAdvanceFirstBossAttack(-30719);
            }
            if (2 != EnemyIndexAndChatSupport.field_d) {
              this.resetBossPhaseCounters((byte) -1);
            }
            return;
          }
          if (3 == EnemyIndexAndChatSupport.field_d) {
            this.configureBossMovementCollision(true);
            this.field_ib = false;
            if (!TowerSoundAndEffectState.field_b) {
              this.accelerateInFacingDirection(this.field_a, param0 ^ 24905);
            }
            var7Lifetime1 = 0;
            this.field_L = 2;
            this.applyGravityAndResolveVerticalCollision(true, var7Lifetime1 != 0);
            if (0 == this.field_L) {
              TowerSoundAndEffectState.field_b = false;
              this.field_ib = false;
              EnemyIndexAndChatSupport.field_d = 4;
              EnemyIndexAndChatSupport.field_d = TextLayout.getBossPhaseAtRow((byte) 84, this.y);
              if (0 > EnemyIndexAndChatSupport.field_d) {
                EnemyIndexAndChatSupport.field_d = 0;
              }
            }
            var4Lifetime2 = 1;
            var5Lifetime2 = 0;
            var6Lifetime2 = this.moveHorizontallyWithCollision(var4Lifetime2 != 0, (byte) -127, var5Lifetime2 != 0) ? 1 : 0;
            if (var6Lifetime2 != 0 &&
              !TowerSoundAndEffectState.field_b) {
              this.field_Q = 0;
            }
            return;
          }
          if (EnemyIndexAndChatSupport.field_d != 4) {
            if (param0 != 24888) {
              this.updatePlayerFacingAndComboTimer(123);
            }
            if (EnemyIndexAndChatSupport.field_d == 5) {
              this.configureBossMovementCollision(true);
              var5Lifetime3 = 0;
              var4Lifetime3 = 1;
              this.accelerateInFacingDirection(this.field_a, param0 - 24809);
              var6Lifetime3 = this.moveHorizontallyWithCollision(var4Lifetime3 != 0, (byte) -127, var5Lifetime3 != 0) ? 1 : 0;
              if (var6Lifetime3 != 0 &&
                var10 == 0) {
                EnemyIndexAndChatSupport.field_d = 1;
                this.field_Q = 0;
                WhirlpoolHasher.field_e = 0;
                this.resetBossPhaseCounters((byte) -1);
                return;
              }
              this.field_L = 2;
              var7Lifetime2 = 0;
              this.applyGravityAndResolveVerticalCollision(true, var7Lifetime2 != 0);
              if (this.field_L == 0) {
                var11Lifetime2 = this.findOverlappingHorizontalBand(-26698);
                if (var11Lifetime2 < 0) {
                  EnemyIndexAndChatSupport.field_d = TextLayout.getBossPhaseAtRow((byte) 84, this.y);
                  if (EnemyIndexAndChatSupport.field_d < 0) {
                    EnemyIndexAndChatSupport.field_d = 0;
                  }
                  this.resetBossPhaseCounters((byte) -1);
                  this.field_ib = false;
                  return;
                }
                EnemyIndexAndChatSupport.field_d = 4;
                this.field_ib = false;
                if (var10 != 0 &&
                  this.isOnSameSideOfBoundaryAsPlayer(-16517) &&
                  this.isAtOrBelowPlayer(32)) {
                  this.field_h = -this.field_M;
                  EnemyIndexAndChatSupport.field_d = 5;
                  this.field_Q = this.field_K * this.field_a;
                  this.resetBossPhaseCounters((byte) -1);
                  this.field_kb = 0;
                }
                return;
              }
              this.field_L = 10;
              this.advanceBossAttackSequence(false, param0 - 24805);
            }
            return;
          }
          this.configureBossMovementCollision(true);
          this.field_mb = false;
          if (this.isUnsupportedDuringGroundMovement(param0 - 24849)) {
            EnemyIndexAndChatSupport.field_d = 1;
            this.resetBossPhaseCounters((byte) -1);
            WhirlpoolHasher.field_e = 0;
            return;
          }
          EnemyIndexAndChatSupport.field_d = TextLayout.getBossPhaseAtRow((byte) 84, this.y);
          if (EnemyIndexAndChatSupport.field_d < 0) {
            EnemyIndexAndChatSupport.field_d = 0;
          }
          if (EnemyIndexAndChatSupport.field_d != 4) {
            WhirlpoolHasher.field_e = 0;
            this.resetBossPhaseCounters((byte) -1);
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          this.accelerateInFacingDirection(this.field_a, 98);
          var5Lifetime4 = 0;
          var4Lifetime4 = 0;
          var6Lifetime4 = this.moveHorizontallyWithCollision(var4Lifetime4 != 0, (byte) -127, var5Lifetime4 != 0) ? 1 : 0;
          if (var6Lifetime4 != 0) {
            var11Lifetime3 = this.findOverlappingHorizontalBand(param0 - 51586);
            if (var11Lifetime3 < 0) {
              if (this.isUnsupportedDuringGroundMovement(param0 ^ 24873)) {
                WhirlpoolHasher.field_e = 0;
                EnemyIndexAndChatSupport.field_d = 1;
                if (EnemyIndexAndChatSupport.field_d != 4) {
                  this.resetBossPhaseCounters((byte) -1);
                }
                return;
              }
              EnemyIndexAndChatSupport.field_d = TextLayout.getBossPhaseAtRow((byte) 84, this.y);
              if (0 > EnemyIndexAndChatSupport.field_d) {
                EnemyIndexAndChatSupport.field_d = 0;
              }
              if (EnemyIndexAndChatSupport.field_d != 4) {
                this.resetBossPhaseCounters((byte) -1);
              }
              return;
            }
            var12Lifetime1 = 32 * var3[var11Lifetime3][0];
            var13 = var3[var11Lifetime3][1] * 32;
            var14 = var13 + var12Lifetime1 >> 1;
            var15 = (this.field_I >> 1) + this.field_e;
            if ((var11Lifetime3 != 0 ||
              var15 > var14) && (var11Lifetime3 != 1 ||
              var15 < var14)) {
              if ((var11Lifetime3 != 0 ||
                var14 > var15) &&
                (decompiledFrameRemainder0 = (var11Lifetime3 == 1))) {
                decompiledFrameRemainder0 = !(var15 > var14);
              }
              if (decompiledFrameRemainder0) {
                stackIn_187_0 = (2 <= WhirlpoolHasher.field_e) ? 0 : 1;
                var16 = stackIn_187_0;
                if (var16 == 0 &&
                  var10 != 0) {
                  var17 = var2[0];
                  if (BufferedSocket.field_p.y == var17 &&
                    var8 > BufferedSocket.field_p.x &&
                    var11Lifetime3 == 0 ||
                    !(BufferedSocket.field_p.x <= var8) &&
                    1 == var11Lifetime3) {
                    stackIn_212_0 = (var16 != 0) ? 0 : 1;
                    var16 = stackIn_212_0;
                  }
                }
                if (var16 != 0) {
                  this.field_h = this.field_h - this.field_M;
                  EnemyIndexAndChatSupport.field_d = 5;
                  this.field_Q = this.field_a * this.field_K;
                  WhirlpoolHasher.field_e = WhirlpoolHasher.field_e + 1;
                  this.field_kb = 0;
                }
                if (EnemyIndexAndChatSupport.field_d != 4) {
                  this.resetBossPhaseCounters((byte) -1);
                }
                return;
              }
            }
            if (decompiledFrameRemainder0) {
              if (var10 == 0) {
                this.field_a = -this.field_a;
                this.field_Q = 0;
              }
              if (var10 != 0 ||
                var18 != 0) {
                boolean decompiledSharedTail0 = (this.isOnSameSideOfBoundaryAsPlayer(-16517) &&
                  this.isAtOrBelowPlayer(param0 - 24856));
                if (!decompiledSharedTail0) {
                  EnemyIndexAndChatSupport.field_d = 3;
                  decompiledSharedTail0 = (var18 != 0);
                }
                if (decompiledSharedTail0) {
                  this.field_Q = this.field_a * this.field_K;
                  EnemyIndexAndChatSupport.field_d = 5;
                  this.field_kb = 0;
                }
                this.field_h = this.field_h - this.field_M;
              }
              if (EnemyIndexAndChatSupport.field_d != 4) {
                this.resetBossPhaseCounters((byte) -1);
              }
              return;
            }
          }
          if (this.isOnSameSideOfBoundaryAsPlayer(-16517)) {
            this.startOrAdvanceFirstBossAttack(-30719);
          }
          if (EnemyIndexAndChatSupport.field_d != 4) {
            this.resetBossPhaseCounters((byte) -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.AA(" + param0 + ')');
        }
    }

    private final void recoverSecondBossMotionAfterHit(boolean param0) {
        int discarded$0 = 0;
        boolean stackIn_9_1 = false;
        boolean stackIn_65_0 = false;
        boolean stackIn_76_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var2_intLifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          if (1 == TowerAndBossState.field_e) {
            var2_int = this.findContainingHorizontalLane((byte) 109, false);
            discarded$0 = this.findContainingVerticalLane(false, -1);
            var3 = -1;
            var4 = this.isCenterAtOrAboveRegionMidpoint(1) ? 1 : 0;
            var5 = 0;
            if (var2_int >= 0) {
              stackIn_9_1 = !(param0);
              var3 = this.selectSecondBossTargetVerticalLane(stackIn_9_1, var2_int);
            }
            boolean decompiledFrameRemainder0 = true;
            if (this.field_Q >= 0 &&
              (-this.field_C + this.field_K) > this.field_Q) {
              this.field_Q = this.field_Q + this.field_C;
              decompiledFrameRemainder0 = (var6 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (this.field_Q < 0 ||
                (this.field_K - this.field_C) >= this.field_Q ||
                this.field_Q >= this.field_K) {
                if (this.field_Q < 0 &&
                  -this.field_Q < (-this.field_C + this.field_K)) {
                  this.field_Q = this.field_Q - this.field_C;
                  if ((var6 != 0) &&
                    (this.field_Q < 0 &&
                    -this.field_C + this.field_K < -this.field_Q &&
                    -this.field_Q < this.field_K)) {
                    this.field_Q = this.field_Q - 1;
                    this.field_Q = this.field_Q + 1;
                  }
                } else {
                  if (this.field_Q < 0 &&
                    -this.field_C + this.field_K < -this.field_Q &&
                    -this.field_Q < this.field_K) {
                    this.field_Q = this.field_Q - 1;
                    if (var6 != 0) {
                      this.field_Q = this.field_Q + 1;
                    }
                  }
                }
              } else {
                this.field_Q = this.field_Q + 1;
              }
            }
            if (var3 >= 0) {
              var5 = (var4 != 0) && (var6 == 0) ? (1) : (-1);
              if (0 < var5 &&
                2 != var3) {
                stackIn_65_0 = !(AchievementStateRequest.field_j);
                AchievementStateRequest.field_j = stackIn_65_0;
              }
              if (var5 < 0 &&
                var3 != 0) {
                stackIn_76_0 = !(AchievementStateRequest.field_j);
                AchievementStateRequest.field_j = stackIn_76_0;
              }
            }
            if ((var5 * this.field_h) < (-this.field_C + this.field_M)) {
              this.field_h = this.field_h + var5 * this.field_C;
              if (var6 != 0 && (this.field_M - this.field_C < var5 * this.field_h &&
                this.field_M > (var5 * this.field_h))) {
                this.field_h = this.field_h + var5 * 2;
              }
            } else {
              if (this.field_M - this.field_C < var5 * this.field_h &&
                this.field_M > (var5 * this.field_h)) {
                this.field_h = this.field_h + var5 * 2;
              }
            }
          }
          var2_intLifetime1 = 0;
          var3Lifetime1 = 0;
          if (TowerAndBossState.field_e == 2) {
            this.field_mb = true;
            var3Lifetime1 = 1;
          }
          var4Lifetime1 = this.moveHorizontallyWithCollision(var2_intLifetime1 != 0, (byte) -127, var3Lifetime1 != 0) ? 1 : 0;
          if (var4Lifetime1 != 0) {
            this.field_Q = 0;
          }
          var5Lifetime1 = param0 ? 1 : 0;
          this.applyGravityAndResolveVerticalCollision(true, var5Lifetime1 != 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.NC(" + param0 + ')');
        }
    }

    private final int selectSecondBossVerticalDirection(int param0, int param1) {
        LevelEntity discarded$0 = null;
        int stackIn_10_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_27_0 = 0;
        int stackIn_33_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_49_0 = 0;
        int stackIn_51_0 = 0;
        int stackIn_53_0 = 0;
        int stackIn_58_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_66_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int[][] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var3_intLifetime3;
        int var3_intLifetime4;
        int var3_intLifetime5;
        int var9Lifetime1;
        int var11Lifetime1;
        int var3_intLifetime1Lifetime1;
        int var3_intLifetime1Lifetime2;
        int var3_intLifetime1Lifetime3;
        int var3_intLifetime3Lifetime1;
        try {
          var3_int = 1;
          var4 = TextFieldFrameRenderer.field_s[1];
          var5 = 16;
          var6 = var4[0] * 64 + var5;
          var7 = 64 + 64 * var4[1];
          var8 = var6 + var7 >> 1;
          var10 = MusicPatchPcmStream.field_n;
          var12 = this.field_z;
          var13 = var10[0][1] * 64 + 64;
          if (param0 != -16452) {
            discarded$0 = this.tickHomingProjectile(-125);
          }
          var14 = BufferedSocket.field_p.field_z;
          var15 = -this.field_w + var14;
          var16 = var15 + var14 >> 1;
          if (param1 == 0) {
            if (var13 > var12) {
              var3_intLifetime1 = 1;
              stackIn_10_0 = var3_intLifetime1;
              return stackIn_10_0;
            }
            if (AchievementStateRequest.field_j) {
              var11 = 64 * (var10[1][1] + 1);
              if (var12 >= var11) {
                var3_intLifetime1Lifetime1 = -1;
                stackIn_18_0 = var3_intLifetime1Lifetime1;
                return stackIn_18_0;
              }
              var3_intLifetime1Lifetime1 = 1;
              stackIn_16_0 = var3_intLifetime1Lifetime1;
              return stackIn_16_0;
            }
            stackIn_23_0 = (var16 > var8) ? 0 : 1;
            var9 = stackIn_23_0;
            if (var9 != 0) {
              var3_intLifetime1Lifetime2 = -1;
              if (AchievementStateRequest.field_j) {
                var3_intLifetime1Lifetime2 = -var3_intLifetime1Lifetime2;
              }
              stackIn_33_0 = var3_intLifetime1Lifetime2;
              return stackIn_33_0;
            }
            var3_intLifetime1Lifetime3 = 1;
            if (AchievementStateRequest.field_j) {
              var3_intLifetime1Lifetime3 = -var3_intLifetime1Lifetime3;
            }
            stackIn_27_0 = var3_intLifetime1Lifetime3;
            return stackIn_27_0;
          }
          if (1 != param1) {
            stackIn_66_0 = 1;
            return stackIn_66_0;
          }
          if (var12 <= var13) {
            var3_intLifetime2 = 1;
            stackIn_41_0 = var3_intLifetime2;
            return stackIn_41_0;
          }
          if (AchievementStateRequest.field_j) {
            stackIn_49_0 = (var8 < var16) ? 0 : 1;
            var9Lifetime1 = stackIn_49_0;
            if (var9Lifetime1 != 0) {
              var3_intLifetime3 = -1;
              stackIn_53_0 = var3_intLifetime3;
              return stackIn_53_0;
            }
            var3_intLifetime3Lifetime1 = 1;
            stackIn_51_0 = var3_intLifetime3Lifetime1;
            return stackIn_51_0;
          }
          var11Lifetime1 = 64 * (1 + var10[1][1]);
          if (var11Lifetime1 > var12) {
            var3_intLifetime4 = 1;
            if (AchievementStateRequest.field_j) {
              var3_intLifetime4 = -var3_intLifetime4;
            }
            stackIn_64_0 = var3_intLifetime4;
            return stackIn_64_0;
          }
          var3_intLifetime5 = -1;
          if (AchievementStateRequest.field_j) {
            var3_intLifetime5 = -var3_intLifetime5;
          }
          stackIn_58_0 = var3_intLifetime5;
          return stackIn_58_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.LD(" + param0 + ',' + param1 + ')');
        }
    }

    private final void normalizeWrappedHorizontalTilePosition(int param0) {
        LevelEntity discarded$1 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.field_B >= 256) {
            this.field_B = this.field_B - 256;
            this.x = this.x + 1;
            if (64 <= this.x) {
              this.x = this.x - 64;
              if (TorChallenge.field_F &&
                this.field_B < 0) {
                this.x = this.x - 1;
                this.field_B = this.field_B + 256;
                if (this.x < 0) {
                  this.x = this.x + 64;
                }
              }
            }
          } else {
            if (this.field_B < 0) {
              this.x = this.x - 1;
              this.field_B = this.field_B + 256;
              if (this.x < 0) {
                this.x = this.x + 64;
              }
            }
          }
          if (param0 > -89) {
            discarded$1 = this.tickHorizontalProjectile(-27);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.PA(" + param0 + ')');
        }
    }

    private final boolean bossAttackBoundsOverlapPlayer(int param0) {
        int stackIn_26_0 = 0;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        LevelEntity var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        var17 = TorChallenge.field_F ? 1 : 0;
        try {
          var2 = this;
          var3 = BufferedSocket.field_p;
          if (null == var2) {
            return false;
          }
          if (var3 == null) {
            return false;
          }
          var4 = this.field_e + ((LevelEntity) (var2)).field_I / param0;
          var5 = -(((LevelEntity) (var2)).field_w / 2) + this.field_z;
          var6 = AccountServiceResult.field_i[this.field_L][TowerAndBossState.field_e];
          var8 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var8 > 1))) {
            var7 = QuickChatPhrase.field_r[TowerAndBossState.field_e][var6][this.field_kb][var8];
            var9 = var7[0] + var4;
            var10 = var5 + var7[1];
            var11 = var7[2];
            var12 = var7[3];
            stackIn_26_0 = 0;
            if (var17 == 0) {
              if (stackIn_26_0 > ((LevelEntity) (var2)).field_a) {
                var9 = -var11 + (-var9 + var4 * 2);
              }
              var13 = var3.field_e;
              if (var13 - var9 > 1024) {
                var13 -= 2048;
              }
              if (-var9 + var13 < -1024) {
                var13 += 2048;
              }
              var14 = var3.field_z - var3.field_w;
              var15 = var3.field_I;
              var16 = var3.field_w;
              if (ShortValueRequest.rectanglesOverlap(var16, var10, var15, var11, var12, var13, var9, (byte) 9, var14)) {
                return true;
              }
              var8++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_26_0 = 0;
          }
          return stackIn_26_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.FC(" + param0 + ')');
        }
    }

    private final void updatePickupContact(int param0) {
        boolean discarded$0 = false;
        int stackIn_100_0 = 0;
        int stackIn_100_1 = 0;
        int stackIn_127_0 = 0;
        int stackIn_127_1 = 0;
        boolean stackIn_199_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = 5;
          if (8 <= this.type &&
            this.type < 21) {
            this.field_gb = false;
            if (this.field_f == -1) {
              this.field_fb = true;
              if (var5 != 0) {
                this.field_fb = false;
              }
            } else {
              this.field_fb = false;
            }
            this.field_mb = true;
            this.field_Q = this.field_Q / 2;
            this.resetEntityFrameFlags(96);
            this.field_jb = false;
            if (this.type == 12 &&
              ShortValueRequest.field_l == 0 &&
              this.field_f != -1) {
              this.resetEntityToSpawnPosition(false);
            }
            if (this.type == 13 &&
              ShortValueRequest.field_l == 0) {
              this.resetEntityToSpawnPosition(false);
            }
          }
          if (this.field_L != 14 &&
            this.field_Z &&
            null != BufferedSocket.field_p &&
            0 < BufferedSocket.field_p.field_db &&
            0 <= this.field_h) {
            if (13 == this.type &&
              NetworkArchiveRequest.field_B >= 10) {
              return;
            }
            if (this.overlapsPlayerAcrossTowerSeam(-16)) {
              boolean decompiledFrameRemainder0 = true;
              this.field_L = 14;
              this.applyPickupEffect((byte) -17);
              if ((18 == this.type) &&
                (decompiledFrameRemainder0 = !(SocketConnector.field_k >= 9))) {
                SocketConnector.field_k = SocketConnector.field_k + 1;
                decompiledFrameRemainder0 = (var5 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (this.type == 14) {
                  if (BufferedSocket.field_p.field_d <= BufferedSocket.field_p.field_db) {
                    this.field_L = 0;
                    decompiledFrameRemainder0 = (TowerEntityAndLevelState.field_e == 0);
                    if (decompiledFrameRemainder0) {
                      FieldValidationStatus.field_d = RichTextWidget.field_P;
                      decompiledFrameRemainder0 = (var5 != 0);
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    DualLinkNodeDeque.field_i = 50;
                    MenuAndAccountSupport.field_d = BufferedSocket.field_p.field_db;
                    BufferedSocket.field_p.field_db = BufferedSocket.field_p.field_db + 1;
                    decompiledFrameRemainder0 = (var5 != 0);
                  }
                }
                if (decompiledFrameRemainder0) {
                  if (12 != this.type) {
                    if (this.type != 13) {
                      if (15 == this.type) {
                        if (this.field_nb) {
                          var3 = -1;
                          var4 = 0;
                          while (true) {
                            if (var4 < 5) {
                              stackIn_100_0 = MarkerSliderWidget.field_O[1][var4];
                              stackIn_100_1 = this.field_y;
                              if (var5 == 0) {
                                if (stackIn_100_0 == stackIn_100_1) {
                                  var3 = var4;
                                }
                                var4++;
                                continue;
                              }
                            } else {
                              stackIn_100_0 = ~var3;
                              stackIn_100_1 = -1;
                            }
                            break;
                          }
                          if (stackIn_100_0 <= stackIn_100_1) {
                            EmailValidationError.field_a = EmailValidationError.field_a | 1 << var3;
                            AssetAndAccountSupport.field_d[var3] = this.field_y;
                          }
                          this.field_nb = false;
                          GzipDecoder.field_d = GzipDecoder.field_d + 1;
                          var4Lifetime2 = CollectedSealAndAchievementState.countCollectedSeals(255);
                          BufferedSocket.field_p.field_d = 3 + var4Lifetime2 / var2_int;
                          if (CollectedSealAndAchievementState.field_d) {
                            ReflectionCheckRequest.field_m = true;
                            if (var5 != 0) {
                              CollectedSealAndAchievementState.field_d = true;
                            }
                          } else {
                            CollectedSealAndAchievementState.field_d = true;
                          }
                          this.field_D = 0;
                        }
                        this.field_L = 0;
                        if (BufferedSocket.field_p.field_db < BufferedSocket.field_p.field_d) {
                          DualLinkNodeDeque.field_i = 50;
                          MenuAndAccountSupport.field_d = BufferedSocket.field_p.field_db;
                        }
                        BufferedSocket.field_p.field_r = this.x;
                        BufferedSocket.field_p.field_f = this.y;
                        BufferedSocket.field_p.field_db = BufferedSocket.field_p.field_d;
                        decompiledFrameRemainder0 = (var5 != 0);
                      }
                      if (decompiledFrameRemainder0) {
                        if (this.type == 20) {
                          PasswordFieldRenderer.field_z = true;
                          this.field_L = 0;
                          var3Lifetime1 = 0;
                          var4Lifetime1 = 0;
                          while (true) {
                            if (var4Lifetime1 < var2_int) {
                              stackIn_127_0 = 0;
                              stackIn_127_1 = EmailValidationError.field_a & 1 << var4Lifetime1;
                              if (var5 == 0) {
                                if (stackIn_127_0 < stackIn_127_1) {
                                  var3Lifetime1++;
                                }
                                var4Lifetime1++;
                                continue;
                              }
                            } else {
                              stackIn_127_0 = var3Lifetime1;
                              stackIn_127_1 = 3;
                            }
                            break;
                          }
                          if (stackIn_127_0 < stackIn_127_1) {
                            FieldValidationStatus.field_d = PacketBuffer.field_p;
                          }
                          if (stackIn_127_0 >= stackIn_127_1 ||
                            var5 != 0) {
                            FieldValidationStatus.field_d = ResourceArchive.field_k;
                            SavedGameLoadRequest.field_n = true;
                          }
                          if (BufferedSocket.field_p != null &&
                            BufferedSocket.field_p.field_n &&
                            SavedGameLoadRequest.field_n &&
                            BufferedSocket.field_p.field_L == 0) {
                            if (ButtonSpriteRenderer.field_z) {
                              if (2 != CommonInterfaceAssets.field_c) {
                                BufferedSocket.field_p.field_w = 96;
                              }
                              ButtonSpriteRenderer.field_z = false;
                            }
                            BufferedSocket.field_p.field_L = 18;
                            BufferedSocket.field_p.field_D = 0;
                          }
                          decompiledFrameRemainder0 = (var5 != 0);
                        }
                        if ((decompiledFrameRemainder0) &&
                          (decompiledFrameRemainder0 = (this.type == 19))) {
                          this.field_L = 0;
                          FieldValidationStatus.field_d = ArchiveNetworkClient.getHelpPostText(TowerEntityAndLevelState.field_e, (byte) 109, this.field_hb);
                          decompiledFrameRemainder0 = (var5 != 0);
                        }
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      if (ShortValueRequest.field_l <= 0) {
                        this.field_L = 0;
                        decompiledFrameRemainder0 = (var5 != 0);
                      }
                      if (decompiledFrameRemainder0) {
                        NetworkArchiveRequest.field_B = NetworkArchiveRequest.field_B + 1;
                        if (!(NetworkArchiveRequest.field_B < 10)) {
                          if (SocketConnector.field_k < 9) {
                            SocketConnector.field_k = SocketConnector.field_k + 1;
                          }
                          ShortValueRequest.field_l = 0;
                          DualLinkNodeDeque.field_k.field_f = -1;
                          if (!(MusicPatchEnvelope.field_d >= 6)) {
                            MusicPatchEnvelope.field_d = MusicPatchEnvelope.field_d + 1;
                            if (var5 != 0) {
                              if (ShortValueRequest.field_l <= 0) {
                                RichTextWidget.field_O = true;
                                DualLinkNodeDeque.field_k = this;
                                GameApplet.field_o = 2;
                                NetworkArchiveRequest.field_B = 0;
                                ShortValueRequest.field_l = 500;
                                this.field_L = 0;
                              } else {
                                this.field_L = 0;
                              }
                            }
                          }
                        }
                      }
                    }
                  } else {
                    if (ShortValueRequest.field_l <= 0) {
                      RichTextWidget.field_O = true;
                      DualLinkNodeDeque.field_k = this;
                      GameApplet.field_o = 2;
                      NetworkArchiveRequest.field_B = 0;
                      ShortValueRequest.field_l = 500;
                      if (var5 != 0) {
                        this.field_L = 0;
                      }
                    } else {
                      this.field_L = 0;
                    }
                  }
                }
              }
              this.awardPickupScoreAndUpdateCounters(this.type, -1);
            }
          }
          if (param0 != -15777) {
            discarded$0 = this.overlapsExitTile((byte) -5, true);
          }
          if (this.type == 15) {
            stackIn_199_0 = !(this.field_nb);
            if (stackIn_199_0 &&
              !ProgressMessageDialog.field_pb[-(TowerEntityAndLevelState.field_e * 5) + this.variant]) {
              this.field_D = this.field_D + 1;
              if (this.field_D >= 51) {
                ProgressMessageDialog.field_pb[this.variant - 5 * TowerEntityAndLevelState.field_e] = true;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.MC(" + param0 + ')');
        }
    }

    private final void advanceHorizontalMovementAndStopOnCollision(boolean param0) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int stackIn_7_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.field_Q != 0) {
            if (this.field_L == 0) {
              stackIn_7_0 = this.field_mb ? 1 : 0;
            } else {
              stackIn_7_0 = 1;
            }
            var2_int = stackIn_7_0;
            if (this.field_L == 0) {
              stackIn_11_0 = this.field_gb ? 1 : 0;
            } else {
              stackIn_11_0 = 0;
            }
            var3 = stackIn_11_0;
            if (this.field_L == 0 &&
              this.field_K < (this.field_a * this.field_Q)) {
              var2_int = 0;
            }
            var4 = this.moveHorizontallyWithCollision(var2_int != 0, (byte) -127, var3 != 0) ? 1 : 0;
            if (var4 != 0) {
              this.field_Q = 0;
            }
          }
          if (param0) {
            this.field_l = -89;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.MD(" + param0 + ')');
        }
    }

    private final int getDistanceAlongFacingDirection(int param0, int param1, boolean param2) {
        int stackIn_3_0 = 0;
        int stackIn_46_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var7Lifetime1;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          if (0 == this.field_a) {
            stackIn_3_0 = 0;
            return stackIn_3_0;
          }
          var4_int = this.field_e + (this.field_I >> 1);
          var5 = 2048;
          if (var5 <= var4_int) {
            var4_int = var4_int - var5;
          }
          var6 = (param1 >> 1) + param0;
          if (var5 <= var6) {
            var6 = var6 - var5;
          }
          var7 = 0;
          if (!param2) {
            this.field_X = false;
          }
          var7Lifetime1 = var6 - var4_int;
          if (var7Lifetime1 < 0) {
            var7Lifetime1 = -var7Lifetime1;
          }
          boolean decompiledFrameRemainder0 = true;
          if (0 >= this.field_a ||
            var6 < var4_int) {
            if (0 >= this.field_a ||
              var6 >= var4_int) {
              if (this.field_a < 0 &&
                var4_int <= var6) {
                var7Lifetime1 = -var7Lifetime1 + var5;
                decompiledFrameRemainder0 = (var8 != 0);
              }
              if ((decompiledFrameRemainder0) &&
                (this.field_a < 0 &&
                var4_int > var6)) {
                var7Lifetime1 = var7Lifetime1;
                if (var8 != 0) {
                  var7Lifetime1 = -var7Lifetime1 + var5;
                  var7Lifetime1 = var7Lifetime1;
                }
              }
            } else {
              var7Lifetime1 = -var7Lifetime1 + var5;
              if (var8 != 0) {
                var7Lifetime1 = var7Lifetime1;
              }
            }
          } else {
            var7Lifetime1 = var7Lifetime1;
          }
          stackIn_46_0 = var7Lifetime1;
          return stackIn_46_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "qe.UB(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void moveTowardLaneTopEdge(byte param0, int param1) {
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 120) {
            this.field_Z = true;
          }
          var3 = MusicPatchPcmStream.field_n[param1];
          var4 = var3[0] * 64;
          var5 = 16;
          var4 = var4 + var5;
          var4 += 8;
          var6 = -1;
          var7 = 40;
          var8 = 6;
          var9 = -this.field_w + this.field_z;
          if (var4 < var9) {
            if ((this.field_h * var6) < var7) {
              this.field_h = this.field_h + var6 * var8;
              if (TorChallenge.field_F) {
                this.field_h = 0;
              }
            }
          } else {
            this.field_h = 0;
          }
          var10 = 1;
          this.applyGravityAndResolveVerticalCollision(true, var10 != 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3_ref), "qe.L(" + param0 + ',' + param1 + ')');
        }
    }

    private final boolean isThirdBossAttackState(int param0) {
        boolean discarded$1 = false;
        RuntimeException var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 8) {
            discarded$1 = this.isOnSameSideOfBoundaryAsPlayer(11);
          }
          if (3 != this.field_L &&
            9 != this.field_L &&
            this.field_L != 8) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.KC(" + param0 + ')');
        }
    }

    private final void selectFirstBossMovementState(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (3 == this.field_L) {
            return;
          }
          if (this.field_L == 13) {
            return;
          }
          boolean decompiledFrameRemainder8 = true;
          boolean decompiledFrameRemainder7 = true;
          boolean decompiledFrameRemainder6 = true;
          boolean decompiledFrameRemainder5 = true;
          boolean decompiledFrameRemainder4 = true;
          boolean decompiledFrameRemainder3 = true;
          boolean decompiledFrameRemainder2 = true;
          boolean decompiledFrameRemainder1 = true;
          boolean decompiledFrameRemainder0 = true;
          var2_int = EnemyIndexAndChatSupport.field_d;
          if ((var2_int != 0 ||
            var3 != 0) &&
            (decompiledFrameRemainder0 = (var2_int != 1 ||
            var3 != 0)) &&
            (decompiledFrameRemainder1 = (var2_int != 2)) &&
            (decompiledFrameRemainder2 = (3 != var2_int ||
            var3 != 0)) &&
            (decompiledFrameRemainder3 = (var2_int != 4)) &&
            (decompiledFrameRemainder4 = (var2_int != 5)) &&
            (decompiledFrameRemainder5 = (var2_int != 6 ||
            var3 != 0)) &&
            (decompiledFrameRemainder7 = (var2_int == 7))) {
            decompiledFrameRemainder6 = (var3 != 0);
          }
          if ((decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2) &&
            (decompiledFrameRemainder1) &&
            (decompiledFrameRemainder0)) {
            this.field_L = 0;
            decompiledFrameRemainder8 = (var3 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2) &&
            (decompiledFrameRemainder1)) {
            this.field_L = 2;
            decompiledFrameRemainder8 = (var3 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2)) {
            this.field_L = 0;
            decompiledFrameRemainder8 = (var3 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3)) {
            this.field_L = 1;
            if (this.field_h > 0) {
              this.field_L = 2;
            }
            decompiledFrameRemainder8 = !(!TowerSoundAndEffectState.field_b);
            if (decompiledFrameRemainder8) {
              this.field_L = 0;
              decompiledFrameRemainder8 = (var3 != 0);
            }
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4)) {
            this.field_L = 0;
            decompiledFrameRemainder8 = (var3 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5)) {
            this.field_L = 10;
            decompiledFrameRemainder8 = (var3 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6)) {
            this.field_L = 3;
            decompiledFrameRemainder8 = (var3 != 0);
          }
          if ((decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7)) {
            this.field_L = 0;
            TowerSoundAndEffectState.field_b = true;
          }
          if (decompiledFrameRemainder8) {
            this.field_L = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.V(" + param0 + ')');
        }
    }

    private final int getDirectionForLane(int param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_16_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 1;
          if (param0 == 0) {
            var3_int = 1;
          }
          if (param0 == 1) {
            var3_int = -1;
          }
          if (2 == param0) {
            var3_int = 1;
          }
          if (param1 != -21) {
            this.tickFirstBoss(85);
          }
          if (AchievementStateRequest.field_j) {
            var3_int = -var3_int;
          }
          stackIn_16_0 = var3_int;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.LA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void enableEntityMovementCollision(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != -35) {
            this.adjustHorizontalSpeedTowardLimit(-36);
          }
          this.field_mb = true;
          this.field_jb = false;
          this.field_gb = true;
          this.field_fb = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.P(" + param0 + ')');
        }
    }

    private final void startOrAdvanceFirstBossAttack(int param0) {
        RuntimeException var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -30719) {
            this.updatePlayerAnimationFrame(true, true);
          }
          if (!this.field_ib) {
            this.field_kb = 0;
            this.field_L = 3;
            BufferedSocket.field_p.field_Y = false;
            this.field_D = 0;
            this.field_ib = true;
          }
          if (this.field_L == 3) {
            this.advanceBossAttackSequence(false, param0 + 30600);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.CA(" + param0 + ')');
        }
    }

    private final boolean isAtOrBelowPlayer(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = BufferedSocket.field_p.field_z;
          if (param0 != 32) {
            this.advanceHorizontalMovementAndStopOnCollision(false);
          }
          var3 = this.field_z;
          return !(var2_int > var3);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.SA(" + param0 + ')');
        }
    }

    private final void initializeBossVariantAttributes(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.field_I = QuickChatPhrase.field_B[TowerAndBossState.field_e];
          this.field_w = QuickChatPhrase.field_p[TowerAndBossState.field_e];
          this.field_db = TowerProjectionSetup.field_f[TowerAndBossState.field_e];
          this.field_K = FieldValidationStatus.field_e[TowerAndBossState.field_e];
          if (TowerAndBossState.field_e == 2 &&
            null != BufferedSocket.field_p) {
            this.field_K = BufferedSocket.field_p.field_K;
          }
          this.field_M = StandardContentDialog.field_pb[TowerAndBossState.field_e];
          this.field_C = ClientException.field_g[TowerAndBossState.field_e];
          this.field_jb = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.CC(" + param0 + ')');
        }
    }

    private final boolean isUnsupportedDuringGroundMovement(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 102 / ((-38 - param0) / 36);
          if (this.field_fb &&
            !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, 1 + this.field_z - this.field_w)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.LC(" + param0 + ')');
        }
    }

    final void projectEntityBoundsToScreen(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var9_intLifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        var21 = TorChallenge.field_F ? 1 : 0;
        try {
          var9_int = 0;
          var10 = 0;
          var11 = 0;
          var12 = 0;
          var13 = param1 % 32 - param2 * 32 / 256;
          var14 = param4 - param1 / 32;
          var15 = this.field_I;
          if (TriangleMesh.isTileIndexedEnemyType(param5, -1)) {
            var15 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]];
          }
          var16 = 32 * var14 - var13 - (var15 - this.field_I >> 1);
          var17 = var16 + var15;
          if (param5 == 4 &&
            this.field_a > 0) {
            var16 = var16 - 96;
            if (var21 != 0 && (param5 == 4 &&
              this.field_a < 0)) {
              var17 = 96 + var17;
            }
          } else {
            if (param5 == 4 &&
              this.field_a < 0) {
              var17 = 96 + var17;
            }
          }
          var18 = (0 <= var16) && (var21 == 0) ? (1) : (-1);
          var16 = var16 * var18;
          if (var16 > 1024 &&
            var16 < 2048) {
            var18 = -var18;
          }
          if (var16 >= 2048) {
            var16 -= 2048;
            if (var16 > 1024) {
              var18 = -var18;
            }
          }
          if (param6 != 2657) {
            this.markEntityDefeatedAndStop(false);
          }
          var19 = (0 > var17) && (var21 == 0) ? (-1) : (1);
          var17 = var17 * var19;
          if (1024 < var17 &&
            var17 < 2048) {
            var19 = -var19;
          }
          if (var17 >= 2048) {
            var17 -= 2048;
            if (var17 > 1024) {
              var19 = -var19;
            }
          }
          var20 = this.field_w;
          if (0 != param5 ||
            this.field_L != 0 ||
            !ButtonSpriteRenderer.field_z) {
            if (param5 != 28) {
              if (TriangleMesh.isTileIndexedEnemyType(param5, param6 ^ -2658)) {
                var20 = HighscoreQuery.field_s[AccountRegistrationPanel.field_T[param5]];
                if (var21 != 0) {
                  var20 = QuickChatPhrase.field_q[TowerAndBossState.field_e];
                  var20 = 96;
                }
              }
            } else {
              var20 = QuickChatPhrase.field_q[TowerAndBossState.field_e];
              if (var21 != 0) {
                var20 = 96;
              }
            }
          } else {
            var20 = 96;
          }
          if (param5 != 0 &&
            this.field_I > 64) {
            var12Lifetime1 = 296 + this.field_I / 2;
            if (var21 != 0) {
              var12Lifetime1 = 328;
            }
          } else {
            var12Lifetime1 = 328;
          }
          regionExit1: {
            if (param5 != 0 ||
              this.field_L != 0 ||
              !ButtonSpriteRenderer.field_z) {
              if (param5 == 22 &&
                this.field_q) {
                var11Lifetime1 = -var20 + (64 * param3 - param0) + 64 * param7 / 256;
                if (var21 == 0) {
                  break regionExit1;
                }
              }
              if (22 != param5) {
                var11Lifetime1 = -(-this.field_w + var20 >> 1) - param0 + (param3 * 64 + (64 * param7 / 256 - this.field_w));
                if (var21 != 0) {
                  var11Lifetime1 = 16 + param7 * 64 / 256 + (param3 * 64 - param0 + (-this.field_w - (-this.field_w + var20 >> 1)));
                  var11Lifetime1 = -var20 + (64 * param7 / 256 + (-param0 + param3 * 64));
                }
              } else {
                var11Lifetime1 = 16 + param7 * 64 / 256 + (param3 * 64 - param0 + (-this.field_w - (-this.field_w + var20 >> 1)));
                if (var21 != 0) {
                  var11Lifetime1 = -var20 + (64 * param7 / 256 + (-param0 + param3 * 64));
                }
              }
            } else {
              var11Lifetime1 = -var20 + (64 * param7 / 256 + (-param0 + param3 * 64));
            }
          }
          var9_intLifetime1 = var18 * (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, IntHashTable.field_a[var16], var12Lifetime1 << 16) >> 16) + 320;
          var10Lifetime1 = 320 + var19 * (CrossfadingMidiPcmStream.multiplyFixed16(1870096848, IntHashTable.field_a[var17], var12Lifetime1 << 16) >> 16);
          if (!TriangleMesh.isTileIndexedEnemyType(param5, param6 ^ -2658)) {
            if (this.field_I <= -var9_intLifetime1 + var10Lifetime1) {
              if (!(var10Lifetime1 - var9_intLifetime1 >= 64)) {
                var9_intLifetime1 = (var9_intLifetime1 + var10Lifetime1) / 2 - 32;
                var10Lifetime1 = var9_intLifetime1 + 64;
                if (var21 != 0) {
                  var9_intLifetime1 = (-this.field_I + (var9_intLifetime1 + var10Lifetime1)) / 2;
                  var10Lifetime1 = this.field_I + var9_intLifetime1;
                  if (NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] > var10Lifetime1 - var9_intLifetime1) {
                    var9_intLifetime1 = (-NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] + (var10Lifetime1 + var9_intLifetime1)) / 2;
                    var10Lifetime1 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] + var9_intLifetime1;
                  }
                }
              }
            } else {
              var9_intLifetime1 = (-this.field_I + (var9_intLifetime1 + var10Lifetime1)) / 2;
              var10Lifetime1 = this.field_I + var9_intLifetime1;
              if ((var21 != 0) &&
                (NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] > var10Lifetime1 - var9_intLifetime1)) {
                var9_intLifetime1 = (-NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] + (var10Lifetime1 + var9_intLifetime1)) / 2;
                var10Lifetime1 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] + var9_intLifetime1;
              }
            }
          } else {
            if (NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] > var10Lifetime1 - var9_intLifetime1) {
              var9_intLifetime1 = (-NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] + (var10Lifetime1 + var9_intLifetime1)) / 2;
              var10Lifetime1 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[param5]] + var9_intLifetime1;
            }
          }
          MusicPatchNode.field_n[2] = var11Lifetime1;
          MusicPatchNode.field_n[1] = var10Lifetime1;
          MusicPatchNode.field_n[0] = var9_intLifetime1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var9), "qe.N(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    private final void faceTowardPlayer(boolean param0) {
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        try {
          if (!param0) {
            this.field_cb = true;
          }
          if (BufferedSocket.field_p != null) {
            var2_int = 2048;
            var3 = (BufferedSocket.field_p.field_I >> 1) + BufferedSocket.field_p.field_e;
            var4 = this.field_e + (this.field_I >> 1);
            if (var2_int <= var3) {
              var3 = var3 - var2_int;
            }
            if (var2_int <= var4) {
              var4 = var4 - var2_int;
            }
            var5 = -var4 + var3;
            stackIn_14_0 = (var5 >= 0) ? 1 : -1;
            var6 = stackIn_14_0;
            var5 = var6 * var5;
            if ((var2_int >> 1) < var5) {
              var6 = -var6;
              var5 = var2_int - var5;
            }
            if (var6 != 1) {
              this.field_N = false;
              this.field_a = -1;
              this.field_c = true;
              if (!TorChallenge.field_F) {
                return;
              }
            }
            this.field_c = false;
            this.field_N = true;
            this.field_a = 1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.ND(" + param0 + ')');
        }
    }

    private final void loadEntityMovementFlags(byte param0, int param1) {
        int var3_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 >= -90) {
            this.field_B = 89;
          }
          var3_int = AccountRegistrationPanel.field_T[param1];
          this.field_fb = WeightedCacheEntry.field_q[var3_int];
          this.field_mb = DisplayMode.field_j[var3_int][this.variant];
          this.field_gb = MenuAndAccountSupport.field_c[var3_int];
          this.field_jb = MusicPatchNode.field_r[var3_int][this.variant];
          if (0 == this.field_a) {
            this.field_a = -1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.H(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawThirdCharacterAttackEffect(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int stackIn_41_0 = 0;
        int stackIn_48_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19_int = 0;
        Sprite var19 = null;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        var27 = TorChallenge.field_F ? 1 : 0;
        try {
          var7_int = CommonInterfaceAssets.field_c;
          if (var7_int != 2) {
            return;
          }
          var8 = EmailAndAppletSupport.field_e[this.field_L];
          if (var8 >= 0 &&
            var8 < TowerAndMenuAssets.field_f.length) {
            if (0 > TowerAndMenuAssets.field_f[var8][0]) {
              return;
            }
            var9 = TowerAndMenuAssets.field_f[var8][2];
            if (this.field_kb >= 0 &&
              TowerWallArtwork.field_e[var8].length > this.field_kb) {
              var10 = TowerWallArtwork.field_e[var8][this.field_kb][0];
              if (var9 == 0 &&
                var10 < 0) {
                return;
              }
              if (this.field_kb >= 0 &&
                this.field_kb < LevelProgressRequest.field_m[var8].length) {
                var11 = LevelProgressRequest.field_m[var8][this.field_kb];
                if (var11 < 0 &&
                  !param3) {
                  return;
                }
                stackIn_41_0 = (this.field_a >= 0) ? 0 : 1;
                var12 = stackIn_41_0;
                if (this.field_L == 6) {
                  stackIn_48_0 = (var12 != 0) ? 0 : 1;
                  var12 = stackIn_48_0;
                }
                boolean decompiledFrameRemainder2 = true;
                var13 = 128;
                var14 = -1;
                var15 = -1;
                var16 = -1;
                var17 = var13;
                var18 = 0;
                if (var9 == 1) {
                  var19_int = TowerAndMenuAssets.field_f[var8][0];
                  var20 = TowerAndMenuAssets.field_f[var8][1];
                  if (var19_int <= this.field_kb &&
                    this.field_kb <= var20) {
                    var21 = 0;
                    var22 = var19_int;
                    do {
                      if (var20 < var22) {
                        var22 = 0;
                        break;
                      }
                      var21 = var21 + HighscoreQuery.field_u[var7_int][var8][var22];
                      var22++;
                    } while (var27 == 0);
                    var23 = var19_int;
                    do {
                      if (this.field_kb <= var23) {
                        var23 = -1;
                        break;
                      }
                      var22 = var22 + HighscoreQuery.field_u[var7_int][var8][var23];
                      var23++;
                    } while (var27 == 0);
                    boolean decompiledFrameRemainder1 = true;
                    if ((var21 / 2) <= (this.field_D + var22)) {
                      if (this.field_L != 10) {
                        if (this.field_D + var22 > var21) {
                          var17 = 0;
                          decompiledFrameRemainder1 = (var27 != 0);
                        }
                        if (decompiledFrameRemainder1) {
                          var17 = var13 * (2 * (var21 - (this.field_D + var22))) / var21;
                          decompiledFrameRemainder1 = (var27 != 0);
                        }
                      }
                      if ((decompiledFrameRemainder1) &&
                        (var21 <= (this.field_D + var22))) {
                        var23 = (var22 + this.field_D) % (2 * var21);
                        boolean decompiledSharedTail1 = !(var21 > var23);
                        if (!decompiledSharedTail1) {
                          var18 = (var13 - 32) * (-var23 + var21) / var21;
                          var17 = var13 - 32;
                          decompiledSharedTail1 = (var27 != 0);
                        }
                        if (decompiledSharedTail1) {
                          var17 = (-var23 + var21 * 2) * (-32 + var13) / var21;
                          var18 = var13 - 32;
                        }
                      }
                    }
                    var24 = HighscoreQuery.field_u[var7_int][var8][this.field_kb];
                    if (this.field_D <= var24) {
                      var22 = var22 + this.field_D;
                      if (var27 != 0) {
                        var22 = var22 + var24;
                      }
                    } else {
                      var22 = var22 + var24;
                    }
                    var25 = TowerAndMenuAssets.field_f[var8][3];
                    if (this.field_L == 10) {
                      var14 = var25;
                    }
                    var26 = TowerAndMenuAssets.field_f[var8][4];
                    if (this.field_L == 10 &&
                      var23 >= 0) {
                      if (var23 >= var21) {
                        var15 = (-var25 + var26) * (var23 - var21) / (var21 * 2) + var25;
                      }
                      if (var23 < var21 ||
                        var27 != 0) {
                        var15 = (-var25 + var26) * (var23 + var21) / (2 * var21) + var25;
                      }
                      var14 = (var26 - var25) * var23 / (2 * var21) + var25;
                    }
                    var16 = TowerAndMenuAssets.field_f[var8][5];
                    decompiledFrameRemainder2 = false;
                  }
                  else {
                    return;
                  }
                }
                if (var9 == 0) {
                  var14 = var10;
                  var19_int = TowerWallArtwork.field_e[var8][this.field_kb][1];
                  var16 = var19_int;
                }
                var19 = TowerSceneRenderer.field_b[0][0];
                var20 = var19.fullWidth / 2;
                var21 = var19.fullHeight / 4;
                var22 = param4;
                var23 = param4;
                var24 = param0;
                if (var12 != 0 &&
                  this.field_L != 6 ||
                  var12 == 0 &&
                  this.field_L == 6) {
                  var22 = var22 + 160 - var14;
                  var23 = -var15 + 160 + var23;
                  if (var27 != 0) {
                    var23 = var15 + var23;
                    var22 = var22 + var14;
                  }
                } else {
                  var23 = var15 + var23;
                  var22 = var22 + var14;
                }
                var24 = var16 + var24;
                if (var9 != 0) {
                  if (var9 == 1) {
                    boolean decompiledFrameRemainder0 = true;
                    if (var12 != 0) {
                      var19 = TowerSceneRenderer.field_b[0][0];
                      decompiledFrameRemainder0 = (this.field_L == 9);
                      if (decompiledFrameRemainder0) {
                        var22 = var22 - (var19.fullWidth >> 1) * 3;
                        var23 = var23 - (var19.fullWidth >> 1) * 3;
                      }
                    }
                    if ((decompiledFrameRemainder0) &&
                      (var12 == 0 ||
                      var27 != 0)) {
                      var19 = TowerSceneRenderer.field_b[0][1];
                      boolean decompiledSharedTail0 = (this.field_L != 10);
                      if (!decompiledSharedTail0) {
                        var23 = var23 - var19.fullWidth;
                        var22 = var22 - var19.fullWidth;
                        decompiledSharedTail0 = (var27 != 0);
                      }
                      if ((decompiledSharedTail0) &&
                        (this.field_L == 9)) {
                        var23 = var23 + (var19.fullWidth >> 1);
                        var22 = var22 + (var19.fullWidth >> 1);
                      }
                    }
                    if (0 < var17) {
                      var19.drawAdditiveWithIntensity(var22, var24, var17);
                    }
                    if (!(0 >= var18)) {
                      var19.drawAdditiveWithIntensity(var23, var24, var18);
                      if (var27 != 0) {
                        if (var12 != 0) {
                          var19 = TowerSceneRenderer.field_b[var11][0];
                        }
                        var19 = TowerSceneRenderer.field_b[var11][1];
                        var24 = var24 - var21 / 2;
                        var22 = var22 - var20 / 2;
                        var19.drawScaledAdditive(var22, var24, var20, var21, var17);
                      }
                    }
                  }
                } else {
                  if (var12 != 0) {
                    var19 = TowerSceneRenderer.field_b[var11][0];
                  }
                  if (var12 == 0 ||
                    var27 != 0) {
                    var19 = TowerSceneRenderer.field_b[var11][1];
                  }
                  var24 = var24 - var21 / 2;
                  var22 = var22 - var20 / 2;
                  var19.drawScaledAdditive(var22, var24, var20, var21, var17);
                }
                return;
              }
              return;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var7), "qe.U(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    private final LevelEntity tickHorizontalProjectile(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        Object stackIn_7_0 = null;
        LevelEntity stackIn_17_0 = null;
        Object stackIn_20_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_D > 0) {
            this.field_D = this.field_D - 1;
          } else {
            if (0 >= this.field_D) {
              stackIn_7_0 = null;
              return (LevelEntity) (stackIn_7_0);
            }
          }
          this.field_Q = this.field_a * 120;
          this.field_e = this.field_Q * 32 / 256 + this.field_e;
          var2_int = 2048;
          if (0 > this.field_e) {
            this.field_e = this.field_e + var2_int;
          }
          if (var2_int <= this.field_e) {
            this.field_e = -var2_int + this.field_e;
          }
          this.field_B = this.field_e % 32 * 256 / 32;
          this.x = this.field_e / 32;
          if (param0 != 11227) {
            stackIn_17_0 = (LevelEntity) null;
            return stackIn_17_0;
          }
          var3 = this.applyContactDamageToPlayer((byte) 116) ? 1 : 0;
          if (var3 == 0) {
            return this;
          }
          stackIn_20_0 = null;
          return (LevelEntity) (stackIn_20_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.SB(" + param0 + ')');
        }
    }

    private final int selectSecondBossTargetVerticalLane(boolean param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_2_0 = 0;
        int stackIn_36_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = this.isCenterAtOrAboveRegionMidpoint(1) ? 1 : 0;
          if (param0) {
            stackIn_2_0 = -5;
            return stackIn_2_0;
          }
          var4 = 1;
          if (param1 == 0 &&
            var3_int != 0) {
            var4 = 0;
            if (AchievementStateRequest.field_j) {
              var4 = 1;
            }
          }
          if (param1 == 0 &&
            var3_int == 0) {
            var4 = 2;
            if (AchievementStateRequest.field_j) {
              var4 = 1;
            }
          }
          if (param1 == 1 &&
            var3_int != 0) {
            var4 = 1;
            if (AchievementStateRequest.field_j) {
              var4 = 0;
            }
          }
          if (1 == param1 &&
            var3_int == 0) {
            var4 = 1;
            if (AchievementStateRequest.field_j) {
              var4 = 2;
            }
          }
          stackIn_36_0 = var4;
          return stackIn_36_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.UC(" + param0 + ',' + param1 + ')');
        }
    }

    private final int findLaneAtCurrentColumn(boolean param0) {
        int[][] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int stackIn_6_0 = 0;
        int stackIn_6_1 = 0;
        int stackIn_14_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          var2 = NoticeAndArchiveSupport.field_c;
          if (!param0) {
            this.field_ib = false;
          }
          var3 = MidiNoteMask.field_i[0];
          var5 = 0;
          while (true) {
            stackIn_6_0 = var5;
            stackIn_6_1 = var3;
            if (stackIn_6_0 < stackIn_6_1) {
              stackIn_18_0 = 0;
              if (var7 == 0) {
                var6 = stackIn_18_0;
                while (var6 <= 1) {
                  var4 = var2[var5][var6];
                  stackIn_6_0 = var4;
                  stackIn_6_1 = this.x;
                  if (stackIn_6_0 == stackIn_6_1) {
                    stackIn_14_0 = var5;
                    return stackIn_14_0;
                  }
                  var6++;
                }
                var5++;
                continue;
              }
            } else {
              stackIn_18_0 = -1;
            }
            return stackIn_18_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.T(" + param0 + ')');
        }
    }

    private final void accelerateAndMoveHorizontally(boolean param0, int param1, boolean param2, boolean param3, boolean param4) {
        int stackIn_5_0 = 0;
        int stackIn_37_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var6_intLifetime1;
        int var7Lifetime1;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          stackIn_5_0 = (this.field_Q <= 0) ? -1 : 1;
          var6_int = stackIn_5_0;
          if (this.field_Q == 0) {
            var6_int = this.field_a;
          }
          if (MidiNoteMask.field_m) {
            param1 = 5 * param1 >> 2;
          }
          var7 = var6_int * this.field_Q;
          if (0 < param1) {
            if (var6_int != this.field_a ||
              this.field_K < (var7 + param1)) {
              if (~this.field_a != ~var6_int ||
                this.field_K <= var7) {
                if (~this.field_a != ~var6_int) {
                  var7 = var7 - param1;
                  if (var9 != 0) {
                    var7++;
                    var7 = var7 + param1;
                  }
                }
              } else {
                var7++;
                if (var9 != 0) {
                  var7 = var7 + param1;
                }
              }
            } else {
              var7 = var7 + param1;
            }
            this.field_Q = var7 * var6_int;
          }
          this.field_Q = var6_int * var7;
          stackIn_37_0 = (this.field_Q <= 0) ? -1 : 1;
          var6_intLifetime1 = stackIn_37_0;
          if (!param3) {
            return;
          }
          if (this.field_Q == 0) {
            var6_intLifetime1 = this.field_a;
          }
          var7Lifetime1 = this.field_Q * var6_intLifetime1;
          if (var7Lifetime1 > 0) {
            if (this.field_K < var7Lifetime1) {
              var7Lifetime1--;
              this.field_Q = var7Lifetime1 * var6_intLifetime1;
            }
            var8 = this.moveHorizontallyWithCollision(param2, (byte) -127, param4) ? 1 : 0;
            if (var8 != 0 &&
              !param0) {
              this.field_Q = 0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var6), "qe.QC(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final boolean applyBossAttackHitToPlayer(int param0) {
        boolean discarded$0 = false;
        int stackIn_12_0 = 0;
        int stackIn_40_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var2_intLifetime1;
        try {
          var2_int = 0;
          var3 = AccountServiceResult.field_i[this.field_L][TowerAndBossState.field_e];
          var4 = ImageProducerRasterBuffer.field_l[TowerAndBossState.field_e][var3][this.field_kb] ? 1 : 0;
          var5 = TowerPassageAndCombatState.field_b[TowerAndBossState.field_e][var3][this.field_kb] ? 1 : 0;
          var6 = TowerEntityRenderState.field_e[TowerAndBossState.field_e][var3][this.field_kb];
          if (BufferedSocket.field_p == null) {
            return false;
          }
          if (this.bossAttackBoundsOverlapPlayer(2) &&
            BufferedSocket.field_p.field_db > 0) {
            stackIn_12_0 = 1;
          } else {
            stackIn_12_0 = 0;
          }
          var2_intLifetime1 = stackIn_12_0;
          var8 = -71 % ((param0 + 67) / 33);
          if (var2_intLifetime1 != 0 && (var5 != 0 ||
            var4 != 0)) {
            if (!BufferedSocket.field_p.field_Y &&
              var4 != 0) {
              BufferedSocket.field_p.field_Y = true;
              BufferedSocket.field_p.field_G = BufferedSocket.field_p.field_G + 10;
              BufferedSocket.field_p.field_db = BufferedSocket.field_p.field_db - var6;
              boolean decompiledSharedTail0 = !(BufferedSocket.field_p.field_db > 0);
              if (!decompiledSharedTail0) {
                Bzip2State.playRateLimitedTowerSound((byte) 66, 11 + BufferedSocket.field_p.field_db % 3, CommonInterfaceAssets.field_c);
                decompiledSharedTail0 = (TorChallenge.field_F);
              }
              if ((decompiledSharedTail0) &&
                (BufferedSocket.field_p.field_db <= 0)) {
                TowerSoundAndEffectState.playIndexedTowerSound(CommonInterfaceAssets.field_c, 10, -81);
              }
            }
            BufferedSocket.field_p.field_Q = this.field_Q + this.field_a * 64;
            stackIn_40_0 = (BufferedSocket.field_p.field_Q >= 0) ? 1 : -1;
            var7 = stackIn_40_0;
            if (BufferedSocket.field_p.field_Q * var7 > 128) {
              BufferedSocket.field_p.field_Q = var7 * 128;
            }
            if (BufferedSocket.field_p.field_db <= 0) {
              discarded$0 = this.setCameraRelativeEntityColumn((byte) -34, BufferedSocket.field_p);
            }
            if (this.field_L != 9) {
              this.field_Q = this.field_Q * 8 / 10;
            }
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.NA(" + param0 + ')');
        }
    }

    private final void initializeEntityTypeAttributes(int param0, int param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = AccountRegistrationPanel.field_T[param0];
          this.field_I = EmailAndAppletSupport.field_b[var3_int];
          this.field_w = HighscoreQuery.field_A[var3_int];
          if (this.variant > 2) {
            return;
          }
          this.field_db = MusicPatchNode.field_C[var3_int][this.variant];
          this.field_nb = SpriteDecodeAndPreviewSupport.field_c[var3_int][this.variant];
          this.field_K = AssetAndAccountSupport.field_c[var3_int][this.variant];
          this.field_M = PacketDiagnostics.field_a[var3_int];
          this.field_cb = DefaultTextWidgetRenderer.field_l[var3_int];
          this.field_C = FullscreenNoticeType.field_k[var3_int][this.variant];
          this.field_L = 0;
          if (param1 <= 41) {
            this.projectEntityBoundsToScreen(-49, 35, 18, 17, 35, 117, -19, 68);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qe.HD(" + param0 + ',' + param1 + ')');
        }
    }

    private final void accelerateInFacingDirection(int param0, int param1) {
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 > 0) {
            this.field_c = false;
            this.field_N = true;
          }
          if ((param0 <= 0 ||
            var4 != 0) &&
            param0 < 0) {
            this.field_N = false;
            this.field_c = true;
          }
          if (param1 <= 71) {
            this.field_hb = 5;
          }
          this.field_a = param0;
          if (this.field_c &&
            param0 * this.field_K < this.field_Q) {
            this.field_Q = this.field_Q + this.field_C * param0;
            if (var4 == 0) {
              return;
            }
          }
          if (this.field_N &&
            this.field_Q < param0 * this.field_K) {
            this.field_Q = this.field_Q + this.field_C * param0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.MB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void updateBossAnimationFrame(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = -5 / ((param0 - 71) / 49);
          ArchiveSourceManager.field_g = 0;
          AsyncUrlDownload.field_j = 0;
          if (TowerAndBossState.field_e != 0) {
            if (1 == TowerAndBossState.field_e) {
              this.resetSecondBossNonAttackState(64);
              if (var4 != 0) {
                this.selectFirstBossMovementState(0);
              }
            }
          } else {
            this.selectFirstBossMovementState(0);
          }
          boolean decompiledFrameRemainder1 = true;
          if (2 == this.field_L ||
            0 == this.field_L &&
            this.field_eb) {
            AsyncUrlDownload.field_j = 3;
            decompiledFrameRemainder1 = (var4 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (this.field_L != 1) {
              if (this.field_L != 0 ||
                !TowerSoundAndEffectState.field_b ||
                TowerAndBossState.field_e != 0) {
                if (this.field_L == 12 && (this.field_Q > 0 ||
                  this.field_g == 4)) {
                  AsyncUrlDownload.field_j = 4;
                  decompiledFrameRemainder1 = (var4 != 0);
                }
                if (decompiledFrameRemainder1) {
                  if (12 != this.field_L ||
                    0 <= this.field_Q &&
                    5 != this.field_g) {
                    if (0 != this.field_L ||
                      4 != this.field_g &&
                      this.field_g != 5 ||
                      !(EmailLoginCredentials.field_h[6][TowerAndBossState.field_e] > 0)) {
                      if (this.field_L != 9 && (this.field_L != 0 ||
                        !LevelResultSubmission.field_w)) {
                        if (this.field_L != 0 ||
                          0 != this.field_Q) {
                          if (this.field_L == 0 &&
                            this.field_Q != 0) {
                            AsyncUrlDownload.field_j = 1;
                            decompiledFrameRemainder1 = (var4 != 0);
                          }
                          if (decompiledFrameRemainder1) {
                            if (this.field_L == 3) {
                              AsyncUrlDownload.field_j = 8;
                              decompiledFrameRemainder1 = (var4 != 0);
                            }
                            if (decompiledFrameRemainder1) {
                              if (4 == this.field_L) {
                                AsyncUrlDownload.field_j = 9;
                                decompiledFrameRemainder1 = (var4 != 0);
                              }
                              if (decompiledFrameRemainder1) {
                                if (this.field_L != 5) {
                                  if (this.field_L == 10) {
                                    AsyncUrlDownload.field_j = 11;
                                    decompiledFrameRemainder1 = (var4 != 0);
                                  }
                                  if (decompiledFrameRemainder1) {
                                    if (this.field_L == 8) {
                                      if ((TowerAndBossState.field_e != 1) &&
                                        (decompiledFrameRemainder1 = (2 == TowerAndBossState.field_e))) {
                                        AsyncUrlDownload.field_j = 15;
                                        decompiledFrameRemainder1 = (var4 != 0);
                                      }
                                      if (decompiledFrameRemainder1) {
                                        AsyncUrlDownload.field_j = 14;
                                        decompiledFrameRemainder1 = (var4 != 0);
                                      }
                                    }
                                    if ((decompiledFrameRemainder1) &&
                                      (decompiledFrameRemainder1 = (this.field_L == 13))) {
                                      AsyncUrlDownload.field_j = 7;
                                      decompiledFrameRemainder1 = (var4 != 0);
                                    }
                                  }
                                }
                                if (decompiledFrameRemainder1) {
                                  AsyncUrlDownload.field_j = 10;
                                  decompiledFrameRemainder1 = (var4 != 0);
                                }
                              }
                            }
                          }
                        }
                        if (decompiledFrameRemainder1) {
                          AsyncUrlDownload.field_j = 0;
                          decompiledFrameRemainder1 = (var4 != 0);
                        }
                      }
                      if (decompiledFrameRemainder1) {
                        AsyncUrlDownload.field_j = 12;
                        decompiledFrameRemainder1 = (this.field_L == 0);
                        if ((decompiledFrameRemainder1) &&
                          (decompiledFrameRemainder1 = (!(this.field_j) ||
                          this.field_Q == 0))) {
                          LevelResultSubmission.field_w = false;
                          decompiledFrameRemainder1 = (var4 != 0);
                        }
                      }
                    }
                    if (decompiledFrameRemainder1) {
                      AsyncUrlDownload.field_j = 6;
                      if (var4 != 0) {
                        AsyncUrlDownload.field_j = 5;
                        AsyncUrlDownload.field_j = 13;
                        AsyncUrlDownload.field_j = 2;
                      }
                    }
                  } else {
                    AsyncUrlDownload.field_j = 5;
                    if (var4 != 0) {
                      AsyncUrlDownload.field_j = 13;
                      AsyncUrlDownload.field_j = 2;
                    }
                  }
                }
              } else {
                AsyncUrlDownload.field_j = 13;
                if (var4 != 0) {
                  AsyncUrlDownload.field_j = 2;
                }
              }
            } else {
              AsyncUrlDownload.field_j = 2;
            }
          }
          if (AsyncUrlDownload.field_j != this.field_g) {
            this.field_g = AsyncUrlDownload.field_j;
            this.field_p = AccountServiceResult.field_k;
          }
          boolean decompiledFrameRemainder0 = true;
          if (AsyncUrlDownload.field_j != 3) {
            if (AsyncUrlDownload.field_j == 2) {
              if (AccountServiceResult.field_k - this.field_p - TextLineMetrics.field_f[AsyncUrlDownload.field_j][TowerAndBossState.field_e] <= 0) {
                ArchiveSourceManager.field_g = 0;
                decompiledFrameRemainder0 = (var4 != 0);
              }
              if (decompiledFrameRemainder0) {
                ArchiveSourceManager.field_g = 1;
                decompiledFrameRemainder0 = (var4 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              if (DisplayMode.isActionAnimationState((byte) 101, this.field_L) ||
                0 == this.field_L &&
                AsyncUrlDownload.field_j == 12) {
                ArchiveSourceManager.field_g = this.field_kb;
                decompiledFrameRemainder0 = (var4 != 0);
              }
              if (decompiledFrameRemainder0) {
                ArchiveSourceManager.field_g = (AccountServiceResult.field_k - this.field_p) / TextLineMetrics.field_f[AsyncUrlDownload.field_j][TowerAndBossState.field_e];
                if ((-1 + EmailLoginCredentials.field_h[AsyncUrlDownload.field_j][TowerAndBossState.field_e]) <= ArchiveSourceManager.field_g &&
                  !SavedProgressAndConnectionStatus.field_b[AsyncUrlDownload.field_j][TowerAndBossState.field_e]) {
                  ArchiveSourceManager.field_g = EmailLoginCredentials.field_h[AsyncUrlDownload.field_j][TowerAndBossState.field_e] - 1;
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  ArchiveSourceManager.field_g = ArchiveSourceManager.field_g % EmailLoginCredentials.field_h[AsyncUrlDownload.field_j][TowerAndBossState.field_e];
                  decompiledFrameRemainder0 = (var4 != 0);
                }
              }
            }
          }
          if (decompiledFrameRemainder0) {
            boolean decompiledSharedTail0 = (this.field_L != 2);
            if (!decompiledSharedTail0) {
              this.field_v = true;
              ArchiveSourceManager.field_g = 0;
              decompiledSharedTail0 = (var4 != 0);
            }
            if (decompiledSharedTail0) {
              if (this.field_v) {
                this.field_v = false;
                this.field_p = AccountServiceResult.field_k;
              }
              if ((AccountServiceResult.field_k - this.field_p) > TextLineMetrics.field_f[AsyncUrlDownload.field_j][TowerAndBossState.field_e]) {
                this.field_eb = false;
              }
              ArchiveSourceManager.field_g = 1;
            }
          }
          if (AsyncUrlDownload.field_j == 1) {
            var3 = GameProgressAndPlayerNameSupport.field_g[TowerAndBossState.field_e][ArchiveSourceManager.field_g] ? 1 : 0;
            if (var3 != 0 &&
              0 == (-this.field_p + AccountServiceResult.field_k) % TextLineMetrics.field_f[AsyncUrlDownload.field_j][TowerAndBossState.field_e]) {
              IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, 3);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.BA(" + param0 + ')');
        }
    }

    private final boolean overlapsExitTile(byte param0, boolean param1) {
        int stackIn_22_0 = 0;
        int stackIn_22_1 = 0;
        int stackIn_42_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_45_1 = 0;
        int stackIn_63_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int stackIn_45_0Lifetime1;
        int stackIn_45_1Lifetime1;
        int var9Lifetime1;
        int var16Lifetime1;
        var17 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = this.x;
          var4 = 32 * var3_int;
          var6 = var4 + this.field_B * 32 / 256 + this.field_I;
          var7 = 2048;
          var8 = 0;
          if (var6 >= var7) {
            var6 = var6 % var7;
            var8 = 1;
          }
          var5 = var6 / 32;
          var9 = var3_int;
          var10 = var5;
          if (var8 != 0) {
            var10 = 63;
          }
          var11 = this.y;
          var12 = 64 * this.field_u / 256 + this.y * 64;
          var14 = -this.field_w + var12;
          if (var11 < 0) {
            var11 = 0;
          }
          var13 = var14 / 64;
          if (var13 < 0) {
            var13 = 0;
          }
          if (ClientTimingAndPlayback.field_g.field_a <= var11) {
            var11 = -1 + ClientTimingAndPlayback.field_g.field_a;
          }
          if (var13 >= ClientTimingAndPlayback.field_g.field_a) {
            var13 = -1 + ClientTimingAndPlayback.field_g.field_a;
          }
          if (param0 != 88) {
            this.field_j = true;
          }
          var15 = var9;
          while (true) {
            stackIn_22_0 = var15;
            stackIn_22_1 = var10;
            if (stackIn_22_0 <= stackIn_22_1) {
              stackIn_42_0 = var13;
              if (var17 == 0) {
                var16 = stackIn_42_0;
                while (var11 >= var16) {
                  stackIn_22_0 = -1;
                  stackIn_22_1 = ~(SingleChildWidgetContainer.field_E[var15][var16] & 32);
                  if (stackIn_22_0 > stackIn_22_1) {
                    if (param1) {
                      this.field_B = 0;
                      this.x = var15;
                      this.y = 1 + var16;
                      if (this.y >= ClientTimingAndPlayback.field_g.field_a) {
                        this.y = ClientTimingAndPlayback.field_g.field_a - 1;
                      }
                      this.field_u = 0;
                    }
                    return true;
                  }
                  var16++;
                }
                var15++;
                continue;
              }
            } else {
              stackIn_42_0 = var8;
            }
            boolean decompiledFrameCompleted0 = true;
            if (stackIn_42_0 != 0) {
              var10 = var5;
              var9Lifetime1 = 0;
              var15 = var9Lifetime1;
              while (true) {
                stackIn_45_0 = var15;
                stackIn_45_1 = var10;
                if (stackIn_45_0 > stackIn_45_1) {
                  break;
                }
                stackIn_63_0 = var13;
                if (var17 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                var16Lifetime1 = stackIn_63_0;
                while (var11 >= var16Lifetime1) {
                  stackIn_45_0Lifetime1 = 0;
                  stackIn_45_1Lifetime1 = SingleChildWidgetContainer.field_E[var15][var16Lifetime1] & 32;
                  if (stackIn_45_0Lifetime1 < stackIn_45_1Lifetime1) {
                    if (param1) {
                      this.field_B = 0;
                      this.y = 1 + var16Lifetime1;
                      this.x = var15;
                      this.field_u = 0;
                      if (this.y >= ClientTimingAndPlayback.field_g.field_a) {
                        this.y = -1 + ClientTimingAndPlayback.field_g.field_a;
                      }
                    }
                    return true;
                  }
                  var16Lifetime1++;
                }
                var15++;
              }
            }
            if (decompiledFrameCompleted0) {
              stackIn_63_0 = 0;
            }
            return stackIn_63_0 != 0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.OB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void awardPickupScoreAndUpdateCounters(int param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 0;
          var4 = param0 - 8;
          if (param1 >= ~var4 &&
            var4 < 4) {
            var3_int = MusicPatchEnvelope.field_d * ViewportSizingController.field_d[var4];
            ContactEntry.field_lb = ContactEntry.field_lb + 1;
            if (param0 == 11) {
              GzipDecoder.field_c[CommonInterfaceAssets.field_c] = TowerProjectionAndSpriteState.bitwiseOr(GzipDecoder.field_c[CommonInterfaceAssets.field_c], 1 << -1 + TowerEntityAndLevelState.field_e);
            }
          }
          if (param0 == 13 &&
            NetworkArchiveRequest.field_B >= 10) {
            var3_int = MusicPatchEnvelope.field_d * 500;
          }
          ArchiveIndex.field_o = ArchiveIndex.field_o + var3_int;
          GameScreen.field_c = GameScreen.field_c - var3_int;
          BenefitsAndTileCollisionState.field_j = BenefitsAndTileCollisionState.field_j - 1;
          GameProgressAndPlayerNameSupport.field_f = GameProgressAndPlayerNameSupport.field_f - DiskArchiveRequest.field_z;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.GB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawEnemyOrProjectileFrame(int param0, int param1, int param2, int param3, int param4, int param5) {
        int stackIn_7_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var13Lifetime1;
        int var7_intLifetime1Lifetime1;
        int var8Lifetime1Lifetime1;
        var15 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param4 <= 13) {
            return;
          }
          var7_int = 0;
          var8 = 0;
          stackIn_7_0 = (0 <= this.field_a) ? 0 : 1;
          var9 = stackIn_7_0;
          var10 = HighscoreQuery.field_s[AccountRegistrationPanel.field_T[this.type]];
          stackIn_11_0 = (0 >= this.field_G) ? 0 : 1;
          var11 = stackIn_11_0;
          var12 = DefaultTextWidgetRenderer.field_l[AccountRegistrationPanel.field_T[this.type]] ? 1 : 0;
          if (this.type == 23) {
            RandomAccessCacheFile.drawPulsingProjectileGlow(-996593372, param2, param3);
            return;
          }
          if (this.type == 24) {
            if (this.field_a < 0) {
              if (TowerPassageAndCombatState.field_f == null) {
                TowerPassageAndCombatState.field_f = new Sprite(NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[24]], HighscoreQuery.field_s[AccountRegistrationPanel.field_T[24]]);
              }
              TowerPassageAndCombatState.field_f.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              EditableTextField.field_O.drawFlippedHorizontal(0, 0);
              SectorCacheStore.field_f.bindAsTarget(110);
              TowerPassageAndCombatState.field_f.drawScaled(param2, param3, param5 - param2, HighscoreQuery.field_s[AccountRegistrationPanel.field_T[24]]);
              if (var15 == 0) {
                return;
              }
            }
            EditableTextField.field_O.drawScaled(param2, param3, -param2 + param5, HighscoreQuery.field_s[AccountRegistrationPanel.field_T[24]]);
            return;
          }
          if (0 <= AccountRegistrationPanel.field_T[this.type] &&
            AccountRegistrationPanel.field_T[this.type] < TowerProjectionSetup.field_d.length) {
            if (this.field_g >= 0 &&
              this.field_g < TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]].length) {
              if (this.variant >= 0 &&
                TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g].length > this.variant) {
                if (0 <= this.field_P &&
                  this.field_P < TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant].length) {
                  if (this.type == 5 &&
                    this.field_D == 0) {
                    SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
                    HealthIconAndSpriteBuffers.field_e.bindAsRenderTarget();
                    SoftwareRasterizer.clearRaster();
                    TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P].drawScaled(0, 0, param5 - param2, var10);
                    IndexedSpriteState.field_i.bindAsRenderTarget();
                    SoftwareRasterizer.clearRaster();
                    HealthIconAndSpriteBuffers.field_e.drawFlippedVertical(0, var10 - this.field_w >> 1);
                    SectorCacheStore.field_f.bindAsTarget(126);
                    SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                  }
                  if (var9 != 0) {
                    SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
                    HealthIconAndSpriteBuffers.field_e.bindAsRenderTarget();
                    SoftwareRasterizer.clearRaster();
                    TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P].drawScaled(0, 0, param5 - param2, var10);
                    CollectedSealAndAchievementState.field_e.bindAsRenderTarget();
                    SoftwareRasterizer.clearRaster();
                    if (5 != this.type ||
                      this.field_D != 0) {
                      HealthIconAndSpriteBuffers.field_e.drawFlippedHorizontal(0, 0);
                      if (var15 != 0) {
                        IndexedSpriteState.field_i.drawFlippedHorizontal(0, 0);
                      }
                    } else {
                      IndexedSpriteState.field_i.drawFlippedHorizontal(0, 0);
                    }
                    SectorCacheStore.field_f.bindAsTarget(112);
                    SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                  }
                  if (6 == this.field_g) {
                    if (0 == this.field_P &&
                      !this.field_T) {
                      if (var9 == 0) {
                        this.projectEntityBoundsToScreen(param1, param0, -128 + this.field_B, this.y, this.x, 22, 2657, -128 + this.field_u);
                      }
                      if (var9 != 0 ||
                        var15 != 0) {
                        this.projectEntityBoundsToScreen(param1, param0, 256 * (16 + (this.field_I - EmailAndAppletSupport.field_b[AccountRegistrationPanel.field_T[22]])) / 32 + this.field_B, this.y, this.x, 22, 2657, -128 + this.field_u);
                      }
                      TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[22]][1][this.variant][0].drawScaled(MusicPatchNode.field_n[0], MusicPatchNode.field_n[2], MusicPatchNode.field_n[1] - MusicPatchNode.field_n[0], HighscoreQuery.field_s[AccountRegistrationPanel.field_T[22]]);
                      if ((var15 != 0) && (this.field_P == 1 &&
                        !this.field_T)) {
                        if (var9 != 0) {
                          this.projectEntityBoundsToScreen(param1, param0, this.field_B + (-32 + (-EmailAndAppletSupport.field_b[AccountRegistrationPanel.field_T[22]] + this.field_I)) * 256 / 32, this.y, this.x, 22, 2657, -256 + this.field_u);
                        }
                        this.projectEntityBoundsToScreen(param1, param0, 256 + this.field_B, this.y, this.x, 22, 2657, this.field_u - 256);
                        TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[22]][1][this.variant][0].drawScaled(MusicPatchNode.field_n[0], MusicPatchNode.field_n[2], -MusicPatchNode.field_n[0] + MusicPatchNode.field_n[1], HighscoreQuery.field_s[AccountRegistrationPanel.field_T[22]]);
                      }
                    } else {
                      if (this.field_P == 1 &&
                        !this.field_T) {
                        if (var9 != 0) {
                          this.projectEntityBoundsToScreen(param1, param0, this.field_B + (-32 + (-EmailAndAppletSupport.field_b[AccountRegistrationPanel.field_T[22]] + this.field_I)) * 256 / 32, this.y, this.x, 22, 2657, -256 + this.field_u);
                        }
                        if (var9 == 0 ||
                          var15 != 0) {
                          this.projectEntityBoundsToScreen(param1, param0, 256 + this.field_B, this.y, this.x, 22, 2657, this.field_u - 256);
                        }
                        TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[22]][1][this.variant][0].drawScaled(MusicPatchNode.field_n[0], MusicPatchNode.field_n[2], -MusicPatchNode.field_n[0] + MusicPatchNode.field_n[1], HighscoreQuery.field_s[AccountRegistrationPanel.field_T[22]]);
                      }
                    }
                  }
                  regionExit1: {
                    if (this.type != 4 ||
                      this.field_g == 4) {
                      if (7 == this.type &&
                        this.field_m) {
                        if (0 != this.field_P) {
                          this.field_m = false;
                          if (var15 == 0) {
                            break regionExit1;
                          }
                        }
                        var13 = (AccountServiceResult.field_k - this.field_p << 7) / GameOverlayController.field_d[this.field_g][AccountRegistrationPanel.field_T[this.type]][this.variant] + 128;
                        if (var9 == 0) {
                          TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P].drawScaledAlpha(param2, param3, -param2 + param5, var10, var13);
                        }
                        if (var9 != 0 ||
                          var15 != 0) {
                          CollectedSealAndAchievementState.field_e.drawTransparentWithOpacity(-96 + (-param2 + param5 + param2), param3, var13);
                        }
                        if (var15 == 0) {
                          break regionExit1;
                        }
                      }
                      if ((var11 == 0 ||
                        this.field_g == 4) &&
                        (!ClientTimingAndPlayback.field_a ||
                        ~this.x != ~ClientTimingAndPlayback.field_g.field_l ||
                        ~ClientTimingAndPlayback.field_g.field_i != ~this.y)) {
                        if (var9 == 0) {
                          if (this.type == 5 &&
                            this.field_D == 0) {
                            var8Lifetime1 = param3 + var10 - 96;
                            var7_intLifetime1 = param2;
                            if (4 == this.field_g &&
                              var12 == 0) {
                              this.drawRotatingDefeatedSprite(IndexedSpriteState.field_i, var8Lifetime1, var7_intLifetime1, 102);
                              if (var15 == 0) {
                                break regionExit1;
                              }
                            }
                            IndexedSpriteState.field_i.drawTransparent(var7_intLifetime1, var8Lifetime1);
                            if (var15 == 0) {
                              break regionExit1;
                            }
                          }
                          var7_intLifetime1 = param2;
                          if (5 != this.type) {
                            var8Lifetime1 = param3;
                            if (var15 != 0) {
                              var8Lifetime1 = param3 - (var10 - this.field_w >> 1);
                            }
                          } else {
                            var8Lifetime1 = param3 - (var10 - this.field_w >> 1);
                          }
                          if (this.field_g != 4 ||
                            var12 != 0) {
                            TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P].drawScaled(var7_intLifetime1, var8Lifetime1, -param2 + param5, var10);
                            if (var15 == 0) {
                              break regionExit1;
                            }
                          }
                          SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
                          HealthIconAndSpriteBuffers.field_e.bindAsRenderTarget();
                          SoftwareRasterizer.clearRaster();
                          TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P].drawScaled(0, 0, -param2 + param5, var10);
                          SectorCacheStore.field_f.bindAsTarget(100);
                          SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                          this.drawRotatingDefeatedSprite(HealthIconAndSpriteBuffers.field_e, var8Lifetime1, var7_intLifetime1, 34);
                          if (var15 == 0) {
                            break regionExit1;
                          }
                        }
                        if (this.type != 5 ||
                          this.field_D != 0) {
                          if (this.type != 22 ||
                            !this.field_q) {
                            var8Lifetime1 = param3 - (var10 - this.field_w >> 1);
                            var7_intLifetime1 = -96 + param5 + (-param2 + param2);
                            if (4 == this.field_g &&
                              var12 == 0) {
                              this.drawRotatingDefeatedSprite(CollectedSealAndAchievementState.field_e, var8Lifetime1, var7_intLifetime1, 103);
                              if (var15 == 0) {
                                break regionExit1;
                              }
                            }
                            CollectedSealAndAchievementState.field_e.drawTransparent(var7_intLifetime1, var8Lifetime1);
                            if (var15 == 0) {
                              break regionExit1;
                            }
                          }
                          CollectedSealAndAchievementState.field_e.drawTransparent(param2 + (-param2 + param5) - 96, param3);
                          if (var15 == 0) {
                            break regionExit1;
                          }
                        }
                        var8Lifetime1 = param3 - 96 + var10;
                        var7_intLifetime1 = param5 + (-param2 - 96) + param2;
                        if (4 == this.field_g &&
                          var12 == 0) {
                          this.drawRotatingDefeatedSprite(CollectedSealAndAchievementState.field_e, var8Lifetime1, var7_intLifetime1, 74);
                          if (var15 == 0) {
                            break regionExit1;
                          }
                        }
                        CollectedSealAndAchievementState.field_e.drawTransparent(var7_intLifetime1, var8Lifetime1);
                        if (var15 == 0) {
                          break regionExit1;
                        }
                      }
                      var13Lifetime1 = 0;
                      var14 = this.field_G;
                      if (var14 < 0) {
                        var14 = 0;
                      }
                      if (10 < var14) {
                        var14 = 10;
                      }
                      if (var14 <= 5) {
                        var13Lifetime1 = (1275 - var14 * 255) / 5;
                      }
                      if (var14 > 5 ||
                        var15 != 0) {
                        var13Lifetime1 = (255 * var14 - 1275) / 5;
                      }
                      if (ClientTimingAndPlayback.field_a &&
                        this.x == ClientTimingAndPlayback.field_g.field_l &&
                        ~ClientTimingAndPlayback.field_g.field_i == ~this.y) {
                        var13Lifetime1 = 1;
                      }
                      if (var13Lifetime1 <= 0) {
                        var13Lifetime1 = 1;
                      }
                      boolean decompiledFrameRemainder0 = true;
                      if (var9 == 0) {
                        if (5 == this.type &&
                          this.field_D == 0) {
                          var7_intLifetime1Lifetime1 = param2;
                          var8Lifetime1Lifetime1 = var10 - 96 + param3;
                          IndexedSpriteState.field_i.drawBlendedTowardColor(var7_intLifetime1Lifetime1, var8Lifetime1Lifetime1, var13Lifetime1, 16711680);
                          decompiledFrameRemainder0 = (var15 != 0);
                        }
                        if (decompiledFrameRemainder0) {
                          var8Lifetime1Lifetime1 = param3;
                          var7_intLifetime1Lifetime1 = param2;
                          if (5 == this.type) {
                            var8Lifetime1Lifetime1 = -(var10 - this.field_w >> 1) + var8Lifetime1Lifetime1;
                          }
                          TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P].drawBlendedTowardColor(var7_intLifetime1Lifetime1, var8Lifetime1Lifetime1, var13Lifetime1, 16711680);
                        }
                      }
                      if ((decompiledFrameRemainder0) &&
                        (var9 != 0 ||
                        var15 != 0)) {
                        if (this.type != 5 ||
                          this.field_D != 0) {
                          var8Lifetime1Lifetime1 = param3;
                          var7_intLifetime1Lifetime1 = param2 + (-96 - (-param5 + param2));
                          if (this.type == 5) {
                            var8Lifetime1Lifetime1 = -(-this.field_w + var10 >> 1) + var8Lifetime1Lifetime1;
                          }
                          CollectedSealAndAchievementState.field_e.drawBlendedTowardColor(var7_intLifetime1Lifetime1, var8Lifetime1Lifetime1, var13Lifetime1, 16711680);
                          if (var15 != 0) {
                            var8Lifetime1Lifetime1 = param3 - 96 + var10;
                            var7_intLifetime1Lifetime1 = -param2 + param5 - 96 + param2;
                            CollectedSealAndAchievementState.field_e.drawBlendedTowardColor(var7_intLifetime1Lifetime1, var8Lifetime1Lifetime1, var13Lifetime1, 16711680);
                          }
                        } else {
                          var8Lifetime1Lifetime1 = param3 - 96 + var10;
                          var7_intLifetime1Lifetime1 = -param2 + param5 - 96 + param2;
                          CollectedSealAndAchievementState.field_e.drawBlendedTowardColor(var7_intLifetime1Lifetime1, var8Lifetime1Lifetime1, var13Lifetime1, 16711680);
                        }
                      }
                      if (var15 != 0) {
                        this.drawRocketWithExhaustTrail(param3, param5, (byte) 87, param2, TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P], this.field_P);
                      }
                    } else {
                      this.drawRocketWithExhaustTrail(param3, param5, (byte) 87, param2, TowerProjectionSetup.field_d[AccountRegistrationPanel.field_T[this.type]][this.field_g][this.variant][this.field_P], this.field_P);
                    }
                  }
                  if (this.field_g == 7) {
                    this.drawThudderAfterimages(param0, this.field_P, param1, (byte) 100);
                  }
                  return;
                }
                return;
              }
              return;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var7), "qe.Q(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    private final void resetSecondBossNonAttackState(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = TowerWallArtwork.isBossAttackState(-4275, this.field_L) ? 1 : 0;
          if (param0 <= 35) {
            this.field_B = 127;
          }
          if (var2_int != 0) {
            return;
          }
          if (13 == this.field_L) {
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          var3 = EnemyIndexAndChatSupport.field_d;
          if (var3 == 1 &&
            var4 == 0) {
            this.field_L = 0;
            return;
          } else {
            decompiledFrameRemainder0 = (0 == var3);
          }
          if (decompiledFrameRemainder0) {
            this.field_L = 0;
            if (var4 == 0) {
              return;
            }
          }
          this.field_L = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.M(" + param0 + ')');
        }
    }

    private final void markEntityDefeatedAndStop(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.field_q = true;
          this.field_jb = param0;
          this.field_D = 0;
          this.field_h = 0;
          this.field_Q = 0;
          this.field_L = 13;
          if (this.type != 22 &&
            this.type != 7) {
            return;
          }
          CheckboxWidget.playPositionalSoundEffect(35, BufferedSocket.field_p.y, this.variant, 4, BufferedSocket.field_p.x, AccountRegistrationPanel.field_T[this.type], this.y, this.x);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.W(" + param0 + ')');
        }
    }

    final void drawLevelEntity(byte param0, int param1, int param2) {
        int[][] stackIn_132_0;
        int stackIn_132_1;
        int stackIn_132_2;
        int stackIn_132_3;
        boolean stackIn_133_4;
        int[][] stackIn_156_0;
        int stackIn_156_1;
        int stackIn_156_2;
        int stackIn_156_3;
        boolean stackIn_157_4 = false;
        int[][] stackIn_163_0;
        int stackIn_163_1;
        int stackIn_163_2;
        int stackIn_163_3;
        boolean stackIn_164_4;
        int stackIn_177_0 = 0;
        int stackIn_177_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        Object var11 = null;
        int var12 = 0;
        int var13 = 0;
        String var14_ref_String = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        Object var11Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        int var14Lifetime1;
        var19 = TorChallenge.field_F ? 1 : 0;
        try {
          if (19 == this.type &&
            !DebouncedFieldValidator.field_b) {
            return;
          }
          var4_int = MusicPatchNode.field_n[0];
          var5 = MusicPatchNode.field_n[1];
          var6 = MusicPatchNode.field_n[2];
          var7 = -112 / ((-25 - param0) / 49);
          var10 = 0;
          if (var5 > var4_int) {
            var11 = null;
            if (TriangleMesh.isTileIndexedEnemyType(this.type, -1)) {
              this.drawEnemyOrProjectileFrame(param1, param2, var4_int, var6, 47, var5);
            }
            var13 = 0;
            if (this.type >= 8 &&
              11 >= this.type) {
              if (100 <= FullscreenFocusCanvas.field_c) {
                FullscreenFocusCanvas.field_c = FullscreenFocusCanvas.field_c % 100;
              }
              var8 = 16;
              var9 = FullscreenFocusCanvas.field_c * var8 / 100;
              if (var9 >= 9) {
                var9 = var8 - var9;
                var10 = 1;
              }
              var11 = TooltipAndWidgetTheme.field_c[-8 + this.type][var9];
              var13 = 1;
            }
            if (this.type == 15) {
              var11 = TourAndOverlayState.field_a[3];
              var13 = 1;
            }
            if (this.type == 18) {
              var9Lifetime1 = 7;
              if (CommonInterfaceAssets.field_c == 0) {
                var9Lifetime1 = 7;
                if (var19 != 0) {
                  if (CommonInterfaceAssets.field_c == 1) {
                    var9Lifetime1 = 8;
                    if (var19 != 0 &&
                      CommonInterfaceAssets.field_c == 2) {
                      var9Lifetime1 = 9;
                    }
                  } else {
                    if (CommonInterfaceAssets.field_c == 2) {
                      var9Lifetime1 = 9;
                    }
                  }
                }
              } else {
                if (CommonInterfaceAssets.field_c == 1) {
                  var9Lifetime1 = 8;
                  if (var19 != 0 &&
                    CommonInterfaceAssets.field_c == 2) {
                    var9Lifetime1 = 9;
                  }
                } else {
                  if (CommonInterfaceAssets.field_c == 2) {
                    var9Lifetime1 = 9;
                  }
                }
              }
              var11 = TourAndOverlayState.field_a[var9Lifetime1];
              var13 = 1;
            }
            if (this.type == 19) {
              var13 = 1;
              var11 = TourAndOverlayState.field_a[5];
            }
            if (this.type == 12 &&
              0 >= ShortValueRequest.field_l) {
              var13 = 1;
              var11 = TourAndOverlayState.field_a[0];
            }
            if (this.type == 13 && (!(ShortValueRequest.field_l <= 0) ||
              ClientTimingAndPlayback.field_a)) {
              var13 = 1;
              var6 += 16;
              var11 = TourAndOverlayState.field_a[1];
            }
            if (this.type == 14) {
              var11 = TourAndOverlayState.field_a[6];
              var13 = 1;
            }
            if (var13 != 0) {
              if (var10 != 0) {
                if (GameScreen.field_i == null) {
                  GameScreen.field_i = new Sprite(TooltipAndWidgetTheme.field_c[0][0].fullWidth, TooltipAndWidgetTheme.field_c[0][0].fullHeight);
                }
                SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
                GameScreen.field_i.bindAsRenderTarget();
                SoftwareRasterizer.clearRaster();
                ((Sprite) (var11)).drawFlippedHorizontal(0, 0);
                SectorCacheStore.field_f.bindAsTarget(-117);
                SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                var11 = GameScreen.field_i;
              }
              boolean decompiledFrameRemainder1 = true;
              SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
              SoftwareRasterizer.intersectClip(var4_int, var6, var4_int + ((Sprite) (var11)).fullWidth, ((Sprite) (var11)).fullHeight + var6);
              if (ClientTimingAndPlayback.field_a &&
                ~this.x == ~ClientTimingAndPlayback.field_g.field_l &&
                ~this.y == ~ClientTimingAndPlayback.field_g.field_i) {
                ((Sprite) (var11)).drawMask(var4_int, var6, 16711680);
                decompiledFrameRemainder1 = (var19 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (this.type == 15 &&
                  BufferedSocket.field_p != null && (~this.x == ~BufferedSocket.field_p.field_r &&
                  ~this.y == ~BufferedSocket.field_p.field_f ||
                  !this.field_nb)) {
                  if (!ProgressMessageDialog.field_pb[-(TowerEntityAndLevelState.field_e * 5) + this.variant]) {
                    if (KeyboardAndLoginSupport.field_e == null) {
                      KeyboardAndLoginSupport.field_e = new Sprite(16 + ((Sprite) (var11)).fullWidth, ((Sprite) (var11)).fullHeight + 16);
                    }
                    KeyboardAndLoginSupport.field_e.bindAsRenderTarget();
                    SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                    SoftwareRasterizer.clearRaster();
                    ((Sprite) (var11)).drawBlendedTowardColor(0, 0, -(this.field_D * 5) + 255, 16777215);
                    SectorCacheStore.field_f.bindAsTarget(115);
                    KeyboardAndLoginSupport.field_e.drawTransparent(var4_int, var6);
                    var11 = KeyboardAndLoginSupport.field_e;
                    decompiledFrameRemainder1 = (var19 != 0);
                  }
                  if (decompiledFrameRemainder1) {
                    TourAndOverlayState.field_a[4].drawTransparent(var4_int, var6);
                    decompiledFrameRemainder1 = (var19 != 0);
                  }
                }
                if (decompiledFrameRemainder1) {
                  if (15 != this.type) {
                    if (0 < this.field_G &&
                      this.field_G % 4 >= 2) {
                      ((Sprite) (var11)).drawMask(var4_int, var6, 16777215);
                      decompiledFrameRemainder1 = (var19 != 0);
                    }
                    if (decompiledFrameRemainder1) {
                      ((Sprite) (var11)).drawTransparent(var4_int, var6);
                      if (var19 != 0) {
                        ((Sprite) (var11)).drawTransparent(var4_int, var6);
                        SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                        stackIn_132_0 = GameSocketAndScoreSupport.field_c;
                        stackIn_132_1 = var6;
                        stackIn_132_2 = ((Sprite) (var11)).fullHeight;
                        stackIn_132_3 = 4;
                        stackIn_133_4 = (SpriteDecodeAndPreviewSupport.field_d % 8 == 0);
                        AchievementSubmission.drawRadialGlowParticles(stackIn_132_0, stackIn_132_1, stackIn_132_2, stackIn_132_3, stackIn_133_4, 4, -1012815519, ((Sprite) (var11)).fullWidth, var4_int, 10);
                      }
                    }
                  } else {
                    ((Sprite) (var11)).drawTransparent(var4_int, var6);
                    SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                    stackIn_132_0 = GameSocketAndScoreSupport.field_c;
                    stackIn_132_1 = var6;
                    stackIn_132_2 = ((Sprite) (var11)).fullHeight;
                    stackIn_132_3 = 4;
                    stackIn_133_4 = (SpriteDecodeAndPreviewSupport.field_d % 8 == 0);
                    AchievementSubmission.drawRadialGlowParticles(stackIn_132_0, stackIn_132_1, stackIn_132_2, stackIn_132_3, stackIn_133_4, 4, -1012815519, ((Sprite) (var11)).fullWidth, var4_int, 10);
                  }
                }
              }
              if (this.field_L == 14) {
                var15 = -8 + this.type;
                if (0 <= var15 &&
                  var15 < ViewportSizingController.field_d.length) {
                  var14_ref_String = Integer.toString(MusicPatchEnvelope.field_d * ViewportSizingController.field_d[var15]);
                  var16 = var4_int + (((Sprite) (var11)).fullWidth >> 1);
                  var17 = 24;
                  var18 = var6 + (((Sprite) (var11)).fullHeight >> 1) - ((var17 >> 1) - 6);
                  ArchiveIndex.field_x.drawCentred(var14_ref_String, var16, var18, 0, -1);
                }
              }
              if (this.type == 19 &&
                ClientTimingAndPlayback.field_a) {
                ArchiveIndex.field_x.drawString("X:" + this.x + " Y:" + this.y, var4_int, var6, 0, -1);
              }
              SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
              if (this.type != 13) {
                if (this.type == 12) {
                  stackIn_156_0 = SpriteAndPanelRenderSupport.field_f;
                  stackIn_156_1 = var6;
                  stackIn_156_2 = TourAndOverlayState.field_a[4].fullHeight;
                  stackIn_156_3 = 4;
                  stackIn_157_4 = (0 == SpriteDecodeAndPreviewSupport.field_d % 8);
                  AchievementSubmission.drawRadialGlowParticles(stackIn_156_0, stackIn_156_1, stackIn_156_2, stackIn_156_3, stackIn_157_4, 4, -1012815519, TourAndOverlayState.field_a[4].fullWidth, var4_int, 2);
                  if (var19 != 0) {
                    stackIn_163_0 = TowerProjectionAndSpriteState.field_f[SoundEffectPlayback.nextGameRandomInt((byte) 57, 10)];
                    stackIn_163_1 = var6 + (TourAndOverlayState.field_a[5].fullWidth >> 2);
                    stackIn_163_2 = TourAndOverlayState.field_a[5].fullHeight >> 1;
                    stackIn_163_3 = 4;
                    stackIn_164_4 = (0 == SpriteDecodeAndPreviewSupport.field_d % 8);
                    AchievementSubmission.drawRadialGlowParticles(stackIn_163_0, stackIn_163_1, stackIn_163_2, stackIn_163_3, stackIn_164_4, 4, -1012815519, TourAndOverlayState.field_a[5].fullWidth >> 1, (TourAndOverlayState.field_a[5].fullWidth >> 2) + var4_int, 2);
                  }
                }
              } else {
                stackIn_163_0 = TowerProjectionAndSpriteState.field_f[SoundEffectPlayback.nextGameRandomInt((byte) 57, 10)];
                stackIn_163_1 = var6 + (TourAndOverlayState.field_a[5].fullWidth >> 2);
                stackIn_163_2 = TourAndOverlayState.field_a[5].fullHeight >> 1;
                stackIn_163_3 = 4;
                stackIn_164_4 = (0 == SpriteDecodeAndPreviewSupport.field_d % 8);
                AchievementSubmission.drawRadialGlowParticles(stackIn_163_0, stackIn_163_1, stackIn_163_2, stackIn_163_3, stackIn_164_4, 4, -1012815519, TourAndOverlayState.field_a[5].fullWidth >> 1, (TourAndOverlayState.field_a[5].fullWidth >> 2) + var4_int, 2);
              }
            }
            var12 = 0;
            if (this.type == 20) {
              var13Lifetime1 = 5;
              var14 = 0;
              while (true) {
                boolean decompiledFrameRemainder0 = true;
                if (var13Lifetime1 > var14) {
                  stackIn_177_0 = -1;
                  stackIn_177_1 = ~(1 << var14 & EmailValidationError.field_a);
                  if (var19 == 0) {
                    if (stackIn_177_0 <= stackIn_177_1) {
                    }
                    var14++;
                    continue;
                  }
                } else {
                  decompiledFrameRemainder0 = !(!ClientTimingAndPlayback.field_a);
                  if (decompiledFrameRemainder0) {
                    stackIn_177_0 = var4_int;
                    stackIn_177_1 = var6;
                  }
                }
                if (decompiledFrameRemainder0) {
                  SoftwareRasterizer.drawRectangleOutline(stackIn_177_0, stackIn_177_1, -var4_int + var5, 128, 16777215);
                }
                if (!ClientTimingAndPlayback.field_a) {
                  break;
                }
                if (this.x != ClientTimingAndPlayback.field_g.field_l) {
                  break;
                }
                if (ClientTimingAndPlayback.field_g.field_i != this.y) {
                  break;
                }
                SoftwareRasterizer.fillRectangle(var4_int, var6, var5 - var4_int, 128, 16711680);
                break;
              }
            }
            if (this.type == 0 &&
              !ClientTimingAndPlayback.field_a) {
              if (GameKeyHandler.field_b &&
                BufferedSocket.field_p.field_L != 19 &&
                20 != BufferedSocket.field_p.field_L &&
                18 != BufferedSocket.field_p.field_L) {
                this.drawPlayerAfterimageTrail(var12, param2, var6, var4_int, var5, (byte) -119);
                if (var19 == 0) {
                  return;
                }
              }
              this.drawPlayerAnimationFrame((Sprite) null, var6, var5, (int[]) null, var12, -20861, var4_int, 0);
              if (var19 == 0) {
                return;
              }
            }
            if (0 != this.type ||
              !ClientTimingAndPlayback.field_a) {
              if (this.type != 28) {
                return;
              }
              this.drawBossAnimationFrame(var12, var6, var5, (byte) -66, var4_int);
              if (var19 == 0) {
                return;
              }
            }
            var13Lifetime2 = param1 / 32;
            var14Lifetime1 = 0;
            if (BufferedSocket.field_p.x >= var13Lifetime2) {
              var14Lifetime1 = -var13Lifetime2 + BufferedSocket.field_p.x;
              if (!(var14Lifetime1 < 32)) {
                var14Lifetime1 -= 32;
                if ((var19 != 0) &&
                  (BufferedSocket.field_p.x < var13Lifetime2)) {
                  var14Lifetime1 = var13Lifetime2 - BufferedSocket.field_p.x;
                  if (32 <= var14Lifetime1) {
                    var14Lifetime1 -= 32;
                  }
                }
              }
            } else {
              if (BufferedSocket.field_p.x < var13Lifetime2) {
                var14Lifetime1 = var13Lifetime2 - BufferedSocket.field_p.x;
                if (32 <= var14Lifetime1) {
                  var14Lifetime1 -= 32;
                }
              }
            }
            if (var14Lifetime1 < 16) {
              var11Lifetime1 = LoadingDialogAndSpriteEffects.field_c[0][0][0];
              var12Lifetime1 = -(var5 - var4_int);
              var6 -= 32;
              ((Sprite) (var11Lifetime1)).drawTransparent(var4_int + var12Lifetime1, var6);
              if (~ClientTimingAndPlayback.field_g.field_l == ~this.x &&
                ClientTimingAndPlayback.field_g.field_i == this.y) {
                ((Sprite) (var11Lifetime1)).drawMask(var12Lifetime1 + var4_int, var6, 16711680);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "qe.JB(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void alignEntityToTileSurface(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.x < 64 &&
            ClientTimingAndPlayback.field_g.field_a > this.y) {
            if (0 < (8 & SingleChildWidgetContainer.field_E[this.x][this.y])) {
              this.field_u = 192;
            }
            if ((SingleChildWidgetContainer.field_E[this.x][this.y] & 4) > 0) {
              this.field_u = 128;
            }
            if ((SingleChildWidgetContainer.field_E[this.x][this.y] & 2) > 0) {
              this.field_u = 64;
            }
            if (!param0) {
              this.field_r = 12;
            }
            if ((SingleChildWidgetContainer.field_E[this.x][this.y] & 1) > 0) {
              this.field_u = 0;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.WA(" + param0 + ')');
        }
    }

    private final void advanceBossAttackSequence(boolean param0, int param1) {
        boolean discarded$0 = false;
        int stackIn_34_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var4Lifetime1;
        int var8Lifetime1;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = AccountServiceResult.field_i[this.field_L][TowerAndBossState.field_e];
          if (var3_int < 0) {
            return;
          }
          var6 = -122 / ((-75 - param1) / 39);
          var4 = 0;
          var5 = ImageProducerRasterBuffer.field_l[TowerAndBossState.field_e][var3_int][this.field_kb] ? 1 : 0;
          var7 = TowerPassageAndCombatState.field_b[TowerAndBossState.field_e][var3_int][this.field_kb] ? 1 : 0;
          if (var5 != 0) {
            var8 = SoundCache.field_b[TowerAndBossState.field_e][var3_int][this.field_kb];
            if (var8 >= 0) {
              IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, var8);
            }
          }
          if ((var5 != 0 ||
            var7 != 0) && !TowerSoundAndEffectState.field_b) {
            boolean decompiledSharedTail0 = !(DelayedGamePacket.field_r);
            if (!decompiledSharedTail0) {
              discarded$0 = this.applyBossAttackHitToPlayer(-32);
              decompiledSharedTail0 = (var11 != 0);
            }
            if (decompiledSharedTail0) {
              DelayedGamePacket.field_r = this.applyBossAttackHitToPlayer(-7);
              if (DelayedGamePacket.field_r) {
                IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, 5);
              }
            }
          }
          if (param0) {
            this.applyBossAttackFrameMotion((byte) -42);
          }
          var8Lifetime1 = CheckboxRenderer.field_g[TowerAndBossState.field_e][var3_int][this.field_kb] - 1;
          var9 = ByteStorage.field_a[TowerAndBossState.field_e][var3_int][this.field_kb] ? 1 : 0;
          LinkTextRenderer.field_g = AmbientSoundController.field_a[TowerAndBossState.field_e][var3_int][this.field_kb][0];
          stackIn_34_0 = (var8Lifetime1 > this.field_D) ? 0 : 1;
          var10 = stackIn_34_0;
          var4Lifetime1 = AmbientSoundController.field_a[TowerAndBossState.field_e][var3_int][this.field_kb][1];
          if (this.field_L != 10 ||
            0 > this.field_h ||
            !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, -this.field_w + this.field_z)) {
            if (!this.field_ib ||
              var9 == 0 ||
              var10 == 0 ||
              LinkTextRenderer.field_g == 17) {
              if (var9 == 0 ||
                var10 == 0 ||
                17 == LinkTextRenderer.field_g) {
                if (var9 != 0 &&
                  var10 != 0 &&
                  LinkTextRenderer.field_g == 17) {
                  if (10 != this.field_L) {
                    if (this.field_L == 9) {
                      LevelResultSubmission.field_w = true;
                    }
                    this.field_L = 0;
                    QuickChatPhraseArchive.field_c = QuickChatPhraseArchive.field_c + 1;
                    if (WeightedCacheEntry.field_p[TowerAndBossState.field_e] <= QuickChatPhraseArchive.field_c) {
                      QuickChatPhraseArchive.field_c = 0;
                    }
                    DelayedGamePacket.field_r = false;
                    ArchiveLoadRequirement.field_b = false;
                    BufferedSocket.field_p.field_Y = false;
                    this.field_D = 0;
                  }
                  if (0 != TowerAndBossState.field_e) {
                    return;
                  }
                  if (10 != this.field_L) {
                    return;
                  }
                  if (TowerSceneRenderer.field_q) {
                    return;
                  }
                  TowerSceneRenderer.field_q = true;
                  if (0 < AchievementStateRequest.field_n) {
                    return;
                  }
                  AchievementStateRequest.field_n = 25;
                  if (var11 == 0) {
                    return;
                  }
                }
                if (var10 == 0) {
                  this.field_D = this.field_D + 1;
                  if (var11 == 0) {
                    return;
                  }
                }
                if (var5 != 0 &&
                  !DelayedGamePacket.field_r) {
                  IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, 2);
                }
                this.field_D = 0;
                this.field_kb = this.field_kb + 1;
                if (var11 == 0) {
                  return;
                }
              }
              if (TowerAndBossState.field_e == 1 &&
                8 == this.field_L &&
                !FullscreenFocusCanvas.field_a) {
                this.spawnHomingProjectile(-1);
                FullscreenFocusCanvas.field_a = true;
              }
              if (2 == TowerAndBossState.field_e &&
                this.field_L == 8 &&
                !FullscreenFocusCanvas.field_a) {
                this.spawnHorizontalProjectile((byte) 62);
                FullscreenFocusCanvas.field_a = true;
              }
              this.field_L = 0;
              BufferedSocket.field_p.field_Y = false;
              ArchiveLoadRequirement.field_b = false;
              this.field_D = 0;
              DelayedGamePacket.field_r = false;
              if (var11 == 0) {
                return;
              }
            }
            if (this.field_L != 10 &&
              10 == LinkTextRenderer.field_g) {
              this.field_h = -this.field_M;
            }
            if (2 == TowerAndBossState.field_e &&
              this.field_L == 8 &&
              !FullscreenFocusCanvas.field_a) {
              this.spawnHorizontalProjectile((byte) -117);
              FullscreenFocusCanvas.field_a = true;
            }
            DelayedGamePacket.field_r = false;
            ArchiveLoadRequirement.field_b = false;
            this.field_L = LinkTextRenderer.field_g;
            this.field_kb = var4Lifetime1;
            this.field_D = 0;
            BufferedSocket.field_p.field_Y = false;
            if (var11 == 0) {
              return;
            }
          }
          DelayedGamePacket.field_r = false;
          this.field_L = 2;
          this.field_D = 0;
          BufferedSocket.field_p.field_Y = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.TC(" + param0 + ',' + param1 + ')');
        }
    }

    private final boolean updateEnemyHorizontalMotion(boolean param0) {
        boolean stackIn_11_1 = false;
        int stackIn_14_2 = 0;
        boolean stackIn_15_3 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0) {
            this.field_l = -56;
          }
          if (0 != this.field_Q) {
            if (this.field_L != 0) {
              stackIn_11_1 = true;
            } else {
              stackIn_11_1 = this.field_mb;
            }
            stackIn_14_2 = -127;
            if (0 == this.field_L) {
              stackIn_15_3 = this.field_gb;
            } else {
              stackIn_15_3 = false;
            }
            var2_int = this.moveHorizontallyWithCollision(stackIn_11_1, (byte) stackIn_14_2, stackIn_15_3) ? 1 : 0;
            if (var2_int != 0) {
              if (this.type == 6) {
                AccountInputValue.playRateLimitedPositionalSound(this.x, BufferedSocket.field_p.y, AccountRegistrationPanel.field_T[this.type], this, this.y, -1, 4, BufferedSocket.field_p.x, 25, this.variant);
              }
              if (this.field_cb) {
                return true;
              }
              if (0 >= this.field_lb &&
                0 == this.field_L &&
                112 < this.field_D &&
                this.type == 3) {
                this.field_lb = 187 - this.field_D;
              }
              boolean decompiledFrameRemainder1 = true;
              if (this.field_lb <= 0 &&
                this.field_L == 0 &&
                112 < this.field_D &&
                this.type == 2) {
                this.field_lb = 187 - this.field_D;
                decompiledFrameRemainder1 = (var3 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (0 >= this.field_lb &&
                  this.field_L == 0 &&
                  this.field_k &&
                  this.type == 3) {
                  this.field_lb = 50;
                  if (0 >= this.field_Q) {
                    this.field_a = 1;
                    if (var3 != 0) {
                      this.field_a = -1;
                    }
                  } else {
                    this.field_a = -1;
                  }
                  this.field_k = false;
                  decompiledFrameRemainder1 = (var3 != 0);
                }
                if ((decompiledFrameRemainder1) && (0 >= this.field_lb &&
                  this.field_L == 0)) {
                  if (this.field_Q > 0) {
                    this.field_a = -1;
                    if (var3 != 0) {
                      this.field_a = 1;
                    }
                  } else {
                    this.field_a = 1;
                  }
                  this.field_lb = 50;
                }
              }
              this.field_Q = 0;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.type == 3 &&
            this.field_k &&
            this.field_c) {
            this.field_Q = this.field_Q - 1;
            decompiledFrameRemainder0 = (var3 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (this.type != 3 ||
              !this.field_k ||
              !this.field_N) {
              if (!this.field_c ||
                this.field_G > 0 ||
                this.field_L != 0) {
                if (!this.field_N ||
                  this.field_G > 0 ||
                  this.field_L != 0) {
                  if (this.field_c &&
                    -this.field_K < this.field_Q &&
                    this.field_L != 12) {
                    this.field_Q = this.field_Q - this.field_C;
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                  if ((decompiledFrameRemainder0) &&
                    (decompiledFrameRemainder0 = (this.field_N)) &&
                    (decompiledFrameRemainder0 = !(this.field_Q >= this.field_K)) &&
                    (decompiledFrameRemainder0 = (this.field_L != 12))) {
                    this.field_Q = this.field_Q + this.field_C;
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                }
                if (decompiledFrameRemainder0) {
                  if (this.field_Q <= this.field_K) {
                    this.field_Q = this.field_Q + this.field_C;
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    this.field_Q = this.field_Q - this.field_C;
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                if (this.field_Q >= -this.field_K) {
                  this.field_Q = this.field_Q - this.field_C;
                  if (var3 != 0) {
                    this.field_Q = this.field_Q + this.field_C;
                    this.field_Q = this.field_Q + 1;
                  }
                } else {
                  this.field_Q = this.field_Q + this.field_C;
                  if (var3 != 0) {
                    this.field_Q = this.field_Q + 1;
                  }
                }
              }
            } else {
              this.field_Q = this.field_Q + 1;
            }
          }
          boolean decompiledSharedTail0 = (this.type != 3 ||
            !(this.field_k));
          if (!decompiledSharedTail0) {
            AccountInputValue.playRateLimitedPositionalSound(this.x, BufferedSocket.field_p.y, AccountRegistrationPanel.field_T[this.type], this, this.y, -1, 7, BufferedSocket.field_p.x, 25, this.variant);
            decompiledSharedTail0 = (var3 != 0);
          }
          if ((decompiledSharedTail0) && (this.type == 4 &&
            !CheckboxWidget.field_Q)) {
            TowerPassageAndCombatState.updateNearestRocketeerActivity(25, BufferedSocket.field_p.y, (byte) 125, BufferedSocket.field_p.x);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.BB(" + param0 + ')');
        }
    }

    private final int findOverlappingHorizontalBand(int param0) {
        int[][] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int stackIn_13_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = ImageProducerRasterBuffer.field_q;
          var3 = 0;
          var4 = var2[var3][0];
          var4 = var4 * 32;
          var5 = var2[var3][1];
          var5 = var5 * 32;
          if (param0 != -26698) {
            this.field_k = true;
          }
          if ((this.field_e + this.field_I) <= var4 ||
            this.field_e >= var5) {
            var3 = 1;
            var4 = var2[var3][0];
            var5 = var2[var3][1];
            var4 = 32 * var4;
            var5 = var5 * 32;
          }
          if ((this.field_e + this.field_I) > var4 &&
            var5 > this.field_e) {
            stackIn_15_0 = var3;
            return stackIn_15_0;
          }
          stackIn_13_0 = -1;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.RA(" + param0 + ')');
        }
    }

    private final void moveSecondBossTowardVerticalLane(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        boolean stackIn_10_0 = false;
        boolean stackIn_23_0 = false;
        boolean stackIn_38_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = this.isWithinTileRegion((byte) -50, TextFieldFrameRenderer.field_s) ? 1 : 0;
          if (var2_int == 0) {
            EnemyIndexAndChatSupport.field_d = 2;
            this.field_h = 0;
            if (!BufferedCacheFile.field_e) {
              stackIn_10_0 = !(BufferedCacheFile.field_e);
              BufferedCacheFile.field_e = stackIn_10_0;
            }
            this.field_Q = 0;
            return;
          }
          var3 = this.findContainingHorizontalLane((byte) 109, false);
          if (var3 < 0) {
            EnemyIndexAndChatSupport.field_d = 2;
            if (!BufferedCacheFile.field_e) {
              stackIn_23_0 = !(BufferedCacheFile.field_e);
              BufferedCacheFile.field_e = stackIn_23_0;
            }
            this.field_h = 0;
            this.field_Q = 0;
            return;
          }
          if (param0 < 125) {
            return;
          }
          var4 = this.selectSecondBossTargetVerticalLane(false, var3);
          TextFieldValidator.field_k = this.selectSecondBossVerticalDirection(-16452, var3);
          this.adjustVerticalVelocityTowardTarget(-1);
          var5 = 1;
          this.applyGravityAndResolveVerticalCollision(true, var5 != 0);
          var6 = this.findContainingVerticalLane(true, -1);
          if (~var4 == ~var6) {
            EnemyIndexAndChatSupport.field_d = 1;
            if (!BufferedCacheFile.field_e) {
              stackIn_38_0 = !(BufferedCacheFile.field_e);
              BufferedCacheFile.field_e = stackIn_38_0;
            }
            this.field_h = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.D(" + param0 + ')');
        }
    }

    private final boolean isWithinTileRegion(byte param0, int[][] param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 32 * param1[0][0];
          var4 = 32 * (1 + param1[0][1]);
          if (param0 != -50) {
            this.resetEntityFlagsBeforeTick((byte) -32);
          }
          var5 = 64 * param1[1][0];
          var6 = 64 * (1 + param1[1][1]);
          var7 = this.field_e;
          var8 = var7 + this.field_I;
          var9 = this.field_z;
          var10 = var9 - this.field_w;
          if (var7 < var3_int) {
            return false;
          }
          if (var4 < var8) {
            return false;
          }
          if (var5 > var10) {
            return false;
          }
          if (var6 < var9) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_24_0 = var3;
          stackIn_24_1 = new StringBuilder().append("qe.ED(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    private final void drawThudderAfterimages(int param0, int param1, int param2, byte param3) {
        RuntimeException runtimeException = null;
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_13_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          if (SecondaryNodeDeque.field_j[param1][0] < 0) {
            SecondaryNodeDeque.field_j[param1][0] = this.x;
            SecondaryNodeDeque.field_j[param1][1] = this.field_B;
            SecondaryNodeDeque.field_j[param1][2] = this.y;
            SecondaryNodeDeque.field_j[param1][3] = this.field_u;
          }
          if (SecondaryNodeDeque.field_j[NineSliceFrame.field_b[7][AccountRegistrationPanel.field_T[3]][0] - 1][0] >= 0) {
            return;
          }
          var6 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var6 > param1))) {
            stackIn_13_0 = 256 - (param1 - var6) * 256 / (NineSliceFrame.field_b[7][AccountRegistrationPanel.field_T[3]][0] * 2 - 2);
            if (var8 == 0) {
              var5_int = stackIn_13_0;
              this.projectEntityBoundsToScreen(param2, param0, SecondaryNodeDeque.field_j[var6][1], SecondaryNodeDeque.field_j[var6][2], SecondaryNodeDeque.field_j[var6][0], this.type, 2657, SecondaryNodeDeque.field_j[var6][3]);
              TowerSoundAndEffectState.field_f[var6].drawScaledAlpha(MusicPatchNode.field_n[0], MusicPatchNode.field_n[2], MusicPatchNode.field_n[1] - MusicPatchNode.field_n[0], this.field_w, var5_int);
              var6++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_13_0 = -82 % ((param3 - 49) / 43);
          }
          var7 = stackIn_13_0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qe.FD(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final boolean isCenterAtOrAboveRegionMidpoint(int param0) {
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int stackIn_4_0 = 0;
        int stackIn_5_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = TextFieldFrameRenderer.field_s[param0];
          var3 = 16;
          var4 = var3 + 64 * var2[0];
          var5 = var2[1] * 64 + 64;
          var6 = var4 + var5 >> 1;
          var7 = this.field_z;
          var8 = var7 - this.field_w;
          var9 = var8 + var7 >> 1;
          stackIn_4_0 = (var9 > var6) ? 0 : 1;
          var10 = stackIn_4_0;
          stackIn_5_0 = var10;
          return stackIn_5_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.OA(" + param0 + ')');
        }
    }

    private final void tickHitRecoveryTimer(byte param0) {
        int var3 = 0;
        int stackIn_14_0 = 0;
        int stackIn_14_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameCompleted0 = true;
          if (this.field_G > 0) {
            this.field_G = this.field_G - 1;
            var2_int = 0;
            while (var2_int < 10) {
              stackIn_14_0 = this.type;
              stackIn_14_1 = SpriteAndPanelRenderSupport.field_g[var2_int];
              if (var3 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_14_0 == stackIn_14_1) {
                SectorCacheStore.propagateHorizontalKnockback(this, 75);
              }
              var2_int++;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_14_0 = param0;
            stackIn_14_1 = -42;
          }
          if (stackIn_14_0 >= stackIn_14_1) {
            this.field_db = -106;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.OC(" + param0 + ')');
        }
    }

    private final void applyBossAttackFrameMotion(byte param0) {
        int stackIn_5_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_33_0 = 0;
        int stackIn_37_0 = 0;
        boolean stackIn_107_1 = false;
        boolean stackIn_108_2 = false;
        boolean stackIn_115_1 = false;
        int stackIn_118_2 = 0;
        boolean stackIn_119_3 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = AccountServiceResult.field_i[this.field_L][TowerAndBossState.field_e];
          var3 = RasterStateAndInterfaceResources.field_b[TowerAndBossState.field_e][var2_int][this.field_kb];
          var4 = TowerProjectionSetup.field_j[TowerAndBossState.field_e][var2_int][this.field_kb];
          var5 = QuickChatFieldType.field_c[TowerAndBossState.field_e][var2_int][this.field_kb];
          stackIn_5_0 = (0 >= var3) ? 0 : 1;
          var6 = stackIn_5_0;
          if (param0 != -42) {
            return;
          }
          if ((var5 >= 0 ||
            this.field_h != 0) &&
            (var5 <= 0 ||
            0 == this.field_h)) {
            stackIn_20_0 = 0;
          } else {
            stackIn_20_0 = 1;
          }
          boolean decompiledFrameRemainder1 = true;
          var7 = stackIn_20_0;
          var8 = OfflineSessionAndSaveSupport.field_d[TowerAndBossState.field_e][var2_int][this.field_kb] ? 1 : 0;
          if ((!this.field_c ||
            this.field_a >= 0) && (!this.field_N ||
            this.field_a <= 0)) {
            stackIn_33_0 = 0;
            decompiledFrameRemainder1 = false;
          }
          else {
            stackIn_33_0 = 1;
          }
          var9 = stackIn_33_0;
          stackIn_37_0 = (var4 <= this.field_a * this.field_Q) ? 0 : 1;
          var10 = stackIn_37_0;
          if (var7 != 0) {
            this.field_h = this.field_h + var5;
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_L == 10) {
            var9 = 1;
            if (this.field_a < 0 &&
              -var4 < this.field_Q) {
              this.field_Q = this.field_Q - var3;
              decompiledFrameRemainder0 = (var12 != 0);
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameRemainder0 = !(this.field_a < 0)) &&
              (decompiledFrameRemainder0 = !(var4 <= this.field_Q))) {
              this.field_Q = this.field_Q + var3;
              decompiledFrameRemainder0 = (var12 != 0);
            }
          }
          if (decompiledFrameRemainder0) {
            if (var6 != 0 &&
              !DelayedGamePacket.field_r &&
              var10 != 0 && (var9 != 0 ||
              var8 != 0)) {
              this.field_Q = this.field_Q + this.field_a * var3;
              decompiledFrameRemainder0 = (var12 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (var6 != 0 &&
                !DelayedGamePacket.field_r &&
                var10 != 0) {
                this.field_Q = this.field_Q + this.field_a;
                decompiledFrameRemainder0 = (var12 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (var6 != 0) {
                  if (DelayedGamePacket.field_r &&
                    this.field_L != 9 &&
                    0 < this.field_a * this.field_Q) {
                    this.field_Q = this.field_Q - var3 * this.field_a;
                    if (var12 != 0) {
                      this.field_Q = (-var3 * (this.field_Q * this.field_a) >> 3) * this.field_a;
                    }
                  }
                } else {
                  this.field_Q = (-var3 * (this.field_Q * this.field_a) >> 3) * this.field_a;
                }
              }
            }
          }
          stackIn_107_1 = true;
          stackIn_108_2 = (this.field_L != 10);
          this.applyGravityAndResolveVerticalCollision(stackIn_107_1, stackIn_108_2);
          if (this.field_Q != 0) {
            stackIn_115_1 = (9 != this.field_L);
            stackIn_118_2 = -127;
            stackIn_119_3 = (this.field_L != 10);
            var11 = this.moveHorizontallyWithCollision(stackIn_115_1, (byte) stackIn_118_2, stackIn_119_3) ? 1 : 0;
            if (var11 != 0) {
              this.field_Q = 0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.AC(" + param0 + ')');
        }
    }

    private final void spawnRockProjectile(int param0) {
        RuntimeException decompiledCaughtException = null;
        LevelEntity var2 = null;
        RuntimeException var2_ref = null;
        try {
          this.field_Q = 0;
          if (param0 >= -104) {
            this.y = -10;
          }
          var2 = new LevelEntity(this.x, this.y, 22, this.variant);
          AccountServiceResult.registerLevelEntity(0, var2);
          boolean decompiledSharedTail0 = !(this.field_a > 0);
          if (!decompiledSharedTail0) {
            var2.field_B = this.field_B + 384 * this.field_a;
            decompiledSharedTail0 = (TorChallenge.field_F);
          }
          if ((decompiledSharedTail0) &&
            (this.field_a < 0)) {
            var2.field_B = 192 * this.field_a + this.field_B;
          }
          var2.field_u = -192 + this.field_u;
          var2.field_Q = this.field_a * 10;
          this.field_T = true;
          var2.field_a = this.field_a;
          var2.field_X = false;
          var2.field_i = false;
          var2.field_e = 32 * var2.x + var2.field_B * 32 / 256;
          var2.field_z = 64 * var2.field_u / 256 + var2.y * 64;
          CheckboxWidget.playPositionalSoundEffect(44, BufferedSocket.field_p.y, this.variant, 6, BufferedSocket.field_p.x, AccountRegistrationPanel.field_T[this.type], this.y, this.x);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.SC(" + param0 + ')');
        }
    }

    private final void spawnHorizontalProjectile(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        LevelEntity var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var2_int = BenefitsButtonHighlight.field_c[0] << 3;
          var3 = BenefitsButtonHighlight.field_c[1] << 3;
          var4 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[24]];
          var5 = new LevelEntity(this.x, this.y, 24, 0);
          var5.field_e = this.field_e;
          boolean decompiledSharedTail0 = !(this.field_a >= 0);
          if (!decompiledSharedTail0) {
            var5.field_e = var5.field_e + var2_int;
            decompiledSharedTail0 = (TorChallenge.field_F);
          }
          if (decompiledSharedTail0) {
            var5.field_a = -1;
            var5.field_e = var5.field_e + (this.field_I - var2_int - var4);
          }
          var5.field_z = var3 + this.field_z - this.field_w;
          var6 = -125 / ((param0 + 30) / 46);
          var7 = 2048;
          var8 = 64 * ClientTimingAndPlayback.field_g.field_a;
          if (var5.field_e >= var7) {
            var5.field_e = -var7 + var5.field_e;
          }
          if (var8 <= var5.field_z) {
            var5.field_z = -1 + var8;
          }
          if (var5.field_e < 0) {
            var5.field_e = var7 - var5.field_e;
          }
          if (0 > var5.field_z) {
            var5.field_z = 0;
          }
          var5.x = var5.field_e / 32;
          var5.field_u = var5.field_z % 64 * 256 / 64;
          var5.y = var5.field_z / 64;
          var5.field_B = var5.field_e % 32 * 256 / 32;
          var5.field_cb = true;
          AccountServiceResult.registerLevelEntity(0, var5);
          var5.field_D = 125;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.GC(" + param0 + ')');
        }
    }

    private final boolean isOnSameSideOfBoundaryAsPlayer(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int stackIn_7_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5Lifetime1;
        int var6Lifetime1;
        try {
          var2_int = ResizableModalDialog.field_S[TowerAndBossState.field_e];
          if (param0 != -16517) {
            return true;
          }
          var3 = BufferedSocket.field_p.field_e + (BufferedSocket.field_p.field_I >> 1);
          var4 = (this.field_I >> 1) + this.field_e;
          var5 = -var2_int + var3;
          var6 = var4 - var2_int;
          stackIn_7_0 = (0 <= var5) ? 1 : -1;
          var5Lifetime1 = stackIn_7_0;
          stackIn_11_0 = (var6 < 0) ? -1 : 1;
          var6Lifetime1 = stackIn_11_0;
          return (var6Lifetime1 == var5Lifetime1);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.HB(" + param0 + ')');
        }
    }

    private final boolean playerAttackBoundsOverlapEntity(LevelEntity param0, int param1, boolean param2) {
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        try {
          var4 = this;
          if (var4 != null &&
            ((LevelEntity) (var4)).type == 0) {
            if (param0 == null) {
              return false;
            }
            var5 = ((LevelEntity) (var4)).field_I / 2 + this.field_e;
            var6 = this.field_z - ((LevelEntity) (var4)).field_w / param1;
            var7 = CommonInterfaceAssets.field_c;
            var8 = EmailAndAppletSupport.field_e[this.field_L];
            var9 = SpriteState.field_w[var7][var8][this.field_kb];
            if (param2) {
              var9 = MusicPatchEnvelope.field_e;
            }
            var10 = var5 + var9[0];
            var11 = var9[1] + var6;
            var12 = var9[2];
            if (((LevelEntity) (var4)).field_a < 0) {
              var10 = 2 * var5 + (-var10 - var12);
            }
            var13 = var9[3];
            var14 = param0.field_e;
            if (-var10 + var14 > 1024) {
              var14 -= 2048;
            }
            if (-var10 + var14 < -1024) {
              var14 += 2048;
            }
            var15 = -param0.field_w + param0.field_z;
            var16 = param0.field_I;
            var17 = param0.field_w;
            if (ShortValueRequest.rectanglesOverlap(var17, var11, var16, var12, var13, var14, var10, (byte) 9, var15)) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_33_0 = var4_ref;
          stackIn_33_1 = new StringBuilder().append("qe.K(");
          if (param0 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final boolean moveHorizontallyWithCollision(boolean param0, byte param1, boolean param2) {
        int stackIn_65_0 = 0;
        TowerSceneRenderer stackIn_71_0;
        int stackIn_71_1;
        int stackIn_71_2;
        int stackIn_71_3;
        int stackIn_72_4 = 0;
        int stackIn_75_2 = 0;
        int stackIn_76_3 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 != -127) {
            this.projectEntityBoundsToScreen(83, -26, -56, 4, -8, -73, -64, -26);
          }
          var4_int = this.field_B;
          this.field_B = this.field_B + this.field_Q;
          if (this.field_Q >= 0) {
            var5 = 1;
            if (var7 != 0) {
              var5 = -1;
            }
          } else {
            var5 = -1;
          }
          boolean decompiledFrameRemainder0 = true;
          this.normalizeWrappedHorizontalTilePosition(-126);
          if (param2 &&
            ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.x * 32 + 32 * this.field_B / 256, this.field_w, this.field_I, -this.field_w + this.y * 64 + this.field_u * 64 / 256) &&
            ~var4_int != ~this.field_B &&
            !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, 32 * this.x + this.field_B * 32 / 256, this.field_w, this.field_I, 64 * this.field_u / 256 + 64 * this.y - this.field_w - 16)) {
            this.field_u = this.field_u - 64;
            decompiledFrameRemainder0 = !(this.field_u >= 0);
            if (decompiledFrameRemainder0) {
              this.field_u = this.field_u + 256;
              this.y = this.y - 1;
              decompiledFrameRemainder0 = !(0 <= this.y);
              if (decompiledFrameRemainder0) {
                this.y = this.y + ClientTimingAndPlayback.field_g.field_a;
                decompiledFrameRemainder0 = (var7 != 0);
              }
            }
          }
          if ((decompiledFrameRemainder0) && (param2 &&
            ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.x * 32 + 32 * (-(var5 * 256) + this.field_B) / 256, this.field_w, this.field_I, 16 + this.field_u * 64 / 256 + (this.y * 64 - this.field_w)) &&
            !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_B * 32 / 256 + this.x * 32, this.field_w, this.field_I, 16 + (this.y * 64 + (this.field_u * 64 / 256 - this.field_w))) &&
            ~this.field_B != ~var4_int &&
            ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(param1 + 129, this.field_B * 32 / 256 + 32 * this.x, this.field_w, this.field_I, 32 + 64 * this.field_u / 256 + this.y * 64 - this.field_w))) {
            this.field_u = this.field_u + 64;
            if (this.field_u >= 256) {
              this.y = this.y + 1;
              this.field_u = this.field_u - 256;
              if (SpriteAndPanelRenderSupport.field_i.field_a <= this.y) {
                this.y = this.y - SpriteAndPanelRenderSupport.field_i.field_a;
              }
            }
          }
          var6 = 0;
          scanLoop1: while (true) {
            if (ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, 32 * this.field_B / 256 + 32 * this.x, this.field_w, this.field_I, 64 * this.field_u / 256 + (this.y * 64 - this.field_w))) {
              stackIn_65_0 = ~var4_int;
              if (var7 != 0) {
                break scanLoop1;
              }
              if (stackIn_65_0 != ~this.field_B) {
                if (0 < this.field_Q) {
                  this.field_B = this.field_B - 1;
                } else {
                  this.field_B = this.field_B + 1;
                }
                this.normalizeWrappedHorizontalTilePosition(param1 ^ 3);
                var6 = 1;
                continue;
              }
            }
            stackIn_65_0 = param0 ? 1 : 0;
            break;
          }
          if (stackIn_65_0 == 0) {
            stackIn_71_0 = ClientTimingAndPlayback.field_g;
            stackIn_71_1 = 2;
            stackIn_71_2 = this.x * 32;
            stackIn_71_3 = -(32 * this.field_B / 256);
            if (this.field_a > 0) {
              stackIn_72_4 = this.field_I;
            } else {
              stackIn_72_4 = -this.field_I;
            }
            stackIn_75_2 = stackIn_71_2 - (stackIn_71_3 - stackIn_72_4);
            if (param2) {
              stackIn_76_3 = 56;
            } else {
              stackIn_76_3 = 8;
            }
            if (!((TowerSceneRenderer) (Object) stackIn_71_0).intersectsSolidTowerSurface(stackIn_71_1, stackIn_75_2, stackIn_76_3 + this.field_w, this.field_I, -this.field_w + (64 * this.field_u / 256 + this.y * 64))) {
              var6 = 1;
            }
          }
          this.field_z = 64 * this.field_u / 256 + 64 * this.y;
          this.field_e = 32 * this.x + 32 * this.field_B / 256;
          stackIn_81_0 = var6;
          return stackIn_81_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var4), "qe.AD(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final boolean canTraverseAdjacentTowerSurface(byte param0, int param1) {
        boolean discarded$0 = false;
        int stackIn_80_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var5Lifetime1;
        int var7Lifetime1;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != -25) {
            discarded$0 = this.playerAttackBoundsOverlapEntity((LevelEntity) null, 57, false);
          }
          var3_int = this.field_e;
          var4 = this.field_z - this.field_w;
          var7 = this.x;
          var8 = this.y;
          var5 = var3_int;
          var6 = var4;
          var10 = this.field_u;
          var9 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var9 >= 8))) {
            var5Lifetime1 = var3_int + 32 * (param1 * var9);
            var7Lifetime1 = this.x + var9 * param1;
            stackIn_80_0 = -2049;
            if (var11 == 0) {
              if (stackIn_80_0 > ~var5Lifetime1) {
                var5Lifetime1 -= 2048;
              }
              if (var7Lifetime1 >= 64) {
                var7Lifetime1 -= 64;
              }
              if (var5Lifetime1 < 0) {
                var5Lifetime1 += 2048;
              }
              if (var7Lifetime1 < 0) {
                var7Lifetime1 += 64;
              }
              boolean decompiledFrameRemainder0 = true;
              if (!ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(param0 + 27, var5Lifetime1, this.field_w, this.field_I, var6) ||
                ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, -16 + var6)) {
                if (!ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, var6) &&
                  !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, 16 + var6) &&
                  ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, 32 + var6)) {
                  var6 += 16;
                  var10 += 64;
                  if (!(var10 <= 256)) {
                    var8++;
                    var10 -= 256;
                  }
                  decompiledFrameRemainder0 = false;
                } else {
                  if (ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, var6) &&
                    ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(param0 + 27, var5Lifetime1, this.field_w, this.field_I, var6 - 16)) {
                    return false;
                  }
                  decompiledFrameRemainder0 = !(ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, var6));
                  if ((decompiledFrameRemainder0) &&
                    (decompiledFrameRemainder0 = !(ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, 16 + var6))) &&
                    (decompiledFrameRemainder0 = !(ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, var5Lifetime1, this.field_w, this.field_I, var6 + 32)))) {
                    return false;
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                var10 -= 64;
                var6 -= 16;
                if (var10 < 0) {
                  var10 += 256;
                  var8--;
                }
              }
              if (~BufferedSocket.field_p.x == ~var7Lifetime1 &&
                BufferedSocket.field_p.y == var8) {
                return true;
              }
              if (~var7Lifetime1 == ~BufferedSocket.field_p.x &&
                BufferedSocket.field_p.y == -1 + var8) {
                return true;
              }
              var9++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_80_0 = 0;
          }
          return stackIn_80_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "qe.RB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawPlayerAfterimageTrail(int param0, int param1, int param2, int param3, int param4, byte param5) {
        int stackIn_24_0 = 0;
        int stackIn_24_1 = 0;
        int stackIn_63_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var15Lifetime1;
        int var18Lifetime1;
        var19 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param5 > -29) {
            this.field_eb = false;
          }
          var15 = 0;
          var16 = 4;
          var14 = 160;
          var13 = 160;
          var15Lifetime1 = var16;
          if (null == TowerEntityAndLevelState.field_h) {
            TowerEntityAndLevelState.field_h = new Sprite(var13, var14);
            ClientTimingAndPacketState.field_d = new int[var16][4];
            ConfirmedEmailAvailabilityValidator.field_w = new int[var16][3];
            var17 = 0;
            while (true) {
              if (var17 < var16) {
                ConfirmedEmailAvailabilityValidator.field_w[var17][0] = 0;
                var17++;
                if (var19 == 0) {
                  continue;
                }
              } else {
                AchievementPopupEntry.field_m = 0;
                TourAndOverlayState.field_b = -1;
              }
              break;
            }
            RichTextLayout.field_t = -1;
          }
          var17 = 0;
          scanLoop1: while (true) {
            if (var16 > var17) {
              stackIn_24_0 = ~ConfirmedEmailAvailabilityValidator.field_w[var17][0];
              stackIn_24_1 = -1;
              if (var19 != 0) {
                break scanLoop1;
              }
              if (stackIn_24_0 == stackIn_24_1) {
                var15Lifetime1 = var17;
              } else {
                var17++;
                continue;
              }
            }
            stackIn_24_0 = AccountNameAvailabilityValidator.field_r;
            stackIn_24_1 = TourAndOverlayState.field_b;
            break;
          }
          if (stackIn_24_0 != stackIn_24_1 ||
            ContentTransitionDialog.field_jb != RichTextLayout.field_t ||
            AchievementPopupEntry.field_m != this.field_a ||
            AchievementPopupEntry.field_m == 0) {
            MusicPatchNode.field_n[2] = 0;
            MusicPatchNode.field_n[0] = 0;
            this.drawPlayerAnimationFrame(TowerEntityAndLevelState.field_h, param2, param4, new int[]{this.field_a, AccountNameAvailabilityValidator.field_r, ContentTransitionDialog.field_jb, 16777215}, param0, -20861, param3, 1);
            TowerEntityAndLevelState.field_h.bindAsRenderTarget();
            SoftwareRasterizer.blurRectangle(2, 2, 0, 0, TowerEntityAndLevelState.field_h.storedWidth, TowerEntityAndLevelState.field_h.storedHeight);
            SectorCacheStore.field_f.bindAsTarget(124);
            AchievementPopupEntry.field_m = this.field_a;
            TourAndOverlayState.field_b = AccountNameAvailabilityValidator.field_r;
            RichTextLayout.field_t = ContentTransitionDialog.field_jb;
          }
          boolean decompiledFrameCompleted0 = true;
          SpriteRasterEffects.drawAdditiveWithShiftIntensity(param3 - (var13 - this.field_I >> 1), -32 + param2, -1, 8, 4, TowerEntityAndLevelState.field_h);
          if (AccountServiceResult.field_k % 4 == 0) {
            if (var15Lifetime1 >= var16) {
              var17 = 1;
              while (var17 < var16) {
                stackIn_63_0 = 0;
                if (var19 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                var18 = stackIn_63_0;
                while (var18 < 4) {
                  ClientTimingAndPacketState.field_d[-1 + var17][var18] = ClientTimingAndPacketState.field_d[var17][var18];
                  var18++;
                }
                var18Lifetime1 = 0;
                while (var18Lifetime1 < 3) {
                  ConfirmedEmailAvailabilityValidator.field_w[-1 + var17][var18Lifetime1] = ConfirmedEmailAvailabilityValidator.field_w[var17][var18Lifetime1];
                  var18Lifetime1++;
                }
                var17++;
              }
              if (decompiledFrameCompleted0) {
                ConfirmedEmailAvailabilityValidator.field_w[var16 - 1][0] = this.field_a;
                ConfirmedEmailAvailabilityValidator.field_w[-1 + var16][1] = AccountNameAvailabilityValidator.field_r;
                ConfirmedEmailAvailabilityValidator.field_w[var16 - 1][2] = ContentTransitionDialog.field_jb;
                ClientTimingAndPacketState.field_d[var16 - 1][0] = this.x;
                ClientTimingAndPacketState.field_d[var16 - 1][1] = this.field_B;
                ClientTimingAndPacketState.field_d[var16 - 1][2] = this.y;
                ClientTimingAndPacketState.field_d[-1 + var16][3] = this.field_u;
                if (var19 != 0) {
                  ConfirmedEmailAvailabilityValidator.field_w[var15Lifetime1][0] = this.field_a;
                  ConfirmedEmailAvailabilityValidator.field_w[var15Lifetime1][1] = AccountNameAvailabilityValidator.field_r;
                  ConfirmedEmailAvailabilityValidator.field_w[var15Lifetime1][2] = ContentTransitionDialog.field_jb;
                  ClientTimingAndPacketState.field_d[var15Lifetime1][0] = this.x;
                  ClientTimingAndPacketState.field_d[var15Lifetime1][1] = this.field_B;
                  ClientTimingAndPacketState.field_d[var15Lifetime1][2] = this.y;
                  ClientTimingAndPacketState.field_d[var15Lifetime1][3] = this.field_u;
                }
              }
            } else {
              ConfirmedEmailAvailabilityValidator.field_w[var15Lifetime1][0] = this.field_a;
              ConfirmedEmailAvailabilityValidator.field_w[var15Lifetime1][1] = AccountNameAvailabilityValidator.field_r;
              ConfirmedEmailAvailabilityValidator.field_w[var15Lifetime1][2] = ContentTransitionDialog.field_jb;
              ClientTimingAndPacketState.field_d[var15Lifetime1][0] = this.x;
              ClientTimingAndPacketState.field_d[var15Lifetime1][1] = this.field_B;
              ClientTimingAndPacketState.field_d[var15Lifetime1][2] = this.y;
              ClientTimingAndPacketState.field_d[var15Lifetime1][3] = this.field_u;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_63_0 = 0;
          }
          var17 = stackIn_63_0;
          while (var16 > var17) {
            this.projectEntityBoundsToScreen(param1, RichTextWidget.field_R, ClientTimingAndPacketState.field_d[var17][1], ClientTimingAndPacketState.field_d[var17][2], ClientTimingAndPacketState.field_d[var17][0], this.type, 2657, ClientTimingAndPacketState.field_d[var17][3]);
            var9 = MusicPatchNode.field_n[2];
            var7_int = MusicPatchNode.field_n[0];
            var8 = MusicPatchNode.field_n[1];
            MusicPatchNode.field_n[2] = -32 + var9;
            MusicPatchNode.field_n[0] = -(-this.field_I + var13 >> 1) + var7_int;
            var11 = ConfirmedEmailAvailabilityValidator.field_w[var17][1];
            var10 = ConfirmedEmailAvailabilityValidator.field_w[var17][0];
            var12 = ConfirmedEmailAvailabilityValidator.field_w[var17][2];
            if (var19 != 0) {
              return;
            }
            if (var8 >= var7_int) {
              this.drawPlayerAnimationFrame((Sprite) null, param2, param4, new int[]{var10, var11, var12, ValidationStatusIcon.field_Q[var17]}, param0, -20861, param3, 2);
            }
            var17++;
          }
          this.drawPlayerAnimationFrame((Sprite) null, param2, param4, (int[]) null, param0, -20861, param3, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var7), "qe.PB(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    private final int getPlayerArenaLaneCode(byte param0) {
        int stackIn_6_0 = 0;
        int stackIn_6_1 = 0;
        int stackIn_27_0 = 0;
        int stackIn_31_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int[][] var2 = null;
        RuntimeException var2_ref = null;
        int[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          var2 = ReceivedChatMessage.field_o;
          var3 = HighscoreQuery.field_m;
          if (param0 != -74) {
            field_A = (int[]) null;
          }
          var7 = BufferedSocket.field_p.field_e;
          var8 = var7 + BufferedSocket.field_p.field_I;
          var9 = BufferedSocket.field_p.y;
          var10 = 0;
          while (true) {
            stackIn_6_0 = 1;
            stackIn_6_1 = var10;
            if (stackIn_6_0 >= stackIn_6_1) {
              stackIn_31_0 = 0;
              if (var12 == 0) {
                var11 = stackIn_31_0;
                while (3 > var11) {
                  var4 = var2[var10][0] * 32;
                  var6 = var3[var11];
                  var5 = 32 + var2[var10][1] * 32;
                  stackIn_6_0 = ~var7;
                  stackIn_6_1 = ~var4;
                  if ((stackIn_6_0 <= stackIn_6_1 &&
                    var5 >= var7 ||
                    var4 <= var8 &&
                    var8 <= var5) && ~var9 == ~var6) {
                    stackIn_27_0 = (var10 << 16) + var11;
                    return stackIn_27_0;
                  }
                  var11++;
                }
                var10++;
                continue;
              }
            } else {
              stackIn_31_0 = -1;
            }
            return stackIn_31_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "qe.FA(" + param0 + ')');
        }
    }

    private final void advanceDefeatedBossMotion(int param0) {
        boolean discarded$2 = false;
        LevelEntity discarded$3 = null;
        RuntimeException var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_L != 13) {
            return;
          }
          if (param0 <= 34) {
            this.x = 93;
          }
          this.field_D = this.field_D + 1;
          if (this.field_D <= 100) {
            TowerEntityRenderState.field_f = false;
            if (TorChallenge.field_F) {
              TowerEntityRenderState.field_f = true;
            }
          } else {
            TowerEntityRenderState.field_f = true;
          }
          AccountAndRankingSupport.removeEnemyFromTileIndex((byte) -105, this, this.field_y);
          discarded$2 = this.moveVerticallyWithRockCollision(-125, 1);
          if (this.field_a == 0) {
            this.field_a = 1;
          }
          this.field_Q = this.field_Q + this.field_a;
          discarded$3 = this.advanceDefeatedEntityHorizontalMotion(false);
          EnemyIndexAndChatSupport.indexEnemyAtTile(this, this.field_y, 8);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.CD(" + param0 + ')');
        }
    }

    private final void adjustHorizontalSpeedTowardLimit(int param0) {
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          if (this.field_K > (this.field_Q * this.field_a)) {
            this.field_Q = this.field_Q + this.field_a * this.field_C;
            decompiledFrameRemainder0 = (var3 != 0);
          }
          if ((decompiledFrameRemainder0) &&
            (this.field_K < this.field_Q * this.field_a)) {
            if (this.field_C <= (this.field_a * this.field_Q)) {
              this.field_Q = this.field_Q - this.field_C * this.field_a;
              if (var3 != 0) {
                this.field_Q = this.field_Q - this.field_a;
              }
            } else {
              this.field_Q = this.field_Q - this.field_a;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.KD(" + param0 + ')');
        }
    }

    private final void applyPickupEffect(byte param0) {
        int stackIn_118_0 = 0;
        int stackIn_131_0 = 0;
        int stackIn_131_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = -1;
          var3 = 0;
          if (param0 != -17) {
            this.field_ib = false;
          }
          regionExit1: {
            var4 = 5;
            var5 = this.type;
            regionExit2: switch ((var6 == 0
              || var5 == 8
              || var5 == 13
              || var5 == 15
              || var5 == 18
              || var5 == 19
              ) ? var5 : -1) {
              case 9:
              case 8:
                var2_int = 0;
                if (var6 == 0) {
                  break;
                }
              case 13:
                if (ShortValueRequest.field_l <= 0) {
                  break;
                }
                var2_int = 0;
                if (var6 == 0) {
                  break;
                }
              case 10:
              case 11:
                var2_int = 1;
                if (var6 == 0) {
                  break;
                }
              case 12:
                if (ShortValueRequest.field_l > 0) {
                  break;
                }
                var2_int = 1;
                if (var6 == 0) {
                  break;
                }
              case 15:
                {
                  if (!this.field_nb) {
                    if (!(BufferedSocket.field_p.field_d <= BufferedSocket.field_p.field_db)) {
                      var2_int = 5;
                      if (var6 != 0) {
                        var2_int = 8;
                      }
                    }
                  } else {
                    var2_int = 8;
                  }
                }
                if (this.field_nb &&
                  GzipDecoder.field_d % 5 == 4) {
                  var2_int = 3;
                }
                var5 = 0;
                while (var5 < var4) {
                  stackIn_131_0 = 0;
                  stackIn_131_1 = 1 << var5 & EmailValidationError.field_a;
                  if (var6 != 0) {
                    break regionExit1;
                  }
                  if (stackIn_131_0 < stackIn_131_1) {
                    var3++;
                  }
                  var5++;
                }
                if (!this.field_nb) {
                  break;
                }
                if (var3 != 2) {
                  break;
                }
                var2_int = 8;
                if (var6 == 0) {
                  break;
                }
              case 14:
                if (BufferedSocket.field_p.field_d <= BufferedSocket.field_p.field_db) {
                  break;
                }
                var2_int = 5;
                if (var6 == 0) {
                  break;
                }
              case 19:
                if (!DebouncedFieldValidator.field_b) {
                  break;
                }
                if (InteractiveWidget.field_I > 0) {
                  break;
                }
                var2_int = 6;
                if (var6 == 0) {
                  break;
                }
              case 20:
                var5 = 0;
                {
                  while (true) {
                    if (var4 > var5) {
                      stackIn_118_0 = EmailValidationError.field_a & 1 << var5;
                      if (var6 == 0) {
                        if (stackIn_118_0 > 0) {
                          var3++;
                        }
                        var5++;
                        continue;
                      }
                    } else {
                      stackIn_118_0 = -3;
                    }
                    break;
                  }
                  if (stackIn_118_0 < ~var3) {
                    break regionExit2;
                  }
                  if (BufferedSocket.field_p == null) {
                    break regionExit2;
                  }
                  if (!BufferedSocket.field_p.field_n) {
                    break regionExit2;
                  }
                  var2_int = 2;
                  if (var6 == 0) {
                    break regionExit2;
                  }
                }
              case 18:
                var2_int = 4;
                if (var6 == 0) {
                  break;
                }
              default:
                var2_int = -1;
            }
            stackIn_131_0 = ~var2_int;
            stackIn_131_1 = -1;
          }
          if (stackIn_131_0 <= stackIn_131_1 &&
            var2_int < 13) {
            SoundCache.playGameSoundEffect(12604, var2_int);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.TB(" + param0 + ')');
        }
    }

    private final LevelEntity advanceDefeatedEntityHorizontalMotion(boolean param0) {
        Object stackIn_51_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = 0;
          if (param0) {
            this.resetEntityFlagsBeforeTick((byte) -1);
          }
          if (this.field_Q < 0) {
            var2_int = -1;
            if (var5 != 0 &&
              this.field_Q > 0) {
              var2_int = 1;
            }
          } else {
            if (this.field_Q > 0) {
              var2_int = 1;
            }
          }
          if (var2_int * this.field_Q > 128) {
            this.field_Q = var2_int * 128;
          }
          this.field_B = this.field_B + this.field_Q;
          scanLoop1: while (true) {
            if (var2_int * this.field_B > 256) {
              this.x = this.x + var2_int;
              this.field_B = this.field_B + -256 * var2_int;
              this.field_b = this.field_b + var2_int;
              if (var5 == 0) {
                continue;
              }
            } else {
              if (64 > this.x) {
                if (0 <= this.x) {
                  break scanLoop1;
                }
                this.x = this.x + 64;
                if (var5 == 0) {
                  break scanLoop1;
                }
              }
            }
            this.x = this.x - 64;
            break;
          }
          boolean decompiledFrameRemainder0 = true;
          if (0 < this.field_Q ||
            this.field_Q < 0) {
            var3 = 24;
            var4 = -var3;
            if ((var3 >= this.field_b ||
              var2_int <= 0) &&
              (decompiledFrameRemainder0 = !(var4 <= this.field_b))) {
              decompiledFrameRemainder0 = !(var2_int >= 0);
            }
            if (decompiledFrameRemainder0) {
              this.y = SpriteAndPanelRenderSupport.field_i.field_a - 1;
              if (this.type == 0) {
                NanoFrameTimer.field_l = true;
              }
              this.field_u = 1024;
              this.field_Q = 0;
              if (this.type == 22) {
                this.field_z = this.field_u * 64 / 256 + this.y * 64;
                this.field_e = this.x * 32 + 32 * this.field_B / 256;
                stackIn_51_0 = null;
                return (LevelEntity) (stackIn_51_0);
              }
            }
          }
          this.field_z = 64 * this.y + this.field_u * 64 / 256;
          this.field_e = 32 * this.field_B / 256 + 32 * this.x;
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.EB(" + param0 + ')');
        }
    }

    private final void advancePlayerActionSequence(int param0) {
        boolean discarded$0 = false;
        boolean discarded$1 = false;
        int stackIn_14_0 = 0;
        boolean stackIn_44_0 = false;
        int stackIn_61_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_69_0 = 0;
        boolean stackIn_88_0 = false;
        int stackIn_102_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_43_0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        int var11Lifetime1;
        var15 = TorChallenge.field_F ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          var2_int = CommonInterfaceAssets.field_c;
          var3 = EmailAndAppletSupport.field_e[this.field_L];
          var4 = 0;
          var5 = DefaultTextWidgetRenderer.field_h[var2_int][var3][this.field_kb] ? 1 : 0;
          var6 = SpriteAndPanelRenderSupport.field_e[var2_int][var3][this.field_kb] ? 1 : 0;
          var7 = 0;
          var8 = ChecksumAndOverlayState.field_d[var2_int][var3][this.field_kb] ? 1 : 0;
          if ((!this.field_c ||
            this.field_a >= 0) && (!this.field_N ||
            0 >= this.field_a)) {
            stackIn_14_0 = 0;
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_14_0 = 1;
          }
          var9 = stackIn_14_0;
          if (var5 != 0) {
            var10 = ArchiveLoadProgress.field_i[var2_int][var3][this.field_kb] ? 1 : 0;
            if (var10 != 0) {
              var11 = 6 + SoundEffectPlayback.nextGameRandomInt((byte) 57, 3);
              if (GameKeyHandler.field_b) {
                var11 = 6 + SoundEffectPlayback.nextGameRandomInt((byte) 57, 4);
              }
              if (var11 >= 0 &&
                var11 < 14) {
                Bzip2State.playRateLimitedTowerSound((byte) 66, var11, var2_int);
              }
            }
          }
          if (param0 == var2_int &&
            this.field_L == 9 &&
            ~(-1 + TowerProjectionSetup.field_a[var2_int][var3]) == ~this.field_kb) {
            var7 = 1;
          }
          boolean decompiledFrameCompleted0 = true;
          if (var5 != 0 ||
            var6 != 0) {
            var10Lifetime1 = 0;
            while (!(var10Lifetime1 >= TowerEntityAndLevelState.field_g.length)) {
              stackOut_43_0 = PacketBuffer.field_k;
              stackIn_61_0 = stackOut_43_0 ? 1 : 0;
              stackIn_44_0 = stackOut_43_0;
              if (var15 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_44_0) {
                discarded$0 = this.applyPlayerAttackHitToEntity(TowerEntityAndLevelState.field_g[var10Lifetime1], false, false);
              } else {
                PacketBuffer.field_k = this.applyPlayerAttackHitToEntity(TowerEntityAndLevelState.field_g[var10Lifetime1], false, false);
                if (PacketBuffer.field_k) {
                  Bzip2State.playRateLimitedTowerSound((byte) 66, 5, var2_int);
                }
              }
              if (var7 != 0) {
                discarded$1 = this.applyPlayerAttackHitToEntity(TowerEntityAndLevelState.field_g[var10Lifetime1], false, var7 != 0);
              }
              var10Lifetime1++;
            }
          }
          if (decompiledFrameCompleted0) {
            this.applyPlayerActionFrameMotion(3);
            stackIn_61_0 = -1 + TowerProjectionSetup.field_a[var2_int][var3];
          }
          stackIn_65_0 = (stackIn_61_0 != this.field_kb) ? 0 : 1;
          var10Lifetime2 = stackIn_65_0;
          var11Lifetime1 = -1 + HighscoreQuery.field_u[var2_int][var3][this.field_kb];
          var12 = FullscreenNoticeType.field_j[var2_int][var3][this.field_kb] ? 1 : 0;
          stackIn_69_0 = (this.field_D < var11Lifetime1) ? 0 : 1;
          var13 = stackIn_69_0;
          if (!TowerProjectionSetup.field_i) {
            stackIn_88_0 = ((this.field_ab &&
              !(this.field_s) &&
              TowerAndPanelRenderSupport.field_a[var2_int][EmailAndAppletSupport.field_e[7]]) ||
              (this.field_ab &&
              !(TowerAndPanelRenderSupport.field_a[var2_int][EmailAndAppletSupport.field_e[7]])));
            TowerProjectionSetup.field_i = stackIn_88_0;
          }
          if ((!this.field_c ||
            this.field_a <= 0) &&
            (!this.field_N ||
            this.field_a >= 0)) {
            stackIn_102_0 = 0;
          } else {
            stackIn_102_0 = 1;
          }
          var14 = stackIn_102_0;
          if (this.field_L == 10 ||
            6 == this.field_L ||
            this.field_L == 7 ||
            DropTargetWidgetContainer.field_F != 6 &&
            DropTargetWidgetContainer.field_F != 7) {
            DropTargetWidgetContainer.field_F = LoginAndHighscoreState.field_d[var2_int][var3][this.field_kb][0];
            var4 = LoginAndHighscoreState.field_d[var2_int][var3][this.field_kb][1];
          }
          if (10 == this.field_L ||
            this.field_L == 6 ||
            this.field_L == 9 ||
            !this.field_ib ||
            var14 == 0 ||
            !TowerAndPanelRenderSupport.field_a[var2_int][EmailAndAppletSupport.field_e[6]]) {
            if (this.field_L == 10 ||
              this.field_L == 7 ||
              !this.field_ib ||
              !this.field_s ||
              !TowerAndPanelRenderSupport.field_a[var2_int][EmailAndAppletSupport.field_e[7]]) {
              if (this.field_L == 10 ||
                this.field_L == 7 ||
                !this.field_ib ||
                !TowerProjectionSetup.field_i) {
                if ((this.field_L != 10) &&
                  (this.field_L != 7) &&
                  (!this.field_ib) &&
                  (TowerProjectionSetup.field_i)) {
                  var4 = 0;
                  DropTargetWidgetContainer.field_F = 1;
                  if (var15 != 0) {
                    DropTargetWidgetContainer.field_F = 10;
                    var4 = 0;
                    DropTargetWidgetContainer.field_F = 7;
                    var4 = 0;
                    DropTargetWidgetContainer.field_F = 6;
                    var4 = 0;
                  }
                }
              } else {
                DropTargetWidgetContainer.field_F = 10;
                var4 = 0;
                if (var15 != 0) {
                  DropTargetWidgetContainer.field_F = 7;
                  var4 = 0;
                  DropTargetWidgetContainer.field_F = 6;
                  var4 = 0;
                }
              }
            } else {
              DropTargetWidgetContainer.field_F = 7;
              var4 = 0;
              if (var15 != 0) {
                DropTargetWidgetContainer.field_F = 6;
                var4 = 0;
              }
            }
          } else {
            DropTargetWidgetContainer.field_F = 6;
            var4 = 0;
          }
          boolean decompiledFrameRemainder1 = true;
          if (this.field_L != 10 &&
            this.field_ib &&
            !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(param0 + 0, this.field_e, this.field_w, this.field_I, this.field_z) &&
            !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, (160 - this.field_w) / 2, this.field_I, this.field_z)) {
            this.field_kb = 0;
            this.field_L = 10;
            this.resetPlayerAttackSequence(9);
            decompiledFrameRemainder1 = (var15 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (this.field_L != 10 &&
              !ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(2, this.field_e, this.field_w, this.field_I, this.field_z)) {
              this.field_L = 2;
              this.field_kb = 0;
              this.resetPlayerAttackSequence(9);
              decompiledFrameRemainder1 = (var15 != 0);
            }
            if (decompiledFrameRemainder1) {
              if (this.field_L == 10 &&
                this.field_h >= 0 &&
                ClientTimingAndPlayback.field_g.intersectsSolidTowerSurface(param0 ^ 0, this.field_e, (160 - this.field_w) / 2, this.field_I, this.field_z)) {
                this.field_L = 2;
                this.resetPlayerAttackSequence(param0 ^ 11);
                decompiledFrameRemainder1 = (var15 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (!this.field_ib ||
                  var12 == 0 ||
                  var13 == 0 ||
                  DropTargetWidgetContainer.field_F == 17 ||
                  9 == this.field_L) {
                  if (var12 != 0 &&
                    var13 != 0 &&
                    DropTargetWidgetContainer.field_F != 17) {
                    if (this.field_L == 9 &&
                      !this.field_ab) {
                      this.field_D = 0;
                      if (var10Lifetime2 != 0) {
                        this.field_kb = 0;
                        this.field_L = 0;
                        decompiledFrameRemainder1 = (var15 != 0);
                      }
                      if (decompiledFrameRemainder1) {
                        this.field_kb = this.field_kb + 1;
                        decompiledFrameRemainder1 = (var15 != 0);
                      }
                    }
                    if (decompiledFrameRemainder1) {
                      if (DropTargetWidgetContainer.field_F != 1) {
                        this.field_L = 0;
                        ArchiveProvider.field_a = false;
                        this.resetPlayerAttackSequence(9);
                        decompiledFrameRemainder1 = (var15 != 0);
                      }
                      if (decompiledFrameRemainder1) {
                        this.field_L = 1;
                        TowerSoundAndEffectState.playIndexedTowerSound(CommonInterfaceAssets.field_c, 0, -75);
                        this.field_h = -this.field_M;
                        this.resetPlayerAttackSequence(9);
                        decompiledFrameRemainder1 = (var15 != 0);
                      }
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    if (var12 != 0 &&
                      var13 != 0 &&
                      DropTargetWidgetContainer.field_F == 17) {
                      if (10 == this.field_L) {
                        this.field_L = 10;
                        decompiledFrameRemainder1 = (var15 != 0);
                      }
                      if (decompiledFrameRemainder1) {
                        LogoMeshMaterial.field_d = this.field_L;
                        if (9 == this.field_L) {
                          ValidationStatusIcon.field_P = true;
                          SocketConnector.field_f = true;
                        }
                        ArchiveProvider.field_a = false;
                        this.field_L = 0;
                        this.resetPlayerAttackSequence(9);
                        decompiledFrameRemainder1 = (var15 != 0);
                      }
                    }
                    if (decompiledFrameRemainder1) {
                      if (var13 == 0) {
                        this.field_D = this.field_D + 1;
                        decompiledFrameRemainder1 = (var15 != 0);
                      }
                      if (decompiledFrameRemainder1) {
                        this.field_D = 0;
                        if (var10Lifetime2 == 0) {
                          this.field_kb = this.field_kb + 1;
                        }
                        PacketBuffer.field_k = false;
                        decompiledFrameRemainder1 = (var8 != 0);
                        if (decompiledFrameRemainder1) {
                          this.clearEnemyHitMarkers(param0 + 94);
                          decompiledFrameRemainder1 = (var15 != 0);
                        }
                      }
                    }
                  }
                }
                if (decompiledFrameRemainder1) {
                  if (this.field_L != 6) {
                    if (this.field_L != 10 && (1 != var2_int ||
                      this.field_L != 7) && DropTargetWidgetContainer.field_F == 10) {
                      this.field_h = -this.field_M;
                      if ((var15 != 0) &&
                        (TowerAndPanelRenderSupport.field_a[var2_int][EmailAndAppletSupport.field_e[9]] &&
                        !this.field_ab &&
                        this.field_n &&
                        var9 != 0)) {
                        DropTargetWidgetContainer.field_F = 9;
                        var4 = 0;
                        this.field_a = -this.field_a;
                      }
                    } else {
                      if (TowerAndPanelRenderSupport.field_a[var2_int][EmailAndAppletSupport.field_e[9]] &&
                        !this.field_ab &&
                        this.field_n &&
                        var9 != 0) {
                        DropTargetWidgetContainer.field_F = 9;
                        var4 = 0;
                        if (var15 != 0) {
                          this.field_a = -this.field_a;
                        }
                      }
                    }
                  } else {
                    this.field_a = -this.field_a;
                  }
                  ArchiveProvider.field_a = false;
                  this.field_L = DropTargetWidgetContainer.field_F;
                  this.resetPlayerAttackSequence(param0 ^ 11);
                  this.field_kb = var4;
                }
              }
            }
          }
          if (var2_int == 2 &&
            this.field_L == 9 &&
            this.field_kb == -1 + TowerProjectionSetup.field_a[var2_int][var3]) {
            this.field_eb = true;
            AudioVolumeControls.field_a.field_h = 64;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.EC(" + param0 + ')');
        }
    }

    private final void applyVerticalPhysicsWithLanding(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        try {
          var2_int = -124 / ((-86 - param0) / 35);
          var3 = 0;
          this.applyGravityAndResolveVerticalCollision(true, var3 != 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.JA(" + param0 + ')');
        }
    }

    private final boolean hasBossReachedDamageThreshold(byte param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_7_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 31) {
            this.enterDefeatStateIfHealthDepleted((byte) 80);
          }
          var2_int = ArchiveLoadProgress.field_a[TowerAndBossState.field_e];
          stackIn_7_0 = (ProxySocketConnector.field_o < var2_int) ? 0 : 1;
          var3 = stackIn_7_0;
          stackIn_8_0 = var3;
          return stackIn_8_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.PC(" + param0 + ')');
        }
    }

    private final boolean overlapsPlayerAcrossTowerSeam(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = this.field_e;
          var3 = this.field_z - this.field_w;
          var4 = this.field_I - 16;
          var5 = this.field_w;
          var6 = param0 + BufferedSocket.field_p.field_e;
          if (20 == this.type) {
            var4 = 32;
            var2_int = this.field_e + 48;
            var6 = BufferedSocket.field_p.field_e + 16;
          }
          if (var6 - var2_int > 1024) {
            var6 -= 2048;
          }
          if (-var2_int + var6 < -1024) {
            var6 += 2048;
          }
          var7 = BufferedSocket.field_p.field_z - this.field_w;
          var8 = BufferedSocket.field_p.field_I;
          if (this.type == 20) {
            var8 = 32;
          }
          var9 = BufferedSocket.field_p.field_w;
          if (!ShortValueRequest.rectanglesOverlap(var9, var3, var8, var4, var5, var6, var2_int, (byte) 9, var7)) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.IC(" + param0 + ')');
        }
    }

    private final void resetEntityCollisionFlags(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.field_fb = false;
          if (param0 != -1) {
            this.field_s = true;
          }
          this.field_gb = false;
          this.field_jb = true;
          this.field_mb = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.F(" + param0 + ')');
        }
    }

    private final boolean applyPlayerAttackHitToEntity(LevelEntity param0, boolean param1, boolean param2) {
        boolean discarded$0 = false;
        int stackIn_13_0 = 0;
        int stackIn_68_0 = 0;
        int stackIn_84_0 = 0;
        int stackIn_84_1 = 0;
        boolean stackIn_85_2 = false;
        boolean stackIn_113_0 = false;
        boolean stackIn_117_0 = false;
        int stackIn_174_0 = 0;
        int stackIn_187_0 = 0;
        RuntimeException stackIn_241_0 = null;
        StringBuilder stackIn_241_1 = null;
        String stackIn_242_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var4_intLifetime1;
        int var6Lifetime1;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          var4_int = param1 ? 1 : 0;
          var7 = CommonInterfaceAssets.field_c;
          var8 = EmailAndAppletSupport.field_e[this.field_L];
          var9 = DefaultTextWidgetRenderer.field_h[var7][var8][this.field_kb] ? 1 : 0;
          var10 = SpriteAndPanelRenderSupport.field_e[var7][var8][this.field_kb] ? 1 : 0;
          var11 = TowerProjectionAndSpriteState.field_e[var7][var8][this.field_kb];
          if (param2) {
            var11 = 0;
            var10 = 1;
            var9 = 0;
          }
          if (param0 == null) {
            return false;
          }
          if (!TriangleMesh.isTileIndexedEnemyType(param0.type, -1) &&
            28 != param0.type) {
            stackIn_13_0 = 0;
          } else {
            stackIn_13_0 = 1;
          }
          var4_intLifetime1 = stackIn_13_0;
          if (var4_intLifetime1 == 0) {
            return false;
          }
          if (param0.type == 6 && (param0.variant == 0 ||
            param0.variant == 2)) {
            return false;
          }
          if (7 == param0.type &&
            param0.variant == 2) {
            return false;
          }
          if (param0.type == 23) {
            return false;
          }
          if (param0.type == 24) {
            return false;
          }
          if (28 == param0.type &&
            TowerSoundAndEffectState.field_b &&
            param0.field_a != this.field_a) {
            var9 = 0;
          }
          if (param0.type == 28 &&
            TowerSoundAndEffectState.field_b) {
            var9 = 0;
            var10 = 0;
          }
          if (var10 == 0 &&
            var9 == 0) {
            var5 = 0;
          }
          if (var10 != 0 ||
            var9 != 0 || var12 != 0) {
            if (this.playerAttackBoundsOverlapEntity(param0, 2, param2) &&
              param0.field_db > 0) {
              stackIn_68_0 = 1;
            } else {
              stackIn_68_0 = 0;
            }
            var5 = stackIn_68_0;
          }
          if (var5 == 0) {
            return false;
          }
          if (!param0.field_Y &&
            var9 != 0 &&
            param0.field_G <= 0) {
            param0.field_db = param0.field_db - ((TooltipAndWidgetTheme.field_a >> 1) + var11);
            stackIn_84_0 = param0.field_z;
            stackIn_84_1 = param0.field_I;
            stackIn_85_2 = !(param1);
            boolean decompiledFrameRemainder0 = true;
            ContactAndAchievementSupport.spawnAttackHitPuffs(stackIn_84_0, stackIn_84_1, stackIn_85_2, this.field_I, this.field_w, this.field_e, param0.field_w, this.field_z, param0.field_e);
            if (param0.type == 28 &&
              TowerAndBossState.field_e == 2) {
              if (!MidiNoteMask.field_m) {
                IntrusiveNodeHashTable.field_d = IntrusiveNodeHashTable.field_d + 1;
                if (IntrusiveNodeHashTable.field_d >= 4) {
                  IntrusiveNodeHashTable.field_d = 0;
                  DualLinkNodeDeque.field_e = true;
                }
              }
              ArchiveLoadRequirement.field_b = true;
              decompiledFrameRemainder0 = (var12 != 0);
            }
            if (decompiledFrameRemainder0) {
              boolean decompiledSharedTail1 = (param0.type != 28 ||
                TowerAndBossState.field_e != 1);
              if (!decompiledSharedTail1) {
                if (BufferedCacheFile.field_e) {
                  stackIn_113_0 = !(BufferedCacheFile.field_e);
                  BufferedCacheFile.field_e = stackIn_113_0;
                  stackIn_117_0 = !(AchievementStateRequest.field_j);
                  AchievementStateRequest.field_j = stackIn_117_0;
                }
                ProxySocketConnector.field_o = -param0.field_db + param0.field_d;
                decompiledSharedTail1 = (var12 != 0);
              }
              if ((decompiledSharedTail1) && (param0.type == 28 &&
                TowerAndBossState.field_e == 0)) {
                ProxySocketConnector.field_o = param0.field_d - param0.field_db;
              }
            }
            if (!(param0.field_db <= 0) ||
              param0.type == 28 ||
              param0.type == 24 ||
              param0.type == 23) {
              if ((!(param0.field_db > 0)) &&
                (param0.type == 28)) {
                IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, 7);
                if (var12 != 0) {
                  CheckboxWidget.playPositionalSoundEffect(91, BufferedSocket.field_p.y, param0.variant, 0, BufferedSocket.field_p.x, AccountRegistrationPanel.field_T[param0.type], param0.y, param0.x);
                }
              }
            } else {
              CheckboxWidget.playPositionalSoundEffect(91, BufferedSocket.field_p.y, param0.variant, 0, BufferedSocket.field_p.x, AccountRegistrationPanel.field_T[param0.type], param0.y, param0.x);
            }
            param0.field_G = param0.field_G + 10;
            if (GameKeyHandler.field_b) {
              param0.field_db = param0.field_db - (-(TooltipAndWidgetTheme.field_a >> 1) + TooltipAndWidgetTheme.field_a);
            }
            param0.field_Y = true;
            if (param0.type == 28 && (TowerAndBossState.field_e == 1 ||
              TowerAndBossState.field_e == 2)) {
              param0.field_G = param0.field_G + 14;
            }
            if (param0.type == 28) {
              if (param0.field_db > 0) {
                IndexedSpriteState.playRateLimitedCharacterSound(TowerAndBossState.field_e, 1, 8);
              }
              param0.field_D = 0;
              param0.field_L = 12;
            }
          }
          stackIn_174_0 = (this.field_Q >= 0) ? 1 : -1;
          var6 = stackIn_174_0;
          boolean decompiledSharedTail0 = (28 != param0.type ||
            2 != TowerAndBossState.field_e);
          if (!decompiledSharedTail0) {
            param0.field_Q = param0.field_Q;
            decompiledSharedTail0 = (var12 != 0);
          }
          if (decompiledSharedTail0) {
            param0.field_Q = (1 + (TooltipAndWidgetTheme.field_a >> 1)) * (this.field_a * 10) + this.field_Q * var6 * this.field_a;
          }
          stackIn_187_0 = (param0.field_Q >= 0) ? 1 : -1;
          var6Lifetime1 = stackIn_187_0;
          if (var6Lifetime1 * param0.field_Q > 128) {
            param0.field_Q = 128 * var6Lifetime1;
          }
          if (GameKeyHandler.field_b) {
            param0.field_Q = param0.field_Q + (-(TooltipAndWidgetTheme.field_a >> 1) + TooltipAndWidgetTheme.field_a) * this.field_a * 10;
          }
          if (param2 &&
            !param0.field_Y && (28 != param0.type &&
            0 < NineSliceFrame.field_b[3][AccountRegistrationPanel.field_T[param0.type]][this.variant] ||
            param0.type == 28)) {
            if (5 != param0.type) {
              param0.field_h = -8;
              param0.field_L = 2;
              if (TriangleMesh.isTileIndexedEnemyType(this.type, -1)) {
                AccountInputValue.playRateLimitedPositionalSound(this.x, BufferedSocket.field_p.y, this.type, this, this.y, -1, 5, BufferedSocket.field_p.x, 20, this.variant);
                if (var12 != 0) {
                  this.field_D = 1;
                }
              }
            } else {
              this.field_D = 1;
            }
            param0.field_Y = true;
          }
          if (param0.field_db <= 0) {
            EmailLoginCredentials.recordDefeatedRunner(param0, 0);
            if (4 > TooltipAndWidgetTheme.field_a) {
              ResourceArchive.field_b = ResourceArchive.field_b + 25;
              TooltipAndWidgetTheme.field_a = TooltipAndWidgetTheme.field_a + 1;
            }
            discarded$0 = this.setCameraRelativeEntityColumn((byte) -31, param0);
            if (param0.field_cb) {
              param0.field_O = true;
              param0.markEntityDefeatedAndStop(false);
            }
          }
          if (this.field_L != 9) {
            this.field_Q = this.field_Q * 8 / 10;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_241_0 = var4;
          stackIn_241_1 = new StringBuilder().append("qe.MA(");
          if (param0 == null) {
            stackIn_242_2 = "null";
          } else {
            stackIn_242_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_241_0), ((StringBuilder) (Object) stackIn_241_1).append(stackIn_242_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void drawRocketWithExhaustTrail(int param0, int param1, byte param2, int param3, Sprite param4, int param5) {
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          if (null == LocalizedClientText.field_b) {
            LocalizedClientText.field_b = new Sprite(ImageProducerRasterBuffer.field_m[0].fullWidth * 3 + param4.fullWidth, this.field_w);
          }
          SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
          LocalizedClientText.field_b.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          if (param2 < 12) {
            return;
          }
          param4.drawOpaque(LocalizedClientText.field_b.fullWidth >> 1, 0);
          var9 = 0;
          do {
            if (var9 >= 3) {
              SectorCacheStore.field_f.bindAsTarget(-91);
              SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
              break;
            }
            var7_int = 192 * var9 / 2 + 64;
            var8 = (var9 + param5) % 4;
            ImageProducerRasterBuffer.field_m[var8].drawTransparentWithOpacity(ImageProducerRasterBuffer.field_m[0].fullWidth * var9, -ImageProducerRasterBuffer.field_m[0].fullHeight + this.field_w >> 1, var7_int);
            var9++;
          } while (var10 == 0);
          if (this.field_a < 0) {
            LocalizedClientText.field_b.flipHorizontal();
          }
          if (-param3 + param1 >= 128) {
            if (!(LocalizedClientText.field_b.fullWidth >= param1 - param3)) {
              param3 = -(LocalizedClientText.field_b.fullWidth >> 1) + (param3 + param1 >> 1);
              param1 = param3 + LocalizedClientText.field_b.fullWidth;
              if (var10 != 0) {
                param3 = (param3 + param1 >> 1) - 64;
                param1 = 128 + param3;
              }
            }
          } else {
            param3 = (param3 + param1 >> 1) - 64;
            param1 = 128 + param3;
          }
          LocalizedClientText.field_b.drawScaled(param3, param0, param1 - param3, this.field_w);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_28_0 = var7;
          stackIn_28_1 = new StringBuilder().append("qe.GA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param5).append(')').toString());
        }
    }

    private final void initializePlayerAttributes(byte param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_w = 96;
          this.field_I = 64;
          var2_int = CollectedSealAndAchievementState.countCollectedSeals(255);
          var3 = 5;
          if (param0 <= 22) {
            this.field_a = 95;
          }
          this.field_db = 3 + var2_int / var3;
          this.field_K = ReceivedChatMessage.field_f[CommonInterfaceAssets.field_c];
          this.field_M = SavedGameLoadRequest.field_s[CommonInterfaceAssets.field_c];
          MenuFontResources.field_f = NetworkArchiveRequest.field_E[CommonInterfaceAssets.field_c];
          AsyncUrlDownload.computeBrakeDistance(MenuFontResources.field_f, this.field_M, 73);
          this.field_C = UiComponent.field_n[CommonInterfaceAssets.field_c];
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "qe.S(" + param0 + ')');
        }
    }

    private final void clearEnemyHitMarkers(int param0) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != 96) {
            this.field_lb = 15;
          }
          var2_int = 0;
          while (var2_int < TowerEntityAndLevelState.field_g.length) {
            if (var3 != 0) {
              return;
            }
            if (null != TowerEntityAndLevelState.field_g[var2_int] &&
              TowerEntityAndLevelState.field_g[var2_int].field_Y &&
              TowerEntityAndLevelState.field_g[var2_int].type != 0) {
              TowerEntityAndLevelState.field_g[var2_int].field_Y = false;
            }
            var2_int++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.VA(" + param0 + ')');
        }
    }

    private final void applyPlayerActionFrameMotion(int param0) {
        int stackIn_5_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_31_0 = 0;
        int stackIn_38_0 = 0;
        int stackIn_42_0 = 0;
        boolean stackIn_139_1 = false;
        boolean stackIn_140_2 = false;
        boolean stackIn_147_1 = false;
        int stackIn_150_2 = 0;
        boolean stackIn_151_3 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = CommonInterfaceAssets.field_c;
          var3 = EmailAndAppletSupport.field_e[this.field_L];
          var4 = ContentTransitionDialog.field_db[var2_int][var3][this.field_kb];
          var5 = StatefulWidgetStyle.field_x[var2_int][var3][this.field_kb];
          var6 = DelayedGamePacket.field_k[var2_int][var3][this.field_kb];
          stackIn_5_0 = (0 >= var4) ? 0 : 1;
          boolean decompiledFrameRemainder2 = true;
          var7 = stackIn_5_0;
          if ((var6 >= 0 ||
            this.field_h != 0) && (0 >= var6 ||
            this.field_h == 0)) {
            stackIn_18_0 = 0;
            decompiledFrameRemainder2 = false;
          }
          else {
            stackIn_18_0 = 1;
          }
          boolean decompiledFrameRemainder1 = true;
          var8 = stackIn_18_0;
          if ((!this.field_c ||
            0 <= this.field_a) && (!this.field_N ||
            this.field_a <= 0)) {
            stackIn_31_0 = 0;
            decompiledFrameRemainder1 = false;
          }
          else {
            stackIn_31_0 = 1;
          }
          var9 = stackIn_31_0;
          if (CrossfadingMidiPcmStream.field_z[var2_int][var3][this.field_kb] &&
            var9 != 0) {
            stackIn_38_0 = 1;
          } else {
            stackIn_38_0 = 0;
          }
          var10 = stackIn_38_0;
          stackIn_42_0 = ((this.field_Q * this.field_a) >= var5) ? 0 : 1;
          var11 = stackIn_42_0;
          if (param0 != 3) {
            this.field_l = -79;
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_L != 10) {
            if (var7 != 0 &&
              !PacketBuffer.field_k &&
              var11 != 0 && (var9 != 0 ||
              var10 != 0)) {
              this.field_Q = this.field_Q + var4 * this.field_a;
              decompiledFrameRemainder0 = (var13 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (var7 != 0 &&
                !PacketBuffer.field_k &&
                var11 != 0) {
                this.field_Q = this.field_Q + this.field_a;
                decompiledFrameRemainder0 = (var13 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (var7 == 0) {
                  this.field_Q = this.field_a * (this.field_a * this.field_Q * -var4 >> 3);
                }
                if ((var7 != 0 ||
                  var13 != 0) &&
                  (PacketBuffer.field_k) &&
                  (9 != this.field_L) &&
                  (!(this.field_Q * this.field_a <= 0))) {
                  this.field_Q = this.field_Q - this.field_a * var4;
                  if (var13 != 0) {
                    if (this.field_c &&
                      this.field_Q > -var5) {
                      this.field_Q = this.field_Q - var4;
                      if (var13 != 0 && (this.field_N &&
                        this.field_Q < var5)) {
                        this.field_Q = this.field_Q + var4;
                      }
                    } else {
                      if (this.field_N &&
                        this.field_Q < var5) {
                        this.field_Q = this.field_Q + var4;
                      }
                    }
                  }
                }  }
            }
          } else {
            if (this.field_c &&
              this.field_Q > -var5) {
              this.field_Q = this.field_Q - var4;
              if (var13 != 0 && (this.field_N &&
                this.field_Q < var5)) {
                this.field_Q = this.field_Q + var4;
              }
            } else {
              if (this.field_N &&
                this.field_Q < var5) {
                this.field_Q = this.field_Q + var4;
              }
            }
          }
          if (var8 != 0) {
            this.field_h = this.field_h + var6;
          }
          if (!BufferedSocket.field_p.field_ab &&
            MenuFontResources.field_f > this.field_h) {
            this.field_h = this.field_h + 1;
          }
          if (this.field_L == 10 &&
            var2_int == 2 &&
            BufferedSocket.field_p.field_ab &&
            this.field_h == 1 &&
            !RosterEntryAndVolumeSupport.field_b) {
            this.field_h = this.field_h - 23;
            RosterEntryAndVolumeSupport.field_b = true;
          }
          stackIn_139_1 = true;
          stackIn_140_2 = (10 != this.field_L);
          this.applyGravityAndResolveVerticalCollision(stackIn_139_1, stackIn_140_2);
          if (this.field_Q != 0) {
            stackIn_147_1 = (this.field_L != 9);
            stackIn_150_2 = -127;
            stackIn_151_3 = (this.field_L != 10);
            var12 = this.moveHorizontallyWithCollision(stackIn_147_1, (byte) stackIn_150_2, stackIn_151_3) ? 1 : 0;
            if (var12 != 0) {
              this.field_Q = 0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.E(" + param0 + ')');
        }
    }

    private final void startPlayerActionFromInput(boolean param0) {
        boolean discarded$0 = false;
        int stackIn_21_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0) {
            discarded$0 = this.isCenterAtOrAboveRegionMidpoint(12);
          }
          var2_int = CommonInterfaceAssets.field_c;
          if (!this.field_ib) {
            SocketConnector.field_f = false;
          }
          if ((!this.field_c ||
            this.field_a >= 0) &&
            (!this.field_N ||
            this.field_a <= 0)) {
            stackIn_21_0 = 0;
          } else {
            stackIn_21_0 = 1;
          }
          var3 = stackIn_21_0;
          if (DropTargetWidgetContainer.field_F == 17 &&
            LogoMeshMaterial.field_d == 9 &&
            this.field_j) {
            ValidationStatusIcon.field_P = true;
          }
          if (ValidationStatusIcon.field_P && (!this.field_j ||
            0 == this.field_Q ||
            var3 == 0)) {
            ValidationStatusIcon.field_P = false;
            LogoMeshMaterial.field_d = 0;
          }
          if (NanoFrameTimer.field_l) {
            NanoFrameTimer.field_l = false;
          }
          if (ValidationStatusIcon.field_P) {
            return;
          }
          if (!this.field_ib) {
            if (this.field_lb <= 0 &&
              this.overlapsExitTile((byte) 88, false) &&
              this.field_L == 0) {
              if (this.field_n) {
                this.field_Q = 0;
                this.field_lb = 10;
                this.field_D = 0;
                this.field_L = 19;
                this.field_h = 0;
                if (var4 == 0) {
                  return;
                }
              }
              PasswordFieldRenderer.field_z = true;
              FieldValidationStatus.field_d = QuickChatFieldType.field_h;
              if (var4 == 0) {
                return;
              }
            }
            if (!this.field_n) {
              return;
            }
            if (this.field_c) {
              return;
            }
            if (this.field_N) {
              return;
            }
            if (ButtonSpriteRenderer.field_z) {
              return;
            }
            if (0 != this.field_L) {
              return;
            }
            if (2 != var2_int) {
              this.field_w = 32;
            }
            ButtonSpriteRenderer.field_z = true;
            if (var4 == 0) {
              return;
            }
          }
          if (var3 != 0 &&
            this.field_n &&
            TowerAndPanelRenderSupport.field_a[var2_int][EmailAndAppletSupport.field_e[9]] &&
            !SocketConnector.field_f) {
            this.field_L = 9;
            LogoMeshMaterial.field_d = 9;
            this.resetPlayerAttackSequence(9);
            this.field_kb = 0;
            if (var4 == 0) {
              return;
            }
          }
          if (this.field_L == 0) {
            this.field_L = 3;
            LogoMeshMaterial.field_d = 3;
            this.resetPlayerAttackSequence(9);
            this.field_kb = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.QB(" + param0 + ')');
        }
    }

    private final void drawBossAnimationFrame(int param0, int param1, int param2, byte param3, int param4) {
        int stackIn_5_0 = 0;
        int stackIn_33_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12_int = 0;
        int[] var12 = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12_intLifetime1;
        int var12_intLifetime2;
        int var13Lifetime1;
        int var13Lifetime2;
        int var13Lifetime3;
        int var14Lifetime1;
        int var14Lifetime2;
        int var15Lifetime1;
        int var15Lifetime2;
        int var16Lifetime1;
        int var16Lifetime2;
        var17 = TorChallenge.field_F ? 1 : 0;
        try {
          stackIn_5_0 = (this.field_a >= 0) ? 0 : 1;
          var6_int = stackIn_5_0;
          var7 = QuickChatPhrase.field_q[TowerAndBossState.field_e];
          var8 = QuickChatPhrase.field_C[TowerAndBossState.field_e];
          if (AsyncUrlDownload.field_j < 0) {
            AsyncUrlDownload.field_j = 0;
          }
          if (ArchiveSourceManager.field_g < 0) {
            ArchiveSourceManager.field_g = 0;
          }
          param0 = -(var8 - this.field_I >> 1);
          var9 = OverlayLayoutState.field_c[AsyncUrlDownload.field_j][TowerAndBossState.field_e];
          if (AsyncUrlDownload.field_j == 15) {
            var11 = AccountServiceResult.field_i[this.field_L][TowerAndBossState.field_e];
            var12_int = StatefulWidgetStyle.field_s[TowerAndBossState.field_e][var11];
            if (this.field_kb == var12_int - 1) {
              var13 = BenefitsButtonHighlight.field_c[0] << 3;
              var14 = BenefitsButtonHighlight.field_c[1] << 3;
              var15 = param4 + param0;
              var16 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[24]];
              if (var6_int == 0) {
                var15 = var15 + var13;
              }
              if (var6_int != 0 ||
                var17 != 0) {
                var15 = var15 + (-var16 - var13 + this.field_I);
              }
              boolean decompiledSharedTail0 = (var6_int == 0);
              if (!decompiledSharedTail0) {
                if (TowerPassageAndCombatState.field_f == null) {
                  TowerPassageAndCombatState.field_f = new Sprite(NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[24]], HighscoreQuery.field_s[AccountRegistrationPanel.field_T[24]]);
                }
                TowerPassageAndCombatState.field_f.bindAsRenderTarget();
                SoftwareRasterizer.clearRaster();
                EditableTextField.field_O.drawFlippedHorizontal(0, 0);
                SectorCacheStore.field_f.bindAsTarget(126);
                TowerPassageAndCombatState.field_f.drawScaled(var15, param1 + var14, var8 * var16 / this.field_I, HighscoreQuery.field_s[AccountRegistrationPanel.field_T[24]]);
                decompiledSharedTail0 = (var17 != 0);
              }
              if (decompiledSharedTail0) {
                EditableTextField.field_O.drawScaled(var15, param1 + var14, var16 * var8 / this.field_I, HighscoreQuery.field_s[AccountRegistrationPanel.field_T[24]]);
              }
            }
          }
          stackIn_33_0 = (0 > var9) ? 0 : 1;
          var10 = stackIn_33_0;
          if (var6_int != 0) {
            SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
            PreviewAndSpriteDecodeState.field_d[TowerAndBossState.field_e].bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            RadialSelectorRenderer.field_i[AsyncUrlDownload.field_j][TowerAndBossState.field_e][ArchiveSourceManager.field_g].drawFlippedHorizontal(0, 0);
            SectorCacheStore.field_f.bindAsTarget(123);
            SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_G <= 0 ||
            AsyncUrlDownload.field_j == 7) {
            if (AsyncUrlDownload.field_j == 7) {
              FrameTimer.field_a[TowerAndBossState.field_e].bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              if (var6_int != 0) {
                PreviewAndSpriteDecodeState.field_d[TowerAndBossState.field_e].drawScaled(0, 0, var8, var7);
              }
              if (var6_int == 0 ||
                var17 != 0) {
                RadialSelectorRenderer.field_i[AsyncUrlDownload.field_j][TowerAndBossState.field_e][ArchiveSourceManager.field_g].drawScaled(0, 0, var8, var7);
              }
              SectorCacheStore.field_f.bindAsTarget(124);
              this.drawRotatingDefeatedSprite(FrameTimer.field_a[TowerAndBossState.field_e], param1, param0 + param4, 89);
              decompiledFrameRemainder0 = (var17 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (var6_int != 0) {
                PreviewAndSpriteDecodeState.field_d[TowerAndBossState.field_e].drawScaled(param0 + param4, param1, var8, var7);
                decompiledFrameRemainder0 = (var17 != 0);
              }
              if (decompiledFrameRemainder0) {
                RadialSelectorRenderer.field_i[AsyncUrlDownload.field_j][TowerAndBossState.field_e][ArchiveSourceManager.field_g].drawScaled(param0 + param4, param1, var8, var7);
                decompiledFrameRemainder0 = (var17 != 0);
              }
            }
          }
          if (decompiledFrameRemainder0) {
            var11Lifetime1 = this.field_G;
            var12_intLifetime1 = 10;
            if (TowerAndBossState.field_e == 1 ||
              TowerAndBossState.field_e == 2) {
              var12_intLifetime1 = 24;
            }
            var13Lifetime1 = var12_intLifetime1 >> 1;
            var14Lifetime1 = 0;
            var15Lifetime1 = 64;
            if (var12_intLifetime1 < var11Lifetime1) {
              var11Lifetime1 = var12_intLifetime1;
            }
            if (var13Lifetime1 < var11Lifetime1) {
              var14Lifetime1 = (var11Lifetime1 - var12_intLifetime1) * (-var15Lifetime1 + 256) / var13Lifetime1 + 256;
            }
            if (var13Lifetime1 >= var11Lifetime1 ||
              var17 != 0) {
              var14Lifetime1 = var15Lifetime1 + (-var11Lifetime1 + var13Lifetime1) * (256 - var15Lifetime1) / var13Lifetime1;
            }
            var16Lifetime1 = 16711680;
            SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
            FrameTimer.field_a[TowerAndBossState.field_e].bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            if (var6_int == 0) {
              RadialSelectorRenderer.field_i[AsyncUrlDownload.field_j][TowerAndBossState.field_e][ArchiveSourceManager.field_g].drawScaled(0, 0, var8, var7);
            }
            if (var6_int != 0 ||
              var17 != 0) {
              PreviewAndSpriteDecodeState.field_d[TowerAndBossState.field_e].drawScaled(0, 0, var8, var7);
            }
            SectorCacheStore.field_f.bindAsTarget(106);
            SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
            FrameTimer.field_a[TowerAndBossState.field_e].drawBlendedTowardColor(param0 + param4, param1, var14Lifetime1, var16Lifetime1);
          }
          if (var10 != 0) {
            var11Lifetime2 = 192;
            if (TowerAndBossState.field_e == 0 &&
              TowerSceneRenderer.field_q &&
              AchievementStateRequest.field_n > 0) {
              var11Lifetime2 = AchievementStateRequest.field_n * 192 / 25;
            }
            if (TowerAndBossState.field_e != 0 ||
              !TowerSceneRenderer.field_q ||
              AchievementStateRequest.field_n != 0) {
              if (var6_int != 0) {
                var12_intLifetime2 = ClientTimingAndPlayback.field_e[TowerAndBossState.field_e][0];
                var13Lifetime2 = ClientTimingAndPlayback.field_e[TowerAndBossState.field_e][0];
                if (WidgetStyleLayer.field_b == null ||
                  ~var12_intLifetime2 != ~WidgetStyleLayer.field_b.fullWidth ||
                  ~var13Lifetime2 != ~WidgetStyleLayer.field_b.fullHeight) {
                  WidgetStyleLayer.field_b = new Sprite(var12_intLifetime2, var13Lifetime2);
                }
                SoftwareRasterizer.saveClip(ReceivedChatMessage.field_l);
                WidgetStyleLayer.field_b.bindAsRenderTarget();
                SoftwareRasterizer.clearRaster();
                ModalDialogHost.field_I[TowerAndBossState.field_e][var9][ArchiveSourceManager.field_g].drawFlippedHorizontal(0, 0);
                SectorCacheStore.field_f.bindAsTarget(-67);
                SoftwareRasterizer.restoreClip(ReceivedChatMessage.field_l);
                WidgetStyleLayer.field_b.drawScaledAdditive(param0 + param4, param1, var8, var7, var11Lifetime2);
                if (var17 != 0) {
                  ModalDialogHost.field_I[TowerAndBossState.field_e][var9][ArchiveSourceManager.field_g].drawScaledAdditive(param4 + param0, param1, var8, var7, var11Lifetime2);
                }
              } else {
                ModalDialogHost.field_I[TowerAndBossState.field_e][var9][ArchiveSourceManager.field_g].drawScaledAdditive(param4 + param0, param1, var8, var7, var11Lifetime2);
              }
            }
          }
          var11Lifetime3 = 37 % ((param3 - 34) / 35);
          if (AsyncUrlDownload.field_j == 14) {
            var12 = HuffmanDecoder.field_a[ArchiveSourceManager.field_g];
            if (var12 == null) {
              return;
            }
            var13Lifetime3 = var12[0] << 3;
            var14Lifetime2 = var12[1] << 3;
            var15Lifetime2 = param4 + param0;
            var16Lifetime2 = NoticeTextAndSoundState.field_e[AccountRegistrationPanel.field_T[23]];
            if (this.field_a < 0) {
              var15Lifetime2 = var15Lifetime2 + (-var16Lifetime2 + (-var13Lifetime3 + this.field_I));
              if (var17 != 0) {
                var15Lifetime2 = var15Lifetime2 + var13Lifetime3;
              }
            } else {
              var15Lifetime2 = var15Lifetime2 + var13Lifetime3;
            }
            RandomAccessCacheFile.drawPulsingProjectileGlow(-996593372, var15Lifetime2, param1 + var14Lifetime2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var6), "qe.GD(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void resetEntityToSpawnPosition(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.field_u = 256;
          this.field_B = 0;
          this.x = this.field_r;
          if (param0) {
            this.field_L = -19;
          }
          this.y = this.field_f;
          this.field_L = 0;
          this.field_h = 0;
          this.field_Q = 0;
          this.field_e = this.x * 32 + 32 * this.field_B / 256;
          this.field_z = this.field_u * 64 / 256 + 64 * this.y;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "qe.DB(" + param0 + ')');
        }
    }

    LevelEntity(int param0, int param1, int param2, int param3) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = TorChallenge.field_F ? 1 : 0;
        this.field_q = false;
        this.field_O = false;
        this.field_S = false;
        this.field_jb = true;
        this.field_k = false;
        this.field_P = 0;
        this.field_mb = false;
        this.field_fb = false;
        this.field_hb = 0;
        this.field_K = 0;
        this.field_t = false;
        this.field_x = -1;
        this.field_v = false;
        this.field_M = 0;
        this.field_T = false;
        this.field_cb = false;
        this.field_g = 0;
        this.field_m = false;
        this.field_eb = false;
        this.field_gb = false;
        this.field_C = 1;
        try {
          if (-1 != param0 &&
            -1 != param1) {
            boolean decompiledFrameRemainder0 = true;
            this.x = param0;
            this.field_B = 0;
            this.y = param1;
            this.field_f = param1;
            this.field_Q = 0;
            this.type = param2;
            this.field_h = 0;
            this.field_r = param0;
            this.field_u = 0;
            this.variant = param3;
            this.field_u = 256;
            this.alignEntityToTileSurface(true);
            this.field_z = param1 * 64 + this.field_u * 64 / 256;
            this.field_e = this.field_B * 32 / 256 + param0 * 32;
            if (param2 != 0) {
              if (param2 == 28) {
                this.initializeBossVariantAttributes(true);
              }
              if (param2 != 28 ||
                var6 != 0) {
                if (TriangleMesh.isTileIndexedEnemyType(param2, -1)) {
                  this.initializeEntityTypeAttributes(param2, 93);
                  decompiledFrameRemainder0 = (7 == param2 ||
                    param2 == 22);
                  if (decompiledFrameRemainder0) {
                    this.field_f = -1;
                    decompiledFrameRemainder0 = (var6 != 0);
                  }
                }
                if ((decompiledFrameRemainder0) &&
                  (!(param2 < 8)) &&
                  (!(param2 >= 21))) {
                  this.field_w = 64;
                  this.field_Z = true;
                  this.field_I = 64;
                  if (param2 == 15) {
                    this.field_nb = true;
                  }
                  if ((param2 != 15 ||
                    var6 != 0) &&
                    (param2 == 20)) {
                    RosterEntryAndVolumeSupport.field_i = this;
                    this.field_Z = true;
                    this.field_I = 128;
                    this.field_w = 128;
                    if (var6 != 0) {
                      this.initializePlayerAttributes((byte) 25);
                    }
                  }}
              }} else {
              this.initializePlayerAttributes((byte) 25);
            }
            this.field_b = 0;
            this.field_a = 1;
            this.field_Y = false;
            this.field_d = this.field_db;
            return;
          }
          this.field_f = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5), "qe.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_A = new int[256];
    }
}
