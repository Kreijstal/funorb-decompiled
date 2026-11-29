/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionInput {
    private int field_h;
    static int[] field_l;
    int field_k;
    private int field_j;
    static boolean field_c;
    private int field_b;
    private boolean field_d;
    static int field_g;
    static RgbSprite field_e;
    static int field_f;
    private int field_a;
    static String field_i;
    int field_m;

    final void handleArrowNavigation(int param0, boolean param1) {
        this.field_b = 0;
        this.field_j = 0;
        if (0 != this.field_a) {
          if (!param1) {
            this.selectOption(-102, (byte) 70);
            if (this.field_a == 0 &&
              FireworkParticle.field_a == 96) {
              if (this.field_k <= 0) {
                this.field_k = this.field_m;
              }
              this.field_d = false;
              this.field_k = this.field_k - 1;
            }
            if (this.field_a == 0 &&
              97 == FireworkParticle.field_a) {
              this.field_k = this.field_k + 1;
              if (this.field_m <= this.field_k) {
                this.field_k = 0;
              }
              this.field_d = false;
            }
            if (0 == this.field_a) {
              if (FireworkParticle.field_a != 98 &&
                FireworkParticle.field_a != 99) {
                return;
              }
              this.field_d = false;
              if (this.field_k < 0) {
                this.field_k = param0;
              }
            }
            return;
          }
          if (this.field_a == 0) {
            if (FireworkParticle.field_a != 96) {
              if (this.field_a == 0 &&
                97 == FireworkParticle.field_a) {
                this.field_k = this.field_k + 1;
                if (this.field_m <= this.field_k) {
                  this.field_k = 0;
                }
                this.field_d = false;
              }
              if (0 == this.field_a) {
                if (FireworkParticle.field_a != 98 &&
                  FireworkParticle.field_a != 99) {
                  return;
                }
                this.field_d = false;
                if (this.field_k < 0) {
                  this.field_k = param0;
                }
              }
              return;
            }
            if (this.field_k <= 0) {
              this.field_k = this.field_m;
            }
            this.field_d = false;
            this.field_k = this.field_k - 1;
          }
          if (this.field_a == 0 &&
            97 == FireworkParticle.field_a) {
            this.field_k = this.field_k + 1;
            if (this.field_m > this.field_k) {
              this.field_d = false;
              if (0 == this.field_a) {
                if (FireworkParticle.field_a != 98 &&
                  FireworkParticle.field_a != 99) {
                  return;
                }
                this.field_d = false;
                if (this.field_k < 0) {
                  this.field_k = param0;
                }
              }
              return;
            }
            this.field_k = 0;
            this.field_d = false;
            if (0 == this.field_a) {
              if (FireworkParticle.field_a != 98 &&
                FireworkParticle.field_a != 99) {
                return;
              }
              this.field_d = false;
              if (this.field_k < 0) {
                this.field_k = param0;
              }
            }
            return;
          }
        } else {
          this.field_j = FireworkParticle.field_a;
          if (!param1) {
            this.selectOption(-102, (byte) 70);
            if (this.field_a != 0) {
              if (this.field_a == 0 &&
                97 == FireworkParticle.field_a) {
                this.field_k = this.field_k + 1;
                if (this.field_m <= this.field_k) {
                  this.field_k = 0;
                }
                this.field_d = false;
              }
              if (0 == this.field_a) {
                if (FireworkParticle.field_a != 98 &&
                  FireworkParticle.field_a != 99) {
                  return;
                }
                this.field_d = false;
                if (this.field_k < 0) {
                  this.field_k = param0;
                }
              }
              return;
            }
            if (FireworkParticle.field_a == 96) {
              if (this.field_k <= 0) {
                this.field_k = this.field_m;
              }
              this.field_d = false;
              this.field_k = this.field_k - 1;
            }
            if (this.field_a == 0 &&
              97 == FireworkParticle.field_a) {
              this.field_k = this.field_k + 1;
              if (this.field_m <= this.field_k) {
                this.field_k = 0;
              }
              this.field_d = false;
            }
            if (0 == this.field_a) {
              if (FireworkParticle.field_a != 98 &&
                FireworkParticle.field_a != 99) {
                return;
              }
              this.field_d = false;
              if (this.field_k < 0) {
                this.field_k = param0;
              }
            }
            return;
          }
          if (this.field_a == 0) {
            if (FireworkParticle.field_a != 96) {
              if (this.field_a == 0 &&
                97 == FireworkParticle.field_a) {
                this.field_k = this.field_k + 1;
                if (this.field_m <= this.field_k) {
                  this.field_k = 0;
                }
                this.field_d = false;
              }
              if (0 != this.field_a) {
                return;
              }
              if (FireworkParticle.field_a != 98 &&
                FireworkParticle.field_a != 99) {
                return;
              }
              this.field_d = false;
              if (this.field_k >= 0) {
                return;
              }
              this.field_k = param0;
              return;
            }
            if (this.field_k <= 0) {
              this.field_k = this.field_m;
            }
            this.field_d = false;
            this.field_k = this.field_k - 1;
          }
          if (this.field_a == 0 &&
            97 == FireworkParticle.field_a) {
            this.field_k = this.field_k + 1;
            if (this.field_m <= this.field_k) {
              this.field_k = 0;
            }
            this.field_d = false;
            if (0 != this.field_a) {
              return;
            }
            if (FireworkParticle.field_a != 98 &&
              FireworkParticle.field_a != 99) {
              return;
            }
            this.field_d = false;
            if (this.field_k >= 0) {
              return;
            }
            this.field_k = param0;
            return;
          }
        }
        if (0 != this.field_a) {
          return;
        }
        if (FireworkParticle.field_a != 98 &&
          FireworkParticle.field_a != 99) {
          return;
        }
        this.field_d = false;
        if (this.field_k >= 0) {
          return;
        }
        this.field_k = param0;
    }

    final void updatePointerSelection(int param0, int param1, int param2) {
        if (this.field_m <= param2) {
          throw new IllegalArgumentException();
        }
        if (this.field_m <= param1) {
          throw new IllegalArgumentException();
        }
        this.field_j = 0;
        this.field_b = 0;
        if (ProxySocketConnector.field_r == 0) {
          if (this.field_a != 0 &&
            LoginCredentials.field_f != 0) {
            if (this.field_h <= 0) {
              this.field_h = UiComponent.field_k;
            }
            this.field_h = this.field_h - 1;
          }
          if (ProxySocketConnector.field_r == 0) {
            if (0 != LoginCredentials.field_f) {
              if (this.field_a == 0 && (this.field_d ||
                field_c)) {
                if (0 > param2) {
                  if (this.field_d) {
                    this.field_k = -1;
                  }
                } else {
                  if (param2 != this.field_k) {
                    this.field_d = true;
                    this.field_k = param2;
                  } else {
                    this.field_d = true;
                    this.field_k = param2;
                  }
                }
              }
              if (param0 < 55) {
                this.handleVerticalNavigation(94);
              }
              return;
            }
            this.field_a = 0;
          }
          if (this.field_a == 0) {
            if (!this.field_d &&
              !field_c) {
              if (param0 < 55) {
                this.handleVerticalNavigation(94);
              }
              return;
            }
            if (0 <= param2) {
              if (param2 != this.field_k) {
              }
              this.field_d = true;
              this.field_k = param2;
              if (param0 < 55) {
                this.handleVerticalNavigation(94);
              }
              return;
            }
            if (!this.field_d) {
              if (param0 < 55) {
                this.handleVerticalNavigation(94);
              }
              return;
            }
            this.field_k = -1;
          }
        } else {
          this.field_h = RecentAwardUnlock.field_p;
          this.field_a = ProxySocketConnector.field_r;
          this.field_b = ProxySocketConnector.field_r;
          this.field_k = param1;
          this.field_d = true;
          if (this.field_a == 0) {
            boolean decompiledFrameRemainder2 = true;
            if (ProxySocketConnector.field_r == 0) {
              if (0 != LoginCredentials.field_f) {
                if (this.field_a == 0 && (this.field_d ||
                  field_c)) {
                  if (0 > param2) {
                    if (this.field_d) {
                      this.field_k = -1;
                    }
                  } else {
                    if (param2 != this.field_k) {
                      this.field_d = true;
                      this.field_k = param2;
                    } else {
                      this.field_d = true;
                      this.field_k = param2;
                    }
                  }
                }
                decompiledFrameRemainder2 = false;
              }
              else {
                this.field_a = 0;
              }
            }
            if (decompiledFrameRemainder2) {
              if (this.field_a != 0) {
                if (param0 >= 55) {
                  return;
                }
                this.handleVerticalNavigation(94);
                return;
              }
              boolean decompiledFrameRemainder1 = true;
              if (this.field_d) {
                if (0 <= param2) {
                  if (param2 != this.field_k) {
                  }
                  this.field_d = true;
                  this.field_k = param2;
                  decompiledFrameRemainder1 = false;
                }
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameRemainder1 = (this.field_d))) {
                  this.field_k = -1;
                  if (param0 >= 55) {
                    return;
                  }
                  this.handleVerticalNavigation(94);
                  return;
                }
              }
              if (decompiledFrameRemainder1) {
                boolean decompiledFrameRemainder0 = true;
                if (field_c) {
                  if ((0 > param2) &&
                    (decompiledFrameRemainder0 = (this.field_d))) {
                    this.field_k = -1;
                    if (param0 >= 55) {
                      return;
                    }
                    this.handleVerticalNavigation(94);
                    return;
                  }
                  if (decompiledFrameRemainder0) {
                    if (param2 != this.field_k) {
                    }
                    this.field_d = true;
                    this.field_k = param2;
                  }
                }
              }
            }
            if (param0 < 55) {
              this.handleVerticalNavigation(94);
            }
            return;
          }
          if (LoginCredentials.field_f != 0) {
            if (this.field_h <= 0) {
              this.field_h = UiComponent.field_k;
            }
            this.field_h = this.field_h - 1;
          }
          if (ProxySocketConnector.field_r == 0) {
            if (0 != LoginCredentials.field_f) {
              if (this.field_a == 0 && (this.field_d ||
                field_c)) {
                if (0 > param2) {
                  if (!this.field_d) {
                    if (param0 < 55) {
                      this.handleVerticalNavigation(94);
                    }
                    return;
                  }
                  this.field_k = -1;
                } else {
                  if (param2 != this.field_k) {
                    this.field_d = true;
                    this.field_k = param2;
                  } else {
                    this.field_d = true;
                    this.field_k = param2;
                  }
                }
              }
              if (param0 >= 55) {
                return;
              }
              this.handleVerticalNavigation(94);
              return;
            }
            this.field_a = 0;
          }
          if (this.field_a == 0) {
            if (this.field_d) {
              if (0 > param2) {
                if (this.field_d) {
                  this.field_k = -1;
                }
              } else {
                if (param2 != this.field_k) {
                }
                this.field_d = true;
                this.field_k = param2;
              }
            } else {
              if (field_c) {
                if (0 > param2) {
                  if (this.field_d) {
                    this.field_k = -1;
                  }
                } else {
                  if (param2 != this.field_k) {
                  }
                  this.field_d = true;
                  this.field_k = param2;
                }
              }
            }
          }
        }
        if (param0 >= 55) {
          return;
        }
        this.handleVerticalNavigation(94);
    }

    final void selectOption(int param0, byte param1) {
        if (this.field_a == 0) {
          this.field_k = param0;
          this.field_d = false;
        }
        if (param1 < -78) {
          return;
        }
        this.handleArrowNavigation(61, true);
    }

    public static void clearMenuStaticReferences(int param0) {
        field_l = null;
        field_e = null;
        field_i = null;
        if (param0 != 0) {
          MenuSelectionInput.clearStaticReferences(-80);
        }
    }

    final void handleVerticalNavigation(int param0) {
        this.field_j = param0;
        this.field_b = 0;
        if (this.field_a == 0) {
          this.field_j = FireworkParticle.field_a;
        }
        if (this.field_a == 0 &&
          FireworkParticle.field_a == 98) {
          if (this.field_k <= 0) {
            this.field_k = this.field_m;
          }
          this.field_d = false;
          this.field_k = this.field_k - 1;
        }
        if (this.field_a != 0) {
          return;
        }
        if (FireworkParticle.field_a != 99) {
          return;
        }
        this.field_k = this.field_k + 1;
        if (this.field_k >= this.field_m) {
          this.field_k = 0;
        }
        this.field_d = false;
    }

    final boolean isActivationRequested(int param0) {
        int var2 = -120 % ((45 - param0) / 57);
        if (this.field_b != 0) {
          return true;
        }
        if (this.field_j == 84) {
          return true;
        }
        if (this.field_j != 83) {
          return false;
        }
        return true;
    }

    final boolean isHomePressed(int param0) {
        int var2 = 27 / ((17 - param0) / 62);
        return this.field_j == 102 ? true : false;
    }

    final static boolean areButtonAssetsReady(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, boolean param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0.ensureIndexLoaded((byte) -121) &&
            param0.tryLoadGroupByName("commonui", -95)) {
            if (!param1.ensureIndexLoaded((byte) -126)) {
              return false;
            }
            if (!param1.tryLoadGroupByName("commonui", -109)) {
              return false;
            }
            if (!param3) {
              MenuSelectionInput.clearMenuStaticReferences(-93);
            }
            if (param2.ensureIndexLoaded((byte) -125) &&
              param2.tryLoadGroupByName("button.gif", -101)) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("pl.R(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(')').toString());
        }
    }

    final void handleHorizontalNavigation(int param0) {
        this.field_b = 0;
        this.field_j = 0;
        if (param0 > -2) {
          field_c = false;
        }
        if (0 == this.field_a) {
          this.field_j = FireworkParticle.field_a;
        }
        if (0 == this.field_a &&
          FireworkParticle.field_a == 96) {
          if (this.field_k <= 0) {
            this.field_k = this.field_m;
          }
          this.field_k = this.field_k - 1;
          this.field_d = false;
        }
        if (this.field_a != 0) {
          return;
        }
        if (FireworkParticle.field_a != 97) {
          return;
        }
        this.field_k = this.field_k + 1;
        if (this.field_m <= this.field_k) {
          this.field_k = 0;
        }
        this.field_d = false;
    }

    final boolean isPointerHeld(boolean param0) {
        if (param0) {
          return false;
        }
        return this.field_a != 0 ? true : false;
    }

    final boolean isRightPressed(int param0) {
        if (param0 == -23670) {
          return this.field_j == 97 ? true : false;
        }
        this.initializeSelection(23, 68, true, 121);
        return this.field_j == 97 ? true : false;
    }

    final static int parseDecimalInt(CharSequence param0, int param1) {
        RuntimeException var2 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -9816) {
            MenuSelectionInput.drawAnimatedTileMarker(83, 14, 100);
          }
          stackIn_3_0 = FramedCheckboxPainter.parseIntInRadix(10, 110, true, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("pl.I(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean isEndPressed(byte param0) {
        if (param0 != -29) {
          return true;
        }
        return this.field_j == 103 ? true : false;
    }

    final static void clearStaticReferences(int param0) {
        if (param0 < 60) {
          field_i = (String) null;
        }
    }

    final boolean isLeftPressed(int param0) {
        if (param0 == 96) {
          return this.field_j == 96 ? true : false;
        }
        this.field_a = 48;
        return this.field_j == 96 ? true : false;
    }

    final static void drawAnimatedTileMarker(int param0, int param1, int param2) {
        param0 = param0 * 16;
        param2 = param2 * 16;
        SoftwareRasterizer.saveClip(TriangleMesh.field_R);
        int var3 = PacketBuffer.field_j * 2 % 16;
        SoftwareRasterizer.setClip(var3 + param2, param0 - 4, 16 + (param2 + var3), 16 + param0);
        SoftwareRasterizer.drawCircleOutline(var3 + param2, 4 + param0, 8, 13421632);
        SoftwareRasterizer.restoreClip(TriangleMesh.field_R);
        if (param1 <= -63) {
          return;
        }
        MenuSelectionInput.clearMenuStaticReferences(47);
    }

    final void captureCurrentKey(int param0) {
        this.field_b = 0;
        if (param0 == -13093) {
          this.field_j = 0;
          if (this.field_a == 0) {
            this.field_j = FireworkParticle.field_a;
          }
          return;
        }
        this.handleVerticalNavigation(-126);
        this.field_j = 0;
        if (this.field_a == 0) {
          this.field_j = FireworkParticle.field_a;
        }
    }

    final void initializeSelection(int param0, int param1, boolean param2, int param3) {
        this.field_a = 0;
        this.field_d = param2 ? true : false;
        if (!this.field_d) {
          this.field_k = param1;
          if (param3 >= -58) {
            this.isActivationRequested(-3);
            return;
          }
          return;
        }
        this.field_k = param0;
        if (param3 >= -58) {
          this.isActivationRequested(-3);
          return;
        }
    }

    MenuSelectionInput(int param0) {
        this.field_k = 0;
        this.field_d = false;
        this.field_m = param0;
    }

    static {
        field_c = false;
        field_i = "<%0>Water:<%1> fleas can't swim, so make sure they stay out of any water.";
        field_l = new int[]{41, 30};
        field_f = 0;
    }
}
