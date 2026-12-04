/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private int field_d;
    private int field_n;
    private int field_f;
    private boolean field_b;
    static LoginIdentifierKind field_k;
    private int field_v;
    private ViewportResizeListener field_l;
    private int field_a;
    private int field_c;
    private int field_p;
    private int field_j;
    static String field_i;
    private int field_t;
    private int field_h;
    private int field_s;
    static String field_g;
    private int field_o;
    private float field_q;
    private int field_u;
    private int field_r;
    private int field_e;
    static int field_m;

    public static void clearViewportStaticReferences(int param0) {
        if (param0 == 0) {
          field_k = null;
          field_g = null;
          field_i = null;
          return;
        }
        ViewportSizingController.computeGradientDotProduct(-0.783437192440033f, -0.508948802947998f, 119, 0.7036879658699036f, 56);
        field_k = null;
        field_g = null;
        field_i = null;
    }

    final static void configureNativeLibraryResources(byte param0, SystemTaskService param1, ResourceArchive param2) {
        String stackIn_27_2 = null;
        String stackIn_30_2 = null;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          NativeLibraryArchiveAndMembershipState.field_b = param2;
          SectorCacheStore.field_g = "";
          if (param0 <= 93) {
            field_k = (LoginIdentifierKind) null;
          }
          EditableTextField.field_I = param1;
          if (AppletSessionCookieAndExit.field_b.startsWith("win")) {
            SectorCacheStore.field_g = SectorCacheStore.field_g + "windows/";
          } else if (AppletSessionCookieAndExit.field_b.startsWith("linux")) {
            SectorCacheStore.field_g = SectorCacheStore.field_g + "linux/";
          } else if (AppletSessionCookieAndExit.field_b.startsWith("mac")) {
            SectorCacheStore.field_g = SectorCacheStore.field_g + "macos/";
          }
          if (EditableTextField.field_I.microsoftJvm) {
            SectorCacheStore.field_g = SectorCacheStore.field_g + "msjava/";
          } else {
            if (!AppletSessionCookieAndExit.field_a.startsWith("amd64") &&
              !AppletSessionCookieAndExit.field_a.startsWith("x86_64")) {
              if (!AppletSessionCookieAndExit.field_a.startsWith("i386") &&
                !AppletSessionCookieAndExit.field_a.startsWith("i486") &&
                !AppletSessionCookieAndExit.field_a.startsWith("i586") &&
                !AppletSessionCookieAndExit.field_a.startsWith("x86")) {
                if (!AppletSessionCookieAndExit.field_a.startsWith("ppc")) {
                  SectorCacheStore.field_g = SectorCacheStore.field_g + "universal/";
                  return;
                }
                SectorCacheStore.field_g = SectorCacheStore.field_g + "ppc/";
                return;
              }
              SectorCacheStore.field_g = SectorCacheStore.field_g + "x86/";
              return;
            }
            SectorCacheStore.field_g = SectorCacheStore.field_g + "x86_64/";
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_26_0 = var3;
          StringBuilder stackIn_26_1 = new StringBuilder().append("ef.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          StringBuilder stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    private final void applyAdaptiveSize(byte param0) {
        int var4;
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 > -115) {
          return;
        }
        int var2 = this.field_e;
        int var3 = this.field_p;
        if (!this.canUseAdaptiveSize(false)) {
          this.field_b = false;
          return;
        }
        if (!(this.field_a >= var3)) {
          var3 = this.field_a;
        } else if (this.field_o > var3) {
          var3 = this.field_o;
        }
        if (this.field_d < var2) {
          var2 = this.field_d;
          if (0.0f < this.field_q) {
            var4 = (int)(this.field_q * (float)var3 + 0.5f);
            if (var2 < var4) {
              var3 = (int)((float)var2 / this.field_q);
            } else if (var4 < var2) {
              var2 = var4;
              if (GuestPlayPromptState.field_b != var2) {
                this.field_l.resizeViewport(var3, false, var2);
                if (this.field_e > 0) {
                  OpenGlFoamWaterReflectionEffect.field_g = (-GuestPlayPromptState.field_b + this.field_e) / 2;
                }
                return;
              }
              if (var3 != ArchiveIndex.field_h) {
                this.field_l.resizeViewport(var3, false, var2);
              }
              if (this.field_e <= 0) {
                return;
              }
              OpenGlFoamWaterReflectionEffect.field_g = (-GuestPlayPromptState.field_b + this.field_e) / 2;
              return;
            }
          }
        } else {
          if (var2 >= this.field_v) {
            if (0.0f < this.field_q) {
              var4 = (int)(this.field_q * (float)var3 + 0.5f);
              if (var2 < var4) {
                var3 = (int)((float)var2 / this.field_q);
              } else if (var4 < var2) {
                var2 = var4;
              }
            }
            if (GuestPlayPromptState.field_b != var2) {
              this.field_l.resizeViewport(var3, false, var2);
            } else if (var3 != ArchiveIndex.field_h) {
              this.field_l.resizeViewport(var3, false, var2);
            }
            if (this.field_e > 0) {
              OpenGlFoamWaterReflectionEffect.field_g = (-GuestPlayPromptState.field_b + this.field_e) / 2;
            }
            return;
          }
          var2 = this.field_v;
          if (0.0f < this.field_q) {
            var4 = (int)(this.field_q * (float)var3 + 0.5f);
            if (var2 < var4) {
              var3 = (int)((float)var2 / this.field_q);
            } else if (var4 < var2) {
              var2 = var4;
            }
          }
        }
        if (GuestPlayPromptState.field_b != var2) {
          this.field_l.resizeViewport(var3, false, var2);
        } else if (var3 != ArchiveIndex.field_h) {
          this.field_l.resizeViewport(var3, false, var2);
        }
        if (this.field_e <= 0) {
          return;
        }
        OpenGlFoamWaterReflectionEffect.field_g = (-GuestPlayPromptState.field_b + this.field_e) / 2;
        return;
    }

    final FullscreenFocusCanvas enterFullscreen(byte param0) {
        this.field_n = ArchiveIndex.field_h;
        this.field_r = GuestPlayPromptState.field_b;
        this.field_l.resizeViewport(this.field_u, false, this.field_c);
        if (param0 == -111) {
          TextureProviderBase.field_c = false;
          FullscreenFocusCanvas var2 = CommonUiArchiveAndFullscreenState.createFullscreenCanvas(AccountValidationOutcome.field_b, 0, this.field_c, 0, 0, this.field_u);
          if (var2 == null) {
            this.restoreWindowedSize(1);
          }
          return var2;
        }
        this.field_p = -7;
        TextureProviderBase.field_c = false;
        FullscreenFocusCanvas var2Lifetime1 = CommonUiArchiveAndFullscreenState.createFullscreenCanvas(AccountValidationOutcome.field_b, 0, this.field_c, 0, 0, this.field_u);
        if (var2Lifetime1 == null) {
          this.restoreWindowedSize(1);
        }
        return var2Lifetime1;
    }

    final static float computeGradientDotProduct(float param0, float param1, int param2, float param3, int param4) {
        if (param2 < -30) {
          float[] var6 = CommonUiArchiveAndFullscreenState.field_a[param4];
          float[] var5 = var6;
          return var6[1] * param3 + var6[0] * param0 + var6[2] * param1;
        }
        field_k = (LoginIdentifierKind) null;
        float[] var6Lifetime1 = CommonUiArchiveAndFullscreenState.field_a[param4];
        float[] var5Lifetime1 = var6Lifetime1;
        return var6Lifetime1[1] * param3 + var6Lifetime1[0] * param0 + var6Lifetime1[2] * param1;
    }

    final void restoreWindowedSize(int param0) {
        if (param0 == 1) {
          this.field_l.resizeViewport(this.field_n, false, this.field_r);
          return;
        }
        this.applyAdaptiveSize((byte) -112);
        this.field_l.resizeViewport(this.field_n, false, this.field_r);
    }

    final void setRequestedSize(int param0, int param1, int param2) {
        this.field_p = param2;
        this.field_e = param1;
        if (param0 != 0) {
          this.setRequestedSize(-48, -58, -98);
        }
    }

    final static void configureMenuEntryFrames(int param0, SoftwareViewportPanel param1, SoftwareViewportPanel param2, int param3, int param4, int param5) {
        try {
          if (param0 < 15) {
            field_g = (String) null;
          }
          OpenGlTextureCombineMode.field_c = param3;
          QuickChatParameterType.field_a = param2;
          TextLayout.field_a = param5;
          HardwareAnimatedVolumeEffect.field_g = param1;
          ProceduralTextureNode.field_g = param4;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ef.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final boolean canUseAdaptiveSize(boolean param0) {
        if (param0) {
          this.field_u = -43;
          if (this.field_s > NameBasedLoginCredentials.field_g) {
            return false;
          }
          if (SimpleDisplayAndRendererFeatureState.field_a > 0) {
            return true;
          }
          return false;
        }
        if (this.field_s > NameBasedLoginCredentials.field_g) {
          return false;
        }
        if (SimpleDisplayAndRendererFeatureState.field_a > 0) {
          return true;
        }
        return false;
    }

    final void updateViewport(int param0) {
        if (CheckboxPainter.field_a != null) {
          return;
        }
        if (!(param0 >= 38)) {
          ViewportSizingController.computeGradientDotProduct(0.5743587017059326f, 1.6069247722625732f, 74, -0.5514667630195618f, -105);
          if (SimpleDisplayAndRendererFeatureState.field_a > 0) {
            if (this.field_b) {
              int fieldTemp$0 = this.field_j - 1;
              this.field_j = this.field_j - 1;
              if (0 < fieldTemp$0) {
                return;
              }
              this.field_j = this.field_f;
              if (NameBasedLoginCredentials.field_g < this.field_s) {
                this.field_b = false;
              } else {
                this.applyAdaptiveSize((byte) -122);
              }
              return;
            }
            if (this.field_e > GuestPlayPromptState.field_b) {
              OpenGlFoamWaterReflectionEffect.field_g = (this.field_e - GuestPlayPromptState.field_b) / 2;
            } else if (0 < this.field_e) {
              OpenGlFoamWaterReflectionEffect.field_g = 0;
            }
            if (this.field_t == GuestPlayPromptState.field_b &&
              this.field_h == ArchiveIndex.field_h) {
              return;
            }
            this.field_l.resizeViewport(this.field_h, false, this.field_t);
            return;
          }
          this.field_b = false;
          if (this.field_b) {
            int fieldTemp$1 = this.field_j - 1;
            this.field_j = this.field_j - 1;
            if (0 < fieldTemp$1) {
              return;
            }
            this.field_j = this.field_f;
            if (NameBasedLoginCredentials.field_g < this.field_s) {
              this.field_b = false;
            } else {
              this.applyAdaptiveSize((byte) -122);
            }
            return;
          }
          if (this.field_e > GuestPlayPromptState.field_b) {
            OpenGlFoamWaterReflectionEffect.field_g = (this.field_e - GuestPlayPromptState.field_b) / 2;
          } else if (0 < this.field_e) {
            OpenGlFoamWaterReflectionEffect.field_g = 0;
          }
        } else if (SimpleDisplayAndRendererFeatureState.field_a <= 0) {
          this.field_b = false;
          if (this.field_b) {
            int fieldTemp$3 = this.field_j - 1;
            this.field_j = this.field_j - 1;
            if (0 < fieldTemp$3) {
              return;
            }
            this.field_j = this.field_f;
            if (NameBasedLoginCredentials.field_g < this.field_s) {
              this.field_b = false;
            } else {
              this.applyAdaptiveSize((byte) -122);
            }
            return;
          }
          if (this.field_e > GuestPlayPromptState.field_b) {
            OpenGlFoamWaterReflectionEffect.field_g = (this.field_e - GuestPlayPromptState.field_b) / 2;
          } else if (0 < this.field_e) {
            OpenGlFoamWaterReflectionEffect.field_g = 0;
          }
        } else {
          if (this.field_b) {
            int fieldTemp$2 = this.field_j - 1;
            this.field_j = this.field_j - 1;
            if (0 < fieldTemp$2) {
              return;
            }
            this.field_j = this.field_f;
            if (NameBasedLoginCredentials.field_g < this.field_s) {
              this.field_b = false;
            } else {
              this.applyAdaptiveSize((byte) -122);
            }
            return;
          }
          if (this.field_e > GuestPlayPromptState.field_b) {
            OpenGlFoamWaterReflectionEffect.field_g = (this.field_e - GuestPlayPromptState.field_b) / 2;
          } else {
            if (0 >= this.field_e) {
              if (this.field_t == GuestPlayPromptState.field_b &&
                this.field_h == ArchiveIndex.field_h) {
                return;
              }
              this.field_l.resizeViewport(this.field_h, false, this.field_t);
              return;
            }
            OpenGlFoamWaterReflectionEffect.field_g = 0;
          }
        }
        if (this.field_t != GuestPlayPromptState.field_b) {
          this.field_l.resizeViewport(this.field_h, false, this.field_t);
        } else if (this.field_h != ArchiveIndex.field_h) {
          this.field_l.resizeViewport(this.field_h, false, this.field_t);
        }
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    static {
        field_i = "Menu";
        field_g = "Achievements are awarded in classic mode only";
        field_k = new LoginIdentifierKind("email");
        field_m = 0;
    }
}
