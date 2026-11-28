/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Slime {
    static int field_a;
    int field_p;
    double field_o;
    int field_n;
    int field_f;
    int field_t;
    double field_c;
    static IntrusiveDeque field_k;
    int field_h;
    private int field_s;
    double field_d;
    int field_i;
    static String field_b;
    int field_l;
    private int field_m;
    double field_e;
    double field_u;
    private RawPcmStream field_r;
    double field_j;
    private RawPcmStream field_g;
    double field_q;

    final void drawSlimeAndPlayerHud(int param0, boolean param1, int param2) {
        int var4;
        int var5;
        int var6_int;
        int var10;
        RgbSprite var6;
        int var8;
        int var9;
        RgbSprite var12;
        RgbSprite var13;
        RgbSprite var14;
        RgbSprite var15;
        RgbSprite var16;
        RgbSprite var17;
        int var6_intLifetime1;
        int var6_intLifetime1Lifetime1;
        var10 = Bounce.field_N;
        var4 = 0;
        if (param1) {
          this.updateSlimePhysics((Platform[]) null, (PcmStreamMixer) null, 62, (PcmSample[]) null, -0.16860739722231136, (byte) 54);
        }
        SoftwareRasterizer.resetClip();
        var5 = 0;
        if (PcmResampler.field_g ||
          MusicPatchPcmStream.field_o != null &&
          MusicPatchPcmStream.field_o.field_d) {
          if (0 == param0) {
            var5 = 32 + param2 / 2;
            var4 = param2 / 2;
            SoftwareRasterizer.fillRectangle(2, -32 + (2 + var5), -4 + param2, 156, 0);
            LoginNameValue.drawNineSlice(160, var5 - 32, ConfirmedEmailAvailabilityValidator.field_p, (byte) -99, param2, 0);
            ResourceArchive.field_e.drawCentred(PcmResampler.field_f, var4, var5 + 64, 16777215, -1);
            SpriteButtonStyle.field_s.drawCentred(KeyDisplayNames.field_b[EmailFormatValidator.field_m] + "<lt> <gt>" + KeyDisplayNames.field_b[ClientReadinessChecks.field_a], var4, 24 + var5 + 64, 11579647, -1);
          }
          if (param0 == 1) {
            var4 = -1 + (-(param2 / 2) + 640);
            var5 = param2 / 2 + 32;
            SoftwareRasterizer.fillRectangle(640 - param2 + 2, var5 - 30, param2 - 4, 156, 0);
            LoginNameValue.drawNineSlice(160, -32 + var5, ConfirmedEmailAvailabilityValidator.field_p, (byte) -116, param2, 640 - param2);
            ResourceArchive.field_e.drawCentred(ClientResourceDecoders.field_a, var4, var5 + 64, 16777215, -1);
            if (2 != field_a) {
              SpriteButtonStyle.field_s.drawCentred(RasterStateStack.field_a, var4, var5 + 64 + 24, 16744576, -1);
              SpriteButtonStyle.field_s.drawCentred(MusicPatchPcmStream.field_k, var4, 20 + var5 + 64 + 24, 16744576, -1);
            } else {
              ResourceArchive.field_e.drawCentred(RasterStateStack.field_a, var4, 18 + (var5 + 64), 16744576, -1);
              ResourceArchive.field_e.drawCentred(MusicPatchPcmStream.field_k, var4, 14 + (var5 + 64) + 18, 16744576, -1);
            }
          }
          if (param0 == 2) {
            var5 = 32 + (param2 / 2 + 240);
            var4 = param2 / 2;
            SoftwareRasterizer.fillRectangle(2, 2 + (var5 - 32), param2 - 4, 156, 0);
            LoginNameValue.drawNineSlice(160, -32 + var5, ConfirmedEmailAvailabilityValidator.field_p, (byte) -112, param2, 0);
            ResourceArchive.field_e.drawCentred(HighscoresMenuState.field_b, var4, var5 + 64, 16777215, -1);
            SpriteButtonStyle.field_s.drawCentred(KeyDisplayNames.field_b[UnreadMessageState.field_g] + "<lt> <gt>" + KeyDisplayNames.field_b[ProgressDialog.field_S], var4, var5 + 64 + 24, 8454016, -1);
          }
        }
        SoftwareRasterizer.setClip(param2, 0, 512 + param2, 446);
        if (this.field_p == 0) {
          var6 = new RgbSprite(100, 100);
          var8 = (int)((double)param2 + this.field_u) - 50;
          var9 = -50 + (int)(this.field_j - this.field_e / 2.0);
          var6.bindAsRenderTarget();
          Platform.field_a[param0].drawRotatedSprite(50, 0, -741572379, (int)this.field_o, 50);
          PanelSpriteFactory.field_d[param0].drawRotatedSprite((int)(-(1.3 * this.field_c) + (50.0 + this.field_e / 20.0)), 0, -741572379, (int)this.field_o, (int)(50.0 + this.field_e / 4.0 - 0.5 * this.field_q));
          if (this.field_d > 0.0) {
            DropTargetWidgetContainer.field_A.drawRotatedSprite((int)(0.8 * this.field_c + 50.0), 0, -741572379, (int)this.field_o + 10, (int)(-(1.0 * this.field_e / 4.0) + 50.0 + this.field_q * 0.6));
          }
          if (2 == param0) {
            var16 = new RgbSprite(100, 100);
            var16.bindAsRenderTarget();
            ClientTypeLists.field_b.drawRotatedSprite((int)(50.0 - this.field_e / 6.0 + 0.8 * this.field_c), 0, -741572379, 96, (int)(this.field_q * 0.6 + (50.0 - 1.0 * this.field_e / 4.0)));
            ClientTypeLists.field_b.drawRotatedSprite((int)(50.0 + 0.8 * this.field_c), 0, -741572379, 128, (int)(50.0 - 1.0 * this.field_e / 4.0 + this.field_q * 0.6));
            ClientTypeLists.field_b.drawRotatedSprite((int)(this.field_c * 0.8 + (this.field_e / 5.0 + 50.0)), 0, -741572379, 85, (int)(50.0 - this.field_e * 1.0 / 4.0 + this.field_q * 0.6));
            var6.bindAsRenderTarget();
            var16.drawWithIntensity(-1, 0, 0);
            var16.drawWithIntensity(1, 0, 0);
            var16.drawWithIntensity(0, -1, 0);
            var16.drawWithIntensity(0, 1, 0);
            var16.draw(0, 0);
            var12 = new RgbSprite(100, 100);
            var17 = var12;
            var12.bindAsRenderTarget();
            ArchiveNetworkStatus.field_a[param0].drawRotatedSprite((int)(50.0 - this.field_e / 6.0 + this.field_c * 1.2), 0, -741572379, 96, (int)(this.field_q + (50.0 - this.field_e * 1.0 / 4.0)));
            ArchiveNetworkStatus.field_a[param0].drawRotatedSprite((int)(1.2 * this.field_c + 50.0), 0, -741572379, 128, (int)(50.0 - 1.0 * this.field_e / 4.0 + this.field_q));
            ArchiveNetworkStatus.field_a[param0].drawRotatedSprite((int)(this.field_c * 1.2 + (50.0 + this.field_e / 5.0)), 0, -741572379, 85, (int)(this.field_q + (50.0 - 1.0 * this.field_e / 4.0)));
            var6.bindAsRenderTarget();
            var17.drawWithIntensity(-1, 0, 0);
            var17.drawWithIntensity(1, 0, 0);
            var17.drawWithIntensity(0, -1, 0);
            var17.drawWithIntensity(0, 1, 0);
            var17.draw(0, 0);
          } else {
            var14 = new RgbSprite(100, 100);
            var14.bindAsRenderTarget();
            ClientTypeLists.field_b.drawRotatedSprite((int)(-(this.field_e / 10.0) + 50.0 + this.field_c * 0.8), 0, -741572379, 128, (int)(50.0 - this.field_e * 1.0 / 4.0 + this.field_q * 0.6));
            ClientTypeLists.field_b.drawRotatedSprite((int)(0.8 * this.field_c + (this.field_e / 10.0 + 50.0)), 0, -741572379, 128, (int)(this.field_q * 0.6 + (50.0 - this.field_e * 1.0 / 4.0)));
            var6.bindAsRenderTarget();
            var14.drawWithIntensity(-1, 0, 0);
            var14.drawWithIntensity(1, 0, 0);
            var14.drawWithIntensity(0, -1, 0);
            var14.drawWithIntensity(0, 1, 0);
            var14.draw(0, 0);
            var13 = new RgbSprite(100, 100);
            var15 = var13;
            var15.bindAsRenderTarget();
            ArchiveNetworkStatus.field_a[param0].drawRotatedSprite((int)(50.0 - this.field_e / 10.0 + this.field_c * 1.2), 0, -741572379, 128, (int)(this.field_q + (-(1.0 * this.field_e / 4.0) + 50.0)));
            ArchiveNetworkStatus.field_a[param0].drawRotatedSprite((int)(this.field_e / 10.0 + 50.0 + this.field_c * 1.2), 0, -741572379, 128, (int)(-(this.field_e * 1.0 / 4.0) + 50.0 + this.field_q));
            var6.bindAsRenderTarget();
            var15.drawWithIntensity(-1, 0, 0);
            var15.drawWithIntensity(1, 0, 0);
            var15.drawWithIntensity(0, -1, 0);
            var15.drawWithIntensity(0, 1, 0);
            var15.draw(0, 0);
          }
          SlimeCollisionSupport.field_d.setAsRasterTarget(64);
          var4 = var4 - var6.field_s / 2;
          var5 -= 32;
          var6.trimTransparentBorders();
          if ((PcmResampler.field_g ||
            MusicPatchPcmStream.field_o != null &&
            MusicPatchPcmStream.field_o.field_d) && 0 < this.field_n) {
            var6.draw(var4, var5);
          }
          SoftwareRasterizer.setClip(param2, 0, 512 + param2, 446);
          if (this.field_i / 5 % 2 == 0 &&
            this.field_n > 0) {
            var6.drawWithIntensity(-1 + var8, var9, 0);
            var6.drawWithIntensity(1 + var8, var9, 0);
            var6.drawWithIntensity(var8, var9 - 1, 0);
            var6.drawWithIntensity(var8, var9 + 1, 0);
            var6.draw(var8, var9);
          }
        } else {
          if (this.field_p == 1) {
            var6_int = 8 * param0 + (-(8 * this.field_f) + 400) / 50 % 8;
            if ((param0 + 1) * 8 > var6_int) {
              LeaderboardPlayerRecord.field_c[var6_int].drawRotatedSprite((int)((double)param2 + this.field_u), 0, -741572379, (int)this.field_o, (int)(-34.0 + (480.0 - this.field_e)));
            }
            if (PcmResampler.field_g ||
              null != MusicPatchPcmStream.field_o &&
              MusicPatchPcmStream.field_o.field_d) {
              var5 += 18;
              SoftwareRasterizer.resetClip();
              LeaderboardPlayerRecord.field_c[8 * param0 + 7].draw(var4 - 25, var5 - 75);
              SoftwareRasterizer.setClip(param2, 0, 512 + param2, 446);
            }
          }
          if (this.field_p == 2) {
            var6_intLifetime1 = 0;
            if (50 >= this.field_f) {
              var6_intLifetime1Lifetime1 = 3 * param0 + 2;
            } else {
              var6_intLifetime1Lifetime1 = 3 * param0 + (100 - this.field_f) * 3 / 50;
            }
            if (var6_intLifetime1Lifetime1 < 3 * param0 + 3) {
              FlatCheckboxStyle.field_m[var6_intLifetime1Lifetime1].drawRotatedSprite((int)(this.field_u + (double)param2), 0, -741572379, (int)this.field_o, (int)(-(this.field_e / 2.0) + this.field_j));
            }
            if (PcmResampler.field_g ||
              MusicPatchPcmStream.field_o != null &&
              MusicPatchPcmStream.field_o.field_d) {
              var5 += 18;
              SoftwareRasterizer.resetClip();
              FlatCheckboxStyle.field_m[2 + param0 * 3].drawRotatedSprite(var4, 0, -741572379, (int)this.field_o, var5);
              SoftwareRasterizer.setClip(param2, 0, 512 + param2, 446);
            }
          }
          if (this.field_p == 3) {
            LoginPanel.field_G[param0].drawRotatedSprite((int)((double)param2 + this.field_u), 0, -741572379, 100 + ((int)this.field_o - 4 * this.field_f), (int)(this.field_j - this.field_e / 2.0));
            if (PcmResampler.field_g ||
              MusicPatchPcmStream.field_o != null &&
              MusicPatchPcmStream.field_o.field_d) {
              SoftwareRasterizer.resetClip();
              var5 += 18;
              LoginPanel.field_G[param0].drawRotatedSprite(var4, 0, -741572379, (int)this.field_o, var5);
              SoftwareRasterizer.setClip(param2, 0, 512 + param2, 446);
            }
          }
        }
    }

    final void updateSlimePhysics(Platform[] param0, PcmStreamMixer param1, int param2, PcmSample[] param3, double param4, byte param5) {
        RuntimeException stackIn_249_0 = null;
        StringBuilder stackIn_249_1 = null;
        String stackIn_250_2 = null;
        StringBuilder stackIn_252_1 = null;
        String stackIn_253_2 = null;
        StringBuilder stackIn_255_1 = null;
        String stackIn_256_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = Bounce.field_N;
        try {
          this.field_e = this.field_o * 50.0 / 128.0;
          if (96.0 > this.field_o) {
            this.field_o = this.field_o + 0.05;
            if (this.field_o > 96.0) {
              this.field_o = 96.0;
            }
          }
          if (param5 != 90) {
            return;
          }
          if (96.0 < this.field_o) {
            this.field_o = this.field_o - 0.05;
            if (96.0 > this.field_o) {
              this.field_o = 96.0;
            }
          }
          if (this.field_p == 0 ||
            this.field_p == 2) {
            var8_int = 0;
            if (this.field_d > 0.0) {
              this.field_d = this.field_d - 0.1;
            }
            var9 = 0;
            if (this.field_p > 0) {
              this.field_c = 0.99 * this.field_c;
            }
            if (this.field_i > 0) {
              this.field_i = this.field_i - 1;
            }
            if (this.field_c < -4.0) {
              this.field_c = -4.0;
            }
            if (4.0 < this.field_c) {
              this.field_c = 4.0;
            }
            if (this.field_c < 0.0) {
              this.field_u = this.field_u - (-this.field_c + 0.0) * 128.0 / this.field_o;
              this.field_c = this.field_c + 0.1;
              if (this.field_c > 0.0) {
                this.field_c = 0.0;
              }
            }
            if (this.field_q != 0.0) {
              this.field_t = -1;
            }
            if (this.field_c > 0.0) {
              this.field_u = this.field_u + this.field_c * 128.0 / this.field_o;
              this.field_c = this.field_c - 0.1;
              if (0.0 > this.field_c) {
                this.field_c = 0.0;
              }
            }
            if (this.field_t <= -1) {
              if (0.0 < this.field_q) {
                for (var10 = 0; param2 > var10; var10++) {
                  if (this.field_u > -(this.field_e / 2.0) + (param0[var10].field_c - 64.0) &&
                    param0[var10].field_c + 64.0 + this.field_e / 2.0 > this.field_u &&
                    6 != param0[var10].field_d &&
                    param0[var10].field_j > this.field_j &&
                    param0[var10].field_j < 1.0 + (this.field_q + this.field_j + param4)) {
                    this.field_t = var10;
                    if (InteractiveWidget.field_x) {
                      param1.playSample(param3[7], 100, DiskArchiveRequest.field_w * 48 / 256);
                    }
                    this.field_j = param0[this.field_t].field_j;
                    this.field_q = 0.0;
                  }
                  if (this.field_u > -(this.field_e / 2.0) + (param0[var10].field_c - (double)param0[var10].field_b) &&
                    param0[var10].field_c + (double)param0[var10].field_b + this.field_e / 2.0 > this.field_u &&
                    6 == param0[var10].field_d &&
                    param0[var10].field_j > this.field_j &&
                    this.field_j + this.field_q + param4 + 1.0 > param0[var10].field_j) {
                    this.field_t = var10;
                    if (InteractiveWidget.field_x) {
                      param1.playSample(param3[14], 100, 96 * DiskArchiveRequest.field_w / 256);
                    }
                    this.field_j = param0[this.field_t].field_j;
                    this.field_q = 0.0;
                  }
                }
              }
              if (this.field_t == -1) {
                this.field_j = this.field_j + this.field_q;
                this.field_q = this.field_q + 0.2;
              } else {
                this.field_q = 0.0;
              }
            } else {
              if (param0[this.field_t].field_d == 1 &&
                1 >= param0[this.field_t].field_b) {
                param0[this.field_t].field_b = 1;
                this.field_j = this.field_j - 6.0;
                this.field_q = -(403.20000000000005 / this.field_o) - StartupLogoRenderer.field_c;
                this.field_t = -1;
                if (InteractiveWidget.field_x &&
                  91.0 > this.field_o) {
                  param1.playSample(param3[5], 100, 96 * DiskArchiveRequest.field_w / 256);
                }
                if (InteractiveWidget.field_x &&
                  91.0 <= this.field_o &&
                  this.field_o <= 101.0) {
                  param1.playSample(param3[4], 100, DiskArchiveRequest.field_w * 96 / 256);
                }
                if (InteractiveWidget.field_x &&
                  this.field_o > 101.0) {
                  param1.playSample(param3[6], 100, 96 * DiskArchiveRequest.field_w / 256);
                }
                if (LoginFormResources.field_b == 1 &&
                  null == MusicPatchPcmStream.field_o) {
                  if (UnreadMessageState.field_e < 6) {
                    UnreadMessageState.field_e = UnreadMessageState.field_e + 1;
                    DisplayNameSelectionFlow.field_c = DisplayNameSelectionFlow.field_c + 10000;
                  }
                  if (UnreadMessageState.field_e == 5) {
                    CredentialPacketEncoder.unlockAchievement(false, 3, 252);
                  }
                }
              }
              if (-1 < this.field_t &&
                param0[this.field_t].field_d != 1) {
                DisplayNameSelectionFlow.field_c = DisplayNameSelectionFlow.field_c - UnreadMessageState.field_e * 10000;
                UnreadMessageState.field_e = 0;
              }
              if (this.field_t > -1 &&
                param0[this.field_t].field_d == 2 &&
                0 == param0[this.field_t].field_b &&
                91.0 < this.field_o) {
                param0[this.field_t].field_b = 1;
                if (InteractiveWidget.field_x) {
                  param1.playSample(param3[0], 100, 96 * DiskArchiveRequest.field_w / 256);
                }
                if (LoginFormResources.field_b == 1 &&
                  MusicPatchPcmStream.field_o == null) {
                  if (GuestPlayConfirmationForm.field_C < 6) {
                    GuestPlayConfirmationForm.field_C = GuestPlayConfirmationForm.field_C + 1;
                    DisplayNameSelectionFlow.field_c = DisplayNameSelectionFlow.field_c + 100000;
                  }
                  if (5 == GuestPlayConfirmationForm.field_C) {
                    CredentialPacketEncoder.unlockAchievement(false, 4, 251);
                  }
                }
              }
              if (this.field_t > -1 &&
                param0[this.field_t].field_d != 2) {
                DisplayNameSelectionFlow.field_c = DisplayNameSelectionFlow.field_c - 100000 * GuestPlayConfirmationForm.field_C;
                GuestPlayConfirmationForm.field_C = 0;
              }
              if (this.field_t > -1 &&
                param0[this.field_t].field_d == 2 &&
                16 < param0[this.field_t].field_b) {
                this.field_t = -1;
              }
              if (this.field_t > -1 &&
                3 == param0[this.field_t].field_d) {
                this.field_c = this.field_c + 0.2;
              }
              if (this.field_t > -1 &&
                4 == param0[this.field_t].field_d) {
                this.field_c = this.field_c - 0.2;
              }
              if (-1 < this.field_t &&
                param0[this.field_t].field_d == 5 &&
                param0[this.field_t].field_b == 0 &&
                this.field_o > 64.0) {
                if (InteractiveWidget.field_x) {
                  if (null == this.field_r) {
                    if (64.0 < this.field_o) {
                      this.field_r = RawPcmStream.createForPlaybackRate(param3[8], 100, 0);
                      var10 = (int)(128.0 - this.field_o);
                      if (var10 < 0) {
                        var10 = 0;
                      }
                      this.field_r.setSamplePosition(var10 * param3[8].field_k / 50);
                      this.field_s = 10;
                      this.field_r.rampScaledVolume(param3[8].field_k / 50, 10);
                      if (InteractiveWidget.field_x) {
                        param1.addChildStream(this.field_r);
                      }
                    }
                  } else {
                    if (160 > this.field_s) {
                      this.field_s = this.field_s + 10;
                      this.field_r.rampScaledVolume(param3[8].field_k / 50, DiskArchiveRequest.field_w * this.field_s / 256);
                    }
                  }
                  var8_int = 1;
                }
                this.field_o = this.field_o - 1.0;
              }
              if (-1 < this.field_t &&
                param0[this.field_t].field_d == 5 &&
                param0[this.field_t].field_b == 1 &&
                this.field_o < 128.0) {
                if (InteractiveWidget.field_x) {
                  if (this.field_g != null) {
                    if (this.field_m < 160) {
                      this.field_m = this.field_m + 10;
                      this.field_g.rampScaledVolume(param3[3].field_k / 50, DiskArchiveRequest.field_w * this.field_m / 256);
                    }
                  } else {
                    if (126.0 > this.field_o) {
                      this.field_g = RawPcmStream.createForPlaybackRate(param3[3], 100, 0);
                      var10 = (int)(-32.0 + this.field_o);
                      if (var10 < 0) {
                        var10 = 0;
                      }
                      this.field_g.setSamplePosition(var10 * param3[3].field_k / 50);
                      this.field_m = 10;
                      this.field_g.rampScaledVolume(param3[3].field_k / 50, 10);
                      if (InteractiveWidget.field_x) {
                        param1.addChildStream(this.field_g);
                      }
                    }
                  }
                  var9 = 1;
                }
                this.field_o = this.field_o + 1.0;
              }
              if (this.field_t > -1 &&
                param0[this.field_t].field_d == 5 &&
                2 == param0[this.field_t].field_b &&
                this.field_d < 50.0) {
                if (InteractiveWidget.field_x &&
                  this.field_d <= 0.0) {
                  param1.playSample(param3[13], 100, 96 * DiskArchiveRequest.field_w / 256);
                }
                this.field_d = this.field_d + 1.0;
                var10 = 0;
                if (this.field_u - this.field_e / 2.0 < 5.0 + param0[this.field_t].field_c &&
                  this.field_e / 2.0 + this.field_u > -5.0 + param0[this.field_t].field_c) {
                  var10 = 1;
                }
                if (var10 != 0) {
                  this.field_l = -1;
                  this.field_q = -(576.0 / this.field_o);
                  if (this.field_i > 0) {
                    if (InteractiveWidget.field_x) {
                      param1.playSample(param3[14], 100, 96 * DiskArchiveRequest.field_w / 256);
                    }
                  } else {
                    if (InteractiveWidget.field_x) {
                      param1.playSample(param3[15], 100, DiskArchiveRequest.field_w * 96 / 256);
                    }
                    this.field_p = 3;
                    this.field_f = 10;
                  }
                }
              }
              if (this.field_t > -1 &&
                -10.0 + this.field_j > param0[this.field_t].field_h) {
                this.field_t = -1;
              }
              if (this.field_t > -1 && (-64.0 + param0[this.field_t].field_c - this.field_e / 2.0 > this.field_u ||
                this.field_u > param0[this.field_t].field_c + 64.0 + this.field_e / 2.0)) {
                this.field_t = -1;
              }
              if (this.field_t > -1 &&
                param0[this.field_t].field_d == 6 && (this.field_u < param0[this.field_t].field_c - (double)param0[this.field_t].field_b - this.field_e / 2.0 ||
                this.field_u > this.field_e / 2.0 + ((double)param0[this.field_t].field_b + param0[this.field_t].field_c))) {
                this.field_t = -1;
              }
              if (this.field_t > -1) {
                this.field_j = param0[this.field_t].field_j;
              }
            }
            if (this.field_u < this.field_e / 2.0) {
              this.field_u = this.field_e / 2.0;
            }
            if (-(this.field_e / 2.0) + 512.0 < this.field_u) {
              this.field_u = 512.0 - this.field_e / 2.0;
            }
            if (25.0 + ((double)WeightedCacheEntry.field_n + this.field_e) > this.field_j) {
              this.field_q = 1.0;
              this.field_l = -1;
              this.field_j = this.field_e + (double)WeightedCacheEntry.field_n + 30.0;
              if (this.field_i > 0) {
                if (InteractiveWidget.field_x) {
                  param1.playSample(param3[14], 100, 96 * DiskArchiveRequest.field_w / 256);
                }
              } else {
                if (InteractiveWidget.field_x) {
                  param1.playSample(param3[15], 100, 96 * DiskArchiveRequest.field_w / 256);
                }
                this.field_p = 3;
                this.field_f = 10;
              }
            }
            if (446.0 < this.field_j) {
              this.field_q = 0.0;
              this.field_l = -1;
              this.field_j = -10.0;
              if (this.field_i <= 0) {
                if (InteractiveWidget.field_x) {
                  param1.playSample(param3[12], 100, DiskArchiveRequest.field_w * 96 / 256);
                }
                this.field_f = 50;
                this.field_p = 1;
              } else {
                if (InteractiveWidget.field_x) {
                  param1.playSample(param3[14], 100, DiskArchiveRequest.field_w * 96 / 256);
                }
                this.field_p = 0;
              }
            }
            if (var9 == 0) {
              this.fadeOutGrowthSound(param3, false);
            }
            if (var8_int == 0) {
              this.fadeOutShrinkSound(param3, (byte) 106);
            }
          }
          if (this.field_p > 0) {
            this.field_c = 0.0;
            this.field_f = this.field_f - 1;
            if (this.field_f <= 0) {
              if (2 != this.field_p) {
                this.field_o = 96.0;
                this.field_d = 0.0;
              }
              this.field_p = 0;
              this.field_f = 0;
            }
          }
          if (this.field_p == 0) {
            this.field_f = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_249_0 = var8;
          stackIn_249_1 = new StringBuilder().append("ud.I(");
          if (param0 == null) {
            stackIn_250_2 = "null";
          } else {
            stackIn_250_2 = "{...}";
          }
          stackIn_252_1 = ((StringBuilder) (Object) stackIn_249_1).append(stackIn_250_2).append(',');
          if (param1 == null) {
            stackIn_253_2 = "null";
          } else {
            stackIn_253_2 = "{...}";
          }
          stackIn_255_1 = ((StringBuilder) (Object) stackIn_252_1).append(stackIn_253_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_256_2 = "null";
          } else {
            stackIn_256_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_249_0), ((StringBuilder) (Object) stackIn_255_1).append(stackIn_256_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    static int xorIntegers(int param0, int param1) {
        return param0 ^ param1;
    }

    final void resetSlime(boolean param0) {
        this.field_c = 0.0;
        this.field_o = 96.0;
        this.field_d = 0.0;
        this.field_j = 128.0;
        this.field_e = 32.0;
        if (!param0) {
          this.field_p = -117;
        }
        this.field_u = 256.0;
        this.field_t = -1;
        this.field_i = 160;
        this.field_n = 3;
        this.field_l = 0;
        this.field_q = 0.0;
        this.field_h = (int)(2.0 * Math.random());
        this.field_p = 0;
        this.field_f = 0;
    }

    final void fadeOutGrowthSound(PcmSample[] param0, boolean param1) {
        if (param1) {
          return;
        }
        try {
          if (this.field_g != null) {
            if (InteractiveWidget.field_x) {
              this.field_g.fadeOutAndUnlink(param0[3].field_k * this.field_m / 1000);
            }
            this.field_g = null;
          }
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ud.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void evaluateDivisionGuard(int param0) {
        int var1 = 28 / ((73 - param0) / 37);
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_b = null;
        if (param0 != 100) {
          field_k = (IntrusiveDeque) null;
        }
    }

    final void fadeOutShrinkSound(PcmSample[] param0, byte param1) {
        try {
          if (param1 != 106) {
            this.updateSlimePhysics((Platform[]) null, (PcmStreamMixer) null, -3, (PcmSample[]) null, -0.052863935081619066, (byte) 41);
          }
          if (this.field_r != null) {
            if (InteractiveWidget.field_x) {
              this.field_r.fadeOutAndUnlink(param0[8].field_k * this.field_s / 1000);
            }
            this.field_r = null;
          }
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ud.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    Slime() {
        this.resetSlime(true);
    }

    final static void rasterizeGouraudTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15) {
        int var17;
        var17 = Bounce.field_N;
        if (param13 < param9) {
          if (param9 < param10) {
            AlternateUsernameLoginCredentials.rasterizeBlendedRgbTriangle(param4, SoftwareRasterizer.field_d, param11, param15, param6, param12, param1, param9, param5, false, param14, param0, param10, param13, param2, param8, param3);
          } else {
            if (param13 >= param10) {
              AlternateUsernameLoginCredentials.rasterizeBlendedRgbTriangle(param6, SoftwareRasterizer.field_d, param1, param14, param8, param3, param2, param13, param12, false, param0, param15, param9, param10, param11, param4, param5);
            } else {
              AlternateUsernameLoginCredentials.rasterizeBlendedRgbTriangle(param8, SoftwareRasterizer.field_d, param2, param14, param6, param3, param1, param10, param5, false, param15, param0, param9, param13, param11, param4, param12);
            }
          }
        } else {
          if (param13 < param10) {
            AlternateUsernameLoginCredentials.rasterizeBlendedRgbTriangle(param6, SoftwareRasterizer.field_d, param1, param15, param4, param12, param11, param13, param3, false, param0, param14, param10, param9, param2, param8, param5);
          } else {
            if (param10 > param9) {
              AlternateUsernameLoginCredentials.rasterizeBlendedRgbTriangle(param8, SoftwareRasterizer.field_d, param2, param0, param4, param5, param11, param10, param3, false, param15, param14, param13, param9, param1, param6, param12);
            } else {
              AlternateUsernameLoginCredentials.rasterizeBlendedRgbTriangle(param4, SoftwareRasterizer.field_d, param11, param0, param8, param5, param2, param9, param12, false, param14, param15, param13, param10, param1, param6, param3);
            }
          }
        }
        if (param7 != 100000) {
          field_k = (IntrusiveDeque) null;
        }
    }

    static {
        field_b = "Open in popup window";
        field_k = new IntrusiveDeque();
    }
}
