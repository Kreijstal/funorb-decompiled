/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionInput {
    private int field_c;
    int field_e;
    boolean field_g;
    private int field_d;
    int field_f;
    private int field_a;
    private int field_h;
    static int[] field_b;
    private int field_j;
    static IntrusiveDeque field_i;

    final void handleArrowNavigation(int param0, byte param1) {
        int var3;
        var3 = -25 % ((30 - param1) / 45);
        this.field_h = 0;
        this.field_c = 0;
        this.field_j = 0;
        boolean decompiledFrameRemainder0 = true;
        if (this.field_a == 0) {
          if (AchievementArtwork.field_c != 96) {
            if (this.field_a != 0) {
              if (this.field_a == 0 &&
                AchievementArtwork.field_c == 97) {
                this.field_f = this.field_f + 1;
                if (this.field_f >= this.field_e) {
                  this.field_f = 0;
                }
                this.field_g = false;
              }
              if (0 == this.field_a) {
                if (AchievementArtwork.field_c != 98 &&
                  AchievementArtwork.field_c != 99) {
                  return;
                }
                this.field_g = false;
                if (this.field_f < 0) {
                  this.field_f = param0;
                }
              }
              return;
            }
            this.field_h = AchievementArtwork.field_c;
            if (this.field_a != 0) {
              if (0 == this.field_a) {
                if (AchievementArtwork.field_c != 98 &&
                  AchievementArtwork.field_c != 99) {
                  return;
                }
                this.field_g = false;
                if (this.field_f < 0) {
                  this.field_f = param0;
                }
              }
              return;
            }
            if (AchievementArtwork.field_c == 97) {
              this.field_f = this.field_f + 1;
              if (this.field_f >= this.field_e) {
                this.field_f = 0;
              }
              this.field_g = false;
            }
            if (0 != this.field_a) {
              return;
            }
            decompiledFrameRemainder0 = (AchievementArtwork.field_c != 98);
            if (decompiledFrameRemainder0) {
              if (AchievementArtwork.field_c != 99) {
                return;
              }
              this.field_g = false;
              if (this.field_f < 0) {
                this.field_f = param0;
              }
              return;
            }
          }
          if (decompiledFrameRemainder0) {
            if (this.field_f <= 0) {
              this.field_f = this.field_e;
            }
            this.field_g = false;
            this.field_f = this.field_f - 1;
          }
        }
        if (decompiledFrameRemainder0) {
          if (this.field_a == 0) {
            this.field_h = AchievementArtwork.field_c;
          }
          if (this.field_a == 0 &&
            AchievementArtwork.field_c == 97) {
            this.field_f = this.field_f + 1;
            if (this.field_f >= this.field_e) {
              this.field_f = 0;
            }
            this.field_g = false;
          }
          if (0 != this.field_a) {
            return;
          }
          if (AchievementArtwork.field_c != 98 &&
            AchievementArtwork.field_c != 99) {
            return;
          }
        }
        this.field_g = false;
        if (this.field_f >= 0) {
          return;
        }
        this.field_f = param0;
    }

    final void handleHorizontalNavigation(int param0) {
        this.field_j = 0;
        this.field_c = 0;
        this.field_h = 0;
        if (this.field_a == 0) {
          this.field_h = AchievementArtwork.field_c;
        }
        if (0 == this.field_a &&
          96 == AchievementArtwork.field_c) {
          if (this.field_f <= 0) {
            this.field_f = this.field_e;
          }
          this.field_g = false;
          this.field_f = this.field_f - 1;
        }
        if (param0 != ~this.field_a) {
          return;
        }
        if (97 != AchievementArtwork.field_c) {
          return;
        }
        this.field_f = this.field_f + 1;
        this.field_g = false;
        if (this.field_f < this.field_e) {
          return;
        }
        this.field_f = 0;
    }

    final void captureCurrentKey(int param0) {
        this.field_h = 0;
        this.field_c = 0;
        if (param0 == 50) {
          this.field_j = 0;
          if (this.field_a == 0) {
            this.field_h = AchievementArtwork.field_c;
          }
          return;
        }
    }

    final void handleVerticalNavigation(int param0) {
        int var2;
        int var2Lifetime1;
        this.field_j = 0;
        this.field_h = 0;
        this.field_c = 0;
        if (this.field_a != 0) {
          if (0 == this.field_a) {
            this.field_h = AchievementArtwork.field_c;
          }
          if (this.field_a == 0 &&
            99 == AchievementArtwork.field_c) {
            this.field_f = this.field_f + 1;
            this.field_g = false;
            if (this.field_f >= this.field_e) {
              this.field_f = 0;
            }
          }
        } else {
          if (AchievementArtwork.field_c != 98) {
            if (0 == this.field_a) {
              this.field_h = AchievementArtwork.field_c;
            }
            if (this.field_a == 0 &&
              99 == AchievementArtwork.field_c) {
              this.field_f = this.field_f + 1;
              this.field_g = false;
              if (this.field_f >= this.field_e) {
                this.field_f = 0;
              }
            }
          } else {
            if (this.field_f > 0) {
              this.field_f = this.field_f - 1;
              this.field_g = false;
              if (0 == this.field_a) {
                this.field_h = AchievementArtwork.field_c;
              }
              if (this.field_a == 0 &&
                99 == AchievementArtwork.field_c) {
                this.field_f = this.field_f + 1;
                this.field_g = false;
                if (this.field_f < this.field_e) {
                  var2 = -7 % ((-13 - param0) / 49);
                  return;
                }
                this.field_f = 0;
              }
            } else {
              this.field_f = this.field_e;
              this.field_f = this.field_f - 1;
              this.field_g = false;
              if (0 == this.field_a) {
                this.field_h = AchievementArtwork.field_c;
              }
              if (this.field_a == 0 &&
                99 == AchievementArtwork.field_c) {
                this.field_f = this.field_f + 1;
                this.field_g = false;
                if (this.field_f >= this.field_e) {
                  this.field_f = 0;
                }
              }
            }
          }
        }
        var2Lifetime1 = -7 % ((-13 - param0) / 49);
    }

    final boolean isClickOrConfirmRequested(byte param0) {
        if (param0 != -82) {
          this.field_c = 13;
          if (0 != this.field_c) {
            return true;
          }
          if (84 != this.field_h) {
            return this.field_h == 83 ? true : false;
          }
          return true;
        }
        if (0 != this.field_c) {
          return true;
        }
        if (84 == this.field_h) {
          return true;
        }
        if (this.field_h != 83) {
          return false;
        }
        return true;
    }

    final boolean isLeftPressed(int param0) {
        int var2 = 50 % ((0 - param0) / 55);
        return 96 == this.field_h ? true : false;
    }

    final boolean isEndPressed(int param0) {
        int var2 = -15 / ((57 - param0) / 54);
        return this.field_h == 103 ? true : false;
    }

    final boolean isNextOptionRequested(byte param0) {
        if (param0 < 16) {
          this.isClickOrConfirmRequested((byte) -22);
          if (this.field_j == 1) {
            return true;
          }
          if (this.field_h == 97) {
            return true;
          }
          if (this.field_h == 84) {
            return true;
          }
          if (this.field_h != 83) {
            return false;
          }
          return true;
        }
        if (this.field_j == 1) {
          return true;
        }
        if (this.field_h == 97) {
          return true;
        }
        if (this.field_h == 84) {
          return true;
        }
        if (this.field_h != 83) {
          return false;
        }
        return true;
    }

    final boolean isActivationRequested(int param0) {
        if (param0 != -748) {
          this.isRightPressed(-81);
          if (this.field_j != 0) {
            return true;
          }
          if (this.field_h != 84) {
            return this.field_h == 83 ? true : false;
          }
          return true;
        }
        if (this.field_j != 0) {
          return true;
        }
        if (this.field_h == 84) {
          return true;
        }
        if (this.field_h != 83) {
          return false;
        }
        return true;
    }

    final void resetPointerSelection(int param0, byte param1, boolean param2) {
        this.field_a = 0;
        this.field_g = param2 ? true : false;
        if (param1 != 3) {
          field_i = (IntrusiveDeque) null;
          if (this.field_g) {
            this.field_f = param0;
            return;
          }
          return;
        }
        if (!this.field_g) {
          return;
        }
        this.field_f = param0;
    }

    final void updatePointerSelection(int param0, int param1, int param2) {
        if (param1 >= this.field_e) {
          throw new IllegalArgumentException();
        }
        if (this.field_e <= param2) {
          throw new IllegalArgumentException();
        }
        this.field_h = 0;
        this.field_j = 0;
        this.field_c = 0;
        if (LevelArchiveSupport.field_f != 0) {
          this.field_d = ClientConnectionPhase.field_c;
          this.field_j = LevelArchiveSupport.field_f;
          this.field_c = LevelArchiveSupport.field_f;
          this.field_g = true;
          this.field_f = param2;
          this.field_a = LevelArchiveSupport.field_f;
        }
        if (this.field_a == 0) {
          if (LevelArchiveSupport.field_f == 0) {
            if (LoginPacketMethod.field_a != 0) {
              if (this.field_a == param0) {
                if (!this.field_g &&
                  !ArchiveSourceManager.field_o) {
                  return;
                }
                if (0 > param1) {
                  if (this.field_g) {
                    this.field_f = -1;
                  }
                } else {
                  if (param1 != this.field_f) {
                    this.field_g = true;
                    this.field_f = param1;
                  } else {
                    this.field_g = true;
                    this.field_f = param1;
                  }
                }
              }
              return;
            }
            this.field_a = 0;
          }
          if (this.field_a != param0) {
            return;
          }
          if (!this.field_g &&
            !ArchiveSourceManager.field_o) {
            return;
          }
          if (0 > param1) {
            if (!this.field_g) {
              return;
            }
            this.field_f = -1;
            return;
          }
          if (param1 != this.field_f) {
          }
          this.field_g = true;
          this.field_f = param1;
          return;
        }
        if (0 == LoginPacketMethod.field_a) {
          if (LevelArchiveSupport.field_f == 0) {
            if (LoginPacketMethod.field_a != 0) {
              if (this.field_a == param0) {
                if (!this.field_g &&
                  !ArchiveSourceManager.field_o) {
                  return;
                }
                if (0 > param1) {
                  if (this.field_g) {
                    this.field_f = -1;
                  }
                } else {
                  if (param1 != this.field_f) {
                    this.field_g = true;
                    this.field_f = param1;
                  } else {
                    this.field_g = true;
                    this.field_f = param1;
                  }
                }
              }
              return;
            }
            this.field_a = 0;
          }
          if (this.field_a != param0) {
            return;
          }
          if (!this.field_g &&
            !ArchiveSourceManager.field_o) {
            return;
          }
          if (0 > param1) {
            if (!this.field_g) {
              return;
            }
            this.field_f = -1;
            return;
          }
          if (param1 != this.field_f) {
          }
          this.field_g = true;
          this.field_f = param1;
          return;
        }
        if (this.field_d > 0) {
          this.field_d = this.field_d - 1;
          if (LevelArchiveSupport.field_f == 0 &&
            LoginPacketMethod.field_a == 0) {
            this.field_a = 0;
          }
          if (this.field_a != param0) {
            return;
          }
          if (!this.field_g &&
            !ArchiveSourceManager.field_o) {
            return;
          }
          if (0 > param1) {
            if (!this.field_g) {
              return;
            }
            this.field_f = -1;
            return;
          }
          if (param1 != this.field_f) {
          }
          this.field_g = true;
          this.field_f = param1;
          return;
        }
        this.field_d = ClientSocketSupport.field_e;
        this.field_j = this.field_a;
        this.field_d = this.field_d - 1;
        if (LevelArchiveSupport.field_f != 0) {
          if (this.field_a != param0) {
            return;
          }
          if (!this.field_g &&
            !ArchiveSourceManager.field_o) {
            return;
          }
          if (0 > param1) {
            if (!this.field_g) {
              return;
            }
            this.field_f = -1;
            return;
          }
          if (param1 == this.field_f) {
            this.field_g = true;
            this.field_f = param1;
            return;
          }
          this.field_g = true;
          this.field_f = param1;
          return;
        }
        if (LoginPacketMethod.field_a == 0) {
          this.field_a = 0;
        }
        if (this.field_a != param0) {
          return;
        }
        if (this.field_g ||
          ArchiveSourceManager.field_o) {
          if (0 > param1) {
            if (!this.field_g) {
              return;
            }
            this.field_f = -1;
            return;
          }
          if (param1 == this.field_f) {
            this.field_g = true;
            this.field_f = param1;
            return;
          }
          this.field_g = true;
          this.field_f = param1;
        }
    }

    final boolean isPointerHeld(int param0) {
        if (param0 != -14164) {
          return true;
        }
        return 0 != this.field_a ? true : false;
    }

    final boolean isHomePressed(boolean param0) {
        if (!param0) {
          return this.field_h == 102 ? true : false;
        }
        MenuSelectionInput.clearStaticReferences((byte) 15);
        return this.field_h == 102 ? true : false;
    }

    final void selectOption(int param0, int param1) {
        if (param1 != 100) {
          return;
        }
        if (this.field_a == 0) {
          this.field_g = false;
          this.field_f = param0;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -112) {
          return;
        }
        field_i = null;
        field_b = null;
    }

    final boolean isRightPressed(int param0) {
        if (param0 < 84) {
          return false;
        }
        return this.field_h == 97 ? true : false;
    }

    final boolean isPreviousOptionRequested(int param0) {
        if (param0 != -85) {
          return true;
        }
        if (this.field_j == 2) {
          return true;
        }
        if (this.field_h != 96) {
          return false;
        }
        return true;
    }

    final void initializeSelection(int param0, int param1, boolean param2, int param3) {
        this.field_a = 0;
        int var5 = -77 % ((param3 - 1) / 39);
        this.field_g = param2 ? true : false;
        if (this.field_g) {
          this.field_f = param1;
          return;
        }
        this.field_f = param0;
    }

    MenuSelectionInput(int param0) {
        this.field_f = 0;
        this.field_g = false;
        this.field_e = param0;
    }

    static {
        field_b = new int[]{100, 10, 45, 20, 20, 3200, 1, 50, 20, 50, 200, 10000, 80, 50, 65, 40, 65, 10000, 15000, 150, 50, 50, 150, 100, 100, 200, 150, 175, 100, 50, 50, 100, 100, 100, 100, 100, 2400, 20, 15, 30, 4, 40, 200, 200, 500, 500, 50, 45, 1, 1, 1, 20, 20, 20, 20, 20, 1, 1, 1, 45, 45, 80, 80, 130, 1, 250, 50, 150, 200, 100, 100, 200, 150, 175, 100, 50, 50};
        field_i = new IntrusiveDeque();
    }
}
