/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class Asteroid {
    int field_d;
    static int field_f;
    int field_j;
    int field_a;
    private int field_n;
    int field_c;
    private int field_k;
    private int field_i;
    private boolean field_h;
    int field_b;
    private int field_m;
    private int field_g;
    private int field_e;
    private int field_l;

    final Asteroid advancePlayfieldObject(int param0) {
        boolean stackIn_228_0 = false;
        int stackIn_228_1 = 0;
        int stackIn_229_2 = 0;
        boolean stackIn_252_0 = false;
        int stackIn_252_1 = 0;
        int stackIn_253_2 = 0;
        boolean stackIn_278_0 = false;
        int stackIn_278_1 = 0;
        int stackIn_279_2 = 0;
        boolean stackIn_305_0 = false;
        int stackIn_305_1 = 0;
        int stackIn_306_2 = 0;
        boolean stackIn_335_0 = false;
        int stackIn_335_1 = 0;
        int stackIn_336_2 = 0;
        boolean stackIn_362_0 = false;
        int stackIn_362_1 = 0;
        int stackIn_363_2 = 0;
        int var2;
        Object var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        Asteroid var10;
        Asteroid var11;
        Asteroid var12;
        Asteroid var13;
        Asteroid var14;
        Asteroid var15;
        Asteroid var16;
        Asteroid var17;
        Asteroid var18;
        Asteroid var19;
        Asteroid var20;
        Asteroid var21;
        Asteroid var22;
        Asteroid var23;
        Asteroid var24;
        Asteroid var25;
        Asteroid var26;
        var9 = SolKnight.field_L ? 1 : 0;
        if (param0 <= 2) {
          return (Asteroid) null;
        }
        while (true) {
          this.field_a = this.field_a + this.field_c;
          this.field_b = this.field_b + this.field_d;
          var2 = 32;
          if (this.field_j == 25) {
            var2 = 9;
          }
          if (this.field_j == 26) {
            var2 = 14;
          }
          if (this.field_j == 27) {
            var2 = 27;
          }
          if (this.field_j == 28) {
            var2 = 40;
          }
          if (this.field_j == 29) {
            var2 = 53;
          }
          if (30 == this.field_j) {
            var2 = 70;
          }
          if (this.field_a < -(640 + var2 << 4)) {
            this.recordObjectDestruction((byte) 62);
            this.field_h = true;
            return null;
          }
          if (var2 + 640 << 4 < this.field_a) {
            this.recordObjectDestruction((byte) 62);
            this.field_h = true;
            return null;
          }
          if (this.field_b > var2 + 720 << 4) {
            this.recordObjectDestruction((byte) 62);
            this.field_h = true;
            return null;
          }
          if (-(var2 << 4) > this.field_b &&
            this.field_d < 0) {
            this.recordObjectDestruction((byte) 62);
            this.field_h = true;
            return null;
          }
          if (3 >= this.field_j) {
            this.field_i = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(120, EmailLoginCredentials.field_g, (byte) 49);
            this.field_n = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(120, EmailLoginCredentials.field_g, (byte) 57);
          }
          regionExit1: {
            var4 = this.field_j;
            if (var4 == 0) {
              this.field_g = 4;
              this.field_e = this.field_e + 1;
              if (ClientProtocolPhaseAndLevelState.field_b == 0) {
                if (this.field_e < 50) {
                  this.field_b = this.field_b - this.field_d * (-this.field_e + 50) / 100;
                  this.field_a = this.field_a - this.field_c * (50 - this.field_e) / 100;
                  if (this.field_e % 2 != 0) {
                    this.applyAsteroidCollisionEffects(9, -19, 16);
                    break regionExit1;
                  }
                  ValidationStatusWidget.registerPlayfieldObject((byte) 32, new Asteroid(12, this));
                }
                this.applyAsteroidCollisionEffects(9, -19, 16);
              } else {
                this.applyAsteroidCollisionEffects(9, -19, 8);
              }
            } else {
              if (var4 != 1) {
                if (2 == var4) {
                  this.field_g = 5;
                  this.field_e = this.field_e + 1;
                  if (0 == this.field_e % 10) {
                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, new Asteroid(8, this));
                    if (this.field_e % 2 == 0) {
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, new Asteroid(12, this));
                    }
                  }
                  this.field_g = 32;
                  this.applyAsteroidCollisionEffects(13, -19, 0);
                  this.field_g = 5;
                  if (this.field_j == 13) {
                    if (SectorCacheStore.field_h >= 2) {
                      LoginIdentifier.playScaledSoundEffect(true, 7, 256);
                    } else {
                      LoginIdentifier.playScaledSoundEffect(true, 7, 128);
                    }
                    this.field_j = 0;
                    var10 = new Asteroid(0, this);
                    var10.field_c = this.field_c / 3 + this.field_d / 4;
                    var10.field_d = -(this.field_c / 4) + this.field_d / 3;
                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, var10);
                    var11 = new Asteroid(0, this);
                    var11.field_c = this.field_d / 5 + this.field_c / 2;
                    var11.field_d = -(this.field_c / 5) + this.field_d / 2;
                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, var11);
                    var12 = new Asteroid(0, this);
                    var12.field_c = this.field_c / 3 - this.field_d / 4;
                    var12.field_d = this.field_d / 3 + this.field_c / 4;
                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, var12);
                    var13 = new Asteroid(0, this);
                    var13.field_c = -(this.field_d / 5) + this.field_c / 2;
                    var13.field_d = this.field_c / 5 + this.field_d / 2;
                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, var13);
                    if (SectorCacheStore.field_h == 2) {
                      var14 = new Asteroid(0, this);
                      var14.field_d = this.field_d / 3;
                      var14.field_c = this.field_c / 3;
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var14);
                      var15 = new Asteroid(0, this);
                      var15.field_c = this.field_c / 5 + this.field_d / 2;
                      var15.field_d = -(this.field_c / 2) + this.field_d / 5;
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var15);
                      var16 = new Asteroid(0, this);
                      var16.field_c = this.field_d / 4 + this.field_c / 4;
                      var16.field_d = this.field_d / 4 - this.field_c / 4;
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var16);
                      var17 = new Asteroid(0, this);
                      var17.field_c = -(this.field_d / 2) + this.field_c / 5;
                      var17.field_d = this.field_c / 2 + this.field_d / 5;
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var17);
                      var18 = new Asteroid(0, this);
                      var18.field_c = this.field_c / 4 - this.field_d / 4;
                      var18.field_d = this.field_d / 4 + this.field_c / 4;
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var18);
                    }
                    this.field_c = 2 * this.field_c / 3;
                    this.field_d = 2 * this.field_d / 3;
                  }
                } else {
                  if (var4 == 3) {
                    this.field_e = this.field_e + 1;
                    this.field_g = 6;
                    if (0 == this.field_e % 4) {
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, new Asteroid(8, this));
                    }
                    if (this.field_e % 2 == 0) {
                      var4 = 15 & this.field_e >> 1;
                      if (var4 > 8) {
                        var4 = -var4 + 16;
                      }
                      var19 = new Asteroid(12, this);
                      var4 -= 4;
                      var19.field_a = var19.field_a - this.field_d * var4 / 4;
                      var19.field_b = var19.field_b + var4 * this.field_c / 4;
                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var19);
                    }
                    if (SectorCacheStore.field_h < 2) {
                      this.applyAsteroidCollisionEffects(10, -19, 16);
                    }
                    if (SectorCacheStore.field_h == 2) {
                      this.applyAsteroidCollisionEffects(11, -19, 16);
                    }
                    if (10 == this.field_j) {
                      this.field_g = 128;
                      this.applyAsteroidCollisionEffects(10, -19, 50);
                    }
                    if (this.field_j == 11) {
                      this.field_g = 192;
                      this.applyAsteroidCollisionEffects(11, -19, 75);
                    }
                  } else {
                    if (var4 == 4) {
                      this.field_g = 4;
                      this.applyAsteroidCollisionEffects(12, -19, 8);
                    } else {
                      if (5 == var4) {
                        this.field_g = 4;
                        var3 = null;
                        if (SectorCacheStore.field_h == 0 ||
                          SectorCacheStore.field_h == 1 &&
                          10 < this.field_e ||
                          2 == SectorCacheStore.field_h &&
                          this.field_e > 20) {
                          var3 = new Asteroid(14, this);
                        }
                        if (SectorCacheStore.field_h == 1 ||
                          SectorCacheStore.field_h == 2 &&
                          this.field_e > 10) {
                          var3 = new Asteroid(15, this);
                        }
                        if (2 == SectorCacheStore.field_h) {
                          var3 = new Asteroid(16, this);
                        }
                        ((Asteroid) (var3)).field_d = this.field_d;
                        ((Asteroid) (var3)).field_c = this.field_c;
                        ValidationStatusWidget.registerPlayfieldObject((byte) 32, (Asteroid) (var3));
                        if (SectorCacheStore.field_h == 0) {
                          this.applyAsteroidCollisionEffects(13, -19, 1);
                        }
                        if (1 == SectorCacheStore.field_h) {
                          this.applyAsteroidCollisionEffects(13, -19, 1);
                        }
                        if (SectorCacheStore.field_h == 2) {
                          this.applyAsteroidCollisionEffects(13, -19, 1);
                        }
                        if (this.field_j == 13 &&
                          this.field_e < 10 + 10 * SectorCacheStore.field_h) {
                          this.field_e = this.field_e + 1;
                          var20 = new Asteroid(13, this);
                          ValidationStatusWidget.registerPlayfieldObject((byte) 32, var20);
                          this.field_j = 5;
                        }
                      } else {
                        if (6 == var4) {
                          this.field_e = this.field_e + 1;
                          this.field_g = 6;
                          var4 = 320 + (-ArchiveSource.field_c + (this.field_a >> 4));
                          var5 = (this.field_b >> 4) - SingleChildWidgetContainer.field_E;
                          var6 = -var4 + PacketBuffer.field_j;
                          var7 = BufferedSocket.field_m - var5;
                          if (ClientException.field_b >= 0) {
                            var6 = -var4 + (ArchiveRequest.field_o >> 4) - ArchiveSource.field_c + 320;
                            var7 = -var5 + ((AccountServiceResult.field_e >> 4) - SingleChildWidgetContainer.field_E);
                          }
                          var8 = (int)Math.sqrt((double)(var7 * var7 + var6 * var6));
                          if (var8 > 8) {
                            this.field_c = this.field_c + (-this.field_e + 500) * 8 * var6 / (500 * var8);
                            this.field_d = this.field_d + 8 * var7 * (500 - this.field_e) / (var8 * 500);
                            var8 = (int)Math.sqrt((double)(this.field_d * this.field_d + this.field_c * this.field_c));
                            if (var8 > 255) {
                              this.field_d = 255 * this.field_d / var8;
                              this.field_c = 255 * this.field_c / var8;
                            }
                          }
                          if (SectorCacheStore.field_h < 2) {
                            this.applyAsteroidCollisionEffects(17, -19, 15);
                          } else {
                            this.applyAsteroidCollisionEffects(17, -19, 0);
                            if (this.field_j == 17) {
                              this.field_g = 64;
                              this.applyAsteroidCollisionEffects(18, -19, 30);
                            }
                          }
                        } else {
                          if (var4 != 7) {
                            if (var4 == 8) {
                              this.field_e = this.field_e + 4;
                              if (this.field_e > 64) {
                                return null;
                              }
                            } else {
                              if (var4 == 9) {
                                this.field_e = this.field_e + 1;
                                if (this.field_e > 64) {
                                  return null;
                                }
                              } else {
                                if (var4 == 10) {
                                  if (!FrameHistoryAndPlayfieldResources.field_e ||
                                    MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                    this.field_e = this.field_e + 3;
                                  }
                                  this.field_e = this.field_e + 1;
                                  if (this.field_e > 85) {
                                    return null;
                                  }
                                } else {
                                  if (var4 == 11) {
                                    if (!FrameHistoryAndPlayfieldResources.field_e ||
                                      MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                      this.field_e = this.field_e + 3;
                                    }
                                    this.field_e = this.field_e + 1;
                                    if (128 < this.field_e) {
                                      return null;
                                    }
                                  } else {
                                    if (var4 != 12 &&
                                      var4 != 13 &&
                                      17 != var4) {
                                      if (14 != var4 &&
                                        15 != var4 &&
                                        var4 != 16) {
                                        if (18 == var4) {
                                          this.field_e = this.field_e + 1;
                                          if (this.field_e <= 32) {
                                            break regionExit1;
                                          }
                                          return null;
                                        }
                                        if (19 == var4) {
                                          this.field_b = this.field_b - this.field_d;
                                          this.field_a = this.field_a - this.field_c;
                                          this.field_e = this.field_e + 1;
                                          if (this.field_e <= 1) {
                                            break regionExit1;
                                          }
                                          return null;
                                        }
                                        if (25 == var4) {
                                          this.field_l = this.field_l + 50;
                                          if (150 < this.field_l) {
                                            this.field_l = this.field_l - 150;
                                            this.field_m = this.field_m + 1;
                                          }
                                          this.field_g = 8;
                                          if (this.field_m >= 36) {
                                            this.field_m = this.field_m - 36;
                                          }
                                          if (!FrameHistoryAndPlayfieldResources.field_e ||
                                            MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                            var4 = this.field_a >> 4;
                                            var5 = SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] + ((this.field_b >> 4) - 720);
                                            var6 = (int)Math.sqrt((double)(var5 * var5 + var4 * var4));
                                            if (var6 < this.field_g + MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b]) {
                                              if (!FrameHistoryAndPlayfieldResources.field_e) {
                                                LoginIdentifier.playScaledSoundEffect(true, 12, 256);
                                              }
                                              FrameHistoryAndPlayfieldResources.field_e = true;
                                              this.field_e = 5;
                                            }
                                            if (this.field_m % 8 == 0 &&
                                              this.field_l < 100) {
                                              stackIn_228_0 = true;
                                              stackIn_228_1 = 21;
                                              if (var6 >= 32) {
                                                stackIn_229_2 = 8192 / var6;
                                              } else {
                                                stackIn_229_2 = 256;
                                              }
                                              LoginIdentifier.playScaledSoundEffect(stackIn_228_0, stackIn_228_1, stackIn_229_2);
                                            }
                                          }
                                          if (0 < this.field_k) {
                                            this.field_k = this.field_k - 1;
                                          }
                                          if (!(this.field_e <= 4)) {
                                            RichTextLayout.field_p = RichTextLayout.field_p + 1;
                                            LoginIdentifier.playScaledSoundEffect(true, 30, 256);
                                            AchievementArchiveAndSessionState.field_a = AchievementArchiveAndSessionState.field_a + RichTextLayout.field_p * 1;
                                            FinalScoreAndPlayfieldState.field_k = FinalScoreAndPlayfieldState.field_k + 1;
                                            NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + (ClientRequestAndFrameState.field_h >>> 17);
                                            this.field_c = 0;
                                            this.field_j = this.field_j - 5;
                                            ComboAndFullscreenStatusState.field_j = RichTextLayout.field_p;
                                            SectorCacheStore.field_i = SectorCacheStore.field_i + 1;
                                            ProxyAuthenticationRequiredException.field_a = 256;
                                            this.field_d = 0;
                                            this.field_e = 0;
                                          }
                                        } else {
                                          if (var4 == 26) {
                                            this.field_l = this.field_l + 40;
                                            if (this.field_l > 150) {
                                              this.field_l = this.field_l - 150;
                                              this.field_m = this.field_m + 1;
                                            }
                                            this.field_g = 12;
                                            if (this.field_m >= 36) {
                                              this.field_m = this.field_m - 36;
                                            }
                                            if (!FrameHistoryAndPlayfieldResources.field_e ||
                                              MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                              var4 = this.field_a >> 4;
                                              var5 = -720 + ((this.field_b >> 4) + SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b]);
                                              var6 = (int)Math.sqrt((double)(var5 * var5 + var4 * var4));
                                              if (this.field_g + MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b] > var6) {
                                                if (!FrameHistoryAndPlayfieldResources.field_e) {
                                                  LoginIdentifier.playScaledSoundEffect(true, 12, 256);
                                                }
                                                this.field_e = 13;
                                                FrameHistoryAndPlayfieldResources.field_e = true;
                                              }
                                              if (this.field_m % 8 == 0 &&
                                                this.field_l < 80) {
                                                stackIn_252_0 = true;
                                                stackIn_252_1 = 22;
                                                if (var6 >= 32) {
                                                  stackIn_253_2 = 8192 / var6;
                                                } else {
                                                  stackIn_253_2 = 256;
                                                }
                                                LoginIdentifier.playScaledSoundEffect(stackIn_252_0, stackIn_252_1, stackIn_253_2);
                                              }
                                            }
                                            if (this.field_k > 0) {
                                              this.field_k = this.field_k - 1;
                                            }
                                            if (!(this.field_e <= 12)) {
                                              RichTextLayout.field_p = RichTextLayout.field_p + 1;
                                              for (var4 = 0; var4 < 8; var4++) {
                                                var22 = new Asteroid(31, this);
                                                ValidationStatusWidget.registerPlayfieldObject((byte) 32, var22);
                                              }
                                              LoginIdentifier.playScaledSoundEffect(true, 29, 256);
                                              this.field_j = this.field_j - 5;
                                              this.field_c = 0;
                                              AchievementArchiveAndSessionState.field_a = AchievementArchiveAndSessionState.field_a + RichTextLayout.field_p * 2;
                                              ComboAndFullscreenStatusState.field_j = RichTextLayout.field_p;
                                              ProxyAuthenticationRequiredException.field_a = 256;
                                              FinalScoreAndPlayfieldState.field_k = FinalScoreAndPlayfieldState.field_k + 2;
                                              SectorCacheStore.field_i = SectorCacheStore.field_i + 2;
                                              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + ((ClientRequestAndFrameState.field_h & -125932) >>> 16);
                                              this.field_e = 0;
                                              this.field_d = 0;
                                            }
                                          } else {
                                            if (var4 == 27) {
                                              this.field_l = this.field_l + 30;
                                              if (this.field_l > 150) {
                                                this.field_m = this.field_m + 1;
                                                this.field_l = this.field_l - 150;
                                              }
                                              this.field_g = 24;
                                              if (36 <= this.field_m) {
                                                this.field_m = this.field_m - 36;
                                              }
                                              if (!FrameHistoryAndPlayfieldResources.field_e ||
                                                MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                                var4 = this.field_a >> 4;
                                                var5 = -720 + (this.field_b >> 4) + SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b];
                                                var6 = (int)Math.sqrt((double)(var4 * var4 + var5 * var5));
                                                if (var6 < MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b] + this.field_g) {
                                                  if (!FrameHistoryAndPlayfieldResources.field_e) {
                                                    LoginIdentifier.playScaledSoundEffect(true, 12, 256);
                                                  }
                                                  this.field_e = 37;
                                                  FrameHistoryAndPlayfieldResources.field_e = true;
                                                }
                                                if (this.field_m % 8 == 0 &&
                                                  this.field_l < 60) {
                                                  stackIn_278_0 = true;
                                                  stackIn_278_1 = 23;
                                                  if (var6 >= 32) {
                                                    stackIn_279_2 = 8192 / var6;
                                                  } else {
                                                    stackIn_279_2 = 256;
                                                  }
                                                  LoginIdentifier.playScaledSoundEffect(stackIn_278_0, stackIn_278_1, stackIn_279_2);
                                                }
                                              }
                                              if (this.field_k > 0) {
                                                this.field_k = this.field_k - 1;
                                              }
                                              if (!(this.field_e <= 36)) {
                                                RichTextLayout.field_p = RichTextLayout.field_p + 1;
                                                for (var4 = 0; var4 < 12; var4++) {
                                                  var23 = new Asteroid(31, this);
                                                  ValidationStatusWidget.registerPlayfieldObject((byte) 32, var23);
                                                }
                                                LoginIdentifier.playScaledSoundEffect(true, 28, 256);
                                                this.field_d = 0;
                                                NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + 3 * (ClientRequestAndFrameState.field_h >>> 17);
                                                FinalScoreAndPlayfieldState.field_k = FinalScoreAndPlayfieldState.field_k + 3;
                                                ComboAndFullscreenStatusState.field_j = RichTextLayout.field_p;
                                                SectorCacheStore.field_i = SectorCacheStore.field_i + 3;
                                                this.field_c = 0;
                                                this.field_e = 0;
                                                this.field_j = this.field_j - 5;
                                                AchievementArchiveAndSessionState.field_a = AchievementArchiveAndSessionState.field_a + 3 * RichTextLayout.field_p;
                                                ProxyAuthenticationRequiredException.field_a = 256;
                                              }
                                            } else {
                                              if (var4 == 28) {
                                                this.field_l = this.field_l + 20;
                                                if (this.field_l > 150) {
                                                  this.field_l = this.field_l - 150;
                                                  this.field_m = this.field_m + 1;
                                                }
                                                if (this.field_m >= 36) {
                                                  this.field_m = this.field_m - 36;
                                                }
                                                this.field_g = 32;
                                                if (!FrameHistoryAndPlayfieldResources.field_e ||
                                                  MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                                  var4 = this.field_a >> 4;
                                                  var5 = SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] + ((this.field_b >> 4) - 720);
                                                  var6 = (int)Math.sqrt((double)(var4 * var4 + var5 * var5));
                                                  if (var6 < MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b] + this.field_g) {
                                                    if (!FrameHistoryAndPlayfieldResources.field_e) {
                                                      LoginIdentifier.playScaledSoundEffect(true, 12, 256);
                                                    }
                                                    FrameHistoryAndPlayfieldResources.field_e = true;
                                                    this.field_e = 73;
                                                  }
                                                  if (0 == this.field_m % 8 &&
                                                    this.field_l < 40) {
                                                    stackIn_305_0 = true;
                                                    stackIn_305_1 = 24;
                                                    if (var6 >= 32) {
                                                      stackIn_306_2 = 8192 / var6;
                                                    } else {
                                                      stackIn_306_2 = 256;
                                                    }
                                                    LoginIdentifier.playScaledSoundEffect(stackIn_305_0, stackIn_305_1, stackIn_306_2);
                                                  }
                                                }
                                                if (this.field_k > 0) {
                                                  this.field_k = this.field_k - 1;
                                                }
                                                if (!(this.field_e <= 72)) {
                                                  RichTextLayout.field_p = RichTextLayout.field_p + 1;
                                                  for (var4 = 0; 16 > var4; var4++) {
                                                    var24 = new Asteroid(31, this);
                                                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, var24);
                                                  }
                                                  LoginIdentifier.playScaledSoundEffect(true, 27, 256);
                                                  this.field_e = 0;
                                                  ComboAndFullscreenStatusState.field_j = RichTextLayout.field_p;
                                                  AchievementArchiveAndSessionState.field_a = AchievementArchiveAndSessionState.field_a + RichTextLayout.field_p * 4;
                                                  FinalScoreAndPlayfieldState.field_k = FinalScoreAndPlayfieldState.field_k + 4;
                                                  ProxyAuthenticationRequiredException.field_a = 256;
                                                  SectorCacheStore.field_i = SectorCacheStore.field_i + 4;
                                                  NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + ((-111141 & ClientRequestAndFrameState.field_h) >>> 15);
                                                  this.field_c = 0;
                                                  this.field_d = 0;
                                                  this.field_j = this.field_j - 5;
                                                }
                                              } else {
                                                if (var4 == 29) {
                                                  this.field_l = this.field_l + 10;
                                                  if (150 < this.field_l) {
                                                    this.field_l = this.field_l - 150;
                                                    this.field_m = this.field_m + 1;
                                                  }
                                                  if (this.field_m >= 36) {
                                                    this.field_m = this.field_m - 36;
                                                  }
                                                  this.field_g = 48;
                                                  if (!FrameHistoryAndPlayfieldResources.field_e ||
                                                    -1 != MenuSelectionAndLevelParameters.currentScreenIndex) {
                                                    var4 = this.field_a >> 4;
                                                    var5 = (this.field_b >> 4) - 720 + SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b];
                                                    var6 = (int)Math.sqrt((double)(var5 * var5 + var4 * var4));
                                                    if (MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b] + this.field_g > var6) {
                                                      if (!FrameHistoryAndPlayfieldResources.field_e) {
                                                        LoginIdentifier.playScaledSoundEffect(true, 12, 256);
                                                      }
                                                      this.field_e = 129;
                                                      FrameHistoryAndPlayfieldResources.field_e = true;
                                                    }
                                                    if (this.field_m % 8 == 0 &&
                                                      20 > this.field_l) {
                                                      stackIn_335_0 = true;
                                                      stackIn_335_1 = 25;
                                                      if (var6 < 32) {
                                                        stackIn_336_2 = 256;
                                                      } else {
                                                        stackIn_336_2 = 8192 / var6;
                                                      }
                                                      LoginIdentifier.playScaledSoundEffect(stackIn_335_0, stackIn_335_1, stackIn_336_2);
                                                    }
                                                  }
                                                  if (this.field_k > 0) {
                                                    this.field_k = this.field_k - 1;
                                                  }
                                                  if (!(this.field_e <= 128)) {
                                                    RichTextLayout.field_p = RichTextLayout.field_p + 1;
                                                    for (var4 = 0; 32 > var4; var4++) {
                                                      var25 = new Asteroid(31, this);
                                                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var25);
                                                    }
                                                    LoginIdentifier.playScaledSoundEffect(true, 26, 256);
                                                    AchievementArchiveAndSessionState.field_a = AchievementArchiveAndSessionState.field_a + 5 * RichTextLayout.field_p;
                                                    ProxyAuthenticationRequiredException.field_a = 256;
                                                    this.field_c = 0;
                                                    SectorCacheStore.field_i = SectorCacheStore.field_i + 5;
                                                    this.field_j = this.field_j - 5;
                                                    NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + (ClientRequestAndFrameState.field_h >>> 17) * 5;
                                                    this.field_e = 0;
                                                    ComboAndFullscreenStatusState.field_j = RichTextLayout.field_p;
                                                    this.field_d = 0;
                                                    FinalScoreAndPlayfieldState.field_k = FinalScoreAndPlayfieldState.field_k + 5;
                                                  }
                                                } else {
                                                  if (30 != var4) {
                                                    if (20 != var4 &&
                                                      21 != var4 &&
                                                      var4 != 22 &&
                                                      23 != var4 &&
                                                      24 != var4) {
                                                      if (var4 != 31) {
                                                        break regionExit1;
                                                      }
                                                      this.field_e = this.field_e + 2;
                                                      if (256 >= this.field_e) {
                                                        break regionExit1;
                                                      }
                                                      this.field_h = true;
                                                      return null;
                                                    }
                                                    this.field_e = this.field_e + 1;
                                                    if (this.field_g >= this.field_e) {
                                                      break regionExit1;
                                                    }
                                                    this.field_h = true;
                                                    return null;
                                                  }
                                                  this.field_l = this.field_l + 10;
                                                  if (this.field_l > 150) {
                                                    this.field_l = this.field_l - 150;
                                                    this.field_m = this.field_m + 1;
                                                  }
                                                  if (36 <= this.field_m) {
                                                    this.field_m = this.field_m - 36;
                                                  }
                                                  this.field_g = 64;
                                                  if (!FrameHistoryAndPlayfieldResources.field_e ||
                                                    MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                                    var4 = this.field_a >> 4;
                                                    var5 = (this.field_b >> 4) - (720 - SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b]);
                                                    var6 = (int)Math.sqrt((double)(var4 * var4 + var5 * var5));
                                                    if (MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b] + this.field_g > var6) {
                                                      if (!FrameHistoryAndPlayfieldResources.field_e) {
                                                        LoginIdentifier.playScaledSoundEffect(true, 12, 256);
                                                      }
                                                      this.field_e = 513;
                                                      FrameHistoryAndPlayfieldResources.field_e = true;
                                                    }
                                                    if (this.field_m % 8 == 0 &&
                                                      this.field_l < 20) {
                                                      stackIn_362_0 = true;
                                                      stackIn_362_1 = 25;
                                                      if (var6 >= 32) {
                                                        stackIn_363_2 = 8192 / var6;
                                                      } else {
                                                        stackIn_363_2 = 256;
                                                      }
                                                      LoginIdentifier.playScaledSoundEffect(stackIn_362_0, stackIn_362_1, stackIn_363_2);
                                                    }
                                                  }
                                                  if (0 < this.field_k) {
                                                    this.field_k = this.field_k - 1;
                                                  }
                                                  if (!(this.field_e <= 256)) {
                                                    RichTextLayout.field_p = RichTextLayout.field_p + 1;
                                                    for (var4 = 0; var4 < 32; var4++) {
                                                      var26 = new Asteroid(31, this);
                                                      ValidationStatusWidget.registerPlayfieldObject((byte) 32, var26);
                                                    }
                                                    LoginIdentifier.playScaledSoundEffect(true, 26, 256);
                                                    NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + 6 * (ClientRequestAndFrameState.field_h >>> 17);
                                                    this.field_j = this.field_j - 6;
                                                    this.field_c = 0;
                                                    ProxyAuthenticationRequiredException.field_a = 256;
                                                    ComboAndFullscreenStatusState.field_j = RichTextLayout.field_p;
                                                    FinalScoreAndPlayfieldState.field_k = FinalScoreAndPlayfieldState.field_k + 6;
                                                    this.field_e = 0;
                                                    this.field_d = 0;
                                                    SectorCacheStore.field_i = SectorCacheStore.field_i + 6;
                                                    AchievementArchiveAndSessionState.field_a = AchievementArchiveAndSessionState.field_a + 6 * RichTextLayout.field_p;
                                                  }
                                                }
                                              }
                                            }
                                          }
                                        }
                                        break regionExit1;
                                      }
                                      this.field_e = this.field_e + 1;
                                      this.field_a = this.field_a - this.field_c;
                                      this.field_b = this.field_b - this.field_d;
                                      if (this.field_e <= 2) {
                                        break regionExit1;
                                      }
                                      return null;
                                    }
                                    this.field_e = this.field_e + 1;
                                    if (this.field_e > 16) {
                                      return null;
                                    }
                                  }
                                }
                              }
                            }
                          } else {
                            this.field_g = 8;
                            if (SectorCacheStore.field_h == 1) {
                              this.field_g = 16;
                            }
                            if (SectorCacheStore.field_h == 2) {
                              this.field_g = 32;
                            }
                            var21 = new Asteroid(19, this);
                            var21.field_d = this.field_d;
                            var21.field_g = this.field_g;
                            var21.field_c = this.field_c;
                            ValidationStatusWidget.registerPlayfieldObject((byte) 32, var21);
                            this.applyAsteroidCollisionEffects(10, -19, 0);
                            if (this.field_j == 10) {
                              var4 = this.field_g;
                              if (SectorCacheStore.field_h == 0) {
                                var4 = 5;
                              }
                              this.field_g = 64;
                              this.applyAsteroidCollisionEffects(10, -19, var4);
                            }
                          }
                        }
                      }
                    }
                  }
                }
              } else {
                this.field_g = 4;
                this.field_e = this.field_e + 1;
                if (this.field_e % 10 == 0 ||
                  (100 > this.field_e &&
                  SectorCacheStore.field_h == 0 &&
                  this.field_e % 3 == 0 ||
                  this.field_e < 100 &&
                  SectorCacheStore.field_h == 1 &&
                  0 == this.field_e % 4) ||
                  this.field_e < 100 &&
                  SectorCacheStore.field_h == 2 &&
                  this.field_e % 5 == 0) {
                  if (this.field_e < 100) {
                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, new Asteroid(8, this));
                  }
                  if (this.field_e < 100) {
                    ValidationStatusWidget.registerPlayfieldObject((byte) 32, new Asteroid(12, this));
                  }
                }
                if (this.field_e < 100) {
                  var4 = (this.field_a >> 4) - ArchiveSource.field_c + 320;
                  var5 = (this.field_b >> 4) - SingleChildWidgetContainer.field_E;
                  var6 = -var4 + PacketBuffer.field_j;
                  var7 = -var5 + BufferedSocket.field_m;
                  if (ClientException.field_b >= 0) {
                    var7 = -SingleChildWidgetContainer.field_E + (AccountServiceResult.field_e >> 4) - var5;
                    var6 = -var4 + 320 + (-ArchiveSource.field_c + (ArchiveRequest.field_o >> 4));
                  }
                  var8 = (int)Math.sqrt((double)(var7 * var7 + var6 * var6));
                  if (var8 > 8) {
                    this.field_c = this.field_c + var6 * 8 / var8;
                    this.field_d = this.field_d + 8 * var7 / var8;
                    var8 = (int)Math.sqrt((double)(this.field_c * this.field_c + this.field_d * this.field_d));
                    if (var8 <= 128) {
                      this.applyAsteroidCollisionEffects(9, -19, 42);
                      break regionExit1;
                    }
                    this.field_d = 128 * this.field_d / var8;
                    this.field_c = this.field_c * 128 / var8;
                  }
                  this.applyAsteroidCollisionEffects(9, -19, 42);
                } else {
                  this.applyAsteroidCollisionEffects(9, -19, 42);
                }
              }
            }
          }
          if (this.field_j == 5) {
            continue;
          }
          if (7 == this.field_j) {
            continue;
          }
          break;
        }
        return this;
    }

    final static void advanceStartupLogoTick(int param0) {
        if (BufferedSocket.field_h != -TextFieldValidator.field_i + 0 &&
          BufferedSocket.field_h != 250 - TextFieldValidator.field_i) {
        }
        BufferedSocket.field_h = BufferedSocket.field_h + 1;
        if (param0 != -27347) {
          Asteroid.hasAppletStartupMarker(78);
        }
    }

    final static boolean hasAppletStartupMarker(int param0) {
        if (param0 != -1) {
          return false;
        }
        return ProgressDialog.isAppletStartupMarkerSet(ContactListEntry.getActiveApplet(-45), 6669);
    }

    private final void applyAsteroidCollisionEffects(int param0, int param1, int param2) {
        int var8 = 0;
        int var5;
        int var6;
        int var7;
        int var9;
        int var11;
        Asteroid var12;
        Asteroid var13;
        Asteroid var14;
        Asteroid var15;
        Asteroid var16;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var11 = SolKnight.field_L ? 1 : 0;
        if (param1 != -19) {
          field_f = -7;
        }
        for (var8 = 0; var8 < ModalDialog.field_G.length; var8++) {
          if (null != ModalDialog.field_G[var8]) {
            var12 = ModalDialog.field_G[var8];
            if (0 < var12.field_g &&
              !var12.field_h &&
              var12.field_j >= 25 &&
              var12.field_j <= 30) {
              var5 = var12.field_a - this.field_a >> 4;
              var6 = -this.field_b + var12.field_b >> 4;
              var7 = (int)Math.sqrt((double)(var5 * var5 + var6 * var6));
              if (this.field_g + var12.field_g >= var7) {
                if (var7 > 0) {
                  var12.field_d = var12.field_d + param2 * var6 * 6400 / (var12.field_g * (var7 * var12.field_g * var12.field_g));
                  var12.field_c = var12.field_c + 6400 * (var5 * param2) / (var12.field_g * (var7 * var12.field_g * var12.field_g));
                }
                if (this.field_j != param0) {
                  if (9 == param0) {
                    LoginIdentifier.playScaledSoundEffect(true, 4, 256);
                  }
                  if (param0 == 12) {
                    LoginIdentifier.playScaledSoundEffect(true, 31, 256);
                  }
                  if (17 == param0) {
                    LoginIdentifier.playScaledSoundEffect(true, 32, 256);
                  }
                  if (18 == param0) {
                    LoginIdentifier.playScaledSoundEffect(true, 33, 256);
                  }
                  if (param0 == 13) {
                    LoginIdentifier.playScaledSoundEffect(true, 16, 256 * (SectorCacheStore.field_h + 1) / 3);
                  }
                  if (param0 == 10 ||
                    param0 == 11) {
                    if (this.field_j != 3) {
                      LoginIdentifier.playScaledSoundEffect(true, 4, 256);
                    } else {
                      if (11 != param0) {
                        LoginIdentifier.playScaledSoundEffect(true, 9, 256);
                      } else {
                        LoginIdentifier.playScaledSoundEffect(true, 34, 256);
                      }
                    }
                  }
                  this.field_j = param0;
                  if (param0 != 13) {
                    if (9 == this.field_j) {
                      for (var9 = 0; var9 < 2; var9++) {
                        var13 = new Asteroid(31, this);
                        ValidationStatusWidget.registerPlayfieldObject((byte) 32, var13);
                        var13.field_c = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) 59) - 16;
                        var13.field_d = -16 + DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) 84);
                      }
                    }
                    if (this.field_j == 12) {
                      for (var9Lifetime1 = 0; var9Lifetime1 < 1; var9Lifetime1++) {
                        var14 = new Asteroid(31, this);
                        ValidationStatusWidget.registerPlayfieldObject((byte) 32, var14);
                        var14.field_c = -16 + DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) 65);
                        var14.field_d = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) 123) - 16;
                      }
                    }
                    if (this.field_j == 17) {
                      for (var9Lifetime2 = 0; var9Lifetime2 < 2; var9Lifetime2++) {
                        var15 = new Asteroid(31, this);
                        ValidationStatusWidget.registerPlayfieldObject((byte) 32, var15);
                        var15.field_c = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) 74) - 16;
                        var15.field_d = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) 79) - 16;
                      }
                    }
                    if (this.field_j == 18) {
                      for (var9Lifetime3 = 0; 4 > var9Lifetime3; var9Lifetime3++) {
                        var16 = new Asteroid(31, this);
                        ValidationStatusWidget.registerPlayfieldObject((byte) 32, var16);
                        var16.field_c = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) 111) - 16;
                        var16.field_d = -16 + DialogTextMetricsAndLoginReply.nextBoundedRandomInt(32, EmailLoginCredentials.field_g, (byte) -127);
                      }
                    }
                    this.field_d = 0;
                    this.field_c = 0;
                    this.field_e = 0;
                  }
                }
                if (param2 > 0) {
                  var12.field_k = 50;
                }
                var12.field_e = var12.field_e + param2;
                ContactListEntry.field_hb = 0;
                if (param0 != 10 &&
                  param0 != 11 &&
                  param0 != 18) {
                  return;
                }
              }
            }
          }
        }
    }

    final void drawPlayfieldObject(byte param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        var11 = SolKnight.field_L ? 1 : 0;
        var4 = (this.field_a >> 4) + (-ArchiveSource.field_c + 320);
        var5 = -SingleChildWidgetContainer.field_E + (this.field_b >> 4);
        if (param0 <= 69) {
          this.recordObjectDestruction((byte) 84);
        }
        var8 = 0;
        var9 = 0;
        var10 = this.field_j;
        if (var10 == 0) {
          var6 = (int)(128.0 * Math.atan2((double)(-this.field_c), (double)(-this.field_d)) / 3.141592653589793);
          if ((this.field_d | this.field_c) != 0) {
            var10 = (int)Math.sqrt((double)(this.field_d * this.field_d + this.field_c * this.field_c));
            var8 = this.field_c * 12 / var10;
            var9 = this.field_d * 12 / var10;
          }
          if (ClientProtocolPhaseAndLevelState.field_b != 0) {
            AccountReplyAndRasterState.field_c[2].drawRotatedScaled(64, var5, 110, var6, var4);
            SoftwareRasterizer.fillCircleAlpha(-var8 + var4, -var9 + var5, this.field_i / 40 + 1, 16776960, 128);
            SoftwareRasterizer.fillCircle(-var8 + var4, -var9 + var5, 1 + this.field_n / 60, 16777215);
          } else {
            AccountReplyAndRasterState.field_c[0].drawRotatedScaled(128, var5, 125, var6, var4);
            SoftwareRasterizer.fillCircleAlpha(var4 - var8, -var9 + var5, 1 + this.field_i / 30, 16776960, 128);
            SoftwareRasterizer.fillCircle(var4 - var8, var5 - var9, this.field_n / 40 + 1, 16777215);
          }
        } else {
          if (1 != var10) {
            if (2 != var10) {
              if (var10 != 3) {
                if (var10 != 4) {
                  if (var10 != 5) {
                    if (var10 == 6) {
                      SoftwareRasterizer.fillCircle(var4, var5, 4, 65280);
                      SoftwareRasterizer.fillCircle(var4 - this.field_c / 32, -(this.field_d / 32) + var5, 3, 65280);
                      SoftwareRasterizer.fillCircle(-(this.field_c / 16) + var4, var5 - this.field_d / 16, 2, 65280);
                      SoftwareRasterizer.fillCircle(var4, var5, 3, 16776960);
                      SoftwareRasterizer.fillCircle(var4, var5, 2, 16777215);
                    } else {
                      if (var10 != 7) {
                        if (var10 != 8) {
                          if (var10 != 9) {
                            switch (var10) {
                              case 10:
                                var7 = 256 * this.field_e / 256;
                                if (16 > var7) {
                                  NameSuggestionsPanel.field_F[var7].drawScaledAdditive(var4 - 4 * this.field_e, var5 - 4 * this.field_e, 8 * this.field_e, 8 * this.field_e, 256 - this.field_e * 16);
                                }
                                var7 = 2 + this.field_e * 42 / 256;
                                if (var7 >= 16) {
                                  break;
                                }
                                if (4 > var7) {
                                  var7 = 0;
                                } else {
                                  var7 = var7 - 4;
                                }
                                NameSuggestionsPanel.field_F[var7].drawScaledAdditive(var4 - (-this.field_e + 128), -128 - (-this.field_e - var5), 2 * -this.field_e + 256, 256 + 2 * -this.field_e, -(this.field_e * 3) + 256);
                                break;
                              case 12:
                                var7 = 256 * this.field_e / 256;
                                if (var7 >= 16) {
                                  break;
                                }
                                IterableNodeHashTable.field_g[var7].drawScaledAdditive(var4 - 8, -8 + var5, 16, 16, -(16 * this.field_e) + 256);
                                break;
                              case 13:
                                var7 = 256 * this.field_e / 256;
                                if (var7 >= 16) {
                                  break;
                                }
                                IterableNodeHashTable.field_g[var7].drawScaledAdditive(var4 - 16, -16 + var5, 32, 32, 256 - this.field_e * 16);
                                break;
                              case 14:
                                SoftwareRasterizer.drawLine(-(this.field_c / 16) + var4, var5 - this.field_d / 16, var4, var5, 16711680);
                                break;
                              case 15:
                                SoftwareRasterizer.drawLine(1 + var4 - this.field_c / 16, var5 - this.field_d / 16, 1 + var4, var5, 16711680);
                                SoftwareRasterizer.drawLine(-(this.field_c / 16) + var4 - 1, -(this.field_d / 16) + var5, var4 - 1, var5, 16711680);
                                SoftwareRasterizer.drawLine(var4 - this.field_c / 16, 1 + var5 - this.field_d / 16, var4, 1 + var5, 16711680);
                                SoftwareRasterizer.drawLine(-(this.field_c / 16) + var4, -1 - this.field_d / 16 + var5, var4, -1 + var5, 16711680);
                                SoftwareRasterizer.drawLine(-(this.field_c / 16) + var4, var5 - this.field_d / 16, var4, var5, 16776960);
                                break;
                              case 16:
                                SoftwareRasterizer.drawLine(1 + (-(this.field_c / 16) + var4), var5 - this.field_d / 16, 1 + var4, var5, 16776960);
                                SoftwareRasterizer.drawLine(-1 + (-(this.field_c / 16) + var4), -(this.field_d / 16) + var5, var4 - 1, var5, 16776960);
                                SoftwareRasterizer.drawLine(var4 - this.field_c / 16, -(this.field_d / 16) + (var5 + 1), var4, 1 + var5, 16776960);
                                SoftwareRasterizer.drawLine(-(this.field_c / 16) + var4, -(this.field_d / 16) + (var5 - 1), var4, -1 + var5, 16776960);
                                SoftwareRasterizer.drawLine(-(this.field_c / 16) + var4, var5 - this.field_d / 16, var4, var5, 16777215);
                                break;
                              case 18:
                                if (this.field_e * 8 < 255) {
                                  SoftwareRasterizer.fillCircleAlpha(var4, var5, 2 * this.field_e, 65280, -(this.field_e * 8) + 255);
                                }
                                if (this.field_e * 16 >= 255) {
                                  break;
                                }
                                SoftwareRasterizer.fillCircleAlpha(var4, var5, this.field_e, 16776960, -(this.field_e * 16) + 255);
                                break;
                              case 19:
                                SoftwareRasterizer.fillCircleAlpha((this.field_c >> 4) + var4, (this.field_d >> 4) + var5, this.field_g + 4, 16711680, 32);
                                SoftwareRasterizer.fillCircle(var4, var5, this.field_g, 16777215);
                                break;
                              case 25:
                                AsteroidSpritesAndRegistrationHints.field_i[this.field_m].drawRotatedScaled(21, var5, 110, 0, var4);
                                if (this.field_k <= 0) {
                                  if (param1 < -this.field_g + var4) {
                                    break;
                                  }
                                  if (param1 > this.field_g + var4) {
                                    break;
                                  }
                                  if (param2 < var5 - this.field_g) {
                                    break;
                                  }
                                  if (param2 > this.field_g + var5) {
                                    break;
                                  }
                                }
                                if (MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                  break;
                                }
                                SoftwareRasterizer.fillRectangle(var4 - this.field_g / 2, -2 + var5, this.field_g - this.field_e * this.field_g / 4, 4, 16744576);
                                SoftwareRasterizer.drawRectangleOutline(var4 - this.field_g / 2, -2 + var5, this.field_g, 4, 16711680);
                                break;
                              case 28:
                                AsteroidSpritesAndRegistrationHints.field_i[this.field_m].drawRotatedScaled(96, var5, 116, 0, var4);
                                if (this.field_k <= 0) {
                                  if (param1 < -this.field_g + var4) {
                                    break;
                                  }
                                  if (this.field_g + var4 < param1) {
                                    break;
                                  }
                                  if (-this.field_g + var5 > param2) {
                                    break;
                                  }
                                  if (param2 > var5 + this.field_g) {
                                    break;
                                  }
                                }
                                if (MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                  break;
                                }
                                SoftwareRasterizer.fillRectangle(var4 - this.field_g / 2, var5 - 2, -(this.field_e * this.field_g / 72) + this.field_g, 4, 16744576);
                                SoftwareRasterizer.drawRectangleOutline(-(this.field_g / 2) + var4, var5 - 2, this.field_g, 4, 16711680);
                                break;
                              case 29:
                                AsteroidSpritesAndRegistrationHints.field_i[this.field_m].drawRotatedScaled(128, var5, 92, 0, var4);
                                if (0 >= this.field_k) {
                                  if (var4 - this.field_g > param1) {
                                    break;
                                  }
                                  if (this.field_g + var4 < param1) {
                                    break;
                                  }
                                  if (var5 - this.field_g > param2) {
                                    break;
                                  }
                                  if (param2 > var5 + this.field_g) {
                                    break;
                                  }
                                }
                                if (-1 == MenuSelectionAndLevelParameters.currentScreenIndex) {
                                  SoftwareRasterizer.fillRectangle(-(this.field_g / 2) + var4, var5 - 2, this.field_g - this.field_e * this.field_g / 128, 4, 16744576);
                                  SoftwareRasterizer.drawRectangleOutline(var4 - this.field_g / 2, var5 - 2, this.field_g, 4, 16711680);
                                }
                                break;
                              case 30:
                                AsteroidSpritesAndRegistrationHints.field_i[this.field_m].drawRotatedScaled(170, var5, 110, 0, var4);
                                if (this.field_k <= 0) {
                                  if (param1 < -this.field_g + var4) {
                                    break;
                                  }
                                  if (var4 + this.field_g < param1) {
                                    break;
                                  }
                                  if (-this.field_g + var5 > param2) {
                                    break;
                                  }
                                  if (this.field_g + var5 < param2) {
                                    break;
                                  }
                                }
                                if (MenuSelectionAndLevelParameters.currentScreenIndex != -1) {
                                  break;
                                }
                                SoftwareRasterizer.fillRectangle(-(this.field_g / 2) + var4, var5 - 2, this.field_g - this.field_g * this.field_e / 256, 4, 16744576);
                                SoftwareRasterizer.drawRectangleOutline(var4 - this.field_g / 2, -2 + var5, this.field_g, 4, 16711680);
                                break;
                              case 31:
                              default:
                                if (var10 != 20 &&
                                  21 != var10 &&
                                  var10 != 22 &&
                                  var10 != 23 &&
                                  var10 != 24) {
                                  if (var10 != 31) {
                                    SoftwareRasterizer.fillCircle(var4, var5, 4, 16777215);
                                    break;
                                  }
                                  if (this.field_e >= 128) {
                                    break;
                                  }
                                  AsteroidSpritesAndRegistrationHints.field_i[this.field_m].drawRotatedScaled((128 - this.field_e) * 16 / 128, var5, 104, 0, var4);
                                  break;
                                }
                                if (-this.field_e + this.field_g > 0) {
                                  var7 = 16 * this.field_e / this.field_g;
                                  if (var7 >= 16) {
                                    break;
                                  }
                                  IterableNodeHashTable.field_g[var7].drawScaledAdditive(this.field_e + (-this.field_g + var4), this.field_e - this.field_g + var5, (-this.field_e + this.field_g) * 2, (this.field_g - this.field_e) * 2, 255 - this.field_e * 255 / this.field_g);
                                  NameSuggestionsPanel.field_F[0].drawScaledAdditive(var4 - this.field_e * 4, var5 - 4 * this.field_e, this.field_e * 8, this.field_e * 8, -(128 * this.field_e / this.field_g) + 128);
                                }
                                break;
                              case 27:
                                AsteroidSpritesAndRegistrationHints.field_i[this.field_m].drawRotatedScaled(64, var5, 126, 0, var4);
                                if (this.field_k <= 0) {
                                  if (var4 - this.field_g > param1) {
                                    break;
                                  }
                                  if (param1 > var4 + this.field_g) {
                                    break;
                                  }
                                  if (var5 - this.field_g > param2) {
                                    break;
                                  }
                                  if (this.field_g + var5 < param2) {
                                    break;
                                  }
                                }
                                if (MenuSelectionAndLevelParameters.currentScreenIndex == -1) {
                                  SoftwareRasterizer.fillRectangle(-(this.field_g / 2) + var4, var5 - 2, this.field_g - this.field_e * this.field_g / 36, 4, 16744576);
                                  SoftwareRasterizer.drawRectangleOutline(-(this.field_g / 2) + var4, -2 + var5, this.field_g, 4, 16711680);
                                }
                                break;
                              case 26:
                                AsteroidSpritesAndRegistrationHints.field_i[this.field_m].drawRotatedScaled(32, var5, 100, 0, var4);
                                if (0 >= this.field_k) {
                                  if (var4 - this.field_g > param1) {
                                    break;
                                  }
                                  if (param1 > this.field_g + var4) {
                                    break;
                                  }
                                  if (var5 - this.field_g > param2) {
                                    break;
                                  }
                                  if (param2 > var5 + this.field_g) {
                                    break;
                                  }
                                }
                                if (MenuSelectionAndLevelParameters.currentScreenIndex == -1) {
                                  SoftwareRasterizer.fillRectangle(var4 - this.field_g / 2, -2 + var5, -(this.field_g * this.field_e / 12) + this.field_g, 4, 16744576);
                                  SoftwareRasterizer.drawRectangleOutline(var4 - this.field_g / 2, -2 + var5, this.field_g, 4, 16711680);
                                }
                                break;
                              case 17:
                                if (255 > this.field_e * 16) {
                                  SoftwareRasterizer.fillCircleAlpha(var4, var5, this.field_e * 4, 65280, 255 - 16 * this.field_e);
                                }
                                break;
                              case 11:
                                var7 = 256 * this.field_e / 256;
                                if (var7 < 16) {
                                  NameSuggestionsPanel.field_F[var7].drawScaledAdditive(-(4 * this.field_e) + var4, var5 - this.field_e * 4, 8 * this.field_e, 8 * this.field_e, -(this.field_e * 16) + 256);
                                }
                                var7 = 28 * this.field_e / 256 + 2;
                                if (var7 < 16) {
                                  if (var7 < 4) {
                                    var7 = 0;
                                  } else {
                                    var7 = -4 + var7;
                                  }
                                  NameSuggestionsPanel.field_F[var7].drawScaledAdditive(this.field_e - 192 + var4, this.field_e - 192 + var5, 2 * (-this.field_e + 192), -this.field_e * 2 + 384, -(2 * this.field_e) + 256);
                                }
                                break;
                            }
                          } else {
                            var7 = this.field_e * 256 / 256;
                            if (var7 < 16) {
                              IterableNodeHashTable.field_g[var7].drawScaledAdditive(-(this.field_e * 4) + var4, -(this.field_e * 4) + var5, 8 * this.field_e, 8 * this.field_e, 256 - this.field_e * 16);
                            }
                            var7 = 64 * this.field_e / 256;
                            if (16 > var7) {
                              IterableNodeHashTable.field_g[var7].drawScaledAdditive(-(2 * this.field_e) + var4, -(this.field_e * 2) + var5, this.field_e * 4, 4 * this.field_e, -(this.field_e * 4) + 256);
                            }
                          }
                        } else {
                          var7 = this.field_e * 64 / 256;
                          if (var7 < 16) {
                            ScoreRowAndAchievementSprites.field_b[var7].drawScaledAlpha(-this.field_e + var4, var5 - this.field_e, this.field_e * 2, this.field_e * 2, (256 - this.field_e * 4) / 2);
                          }
                        }
                      }
                    }
                  } else {
                    SoftwareRasterizer.fillCircle(var4, var5, 1, 16711680);
                  }
                } else {
                  SoftwareRasterizer.drawLine(var4, var5, -(this.field_c / 16) + var4, -(this.field_d / 16) + var5, 16777215);
                  SoftwareRasterizer.drawLine(var4 - (this.field_c + this.field_d / 10) / 16, var5 - (this.field_d - this.field_c / 10) / 16, var4, var5, 16777215);
                  SoftwareRasterizer.drawLine(var4 - (-(this.field_d / 10) + this.field_c) / 16, var5 - (this.field_d + this.field_c / 10) / 16, var4, var5, 16777215);
                  SoftwareRasterizer.drawLine(var4 - (this.field_c + this.field_d / 20) / 16, var5 - (-(this.field_c / 20) + this.field_d) / 16, var4, var5, 16777215);
                  SoftwareRasterizer.drawLine(-((this.field_c - this.field_d / 20) / 16) + var4, -((this.field_d + this.field_c / 20) / 16) + var5, var4, var5, 16777215);
                }
              } else {
                var6 = (int)(128.0 * Math.atan2((double)(-this.field_c), (double)(-this.field_d)) / 3.141592653589793);
                AccountReplyAndRasterState.field_c[3].drawRotatedScaled(128, var5, 89, var6, var4);
                SoftwareRasterizer.fillCircleAlpha(-var8 + var4, -var9 + var5, 1 + this.field_i / 20, 16776960, 128);
                SoftwareRasterizer.fillCircle(var4 - var8, -var9 + var5, 1 + this.field_n / 24, 16777215);
              }
            } else {
              var6 = (int)(Math.atan2((double)(-this.field_c), (double)(-this.field_d)) * 128.0 / 3.141592653589793);
              AccountReplyAndRasterState.field_c[2].drawRotatedScaled(128, var5, 121, var6, var4);
              if ((this.field_c | this.field_d) != 0) {
                var10 = (int)Math.sqrt((double)(this.field_c * this.field_c + this.field_d * this.field_d));
                var9 = this.field_d * 12 / var10;
                var8 = this.field_c * 12 / var10;
              }
              SoftwareRasterizer.fillCircleAlpha(var4 - var8, -var9 + var5, this.field_i / 24 + 1, 16776960, 128);
              SoftwareRasterizer.fillCircle(var4 - var8, var5 - var9, 1 + this.field_n / 30, 16777215);
            }
          } else {
            var6 = (int)(128.0 * Math.atan2((double)(-this.field_c), (double)(-this.field_d)) / 3.141592653589793);
            AccountReplyAndRasterState.field_c[1].drawRotatedScaled(128, var5, 109, var6, var4);
            if (0 != (this.field_d | this.field_c)) {
              var10 = (int)Math.sqrt((double)(this.field_d * this.field_d + this.field_c * this.field_c));
              var9 = 12 * this.field_d / var10;
              var8 = 12 * this.field_c / var10;
            }
            SoftwareRasterizer.fillCircleAlpha(-var8 + var4, var5 - var9, 1 + this.field_i / 30, 16776960, 128);
            SoftwareRasterizer.fillCircle(-var8 + var4, -var9 + var5, this.field_n / 40 + 1, 16777215);
          }
        }
    }

    final static Sprite loadRgbSpriteByName(String param0, String param1, Archive param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param2.getGroupIdByName(91, param1);
          var5 = param2.getFileIdByName(param0, -1, var4_int);
          if (param3 >= -108) {
            field_f = 75;
          }
          stackIn_3_0 = AccountErrorAndProjectionResources.loadFirstRgbSpriteById(true, param2, var4_int, var5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("rb.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void recordObjectDestruction(byte param0) {
        if (param0 != 62) {
          this.recordObjectDestruction((byte) 96);
        }
        if (!FrameHistoryAndPlayfieldResources.field_e && this.field_j >= 25 &&
          this.field_j <= 30) {
          ResultsAndAccountStatusState.field_f = ResultsAndAccountStatusState.field_f + (1 + this.field_j - 25);
        }
        if (7 >= this.field_j &&
          ContactListEntry.field_hb == 0) {
          ContactListEntry.field_hb = ContactListEntry.field_hb + 1;
        }
    }

    Asteroid(int param0, int param1, int param2, int param3, int param4) {
        this.field_j = param0;
        this.field_b = param2;
        this.field_d = param4;
        this.field_e = 0;
        this.field_c = param3;
        this.field_a = param1;
        this.field_h = false;
    }

    private Asteroid(int param0, Asteroid param1) {
        double var3_double = 0.0;
        double var5 = 0.0;
        int var7 = 0;
        int var8 = 0;
        try {
          this.field_c = 0;
          this.field_b = param1.field_b;
          this.field_d = 0;
          this.field_a = param1.field_a;
          this.field_e = 0;
          if (param0 == 31) {
            this.field_c = param1.field_c;
            this.field_d = param1.field_d;
            var3_double = 3.141592653589793 * Math.random();
            var5 = Math.random() * (double)param1.field_g * 2.0 - (double)param1.field_g;
            var7 = (int)(Math.sin(var3_double) * var5);
            var8 = (int)(Math.cos(var3_double) * var5);
            this.field_e = (int)var5;
            this.field_a = this.field_a + var7;
            this.field_d = this.field_d + var8;
            this.field_c = this.field_c + var7;
            this.field_b = this.field_b + var8;
            this.field_m = DialogTextMetricsAndLoginReply.nextBoundedRandomInt(36, EmailLoginCredentials.field_g, (byte) 106);
          }
          this.field_j = param0;
          this.field_h = false;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "rb.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
