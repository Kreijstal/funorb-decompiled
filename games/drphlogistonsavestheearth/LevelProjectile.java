/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LevelProjectile {
    private int field_B;
    double field_m;
    private double field_H;
    int field_u;
    private int field_a;
    static int[] field_o;
    int field_q;
    int field_I;
    static IntrusiveDeque field_h;
    private ParticleTrail[] field_j;
    private int field_f;
    private int field_E;
    private double field_z;
    RgbSprite field_g;
    double field_F;
    int field_l;
    private int field_n;
    private int[] field_x;
    private int[] field_v;
    double field_i;
    private double field_c;
    private int field_J;
    private int field_e;
    private double field_w;
    private int field_y;
    int field_t;
    static IntrusiveDeque field_A;
    double field_d;
    static int field_C;
    static int field_D;
    static int[] field_k;
    static SecondaryNodeHashTable field_r;
    static int[] field_p;
    static String field_s;
    static boolean field_G;
    static int field_b;

    final boolean advanceProjectileMotion(int param0, double param1, double param2) {
        boolean stackIn_39_0 = false;
        boolean stackIn_43_0 = false;
        boolean stackIn_57_0 = false;
        boolean stackIn_61_0 = false;
        boolean stackIn_87_0 = false;
        double var6;
        double var8;
        double var10;
        double var12;
        double var14;
        double var16;
        int var18;
        int var19;
        int var20;
        int var21;
        var21 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (-1 == this.field_I) {
          return true;
        }
        regionExit1: {
          this.field_m = this.field_m + this.field_z;
          this.field_F = param1;
          this.field_d = param2;
          this.field_l = this.field_l + 1;
          this.field_i = this.field_i + this.field_c;
          var6 = Math.sqrt(this.field_z * this.field_z + this.field_c * this.field_c);
          var8 = this.field_c / var6;
          var10 = this.field_z / var6;
          var12 = param1 - this.field_m;
          var20 = this.field_I;
          if (var20 == 2) {
            this.field_j[0].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 7, 24576, -117, 1, this.field_q + (int)this.field_i);
            this.field_j[1].advanceAndEmitTrailParticle(2 + (this.field_u + (int)this.field_m), 7, 48, param0 ^ 16390, 1, (int)this.field_i + this.field_q);
            this.field_j[2].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 7, 24576, param0 - 16533, 1, this.field_q + (int)this.field_i + 2);
            this.field_j[3].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m - 2, 7, 48, -102, 1, this.field_q + ((int)this.field_i + 2));
          } else {
            if (4 == var20) {
              this.field_j[0].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 4, 5263440, 114, 1, (int)this.field_i + this.field_q);
              this.field_j[1].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m + 2, 4, 5263440, -114, 1, (int)this.field_i + this.field_q);
              this.field_j[2].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 4, 5263440, 122, 1, 2 + (this.field_q + (int)this.field_i));
              this.field_j[3].advanceAndEmitTrailParticle(-2 + (int)this.field_m + this.field_u, 4, 5263440, param0 - 16596, 1, 2 + this.field_q + (int)this.field_i);
            } else {
              if (var20 == 6) {
                this.field_a = this.field_a - 32;
                stackIn_39_0 = !(this.field_a > 0);
                return stackIn_39_0;
              }
              if (27 == var20) {
                this.field_a = this.field_a - 4;
                stackIn_43_0 = !(this.field_a > 0);
                return stackIn_43_0;
              }
              if (11 != var20) {
                if (var20 != 13 &&
                  var20 != 15) {
                  if (var20 == 12) {
                    this.field_z = this.field_z + 0.1;
                  } else {
                    if (var20 != 14) {
                      if (0 == var20) {
                        this.field_j[0].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 20, 2097152, -113, 1, this.field_q + (int)this.field_i);
                        this.field_j[1].advanceAndEmitTrailParticle((int)this.field_m + ActorParticleTrail.nextBoundedRandomInt(this.field_y, param0 ^ 16506, MidiPcmStream.field_m), 10, 8192, 112, 1, (int)this.field_i + ActorParticleTrail.nextBoundedRandomInt(this.field_J, param0 - 16506, MidiPcmStream.field_m));
                      } else {
                        if (var20 != 5 &&
                          var20 != 10 &&
                          var20 != 16) {
                          if (var20 == 26) {
                            this.field_a = this.field_a - 4;
                            this.field_t = (int)Math.round((double)(this.field_a * ClientDisplaySupport.field_f[this.field_I]) / 255.0);
                            stackIn_61_0 = !(this.field_a > 0);
                            return stackIn_61_0;
                          }
                          if (var20 == 17) {
                            this.field_z = this.field_z + var12 / 30.0;
                            this.field_z = this.field_z * 0.95;
                            for (var20 = 0; var20 < this.field_j.length - 1; var20 += 2) {
                              this.field_j[var20].advanceAndEmitTrailParticle((int)((double)this.field_u + this.field_m - 3.0 * (Math.random() + var10 * (double)var20)), 8, 48, 119, 1, (int)((double)this.field_q + this.field_i - 3.0 * (Math.random() + (double)var20 * var8)));
                              this.field_j[var20 + 1].advanceAndEmitTrailParticle((int)(this.field_m + (double)this.field_u - (Math.random() + (double)(1 + var20) * var10) * 3.0), 8, 24576, 116, 1, (int)((double)this.field_q + this.field_i - (Math.random() + var8 * (double)(var20 + 1)) * 3.0));
                            }
                          } else {
                            if (var20 == 18) {
                              for (var20 = 0; this.field_j.length > var20; var20++) {
                                this.field_j[var20].advanceAndEmitTrailParticle((int)((double)this.field_u + this.field_m - (double)var20 * var10), 2, 24624, 2, 1, (int)(-(var8 * (double)var20) + ((double)this.field_q + this.field_i)));
                              }
                            } else {
                              if (var20 == 22) {
                                this.field_z = this.field_z + var12 / 30.0;
                                this.field_z = this.field_z * 0.95;
                                this.field_j[0].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 5, 5242880, 116, 1, this.field_q + (int)this.field_i + 3);
                                this.field_j[1].advanceAndEmitTrailParticle((int)this.field_m + (this.field_u + 1), 3, 12288, -93, 1, 2 + this.field_q + (int)this.field_i);
                                this.field_j[2].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 5, 5242880, 105, 1, 1 + this.field_q + (int)this.field_i);
                                this.field_j[3].advanceAndEmitTrailParticle(this.field_u + ((int)this.field_m - 1), 3, 12288, param0 ^ 16400, 1, 0 + ((int)this.field_i + this.field_q));
                                this.field_j[4].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 5, 5242880, 119, 1, this.field_q + (int)this.field_i - 1);
                                this.field_j[5].advanceAndEmitTrailParticle(1 + (int)this.field_m + this.field_u, 3, 12288, param0 - 16527, 1, -2 + (int)this.field_i + this.field_q);
                                this.field_j[6].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 5, 5251072, -119, 1, (int)this.field_i + this.field_q - 3);
                                this.field_j[7].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m - 1, 3, 12288, -85, 1, this.field_q + (int)this.field_i - 4);
                                this.field_j[8].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 5, 5242880, -109, 1, -5 + ((int)this.field_i + this.field_q));
                                this.field_j[9].advanceAndEmitTrailParticle((int)this.field_m + (this.field_u + 1), 3, 12288, param0 - 16623, 1, this.field_q + ((int)this.field_i - 6));
                                break regionExit1;
                              }
                              if (var20 == 20) {
                                this.field_j[0].advanceAndEmitTrailParticle((int)this.field_m, 5, 8947848, param0 - 16408, 0, this.field_q + (int)this.field_i);
                              } else {
                                if (var20 == 19) {
                                  for (var20 = 0; this.field_j.length > var20; var20++) {
                                    this.field_j[var20].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 1, 16776960, -114, 0, (int)(-((double)var20 * this.field_c / (double)this.field_j.length) + this.field_i));
                                  }
                                } else {
                                  if (23 != var20) {
                                    if (28 != var20) {
                                      break regionExit1;
                                    }
                                    this.field_a = this.field_a - 51;
                                    stackIn_87_0 = !(this.field_a > 0);
                                    return stackIn_87_0;
                                  }
                                  this.field_B = this.field_l / 3 % GameProgressQuery.field_i.length;
                                  if (this.field_t < 100) {
                                    var19 = 4210752;
                                    var18 = 983040;
                                  } else {
                                    if (150 <= this.field_t) {
                                      var18 = 1048592;
                                      var19 = 20224;
                                    } else {
                                      var19 = 20224;
                                      var18 = 983040;
                                    }
                                  }
                                  this.field_g = GameProgressQuery.field_i[this.field_B];
                                  for (var20 = -2; 2 >= var20; var20++) {
                                    this.field_j[var20 + 2].advanceAndEmitTrailParticle((int)this.field_m + (this.field_u - 5 * var20), 20, var18, -9, 1, this.field_q + (int)this.field_i);
                                  }
                                  for (var20 = -1; var20 <= 1; var20++) {
                                    this.field_j[6 + var20].advanceAndEmitTrailParticle(-(var20 * 5) + (int)this.field_m + this.field_u, 10, var19, param0 ^ 16411, 1, (int)this.field_i + this.field_q);
                                  }
                                }
                              }
                            }
                          }
                          break regionExit1;
                        }
                      }
                      this.field_a = this.field_a - 2;
                      if (this.field_I == 16) {
                        this.field_a = this.field_a - 2;
                      }
                      this.field_t = (int)Math.round((double)(ClientDisplaySupport.field_f[this.field_I] * this.field_a) / 255.0);
                      stackIn_57_0 = !(0 < this.field_a);
                      return stackIn_57_0;
                    }
                  }
                  this.field_j[0].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 7, 6291456, -53, 1, this.field_q + (int)this.field_i);
                  this.field_j[1].advanceAndEmitTrailParticle(2 + (this.field_u + (int)this.field_m), 7, 12288, -48, 1, this.field_q + (int)this.field_i);
                  this.field_j[2].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 7, 6291456, param0 ^ -16455, 1, this.field_q + (int)this.field_i + 2);
                  this.field_j[3].advanceAndEmitTrailParticle(-2 + (this.field_u + (int)this.field_m), 7, 12288, 122, 1, 2 + this.field_q + (int)this.field_i);
                  break regionExit1;
                }
                var14 = Math.atan2(this.field_c, this.field_z);
                var16 = Math.atan2(LoginMethod.field_a.field_N - this.field_i, -this.field_m + LoginMethod.field_a.field_D);
                if (var14 < var16) {
                  var14 = var14 + 0.05;
                } else {
                  var14 = var14 - 0.05;
                }
                this.field_c = var6 * KeyboardAndHudState.sampleSine(65535, var14);
                this.field_z = DequeWidgetContainer.sampleCosine(var14, 32768) * var6;
                this.field_j[0].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 7, 6291456, 120, 1, (int)this.field_i + this.field_q);
                this.field_j[1].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m + 2, 7, 48, -120, 1, (int)this.field_i + this.field_q);
                this.field_j[2].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 7, 6291456, param0 - 16395, 1, this.field_q + ((int)this.field_i + 2));
                this.field_j[3].advanceAndEmitTrailParticle(-2 + ((int)this.field_m + this.field_u), 7, 48, 118, 1, 2 + (this.field_q + (int)this.field_i));
              } else {
                this.field_j[0].advanceAndEmitTrailParticle((int)this.field_m + this.field_u, 9, 24576, 114, 1, this.field_q + (int)this.field_i);
                this.field_j[1].advanceAndEmitTrailParticle(2 + (int)this.field_m + this.field_u, 9, 48, param0 ^ -16430, 1, (int)this.field_i + this.field_q);
                this.field_j[2].advanceAndEmitTrailParticle(this.field_u + (int)this.field_m, 9, 24576, -117, 1, this.field_q + (int)this.field_i + 2);
                this.field_j[3].advanceAndEmitTrailParticle(this.field_u + ((int)this.field_m - 2), 9, 48, -20, 1, 2 + ((int)this.field_i + this.field_q));
              }
            }
          }
        }
        if (!((double)this.field_e > this.field_i) &&
          !((double)this.field_f < this.field_i) &&
          !(this.field_m < (double)this.field_n) &&
          !((double)this.field_E < this.field_m)) {
          if (this.field_I == 22) {
            this.field_c = this.field_c + 0.5;
          }
          if (this.field_I == 20) {
            this.field_z = this.field_z + 0.3;
          }
          if (param0 == 16510) {
            return false;
          }
          field_h = (IntrusiveDeque) null;
          return false;
        }
        return true;
    }

    final boolean repositionAndAdvanceProjectile(double param0, double param1, double param2, double param3, boolean param4) {
        this.field_i = param2;
        this.field_m = param1;
        if (!param4) {
          field_o = (int[]) null;
        }
        return this.advanceProjectileMotion(16510, this.field_F, this.field_d);
    }

    final boolean tickProjectile(byte param0) {
        if (param0 > -84) {
          return false;
        }
        return this.advanceProjectileMotion(16510, this.field_F, this.field_d);
    }

    final static void initializeMenuPageLayouts(byte param0) {
        WidgetStyleLayer.field_b[2] = 240;
        RegistrationAgreementPane.field_O[2] = 180;
        WidgetStyleLayer.field_b[4] = 80;
        WidgetStyleLayer.field_b[10] = 80;
        RegistrationAgreementPane.field_O[4] = 56;
        if (param0 != 86) {
          field_s = (String) null;
        }
        RegistrationAgreementPane.field_O[10] = 56;
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{5}, 390, 275, 4, 455, 30, (byte) 123);
        ClientFrameQueues.field_a[4] = new GameMenuPage(4);
        GameMenuLayout.field_j[9] = new int[]{2, 5};
        ClientFrameQueues.field_a[9] = new GameMenuPage(9);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{35, 36, 37, 6}, 385, 200, 2, 540, 30, (byte) 124);
        ClientFrameQueues.field_a[2] = new GameMenuPage(2);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{5}, 390, 200, 12, 455, 30, (byte) 119);
        ClientFrameQueues.field_a[12] = new GameMenuPage(12);
        GameMenuLayout.field_b[10] = GameMenuLayout.field_b[4];
        GameMenuLayout.field_j[10] = new int[]{5, 26, 27, 28, 29, 30, 31, 32, 33, 34};
        GameMenuLayout.field_i[10] = GameMenuLayout.field_b[10] + ScriptFontResources.field_b.stringWidth(SocialContact.field_ob[10]);
        ClientFrameQueues.field_a[10] = new GameMenuPage(10);
        if (0 < CheckboxPainter.field_g &&
          GameplayHudResources.isFullscreenAvailable(ResourceLoadingProgress.field_d, 0)) {
          AlphaWidgetContainer.defineMenuPageLayout(new int[]{1, 3, 10, 11, 4, 19, 7}, 200, 200, 1, 540, 30, (byte) 122);
          ClientFrameQueues.field_a[1] = new GameMenuPage(1);
        }
    }

    final static void showAlternateAccountPanel(byte param0) {
        PcmOutputWorker.field_e.replaceContent(33, new GuestPlayConfirmationForm());
        if (param0 <= 78) {
          field_C = -56;
        }
    }

    LevelProjectile(int param0, double param1, double param2, double param3, double param4, double param5, double param6) {
        this(param0, param1, param2, param3, param4, param5, param6, ClientDisplaySupport.field_f[param0]);
    }

    public static void clearStaticReferences(boolean param0) {
        field_A = null;
        field_o = null;
        field_h = null;
        if (param0) {
          return;
        }
        field_p = null;
        field_s = null;
        field_k = null;
        field_r = null;
    }

    final void drawProjectileAndTrail(byte param0) {
        int var5_int = 0;
        BranchingArcEffect stackIn_15_0 = null;
        int stackIn_15_1 = 0;
        int stackIn_15_2 = 0;
        boolean stackIn_16_3;
        int var2;
        int var3;
        int var4;
        double var5;
        double var7;
        int var9;
        double var10;
        BranchingArcEffect var12;
        int var13;
        int var14;
        int var15;
        int[] var16;
        int var17;
        int var18;
        int var19;
        int[] var20;
        int[] var21;
        var19 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 < 101) {
          return;
        }
        if (2 == LoginMethod.field_e) {
          for (var5_int = 0; this.field_j.length > var5_int; var5_int++) {
            this.field_j[var5_int].drawParticleTrail(-1);
          }
        }
        var17 = this.field_I;
        if (var17 == 21) {
          SpriteAndRasterEffects.drawFanningArcTrail((int)this.field_w, (int)this.field_H, (int)this.field_i, (int)this.field_m, 0.15, 255, 0.8);
        } else {
          if (var17 == 28) {
            var7 = -this.field_F + this.field_m;
            var5 = -this.field_d + this.field_i;
            var9 = (int)AlphaWidgetContainer.vectorMagnitude(true, var5, var7) / 4;
            if (var9 > 64) {
              var9 = 64;
            }
            var10 = 3.141592653589793 + Math.atan2(var5, var7);
            var12 = new BranchingArcEffect((int)this.field_i, (int)this.field_m, var9, var10, 0.5, 0.9, 1, 1.5, 0.92, this.field_l);
            var2 = 128 * this.field_a;
            var3 = 64 * this.field_a;
            var4 = this.field_a * 255;
            var2 = var2 >> 8;
            var3 = var3 >> 8;
            var4 = var4 >> 8;
            var3 = var3 << 8;
            var2 = var2 << 16;
            stackIn_15_0 = var12;
            stackIn_15_1 = -1093327740;
            stackIn_15_2 = 16777215;
            stackIn_16_3 = (LoginMethod.field_e == 2);
            ((BranchingArcEffect) (Object) stackIn_15_0).drawBranchingArc(stackIn_15_1, stackIn_15_2, stackIn_16_3, var4 | (var2 | var3));
          } else {
            if (26 == var17) {
              var13 = -this.field_a + 255;
              this.field_g.bindAsRenderTarget();
              SoftwareRasterizer.fillCircle(this.field_g.field_y / 2, this.field_g.field_w / 2, var13, 1);
              ArchiveRequest.field_C.setAsRasterTarget(119);
              var15 = (int)this.field_m + this.field_g.field_w / 2;
              var14 = (int)this.field_i + this.field_g.field_y / 2;
              var3 = 255;
              var4 = 128;
              var2 = 0;
              SoftwareRasterizer.fillCircleAlpha(var14, var15, var13, 16777215, this.field_a);
              var21 = new int[255];
              var20 = var21;
              var16 = var20;
              for (var17 = 0; var17 < 255; var17++) {
                var18 = (var17 >> 5) + 1;
                var16[var17] = (var3 / var18 << 8) + (var2 / var18 << 16) + var4 / var18;
              }
              SoftwareRasterizer.addRadialGlow(var14 << 4, var15 << 4, var13 << 3, 254, var21);
            } else {
              if (BranchingArcEffect.field_n[this.field_I] != 0) {
                this.field_g.drawAdditive((int)this.field_i, (int)this.field_m, this.field_a);
              } else {
                if (this.field_a == 256) {
                  this.field_g.draw((int)this.field_i, (int)this.field_m);
                } else {
                  this.field_g.drawWithOpacity((int)this.field_i, (int)this.field_m, this.field_a);
                }
              }
            }
          }
        }
        if (LoginMethod.field_a.field_F) {
          AccountCredentialValue.field_g.drawCentredAlpha(Integer.toString(this.field_t), (int)this.field_i, (int)this.field_m, 16777215, 16777215, 128);
        }
    }

    LevelProjectile(int param0, double param1, double param2, double param3, double param4, double param5, double param6, int param7) {
        int var15;
        int var15Lifetime1;
        int var15Lifetime2;
        int var15Lifetime3;
        this.field_B = 0;
        this.field_x = new int[]{2, 0, 4, 0, 4, 0, 0, 0, 0, 0, 0, 4, 4, 4, 4, 4, 0, 8, 10, 0, 2, 0, 10, 8, 0, 0, 10, 0, 0};
        this.field_l = 0;
        this.field_v = new int[]{256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 256, 192, 256, 256, 256, 256};
        this.field_H = param2;
        this.field_w = param1;
        this.field_I = param0;
        this.field_i = this.field_w;
        this.field_z = param4;
        this.field_t = param7;
        this.field_c = param3;
        this.field_m = this.field_H;
        this.field_j = new ParticleTrail[this.field_x[this.field_I]];
        this.field_g = FullscreenStatusDialog.field_hb[this.field_I];
        this.field_a = this.field_v[this.field_I];
        this.field_d = param5;
        this.field_F = param6;
        if (StartupMeshMaterial.field_g[this.field_I] != -1) {
          var15 = ConfirmedEmailAvailabilityValidator.computeHorizontalAudioPan(127, (int)param1);
          ClientFrameQueues.playSoundEffectAtVolumeAndPan(-27610, DualLinkNode.field_s[this.field_I], var15, GameProgressUpdate.field_r[StartupMeshMaterial.field_g[this.field_I]]);
        }
        var15Lifetime1 = this.field_I;
        if (var15Lifetime1 != 5 &&
          var15Lifetime1 != 10 &&
          var15Lifetime1 != 16) {
          if (var15Lifetime1 == 6 ||
            var15Lifetime1 == 27) {
            this.field_m = this.field_m + (double)(this.field_g.field_C >> 1);
          }
        } else {
          this.field_i = this.field_i - 400.0;
        }
        boolean decompiledFrameRemainder0 = true;
        var15Lifetime2 = this.field_I;
        if (var15Lifetime2 != 20 &&
          19 != var15Lifetime2) {
          if (24 == var15Lifetime2) {
            this.field_f = 740;
            this.field_E = 450;
            this.field_n = -50;
            this.field_e = 0;
            decompiledFrameRemainder0 = false;
          }
          else {
            if (var15Lifetime2 != 25 &&
              var15Lifetime2 != 22 &&
              var15Lifetime2 != 23 &&
              var15Lifetime2 != 21) {
              this.field_n = -500;
              this.field_e = -500;
              this.field_f = 1140;
              this.field_E = 450;
              decompiledFrameRemainder0 = false;
            }
          }
        }
        if (decompiledFrameRemainder0) {
          this.field_f = 740;
          this.field_E = 450;
          this.field_n = -50;
          this.field_e = 0;
        }
        for (var15Lifetime3 = 0; var15Lifetime3 < this.field_j.length; var15Lifetime3++) {
          this.field_j[var15Lifetime3] = new ParticleTrail();
        }
        if (null != this.field_g) {
          this.field_q = this.field_g.field_y / 2 + this.field_g.field_D;
          this.field_u = this.field_g.field_v + this.field_g.field_w / 2;
          this.field_y = this.field_g.field_C;
          this.field_J = this.field_g.field_z;
          this.field_i = this.field_i - (double)this.field_q;
          this.field_m = this.field_m - (double)this.field_u;
        } else {
          this.field_J = 0;
          this.field_q = 0;
          this.field_y = 0;
          this.field_u = 0;
        }
    }

    static {
        field_h = new IntrusiveDeque();
        field_A = new IntrusiveDeque();
        field_k = new int[]{-1, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 71, 68, 68, -1, -1, -1, -1, 68, 68, -1, -1, -1, -1};
        field_p = new int[8192];
        field_G = true;
        field_b = 0;
        field_s = "New game";
    }
}
