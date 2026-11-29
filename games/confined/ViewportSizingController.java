/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private int field_t;
    static int field_c;
    private int field_j;
    static String field_q;
    static String field_b;
    private int field_k;
    private int field_g;
    private int field_s;
    private boolean field_n;
    private int field_u;
    private int field_a;
    private float field_d;
    private int field_f;
    private int field_m;
    private int field_r;
    private int field_l;
    private int field_i;
    private ViewportResizeListener field_e;
    private int field_o;
    private int field_p;
    private int field_h;

    final void setRequestedSize(int param0, byte param1, int param2) {
        this.field_u = param2;
        this.field_h = param0;
        if (param1 <= 26) {
          this.updateViewport((byte) 84);
        }
    }

    final static String getActiveLoginName(int param0) {
        int var1 = -102 % ((-82 - param0) / 41);
        if (ModalDialog.field_Q == ValidatedTextField.field_fb) {
          return UiTheme.field_n;
        }
        return LightningArc.field_gb;
    }

    final static void resendPendingServiceRequests(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        ProgressSubmissionRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = Confined.field_J ? 1 : 0;
        try {
          if (param1 >= -39) {
            ViewportSizingController.resendPendingServiceRequests(41, 111);
          }
          var4 = (ProgressSubmissionRequest) (DiskArchiveRequest.field_y.beginForward(-128));
          while (var4 != null) {
            InputAndContactSupport.writeProgressSubmission(var4, 0, param0);
            var4 = (ProgressSubmissionRequest) (DiskArchiveRequest.field_y.nextForward(2123));
          }
          var2 = DebouncedFieldValidator.field_d.beginForward(107);
          while (var2 != null) {
            BoundedRandomAccessFile.writeProgressMarkerRequest(-87, param0);
            var2 = DebouncedFieldValidator.field_d.nextForward(2123);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2_ref), "wi.H(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_q = null;
        if (param0 != 12) {
          field_b = (String) null;
        }
    }

    final void updateViewport(byte param0) {
        int fieldTemp$0 = 0;
        if (DialogFrameAndHudResources.field_d != null) {
          return;
        }
        if (SkeletalAnimationFrameSet.field_x <= 0) {
          this.field_n = false;
        }
        if (this.field_n) {
          fieldTemp$0 = this.field_l - 1;
          this.field_l = this.field_l - 1;
          if (fieldTemp$0 > 0) {
            return;
          }
          this.field_l = this.field_i;
          if (RegistrationAgreementPane.field_H < this.field_m) {
            this.field_n = false;
          } else {
            this.applyAdaptiveSize((byte) -128);
            if (param0 != -44) {
              this.field_p = 19;
            }
          }
          return;
        }
        if (this.field_h <= ChargeCannonProjectile.field_ab) {
          if (this.field_h > 0) {
            FullscreenStatusDialog.field_kb = 0;
          }
        } else {
          FullscreenStatusDialog.field_kb = (-ChargeCannonProjectile.field_ab + this.field_h) / 2;
        }
        if (ChargeCannonProjectile.field_ab == this.field_t &&
          AccountAndLogoSupport.field_b == this.field_r) {
          return;
        }
        this.field_e.resizeViewport(this.field_t, this.field_r, 1099);
    }

    final boolean canUseAdaptiveSize(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 >= -112) {
          field_q = (String) null;
        }
        stackIn_6_0 = (this.field_m <= RegistrationAgreementPane.field_H) && (0 < SkeletalAnimationFrameSet.field_x);
        return stackIn_6_0;
    }

    final static boolean hasReadyReflectionCheck(boolean param0) {
        int var2 = 0;
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = Confined.field_J ? 1 : 0;
        try {
          var4 = (ReflectionCheckRequest) (BasicMine.field_cb.beginForward(-115));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          for (var2 = 0; var2 < var1.field_r; var2++) {
            if (var4.field_m[var2] != null &&
              var4.field_m[var2].status == 0) {
              return false;
            }
            if (var4.field_q[var2] != null &&
              var4.field_q[var2].status == 0) {
              return false;
            }
          }
          if (!param0) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1_ref), "wi.F(" + param0 + ')');
        }
    }

    final GameCanvas enterFullscreen(int param0) {
        this.field_o = ChargeCannonProjectile.field_ab;
        this.field_p = AccountAndLogoSupport.field_b;
        this.field_e.resizeViewport(this.field_a, this.field_k, param0 ^ 21837);
        OverlayStateSupport.field_a = false;
        if (param0 != 20742) {
          this.field_a = 67;
        }
        GameCanvas var2 = EnemyShip.createFullscreenCanvas(2401, AccountDialogState.field_d, this.field_a, 0, 0, this.field_k);
        if (var2 == null) {
          this.restoreWindowedSize((byte) -105);
        }
        return var2;
    }

    final void restoreWindowedSize(byte param0) {
        this.field_e.resizeViewport(this.field_o, this.field_p, 1099);
        if (param0 > -82) {
          field_c = 71;
        }
    }

    private final void applyAdaptiveSize(byte param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        var5 = Confined.field_J ? 1 : 0;
        var2 = this.field_h;
        var3 = this.field_u;
        if (param0 > -115) {
          ViewportSizingController.hasReadyReflectionCheck(true);
        }
        if (!this.canUseAdaptiveSize(-116)) {
          this.field_n = false;
        } else {
          if (this.field_g >= var2) {
            if (var2 < this.field_s) {
              var2 = this.field_s;
            }
          } else {
            var2 = this.field_g;
          }
          if (this.field_f < var3) {
            var3 = this.field_f;
          } else {
            if (this.field_j > var3) {
              var3 = this.field_j;
            }
          }
          if (this.field_d > 0.0f) {
            var4 = (int)((float)var3 * this.field_d + 0.5f);
            if (var2 < var4) {
              var3 = (int)((float)var2 / this.field_d);
            } else {
              if (var4 < var2) {
                var2 = var4;
              }
            }
          }
          if (var2 != ChargeCannonProjectile.field_ab) {
            this.field_e.resizeViewport(var2, var3, 1099);
          } else {
            if (AccountAndLogoSupport.field_b != var3) {
              this.field_e.resizeViewport(var2, var3, 1099);
            }
          }
          if (this.field_h > 0) {
            FullscreenStatusDialog.field_kb = (-ChargeCannonProjectile.field_ab + this.field_h) / 2;
          }
        }
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    static {
        field_q = "IO error - unable to communicate reliably with the data server. Please check any firewall/antivirus/filtering software.";
        field_b = "Lightning cannon";
    }
}
