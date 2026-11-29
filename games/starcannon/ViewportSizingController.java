/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private int field_i;
    private boolean field_a;
    private int field_n;
    private int field_m;
    private ViewportResizeListener field_s;
    private float field_d;
    static PowerupType field_j;
    private int field_e;
    private int field_g;
    private int field_p;
    private int field_f;
    private int field_b;
    private int field_l;
    private int field_o;
    private int field_c;
    private int field_k;
    private int field_q;
    private int field_r;
    private int field_h;

    private final void applyAdaptiveSize(byte param0) {
        int var2;
        int var3;
        int var5;
        int var4;
        var5 = StarCannon.field_A;
        var2 = this.field_b;
        var3 = this.field_r;
        if (!this.canUseAdaptiveSize(param0 ^ 2)) {
          this.field_a = false;
          return;
        }
        if (var2 <= this.field_l) {
          if (var2 < this.field_q) {
            var2 = this.field_q;
          }
        } else {
          var2 = this.field_l;
        }
        if (var3 > this.field_k) {
          var3 = this.field_k;
        } else {
          if (var3 < this.field_m) {
            var3 = this.field_m;
          }
        }
        if (this.field_d > 0.0f) {
          var4 = (int)(0.5f + (float)var3 * this.field_d);
          if (var4 <= var2) {
            if (var2 <= var4) {
              if (param0 == 2) {
                if (var2 != ArchiveNetworkClient.field_n) {
                  this.field_s.resizeViewport((byte) 61, var2, var3);
                } else {
                  if (DiskCacheWorker.field_d != var3) {
                    this.field_s.resizeViewport((byte) 61, var2, var3);
                    if (this.field_b > 0) {
                      PasswordPatternChecks.field_a = (this.field_b - ArchiveNetworkClient.field_n) / 2;
                    }
                    return;
                  }
                }
              } else {
                field_j = (PowerupType) null;
                if (var2 != ArchiveNetworkClient.field_n) {
                  this.field_s.resizeViewport((byte) 61, var2, var3);
                } else {
                  if (DiskCacheWorker.field_d != var3) {
                    this.field_s.resizeViewport((byte) 61, var2, var3);
                  }
                }
              }
            } else {
              var2 = var4;
              if (param0 != 2) {
                field_j = (PowerupType) null;
              }
              if (var2 != ArchiveNetworkClient.field_n) {
                this.field_s.resizeViewport((byte) 61, var2, var3);
              } else {
                if (DiskCacheWorker.field_d != var3) {
                  this.field_s.resizeViewport((byte) 61, var2, var3);
                }
              }
            }
            if (this.field_b <= 0) {
              return;
            }
            PasswordPatternChecks.field_a = (this.field_b - ArchiveNetworkClient.field_n) / 2;
            return;
          }
          var3 = (int)((float)var2 / this.field_d);
        }
        if (param0 != 2) {
          field_j = (PowerupType) null;
        }
        if (var2 != ArchiveNetworkClient.field_n) {
          this.field_s.resizeViewport((byte) 61, var2, var3);
        } else {
          if (DiskCacheWorker.field_d != var3) {
            this.field_s.resizeViewport((byte) 61, var2, var3);
          }
        }
        if (this.field_b <= 0) {
          return;
        }
        PasswordPatternChecks.field_a = (this.field_b - ArchiveNetworkClient.field_n) / 2;
    }

    final boolean canUseAdaptiveSize(int param0) {
        if (param0 != 0) {
          this.applyAdaptiveSize((byte) -125);
          if (this.field_i > PowerupGuideAndOverlaySupport.field_b) {
            return false;
          }
          if (AccountMenuAndOfferState.field_d > 0) {
            return true;
          }
          return false;
        }
        if (this.field_i > PowerupGuideAndOverlaySupport.field_b) {
          return false;
        }
        if (AccountMenuAndOfferState.field_d > 0) {
          return true;
        }
        return false;
    }

    final void updateViewport(byte param0) {
        int fieldTemp$0 = 0;
        if (MenuSelectionInput.field_a != null) {
          return;
        }
        if (param0 != 44) {
          return;
        }
        if (0 >= AccountMenuAndOfferState.field_d) {
          this.field_a = false;
        }
        if (this.field_a) {
          fieldTemp$0 = this.field_e - 1;
          this.field_e = this.field_e - 1;
          if (fieldTemp$0 > 0) {
            return;
          }
          this.field_e = this.field_c;
          if (this.field_i > PowerupGuideAndOverlaySupport.field_b) {
            this.field_a = false;
          } else {
            this.applyAdaptiveSize((byte) 2);
          }
          return;
        }
        if (ArchiveNetworkClient.field_n < this.field_b) {
          PasswordPatternChecks.field_a = (this.field_b - ArchiveNetworkClient.field_n) / 2;
        } else {
          if (this.field_b > 0) {
            PasswordPatternChecks.field_a = 0;
          }
        }
        if (this.field_g == ArchiveNetworkClient.field_n &&
          DiskCacheWorker.field_d == this.field_h) {
          return;
        }
        this.field_s.resizeViewport((byte) 61, this.field_g, this.field_h);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 2) {
          field_j = (PowerupType) null;
          field_j = null;
          return;
        }
        field_j = null;
    }

    final static void writeServiceRequestPacket(int param0, int param1, ArchiveDataAndUnreadMessageState param2) {
        int var4 = 0;
        BitPacketBuffer var5 = PlayfieldEffect.field_b;
        var5.writeCipheredByte((byte) 67, param1);
        if (param0 != 2) {
          return;
        }
        try {
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(1, -63);
          if (null != param2.field_i) {
            var5.writeByte(param2.field_i.length, param0 - 96);
            var5.writeBytes(param2.field_i, param2.field_i.length, -20144, 0);
          } else {
            var5.writeByte(0, -111);
          }
          var5.appendCrc32((byte) -121, var4);
          var5.position = var5.position - 4;
          param2.field_h = var5.readInt((byte) -109);
          var5.backpatchByteLength(-var4 + var5.position, param0 ^ 31702);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "bb.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void restoreWindowedSize(boolean param0) {
        this.field_s.resizeViewport((byte) 61, this.field_n, this.field_o);
        if (param0) {
          ArchiveDataAndUnreadMessageState var3 = (ArchiveDataAndUnreadMessageState) null;
          ViewportSizingController.writeServiceRequestPacket(-125, 125, (ArchiveDataAndUnreadMessageState) null);
        }
    }

    final void setRequestedSize(int param0, int param1, int param2) {
        this.field_b = param1;
        if (param0 <= 102) {
          this.field_f = -108;
          this.field_r = param2;
          return;
        }
        this.field_r = param2;
    }

    final FullscreenFocusCanvas enterFullscreen(int param0) {
        if (param0 != 2) {
          return (FullscreenFocusCanvas) null;
        }
        this.field_n = ArchiveNetworkClient.field_n;
        this.field_o = DiskCacheWorker.field_d;
        this.field_s.resizeViewport((byte) 61, this.field_p, this.field_f);
        RegistrationAgreementPane.field_E = false;
        FullscreenFocusCanvas var2 = PendingHighscoreSubmission.createFullscreenCanvas(0, LogoMeshAndSoftwareDrawing.field_e, 0, true, this.field_p, this.field_f);
        if (var2 != null) {
          return var2;
        }
        this.restoreWindowedSize(false);
        return var2;
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    static {
        field_j = new PowerupType(12, 0, 1, 0);
    }
}
