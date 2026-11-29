/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionInput {
    private int field_b;
    private boolean field_g;
    static MidiPcmStream field_c;
    private int field_d;
    static LoginDialogSupport field_a;
    int field_i;
    int field_h;
    private int field_k;
    private int field_l;
    static IntrusiveDeque field_f;
    static AsyncUrlDownload field_e;
    static int field_j;

    final static void detectMaximumHeapMiB(int param0) {
        try {
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          try {
            if (param0 <= 80) {
              return;
            }
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 == null) {
              return;
            }
            try {
              var2 = Runtime.getRuntime();
              var4 = (Object[]) null;
              var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
              PacketBuffer.field_f = (int)(var3.longValue() / 1048576L) + 1;
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
              return;
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean isEndPressed(boolean param0) {
        if (!param0) {
          return 103 == this.field_k ? true : false;
        }
        field_c = (MidiPcmStream) null;
        return 103 == this.field_k ? true : false;
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_e = null;
          field_f = null;
          field_c = null;
          field_a = null;
          return;
        }
        field_e = (AsyncUrlDownload) null;
        field_e = null;
        field_f = null;
        field_c = null;
        field_a = null;
    }

    final void handleVerticalNavigation(byte param0) {
        this.field_k = 0;
        this.field_d = 0;
        if (this.field_b == 0) {
          this.field_k = RegistrationAgreementPane.field_K;
          if (this.field_b != 0) {
            if (this.field_b != 0) {
              if (param0 == -74) {
                return;
              }
              this.isActivationRequested((byte) 14);
              return;
            }
            if (RegistrationAgreementPane.field_K != 99) {
              if (param0 != -74) {
                this.isActivationRequested((byte) 14);
                return;
              }
              return;
            }
            this.field_h = this.field_h + 1;
            if (this.field_h >= this.field_i) {
              this.field_h = 0;
            }
            this.field_g = false;
            if (param0 != -74) {
              this.isActivationRequested((byte) 14);
              return;
            }
            return;
          }
          if (RegistrationAgreementPane.field_K == 98) {
            if (this.field_h <= 0) {
              this.field_h = this.field_i;
            }
            this.field_h = this.field_h - 1;
            this.field_g = false;
          }
          if (this.field_b != 0) {
            if (param0 != -74) {
              this.isActivationRequested((byte) 14);
              return;
            }
            return;
          }
          if (RegistrationAgreementPane.field_K == 99) {
            this.field_h = this.field_h + 1;
            if (this.field_h >= this.field_i) {
              this.field_h = 0;
            }
            this.field_g = false;
          }
          if (param0 != -74) {
            this.isActivationRequested((byte) 14);
            return;
          }
          return;
        }
        if (this.field_b == 0) {
          if (RegistrationAgreementPane.field_K != 98) {
            if (this.field_b == 0 &&
              RegistrationAgreementPane.field_K == 99) {
              this.field_h = this.field_h + 1;
              if (this.field_h >= this.field_i) {
                this.field_h = 0;
              }
              this.field_g = false;
            }
            if (param0 != -74) {
              this.isActivationRequested((byte) 14);
              return;
            }
            return;
          }
          if (this.field_h <= 0) {
            this.field_h = this.field_i;
          }
          this.field_h = this.field_h - 1;
          this.field_g = false;
        }
        if (this.field_b == 0 &&
          RegistrationAgreementPane.field_K == 99) {
          this.field_h = this.field_h + 1;
          if (this.field_h >= this.field_i) {
            this.field_h = 0;
          }
          this.field_g = false;
        }
        if (param0 != -74) {
          this.isActivationRequested((byte) 14);
          return;
        }
    }

    final boolean isRightPressed(byte param0) {
        int var2 = -37 / ((75 - param0) / 42);
        return this.field_k == 97 ? true : false;
    }

    final boolean isActivationRequested(byte param0) {
        if (param0 != -1) {
          this.field_h = -91;
          if (0 != this.field_d) {
            return true;
          }
          if (this.field_k != 84) {
            return this.field_k == 83 ? true : false;
          }
          return true;
        }
        if (0 != this.field_d) {
          return true;
        }
        if (this.field_k == 84) {
          return true;
        }
        if (this.field_k != 83) {
          return false;
        }
        return true;
    }

    final static boolean hasOpenModalDialog(int param0) {
        int var1 = 64 % ((-35 - param0) / 46);
        if (null == ConfirmedEmailAvailabilityValidator.field_n) {
          return false;
        }
        if (ConfirmedEmailAvailabilityValidator.field_n.getTopOpenDialog(3469) != null) {
          return true;
        }
        return false;
    }

    final void selectOption(int param0, int param1) {
        if (this.field_b == 0) {
          this.field_h = param1;
          this.field_g = false;
          if (param0 != 0) {
            field_f = (IntrusiveDeque) null;
            return;
          }
          return;
        }
        if (param0 == 0) {
          return;
        }
        field_f = (IntrusiveDeque) null;
    }

    final void updatePointerSelection(int param0, int param1, int param2) {
        if (this.field_i <= param2) {
          throw new IllegalArgumentException();
        }
        if (param0 >= this.field_i) {
          throw new IllegalArgumentException();
        }
        this.field_k = 0;
        this.field_d = 0;
        if (ChatAndAccountNameSupport.field_e != 0) {
          this.field_d = ChatAndAccountNameSupport.field_e;
          this.field_b = ChatAndAccountNameSupport.field_e;
          this.field_h = param0;
          this.field_l = AppletRuntimeState.field_c;
          this.field_g = true;
        }
        if (this.field_b == 0) {
          if (~ChatAndAccountNameSupport.field_e == param1) {
            if (CheckboxWidget.field_G != 0) {
              if (this.field_b == 0) {
                if (!this.field_g &&
                  !DefenceTileMap.field_d) {
                  return;
                }
                if (param2 < 0) {
                  if (this.field_g) {
                    this.field_h = -1;
                  }
                } else {
                  if (param2 != this.field_h) {
                    this.field_h = param2;
                    this.field_g = true;
                  } else {
                    this.field_h = param2;
                    this.field_g = true;
                  }
                }
              }
              return;
            }
            this.field_b = 0;
          }
        } else {
          if (0 != CheckboxWidget.field_G) {
            if (this.field_l <= 0) {
              this.field_l = AccountRequestState.field_c;
            }
            this.field_l = this.field_l - 1;
          }
          if (~ChatAndAccountNameSupport.field_e == param1 &&
            CheckboxWidget.field_G == 0) {
            this.field_b = 0;
          }
        }
        if (this.field_b != 0) {
          return;
        }
        if (!this.field_g &&
          !DefenceTileMap.field_d) {
          return;
        }
        if (param2 < 0) {
          if (!this.field_g) {
            return;
          }
          this.field_h = -1;
          return;
        }
        if (param2 != this.field_h) {
        }
        this.field_h = param2;
        this.field_g = true;
    }

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    final void initializeSelection(int param0, int param1, int param2, boolean param3) {
        this.field_g = param3 ? true : false;
        this.field_b = param2;
        if (this.field_g) {
          this.field_h = param1;
          return;
        }
        this.field_h = param0;
    }

    final boolean isLeftPressed(int param0) {
        if (param0 >= 99) {
          return 96 == this.field_k ? true : false;
        }
        this.captureCurrentKey(58);
        return 96 == this.field_k ? true : false;
    }

    final void handleHorizontalNavigation(byte param0) {
        int var2;
        this.field_d = 0;
        this.field_k = 0;
        var2 = 82 / ((-64 - param0) / 49);
        if (this.field_b == 0) {
          this.field_k = RegistrationAgreementPane.field_K;
        }
        if (this.field_b == 0 &&
          RegistrationAgreementPane.field_K == 96) {
          if (this.field_h <= 0) {
            this.field_h = this.field_i;
          }
          this.field_g = false;
          this.field_h = this.field_h - 1;
        }
        if (this.field_b != 0) {
          return;
        }
        if (RegistrationAgreementPane.field_K != 97) {
          return;
        }
        this.field_h = this.field_h + 1;
        this.field_g = false;
        if (this.field_h < this.field_i) {
          return;
        }
        this.field_h = 0;
    }

    final boolean isPointerHeld(byte param0) {
        int var2 = 26 / ((81 - param0) / 35);
        return this.field_b != 0 ? true : false;
    }

    final void handleArrowNavigation(int param0, int param1) {
        this.field_k = 0;
        this.field_d = 0;
        if (param0 != 27163) {
          return;
        }
        if (0 != this.field_b) {
          if (0 == this.field_b) {
            this.field_k = RegistrationAgreementPane.field_K;
          }
          if (this.field_b != 0) {
            if (this.field_b != 0) {
              return;
            }
            if (RegistrationAgreementPane.field_K != 98 &&
              RegistrationAgreementPane.field_K != 99) {
              return;
            }
            this.field_g = false;
            if (this.field_h < 0) {
              this.field_h = param1;
              return;
            }
            return;
          }
          if (RegistrationAgreementPane.field_K != 97) {
            if (this.field_b != 0) {
              return;
            }
            if (RegistrationAgreementPane.field_K != 98 &&
              RegistrationAgreementPane.field_K != 99) {
              return;
            }
            this.field_g = false;
            if (this.field_h >= 0) {
              return;
            }
            this.field_h = param1;
            return;
          }
          this.field_h = this.field_h + 1;
          if (this.field_h >= this.field_i) {
            this.field_h = 0;
          }
          this.field_g = false;
          if (this.field_b == 0) {
            if (RegistrationAgreementPane.field_K != 98 &&
              RegistrationAgreementPane.field_K != 99) {
              return;
            }
            this.field_g = false;
            if (this.field_h >= 0) {
              return;
            }
            this.field_h = param1;
          }
          return;
        }
        if (RegistrationAgreementPane.field_K != 96) {
          if (0 == this.field_b) {
            this.field_k = RegistrationAgreementPane.field_K;
          }
          if (this.field_b == 0 &&
            RegistrationAgreementPane.field_K == 97) {
            this.field_h = this.field_h + 1;
            if (this.field_h >= this.field_i) {
              this.field_h = 0;
            }
            this.field_g = false;
          }
          if (this.field_b == 0) {
            if (RegistrationAgreementPane.field_K != 98 &&
              RegistrationAgreementPane.field_K != 99) {
              return;
            }
            this.field_g = false;
            if (this.field_h >= 0) {
              return;
            }
            this.field_h = param1;
          }
          return;
        }
        if (0 >= this.field_h) {
          this.field_h = this.field_i;
        } else {
          this.field_h = this.field_h - 1;
          this.field_g = false;
          if (0 == this.field_b) {
            this.field_k = RegistrationAgreementPane.field_K;
          }
          if (this.field_b == 0 &&
            RegistrationAgreementPane.field_K == 97) {
            this.field_h = this.field_h + 1;
            if (this.field_h >= this.field_i) {
              this.field_h = 0;
            }
            this.field_g = false;
          }
          if (this.field_b == 0) {
            if (RegistrationAgreementPane.field_K == 98) {
              this.field_g = false;
              if (this.field_h >= 0) {
                return;
              }
              this.field_h = param1;
              return;
            }
            if (RegistrationAgreementPane.field_K == 99) {
              this.field_g = false;
              if (this.field_h >= 0) {
                return;
              }
              this.field_h = param1;
              return;
            }
            return;
          }
          return;
        }
        this.field_h = this.field_h - 1;
        this.field_g = false;
        if (0 == this.field_b) {
          this.field_k = RegistrationAgreementPane.field_K;
        }
        if (this.field_b == 0 &&
          RegistrationAgreementPane.field_K == 97) {
          this.field_h = this.field_h + 1;
          if (this.field_h >= this.field_i) {
            this.field_h = 0;
          }
          this.field_g = false;
        }
        if (this.field_b == 0) {
          if (RegistrationAgreementPane.field_K != 98 &&
            RegistrationAgreementPane.field_K != 99) {
            return;
          }
          this.field_g = false;
          if (this.field_h >= 0) {
            return;
          }
          this.field_h = param1;
        }
    }

    final void captureCurrentKey(int param0) {
        this.field_d = param0;
        this.field_k = 0;
        if (this.field_b == 0) {
          this.field_k = RegistrationAgreementPane.field_K;
        }
    }

    final boolean isHomePressed(int param0) {
        if (param0 < -89) {
          return this.field_k == 102 ? true : false;
        }
        this.field_i = -67;
        return this.field_k == 102 ? true : false;
    }

    MenuSelectionInput(int param0) {
        this.field_g = false;
        this.field_h = 0;
        this.field_i = param0;
    }

    static {
        field_a = new LoginDialogSupport();
        field_f = new IntrusiveDeque();
    }
}
