/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private int field_c;
    private boolean field_d;
    private int field_u;
    static PlatformTaskDispatcher field_o;
    private int field_n;
    private int field_p;
    private int field_e;
    private int field_r;
    private float field_k;
    static int field_g;
    private int field_j;
    private int field_f;
    private int field_i;
    private int field_v;
    static String field_a;
    private int field_h;
    private int field_s;
    static int field_q;
    private ViewportResizeListener field_b;
    private int field_l;
    private int field_t;
    private int field_m;

    final void updateViewport(boolean param0) {
        int fieldTemp$0 = 0;
        if (null != AccountCreationResultPanel.field_rb) {
          return;
        }
        if (SocketConnector.field_d <= 0) {
          this.field_d = false;
        }
        if (!this.field_d) {
          if (this.field_j > AccountCreationResultPanel.field_pb) {
            DualLinkNode.field_i = (-AccountCreationResultPanel.field_pb + this.field_j) / 2;
          } else {
            if (0 < this.field_j) {
              DualLinkNode.field_i = 0;
            }
          }
          if (this.field_s == AccountCreationResultPanel.field_pb &&
            AccountCreationAndLoadingSupport.field_b == this.field_h) {
            return;
          }
          this.field_b.resizeViewport(this.field_s, this.field_h, (byte) 4);
          return;
        }
        if (!param0) {
          return;
        }
        fieldTemp$0 = this.field_i - 1;
        this.field_i = this.field_i - 1;
        if (fieldTemp$0 > 0) {
          return;
        }
        this.field_i = this.field_m;
        if (this.field_t > NanoFrameTimer.field_i) {
          this.field_d = false;
        } else {
          this.applyAdaptiveSize(false);
        }
        return;
    }

    final void setRequestedSize(int param0, int param1, int param2) {
        this.field_e = param2;
        if (param0 != 0) {
          this.field_t = 68;
          this.field_j = param1;
          return;
        }
        this.field_j = param1;
    }

    public static void resetStaticState(byte param0) {
        if (param0 != 46) {
          field_g = -115;
          field_o = null;
          field_a = null;
          return;
        }
        field_o = null;
        field_a = null;
    }

    private final void applyAdaptiveSize(boolean param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var4Lifetime1;
        var5 = TrackController.field_F ? 1 : 0;
        var2 = this.field_j;
        var3 = this.field_e;
        if (!this.canUseAdaptiveSize(32130)) {
          this.field_d = false;
          return;
        }
        if (this.field_c >= var3) {
          if (var3 < this.field_r) {
            var3 = this.field_r;
          }
        } else {
          var3 = this.field_c;
        }
        if (var2 > this.field_l) {
          var2 = this.field_l;
        } else {
          if (this.field_u <= var2) {
            if (!(0.0f < this.field_k)) {
              if (param0) {
                this.canUseAdaptiveSize(-92);
              }
              if (AccountCreationResultPanel.field_pb != var2) {
                this.field_b.resizeViewport(var2, var3, (byte) 4);
              } else {
                if (var3 != AccountCreationAndLoadingSupport.field_b) {
                  this.field_b.resizeViewport(var2, var3, (byte) 4);
                }
              }
              if (0 < this.field_j) {
                DualLinkNode.field_i = (this.field_j - AccountCreationResultPanel.field_pb) / 2;
              }
              return;
            }
            var4 = (int)(this.field_k * (float)var3 + 0.5f);
            boolean decompiledFrameRemainder1 = true;
            if (var2 < var4) {
              var3 = (int)((float)var2 / this.field_k);
            } else {
              if (var2 > var4) {
                var2 = var4;
                if (param0) {
                  this.canUseAdaptiveSize(-92);
                }
                if (AccountCreationResultPanel.field_pb != var2) {
                  this.field_b.resizeViewport(var2, var3, (byte) 4);
                } else {
                  if (var3 != AccountCreationAndLoadingSupport.field_b) {
                    this.field_b.resizeViewport(var2, var3, (byte) 4);
                  }
                }
                decompiledFrameRemainder1 = false;
              }
            }
            if (decompiledFrameRemainder1) {
              if (param0) {
                this.canUseAdaptiveSize(-92);
                if (AccountCreationResultPanel.field_pb != var2) {
                  this.field_b.resizeViewport(var2, var3, (byte) 4);
                } else {
                  if (var3 != AccountCreationAndLoadingSupport.field_b) {
                    this.field_b.resizeViewport(var2, var3, (byte) 4);
                  }
                }
              } else {
                if (AccountCreationResultPanel.field_pb == var2 &&
                  var3 == AccountCreationAndLoadingSupport.field_b) {
                  if (0 >= this.field_j) {
                    return;
                  }
                  DualLinkNode.field_i = (this.field_j - AccountCreationResultPanel.field_pb) / 2;
                  return;
                }
                this.field_b.resizeViewport(var2, var3, (byte) 4);
              }
            }
            if (0 < this.field_j) {
              DualLinkNode.field_i = (this.field_j - AccountCreationResultPanel.field_pb) / 2;
            }
            return;
          }
          var2 = this.field_u;
        }
        if (!(0.0f < this.field_k)) {
          if (param0) {
            this.canUseAdaptiveSize(-92);
          }
          if (AccountCreationResultPanel.field_pb != var2) {
            this.field_b.resizeViewport(var2, var3, (byte) 4);
          } else {
            if (var3 != AccountCreationAndLoadingSupport.field_b) {
              this.field_b.resizeViewport(var2, var3, (byte) 4);
            }
          }
          if (0 < this.field_j) {
            DualLinkNode.field_i = (this.field_j - AccountCreationResultPanel.field_pb) / 2;
          }
          return;
        }
        var4Lifetime1 = (int)(this.field_k * (float)var3 + 0.5f);
        boolean decompiledFrameRemainder0 = true;
        if (var2 < var4Lifetime1) {
          var3 = (int)((float)var2 / this.field_k);
        } else {
          if (var2 > var4Lifetime1) {
            var2 = var4Lifetime1;
            if (param0) {
              this.canUseAdaptiveSize(-92);
            }
            if (AccountCreationResultPanel.field_pb != var2 ||
              var3 != AccountCreationAndLoadingSupport.field_b) {
              this.field_b.resizeViewport(var2, var3, (byte) 4);
            }
            decompiledFrameRemainder0 = false;
          }
        }
        if (decompiledFrameRemainder0) {
          if (!param0) {
            if (AccountCreationResultPanel.field_pb != var2) {
              this.field_b.resizeViewport(var2, var3, (byte) 4);
            } else {
              if (var3 != AccountCreationAndLoadingSupport.field_b) {
                this.field_b.resizeViewport(var2, var3, (byte) 4);
              }
            }
          } else {
            this.canUseAdaptiveSize(-92);
            if (AccountCreationResultPanel.field_pb != var2) {
              this.field_b.resizeViewport(var2, var3, (byte) 4);
              if (0 < this.field_j) {
                DualLinkNode.field_i = (this.field_j - AccountCreationResultPanel.field_pb) / 2;
              }
              return;
            }
            if (var3 != AccountCreationAndLoadingSupport.field_b) {
              this.field_b.resizeViewport(var2, var3, (byte) 4);
            }
          }
        }
        if (0 >= this.field_j) {
          return;
        }
        DualLinkNode.field_i = (this.field_j - AccountCreationResultPanel.field_pb) / 2;
    }

    final boolean canUseAdaptiveSize(int param0) {
        if (param0 != 32130) {
          this.enterFullscreen(98);
          if (NanoFrameTimer.field_i < this.field_t) {
            return false;
          }
          if (SocketConnector.field_d > 0) {
            return true;
          }
          return false;
        }
        if (NanoFrameTimer.field_i < this.field_t) {
          return false;
        }
        if (SocketConnector.field_d > 0) {
          return true;
        }
        return false;
    }

    final FullscreenFocusCanvas enterFullscreen(int param0) {
        this.field_p = AccountCreationAndLoadingSupport.field_b;
        this.field_n = AccountCreationResultPanel.field_pb;
        this.field_b.resizeViewport(this.field_f, this.field_v, (byte) 4);
        RotatedTrackSpriteFrames.field_c = false;
        FullscreenFocusCanvas var2 = ProxyAuthenticationRequiredException.createFullscreenCanvas(param0, this.field_v, this.field_f, (byte) 28, ClientPlatformState.field_c, 0);
        if (var2 != null) {
          return var2;
        }
        this.restoreWindowedSize(param0 + 6391);
        return var2;
    }

    final void restoreWindowedSize(int param0) {
        if (param0 == 6391) {
          this.field_b.resizeViewport(this.field_n, this.field_p, (byte) 4);
          return;
        }
        this.field_h = 97;
        this.field_b.resizeViewport(this.field_n, this.field_p, (byte) 4);
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    static {
        field_a = "Connection restored.";
        field_g = 500;
    }
}
