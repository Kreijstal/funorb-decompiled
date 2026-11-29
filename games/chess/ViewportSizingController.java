/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private int field_x;
    static String field_l;
    static boolean field_n;
    private int field_u;
    static String field_e;
    private int field_r;
    private int field_w;
    private int field_h;
    private boolean field_c;
    static byte[][] field_y;
    private int field_i;
    private int field_o;
    private float field_d;
    static String field_a;
    private int field_s;
    private int field_t;
    static String field_q;
    static String field_z;
    private int field_v;
    private ViewportResizeListener field_f;
    static String field_g;
    static String field_k;
    private int field_A;
    private int field_p;
    private int field_j;
    private int field_b;
    private int field_m;

    public static void clearViewportStaticReferences(int param0) {
        field_e = null;
        if (param0 == 0) {
          field_q = null;
          field_z = null;
          field_a = null;
          field_l = null;
          field_g = null;
          field_k = null;
          field_y = (byte[][]) null;
          return;
        }
        ViewportSizingController.readServiceResponse((byte) 88);
        field_q = null;
        field_z = null;
        field_a = null;
        field_l = null;
        field_g = null;
        field_k = null;
        field_y = (byte[][]) null;
    }

    private final void applyAdaptiveSize(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var4Lifetime1;
        int var4Lifetime2;
        var5 = Chess.field_G;
        var2 = this.field_p;
        var3 = this.field_h;
        if (param0 == -21187) {
          if (!this.canUseAdaptiveSize(-1)) {
            this.field_c = false;
            return;
          }
          if (this.field_o < var3) {
            var3 = this.field_o;
            if (var2 <= this.field_m) {
              if (var2 < this.field_i) {
                var2 = this.field_i;
              }
            } else {
              var2 = this.field_m;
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
            if (DisplayMode.field_c != var2) {
              this.field_f.resizeViewport(var3, var2, (byte) 91);
            } else {
              if (var3 != LogoMeshData.field_O) {
                this.field_f.resizeViewport(var3, var2, (byte) 91);
              }
            }
          } else {
            if (this.field_v > var3) {
              var3 = this.field_v;
            }
            if (var2 > this.field_m) {
              var2 = this.field_m;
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
              if (DisplayMode.field_c != var2) {
                this.field_f.resizeViewport(var3, var2, (byte) 91);
              } else {
                if (var3 != LogoMeshData.field_O) {
                  this.field_f.resizeViewport(var3, var2, (byte) 91);
                }
              }
            } else {
              if (var2 < this.field_i) {
                var2 = this.field_i;
              }
              boolean decompiledFrameRemainder0 = true;
              if (this.field_d > 0.0f) {
                var4 = (int)((float)var3 * this.field_d + 0.5f);
                if (var2 < var4) {
                  var3 = (int)((float)var2 / this.field_d);
                } else {
                  if (var4 < var2) {
                    var2 = var4;
                    if (DisplayMode.field_c != var2) {
                      this.field_f.resizeViewport(var3, var2, (byte) 91);
                    } else {
                      if (var3 != LogoMeshData.field_O) {
                        this.field_f.resizeViewport(var3, var2, (byte) 91);
                      }
                    }
                    decompiledFrameRemainder0 = false;
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                if (DisplayMode.field_c == var2 &&
                  var3 == LogoMeshData.field_O) {
                  if (0 >= this.field_p) {
                    return;
                  }
                  ConfirmedEmailAvailabilityValidator.field_p = (-DisplayMode.field_c + this.field_p) / 2;
                  return;
                }
                this.field_f.resizeViewport(var3, var2, (byte) 91);
              }
            }
          }
          if (0 < this.field_p) {
            ConfirmedEmailAvailabilityValidator.field_p = (-DisplayMode.field_c + this.field_p) / 2;
          }
          return;
        }
        this.applyAdaptiveSize(47);
        if (!this.canUseAdaptiveSize(-1)) {
          this.field_c = false;
          return;
        }
        if (this.field_o < var3) {
          var3 = this.field_o;
          if (var2 <= this.field_m) {
            if (var2 < this.field_i) {
              var2 = this.field_i;
            }
          } else {
            var2 = this.field_m;
          }
          if (this.field_d > 0.0f) {
            var4Lifetime1 = (int)((float)var3 * this.field_d + 0.5f);
            if (var2 < var4Lifetime1) {
              var3 = (int)((float)var2 / this.field_d);
            } else {
              if (var4Lifetime1 < var2) {
                var2 = var4Lifetime1;
              }
            }
          }
          if (DisplayMode.field_c != var2) {
            this.field_f.resizeViewport(var3, var2, (byte) 91);
          } else {
            if (var3 != LogoMeshData.field_O) {
              this.field_f.resizeViewport(var3, var2, (byte) 91);
            }
          }
          if (0 < this.field_p) {
            ConfirmedEmailAvailabilityValidator.field_p = (-DisplayMode.field_c + this.field_p) / 2;
          }
          return;
        }
        if (this.field_v > var3) {
          var3 = this.field_v;
        }
        if (var2 > this.field_m) {
          var2 = this.field_m;
          if (this.field_d > 0.0f) {
            var4Lifetime2 = (int)((float)var3 * this.field_d + 0.5f);
            if (var2 < var4Lifetime2) {
              var3 = (int)((float)var2 / this.field_d);
            } else {
              if (var4Lifetime2 < var2) {
                var2 = var4Lifetime2;
              }
            }
          }
        } else {
          if (var2 < this.field_i) {
            var2 = this.field_i;
          }
          if (this.field_d > 0.0f) {
            var4Lifetime2 = (int)((float)var3 * this.field_d + 0.5f);
            if (var2 < var4Lifetime2) {
              var3 = (int)((float)var2 / this.field_d);
            } else {
              if (var4Lifetime2 < var2) {
                var2 = var4Lifetime2;
                if (DisplayMode.field_c != var2) {
                  this.field_f.resizeViewport(var3, var2, (byte) 91);
                  if (0 < this.field_p) {
                    ConfirmedEmailAvailabilityValidator.field_p = (-DisplayMode.field_c + this.field_p) / 2;
                  }
                  return;
                }
                if (var3 != LogoMeshData.field_O) {
                  this.field_f.resizeViewport(var3, var2, (byte) 91);
                }
                if (0 >= this.field_p) {
                  return;
                }
                ConfirmedEmailAvailabilityValidator.field_p = (-DisplayMode.field_c + this.field_p) / 2;
                return;
              }
            }
          }
        }
        if (DisplayMode.field_c != var2) {
          this.field_f.resizeViewport(var3, var2, (byte) 91);
        } else {
          if (var3 != LogoMeshData.field_O) {
            this.field_f.resizeViewport(var3, var2, (byte) 91);
          }
        }
        if (0 >= this.field_p) {
          return;
        }
        ConfirmedEmailAvailabilityValidator.field_p = (-DisplayMode.field_c + this.field_p) / 2;
    }

    final void setRequestedSize(int param0, int param1, int param2) {
        int var4 = -25 % ((param1 + 8) / 63);
        this.field_p = param0;
        this.field_h = param2;
    }

    final void updateViewport(int param0) {
        int fieldTemp$0 = 0;
        if (null != StripedProgressWidget.field_R) {
          return;
        }
        if (AudioAndLogoMaterialSupport.field_d <= param0) {
          this.field_c = false;
        }
        if (this.field_c) {
          fieldTemp$0 = this.field_u - 1;
          this.field_u = this.field_u - 1;
          if (fieldTemp$0 > 0) {
            return;
          }
          this.field_u = this.field_b;
          if (this.field_j > BirthDateChatEnableForm.field_K) {
            this.field_c = false;
          } else {
            this.applyAdaptiveSize(-21187);
          }
          return;
        }
        if (DisplayMode.field_c < this.field_p) {
          ConfirmedEmailAvailabilityValidator.field_p = (this.field_p - DisplayMode.field_c) / 2;
        } else {
          if (0 < this.field_p) {
            ConfirmedEmailAvailabilityValidator.field_p = 0;
          }
        }
        if (DisplayMode.field_c == this.field_r &&
          this.field_s == LogoMeshData.field_O) {
          return;
        }
        this.field_f.resizeViewport(this.field_s, this.field_r, (byte) -9);
    }

    final void restoreWindowedSize(byte param0) {
        int var2 = -66 % ((param0 + 15) / 58);
        this.field_f.resizeViewport(this.field_A, this.field_t, (byte) -100);
    }

    final FullscreenFocusCanvas enterFullscreen(byte param0) {
        FullscreenFocusCanvas var2 = null;
        this.field_A = LogoMeshData.field_O;
        this.field_t = DisplayMode.field_c;
        this.field_f.resizeViewport(this.field_x, this.field_w, (byte) -101);
        if (param0 == 101) {
          ArchiveLoadingTask.field_a = false;
          var2 = LogoMaterialRecord.createFullscreenCanvas(0, this.field_x, 0, 66, this.field_w, MatchingFieldValidator.field_l);
          if (var2 == null) {
            this.restoreWindowedSize((byte) -104);
          }
          return var2;
        }
        return (FullscreenFocusCanvas) null;
    }

    final static void readServiceResponse(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        HighscoreAndSpriteSupport var4_ref_om = null;
        Object var5 = null;
        int var6 = 0;
        ProgressReplyAndPointerSupport var8 = null;
        BitPacketBuffer var9 = null;
        byte[] var13 = null;
        var6 = Chess.field_G;
        try {
          var9 = GameConnectionStage.field_h;
          if (param0 != 84) {
            ViewportSizingController.readServiceResponse((byte) -2);
          }
          var2 = var9.readUnsignedByte(param0 ^ -46);
          if (var2 == 0) {
            var8 = (ProgressReplyAndPointerSupport) (TextFieldValidator.field_h.beginBackward(param0 ^ -18154));
            if (var8 == null) {
              ImageProducerRasterBuffer.closeLobbySocket(65280);
              return;
            }
            var4 = var9.readUnsignedByte(-89);
            if (var4 != 0) {
              var13 = new byte[var4];
              var9.readBytes(var4, (byte) 123, var13, 0);
            } else {
              var5 = null;
            }
            var9.position = var9.position + 4;
            if (!var9.verifyCrc32(-114)) {
              ImageProducerRasterBuffer.closeLobbySocket(param0 ^ 65364);
              return;
            }
            var8.unlink(-2193);
          } else {
            if (var2 == 1) {
              var3 = var9.readInt((byte) -117);
              var4_ref_om = (HighscoreAndSpriteSupport) (ClientErrorAndIgnoreListSupport.field_c.beginBackward(-18110));
              while (var4_ref_om != null) {
                if (var3 != var4_ref_om.field_k) {
                  var4_ref_om = (HighscoreAndSpriteSupport) (ClientErrorAndIgnoreListSupport.field_c.nextBackward((byte) -125));
                  continue;
                }
                break;
              }
              if (var4_ref_om == null) {
                ImageProducerRasterBuffer.closeLobbySocket(65280);
                return;
              }
              var4_ref_om.unlink(-2193);
              return;
            }
            ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "A1: " + DisplayMode.formatIncomingPacketDiagnostic((byte) -124));
            ImageProducerRasterBuffer.closeLobbySocket(65280);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "gg.F(" + param0 + ')');
        }
    }

    final boolean canUseAdaptiveSize(int param0) {
        if (param0 != -1) {
          this.field_h = 77;
          if (this.field_j > BirthDateChatEnableForm.field_K) {
            return false;
          }
          if (0 < AudioAndLogoMaterialSupport.field_d) {
            return true;
          }
          return false;
        }
        if (this.field_j > BirthDateChatEnableForm.field_K) {
          return false;
        }
        if (0 < AudioAndLogoMaterialSupport.field_d) {
          return true;
        }
        return false;
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    static {
        field_l = "The following settings need to be changed:  ";
        field_g = "Friends";
        field_z = "This entry doesn't match";
        field_k = "Press ESC for options";
        field_q = "Connection restored.";
        field_e = "To Customer Support";
    }
}
